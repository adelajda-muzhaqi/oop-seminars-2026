# University System - Design 

## Task 1. The things

- **Student** - has data that must stay correct (id, GPA), rules about it (GPA between 0 and 4), and can be asked things (academic standing).
- **Professor** - has an id and years of experience, and can be asked for its academic title.
- **Course** - has a limited number of seats, and can refuse an enrolment when it is full.
- **Classroom** - has a fixed capacity, and can say whether a group of students fits.

## Task 2 + 3. What each one knows, does and refuses

## Student
knows:   studentId (never changes), name (can change), gpa (can change), enrolmentYear (never changes)
does:    update gpa, report academic standing, register for a course
refuses: a GPA outside 0.0 - 4.0
         needs to know: the valid range
refuses: registering for a seventh course
         needs to know: how many courses it already has

## Professor
knows:   employeeId (never changes), name (can change), specialisation (can change), yearsOfExperience (can change)
does:    report academic title, complete another year
refuses: teaching more than four courses
         needs to know: how many courses it already teaches

## Course
knows:   courseCode (never changes), title (can change), credits, semester, maxStudents, enrolledStudents (changes)
does:    enrol a student, report available seats, say if it is full
refuses: enrolling a student when it is full
         needs to know: enrolledStudents and maxStudents

## Classroom
knows:   roomNumber (never changes), building (never changes), capacity, hasProjector (can change)
does:    report its location, say if a number of students fits
refuses: a group larger than its capacity
         needs to know: its capacity

## Task 4. Who asks whom (a student enrols in a course)

1. The Student asks the Course to enrol them.
2. The Course asks itself whether it is full, and refuses if it is.
3. The Course tells the Student whether the enrolment succeeded, and the Student updates its own course count.

## Task 5. Not classes

- Enrolment year - just a number that belongs to a Student.
- Teaching load - counted from the courses a Professor teaches, not stored as its own thing.
- GPA - a number with a rule, the rule lives in Student.

## Task 6. Compare with the specification

- I had: Course knows enrolledStudents / Spec has: credits and semester only / Would I defend mine: yes, a course needs it to refuse when full.
- Enrolment could be its own class (it links a Student and a Course). The spec does not have it.
