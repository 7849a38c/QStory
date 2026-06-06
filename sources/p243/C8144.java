package p243;

import io.ktor.util.date.Month;
import io.ktor.util.date.WeekDay;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7068;
import p087.C7079;
import p087.C7125;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言楪兰哲世苏子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8144 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8144 f22473;

    static {
        C8144 c8144 = new C8144();
        f22473 = c8144;
        C7125 c7125 = new C7125("io.ktor.util.date.GMTDate", c8144, 9);
        c7125.m12383("seconds", false);
        c7125.m12383("minutes", false);
        c7125.m12383("hours", false);
        c7125.m12383("dayOfWeek", false);
        c7125.m12383("dayOfMonth", false);
        c7125.m12383("dayOfYear", false);
        c7125.m12383("month", false);
        c7125.m12383("year", false);
        c7125.m12383("timestamp", false);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC7180[] interfaceC7180Arr = C8142.f22463;
        InterfaceC7180 interfaceC7180 = interfaceC7180Arr[3];
        InterfaceC7180 interfaceC71802 = interfaceC7180Arr[6];
        C7079 c7079 = C7079.f19001;
        return new InterfaceC7180[]{c7079, c7079, c7079, interfaceC7180, c7079, c7079, interfaceC71802, c7079, C7068.f18980};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC7180[] interfaceC7180Arr = C8142.f22463;
        interfaceC7185Mo6876.getClass();
        Object obj = null;
        int i = 0;
        int iMo6872 = 0;
        int iMo68722 = 0;
        int iMo68723 = 0;
        int iMo68724 = 0;
        int iMo68725 = 0;
        int iMo68726 = 0;
        WeekDay weekDay = null;
        long jMo6886 = 0;
        boolean z = true;
        Month month = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            switch (iMo10672) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 0);
                    i |= 1;
                    break;
                case 1:
                    iMo68722 = interfaceC7185Mo6876.mo6872(interfaceC7187, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo68723 = interfaceC7185Mo6876.mo6872(interfaceC7187, 2);
                    i |= 4;
                    break;
                case 3:
                    weekDay = (WeekDay) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, interfaceC7180Arr[3], weekDay);
                    i |= 8;
                    break;
                case 4:
                    iMo68724 = interfaceC7185Mo6876.mo6872(interfaceC7187, 4);
                    i |= 16;
                    break;
                case 5:
                    iMo68725 = interfaceC7185Mo6876.mo6872(interfaceC7187, 5);
                    i |= 32;
                    break;
                case 6:
                    month = (Month) interfaceC7185Mo6876.mo6874(interfaceC7187, 6, interfaceC7180Arr[6], month);
                    i |= 64;
                    break;
                case 7:
                    iMo68726 = interfaceC7185Mo6876.mo6872(interfaceC7187, 7);
                    i |= 128;
                    continue;
                case 8:
                    jMo6886 = interfaceC7185Mo6876.mo6886(interfaceC7187, 8);
                    i |= 256;
                    continue;
                default:
                    C6335.m11893(iMo10672);
                    return obj;
            }
            obj = null;
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C8142(i, iMo6872, iMo68722, iMo68723, weekDay, iMo68724, iMo68725, month, iMo68726, jMo6886);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C8142 c8142 = (C8142) obj;
        c8142.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC7180[] interfaceC7180Arr = C8142.f22463;
        interfaceC7184Mo6800.mo6805(0, c8142.f22472, interfaceC7187);
        interfaceC7184Mo6800.mo6805(1, c8142.f22470, interfaceC7187);
        interfaceC7184Mo6800.mo6805(2, c8142.f22471, interfaceC7187);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 3, interfaceC7180Arr[3], c8142.f22465);
        interfaceC7184Mo6800.mo6805(4, c8142.f22464, interfaceC7187);
        interfaceC7184Mo6800.mo6805(5, c8142.f22468, interfaceC7187);
        interfaceC7184Mo6800.mo6791(interfaceC7187, 6, interfaceC7180Arr[6], c8142.f22469);
        interfaceC7184Mo6800.mo6805(7, c8142.f22466, interfaceC7187);
        interfaceC7184Mo6800.mo6796(interfaceC7187, 8, c8142.f22467);
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
