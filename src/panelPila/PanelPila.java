package panelPila;

import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Line2D;
import java.util.ArrayList;

import javax.swing.JPanel;
import javax.swing.Timer;

public class PanelPila extends JPanel {
	protected Timer timerRepaint;
	protected int numeroElementos=0;
	protected int elementosTotales=0;
	protected double margen = 20;
	protected ArrayList<Character> enPila=new ArrayList<Character>();

	protected void paintComponent(Graphics g) {
		
		//enPila.add('a');
		//enPila.add('b');
		//enPila.add('a');
		//enPila.add('a');
		//enPila.add('a');
	    super.paintComponent(g);
	    Graphics2D g2d = (Graphics2D) g;
	    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    double FondoY = getHeight()/2 + getHeight()/2 - margen;
	    double centroIzquierdaX = getWidth() - getWidth();
	    double centroX=getWidth()/2;
		//ajustar el margen para que no se aplaste la pila si la ventana se achica
	    double margenLateral = Math.min(7*margen, getWidth()*0.25);
	    double puntoXDerecha=getWidth()-margenLateral;
	    double puntoXIzquierda=centroIzquierdaX + margenLateral;
	    g2d.setStroke(new BasicStroke(4));
	    Font font2 =new Font("SansSerif",Font.PLAIN, 50);
	    g2d.setFont(font2);
	    FontMetrics fm2 = g2d.getFontMetrics(font2);
	    
	    g2d.drawString("PILA", (float)centroX - fm2.stringWidth("PII"),fm2.getHeight()-20);
		numeroElementos=enPila.size();

	    int tamanoFont=100;
	    double altura=0;
	    double alturaPila=getHeight()- 3*margen/(1/1.9);
	    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
	    
	    if (elementosTotales<=5) elementosTotales=5;
	    if (elementosTotales>0) {
	    	tamanoFont=Math.min(60, Math.max(14, 300/elementosTotales));
	    	altura=(getHeight()/elementosTotales - 3*margen/(elementosTotales/1.9));
	    }
	    
	
	   
	    Font font =new Font("SansSerif",Font.PLAIN, tamanoFont);
	    g2d.setFont(font);
	    FontMetrics fm = g2d.getFontMetrics(font);
	    //set ancho de acuerdo a la letra
	    int ancho=0;
	    if (!enPila.isEmpty()) ancho = fm.stringWidth(String.valueOf(enPila.get(enPila.size()-1)));
	    int altoTexto = fm.getHeight();
	    
	    //dibuja la estructura de la pila
	    g2d.setStroke(new BasicStroke(4));
	    g2d.draw(new Line2D.Double(puntoXIzquierda, FondoY ,puntoXIzquierda,FondoY-alturaPila));
	    g2d.draw(new Line2D.Double(puntoXDerecha ,FondoY ,puntoXDerecha,FondoY-alturaPila));
	    g2d.draw(new Line2D.Double(puntoXIzquierda,FondoY, puntoXDerecha,FondoY));
	    g2d.draw(new Line2D.Double(puntoXIzquierda,FondoY-alturaPila, puntoXIzquierda-margenLateral/2,FondoY-alturaPila));
	    g2d.draw(new Line2D.Double(puntoXDerecha,FondoY-alturaPila, puntoXDerecha+margenLateral/2,FondoY-alturaPila));
	    
	    //dibuja las letras
	    g2d.setStroke(new BasicStroke(2));
	    for (int i=1; i<=numeroElementos; i++) {	
	    	 //parte Baja
		    g2d.draw(new Line2D.Double(puntoXIzquierda,FondoY-((i-1)*altura), puntoXDerecha,FondoY-((i-1)*altura)));
		    if (i==numeroElementos)
		    //parte Alta
		    g2d.draw(new Line2D.Double(puntoXIzquierda,FondoY-((i)*altura), puntoXDerecha, FondoY-((i)*altura)));

	    }
	    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    for (int i=1; i<=numeroElementos;i++) {   
		    g2d.drawString(String.valueOf(enPila.get(i-1)),(float)(centroX - ancho/2.0),(float)(((FondoY-((i)*altura))+(FondoY-((i-1)*altura)))/2+ altoTexto/4.0));
	    }
	    
	  }
	
	public void setAnimacion() {
		repaint();
	}
	
	public void agregarElemento(Character letra) {
		enPila.add(letra);
		numeroElementos++;
	}
	
	public void eliminarElemento() {
		enPila.remove(enPila.size()-1);
	}
	
	public void reiniciar() {
		enPila.clear();
		numeroElementos=0;
		repaint();
	}
	
	public void setElementosTotales(int elementos) {
		elementosTotales=elementos;
	}

}
