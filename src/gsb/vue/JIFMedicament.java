package gsb.vue;

import gsb.modele.Medicament;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Fenetre interne de base pour afficher un medicament.
 * Les fenetres Fiche et Ajout d'un medicament heriteront de cette classe.
 */
public class JIFMedicament extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	protected JPanel p;
	protected JPanel pTexte;
	protected JPanel pBoutons;

	protected JLabel JLdepotLegal;
	protected JLabel JLnomCommercial;
	protected JLabel JLcomposition;
	protected JLabel JLeffets;
	protected JLabel JLcontreIndication;
	protected JLabel JLcodeFamille;
	protected JLabel JLlibelleFamille;

	protected JTextField JTdepotLegal;
	protected JTextField JTnomCommercial;
	protected JTextField JTcomposition;
	protected JTextField JTeffets;
	protected JTextField JTcontreIndication;
	protected JTextField JTcodeFamille;
	protected JTextField JTlibelleFamille;

	public JIFMedicament() {
		p = new JPanel(); // panneau principal de la fenetre
		pBoutons = new JPanel(); // panneau supportant les boutons
		pTexte = new JPanel(new GridLayout(7, 2));

		JLdepotLegal = new JLabel("Dépôt légal");
		JLnomCommercial = new JLabel("Nom commercial");
		JLcomposition = new JLabel("Composition");
		JLeffets = new JLabel("Effets");
		JLcontreIndication = new JLabel("Contre indications");
		JLcodeFamille = new JLabel("Code famille");
		JLlibelleFamille = new JLabel("Libellé famille");

		JTdepotLegal = new JTextField(20);
		JTdepotLegal.setMaximumSize(JTdepotLegal.getPreferredSize());
		JTnomCommercial = new JTextField();
		JTcomposition = new JTextField();
		JTeffets = new JTextField();
		JTcontreIndication = new JTextField();
		JTcodeFamille = new JTextField();
		JTlibelleFamille = new JTextField();

		pTexte.add(JLdepotLegal);
		pTexte.add(JTdepotLegal);
		pTexte.add(JLnomCommercial);
		pTexte.add(JTnomCommercial);
		pTexte.add(JLcomposition);
		pTexte.add(JTcomposition);
		pTexte.add(JLeffets);
		pTexte.add(JTeffets);
		pTexte.add(JLcontreIndication);
		pTexte.add(JTcontreIndication);
		pTexte.add(JLcodeFamille);
		pTexte.add(JTcodeFamille);
		pTexte.add(JLlibelleFamille);
		pTexte.add(JTlibelleFamille);

		// mise en forme de la fenetre
		p.add(pTexte);
		p.add(pBoutons);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * Remplit les zones de texte avec les donnees d'un medicament.
	 * @param lemedicament le medicament a afficher
	 */
	public void remplirText(Medicament lemedicament) {
		JTdepotLegal.setText(lemedicament.getDepotLegal());
		JTnomCommercial.setText(lemedicament.getNomCommercial());
		JTcomposition.setText(lemedicament.getComposition());
		JTeffets.setText(lemedicament.getEffets());
		JTcontreIndication.setText(lemedicament.getContreIndication());
		JTcodeFamille.setText(lemedicament.getCodeFamille());
		JTlibelleFamille.setText(lemedicament.getLibellefamille());
	}

	/**
	 * Vide toutes les zones de texte.
	 */
	public void viderText() {
		JTdepotLegal.setText("");
		JTnomCommercial.setText("");
		JTcomposition.setText("");
		JTeffets.setText("");
		JTcontreIndication.setText("");
		JTcodeFamille.setText("");
		JTlibelleFamille.setText("");
	}
}
