--changeset tkolomeets:add-student-name-index
CREATE INDEX idx_student_by_name ON student(name);

--changeset tkolomeets:add-faculty-compound-index
CREATE INDEX idx_faculties_by_name_and_color ON faculty(name, color);