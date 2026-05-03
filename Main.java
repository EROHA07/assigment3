public class Main {
    public static void main(String[] args) {

        // ========== Тест MyHashTable ==========
        System.out.println("===== MyHashTable Tests =====");

        MyHashTable<String, Integer> table = new MyHashTable<>();
        table.put("apple",  1);
        table.put("banana", 2);
        table.put("cherry", 3);
        table.put("apple",  99); // обновление существующего ключа

        System.out.println("get apple:  " + table.get("apple"));   // 99
        System.out.println("get banana: " + table.get("banana"));  // 2
        System.out.println("contains value 3: " + table.contains(3)); // true
        System.out.println("getKey for value 2: " + table.getKey(2)); // banana

        table.remove("banana");
        System.out.println("after remove banana, get banana: " + table.get("banana")); // null
        System.out.println("size: " + table.size()); // 2

        System.out.println("\n-- Bucket sizes --");
        table.printBucketSizes();


        // ========== Тест BST ==========
        System.out.println("\n===== BST Tests =====");

        BST<Integer, String> tree = new BST<>();
        tree.put(5, "five");
        tree.put(3, "three");
        tree.put(7, "seven");
        tree.put(1, "one");
        tree.put(4, "four");
        tree.put(6, "six");
        tree.put(9, "nine");

        System.out.println("get 3: " + tree.get(3));   // three
        System.out.println("get 9: " + tree.get(9));   // nine
        System.out.println("get 8: " + tree.get(8));   // null
        System.out.println("size: "  + tree.size());   // 7

        // In-order traversal (должен вывести ключи по возрастанию: 1,3,4,5,6,7,9)
        System.out.println("\nIn-order traversal:");
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        // Удаление
        tree.delete(3); // узел с двумя детьми
        System.out.println("\nAfter delete(3), size: " + tree.size()); // 6
        System.out.println("get 3 after delete: " + tree.get(3));     // null

        System.out.println("\nIn-order after delete:");
        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}
