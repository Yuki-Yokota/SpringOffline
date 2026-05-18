package model;

import java.time.LocalDate;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class TodoDTO {
	private Integer todoId;
	private Integer customerId;
	
	private boolean status;
	
	@NotBlank(message = "{notblank}")
	private String taskContent;
	
	@NotBlank(message = "{notblank}")
	@Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "{dateformat}")
	private String deadline;
	
	private boolean deleteFlag;
	public TodoDTO(Todo todo) {
		super();
		this.todoId = todo.getTodoId();
		this.customerId = todo.getCustomerId();
		this.status = todo.isStatus();
		this.taskContent = todo.getTaskContent();
		LocalDate deadline = todo.getDeadline();
		this.deadline = deadline!=null ? deadline.toString():"";
		this.deleteFlag = todo.isDeleteFlag();
	}
	public TodoDTO() {}
	public Integer getTodoId() {
		return todoId;
	}
	public void setTodoId(Integer todoId) {
		this.todoId = todoId;
	}
	public Integer getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getTaskContent() {
		return taskContent;
	}
	public void setTaskContent(String taskContent) {
		this.taskContent = taskContent;
	}
	public String getDeadline() {
		return deadline;
	}
	public void setDeadline(String deadline) {
		this.deadline = deadline;
	}
	public boolean isDeleteFlag() {
		return deleteFlag;
	}
	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
}
