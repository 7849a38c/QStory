package org.apache.commons.io.filefilter;

import bsh.C2643;
import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.apache.commons.compress.archivers.zip.C5590;
import org.apache.commons.io.IOCase;
import p359.AbstractC8922;
import p359.C8920;
import p359.InterfaceC8918;
import p361.AbstractC8927;
import p377.AbstractC8977;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class WildcardFilter extends AbstractC8922 implements Serializable {
    private static final long serialVersionUID = -5037645902506953517L;
    private final String[] wildcards;

    public WildcardFilter(List<String> list) {
        Objects.requireNonNull(list, "wildcards");
        this.wildcards = (String[]) list.toArray(InterfaceC8918.f25112);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$accept$0(File file, String str) {
        String name = file.getName();
        String[] strArr = AbstractC8977.f25226;
        return AbstractC8977.m14566(name, str, IOCase.SENSITIVE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$accept$1(String str, String str2) {
        String[] strArr = AbstractC8977.f25226;
        return AbstractC8977.m14566(str, str2, IOCase.SENSITIVE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$accept$2(Path path, String str) {
        String strM14533 = AbstractC8927.m14533(path);
        String[] strArr = AbstractC8977.f25226;
        return AbstractC8977.m14566(strM14533, str, IOCase.SENSITIVE);
    }

    @Override // p359.InterfaceC8918
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return Files.isDirectory(path, new LinkOption[0]) ? FileVisitResult.TERMINATE : AbstractC8922.toDefaultFileVisitResult(Stream.of((Object[]) this.wildcards).anyMatch(new C2643(path, 3)));
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 and(InterfaceC8918 interfaceC8918) {
        return new AndFileFilter(this, interfaceC8918);
    }

    @Override // p359.InterfaceC8918, java.nio.file.PathMatcher
    public /* bridge */ /* synthetic */ boolean matches(Path path) {
        return super.matches(path);
    }

    @Override // p359.InterfaceC8918
    public InterfaceC8918 negate() {
        return new NotFileFilter(this);
    }

    public InterfaceC8918 or(InterfaceC8918 interfaceC8918) {
        return new OrFileFilter(this, interfaceC8918);
    }

    public WildcardFilter(String str) {
        Objects.requireNonNull(str, "wildcard");
        this.wildcards = new String[]{str};
    }

    public WildcardFilter(String... strArr) {
        Objects.requireNonNull(strArr, "wildcards");
        this.wildcards = (String[]) strArr.clone();
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        if (file == null || !new File(file, str).isDirectory()) {
            return Stream.of((Object[]) this.wildcards).anyMatch(new C5590(str, 1));
        }
        return false;
    }

    @Override // p359.AbstractC8922, p359.InterfaceC8918, java.io.FileFilter
    public boolean accept(File file) {
        if (isDirectory(file)) {
            return false;
        }
        return Stream.of((Object[]) this.wildcards).anyMatch(new C8920(file, 2));
    }
}
