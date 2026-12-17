import java.util.*;

class CityGraph {

    private Map<String, List<Edge>> graph = new HashMap<>();

    class Edge {
        String dest;
        int weight;

        Edge(String d, int w) {
            dest = d;
            weight = w;
        }
    }

    public CityGraph() {

        addEdge("Ahmedabad", "Surat", 270);
        addEdge("Ahmedabad", "Rajkot", 215);
        addEdge("Ahmedabad", "Vadodara", 110);
        addEdge("Surat", "Vadodara", 150);
        addEdge("Vadodara", "Anand", 45);
        addEdge("Rajkot", "Jamnagar", 90);
        addEdge("Rajkot", "Bhavnagar", 175);
        addEdge("Bhavnagar", "Anand", 150);
        addEdge("Jamnagar", "Bhuj", 270);
        addEdge("Bhuj", "Ahmedabad", 330);
    }

    private void addEdge(String src, String dest, int weight) {
        graph.putIfAbsent(src, new ArrayList<>());
        graph.putIfAbsent(dest, new ArrayList<>());

        graph.get(src).add(new Edge(dest, weight));
        graph.get(dest).add(new Edge(src, weight));
    }

    public int getShortestDistance(String source, String destination) {

        Map<String, Integer> dist = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

        for (String city : graph.keySet()) {
            dist.put(city, Integer.MAX_VALUE);
        }

        dist.put(source, 0);
        pq.add(source);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            for (Edge edge : graph.get(current)) {
                int newDist = dist.get(current) + edge.weight;

                if (newDist < dist.get(edge.dest)) {
                    dist.put(edge.dest, newDist);
                    pq.add(edge.dest);
                }
            }
        }

        return dist.get(destination);
    }

    public Set<String> getCities() {
        return graph.keySet();
    }
}