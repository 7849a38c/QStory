package com.materialkolor.dynamiccolor;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class MaterialDynamicColors$allDynamicColors$56 extends FunctionReferenceImpl implements InterfaceC6539 {
    public MaterialDynamicColors$allDynamicColors$56(Object obj) {
        super(0, obj, C3795.class, "controlActivated", "controlActivated()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
    }

    @Override // p052.InterfaceC6539
    public final C3805 invoke() {
        ((C3795) this.receiver).getClass();
        C3804 c3804M8148 = C3795.f11957.mo8180().m8148();
        c3804M8148.f11975 = "control_activated";
        C3805 c3805M8147 = c3804M8148.m8147();
        C3804 c3804 = new C3804();
        c3804.f11975 = "control_activated";
        c3804.f11974 = new C3799(4);
        c3804.f11973 = new C3799(15);
        c3804.f11972 = true;
        return c3804.m8147().m8148().m8146(ColorSpec$SpecVersion.SPEC_2025, c3805M8147).m8147();
    }
}
