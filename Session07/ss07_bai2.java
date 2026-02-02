public class ss07_bai2 {
    static class Student {
        String name;
        Student(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== BIẾN NGUYÊN THỦY ===");
        int a = 10;
        int b = a;
        b = 20;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("\n=== BIẾN THAM CHIẾU ===");
        Student s1 = new Student("Nguyễn Văn A");
        Student s2 = s1;
        s2.name = "Trần Thị B";
        System.out.println("s1.name = " + s1.name);
        System.out.println("s2.name = " + s2.name);
    }
}
