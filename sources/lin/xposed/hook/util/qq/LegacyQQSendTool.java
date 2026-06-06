package lin.xposed.hook.util.qq;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.UUID;
import lin.xposed.hook.util.qq.QQSessionUtils;
import p000.AbstractC6084;
import p010.AbstractC6154;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p035.AbstractC6336;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class LegacyQQSendTool {
    static String TAG = AbstractC3056.m6668(-3540455475829296819L);

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class MsgBuilder {
        public static Object builderPic(Object obj, String str) {
            try {
                Object objInvoke = AbstractC6310.m11810(AbstractC6314.m11833(AbstractC3056.m6668(-3540452172999446195L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540525535335829171L)), null, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540512491520151219L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540467737960926899L)), String.class}).invoke(null, QQSessionUtils.LegacyQQ.getAppInterface(), obj, str);
                AbstractC6313.m11832(objInvoke, AbstractC3056.m6668(-3540451945366179507L), AbstractC8186.m13680(new File(str)));
                AbstractC6313.m11832(objInvoke, AbstractC3056.m6668(-3540451928186310323L), AbstractC8186.m13680(new File(str)) + AbstractC3056.m6668(-3540499756942118579L));
                AbstractC6313.m11832(objInvoke, AbstractC3056.m6668(-3540451906711473843L), UUID.randomUUID().toString());
                AbstractC6310.m11813(Void.TYPE, AbstractC3056.m6668(-3540452430697483955L), objInvoke);
                return objInvoke;
            } catch (Exception e) {
                C5880.m11235(e);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String checkAndGetCastPic(String str) {
            File file = new File(str);
            if (file.exists() && file.length() > 128) {
                try {
                    byte[] bArr = new byte[4];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                    if (bArr[0] == 82 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 70) {
                        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
                        String str2 = AbstractC3932.m8321(AbstractC3056.m6668(-3540471109510254259L)) + AbstractC3056.m6668(-3540499374690029235L) + AbstractC8186.m13680(file);
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.PNG, 100, new BufferedOutputStream(new FileOutputStream(str2)));
                        if (new File(str2).length() > 128) {
                            return str2;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return str;
        }
    }

    public static void sendByPicPath(Object obj, String str) {
        sendPic(obj, MsgBuilder.builderPic(obj, MsgBuilder.checkAndGetCastPic(str)));
    }

    public static void sendPic(Object obj, Object obj2) {
        Method methodM11810 = AbstractC6310.m11810(AbstractC6314.m11833(AbstractC3056.m6668(-3540452172999446195L)), Void.TYPE, null, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540512491520151219L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540467737960926899L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540452636855914163L)), Integer.TYPE});
        if (methodM11810 == null) {
            AbstractC6154.m11575(new NullPointerException(AbstractC3056.m6668(-3540452465057222323L)));
        }
        try {
            methodM11810.invoke(null, QQSessionUtils.LegacyQQ.getAppInterface(), obj, obj2, 0);
        } catch (Exception e) {
            AbstractC6154.m11573(e, TAG);
        }
    }

    public static void sendTextMsg(Object obj, String str, ArrayList arrayList) {
        try {
            AbstractC6310.m11817(AbstractC3056.m6668(-3540452172999446195L), null, Void.TYPE, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540512491520151219L)), Context.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540467737960926899L)), String.class, ArrayList.class}).invoke(null, QQSessionUtils.LegacyQQ.getAppInterface(), AbstractC6336.f17458, obj, str, arrayList);
        } catch (Exception e) {
            AbstractC6154.m11573(e, TAG);
        }
    }

    public static void sendVoice(Object obj, String str) {
        try {
            if (!str.contains(AbstractC3056.m6668(-3540455093577207475L) + QQEnvTool.getCurrentUin())) {
                String str2 = Environment.getExternalStorageDirectory() + AbstractC3056.m6668(-3540495513514430131L) + QQEnvTool.getCurrentUin() + AbstractC3056.m6668(-3540493636613721779L) + new File(str).getName();
                AbstractC0455.m1170(str, str2);
                str = str2;
            }
            AbstractC6310.m11810(AbstractC6314.m11833(AbstractC3056.m6668(-3540452172999446195L)), Long.TYPE, null, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540512491520151219L)), AbstractC6314.m11833(AbstractC3056.m6668(-3540467737960926899L)), String.class}).invoke(null, QQSessionUtils.LegacyQQ.getAppInterface(), obj, str);
        } catch (Exception e) {
            AbstractC6154.m11573(e, TAG);
        }
    }

    public static void setPicText(Object obj, String str) {
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540452374862909107L));
            Object objM11826 = AbstractC6313.m11826(clsM11833, AbstractC3056.m6668(-3540452194474282675L), obj);
            if (objM11826 == null) {
                AbstractC6313.m11832(obj, AbstractC3056.m6668(-3540452194474282675L), AbstractC6084.m11392(clsM11833, new Object[0]));
                objM11826 = AbstractC6313.m11826(clsM11833, AbstractC3056.m6668(-3540452194474282675L), obj);
            }
            AbstractC6313.m11832(objM11826, AbstractC3056.m6668(-3540452688395521715L), str);
        } catch (Exception e) {
            C5880.m11235(e);
        }
    }

    public static void sendReplyMsg(Object obj, Object obj2) {
    }
}
