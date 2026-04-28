package cop2800;

public class Cat extends Animal {
	
	private String name;
	private int lives;
	
	public Cat (int weight, int age, int height, String name, int lives) {
		super(weight, age, height);
		SetName(name);
		SetLives(lives);
	}
	
	public void SetName(String name) {
		this.name = name;
	}
	
	public String GetName() {
		return name;
	}
	
	public void SetLives(int lives) {
		this.lives = lives;
	}
	
	public int GetLives() {
		return lives;
	}
	
	public String toString() {
		return "I am a good cat named " + name + 
				" with " + lives + " lives remaining." +
				" Also, " + super.toString();	
		}
}
