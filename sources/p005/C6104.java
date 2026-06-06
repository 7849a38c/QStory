package p005;

import kotlin.collections.AbstractC4346;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6104 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C6104 f16673;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f16674;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f16675;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f16676;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f16677;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final byte[] f16678;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public C6104 f16679;

    public C6104(byte[] bArr, int i, int i2, boolean z) {
        bArr.getClass();
        this.f16678 = bArr;
        this.f16677 = i;
        this.f16676 = i2;
        this.f16675 = z;
        this.f16674 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m11504(C6104 c6104, int i) {
        c6104.getClass();
        byte[] bArr = c6104.f16678;
        if (!c6104.f16674) {
            C5880.m11233("only owner can write");
            return;
        }
        int i2 = c6104.f16676;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (c6104.f16675) {
                C5880.m11226();
                return;
            }
            int i4 = c6104.f16677;
            if (i3 - i4 > 8192) {
                C5880.m11226();
                return;
            } else {
                AbstractC4346.m8833(bArr, i4, bArr, i2, 2);
                c6104.f16676 -= c6104.f16677;
                c6104.f16677 = 0;
            }
        }
        int i5 = c6104.f16676;
        int i6 = this.f16677;
        AbstractC4346.m8840(this.f16678, i5, bArr, i6, i6 + i);
        c6104.f16676 += i;
        this.f16677 += i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6104 m11505() {
        this.f16675 = true;
        return new C6104(this.f16678, this.f16677, this.f16676, true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11506(C6104 c6104) {
        c6104.getClass();
        c6104.f16679 = this;
        c6104.f16673 = this.f16673;
        C6104 c61042 = this.f16673;
        c61042.getClass();
        c61042.f16679 = c6104;
        this.f16673 = c6104;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6104 m11507() {
        C6104 c6104 = this.f16673;
        if (c6104 == this) {
            c6104 = null;
        }
        C6104 c61042 = this.f16679;
        c61042.getClass();
        c61042.f16673 = this.f16673;
        C6104 c61043 = this.f16673;
        c61043.getClass();
        c61043.f16679 = this.f16679;
        this.f16673 = null;
        this.f16679 = null;
        return c6104;
    }

    public C6104() {
        this.f16678 = new byte[8192];
        this.f16674 = true;
        this.f16675 = false;
    }
}
