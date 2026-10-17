package com.spire.presentation.packages;

import java.util.Iterator;

public class sprahv extends sprvzs {
   private sprgvs spr_u00B6_;
   private sprylv spr_u201C_;
   private sprslv spr_u2018_;
   private double spr_u2020_;
   private sprzzv spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprvrx<sprlqv> spr_u201D_;
   private sprtqs spr_u2031_;

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u00B6_;
   }

   public sprslv spr_u2018__u257B_/* $VF was: spr‘╻ */() {
      return this.spr_u2018_;
   }

   public sprahv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprahv() {
   }

   public sprlqv[] spr_u257E__u257B_/* $VF was: spr╾╻ */() {
      sprvrx sprvrx = this.spr_u201D_;
      sprlqv[] asprlqv = new sprlqv[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprlqv[])sprvrx.toArray(asprlqv);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprhkv(this);
      this.spr_u201C_ = new sprjpv(this);
      this.spr_u2031_ = new sprhov(this);
      this.spr_u00B6_ = new spriov(this);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "tc";
      astring[1] = "extLst";
      astring[2] = "h";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2020_ = Double.NaN;
      this.spr_u201D_ = new sprvrx<>();
   }

   public sprylv spr_u254B__u257B_/* $VF was: spr╋╻ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "h", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2020_ * 12700.0), 14))
      );

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprlqv)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "tc");
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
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
               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     sprlqv sprlqv = new sprlqv(sprlnga);
                     this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprlqv);
                     break;
                  case 1:

                     this.spr_u2026_ = new sprzzv(sprlnga);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public void spr_u2578__u257A_/* $VF was: spr╸╺ */(double d0) {
      this.spr_u2020_ = d0;
   }

   public double spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2020_;
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u2026_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block4: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 2: {
                           this.spr_u2020_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u250C__u257B_(com.spire.presentation.packages.sprahv arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u253B__u257B_(com.spire.presentation.packages.sprlqv arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static void spr_u2446__u257B_(com.spire.presentation.packages.sprahv arg0, com.spire.presentation.packages.sprlqv arg1) {
      arg0.spr_u253B__u257B_((com.spire.presentation.packages.sprlqv)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprncu spr_u2585__u257A_(com.spire.presentation.packages.sprahv arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprlqv spr_u2440__u257B_(com.spire.presentation.packages.sprahv arg0) {
      com.spire.presentation.packages.sprlqv recoveredValue0 = arg0.spr_u322B__u20E1__u257A_();
      return recoveredValue0;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprzzv recoveredValue0 = (com.spire.presentation.packages.sprzzv)(arg0);
      this.spr_u2026_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprzzv recoveredValue0 = ((com.spire.presentation.packages.sprahv)(this)).spr_u2026_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprnvz.spr_u2156__u201C_((java.lang.String)(("\u0001/\"8n. $n}+9:\r=5pa+-+,+/:a-  a,$n *%+%`"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprzzv recoveredValue6 = new com.spire.presentation.packages.sprzzv();
      ((com.spire.presentation.packages.sprahv)(this)).spr_u2026_ = recoveredValue6;
      com.spire.presentation.packages.sprzzv recoveredValue7 = ((com.spire.presentation.packages.sprahv)(this)).spr_u2026_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprlqv spr_u322B__u20E1__u257A_() {
      com.spire.presentation.packages.sprlqv recoveredValue1 = new com.spire.presentation.packages.sprlqv();
      com.spire.presentation.packages.sprlqv recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u201D_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprlqv)(recoveredValue2);
   }
}
