package io.ktor.network.tls;

/* JADX INFO: renamed from: io.ktor.network.tls.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC4041 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int[] f12316;

    static {
        int[] iArr = new int[TLSRecordType.values().length];
        try {
            iArr[TLSRecordType.Alert.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TLSRecordType.ChangeCipherSpec.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f12316 = iArr;
    }
}
