public class KonversiNama {
    public static void main(String[] args) {
        String[] mahasiswa = { "Rizky Pratama", "Siti Nurhaliza", "Ahmad Fauzi", "Dewi Lestari", "Budi Santoso",
                "Nabila Putri", "Fajar Ramadhan", "Intan Permata", "Yoga Saputra", "Aulia Rahma", "Dimas Anggara",
                "Rina Marlina", "Hendra Wijaya", "Salsa Amelia", "Ilham Maulana", "Putri Ayu", "Galih Prakoso",
                "Citra Kirana", "Rendi Kurniawan", "Maya Sari", "Teguh Firmansyah", "Annisa Fitri", "Bayu Nugroho",
                "Lutfi Hakim", "Vina Oktaviani", "Arif Hidayat", "Zahra Khairunnisa", "Eko Prasetyo", "Indah Wulandari",
                "Fikri Alamsyah", "Nadia Safitri", "Agus Setiawan", "Rahmat Hidayatullah", "Wulan Septiani",
                "Kevin Saputra", "Laras Ayuningtyas", "Gilang Permana", "Tiara Anjani", "Yusuf Mahendra",
                "Diah Puspitasari" };

        for (int a = 0; a < mahasiswa.length; a++) {
            String namaKapital = mahasiswa[a].toUpperCase();

            char huruf1 = namaKapital.charAt(0);
            char huruf2 = namaKapital.charAt(1);

            int angka1 = huruf1 - 'A' + 1;
            int angka2 = huruf2 - 'A' + 1;

            String hasil = String.format("%02d%02d", angka1, angka2);

            System.out.println("Nama: " + mahasiswa[a] + " | Kode: " + hasil);

        }
    }
}
