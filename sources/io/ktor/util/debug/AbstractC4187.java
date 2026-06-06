package io.ktor.util.debug;

import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.AbstractC5398;
import p052.InterfaceC6554;
import p246.C8149;
import p246.C8151;

/* JADX INFO: renamed from: io.ktor.util.debug.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4187 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Object m8565(InterfaceC6554 interfaceC6554, ContinuationImpl continuationImpl) {
        return !AbstractC4186.m8564() ? interfaceC6554.invoke(continuationImpl) : AbstractC5398.m10466(continuationImpl.getContext().plus(new C8149()), new ContextUtilsKt$initContextInDebugMode$2(interfaceC6554, null), continuationImpl);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final Object m8566(String str, InterfaceC6554 interfaceC6554, InterfaceC4356 interfaceC4356) {
        return !AbstractC4186.m8564() ? interfaceC6554.invoke(interfaceC4356) : AbstractC5398.m10466(interfaceC4356.getContext().plus(new C8151(str)), new ContextUtilsKt$addToContextInDebugMode$2(interfaceC6554, null), interfaceC4356);
    }
}
