package androidx.compose.runtime.composer.linkbuffer.changelist;

import kotlin.Metadata;
import kotlin.enums.AbstractC4363;
import kotlin.enums.InterfaceC4364;
import net.bytebuddy.description.method.MethodDescription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriterAddressMode;", "", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;I)V", "AbsoluteAddressing", "AnchorAddressing", "RelativeAddressing", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposerChangeListWriterAddressMode {
    private static final /* synthetic */ InterfaceC4364 $ENTRIES;
    private static final /* synthetic */ ComposerChangeListWriterAddressMode[] $VALUES;
    public static final ComposerChangeListWriterAddressMode AbsoluteAddressing = new ComposerChangeListWriterAddressMode("AbsoluteAddressing", 0);
    public static final ComposerChangeListWriterAddressMode AnchorAddressing = new ComposerChangeListWriterAddressMode("AnchorAddressing", 1);
    public static final ComposerChangeListWriterAddressMode RelativeAddressing = new ComposerChangeListWriterAddressMode("RelativeAddressing", 2);

    private static final /* synthetic */ ComposerChangeListWriterAddressMode[] $values() {
        return new ComposerChangeListWriterAddressMode[]{AbsoluteAddressing, AnchorAddressing, RelativeAddressing};
    }

    static {
        ComposerChangeListWriterAddressMode[] composerChangeListWriterAddressModeArr$values = $values();
        $VALUES = composerChangeListWriterAddressModeArr$values;
        $ENTRIES = AbstractC4363.m8876(composerChangeListWriterAddressModeArr$values);
    }

    private ComposerChangeListWriterAddressMode(String str, int i) {
    }

    public static InterfaceC4364 getEntries() {
        return $ENTRIES;
    }

    public static ComposerChangeListWriterAddressMode valueOf(String str) {
        return (ComposerChangeListWriterAddressMode) Enum.valueOf(ComposerChangeListWriterAddressMode.class, str);
    }

    public static ComposerChangeListWriterAddressMode[] values() {
        return (ComposerChangeListWriterAddressMode[]) $VALUES.clone();
    }
}
