package PraktikumPemlan.Modul3Bab8;

public class Manusia implements MakhlukHidup, Identitas{
    private String nama;
    private int umur;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    @Override
    public void makan() {
    System.out.println("Makan pakai sendok garpu");}

    @Override
    public void berjalan() {
    System.out.println("Jalan pakai dua kaki");}

    @Override
    public void bersuara() {
    System.out.println("Suaranya merdu");}

    @Override
    public void bersosialisasi() {
    System.out.println("Makhluk sosial");}
    

    @Override
    public void tampilkanNama() {
    System.out.println("Nama saya: " + this.nama);}
    
    @Override
    public void tampilkanUmur() {
    System.out.println("Umur saya: " + this.umur);}
}
