import java.util.LinkedList;

public class linkEdlist {

    public static void main(String[] args) {

        // Membuat objek LinkedList bertipe String
        LinkedList<String> siswa = new LinkedList<String>();

        // Menambahkan data siswa
        siswa.add("Ali");
        siswa.add("Pepen");
        siswa.add("Siti");
        siswa.addFirst("Jokowi");
        siswa.addLast("Prabowo");

        // Urutan sekarang: Jokowi, Ali, Pepen, Siti, Prabowo

        System.out.println("Data paling awal:");
        System.out.println(siswa.getFirst());

        System.out.println("Data paling akhir:");
        System.out.println(siswa.getLast());

        System.out.println("Data pada indeks ke-2:");
        System.out.println(siswa.get(2));

        System.out.println("Banyaknya data:");
        System.out.println(siswa.size());

        System.out.println();
        System.out.println("Daftar seluruh siswa:");
        for (String nama : siswa) {
            System.out.println(nama);
        }

        // Menghapus data pada indeks ke-3
        System.out.println();
        System.out.println("Menghapus data pada indeks ke-3...");
        siswa.remove(3);

        System.out.println();
        System.out.println("Daftar siswa setelah dihapus:");
        for (String nama : siswa) {
            System.out.println(nama);
        }

        // Mengubah data pada indeks ke-3
        System.out.println();
        System.out.println("Mengubah data pada indeks ke-3...");
        siswa.set(3, "Hafiz");

        System.out.println();
        System.out.println("Daftar siswa setelah diubah:");
        for (String nama : siswa) {
            System.out.println(nama);
        }

        // Menghapus seluruh data
        System.out.println();
        System.out.println("Mengosongkan seluruh data...");
        siswa.clear();

        System.out.println("Jumlah data sekarang: " + siswa.size());
    }
}