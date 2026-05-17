public class PengirimanCargo extends Pengiriman implements Pembayaran {
    private double volume;  

    public PengirimanCargo(String resi, String namaBarang, float beratBarang, int biayaPengiriman, double volume) {
        super(resi, namaBarang, beratBarang, biayaPengiriman);
        this.volume = volume;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    @Override
    public String getTipe() {
        return "Pengiriman Cargo";
    }

    @Override
    public int hitungBiayaFinal() {
        int biayaTambahan = (int) (this.volume * 10000); 
        return this.biayaPengiriman + biayaTambahan;
    }

    @Override
    public boolean verifikasiPembayaran() {
        if (this.biayaPengiriman > 0 && this.volume > 0) {
            System.out.println("Pembayaran untuk Pengiriman Cargo dengan resi " + this.resi + " (Volume: " + this.volume + " m3) berhasil diverifikasi!");
            return true;
        }
        System.out.println("Pembayaran untuk Pengiriman Cargo dengan resi " + this.resi + " (Volume: " + this.volume + " m3) gagal diverifikasi!");
        return false;
    }
}
