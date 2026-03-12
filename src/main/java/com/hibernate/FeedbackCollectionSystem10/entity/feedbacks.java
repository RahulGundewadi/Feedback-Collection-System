package com.hibernate.FeedbackCollectionSystem10.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class feedbacks {

//	10. Feedback Collection System
//	Table Name: feedbacks
//	Fields:
//	id (int, PK)
//	userName (String)
//	email (String)
//	rating (int, 1-5)
//	comments (String)
//	Functionality:
//	Submit feedback
//	View all feedback
//	Update comments
//	Delete by email
//	🔧 Purpose: Mix of string and numeric types; validation practice
	
	@Id
	private int id;
	
	private String userName;
	
	private String email;
	
	private int rating;
	
	private String comments;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	@Override
	public String toString() {
		return "feedbacks [id=" + id + ", userName=" + userName + ", email=" + email + ", rating=" + rating
				+ ", comments=" + comments + "]";
	}
	
	
}
