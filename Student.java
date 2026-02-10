
class Student {
    //Properties
    String name;
	int age;
 
	// Default constructor
   Student() {
        this.name = "unknown";
        this.age = 0;
	}
 
	// Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
	}
 
 Student(String name) {
        this.name = name;
        this.age = 0;  // default age if missing
        System.out.println("Student with missing age");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
	}
 
    Student(Student s) {
        this.name = s.name;
        this.age = s.age;
        System.out.println("This is student with same details");
      System.out.println("Name: " + name + ", Age: " + age);	
}
 
	
 void display() {
        System.out.println("Display information of the Student");          
 System.out.println("Name: " + name + ", Age: " + age);
	}
}
 
public class Main {
    public static void main(String[] args) {
    	
        Student s1 = new Student();
        s1.display();
 Student s2 = new Student("Caroline", 19);
        s2.display();
 Student s3 = new Student("Ryan");
        s3.display();
        Student s4 = new Student(s2);
        s4.display();
	}
}
 


