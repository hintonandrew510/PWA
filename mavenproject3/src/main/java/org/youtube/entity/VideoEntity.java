/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.entity;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author andrewhinton
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
//@Data // Generates getters, setters, toString, equals, hashCode, and a required-args constructor
public class VideoEntity {

    private String id;
    private String title;
    private String description;
    private String thumbnail;
    private com.google.api.client.util.DateTime publishedAt;
    private String formattedDate;

}
