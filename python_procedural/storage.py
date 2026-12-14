_db = {}

def clear():
    global _db
    _db = {}

def add(entity_name, record):
    if entity_name not in _db:
        _db[entity_name] = {}
    _db[entity_name][record["id"]] = record

def get(entity_name, record_id):
    return _db.get(entity_name, {}).get(record_id)

def all_records(entity_name):
    return list(_db.get(entity_name, {}).values())

def update(entity_name, record_id, updated_data):
    if entity_name in _db and record_id in _db[entity_name]:
        _db[entity_name][record_id].update(updated_data)
        return True
    return False