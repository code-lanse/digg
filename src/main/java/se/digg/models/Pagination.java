package se.digg.models;

import lombok.Data;

import java.util.List;

@Data
//Created my own Pagination class to handle pagination in responses, could not find any from jaxrs and this felt simple enough to implement
public class Pagination<T> {
    private int page;
    private int size;
    private long totalElements;
    private List<T> content;
}
