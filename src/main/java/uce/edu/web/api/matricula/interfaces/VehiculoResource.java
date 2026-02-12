package uce.edu.web.api.matricula.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import uce.edu.web.api.matricula.application.VehiculoService;
import uce.edu.web.api.matricula.application.representation.LinkDto;
import uce.edu.web.api.matricula.application.representation.VehiculoRepresentation;

@Path("/vehiculos")
public class VehiculoResource {

    @Inject
    private VehiculoService vehiculoService;

    @Inject
    private UriInfo uriInfo;

    @GET
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    //@RolesAllowed("admin")
    public Response obtenerVehiculos() {
        List<VehiculoRepresentation> vehiculos = vehiculoService.buscarTodos();
        vehiculos.forEach(vehiculo -> construirLinks(vehiculo));
        return Response.ok(vehiculos).build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    //@RolesAllowed("admin")
    public Response obtenerVehiculoPorId(@PathParam("id") Integer id) {
        VehiculoRepresentation vehiculo = vehiculoService.buscarPorId(id);
        if (vehiculo == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(construirLinks(vehiculo)).build();
    }

    @POST
    @Path("/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    //@RolesAllowed("admin")
    public Response guardarVehiculo(VehiculoRepresentation vehiculo) {
        VehiculoRepresentation resultado = this.vehiculoService.guardar(vehiculo);
        return Response.status(Response.Status.CREATED).entity(resultado).build();
    }

    @DELETE
    @Path("/eliminar/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    //@RolesAllowed("admin")
    public Response eliminarVehiculo(@PathParam("id") Integer id) {
        boolean eliminado = this.vehiculoService.eliminar(id);
        if (eliminado) {
            return Response.ok(new MessageResponse("Vehículo eliminado exitosamente")).build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity(new MessageResponse("Vehículo no encontrado"))
                .build();
    }

    private VehiculoRepresentation construirLinks(VehiculoRepresentation vehiculo) {
        String self = uriInfo.getBaseUriBuilder()
                .path(VehiculoResource.class)
                .path(String.valueOf(vehiculo.getId()))
                .build().toString();

        vehiculo.setLinks(List.of(new LinkDto("self", self)));
        return vehiculo;
    }

    public static class MessageResponse {
        public String message;

        public MessageResponse() {
        }

        public MessageResponse(String message) {
            this.message = message;
        }
    }
}
