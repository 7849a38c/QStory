package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子兰苏世楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6650 implements InterfaceC6836 {
    public static final C6654 Companion = new C6654();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6812 f18056;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7148 f18057;

    public C6650(int i, C7148 c7148, InterfaceC6812 interfaceC6812) {
        this.f18057 = (i & 1) == 0 ? AbstractC6598.f17980 : c7148;
        if ((i & 2) == 0) {
            this.f18056 = Method$Defined.RootsList;
        } else {
            this.f18056 = interfaceC6812;
        }
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18056;
    }
}
