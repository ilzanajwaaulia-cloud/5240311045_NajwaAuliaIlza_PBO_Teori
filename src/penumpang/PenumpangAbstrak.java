package penumpang;

/**
 *
 * @author najwaauliailza
 */
public abstract class PenumpangAbstrak {
    protected String nama;
    protected String noTiket;

    public PenumpangAbstrak(String nama, String noTiket) {
        this.nama = nama;
        this.noTiket = noTiket;
    }

    // Abstraksi
    public abstract double hitungHargaTiket();

    // Overloading (1)
    public void tampilkanData() {
        System.out.println("Nama        : " + nama);
        System.out.println("No Tiket    : " + noTiket);
        System.out.println("Harga Tiket : Rp " + hitungHargaTiket());
    }

    // Overloading (2)
    public void tampilkanData(String jenis) {
        tampilkanData();
        System.out.println("Jenis       : " + jenis);
    }
}
