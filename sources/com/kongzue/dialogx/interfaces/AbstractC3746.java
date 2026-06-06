package com.kongzue.dialogx.interfaces;

import androidx.lifecycle.AbstractC2402;
import androidx.lifecycle.C2386;
import androidx.lifecycle.InterfaceC2388;
import androidx.lifecycle.Lifecycle$State;
import p033.AbstractC6321;
import p261.AbstractC8244;

/* JADX INFO: renamed from: com.kongzue.dialogx.interfaces.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3746 implements InterfaceC2388 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C2386 f11605 = new C2386(this, true);

    @Override // androidx.lifecycle.InterfaceC2388
    public final AbstractC2402 getLifecycle() {
        return this.f11605;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public void mo8079(AbstractC3737 abstractC3737) {
        try {
            C2386 c2386 = this.f11605;
            Lifecycle$State lifecycle$State = c2386.f7018;
            Lifecycle$State lifecycle$State2 = Lifecycle$State.CREATED;
            if (lifecycle$State != lifecycle$State2) {
                c2386.m4495(lifecycle$State2);
            }
        } catch (Exception unused) {
        }
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void mo8080(AbstractC3737 abstractC3737) {
        try {
            C2386 c2386 = this.f11605;
            Lifecycle$State lifecycle$State = c2386.f7018;
            Lifecycle$State lifecycle$State2 = Lifecycle$State.DESTROYED;
            if (lifecycle$State != lifecycle$State2) {
                c2386.m4495(lifecycle$State2);
            }
        } catch (Exception unused) {
        }
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
    }
}
