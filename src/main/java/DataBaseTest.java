

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataBaseTest {
    public static void main(String[] args) {
        //MySQL sunucu adresi ve Workbench' te oluşturduğumuz veri tabanının adı
        String url = "jdbc:mysql://localhost:3306/ecuytap_automation_db";
        String username = "root";
        String password = "mysql.sifre236"; // root şifremizi yazıyoruz.


        try {
            // 1. Veri tabanına bağlantıyı başlatıyoruz
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println(">>> MySQL Veri Tabanına Başarıyla Bağlanıldı! <<< ");

            // 2. SQL sorgusu gönderebilmek için bir ifade (Statement) oluşturuyoruz
            Statement statement = connection.createStatement();

            // Kullanıcı Ekleme (Insert)
           // Not: Eğer bu kullanıcı veri tabanında zaten varsa hata vermemesi için 'IGNORE' komutunu ekledik
            String insertQuery = "INSERT IGNORE INTO users (username, email, password, role) " +
                    "VALUES ('otomasyon_kullanicisi' , 'otomasyon@ecuytap.com', 'AutoPass123!', 'customer')";

            statement.executeUpdate(insertQuery);
            System.out.println("=> Test kullanıcısı işlemi kontrol edildi/eklendi.");

            //Veri Güncelleme
            //Eklediğimiz otomasyon kullanıcısının rolünü 'customer' yerine 'admin' yapıyoruz
            String updateQuery = "UPDATE users SET role = 'admin' WHERE username = 'otomasyon_kullanicisi'";
            statement.executeUpdate(updateQuery);
            System.out.println("=> Veri Güncelleme: 'otomasyon_kullanicisi' rolü admin olarak güncellendi ");


            // Veri Silme
            //Örnek olarak sistemdeki 'test_user2' isimli test kullanıcısını siliyoruz
            String deleteQuery = "DELETE FROM users WHERE username = 'test_user2'";
            statement.executeUpdate(deleteQuery);
            System.out.println("=> Veri Silme: 'test_user2' isimli kullanıcı veri tabanından silindi.");

             // MySQL de  WORKBENCH'TE OLUŞTURDUĞUMUZ ÜRÜNLERİ(ve ürün tablosunu) JAVA'YA YANSITMA ---
            //Products tablosundaki tüm verileri çekiyoruz.
            ResultSet productResultSet = statement.executeQuery("SELECT * FROM products");

            System.out.println("--- E-Ticaret Sitesi Test Ürünleri --- ");
            while (productResultSet.next()) {
                String name = productResultSet.getString("product_name");
                 double price = productResultSet.getDouble("price");
                 int stock = productResultSet.getInt("stock");
                 String cat = productResultSet.getString("category");

                System.out.println("Ürün: " + name + " | Fiyat: $" + price + " | Stok: " + stock + " | Kategori: " + cat);

            }
            System.out.println("-------------------------------------------------\n");


            // 3. users tablosundaki tüm verileri çekmek için sorguyu çalıştırıyoruz
            ResultSet resultSet = statement.executeQuery("SELECT * FROM users");

            //4. Tablodaki verileri satır satır okuyup Intellij konsoluna yazdırıyoruz
            System.out.println("\n--- Kayıtlı Test Kullanıcıları ---");
            while (resultSet.next()) {
                String user = resultSet.getString("username");
                String mail = resultSet.getString("email");
                String rol = resultSet.getString("role");

                System.out.println("Kullanıcı Adı:" + user + " | E-posta: " + mail + " | Rolü: " + rol);
            }

            // 5. İşimiz bittiğinde bağlantıyı güvenli bir şekilde kapatıyoruz
               connection.close();
            System.out.println("Veritabanı bağlantısı kapatıldı.");


        }catch (Exception e){
            System.out.println("Bağlantı hatası oluştu: " + e.getMessage());
            e.printStackTrace();
        }


    }
}

/*
import java.sql.*;

public class DatabaseTest {
    // Şifrenizi buraya bir kez yazmanız yeterli
    private static final String URL = "jdbc:mysql://localhost:3306/ecuytap_automation_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "KENDI_ROOT_SIFRENIZI_BURAYA_YAZIN";

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            System.out.println(">>> MySQL Veri Tabanına Başarıyla Bağlanıldı! <<<");

            // 1. İşlem: Kullanıcı Ekle (İhtiyacınıza göre burayı açıp kapatabilirsiniz)
            kullaniciEkle(connection, "otomasyon_kullanicisi", "otomasyon@ecuytap.com", "AutoPass123!");

            // 2. İşlem: Kullanıcıları Listele
            kullanicilariListele(connection);

        } catch (Exception e) {
            System.out.println("Hata oluştu: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // --- KULLANICI EKLEME METODU ---
    public static void kullaniciEkle(Connection conn, String username, String email, String password) throws SQLException {
        String insertSQL = "INSERT INTO users (username, email, password, role) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
            pstmt.setString(1, username);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setString(4, "customer");

            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("=> BAŞARILI: " + username + " veri tabanına eklendi.");
        } catch (SQLException e) {
            // Eğer kullanıcı zaten varsa hata vermemesi için önlem
            System.out.println("Kullanıcı eklenemedi (Muhtemelen zaten var): " + e.getMessage());
        }
    }

    // --- KULLANICI LİSTELEME METODU ---
    public static void kullanicilariListele(Connection conn) throws SQLException {
        String selectSQL = "SELECT * FROM users";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(selectSQL)) {
            System.out.println("\n--- Kayıtlı Test Kullanıcıları ---");
            while (rs.next()) {
                System.out.println("Kullanıcı: " + rs.getString("username") + " | E-posta: " + rs.getString("email"));
            }
            System.out.println("----------------------------------\n");
        }
    }
}
 */