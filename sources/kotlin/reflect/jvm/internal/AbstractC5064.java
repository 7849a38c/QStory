package kotlin.reflect.jvm.internal;

import androidx.appcompat.app.C0076;
import androidx.appcompat.app.C0108;
import androidx.compose.animation.core.C0325;
import androidx.compose.foundation.text.C1012;
import androidx.core.view.C2242;
import io.ktor.client.plugins.api.C3885;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.C5166;
import kotlin.C5175;
import kotlin.collections.AbstractC4346;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4417;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4419;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4420;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4421;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4422;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.C4460;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC4430;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractC4621;
import kotlin.reflect.jvm.internal.impl.load.java.C4609;
import kotlin.reflect.jvm.internal.impl.load.java.C4611;
import kotlin.reflect.jvm.internal.impl.load.java.C4618;
import kotlin.reflect.jvm.internal.impl.load.java.C4624;
import kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C4647;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C4650;
import kotlin.reflect.jvm.internal.impl.load.kotlin.C4651;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4814;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4824;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C4832;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C4779;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC4841;
import kotlin.reflect.jvm.internal.impl.types.C4901;
import kotlin.reflect.jvm.internal.impl.types.checker.C4854;
import kotlin.reflect.jvm.internal.impl.types.checker.C4862;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4855;
import p045.C6463;
import p049.AbstractC6526;
import p049.C6529;
import p067.C6889;
import p070.C6894;
import p073.C6922;
import p076.C6961;
import p077.C6963;
import p077.C6964;
import p077.C6967;
import p079.C6984;
import p079.C7013;
import p080.C7020;
import p080.InterfaceC7017;
import p080.InterfaceC7019;
import p083.C7034;
import p083.C7036;
import p083.C7037;
import p084.C7044;
import p232.C8060;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言楪子世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5064 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ConcurrentHashMap f14604 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6963 m10055(Class cls) {
        C4844 c4844;
        InterfaceC7019 interfaceC7019M8977;
        InterfaceC7017 interfaceC7017M8977;
        cls.getClass();
        ClassLoader classLoaderM8984 = AbstractC4430.m8984(cls);
        C5065 c5065 = new C5065(classLoaderM8984);
        ConcurrentHashMap concurrentHashMap = f14604;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(c5065);
        if (weakReference != null) {
            C6963 c6963 = (C6963) weakReference.get();
            if (c6963 != null) {
                return c6963;
            }
            concurrentHashMap.remove(c5065, weakReference);
        }
        C4824 c4824 = C4824.f14062;
        int i = 0;
        C6967 c6967 = new C6967(classLoaderM8984, false);
        ClassLoader classLoader = C5175.class.getClassLoader();
        classLoader.getClass();
        C6967 c69672 = new C6967(classLoader, false);
        C6967 c69673 = new C6967(classLoaderM8984, false);
        C6964 c6964 = C6964.f18662;
        C6964 c69642 = C6964.f18661;
        C4844 c48442 = new C4844("DeserializationComponentsForJava.ModuleData");
        C4422 c4422 = new C4422(c48442, JvmBuiltIns$Kind.FROM_DEPENDENCIES);
        C6984 c6984 = new C6984(C4690.m9343("<" + ("runtime module for " + classLoaderM8984) + '>'), c48442, c4422, 56);
        InterfaceC4841 interfaceC4841 = c48442.f14123;
        interfaceC4841.lock();
        try {
            if (c4422.f17927 == null) {
                c4422.f17927 = c6984;
                interfaceC4841.unlock();
                c4422.f13034 = new C4420(c6984, i);
                C4650 c4650 = new C4650();
                C5851 c5851 = new C5851(9, false);
                C0325 c0325 = new C0325(c48442, c6984);
                C4651 c4651 = C4651.f13590;
                C5166 c5166 = new C5166(1, 9, 0);
                C4618 c4618 = AbstractC4621.f13524;
                C5166 c51662 = c4618.f13521;
                ReportLevel reportLevel = (c51662 == null || c51662.f14728 - c5166.f14728 > 0) ? c4618.f13522 : c4618.f13520;
                reportLevel.getClass();
                C8060 c8060 = new C8060(new C4611(reportLevel, reportLevel == ReportLevel.WARN ? null : reportLevel), new C1012(c5166, 6));
                C7044 c7044 = C7044.f18933;
                C7044 c70442 = C7044.f18935;
                EmptyList emptyList = EmptyList.INSTANCE;
                C3885 c3885 = new C3885(c48442, emptyList);
                C4460 c4460 = C4460.f13085;
                C6529 c6529 = new C6529(c6984, c0325);
                C4609 c4609 = new C4609(c8060);
                C7036 c7036 = C7036.f18892;
                C6922 c6922 = new C6922();
                InterfaceC4855.f14134.getClass();
                C4854 c4854 = C4862.f14145;
                C7034 c7034 = new C7034(new C7037(c48442, c69673, c6967, c4650, c7044, c6964, c70442, c3885, c69642, c5851, c4651, c4460, C6961.f18658, c6984, c6529, c4609, c6922, C4624.f13529, c7036, c4854, c8060, new C4651()));
                C6894 c6894 = C6894.f18360;
                c6894.getClass();
                C0076 c0076 = new C0076(c6967, 28, c4650);
                C4647 c4647 = new C4647(c6984, c0325, c48442, c6967);
                c4647.f13577 = c6894;
                List listM13659 = AbstractC8186.m13659(C4901.f14222);
                AbstractC6526 abstractC6526 = c6984.f18703;
                C4422 c44222 = abstractC6526 instanceof C4422 ? (C4422) abstractC6526 : null;
                C4651 c46512 = C4651.f13591;
                if (c44222 == null || (interfaceC7019M8977 = c44222.m8977()) == null) {
                    interfaceC7019M8977 = C7020.f18866;
                }
                if (c44222 == null || (interfaceC7017M8977 = c44222.m8977()) == null) {
                    interfaceC7017M8977 = C7020.f18864;
                }
                C5065 c50652 = c5065;
                C4832 c4832 = new C4832(c48442, c6984, c0076, c4647, c7034, c6964, c46512, emptyList, c0325, interfaceC7019M8977, interfaceC7017M8977, C6889.f18351, c4854, new C3885(c48442, emptyList), listM13659, c4824);
                c4650.f13588 = c4832;
                c5851.f16007 = new C5851(c7034, 8);
                C4419 c4419M8977 = c4422.m8977();
                C4419 c4419M89772 = c4422.m8977();
                C3885 c38852 = new C3885(c48442, emptyList);
                c4419M8977.getClass();
                c4419M89772.getClass();
                C4417 c4417 = new C4417(c48442, c69672, c6984);
                C2242 c2242 = new C2242(c4417, 23);
                C4779 c4779 = C4779.f13918;
                c4417.f13010 = new C4832(c48442, c6984, c2242, new C4814(c6984, c0325, c4779), c4417, AbstractC8186.m13658(new C6463(c48442, c6984), new C4421(c48442, c6984)), c0325, c4419M8977, c4419M89772, c4779.f19301, c4854, c38852, 262144);
                List listM8850 = AbstractC4346.m8850(new C6984[]{c6984});
                listM8850.getClass();
                EmptySet emptySet = EmptySet.INSTANCE;
                emptySet.getClass();
                c6984.f18707 = new C0108(listM8850, emptySet, emptyList, emptySet);
                c6984.f18704 = new C7013(AbstractC8186.m13658(c7034, c4417), "CompositeProvider@RuntimeModuleData for " + c6984);
                C6963 c69632 = new C6963(c4832, new C0108(c4650, c6967));
                while (true) {
                    C5065 c50653 = c50652;
                    WeakReference weakReference2 = (WeakReference) concurrentHashMap.putIfAbsent(c50653, new WeakReference(c69632));
                    if (weakReference2 == null) {
                        return c69632;
                    }
                    C6963 c69633 = (C6963) weakReference2.get();
                    if (c69633 != null) {
                        return c69633;
                    }
                    concurrentHashMap.remove(c50653, weakReference2);
                    c50652 = c50653;
                }
            } else {
                c4844 = c48442;
                try {
                    throw new AssertionError("Built-ins module is already set: " + c4422.f17927 + " (attempting to reset to " + c6984 + ")");
                } catch (Throwable th) {
                    th = th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            c4844 = c48442;
        }
        try {
            c4844.f14122.getClass();
            throw th;
        } catch (Throwable th3) {
            interfaceC4841.unlock();
            throw th3;
        }
    }
}
