package se.digg.api;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import se.digg.models.ListUserDTO;
import se.digg.models.Pagination;
import se.digg.models.UserDTO;
import se.digg.service.UserService;

@Path("/v1/digg/user")
@Slf4j
//Simple as possible, could add validations and custom exception mappers, which in return would handle better http responses. Etc 404 when user not found
public class UserController {

    @Inject
    UserService userService;

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
    public Long createUser(UserDTO createUserDTO) {
        Long id = userService.createUser(createUserDTO);
        return id;
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUser(@PathParam("id") Long id) {
        UserDTO userDTO = userService.getUser(id);
        if(userDTO == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(userDTO).build();
    }

    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    public Pagination<ListUserDTO> listUsers(@QueryParam("page") int page, @QueryParam("size") int size) {
        if (page < 1 || size < 1) {
            //Lazy handling of invalid page or size, could be improved with a custom exception mapper
            throw new IllegalArgumentException("Page and size must be greater than 0");
        }
        return userService.listUsers(page, size);
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public Long deleteUser(@PathParam("id") Long id) {
        return userService.deleteUser(id);
    }

    @PATCH
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_JSON)
    public Long updateUser(@PathParam("id") Long id, UserDTO updateUserDTO) {
        return userService.updateUser(id, updateUserDTO);
    }

    @POST
    @Path("/generate-users/{count}")
    @Produces(MediaType.TEXT_PLAIN)
    public Long generateUsers(@PathParam("count") Long count) {
        return userService.generateUsers(count);
    }
}
