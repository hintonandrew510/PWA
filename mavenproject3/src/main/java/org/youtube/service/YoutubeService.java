/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import java.util.List;
import org.youtube.entity.VideoEntity;

/**
 *
 * @author andrewhinton
 */
public interface YoutubeService {
    public List<VideoEntity> getAll() throws Exception;
    public String getChannelTitle() throws Exception;
    
}
