package p086;

import java.util.List;
import java.util.ServiceLoader;
import kotlin.collections.AbstractC4343;
import p052.InterfaceC6539;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世楪苏子哲兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C7058 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final C7058 f18967 = new C7058();

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        C7057 c7057 = C7057.f18966;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC7056.class, InterfaceC7056.class.getClassLoader());
        serviceLoaderLoad.getClass();
        List listM8804 = AbstractC4343.m8804(serviceLoaderLoad);
        if (!listM8804.isEmpty()) {
            return listM8804;
        }
        C5880.m11233("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        return null;
    }
}
