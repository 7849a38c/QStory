package p354;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪兰子世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8886 implements InterfaceC8882 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final DirectoryUiInfo f25049;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25050;

    public C8886(String str, DirectoryUiInfo directoryUiInfo) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540646477319917235L);
        this.f25050 = str;
        this.f25049 = directoryUiInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8886)) {
            return false;
        }
        C8886 c8886 = (C8886) obj;
        return AbstractC4394.m8917(this.f25050, c8886.f25050) && AbstractC4394.m8917(this.f25049, c8886.f25049);
    }

    @Override // p354.InterfaceC8882
    public final String getKey() {
        return this.f25050;
    }

    public final int hashCode() {
        return this.f25049.hashCode() + (this.f25050.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540715274106064563L));
        AbstractC6133.m11531(sb, this.f25050, -3540648684933107379L);
        sb.append(this.f25049);
        sb.append(')');
        return sb.toString();
    }
}
