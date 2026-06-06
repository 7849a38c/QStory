package com.materialkolor.dynamiccolor;

import kotlin.Metadata;
import kotlin.enums.AbstractC4364;
import kotlin.enums.InterfaceC4365;
import net.bytebuddy.description.method.MethodDescription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint", "", "Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;I)V", "EXACT", "NEARER", "FARTHER", "material-color-utilities"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ToneDeltaPair$DeltaConstraint {
    private static final /* synthetic */ InterfaceC4365 $ENTRIES;
    private static final /* synthetic */ ToneDeltaPair$DeltaConstraint[] $VALUES;
    public static final ToneDeltaPair$DeltaConstraint EXACT = new ToneDeltaPair$DeltaConstraint("EXACT", 0);
    public static final ToneDeltaPair$DeltaConstraint NEARER = new ToneDeltaPair$DeltaConstraint("NEARER", 1);
    public static final ToneDeltaPair$DeltaConstraint FARTHER = new ToneDeltaPair$DeltaConstraint("FARTHER", 2);

    private static final /* synthetic */ ToneDeltaPair$DeltaConstraint[] $values() {
        return new ToneDeltaPair$DeltaConstraint[]{EXACT, NEARER, FARTHER};
    }

    static {
        ToneDeltaPair$DeltaConstraint[] toneDeltaPair$DeltaConstraintArr$values = $values();
        $VALUES = toneDeltaPair$DeltaConstraintArr$values;
        $ENTRIES = AbstractC4364.m8866(toneDeltaPair$DeltaConstraintArr$values);
    }

    private ToneDeltaPair$DeltaConstraint(String str, int i) {
    }

    public static InterfaceC4365 getEntries() {
        return $ENTRIES;
    }

    public static ToneDeltaPair$DeltaConstraint valueOf(String str) {
        return (ToneDeltaPair$DeltaConstraint) Enum.valueOf(ToneDeltaPair$DeltaConstraint.class, str);
    }

    public static ToneDeltaPair$DeltaConstraint[] values() {
        return (ToneDeltaPair$DeltaConstraint[]) $VALUES.clone();
    }
}
