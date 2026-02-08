package com.dshades.services.errors;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Error {
        private String errorCode;    // e.g., "400.402"
        private String message;      // Human-readable description
        private String details;      // Specific field validation info
        private long timestamp;

        // Helper to format the hierarchical code
        public static String formatCode(int httpStatus, int internalCode) {
            return httpStatus + "." + internalCode;
        }
}
