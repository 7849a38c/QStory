package p342;

import android.content.res.AssetManager;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.equationl.ncnnandroidppocr.C3070;
import com.equationl.ncnnandroidppocr.bean.Device;
import com.equationl.ncnnandroidppocr.bean.DrawModel;
import com.equationl.ncnnandroidppocr.bean.ImageSize;
import com.equationl.ncnnandroidppocr.bean.OcrResult;
import com.equationl.ncnnandroidppocr.bean.OcrTextLineResult;
import com.equationl.ncnnandroidppocr.bean.OcrTextResult;
import com.equationl.ncnnandroidppocr.cpp.OCRNative;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Result;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.javaplugin.bean.OcrText;
import p010.AbstractC6154;
import p035.AbstractC6336;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子楪兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8820 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static volatile C3070 f24811;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8820 f24812;

    static {
        AbstractC3056.m6668(-3540719882605973171L);
        AbstractC3056.m6668(-3540718714374868659L);
        AbstractC3056.m6668(-3540717941280755379L);
        AbstractC3056.m6668(-3540717825316638387L);
        AbstractC3056.m6668(-3540718233338531507L);
        AbstractC3056.m6668(-3540718117374414515L);
        f24812 = new C8820();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final ArrayList m14464(String str) {
        AbstractC3056.m6668(-3540719392979701427L);
        str.getClass();
        if (AbstractC5143.m10164(str)) {
            AbstractC6154.m11573(AbstractC3056.m6668(-3540719848246234803L), AbstractC3056.m6668(-3540719882605973171L));
            return new ArrayList();
        }
        File file = new File(str);
        if (!file.isFile()) {
            AbstractC6154.m11573(AbstractC3056.m6668(-3540719779526758067L) + file.getAbsolutePath(), AbstractC3056.m6668(-3540719882605973171L));
            return new ArrayList();
        }
        C8820 c8820 = f24812;
        C3070 c3070M14466 = f24811;
        if (c3070M14466 != null) {
            c8820.getClass();
        } else {
            synchronized (c8820) {
                c3070M14466 = f24811;
                if (c3070M14466 == null) {
                    c8820.getClass();
                    c3070M14466 = m14466();
                }
            }
        }
        String absolutePath = file.getAbsolutePath();
        AbstractC3056.m6668(-3540580090010422963L);
        absolutePath.getClass();
        OcrResult ocrResultM6904 = c3070M14466.m6904(absolutePath, DrawModel.None);
        if (ocrResultM6904 == null) {
            C5880.m11233(AbstractC3056.m6668(-3540643058525949619L));
            return null;
        }
        List<OcrTextLineResult> textLines = ocrResultM6904.getTextLines();
        ArrayList arrayList = new ArrayList();
        for (OcrTextLineResult ocrTextLineResult : textLines) {
            OcrText ocrText = new OcrText();
            ocrText.text = ocrTextLineResult.getText();
            ocrText.confidence = Float.valueOf(ocrTextLineResult.getConfidence());
            ocrText.orientation = ocrTextLineResult.getOrientation();
            ocrText.points = ocrTextLineResult.getPoints();
            ArrayList arrayList2 = new ArrayList();
            for (OcrTextResult ocrTextResult : ocrTextLineResult.getTextList()) {
                OcrText.OcrTextResult ocrTextResult2 = new OcrText.OcrTextResult();
                ocrTextResult2.text = ocrTextResult.getText();
                ocrTextResult2.confidence = Float.valueOf(ocrTextResult.getConfidence());
                ocrTextResult2.id = ocrTextResult.getId();
                arrayList2.add(ocrTextResult2);
            }
            ocrText.textList = arrayList2;
            arrayList.add(ocrText);
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final String m14465(String str) {
        String text;
        AbstractC3056.m6668(-3540719392979701427L);
        str.getClass();
        if (AbstractC5143.m10164(str)) {
            AbstractC6154.m11573(AbstractC3056.m6668(-3540719848246234803L), AbstractC3056.m6668(-3540719882605973171L));
            return AbstractC3056.m6668(-3540498958078201523L);
        }
        File file = new File(str);
        if (!file.isFile()) {
            AbstractC6154.m11573(AbstractC3056.m6668(-3540719779526758067L) + file.getAbsolutePath(), AbstractC3056.m6668(-3540719882605973171L));
            return AbstractC3056.m6668(-3540498958078201523L);
        }
        C8820 c8820 = f24812;
        C3070 c3070M14466 = f24811;
        if (c3070M14466 != null) {
            c8820.getClass();
        } else {
            synchronized (c8820) {
                c3070M14466 = f24811;
                if (c3070M14466 == null) {
                    c8820.getClass();
                    c3070M14466 = m14466();
                }
            }
        }
        String absolutePath = file.getAbsolutePath();
        AbstractC3056.m6668(-3540580090010422963L);
        absolutePath.getClass();
        OcrResult ocrResultM6904 = c3070M14466.m6904(absolutePath, DrawModel.None);
        String string = (ocrResultM6904 == null || (text = ocrResultM6904.getText()) == null) ? null : AbstractC5143.m10150(text).toString();
        return string == null ? AbstractC3056.m6668(-3540498958078201523L) : string;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C3070 m14466() throws IllegalAccessException, IOException, InvocationTargetException {
        String str = AbstractC6336.f17461;
        str.getClass();
        File file = new File(AbstractC3932.m8321(AbstractC3056.m6668(-3540718473856700083L)));
        if (!file.exists()) {
            file.mkdirs();
        }
        AssetManager assetManager = (AssetManager) AssetManager.class.getDeclaredConstructor(null).newInstance(null);
        Object objInvoke = AssetManager.class.getMethod(AbstractC3056.m6668(-3540718405137223347L), String.class).invoke(assetManager, str);
        Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
        if ((num != null ? num.intValue() : 0) == 0) {
            C5880.m11229(AbstractC3056.m6668(-3540718349302648499L).concat(str));
            return null;
        }
        assetManager.getClass();
        try {
            for (String str2 : AbstractC8186.m13658(AbstractC3056.m6668(-3540717941280755379L), AbstractC3056.m6668(-3540717825316638387L), AbstractC3056.m6668(-3540718233338531507L), AbstractC3056.m6668(-3540718117374414515L))) {
                C8820 c8820 = f24812;
                String str3 = AbstractC3056.m6668(-3540718456676830899L) + str2;
                File file2 = new File(file, str2);
                c8820.getClass();
                InputStream inputStreamOpen = assetManager.open(str3);
                try {
                    AbstractC0455.m1166(file2, inputStreamOpen);
                    AbstractC3065.m6841(inputStreamOpen, null);
                } finally {
                }
            }
            m14467(assetManager);
            C3070 c3070 = new C3070();
            String absolutePath = new File(file, AbstractC3056.m6668(-3540717941280755379L)).getAbsolutePath();
            AbstractC3056.m6668(-3540580090010422963L);
            absolutePath.getClass();
            String absolutePath2 = new File(file, AbstractC3056.m6668(-3540717825316638387L)).getAbsolutePath();
            AbstractC3056.m6668(-3540580090010422963L);
            absolutePath2.getClass();
            String absolutePath3 = new File(file, AbstractC3056.m6668(-3540718233338531507L)).getAbsolutePath();
            AbstractC3056.m6668(-3540580090010422963L);
            absolutePath3.getClass();
            String absolutePath4 = new File(file, AbstractC3056.m6668(-3540718117374414515L)).getAbsolutePath();
            AbstractC3056.m6668(-3540580090010422963L);
            absolutePath4.getClass();
            ImageSize imageSize = ImageSize.Size720;
            Device device = Device.CPU;
            imageSize.getClass();
            device.getClass();
            if (((OCRNative) c3070.f9825.getValue()).loadModelByPath(absolutePath, absolutePath2, absolutePath3, absolutePath4, imageSize.ordinal(), device.ordinal(), true)) {
                f24811 = c3070;
                return c3070;
            }
            ((OCRNative) c3070.f9825.getValue()).release();
            C2632.m5294(AbstractC3056.m6668(-3540718525396307635L));
            return null;
        } catch (Throwable th) {
            m14467(assetManager);
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m14467(AssetManager assetManager) {
        try {
            Result.m8755constructorimpl(AssetManager.class.getMethod(AbstractC3056.m6668(-3540718271993237171L), null).invoke(assetManager, null));
        } catch (Throwable th) {
            Result.m8755constructorimpl(new Result.Failure(th));
        }
    }
}
