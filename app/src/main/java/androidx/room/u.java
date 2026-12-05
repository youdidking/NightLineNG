package androidx.room;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static final s Companion = new s();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private AbstractC۰۵۱۰a autoCloser;
    private final Map<String, Object> backingFieldMap;
    private p۰۸۵y1.b internalOpenHelper;
    private Executor internalQueryExecutor;
    private Executor internalTransactionExecutor;
    protected List<Object> mCallbacks;
    protected volatile p۰۸۵y1.a mDatabase;
    private final Map<Class<?>, Object> typeConverters;
    private boolean writeAheadLoggingEnabled;
    private final p invalidationTracker = createInvalidationTracker();
    private Map<Class<Object>, Object> autoMigrationSpecs = new LinkedHashMap();
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();

    public u() {
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        p۰۴۵m2.j.e(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.backingFieldMap = mapSynchronizedMap;
        this.typeConverters = new LinkedHashMap();
    }

    @Y1.a
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @Y1.a
    public static /* synthetic */ void getMDatabase$annotations() {
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ void isOpenInternal$annotations() {
    }

    public static /* synthetic */ Cursor query$default(u uVar, p۰۸۵y1.d dVar, CancellationSignal cancellationSignal, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i3 & 2) != 0) {
            cancellationSignal = null;
        }
        return uVar.query(dVar, cancellationSignal);
    }

    public final void a() {
        assertNotMainThread();
        p۰۸۵y1.a aVarA = ((p۰۸۹z1.g) getOpenHelper()).a();
        getInvalidationTracker().f(aVarA);
        if (aVarA.h()) {
            aVarA.y();
        } else {
            aVarA.d();
        }
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && !(!isMainThread$room_runtime_release())) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void b() {
        ((p۰۸۹z1.g) getOpenHelper()).a().c();
        if (inTransaction()) {
            return;
        }
        p invalidationTracker = getInvalidationTracker();
        if (invalidationTracker.f۷۵۹۴f.compareAndSet(false, true)) {
            invalidationTracker.f۷۵۸۹a.getQueryExecutor().execute(invalidationTracker.f۷۶۰۱m);
        }
    }

    @Y1.a
    public void beginTransaction() {
        assertNotMainThread();
        a();
    }

    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.readWriteLock.writeLock();
            p۰۴۵m2.j.e(writeLock, "readWriteLock.writeLock()");
            writeLock.lock();
            try {
                getInvalidationTracker().e();
                ((p۰۸۹z1.g) getOpenHelper()).close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public p۰۸۵y1.e compileStatement(String str) {
        p۰۴۵m2.j.f(str, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return ((p۰۸۹z1.g) getOpenHelper()).a().w(str);
    }

    public abstract p createInvalidationTracker();

    public abstract p۰۸۵y1.b createOpenHelper(h hVar);

    @Y1.a
    public void endTransaction() {
        b();
    }

    public final Map<Class<Object>, Object> getAutoMigrationSpecs() {
        return this.autoMigrationSpecs;
    }

    public List<v1.a> getAutoMigrations(Map<Class<Object>, Object> map) {
        p۰۴۵m2.j.f(map, "autoMigrationSpecs");
        return Z1.w.f۶۸۷۷h;
    }

    public final Map<String, Object> getBackingFieldMap() {
        return this.backingFieldMap;
    }

    public final Lock getCloseLock$room_runtime_release() {
        ReentrantReadWriteLock.ReadLock lock = this.readWriteLock.readLock();
        p۰۴۵m2.j.e(lock, "readWriteLock.readLock()");
        return lock;
    }

    public p getInvalidationTracker() {
        return this.invalidationTracker;
    }

    public p۰۸۵y1.b getOpenHelper() {
        p۰۸۵y1.b bVar = this.internalOpenHelper;
        if (bVar != null) {
            return bVar;
        }
        p۰۴۵m2.j.j("internalOpenHelper");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        p۰۴۵m2.j.j("internalQueryExecutor");
        throw null;
    }

    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return Z1.y.f۶۸۷۹h;
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return Z1.x.f۶۸۷۸h;
    }

    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        p۰۴۵m2.j.j("internalTransactionExecutor");
        throw null;
    }

    public <T> T getTypeConverter(Class<T> cls) {
        p۰۴۵m2.j.f(cls, "klass");
        return (T) this.typeConverters.get(cls);
    }

    public boolean inTransaction() {
        return ((p۰۸۹z1.g) getOpenHelper()).a().N();
    }

    public void init(h hVar) {
        p۰۴۵m2.j.f(hVar, "configuration");
        this.internalOpenHelper = createOpenHelper(hVar);
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        Iterator<Class<Object>> it = requiredAutoMigrationSpecs.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            List list = hVar.f۷۵۷۸k;
            int i3 = -1;
            if (zHasNext) {
                Class<Object> next = it.next();
                int size = list.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i4 = size - 1;
                        if (next.isAssignableFrom(list.get(size).getClass())) {
                            bitSet.set(size);
                            i3 = size;
                            break;
                        } else if (i4 < 0) {
                            break;
                        } else {
                            size = i4;
                        }
                    }
                }
                if (i3 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.autoMigrationSpecs.put(next, list.get(i3));
            } else {
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i5 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                        }
                        if (i5 < 0) {
                            break;
                        } else {
                            size2 = i5;
                        }
                    }
                }
                Iterator<v1.a> it2 = getAutoMigrations(this.autoMigrationSpecs).iterator();
                while (true) {
                    boolean zContainsKey = false;
                    if (!it2.hasNext()) {
                        break;
                    }
                    v1.a next2 = it2.next();
                    int i6 = next2.startVersion;
                    int i7 = next2.endVersion;
                    t tVar = hVar.f۷۵۷۱d;
                    LinkedHashMap linkedHashMap = tVar.f۷۶۰۴a;
                    if (linkedHashMap.containsKey(Integer.valueOf(i6))) {
                        Map map = (Map) linkedHashMap.get(Integer.valueOf(i6));
                        if (map == null) {
                            map = Z1.x.f۶۸۷۸h;
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(i7));
                    }
                    if (!zContainsKey) {
                        tVar.a(next2);
                    }
                }
                p۰۸۵y1.b openHelper = getOpenHelper();
                if (!B.class.isInstance(openHelper)) {
                    openHelper = null;
                }
                H.h(openHelper);
                p۰۸۵y1.b openHelper2 = getOpenHelper();
                H.h(AbstractC۰۵۱۱b.class.isInstance(openHelper2) ? openHelper2 : null);
                boolean z3 = hVar.f۷۵۷۳f == 3;
                p۰۸۹z1.g gVar = (p۰۸۹z1.g) getOpenHelper();
                if (gVar.f۱۲۴۷۳k.f۶۷۶۶i != Y1.m.f۶۷۷۱a) {
                    p۰۸۹z1.f fVar = (p۰۸۹z1.f) gVar.f۱۲۴۷۳k.getValue();
                    p۰۴۵m2.j.f(fVar, "sQLiteOpenHelper");
                    fVar.setWriteAheadLoggingEnabled(z3);
                }
                gVar.f۱۲۴۷۴l = z3;
                this.mCallbacks = hVar.f۷۵۷۲e;
                this.internalQueryExecutor = hVar.f۷۵۷۴g;
                this.internalTransactionExecutor = new E();
                this.allowMainThreadQueries = false;
                this.writeAheadLoggingEnabled = z3;
                Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
                BitSet bitSet2 = new BitSet();
                Iterator<Map.Entry<Class<?>, List<Class<?>>>> it3 = requiredTypeConverters.entrySet().iterator();
                while (true) {
                    boolean zHasNext2 = it3.hasNext();
                    List list2 = hVar.f۷۵۷۷j;
                    if (zHasNext2) {
                        Map.Entry<Class<?>, List<Class<?>>> next3 = it3.next();
                        Class<?> key = next3.getKey();
                        for (Class<?> cls : next3.getValue()) {
                            int size3 = list2.size() - 1;
                            if (size3 < 0) {
                                size3 = -1;
                                break;
                            }
                            while (true) {
                                int i8 = size3 - 1;
                                if (cls.isAssignableFrom(list2.get(size3).getClass())) {
                                    bitSet2.set(size3);
                                    break;
                                } else {
                                    if (i8 < 0) {
                                        size3 = -1;
                                        break;
                                    }
                                    size3 = i8;
                                }
                            }
                            if (!(size3 >= 0)) {
                                throw new IllegalArgumentException(("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                            this.typeConverters.put(cls, list2.get(size3));
                        }
                    } else {
                        int size4 = list2.size() - 1;
                        if (size4 < 0) {
                            return;
                        }
                        while (true) {
                            int i9 = size4 - 1;
                            if (!bitSet2.get(size4)) {
                                throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                            if (i9 < 0) {
                                return;
                            } else {
                                size4 = i9;
                            }
                        }
                    }
                }
            }
        }
    }

    public void internalInitInvalidationTracker(p۰۸۵y1.a aVar) {
        p۰۴۵m2.j.f(aVar, "db");
        p invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        synchronized (invalidationTracker.f۷۶۰۰l) {
            if (invalidationTracker.f۷۵۹۵g) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
            } else {
                aVar.o("PRAGMA temp_store = MEMORY;");
                aVar.o("PRAGMA recursive_triggers='ON';");
                aVar.o("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                invalidationTracker.f(aVar);
                invalidationTracker.f۷۵۹۶h = aVar.w("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
                invalidationTracker.f۷۵۹۵g = true;
            }
        }
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        p۰۸۵y1.a aVar = this.mDatabase;
        return p۰۴۵m2.j.a(aVar != null ? Boolean.valueOf(aVar.isOpen()) : null, Boolean.TRUE);
    }

    public final boolean isOpenInternal() {
        p۰۸۵y1.a aVar = this.mDatabase;
        return aVar != null && aVar.isOpen();
    }

    public Cursor query(String str, Object[] objArr) {
        p۰۴۵m2.j.f(str, "query");
        return ((p۰۸۹z1.g) getOpenHelper()).a().x(new p۰۸۷z.s(str, objArr));
    }

    public <V> V runInTransaction(Callable<V> callable) {
        p۰۴۵m2.j.f(callable, "body");
        beginTransaction();
        try {
            V vCall = callable.call();
            setTransactionSuccessful();
            return vCall;
        } finally {
            endTransaction();
        }
    }

    public final void setAutoMigrationSpecs(Map<Class<Object>, Object> map) {
        p۰۴۵m2.j.f(map, "<set-?>");
        this.autoMigrationSpecs = map;
    }

    @Y1.a
    public void setTransactionSuccessful() {
        ((p۰۸۹z1.g) getOpenHelper()).a().t();
    }

    public final Cursor query(p۰۸۵y1.d dVar) {
        p۰۴۵m2.j.f(dVar, "query");
        return query$default(this, dVar, null, 2, null);
    }

    public void runInTransaction(Runnable runnable) {
        p۰۴۵m2.j.f(runnable, "body");
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public Cursor query(p۰۸۵y1.d dVar, CancellationSignal cancellationSignal) {
        p۰۴۵m2.j.f(dVar, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return cancellationSignal != null ? ((p۰۸۹z1.g) getOpenHelper()).a().E(dVar, cancellationSignal) : ((p۰۸۹z1.g) getOpenHelper()).a().x(dVar);
    }
}
