package com.spire.presentation.packages;

public class sprexv extends sprvzs {
   private String spr_u2020_;
   private static final sprusca spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public sprexv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("wR", this.spr_u2020_);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("hR", this.spr_u201D_);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("stAng", this.spr_u203C_);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("swAng", this.spr_u2031_);
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public String spr_u2515__u257D_/* $VF was: spr┕╽ */() {
      return this.spr_u201D_;
   }

   public void spr_u2525__u257E_/* $VF was: spr┥╾ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u2542__u257D_/* $VF was: spr╂╽ */(String s) {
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

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public void spr_u2592__u257D_/* $VF was: spr▒╽ */(String s) {
      this.spr_u201D_ = s;
   }

   public sprexv() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public String spr_u2122__u257E_/* $VF was: spr™╾ */() {
      return this.spr_u2031_;
   }

   public String spr_u2328__u257D_/* $VF was: spr⌨╽ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "wR";
      astring[1] = "hR";
      astring[2] = "stAng";
      astring[3] = "swAng";
      spr_u2026_ = new sprusca(astring);
   }

   public void spr_u2509__u257E_/* $VF was: spr┉╾ */(String s) {
      this.spr_u2020_ = s;
   }

   public String spr_u3181__u257D_/* $VF was: sprㆁ╽ */() {
      return this.spr_u203C_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block7: while (true) {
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
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 1: {
                           this.spr_u201D_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 2: {
                           this.spr_u203C_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 3: {
                           this.spr_u2031_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                   }
                   break;
               }
           }
       }
}
