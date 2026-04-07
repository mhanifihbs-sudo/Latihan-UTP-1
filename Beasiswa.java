class Beasiswa extends Student {

    Beasiswa(String nama) {
        super(nama);
    }

    @Override
    boolean take(int jumlah) {
        int total = jumlah + 1000; // potongan
        if (saldo < total) {
            return false;
        }
        saldo -= total;
        return true;
    }

    @Override
    String getType() {
        return "BEASISWA";
    }
}