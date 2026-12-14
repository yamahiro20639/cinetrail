package com.example.cinetrail.repository;
import com.example.cinetrail.entity.ViewingHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ViewingHistoryRepository extends JpaRepository<ViewingHistory, Integer> {

}