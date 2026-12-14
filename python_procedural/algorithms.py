from storage import get, all_records, add, update


# 2.4.1. Алгоритм регистрации и версионирования реплик
def register_line(line_data):
    existing = get("lines", line_data["id"])
    if existing:
        line_data["version"] = existing["version"] + 1
    else:
        line_data["version"] = 1
    add("lines", line_data)
    return line_data


# 2.4.2. Алгоритм назначения актёров на роли
def assign_actors(roles, actors):
    assignments = {}
    for role in roles:
        # Фильтрация актёров по типажу и языку
        suitable = [
            a for a in actors
            if a["voice_type"] == role.get("voice_type") and role["language"] in a["languages"]
        ]
        if not suitable:
            assignments[role["id"]] = None
            continue

        # Сортировка по текущей загрузке (по возрастанию)
        suitable.sort(key=lambda x: x["current_load"])
        chosen = suitable[0]

        assignments[role["id"]] = chosen["id"]
        chosen["current_load"] += 1  # Увеличиваем загрузку
    return assignments


# 2.4.3. Алгоритм формирования пакета озвучивания
def form_package(takes, defects):
    # Проверка на наличие критических дефектов (severity >= 4)
    critical_defects = [d for d in defects if d["status"] == "open" and d["severity"] >= 4]
    if critical_defects:
        return None  # Блокировка релиза

    # Отбор утверждённых дублей
    approved_takes = [t for t in takes if t["status"] == "approved"]
    if not approved_takes:
        return None

    # Формирование пакета
    package = {
        "version": "v1.0",
        "assets": [t["id"] for t in approved_takes],
        "status": "ready"
    }
    return package


# 2.4.4. Алгоритм учёта и приоритизации дефектов
def prioritize_defects(defects):
    for d in defects:
        # Взвешенная сумма: 3*severity + 2*frequency + 1*impact
        d["priority"] = 3 * d["severity"] + 2 * d["frequency"] + 1 * d["impact"]

    # Сортировка по убыванию приоритета
    return sorted(defects, key=lambda x: x["priority"], reverse=True)


# 2.4.5. Алгоритм обработки обращений заказчика
def process_ticket(ticket_id, description="Требуется перезапись"):
    ticket = get("tickets", ticket_id)
    if not ticket:
        return None

    # Создаём обновление
    update_id = len(all_records("updates")) + 1
    new_update = {
        "id": update_id,
        "ticket_id": ticket_id,
        "description": description,
        "status": "created"
    }
    add("updates", new_update)

    # Обновляем статус обращения
    update("tickets", ticket_id, {"status": "in_work"})
    return new_update