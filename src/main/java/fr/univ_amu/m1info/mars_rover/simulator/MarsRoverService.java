package fr.univ_amu.m1info.mars_rover.simulator;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import fr.univ_amu.m1info.mars_rover.input.MarsRoverInput;
import fr.univ_amu.m1info.mars_rover.output.MarsRoverOutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Service d’intégration: YAML in -> simulation -> YAML out. */
public final class MarsRoverService {
    private static final ObjectMapper YAML = new ObjectMapper(new YAMLFactory());

    private MarsRoverService() {}

    public static MarsRoverOutput simulateFromYaml(String yaml) throws IOException {
        MarsRoverInput input = YAML.readValue(yaml, MarsRoverInput.class);
        return Simulator.run(input);
    }

    public static String writeOutputYaml(MarsRoverOutput output) throws IOException {
        return YAML.writeValueAsString(output);
    }

    public static MarsRoverOutput readOutputYaml(String yaml) throws IOException {
        return YAML.readValue(yaml, MarsRoverOutput.class);
    }

    public static void simulateFiles(Path inputYaml, Path outputYaml) throws IOException {
        String in = Files.readString(inputYaml);
        MarsRoverOutput out = simulateFromYaml(in);
        Files.writeString(outputYaml, writeOutputYaml(out));
    }
}