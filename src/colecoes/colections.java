package colecoes;

import java.util.*;


/*
Coleção	Tipo	Aceita repetido?	Ordem	Quando usar	Exemplo
ArrayList	List	Sim	Ordem em que você adicionou	É o padrão para listas. Bom para acessar itens pela posição	Lista de compras
LinkedList	List	Sim	Ordem em que você adicionou	Quando você insere ou remove muito no começo ou no fim	Fila de pessoas
HashSet	Set	Não	Sem ordem garantida	Para evitar repetidos e verificar se algo existe	E-mails cadastrados
LinkedHashSet	Set	Não	Ordem em que você adicionou	Para evitar repetidos sem perder a ordem	Páginas visitadas
TreeSet	Set	Não	Sempre ordenado	Para evitar repetidos e manter tudo ordenado	Notas em ordem
HashMap	Map	Chave não repete	Sem ordem garantida	É o padrão para guardar pares chave → valor	Estoque por produto
LinkedHashMap	Map	Chave não repete	Ordem em que você adicionou	Para pares chave → valor na ordem em que entraram	Itens de um pedido
TreeMap	Map	Chave não repete	Chaves ordenadas	Para pares chave → valor ordenados pela chave	Agenda em ordem alfabética
ArrayDeque	Queue / Deque	Sim	Fila ou pilha	Fila: o primeiro a entrar sai primeiro. Pilha: o último a entrar sai primeiro
* */

public class colections {

    public static void main(String[] args) {
        // 1) ArrayList — lista com ordem, aceita repetidos, acesso rápido por índice
        System.out.println("=== ArrayList ===");
        List<String> compras = new ArrayList<>();
        compras.add("Arroz");
        compras.add("Feijão");
        compras.add("Arroz");             // aceita repetido
        System.out.println(compras);
        System.out.println("Posição 1: " + compras.get(1));

        // 2) LinkedList — lista boa para inserir/remover no começo ou no fim
        System.out.println("\n=== LinkedList ===");
        LinkedList<String> fila = new LinkedList<>();
        fila.add("Ana");
        fila.add("Bruno");
        fila.addFirst("Carla");           // entra na frente
        System.out.println(fila);
        fila.removeFirst();               // tira o primeiro
        System.out.println("Depois de remover o primeiro: " + fila);

        // 3) HashSet — sem repetidos, sem ordem garantida
        System.out.println("\n=== HashSet ===");
        Set<String> emails = new HashSet<>();
        emails.add("a@email.com");
        emails.add("b@email.com");
        emails.add("a@email.com");        // ignorado
        System.out.println(emails + "  tamanho: " + emails.size());

        // 4) LinkedHashSet — sem repetidos, mantém a ordem de inserção
        System.out.println("\n=== LinkedHashSet ===");
        Set<String> visitas = new LinkedHashSet<>();
        visitas.add("Home");
        visitas.add("Produtos");
        visitas.add("Home");              // ignorado
        visitas.add("Carrinho");
        System.out.println(visitas);

        // 5) TreeSet — sem repetidos e sempre ordenado
        System.out.println("\n=== TreeSet ===");
        Set<Integer> notas = new TreeSet<>();
        notas.add(8);
        notas.add(5);
        notas.add(10);
        notas.add(5);                     // ignorado
        System.out.println(notas);

        // 6) HashMap — chave -> valor, busca rápida, sem ordem garantida
        System.out.println("\n=== HashMap ===");
        Map<String, Integer> estoque = new HashMap<>();
        estoque.put("Caneta", 100);
        estoque.put("Caderno", 30);
        estoque.put("Caneta", 80);        // mesma chave: substitui
        System.out.println(estoque);
        System.out.println("Estoque de Caderno: " + estoque.get("Caderno"));

        // 7) LinkedHashMap — chave -> valor, mantém a ordem de inserção
        System.out.println("\n=== LinkedHashMap ===");
        Map<String, Double> pedido = new LinkedHashMap<>();
        pedido.put("Pizza", 45.0);
        pedido.put("Refri", 8.0);
        pedido.put("Sobremesa", 15.0);
        System.out.println(pedido);

        // 8) TreeMap — chave -> valor, chaves sempre ordenadas
        System.out.println("\n=== TreeMap ===");
        Map<String, String> telefones = new TreeMap<>();
        telefones.put("Zeca", "9999-1111");
        telefones.put("Ana", "9999-2222");
        telefones.put("Marcos", "9999-3333");
        System.out.println(telefones);

        // 9) ArrayDeque — fila (primeiro a entrar, primeiro a sair) ou pilha
        System.out.println("\n=== ArrayDeque ===");
        Queue<String> atendimento = new ArrayDeque<>();
        atendimento.offer("Cliente 1");
        atendimento.offer("Cliente 2");
        System.out.println("Atendendo: " + atendimento.poll());   // fila
        Deque<String> desfazer = new ArrayDeque<>();
        desfazer.push("digitou A");
        desfazer.push("digitou B");
        System.out.println("Desfazendo: " + desfazer.pop());      // pilha
    }
    }

