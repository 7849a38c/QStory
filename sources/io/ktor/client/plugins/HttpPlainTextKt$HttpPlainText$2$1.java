package io.ktor.client.plugins;

import io.ktor.http.content.AbstractC3986;
import io.ktor.http.content.C3982;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p000.AbstractC6084;
import p052.InterfaceC6547;
import p063.InterfaceC6858;
import p236.AbstractC8101;
import p236.AbstractC8110;
import p236.C8096;
import p236.C8111;
import p236.C8120;
import p241.C8135;
import p400.InterfaceC9153;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$2$1", f = "HttpPlainText.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"L飘花落叶言楪兰世苏子哲/飘花落叶言子楪世苏兰哲;", "request", "", "content", "Lio/ktor/http/content/飘花落叶言子楪哲世苏兰;", "<anonymous>", "(L飘花落叶言楪兰世苏子哲/飘花落叶言子楪世苏兰哲;Ljava/lang/Object;)Lio/ktor/http/content/飘花落叶言子楪哲世苏兰;"}, k = 3, mv = {2, 0, 0})
final class HttpPlainTextKt$HttpPlainText$2$1 extends SuspendLambda implements InterfaceC6547 {
    final /* synthetic */ String $acceptCharsetHeader;
    final /* synthetic */ Charset $requestCharset;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpPlainTextKt$HttpPlainText$2$1(String str, Charset charset, InterfaceC4356<? super HttpPlainTextKt$HttpPlainText$2$1> interfaceC4356) {
        super(3, interfaceC4356);
        this.$acceptCharsetHeader = str;
        this.$requestCharset = charset;
    }

    @Override // p052.InterfaceC6547
    public final Object invoke(C8135 c8135, Object obj, InterfaceC4356<? super AbstractC3986> interfaceC4356) {
        HttpPlainTextKt$HttpPlainText$2$1 httpPlainTextKt$HttpPlainText$2$1 = new HttpPlainTextKt$HttpPlainText$2$1(this.$acceptCharsetHeader, this.$requestCharset, interfaceC4356);
        httpPlainTextKt$HttpPlainText$2$1.L$0 = c8135;
        httpPlainTextKt$HttpPlainText$2$1.L$1 = obj;
        return httpPlainTextKt$HttpPlainText$2$1.invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C8120 c8120M11413;
        Charset charsetM10050;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        C8135 c8135 = (C8135) this.L$0;
        Object obj2 = this.L$1;
        String str = this.$acceptCharsetHeader;
        InterfaceC9153 interfaceC9153 = AbstractC3930.f12138;
        C8111 c8111 = c8135.f22458;
        C8096 c8096 = c8135.f22460;
        String[] strArr = AbstractC8110.f22413;
        if (c8111.m2403("Accept-Charset") == null) {
            AbstractC3930.f12138.trace("Adding Accept-Charset=" + str + " to " + c8096);
            C8111 c81112 = c8135.f22458;
            c81112.getClass();
            str.getClass();
            c81112.mo2402(str);
            List listM2404 = c81112.m2404("Accept-Charset");
            listM2404.clear();
            listM2404.add(str);
        }
        if (!(obj2 instanceof String) || ((c8120M11413 = AbstractC6084.m11413(c8135)) != null && !AbstractC4394.m8917(c8120M11413.f22426, AbstractC8101.f22390.f22426))) {
            return null;
        }
        Charset charset = this.$requestCharset;
        String str2 = (String) obj2;
        C8120 c8120 = c8120M11413 == null ? AbstractC8101.f22390 : c8120M11413;
        if (c8120M11413 != null && (charsetM10050 = AbstractC5061.m10050(c8120M11413)) != null) {
            charset = charsetM10050;
        }
        AbstractC3930.f12138.trace("Sending request body to " + c8096 + " as text/plain with charset " + charset);
        return new C3982(str2, AbstractC5061.m10013(c8120, charset), null);
    }
}
