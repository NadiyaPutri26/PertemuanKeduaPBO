/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuankedua;

/**
 *
 * @author Huawei
 */
public class siswa extends manusia implements KetuaOrganisasi, Desainner, GuruLes {

    private String sekolah;
    private String asal;

    public siswa(String bernama, String sekolah, String asal, String berfikir) {
        super(bernama, berfikir);
        this.sekolah = sekolah;
        this.asal = asal;
    }

    public void memimpin() {
        System.out.println(getBernama() + " sedang memimpin rapat OSIS di " + sekolah);
    }

    public void memilih() {
        System.out.println(getBernama() + " memilih setiap ketua departemennya");
    }

    public void membagi() {
        System.out.println(getBernama() + " membagi tugas setiap kepada departemen");
    }

    public void menerima() {
        System.out.println(getBernama() + " menerima murid baru untuk les");
    }

    public void mengajar() {
        System.out.println(getBernama() + " mengajar les matematika");
    }

    public void mengetes() {
        System.out.println(getBernama() + " memberikan tes saat mendekati ujian sekolah");
    }

    public void mendesain() {
        System.out.println(getBernama() + " suka membuat poster digital");
    }

    public void membuatProjek() {
        System.out.println(getBernama() + " mengerjakan berbagai projek desain grafis");
    }

    public void menjual() {
        System.out.println(getBernama() + " menjual hasil desainnya");
    }

    public static void main(String[] args) {
        siswa sma = new siswa("Nadiya", "MAN 2 Mojokerto", "Gresik", "Mengerjakan matematika");

        System.out.println("Nama Siswa      : " + sma.getBernama());
        System.out.println("Asal Sekolah    : " + sma.sekolah);
        System.out.println("Asal Daerah     : " + sma.asal);
        System.out.println("Hobi Asah Otak  : " + sma.getBerfikir());

        System.out.println();
        System.out.println(sma.getBernama() + " adalah seorang ketua OSIS");
        sma.memimpin();
        sma.memilih();
        sma.membagi();

        System.out.println();
        System.out.println("Setelah sekolah, " + sma.getBernama() + " bekerja sebagai guru les dirumahnya");
        sma.menerima();
        sma.mengajar();
        sma.mengetes();

        System.out.println();
        System.out.println("Selain itu, " + sma.getBernama() + " juga memiliki pekerjaan lain sebagai graphic designer");
        sma.mendesain();
        sma.membuatProjek();
        sma.menjual();
    }
}
