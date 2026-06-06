package io.ktor.client.plugins;

import androidx.activity.AbstractC0053;
import com.alibaba.fastjson2.C2941;
import io.ktor.client.call.C3867;
import io.ktor.client.plugins.api.AbstractC3882;
import io.ktor.client.plugins.api.AbstractC3886;
import io.ktor.util.C4203;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6547;
import p052.InterfaceC6550;
import p063.InterfaceC6858;
import p241.C8135;
import p400.InterfaceC9153;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "io.ktor.client.plugins.HttpRequestRetryKt$HttpRequestRetry$2$1", f = "HttpRequestRetry.kt", l = {296, 300, 317}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/client/plugins/api/飘花落叶言子楪世兰苏哲;", "L飘花落叶言楪兰世苏子哲/飘花落叶言子楪世苏兰哲;", "request", "Lio/ktor/client/call/飘花落叶言子楪世苏哲兰;", "<anonymous>", "(Lio/ktor/client/plugins/api/飘花落叶言子楪世兰苏哲;L飘花落叶言楪兰世苏子哲/飘花落叶言子楪世苏兰哲;)Lio/ktor/client/call/飘花落叶言子楪世苏哲兰;"}, k = 3, mv = {2, 0, 0})
final class HttpRequestRetryKt$HttpRequestRetry$2$1 extends SuspendLambda implements InterfaceC6547 {
    final /* synthetic */ InterfaceC6550 $delay;
    final /* synthetic */ InterfaceC6550 $delayMillis;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ InterfaceC6550 $modifyRequest;
    final /* synthetic */ InterfaceC6547 $shouldRetry;
    final /* synthetic */ InterfaceC6547 $shouldRetryOnException;
    final /* synthetic */ AbstractC3886 $this_createClientPlugin;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpRequestRetryKt$HttpRequestRetry$2$1(InterfaceC6547 interfaceC6547, InterfaceC6547 interfaceC65472, int i, InterfaceC6550 interfaceC6550, InterfaceC6550 interfaceC65502, AbstractC3886 abstractC3886, InterfaceC6550 interfaceC65503, InterfaceC4356<? super HttpRequestRetryKt$HttpRequestRetry$2$1> interfaceC4356) {
        super(3, interfaceC4356);
        this.$shouldRetry = interfaceC6547;
        this.$shouldRetryOnException = interfaceC65472;
        this.$maxRetries = i;
        this.$delayMillis = interfaceC6550;
        this.$modifyRequest = interfaceC65502;
        this.$delay = interfaceC65503;
    }

    @Override // p052.InterfaceC6547
    public final Object invoke(AbstractC3882 abstractC3882, C8135 c8135, InterfaceC4356<? super C3867> interfaceC4356) {
        HttpRequestRetryKt$HttpRequestRetry$2$1 httpRequestRetryKt$HttpRequestRetry$2$1 = new HttpRequestRetryKt$HttpRequestRetry$2$1(this.$shouldRetry, this.$shouldRetryOnException, this.$maxRetries, this.$delayMillis, this.$modifyRequest, null, this.$delay, interfaceC4356);
        httpRequestRetryKt$HttpRequestRetry$2$1.L$0 = abstractC3882;
        httpRequestRetryKt$HttpRequestRetry$2$1.L$1 = c8135;
        return httpRequestRetryKt$HttpRequestRetry$2$1.invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        InterfaceC6550 interfaceC6550;
        InterfaceC6550 interfaceC65502;
        InterfaceC6547 interfaceC6547;
        InterfaceC6547 interfaceC65472;
        C8135 c8135;
        C8135 c81352;
        InterfaceC6547 interfaceC65473;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int iIntValue = this.label;
        int i2 = 1;
        if (iIntValue != 0) {
            try {
                if (iIntValue == 1) {
                    int i3 = this.I$1;
                    int i4 = this.I$0;
                    if (this.L$0 != null) {
                        C2941.m6336();
                        return null;
                    }
                    AbstractC5184.m10206(obj);
                    C3867 c3867 = (C3867) obj;
                    InterfaceC9153 interfaceC9153 = AbstractC3931.f12144;
                    if (i4 >= i3) {
                        c3867.m8263();
                        throw null;
                    }
                    c3867.m8264();
                    throw null;
                }
                if (iIntValue == 2) {
                    int i5 = this.I$1;
                    int i6 = this.I$0;
                    C3867 c38672 = (C3867) this.L$6;
                    if (this.L$0 == null) {
                        AbstractC5184.m10206(obj);
                        return c38672;
                    }
                    C2941.m6336();
                    return null;
                }
                if (iIntValue != 3) {
                    C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iIntValue = this.I$1;
                i = this.I$0;
                AbstractC0053.m137(this.L$6);
                interfaceC6550 = (InterfaceC6550) this.L$5;
                interfaceC65502 = (InterfaceC6550) this.L$4;
                interfaceC6547 = (InterfaceC6547) this.L$3;
                interfaceC65472 = (InterfaceC6547) this.L$2;
                c8135 = (C8135) this.L$1;
                if (this.L$0 != null) {
                    C2941.m6336();
                    return null;
                }
                AbstractC5184.m10206(obj);
                AbstractC3931.f12144.trace("Retrying request " + c8135.f22460 + " attempt: " + i);
            } catch (Throwable th) {
                th = th;
                InterfaceC9153 interfaceC91532 = AbstractC3931.f12144;
                if (i2 < iIntValue || !((Boolean) interfaceC65473.invoke(new C3923(), c81352, th)).booleanValue()) {
                    throw th;
                }
                c81352.getClass();
                throw null;
            }
        } else {
            AbstractC5184.m10206(obj);
            if (this.L$0 != null) {
                C2941.m6336();
                return null;
            }
            c8135 = (C8135) this.L$1;
            C4203 c4203 = c8135.f22455;
            InterfaceC6547 interfaceC65474 = (InterfaceC6547) c4203.m8597(AbstractC3931.f12142);
            if (interfaceC65474 == null) {
                interfaceC65474 = this.$shouldRetry;
            }
            interfaceC65472 = interfaceC65474;
            InterfaceC6547 interfaceC65475 = (InterfaceC6547) c4203.m8597(AbstractC3931.f12141);
            if (interfaceC65475 == null) {
                interfaceC65475 = this.$shouldRetryOnException;
            }
            interfaceC6547 = interfaceC65475;
            Integer num = (Integer) c4203.m8597(AbstractC3931.f12143);
            iIntValue = num != null ? num.intValue() : this.$maxRetries;
            InterfaceC6550 interfaceC65503 = (InterfaceC6550) c4203.m8597(AbstractC3931.f12139);
            if (interfaceC65503 == null) {
                interfaceC65503 = this.$delayMillis;
            }
            interfaceC65502 = interfaceC65503;
            InterfaceC6550 interfaceC65504 = (InterfaceC6550) c4203.m8597(AbstractC3931.f12140);
            if (interfaceC65504 == null) {
                interfaceC65504 = this.$modifyRequest;
            }
            interfaceC6550 = interfaceC65504;
            i = 0;
        }
        c81352 = new C8135();
        c81352.m13552(c8135);
        c8135.f22456.mo10554(new C3916(c81352, 1));
        try {
            this.L$0 = null;
            this.L$1 = c8135;
            this.L$2 = interfaceC65472;
            this.L$3 = interfaceC6547;
            this.L$4 = interfaceC65502;
            this.L$5 = interfaceC6550;
            this.L$6 = c81352;
            this.I$0 = i;
            this.I$1 = iIntValue;
            this.label = 1;
            throw null;
        } catch (Throwable th2) {
            th = th2;
            i2 = i;
            interfaceC65473 = interfaceC6547;
            InterfaceC9153 interfaceC915322 = AbstractC3931.f12144;
            if (i2 < iIntValue) {
            }
            throw th;
        }
    }
}
