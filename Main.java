import model.*;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("001", "Bank Indonesia");

        Nasabah nasabah = new Nasabah(1, "Arya", "Bali", "2005-01-01");

        Rekening rekening = new SavingAccount(12345, 1000000, 0.05);
        nasabah.tambahRekening(rekening);

        ATM atm = new ATM(101, "Denpasar");

        System.out.println("Saldo awal: " + rekening.cekSaldo());

        rekening.setorTunai(500000);
        rekening.tarikTunai(200000);

        System.out.println("Saldo akhir: " + rekening.cekSaldo());
    }
}
