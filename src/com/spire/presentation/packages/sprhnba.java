package com.spire.presentation.packages;

public class sprhnba implements sprxca {
   private sprsnba spr_u00B6_;
   private sprlmba spr_u201C_;
   private Object spr_u2018_;
   private sprtfba spr_u2020_ = sprtfba.spr_u2122_;
   private sprpbba spr_u2026_ = sprpbba.spr_u2031_;
   public boolean spr_u203C_;
   private sprwoba spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2538__u00A7_/* $VF was: spr┸§ */(sprtfba sprtfba) {
      this.spr_u2020_ = sprtfba;
   }

   public void spr_uFE3B__u3004_/* $VF was: spr︻〄 */(int i) {
      if (this.spr_u2159__u00A7_/* $VF was: spr⅙§ */() == sprtfba.spr_u2122_) {
         sprxaa a;
         float f;
         sprhnba sprhnba;
         if ((a = this.spr_u201C_.spr_u2243__u2026_/* $VF was: spr≃… */()) == null) {
            f = 96.0F;
            sprhnba = this;
         } else {
            f = a.spr_u2500__u00B6_/* $VF was: spr─¶ */();
            sprhnba = this;
         }

         sprhnba.spr_u2031_ = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(i * f / 72.0F);
      }
   }

   public boolean spr_u2588__u2109_/* $VF was: spr█℉ */(sprhnba sprhnba) {
      if (this.spr_u2557__u00AC_/* $VF was: spr╗¬ */() == sprhnba.spr_u2557__u00AC_/* $VF was: spr╗¬ */() && this.spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
         if (this.spr_u2159__u00A7_/* $VF was: spr⅙§ */() != sprhnba.spr_u2159__u00A7_/* $VF was: spr⅙§ */()) {
            return false;
         }

         if (!this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u251E__u3004_/* $VF was: spr┞〄 */(sprhnba.spr_u251C__u2103_/* $VF was: spr├℃ */())) {
            return false;
         }

         if (!this.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2153__u2109_/* $VF was: spr⅓℉ */(sprhnba.spr_u251C__u2109_/* $VF was: spr├℉ */())) {
            return false;
         }

         if (this.spr_u2159__u00A7_/* $VF was: spr⅙§ */() != sprhnba.spr_u2159__u00A7_/* $VF was: spr⅙§ */()) {
            return false;
         }

         if (this.spr_u233C__u00B6_/* $VF was: spr⌼¶ */() != sprhnba.spr_u233C__u00B6_/* $VF was: spr⌼¶ */()) {
            return false;
         }
      }

      return true;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2588__u2103_/* $VF was: spr█℃ */(float f, float f1, float f2) {
      if (this.spr_u2159__u00A7_/* $VF was: spr⅙§ */() != sprtfba.spr_u203C_) {
         new sprgeja(f - f2 / 2.0F, f1 - f2 / 2.0F, f2, f2);
         sprxaa sprxaa = this.spr_u201C_.spr_u2243__u2026_/* $VF was: spr≃… */();
         float a = f2;
         int i = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(f2 / 2.0F);
         sprdrja sprdrja = new sprdrja();
         switch (sproqba.spr_u2031_[this.spr_u2159__u00A7_/* $VF was: spr⅙§ */().ordinal()]) {
            case 1:

               sprsuja[] asprsuja3 = new sprsuja[4];
               boolean flag = true;
               sprsuja[] ax = asprsuja3;
               spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(ax);
               ax[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(f - i);
               ax[0].spr_u2514__u253F_/* $VF was: spr└┿ */(f1);
               ax[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(f);
               ax[1].spr_u2514__u253F_/* $VF was: spr└┿ */(f1 - i);
               ax[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(f + i);
               ax[2].spr_u2514__u253F_/* $VF was: spr└┿ */(f1);
               ax[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(f);
               ax[3].spr_u2514__u253F_/* $VF was: spr└┿ */(f1 + i);
               sprdrja.spr_u3020__u2519_/* $VF was: spr〠┙ */(ax);
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               this.spr_u00B6_.spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               return;
            case 2:
               f -= i;
               f1 -= i;
               sprdrja.spr_u2023__u250A_/* $VF was: spr‣┊ */(new sprgeja(f, f1, 2 * i, 2 * i));
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               this.spr_u00B6_.spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               return;
            case 3:
               sprsuja[] asprsuja2 = new sprsuja[3];
               boolean flag1 = true;
               sprsuja[] ax__local99_26 = asprsuja2;
               spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(ax__local99_26);
               ax__local99_26[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(f - i);
               ax__local99_26[0].spr_u2514__u253F_/* $VF was: spr└┿ */(f1 + i);
               ax__local99_26[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(f);
               ax__local99_26[1].spr_u2514__u253F_/* $VF was: spr└┿ */(f1 - i);
               ax__local99_26[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(f + i);
               ax__local99_26[2].spr_u2514__u253F_/* $VF was: spr└┿ */(f1 + i);
               sprdrja.spr_u3020__u2519_/* $VF was: spr〠┙ */(ax__local99_26);
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               this.spr_u00B6_.spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               return;
            case 4:
               f -= i;
               f1 -= i;
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, i * 2, i * 2));
               this.spr_u00B6_.spr_u2440__u3004_/* $VF was: spr⑀〄 */(new sprsuja(f, f1), new sprsuja(f + i * 2, f1 + i * 2));
               this.spr_u00B6_.spr_u2440__u3004_/* $VF was: spr⑀〄 */(new sprsuja(f, f1 + i * 2), new sprsuja(f + i * 2, f1));
               return;
            case 5:
               f -= i;
               f1 -= i;
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, i * 2, i * 2));
               this.spr_u00B6_.spr_u2158__u2109_/* $VF was: spr⅘℉ */(f, f1, f + i * 2, f1 + i * 2);
               this.spr_u00B6_.spr_u2158__u2109_/* $VF was: spr⅘℉ */(f, f1 + i * 2, f + i * 2, f1);
               this.spr_u00B6_.spr_u2158__u2109_/* $VF was: spr⅘℉ */(f + i, f1, f + i, f1 + i * 2);
               return;
            case 6:
               f -= i;
               f1 -= i;
               sprdrja.spr_u2542__u2519_/* $VF was: spr╂┙ */(f, f1, i * 2, i * 2);
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               this.spr_u00B6_.spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
               return;
            case 7:
               f -= i;
               f1 -= i;
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, i * 2, i * 2));
               this.spr_u00B6_.spr_u2158__u2109_/* $VF was: spr⅘℉ */(f, f1 + i, f + i * 2, f1 + i);
               this.spr_u00B6_.spr_u2158__u2109_/* $VF was: spr⅘℉ */(f + i, f1, f + i, f1 + i * 2);
               return;
            case 8:
               int i1 = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(a / 2.0F);
               int k1;
               sprhnba sprhnba;
               if ((k1 = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(a / 4.0F)) < 2) {
                  f1 = (int)(f1 - k1 / 2 + 0.5);
                  sprhnba = this;
               } else {
                  f1 -= k1 / 2;
                  sprhnba = this;
               }

               sprhnba.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, i1, k1));
               this.spr_u00B6_.spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, i1, k1));
               return;
            case 9:
               int l = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(a);
               int j1 = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(a / 4.0F);
               f -= l / 2;
               f1 -= j1 / 2;
               this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, l, j1));
               this.spr_u00B6_.spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, l, j1));
               return;
            case 10:
               sprgmja axx;
               if ((axx = this.spr_u2539__u00A7_/* $VF was: spr┹§ */().spr_u2594__u2026_/* $VF was: spr▔… */().spr_u201C__u2026_/* $VF was: spr“… */().spr_u2523__u00A7_/* $VF was: spr┣§ */()) != null) {
                  int axxx;
                  int k;
                  sprhnba sprhnbax;
                  if (this.spr_u203C_) {
                     axxx = (int)f2;
                     k = (int)f2;
                     f -= i;
                     f1 -= i;
                     sprhnbax = this;
                     this.spr_u203C_ = false;
                  } else {
                     axxx = (int)(axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.8);
                     float f4;
                     if (axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == axx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                        k = (int)(axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.8);
                        f4 = f;
                     } else {
                        k = (int)(axx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.7);
                        f4 = f;
                     }

                     f = f4 - axxx / 2;
                     f1 -= k / 2;
                     sprhnbax = this;
                  }

                  if (!(sprhnbax.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */() instanceof sprmkba)) {
                     sprvkja axxxx;
                     sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(axxxx = new sprvkja(axxx * 5, k * 5));
                     sprfrja.spr_u2326__u00B6_/* $VF was: spr⌦¶ */(
                        this.spr_u2539__u00A7_/* $VF was: spr┹§ */().spr_u2594__u2026_/* $VF was: spr▔… */().spr_u201C__u2026_/* $VF was: spr“… */().spr_u2523__u00A7_/* $VF was: spr┣§ */(),
                        new sprpeja(0, 0, axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
                     );
                     sprfrja.spr_u222D__u00AE_/* $VF was: spr∭® */();
                     this.spr_u251C__u2103_/* $VF was: spr├℃ */()
                        .spr_u252C__u2103_/* $VF was: spr┬℃ */()
                        .spr_u2243__u2026_/* $VF was: spr≃… */()
                        .spr_u2520__u00B6_/* $VF was: spr┠¶ */(axxxx, new sprgeja(f, f1, axxx, k));
                     return;
                  } else {
                     this.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(new sprgeja(f, f1, axxx, k));
                  }
               }
         }
      }
   }

   public sprwoba spr_u251C__u2103_/* $VF was: spr├℃ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2557__u00AC_/* $VF was: spr╗¬ */() {
      return this.spr_u2159__u00A7_/* $VF was: spr⅙§ */() != sprtfba.spr_u203C_;
   }

   @Override
   public sprmfa spr_u2539__u00A7_/* $VF was: spr┹§ */() {
      return this.spr_u201D_;
   }

   public sprsnba spr_u251C__u2109_/* $VF was: spr├℉ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2339__u2109_/* $VF was: spr⌹℉ */(sprtfba sprtfba) {
      if (this.spr_u2159__u00A7_/* $VF was: spr⅙§ */() == sprtfba.spr_u2122_) {
         this.spr_u2538__u00A7_/* $VF was: spr┸§ */(sprtfba);
      }
   }

   @Override
   public void spr_u201D__u00B6_/* $VF was: spr”¶ */(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public sprtfba spr_u2159__u00A7_/* $VF was: spr⅙§ */() {
      return this.spr_u2026_ == sprpbba.spr_u00B6_ ? sprtfba.spr_u203C_ : this.spr_u2020_;
   }

   public void spr_u257B__u2103_/* $VF was: spr╻℃ */(float f, float f1) {
      this.spr_u2588__u2103_/* $VF was: spr█℃ */(f, f1, this.spr_u233C__u00B6_/* $VF was: spr⌼¶ */());
   }

   @Override
   public sprsba spr_u252D__u00B6_/* $VF was: spr┭¶ */() {
      return this.spr_u00B6_;
   }

   public sprhnba(sprlmba sprlmba, Object object) {
      this.spr_u201C_ = sprlmba;
      this.spr_u2018_ = object;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   @Override
   public int spr_u233C__u00B6_/* $VF was: spr⌼¶ */() {
      return this.spr_u2031_;
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprhnba sprhnba2;
           float a;
           sprhnba sprhnba3 = this;
           sprhnba sprhnba4 = this;
           this.spr_u201D_ = new sprwoba(sprhnba4.spr_u201C_, sprhnba4.spr_u2018_, sprgkba.spr_uFEFF__u2014_);
           sprhnba3.spr_u00B6_ = new sprsnba(this.spr_u201C_, sprgeba.spr_u00AE_);
           sprxaa a2 = this.spr_u201C_.spr_u2243__u2026_();
           if (a2 == null) {
               a = 96.0f;
               sprhnba2 = this;
           } else {
               a = a2.spr_u2500__u00B6_();
               sprhnba2 = this;
           }
           sprhnba2.spr_u2031_ = sprtkba.spr_u2542__u322F__u20E0_((double)(7.0f * a / 72.0f));
       }
}
