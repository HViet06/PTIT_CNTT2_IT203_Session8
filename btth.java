package SS8;

class Student {
    private String id;
    private String name;
    private int age;
    private String gender;
    private double math;
    private double physics;
    private double chemistry;
    private double avg;
    private String rank;

    public Student() {}

    public Student(String id, String name, int age, String gender, double math, double physics, double chemistry) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.math = math;
        this.physics = physics;
        this.chemistry = chemistry;
        calculate();
    }

    public void calculate() {
        avg = (math + physics + chemistry) / 3;
        if (avg >= 8 && math >= 6.5 && physics >= 6.5 && chemistry >= 6.5) rank = "Gioi";
        else if (avg >= 6.5 && math >= 5 && physics >= 5 && chemistry >= 5) rank = "Kha";
        else if (avg >= 5 && math >= 3.5 && physics >= 3.5 && chemistry >= 3.5) rank = "Trung binh";
        else rank = "Yeu";
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public double getAvg() { return avg; }
    public String getRank() { return rank; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setScores(double math, double physics, double chemistry) {
        this.math = math;
        this.physics = physics;
        this.chemistry = chemistry;
        calculate();
    }

    public void display() {
        System.out.printf("%-10s %-20s %-5d %-8s %-6.2f %-10s\n", id, name, age, gender, avg, rank);
    }
}


class StudentManager {
    private Student[] students = new Student[100];
    private int count = 0;

    public boolean isFull() { return count >= students.length; }

    public boolean exists(String id) {
        for (int i = 0; i < count; i++)
            if (students[i].getId().equals(id)) return true;
        return false;
    }

    public void add(Student s) {
        if (!isFull()) students[count++] = s;
    }

    public void showAll() {
        System.out.printf("%-10s %-20s %-5s %-8s %-6s %-10s\n", "MaSV", "Ho Ten", "Tuoi", "GT", "DTB", "XepLoai");
        for (int i = 0; i < count; i++) students[i].display();
    }

    public int findById(String id) {
        for (int i = 0; i < count; i++)
            if (students[i].getId().equals(id)) return i;
        return -1;
    }

    public void findByName(String key) {
        for (int i = 0; i < count; i++)
            if (students[i].getName().toLowerCase().contains(key.toLowerCase()))
                students[i].display();
    }

    public void update(int idx, String name, int age, double m, double p, double c) {
        students[idx].setName(name);
        students[idx].setAge(age);
        students[idx].setScores(m, p, c);
    }

    public void delete(int idx) {
        for (int i = idx; i < count - 1; i++) students[i] = students[i + 1];
        count--;
    }

    public void sortByAvgDesc() {
        for (int i = 0; i < count - 1; i++)
            for (int j = 0; j < count - i - 1; j++)
                if (students[j].getAvg() < students[j + 1].getAvg()) {
                    Student t = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = t;
                }
    }

    public void sortByName() {
        for (int i = 0; i < count - 1; i++) {
            int min = i;
            for (int j = i + 1; j < count; j++)
                if (students[j].getName().compareToIgnoreCase(students[min].getName()) < 0) min = j;
            Student t = students[i];
            students[i] = students[min];
            students[min] = t;
        }
    }

    public void statistics() {
        int g = 0, k = 0, tb = 0, y = 0;
        double sum = 0;
        Student max = students[0], min = students[0];
        for (int i = 0; i < count; i++) {
            sum += students[i].getAvg();
            if (students[i].getAvg() > max.getAvg()) max = students[i];
            if (students[i].getAvg() < min.getAvg()) min = students[i];
            switch (students[i].getRank()) {
                case "Gioi": g++; break;
                case "Kha": k++; break;
                case "Trung binh": tb++; break;
                default: y++;
            }
        }
        System.out.println("Gioi: " + g + ", Kha: " + k + ", Trung binh: " + tb + ", Yeu: " + y);
        System.out.println("Cao nhat: " + max.getName());
        System.out.println("Thap nhat: " + min.getName());
        System.out.printf("DTB chung: %.2f\n", sum / count);
    }
}


import java.util.*;

public class btth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();
        while (true) {
            System.out.println("===== QUAN LY SINH VIEN =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi");
            System.out.println("3. Tim kiem");
            System.out.println("4. Cap nhat");
            System.out.println("5. Xoa");
            System.out.println("6. Sap xep");
            System.out.println("7. Thong ke");
            System.out.println("8. Thoat");
            int c = Integer.parseInt(sc.nextLine());
            if (c == 8) break;
            switch (c) {
                case 1:
                    System.out.print("Ma: "); String id = sc.nextLine();
                    if (sm.exists(id)) break;
                    System.out.print("Ten: "); String name = sc.nextLine();
                    System.out.print("Tuoi: "); int age = Integer.parseInt(sc.nextLine());
                    System.out.print("GT: "); String g = sc.nextLine();
                    System.out.print("Toan: "); double m = Double.parseDouble(sc.nextLine());
                    System.out.print("Ly: "); double p = Double.parseDouble(sc.nextLine());
                    System.out.print("Hoa: "); double h = Double.parseDouble(sc.nextLine());
                    sm.add(new Student(id, name, age, g, m, p, h));
                    break;
                case 2: sm.showAll(); break;
                case 3:
                    System.out.print("Tu khoa: "); sm.findByName(sc.nextLine()); break;
                case 4:
                    System.out.print("Ma: "); int idx = sm.findById(sc.nextLine());
                    if (idx != -1) {
                        System.out.print("Ten moi: "); name = sc.nextLine();
                        System.out.print("Tuoi: "); age = Integer.parseInt(sc.nextLine());
                        System.out.print("Toan: "); m = Double.parseDouble(sc.nextLine());
                        System.out.print("Ly: "); p = Double.parseDouble(sc.nextLine());
                        System.out.print("Hoa: "); h = Double.parseDouble(sc.nextLine());
                        sm.update(idx, name, age, m, p, h);
                    }
                    break;
                case 5:
                    System.out.print("Ma: "); idx = sm.findById(sc.nextLine());
                    if (idx != -1) sm.delete(idx);
                    break;
                case 6:
                    sm.sortByAvgDesc(); break;
                case 7:
                    sm.statistics(); break;
            }
        }
    }
}
