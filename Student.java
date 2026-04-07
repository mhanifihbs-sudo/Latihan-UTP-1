class Student {
    String nama;
    int saldo;

    Student(String nama) {
        this.nama = nama;
        this.saldo = 0;
    }

    void save(int jumlah) {
        saldo += jumlah;
        System.out.println("Saldo " + nama + ": " + saldo);
    }

    boolean take(int jumlah) {
        if (saldo < jumlah) {
            return false;
        }
        saldo -= jumlah;
        return true;
    }

    String getType() {
        return "Student";
    }
}