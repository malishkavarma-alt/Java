package week5;

class Worker{
    int id;
    String name;

    public Worker(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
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

public class ToStringExample {
    static void main(String[] args) {

        Worker obj = new Worker(101,"Malishka");
        System.out.println(obj);
    }
}
