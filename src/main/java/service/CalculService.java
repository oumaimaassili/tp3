package service;

import metier.Calculatrice;
import model.Resultat;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/api")
public class CalculService {
    private Calculatrice calc = new Calculatrice();

    @GET
    @Path("/somme")
    @Produces(MediaType.APPLICATION_XML)
    public Resultat somme(@QueryParam("a") double a, @QueryParam("b") double b) {
        return calc.calculerSomme(a, b);
    }
}
