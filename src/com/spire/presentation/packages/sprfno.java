package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprfno {
   private sprwvn spr_u203C_ = new sprwvn();
   private sprxln spr_u201D_;
   public sprgeja spr_u2031_;

   public sprfno(sprgeja sprgeja) {
      this.spr_u2031_ = sprgeja;
   }

   public void spr_u215D__u2514_/* $VF was: spr⅝└ */(sprxln sprxln) {
      this.spr_u201D_ = sprxln;
   }

   public void spr_u2339__u2514_/* $VF was: spr⌹└ */() {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((sprrp)iterator.next()).spr_u25A2__u00AC_/* $VF was: spr▢¬ */();
      }
   }

   public boolean spr_u2042__u2518_/* $VF was: spr⁂┘ */() {
      return this.spr_u2155__u2513_/* $VF was: spr⅕┓ */() != null && this.spr_u2155__u2513_/* $VF was: spr⅕┓ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0;
   }

   public sprxln spr_u2155__u2513_/* $VF was: spr⅕┓ */() {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_;
      }

      sprhbja sprhbja = this.spr_u2242__u2514_/* $VF was: spr≂└ */();

      try {
         if (sprhbja == null) {
            return null;
         }

         this.spr_u201D_ = sprqwo.spr_u257E__u251A_/* $VF was: spr╾┚ */(sprhbja);
         if (spr_u258C__u2514_/* $VF was: spr▌└ */(this.spr_u201D_)) {
            sprhbja.spr_u250C__u232D__uFEFF__u2014_/* $VF was: spr┌⌭﻿— */(this.spr_u2031_);
            this.spr_u201D_ = sprqwo.spr_u257E__u251A_/* $VF was: spr╾┚ */(sprhbja);
         }

         return this.spr_u201D_;
      } finally {
         if (sprhbja != null) {
            sprhbja.dispose();
         }
      }
   }

   public sprxln spr_u201D__u2514_/* $VF was: spr”└ */() {
      return this.spr_u201D_;
   }

   public abstract sprhbja spr_u2242__u2514_/* $VF was: spr≂└ */();

   public sprwvn spr_u2546__u2514_/* $VF was: spr╆└ */() {
      return this.spr_u203C_;
   }

   public void spr_u258D__u2514_/* $VF was: spr▍└ */() {
      this.spr_u201D_ = null;
   }


    private static  boolean spr_u258C__u2514_(sprxln arg0) {
        sprgeja sprgeja2 = new sprepn().spr_u322F__u20E0__u2508_(arg0);
        float f = 4000000.0f;
        return sprrgga.spr_u21A0__u203B__uFEFF__u2014_(sprgeja2.spr_u2580__u2509_()) > f || sprrgga.spr_u21A0__u203B__uFEFF__u2014_(sprgeja2.spr_u250E__u250A_()) > f || sprrgga.spr_u21A0__u203B__uFEFF__u2014_(sprgeja2.spr_u2109__u2513_()) > f || sprrgga.spr_u21A0__u203B__uFEFF__u2014_(sprgeja2.spr_u2518__u250A_()) > f;
    }
}
