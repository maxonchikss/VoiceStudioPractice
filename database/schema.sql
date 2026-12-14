-- Таблица проектов
CREATE TABLE project (
    id BIGSERIAL PRIMARY KEY,
    application_id BIGINT NOT NULL REFERENCES application(id) ON DELETE CASCADE,
    title VARCHAR(255) NOT NULL,
    platform VARCHAR(100),
    format_req TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица персонажей
CREATE TABLE character (
    id BIGSERIAL PRIMARY KEY,
    project_id BIGINT NOT NULL REFERENCES project(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    voice_type VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица ролей (языковые версии персонажа)
CREATE TABLE role (
    id BIGSERIAL PRIMARY KEY,
    character_id BIGINT NOT NULL REFERENCES character(id) ON DELETE CASCADE,
    language VARCHAR(10) NOT NULL,
    priority VARCHAR(20) NOT NULL DEFAULT 'medium'
);

-- Таблица реплик
CREATE TABLE line (
    id BIGSERIAL PRIMARY KEY,
    role_id BIGINT NOT NULL REFERENCES role(id) ON DELETE CASCADE,
    text TEXT NOT NULL,
    context TEXT,
    version INT NOT NULL DEFAULT 1,
    status VARCHAR(20) NOT NULL DEFAULT 'new' CHECK (status IN ('new', 'approved', 'recorded', 'done')),
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица актёров
CREATE TABLE actor (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    voice_type VARCHAR(50) NOT NULL,
    languages VARCHAR(100) NOT NULL,
    current_load INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица сессий записи
CREATE TABLE session (
    id BIGSERIAL PRIMARY KEY,
    actor_id BIGINT NOT NULL REFERENCES actor(id) ON DELETE CASCADE,
    sound_engineer VARCHAR(255) NOT NULL,
    room VARCHAR(50) NOT NULL,
    scheduled_at TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'planned' CHECK (status IN ('planned', 'in_progress', 'completed', 'cancelled'))
);

-- Таблица дублей записи
CREATE TABLE take (
    id BIGSERIAL PRIMARY KEY,
    line_id BIGINT NOT NULL REFERENCES line(id) ON DELETE CASCADE,
    session_id BIGINT NOT NULL REFERENCES session(id) ON DELETE CASCADE,
    number INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'recorded' CHECK (status IN ('recorded', 'approved', 'rejected')),
    comment TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица дефектов озвучивания
CREATE TABLE defect (
    id BIGSERIAL PRIMARY KEY,
    line_id BIGINT NOT NULL REFERENCES line(id) ON DELETE CASCADE,
    type VARCHAR(50) NOT NULL,
    severity INT NOT NULL CHECK (severity BETWEEN 1 AND 5),
    frequency INT NOT NULL CHECK (frequency BETWEEN 1 AND 5),
    impact INT NOT NULL CHECK (impact BETWEEN 1 AND 5),
    priority INT NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'open' CHECK (status IN ('open', 'in_work', 'closed')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица обращений заказчиков
CREATE TABLE ticket (
    id BIGSERIAL PRIMARY KEY,
    customer VARCHAR(255) NOT NULL,
    description TEXT,
    priority VARCHAR(20) NOT NULL CHECK (priority IN ('low', 'medium', 'high')),
    status VARCHAR(20) NOT NULL DEFAULT 'open' CHECK (status IN ('open', 'in_progress', 'closed')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Таблица обновлений (патчей) пакетов озвучивания
CREATE TABLE update (
    id BIGSERIAL PRIMARY KEY,
    ticket_id BIGINT NOT NULL REFERENCES ticket(id) ON DELETE CASCADE,
    package_version VARCHAR(50) NOT NULL,
    description TEXT,
    released_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Связующая таблица для назначения актёров на роли (M:N)
CREATE TABLE assignment (
    role_id BIGINT REFERENCES role(id) ON DELETE CASCADE,
    actor_id BIGINT REFERENCES actor(id) ON DELETE CASCADE,
    assigned_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (role_id, actor_id)
);

-- Индексы для ускорения выборок
CREATE INDEX idx_line_status ON line(status);
CREATE INDEX idx_take_status ON take(status);
CREATE INDEX idx_defect_status ON defect(status);
CREATE INDEX idx_ticket_status ON ticket(status);
CREATE INDEX idx_update_ticket_id ON update(ticket_id);