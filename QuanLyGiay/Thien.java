import java.io.*;
import java.util.*;

class Giay {
    String ten;
    String thuongHieu;
    int size;
    int soLuong;
    double gia;

    public Giay(String ten, String thuongHieu, int size, int soLuong, double gia) {
        this.ten = ten;
        this.thuongHieu = thuongHieu;
        this.size = size;
        this.soLuong = soLuong;
        this.gia = gia;
    }

    @Override
    public String toString() {
        return ten + ";" + thuongHieu + ";" + size + ";" + soLuong + ";" + gia;
    }

    public static Giay fromString(String line) {
        String[] parts = line.split(";");
        if (parts.length == 5) {
            return new Giay(parts[0], parts[1], Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]), Double.parseDouble(parts[4]));
        }
        return null;
    }
}

public class Thien {
    static final String FILE_NAME = "data.txt";
    static ArrayList<Giay> dsGiay = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        docFile();
        while (true) {
            inMenu();
            System.out.print("Nhap lua chon: ");
            String chon = sc.nextLine();

            switch (chon) {
                case "1": themGiay(); break;
                case "2": hienThi(); break;
                case "3": timKiem(); break;
                case "4": xoaGiay(); break;
                case "5": suaGiay(); break;
                case "6": thongKe(); break;
                case "0":
                    luuFile();
                    System.out.println("\nCam on da su dung chuong trinh!");
                    System.exit(0);
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }

    // --- MENU CANH GIUA DEP ---
    static void inMenu() {
        System.out.println("\t╔════════════════════════════════════════════════════════╗");
        System.out.println("\t║====>          CHUONG TRINH QUAN LY KHO GIAY        <===║");
        System.out.println("\t╠════════════════════════════════════════════════════════╣");
        System.out.println("\t║*****             1. Them giay                     *****║");
        System.out.println("\t║*******           2. Hien thi danh sach         ********║");
        System.out.println("\t║**********        3. Tim kiem giay            **********║");
        System.out.println("\t║*************     4. Xoa giay               ************║");
        System.out.println("\t║**********        5. Sua thong tin giay       **********║");
        System.out.println("\t║*******           6. Thong ke tong so luong      *******║");
        System.out.println("\t║*****             0. Thoat                          ****║");
        System.out.println("\t╚════════════════════════════════════════════════════════╝");
    }

    // --- THEM GIAY ---
    static void themGiay() {
        System.out.println("\n=== THEM GIAY MOI ===");
        System.out.print("Ten giay: ");
        String ten = sc.nextLine();
        System.out.print("Thuong hieu: ");
        String thuongHieu = sc.nextLine();
        System.out.print("Size: ");
        int size = Integer.parseInt(sc.nextLine());
        System.out.print("So luong: ");
        int soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("Gia: ");
        double gia = Double.parseDouble(sc.nextLine());

        dsGiay.add(new Giay(ten, thuongHieu, size, soLuong, gia));
        luuFile();
        System.out.println(" Da them giay thanh cong!");
    }

    // --- HIEN THI DANH SACH ---
    static void hienThi() {
        System.out.println("\t╔════════════════════════════════════════════════════════╗");
        System.out.println("\t║                   DANH SACH GIAY TRONG KHO             ║");
        System.out.println("\t╚════════════════════════════════════════════════════════╝");

        if (dsGiay.isEmpty()) {
            System.out.println("Kho trong, chua co giay nao!");
            return;
        }

        System.out.printf("%-5s %-20s %-15s %-7s %-8s %-15s\n",
                "STT", "Ten giay", "Thuong hieu", "Size", "SL", "Gia");
        System.out.println("====================================================================");

        int i = 1;
        for (Giay g : dsGiay) {
            String giaFormat = String.format("%,.0f VND", g.gia);
            System.out.printf("%-5d %-20s %-15s %-7d %-8d %-15s\n",
                    i++, g.ten, g.thuongHieu, g.size, g.soLuong, giaFormat);
        }
    }

    // --- TIM KIEM GIAY ---
    static void timKiem() {
        System.out.print("\nNhap ten giay can tim: ");
        String key = sc.nextLine().toLowerCase();
        ArrayList<Giay> ketQua = new ArrayList<>();

        for (Giay g : dsGiay) {
            if (g.ten.toLowerCase().contains(key)) {
                ketQua.add(g);
            }
        }

        if (ketQua.isEmpty()) {
            System.out.println(" Khong tim thay giay nao!");
            return;
        }

        System.out.println("\t╔════════════════════════════════════════════════════════╗");
        System.out.println("\t║          DANH SACH GIAY TIM THAY TRONG KHO             ║");
        System.out.println("\t╚════════════════════════════════════════════════════════╝");

        System.out.printf("%-5s %-20s %-15s %-7s %-8s %-15s\n",
                "STT", "Ten giay", "Thuong hieu", "Size", "SL", "Gia");
        System.out.println("====================================================================");

        int i = 1;
        for (Giay g : ketQua) {
            String giaFormat = String.format("%,.0f VND", g.gia);
            System.out.printf("%-5d %-20s %-15s %-7d %-8d %-15s\n",
                    i++, g.ten, g.thuongHieu, g.size, g.soLuong, giaFormat);
        }
    }

    // --- XOA GIAY ---
    static void xoaGiay() {
        System.out.print("\nNhap ten giay muon xoa: ");
        String ten = sc.nextLine().toLowerCase();
        boolean removed = dsGiay.removeIf(g -> g.ten.toLowerCase().equals(ten));
        if (removed) {
            luuFile();
            System.out.println(" Da xoa thanh cong!");
        } else {
            System.out.println(" Khong tim thay giay!");
        }
    }

    // --- SUA GIAY ---
    static void suaGiay() {
        System.out.println("\t╔════════════════════════════════════════════════════════╗");
        System.out.println("\t║                   DANH SACH GIAY TRONG KHO             ║");
        System.out.println("\t╚════════════════════════════════════════════════════════╝");

        if (dsGiay.isEmpty()) {
            System.out.println("Kho trong, chua co giay nao!");
            return;
        }

        System.out.printf("%-5s %-20s %-15s %-7s %-8s %-15s\n",
                "STT", "Ten giay", "Thuong hieu", "Size", "SL", "Gia");
        System.out.println("====================================================================");

        int i = 1;
        for (Giay g : dsGiay) {
            String giaFormat = String.format("%,.0f VND", g.gia);
            System.out.printf("%-5d %-20s %-15s %-7d %-8d %-15s\n",
                    i++, g.ten, g.thuongHieu, g.size, g.soLuong, giaFormat);
        }
        System.out.print("\nNhap ten giay muon sua: ");
        String ten = sc.nextLine().toLowerCase();
        for (Giay g : dsGiay) {
            if (g.ten.toLowerCase().equals(ten)) {
                System.out.print("Ten moi (bo trong neu giu nguyen): ");
                String tenMoi = sc.nextLine();
                if (!tenMoi.isEmpty()) g.ten = tenMoi;

                System.out.print("Thuong hieu moi (bo trong neu giu nguyen): ");
                String thMoi = sc.nextLine();
                if (!thMoi.isEmpty()) g.thuongHieu = thMoi;

                System.out.print("Size moi: ");
                String sMoi = sc.nextLine();
                if (!sMoi.isEmpty()) g.size = Integer.parseInt(sMoi);

                System.out.print("So luong moi: ");
                String slMoi = sc.nextLine();
                if (!slMoi.isEmpty()) g.soLuong = Integer.parseInt(slMoi);

                System.out.print("Gia moi: ");
                String gMoi = sc.nextLine();
                if (!gMoi.isEmpty()) g.gia = Double.parseDouble(gMoi);

                luuFile();
                System.out.println(" Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println(" Khong tim thay giay!");
    }

    // --- THONG KE ---
static void thongKe() {
    if (dsGiay.isEmpty()) {
        System.out.println("Kho trong, khong co du lieu de thong ke!");
        return;
    }

    System.out.println("\n\t╔════════════════════════════════════════════════════════╗");
    System.out.println("\t║                 THONG KE GIAY CO TRONG KHO             ║");
    System.out.println("\t╚════════════════════════════════════════════════════════╝");

    System.out.printf("%-5s %-20s %-15s %-10s %-10s\n",
            "STT", "Ten giay", "Thuong hieu", "Size", "So luong");
    System.out.println("====================================================================");

    int i = 1;
    int tongSL = 0;
    for (Giay g : dsGiay) {
        System.out.printf("%-5d %-20s %-15s %-10d %-10d\n",
                i++, g.ten, g.thuongHieu, g.size, g.soLuong);
        tongSL += g.soLuong;
    }

    System.out.println("====================================================================");
    System.out.printf("Tong so luong giay co trong kho: %d\n", tongSL);
}

    // --- LUU FILE ---
    static void luuFile() {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(FILE_NAME), "UTF-8"))) {
            for (Giay g : dsGiay) {
                bw.write(g.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    // --- DOC FILE ---
    static void docFile() {
        dsGiay.clear();
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                new FileInputStream(f), "UTF-8"))) {
            String line;
            while ((line = br.readLine()) != null) {
                Giay g = Giay.fromString(line);
                if (g != null) dsGiay.add(g);
            }
        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }
}
