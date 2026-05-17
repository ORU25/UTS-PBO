public class PengirimanRegular extends Pengiriman implements Pembayaran {
    private int hariPengiriman;

    public PengirimanRegular(String resi, String namaBarang, float beratBarang, int biayaPengiriman, int hariPengiriman) {
        super(resi, namaBarang, beratBarang, biayaPengiriman);
        this.hariPengiriman = hariPengiriman;
    }

    public int getHariPengiriman() {
        return hariPengiriman;
    }

    public void setHariPengiriman(int hariPengiriman) {
        this.hariPengiriman = hariPengiriman;
    }

    @Override
    public String getTipe() {
        return "Pengiriman Regular";
    }

    @Override
    public int hitungBiayaFinal() {
        return this.biayaPengiriman;
    }

    @Override
    public boolean verifikasiPembayaran() {
        if (this.biayaPengiriman > 0) {
            System.out.println("Pembayaran untuk Pengiriman Regular dengan resi " + this.resi + " berhasil diverifikasi!");
            return true;
        }
        System.out.println("Pembayaran untuk Pengiriman Regular dengan resi " + this.resi + " gagal diverifikasi!");
        return false;
    }
}
