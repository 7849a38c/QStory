package androidx.compose.ui.platform;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.activity.RunnableC0052;
import androidx.collection.C0244;
import androidx.compose.foundation.C1030;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.profileinstaller.AbstractC2442;
import androidx.window.area.C2558;
import bsh.C2632;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3064;
import com.bumptech.glide.C3069;
import com.kongzue.dialogx.dialogs.WaitDialog$TYPE;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4346;
import kotlin.io.C4379;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.reflect.jvm.internal.impl.descriptors.C4484;
import kotlin.sequences.C5114;
import kotlin.sequences.C5115;
import kotlin.text.AbstractC5138;
import lin.xposed.hook.util.qq.Hook_cookie;
import lin.xposed.hook.view.main.MainSettingActivity;
import lin.xposed.hook.view.main.itemview.ClearLoginInformation;
import lin.xposed.hook.view.main.itemview.Update;
import p009.InterfaceC6149;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p024.AbstractC6286;
import p024.AbstractC6287;
import p025.InterfaceC6288;
import p026.AbstractC6292;
import p029.AbstractC6299;
import p035.AbstractC6336;
import p038.C6394;
import p040.AbstractC6426;
import p064.C6861;
import p075.C6954;
import p075.C6957;
import p089.C7176;
import p175.AbstractC7734;
import p251.AbstractC8170;
import p251.C8179;
import p257.AbstractC8207;
import p257.C8194;
import p321.C8714;
import p321.C8715;
import p321.C8717;
import p321.C8718;
import p324.C8735;
import p331.C8795;
import p333.AbstractC8798;
import p335.AbstractC8800;
import p336.AbstractC8801;
import p342.C8817;
import p349.C8861;
import p385.C9090;
import p391.C9111;
import top.suzhelan.plugin.sdk.online.manager.AbstractC5803;
import top.suzhelan.qstory.entity.QSResult;
import top.suzhelan.qstory.ui.activity.SettingActivity;

/* JADX INFO: renamed from: androidx.compose.ui.platform.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1898 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f5564;

    public /* synthetic */ RunnableC1898(int i) {
        this.f5564 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        List listM8804;
        Handler handler;
        RunnableC1898 runnableC1898;
        int i = 2;
        int i2 = 3;
        int i3 = 0;
        boolean zBooleanValue = false;
        switch (this.f5564) {
            case 0:
                C0244 c0244 = ViewTreeObserverOnGlobalLayoutListenerC1884.f5411;
                synchronized (c0244) {
                    try {
                        int i4 = Build.VERSION.SDK_INT;
                        Object[] objArr = c0244.f1005;
                        int i5 = c0244.f1004;
                        if (i4 < 30) {
                            while (i3 < i5) {
                                ViewTreeObserverOnGlobalLayoutListenerC1884 viewTreeObserverOnGlobalLayoutListenerC1884 = (ViewTreeObserverOnGlobalLayoutListenerC1884) objArr[i3];
                                boolean showLayoutBounds = viewTreeObserverOnGlobalLayoutListenerC1884.getShowLayoutBounds();
                                Class cls = ViewTreeObserverOnGlobalLayoutListenerC1884.f5413;
                                viewTreeObserverOnGlobalLayoutListenerC1884.setShowLayoutBounds(AbstractC1916.m3620());
                                if (showLayoutBounds != viewTreeObserverOnGlobalLayoutListenerC1884.getShowLayoutBounds()) {
                                    viewTreeObserverOnGlobalLayoutListenerC1884.post(new RunnableC1897(viewTreeObserverOnGlobalLayoutListenerC1884, i));
                                }
                                i3++;
                            }
                        } else {
                            for (int i6 = 0; i6 < i5; i6++) {
                                ViewTreeObserverOnGlobalLayoutListenerC1884 viewTreeObserverOnGlobalLayoutListenerC18842 = (ViewTreeObserverOnGlobalLayoutListenerC1884) objArr[i6];
                                viewTreeObserverOnGlobalLayoutListenerC18842.post(new RunnableC1897(viewTreeObserverOnGlobalLayoutListenerC18842, i2));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            case 2:
                ClearLoginInformation.getOnClick$lambda$0$0();
                return;
            case 3:
                Update.lambda$detectUpdates$0();
                return;
            case 4:
                int i7 = AbstractC5803.f15915;
                LinkedHashSet linkedHashSet = AbstractC5803.f15914;
                synchronized (linkedHashSet) {
                    listM8804 = AbstractC4343.m8804(linkedHashSet);
                }
                Iterator it = listM8804.iterator();
                while (it.hasNext()) {
                    try {
                        ((C9090) it.next()).m14598(i7);
                    } catch (Exception e) {
                        Log.e("MessageBadgeManager", "Error notifying listener", e);
                    }
                }
                return;
            case 5:
                SettingActivity.onResume$lambda$0();
                return;
            case 6:
                MainSettingActivity.onResume$lambda$0();
                return;
            case 7:
                AbstractC6151.m11561(AbstractC3056.m6668(-3540421008716746419L));
                return;
            case 8:
                C9111 c9111 = AbstractC6286.f17369;
                AbstractC0455.m1152(new C7176(25));
                if (C9111.f25479.length() == 0) {
                    C2632.m5294("storePath is empty(请使用KvHelper.initialize(String path)初始化");
                    return;
                }
                new C8179(C9111.f25479, "DexKitCache").m13648().clear();
                AbstractC6286.m11795(AbstractC3056.m6668(-3540440503573302963L));
                try {
                    c9111.m14638(AbstractC6154.m11576(), AbstractC3056.m6668(-3540440400494087859L));
                    JSONObject jSONObject = new JSONObject();
                    AtomicInteger atomicInteger = new AtomicInteger();
                    LinkedHashMap linkedHashMap = AbstractC6287.f17373;
                    int size = linkedHashMap.size() - 1;
                    for (AbstractC6292 abstractC6292 : linkedHashMap.values()) {
                        int andIncrement = atomicInteger.getAndIncrement();
                        Message message = new Message();
                        message.obj = new int[]{andIncrement, size};
                        AbstractC6286.f17370.sendMessage(message);
                        AbstractC6286.m11795(AbstractC3056.m6668(-3540440374724284083L) + abstractC6292.getItemPath());
                        if (abstractC6292 instanceof InterfaceC6288) {
                            ((InterfaceC6288) abstractC6292).run();
                        }
                        if (abstractC6292 instanceof InterfaceC6149) {
                            InterfaceC6149 interfaceC6149 = (InterfaceC6149) abstractC6292;
                            try {
                                C3069 c3069 = new C3069(2);
                                interfaceC6149.mo11179(c3069);
                                jSONObject.put(abstractC6292.getItemPath(), c3069.m6903());
                            } catch (Exception e2) {
                                abstractC6292.getExceptionCollectionToolInstance().m11799(e2);
                            }
                        }
                    }
                    AbstractC6286.m11795(AbstractC3056.m6668(-3540438682507169459L));
                    c9111.m14638(jSONObject.toString(), AbstractC3056.m6668(-3540440452033695411L));
                    AbstractC6286.f17371.set(false);
                    c9111.m14638(AbstractC6299.f17383 + AbstractC3056.m6668(-3540486348054220467L) + AbstractC6336.f17460, AbstractC3056.m6668(-3540440104141344435L));
                    c9111.m14638(AbstractC6154.m11576(), AbstractC3056.m6668(-3540438609492725427L));
                    Thread.sleep(500L);
                    AbstractC6286.m11795(AbstractC3056.m6668(-3540440520753172147L));
                    break;
                } catch (Exception e3) {
                    XposedBridge.log(e3);
                    AbstractC6154.m11575(e3);
                }
                AbstractC7734.m13025(AbstractC6336.f17458);
                return;
            case 9:
                try {
                    AbstractC8800.f24774.execute(new RunnableC1898(new C6957(), 18));
                    AbstractC3064.m6765();
                    C4484 c4484 = new C4484(i2);
                    int i8 = 24;
                    if (!AbstractC3056.m6668(-3540419153290874547L).equals(c4484.m9064())) {
                        AbstractC6151.m11561(AbstractC3056.m6668(-3540418994377084595L));
                        new C6861(new C2558(i8)).start();
                    }
                    new C6861(new C1030(c4484, i8)).start();
                    ArrayList arrayList = AbstractC8798.f24772;
                    C8861.m14506().m14502().mo11105(new C6954(i8));
                    return;
                } catch (Exception e4) {
                    String strM6668 = AbstractC3056.m6668(-3540506074839010995L);
                    String str = AbstractC6154.f16778;
                    AbstractC6154.m11574(strM6668, e4.toString(), e4, true);
                    return;
                }
            case 10:
                C6394.m11923();
                return;
            case 11:
                AbstractC6426.m11934(false);
                return;
            case 12:
                AbstractC6426.m11934(true);
                return;
            case 13:
                C8735.f24637.getClass();
                File file = new File(C8735.m14403());
                if (!file.exists() || !file.isDirectory()) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1898(14));
                    return;
                }
                ArrayList<File> arrayList2 = new ArrayList();
                ArrayList<File> arrayList3 = new ArrayList();
                FileWalkDirection fileWalkDirection = FileWalkDirection.TOP_DOWN;
                fileWalkDirection.getClass();
                C4379 c4379 = new C4379(file, i3, fileWalkDirection);
                int i9 = 15;
                C5115 c5115 = new C5115(new C5114(c4379, true, new C7176(i9)));
                while (c5115.hasNext()) {
                    arrayList3.add((File) c5115.next());
                }
                if (arrayList3.size() == 0) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1898(i9));
                    return;
                }
                Set setM8852 = AbstractC4346.m8852(new String[]{AbstractC3056.m6668(-3540499756942118579L), AbstractC3056.m6668(-3540565242308480691L), AbstractC3056.m6668(-3540499898676039347L), AbstractC3056.m6668(-3540498043250167475L), AbstractC3056.m6668(-3540497931581017779L), AbstractC3056.m6668(-3540497991710559923L), AbstractC3056.m6668(-3540565233718546099L), AbstractC3056.m6668(-3540565190768873139L)});
                for (File file2 : arrayList3) {
                    String name = file2.getName();
                    AbstractC3056.m6668(-3540617894312562355L);
                    name.getClass();
                    String strM4563 = AbstractC2442.m4563(name, Locale.ROOT, -3540423362358824627L);
                    Set<String> set = setM8852;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        for (String str2 : set) {
                            str2.getClass();
                            if (strM4563.endsWith(str2)) {
                            }
                            break;
                        }
                    }
                    arrayList2.add(file2);
                }
                final int size2 = arrayList2.size();
                if (size2 == 0) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1898(16));
                    return;
                }
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                Handler handler2 = new Handler(Looper.getMainLooper());
                final int i10 = 0;
                for (final File file3 : arrayList2) {
                    int i11 = i10 + 1;
                    final float f = i11 / size2;
                    handler2.post(new Runnable() { // from class: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪兰世苏哲
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8194.m13690(AbstractC3056.m6668(-3540564915890966195L) + (i10 + 1) + '/' + size2 + AbstractC3056.m6668(-3540408033620545203L) + file3.getName(), f);
                        }
                    });
                    try {
                        String strM13602 = AbstractC8170.m13602(file3.getAbsolutePath());
                        if (AbstractC5138.m10125(strM13602, AbstractC3056.m6668(-3540499069747351219L), false)) {
                            File file4 = new File(file3.getParent(), file3.getName() + strM13602);
                            if (file4.exists()) {
                                ref$IntRef2.element++;
                            } else if (file3.renameTo(file4)) {
                                ref$IntRef.element++;
                            } else {
                                ref$IntRef2.element++;
                            }
                        } else {
                            ref$IntRef2.element++;
                        }
                    } catch (Exception unused) {
                        ref$IntRef2.element++;
                    }
                    i10 = i11;
                }
                handler2.post(new RunnableC0052(size2, i2, ref$IntRef2, ref$IntRef));
                return;
            case 14:
                AbstractC8207.m13717(AbstractC3056.m6668(-3540565074804756147L), WaitDialog$TYPE.WARNING);
                return;
            case 15:
                AbstractC8207.m13717(AbstractC3056.m6668(-3540565044739985075L), WaitDialog$TYPE.WARNING);
                return;
            case 16:
                AbstractC8207.m13717(AbstractC3056.m6668(-3540564988905410227L), WaitDialog$TYPE.SUCCESS);
                return;
            case 17:
                int i12 = C8718.f24583;
                try {
                    String str3 = new SimpleDateFormat(AbstractC3056.m6668(-3540413393739730611L), Locale.getDefault()).format(new Date());
                    while (Hook_cookie.getPskey(AbstractC3056.m6668(-3540457511643795123L)) == null) {
                        Thread.sleep(1000L);
                    }
                    String strM14392 = AbstractC3056.m6668(-3540412865458753203L) + str3;
                    LinkedHashMap linkedHashMap2 = AbstractC6287.f17373;
                    C8715 c8715 = (C8715) linkedHashMap2.get(C8715.class);
                    if (c8715 == null ? false : c8715.f17374.booleanValue()) {
                        strM14392 = C8715.m14392();
                    }
                    C8714 c8714 = (C8714) linkedHashMap2.get(C8714.class);
                    if (c8714 != null) {
                        zBooleanValue = c8714.f17374.booleanValue();
                    }
                    String strM14395 = C8718.m14395(strM14392, zBooleanValue);
                    int i13 = C8717.f24582;
                    if (((AbstractC8801) linkedHashMap2.get(C8717.class)).f17374.booleanValue()) {
                        C8717.m14394(strM14395);
                    }
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540412813919145651L));
                    C8194.m13692();
                    return;
                } catch (Exception e5) {
                    AbstractC6154.m11574(AbstractC3056.m6668(-3540413299250450099L), AbstractC3056.m6668(-3540412775264439987L), e5, true);
                    C8194.m13692();
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540412736609734323L) + e5.getMessage());
                    return;
                }
            case 18:
                try {
                    C6957.m12248();
                    Object obj = C8861.m14503().m14489().execute().f15756;
                    obj.getClass();
                    C8795 c8795 = (C8795) ((QSResult) obj).getData();
                    c8795.getClass();
                    AbstractC3056.m6668(-3540653654210268851L);
                    new C8817().m14461(c8795, AbstractC3056.m6668(-3540653632735432371L));
                    if (C6957.m12246()) {
                        return;
                    }
                    C8817 c8817 = new C8817();
                    String strM66682 = AbstractC3056.m6668(-3540432321660604083L);
                    AbstractC3056.m6668(-3540535808897601203L);
                    c8817.f24809.remove(strM66682);
                    C6957.m12248();
                    return;
                } catch (Exception e6) {
                    String strM66683 = AbstractC3056.m6668(-3540440662487092915L);
                    String str4 = AbstractC6154.f16778;
                    AbstractC6154.m11574(strM66683, e6.toString(), e6, true);
                    return;
                }
            case 19:
                int i14 = 21;
                try {
                    try {
                        Update.detectUpdates();
                        C6957.m12247();
                        new Handler(Looper.getMainLooper()).post(new RunnableC1898(20));
                        handler = new Handler(Looper.getMainLooper());
                        runnableC1898 = new RunnableC1898(i14);
                    } catch (Throwable th2) {
                        new Handler(Looper.getMainLooper()).post(new RunnableC1898(i14));
                        throw th2;
                    }
                } catch (Exception e7) {
                    String strM66684 = AbstractC3056.m6668(-3540769648392031923L);
                    String str5 = AbstractC6154.f16778;
                    AbstractC6154.m11574(strM66684, e7.toString(), e7, true);
                    new Handler(Looper.getMainLooper()).post(new RunnableC1898(22));
                    handler = new Handler(Looper.getMainLooper());
                    runnableC1898 = new RunnableC1898(i14);
                }
                handler.post(runnableC1898);
                return;
            case 20:
                AbstractC6151.m11561(AbstractC3056.m6668(-3540767002692177587L));
                return;
            case 21:
                C8194.m13692();
                return;
            default:
                AbstractC6151.m11561(AbstractC3056.m6668(-3540766981217341107L));
                return;
        }
    }

    public /* synthetic */ RunnableC1898(Object obj, int i) {
        this.f5564 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    private final void m3582() {
    }
}
