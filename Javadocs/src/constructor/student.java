//package constructor;
//
//public class student {
//
//        String Name;
//        int age, marks;
//        public student(){
//            Name = "Navin";
//            age = 21;
//            marks = 97;
//        }
//        public student(String Name){
//            this(Name,22,89);
//        }
//        public student(int age, int marks){
//            this("Kumar",age,marks);
//        }
//        public student(String Name, int age, int marks){
//            this.Name = Name;
//            this.age = age;
//            this.marks = marks;
//        }
//        public void display(){
//            System.out.println("NAME: "+Name+"\n"+"AGE: "+age+"\n"+"MARKS: "+marks);
//        }
//
//    }
//
//class Main1 {
//    public static void main(String[] args) {
//
//
//        student s1 = new student();
//        student s2 = new student("Navin kumar");
//        student s3 = new student(23, 98);
//        student s4 = new student("Miles", 28, 69);
//
//        s1.display();
//        s2.display();
//        s3.display();
//        s4.display();
//
//    }
//}
//
//
///*### 🔹 Task 4: `Student` with `this()` Constructor Chaining
//
// * Fields: `name`, `age`, `marks`.
// * Use constructor **chaining** with `this()`:
//
// * `Student()` → sets default.
// * `Student(String name)` → calls default, sets name.
// * `Student(String name, int age, int marks)` → calls above constructor, sets all.
// * In `main()`, create students with different constructors.*/