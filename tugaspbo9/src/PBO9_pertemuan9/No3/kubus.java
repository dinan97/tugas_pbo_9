
package PBO9_pertemuan9.No3;
class Kubus {
    private final double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}