package E;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۱۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۹۱۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D0(p۰۴۱l2.a aVar, int i3) {
        super(0);
        this.f۹۱۸i = i3;
        this.f۹۱۹j = aVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        p۰۴۱l2.a aVar = this.f۹۱۹j;
        switch (this.f۹۱۸i) {
            case 0:
                aVar.invoke();
                return Boolean.TRUE;
            case 1:
                aVar.invoke();
                return Boolean.TRUE;
            default:
                File file = (File) aVar.invoke();
                p۰۴۵m2.j.f(file, "<this>");
                String name = file.getName();
                p۰۴۵m2.j.e(name, "getName(...)");
                if (p۰۷۱u2.g.Z(name, '.', "").equals("preferences_pb")) {
                    String str = F2.o.f۲۱۲۹i;
                    File absoluteFile = file.getAbsoluteFile();
                    p۰۴۵m2.j.e(absoluteFile, "file.absoluteFile");
                    return F2.n.r(absoluteFile);
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }
}
