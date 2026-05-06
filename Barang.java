public class Barang {
    private int idBarang;
    private String namaBarang;
    private double harga;
    
    public Barang(int idBarang, String namaBarang, double harga) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
    }
    
    public int getIdBarang() { 
        return idBarang; 
    }
    
    public String getNamaBarang() { 
        return namaBarang; 
    }
    
    public double getHarga() { 
        return harga; 
    }
    
    public void tampilBarang() {
        System.out.println(idBarang + " | " + namaBarang + " | Rp " + harga);
    }
}