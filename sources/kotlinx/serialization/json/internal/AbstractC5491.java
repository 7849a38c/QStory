package kotlinx.serialization.json.internal;

import androidx.activity.AbstractC0053;
import androidx.compose.runtime.internal.C1245;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.jvm.internal.C4396;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlin.text.AbstractC5138;
import kotlinx.serialization.json.JsonDecodingException;
import net.bytebuddy.pool.TypePool;
import p087.C7084;
import p087.C7123;
import p088.AbstractC7144;
import p088.AbstractC7155;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p088.C7148;
import p088.C7153;
import p088.C7157;
import p088.C7159;
import p088.C7173;
import p088.InterfaceC7174;
import p089.InterfaceC7180;
import p090.InterfaceC7183;
import p090.InterfaceC7185;
import p091.C7188;
import p091.C7189;
import p091.C7192;
import p091.C7194;
import p091.InterfaceC7187;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5491 implements InterfaceC7174, InterfaceC7183, InterfaceC7185 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final C7173 f15177;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final String f15178;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public boolean f15179;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final AbstractC7155 f15180;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ArrayList f15181 = new ArrayList();

    public AbstractC5491(AbstractC7155 abstractC7155, String str) {
        this.f15180 = abstractC7155;
        this.f15178 = str;
        this.f15177 = abstractC7155.f19132;
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪 */
    public final boolean mo6861(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return m10665(m10649(interfaceC7187, i));
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏 */
    public final byte mo6862(C7123 c7123, int i) {
        c7123.getClass();
        return m10662(m10649(c7123, i));
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲 */
    public final InterfaceC7183 mo6863(C7123 c7123, int i) {
        c7123.getClass();
        return m10661(m10649(c7123, i), c7123.mo12357(i));
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪 */
    public final double mo6864(C7123 c7123, int i) {
        c7123.getClass();
        return m10659(m10649(c7123, i));
    }

    @Override // p088.InterfaceC7174
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final AbstractC7155 mo10643() {
        return this.f15180;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0093  */
    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo10644(p089.InterfaceC7180 r15) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.AbstractC5491.mo10644(飘花落叶言世苏兰子楪哲.飘花落叶言子楪世苏哲兰):java.lang.Object");
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏 */
    public boolean mo6865() {
        return !(m10664() instanceof C7159);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public final void m10645(AbstractC7144 abstractC7144, String str, String str2) {
        String str3 = "Failed to parse literal '" + abstractC7144 + "' as " + (AbstractC5138.m10125(str, "i", false) ? "an " : "a ").concat(str) + " value";
        String strM10650 = m10650(str2);
        String string = this.f15180.f19132.f19165 ? AbstractC5506.m10694(-1, m10664().toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(str3, strM10650, null, -1, string), str3, -1, strM10650, string, null);
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪 */
    public final char mo6866(C7123 c7123, int i) {
        c7123.getClass();
        return m10663(m10649(c7123, i));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final String m10646() {
        ArrayList arrayList = this.f15181;
        return arrayList.isEmpty() ? "$" : AbstractC4343.m8813(arrayList, ".", "$.", null, null, 60);
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲 */
    public final String mo6867() {
        return m10656(m10647());
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final Object m10647() {
        ArrayList arrayList = this.f15181;
        Object objRemove = arrayList.remove(AbstractC8186.m13672(arrayList));
        this.f15179 = true;
        return objRemove;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public abstract AbstractC7172 mo10648();

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final int mo6868() {
        return m10660(m10647());
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final String m10649(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        String strMo10657 = mo10657(interfaceC7187, i);
        strMo10657.getClass();
        return strMo10657;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public final String m10650(String str) {
        str.getClass();
        return m10646() + TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH + str;
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲 */
    public final long mo6869() {
        return m10654(m10647());
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪 */
    public final short mo6870(C7123 c7123, int i) {
        c7123.getClass();
        return m10653(m10649(c7123, i));
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰 */
    public final float mo6871(C7123 c7123, int i) {
        c7123.getClass();
        return m10658(m10649(c7123, i));
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲 */
    public final int mo6872(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return m10660(m10649(interfaceC7187, i));
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰 */
    public final int mo6873(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        String str = (String) m10647();
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        String strMo12356 = interfaceC7187.mo12356();
        boolean z = abstractC7172Mo10651 instanceof AbstractC7144;
        AbstractC7155 abstractC7155 = this.f15180;
        if (z) {
            return AbstractC5506.m10699(interfaceC7187, abstractC7155, ((AbstractC7144) abstractC7172Mo10651).mo12397(), "");
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
        String strM146 = AbstractC0053.m146(sb, " as the serialized body of ", strMo12356);
        String strM10650 = m10650(str);
        String string = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(strM146, strM10650, null, -1, string), strM146, -1, strM10650, string, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public abstract AbstractC7172 mo10651(String str);

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Object mo6874(InterfaceC7187 interfaceC7187, int i, InterfaceC7180 interfaceC7180, Object obj) {
        interfaceC7187.getClass();
        interfaceC7180.getClass();
        this.f15181.add(m10649(interfaceC7187, i));
        interfaceC7180.getClass();
        Object objMo10644 = mo10644(interfaceC7180);
        if (!this.f15179) {
            m10647();
        }
        this.f15179 = false;
        return objMo10644;
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final Object mo6875(InterfaceC7187 interfaceC7187, int i, InterfaceC7180 interfaceC7180, Object obj) {
        interfaceC7187.getClass();
        interfaceC7180.getClass();
        this.f15181.add(m10649(interfaceC7187, i));
        Object objMo10644 = (interfaceC7180.getDescriptor().mo12384() || mo6865()) ? mo10644(interfaceC7180) : null;
        if (!this.f15179) {
            m10647();
        }
        this.f15179 = false;
        return objMo10644;
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC7185 mo6876(InterfaceC7187 interfaceC7187) {
        String string;
        interfaceC7187.getClass();
        AbstractC7172 abstractC7172M10664 = m10664();
        AbstractC4921 kind = interfaceC7187.getKind();
        boolean zM8917 = AbstractC4394.m8917(kind, C7194.f19211);
        AbstractC7155 abstractC7155 = this.f15180;
        if (zM8917 || (kind instanceof C7189)) {
            String strMo12356 = interfaceC7187.mo12356();
            if (abstractC7172M10664 instanceof C7153) {
                return new C5503(abstractC7155, (C7153) abstractC7172M10664);
            }
            StringBuilder sb = new StringBuilder("Expected ");
            C4396 c4396 = AbstractC4395.f12971;
            sb.append(c4396.mo8927(C7153.class).getSimpleName());
            sb.append(", but had ");
            sb.append(c4396.mo8927(abstractC7172M10664.getClass()).getSimpleName());
            String strM146 = AbstractC0053.m146(sb, " as the serialized body of ", strMo12356);
            String strM10646 = m10646();
            String string2 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172M10664.toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(strM146, strM10646, null, -1, string2), strM146, -1, strM10646, string2, null);
        }
        if (!AbstractC4394.m8917(kind, C7194.f19214)) {
            String strMo123562 = interfaceC7187.mo12356();
            if (abstractC7172M10664 instanceof C7148) {
                return new C5502(abstractC7155, (C7148) abstractC7172M10664, this.f15178, 8);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            C4396 c43962 = AbstractC4395.f12971;
            sb2.append(c43962.mo8927(C7148.class).getSimpleName());
            sb2.append(", but had ");
            sb2.append(c43962.mo8927(abstractC7172M10664.getClass()).getSimpleName());
            String strM1462 = AbstractC0053.m146(sb2, " as the serialized body of ", strMo123562);
            String strM106462 = m10646();
            string = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172M10664.toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(strM1462, strM106462, null, -1, string), strM1462, -1, strM106462, string, null);
        }
        InterfaceC7187 interfaceC7187M10683 = AbstractC5506.m10683(interfaceC7187.mo12357(0), abstractC7155.f19131);
        AbstractC4921 kind2 = interfaceC7187M10683.getKind();
        if (!(kind2 instanceof C7188) && !AbstractC4394.m8917(kind2, C7192.f19209)) {
            throw AbstractC5506.m10686(interfaceC7187M10683);
        }
        String strMo123563 = interfaceC7187.mo12356();
        if (abstractC7172M10664 instanceof C7148) {
            return new C5500(abstractC7155, (C7148) abstractC7172M10664);
        }
        StringBuilder sb3 = new StringBuilder("Expected ");
        C4396 c43963 = AbstractC4395.f12971;
        sb3.append(c43963.mo8927(C7148.class).getSimpleName());
        sb3.append(", but had ");
        sb3.append(c43963.mo8927(abstractC7172M10664.getClass()).getSimpleName());
        String strM1463 = AbstractC0053.m146(sb3, " as the serialized body of ", strMo123563);
        String strM106463 = m10646();
        string = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172M10664.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(strM1463, strM106463, null, -1, string), strM1463, -1, strM106463, string, null);
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C1245 mo10652() {
        return this.f15180.f19131;
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo6877(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final short m10653(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        if (abstractC7172Mo10651 instanceof AbstractC7144) {
            AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
            try {
                long jM12408 = AbstractC7164.m12408(abstractC7144);
                Short shValueOf = (-32768 > jM12408 || jM12408 > 32767) ? null : Short.valueOf((short) jM12408);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                m10645(abstractC7144, "short", str);
                throw null;
            } catch (IllegalArgumentException unused) {
                m10645(abstractC7144, "short", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
        sb.append(" as the serialized body of short");
        String string = sb.toString();
        String strM10650 = m10650(str);
        String string2 = this.f15180.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final long m10654(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        if (abstractC7172Mo10651 instanceof AbstractC7144) {
            AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
            try {
                return AbstractC7164.m12408(abstractC7144);
            } catch (IllegalArgumentException unused) {
                this.m10645(abstractC7144, "long", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
        sb.append(" as the serialized body of long");
        String string = sb.toString();
        String strM10650 = m10650(str);
        String string2 = this.f15180.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
    }

    @Override // p088.InterfaceC7174
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final AbstractC7172 mo10655() {
        return m10664();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final String m10656(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        boolean z = abstractC7172Mo10651 instanceof AbstractC7144;
        AbstractC7155 abstractC7155 = this.f15180;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            C4396 c4396 = AbstractC4395.f12971;
            sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
            sb.append(", but had ");
            sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
            sb.append(" as the serialized body of string");
            String string = sb.toString();
            String strM10650 = m10650(str);
            String string2 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
        }
        AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
        if (!(abstractC7144 instanceof C7157)) {
            String strM156 = AbstractC0053.m156("Expected string value for a non-null key '", str, "', got null literal instead");
            String strM106502 = m10650(str);
            String string3 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, m10664().toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(strM156, strM106502, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", -1, string3), strM156, -1, strM106502, string3, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
        }
        C7157 c7157 = (C7157) abstractC7144;
        if (c7157.f19135 || abstractC7155.f19132.f19159) {
            return c7157.f19134;
        }
        String strM1562 = AbstractC0053.m156("String literal for value of key '", str, "' should be quoted");
        String strM106503 = m10650(str);
        String string4 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, m10664().toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(strM1562, strM106503, "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", -1, string4), strM1562, -1, strM106503, string4, "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public String mo10657(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return interfaceC7187.mo12353(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final float m10658(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        boolean z = abstractC7172Mo10651 instanceof AbstractC7144;
        AbstractC7155 abstractC7155 = this.f15180;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            C4396 c4396 = AbstractC4395.f12971;
            sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
            sb.append(", but had ");
            sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
            sb.append(" as the serialized body of float");
            String string = sb.toString();
            String strM10650 = m10650(str);
            String string2 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
        }
        AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
        try {
            C7084 c7084 = AbstractC7164.f19141;
            float f = Float.parseFloat(abstractC7144.mo12397());
            C7173 c7173 = abstractC7155.f19132;
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            String strM10692 = AbstractC5506.m10692(Float.valueOf(f), str);
            String string3 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, m10664().toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(strM10692, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", -1, string3), strM10692, -1, null, string3, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        } catch (IllegalArgumentException unused) {
            m10645(abstractC7144, "float", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final double m10659(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        boolean z = abstractC7172Mo10651 instanceof AbstractC7144;
        AbstractC7155 abstractC7155 = this.f15180;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            C4396 c4396 = AbstractC4395.f12971;
            sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
            sb.append(", but had ");
            sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
            sb.append(" as the serialized body of double");
            String string = sb.toString();
            String strM10650 = m10650(str);
            String string2 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
        }
        AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
        try {
            C7084 c7084 = AbstractC7164.f19141;
            double d = Double.parseDouble(abstractC7144.mo12397());
            C7173 c7173 = abstractC7155.f19132;
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            String strM10692 = AbstractC5506.m10692(Double.valueOf(d), str);
            String string3 = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, m10664().toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(strM10692, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", -1, string3), strM10692, -1, null, string3, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        } catch (IllegalArgumentException unused) {
            m10645(abstractC7144, "double", str);
            throw null;
        }
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final String mo6878(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return m10656(m10649(interfaceC7187, i));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int m10660(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        if (abstractC7172Mo10651 instanceof AbstractC7144) {
            AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
            try {
                long jM12408 = AbstractC7164.m12408(abstractC7144);
                Integer numValueOf = (-2147483648L > jM12408 || jM12408 > 2147483647L) ? null : Integer.valueOf((int) jM12408);
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                m10645(abstractC7144, "int", str);
                throw null;
            } catch (IllegalArgumentException unused) {
                m10645(abstractC7144, "int", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
        sb.append(" as the serialized body of int");
        String string = sb.toString();
        String strM10650 = m10650(str);
        String string2 = this.f15180.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final InterfaceC7183 m10661(Object obj, InterfaceC7187 interfaceC7187) {
        String str = (String) obj;
        str.getClass();
        interfaceC7187.getClass();
        if (!AbstractC5485.m10639(interfaceC7187)) {
            this.f15181.add(str);
            return this;
        }
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        String strMo12356 = interfaceC7187.mo12356();
        boolean z = abstractC7172Mo10651 instanceof AbstractC7144;
        AbstractC7155 abstractC7155 = this.f15180;
        if (z) {
            return new C5508(AbstractC5506.m10685(abstractC7155, ((AbstractC7144) abstractC7172Mo10651).mo12397()), abstractC7155);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
        String strM146 = AbstractC0053.m146(sb, " as the serialized body of ", strMo12356);
        String strM10650 = m10650(str);
        String string = abstractC7155.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(strM146, strM10650, null, -1, string), strM146, -1, strM10650, string, null);
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final InterfaceC7183 mo6880(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        if (AbstractC4343.m8810(this.f15181) != null) {
            return m10661(m10647(), interfaceC7187);
        }
        return new C5499(this.f15180, mo10648(), this.f15178).mo6880(interfaceC7187);
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final char mo6881() {
        return m10663(m10647());
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final boolean mo6882() {
        return m10665(m10647());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final byte m10662(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        if (abstractC7172Mo10651 instanceof AbstractC7144) {
            AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
            try {
                long jM12408 = AbstractC7164.m12408(abstractC7144);
                Byte bValueOf = (-128 > jM12408 || jM12408 > 127) ? null : Byte.valueOf((byte) jM12408);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                m10645(abstractC7144, "byte", str);
                throw null;
            } catch (IllegalArgumentException unused) {
                m10645(abstractC7144, "byte", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
        sb.append(" as the serialized body of byte");
        String string = sb.toString();
        String strM10650 = m10650(str);
        String string2 = this.f15180.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final char m10663(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        if (!(abstractC7172Mo10651 instanceof AbstractC7144)) {
            StringBuilder sb = new StringBuilder("Expected ");
            C4396 c4396 = AbstractC4395.f12971;
            sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
            sb.append(", but had ");
            sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
            sb.append(" as the serialized body of char");
            String string = sb.toString();
            String strM10650 = m10650(str);
            String string2 = this.f15180.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
            throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
        }
        AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
        try {
            String strMo12397 = abstractC7144.mo12397();
            strMo12397.getClass();
            int length = strMo12397.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strMo12397.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            m10645(abstractC7144, "char", str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final AbstractC7172 m10664() {
        AbstractC7172 abstractC7172Mo10651;
        String str = (String) AbstractC4343.m8810(this.f15181);
        return (str == null || (abstractC7172Mo10651 = mo10651(str)) == null) ? mo10648() : abstractC7172Mo10651;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean m10665(Object obj) {
        String str = (String) obj;
        str.getClass();
        AbstractC7172 abstractC7172Mo10651 = mo10651(str);
        if (abstractC7172Mo10651 instanceof AbstractC7144) {
            AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10651;
            try {
                Boolean boolM12404 = AbstractC7164.m12404(abstractC7144);
                if (boolM12404 != null) {
                    return boolM12404.booleanValue();
                }
                m10645(abstractC7144, "boolean", str);
                throw null;
            } catch (IllegalArgumentException unused) {
                m10645(abstractC7144, "boolean", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        C4396 c4396 = AbstractC4395.f12971;
        sb.append(c4396.mo8927(AbstractC7144.class).getSimpleName());
        sb.append(", but had ");
        sb.append(c4396.mo8927(abstractC7172Mo10651.getClass()).getSimpleName());
        sb.append(" as the serialized body of boolean");
        String string = sb.toString();
        String strM10650 = m10650(str);
        String string2 = this.f15180.f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10651.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(string, strM10650, null, -1, string2), string, -1, strM10650, string2, null);
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲 */
    public final double mo6883() {
        return m10659(m10647());
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子苏世哲楪兰 */
    public final float mo6884() {
        return m10658(m10647());
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲 */
    public final short mo6885() {
        return m10653(m10647());
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲 */
    public final long mo6886(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return m10654(m10649(interfaceC7187, i));
    }

    @Override // p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世 */
    public final byte mo6887() {
        return m10662(m10647());
    }
}
