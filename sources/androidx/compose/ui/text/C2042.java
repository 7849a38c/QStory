package androidx.compose.ui.text;

import kotlin.reflect.jvm.internal.impl.types.C4870;
import p052.InterfaceC6550;
import p116.C7337;
import p209.C7913;
import p209.C7920;
import p209.C7921;
import p253.AbstractC8186;

/* JADX INFO: renamed from: androidx.compose.ui.text.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2042 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f6043;

    public /* synthetic */ C2042(int i) {
        this.f6043 = i;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        C7337 c7337 = (C7337) obj;
        switch (this.f6043) {
            case 0:
                C2036 c2036 = (C2036) obj2;
                C2047 c2047 = c2036.f6007;
                C4870 c4870 = AbstractC2037.f6032;
                return AbstractC8186.m13669(AbstractC2037.m3749(c2047, c4870, c7337), AbstractC2037.m3749(c2036.f6006, c4870, c7337), AbstractC2037.m3749(c2036.f6005, c4870, c7337), AbstractC2037.m3749(c2036.f6004, c4870, c7337));
            case 1:
                C2055 c2055 = (C2055) obj2;
                Boolean boolValueOf = Boolean.valueOf(c2055.f6090);
                C4870 c48702 = AbstractC2037.f6019;
                return AbstractC8186.m13669(boolValueOf, AbstractC2037.m3749(new C2071(c2055.f6089), AbstractC2048.f6070, c7337));
            case 2:
                return Integer.valueOf(((C2071) obj2).f6133);
            case 3:
                return Integer.valueOf(((C7913) obj2).f21940);
            case 4:
                C7921 c7921 = (C7921) obj2;
                return AbstractC8186.m13669(AbstractC2037.m3749(new C7920(c7921.f21951), AbstractC2048.f6067, c7337), Boolean.valueOf(c7921.f21950));
            default:
                return Integer.valueOf(((C7920) obj2).f21947);
        }
    }
}
