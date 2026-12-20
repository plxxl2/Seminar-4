package dto;



/**
 * Represents a repair task. Contains description and cost of the repair task.
 */
public class RepairTaskDTO{
    private final String description;
    private final int cost;


    public RepairTaskDTO(String description, int cost) {
        this.description = description;
        this.cost = cost;
    }


    /**
     * Returns the description of the repair task.
     * 
     * @return the description of the repair task.
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Returns the cost of the repair task.
     * 
     * @return the cost of the repair task.
     */
    public int getCost() {
        return cost;
    }

    
}

