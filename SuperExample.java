// ============================================
// Super Keyword Example ~ Inheritance
// Author ~ Vikas Kumar
// Topic ~ OOP ~ Super keyword ~ Inheritance
// ============================================

// Parent class~
class Person {
    String role = "Person";

    // Parent constructor~
    Person() {
        System.out.println("Person object created");
    }

    // Parent method~
    void info() {
        System.out.println("Role : " + role);
    }
}

// Child class ~ Inherits Person~
class Employee extends Person {
    String role = "Employee";

    // Child constructor ~ calls parent first~
    Employee() {
        super(); // Parent constructor call~
        System.out.println("Employee object created");
    }

    // Child method ~ uses super~
    void info() {
        super.info();  // Parent method call~
        System.out.println("Role : " + role); // Child variable~
        System.out.println("Parent role : " + super.role); // Parent variable~
    }
}

// Main class~
public class SuperExample {
    public static void main(String[] args) {

        // Child object~
        Employee e1 = new Employee();
        e1.info();
    }
}
```

---

**GitHub Description~**
```
Java OOP ~ Super keyword example showing 
parent constructor call, parent method call 
and parent variable access using 
Person and Employee classes.
