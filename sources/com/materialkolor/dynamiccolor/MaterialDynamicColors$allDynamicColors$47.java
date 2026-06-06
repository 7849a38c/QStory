package com.materialkolor.dynamiccolor;

import androidx.profileinstaller.AbstractC2442;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class MaterialDynamicColors$allDynamicColors$47 extends FunctionReferenceImpl implements InterfaceC6539 {
    public MaterialDynamicColors$allDynamicColors$47(Object obj) {
        super(0, obj, C3795.class, "onPrimaryFixedVariant", "onPrimaryFixedVariant()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
    }

    @Override // p052.InterfaceC6539
    public final C3805 invoke() {
        C3804 c3804M4569 = AbstractC2442.m4569((C3795) this.receiver);
        c3804M4569.f11975 = "on_primary_fixed_variant";
        c3804M4569.f11974 = new C3814(26);
        c3804M4569.f11970 = new C3814(27);
        c3804M4569.f11976 = new C3814(28);
        C3805 c3805M8147 = c3804M4569.m8147();
        C3804 c3804 = new C3804();
        c3804.f11975 = "on_primary_fixed_variant";
        c3804.f11974 = new C3799(29);
        c3804.f11973 = new C3798(0);
        c3804.f11970 = new C3798(1);
        c3804.f11977 = new C3798(2);
        c3804.f11976 = new C3798(3);
        return c3804.m8147().m8148().m8146(ColorSpec$SpecVersion.SPEC_2025, c3805M8147).m8147();
    }
}
