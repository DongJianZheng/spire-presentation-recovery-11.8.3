package com.spire.presentation.packages;

public class sprzxx extends sprwmx {
   private static int[] spr_u203C_;
   public static final int spr_u201D_ = 1035;
   private sprsny spr_u2031_;

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u203C_;
   }

   static {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 61440;
      aint[1] = Integer.MAX_VALUE;
      spr_u203C_ = aint;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int a = sprpkja.spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */(
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */()
      );
      sprsny sprsny = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprryx.spr_u2030__u2587_/* $VF was: spr‰▇ */(sprujo), sprsny.class);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprsny);
      if (sprsny == null) {
         throw new Exception(sprlfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("f.Q3Q|J2\u0003\u0018D;`3M(B5M9Qr"));
      }

      if (sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < a) {
         throw new Exception(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u00103\t*\u0006\"\u0011&\u0001c!$\u0002\u0000\n-\u0011\"\f-\u00001E1\u0000 \n1\u00010K"));
      }
   }

   public sprsny spr_u2446__u2589_/* $VF was: spr⑆▉ */() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_;
      }

      this.spr_u2031_ = (sprsny)this.spr_u2122__u2556_/* $VF was: spr™╖ */(61440);
      if (this.spr_u2031_ == null && this.spr_u3180__u2584_/* $VF was: sprㆀ▄ */()) {
         this.spr_u2031_ = new sprsny();
         this.spr_u2031_.spr_u2587__u2584_/* $VF was: spr▇▄ */(true);
         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(this.spr_u2031_);
      }

      return this.spr_u2031_;
   }

   public void spr_u2515__u2584_/* $VF was: spr┕▄ */() {
      sprsny a = new sprsny();
      a.spr_u2515__u2584_/* $VF was: spr┕▄ */();
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)15);
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
   }

   public sprzxx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)15);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1035);
   }
}
