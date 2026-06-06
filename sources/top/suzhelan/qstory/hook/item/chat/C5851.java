package top.suzhelan.qstory.hook.item.chat;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.InterfaceC0181;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.InterfaceC1333;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.InterfaceC2100;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC2270;
import androidx.core.view.C2225;
import androidx.core.view.C2238;
import androidx.core.view.InterfaceC2205;
import androidx.core.view.RunnableC2280;
import com.alibaba.fastjson2.C2942;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.load.engine.bitmap_recycle.C2973;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC5186;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.C4489;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4483;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4498;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.C4451;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C4588;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C4591;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import lin.xposed.hook.javaplugin.view.C5546;
import lin.xposed.hook.javaplugin.view.C5548;
import p010.AbstractC6154;
import p012.C6161;
import p013.C6172;
import p013.C6176;
import p013.C6178;
import p013.C6179;
import p013.InterfaceC6171;
import p013.InterfaceC6181;
import p017.ThreadFactoryC6229;
import p035.C6337;
import p046.InterfaceC6477;
import p052.InterfaceC6539;
import p079.AbstractC6985;
import p079.C7002;
import p083.C7034;
import p098.C7232;
import p101.InterfaceC7250;
import p107.C7308;
import p155.C7602;
import p155.C7612;
import p166.C7681;
import p167.C7708;
import p177.AbstractC7742;
import p190.C7777;
import p190.C7795;
import p190.MenuC7797;
import p190.ViewOnKeyListenerC7776;
import p193.C7821;
import p193.C7822;
import p201.C7868;
import p205.C7897;
import p205.C7900;
import p205.C7903;
import p210.AbstractC7931;
import p227.C8008;
import p228.C8013;
import p228.C8017;
import p228.C8022;
import p228.C8026;
import p228.InterfaceC8028;
import p228.InterfaceC8029;
import p253.AbstractC8186;
import p257.C8204;
import p286.C8393;
import p286.InterfaceC8392;
import p383.C9019;
import p383.C9022;
import p391.C9111;
import retrofit2.C5754;
import retrofit2.InterfaceC5777;
import retrofit2.InterfaceC5794;
import top.suzhelan.qstory.entity.Notice;
import top.suzhelan.qstory.entity.QSResult;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C5851 implements InterfaceC6181, InterfaceC5794, InterfaceC4491, InterfaceC2100, InterfaceC0181, InterfaceC2205, InterfaceC8029, InterfaceC8392 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Object f16007;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16008;

    public C5851(int i) {
        this.f16008 = i;
        switch (i) {
            case 4:
                TimeUnit.MINUTES.getClass();
                C6161 c6161 = C6161.f16792;
                c6161.getClass();
                this.f16007 = new C6179(c6161);
                break;
            case 11:
                this.f16007 = new C2942();
                break;
            case 15:
                this.f16007 = new C7612(this);
                break;
            case 26:
                this.f16007 = new C5851(28);
                break;
            case 27:
                this.f16007 = new C8013(7);
                break;
            case 28:
                this.f16007 = new C8026(500L);
                break;
            default:
                this.f16007 = new LinkedHashSet();
                break;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    public InterfaceC4483 build() {
        return (C7232) this.f16007;
    }

    @Override // retrofit2.InterfaceC5794
    public void onFailure(InterfaceC5777 interfaceC5777, Throwable th) {
        AbstractC3056.m6668(-3540416735224286899L);
        AbstractC3056.m6668(-3540417254915329715L);
        String strM6668 = AbstractC3056.m6668(-3540417465368727219L);
        String str = AbstractC6154.f16778;
        AbstractC6154.m11574(strM6668, th.toString(), th, true);
    }

    @Override // retrofit2.InterfaceC5794
    public void onResponse(InterfaceC5777 interfaceC5777, C5754 c5754) {
        C6337 c6337 = (C6337) this.f16007;
        AbstractC3056.m6668(-3540416778173959859L);
        AbstractC3056.m6668(-3540416756699123379L);
        QSResult qSResult = (QSResult) c5754.f15756;
        Notice notice = qSResult != null ? (Notice) qSResult.getData() : null;
        if (notice != null) {
            int version = notice.getVersion();
            C9111 c9111 = c6337.f17464;
            String strM6668 = AbstractC3056.m6668(-3540417400944217779L);
            c9111.getClass();
            if (version > c9111.f25480.getInt(strM6668, 0)) {
                DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(AbstractC3056.m6668(-3540417087411605171L));
                StringBuilder sb = new StringBuilder();
                sb.append(notice.getTitle());
                sb.append(AbstractC3056.m6668(-3540498219343826611L));
                sb.append(notice.getContent());
                sb.append(AbstractC3056.m6668(-3540498219343826611L));
                sb.append(notice.getCreateTime().format(dateTimeFormatterOfPattern));
                sb.append(AbstractC3056.m6668(-3540417353699577523L));
                sb.append(notice.getOperator());
                C8204 c8204 = new C8204();
                c8204.f22614 = AbstractC3056.m6668(-3540417332224741043L);
                c8204.mo13703();
                c8204.f22626 = sb;
                c8204.mo13703();
                int i = 1;
                c8204.mo13701(AbstractC3056.m6668(-3540436238670778035L), new C5546(c6337, i, notice));
                String strM66682 = AbstractC3056.m6668(-3540417293570035379L);
                C5548 c5548 = new C5548(i);
                c8204.f22630 = strM66682;
                c8204.f22621 = c5548;
                c8204.mo13703();
                c8204.m13713();
                c8204.mo13702(false);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public void m11193(C9019 c9019) {
        AbstractC3056.m6668(-3540469292739088051L);
        c9019.getClass();
        C5835 c5835 = (C5835) this.f16007;
        ArrayList arrayList = c5835.f15978;
        arrayList.add(c9019);
        c5835.f15975.put(c9019.f25315 + c9019.f25313, c9019);
        c5835.f15980.m14638(arrayList, AbstractC3056.m6668(-3540591699307024051L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public void m11194(C9022 c9022) {
        AbstractC3056.m6668(-3540469292739088051L);
        c9022.getClass();
        C5835 c5835 = (C5835) this.f16007;
        ArrayList arrayList = c5835.f15977;
        arrayList.add(c9022);
        c5835.f15976.put(c9022.f25318 + c9022.f25317, c9022);
        c5835.f15980.m14638(arrayList, AbstractC3056.m6668(-3540591750846631603L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public InterfaceC1333 m11195() {
        C7708 c7708M12967 = C7708.m12967();
        if (c7708M12967.m12970() == 1) {
            return new C7822(true);
        }
        InterfaceC1395 interfaceC1395M2465 = AbstractC1367.m2465(Boolean.FALSE);
        c7708M12967.m12972(new C7821(interfaceC1395M2465, this));
        return interfaceC1395M2465;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public C7602 mo3495(int i) {
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public C7602 mo3496(int i) {
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public long m11196(long j) {
        C2942 c2942 = (C2942) this.f16007;
        c2942.getClass();
        if (C7897.m13310(j) <= 0.0f || C7897.m13309(j) <= 0.0f) {
            AbstractC7931.m13382("maximumVelocity should be a positive value. You specified=" + ((Object) C7897.m13306(j)));
        }
        return AbstractC0455.m1149(((C7308) c2942.f9317).m12481(C7897.m13310(j)), ((C7308) c2942.f9316).m12481(C7897.m13309(j)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public AbstractC6985 m11197(C4451 c4451) {
        C4591 c4591;
        c4451.getClass();
        C4686 c4686M9000 = c4451.m9000();
        if (c4686M9000 == null || LightClassOriginKind.SOURCE != null) {
            Class<?> declaringClass = c4451.f13079.getDeclaringClass();
            C4451 c44512 = declaringClass != null ? new C4451(declaringClass) : null;
            if (c44512 != null) {
                AbstractC6985 abstractC6985M11197 = m11197(c44512);
                InterfaceC7250 interfaceC7250Mo9225 = abstractC6985M11197 != null ? abstractC6985M11197.mo9225() : null;
                InterfaceC4476 interfaceC4476Mo9165 = interfaceC7250Mo9225 != null ? interfaceC7250Mo9225.mo9165(c4451.m8998(), NoLookupLocation.FROM_JAVA_LOADER) : null;
                if (interfaceC4476Mo9165 instanceof AbstractC6985) {
                    return (AbstractC6985) interfaceC4476Mo9165;
                }
            } else if (c4686M9000 != null && (c4591 = (C4591) AbstractC4343.m8830(AbstractC8186.m13659(((C7034) this.f16007).m12347(c4686M9000.m9330())))) != null) {
                C4588 c4588 = c4591.f13392.f13357;
                c4588.getClass();
                return c4588.m9198(c4451.m8998(), c4451);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public boolean mo3497(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override // p013.InterfaceC6181
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C6176 mo11198() {
        return (C6176) this.f16007;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public InterfaceC4491 mo9093(InterfaceC6477 interfaceC6477) {
        interfaceC6477.getClass();
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC4491 mo9094(List list) {
        list.getClass();
        return this;
    }

    @Override // p013.InterfaceC6181
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C6178 mo11199() throws Throwable {
        InterfaceC6171 interfaceC6171M11625;
        IOException iOException = null;
        while (!((C6176) this.f16007).f16895.f16872) {
            try {
                interfaceC6171M11625 = ((C6176) this.f16007).m11625();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    AbstractC5186.m10212(iOException, e);
                }
                if (!((C6176) this.f16007).m11626(null)) {
                    throw iOException;
                }
            }
            if (!interfaceC6171M11625.isReady()) {
                C6172 c6172Mo11603 = interfaceC6171M11625.mo11603();
                if (c6172Mo11603.f16855 == null && c6172Mo11603.f16854 == null) {
                    c6172Mo11603 = interfaceC6171M11625.mo11600();
                }
                InterfaceC6171 interfaceC6171 = c6172Mo11603.f16855;
                Throwable th = c6172Mo11603.f16854;
                if (th != null) {
                    throw th;
                }
                if (interfaceC6171 != null) {
                    ((C6176) this.f16007).f16892.addFirst(interfaceC6171);
                }
            }
            return interfaceC6171M11625.mo11604();
        }
        C5880.m11229("Canceled");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public InterfaceC4491 mo9095(EmptyList emptyList) {
        emptyList.getClass();
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏 */
    public InterfaceC4491 mo9096(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        callableMemberDescriptor$Kind.getClass();
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public InterfaceC4491 mo9099(C4690 c4690) {
        c4690.getClass();
        return this;
    }

    @Override // androidx.appcompat.widget.InterfaceC0181
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public void mo623(MenuC7797 menuC7797, C7795 c7795) {
        ViewOnKeyListenerC7776 viewOnKeyListenerC7776 = (ViewOnKeyListenerC7776) this.f16007;
        Handler handler = viewOnKeyListenerC7776.f21163;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = viewOnKeyListenerC7776.f21161;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC7797 == ((C7777) arrayList.get(i)).f21167) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new RunnableC2280(this, i2 < arrayList.size() ? (C7777) arrayList.get(i2) : null, c7795, menuC7797), menuC7797, SystemClock.uptimeMillis() + 200);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public InterfaceC4491 mo9102(C4489 c4489) {
        c4489.getClass();
        return this;
    }

    @Override // androidx.appcompat.widget.InterfaceC0181
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public void mo625(MenuC7797 menuC7797, MenuItem menuItem) {
        ((ViewOnKeyListenerC7776) this.f16007).f21163.removeCallbacksAndMessages(menuC7797);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public InterfaceC4491 mo9103(InterfaceC4498 interfaceC4498) {
        interfaceC4498.getClass();
        return this;
    }

    @Override // p286.InterfaceC8392
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public boolean mo298(Object obj, File file, C8393 c8393) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        C2973 c2973 = (C2973) this.f16007;
        byte[] bArr = (byte[]) c2973.m6388(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        c2973.m6391(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        c2973.m6391(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                c2973.m6391(bArr);
                return true;
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // androidx.compose.ui.window.InterfaceC2100
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public long mo1616(C7900 c7900, long j, LayoutDirection layoutDirection, long j2) {
        long j3 = ((C7903) ((InterfaceC6539) this.f16007).invoke()).f21881;
        int iM13064 = AbstractC7742.m13064(c7900.f21879 + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), layoutDirection == LayoutDirection.Ltr);
        return (((long) AbstractC7742.m13064(c7900.f21878 + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iM13064) << 32);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public InterfaceC4491 mo9107(AbstractC4881 abstractC4881) {
        abstractC4881.getClass();
        return this;
    }

    @Override // androidx.core.view.InterfaceC2205
    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世 */
    public C2225 mo302(View view, C2225 c2225) {
        C2238 c2238 = c2225.f6520;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f16007;
        if (!Objects.equals(coordinatorLayout.f6403, c2225)) {
            coordinatorLayout.f6403 = c2225;
            boolean z = c2225.m4055() > 0;
            coordinatorLayout.f6402 = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            if (!c2238.mo4009()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = AbstractC2270.f6593;
                    if (childAt.getFitsSystemWindows() && ((C7868) childAt.getLayoutParams()).f21658 != null && c2238.mo4009()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return c2225;
    }

    @Override // p228.InterfaceC8029
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public InterfaceC8028 mo316(C8022 c8022) {
        switch (this.f16008) {
            case 26:
                return new C8008((C5851) this.f16007);
            default:
                return new C8017((C8013) this.f16007, 1);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public InterfaceC4491 mo9097() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public InterfaceC4491 mo9098() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public InterfaceC4491 mo9100() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public InterfaceC4491 mo9101() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public InterfaceC4491 mo9104() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世 */
    public InterfaceC4491 mo9106() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public InterfaceC4491 mo9092(C7002 c7002) {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4491
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public InterfaceC4491 mo9105(Modality modality) {
        return this;
    }

    public /* synthetic */ C5851(Object obj, int i) {
        this.f16008 = i;
        this.f16007 = obj;
    }

    public /* synthetic */ C5851(int i, boolean z) {
        this.f16008 = i;
    }

    public C5851(TextView textView) {
        this.f16008 = 19;
        this.f16007 = new C7681(textView);
    }

    public C5851(EditText editText) {
        this.f16008 = 18;
        this.f16007 = new C4870(editText);
    }

    public C5851(ThreadFactoryC6229 threadFactoryC6229) {
        this.f16008 = 1;
        this.f16007 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactoryC6229);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public void mo3498(int i, C7602 c7602, String str, Bundle bundle) {
    }
}
