package week2;

public class StringExample1 {
    static void main(String[] args) {

        String s =new String("Tanish");
        String z = new String("Tanish");
        System.out.println(s == z);

    }
}
/*
String is immutable, it creates new object
2 ways to create object
1. String Literal
2. New keyword

== checks address reference
.equals checks content value
 */