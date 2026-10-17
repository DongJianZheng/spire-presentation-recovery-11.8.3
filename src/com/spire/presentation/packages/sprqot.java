package com.spire.presentation.packages;

import java.util.Iterator;

public class sprqot extends sprvzs {
   private sprvrx<sprlpt> spr_u2026_;
   private sprmrt spr_u203C_;
   private sprbqt spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprqot(sprlnga sprlnga) {
      super(sprlnga);
   }

   public sprmrt spr_u201C__u2550_/* $VF was: spr“═ */() {
      return this.spr_u203C_;
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "sldId";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprlpt[] spr_u258C__u2551_/* $VF was: spr▌║ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprlpt[] asprlpt = new sprlpt[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprlpt[])sprvrx.toArray(asprlpt);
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
               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprlpt sprlpt = null;

                     sprqot sprqot;
                     label39: {
                        try {
                           sprlpt = new sprlpt(sprlnga);
                        } catch (Exception exception) {
                           sprqot = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprqot = this;
                     }

                     sprqot.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprlpt);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprlpt)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "sldId");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprort(this);
      this.spr_u203C_ = new sprbrt(this);
   }

   public sprqot() {
   }

   public sprbqt spr_u2582__u2551_/* $VF was: spr▂║ */() {
      return this.spr_u201D_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprlpt spr_u2514__u2551_(com.spire.presentation.packages.sprqot arg0) {
      com.spire.presentation.packages.sprlpt recoveredValue0 = arg0.spr_u222E__u2550_();
      return recoveredValue0;
   }

   private void spr_u2547__u2551_(com.spire.presentation.packages.sprlpt arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u258F__u2551_(com.spire.presentation.packages.sprqot arg0, com.spire.presentation.packages.sprlpt arg1) {
      arg0.spr_u2547__u2551_((com.spire.presentation.packages.sprlpt)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprlpt spr_u222E__u2550_() {
      com.spire.presentation.packages.sprlpt recoveredValue1 = new com.spire.presentation.packages.sprlpt();
      com.spire.presentation.packages.sprlpt recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprlpt)(recoveredValue2);
   }
}
