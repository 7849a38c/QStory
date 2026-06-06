package p236;

import io.ktor.http.CookieEncoding;
import java.util.Map;
import kotlin.collections.AbstractC4338;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p087.AbstractC7140;
import p087.C7079;
import p087.C7096;
import p087.C7125;
import p087.C7131;
import p087.InterfaceC7075;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;
import p243.C8142;
import p243.C8144;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8119 implements InterfaceC7075 {
    private static final InterfaceC7187 descriptor;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8119 f22423;

    static {
        C8119 c8119 = new C8119();
        f22423 = c8119;
        C7125 c7125 = new C7125("io.ktor.http.Cookie", c8119, 10);
        c7125.m12383("name", false);
        c7125.m12383("value", false);
        c7125.m12383("encoding", true);
        c7125.m12383("maxAge", true);
        c7125.m12383("expires", true);
        c7125.m12383("domain", true);
        c7125.m12383("path", true);
        c7125.m12383("secure", true);
        c7125.m12383("httpOnly", true);
        c7125.m12383("extensions", true);
        descriptor = c7125;
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] childSerializers() {
        InterfaceC7180[] interfaceC7180Arr = C8124.f22430;
        C7131 c7131 = C7131.f19093;
        InterfaceC7180 interfaceC7180 = interfaceC7180Arr[2];
        InterfaceC7180 interfaceC7180M14353 = C8672.m14353(C7079.f19001);
        InterfaceC7180 interfaceC7180M143532 = C8672.m14353(C8144.f22473);
        InterfaceC7180 interfaceC7180M143533 = C8672.m14353(c7131);
        InterfaceC7180 interfaceC7180M143534 = C8672.m14353(c7131);
        InterfaceC7180 interfaceC71802 = interfaceC7180Arr[9];
        C7096 c7096 = C7096.f19029;
        return new InterfaceC7180[]{c7131, c7131, interfaceC7180, interfaceC7180M14353, interfaceC7180M143532, interfaceC7180M143533, interfaceC7180M143534, c7096, c7096, interfaceC71802};
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(interfaceC7187);
        InterfaceC7180[] interfaceC7180Arr = C8124.f22430;
        interfaceC7185Mo6876.getClass();
        Object obj = null;
        boolean z = true;
        Map map = null;
        String strMo6878 = null;
        String strMo68782 = null;
        CookieEncoding cookieEncoding = null;
        Integer num = null;
        C8142 c8142 = null;
        String str = null;
        String str2 = null;
        int i = 0;
        boolean zMo6861 = false;
        boolean zMo68612 = false;
        while (z) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(interfaceC7187);
            switch (iMo10672) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strMo6878 = interfaceC7185Mo6876.mo6878(interfaceC7187, 0);
                    i |= 1;
                    break;
                case 1:
                    strMo68782 = interfaceC7185Mo6876.mo6878(interfaceC7187, 1);
                    i |= 2;
                    break;
                case 2:
                    cookieEncoding = (CookieEncoding) interfaceC7185Mo6876.mo6874(interfaceC7187, 2, interfaceC7180Arr[2], cookieEncoding);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) interfaceC7185Mo6876.mo6875(interfaceC7187, 3, C7079.f19001, num);
                    i |= 8;
                    break;
                case 4:
                    c8142 = (C8142) interfaceC7185Mo6876.mo6875(interfaceC7187, 4, C8144.f22473, c8142);
                    i |= 16;
                    break;
                case 5:
                    str = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 5, C7131.f19093, str);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) interfaceC7185Mo6876.mo6875(interfaceC7187, 6, C7131.f19093, str2);
                    i |= 64;
                    break;
                case 7:
                    zMo6861 = interfaceC7185Mo6876.mo6861(interfaceC7187, 7);
                    i |= 128;
                    break;
                case 8:
                    zMo68612 = interfaceC7185Mo6876.mo6861(interfaceC7187, 8);
                    i |= 256;
                    break;
                case 9:
                    map = (Map) interfaceC7185Mo6876.mo6874(interfaceC7187, 9, interfaceC7180Arr[9], map);
                    i |= 512;
                    break;
                default:
                    C6335.m11893(iMo10672);
                    return obj;
            }
            obj = null;
        }
        interfaceC7185Mo6876.mo6877(interfaceC7187);
        return new C8124(i, strMo6878, strMo68782, cookieEncoding, num, c8142, str, str2, zMo6861, zMo68612, map);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return descriptor;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C8124 c8124 = (C8124) obj;
        c8124.getClass();
        InterfaceC7187 interfaceC7187 = descriptor;
        InterfaceC7184 interfaceC7184Mo6800 = interfaceC7182.mo6800(interfaceC7187);
        InterfaceC7180[] interfaceC7180Arr = C8124.f22430;
        String str = c8124.f22436;
        Map map = c8124.f22440;
        boolean z = c8124.f22439;
        boolean z2 = c8124.f22437;
        String str2 = c8124.f22438;
        String str3 = c8124.f22431;
        C8142 c8142 = c8124.f22432;
        Integer num = c8124.f22433;
        CookieEncoding cookieEncoding = c8124.f22434;
        interfaceC7184Mo6800.mo6814(interfaceC7187, 0, str);
        interfaceC7184Mo6800.mo6814(interfaceC7187, 1, c8124.f22435);
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || cookieEncoding != CookieEncoding.URI_ENCODING) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 2, interfaceC7180Arr[2], cookieEncoding);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || num != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 3, C7079.f19001, num);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || c8142 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 4, C8144.f22473, c8142);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || str3 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 5, C7131.f19093, str3);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || str2 != null) {
            interfaceC7184Mo6800.mo6807(interfaceC7187, 6, C7131.f19093, str2);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || z2) {
            interfaceC7184Mo6800.mo6816(interfaceC7187, 7, z2);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || z) {
            interfaceC7184Mo6800.mo6816(interfaceC7187, 8, z);
        }
        if (interfaceC7184Mo6800.mo10671(interfaceC7187) || !AbstractC4394.m8917(map, AbstractC4338.m8781())) {
            interfaceC7184Mo6800.mo6791(interfaceC7187, 9, interfaceC7180Arr[9], map);
        }
        interfaceC7184Mo6800.mo6801(interfaceC7187);
    }

    @Override // p087.InterfaceC7075
    public final InterfaceC7180[] typeParametersSerializers() {
        return AbstractC7140.f19107;
    }
}
