package top.yukonga.miuix.kmp.basic;

import top.yukonga.miuix.kmp.utils.PressFeedbackType;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC6019 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int[] f16449;

    static {
        int[] iArr = new int[PressFeedbackType.values().length];
        try {
            iArr[PressFeedbackType.None.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PressFeedbackType.Sink.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PressFeedbackType.Tilt.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f16449 = iArr;
    }
}
