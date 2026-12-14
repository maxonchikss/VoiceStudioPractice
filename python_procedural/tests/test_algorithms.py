import pytest
from storage import clear, add
from models import create_line, create_actor, create_take, create_defect, create_ticket
from algorithms import register_line, assign_actors, form_package, prioritize_defects, process_ticket

@pytest.fixture(autouse=True)
def clean_storage():
    clear()
    yield

def test_register_line_creates_new():
    line = create_line(1, 101, "Test")
    res = register_line(line)
    assert res["version"] == 1

def test_register_line_increments_version():
    line = create_line(1, 101, "Test")
    register_line(line)
    line["text"] = "Updated"
    res = register_line(line)
    assert res["version"] == 2

def test_assign_actors_balances_load():
    roles = [{"id": 1, "language": "ru", "voice_type": "male"}]
    actors = [
        create_actor(10, "A", "male", ["ru"], current_load=5),
        create_actor(11, "B", "male", ["ru"], current_load=1)
    ]
    assignments = assign_actors(roles, actors)
    assert assignments[1] == 11  # Выбран тот, у кого меньше загрузка

def test_form_package_blocked_by_critical_defect():
    takes = [create_take(100, 1, 1, 1, status="approved")]
    defects = [create_defect(1, 1, severity=4, frequency=1, impact=1)]
    assert form_package(takes, defects) is None

def test_form_package_success():
    takes = [create_take(100, 1, 1, 1, status="approved")]
    res = form_package(takes, [])
    assert res is not None
    assert res["version"] == "v1.0"
    assert 100 in res["assets"]

def test_prioritize_defects():
    d1 = create_defect(1, 1, severity=2, frequency=2, impact=2) # 6+4+2 = 12
    d2 = create_defect(2, 1, severity=5, frequency=1, impact=1) # 15+2+1 = 18
    res = prioritize_defects([d1, d2])
    assert res[0]["id"] == 2  # Дефект d2 должен быть первым

def test_process_ticket_success():
    add("tickets", create_ticket(500, "Client", "Fix"))
    res = process_ticket(500)
    assert res is not None
    assert res["ticket_id"] == 500

def test_process_ticket_not_found():
    assert process_ticket(999) is None