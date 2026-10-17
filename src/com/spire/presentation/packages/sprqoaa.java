package com.spire.presentation.packages;

import java.awt.geom.NoninvertibleTransformException;
import java.util.Iterator;

public final class sprqoaa {
   private sprgpaa spr_u2042_;
   private static final float spr_u2030_ = 0.25F;
   public sprwpaa spr_uFE3C_;
   public sprwoaa spr_u2023_;
   private sprsqaa spr_u2013_;
   public float spr_uFEFF__u2014_;
   private sprzxaa spr_u00AC_;
   public sprwvn spr_uFE3B_;
   private sprgpaa spr_u203B_;
   private sprsqaa spr_u00A7_ = null;
   public static final float spr_u2046_ = 11520.0F;
   public sprmqja spr_u2122_;
   private spragp spr_u2021_;
   private String[] spr_u2022_;
   public sprfrja spr_u00AE_;
   public sprsuja spr_u00A9_;
   public static sprvjja spr_u2019_ = new sprvjja(sprvjja.spr_u252C__u232D__uFEFF__u2014_/* $VF was: spr┬⌭﻿— */());
   public float spr_u00B6_;
   public sprgyy spr_u201C_;
   private sprafba spr_u2018_;
   private sprgpaa spr_u2020_;
   public static spragp spr_u2026_ = new spragp();
   public float spr_u203C_;
   public boolean spr_u201D_;
   private sprsqaa spr_u2031_ = null;

   public sprgpaa spr_u222E__u3181_/* $VF was: spr∮ㆁ */(sprsqaa sprsqaa, int i, float f, boolean j, String s) {
      int k = j ? 0 : spr_u2013__u3180_/* $VF was: spr–ㆀ */(sprsqaa);
      float f1 = spr_u2158__u25A2_/* $VF was: spr⅘▢ */(sprsqaa) * f * (sprsqaa.spr_u258D__u2513_/* $VF was: spr▍┓ */() == 0 ? 1.0F : 0.7F);
      if (f < 0.0F) {
         f1 = spr_u257C__u3180_/* $VF was: spr╼ㆀ */((short)(-f * 100.0F + 0.5));
      }

      if (f1 < 1.0F) {
         f1 = 1.0F;
      }

      sprgpaa a;
      try {
         if ((a = spr_u2518__u2520_/* $VF was: spr┘┠ */(this.spr_u2509__u25A9_/* $VF was: spr┉▩ */(i), f1, k))
               .spr_u25A2__u00A9_/* $VF was: spr▢© */()
               .toLowerCase()
               .equals(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("?51.=/=:&|!=</r/7.;:"))
            && !this.spr_u2509__u25A9_/* $VF was: spr┉▩ */(i).toLowerCase().equals(spradi.spr_u2156__u201C_/* $VF was: spr⅖“ */(":|4g8f8s#5$t9fwf2g>s"))) {
            a = spr_u2518__u2520_/* $VF was: spr┘┠ */(s, f1, k);
         }
      } catch (Exception exception) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         a = spr_u2518__u2520_/* $VF was: spr┘┠ */("Arial", f1, k);
      }

      return a;
   }

   public sprwvn spr_u257C__u2519_/* $VF was: spr╼┙ */() {
      return this.spr_uFE3B_;
   }

   public sprgpaa spr_u322B__u20E1__u3180_/* $VF was: spr㈫⃡ㆀ */(sprsqaa sprsqaa) {
      if (sprsqaa != this.spr_u00A7_) {
         this.spr_u00A7_ = sprsqaa;
         this.spr_u2042_ = this.spr_u2507__u3180_/* $VF was: spr┇ㆀ */(sprsqaa);
      }

      return this.spr_u2042_;
   }

   public sprgpaa spr_u2507__u3180_/* $VF was: spr┇ㆀ */(sprsqaa sprsqaa) {
      return this.spr_u222E__u3181_/* $VF was: spr∮ㆁ */(sprsqaa, sprsqaa.spr_u253C__u251C_/* $VF was: spr┼├ */(), 1.0F, false, this.spr_u2018_.spr_u2102__u322D__u20DF_/* $VF was: sprℂ㈭⃟ */());
   }

   public float spr_u232E__u2013_/* $VF was: spr⌮– */() {
      if (this.spr_uFE3B_.size() == 0) {
         return 0.0F;
      }

      sprreba sprreba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_uFE3B_.get(this.spr_uFE3B_.size() - 1), sprreba.class);
      return sprreba.spr_u2031_ + sprreba.spr_u2020_;
   }

   public static float spr_u2500__u3180_/* $VF was: spr─ㆀ */(sprgpaa sprgpaa) {
      return sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         * 96.0F
         / 72.0F
         * sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */()
         / sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprgpaa spr_u252D__u3180_/* $VF was: spr┭ㆀ */(sprsqaa sprsqaa, sprrgba sprrgba) {
      switch (spruqaa.spr_u2031_[sprrgba.ordinal()]) {
         case 1:

            return this.spr_u257A__u3180_/* $VF was: spr╺ㆀ */(sprsqaa);
         case 2:
            return this.spr_u2519__u3180_/* $VF was: spr┙ㆀ */(sprsqaa);
         case 3:
         default:
            return this.spr_u322B__u20E1__u3180_/* $VF was: spr㈫⃡ㆀ */(sprsqaa);
      }
   }

   static {
      spr_u2019_.spr_u25CF__u232D__uFEFF__u2014_/* $VF was: spr●⌭﻿— */(spr_u2019_.spr_u25D0__u2514_/* $VF was: spr◐└ */() | 2048);
      spr_u2026_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("= 530r>>=17"), new sprpcba(1, 0));
      spr_u2026_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spradi.spr_u2156__u201C_/* $VF was: spr⅖“ */("1g6{<y>{wr8a?|45:p3|\"x"), new sprpcba(1, 0));
      spr_u2026_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("/&9<?;0"), new sprpcba(1, 0));
   }

   public String spr_u2509__u25A9_/* $VF was: spr┉▩ */(int i) {
      String s = "Arial";
      if (this.spr_u201C_ == null) {
         return s;
      }

      sprqdz a;
      int ax;
      if ((a = this.spr_u201C_.spr_u251A__u2588_/* $VF was: spr┚█ */(i)) != null && (ax = (s = a.spr_u215A__u00A9_/* $VF was: spr⅚© */()).indexOf(40)) >= 0) {
         s = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s.substring(0, 0 + ax));
      }

      return s;
   }

   public sprzxaa spr_u253A__u3180_/* $VF was: spr┺ㆀ */() {
      return this.spr_u00AC_ != null && this.spr_u00AC_.spr_u06E9__u250F_/* $VF was: spr۩┏ */() ? this.spr_u00AC_ : null;
   }

   public static float spr_u257C__u3180_/* $VF was: spr╼ㆀ */(int i) {
      float f = 6.0F;
      return i * f;
   }

   public sprqoaa(
      sprfrja sprfrja,
      sprrraa sprrraa,
      sprwoaa sprwoaa,
      sprgyy sprgyy,
      float f,
      boolean i,
      sprtiba sprtiba,
      sprwpaa sprwpaa,
      sprqbba sprqbba,
      sprmqja sprmqja,
      sprzraa sprzraa
   ) throws Exception {
      this.spr_u2013_ = null;
      this.spr_u2042_ = null;
      this.spr_u2020_ = null;
      this.spr_u203B_ = null;
      this.spr_u2018_ = sprrraa.spr_u252B__u25A0_/* $VF was: spr┫■ */();
      this.spr_u2023_ = sprwoaa;
      if (this.spr_u2023_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0
         && this.spr_u2023_.spr_u2534_/* $VF was: spr┴ */(0).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0
         && this.spr_u2023_.spr_u2534_/* $VF was: spr┴ */(0).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u3028__u3180_() <= 0) {
         this.spr_u2023_.spr_u322B__u20E1__u3181_/* $VF was: spr㈫⃡ㆁ */();
      }

      this.spr_u2022_ = sprwoaa.spr_u2518__u3181_/* $VF was: spr┘ㆁ */();
      this.spr_u201C_ = sprgyy;
      this.spr_u203C_ = f;
      this.spr_u201D_ = (boolean)i;
      sprqoaa sprqoaa;
      if (sprfrja != null) {
         sprqoaa = this;
         this.spr_u00AE_ = sprfrja;
      } else {
         sprqoaa = this;
         this.spr_u00AE_ = sprrraa.spr_u2019_;
      }

      sprqoaa.spr_u00AE_.spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
      this.spr_uFE3C_ = sprwpaa;
      this.spr_u2122_ = sprmqja;
      boolean j;
      sprqbba sprqbbax;
      if (sprtiba != sprtiba.spr_u2021_ && sprtiba != sprtiba.spr_u203C_ && sprtiba != sprtiba.spr_u00B6_ && sprtiba != sprtiba.spr_u201D_ && sprtiba != sprtiba.spr_u2020_) {
         j = false;
         sprqbbax = sprqbba;
      } else {
         j = true;
         sprqbbax = sprqbba;
      }

      if (sprqbbax != null && sprqbba.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         this.spr_u2021_ = new spragp();
         Iterator a;
         Iterator iterator1 = a = sprqbba.iterator();

         while (iterator1.hasNext()) {
            sprzcba ax = (sprzcba)a.next();
            iterator1 = a;
            this.spr_u2021_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(ax.spr_u2578__u2545_/* $VF was: spr╸╅ */(), ax);
         }
      }

      this.spr_u00AE__u3181_/* $VF was: spr®ㆁ */(j);
   }

   public static int spr_u2013__u3180_/* $VF was: spr–ㆀ */(sprsqaa sprsqaa) {
      int i = 0;
      if (sprsqaa.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */()) {
         i |= 1;
      }

      if (sprsqaa.spr_u2550__u25A2_/* $VF was: spr═▢ */()) {
         i |= 2;
      }

      if (sprsqaa.spr_u2517__u25A2_/* $VF was: spr┗▢ */()) {
         i |= 4;
      }

      return i;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u00AE__u3181_/* $VF was: spr®ㆁ */(boolean i) throws Exception {
      if (this.spr_u2023_ != null) {
         sprwvn sprwvn = new sprwvn();
         sprwvn sprwvnx = new sprwvn();

         int a;
         for (int i4 = a = 0; i4 < this.spr_u2023_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i4 = ++a) {
            int k = 0;
            int l = 0;
            boolean i1 = true;
            float f = 0.0F;
            float f1 = 0.0F;
            float f3 = 0.0F;
            float f4 = 0.0F;
            float f6 = 0.0F;
            float f7 = 0.0F;
            float f8 = 0.0F;
            sprjkba sprjkba = this.spr_u2023_.spr_u2534_/* $VF was: spr┴ */(a);
            sprcaba ax;
            spragba axx;
            spragba axxx;
            spragba axxxx;
            spragba axxxxx;
            spragba axxxxxx;
            spragba axxxxxxx = (axxxxxx = axxxxx = axxxx = axxx = axx = spragba.spr_u2526__u322F__u20E0_/* $VF was: spr┦㈯⃠ */(ax = new sprcaba(sprjkba)))
               .spr_u2444__u322F__u20E0_/* $VF was: spr⑄㈯⃠ */();
            float axxxxxxxx = this.spr_u203C_;
            if (!this.spr_u201D_) {
               axxxxxxxx = 11520.0F;
            }

            float axxxxxxxxx;
            float f5;
            float f20; // original method LocalVariableTable slot 28 is float through method end
            label359: {
               axxxxxxxxx = f5 = spr_u322E__u20DE__u3180_/* $VF was: spr㈮⃞ㆀ */(sprjkba);
               if (sprjkba.spr_u252F__u2586_/* $VF was: spr┯▆ */() && sprjkba.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length() > 0) {
                  sprgpaa sprgpaa = this.spr_u2243__u3181_/* $VF was: spr≃ㆁ */(sprjkba);
                  if (sprjkba.spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() == sprjbba.spr_u201D_) {
                     sprhsaa sprhsaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201C_.spr_u2019_, sprrraa.class)
                        .spr_u2512__u3181_/* $VF was: spr┒ㆁ */()
                        .spr_u2534_/* $VF was: spr┴ */(sprjkba.spr_u2156__u3181_/* $VF was: spr⅖ㆁ */());
                     float axxxxxxxxxx = sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 0.9F;
                     axxxxxxxxx = f5 = spr_u25A2__u3180_/* $VF was: spr▢ㆀ */(
                        sprjkba, sprhsaa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprhsaa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * axxxxxxxxxx
                     );
                     f20 = f5;
                     break label359;
                  }

                  new sprsuja(sprjkba.spr_u2511__u258F_/* $VF was: spr┑▏ */(), 0.0F);
                  axxxxxxxxx = f5 = spr_u25A2__u3180_/* $VF was: spr▢ㆀ */(sprjkba, this.spr_u2042__u3180_/* $VF was: spr⁂ㆀ */(this.spr_u2022_[a], sprgpaa).spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               }

               f20 = f5;
            }

            float f16 = f20;
            float f17 = f5;
            sprssaa sprssaa = com.spire.presentation.packages.sprssaa.spr_u2020_;
            spragba spragbaxxxxxx = axx;
            spragba spragbax = axxxxxxx;
            float f11 = 0.0F;
            float f12 = 0.0F;
            int k1 = 0;

            do {
               int l1 = 0;
               spragba spragbaxx = axxx.spr_u2517__u322F__u20E0_/* $VF was: spr┗㈯⃠ */();

               do {
                  if (l != 0) {
                     axxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                     axxxxxx = axxx;
                     axxxx = axxx;
                  }

                  spragba spragbaxxx = axxx;
                  int j2 = 0;
                  float f13 = 0.0F;
                  if (k1 != 0 && spragba.spr_u201D__u322F__u20E0_/* $VF was: spr”㈯⃠ */(spragbaxx, spragbax)) {
                     spragbaxx = spragbax;
                  }

                  sprphja sprphja;
                  if (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(axxx, spragbaxx) && axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() == '\t') {
                     float[] afloat7 = new float[1];
                     boolean flag3 = true;
                     afloat7[0] = f5;
                     float[] afloat2 = afloat7;
                     spr_u215E__u3180_/* $VF was: spr⅞ㆀ */(sprwvnx, sprssaa, spragbaxxxxxx, f17, f16, f11, axxxxxxxx, afloat2);
                     f16 = f5 = afloat7[0];
                     sprssaa[] asprssaa1 = new sprssaa[1];
                     flag3 = true;
                     asprssaa1[0] = sprssaa;
                     sprssaa[] asprssaa = asprssaa1;
                     sprphja = this.spr_u25A9__u3180_/* $VF was: spr▩ㆀ */(axxx, f5, asprssaa);
                     sprssaa = asprssaa[0];
                     sprgpaa sprgpaa = this.spr_u322B__u20E1__u3180_/* $VF was: spr㈫⃡ㆀ */(axxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */());
                     f17 = f5 + sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     if (sprssaa != sprssaa.spr_u2020_) {
                        sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(0.0F);
                     }

                     axxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                     spragbaxxxxxx = axxx;
                     spragbax = axxx.spr_u2444__u322F__u20E0_/* $VF was: spr⑄㈯⃠ */();
                     if (sprssaa == sprssaa.spr_u201D_) {
                        spragba spragbaxxxxxxxxxx = spragbax = axxx;

                        while (
                           spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxxxxxxx, axxx.spr_u2444__u322F__u20E0_/* $VF was: spr⑄㈯⃠ */())
                              && (spragbax.spr_u2516__u2531_/* $VF was: spr┖┱ */() < '0' || spragbax.spr_u2516__u2531_/* $VF was: spr┖┱ */() > '9')
                        ) {
                           spragbaxxxxxxxxxx = spragbax;
                           spragbax.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                        }

                        spragba spragbaxxxxxxxxxxx = spragbax;

                        while (
                           spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxxxxxxxx, axxx.spr_u2444__u322F__u20E0_/* $VF was: spr⑄㈯⃠ */())
                              && (
                                 spragbax.spr_u2516__u2531_/* $VF was: spr┖┱ */() >= '0' && spragbax.spr_u2516__u2531_/* $VF was: spr┖┱ */() <= '9'
                                    || sprtyaa.spr_u222C__u25A4_/* $VF was: spr∬▤ */(spragbax.spr_u2516__u2531_/* $VF was: spr┖┱ */())
                              )
                        ) {
                           spragbaxxxxxxxxxxx = spragbax;
                           spragbax.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                        }

                        if (spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(spragbax, axxx.spr_u2444__u322F__u20E0_/* $VF was: spr⑄㈯⃠ */())) {
                           sprssaa = sprssaa.spr_u201C_;
                        } else {
                           k1 = 1;
                        }
                     }
                  } else {
                     if (!axxx.spr_u2514__u322C__u20DD_/* $VF was: spr└㈬⃝ */() && !axxx.spr_u2328__u322C__u20DD_/* $VF was: spr⌨㈬⃝ */()) {
                        spragba spragbaxxxx = axxx;

                        while (
                           spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxx, spragbaxx)
                              && !sprtyaa.spr_u222C__u25A4_/* $VF was: spr∬▤ */(axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())
                              && axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() != '\n'
                              && axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() != 11
                              && axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() != '\t'
                              && !axxx.spr_u2514__u322C__u20DD_/* $VF was: spr└㈬⃝ */()
                              && !axxx.spr_u2328__u322C__u20DD_/* $VF was: spr⌨㈬⃝ */()
                        ) {
                           spragbaxxxx = axxx;
                           axxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                        }
                     } else {
                        boolean axxxxxxxxxx = sprtyaa.spr_u2526__u25A5_/* $VF was: spr┦▥ */(axxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */().spr_u2522__u3181_/* $VF was: spr┢ㆁ */());
                        axxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                        j2 = 1;
                        if (axxx.spr_u2535__u00A9_/* $VF was: spr┵© */().spr_u258D__u2545_/* $VF was: spr▍╅ */()
                           && axxxxxxxxxx
                           && sprtyaa.spr_u250C__u25A5_/* $VF was: spr┌▥ */(axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())) {
                           axxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                        }
                     }

                     float[] afloat6 = new float[1];
                     boolean flag8 = true;
                     afloat6[0] = f13;
                     float[] afloat1 = afloat6;
                     sprphja = this.spr_u25A0__u3180_/* $VF was: spr■ㆀ */(spragbaxxx, axxx, spragbaxxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */(), afloat1);
                     f13 = afloat1[0];
                  }

                  spragba spragbaxxxx = axxx;
                  f7 = Math.max(f7, f13);
                  f8 = Math.max(f8, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  f6 += sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  l = axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() != '\n' && axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() != 11 ? 0 : 1;
                  boolean j1 = axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() == '\n';
                  int i2 = !spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(axxx, axxxxxxx) && l == 0 ? 0 : 1;
                  boolean flag1 = j2 != 0
                     || i2 != 0
                     || sprtyaa.spr_u222C__u25A4_/* $VF was: spr∬▤ */(axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())
                     || axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() == '\t'
                     || axxx.spr_u2514__u322C__u20DD_/* $VF was: spr└㈬⃝ */()
                     || axxx.spr_u2328__u322C__u20DD_/* $VF was: spr⌨㈬⃝ */();
                  spragba spragbaxxxxxxxxxxx = axxx;

                  while (
                     spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxxxxxxxx, spragbaxx) && sprtyaa.spr_u222C__u25A4_/* $VF was: spr∬▤ */(axxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())
                  ) {
                     spragbaxxxxxxxxxxx = axxx;
                     axxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                  }

                  if (spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(axxx, axxxxxxx)) {
                     i2 = 1;
                  }

                  if (k1 != 0 && spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(axxx, spragbax)) {
                     f11 = f5 + f6;
                     spragbaxx = axxx.spr_u2517__u322F__u20E0_/* $VF was: spr┗㈯⃠ */();
                     k1 = 0;
                  }

                  boolean flag2;
                  label319: {
                     if (f5 + f6 > axxxxxxxx) {
                        l = 0;
                        j1 = false;
                        if (spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(axxxx, axxxxx)) {
                           spragba spragbaxxxxx = this.spr_u2156__u25A2_/* $VF was: spr⅖▢ */(
                              spragbaxxx, spragbaxxxx, axxxxxxxx - f5 - (f6 - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                           );
                           if (spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(axxxx, spragbaxxxxx)) {
                              spragbaxxxxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                           }

                           axxx = spragbaxxxxx;
                           axxxxxx = spragbaxxxxx;
                           axxxxx = spragbaxxxxx;
                           float[] afloat9 = new float[1];
                           boolean flag5 = true;
                           afloat9[0] = f12;
                           float[] afloat5 = afloat9;
                           axxxxxxxxx += f6
                              - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                              + this.spr_u25A0__u3180_/* $VF was: spr■ㆀ */(spragbaxxx, spragbaxxxxx, spragbaxxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */(), afloat5)
                                 .spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                           f12 = afloat5[0];
                           f3 = Math.max(f3, f7);
                           f4 = Math.max(f4, f8);
                           l1 = 1;
                           flag1 = false;
                           f6 = 0.0F;
                           f8 = 0.0F;
                           f7 = 0.0F;
                           flag2 = flag1;
                           break label319;
                        }

                        int i3 = 0;
                        spragba spragbaxxxxx;
                        if (axxx.spr_u2535__u00A9_/* $VF was: spr┵© */().spr_u258D__u2545_/* $VF was: spr▍╅ */()
                           && sprtyaa.spr_u250C__u25A5_/* $VF was: spr┌▥ */((spragbaxxxxx = spragba.spr_u251A__u322C__u20DD_/* $VF was: spr┚㈬⃝ */(axxx, 1)).spr_u2516__u2531_/* $VF was: spr┖┱ */())
                           && !spragbaxxxxx.spr_u2476__u322F__u20E0_/* $VF was: spr⑶㈯⃠ */()) {
                           spragbaxxxxx.spr_u233B__u322C__u20DD_/* $VF was: spr⌻㈬⃝ */();
                           if (spragbaxxxxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() > ' ' && !sprtyaa.spr_u250C__u25A5_/* $VF was: spr┌▥ */(spragbaxxxxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())) {
                              spragbaxxxxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                              float[] afloat8 = new float[1];
                              boolean flag4 = true;
                              afloat8[0] = f12;
                              float[] afloat = afloat8;
                              i3 = f5
                                       + f6
                                       - this.spr_u25A0__u3180_/* $VF was: spr■ㆀ */(spragbaxxxxx, axxx, spragbaxxxxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */(), afloat)
                                          .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    <= axxxxxxxx
                                 ? 1
                                 : 0;
                              f12 = afloat[0];
                              flag1 = true;
                           }
                        }

                        if (i3 == 0) {
                           l1 = 1;
                           axxx = axxxxxx;
                           spragbaxx = axxxxxx.spr_u2517__u322F__u20E0_/* $VF was: spr┗㈯⃠ */();
                           f6 = 0.0F;
                           flag1 = false;
                        }
                     }

                     flag2 = flag1;
                  }

                  if (flag2) {
                     f3 = Math.max(f3, f7);
                     f4 = Math.max(f4, f8);
                     f8 = 0.0F;
                     f7 = 0.0F;
                     float[] afloat10 = new float[1];
                     boolean flag6 = true;
                     afloat10[0] = f12;
                     float[] afloat3 = afloat10;
                     float f18 = f6
                        + this.spr_u25A0__u3180_/* $VF was: spr■ㆀ */(spragbaxxxx, axxx, spragbaxxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */(), afloat3).spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     f12 = afloat3[0];
                     spragba spragbaxxxxxxxxxxxx;
                     if (k != 0 && spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(axxxx, axxxxx) && spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(spragbaxxx, spragbaxxxx)) {
                        spragbaxxxxxxxxxxxx = axxxx = axxx;
                        f5 = 0.0F;
                        axxxxxxxxx = 0.0F;
                        f4 = 0.0F;
                        f3 = 0.0F;
                     } else {
                        if (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxx, spragbaxxxx)) {
                           axxxxxxxxx = f5 + f6;
                        }

                        f5 += f18;
                        spragbaxxxxxxxxxxxx = axxx;
                     }

                     axxxxxx = spragbaxxxxxxxxxxxx;
                     f6 = 0.0F;
                     axxxxx = axxx;
                     if (i2 != 0) {
                        l1 = 1;
                     }
                  }

                  if (l1 != 0) {
                     float[] afloat11 = new float[1];
                     boolean flag7 = true;
                     afloat11[0] = axxxxxxxxx;
                     float[] afloat4 = afloat11;
                     spr_u215E__u3180_/* $VF was: spr⅞ㆀ */(sprwvnx, sprssaa, spragbaxxxxxx, f17, f16, f11, axxxxxxxx, afloat4);
                     float f19 = axxxxxxxxx = afloat4[0];
                     if (this.spr_u201D_) {
                        if (spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(axxxx, axxxxx)
                           && spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(axxxx, axxxxxxx)
                           && sprtyaa.spr_u222C__u25A4_/* $VF was: spr∬▤ */(axxxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())) {
                           axxxxx = spragba.spr_u2510__u322C__u20DD_/* $VF was: spr┐㈬⃝ */(axxxx, 1);
                        }
                     } else {
                        f19 = Math.max(f19, f5);
                     }

                     sprbpaa[] asprbpaa = null;
                     if (sprwvnx.size() > 0) {
                        sprbpaa[] asprbpaa1 = new sprbpaa[sprwvnx.size()];
                        flag7 = true;
                        asprbpaa = asprbpaa1;

                        int axxxxxxxxxx;
                        for (int j3 = axxxxxxxxxx = 0; j3 < sprwvnx.size(); j3 = axxxxxxxxxx) {
                           int j4 = axxxxxxxxxx;
                           sprbpaa sprbpaa = (sprbpaa)sprwvnx.get(axxxxxxxxxx);
                           axxxxxxxxxx++;
                           asprbpaa[j4] = sprbpaa;
                        }
                     }

                     sprwvnx.clear();
                     sprreba sprreba = new sprreba(ax, axxxx, axxxxx, f, f1, f3, f19, f4, asprbpaa, i1);
                     i1 = j1;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprreba);
                     f = 0.0F;
                     f1 = 0.0F;
                     f4 = 0.0F;
                     f3 = 0.0F;
                     axxxxx = axxx;
                     axxxx = axxx;
                     f6 = 0.0F;
                     axxxxxxxxx = f5 = sprjkba.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */();
                     k = this.spr_u201D_ && l == 0 ? 1 : 0;
                     l1 = 0;
                     sprssaa = sprssaa.spr_u2020_;
                     spragbaxxxxxx = axxxx;
                     f17 = 0.0F;
                  }
               } while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(axxx, spragbaxx));
            } while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(axxx, axxxxxxx));
         }

         this.spr_uFE3B_ = sprwvn;
         float f14 = 0.0F;
         this.spr_uFEFF__u2014_ = 0.0F;
         sprjkba sprjkba = null;
         if (sprwvn.size() > 0) {
            sprjkba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(0), sprreba.class).spr_u00A9_;
         }

         int l2;
         for (int k3 = l2 = 0; k3 < sprwvn.size(); k3 = ++l2) {
            sprreba sprreba;
            sprjkba sprjkbax = (sprreba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(l2), sprreba.class)).spr_u00A9_;
            f14 += spr_u2533__u3180_/* $VF was: spr┳ㆀ */(sprjkbax.spr_u251A__u3181_/* $VF was: spr┚ㆁ */(), sprreba.spr_u2018_, 100);
            if (sprjkbax != sprjkba) {
               f14 = f14
                  + spr_u2533__u3180_/* $VF was: spr┳ㆀ */(sprjkbax.spr_u2508__u00AC_/* $VF was: spr┈¬ */(), sprreba.spr_u2018_, 0)
                  + spr_u2533__u3180_/* $VF was: spr┳ㆀ */(
                     sprjkba.spr_u322F__u20E0__u00AC_/* $VF was: spr㈯⃠¬ */(), spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(l2 - 1), sprreba.class).spr_u2018_, 0
                  );
            }

            sprreba.spr_u2020_ = sprreba.spr_u2020_ + 0.1F * sprreba.spr_u2018_;
            sprreba.spr_u2031_ = f14 - sprreba.spr_u2020_;
            sprjkba = sprjkbax;
            if (this.spr_uFEFF__u2014_ < sprreba.spr_u00B6_) {
               this.spr_uFEFF__u2014_ = sprreba.spr_u00B6_;
            }
         }

         this.spr_u00B6_ = i ? this.spr_uFEFF__u2014_ : this.spr_u203C_;

         for (int l3 = l2 = 0; l3 < sprwvn.size(); l3 = l2) {
            sprreba sprrebax;
            sprjkba sprjkbax = (sprrebax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(l2), sprreba.class)).spr_u00A9_;
            float f15 = 0.0F;
            sprqoaa sprqoaa;
            switch (spruqaa.spr_u201D_[sprjkbax.spr_u2526__u00AC_/* $VF was: spr┦¬ */().ordinal()]) {
               case 1:
               case 2:

                  f15 = 0.0F;
                  sprqoaa = this;
                  break;
               case 3:
                  sprqoaa = this;
                  f15 = (this.spr_u00B6_ - sprrebax.spr_u00B6_) / 2.0F;
                  break;
               case 4:
                  f15 = this.spr_u00B6_ - sprrebax.spr_u00B6_;
               default:
                  sprqoaa = this;
            }

            if (sprqoaa.spr_u201D_ && f15 < 0.0F) {
               f15 = 0.0F;
            }

            l2++;
            sprrebax.spr_u00AE_ = f15;
         }

         this.spr_u2538__u3180_/* $VF was: spr┸ㆀ */();
      }
   }

   public void spr_u251D__u3180_/* $VF was: spr┝ㆀ */(sprzxaa sprzxaa) {
      this.spr_u00AC_ = sprzxaa;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public com.spire.presentation.packages.sprphja spr_u25A0__u3180_(com.spire.presentation.packages.spragba arg0, com.spire.presentation.packages.spragba arg1, com.spire.presentation.packages.sprsqaa arg2, float[] arg3) throws java.lang.Exception {
      com.spire.presentation.packages.sprgpaa recoveredValue0 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u322B__u20E1__u3180_((com.spire.presentation.packages.sprsqaa)(arg2));
      com.spire.presentation.packages.sprgpaa recoveredValue1 = recoveredValue0;
      float recoveredValue2 = 0.0F;
      com.spire.presentation.packages.spragba recoveredValue3 = (com.spire.presentation.packages.spragba)(arg0);
      float recoveredValue4 = (float)(recoveredValue2);
      looprecoveredValue5: while (true) {
         java.lang.Object recoveredValue6 = null;
         com.spire.presentation.packages.spragba[] recoveredValue7 = new com.spire.presentation.packages.spragba[1];
         ((java.lang.Object[])(recoveredValue7))[0] = recoveredValue3;
         com.spire.presentation.packages.spragba[] recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprrgba[] recoveredValue9 = new com.spire.presentation.packages.sprrgba[1];
         ((java.lang.Object[])(recoveredValue9))[0] = recoveredValue6;
         com.spire.presentation.packages.sprrgba[] recoveredValue10 = recoveredValue9;
         java.lang.String recoveredValue11 = com.spire.presentation.packages.spragba.spr_u2590__u322C__u20DD_((com.spire.presentation.packages.spragba[])(recoveredValue8), (com.spire.presentation.packages.spragba)(arg1), (com.spire.presentation.packages.sprrgba[])(recoveredValue10), (boolean)(((0 & 1) != 0)));
         java.lang.String recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.spragba recoveredValue13 = recoveredValue8[0];
         com.spire.presentation.packages.spragba recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprrgba recoveredValue15 = recoveredValue10[0];
         com.spire.presentation.packages.sprrgba recoveredValue16 = recoveredValue15;
         int[] recoveredValue17 = com.spire.presentation.packages.spruqaa.spr_u2031_;
         int recoveredValue18 = ((com.spire.presentation.packages.sprrgba)(recoveredValue16)).ordinal();
         int recoveredValue19 = recoveredValue17[recoveredValue18];
         switch ((int)(recoveredValue19)) {
            case 1: {
            com.spire.presentation.packages.sprqoaa recoveredValue20 = (com.spire.presentation.packages.sprqoaa)(this);
            looprecoveredValue21: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprqoaa recoveredValue22 = (com.spire.presentation.packages.sprqoaa)(recoveredValue20);
                  recoveredValue20 = recoveredValue22;
                  continue looprecoveredValue21;
               } else {
                  com.spire.presentation.packages.sprgpaa recoveredValue23 = ((com.spire.presentation.packages.sprqoaa)(recoveredValue20)).spr_u257A__u3180_((com.spire.presentation.packages.sprsqaa)(arg2));
                  com.spire.presentation.packages.sprgpaa recoveredValue24 = recoveredValue23;
                  com.spire.presentation.packages.sprphja recoveredValue25 = recoveredValue20.spr_u2042__u3180_((java.lang.String)(recoveredValue12), (com.spire.presentation.packages.sprgpaa)(recoveredValue24));
                  com.spire.presentation.packages.sprphja recoveredValue26 = recoveredValue25;
                  float recoveredValue27 = ((com.spire.presentation.packages.sprphja)(recoveredValue26)).spr_u222B__u00AC_();
                  float recoveredValue28 = (recoveredValue4 + recoveredValue27);
                  float recoveredValue29 = recoveredValue28;
                  boolean recoveredValue30 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue14), (com.spire.presentation.packages.spragba)(arg1));
                  if ((recoveredValue30 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.spragba recoveredValue31 = (com.spire.presentation.packages.spragba)(recoveredValue14);
                     float recoveredValue32 = (float)(recoveredValue29);
                     recoveredValue3 = recoveredValue31;
                     recoveredValue4 = recoveredValue32;
                     continue looprecoveredValue5;
                  } else {
                     float recoveredValue33 = com.spire.presentation.packages.sprqoaa.spr_u251C__u3180_((com.spire.presentation.packages.sprgpaa)(recoveredValue1));
                     arg3[0] = recoveredValue33;
                     float recoveredValue34 = ((com.spire.presentation.packages.sprgpaa)(recoveredValue1)).spr_u2583__u25A5_();
                     float recoveredValue35 = (recoveredValue34 * 1.600000023841858F);
                     ((com.spire.presentation.packages.sprphja)(recoveredValue26)).spr_u2581__u2539_((float)(recoveredValue35));
                     ((com.spire.presentation.packages.sprphja)(recoveredValue26)).spr_u2339__u00AC_((float)(recoveredValue29));
                     return (com.spire.presentation.packages.sprphja)(recoveredValue26);
                  }
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprgpaa recoveredValue36 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2519__u3180_((com.spire.presentation.packages.sprsqaa)(arg2));
            com.spire.presentation.packages.sprgpaa recoveredValue37 = recoveredValue36;
            com.spire.presentation.packages.sprphja recoveredValue38 = this.spr_u2042__u3180_((java.lang.String)(recoveredValue12), (com.spire.presentation.packages.sprgpaa)(recoveredValue37));
            com.spire.presentation.packages.sprphja recoveredValue39 = recoveredValue38;
            float recoveredValue40 = ((com.spire.presentation.packages.sprphja)(recoveredValue39)).spr_u222B__u00AC_();
            float recoveredValue41 = (recoveredValue4 + recoveredValue40);
            float recoveredValue42 = recoveredValue41;
            boolean recoveredValue43 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue14), (com.spire.presentation.packages.spragba)(arg1));
            if ((recoveredValue43 ? 1 : 0) != 0) {
               com.spire.presentation.packages.spragba recoveredValue44 = (com.spire.presentation.packages.spragba)(recoveredValue14);
               float recoveredValue45 = (float)(recoveredValue42);
               recoveredValue3 = recoveredValue44;
               recoveredValue4 = recoveredValue45;
               continue looprecoveredValue5;
            } else {
               float recoveredValue46 = com.spire.presentation.packages.sprqoaa.spr_u251C__u3180_((com.spire.presentation.packages.sprgpaa)(recoveredValue1));
               arg3[0] = recoveredValue46;
               float recoveredValue47 = ((com.spire.presentation.packages.sprgpaa)(recoveredValue1)).spr_u2583__u25A5_();
               float recoveredValue48 = (recoveredValue47 * 1.600000023841858F);
               ((com.spire.presentation.packages.sprphja)(recoveredValue39)).spr_u2581__u2539_((float)(recoveredValue48));
               ((com.spire.presentation.packages.sprphja)(recoveredValue39)).spr_u2339__u00AC_((float)(recoveredValue42));
               return (com.spire.presentation.packages.sprphja)(recoveredValue39);
            }
            }
            case 3: default: {
            com.spire.presentation.packages.sprgpaa recoveredValue49 = recoveredValue1;
            com.spire.presentation.packages.sprphja recoveredValue50 = this.spr_u2042__u3180_((java.lang.String)(recoveredValue12), (com.spire.presentation.packages.sprgpaa)(recoveredValue49));
            com.spire.presentation.packages.sprphja recoveredValue51 = recoveredValue50;
            float recoveredValue52 = ((com.spire.presentation.packages.sprphja)(recoveredValue51)).spr_u222B__u00AC_();
            float recoveredValue53 = (recoveredValue4 + recoveredValue52);
            float recoveredValue54 = recoveredValue53;
            boolean recoveredValue55 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue14), (com.spire.presentation.packages.spragba)(arg1));
            if ((recoveredValue55 ? 1 : 0) != 0) {
               com.spire.presentation.packages.spragba recoveredValue56 = (com.spire.presentation.packages.spragba)(recoveredValue14);
               float recoveredValue57 = (float)(recoveredValue54);
               recoveredValue3 = recoveredValue56;
               recoveredValue4 = recoveredValue57;
               continue looprecoveredValue5;
            } else {
               float recoveredValue58 = com.spire.presentation.packages.sprqoaa.spr_u251C__u3180_((com.spire.presentation.packages.sprgpaa)(recoveredValue1));
               arg3[0] = recoveredValue58;
               float recoveredValue59 = ((com.spire.presentation.packages.sprgpaa)(recoveredValue1)).spr_u2583__u25A5_();
               float recoveredValue60 = (recoveredValue59 * 1.600000023841858F);
               ((com.spire.presentation.packages.sprphja)(recoveredValue51)).spr_u2581__u2539_((float)(recoveredValue60));
               ((com.spire.presentation.packages.sprphja)(recoveredValue51)).spr_u2339__u00AC_((float)(recoveredValue54));
               return (com.spire.presentation.packages.sprphja)(recoveredValue51);
            }
            }
         }
      }
   }


   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2022__u3180_/* $VF was: spr•ㆀ */(sprdtz sprdtz, sprybba sprybba) throws Exception {
      sprjkba sprjkba = null;
      sprsqaa sprsqaa = null;
      spreoaa spreoaa = null;
      spreoaa spreoaax = null;
      spreoaa spreoaaxx = null;
      int i = 0;
      int j = 0;
      int k = 0;
      int l = Integer.MAX_VALUE;
      int i1 = Integer.MAX_VALUE;
      int j1 = 0;
      sprzcba sprzcba = null;
      int k1 = this.spr_u2021_ != null ? this.spr_u2021_.size() : 0;
      if (k1 > 0) {
         i1 = ((sprzcba)this.spr_u2021_.spr_u253C__u250D_/* $VF was: spr┼┍ */(0)).spr_u2578__u2545_/* $VF was: spr╸╅ */();
      }

      int l1 = sprybba == null ? 1 : 0;
      int i2 = l1;
      sprmqja sprmqja = com.spire.presentation.packages.sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(0, 153, 153);
      sprvzaa a;
      if (this.spr_u257C__u2519_/* $VF was: spr╼┙ */().size() > 0
         && (a = ((sprreba)this.spr_u257C__u2519_/* $VF was: spr╼┙ */().get(0)).spr_u00A9_.spr_u25A9__u2595_/* $VF was: spr▩▕ */().spr_u251D__u00AE_/* $VF was: spr┝® */()) != null) {
         sprmqja = a.spr_u2513__u322D__u20DF_/* $VF was: spr┓㈭⃟ */(6);
      }

      sprddba sprddba = new sprddba();

      int ax;
      for (int k4 = ax = 0; k4 < this.spr_u257C__u2519_/* $VF was: spr╼┙ */().size(); k4 = ax) {
         sprreba sprreba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u257C__u2519_/* $VF was: spr╼┙ */().get(ax), sprreba.class);
         int k2 = ax != this.spr_u257C__u2519_/* $VF was: spr╼┙ */().size() - 1 && sprreba.spr_u00A9_ == ((sprreba)this.spr_u257C__u2519_/* $VF was: spr╼┙ */().get(ax + 1)).spr_u00A9_ ? 0 : 1;
         sprjkba axx = sprreba.spr_u00A9_;
         int l2 = sprreba.spr_u00A9_.spr_u201D_ > 0 ? 1 : 0;
         spragba axxx = sprreba.spr_u201C_;
         spragba spragbax = sprreba.spr_u2019_;
         spragba spragbax__local747_18 = new spragba(sprreba.spr_u2026_, 0, 0);
         spragba spragbaxx = axxx;

         try {
            if (axx == sprjkba && spragba.spr_u251A__u322C__u20DD_/* $VF was: spr┚㈬⃝ */(spragbaxx, 1).spr_u2516__u2531_/* $VF was: spr┖┱ */() == 11) {
               sprdtz.spr_u257E__u25A0_/* $VF was: spr╾■ */();
            }
         } catch (IndexOutOfBoundsException indexoutofboundsexception) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(indexoutofboundsexception);
         }

         float f = axx.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */();
         if (sprjkba != axx) {
            if (sprjkba != null) {
               sprdtz.spr_u2103__u25A0_/* $VF was: spr℃■ */();
            }

            for (sprqoaa sprqoaa = this; sprqoaa.spr_u2023_.spr_u2534_/* $VF was: spr┴ */(i) != axx; i++) {
               Iterator axxxx;
               for (Iterator iterator1 = axxxx = this.spr_u2023_.spr_u2534_/* $VF was: spr┴ */(i).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().iterator();
                  iterator1.hasNext();
                  iterator1 = axxxx
               ) {
                  sprsqaa sprsqaax = (sprsqaa)axxxx.next();
                  j1 += sprsqaax.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length();
               }

               j1++;
               sprqoaa = this;
            }
         }

         if (sprreba.spr_u201D_) {
            f = spr_u322E__u20DE__u3180_/* $VF was: spr㈮⃞ㆀ */(axx);
            if (axx.spr_u252F__u2586_/* $VF was: spr┯▆ */() && !spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(sprreba.spr_u201C_, sprreba.spr_u2019_)) {
               sprsqaa sprsqaax = spragbaxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */();
               if (axx.spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() == sprjbba.spr_u201D_) {
                  try {
                     sprhsaa sprhsaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201C_.spr_u2019_, sprrraa.class)
                        .spr_u2512__u3181_/* $VF was: spr┒ㆁ */()
                        .spr_u2534_/* $VF was: spr┴ */(axx.spr_u2156__u3181_/* $VF was: spr⅖ㆁ */());
                     float f1 = axx.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */() < 0
                        ? spr_u257C__u3180_/* $VF was: spr╼ㆀ */(-axx.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */())
                        : spr_u257C__u3180_/* $VF was: spr╼ㆀ */(sprsqaax.spr_u3028__u3180_()) * axx.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */() / 100.0F;
                     float f2 = sprhsaa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprhsaa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f1;
                     if (l1 != 0) {
                        float f3 = l2 != 0 ? sprreba.spr_u00AE_ + sprreba.spr_u00B6_ - spr_u253E__u3180_/* $VF was: spr┾ㆀ */(axx) - f2 : sprreba.spr_u00AE_ + spr_u253E__u3180_/* $VF was: spr┾ㆀ */(axx);
                        sprdtz.spr_u224B__u25A1_/* $VF was: spr≋□ */(sprhsaa, new sprgeja(f3, sprreba.spr_u2031_ - f1, f2, f1), null);
                     }

                     f = spr_u25A2__u3180_/* $VF was: spr▢ㆀ */(axx, f2);
                  } catch (Exception exception) {
                     if (!(exception instanceof NullPointerException) && !(exception instanceof IndexOutOfBoundsException)) {
                        throw exception;
                     }

                     spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
                  }
               } else {
                  spreoaa spreoaaxxx;
                  sprjkba sprjkbaxx;
                  if (axx.spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() == sprjbba.spr_u2020_) {
                     spreoaaxxx = new spreoaa(this.spr_u2018_, sprsqaax, this.spr_u201C_);
                     sprjkbaxx = axx;
                     spreoaaxxx.spr_u2509__u3180_/* $VF was: spr┉ㆀ */(false);
                  } else {
                     (spreoaaxxx = new spreoaa(this.spr_u2018_))
                        .spr_u2553__u250E_/* $VF was: spr╓┎ */(
                           this.spr_u2509__u25A9_/* $VF was: spr┉▩ */(
                              axx.spr_u252E__u3181_/* $VF was: spr┮ㆁ */() ? axx.spr_u215A__u3181_/* $VF was: spr⅚ㆁ */() : sprsqaax.spr_u253C__u251C_/* $VF was: spr┼├ */()
                           )
                        );
                     spreoaaxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */(sprsqaax.spr_u3028__u3180_());
                     if (i2 != 0) {
                        spreoaaxxx.spr_u250B__u3180_/* $VF was: spr┋ㆀ */(sprsqaax.spr_u258A__u25A2_/* $VF was: spr▊▢ */());
                        spreoaaxxx.spr_u2449__u3180_/* $VF was: spr⑉ㆀ */(sprsqaax.spr_u2542__u3180_/* $VF was: spr╂ㆀ */());
                     }

                     sprjkbaxx = axx;
                  }

                  sprybba sprybbax;
                  if (sprjkbaxx.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */() > 0) {
                     spreoaaxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)((float)spreoaaxxx.spr_u3028__u3180_() * axx.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */() / 100.0F + 0.5F));
                     sprybbax = sprybba;
                  } else {
                     spreoaaxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)(-axx.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */()));
                     sprybbax = sprybba;
                  }

                  sprqoaa sprqoaax;
                  if (sprybbax != null) {
                     sprqoaax = this;
                     spreoaaxxx.spr_u222F__u3180_/* $VF was: spr∯ㆀ */(sprybba);
                  } else {
                     spreoaaxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(axx.spr_u2532__u2586_/* $VF was: spr┲▆ */());
                     sprqoaax = this;
                  }

                  String s1 = sprqoaax.spr_u2022_[j];
                  if (l2 != 0) {
                     String[] astring1 = new String[1];
                     boolean flag3 = true;
                     astring1[0] = s1;
                     String[] astring = astring1;
                     sprtyaa.spr_u25CF__u25A5_/* $VF was: spr●▥ */(astring);
                     s1 = astring[0];
                  }

                  sprphja sprphja = this.spr_u2042__u3180_/* $VF was: spr⁂ㆀ */(s1, spreoaaxxx.spr_u2517__u3180_/* $VF was: spr┗ㆀ */());
                  f = spr_u25A2__u3180_/* $VF was: spr▢ㆀ */(axx, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                  float f8 = sprreba.spr_u00AE_ + spr_u253E__u3180_/* $VF was: spr┾ㆀ */(axx);
                  if (l2 != 0) {
                     f8 = sprreba.spr_u00AE_ + sprreba.spr_u00B6_ - (f8 - sprreba.spr_u00AE_) - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  }

                  this.spr_u2514__u3180_/* $VF was: spr└ㆀ */(
                     sprdtz, s1, new sprgeja(f8, sprreba.spr_u2031_, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), spreoaaxxx
                  );
               }
            }

            j++;
         }

         spragba spragbaxxx = sprreba.spr_u2019_;
         float f5 = 0.0F;
         float f6 = 0.0F;
         if (axx.spr_u2526__u00AC_/* $VF was: spr┦¬ */() == sprroaa.spr_u2026_ && k2 == 0) {
            spragbaxxx = spragbaxx;
            spragba spragbaxxxx = spragbaxx;

            while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxx, sprreba.spr_u2019_)) {
               int c0 = spragbaxxxx.spr_u2516__u2531_/* $VF was: spr┖┱ */();
               spragbaxxxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
               if (c0 == '\t') {
                  spragbaxxx = spragbaxxxx;
               }
            }

            spragbaxxxx = spragbaxxx;
            int l3 = 0;
            int i3 = 0;
            spragba spragbaxxxxxx = spragbaxxxx;

            while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxxx, sprreba.spr_u2019_)) {
               if (sprtyaa.spr_u222C__u25A4_/* $VF was: spr∬▤ */(spragbaxxxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())) {
                  sprsqaa sprsqaax = spragbaxxxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */();
                  l3++;
                  i3 += sprsqaax.spr_u3028__u3180_();
               }

               spragbaxxxxxx = spragbaxxxx;
               spragbaxxxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
            }

            if (l3 > 0) {
               f5 = (this.spr_u00B6_ - (sprreba.spr_u00B6_ + sprreba.spr_u00AE_)) * 0.75F / l3;
               f6 = (this.spr_u00B6_ - (sprreba.spr_u00B6_ + sprreba.spr_u00AE_)) * 0.25F / i3;
            }
         }

         float f7 = sprreba.spr_u00AE_;

         while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxx, spragbax__local747_18)) {
            spragba spragbaxxxx;
            if (spragba.spr_u201D__u322F__u20E0_/* $VF was: spr”㈯⃠ */(spragbaxxxx = spragbaxx.spr_u2517__u322F__u20E0_/* $VF was: spr┗㈯⃠ */(), spragbax__local747_18)) {
               spragbaxxxx = spragbax__local747_18;
            }

            int i4 = spragba.spr_u2579__u322C__u20DD_/* $VF was: spr╹㈬⃝ */(spragbaxxxx, spragbax__local747_18) + j1;
            if (sprzcba != null && l < i4) {
               spragbaxxxx.spr_u2557__u322C__u20DD_/* $VF was: spr╗㈬⃝ */(i4 - l);
               i4 = l;
            }

            if (k < k1 && i1 < i4) {
               spragbaxxxx.spr_u2557__u322C__u20DD_/* $VF was: spr╗㈬⃝ */(i4 - i1);
               i4 = i1;
            }

            spragba spragbaxxxxx = spragbaxx;
            sprsqaa axxxx = spragbaxx.spr_u25D0__u322C__u20DD_/* $VF was: spr◐㈬⃝ */();

            while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxx, spragbaxxxx) && spragbaxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() == '\t') {
               spragbaxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
               sprssaa sprssaa = null;
               sprssaa[] asprssaa1 = new sprssaa[1];
               boolean flag1 = true;
               asprssaa1[0] = sprssaa;
               sprssaa[] asprssaa = asprssaa1;
               sprphja sprphja = this.spr_u25A9__u3180_/* $VF was: spr▩ㆀ */(spragbaxx, f, asprssaa);
               if ((sprssaa = asprssaa[0]) != sprssaa.spr_u2020_ && sprreba.spr_u203C_ != null) {
                  int axxxxx;
                  k4 = axxxxx = 0;

                  while (k4 < sprreba.spr_u203C_.length && spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(sprreba.spr_u203C_[axxxxx].spr_u201D_, spragbaxx)) {
                     k4 = ++axxxxx;
                  }

                  if (axxxxx < sprreba.spr_u203C_.length && spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(sprreba.spr_u203C_[axxxxx].spr_u201D_, spragbaxx)) {
                     spragbaxxxxx = spragbaxx;
                     f = sprreba.spr_u203C_[axxxxx].spr_u2031_;
                     continue;
                  }
               }

               f += sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               spragbaxxxxx = spragbaxx;
            }

            spragba spragbaxxxxxxx = spragbaxx;
            boolean flag;
            spragba spragbaxxxxxxxx;
            if (flag = spragba.spr_u215E__u322C__u20DD_/* $VF was: spr⅞㈬⃝ */(spragbaxx, spragbaxxx)) {
               spragbaxxxxxxxx = spragbaxxxx;
            } else {
               spragba spragbaxxxxxxxxx = spragbaxxxxxxx;

               while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxxxxxx, spragbaxxxx) && spragbaxxxxxxx.spr_u2516__u2531_/* $VF was: spr┖┱ */() != '\t') {
                  spragbaxxxxxxxxx = spragbaxxxxxxx;
                  spragbaxxxxxxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
               }

               spragbaxxxxxxxx = spragbaxxxxxxx;
            }

            spragbaxxxx = spragbaxxxxxxxx;
            spragba spragbaxxxxxx = spragbaxxxx;
            if (flag) {
               spragbaxxxxxx = spragbaxx;
            }

            do {
               sprrgba sprrgba = null;
               if (spragba.spr_u2536__u322C__u20DD_/* $VF was: spr┶㈬⃝ */(spragbaxxxxxx, spragbaxx)) {
                  spragba spragbaxxxxxxxxxx = spragbaxxxxxx;

                  while (
                     spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxxxxxxx, spragbaxxxx)
                        && !sprtyaa.spr_u222C__u25A4_/* $VF was: spr∬▤ */(spragbaxxxxxx.spr_u2516__u2531_/* $VF was: spr┖┱ */())
                  ) {
                     spragbaxxxxxxxxxx = spragbaxxxxxx;
                     spragbaxxxxxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                  }

                  if (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxxxxxx, spragbaxxxx)) {
                     spragbaxxxxxx.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
                  }
               }

               int k3 = !spragbaxx.spr_u2122__u322C__u20DD_/* $VF was: spr™㈬⃝ */() && !spragbaxx.spr_u25CF__u322C__u20DD_/* $VF was: spr●㈬⃝ */() ? 0 : 1;
               spragba[] aspragba1 = new spragba[1];
               boolean flag2 = true;
               aspragba1[0] = spragbaxx;
               spragba[] aspragba = aspragba1;
               sprrgba[] asprrgba1 = new sprrgba[1];
               flag2 = true;
               asprrgba1[0] = sprrgba;
               sprrgba[] asprrgba = asprrgba1;
               String axxxxx = spragba.spr_u2590__u322C__u20DD_/* $VF was: spr▐㈬⃝ */(aspragba, spragbaxxxxxx, asprrgba, true);
               spragbaxx = aspragba[0];
               sprrgba = asprrgba[0];
               if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(axxxx, sprsqaa)) {
                  (spreoaa = new spreoaa(this.spr_u2018_, axxxx, this.spr_u201C_)).spr_u2595__u3180_/* $VF was: spr▕ㆀ */(this.spr_u2122_);
                  (spreoaax = new spreoaa(this.spr_u2018_, axxxx, this.spr_u201C_, sprrgba.spr_u2018_)).spr_u2595__u3180_/* $VF was: spr▕ㆀ */(this.spr_u2122_);
                  spreoaaxx = new spreoaa(this.spr_u2018_, axxxx, this.spr_u201C_, sprrgba.spr_u203C_);
                  spreoaaxx.spr_u2595__u3180_/* $VF was: spr▕ㆀ */(this.spr_u2122_);
                  sprsqaa = axxxx;
               }

               spreoaa spreoaaxxx;
               switch (spruqaa.spr_u2031_[sprrgba.ordinal()]) {
                  case 1:

                     spreoaaxxx = spreoaax;
                     break;
                  case 2:
                     spreoaaxxx = spreoaaxx;
                     break;
                  default:
                     spreoaaxxx = spreoaa;
               }

               sprsuja sprsuja = new sprsuja(f7 + f, sprreba.spr_u2031_);
               if (sprzcba != null) {
                  spreoaaxxx = (spreoaa)spreoaaxxx.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
                  spreoaaxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja);
                  spreoaaxxx.spr_u2509__u3180_/* $VF was: spr┉ㆀ */(true);
               }

               if (sprybba != null) {
                  spreoaaxxx.spr_u222F__u3180_/* $VF was: spr∯ㆀ */(sprybba);
                  spreoaaxxx.spr_u250B__u3180_/* $VF was: spr┋ㆀ */(false);
                  spreoaaxxx.spr_u2449__u3180_/* $VF was: spr⑉ㆀ */(false);
               }

               sprphja sprphja = this.spr_u2042__u3180_/* $VF was: spr⁂ㆀ */(axxxxx, spreoaaxxx.spr_u2517__u3180_/* $VF was: spr┗ㆀ */());
               if (l2 != 0) {
                  float f4 = sprreba.spr_u00AE_ + sprreba.spr_u00B6_ - (sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprreba.spr_u00AE_) - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  sprsuja = new sprsuja(f4, sprsuja.spr_u3181_());
               }

               float f9;
               label372: {
                  if (l2 != k3) {
                     if (!spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(spragbaxx, spragbax__local747_18) || !" ".equals(axxxxx)) {
                        sprddba.spr_u251E__u322C__u20DD_/* $VF was: spr┞㈬⃝ */(new sprmhba(axxxxx, new sprgeja(sprsuja, sprphja), spreoaaxxx));
                        f9 = f;
                        break label372;
                     }
                  } else {
                     if (sprddba.spr_u253B__u322C__u20DD_/* $VF was: spr┻㈬⃝ */()) {
                        sprddba.spr_u257B__u322C__u20DD_/* $VF was: spr╻㈬⃝ */(sprdtz, this, l2 != 0);
                     }

                     this.spr_u2514__u3180_/* $VF was: spr└ㆀ */(sprdtz, axxxxx, new sprgeja(sprsuja, sprphja), spreoaaxxx);
                  }

                  f9 = f;
               }

               f = f9 + sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               if (spragba.spr_u25A0__u322C__u20DD_/* $VF was: spr■㈬⃝ */(spragbaxx, spragbaxxxxxx) && spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxx, spragbaxxxx)) {
                  f += f5 + f6 * axxxx.spr_u3028__u3180_();
               }
            } while (spragba.spr_u2247__u322F__u20E0_/* $VF was: spr≇㈯⃠ */(spragbaxx, spragbaxxxx));

            if (sprzcba != null && l == i4) {
               sprzcba = null;
               sprdtz.spr_u251E__u25A1_/* $VF was: spr┞□ */();
            }

            if (k < k1 && i1 == i4) {
               sprzcba = (sprzcba)this.spr_u2021_.spr_u253C__u250D_/* $VF was: spr┼┍ */(k);
               int j4 = sprzcba.spr_u2503__uFE34_/* $VF was: spr┃︴ */();
               k++;
               l = j4;
               sprdtz.spr_u2585__u25A0_/* $VF was: spr▅■ */(sprzcba);
               if (k < k1) {
                  i1 = ((sprzcba)this.spr_u2021_.spr_u253C__u250D_/* $VF was: spr┼┍ */(k)).spr_u2578__u2545_/* $VF was: spr╸╅ */();
               } else {
                  i1 = Integer.MAX_VALUE;
               }
            }
         }

         if (sprddba.spr_u253B__u322C__u20DD_/* $VF was: spr┻㈬⃝ */()) {
            sprddba.spr_u257B__u322C__u20DD_/* $VF was: spr╻㈬⃝ */(sprdtz, this, l2 != 0);
         }

         ax++;
         sprjkba = axx;
      }

      this.spr_u2538__u3180_/* $VF was: spr┸ㆀ */();
   }

   public sprsuja spr_u233A__u3180_/* $VF was: spr⌺ㆀ */() throws NoninvertibleTransformException {
      if (Math.abs(this.spr_u00A9_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) + Math.abs(this.spr_u00A9_.spr_u3181_()) < 1.0E-5) {
         sprfqja a = this.spr_u00AE_.spr_u203B__u2122_/* $VF was: spr※™ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         a.spr_u233A_/* $VF was: spr⌺ */();
         sprsuja[] asprsuja1 = new sprsuja[1];
         boolean flag = true;
         boolean flag1 = false;
         asprsuja1[0] = new sprsuja(1.0F, 1.0F);
         sprsuja[] ax = asprsuja1;
         a.spr_u250A__u233C__uFEFF__u2014_/* $VF was: spr┊⌼﻿— */(ax);
         double axx = Math.sqrt(ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax[0].spr_u3181_() * ax[0].spr_u3181_());
         this.spr_u00A9_ = new sprsuja((float)(ax[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / axx), (float)(ax[0].spr_u3181_() / axx));
      }

      return this.spr_u00A9_;
   }

   public static float spr_u322E__u20DE__u3180_/* $VF was: spr㈮⃞ㆀ */(sprjkba sprjkba) {
      return sprjkba.spr_u252F__u2586_/* $VF was: spr┯▆ */() && sprjkba.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length() > 0
         ? sprrgga.spr_u2556__u2042__uFEFF__u2014_/* $VF was: spr╖⁂﻿— */(sprjkba.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */(), sprjkba.spr_u2511__u258F_/* $VF was: spr┑▏ */())
         : sprjkba.spr_u2511__u258F_/* $VF was: spr┑▏ */();
   }

   public float spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */() {
      return this.spr_uFEFF__u2014_;
   }

   public static float spr_u251C__u3180_/* $VF was: spr├ㆀ */(sprgpaa sprgpaa) {
      return sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         * 96.0F
         / 72.0F
         * sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u258F__u00AC_/* $VF was: spr▏¬ */()
         / sprgpaa.spr_u201C__u25A4_/* $VF was: spr“▤ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */()
         / 2.0F;
   }

   public void spr_u222B__u3181_/* $VF was: spr∫ㆁ */(sprfrja sprfrja, String s, sprgpaa sprgpaa, sprmqja sprmqja, float f, float f1) throws NoninvertibleTransformException {
      sprpgja sprpgja = new sprpgja(sprmqja);
      sprpgja sprpgjax = new sprpgja(
         sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
            sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */(),
            (int)(sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() * 0.6 + 0.5),
            (int)(sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() * 0.6 + 0.5),
            (int)(sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() * 0.6 + 0.5)
         )
      );
      sprpgja sprpgjaxx = new sprpgja(
         sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
            sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */(),
            255 - (int)((255 - sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */()) * 0.6 + 0.5),
            255 - (int)((255 - sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */()) * 0.6 + 0.5),
            255 - (int)((255 - sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()) * 0.6 + 0.5)
         )
      );
      this.spr_u2020__u3180_/* $VF was: spr†ㆀ */(
         sprfrja,
         s,
         new sprgeja(
            f - this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 60.0F,
            f1 - this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u3181_() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 60.0F,
            0.0F,
            0.0F
         ),
         sprgpaa,
         sprpgjaxx
      );
      this.spr_u2020__u3180_/* $VF was: spr†ㆀ */(
         sprfrja,
         s,
         new sprgeja(
            f + this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 60.0F,
            f1 + this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u3181_() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 60.0F,
            0.0F,
            0.0F
         ),
         sprgpaa,
         sprpgjax
      );
      this.spr_u2020__u3180_/* $VF was: spr†ㆀ */(
         sprfrja,
         s,
         new sprgeja(
            f + this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 60.0F,
            f1 + this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u3181_() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 60.0F,
            0.0F,
            0.0F
         ),
         sprgpaa,
         sprpgja
      );
      sprpgja.dispose();
      sprpgjax.dispose();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u2514__u3180_/* $VF was: spr└ㆀ */(sprdtz sprdtz, String s, sprgeja sprgeja, spreoaa spreoaa) {
      sprqoaa sprqoaa;
      label27: {
         label26:
         if (this.spr_u253A__u3180_/* $VF was: spr┺ㆀ */() != null) {
            float a = this.spr_u253A__u3180_/* $VF was: spr┺ㆀ */().spr_u2022__u3181_/* $VF was: spr•ㆁ */() / 1587.5F;
            float f1 = this.spr_u253A__u3180_/* $VF was: spr┺ㆀ */().spr_u2013__u3181_/* $VF was: spr–ㆁ */() / 1587.5F;
            sprgeja sprgejax = new sprgeja(
               sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a, sprgeja.spr_u3181_() + f1, sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            spreoaa ax;
            (ax = (spreoaa)spreoaa.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u257F__u00A7_/* $VF was: spr╿§ */(this.spr_u253A__u3180_/* $VF was: spr┺ㆀ */().spr_uFE34__u258A_/* $VF was: spr︴▊ */());

            try {
               this.spr_u2328__u3180_/* $VF was: spr⌨ㆀ */(sprdtz, s, sprgejax, ax);
            } catch (Exception exception2) {
               exception2.printStackTrace();
               break label26;
            }

            sprqoaa = this;
            break label27;
         }

         try {
            sprqoaa = this;
         } catch (Exception exception1) {
            exception1.printStackTrace();
            return;
         }
      }

      try {
         sprqoaa.spr_u2328__u3180_/* $VF was: spr⌨ㆀ */(sprdtz, s, sprgeja, spreoaa);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void spr_u2154__u3180_(com.spire.presentation.packages.sprfrja arg0, com.spire.presentation.packages.sprpgja arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprsuja recoveredValue1 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
      ((com.spire.presentation.packages.sprqoaa)(this)).spr_u00A9_ = recoveredValue1;
      java.lang.Object recoveredValue2 = null;
      int recoveredValue3 = 0;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 2147483647;
      int recoveredValue7 = 2147483647;
      int recoveredValue8 = 0;
      java.lang.Object recoveredValue9 = null;
      com.spire.presentation.packages.spragp recoveredValue10 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2021_;
      int recoveredValue16;
      joinrecoveredValue11: {
if (recoveredValue10 == null) {
         recoveredValue16 = (int)(0);
         break joinrecoveredValue11;
      } else {
         com.spire.presentation.packages.spragp recoveredValue13 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2021_;
         int recoveredValue14 = ((com.spire.presentation.packages.spragp)(recoveredValue13)).size();
         recoveredValue16 = (int)(recoveredValue14);
         break joinrecoveredValue11;
      }
      }
      int recoveredValue17 = recoveredValue16;
      int recoveredValue26;
      joinrecoveredValue18: {
if (recoveredValue17 <= 0) {
         recoveredValue26 = (int)(recoveredValue7);
         break joinrecoveredValue18;
      } else {
         com.spire.presentation.packages.spragp recoveredValue20 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2021_;
         java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.spragp)(recoveredValue20)).spr_u253C__u250D_((int)(0));
         com.spire.presentation.packages.sprzcba recoveredValue22 = (com.spire.presentation.packages.sprzcba)((java.lang.Object)(recoveredValue21));
         int recoveredValue23 = ((com.spire.presentation.packages.sprzcba)(recoveredValue22)).spr_u2578__u2545_();
         int recoveredValue24 = recoveredValue23;
         recoveredValue26 = (int)(recoveredValue24);
         break joinrecoveredValue18;
      }
      }
      int recoveredValue30;
      joinrecoveredValue27: {
if (arg1 != null) {
         recoveredValue30 = (int)(0);
         break joinrecoveredValue27;
      } else {
         recoveredValue30 = (int)(1);
         break joinrecoveredValue27;
      }
      }
      int recoveredValue31 = recoveredValue30;
      java.lang.Object recoveredValue32 = null;
      com.spire.presentation.packages.sprpgja recoveredValue55;
      joinrecoveredValue33: {
if (arg1 == null) {
         com.spire.presentation.packages.sprwvn recoveredValue34 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u257C__u2519_();
         int recoveredValue35 = ((com.spire.presentation.packages.sprwvn)(recoveredValue34)).size();
         if (recoveredValue35 <= 0) {
            recoveredValue55 = (com.spire.presentation.packages.sprpgja)((com.spire.presentation.packages.sprpgja)(recoveredValue32));
            break joinrecoveredValue33;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue37 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u257C__u2519_();
            java.lang.Object recoveredValue38 = ((com.spire.presentation.packages.sprwvn)(recoveredValue37)).get((int)(0));
            com.spire.presentation.packages.sprreba recoveredValue39 = (com.spire.presentation.packages.sprreba)((java.lang.Object)(recoveredValue38));
            com.spire.presentation.packages.sprjkba recoveredValue40 = ((com.spire.presentation.packages.sprreba)(recoveredValue39)).spr_u00A9_;
            com.spire.presentation.packages.sprdga recoveredValue41 = ((com.spire.presentation.packages.sprjkba)(recoveredValue40)).spr_u25A9__u2595_();
            com.spire.presentation.packages.sprvzaa recoveredValue42 = ((com.spire.presentation.packages.sprdga)(recoveredValue41)).spr_u251D__u00AE_();
            com.spire.presentation.packages.sprvzaa recoveredValue43 = recoveredValue42;
            if (recoveredValue42 == null) {
               com.spire.presentation.packages.sprpgja recoveredValue46 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((com.spire.presentation.packages.sprmqja.spr_u2581__u2528_((int)(0), (int)(153), (int)(153)))));
               com.spire.presentation.packages.sprpgja recoveredValue47 = recoveredValue46;
               recoveredValue55 = (com.spire.presentation.packages.sprpgja)(recoveredValue47);
               break joinrecoveredValue33;
            } else {
               com.spire.presentation.packages.sprpgja recoveredValue50 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprvzaa)(recoveredValue43)).spr_u2513__u322D__u20DF_((int)(6)))));
               com.spire.presentation.packages.sprpgja recoveredValue51 = recoveredValue50;
               recoveredValue55 = (com.spire.presentation.packages.sprpgja)(recoveredValue51);
               break joinrecoveredValue33;
            }
         }
      } else {
         com.spire.presentation.packages.sprpgja recoveredValue53 = arg1;
         recoveredValue55 = (com.spire.presentation.packages.sprpgja)(recoveredValue53);
         break joinrecoveredValue33;
      }
      }
      com.spire.presentation.packages.sprbcba recoveredValue57 = new com.spire.presentation.packages.sprbcba();
      com.spire.presentation.packages.sprbcba recoveredValue58 = recoveredValue57;
      int recoveredValue59 = 0;
      com.spire.presentation.packages.sprjkba recoveredValue61 = (com.spire.presentation.packages.sprjkba)((com.spire.presentation.packages.sprjkba)(recoveredValue2));
      int recoveredValue62 = (int)(recoveredValue3);
      int recoveredValue63 = (int)(recoveredValue4);
      int recoveredValue64 = (int)(recoveredValue5);
      int recoveredValue65 = (int)(recoveredValue6);
      int recoveredValue66 = (int)(recoveredValue26);
      int recoveredValue67 = (int)(recoveredValue8);
      com.spire.presentation.packages.sprzcba recoveredValue68 = (com.spire.presentation.packages.sprzcba)((com.spire.presentation.packages.sprzcba)(recoveredValue9));
      int recoveredValue69 = (int)(recoveredValue59);
      int recoveredValue70 = (int)(0);
      com.spire.presentation.packages.sprjkba recoveredValue784;
      int recoveredValue785;
      int recoveredValue786;
      int recoveredValue787;
      int recoveredValue788;
      int recoveredValue789;
      int recoveredValue790;
      com.spire.presentation.packages.sprzcba recoveredValue791;
      int recoveredValue792;
      loopExitrecoveredValue60: {
looprecoveredValue71: while (true) {
         com.spire.presentation.packages.sprwvn recoveredValue72 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u257C__u2519_();
         int recoveredValue73 = ((com.spire.presentation.packages.sprwvn)(recoveredValue72)).size();
         if (recoveredValue70 >= recoveredValue73) {
            recoveredValue784 = (com.spire.presentation.packages.sprjkba)(recoveredValue61);
recoveredValue785 = (int)(recoveredValue62);
recoveredValue786 = (int)(recoveredValue63);
recoveredValue787 = (int)(recoveredValue64);
recoveredValue788 = (int)(recoveredValue65);
recoveredValue789 = (int)(recoveredValue66);
recoveredValue790 = (int)(recoveredValue67);
recoveredValue791 = (com.spire.presentation.packages.sprzcba)(recoveredValue68);
recoveredValue792 = (int)(recoveredValue69);
            break loopExitrecoveredValue60;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue75 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u257C__u2519_();
            java.lang.Object recoveredValue76 = ((com.spire.presentation.packages.sprwvn)(recoveredValue75)).get((int)(recoveredValue69));
            java.lang.Class recoveredValue77 = com.spire.presentation.packages.sprreba.class;
            java.lang.Object recoveredValue78 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue76), (java.lang.Class)(recoveredValue77));
            com.spire.presentation.packages.sprreba recoveredValue79 = (com.spire.presentation.packages.sprreba)((java.lang.Object)(recoveredValue78));
            com.spire.presentation.packages.sprreba recoveredValue80 = recoveredValue79;
            com.spire.presentation.packages.sprwvn recoveredValue81 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u257C__u2519_();
            int recoveredValue82 = ((com.spire.presentation.packages.sprwvn)(recoveredValue81)).size();
            int recoveredValue83 = (recoveredValue82 - 1);
            int recoveredValue94;
            joinrecoveredValue84: {
      if (recoveredValue69 == recoveredValue83) {
               recoveredValue94 = (int)(1);
               break joinrecoveredValue84;
            } else {
               com.spire.presentation.packages.sprjkba recoveredValue86 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00A9_;
               com.spire.presentation.packages.sprwvn recoveredValue87 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u257C__u2519_();
               int recoveredValue88 = (recoveredValue69 + 1);
               java.lang.Object recoveredValue89 = ((com.spire.presentation.packages.sprwvn)(recoveredValue87)).get((int)(recoveredValue88));
               com.spire.presentation.packages.sprreba recoveredValue90 = (com.spire.presentation.packages.sprreba)((java.lang.Object)(recoveredValue89));
               com.spire.presentation.packages.sprjkba recoveredValue91 = ((com.spire.presentation.packages.sprreba)(recoveredValue90)).spr_u00A9_;
               if (((java.lang.Object)(recoveredValue86)) == ((java.lang.Object)(recoveredValue91))) {
                  recoveredValue94 = (int)(0);
                  break joinrecoveredValue84;
               } else {
                  recoveredValue94 = (int)(1);
                  break joinrecoveredValue84;
               }
            }
            }
            int recoveredValue95 = recoveredValue94;
            com.spire.presentation.packages.sprjkba recoveredValue96 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00A9_;
            com.spire.presentation.packages.sprjkba recoveredValue97 = recoveredValue96;
            short recoveredValue98 = ((com.spire.presentation.packages.sprjkba)(recoveredValue96)).spr_u201D_;
            int recoveredValue102;
            joinrecoveredValue99: {
      if (recoveredValue98 <= 0) {
               recoveredValue102 = (int)(0);
               break joinrecoveredValue99;
            } else {
               recoveredValue102 = (int)(1);
               break joinrecoveredValue99;
            }
            }
            int recoveredValue103 = recoveredValue102;
            com.spire.presentation.packages.spragba recoveredValue104 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u201C_;
            com.spire.presentation.packages.spragba recoveredValue105 = recoveredValue104;
            com.spire.presentation.packages.spragba recoveredValue106 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2019_;
            com.spire.presentation.packages.spragba recoveredValue107 = recoveredValue106;
            com.spire.presentation.packages.spragba recoveredValue110 = new com.spire.presentation.packages.spragba((com.spire.presentation.packages.sprcaba)((((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2026_)), (int)(0), (int)(0));
            com.spire.presentation.packages.spragba recoveredValue111 = recoveredValue110;
            com.spire.presentation.packages.spragba recoveredValue112 = recoveredValue105;
            short recoveredValue113 = ((com.spire.presentation.packages.sprjkba)(recoveredValue97)).spr_u322E__u20DE__u258F_();
            float recoveredValue114 = (float)(recoveredValue113);
            float recoveredValue115 = recoveredValue114;
            int recoveredValue154;
            int recoveredValue155;
            joinrecoveredValue116: {
      if (((java.lang.Object)(recoveredValue61)) == ((java.lang.Object)(recoveredValue97))) {
               recoveredValue154 = (int)(recoveredValue62);
      recoveredValue155 = (int)(recoveredValue67);
               break joinrecoveredValue116;
            } else {
               int recoveredValue119 = (int)(recoveredValue62);
               int recoveredValue120 = (int)(recoveredValue67);
               com.spire.presentation.packages.sprqoaa recoveredValue121 = (com.spire.presentation.packages.sprqoaa)(this);
               int recoveredValue151;
               int recoveredValue152;
               loopExitrecoveredValue118: {
         looprecoveredValue122: while (true) {
                  com.spire.presentation.packages.sprwoaa recoveredValue123 = ((com.spire.presentation.packages.sprqoaa)(recoveredValue121)).spr_u2023_;
                  com.spire.presentation.packages.sprjkba recoveredValue124 = ((com.spire.presentation.packages.sprwoaa)(recoveredValue123)).spr_u2534_((int)(recoveredValue119));
                  if (((java.lang.Object)(recoveredValue124)) == ((java.lang.Object)(recoveredValue97))) {
                     recoveredValue151 = (int)(recoveredValue119);
         recoveredValue152 = (int)(recoveredValue120);
                     break loopExitrecoveredValue118;
                  } else {
                     com.spire.presentation.packages.sprwoaa recoveredValue126 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2023_;
                     com.spire.presentation.packages.sprjkba recoveredValue127 = ((com.spire.presentation.packages.sprwoaa)(recoveredValue126)).spr_u2534_((int)(recoveredValue119));
                     com.spire.presentation.packages.spraxaa recoveredValue128 = ((com.spire.presentation.packages.sprjkba)(recoveredValue127)).spr_u00A9__u322E__u20DE_();
                     java.util.Iterator recoveredValue129 = ((java.lang.Iterable)(recoveredValue128)).iterator();
                     java.util.Iterator recoveredValue130 = recoveredValue129;
                     int recoveredValue131 = (int)(recoveredValue120);
                     java.util.Iterator recoveredValue132 = (java.util.Iterator)(recoveredValue129);
                     looprecoveredValue133: while (true) {
                        boolean recoveredValue134 = ((java.util.Iterator)(recoveredValue132)).hasNext();
                        joinrecoveredValue135: {
                  if ((recoveredValue134 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue135;
                        } else {
                           java.lang.Object recoveredValue137 = ((java.util.Iterator)(recoveredValue130)).next();
                           com.spire.presentation.packages.sprsqaa recoveredValue138 = (com.spire.presentation.packages.sprsqaa)((java.lang.Object)(recoveredValue137));
                           com.spire.presentation.packages.sprsqaa recoveredValue139 = recoveredValue138;
                           java.lang.String recoveredValue140 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue139)).spr_u2531__u3180_();
                           int recoveredValue141 = ((java.lang.String)(recoveredValue140)).length();
                           int recoveredValue142 = (recoveredValue131 + recoveredValue141);
                           int recoveredValue143 = recoveredValue142;
                           int recoveredValue144 = (int)(recoveredValue143);
                           java.util.Iterator recoveredValue145 = (java.util.Iterator)(recoveredValue130);
                           recoveredValue131 = recoveredValue144;
                           recoveredValue132 = recoveredValue145;
                           continue looprecoveredValue133;
                        }
                        }
                        int recoveredValue146 = recoveredValue131 + (1);
                        int recoveredValue147 = recoveredValue119 + (1);
                        int recoveredValue148 = (int)(recoveredValue147);
                        int recoveredValue149 = (int)(recoveredValue146);
                        com.spire.presentation.packages.sprqoaa recoveredValue150 = (com.spire.presentation.packages.sprqoaa)(this);
                        recoveredValue119 = recoveredValue148;
                        recoveredValue120 = recoveredValue149;
                        recoveredValue121 = recoveredValue150;
                        continue looprecoveredValue122;
                     }
                  }
               }
               }
               recoveredValue154 = (int)(recoveredValue151);
      recoveredValue155 = (int)(recoveredValue152);
               break joinrecoveredValue116;
            }
            }
            boolean recoveredValue156 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u201D_;
            int recoveredValue296;
            float recoveredValue297;
            joinrecoveredValue157: {
      if ((recoveredValue156 ? 1 : 0) == 0) {
               recoveredValue296 = (int)(recoveredValue63);
      recoveredValue297 = (float)(recoveredValue115);
               break joinrecoveredValue157;
            } else {
               float recoveredValue159 = com.spire.presentation.packages.sprqoaa.spr_u322E__u20DE__u3180_((com.spire.presentation.packages.sprjkba)(recoveredValue97));
               float recoveredValue160 = recoveredValue159;
               boolean recoveredValue161 = ((com.spire.presentation.packages.sprjkba)(recoveredValue97)).spr_u252F__u2586_();
               float recoveredValue293;
               joinrecoveredValue162: {
         if ((recoveredValue161 ? 1 : 0) == 0) {
                  recoveredValue293 = (float)(recoveredValue160);
                  break joinrecoveredValue162;
               } else {
                  com.spire.presentation.packages.spragba recoveredValue164 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u201C_;
                  com.spire.presentation.packages.spragba recoveredValue165 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2019_;
                  boolean recoveredValue166 = com.spire.presentation.packages.spragba.spr_u25A0__u322C__u20DD_((com.spire.presentation.packages.spragba)(recoveredValue164), (com.spire.presentation.packages.spragba)(recoveredValue165));
                  if ((recoveredValue166 ? 1 : 0) != 0) {
                     recoveredValue293 = (float)(recoveredValue160);
                     break joinrecoveredValue162;
                  } else {
                     com.spire.presentation.packages.sprsqaa recoveredValue168 = ((com.spire.presentation.packages.spragba)(recoveredValue112)).spr_u25D0__u322C__u20DD_();
                     com.spire.presentation.packages.sprsqaa recoveredValue169 = recoveredValue168;
                     com.spire.presentation.packages.sprgpaa recoveredValue170 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2243__u3181_((com.spire.presentation.packages.sprjkba)(recoveredValue97));
                     com.spire.presentation.packages.sprgpaa recoveredValue171 = recoveredValue170;
                     com.spire.presentation.packages.sprpgja recoveredValue178;
                     joinrecoveredValue172: {
               if (arg1 == null) {
                        com.spire.presentation.packages.sprpgja recoveredValue175 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprjkba)(recoveredValue97)).spr_u2532__u2586_())));
                        recoveredValue178 = (com.spire.presentation.packages.sprpgja)(recoveredValue175);
                        break joinrecoveredValue172;
                     } else {
                        recoveredValue178 = (com.spire.presentation.packages.sprpgja)(arg1);
                        break joinrecoveredValue172;
                     }
                     }
                     com.spire.presentation.packages.sprpgja recoveredValue179 = recoveredValue178;
                     com.spire.presentation.packages.sprjbba recoveredValue180 = ((com.spire.presentation.packages.sprjkba)(recoveredValue97)).spr_u252D__u322E__u20DE_();
                     com.spire.presentation.packages.sprjbba recoveredValue181 = com.spire.presentation.packages.sprjbba.spr_u201D_;
                     if (((java.lang.Object)(recoveredValue180)) != ((java.lang.Object)(recoveredValue181))) {
                        java.lang.String[] recoveredValue182 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2022_;
                        java.lang.String recoveredValue183 = recoveredValue182[recoveredValue63];
                        java.lang.String recoveredValue184 = recoveredValue183;
                        java.lang.String recoveredValue192;
                        joinrecoveredValue185: {
                  if (recoveredValue103 == 0) {
                           recoveredValue192 = (java.lang.String)(recoveredValue184);
                           break joinrecoveredValue185;
                        } else {
                           java.lang.String[] recoveredValue187 = new java.lang.String[1];
                           ((java.lang.Object[])(recoveredValue187))[0] = recoveredValue184;
                           java.lang.String[] recoveredValue188 = recoveredValue187;
                           com.spire.presentation.packages.sprtyaa.spr_u25CF__u25A5_((java.lang.String[])(recoveredValue188));
                           java.lang.String recoveredValue189 = recoveredValue188[0];
                           java.lang.String recoveredValue190 = recoveredValue189;
                           recoveredValue192 = (java.lang.String)(recoveredValue190);
                           break joinrecoveredValue185;
                        }
                        }
                        com.spire.presentation.packages.sprsuja recoveredValue199 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_) + ((float)((((com.spire.presentation.packages.sprjkba)(recoveredValue97)).spr_u2511__u258F_())))))), (float)((((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2031_)));
                        com.spire.presentation.packages.sprsuja recoveredValue200 = recoveredValue199;
                        com.spire.presentation.packages.sprphja recoveredValue201 = this.spr_u2447__u3181_((java.lang.String)(recoveredValue192), (com.spire.presentation.packages.sprgpaa)(recoveredValue171));
                        float recoveredValue202 = ((com.spire.presentation.packages.sprphja)(recoveredValue201)).spr_u222B__u00AC_();
                        float recoveredValue203 = recoveredValue202;
                        float recoveredValue204 = com.spire.presentation.packages.sprqoaa.spr_u25A2__u3180_((com.spire.presentation.packages.sprjkba)(recoveredValue97), (float)(recoveredValue202));
                        float recoveredValue205 = recoveredValue204;
                        float recoveredValue206 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                        float recoveredValue207 = com.spire.presentation.packages.sprqoaa.spr_u253E__u3180_((com.spire.presentation.packages.sprjkba)(recoveredValue97));
                        float recoveredValue208 = (recoveredValue206 + recoveredValue207);
                        float recoveredValue209 = recoveredValue208;
                        float recoveredValue210 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2031_;
                        float recoveredValue211 = com.spire.presentation.packages.sprqoaa.spr_u2500__u3180_((com.spire.presentation.packages.sprgpaa)(recoveredValue171));
                        float recoveredValue212 = (recoveredValue210 - recoveredValue211);
                        float recoveredValue213 = recoveredValue212;
                        float recoveredValue224;
                        joinrecoveredValue214: {
                  if (recoveredValue103 == 0) {
                           recoveredValue224 = (float)(recoveredValue209);
                           break joinrecoveredValue214;
                        } else {
                           float recoveredValue216 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                           float recoveredValue217 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00B6_;
                           float recoveredValue218 = (recoveredValue216 + recoveredValue217);
                           float recoveredValue219 = com.spire.presentation.packages.sprqoaa.spr_u253E__u3180_((com.spire.presentation.packages.sprjkba)(recoveredValue97));
                           float recoveredValue220 = (recoveredValue218 - recoveredValue219);
                           float recoveredValue221 = (recoveredValue220 - recoveredValue203);
                           float recoveredValue222 = recoveredValue221;
                           recoveredValue224 = (float)(recoveredValue222);
                           break joinrecoveredValue214;
                        }
                        }
                        if (arg1 == null) {
                           boolean recoveredValue225 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue169)).spr_u258A__u25A2_();
                           if ((recoveredValue225 ? 1 : 0) == 0) {
                              boolean recoveredValue226 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue169)).spr_u2542__u3180_();
                              if ((recoveredValue226 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprgeja recoveredValue228 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue224), (float)(recoveredValue213), (float)(0.0F), (float)(0.0F));
                                 ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2020__u3180_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue192), (com.spire.presentation.packages.sprgeja)(recoveredValue228), (com.spire.presentation.packages.sprgpaa)(recoveredValue171), (com.spire.presentation.packages.spricja)(recoveredValue179));
                                 recoveredValue293 = (float)(recoveredValue205);
                                 break joinrecoveredValue162;
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue230 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2122_;
                                 ((com.spire.presentation.packages.sprqoaa)(this)).spr_u222B__u3181_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue192), (com.spire.presentation.packages.sprgpaa)(recoveredValue171), (com.spire.presentation.packages.sprmqja)(recoveredValue230), (float)(recoveredValue224), (float)(recoveredValue213));
                                 recoveredValue293 = (float)(recoveredValue205);
                                 break joinrecoveredValue162;
                              }
                           } else {
                              ((com.spire.presentation.packages.sprqoaa)(this)).spr_u258D__u3180_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue192), (com.spire.presentation.packages.sprgpaa)(recoveredValue171), (com.spire.presentation.packages.sprpgja)(recoveredValue179), (float)(recoveredValue224), (float)(recoveredValue213));
                              recoveredValue293 = (float)(recoveredValue205);
                              break joinrecoveredValue162;
                           }
                        } else {
                           com.spire.presentation.packages.sprgeja recoveredValue234 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue224), (float)(recoveredValue213), (float)(0.0F), (float)(0.0F));
                           ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2020__u3180_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue192), (com.spire.presentation.packages.sprgeja)(recoveredValue234), (com.spire.presentation.packages.sprgpaa)(recoveredValue171), (com.spire.presentation.packages.spricja)(arg1));
                           recoveredValue293 = (float)(recoveredValue205);
                           break joinrecoveredValue162;
                        }
                     } else {
                        float recoveredValue236 = (float)(recoveredValue160);
                        float recoveredValue288;
                        com.spire.presentation.packages.sprlvaa recoveredValue289;
                        float recoveredValue290;
                        float recoveredValue291;
                        tryExitrecoveredValue237: {
                  try {
                           com.spire.presentation.packages.sprgyy recoveredValue238 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u201C_;
                           java.lang.Object recoveredValue239 = ((com.spire.presentation.packages.sprtwr)(recoveredValue238)).spr_u2019_;
                           java.lang.Class recoveredValue240 = com.spire.presentation.packages.sprrraa.class;
                           java.lang.Object recoveredValue241 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue239), (java.lang.Class)(recoveredValue240));
                           com.spire.presentation.packages.sprrraa recoveredValue242 = (com.spire.presentation.packages.sprrraa)((java.lang.Object)(recoveredValue241));
                           com.spire.presentation.packages.sprspaa recoveredValue243 = ((com.spire.presentation.packages.sprrraa)(recoveredValue242)).spr_u2512__u3181_();
                           short recoveredValue244 = ((com.spire.presentation.packages.sprjkba)(recoveredValue97)).spr_u2156__u3181_();
                           com.spire.presentation.packages.sprlvaa recoveredValue245 = ((com.spire.presentation.packages.sprspaa)(recoveredValue243)).spr_u2534_((int)(recoveredValue244));
                           com.spire.presentation.packages.sprlvaa recoveredValue246 = recoveredValue245;
                           float recoveredValue247 = ((com.spire.presentation.packages.sprgpaa)(recoveredValue171)).spr_u2583__u25A5_();
                           float recoveredValue248 = (recoveredValue247 * 0.8999999761581421F);
                           float recoveredValue249 = recoveredValue248;
                           float recoveredValue250 = ((com.spire.presentation.packages.sprhsaa)(recoveredValue245)).spr_u222B__u00AC_();
                           float recoveredValue251 = ((com.spire.presentation.packages.sprhsaa)(recoveredValue246)).spr_u2525__uFEFF__u2014_();
                           float recoveredValue252 = (recoveredValue250 / recoveredValue251);
                           float recoveredValue253 = (recoveredValue252 * recoveredValue249);
                           float recoveredValue254 = recoveredValue253;
                           joinrecoveredValue255: {
                     if (recoveredValue31 == 0) {
                              
                              break joinrecoveredValue255;
                           } else {
                              float recoveredValue269;
                              joinrecoveredValue257: {
                        if (recoveredValue103 == 0) {
                                 float recoveredValue258 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                                 float recoveredValue259 = com.spire.presentation.packages.sprqoaa.spr_u253E__u3180_((com.spire.presentation.packages.sprjkba)(recoveredValue97));
                                 float recoveredValue260 = (recoveredValue258 + recoveredValue259);
                                 recoveredValue269 = (float)(recoveredValue260);
                                 break joinrecoveredValue257;
                              } else {
                                 float recoveredValue262 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                                 float recoveredValue263 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00B6_;
                                 float recoveredValue264 = (recoveredValue262 + recoveredValue263);
                                 float recoveredValue265 = com.spire.presentation.packages.sprqoaa.spr_u253E__u3180_((com.spire.presentation.packages.sprjkba)(recoveredValue97));
                                 float recoveredValue266 = (recoveredValue264 - recoveredValue265);
                                 float recoveredValue267 = (recoveredValue266 - recoveredValue254);
                                 recoveredValue269 = (float)(recoveredValue267);
                                 break joinrecoveredValue257;
                              }
                              }
                              float recoveredValue270 = recoveredValue269;
                              com.spire.presentation.packages.sprgmja recoveredValue271 = ((com.spire.presentation.packages.sprhsaa)(recoveredValue246)).spr_u2523__u00A7_();
                              com.spire.presentation.packages.sprgeja recoveredValue275 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue270), (float)((((((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2031_) - recoveredValue249))), (float)(recoveredValue254), (float)(recoveredValue249));
                              ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u2520__u00B6_((com.spire.presentation.packages.sprgmja)(recoveredValue271), (com.spire.presentation.packages.sprgeja)(recoveredValue275));
                              
                              break joinrecoveredValue255;
                           }
                           }
                           float recoveredValue277 = com.spire.presentation.packages.sprqoaa.spr_u25A2__u3180_((com.spire.presentation.packages.sprjkba)(recoveredValue97), (float)(recoveredValue254));
                           float recoveredValue278 = recoveredValue277;
                           recoveredValue236 = (float)(recoveredValue278);
                           recoveredValue288 = (float)(recoveredValue278);
                  recoveredValue289 = (com.spire.presentation.packages.sprlvaa)(recoveredValue246);
                  recoveredValue290 = (float)(recoveredValue249);
                  recoveredValue291 = (float)(recoveredValue254);
                           break tryExitrecoveredValue237;
                        } catch (java.lang.Exception recoveredValue280) {
                           float recoveredValue281 = recoveredValue236;
                           boolean recoveredValue282 = ((java.lang.Object)(recoveredValue280) instanceof java.lang.NullPointerException);
                           if ((recoveredValue282 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue280));
                              recoveredValue293 = (float)(recoveredValue281);
                              break joinrecoveredValue162;
                           } else {
                              boolean recoveredValue284 = ((java.lang.Object)(recoveredValue280) instanceof java.lang.IndexOutOfBoundsException);
                              if ((recoveredValue284 ? 1 : 0) != 0) {
                                 com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue280));
                                 recoveredValue293 = (float)(recoveredValue281);
                                 break joinrecoveredValue162;
                              } else {
                                 boolean recoveredValue286 = ((java.lang.Object)(recoveredValue280) instanceof java.lang.IllegalArgumentException);
                                 if (!((recoveredValue286 ? 1 : 0) != 0)) {
                                    throw recoveredValue280;
                                 }
                                 com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue280));
                                 recoveredValue293 = (float)(recoveredValue281);
                                 break joinrecoveredValue162;
                              }
                           }
                        }
                        }
                        recoveredValue293 = (float)(recoveredValue288);
                        break joinrecoveredValue162;
                     }
                  }
               }
               }
               int recoveredValue294 = recoveredValue63 + (1);
               recoveredValue296 = (int)(recoveredValue294);
      recoveredValue297 = (float)(recoveredValue293);
               break joinrecoveredValue157;
            }
            }
            com.spire.presentation.packages.spragba recoveredValue298 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2019_;
            com.spire.presentation.packages.spragba recoveredValue299 = recoveredValue298;
            float recoveredValue300 = 0.0F;
            float recoveredValue301 = 0.0F;
            com.spire.presentation.packages.sprroaa recoveredValue302 = ((com.spire.presentation.packages.sprjkba)(recoveredValue97)).spr_u2526__u00AC_();
            com.spire.presentation.packages.sprroaa recoveredValue303 = com.spire.presentation.packages.sprroaa.spr_u2026_;
            com.spire.presentation.packages.spragba recoveredValue369;
            float recoveredValue370;
            float recoveredValue371;
            joinrecoveredValue304: {
      if (((java.lang.Object)(recoveredValue302)) != ((java.lang.Object)(recoveredValue303))) {
               recoveredValue369 = (com.spire.presentation.packages.spragba)(recoveredValue299);
      recoveredValue370 = (float)(recoveredValue300);
      recoveredValue371 = (float)(recoveredValue301);
               break joinrecoveredValue304;
            } else {
               if (recoveredValue95 != 0) {
                  recoveredValue369 = (com.spire.presentation.packages.spragba)(recoveredValue299);
      recoveredValue370 = (float)(recoveredValue300);
      recoveredValue371 = (float)(recoveredValue301);
                  break joinrecoveredValue304;
               } else {
                  com.spire.presentation.packages.spragba recoveredValue307 = recoveredValue112;
                  com.spire.presentation.packages.spragba recoveredValue308 = recoveredValue112;
                  com.spire.presentation.packages.spragba recoveredValue310 = (com.spire.presentation.packages.spragba)(recoveredValue307);
                  com.spire.presentation.packages.spragba recoveredValue320;
                  loopExitrecoveredValue309: {
            looprecoveredValue311: while (true) {
                     com.spire.presentation.packages.spragba recoveredValue312 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2019_;
                     boolean recoveredValue313 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue308), (com.spire.presentation.packages.spragba)(recoveredValue312));
                     if ((recoveredValue313 ? 1 : 0) == 0) {
                        recoveredValue320 = (com.spire.presentation.packages.spragba)(recoveredValue310);
                        break loopExitrecoveredValue309;
                     } else {
                        char recoveredValue315 = ((com.spire.presentation.packages.spragba)(recoveredValue308)).spr_u2516__u2531_();
                        char recoveredValue316 = recoveredValue315;
                        ((com.spire.presentation.packages.spragba)(recoveredValue308)).spr_u258A__u00AC_();
                        if (recoveredValue316 != 9) {
                           com.spire.presentation.packages.spragba recoveredValue317 = (com.spire.presentation.packages.spragba)(recoveredValue310);
                           recoveredValue310 = recoveredValue317;
                           continue looprecoveredValue311;
                        } else {
                           com.spire.presentation.packages.spragba recoveredValue318 = recoveredValue308;
                           com.spire.presentation.packages.spragba recoveredValue319 = (com.spire.presentation.packages.spragba)(recoveredValue318);
                           recoveredValue310 = recoveredValue319;
                           continue looprecoveredValue311;
                        }
                     }
                  }
                  }
                  com.spire.presentation.packages.spragba recoveredValue321 = recoveredValue320;
                  int recoveredValue322 = 0;
                  int recoveredValue323 = 0;
                  int recoveredValue325 = (int)(recoveredValue322);
                  int recoveredValue326 = (int)(recoveredValue323);
                  com.spire.presentation.packages.spragba recoveredValue327 = (com.spire.presentation.packages.spragba)(recoveredValue321);
                  int recoveredValue347;
                  int recoveredValue348;
                  loopExitrecoveredValue324: {
            looprecoveredValue328: while (true) {
                     com.spire.presentation.packages.spragba recoveredValue329 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2019_;
                     boolean recoveredValue330 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue327), (com.spire.presentation.packages.spragba)(recoveredValue329));
                     if ((recoveredValue330 ? 1 : 0) == 0) {
                        recoveredValue347 = (int)(recoveredValue325);
            recoveredValue348 = (int)(recoveredValue326);
                        break loopExitrecoveredValue324;
                     } else {
                        char recoveredValue332 = ((com.spire.presentation.packages.spragba)(recoveredValue321)).spr_u2516__u2531_();
                        boolean recoveredValue333 = com.spire.presentation.packages.sprtyaa.spr_u222C__u25A4_((char)(recoveredValue332));
                        int recoveredValue342;
                        int recoveredValue343;
                        joinrecoveredValue334: {
                  if ((recoveredValue333 ? 1 : 0) == 0) {
                           recoveredValue342 = (int)(recoveredValue325);
                  recoveredValue343 = (int)(recoveredValue326);
                           break joinrecoveredValue334;
                        } else {
                           com.spire.presentation.packages.sprsqaa recoveredValue336 = ((com.spire.presentation.packages.spragba)(recoveredValue321)).spr_u25D0__u322C__u20DD_();
                           int recoveredValue337 = recoveredValue325 + (1);
                           short recoveredValue338 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue336)).spr_u3028__u3180_();
                           int recoveredValue339 = (recoveredValue326 + recoveredValue338);
                           int recoveredValue340 = recoveredValue339;
                           recoveredValue342 = (int)(recoveredValue337);
                  recoveredValue343 = (int)(recoveredValue340);
                           break joinrecoveredValue334;
                        }
                        }
                        ((com.spire.presentation.packages.spragba)(recoveredValue321)).spr_u258A__u00AC_();
                        int recoveredValue344 = (int)(recoveredValue342);
                        int recoveredValue345 = (int)(recoveredValue343);
                        com.spire.presentation.packages.spragba recoveredValue346 = (com.spire.presentation.packages.spragba)(recoveredValue321);
                        recoveredValue325 = recoveredValue344;
                        recoveredValue326 = recoveredValue345;
                        recoveredValue327 = recoveredValue346;
                        continue looprecoveredValue328;
                     }
                  }
                  }
                  if (recoveredValue347 <= 0) {
                     recoveredValue369 = (com.spire.presentation.packages.spragba)(recoveredValue320);
      recoveredValue370 = (float)(recoveredValue300);
      recoveredValue371 = (float)(recoveredValue301);
                     break joinrecoveredValue304;
                  } else {
                     float recoveredValue350 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u00B6_;
                     float recoveredValue351 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00B6_;
                     float recoveredValue352 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                     float recoveredValue353 = (recoveredValue351 + recoveredValue352);
                     float recoveredValue354 = (recoveredValue350 - recoveredValue353);
                     float recoveredValue355 = (recoveredValue354 * 0.75F);
                     float recoveredValue356 = (float)(recoveredValue347);
                     float recoveredValue357 = (recoveredValue355 / recoveredValue356);
                     float recoveredValue358 = recoveredValue357;
                     float recoveredValue359 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u00B6_;
                     float recoveredValue360 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00B6_;
                     float recoveredValue361 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                     float recoveredValue362 = (recoveredValue360 + recoveredValue361);
                     float recoveredValue363 = (recoveredValue359 - recoveredValue362);
                     float recoveredValue364 = (recoveredValue363 * 0.25F);
                     float recoveredValue365 = (float)(recoveredValue348);
                     float recoveredValue366 = (recoveredValue364 / recoveredValue365);
                     float recoveredValue367 = recoveredValue366;
                     recoveredValue369 = (com.spire.presentation.packages.spragba)(recoveredValue320);
      recoveredValue370 = (float)(recoveredValue358);
      recoveredValue371 = (float)(recoveredValue367);
                     break joinrecoveredValue304;
                  }
               }
            }
            }
            float recoveredValue372 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
            float recoveredValue373 = recoveredValue372;
            int recoveredValue375 = (int)(recoveredValue64);
            int recoveredValue376 = (int)(recoveredValue65);
            int recoveredValue377 = (int)(recoveredValue66);
            com.spire.presentation.packages.sprzcba recoveredValue378 = (com.spire.presentation.packages.sprzcba)(recoveredValue68);
            com.spire.presentation.packages.spragba recoveredValue379 = (com.spire.presentation.packages.spragba)(recoveredValue112);
            float recoveredValue380 = (float)(recoveredValue297);
            int recoveredValue762;
            int recoveredValue763;
            int recoveredValue764;
            com.spire.presentation.packages.sprzcba recoveredValue765;
            com.spire.presentation.packages.spragba recoveredValue766;
            float recoveredValue767;
            loopExitrecoveredValue374: {
      looprecoveredValue381: while (true) {
               boolean recoveredValue382 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue379), (com.spire.presentation.packages.spragba)(recoveredValue107));
               if ((recoveredValue382 ? 1 : 0) == 0) {
                  recoveredValue762 = (int)(recoveredValue375);
      recoveredValue763 = (int)(recoveredValue376);
      recoveredValue764 = (int)(recoveredValue377);
      recoveredValue765 = (com.spire.presentation.packages.sprzcba)(recoveredValue378);
      recoveredValue766 = (com.spire.presentation.packages.spragba)(recoveredValue379);
      recoveredValue767 = (float)(recoveredValue380);
                  break loopExitrecoveredValue374;
               } else {
                  com.spire.presentation.packages.spragba recoveredValue384 = ((com.spire.presentation.packages.spragba)(recoveredValue379)).spr_u2517__u322F__u20E0_();
                  com.spire.presentation.packages.spragba recoveredValue385 = recoveredValue384;
                  boolean recoveredValue386 = com.spire.presentation.packages.spragba.spr_u201D__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue384), (com.spire.presentation.packages.spragba)(recoveredValue107));
                  com.spire.presentation.packages.spragba recoveredValue391;
                  joinrecoveredValue387: {
            if ((recoveredValue386 ? 1 : 0) == 0) {
                     recoveredValue391 = (com.spire.presentation.packages.spragba)(recoveredValue385);
                     break joinrecoveredValue387;
                  } else {
                     com.spire.presentation.packages.spragba recoveredValue389 = recoveredValue107;
                     recoveredValue391 = (com.spire.presentation.packages.spragba)(recoveredValue389);
                     break joinrecoveredValue387;
                  }
                  }
                  int recoveredValue392 = com.spire.presentation.packages.spragba.spr_u2579__u322C__u20DD_((com.spire.presentation.packages.spragba)(recoveredValue391), (com.spire.presentation.packages.spragba)(recoveredValue111));
                  int recoveredValue393 = (recoveredValue392 + recoveredValue155);
                  int recoveredValue394 = recoveredValue393;
                  int recoveredValue401;
                  joinrecoveredValue395: {
            if (recoveredValue378 == null) {
                     recoveredValue401 = (int)(recoveredValue394);
                     break joinrecoveredValue395;
                  } else {
                     if (recoveredValue376 >= recoveredValue394) {
                        recoveredValue401 = (int)(recoveredValue394);
                        break joinrecoveredValue395;
                     } else {
                        int recoveredValue398 = (recoveredValue394 - recoveredValue376);
                        ((com.spire.presentation.packages.spragba)(recoveredValue391)).spr_u2557__u322C__u20DD_((int)(recoveredValue398));
                        int recoveredValue399 = recoveredValue376;
                        recoveredValue401 = (int)(recoveredValue399);
                        break joinrecoveredValue395;
                     }
                  }
                  }
                  int recoveredValue408;
                  joinrecoveredValue402: {
            if (recoveredValue375 >= recoveredValue17) {
                     recoveredValue408 = (int)(recoveredValue401);
                     break joinrecoveredValue402;
                  } else {
                     if (recoveredValue377 >= recoveredValue401) {
                        recoveredValue408 = (int)(recoveredValue401);
                        break joinrecoveredValue402;
                     } else {
                        int recoveredValue405 = (recoveredValue401 - recoveredValue377);
                        ((com.spire.presentation.packages.spragba)(recoveredValue391)).spr_u2557__u322C__u20DD_((int)(recoveredValue405));
                        int recoveredValue406 = recoveredValue377;
                        recoveredValue408 = (int)(recoveredValue406);
                        break joinrecoveredValue402;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprsqaa recoveredValue409 = ((com.spire.presentation.packages.spragba)(recoveredValue379)).spr_u25D0__u322C__u20DD_();
                  com.spire.presentation.packages.sprsqaa recoveredValue410 = recoveredValue409;
                  float recoveredValue412 = (float)(recoveredValue380);
                  com.spire.presentation.packages.spragba recoveredValue413 = (com.spire.presentation.packages.spragba)(recoveredValue379);
                  float recoveredValue476;
                  loopExitrecoveredValue411: {
            looprecoveredValue414: while (true) {
                     boolean recoveredValue415 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue413), (com.spire.presentation.packages.spragba)(recoveredValue391));
                     if ((recoveredValue415 ? 1 : 0) == 0) {
                        recoveredValue476 = (float)(recoveredValue412);
                        break loopExitrecoveredValue411;
                     } else {
                        char recoveredValue417 = ((com.spire.presentation.packages.spragba)(recoveredValue379)).spr_u2516__u2531_();
                        if (recoveredValue417 != 9) {
                           recoveredValue476 = (float)(recoveredValue412);
                           break loopExitrecoveredValue411;
                        } else {
                           ((com.spire.presentation.packages.spragba)(recoveredValue379)).spr_u258A__u00AC_();
                           java.lang.Object recoveredValue419 = null;
                           com.spire.presentation.packages.sprssaa[] recoveredValue420 = new com.spire.presentation.packages.sprssaa[1];
                           ((java.lang.Object[])(recoveredValue420))[0] = recoveredValue419;
                           com.spire.presentation.packages.sprssaa[] recoveredValue421 = recoveredValue420;
                           com.spire.presentation.packages.sprphja recoveredValue422 = this.spr_u25A9__u3180_((com.spire.presentation.packages.spragba)(recoveredValue379), (float)(recoveredValue412), (com.spire.presentation.packages.sprssaa[])(recoveredValue421));
                           com.spire.presentation.packages.sprphja recoveredValue423 = recoveredValue422;
                           com.spire.presentation.packages.sprssaa recoveredValue424 = recoveredValue421[0];
                           com.spire.presentation.packages.sprssaa recoveredValue425 = recoveredValue424;
                           com.spire.presentation.packages.sprssaa recoveredValue426 = com.spire.presentation.packages.sprssaa.spr_u2020_;
                           if (((java.lang.Object)(recoveredValue424)) == ((java.lang.Object)(recoveredValue426))) {
                              float recoveredValue427 = ((com.spire.presentation.packages.sprphja)(recoveredValue423)).spr_u222B__u00AC_();
                              float recoveredValue428 = (recoveredValue412 + recoveredValue427);
                              float recoveredValue429 = recoveredValue428;
                              float recoveredValue430 = (float)(recoveredValue429);
                              com.spire.presentation.packages.spragba recoveredValue431 = (com.spire.presentation.packages.spragba)(recoveredValue379);
                              recoveredValue412 = recoveredValue430;
                              recoveredValue413 = recoveredValue431;
                              continue looprecoveredValue414;
                           } else {
                              com.spire.presentation.packages.sprbpaa[] recoveredValue432 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u203C_;
                              if (recoveredValue432 == null) {
                                 float recoveredValue433 = ((com.spire.presentation.packages.sprphja)(recoveredValue423)).spr_u222B__u00AC_();
                                 float recoveredValue434 = (recoveredValue412 + recoveredValue433);
                                 float recoveredValue435 = recoveredValue434;
                                 float recoveredValue436 = (float)(recoveredValue435);
                                 com.spire.presentation.packages.spragba recoveredValue437 = (com.spire.presentation.packages.spragba)(recoveredValue379);
                                 recoveredValue412 = recoveredValue436;
                                 recoveredValue413 = recoveredValue437;
                                 continue looprecoveredValue414;
                              } else {
                                 int recoveredValue438 = 0;
                                 int recoveredValue439 = (int)(recoveredValue438);
                                 int recoveredValue440 = (int)(0);
                                 looprecoveredValue441: while (true) {
                                    com.spire.presentation.packages.sprbpaa[] recoveredValue442 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u203C_;
                                    int recoveredValue443 = recoveredValue442.length;
                                    joinrecoveredValue444: {
                              if (recoveredValue440 >= recoveredValue443) {
                                       
                                       break joinrecoveredValue444;
                                    } else {
                                       com.spire.presentation.packages.sprbpaa[] recoveredValue446 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u203C_;
                                       com.spire.presentation.packages.sprbpaa recoveredValue447 = recoveredValue446[recoveredValue439];
                                       com.spire.presentation.packages.spragba recoveredValue448 = ((com.spire.presentation.packages.sprbpaa)(recoveredValue447)).spr_u201D_;
                                       boolean recoveredValue449 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue448), (com.spire.presentation.packages.spragba)(recoveredValue379));
                                       if ((recoveredValue449 ? 1 : 0) == 0) {
                                          
                                          break joinrecoveredValue444;
                                       } else {
                                          int recoveredValue451 = recoveredValue439 + (1);
                                          int recoveredValue452 = (int)(recoveredValue451);
                                          int recoveredValue453 = (int)(recoveredValue451);
                                          recoveredValue439 = recoveredValue452;
                                          recoveredValue440 = recoveredValue453;
                                          continue looprecoveredValue441;
                                       }
                                    }
                                    }
                                    com.spire.presentation.packages.sprbpaa[] recoveredValue454 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u203C_;
                                    int recoveredValue455 = recoveredValue454.length;
                                    if (recoveredValue439 >= recoveredValue455) {
                                       float recoveredValue456 = ((com.spire.presentation.packages.sprphja)(recoveredValue423)).spr_u222B__u00AC_();
                                       float recoveredValue457 = (recoveredValue412 + recoveredValue456);
                                       float recoveredValue458 = recoveredValue457;
                                       float recoveredValue459 = (float)(recoveredValue458);
                                       com.spire.presentation.packages.spragba recoveredValue460 = (com.spire.presentation.packages.spragba)(recoveredValue379);
                                       recoveredValue412 = recoveredValue459;
                                       recoveredValue413 = recoveredValue460;
                                       continue looprecoveredValue414;
                                    } else {
                                       com.spire.presentation.packages.sprbpaa[] recoveredValue461 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u203C_;
                                       com.spire.presentation.packages.sprbpaa recoveredValue462 = recoveredValue461[recoveredValue439];
                                       com.spire.presentation.packages.spragba recoveredValue463 = ((com.spire.presentation.packages.sprbpaa)(recoveredValue462)).spr_u201D_;
                                       boolean recoveredValue464 = com.spire.presentation.packages.spragba.spr_u25A0__u322C__u20DD_((com.spire.presentation.packages.spragba)(recoveredValue463), (com.spire.presentation.packages.spragba)(recoveredValue379));
                                       if ((recoveredValue464 ? 1 : 0) == 0) {
                                          float recoveredValue465 = ((com.spire.presentation.packages.sprphja)(recoveredValue423)).spr_u222B__u00AC_();
                                          float recoveredValue466 = (recoveredValue412 + recoveredValue465);
                                          float recoveredValue467 = recoveredValue466;
                                          float recoveredValue468 = (float)(recoveredValue467);
                                          com.spire.presentation.packages.spragba recoveredValue469 = (com.spire.presentation.packages.spragba)(recoveredValue379);
                                          recoveredValue412 = recoveredValue468;
                                          recoveredValue413 = recoveredValue469;
                                          continue looprecoveredValue414;
                                       } else {
                                          com.spire.presentation.packages.sprbpaa[] recoveredValue470 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u203C_;
                                          com.spire.presentation.packages.sprbpaa recoveredValue471 = recoveredValue470[recoveredValue439];
                                          float recoveredValue472 = ((com.spire.presentation.packages.sprbpaa)(recoveredValue471)).spr_u2031_;
                                          float recoveredValue473 = recoveredValue472;
                                          float recoveredValue474 = (float)(recoveredValue473);
                                          com.spire.presentation.packages.spragba recoveredValue475 = (com.spire.presentation.packages.spragba)(recoveredValue379);
                                          recoveredValue412 = recoveredValue474;
                                          recoveredValue413 = recoveredValue475;
                                          continue looprecoveredValue414;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  com.spire.presentation.packages.spragba recoveredValue477 = recoveredValue379;
                  boolean recoveredValue478 = com.spire.presentation.packages.spragba.spr_u215E__u322C__u20DD_((com.spire.presentation.packages.spragba)(recoveredValue379), (com.spire.presentation.packages.spragba)(recoveredValue369));
                  boolean recoveredValue479 = recoveredValue478;
                  com.spire.presentation.packages.spragba recoveredValue492;
                  com.spire.presentation.packages.spragba recoveredValue493;
                  joinrecoveredValue480: {
            if ((recoveredValue478 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.spragba recoveredValue482 = (com.spire.presentation.packages.spragba)(recoveredValue477);
                     loopExitrecoveredValue481: {
               looprecoveredValue483: while (true) {
                        boolean recoveredValue484 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue482), (com.spire.presentation.packages.spragba)(recoveredValue391));
                        if ((recoveredValue484 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue481;
                        } else {
                           char recoveredValue486 = ((com.spire.presentation.packages.spragba)(recoveredValue477)).spr_u2516__u2531_();
                           if (recoveredValue486 == 9) {
                              
                              break loopExitrecoveredValue481;
                           } else {
                              ((com.spire.presentation.packages.spragba)(recoveredValue477)).spr_u258A__u00AC_();
                              com.spire.presentation.packages.spragba recoveredValue488 = (com.spire.presentation.packages.spragba)(recoveredValue477);
                              recoveredValue482 = recoveredValue488;
                              continue looprecoveredValue483;
                           }
                        }
                     }
                     }
                     recoveredValue492 = (com.spire.presentation.packages.spragba)(recoveredValue477);
            recoveredValue493 = (com.spire.presentation.packages.spragba)(recoveredValue477);
                     break joinrecoveredValue480;
                  } else {
                     com.spire.presentation.packages.spragba recoveredValue490 = recoveredValue391;
                     recoveredValue492 = (com.spire.presentation.packages.spragba)(recoveredValue490);
            recoveredValue493 = (com.spire.presentation.packages.spragba)(recoveredValue391);
                     break joinrecoveredValue480;
                  }
                  }
                  com.spire.presentation.packages.spragba recoveredValue494 = recoveredValue493;
                  com.spire.presentation.packages.spragba recoveredValue495 = recoveredValue494;
                  com.spire.presentation.packages.spragba recoveredValue500;
                  joinrecoveredValue496: {
            if ((recoveredValue479 ? 1 : 0) == 0) {
                     recoveredValue500 = (com.spire.presentation.packages.spragba)(recoveredValue495);
                     break joinrecoveredValue496;
                  } else {
                     com.spire.presentation.packages.spragba recoveredValue498 = recoveredValue379;
                     recoveredValue500 = (com.spire.presentation.packages.spragba)(recoveredValue498);
                     break joinrecoveredValue496;
                  }
                  }
                  com.spire.presentation.packages.spragba recoveredValue502 = (com.spire.presentation.packages.spragba)(recoveredValue379);
                  float recoveredValue503 = (float)(recoveredValue476);
                  com.spire.presentation.packages.spragba recoveredValue707;
                  float recoveredValue708;
                  com.spire.presentation.packages.sprrgba recoveredValue709;
                  int recoveredValue710;
                  com.spire.presentation.packages.spragba[] recoveredValue711;
                  com.spire.presentation.packages.sprrgba[] recoveredValue712;
                  java.lang.String recoveredValue713;
                  com.spire.presentation.packages.sprgpaa recoveredValue714;
                  com.spire.presentation.packages.sprpgja recoveredValue715;
                  com.spire.presentation.packages.sprphja recoveredValue716;
                  float recoveredValue717;
                  float recoveredValue718;
                  loopExitrecoveredValue501: {
            looprecoveredValue504: while (true) {
                     java.lang.Object recoveredValue505 = null;
                     boolean recoveredValue506 = com.spire.presentation.packages.spragba.spr_u2536__u322C__u20DD_((com.spire.presentation.packages.spragba)(recoveredValue500), (com.spire.presentation.packages.spragba)(recoveredValue502));
                     joinrecoveredValue507: {
               if ((recoveredValue506 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue507;
                     } else {
                        com.spire.presentation.packages.spragba recoveredValue510 = (com.spire.presentation.packages.spragba)(recoveredValue500);
                        loopExitrecoveredValue509: {
                  looprecoveredValue511: while (true) {
                           boolean recoveredValue512 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue510), (com.spire.presentation.packages.spragba)(recoveredValue494));
                           if ((recoveredValue512 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue509;
                           } else {
                              char recoveredValue514 = ((com.spire.presentation.packages.spragba)(recoveredValue500)).spr_u2516__u2531_();
                              boolean recoveredValue515 = com.spire.presentation.packages.sprtyaa.spr_u222C__u25A4_((char)(recoveredValue514));
                              if ((recoveredValue515 ? 1 : 0) != 0) {
                                 
                                 break loopExitrecoveredValue509;
                              } else {
                                 ((com.spire.presentation.packages.spragba)(recoveredValue500)).spr_u258A__u00AC_();
                                 com.spire.presentation.packages.spragba recoveredValue517 = (com.spire.presentation.packages.spragba)(recoveredValue500);
                                 recoveredValue510 = recoveredValue517;
                                 continue looprecoveredValue511;
                              }
                           }
                        }
                        }
                        boolean recoveredValue518 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue500), (com.spire.presentation.packages.spragba)(recoveredValue494));
                        if ((recoveredValue518 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue507;
                        } else {
                           ((com.spire.presentation.packages.spragba)(recoveredValue500)).spr_u258A__u00AC_();
                           
                           break joinrecoveredValue507;
                        }
                     }
                     }
                     boolean recoveredValue521 = ((com.spire.presentation.packages.spragba)(recoveredValue502)).spr_u2122__u322C__u20DD_();
                     int recoveredValue527;
                     joinrecoveredValue522: {
               if ((recoveredValue521 ? 1 : 0) != 0) {
                        recoveredValue527 = (int)(1);
                        break joinrecoveredValue522;
                     } else {
                        boolean recoveredValue524 = ((com.spire.presentation.packages.spragba)(recoveredValue502)).spr_u25CF__u322C__u20DD_();
                        if ((recoveredValue524 ? 1 : 0) == 0) {
                           recoveredValue527 = (int)(0);
                           break joinrecoveredValue522;
                        } else {
                           recoveredValue527 = (int)(1);
                           break joinrecoveredValue522;
                        }
                     }
                     }
                     int recoveredValue528 = recoveredValue527;
                     com.spire.presentation.packages.spragba[] recoveredValue529 = new com.spire.presentation.packages.spragba[1];
                     ((java.lang.Object[])(recoveredValue529))[0] = recoveredValue502;
                     com.spire.presentation.packages.spragba[] recoveredValue530 = recoveredValue529;
                     com.spire.presentation.packages.sprrgba[] recoveredValue531 = new com.spire.presentation.packages.sprrgba[1];
                     ((java.lang.Object[])(recoveredValue531))[0] = recoveredValue505;
                     com.spire.presentation.packages.sprrgba[] recoveredValue532 = recoveredValue531;
                     java.lang.String recoveredValue533 = com.spire.presentation.packages.spragba.spr_u2590__u322C__u20DD_((com.spire.presentation.packages.spragba[])(recoveredValue530), (com.spire.presentation.packages.spragba)(recoveredValue500), (com.spire.presentation.packages.sprrgba[])(recoveredValue532), (boolean)(((0 & 1) != 0)));
                     java.lang.String recoveredValue534 = recoveredValue533;
                     com.spire.presentation.packages.spragba recoveredValue535 = recoveredValue530[0];
                     com.spire.presentation.packages.spragba recoveredValue536 = recoveredValue535;
                     com.spire.presentation.packages.sprrgba recoveredValue537 = recoveredValue532[0];
                     com.spire.presentation.packages.sprrgba recoveredValue538 = recoveredValue537;
                     com.spire.presentation.packages.sprgpaa recoveredValue539 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u252D__u3180_((com.spire.presentation.packages.sprsqaa)(recoveredValue410), (com.spire.presentation.packages.sprrgba)(recoveredValue538));
                     com.spire.presentation.packages.sprgpaa recoveredValue540 = recoveredValue539;
                     com.spire.presentation.packages.sprgpaa recoveredValue566;
                     com.spire.presentation.packages.sprpgja recoveredValue567;
                     joinrecoveredValue541: {
               if (recoveredValue378 != null) {
                        com.spire.presentation.packages.sprpgja recoveredValue542 = recoveredValue55;
                        com.spire.presentation.packages.sprhhp recoveredValue543 = ((com.spire.presentation.packages.sprgpaa)(recoveredValue540)).spr_u201C__u25A4_();
                        boolean recoveredValue544 = ((com.spire.presentation.packages.sprhhp)(recoveredValue543)).spr_u215F__u2527_();
                        com.spire.presentation.packages.sprgpaa recoveredValue555;
                        joinrecoveredValue545: {
                  if ((recoveredValue544 ? 1 : 0) != 0) {
                           recoveredValue555 = (com.spire.presentation.packages.sprgpaa)(recoveredValue540);
                           break joinrecoveredValue545;
                        } else {
                           com.spire.presentation.packages.sprgpaa recoveredValue552 = new com.spire.presentation.packages.sprgpaa((java.lang.String)((((com.spire.presentation.packages.sprgpaa)(recoveredValue540)).spr_u25A2__u00A9_())), (float)((((com.spire.presentation.packages.sprgpaa)(recoveredValue540)).spr_u2594__u25A5_())), (int)((((((com.spire.presentation.packages.sprgpaa)(recoveredValue540)).spr_u2156__u00AE_()) | 4))));
                           com.spire.presentation.packages.sprgpaa recoveredValue553 = recoveredValue552;
                           recoveredValue555 = (com.spire.presentation.packages.sprgpaa)(recoveredValue553);
                           break joinrecoveredValue545;
                        }
                        }
                        recoveredValue566 = (com.spire.presentation.packages.sprgpaa)(recoveredValue555);
               recoveredValue567 = (com.spire.presentation.packages.sprpgja)(recoveredValue542);
                        break joinrecoveredValue541;
                     } else {
                        com.spire.presentation.packages.sprpgja recoveredValue563;
                        joinrecoveredValue557: {
                  if (arg1 == null) {
                           com.spire.presentation.packages.sprpgja recoveredValue560 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u2592__u00A7_())));
                           recoveredValue563 = (com.spire.presentation.packages.sprpgja)(recoveredValue560);
                           break joinrecoveredValue557;
                        } else {
                           recoveredValue563 = (com.spire.presentation.packages.sprpgja)(arg1);
                           break joinrecoveredValue557;
                        }
                        }
                        com.spire.presentation.packages.sprpgja recoveredValue564 = recoveredValue563;
                        recoveredValue566 = (com.spire.presentation.packages.sprgpaa)(recoveredValue540);
               recoveredValue567 = (com.spire.presentation.packages.sprpgja)(recoveredValue564);
                        break joinrecoveredValue541;
                     }
                     }
                     com.spire.presentation.packages.sprphja recoveredValue568 = this.spr_u2042__u3180_((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566));
                     com.spire.presentation.packages.sprphja recoveredValue569 = recoveredValue568;
                     float recoveredValue570 = (recoveredValue373 + recoveredValue503);
                     float recoveredValue571 = recoveredValue570;
                     float recoveredValue572 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u2031_;
                     float recoveredValue573 = com.spire.presentation.packages.sprqoaa.spr_u2500__u3180_((com.spire.presentation.packages.sprgpaa)(recoveredValue566));
                     float recoveredValue574 = (recoveredValue572 - recoveredValue573);
                     short recoveredValue575 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u258D__u2513_();
                     float recoveredValue576 = (float)(recoveredValue575);
                     float recoveredValue577 = (recoveredValue576 / 100.0F);
                     short recoveredValue578 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u3028__u3180_();
                     float recoveredValue579 = (float)(recoveredValue578);
                     float recoveredValue580 = (recoveredValue577 * recoveredValue579);
                     float recoveredValue581 = (recoveredValue580 * 8.0F);
                     float recoveredValue582 = (recoveredValue574 - recoveredValue581);
                     float recoveredValue583 = recoveredValue582;
                     float recoveredValue596;
                     joinrecoveredValue584: {
               if (recoveredValue103 == 0) {
                        recoveredValue596 = (float)(recoveredValue571);
                        break joinrecoveredValue584;
                     } else {
                        float recoveredValue586 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                        float recoveredValue587 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00B6_;
                        float recoveredValue588 = (recoveredValue586 + recoveredValue587);
                        float recoveredValue589 = ((com.spire.presentation.packages.sprreba)(recoveredValue80)).spr_u00AE_;
                        float recoveredValue590 = (recoveredValue571 - recoveredValue589);
                        float recoveredValue591 = (recoveredValue588 - recoveredValue590);
                        float recoveredValue592 = ((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_();
                        float recoveredValue593 = (recoveredValue591 - recoveredValue592);
                        float recoveredValue594 = recoveredValue593;
                        recoveredValue596 = (float)(recoveredValue594);
                        break joinrecoveredValue584;
                     }
                     }
                     joinrecoveredValue597: {
               if (recoveredValue103 == recoveredValue528) {
                        boolean recoveredValue598 = ((com.spire.presentation.packages.sprbcba)(recoveredValue58)).spr_u253B__u322C__u20DD_();
                        joinrecoveredValue599: {
                  if ((recoveredValue598 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue599;
                        } else {
                           ((com.spire.presentation.packages.sprbcba)(recoveredValue58)).spr_u21C6__u322F__u20E0_((com.spire.presentation.packages.sprfrja)(arg0), (com.spire.presentation.packages.sprqoaa)(this), (boolean)(((recoveredValue103 & 1) != 0)));
                           
                           break joinrecoveredValue599;
                        }
                        }
                        if (arg1 == null) {
                           boolean recoveredValue602 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u258A__u25A2_();
                           if ((recoveredValue602 ? 1 : 0) == 0) {
                              boolean recoveredValue603 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u2542__u3180_();
                              if ((recoveredValue603 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprgeja recoveredValue605 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue596), (float)(recoveredValue583), (float)(0.0F), (float)(0.0F));
                                 ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2020__u3180_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgeja)(recoveredValue605), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.spricja)(recoveredValue567));
                                 
                                 break joinrecoveredValue597;
                              } else {
                                 com.spire.presentation.packages.sprmqja recoveredValue607 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2122_;
                                 ((com.spire.presentation.packages.sprqoaa)(this)).spr_u222B__u3181_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprmqja)(recoveredValue607), (float)(recoveredValue596), (float)(recoveredValue583));
                                 
                                 break joinrecoveredValue597;
                              }
                           } else {
                              ((com.spire.presentation.packages.sprqoaa)(this)).spr_u258D__u3180_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprpgja)(recoveredValue567), (float)(recoveredValue596), (float)(recoveredValue583));
                              
                              break joinrecoveredValue597;
                           }
                        } else {
                           com.spire.presentation.packages.sprgeja recoveredValue611 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue596), (float)(recoveredValue583), (float)(0.0F), (float)(0.0F));
                           ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2020__u3180_((com.spire.presentation.packages.sprfrja)(arg0), (java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgeja)(recoveredValue611), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.spricja)(arg1));
                           
                           break joinrecoveredValue597;
                        }
                     } else {
                        java.lang.Object recoveredValue613 = null;
                        boolean recoveredValue614 = com.spire.presentation.packages.spragba.spr_u25A0__u322C__u20DD_((com.spire.presentation.packages.spragba)(recoveredValue536), (com.spire.presentation.packages.spragba)(recoveredValue107));
                        com.spire.presentation.packages.spruyaa recoveredValue677;
                        com.spire.presentation.packages.spruyaa recoveredValue678;
                        joinrecoveredValue615: {
                  if ((recoveredValue614 ? 1 : 0) == 0) {
                           if (arg1 == null) {
                              boolean recoveredValue616 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u258A__u25A2_();
                              if ((recoveredValue616 ? 1 : 0) == 0) {
                                 boolean recoveredValue617 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u2542__u3180_();
                                 if ((recoveredValue617 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.spruyaa recoveredValue622 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprpgja)(recoveredValue567), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)), (com.spire.presentation.packages.sprldba)((com.spire.presentation.packages.sprldba.spr_u2026_)));
                                    com.spire.presentation.packages.spruyaa recoveredValue623 = recoveredValue622;
                                    recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue623);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue623);
                                    break joinrecoveredValue615;
                                 } else {
                                    com.spire.presentation.packages.spruyaa recoveredValue628 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprqoaa)(this)).spr_u2122_)), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)));
                                    com.spire.presentation.packages.spruyaa recoveredValue629 = recoveredValue628;
                                    recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue629);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue628);
                                    break joinrecoveredValue615;
                                 }
                              } else {
                                 com.spire.presentation.packages.spruyaa recoveredValue635 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprpgja)(recoveredValue567), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)), (com.spire.presentation.packages.sprldba)((com.spire.presentation.packages.sprldba.spr_u2020_)));
                                 com.spire.presentation.packages.spruyaa recoveredValue636 = recoveredValue635;
                                 recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue636);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue635);
                                 break joinrecoveredValue615;
                              }
                           } else {
                              com.spire.presentation.packages.spruyaa recoveredValue642 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprpgja)(arg1), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)), (com.spire.presentation.packages.sprldba)((com.spire.presentation.packages.sprldba.spr_u2026_)));
                              com.spire.presentation.packages.spruyaa recoveredValue643 = recoveredValue642;
                              recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue643);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue642);
                              break joinrecoveredValue615;
                           }
                        } else {
                           java.lang.String recoveredValue645 = " ";
                           boolean recoveredValue646 = ((java.lang.String)(recoveredValue645)).equals((java.lang.Object)(recoveredValue534));
                           if ((recoveredValue646 ? 1 : 0) != 0) {
                              recoveredValue677 = (com.spire.presentation.packages.spruyaa)((com.spire.presentation.packages.spruyaa)(recoveredValue613));
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)((com.spire.presentation.packages.spruyaa)(recoveredValue613));
                              break joinrecoveredValue615;
                           } else {
                              if (arg1 == null) {
                                 boolean recoveredValue648 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u258A__u25A2_();
                                 if ((recoveredValue648 ? 1 : 0) == 0) {
                                    boolean recoveredValue649 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u2542__u3180_();
                                    if ((recoveredValue649 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.spruyaa recoveredValue654 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprpgja)(recoveredValue567), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)), (com.spire.presentation.packages.sprldba)((com.spire.presentation.packages.sprldba.spr_u2026_)));
                                       com.spire.presentation.packages.spruyaa recoveredValue655 = recoveredValue654;
                                       recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue655);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue655);
                                       break joinrecoveredValue615;
                                    } else {
                                       com.spire.presentation.packages.spruyaa recoveredValue660 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprmqja)((((com.spire.presentation.packages.sprqoaa)(this)).spr_u2122_)), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)));
                                       com.spire.presentation.packages.spruyaa recoveredValue661 = recoveredValue660;
                                       recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue661);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue660);
                                       break joinrecoveredValue615;
                                    }
                                 } else {
                                    com.spire.presentation.packages.spruyaa recoveredValue667 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprpgja)(recoveredValue567), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)), (com.spire.presentation.packages.sprldba)((com.spire.presentation.packages.sprldba.spr_u2020_)));
                                    com.spire.presentation.packages.spruyaa recoveredValue668 = recoveredValue667;
                                    recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue668);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue667);
                                    break joinrecoveredValue615;
                                 }
                              } else {
                                 com.spire.presentation.packages.spruyaa recoveredValue674 = new com.spire.presentation.packages.spruyaa((java.lang.String)(recoveredValue534), (com.spire.presentation.packages.sprgpaa)(recoveredValue566), (com.spire.presentation.packages.sprpgja)(arg1), (float)(recoveredValue596), (float)(recoveredValue583), (float)((((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_())), (com.spire.presentation.packages.sprvjja)((com.spire.presentation.packages.sprqoaa.spr_u2019_)), (com.spire.presentation.packages.sprldba)((com.spire.presentation.packages.sprldba.spr_u2026_)));
                                 com.spire.presentation.packages.spruyaa recoveredValue675 = recoveredValue674;
                                 recoveredValue677 = (com.spire.presentation.packages.spruyaa)(recoveredValue675);
                  recoveredValue678 = (com.spire.presentation.packages.spruyaa)(recoveredValue674);
                                 break joinrecoveredValue615;
                              }
                           }
                        }
                        }
                        joinrecoveredValue679: {
                  if (recoveredValue678 == null) {
                           
                           break joinrecoveredValue679;
                        } else {
                           ((com.spire.presentation.packages.sprbcba)(recoveredValue58)).spr_u322C__u20DD__u322C__u20DD_((com.spire.presentation.packages.spruyaa)(recoveredValue677));
                           
                           break joinrecoveredValue679;
                        }
                        }
                        
                        break joinrecoveredValue597;
                     }
                     }
                     joinrecoveredValue683: {
               if (arg1 != null) {
                        
                        break joinrecoveredValue683;
                     } else {
                        if (((java.lang.Object)(recoveredValue567)) == ((java.lang.Object)(recoveredValue55))) {
                           
                           break joinrecoveredValue683;
                        } else {
                           ((com.spire.presentation.packages.sprpgja)(recoveredValue567)).dispose();
                           
                           break joinrecoveredValue683;
                        }
                     }
                     }
                     float recoveredValue687 = ((com.spire.presentation.packages.sprphja)(recoveredValue569)).spr_u222B__u00AC_();
                     float recoveredValue688 = (recoveredValue503 + recoveredValue687);
                     float recoveredValue689 = recoveredValue688;
                     boolean recoveredValue690 = com.spire.presentation.packages.spragba.spr_u25A0__u322C__u20DD_((com.spire.presentation.packages.spragba)(recoveredValue536), (com.spire.presentation.packages.spragba)(recoveredValue500));
                     float recoveredValue702;
                     joinrecoveredValue691: {
               if ((recoveredValue690 ? 1 : 0) == 0) {
                        recoveredValue702 = (float)(recoveredValue689);
                        break joinrecoveredValue691;
                     } else {
                        boolean recoveredValue693 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue536), (com.spire.presentation.packages.spragba)(recoveredValue494));
                        if ((recoveredValue693 ? 1 : 0) == 0) {
                           recoveredValue702 = (float)(recoveredValue689);
                           break joinrecoveredValue691;
                        } else {
                           short recoveredValue695 = ((com.spire.presentation.packages.sprsqaa)(recoveredValue410)).spr_u3028__u3180_();
                           float recoveredValue696 = (float)(recoveredValue695);
                           float recoveredValue697 = (recoveredValue371 * recoveredValue696);
                           float recoveredValue698 = (recoveredValue370 + recoveredValue697);
                           float recoveredValue699 = (recoveredValue689 + recoveredValue698);
                           float recoveredValue700 = recoveredValue699;
                           recoveredValue702 = (float)(recoveredValue700);
                           break joinrecoveredValue691;
                        }
                     }
                     }
                     boolean recoveredValue703 = com.spire.presentation.packages.spragba.spr_u2247__u322F__u20E0_((com.spire.presentation.packages.spragba)(recoveredValue536), (com.spire.presentation.packages.spragba)(recoveredValue494));
                     if ((recoveredValue703 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.spragba recoveredValue704 = (com.spire.presentation.packages.spragba)(recoveredValue536);
                        float recoveredValue705 = (float)(recoveredValue702);
                        recoveredValue502 = recoveredValue704;
                        recoveredValue503 = recoveredValue705;
                        continue looprecoveredValue504;
                     } else {
                        recoveredValue707 = (com.spire.presentation.packages.spragba)(recoveredValue536);
            recoveredValue708 = (float)(recoveredValue702);
            recoveredValue709 = (com.spire.presentation.packages.sprrgba)(recoveredValue538);
            recoveredValue710 = (int)(recoveredValue528);
            recoveredValue711 = (com.spire.presentation.packages.spragba[])(recoveredValue530);
            recoveredValue712 = (com.spire.presentation.packages.sprrgba[])(recoveredValue532);
            recoveredValue713 = (java.lang.String)(recoveredValue534);
            recoveredValue714 = (com.spire.presentation.packages.sprgpaa)(recoveredValue566);
            recoveredValue715 = (com.spire.presentation.packages.sprpgja)(recoveredValue567);
            recoveredValue716 = (com.spire.presentation.packages.sprphja)(recoveredValue569);
            recoveredValue717 = (float)(recoveredValue596);
            recoveredValue718 = (float)(recoveredValue583);
                        break loopExitrecoveredValue501;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprzcba recoveredValue724;
                  joinrecoveredValue719: {
            if (recoveredValue378 == null) {
                     recoveredValue724 = (com.spire.presentation.packages.sprzcba)(recoveredValue378);
                     break joinrecoveredValue719;
                  } else {
                     if (recoveredValue376 != recoveredValue408) {
                        recoveredValue724 = (com.spire.presentation.packages.sprzcba)(recoveredValue378);
                        break joinrecoveredValue719;
                     } else {
                        java.lang.Object recoveredValue722 = null;
                        recoveredValue724 = (com.spire.presentation.packages.sprzcba)((com.spire.presentation.packages.sprzcba)(recoveredValue722));
                        break joinrecoveredValue719;
                     }
                  }
                  }
                  if (recoveredValue375 >= recoveredValue17) {
                     int recoveredValue725 = (int)(recoveredValue375);
                     int recoveredValue726 = (int)(recoveredValue376);
                     int recoveredValue727 = (int)(recoveredValue377);
                     com.spire.presentation.packages.sprzcba recoveredValue728 = (com.spire.presentation.packages.sprzcba)(recoveredValue724);
                     com.spire.presentation.packages.spragba recoveredValue729 = (com.spire.presentation.packages.spragba)(recoveredValue707);
                     float recoveredValue730 = (float)(recoveredValue708);
                     recoveredValue375 = recoveredValue725;
                     recoveredValue376 = recoveredValue726;
                     recoveredValue377 = recoveredValue727;
                     recoveredValue378 = recoveredValue728;
                     recoveredValue379 = recoveredValue729;
                     recoveredValue380 = recoveredValue730;
                     continue looprecoveredValue381;
                  } else {
                     if (recoveredValue377 != recoveredValue408) {
                        int recoveredValue731 = (int)(recoveredValue375);
                        int recoveredValue732 = (int)(recoveredValue376);
                        int recoveredValue733 = (int)(recoveredValue377);
                        com.spire.presentation.packages.sprzcba recoveredValue734 = (com.spire.presentation.packages.sprzcba)(recoveredValue724);
                        com.spire.presentation.packages.spragba recoveredValue735 = (com.spire.presentation.packages.spragba)(recoveredValue707);
                        float recoveredValue736 = (float)(recoveredValue708);
                        recoveredValue375 = recoveredValue731;
                        recoveredValue376 = recoveredValue732;
                        recoveredValue377 = recoveredValue733;
                        recoveredValue378 = recoveredValue734;
                        recoveredValue379 = recoveredValue735;
                        recoveredValue380 = recoveredValue736;
                        continue looprecoveredValue381;
                     } else {
                        com.spire.presentation.packages.spragp recoveredValue737 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2021_;
                        java.lang.Object recoveredValue738 = ((com.spire.presentation.packages.spragp)(recoveredValue737)).spr_u253C__u250D_((int)(recoveredValue375));
                        com.spire.presentation.packages.sprzcba recoveredValue739 = (com.spire.presentation.packages.sprzcba)((java.lang.Object)(recoveredValue738));
                        int recoveredValue740 = recoveredValue375 + (1);
                        com.spire.presentation.packages.sprzcba recoveredValue741 = recoveredValue739;
                        int recoveredValue742 = ((com.spire.presentation.packages.sprzcba)(recoveredValue739)).spr_u2503__uFE34_();
                        int recoveredValue743 = recoveredValue742;
                        if (recoveredValue740 >= recoveredValue17) {
                           int recoveredValue744 = 2147483647;
                           int recoveredValue745 = (int)(recoveredValue740);
                           int recoveredValue746 = (int)(recoveredValue743);
                           int recoveredValue747 = (int)(recoveredValue744);
                           com.spire.presentation.packages.sprzcba recoveredValue748 = (com.spire.presentation.packages.sprzcba)(recoveredValue741);
                           com.spire.presentation.packages.spragba recoveredValue749 = (com.spire.presentation.packages.spragba)(recoveredValue707);
                           float recoveredValue750 = (float)(recoveredValue708);
                           recoveredValue375 = recoveredValue745;
                           recoveredValue376 = recoveredValue746;
                           recoveredValue377 = recoveredValue747;
                           recoveredValue378 = recoveredValue748;
                           recoveredValue379 = recoveredValue749;
                           recoveredValue380 = recoveredValue750;
                           continue looprecoveredValue381;
                        } else {
                           com.spire.presentation.packages.spragp recoveredValue751 = ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2021_;
                           java.lang.Object recoveredValue752 = ((com.spire.presentation.packages.spragp)(recoveredValue751)).spr_u253C__u250D_((int)(recoveredValue740));
                           com.spire.presentation.packages.sprzcba recoveredValue753 = (com.spire.presentation.packages.sprzcba)((java.lang.Object)(recoveredValue752));
                           int recoveredValue754 = ((com.spire.presentation.packages.sprzcba)(recoveredValue753)).spr_u2578__u2545_();
                           int recoveredValue755 = recoveredValue754;
                           int recoveredValue756 = (int)(recoveredValue740);
                           int recoveredValue757 = (int)(recoveredValue743);
                           int recoveredValue758 = (int)(recoveredValue755);
                           com.spire.presentation.packages.sprzcba recoveredValue759 = (com.spire.presentation.packages.sprzcba)(recoveredValue741);
                           com.spire.presentation.packages.spragba recoveredValue760 = (com.spire.presentation.packages.spragba)(recoveredValue707);
                           float recoveredValue761 = (float)(recoveredValue708);
                           recoveredValue375 = recoveredValue756;
                           recoveredValue376 = recoveredValue757;
                           recoveredValue377 = recoveredValue758;
                           recoveredValue378 = recoveredValue759;
                           recoveredValue379 = recoveredValue760;
                           recoveredValue380 = recoveredValue761;
                           continue looprecoveredValue381;
                        }
                     }
                  }
               }
            }
            }
            boolean recoveredValue768 = ((com.spire.presentation.packages.sprbcba)(recoveredValue58)).spr_u253B__u322C__u20DD_();
            joinrecoveredValue769: {
      if ((recoveredValue768 ? 1 : 0) == 0) {
               
               break joinrecoveredValue769;
            } else {
               ((com.spire.presentation.packages.sprbcba)(recoveredValue58)).spr_u21C6__u322F__u20E0_((com.spire.presentation.packages.sprfrja)(arg0), (com.spire.presentation.packages.sprqoaa)(this), (boolean)(((recoveredValue103 & 1) != 0)));
               
               break joinrecoveredValue769;
            }
            }
            int recoveredValue772 = recoveredValue69 + (1);
            com.spire.presentation.packages.sprjkba recoveredValue773 = recoveredValue97;
            com.spire.presentation.packages.sprjkba recoveredValue774 = (com.spire.presentation.packages.sprjkba)(recoveredValue773);
            int recoveredValue775 = (int)(recoveredValue154);
            int recoveredValue776 = (int)(recoveredValue296);
            int recoveredValue777 = (int)(recoveredValue762);
            int recoveredValue778 = (int)(recoveredValue763);
            int recoveredValue779 = (int)(recoveredValue764);
            int recoveredValue780 = (int)(recoveredValue155);
            com.spire.presentation.packages.sprzcba recoveredValue781 = (com.spire.presentation.packages.sprzcba)(recoveredValue765);
            int recoveredValue782 = (int)(recoveredValue772);
            int recoveredValue783 = (int)(recoveredValue772);
            recoveredValue61 = recoveredValue774;
            recoveredValue62 = recoveredValue775;
            recoveredValue63 = recoveredValue776;
            recoveredValue64 = recoveredValue777;
            recoveredValue65 = recoveredValue778;
            recoveredValue66 = recoveredValue779;
            recoveredValue67 = recoveredValue780;
            recoveredValue68 = recoveredValue781;
            recoveredValue69 = recoveredValue782;
            recoveredValue70 = recoveredValue783;
            continue looprecoveredValue71;
         }
      }
      }
      ((com.spire.presentation.packages.sprqoaa)(this)).spr_u2538__u3180_();
      return;
   }

   public void spr_u2538__u3180_/* $VF was: spr┸ㆀ */() {
      this.spr_u00A7_ = null;
      this.spr_u2031_ = null;
      this.spr_u2013_ = null;
      this.spr_u2042_ = null;
      this.spr_u2020_ = null;
      this.spr_u203B_ = null;
   }

   public static float spr_u25A2__u3180_/* $VF was: spr▢ㆀ */(sprjkba sprjkba, float f) {
      return Math.max(spr_u253E__u3180_/* $VF was: spr┾ㆀ */(sprjkba) + f, spr_u322E__u20DE__u3180_/* $VF was: spr㈮⃞ㆀ */(sprjkba));
   }

   public void spr_u2020__u3180_/* $VF was: spr†ㆀ */(sprfrja sprfrja, String s, sprgeja sprgeja, sprgpaa sprgpaa, spricja spricja) {
      if (sprgpaa.spr_u2159__u25A5_/* $VF was: spr⅙▥ */(s, 0, s.length()) == s.length()) {
         this.spr_u2587__u3180_/* $VF was: spr▇ㆀ */(sprfrja, s, sprgeja, sprgpaa, spricja);
      } else {
         String[] a;
         sprgpaa[] asprgpaa1 = new sprgpaa[(a = spritaa.spr_u251B__u25A4_/* $VF was: spr┛▤ */(sprgpaa.spr_u25A2__u00A9_/* $VF was: spr▢© */(), (byte)-1)).length + 1];
         boolean flag = true;
         sprgpaa[] ax = asprgpaa1;
         asprgpaa1[0] = sprgpaa;
         int i = 0;
         int j = 0;
         float f = 0.0F;

         label63:
         while (true) {
            for (int k = j; k < s.length(); k = j) {
               int l = i;

               while (l < s.length() && s.charAt(i) != 8238 && s.charAt(i) != 8237) {
                  l = ++i;
               }

               if (j < i) {
                  f += this.spr_uFE3B__u3180_/* $VF was: spr︻ㆀ */(
                     sprfrja,
                     s,
                     0,
                     j,
                     i - j,
                     new sprgeja(
                        sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f,
                        sprgeja.spr_u3181_(),
                        sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f,
                        sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                     ),
                     0,
                     ax,
                     a,
                     spricja
                  );
               }

               j = i;
               int i1 = i;

               while (i1 < s.length() && s.charAt(i) != 8236) {
                  i1 = ++i;
               }

               if (i < s.length()) {
                  i++;
               }

               if (j >= i) {
                  continue label63;
               }

               byte b0;
               int j1;
               if (s.charAt(j) == 8238) {
                  b0 = -1;
                  j1 = j;
               } else {
                  b0 = 1;
                  j1 = j;
               }

               this.spr_uFE3B__u3180_/* $VF was: spr︻ㆀ */(sprfrja, s, b0, j1 + 1, i - j - 2, sprgeja, 0, ax, a, spricja);
               j = i;
            }

            return;
         }
      }
   }

   public sprgpaa spr_u257A__u3180_/* $VF was: spr╺ㆀ */(sprsqaa sprsqaa) {
      if (sprsqaa != this.spr_u2031_) {
         this.spr_u2031_ = sprsqaa;
         this.spr_u2020_ = this.spr_u222E__u3181_/* $VF was: spr∮ㆁ */(sprsqaa, sprsqaa.spr_u2503__u322E__u20DE_/* $VF was: spr┃㈮⃞ */(), 1.0F, false, this.spr_u2018_.spr_u203B__u322C__u20DD_/* $VF was: spr※㈬⃝ */());
      }

      return this.spr_u2020_;
   }

   public static float spr_u2158__u25A2_/* $VF was: spr⅘▢ */(sprsqaa sprsqaa) {
      float f = 6.0F;
      return sprsqaa.spr_u3028__u3180_() <= 0 ? 10.0F * f : sprsqaa.spr_u3028__u3180_() * f;
   }

   public static float spr_u253E__u3180_/* $VF was: spr┾ㆀ */(sprjkba sprjkba) {
      return sprrgga.spr_u00AE__u203B__uFEFF__u2014_/* $VF was: spr®※﻿— */(sprjkba.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */(), sprjkba.spr_u2511__u258F_/* $VF was: spr┑▏ */());
   }

   public void spr_u258D__u3180_/* $VF was: spr▍ㆀ */(sprfrja sprfrja, String s, sprgpaa sprgpaa, sprpgja sprpgja, float f, float f1) throws NoninvertibleTransformException {
      sprpgja sprpgjax = sprpgja.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u25D1__u2508_/* $VF was: spr◑┈ */() < 0.5
         ? new sprpgja(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */())
         : new sprpgja(sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(0, 0, 0, 70));
      this.spr_u2020__u3180_/* $VF was: spr†ㆀ */(
         sprfrja,
         s,
         new sprgeja(
            f + this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 20.0F,
            f1 + this.spr_u233A__u3180_/* $VF was: spr⌺ㆀ */().spr_u3181_() * sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */() * 1.6F / 20.0F,
            0.0F,
            0.0F
         ),
         sprgpaa,
         sprpgjax
      );
      this.spr_u2020__u3180_/* $VF was: spr†ㆀ */(sprfrja, s, new sprgeja(f, f1, 0.0F, 0.0F), sprgpaa, sprpgja);
   }

   public sprgpaa spr_u2519__u3180_/* $VF was: spr┙ㆀ */(sprsqaa sprsqaa) {
      if (sprsqaa != this.spr_u2013_) {
         int a;
         if ((a = (this.spr_u2013_ = sprsqaa).spr_u2533__u3181_/* $VF was: spr┳ㆁ */()) < 0) {
            a = sprsqaa.spr_u253C__u251C_/* $VF was: spr┼├ */();
         }

         this.spr_u203B_ = this.spr_u222E__u3181_/* $VF was: spr∮ㆁ */(sprsqaa, a, 1.0F, false, this.spr_u2018_.spr_u2157__u322E__u20DE_/* $VF was: spr⅗㈮⃞ */());
      }

      return this.spr_u203B_;
   }

   public sprgpaa spr_u2243__u3181_/* $VF was: spr≃ㆁ */(sprjkba sprjkba) throws sprftaa {
      sprsqaa a;
      sprsqaa sprsqaax = a = sprjkba.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2534_/* $VF was: spr┴ */(0);
      String ax = sprsqaax.spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
      sprsqaax.spr_u2523__u3180_/* $VF was: spr┣ㆀ */("");
      sprgpaa sprgpaa;
      sprsqaa sprsqaaxx;
      if (sprjkba.spr_u252E__u3181_/* $VF was: spr┮ㆁ */() && sprjkba.spr_u252D__u322E__u20DE_/* $VF was: spr┭㈮⃞ */() == sprjbba.spr_u2031_) {
         sprgpaa = this.spr_u222E__u3181_/* $VF was: spr∮ㆁ */(
            a, sprjkba.spr_u215A__u3181_/* $VF was: spr⅚ㆁ */(), sprjkba.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */() / 100.0F, true, this.spr_u2018_.spr_u2102__u322D__u20DF_/* $VF was: sprℂ㈭⃟ */()
         );
         sprsqaaxx = a;
      } else {
         sprgpaa = this.spr_u222E__u3181_/* $VF was: spr∮ㆁ */(
            a, a.spr_u253C__u251C_/* $VF was: spr┼├ */(), sprjkba.spr_u251C__u322E__u20DE_/* $VF was: spr├㈮⃞ */() / 100.0F, false, this.spr_u2018_.spr_u2102__u322D__u20DF_/* $VF was: sprℂ㈭⃟ */()
         );
         sprsqaaxx = a;
      }

      sprsqaaxx.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(ax);
      if (sprgpaa.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u215F__u2527_/* $VF was: spr⅟┧ */()) {
         int axx = sprgpaa.spr_u2156__u00AE_/* $VF was: spr⅖® */();
         axx -= 4;
         return new sprgpaa(sprgpaa.spr_u25A2__u00A9_/* $VF was: spr▢© */(), sprgpaa.spr_u2583__u25A5_/* $VF was: spr▃▥ */(), axx);
      } else {
         return sprgpaa;
      }
   }

   public static sprgpaa spr_u2518__u2520_/* $VF was: spr┘┠ */(String s, float f, int i) {
      String s1 = s.toLowerCase();
      sprpcba a;
      if ((a = (sprpcba)spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1)) != null) {
         i = a.spr_u222E__u322D__u20DF_/* $VF was: spr∮㈭⃟ */(i);
      }

      return new sprgpaa(s, f, i);
   }

   private static float spr_u2533__u3180_(int space, float lineHeight, int defaultPercentage) {
      if (space >= 0) {
         return lineHeight * (float)space / 100.0F;
      } else {
         return space < -1 ? (float)(-space) : lineHeight * (float)defaultPercentage / 100.0F;
      }
   }

   private static void spr_u215E__u3180_(sprwvn tabs, sprssaa lastTabAlignment, spragba lastTabIterator, float lastTabX, float beforeTabX, float delimeterX, float maxWidth, float[] currentX) {
      if (lastTabAlignment != sprssaa.spr_u2020_) {
         float a;
         float var10000;
         label35: {
            a = beforeTabX;
            switch (spruqaa.spr_u203C_[lastTabAlignment.ordinal()]) {
               case 1:

                  var10000 = a = lastTabX - (currentX[0] - beforeTabX);
                  break label35;
               case 2:
                  if ((a = lastTabX - (currentX[0] - beforeTabX) / 2.0F) + (currentX[0] - beforeTabX) > maxWidth) {
                     var10000 = a = maxWidth - (currentX[0] - beforeTabX);
                     break label35;
                  }
                  break;
               case 3:
                  if ((a = lastTabX - (delimeterX - beforeTabX)) + (currentX[0] - beforeTabX) > maxWidth) {
                     a = maxWidth - (currentX[0] - beforeTabX);
                  }
            }

            var10000 = a;
         }

         if (var10000 < beforeTabX) {
            a = beforeTabX;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_(tabs, new sprbpaa(lastTabIterator, a));
         currentX[0] += a - beforeTabX;
      }
   }

private /* synthetic */ sprphja spr_u2042__u3180_(String text, sprgpaa fw) {
        if (text == null) {
            return new sprphja(0.0f, 0.0f);
        }
        String string = text;
        if (fw.spr_u2159__u25A5_(string, 0, string.length()) == text.length()) {
            return this.spr_u2447__u3181_(text, fw);
        }
        String[] a = spritaa.spr_u251B__u25A4_(fw.spr_u25A2__u00A9_(), (byte)-1);
        sprgpaa[] sprgpaaArray = new sprgpaa[a.length + 1];
        sprgpaa[] a2 = sprgpaaArray;
        sprgpaaArray[0] = fw;
        int a3 = 0;
        int a4 = 0;
        float a5 = 0.0f;
        float a6 = 0.0f;
        block0: while (true) {
            int n = a4;
            while (n < text.length()) {
                sprphja a7;
                int n2 = a3;
                while (n2 < text.length() && text.charAt(a3) != '\u202e' && text.charAt(a3) != '\u202d') {
                    n2 = ++a3;
                }
                if (a4 < a3) {
                    int n3 = a4;
                    a7 = this.spr_u21C6__u3181_(text, n3, a3 - n3, 0, a2, a);
                    a5 += a7.spr_u222B__u00AC_();
                    if (a7.spr_u2525__uFEFF__u2014_() > a6) {
                        a6 = a7.spr_u2525__uFEFF__u2014_();
                    }
                }
                a4 = a3;
                int n4 = a3;
                while (n4 < text.length() && text.charAt(a3) != '\u202c') {
                    n4 = ++a3;
                }
                if (a3 < text.length()) {
                    ++a3;
                }
                if (a4 >= a3) continue block0;
                a7 = this.spr_u21C6__u3181_(text, a4 + 1, a3 - a4 - 2, 0, a2, a);
                a5 += a7.spr_u222B__u00AC_();
                if (a7.spr_u2525__uFEFF__u2014_() > a6) {
                    a6 = a7.spr_u2525__uFEFF__u2014_();
                }
                n = a4 = a3;
            }
            break;
        }
        return new sprphja(a5, a6);
    }

private /* synthetic */ sprphja spr_u25A9__u3180_(spragba tabIterator, float position, sprssaa[] tabAlign) throws sprftaa {
        int a;
        spragba spragba2 = tabIterator;
        sprjkba a2 = spragba2.spr_u2535__u00A9_();
        tabAlign[0] = sprssaa.spr_u2020_;
        float a3 = spragba2.spr_u2535__u00A9_().spr_u3180__u25A2_();
        if (this.spr_uFE3C_ == null) {
            if (position < (float)a2.spr_u322E__u20DE__u258F_()) {
                return new sprphja((float)a2.spr_u322E__u20DE__u258F_() - position, this.spr_u322B__u20E1__u3180_(tabIterator.spr_u25D0__u322C__u20DD_()).spr_u2583__u25A5_() * 1.6f);
            }
            return new sprphja((float)Math.floor(1.0f + position / a3) * a3 - position, this.spr_u322B__u20E1__u3180_(tabIterator.spr_u25D0__u322C__u20DD_()).spr_u2583__u25A5_() * 1.6f);
        }
        int n = a = 0;
        while (n < this.spr_uFE3C_.spr_u2593__u00AC_() && (float)this.spr_uFE3C_.spr_u2534_(a).spr_u25A6_() <= position) {
            n = ++a;
        }
        if (a < this.spr_uFE3C_.spr_u2593__u00AC_()) {
            if (position < (float)a2.spr_u322E__u20DE__u258F_() && this.spr_uFE3C_.spr_u2534_(a).spr_u25A6_() > a2.spr_u322E__u20DE__u258F_()) {
                return new sprphja((float)a2.spr_u322E__u20DE__u258F_() - position, this.spr_u322B__u20E1__u3180_(tabIterator.spr_u25D0__u322C__u20DD_()).spr_u2583__u25A5_() * 1.6f);
            }
            tabAlign[0] = this.spr_uFE3C_.spr_u2534_(a).spr_u2525__u2592_();
            return new sprphja((float)this.spr_uFE3C_.spr_u2534_(a).spr_u25A6_() - position, this.spr_u322B__u20E1__u3180_(tabIterator.spr_u25D0__u322C__u20DD_()).spr_u2583__u25A5_() * 1.6f);
        }
        if (position < (float)a2.spr_u322E__u20DE__u258F_()) {
            return new sprphja((float)a2.spr_u322E__u20DE__u258F_() - position, this.spr_u322B__u20E1__u3180_(tabIterator.spr_u25D0__u322C__u20DD_()).spr_u2583__u25A5_() * 1.6f);
        }
        return new sprphja((float)Math.floor(1.0f + position / a3) * a3 - position, this.spr_u322B__u20E1__u3180_(tabIterator.spr_u25D0__u322C__u20DD_()).spr_u2583__u25A5_() * 1.6f);
    }

   private sprphja spr_u2447__u3181_(String str, sprgpaa fw) {
      if (str.length() > 2 && str.charAt(0) == 8237 && str.charAt(str.length() - 1) == 8236) {
         str = str.substring(1, 1 + (str.length() - 2));
      }

      return sprmkba.spr_u2511__u322B__u20E1_(fw.spr_u201C__u25A4_(), str);
   }

private /* synthetic */ float spr_uFE3B__u3180_(sprfrja gr, String text, int forcedDirection, int startIndex, int length, sprgeja target, int textParamIndex, sprgpaa[] fontCache, String[] substituteNames, spricja brush) {
        sprgpaa a = fontCache[textParamIndex];
        if (a == null) {
            fontCache[textParamIndex] = a = new sprgpaa(substituteNames[textParamIndex - 1], fontCache[0].spr_u2583__u25A5_(), fontCache[0].spr_u2156__u00AE_());
        }
        int a2 = startIndex + length;
        float a3 = target.spr_u2546__uFEFF__u2014_();
        float a4 = 0.0f;
        while (startIndex < a2) {
            int n;
            sprphja a5;
            String a6;
            int n2 = startIndex;
            int a7 = a.spr_u2159__u25A5_(text, n2, a2 - n2);
            if (startIndex < a7) {
                int n3;
                if (startIndex > 0 && text.charAt(startIndex - 1) == '\u200d') {
                    --startIndex;
                }
                if (forcedDirection == 0) {
                    int n4 = startIndex;
                    a6 = text.substring(n4, n4 + (a7 - n4));
                    sprqoaa sprqoaa2 = this;
                    a5 = sprqoaa2.spr_u2447__u3181_(a6, a);
                    a4 += a5.spr_u222B__u00AC_();
                    sprqoaa2.spr_u2587__u3180_(gr, a6, new sprgeja(a3, target.spr_u3181_(), a5.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a, brush);
                    a3 += a5.spr_u222B__u00AC_();
                    n3 = a7;
                } else {
                    if (forcedDirection > 0) {
                        Object[] objectArray = new Object[1];
                        int n5 = startIndex;
                        objectArray[0] = text.substring(n5, n5 + (a7 - n5));
                        String a8 = sprraia.spr_u215C__u2031__uFEFF__u2014_(spradi.spr_u2156__u201C_("\u2038,%*\u2039"), objectArray);
                        sprqoaa sprqoaa3 = this;
                        a5 = sprqoaa3.spr_u2447__u3181_(a8, a);
                        a4 += a5.spr_u222B__u00AC_();
                        sprqoaa3.spr_u2587__u3180_(gr, a8, new sprgeja(a3, target.spr_u3181_(), a5.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a, brush);
                        a3 += a5.spr_u222B__u00AC_();
                    }
                    n3 = startIndex = a7;
                }
            }
            if (startIndex >= a2) continue;
            int n6 = startIndex;
            a7 = a.spr_u3181__u25A5_(text, n6, a2 - n6);
            if (textParamIndex + 1 < fontCache.length) {
                int n7 = startIndex;
                float a9 = this.spr_uFE3B__u3180_(gr, text, forcedDirection, n7, a7 - n7, new sprgeja(a3, target.spr_u3181_(), target.spr_u222B__u00AC_() - a4, target.spr_u2525__uFEFF__u2014_()), textParamIndex + 1, fontCache, substituteNames, brush);
                a3 += a9;
                a4 += a9;
                n = a7;
            } else if (forcedDirection == 0) {
                int n8 = startIndex;
                a6 = text.substring(n8, n8 + (a7 - n8));
                sprqoaa sprqoaa4 = this;
                a5 = sprqoaa4.spr_u2447__u3181_(a6, fontCache[0]);
                a4 += a5.spr_u222B__u00AC_();
                sprqoaa4.spr_u2587__u3180_(gr, a6, new sprgeja(a3, target.spr_u3181_(), a5.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a, brush);
                a3 += a5.spr_u222B__u00AC_();
                n = a7;
            } else {
                if (forcedDirection > 0) {
                    Object[] objectArray = new Object[1];
                    int n9 = startIndex;
                    objectArray[0] = text.substring(n9, n9 + (a7 - n9));
                    a6 = sprraia.spr_u215C__u2031__uFEFF__u2014_(sprzmg.spr_u2156__u201C_("\u2071)l/\u2070"), objectArray);
                    sprqoaa sprqoaa5 = this;
                    a5 = sprqoaa5.spr_u2447__u3181_(a6, fontCache[0]);
                    a4 += a5.spr_u222B__u00AC_();
                    sprqoaa5.spr_u2587__u3180_(gr, a6, new sprgeja(a3, target.spr_u3181_(), a5.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a, brush);
                    a3 += a5.spr_u222B__u00AC_();
                }
                n = a7;
            }
            startIndex = n;
        }
        return a4;
    }

private /* synthetic */ sprphja spr_u21C6__u3181_(String text, int startIndex, int length, int cacheIndex, sprgpaa[] fontsCache, String[] substituteNames) {
        sprgpaa a = fontsCache[cacheIndex];
        if (a == null) {
            fontsCache[cacheIndex] = a = new sprgpaa(substituteNames[cacheIndex - 1], fontsCache[0].spr_u2583__u25A5_(), fontsCache[0].spr_u2156__u00AE_());
        }
        int a2 = startIndex + length;
        float a3 = 0.0f;
        float a4 = 0.0f;
        while (startIndex < a2) {
            sprphja a5;
            Object a6;
            int n = startIndex;
            int a7 = a.spr_u2159__u25A5_(text, n, a2 - n);
            if (startIndex < a7) {
                int n2 = startIndex;
                a6 = text.substring(n2, n2 + (a7 - n2));
                a5 = this.spr_u2447__u3181_((String)a6, a);
                a3 += a5.spr_u222B__u00AC_();
                startIndex = a7;
            }
            if (startIndex >= a2) continue;
            int n3 = startIndex;
            a7 = a.spr_u3181__u25A5_(text, n3, a2 - n3);
            if (cacheIndex + 1 < fontsCache.length) {
                int n4 = startIndex;
                a6 = this.spr_u21C6__u3181_(text, n4, a7 - n4, cacheIndex + 1, fontsCache, substituteNames);
                a3 += ((sprphja)a6).spr_u222B__u00AC_();
                if (a4 < ((sprphja)a6).spr_u2525__uFEFF__u2014_()) {
                    a4 = ((sprphja)a6).spr_u2525__uFEFF__u2014_();
                }
            } else {
                int n5 = startIndex;
                a6 = text.substring(n5, n5 + (a7 - n5));
                a5 = this.spr_u2447__u3181_((String)a6, fontsCache[0]);
                a3 += a5.spr_u222B__u00AC_();
                if (a4 < a5.spr_u2525__uFEFF__u2014_()) {
                    a4 = a5.spr_u2525__uFEFF__u2014_();
                }
                this.spr_u2447__u3181_((String)a6, a);
            }
            startIndex = a7;
        }
        return new sprphja(a3, a4);
    }

    private /* synthetic */ spragba spr_u2156__u25A2_(spragba begin, spragba end, float width) throws Exception {
        spragba spragba2 = begin;
        sprsqaa a = spragba2.spr_u25D0__u322C__u20DD_();
        boolean a2 = spragba2.spr_u2535__u00A9_().spr_u258D__u2545_();
        boolean a3 = false;
        sprgpaa a4 = this.spr_u322B__u20E1__u3180_(a);
        spragba a5 = spragba2;
        if (spragba.spr_u2247__u322F__u20E0_(spragba2, end) && a5.spr_u2516__u2531_() == '\t') {
            a5.spr_u258A__u00AC_();
        }
        spragba spragba3 = a5;
        while (spragba.spr_u2247__u322F__u20E0_(spragba3, end)) {
            boolean a6;
            String a7 = sprraia.spr_u203C__u222B__uFEFF__u2014_(a5.spr_u2516__u2531_(), 1);
            width -= this.spr_u2042__u3180_(a7, a4).spr_u222B__u00AC_();
            boolean bl = a6 = a2 && sprtyaa.spr_u250C__u25A5_(a5.spr_u2516__u2531_());
            if (width < 0.0f) {
                if (!a6) break;
                if (a3) {
                    spragba spragba4 = a5;
                    spragba4.spr_u233B__u322C__u20DD_();
                    return spragba4;
                }
            }
            a3 = a6;
            spragba spragba5 = a5;
            spragba3 = spragba5;
            spragba5.spr_u258A__u00AC_();
        }
        return a5;
    }


    private /* synthetic */ float spr_u2581__u3180_(sprdtz canvas, String text, int forcedDirection, int startIndex, int length, sprgeja target, int textParamIndex, spreoaa[] textParamCache, String[] substituteNames, sprwvn rtlRenderOpsStack) throws Exception {
        spreoaa a = textParamCache[textParamIndex];
        if (a == null) {
            textParamCache[textParamIndex] = a = (spreoaa)textParamCache[0].spr_u322E__u20DE__u2013_();
            a.spr_u2553__u250E_(substituteNames[textParamIndex - 1]);
        }
        sprgpaa a2 = a.spr_u2517__u3180_();
        int a3 = startIndex + length;
        float a4 = target.spr_u2546__uFEFF__u2014_();
        float a5 = 0.0f;
        while (startIndex < a3) {
            int n;
            sprphja a6;
            String a7;
            int n2 = startIndex;
            int a8 = a2.spr_u2159__u25A5_(text, n2, a3 - n2);
            if (startIndex < a8) {
                int n3;
                if (startIndex > 0 && text.charAt(startIndex - 1) == '\u200d') {
                    --startIndex;
                }
                if (forcedDirection == 0) {
                    int n4 = startIndex;
                    a7 = text.substring(n4, n4 + (a8 - n4));
                    sprqoaa sprqoaa2 = this;
                    a6 = sprqoaa2.spr_u2447__u3181_(a7, a.spr_u2517__u3180_());
                    a5 += a6.spr_u222B__u00AC_();
                    sprqoaa2.spr_u2501__u3180_(canvas, a7, new sprgeja(a4, target.spr_u3181_(), a6.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a);
                    a4 += a6.spr_u222B__u00AC_();
                    n3 = a8;
                } else if (forcedDirection > 0) {
                    Object[] objectArray = new Object[1];
                    int n5 = startIndex;
                    objectArray[0] = text.substring(n5, n5 + (a8 - n5));
                    String a9 = sprraia.spr_u215C__u2031__uFEFF__u2014_(sprzmg.spr_u2156__u201C_("\u2071)l/\u2070"), objectArray);
                    sprqoaa sprqoaa3 = this;
                    a6 = sprqoaa3.spr_u2447__u3181_(a9, a.spr_u2517__u3180_());
                    a5 += a6.spr_u222B__u00AC_();
                    sprqoaa3.spr_u2501__u3180_(canvas, a9, new sprgeja(a4, target.spr_u3181_(), a6.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a);
                    a4 += a6.spr_u222B__u00AC_();
                    n3 = a8;
                } else {
                    sprovja.spr_u2122__u2446__uFEFF__u2014_(rtlRenderOpsStack, new sprvpaa(text, startIndex, a8, a));
                    n3 = startIndex = a8;
                }
            }
            if (startIndex >= a3) continue;
            int n6 = startIndex;
            a8 = a2.spr_u3181__u25A5_(text, n6, a3 - n6);
            if (textParamIndex + 1 < textParamCache.length) {
                int n7 = startIndex;
                float a10 = this.spr_u2581__u3180_(canvas, text, forcedDirection, n7, a8 - n7, new sprgeja(a4, target.spr_u3181_(), target.spr_u222B__u00AC_() - a5, target.spr_u2525__uFEFF__u2014_()), textParamIndex + 1, textParamCache, substituteNames, rtlRenderOpsStack);
                a4 += a10;
                a5 += a10;
                n = a8;
            } else if (forcedDirection == 0) {
                int n8 = startIndex;
                a7 = text.substring(n8, n8 + (a8 - n8));
                sprqoaa sprqoaa4 = this;
                a6 = sprqoaa4.spr_u2447__u3181_(a7, textParamCache[0].spr_u2517__u3180_());
                a5 += a6.spr_u222B__u00AC_();
                sprqoaa4.spr_u2501__u3180_(canvas, a7, new sprgeja(a4, target.spr_u3181_(), a6.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a);
                a4 += a6.spr_u222B__u00AC_();
                n = a8;
            } else if (forcedDirection > 0) {
                Object[] objectArray = new Object[1];
                int n9 = startIndex;
                objectArray[0] = text.substring(n9, n9 + (a8 - n9));
                a7 = sprraia.spr_u215C__u2031__uFEFF__u2014_(spradi.spr_u2156__u201C_("\u2038,%*\u2039"), objectArray);
                sprqoaa sprqoaa5 = this;
                a6 = sprqoaa5.spr_u2447__u3181_(a7, textParamCache[0].spr_u2517__u3180_());
                a5 += a6.spr_u222B__u00AC_();
                sprqoaa5.spr_u2501__u3180_(canvas, a7, new sprgeja(a4, target.spr_u3181_(), a6.spr_u222B__u00AC_(), target.spr_u2525__uFEFF__u2014_()), a);
                a4 += a6.spr_u222B__u00AC_();
                n = a8;
            } else {
                sprovja.spr_u2122__u2446__uFEFF__u2014_(rtlRenderOpsStack, new sprvpaa(text, startIndex, a8, a));
                n = a8;
            }
            startIndex = n;
        }
        return a5;
    }


private /* synthetic */ void spr_u2501__u3180_(sprdtz canvas, String text, sprgeja target, spreoaa textParam) throws Exception {
        canvas.spr_u2507__u25A1_(text, target, textParam);
    }

private /* synthetic */ void spr_u2587__u3180_(sprfrja gr, String text, sprgeja target, sprgpaa font, spricja brush) {
        if (text.length() > 2 && text.charAt(0) == '\u202d') {
            String string = text;
            if (string.charAt(string.length() - 1) == '\u202c') {
                int a;
                sprgeja sprgeja2 = target;
                float a2 = sprgeja2.spr_u2546__uFEFF__u2014_();
                float a3 = sprgeja2.spr_u3181_();
                sprhhp a4 = font.spr_u250B__u00AC_();
                sprsuja a5 = new sprsuja(a2, a3);
                int n = a = 1;
                while (n < text.length() - 1) {
                    int n2 = a++;
                    String string2 = text.substring(n2, n2 + 1);
                    String a6 = string2;
                    gr.spr_u257E__u232E__uFEFF__u2014_((String)a6, new sprklja(a4.spr_u2543__u250E_(), a4.spr_u252F__u2013_(), a4.spr_u2156__u00AE_()), brush, a2, a3, spr_u2019_);
                    a2 += sprmkba.spr_u2511__u322B__u20E1_(font.spr_u201C__u25A4_(), (String)a6).spr_u222B__u00AC_();
                    n = a;
                }
                return;
            }
        }
        gr.spr_u251D__u2339__uFEFF__u2014_(text, new sprklja(font.spr_u25A2__u00A9_(), font.spr_u2594__u25A5_(), font.spr_u2156__u00AE_()), brush, target, spr_u2019_);
    }


private /* synthetic */ void spr_u2328__u3180_(sprdtz canvas, String text, sprgeja target, spreoaa textParam) throws Exception {
        String string = text;
        if (textParam.spr_u2517__u3180_().spr_u2159__u25A5_(string, 0, string.length()) == text.length()) {
            this.spr_u2501__u3180_(canvas, text, target, textParam);
            return;
        }
        String[] a = spritaa.spr_u251B__u25A4_(textParam.spr_u215A__u00A9_(), textParam.spr_u2584__u25A2_());
        spreoaa[] spreoaaArray = new spreoaa[a.length + 1];
        spreoaa[] a2 = spreoaaArray;
        spreoaaArray[0] = textParam;
        int a3 = 0;
        int a4 = 0;
        float a5 = 0.0f;
        while (a4 < text.length()) {
            int n;
            int n2;
            int n3 = a3;
            while (n3 < text.length() && text.charAt(a3) != '\u202e' && text.charAt(a3) != '\u202d') {
                n3 = ++a3;
            }
            if (a4 < a3) {
                int n4 = a4;
                a5 += this.spr_u2581__u3180_(canvas, text, 0, n4, a3 - n4, new sprgeja(target.spr_u2546__uFEFF__u2014_() + a5, target.spr_u3181_(), target.spr_u222B__u00AC_() - a5, target.spr_u2525__uFEFF__u2014_()), 0, a2, a, null);
            }
            a4 = a3;
            int n5 = a3;
            while (n5 < text.length() && text.charAt(a3) != '\u202c') {
                n5 = ++a3;
            }
            if (a3 < text.length()) {
                ++a3;
            }
            if (a4 >= a3) continue;
            sprwvn a6 = new sprwvn();
            String string2 = text;
            if (string2.charAt(a4) == '\u202e') {
                n2 = -1;
                n = a4;
            } else {
                n2 = 1;
                n = a4;
            }
            this.spr_u2581__u3180_(canvas, string2, n2, n + 1, a3 - a4 - 2, target, 0, a2, a, a6);
            a4 = a3;
            sprwvn sprwvn2 = a6;
            while (sprwvn2.size() > 0) {
                sprvpaa a7;
                sprwvn sprwvn3 = a6;
                sprvpaa sprvpaa2 = (sprvpaa)sprwvn3.get(sprwvn3.size() - 1);
                a7 = sprvpaa2;
                sprwvn sprwvn4 = a6;
                sprwvn4.remove(sprwvn4.size() - 1);
                Object[] objectArray = new Object[1];
                sprvpaa v12 = a7;
                sprvpaa v13 = a7;
                objectArray[0] = v12.spr_u203C_.substring(v12.spr_u2026_, v13.spr_u2026_ + (v13.spr_u2031_ - a7.spr_u2026_));
                String a8 = sprraia.spr_u215C__u2031__uFEFF__u2014_(spradi.spr_u2156__u201C_("\u203b,%*\u2039"), objectArray);
                sprqoaa sprqoaa2 = this;
                sprphja a9 = sprqoaa2.spr_u2447__u3181_(a8, a2[0].spr_u2517__u3180_());
                sprqoaa2.spr_u2501__u3180_(canvas, a8, new sprgeja(target.spr_u2546__uFEFF__u2014_() + a5, target.spr_u3181_(), target.spr_u222B__u00AC_() - a5, target.spr_u2525__uFEFF__u2014_()), a7.spr_u201D_);
                a5 += a9.spr_u222B__u00AC_();
                sprwvn2 = a6;
            }
        }
    }
}
