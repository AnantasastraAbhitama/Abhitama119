public class Main {
    public static void main(String[] args) {
        System.out.println("=== SUPERMARKET ===\n");
        
        // Inisiasi barang
        Barang barang1 = new Barang(102, "Aqua 600ml", 3000);
        Barang barang2 = new Barang(103, "Pepsodent", 8000);
        Barang barang3 = new Barang(104, "Indomie Goreng", 3500);
        
        // Tampilkan daftar barang
        System.out.println("=== DAFTAR BARANG ===");
        barang1.tampilBarang();
        barang2.tampilBarang();
        barang3.tampilBarang();
        
        // Data customer
        System.out.println("\n=== DATA CUSTOMER ===");
        Customer c1 = new Customer(1234, "abhi");
        System.out.println(c1.getInfo());
        
        // Membuat pesanan
        System.out.println("\n=== MEMBUAT PESANAN ===");
        Pesanan pesanan1 = new Pesanan(1, 3);
        c1.tambahPesanan(pesanan1);
        
        // Menambah detail pesanan
        DetailPesanan detail1 = new DetailPesanan(barang1, 3); // Aqua 3x
        DetailPesanan detail2 = new DetailPesanan(barang2, 2); // Pepsodent 2x
        DetailPesanan detail3 = new DetailPesanan(barang3, 5); // Indomie 5x
        
        System.out.println("\n=== DETAIL PESANAN ===");
        detail1.tampilDetail();
        detail2.tampilDetail();
        detail3.tampilDetail();
        
        // Menghitung total
        double totalBelanja = detail1.getSubtotal() + detail2.getSubtotal() + detail3.getSubtotal();
        pesanan1.setTotal(totalBelanja);
        
        System.out.println("\nTotal Belanja: Rp " + totalBelanja);
        
        // Proses pembayaran - CASH
        System.out.println("\n=== PROSES PEMBAYARAN CASH ===");
        Payment cash1 = new Payment(201, totalBelanja, 50000);
        cash1.prosesPayment();
        
        // Tampilkan struk
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        Struk struk1 = new Struk(pesanan1, cash1);
        struk1.cetakStruk();
        
        System.out.println("\n=== TERIMA KASIH ===");
    }
}