package p073;

import kotlin.C5175;
import kotlin.reflect.jvm.internal.impl.resolve.ReturnValueStatus;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C6939 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f18525;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f18526;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18527;

    public /* synthetic */ C6939(int i, String str, String str2) {
        this.f18527 = i;
        this.f18525 = str;
        this.f18526 = str2;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f18527;
        C5175 c5175 = C5175.f14739;
        String str = this.f18526;
        String str2 = this.f18525;
        C6929 c6929 = (C6929) obj;
        switch (i) {
            case 0:
                c6929.getClass();
                C6921 c6921 = AbstractC6937.f18519;
                c6929.m12203(str2, c6921);
                C6921 c69212 = AbstractC6937.f18520;
                c6929.m12203(str, c6921, c6921, c69212, c69212);
                c6929.m12202(str2, c69212);
                break;
            case 1:
                c6929.getClass();
                C6921 c69213 = AbstractC6937.f18519;
                c6929.m12203(str2, c69213);
                c6929.m12203(str, c69213, c69213, c69213);
                c6929.m12202(str2, c69213);
                break;
            case 2:
                c6929.getClass();
                C6921 c69214 = AbstractC6937.f18519;
                c6929.m12203(str2, c69214);
                C6921 c69215 = AbstractC6937.f18518;
                C6921 c69216 = AbstractC6937.f18520;
                c6929.m12203(str, c69214, c69214, c69215, c69216);
                c6929.m12202(str2, c69216);
                break;
            case 3:
                c6929.getClass();
                C6921 c69217 = AbstractC6937.f18519;
                c6929.m12203(str2, c69217);
                C6921 c69218 = AbstractC6937.f18518;
                c6929.m12203(str2, c69218);
                C6921 c69219 = AbstractC6937.f18520;
                c6929.m12203(str, c69217, c69218, c69218, c69219);
                c6929.m12202(str2, c69219);
                break;
            case 4:
                c6929.getClass();
                C6921 c692110 = AbstractC6937.f18518;
                c6929.m12203(str2, c692110);
                c6929.m12202(str, AbstractC6937.f18519, c692110);
                ReturnValueStatus returnValueStatus = ReturnValueStatus.MustUse;
                break;
            default:
                c6929.getClass();
                c6929.m12203(str2, AbstractC6937.f18520);
                c6929.m12202(str, AbstractC6937.f18519, AbstractC6937.f18518);
                ReturnValueStatus returnValueStatus2 = ReturnValueStatus.MustUse;
                break;
        }
        return c5175;
    }
}
