package p243;

import androidx.activity.AbstractC0053;
import io.ktor.util.date.Month;
import io.ktor.util.date.WeekDay;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p087.C7105;
import p089.InterfaceC7177;
import p089.InterfaceC7180;

/* JADX INFO: renamed from: 飘花落叶言楪兰哲世苏子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C8142 implements Comparable<C8142> {
    public static final C8143 Companion = new C8143();

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static final InterfaceC7180[] f22463;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final int f22464;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final WeekDay f22465;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final int f22466;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final long f22467;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final int f22468;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final Month f22469;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f22470;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f22471;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f22472;

    static {
        WeekDay[] weekDayArrValues = WeekDay.values();
        weekDayArrValues.getClass();
        C7105 c7105 = new C7105("io.ktor.util.date.WeekDay", weekDayArrValues);
        Month[] monthArrValues = Month.values();
        monthArrValues.getClass();
        f22463 = new InterfaceC7180[]{null, null, null, c7105, null, null, new C7105("io.ktor.util.date.Month", monthArrValues), null, null};
        AbstractC8145.m13559(0L);
    }

    public /* synthetic */ C8142(int i, int i2, int i3, int i4, WeekDay weekDay, int i5, int i6, Month month, int i7, long j) {
        if (511 != (i & 511)) {
            AbstractC7140.m12394(i, 511, C8144.f22473.getDescriptor());
            throw null;
        }
        this.f22472 = i2;
        this.f22470 = i3;
        this.f22471 = i4;
        this.f22465 = weekDay;
        this.f22464 = i5;
        this.f22468 = i6;
        this.f22469 = month;
        this.f22466 = i7;
        this.f22467 = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C8142 c8142) {
        C8142 c81422 = c8142;
        c81422.getClass();
        return AbstractC4394.m8914(this.f22467, c81422.f22467);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8142)) {
            return false;
        }
        C8142 c8142 = (C8142) obj;
        return this.f22472 == c8142.f22472 && this.f22470 == c8142.f22470 && this.f22471 == c8142.f22471 && this.f22465 == c8142.f22465 && this.f22464 == c8142.f22464 && this.f22468 == c8142.f22468 && this.f22469 == c8142.f22469 && this.f22466 == c8142.f22466 && this.f22467 == c8142.f22467;
    }

    public final int hashCode() {
        return Long.hashCode(this.f22467) + AbstractC0053.m143(this.f22466, (this.f22469.hashCode() + AbstractC0053.m143(this.f22468, AbstractC0053.m143(this.f22464, (this.f22465.hashCode() + AbstractC0053.m143(this.f22471, AbstractC0053.m143(this.f22470, Integer.hashCode(this.f22472) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "GMTDate(seconds=" + this.f22472 + ", minutes=" + this.f22470 + ", hours=" + this.f22471 + ", dayOfWeek=" + this.f22465 + ", dayOfMonth=" + this.f22464 + ", dayOfYear=" + this.f22468 + ", month=" + this.f22469 + ", year=" + this.f22466 + ", timestamp=" + this.f22467 + ')';
    }

    public C8142(int i, int i2, int i3, WeekDay weekDay, int i4, int i5, Month month, int i6, long j) {
        weekDay.getClass();
        month.getClass();
        this.f22472 = i;
        this.f22470 = i2;
        this.f22471 = i3;
        this.f22465 = weekDay;
        this.f22464 = i4;
        this.f22468 = i5;
        this.f22469 = month;
        this.f22466 = i6;
        this.f22467 = j;
    }
}
