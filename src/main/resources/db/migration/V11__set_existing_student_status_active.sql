--Data Migration
UPDATE student
SET status = 'ACTIVE'
WHERE status IS NULL;