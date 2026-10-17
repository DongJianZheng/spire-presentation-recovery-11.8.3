/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkep
 *  com.spire.presentation.packages.sprrnr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkep;
import com.spire.presentation.packages.sprrnr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxlq
extends recovery.build.EnumBase<sprxlq> {
    public static final /* enum */ sprxlq spr_u201C_ = new sprxlq(sprrnr.spr_u2156__u201C_("\u0003j\u001aa\u0017g\u0000`\u0011o\u0011g\n`\u001az\u0017{\u0000z\u001c~\u0000"), 0, sprkep.spr_u2156__u201C_("K\u0017R\u001c_\u001aH\u001dY\u0012Y\u001aB\u001dR\u0007_\u0006H\u0007T\u0003H"), 0);
    private static final /* synthetic */ sprxlq[] spr_u2018_;
    public static final /* enum */ sprxlq spr_u2020_ = new sprxlq(sprrnr.spr_u2156__u201C_("\u0003j\u001aa\u0017g\u0000`\u0011o\u0011g\n`\u001a~\n}\u0011}\u0006|\f~\u0011"), 1, sprkep.spr_u2156__u201C_("K\u0017R\u001c_\u001aH\u001dY\u0012Y\u001aB\u001dR\u0003B\u0000Y\u0000N\u0001D\u0003Y"), 1);
    public static final /* enum */ sprxlq spr_u2026_ = new sprxlq(sprrnr.spr_u2156__u201C_("\u0003j\u001aa\u0017g\u0000`\u0011o\u0011g\n`\u001ah\fb\tq\u0017g\u0002f\u0011"), 2, sprkep.spr_u2156__u201C_("K\u0017R\u001c_\u001aH\u001dY\u0012Y\u001aB\u001dR\u0015D\u001fA\f_\u001aJ\u001bY"), 0);
    public static final /* enum */ sprxlq spr_u203C_ = new sprxlq(sprrnr.spr_u2156__u201C_("h\u0001q\n|\fk\u000bz\u0004z\fa\u000bq\u0003g\tb\u001ab\u0000h\u0011"), 3, sprkep.spr_u2156__u201C_("\u0015I\fB\u0001D\u0016C\u0007L\u0007D\u001cC\fK\u001aA\u001fR\u001fH\u0015Y"), 1);
    private int spr_u201D_;
    private String spr_u2031_;

    private sprxlq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprxlq[] values() {
        return (sprxlq[])spr_u2018_.clone();
    }

    static {
        sprxlq[] sprxlqArray = new sprxlq[4];
        sprxlqArray[0] = spr_u201C_;
        sprxlqArray[1] = spr_u2020_;
        sprxlqArray[2] = spr_u2026_;
        sprxlqArray[3] = spr_u203C_;
        spr_u2018_ = sprxlqArray;
    }

    public static sprxlq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxlq.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }
}

