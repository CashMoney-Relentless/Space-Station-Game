class Item {
   private final String name;
   private final String description;

   public Item(String name, String description) {
      this.name = name;
      this.description = description;
   }

   public String getName() { return name; }
   public String getDescription() { return description; }

   /**
    * Hook: customize item behavior (unlock doors, heal, etc.)
    * Return a message to print, or null for default.
    */
   public String use(UseContext ctx) {
       // Example placeholder behavior:
       // if ("key".equalsIgnoreCase(name) && "desk".equalsIgnoreCase(ctx.target())) { ... }

       if (name.equals("AMM") && ctx.target().equals("c.a.m.")) {

           return "You use the " + name + (ctx.target() != null ? " on " + ctx.target() : "C.A.M.") + ". \nHe blew up. \nYou are a sick one aren't you!!";
       }

       if (name.equals("circutboard") && ctx.target().equals("corestation")) {
           System.out.println("You Win!!!!");
           System.out.println("Wait");
           System.out.println("why did i think it would be this easy");
           System.out.println("You died!");
           System.exit(0);
       }

       if (name.equals("Keycard")&&ctx.target().equals("sq4")) {
           Item circutboard = new Item("circutboard", "A circutboard.");
           ctx.player().getCurrentRoom().addItem(circutboard);
           return "You opened the room and found the core station circutboard, now you can use the AMM and the circut board to fix the core and power on the station";
       } else {
           return "You use the " + name + (ctx.target() != null ? " on the" + ctx.target() : ". It did nothing") + ".";
       }
   }
}