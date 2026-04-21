package com.showtime.movie_service.dto;

import java.util.List;

import lombok.Data;

@Data
public class MovieResponseDto {
	
	private Integer movieId;
	private String title;
	private String duration;
	private String languages;
	private String genres;
	private String formats;
	private List<GroupDto> group;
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
	public List<GroupDto> getGroup() {
		return group;
	}
	public void setGroup(List<GroupDto> group) {
		this.group = group;
	}

	
}
