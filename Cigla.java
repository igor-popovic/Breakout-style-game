package v3;

import java.awt.*;

public class Cigla extends AktFigura{

	private int w,h;
	private boolean pogodjena=false;
	
	
	public Cigla(Scena scena, int x, int y, int v, int w,int h) {
		super(scena, x, y, Color.RED, v);
		this.w=w;
		this.h=h;
	}

	//vrati se na ovo i crtaj metodu
	@Override
	protected void azuriraj() {
		if(pogodjena) {
			boja = Color.GRAY;
			pomeri(0, 5);
		} else return;
		
	}

	@Override
	public void crtaj(Graphics g) {
		g.setColor(boja);
		g.fillRect(x-w/2, y-h/2, w, h);
		
	}

	@Override
	public char oznaka() {
		// TODO Auto-generated method stub
		return 'C';
	}

	@Override
	public void pomeri(int dx, int dy) {
		x+=dx;
		y+=dy;
		
		if(y>scena.getHeight()) {
			unisti();
		}
		
	}

	public int w() {return w;}
	public int h() {return h;}
	
	public void pogodi() {
		pogodjena = true;
		scena.repaint();
	}
	
	public boolean pogodjena() {
		return pogodjena;
	}
	
	
	
	
}
