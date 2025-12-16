package v3;

import java.awt.Color;
import java.awt.Graphics;

public class Igrac extends Figura {

	private int w, h;
	
	public Igrac(Scena scena, int w, int h) {
		super(scena, scena.getWidth()/2, scena.getHeight()-20, Color.BLUE);
		
		this.w=w;
		this.h=h;
	}

	@Override
	public synchronized void crtaj(Graphics g) {
		g.setColor(boja);
		g.fillRect(x-w/2, y-h/2, w, h);	
	}

	@Override
	public char oznaka() {
		return 'I';
	}

	@Override
	public void pomeri(int dx, int dy) {
		x+=dx;
		y+=dy;
		//mozda i ne treba da se uvecava y jer je y=const
		//isto vazi i za x koord kod cigle
		
		if(x<=w/2) x=w/2;
		if(x >= scena.getWidth()-w/2) x= scena.getWidth()-w/2;
		
	}

	public int w() {return w;}
	public int h() {return h;}
	
	public void ispali() {
		
		//ovdje kaze poluprecnika, 
		//vjv misle na precnik al ovdje sam uzeo da su rekli ispreavno
		
		new Loptica(scena, x, y-(h/2)*3, 10, 2*h).kreni();
		
		
		
	}
	
	
}
