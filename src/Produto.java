import java.util.Objects;

public class Produto {

    String codigo;
    String nome;

    Produto(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public Produto(String codigo) {
        this.codigo = codigo;
    }

//    @Override
//    public boolean equals(Object o) {
//        if (o == null || getClass() != o.getClass()) return false;
//        Produto produto = (Produto) o;
//        return Objects.equals(codigo, produto.codigo) && Objects.equals(nome, produto.nome);
//    }

//    @Override
//    public int hashCode() {
//        return Objects.hash(codigo, nome);
//    }
}
