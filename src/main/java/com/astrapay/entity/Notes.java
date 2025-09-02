package com.astrapay.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Notes {
    private Integer id;
    private String title;
    private String content;

    // @NoArgsConstructor
    // public Notes(){}

    /*
     * {
     * Can be defined as @Data
     * // @Setter
     * // public void setId(Integer id){
     * // this.id = id;
     * // }
     * 
     * // @Getter
     * // public Integer getId(){
     * // return this.id;
     * // }
     * }
     */
}
