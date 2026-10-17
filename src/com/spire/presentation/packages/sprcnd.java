package com.spire.presentation.packages;

public abstract class sprcnd implements sprff, sprqk {
   private final sprff spr_u2031_;

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      if (k + j > abyte1.length) {
         throw new sprjkd(sprvdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X,C)B-\u0017;B?Q<EyC6XyD1X+C"));
      }

      if (i + j > abyte.length) {
         throw new sprjkd(spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0001v\u001arOd\u001a`\tc\u001d&\u001bi\u0000&\u001ck\u000ej\u0003"));
      }

      int l = i;
      int i1 = i + j;
      int j1 = k;

      for (int k1 = l; k1 < i1; k1 = l) {
         int l1 = j1++;
         byte b0 = this.spr_u00A7__u06E9_/* $VF was: spr§۩ */(abyte[l]);
         l++;
         abyte1[l1] = b0;
      }

      return j;
   }

   public abstract byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte b0);

   @Override
   public final byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      return this.spr_u00A7__u06E9_/* $VF was: spr§۩ */((byte)i);
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2031_;
   }

   public sprcnd(sprff sprff) {
      this.spr_u2031_ = sprff;
   }
}
