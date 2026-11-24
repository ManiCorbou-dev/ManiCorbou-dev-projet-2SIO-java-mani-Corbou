
package gsb.vue;

import gsb.modele.Visiteur;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JTextField;

/**
 * Fenetre interne affichant la fiche detaillee d'un visiteur (consultation seule).
 */
public class JIFVisiteurFiche extends JIFVisiteur implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton JBfermer;

	/**
	 * Construit la fiche d'un visiteur.
	 * @param unVisiteur le visiteur a afficher
	 */
	public JIFVisiteurFiche(Visiteur unVisiteur) {
		super();

		// la fiche n'affiche pas le login et le mot de passe (voir maquette)
		pTexte.remove(JLlogin);
		pTexte.remove(JTlogin);
		pTexte.remove(JLmdp);
		pTexte.remove(JTmdp);
		pTexte.setLayout(new GridLayout(11, 2));

		// consultation seule : les champs ne sont pas modifiables
		JTextField[] lesChamps = {JTmatricule, JTnom, JTprenom, JTadresse, JTcp, JTville,
				JTtelephone, JTdateEntree, JTprime, JTcodeUnite, JTnomUnite};
		for (JTextField unChamp : lesChamps) {
			unChamp.setEditable(false);
		}

		JBfermer = new JButton("Fermer");
		JBfermer.addActionListener(this);
		pBoutons.add(JBfermer);

		setTitle("Fiche visiteur");
		this.remplirText(unVisiteur);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() == JBfermer) {
			dispose(); // ferme la fenetre
		}
	}
}
