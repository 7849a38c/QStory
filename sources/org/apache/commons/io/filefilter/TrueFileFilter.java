package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import p359.InterfaceC8918;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class TrueFileFilter implements InterfaceC8918, Serializable {
    public static final InterfaceC8918 INSTANCE;
    private static final String TO_STRING = Boolean.TRUE.toString();
    public static final InterfaceC8918 TRUE;
    private static final long serialVersionUID = 8782512160909720199L;

    static {
        TrueFileFilter trueFileFilter = new TrueFileFilter();
        TRUE = trueFileFilter;
        INSTANCE = trueFileFilter;
    }

    @Override // p359.InterfaceC8918
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return FileVisitResult.CONTINUE;
    }

    @Override // p359.InterfaceC8918, java.nio.file.PathMatcher
    public /* bridge */ /* synthetic */ boolean matches(Path path) {
        return super.matches(path);
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 negate() {
        return FalseFileFilter.INSTANCE;
    }

    public InterfaceC8918 or(InterfaceC8918 interfaceC8918) {
        return INSTANCE;
    }

    public String toString() {
        return TO_STRING;
    }

    @Override // p359.InterfaceC8918, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return true;
    }

    @Override // p359.InterfaceC8918, java.io.FileFilter
    public boolean accept(File file) {
        return true;
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 and(InterfaceC8918 interfaceC8918) {
        return interfaceC8918;
    }
}
