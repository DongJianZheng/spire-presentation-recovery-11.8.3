package com.spire.presentation.packages;

public enum sprwica {
   spr_u2031_("Close", (byte)0),
   spr_u2019_(sprvgz.spr_u2156__u201C_/* $VF was: spr⅖“ */("x:C0j\u0001Z"), (byte)1),
   spr_u201D_(sprvgz.spr_u2156__u201C_/* $VF was: spr⅖“ */("y<[0j\u0001Z"), (byte)2),
   spr_u2026_(sprvgz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014G6j\u0001Z"), (byte)3),
   spr_u203C_(sprvgz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004@4Q\nw0O<P'j\u0001Z"), (byte)4),
   spr_u201C_(sprvgz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v W<V\nw0O<P'j\u0001Z"), (byte)5);

   private byte spr_u00B6_;
   private String spr_u2020_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public static sprwica spr_u25A7__u2155_/* $VF was: spr▧⅕ */(int i) {
      sprwica[] asprwica = values();

      int a;
      for (int k = a = 0; k < asprwica.length; k = ++a) {
         if (i == asprwica[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprwica[a];
         }
      }

      throw new sprdmia(sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eg``!~%(4`){`{4z)f'I,a'f-m.|"));
   }

   static {
      sprwica[] asprwica = new sprwica[6];
      boolean flag = true;
      asprwica[0] = spr_u2031_;
      asprwica[1] = spr_u2019_;
      asprwica[2] = spr_u201D_;
      asprwica[3] = spr_u2026_;
      asprwica[4] = spr_u203C_;
      asprwica[5] = spr_u201C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00B6_;
   }

   private sprwica(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u00B6_ = (byte)value;
   }
}
