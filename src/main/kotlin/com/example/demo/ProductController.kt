package com.example.demo

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class ProductController {

    private val products= listOf<Product>(
        Product(name = "Macbook"),
        Product(name = "Testing"),
        Product(name = "iMac"),
        Product(name = "iPhone"),
        Product(name = "Android"),
        Product(name = "Macos"),
        Product(name = "Postman"),
        Product(name = "Kotlin"),
    )

    @GetMapping("/product")
    fun getProduct(): Product {
      return  products.random()
    }

    @GetMapping("/products")
    fun getProducts(): List<Product> {
        return  products
    }

    @GetMapping("/product/{name}")
    fun getProductByName(
        @PathVariable name: String
    ): List<Product> {
        return products.filter { it
            .name.contains(name, ignoreCase = true)
        }
    }
}