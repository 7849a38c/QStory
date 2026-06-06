package p354;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfo;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪兰子世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8885 implements InterfaceC8882 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ItemUiInfo f25047;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25048;

    public C8885(String str, ItemUiInfo itemUiInfo) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540646477319917235L);
        this.f25048 = str;
        this.f25047 = itemUiInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8885)) {
            return false;
        }
        C8885 c8885 = (C8885) obj;
        return AbstractC4394.m8917(this.f25048, c8885.f25048) && AbstractC4394.m8917(this.f25047, c8885.f25047);
    }

    @Override // p354.InterfaceC8882
    public final String getKey() {
        return this.f25048;
    }

    public final int hashCode() {
        return this.f25047.hashCode() + (this.f25048.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540713560414113459L));
        AbstractC6133.m11531(sb, this.f25048, -3540648684933107379L);
        sb.append(this.f25047);
        sb.append(')');
        return sb.toString();
    }
}
