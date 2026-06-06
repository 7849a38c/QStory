package androidx.compose.foundation.text;

import io.ktor.util.C4210;
import kotlin.C5175;
import p052.InterfaceC6539;
import p176.AbstractC7736;

/* JADX INFO: renamed from: androidx.compose.foundation.text.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0947 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C0949 f2694;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2695;

    public /* synthetic */ C0947(C0949 c0949, int i) {
        this.f2695 = i;
        this.f2694 = c0949;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f2695;
        C5175 c5175 = C5175.f14739;
        C0949 c0949 = this.f2694;
        switch (i) {
            case 0:
                if (c0949.f2700 == null) {
                    AbstractC7736.m13055("Font resolution state is not set.");
                    C4210.m8612();
                }
                break;
            default:
                if (c0949.f2700 == null) {
                    AbstractC7736.m13055("Font resolution state is not set.");
                    C4210.m8612();
                }
                break;
        }
        return null;
    }
}
