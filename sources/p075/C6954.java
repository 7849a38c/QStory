package p075;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Path;
import android.util.Log;
import android.view.ViewGroup;
import androidx.appcompat.app.C0108;
import androidx.compose.animation.C0426;
import androidx.compose.animation.core.InterfaceC0335;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.kongzue.dialogx.util.views.InterfaceC3756;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.collections.EmptyList;
import kotlin.coroutines.InterfaceC4360;
import kotlin.io.AbstractC4380;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4721;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4722;
import kotlin.text.AbstractC5131;
import kotlin.text.AbstractC5138;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC6084;
import p010.AbstractC6154;
import p031.C6305;
import p048.C6513;
import p048.C6515;
import p064.C6861;
import p218.InterfaceC7968;
import p222.AbstractC7979;
import p230.InterfaceC8047;
import p232.InterfaceC8059;
import p234.C8077;
import p234.C8079;
import p251.AbstractC8170;
import p257.C8204;
import p286.C8393;
import p286.InterfaceC8387;
import p286.InterfaceC8389;
import p286.InterfaceC8397;
import p315.C8667;
import p324.C8734;
import p332.C8797;
import p333.AbstractC8798;
import p349.C8861;
import retrofit2.C5754;
import retrofit2.InterfaceC5777;
import retrofit2.InterfaceC5794;
import top.suzhelan.qstory.entity.QSResult;

/* JADX INFO: renamed from: 飘花落叶言世楪哲苏子兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C6954 implements InterfaceC4722, InterfaceC7968, InterfaceC8047, InterfaceC8059, InterfaceC8397, InterfaceC4360, InterfaceC3756, InterfaceC8387, InterfaceC5794, InterfaceC0335 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18600;

    public /* synthetic */ C6954(int i) {
        this.f18600 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final void m12231(ViewGroup viewGroup) {
        int i = C8667.f24454;
        viewGroup.removeAllViews();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final float m12232(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            float f7 = fArr2[fArr.length - 1];
            if (f6 == 0.0f) {
                return 0.0f;
            }
            return (f7 / f6) * f;
        }
        if (i2 == -1) {
            float f8 = fArr[0];
            f4 = fArr2[0];
            f5 = f8;
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            float f9 = fArr[i2];
            float f10 = fArr[i];
            f2 = fArr2[i2];
            f3 = f9;
            f4 = fArr2[i];
            f5 = f10;
        }
        return (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2) * fSignum;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static C8734 m12233(File file) {
        ?? arrayList;
        AbstractC3056.m6668(-3540559229354266291L);
        File file2 = new File(file, AbstractC3056.m6668(-3540558941591457459L));
        if (!file2.exists()) {
            String name = file.getName();
            AbstractC3056.m6668(-3540617894312562355L);
            name.getClass();
            return new C8734(name);
        }
        try {
            Charset charset = AbstractC5131.f14688;
            charset.getClass();
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file2), charset);
            try {
                String strM8303 = AbstractC3932.m8303(inputStreamReader);
                inputStreamReader.close();
                JSONObject jSONObject = new JSONObject(strM8303);
                String strOptString = jSONObject.optString(AbstractC3056.m6668(-3540478612818120371L), file.getName());
                AbstractC3056.m6668(-3540559212174397107L);
                strOptString.getClass();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AbstractC3056.m6668(-3540431235033878195L));
                if (jSONArrayOptJSONArray != null) {
                    C6515 c6515M11422 = AbstractC6084.m11422(0, jSONArrayOptJSONArray.length());
                    arrayList = new ArrayList(AbstractC4344.m8832(c6515M11422, 10));
                    Iterator it = c6515M11422.iterator();
                    while (((C6513) it).f17826) {
                        arrayList.add(jSONArrayOptJSONArray.getString(((C6513) it).nextInt()));
                    }
                } else {
                    arrayList = EmptyList.INSTANCE;
                }
                ?? r7 = arrayList;
                String strOptString2 = jSONObject.optString(AbstractC3056.m6668(-3540601551962001075L), AbstractC3056.m6668(-3540498958078201523L));
                AbstractC3056.m6668(-3540559212174397107L);
                strOptString2.getClass();
                String strOptString3 = jSONObject.optString(AbstractC3056.m6668(-3540430771177410227L), AbstractC3056.m6668(-3540498958078201523L));
                AbstractC3056.m6668(-3540559212174397107L);
                strOptString3.getClass();
                int iOptInt = jSONObject.optInt(AbstractC3056.m6668(-3540431273688583859L), 1);
                String strOptString4 = jSONObject.optString(AbstractC3056.m6668(-3540559147749887667L), AbstractC3056.m6668(-3540498958078201523L));
                AbstractC3056.m6668(-3540559212174397107L);
                strOptString4.getClass();
                return new C8734(strOptString, r7, strOptString2, strOptString3, iOptInt, strOptString4);
            } finally {
            }
        } catch (Exception unused) {
            String name2 = file.getName();
            AbstractC3056.m6668(-3540617894312562355L);
            name2.getClass();
            return new C8734(name2);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static List m12234(File file) {
        boolean zM10125;
        AbstractC3056.m6668(-3540559229354266291L);
        if (!file.exists() || !file.isDirectory()) {
            return EmptyList.INSTANCE;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && !AbstractC4394.m8917(file2.getName(), AbstractC3056.m6668(-3540558941591457459L))) {
                    String name = file2.getName();
                    AbstractC3056.m6668(-3540617894312562355L);
                    name.getClass();
                    if (!name.endsWith(AbstractC3056.m6668(-3540471212589469363L))) {
                        arrayList.add(file2);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                File file3 = (File) obj;
                C6954 c6954 = C8734.f24629;
                file3.getClass();
                c6954.getClass();
                Set set = C8734.f24628;
                String lowerCase = AbstractC4380.m8881(file3).toLowerCase(Locale.ROOT);
                AbstractC3056.m6668(-3540423362358824627L);
                lowerCase.getClass();
                if (set.contains(lowerCase)) {
                    zM10125 = true;
                } else {
                    try {
                        zM10125 = AbstractC5138.m10125(AbstractC8170.m13602(file3.getAbsolutePath()), AbstractC3056.m6668(-3540499069747351219L), false);
                    } catch (Exception unused) {
                        zM10125 = false;
                    }
                }
                if (zM10125) {
                    arrayList2.add(obj);
                }
            }
            List listM8817 = AbstractC4343.m8817(arrayList2, new C0426(18));
            if (listM8817 != null) {
                return listM8817;
            }
        }
        return EmptyList.INSTANCE;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static void m12235(File file, C8734 c8734) throws JSONException, IOException {
        AbstractC3056.m6668(-3540559229354266291L);
        file.getClass();
        AbstractC3056.m6668(-3540559139159953075L);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AbstractC3056.m6668(-3540478612818120371L), c8734.f24635);
        jSONObject.put(AbstractC3056.m6668(-3540431235033878195L), new JSONArray((Collection) c8734.f24634));
        jSONObject.put(AbstractC3056.m6668(-3540601551962001075L), c8734.f24633);
        jSONObject.put(AbstractC3056.m6668(-3540430771177410227L), c8734.f24632);
        jSONObject.put(AbstractC3056.m6668(-3540431273688583859L), c8734.f24631);
        jSONObject.put(AbstractC3056.m6668(-3540559147749887667L), c8734.f24630);
        File file2 = new File(file, AbstractC3056.m6668(-3540558941591457459L));
        String string = jSONObject.toString(2);
        AbstractC3056.m6668(-3540421163335569075L);
        string.getClass();
        Charset charset = AbstractC5131.f14688;
        charset.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            AbstractC4380.m8882(fileOutputStream, string, charset);
            fileOutputStream.close();
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[EDGE_INSN: B:92:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085], EDGE_INSN: B:93:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085, LOOP_LABEL: LOOP:2: B:47:0x006e->B:58:0x0085]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a2 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m12236(p166.C7678 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p075.C6954.m12236(飘花落叶言子哲苏兰世楪.飘花落叶言子楪世苏兰哲, android.text.Editable, int, int, boolean):boolean");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static Path m12237(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    @Override // p218.InterfaceC7968
    public Object create() {
        return new ArrayList();
    }

    @Override // retrofit2.InterfaceC5794
    public void onFailure(InterfaceC5777 interfaceC5777, Throwable th) {
        AbstractC3056.m6668(-3540416778173959859L);
        AbstractC3056.m6668(-3540419922090020531L);
        String strM6668 = AbstractC3056.m6668(-3540652872526220979L);
        String str = AbstractC6154.f16778;
        AbstractC6154.m11574(strM6668, th.toString(), th, true);
    }

    @Override // retrofit2.InterfaceC5794
    public void onResponse(InterfaceC5777 interfaceC5777, C5754 c5754) {
        QSResult qSResult;
        AbstractC3056.m6668(-3540416778173959859L);
        AbstractC3056.m6668(-3540416756699123379L);
        if (!c5754.f15757.f17002 || (qSResult = (QSResult) c5754.f15756) == null) {
            return;
        }
        ArrayList arrayList = AbstractC8798.f24772;
        Object data = qSResult.getData();
        AbstractC3056.m6668(-3540652911180926643L);
        data.getClass();
        AbstractC8798.f24772 = new ArrayList((Collection) data);
        new C6861(new C8797(4)).start();
    }

    @Override // androidx.compose.animation.core.InterfaceC0335
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public float mo850(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 3.0d));
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4722
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC4721 mo9277(int i) {
        switch (this.f18600) {
            case 0:
                return ProtoBuf$Modality.valueOf(i);
            default:
                return ProtoBuf$Visibility.valueOf(i);
        }
    }

    @Override // p286.InterfaceC8397
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public EncodeStrategy mo292(C8393 c8393) {
        return EncodeStrategy.SOURCE;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public void m12238() {
        C8204 c8204 = new C8204();
        c8204.f22614 = AbstractC3056.m6668(-3540768200988053171L);
        c8204.mo13703();
        c8204.f22626 = AbstractC3056.m6668(-3540417229145525939L);
        c8204.mo13703();
        c8204.f22625 = AbstractC3056.m6668(-3540417211965656755L);
        c8204.mo13703();
        c8204.m13713();
        C8861.m14505().m14499().mo11105(new C6305(this, c8204, 1));
    }

    @Override // com.kongzue.dialogx.util.views.InterfaceC3756
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public boolean mo8096() {
        return false;
    }

    @Override // p230.InterfaceC8047
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public File mo11638(InterfaceC8389 interfaceC8389) {
        return null;
    }

    @Override // p286.InterfaceC8392
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public boolean mo298(Object obj, File file, C8393 c8393) throws Throwable {
        try {
            AbstractC7979.m13423(((C8079) ((C8077) ((InterfaceC2988) obj).get()).f22284.f20286).f22297.f23224.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public Signature[] mo12239(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // p230.InterfaceC8047
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public void mo11635(InterfaceC8389 interfaceC8389, C0108 c0108) {
    }

    @Override // p286.InterfaceC8387
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo6531(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
