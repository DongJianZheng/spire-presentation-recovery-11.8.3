package com.spire.presentation.packages;

public class sprawt extends sprvzs {
   private long spr_u201C_;
   private sprtqs spr_u2018_;
   private String spr_u2020_;
   private static final sprusca spr_u2026_;
   private sprnyt spr_u203C_;
   public static final long spr_u201D_ = 4294967295L;
   private sprgvs spr_u2031_;

   public sprgvs spr_u2157__u2556_/* $VF was: spr⅗╖ */() {
      return this.spr_u2031_;
   }

   public sprawt(sprlnga sprlnga) {
      super(sprlnga);
   }

   public void spr_u2158__u2555_/* $VF was: spr⅘╕ */(String s) {
      this.spr_u2020_ = s;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u201C_, 10) != spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(4294967295L, 10)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", spruwga.spr_u2023__u06E9__uFEFF__u2014_/* $VF was: spr‣۩﻿— */(this.spr_u201C_));
      }

      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("r:id", this.spr_u2020_);
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "extLst");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprncu spr_u2538__u2556_/* $VF was: spr┸╖ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201C_ = 4294967295L;
   }

   public long spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u201C_;
   }

   public void spr_u2554__u2551_/* $VF was: spr╔║ */(long i) {
      this.spr_u201C_ = i;
   }

   public sprawt() {
   }

   public String spr_u2510__u2555_/* $VF was: spr┐╕ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "extLst";
      astring[1] = "id";
      astring[2] = "r:id";
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label50:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label50;
               }

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u203C_ = new sprnyt(sprlnga);
                     j = i;
                     break;
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprtqs spr_u2508__u2556_/* $VF was: spr┈╖ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprtqt(this);
      this.spr_u2031_ = new sprnqt(this);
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
                           this.spr_u201C_ = spresca.spr_u250C__u2158_((Object)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()), (int)11);
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 2: {
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }

   public static com.spire.presentation.packages.sprncu spr_u25A9__u2551_(com.spire.presentation.packages.sprawt arg0) {
      com.spire.presentation.packages.sprncu recoveredValue0 = arg0.spr_u2155__u2557_();
      return recoveredValue0;
   }

   public static void spr_u00A9__u2551_(com.spire.presentation.packages.sprawt arg0, com.spire.presentation.packages.sprncu arg1) {
      arg0.spr_u252D__u2556_((com.spire.presentation.packages.sprncu)(arg1));
      return;
   }

   private void spr_u252D__u2556_(com.spire.presentation.packages.sprncu arg0) {
      com.spire.presentation.packages.sprnyt recoveredValue0 = (com.spire.presentation.packages.sprnyt)(arg0);
      this.spr_u203C_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.sprncu spr_u2155__u2557_() {
      com.spire.presentation.packages.sprnyt recoveredValue0 = ((com.spire.presentation.packages.sprawt)(this)).spr_u203C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprpsd.spr_u2156__u201C_((java.lang.String)(("}6^!\u00127\\=\u0012dW F\u0014A,\fxW4W5W6FxQ9\\xP=\u00129V<W<\u001c"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprnyt recoveredValue6 = new com.spire.presentation.packages.sprnyt();
      ((com.spire.presentation.packages.sprawt)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprnyt recoveredValue7 = ((com.spire.presentation.packages.sprawt)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprncu)(recoveredValue7);
   }
}
