package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class TextFormat$UnknownFieldParseException extends TextFormat$ParseException {
    private final String unknownField;

    public TextFormat$UnknownFieldParseException(String str) {
        this(-1, -1, "", str);
    }

    public String getUnknownField() {
        return this.unknownField;
    }

    public TextFormat$UnknownFieldParseException(int i, int i2, String str, String str2) {
        super(i, i2, str2);
        this.unknownField = str;
    }
}
