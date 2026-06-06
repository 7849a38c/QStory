package p084;

import androidx.compose.animation.core.C0325;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC4338;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC4430;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C4429;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractC4614;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.InterfaceC4569;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C4577;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import p049.AbstractC6523;
import p053.AbstractC6557;
import p081.InterfaceC7024;

/* JADX INFO: renamed from: 飘花落叶言世楪苏哲子兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7041 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4690 f18924 = C4690.m9340("message");

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C4690 f18923 = C4690.m9340("allowedTargets");

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C4690 f18922 = C4690.m9340("value");

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final Map f18921 = AbstractC4338.m8777(new Pair(AbstractC6523.f17889, AbstractC4614.f13479), new Pair(AbstractC6523.f17891, AbstractC4614.f13478), new Pair(AbstractC6523.f17892, AbstractC4614.f13476));

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static InterfaceC4569 m12349(C0325 c0325, C4429 c4429, boolean z) {
        c4429.getClass();
        c0325.getClass();
        C4687 c4687M8987 = AbstractC4430.m8987(AbstractC6557.m12030(AbstractC6557.m12034(c4429.f13047)));
        C4686 c4686 = AbstractC4614.f13479;
        c4686.getClass();
        if (c4687M8987.equals(new C4687(c4686.m9330(), c4686.f13692.m9328()))) {
            return new C7047(c4429, c0325);
        }
        C4686 c46862 = AbstractC4614.f13478;
        c46862.getClass();
        if (c4687M8987.equals(new C4687(c46862.m9330(), c46862.f13692.m9328()))) {
            return new C7046(c4429, c0325);
        }
        C4686 c46863 = AbstractC4614.f13476;
        c46863.getClass();
        if (c4687M8987.equals(new C4687(c46863.m9330(), c46863.f13692.m9328()))) {
            return new C7042(c0325, c4429, AbstractC6523.f17892);
        }
        C4686 c46864 = AbstractC4614.f13477;
        c46864.getClass();
        if (c4687M8987.equals(new C4687(c46864.m9330(), c46864.f13692.m9328()))) {
            return null;
        }
        return new C4577(c0325, c4429, z);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static InterfaceC4569 m12350(C4686 c4686, InterfaceC7024 interfaceC7024, C0325 c0325) {
        C4429 c4429Mo8982;
        c4686.getClass();
        interfaceC7024.getClass();
        c0325.getClass();
        if (c4686.equals(AbstractC6523.f17896)) {
            C4686 c46862 = AbstractC4614.f13477;
            c46862.getClass();
            C4429 c4429Mo89822 = interfaceC7024.mo8982(c46862);
            if (c4429Mo89822 != null) {
                return new C7045(c4429Mo89822, c0325);
            }
        }
        C4686 c46863 = (C4686) f18921.get(c4686);
        if (c46863 == null || (c4429Mo8982 = interfaceC7024.mo8982(c46863)) == null) {
            return null;
        }
        return m12349(c0325, c4429Mo8982, false);
    }
}
