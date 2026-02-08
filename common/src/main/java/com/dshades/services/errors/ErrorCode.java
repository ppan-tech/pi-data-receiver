package com.dshades.services.errors;

public enum ErrorCode {
    /**
     * DAO layer error codes
     * 501 - 550
     * 401 - 450
     */
    DAO_UNEXPECTED_ERROR("500.501"),
    DAO_CONSTRAINT_VIOLATION_EXCEPTION("500.502"),

    DAO_VALIDATE_STATUS_NOT_NULL("400.401"),
    DAO_VALIDATE_ITEM_NAME_NOT_NULL("400.402"),

    /**
     * BIZ layer error codes
     * 551 - 590
     * 451 - 490
     */
    BIZ_UNEXPECTED_ERROR("500.551"),
    BIZ_DOZER_MAPPING("500.552"),
    BIZ_DUPLICATE_ITEM("500.553"),
    BIZ_ITEM_NOT_FOUND("500.554"),

    BIZ_INVALID_ITEM_ID("400.451"),
    BIZ_INVALID_SEARCH_NAME("400.452"),
    BIZ_INVALID_STATUS_TYPE("400.453"),
    BIZ_INVALID_ACTION_TYPE("400.454"),
    BIZ_INVALID_SEARCH_VALUE("400.455"),
    BIZ_INVALID_ITEM_NAME("400.456"),

    /**
     * BIZ layer error codes
     * 591 - 599
     */
    SERVICE_UNEXPECTED_ERROR("500.591");

    private String errorCode;

    /**
     *
     * @param errorCode
     */
    ErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    /**
     *
     * @return
     */
    public String getErrorCode() {
        return errorCode;
    }
    /**
     *
     * @param label
     * @return
     */
    public static ErrorCode getErrorCode(String label) {
        for(ErrorCode errorCode : ErrorCode.values()) {
            if(errorCode.toString().equalsIgnoreCase(label)) {
                return errorCode;
            }
        }
        return null;
    }

}
