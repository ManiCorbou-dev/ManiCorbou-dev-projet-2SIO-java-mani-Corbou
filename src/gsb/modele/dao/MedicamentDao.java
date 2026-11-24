package gsb.modele.dao;

import gsb.modele.Medicament;
import java.util.TreeMap;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;


public class MedicamentDao{

public static Medicament rechercher(String DepotLegal){
		Medicament unMedicament=null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT where MED_DEPOTLEGAL ='"+DepotLegal+"'");
		try {
			if (reqSelection.next()) {
				unMedicament = new Medicament(reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3), reqSelection.getString(4), reqSelection.getString(5), reqSelection.getFloat(6), reqSelection.getString(7), reqSelection.getString(8));	
			};
			}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from MEDICAMENT where MED_DEPOTLEGAL ='"+DepotLegal+"'");
			e.printStackTrace();
			}
		ConnexionMySql.fermerConnexionBd();
		return unMedicament;}
		
		
		public static ArrayList<Medicament> retournerCollectionDeMedicament(){
			ArrayList<Medicament> collectionDesMedicaments = new ArrayList<Medicament>();
			ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT order by MED_DEPOTLEGAL");
			try{
			while (reqSelection.next()) {
				String DepotLegal = reqSelection.getString(1);
			    collectionDesMedicaments.add(MedicamentDao.rechercher(DepotLegal));
				}
			}
			catch (SQLException e) {
				e.printStackTrace();
				System.out.println("erreur retournerCollectionDesMedicaments()");
			}
			return collectionDesMedicaments;
		}
		
		public static HashMap<String,Medicament> retournerDictionnaireDesMedicaments(){
			HashMap<String,Medicament> diccoDesMedicaments = new HashMap<String, Medicament>();
			ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT order by MED_DEPOTLEGAL");
			try{
			while (reqSelection.next()) {
				String DepotLegal = reqSelection.getString(1);
			    diccoDesMedicaments.put(DepotLegal, MedicamentDao.rechercher(DepotLegal));
				}
			}
			catch (SQLException e) {
				e.printStackTrace();
				System.out.println("erreur retournerDiccoDesMedicaments()");
			}
			return diccoDesMedicaments;
		}
		/**
		 * Retourne toutes les familles de medicaments, triees par code.
		 * @return un dictionnaire trie : code famille -> libelle famille
		 */
		public static TreeMap<String, String> retournerFamilles() {
		    TreeMap<String, String> lesFamilles = new TreeMap<String, String>();
		    for (Medicament unMedicament : retournerCollectionDeMedicament()) {
		        if (unMedicament.getCodeFamille() != null) { // une TreeMap refuse les cles null
		            lesFamilles.put(unMedicament.getCodeFamille(), unMedicament.getLibellefamille());
		        }
		    }
		    return lesFamilles;
		}

		/**
		 * Retourne les medicaments appartenant a une famille.
		 * @param codeFamille le code de la famille choisie
		 * @return la liste des medicaments de cette famille (vide si aucun)
		 */
		public static ArrayList<Medicament> retournerMedicamentsParFamille(String codeFamille) {
		    ArrayList<Medicament> resultat = new ArrayList<Medicament>();
		    for (Medicament unMedicament : retournerCollectionDeMedicament()) {
		        if (codeFamille.equals(unMedicament.getCodeFamille())) {
		            resultat.add(unMedicament);
		        }
		    }
		    return resultat;
		}
		/**
		 * Ajoute un medicament dans la table MEDICAMENT
		 * (meme ordre de colonnes que dans rechercher).
		 * @param unMedicament le medicament a ajouter
		 * @return 1 si l'ajout a reussi, 0 sinon
		 */
		public static int creer(Medicament unMedicament) {
		    String requete = "insert into MEDICAMENT values('"
		            + texte(unMedicament.getDepotLegal()) + "','"
		            + texte(unMedicament.getNomCommercial()) + "','"
		            + texte(unMedicament.getComposition()) + "','"
		            + texte(unMedicament.getEffets()) + "','"
		            + texte(unMedicament.getContreIndication()) + "',"
		            + unMedicament.getPrixEchantillon() + ",'"
		            + texte(unMedicament.getCodeFamille()) + "','"
		            + texte(unMedicament.getLibellefamille()) + "')";
		    int resultat = ConnexionMySql.execReqMaj(requete);
		    ConnexionMySql.fermerConnexionBd();
		    return resultat;
		}

		/** Double les apostrophes pour ne pas casser la requete SQL. */
		private static String texte(String uneChaine) {
		    return uneChaine.replace("'", "''");
		}



	}
