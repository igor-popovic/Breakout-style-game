package v3;

import java.awt.Color;

public abstract class AktFigura extends Figura implements Runnable {

	
	protected Thread nit = new Thread(this);
	protected int vreme;
	protected boolean radi=false;
	
	public AktFigura(Scena scena, int x, int y, Color boja, int v) {
		super(scena, x, y, boja);
		vreme = v;
		nit.start();
		
	}
	
	public void run() {
		try {
			
			while(!Thread.interrupted()) {
				synchronized (this) {
					while(!radi) wait();
				}
				
				azuriraj();
				scena.repaint();
				Thread.sleep(vreme);
				
			}
		} catch(InterruptedException e) {}
	}

	protected abstract void azuriraj();
	
	public synchronized void kreni() {
		radi=true;
		notifyAll();
	}
	
	public void prekini() {
		if(nit!=null) nit.interrupt();
	}
	
	
	@Override
	public synchronized void unisti() {
		this.prekini();
		super.unisti();
		
		
	}

}
