package io.ktor.server.http.content;

import com.android.dx.io.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.http.content.PreCompressedKt", f = "PreCompressed.kt", l = {Opcodes.MUL_INT_LIT8, 196, 236, Opcodes.CONST_METHOD_HANDLE, Opcodes.AND_INT_LIT16, 272}, m = "respondStaticResource")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class PreCompressedKt$respondStaticResource$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public PreCompressedKt$respondStaticResource$1(InterfaceC4356<? super PreCompressedKt$respondStaticResource$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC4124.m8532(null, null, null, null, null, null, null, null, this);
    }
}
