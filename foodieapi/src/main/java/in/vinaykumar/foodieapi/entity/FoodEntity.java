package in.vinaykumar.foodieapi.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "foods")
public class FoodEntity {
    @Id // for  unique
    private String id;
    private String name;
    private String description;
    private double price;
    private String category;
    private String imageUrl;
}
