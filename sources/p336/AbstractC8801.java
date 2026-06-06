package p336;

import com.bumptech.glide.AbstractC3056;
import p026.AbstractC6289;
import p331.C8795;
import p342.C8817;

/* JADX INFO: renamed from: 飘花落叶言苏世楪兰哲子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8801 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void startLoadHook() {
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        if (mo11257(c8795)) {
            super.startLoadHook();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public abstract boolean mo11255(C8795 c8795);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public abstract boolean mo11257(C8795 c8795);
}
