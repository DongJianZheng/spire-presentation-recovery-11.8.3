package recovery.build;

/** Compile-time superclass only. Build metadata redirects references to JDK Enum.
 * This class must never appear in a restored runtime directory.
 */
public abstract class EnumBase<T extends EnumBase<T>> implements Comparable<T>, java.io.Serializable {
    private final String name;
    private final int ordinal;

    protected EnumBase(String name, int ordinal) {
        this.name = name;
        this.ordinal = ordinal;
    }

    public final String name() { return name; }
    public final int ordinal() { return ordinal; }
    @Override public String toString() { return name; }
    @Override public final boolean equals(Object other) { return this == other; }
    @Override public final int hashCode() { return System.identityHashCode(this); }
    @Override public final int compareTo(T other) {
        if (getClass() != other.getClass() && getClass().getSuperclass() != other.getClass().getSuperclass())
            throw new ClassCastException();
        return ordinal - other.ordinal();
    }

    public static <T extends EnumBase<T>> T valueOf(Class<T> type, String name) {
        if (name == null) throw new NullPointerException("Name is null");
        try {
            for (Object value : (Object[])type.getMethod("values").invoke(null)) {
                T candidate = type.cast(value);
                if (candidate.name().equals(name)) return candidate;
            }
        } catch (ReflectiveOperationException error) {
            throw new IllegalArgumentException("Not a declared enum source: " + type.getName(), error);
        }
        throw new IllegalArgumentException("No enum constant " + type.getCanonicalName() + "." + name);
    }
}
