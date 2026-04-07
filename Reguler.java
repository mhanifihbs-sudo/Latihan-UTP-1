class Reguler extends Student {

    Reguler(String nama) {
        super(nama);
    }

    @Override
    String getType() {
        return "REGULER";
    }
}