package p056;

import kotlin.InterfaceC5183;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p088.AbstractC7172;
import p088.C7167;
import p089.InterfaceC7180;
import p090.InterfaceC7183;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子哲苏楪世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6677 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6677 f18094;

    static {
        C6677 c6677 = new C6677();
        f18094 = c6677;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.JSONRPCRequest", c6677, 4);
        c7125.m12383("id", true);
        c7125.m12383("method", false);
        c7125.m12383("params", true);
        c7125.m12383("jsonrpc", true);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7131 c7131 = C7131.f19093;
        return new InterfaceC7180[]{C6674.f18084[0].getValue(), c7131, C7167.f19143, c7131};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6674.f18084;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        InterfaceC6832 interfaceC6832 = null;
        String strMo6878 = null;
        AbstractC7172 abstractC7172 = null;
        String strMo68782 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                interfaceC6832 = (InterfaceC6832) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, (InterfaceC7180) interfaceC5183Arr[0].getValue(), interfaceC6832);
                i |= 1;
            } else if (iMo10672 == 1) {
                strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                i |= 2;
            } else if (iMo10672 == 2) {
                abstractC7172 = (AbstractC7172) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C7167.f19143, abstractC7172);
                i |= 4;
            } else {
                if (iMo10672 != 3) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                strMo68782 = interfaceC7185Mo6876.mo6878(interfaceC7187, 3);
                i |= 8;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6674(i, interfaceC6832, strMo6878, abstractC7172, strMo68782);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
    @Override // p089.InterfaceC7180
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(p090.InterfaceC7182 r7, java.lang.Object r8) {
        /*
            r6 = this;
            飘花落叶言世子楪兰苏哲.飘花落叶言子哲苏世楪兰 r8 = (p056.C6674) r8
            r8.getClass()
            飘花落叶言世子楪兰苏哲.飘花落叶言楪苏兰哲子世 r6 = r8.f18088
            飘花落叶言世苏兰楪子哲.飘花落叶言子楪世兰苏哲 r0 = p056.C6677.descriptor
            飘花落叶言世苏兰楪哲子.飘花落叶言子楪世苏兰哲 r7 = r7.mo6800(r0)
            kotlin.飘花落叶言子楪苏世哲兰[] r1 = p056.C6674.f18084
            boolean r2 = r7.mo10671(r0)
            if (r2 == 0) goto L16
            goto L2c
        L16:
            飘花落叶言世子楪兰苏哲.飘花落叶言楪苏兰子世哲 r2 = new 飘花落叶言世子楪兰苏哲.飘花落叶言楪苏兰子世哲
            java.util.concurrent.atomic.AtomicLong r3 = p056.AbstractC6600.f17982
            r3.getClass()
            r4 = 1
            long r3 = r3.addAndGet(r4)
            r2.<init>(r3)
            boolean r2 = kotlin.jvm.internal.AbstractC4394.m8917(r6, r2)
            if (r2 != 0) goto L38
        L2c:
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r1 = r1.getValue()
            飘花落叶言世苏兰子楪哲.飘花落叶言子楪世苏哲兰 r1 = (p089.InterfaceC7180) r1
            r7.mo6791(r0, r2, r1, r6)
        L38:
            java.lang.String r6 = r8.f18087
            java.lang.String r1 = r8.f18085
            飘花落叶言世苏兰哲楪子.飘花落叶言子楪苏兰哲世 r8 = r8.f18086
            r2 = 1
            r7.mo6814(r0, r2, r6)
            boolean r6 = r7.mo10671(r0)
            if (r6 == 0) goto L49
            goto L51
        L49:
            飘花落叶言世苏兰哲楪子.飘花落叶言子世楪苏兰哲 r6 = p056.AbstractC6598.f17980
            boolean r6 = kotlin.jvm.internal.AbstractC4394.m8917(r8, r6)
            if (r6 != 0) goto L57
        L51:
            飘花落叶言世苏兰哲楪子.飘花落叶言子楪哲苏世兰 r6 = p088.C7167.f19143
            r2 = 2
            r7.mo6791(r0, r2, r6, r8)
        L57:
            boolean r6 = r7.mo10671(r0)
            if (r6 == 0) goto L5e
            goto L66
        L5e:
            java.lang.String r6 = "2.0"
            boolean r6 = kotlin.jvm.internal.AbstractC4394.m8917(r1, r6)
            if (r6 != 0) goto L6a
        L66:
            r6 = 3
            r7.mo6814(r0, r6, r1)
        L6a:
            r7.mo6801(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p056.C6677.serialize(飘花落叶言世苏兰楪哲子.飘花落叶言子楪世哲兰苏, java.lang.Object):void");
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
