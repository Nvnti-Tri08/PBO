public class mobil2 {
    // instansi
private String merk;
private String jenis;
private String bahanbakar;
private double cc;

// konstruktor
public mobil2(String mrk, String jns) {
merk = mrk;
jenis = jns;
}
public void setMerk(String mrk) {merk = mrk;}
public void setJenis(String jns) {jenis = jns;}
public void setBahanbakar(String bb) {bahanbakar = bb;}
public void setCC(double cyl) {cc = cyl;}
public String getMerk() {return merk;}
public String getJenis() {return jenis;}
public String getBahanbakar() {return bahanbakar;}
public double getCC() {return cc;}
}