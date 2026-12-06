package java1.polymorphy;

public class Dog extends Animal {

  @Override
  public void makeSound() {
    System.out.println("Wuff!");
  }

  public void bark() {
    System.out.println("Wuff!");
  }
}
