package penumpang;

/**
 *
 * @author najwaauliailza
 */
public class penumpangvip extends PenumpangAbstrak {

    public penumpangvip(String nama, String noTiket) {
        super(nama, noTiket);
    }

    // Overriding method
    @Override
    public double hitungHargaTiket() {
        return 100000;
    }
}
