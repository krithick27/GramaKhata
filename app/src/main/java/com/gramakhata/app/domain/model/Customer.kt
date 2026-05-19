package com.gramakhata.app.domain.model

import com.gramakhata.app.data.local.entity.CustomerEntity

data class Customer(
    val id: Long,
    val name: String,
    val phone: String,
    val address: String?,
    val photoUri: String?,
    val createdAt: Long,
    val updatedAt: Long
)

fun CustomerEntity.toDomain() = Customer(
    id = id,
    name = name,
    phone = phone,
    address = address,
    photoUri = photoUri,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun Customer.toEntity() = CustomerEntity(
    id = id,
    name = name,
    phone = phone,
    address = address,
    photoUri = photoUri,
    createdAt = createdAt,
    updatedAt = updatedAt
)
