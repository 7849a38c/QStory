package p232;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Trace;
import android.util.Log;
import androidx.appcompat.app.C0076;
import androidx.collection.C0263;
import androidx.compose.foundation.lazy.layout.C0734;
import androidx.compose.foundation.text.C1012;
import androidx.compose.foundation.text.selection.C0920;
import androidx.compose.foundation.text.selection.CrossStatus;
import androidx.compose.ui.input.pointer.AbstractC1646;
import androidx.compose.ui.input.pointer.C1636;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.load.engine.C3003;
import com.bumptech.glide.request.InterfaceC3050;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4462;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractC4621;
import kotlin.reflect.jvm.internal.impl.load.java.C4611;
import kotlin.reflect.jvm.internal.impl.load.java.ReportLevel;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC4872;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4851;
import p000.AbstractC6084;
import p066.C6868;
import p066.C6869;
import p167.C7707;
import p222.InterfaceC7982;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8060 implements InterfaceC7982, InterfaceC4851 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static volatile C8060 f22243;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Object f22244;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public boolean f22245;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Object f22246;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22247;

    public C8060(Context context) {
        this.f22247 = 0;
        this.f22244 = new HashSet();
        this.f22246 = new C0734(new C3003(new C7707(context, 10)), new C8058(this));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static C8060 m13506(Context context) {
        if (f22243 == null) {
            synchronized (C8060.class) {
                try {
                    if (f22243 == null) {
                        f22243 = new C8060(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f22243;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static String m13507(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("r8-abstract-class");
    }

    @Override // p222.InterfaceC7982
    public Object get() {
        if (this.f22245) {
            C5880.m11233("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        AbstractC6084.m11401("Glide registry");
        this.f22245 = true;
        try {
            return AbstractC2904.m6269((ComponentCallbacks2C3057) this.f22246, (ArrayList) this.f22244);
        } finally {
            this.f22245 = false;
            Trace.endSection();
        }
    }

    public String toString() {
        int i = this.f22247;
        Object obj = this.f22244;
        Object obj2 = this.f22246;
        switch (i) {
            case 1:
                return "SingleSelectionLayout(isStartHandle=" + this.f22245 + ", crossed=" + m13512() + ", info=\n\t" + ((C0920) obj) + ')';
            case 2:
            case 3:
            case 6:
            default:
                return super.toString();
            case 4:
                return ((Map) obj2).toString();
            case 5:
                return "JavaTypeEnhancementState(jsr305=" + ((C4611) obj2) + ", getReportLevelForAnnotation=" + ((C1012) obj) + ')';
            case 7:
                return super.toString() + "{numRequests=" + ((Set) obj2).size() + ", isPaused=" + this.f22245 + "}";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.gson.internal.InterfaceC3237 m13508(p260.C8242 r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p232.C8060.m13508(飘花落叶言楪哲世子苏兰.飘花落叶言子楪世苏哲兰, boolean):com.google.gson.internal.飘花落叶言子楪苏兰哲世");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean m13509(InterfaceC3050 interfaceC3050) {
        boolean z = true;
        if (interfaceC3050 == null) {
            return true;
        }
        boolean zRemove = ((Set) this.f22246).remove(interfaceC3050);
        if (!((HashSet) this.f22244).remove(interfaceC3050) && !zRemove) {
            z = false;
        }
        if (z) {
            interfaceC3050.clear();
        }
        return z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean m13510(long j) {
        Object obj;
        List list = (List) ((C0076) this.f22244).f227;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (AbstractC1646.m3016(((C1636) obj).f4784, j)) {
                break;
            }
            i++;
        }
        C1636 c1636 = (C1636) obj;
        if (c1636 != null) {
            return c1636.f4786;
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4851
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public boolean mo9600(InterfaceC4872 interfaceC4872, InterfaceC4872 interfaceC48722) {
        boolean z = this.f22245;
        InterfaceC4480 interfaceC4480 = (InterfaceC4480) this.f22246;
        InterfaceC4480 interfaceC44802 = (InterfaceC4480) this.f22244;
        interfaceC4872.getClass();
        interfaceC48722.getClass();
        if (interfaceC4872.equals(interfaceC48722)) {
            return true;
        }
        InterfaceC4476 interfaceC4476Mo9221 = interfaceC4872.mo9221();
        InterfaceC4476 interfaceC4476Mo92212 = interfaceC48722.mo9221();
        if (!(interfaceC4476Mo9221 instanceof InterfaceC4462) || !(interfaceC4476Mo92212 instanceof InterfaceC4462)) {
            return false;
        }
        C6869 c6869 = new C6869(interfaceC4480, interfaceC44802);
        return C6868.f18317.m12094((InterfaceC4462) interfaceC4476Mo9221, (InterfaceC4462) interfaceC4476Mo92212, z, c6869);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public void m13511() {
        if (this.f22245 || ((HashSet) this.f22244).isEmpty()) {
            return;
        }
        C0734 c0734 = (C0734) this.f22246;
        C3003 c3003 = (C3003) c0734.f2069;
        boolean z = false;
        c0734.f2071 = ((ConnectivityManager) c3003.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) c3003.get()).registerDefaultNetworkCallback((C8063) c0734.f2068);
            z = true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
        }
        this.f22245 = z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public CrossStatus m13512() {
        C0920 c0920 = (C0920) this.f22244;
        int i = c0920.f2612;
        int i2 = c0920.f2611;
        return i < i2 ? CrossStatus.NOT_CROSSED : i > i2 ? CrossStatus.CROSSED : CrossStatus.COLLAPSED;
    }

    public C8060(C4611 c4611, C1012 c1012) {
        this.f22247 = 5;
        this.f22246 = c4611;
        this.f22244 = c1012;
        this.f22245 = c4611.f13469 || c1012.invoke(AbstractC4621.f13527) == ReportLevel.IGNORE;
    }

    public C8060() {
        this.f22247 = 7;
        this.f22246 = Collections.newSetFromMap(new WeakHashMap());
        this.f22244 = new HashSet();
    }

    public C8060(C0263 c0263, C0076 c0076) {
        this.f22247 = 2;
        this.f22246 = c0263;
        this.f22244 = c0076;
    }

    public C8060(Map map, boolean z, List list) {
        this.f22247 = 4;
        this.f22246 = map;
        this.f22245 = z;
        this.f22244 = list;
    }

    public /* synthetic */ C8060(int i, Object obj, Object obj2, boolean z) {
        this.f22247 = i;
        this.f22245 = z;
        this.f22246 = obj;
        this.f22244 = obj2;
    }

    public C8060(ComponentCallbacks2C3057 componentCallbacks2C3057, ArrayList arrayList, AbstractC3054 abstractC3054) {
        this.f22247 = 3;
        this.f22246 = componentCallbacks2C3057;
        this.f22244 = arrayList;
    }
}
