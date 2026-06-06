package p049;

import java.util.ServiceLoader;
import kotlin.collections.AbstractC4343;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import p052.InterfaceC6539;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子兰苏哲楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C6521 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C6521 f17838 = new C6521(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C6521 f17839 = new C6521(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17840;

    public /* synthetic */ C6521(int i) {
        this.f17840 = i;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        switch (this.f17840) {
            case 0:
                C6520 c6520 = C6520.f17837;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC6519.class, InterfaceC6519.class.getClassLoader());
                serviceLoaderLoad.getClass();
                InterfaceC6519 interfaceC6519 = (InterfaceC6519) AbstractC4343.m8826(serviceLoaderLoad);
                if (interfaceC6519 != null) {
                    return interfaceC6519;
                }
                C5880.m11233("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                return null;
            default:
                C6517 c6517 = new C6517(new C4844("DefaultBuiltIns"));
                c6517.m11984(false);
                return c6517;
        }
    }
}
