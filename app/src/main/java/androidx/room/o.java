package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.view.MotionEvent;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۷۵۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۷۵۸۷i;

    public /* synthetic */ o(int i3, Object obj) {
        this.f۷۵۸۶h = i3;
        this.f۷۵۸۷i = obj;
    }

    public p۰۰۲a2.h a() throws IllegalAccessException, IOException, InvocationTargetException {
        p pVar = (p) this.f۷۵۸۷i;
        p۰۰۲a2.h hVar = new p۰۰۲a2.h();
        Cursor cursorQuery$default = u.query$default(pVar.f۷۵۸۹a, new p۰۸۷z.s("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
        while (cursorQuery$default.moveToNext()) {
            try {
                hVar.add(Integer.valueOf(cursorQuery$default.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(cursorQuery$default, th);
                    throw th2;
                }
            }
        }
        X.d.q(cursorQuery$default, null);
        p۰۰۲a2.h hVarL = Y0.d.l(hVar);
        if (!hVarL.f۷۰۲۲h.isEmpty()) {
            if (((p) this.f۷۵۸۷i).f۷۵۹۶h == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            p۰۸۵y1.e eVar = ((p) this.f۷۵۸۷i).f۷۵۹۶h;
            if (eVar == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            eVar.v();
        }
        return hVarL;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setA;
        switch (this.f۷۵۸۶h) {
            case 0:
                Lock closeLock$room_runtime_release = ((p) this.f۷۵۸۷i).f۷۵۸۹a.getCloseLock$room_runtime_release();
                closeLock$room_runtime_release.lock();
                try {
                    try {
                        if (((p) this.f۷۵۸۷i).b() && ((p) this.f۷۵۸۷i).f۷۵۹۴f.compareAndSet(true, false) && !((p) this.f۷۵۸۷i).f۷۵۸۹a.inTransaction()) {
                            p۰۸۵y1.a aVarA = ((p۰۸۹z1.g) ((p) this.f۷۵۸۷i).f۷۵۸۹a.getOpenHelper()).a();
                            aVarA.y();
                            try {
                                setA = a();
                                aVarA.t();
                                aVarA.c();
                                closeLock$room_runtime_release.unlock();
                                ((p) this.f۷۵۸۷i).getClass();
                                if (!setA.isEmpty()) {
                                    p pVar = (p) this.f۷۵۸۷i;
                                    synchronized (pVar.f۷۵۹۸j) {
                                        Iterator it = pVar.f۷۵۹۸j.iterator();
                                        while (true) {
                                            p۰۲۷i.b bVar = (p۰۲۷i.b) it;
                                            if (bVar.hasNext()) {
                                                ((n) ((Map.Entry) bVar.next()).getValue()).a(setA);
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                aVarA.c();
                                throw th;
                            }
                        }
                        closeLock$room_runtime_release.unlock();
                        ((p) this.f۷۵۸۷i).getClass();
                        return;
                    } catch (SQLiteException e3) {
                        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
                        setA = Z1.y.f۶۸۷۹h;
                    } catch (IllegalStateException e4) {
                        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
                        setA = Z1.y.f۶۸۷۹h;
                    }
                } catch (Throwable th2) {
                    closeLock$room_runtime_release.unlock();
                    ((p) this.f۷۵۸۷i).getClass();
                    throw th2;
                }
                break;
            default:
                C۰۸۴۵t r3 = (C۰۸۴۵t) this.f۷۵۸۷i;
                r3.removeCallbacks(this);
                MotionEvent motionEvent = r3.f۱۱۳۹۴t0;
                if (motionEvent != null) {
                    boolean z3 = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z3) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i3 = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i3 = 2;
                    }
                    C۰۸۴۵t r4 = (C۰۸۴۵t) this.f۷۵۸۷i;
                    r4.H(motionEvent, i3, r4.f۱۱۳۹۶u0, false);
                    return;
                }
                return;
        }
    }
}
