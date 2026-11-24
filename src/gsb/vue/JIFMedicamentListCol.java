package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;


import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class JIFMedicamentListCol extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private ArrayList<Medicament> lemedicament;


	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pSaisie;
	protected JTextField JTdepotLegal;
	protected JButton JBafficherFiche;
	protected MenuPrincipal fenetreContainer;

	public JIFMedicamentListCol(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des données Medecin dans la collection
		lemedicament = MedicamentDao.retournerCollectionDeMedicament();

		int nbLignes = lemedicament .size();

		JTable table;
		
		

		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][4] ;
		for(Medicament unmedicament : lemedicament ){
			data[i][0] = unmedicament.getDepotLegal();
			data[i][1] = unmedicament.getNomCommercial();
			data[i][2] = unmedicament.getComposition();
			data[i][3] = unmedicament.getEffets() ;
			i++;
			}
		String[] columnNames = {"DepotLegal", "NomCommercial","Composition","Effets"};
		table = new JTable(data, columnNames);
		table.setDefaultEditor(Object.class, null); // cases non modifiables
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTdepotLegal = new JTextField(20);
		JTdepotLegal.setMaximumSize(JTdepotLegal.getPreferredSize());
		JBafficherFiche = new JButton("Afficher Fiche medicament");
		JBafficherFiche.addActionListener(this);
		pSaisie.add(JTdepotLegal);
		pSaisie.add(JBafficherFiche);
		p.add(pSaisie);
		
		// mise en forme de la fenetre
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	@Override
	public void actionPerformed(ActionEvent arg0) {
		Object source = arg0.getSource();
   		if (source == JBafficherFiche){
   			String code = JTdepotLegal.getText().trim();
   			Medicament unmedicament = MedicamentDao.rechercher(code);
   			if (unmedicament !=null){
   	   			fenetreContainer.ouvrirFenetre(new JIFMedicamentFiche(unmedicament));
   			} else {
   				JOptionPane.showMessageDialog(this,
   					"Aucun médicament avec le dépôt légal : " + code,
   					"Erreur", JOptionPane.ERROR_MESSAGE);
   				JTdepotLegal.requestFocus();
   				JTdepotLegal.selectAll();
   			}
   		}
	}
}
