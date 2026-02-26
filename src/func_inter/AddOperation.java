package func_inter;


import java.util.function.BiFunction;


public class AddOperation implements BiFunction<Integer, Integer, Integer> {


    @Override
    public Integer apply(Integer t, Integer u) {


        return t + u;
    }


}
