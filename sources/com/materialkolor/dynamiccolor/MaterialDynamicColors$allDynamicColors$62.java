package com.materialkolor.dynamiccolor;

import androidx.profileinstaller.AbstractC2442;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class MaterialDynamicColors$allDynamicColors$62 extends FunctionReferenceImpl implements InterfaceC6539 {
    public MaterialDynamicColors$allDynamicColors$62(Object obj) {
        super(0, obj, C3795.class, "textSecondaryAndTertiaryInverseDisabled", "textSecondaryAndTertiaryInverseDisabled()Lcom/materialkolor/dynamiccolor/DynamicColor;", 0);
    }

    @Override // p052.InterfaceC6539
    public final C3805 invoke() {
        C3804 c3804M4569 = AbstractC2442.m4569((C3795) this.receiver);
        c3804M4569.f11975 = "text_secondary_and_tertiary_inverse_disabled";
        c3804M4569.f11974 = new C3796(11);
        c3804M4569.f11973 = new C3796(12);
        return c3804M4569.m8147();
    }
}
