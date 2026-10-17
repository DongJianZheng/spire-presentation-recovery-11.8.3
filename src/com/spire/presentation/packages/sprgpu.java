package com.spire.presentation.packages;

import java.util.Iterator;

public class sprgpu extends sprvzs {
   private sprvrx<sprvqu> spr_u201C_;
   private spriru spr_u2018_;
   public static final spriru spr_u2020_ = spriru.spr_u2026_;
   private static final sprusca spr_u2026_;
   private sprots spr_u203C_;
   private String spr_u201D_;
   private sprdtu spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2018_ != spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ax:persistence", sprxju.spr_u250F__u2578_/* $VF was: spr┏╸ */(this.spr_u2018_));
      }

      if (this.spr_u201D_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("r:id", this.spr_u201D_);
      }

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201C_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprvqu)a.next()).spr_u25A9__u2556_/* $VF was: spr▩╖ */("ax", sprnmga, "ocxPr");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public spriru spr_u2102__u254B_/* $VF was: sprℂ╋ */() {
      return this.spr_u2018_;
   }

   public sprots spr_u25A8__u254B_/* $VF was: spr▨╋ */() {
      return this.spr_u203C_;
   }

   public sprgpu() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public void spr_u222D__u2578_/* $VF was: spr∭╸ */(spriru spriru) {
      this.spr_u2018_ = spriru;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u203C_ = new sprbtu(this);
      this.spr_u2031_ = new sprnru(this);
   }

   public sprvqu[] spr_u2506__u2555_/* $VF was: spr┆╕ */() {
      sprvrx sprvrx = this.spr_u201C_;
      sprvqu[] asprvqu = new sprvqu[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprvqu[])sprvrx.toArray(asprvqu);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "ocxPr";
      astring[1] = "ax:persistence";
      astring[2] = "r:id";
      spr_u2026_ = new sprusca(astring);
   }

   public sprdtu spr_u2593__u254B_/* $VF was: spr▓╋ */() {
      return this.spr_u2031_;
   }

   public sprgpu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u2158__u2555_/* $VF was: spr⅘╕ */(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2018_ = spr_u2020_;
      this.spr_u201C_ = new sprvrx<>();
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
                     sprvqu sprvqu = new sprvqu(sprlnga);
                     this.spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprvqu);
                     break;
                  default:
                     i = 1;
               }
            }
         }
      }
   }

   public String spr_u2510__u2555_/* $VF was: spr┐╕ */() {
      return this.spr_u201D_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block5: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2026_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u2018_ = sprxju.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 2: {
                           this.spr_u201D_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static void spr_u2516__u2578_(com.spire.presentation.packages.sprgpu arg0, com.spire.presentation.packages.sprvqu arg1) {
      arg0.spr_uFE3C__u2578_((com.spire.presentation.packages.sprvqu)(arg1));
      return;
   }

   private void spr_uFE3C__u2578_(com.spire.presentation.packages.sprvqu arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u201C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg0));
      return;
   }

   public static com.spire.presentation.packages.sprvqu spr_u244A__u2578_(com.spire.presentation.packages.sprgpu arg0) {
      com.spire.presentation.packages.sprvqu recoveredValue0 = arg0.spr_u2505__u2555_();
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprvqu spr_u2505__u2555_() {
      com.spire.presentation.packages.sprvqu recoveredValue1 = new com.spire.presentation.packages.sprvqu();
      com.spire.presentation.packages.sprvqu recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue3 = this.spr_u201C_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue2));
      return (com.spire.presentation.packages.sprvqu)(recoveredValue2);
   }
}
