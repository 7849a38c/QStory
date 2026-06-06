package p354;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪兰子世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8883 implements InterfaceC8882 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final OtherViewItemInfo f25043;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25044;

    public C8883(String str, OtherViewItemInfo otherViewItemInfo) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540646477319917235L);
        this.f25044 = str;
        this.f25043 = otherViewItemInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8883)) {
            return false;
        }
        C8883 c8883 = (C8883) obj;
        return AbstractC4394.m8917(this.f25044, c8883.f25044) && AbstractC4394.m8917(this.f25043, c8883.f25043);
    }

    @Override // p354.InterfaceC8882
    public final String getKey() {
        return this.f25044;
    }

    public final int hashCode() {
        return this.f25043.hashCode() + (this.f25044.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540713453039931059L));
        AbstractC6133.m11531(sb, this.f25044, -3540648684933107379L);
        sb.append(this.f25043);
        sb.append(')');
        return sb.toString();
    }
}
