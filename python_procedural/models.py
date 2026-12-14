def create_application(app_id, customer, description, priority="medium"):
    return {
        "id": app_id,
        "customer": customer,
        "description": description,
        "priority": priority,
        "status": "new",
        "created_at": "2026-09-01"
    }

def create_line(line_id, role_id, text, context=""):
    return {
        "id": line_id,
        "role_id": role_id,
        "text": text,
        "context": context,
        "version": 1,
        "status": "new",
        "updated_at": "2026-09-01"
    }

def create_actor(actor_id, full_name, voice_type, languages, current_load=0):
    return {
        "id": actor_id,
        "full_name": full_name,
        "voice_type": voice_type,
        "languages": languages,
        "current_load": current_load
    }

def create_take(take_id, line_id, session_id, number, status="recorded"):
    return {
        "id": take_id,
        "line_id": line_id,
        "session_id": session_id,
        "number": number,
        "status": status,
        "comment": ""
    }

def create_defect(defect_id, line_id, severity, frequency, impact, status="open"):
    return {
        "id": defect_id,
        "line_id": line_id,
        "severity": severity,
        "frequency": frequency,
        "impact": impact,
        "priority": 0,
        "status": status
    }

def create_ticket(ticket_id, customer, description, priority="medium"):
    return {
        "id": ticket_id,
        "customer": customer,
        "description": description,
        "priority": priority,
        "status": "open",
        "created_at": "2026-09-01"
    }