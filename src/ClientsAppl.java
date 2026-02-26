import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;


public class ClientsAppl {


    public static void main(String[] args) {
        Map<String, Map<String, Integer>> clients = new TreeMap<>();// key - name of client
        // value - Map where key - name of product and value - quantity
        // Anna ={ apple=3, bread=10, milk=2}
        // Anton={ meat=10, bread=10, milk=2}
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter: name of client product quantity (or 'exit' to finish)");
        System.out.println("For example>> Anna apple 3");
        while (true) {
            System.out.println(">> ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit"))
                break;
            if (line.isBlank())
                continue;
            String[] parts = line.split("\\s+");
            if (parts.length != 3) {
                System.out.println("Wrong format!!! Enter: name of client product quantity (or 'exit' to finish)");
                System.out.println("For example>> Anna apple 3");
                continue;
            }
            String name = parts[0];
            String prName = parts[1];
            int count;
            try {
                count = Integer.parseInt(parts[2]);
            } catch (NumberFormatException e) {
                System.out.println("Quantity must be an integer!! like 1 2 3  100");
                continue;
            }
            if (count < 0) {
                System.out.println("Quantity must be >0 !! like 1 2 3  100");
                continue;
            }
            Map<String, Integer> products = clients.get(name);
            if (products == null) {
                products = new TreeMap<>();
                clients.put(name, products);
            }
            int oldCount = products.getOrDefault(prName, 0);
            products.put(prName, oldCount + count);


        }
        sc.close();
        System.out.println("\n=============summary================");
        for (Map.Entry<String, Map<String, Integer>> clEntry : clients.entrySet()) {
            String clientName = clEntry.getKey();
            Map<String, Integer> prs = clEntry.getValue();
            System.out.println("Client: "+ clientName);
            for (Map.Entry<String, Integer> prEntry : prs.entrySet()) {
                String pr = prEntry.getKey();
                Integer totalCount = prEntry.getValue();
                System.out.printf("\t%s->%d\n", pr, totalCount);
            }
            System.out.println();
        }
//		System.out.println(clients);
    }


}

