package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;
import gsb.service.MedicamentService;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.ListSelectionListener;
import javax.swing.JOptionPane;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class JIFMedicamentListDic extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	//private ArrayList<Medecin> lesMedecins;
	private HashMap<String,Medicament> diccoMedicament;


	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pSaisie;
	protected JTextField JTdepotLegal;
	protected JButton JBafficherFiche;
	protected MenuPrincipal fenetreContainer;
	protected JTable table;

	public JIFMedicamentListDic(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des donnees Medecin dans la collection
		//lesMedecins = MedecinDao.retournerCollectionDesMedecins();

		//int nbLignes = lesMedecins.size();
		diccoMedicament = MedicamentDao.retournerDictionnaireDesMedicaments();
		int nbLignes= diccoMedicament.size();
		
		p = new JPanel(); // panneau principal de la fenetre

		int i=0;
		String[][] data = new String[nbLignes][4] ;
		//for(Medecin unMedecin : lesMedecins){
		
		for (Map.Entry<String,Medicament> uneEntree : diccoMedicament .entrySet()){
			data[i][0] = uneEntree.getValue().getDepotLegal();
			data[i][1] = uneEntree.getValue().getNomCommercial();
			data[i][2] = uneEntree.getValue().getComposition();
			data[i][3] = uneEntree.getValue().getEffets() ;
			i++;
			}
		String[] columnNames = {"DepotLegal", "NomCommercial","Composition","Effets"};
		table = new JTable(data, columnNames);
		table.setDefaultEditor(Object.class, null); // cases non modifiables

		table.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        if (e.getClickCount() == 2) {                    
		            int ligne = table.rowAtPoint(e.getPoint());  
		            if (ligne != -1) {                           
		                String code = (String) table.getValueAt(ligne, 0); 
		                JTdepotLegal.setText(code);              
		            }
		        }
		    }
		});
		
		
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);
		
		pSaisie = new JPanel();
		JTdepotLegal = new JTextField(20);
		JTdepotLegal.setMaximumSize(JTdepotLegal.getPreferredSize());
		JBafficherFiche = new JButton("Afficher Fiche medicament");
		JBafficherFiche.addActionListener(this); // source d'evenement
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
		if (source == JBafficherFiche) {
		    String code = JTdepotLegal.getText().trim();          // 1. lire le texte (trim enlève les espaces autour)
		    if (diccoMedicament.containsKey(code)) {               // 2. le code existe ?
		        Medicament lemedicament = diccoMedicament.get(code); // 3. récupérer l'objet
		        fenetreContainer.ouvrirFenetre(new JIFMedicamentFiche(lemedicament));
		    } else {                                               // le code n'existe pas
		        JOptionPane.showMessageDialog(this,
		            "Aucun médicament avec le dépôt légal : " + code,
		            "Erreur", JOptionPane.ERROR_MESSAGE);
		        JTdepotLegal.requestFocus();   // replace le curseur dans la zone de saisie
		        JTdepotLegal.selectAll();      // sélectionne le texte pour le retaper facilement
		    }
		}
	}
}