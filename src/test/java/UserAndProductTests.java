import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserAndProductTests {


    String url= "jdbc:mysql://localhost:3306/ecuytap_automation_db";
    String username = "root";
    String password = "mysql.sifre236";

    @Test
    public void testProductTableIsNotEmpty(){
        try{
            // 1. Veri tabanına bağlanıyoruz
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            // 2. Ürünler tablosundaki toplam kayıt sayısını çekiyoruz
            ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) FROM products");

            int urunSayisi = 0;
            if (resultSet.next()){
                urunSayisi = resultSet.getInt(1);
            }

            // 3. OTOMASYON DOĞRULAMASI (Assertion)
            // Eğer ürün sayısı 0'dan büyükse test GEÇER (Passed), 0 ise KALIR (Failed).
            Assertions.assertTrue(urunSayisi > 0, "HATA: Ürünler tablosu boş görünüyor!");
            System.out.println("TEST BAŞARILI: Veri tabanında toplam " + urunSayisi + " ürün bulundu.");

            connection.close();
        } catch (Exception e){
            Assertions.fail("Veri tabanı bağlantı hatası veya test başarısız: " + e.getMessage());
        }
    }

    // 2. TEST: Kullanıcı Rolü ve Şifre Doğrulama
     public void  tetUserRolesAndPasswords(){
        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            //Workbench'te rölünü 'admin' yaptığımız otomasyon kullanıcısını sorguluyoruz
            String query = "SELECT * FROM users WHERE username = 'otomasyon_kullanicisi' ";
            ResultSet resultSet = statement.executeQuery(query);

            // Kulanıcının veri tabanında gerçekten var olduğunu doğruluyoruz
            Assertions.assertTrue(resultSet.next(), "HATA: 'otomasyon_kullanicisi' veri tabanında bulunamadı!");

            //Veri tabanından gelen değerleri değişkenlere alıyoruz
            String actualRole = resultSet.getString("role");
            String actualEmail = resultSet.getString("email");

            //OTOMASYON DOĞRULAMALARI (Assertions):
            //Beklenen rol 'admin' olmalı (Çünkü az önce güncellemiştik)
            Assertions.assertEquals("admin", actualRole, "HATA: Kullanıcı rolü beklenenden farklı!");

            //Beklenen e-posta kontrolü
            Assertions.assertEquals("otomasyon@ecuytap.com", actualEmail, "HATA: E-posta adresi hatalı!" );

            System.out.println("TEST 2 BAŞARILI: 'otomasyon_kullanicisi' rolü ve e-postası başarıyla doğrulandı (Rol: " + actualRole + ").");

            connection.close();
        }catch (Exception e){
            Assertions.fail("Test koşulurken bir hata meydana geldi: " + e.getMessage());
        }

     }

}
