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

import techPascoal.entity.ProductsEntity;
import techPascoal.repository.ProductsRepository;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductsController {

    @Inject
    ProductsRepository productsRepository;

    @GET
    //route: GET | http://localhost:8080/products
    public Response getAllProducts() {
        List<ProductsEntity> products = productsRepository.listAll();
        return Response.ok(products).build();
    }

    @GET
    @Path("/{id}")
    //route: GET | http://localhost:8080/products/{id}
    public Response getProductById(@PathParam("id") Long id) {
        ProductsEntity product = productsRepository.findById(id);
        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(product).build();
    }

    @POST
    //
    /* Exemplo de post
        route: POST | http://localhost:8080/products
       {
        "name": "Produto A",
        "price": 100.00
       }
     */
    @Transactional
    public Response createProduct(ProductsEntity product) {
        productsRepository.persist(product);
        return Response.status(Response.Status.CREATED).entity(product).build();
    }


    @PUT
    @Path("/{id}")
    //route: PUT | http://localhost:8080/products/{id}
    /* Exemplo de put
       {
        "id": {id},
        "name": "Produto A",
        "price": 100.00
       }
     */
    @Transactional
    public Response updateProduct(@PathParam("id") Long id, ProductsEntity updatedProduct) {
        ProductsEntity product = productsRepository.findById(id);
        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        product.setName(updatedProduct.getName());
        product.setPrice(updatedProduct.getPrice());
        return Response.ok(product).build();
    }
    @DELETE
    @Path("/{id}")
    //route: DELETE | http://localhost:8080/products/{id}
    @Transactional
    public Response deleteProduct(@PathParam("id") Long id) {
        ProductsEntity product = productsRepository.findById(id);
        if (product == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        productsRepository.delete(product);
        return Response.noContent().build();
    }
}
