package practica1;
import java.io.*;
import java.util.*;

public class CSV {

    public Table readTable(String fileName) throws IOException {
        Table table = new Table();

        BufferedReader br = new BufferedReader(new FileReader(fileName));

        String line = br.readLine();
        table.setHeaders(Arrays.asList(line.split(",")));

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            List<Double> values = new ArrayList<>();

            for (String p : parts) {
                values.add(Double.parseDouble(p));
            }

            table.addRow(new Row(values));
        }

        br.close();
        return table;
    }
    public TableWithLabels readTableWithLabels(String fileName) throws IOException {
        TableWithLabels table = new TableWithLabels();

        BufferedReader br = new BufferedReader(new FileReader(fileName));

        String line = br.readLine();
        String[] headers = line.split(",");

        List<String> realHeaders = new ArrayList<>();

        for (int i = 0; i < headers.length - 1; i++) {
            realHeaders.add(headers[i]);
        }

        table.setHeaders(realHeaders);

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");

            List<Double> values = new ArrayList<>();

            for (int i = 0; i < parts.length - 1; i++) {
                values.add(Double.parseDouble(parts[i]));
            }

            String label = parts[parts.length - 1];
            table.getLabelAsInteger(label);
            table.addRow(new RowWithLabel(values, label));
        }

        br.close();
        return table;
    }
}