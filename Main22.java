public class Main22 {
    public static void main(String[] args) {

        // Membuat object MataKuliah22
        MataKuliah22 mk1 = new MataKuliah22("101", "Algoritma", 3);
        MataKuliah22 mk2 = new MataKuliah22("102", "Struktur Data", 4);
        MataKuliah22 mk3 = new MataKuliah22("103", "Basis Data", 3);

        mk1.ubahNamaMK("Algoritma dan Pemrograman");
        mk1.ubahSKS(4);
        mk1.ubahSKS(1);

        Mahasiswa22 mhs1 = new Mahasiswa22("230022", "Robby Dio", 2023, 5);

    
        mhs1.tambahMataKuliah(mk1);
        mhs1.tambahMataKuliah(mk2);
        mhs1.tambahMataKuliah(mk3);

        // Menampilkan data
        mhs1.tampilkanInfo();
    }
}