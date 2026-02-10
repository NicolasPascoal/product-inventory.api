package techPascoal.controller;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.transaction.Transactional;
import jakarta.inject.Inject;
import java.util.List;

import techPascoal.entity.RawMaterialsEntity;
import techPascoal.repository.RawMaterialsRepository;

@Path("/raw-materials")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RawMaterialsController {

    @Inject
    RawMaterialsRepository rawMaterialsRepository;


    @GET
    // route GET http://localhost:8080/raw-materials
    public Response getAllRawMaterials() {
        List<RawMaterialsEntity> materials = rawMaterialsRepository.listAll();
        return Response.ok(materials).build();
    }


    @GET
    @Path("/{id}")
    // route GET http://localhost:8080/raw-materials/{id}
    public Response getRawMaterialById(@PathParam("id") Long id) {
        RawMaterialsEntity material = rawMaterialsRepository.findById(id);
        if (material == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(material).build();
    }

    @POST
    /*
    EXEMPLO DE POST
    route POTS http://localhost:8080/raw-materials
    {
         "name": "Plástico",
         "stock_quantity": 50.00
    }
     */
    @Transactional
    public Response createRawMaterial(RawMaterialsEntity material) {
        rawMaterialsRepository.persist(material);
        return Response.status(Response.Status.CREATED).entity(material).build();
    }

    @PUT
    @Path("/{id}")
    /*
    EXEMPLO DE PUT
    route POTS http://localhost:8080/raw-materials/{id}
    {
         "id": {id},
         "name": "Plástico",
         "stock_quantity": 50.00
    }
     */
    @Transactional
    public Response updateRawMaterial(@PathParam("id") Long id, RawMaterialsEntity updatedMaterial) {
        RawMaterialsEntity material = rawMaterialsRepository.findById(id);
        if (material == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        material.setName(updatedMaterial.getName());
        material.setStock_quantity(updatedMaterial.getStock_quantity());
        return Response.ok(material).build();
    }

    @DELETE
    @Path("/{id}")
    // route DELETE http://localhost:8080/raw-materials/{id}
    @Transactional
    public Response deleteRawMaterial(@PathParam("id") Long id) {
        RawMaterialsEntity material = rawMaterialsRepository.findById(id);
        if (material == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        rawMaterialsRepository.delete(material);
        return Response.noContent().build();
    }
}
