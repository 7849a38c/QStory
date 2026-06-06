package p305;

import android.content.res.AssetFileDescriptor;
import android.graphics.Typeface;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.C0107;
import androidx.compose.ui.text.font.C1979;
import androidx.compose.ui.text.font.C1988;
import androidx.compose.ui.text.font.InterfaceC1972;
import androidx.compose.ui.text.font.InterfaceC1982;
import androidx.profileinstaller.InterfaceC2440;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.load.engine.C2989;
import com.bumptech.glide.load.resource.bitmap.InterfaceC3022;
import de.robv.android.xposed.XC_MethodHook;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocket;
import kotlin.collections.AbstractC4344;
import kotlin.collections.AbstractC4346;
import kotlin.coroutines.InterfaceC4360;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4721;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4722;
import kotlin.text.AbstractC5138;
import lin.xposed.hook.javaplugin.C5553;
import okhttp3.Protocol;
import p000.C6075;
import p000.InterfaceC6080;
import p000.InterfaceC6086;
import p005.C6098;
import p005.C6101;
import p005.C6102;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.InterfaceC6311;
import p218.InterfaceC7968;
import p316.C8672;
import p383.AbstractC9029;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8628 implements InterfaceC4360, InterfaceC1982, InterfaceC1972, InterfaceC2440, InterfaceC7968, InterfaceC3022, InterfaceC6086, InterfaceC6311, InterfaceC6290, InterfaceC4722 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static C8628 f24226;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24227;

    public C8628() {
        this.f24227 = 22;
        new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final void m14287(C6101 c6101) {
        C0107 c0107 = C6101.f16662;
        if (C6101.f16665 == null) {
            C6101.f16665 = new C6101();
            C6102 c6102 = new C6102("Okio Watchdog");
            c6102.setDaemon(true);
            c6102.start();
        }
        long jNanoTime = System.nanoTime();
        long j = c6101.f16653;
        boolean z = c6101.f16655;
        if (j != 0 && z) {
            c6101.f16669 = Math.min(j, c6101.mo11459() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            c6101.f16669 = jNanoTime + j;
        } else {
            if (!z) {
                C5553.m10812();
                return;
            }
            c6101.f16669 = c6101.mo11459();
        }
        C0107 c01072 = C6101.f16662;
        int i = c01072.f314 + 1;
        c01072.f314 = i;
        C6101[] c6101Arr = (C6101[]) c01072.f315;
        if (i == c6101Arr.length) {
            C6101[] c6101Arr2 = new C6101[i * 2];
            AbstractC4346.m8837(0, 0, c6101Arr, 14, c6101Arr2);
            c01072.f315 = c6101Arr2;
        }
        c01072.m346(i, c6101);
        if (c6101.f16667 == 1) {
            C6101.f16663.signal();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static Typeface m14288(String str, C1988 c1988, int i) {
        if (i == 0 && AbstractC4394.m8917(c1988, C1988.f5875) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iM14360 = C8672.m14360(c1988, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iM14360) : Typeface.create(str, iM14360);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static ArrayList m14289(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Protocol) obj) != Protocol.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Protocol) it.next()).getProtocol());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static byte[] m14290(List list) {
        list.getClass();
        C6098 c6098 = new C6098();
        for (String str : m14289(list)) {
            c6098.m11474(str.length());
            c6098.m11498(str);
        }
        return c6098.m11489(c6098.f16656);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static C6101 m14291() throws InterruptedException {
        C0107 c0107 = C6101.f16662;
        C6101 c6101 = ((C6101[]) c0107.f315)[1];
        if (c6101 == null) {
            long jNanoTime = System.nanoTime();
            C6101.f16663.await(C6101.f16664, TimeUnit.MILLISECONDS);
            if (((C6101[]) c0107.f315)[1] != null || System.nanoTime() - jNanoTime < C6101.f16661) {
                return null;
            }
            return C6101.f16665;
        }
        long jNanoTime2 = c6101.f16669 - System.nanoTime();
        if (jNanoTime2 > 0) {
            C6101.f16663.await(jNanoTime2, TimeUnit.NANOSECONDS);
            return null;
        }
        c0107.m343(c6101);
        c6101.f16668 = 2;
        return c6101;
    }

    @Override // p218.InterfaceC7968
    public Object create() {
        return new C2989();
    }

    public String toString() {
        switch (this.f24227) {
            case 3:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    @Override // androidx.compose.ui.text.font.InterfaceC1972
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public Typeface mo3686(C1979 c1979, C1988 c1988, int i) {
        String strConcat = c1979.f5863;
        int i2 = c1988.f5876 / 100;
        if (i2 >= 0 && i2 < 2) {
            strConcat = strConcat.concat("-thin");
        } else if (2 <= i2 && i2 < 4) {
            strConcat = strConcat.concat("-light");
        } else if (i2 != 4) {
            if (i2 == 5) {
                strConcat = strConcat.concat("-medium");
            } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                strConcat = strConcat.concat("-black");
            }
        }
        Typeface typeface = null;
        if (strConcat.length() != 0) {
            Typeface typefaceM14288 = m14288(strConcat, c1988, i);
            if (!AbstractC4394.m8917(typefaceM14288, Typeface.create(Typeface.DEFAULT, C8672.m14360(c1988, i))) && !AbstractC4394.m8917(typefaceM14288, m14288(null, c1988, i))) {
                typeface = typefaceM14288;
            }
        }
        return typeface == null ? m14288(c1979.f5863, c1988, i) : typeface;
    }

    @Override // p000.InterfaceC6086
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public InterfaceC6080 mo11378(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                C5880.m11224(AbstractC9029.m14588(cls, "No OpenSSLSocketImpl superclass of socket of type "));
                return null;
            }
        }
        return new C6075(superclass);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4722
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC4721 mo9277(int i) {
        return ProtoBuf$MemberKind.valueOf(i);
    }

    @Override // p000.InterfaceC6086
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public boolean mo11379(SSLSocket sSLSocket) {
        return AbstractC5138.m10125(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
        View childAt;
        LinearLayout linearLayout = (LinearLayout) AbstractC6313.m11825(LinearLayout.class, methodHookParam.thisObject);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= linearLayout.getChildCount()) {
                childAt = null;
                break;
            }
            childAt = linearLayout.getChildAt(i);
            if ((childAt instanceof TextView) && ((TextView) childAt).getText().toString().equals(AbstractC3056.m6668(-3540531363606449843L))) {
                i2 = i;
            }
            if (childAt instanceof LinearLayout) {
                View childAt2 = ((LinearLayout) childAt).getChildAt(0);
                if (childAt2 instanceof RelativeLayout) {
                    View childAt3 = ((RelativeLayout) childAt2).getChildAt(0);
                    if ((childAt3 instanceof TextView) && ((TextView) childAt3).getText().toString().equals(AbstractC3056.m6668(-3540531359311482547L))) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
        if (childAt == null || i2 == 0) {
            return;
        }
        linearLayout.removeView(childAt);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = AbstractC2904.m6267(linearLayout.getContext(), 16.0f) + layoutParams.topMargin;
        linearLayout.addView(childAt, i2, layoutParams);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC3022
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public void mo6473(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // androidx.compose.ui.text.font.InterfaceC1972
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public Typeface mo3687(C1988 c1988, int i) {
        return m14288(null, c1988, i);
    }

    @Override // androidx.profileinstaller.InterfaceC2440
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public void mo4155(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.InterfaceC3022
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public void mo6474(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // androidx.profileinstaller.InterfaceC2440
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public void mo4159() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p032.InterfaceC6311
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public boolean mo8287(Method method) {
        int i = this.f24227;
        Class<?> cls = Void.TYPE;
        switch (i) {
            case 26:
                if (method.getReturnType() != cls || method.getParameterTypes().length != 1 || !method.getParameterTypes()[0].equals(AbstractC6314.m11833(AbstractC3056.m6668(-3540505447773785779L)))) {
                }
                break;
            default:
                if (method.getReturnType() != cls || method.getParameterTypes().length != 1 || !method.getParameterTypes()[0].equals(AbstractC6314.m11833(AbstractC3056.m6668(-3540505447773785779L)))) {
                }
                break;
        }
        return false;
    }

    public /* synthetic */ C8628(int i) {
        this.f24227 = i;
    }

    public C8628(int[] iArr, int[] iArr2) {
        this.f24227 = 2;
    }
}
