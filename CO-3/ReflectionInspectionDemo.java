class Student {
    private String name = "Ramya";

    public void display() {
        System.out.println("Student: " + name);
    }
}

public class ReflectionInspectionDemo {
    public static void main(String[] args) {
        Class<?> cls = Student.class;
        System.out.println("Class Name: " + cls.getName());

        System.out.println("Methods:");
        for (var method : cls.getDeclaredMethods()) {
            System.out.println(method.getName());
        }

        System.out.println("Fields:");
        for (var field : cls.getDeclaredFields()) {
            System.out.println(field.getName());
        }
    }
}
