-- Seed branches
INSERT INTO branches (name, address, phone, email, description, is_active)
VALUES
('Lets Chill Beauty Downtown', '123 Main Street, Downtown, City', '555-0101', 'downtown@letschillbeauty.com', 'Our flagship salon in the heart of downtown.', TRUE),
('Lets Chill Beauty Uptown', '456 Park Avenue, Uptown, City', '555-0202', 'uptown@letschillbeauty.com', 'Premium salon experience in the uptown district.', TRUE),
('Lets Chill Beauty Mall', '789 Shopping Center Blvd, Suite 5, City', '555-0303', 'mall@letschillbeauty.com', 'Convenient location inside the City Mall.', TRUE);

-- Seed admin user (password: admin123)
INSERT INTO users (email, password, first_name, last_name, phone, role, status)
VALUES ('admin@letschillbeauty.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'System', 'Admin', '555-0000', 'ADMIN', 'APPROVED');

-- Seed services for downtown branch
INSERT INTO salon_services (branch_id, name, description, duration_minutes, price, category, is_active)
VALUES
(1, 'Classic Manicure', 'Basic nail shaping, cuticle care, and polish application.', 30, 35.00, 'Nails', TRUE),
(1, 'Gel Manicure', 'Long-lasting gel polish with nail shaping and cuticle care.', 45, 50.00, 'Nails', TRUE),
(1, ' Classic Pedicure', 'Foot soak, nail shaping, cuticle care, and polish.', 45, 45.00, 'Nails', TRUE),
(1, 'Gel Pedicure', 'Luxury foot care with long-lasting gel polish.', 60, 60.00, 'Nails', TRUE),
(1, 'Haircut & Style', 'Professional haircut with wash and blow-dry styling.', 60, 65.00, 'Hair', TRUE),
(1, 'Hair Color - Full', 'Full head color application with professional-grade products.', 120, 120.00, 'Hair', TRUE),
(1, 'Facial - Classic', 'Deep cleanse, exfoliation, mask, and moisturizer treatment.', 60, 80.00, 'Skincare', TRUE),
(1, 'Eyebrow Shaping', 'Professional eyebrow shaping with tweezing and trim.', 15, 20.00, 'Waxing', TRUE);

-- Seed services for uptown branch
INSERT INTO salon_services (branch_id, name, description, duration_minutes, price, category, is_active)
VALUES
(2, 'Classic Manicure', 'Basic nail shaping, cuticle care, and polish application.', 30, 40.00, 'Nails', TRUE),
(2, 'Gel Manicure', 'Long-lasting gel polish with nail shaping and cuticle care.', 45, 55.00, 'Nails', TRUE),
(2, 'Classic Pedicure', 'Foot soak, nail shaping, cuticle care, and polish.', 45, 50.00, 'Nails', TRUE),
(2, 'Haircut & Style', 'Professional haircut with wash and blow-dry styling.', 60, 75.00, 'Hair', TRUE),
(2, 'Hair Color - Full', 'Full head color application with professional-grade products.', 120, 140.00, 'Hair', TRUE),
(2, 'Facial - Premium', 'Advanced facial with serums and LED light therapy.', 75, 120.00, 'Skincare', TRUE);

-- Seed services for mall branch
INSERT INTO salon_services (branch_id, name, description, duration_minutes, price, category, is_active)
VALUES
(3, 'Express Manicure', 'Quick nail shaping and polish change.', 20, 25.00, 'Nails', TRUE),
(3, 'Gel Manicure', 'Long-lasting gel polish with nail shaping and cuticle care.', 45, 45.00, 'Nails', TRUE),
(3, 'Express Pedicure', 'Quick foot care and polish application.', 30, 35.00, 'Nails', TRUE),
(3, 'Haircut Express', 'Quick haircut - no wash.', 30, 40.00, 'Hair', TRUE),
(3, 'Facial - Express', 'Quick facial treatment for busy clients.', 30, 50.00, 'Skincare', TRUE);
