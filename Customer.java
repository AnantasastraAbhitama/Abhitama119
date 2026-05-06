import java.util.ArrayList;

class Customer extends Orang {
    private int idCustomer;
    private ArrayList<Pesanan> daftarPesanan;
    
    public Customer(int idCustomer, String nama) {
        super(nama);
        this.idCustomer = idCustomer;
        this.daftarPesanan = new ArrayList<>();
    }
    
    @Override
    public String getInfo() {
        return "Customer ID: " + idCustomer + 
               ", Nama: " + nama;
    }
    
    public void tambahPesanan(Pesanan pesanan) {
        daftarPesanan.add(pesanan);
        System.out.println("Pesanan nomor " + pesanan.getidPesanan() + 
                          " berhasil dibuat oleh " + nama);
    }
    
    public ArrayList<Pesanan> getDaftarPesanan() {
        return daftarPesanan;
    }
}