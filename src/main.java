import java.util.Scanner;

public class main {
	 static final Scanner sc = new Scanner(System.in);
	    static final OgrenciRepo repo = new OgrenciRepo();
	public static void main(String[] args) {
		 while (true) {
	            System.out.println("\n1) Ekle  2) Listele  3) Güncelle  4) Sil  5) Bul (ID)  0) Çıkış");
	            System.out.print("Seçim: ");
	            int sec = sayiOku();

	            switch (sec) {
	                case 1 -> ekle();
	                case 2 -> listele();
	                case 3 -> guncelle();
	                case 4 -> sil();
	                case 5 -> bul();
	                case 0 -> { System.out.println("👋 Bye knk!"); return; }
	                default -> System.out.println("❌ Geçersiz seçim");
	            }
	        }
	    }

	    static int sayiOku() {
	        while (!sc.hasNextInt()) { sc.nextLine(); System.out.print("Sayı gir: "); }
	        int v = sc.nextInt(); sc.nextLine(); // buffer temizle
	        return v;
	    }

	    static void ekle() {
	        System.out.print("Ad: "); String ad = sc.nextLine();
	        System.out.print("Yaş: "); int yas = sayiOku();
	        var o = repo.ekle(ad, yas);
	        System.out.println("✅ Eklendi: " + o);
	    }

	    static void listele() {
	        var hepsi = repo.tumu();
	        if (hepsi.isEmpty()) { System.out.println("⚠️ Liste boş"); return; }
	        hepsi.forEach(System.out::println);
	    }

	    static void guncelle() {
	        System.out.print("ID: "); int id = sayiOku();
	        System.out.print("Yeni ad (boş geç → değişmez): "); String ad = sc.nextLine();
	        System.out.print("Yeni yaş (<=0 → değişmez): "); int yas = sayiOku();
	        boolean ok = repo.guncelle(id, ad, yas);
	        System.out.println(ok ? "🔁 Güncellendi" : "❌ ID bulunamadı");
	    }

	    static void sil() {
	        System.out.print("ID: "); int id = sayiOku();
	        boolean ok = repo.sil(id);
	        System.out.println(ok ? "🗑️ Silindi" : "❌ ID bulunamadı");
	    }

	    static void bul() {
	        System.out.print("ID: "); int id = sayiOku();
	        var o = repo.bulId(id);
	        System.out.println(o != null ? "✅ Bulundu: " + o : "❌ Yok");
	    }
	}


