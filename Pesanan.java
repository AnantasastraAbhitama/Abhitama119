public class Pesanan {
    private int idPesanan;
    private int jmlBarang;
    private double total;

    public Pesanan(int idPesanan, int jmlBarang) {
        this.idPesanan = idPesanan;
        this.jmlBarang = jmlBarang;
        this.total = 0;
    }
    
    public void setTotal(double total) {
        if (total >= 0) {
            this.total = total;
        } else {
            System.out.println("Error: Total tidak boleh negatif!");
            this.total = 0;
        }
    }
    
    public void tampilkanPesanan() {
        System.out.println("ID Pesanan: " + idPesanan);
        System.out.println("Jumlah Barang: " + jmlBarang);
        System.out.println("Total: Rp " + total);
    }
    
    public int getidPesanan() {
        return idPesanan;
    }
    
    public int getJmlBarang() {
        return jmlBarang;
    }
    
    public double getTotal() {
        return total;
    }
}