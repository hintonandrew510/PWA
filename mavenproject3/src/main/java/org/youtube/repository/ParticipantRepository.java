/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.youtube.entity.Participant;
/**
 *
 * @author andrewhinton
 */
public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    
}
