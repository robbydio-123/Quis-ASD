public class MataKuliah22 {
    String kodeMK;
    String namaMK;
    int sks;

    // Konstruktor
    public MataKuliah22(String kodeMK, String namaMK, int sks) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
    }

    void tampilkanInfo() {
        System.out.println("Kode MK : " + kodeMK);
        System.out.println("Nama MK : " + namaMK);
        System.out.println("SKS     : " + sks);
        System.out.println("---------------------");
    }

    void ubahNamaMK(String namaBaru) {
        namaMK = namaBaru;
    }

    void ubahSKS(int sksBaru) {
        if (sksBaru >= 2) {
            sks = sksBaru;
        } else {
            System.out.println("SKS tidak boleh kurang dari 2!");
        }
    }
}