package com.example.demo.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Messages")
public class Messages {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String note;
	private LocalDateTime created;
	private LocalDateTime edited;
	private long loggedInId;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNote() {
		return note;
	}
	public void setNote(String note) {
		this.note = note;
	}
	public LocalDateTime getCreated() {
		return created;
	}
	public void setCreated(LocalDateTime created) {
		this.created = created;
	}
	public LocalDateTime getEdited() {
		return edited;
	}
	public void setEdited(LocalDateTime edited) {
		this.edited = edited;
	}
	public long getLoggedInId() {
		return loggedInId;
	}
	public void setLoggedInId(long loggedInId) {
		this.loggedInId = loggedInId;
	}
	public Messages() {
		super();
	}
	public Messages(long id, String note, LocalDateTime created, LocalDateTime edited, long loggedInId) {
		super();
		this.id = id;
		this.note = note;
		this.created = created;
		this.edited = edited;
		this.loggedInId = loggedInId;
	}
	@Override
	public String toString() {
		return "Messages [id=" + id + ", note=" + note + ", created=" + created + ", edited=" + edited + ", loggedInId="
				+ loggedInId + "]";
	}
	
}
