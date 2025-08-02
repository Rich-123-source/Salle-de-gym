package entite;

import javax.persistence.*;
import java.util.Objects;

@Entity
@Table (name = "tickets")
public class Ticket extends GenericEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre_de_seances")
    private Integer nombreDeSeances;

    @Column(name = "montant")
    private Integer montant;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_client")
    private Client client;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNombreDeSeances() {
        return nombreDeSeances;
    }

    public void setNombreDeSeances(int nombreDeSeances) {
        this.nombreDeSeances = nombreDeSeances;
    }

    public int getMontant() {
        return montant;
    }

    public void setMontant(int montant) {

        this.montant = montant;
    }
    public Client getClient() {
        return client;
    }
    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return Objects.equals(id, ticket.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", nombreDeSeances=" + nombreDeSeances +
                ", montant=" + montant +
                '}';
    }
}
