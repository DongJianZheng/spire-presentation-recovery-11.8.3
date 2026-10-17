package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprtah implements sprvd {
   private int spr_u2018_;
   private SecureRandom spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_ = true;

   public sprtah(int i) {
      this.spr_u2026_ = true;
      this.spr_u203C_ = -1;
      this.spr_u201D_ = i;
      if (i == 0) {
         throw new IllegalArgumentException(sprtada.spr_u2156__u201C_/* $VF was: spr⅖“ */(".A,X`W)D(Q2\u00143D%W)R)Q$"));
      }
   }

   public sprtah spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2020_ = securerandom;
      return this;
   }

   public sprtah spr_u2154__u2013_/* $VF was: spr⅔– */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }

   @Override
   public SecureRandom spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new SecureRandom();
      }

      return this.spr_u2020_;
   }

   public sprtah spr_u244A__u2013_/* $VF was: spr⑊– */() {
      this.spr_u2026_ = false;
      return this;
   }

   public sprtah spr_u2447__u00AC_/* $VF was: spr⑇¬ */() {
      this.spr_u2026_ = true;
      return this;
   }

   @Override
   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u252C__u2013_/* $VF was: spr┬– */() {
      return this.spr_u2026_;
   }

   public sprtah spr_u21C6__u00AC_/* $VF was: spr⇆¬ */(int i, int j) {
      if (this.spr_u201D_ != 7 && this.spr_u201D_ != 8 && this.spr_u201D_ != 9) {
         throw new IllegalStateException(
            sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7\u00017\u0000V%\u001a#\u00196\u001f0\u001e)\u0005d\u0015%\u0018d\u0019*\u001a=V&\u0013d\u00037\u0013 V3\u001f0\u001ed7\u0001%"
            )
         );
      }

      if (j < 6) {
         throw new IllegalArgumentException(sprtada.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y)Z)Y5Y`W(A._\u0013]:Q`]3\u0014v"));
      }

      this.spr_u203C_ = i;
      this.spr_u2018_ = j - 6;
      return this;
   }

   @Override
   public int spr_u2247__u2013_/* $VF was: spr≇– */() {
      return this.spr_u203C_;
   }

   @Override
   public sprvl spr_u2542__u2013_/* $VF was: spr╂– */(byte[] abyte) throws sprtqg {
      return this.spr_u203C_ > 0 ? new sprjtg(this, abyte) : new sprmbh(this, abyte);
   }

   @Override
   public int spr_u233E__u00AC_/* $VF was: spr⌾¬ */() {
      return this.spr_u2018_;
   }

   public static int spr_u215B__u2326_(sprtah arg0) {
      return arg0.spr_u201D_;
   }

   public static int spr_u2522__u232B_(sprtah arg0) {
      return arg0.spr_u203C_;
   }

   public static boolean spr_u2520__u232B_(com.spire.presentation.packages.sprtah arg0) {
      boolean recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int spr_u3028__u2326_(com.spire.presentation.packages.sprtah arg0) {
      int recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }
}
