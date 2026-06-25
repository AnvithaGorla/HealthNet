package healthnet;

import java.util.*;

class HospitalGraph {
    private final Map<String, List<Edge>> graph = new HashMap<>();

    private static class Edge {
        String to;
        int cost;
        Edge(String to, int cost) { this.to = to; this.cost = cost; }
    }

    public void addRoute(String from, String to, int cost) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());
        graph.get(from).add(new Edge(to, cost));
        graph.get(to).add(new Edge(from, cost));
    }

    public void dijkstra(String start, String end) {
        if (!graph.containsKey(start) || !graph.containsKey(end)) {
            System.out.println("Invalid location. Available: " + graph.keySet());
            return;
        }

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

        for (String node : graph.keySet()) dist.put(node, Integer.MAX_VALUE);
        dist.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();
            for (Edge edge : graph.get(current)) {
                int newDist = dist.get(current) + edge.cost;
                if (newDist < dist.get(edge.to)) {
                    dist.put(edge.to, newDist);
                    parent.put(edge.to, current);
                    pq.add(edge.to);
                }
            }
        }

        if (dist.get(end) == Integer.MAX_VALUE) {
            System.out.println("No route found.");
            return;
        }

        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = parent.get(at)) path.add(at);
        Collections.reverse(path);
        System.out.println("Shortest Route: " + String.join(" -> ", path));
        System.out.println("Total Travel Cost: " + dist.get(end));
    }

    public Set<String> getLocations() {
        return graph.keySet();
    }
}
