package com.spire.presentation.packages;

public class sprqwv extends sprvzs {
   private String spr_u00B6_;
   private String spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private sprgex spr_u2026_;
   private static final sprusca spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public String spr_u25A9__u257D_/* $VF was: spr▩╽ */() {
      return this.spr_u2018_;
   }

   public void spr_u2514__u257E_/* $VF was: spr└╾ */(String s) {
      this.spr_u2018_ = s;
   }

   public sprqwv(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public sprgex spr_u2154__u2550_/* $VF was: spr⅔═ */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u00B6_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("gdRefR", this.spr_u00B6_);
      }

      if (this.spr_u2020_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("minR", this.spr_u2020_);
      }

      if (this.spr_u201D_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("maxR", this.spr_u201D_);
      }

      if (this.spr_u2031_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("gdRefAng", this.spr_u2031_);
      }

      if (this.spr_u201C_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("minAng", this.spr_u201C_);
      }

      if (this.spr_u2018_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("maxAng", this.spr_u2018_);
      }

      this.spr_u2026_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "pos");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2535__u257E_/* $VF was: spr┵╾ */(String s) {
      this.spr_u201C_ = s;
   }

   public String spr_u2541__u257D_/* $VF was: spr╁╽ */() {
      return this.spr_u201C_;
   }

   public void spr_u3180__u257D_/* $VF was: sprㆀ╽ */(String s) {
      this.spr_u2020_ = s;
   }

   public sprqwv() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2026_ = new sprgex();
   }

   static {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = "pos";
      astring[1] = "gdRefR";
      astring[2] = "minR";
      astring[3] = "maxR";
      astring[4] = "gdRefAng";
      astring[5] = "minAng";
      astring[6] = "maxAng";
      spr_u203C_ = new sprusca(astring);
   }

   public void spr_u2540__u257D_/* $VF was: spr╀╽ */(String s) {
      this.spr_u00B6_ = s;
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) throws Exception {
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

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:

                     this.spr_u2026_ = new sprgex(sprlnga);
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

   public void spr_u253F__u257E_/* $VF was: spr┿╾ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u2539__u257E_/* $VF was: spr┹╾ */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u2326__u257E_/* $VF was: spr⌦╾ */() {
      return this.spr_u00B6_;
   }

   public String spr_u2547__u257D_/* $VF was: spr╇╽ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public String spr_u3004__u257D_/* $VF was: spr〄╽ */() {
      return this.spr_u201D_;
   }

   public String spr_u253C__u257D_/* $VF was: spr┼╽ */() {
      return this.spr_u2020_;
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           while (true) {
               sprlnga sprlnga2 = reader;
               block9: while (true) {
                   if (!sprlnga2.spr_u252D__u2542_()) {
                       reader.spr_u2042__u2542_();
                       return;
                   }
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u203C_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u00B6_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 2: {
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 3: {
                           this.spr_u201D_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 4: {
                           this.spr_u2031_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 5: {
                           this.spr_u201C_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 6: {
                           this.spr_u2018_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                   }
                   break;
               }
           }
       }
}
