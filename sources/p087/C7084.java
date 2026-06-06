package p087;

import java.util.Arrays;
import kotlin.jvm.internal.AbstractC4394;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7084 extends C7125 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final boolean f19008;

    public C7084(String str, InterfaceC7075 interfaceC7075) {
        super(str, interfaceC7075, 1);
        this.f19008 = true;
    }

    @Override // p087.C7125
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7084) {
            InterfaceC7187 interfaceC7187 = (InterfaceC7187) obj;
            if (this.f19075.equals(interfaceC7187.mo12356())) {
                C7084 c7084 = (C7084) obj;
                if (c7084.f19008 && Arrays.equals((InterfaceC7187[]) this.f19080.getValue(), (InterfaceC7187[]) c7084.f19080.getValue())) {
                    int iMo12354 = interfaceC7187.mo12354();
                    int i = this.f19073;
                    if (i == iMo12354) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (AbstractC4394.m8917(mo12357(i2).mo12356(), interfaceC7187.mo12357(i2).mo12356()) && AbstractC4394.m8917(mo12357(i2).getKind(), interfaceC7187.mo12357(i2).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p087.C7125
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // p091.InterfaceC7187
    public final boolean isInline() {
        return this.f19008;
    }
}
