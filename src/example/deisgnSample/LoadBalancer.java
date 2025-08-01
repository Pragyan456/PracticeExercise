package example.deisgnSample;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LoadBalancer {
    /*
        Implement load balancer logic.
        Requirements:
        Add new servers.
        Send requests.
        View the assigned server for each request.
        Algorithm - any simple algorithm.
     */

    public void addServer(Server server) {
        // Add server to the list of servers.
        // Implement logic to assign requests to servers.

        // Example: Round-robin
        currentServerIndex = (currentServerIndex + 1) % servers.size();

        // Example: Random
        Random random = new Random();
        currentServerIndex = random.nextInt(servers.size());

        // Example: Least connections
        int minConnections = Integer.MAX_VALUE;


        for (int i = 0; i < servers.size(); i++) {
            if (servers.get(i).getConnections() < minConnections) {
                minConnections = servers.get(i).getConnections();
                currentServerIndex = i;
            }
        }
        // Implement logic to update server connections.
        // Example: Increment connections by 1
        servers.get(currentServerIndex).incrementConnections();
    }

    public Server getNextServer() {
        return servers.get(currentServerIndex);
    }

    private List<Server> servers = new ArrayList<>();
    private int currentServerIndex = 0;

    public static void main(String[] args) {
        LoadBalancer loadBalancer = new LoadBalancer();
        loadBalancer.addServer(new Server("server1"));
        loadBalancer.addServer(new Server("server2"));
        loadBalancer.addServer(new Server("server3"));

        for (int i = 0; i < 10; i++) {
            Server server = loadBalancer.getNextServer();
            System.out.println("Request " + i + " assigned to server: " + server.getName());
        }
    }

    public static class Server {
        private String name;
        private int connections;

        public Server(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public int getConnections() {
            return connections;
        }

        public void incrementConnections() {
            connections++;
        }
    }




}
