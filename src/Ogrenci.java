
public class Ogrenci {
private int id;
private String ad;
private int yas;
public Ogrenci(int id,String ad,int yas) {
	
	this.id = id;
	this.ad = ad;
	this.yas = yas;
	
}
public int getId() { return id; }
public String getAd() { return ad; }
public int getYas() { return yas; }

public void setAd(String ad) { this.ad = ad; }
public void setYas(int yas) { this.yas = yas; }

@Override
public String toString() { return id + " - " + ad + " (" + yas + ")"; }

	
}
