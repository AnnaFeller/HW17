package func_inter;


import java.util.function.Function;


public class MyConverter implements Function<String, Integer>{
    //вход → String
    //выход → Integer


    public static void main(String[] args) {
        MyConverter con=new MyConverter(); //Создаётся объект.
        int res = con.apply("hello");//Вызывается метод apply:
        System.out.println(res);
    }

//Возьми строку → верни её длину
    @Override
    public Integer apply(String t) {

        return t.length();
    }
}
