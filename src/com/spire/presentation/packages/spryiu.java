package com.spire.presentation.packages;

import java.util.Iterator;

public class spryiu extends sprvzs {
   private sprzfu spr_u201C_;
   private sprigu spr_u2018_;
   private static final sprusca spr_u2020_;
   private sprvrx<sprrcu> spr_u2026_;
   private sprmeu spr_u203C_;
   private sprlzt spr_u201D_;
   private sprhkt spr_u2031_;

   public sprzfu spr_u2339__u254B_/* $VF was: spr⌹╋ */() {
      return this.spr_u201C_;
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
               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     sprrcu sprrcu = null;

                     spryiu spryiu;
                     label45: {
                        try {
                           sprrcu = new sprrcu(sprlnga);
                        } catch (Exception exception1) {
                           spryiu = this;
                           exception1.printStackTrace();
                           break label45;
                        }

                        spryiu = this;
                     }

                     spryiu.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprrcu);
                     break;
                  case 1:
                     try {
                        this.spr_u2031_ = new sprhkt(sprlnga);
                     } catch (Exception exception) {
                        exception.printStackTrace();
                     }
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public sprhkt spr_u2515__u2550_/* $VF was: spr┕═ */() {
      return this.spr_u2031_;
   }

   public sprmeu spr_u250D__u254B_/* $VF was: spr┍╋ */() {
      return this.spr_u203C_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "custData";
      astring[1] = "tags";
      spr_u2020_ = new sprusca(astring);
   }

   public spryiu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   public sprigu spr_u215F__u2550_/* $VF was: spr⅟═ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201C_ = new sprezt(this);
      this.spr_u2018_ = new sprceu(this);
      this.spr_u203C_ = new spriyt(this);
      this.spr_u201D_ = new sprdau(this);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprrcu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "custData");
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "tags");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public sprlzt spr_u254B__u2550_/* $VF was: spr╋═ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprrcu[] spr_u250D__u2550_/* $VF was: spr┍═ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprrcu[] asprrcu = new sprrcu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprrcu[])sprvrx.toArray(asprrcu);
   }

   public spryiu() {
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u233B__u2550_(com.spire.presentation.packages.spryiu arg0, com.spire.presentation.packages.sprhkt arg1) {
      arg0.spr_u21AE__u254B_((com.spire.presentation.packages.sprhkt)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprhkt spr_u2153__u2550_(com.spire.presentation.packages.spryiu arg0) {
      com.spire.presentation.packages.sprhkt recoveredValue0 = arg0.spr_u25A4__u2550_();
      return recoveredValue0;
   }

   private void spr_u21AE__u254B_(com.spire.presentation.packages.sprhkt arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   private void spr_u2556__u2550_(com.spire.presentation.packages.sprrcu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprrcu spr_u2526__u2550_(com.spire.presentation.packages.spryiu arg0) {
      com.spire.presentation.packages.sprrcu recoveredValue0 = arg0.spr_u2502__u254B_();
      return recoveredValue0;
   }

   public static void spr_u252B__u2550_(com.spire.presentation.packages.spryiu arg0, com.spire.presentation.packages.sprrcu arg1) {
      arg0.spr_u2556__u2550_((com.spire.presentation.packages.sprrcu)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprhkt spr_u25A4__u2550_() {
      com.spire.presentation.packages.sprhkt recoveredValue0 = ((com.spire.presentation.packages.spryiu)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprcjaa.spr_u2156__u201C_((java.lang.String)(("l\fO\u001b\u0003\rM\u0007\u0003^W\u0003D\u0011\u001dBF\u000eF\u000fF\fWB@\u0003MBA\u0007\u0003\u0003G\u0006F\u0006\r"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprhkt recoveredValue6 = new com.spire.presentation.packages.sprhkt();
      ((com.spire.presentation.packages.spryiu)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprhkt recoveredValue7 = ((com.spire.presentation.packages.spryiu)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprhkt)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprrcu spr_u2502__u254B_() {
      com.spire.presentation.packages.sprrcu recoveredValue1 = new com.spire.presentation.packages.sprrcu();
      com.spire.presentation.packages.sprrcu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprrcu)(recoveredValue2);
   }
}
