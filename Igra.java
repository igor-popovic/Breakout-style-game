package v3;

import java.awt.*;
import java.awt.event.*;

public class Igra extends Frame{

	private Scena scena=new Scena();
	private Igrac igrac;
	//private int red = 3, kol = 5; //ovo ne koristim ali ideja je bila da sluzi za redove i kolone cigli 
	
	
	
	public Igra() {
		
		setBounds(700,200,414,530);
		setTitle("Loptica");
		setResizable(false);
		
		popuni();
		
		addWindowListener(new WindowAdapter() {
			 public void windowClosing(WindowEvent we) {
			 scena.prekini(); dispose();
			 }});
		
		setVisible(true);
		
	}
	
	private synchronized void popuni() {
	
		scena.setSize(400, 500);
			
		igrac = new Igrac(scena, 80, 10);
		//igrac.ispali();
		
		int step = scena.getWidth()/5;
		
		
		for(int i=0; i<3; i++) {
			for(int j=0; j<5; j++) {
				new Cigla(scena, step/2 + (step)*j, 10+22*i , 20, step-2, 20);
			}
		}
		
		
		
		scena.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				igrac.ispali();
				scena.repaint();
			}
		});
		
		scena.addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode()==KeyEvent.VK_RIGHT) {
					igrac.pomeri(30, 0);
				} else if(e.getKeyCode()==KeyEvent.VK_LEFT) {
					igrac.pomeri(-30, 0);
				} /*else if(e.getKeyCode()==KeyEvent.VK_SPACE) {
					pokreni();
				}*/
				scena.repaint();
			}
		});
		
		add(scena, BorderLayout.CENTER);
		pokreni();
	}
	
	
	public void pokreni() {
		scena.pokreni();
	}

	public static void main(String[] args) {
		new Igra();
	}
	
	
}
