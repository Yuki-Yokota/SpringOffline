package common;
public enum Action {
	INACTIVE,
	REGISTER_FORM,
	UPDATE_FORM,
	DELETE_FORM,
	CSV_IMPORT_FORM,
	GET,
	REGISTER,
	UPDATE,
	DELETE,
	SORT,
	FILTER,
	SEARCH,
	CSV_IMPORT,
	PDF,
	TODO_ADD,
	TODO_EDIT,
	COMPLETE,
	MAIL_DISTRIBUTION,
	MAIL_DISTRIBUTION_FORM;
	
	public static Action form(String action) {
		try {
			if(action!=null) {
				return Action.valueOf(action);
			}
		}catch(IllegalArgumentException e) {
			new ApplicationException(ErrorCode.SYSTEM_ERROR);
		}
		return INACTIVE;
	}
	public static Action form(Action action) {
		try {
			if(action!=null) {
				return action;
			}
		}catch(IllegalArgumentException e) {
			new ApplicationException(ErrorCode.SYSTEM_ERROR);
		}
		return INACTIVE;
	}
	public static Action sort(String sortKey) {
		try {
			if(sortKey!=null) {
				return SORT;
			}
		}catch(IllegalArgumentException e) {
			new ApplicationException(ErrorCode.SYSTEM_ERROR);
		}
		return INACTIVE;
	}
	public static Action filter(String filter) {
		try {
			if(filter!=null) {
				return FILTER;
			}
		}catch(IllegalArgumentException e) {
			new ApplicationException(ErrorCode.SYSTEM_ERROR);
		}
		return INACTIVE;
	}
	public static Action search(String searchValue) {
		try {
			if(searchValue!=null) {
				return SEARCH;
			}
		}catch(IllegalArgumentException e) {
			new ApplicationException(ErrorCode.SYSTEM_ERROR);
		}
		return INACTIVE;
	}
}
