package com.spire.presentation.packages;

public class sprmay extends sprwmx {
   private sprxzx spr_u203C_;
   public static final int spr_u201D_ = 4057;
   private static int[] spr_u2031_;

   public void spr_u2511__u2587_/* $VF was: spr┑▇ */(String s) {
      this.spr_u250C__u2588_/* $VF was: spr┌█ */((short)2, s);
   }

   public String spr_u258E__u2587_/* $VF was: spr▎▇ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)1);
   }

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u2031_;
   }

   public String spr_u222F__u2588_/* $VF was: spr∯█ */(short i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprcby
            && ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == i) {
            return ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2327_/* $VF was: spr⌧ */();
         }
      }

      return "";
   }

   public void spr_u250C__u2588_/* $VF was: spr┌█ */(short i, String s) {
      int j = 0;
      int a;
      int l = a = 0;

      while (true) {
         if (l >= this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size()) {
            l = j;
            break;
         }

         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprcby
            && ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == i) {
            ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
            byte b0;
            l = b0 = 1;
            break;
         }

         l = ++a;
      }

      if (l == 0) {
         sprcby sprcby = new sprcby(s, (short)i);
         this.spr_u215B__u2584_/* $VF was: spr⅛▄ */(sprcby);
      }
   }

   public void spr_u254B__u2587_/* $VF was: spr╋▇ */(String s) {
      this.spr_u250C__u2588_/* $VF was: spr┌█ */((short)1, s);
   }

   public String spr_u25A1__u2587_/* $VF was: spr□▇ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)2);
   }

   public sprmay() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4057);
   }

   public void spr_u2109__u2587_/* $VF was: spr℉▇ */(String s) {
      this.spr_u250C__u2588_/* $VF was: spr┌█ */((short)0, s);
   }

   public String spr_u232D__u2587_/* $VF was: spr⌭▇ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)0);
   }

   @Override
   public boolean equals(Object object) {
      sprmay a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprmay.class)) == null) {
         return super.equals(object);
      } else if (this.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2544__u2589_/* $VF was: spr╄▉ */() != a.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2544__u2589_/* $VF was: spr╄▉ */()) {
         return false;
      } else if (this.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u251C__u2588_/* $VF was: spr├█ */() != a.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u251C__u2588_/* $VF was: spr├█ */()) {
         return false;
      } else if (this.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2525__u2589_/* $VF was: spr┥▉ */() != a.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2525__u2589_/* $VF was: spr┥▉ */()) {
         return false;
      } else if (this.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u215B__u2588_/* $VF was: spr⅛█ */() != a.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u215B__u2588_/* $VF was: spr⅛█ */()) {
         return false;
      } else if (this.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2021__u2589_/* $VF was: spr‡▉ */() != a.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2021__u2589_/* $VF was: spr‡▉ */()) {
         return false;
      } else if (this.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2524__u2588_/* $VF was: spr┤█ */() != a.spr_u2553__u2587_/* $VF was: spr╓▇ */().spr_u2524__u2588_/* $VF was: spr┤█ */()) {
         return false;
      } else if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u25A1__u2587_/* $VF was: spr□▇ */(), a.spr_u25A1__u2587_/* $VF was: spr□▇ */())) {
         return false;
      } else {
         return !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u258E__u2587_/* $VF was: spr▎▇ */(), a.spr_u258E__u2587_/* $VF was: spr▎▇ */())
            ? false
            : sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u232D__u2587_/* $VF was: spr⌭▇ */(), a.spr_u232D__u2587_/* $VF was: spr⌭▇ */());
      }
   }

   public sprxzx spr_u2553__u2587_/* $VF was: spr╓▇ */() {
      if (this.spr_u203C_ != null) {
         return this.spr_u203C_;
      }

      this.spr_u203C_ = (sprxzx)this.spr_u2122__u2556_/* $VF was: spr™╖ */(4058);
      if (this.spr_u203C_ == null && this.spr_u3180__u2584_/* $VF was: sprㆀ▄ */()) {
         this.spr_u203C_ = new sprxzx();
         this.spr_u215B__u2584_/* $VF was: spr⅛▄ */(this.spr_u203C_);
      }

      return this.spr_u203C_;
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 4058;
      aint[1] = Integer.MAX_VALUE;
      aint[2] = 4026;
      aint[3] = 0;
      aint[4] = 4026;
      aint[5] = 1;
      aint[6] = 4026;
      aint[7] = 2;
      spr_u2031_ = aint;
   }
}
