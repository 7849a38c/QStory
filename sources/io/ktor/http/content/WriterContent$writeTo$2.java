package io.ktor.http.content;

import com.bumptech.glide.AbstractC3065;
import io.ktor.utils.io.InterfaceC4246;
import io.ktor.utils.io.jvm.javaio.C4222;
import java.io.Closeable;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.http.content.WriterContent$writeTo$2", f = "WriterContent.kt", l = {26}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
final class WriterContent$writeTo$2 extends SuspendLambda implements InterfaceC6554 {
    final /* synthetic */ InterfaceC4246 $channel;
    final /* synthetic */ Charset $charset;
    Object L$0;
    int label;
    final /* synthetic */ C3984 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriterContent$writeTo$2(InterfaceC4246 interfaceC4246, Charset charset, C3984 c3984, InterfaceC4356<? super WriterContent$writeTo$2> interfaceC4356) {
        super(1, interfaceC4356);
        this.$channel = interfaceC4246;
        this.$charset = charset;
        this.this$0 = c3984;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(InterfaceC4356<?> interfaceC4356) {
        return new WriterContent$writeTo$2(this.$channel, this.$charset, this.this$0, interfaceC4356);
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC4356<? super C5175> interfaceC4356) {
        return ((WriterContent$writeTo$2) create(interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            closeable = (Closeable) this.L$0;
            try {
                AbstractC5184.m10206(obj);
                AbstractC3065.m6841(closeable, null);
                return C5175.f14739;
            } catch (Throwable th) {
                th = th;
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3065.m6841(closeable, th);
                    throw th2;
                }
            }
        }
        AbstractC5184.m10206(obj);
        InterfaceC4246 interfaceC4246 = this.$channel;
        Charset charset = this.$charset;
        interfaceC4246.getClass();
        charset.getClass();
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new C4222(interfaceC4246), charset);
        try {
            InterfaceC6550 interfaceC6550 = this.this$0.f12235;
            this.L$0 = outputStreamWriter;
            this.label = 1;
            if (interfaceC6550.invoke(outputStreamWriter, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            closeable = outputStreamWriter;
            AbstractC3065.m6841(closeable, null);
            return C5175.f14739;
        } catch (Throwable th3) {
            th = th3;
            closeable = outputStreamWriter;
            throw th;
        }
    }
}
