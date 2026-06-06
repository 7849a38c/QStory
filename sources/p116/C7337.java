package p116;

import androidx.appcompat.app.C0108;
import androidx.collection.C0276;
import androidx.compose.runtime.C1353;
import androidx.compose.runtime.InterfaceC1339;
import androidx.compose.runtime.snapshots.InterfaceC1283;

/* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7337 implements InterfaceC1339 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public Object[] f19559;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public Object f19560;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public InterfaceC7334 f19561;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C7338 f19562 = new C7338(this, 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public InterfaceC7341 f19563;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public String f19564;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public InterfaceC7342 f19565;

    public C7337(InterfaceC7342 interfaceC7342, InterfaceC7341 interfaceC7341, String str, Object obj, Object[] objArr) {
        this.f19565 = interfaceC7342;
        this.f19563 = interfaceC7341;
        this.f19564 = str;
        this.f19560 = obj;
        this.f19559 = objArr;
    }

    @Override // androidx.compose.runtime.InterfaceC1339
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo2164() {
        m12511();
    }

    @Override // androidx.compose.runtime.InterfaceC1339
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo2165() {
        InterfaceC7334 interfaceC7334 = this.f19561;
        if (interfaceC7334 != null) {
            ((C0108) interfaceC7334).m402();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12511() {
        String strM12515;
        InterfaceC7341 interfaceC7341 = this.f19563;
        if (this.f19561 != null) {
            C0276.m848(this.f19561, "entry(", ") is not null");
            return;
        }
        if (interfaceC7341 != null) {
            C7338 c7338 = this.f19562;
            Object objInvoke = c7338.invoke();
            if (objInvoke == null || interfaceC7341.mo1475(objInvoke)) {
                this.f19561 = interfaceC7341.mo1471(this.f19564, c7338);
                return;
            }
            if (objInvoke instanceof InterfaceC1283) {
                InterfaceC1283 interfaceC1283 = (InterfaceC1283) objInvoke;
                if (interfaceC1283.mo2273() == C1353.f3919 || interfaceC1283.mo2273() == C1353.f3921 || interfaceC1283.mo2273() == C1353.f3918) {
                    strM12515 = "MutableState containing " + interfaceC1283.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strM12515 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strM12515 = AbstractC7343.m12515(objInvoke);
            }
            throw new IllegalArgumentException(strM12515);
        }
    }

    @Override // androidx.compose.runtime.InterfaceC1339
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo2166() {
        InterfaceC7334 interfaceC7334 = this.f19561;
        if (interfaceC7334 != null) {
            ((C0108) interfaceC7334).m402();
        }
    }
}
