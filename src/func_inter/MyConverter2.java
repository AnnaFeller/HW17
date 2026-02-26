package func_inter;


import java.util.function.Function;


public class MyConverter2 implements Function<Integer, String>{


    @Override
    public String apply(Integer t) {

        return t.toString();
    }
    public static void main(String[] args) {
        MyConverter2 con=new MyConverter2();
        String res = con.apply(456);
        System.out.println(res);
    }
}
//В main:
//String res = con.apply(456);
//
//Работает так:
//
//        456.toString() → "456"
