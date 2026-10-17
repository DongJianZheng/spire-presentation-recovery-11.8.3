package com.spire.presentation.packages;

import java.util.Iterator;

public class sprhhx extends sprvzs {
   private sprpkx spr_u00B6_;
   private sprahx spr_u201C_;
   private static final sprusca spr_u2018_;
   private sprohx spr_u2020_;
   private sprtkv spr_u2026_;
   private sprwvn spr_u203C_;
   private sprimv spr_u201D_;
   private sprbhx spr_u2031_;

   public sprimv spr_u257D__u2582_/* $VF was: spr╽▂ */() {
      return this.spr_u201D_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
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
               sprhhx sprhhx;
               switch (spr_u2018_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        sprhhx = this;
                        break;
                     } catch (Exception exception1) {
                        exception1.printStackTrace();
                        continue;
                     }
                  case 1:
                     try {
                        this.spr_u2026_ = new sprtkv(sprlnga);
                     } catch (Exception exception) {
                        exception.printStackTrace();
                     }
                     continue;
                  case 2:
                     sprahv sprahv = null;

                     label47: {
                        try {
                           sprahv = new sprahv(sprlnga);
                        } catch (Exception exception2) {
                           sprhhx = this;
                           exception2.printStackTrace();
                           break label47;
                        }

                        sprhhx = this;
                     }

                     sprhhx.spr_u203C_.add(sprahv);
                     continue;
                  default:
                     sprlnga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
                     i = 1;
                     continue;
               }

               while (true) {
                  try {
                     if (true) {
                        sprhhx.spr_u201D_ = new sprimv(sprlnga);
                        break;
                     }
                  } catch (Exception exception3) {
                     exception3.printStackTrace();
                     break;
                  }
               }
            }
         }
      }
   }

   public sprohx spr_u254B__u2581_/* $VF was: spr╋▁ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "tblPr";
      astring[1] = "tblGrid";
      astring[2] = "tr";
      spr_u2018_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */("a", s1, "http://schemas.openxmlformats.org/drawingml/2006/main");
      if (sprnmga.spr_u3027__u2018_/* $VF was: spr〧‘ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships") == null) {
         sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "r", null, "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tblPr");
      }

      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tblGrid");

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprahv)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tr");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2026_ = new sprtkv();
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00B6_ = new spryix(this);
      this.spr_u201C_ = new spridx(this);
      this.spr_u2020_ = new spredx(this);
      this.spr_u2031_ = new sprddx(this);
   }

   public sprpkx spr_u222D__u2582_/* $VF was: spr∭▂ */() {
      return this.spr_u00B6_;
   }

   public sprahx spr_u2520__u2582_/* $VF was: spr┠▂ */() {
      return this.spr_u201C_;
   }

   public sprhhx(sprlnga sprlnga) {
      super(sprlnga);
   }

   public sprtkv spr_u2536__u2581_/* $VF was: spr┶▁ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = new sprwvn();
   }

   public sprhhx() {
   }

   public sprbhx spr_u251F__u2581_/* $VF was: spr┟▁ */() {
      return this.spr_u2031_;
   }

   public sprahv[] spr_u2511__u2582_/* $VF was: spr┑▂ */() {
      return (sprahv[])this.spr_u203C_.toArray();
   }

   private void spr_u322E__u20DE__u2556_(sprlnga arg) {
   }

   private void spr_u2551__u2582_(com.spire.presentation.packages.sprimv arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprimv spr_u2555__u2581_(com.spire.presentation.packages.sprhhx arg0) {
      com.spire.presentation.packages.sprimv recoveredValue0 = arg0.spr_u252D__u2582_();
      return recoveredValue0;
   }

   private void spr_u257B__u2581_(com.spire.presentation.packages.sprahv arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u203C_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).add((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u252F__u2582_(com.spire.presentation.packages.sprhhx arg0, com.spire.presentation.packages.sprimv arg1) {
      arg0.spr_u2551__u2582_((com.spire.presentation.packages.sprimv)(arg1));
      return;
   }

   public static void spr_u25A8__u2581_(com.spire.presentation.packages.sprhhx arg0, com.spire.presentation.packages.sprahv arg1) {
      arg0.spr_u257B__u2581_((com.spire.presentation.packages.sprahv)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprahv spr_u2594__u2581_(com.spire.presentation.packages.sprhhx arg0) {
      com.spire.presentation.packages.sprahv recoveredValue0 = arg0.spr_u2591__u2582_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprahv spr_u2591__u2582_() {
      com.spire.presentation.packages.sprahv recoveredValue1 = new com.spire.presentation.packages.sprahv();
      com.spire.presentation.packages.sprahv recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = this.spr_u203C_;
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprahv)(recoveredValue2);
   }

   private com.spire.presentation.packages.sprimv spr_u252D__u2582_() {
      com.spire.presentation.packages.sprimv recoveredValue0 = ((com.spire.presentation.packages.sprhhx)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         try {
            java.lang.Exception recoveredValue4 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprzuo.spr_u2156__u201C_((java.lang.String)(("\u0014\u001b \u00029\r1\u001a5\npR$\f<>\"Pp\u000b<\u000b=\u000b>\u001ap\r1\u0000p\f5N1\n4\u000b4@"))))));
            throw recoveredValue4;
         } catch (java.lang.Exception recoveredValue5) {
            ((java.lang.Exception)(recoveredValue5)).printStackTrace();
            com.spire.presentation.packages.sprimv recoveredValue7 = new com.spire.presentation.packages.sprimv();
            ((com.spire.presentation.packages.sprhhx)(this)).spr_u201D_ = recoveredValue7;
            com.spire.presentation.packages.sprimv recoveredValue8 = ((com.spire.presentation.packages.sprhhx)(this)).spr_u201D_;
            return (com.spire.presentation.packages.sprimv)(recoveredValue8);
         }
      }
      com.spire.presentation.packages.sprimv recoveredValue10 = new com.spire.presentation.packages.sprimv();
      ((com.spire.presentation.packages.sprhhx)(this)).spr_u201D_ = recoveredValue10;
      com.spire.presentation.packages.sprimv recoveredValue11 = ((com.spire.presentation.packages.sprhhx)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprimv)(recoveredValue11);
   }
}
