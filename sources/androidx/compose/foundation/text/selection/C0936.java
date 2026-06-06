package androidx.compose.foundation.text.selection;

import android.os.Build;
import androidx.compose.foundation.AbstractC1075;
import androidx.compose.foundation.C1045;
import androidx.compose.foundation.C1079;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.ui.C2125;
import kotlin.C5175;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p121.InterfaceC7388;
import p205.C7898;
import p205.C7901;
import p205.InterfaceC7891;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0936 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f2649;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f2650;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2651;

    public /* synthetic */ C0936(Object obj, int i, Object obj2) {
        this.f2651 = i;
        this.f2649 = obj;
        this.f2650 = obj2;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f2651;
        C5175 c5175 = C5175.f14739;
        Object obj2 = this.f2650;
        Object obj3 = this.f2649;
        switch (i) {
            case 0:
                InterfaceC7891 interfaceC7891 = (InterfaceC7891) obj3;
                C7898 c7898 = (C7898) obj;
                ((InterfaceC1395) obj2).setValue(new C7901((((long) interfaceC7891.mo1333(C7898.m13313(c7898.f21873))) & 4294967295L) | (((long) interfaceC7891.mo1333(C7898.m13312(c7898.f21873))) << 32)));
                return c5175;
            case 1:
                C0914 c0914 = new C0914((InterfaceC6539) obj, 3);
                C0936 c0936 = new C0936((InterfaceC7891) obj3, 0, (InterfaceC1395) obj2);
                if (AbstractC1075.m1983()) {
                    return AbstractC1075.m1983() ? new C1079(c0914, c0936, Build.VERSION.SDK_INT == 28 ? C1045.f3084 : C1045.f3083) : C2125.f6275;
                }
                C5880.m11227("Magnifier is only supported on API level 28 and higher.");
                return null;
            default:
                InterfaceC6539 interfaceC6539 = (InterfaceC6539) obj2;
                InterfaceC7388 interfaceC7388 = (InterfaceC7388) obj;
                ((InterfaceC6539) obj3).invoke();
                if (interfaceC6539 != null ? ((Boolean) interfaceC6539.invoke()).booleanValue() : true) {
                    interfaceC7388.close();
                }
                return c5175;
        }
    }
}
