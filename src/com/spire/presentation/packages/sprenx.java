package com.spire.presentation.packages;

import java.util.Iterator;

public class sprenx extends sprvzs {
   private sprewx spr_u2026_;
   private sprrwx spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprvrx<sprjuu> spr_u2031_;

   public sprenx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprenx() {
   }

   public sprrwx spr_u215F__u2582_/* $VF was: spr⅟▂ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("p", s1, "http://schemas.openxmlformats.org/presentationml/2006/main");

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprjuu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "cmAuthor");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "cmAuthor";
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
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

                     sprjuu sprjuu = null;

                     sprenx sprenx;
                     label39: {
                        try {
                           sprjuu = new sprjuu(sprlnga);
                        } catch (Exception exception) {
                           sprenx = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprenx = this;
                     }

                     sprenx.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprjuu);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprjuu[] spr_u2530__u2583_/* $VF was: spr┰▃ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprjuu[] asprjuu = new sprjuu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprjuu[])sprvrx.toArray(asprjuu);
   }

   public sprewx spr_u3020__u2583_/* $VF was: spr〠▃ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2026_ = new sprbwx(this);
      this.spr_u203C_ = new sprmtx(this);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2546__u2583_(com.spire.presentation.packages.sprjuu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u25A6__u2582_(com.spire.presentation.packages.sprenx arg0, com.spire.presentation.packages.sprjuu arg1) {
      arg0.spr_u2546__u2583_((com.spire.presentation.packages.sprjuu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprjuu spr_u222D__u2584_(com.spire.presentation.packages.sprenx arg0) {
      com.spire.presentation.packages.sprjuu recoveredValue0 = arg0.spr_u3181__u2582_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprjuu spr_u3181__u2582_() {
      com.spire.presentation.packages.sprjuu recoveredValue1 = new com.spire.presentation.packages.sprjuu();
      com.spire.presentation.packages.sprjuu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprjuu)(recoveredValue2);
   }
}
