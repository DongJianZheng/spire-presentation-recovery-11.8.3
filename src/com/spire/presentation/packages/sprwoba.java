package com.spire.presentation.packages;

import java.awt.Color;

public class sprwoba implements sprmfa {
   private sprmqja spr_u00A9_;
   public boolean spr_u2019_;
   private boolean spr_u00B6_;
   private sprmqja spr_u201C_;
   private sprgkba spr_u2018_;
   private Object spr_u2020_;
   private sprlmba spr_u2026_;
   private sprpbba spr_u203C_;
   private sprdpba spr_u201D_;
   private boolean spr_u2031_ = true;

   @Override
   public sprpbba spr_u2584__u00B6_/* $VF was: spr▄¶ */() {
      return this.spr_u203C_;
   }

   public spricja spr_u258D__u3004_/* $VF was: spr▍〄 */(sprpeja sprpeja) {
      sprgeja sprgeja = new sprgeja(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
      return this.spr_u222F__u3004_/* $VF was: spr∯〄 */(sprgeja);
   }

   @Override
   public void spr_u2523__u2026_/* $VF was: spr┣… */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
      this.spr_u2019_ = false;
   }

   public boolean spr_u2518__u3004_/* $VF was: spr┘〄 */() {
      int i = 0;
      if (this.spr_u2018_ == sprgkba.spr_u2021_ && !this.spr_u2019_) {
         sprloba sprloba = (sprloba)this.spr_u2020_;
         if (this.spr_u2522__u2026_/* $VF was: spr┢… */() && sprloba.spr_u00A9__u3004_/* $VF was: spr©〄 */()) {
            i = 1;
         }
      } else {
         sprloba a;
         if (this.spr_u2018_ == sprgkba.spr_u2021_
            && this.spr_u2019_
            && (a = (sprloba)this.spr_u2020_).spr_u21AE__u322B__u20E1_/* $VF was: spr↮㈫⃡ */().spr_u2530__u00A7_/* $VF was: spr┰§ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2522__u2026_/* $VF was: spr┢… */()
            && a.spr_u00A9__u3004_/* $VF was: spr©〄 */()) {
            i = 1;
         }
      }

      return i != 0;
   }

   @Override
   public boolean spr_u2522__u2026_/* $VF was: spr┢… */() {
      return this.spr_u00B6_;
   }

   public sprdpba spr_u2103__u2109_/* $VF was: spr℃℉ */() {
      return this.spr_u201D_;
   }

   public sprlmba spr_u252C__u2103_/* $VF was: spr┬℃ */() {
      return this.spr_u2026_;
   }

   public void spr_u25A9__u2109_/* $VF was: spr▩℉ */(sprdrja sprdrja, float f) {
      this.spr_u2545__u3004_/* $VF was: spr╅〄 */(sprdrja, f, sprdrja);
   }

   public sprwoba(sprlmba sprlmba, Object object, sprgkba sprgkba) {
      this.spr_u2026_ = sprlmba;
      this.spr_u2020_ = object;
      this.spr_u2018_ = sprgkba;
      this.spr_u201C_ = sprmqja.spr_u2031_;
      this.spr_u00A9_ = sprmqja.spr_u2031_;
      this.spr_u00B6_ = false;
      this.spr_u2019_ = true;
      this.spr_u203C_ = sprpbba.spr_u2031_;
      this.spr_u201D_ = new sprylba(this, this);
   }

      public void spr_u2444__u3004_(com.spire.presentation.packages.sprdrja arg0, com.spire.presentation.packages.sprdrja arg1) {
      ((com.spire.presentation.packages.sprwoba)(this)).spr_u2545__u3004_((com.spire.presentation.packages.sprdrja)(arg0), (float)(1.0F), (com.spire.presentation.packages.sprdrja)(arg1));
      return;
   }


   public boolean spr_u2042__u3004_/* $VF was: spr⁂〄 */() {
      return this.spr_u203C_ == sprpbba.spr_u201D_ || this.spr_u203C_ == sprpbba.spr_u203C_ || this.spr_u203C_ == sprpbba.spr_u2019_;
   }

   public boolean spr_u251E__u3004_/* $VF was: spr┞〄 */(sprwoba sprwoba) {
      if (!this.spr_u2042__u3004_/* $VF was: spr⁂〄 */() && !sprwoba.spr_u2042__u3004_/* $VF was: spr⁂〄 */()) {
         if (this.spr_u2584__u00B6_/* $VF was: spr▄¶ */() != sprwoba.spr_u2584__u00B6_/* $VF was: spr▄¶ */()) {
            return false;
         } else {
            return !this.spr_u253B__u2026_/* $VF was: spr┻… */().equals(sprwoba.spr_u253B__u2026_/* $VF was: spr┻… */())
               ? false
               : this.spr_u203C__u2026_/* $VF was: spr‼… */().equals(sprwoba.spr_u203C__u2026_/* $VF was: spr‼… */());
         }
      } else {
         return this.spr_u2042__u3004_/* $VF was: spr⁂〄 */() != sprwoba.spr_u2042__u3004_/* $VF was: spr⁂〄 */()
            ? false
            : this.spr_u2103__u2109_/* $VF was: spr℃℉ */().spr_u3028__u2109_/* $VF was: spr〨℉ */(sprwoba.spr_u2103__u2109_/* $VF was: spr℃℉ */());
      }
   }

   public spricja spr_u322B__u20E1__u322F__u20E0_/* $VF was: spr㈫⃡㈯⃠ */(sprdrja sprdrja, float f) {
      return this.spr_u2584__u3004_/* $VF was: spr▄〄 */(sprdrja, f, null);
   }

   public void spr_u253C__u3004_/* $VF was: spr┼〄 */(sprpeja sprpeja, sprdrja sprdrja) {
      sprgeja sprgeja = new sprgeja(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
      this.spr_u21A1__u3004_/* $VF was: spr↡〄 */(sprgeja, sprdrja);
   }

   public spricja spr_u222F__u3004_/* $VF was: spr∯〄 */(sprgeja sprgeja) {
      sprdrja a = new sprdrja();
      a.spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgeja);
      return this.spr_u322B__u20E1__u322F__u20E0_/* $VF was: spr㈫⃡㈯⃠ */(a, 1.0F);
   }

   public spricja spr_u2593__u3004_/* $VF was: spr▓〄 */(sprdrja sprdrja) {
      return this.spr_u322B__u20E1__u322F__u20E0_/* $VF was: spr㈫⃡㈯⃠ */(sprdrja, 1.0F);
   }

   public void spr_u257B__u3004_/* $VF was: spr╻〄 */(sprgeja sprgeja) {
      sprdrja a = new sprdrja();
      a.spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgeja);
      this.spr_u25A9__u2109_/* $VF was: spr▩℉ */(a, 1.0F);
   }

   public boolean spr_u2506__u25D0_/* $VF was: spr┆◐ */() {
      if (this.spr_u2042__u3004_/* $VF was: spr⁂〄 */()) {
         return false;
      } else {
         return this.spr_u203C_ == sprpbba.spr_u00B6_ ? true : this.spr_u201C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() <= 250;
      }
   }

   @Override
   public sprmqja spr_u253B__u2026_/* $VF was: spr┻… */() {
      return this.spr_u203C_ == sprpbba.spr_u00B6_ ? sprmqja.spr_u2031_ : this.spr_u00A9_;
   }

   @Override
   public void spr_u2103__u00B6_/* $VF was: spr℃¶ */(sprmqja sprmqja) {
      this.spr_u00A9_ = sprmqja;
   }

   @Override
   public sprfla spr_u2594__u2026_/* $VF was: spr▔… */() {
      return this.spr_u201D_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2013__u3004_/* $VF was: spr–〄 */() {
      if (this.spr_u203C_ == sprpbba.spr_u2031_) {
         if (this.spr_u2031_) {
            sprwoba sprwoba;
            label183: {
               sprmqja sprmqja = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2532__u2109_/* $VF was: spr┲℉ */("dk1");
               switch (sprftba.spr_u2031_[this.spr_u2018_.ordinal()]) {
                  case 1:

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2532__u2109_/* $VF was: spr┲℉ */("bg1");
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                     } else if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 40) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2532__u2109_/* $VF was: spr┲℉ */("lt1");
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                     } else {
                        sprwoba = this;
                        this.spr_u201C_ = sprmqja;
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                     }
                     break label183;
                  case 2:
                     if (!this.spr_u2026_.spr_u2585__u3004_/* $VF was: spr▅〄 */() && this.spr_u2026_.spr_u2583_/* $VF was: spr▃ */() != sprxaba.spr_u203C_) {
                        sprwoba = this;
                        this.spr_u2504__u3004_/* $VF was: spr┄〄 */(true);
                     } else {
                        sprwoba = this;
                        this.spr_u203C_ = sprpbba.spr_u00B6_;
                     }
                     break label183;
                  case 3:
                     if (this.spr_u2584__u00B6_/* $VF was: spr▄¶ */() != sprpbba.spr_u2031_ && this.spr_u203C_ != sprpbba.spr_u00B6_) {
                        sprwoba = this;
                        this.spr_u2504__u3004_/* $VF was: spr┄〄 */(true);
                     } else {
                        sprwoba = this;
                        this.spr_u2504__u3004_/* $VF was: spr┄〄 */(false);
                     }
                     break label183;
                  case 4:
                     sprwoba = this;
                     this.spr_u2504__u3004_/* $VF was: spr┄〄 */(false);
                     break label183;
                  case 5:
                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 1) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 2) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.05);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {
                        sprwoba = this;
                        int k2 = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 2;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(k2).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 9) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 10) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.05);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 16) {
                        sprwoba = this;
                        int j2 = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 10;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(j2).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 17) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 18) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.05);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {
                        sprwoba = this;
                        int i2 = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 18;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(i2).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 25) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 26) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.05);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {
                        sprwoba = this;
                        int l1 = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 26;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(l1).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 40) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2532__u2109_/* $VF was: spr┲℉ */("lt1");
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 41) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 42) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2532__u2109_/* $VF was: spr┲℉ */("lt1");
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {
                        sprwoba = this;
                        int k1 = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 42;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(k1).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }
                     break;
                  case 6:
                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 1) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.85);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 2) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.95);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {
                        sprwoba = this;
                        int j1 = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 2;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(j1).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 9) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.85);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 10) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.95);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 16) {
                        sprwoba = this;
                        int i1 = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 10;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(i1).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 17) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.85);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 18) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.95);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {
                        sprwoba = this;
                        int l = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 18;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(l).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 25) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.85);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 26) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.95);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {
                        sprwoba = this;
                        int k = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 26;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(k).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 33) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.85);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 34) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.95);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 40) {
                        sprwoba = this;
                        int j = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 34;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(j).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 41) {
                        sprwoba = this;
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqja, 0.85);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() == 42) {
                        sprwoba = this;
                        this.spr_u201C_ = sprmqja;
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }

                     if (this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {
                        sprwoba = this;
                        int a = this.spr_u2026_.spr_u222E__u2026_/* $VF was: spr∮… */() - 42;
                        this.spr_u201C_ = this.spr_u2026_
                           .spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                           .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                           .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(a).toString());
                        this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(this.spr_u201C_, 0.25);
                        this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, this.spr_u201C_);
                        break label183;
                     }
                  case 7:
                  case 8:
                  case 9:
                  case 10:
                  case 11:
                  case 12:
               }

               sprwoba = this;
            }

            sprwoba.spr_u2031_ = false;
         }
      }
   }

   public void spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqja sprmqja) {
      if (this.spr_u203C_ == sprpbba.spr_u2031_) {
         this.spr_u2020__u2018_/* $VF was: spr†‘ */(sprmqja);
      }
   }

   public void spr_u2020__u3020_/* $VF was: spr†〠 */(sprgeja sprgeja, sprmqja sprmqja) {
      sprdrja a = new sprdrja();
      a.spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgeja);
      this.spr_u252D__u3004_/* $VF was: spr┭〄 */(a, 1.0F, a, sprmqja);
   }

   @Override
   public void spr_u2020__u2018_/* $VF was: spr†‘ */(sprmqja sprmqja) {
      this.spr_u201C_ = sprmqja;
   }

   public void spr_u21A1__u3004_/* $VF was: spr↡〄 */(sprgeja sprgeja, sprdrja sprdrja) {
      sprdrja sprdrjax = new sprdrja();
      sprdrjax.spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgeja);
      this.spr_u2545__u3004_/* $VF was: spr╅〄 */(sprdrjax, 1.0F, sprdrja);
   }

   public void spr_u251B__u3004_/* $VF was: spr┛〄 */(sprpeja sprpeja) {
      this.spr_u257B__u3004_/* $VF was: spr╻〄 */(
         new sprgeja(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
      );
   }

      public void spr_u2545__u3004_(com.spire.presentation.packages.sprdrja arg0, float arg1, com.spire.presentation.packages.sprdrja arg2) {
      ((com.spire.presentation.packages.sprwoba)(this)).spr_u252D__u3004_((com.spire.presentation.packages.sprdrja)(arg0), (float)(arg1), (com.spire.presentation.packages.sprdrja)(arg2), (com.spire.presentation.packages.sprmqja)(null));
      return;
   }


   public void spr_u3020__u3004_/* $VF was: spr〠〄 */(Color color) {
   }

   @Override
   public sprmqja spr_u203C__u2026_/* $VF was: spr‼… */() {
      return this.spr_u203C_ == sprpbba.spr_u00B6_ ? sprmqja.spr_u2031_ : this.spr_u201C_;
   }

   @Override
   public void spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba sprpbba) {
      this.spr_u203C_ = sprpbba;
   }

   public sprgkba spr_u2533__u3004_/* $VF was: spr┳〄 */() {
      return this.spr_u2018_;
   }

      public void spr_u252D__u3004_(com.spire.presentation.packages.sprdrja arg0, float arg1, com.spire.presentation.packages.sprdrja arg2, com.spire.presentation.packages.sprmqja arg3) {
      com.spire.presentation.packages.sprpbba recoveredValue0 = ((com.spire.presentation.packages.sprwoba)(this)).spr_u2584__u00B6_();
      com.spire.presentation.packages.sprpbba recoveredValue1 = com.spire.presentation.packages.sprpbba.spr_u00B6_;
      if (((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1))) {
         return;
      } else {
         if (arg0 == null) {
            return;
         } else {
            if (!(arg2 != null)) {
               return;
            }
            com.spire.presentation.packages.spricja recoveredValue2 = ((com.spire.presentation.packages.sprwoba)(this)).spr_u2584__u3004_((com.spire.presentation.packages.sprdrja)(arg2), (float)(arg1), (com.spire.presentation.packages.sprmqja)(arg3));
            com.spire.presentation.packages.spricja recoveredValue3 = recoveredValue2;
            com.spire.presentation.packages.sprlmba recoveredValue4 = ((com.spire.presentation.packages.sprwoba)(this)).spr_u2026_;
            com.spire.presentation.packages.sprxaa recoveredValue5 = ((com.spire.presentation.packages.sprlmba)(recoveredValue4)).spr_u2243__u2026_();
            ((com.spire.presentation.packages.sprxaa)(recoveredValue5)).spr_u2546__u00B6_((com.spire.presentation.packages.spricja)(recoveredValue3), (com.spire.presentation.packages.sprdrja)(arg0));
            this.spr_u2109__u3004_((com.spire.presentation.packages.spricja)(recoveredValue3));
            return;
         }
      }
   }


   public void spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja sprdrja) {
      this.spr_u25A9__u2109_/* $VF was: spr▩℉ */(sprdrja, 1.0F);
   }

   public spricja spr_u2584__u3004_/* $VF was: spr▄〄 */(sprdrja sprdrja, float f, sprmqja sprmqja) {
      this.spr_u2013__u3004_/* $VF was: spr–〄 */();
      boolean i = this.spr_u2518__u3004_/* $VF was: spr┘〄 */();
      spricja a = null;
      if (this.spr_u2042__u3004_/* $VF was: spr⁂〄 */()) {
         return this.spr_u201D_.spr_u00A7__u3020_/* $VF was: spr§〠 */(sprdrja, (boolean)i, f);
      }

      sprmqja sprmqjax = this.spr_u201C_;
      if (i) {
         sprmqjax = this.spr_u00A9_;
      }

      return sprmqja != null
         ? new sprpgja(sprmqja)
         : new sprpgja(
            sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
               sprmqjax.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */(),
               (int)(sprmqjax.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() * f) & 0xFF,
               (int)(sprmqjax.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() * f),
               (int)(sprmqjax.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() * f)
            )
         );
   }

   private void spr_u2504__u3004_(boolean isPlotArea) {
      if (this.spr_u2026_.spr_u222E__u2026_() <= 32) {
         if (isPlotArea) {
            this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_().spr_u2154__u2103_().spr_u2532__u2109_("bg1");
            this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_(255, this.spr_u201C_);
            return;
         }
      } else {
         if (this.spr_u2026_.spr_u222E__u2026_() <= 34) {
            this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_().spr_u2154__u2103_().spr_u2532__u2109_("dk1");
            this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_().spr_u2154__u2103_().spr_u2328__u2109_(this.spr_u201C_, 0.2);
            this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_(255, this.spr_u201C_);
            return;
         }

         if (this.spr_u2026_.spr_u222E__u2026_() <= 40) {
            int a = this.spr_u2026_.spr_u222E__u2026_() - 34;
            this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_().spr_u2154__u2103_().spr_u2532__u2109_((new StringBuilder()).insert(0, "accent").append(a).toString());
            this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_().spr_u2154__u2103_().spr_u2328__u2109_(this.spr_u201C_, 0.2);
            this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_(255, this.spr_u201C_);
            return;
         }

         this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_().spr_u2154__u2103_().spr_u2532__u2109_("dk1");
         this.spr_u201C_ = this.spr_u2026_.spr_u2507__u25A8_().spr_u2154__u2103_().spr_u2328__u2109_(this.spr_u201C_, 0.95);
         this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_(255, this.spr_u201C_);
      }

   }

   private void spr_u2109__u3004_(com.spire.presentation.packages.spricja arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprwoba)(this)).spr_u2042__u3004_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.spricja)(arg0)).dispose();
         return;
      } else {
         com.spire.presentation.packages.sprdpba recoveredValue1 = this.spr_u201D_;
         ((com.spire.presentation.packages.sprdpba)(recoveredValue1)).spr_u2109__u3004_((com.spire.presentation.packages.spricja)(arg0));
         return;
      }
   }
}
