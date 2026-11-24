package gsb.vue;

import gsb.modele.Medicament;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

/**
 * Fenetre interne de consultation (lecture seule) d'un medicament.
 * Elle est ouverte depuis la liste des medicaments.
 */
public class JIFMedicamentFiche extends JIFMedicament implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton JBfermer;

	/**
	 * Construit la fiche et l'affiche remplie avec le medicament.
	 * @param unMedicament le medicament a afficher
	 */
	public JIFMedicamentFiche(Medicament unMedicament) {
		super();
		setTitle("Fiche médicament");
		this.remplirText(unMedicament);

		// fiche de consultation : aucun champ n'est modifiable
		JTdepotLegal.setEditable(false);
		JTnomCommercial.setEditable(false);
		JTcomposition.setEditable(false);
		JTeffets.setEditable(false);
		JTcontreIndication.setEditable(false);
		JTcodeFamille.setEditable(false);
		JTlibelleFamille.setEditable(false);

		JBfermer = new JButton("FERMER");
		JBfermer.addActionListener(this);
		pBoutons.add(JBfermer);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() == JBfermer) {
			dispose(); // ferme la fenetre
		}
	}
}
