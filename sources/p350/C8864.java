package p350;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏哲子楪世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8864 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList f24977;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f24978;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f24979;

    public C8864(int i, String str, ArrayList arrayList) {
        AbstractC3056.m6668(-3540567892303302323L);
        AbstractC3056.m6668(-3540642551719808691L);
        this.f24979 = i;
        this.f24978 = str;
        this.f24977 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8864)) {
            return false;
        }
        C8864 c8864 = (C8864) obj;
        return this.f24979 == c8864.f24979 && AbstractC4394.m8917(this.f24978, c8864.f24978) && AbstractC4394.m8917(this.f24977, c8864.f24977);
    }

    public final int hashCode() {
        return this.f24977.hashCode() + AbstractC6133.m11539(Integer.hashCode(this.f24979) * 31, 31, this.f24978);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540567879418400435L));
        AbstractC6133.m11533(sb, this.f24979, -3540567767749250739L);
        AbstractC6133.m11531(sb, this.f24978, -3540642895317192371L);
        sb.append(this.f24977);
        sb.append(')');
        return sb.toString();
    }
}
