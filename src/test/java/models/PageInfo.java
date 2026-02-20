package models;
import lombok.Data;

@Data
public class PageInfo {
    private Integer page;
    private Integer total;
    private Integer limit;
}