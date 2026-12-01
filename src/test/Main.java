package test;
import javax.swing.UIManager;

import Controlador.*;
import modelo.*;
import panelautomata.*;
import vista.*;
public class Main {

	public static void main(String[] args) {
		try {
		    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception e) {
		    e.printStackTrace();
		}
		// TODO Auto-generated method stub
		VistaPrincipal vista = new VistaPrincipal();
		Algoritmo algoritmo = new Algoritmo();
		PanelAutomata panel = new PanelAutomata();
		ControlVista controlador = new ControlVista(vista.getPanelAutomata(),vista.getPanelPila(),vista,algoritmo);
		
		vista.setVisible(true);
	}

}
