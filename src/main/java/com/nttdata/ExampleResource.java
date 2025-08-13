package com.nttdata;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.metrics.annotation.Counted;
import org.eclipse.microprofile.metrics.annotation.Timed;

@Path("/hello")
public class ExampleResource {

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Timed(name = "hello_timed", description = "Time taken to process the /hello endpoint")
    @Counted(name = "hello_calls", description = "Number of times the /hello endpoint is called")
    public String hello() {
        return "Hello from Quarkus REST";
    }
}
