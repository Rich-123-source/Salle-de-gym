package entite;

import javax.persistence.*;
import java.util.List;
import java.util.Objects;


@Entity
@Table(name = "types_abonnement")

public class  TypeAbonnement extends GenericEntity {

    @Id
    @Column(name = "code", nullable = false, length = 20)
    private String Code;
    @Column(name = "montant", nullable = false)
    private int montant;
    @Column(name = "libelle" , nullable = false, length = 100)
    private String Libelle;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_abonnement")
    private List<Abonnement> abonnements;


    public TypeAbonnement() {
    }

    public TypeAbonnement(String code, String libelle, int montant) {
        this.Code = code;
        this.Libelle = libelle;
        this.montant = montant;
    }
    public int getMontant() {
        return montant;
    }

    public void setMontant(int montant) {
        this.montant = montant;
    }

    public String getCode() {
        return Code;
    }

    public void setCode(String code) {
        Code = code;
    }

    public String getLibelle() {
        return Libelle;
    }

    public void setLibelle(String libelle) {
        Libelle = libelle;
    }

    public List<Abonnement> getAbonnements() {
        return abonnements;
    }

    public void setAbonnements(List<Abonnement> abonnements) {
        this.abonnements = abonnements;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TypeAbonnement that = (TypeAbonnement) o;
        return Objects.equals(Code, that.Code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(Code);
    }

    @Override
    public String toString() {
        return "TypeAbonnement{" +
                "Code='" + Code + '\'' +
                ", montant=" + montant +
                ", Libelle='" + Libelle + '\'' +
                '}';
    }
}
