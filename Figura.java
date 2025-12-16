package v3;

import java.awt.Color;
import java.awt.Graphics;

public abstract class Figura {

	protected Scena scena;
	protected int x,y;
	protected Color boja;
	
	public Figura(Scena scena, int x, int y, Color boja) {
		this.scena = scena;
		this.x = x;
		this.y = y;
		this.boja = boja;
		
		scena.dodaj(this);
	}
	
	//ovo ne radi iz nekog razoga
	public synchronized void unisti() {
		scena.ukloni(this);
	}
	
	public int x() {return x;}
	public int y() {return y;}
	
	
	public abstract void crtaj(Graphics g);
	public abstract char oznaka();
	public abstract void pomeri(int dx,int dy);
	
}
