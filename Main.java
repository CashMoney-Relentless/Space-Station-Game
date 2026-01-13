
import java.util.*;

record Command(String verb, String arg1, String arg2) {
   public static Command parse(String input) {
      String[] parts = input.trim().split("\\s+");
      String verb = parts[0].toLowerCase();

      String arg1 = parts.length >= 2 ? parts[1] : null;
      String arg2 = parts.length >= 3 ? parts[2] : null;

      // If you want multi-word items (e.g., "brass key"), enhance parsing here.
      return new Command(verb, arg1, arg2);
   }
}

record UseContext(Player player, Room room, String target) { }

public class Main {
   private final Scanner scanner = new Scanner(System.in);

   private World world;
   private Player player;
   private boolean running = true;

   public static void main(String[] args) {
      new Main().run();
   }

   public void run() {
      setup();

      System.out.println("Welcome to the Text Adventure!");
       System.out.println("Find the keycard and start up the security core!");
      System.out.println("Type 'help' for commands.\n");

      while (running) {
         System.out.println(player.getCurrentRoom().getLongDescription());
         System.out.print("Terminal> ");
         String input = scanner.nextLine().trim();
         handleCommand(input);
         System.out.println();
      }

      System.out.println("Thanks for playing!");
   }

   private void setup() {
      world = new World();
      world.buildSampleWorld();

      player = new Player("A2", world.getStartRoom());
   }



   private void handleCommand(String input) {
      if (input.isEmpty()) return;

      Command cmd = Command.parse(input);

      switch (cmd.verb()) {
         case "help" -> printHelp();
         case "look" -> System.out.println(player.getCurrentRoom().getLongDescription());
         case "go" -> doGo(cmd.arg1());
         case "take" -> doTake(cmd.arg1());
         case "drop" -> doDrop(cmd.arg1());
         case "inventory", "inv" -> System.out.println(player.getInventory().describe());
         case "talk" -> doTalk(cmd.arg1());
         case "use" -> doUse(cmd.arg1(), cmd.arg2());
         case "map" -> System.out.println(world.getMap(player));
         case "quit", "exit" -> running = false;
         default -> System.out.println("I don't understand that command.");
      }
   }

   private void printHelp() {
      System.out.println("""
            Commands:
              look
              go <direction>
              take <item>
              drop <item>
              inventory | inv
              talk <npc>
              use <item> [target]
              map
              quit
            """);
   }

   private void doGo(String direction) {
      if (direction == null) {
         System.out.println("Go where?");
         return;
      }

      Room current = player.getCurrentRoom();
      Room next = current.getExit(direction.toLowerCase());
      if (next == null) {
         System.out.println("You can't go that way.");
         return;
      }

      player.setCurrentRoom(next);
      // Hook for room entry events (traps, story, etc.)
      next.onEnter(player);
   }

   private void doTake(String itemName) {
      if (itemName == null) {
         System.out.println("Take what?");
         return;
      }

      Room room = player.getCurrentRoom();
      Item item = room.removeItem(itemName);
      if (item == null) {
         System.out.println("There is no '" + itemName + "' here.");
         return;
      }

      player.getInventory().add(item);
      System.out.println("You take the " + item.getName() + ".");
   }

   private void doDrop(String itemName) {
      if (itemName == null) {
         System.out.println("Drop what?");
         return;
      }

      Item item = player.getInventory().remove(itemName);
      if (item == null) {
         System.out.println("You don't have '" + itemName + "'.");
         return;
      }

      player.getCurrentRoom().addItem(item);
      System.out.println("You drop the " + item.getName() + ".");
   }

   private void doTalk(String npcName) {
      if (npcName == null) {
         System.out.println("Talk to whom?");
         return;
      }

      NPC npc = player.getCurrentRoom().getNpc(npcName);
      if (npc == null) {
         System.out.println("There is no '" + npcName + "' here.");
         return;
      }

      System.out.println(npc.talk(player));
   }

   private void doUse(String itemName, String target) {
      if (itemName == null) {
         System.out.println("Use what?");
         return;
      }

      Item item = player.getInventory().get(itemName);
      if (item == null) {
         System.out.println("You don't have '" + itemName + "'.");
         return;
      }

      // Hook: use item on room / npc / other item
      UseContext ctx = new UseContext(player, player.getCurrentRoom(), target);
      String result = item.use(ctx);

      System.out.println(result == null ? "Nothing happens." : result);
   }
}