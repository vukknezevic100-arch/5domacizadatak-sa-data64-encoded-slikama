package models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "uploaded_file")
@NamedQuery(
        name = UploadedFile.GET_FILE_LIST,
        query = "SELECT x.filename FROM UploadedFile x"
)
public class UploadedFile extends PanacheEntity {
    public static final String GET_FILE_LIST = "Citizen.getFileList";
    public String filename;
    public String fileBase64;
}