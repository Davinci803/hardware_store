package org.example.hardwarestore.repository;

import org.example.hardwarestore.support.PostgresContainerSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class FlywayMigrationIntegrationTest extends PostgresContainerSupport {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void shouldApplyMigrationAndCreateAllProductTables() {
        Integer productsExists = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = 'public' AND table_name = 'products'
                """, Integer.class);
        Integer desktopsExists = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = 'public' AND table_name = 'desktop_computers'
                """, Integer.class);
        Integer laptopsExists = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = 'public' AND table_name = 'laptops'
                """, Integer.class);
        Integer monitorsExists = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = 'public' AND table_name = 'monitors'
                """, Integer.class);
        Integer hardDrivesExists = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = 'public' AND table_name = 'hard_drives'
                """, Integer.class);
        Integer migrationVersion = jdbcTemplate.queryForObject("""
                SELECT MAX(version)::int
                FROM flyway_schema_history
                WHERE success = true
                """, Integer.class);

        assertEquals(1, productsExists);
        assertEquals(1, desktopsExists);
        assertEquals(1, laptopsExists);
        assertEquals(1, monitorsExists);
        assertEquals(1, hardDrivesExists);
        assertTrue(migrationVersion != null && migrationVersion >= 1);
    }
}
