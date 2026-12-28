package com.prosperitysmp.npc.db;

import ch.vorburger.exec.ManagedProcessException;
import ch.vorburger.mariadb4j.DB;
import ch.vorburger.mariadb4j.DBConfiguration;

/** Embedded MariaDB with a longer start limit. MariaDB4j gives up after 30 seconds and has no setting for it. */
public final class TestMariaDb extends DB {
    private static final int START_LIMIT_MS = 120_000;

    private TestMariaDb(DBConfiguration config) {
        super(config);
        dbStartMaxWaitInMS = START_LIMIT_MS;
    }

    /** Same steps as DB.newEmbeddedDB for a new data folder. */
    public static DB create(DBConfiguration config) throws ManagedProcessException {
        TestMariaDb db = new TestMariaDb(config);
        db.prepareDirectories();
        db.unpackEmbeddedDb();
        db.install();
        return db;
    }
}
