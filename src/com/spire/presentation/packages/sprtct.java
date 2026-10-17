package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtct extends sprvzs {
   private static final sprusca spr_u2026_;
   private sprfet spr_u203C_;
   private sprbit spr_u201D_;
   private sprvrx<sprxet> spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "tmpl";
      spr_u2026_ = new sprusca(astring);
   }

   public sprtct(sprlnga sprlnga) {
      super(sprlnga);
   }

   public sprbit spr_u250D__u2554_/* $VF was: spr┍╔ */() {
      return this.spr_u201D_;
   }

   public sprxet[] spr_u233B__u2555_/* $VF was: spr⌻╕ */() {
      sprvrx sprvrx = this.spr_u2031_;
      sprxet[] asprxet = new sprxet[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprxet[])sprvrx.toArray(asprxet);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprxet)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tmpl");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprubt(this);
      this.spr_u201D_ = new sprfgt(this);
   }

   public sprtct() {
   }

   public sprfet spr_u233B__u2554_/* $VF was: spr⌻╔ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2031_ = new sprvrx<>();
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
               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprxet sprxet = null;

                     sprtct sprtct;
                     label39: {
                        try {
                           sprxet = new sprxet(sprlnga);
                        } catch (Exception exception) {
                           sprtct = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprtct = this;
                     }

                     sprtct.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprxet);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2013__u2554_(com.spire.presentation.packages.sprtct arg0, com.spire.presentation.packages.sprxet arg1) {
      arg0.spr_u2327__u2555_((com.spire.presentation.packages.sprxet)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprxet spr_u2154__u2555_(com.spire.presentation.packages.sprtct arg0) {
      com.spire.presentation.packages.sprxet recoveredValue0 = arg0.spr_u21C7__u2554_();
      return recoveredValue0;
   }

   private void spr_u2327__u2555_(com.spire.presentation.packages.sprxet arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private com.spire.presentation.packages.sprxet spr_u21C7__u2554_() {
      com.spire.presentation.packages.sprxet recoveredValue1 = new com.spire.presentation.packages.sprxet();
      com.spire.presentation.packages.sprxet recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprxet)(recoveredValue2);
   }
}
