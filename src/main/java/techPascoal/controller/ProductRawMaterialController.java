package techPascoal.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import jakarta.transaction.Transactional;
import jakarta.inject.Inject;
import java.util.List;
import techPascoal.entity.ProductRawMaterialEntity;
import techPascoal.repository.ProductRawMaterialRepository;

@Path("/product-raw-material")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductRawMaterialController {

    @Inject
    ProductRawMaterialRepository repository;

    @GET
    //route: GET | http://localhost:8080/product-raw-material
    public Response getAll() {
        List<ProductRawMaterialEntity> list = repository.listAll();
        return Response.ok(list).build();
    }

    @GET
    @Path("/{id}")
    //route: GET | http://localhost:8080/product-raw-material/{id}
    public Response getById(@PathParam("id") Long id) {
        ProductRawMaterialEntity prm = repository.findById(id);
        if (prm == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(prm).build();
    }

    @POST
    /*
        exemplo de POST
        //route: POST | http://localhost:8080/product-raw-material
     {
        "product": { "id": 4 },
        "rawMaterial": { "id": 2 },
        "quantityRequired": 3.00
       }
     */
    @Transactional
    public Response create(ProductRawMaterialEntity prm) {
        repository.persist(prm);
        return Response.status(Response.Status.CREATED).entity(prm).build();
    }

    @PUT
    @Path("/{id}")
    /*
        exemplo de PUT
        //route: PUT | http://localhost:8080/product-raw-material
     {
        "id": {id},
        "product": { "id": 4 },
        "rawMaterial": { "id": 2 },
        "quantityRequired": 3.00
       }
     */
    @Transactional
    public Response update(@PathParam("id") Long id, ProductRawMaterialEntity updated) {
        ProductRawMaterialEntity prm = repository.findById(id);
        if (prm == null) return Response.status(Response.Status.NOT_FOUND).build();
        prm.setProduct(updated.getProduct());
        prm.setRawMaterial(updated.getRawMaterial());
        prm.setQuantityRequired(updated.getQuantityRequired());
        return Response.ok(prm).build();
    }

    @DELETE
    @Path("/{id}")
    //route: DELETE | http://localhost:8080/product-raw-material/{id}
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = repository.deleteById(id);
        return deleted ? Response.noContent().build() : Response.status(Response.Status.NOT_FOUND).build();
    }
}
