package p342;

import android.content.Context;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Handler;
import android.util.Log;
import com.bumptech.glide.AbstractC3056;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Ref$IntRef;
import lin.xposed.hook.util.qq.QQNTTroopSettingTool;
import p000.AbstractC6084;
import p087.C7064;
import p089.C7176;
import p162.AbstractC7648;
import p193.C7823;
import p257.AbstractC8207;
import p257.C8194;
import p257.C8204;
import p329.C8783;
import p338.C8806;
import p352.C8869;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子楪兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC8816 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f24805;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f24806;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24807;

    public /* synthetic */ RunnableC8816(C7176 c7176, String str) {
        this.f24807 = 2;
        this.f24806 = c7176;
        this.f24805 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f24807;
        final int i2 = 1;
        Object obj = this.f24806;
        Object obj2 = this.f24805;
        switch (i) {
            case 0:
                Context context = (Context) obj2;
                C7176 c7176 = (C7176) obj;
                Handler handler = AbstractC8813.f24800;
                try {
                    if (((AbstractC7648.m12878(context, AbstractC3056.m6668(-3540719178231336627L)) == 0 || AbstractC7648.m12878(context, AbstractC3056.m6668(-3540719556188458675L)) == 0) ? 1 : 0) == 0) {
                        return;
                    }
                    while (!AbstractC8813.m14457(context)) {
                        Thread.sleep(1000L);
                    }
                    Object systemService = context.getSystemService(AbstractC3056.m6668(-3540416486116183731L));
                    AbstractC3056.m6668(-3540718997842710195L);
                    systemService.getClass();
                    LocationManager locationManager = (LocationManager) systemService;
                    if (!locationManager.isProviderEnabled(AbstractC3056.m6668(-3540719229770944179L)) && !locationManager.isProviderEnabled(AbstractC3056.m6668(-3540719212591074995L))) {
                        return;
                    }
                    while (AbstractC8813.m14457(context)) {
                        Thread.sleep(1800000L);
                        AbstractC8813.f24800.post(new RunnableC8816(c7176, AbstractC8813.m14460(context)));
                        break;
                    }
                    return;
                } catch (Exception e) {
                    AbstractC3056.m6668(-3540424135452937907L);
                    Log.e(e.getClass().getSimpleName(), AbstractC3056.m6668(-3540658760926383795L), e);
                    return;
                }
            case 1:
                Context context2 = (Context) obj2;
                C7064 c7064 = (C7064) obj;
                Handler handler2 = AbstractC8813.f24800;
                try {
                    handler2.post(new RunnableC8816(c7064, 3, AbstractC8813.m14460(context2)));
                    return;
                } catch (Exception e2) {
                    AbstractC3056.m6668(-3540424135452937907L);
                    Log.e(e2.getClass().getSimpleName(), AbstractC3056.m6668(-3540658760926383795L), e2);
                    handler2.post(new RunnableC8815(c7064, i));
                    return;
                }
            case 2:
                ((C7176) obj).invoke((String) obj2);
                return;
            case 3:
                ((C7064) obj2).invoke((String) obj);
                return;
            case 4:
                final List<String> list = (List) obj2;
                Handler handler3 = ((C8869) obj).f25006;
                final Ref$IntRef ref$IntRef = new Ref$IntRef();
                final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                final int i3 = 0;
                for (final String str : list) {
                    int i4 = i3 + 1;
                    final float size = i4 / list.size();
                    final int i5 = 0;
                    handler3.post(new Runnable() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世苏兰哲
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i6 = i5;
                            float f = size;
                            String str2 = str;
                            List list2 = list;
                            int i7 = i3;
                            switch (i6) {
                                case 0:
                                    C8194.m13690(AbstractC3056.m6668(-3540767234620411571L) + (i7 + 1) + '/' + list2.size() + AbstractC3056.m6668(-3540767728541650611L) + str2, f);
                                    break;
                                default:
                                    C8194.m13690(AbstractC3056.m6668(-3540767767196356275L) + (i7 + 1) + '/' + list2.size() + AbstractC3056.m6668(-3540768282592431795L) + str2, f);
                                    break;
                            }
                        }
                    });
                    try {
                        C8806.f24793.getClass();
                        C8806.m14454(str);
                        ref$IntRef.element++;
                    } catch (Exception unused) {
                        ref$IntRef2.element++;
                    }
                    i3 = i4;
                }
                handler3.postDelayed(new Runnable() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世哲苏兰
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i6 = i;
                        Ref$IntRef ref$IntRef3 = ref$IntRef;
                        List list2 = list;
                        Ref$IntRef ref$IntRef4 = ref$IntRef2;
                        switch (i6) {
                            case 0:
                                StringBuilder sb = new StringBuilder();
                                sb.append(AbstractC3056.m6668(-3540767694181912243L));
                                sb.append(AbstractC3056.m6668(-3540565358272597683L) + list2.size() + AbstractC3056.m6668(-3540767681297010355L));
                                sb.append(AbstractC3056.m6668(-3540565293848088243L) + ref$IntRef3.element + AbstractC3056.m6668(-3540565276668219059L));
                                if (ref$IntRef4.element > 0) {
                                    sb.append(AbstractC3056.m6668(-3540565263783317171L) + ref$IntRef4.element + AbstractC3056.m6668(-3540565276668219059L));
                                }
                                String string = sb.toString();
                                if (ref$IntRef4.element <= 0) {
                                    AbstractC8207.m13718(string, WaitDialog$TYPE.SUCCESS, 2500L);
                                } else {
                                    AbstractC8207.m13718(string, WaitDialog$TYPE.WARNING, 3500L);
                                }
                                break;
                            default:
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(AbstractC3056.m6668(-3540768252527660723L));
                                sb2.append(AbstractC3056.m6668(-3540565358272597683L) + list2.size() + AbstractC3056.m6668(-3540768205283020467L));
                                sb2.append(AbstractC3056.m6668(-3540565293848088243L) + ref$IntRef3.element + AbstractC3056.m6668(-3540565276668219059L));
                                if (ref$IntRef4.element > 0) {
                                    sb2.append(AbstractC3056.m6668(-3540565263783317171L) + ref$IntRef4.element + AbstractC3056.m6668(-3540565276668219059L));
                                }
                                String string2 = sb2.toString();
                                if (ref$IntRef4.element <= 0) {
                                    AbstractC8207.m13718(string2, WaitDialog$TYPE.SUCCESS, 2500L);
                                } else {
                                    AbstractC8207.m13718(string2, WaitDialog$TYPE.WARNING, 3500L);
                                }
                                break;
                        }
                    }
                }, 200L);
                return;
            case 5:
                ArrayList arrayList = (ArrayList) obj2;
                C7823 c7823 = (C7823) obj;
                C8194.m13692();
                if (arrayList.isEmpty()) {
                    AbstractC8207.m13717(AbstractC3056.m6668(-3540767775786290867L), WaitDialog$TYPE.WARNING);
                    return;
                }
                C8204 c8204 = new C8204();
                c8204.f22614 = AbstractC3056.m6668(-3540767582512762547L) + arrayList.size() + ')';
                c8204.mo13703();
                c8204.f22626 = AbstractC3056.m6668(-3540767548153024179L);
                c8204.mo13703();
                c8204.mo13702(true);
                c8204.mo13705(new C8783(c7823, arrayList));
                c8204.f22625 = AbstractC3056.m6668(-3540532308499254963L);
                c8204.mo13703();
                c8204.m13713();
                c7823.f21367 = c8204;
                return;
            case 6:
                final List list2 = (List) obj2;
                Handler handler4 = (Handler) ((C7823) obj).f21368;
                final Ref$IntRef ref$IntRef3 = new Ref$IntRef();
                final Ref$IntRef ref$IntRef4 = new Ref$IntRef();
                Iterator it = list2.iterator();
                while (true) {
                    final int i6 = i;
                    if (!it.hasNext()) {
                        handler4.postDelayed(new Runnable() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世哲苏兰
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i62 = i2;
                                Ref$IntRef ref$IntRef32 = ref$IntRef3;
                                List list22 = list2;
                                Ref$IntRef ref$IntRef42 = ref$IntRef4;
                                switch (i62) {
                                    case 0:
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(AbstractC3056.m6668(-3540767694181912243L));
                                        sb.append(AbstractC3056.m6668(-3540565358272597683L) + list22.size() + AbstractC3056.m6668(-3540767681297010355L));
                                        sb.append(AbstractC3056.m6668(-3540565293848088243L) + ref$IntRef32.element + AbstractC3056.m6668(-3540565276668219059L));
                                        if (ref$IntRef42.element > 0) {
                                            sb.append(AbstractC3056.m6668(-3540565263783317171L) + ref$IntRef42.element + AbstractC3056.m6668(-3540565276668219059L));
                                        }
                                        String string = sb.toString();
                                        if (ref$IntRef42.element <= 0) {
                                            AbstractC8207.m13718(string, WaitDialog$TYPE.SUCCESS, 2500L);
                                        } else {
                                            AbstractC8207.m13718(string, WaitDialog$TYPE.WARNING, 3500L);
                                        }
                                        break;
                                    default:
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(AbstractC3056.m6668(-3540768252527660723L));
                                        sb2.append(AbstractC3056.m6668(-3540565358272597683L) + list22.size() + AbstractC3056.m6668(-3540768205283020467L));
                                        sb2.append(AbstractC3056.m6668(-3540565293848088243L) + ref$IntRef32.element + AbstractC3056.m6668(-3540565276668219059L));
                                        if (ref$IntRef42.element > 0) {
                                            sb2.append(AbstractC3056.m6668(-3540565263783317171L) + ref$IntRef42.element + AbstractC3056.m6668(-3540565276668219059L));
                                        }
                                        String string2 = sb2.toString();
                                        if (ref$IntRef42.element <= 0) {
                                            AbstractC8207.m13718(string2, WaitDialog$TYPE.SUCCESS, 2500L);
                                        } else {
                                            AbstractC8207.m13718(string2, WaitDialog$TYPE.WARNING, 3500L);
                                        }
                                        break;
                                }
                            }
                        }, 300L);
                        return;
                    }
                    i = i6 + 1;
                    final String str2 = (String) it.next();
                    final float size2 = i / list2.size();
                    final int i7 = 1;
                    handler4.post(new Runnable() { // from class: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪世苏兰哲
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i62 = i7;
                            float f = size2;
                            String str22 = str2;
                            List list22 = list2;
                            int i72 = i6;
                            switch (i62) {
                                case 0:
                                    C8194.m13690(AbstractC3056.m6668(-3540767234620411571L) + (i72 + 1) + '/' + list22.size() + AbstractC3056.m6668(-3540767728541650611L) + str22, f);
                                    break;
                                default:
                                    C8194.m13690(AbstractC3056.m6668(-3540767767196356275L) + (i72 + 1) + '/' + list22.size() + AbstractC3056.m6668(-3540768282592431795L) + str22, f);
                                    break;
                            }
                        }
                    });
                    try {
                        QQNTTroopSettingTool.quitGroup(str2);
                        ref$IntRef3.element++;
                    } catch (Exception unused2) {
                        ref$IntRef4.element++;
                    }
                }
                break;
            default:
                Resources resources = (Resources) obj2;
                String str3 = (String) obj;
                try {
                    resources.addLoaders(AbstractC6084.f16638);
                    AbstractC6084.m11397(resources, str3);
                    return;
                } catch (IllegalArgumentException e3) {
                    if (!"Cannot modify resource loaders of ResourcesImpl not registered with ResourcesManager".equals(e3.getMessage())) {
                        throw e3;
                    }
                    Log.e("ActivityProxy", Log.getStackTraceString(e3));
                    AbstractC6084.m11397(resources, str3);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC8816(Object obj, int i, Object obj2) {
        this.f24807 = i;
        this.f24805 = obj;
        this.f24806 = obj2;
    }
}
