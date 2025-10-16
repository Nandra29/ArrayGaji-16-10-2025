public class ArrayGaji {
    public static void main(String[] args) {
        
        int Gaji[]={20000,900000,30000,70000,45000};
        int TotalGaji = 0;

         String namaKaryawan[]= {"Asep","Andre","Asep","Deyok","Prabrubu"};
      for ( int i = 0; i < Gaji.length; i++) {
           TotalGaji += Gaji[i];
           System.out.println(namaKaryawan[i]+ " dengan Gaji "+ Gaji[i]);
      }
        int rataGaji=TotalGaji / Gaji.length;
        
        System.out.println("Total Gaji Karyawan = Rp "+TotalGaji);
        System.out.println("Rata Rata Gaji Karyawan = Rp "+ rataGaji);
    }
    
}
