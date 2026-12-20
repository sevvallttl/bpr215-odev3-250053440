import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 3 Şevval Tutal | 250053440");
        System.out.println();

        Contact[] contacts = {
                new Contact("Hande Yurt", "5376397250", "Alanya"),
                new Contact("Derya Polat", "5334234785", "Antalya"),
                new Contact("Murat Er", "5366496171", "Alanya"),
                new Contact("Berk Aslan", "5463383683", "Konya"),
                new Contact("Fatma Gezer", "5550951092", "Manavgat"),
                new Contact("Kerem Bal", "5312597620", "Alanya"),
                new Contact("Okan Tekin", "5403804733", "Antalya"),
                new Contact("Ahmet Kaya", "5458085012", "Alanya"),
                new Contact("Cansu Er", "5500282669", "İzmir"),
                new Contact("Emre Tan", "5559778857", "Alanya"),
                new Contact("Gökhan Uslu", "5496843463", "Konya"),
                new Contact("Irmak Sezer", "5379343270", "Antalya"),
                new Contact("Leyla Kurt", "5342604684", "Alanya"),
                new Contact("Nazlı Koç", "5302996023", "Manavgat"),
                new Contact("Pelin Ateş", "5387180606", "Alanya")
        };

        // 2. Adım: Ağaç kurulumu ve temel çıktılar
        System.out.println("=== 2. ADIM: İKİLİ ARAMA AĞACI ===");
        ContactTree contactTree = new ContactTree();
        for (Contact contact : contacts) {
            contactTree.insert(contact);
        }

        System.out.println("--- InOrder (Alfabetik) ---");
        contactTree.printInOrder();
        System.out.println("--- PreOrder ---");
        contactTree.printPreOrder();
        System.out.println("Boyut (size): " + contactTree.size());
        System.out.println("Yükseklik (height): " + contactTree.height());
        System.out.println();

        // 3. Adım: Arama, önek ile listeleme ve aynı isim ekleme denemesi
        System.out.println("=== 3. ADIM: ARAMA VE ÖNEK TESTLERİ ===");
        Contact foundExisting = contactTree.find("Pelin Ateş");
        System.out.println("Sonuç: " + foundExisting);
        int pelinVisitedNormal = contactTree.getLastVisitedNodes();

        Contact foundMissing = contactTree.find("Zeynep Ak");
        System.out.println("Sonuç: " + foundMissing);

        System.out.println("--- Prefix 'K' ---");
        contactTree.printByPrefix("K");
        System.out.println("--- Prefix 'Le' ---");
        contactTree.printByPrefix("Le");

        Contact duplicateNameContact = new Contact("Hande Yurt", "5320001122", "Antalya");
        boolean duplicateInserted = contactTree.insert(duplicateNameContact);
        System.out.println("Aynı isimle (Hande Yurt) ekleme sonucu: " + duplicateInserted);
        System.out.println();

        // 4. Adım: Silme işlemleri
        System.out.println("=== 4. ADIM: SİLME İŞLEMLERİ ===");
        String[] namesToDelete = {"Ahmet Kaya", "Berk Aslan", "Hande Yurt"};
        for (String nameToDelete : namesToDelete) {
            boolean deleted = contactTree.delete(nameToDelete);
            System.out.println("--- '" + nameToDelete + "' silindi mi: " + deleted + " ---");
            contactTree.printPreOrder();
            System.out.println("Yeni yükseklik: " + contactTree.height());
            System.out.println();
        }

        // 5. Adım: Dengesiz ağaç deneyi
        System.out.println("=== 5. ADIM: DENGESİZ AĞAÇ DENEYİ ===");
        Contact[] sortedContacts = Arrays.copyOf(contacts, contacts.length);
        Arrays.sort(sortedContacts, Comparator.comparing(Contact::getName));

        ContactTree unbalancedTree = new ContactTree();
        for (Contact contact : sortedContacts) {
            unbalancedTree.insert(contact);
        }

        System.out.println("Dengesiz ağaç yüksekliği: " + unbalancedTree.height());
        unbalancedTree.find("Pelin Ateş");
        int pelinVisitedUnbalanced = unbalancedTree.getLastVisitedNodes();
        System.out.println("Karşılaştırma - Normal ağaçta Pelin Ateş düğüm sayısı: "
                + pelinVisitedNormal + ", Dengesiz ağaçta: " + pelinVisitedUnbalanced);
        System.out.println();

        // 6. Adım: Hash tablosu (PhoneIndex)
        System.out.println("=== 6. ADIM: HASH TABLOSU (PhoneIndex) ===");
        PhoneIndex phoneIndex = new PhoneIndex();
        for (Contact contact : contacts) {
            phoneIndex.put(contact.getPhone(), contact);
        }
        System.out.println("Toplam kayıt: " + phoneIndex.size() + " | Son kapasite: " + phoneIndex.capacity());
        phoneIndex.printBuckets();

        String samplePhone = "5376397250";
        System.out.println("Örnek hashCode (" + samplePhone + "): " + samplePhone.hashCode());
        System.out.println("Kapasite 8 iken kova: " + Math.floorMod(samplePhone.hashCode(), 8));

        System.out.println("Var olan numara arama (5376397250): " + phoneIndex.get("5376397250"));
        System.out.println("Olmayan numara arama (5999999999): " + phoneIndex.get("5999999999"));
        boolean removed = phoneIndex.remove("5376397250");
        System.out.println("5376397250 silindi mi: " + removed);
        System.out.println("Silindikten sonra tekrar arama (5376397250): " + phoneIndex.get("5376397250"));
        System.out.println();

        // 7. Adım: Java Collections
        System.out.println("=== 7. ADIM: JAVA COLLECTIONS ===");
        Set<Contact> importedSet = new HashSet<>();
        importedSet.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedSet.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        importedSet.add(new Contact("Selin Ak", "5459990001", "Alanya"));
        importedSet.add(new Contact("Umut Ece", "5459990003", "Antalya"));
        importedSet.add(new Contact("Veli Oral", "5459990004", "İzmir"));
        importedSet.add(new Contact("Tolga Yaman", "5459990002", "Konya"));
        System.out.println("HashSet boyutu: " + importedSet.size());

        Map<String, Integer> cityCounts = new HashMap<>();
        for (Contact contact : contacts) {
            cityCounts.put(contact.getCity(), cityCounts.getOrDefault(contact.getCity(), 0) + 1);
        }
        System.out.println("Şehirlere göre kişi sayısı: " + cityCounts);
    }
}