package com.spire.presentation.packages;

public enum sprvcr {
   spr_u201D_(spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("MNmD"), (byte)-1),
   spr_u2031_(spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@@m~PMjQ"), (byte)0),
   spr_u2020_(spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("ON`JfE"), (byte)1);

   private byte spr_u2018_;
   private String spr_u2026_;

   public static sprvcr spr_u2504__u2539_/* $VF was: spr┄┹ */(long i) {
      sprvcr[] asprvcr = values();

      int a;
      for (int k = a = 0; k < asprvcr.length; k = ++a) {
         if (i == asprvcr[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprvcr[a];
         }
      }

      throw new sprdmia(spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("MN#IbWf\u0001wIjR#RzLaNoNdXWXsD"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   static {
      sprvcr[] asprvcr = new sprvcr[3];
      boolean flag = true;
      asprvcr[0] = spr_u201D_;
      asprvcr[1] = spr_u2031_;
      asprvcr[2] = spr_u2020_;
   }

   private sprvcr(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
