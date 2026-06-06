package p354;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoGroupWrapper;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪兰子世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8884 implements InterfaceC8882 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ItemUiInfoGroupWrapper f25045;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25046;

    public C8884(String str, ItemUiInfoGroupWrapper itemUiInfoGroupWrapper) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540646477319917235L);
        this.f25046 = str;
        this.f25045 = itemUiInfoGroupWrapper;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8884)) {
            return false;
        }
        C8884 c8884 = (C8884) obj;
        return AbstractC4394.m8917(this.f25046, c8884.f25046) && AbstractC4394.m8917(this.f25045, c8884.f25045);
    }

    @Override // p354.InterfaceC8882
    public final String getKey() {
        return this.f25046;
    }

    public final int hashCode() {
        return this.f25045.hashCode() + (this.f25046.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540713517464440499L));
        AbstractC6133.m11531(sb, this.f25046, -3540648684933107379L);
        sb.append(this.f25045);
        sb.append(')');
        return sb.toString();
    }
}
