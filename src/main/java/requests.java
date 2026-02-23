import org.springframework.web.client.RestClient;

public class requests {

    private final RestClient defaultClient = RestClient.builder()
            .baseUrl("http://cs-hydra.centre.edu:9000")
            .build();

    public String getPassword(String username) {
        return defaultClient.get()
                .uri("/request/{username}", username)
                .retrieve()
                .body(String.class);
    }
    
    public String authenticate(String password, String username) {
    	return defaultClient.get().uri("/auth/{username}/{password}", username, password).retrieve().body(String.class);
    }

    public static void main(String[] args) {
        requests client = new requests();
        String username = "diego-sic";
        
        String response = client.getPassword(username);
        
        String auth_status = client.authenticate(response, username);
        
        System.out.println("Status: " + auth_status);
        

    }
}