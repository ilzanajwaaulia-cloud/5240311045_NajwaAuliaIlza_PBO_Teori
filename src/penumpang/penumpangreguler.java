
package penumpang;

/**
 *
 * @author najwaauliailza
 */
public class penumpangreguler extends PenumpangAbstrak {

    public penumpangreguler(String nama, String noTiket) {
        super(nama, noTiket);
    }

    // Overriding method
    @Override
    public double hitungHargaTiket() {
        return 50000;
    }
}
