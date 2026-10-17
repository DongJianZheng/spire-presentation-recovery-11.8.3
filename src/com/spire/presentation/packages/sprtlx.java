package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtlx extends sprvzs {
   private static final sprusca spr_u2026_;
   private sprvrx<sprgys> spr_u203C_;
   private sprbvx spr_u201D_;
   private sprnux spr_u2031_;

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "property";
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2031_ = new sprlux(this);
      this.spr_u201D_ = new spropx(this);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = new sprvrx<>();
   }

   public sprnux spr_u2593__u2583_/* $VF was: spr▓▃ */() {
      return this.spr_u2031_;
   }

   public sprbvx spr_u2155__u2583_/* $VF was: spr⅕▃ */() {
      return this.spr_u201D_;
   }

   public sprgys[] spr_u246B__u2583_/* $VF was: spr⑫▃ */() {
      sprvrx sprvrx = this.spr_u203C_;
      sprgys[] asprgys = new sprgys[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprgys[])sprvrx.toArray(asprgys);
   }

   public sprtlx() {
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

                     sprgys sprgys = null;

                     sprtlx sprtlx;
                     label39: {
                        try {
                           sprgys = new sprgys(sprlnga);
                        } catch (Exception exception) {
                           sprtlx = this;
                           exception.printStackTrace();
                           break label39;
                        }

                        sprtlx = this;
                     }

                     sprtlx.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgys);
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
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("", s1, "http://schemas.openxmlformats.org/officeDocument/2006/custom-properties");
      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */(
            "xmlns", sprnac.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0005"), null, "http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes"
         );
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprgys)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("", sprnmga, "property");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprtlx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2535__u2583_(com.spire.presentation.packages.sprtlx arg0, com.spire.presentation.packages.sprgys arg1) {
      arg0.spr_u2326__u2583_((com.spire.presentation.packages.sprgys)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprgys spr_u322F__u20E0__u2583_(com.spire.presentation.packages.sprtlx arg0) {
      com.spire.presentation.packages.sprgys recoveredValue0 = arg0.spr_u2510__u2583_();
      return recoveredValue0;
   }

   private void spr_u2326__u2583_(com.spire.presentation.packages.sprgys arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private com.spire.presentation.packages.sprgys spr_u2510__u2583_() {
      com.spire.presentation.packages.sprgys recoveredValue1 = new com.spire.presentation.packages.sprgys();
      com.spire.presentation.packages.sprgys recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprgys)(recoveredValue2);
   }
}
