package week4;

class GrangMother {
    void chubby() {
        System.out.println("chubbiness");
    }
}
class Mother extends GrangMother {

}
class Daughter extends Mother {
    void chubby() {
        System.out.println("more chubbiness");
    }
}
public class FamilyEx {
    static void main(String[] args) {

        Daughter obj = new Daughter();
        obj.chubby();
    }
}
