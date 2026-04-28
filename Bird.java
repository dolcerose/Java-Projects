package cop2800;

public class Bird extends Animal {
	
	private double wingspan;
	private String species;
	private boolean fly;
	
	public Bird (int weight, int age, int height, double wingspan, String species, boolean fly) {
		super(weight, age, height);
		SetWingspan(wingspan);
		SetSpecies(species);
		SetFly(fly);
	}

	public void SetWingspan(double wingspan) {
		this.wingspan = wingspan;
	}
	
	public double GetWingspan() {
		return wingspan;
	}
	
	public void SetSpecies(String species) {
		this.species = species;
	}
	
	public String GetSpecies() {
		return species;
	}
	
	public void SetFly(boolean fly) {
		this.fly = fly;
	}
	
	public boolean GetFly() {
		return fly;
	}
	
	public String toString() {
		return "I am a " + species + 
				" with a wingspan of " + wingspan +
				" inches. Also, " + super.toString();	
		}
}
	
