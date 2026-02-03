package SS8;

import java.util.ArrayList;
import java.util.Scanner;

public class practice {
    private static ArrayList<Student> students = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo Học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.println("==================================");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    inputStudents(sc);


                    break;
                case 2:
                    showStudents();
                    break;
                case 3:
                    searchByRank(sc);
                    break;
                case 4:
                    sortByRank();
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }while(choice != 5);
        sc.close();
    }
    private static void inputStudents(Scanner sc) {
        System.out.print("Nhập số lượng sinh viên: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0;i<n; i++){
            System.out.print("Mã SV: ");
            String id = sc.nextLine();
            System.out.print("Họ tên: ");
            String name = sc.nextLine();
            System.out.print("Điểm trung bình: ");
            double score = sc.nextDouble();
            sc.nextLine();
            Student st = new Student(id, name, score);
            students.add(st);
        }
    }
    private static void showStudents() {
        if (students.isEmpty()){
            System.out.println("Danh sách trống!");
        }else{
            System.out.println("\n--- Danh sách sinh viên ---");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    private static void searchByRank(Scanner sc) {
        System.out.print("Nhập học lực cần tìm (Gioi/Kha/Trung Binh): ");
        String rank = sc.nextLine();
        boolean found = false;
        for (Student s : students){
            if (s.getRank().equalsIgnoreCase(rank)){
                System.out.println(s);
                found = true;
            }
        }
        if (!found){
            System.out.println("Không tìm thấy sinh viên có học lực: " + rank);
        }
    }
    private static void sortByRank() {
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - i - 1; j++) {
                if (rankValue(students.get(j).getRank()) < rankValue(students.get(j + 1).getRank())) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
        System.out.println("\n--- Danh sách sau khi sắp xếp ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }
    private static int rankValue(String rank) {
        if (rank.equals("Gioi")) return 3;
        if (rank.equals("Kha")) return 2;
        if (rank.equals("Trung Binh")) return 1;
        return 0;
    }
}
class Student {
    private String id;
    private String name;
    private double score;
    public Student(){
    }
    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
    public String getId(){
        return id;
    }
    public void setId(String id) {
        if (id.matches("^SV\\d{3}$")){
            this.id = id;
        }else{
            System.out.println("ID không hợp lệ! Định dạng phải là SVxxx (VD: SV001)");
        }
    }
    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getScore(){
        return score;
    }
    public void setScore(double score) {
        this.score = score;
    }
    public String getRank(){
        if (score >= 8.0) {
            return "Gioi";
        } else if (score >= 6.5) {
            return "Kha";
        } else if (score > 4) {
            return "Trung Binh";
        } else {
            return "Yeu";
        }
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Score: " + score + ", Rank: " + getRank();
    }
}