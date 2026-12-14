from storage import clear, add, all_records
from models import create_line, create_actor, create_take, create_defect, create_ticket
from algorithms import register_line, assign_actors, form_package, prioritize_defects, process_ticket


def main():
    clear()
    print("=== Демонстрация работы алгоритмов студии озвучивания ===")

    # 2.4.1 Регистрация реплики
    line = create_line(1, 101, "Приветствую тебя, путник!")
    register_line(line)
    line["text"] = "Приветствую тебя, герой!"
    updated_line = register_line(line)
    print(f"\n[2.4.1] Реплика обновлена. Версия: {updated_line['version']}")

    # 2.4.2 Назначение актёров
    roles = [
        {"id": 1, "language": "ru", "voice_type": "male"},
        {"id": 2, "language": "ru", "voice_type": "male"}
    ]
    actors = [
        create_actor(10, "Иванов", "male", ["ru", "en"], current_load=2),
        create_actor(11, "Петров", "male", ["ru"], current_load=0)
    ]
    assignments = assign_actors(roles, actors)
    print(f"\n[2.4.2] Назначение ролей: {assignments} (Петров загружен меньше, ему обе роли)")

    # 2.4.4 Приоритизация дефектов
    d1 = create_defect(1, 1, severity=5, frequency=3, impact=2)  # 15+6+2 = 23
    d2 = create_defect(2, 1, severity=2, frequency=5, impact=5)  # 6+10+5 = 21
    sorted_defects = prioritize_defects([d1, d2])
    print(f"\n[2.4.4] Отсортированные дефекты (ID): {[d['id'] for d in sorted_defects]}")

    # 2.4.3 Формирование пакета
    takes = [
        create_take(100, 1, 50, 1, status="approved"),
        create_take(101, 1, 50, 2, status="rejected")
    ]
    # Блокировка критическим дефектом
    pkg_blocked = form_package(takes, [d1])
    print(f"\n[2.4.3] Пакет (при наличии дефекта severity=5): {pkg_blocked}")

    # Успешное формирование
    pkg_ok = form_package(takes, [])
    print(f"[2.4.3] Пакет (без дефектов): {pkg_ok}")

    # 2.4.5 Обработка обращения
    ticket = create_ticket(500, "ООО Ромашка", "Заменить голос NPC")
    add("tickets", ticket)
    upd = process_ticket(500)
    print(f"\n[2.4.5] Создано обновление: {upd}")
    print(f"[2.4.5] Статус обращения: {ticket['status']}")


if __name__ == "__main__":
    main()