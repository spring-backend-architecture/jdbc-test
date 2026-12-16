package c.c.infrastructure.e2e;

import io.zonky.test.db.AutoConfigureEmbeddedDatabase;

import static io.zonky.test.db.AutoConfigureEmbeddedDatabase.DatabaseProvider.EMBEDDED;

@AutoConfigureEmbeddedDatabase(provider = EMBEDDED)
class ItemEndToEndEmbeddedTest extends ItemEndToEndContract {}
