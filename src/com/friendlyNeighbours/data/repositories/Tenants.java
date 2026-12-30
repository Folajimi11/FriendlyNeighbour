package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.Tenant;

import java.util.List;

public interface Tenants {
    Tenant save(Tenant tenant);

    void delete(String tenantId);

    void delete(Tenant tenant);

    long count();

    Tenant findById(String tenantId);

    List<Tenant> findAll();
}
