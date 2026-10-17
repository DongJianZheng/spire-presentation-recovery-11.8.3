package com.spire.presentation.packages;

public enum sprqzq {
   spr_u203C_(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\b5\u001e\u000369\u001d9\u00148"), (byte)0),
   spr_u2026_(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */(")9\b5\u001f/"), (byte)1),
   spr_u2020_("Category", (byte)2),
   spr_u201D_(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("KBrCorRCD~~_rHh"), (byte)3),
   spr_u2018_(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("KBrCorRCDnzY~Jt_b"), (byte)4);

   private byte spr_u00B6_;
   private String spr_u201C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   static {
      sprqzq[] asprqzq = new sprqzq[5];
      boolean flag = true;
      asprqzq[0] = spr_u203C_;
      asprqzq[1] = spr_u2026_;
      asprqzq[2] = spr_u2020_;
      asprqzq[3] = spr_u201D_;
      asprqzq[4] = spr_u2018_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00B6_;
   }

   public static sprqzq spr_u2515__u2539_/* $VF was: spr┕┹ */(long i) {
      sprqzq[] asprqzq = values();

      int a;
      for (int k = a = 0; k < asprqzq.length; k = ++a) {
         if (i == asprqzq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprqzq[a];
         }
      }

      throw new sprdmia(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("43Z4\u001b*\u001f|\u000e4\u0013/Z/\u00031\u00183\u00163\u001d%.%\n9"));
   }

   private sprqzq(String name, byte value) {
      this.spr_u201C_ = name;
      this.spr_u00B6_ = (byte)value;
   }
}
