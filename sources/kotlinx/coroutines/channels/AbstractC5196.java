package kotlinx.coroutines.channels;

/* JADX INFO: renamed from: kotlinx.coroutines.channels.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC5196 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int[] f14786;

    static {
        int[] iArr = new int[TickerMode.values().length];
        try {
            iArr[TickerMode.FIXED_PERIOD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TickerMode.FIXED_DELAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f14786 = iArr;
    }
}
