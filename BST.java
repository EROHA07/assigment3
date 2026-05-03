import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class BST<K extends Comparable<K>, V> implements Iterable<BST.KeyValue> {

    private Node root;  // корень дерева
    private int size;   // количество элементов (Part 2.2, пункт 1)

    // Внутренний класс — узел дерева
    private class Node {
        private K key;
        private V val;
        private Node left, right;

        public Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }

    // Публичный класс для итерации: хранит ключ и значение
    // (Part 2.2, пункт 3 — доступ к key и value при итерации)
    public static class KeyValue<K, V> {
        private K key;
        private V value;

        public KeyValue(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey()   { return key; }
        public V getValue() { return value; }
    }

    // -------------------------------------------------------
    // PUT — добавить или обновить элемент (БЕЗ рекурсии)
    // -------------------------------------------------------
    public void put(K key, V val) {
        if (root == null) {
            root = new Node(key, val);
            size++;
            return;
        }

        Node current = root;
        while (true) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) {
                // идём влево
                if (current.left == null) {
                    current.left = new Node(key, val);
                    size++;
                    return;
                }
                current = current.left;

            } else if (cmp > 0) {
                // идём вправо
                if (current.right == null) {
                    current.right = new Node(key, val);
                    size++;
                    return;
                }
                current = current.right;

            } else {
                // ключ уже есть — обновляем значение
                current.val = val;
                return;
            }
        }
    }

    // -------------------------------------------------------
    // GET — получить значение по ключу (БЕЗ рекурсии)
    // -------------------------------------------------------
    public V get(K key) {
        Node current = root;

        while (current != null) {
            int cmp = key.compareTo(current.key);

            if      (cmp < 0) current = current.left;
            else if (cmp > 0) current = current.right;
            else              return current.val; // нашли!
        }
        return null; // не нашли
    }

    // -------------------------------------------------------
    // DELETE — удалить по ключу (БЕЗ рекурсии)
    // -------------------------------------------------------
    public void delete(K key) {
        Node parent  = null;
        Node current = root;
        boolean isLeftChild = false;

        // 1. Ищем узел
        while (current != null && !current.key.equals(key)) {
            parent = current;
            if (key.compareTo(current.key) < 0) {
                current = current.left;
                isLeftChild = true;
            } else {
                current = current.right;
                isLeftChild = false;
            }
        }

        if (current == null) return; // не нашли — ничего не делаем

        // 2. Случай 1: нет детей (лист)
        if (current.left == null && current.right == null) {
            if (parent == null)       root = null;
            else if (isLeftChild)     parent.left  = null;
            else                      parent.right = null;

            // 3. Случай 2а: нет правого ребёнка
        } else if (current.right == null) {
            if (parent == null)       root = current.left;
            else if (isLeftChild)     parent.left  = current.left;
            else                      parent.right = current.left;

            // 4. Случай 2б: нет левого ребёнка
        } else if (current.left == null) {
            if (parent == null)       root = current.right;
            else if (isLeftChild)     parent.left  = current.right;
            else                      parent.right = current.right;

            // 5. Случай 3: двое детей
            //    Находим in-order successor (минимум в правом поддереве)
        } else {
            Node successorParent = current;
            Node successor       = current.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            // Копируем данные successor-а в текущий узел
            current.key = successor.key;
            current.val = successor.val;

            // Удаляем сам successor (у него нет левого ребёнка)
            if (successorParent == current) {
                successorParent.right = successor.right;
            } else {
                successorParent.left = successor.right;
            }
        }
        size--;
    }

    // -------------------------------------------------------
    // SIZE — количество элементов (Part 2.2, пункт 1)
    // -------------------------------------------------------
    public int size() {
        return size;
    }

    // -------------------------------------------------------
    // ITERATOR — in-order обход (Part 2.2, пункты 2 и 3)
    // In-order: left → root → right  (даёт элементы в порядке возрастания ключей)
    // БЕЗ рекурсии — используем Stack
    // -------------------------------------------------------
    @Override
    public Iterator<KeyValue> iterator() {
        // Собираем все узлы в список через итеративный in-order обход
        List<KeyValue> list = new ArrayList<>();
        Stack<Node> stack = new Stack<>();
        Node current = root;

        while (current != null || !stack.isEmpty()) {
            // Идём максимально влево
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            // Обрабатываем узел
            current = stack.pop();
            list.add(new KeyValue<>(current.key, current.val));
            // Переходим вправо
            current = current.right;
        }

        return list.iterator();
    }
}
