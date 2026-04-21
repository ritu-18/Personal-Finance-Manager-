package com.showtime.screen_service.entity;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Screen {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long screen_id;
	
	private Integer tid;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime screen_created_time;
	
	@Enumerated(EnumType.STRING)
	private FormatSupported format_supported;
	
	@OneToMany(mappedBy = "screen", cascade = CascadeType.ALL)
	private List<Category> category;

	public Long getScreen_id() {
		return screen_id;
	}

	public void setScreen_id(Long screen_id) {
		this.screen_id = screen_id;
	}

	public Integer getTid() {
		return tid;
	}

	public void setTid(Integer tid) {
		this.tid = tid;
	}

	public LocalDateTime getScreen_created_time() {
		return screen_created_time;
	}

	public void setScreen_created_time(LocalDateTime screen_created_time) {
		this.screen_created_time = screen_created_time;
	}

	public FormatSupported getFormat_supported() {
		return format_supported;
	}

	public void setFormat_supported(FormatSupported format_supported) {
		this.format_supported = format_supported;
	}

	public List<Category> getCategory() {
		return category;
	}

	public void setCategory(List<Category> category) {
		this.category = category;
	}

	
	
}