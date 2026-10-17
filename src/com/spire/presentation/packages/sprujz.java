package com.spire.presentation.packages;

public enum sprujz {
   spr_u2031_(sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("VSvF}Nw"), (byte)0),
   spr_u2020_(sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("]J}RwX|"), (byte)1);

   private byte spr_u2026_;
   private String spr_u201D_;

   public static sprujz spr_u2524__u2594_/* $VF was: spr┤▔ */(int i) {
      sprujz[] asprujz = values();

      int a;
      for (int k = a = 0; k < asprujz.length; k = ++a) {
         if (i == asprujz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprujz[a];
         }
      }

      throw new sprdmia(sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("rw\u001cp]nY8HpUk\u001ckHjUv[YPq[vQ}Rl"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   static {
      sprujz[] asprujz = new sprujz[2];
      boolean flag = true;
      asprujz[0] = spr_u2031_;
      asprujz[1] = spr_u2020_;
   }

   private sprujz(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
