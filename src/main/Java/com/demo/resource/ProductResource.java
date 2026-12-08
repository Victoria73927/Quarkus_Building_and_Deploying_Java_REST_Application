package com.demo.resource;

import com.demo.entity.Product;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @GET
    public List<Product> getAll() {
        return Product.listAll();
    }

    @GET
    @Path("/{id}")
    public Product getById(@PathParam("id") Long id) {

        Product product = Product.findById(id);

        if(product == null){
            throw new NotFoundException();
        }

        return product;
    }

    @POST
    @Transactional
    public Product create(Product product){

        product.persist();

        return product;
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Product update(
            @PathParam("id") Long id,
            Product incoming){

        Product product = Product.findById(id);

        if(product == null){
            throw new NotFoundException();
        }

        product.name = incoming.name;
        product.price = incoming.price;

        return product;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(
            @PathParam("id") Long id){

        Product.deleteById(id);
    }
}
