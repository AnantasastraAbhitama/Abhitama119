public class Struk {
    private Pesanan pesanan;
    private Payment payment;
    
    public Struk(Pesanan pesanan, Payment payment) {
        this.pesanan = pesanan;
        this.payment = payment;
    }
    
    public void cetakStruk() {
        System.out.println("=================================");
        System.out.println("         STRUK PEMBAYARAN        ");
        System.out.println("=================================");
        System.out.println("ID Payment: " + payment.getPaymentId());
        System.out.println("ID Pesanan: " + pesanan.getidPesanan());
        System.out.println("Jumlah Barang: " + pesanan.getJmlBarang());
        System.out.println("---------------------------------");
        System.out.println("Total: Rp " + payment.getTotal());
        System.out.println("Metode: " + payment.getMetode());
        System.out.println("Dibayar: Rp " + payment.getJumlahDibayar());
        if (payment.getKembalian() > 0) {
            System.out.println("Kembalian: Rp " + payment.getKembalian());
        }
        System.out.println("Status: " + payment.getStatus());
        System.out.println("=================================");
    }
}