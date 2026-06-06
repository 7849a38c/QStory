package p070;

import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言世楪哲兰子苏.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6894 extends AbstractC6899 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final C6894 f18359;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C6894 f18360;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean f18361;

    static {
        C6894 c6894 = new C6894(new int[]{2, 3, 0}, false);
        f18360 = c6894;
        int i = c6894.f18413;
        int i2 = c6894.f18414;
        f18359 = (i2 == 1 && i == 9) ? new C6894(new int[]{2, 0, 0}, false) : new C6894(new int[]{i2, i + 1, 0}, false);
        new C6894(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6894(int[] iArr, boolean z) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
        this.f18361 = z;
    }
}
