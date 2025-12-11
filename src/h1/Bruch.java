package h1;

public class Bruch {
	int zaehler=1,nenner=5;
	Bruch(int zaehler, int nenner){
		this.zaehler = zaehler;
		this.nenner = nenner;
	}
	private int ggT(int x,int y) {
		int rest=1;
		while(rest!=0) {
			rest=x % y;
			x=y;
			y=rest;
		}
		return Math.abs(x);
	}
	public void shorten() {
		int ggT=ggT(zaehler,nenner);
		zaehler=zaehler/ggT;
		nenner=nenner/ggT;
	}
	public boolean hasSameValueAs(Bruch b) {
		Bruch b1_temp = new Bruch(this.zaehler,this.nenner);
		b1_temp.shorten();
		Bruch b2_temp = new Bruch(b.zaehler,b.nenner); 
		b2_temp.shorten();
		if(b.zaehler==this.zaehler&&b.nenner==this.nenner) {
			return true;
		}
		return false;
	}
}
