package top.yukonga.miuix.kmp.basic;

import androidx.compose.runtime.AbstractC1346;
import androidx.compose.runtime.InterfaceC1333;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.runtime.InterfaceC1398;
import kotlin.C5175;
import p052.InterfaceC6539;
import p053.AbstractC6557;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6011 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f16433;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16434;

    public /* synthetic */ C6011(Object obj, int i) {
        this.f16434 = i;
        this.f16433 = obj;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        C6025 c6025;
        int i = this.f16434;
        Object obj = this.f16433;
        switch (i) {
            case 0:
                return Integer.valueOf(NumberPickerKt$NumberPicker$5$1.invokeSuspend$lambda$0((InterfaceC1333) obj));
            case 1:
                InterfaceC6539 interfaceC6539 = (InterfaceC6539) ((InterfaceC1395) obj).getValue();
                if (interfaceC6539 != null) {
                    interfaceC6539.invoke();
                }
                return C5175.f14739;
            case 2:
                float fM2422 = ((AbstractC1346) ((InterfaceC1398) obj)).m2422();
                return Float.valueOf(fM2422 >= 0.0f ? fM2422 : 0.0f);
            default:
                C6017 c6017 = ((C6026) obj).f16475;
                if (c6017 != null && (c6025 = c6017.f16447) != null) {
                    fM11335 = c6025.m11335();
                }
                return Integer.valueOf(Float.isNaN(fM11335) ? 0 : AbstractC6557.m12007(fM11335));
        }
    }
}
