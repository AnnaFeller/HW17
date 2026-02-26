package func_inter;


import java.util.function.Function;


public class MyConverter3 implements Function<String, String> {


    public static void main(String[] args) {
        MyConverter3 con = new MyConverter3();
        String res = con.apply("hello");
        System.out.println(res);
    }


    @Override
    public String apply(String t) {
        return t.toUpperCase();
    }
}
