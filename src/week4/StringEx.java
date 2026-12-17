package week4;
class Branches {
    String BranchName;
    int price;
    int employees;

    public Branches(String branchName, int price, int employees) {
        BranchName = branchName;
        this.price = price;
        this.employees = employees;
    }
}
public class StringEx {
    static void main(String[] args) {
        Branches b1 = new Branches("Begumpet", 20, 5);
        Branches b2 = new Branches("Madhapur", 50, 12);
        Branches b3 = new Branches("Kukatpally", 35, 8);

        System.out.println(b1.BranchName + " " + b1.price + " " + b1.employees);
        System.out.println(b2.BranchName + " " + b2.price + " " + b2.employees);
        System.out.println(b3.BranchName + " " + b3.price + " " + b3.employees);
    }

}
