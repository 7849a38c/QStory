package p130;

import android.os.Bundle;
import androidx.lifecycle.C2386;
import androidx.lifecycle.InterfaceC2380;
import androidx.lifecycle.InterfaceC2388;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import java.util.LinkedHashMap;
import p075.C6957;
import p116.C7338;
import p142.InterfaceC7533;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰世楪哲苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7498 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public Bundle f20364;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f20365;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7338 f20368;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7533 f20369;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public boolean f20371;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6957 f20367 = new C6957(3);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final LinkedHashMap f20366 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public boolean f20370 = true;

    public C7498(InterfaceC7533 interfaceC7533, C7338 c7338) {
        this.f20369 = interfaceC7533;
        this.f20368 = c7338;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12695() {
        InterfaceC7533 interfaceC7533 = this.f20369;
        if (((C2386) interfaceC7533.getLifecycle()).f7018 != Lifecycle$State.INITIALIZED) {
            C5880.m11233("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.f20365) {
                C5880.m11233("SavedStateRegistry was already attached.");
                return;
            }
            this.f20368.invoke();
            interfaceC7533.getLifecycle().mo4493(new InterfaceC2380() { // from class: 飘花落叶言子兰世楪哲苏.飘花落叶言子楪世苏哲兰
                @Override // androidx.lifecycle.InterfaceC2380
                /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
                public final void mo18(InterfaceC2388 interfaceC2388, Lifecycle$Event lifecycle$Event) {
                    Lifecycle$Event lifecycle$Event2 = Lifecycle$Event.ON_START;
                    C7498 c7498 = this.f20372;
                    if (lifecycle$Event == lifecycle$Event2) {
                        c7498.f20370 = true;
                    } else if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                        c7498.f20370 = false;
                    }
                }
            });
            this.f20365 = true;
        }
    }
}
