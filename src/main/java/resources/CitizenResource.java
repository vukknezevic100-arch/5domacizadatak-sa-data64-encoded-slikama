package resources;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import models.Citizen;
import models.Document;

import java.util.List;

@Path("/citizen")
@Produces(MediaType.APPLICATION_JSON)
public class CitizenResource {

    @Inject
    EntityManager em;
    //korisnici se moraju unositi pojedinacno
    @POST
    @Path("/saveCitizen")
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response saveCitizen(Citizen inputCitizen) {

        Citizen citizen = new Citizen();
        citizen.setFirstname(inputCitizen.getFirstname());
        citizen.setLastname(inputCitizen.getLastname());
        em.persist(citizen);
        Document dokument = new Document();
        dokument.setCitizen(citizen);
        em.persist(dokument);
        em.flush();

        return Response.status(Response.Status.CREATED).entity(dokument).build();
    }

    @GET
    @Path("/getAll")
    public Response getAllCitizens() {
        List<Citizen> citizens = em.createQuery("SELECT c FROM Citizen c", Citizen.class)
                .getResultList();
        return Response.ok(citizens).build();
    }
}