package io.ktor.server.routing;

import io.ktor.server.application.InterfaceC4056;
import io.ktor.server.request.InterfaceC4126;
import io.ktor.server.request.InterfaceC4128;
import p236.InterfaceC8090;
import p236.InterfaceC8097;
import p236.InterfaceC8107;

/* JADX INFO: renamed from: io.ktor.server.routing.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4156 implements InterfaceC4128 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final InterfaceC8097 f12587;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final InterfaceC8107 f12588;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC8090 f12589;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final InterfaceC8090 f12590;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C4162 f12591;

    public C4156(InterfaceC8090 interfaceC8090, InterfaceC4126 interfaceC4126, C4162 c4162) {
        interfaceC8090.getClass();
        interfaceC4126.getClass();
        this.f12591 = c4162;
        this.f12589 = interfaceC4126.mo399();
        this.f12590 = interfaceC4126.mo376();
        this.f12588 = interfaceC4126.mo383();
        this.f12587 = interfaceC4126.mo377();
        interfaceC4126.getCookies();
    }

    @Override // io.ktor.server.request.InterfaceC4128
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final InterfaceC8090 mo376() {
        return this.f12590;
    }

    @Override // io.ktor.server.request.InterfaceC4128
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final InterfaceC8097 mo377() {
        return this.f12587;
    }

    @Override // io.ktor.server.request.InterfaceC4128, io.ktor.server.response.InterfaceC4135
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC4056 mo380() {
        return this.f12591;
    }

    @Override // io.ktor.server.request.InterfaceC4128
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final InterfaceC8107 mo383() {
        return this.f12588;
    }

    @Override // io.ktor.server.request.InterfaceC4128
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final InterfaceC8090 mo399() {
        throw null;
    }
}
