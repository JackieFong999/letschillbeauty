-- Create staff_service join table
CREATE TABLE staff_service (
    staff_id BIGINT NOT NULL REFERENCES staff(id),
    service_id BIGINT NOT NULL REFERENCES salon_services(id),
    PRIMARY KEY (staff_id, service_id)
);

CREATE INDEX idx_staff_service_staff_id ON staff_service(staff_id);
CREATE INDEX idx_staff_service_service_id ON staff_service(service_id);

-- Seed staff-service mappings
-- Staff 1: Sarah Johnson (Downtown, Senior Stylist) -> Hair & Skincare services
INSERT INTO staff_service (staff_id, service_id) VALUES
(1, 5),  -- Haircut & Style
(1, 6),  -- Hair Color - Full
(1, 7),  -- Facial - Classic
(1, 8);  -- Eyebrow Shaping

-- Staff 2: Mike Chen (Downtown, Nail Technician) -> Nail services
INSERT INTO staff_service (staff_id, service_id) VALUES
(2, 1),  -- Classic Manicure
(2, 2),  -- Gel Manicure
(2, 3),  -- Classic Pedicure
(2, 4);  -- Gel Pedicure

-- Staff 3: Emily Davis (Uptown, Skincare Specialist) -> Skincare & Hair
INSERT INTO staff_service (staff_id, service_id) VALUES
(3, 12), -- Haircut & Style
(3, 14); -- Facial - Premium

-- Staff 4: James Wilson (Uptown, Master Stylist) -> Hair & Nails
INSERT INTO staff_service (staff_id, service_id) VALUES
(4, 10), -- Gel Manicure
(4, 12), -- Haircut & Style
(4, 13); -- Hair Color - Full

-- Staff 5: Lisa Rodriguez (Mall, Nail Artist) -> Nail services
INSERT INTO staff_service (staff_id, service_id) VALUES
(5, 15), -- Express Manicure
(5, 16), -- Gel Manicure
(5, 17); -- Express Pedicure

-- Staff 6: Tommy Nguyen (Mall, Junior Stylist, inactive) -> Hair & Facial
INSERT INTO staff_service (staff_id, service_id) VALUES
(6, 18), -- Haircut Express
(6, 19); -- Facial - Express
