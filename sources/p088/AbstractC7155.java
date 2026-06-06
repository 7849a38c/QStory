package p088;

import androidx.appcompat.app.C0107;
import androidx.appcompat.widget.C0191;
import androidx.compose.foundation.C1067;
import androidx.compose.runtime.internal.C1245;
import androidx.core.view.C2242;
import io.ktor.util.C4210;
import kotlin.collections.C4350;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.internal.AbstractC5506;
import kotlinx.serialization.json.internal.C5488;
import kotlinx.serialization.json.internal.C5497;
import kotlinx.serialization.json.internal.C5498;
import kotlinx.serialization.json.internal.C5499;
import kotlinx.serialization.json.internal.C5502;
import kotlinx.serialization.json.internal.C5503;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.modules.AbstractC5510;
import p089.InterfaceC7180;
import p090.InterfaceC7183;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7155 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C7156 f19129 = new C7156(new C7173(false, false, false, false, true, "    ", "type", true, ClassDiscriminatorMode.POLYMORPHIC, true), AbstractC5510.f15237);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C2242 f19130 = new C2242((byte) 0, 26);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C1245 f19131;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7173 f19132;

    public AbstractC7155(C7173 c7173, C1245 c1245) {
        this.f19132 = c7173;
        this.f19131 = c1245;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String m12398(InterfaceC7180 interfaceC7180, Object obj) {
        char[] cArr;
        interfaceC7180.getClass();
        C0107 c0107 = new C0107((byte) 0, 6);
        C5488 c5488 = C5488.f15169;
        synchronized (c5488) {
            C4350 c4350 = c5488.f15171;
            cArr = null;
            char[] cArr2 = (char[]) (c4350.isEmpty() ? null : c4350.removeLast());
            if (cArr2 != null) {
                c5488.f15170 -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        c0107.f315 = cArr;
        try {
            AbstractC5506.m10700(this, c0107, interfaceC7180, obj);
            return c0107.toString();
        } finally {
            c0107.m347();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC7172 m12399(InterfaceC7180 interfaceC7180, Object obj) {
        interfaceC7180.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        new C5498(this, new C1067(ref$ObjectRef, 26), 1).mo10670(interfaceC7180, obj);
        T t = ref$ObjectRef.element;
        if (t != 0) {
            return (AbstractC7172) t;
        }
        AbstractC4394.m8918("result");
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object m12400(String str, InterfaceC7180 interfaceC7180) {
        interfaceC7180.getClass();
        str.getClass();
        C0191 c0191M10685 = AbstractC5506.m10685(this, str);
        Object objMo10644 = new C5497(this, WriteMode.OBJ, c0191M10685, interfaceC7180.getDescriptor(), null).mo10644(interfaceC7180);
        if (c0191M10685.m690() == 10) {
            return objMo10644;
        }
        C0191.m651(c0191M10685, "Expected EOF after parsing, but had " + ((String) c0191M10685.f752).charAt(c0191M10685.f750 - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object m12401(InterfaceC7180 interfaceC7180, AbstractC7172 abstractC7172) {
        InterfaceC7183 c5499;
        interfaceC7180.getClass();
        abstractC7172.getClass();
        String str = null;
        if (abstractC7172 instanceof C7148) {
            c5499 = new C5502(this, (C7148) abstractC7172, str, 12);
        } else if (abstractC7172 instanceof C7153) {
            c5499 = new C5503(this, (C7153) abstractC7172);
        } else {
            if (!(abstractC7172 instanceof C7157) && !abstractC7172.equals(C7159.INSTANCE)) {
                C4210.m8621();
                return null;
            }
            c5499 = new C5499(this, (AbstractC7144) abstractC7172, null);
        }
        return c5499.mo10644(interfaceC7180);
    }
}
