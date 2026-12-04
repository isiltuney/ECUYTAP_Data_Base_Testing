

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataBaseTest {
    public static void main(String[] args) {
        //MySQL sunucu adresi ve Workbench' te oluşturduğumuz veri tabanının adı
        String url = "jdbc:mysql://localhost:3306/ecuytap_automation_db";
        String username = "root";
        String password = System.getenv("DB_PASSWORD"); // Şifre koda yazılmaz, ortam değişkeninden okunur


       try (Connection connection = DriverManager.getConnection(url, username, password);
     Statement statement = connection.createStatement()) {

             // 1. Veri tabanına bağlantı başarıyla kuruldu
              System.out.println(">>> MySQL Veri Tabanına Başarıyla Bağlanıldı! <<< ");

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

           
        }catch (Exception e){
            System.out.println("Bağlantı hatası oluştu: " + e.getMessage());
            e.printStackTrace();
        }


    }
}


            System.out.println("----------------------------------\n");
        }
    }
}
 */
