package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;
import org.bson.Document;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). An address of a subnet has at most one holder; a released
 * allocation stays as history and the address can be handed out again.
 */
@Singleton
public class AllocationIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return AllocationMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "subnetId", "address"),
                        new IndexOptions().name("organisationId_1_subnetId_1_address_1_allocated")
                                .unique(true).partialFilterExpression(new Document("status", "ALLOCATED"))),
                new IndexModel(Indexes.compoundIndex(Indexes.ascending("organisationId"), Indexes.descending("createdAt")),
                        new IndexOptions().name("organisationId_1_createdAt_-1")));
    }
}
