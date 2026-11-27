
package gameTeam;


public class GameTeam {

   
    public static void main(String[] args) {
    
        Team team = new Team();

        Warrior w1 = new Warrior("Elif", 10, 200, 20);
        Mage m1 = new Mage("Buse", 12, 120, 100);
        Healer h1 = new Healer("Elara", 8, 110, 30);

        Warrior invalidWarrior = new Warrior("Elif", 150, -50, 10);

        team.addCharacter(w1);
        team.addCharacter(m1);
        team.addCharacter(h1);
        team.addCharacter(invalidWarrior);

        team.displayTeam();

        Warrior boss = new Warrior("Golem", 20, 500, 30);
        System.out.println("Enemy Appeared: " + boss.getCharacterInfo());

        System.out.println("=== ROUND 1 ===");
        team.attackAll(boss);
        System.out.println("Boss attacks Elif for " + boss.attack(w1) + " damage.");
        System.out.println("Boss attacks Buse for " + boss.attack(m1) + " damage.");
        team.healTeam();

        System.out.println("=== ROUND 2 ===");
        team.attackAll(boss);
        System.out.println("Boss attacks Elif for " + boss.attack(w1) + " damage.");
        team.healTeam();

        System.out.println("oss Status: " + boss.getCharacterInfo());
        team.displayTeam();

        System.out.println("Searching for Buse:");
        GameCharacter found = team.findByName("Buse");
        if (found != null) {
            System.out.println("Found: " + found.getCharacterInfo());
        }

        System.out.println("Removing Elara from the team...");
        team.removeCharacter("Elara");
        team.displayTeam();
    }
}


        
        
        
        
        
        
        
        
    
    

