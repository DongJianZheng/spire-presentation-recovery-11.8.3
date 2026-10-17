package com.spire.presentation.packages;

import java.util.Iterator;

public class sprnev extends sprvzs {
   private sprypt spr_u00B6_;
   private sprruu spr_u201C_;
   private sprkwu spr_u2018_;
   private sprwwu spr_u2020_;
   private sprvrx<sprtuu> spr_u2026_;
   private sprdbv spr_u203C_;
   private sprast spr_u201D_;
   private static final sprusca spr_u2031_;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         boolean b0 = false;
         boolean j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
         boolean a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
         boolean k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
         boolean l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
         

         while (b0 && j || a) {
            if (k && l) {
               break;
            }

            label87: {
               b0 = false;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
                  switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     case 0:
                        try {
                        } catch (Exception exception2) {
                           sprlnga = sprlnga;
                           exception2.printStackTrace();
                           break label87;
                        }

                        while (true) {
                           try {
                              if (true) {
                                 this.spr_u2018_ = new sprkwu(sprlnga);
                                 break;
                              }
                           } catch (Exception exception3) {
                              sprlnga = sprlnga;
                              exception3.printStackTrace();
                              break label87;
                           }
                        }

                        sprlnga = sprlnga;
                        break label87;
                     case 1:
                        try {
                           this.spr_u201C_ = new sprruu(sprlnga);
                        } catch (Exception exception1) {
                           sprlnga = sprlnga;
                           exception1.printStackTrace();
                           break label87;
                        }

                        sprlnga = sprlnga;
                        break label87;
                     case 2:
                        sprtuu sprtuu = null;

                        label67: {
                           try {
                              sprtuu = new sprtuu(sprlnga);
                           } catch (Exception exception) {
                              exception.printStackTrace();
                              break label67;
                           }

                        }

                        this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprtuu);
                        sprlnga = sprlnga;
                        break label87;
                     default:
                        b0 = true;
                  }
               }

               sprlnga = sprlnga;
            }

            j = !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */();
            a = sprlnga.spr_u00A7_/* $VF was: spr§ */();
            k = sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15;
            l = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s);
            
         }
      }
   }

   public sprkwu spr_u2589__u257A_/* $VF was: spr▉╺ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      this.spr_u2018_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "bodyPr");
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "lstStyle");
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprtuu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "p");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = new sprvrx<>();
   }

   public sprnev(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprruu spr_u2589__u257B_/* $VF was: spr▉╻ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprkzu(this);
      this.spr_u00B6_ = new sprtdv(this);
      this.spr_u203C_ = new spraxu(this);
      this.spr_u2020_ = new spruxu(this);
   }

   public sprnev() {
   }

   public sprast spr_u258E__u257A_/* $VF was: spr▎╺ */() {
      return this.spr_u201D_;
   }

   public sprtuu[] spr_u2556__u257A_/* $VF was: spr╖╺ */() {
      sprvrx sprvrx = this.spr_u2026_;
      sprtuu[] asprtuu = new sprtuu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprtuu[])sprvrx.toArray(asprtuu);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2018_ = new sprkwu();
   }

   public sprypt spr_u2503__u257B_/* $VF was: spr┃╻ */() {
      return this.spr_u00B6_;
   }

   public sprwwu spr_u2042__u257B_/* $VF was: spr⁂╻ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "bodyPr";
      astring[1] = "lstStyle";
      astring[2] = "p";
      spr_u2031_ = new sprusca(astring);
   }

   public sprdbv spr_u203B__u257B_/* $VF was: spr※╻ */() {
      return this.spr_u203C_;
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   public static void spr_u2512__u257B_(com.spire.presentation.packages.sprnev arg0, com.spire.presentation.packages.sprtuu arg1) {
      arg0.spr_u252E__u257A_((com.spire.presentation.packages.sprtuu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprruu spr_u2539__u257A_(com.spire.presentation.packages.sprnev arg0) {
      com.spire.presentation.packages.sprruu recoveredValue0 = arg0.spr_u222D__u257B_();
      return recoveredValue0;
   }

   private void spr_u3027__u257A_(com.spire.presentation.packages.sprruu arg0) {
      this.spr_u201C_ = arg0;
      return;
   }

   private void spr_u252E__u257A_(com.spire.presentation.packages.sprtuu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u250A__u257B_(com.spire.presentation.packages.sprnev arg0, com.spire.presentation.packages.sprruu arg1) {
      arg0.spr_u3027__u257A_((com.spire.presentation.packages.sprruu)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprtuu spr_u2583__u257B_(com.spire.presentation.packages.sprnev arg0) {
      com.spire.presentation.packages.sprtuu recoveredValue0 = arg0.spr_u257A__u257B_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprtuu spr_u257A__u257B_() {
      com.spire.presentation.packages.sprtuu recoveredValue1 = new com.spire.presentation.packages.sprtuu();
      com.spire.presentation.packages.sprtuu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprtuu)(recoveredValue2);
   }

   private com.spire.presentation.packages.sprruu spr_u222D__u257B_() {
      com.spire.presentation.packages.sprruu recoveredValue0 = ((com.spire.presentation.packages.sprnev)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprmsba.spr_u2156__u201C_((java.lang.String)(("a\u0007B\u0010\u000e\u0006@\f\u000eUB\u001aZ:Z\u0010B\f\u0010IK\u0005K\u0004K\u0007ZIM\b@IL\f\u000e\bJ\rK\r\u0000"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprruu recoveredValue6 = new com.spire.presentation.packages.sprruu();
      ((com.spire.presentation.packages.sprnev)(this)).spr_u201C_ = recoveredValue6;
      com.spire.presentation.packages.sprruu recoveredValue7 = ((com.spire.presentation.packages.sprnev)(this)).spr_u201C_;
      return (com.spire.presentation.packages.sprruu)(recoveredValue7);
   }
}
