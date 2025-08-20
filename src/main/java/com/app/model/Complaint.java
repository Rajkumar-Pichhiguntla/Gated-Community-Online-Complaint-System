package com.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="complaints")
public class Complaint {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="complaint_id")
	private int complaintId;
	
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="userId")
	private User user;
	private String title;
	private String description;
	private String category;
	private String flatNo;
	private String status;
	
	public Complaint() {
		
	}

	public Complaint(int complaintId, User user, String title, String description, String category, String flatNo,
			String status) {
		super();
		this.complaintId=complaintId;
		this.user = user;
		this.title = title;
		this.description = description;
		this.category = category;
		this.flatNo = flatNo;
		this.status = status;
	}

	public Complaint(User user, String title, String description, String category, String flatNo, String status) {
		super();
		this.user = user;
		this.title = title;
		this.description = description;
		this.category = category;
		this.flatNo = flatNo;
		this.status = status;
	}

	public int getComplaintId() {
		return complaintId;
	}

	public void setComplaintId(int complaintId) {
		this.complaintId  = complaintId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getFlatNo() {
		return flatNo;
	}

	public void setFlatNo(String flatNo) {
		this.flatNo = flatNo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Complaint [complaintId=" + complaintId + ", user=" + user + ", title=" + title + ", description="
				+ description + ", category=" + category + ", flatNo=" + flatNo + ", status=" + status + "]";
	}

	
	
	

}
