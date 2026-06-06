package p204;

import java.util.Arrays;
import p075.C6954;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7885 implements InterfaceC7887 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float[] f21855;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float[] f21856;

    public C7885(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            C5880.m11230("Array lengths must match and be nonzero");
            throw null;
        }
        this.f21856 = fArr;
        this.f21855 = fArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C7885)) {
            return false;
        }
        C7885 c7885 = (C7885) obj;
        return Arrays.equals(this.f21856, c7885.f21856) && Arrays.equals(this.f21855, c7885.f21855);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f21855) + (Arrays.hashCode(this.f21856) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f21856);
        string.getClass();
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f21855);
        string2.getClass();
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }

    @Override // p204.InterfaceC7887
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float mo13272(float f) {
        return C6954.m12232(f, this.f21856, this.f21855);
    }

    @Override // p204.InterfaceC7887
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float mo13273(float f) {
        return C6954.m12232(f, this.f21855, this.f21856);
    }
}
