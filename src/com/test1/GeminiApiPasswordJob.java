package com.test1;

public class GeminiApiPasswordJob {
	private Integer geminiApiToolId;
	private String geminiApiToolName;
	private String geminiApiToolRegistry;
	private String geminiApiToolStartTime;
	private String geminiApiToolApprovedTime;
	private String geminiApiToolOwner;
	private boolean authorizedDevice;
	private String timeOutInSeconds;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public GeminiApiPasswordJob() {

	}

	public GeminiApiPasswordJob(Integer geminiApiToolId, String geminiApiToolName, String geminiApiToolRegistry,
			String geminiApiToolStartTime, String geminiApiToolApprovedTime, String geminiApiToolOwner,
			boolean authorizedDevice, String timeOutInSeconds, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.geminiApiToolId = geminiApiToolId;
		this.geminiApiToolName = geminiApiToolName;
		this.geminiApiToolRegistry = geminiApiToolRegistry;
		this.geminiApiToolStartTime = geminiApiToolStartTime;
		this.geminiApiToolApprovedTime = geminiApiToolApprovedTime;
		this.geminiApiToolOwner = geminiApiToolOwner;
		this.authorizedDevice = authorizedDevice;
		this.timeOutInSeconds = timeOutInSeconds;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getGeminiApiToolId() {
		return geminiApiToolId;
	}

	public void setGeminiApiToolId(Integer geminiApiToolId) {
		this.geminiApiToolId = geminiApiToolId;
	}

	public String getGeminiApiToolName() {
		return geminiApiToolName;
	}

	public void setGeminiApiToolName(String geminiApiToolName) {
		this.geminiApiToolName = geminiApiToolName;
	}

	public String getGeminiApiToolRegistry() {
		return geminiApiToolRegistry;
	}

	public void setGeminiApiToolRegistry(String geminiApiToolRegistry) {
		this.geminiApiToolRegistry = geminiApiToolRegistry;
	}

	public String getGeminiApiToolStartTime() {
		return geminiApiToolStartTime;
	}

	public void setGeminiApiToolStartTime(String geminiApiToolStartTime) {
		this.geminiApiToolStartTime = geminiApiToolStartTime;
	}

	public String getGeminiApiToolApprovedTime() {
		return geminiApiToolApprovedTime;
	}

	public void setGeminiApiToolApprovedTime(String geminiApiToolApprovedTime) {
		this.geminiApiToolApprovedTime = geminiApiToolApprovedTime;
	}

	public String getGeminiApiToolOwner() {
		return geminiApiToolOwner;
	}

	public void setGeminiApiToolOwner(String geminiApiToolOwner) {
		this.geminiApiToolOwner = geminiApiToolOwner;
	}

	public boolean isAuthorizedDevice() {
		return authorizedDevice;
	}

	public void setAuthorizedDevice(boolean authorizedDevice) {
		this.authorizedDevice = authorizedDevice;
	}

	public String getTimeOutInSeconds() {
		return timeOutInSeconds;
	}

	public void setTimeOutInSeconds(String timeOutInSeconds) {
		this.timeOutInSeconds = timeOutInSeconds;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
