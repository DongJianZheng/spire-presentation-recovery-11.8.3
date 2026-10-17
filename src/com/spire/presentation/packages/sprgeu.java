package com.spire.presentation.packages;

public class sprgeu extends sprvzs {
   private byte spr_u2020_;
   public static final double spr_u2026_ = 0.0;
   private double spr_u203C_;
   public static final byte spr_u201D_ = Integer.valueOf(sprkat.spr_u251E__u2512_/* $VF was: spr┞┒ */("vert")).byteValue();
   private static final sprusca spr_u2031_;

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

               switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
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
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u2020_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("orient", sprkat.spr_u2511__u2554_/* $VF was: spr┑╔ */(this.spr_u2020_));
      }

      if (this.spr_u203C_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "pos", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u203C_ * 12700.0), 14))
         );
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "orient";
      astring[1] = "pos";
      spr_u2031_ = new sprusca(astring);
   }

   public sprgeu(sprlnga sprlnga) {
      super(sprlnga);
   }

   public double spr_u2154__u2550_/* $VF was: spr⅔═ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u2020_ = spr_u201D_;
      this.spr_u203C_ = 0.0;
   }

   public void spr_u2528__u2550_/* $VF was: spr┨═ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public byte spr_u00A9__u2550_/* $VF was: spr©═ */() {
      return this.spr_u2020_;
   }

   public void spr_u2513__u2551_/* $VF was: spr┓║ */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public sprgeu() {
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
                   switch (spr_u2031_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u2020_ = Integer.valueOf(sprkat.spr_u251E__u2512_((String)reader.spr_u2540_())).byteValue();
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 1: {
                           this.spr_u203C_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   break;
               }
           }
       }
}
