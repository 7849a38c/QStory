package p400;

import org.slf4j.Marker;
import org.slf4j.event.Level;
import p355.C8890;
import p397.C9146;
import p397.InterfaceC9147;

/* JADX INFO: renamed from: 飘花落叶言苏楪子哲兰世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC9153 {
    default InterfaceC9147 atDebug() {
        return isDebugEnabled() ? makeLoggingEventBuilder(Level.DEBUG) : C9146.f25546;
    }

    default InterfaceC9147 atError() {
        return isErrorEnabled() ? makeLoggingEventBuilder(Level.ERROR) : C9146.f25546;
    }

    default InterfaceC9147 atInfo() {
        return isInfoEnabled() ? makeLoggingEventBuilder(Level.INFO) : C9146.f25546;
    }

    default InterfaceC9147 atLevel(Level level) {
        return isEnabledForLevel(level) ? makeLoggingEventBuilder(level) : C9146.f25546;
    }

    default InterfaceC9147 atTrace() {
        return isTraceEnabled() ? makeLoggingEventBuilder(Level.TRACE) : C9146.f25546;
    }

    default InterfaceC9147 atWarn() {
        return isWarnEnabled() ? makeLoggingEventBuilder(Level.WARN) : C9146.f25546;
    }

    void debug(String str);

    void debug(String str, Throwable th);

    void debug(Marker marker, String str, Throwable th);

    void error(String str, Throwable th);

    void error(Marker marker, String str, Throwable th);

    void info(String str);

    void info(Marker marker, String str, Throwable th);

    boolean isDebugEnabled();

    boolean isDebugEnabled(Marker marker);

    default boolean isEnabledForLevel(Level level) {
        int i = level.toInt();
        if (i == 0) {
            return isTraceEnabled();
        }
        if (i == 10) {
            return isDebugEnabled();
        }
        if (i == 20) {
            return isInfoEnabled();
        }
        if (i == 30) {
            return isWarnEnabled();
        }
        if (i == 40) {
            return isErrorEnabled();
        }
        C8890.m14524(level, "Level [", "] not recognized.");
        return false;
    }

    boolean isErrorEnabled();

    boolean isErrorEnabled(Marker marker);

    boolean isInfoEnabled();

    boolean isInfoEnabled(Marker marker);

    boolean isTraceEnabled();

    boolean isTraceEnabled(Marker marker);

    boolean isWarnEnabled();

    boolean isWarnEnabled(Marker marker);

    default InterfaceC9147 makeLoggingEventBuilder(Level level) {
        return new C9146();
    }

    void trace(String str);

    void trace(Marker marker, String str, Throwable th);

    void warn(String str);

    void warn(String str, Throwable th);

    void warn(Marker marker, String str, Throwable th);
}
