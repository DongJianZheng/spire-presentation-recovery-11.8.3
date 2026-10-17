package com.spire.presentation.packages;

public class sprbou extends sprvzs {
   public static final double spr_u2021_ = 0.0;
   private float spr_u2022_;
   private float spr_u00AE_;
   private float spr_u00A9_;
   public static final double spr_u2019_ = 0.0;
   public static final float spr_u00B6_ = 0.0F;
   private double spr_u201C_;
   public static final float spr_u2018_ = 100.0F;
   public static final float spr_u2020_ = 100.0F;
   public static final float spr_u2026_ = 0.0F;
   private static final sprusca spr_u203C_;
   private double spr_u201D_;
   private float spr_u2031_;

   public double spr_u2103__u254B_/* $VF was: spr℃╋ */() {
      return this.spr_u201D_;
   }

   public float spr_u21C7__u2578_/* $VF was: spr⇇╸ */() {
      return this.spr_u00AE_;
   }

   public void spr_u25A4__u254B_/* $VF was: spr▤╋ */(float f) {
      this.spr_u2022_ = f;
   }

   public float spr_u2518__u2578_/* $VF was: spr┘╸ */() {
      return this.spr_u2022_;
   }

   public sprbou() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u00AE_ = 100.0F;
      this.spr_u00A9_ = 100.0F;
      this.spr_u2031_ = 0.0F;
      this.spr_u2022_ = 0.0F;
      this.spr_u201D_ = 0.0;
      this.spr_u201C_ = 0.0;
   }

   public void spr_u3027__u2578_/* $VF was: spr〧╸ */(double d0) {
      this.spr_u201C_ = d0;
   }

   public void spr_u25A5__u254B_/* $VF was: spr▥╋ */(float f) {
      this.spr_u00AE_ = f;
   }

   public float spr_u2026__u2578_/* $VF was: spr…╸ */() {
      return this.spr_u2031_;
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

               switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "sx";
      astring[1] = "sy";
      astring[2] = "kx";
      astring[3] = "ky";
      astring[4] = "tx";
      astring[5] = "ty";
      spr_u203C_ = new sprusca(astring);
   }

   public void spr_u2449__u2578_/* $VF was: spr⑉╸ */(double d0) {
      this.spr_u201D_ = d0;
   }

   public sprbou(sprlnga sprlnga) {
      super(sprlnga);
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public float spr_u2122__u254B_/* $VF was: spr™╋ */() {
      return this.spr_u00A9_;
   }

   public void spr_u322D__u20DF__u2578_/* $VF was: spr㈭⃟╸ */(float f) {
      this.spr_u00A9_ = f;
   }

   public double spr_u250B__u2578_/* $VF was: spr┋╸ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (this.spr_u00AE_ != 100.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "sx", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u00AE_ * 1000.0F), 14))
         );
      }

      if (this.spr_u00A9_ != 100.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "sy", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u00A9_ * 1000.0F), 14))
         );
      }

      if (this.spr_u2031_ != 0.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "kx", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2031_ * 60000.0F), 14))
         );
      }

      if (this.spr_u2022_ != 0.0F) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "ky", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2022_ * 60000.0F), 14))
         );
      }

      if (this.spr_u201D_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "tx", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u201D_ * 12700.0), 14))
         );
      }

      if (this.spr_u201C_ != 0.0) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "ty", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u201C_ * 12700.0), 14))
         );
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u322C__u20DD__u254B_/* $VF was: spr㈬⃝╋ */(float f) {
      this.spr_u2031_ = f;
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
                       case 0: {
                           this.spr_u00AE_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 1: {
                           this.spr_u00A9_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 2: {
                           this.spr_u2031_ = (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 60000.0f;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 3: {
                           this.spr_u2022_ = (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 60000.0f;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 4: {
                           this.spr_u201D_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 5: {
                           this.spr_u201C_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block9;
                       }
                   }
                   break;
               }
           }
       }
}
