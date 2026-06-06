package top.suzhelan.qstory.hook.api;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p336.AbstractC8801;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.api.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5815 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC5814 f15941;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC8801 f15942;

    public C5815(AbstractC8801 abstractC8801, InterfaceC5814 interfaceC5814) {
        AbstractC3056.m6668(-3540664713751056051L);
        AbstractC3056.m6668(-3540662802490609331L);
        this.f15942 = abstractC8801;
        this.f15941 = interfaceC5814;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5815)) {
            return false;
        }
        C5815 c5815 = (C5815) obj;
        return AbstractC4394.m8917(this.f15942, c5815.f15942) && AbstractC4394.m8917(this.f15941, c5815.f15941);
    }

    public final int hashCode() {
        return this.f15941.hashCode() + (this.f15942.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540663274937011891L) + this.f15942 + AbstractC3056.m6668(-3540663189037665971L) + this.f15941 + ')';
    }
}
