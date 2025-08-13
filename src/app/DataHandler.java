package app;

import java.util.Map;

public class DataHandler {

    private final Map<Integer, String> map = new DataRepository().getData();

    public String getAll() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nALL NAMES:\n");
        int count = 1;
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            sb.append(String.format("%d) %d, %s%n", count++, e.getKey(), e.getValue()));
        }
        return sb.toString();
    }

    public String getById(int id) {
        if (map.containsKey(id)) {
            return "\nNAME: id " + id + ", " + map.get(id);
        } else {
            return "No data!";
        }
    }
}