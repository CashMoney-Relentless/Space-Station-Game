
import java.util.HashMap;
import java.util.Map;

class Room {
   private final String name;
   private final String description;

   private final Map<String, Room> exits = new HashMap<>();
   private final Map<String, Item> items = new HashMap<>();
   private final Map<String, NPC> npcs = new HashMap<>();

   public Room(String name, String description) {
      this.name = name;
      this.description = description;
   }

   public String getName() {
      return name;
   }

   public void setExit(String direction, Room neighbor) {
      exits.put(direction.toLowerCase(), neighbor);
   }

   public Room getExit(String direction) {
      return exits.get(direction.toLowerCase());
   }

   public void addItem(Item item) {
      items.put(item.getName().toLowerCase(), item);
   }

   public Item removeItem(String itemName) {
      return items.remove(itemName.toLowerCase());
   }

   public Item getItem(String itemName) {
      return items.get(itemName.toLowerCase());
   }

   public void addNpc(NPC npc) {
      npcs.put(npc.getName().toLowerCase(), npc);
   }

   public NPC getNpc(String npcName) {
      return npcs.get(npcName.toLowerCase());
   }

   public void onEnter(Player player) {
      // Triggered when player enters the room
      // Example: start a puzzle, spawn an NPC, change description, etc.
   }

   public String getLongDescription() {
      StringBuilder sb = new StringBuilder();
      sb.append(" You are in the ").append(name).append("\n");
      sb.append(description).append("\n");

      if (!items.isEmpty()) {
         sb.append("Items: ");
         sb.append(String.join(", ", items.keySet()));
         sb.append("\n");
      }

      if (!npcs.isEmpty()) {
         sb.append("NPCs: ");
         sb.append(String.join(", ", npcs.keySet()));
         sb.append("\n");
      }

      if (!exits.isEmpty()) {
         sb.append("Exits: ");
         sb.append(String.join(", ", exits.keySet()));
         sb.append("\n");
      }

      return sb.toString();
   }
}
