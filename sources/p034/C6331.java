package p034;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.RunnableC2346;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.util.qq.QQEnvTool;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p035.AbstractC6336;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰苏子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6331 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static int f17450;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static int f17451;

    static {
        AbstractC3056.m6668(-3540475524736634547L);
        f17451 = 0;
        f17450 = 1;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m11885(String str) {
        StringBuilder sbM11553 = AbstractC6133.m11553(str, new SimpleDateFormat(AbstractC3056.m6668(-3540475060880166579L)).format(new Date()));
        int i = f17450;
        f17450 = i + 1;
        String strValueOf = String.valueOf(i);
        int length = (28 - sbM11553.length()) - strValueOf.length();
        for (int i2 = 0; i2 < length; i2++) {
            sbM11553.append(AbstractC3056.m6668(-3540499731172314803L));
        }
        sbM11553.append(strValueOf);
        return sbM11553.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static String m11886(String str, String str2) {
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540474369390431923L));
        try {
            new Hook_cookie();
            return (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540477191183945395L), XposedHelpers.callMethod(AbstractC6084.m11389(new Object[]{AbstractC6336.f17458}, new Class[]{Context.class}, clsM11833), AbstractC3056.m6668(-3540474502534418099L), new Class[]{String.class, String.class, Integer.TYPE, String.class, String.class, String.class}, new Object[]{Hook_cookie.getMyuin(), str2, Integer.valueOf(f17451), str, Hook_cookie.getPskey(AbstractC3056.m6668(-3540474489649516211L)), (String) XposedHelpers.callMethod(QQEnvTool.getQRouteApi(AbstractC6314.m11833(AbstractC3056.m6668(-3540474193296772787L))), AbstractC3056.m6668(-3540474536894156467L), new Object[0])}));
        } catch (Exception e) {
            e.printStackTrace();
            Log.d(AbstractC3056.m6668(-3540477156824207027L), String.valueOf(e));
            String strM6668 = AbstractC3056.m6668(-3540475073765068467L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static String m11887(String str, String str2) {
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540474369390431923L));
            return (String) AbstractC6313.m11826(null, AbstractC3056.m6668(-3540477049450024627L), XposedHelpers.callMethod(AbstractC6084.m11389(new Object[]{AbstractC6336.f17458}, new Class[]{Context.class}, clsM11833), AbstractC3056.m6668(-3540477062334926515L), new Class[]{String.class, String.class, Integer.TYPE, String.class}, new Object[]{QQEnvTool.getCurrentUin(), str2, Integer.valueOf(f17451), str}));
        } catch (Throwable th) {
            String strM6668 = AbstractC3056.m6668(-3540475073765068467L);
            Exception exc = th;
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, exc.toString(), exc, true);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static byte[] m11888(byte[] bArr) throws Throwable {
        ?? r2;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ?? length = bArr.length + 4;
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(length);
            try {
                try {
                    length = new DataOutputStream(byteArrayOutputStream2);
                    try {
                        length.writeInt(bArr.length + 4);
                        length.write(bArr);
                        byte[] byteArray = byteArrayOutputStream2.toByteArray();
                        try {
                            byteArrayOutputStream2.close();
                            length.close();
                            return byteArray;
                        } catch (Exception unused) {
                            return byteArray;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        try {
                            byteArrayOutputStream2.close();
                            length.close();
                        } catch (Exception unused2) {
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    length = 0;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    r2 = length;
                    try {
                        byteArrayOutputStream.close();
                        r2.close();
                    } catch (Exception unused3) {
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                r2 = length;
                byteArrayOutputStream.close();
                r2.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            r2 = 0;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String m11889(String str, String str2) {
        try {
            if (Thread.currentThread().getName().equals(AbstractC3056.m6668(-3540475529031601843L))) {
                StringBuilder sb = new StringBuilder();
                Thread thread = new Thread(new RunnableC2346(sb, str, str2, 6));
                thread.start();
                thread.join();
                return sb.toString();
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(AbstractC3056.m6668(-3540475524736634547L)).openConnection();
            httpURLConnection.setRequestProperty(AbstractC3056.m6668(-3540470100192939699L), AbstractC3056.m6668(-3540475760959835827L));
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            String str3 = AbstractC3056.m6668(-3540475696535326387L) + m11886(str, AbstractC3056.m6668(-3540475636405784243L));
            String strM6668 = AbstractC3056.m6668(-3540473677900697267L) + f17451;
            if (str2.startsWith(AbstractC3056.m6668(-3540473652130893491L)) && str2.length() > 12) {
                strM6668 = AbstractC3056.m6668(-3540499731172314803L);
            }
            outputStream.write(((str3 + AbstractC3056.m6668(-3540473626361089715L) + strM6668 + AbstractC3056.m6668(-3540474124577296051L) + m11885(QQEnvTool.getCurrentUin())) + AbstractC3056.m6668(-3540474090217557683L) + str2).getBytes(StandardCharsets.UTF_8));
            outputStream.flush();
            InputStream inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    return m11887(new String(byteArrayOutputStream.toByteArray()), AbstractC3056.m6668(-3540474077332655795L));
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e) {
            String strM66682 = AbstractC3056.m6668(-3540475073765068467L);
            String str4 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM66682, e.toString(), e, true);
            return null;
        }
    }
}
