package p327;

import androidx.fragment.app.C2358;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4346;
import net.bytebuddy.description.method.MethodDescription;
import p007.AbstractC6133;
import p010.C6157;
import p026.AbstractC6292;
import p035.AbstractC6336;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子兰楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"L飘花落叶言苏世哲子兰楪/飘花落叶言子楪世哲苏兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世哲苏兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8769 extends AbstractC6292 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final HashSet f24706;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public HashSet f24707;

    static {
        String[] strArr = {AbstractC3056.m6668(-3540518878136520371L), AbstractC3056.m6668(-3540599340053843635L)};
        HashSet hashSet = new HashSet(AbstractC4338.m8779(2));
        AbstractC4346.m8854(strArr, hashSet);
        f24706 = hashSet;
    }

    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        String[] strArr = {AbstractC6133.m11557(-3540445842217651891L, new StringBuilder(), AbstractC6336.f17458.getPackageName())};
        HashSet hashSet = new HashSet(AbstractC4338.m8779(1));
        AbstractC4346.m8854(strArr, hashSet);
        this.f24707 = hashSet;
        try {
            XposedBridge.hookMethod(File.class.getDeclaredMethod(AbstractC3056.m6668(-3540421790400794291L), null), new C6157(new C2358(this, 27), 1));
        } catch (NoSuchMethodException unused) {
        }
    }
}
