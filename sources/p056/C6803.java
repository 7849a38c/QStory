package p056;

import io.modelcontextprotocol.kotlin.sdk.LoggingLevel;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.InterfaceC5183;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p088.C7146;
import p088.C7148;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪子世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6803 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6803 f18250;

    static {
        C6803 c6803 = new C6803();
        f18250 = c6803;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.LoggingMessageNotification", c6803, 5);
        c7125.m12383("level", false);
        c7125.m12383("logger", true);
        c7125.m12383("data", true);
        c7125.m12383("_meta", true);
        c7125.m12383("method", true);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        C7146 c7146 = C7146.f19116;
        return new InterfaceC7180[]{C6818.f18263[0].getValue(), C8672.m14353(C7131.f19093), c7146, c7146, C6788.f18236};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6818.f18263;
        interfaceC7185Mo6876.getClass();
        boolean z = true;
        int i = 0;
        LoggingLevel loggingLevel = null;
        String str = null;
        C7148 c7148 = null;
        C7148 c71482 = null;
        InterfaceC6812 interfaceC6812 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            if (iMo10672 == -1) {
                z = false;
            } else if (iMo10672 == 0) {
                loggingLevel = (LoggingLevel) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, (InterfaceC7180) interfaceC5183Arr[0].getValue(), loggingLevel);
                i |= 1;
            } else if (iMo10672 == 1) {
                str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C7131.f19093, str);
                i |= 2;
            } else if (iMo10672 == 2) {
                c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, C7146.f19116, c7148);
                i |= 4;
            } else if (iMo10672 == 3) {
                c71482 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 3, C7146.f19116, c71482);
                i |= 8;
            } else {
                if (iMo10672 != 4) {
                    C6335.m11893(iMo10672);
                    return null;
                }
                interfaceC6812 = (InterfaceC6812) interfaceC7185Mo6876.mo6874(interfaceC7187, 4, C6788.f18236, interfaceC6812);
                i |= 16;
            }
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6818(i, loggingLevel, str, c7148, c71482, interfaceC6812);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6818 c6818 = (C6818) obj;
        c6818.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC7180 interfaceC7180 = (InterfaceC7180) C6818.f18263[0].getValue();
        LoggingLevel loggingLevel = c6818.f18268;
        InterfaceC6812 interfaceC6812 = c6818.f18264;
        C7148 c7148 = c6818.f18265;
        C7148 c71482 = c6818.f18266;
        String str = c6818.f18267;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, interfaceC7180, loggingLevel);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || str != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C7131.f19093, str);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c71482, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 2, C7146.f19116, c71482);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 3, C7146.f19116, c7148);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6812 != Method$Defined.NotificationsMessage) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 4, C6788.f18236, interfaceC6812);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
