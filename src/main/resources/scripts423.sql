SELECT first_name, age, faculty_name
FROM Student s
INNER JOIN Faculty f ON s.faculty_id = s.faculty_id;
SELECT *
FROM Student
WHERE avatar_url IS NOT NULL AND avatar_url != '';