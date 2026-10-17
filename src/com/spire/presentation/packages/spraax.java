package com.spire.presentation.packages;

import java.util.Iterator;

public class spraax extends sprvzs {
   private sprchx spr_u2026_;
   private sprucx spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprvrx<sprvut> spr_u2031_;

   public sprchx spr_u2530__u2582_/* $VF was: spr┰▂ */() {
      return this.spr_u2026_;
   }

   public sprvut[] spr_u224B__u2582_/* $VF was: spr≋▂ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprvut[] asprvut = new sprvut[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprvut[])sprvrx.toArray(asprvut);
   }

   public sprucx spr_u2243__u2582_/* $VF was: spr≃▂ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "tag";
      spr_u201D_ = new sprusca(astring);
   }

   public spraax() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprmfx(this);
      this.spr_u2026_ = new sprihx(this);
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

                     sprvut sprvut = null;

                     spraax spraax;
                     label39: {
                        try {
                           sprvut = new sprvut(sprlnga);
                        } catch (Exception exception) {
                           spraax = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        spraax = this;
                     }

                     spraax.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprvut);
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
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("p", s1, "http://schemas.openxmlformats.org/presentationml/2006/main");

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprvut)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tag");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public spraax(sprlnga sprlnga) {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u3180__u2581_(com.spire.presentation.packages.sprvut arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u25CF__u2581_(com.spire.presentation.packages.spraax arg0, com.spire.presentation.packages.sprvut arg1) {
      arg0.spr_u3180__u2581_((com.spire.presentation.packages.sprvut)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprvut spr_u2524__u2582_(com.spire.presentation.packages.spraax arg0) {
      com.spire.presentation.packages.sprvut recoveredValue0 = arg0.spr_u251C__u2581_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprvut spr_u251C__u2581_() {
      com.spire.presentation.packages.sprvut recoveredValue1 = new com.spire.presentation.packages.sprvut();
      com.spire.presentation.packages.sprvut recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprvut)(recoveredValue2);
   }
}
