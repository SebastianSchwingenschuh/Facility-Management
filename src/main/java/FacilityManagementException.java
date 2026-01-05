public class FacilityManagementException extends RuntimeException {
    public static final String ZIP_CODE_NOT_FOUND_MESSAGE = "ZIP_CODE_NOT_FOUND_MESSAGE";
    public static final String IO_EXCEPTION_MESSAGE = "IO_EXCEPTION_MESSAGE";

    public FacilityManagementException(String message) {
        super(message);
    }

    public FacilityManagementException(String message, Throwable cause) {
        super(message, cause);
    }
}
