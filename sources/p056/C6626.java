package p056;

import io.modelcontextprotocol.kotlin.sdk.CreateMessageRequest$IncludeContext;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import java.util.List;
import kotlin.InterfaceC5183;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7079;
import p087.C7102;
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

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6626 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6626 f18020;

    static {
        C6626 c6626 = new C6626();
        f18020 = c6626;
        C7125 c7125 = new C7125("io.modelcontextprotocol.kotlin.sdk.CreateMessageRequest", c6626, 10);
        c7125.m12383("messages", false);
        c7125.m12383("systemPrompt", false);
        c7125.m12383("includeContext", false);
        c7125.m12383("temperature", false);
        c7125.m12383("maxTokens", false);
        c7125.m12383("stopSequences", false);
        c7125.m12383("metadata", true);
        c7125.m12383("modelPreferences", false);
        c7125.m12383("_meta", true);
        c7125.m12383("method", true);
        descriptor = c7125;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC5183[] interfaceC5183Arr = C6615.f18000;
        C7146 c7146 = C7146.f19116;
        return new InterfaceC7180[]{interfaceC5183Arr[0].getValue(), C8672.m14353(C7131.f19093), C8672.m14353((InterfaceC7180) interfaceC5183Arr[2].getValue()), C8672.m14353(C7102.f19037), C7079.f19001, C8672.m14353((InterfaceC7180) interfaceC5183Arr[5].getValue()), c7146, C8672.m14353(C6813.f18260), c7146, C6788.f18236};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC5183[] interfaceC5183Arr;
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr2 = C6615.f18000;
        interfaceC7185Mo6876.getClass();
        InterfaceC6812 interfaceC6812 = null;
        C7148 c7148 = null;
        boolean z = true;
        C6806 c6806 = null;
        int i = 0;
        List list = null;
        String str = null;
        CreateMessageRequest$IncludeContext createMessageRequest$IncludeContext = null;
        Double d = null;
        int iMo6872 = 0;
        List list2 = null;
        C7148 c71482 = null;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            switch (iMo10672) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    list = (List) interfaceC7185Mo6876.mo6874(interfaceC7187, 0, (InterfaceC7180) interfaceC5183Arr[0].getValue(), list);
                    i |= 1;
                    break;
                case 1:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 1, C7131.f19093, str);
                    i |= 2;
                    break;
                case 2:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    createMessageRequest$IncludeContext = (CreateMessageRequest$IncludeContext) interfaceC7185Mo6876.mo6875(interfaceC7187, 2, (InterfaceC7180) interfaceC5183Arr[2].getValue(), createMessageRequest$IncludeContext);
                    i |= 4;
                    break;
                case 3:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    d = (Double) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C7102.f19037, d);
                    i |= 8;
                    break;
                case 4:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    iMo6872 = interfaceC7185Mo6876.mo6872(interfaceC7187, 4);
                    i |= 16;
                    break;
                case 5:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    list2 = (List) interfaceC7185Mo6876.mo6875(interfaceC7187, 5, (InterfaceC7180) interfaceC5183Arr[5].getValue(), list2);
                    i |= 32;
                    break;
                case 6:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    c71482 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 6, C7146.f19116, c71482);
                    i |= 64;
                    break;
                case 7:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    c6806 = (C6806) interfaceC7185Mo6876.mo6875(interfaceC7187, 7, C6813.f18260, c6806);
                    i |= 128;
                    break;
                case 8:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    c7148 = (C7148) interfaceC7185Mo6876.mo6874(interfaceC7187, 8, C7146.f19116, c7148);
                    i |= 256;
                    break;
                case 9:
                    interfaceC5183Arr = interfaceC5183Arr2;
                    interfaceC6812 = (InterfaceC6812) interfaceC7185Mo6876.mo6874(interfaceC7187, 9, C6788.f18236, interfaceC6812);
                    i |= 512;
                    break;
                default:
                    C6335.m11893(iMo10672);
                    return null;
            }
            interfaceC5183Arr2 = interfaceC5183Arr;
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C6615(i, list, str, createMessageRequest$IncludeContext, d, iMo6872, list2, c71482, c6806, c7148, interfaceC6812);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C6615 c6615 = (C6615) obj;
        c6615.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC5183[] interfaceC5183Arr = C6615.f18000;
        InterfaceC7180 interfaceC7180 = (InterfaceC7180) interfaceC5183Arr[0].getValue();
        List list = c6615.f18006;
        InterfaceC6812 interfaceC6812 = c6615.f18010;
        C7148 c7148 = c6615.f18009;
        C7148 c71482 = c6615.f18008;
        interfaceC7184Mo6800.mo6791(interfaceC7187, 0, interfaceC7180, list);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 1, C7131.f19093, c6615.f18005);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 2, (InterfaceC7180) interfaceC5183Arr[2].getValue(), c6615.f18004);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 3, C7102.f19037, c6615.f18003);
        interfaceC7184Mo6800.mo6805(4, c6615.f18002, interfaceC7187);
        interfaceC7184Mo6800.mo6807(interfaceC7187, 5, (InterfaceC7180) interfaceC5183Arr[5].getValue(), c6615.f18001);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c71482, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 6, C7146.f19116, c71482);
        }
        interfaceC7184Mo6800.mo6807(interfaceC7187, 7, C6813.f18260, c6615.f18007);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(c7148, AbstractC6598.f17980)) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 8, C7146.f19116, c7148);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || interfaceC6812 != Method$Defined.SamplingCreateMessage) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 9, C6788.f18236, interfaceC6812);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
