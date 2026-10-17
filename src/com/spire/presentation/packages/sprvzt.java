package com.spire.presentation.packages;

import java.util.Iterator;

public class sprvzt extends sprvzs {
   private sprvrx<sprxyt> spr_u2026_;
   private sprodu spr_u203C_;
   private static final sprusca spr_u201D_;
   private spriau spr_u2031_;

   public sprodu spr_u2523__u2550_/* $VF was: spr┣═ */() {
      return this.spr_u203C_;
   }

   public sprvzt() {
   }

   public sprxyt[] spr_u2476__u254B_/* $VF was: spr⑶╋ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprxyt[] asprxyt = new sprxyt[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprxyt[])sprvrx.toArray(asprxyt);
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "control";
      spr_u201D_ = new sprusca(astring);
   }

   public sprvzt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public spriau spr_u251D__u2550_/* $VF was: spr┝═ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         while (i != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */()) {
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15 && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s)) {
               break;
            }

            i = 0;
            if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprxyt sprxyt = null;

                     sprvzt sprvzt;
                     label39: {
                        try {
                           sprxyt = new sprxyt(sprlnga);
                        } catch (Exception exception) {
                           sprvzt = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprvzt = this;
                     }

                     sprvzt.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprxyt);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprxyt)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "control");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprodu() {
         @Override
         public sprxyt spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */() {
            return sprvzt.this.spr_u2531__u2550_/* $VF was: spr┱═ */();
         }
      };
      this.spr_u2031_ = new sprdzt(this);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u224C__u254B_(com.spire.presentation.packages.sprxyt arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprxyt spr_u252C__u2550_(com.spire.presentation.packages.sprvzt arg0) {
      com.spire.presentation.packages.sprxyt recoveredValue0 = arg0.spr_u2531__u2550_();
      return recoveredValue0;
   }

   public static void spr_u2339__u2550_(com.spire.presentation.packages.sprvzt arg0, com.spire.presentation.packages.sprxyt arg1) {
      arg0.spr_u224C__u254B_((com.spire.presentation.packages.sprxyt)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprxyt spr_u2531__u2550_() {
      com.spire.presentation.packages.sprxyt recoveredValue1 = new com.spire.presentation.packages.sprxyt();
      com.spire.presentation.packages.sprxyt recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprxyt)(recoveredValue2);
   }
}
