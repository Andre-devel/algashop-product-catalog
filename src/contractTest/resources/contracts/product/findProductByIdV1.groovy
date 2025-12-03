package contracts.product

import org.springframework.cloud.contract.spec.Contract

Contract.make {
    request {
        method GET()
        headers {
            accept 'application/json'
        }
        url("/api/v1/products/123e4567-e89b-12d3-a456-426614174000")
    }
    response {
        status 200
        headers {
            contentType 'application/json'
        }
        body([
                id: fromRequest().path(3),
                addedAt: anyIso8601WithOffset(),
                name: "Smartphone XYZ",
                brand: "Deep Diver",
                regularPrice: 1999.90,
                salePrice: 1000.90,
                inStock: false,
                enabled: true,
                categoryId: anyUuid(),
                description: "A powerful smartphone with advanced features."
        ])
    }
}