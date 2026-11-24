package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Visiteur;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Classe d'acces aux donnees de la table VISITEUR.
 */
public class VisiteurDao {

	/**
	 * Recherche un visiteur a partir de son matricule.
	 * Ordre des colonnes attendu dans VISITEUR :
	 * MATRICULE, NOM, PRENOM, LOGIN, MDP, ADRESSE, CODEPOSTAL,
	 * TELEPHONE, DATEENTREE, PRIME, CODEUNIT, NOMUNIT
	 * @param matricule le matricule du visiteur
	 * @return le visiteur trouve, ou null s'il n'existe pas
	 */
	public static Visiteur rechercher(String matricule) {
		Visiteur unVisiteur = null;
		Localite uneLocalite = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITEUR where MATRICULE ='" + matricule + "'");
		try {
			if (reqSelection.next()) {
				String codePostal = reqSelection.getString(7);
				unVisiteur = new Visiteur(
						reqSelection.getString(1),  // matricule
						reqSelection.getString(2),  // nom
						reqSelection.getString(3),  // prenom
						reqSelection.getString(4),  // login
						reqSelection.getString(5),  // mdp
						reqSelection.getString(6),  // adresse
						null,                       // localite (chargee apres)
						reqSelection.getString(8),  // telephone
						reqSelection.getDate(9),    // date entree
						reqSelection.getInt(10),    // prime
						reqSelection.getString(11), // code unite
						reqSelection.getString(12)  // nom unite
				);
				ConnexionMySql.fermerConnexionBd();
				// la localite est recherchee apres fermeture du ResultSet courant
				uneLocalite = LocaliteDao.rechercher(codePostal);
				unVisiteur.setUnelocalite(uneLocalite);
			}
		} catch (Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from VISITEUR where MATRICULE ='" + matricule + "'");
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unVisiteur;
	}

	/**
	 * Retourne la liste de tous les visiteurs.
	 * @return une collection de visiteurs
	 */
	public static ArrayList<Visiteur> retournerCollectionDesVisiteurs() {
		ArrayList<Visiteur> collectionDesVisiteurs = new ArrayList<Visiteur>();
		for (String matricule : retournerMatricules()) {
			Visiteur unVisiteur = VisiteurDao.rechercher(matricule);
			if (unVisiteur != null) {
				collectionDesVisiteurs.add(unVisiteur);
			}
		}
		return collectionDesVisiteurs;
	}

	/**
	 * Retourne un dictionnaire des visiteurs indexe par matricule.
	 * @return un dictionnaire matricule -> visiteur
	 */
	public static HashMap<String, Visiteur> retournerDictionnaireDesVisiteurs() {
		HashMap<String, Visiteur> diccoDesVisiteurs = new HashMap<String, Visiteur>();
		for (String matricule : retournerMatricules()) {
			Visiteur unVisiteur = VisiteurDao.rechercher(matricule);
			if (unVisiteur != null) {
				diccoDesVisiteurs.put(matricule, unVisiteur);
			}
		}
		return diccoDesVisiteurs;
	}

	/**
	 * Ajoute un visiteur dans la table VISITEUR
	 * (meme ordre de colonnes que dans rechercher).
	 * @param unVisiteur le visiteur a ajouter
	 * @return 1 si l'ajout a reussi, 0 sinon
	 */
	public static int creer(Visiteur unVisiteur) {
		String requete = "insert into VISITEUR values('"
				+ texte(unVisiteur.getMatricule()) + "','"
				+ texte(unVisiteur.getNom()) + "','"
				+ texte(unVisiteur.getPrenom()) + "','"
				+ texte(unVisiteur.getLogin()) + "','"
				+ texte(unVisiteur.getMdp()) + "','"
				+ texte(unVisiteur.getAdresse()) + "','"
				+ texte(unVisiteur.getUnelocalite().getCodePostal()) + "','"
				+ texte(unVisiteur.getTelephone()) + "','"
				+ unVisiteur.getDateEntree() + "',"   // java.sql.Date s'affiche en aaaa-mm-jj
				+ unVisiteur.getPrime() + ",'"
				+ texte(unVisiteur.getCodeUnite()) + "','"
				+ texte(unVisiteur.getNomUnite()) + "')";
		int resultat = ConnexionMySql.execReqMaj(requete);
		ConnexionMySql.fermerConnexionBd();
		return resultat;
	}

	/**
	 * Double les apostrophes pour ne pas casser la requete SQL
	 * (ex : "rue de l'eglise").
	 */
	private static String texte(String uneChaine) {
		return uneChaine.replace("'", "''");
	}

	/**
	 * Lit tous les matricules d'abord, pour ne pas reutiliser
	 * la connexion pendant le parcours du ResultSet.
	 */
	private static ArrayList<String> retournerMatricules() {
		ArrayList<String> matricules = new ArrayList<String>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MATRICULE from VISITEUR order by MATRICULE");
		try {
			while (reqSelection.next()) {
				matricules.add(reqSelection.getString(1));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerMatricules()");
		}
		ConnexionMySql.fermerConnexionBd();
		return matricules;
	}
}
