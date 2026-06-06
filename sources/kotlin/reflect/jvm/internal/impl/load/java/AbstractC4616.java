package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC4488;
import kotlin.reflect.jvm.internal.impl.descriptors.C4489;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4465;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4479;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4497;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import p066.AbstractC6866;
import p078.C6970;
import p078.C6971;
import p078.C6972;
import p079.AbstractC6982;
import p100.InterfaceC7240;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4616 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final HashMap f13511;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C4489 f13512;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C4489 f13513;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4489 f13514;

    static {
        C6972 c6972 = C6972.f18671;
        C4489 c4489 = new C4489(c6972, 9);
        f13514 = c4489;
        C6970 c6970 = C6970.f18669;
        C4489 c44892 = new C4489(c6970, 10);
        f13513 = c44892;
        C6971 c6971 = C6971.f18670;
        C4489 c44893 = new C4489(c6971, 11);
        f13512 = c44893;
        HashMap map = new HashMap();
        f13511 = map;
        map.put(c6972, c4489);
        map.put(c6970, c44892);
        map.put(c6971, c44893);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static boolean m9241(InterfaceC4497 interfaceC4497, InterfaceC4498 interfaceC4498) {
        if (interfaceC4497 == null) {
            m9243(2);
            throw null;
        }
        if (interfaceC4498 == null) {
            m9243(3);
            throw null;
        }
        InterfaceC4465 interfaceC4465 = (InterfaceC4465) AbstractC6866.m12086(interfaceC4497, InterfaceC4465.class, false);
        InterfaceC4465 interfaceC44652 = (InterfaceC4465) AbstractC6866.m12086(interfaceC4498, InterfaceC4465.class, false);
        return (interfaceC44652 == null || interfaceC4465 == null || !((AbstractC6982) interfaceC4465).f18691.equals(((AbstractC6982) interfaceC44652).f18691)) ? false : true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static boolean m9242(InterfaceC7240 interfaceC7240, InterfaceC4497 interfaceC4497, InterfaceC4498 interfaceC4498) {
        InterfaceC4497 interfaceC4497M12083;
        if (interfaceC4498 == null) {
            m9243(1);
            throw null;
        }
        if (interfaceC4497 instanceof InterfaceC4479) {
            interfaceC4497M12083 = AbstractC6866.m12083((InterfaceC4479) interfaceC4497);
        } else {
            int i = AbstractC6866.f18316;
            interfaceC4497M12083 = interfaceC4497;
        }
        if (m9241(interfaceC4497M12083, interfaceC4498)) {
            return true;
        }
        return AbstractC4488.f13114.m9083(interfaceC7240, interfaceC4497, interfaceC4498);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m9243(int i) {
        String str = (i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i == 5 || i == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i == 2 || i == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i != 5 && i != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }
}
