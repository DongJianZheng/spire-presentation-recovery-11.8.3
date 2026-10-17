package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.RectangleAlignment;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprdtz;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.sprkfr;
import com.spire.presentation.packages.sprmgba;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprvdja;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprwuja;
import com.spire.presentation.packages.sprxpja;
import com.spire.presentation.packages.spryar;
import com.spire.presentation.packages.sprybba;

public class ReflectionEffect implements sprica {
   public RectangleAlignment spr_u2046_ = RectangleAlignment.NONE;
   public float spr_u2122_;
   public float spr_u2021_;
   public float spr_u2022_;
   public float spr_u00AE_;
   public float spr_u00A9_;
   public float spr_u2019_;
   public float spr_u00B6_;
   public double spr_u201C_;
   public float spr_u2018_ = 0.0F;
   public double spr_u2020_;
   public float spr_u2026_;
   public float spr_u203C_;
   private static sprvqz spr_u201D_;
   public boolean spr_u2031_;

   public void setAlignment(RectangleAlignment rectanglealignment) {
      this.spr_u2046_ = rectanglealignment;
   }

   public double getDistance() {
      return this.spr_u2020_;
   }

   public void setHorizontalScale(float f) {
      this.spr_u203C_ = f;
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new ReflectionNode(
         this.spr_u2046_,
         this.spr_u201C_,
         this.spr_u2022_,
         this.spr_u2020_,
         this.spr_u2018_,
         this.spr_u00A9_,
         this.spr_u00AE_,
         this.spr_u2026_,
         this.spr_u2122_,
         this.spr_u00B6_,
         this.spr_u2021_,
         this.spr_u2031_,
         this.spr_u203C_,
         this.spr_u2019_
      );
   }

   public ReflectionEffect() {
      this.spr_u00A9_ = 100.0F;
      this.spr_u00AE_ = 90.0F;
      this.spr_u2026_ = 100.0F;
      this.spr_u2122_ = 0.0F;
      this.spr_u2031_ = true;
      this.spr_u203C_ = 100.0F;
      this.spr_u2019_ = 100.0F;
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "tl";
      astring[1] = "t";
      astring[2] = "tr";
      astring[3] = "l";
      astring[4] = "ctr";
      astring[5] = "r";
      astring[6] = "bl";
      astring[7] = "b";
      astring[8] = "br";
      spr_u201D_ = new sprvqz(astring);
   }

   public float getEndPosition() {
      return this.spr_u00A9_;
   }

   public float getVerticalScale() {
      return this.spr_u2019_;
   }

   public float getDirection() {
      return this.spr_u2022_;
   }

   public boolean getRotateWithShape() {
      return this.spr_u2031_;
   }

   public void setEndPosition(float f) {
      this.spr_u00A9_ = f;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("blurRad", "", this.spr_u201C_, 0.0);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("dir", "", this.spr_u2022_, 0.0F);
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("dist", "", this.spr_u2020_, 0.0);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201D_, "algn", "", this.spr_u2046_.getValue(), -1);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("stA", "", this.spr_u2026_, 100.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("endA", "", this.spr_u2122_, 0.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("stPos", "", this.spr_u2018_, 0.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("endPos", "", this.spr_u00A9_, 100.0F);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("fadeDir", "", this.spr_u00AE_, 90.0F);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("kx", "", this.spr_u00B6_, 0.0F);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("ky", "", this.spr_u2021_, 0.0F);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("rotWithShape", "", this.spr_u2031_, true);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("sx", "", this.spr_u203C_, 100.0F);
      sprhfr.spr_u2013__u253C_/* $VF was: spr–┼ */("sy", "", this.spr_u2019_, 100.0F);
   }

   public void setFadeDirection(float f) {
      this.spr_u00AE_ = f;
   }

   public void setStartOpacity(float f) {
      this.spr_u2026_ = f;
   }

   public void setBlurRadius(double d0) {
      this.spr_u201C_ = d0;
   }

   public float getVerticalSkew() {
      return this.spr_u2021_;
   }

   public void setRotateWithShape(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public double getBlurRadius() {
      return this.spr_u201C_;
   }

   public void setEndOpacity(float f) {
      this.spr_u2122_ = f;
   }

   public void setStartPosition(float f) {
      this.spr_u2018_ = f;
   }

   public float getStartPosition() {
      return this.spr_u2018_;
   }

   public void setVerticalSkew(float f) {
      this.spr_u2021_ = f;
   }

   public float getEndOpacity() {
      return this.spr_u2122_;
   }

   public float getStartOpacity() {
      return this.spr_u2026_;
   }

   public ReflectionEffect(sprhfr sprhfr) {
      this.spr_u00A9_ = 100.0F;
      this.spr_u00AE_ = 90.0F;
      this.spr_u2026_ = 100.0F;
      this.spr_u2122_ = 0.0F;
      this.spr_u2031_ = true;
      this.spr_u203C_ = 100.0F;
      this.spr_u2019_ = 100.0F;
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void setDistance(double d0) {
      this.spr_u2020_ = d0;
   }

   public float getFadeDirection() {
      return this.spr_u00AE_;
   }

   public void setHorizontalSkew(float f) {
      this.spr_u00B6_ = f;
   }

   public void setDirection(float f) {
      this.spr_u2022_ = f;
   }

   public void spr_u2018__u253A_/* $VF was: spr‘┺ */(sprdtz sprdtz, sprdrja sprdrja, sprybba sprybba, sprmgba sprmgba, sprgeja sprgeja) throws Exception {
      int i = 0;
      if (sprmgba != null) {
         i = (int)sprmgba.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      sprfqja a;
      (a = new sprfqja()).spr_u2539__u2520_/* $VF was: spr┹┠ */(this.getHorizontalScale() / 100.0F, this.getVerticalScale() / 100.0F);
      sprvkja ax;
      sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(
         ax = new sprvkja((int)sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + i, (int)sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + i)
      );
      sprfqja axx = new sprfqja();
      axx.spr_u252F__u00A9_/* $VF was: spr┯© */(-sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), -sprgeja.spr_u3181_() - sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprdrja.spr_u00AE__u2154_/* $VF was: spr®⅔ */(axx);
      sprdrja.spr_u00AE__u2154_/* $VF was: spr®⅔ */(a);
      if (sprybba != null) {
         spricja spricja = sprybba.spr_u2122__u322D__u20DF_/* $VF was: spr™㈭⃟ */();
         sprfqja sprfqjaxx = new sprfqja();
         if (spricja instanceof sprvdja) {
            sprfqjaxx = ((sprvdja)spricja).spr_u203B__u2122_/* $VF was: spr※™ */();
         }

         if (spricja instanceof sprwuja) {
            sprfqjaxx = ((sprwuja)spricja).spr_u203B__u2122_/* $VF was: spr※™ */();
         }

         if (spricja instanceof sprxpja) {
            sprfqjaxx = ((sprxpja)spricja).spr_u203B__u2122_/* $VF was: spr※™ */();
         }

         sprfqja axxx = new sprfqja(
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[0],
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[1],
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[2],
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[3],
            0.0F,
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         axxx.spr_u250F__u233B__uFEFF__u2014_/* $VF was: spr┏⌻﻿— */(a);
         if (spricja instanceof sprvdja) {
            ((sprvdja)spricja).spr_u2521__u2122_/* $VF was: spr┡™ */(axxx);
         }

         if (spricja instanceof sprwuja) {
            ((sprwuja)spricja).spr_u2521__u2122_/* $VF was: spr┡™ */(axxx);
         }

         if (spricja instanceof sprxpja) {
            ((sprxpja)spricja).spr_u2521__u2122_/* $VF was: spr┡™ */(axxx);
         }

         sprfrja.spr_u2546__u00B6_/* $VF was: spr╆¶ */(spricja, sprdrja);
      }

      if (sprmgba != null) {
         sprfvja sprfvja;
         sprfvja sprfvjax = sprfvja = sprmgba.spr_u2528__u322D__u20DF_/* $VF was: spr┨㈭⃟ */();
         sprfqja sprfqjaxx = sprfvjax.spr_u203B__u2122_/* $VF was: spr※™ */();
         sprfqja sprfqjax = new sprfqja(
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[0],
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[1],
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[2],
            sprfqjaxx.spr_u2247__u00A9_/* $VF was: spr≇© */()[3],
            0.0F,
            sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         sprfqjax.spr_u250F__u233B__uFEFF__u2014_/* $VF was: spr┏⌻﻿— */(a);
         sprfvjax.spr_u2521__u2122_/* $VF was: spr┡™ */(sprfqjax);
         sprfrja.spr_u2446__u00B6_/* $VF was: spr⑆¶ */(sprfvja, sprdrja);
      }

      if (sprybba != null || sprmgba != null) {
         ax = this.spr_u3004__u2539_/* $VF was: spr〄┹ */(ax, this);
         sprdtz.spr_u2541__u25A0_/* $VF was: spr╁■ */(ax, (int)sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), (int)(sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() + this.getDistance()));
      }
   }

   public RectangleAlignment getAlignment() {
      return this.spr_u2046_;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u201C_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("blurRad", "", 0.0);
      this.spr_u2022_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("dir", "", 0.0F);
      this.spr_u2020_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("dist", "", 0.0);
      this.spr_u2046_ = RectangleAlignment.getRectangleAlignmentFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "algn", "", -1));
      this.spr_u2026_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("stA", "", 100.0F);
      this.spr_u2122_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("endA", "", 0.0F);
      this.spr_u2018_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("stPos", "", 0.0F);
      this.spr_u00A9_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("endPos", "", 100.0F);
      this.spr_u00AE_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("fadeDir", "", 90.0F);
      this.spr_u00B6_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("kx", "", 0.0F);
      this.spr_u2021_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("ky", "", 0.0F);
      this.spr_u2031_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("rotWithShape", "", true);
      this.spr_u203C_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("sx", "", 100.0F);
      this.spr_u2019_ = sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("sy", "", 100.0F);
   }

   public float getHorizontalScale() {
      return this.spr_u203C_;
   }

   public void setVerticalScale(float f) {
      this.spr_u2019_ = f;
   }

   public float getHorizontalSkew() {
      return this.spr_u00B6_;
   }

   public sprvkja spr_u222D__u253A_/* $VF was: spr∭┺ */(sprvkja sprvkja, ReflectionEffect reflectioneffect1) {
      double a = reflectioneffect1.getDistance();
      double ax = reflectioneffect1.getBlurRadius();
      float axx = reflectioneffect1.getStartOpacity();
      float axxx = reflectioneffect1.getEndOpacity();
      float axxxx = reflectioneffect1.getStartPosition();
      float f3 = reflectioneffect1.getEndPosition();
      int axxxxx = sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int axxxxxx = sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkja);
      sprvkja sprvkjax = new sprvkja(axxxxx, axxxxxx);

      int axxxxxxx;
      int axxxxxxxx;
      for (int j1 = axxxxxxx = 0; j1 < axxxxx; j1 = ++axxxxxxx) {
         for (int i1 = axxxxxxxx = 0; i1 < axxxxxx; i1 = axxxxxxxx) {
            sprmqja sprmqja = sprvkja.spr_u2156__u251A_/* $VF was: spr⅖┚ */(axxxxxxx, axxxxxxxx);
            sprvkjax.spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(axxxxxxx, axxxxxx - 1 - axxxxxxxx++, sprmqja);
         }
      }

      sprvkja sprvkjax__local344_15 = this.spr_u3004__u2539_/* $VF was: spr〄┹ */(sprvkjax, this);
      return new spryar((int)ax, sprkfr.spr_u2020_).spr_u25A0__u2539_/* $VF was: spr■┹ */(sprvkjax__local344_15);
   }

   private sprvkja spr_u3004__u2539_(sprvkja bmp, ReflectionEffect reflectionEffect) {
      float startOpacity = reflectionEffect.getStartOpacity();
      float endOpacity = reflectionEffect.getEndOpacity();
      float startPosition = reflectionEffect.getStartPosition();
      float endPosition = reflectionEffect.getEndPosition();
      float direction = reflectionEffect.getDirection();
      int alpha = 0;
      float position = 0.0F;

      for (int row = 0; row < bmp.spr_u222B__u00AC_(); row++) {
         for (int column = 0; column < bmp.spr_u2525__uFEFF__u2014_(); column++) {
            position = (float)column / (float)bmp.spr_u2525__uFEFF__u2014_() * 100.0F;
            sprmqja color = bmp.spr_u2156__u251A_(row, column);
            if (position >= startPosition && position <= endPosition) {
               alpha = (int)(startOpacity + (endOpacity - startOpacity) * (position - startPosition) / (endPosition - startPosition));
               if (color.spr_u2589__u233C__uFEFF__u2014_() > 0) {
                  bmp.spr_u2519__u233E__uFEFF__u2014_(row, column, sprmqja.spr_u2020__u233E__uFEFF__u2014_((int)((float)alpha * 255.0F / 100.0F), color));
               }
            } else if (position > endPosition && color.spr_u2589__u233C__uFEFF__u2014_() > 0) {
               bmp.spr_u2519__u233E__uFEFF__u2014_(row, column, sprmqja.spr_u2020__u233E__uFEFF__u2014_(0, color));
            }
         }
      }
      return bmp;
   }

}
