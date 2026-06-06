package org.luckypray.dexkit;

import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6539;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final /* synthetic */ class DexKitCacheBridge$RecyclableBridge$getDirectInternalSingle$1 extends FunctionReferenceImpl implements InterfaceC6539 {
    public DexKitCacheBridge$RecyclableBridge$getDirectInternalSingle$1(Object obj) {
        super(0, obj, C5742.class, "ensureUsable", "ensureUsable()V", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m11053invoke() {
        if (((C5742) this.receiver).m11077().f25167.get()) {
            C5880.m11233("RecyclableBridge is destroyed");
        }
    }

    @Override // p052.InterfaceC6539
    public /* bridge */ /* synthetic */ Object invoke() {
        m11053invoke();
        return C5175.f14739;
    }
}
