package top.yukonga.miuix.kmp.basic;

import kotlin.Metadata;
import kotlin.enums.AbstractC4363;
import kotlin.enums.InterfaceC4364;
import net.bytebuddy.description.method.MethodDescription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"top/yukonga/miuix/kmp/basic/PopupPositionProvider$Align", "", "Ltop/yukonga/miuix/kmp/basic/PopupPositionProvider$Align;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;I)V", "Start", "End", "TopStart", "TopEnd", "BottomStart", "BottomEnd", "miuix"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PopupPositionProvider$Align {
    private static final /* synthetic */ InterfaceC4364 $ENTRIES;
    private static final /* synthetic */ PopupPositionProvider$Align[] $VALUES;
    public static final PopupPositionProvider$Align Start = new PopupPositionProvider$Align("Start", 0);
    public static final PopupPositionProvider$Align End = new PopupPositionProvider$Align("End", 1);
    public static final PopupPositionProvider$Align TopStart = new PopupPositionProvider$Align("TopStart", 2);
    public static final PopupPositionProvider$Align TopEnd = new PopupPositionProvider$Align("TopEnd", 3);
    public static final PopupPositionProvider$Align BottomStart = new PopupPositionProvider$Align("BottomStart", 4);
    public static final PopupPositionProvider$Align BottomEnd = new PopupPositionProvider$Align("BottomEnd", 5);

    private static final /* synthetic */ PopupPositionProvider$Align[] $values() {
        return new PopupPositionProvider$Align[]{Start, End, TopStart, TopEnd, BottomStart, BottomEnd};
    }

    static {
        PopupPositionProvider$Align[] popupPositionProvider$AlignArr$values = $values();
        $VALUES = popupPositionProvider$AlignArr$values;
        $ENTRIES = AbstractC4363.m8876(popupPositionProvider$AlignArr$values);
    }

    private PopupPositionProvider$Align(String str, int i) {
    }

    public static InterfaceC4364 getEntries() {
        return $ENTRIES;
    }

    public static PopupPositionProvider$Align valueOf(String str) {
        return (PopupPositionProvider$Align) Enum.valueOf(PopupPositionProvider$Align.class, str);
    }

    public static PopupPositionProvider$Align[] values() {
        return (PopupPositionProvider$Align[]) $VALUES.clone();
    }
}
