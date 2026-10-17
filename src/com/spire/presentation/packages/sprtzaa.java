package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtzaa {
   private float spr_u00B6_;
   private float spr_u201C_;
   private sprkaba spr_u2018_;
   private sprhhp spr_u2020_;
   private sprwvn spr_u2026_;
   private float spr_u203C_;
   private sprxaa spr_u201D_;
   private sprgeja spr_u2031_;

   public sprtzaa(sprgeja wholeRectOut, sprkaba alignment, sprffa textList, sprhhp defaultFont) {
      this(wholeRectOut, alignment, textList, defaultFont, 1.0F, 1.0F);
   }

   public void spr_u2591__u322B__u20E1_/* $VF was: spr_u2591__u322B__u20E1_*/(sprxaa g) {
      if (this.spr_u2449__u25A5_()) {
         this.spr_u201D_ = g;
         this.spr_u00B6_ = this.spr_u201D_.spr_u253C__u2122_(sprvtb.spr_u2156__u201C_("\b"), this.spr_u2020_).spr_u2525__uFEFF__u2014_() * this.spr_u203C_;
         if (this.spr_u2026_ != null && this.spr_u2026_.size() > 0) {
            sprvjja a;
            sprvjja var10002 = a = new sprvjja();
            a.spr_u251F__u251B_(this.spr_u2018_.spr_u258A__u00A7_());
            var10002.spr_u2122__u232E__uFEFF__u2014_(this.spr_u2018_.spr_u2585__u00A7_());
            this.spr_u2538__u322F__u20E0_(this.spr_u2026_);
            sprtzaa var10000;
            if (this.spr_u2018_.spr_u2585__u00A7_() == 0) {
               if (this.spr_u2018_.spr_u258A__u00A7_() == 0) {
                  this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
                  var10000 = this;
                  this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
               } else if (this.spr_u2018_.spr_u258A__u00A7_() == 1) {
                  var10000 = this;
                  this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
                  this.spr_u2546__u322B__u20E1_(this.spr_u2026_, true);
                  this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
               } else {
                  var10000 = this;
                  this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
                  this.spr_u2546__u322B__u20E1_(this.spr_u2026_, false);
                  this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
               }
            } else if (this.spr_u2018_.spr_u2585__u00A7_() == 2) {
               if (this.spr_u2018_.spr_u258A__u00A7_() == 0) {
                  this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
                  var10000 = this;
                  this.spr_u25CD__u322F__u20E0_(this.spr_u2026_, false);
                  this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
               } else if (this.spr_u2018_.spr_u258A__u00A7_() == 1) {
                  var10000 = this;
                  this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
                  this.spr_u2546__u322B__u20E1_(this.spr_u2026_, true);
                  this.spr_u25CD__u322F__u20E0_(this.spr_u2026_, false);
                  this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
               } else {
                  var10000 = this;
                  this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
                  this.spr_u2546__u322B__u20E1_(this.spr_u2026_, false);
                  this.spr_u25CD__u322F__u20E0_(this.spr_u2026_, false);
                  this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
               }
            } else if (this.spr_u2018_.spr_u258A__u00A7_() == 0) {
               this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
               var10000 = this;
               this.spr_u25CD__u322F__u20E0_(this.spr_u2026_, true);
               this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
            } else if (this.spr_u2018_.spr_u258A__u00A7_() == 1) {
               var10000 = this;
               this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
               this.spr_u2546__u322B__u20E1_(this.spr_u2026_, true);
               this.spr_u25CD__u322F__u20E0_(this.spr_u2026_, true);
               this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
            } else {
               var10000 = this;
               this.spr_u2242__u322B__u20E1_(this.spr_u2026_);
               this.spr_u2546__u322B__u20E1_(this.spr_u2026_, false);
               this.spr_u25CD__u322F__u20E0_(this.spr_u2026_, true);
               this.spr_u2588__u322F__u20E0_(this.spr_u2026_);
            }

            Iterator ax = var10000.spr_u2026_.iterator();

            while (ax.hasNext()) {
               sprhiba axx;
               if ((axx = (sprhiba)ax.next()).spr_u2535__u00A7_() == sprjjba.spr_u203C_) {
                  sprhhp axxx;
                  sprhhp var10 = axxx = axx.spr_u250B__u00AC_();
                  float axxxx = this.spr_u25A7__u322B__u20E1_(axxx) * axxx.spr_u251E__u2510_().spr_u252F__u00AC_() / axxx.spr_u251E__u2510_().spr_u224C__u2524_();
                  float axxxxx = this.spr_u25A7__u322B__u20E1_(axxx) * axxx.spr_u251E__u2510_().spr_u258F__u00AC_() / axxx.spr_u251E__u2510_().spr_u224C__u2524_();
                  float axxxxxx = this.spr_u25A7__u322B__u20E1_(var10) * axxx.spr_u251E__u2510_().spr_u2542__u00AC_() / axxx.spr_u251E__u2510_().spr_u224C__u2524_();
                  axx.spr_u2026_.spr_u25A0__u253F_(axx.spr_u2026_.spr_u2546__uFEFF__u2014_() - (axxxxxx - axxxx - axxxxx));
                  new sprvjja(sprvjja.spr_u252C__u232D__uFEFF__u2014_());
                  this.spr_u201D_.spr_u21A1__u00B6_(axx.spr_u2523__u00AC_(), axx.spr_u250B__u00AC_(), new sprpgja(axx.spr_u2592__u00A7_()), axx.spr_u2026_.spr_u2528__u2502_());
               }
            }
         }
      }
   }

   public sprtzaa(sprgeja wholeRectOut, sprkaba alignment, sprffa textList, sprhhp defaultFont, float dpiXRate, float dpiYRate) {
      super();
      int var10000 = 0;
      this.spr_u2031_ = wholeRectOut;
      this.spr_u2018_ = alignment;
      this.spr_u2026_ = new sprgjba(this);

      for (int a = 0; var10000 < textList.spr_u2593__u00AC_(); var10000 = a) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u2026_, textList.spr_u2534_(a++));
      }

      this.spr_u2020_ = defaultFont;
      this.spr_u201C_ = dpiXRate;
      this.spr_u203C_ = dpiYRate;
   }

   public static sprphja spr_u2528__u322B__u20E1_/* $VF was: spr_u2528__u322B__u20E1_*/(sprxaa g, String text, sprhhp font, sprphja layout) {
      int a = (int)Math.ceil(g.spr_u2501__u00B6_().spr_u2592__u2122_(font));
      if (text != null && text.length() != 0) {
         sprruha ax;
         if (!(ax = new sprruha(sprose.spr_u2156__u201C_("W\u0011z68ati"))).spr_u2046__u3181_(text) && !ax.spr_u2046__u3181_(text.substring(text.length() - 1))) {
            sprvjja var13 = new sprvjja(sprvjja.spr_u252C__u232D__uFEFF__u2014_());
            var13.spr_u25CF__u232D__uFEFF__u2014_(var13.spr_u25D0__u2514_() | 2048);
            return g.spr_u232B__u00A7_(text, font, layout, var13);
         } else {
            sprphja axx;
            if ((axx = g.spr_u251B__u00A7_(text, font, new sprsuja(0.0F, 0.0F), new sprvjja(2048))).spr_u2525__uFEFF__u2014_() > a * 1.5F) {
               return axx;
            } else {
               String axxx = sprvtb.spr_u2156__u201C_("[([([([([(");
               String axxxx = new StringBuilder().insert(0, axxx).append(text).append(axxx).toString();
               sprphja axxxxx = new sprphja(2.1474836E9F, 2.1474836E9F);
               sprphja axxxxxx = spr_u2528__u322B__u20E1_(g, axxx, font, axxxxx);
               sprphja axxxxxxx;
               float axxxxxxxx = (axxxxxxx = spr_u2528__u322B__u20E1_(g, axxxx, font, axxxxx)).spr_u222B__u00AC_() - 2.0F * axxxxxx.spr_u222B__u00AC_() > 0.0F
                  ? axxxxxxx.spr_u222B__u00AC_() - 2.0F * axxxxxx.spr_u222B__u00AC_()
                  : a / 5.0F;
               return new sprphja(axxxxxxxx, axx.spr_u2525__uFEFF__u2014_());
            }
         }
      } else {
         return new sprphja(0.0F, a);
      }
   }
   private sprphja spr_u253C__u2122_/* $VF was: spr┼™ */(String text, sprhhp font) {
      return spr_u2528__u322B__u20E1_/* $VF was: spr┨㈫⃡ */(this.spr_u201D_, text, font, new sprphja(2.1474836E9F, 2.1474836E9F));
   }

   private boolean spr_u2449__u25A5_/* $VF was: spr⑉▥ */() {
      return !(this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() <= 0.0F) && !(this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() <= 0.0F);
   }

   private void spr_u2546__u322B__u20E1_/* $VF was: spr╆㈫⃡ */(sprwvn textList, boolean isCenter) {
      int a = 0;
      float ax = Float.MAX_VALUE;
      float axx = 0.0F;

      int axxx;
      for (int var10000 = axxx = 0; var10000 < textList.size(); var10000 = ++axxx) {
         sprhiba axxxx;
         if ((axxxx = (sprhiba)textList.get(axxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() != sprjjba.spr_u2026_) {
            if (axxxx.spr_u2026_.spr_u3181_() > ax) {
               int axxxxx;
               sprhiba axxxxxx;
               for (int var20 = axxxxx = axxx - 1;
                  var20 > a && (axxxxxx = (sprhiba)textList.get(axxxxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() != sprjjba.spr_u203C_;
                  var20 = --axxxxx
               ) {
                  if (axxxxxx.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u201D_) {
                     axx -= axxxxxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  }
               }

               float axxxxxxx = 0.0F;
               float var17;
               if (isCenter) {
                  var17 = (this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axx) / 2.0F;
                  var10000 = a;
               } else {
                  var17 = this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axx;
                  var10000 = a;
               }

               int axxxxxxxx = var10000;

               for (int var22 = axxxxxxxx; var22 < axxx; var22 = ++axxxxxxxx) {
                  sprhiba axxxxxxxxx;
                  if ((axxxxxxxxx = (sprhiba)textList.get(axxxxxxxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_) {
                     axxxxxxxxx.spr_u2026_.spr_u25A0__u253F_/* $VF was: spr■┿ */(axxxxxxxxx.spr_u2026_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + var17);
                  }
               }

               axx = 0.0F;
               a = axxx;
            }

            axx += axxxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            ax = axxxx.spr_u2026_.spr_u3181_();
         }
      }

      sprhiba var14;
      for (int var23 = axxx = textList.size() - 1;
         var23 > a && (var14 = (sprhiba)textList.get(axxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() != sprjjba.spr_u203C_;
         var23 = --axxx
      ) {
         if (var14.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u201D_) {
            axx -= var14.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         }
      }

      float axxxx = 0.0F;
      float var13;
      int var24;
      if (isCenter) {
         var13 = (this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axx) / 2.0F;
         var24 = a;
      } else {
         var13 = this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axx;
         var24 = a;
      }

      int axxxxx = var24;

      for (int var25 = axxxxx; var25 < textList.size(); var25 = ++axxxxx) {
         sprhiba var18;
         if ((var18 = (sprhiba)textList.get(axxxxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_) {
            var18.spr_u2026_.spr_u25A0__u253F_/* $VF was: spr■┿ */(var18.spr_u2026_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + var13);
         }
      }
   }

   private void spr_u2242__u322B__u20E1_/* $VF was: spr≂㈫⃡ */(sprwvn textList) {
      sprsuja a = this.spr_u2031_.spr_u2528__u2502_/* $VF was: spr┨│ */();
      float ax = -Float.MAX_VALUE;

      int axx;
      for (int var10000 = axx = 0; var10000 < textList.size(); var10000 = ++axx) {
         sprhiba axxx;
         sprhiba var20 = axxx = (sprhiba)textList.get(axx);
         float axxxx = this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         if (var20.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u2026_) {
            axxx.spr_u2026_ = new sprgeja(
               this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), a.spr_u3181_(), this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : ax));
            ax = -Float.MAX_VALUE;
         } else if (axxx.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u201D_) {
            if (axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < axxxx) {
               axxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
               axxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxx.spr_u201D_);
               a.spr_u25A0__u253F_/* $VF was: spr■┿ */(a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            } else {
               axxx.spr_u201D_.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(axxxx);
               axxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
               axxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxx.spr_u201D_);
               a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
               a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
               ax = -Float.MAX_VALUE;
            }
         } else if (axxx.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_) {
            sprhiba axxxxx = null;
            sprhiba axxxxxx = null;
            if (axx > 0) {
               axxxxx = (sprhiba)textList.get(axx - 1);
            }

            if (axx + 1 < textList.size()) {
               axxxxxx = (sprhiba)textList.get(axx + 1);
            }

            if (axxxxx != null && axxxxx.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u201D_) {
               if (!(axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() <= axxxx)) {
                  a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                  a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
                  ax = axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  axxxx = this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  if (axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < axxxx) {
                     axxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
                     axxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxx.spr_u201D_);
                     a.spr_u25A0__u253F_/* $VF was: spr■┿ */(a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                  } else if (axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == axxxx) {
                     axxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
                     axxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxx.spr_u201D_);
                     a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                     a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
                     ax = -Float.MAX_VALUE;
                  } else {
                     String[] axxxxxxx = this.spr_u251E__u322B__u20E1_/* $VF was: spr┞㈫⃡ */(axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), axxxx, axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
                     spryiba var19 = new spryiba(this, axxxxxxx[0], axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axxx.spr_u2592__u00A7_/* $VF was: spr▒§ */(), sprjjba.spr_u203C_);
                     var19.spr_u2026_ = new sprgeja(a, new sprphja(axxxx, axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
                     var19.spr_u201D_ = var19.spr_u2026_.spr_u252F__u2013_/* $VF was: spr┯– */();
                     textList.add(axx, var19);
                     axxx.spr_u2511__u00A7_/* $VF was: spr┑§ */(axxxxxxx[1]);
                     axxx.spr_u201D_ = this.spr_u253C__u2122_/* $VF was: spr┼™ */(axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
                     if (ax < axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                        ax = axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                     }

                     a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                     a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
                     ax = -Float.MAX_VALUE;
                  }
               } else {
                  float axxxxxxx = axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  float var22;
                  int var18;
                  var10000 = var18 = axx + 1;

                  while (true) {
                     if (var10000 >= textList.size() || axxxxxx.spr_u2535__u00A7_/* $VF was: spr┵§ */() != sprjjba.spr_u203C_) {
                        var22 = axxxxxxx;
                        break;
                     }

                     if ((axxxxxx = (sprhiba)textList.get(var18)).spr_u2535__u00A7_/* $VF was: spr┵§ */() != sprjjba.spr_u203C_) {
                        var22 = axxxxxxx;
                        break;
                     }

                     if ((axxxxxxx += axxxxxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) > axxxx) {
                        var22 = axxxxxxx;
                        break;
                     }

                     var10000 = ++var18;
                  }

                  if (var22 < axxxx) {
                     for (int var26 = axx; var26 < var18; var26 = axx) {
                        axxxxxx = (sprhiba)textList.get(axx);
                        axxxxxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
                        axxxxxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxxxxx.spr_u201D_);
                        if (ax < axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                           ax = axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                        }

                        float var29 = a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                        axx++;
                        a.spr_u25A0__u253F_/* $VF was: spr■┿ */(var29 + axxxxxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     }

                     axx--;
                  } else if (axxxxxxx != axxxx) {
                     if (axxxx == this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
                        for (int var24 = axx; var24 < var18; var24 = axx) {
                           axxxxxx = (sprhiba)textList.get(axx);
                           sprhiba var25;
                           if ((axxxx -= axxxxxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) < 0.0F) {
                              if (a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
                                 a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                                 a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
                                 ax = -Float.MAX_VALUE;
                                 break;
                              }

                              String[] axxxxxxxx = this.spr_u251E__u322B__u20E1_/* $VF was: spr┞㈫⃡ */(
                                 axxxxxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */()
                              );
                              sprzjba axxxxxxxxx = new sprzjba(
                                 this, axxxxxxxx[0], axxxxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axxxxxx.spr_u2592__u00A7_/* $VF was: spr▒§ */(), sprjjba.spr_u203C_
                              );
                              axxxxxxxxx.spr_u2026_ = new sprgeja(a, new sprphja(axxxx, axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
                              axxxxxxxxx.spr_u201D_ = axxxxxxxxx.spr_u2026_.spr_u252F__u2013_/* $VF was: spr┯– */();
                              textList.add(axx, axxxxxxxxx);
                              axxxxxx.spr_u2511__u00A7_/* $VF was: spr┑§ */(axxxxxxxx[1]);
                              axxxxxx.spr_u201D_ = this.spr_u253C__u2122_/* $VF was: spr┼™ */(axxxxxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), axxxxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
                              if (ax < axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                                 ax = axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                              }

                              a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                              a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
                              ax = -Float.MAX_VALUE;
                              var25 = axxxxxx;
                           } else {
                              var25 = axxxxxx;
                           }

                           var25.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
                           axxxxxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxxxxx.spr_u201D_);
                           if (ax < axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                              ax = axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                           }

                           float var28 = a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                           axx++;
                           a.spr_u25A0__u253F_/* $VF was: spr■┿ */(var28 + axxxxxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        }
                     } else {
                        a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                        float var27 = a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax);
                        axx--;
                        a.spr_u2514__u253F_/* $VF was: spr└┿ */(var27);
                        ax = -Float.MAX_VALUE;
                     }
                  } else {
                     for (int var23 = axx; var23 < var18; var23 = axx) {
                        axxxxxx = (sprhiba)textList.get(axx);
                        axxxxxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
                        axxxxxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxxxxx.spr_u201D_);
                        if (ax < axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                           ax = axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                        }

                        float var10001 = a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                        axx++;
                        a.spr_u25A0__u253F_/* $VF was: spr■┿ */(var10001 + axxxxxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     }

                     axx--;
                     a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                     ax = -Float.MAX_VALUE;
                  }
               }
            } else if (axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < axxxx) {
               axxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
               axxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxx.spr_u201D_);
               if (ax < axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                  ax = axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               }

               a.spr_u25A0__u253F_/* $VF was: spr■┿ */(a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            } else if (axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == axxxx) {
               axxx.spr_u2026_.spr_u2535__u250B_/* $VF was: spr┵┋ */(a);
               axxx.spr_u2026_.spr_u232B__u2509_/* $VF was: spr⌫┉ */(axxx.spr_u201D_);
               if (ax < axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                  ax = axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               }

               a.spr_u25A0__u253F_/* $VF was: spr■┿ */(a.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
               ax = -Float.MAX_VALUE;
            } else {
               String[] axxxxxxx = this.spr_u251E__u322B__u20E1_/* $VF was: spr┞㈫⃡ */(axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), axxxx, axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
               sprwzaa axxxxxxxx = new sprwzaa(this, axxxxxxx[0], axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axxx.spr_u2592__u00A7_/* $VF was: spr▒§ */(), sprjjba.spr_u203C_);
               axxxxxxxx.spr_u2026_ = new sprgeja(a, new sprphja(axxxx, axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
               axxxxxxxx.spr_u201D_ = axxxxxxxx.spr_u2026_.spr_u252F__u2013_/* $VF was: spr┯– */();
               textList.add(axx, axxxxxxxx);
               axxx.spr_u2511__u00A7_/* $VF was: spr┑§ */(axxxxxxx[1]);
               axxx.spr_u201D_ = this.spr_u253C__u2122_/* $VF was: spr┼™ */(axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
               if (ax < axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                  ax = axxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               }

               a.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
               a.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u3181_() + (ax == -Float.MAX_VALUE ? this.spr_u00B6_ : ax));
               ax = -Float.MAX_VALUE;
            }
         }
      }
   }

   private String[] spr_u251E__u322B__u20E1_/* $VF was: spr┞㈫⃡ */(String text, float maxWidth, sprhhp font) {
      if (text != null && text.length() >= 1) {
         String[] var7 = new String[2];
         boolean var10 = true;
         String[] a = var7;
         if (text.length() == 1) {
            var7 = new String[2];
            var10 = true;
            var7[0] = text;
            var7[1] = "";
            return var7;
         }

         int ax;
         for (int var8 = ax = 1; var8 <= text.length(); var8 = ++ax) {
            String axx = text.substring(0, 0 + ax);
            if (this.spr_u253C__u2122_/* $VF was: spr┼™ */(axx, font).spr_u222B__u00AC_/* $VF was: spr∫¬ */() > maxWidth) {
               a[0] = text.substring(0, 0 + (ax - 1));
               a[1] = text.substring(ax - 2 > 0 ? ax - 2 : ax - 1);
               return a;
            }
         }

         return a;
      } else {
         String[] var10000 = new String[2];
         boolean var10002 = true;
         var10000[0] = "";
         var10000[1] = "";
         return var10000;
      }
   }

   private void spr_u2588__u322F__u20E0_/* $VF was: spr█㈯⃠ */(sprwvn textList) {
      int a = 0;
      float ax = Float.MAX_VALUE;
      float axx = -Float.MAX_VALUE;
      float axxx = Float.MAX_VALUE;
      sprhiba axxxx = null;

      int axxxxx;
      for (int var10000 = axxxxx = 0; var10000 < textList.size(); var10000 = ++axxxxx) {
         sprhiba axxxxxx;
         if ((axxxxxx = (sprhiba)textList.get(axxxxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_) {
            if (axxxxxx.spr_u2026_.spr_u3181_() > axxx) {
               if (ax != axx) {
                  sprhhp axxxxxxx;
                  sprhhp var10001 = axxxxxxx = axxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */();
                  float axxxxxxxx = this.spr_u25A7__u322B__u20E1_/* $VF was: spr▧㈫⃡ */(axxxxxxx)
                     * axxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */()
                     / axxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
                  float axxxxxxxxx = this.spr_u25A7__u322B__u20E1_/* $VF was: spr▧㈫⃡ */(axxxxxxx)
                     * axxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u258F__u00AC_/* $VF was: spr▏¬ */()
                     / axxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
                  float axxxxxxxxxx = this.spr_u25A7__u322B__u20E1_/* $VF was: spr▧㈫⃡ */(var10001)
                        * axxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */()
                        / axxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */()
                     - axxxxxxxx
                     - axxxxxxxxx;

                  int axxxxxxxxxxx;
                  for (int var32 = axxxxxxxxxxx = a; var32 < axxxxx; var32 = ++axxxxxxxxxxx) {
                     sprhiba axxxxxxxxxxxx;
                     if ((axxxxxxxxxxxx = (sprhiba)textList.get(axxxxxxxxxxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_ && axxxxxxxxxxxx != axxxx) {
                        sprhhp axxxxxxxxxxxxx = axxxxxxxxxxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */();
                        float axxxxxxxxxxxxxx;
                        float axxxxxxxxxxxxxxx = (axxxxxxxxxxxxxx = this.spr_u25A7__u322B__u20E1_/* $VF was: spr▧㈫⃡ */(axxxxxxxxxxxxx))
                           * axxxxxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u258F__u00AC_/* $VF was: spr▏¬ */()
                           / axxxxxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
                        float axxxxxxxxxxxxxxxx = axxxxxxxxxxxxxx
                           * axxxxxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */()
                           / axxxxxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
                        float axxxxxxxxxxxxxxxxx = axxxxxxxxxxxxxx
                              * axxxxxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */()
                              / axxxxxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */()
                           - axxxxxxxxxxxxxxxx
                           - axxxxxxxxxxxxxxx;
                        axxxxxxxxxxxx.spr_u2026_.spr_u2514__u253F_/* $VF was: spr└┿ */(axxxxxxxxxxxx.spr_u2026_.spr_u3181_() + (axxxxxxxx - axxxxxxxxxxxxxxxx - axxxxxxxxxx) * this.spr_u203C_);
                     }
                  }
               }

               a = axxxxx;
               ax = Float.MAX_VALUE;
               axx = -Float.MAX_VALUE;
            }

            axxx = axxxxxx.spr_u2026_.spr_u3181_();
            if (axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < ax) {
               ax = axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            }

            if (axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > axx) {
               axx = axxxxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               axxxx = axxxxxx;
            }
         }
      }

      if (ax != axx && ax != Float.MAX_VALUE && axx != -Float.MAX_VALUE && axxxx != null) {
         sprhhp axxxxxx = axxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */();
         float var23;
         float axxxxxxx = (var23 = this.spr_u25A7__u322B__u20E1_/* $VF was: spr▧㈫⃡ */(axxxxxx))
            * axxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */()
            / axxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
         float axxxxxxxx = var23
            * axxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u258F__u00AC_/* $VF was: spr▏¬ */()
            / axxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
         float axxxxxxxxx = var23
               * axxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */()
               / axxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */()
            - axxxxxxx
            - axxxxxxxx;

         int var26;
         for (int var33 = var26 = a; var33 < textList.size(); var33 = ++var26) {
            sprhiba var27;
            if ((var27 = (sprhiba)textList.get(var26)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_ && var27 != axxxx) {
               sprhhp axxxxxxxxxx = var27.spr_u250B__u00AC_/* $VF was: spr┋¬ */();
               float var29;
               float axxxxxxxxxxx = (var29 = this.spr_u25A7__u322B__u20E1_/* $VF was: spr▧㈫⃡ */(axxxxxxxxxx))
                  * axxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u258F__u00AC_/* $VF was: spr▏¬ */()
                  / axxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
               float axxxxxxxxxxxx = var29
                  * axxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */()
                  / axxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */();
               float axxxxxxxxxxxxx = var29
                     * axxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */()
                     / axxxxxxxxxx.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */()
                  - axxxxxxxxxxxx
                  - axxxxxxxxxxx;
               var27.spr_u2026_.spr_u2514__u253F_/* $VF was: spr└┿ */(var27.spr_u2026_.spr_u3181_() + (axxxxxxx - axxxxxxxxxxxx - axxxxxxxxx) * this.spr_u203C_);
            }
         }
      }
   }

   private float spr_u25A7__u322B__u20E1_/* $VF was: spr▧㈫⃡ */(sprhhp font) {
      return (int)Math.ceil(this.spr_u201D_.spr_u2501__u00B6_/* $VF was: spr━¶ */().spr_u2592__u2122_/* $VF was: spr▒™ */(font));
   }

   private void spr_u2538__u322F__u20E0_/* $VF was: spr┸㈯⃠ */(sprwvn textList) {
      sprruha a = new sprruha(sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("U#"));

      int ax;
      for (int var10000 = ax = 0; var10000 < textList.size(); var10000 = ++ax) {
         sprhiba axx = (sprhiba)textList.get(ax);
         String[] axxx;
         if ((axxx = a.spr_u2581__u21C6__uFEFF__u2014_/* $VF was: spr▁⇆﻿— */(axx.spr_u2523__u00AC_/* $VF was: spr┣¬ */())).length > 1) {
            sprwvn var27;
            int axxxx;
            var10000 = axxxx = 0;

            while (true) {
               if (var10000 >= axxx.length) {
                  var27 = textList;
                  break;
               }

               if (!"".equals(axxx[axxxx])) {
                  sprhiba axxxxx = new sprfgba(this, axxx[axxxx], axx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axx.spr_u2592__u00A7_/* $VF was: spr▒§ */(), sprjjba.spr_u203C_);
                  textList.add(ax++, axxxxx);
                  var10000 = axxxx;
               } else {
                  if ("".equals(axxx[axxxx]) && axxxx == axxx.length - 1) {
                     var27 = textList;
                     break;
                  }

                  var10000 = axxxx;
               }

               if (var10000 != axxx.length - 1) {
                  sprhiba axxxxx = new sprfbba(this, "", axx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axx.spr_u2592__u00A7_/* $VF was: spr▒§ */(), sprjjba.spr_u2026_);
                  textList.add(ax++, axxxxx);
               }

               var10000 = ++axxxx;
            }

            var27.remove(ax--);
         }
      }

      sprruha axx = new sprruha(sprvtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0015I`Ax\u00164"));

      int var12;
      for (int var28 = var12 = 0; var28 < textList.size(); var28 = ++var12) {
         sprhiba axxx = (sprhiba)textList.get(var12);
         sprawha var16;
         if ((var16 = axx.spr_uFE3C__u06E9__uFEFF__u2014_/* $VF was: spr︼۩﻿— */(axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */())).spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            int axxxx = 0;

            int axxxxx;
            for (var28 = axxxxx = 0; var28 < var16.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var28 = ++axxxxx) {
               if (var16.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() > axxxx) {
                  String axxxxxx = axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */()
                     .substring(axxxx, axxxx + (var16.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() - axxxx));
                  sprhiba axxxxxxx = new sprggba(this, axxxxxx, axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axxx.spr_u2592__u00A7_/* $VF was: spr▒§ */(), sprjjba.spr_u203C_);
                  textList.add(var12++, axxxxxxx);
               }

               sprnkba var20 = new sprnkba(
                  this,
                  var16.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u2540_/* $VF was: spr╀ */(),
                  axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(),
                  axxx.spr_u2592__u00A7_/* $VF was: spr▒§ */(),
                  sprjjba.spr_u201D_
               );
               textList.add(var12, var20);
               var28 = var16.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
               var12++;
               axxxx = var28 + var16.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u2540_/* $VF was: spr╀ */().length();
               if (axxxxx == var16.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1 && axxxx <= axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length() - 1) {
                  String axxxxxx = axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */().substring(axxxx, axxxx + (axxx.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length() - axxxx));
                  sprhiba var21 = new sprleba(this, axxxxxx, axxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axxx.spr_u2592__u00A7_/* $VF was: spr▒§ */(), sprjjba.spr_u203C_);
                  textList.add(var12++, var21);
               }
            }

            textList.remove(var12--);
         }
      }

      sprvjja var13 = new sprvjja();
      int var31 = 0;
      var13.spr_u25CF__u232D__uFEFF__u2014_/* $VF was: spr●⌭﻿— */(2048);

      for (int var15 = 0; var31 < textList.size(); var31 = ++var15) {
         sprhiba var17;
         if ((var17 = (sprhiba)textList.get(var15)).spr_u2535__u00A7_/* $VF was: spr┵§ */() != sprjjba.spr_u2026_) {
            sprphja var22 = this.spr_u253C__u2122_/* $VF was: spr┼™ */(var17.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), var17.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
            var22.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(var22.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u201C_);
            var22.spr_u2581__u2539_/* $VF was: spr▁┹ */(var22.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * this.spr_u203C_);
            var17.spr_u201D_ = var22;
         } else {
            sprphja var23 = this.spr_u253C__u2122_/* $VF was: spr┼™ */(sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f"), var17.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
            var23.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(var23.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u201C_);
            var23.spr_u2581__u2539_/* $VF was: spr▁┹ */(var23.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * this.spr_u203C_);
            var17.spr_u201D_ = var23;
         }
      }
   }

   private void spr_u25CD__u322F__u20E0_/* $VF was: spr◍㈯⃠ */(sprwvn textList, boolean isCenter) {
      float a = -Float.MAX_VALUE;
      float ax = -Float.MAX_VALUE;
      float axx = 0.0F;

      int axxx;
      for (int var10000 = axxx = textList.size() - 1; var10000 >= 0; var10000 = --axxx) {
         sprhiba axxxx;
         if ((axxxx = (sprhiba)textList.get(axxx)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u2026_) {
            if (axxx < textList.size() - 1) {
               if (((sprhiba)textList.get(axxx + 1)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_) {
                  axx += a;
               } else {
                  axx += this.spr_u00B6_;
               }
            }

            a = -Float.MAX_VALUE;
            ax = -Float.MAX_VALUE;
         } else if (axxxx.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_) {
            if (axxxx.spr_u2026_.spr_u3181_() < ax) {
               axx += a;
               a = -Float.MAX_VALUE;
            }

            ax = axxxx.spr_u2026_.spr_u3181_();
            if (axxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > a) {
               a = axxxx.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            }
         } else if (axxxx.spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u201D_) {
         }
      }

      if (a != -Float.MAX_VALUE) {
         axx += a;
      }

      float axxxx;
      sprwvn var13;
      if (isCenter) {
         sprhiba axxxxx = (sprhiba)textList.get(0);
         sprhiba axxxxxx = (sprhiba)textList.get(textList.size() - 1);
         var13 = textList;
         axxxx = (this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axx) / 2.0F;
      } else {
         axxxx = this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axx;
         var13 = textList;
      }

      int var11;
      for (int var14 = var11 = var13.size() - 1; var14 >= 0; var14 = --var11) {
         sprhiba var12;
         if ((var12 = (sprhiba)textList.get(var11)).spr_u2535__u00A7_/* $VF was: spr┵§ */() == sprjjba.spr_u203C_) {
            var12.spr_u2026_.spr_u2514__u253F_/* $VF was: spr└┿ */(var12.spr_u2026_.spr_u3181_() + axxxx);
         }
      }
   }
}
