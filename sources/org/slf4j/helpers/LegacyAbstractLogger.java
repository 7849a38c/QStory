package org.slf4j.helpers;

import org.slf4j.Marker;
import org.slf4j.event.Level;
import p397.InterfaceC9147;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LegacyAbstractLogger extends AbstractLogger {
    private static final long serialVersionUID = -7041884104854048950L;

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ InterfaceC9147 atDebug() {
        return super.atDebug();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ InterfaceC9147 atError() {
        return super.atError();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ InterfaceC9147 atInfo() {
        return super.atInfo();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ InterfaceC9147 atLevel(Level level) {
        return super.atLevel(level);
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ InterfaceC9147 atTrace() {
        return super.atTrace();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ InterfaceC9147 atWarn() {
        return super.atWarn();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public boolean isDebugEnabled(Marker marker) {
        return isDebugEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ boolean isEnabledForLevel(Level level) {
        return super.isEnabledForLevel(level);
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public boolean isErrorEnabled(Marker marker) {
        return isErrorEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public boolean isInfoEnabled(Marker marker) {
        return isInfoEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public boolean isTraceEnabled(Marker marker) {
        return isTraceEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public boolean isWarnEnabled(Marker marker) {
        return isWarnEnabled();
    }

    @Override // org.slf4j.helpers.AbstractLogger, p400.InterfaceC9153
    public /* bridge */ /* synthetic */ InterfaceC9147 makeLoggingEventBuilder(Level level) {
        return super.makeLoggingEventBuilder(level);
    }
}
