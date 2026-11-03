public class mobil2beraksi {
    public static void main(String [] args){
        mobil2 mbl = new mobil2("Marcedes Benz", "Sport");
        mbl.setBahanbakar("Bensin");
        mbl.setCC(15000.00);
        // dapatkan informasi dari mobil
        System.out.println("Merk: " + mbl.getMerk());
        System.out.println("Jenis: " + mbl.getJenis());
        System.out.println("Bahan bakar: " + mbl.getBahanbakar());
        System.out.println("Cylinder: " + mbl.getCC());
    }
}
