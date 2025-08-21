package com.nttdata;

import io.micrometer.core.annotation.Counted;
import io.micrometer.core.annotation.Timed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;

@Path("/hello")
public class ExampleResource {

    private static final Logger LOG = Logger.getLogger(ExampleResource.class);

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Timed(value = "hello_timed", description = "Time taken to process the /hello endpoint")
    @Counted(value = "hello_calls", description = "Number of times the /hello endpoint is called")
    public String hello() {
        LOG.info("Procesando petición al endpoint /hello");
        return "Hello NTT Data!";
    }
}