package com.spire.presentation.packages;

import java.util.HashMap;

import java.awt.Font;
import java.awt.font.TextAttribute;

public final class sprtcga {
   public static final int spr_uFEFF__u2014_ = 0;
   public static final int spr_u00AC_ = 48;
   public static final int spr_uFE3B_ = 32;
   public static final int spr_u203B_ = 4;
   public static final int spr_u00A7_ = 3;
   public int spr_u2046_;
   public static final int spr_u2122_ = 5;
   public static final int spr_u2021_ = 240;
   public static final int spr_u2022_ = 80;
   public boolean spr_u00AE_;
   public float spr_u00A9_;
   public Font spr_u2019_;
   public boolean spr_u00B6_;
   public boolean spr_u201C_;
   public boolean spr_u2018_ = false;
   public static final int spr_u2020_ = 16;
   public static final int spr_u2026_ = 64;
   public Font spr_u203C_;
   public boolean spr_u201D_ = false;
   public String spr_u2031_;

   public void spr_u25A5__u2046__uFEFF__u2014_/* $VF was: spr▥⁆﻿— */(sprocga sprocga, int i) {
      Font font = i == 2 ? this.spr_u2019_ : this.spr_u203C_;
      sprocga.spr_u2243__u2026_/* $VF was: spr≃… */().setFont(font);
   }

   public static Float spr_u25A7__u2046__uFEFF__u2014_/* $VF was: spr▧⁆﻿— */(int i) {
      if (i < 400) {
         return i < 300 ? TextAttribute.WEIGHT_EXTRA_LIGHT : TextAttribute.WEIGHT_DEMILIGHT;
      }

      if (i < 700) {
         if (i < 500) {
            return TextAttribute.WEIGHT_REGULAR;
         } else {
            return i < 600 ? TextAttribute.WEIGHT_MEDIUM : TextAttribute.WEIGHT_DEMIBOLD;
         }
      } else if (i < 800) {
         return TextAttribute.WEIGHT_BOLD;
      } else {
         return i < 900 ? TextAttribute.WEIGHT_EXTRABOLD : TextAttribute.WEIGHT_ULTRABOLD;
      }
   }

   public sprtcga(sprocga sprocga, sprzyfa sprzyfa) {
      this.spr_u201C_ = false;
      this.spr_u2551__u2020__uFEFF__u2014_/* $VF was: spr║†﻿— */(sprocga, sprzyfa, null);
   }

   public sprtcga(sprocga sprocga, sprkzfa sprkzfa) {
      this.spr_u201C_ = false;
      this.spr_u2551__u2020__uFEFF__u2014_/* $VF was: spr║†﻿— */(sprocga, sprkzfa.spr_u2026_, sprkzfa);
   }

   public sprtcga(String s, int i, int j) {
      this.spr_u201C_ = false;
      this.spr_u00A9_ = 0.0F;
      this.spr_u203C_ = this.spr_u2019_ = new Font(s, i, j);
      this.spr_u2031_ = s;
      this.spr_u2046_ = 1;
   }

   private void spr_u2551__u2020__uFEFF__u2014_(sprocga arg0, sprzyfa arg1, sprkzfa arg2) {
      this.spr_u00A9_ = (float)arg1.spr_u00A9_ / 10.0F;
      float var4 = (float)(arg1.spr_u00B6_ - arg1.spr_u00A9_) / 10.0F;
      switch (arg1.spr_u2018_) {
         case 3:

            this.spr_u2018_ = true;
            break;
         case 4:
            this.spr_u201D_ = true;
            break;
         case 5:
            this.spr_u201C_ = true;
      }

      HashMap var5 = new HashMap();
      this.spr_u2046_ = spresca.spr_u232E__u2158_(arg1.spr_u2031_, 6);
      this.spr_u2031_ = arg1.spr_u2022_;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = arg0.spr_u2476__u2021__uFEFF__u2014_(this.spr_u2046_, arg1.spr_u201C_);
      }

      if (!sprraia.spr_u2551__u2540_(this.spr_u2031_)) {
         var5.put(TextAttribute.FAMILY, this.spr_u2031_);
      } else {
         String var6;
         HashMap var10000;
         switch (arg1.spr_u00AE_ & 240) {
            case 0:
            default:
               var6 = "";
               var10000 = var5;
               break;
            case 16:

               var6 = sprxpe.spr_u2156__u201C_("x{ywm");
               var10000 = var5;
               break;
            case 32:
               var6 = sprsly.spr_u2156__u201C_("\u0001\u0016\u001c\u0004\u0001\u0012\u0000\u001e\u0014");
               var10000 = var5;
               break;
            case 48:
               var6 = sprxpe.spr_u2156__u201C_("sdpdm{\u007fh{o");
               var10000 = var5;
               break;
            case 64:
               var6 = "script";
               var10000 = var5;
               break;
            case 80:
               var6 = "decorative";
               var10000 = var5;
         }

         var10000.put(TextAttribute.FAMILY, var6);
         this.spr_u2031_ = var6;
      }

      Float var11 = null;
      Float var13;
      if (arg1.spr_u2019_ > 0) {
         var13 = var11 = new Float((float)arg1.spr_u2019_ / 1.2F);
      } else {
         if (arg1.spr_u2019_ < 0) {
            var11 = new Float((float)(-arg1.spr_u2019_));
         }

         var13 = var11;
      }

      if (var13 != null) {
         var5.put(TextAttribute.SIZE, var11);
      }

      if (arg1.spr_u2026_ != 0) {
         var5.put(TextAttribute.WEIGHT, spr_u25A7__u2046__uFEFF__u2014_(arg1.spr_u2026_));
      }

      HashMap var14;
      if (arg1.spr_u00A7_ != 0) {
         var5.put(TextAttribute.POSTURE, TextAttribute.POSTURE_OBLIQUE);
         var14 = var5;
      } else {
         var5.put(TextAttribute.POSTURE, TextAttribute.POSTURE_REGULAR);
         var14 = var5;
      }

      var14.put(TextAttribute.KERNING, TextAttribute.KERNING_ON);
      this.spr_u00AE_ = arg1.spr_u2046_ != 0;
      this.spr_u00B6_ = arg1.spr_u203C_ != 0;
      this.spr_u203C_ = new Font(var5);
      if (arg1.spr_u2021_ != 0 && var11 != null) {
         int[] var8 = arg0.spr_u2243__u2026_().getFontMetrics(this.spr_u203C_).getWidths();
         float var9 = 0.0F;

         int var10;
         for(int var15 = var10 = 0; var15 < var8.length; var15 = var10) {
            int var10001 = var8[var10];
            ++var10;
            var9 += (float)var10001;
         }

         var9 /= (float)var8.length;
         var5.put(TextAttribute.WIDTH, new Float((float)arg1.spr_u2021_ / var9));
         this.spr_u203C_ = new Font(var5);
      }

      if ((double)Math.abs(var4) > 0.05) {
         this.spr_u2019_ = this.spr_u203C_.deriveFont(java.awt.geom.AffineTransform.getRotateInstance((double)var4));
      } else {
         this.spr_u2019_ = this.spr_u203C_;
      }
   }
}
