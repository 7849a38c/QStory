package kotlin.reflect.jvm.internal.impl.descriptors;

import android.text.TextUtils;
import android.util.Log;
import androidx.activity.AbstractC0053;
import androidx.compose.runtime.internal.C1245;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3056;
import io.github.oshai.kotlinlogging.Level;
import io.ktor.util.C4210;
import io.ktor.utils.io.C4247;
import io.modelcontextprotocol.kotlin.sdk.server.C4292;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.Regex;
import p010.AbstractC6151;
import p013.C6174;
import p015.AbstractC6203;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6213;
import p015.C6214;
import p035.AbstractC6336;
import p036.AbstractC6351;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p087.C7064;
import p167.C7694;
import p167.InterfaceC7702;
import p175.AbstractC7734;
import p239.AbstractC8128;
import p249.C8154;
import p249.InterfaceC8155;
import p253.AbstractC8186;
import p316.C8672;
import p331.C8796;
import p342.C8817;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4484 implements InterfaceC7702, InterfaceC8155 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public String f13109;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f13110;

    public C4484() {
        this.f13110 = 6;
        this.f13109 = AbstractC3056.m6668(-3540659134588538547L);
    }

    public String toString() {
        switch (this.f13110) {
            case 0:
                return this.f13109;
            case 1:
                return AbstractC0053.m155(new StringBuilder("<"), this.f13109, '>');
            default:
                return super.toString();
        }
    }

    @Override // p167.InterfaceC7702
    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public boolean mo9054(CharSequence charSequence, int i, int i2, C7694 c7694) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.f13109)) {
            return true;
        }
        c7694.f20887 = (c7694.f20887 & 3) | 4;
        return false;
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public void mo9055(C4292 c4292) {
        m9060(Level.WARN, new C6048(c4292, 7));
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public void mo9056(InterfaceC6539 interfaceC6539) {
        m9060(Level.INFO, new C4247(interfaceC6539, 4));
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public void mo9057(InterfaceC6539 interfaceC6539) {
        m9060(Level.TRACE, new C4247(interfaceC6539, 2));
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public void mo9058(InterfaceC6539 interfaceC6539) {
        m9060(Level.DEBUG, new C4247(interfaceC6539, 5));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public void m9059() {
        Integer num;
        C8796 c8796 = (C8796) new C8817().m14462(C8796.class, AbstractC3056.m6668(-3540432321660604083L));
        C6214 c6214M13678 = null;
        String str = c8796 != null ? c8796.f24763 : null;
        str.getClass();
        C8796 c87962 = (C8796) new C8817().m14462(C8796.class, AbstractC3056.m6668(-3540432321660604083L));
        String str2 = c87962 != null ? c87962.f24764 : null;
        str2.getClass();
        String strM6668 = AbstractC3056.m6668(-3540418921362640563L);
        C6197 c6197 = new C6197(new C6213());
        C1245 c1245 = new C1245(6);
        c1245.m2141(strM6668);
        int i = AbstractC6203.f17027;
        String strM66682 = AbstractC3056.m6668(-3540498958078201523L);
        Regex regex = C6214.f17097;
        try {
            c6214M13678 = AbstractC8186.m13678(AbstractC3056.m6668(-3540458289032875699L));
        } catch (IllegalArgumentException unused) {
        }
        c1245.m2148("POST", C8672.m14358(strM66682, c6214M13678));
        c1245.m2156(str2, str);
        C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
        try {
            JSONObject object = JSONObject.parseObject(AbstractC6351.m11910(c6201M11615.f17008.m11648(), m9064()));
            if (object.getIntValue(AbstractC3056.m6668(-3540433872143797939L)) == 200) {
                JSONObject jSONObject = object.getJSONObject(AbstractC3056.m6668(-3540469292739088051L));
                int intValue = jSONObject.getIntValue(AbstractC3056.m6668(-3540398477318311603L));
                if (AbstractC4394.m8917(jSONObject.getString(AbstractC3056.m6668(-3540525234688118451L)), AbstractC3054.m6612().f24758) && ((num = AbstractC3054.m6612().f24756) == null || intValue != num.intValue())) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(AbstractC3056.m6668(-3540419325089566387L));
                    sb.append(intValue);
                    sb.append(AbstractC3056.m6668(-3540486348054220467L));
                    Integer num2 = AbstractC3054.m6612().f24756;
                    AbstractC3056.m6668(-3540398477318311603L);
                    num2.getClass();
                    sb.append(num2.intValue());
                    AbstractC6151.m11561(sb.toString());
                    Thread.sleep(3000L);
                    AbstractC7734.m13025(AbstractC6336.f17458);
                    System.exit(0);
                    throw new RuntimeException(AbstractC3056.m6668(-3540419273549958835L));
                }
            }
            c6201M11615.close();
        } finally {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void m9060(Level level, InterfaceC6554 interfaceC6554) {
        boolean zIsLoggable;
        level.getClass();
        String str = this.f13109;
        int[] iArr = AbstractC8128.f22443;
        switch (iArr[level.ordinal()]) {
            case 1:
                zIsLoggable = Log.isLoggable(str, 2);
                break;
            case 2:
                zIsLoggable = Log.isLoggable(str, 3);
                break;
            case 3:
                zIsLoggable = Log.isLoggable(str, 4);
                break;
            case 4:
                zIsLoggable = Log.isLoggable(str, 5);
                break;
            case 5:
                zIsLoggable = Log.isLoggable(str, 6);
                break;
            case 6:
                zIsLoggable = false;
                break;
            default:
                C4210.m8621();
        }
        if (zIsLoggable) {
            C8154 c8154 = new C8154();
            interfaceC6554.invoke(c8154);
            switch (iArr[level.ordinal()]) {
                case 1:
                    Log.v(str, c8154.f22499, c8154.f22498);
                    break;
                case 2:
                    Log.d(str, c8154.f22499, c8154.f22498);
                    break;
                case 3:
                    Log.i(str, c8154.f22499, c8154.f22498);
                    break;
                case 4:
                    Log.w(str, c8154.f22499, c8154.f22498);
                    break;
                case 5:
                    Log.e(str, c8154.f22499, c8154.f22498);
                    break;
                case 6:
                    break;
                default:
                    C4210.m8621();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public byte[] m9063(byte[] bArr) {
        AbstractC3056.m6668(-3540716566891220659L);
        bArr.getClass();
        byte[] bArrM11907 = AbstractC6351.m11907(this.f13109, bArr);
        AbstractC3056.m6668(-3540716549711351475L);
        bArrM11907.getClass();
        return bArrM11907;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public String m9064() {
        String str = this.f13109;
        if (str != null) {
            return str;
        }
        try {
            String strM6690 = AbstractC3056.m6690(AbstractC6336.f17461);
            AbstractC3056.m6668(-3540419522658062003L);
            Locale locale = Locale.getDefault();
            AbstractC3056.m6668(-3540422168357916339L);
            locale.getClass();
            String upperCase = strM6690.toUpperCase(locale);
            AbstractC3056.m6668(-3540422099638439603L);
            upperCase.getClass();
            this.f13109 = upperCase;
            return upperCase;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public void mo9065(Throwable th, InterfaceC6539 interfaceC6539) {
        m9060(Level.ERROR, new C7064(interfaceC6539, 2, th));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public byte[] m9067(byte[] bArr) {
        AbstractC3056.m6668(-3540716493876776627L);
        bArr.getClass();
        byte[] bArrM11909 = AbstractC6351.m11909(this.f13109, bArr);
        AbstractC3056.m6668(-3540716476696907443L);
        bArrM11909.getClass();
        return bArrM11909;
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public void mo9068(InterfaceC6539 interfaceC6539) {
        m9060(Level.ERROR, new C4247(interfaceC6539, 3));
    }

    public /* synthetic */ C4484(String str, int i) {
        this.f13110 = i;
        this.f13109 = str;
    }

    public /* synthetic */ C4484(int i) {
        this.f13110 = i;
    }

    @Override // p167.InterfaceC7702
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public Object mo9053() {
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public long m9061(long j) {
        return j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public int m9062(int i) {
        return i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public long m9066(long j) {
        return j;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int m9069(int i) {
        return i;
    }
}
