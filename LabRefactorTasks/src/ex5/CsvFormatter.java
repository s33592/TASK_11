package ex5;

class CsvFormatter {
    private static final String SEPARATOR = ",";
    private static final String QUOTE = "\"";

    String formatLine(String[] fields) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                line.append(SEPARATOR);
            }
            line.append(formatField(fields[i]));
        }
        return line.toString();
    }

    String formatField(String field) {
        return needsQuoting(field) ? quote(field) : field;
    }

    private boolean needsQuoting(String field) {
        return field.contains(SEPARATOR) || field.contains(QUOTE);
    }

    private String quote(String field) {
        return QUOTE + field.replace(QUOTE, QUOTE + QUOTE) + QUOTE;
    }
}
