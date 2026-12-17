package week4;

class Student {
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}

public class EncapsulationEx {
    static void main(String[] args) {

        Student obj = new Student();
        obj.setSid(-101);
        obj.setSname("malishka");

        System.out.println(obj.sid);
        System.out.println(obj.sname);

    }
}
/*
ENCAPSULATION
Binding data& methods together in a single entity
(To protect data through methods)
Keep variables private,
access variables through methods(public)
 */