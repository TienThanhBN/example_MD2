import model.*;
import java.io.*;
import java.util.*;

public class PhoneManagement {
    private final String FILE_PATH = "data/mobile.csv";
    private Scanner sc = new Scanner(System.in);

    private List<Phone> loadPhones() {
        List<Phone> list = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length < 10) continue;

                int id = Integer.parseInt(p[0]);
                String name = p[1];
                double price = Double.parseDouble(p[2]);
                int qty = Integer.parseInt(p[3]);
                String manufacturer = p[4];
                String type = p[9];

                if ("Genuine".equalsIgnoreCase(type)) {
                    int warrantyTime = Integer.parseInt(p[5]);
                    String warrantyScope = p[6];
                    list.add(new GenuinePhone(id, name, price, qty, manufacturer, warrantyTime, warrantyScope));
                } else {
                    String importCountry = p[7];
                    String status = p[8];
                    list.add(new PortablePhone(id, name, price, qty, manufacturer, importCountry, status));
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
        return list;
    }

    private void savePhones(List<Phone> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Phone p : list) {
                bw.write(p.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    private int getNextId(List<Phone> list) {
        if (list.isEmpty()) return 1;
        return list.get(list.size() - 1).getId() + 1;
    }

    private double inputPositiveDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double val = Double.parseDouble(sc.nextLine());
                if (val > 0) return val;
            } catch (NumberFormatException ignored) {}
            System.out.println("Giá trị phải > 0!");
        }
    }

    private int inputPositiveInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int val = Integer.parseInt(sc.nextLine());
                if (val > 0) return val;
            } catch (NumberFormatException ignored) {}
            System.out.println("Giá trị phải > 0!");
        }
    }

    public void add() {
        List<Phone> list = loadPhones();
        int id = getNextId(list);

        System.out.print("Tên điện thoại: ");
        String name = sc.nextLine().trim();
        double price = inputPositiveDouble("Giá bán: ");
        int qty = inputPositiveInt("Số lượng: ");
        System.out.print("Nhà sản xuất: ");
        String manufacturer = sc.nextLine().trim();

        System.out.println("Loại điện thoại: 1. Chính hãng | 2. Xách tay");
        int type = Integer.parseInt(sc.nextLine());
        Phone phone;

        if (type == 1) {
            int warrantyTime;
            while (true) {
                warrantyTime = inputPositiveInt("Thời gian BH (<=730 ngày): ");
                if (warrantyTime <= 730) break;
                System.out.println("Không quá 730 ngày!");
            }

            String warrantyScope;
            while (true) {
                System.out.print("Phạm vi BH (Toan Quoc/Quoc Te): ");
                warrantyScope = sc.nextLine().trim();
                if (warrantyScope.equalsIgnoreCase("Toan Quoc") || warrantyScope.equalsIgnoreCase("Quoc Te")) break;
                System.out.println("Chỉ Toan Quoc hoặc Quoc Te!");
            }
            phone = new GenuinePhone(id, name, price, qty, manufacturer, warrantyTime, warrantyScope);

        } else {
            String importCountry;
            while (true) {
                System.out.print("Quốc gia xách tay (khác Viet Nam): ");
                importCountry = sc.nextLine().trim();
                if (!importCountry.equalsIgnoreCase("Viet Nam")) break;
                System.out.println("Không được là Viet Nam!");
            }

            String status;
            while (true) {
                System.out.print("Trạng thái (Da sua chua/Chua sua chua): ");
                status = sc.nextLine().trim();
                if (status.equalsIgnoreCase("Da sua chua") || status.equalsIgnoreCase("Chua sua chua")) break;
                System.out.println("Sai giá trị!");
            }
            phone = new PortablePhone(id, name, price, qty, manufacturer, importCountry, status);
        }

        list.add(phone);
        savePhones(list);
        System.out.println("Thêm thành công!");
    }

    public void delete() throws NotFoundProductException {
        List<Phone> list = loadPhones();
        System.out.print("Nhập ID cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());
        Phone found = null;
        for (Phone p : list) {
            if (p.getId() == id) {
                found = p;
                break;
            }
        }
        if (found == null) throw new NotFoundProductException("ID không tồn tại!");

        System.out.print("Xác nhận xóa (YES/NO): ");
        String confirm = sc.nextLine();
        if ("YES".equalsIgnoreCase(confirm)) {
            list.remove(found);
            savePhones(list);
            System.out.println("Đã xóa!");
        } else {
            System.out.println("Hủy xóa.");
        }
    }

    public void display() {
        List<Phone> list = loadPhones();
        if (list.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        list.forEach(System.out::println);
    }

    public void search() {
        System.out.print("Nhập từ khóa (ID hoặc tên): ");
        String keyword = sc.nextLine().toLowerCase();
        List<Phone> list = loadPhones();
        list.stream()
                .filter(p -> String.valueOf(p.getId()).contains(keyword) || p.getName().toLowerCase().contains(keyword))
                .forEach(System.out::println);
    }
}