package io.modelcontextprotocol.kotlin.sdk.client;

import com.alibaba.fastjson2.C2941;
import kotlin.AbstractC5184;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.modelcontextprotocol.kotlin.sdk.client.WebSocketMcpKtorClientExtensionsKt", f = "WebSocketMcpKtorClientExtensions.kt", l = {39}, m = "mcpWebSocket")
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class WebSocketMcpKtorClientExtensionsKt$mcpWebSocket$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public WebSocketMcpKtorClientExtensionsKt$mcpWebSocket$1(InterfaceC4356<? super WebSocketMcpKtorClientExtensionsKt$mcpWebSocket$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            AbstractC5184.m10206(obj);
            throw null;
        }
        if (i != 1) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        if (this.L$0 == null) {
            AbstractC5184.m10206(obj);
            return null;
        }
        C2941.m6336();
        return null;
    }
}
