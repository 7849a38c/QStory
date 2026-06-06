package com.materialkolor.dynamiccolor;

import androidx.profileinstaller.AbstractC2442;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class MaterialDynamicColors$allDynamicColors$13 extends FunctionReferenceImpl implements InterfaceC6539 {
    public MaterialDynamicColors$allDynamicColors$13(Object obj) {
        super(0, obj, C3795.class, "surfaceContainerLow", "surfaceContainerLow()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
    }

    @Override // p052.InterfaceC6539
    public final C3805 invoke() {
        C3804 c3804M4569 = AbstractC2442.m4569((C3795) this.receiver);
        c3804M4569.f11975 = "surface_container_low";
        c3804M4569.f11974 = new C3813(6);
        c3804M4569.f11973 = new C3813(7);
        c3804M4569.f11972 = true;
        c3804M4569.f11971 = new C3813(8);
        C3805 c3805M8147 = c3804M4569.m8147();
        C3804 c3804 = new C3804();
        c3804.f11975 = "surface_container_low";
        c3804.f11974 = new C3798(11);
        c3804.f11973 = new C3798(12);
        c3804.f11972 = true;
        return c3804.m8147().m8148().m8146(ColorSpec$SpecVersion.SPEC_2025, c3805M8147).m8147();
    }
}
