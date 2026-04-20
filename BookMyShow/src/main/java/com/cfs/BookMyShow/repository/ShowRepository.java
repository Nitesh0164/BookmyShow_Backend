package com.cfs.BookMyShow.repository;

import com.cfs.BookMyShow.model.Screen;
import com.cfs.BookMyShow.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long> {

    List<Show> findByMovieId(Long MovieId);

    List<Show> findByScreenId(Long ScreenId);

    List<Show> findByStartTimeBetween(LocalDateTime start,LocalDateTime end);

    List<Show>  findByMovie_IdAndScreen_Theater_city(Long movieId,String city);
}
