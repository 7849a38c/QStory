package p292;

import com.android.dex.MethodHandle$MethodHandleType;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8559 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final int f23875;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f23876;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final MethodHandle$MethodHandleType f23877;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f23878;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8563 f23879;

    public C8559(C8563 c8563, MethodHandle$MethodHandleType methodHandle$MethodHandleType, int i, int i2, int i3) {
        this.f23879 = c8563;
        this.f23877 = methodHandle$MethodHandleType;
        this.f23878 = i;
        this.f23876 = i2;
        this.f23875 = i3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8559 c8559 = (C8559) obj;
        MethodHandle$MethodHandleType methodHandle$MethodHandleType = c8559.f23877;
        MethodHandle$MethodHandleType methodHandle$MethodHandleType2 = this.f23877;
        return methodHandle$MethodHandleType2 != methodHandle$MethodHandleType ? methodHandle$MethodHandleType2.compareTo(methodHandle$MethodHandleType) : C8672.m14365(this.f23876, c8559.f23876);
    }

    public final String toString() {
        int i = this.f23876;
        C8563 c8563 = this.f23879;
        MethodHandle$MethodHandleType methodHandle$MethodHandleType = this.f23877;
        if (c8563 == null) {
            return methodHandle$MethodHandleType + " " + i;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(methodHandle$MethodHandleType);
        sb.append(" ");
        sb.append(methodHandle$MethodHandleType.isField() ? (Comparable) c8563.f23898.get(i) : (Comparable) c8563.f23900.get(i));
        return sb.toString();
    }
}
