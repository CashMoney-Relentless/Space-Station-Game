import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

class Player {
   private final String name;
   private Room currentRoom;
   private final Inventory inventory = new Inventory();

   // Visited rooms
   private final Set<String> visitedRooms = new HashSet<>();

   public Player(String name, Room startRoom) {
      this.name = name;
      setCurrentRoom(startRoom); // ensures first room is marked visited
   }

   public String getName() { return name; }
   public Room getCurrentRoom() { return currentRoom; }

   public void setCurrentRoom(Room room) {
      this.currentRoom = room;
      visitedRooms.add(room.getName().toLowerCase());
   }

   public Inventory getInventory() { return inventory; }

   public boolean hasVisited(Room room) {
      return visitedRooms.contains(room.getName().toLowerCase());
   }

   public Set<String> getVisitedRooms() {
      return Collections.unmodifiableSet(visitedRooms);
   }
}