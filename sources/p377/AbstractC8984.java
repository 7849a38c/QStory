package p377;

import java.nio.file.StandardOpenOption;

/* JADX INFO: renamed from: 飘花落叶言苏子楪兰哲世.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8984 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int[] f25236;

    static {
        int[] iArr = new int[StandardOpenOption.values().length];
        f25236 = iArr;
        try {
            iArr[StandardOpenOption.WRITE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f25236[StandardOpenOption.DSYNC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f25236[StandardOpenOption.SYNC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
