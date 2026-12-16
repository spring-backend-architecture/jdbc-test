package c.c.infrastructure.slice;

import io.zonky.test.db.AutoConfigureEmbeddedDatabase;

import static io.zonky.test.db.AutoConfigureEmbeddedDatabase.DatabaseProvider.EMBEDDED;

@AutoConfigureEmbeddedDatabase(provider = EMBEDDED)
class ItemRepositoryEmbeddedTest extends ItemRepositoryContract {}
