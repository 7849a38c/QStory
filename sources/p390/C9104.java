package p390;

import androidx.activity.AbstractC0053;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;
import p332.C8797;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲世子兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9104 {
    public static final C9105 Companion = new C9105();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f25470 = {null, null, AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C8797(13)), null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f25471;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final List f25472;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f25473;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25474;

    public /* synthetic */ C9104(int i, String str, String str2, List list, String str3) {
        if (15 != (i & 15)) {
            AbstractC7140.m12394(i, 15, C9106.f25475.getDescriptor());
            throw null;
        }
        this.f25474 = str;
        this.f25473 = str2;
        this.f25472 = list;
        this.f25471 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9104)) {
            return false;
        }
        C9104 c9104 = (C9104) obj;
        return AbstractC4394.m8917(this.f25474, c9104.f25474) && AbstractC4394.m8917(this.f25473, c9104.f25473) && AbstractC4394.m8917(this.f25472, c9104.f25472) && AbstractC4394.m8917(this.f25471, c9104.f25471);
    }

    public final int hashCode() {
        return this.f25471.hashCode() + AbstractC0053.m159(this.f25472, AbstractC6133.m11539(this.f25474.hashCode() * 31, 31, this.f25473), 31);
    }

    public final String toString() {
        StringBuilder sbM11551 = AbstractC6133.m11551("MethodInfo(declareClass=", this.f25474, ", methodName=", this.f25473, ", params=");
        sbM11551.append(this.f25472);
        sbM11551.append(", returnType=");
        sbM11551.append(this.f25471);
        sbM11551.append(")");
        return sbM11551.toString();
    }

    public C9104(String str, String str2, String str3, ArrayList arrayList) {
        this.f25474 = str;
        this.f25473 = str2;
        this.f25472 = arrayList;
        this.f25471 = str3;
    }
}
