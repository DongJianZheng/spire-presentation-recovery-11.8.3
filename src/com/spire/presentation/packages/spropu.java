package com.spire.presentation.packages;

public class spropu extends sprvzs {
   private String spr_u00B6_;
   private String spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprgex spr_u2031_;

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      String s = sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      this.spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga);
      if (!sprlnga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         int i = 0;

         label57:
         while (true) {
            int j = i;

            while (
               (j != 0 && !sprlnga.spr_u244A__u2508_/* $VF was: spr⑊┈ */() || sprlnga.spr_u00A7_/* $VF was: spr§ */())
                  && (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 15 || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), s))
            ) {
               i = 0;
               if (sprlnga.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
                  continue label57;
               }

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  case 0:
                     try {
                        while (true) {
                           if (true) {
                              this.spr_u2031_ = new sprgex(sprlnga);
                              break;
                           }
                        }
                     } catch (Exception exception) {
                        j = i;
                        exception.printStackTrace();
                        break;
                     }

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

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
      this.spr_u2031_ = new sprgex();
   }

   public spropu(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public String spr_u21A1__u2524_/* $VF was: spr↡┤ */() {
      return this.spr_u201C_;
   }

   public sprgex spr_u2154__u2550_/* $VF was: spr⅔═ */() {
      return this.spr_u2031_;
   }

   public void spr_u25CF__u2578_/* $VF was: spr●╸ */(String s) {
      this.spr_u00B6_ = s;
   }

   public String spr_u2157__u251C_/* $VF was: spr⅗├ */() {
      return this.spr_u2018_;
   }

   public void spr_u2521__u2578_/* $VF was: spr┡╸ */(String s) {
      this.spr_u2020_ = s;
   }

   public spropu() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u203C_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("gdRefX", this.spr_u203C_);
      }

      if (this.spr_u2020_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("minX", this.spr_u2020_);
      }

      if (this.spr_u201C_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("maxX", this.spr_u201C_);
      }

      if (this.spr_u00B6_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("gdRefY", this.spr_u00B6_);
      }

      if (this.spr_u2018_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("minY", this.spr_u2018_);
      }

      if (this.spr_u2026_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("maxY", this.spr_u2026_);
      }

      this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("a", sprnmga, "pos");
      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u2585__u254B_/* $VF was: spr▅╋ */(String s) {
      this.spr_u201C_ = s;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   static {
      String[] astring = new String[7];
      boolean flag = true;
      astring[0] = "pos";
      astring[1] = "gdRefX";
      astring[2] = "minX";
      astring[3] = "maxX";
      astring[4] = "gdRefY";
      astring[5] = "minY";
      astring[6] = "maxY";
      spr_u201D_ = new sprusca(astring);
   }

   public String spr_u2328__u2578_/* $VF was: spr⌨╸ */() {
      return this.spr_u203C_;
   }

   public void spr_u2580__u2578_/* $VF was: spr▀╸ */(String s) {
      this.spr_u2026_ = s;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public String spr_u2553__u251C_/* $VF was: spr╓├ */() {
      return this.spr_u2020_;
   }

   public String spr_u250F__u251C_/* $VF was: spr┏├ */() {
      return this.spr_u2026_;
   }

   public void spr_u2557__u2578_/* $VF was: spr╗╸ */(String s) {
      this.spr_u2018_ = s;
   }

   public String spr_u2585__u2578_/* $VF was: spr▅╸ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2157__u2578_/* $VF was: spr⅗╸ */(String s) {
      this.spr_u203C_ = s;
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
                   switch (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 1: {
                           this.spr_u203C_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 2: {
                           this.spr_u2020_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 3: {
                           this.spr_u201C_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 4: {
                           this.spr_u00B6_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 5: {
                           this.spr_u2018_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 6: {
                           this.spr_u2026_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block9;
                       }
                   }
                   break;
               }
           }
       }
}
