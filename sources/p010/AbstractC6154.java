package p010;

import android.os.Build;
import android.os.Environment;
import android.util.Log;
import androidx.activity.AbstractC0053;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import p007.AbstractC6133;
import p035.AbstractC6336;

/* JADX INFO: renamed from: 飘花落叶言世兰子苏哲楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6154 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final String f16778 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540443394086293171L));

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static String m11570(Throwable th) {
        String strM6668;
        StringBuilder sb = new StringBuilder(AbstractC3056.m6668(-3540498219343826611L));
        sb.append(m11576());
        sb.append(AbstractC3056.m6668(-3540498219343826611L));
        sb.append(AbstractC3056.m6668(-3540442994654334643L));
        AbstractC6133.m11531(sb, AbstractC6336.f17460, -3540498219343826611L);
        AbstractC6133.m11547(-3540442964589563571L, sb, -3540499142761795251L);
        AbstractC6133.m11547(-3540498219343826611L, sb, -3540442900165054131L);
        try {
            Field field = XposedBridge.class.getField(AbstractC3056.m6668(-3540444858670141107L));
            field.setAccessible(true);
            strM6668 = (String) field.get(null);
        } catch (Exception unused) {
            strM6668 = AbstractC3056.m6668(-3540433691755171507L);
        }
        AbstractC6133.m11531(sb, strM6668, -3540498219343826611L);
        sb.append(AbstractC3056.m6668(-3540442835740544691L));
        AbstractC6133.m11531(sb, Build.BRAND, -3540498219343826611L);
        sb.append(AbstractC3056.m6668(-3540443346841652915L));
        AbstractC6133.m11531(sb, Build.VERSION.RELEASE, -3540498219343826611L);
        sb.append(AbstractC3056.m6668(-3540443278122176179L));
        AbstractC6133.m11533(sb, Build.VERSION.SDK_INT, -3540498219343826611L);
        sb.append(AbstractC3056.m6668(-3540443226582568627L));
        AbstractC6133.m11531(sb, Build.DEVICE, -3540498219343826611L);
        sb.append(AbstractC3056.m6668(-3540443175042961075L));
        sb.append(Build.MODEL);
        sb.append(AbstractC3056.m6668(-3540498219343826611L));
        sb.append(Log.getStackTraceString(th));
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m11571(Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append(exc);
        sb.append(AbstractC3056.m6668(-3540498219343826611L));
        for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
            if (!stackTraceElement.getClassName().equals(AbstractC6154.class.getName())) {
                sb.append(stackTraceElement);
                sb.append(AbstractC3056.m6668(-3540498219343826611L));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static void m11572(String str) {
        try {
            AbstractC3054.m6616(f16778, Environment.getExternalStorageDirectory().getAbsolutePath() + AbstractC3056.m6668(-3540444841490271923L));
            AbstractC6151.m11561(str + AbstractC3056.m6668(-3540443089143615155L) + Environment.getExternalStorageDirectory().getAbsolutePath() + AbstractC3056.m6668(-3540444841490271923L));
        } catch (Exception unused) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540443054783876787L));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m11573(Object obj, String str) {
        m11574(str, String.valueOf(obj), obj, false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m11574(String str, String str2, Object obj, boolean z) {
        String string;
        StringBuilder sb = new StringBuilder();
        String str3 = f16778;
        if (z) {
            StringBuilder sbM149 = AbstractC0053.m149(str3);
            sbM149.append(AbstractC3056.m6668(-3540444880144977587L));
            sbM149.append(File.separator);
            string = sbM149.toString();
        } else {
            StringBuilder sbM1492 = AbstractC0053.m149(str3);
            sbM1492.append(AbstractC3056.m6668(-3540444927389617843L));
            sbM1492.append(File.separator);
            string = sbM1492.toString();
        }
        sb.append(string);
        sb.append(str);
        sb.append(AbstractC3056.m6668(-3540443574474919603L));
        String string2 = sb.toString();
        StringBuilder sb2 = new StringBuilder(m11576());
        AbstractC6133.m11544(-3540498219343826611L, sb2, str2);
        if (obj instanceof Exception) {
            sb2.append(AbstractC3056.m6668(-3540498219343826611L));
            sb2.append(m11571((Exception) obj));
        }
        sb2.append(AbstractC3056.m6668(-3540443570179952307L));
        AbstractC0455.m1145(string2, sb2.toString(), true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m11575(Exception exc) {
        m11574(AbstractC3056.m6668(-3540443119208386227L), exc.toString(), exc, true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static String m11576() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(AbstractC3056.m6668(-3540443540115181235L));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(AbstractC3056.m6668(-3540443488575573683L), Locale.CHINA);
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(AbstractC3056.m6668(-3540443497165508275L));
        Calendar calendar = Calendar.getInstance();
        String strReplace = simpleDateFormat.format(calendar.getTime());
        String strReplace2 = simpleDateFormat2.format(calendar.getTime());
        String str = simpleDateFormat3.format(calendar.getTime());
        if (strReplace.contains(AbstractC3056.m6668(-3540443441330933427L))) {
            strReplace = strReplace.replace(AbstractC3056.m6668(-3540443441330933427L), AbstractC3056.m6668(-3540443445625900723L));
        }
        if (strReplace.contains(AbstractC3056.m6668(-3540443419856096947L))) {
            strReplace = strReplace.replace(AbstractC3056.m6668(-3540443419856096947L), AbstractC3056.m6668(-3540443406971195059L));
        }
        if (strReplace2.contains(AbstractC3056.m6668(-3540443415561129651L))) {
            strReplace2 = strReplace2.replace(AbstractC3056.m6668(-3540443415561129651L), AbstractC3056.m6668(-3540443389791325875L));
        }
        return strReplace + strReplace2 + str;
    }
}
