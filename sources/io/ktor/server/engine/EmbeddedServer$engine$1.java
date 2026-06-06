package io.ktor.server.engine;

import io.ktor.server.application.C4057;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class EmbeddedServer$engine$1 extends FunctionReferenceImpl implements InterfaceC6539 {
    public EmbeddedServer$engine$1(Object obj) {
        super(0, obj, C4101.class, "currentApplication", "currentApplication()Lio/ktor/server/application/Application;", 0);
    }

    @Override // p052.InterfaceC6539
    public final C4057 invoke() {
        return ((C4101) this.receiver).m8516();
    }
}
