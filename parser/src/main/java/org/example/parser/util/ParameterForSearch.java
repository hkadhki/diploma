package org.example.parser.util;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonSerialize
public record ParameterForSearch(
        @JsonProperty("mark") String mark,
        @JsonProperty("typeOfSearch") TypeOfSearch typeOfSearch,
        @JsonProperty("countParent") Integer countParent,
        @JsonProperty("markParent") String markParent,
        @JsonProperty("trueValue")String trueValue){
}
