package org.apache.commons.lang3.arch;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public enum Processor$Arch {
    BIT_32("32-bit"),
    BIT_64("64-bit"),
    UNKNOWN("Unknown");

    private final String label;

    Processor$Arch(String str) {
        this.label = str;
    }

    public String getLabel() {
        return this.label;
    }
}
