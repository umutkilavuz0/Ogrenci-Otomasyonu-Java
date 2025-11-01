import java.util.ArrayList;

public class OgrenciRepo {
	 private final ArrayList<Ogrenci> liste = new ArrayList<>();
	    private int siraId = 1;

	    public Ogrenci ekle(String ad, int yas) {
	        Ogrenci o = new Ogrenci(siraId++, ad, yas);
	        liste.add(o);
	        return o;
	    }

	    public boolean sil(int id) {
	        return liste.removeIf(o -> o.getId() == id);
	    }

	    public boolean guncelle(int id, String yeniAd, int yeniYas) {
	        for (Ogrenci o : liste) {
	            if (o.getId() == id) {
	                if (yeniAd != null && !yeniAd.isBlank()) o.setAd(yeniAd);
	                if (yeniYas > 0) o.setYas(yeniYas);
	                return true;
	            }
	        }
	        return false;
	    }

	    public ArrayList<Ogrenci> tumu() {
	        return new ArrayList<>(liste);
	    }

	    public Ogrenci bulId(int id) {
	        for (Ogrenci o : liste) if (o.getId() == id) return o;
	        return null;
	    }
}
