/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.service;

import java.util.List;
import org.youtube.entity.Participant;

/**
 *
 * @author andrewhinton
 */
public interface ParticipantService {
    public List<Participant> getAll() ;
   

    public Participant save(Participant participant);
    
}
