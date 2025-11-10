/**
 * Exercise 30: Advanced Game Character Stats
 * Difficulty: Hard
 * 
 * Learn: RPG game logic with complex calculations
 */
public class Exercise30 {
    
    // TODO: Complete this method using switch expression with yield
    // Calculate character's attack damage based on class, level, and weapon:
    // Warrior: (level * 10) + weapon bonus (Sword: 50, Axe: 60, Hammer: 70)
    // Mage: (level * 8) + weapon bonus (Staff: 40, Wand: 30, Orb: 35) * 1.5 (magic multiplier)
    // Archer: (level * 7) + weapon bonus (Bow: 45, Crossbow: 55, Sling: 25) * 1.2 (range multiplier)
    // Rogue: (level * 9) + weapon bonus (Dagger: 35, Sword: 40, Dual: 50) * 1.3 (crit multiplier)
    // Return as integer (cast double to int)
    public static int calculateDamage(String characterClass, int level, String weapon) {
        // Write your code here
        return 0;
    }
    
    public static void main(String[] args) {
        // Test cases
        System.out.println(calculateDamage("Warrior", 10, "Sword"));    // Should print: 150
        System.out.println(calculateDamage("Mage", 10, "Staff"));       // Should print: 180
        System.out.println(calculateDamage("Archer", 10, "Bow"));       // Should print: 138
        System.out.println(calculateDamage("Rogue", 10, "Dual"));       // Should print: 182
    }
}
