package lin.xposed.hook.util.qq;

import android.text.TextUtils;
import androidx.compose.runtime.internal.C1245;
import com.android.dx.io.Opcodes;
import com.bumptech.glide.AbstractC3056;
import java.util.HashMap;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQEmotionUtils {
    private static Object getIEmojiSpanService() {
        return AbstractC6133.m11554(-3540455424289689267L);
    }

    private static String parseLocalSmallFace(int i) {
        Class cls = Integer.TYPE;
        if (i == 13) {
            return String.valueOf(new char[]{20, 0});
        }
        try {
            Object iEmojiSpanService = getIEmojiSpanService();
            if (iEmojiSpanService != null) {
                C6312 c6312M11821 = C6312.m11821(iEmojiSpanService.getClass());
                String strM6668 = AbstractC3056.m6668(-3540455707757530803L);
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{cls, cls};
                c1245.f3616 = String.class;
                String str = (String) c6312M11821.m11823(iEmojiSpanService, Integer.valueOf(i), 1);
                if (TextUtils.isEmpty(str)) {
                    throw new RuntimeException(AbstractC3056.m6668(-3540455587498446515L));
                }
                return str;
            }
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540455544548773555L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
        try {
            return String.valueOf(new char[]{20, (char) ((Integer) AbstractC6310.m11810(AbstractC6314.m11833(AbstractC3056.m6668(-3540455991225372339L)), cls, AbstractC3056.m6668(-3540455802246811315L), new Class[]{cls}).invoke(null, Integer.valueOf(i))).intValue()});
        } catch (Exception e2) {
            String strM66683 = AbstractC3056.m6668(-3540455802246811315L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66683, e2.toString(), e2, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    private static String parseMarketSmallFace(int i, int i2, int i3) {
        try {
            Object iEmojiSpanService = getIEmojiSpanService();
            if (iEmojiSpanService != null) {
                String strM6668 = AbstractC3056.m6668(-3540453985475645107L);
                Class cls = Integer.TYPE;
                Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)};
                HashMap map = AbstractC6310.f17405;
                CharSequence charSequence = (CharSequence) AbstractC6310.m11810(iEmojiSpanService.getClass(), CharSequence.class, strM6668, new Class[]{cls, cls, cls}).invoke(iEmojiSpanService, objArr);
                if (TextUtils.isEmpty(charSequence)) {
                    throw new RuntimeException(AbstractC3056.m6668(-3540455587498446515L));
                }
                return String.valueOf(charSequence);
            }
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540453942525972147L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
        }
        return String.valueOf(new char[]{20, (char) (i3 == 2 ? 511 : 255), (char) i2, (char) (i & Opcodes.CONST_METHOD_TYPE), 0});
    }

    private static String parseMarketSmallFaceElement(Object obj) {
        try {
            String strM6668 = AbstractC3056.m6668(-3540454071374991027L);
            Class cls = Integer.TYPE;
            int iIntValue = ((Integer) AbstractC6313.m11826(cls, strM6668, obj)).intValue();
            return parseMarketSmallFace((16711680 & iIntValue) >>> 16, iIntValue & (-16711681), ((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540454045605187251L), obj)).intValue());
        } catch (Exception unused) {
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    public static String smallFaceElementToStrCode(Object obj) {
        try {
            int iIntValue = ((Integer) AbstractC6310.m11811(obj, AbstractC3056.m6668(-3540454372022701747L))).intValue();
            if (iIntValue == 1 || iIntValue == 2) {
                return parseLocalSmallFace(((Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540454071374991027L), obj)).intValue());
            }
            return iIntValue == 4 ? parseMarketSmallFaceElement(obj) : AbstractC3056.m6668(-3540498958078201523L);
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540454320483094195L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }
}
