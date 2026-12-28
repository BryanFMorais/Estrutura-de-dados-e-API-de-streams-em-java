package Set;

import java.util.Objects;

public class carro implements Comparable <carro> {

    String marca;

    public carro(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        carro carro = (carro) o;
        return Objects.equals(marca, carro.marca);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(marca);
    }

    @Override
    public String toString() {
        return "carro{" +
                "marca='" + marca + '\'' +
                '}';
    }


    /**
    @Override
    public int compareTo(carro o) {
        if (this.marca.length() < o.marca.length()) {
            return -1;
        } else if (this.marca.length() > o.marca.length()) {
            return 1;
        }
        return 0;
    }
    **/

    @Override
    public int compareTo(carro o ){
        return this.getMarca().compareTo(o.getMarca());
    }
}
