package week4;

class GoogleAccount {
    private int id;
    private String pwd;

    public GoogleAccount(String pwd, int id) {
        this.pwd = pwd;
        this.id = id;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public int getId() {
        return id;
    }
}

public class GoogleEx {
    static void main(String[] args) {

        GoogleAccount obj = new GoogleAccount("iktgmktg",537);
        System.out.println(obj.getId());

        obj.setPwd("23456");

    }
}
