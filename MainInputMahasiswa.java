import java.util.Scanner;

public class MainInputMahasiswa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean dataValid = false;
        Mahasiswa mhs = null;

        while (!dataValid) {
            try {
                System.out.println("=== INPUT DATA MAHASISWA ===");
                System.out.print("Masukkan NIM (10 digit)         : ");
                String nim = sc.nextLine();

                System.out.print("Masukkan Nama                   : ");
                String nama = sc.nextLine();

                System.out.print("Masukkan Usia (17-40)           : ");
                int usia = Integer.parseInt(sc.nextLine());

                System.out.print("Masukkan Jurusan (SI/TI/SK/MI/KA): ");
                String jurusan = sc.nextLine().toUpperCase();

                mhs = new Mahasiswa(nim, nama, usia, jurusan);
                
                // Lakukan validasi
                ValidatorMahasiswa.validasi(mhs);

                // Jika tidak ada exception yang dilempar, ubah status menjadi valid
                dataValid = true;

            } catch (NIMFormatException e) {
                System.out.println("[Error NIM] " + e.getMessage() + "\nSilakan coba lagi.\n");
            } catch (UsiaTidakValidException e) {
                System.out.println("[Error Usia] " + e.getMessage() + "\nSilakan coba lagi.\n");
            } catch (JurusanNotFoundException e) {
                System.out.println("[Error Jurusan] " + e.getMessage() + "\nSilakan coba lagi.\n");
            } catch (NumberFormatException e) {
                System.out.println("[Error Input] Usia harus berupa angka bulat!\nSilakan coba lagi.\n");
            }
        }

        // Menampilkan data jika sudah valid
        System.out.println("\n=== DATA MAHASISWA BERHASIL DISIMPAN ===");
        System.out.println("NIM     : " + mhs.getNim());
        System.out.println("Nama    : " + mhs.getNama());
        System.out.println("Usia    : " + mhs.getUsia() + " tahun");
        System.out.println("Jurusan : " + mhs.getJurusan());

        sc.close();
    }
}