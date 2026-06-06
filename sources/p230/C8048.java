package p230;

import android.app.Activity;
import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import androidx.activity.AbstractC0053;
import androidx.fragment.app.AbstractC2313;
import androidx.lifecycle.AbstractC2402;
import com.alibaba.fastjson2.C2928;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.bumptech.glide.load.resource.bitmap.C3017;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.JsonIOException;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonToken;
import io.ktor.client.plugins.AbstractC3932;
import io.ktor.server.config.ApplicationConfigurationException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC4344;
import kotlin.text.AbstractC5131;
import lin.xposed.hook.view.main.itemview.C5564;
import p000.AbstractC6084;
import p005.InterfaceC6116;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p015.AbstractC6198;
import p015.C6200;
import p015.C6214;
import p048.C6513;
import p048.C6515;
import p075.C6954;
import p075.C6957;
import p087.C7064;
import p175.AbstractC7734;
import p193.C7823;
import p218.AbstractC7966;
import p222.AbstractC7984;
import p226.AbstractC8002;
import p226.C8000;
import p232.C8064;
import p232.C8069;
import p251.C8173;
import p257.C8194;
import p257.C8204;
import p259.C8241;
import p286.C8393;
import p286.InterfaceC8389;
import p352.C8875;
import retrofit2.C5754;
import retrofit2.InterfaceC5777;
import retrofit2.InterfaceC5788;
import retrofit2.InterfaceC5794;
import top.suzhelan.qstory.entity.PayItem;
import top.suzhelan.qstory.entity.QSResult;

/* JADX INFO: renamed from: 飘花落叶言楪世子苏兰哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8048 implements InterfaceC5794, InterfaceC5788 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f22224;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object f22225;

    public C8048(int i) {
        switch (i) {
            case 5:
                this.f22225 = new LinkedHashMap();
                this.f22224 = "";
                break;
            default:
                this.f22225 = new C2928(1000L);
                this.f22224 = AbstractC7966.m13421(10, new C6957(13));
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C3017 m13500(ImageDecoder.Source source, int i, int i2, C8393 c8393) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C8000(i, i2, c8393));
        if (AbstractC8002.m13453(drawableDecodeDrawable)) {
            return new C3017(AbstractC8002.m13443(drawableDecodeDrawable), 2);
        }
        C8173.m13644(drawableDecodeDrawable, "Received unexpected drawable type for animated image, failing: ");
        return null;
    }

    @Override // retrofit2.InterfaceC5794
    public void onFailure(InterfaceC5777 interfaceC5777, Throwable th) {
        AbstractC3056.m6668(-3540416778173959859L);
        AbstractC3056.m6668(-3540419922090020531L);
        C8194.m13692();
        AbstractC6151.m11561(AbstractC3056.m6668(-3540768106498772659L));
        AbstractC6154.m11573(th, AbstractC3056.m6668(-3540768050664197811L));
    }

    @Override // retrofit2.InterfaceC5794
    public void onResponse(InterfaceC5777 interfaceC5777, C5754 c5754) {
        AbstractC3056.m6668(-3540416778173959859L);
        AbstractC3056.m6668(-3540416756699123379L);
        C8194.m13692();
        QSResult qSResult = (QSResult) c5754.f15756;
        if (qSResult == null) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540768106498772659L));
            String strM6668 = AbstractC3056.m6668(-3540768050664197811L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11573(strM6668, AbstractC3056.m6668(-3540443608834657971L));
            return;
        }
        ((C8204) this.f22225).m13712();
        C8044 c8044 = (C8044) this.f22224;
        String msg = qSResult.getMsg();
        AbstractC3056.m6668(-3540419973629628083L);
        msg.getClass();
        Object data = qSResult.getData();
        AbstractC3056.m6668(-3540652911180926643L);
        data.getClass();
        List list = (List) data;
        Activity activityM13018 = AbstractC7734.m13018();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PayItem) it.next()).getName());
        }
        C8204 c8204 = new C8204();
        c8204.f22614 = AbstractC3056.m6668(-3540766848073354931L);
        c8204.mo13703();
        C5564 c5564 = new C5564(activityM13018, arrayList, list, 7);
        c8204.f11592 = c5564;
        if (c8204.f11579) {
            c5564.mo8081(c8204);
        }
        c8204.mo13704(msg);
        c8204.mo13701(AbstractC3056.m6668(-3540766813713616563L), new C8875(c8044, 0));
        c8204.m13713();
    }

    @Override // retrofit2.InterfaceC5788
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public Object mo4149(Object obj) {
        Charset charsetM11658;
        AbstractC6198 abstractC6198 = (AbstractC6198) obj;
        C3252 c3252 = (C3252) this.f22225;
        C6200 c6200 = abstractC6198.f16988;
        if (c6200 == null) {
            InterfaceC6116 interfaceC6116Mo11109 = abstractC6198.mo11109();
            C6214 c6214Mo11107 = abstractC6198.mo11107();
            if (c6214Mo11107 == null || (charsetM11658 = C6214.m11658(c6214Mo11107)) == null) {
                charsetM11658 = AbstractC5131.f14688;
            }
            c6200 = new C6200(interfaceC6116Mo11109, charsetM11658);
            abstractC6198.f16988 = c6200;
        }
        C8241 c8241 = new C8241(c6200);
        Strictness strictness = c3252.f10941;
        if (strictness == null) {
            strictness = Strictness.LEGACY_STRICT;
        }
        c8241.m13796(strictness);
        try {
            Object objMo7336 = ((AbstractC3250) this.f22224).mo7336(c8241);
            if (c8241.m13768() == JsonToken.END_DOCUMENT) {
                return objMo7336;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            abstractC6198.close();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C8048 m13501(String str) {
        String strM8308 = AbstractC3932.m8308((String) this.f22224, str);
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f22225;
        if (linkedHashMap.containsKey(strM8308) || linkedHashMap.containsKey(AbstractC3932.m8308(strM8308, "size"))) {
            return new C8048(linkedHashMap, strM8308);
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public String m13502(InterfaceC8389 interfaceC8389) {
        String str;
        synchronized (((C2928) this.f22225)) {
            str = (String) ((C2928) this.f22225).m6326(interfaceC8389);
        }
        if (str == null) {
            C8049 c8049 = (C8049) ((C7823) this.f22224).acquire();
            try {
                interfaceC8389.mo6410(c8049.f22227);
                byte[] bArrDigest = c8049.f22227.digest();
                char[] cArr = AbstractC7984.f22071;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        byte b = bArrDigest[i];
                        int i2 = b & DefaultClassResolver.NAME;
                        int i3 = i * 2;
                        char[] cArr2 = AbstractC7984.f22072;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
            } finally {
                ((C7823) this.f22224).mo3979(c8049);
            }
        }
        synchronized (((C2928) this.f22225)) {
            ((C2928) this.f22225).m6323(interfaceC8389, str);
        }
        return str;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public ComponentCallbacks2C3063 m13503(Context context, ComponentCallbacks2C3057 componentCallbacks2C3057, AbstractC2402 abstractC2402, AbstractC2313 abstractC2313, boolean z) {
        AbstractC7984.m13433();
        AbstractC7984.m13433();
        HashMap map = (HashMap) this.f22225;
        ComponentCallbacks2C3063 componentCallbacks2C3063 = (ComponentCallbacks2C3063) map.get(abstractC2402);
        if (componentCallbacks2C3063 != null) {
            return componentCallbacks2C3063;
        }
        C8064 c8064 = new C8064(abstractC2402);
        C6954 c6954 = (C6954) this.f22224;
        C6957 c6957 = new C6957(this, abstractC2313);
        c6954.getClass();
        ComponentCallbacks2C3063 componentCallbacks2C30632 = new ComponentCallbacks2C3063(componentCallbacks2C3057, c8064, c6957, context);
        map.put(abstractC2402, componentCallbacks2C30632);
        c8064.mo12251(new C8069(this, abstractC2402));
        if (z) {
            componentCallbacks2C30632.mo6730();
        }
        return componentCallbacks2C30632;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public ArrayList m13504() throws ApplicationConfigurationException {
        Map map = (Map) this.f22225;
        String str = (String) this.f22224;
        String str2 = (String) map.get(AbstractC3932.m8308(str, "size"));
        if (str2 == null) {
            throw new ApplicationConfigurationException(AbstractC0053.m156("Property ", str, ".size not found."));
        }
        C6515 c6515M11422 = AbstractC6084.m11422(0, Integer.parseInt(str2));
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(c6515M11422, 10));
        Iterator it = c6515M11422.iterator();
        while (true) {
            C6513 c6513 = (C6513) it;
            if (!c6513.f17826) {
                return arrayList;
            }
            Object obj = map.get(AbstractC3932.m8308(str, String.valueOf(c6513.nextInt())));
            obj.getClass();
            arrayList.add((String) obj);
        }
    }

    public /* synthetic */ C8048(Object obj, Object obj2) {
        this.f22225 = obj;
        this.f22224 = obj2;
    }

    public C8048(C6954 c6954) {
        this.f22225 = new HashMap();
        this.f22224 = c6954;
    }

    public C8048(Context context, String str, C7064 c7064) {
        context.getClass();
        str.getClass();
        this.f22225 = str;
        this.f22224 = c7064;
    }

    public C8048(LinkedHashMap linkedHashMap, String str) {
        linkedHashMap.getClass();
        str.getClass();
        this.f22225 = linkedHashMap;
        this.f22224 = str;
    }
}
