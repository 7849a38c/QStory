package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.enums.AbstractC4364;
import kotlin.enums.InterfaceC4365;
import net.bytebuddy.description.method.MethodDescription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/compose/ui/node/LookaheadPassDelegate$PlacedState", "", "Landroidx/compose/ui/node/LookaheadPassDelegate$PlacedState;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;I)V", "IsPlacedInLookahead", "IsPlacedInApproach", "IsNotPlaced", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class LookaheadPassDelegate$PlacedState {
    private static final /* synthetic */ InterfaceC4365 $ENTRIES;
    private static final /* synthetic */ LookaheadPassDelegate$PlacedState[] $VALUES;
    public static final LookaheadPassDelegate$PlacedState IsPlacedInLookahead = new LookaheadPassDelegate$PlacedState("IsPlacedInLookahead", 0);
    public static final LookaheadPassDelegate$PlacedState IsPlacedInApproach = new LookaheadPassDelegate$PlacedState("IsPlacedInApproach", 1);
    public static final LookaheadPassDelegate$PlacedState IsNotPlaced = new LookaheadPassDelegate$PlacedState("IsNotPlaced", 2);

    private static final /* synthetic */ LookaheadPassDelegate$PlacedState[] $values() {
        return new LookaheadPassDelegate$PlacedState[]{IsPlacedInLookahead, IsPlacedInApproach, IsNotPlaced};
    }

    static {
        LookaheadPassDelegate$PlacedState[] lookaheadPassDelegate$PlacedStateArr$values = $values();
        $VALUES = lookaheadPassDelegate$PlacedStateArr$values;
        $ENTRIES = AbstractC4364.m8866(lookaheadPassDelegate$PlacedStateArr$values);
    }

    private LookaheadPassDelegate$PlacedState(String str, int i) {
    }

    public static InterfaceC4365 getEntries() {
        return $ENTRIES;
    }

    public static LookaheadPassDelegate$PlacedState valueOf(String str) {
        return (LookaheadPassDelegate$PlacedState) Enum.valueOf(LookaheadPassDelegate$PlacedState.class, str);
    }

    public static LookaheadPassDelegate$PlacedState[] values() {
        return (LookaheadPassDelegate$PlacedState[]) $VALUES.clone();
    }
}
