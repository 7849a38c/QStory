package p328;

import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import p026.AbstractC6289;
import p032.C6312;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子楪兰.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(since = "头像圆形和view太难测算 直到找到挂饰的实现方法时再使用")
public class C8780 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws ClassNotFoundException {
        Class<?> clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540408329973288627L));
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540408673570672307L));
        c6312M11820.f17407.f3616 = clsLoadClass;
        m11797(c6312M11820.m11822(), new C2358(classLoader, 29));
    }
}
