import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.Map;

public class CafeService {
    private List<MenuItem> menu = new ArrayList<>();
    private Map<Integer , List<MenuItem>> orders = new HashMap<>();

    public void placeOrder(int tableNo, int itemId){
        MenuItem item = findItemById(itemId).orElseThrow(() -> new RuntimeException("Bu ID'ye sahip bir ürün bulunamadı! ")); //placeOrder çağrılırken exception handling olması gerekiyor.
        if(item.getStock() <= 0){
            throw new RuntimeException("Ürün stokta kalmadı.");
        } else {
            item.setStock(item.getStock() - 1);
        }
        
        orders.computeIfAbsent(tableNo , k -> new ArrayList<>()).add(item);
    }

    public double calculateTableBill(int tableNo){
        return orders.getOrDefault(tableNo, new ArrayList<>())
                     .stream()
                     .mapToDouble(item -> item.getPrice()).sum();
    }

    public List<String> getLowStockWarnings(int threshold){
        return menu.stream()
                   .filter(item -> item.getStock() <= threshold)
                   .map(item -> "UYARI : " + item.getName() + " stoğu kritik seviyede! (Kalan Stok : " + item.getStock() + ") ")
                   .collect(Collectors.toList()); 
    }


    public void addMenuItem(MenuItem item){
        menu.add(item);
    }

    public List<MenuItem> getItemsByCategory(String category){
            return menu.stream()
                       .filter(p -> p.getCategory().equalsIgnoreCase(category) && p.getStock() > 0)
                       .collect(Collectors.toList());
    }

    public Optional<MenuItem> findItemById(int id){
        return menu.stream()
                   .filter(p -> p.getId() == id)
                   .findFirst();  
    }
}
