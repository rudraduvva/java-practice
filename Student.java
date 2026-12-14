class Student {
    int id;
    String name;
    int age;

    // 1. Default constructor (no parameters)
    Student() {
        id = 0;
        name = "Not Assigned";
        age = 0;
    }

    // 2. Constructor with 2 parameters (id and name)
    Student(int id, String name) {
       this.id = id;
        this.name = name;
        age = 0;
    }

    // 3. Constructor with 3 parameters (id, name, and age)
    Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student();                     // Calls constructor 1
        Student s2 = new Student(101, "Rahul");         // Calls constructor 2
        Student s3 = new Student(102, "Priya", 20);     // Calls constructor 3

        s1.display();
        s2.display();
        s3.display();
    }
}
