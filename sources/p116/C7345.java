package p116;

import android.os.Bundle;
import androidx.lifecycle.AbstractC2402;
import androidx.lifecycle.C2386;
import java.util.Map;
import p052.InterfaceC6539;
import p130.C7498;
import p142.C7534;
import p142.C7535;
import p142.InterfaceC7533;

/* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7345 implements InterfaceC7341, InterfaceC7533 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C2386 f19579;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C7534 f19580;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C7340 f19581;

    public C7345(C7340 c7340) {
        this.f19581 = c7340;
        Object objMo1473 = c7340.mo1473("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objMo1473 instanceof Bundle ? (Bundle) objMo1473 : null;
        if (bundle != null) {
            m12516(bundle);
        }
        c7340.mo1471("androidx.savedstate.SavedStateRegistry", new C7338(this, 1));
    }

    @Override // androidx.lifecycle.InterfaceC2388
    public final AbstractC2402 getLifecycle() {
        C2386 c2386 = this.f19579;
        if (c2386 != null) {
            return c2386;
        }
        C2386 c23862 = new C2386(this, false);
        this.f19579 = c23862;
        return c23862;
    }

    @Override // p142.InterfaceC7533
    public final C7535 getSavedStateRegistry() {
        return m12516(null).f20422;
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final InterfaceC7334 mo1471(String str, InterfaceC6539 interfaceC6539) {
        return this.f19581.mo1471(str, interfaceC6539);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7534 m12516(Bundle bundle) {
        C7534 c7534 = this.f19580;
        if (c7534 != null) {
            return c7534;
        }
        C7534 c75342 = new C7534(new C7498(this, new C7338(this, 4)));
        this.f19580 = c75342;
        c75342.m12730(bundle);
        return c75342;
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Object mo1473(String str) {
        return this.f19581.mo1473(str);
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Map mo1474() {
        return this.f19581.mo1474();
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo1475(Object obj) {
        return this.f19581.mo1475(obj);
    }
}
