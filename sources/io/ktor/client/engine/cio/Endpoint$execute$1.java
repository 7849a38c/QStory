package io.ktor.client.engine.cio;

import com.alibaba.fastjson2.C2941;
import java.util.TimeZone;
import kotlin.AbstractC5184;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C5437;
import kotlinx.coroutines.InterfaceC5440;
import p063.InterfaceC6858;
import p243.AbstractC8145;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "io.ktor.client.engine.cio.Endpoint", f = "Endpoint.kt", l = {65, 71, 72}, m = "execute")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class Endpoint$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C3870 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Endpoint$execute$1(C3870 c3870, InterfaceC4356<? super Endpoint$execute$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = c3870;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        C3870 c3870 = this.this$0;
        c3870.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
        } else {
            this = new Endpoint$execute$1(c3870, this);
        }
        Object obj2 = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            AbstractC5184.m10206(obj2);
            TimeZone timeZone = AbstractC8145.f22474;
            c3870.lastActivity = System.currentTimeMillis();
            throw null;
        }
        if (i2 == 1) {
            AbstractC5184.m10206(obj2);
            return obj2;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            if (this.L$0 == null) {
                AbstractC5184.m10206(obj2);
                return obj2;
            }
            C2941.m6336();
            return null;
        }
        if (this.L$1 != null) {
            C2941.m6336();
            return null;
        }
        InterfaceC5440 interfaceC5440 = (InterfaceC5440) this.L$0;
        AbstractC5184.m10206(obj2);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 3;
        Object objM10570 = ((C5437) interfaceC5440).m10570(this);
        return objM10570 == coroutineSingletons ? coroutineSingletons : objM10570;
    }
}
