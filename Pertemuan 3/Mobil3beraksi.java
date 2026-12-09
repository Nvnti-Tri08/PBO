public class Mobil3beraksi {
    public static void main(String [] args){
Mobil3 mbl = new Mobil3("Mercedes Benz", "Sport");
mbl.setBahanBakar("Bensin");
mbl.setCC(15000.00);
// menampilkan data mobil
System.out.println("Merk Mobil : " + mbl.getMerk());
System.out.println("Jenis Mobil : " + mbl.getJenis());
System.out.println("Bahan Bakar : " + mbl.getBB());
System.out.println("CC : " + mbl.getCC());
    }
}