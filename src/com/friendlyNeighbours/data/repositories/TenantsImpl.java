package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.Tenant;

import java.util.ArrayList;
import java.util.List;

public class TenantsImpl implements Tenants{
    private int count;
    private List<Tenant> tenants = new ArrayList<>();

    @Override
    public Tenant save(Tenant tenant) {
        count++;
        tenant.setId(count+"");
        tenants.add(tenant);
    }

    @Override
    public void delete(String tenantId) {

    }

    @Override
    public void delete(Tenant tenant) {

    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public Tenant findById(String tenantId) {
        return null;
    }

    @Override
    public List<Tenant> findAll() {
        return List.of();
    }
}
