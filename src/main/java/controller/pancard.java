package controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class pancard {

	@Id
	String pan_no;

	public String getPan_no() {
		return pan_no;
	}

	public void setPan_no(String pan_no) {
		this.pan_no = pan_no;
	}
	
	

}
