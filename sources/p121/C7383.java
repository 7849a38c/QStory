package p121;

import androidx.activity.AbstractC0053;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7383 extends AbstractC7385 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6554 f20034;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f20035;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f20036;

    public C7383(Object obj, String str, int i, InterfaceC6554 interfaceC6554) {
        super(obj);
        this.f20036 = str;
        this.f20035 = i;
        this.f20034 = interfaceC6554;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.f20039);
        sb.append(", label=\"");
        sb.append(this.f20036);
        sb.append("\", leadingIcon=");
        return AbstractC0053.m154(sb, this.f20035, ')');
    }
}
