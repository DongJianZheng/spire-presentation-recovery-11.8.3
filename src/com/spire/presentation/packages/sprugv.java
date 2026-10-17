package com.spire.presentation.packages;

public class sprugv extends sprvzs {
   private spregw spr_u201C_;
   private String spr_u2018_;
   private sprtkx spr_u2020_;
   private sprxtw spr_u2026_;
   private static final sprusca spr_u203C_;
   private sprknw spr_u201D_;
   public static final String spr_u2031_ = "";

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u201D_ = new sprknw();
      this.spr_u201C_ = new spregw();
      this.spr_u2026_ = new sprxtw();
      this.spr_u2020_ = new sprtkx();
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "fillStyleLst";
      astring[1] = "lnStyleLst";
      astring[2] = "effectStyleLst";
      astring[3] = "bgFillStyleLst";
      astring[4] = "name";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!"".equals(this.spr_u2018_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("name", this.spr_u2018_);
      }

      this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "fillStyleLst");
      this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "lnStyleLst");
      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "effectStyleLst");
      this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "bgFillStyleLst");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2018_ = "";
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label54:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label54;
               }

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u201D_ = new sprknw(sprlnga);
                     j = i;
                     break;
                  case 1:
                     this.spr_u201C_ = new spregw(sprlnga);
                     j = i;
                     break;
                  case 2:
                     this.spr_u2026_ = new sprxtw(sprlnga);
                     j = i;
                     break;
                  case 3:
                     this.spr_u2020_ = new sprtkx(sprlnga);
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

   public sprugv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u2018_ = s;
   }

   public spregw spr_u2543__u257C_/* $VF was: spr╃╼ */() {
      return this.spr_u201C_;
   }

   public sprtkx spr_u251D__u257C_/* $VF was: spr┝╼ */() {
      return this.spr_u2020_;
   }

   public sprknw spr_u2155__u257B_/* $VF was: spr⅕╻ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public sprugv() {
   }

   public sprxtw spr_u25D0__u257C_/* $VF was: spr◐╼ */() {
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
                       case 4: {
                           this.spr_u2018_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block4;
                       }
                   }
                   break;
               }
           }
       }
}
