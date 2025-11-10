/**
 * Exercise 30: Game Event System
 * Difficulty: Hard
 * 
 * Learn: Complex event handling with pattern matching
 */
import java.util.*;

public class Exercise30 {
    
    record Position(int x, int y) {}
    record Stats(int health, int mana, int attack, int defense) {}
    
    sealed interface GameObject permits Player, Enemy, Item, NPC {}
    record Player(String name, Position pos, Stats stats, List<String> inventory) implements GameObject {}
    record Enemy(String type, Position pos, Stats stats, boolean isAggressive) implements GameObject {}
    record Item(String name, Position pos, String itemType, int value) implements GameObject {}
    record NPC(String name, Position pos, String dialogue) implements GameObject {}
    
    sealed interface GameEvent permits Move, Attack, Interact, PickUp {}
    record Move(GameObject actor, Position newPos) implements GameEvent {}
    record Attack(GameObject attacker, GameObject target) implements GameEvent {}
    record Interact(GameObject actor, GameObject target) implements GameEvent {}
    record PickUp(GameObject actor, GameObject item) implements GameEvent {}
    
    // TODO: Complete this method using complex pattern matching
    // Process events and return result message:
    // 
    // Move events:
    // - Player moving -> "Player " + name + " moved to (" + x + "," + y + ")"
    // - Enemy moving while aggressive -> "Enemy " + type + " chases to (" + x + "," + y + ")"
    // - Enemy moving while not aggressive -> "Enemy " + type + " wanders to (" + x + "," + y + ")"
    //
    // Attack events:
    // - Player attacks Enemy -> Calculate damage (attacker.attack - target.defense), 
    //   return "Player dealt " + damage + " damage to " + enemy type
    // - Enemy attacks Player when aggressive -> Calculate damage,
    //   return "Enemy " + type + " dealt " + damage + " damage!"
    // - Enemy attacks Player when not aggressive -> "Enemy refuses to fight"
    //
    // Interact events:
    // - Player interacts with NPC -> return NPC dialogue
    // - Player interacts with Item -> "Examine: " + item type + " worth " + value + " gold"
    //
    // PickUp events:
    // - Player picks up Item with value > 100 -> "Picked up valuable " + item name
    // - Player picks up Item -> "Picked up " + item name
    //
    // Default -> "Unknown event"
    public static String processEvent(GameEvent event) {
        // Write your code here
        return "";
    }
    
    public static void main(String[] args) {
        // Test cases
        Player player = new Player("Hero", new Position(0, 0), 
            new Stats(100, 50, 20, 10), List.of());
        Enemy enemy = new Enemy("Goblin", new Position(5, 5), 
            new Stats(50, 0, 15, 5), true);
        Item sword = new Item("Iron Sword", new Position(3, 3), "Weapon", 150);
        NPC merchant = new NPC("Trader Tom", new Position(10, 10), 
            "Welcome to my shop!");
        
        System.out.println(processEvent(new Move(player, new Position(1, 1))));
        // Should print: Player Hero moved to (1,1)
        
        System.out.println(processEvent(new Attack(player, enemy)));
        // Should print: Player dealt 15 damage to Goblin
        
        System.out.println(processEvent(new Interact(player, merchant)));
        // Should print: Welcome to my shop!
        
        System.out.println(processEvent(new PickUp(player, sword)));
        // Should print: Picked up valuable Iron Sword
    }
}
