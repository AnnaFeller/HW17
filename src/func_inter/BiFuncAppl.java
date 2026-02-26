package func_inter;


import java.util.function.BiFunction;


public class BiFuncAppl {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> addFunction = new AddOperation();
        int res = addFunction.apply(4, 15);
        System.out.println("res = "+ res);
    }}
