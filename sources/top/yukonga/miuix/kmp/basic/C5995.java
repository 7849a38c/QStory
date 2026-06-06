package top.yukonga.miuix.kmp.basic;

import androidx.compose.runtime.C1358;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5995 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16378;

    public /* synthetic */ C5995(int i) {
        this.f16378 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        switch (this.f16378) {
            case 0:
                return Double.valueOf(null.m11320());
            case 1:
                return NavigationBarDisplayMode.IconAndText;
            case 2:
                return FloatingNavigationBarDisplayMode.IconOnly;
            case 3:
                return NavigationRailDisplayMode.IconAndText;
            case 4:
                C1358 c1358 = AbstractC6009.f16430;
                return null;
            case 5:
                return Boolean.TRUE;
            default:
                return new C6025(-3.4028235E38f, 0.0f, 0.0f);
        }
    }
}
