public class Entry {
    String phone;
    Contact contact;
    Entry next;

    public Entry(String entryPhone, Contact entryContact, Entry nextEntry) {
        phone = entryPhone;
        contact = entryContact;
        next = nextEntry;
    }
}
