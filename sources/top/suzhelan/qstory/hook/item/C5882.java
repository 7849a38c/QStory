package top.suzhelan.qstory.hook.item;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.compose.runtime.internal.C1245;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import kotlin.text.Regex;
import net.bytebuddy.description.method.MethodDescription;
import p009.InterfaceC6149;
import p026.AbstractC6289;
import p026.C6291;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子世哲苏楪兰;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", "L飘花落叶言世兰子楪苏哲/飘花落叶言子楪世苏哲兰;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5882 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f16055 = AbstractC3056.m6668(-3540625449160036019L);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Method f16056;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static boolean m11237(String str, String str2) {
        if (!new Regex(AbstractC3056.m6668(-3540629112767139507L)).matches(str)) {
            int iM10166 = AbstractC5143.m10166(0, 6, str, AbstractC3056.m6668(-3540499069747351219L));
            if (iM10166 != -1) {
                String strSubstring = str.substring(iM10166);
                AbstractC3056.m6668(-3540629009687924403L);
                if (strSubstring.equalsIgnoreCase(AbstractC3056.m6668(-3540628928083545779L))) {
                    String strSubstring2 = str.substring(0, iM10166);
                    AbstractC3056.m6668(-3540629009687924403L);
                    AbstractC3056.m6668(-3540495212866719411L);
                    ApplicationInfo applicationInfo = null;
                    try {
                        PackageInfo packageArchiveInfo = AbstractC6336.f17458.getPackageManager().getPackageArchiveInfo(str2, 1);
                        if (packageArchiveInfo != null) {
                            applicationInfo = packageArchiveInfo.applicationInfo;
                        }
                    } catch (Exception unused) {
                    }
                    if (applicationInfo != null && (strSubstring2.equals(applicationInfo.packageName) || strSubstring2.equals(applicationInfo.name) || strSubstring2.equals(applicationInfo.loadLabel(AbstractC6336.f17458.getPackageManager()).toString()))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static String m11238(String str) {
        try {
            PackageManager packageManager = AbstractC6336.f17458.getPackageManager();
            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 1);
            packageArchiveInfo.getClass();
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.getClass();
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            String strM10128 = AbstractC5138.m10128(AbstractC3056.m6668(-3540629473544392371L), AbstractC3056.m6668(-3540629413414850227L), applicationInfo.loadLabel(packageManager).toString());
            String strM6668 = AbstractC3056.m6668(-3540629417709817523L);
            String str2 = applicationInfo.packageName;
            AbstractC3056.m6668(-3540629404824915635L);
            str2.getClass();
            String strM101282 = AbstractC5138.m10128(strM10128, strM6668, str2);
            String strM66682 = AbstractC3056.m6668(-3540629353285308083L);
            String strM66683 = packageArchiveInfo.versionName;
            if (strM66683 == null) {
                strM66683 = AbstractC3056.m6668(-3540498958078201523L);
            }
            return AbstractC5138.m10128(AbstractC5138.m10128(strM101282, strM66682, strM66683), AbstractC3056.m6668(-3540629323220537011L), String.valueOf(packageArchiveInfo.versionCode));
        } catch (Exception unused) {
            return AbstractC3056.m6668(-3540629310335635123L);
        }
    }

    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        Method method = this.f16056;
        if (method == null) {
            C2632.m5294(AbstractC3056.m6668(-3540625659613433523L));
            return;
        }
        XposedBridge.hookMethod(method, new C6291(this, 25, new C5880(this, 1)));
        Class clsM11833 = AbstractC6314.m11833(AbstractC6336.f17459 >= 13350 ? AbstractC3056.m6668(-3540626089110163123L) : AbstractC3056.m6668(-3540625908721536691L));
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540626205074280115L));
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3616 = Void.TYPE;
        c1245.f3618 = new Class[]{Long.TYPE, clsM11833};
        Method methodM11822 = c6312M11820.m11822();
        XposedBridge.hookMethod(methodM11822, new C6291(this, 25, new C5880(this, 2)));
        XposedBridge.hookMethod(this.f16056, new C6291(this, 20, new C5880(3)));
        XposedBridge.hookMethod(methodM11822, new C6291(this, 20, new C5880(4)));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540625363260690099L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
        this.f16056 = c3069.m6902(this.f16055);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        AbstractC3056.m6668(-3540610167666396851L);
        c3069.m6900(C3069.m6899(AbstractC3056.m6668(-3540628696155311795L))[0], this.f16055);
    }
}
