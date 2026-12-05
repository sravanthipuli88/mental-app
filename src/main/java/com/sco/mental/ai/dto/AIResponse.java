package com.sco.mental.ai.dto;

public class AIResponse {

  public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getAiSuggestion() {
		return aiSuggestion;
	}
	public void setAiSuggestion(String aiSuggestion) {
		this.aiSuggestion = aiSuggestion;
	}
	private String status;
	private String userId;
	private String aiSuggestion;

}
