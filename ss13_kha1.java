package ss13;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ss13_kha1 {
    static List<Person> listUser = new ArrayList<>();
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("**************** MENU QUẢN LÝ NGƯỜI DÙNG ****************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");
            System.out.println("*********************************************************");
            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    Person p = new Person();
                    p.inputData(sc);
                    listUser.add(p);
                    System.out.println("Thêm thành công!");
                    break;
                case 2:
                    System.out.print("Nhập email cần xóa: ");
                    String emailDel = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < listUser.size(); i++) {
                        if (listUser.get(i).getEmail().equalsIgnoreCase(emailDel)) {
                            listUser.remove(i);
                            found = true;
                            System.out.println("Đã xóa người dùng.");
                            break;
                        }
                    }
                    if (!found) System.out.println("Không tìm thấy email này!");
                    break;
                case 3:
                    System.out.println("--- DANH SÁCH NGƯỜI DÙNG ---");
                    if (listUser.isEmpty()) System.out.println("Danh sách trống.");
                    for (Person person : listUser) {
                        person.printData();
                    }
                    break;
                case 4:
                    System.exit(0);
                default:
                    break;
            }
        }
    }
    static class Person {
        private String name;
        private String email;
        private String phone;
        public Person(){}
        public Person(String name, String email, String phone) {
            this.name = name;
            this.email = email;
            this.phone = phone;
        }
        public String getName() {return name;}
        public void setName(String name) {this.name = name;}
        public String getEmail() {return email;}
        public void setEmail(String email) {this.email = email;}
        public String getPhone() {return phone;}
        public void setPhone(String phone) {this.phone = phone;}

        void inputData(Scanner sc) {
            System.out.print("Nhập tên: ");
            this.name = sc.nextLine();
            System.out.print("Nhập email: ");
            this.email = sc.nextLine();
            System.out.print("Nhập số điện thoại: ");
            this.phone = sc.nextLine();
        }

        public void printData(){
            System.out.printf("Tên: %-15s | Email: %-20s | SĐT: %-12s\n", name, email, phone);
        }
    }
}
