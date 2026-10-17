package com.spire.presentation.packages;

public class sprudx extends sprvzs {
   private boolean spr_u2020_;
   private static final sprusca spr_u2026_;
   public static final boolean spr_u203C_ = true;
   private String spr_u201D_;
   public static final String spr_u2031_ = "allAtOnce";

   public String spr_u2533__u2555_/* $VF was: spr┳╕ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u201D_ = "allAtOnce";
      this.spr_u2020_ = true;
   }

   public void spr_u252E__u2581_/* $VF was: spr┮▁ */(String s) {
      this.spr_u201D_ = s;
   }

   public void spr_u25A5__u2554_/* $VF was: spr▥╔ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public sprudx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "bld";
      astring[1] = "animBg";
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public sprudx() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!"allAtOnce".equals(this.spr_u201D_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("bld", this.spr_u201D_);
      }

      if (!this.spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("animBg", this.spr_u2020_ ? "1" : "0");
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public boolean spr_u2159__u2554_/* $VF was: spr⅙╔ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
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

               switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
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
                       case 0: {
                           this.spr_u201D_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 1: {
                           this.spr_u2020_ = spruwga.spr_u250E__u3020_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }
}
