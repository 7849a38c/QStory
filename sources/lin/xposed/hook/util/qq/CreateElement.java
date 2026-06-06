package lin.xposed.hook.util.qq;

import android.media.MediaMetadataRetriever;
import android.os.Environment;
import android.util.Log;
import androidx.activity.AbstractC0053;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p010.AbstractC6151;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p035.AbstractC6336;
import p036.AbstractC6350;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class CreateElement {
    public static String cachePicPath(String str) {
        String lowerCase = str.toLowerCase();
        if (!lowerCase.startsWith(AbstractC3056.m6668(-3540450399177952947L)) && !lowerCase.startsWith(AbstractC3056.m6668(-3540450390588018355L))) {
            return str;
        }
        String strSubstring = String.valueOf(Math.random()).substring(2);
        String str2 = AbstractC3932.m8321(AbstractC3056.m6668(-3540471109510254259L)) + AbstractC3056.m6668(-3540499374690029235L);
        AbstractC6350.m11904(str, str2.concat(strSubstring));
        return str2.concat(strSubstring);
    }

    public static String cachePttPath(String str) {
        String str2 = Environment.getExternalStorageDirectory() + AbstractC3056.m6668(-3540495513514430131L) + QQEnvTool.getCurrentUin() + AbstractC3056.m6668(-3540493636613721779L);
        if (!str.toLowerCase().startsWith(AbstractC3056.m6668(-3540450399177952947L)) && !str.toLowerCase().startsWith(AbstractC3056.m6668(-3540450390588018355L))) {
            StringBuilder sbM149 = AbstractC0053.m149(str2);
            sbM149.append(new File(str).getName());
            String string = sbM149.toString();
            try {
                AbstractC0455.m1170(str, string);
                return string;
            } catch (IOException e) {
                C5880.m11235(e);
                return null;
            }
        }
        String strSubstring = String.valueOf(Math.random()).substring(2);
        StringBuilder sbM11553 = AbstractC6133.m11553(str2, strSubstring);
        sbM11553.append(AbstractC3056.m6668(-3540450343343378099L));
        AbstractC6350.m11904(str, sbM11553.toString());
        return str2 + strSubstring + AbstractC3056.m6668(-3540450343343378099L);
    }

    public static String cacheVideoPath(String str) {
        String str2 = AbstractC3932.m8321(AbstractC3056.m6668(-3540450442127625907L)) + AbstractC3056.m6668(-3540499374690029235L);
        if (!str.toLowerCase().startsWith(AbstractC3056.m6668(-3540450399177952947L)) && !str.toLowerCase().startsWith(AbstractC3056.m6668(-3540450390588018355L))) {
            StringBuilder sbM149 = AbstractC0053.m149(str2);
            sbM149.append(new File(str).getName());
            String string = sbM149.toString();
            try {
                AbstractC0455.m1170(str, string);
                return string;
            } catch (IOException e) {
                C5880.m11235(e);
                return null;
            }
        }
        String strSubstring = String.valueOf(Math.random()).substring(2);
        StringBuilder sbM11553 = AbstractC6133.m11553(str2, strSubstring);
        sbM11553.append(AbstractC3056.m6668(-3540437582995541683L));
        AbstractC6350.m11904(str, sbM11553.toString());
        return str2 + strSubstring + AbstractC3056.m6668(-3540437582995541683L);
    }

    public static Object createArkElement(String str) {
        Class clsM11833 = AbstractC6336.f17459 >= 7518 ? AbstractC6314.m11833(AbstractC3056.m6668(-3540450253149064883L)) : AbstractC6314.m11833(AbstractC3056.m6668(-3540450132889980595L));
        try {
            Object objNewInstance = clsM11833.newInstance();
            if (((Boolean) XposedHelpers.callMethod(objNewInstance, AbstractC3056.m6668(-3540450012630896307L), new Class[]{String.class}, new Object[]{str})).booleanValue()) {
                return XposedHelpers.callMethod(QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540447603154243251L))), AbstractC3056.m6668(-3540450497962200755L), new Class[]{clsM11833}, new Object[]{objNewInstance});
            }
            AbstractC6151.m11561(AbstractC3056.m6668(-3540449986861092531L) + str);
            return null;
        } catch (IllegalAccessException | InstantiationException unused) {
            return null;
        }
    }

    public static Object createAtTextElement(String str, String str2) {
        String string;
        int i;
        String strM6668 = AbstractC3056.m6668(-3540448307528879795L);
        if (str2.equals(AbstractC3056.m6668(-3540499731172314803L))) {
            string = strM6668.concat(AbstractC3056.m6668(-3540448281759076019L));
            i = 1;
        } else {
            StringBuilder sbM149 = AbstractC0053.m149(strM6668);
            sbM149.append(QQNTTroopTool.getMemberName(str, str2));
            string = sbM149.toString();
            i = 2;
        }
        return createAtTextElement(string, str2, i);
    }

    public static Object createEmojiElement(String str) {
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540447916686855859L), new Class[]{String.class, Boolean.TYPE, Integer.TYPE}, new Object[]{cachePicPath(str), Boolean.TRUE, 1});
    }

    public static Object createFileElement(String str) {
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540448178679860915L), new Class[]{String.class}, new Object[]{str});
    }

    public static Object createJsonGrayTipElement(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        boolean z = (str2.contains(AbstractC3056.m6668(-3540450712710565555L)) || str2.contains(AbstractC3056.m6668(-3540450678350827187L))) ? false : true;
        try {
            jSONObject.put(AbstractC3056.m6668(-3540450622516252339L), AbstractC3056.m6668(-3540450613926317747L));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AbstractC3056.m6668(-3540450566681677491L), 3);
            jSONObject2.put(AbstractC3056.m6668(-3540450549501808307L), str2);
            jSONObject2.put(AbstractC3056.m6668(-3540450536616906419L), str);
            jSONObject2.put(AbstractC3056.m6668(-3540433554316218035L), z ? AbstractC3056.m6668(-3540451069192851123L) : AbstractC3056.m6668(-3540486133305855667L));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put(AbstractC3056.m6668(-3540451052012981939L), jSONArray);
            Object objM11389 = AbstractC6084.m11389(new Object[]{Integer.valueOf(z ? 1014 : 1015), jSONObject.toString(), AbstractC3056.m6668(-3540498958078201523L), Boolean.FALSE, null}, new Class[]{Long.TYPE, String.class, String.class, Boolean.TYPE, AbstractC6314.m11833(AbstractC3056.m6668(-3540451352660692659L))}, AbstractC6314.m11833(AbstractC3056.m6668(-3540451043423047347L)));
            Object objM11392 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540451099257622195L)), new Object[0]);
            AbstractC6313.m11830(objM11392, AbstractC3056.m6668(-3540451412790234803L), null, 17);
            AbstractC6313.m11830(objM11392, AbstractC3056.m6668(-3540451365545594547L), null, objM11389);
            Object objM113922 = AbstractC6084.m11392(AbstractC6314.m11833(AbstractC3056.m6668(-3540449634673774259L)), new Object[0]);
            XposedHelpers.callMethod(objM113922, AbstractC3056.m6668(-3540449948206386867L), new Class[]{Integer.TYPE}, new Object[]{8});
            XposedHelpers.callMethod(objM113922, AbstractC3056.m6668(-3540449883781877427L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540451099257622195L))}, new Object[]{objM11392});
            return objM113922;
        } catch (Exception e) {
            Log.d(AbstractC3056.m6668(-3540449823652335283L), String.valueOf(e));
            return null;
        }
    }

    public static Object createPicElement(String str) {
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540447916686855859L), new Class[]{String.class, Boolean.TYPE, Integer.TYPE}, new Object[]{cachePicPath(str), Boolean.TRUE, 0});
    }

    public static Object createPttElement(String str) {
        String strCachePttPath = cachePttPath(str);
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540448118550318771L), new Class[]{String.class, Integer.TYPE, ArrayList.class}, new Object[]{strCachePttPath, Integer.valueOf((int) getDuration(strCachePttPath)), new ArrayList(Arrays.asList((byte) 28, (byte) 26, (byte) 43, (byte) 29, (byte) 31, (byte) 61, (byte) 34, (byte) 49, (byte) 51, (byte) 56, (byte) 52, (byte) 74, (byte) 41, (byte) 62, (byte) 66, (byte) 46, (byte) 25, (byte) 57, (byte) 51, (byte) 70, (byte) 33, (byte) 45, (byte) 39, (byte) 27, (byte) 68, (byte) 58, (byte) 46, (byte) 59, (byte) 59, (byte) 63))});
    }

    public static Object createReplyElement(long j) {
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540448277464108723L), new Class[]{Long.TYPE}, new Object[]{Long.valueOf(j)});
    }

    public static Object createTextElement(String str) {
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540447976816398003L), new Class[]{String.class}, new Object[]{str});
    }

    public static Object createVideoElement(String str) {
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540450777135074995L), new Class[]{String.class}, new Object[]{cacheVideoPath(str)});
    }

    public static long getDuration(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        if (str != null) {
            try {
                try {
                    mediaMetadataRetriever.setDataSource(str);
                } catch (IOException unused) {
                    return 0L;
                }
            } catch (Exception unused2) {
                mediaMetadataRetriever.release();
                return 0L;
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused3) {
                }
                throw th;
            }
        }
        long j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
        try {
            mediaMetadataRetriever.release();
            return j;
        } catch (IOException unused4) {
            return j;
        }
    }

    public static Object createAtTextElement(String str, String str2, int i) {
        return XposedHelpers.callMethod(AbstractC6133.m11554(-3540447603154243251L), AbstractC3056.m6668(-3540447843672411827L), new Class[]{String.class, String.class, Integer.TYPE}, new Object[]{str, str2, Integer.valueOf(i)});
    }
}
