package com.allatori.classfile.type;
public class VerificationStatus {
    public String string;
    public int value;
    public static final String NOT_YET_VERIFIED = "Not yet verified.";
    public static final String PASSED_VERIFICATION = "Passed verification.";
    public static final VerificationStatus verificationStatus = new VerificationStatus(0, "Not yet verified.");
    public static final VerificationStatus verificationStatusValue = new VerificationStatus(1, "Passed verification.");

    public VerificationStatus(int index, String text) {
        this.value = index;
        this.string = text;
    }

    public String getString() {
        return this.string;
    }

    public int getStatusCode() {
        return this.value;
    }

    public int hashCode() {
        return this.value ^ this.string.hashCode();
    }

    public boolean equals(Object objectValue) {
        if (!(objectValue instanceof VerificationStatus)) {
            return false;
        }
        VerificationStatus secondaryVerificationStatus = (VerificationStatus) objectValue;
        return secondaryVerificationStatus.value == this.value && secondaryVerificationStatus.string.equals(this.string);
    }
}
