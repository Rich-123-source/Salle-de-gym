package entite;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table (name = "moyens_de_paiement")
public class MoyenDePaiement extends GenericEntity {

    @Id
    @Column (name = "code", nullable = false, length = 20)
    private String code;

    @Column (name = "libelle", nullable = false, length = 50)
    private String libelle;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paiement")
    private List<Paiement> paiements = new ArrayList<>();

    public MoyenDePaiement() {}

    public MoyenDePaiement(String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public List<Paiement> getPaiements() {
        return paiements;
    }
    public void setPaiements(List<Paiement> paiements) {
        this.paiements = paiements;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MoyenDePaiement that = (MoyenDePaiement) o;
        return Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }

    @Override
    public String toString() {
        return libelle;
    }

}
