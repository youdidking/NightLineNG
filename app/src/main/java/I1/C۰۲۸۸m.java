package I1;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: I1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۸۸m extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۷۵۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۳۷۵۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۴e f۳۷۵۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Uri f۳۷۶۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۸۸m(Context context, C۰۲۶۴e r3, Uri uri, c2.d dVar) {
        super(2, dVar);
        this.f۳۷۵۸i = context;
        this.f۳۷۵۹j = r3;
        this.f۳۷۶۰k = uri;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۲۸۸m r3 = new C۰۲۸۸m(this.f۳۷۵۸i, this.f۳۷۵۹j, this.f۳۷۶۰k, dVar);
        r3.f۳۷۵۷h = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۲۸۸m) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        Y0.d.T(obj);
        Context context = this.f۳۷۵۸i;
        C۰۲۶۴e r3 = this.f۳۷۵۹j;
        Uri uri = this.f۳۷۶۰k;
        try {
            C۰۲۹۱n r4 = C۰۲۹۱n.f۳۸۳۸a;
            File fileH = C۰۲۹۱n.h(context);
            File file = new File(fileH, r3.f۳۶۹۰a + ".pick");
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    throw new IllegalStateException("the picked file could not be opened".toString());
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        Y0.d.p(inputStreamOpenInputStream, fileOutputStream, 8192);
                        X.d.q(fileOutputStream, null);
                        X.d.q(inputStreamOpenInputStream, null);
                        long length = file.length();
                        long j3 = r3.f۳۶۹۵f;
                        String str = r3.f۳۶۹۰a;
                        if (length > j3) {
                            throw new IllegalStateException((str + " is implausibly large").toString());
                        }
                        Serializable serializableD = C۰۲۹۱n.d(fileH, r3, file, EnumC۰۲۷۳h.f۳۷۲۷j);
                        Y0.d.T(serializableD);
                        file.delete();
                        C۰۲۹۱n.a(context, r3);
                        L.f۳۵۲۶a.b("ASSETS", "Set " + str + " from a user-chosen file");
                        objS = Y1.n.f۶۷۷۲a;
                        return new Y1.j(objS);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            X.d.q(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        X.d.q(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                file.delete();
                throw th5;
            }
        } catch (Throwable th6) {
            objS = Y0.d.s(th6);
        }
    }
}
