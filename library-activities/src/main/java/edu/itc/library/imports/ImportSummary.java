package edu.itc.library.imports;

import java.util.List;

public record ImportSummary(int imported, int skipped, List<String> errors) {}
