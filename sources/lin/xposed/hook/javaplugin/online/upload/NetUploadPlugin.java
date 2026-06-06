package lin.xposed.hook.javaplugin.online.upload;

import android.text.TextUtils;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.runtime.internal.C1245;
import bsh.C2632;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import java.io.File;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.text.Regex;
import lin.xposed.hook.javaplugin.C5553;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import okio.ByteString;
import p005.C6120;
import p013.C6174;
import p015.AbstractC6203;
import p015.C6192;
import p015.C6194;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6212;
import p015.C6214;
import p017.AbstractC6235;
import p036.AbstractC6351;
import p253.AbstractC8186;
import p316.C8672;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class NetUploadPlugin {
    private final String password = AbstractC3056.m6668(-3540430311615909555L);
    private final String url = AbstractC3056.m6668(-3540430135522250419L);
    private final String uploadStateUrl = AbstractC3056.m6668(-3540430736817671859L);
    private final String requestUploadPluginFileUrl = AbstractC3056.m6668(-3540430470529699507L);
    private final String requestTokenUrl = AbstractC3056.m6668(-3540433008855371443L);
    private final String requestUploadPluginInfoUrl = AbstractC3056.m6668(-3540433335272885939L);

    public String requestToken(String str, String str2, int i) {
        C6214 c6214M13678;
        if (TextUtils.isEmpty(str2)) {
            str2 = AbstractC3056.m6668(-3540433691755171507L);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AbstractC3056.m6668(-3540433661690400435L), str);
        jSONObject.put(AbstractC3056.m6668(-3540433610150792883L), str2);
        jSONObject.put(AbstractC3056.m6668(-3540433554316218035L), Integer.valueOf(i));
        C6197 c6197Build = OkHttpClientBuilder.build();
        String strM6668 = AbstractC3056.m6668(-3540433532841381555L);
        Regex regex = C6214.f17097;
        try {
            c6214M13678 = AbstractC8186.m13678(strM6668);
        } catch (IllegalArgumentException unused) {
            c6214M13678 = null;
        }
        String strM11908 = AbstractC6351.m11908(jSONObject.toString(), AbstractC3056.m6668(-3540430311615909555L));
        int i2 = AbstractC6203.f17027;
        C6192 c6192M14358 = C8672.m14358(strM11908, c6214M13678);
        C1245 c1245 = new C1245(6);
        c1245.m2141(AbstractC3056.m6668(-3540433008855371443L));
        c1245.m2148(AbstractC3056.m6668(-3540503356124712627L), c6192M14358);
        c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540434035352555187L));
        c1245.m2156(AbstractC3056.m6668(-3540503828571115187L), AbstractC3056.m6668(-3540433532841381555L));
        c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
        c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
        C6195 c6195 = new C6195(c1245);
        c6197Build.getClass();
        C6201 c6201M11615 = new C6174(c6197Build, c6195).m11615();
        String strReplace = c6201M11615.f17008.m11648().replace(AbstractC3056.m6668(-3540504124923858611L), AbstractC3056.m6668(-3540498958078201523L));
        c6201M11615.close();
        JSONObject jSONObjectM6316 = InterfaceC2915.m6316(AbstractC6351.m11910(strReplace, AbstractC3056.m6668(-3540430311615909555L)));
        if (jSONObjectM6316 == null) {
            C2632.m5294(AbstractC3056.m6668(-3540434000992816819L));
            return null;
        }
        if (jSONObjectM6316.getIntValue(AbstractC3056.m6668(-3540433872143797939L), 403) == 201) {
            return jSONObjectM6316.getString(AbstractC3056.m6668(-3540469292739088051L));
        }
        if (jSONObjectM6316.getIntValue(AbstractC3056.m6668(-3540433872143797939L), 403) != 403) {
            return jSONObjectM6316.getString(AbstractC3056.m6668(-3540432063962566323L));
        }
        C2632.m5294(AbstractC3056.m6668(-3540433850668961459L));
        return null;
    }

    public String requestUploadState(String str) {
        C6214 c6214M13678;
        C6197 c6197Build = OkHttpClientBuilder.build();
        String strM6668 = AbstractC3056.m6668(-3540433532841381555L);
        Regex regex = C6214.f17097;
        try {
            c6214M13678 = AbstractC8186.m13678(strM6668);
        } catch (IllegalArgumentException unused) {
            c6214M13678 = null;
        }
        int i = AbstractC6203.f17027;
        C6192 c6192M14358 = C8672.m14358(AbstractC3056.m6668(-3540498958078201523L), c6214M13678);
        C1245 c1245 = new C1245(6);
        c1245.m2141(AbstractC3056.m6668(-3540430736817671859L));
        c1245.m2156(AbstractC3056.m6668(-3540432321660604083L), str);
        c1245.m2148(AbstractC3056.m6668(-3540503356124712627L), c6192M14358);
        c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540434035352555187L));
        c1245.m2156(AbstractC3056.m6668(-3540503828571115187L), AbstractC3056.m6668(-3540433532841381555L));
        c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
        c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
        C6195 c6195 = new C6195(c1245);
        c6197Build.getClass();
        C6201 c6201M11615 = new C6174(c6197Build, c6195).m11615();
        String strReplace = c6201M11615.f17008.m11648().replace(AbstractC3056.m6668(-3540504124923858611L), AbstractC3056.m6668(-3540498958078201523L));
        c6201M11615.close();
        JSONObject jSONObjectM6316 = InterfaceC2915.m6316(AbstractC6351.m11910(strReplace, AbstractC3056.m6668(-3540430311615909555L)));
        if (jSONObjectM6316 != null) {
            return jSONObjectM6316.getIntValue(AbstractC3056.m6668(-3540433872143797939L), 403) == 200 ? jSONObjectM6316.getString(AbstractC3056.m6668(-3540469292739088051L)) : jSONObjectM6316.getString(AbstractC3056.m6668(-3540432063962566323L));
        }
        C2632.m5294(AbstractC3056.m6668(-3540434000992816819L));
        return null;
    }

    public String uploadPluginFile(String str, File file) {
        C6214 c6214M13678;
        C6197 c6197Build = OkHttpClientBuilder.build();
        String string = UUID.randomUUID().toString();
        string.getClass();
        ByteString.Companion.getClass();
        ByteString byteStringM11517 = C6120.m11517(string);
        C6214 c6214 = C6212.f17057;
        ArrayList arrayList = new ArrayList();
        C6214 c62142 = C6212.f17059;
        c62142.getClass();
        if (!c62142.f17099.equals("multipart")) {
            C5553.m10814(c62142, "multipart != ");
            return null;
        }
        String strM6668 = AbstractC3056.m6668(-3540432313070669491L);
        String name = file.getName();
        int i = AbstractC6203.f17027;
        String strM66682 = AbstractC3056.m6668(-3540432274415963827L);
        Regex regex = C6214.f17097;
        try {
            c6214M13678 = AbstractC8186.m13678(strM66682);
        } catch (IllegalArgumentException unused) {
            c6214M13678 = null;
        }
        arrayList.add(AbstractC0455.m1169(strM6668, name, new C6194(c6214M13678, file)));
        if (arrayList.isEmpty()) {
            C5880.m11233("Multipart body must have at least one part.");
            return null;
        }
        C6212 c6212 = new C6212(byteStringM11517, c62142, AbstractC6235.m11711(arrayList));
        C1245 c1245 = new C1245(6);
        c1245.m2141(AbstractC3056.m6668(-3540430470529699507L));
        c1245.m2148("POST", c6212);
        c1245.m2156(AbstractC3056.m6668(-3540432321660604083L), str);
        c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
        c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
        c1245.m2156(AbstractC3056.m6668(-3540503828571115187L), AbstractC3056.m6668(-3540432167041781427L));
        C6195 c6195 = new C6195(c1245);
        c6197Build.getClass();
        C6201 c6201M11615 = new C6174(c6197Build, c6195).m11615();
        String strM11648 = c6201M11615.f17008.m11648();
        c6201M11615.close();
        JSONObject jSONObjectM6316 = InterfaceC2915.m6316(strM11648);
        if (jSONObjectM6316 != null) {
            return jSONObjectM6316.getIntValue(AbstractC3056.m6668(-3540433872143797939L), 403) == 200 ? jSONObjectM6316.getString(AbstractC3056.m6668(-3540469292739088051L)) : jSONObjectM6316.getString(AbstractC3056.m6668(-3540432063962566323L));
        }
        C2632.m5294(AbstractC3056.m6668(-3540434000992816819L));
        return null;
    }

    public String uploadPluginInfo(String str, PluginInfo pluginInfo) {
        C6214 c6214M13678;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AbstractC3056.m6668(-3540495766917500595L), pluginInfo.getPluginID());
        jSONObject.put(AbstractC3056.m6668(-3540432029602827955L), pluginInfo.getPluginName());
        jSONObject.put(AbstractC3056.m6668(-3540431982358187699L), pluginInfo.getPluginAuthor());
        jSONObject.put(AbstractC3056.m6668(-3540431926523612851L), pluginInfo.getPluginVersion());
        jSONObject.put(AbstractC3056.m6668(-3540431883573939891L), pluginInfo.getPluginDesc());
        jSONObject.put(AbstractC3056.m6668(-3540432386085113523L), pluginInfo.getDate());
        C6197 c6197Build = OkHttpClientBuilder.build();
        String strM6668 = AbstractC3056.m6668(-3540433532841381555L);
        Regex regex = C6214.f17097;
        try {
            c6214M13678 = AbstractC8186.m13678(strM6668);
        } catch (IllegalArgumentException unused) {
            c6214M13678 = null;
        }
        int i = AbstractC6203.f17027;
        C6192 c6192M14358 = C8672.m14358(AbstractC6351.m11908(jSONObject.toString(), AbstractC3056.m6668(-3540430311615909555L)), c6214M13678);
        C1245 c1245 = new C1245(6);
        c1245.m2141(AbstractC3056.m6668(-3540433335272885939L));
        c1245.m2148(AbstractC3056.m6668(-3540503356124712627L), c6192M14358);
        c1245.m2156(AbstractC3056.m6668(-3540503828571115187L), AbstractC3056.m6668(-3540433532841381555L));
        c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
        c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
        c1245.m2156(AbstractC3056.m6668(-3540432321660604083L), str);
        C6195 c6195 = new C6195(c1245);
        c6197Build.getClass();
        C6201 c6201M11615 = new C6174(c6197Build, c6195).m11615();
        String strReplace = c6201M11615.f17008.m11648().replace(AbstractC3056.m6668(-3540504124923858611L), AbstractC3056.m6668(-3540498958078201523L));
        c6201M11615.close();
        JSONObject jSONObjectM6316 = InterfaceC2915.m6316(AbstractC6351.m11910(strReplace, AbstractC3056.m6668(-3540430311615909555L)));
        if (jSONObjectM6316 != null) {
            return jSONObjectM6316.getIntValue(AbstractC3056.m6668(-3540433872143797939L), 403) == 200 ? jSONObjectM6316.getString(AbstractC3056.m6668(-3540469292739088051L)) : jSONObjectM6316.getString(AbstractC3056.m6668(-3540432063962566323L));
        }
        C2632.m5294(AbstractC3056.m6668(-3540434000992816819L));
        return null;
    }
}
