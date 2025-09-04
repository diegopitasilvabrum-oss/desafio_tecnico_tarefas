
package Q1_equals;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Cliente {
    private final String nome;
    private final String cpf;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Cliente other = (Cliente) obj;
        return Objects.equals(this.cpf, other.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    public static void main(String[] args) {
        Cliente c1 = new Cliente("Ana", "12345678900");
        Cliente c2 = new Cliente("Fulana", "12345678900");

        System.out.println("c1.equals(c2) = " + c1.equals(c2)); // true

        Set<Cliente> set = new HashSet<>();
        set.add(c1);
        set.add(c2);
        System.out.println("Tamanho do set = " + set.size()); // 1
    }
}
