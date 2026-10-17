/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdlca
 *  com.spire.presentation.packages.sprnlaa
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdlca;
import com.spire.presentation.packages.sprnlaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ImportDataFormat
extends recovery.build.EnumBase<ImportDataFormat> {
    public static final /* enum */ ImportDataFormat PPTX;
    public static final /* enum */ ImportDataFormat PPT;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ ImportDataFormat ODP;
    private static final /* synthetic */ ImportDataFormat[] spr_u2031_;

    public int getValue() {
        return this.spr_u203C_;
    }

    static {
        PPT = new ImportDataFormat(sprdlca.spr_u2156__u201C_("NmJ"), 0, sprnlaa.spr_u2156__u201C_("C\u0017g"), 0);
        PPTX = new ImportDataFormat(sprdlca.spr_u2156__u201C_("mNiF"), 1, sprnlaa.spr_u2156__u201C_("7c\u0013k"), 1);
        ODP = new ImportDataFormat(sprdlca.spr_u2156__u201C_("QyN"), 2, sprnlaa.spr_u2156__u201C_("\\\u0003c"), 2);
        ImportDataFormat[] importDataFormatArray = new ImportDataFormat[3];
        importDataFormatArray[0] = PPT;
        importDataFormatArray[1] = PPTX;
        importDataFormatArray[2] = ODP;
        spr_u2031_ = importDataFormatArray;
    }

    private ImportDataFormat(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static ImportDataFormat valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ImportDataFormat.class, name);
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static ImportDataFormat[] values() {
        return (ImportDataFormat[])spr_u2031_.clone();
    }
}

