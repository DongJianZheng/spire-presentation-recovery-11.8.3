package com.spire.presentation.packages;

import java.util.Iterator;

public class sprpeu extends sprvzs {
   private sprzxt spr_u2026_;
   private sprvxt spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprvrx<sprahu> spr_u2031_;

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new sprbgu(this);
      this.spr_u203C_ = new sprcfu(this);
   }

   public sprpeu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprpeu() {
   }

   public sprvxt spr_u2533__u254B_/* $VF was: spr┳╋ */() {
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
               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprahu sprahu = null;

                     sprpeu sprpeu;
                     label39: {
                        try {
                           sprahu = new sprahu(sprlnga);
                        } catch (Exception exception) {
                           sprpeu = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprpeu = this;
                     }

                     sprpeu.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprahu);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprahu[] spr_u2542__u2550_/* $VF was: spr╂═ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprahu[] asprahu = new sprahu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprahu[])sprvrx.toArray(asprahu);
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "embeddedFont";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprahu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "embeddedFont");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   public sprzxt spr_u258E__u2550_/* $VF was: spr▎═ */() {
      return this.spr_u2026_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static com.spire.presentation.packages.sprahu spr_u2551__u2550_(com.spire.presentation.packages.sprpeu arg0) {
      com.spire.presentation.packages.sprahu recoveredValue0 = arg0.spr_u2595__u2550_();
      return recoveredValue0;
   }

   public static void spr_u2535__u2550_(com.spire.presentation.packages.sprpeu arg0, com.spire.presentation.packages.sprahu arg1) {
      arg0.spr_u203C__u254B_((com.spire.presentation.packages.sprahu)(arg1));
      return;
   }

   private void spr_u203C__u254B_(com.spire.presentation.packages.sprahu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private com.spire.presentation.packages.sprahu spr_u2595__u2550_() {
      com.spire.presentation.packages.sprahu recoveredValue1 = new com.spire.presentation.packages.sprahu();
      com.spire.presentation.packages.sprahu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprahu)(recoveredValue2);
   }
}
