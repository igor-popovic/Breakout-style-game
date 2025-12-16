package v3;

import java.awt.*;
import java.util.ArrayList;

public class Scena extends Canvas {

	
	private ArrayList<Figura> figure;
	
	public Scena() {
		figure = new ArrayList<>();
	}
	
	
	public synchronized void dodaj(Figura f) {
		figure.add(f);
		
	}
	
	public synchronized Figura dohvati(int ind) {
		if(ind>=0 || ind <figure.size()) return figure.get(ind);
		else return null;
	}

	public synchronized void ukloni(Figura f) {
		// TODO Auto-generated method stub
		if(figure.contains(f)) figure.remove(f);
	}
	
	public synchronized void pokreni() {
		for(Figura f : figure) {
			if( f instanceof AktFigura) {
				((AktFigura)f).kreni();
			}
		}
	}
	
	public synchronized void prekini() {
		for(Figura f : figure) {
			if( f instanceof AktFigura) {
				((AktFigura)f).prekini();
			}
		}
	}
	
	//ovo sam ja dodao da bih iterirao kroz figure
	public int broj() {return figure.size();}
	
	@Override
	public synchronized void paint(Graphics g) {
		
		
		for(Figura f : figure) {
			f.crtaj(g);
		}
	}
	
	

}
