package com.spire.presentation.packages;

public enum sprwxs {
   spr_u2031_(sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u001dp7J\u0015F\u001dJ\u0017"), (byte)-1),
   spr_u2018_(sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0005J\u0001I\u001f@\u0004"), (byte)0),
   spr_u203C_(sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u001fF\u0003"), (byte)1);

   private byte spr_u2020_;
   private String spr_u2026_;

   public static sprwxs spr_u2588__u2556_/* $VF was: spr█╖ */(long i) {
      sprwxs[] asprwxs = values();

      int a;
      for (int k = a = 0; k < asprwxs.length; k = ++a) {
         if (i == asprwxs[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprwxs[a];
         }
      }

      throw new sprdmia(sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u001c\u000f\u001bN\u0005JS[\u001bF\u0000\u000f\u0000V\u001eM\u001cC\u001cH\n{\n_\u0016"));
   }

   static {
      sprwxs[] asprwxs = new sprwxs[3];
      boolean flag = true;
      asprwxs[0] = spr_u2031_;
      asprwxs[1] = spr_u2018_;
      asprwxs[2] = spr_u203C_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   private sprwxs(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2020_ = (byte)value;
   }
}
