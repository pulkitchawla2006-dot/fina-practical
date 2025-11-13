public class MultilevelInheritanceExample {
    public static void main(String[] args) {
        HeadTeacher ht = new HeadTeacher();
        ht.setHeadTeacher("Mr. Sanjeev", 40, "CS101", "CSE");
        ht.displayHeadTeacher();

        System.out.println();

        Student s = new Student();
        s.setStudent("Pulkit", 19, 24);
        s.displayStudent();
    }
}

class Person {
    String name;
    int age;

    void setPerson(String n, int a) {
        name = n;
        age = a;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Teacher extends Person {
    String subjectCode;

    void setTeacher(String n, int a, String sc) {
        setPerson(n, a);
        subjectCode = sc;
    }

    void displayTeacher() {
        displayPerson();
        System.out.println("Subject Code: " + subjectCode);
    }
}

class HeadTeacher extends Teacher {
    String department;

    void setHeadTeacher(String n, int a, String sc, String dept) {
        setTeacher(n, a, sc);
        department = dept;
    }

    void displayHeadTeacher() {
        displayTeacher();
        System.out.println("Department: " + department);
    }
}

class Student extends Person {
    int rollNo;

    void setStudent(String n, int a, int r) {
        setPerson(n, a);
        rollNo = r;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Roll No: " + rollNo);
    }
}