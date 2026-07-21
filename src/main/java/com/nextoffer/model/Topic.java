package com.nextoffer.model;

import lombok.Data;

@Data
public class Topic {
   private Long id;
   private String name;
   private boolean completed;
   private Integer confidence;
}
