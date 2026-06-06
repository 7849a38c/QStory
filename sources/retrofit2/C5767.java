package retrofit2;

import androidx.activity.AbstractC0053;
import androidx.appcompat.app.C0108;
import androidx.compose.runtime.internal.C1245;
import androidx.compose.ui.graphics.vector.C1562;
import com.bumptech.glide.AbstractC3055;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import lin.xposed.hook.javaplugin.C5553;
import okio.ByteString;
import p005.C6098;
import p013.C6174;
import p015.AbstractC6198;
import p015.AbstractC6203;
import p015.C6192;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6202;
import p015.C6212;
import p015.C6214;
import p015.C6217;
import p015.C6218;
import p015.C6219;
import p017.AbstractC6230;
import p017.AbstractC6235;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: retrofit2.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5767 implements InterfaceC5777 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final InterfaceC5788 f15828;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C6197 f15829;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public Throwable f15830;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public boolean f15831;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public volatile boolean f15832;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public C6174 f15833;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f15834;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Object[] f15835;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C5755 f15836;

    public C5767(C5755 c5755, Object obj, Object[] objArr, C6197 c6197, InterfaceC5788 interfaceC5788) {
        this.f15836 = c5755;
        this.f15834 = obj;
        this.f15835 = objArr;
        this.f15829 = c6197;
        this.f15828 = interfaceC5788;
    }

    @Override // retrofit2.InterfaceC5777
    public final void cancel() {
        C6174 c6174;
        this.f15832 = true;
        synchronized (this) {
            c6174 = this.f15833;
        }
        if (c6174 != null) {
            c6174.cancel();
        }
    }

    public final Object clone() {
        return new C5767(this.f15836, this.f15834, this.f15835, this.f15829, this.f15828);
    }

    @Override // retrofit2.InterfaceC5777
    public final C5754 execute() {
        C6174 c6174M11101;
        synchronized (this) {
            if (this.f15831) {
                throw new IllegalStateException("Already executed.");
            }
            this.f15831 = true;
            c6174M11101 = m11101();
        }
        if (this.f15832) {
            c6174M11101.cancel();
        }
        return m11100(c6174M11101.m11615());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C5754 m11100(C6201 c6201) throws IOException {
        AbstractC6198 abstractC6198 = c6201.f17008;
        C6202 c6202M11649 = c6201.m11649();
        c6202M11649.f17022 = new C5768(abstractC6198.mo11107(), abstractC6198.mo11108());
        C6201 c6201M11651 = c6202M11649.m11651();
        boolean z = c6201M11651.f17002;
        int i = c6201M11651.f17004;
        if (i < 200 || i >= 300) {
            try {
                abstractC6198.mo11109().mo11475(new C6098());
                abstractC6198.mo11107();
                abstractC6198.mo11108();
                if (z) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                return new C5754(c6201M11651, null);
            } finally {
                abstractC6198.close();
            }
        }
        if (i == 204 || i == 205) {
            if (z) {
                return new C5754(c6201M11651, null);
            }
            C5880.m11230("rawResponse must be successful response");
            return null;
        }
        C5769 c5769 = new C5769(abstractC6198);
        try {
            Object objMo4149 = this.f15828.mo4149(c5769);
            if (z) {
                return new C5754(c6201M11651, objMo4149);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = c5769.f15839;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6174 m11101() throws IOException {
        C6174 c6174 = this.f15833;
        if (c6174 != null) {
            return c6174;
        }
        Throwable th = this.f15830;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            C6174 c6174M11102 = m11102();
            this.f15833 = c6174M11102;
            return c6174M11102;
        } catch (IOException | Error | RuntimeException e) {
            AbstractC5784.m11126(e);
            this.f15830 = e;
            throw e;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6174 m11102() {
        C6218 c6218;
        C6219 c6219M11664;
        C5755 c5755 = this.f15836;
        AbstractC5784[] abstractC5784Arr = c5755.f15766;
        Object[] objArr = this.f15835;
        int length = objArr.length;
        if (length != abstractC5784Arr.length) {
            C5880.m11230(AbstractC0053.m147(AbstractC0053.m148(length, "Argument count (", ") doesn't match expected count ("), ")", abstractC5784Arr.length));
            return null;
        }
        C5758 c5758 = new C5758(c5755.f15760, c5755.f15761, c5755.f15759, c5755.f15758, c5755.f15765, c5755.f15764, c5755.f15768, c5755.f15769);
        if (c5755.f15767) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            abstractC5784Arr[i].mo11093(c5758, objArr[i]);
        }
        C6218 c62182 = c5758.f15777;
        if (c62182 != null) {
            c6219M11664 = c62182.m11664();
        } else {
            String str = c5758.f15778;
            C6219 c6219 = c5758.f15779;
            c6219.getClass();
            str.getClass();
            try {
                c6218 = new C6218(0);
                c6218.m11667(c6219, str);
            } catch (IllegalArgumentException unused) {
                c6218 = null;
            }
            c6219M11664 = c6218 != null ? c6218.m11664() : null;
            if (c6219M11664 == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(c6219);
                C5553.m10818(sb, ", Relative: ", c5758.f15778);
                return null;
            }
        }
        AbstractC6203 c5762 = c5758.f15783;
        if (c5762 == null) {
            C4870 c4870 = c5758.f15785;
            if (c4870 != null) {
                c5762 = new C6217((ArrayList) c4870.f14160, (ArrayList) c4870.f14161);
            } else {
                C0108 c0108 = c5758.f15784;
                if (c0108 != null) {
                    ArrayList arrayList2 = (ArrayList) c0108.f318;
                    if (arrayList2.isEmpty()) {
                        C5880.m11233("Multipart body must have at least one part.");
                        return null;
                    }
                    c5762 = new C6212((ByteString) c0108.f319, (C6214) c0108.f320, AbstractC6235.m11711(arrayList2));
                } else if (c5758.f15781) {
                    int i2 = AbstractC6203.f17027;
                    AbstractC6230.m11691(0L, 0L, 0L);
                    c5762 = new C6192(null, 0, new byte[0]);
                }
            }
        }
        C6214 c6214 = c5758.f15782;
        C1562 c1562 = c5758.f15775;
        if (c6214 != null) {
            if (c5762 != null) {
                c5762 = new C5762(c5762, c6214);
            } else {
                c1562.m2830("Content-Type", c6214.f17100);
            }
        }
        C1245 c1245 = c5758.f15776;
        c1245.getClass();
        c1245.f3619 = c6219M11664;
        c1245.f3617 = c1562.m2828().m11678();
        c1245.m2148(c5758.f15780, c5762);
        c1245.f3618 = ((AbstractC3055) c1245.f3618).mo6649(AbstractC4395.f12971.mo8927(C5782.class), new C5782(c5755.f15763, this.f15834, c5755.f15762, arrayList));
        C6195 c6195 = new C6195(c1245);
        C6197 c6197 = this.f15829;
        c6197.getClass();
        return new C6174(c6197, c6195);
    }

    @Override // retrofit2.InterfaceC5777
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final synchronized C6195 mo11103() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return m11101().f16879;
    }

    @Override // retrofit2.InterfaceC5777
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final boolean mo11104() {
        boolean z = true;
        if (this.f15832) {
            return true;
        }
        synchronized (this) {
            try {
                C6174 c6174 = this.f15833;
                if (c6174 == null || !c6174.f16872) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // retrofit2.InterfaceC5777
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void mo11105(InterfaceC5794 interfaceC5794) {
        C6174 c6174;
        Throwable th;
        synchronized (this) {
            try {
                if (this.f15831) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f15831 = true;
                c6174 = this.f15833;
                th = this.f15830;
                if (c6174 == null && th == null) {
                    try {
                        C6174 c6174M11102 = m11102();
                        this.f15833 = c6174M11102;
                        c6174 = c6174M11102;
                    } catch (Throwable th2) {
                        th = th2;
                        AbstractC5784.m11126(th);
                        this.f15830 = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            interfaceC5794.onFailure(this, th);
            return;
        }
        if (this.f15832) {
            c6174.cancel();
        }
        c6174.m11616(new C4870(3, this, interfaceC5794, false));
    }

    @Override // retrofit2.InterfaceC5777
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final InterfaceC5777 mo11106clone() {
        return new C5767(this.f15836, this.f15834, this.f15835, this.f15829, this.f15828);
    }
}
