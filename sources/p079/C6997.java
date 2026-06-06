package p079;

import androidx.compose.foundation.text.C1012;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4916;
import kotlin.reflect.jvm.internal.impl.types.C4873;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC4872;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p052.InterfaceC6539;
import p098.C7235;
import p098.C7236;
import p101.C7260;
import p101.InterfaceC7250;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6997 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6996 f18763;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18764;

    public /* synthetic */ C6997(AbstractC6996 abstractC6996, int i) {
        this.f18764 = i;
        this.f18763 = abstractC6996;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f18764;
        AbstractC6996 abstractC6996 = this.f18763;
        switch (i) {
            case 0:
                InterfaceC7250 interfaceC7250Mo9224 = abstractC6996.mo9224();
                C1012 c1012 = new C1012(this, 24);
                C7235 c7235 = AbstractC4916.f14243;
                if (C7236.m12441(abstractC6996)) {
                    return C7236.m12444(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, abstractC6996.toString());
                }
                InterfaceC4872 interfaceC4872Mo9011 = abstractC6996.mo9011();
                if (interfaceC4872Mo9011 == null) {
                    AbstractC4916.m9854(12);
                    throw null;
                }
                if (interfaceC7250Mo9224 == null) {
                    AbstractC4916.m9854(13);
                    throw null;
                }
                List listM9851 = AbstractC4916.m9851(interfaceC4872Mo9011.getParameters());
                C4873.f14171.getClass();
                return AbstractC4892.m9822(C4873.f14172, interfaceC4872Mo9011, listM9851, false, interfaceC7250Mo9224, c1012);
            case 1:
                return new C7260(abstractC6996.mo9224());
            default:
                return new C7002(abstractC6996);
        }
    }
}
