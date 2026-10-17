package com.spire.presentation.packages;

public class sprkav extends sprvzs {
   public static final byte spr_u201C_ = 1;
   private static final sprusca spr_u2018_;
   private byte spr_u2020_;
   private byte spr_u2026_;
   private String spr_u203C_;
   public static final byte spr_u201D_ = 0;
   private String spr_u2031_;

   public String spr_uFEFF__u2014__u2544_/* $VF was: spr﻿—╄ */() {
      return this.spr_u2031_;
   }

   public byte spr_u2517__u250E_/* $VF was: spr┗┎ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("typeface", this.spr_u2031_);
      if (this.spr_u203C_ != null) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("panose", this.spr_u203C_);
      }

      if (this.spr_u2026_ != 0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("pitchFamily", spruwga.spr_u201C__u21A1__uFEFF__u2014_/* $VF was: spr“↡﻿— */(this.spr_u2026_));
      }

      if (this.spr_u2020_ != 1) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("charset", spruwga.spr_u201C__u21A1__uFEFF__u2014_/* $VF was: spr“↡﻿— */(this.spr_u2020_));
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "typeface";
      astring[1] = "panose";
      astring[2] = "pitchFamily";
      astring[3] = "charset";
      spr_u2018_ = new sprusca(astring);
   }

   public void spr_u215A__u2579_/* $VF was: spr⅚╹ */(byte i) {
      this.spr_u2026_ = (byte)i;
   }

   public String spr_u252C__u2524_/* $VF was: spr┬┤ */() {
      return this.spr_u203C_;
   }

   public byte spr_u2515__u2543_/* $VF was: spr┕╃ */() {
      return this.spr_u2026_;
   }

   public sprkav(sprlnga sprlnga) throws Exception {
      super(sprlnga);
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

               switch (spr_u2018_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public void spr_u322B__u20E1__u2543_/* $VF was: spr㈫⃡╃ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u25A6__u2579_/* $VF was: spr▦╹ */(String s) {
      this.spr_u203C_ = s;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2026_ = 0;
      this.spr_u2020_ = 1;
   }

   public void spr_u2156__u2579_/* $VF was: spr⅖╹ */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprkav() {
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
                   switch (spr_u2018_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u2031_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 1: {
                           this.spr_u203C_ = reader.spr_u2540_();
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 2: {
                           this.spr_u2026_ = spruwga.spr_u2243__u06E9__uFEFF__u2014_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                       case 3: {
                           this.spr_u2020_ = spruwga.spr_u2243__u06E9__uFEFF__u2014_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block7;
                       }
                   }
                   break;
               }
           }
       }
}
