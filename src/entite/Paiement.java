package entite;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table (name = "paiements")

public class Paiement extends GenericEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "date_de_paiement")
    private LocalDate dateDePaiement;

    @Column(name = "montant")
    private Integer montant;

    @ManyToOne (cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "code")
    private MoyenDePaiement moyen;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_abonnement")
    private Abonnement abonnement;



    public Paiement() {
    }
    public Paiement(int id, LocalDate dateDePaiement, int montant, MoyenDePaiement moyen) {
        this.id = id;
        this.dateDePaiement = dateDePaiement;
        this.montant = montant;
        this.moyen = moyen;
    }
    public Paiement(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDateDePaiement() {
        return dateDePaiement;
    }

    public void setDateDePaiement(LocalDate dateDePaiement) {
        this.dateDePaiement = dateDePaiement;
    }

    public int getMontant() {
        return montant;
    }

    public void setAbonnement(Abonnement abonnement) {
        this.abonnement = abonnement;
    }

    public Abonnement getAbonnement() {
        return this.abonnement;
    }
    public void setMontant(int montant) {
        this.montant = montant;
    }

    public MoyenDePaiement getMoyen() {
        return moyen;
    }

    public void setMoyen(MoyenDePaiement moyen) {
        this.moyen = moyen;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Paiement paiement = (Paiement) o;
        return Objects.equals(id, paiement.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Paiement{" +
                "id=" + id +
                ", dateDePaiement=" + dateDePaiement +
                ", montant=" + montant +
                '}';
    }
}
