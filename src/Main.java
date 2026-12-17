import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // 1. Ilk satir
        System.out.println("BPR215 Odev 3 | Hayriye Nisa Ozkan | 250053430");

        Contact[] contacts = {
                new Contact("Hande Yurt", "5376397250", "Alanya"),
                new Contact("Derya Polat", "5334234785", "Antalya"),
                new Contact("Murat Er", "5366496171", "Alanya"),
                new Contact("Berk Aslan", "5463383683", "Konya"),
                new Contact("Fatma Gezer", "5550951092", "Manavgat"),
                new Contact("Kerem Bal", "5312597620", "Alanya"),
                new Contact("Okan Tekin", "5403804733", "Antalya"),
                new Contact("Ahmet Kaya", "5458085012", "Alanya"),
                new Contact("Cansu Er", "5500282669", "Izmir"),
                new Contact("Emre Tan", "5559778857", "Alanya"),
                new Contact("Gokhan Uslu", "5496843463", "Konya"),
                new Contact("Irmak Sezer", "5379343270", "Antalya"),
                new Contact("Leyla Kurt", "5342604684", "Alanya"),
                new Contact("Nazli Koc", "5302996023", "Manavgat"),
                new Contact("Pelin Ates", "5387180606", "Alanya")
        };

        // 2. Agac olusturma ve 15 kisiyi ekleme
        ContactTree tree = new ContactTree();
        for (int i = 0; i < contacts.length; i++) {
            tree.insert(contacts[i]);
        }

        tree.printInOrder();
        tree.printPreOrder();
        System.out.println("Agac boyutu (size): " + tree.size());
        System.out.println("Agac yuksekligi (height): " + tree.height());

        // 3. Arama, prefix ve ayni isimle tekrar ekleme
        System.out.println("Bulunan kisi: " + tree.find("Derya Polat"));
        System.out.println("Olmayan kisi: " + tree.find("Zeynep Kara"));
        tree.printByPrefix("K");
        tree.printByPrefix("Le");
        boolean duplicateInserted = tree.insert(new Contact("Hande Yurt", "5391112233", "Antalya"));
        System.out.println("Ayni isimle ikinci ekleme sonucu: " + duplicateInserted);

        // 4. Sirayla silme islemleri
        System.out.println("Ahmet Kaya silindi mi: " + tree.delete("Ahmet Kaya"));
        tree.printPreOrder();
        System.out.println("Yukseklik: " + tree.height());

        System.out.println("Berk Aslan silindi mi: " + tree.delete("Berk Aslan"));
        tree.printPreOrder();
        System.out.println("Yukseklik: " + tree.height());

        System.out.println("Hande Yurt silindi mi: " + tree.delete("Hande Yurt"));
        tree.printPreOrder();
        System.out.println("Yukseklik: " + tree.height());

        // 5. Dengesiz agac deneyi (alfabetik sirayla ekleme)
        Contact[] sortedContacts = contacts.clone();
        for (int i = 0; i < sortedContacts.length - 1; i++) {
            for (int j = i + 1; j < sortedContacts.length; j++) {
                if (sortedContacts[i].getName().compareTo(sortedContacts[j].getName()) > 0) {
                    Contact temp = sortedContacts[i];
                    sortedContacts[i] = sortedContacts[j];
                    sortedContacts[j] = temp;
                }
            }
        }

        ContactTree sortedTree = new ContactTree();
        for (int i = 0; i < sortedContacts.length; i++) {
            sortedTree.insert(sortedContacts[i]);
        }

        System.out.println("Alfabetik agac yuksekligi: " + sortedTree.height());
        sortedTree.find("Pelin Ates");

        // 6. Hash tablosu (PhoneIndex)
        PhoneIndex phoneIndex = new PhoneIndex();
        for (int i = 0; i < contacts.length; i++) {
            phoneIndex.put(contacts[i].getPhone(), contacts[i]);
        }

        phoneIndex.printBuckets();
        System.out.println("Var olan numara (5376397250): " + phoneIndex.get("5376397250"));
        System.out.println("Olmayan numara (5000000000): " + phoneIndex.get("5000000000"));
        System.out.println("Kayit silindi mi (5376397250): " + phoneIndex.remove("5376397250"));
        System.out.println("Silindikten sonra arama (5376397250): " + phoneIndex.get("5376397250"));

        // 7. Java Collections (HashSet ve HashMap)
        Contact[] importedContacts = {
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Tolga Yaman", "5459990002", "Konya"),
                new Contact("Selin Ak", "5459990001", "Alanya"),
                new Contact("Umut Ece", "5459990003", "Antalya"),
                new Contact("Veli Oral", "5459990004", "Izmir"),
                new Contact("Tolga Yaman", "5459990002", "Konya")
        };

        Set<Contact> contactSet = new HashSet<>();
        for (int i = 0; i < importedContacts.length; i++) {
            contactSet.add(importedContacts[i]);
        }
        System.out.println("HashSet boyutu: " + contactSet.size());

        Map<String, Integer> cityCounts = new HashMap<>();
        for (int i = 0; i < contacts.length; i++) {
            String cityName = contacts[i].getCity();
            int currentCount = cityCounts.getOrDefault(cityName, 0);
            cityCounts.put(cityName, currentCount + 1);
        }
        System.out.println("Sehirlere gore kisi sayilari: " + cityCounts);
    }
}
