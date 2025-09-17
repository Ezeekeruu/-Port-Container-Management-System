package port;

public class container {
	private String id;
	private String description;
	private String weight;

	public container(String id, String description, String weight) {
		this.id = id;
		this.description = description;
		this.weight = weight;
}
	@Override
    public String toString() {
        return id + " | " + description + " | " + weight;
    }
}
