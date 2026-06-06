package io.ktor.client.plugins.websocket;

import io.ktor.http.content.AbstractC3996;
import io.ktor.util.AbstractC4207;
import io.ktor.util.AbstractC4216;
import kotlin.AbstractC5186;
import p088.C7163;
import p236.AbstractC8110;
import p236.C8111;
import p236.C8112;
import p236.InterfaceC8107;

/* JADX INFO: renamed from: io.ktor.client.plugins.websocket.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C3909 extends AbstractC3996 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8112 f12116;

    public C3909() {
        AbstractC5186.m10210(new C7163(16));
        String strM8601 = AbstractC4207.m8601(AbstractC4216.m8643(16));
        C8111 c8111 = new C8111(2);
        String[] strArr = AbstractC8110.f22413;
        c8111.mo2413("Upgrade", "websocket");
        c8111.mo2413("Connection", "Upgrade");
        c8111.mo2413("Sec-WebSocket-Key", strM8601);
        c8111.mo2413("Sec-WebSocket-Version", "13");
        this.f12116 = c8111.m13544();
    }

    public final String toString() {
        return "WebSocketContent";
    }

    @Override // io.ktor.http.content.AbstractC3986
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC8107 mo8292() {
        return this.f12116;
    }
}
