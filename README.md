# Java Hash Table with Separate Chaining
A custom generic **hash table** written from scratch in Java. Collisions are handled with separate chaining: every bucket holds a linked list of the entries that hash to it. Built as coursework for a data structures course at Brock University. A custom generic key-value map (`HashTable<K, V>`) implemented from scratch in Java using **Separate Chaining** (`LinkedList<TableEntry>[]`) to resolve hash collisions.

## Design & Implementation Choices
* **Separate Chaining Collision Resolution:** Each bucket stores a `LinkedList<TableEntry>` chain (`[bucket] -> entry -> entry`), allowing multiple keys that hash to the same index to coexist cleanly.
* **Prime Default Capacity (`199` buckets):** Defaults to a prime table size (`199`) to minimize clustering and distribute `key.hashCode() % capacity` keys more evenly across buckets, while also supporting custom capacities via `HashTable(int capacity)`.
* **O(1) Head Insertion (`addFirst`):** `put(K key, V value)` inserts new entries at the front of the target bucket's linked list without traversing the existing chain.
* **Load Factor Telemetry (`loadFactor()`):** Calculates $\lambda = \frac{n}{m}$ (total stored entries divided by bucket capacity) to monitor table density and collision risk.

## Time & Space Complexity (Big-O Analysis)

| Method | Best Case | Average Case ($\lambda = O(1)$) | Worst Case (All Keys Collide) | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **`put(K, V)`** | **O(1)** | **O(1)** | **O(1)** | Uses `addFirst()` at the head of `table[index]`, avoiding chain traversal |
| **`get(K)`** | **O(1)** | **O(1 + $\lambda$)** | **O(n)** | Walks the bucket chain until `ent.key.equals(key)` matches |
| **`loadFactor()`** | **O(m)** | **O(m)** | **O(m)** | Sums `.size()` across all $m$ (`capacity`) buckets |
| **Space Complexity** | **O(m + n)** | **O(m + n)** | **O(m + n)** | Stores $m$ bucket lists plus $n$ `TableEntry` objects |

### Key Takeaways on Runtime
* **Why `put` is always O(1) here:** Because `put` prepends directly to the bucket list via `addFirst`, insertion time stays constant even if a bucket already has collisions (note: inserting duplicate keys prepends a newer entry ahead of older ones, which `get` finds first).
* **Why `get` depends on Load Factor ($\lambda$):** Keeping $\lambda = n/m$ low (for example, `7 / 199 ≈ 0.035` in the built-in test) keeps chains short so `get` runs in **O(1)** expected time.

## How it works
 
- **Index:** `Math.abs(key.hashCode() % capacity)` picks the bucket. The modulo is applied before `abs`, which also avoids the `Integer.MIN_VALUE` edge case.
- **Collisions:** keys that land in the same bucket share its `LinkedList`, so the table never needs probing.
- **Lookup:** `get` walks the chain in that one bucket and compares keys with `equals`.
- **Cost:** with a decent hash and a low load factor, `put` and `get` are O(1) on average. The worst case, where everything collides, is O(n).
 
## Example output
 
The demo in `main` stores seven strings and reads them back:
 
```
Hello
World!
This
is my
first
table
using hashing
null
0.03517588
```
 
`null` is the lookup for a key that was never stored, and `0.0351...` is the load factor (7 entries across 199 buckets).
 
## Design notes
- The capacity is fixed, so the table does not resize or rehash as it fills up.
- `put` adds a new entry at the front of the chain instead of replacing an existing key. `get` finds the newest entry first, so the latest value wins, but `loadFactor()` counts both entries.
- A generic array cannot be created directly in Java, so the constructor creates a raw `LinkedList[]` and casts it. That cast is why it carries `@SuppressWarnings("unchecked")`.
 
## Run it
You need a JDK (Java 11 or newer).
## How to Compile & Run
```bash
javac HashTable.java
java HashTable
```
 
## Possible improvements
- Replace the value when a key already exists
- Resize and rehash when the load factor passes a threshold
- Add `remove(K key)` and `size()`
- Add JUnit tests
 
*Coursework repository: please follow your own course's academic integrity rules.*

