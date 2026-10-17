package com.spire.presentation.packages;

public class sprulu extends sprvzs {
   public static final boolean spr_u2018_ = false;
   private static final sprusca spr_u2020_;
   private boolean spr_u2026_;
   private String spr_u203C_;
   public static final boolean spr_u201D_ = false;
   private boolean spr_u2031_;

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public boolean spr_u2018__u2578_/* $VF was: spr‘╸ */() {
      return this.spr_u2026_;
   }

   public String spr_u06E9__u2578_/* $VF was: spr۩╸ */() {
      return this.spr_u203C_;
   }

   public sprulu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "prst";
      astring[1] = "invX";
      astring[2] = "invY";
      spr_u2020_ = new sprusca(astring);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u203C_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("prst", this.spr_u203C_);
      }

      if (this.spr_u2026_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("invX", this.spr_u2026_ ? "1" : "0");
      }

      if (this.spr_u2031_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("invY", this.spr_u2031_ ? "1" : "0");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u21C6__u2578_/* $VF was: spr⇆╸ */(String s) {
      this.spr_u203C_ = s;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label36:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label36;
               }

               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public sprulu() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = false;
      this.spr_u2031_ = false;
   }

   public boolean spr_u3027__u254B_/* $VF was: spr〧╋ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public void spr_u25A4__u2578_/* $VF was: spr▤╸ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2592__u2578_/* $VF was: spr▒╸ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block6: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u2020_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u203C_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 1: {
                           this.spr_u2026_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                       case 2: {
                           this.spr_u2031_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block6;
                       }
                   }
                   break;
               }
           }
       }
}
