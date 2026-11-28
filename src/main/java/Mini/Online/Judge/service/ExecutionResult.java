package Mini.Online.Judge.service;



public class ExecutionResult {

    private String status;
    private String errorMessage;

    public ExecutionResult(String status, String errorMessage) {
        this.status = status;
        this.errorMessage = errorMessage;
    }

    public String getStatus() {
        return status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
 
