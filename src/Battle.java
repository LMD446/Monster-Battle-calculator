
public class Battle {
	
    public static void main(String[] args) {
        Monster giant = new Monster(100, 15); // Giant with health 100 and strength 15
        Monster ogre = new Monster(60, 25);   // Ogre with health 60 and strength 25
        
        //Sets round to One initially
        int round = 1;
        
        //Headers to organize table
        System.out.println("Round 			Giant Health			Ogre Health");
        
        //Shows health and checks if they are still alive
        while (giant.isAlive() && ogre.isAlive()) {
            System.out.println(round);
            System.out.println("			" + giant.getHealth() + "		" + ogre.getHealth());
            
            // Giant attacks Ogre
            double giantDamage = giant.attack();
            ogre.damage(giantDamage);
            
            
            // Ogre attacks Giant
            double ogreDamage = ogre.attack();
            giant.damage(ogreDamage);
            
            //Adds number to rounds
            round++;
        }
        
        //Checks which one is alive or neither
        System.out.println("BATTLE FINISHED!");
        if (giant.isAlive() && ogre.isAlive()) {
            System.out.println("Both have died.");
        } else if (!giant.isAlive()) {
            System.out.println("The ogre has won!");
        } else {
            System.out.println("The giant has won!");
        }
    }
}