
import java.util.ArrayList;
import java.util.List;

class NPC {
   private final String name;
   private final String description;
   private final List<String> dialogue = new ArrayList<>();
   private int dialogueIndex = 0;

   public NPC(String name, String description) {
      this.name = name;
      this.description = description;
   }

   public String getName() { return name; }
   public String getDescription() { return description; }

   public NPC withDialogue(String line) {
      dialogue.add(line);
      return this;
   }

   /**
    * Hook: talk logic can branch based on player inventory, flags, etc.
    */
   public String talk(Player player) {
      if (dialogue.isEmpty()) return name + " has nothing to say.";

      String line = dialogue.get(dialogueIndex);
      dialogueIndex = (dialogueIndex + 1) % dialogue.size();
      return name + ": " + line;
   }
}
