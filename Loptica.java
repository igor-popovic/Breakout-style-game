package v3;

import java.awt.*;

public class Loptica extends AktFigura {

	private int r;
	//r je PRECNIK
	
	private double vx,vy;
	
	private int brojac=0;
	
	public Loptica(Scena scena, int x, int y, int v,int r) {
		super(scena, x, y, Color.GREEN, v);
		this.r=r;
		brzina();
	}

	
	@Override
	protected void azuriraj() {
		
		++brojac;
		pomeri(pomeraj(vx), pomeraj(vy));
		
		if(brojac%100==0) {
			vx*=1.1;
			vy*=1.1;
		}
		
	}
	
	
	private void brzina() {
		vx= (Math.random()*2-1);
		vy= -(Math.random());
	}
	
	
	private int pomeraj(double a) {
		return (int) (a*vreme);
	}

	@Override
	public void crtaj(Graphics g) {
		g = scena.getGraphics();
		g.setColor(boja);
		g.fillOval(x-r/2, y-r/2, r, r);
	}

	@Override
	public char oznaka() {
		return 'L';
	}

	@Override
	public synchronized void pomeri(int dx, int dy) {
		
		x+=dx;
		y+=dy;
		
		if(x<0) { x= -x; vx=-vx;}
		if(x>scena.getWidth()) x= -x; //vrati se na ovo
		if(y<0) { y= -y; vy = -vy;}
		
		
		for(int i=0; i<scena.broj(); i++) {
			Figura f = scena.dohvati(i);
			if(f.oznaka()=='I') {
				Igrac igrac = (Igrac)f;
				if(new Rectangle(this.x-r/2,this.y-r/2, r,r).intersects(new Rectangle(igrac.x-igrac.w()/2, igrac.y-igrac.h()/2, igrac.w(),igrac.h()))) {
					
					synchronized (igrac) {
						this.y =- this.y;
					}
					
				}
			} else if(f.oznaka()=='C') {
				Cigla cigla = (Cigla)f;
				boolean saStrane = Math.abs(cigla.x-x) <= cigla.w()/2+r/2;
				boolean odozdo = Math.abs(cigla.y-y) <= cigla.h()/2 + r/2;
				if(!cigla.pogodjena() && new Rectangle(this.x-r/2,this.y-r/2, r,r).intersects(new Rectangle(cigla.x-cigla.w()/2, cigla.y-cigla.h()/2, cigla.w(),cigla.h()))) { //vidio na netu
					
					synchronized (this) {
						if(odozdo) this.vy =- this.vy;
						if(saStrane) this.vx= -this.vx;
						cigla.pogodi();
					}
					
				}
			}
		
		}
	}
	
}
