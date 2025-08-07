public class Monster {

  //Instance variables
  private double health;
  private double strength;

		  //constructors
		  public Monster(double h, double s){//parameter constructors
		    health = h;
		    strength = s;
		  }
		
		  public Monster(){//default constructor
		    health = 50;
		    strength = 10;
		  }
		  
		//getters
			public double getHealth() {
				if (health > 0) {
						return health;
				} else {
					return -health; // Return negative absolute value
				}
			}
  
			//getters
				public double getStrength(){
				return strength;
				}
					
				//setters
				public void setStrength(double strength) {
				this.strength = strength;
				}
					
				public void setHealth(double health) {
				this.health = health;
				}
		  
		  
		  //checks if health is gone
		  public boolean isAlive() {
		    if (health > 0) {
		    	return true;
		    } 
		    else {
		    	return false;
		    }
		  }

	  
	
	//chooses a random number and multiplies by strength
	public double attack() {
	  return strength * Math.random();
	}
	//subtracts health to convey damage
	public void damage(double x){
	  health = health - x;
	}
}