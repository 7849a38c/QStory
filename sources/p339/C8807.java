package p339;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.util.List;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6292;
import p037.C6353;

/* JADX INFO: renamed from: 飘花落叶言苏世楪子哲兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"L飘花落叶言苏世楪子哲兰/飘花落叶言子楪世哲兰苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世哲苏兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8807 extends AbstractC6292 {
    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws ClassNotFoundException {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Class<?> clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540662729476165299L));
        String strM6668 = AbstractC3056.m6668(-3540662579152309939L);
        C6353 c6353 = new C6353(13);
        Class cls = Boolean.TYPE;
        XposedHelpers.findAndHookMethod(clsLoadClass, strM6668, new Object[]{Activity.class, List.class, LinearLayout.class, cls, c6353});
        XposedHelpers.findAndHookMethod(clsLoadClass, AbstractC3056.m6668(-3540444527957659315L), new Object[]{View.class, new C6353(14)});
        int i = 25;
        XposedHelpers.findAndHookMethod(clsLoadClass, AbstractC3056.m6668(-3540662579152309939L), new Object[]{Activity.class, List.class, LinearLayout.class, cls, new C6353(i, 15)});
        XposedHelpers.findAndHookMethod(clsLoadClass, AbstractC3056.m6668(-3540444527957659315L), new Object[]{View.class, new C6353(i, 16)});
    }
}
