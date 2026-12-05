package B;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import p۰۶۴t.C۰۸۰۵h;

/* JADX INFO: renamed from: B.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۵l implements p۰۶۴t.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۳۲۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f۳۲۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۳۲۲c;

    public static void e(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i3 = 0;
        boolean z3 = false;
        while (i3 <= length) {
            boolean z4 = p۰۴۵m2.j.g(str.charAt(!z3 ? i3 : length), 32) <= 0;
            if (z3) {
                if (!z4) {
                    break;
                } else {
                    length--;
                }
            } else if (z4) {
                i3++;
            } else {
                z3 = true;
            }
        }
        if (str.subSequence(i3, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e3) {
            Log.w("SupportSQLite", "delete failed: ", e3);
        }
    }

    public void a(int i3, p۰۶۱s.f fVar) {
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.d(i3, "size should be >=0, but was ").toString());
        }
        if (i3 == 0) {
            return;
        }
        C۰۸۰۵h r3 = new C۰۸۰۵h(this.f۳۲۰a, i3, fVar);
        this.f۳۲۰a += i3;
        ((J.d) this.f۳۲۱b).b(r3);
    }

    @Override // p۰۶۴t.r
    public Object b(int i3) {
        int i4 = i3 - this.f۳۲۰a;
        if (i4 >= 0) {
            Object[] objArr = (Object[]) this.f۳۲۲c;
            p۰۴۵m2.j.f(objArr, "<this>");
            if (i4 <= objArr.length - 1) {
                return objArr[i4];
            }
        }
        return null;
    }

    @Override // p۰۶۴t.r
    public int c(Object obj) {
        p۰۳۱j.v vVar = (p۰۳۱j.v) this.f۳۲۱b;
        int iC = vVar.c(obj);
        if (iC >= 0) {
            return vVar.f۸۶۳۶c[iC];
        }
        return -1;
    }

    public void d(int i3) {
        if (i3 < 0 || i3 >= this.f۳۲۰a) {
            StringBuilder sbL = A.k.l(i3, "Index ", ", size ");
            sbL.append(this.f۳۲۰a);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
    }

    public C۰۸۰۵h f(int i3) {
        d(i3);
        C۰۸۰۵h r3 = (C۰۸۰۵h) this.f۳۲۲c;
        if (r3 != null) {
            int i4 = r3.f۱۰۹۵۲b;
            int i5 = r3.f۱۰۹۵۱a;
            if (i3 < i4 + i5 && i5 <= i3) {
                return r3;
            }
        }
        J.d dVar = (J.d) this.f۳۲۱b;
        C۰۸۰۵h r4 = (C۰۸۰۵h) dVar.f۴۰۱۳h[X.d.i(i3, dVar)];
        this.f۳۲۲c = r4;
        return r4;
    }

    public void g(p۰۸۵y1.a aVar) throws IllegalAccessException, IOException, InvocationTargetException {
        p۰۸۹z1.b bVar = (p۰۸۹z1.b) aVar;
        Cursor cursorM = bVar.M("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z3 = false;
            if (cursorM.moveToFirst() && cursorM.getInt(0) == 0) {
                z3 = true;
            }
            X.d.q(cursorM, null);
            androidx.room.y yVar = (androidx.room.y) this.f۳۲۲c;
            yVar.createAllTables(aVar);
            if (!z3) {
                androidx.room.z zVarOnValidateSchema = yVar.onValidateSchema(aVar);
                if (!zVarOnValidateSchema.f۷۶۱۸a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + zVarOnValidateSchema.f۷۶۱۹b);
                }
            }
            bVar.o("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.o("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9cd30118c965738b27b628073e09e56a')");
            yVar.onCreate(aVar);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                X.d.q(cursorM, th);
                throw th2;
            }
        }
    }

    public void h(p۰۸۵y1.a aVar) throws IllegalAccessException, IOException, InvocationTargetException {
        p۰۸۹z1.b bVar = (p۰۸۹z1.b) aVar;
        Cursor cursorM = bVar.M("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z3 = cursorM.moveToFirst() && cursorM.getInt(0) != 0;
            X.d.q(cursorM, null);
            androidx.room.y yVar = (androidx.room.y) this.f۳۲۲c;
            if (z3) {
                Cursor cursorX = bVar.x(new p۰۸۷z.s("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorX.moveToFirst() ? cursorX.getString(0) : null;
                    X.d.q(cursorX, null);
                    if (!"9cd30118c965738b27b628073e09e56a".equals(string) && !"08a7285533af0186cf19e07d91949be2".equals(string)) {
                        throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 9cd30118c965738b27b628073e09e56a, found: " + string);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        X.d.q(cursorX, th);
                        throw th2;
                    }
                }
            } else {
                androidx.room.z zVarOnValidateSchema = yVar.onValidateSchema(aVar);
                if (!zVarOnValidateSchema.f۷۶۱۸a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + zVarOnValidateSchema.f۷۶۱۹b);
                }
                yVar.onPostMigrate(aVar);
                bVar.o("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.o("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9cd30118c965738b27b628073e09e56a')");
            }
            yVar.onOpen(aVar);
            this.f۳۲۱b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                X.d.q(cursorM, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:62:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:1: B:12:0x0029->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0060 A[SYNTHETIC] */
    public void i(p۰۸۵y1.a aVar, int i3, int i4) {
        Set set;
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z3;
        Integer num;
        int i5;
        int iIntValue;
        int iIntValue2;
        androidx.room.h hVar = (androidx.room.h) this.f۳۲۱b;
        androidx.room.y yVar = (androidx.room.y) this.f۳۲۲c;
        if (hVar != null) {
            androidx.room.t tVar = hVar.f۷۵۷۱d;
            tVar.getClass();
            if (i3 == i4) {
                iterable = Z1.w.f۶۸۷۷h;
            } else {
                boolean z4 = i4 > i3;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i3;
                while (true) {
                    if (z4) {
                        if (iIntValue3 < i4) {
                            treeMap = (TreeMap) tVar.f۷۶۰۴a.get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z4) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    num = (Integer) it.next();
                                    if (!z4) {
                                        p۰۴۵m2.j.e(num, "targetVersion");
                                        iIntValue2 = num.intValue();
                                        if (i4 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj = treeMap.get(num);
                                            p۰۴۵m2.j.c(obj);
                                            arrayList.add(obj);
                                            iIntValue3 = num.intValue();
                                            z3 = true;
                                            break;
                                            break;
                                        }
                                    } else {
                                        i5 = iIntValue3 + 1;
                                        p۰۴۵m2.j.e(num, "targetVersion");
                                        iIntValue = num.intValue();
                                        if (i5 <= iIntValue && iIntValue <= i4) {
                                            Object obj2 = treeMap.get(num);
                                            p۰۴۵m2.j.c(obj2);
                                            arrayList.add(obj2);
                                            iIntValue3 = num.intValue();
                                            z3 = true;
                                            break;
                                        }
                                    }
                                }
                                if (!z3) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i4) {
                        treeMap = (TreeMap) tVar.f۷۶۰۴a.get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z4) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z3 = false;
                                    break;
                                    break;
                                }
                                num = (Integer) it.next();
                                if (!z4) {
                                    i5 = iIntValue3 + 1;
                                    p۰۴۵m2.j.e(num, "targetVersion");
                                    iIntValue = num.intValue();
                                    if (i5 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    p۰۴۵m2.j.e(num, "targetVersion");
                                    iIntValue2 = num.intValue();
                                    if (i4 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z3) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                yVar.onPreMigrate(aVar);
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((v1.a) it2.next()).migrate(aVar);
                }
                androidx.room.z zVarOnValidateSchema = yVar.onValidateSchema(aVar);
                if (!zVarOnValidateSchema.f۷۶۱۸a) {
                    throw new IllegalStateException("Migration didn't properly handle: " + zVarOnValidateSchema.f۷۶۱۹b);
                }
                yVar.onPostMigrate(aVar);
                p۰۸۹z1.b bVar = (p۰۸۹z1.b) aVar;
                bVar.o("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.o("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9cd30118c965738b27b628073e09e56a')");
                return;
            }
        }
        androidx.room.h hVar2 = (androidx.room.h) this.f۳۲۱b;
        if (hVar2 != null && (!hVar2.f۷۵۷۵h || ((set = hVar2.f۷۵۷۶i) != null && set.contains(Integer.valueOf(i3))))) {
            yVar.dropAllTables(aVar);
            yVar.createAllTables(aVar);
            return;
        }
        throw new IllegalStateException("A migration from " + i3 + " to " + i4 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }
}
