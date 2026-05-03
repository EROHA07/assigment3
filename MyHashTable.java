public class MyHashTable<K, V> {

    // Внутренний класс — узел цепочки (linked list node)
    private class HashNode<K, V> {
        private K key;
        private V value;
        private HashNode<K, V> next; // ссылка на следующий узел

        public HashNode(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return "{" + key + " " + value + "}";
        }
    }

    private HashNode<K, V>[] chainArray; // массив цепочек
    private int M = 11;                  // количество корзин (buckets) по умолчанию
    private int size;                    // общее количество элементов

    // Конструктор по умолчанию
    @SuppressWarnings("unchecked")
    public MyHashTable() {
        chainArray = new HashNode[M];
    }

    // Конструктор с заданным размером
    @SuppressWarnings("unchecked")
    public MyHashTable(int M) {
        this.M = M;
        chainArray = new HashNode[M];
    }

    // Хеш-функция: определяет индекс корзины для ключа
    private int hash(K key) {
        // hashCode() может быть отрицательным — берём abs и % M
        return Math.abs(key.hashCode()) % M;
    }

    // Добавить или обновить пару ключ-значение
    public void put(K key, V value) {
        int index = hash(key);
        HashNode<K, V> head = chainArray[index];

        // Ищем: вдруг ключ уже есть — тогда просто обновляем значение
        HashNode<K, V> current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value; // обновили
                return;
            }
            current = current.next;
        }

        // Ключа нет — добавляем новый узел в начало цепочки
        HashNode<K, V> newNode = new HashNode<>(key, value);
        newNode.next = head;
        chainArray[index] = newNode;
        size++;
    }

    // Получить значение по ключу (null если не найдено)
    public V get(K key) {
        int index = hash(key);
        HashNode<K, V> current = chainArray[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null; // не нашли
    }

    // Удалить элемент по ключу, вернуть его значение
    public V remove(K key) {
        int index = hash(key);
        HashNode<K, V> current = chainArray[index];
        HashNode<K, V> prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                // Удаляем: соединяем prev с current.next
                if (prev == null) {
                    chainArray[index] = current.next; // удаляем голову
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null; // не нашли
    }

    // Проверить, содержится ли данное ЗНАЧЕНИЕ в таблице
    public boolean contains(V value) {
        // Перебираем все корзины и все узлы
        for (int i = 0; i < M; i++) {
            HashNode<K, V> current = chainArray[i];
            while (current != null) {
                if (current.value.equals(value)) {
                    return true;
                }
                current = current.next;
            }
        }
        return false;
    }

    // Получить ключ по значению (null если не найдено)
    public K getKey(V value) {
        for (int i = 0; i < M; i++) {
            HashNode<K, V> current = chainArray[i];
            while (current != null) {
                if (current.value.equals(value)) {
                    return current.key;
                }
                current = current.next;
            }
        }
        return null;
    }

    // Вспомогательный метод: показать размер каждой корзины (для отладки)
    public void printBucketSizes() {
        for (int i = 0; i < M; i++) {
            int count = 0;
            HashNode<K, V> current = chainArray[i];
            while (current != null) {
                count++;
                current = current.next;
            }
            System.out.println("Bucket " + i + ": " + count + " elements");
        }
    }

    public int size() {
        return size;
    }
}
