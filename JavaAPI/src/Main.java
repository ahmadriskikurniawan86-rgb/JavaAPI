import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // List untuk menyimpan objek TransactionData yang berhasil diurai
        List<TransactionData> transactionList = new ArrayList<>();

        // Inisialisasi Processor
        TransactionProcessor processor = new TransactionProcessor();

        // --- SESUAIKAN NAMA FILE DI SINI ---
        String fileName = "filename.txt";
        // -----------------------------------

        System.out.println("--- Memulai Pembacaan dan Pemrosesan Data dari " + fileName + " ---");

        // Menggunakan try-with-resources
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;

                // Lewati baris kosong
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    // Menganalisis (parse) baris menjadi objek TransactionData
                    TransactionData transaction = processor.parseSalesData(line);

                    // Tambahkan ke List
                    transactionList.add(transaction);

                    // Tampilkan hasil (opsional)
                    System.out.println("[SUCCESS] Baris " + lineNumber + " diproses: " + transaction.getProductName() + ", Qty: " + transaction.getQuantity());

                } catch (IllegalArgumentException e) {
                    // Laporkan baris yang tidak valid
                    System.err.println("[ERROR] Baris " + lineNumber + " tidak valid. Data: \"" + line + "\". Pesan: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            // Tangkap kesalahan file (misalnya, file tidak ditemukan)
            System.err.println("\n--- GAGAL ---");
            System.err.println("Error membaca file: " + fileName + ". Pastikan file ada di lokasi yang sama dengan kode Java.");
            e.printStackTrace();
        }

        System.out.println("\n--- RINGKASAN PEMROSESAN AKHIR ---");
        System.out.println("Total Transaksi yang berhasil diproses: **" + transactionList.size() + "**");

        // Contoh perhitungan total semua penjualan
        double totalSales = transactionList.stream()
                .mapToDouble(TransactionData::getTotalPrice)
                .sum();

        System.out.println("Total Nilai Penjualan Keseluruhan: **" + String.format("%,.2f", totalSales) + "**");

        // Contoh loop untuk menampilkan semua data yang telah diproses
        if (!transactionList.isEmpty()) {
            System.out.println("\n--- DAFTAR TRANSAKSI ---");
            for (TransactionData transaction : transactionList) {
                System.out.println("- " + transaction);
            }
        }
    }
}