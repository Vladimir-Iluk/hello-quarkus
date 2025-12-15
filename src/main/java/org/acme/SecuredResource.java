package org.acme;

import io.quarkus.security.Authenticated;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.security.Principal;

@Path("/secure")
@Authenticated
public class SecuredResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String secure(Principal principal) {
        return "Hello, " + principal.getName() + "! (secured)";
    }
}
