package in.vinaykumar.foodieapi.io;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.aggregation.MergeOperation;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class FoodRequest {

    private String name;
    private String description;
    private double price;
    private String category;

    public MergeOperation.UniqueMergeId getId() {
        return null;
    }
}

