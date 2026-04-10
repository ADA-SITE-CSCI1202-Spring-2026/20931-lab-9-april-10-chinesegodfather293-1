class GenericPair<K, V> {

    private K key;
    private V value;

    // constructor
    public GenericPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    // getters
    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    // setters
    public void setKey(K key) {
        this.key = key;
    }

    public void setValue(V value) {
        this.value = value;
    }

    // toString for easy testing
    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}