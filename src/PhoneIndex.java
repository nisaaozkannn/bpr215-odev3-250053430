public class PhoneIndex {
    private static final int INITIAL_CAPACITY = 8;
    private Entry[] buckets;
    private int entryCount;

    public PhoneIndex() {
        buckets = new Entry[INITIAL_CAPACITY];
        entryCount = 0;
    }

    private int bucketIndex(String phone) {
        return Math.floorMod(phone.hashCode(), buckets.length);
    }

    public void put(String phone, Contact contact) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];

        while (current != null) {
            if (current.phone.equals(phone)) {
                current.contact = contact;
                return;
            }
            current = current.next;
        }

        buckets[index] = new Entry(phone, contact, buckets[index]);
        entryCount++;

        if (entryCount > buckets.length * 0.75) {
            resizeBuckets();
        }
    }

    private void resizeBuckets() {
        int newCapacity = buckets.length * 2;
        Entry[] oldBuckets = buckets;
        buckets = new Entry[newCapacity];
        entryCount = 0;

        System.out.println("PhoneIndex kapasitesi degisti -> Yeni kapasite: " + newCapacity);

        for (int i = 0; i < oldBuckets.length; i++) {
            Entry current = oldBuckets[i];
            while (current != null) {
                put(current.phone, current.contact);
                current = current.next;
            }
        }
    }

    public Contact get(String phone) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];

        while (current != null) {
            if (current.phone.equals(phone)) {
                return current.contact;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(String phone) {
        int index = bucketIndex(phone);
        Entry current = buckets[index];
        Entry previous = null;

        while (current != null) {
            if (current.phone.equals(phone)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                entryCount--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return entryCount;
    }

    public int capacity() {
        return buckets.length;
    }

    public void printBuckets() {
        for (int i = 0; i < buckets.length; i++) {
            int count = 0;
            Entry current = buckets[i];
            while (current != null) {
                count++;
                current = current.next;
            }
            System.out.println("Kova " + i + ": " + count + " kayit");
        }
    }
}
