package org.apache.commons.lang3.arch;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public enum Processor$Type {
    AARCH_64("AArch64"),
    X86("x86"),
    IA_64("IA-64"),
    PPC("PPC"),
    RISC_V("RISC-V"),
    UNKNOWN("Unknown");

    private final String label;

    Processor$Type(String str) {
        this.label = str;
    }

    public String getLabel() {
        return this.label;
    }
}
