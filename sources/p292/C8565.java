package p292;

import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8565 extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8563 f23908;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f23909;

    public /* synthetic */ C8565(C8563 c8563, int i) {
        this.f23909 = i;
        this.f23908 = c8563;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.f23909;
        C8563 c8563 = this.f23908;
        switch (i2) {
            case 0:
                C8551 c8551 = c8563.f23896;
                C8563.m14109(i, c8551.f23828.f23852);
                C8562 c8562M14112 = c8563.m14112((i * 8) + c8551.f23828.f23853);
                return new C8558(c8562M14112.f23887, c8562M14112.m14100(), c8562M14112.m14100(), c8562M14112.f23889.getInt());
            case 1:
                C8551 c85512 = c8563.f23896;
                C8563.m14109(i, c85512.f23827.f23852);
                C8562 c8562M141122 = c8563.m14112((i * 8) + c85512.f23827.f23853);
                return new C8556(c8562M141122.f23887, c8562M141122.m14100(), c8562M141122.m14100(), c8562M141122.f23889.getInt());
            case 2:
                C8551 c85513 = c8563.f23896;
                C8563.m14109(i, c85513.f23829.f23852);
                C8562 c8562M141123 = c8563.m14112((i * 12) + c85513.f23829.f23853);
                ByteBuffer byteBuffer = c8562M141123.f23889;
                return new C8557(c8562M141123.f23887, byteBuffer.getInt(), byteBuffer.getInt(), byteBuffer.getInt());
            case 3:
                return m14116(i);
            case 4:
                C8551 c85514 = c8563.f23896;
                C8563.m14109(i, c85514.f23830.f23852);
                return Integer.valueOf(c8563.f23897.getInt((i * 4) + c85514.f23830.f23853));
            default:
                C8565 c8565 = c8563.f23894;
                C8551 c85515 = c8563.f23896;
                C8563.m14109(i, c85515.f23830.f23852);
                return c8565.m14116(c8563.f23897.getInt((i * 4) + c85515.f23830.f23853));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i = this.f23909;
        C8563 c8563 = this.f23908;
        switch (i) {
        }
        return c8563.f23896.f23830.f23852;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public String m14116(int i) {
        C8563 c8563 = this.f23908;
        C8551 c8551 = c8563.f23896;
        C8563.m14109(i, c8551.f23831.f23852);
        return c8563.m14112((i * 4) + c8551.f23831.f23853).m14102();
    }
}
