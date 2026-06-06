package io.ktor.util.cio;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6861;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6861(c = "io.ktor.util.cio.FileChannelsKt", f = "FileChannels.kt", l = {142, 178}, m = "writeToScope")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class FileChannelsKt$writeToScope$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public FileChannelsKt$writeToScope$1(InterfaceC4356<? super FileChannelsKt$writeToScope$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC4184.m8560(null, null, 0L, 0L, this);
    }
}
