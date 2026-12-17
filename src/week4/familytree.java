package week4;

class Grandmom{
    void hair() {
        System.out.println("long hair");
    }
}
class mother extends Grandmom{

}
class daughter extends mother{

}

public class familytree {
    static void main(String[] args) {
        daughter obj = new daughter();
        obj.hair();
    }
}
