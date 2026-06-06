package p006;

import com.bumptech.glide.AbstractC3056;
import kotlin.Metadata;
import lin.xposed.hook.util.qq.QQEnvTool;
import net.bytebuddy.description.method.MethodDescription;
import p024.AbstractC6287;
import p331.C8795;
import p336.AbstractC8801;
import p342.C8817;
import top.suzhelan.qstory.hook.item.C5944;

/* JADX INFO: renamed from: 飘花落叶言世兰哲蝶花舞.蝶恋花, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"L飘花落叶言世兰哲蝶花舞/蝶恋花;", "", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "兰雨蝶梦凌", "", "苏雨花似柔情", "", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C6122 {
    public static final int $stable = 0;
    public static final C6122 INSTANCE = new C6122();

    private C6122() {
    }

    /* JADX INFO: renamed from: 兰雨蝶梦凌, reason: contains not printable characters */
    public static final boolean m11519() {
        Object obj = AbstractC6287.f17373.get(C5944.class);
        obj.getClass();
        AbstractC8801 abstractC8801 = (AbstractC8801) obj;
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        return abstractC8801.mo11257(c8795);
    }

    /* JADX INFO: renamed from: 苏雨花似柔情, reason: contains not printable characters */
    public static final String m11520() {
        String currentUin = QQEnvTool.getCurrentUin();
        currentUin.getClass();
        return currentUin;
    }
}
