
import java.util.HashMap;
import java.util.Map;

class Inventory {
   private final Map<String, Item> items = new HashMap<>();

   public void add(Item item) {
      items.put(item.getName().toLowerCase(), item);
   }

   public Item get(String itemName) {
      return items.get(itemName.toLowerCase());
   }

   public Item remove(String itemName) {
      return items.remove(itemName.toLowerCase());
   }

   public boolean has(String itemName) {
      return items.containsKey(itemName.toLowerCase());
   }

   public String describe() {
      if (items.isEmpty()) return "Your inventory is empty.";
      return "You have: " + String.join(", ", items.keySet());
   }
}
