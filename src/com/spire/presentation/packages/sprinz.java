package com.spire.presentation.packages;

public enum sprinz {
   spr_u2020_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aI:C"), (byte)0),
   spr_u201C_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u;J=B"), (byte)1),
   spr_u2018_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010I R1B"), (byte)2),
   spr_u00B6_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010G'N1B"), (byte)3),
   spr_u2031_(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010I y\u0010G'N1B"), (byte)4);

   private String spr_u2026_;
   private byte spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public static sprinz spr_u222F__u2592_/* $VF was: spr∯▒ */(int i) {
      sprinz[] asprinz = values();

      int a;
      for (int k = a = 0; k < asprinz.length; k = ++a) {
         if (i == asprinz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprinz[a];
         }
      }

      throw new sprdmia(sprepy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aItN5P1\u0006 N=UtU T=H3g8O3H9C:R"));
   }

   static {
      sprinz[] asprinz = new sprinz[5];
      boolean flag = true;
      asprinz[0] = spr_u2020_;
      asprinz[1] = spr_u201C_;
      asprinz[2] = spr_u2018_;
      asprinz[3] = spr_u00B6_;
      asprinz[4] = spr_u2031_;
   }

   private sprinz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
