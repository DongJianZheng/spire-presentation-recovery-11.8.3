package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprolba {
   private int spr_u2022_;
   public boolean spr_u00AE_;
   private boolean spr_u00A9_ = false;
   public String spr_u2019_;
   private String spr_u00B6_;
   public String spr_u201C_;
   public boolean spr_u2018_;
   private int spr_u2020_;
   private sprkpba spr_u2026_;
   private Object spr_u203C_;
   private String spr_u201D_;
   private sprigba spr_u2031_;

   public int spr_u25A9__u2500_/* $VF was: spr▩─ */() {
      return this.spr_u203C_ instanceof Integer ? (Integer)this.spr_u203C_ : 0;
   }

   public sprigba spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   public void spr_u224C__u252C_/* $VF was: spr≌┬ */(int i) {
      this.spr_u203C_ = i;
      this.spr_u2031_ = sprigba.spr_u201D_;
      this.spr_u25A5__u2109_/* $VF was: spr▥℉ */();
   }

   public void spr_u2586__u2109_/* $VF was: spr▆℉ */(float f) {
      this.spr_u203C_ = f;
      this.spr_u2031_ = sprigba.spr_u201D_;
      this.spr_u25A5__u2109_/* $VF was: spr▥℉ */();
   }

   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) {
      sprolba sprolba;
      if ((this.spr_u203C_ = object) instanceof String) {
         sprolba = this;
         this.spr_u2031_ = sprigba.spr_u203C_;
      } else {
         sprolba = this;
         this.spr_u2031_ = sprigba.spr_u201D_;
      }

      sprolba.spr_u25A5__u2109_/* $VF was: spr▥℉ */();
   }

   public void spr_u25A5__u2109_/* $VF was: spr▥℉ */() {
      if (!this.spr_u2018_) {
         this.spr_u2026_.spr_u257E__u2516_/* $VF was: spr╾┖ */().spr_u2159__u3004_/* $VF was: spr⅙〄 */(this);
         this.spr_u2018_ = true;
      }
   }

   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   public sprolba(sprkpba sprkpba, sprvdba sprvdba) {
      this.spr_u2026_ = sprkpba;
      this.spr_u2031_ = sprvdba.spr_u252B__u322C__u20DD_/* $VF was: spr┫㈬⃝ */();
      sprolba sprolba;
      if (this.spr_u2031_ == sprigba.spr_u203C_) {
         sprolba = this;
         this.spr_u203C_ = this.spr_u2026_.spr_u2020_.spr_u00A9_.spr_u2534_/* $VF was: spr┴ */(sprpkja.spr_u25A4__u2019_/* $VF was: spr▤’ */(sprvdba.spr_u2500__u322F__u20E0_/* $VF was: spr─㈯⃠ */()));
      } else {
         sprolba = this;
         this.spr_u203C_ = sprvdba.spr_u2500__u322F__u20E0_/* $VF was: spr─㈯⃠ */();
      }

      sprolba.spr_u2019_ = sprvdba.spr_u2018__u322F__u20E0_/* $VF was: spr‘㈯⃠ */();
      this.spr_u201D_ = sprvdba.spr_u232D__u322C__u20DD_/* $VF was: spr⌭㈬⃝ */();
      this.spr_u00B6_ = sprvdba.spr_u252B__u322F__u20E0_/* $VF was: spr┫㈯⃠ */();
      this.spr_u203B__u3004_/* $VF was: spr※〄 */();
      this.spr_u2018_ = true;
   }

   public String spr_u21AE__u250E_/* $VF was: spr↮┎ */() {
      return sprpkja.spr_u2534__u2440__uFEFF__u2014_/* $VF was: spr┴⑀﻿— */(this.spr_u203C_, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public sprkpba spr_u253B__u3004_/* $VF was: spr┻〄 */() {
      return this.spr_u2026_;
   }

   public void spr_u258E__u250F_/* $VF was: spr▎┏ */(double d0) {
      this.spr_u203C_ = d0;
      this.spr_u2031_ = sprigba.spr_u201D_;
      this.spr_u25A5__u2109_/* $VF was: spr▥℉ */();
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u201D_ = s;
      this.spr_u203B__u3004_/* $VF was: spr※〄 */();
   }

   public int spr_u21AE__u2541_/* $VF was: spr↮╁ */() {
      return this.spr_u2020_;
   }

   public void spr_u222E__u2516_/* $VF was: spr∮┖ */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public int spr_u250E__u2540_/* $VF was: spr┎╀ */() {
      return this.spr_u2022_;
   }

   public void spr_u258C__u3004_/* $VF was: spr▌〄 */(sprvgba sprvgba) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprvdba a;
      sprvdba sprvdbax = a = (sprvdba)sprvgba.spr_u25A1__u253B_/* $VF was: spr□┻ */(sprvdba.spr_u2031_, sprvgba.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      a.spr_u258E__u322F__u20E0_/* $VF was: spr▎㈯⃠ */(this.spr_u201D_);
      a.spr_u25A2__u322C__u20DD_/* $VF was: spr▢㈬⃝ */(this.spr_u2031_);
      sprvdbax.spr_u233C__u322B__u20E1_/* $VF was: spr⌼㈫⃡ */(this.spr_u00B6_);
      sprolba sprolba;
      if (this.spr_u00AE_) {
         sprolba = this;
         a.spr_u3020__u322C__u20DD_/* $VF was: spr〠㈬⃝ */("");
      } else {
         a.spr_u3020__u322C__u20DD_/* $VF was: spr〠㈬⃝ */(this.spr_u2019_);
         sprolba = this;
      }

      if (sprolba.spr_u2031_ == sprigba.spr_u203C_) {
         sprinba sprinba = this.spr_u2026_.spr_u2020_.spr_u00A9_;
         int i = -1;
         int ax;
         int j1 = ax = 0;

         while (true) {
            if (j1 >= sprinba.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
               break;
            }

            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprinba.spr_u2534_/* $VF was: spr┴ */(ax), String.class), (String)this.spr_u203C_)) {
               i = ax;
               break;
            }

            j1 = ++ax;
         }

         if (i == -1) {
            i = sprinba.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */((String)this.spr_u203C_);
            sprinba.spr_u201D_++;
         }

         a.spr_u2523__u322F__u20E0_/* $VF was: spr┣㈯⃠ */(i);
         sprolba = this;
         sprinba.spr_u203C_++;
      } else {
         a.spr_u2523__u322F__u20E0_/* $VF was: spr┣㈯⃠ */(this.spr_u203C_);
         sprolba = this;
      }

      if (sprolba.spr_u201C_ != null && !"".equals(this.spr_u201C_)) {
         sprurba sprurba = this.spr_u2026_.spr_u2020_.spr_u2031_;
         int k = 0;
         if (sprurba.spr_u2020_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(this.spr_u201C_)) {
            int l = sprurba.spr_u2020_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u201C_);

            int i1;
            for (int l1 = i1 = sprurba.spr_u2031_.size() - 1; l1 >= 0; l1 = --i1) {
               if (((sprawba)sprurba.spr_u2031_.get(i1)).spr_u00A7_ == l) {
                  k = i1;
                  break;
               }
            }
         } else {
            sprurba.spr_u2018_++;
            sprlnba sprlnba = new sprlnba();
            sprlnba.spr_u2031_ = sprurba.spr_u2018_;
            sprlnba.spr_u201D_ = this.spr_u201C_;
            sprurba.spr_u2020_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprlnba.spr_u201D_, sprlnba.spr_u2031_);
            sprurba.spr_u2022_.add(sprlnba);
            sprawba ax = new sprawba();
            ax.spr_u00A7_ = sprlnba.spr_u2031_;
            ax.spr_u201D_ = true;
            sprurba.spr_u2031_.add(ax);
            k = sprurba.spr_u2031_.size() - 1;
         }

         a.spr_u233C__u322B__u20E1_/* $VF was: spr⌼㈫⃡ */(String.valueOf(k));
      }
   }

   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = sprigba.spr_u203C_;
      this.spr_u25A5__u2109_/* $VF was: spr▥℉ */();
   }

   public void spr_u00AE__u3004_/* $VF was: spr®〄 */(String s) {
      this.spr_u201C_ = s;
   }

   public boolean spr_u253F__u2516_/* $VF was: spr┿┖ */() {
      return this.spr_u00A9_;
   }

   public sprolba(sprkpba sprkpba, String s) {
      this.spr_u2026_ = sprkpba;
      this.spr_u201D_ = s;
      this.spr_u2031_ = sprigba.spr_u2019_;
      this.spr_u2018_ = false;
      this.spr_u203B__u3004_/* $VF was: spr※〄 */();
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private void spr_u203B__u3004_() {
      char[] digits = new char[] {'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};
      int prefixLength = sprraia.spr_u2521__u222B__uFEFF__u2014_(this.spr_u201D_, digits);
      String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
      if (prefixLength < 0) {
         this.spr_u2022_ = -1;
         this.spr_u2020_ = -1;
         return;
      }

      String prefix = this.spr_u201D_.substring(0, prefixLength);
      this.spr_u2020_ = sprpkja.spr_u244A__u06E9__uFEFF__u2014_(this.spr_u201D_.substring(prefixLength)) - 1;
      this.spr_u2022_ = 0;
      for (int index = 0; index < prefix.length(); index++) {
         this.spr_u2022_ = (int)(this.spr_u2022_ + Math.pow(alphabet.length(), prefix.length() - index - 1) * (alphabet.indexOf(prefix.charAt(index)) + 1));
      }
      --this.spr_u2022_;
   }
}
