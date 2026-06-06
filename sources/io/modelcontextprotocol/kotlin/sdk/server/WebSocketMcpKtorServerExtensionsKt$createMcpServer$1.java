package io.modelcontextprotocol.kotlin.sdk.server;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.modelcontextprotocol.kotlin.sdk.server.WebSocketMcpKtorServerExtensionsKt", f = "WebSocketMcpKtorServerExtensions.kt", l = {98, 99, 100}, m = "createMcpServer")
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class WebSocketMcpKtorServerExtensionsKt$createMcpServer$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public WebSocketMcpKtorServerExtensionsKt$createMcpServer$1(InterfaceC4356<? super WebSocketMcpKtorServerExtensionsKt$createMcpServer$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC4297.m8742(null, null, null, this);
    }
}
