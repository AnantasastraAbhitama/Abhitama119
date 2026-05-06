public class Payment {
    private int paymentId;
    private double total;
    private String metode;
    private String status;
    private double jumlahDibayar;
    private double kembalian;

    // Constructor untuk Cash
    public Payment(int paymentId, double total, double jumlahDibayar) {
        this.paymentId = paymentId;
        this.total = total;
        this.metode = "Cash";
        this.status = "Belum dibayar";
        this.jumlahDibayar = jumlahDibayar;
        this.kembalian = 0;
    }

    public void prosesPayment() {
        System.out.println("Memproses pembayaran...");
        System.out.println("ID Payment: " + paymentId);
        System.out.println("Metode: " + metode);
        System.out.println("Total: Rp " + total);
        System.out.println("Jumlah dibayar: Rp " + jumlahDibayar);
        
        if (jumlahDibayar >= total) {
            this.kembalian = jumlahDibayar - total;
            this.status = "Lunas";
            System.out.println("Pembayaran BERHASIL!");
            if (kembalian > 0) {
                System.out.println("Kembalian: Rp " + kembalian);
            } else {
                System.out.println("Uang pas, tidak ada kembalian.");
            }
        } else {
            this.status = "Gagal - Dana tidak mencukupi";
            System.out.println("Pembayaran GAGAL! Uang tidak cukup.");
            System.out.println("Kekurangan: Rp " + (total - jumlahDibayar));
        }
    }

    public String getStatus() { 
        return status; 
    }
    
    public double getTotal() { 
        return total; 
    }
    
    public String getMetode() { 
        return metode; 
    }
    
    public int getPaymentId() {
        return paymentId;
    }
    
    public double getKembalian() {
        return kembalian;
    }
    
    public double getJumlahDibayar() {
        return jumlahDibayar;
    }

    public void tampilkanPayment() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Total: Rp " + total);
        System.out.println("Metode: " + metode);
        System.out.println("Jumlah dibayar: Rp " + jumlahDibayar);
        if (status.equals("Lunas") && kembalian > 0) {
            System.out.println("Kembalian: Rp " + kembalian);
        }
        System.out.println("Status: " + status);
    }
}