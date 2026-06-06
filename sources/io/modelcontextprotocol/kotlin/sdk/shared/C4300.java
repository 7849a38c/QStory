package io.modelcontextprotocol.kotlin.sdk.shared;

import kotlin.C5175;
import p052.InterfaceC6554;
import p056.C6741;
import p056.C6750;
import p088.AbstractC7155;
import p249.InterfaceC8155;

/* JADX INFO: renamed from: io.modelcontextprotocol.kotlin.sdk.shared.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4300 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f12860;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f12861;

    public /* synthetic */ C4300(Object obj, int i) {
        this.f12861 = i;
        this.f12860 = obj;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f12861;
        Object obj2 = this.f12860;
        switch (i) {
            case 0:
                C6750 c6750 = (C6750) obj;
                c6750.getClass();
                InterfaceC8155 interfaceC8155 = AbstractC4310.f12887;
                interfaceC8155.mo9057(new C4307(c6750, 1));
                int i2 = c6750.f18192;
                Double d = c6750.f18189;
                String str = c6750.f18188;
                InterfaceC6554 interfaceC6554 = (InterfaceC6554) ((AbstractC4306) obj2).f12874.get(c6750.f18191);
                if (interfaceC6554 == null) {
                    AbstractC7155 abstractC7155M8753 = AbstractC4310.m8753();
                    abstractC7155M8753.getClass();
                    interfaceC8155.mo9068(new C4307(new Error("Received a progress notification for an unknown token: ".concat(abstractC7155M8753.m12398(C6750.Companion.serializer(), c6750))), 2));
                } else {
                    interfaceC6554.invoke(new C6741(i2, d, str));
                }
                return AbstractC4310.f12884;
            default:
                AbstractC4309 abstractC4309 = (AbstractC4309) obj2;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    abstractC4309.f12872.invoke(th);
                } else {
                    abstractC4309.f12873.invoke();
                }
                return C5175.f14739;
        }
    }
}
