package com.spire.presentation.packages;

import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextUnderlineType;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.TextRangeCollection;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FillFormatType;
import java.util.ArrayList;
import java.util.List;

public class sprvqba implements sprfda {
   private String spr_u232C_;
   private static float[] spr_u224B_;
   private static float[] spr_uFE34_;
   private static final float spr_u2042_ = 0.01F;
   private static float spr_u2030_;
   public ITextFrameProperties spr_uFE3C_;
   private static float[] spr_u2023_;
   private static float[] spr_u2013_;
   public boolean spr_uFEFF__u2014_ = true;
   private static float[] spr_u00AC_;
   private int spr_uFE3B_;
   private static float[] spr_u203B_;
   private static float[] spr_u00A7_;
   private static float[] spr_u2046_;
   private sprtmba spr_u2122_;
   private static float spr_u2021_;
   private static float[] spr_u2022_;
   private static float[] spr_u00AE_;
   private static float spr_u00A9_;
   private static final float spr_u2019_ = 0.07F;
   private sprwjba spr_u00B6_;
   private static float[] spr_u201C_;
   private static final float spr_u2018_ = 0.13F;
   private static float spr_u2020_;
   private static final float spr_u2026_ = 0.02F;
   private static float spr_u203C_;
   private sprwjba spr_u201D_;
   private static float[] spr_u2031_;

   @Override
   public int spr_u250C__u00B6_/* $VF was: spr┌¶ */() {
      return this.spr_uFE3B_;
   }

   @Override
   public sprwjba spr_u2585__u00A7_/* $VF was: spr▅§ */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u232C_ = s;
   }

   public sprvqba(sprlmba sprlmba, Object object, sprgkba sprgkba, sprgeba sprgeba) {
      this.spr_u2122_ = new sprtmba(sprlmba, object, sprgkba, sprgeba);
      this.spr_uFE3B_ = 0;
      this.spr_u232C_ = "";
      this.spr_u2122_.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
      this.spr_u201D_ = sprwjba.spr_u2021_;
      this.spr_u00B6_ = sprwjba.spr_u2021_;
      this.spr_u2122_.spr_u252D__u00B6_/* $VF was: spr┭¶ */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
   }

   @Override
   public void spr_u258D__u00B6_/* $VF was: spr▍¶ */(int i) {
      this.spr_uFE3B_ = i;
      this.spr_uFEFF__u2014_ = false;
   }

   @Override
   public void spr_u2536__u00A7_/* $VF was: spr┶§ */(sprwjba sprwjba) {
      this.spr_u201D_ = sprwjba;
   }

   public sprlfja spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphja sprphja) {
      sprlfja a = sprzdba.spr_u2515__u2102_/* $VF was: spr┕ℂ */(
         this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
         this.spr_u2523__u00AC_/* $VF was: spr┣¬ */(),
         this.spr_u250C__u00B6_/* $VF was: spr┌¶ */(),
         this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */(),
         sprphja,
         this.spr_u258A__u00A7_/* $VF was: spr▊§ */(),
         this.spr_u2585__u00A7_/* $VF was: spr▅§ */()
      );
      if (this.spr_uFE3C_ == null) {
         return a;
      }

      ParagraphCollection paragraphcollection = this.spr_uFE3C_.getParagraphs();
      int i = 0;

      int ax;
      for (int i1 = ax = 0; i1 < paragraphcollection.size(); i1 = ++ax) {
         TextRangeCollection textrangecollection = paragraphcollection.get(ax).getTextRanges();

         int k;
         for (int l = k = 0; l < textrangecollection.size(); l = ++k) {
            PortionEx axx;
            if (!Float.valueOf((axx = textrangecollection.get(k)).getFontHeight()).isNaN()
               && axx.getFontHeight() != this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */()) {
               i = 1;
               sprhhp axxx = sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(
                  this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u2543__u250E_/* $VF was: spr╃┎ */(), this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */()
               );
               sprphja axxxx = this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */().spr_u253C__u2122_/* $VF was: spr┼™ */(axx.getText(), axxx);
               sprhhp axxxxx = sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u2543__u250E_/* $VF was: spr╃┎ */(), axx.getFontHeight());
               sprphja sprphjaxx = this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */().spr_u253C__u2122_/* $VF was: spr┼™ */(axx.getText(), axxxxx);
               a.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                  (int)(
                     a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > sprphjaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                        ? a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                        : sprphjaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  )
               );
               a.spr_u2504__u00A7_/* $VF was: spr┄§ */((int)(a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + (sprphjaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */())));
            }
         }

         k = 6;
         if (i != 0) {
            a.spr_u2504__u00A7_/* $VF was: spr┄§ */(a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + k);
         }
      }

      return a;
   }

   @Override
   public sprwjba spr_u258A__u00A7_/* $VF was: spr▊§ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprgea spr_u2540__u00A7_/* $VF was: spr╀§ */() {
      return this.spr_u2122_;
   }

   @Override
   public void spr_u215A__u00A7_/* $VF was: spr⅚§ */(sprwjba sprwjba) {
      this.spr_u00B6_ = sprwjba;
   }

   static {
      float[] afloat = new float[4];
      boolean flag = true;
      afloat[0] = 0.0F;
      afloat[1] = 0.333333F;
      afloat[2] = 0.666667F;
      afloat[3] = 1.0F;
      spr_u201C_ = afloat;
      afloat = new float[4];
      flag = true;
      afloat[0] = 0.0F;
      afloat[1] = 0.1F;
      afloat[2] = 0.9F;
      afloat[3] = 1.0F;
      spr_u00AE_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 1.0F;
      afloat[1] = 1.0F;
      spr_uFE34_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 0.5F;
      afloat[1] = 0.5F;
      spr_u2013_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 2.0F;
      spr_u2022_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 1.5F;
      afloat[1] = 1.0F;
      spr_u2031_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 8.0F;
      afloat[1] = 4.0F;
      spr_u2046_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 4.0F;
      afloat[1] = 2.0F;
      spr_u00AC_ = afloat;
      afloat = new float[4];
      flag = true;
      afloat[0] = 1.0F;
      afloat[1] = 2.0F;
      afloat[2] = 3.0F;
      afloat[3] = 2.0F;
      spr_u2023_ = afloat;
      afloat = new float[4];
      flag = true;
      afloat[0] = 0.5F;
      afloat[1] = 1.0F;
      afloat[2] = 1.5F;
      afloat[3] = 1.0F;
      spr_u203B_ = afloat;
      afloat = new float[6];
      flag = true;
      afloat[0] = 1.0F;
      afloat[1] = 2.0F;
      afloat[2] = 1.0F;
      afloat[3] = 2.0F;
      afloat[4] = 3.0F;
      afloat[5] = 2.0F;
      spr_u224B_ = afloat;
      afloat = new float[6];
      flag = true;
      afloat[0] = 0.5F;
      afloat[1] = 1.0F;
      afloat[2] = 0.5F;
      afloat[3] = 1.0F;
      afloat[4] = 1.5F;
      afloat[5] = 1.0F;
      spr_u00A7_ = afloat;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2516__u2109_/* $VF was: spr┖℉ */(sprxaa sprxaa, TextUnderlineType textunderlinetype, sprpeja sprpeja, sprmqja sprmqja, float f) {
      int i = (int)(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - (sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - f * 4.0F / 3.0F) / 2.0F);
      float f1 = f;
      float[] afloat = null;
      float[] afloat1 = null;
      float f2 = Float.NaN;
      switch (sprprba.spr_u2031_[textunderlinetype.ordinal()]) {
         case 1:
         case 2:

            f1 = f * 0.07F;
            break;
         case 3:
            f1 = f * 0.13F;
            afloat = spr_u201C_;
            break;
         case 4:
            f1 = f * 0.13F;
            break;
         case 5:
            f1 = f * 0.07F;
            afloat1 = spr_uFE34_;
            break;
         case 6:
            f1 = f * 0.13F;
            afloat1 = spr_u2013_;
            break;
         case 7:
            f1 = f * 0.07F;
            afloat1 = spr_u2022_;
            break;
         case 8:
            f1 = f * 0.13F;
            afloat1 = spr_u2031_;
            break;
         case 9:
            f1 = f * 0.07F;
            afloat1 = spr_u2046_;
            break;
         case 10:
            f1 = f * 0.13F;
            afloat1 = spr_u00AC_;
            break;
         case 11:
            f1 = f * 0.07F;
            afloat1 = spr_u2023_;
            break;
         case 12:
            f1 = f * 0.13F;
            afloat1 = spr_u203B_;
            break;
         case 13:
            f1 = f * 0.07F;
            afloat1 = spr_u224B_;
            break;
         case 14:
            f1 = f * 0.13F;
            afloat1 = spr_u00A7_;
            break;
         case 15:
            f1 = f * 0.01F;
            f2 = f * 0.13F - f1;
            break;
         case 16:
            f1 = f * 0.02F;
            f2 = f * 0.13F - f1;
            break;
         case 17:
            f1 = f * 0.07F;
            afloat = spr_u00AE_;
            f2 = f * 0.13F - f1;
      }

      sprfvja sprfvja = new sprfvja(sprmqja, f1);
      if (afloat != null) {
         sprfvja.spr_u322B__u20E1__u2527_/* $VF was: spr㈫⃡┧ */(afloat);
      }

      if (afloat1 != null) {
         sprfvja.spr_u232D__u2520_/* $VF was: spr⌭┠ */(afloat1);
      }

      if (Float.isNaN(f2)) {
         sprxaa.spr_u253D__u00B6_/* $VF was: spr┽¶ */(sprfvja, sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), i, sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), i);
      } else {
         float f3 = sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float f4 = f2 / 2.0F;
         float f5 = f2 * 2.0F;

         for (float f6 = f3; f6 < sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(); f6 = f3 += f5) {
            sprxaa.spr_u21C6__u00B6_/* $VF was: spr⇆¶ */(sprfvja, f3, i - f4, f3 + f2, i + f4);
            sprxaa.spr_u21C6__u00B6_/* $VF was: spr⇆¶ */(sprfvja, f3 + f2, i + f4, f3 + f2, i - f4);
         }
      }
   }

   public boolean spr_u2557__u00AC_/* $VF was: spr╗¬ */() {
      return this.spr_u232C_.length() > 0;
   }

   public sprtmba spr_u2503__u2109_/* $VF was: spr┃℉ */() {
      return this.spr_u2122_;
   }

   @Override
   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u232C_;
   }

   public void spr_u215C__u00AC_/* $VF was: spr⅜¬ */() {
      if (this.spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
         if (this.spr_u2122_.spr_u222F__u2026_/* $VF was: spr∯… */() instanceof sprdmba
            && this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u25A5__u3004_/* $VF was: spr▥〄 */()) {
            return;
         }

         this.spr_u2122_.spr_u2013__u3020_/* $VF was: spr–〠 */();
         int a = this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */().spr_u322F__u20E0__u00A7_/* $VF was: spr㈯⃠§ */();
         if (this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
            && this.spr_u2122_.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
            this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
         }

         List list = new ArrayList();
         spr_u2030_ = this.spr_u2122_.spr_uFE3C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         spr_u00A9_ = this.spr_u2122_.spr_uFE3C_.spr_u3181_();
         if (this.spr_uFE3C_ != null) {
            int j = 0;

            for (sprvqba sprvqba = this; sprvqba.spr_uFE3C_.getParagraphs() != null && j < this.spr_uFE3C_.getParagraphs().getCount(); sprvqba = this) {
               ParagraphEx paragraphex = this.spr_uFE3C_.getParagraphs().get(j);
               int k = 0;

               for (ParagraphEx paragraphex1 = paragraphex;
                  paragraphex1.getTextRanges() != null && k < paragraphex.getTextRanges().getCount();
                  paragraphex1 = paragraphex
               ) {
                  PortionEx ax;
                  if ((ax = paragraphex.getTextRanges().get(k)).getText().trim() != "") {
                     list.add(ax);
                  }

                  k++;
               }

               j++;
            }
         }

         int i1;
         List list1;
         label163: {
            i1 = 0;
            if (list.size() > 1) {
               float f2 = ((PortionEx)list.get(0)).spr_u2022__u2156_/* $VF was: spr•⅖ */();

               int j1;
               for (int l1 = j1 = 1; l1 < list.size(); l1 = j1) {
                  float f5;
                  if ((!Float.isNaN(f5 = ((PortionEx)list.get(j1)).spr_u2022__u2156_/* $VF was: spr•⅖ */()) || !Float.isNaN(f2)) && f5 != f2) {
                     i1 = 1;
                     list1 = list;
                     break label163;
                  }

                  j1++;
                  f2 = f5;
               }
            }

            list1 = list;
         }

         if (list1.size() > 1 && i1 != 0) {
            float f3 = 0.0F;
            float f4 = 0.0F;

            int k1;
            for (int i2 = k1 = 0; i2 < list.size(); i2 = ++k1) {
               PortionEx portionex1;
               float f = (portionex1 = (PortionEx)list.get(k1)).spr_u2022__u2156_/* $VF was: spr•⅖ */() > 0.0F
                  ? portionex1.spr_u2022__u2156_/* $VF was: spr•⅖ */()
                  : this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */();
               sprhhp ax = sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u2543__u250E_/* $VF was: spr╃┎ */(), f);
               sprphja sprphja = this.spr_u2122_
                  .spr_u252C__u2103_/* $VF was: spr┬℃ */()
                  .spr_u2243__u2026_/* $VF was: spr≃… */()
                  .spr_u253C__u2122_/* $VF was: spr┼™ */(((PortionEx)list.get(k1)).getText(), ax);
               f3 += sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               f4 = sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > f4 ? sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : f4;
            }

            if (this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2159__u2026_/* $VF was: spr⅙… */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2109__u2513_/* $VF was: spr℉┓ */()
               < this.spr_u2122_.spr_uFE3C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f3) {
               spr_u2030_ = this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2159__u2026_/* $VF was: spr⅙… */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2109__u2513_/* $VF was: spr℉┓ */() - (int)f3;
            }

            spr_u00A9_ += f4;

            for (int j2 = k1 = 0; j2 < list.size(); j2 = k1) {
               PortionEx portionex2;
               String s1 = (portionex2 = (PortionEx)list.get(k1)).getText();

               try {
                  if (this.spr_uFE3C_.getParagraphs().get(0).getAlignment() == TextAlignmentType.LEFT) {
                     this.spr_u201D_ = sprwjba.spr_u203C_;
                  } else if (this.spr_uFE3C_.getParagraphs().get(0).getAlignment() == TextAlignmentType.RIGHT) {
                     this.spr_u201D_ = sprwjba.spr_u201C_;
                  } else {
                     this.spr_u201D_ = sprwjba.spr_u2021_;
                  }
               } catch (Exception exception) {
               }

               sprhhp sprhhpx = this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */();
               sprmqja sprmqja = this.spr_u2122_.spr_u2592__u00A7_/* $VF was: spr▒§ */();
               int l = portionex2.isBold() != TriState.TRUE && portionex2.isBold() != TriState.NULL ? 0 : 1;
               String s = sprhhpx.spr_u2543__u250E_/* $VF was: spr╃┎ */();
               float f1 = portionex2.spr_u2022__u2156_/* $VF was: spr•⅖ */() > 0.0F
                  ? portionex2.spr_u2022__u2156_/* $VF was: spr•⅖ */()
                  : this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */();
               sprhhpx = sprhhp.spr_u2518__u2520_/* $VF was: spr┘┠ */(s, f1, l);
               if (portionex2.getFill().getFillType() != FillFormatType.UN_DEFINED
                  && portionex2.getFill() != null
                  && portionex2.getFill().getSolidColor() != null) {
                  sprmqja = portionex2.getFill().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */();
               }

               sprphja sprphja = this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */().spr_u253C__u2122_/* $VF was: spr┼™ */(s1, sprhhpx);
               sprpeja ax = new sprpeja(
                  (int)spr_u2030_,
                  (int)(spr_u00A9_ - sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()),
                  (int)Math.ceil(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()),
                  (int)sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               );
               sprzdba.spr_u2512__u2102_/* $VF was: spr┒ℂ */(
                  this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(), ax, s1, this.spr_uFE3B_, sprhhpx, sprmqja, this.spr_u201D_, this.spr_u00B6_
               );
               spr_u2020_ = sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               spr_u2021_ = sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               k1++;
               spr_u2030_ = spr_u2030_ + spr_u2020_;
            }
         } else {
            sprpeja sprpeja = new sprpeja(
               this.spr_u2122_.spr_uFE3C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               this.spr_u2122_.spr_uFE3C_.spr_u3181_(),
               this.spr_u2122_.spr_uFE3C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               this.spr_u2122_.spr_uFE3C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            sprlfja sprlfja = sprzdba.spr_u2542__u2102_/* $VF was: spr╂ℂ */(
               this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(), this.spr_u232C_, this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */()
            );
            if (this.spr_uFE3B_ == 0 && sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > this.spr_u2122_.spr_uFE3C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
               sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            }

            if (this.spr_uFE3C_ != null
               && this.spr_uFE3C_.getTextRange() != null
               && this.spr_uFE3C_.getTextRange().getFormat().getHighlightColor() != null
               && this.spr_uFE3C_.getTextRange().getFormat().getHighlightColor().getColorType() == ColorType.RGB) {
               sprphja sprphja = this.spr_u2122_
                  .spr_u252C__u2103_/* $VF was: spr┬℃ */()
                  .spr_u2243__u2026_/* $VF was: spr≃… */()
                  .spr_u253C__u2122_/* $VF was: spr┼™ */(this.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */());
               spricja ax = new sprpgja(this.spr_uFE3C_.getTextRange().getHighlightColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
               if (this.spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 90) {
                  this.spr_u2122_
                     .spr_u252C__u2103_/* $VF was: spr┬℃ */()
                     .spr_u2243__u2026_/* $VF was: spr≃… */()
                     .spr_u25CF__u00B6_/* $VF was: spr●¶ */(
                        ax, new sprpeja((int)spr_u2030_ + 1, (int)spr_u00A9_, (int)sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), (int)sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                     );
               }
            }

            sprzdba.spr_u2512__u2102_/* $VF was: spr┒ℂ */(
               this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
               sprpeja,
               this.spr_u2523__u00AC_/* $VF was: spr┣¬ */(),
               this.spr_uFE3B_,
               this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */(),
               this.spr_u2122_.spr_u2592__u00A7_/* $VF was: spr▒§ */(),
               this.spr_u201D_,
               this.spr_u00B6_
            );
            TextUnderlineType textunderlinetype;
            if (this.spr_uFE3C_ != null
               && this.spr_uFE3C_.getParagraphs() != null
               && this.spr_uFE3C_.getParagraphs().size() > 0
               && this.spr_uFE3C_.getParagraphs().get(0).getDefaultCharacterProperties() != null
               && (textunderlinetype = this.spr_uFE3C_.getParagraphs().get(0).getDefaultCharacterProperties().getTextUnderlineType()).getValue() > 0) {
               spr_u2516__u2109_/* $VF was: spr┖℉ */(
                  this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
                  textunderlinetype,
                  sprpeja,
                  this.spr_u2122_.spr_u2592__u00A7_/* $VF was: spr▒§ */(),
                  this.spr_u2122_.spr_u224B__u2018_/* $VF was: spr≋‘ */().spr_u252F__u2013_/* $VF was: spr┯– */()
               );
            }
         }

         if (this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
            && this.spr_u2122_.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
            this.spr_u2122_.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(a);
         }
      }
   }
}
