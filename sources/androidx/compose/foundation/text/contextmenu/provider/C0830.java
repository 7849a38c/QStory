package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.foundation.C1087;
import androidx.compose.runtime.AbstractC1347;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1389;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.runtime.internal.C1242;
import kotlin.C5175;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6539;
import p052.InterfaceC6550;

/* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.provider.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0830 implements InterfaceC0834 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C1242 f2361;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C1087 f2360 = new C1087();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC1395 f2359 = AbstractC1367.m2465(null);

    public C0830(C1242 c1242) {
        this.f2361 = c1242;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m1637(final InterfaceC6539 interfaceC6539, InterfaceC1373 interfaceC1373, final int i) {
        final InterfaceC6539 interfaceC65392;
        C1324 c1324 = (C1324) interfaceC1373;
        c1324.m2381(723898654);
        int i2 = (c1324.m2350(this) ? 32 : 16) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (c1324.m2333(i2 & 1, (i2 & 19) != 18)) {
            C0831 c0831 = (C0831) ((AbstractC1347) this.f2359).getValue();
            if (c0831 == null) {
                C1389 c1389M2365 = c1324.m2365();
                if (c1389M2365 != null) {
                    c1389M2365.f4033 = new InterfaceC6550(this, interfaceC6539, i, i3) { // from class: androidx.compose.foundation.text.contextmenu.provider.飘花落叶言子楪世苏哲兰

                        /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                        public final /* synthetic */ C0830 f2364;

                        /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
                        public final /* synthetic */ InterfaceC6539 f2365;

                        /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
                        public final /* synthetic */ int f2366;

                        {
                            this.f2366 = i3;
                            this.f2364 = this;
                        }

                        @Override // p052.InterfaceC6550
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.f2366;
                            C5175 c5175 = C5175.f14739;
                            InterfaceC6539 interfaceC65393 = this.f2365;
                            C0830 c0830 = this.f2364;
                            InterfaceC1373 interfaceC13732 = (InterfaceC1373) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    c0830.m1637(interfaceC65393, interfaceC13732, AbstractC1367.m2460(7));
                                    break;
                                default:
                                    c0830.m1637(interfaceC65393, interfaceC13732, AbstractC1367.m2460(7));
                                    break;
                            }
                            return c5175;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC65392 = interfaceC6539;
            this.f2361.invoke(c0831, c0831.f2363, interfaceC65392, c1324, 384);
        } else {
            interfaceC65392 = interfaceC6539;
            c1324.m2329();
        }
        C1389 c1389M23652 = c1324.m2365();
        if (c1389M23652 != null) {
            c1389M23652.f4033 = new InterfaceC6550(this, interfaceC65392, i, i4) { // from class: androidx.compose.foundation.text.contextmenu.provider.飘花落叶言子楪世苏哲兰

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C0830 f2364;

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
                public final /* synthetic */ InterfaceC6539 f2365;

                /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
                public final /* synthetic */ int f2366;

                {
                    this.f2366 = i4;
                    this.f2364 = this;
                }

                @Override // p052.InterfaceC6550
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.f2366;
                    C5175 c5175 = C5175.f14739;
                    InterfaceC6539 interfaceC65393 = this.f2365;
                    C0830 c0830 = this.f2364;
                    InterfaceC1373 interfaceC13732 = (InterfaceC1373) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            c0830.m1637(interfaceC65393, interfaceC13732, AbstractC1367.m2460(7));
                            break;
                        default:
                            c0830.m1637(interfaceC65393, interfaceC13732, AbstractC1367.m2460(7));
                            break;
                    }
                    return c5175;
                }
            };
        }
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.InterfaceC0834
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo1626(InterfaceC0827 interfaceC0827, SuspendLambda suspendLambda) {
        Object objM1991 = C1087.m1991(this.f2360, new BasicTextContextMenuProvider$showTextContextMenu$2(this, new C0831(interfaceC0827), null), suspendLambda);
        return objM1991 == CoroutineSingletons.COROUTINE_SUSPENDED ? objM1991 : C5175.f14739;
    }
}
