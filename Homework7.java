package cop2800;

public class Homework7 {

	public static void main(String[] args) {
		//(weight, age, height, name, breed)
		Dog coco = new Dog(10, 7, 12, "Coco", "chihuahua");
		System.out.println(coco);
		
		//(weight, age, height, name, lives remaining)
		Cat phoenix = new Cat(13, 10, 12, "Phoenix", 8);
		System.out.println(phoenix);
		
		//(weight, age, height, wingspan, species, fly)
		Bird chirp = new Bird(2, 5, 20, 36.0, "Red-Tailed Hawk", true);
		System.out.println(chirp);

	}

}
