--loquibase formatted sql

--changeset tkolomeets:1
id: add-student-name-index
      author: your_name_here
      changes:
        - createIndex:
            indexName: idx_student_by_name
            tableName: student
            columns:
              - column:
                  name: name
 --changeset tkolomeets:2
  id: add-faculty-compound-index
       author: your_name_here
       changes:
         - createIndex:
             indexName: idx_faculties_by_name_and_color
             tableName: faculty
             columns:
               - column:
                   name: name
               - column:
                   name: color