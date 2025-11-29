package org.learningjava.oop;

public abstract class Person {
    protected String name;
    protected int age;
    protected String occupation;

    public Person(String name, int age, String occupation) {
        this.name = name;
        this.age = age;
        this.occupation = occupation;
    }

    public abstract void showInfo();

    protected void showPersonInfo() {
        System.out.print("\n=-=-=- Person Info -=-=-=");
        System.out.printf("\nName: %s", this.name);
        System.out.printf("\nAge: %d", this.age);
        System.out.printf("\nOccupation: %s", this.occupation);
    }
}