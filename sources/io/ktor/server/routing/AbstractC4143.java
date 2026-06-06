package io.ktor.server.routing;

import io.ktor.server.application.C4057;
import io.ktor.util.C4208;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.InterfaceC5086;
import kotlin.reflect.InterfaceC5092;
import p059.C6853;
import p236.C8092;
import p400.AbstractC9151;
import p400.InterfaceC9153;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: io.ktor.server.routing.飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4143 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final InterfaceC9153 f12557;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4208 f12558;

    static {
        InterfaceC5086 interfaceC5086M8922;
        InterfaceC5092 interfaceC5092Mo8927 = AbstractC4395.f12971.mo8927(C8092.class);
        try {
            interfaceC5086M8922 = AbstractC4395.m8922(C8092.class);
        } catch (Throwable unused) {
            interfaceC5086M8922 = null;
        }
        f12558 = new C4208("RoutingFailureStatusCode", new C6853(interfaceC5092Mo8927, interfaceC5086M8922));
        InterfaceC9153 interfaceC9153M14709 = AbstractC9151.m14709("io.ktor.server.routing.Routing");
        interfaceC9153M14709.getClass();
        f12557 = interfaceC9153M14709;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4057 m8542(InterfaceC4167 interfaceC4167) {
        C4057 c4057M8542;
        interfaceC4167.getClass();
        if (interfaceC4167 instanceof C4144) {
            return ((C4144) interfaceC4167).f12564;
        }
        C4153 c4153 = ((C4153) interfaceC4167).f12574;
        if (c4153 != null && (c4057M8542 = m8542(c4153)) != null) {
            return c4057M8542;
        }
        C5880.m11227("Cannot retrieve application from unattached routing entry");
        return null;
    }
}
