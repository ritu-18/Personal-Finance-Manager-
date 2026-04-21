package com.showtime.movie_service.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "movies")
@Data
public class Movie {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer movieId;
		
		private String title;
		private String duration;
		private String languages;
		private String genres;
		private String formats;
		
		@OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
		private List<Group> group;

		public Integer getMovieId() {
			return movieId;
		}

		public void setMovieId(Integer movieId) {
			this.movieId = movieId;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getDuration() {
			return duration;
		}

		public void setDuration(String duration) {
			this.duration = duration;
		}

		public String getLanguages() {
			return languages;
		}

		public void setLanguages(String languages) {
			this.languages = languages;
		}

		public String getGenres() {
			return genres;
		}

		public void setGenres(String genres) {
			this.genres = genres;
		}

		public String getFormats() {
			return formats;
		}

		public void setFormats(String formats) {
			this.formats = formats;
		}

		public List<Group> getGroup() {
			return group;
		}

		public void setGroup(List<Group> group) {
			this.group = group;
		}
		
		
		
}
