package se.digg.filters;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Provider
@Slf4j
//Logs incoming requests and outgoing responses including their bodies
public class LoggingFilter implements ContainerRequestFilter, ContainerResponseFilter {

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        if (requestContext.hasEntity()) {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            requestContext.getEntityStream().transferTo(buffer);

            String requestBody = buffer.toString(StandardCharsets.UTF_8);
            log.info("HTTP Request - Method: {}, URI: {}, Headers: {}, HTTP Request Body: {}",
                    requestContext.getMethod(),
                    requestContext.getUriInfo().getRequestUri(),
                    requestContext.getHeaders(),
                    requestBody);

            requestContext.setEntityStream(new ByteArrayInputStream(buffer.toByteArray()));
        } else {
            log.info("HTTP Request - Method: {}, URI: {}, Headers: {}",
                    requestContext.getMethod(),
                    requestContext.getUriInfo().getRequestUri(),
                    requestContext.getHeaders());
        }
    }

    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException {

        if (responseContext.hasEntity()) {
            Object entity = responseContext.getEntity();
            log.info("HTTP Response - Status: {}, Headers: {}, HTTP Response Body: {}",
                    responseContext.getStatus(),
                    responseContext.getHeaders(),
                    entity);
        } else {
            log.info("HTTP Response - Status: {}, Headers: {}",
                    responseContext.getStatus(),
                    responseContext.getHeaders());
        }
    }
}
