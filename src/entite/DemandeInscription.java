package entite;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "demandes_inscription")
public class DemandeInscription extends GenericEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "date_de_demande", nullable = false)
    private LocalDate dateDeDemande;

    @Column(name = "date_de_traitement")
    private LocalDate dateDeTraitement;

   /* @Enumerated(EnumType.STRING)
    @Column(name = "etat", nullable = true)
    private EtatDemande etat;*/

    @OneToOne
    @MapsId
    @JoinColumn(name = "id_client")
    private Client client;

    public DemandeInscription() {
        this.dateDeDemande = LocalDate.now();
    }

    public DemandeInscription(Client client) {
        this();
        this.client = client;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDateDeDemande() {
        return dateDeDemande;
    }

    public void setDateDeDemande(LocalDate dateDeDemande) {
        this.dateDeDemande = dateDeDemande;
    }

    public LocalDate getDateDeTraitement() {
        return dateDeTraitement;
    }

    public void setDateDeTraitement(LocalDate dateDeTraitement) {
        this.dateDeTraitement = dateDeTraitement;
    }

    /*public EtatDemande getEtat() {
        return etat;
    }*/

   /* public void setEtat(EtatDemande etat) {
        this.etat = etat;
    }*/

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    // Méthodes utilitaires
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DemandeInscription that = (DemandeInscription) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "DemandeInscription{" +
                "id=" + id +
                ", dateDeDemande=" + dateDeDemande +
               // ", etat=" + etat +
                ", client=" + (client != null ? client.getNom() : "null") +
                '}';
    }
}
