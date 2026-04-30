package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class CourseModel {

	private int id;
	private String name;
	private int fees;
	private int hour;
	private MultipartFile banner;
	private String path;
	private String preRequisite;
	private String objective;
	private String type;

	public CourseModel() {
		super();
	}

	public CourseModel(int id, String name, int fees, int hour, MultipartFile banner, String path, String preRequisite,
			String objective, String type) {
		super();
		this.id = id;
		this.name = name;
		this.fees = fees;
		this.hour = hour;
		this.banner = banner;
		this.path = path;
		this.preRequisite = preRequisite;
		this.objective = objective;
		this.type = type;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getFees() {
		return fees;
	}

	public void setFees(int fees) {
		this.fees = fees;
	}

	public int getHour() {
		return hour;
	}

	public void setHour(int hour) {
		this.hour = hour;
	}

	public MultipartFile getBanner() {
		return banner;
	}

	public void setBanner(MultipartFile banner) {
		this.banner = banner;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getPreRequisite() {
		return preRequisite;
	}

	public void setPreRequisite(String preRequisite) {
		this.preRequisite = preRequisite;
	}

	public String getObjective() {
		return objective;
	}

	public void setObjective(String objective) {
		this.objective = objective;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Override
	public String toString() {
		return "CourseModel [id=" + id + ", name=" + name + ", fees=" + fees + ", hour=" + hour + ", banner=" + banner
				+ ", path=" + path + ", preRequisite=" + preRequisite + ", objective=" + objective + ", type=" + type
				+ "]";
	}
}