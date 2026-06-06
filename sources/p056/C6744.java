package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪世子苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6744 implements InterfaceC6836 {
    public static final C6808 Companion = new C6808();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6812 f18179;

    public /* synthetic */ C6744(int i, InterfaceC6812 interfaceC6812) {
        if ((i & 1) == 0) {
            this.f18179 = Method$Defined.Ping;
        } else {
            this.f18179 = interfaceC6812;
        }
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18179;
    }
}
