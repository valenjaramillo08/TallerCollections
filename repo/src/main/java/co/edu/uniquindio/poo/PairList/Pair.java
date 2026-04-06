package co.edu.uniquindio.poo.PairList;

public class Pair<K, V> {
    private K clave;
    private V valor;

    public Pair(K clave, V valor){
        this.clave= clave;
        this.valor= valor;
    }

    

    public void setClave(K clave) {
        this.clave = clave;
    }



    public void setValor(V valor) {
        this.valor = valor;
    }



    public K getClave() {
        return clave;
    }



    public V getValor() {
        return valor;
    }



    @Override
    public String toString() {
        // Usamos una sola etiqueta para no confundirnos
        return "{" + clave + " : " + valor + "}";
    }
}
    

