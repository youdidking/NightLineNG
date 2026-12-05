package androidx.room;

import H.U;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f۷۵۸۸n = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f۷۵۸۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f۷۵۹۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f۷۵۹۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f۷۵۹۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f۷۵۹۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f۷۵۹۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f۷۵۹۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile p۰۸۵y1.e f۷۵۹۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U f۷۵۹۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p۰۲۷i.f f۷۵۹۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۷۵۹۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f۷۶۰۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o f۷۶۰۱m;

    public p(u uVar, HashMap map, HashMap map2, String... strArr) {
        String lowerCase;
        p۰۴۵m2.j.f(uVar, "database");
        this.f۷۵۸۹a = uVar;
        this.f۷۵۹۰b = map;
        this.f۷۵۹۱c = map2;
        this.f۷۵۹۴f = new AtomicBoolean(false);
        this.f۷۵۹۷i = new U(strArr.length);
        p۰۴۵m2.j.e(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.f۷۵۹۸j = new p۰۲۷i.f();
        this.f۷۵۹۹k = new Object();
        this.f۷۶۰۰l = new Object();
        this.f۷۵۹۲d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr[i3];
            Locale locale = Locale.US;
            p۰۴۵m2.j.e(locale, "US");
            String lowerCase2 = str.toLowerCase(locale);
            p۰۴۵m2.j.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.f۷۵۹۲d.put(lowerCase2, Integer.valueOf(i3));
            String str2 = (String) this.f۷۵۹۰b.get(strArr[i3]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                p۰۴۵m2.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i3] = lowerCase2;
        }
        this.f۷۵۹۳e = strArr2;
        for (Map.Entry entry : this.f۷۵۹۰b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            p۰۴۵m2.j.e(locale2, "US");
            String lowerCase3 = str3.toLowerCase(locale2);
            p۰۴۵m2.j.e(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.f۷۵۹۲d.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                p۰۴۵m2.j.e(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f۷۵۹۲d;
                linkedHashMap.put(lowerCase4, Z1.D.Q(lowerCase3, linkedHashMap));
            }
        }
        this.f۷۶۰۱m = new o(0, this);
    }

    public final void a(p۰۸۷z.s sVar) {
        Object obj;
        n nVar;
        boolean z3;
        String[] strArr = (String[]) sVar.f۱۲۳۰۵i;
        p۰۰۲a2.h hVar = new p۰۰۲a2.h();
        for (String str : strArr) {
            Locale locale = Locale.US;
            p۰۴۵m2.j.e(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            p۰۴۵m2.j.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Map map = this.f۷۵۹۱c;
            if (map.containsKey(lowerCase)) {
                String lowerCase2 = str.toLowerCase(locale);
                p۰۴۵m2.j.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj2 = map.get(lowerCase2);
                p۰۴۵m2.j.c(obj2);
                hVar.addAll((Collection) obj2);
            } else {
                hVar.add(str);
            }
        }
        String[] strArr2 = (String[]) Y0.d.l(hVar).toArray(new String[0]);
        ArrayList arrayList = new ArrayList(strArr2.length);
        for (String str2 : strArr2) {
            LinkedHashMap linkedHashMap = this.f۷۵۹۲d;
            Locale locale2 = Locale.US;
            p۰۴۵m2.j.e(locale2, "US");
            String lowerCase3 = str2.toLowerCase(locale2);
            p۰۴۵m2.j.e(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) linkedHashMap.get(lowerCase3);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            arrayList.add(num);
        }
        int[] iArrY0 = Z1.n.y0(arrayList);
        n nVar2 = new n(sVar, iArrY0, strArr2);
        synchronized (this.f۷۵۹۸j) {
            p۰۲۷i.f fVar = this.f۷۵۹۸j;
            p۰۲۷i.c cVarB = fVar.b(sVar);
            if (cVarB != null) {
                obj = cVarB.f۸۴۸۷i;
            } else {
                p۰۲۷i.c cVar = new p۰۲۷i.c(sVar, nVar2);
                fVar.f۸۴۹۶k++;
                p۰۲۷i.c cVar2 = fVar.f۸۴۹۴i;
                if (cVar2 == null) {
                    fVar.f۸۴۹۳h = cVar;
                } else {
                    cVar2.f۸۴۸۸j = cVar;
                    cVar.f۸۴۸۹k = cVar2;
                }
                fVar.f۸۴۹۴i = cVar;
                obj = null;
            }
            nVar = (n) obj;
        }
        if (nVar == null) {
            U u3 = this.f۷۵۹۷i;
            int[] iArrCopyOf = Arrays.copyOf(iArrY0, iArrY0.length);
            u3.getClass();
            p۰۴۵m2.j.f(iArrCopyOf, "tableIds");
            synchronized (u3) {
                z3 = false;
                for (int i3 : iArrCopyOf) {
                    long[] jArr = (long[]) u3.f۲۷۰۰b;
                    long j3 = jArr[i3];
                    jArr[i3] = 1 + j3;
                    if (j3 == 0) {
                        u3.f۲۶۹۹a = true;
                        z3 = true;
                    }
                }
            }
            if (z3) {
                u uVar = this.f۷۵۸۹a;
                if (uVar.isOpenInternal()) {
                    f(((p۰۸۹z1.g) uVar.getOpenHelper()).a());
                }
            }
        }
    }

    public final boolean b() {
        if (!this.f۷۵۸۹a.isOpenInternal()) {
            return false;
        }
        if (!this.f۷۵۹۵g) {
            ((p۰۸۹z1.g) this.f۷۵۸۹a.getOpenHelper()).a();
        }
        if (this.f۷۵۹۵g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void c(p۰۸۷z.s sVar) {
        n nVar;
        boolean z3;
        synchronized (this.f۷۵۹۸j) {
            nVar = (n) this.f۷۵۹۸j.c(sVar);
        }
        if (nVar != null) {
            U u3 = this.f۷۵۹۷i;
            int[] iArr = nVar.f۷۵۸۳b;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            u3.getClass();
            p۰۴۵m2.j.f(iArrCopyOf, "tableIds");
            synchronized (u3) {
                z3 = false;
                for (int i3 : iArrCopyOf) {
                    long[] jArr = (long[]) u3.f۲۷۰۰b;
                    long j3 = jArr[i3];
                    jArr[i3] = j3 - 1;
                    if (j3 == 1) {
                        z3 = true;
                        u3.f۲۶۹۹a = true;
                    }
                }
            }
            if (z3) {
                u uVar = this.f۷۵۸۹a;
                if (uVar.isOpenInternal()) {
                    f(((p۰۸۹z1.g) uVar.getOpenHelper()).a());
                }
            }
        }
    }

    public final void d(p۰۸۵y1.a aVar, int i3) {
        aVar.o("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i3 + ", 0)");
        String str = this.f۷۵۹۳e[i3];
        String[] strArr = f۷۵۸۸n;
        for (int i4 = 0; i4 < 3; i4++) {
            String str2 = strArr[i4];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + X.k.B(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i3 + " AND invalidated = 0; END";
            p۰۴۵m2.j.e(str3, "StringBuilder().apply(builderAction).toString()");
            aVar.o(str3);
        }
    }

    public final void e() {
    }

    public final void f(p۰۸۵y1.a aVar) {
        p۰۴۵m2.j.f(aVar, "database");
        if (aVar.N()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.f۷۵۸۹a.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.f۷۵۹۹k) {
                    int[] iArrA = this.f۷۵۹۷i.a();
                    if (iArrA == null) {
                        closeLock$room_runtime_release.unlock();
                        return;
                    }
                    if (aVar.h()) {
                        aVar.y();
                    } else {
                        aVar.d();
                    }
                    try {
                        int length = iArrA.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            int i5 = iArrA[i3];
                            int i6 = i4 + 1;
                            if (i5 == 1) {
                                d(aVar, i4);
                            } else if (i5 == 2) {
                                String str = this.f۷۵۹۳e[i4];
                                String[] strArr = f۷۵۸۸n;
                                for (int i7 = 0; i7 < 3; i7++) {
                                    String str2 = "DROP TRIGGER IF EXISTS " + X.k.B(str, strArr[i7]);
                                    p۰۴۵m2.j.e(str2, "StringBuilder().apply(builderAction).toString()");
                                    aVar.o(str2);
                                }
                            }
                            i3++;
                            i4 = i6;
                        }
                        aVar.t();
                        aVar.c();
                        closeLock$room_runtime_release.unlock();
                    } catch (Throwable th) {
                        aVar.c();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                closeLock$room_runtime_release.unlock();
                throw th2;
            }
        } catch (SQLiteException | IllegalStateException e3) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
        }
    }
}
