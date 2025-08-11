public class Main {
    public static void main(String[] args) {
        PhoneManagement pm = new PhoneManagement();
        java.util.Scanner sc = new java.util.Scanner(System.in);

        while (true) {
            System.out.println("\n--- CHƯƠNG TRÌNH QUẢN LÝ ĐIỆN THOẠI ---");
            System.out.println("1. Thêm mới");
            System.out.println("2. Xóa");
            System.out.println("3. Xem danh sách");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": pm.add(); break;
                case "2":
                    try {
                        pm.delete();
                    } catch (NotFoundProductException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "3": pm.display(); break;
                case "4": pm.search(); break;
                case "5":
                    System.out.println("Thoát!");
                    return;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}
