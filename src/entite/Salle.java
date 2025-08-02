package entite;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "salles")
public class Salle extends GenericEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "libelle", nullable = false, length = 100)
    private String libelle;
    @Column(name = "description")
    private String description;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Seance> seances = new ArrayList<>();

    @OneToMany(mappedBy = "salle", fetch = FetchType.LAZY, cascade = CascadeType.MERGE)
    private List<Equipement> equipements = new ArrayList<>();


    @OneToMany(mappedBy = "salle", cascade = CascadeType.ALL)
    private List<Horaire> horaires = new ArrayList<>();

    public Salle() {}
    public Salle( String libelle, String description) {
        this.libelle = libelle;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {

        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {

        return description;
    }

    public void setDescription(String description) {

        this.description = description;
    }

    public List<Seance> getSeances() {
        return seances;
    }

    public void setSeances(List<Seance> seances) {
        this.seances = seances;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<Equipement> getEquipements() {

        return equipements;
    }

    public void setEquipements(List<Equipement> equipements) {

        this.equipements = equipements;
    }

    public List<Horaire> getHoraires() {

        return horaires;
    }

    public void setHoraires(List<Horaire> horaires) {

        this.horaires = horaires;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Salle salle = (Salle) o;
        return Objects.equals(id, salle.id);
    }

    @Override
    public int hashCode() {

        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Salle{" +
                "libelle='" + libelle + '\'' +
                ", id=" + id +
                ", description='" + description + '\'' +
                '}';
    }
}
