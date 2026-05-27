package Animal;

//Parent Class
class Animal {
 void makeSound() {
     System.out.println("Animal makes a sound");
 }
}

//Child Class
class Dog extends Animal {
 // Overriding the parent class method
 @Override
 void makeSound() {
     System.out.println("Dog barks");
 }


 public static void main(String[] args) {
     Animal myAnimal = new Animal(); 
     Animal myDog = new Dog(); // Upcasting

     myAnimal.makeSound(); // Output: Animal makes a sound
     myDog.makeSound();    // Output: Dog barks
 }}


