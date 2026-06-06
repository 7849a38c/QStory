package kotlin.reflect.jvm.internal;

import p046.C6478;
import p052.InterfaceC6539;
import p053.AbstractC6557;
import p066.AbstractC6872;
import p079.C6987;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C4951 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final AbstractC4962 f14322;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f14323;

    public /* synthetic */ C4951(AbstractC4962 abstractC4962, int i) {
        this.f14323 = i;
        this.f14322 = abstractC4962;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f14323;
        AbstractC4962 abstractC4962 = this.f14322;
        switch (i) {
            case 0:
                C6987 getter = abstractC4962.mo9952().mo9945().getGetter();
                if (getter != null) {
                    return getter;
                }
                C6987 c6987M12096 = AbstractC6872.m12096(abstractC4962.mo9952().mo9945(), C6478.f17771);
                c6987M12096.m12288(abstractC4962.mo9952().mo9945().getType());
                return c6987M12096;
            default:
                return AbstractC6557.m12023(abstractC4962, true);
        }
    }
}
