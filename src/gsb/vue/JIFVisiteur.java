package gsb.vue;

import gsb.modele.Visiteur;

import java.awt.Container;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Fenetre interne d'affichage d'un visiteur
 */
public class JIFVisiteur extends JInternalFrame {
	/**
	 * Commentaire pour <code>serialVersionUID</code>
	 */
	private static final long serialVersionUID = 1L;
	protected JPanel p;
	protected JPanel pTexte;
	protected JPanel pBoutons;

	protected JLabel JLmatricule;
	protected JLabel JLnom;
	protected JLabel JLprenom;
	protected JLabel JLlogin;
	protected JLabel JLmdp;
	protected JLabel JLadresse;
	protected JLabel JLcp;
	protected JLabel JLville;
	protected JLabel JLtelephone;
	protected JLabel JLdateEntree;
	protected JLabel JLprime;
	protected JLabel JLcodeUnite;
	protected JLabel JLnomUnite;

	protected JTextField JTmatricule;
	protected JTextField JTnom;
	protected JTextField JTprenom;
	protected JTextField JTlogin;
	protected JPasswordField JTmdp;
	protected JTextField JTadresse;
	protected JTextField JTcp;
	protected JTextField JTville;
	protected JTextField JTtelephone;
	protected JTextField JTdateEntree;
	protected JTextField JTprime;
	protected JTextField JTcodeUnite;
	protected JTextField JTnomUnite;

	public JIFVisiteur() {
		p = new JPanel(); // panneau principal de la fenetre
		pBoutons = new JPanel(); // panneau supportant les boutons
		pTexte = new JPanel(new GridLayout(13, 2));

		JLmatricule = new JLabel("Matricule");
		JLnom = new JLabel("Nom");
		JLprenom = new JLabel("Prénom");
		JLlogin = new JLabel("Login");
		JLmdp = new JLabel("Mot de passe");
		JLadresse = new JLabel("Adresse");
		JLcp = new JLabel("Code postal");
		JLville = new JLabel("Ville");
		JLtelephone = new JLabel("Téléphone");
		JLdateEntree = new JLabel("Date d'entrée");
		JLprime = new JLabel("Prime");
		JLcodeUnite = new JLabel("Code unité");
		JLnomUnite = new JLabel("Nom unité");

		JTmatricule = new JTextField(20);
		JTmatricule.setMaximumSize(JTmatricule.getPreferredSize());
		JTnom = new JTextField();
		JTprenom = new JTextField();
		JTlogin = new JTextField();
		JTmdp = new JPasswordField(); // mot de passe masque par des *
		JTadresse = new JTextField();
		JTcp = new JTextField();
		JTville = new JTextField();
		JTtelephone = new JTextField();
		JTdateEntree = new JTextField();
		JTprime = new JTextField();
		JTcodeUnite = new JTextField();
		JTnomUnite = new JTextField();

		pTexte.add(JLmatricule);
		pTexte.add(JTmatricule);
		pTexte.add(JLnom);
		pTexte.add(JTnom);
		pTexte.add(JLprenom);
		pTexte.add(JTprenom);
		pTexte.add(JLlogin);
		pTexte.add(JTlogin);
		pTexte.add(JLmdp);
		pTexte.add(JTmdp);
		pTexte.add(JLadresse);
		pTexte.add(JTadresse);
		pTexte.add(JLcp);
		pTexte.add(JTcp);
		pTexte.add(JLville);
		pTexte.add(JTville);
		pTexte.add(JLtelephone);
		pTexte.add(JTtelephone);
		pTexte.add(JLdateEntree);
		pTexte.add(JTdateEntree);
		pTexte.add(JLprime);
		pTexte.add(JTprime);
		pTexte.add(JLcodeUnite);
		pTexte.add(JTcodeUnite);
		pTexte.add(JLnomUnite);
		pTexte.add(JTnomUnite);

		// mise en forme de la fenetre
		p.add(pTexte);
		p.add(pBoutons);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * Remplit les zones de texte avec les donnees d'un visiteur.
	 * @param unVisiteur le visiteur a afficher
	 */
	public void remplirText(Visiteur unVisiteur) {
		JTmatricule.setText(unVisiteur.getMatricule());
		JTnom.setText(unVisiteur.getNom());
		JTprenom.setText(unVisiteur.getPrenom());
		JTlogin.setText(unVisiteur.getLogin());
		JTmdp.setText(unVisiteur.getMdp());
		JTadresse.setText(unVisiteur.getAdresse());
		if (unVisiteur.getUnelocalite() != null) { // evite un plantage si la localite est inconnue
			JTcp.setText(unVisiteur.getUnelocalite().getCodePostal());
			JTville.setText(unVisiteur.getUnelocalite().getVille());
		}
		JTtelephone.setText(unVisiteur.getTelephone());
		if (unVisiteur.getDateEntree() != null) { // affichage au format jj/mm/aaaa
			JTdateEntree.setText(new SimpleDateFormat("dd/MM/yyyy").format(unVisiteur.getDateEntree()));
		}
		JTprime.setText(String.valueOf(unVisiteur.getPrime()));
		JTcodeUnite.setText(unVisiteur.getCodeUnite());
		JTnomUnite.setText(unVisiteur.getNomUnite());
	}

	/**
	 * Vide toutes les zones de texte.
	 */
	public void viderText() {
		JTmatricule.setText("");
		JTnom.setText("");
		JTprenom.setText("");
		JTlogin.setText("");
		JTmdp.setText("");
		JTadresse.setText("");
		JTcp.setText("");
		JTville.setText("");
		JTtelephone.setText("");
		JTdateEntree.setText("");
		JTprime.setText("");
		JTcodeUnite.setText("");
		JTnomUnite.setText("");
	}
}