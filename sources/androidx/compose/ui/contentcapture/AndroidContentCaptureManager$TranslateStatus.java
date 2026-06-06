package androidx.compose.ui.contentcapture;

import kotlin.Metadata;
import kotlin.enums.AbstractC4364;
import kotlin.enums.InterfaceC4365;
import net.bytebuddy.description.method.MethodDescription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus", "", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "(Ljava/lang/String;I)V", "SHOW_ORIGINAL", "SHOW_TRANSLATED", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class AndroidContentCaptureManager$TranslateStatus {
    private static final /* synthetic */ InterfaceC4365 $ENTRIES;
    private static final /* synthetic */ AndroidContentCaptureManager$TranslateStatus[] $VALUES;
    public static final AndroidContentCaptureManager$TranslateStatus SHOW_ORIGINAL = new AndroidContentCaptureManager$TranslateStatus("SHOW_ORIGINAL", 0);
    public static final AndroidContentCaptureManager$TranslateStatus SHOW_TRANSLATED = new AndroidContentCaptureManager$TranslateStatus("SHOW_TRANSLATED", 1);

    private static final /* synthetic */ AndroidContentCaptureManager$TranslateStatus[] $values() {
        return new AndroidContentCaptureManager$TranslateStatus[]{SHOW_ORIGINAL, SHOW_TRANSLATED};
    }

    static {
        AndroidContentCaptureManager$TranslateStatus[] androidContentCaptureManager$TranslateStatusArr$values = $values();
        $VALUES = androidContentCaptureManager$TranslateStatusArr$values;
        $ENTRIES = AbstractC4364.m8866(androidContentCaptureManager$TranslateStatusArr$values);
    }

    private AndroidContentCaptureManager$TranslateStatus(String str, int i) {
    }

    public static InterfaceC4365 getEntries() {
        return $ENTRIES;
    }

    public static AndroidContentCaptureManager$TranslateStatus valueOf(String str) {
        return (AndroidContentCaptureManager$TranslateStatus) Enum.valueOf(AndroidContentCaptureManager$TranslateStatus.class, str);
    }

    public static AndroidContentCaptureManager$TranslateStatus[] values() {
        return (AndroidContentCaptureManager$TranslateStatus[]) $VALUES.clone();
    }
}
