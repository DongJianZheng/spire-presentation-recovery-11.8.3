/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprquba
 *  com.spire.presentation.packages.sprsva
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprquba;
import com.spire.presentation.packages.sprsva;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spraus
extends recovery.build.EnumBase<spraus> {
    public static final /* enum */ spraus spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ spraus spr_u2026_;
    public static final /* enum */ spraus spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ spraus[] spr_u2031_;

    public static spraus valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spraus.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static spraus[] values() {
        return (spraus[])spr_u2031_.clone();
    }

    private spraus(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2020_ = value;
    }

    public static spraus spr_u2156__u2557_(long value) {
        int a;
        spraus[] a2 = spraus.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        return spr_u2018_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    static {
        spr_u2026_ = new spraus(sprsva.spr_u2156__u201C_(")3)9"), 0, sprquba.spr_u2156__u201C_("v%v/"), -1);
        spr_u2018_ = new spraus(sprsva.spr_u2156__u201C_("?+3$70549"), 1, sprquba.spr_u2156__u201C_(")t%{!o#k/"), 0);
        spr_u203C_ = new spraus(sprsva.spr_u2156__u201C_("$322395?+3$70549"), 2, sprquba.spr_u2156__u201C_("{%m$l/j)t%{!o#k/"), 1);
        spraus[] sprausArray = new spraus[3];
        sprausArray[0] = spr_u2026_;
        sprausArray[1] = spr_u2018_;
        sprausArray[2] = spr_u203C_;
        spr_u2031_ = sprausArray;
    }
}

