package io.ktor.websocket;

import kotlinx.coroutines.C5401;
import p400.AbstractC9151;
import p400.InterfaceC9153;

/* JADX INFO: renamed from: io.ktor.websocket.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4259 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C4262 f12777;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C5401 f12778;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C5401 f12779;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC9153 f12780;

    static {
        InterfaceC9153 interfaceC9153M14709 = AbstractC9151.m14709("io.ktor.websocket.WebSocket");
        interfaceC9153M14709.getClass();
        f12780 = interfaceC9153M14709;
        f12779 = new C5401("ws-incoming-processor");
        f12778 = new C5401("ws-outgoing-processor");
        f12777 = new C4262(CloseReason$Codes.NORMAL, "OK");
    }
}
