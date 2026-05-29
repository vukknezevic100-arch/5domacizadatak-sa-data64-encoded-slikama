package models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Table(name="citizens")
@Entity
@NamedQuery(name = Citizen.GET_ALL_CITIZENS, query = "Select c from Citizen c")
@NamedQuery(name = Citizen.GET_CITIZEN, query = "Select c from Citizen c WHERE c.id = :cid")
@NamedQuery(name = Citizen.GET_CITIZEN_LIST, query = "Select c.documents from Citizen c WHERE c.id = :cid")
@NamedQuery(name = Citizen.GET_ALL_FILENAMES, query = "Select c.documents from Citizen c WHERE c.id = :cid")
public class Citizen {
    public static final String GET_ALL_FILENAMES = "Citizen.getAllFilenames";
    public static final String GET_CITIZEN_LIST = "Citizen.getCitizenList";
    public static final String GET_CITIZEN = "Citizen.getCitizens";
    public static final String GET_ALL_CITIZENS = "Citizen.getAllCitizens";
    public String tip;

    @OneToMany(mappedBy = "citizen", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Document> documents = new ArrayList<>();



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String firstname;
    public String lastname;



    // ---------------- GETTERS / SETTERS ----------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public void persist() {
    }

    public void addDocument(Document document) {

    }

}