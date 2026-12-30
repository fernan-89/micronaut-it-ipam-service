package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). The unique one is what refuses a repeated name when two
 * requests arrive together, and the other serves the check of overlapping ranges.
 */
@Singleton
public class SubnetIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return SubnetMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "name"), new IndexOptions().name("organisationId_1_name_1").unique(true)),
                new IndexModel(Indexes.ascending("organisationId", "status", "network"),
                        new IndexOptions().name("organisationId_1_status_1_network_1")));
    }
}
