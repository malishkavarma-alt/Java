package week5;

class MalishkaDad {
    void laddu() {
        System.out.println("Malishkadad Won");
    }
}
class Malishka extends MalishkaDad {
    void laddu() {
        System.out.println("Malishka Won");
    }
    void jumkha() {
        System.out.println("Lakme");
    }

}

public class runtimePolymorphismEx {
    static void main(String[] args) {
//        MalishkaDad obj1 = new MalishkaDad();
//        Malishka obj2 = new Malishka();

        MalishkaDad obj = new Malishka();
        obj.laddu();
        Malishka obj3 = new Malishka();
        obj3.jumkha();

    }
}
/*
MalishkaDad obj = new Malishka
reference         actual obj
 */