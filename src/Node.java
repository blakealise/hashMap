public class Node<K, V> {
    V value;
    K key;
    int hashCode;
    Node<K,V> next;

    public Node(K k, V v){
        key = k;
        value = v;
        hashCode = key.hashCode();
    }
    public K getKey(){
        return key;
    }
    public V getValue(){
        return value;
    }
    public void setKey(K k){
        key = k;
    }
    public void setValue(V v){
        value = v;
    }

    public int getHashCode() {
        return hashCode;
    }

    public void setHashCode(int hashCode) {
        this.hashCode = hashCode;
    }

    public void setNext(Node<K, V> next) {
        this.next = next;
    }

    public Node<K, V> getNext() {
        return next;
    }
}
