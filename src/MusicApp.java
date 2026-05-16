import java.util.ArrayList;
import java.util.Random;

public class MusicApp {

    public static void main(String[] args) {

        //  Öğrenci numarasına göre node sayısı

        int nodeCount =25;


        System.out.println("Toplam şarkı sayısı: " + nodeCount);

        LinkedList mainList = new LinkedList();
        LinkedList popList = new LinkedList();
        LinkedList rockList = new LinkedList();
        LinkedList hiphopList = new LinkedList();

        String[] types = {"Pop", "Rock", "Hiphop"};
        Random rand = new Random();

        // Şarkıları oluştur
        for (int i = 1; i <= nodeCount; i++) {
            String name = "Song" + i;
            String type = types[rand.nextInt(3)];
            int duration = rand.nextInt(300) + 100;
            int likes = rand.nextInt(1000);

            Song song = new Song(name, type, duration, likes);

            mainList.add(song);
            addByType(popList, rockList, hiphopList, song);
        }

        //  1. Ana liste
        System.out.println("\n--- ANA LİSTE ---");
        mainList.printList();

        // 2. Tür listeleri
        System.out.println("\n--- POP LİSTESİ ---");
        popList.printList();

        System.out.println("\n--- ROCK LİSTESİ ---");
        rockList.printList();

        System.out.println("\n--- KLASİK LİSTESİ ---");
        hiphopList.printList();

        //  3. Süreye göre sıralı yeni liste
        LinkedList sortedList = sortByDuration(mainList);

        System.out.println("\n--- SÜREYE GÖRE SIRALI LİSTE ---");
        sortedList.printList();

        //  4. En çok beğenilen 6 şarkı
        Node circular = topLikedCircular(mainList);

        System.out.println("\n--- EN ÇOK BEĞENİLEN 6 ŞARKI (CIRCULAR) ---");
        printCircular(circular);
    }

    //  Türüne göre ekleme
    public static void addByType(LinkedList pop, LinkedList rock, LinkedList klasik, Song song) {
        if (song.type.equals("Pop")) pop.add(song);
        else if (song.type.equals("Rock")) rock.add(song);
        else klasik.add(song);
    }

    //
    //  Süreye göre sıralama
    public static LinkedList sortByDuration(LinkedList original) {
        LinkedList sorted = new LinkedList();

        Node temp = original.head;
        while (temp != null) {
            insertSorted(sorted, temp.data);
            temp = temp.next;
        }
        return sorted;
    }

    private static void insertSorted(LinkedList list, Song song) {
        Node newNode = new Node(song);

        if (list.head == null || song.duration < list.head.data.duration) {
            newNode.next = list.head;
            list.head = newNode;
            return;
        }

        Node temp = list.head;
        while (temp.next != null && temp.next.data.duration < song.duration) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    //  En çok beğenilen 6 şarkı (circular)
    public static Node topLikedCircular(LinkedList list) {
        ArrayList<Song> arr = new ArrayList<>();

        Node temp = list.head;
        while (temp != null) {
            arr.add(temp.data);
            temp = temp.next;
        }

        arr.sort((a, b) -> b.likes - a.likes);

        Node head = null;
        Node prev = null;

        for (int i = 0; i < 6 && i < arr.size(); i++) {
            Node newNode = new Node(arr.get(i));

            if (head == null) head = newNode;
            else prev.next = newNode;

            prev = newNode;
        }

        if (prev != null) prev.next = head; // circular bağlantı

        return head;
    }

    //  Circular liste yazdırma
    public static void printCircular(Node head) {
        if (head == null) return;

        Node temp = head;
        do {
            temp.data.print();
            temp = temp.next;
        } while (temp != head);
    }
}

//CLASSLAR

