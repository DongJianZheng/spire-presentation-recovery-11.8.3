package com.spire.presentation.packages;

import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.TileFlipMode;

public class sprnmu extends sprvzs {
   public static final float spr_u2021_ = Float.NaN;
   public static final double spr_u2022_ = Double.NaN;
   private TileFlipMode spr_u00AE_;
   private static final sprusca spr_u00A9_;
   public static final float spr_u2019_ = Float.NaN;
   public static final double spr_u00B6_ = Double.NaN;
   private RectangleAlignment spr_u201C_;
   private float spr_u2018_;
   public static final RectangleAlignment spr_u2020_ = RectangleAlignment.NONE;
   private float spr_u2026_;
   private double spr_u203C_;
   public static final TileFlipMode spr_u201D_ = TileFlipMode.UN_DEFINED;
   private double spr_u2031_;

   public void spr_u3027__u2578_/* $VF was: spr〧╸ */(double d0) {
      this.spr_u2031_ = d0;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(s, s1, null);
      if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(this.spr_u203C_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "tx", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u203C_ * 12700.0), 14))
         );
      }

      if (!sprssja.spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */(this.spr_u2031_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "ty", spruwga.spr_u25A5__u06E9__uFEFF__u2014_/* $VF was: spr▥۩﻿— */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2031_ * 12700.0), 14))
         );
      }

      if (!sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(this.spr_u2018_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "sx", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2018_ * 1000.0F), 14))
         );
      }

      if (!sprpaia.spr_u253A__u21C6__uFEFF__u2014_/* $VF was: spr┺⇆﻿— */(this.spr_u2026_)) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "sy", spruwga.spr_u2527__u06E9__uFEFF__u2014_/* $VF was: spr┧۩﻿— */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u2026_ * 1000.0F), 14))
         );
      }

      if (this.spr_u00AE_ != spr_u201D_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("flip", spruxs.spr_u222F__u2554_/* $VF was: spr∯╔ */(this.spr_u00AE_));
      }

      if (this.spr_u201C_ != spr_u2020_) {
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("algn", sprlws.spr_u2159__u2555_/* $VF was: spr⅙╕ */(this.spr_u201C_));
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
      this.spr_u203C_ = Double.NaN;
      this.spr_u2031_ = Double.NaN;
      this.spr_u2018_ = Float.NaN;
      this.spr_u2026_ = Float.NaN;
      this.spr_u00AE_ = spr_u201D_;
      this.spr_u201C_ = spr_u2020_;
   }

   public void spr_u25A5__u254B_/* $VF was: spr▥╋ */(float f) {
      this.spr_u2018_ = f;
   }

   public void spr_u2449__u2578_/* $VF was: spr⑉╸ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public sprnmu(sprlnga sprlnga) {
      super(sprlnga);
   }

   public double spr_u2103__u254B_/* $VF was: spr℃╋ */() {
      return this.spr_u203C_;
   }

   public void spr_u215A__u2578_/* $VF was: spr⅚╸ */(TileFlipMode tileflipmode) {
      this.spr_u00AE_ = tileflipmode;
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = "tx";
      astring[1] = "ty";
      astring[2] = "sx";
      astring[3] = "sy";
      astring[4] = "flip";
      astring[5] = "algn";
      spr_u00A9_ = new sprusca(astring);
   }

   public TileFlipMode spr_u2545__u2578_/* $VF was: spr╅╸ */() {
      return this.spr_u00AE_;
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

               switch (spr_u00A9_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprlnga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  default:
                     byte b0;
                     j = b0 = 1;
               }
            }

            return;
         }
      }
   }

   public RectangleAlignment spr_u3028__u254B_/* $VF was: spr〨╋ */() {
      return this.spr_u201C_;
   }

   public float spr_u21C7__u2578_/* $VF was: spr⇇╸ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
   }

   public void spr_u322D__u20DF__u2578_/* $VF was: spr㈭⃟╸ */(float f) {
      this.spr_u2026_ = f;
   }

   public double spr_u250B__u2578_/* $VF was: spr┋╸ */() {
      return this.spr_u2031_;
   }

   public void spr_u232B__u2578_/* $VF was: spr⌫╸ */(RectangleAlignment rectanglealignment) {
      this.spr_u201C_ = rectanglealignment;
   }

   public float spr_u2122__u254B_/* $VF was: spr™╋ */() {
      return this.spr_u2026_;
   }

   public sprnmu() {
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
                   switch (spr_u00A9_.spr_u2327__u2157_(this.spr_u2580__u2556_(reader))) {
                       case 0: {
                           this.spr_u203C_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 1: {
                           this.spr_u2031_ = (double)spruwga.spr_u25A9__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 12700.0;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 2: {
                           this.spr_u2018_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 3: {
                           this.spr_u2026_ = reader.spr_u2540_().charAt(reader.spr_u2540_().length() - 1) == '%' ? spresca.spr_u25A9__u2157_((Object)spruwga.spr_u2120__u2530_((String)sprraia.spr_u2247__u222B__uFEFF__u2014_((String)reader.spr_u2540_(), (int)0, (int)(reader.spr_u2540_().length() - 1))), (int)14) : (float)spruwga.spr_u244A__u06E9__uFEFF__u2014_((String)reader.spr_u2540_()) / 1000.0f;
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 4: {
                           this.spr_u00AE_ = spruxs.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block9;
                       }
                       case 5: {
                           this.spr_u201C_ = sprlws.spr_u251E__u2512_((String)reader.spr_u2540_());
                           sprlnga2 = reader;
                           continue block9;
                       }
                   }
                   break;
               }
           }
       }
}
