import java.util.Arrays;
import java.util.List;

public class ValidatorMahasiswa {
    public static void validasi(Mahasiswa m) 
            throws NIMFormatException, UsiaTidakValidException, JurusanNotFoundException {
        
        // 1. Validasi NIM (harus 10 digit angka)
        if (m.getNim() == null || !m.getNim().matches("\\d{10}")) {
            throw new NIMFormatException("NIM harus terdiri dari tepat 10 digit angka!");
        }

        // 2. Validasi Usia (17 - 40 tahun)
        if (m.getUsia() < 17 || m.getUsia() > 40) {
            throw new UsiaTidakValidException("Usia harus berada di antara 17 hingga 40 tahun!");
        }

        // 3. Validasi Jurusan (SI, TI, SK, MI, KA)
        List<String> daftarJurusan = Arrays.asList("SI", "TI", "SK", "MI", "KA");
        if (m.getJurusan() == null || !daftarJurusan.contains(m.getJurusan().toUpperCase())) {
            throw new JurusanNotFoundException("Jurusan tidak valid! Pilihan yang tersedia: SI, TI, SK, MI, KA.");
        }
    }
}