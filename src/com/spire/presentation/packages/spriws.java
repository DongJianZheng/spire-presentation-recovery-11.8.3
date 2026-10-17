package com.spire.presentation.packages;

public enum spriws {
   spr_u2020_(sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("<<\u0012*$\u0002\u001e)\u001e \u001f"), (byte)0),
   spr_u2019_(sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u001e<\u0012+\b"), (byte)1),
   spr_u2026_("Category", (byte)2),
   spr_u2031_(sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\\%]8l\u0005]\u0013`)A%V?"), (byte)3),
   spr_u00B6_(sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\\%]8l\u0005]\u0013p-G)T#A5"), (byte)4),
   spr_u203C_(sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("r _\u0013c#Z\"G?"), (byte)5);

   private String spr_u201C_;
   private byte spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   static {
      spriws[] aspriws = new spriws[6];
      boolean flag = true;
      aspriws[0] = spr_u2020_;
      aspriws[1] = spr_u2019_;
      aspriws[2] = spr_u2026_;
      aspriws[3] = spr_u2031_;
      aspriws[4] = spr_u00B6_;
      aspriws[5] = spr_u203C_;
   }

   public static spriws spr_u25A4__u2556_/* $VF was: spr▤╖ */(int i) {
      spriws[] aspriws = values();

      int a;
      for (int k = a = 0; k < aspriws.length; k = ++a) {
         if (i == aspriws[a].spr_u2540_/* $VF was: spr╀ */()) {
            return aspriws[a];
         }
      }

      throw new sprdmia(sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0014n\u0013/\r+[:\u0013'\bn\b:\t'\u0015):\"\u0012)\u0015#\u001e \u000f"));
   }

   private spriws(String name, byte value) {
      this.spr_u201C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
