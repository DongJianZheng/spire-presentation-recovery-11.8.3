package com.spire.presentation.packages;

public class sprmoz {
   public String spr_u2030_;
   public String spr_uFE3C_;
   public static String spr_u2023_ = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0";
   public sprmqja spr_u2013_;
   public String spr_uFEFF__u2014_;
   public static sprgnz spr_u00AC_;
   public String spr_uFE3B_;
   public boolean spr_u203B_;
   public static sprgnz spr_u00A7_;
   public double spr_u2046_;
   public double spr_u2122_;
   public sprzmz spr_u2021_;
   public static sprgnz spr_u2022_;
   public static String spr_u00AE_ = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0";
   public sprplz spr_u00A9_;
   public sprujz spr_u2019_;
   public int spr_u00B6_;
   public sprmqja spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public static sprgnz spr_u2026_;
   public String spr_u203C_;
   public sprsqz spr_u201D_;
   public sprqjz spr_u2031_;

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "solid";
      astring[2] = "bitmap";
      astring[3] = "gradient";
      astring[4] = "hatch";
      spr_u00A7_ = new sprgnz(astring);
      astring = new String[9];
      flag = true;
      astring[0] = "top-left";
      astring[1] = "top";
      astring[2] = "top-right";
      astring[3] = "left";
      astring[4] = "center";
      astring[5] = "right";
      astring[6] = "bottom-left";
      astring[7] = "bottom";
      astring[8] = "bottom-right";
      spr_u00AC_ = new sprgnz(astring);
      astring = new String[3];
      flag = true;
      astring[0] = "no-repeat";
      astring[1] = "repeat";
      astring[2] = "stretch";
      spr_u2026_ = new sprgnz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "nonzero";
      astring[1] = "evenodd";
      spr_u2022_ = new sprgnz(astring);
   }

   public void spr_u250A__u2594_/* $VF was: spr┊▔ */(int i) {
      this.spr_u00B6_ = i;
   }

   public int spr_u253B__u2594_/* $VF was: spr┻▔ */() {
      return this.spr_u00B6_;
   }

   public double spr_u2553__u2593_/* $VF was: spr╓▓ */() {
      return this.spr_u2046_;
   }

   public void spr_u2526__u2594_/* $VF was: spr┦▔ */(int i) {
      this.spr_u2018_ = i;
   }

   public sprmqja spr_u257A__u2594_/* $VF was: spr╺▔ */() {
      return this.spr_u2013_;
   }

   public String spr_u257B__u2593_/* $VF was: spr╻▓ */() {
      return this.spr_uFE3B_;
   }

   public sprplz spr_u252E__u2594_/* $VF was: spr┮▔ */() {
      return this.spr_u00A9_;
   }

   public void spr_u322D__u20DF__u2593_/* $VF was: spr㈭⃟▓ */(double d0) {
      this.spr_u2046_ = d0;
   }

   public void spr_u2513__u2593_/* $VF was: spr┓▓ */(String s) {
      this.spr_u203C_ = s;
   }

   public sprmoz(sprzmz sprzmz) {
      if (sprzmz != null) {
         this.spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz);
      }
   }

   public void spr_u215E__u2591_/* $VF was: spr⅞░ */(sprzmz sprzmz) {
      if (sprzmz != null) {
         this.spr_u2021_ = sprzmz;
         sprmoz sprmoz;
         if ("graphic-properties".equals(sprzmz.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprmoz = this;
            this.spr_u201D_ = sprsqz.spr_u222F__u2594_/* $VF was: spr∯▔ */(sprzmz.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u00A7_, "fill", spr_u00AE_, sprsqz.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()));
         } else {
            sprmoz = this;
            this.spr_u201D_ = sprsqz.spr_u222F__u2594_/* $VF was: spr∯▔ */(sprzmz.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u00A7_, "fill", spr_u00AE_, sprsqz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()));
         }

         sprmoz.spr_u201C_ = sprzmz.spr_u2339__u2591_/* $VF was: spr⌹░ */(
            "fill-color", spr_u00AE_, sprzmz.spr_u2555__u2591_/* $VF was: spr╕░ */(sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006}\u001c'F\"C"))
         );
         this.spr_uFE3B_ = sprzmz.spr_u258B__u253B_/* $VF was: spr▋┻ */("fill-gradient-name", spr_u00AE_);
         this.spr_u203C_ = sprzmz.spr_u258B__u253B_/* $VF was: spr▋┻ */("fill-hatch-name", spr_u00AE_);
         this.spr_u203B_ = sprzmz.spr_u00AE__u253C_/* $VF was: spr®┼ */("fill-hatch-solid", spr_u00AE_, false);
         this.spr_u2122_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("fill-image-height", spr_u00AE_, 0.0);
         this.spr_u2046_ = sprzmz.spr_u2023__u253B_/* $VF was: spr‣┻ */("fill-image-width", spr_u00AE_, 0.0);
         this.spr_uFE3C_ = sprzmz.spr_u258B__u253B_/* $VF was: spr▋┻ */("fill-image-name", spr_u00AE_);
         this.spr_u00A9_ = sprplz.spr_u252B__u2594_/* $VF was: spr┫▔ */(
            sprzmz.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u00AC_, "fill-image-ref-point", spr_u00AE_, sprplz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */())
         );
         this.spr_u00B6_ = sprzmz.spr_u2109__u2591_/* $VF was: spr℉░ */("fill-image-ref-point-x", spr_u00AE_, 0);
         this.spr_u2018_ = sprzmz.spr_u2109__u2591_/* $VF was: spr℉░ */("fill-image-ref-point-y", spr_u00AE_, 0);
         this.spr_u2020_ = sprzmz.spr_u251F__u253B_/* $VF was: spr┟┻ */("gradient-step-count", spr_u00AE_, 1);
         this.spr_u2030_ = sprzmz.spr_u258B__u253B_/* $VF was: spr▋┻ */("opacity-name", spr_u00AE_);
         int a = sprzmz.spr_u2109__u2591_/* $VF was: spr℉░ */("opacity", spr_u00AE_, 100);
         this.spr_u2013_ = sprzmz.spr_u2339__u2591_/* $VF was: spr⌹░ */("secondary-fill-color", spr_u00AE_, sprarja.spr_u2446__u233E__uFEFF__u2014_/* $VF was: spr⑆⌾﻿— */(0));
         if (a < 100) {
            byte b0 = (byte)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(a / 100.0F * 255.0F);
            this.spr_u201C_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(b0, this.spr_u201C_);
            this.spr_u2013_ = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(b0, this.spr_u201C_);
         }

         this.spr_u2031_ = sprqjz.spr_u2551__u2594_/* $VF was: spr║▔ */(
            sprzmz.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2026_, "repeat", sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprqjz.spr_u203C_.spr_u2540_/* $VF was: spr╀ */())
         );
         this.spr_uFEFF__u2014_ = sprzmz.spr_u258B__u253B_/* $VF was: spr▋┻ */("tile-repeat-offset", spr_u00AE_);
         this.spr_u2019_ = sprujz.spr_u2524__u2594_/* $VF was: spr┤▔ */(sprzmz.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2022_, "fill-rule", spr_u2023_, sprujz.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()));
      }
   }

   public sprsqz spr_u250E__u2594_/* $VF was: spr┎▔ */() {
      return this.spr_u201D_;
   }

   public sprmqja spr_u257F__u00AC_/* $VF was: spr╿¬ */() {
      return this.spr_u201C_;
   }

   public void spr_u2534__u2593_/* $VF was: spr┴▓ */(String s) {
      this.spr_uFE3B_ = s;
   }

   public void spr_u2592__u2593_/* $VF was: spr▒▓ */(sprqjz sprqjz) {
      this.spr_u2031_ = sprqjz;
   }

   public void spr_u250C__u2594_/* $VF was: spr┌▔ */(sprsqz sprsqz) {
      this.spr_u201D_ = sprsqz;
   }

   public String spr_uFE3C__u2594_/* $VF was: spr︼▔ */() {
      return this.spr_uFE3C_;
   }

   public int spr_u2591__u2594_/* $VF was: spr░▔ */() {
      return this.spr_u2018_;
   }

   public void spr_u251A__u2591_/* $VF was: spr┚░ */(sprzmz sprzmz) {
      if (this.spr_u201D_ != sprsqz.spr_u2026_ && (this.spr_u201D_ != sprsqz.spr_u2020_ || !"drawing-page-properties".equals(sprzmz.spr_u25A7__u253B_/* $VF was: spr▧┻ */()))) {
         sprzmz.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u00A7_, "fill", spr_u00AE_, this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
      }

      if (this.spr_u201C_ != null && this.spr_u201C_ != sprmqja.spr_u2031_) {
         sprzmz.spr_u3027__u2591_/* $VF was: spr〧░ */("fill-color", spr_u00AE_, this.spr_u201C_);
         if (this.spr_u201C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
            String s = spr_u00AE_;
            String s1 = sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u001a]\u000f");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(this.spr_u201C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() * 100 / 255.0F);
            sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */("opacity", s, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
         }
      }

      if (this.spr_uFE3B_ != null) {
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */("fill-gradient-name", spr_u00AE_, this.spr_uFE3B_);
      }

      if (this.spr_u2030_ != null) {
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */("opacity-name", spr_u00AE_, this.spr_u2030_);
      }

      if (this.spr_u2013_ != null && this.spr_u2013_ != sprmqja.spr_u2031_) {
         sprzmz.spr_u3027__u2591_/* $VF was: spr〧░ */("secondary-fill-color", spr_u00AE_, this.spr_u2013_);
      }

      if (this.spr_u201D_ == sprsqz.spr_u201C_) {
         if (this.spr_u203C_ != null) {
            sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */("fill-hatch-name", spr_u00AE_, this.spr_u203C_);
         }

         sprzmz.spr_u215B__u253B_/* $VF was: spr⅛┻ */("fill-hatch-solid", spr_u00AE_, this.spr_u203B_);
      }

      if (this.spr_u201D_ == sprsqz.spr_u2019_) {
         if (this.spr_uFE3C_ != null) {
            sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */("fill-image-name", spr_u00AE_, this.spr_uFE3C_);
         }

         if (this.spr_u2031_ == sprqjz.spr_u203C_) {
            if (!Double.isNaN(this.spr_u2046_) && this.spr_u2046_ != 0.0) {
               sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("fill-image-width", spr_u00AE_, this.spr_u2046_);
            }

            if (!Double.isNaN(this.spr_u2122_) && this.spr_u2122_ != 0.0) {
               sprzmz.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("fill-image-height", spr_u00AE_, this.spr_u2122_);
            }

            sprzmz.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u00AC_, "fill-image-ref-point", spr_u00AE_, this.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */());
            if (this.spr_u00B6_ != 0) {
               sprzmz.spr_u25CD__u2590_/* $VF was: spr◍▐ */("fill-image-ref-point-x", spr_u00AE_, this.spr_u00B6_);
            }

            if (this.spr_u2018_ != 0) {
               sprzmz.spr_u25CD__u2590_/* $VF was: spr◍▐ */("fill-image-ref-point-y", spr_u00AE_, this.spr_u2018_);
            }
         }

         if (this.spr_u00A9_ != null) {
            sprzmz.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u00AC_, "fill-image-ref-point", spr_u00AE_, this.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */());
         }

         if (this.spr_u2031_ != null) {
            sprzmz.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2026_, "repeat", sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */());
         }

         if (this.spr_uFEFF__u2014_ != null) {
            sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */("tile-repeat-offset", spr_u00AE_, this.spr_uFEFF__u2014_);
         }

         if (this.spr_u2019_ != null) {
            sprzmz.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2022_, "fill-rule", spr_u2023_, this.spr_u2019_.spr_u2540_/* $VF was: spr╀ */());
         }
      }
   }

   public int spr_u2504__u2594_/* $VF was: spr┄▔ */() {
      return this.spr_u2020_;
   }

   public void spr_u250D__u2594_/* $VF was: spr┍▔ */(String s) {
      this.spr_uFE3C_ = s;
   }

   public sprqjz spr_u3020__u2593_/* $VF was: spr〠▓ */() {
      return this.spr_u2031_;
   }

   public void spr_u2339__u2594_/* $VF was: spr⌹▔ */(double d0) {
      this.spr_u2122_ = d0;
   }

   public double spr_u25CD__u2593_/* $VF was: spr◍▓ */() {
      return this.spr_u2122_;
   }

   public sprmoz() {
      this.spr_u201D_ = sprsqz.spr_u2026_;
   }

   public void spr_u3180__u2594_/* $VF was: sprㆀ▔ */(sprplz sprplz) {
      this.spr_u00A9_ = sprplz;
   }

   public String spr_u2516__u2594_/* $VF was: spr┖▔ */() {
      return this.spr_u203C_;
   }

   public void spr_u3004__u2593_/* $VF was: spr〄▓ */(sprmqja sprmqja) {
      this.spr_u201C_ = sprmqja;
   }
}
