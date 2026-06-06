package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.AbstractC4876;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.C4871;
import kotlin.reflect.jvm.internal.impl.types.C4918;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p097.InterfaceC7215;
import p097.InterfaceC7216;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.checker.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4853 extends AbstractC4876 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C4918 f14130;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC4852 f14131;

    public C4853(InterfaceC4852 interfaceC4852, C4918 c4918) {
        this.f14131 = interfaceC4852;
        this.f14130 = c4918;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC4892
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final InterfaceC7215 mo9607(C4871 c4871, InterfaceC7216 interfaceC7216) {
        c4871.getClass();
        interfaceC7216.getClass();
        InterfaceC4852 interfaceC4852 = this.f14131;
        AbstractC4877 abstractC4877Mo9601 = interfaceC4852.mo9601(this.f14130.m9867((AbstractC4881) interfaceC4852.mo9615(interfaceC7216), Variance.INVARIANT));
        abstractC4877Mo9601.getClass();
        return abstractC4877Mo9601;
    }
}
