package AssignementOfQueue;

public class CustomHashMap {
    static class MyHashMap {

        int[] keys = new int[1000];

        int[] values = new int[1000];

        boolean[] used = new boolean[1000];

        public void put(int key, int value) {

            int index = key % 1000;

            while (used[index] && keys[index] != key) {

                index = (index + 1) % 1000;
            }

            keys[index] = key;

            values[index] = value;

            used[index] = true;
        }

        public int get(int key) {

            int index = key % 1000;

            int start = index;

            while (used[index]) {

                if (keys[index] == key) {
                    return values[index];
                }

                index = (index + 1) % 1000;

                if (index == start) {
                    break;
                }
            }

            return -1;
        }

        public void remove(int key) {

            int index = key % 1000;

            int start = index;

            while (used[index]) {

                if (keys[index] == key) {

                    used[index] = false;

                    return;
                }

                index = (index + 1) % 1000;

                if (index == start) {
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {

        MyHashMap map = new MyHashMap();

        map.put(1, 100);

        map.put(2, 200);

        System.out.println(map.get(1));

        System.out.println(map.get(2));

        map.remove(1);

        System.out.println(map.get(1));
    }
}
