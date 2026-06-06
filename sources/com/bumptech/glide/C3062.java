package com.bumptech.glide;

import com.bumptech.glide.request.InterfaceC3050;
import java.util.HashSet;
import java.util.Set;
import p222.AbstractC7984;
import p232.C8060;
import p232.InterfaceC8057;

/* JADX INFO: renamed from: com.bumptech.glide.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3062 implements InterfaceC8057 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ ComponentCallbacks2C3063 f9781;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8060 f9782;

    public C3062(ComponentCallbacks2C3063 componentCallbacks2C3063, C8060 c8060) {
        this.f9781 = componentCallbacks2C3063;
        this.f9782 = c8060;
    }

    @Override // p232.InterfaceC8057
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo6746(boolean z) {
        if (z) {
            synchronized (this.f9781) {
                C8060 c8060 = this.f9782;
                for (InterfaceC3050 interfaceC3050 : AbstractC7984.m13434((Set) c8060.f22246)) {
                    if (!interfaceC3050.mo6544() && !interfaceC3050.mo6533()) {
                        interfaceC3050.clear();
                        if (c8060.f22245) {
                            ((HashSet) c8060.f22244).add(interfaceC3050);
                        } else {
                            interfaceC3050.mo6539();
                        }
                    }
                }
            }
        }
    }
}
