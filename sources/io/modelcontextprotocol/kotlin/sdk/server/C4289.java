package io.modelcontextprotocol.kotlin.sdk.server;

import p052.InterfaceC6539;
import p056.InterfaceC6812;

/* JADX INFO: renamed from: io.modelcontextprotocol.kotlin.sdk.server.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4289 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6812 f12841;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f12842;

    public /* synthetic */ C4289(int i, InterfaceC6812 interfaceC6812) {
        this.f12842 = i;
        this.f12841 = interfaceC6812;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f12842;
        InterfaceC6812 interfaceC6812 = this.f12841;
        switch (i) {
            case 0:
                return "Asserting request handler capability for method: " + interfaceC6812.getValue();
            default:
                return "Asserting capability for method: " + interfaceC6812.getValue();
        }
    }
}
