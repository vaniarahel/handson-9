package Latihan2;

// Implementasikan class PaymentProcessor
public class PaymentProcessor {
    // Method ini menerima objek bertipe interface Pembayaran (Polymorphism)
    public void proses(Pembayaran payment, double jumlah) {
        payment.prosesPembayaran(jumlah);
    }
}
