package io.ktor.server.request;

import io.ktor.server.plugins.CannotTransformContentToTypeException;
import io.ktor.util.C4208;
import kotlin.AbstractC5184;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.InterfaceC5086;
import p063.InterfaceC6858;
import p236.InterfaceC8090;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.request.ApplicationReceiveFunctionsKt", f = "ApplicationReceiveFunctions.kt", l = {227}, m = "receiveParameters")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
final class ApplicationReceiveFunctionsKt$receiveParameters$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public ApplicationReceiveFunctionsKt$receiveParameters$1(InterfaceC4356<? super ApplicationReceiveFunctionsKt$receiveParameters$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CannotTransformContentToTypeException {
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        C4208 c4208 = AbstractC4130.f12523;
        int i2 = i - Integer.MIN_VALUE;
        this.label = i2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        InterfaceC5086 interfaceC5086M8922 = null;
        if (i2 == 0) {
            AbstractC5184.m10206(obj);
            AbstractC4395.f12971.mo8927(InterfaceC8090.class);
            try {
                AbstractC4395.m8922(InterfaceC8090.class);
            } catch (Throwable unused) {
            }
            this.label = 1;
            throw null;
        }
        if (i2 != 1) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        if (obj != null) {
            return obj;
        }
        AbstractC4395.f12971.mo8927(InterfaceC8090.class);
        try {
            interfaceC5086M8922 = AbstractC4395.m8922(InterfaceC8090.class);
        } catch (Throwable unused2) {
        }
        interfaceC5086M8922.getClass();
        throw new CannotTransformContentToTypeException(interfaceC5086M8922);
    }
}
