import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserAndProductTests {

    String url = "jdbc:mysql://localhost:3306/ecuytap_automation_db";
    String username = "root";
    String password = System.getenv("DB_PASSWORD");

    @BeforeEach
    public void checkPasswordIsSet() {
        Assertions.assertNotNull(password, "HATA: DB_PASSWORD ortam değişkeni tanımlı değil!");
    }

    // 1. TEST: Ürünler tablosu boş olmamalı
    @Test
    public void testProductTableIsNotEmpty() {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) FROM products")) {

            int urunSayisi = 0;
            if (resultSet.next()) {
                urunSayisi = resultSet.getInt(1);
            }

            // Ürün sayısı 0'dan büyükse test geçer, 0 ise kalır
            Assertions.assertTrue(urunSayisi > 0, "HATA: Ürünler tablosu boş görünüyor!");
            System.out.println("TEST BAŞARILI: Veri tabanında toplam " + urunSayisi + " ürün bulundu.");

        } catch (Exception e) {
            Assertions.fail("Veri tabanı bağlantı hatası: " + e.getMessage());
        }
    }

    // 2. TEST: Kullanıcının rolü ve e-postası doğru olmalı
    @Test
    public void testUserRoleAndEmail() {
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement()) {

            // Test verisini kendimiz hazırlıyoruz (başka dosyaya bağımlı olmasın)
            statement.executeUpdate("INSERT IGNORE INTO users (username, email, password, role) " +
                    "VALUES ('otomasyon_kullanicisi', 'otomasyon@ecuytap.com', 'AutoPass123!', 'admin')");
            statement.executeUpdate("UPDATE users SET role = 'admin' WHERE username = 'otomasyon_kullanicisi'");

            ResultSet resultSet = statement.executeQuery(
                    "SELECT * FROM users WHERE username = 'otomasyon_kullanicisi'");

            Assertions.assertTrue(resultSet.next(), "HATA: 'otomasyon_kullanicisi' veri tabanında bulunamadı!");

            String actualRole = resultSet.getString("role");
            String actualEmail = resultSet.getString("email");

            Assertions.assertEquals("admin", actualRole, "HATA: Kullanıcı rolü beklenenden farklı!");
            Assertions.assertEquals("otomasyon@ecuytap.com", actualEmail, "HATA: E-posta adresi hatalı!");

            System.out.println("TEST 2 BAŞARILI: Rol ve e-posta doğrulandı (Rol: " + actualRole + ").");

        } catch (Exception e) {
            Assertions.fail("Test koşulurken bir hata meydana geldi: " + e.getMessage());
        }
    }
}
