package model;
public class WeddingDTO {
	private Integer weddingId;
	private String groomName;
	private String brideName;
	private String plannerName;
	private String weddingDate;
	private String venueName;
	
	public WeddingDTO(Integer weddingId, String groomName, String brideName,
			String plannerName,String weddingDate, String venueName) {
		super();
		this.weddingId = weddingId;
		this.groomName = groomName;
		this.brideName = brideName;
		this.weddingDate = weddingDate;
		this.venueName = venueName;
	}
	
	public WeddingDTO() {}
	public Integer getWeddingId() {
		return weddingId;
	}
	public void setWeddingId(Integer weddingId) {
		this.weddingId = weddingId;
	}
	public String getGroomName() {
		return groomName;
	}
	public void setGroomName(String groomName) {
		this.groomName = groomName;
	}
	public String getBrideName() {
		return brideName;
	}
	public void setBrideName(String brideName) {
		this.brideName = brideName;
	}
	public String getPlannerName() {
		return plannerName;
	}
	public void setPlannerName(String plannerName) {
		this.plannerName = plannerName;
	}
	public String getWeddingDate() {
		return weddingDate;
	}
	public void setWeddingDate(String weddingDate) {
		this.weddingDate = weddingDate;
	}
	public String getVenueName() {
		return venueName;
	}
	public void setVenueName(String venueName) {
		this.venueName = venueName;
	}
	
}
