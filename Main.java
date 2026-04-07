import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        sc.nextLine();
      
        HashMap<String, Student> data = new HashMap<>();

        for (int i = 0; i < N; i++) {
            String input = sc.nextLine();
            String[] parts = input.split(" ");

            String cmd = parts[0];

            switch (cmd) {

                case "CREATE":
                    String tipe = parts[1];
                    String nama = parts[2];

                    if (data.containsKey(nama)) {
                        System.out.println("Akun sudah terdaftar");
                    } else {
                        if (tipe.equals("REGULER")) {
                            data.put(nama, new Reguler(nama));
                        } else {
                            data.put(nama, new Beasiswa(nama));
                        }
                        System.out.println(tipe + " " + nama + " berhasil dibuat");
                    }
                    break;

                case "SAVE":
                    nama = parts[1];
                    int jumlah = Integer.parseInt(parts[2]);

                    if (!data.containsKey(nama)) {
                        System.out.println("Akun tidak ditemukan");
                    } else {
                        data.get(nama).save(jumlah);
                    }
                    break;

                case "TAKE":
                    nama = parts[1];
                    jumlah = Integer.parseInt(parts[2]);

                    if (!data.containsKey(nama)) {
                        System.out.println("Akun tidak ditemukan");
                    } else {
                        Student s = data.get(nama);
                        boolean berhasil = s.take(jumlah);

                        if (!berhasil) {
                            System.out.println("Saldo " + nama + " tidak cukup");
                        } else {
                            System.out.println("Saldo " + nama + ": " + s.saldo);
                        }
                    }
                    break;

                case "CHECK":
                    nama = parts[1];

                    if (!data.containsKey(nama)) {
                        System.out.println("Akun tidak ditemukan");
                    } else {
                        Student s = data.get(nama);
                        System.out.println(nama + " " + s.getType() + " " + s.saldo);
                    }
                    break;
            }
        }
    }
}