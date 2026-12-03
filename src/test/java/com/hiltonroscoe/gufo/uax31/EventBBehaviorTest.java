package com.hiltonroscoe.gufo.uax31;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Translates each Camille development and checks the coverage rows against
 * the generated Rodin save. The save is temporary. It is not a source file.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String PREFIX = "uax31:EventB-";

    @Test
    void eachDevelopmentMatchesItsCoverage() throws Exception {
        Path eventb = ROOT.resolve("eventb");
        try (Stream<Path> children = Files.list(eventb)) {
            var directories = children.filter(Files::isDirectory).sorted().toList();
            assertFalse(directories.isEmpty());
            for (Path directory : directories) {
                String registry = Files.readString(
                        eventb.resolve(directory.getFileName() + "-coverage.ttl"), StandardCharsets.UTF_8);
                Path project = CamilleProject.generate(directory);
                var ids = EventBText.check(project, registry, PREFIX);
                assertFalse(ids.isEmpty(), directory.toString());
            }
        }
    }

    @Test
    void refusedRowsNameTheSentence() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/remaining-coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(registry.contains("https://hiltonroscoe.com/ns/gufo/eventb-coverage#"));
        int rows = 0;
        for (String block : registry.split("a ebcov:EventBCoverage")) {
            if (!block.contains("ebcov:status")) {
                continue;
            }
            rows++;
            assertTrue(block.contains("ebcov:rationale \"event:"), block);
        }
        assertTrue(rows > 0);
    }
}
