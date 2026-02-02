public class ss07_bai4 {
    static class ClassRoom {
        private static double classFund = 0;
        private String studentName;
        public ClassRoom(String studentName) {
            this.studentName = studentName;
        }
        public void payFund(double amount) {
            classFund += amount;
            System.out.println(studentName + " đã đóng " + amount + " vào quỹ lớp.");
        }
        public static void showClassFund() {
            System.out.println("Tổng quỹ lớp hiện tại: " + classFund);
        }
    }
    public static void main(String[] args) {
        ClassRoom sv1 = new ClassRoom("Nguyễn Văn A");
        ClassRoom sv2 = new ClassRoom("Trần Thị B");
        ClassRoom sv3 = new ClassRoom("Lê Văn C");
        sv1.payFund(100_000);
        sv2.payFund(150_000);
        sv3.payFund(200_000);
        System.out.println();
        ClassRoom.showClassFund();
    }
}
