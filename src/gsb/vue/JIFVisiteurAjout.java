
package gsb.vue;

import gsb.modele.Localite;
import gsb.modele.Visiteur;
import gsb.modele.dao.LocaliteDao;
import gsb.modele.dao.VisiteurDao;
import gsb.utils.ValidationUtils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 * Fenetre interne permettant d'ajouter un visiteur.
 * Chaque champ est controle avant l'ajout : en cas d'erreur un message
 * s'affiche et le curseur est replace dans le champ concerne.
 */
public class JIFVisiteurAjout extends JIFVisiteur implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton JBajouter;

	/**
	 * Construit la fenetre d'ajout d'un visiteur.
	 */
	public JIFVisiteurAjout() {
		super();
		JTville.setEditable(false); // la ville est retrouvee a partir du code postal

		JBajouter = new JButton("Ajouter");
		JBajouter.addActionListener(this);
		pBoutons.add(JBajouter);

		setTitle("Ajout d'un visiteur");
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() == JBajouter) {
			ajouter();
		}
	}

	/**
	 * Controle la saisie puis ajoute le visiteur dans la base.
	 */
	private void ajouter() {
		if (!saisieValide()) {
			return; // un message d'erreur a deja ete affiche
		}

		Localite uneLocalite = LocaliteDao.rechercher(JTcp.getText().trim());
		Visiteur unVisiteur = new Visiteur(
				JTmatricule.getText().trim(),
				JTnom.getText().trim(),
				JTprenom.getText().trim(),
				JTlogin.getText().trim(),
				new String(JTmdp.getPassword()),
				JTadresse.getText().trim(),
				uneLocalite,
				JTtelephone.getText().trim(),
				convertirDate(JTdateEntree.getText().trim()),
				Integer.parseInt(JTprime.getText().trim()),
				JTcodeUnite.getText().trim(),
				JTnomUnite.getText().trim());

		if (VisiteurDao.creer(unVisiteur) == 1) {
			JOptionPane.showMessageDialog(this, "Le visiteur " + unVisiteur.getMatricule() + " a bien ete ajoute.");
			viderText();
			JTmatricule.requestFocus();
		} else {
			JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout dans la base de donnees.", "Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Verifie tous les champs, dans l'ordre de l'ecran.
	 * @return true si la saisie est correcte, false sinon
	 */
	private boolean saisieValide() {
		String matricule = JTmatricule.getText().trim();
		if (matricule.isEmpty()) {
			return erreur("Le matricule est obligatoire.", JTmatricule);
		}
		if (VisiteurDao.rechercher(matricule) != null) {
			return erreur("Le matricule " + matricule + " existe deja.", JTmatricule);
		}
		if (JTnom.getText().trim().isEmpty()) {
			return erreur("Le nom est obligatoire.", JTnom);
		}
		if (JTprenom.getText().trim().isEmpty()) {
			return erreur("Le prenom est obligatoire.", JTprenom);
		}
		if (JTlogin.getText().trim().isEmpty()) {
			return erreur("Le login est obligatoire.", JTlogin);
		}
		if (JTmdp.getPassword().length < 8) {
			return erreur("Le mot de passe doit contenir au moins 8 caracteres.", JTmdp);
		}
		if (JTadresse.getText().trim().isEmpty()) {
			return erreur("L'adresse est obligatoire.", JTadresse);
		}
		String codePostal = JTcp.getText().trim();
		if (!ValidationUtils.isCodePostalValide(codePostal)) {
			return erreur("Le code postal doit contenir 5 chiffres.", JTcp);
		}
		Localite uneLocalite = LocaliteDao.rechercher(codePostal);
		if (uneLocalite == null) {
			return erreur("Le code postal " + codePostal + " n'existe pas.", JTcp);
		}
		JTville.setText(uneLocalite.getVille()); // affiche la ville trouvee
		if (!ValidationUtils.isTelephoneValide(JTtelephone.getText().trim())) {
			return erreur("Telephone invalide (ex : 0555126545).", JTtelephone);
		}
		if (!ValidationUtils.isDateValide(JTdateEntree.getText().trim())) {
			return erreur("Date invalide, format attendu : jj/mm/aaaa.", JTdateEntree);
		}
		try {
			Integer.parseInt(JTprime.getText().trim());
		} catch (NumberFormatException e) {
			return erreur("La prime doit etre un nombre entier.", JTprime);
		}
		if (JTcodeUnite.getText().trim().isEmpty()) {
			return erreur("Le code unite est obligatoire.", JTcodeUnite);
		}
		return true;
	}

	/**
	 * Affiche un message d'erreur et replace le curseur dans le champ.
	 * @param message le message a afficher
	 * @param champ le champ en erreur
	 * @return toujours false (pratique pour ecrire "return erreur(...)")
	 */
	private boolean erreur(String message, JTextField champ) {
		JOptionPane.showMessageDialog(this, message, "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
		champ.requestFocus();
		champ.selectAll();
		return false;
	}

	/**
	 * Convertit une date jj/mm/aaaa (deja verifiee) en java.sql.Date.
	 */
	private Date convertirDate(String uneDate) {
		try {
			return new Date(new SimpleDateFormat("dd/MM/yyyy").parse(uneDate).getTime());
		} catch (Exception e) {
			return null;
		}
	}
}
