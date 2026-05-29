package resources;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.transaction.Transactional;
import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.inject.Inject;
import models.Citizen;

@Path("/load")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LoadFilenames {

    @Inject
    private EntityManager em;

    @GET
    @Path("/hi")
    public List<Citizen> getCit(@QueryParam("id") Long id){
        List<Citizen> citizens = em
                .createNamedQuery(Citizen.GET_ALL_CITIZENS, Citizen.class)
                .setParameter("cid", id)
                .getResultList();

        return citizens;

    }

}