package com.spire.presentation.packages;

public class spraxv extends sprvzs {
   public static final float spr_u2020_ = 0.0F;
   public static final float spr_u2026_ = 0.0F;
   private float spr_u203C_;
   private static final sprusca spr_u201D_;
   private float spr_u2031_;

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

               switch (spr_u201D_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public float spr_u322D__u20DF__u2508_/* $VF was: spr㈭⃟┈ */() {
      return this.spr_u2031_;
   }

   public void spr_u2155__u257F_/* $VF was: spr⅕╿ */(float f) {
      this.spr_u2031_ = f;
   }

   public float spr_u2587__u257F_/* $VF was: spr▇╿ */() {
      return this.spr_u203C_;
   }

   public void spr_u25CF__u257F_/* $VF was: spr●╿ */(float f) {
      this.spr_u203C_ = f;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = 0.0F;
      this.spr_u2031_ = 0.0F;
   }

   public spraxv() {
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "bright";
      astring[1] = "contrast";
      spr_u201D_ = new sprusca(astring);
   }

   public spraxv(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u203C_ != 0.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "bright", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u203C_ * 1000.0F), 14))
         );
      }

      if (this.spr_u2031_ != 0.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "contrast",
            spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2031_ * 1000.0F), 14))
         );
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }


   private void spr_u322E__u20DE__u2556_/* $VF was: spr㈮⃞╖ */(sprlnga reader) {
           block4: while (true) {
               sprlnga sprlnga2 = reader;
               block5: while (sprlnga2.spr_u252D__u2542_()) {
                   if ("xmlns".equals(reader.spr_u258D__u250F_())) {
                       sprlnga2 = reader;
                       continue;
                   }
                   switch (spr_u201D_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u203C_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block5;
                       }
                       case 1: {
                           this.spr_u2031_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block5;
                       }
                   }
                   continue block4;
               }
               break;
           }
           reader.spr_u2042__u2542_();
       }
}
