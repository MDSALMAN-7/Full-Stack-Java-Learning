package com.covariant;

//Parent class
class Animal {

 // Parent method Animal type ka object return karta hai
 public Animal getAnimal() {
     System.out.println("Animal method called");

     // Animal ka object return kar rahe hain
     return new Animal();
 }
}

//Child class
class Dog extends Animal {

 // Parent ke method ko override kar rahe hain
 // Parent Animal return karta hai, lekin Child Dog return kar raha hai
 // Dog, Animal ka child hai, isliye ye allowed hai
 @Override
 public Dog getAnimal() {
     System.out.println("Dog method called");

     // Dog ka object return kar rahe hain
     return new Dog();
 }
}

//Main class
public class Driver {

 public static void main(String[] args) {

     // Dog class ka object bana rahe hain
     Dog d = new Dog();

     // Dog class ka overridden method call hoga
     // Ye method Dog object return karega
     // Isliye hum directly Dog reference mein store kar sakte hain
     d.getAnimal();

     System.out.println("Method completed");
 }
}
