package androidx.compose.animation.core;

import androidx.compose.foundation.layout.C0622;
import androidx.compose.runtime.AbstractC1347;
import kotlin.C5175;
import kotlin.InterfaceC5167;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.animation.core.飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0373 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC5167 f1272;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f1273;

    public /* synthetic */ C0373(InterfaceC5167 interfaceC5167, int i) {
        this.f1273 = i;
        this.f1272 = interfaceC5167;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f1273;
        InterfaceC5167 interfaceC5167 = this.f1272;
        switch (i) {
            case 0:
                C0345 c0345 = (C0345) obj;
                ((C0622) interfaceC5167).invoke(((AbstractC1347) c0345.f1183).getValue(), Float.valueOf(((C0347) c0345.f1182).f1193));
                return C5175.f14739;
            default:
                Long l = (Long) obj;
                l.getClass();
                return ((InterfaceC6554) interfaceC5167).invoke(l);
        }
    }
}
