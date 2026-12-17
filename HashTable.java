import java.util.LinkedHashMap;
import java.util.LinkedList;

public class HashTable<K,V> {

    private class TableEntry {
        K key;
        V value;

        public TableEntry(K key, V value) {
            this.key = key;
            this.value = value;

        }

    }

    private LinkedList<TableEntry> [] table;
    private int capacity;


    public HashTable(int capacity) {
        this.capacity = capacity;

        // if doesn't work try adding <TableEntry> beside Linkedlist
        // problems
        //this.table = new LinkedList[capacity];

        //try,
        this.table = (LinkedList<TableEntry> []) new LinkedList[capacity];
        // works

        for(int i = 0; i < capacity; i++) {
        // loops through each index of the table and creates a new linkedlist for that index.
        // so if a collusion happens it will chain it in a list for that index aka bucket
        // each index has a chain --> [] --> [] --> []
            // so  not linear probeing?
        table[i] = new LinkedList<>();
    }
    }
    // uses default 199 capacity
    public HashTable() {
        // using this to set the main constructor capacity to 199?
        this(199);
    }

    public void put (K key, V value) {
        int index = Math.abs(key.hashCode() % capacity);
        // try NOTE also works
        //this.table[index].push(new TableEntry(key, value));

        // based on double ended hashTable so .addFirst but push does the same and slides
        this.table[index].addFirst(new TableEntry(key, value));
    }

    public V get(K key) {
        int index = Math.abs(key.hashCode() % capacity);

        /*let entry be ent varaible
        / loop through each element in the table and if key value.equals at that table index
        / then return the entry value */

        for(TableEntry ent: table[index]) {
            if(ent.key.equals(key)) {
                return ent.value;
            }
        }
    return null;
    }

    public float loadFactor() {
        int totalLoad = 0;
        for(int i = 0; i < capacity; i++) {
            totalLoad += this.table[i].size();
        }
    return (float) totalLoad / capacity;
    }

    public static void main(String[] args) {
        HashTable<String,String> table = new HashTable();
        table.put("11","Hello");
        table.put("BF","World!");
        table.put("A0","This");
        table.put("D9","is my");
        table.put("7F","first");
        table.put("31","table");
        table.put("F9","using hashing"); // debugging
        System.out.println(table.get("11")); // corect output
        System.out.println(table.get("BF")); // correct output
        System.out.println(table.get("A0"));// correct
        System.out.println(table.get("D9")); // problem // correct now
        System.out.println(table.get("7F")); // correct
        System.out.println(table.get("31"));
        System.out.println(table.get("F9")); //corect
        System.out.println(table.get("AA")); // corect
        // System.out.println(table.get("DD")); check
        System.out.println(table.loadFactor()); // wrong value // correct now
    }

}
