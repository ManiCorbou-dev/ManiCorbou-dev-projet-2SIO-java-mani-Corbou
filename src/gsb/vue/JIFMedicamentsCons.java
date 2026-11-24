
package gsb.vue;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class JIFMedicamentsCons extends JIFMedicament  implements ActionListener {
	
	/**
	 * Commentaire pour <code>serialVersionUID</code>
	 */
	private static final long serialVersionUID = 1L;
	private JButton premier;
    private JButton suivant;	
    private JButton precedent; 
    private JButton dernier; 
    private ArrayList<Medicament> leMedicament;
	private int indiceEnCours;
        
    public JIFMedicamentsCons() {
        super();
        premier = new JButton("Premier");
        pBoutons.add(premier);
        suivant = new JButton("Suivant");
        pBoutons.add(suivant);
        precedent = new JButton("Precedent");
        pBoutons.add(precedent);
        dernier = new JButton("Dernier");
        pBoutons.add(dernier);
        // declaration des sources d'evenements
        premier.addActionListener(this);
        suivant.addActionListener(this);
        precedent.addActionListener(this);
        dernier.addActionListener(this);
        setDefaultCloseOperation(HIDE_ON_CLOSE);
        setTitle("Consultation données Medicaments");
        
        // recuperation des donnees Medicament dans la collection
        leMedicament = MedicamentDao.retournerCollectionDeMedicament();
        indiceEnCours = 0;
        
        if (leMedicament.size()!=0){ // si collection non vide, affichage des donnees du premier Medecin
        	Medicament lemedicament = leMedicament.get(0);
	    	remplirText(lemedicament);
	    	}
        
        // ajout d'un ecouteur d'evenement pour la fermeture de la fenetre
        addInternalFrameListener(new InternalFrameAdapter(){
            public void  internalFrameClosing(InternalFrameEvent e) {
                          //le code que tu veux executer a la fermeture de la JInternalFrame
            }
        });
    }
	
    public void actionPerformed(ActionEvent evt) { 
		if (leMedicament.isEmpty()) {
			return; // aucun medicament en base : rien a afficher (evite un plantage)
		}
		Object source = evt.getSource();
   		if (source == premier){
				indiceEnCours = 0;
				Medicament lemedicament = leMedicament.get(indiceEnCours);
		    	remplirText(lemedicament);				}
		 else if (source == dernier){
				indiceEnCours = leMedicament.size() - 1;
				Medicament lemedicament = leMedicament.get(indiceEnCours);
		    	remplirText(lemedicament);
				}
		 else if (source == precedent){
				if (indiceEnCours > 0) indiceEnCours = indiceEnCours - 1;
				Medicament lemedicament = leMedicament.get(indiceEnCours);
		    	remplirText(lemedicament);				}
		 else if (source == suivant){
				if (indiceEnCours < (leMedicament.size() - 1)) indiceEnCours = indiceEnCours + 1;
				Medicament lemedicament = leMedicament.get(indiceEnCours);
		    	remplirText(lemedicament);		    	}
 } // fin actionPerformed

}
