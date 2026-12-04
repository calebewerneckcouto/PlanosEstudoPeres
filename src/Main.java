import java.util.HashMap;
import java.util.HashSet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Produto a = new Produto("1","caneta");
        Produto b = new Produto("1","caneta");


        System.out.println("São iguais?: " + a.equals(b));


        HashSet<Produto> set = new HashSet<>();
        set.add(a);
        set.add(b);
        System.out.println("Tamanho do HashSet: " + set.size());

        // HashMap
        HashMap<Produto, Integer> map = new HashMap<>();
        map.put(a, 10);
        System.out.println("Estoque buscando com b: " + map.get(b));



        }
    }
