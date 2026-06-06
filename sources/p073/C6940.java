package p073;

import kotlin.C5175;
import kotlin.reflect.jvm.internal.impl.resolve.ReturnValueStatus;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C6940 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f18528;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18529;

    public /* synthetic */ C6940(String str, int i) {
        this.f18529 = i;
        this.f18528 = str;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f18529;
        C5175 c5175 = C5175.f14739;
        String str = this.f18528;
        C6929 c6929 = (C6929) obj;
        switch (i) {
            case 0:
                c6929.getClass();
                c6929.m12202(str, AbstractC6937.f18519);
                break;
            case 1:
                c6929.getClass();
                C6921 c6921 = AbstractC6937.f18519;
                c6929.m12202(str, c6921, c6921);
                ReturnValueStatus returnValueStatus = ReturnValueStatus.MustUse;
                break;
            case 2:
                c6929.getClass();
                C6921 c69212 = AbstractC6937.f18519;
                c6929.m12203(str, c69212, c69212);
                break;
            case 3:
                c6929.getClass();
                c6929.m12203(str, AbstractC6937.f18519);
                break;
            case 4:
                c6929.getClass();
                c6929.m12203(str, AbstractC6937.f18519);
                break;
            case 5:
                c6929.getClass();
                c6929.m12202(str, AbstractC6937.f18519);
                break;
            default:
                c6929.getClass();
                c6929.m12202(str, AbstractC6937.f18519);
                break;
        }
        return c5175;
    }
}
