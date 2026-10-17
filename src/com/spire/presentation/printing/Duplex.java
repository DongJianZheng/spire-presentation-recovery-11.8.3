/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spregm
 *  com.spire.presentation.packages.sprign
 */
package com.spire.presentation.printing;

import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprign;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class Duplex
extends recovery.build.EnumBase<Duplex> {
    private int spr_u203C_;
    public static final /* enum */ Duplex Simplex;
    public static final /* enum */ Duplex Horizontal;
    public static final /* enum */ Duplex Vertical;
    private static final /* synthetic */ Duplex[] spr_u201D_;
    public static final /* enum */ Duplex Default;
    private String spr_u2031_;

    private Duplex(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public static Duplex[] values() {
        return (Duplex[])spr_u201D_.clone();
    }

    static {
        Default = new Duplex("Default", 0, "Default", -1);
        Horizontal = new Duplex("Horizontal", 1, "Horizontal", 3);
        Simplex = new Duplex(sprign.spr_u2156__u201C_("\u001aM$T%A1"), 2, spregm.spr_u2156__u201C_("\u0004;:\";7/"), 1);
        Vertical = new Duplex("Vertical", 3, "Vertical", 2);
        Duplex[] duplexArray = new Duplex[4];
        duplexArray[0] = Default;
        duplexArray[1] = Horizontal;
        duplexArray[2] = Simplex;
        duplexArray[3] = Vertical;
        spr_u201D_ = duplexArray;
    }

    public static Duplex valueOf(String name) {
        return recovery.build.EnumBase.valueOf(Duplex.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public int getValue() {
        return this.spr_u203C_;
    }
}

