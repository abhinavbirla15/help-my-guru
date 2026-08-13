package com.myproject.helpmyguru.dto;

import com.myproject.helpmyguru.constants.subjects;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class userRequestDto {
    
    private subjects Subject;
    private String grade;
    private String topic;
    private String description;
    private String activityType;

}
