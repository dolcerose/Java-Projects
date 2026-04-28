package cop2800;

public class Animal {

	private int weight;
	private int age;
	private int height;
	
	public Animal(int weight, int age, int height){
		SetWeight(weight);
		SetAge(age);
		SetHeight(height);
	}
	
	public void SetWeight(int weight){
		this.weight = weight;
		}
	
	public int GetWeight() {
		return weight;
	}
	
	public void SetAge(int age) {
		this.age = age;
	}
	
	public int GetAge() {
		return age;
	}
	
	public void SetHeight(int height) {
		this.height = height;
	}
	
	public int GetHeight() {
		return height;
	}
	
	public String toString() {
		return "I am an animal that weighs " + weight + 
				" pounds. I am also " + height + " inches tall"
						+ " and " + age + " years old.";
	}
}