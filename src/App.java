import java.util.Scanner;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        CafeService service = new CafeService();

        service.addMenuItem(new MenuItem(1, "Menengiç Kahvesi", "İçecek", 85.0, 15));
        service.addMenuItem(new MenuItem(2, "Filtre Kahve", "İçecek", 75.0, 20));
        service.addMenuItem(new MenuItem(3, "San Sebastian Cheesecake", "Tatlı", 160.0, 2)); //Kritik stok testi için başlangıçta 2 adet eklendi.
        service.addMenuItem(new MenuItem(4, "Tiramisu", "Tatlı", 145.0, 10));
        service.addMenuItem(new MenuItem(5, "Acılı Tavuk Kanat", "Yiyecek", 240.0, 8));

        Scanner scanner = new Scanner(System.in);
        
        while(true){
            System.out.println("\n=== KAFE SİPARİŞ SİSTEMİ ===");
            System.out.println("1. Kategoriye Göre Menü Listele");
            System.out.println("2. Masaya Sipariş Ekle");
            System.out.println("3. Masa Hesabı Görüntüle");
            System.out.println("4. Kritik Stok Uyarıları");
            System.out.println("0. Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // nextInt() sonrası kalan Enter (\n) karakterini temizler

            switch (choice){
                case 1: 
                    System.out.println("Lütfen listelemek istediğiniz kategoriyi giriniz : ");
                    String category = scanner.nextLine();
                    List<MenuItem> items = service.getItemsByCategory(category);

                    if(items.isEmpty()){
                        System.out.println("Bu kategoride stokta ürün bulunamadı.");
                    } else {
                        items.forEach(item -> System.out.println(item));
                    }
                    break;

                case 2:
                    System.out.println("Lütfen sipariş oluşturmak istediğiniz masa numarasını giriniz: ");
                    int tableNo = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Lütfen sipariş vermek istediğiniz ürünün ID'sini giriniz: ");
                    int itemId = scanner.nextInt();
                    scanner.nextLine();

                    try {
                        service.placeOrder(tableNo, itemId);
                        System.out.println("Sipariş başarıyla Masa " + tableNo + " hesabına eklendi.");
                    } catch (RuntimeException e) {
                        System.out.println("HATA : " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Lütfen hesabını görüntülemek istediğiniz masa numarasını giriniz: ");
                    int billTable = scanner.nextInt();
                    scanner.nextLine();
                    double totalBill = service.calculateTableBill(billTable);
                    System.out.println("Masa " + billTable + " Güncel Hesabı " + totalBill + " TL.");
                    break;

                case 4:
                    List<String> warnings = service.getLowStockWarnings(3);
                    if(warnings.isEmpty()){
                        System.out.println("Kritik stok seviyesinde ürün bulunmuyor.");
                    } else {
                        warnings.forEach(warning -> System.out.println(warning));
                    }
                    break;

                case 0:
                    System.out.println("Sistem kapatılıyor...");
                    scanner.close();
                    return; //main metodunu ve döngüyü sonlandırır.
                
                default:
                    System.out.println("Geçersiz seçim! Lütfen 0-4 arası bir değer girin.");
            }
        }
    }
}
