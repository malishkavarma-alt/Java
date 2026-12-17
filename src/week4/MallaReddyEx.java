package week4;

class MallaReddy {
    private int id;
    private String name;

    public MallaReddy(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class MallaReddyEx {
    static void main(String[] args) {
        MallaReddy obj = new MallaReddy(537,"malishka");

        System.out.println(obj.getId());
        System.out.println(obj.getName());
    }

}

