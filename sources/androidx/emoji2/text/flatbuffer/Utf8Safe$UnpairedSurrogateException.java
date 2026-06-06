package androidx.emoji2.text.flatbuffer;

import p007.AbstractC6133;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
class Utf8Safe$UnpairedSurrogateException extends IllegalArgumentException {
    public Utf8Safe$UnpairedSurrogateException(int i, int i2) {
        super(AbstractC6133.m11559(i, i2, "Unpaired surrogate at index ", " of "));
    }
}
