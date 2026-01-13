import java.util.ArrayList;
import java.util.List;

class World {
   private Room startRoom;

   // keep track of all rooms
   private final List<Room> allRooms = new ArrayList<>();

   public Room getStartRoom() {
      return startRoom;
   }

   private void register(Room room) {
      allRooms.add(room);
   }

   public void buildSampleWorld() {
      Room squ = new Room("Janitorial Sleeping Quarter", "A dusty room with a flickering light.");
      Room h1 = new Room("HALL", "Quiet, Dark hallway");
       Room h2 = new Room("HALL", "Quiet, Dark hallway");
       Room h3 = new Room("HALL", "Quiet, Dark hallway");
       Room strm = new Room("Storage Room", "Damp room, with cleaning supplies");
       Room h4 = new Room("HALL", "Quiet, Dark hallway");
       Room ammr = new Room("AMM Service Room", "AMM, maybe you can get one.");
       Room h5 = new Room("HALL", "Quiet, Dark hallway");
       Room TS = new Room("WELCOME TO THE TRAIN STATION", "Big, damp, empty Train station, not sure how they fit it on base");
       Room osq = new Room("WELCOME TO THE SLEEPING QUARTERS", "The Facility sleeping quarters");
       Room h11 = new Room("HALL", "Quiet, Dark hallway");
       Room sq1 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room h12 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room sq2 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room h13 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room SQ3 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room h15 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room SQ4 = new Room("Sleeping Quarter Door", "I need a keycard to enter");
       Room h16 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room sq5 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room h17 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room sq6 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room sq7 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room h14 = new Room("Sleeping Quarter", "Quiet, scary room");
       Room corestation = new Room("Core Station", "Empty reception, with an eerie vibe");








      register(squ);
      register(h1);
      register(h2);
       register(h3);
       register(strm);
       register(h4);
       register(ammr);
       register(h5);
       register(TS);
       register(osq);
       register(h11);
       register(h12);
       register(sq2);
       register(h13);
       register(h14);
       register(SQ3);
       register(h15);
       register(SQ4);
       register(h16);
       register(sq5);
       register(h17);
       register(sq6);
       register(sq7);
       register(corestation);






      squ.setExit("Forward", h1);
       h1.setExit("Back", squ);
      h1.setExit("Forward", h2);
       h2.setExit("Back", h1);
      h2.setExit("Forward", h3);
       h3.setExit("Back", h2);
      h3.setExit("StorageRoom", strm);
      strm.setExit("Back", h4);
       h4.setExit("Back", strm);
       h4.setExit("AMMCloset", ammr);
       ammr.setExit("Back", h5);
      h5.setExit("TrainStation", TS);
       TS.setExit("Back", h5);
       TS.setExit("corestation", corestation);
       corestation.setExit("Back", TS);
       osq.setExit("Back", TS);
       TS.setExit("SleepingQuarters", osq);
       osq.setExit("Forward", h11);
       h11.setExit("Back", osq);
       h11.setExit("Forward", h12);
       h12.setExit("Back", h11);
       h12.setExit("SQ3", SQ3);
       SQ3.setExit("Back", h13);
       h13.setExit("SQ4", SQ4);
       SQ4.setExit("Back", h11);
       h15.setExit("Forward", h16);
       h16.setExit("Back", h15);
      

      squ.addItem(new Item("Light", "A light"));
      squ.addItem(new Item("Keycard", "A thin plastic card"));
       ammr.addItem(new Item("AMM", "AMM"));

      NPC cam = new NPC("C.A.M.", "COOL AWESOME MACHINE | The helpful navigation robot.")
              .withDialogue("Good evening. How may I assit you?")
              .withDialogue("Hi");
      h1.addNpc(cam);

      startRoom = squ;
   }

   // map display
   public String getMap(Player player) {
      StringBuilder sb = new StringBuilder("=== MAP ===\n");

      boolean anyRoomsShown = false;

      for (Room room : allRooms) {
         if (!player.hasVisited(room)) {
            continue; // skip unvisited rooms
         }

         anyRoomsShown = true;

         sb.append("- ").append(room.getName());

         if (room == player.getCurrentRoom()) {
            sb.append("  <-- You are here");
         }

         sb.append("\n");
      }

      if (!anyRoomsShown) {
         sb.append("You have not explored any rooms yet.\n");
      }

      return sb.toString();
   }

}

