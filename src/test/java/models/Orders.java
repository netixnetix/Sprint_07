package models;

import lombok.Data;

import java.util.List;


@Data
public class Orders {
    // Поля одного заказа (создание, тело запроса)
    private String firstName;
    private String lastName;
    private String address;
    private String metroStation;
    private String phone;
    private Integer rentTime;
    private String deliveryDate;
    private Long track;
    private List<String> color;
    private String comment;
    private List<Orders> orders;
    private PageInfo pageInfo;
    private List<Station> availableStations;

    public Orders(String firstName, String lastName, String address, String metroStation, String phone, Integer rentTime, String deliveryDate, List<String> color, String comment) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.rentTime = rentTime;
        this.deliveryDate = deliveryDate;
        this.color = color;
        this.comment = comment;
    }

    public Orders(Long track) {
        this.track = track;
    }
}
