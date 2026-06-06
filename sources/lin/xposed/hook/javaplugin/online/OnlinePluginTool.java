package lin.xposed.hook.javaplugin.online;

import androidx.compose.runtime.internal.C1245;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import p007.AbstractC6133;
import p013.C6174;
import p015.C6195;
import p015.C6197;
import p015.C6201;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class OnlinePluginTool {
    public String url = AbstractC3056.m6668(-3540430135522250419L);

    public void downloadScript(long j, File file) {
        BufferedOutputStream bufferedOutputStream;
        byte[] bArr;
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (!file.exists()) {
            file.createNewFile();
        }
        C6197 c6197 = new C6197();
        C1245 c1245 = new C1245(6);
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11531(sb, this.url, -3540430444759895731L);
        sb.append(j);
        c1245.m2141(sb.toString());
        C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(c6201M11615.f17008.m11647());
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                bArr = new byte[2048];
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
        while (true) {
            int i = bufferedInputStream.read(bArr);
            if (i == -1) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                bufferedInputStream.close();
                c6201M11615.close();
                return;
            }
            bufferedOutputStream.write(bArr, 0, i);
            bufferedInputStream.close();
            throw th;
        }
    }

    public JSONArray getOnlinePluginList(String str) {
        C6197 c6197 = new C6197(new C6197().m11646());
        C1245 c1245 = new C1245(6);
        c1245.m2141(this.url + AbstractC3056.m6668(-3540430032443035315L) + str);
        c1245.m2148("GET", null);
        c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
        c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
        C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
        JSONObject jSONObjectM6316 = InterfaceC2915.m6316(c6201M11615.f17008.m11648());
        c6201M11615.close();
        return jSONObjectM6316.getJSONArray(AbstractC3056.m6668(-3540469292739088051L));
    }
}
