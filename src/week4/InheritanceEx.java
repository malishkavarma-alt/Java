package week4;

class Anoop{
    int height() {
        return 510;
    }
}
class Tanish extends Anoop{
    int height() {
        return 511;
    }
}

public class InheritanceEx {
    static void main(String[] args) {

        Tanish obj = new Tanish();
        System.out.println(obj.height());
    }
}
/*
INHERITANCE
Acquiring properties & methods from 1 class to another class

Total 5

Single
Multi level
Hierarchial

Java doesn't support Multiple & Hybrid
 */
