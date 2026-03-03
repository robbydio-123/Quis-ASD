public class Mahasiswa22 {
    String nim;
    String nama;
    int tahunMasuk;
    MataKuliah22[] mataKuliahDiambil;
    int jumlahMK = 0;

    // Konstruktor
    public Mahasiswa22(String nim, String nama, int tahunMasuk, int kapasitasMK) {
        this.nim = nim;
        this.nama = nama;
        this.tahunMasuk = tahunMasuk;
        mataKuliahDiambil = new MataKuliah22[kapasitasMK];
    }

    void tambahMataKuliah(MataKuliah22 mk) {
        if (jumlahMK < mataKuliahDiambil.length) {
            mataKuliahDiambil[jumlahMK] = mk;
            jumlahMK++;
        } else {
            System.out.println("Mata kuliah penuh!");
        }
    }

    int hitungTotalSKS() {
        int total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += mataKuliahDiambil[i].sks;
        }
        return total;
    }

    void tampilkanInfo() {
        System.out.println("NIM         : " + nim);
        System.out.println("Nama        : " + nama);
        System.out.println("Tahun Masuk : " + tahunMasuk);
        System.out.println("Daftar Mata Kuliah:");

        for (int i = 0; i < jumlahMK; i++) {
            mataKuliahDiambil[i].tampilkanInfo();
        }

        System.out.println("Total SKS : " + hitungTotalSKS());
        System.out.println("=============================");
    }
}