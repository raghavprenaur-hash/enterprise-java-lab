-- Experiment 8: one-time database correction
-- Makes students.id AUTO_INCREMENT while keeping the Student-Course foreign key.
-- Run ONLY if `DESCRIBE students;` does not show auto_increment in the Extra column.
-- Your foreign key name may differ: check it with  SHOW CREATE TABLE course;

USE studentdb;

SHOW TABLES;
DESCRIBE students;

-- 1. Drop the foreign key temporarily (replace the name with yours)
ALTER TABLE course DROP FOREIGN KEY FKk8cjbc26apsiim9kt00ryasi1;

-- 2. Make the id column auto-increment
ALTER TABLE students
    MODIFY COLUMN id INT NOT NULL AUTO_INCREMENT;

-- 3. Restore the foreign key
ALTER TABLE course
    ADD CONSTRAINT FKk8cjbc26apsiim9kt00ryasi1
    FOREIGN KEY (student_id) REFERENCES students(id);

-- 4. Verify
DESCRIBE students;
DESCRIBE course;
