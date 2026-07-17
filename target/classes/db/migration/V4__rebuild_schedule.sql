-- Drop old per-staff schedule table (no data exists)
DROP TABLE IF EXISTS schedule_settings;

-- Create new per-branch schedule table matching frontend model
CREATE TABLE branch_schedule (
    id BIGSERIAL PRIMARY KEY,
    branch_id BIGINT NOT NULL REFERENCES branches(id),
    day_of_week INTEGER NOT NULL,
    open_time TIME,
    close_time TIME,
    lunch_start TIME,
    lunch_end TIME,
    is_holiday BOOLEAN DEFAULT FALSE,
    holiday_name VARCHAR(255),
    is_special BOOLEAN DEFAULT FALSE,
    special_name VARCHAR(255),
    special_start_time TIME,
    special_end_time TIME,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version BIGINT DEFAULT 0
);

CREATE INDEX idx_branch_schedule_branch_id ON branch_schedule(branch_id);
CREATE INDEX idx_branch_schedule_branch_day ON branch_schedule(branch_id, day_of_week);
