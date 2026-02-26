package func_inter;


import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;


public class SalaryCalculator {
    public static Map<String, Integer> calculatrDepartmentSalaries(List<Employee> emps) {
        Map<String, Integer> depSal = new HashMap<>();
        BiFunction<Integer, Integer, Integer> addSalaries = new BiFunction<Integer, Integer, Integer>() {


            @Override
            public Integer apply(Integer curSalary, Integer newSalary) {


                return curSalary + newSalary;
            }
        };
        for (Employee e : emps) {//Берём каждого сотрудника.
            String dep = e.getDepartment();//String dep = e.getDepartment();
            int salary = e.getSalary();//int salary = e.getSalary();
            if (depSal.containsKey(dep)) { //Если отдел уже есть в Map:
                int curSal = depSal.get(dep);//Получаем текущую сумму:
                depSal.put(dep, addSalaries.apply(curSal, salary));
            } else
                depSal.put(dep, salary); //🔹 Если отдела ещё нет: Просто добавляем первую зарплату.
        }
        return depSal;
    }


    public static void main(String[] args) {
        List<Employee> emps = List.of(new Employee("dep1", 6000), new Employee("dep2", 16000),
                new Employee("dep1", 10000), new Employee("dep1", 26000), new Employee("dep2", 6000),
                new Employee("dep3", 27000), new Employee("dep3", 9000));
        Map<String, Integer> depS = calculatrDepartmentSalaries(emps);
        System.out.println(depS);
    }
}
