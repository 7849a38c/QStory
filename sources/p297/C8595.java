package p297;

import androidx.compose.animation.core.C0318;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.AbstractC2866;
import com.android.dx.cf.attrib.AttCode;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import lin.xposed.hook.javaplugin.C5553;
import net.bytebuddy.pool.TypePool;
import p251.C8173;
import p283.C8378;

/* JADX INFO: renamed from: 飘花落叶言楪子苏兰世哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8595 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f23969;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f23970;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f23971;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8599 f23972 = new C8599(this);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f23973;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Function f23974;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int[] f23975;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f23976;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public C8592 f23977;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public C8592 f23978;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C0318 f23979;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C0318 f23980;

    public C8595(Function function) {
        this.f23974 = function;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8592 m14190(int i, String str, String str2) {
        C8592 c8592 = new C8592(this.f23972, str, str2, i);
        if (this.f23977 == null) {
            this.f23977 = c8592;
        } else {
            this.f23978.f23941 = c8592;
        }
        this.f23978 = c8592;
        return c8592;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14191(String str, String str2) {
        C0318 c0318 = new C0318();
        C8599 c8599 = this.f23972;
        c0318.f1072 = c8599.m14207(str);
        c0318.f1070 = c8599.m14207(str2);
        if (this.f23979 == null) {
            this.f23979 = c0318;
        } else {
            this.f23980.f1071 = c0318;
        }
        this.f23980 = c0318;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14192(String str, String str2, String[] strArr) {
        this.f23973 = 52;
        this.f23971 = 49;
        C8599 c8599 = this.f23972;
        c8599.f24064 = str;
        this.f23970 = c8599.m14206(7, str).f23132;
        this.f23969 = str2 == null ? 0 : c8599.m14206(7, str2).f23132;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.f23976 = length;
        this.f23975 = new int[length];
        for (int i = 0; i < this.f23976; i++) {
            this.f23975[i] = c8599.m14206(7, strArr[i]).f23132;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final byte[] m14193() {
        int i;
        int i2 = (this.f23976 * 2) + 24;
        int i3 = 0;
        for (C0318 c0318 = this.f23979; c0318 != null; c0318 = (C0318) c0318.f1071) {
            i3++;
            i2 += 8;
        }
        C8592 c8592 = this.f23977;
        int i4 = 0;
        while (true) {
            int i5 = 8;
            if (c8592 == null) {
                C8599 c8599 = this.f23972;
                int i6 = i2 + c8599.f24060.f23198;
                int i7 = c8599.f24061;
                if (i7 > 65535) {
                    C8173.m13638(i7, c8599.f24064, ", constantPoolCount ", "Class too large: ");
                    return null;
                }
                C8378 c8378 = new C8378(i6);
                c8378.m13921(-889275714);
                c8378.m13921(this.f23973);
                c8378.m13920(i7);
                C8378 c83782 = c8599.f24060;
                c8378.m13914(c83782.f23199, c83782.f23198);
                c8378.m13920(this.f23971);
                c8378.m13920(this.f23970);
                c8378.m13920(this.f23969);
                c8378.m13920(this.f23976);
                for (int i8 = 0; i8 < this.f23976; i8++) {
                    c8378.m13920(this.f23975[i8]);
                }
                c8378.m13920(i3);
                for (C0318 c03182 = this.f23979; c03182 != null; c03182 = (C0318) c03182.f1071) {
                    c8378.m13920(1);
                    c8378.m13920(c03182.f1072);
                    c8378.m13920(c03182.f1070);
                    c8378.m13920(0);
                }
                c8378.m13920(i4);
                boolean z = false;
                for (C8592 c85922 = this.f23977; c85922 != null; c85922 = c85922.f23941) {
                    z |= c85922.f23946;
                    C8599 c85992 = c85922.f23940;
                    c8378.m13920(c85922.f23939);
                    c8378.m13920(c85922.f23938);
                    c8378.m13920(c85922.f23936);
                    C8378 c83783 = c85922.f23954;
                    c8378.m13920(c83783.f23198 > 0 ? 1 : 0);
                    int i9 = c83783.f23198;
                    if (i9 > 0) {
                        int i10 = i9 + 12;
                        C8378 c83784 = c85922.f23952;
                        if (c83784 != null) {
                            i10 += c83784.f23198 + 8;
                            i = 1;
                        } else {
                            i = 0;
                        }
                        c8378.m13920(c85992.m14207(AttCode.ATTRIBUTE_NAME));
                        c8378.m13921(i10);
                        c8378.m13920(c85922.f23949);
                        c8378.m13920(c85922.f23953);
                        c8378.m13921(c83783.f23198);
                        c8378.m13914(c83783.f23199, c83783.f23198);
                        c8378.m13920(0);
                        c8378.m13920(i);
                        if (c85922.f23952 != null) {
                            c8378.m13920(c85992.m14207("StackMapTable"));
                            c8378.m13921(c85922.f23952.f23198 + 2);
                            c8378.m13920(c85922.f23951);
                            C8378 c83785 = c85922.f23952;
                            c8378.m13914(c83785.f23199, c83785.f23198);
                        }
                    }
                }
                c8378.m13920(0);
                if (!z) {
                    return c8378.f23199;
                }
                C5553.m10824();
                return null;
            }
            i4++;
            C8599 c85993 = c8592.f23940;
            C8378 c83786 = c8592.f23954;
            int i11 = c83786.f23198;
            if (i11 > 0) {
                if (i11 > 65535) {
                    throw new JSONException("Method too large: " + c85993.f24064 + "." + c8592.f23937 + " " + c8592.f23950 + ", length " + c83786.f23198);
                }
                c85993.m14207(AttCode.ATTRIBUTE_NAME);
                int i12 = c83786.f23198 + 26;
                if (c8592.f23952 != null) {
                    c85993.m14207("StackMapTable");
                    i5 = c8592.f23952.f23198 + 8 + i12;
                } else {
                    i5 = i12;
                }
            }
            i2 += i5;
            c8592 = c8592.f23941;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Class m14194(String str) {
        str.getClass();
        switch (str) {
            case "java/util/List":
                return List.class;
            case "java/util/ArrayList":
                return ArrayList.class;
            case "java/lang/Object":
                return Object.class;
            default:
                String strReplace = str.replace('/', TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH);
                Function function = this.f23974;
                Class cls = function != null ? (Class) function.apply(strReplace) : null;
                return cls == null ? AbstractC2866.m5884(strReplace) : cls;
        }
    }
}
