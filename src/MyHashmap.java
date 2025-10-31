public class MyHashmap<K, V> {
    int capacity = 12;
    double threshold = .75;
    private Node<K,V>[] table ;
    int size = 0;


    /*
            Nodes in DS01 had two instance variables - data, next
            Nodes in hashmap have 4 - Data (which is now called value), key, hashCode of the key, next

            in ll you had head
            table[1] == head



     */

    public MyHashmap(int c, double t){
        capacity = c;
        threshold = t;
        table = new Node[capacity];
    }

    public MyHashmap(){
        table = new Node[12];
    }

    public MyHashmap(int c){
        capacity = c;
        table = new Node[capacity];
    }
    public V put(K key, V value) {
        //check for resize
        if(size >= capacity * threshold){
            resize();
        }
        int index = getIndex(key);
      if(table[index] == null){
          table[index] = new Node(key, value);
          size++;
          System.out.println("I am adding " + value + " to index " + index);
          return value;
      }
      else{
          Node<K,V> current = table[index];
          while(current.getNext() != null){
              if(current.getKey().equals(key)){
                  V returned = current.getValue();
                  current.setValue(value);
                  return returned;
              }
              current = current.getNext();
          }
          System.out.println("asdfasd");

          if(current.getKey().equals(key)){
              V returned = current.getValue();
              current.setValue(value);
              return returned;
          }
          current.setNext(new Node(key, value));
          size++;
          return value;
      }
    }


    public int size(){
        return size;
    }


    V get(K key){
    //: Returns the value to which the specified key is mapped,
    // or `null` if no such key exists.
        int index = getIndex(key);
        if(table[index] == null){
            return null;
        }
        else{
            Node<K,V> current = table[index];
            while(current.getNext() != null){
                if(current.getKey().equals(key)){
                    return current.getValue();
                }
                current = current.getNext();
            }
            if(current.getKey().equals(key)){
                return current.getValue();
            }
        }
        return null;
    }
    V remove(K key) {
        //: Removes the mapping for a key if it is present.
        int index = getIndex(key);
        if(table[index] == null){
            return null;
        }
        else{
            Node<K,V> current = table[index];
            while(current.getNext() != null){
                if(current.getNext().getKey().equals(key)){
                    Node<K,V> next = current.getNext();
                    Node<K,V> further = next.getNext();
                    current.setNext(further);
                    size--;
                    return next.getValue();
                }
            }
        }
        return null;
    }

    boolean containsKey(K key)
    //: Returns `true` if this map contains a mapping for the specified key.
    {
        int index = getIndex(key);
        if(table[index] == null){
            return false;
        }
        else{
            Node<K,V> current = table[index];
            while(current.getNext() != null){
                if(current.getKey().equals(key)){
                    return true;
                }
                current = current.getNext();
            }
            if(current.getKey().equals(key)){
                return true;
            }
        }
        return false;
    }

    boolean containsValue(V value){
        for(int i = 0; i < table.length; i++){
            if(table[i] == null){
            }
            else {
                Node<K, V> current = table[i];
                while (current.getNext() != null) {
                    if (current.getValue().equals(value)) {
                        return true;
                    }
                    current = current.getNext();
                }

                if(current.getValue().equals(value)){
                    return true;
                }
            }
        }
        return false;
    }
    boolean isEmpty(){
        if (size == 0){
            return true;
        }
        return false;
    }
    void clear(){
        table = new Node[capacity];
    }

    V getOrDefault(K key, V defaultValue){
        if (containsKey(key) == false){
            return defaultValue;
        }
        else{
            return get(key);
        }
    }
    V putIfAbsent(K key, V value){
        //if absent, put value in
        //if not absent return get
        if(containsKey(key) == true){
            return get(key);
        }
        else{
            put(key,value);
            return value;
        }
    }

    boolean remove(K key, V value){
        int index = getIndex(key);
        if(table[index] == null){
            return false;
        }
        else {
            Node<K, V> current = table[index];
            while (current.getNext() != null) {
                if (current.getNext().getKey().equals(key) && current.getNext().getValue().equals(value)) {
                    Node<K, V> next = current.getNext();
                    Node<K, V> further = next.getNext();
                    current.setNext(further);
                    size--;
                    return true;
                }
                current = current.getNext();
            }
        }
      return false;
    }

    V replace(K key, V value){
    int index = getIndex(key);
        if(table[index] == null){
        return null;
    }
        else{
        Node<K,V> current = table[index];
        while(current.getNext() != null){
            if(current.getNext().getKey().equals(key)){
                V idkman = current.getNext().getValue(); //mr u approved
                current.getNext().setValue(value);
                return idkman;
            }

            current = current.getNext();
        }
    }
        return null;
    }

    boolean replace(K key, V oldValue, V newValue){
        int index = getIndex(key);
        if(table[index] == null){
            return false;
        }
        else{
            Node<K,V> current = table[index];
            while(current.getNext() != null){
                if(current.getNext().getKey().equals(key) && current.getNext().getValue().equals(oldValue)){
                  //  V idkman = current.getNext().getValue(); //mr u approved
                    current.getNext().setValue(newValue);
                    return true;
                }
                current = current.getNext();
            }
        }
        return false;
    }

    public void resize(){
        //Create a new bucket array with double the current capacity.
        //Iterate through every node in the old array.
        //For each node, recalculate its index based on the new capacity.
        //Place the node into the correct bucket in the new array.
        int oldCapacity = capacity;
        capacity *=2;
        Node<K,V>[] oldTable = table;
        table = new Node[capacity];
        size = 0;

        for(int i = 0; i< oldCapacity; i++){
            Node<K, V> current = oldTable[i];
            while(current != null){
                put(current.getKey(), current.getValue());
                current = current.getNext();
            }
        }
    }

    public int getIndex(K key) {
       return key.hashCode() & capacity -1;
    }
}
