package week5;

class Ammama{

}
class Amma extends Ammama{

}
class daughter extends Amma{

}
public class InstanceOfExample {
    static void main(String[] args) {
        daughter obj = new daughter();

        System.out.println(obj instanceof daughter);
        System.out.println(obj instanceof Ammama);
        System.out.println(obj instanceof Amma);

        Ammama obj1 = new Amma();

        System.out.println();

        System.out.println(obj1 instanceof daughter);
        System.out.println(obj1 instanceof Ammama);
        System.out.println(obj1 instanceof Amma);
    }
}


/*
Instanceof is an operator used to check whether an object belongs to
a paticular class, subclass, or implements a paticular interface.

instanceof checks the actual object type,
not just the reference variable type
 */