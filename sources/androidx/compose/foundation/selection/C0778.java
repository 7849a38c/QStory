package androidx.compose.foundation.selection;

import androidx.compose.foundation.text.input.internal.C0860;
import kotlin.C5175;
import kotlinx.coroutines.flow.C5286;
import kotlinx.coroutines.flow.InterfaceC5293;
import p052.InterfaceC6539;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.foundation.selection.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0778 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ boolean f2248;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f2249;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2250;

    public /* synthetic */ C0778(InterfaceC6554 interfaceC6554, boolean z) {
        this.f2250 = 0;
        this.f2249 = interfaceC6554;
        this.f2248 = z;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        InterfaceC5293 interfaceC5293M1680;
        int i = this.f2250;
        C5175 c5175 = C5175.f14739;
        Object obj = this.f2249;
        boolean z = this.f2248;
        switch (i) {
            case 0:
                ((InterfaceC6554) obj).invoke(Boolean.valueOf(!z));
                break;
            case 1:
                C0860 c0860 = (C0860) obj;
                if (z && (interfaceC5293M1680 = c0860.m1680()) != null) {
                    ((C5286) interfaceC5293M1680).mo10305(c5175);
                }
                break;
            default:
                InterfaceC6539 interfaceC6539 = (InterfaceC6539) obj;
                if (z) {
                    interfaceC6539.invoke();
                }
                break;
        }
        return c5175;
    }

    public /* synthetic */ C0778(Object obj, int i, boolean z) {
        this.f2250 = i;
        this.f2248 = z;
        this.f2249 = obj;
    }
}
