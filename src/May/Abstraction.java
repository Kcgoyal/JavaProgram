package May;


abstract class Animal{
	abstract void sound();
}

class dog extends Animal{

	@Override
	void sound() {
		System.out.println("Dog is Barking");
		
		
	}
}

interface cat{
	void walk();
}

class lizards implements cat{

	@Override
	public void walk() {
		System.out.println("cat is running");
	}
	
}

public class Abstraction {

	public static void main(String[] args) {
			dog animal = new dog();
			lizards cat = new lizards();
			
			
			animal.sound();
			cat.walk();
		
	}

}
