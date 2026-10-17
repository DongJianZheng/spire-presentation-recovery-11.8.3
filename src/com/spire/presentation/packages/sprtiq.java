/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprvzp;
import java.lang.reflect.Field;
import java.util.Locale;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprtiq
extends sprvzp {
    @Override
    public String spr_u258C__u00A9_(Field arg0) {
        return sprtiq.spr_u25A7__u2531_(arg0.getName(), ".").toLowerCase(Locale.ENGLISH);
    }

    public sprtiq(String arg0, int arg1) {
        super(arg0, arg1, null);
    }
}
