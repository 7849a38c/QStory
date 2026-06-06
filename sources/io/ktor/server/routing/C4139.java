package io.ktor.server.routing;

import p236.InterfaceC8090;

/* JADX INFO: renamed from: io.ktor.server.routing.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4139 extends AbstractC4138 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final double f12543;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC8090 f12544;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4139(C4153 c4153, InterfaceC8090 interfaceC8090, double d) {
        super(c4153);
        c4153.getClass();
        interfaceC8090.getClass();
        this.f12544 = interfaceC8090;
        this.f12543 = d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SUCCESS");
        InterfaceC8090 interfaceC8090 = this.f12544;
        if (interfaceC8090.isEmpty()) {
            str = "";
        } else {
            str = "; " + interfaceC8090;
        }
        sb.append(str);
        sb.append(" @ ");
        sb.append(this.f12542);
        return sb.toString();
    }
}
