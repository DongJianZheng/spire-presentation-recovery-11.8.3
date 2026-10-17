package com.spire.presentation.packages;

import java.util.Iterator;

public class sprqmx extends sprvzs {
   private sprktx spr_u2026_;
   private sprrqx spr_u203C_;
   private sprvrx<sprzpu> spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("p", s1, "http://schemas.openxmlformats.org/presentationml/2006/main");
      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/drawingml/2006/main") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "a", null, "http://schemas.openxmlformats.org/drawingml/2006/main");
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprzpu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cm");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprqmx() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprktx spr_u2547__u2583_/* $VF was: spr╇▃ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprxsx(this);
      this.spr_u2026_ = new sprqvx(this);
   }

   public sprqmx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprzpu[] spr_u258E__u2583_/* $VF was: spr▎▃ */() {
      sprvrx sprvrx = this.spr_u201D_;
      sprzpu[] asprzpu = new sprzpu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprzpu[])sprvrx.toArray(asprzpu);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = new sprvrx<>();
   }

   public sprrqx spr_u25D0__u2582_/* $VF was: spr◐▂ */() {
      return this.spr_u203C_;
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

                     sprzpu sprzpu = null;

                     sprqmx sprqmx;
                     label39: {
                        try {
                           sprzpu = new sprzpu(sprlnga);
                        } catch (Exception exception) {
                           sprqmx = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprqmx = this;
                     }

                     sprqmx.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprzpu);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "cm";
      spr_u2031_ = new sprusca(astring);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2122__u2583_(com.spire.presentation.packages.sprzpu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprzpu spr_u2594__u2583_(com.spire.presentation.packages.sprqmx arg0) {
      com.spire.presentation.packages.sprzpu recoveredValue0 = arg0.spr_u203C__u2583_();
      return recoveredValue0;
   }

   public static void spr_u25A0__u2582_(com.spire.presentation.packages.sprqmx arg0, com.spire.presentation.packages.sprzpu arg1) {
      arg0.spr_u2122__u2583_((com.spire.presentation.packages.sprzpu)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprzpu spr_u203C__u2583_() {
      com.spire.presentation.packages.sprzpu recoveredValue1 = new com.spire.presentation.packages.sprzpu();
      com.spire.presentation.packages.sprzpu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprzpu)(recoveredValue2);
   }
}
