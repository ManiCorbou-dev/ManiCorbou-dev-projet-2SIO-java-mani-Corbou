
package gsb.vue;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 * Fenetre interne affichant la liste des visiteurs (matricule, nom, prenom).
 * Un double-clic sur une ligne ou la saisie d'un matricule permet
 * d'ouvrir la fiche detaillee du visiteur.
 */
public class JIFVisiteurListeCol extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private ArrayList<Visiteur> lesVisiteurs;

	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pSaisie;
	protected JTable table;
	protected JTextField JTmatricule;
	protected JButton JBafficherFiche;
	protected MenuPrincipal fenetreContainer;

	/**
	 * Construit la fenetre de la liste des visiteurs.
	 * @param uneFenetreContainer la fenetre principale qui ouvrira la fiche
	 */
	public JIFVisiteurListeCol(MenuPrincipal uneFenetreContainer) {

		fenetreContainer = uneFenetreContainer;
		// recuperation des donnees visiteur dans la collection
		lesVisiteurs = VisiteurDao.retournerCollectionDesVisiteurs();

		int nbLignes = lesVisiteurs.size();

		p = new JPanel(); // panneau principal de la fenetre

		int i = 0;
		String[][] data = new String[nbLignes][3];
		for (Visiteur unVisiteur : lesVisiteurs) {
			data[i][0] = unVisiteur.getMatricule();
			data[i][1] = unVisiteur.getNom();
			data[i][2] = unVisiteur.getPrenom();
			i++;
		}
		String[] columnNames = {"Matricule", "Nom", "Prenom"};
		table = new JTable(data, columnNames);
		table.setDefaultEditor(Object.class, null); // tableau non modifiable

		// double-clic sur une ligne : remplit le matricule et ouvre la fiche
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int ligne = table.getSelectedRow();
				if (ligne >= 0) {
					JTmatricule.setText((String) table.getValueAt(ligne, 0));
					if (e.getClickCount() == 2) {
						afficherFiche();
					}
				}
			}
		});

		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);

		pSaisie = new JPanel();
		JTmatricule = new JTextField(20);
		JTmatricule.setMaximumSize(JTmatricule.getPreferredSize());
		JBafficherFiche = new JButton("Fiche visiteur detaillee");
		JBafficherFiche.addActionListener(this);
		pSaisie.add(new JLabel("Matricule"));
		pSaisie.add(JTmatricule);
		pSaisie.add(JBafficherFiche);
		p.add(pSaisie);

		// mise en forme de la fenetre
		setTitle("Liste des visiteurs");
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * Ouvre la fiche du visiteur dont le matricule est saisi.
	 * Affiche un message d'erreur si le matricule est vide ou inconnu.
	 */
	private void afficherFiche() {
		String matricule = JTmatricule.getText().trim();
		if (matricule.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Veuillez saisir un matricule.", "Erreur", JOptionPane.ERROR_MESSAGE);
			JTmatricule.requestFocus();
			return;
		}
		Visiteur unVisiteur = VisiteurDao.rechercher(matricule);
		if (unVisiteur != null) {
			fenetreContainer.ouvrirFenetre(new JIFVisiteurFiche(unVisiteur));
		} else {
			JOptionPane.showMessageDialog(this, "Aucun visiteur avec le matricule " + matricule, "Erreur", JOptionPane.ERROR_MESSAGE);
			JTmatricule.requestFocus();
			JTmatricule.selectAll();
		}
	}

	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	@Override
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == JBafficherFiche) {
			afficherFiche();
		}
	}
}
