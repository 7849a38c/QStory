package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.enums.AbstractC4364;
import kotlin.enums.InterfaceC4365;
import net.bytebuddy.description.method.MethodDescription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/graphics/Path$Direction", "", "Landroidx/compose/ui/graphics/Path$Direction;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;I)V", "CounterClockwise", "Clockwise", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Path$Direction {
    private static final /* synthetic */ InterfaceC4365 $ENTRIES;
    private static final /* synthetic */ Path$Direction[] $VALUES;
    public static final Path$Direction CounterClockwise = new Path$Direction("CounterClockwise", 0);
    public static final Path$Direction Clockwise = new Path$Direction("Clockwise", 1);

    private static final /* synthetic */ Path$Direction[] $values() {
        return new Path$Direction[]{CounterClockwise, Clockwise};
    }

    static {
        Path$Direction[] path$DirectionArr$values = $values();
        $VALUES = path$DirectionArr$values;
        $ENTRIES = AbstractC4364.m8866(path$DirectionArr$values);
    }

    private Path$Direction(String str, int i) {
    }

    public static InterfaceC4365 getEntries() {
        return $ENTRIES;
    }

    public static Path$Direction valueOf(String str) {
        return (Path$Direction) Enum.valueOf(Path$Direction.class, str);
    }

    public static Path$Direction[] values() {
        return (Path$Direction[]) $VALUES.clone();
    }
}
