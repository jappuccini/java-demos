package java1.polymorphy;

public class Cat extends Animal {

  @Override
  public void makeSound() {
    System.out.println("Miau!");
  }

  public void meow() {
    System.out.println("Miau!");
  }
}
