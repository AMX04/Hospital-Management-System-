// package data;

// public class Patient {
//     private String name;
//     private int age;
//     private String disease;

//     public Patient(String name, int age, String disease) {
//         this.name = name;
//         this.age = age;
//         this.disease = disease;
//     }

//     @Override
//     public String toString() {
//         return "Name: " + name + ", Age: " + age + ", Disease: " + disease;
//     }
// }

// package data;

// public class Patient {
//     private String name;
//     private int age;
//     private String disease;

//     // Constructor
//     public Patient(String name, int age, String disease) {
//         this.name = name;
//         this.age = age;
//         this.disease = disease;
//     }

//     // Getter methods
//     public String getName() {
//         return name;
//     }

//     public int getAge() {
//         return age;
//     }

//     public String getDisease() {
//         return disease;
//     }

//     // Setter methods
//     public void setAge(int age) {
//         this.age = age;
//     }

//     public void setDisease(String disease) {
//         this.disease = disease;
//     }

//     // To display patient info
//     @Override
//     public String toString() {
//         return "Name: " + name + ", Age: " + age + ", Disease: " + disease;
//     }
// }
package data;

public class Patient {
    private String name;
    private int age;
    private String disease;

    // Constructor
    public Patient(String name, int age, String disease) {
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDisease() { return disease; }

    // Setters
    public void setAge(int age) { this.age = age; }
    public void setDisease(String disease) { this.disease = disease; }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Disease: " + disease;
    }
}
