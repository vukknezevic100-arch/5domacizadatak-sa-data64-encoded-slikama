package resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.annotations.providers.multipart.MultipartForm;
import jakarta.transaction.Transactional;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import models.UploadedFile;
import java.util.List;

import java.util.Base64;

@Path("/upload")
public class UploadFileResource {

    @Inject
    EntityManager em;

    @POST
    @Path("/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Transactional
    public Response upload(
            @QueryParam("id") Long id,
            @MultipartForm UploadForm form
    ) {


        try {

            UploadedFile file = new UploadedFile();
            file.filename = form.filename;

            // 👉 JEDINA BITNA IZMJENA
            file.fileBase64 = Base64.getEncoder()
                    .encodeToString(form.file.readAllBytes());

            file.persist();

            return Response.ok("Saved with Base64").build();

        } catch (Exception e) {
            return Response.serverError()
                    .entity(e.getMessage())
                    .build();
        }


    }
    @GET
    @Path("/getstudents")
    public List<String> getFilenames() {
        return em.createNamedQuery(UploadedFile.GET_FILE_LIST, String.class)
                .getResultList();
    }
}