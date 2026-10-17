package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;

public final class sprjwaa extends sprptaa {
   private static final int spr_u2339_ = 256;
   private static final int spr_u21A0_ = 1;
   private spreoaa spr_u233B_;
   private static float[][] spr_u224C_;
   private float spr_u232D_;
   private sprrpaa spr_u222E_;
   private sprzcba spr_u232C_;
   private static float[][] spr_u224B_;
   private int spr_uFE34_;
   public sprxqaa spr_u2042_;
   private sprqwaa spr_u2030_;
   private static float[][] spr_uFE3C_;
   private sprjqaa spr_u2023_;
   private boolean spr_u2013_;
   public Long spr_uFEFF__u2014_;
   private String spr_u00AC_;
   private sprfqja spr_uFE3B_;
   private static sprqeka spr_u203B_ = new sprqeka();
   private static final int spr_u00A7_ = 4096;
   private static final int spr_u2046_ = 16;
   public int spr_u2122_;
   private StringBuilder spr_u2021_;
   private sprzcba spr_u2022_;
   private static float[][] spr_u00AE_;
   private boolean spr_u00A9_;
   private sprwvn spr_u00B6_;
   private boolean spr_u201C_;
   private sprgmga spr_u2018_;
   public Boolean spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private float spr_u201D_ = 576.0F;
   private StringBuilder spr_u2031_;

   private static String spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(float coordinate) {
      return spruwga.spr_u2243_/* $VF was: spr≃ */((int)((double)coordinate + 0.5));
   }

   private String spr_u2506__u322E__u20DE_/* $VF was: spr┆㈮⃞ */(String source) {
      return source.replaceAll(sprhdaa.spr_u2156__u201C_("1"), "");
   }

   private String spr_u2026__u322E__u20DE_/* $VF was: spr…㈮⃞ */(String source) {
      String[] patterns = new String[] {
         sprhdaa.spr_u2156__u201C_("\u04ff\u04b2"),
         spraada.spr_u2156__u201C_("\u04c7\u04b9"),
         sprhdaa.spr_u2156__u201C_("\u04f9\u04b4"),
         spraada.spr_u2156__u201C_("\u04c5\u04bb")
      };
      for (String pattern : patterns) {
         String previous;
         do {
            previous = source;
            source = previous.replaceAll(pattern, pattern.substring(1));
         } while (source.length() != previous.length());
      }
      return source;
   }

   private static String spr_u2533__u322E__u20DE_(String id) {
      return new StringBuilder().insert(0, spraada.spr_u2156__u201C_("H1Qk\u001e")).append(id).append(')').toString();
   }

   private static float spr_u2535__u322E__u20DE_(float x, float y, float angle) {
      return (float)(x * Math.cos((double)(angle / 180.0F) * Math.PI) + y * Math.sin((double)(angle / 180.0F) * Math.PI));
   }

   private static String spr_u2328__u322E__u20DE_(float position) {
      int value = (int)(position * 1296.0F);
      if (value < 0) value = 0;
      if (value >= 1296) value = 1295;
      char[] digits = new char[] {(char)(value / 36 < 10 ? 48 + value / 36 : 65 + value / 36 - 10), (char)(value % 36 < 10 ? 48 + value % 36 : 65 + value % 36 - 10)};
      return new String(digits);
   }

   private static String spr_u3027__u3181_(spragp stops) {
      int count = stops.size();
      if (count < 1) return "";
      StringBuilder result = new StringBuilder(11 * count - 4);
      sprmqja color = (sprmqja)stops.spr_u253C__u250D_(0);
      if (color.spr_u2589__u233C__uFEFF__u2014_() != 255) {
         result.append(String.format(spraada.spr_u2156__u201C_("fEs\u000f"), color.spr_u2589__u233C__uFEFF__u2014_()));
      }
      Object[] channels = {color.spr_u201D__u233E__uFEFF__u2014_(), color.spr_u2156__u233C__uFEFF__u2014_(), color.spr_u2018__u233E__uFEFF__u2014_()};
      sprghha.spr_u252B__u21C7__uFEFF__u2014_(result, sprhdaa.spr_u2156__u201C_("\u0007\u0001FINL\u0007\u0000FINL\u0007\u0003FINL"), channels);
      for (int i = 1; i < count - 1; i++) {
         result.append('_');
         color = (sprmqja)stops.spr_u253C__u250D_(i);
         result.append(spr_u2328__u322E__u20DE_(((Float)stops.spr_u2153__u2326_(i)).floatValue()));
         if (color.spr_u2589__u233C__uFEFF__u2014_() != 255) {
            result.append(String.format(spraada.spr_u2156__u201C_("fEs\u000f"), color.spr_u2589__u233C__uFEFF__u2014_()));
         }
         channels = new Object[] {color.spr_u201D__u233E__uFEFF__u2014_(), color.spr_u2156__u233C__uFEFF__u2014_(), color.spr_u2018__u233E__uFEFF__u2014_()};
         sprghha.spr_u252B__u21C7__uFEFF__u2014_(result, sprhdaa.spr_u2156__u201C_("\u0007\u0001FINL\u0007\u0000FINL\u0007\u0003FINL"), channels);
      }
      if (count > 1) {
         result.append('_');
         color = (sprmqja)stops.spr_u253C__u250D_(count - 1);
         if (color.spr_u2589__u233C__uFEFF__u2014_() != 255) {
            result.append(String.format(spraada.spr_u2156__u201C_("fEs\u000f"), color.spr_u2589__u233C__uFEFF__u2014_()));
         }
         result.append(String.format(sprhdaa.spr_u2156__u201C_("YIL\u0003"), color.spr_u2589__u233C__uFEFF__u2014_()));
         channels = new Object[] {color.spr_u201D__u233E__uFEFF__u2014_(), color.spr_u2156__u233C__uFEFF__u2014_(), color.spr_u2018__u233E__uFEFF__u2014_()};
         sprghha.spr_u252B__u21C7__uFEFF__u2014_(result, spraada.spr_u2156__u201C_("8\ryEq@8\fyEq@8\u000fyEq@"), channels);
      }
      return result.toString();
   }

   private String spr_u2522__u322E__u20DE_(spreiba style, sprhdba length, sprqiba width, boolean startMarker, sprmqja color, float[] inset) {
      inset[0] = 0.0F;
      if (style == spreiba.spr_u00B6_) return "none";
      Object[] alpha = {color.spr_u2589__u233C__uFEFF__u2014_()};
      Object[] red = {color.spr_u201D__u233E__uFEFF__u2014_()};
      Object[] green = {color.spr_u2156__u233C__uFEFF__u2014_()};
      Object[] blue = {color.spr_u2018__u233E__uFEFF__u2014_()};
      String key = this.spr_u2042_.spr_u00AC__u3180_(
         (startMarker ? spraada.spr_u2156__u201C_("P0b") : sprhdaa.spr_u2156__u201C_("\\\u0019n"))
            + style + '_' + length.spr_u2540_() + 'x' + width.spr_u2540_()
            + String.format(spraada.spr_u2156__u201C_("f\rqE"), alpha)
            + String.format(sprhdaa.spr_u2156__u201C_("Y\u0001NI"), red)
            + String.format(spraada.spr_u2156__u201C_("f\rqE"), green)
            + String.format(sprhdaa.spr_u2156__u201C_("Y\u0001NI"), blue),
         spraada.spr_u2156__u201C_("\"U")
      );
      Object existing = this.spr_u2042_.spr_u2019_.spr_u2447__u00A9_(key);
      if (existing != null) {
         inset[0] = ((sprxsaa)existing).spr_u2020_;
         return key;
      }
      if (!this.spr_u222E_.spr_u2590__u3180_()) {
         sprmgba.spr_u2156__u322D__u20DF_(style, length, width, inset);
      }
      this.spr_u2042_.spr_u2019_.spr_u257A__u00AC_(key,
         new sprxsaa(style, length, width, startMarker, color, inset[0]));
      return key;
   }

   private void spr_u252B__u3181_(sprmgba lineParam, boolean disableArrowheads, sprybba fillParam) throws Exception {
      float markerInset = 0.0F;
      if (lineParam != null && lineParam.spr_u215E__u322E__u20DE_()) {
         float strokeWidth = (float)lineParam.spr_u222B__u00AC_() * this.spr_u232D_;
         if (strokeWidth < 0.001F && this.spr_u2020_.booleanValue()) strokeWidth *= 1000.0F;
         if (Math.abs(strokeWidth) <= Float.MIN_VALUE) strokeWidth = 6.0F;
         float[] dash = (float[])this.spr_u203B_.spr_u2447__u00A9_(lineParam.spr_u252E__u00A7_());
         if (dash != null && dash.length > 0) {
            StringBuilder dashText = new StringBuilder();
            if (lineParam.spr_u2242__u253A_() == com.spire.presentation.LineCapStyle.ROUND) {
               dashText.append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_((dash[0] - 1.0F) * strokeWidth));
               int sign = 1;
               for (int i = 1; i < dash.length; i++) {
                  dashText.append(',').append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_((dash[i] + sign) * strokeWidth));
                  sign = -sign;
               }
               this.spr_u2018_.spr_u253B__u00A9_(sprhdaa.spr_u2156__u201C_("\u000fE\u000e^\u0017TQU\u001dB\u0014P\u000eC\u001dH"), dashText.toString());
            } else {
               dashText.append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_(dash[0] * strokeWidth));
               for (int i = 1; i < dash.length; i++) dashText.append(',').append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_(dash[i] * strokeWidth));
               this.spr_u2018_.spr_u253B__u00A9_(sprhdaa.spr_u2156__u201C_("\u000fE\u000e^\u0017TQU\u001dB\u0014P\u000eC\u001dH"), dashText.toString());
            }
         }
         if (lineParam.spr_u2242__u253A_() == com.spire.presentation.LineCapStyle.ROUND)
            this.spr_u2018_.spr_u253B__u00A9_(spraada.spr_u2156__u201C_("0I1R(XnQ*S&^\"M"), "round");
         if (!disableArrowheads && lineParam.spr_u2524__u2539_() != spreiba.spr_u00B6_) {
            float[] inset = {markerInset};
            String id = this.spr_u2522__u322E__u20DE_(lineParam.spr_u2524__u2539_(), lineParam.spr_u25D0__u3180_(), lineParam.spr_u215C__u3180_(), true, lineParam.spr_u25A9__u322D__u20DF_(), inset);
            markerInset = inset[0];
            this.spr_u2018_.spr_u253B__u00A9_("marker-start", spr_u2533__u322E__u20DE_(id));
         }
         if (!disableArrowheads && lineParam.spr_u2510__u2539_() != spreiba.spr_u00B6_) {
            sprmqja color = lineParam.spr_u25A9__u322D__u20DF_();
            if (lineParam.spr_u203C_.spr_u2583__u322E__u20DE_() == sprogba.spr_u2026_) {
               spragp stops = lineParam.spr_u203C_.spr_u25A5__u322D__u20DF_();
               float last = 0.0F;
               for (Object position : stops.spr_u257C__u00AC_()) last = Math.max(last, ((Float)position).floatValue());
               color = (sprmqja)stops.spr_u2447__u00A9_(Float.valueOf(last));
            }
            float[] inset = {markerInset};
            String id = this.spr_u2522__u322E__u20DE_(lineParam.spr_u2510__u2539_(), lineParam.spr_u2444__u3180_(), lineParam.spr_u250A__u3180_(), false, color, inset);
            markerInset = inset[0];
            this.spr_u2018_.spr_u253B__u00A9_("marker-end", spr_u2533__u322E__u20DE_(id));
         }
         this.spr_u2018_.spr_u253B__u00A9_("stroke-width", spruwga.spr_u00AC__u06E9__uFEFF__u2014_(strokeWidth));
         if (lineParam.spr_u2031_) {
            this.spr_u251D__u322E__u20DE_(lineParam.spr_u203C_, "stroke", "stroke-opacity");
         } else {
            this.spr_u2018_.spr_u253B__u00A9_("stroke", spr_u2580__u3181_(lineParam.spr_u25A9__u322D__u20DF_()));
         }
      }
      this.spr_u251D__u322E__u20DE_(fillParam, "fill", spraada.spr_u2156__u201C_("%T/Qnr3\\ T7D"));
   }

      private void spr_u251D__u322E__u20DE_(com.spire.presentation.packages.sprybba arg0, java.lang.String arg1, java.lang.String arg2) throws java.lang.Exception {
      if (arg0 == null) {
         com.spire.presentation.packages.sprgmga recoveredValue0 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2018_;
         java.lang.String recoveredValue1 = "none";
         ((com.spire.presentation.packages.sprgmga)(recoveredValue0)).spr_u253B__u00A9_((java.lang.String)(arg1), (java.lang.String)(recoveredValue1));
         return;
      } else {
         com.spire.presentation.packages.sprbhba recoveredValue2 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2583_();
         com.spire.presentation.packages.sprbhba recoveredValue3 = com.spire.presentation.packages.sprbhba.spr_u00B6_;
         if (((java.lang.Object)(recoveredValue2)) == ((java.lang.Object)(recoveredValue3))) {
            com.spire.presentation.packages.sprgmga recoveredValue4 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2018_;
            java.lang.String recoveredValue5 = "none";
            ((com.spire.presentation.packages.sprgmga)(recoveredValue4)).spr_u253B__u00A9_((java.lang.String)(arg1), (java.lang.String)(recoveredValue5));
            return;
         } else {
            int[] recoveredValue6 = com.spire.presentation.packages.sprzqaa.spr_u2026_;
            com.spire.presentation.packages.sprbhba recoveredValue7 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2583_();
            int recoveredValue8 = ((com.spire.presentation.packages.sprbhba)(recoveredValue7)).ordinal();
            int recoveredValue9 = recoveredValue6[recoveredValue8];
            switch ((int)(recoveredValue9)) {
               case 1: default: {
               com.spire.presentation.packages.sprgmga recoveredValue10 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2018_;
               com.spire.presentation.packages.sprmqja recoveredValue11 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
               java.lang.String recoveredValue12 = com.spire.presentation.packages.sprjwaa.spr_u2580__u3181_((com.spire.presentation.packages.sprmqja)(recoveredValue11));
               ((com.spire.presentation.packages.sprgmga)(recoveredValue10)).spr_u253B__u00A9_((java.lang.String)(arg1), (java.lang.String)(recoveredValue12));
               com.spire.presentation.packages.sprmqja recoveredValue13 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
               int recoveredValue14 = ((com.spire.presentation.packages.sprmqja)(recoveredValue13)).spr_u2589__u233C__uFEFF__u2014_();
               if (!(recoveredValue14 >= 255)) {
                  com.spire.presentation.packages.sprgmga recoveredValue15 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprmqja recoveredValue16 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
                  java.lang.String recoveredValue17 = com.spire.presentation.packages.sprjwaa.spr_u215D__u3181_((com.spire.presentation.packages.sprmqja)(recoveredValue16));
                  ((com.spire.presentation.packages.sprgmga)(recoveredValue15)).spr_u253B__u00A9_((java.lang.String)(arg2), (java.lang.String)(recoveredValue17));
                  return;
               }
               return;
               }
               case 2: {
               com.spire.presentation.packages.sprjwaa recoveredValue18 = (com.spire.presentation.packages.sprjwaa)(this);
               looprecoveredValue19: while (true) {
                  if (!(0 != 0)) {
                     java.lang.String recoveredValue20 = recoveredValue18.spr_u253C__u3181_((com.spire.presentation.packages.sprybba)(arg0));
                     java.lang.String recoveredValue21 = recoveredValue20;
                     com.spire.presentation.packages.sprgmga recoveredValue22 = ((com.spire.presentation.packages.sprjwaa)(recoveredValue18)).spr_u2018_;
                     java.lang.String recoveredValue23 = com.spire.presentation.packages.sprjwaa.spr_u2533__u322E__u20DE_((java.lang.String)(recoveredValue21));
                     ((com.spire.presentation.packages.sprgmga)(recoveredValue22)).spr_u253B__u00A9_((java.lang.String)(arg1), (java.lang.String)(recoveredValue23));
                     return;
                  }
                  com.spire.presentation.packages.sprjwaa recoveredValue24 = (com.spire.presentation.packages.sprjwaa)(recoveredValue18);
                  recoveredValue18 = recoveredValue24;
                  continue looprecoveredValue19;
               }
               }
               case 3: {
               java.lang.String recoveredValue25 = this.spr_u2122__u322E__u20DE_((com.spire.presentation.packages.sprybba)(arg0));
               java.lang.String recoveredValue26 = recoveredValue25;
               com.spire.presentation.packages.sprgmga recoveredValue27 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2018_;
               java.lang.String recoveredValue28 = com.spire.presentation.packages.sprjwaa.spr_u2533__u322E__u20DE_((java.lang.String)(recoveredValue26));
               ((com.spire.presentation.packages.sprgmga)(recoveredValue27)).spr_u253B__u00A9_((java.lang.String)(arg1), (java.lang.String)(recoveredValue28));
               return;
               }
               case 4: {
               java.lang.String recoveredValue29 = this.spr_u2543__u322E__u20DE_((com.spire.presentation.packages.sprybba)(arg0));
               java.lang.String recoveredValue30 = recoveredValue29;
               com.spire.presentation.packages.sprgmga recoveredValue31 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2018_;
               java.lang.String recoveredValue32 = com.spire.presentation.packages.sprjwaa.spr_u2533__u322E__u20DE_((java.lang.String)(recoveredValue30));
               ((com.spire.presentation.packages.sprgmga)(recoveredValue31)).spr_u253B__u00A9_((java.lang.String)(arg1), (java.lang.String)(recoveredValue32));
               return;
               }
               case 5: {
               java.lang.String recoveredValue33 = this.spr_u25A4__u3181_((com.spire.presentation.packages.sprybba)(arg0));
               java.lang.String recoveredValue34 = recoveredValue33;
               com.spire.presentation.packages.sprgmga recoveredValue35 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2018_;
               java.lang.String recoveredValue36 = com.spire.presentation.packages.sprjwaa.spr_u2533__u322E__u20DE_((java.lang.String)(recoveredValue34));
               ((com.spire.presentation.packages.sprgmga)(recoveredValue35)).spr_u253B__u00A9_((java.lang.String)(arg1), (java.lang.String)(recoveredValue36));
               return;
               }
            }
         }
      }
   }


   private void spr_u2547__u3181_(sprybba fillParam, String[] shapeId) {
      shapeId[0] = sprhdaa.spr_u2156__u201C_("B\fn") + this.spr_u203C_++;
      sprgeja bounds = fillParam.spr_u2534__u2026_();
      sprsuja[] points;
      sprsuja center;
      switch (sprzqaa.spr_u2031_[fillParam.spr_u2530__u2539_().ordinal()]) {
         default: {
            sprdrja customPath = fillParam.spr_u201D__u322D__u20DF_();
            if (customPath != null) {
               points = customPath.spr_u258D__u2515_();
            } else {
               points = new sprsuja[] {
                  new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u250E__u250A_()),
                  new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u250E__u250A_()),
                  new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u2518__u250A_()),
                  new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u2518__u250A_()),
                  new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u250E__u250A_())
               };
            }
            center = new sprsuja((bounds.spr_u2580__u2509_() + bounds.spr_u2109__u2513_()) / 2.0F,
               (bounds.spr_u250E__u250A_() + bounds.spr_u2518__u250A_()) / 2.0F);
            break;
         }
         case 2:
            points = new sprsuja[] {new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u250E__u250A_()), new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u2518__u250A_()), new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u2518__u250A_())};
            center = new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u250E__u250A_());
            break;
         case 3:
            points = new sprsuja[] {new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u2518__u250A_()), new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u2518__u250A_()), new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u250E__u250A_())};
            center = new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u250E__u250A_());
            break;
         case 4:
            points = new sprsuja[] {new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u250E__u250A_()), new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u250E__u250A_()), new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u2518__u250A_())};
            center = new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u2518__u250A_());
            break;
         case 5:
            points = new sprsuja[] {new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u2518__u250A_()), new sprsuja(bounds.spr_u2580__u2509_(), bounds.spr_u250E__u250A_()), new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u250E__u250A_())};
            center = new sprsuja(bounds.spr_u2109__u2513_(), bounds.spr_u2518__u250A_());
            break;
      }
      spragp stops = fillParam.spr_u2535__u322D__u20DF_(true);
      String relationship = spr_u2533__u322E__u20DE_(new StringBuilder(spraada.spr_u2156__u201C_(" Q3b"))
         .append(sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u2042_.spr_u201D_, shapeId[0])).toString());
      for (int i = 1; i < points.length; i++) {
         sprsuja current = points[i], previous = points[i - 1];
         if (Math.abs(current.spr_u2546__uFEFF__u2014_() - previous.spr_u2546__uFEFF__u2014_()) + Math.abs(current.spr_u3181_() - previous.spr_u3181_()) < 1.0F
            || Math.abs(current.spr_u2546__uFEFF__u2014_() - center.spr_u2546__uFEFF__u2014_()) + Math.abs(current.spr_u3181_() - center.spr_u3181_()) < 1.0F
            || Math.abs(previous.spr_u2546__uFEFF__u2014_() - center.spr_u2546__uFEFF__u2014_()) + Math.abs(previous.spr_u3181_() - center.spr_u3181_()) < 1.0F) continue;

         float dx = current.spr_u2546__uFEFF__u2014_() - previous.spr_u2546__uFEFF__u2014_();
         float dy = current.spr_u3181_() - previous.spr_u3181_();
         float projection = (dy * (center.spr_u2546__uFEFF__u2014_() - previous.spr_u2546__uFEFF__u2014_())
            - dx * (center.spr_u3181_() - previous.spr_u3181_())) / (dy * dy + dx * dx);
         float offsetX = -dy * projection;
         float offsetY = dx * projection;
         float angle = (float)(Math.atan2(offsetY, offsetX) * 180.0 / Math.PI);
         angle = (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)angle) * 1.0F;
         float min = spr_u2535__u322E__u20DE_(center.spr_u2546__uFEFF__u2014_(), center.spr_u3181_(), angle);
         float max = min;
         float second = spr_u2535__u322E__u20DE_(center.spr_u2546__uFEFF__u2014_() + offsetX, center.spr_u3181_() + offsetY, angle);
         if (min > second) min = second;
         if (max < second) max = second;
         float sweep = (max - min) * 2.0F;
         float start = min % sweep;
         if (start < 0.0F) start += sweep;
         sprnoaa marker = new sprnoaa((int)angle, stops,
            (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(sweep * 4096.0F)),
            (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(start / sweep * 256.0F)));
         String cacheKey = new StringBuilder(sprhdaa.spr_u2156__u201C_("]\u001bn"))
            .append(spr_u3027__u3181_(stops)).append('_').append(spruwga.spr_u2243_(marker.spr_u203C_))
            .append('_').append(String.format(spraada.spr_u2156__u201C_("fE"), marker.spr_u201D_))
            .append('_').append(String.format(sprhdaa.spr_u2156__u201C_("YI"), marker.spr_u2031_)).toString();
         if (this.spr_u2042_.spr_u00A9_.get(cacheKey) == null) this.spr_u2042_.spr_u00A9_.put(cacheKey, marker);
         this.spr_u2018_.spr_u251D__u25A7_("path");
         String path = new StringBuilder("M").append(spr_u215E__u3181_(center.spr_u2546__uFEFF__u2014_())).append(',')
            .append(spr_u215E__u3181_(center.spr_u3181_())).append(spraada.spr_u2156__u201C_("cq"))
            .append(spr_u215E__u3181_(previous.spr_u2546__uFEFF__u2014_())).append(',').append(spr_u215E__u3181_(previous.spr_u3181_()))
            .append(sprhdaa.spr_u2156__u201C_("\\}"))
            .append(spr_u215E__u3181_(current.spr_u2546__uFEFF__u2014_())).append(',').append(spr_u215E__u3181_(current.spr_u3181_()))
            .append(spraada.spr_u2156__u201C_("cG")).toString();
         this.spr_u2018_.spr_u253B__u00A9_("d", path);
         this.spr_u2018_.spr_u253B__u00A9_("fill", spr_u2533__u322E__u20DE_(cacheKey));
         this.spr_u2018_.spr_u253B__u00A9_("stroke", spr_u2533__u322E__u20DE_(cacheKey));
         this.spr_u2018_.spr_u253B__u00A9_("stroke-width", sprhdaa.spr_u2156__u201C_("\t"));
         this.spr_u2018_.spr_u253B__u00A9_(spraada.spr_u2156__u201C_("^/T3\u00103\\7U"), relationship);
         this.spr_u2018_.spr_u2546__u25A8_();
      }
   }

   private String spr_u2019__u322E__u20DE_(byte[] data, String contentType, String extension, int referrer) {
      sprdaaa[] kind = new sprdaaa[1];
      sprkaa ole = this.spr_u222E_.spr_u2521__u3180_();
      int index = this.spr_u2042_.spr_u2026_.spr_u215F__u25A0_(ole, data, data, "image", contentType, extension, kind);
      sprdaaa result = kind[0];
      if (result == sprdaaa.spr_u201D_) {
         String relationship = ole.spr_u2593__u2122_(index, referrer);
         if (relationship != null) {
            ole.spr_u2158__u2122_(index, data);
            return relationship;
         }
         result = sprdaaa.spr_u2031_;
      }
      if (result == sprdaaa.spr_u203C_) {
         return sprhdaa.spr_u2156__u201C_("U\u001dE\u001d\u000bGS\u001dB\u0019\u0007H\u001d")
            + sprpkja.spr_uFE3C__u2021_(data, 0, data.length);
      }
      return "null";
   }

      private void spr_u250D__u3181_(java.lang.String arg0, com.spire.presentation.packages.spruzaa arg1, float arg2, float arg3, com.spire.presentation.packages.sprclja arg4) {
      com.spire.presentation.packages.sprxqaa recoveredValue0 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
      com.spire.presentation.packages.spralq recoveredValue1 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue0)).spr_u00B6_;
      java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.spralq)(recoveredValue1)).get((java.lang.Object)(arg0));
      java.lang.Class recoveredValue3 = com.spire.presentation.packages.sprsuaa.class;
      java.lang.Object recoveredValue4 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue2), (java.lang.Class)(recoveredValue3));
      com.spire.presentation.packages.sprsuaa recoveredValue5 = (com.spire.presentation.packages.sprsuaa)((java.lang.Object)(recoveredValue4));
      com.spire.presentation.packages.sprsuaa recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprsuja[] recoveredValue7 = new com.spire.presentation.packages.sprsuja[2];
      com.spire.presentation.packages.sprsuja recoveredValue9 = new com.spire.presentation.packages.sprsuja((float)(arg2), (float)(0.0F));
      ((java.lang.Object[])(recoveredValue7))[0] = recoveredValue9;
      com.spire.presentation.packages.sprsuja recoveredValue11 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(arg3));
      ((java.lang.Object[])(recoveredValue7))[1] = recoveredValue11;
      com.spire.presentation.packages.sprsuja[] recoveredValue12 = recoveredValue7;
      com.spire.presentation.packages.sprqgp recoveredValue13 = ((com.spire.presentation.packages.sprptaa)(this)).spr_u2026_;
      com.spire.presentation.packages.sprcsaa.spr_u258E__u25A5_((com.spire.presentation.packages.sprqgp)(recoveredValue13), (com.spire.presentation.packages.sprsuja[])(recoveredValue12));
      com.spire.presentation.packages.sprsuja recoveredValue14 = recoveredValue12[0];
      com.spire.presentation.packages.sprsuja recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprsuja)(recoveredValue14)).spr_u2546__uFEFF__u2014_();
      float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(recoveredValue15)).spr_u2546__uFEFF__u2014_();
      float recoveredValue18 = (recoveredValue16 * recoveredValue17);
      float recoveredValue19 = ((com.spire.presentation.packages.sprsuja)(recoveredValue15)).spr_u3181_();
      float recoveredValue20 = ((com.spire.presentation.packages.sprsuja)(recoveredValue15)).spr_u3181_();
      float recoveredValue21 = (recoveredValue19 * recoveredValue20);
      float recoveredValue22 = (recoveredValue18 + recoveredValue21);
      double recoveredValue23 = (double)(recoveredValue22);
      double recoveredValue24 = java.lang.Math.sqrt((double)(recoveredValue23));
      double recoveredValue25 = (recoveredValue24 + 0.5D);
      int recoveredValue26 = (int)(recoveredValue25);
      int recoveredValue27 = recoveredValue26;
      com.spire.presentation.packages.sprsuja recoveredValue28 = recoveredValue12[1];
      com.spire.presentation.packages.sprsuja recoveredValue29 = recoveredValue28;
      float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
      float recoveredValue31 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
      float recoveredValue32 = (recoveredValue30 * recoveredValue31);
      float recoveredValue33 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
      float recoveredValue34 = ((com.spire.presentation.packages.sprsuja)(recoveredValue29)).spr_u3181_();
      float recoveredValue35 = (recoveredValue33 * recoveredValue34);
      float recoveredValue36 = (recoveredValue32 + recoveredValue35);
      double recoveredValue37 = (double)(recoveredValue36);
      double recoveredValue38 = java.lang.Math.sqrt((double)(recoveredValue37));
      double recoveredValue39 = (recoveredValue38 + 0.5D);
      int recoveredValue40 = (int)(recoveredValue39);
      int recoveredValue41 = recoveredValue40;
      if (!(recoveredValue6 == null)) {
         int recoveredValue42 = ((com.spire.presentation.packages.sprsuaa)(recoveredValue6)).spr_u203C_;
         int recoveredValue43 = java.lang.Math.max((int)(recoveredValue42), (int)(recoveredValue27));
         ((com.spire.presentation.packages.sprsuaa)(recoveredValue6)).spr_u203C_ = recoveredValue43;
         int recoveredValue44 = ((com.spire.presentation.packages.sprsuaa)(recoveredValue6)).spr_u2031_;
         int recoveredValue45 = java.lang.Math.max((int)(recoveredValue44), (int)(recoveredValue41));
         ((com.spire.presentation.packages.sprsuaa)(recoveredValue6)).spr_u2031_ = recoveredValue45;
         return;
      }
      com.spire.presentation.packages.sprsuaa recoveredValue47 = new com.spire.presentation.packages.sprsuaa((com.spire.presentation.packages.spruzaa)(arg1), (int)(recoveredValue27), (int)(recoveredValue41), (com.spire.presentation.packages.sprclja)(arg4));
      com.spire.presentation.packages.sprsuaa recoveredValue48 = recoveredValue47;
      com.spire.presentation.packages.sprxqaa recoveredValue49 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
      com.spire.presentation.packages.spralq recoveredValue50 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue49)).spr_u00B6_;
      java.lang.Object recoveredValue51 = ((com.spire.presentation.packages.spralq)(recoveredValue50)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue48));
      return;
   }


   private String spr_u258B__u3181_/* $VF was: spr▋ㆁ */(sprhsaa image, float width, float height) throws Exception {
      String key = this.spr_u2042_.spr_u00AC__u3180_(image.spr_u2539__u2018_(), "pic");
      if (image.spr_u2525__u2506_() == sprclja.spr_u2155__u233A__uFEFF__u2014_()) {
         this.spr_u250D__u3181_(key, new spruzaa(((sprwsaa)image.spr_u2026_).spr_u246B__u258A_(), key), width, height, sprclja.spr_u2155__u233A__uFEFF__u2014_());
      } else if (image.spr_u2525__u2506_() == sprclja.spr_u25D1__u233A__uFEFF__u2014_()) {
         this.spr_u250D__u3181_(key, new spruzaa(image.spr_u2013__u2508_(), key), width, height, sprclja.spr_u25D1__u233A__uFEFF__u2014_());
      } else if (image.spr_u2525__u2506_() == sprclja.spr_u06E9__u233A__uFEFF__u2014_()) {
         this.spr_u250D__u3181_(key, new spruzaa(image.spr_u2026_.spr_u2013__u2508_(), key), width, height, sprclja.spr_u06E9__u233A__uFEFF__u2014_());
      } else {
         this.spr_u250D__u3181_(key, new spruzaa(image.spr_u2013__u2508_(), key), width, height, sprclja.spr_u2590__u2339__uFEFF__u2014_());
      }
      return key;
   }

   private String spr_u2551__u322E__u20DE_(sprrar embedded, float width, float height) {
      String key = this.spr_u2042_.spr_u00AC__u3180_(embedded.spr_u25D1__u2539_(), "pic");
      String type = embedded.getContentType();
      sprclja format;
      if ("image/x-wmf".equals(type)) {
         format = sprclja.spr_u2155__u233A__uFEFF__u2014_();
      } else if ("image/x-emf".equals(type)) {
         format = sprclja.spr_u25D1__u233A__uFEFF__u2014_();
      } else if ("image/jpeg".equals(type)) {
         format = sprclja.spr_u06E9__u233A__uFEFF__u2014_();
      } else {
         format = sprclja.spr_u2590__u2339__uFEFF__u2014_();
      }
      this.spr_u250D__u3181_(key, new spruzaa(embedded.spr_u2541__u2539_(), key), width, height, format);
      return key;
   }

   private static void spr_u3028__u3181_/* $VF was: spr〨ㆁ */(StringBuilder target, String name, float value) {
      Object[] arguments = new Object[]{name, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(value)};
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(
         target, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("cFs@~\u001f8\f>\u001f"), arguments
      );
   }

   private static void spr_u2023__u322E__u20DE_/* $VF was: spr‣㈮⃞ */(StringBuilder target, float x, float y) {
      spr_u3028__u3181_/* $VF was: spr〨ㆁ */(target, "x", x);
      spr_u3028__u3181_/* $VF was: spr〨ㆁ */(target, "y", y);
   }

   private void spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */() {
      if (this.spr_u201C_ || this.spr_u2023_.spr_u2555__u2527_/* $VF was: spr╕┧ */()) {
         return;
      }

      this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("g");
      this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("transform", this.spr_u2023_.spr_u233C__u322E__u20DE_/* $VF was: spr⌼㈮⃞ */());
      this.spr_u201C_ = true;
   }

   private boolean spr_u2013__u322E__u20DE_/* $VF was: spr–㈮⃞ */(spreoaa text) {
      String version = text.spr_u215A__u00A9_/* $VF was: spr⅚© */();
      sprqwaa format;
      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00AC_, version)) {
         format = this.spr_u2030_;
      } else {
         format = this.spr_u222E_.spr_u2031__u3181_/* $VF was: spr‱ㆁ */().spr_u253B__u3180_/* $VF was: spr┻ㆀ */(version);
         this.spr_u00AC_ = version;
         this.spr_u2030_ = format;
      }

      return format == sprqwaa.spr_u2026_ || format == sprqwaa.spr_u2020_ && this.spr_u222E_.spr_u2326__u3180_/* $VF was: spr⌦ㆀ */();
   }

   private sprklja spr_u2155__u3181_/* $VF was: spr⅕ㆁ */(sprklja font) {
      if (!sprhdaa.spr_u2156__u201C_("r\u001d]\u0015S\u000eX").equalsIgnoreCase(font.spr_u232D__uFEFF__u2014_())) return font;
      Boolean modern = this.spr_uFEFF__u2014__u322E__u20DE_(spraada.spr_u2156__u201C_("r\u0013u\u0013sbw\b"));
      Boolean legacy = this.spr_uFEFF__u2014__u322E__u20DE_(sprhdaa.spr_u2156__u201C_("M\u001fK\u001fLnN\u0000"));
      if (modern == null && legacy == null || modern != null && modern || legacy != null && legacy) {
         return new sprklja("Times New Roman", font.spr_u252F__u2013_(), font.spr_u2156__u00AE_(), font.spr_u252B__u00A7__uFEFF__u2014_(), font.spr_u232E__u233B__uFEFF__u2014_(), font.spr_u3180__u233B__uFEFF__u2014_());
      }
      return font;
   }

   private Boolean spr_uFEFF__u2014__u322E__u20DE_(String testVersion) {
      try {
         return testVersion.equalsIgnoreCase(System.getProperty(spraada.spr_u2156__u201C_(")\\5\\mK&O0T,S")));
      } catch (Exception ignored) {
         return null;
      }
   }

   private static void spr_u258F__u3181_/* $VF was: spr▏ㆁ */(StringBuilder sb, String text) {
      for (int i = 0; i < text.length(); i++) {
         switch (text.charAt(i)) {
            case '&': sb.append(spraada.spr_u2156__u201C_("\u001b\"P3\u0006")); break;
            case '<': sb.append(sprhdaa.spr_u2156__u201C_("Z]\b\n")); break;
            case '>': sb.append(spraada.spr_u2156__u201C_("eZ7\u0006")); break;
            default: sb.append(text.charAt(i));
         }
      }
   }

   private static String spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprmqja color) {
      int percent = (int)((double)color.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 255.0 * 100.0 + 0.5);
      return spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */((float)percent / 100.0F);
   }

   private static String spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprmqja color) {
      StringBuilder value = new StringBuilder(8);
      Object[] channels = new Object[]{
         color.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */(),
         color.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */(),
         color.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()
      };
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(
         value, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0007\u0001FINL\u0007\u0000FINL\u0007\u0003FINL"), channels
      );
      return value.toString();
   }

   private static void spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(StringBuilder target, String name, String value) {
      Object[] arguments = new Object[]{name};
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(
         target, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("cFs@~\u001f"), arguments
      );
      for (int index = 0; index < value.length(); index++) {
         char character = value.charAt(index);
         switch (character) {
            case '"':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(target, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z@\t^\b\n"));
               break;
            case '\'':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(target, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\\3R0\u0006"));
               break;
            case '<':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(target, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z]\b\n"));
               break;
            case '>':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(target, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("eZ7\u0006"));
               break;
            case '&':
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(target, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001d\\\f\n"));
               break;
            default:
               target.append(character);
         }
      }
      target.append('"');
   }

   private void spr_u2553__u3181_/* $VF was: spr╓ㆁ */(StringBuilder target, spreoaa text) {
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u233B_.spr_u215A__u00A9_/* $VF was: spr⅚© */(), text.spr_u215A__u00A9_/* $VF was: spr⅚© */())) {
         spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, "font-family", text.spr_u215A__u00A9_/* $VF was: spr⅚© */());
      }
      if (this.spr_u233B_.spr_u2550__u25A2_/* $VF was: spr═▢ */() != text.spr_u2550__u25A2_/* $VF was: spr═▢ */()) {
         spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, "font-style", text.spr_u2550__u25A2_/* $VF was: spr═▢ */() ? "italic" : "normal");
      }
      if (this.spr_u233B_.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */() != text.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */()) {
         spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, "font-weight", text.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */() ? "bold" : "normal");
      }
      if (this.spr_u233B_.spr_u2517__u25A2_/* $VF was: spr┗▢ */() != text.spr_u2517__u25A2_/* $VF was: spr┗▢ */()) {
         spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0019I\b\u001c\u0018T\u001f^\u000eP\bX\u0013_"), text.spr_u2517__u25A2_/* $VF was: spr┗▢ */() ? "underline" : "none");
      }
      if (this.spr_u233B_.spr_u258C__u25A4_/* $VF was: spr▌▤ */() != text.spr_u258C__u25A4_/* $VF was: spr▌▤ */()) {
         spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, "font-size", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(text.spr_u258C__u25A4_/* $VF was: spr▌▤ */()) + "pt");
      }
   }

   private void spr_u2578__u322E__u20DE_/* $VF was: spr╸㈮⃞ */(StringBuilder target, sprmqja color) {
      if ((color.spr_u2447__u2528_/* $VF was: spr⑇┨ */() & 0xFFFFFF) != (this.spr_u233B_.spr_u2518__u25A2_/* $VF was: spr┘▢ */().spr_u2447__u2528_/* $VF was: spr⑇┨ */() & 0xFFFFFF)) {
         spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, "fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(color));
      }
      if (color.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() != this.spr_u233B_.spr_u2518__u25A2_/* $VF was: spr┘▢ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */()) {
         spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, "opacity", spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(color));
      }
   }

   private static void spr_u2476__u322E__u20DE_/* $VF was: spr⑶㈮⃞ */(StringBuilder target, float width) {
      spr_u3028__u3181_/* $VF was: spr〨ㆁ */(target, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bT\u0004E0T\u0012V\bY"), width);
   }

   private String spr_u2530__u322E__u20DE_/* $VF was: spr┰㈮⃞ */(StringBuilder target) {
      String id = new StringBuilder().append(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("I3b"))
         .append(String.format(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("YI"), this.spr_uFE34_++)).toString();
      spr_u215C__u3181_/* $VF was: spr⅜ㆁ */(target, "id", id);
      return id;
   }

   private boolean spr_u2539__u3181_/* $VF was: spr┹ㆁ */() {
      return this.spr_u222E_.spr_u2327__u3181_/* $VF was: spr⌧ㆁ */();
   }

   private void spr_u2440__u322E__u20DE_/* $VF was: spr⑀㈮⃞ */(StringBuilder text) {
      if (text.length() == 0) {
         return;
      }
      this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("text");
      if (this.spr_u2020_.booleanValue()) {
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("0U\"M&\u0010*Y"), this.spr_uFEFF__u2014_.toString());
      }
      this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("font-family", this.spr_u233B_.spr_u215A__u00A9_/* $VF was: spr⅚© */());
      if (this.spr_u233B_.spr_u2550__u25A2_/* $VF was: spr═▢ */()) {
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("font-style", "italic");
      }
      if (this.spr_u233B_.spr_u2444__u3181_/* $VF was: spr⑄ㆁ */()) {
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("font-weight", "bold");
      }
      if (this.spr_u233B_.spr_u2517__u25A2_/* $VF was: spr┗▢ */()) {
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0019I\b\u001c\u0018T\u001f^\u000eP\bX\u0013_"), "underline");
      }
      this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "font-size", new StringBuilder().append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(this.spr_u233B_.spr_u258C__u25A4_/* $VF was: spr▌▤ */())).append("pt").toString()
      );
      this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(this.spr_u233B_.spr_u2518__u25A2_/* $VF was: spr┘▢ */()));
      if (this.spr_u233B_.spr_u2518__u25A2_/* $VF was: spr┘▢ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("opacity", spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(this.spr_u233B_.spr_u2518__u25A2_/* $VF was: spr┘▢ */()));
      }
      this.spr_u2018_.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(0);
      this.spr_u2018_.spr_u2525__u00AC_/* $VF was: spr┥¬ */("");
      this.spr_u2018_.spr_u21C6__u00A9_/* $VF was: spr↦© */(text.toString());
      this.spr_u2018_.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(1);
      this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   private String spr_u2526__u3181_/* $VF was: spr┦ㆁ */(String fontName, String source) {
      String[] privateUseFonts = sprlsja.spr_u222E__u233C__uFEFF__u2014_/* $VF was: spr∮⌼﻿— */();
      for (String privateUseFont : privateUseFonts) {
         if (privateUseFont.equalsIgnoreCase(fontName)) {
            char[] encoded = source.toCharArray();
            for (int index = 0; index < encoded.length; index++) {
               encoded[index] = (char)(encoded[index] | 0xF000);
            }
            return new String(encoded);
         }
      }
      return source;
   }

   @Override
   public void spr_u2503__u25A1_/* $VF was: spr┃□ */(sprzcba sprzcba) {
      this.spr_u253F__u25A1_/* $VF was: spr┿□ */();
      if (sprzcba.spr_u00B6__u2510_/* $VF was: spr¶┐ */() == sprzeba.spr_u203C_ && sprzcba.spr_u2328__u322F__u20E0_/* $VF was: spr⌨㈯⃠ */() != null) {
         this.spr_u232C_ = sprzcba;
         this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("a");
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", sprzcba.spr_u2328__u322F__u20E0_/* $VF was: spr⌨㈯⃠ */());
      }

      super.spr_u2503__u25A1_/* $VF was: spr┃□ */(sprzcba);
   }

   @Override
   public void spr_u2554__u25A0_/* $VF was: spr╔■ */(sprpeja sprpeja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      int i = sprmgba != null && sprmgba.spr_u215E__u322E__u20DE_/* $VF was: spr⅞㈮⃞ */() ? 1 : 0;
      int j = sprybba != null && sprybba.spr_u2583_/* $VF was: spr▃ */() != sprbhba.spr_u00B6_ ? 1 : 0;
      if (i != 0 || j != 0) {
         this.spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */();
         String s = null;
         if (sprybba != null
            && sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u203C_
            && !this.spr_u222E_.spr_u224B__u3181_/* $VF was: spr≋ㆁ */()
            && (
               sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201D_ && sprybba.spr_u201D__u322D__u20DF_/* $VF was: spr”㈭⃟ */() == null
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u00AE_
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201C_
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2031_
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2019_
            )) {
            String[] astring1 = new String[1];
            boolean flag = true;
            astring1[0] = s;
            String[] a = astring1;
            this.spr_u2547__u3181_/* $VF was: spr╇ㆁ */(sprybba, a);
            s = astring1[0];
            sprybba = null;
         }

         this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("rect");
         if (s != null) {
            this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("id", s);
         }

         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("x", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("y", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprpeja.spr_u3181_()));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
         this.spr_u252B__u3181_/* $VF was: spr┫ㆁ */(sprmgba, true, sprybba);
         if (this.spr_u2020_ && this.spr_uFEFF__u2014_ != 0L) {
            this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fY\u001dA\u0019\u001c\u0015U"), this.spr_uFEFF__u2014_.toString());
         }

         this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }
   }

   @Override
   public void spr_u253F__u25A1_/* $VF was: spr┿□ */() {
      super.spr_u253F__u25A1_/* $VF was: spr┿□ */();
      if (this.spr_u232C_ != null) {
         this.spr_u232C_ = null;
         this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }
   }

   public void spr_u215B__u3181_/* $VF was: spr⅛ㆁ */(spreen spreen) throws Exception {
      this.spr_u257F__u2013_/* $VF was: spr╿– */();
      this.spr_u2018_.spr_u222D__u00AE_/* $VF was: spr∭® */();
      sprgmga a;
      sprgmga sprgmgax = a = new sprgmga(spreen, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
      sprgmgax.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(1);
      this.spr_u25A9__u3181_/* $VF was: spr▩ㆁ */(sprgmgax);
      this.spr_u2541__u3181_/* $VF was: spr╁ㆁ */(a);
      this.spr_u2551__u3181_/* $VF was: spr║ㆁ */(a);
      this.spr_u322E__u20DE__u3181_/* $VF was: spr㈮⃞ㆁ */(a);
      a.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      a.spr_u2120__u25A8_/* $VF was: spr℠▨ */();
      a.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public void spr_u2585__u25A0_/* $VF was: spr▅■ */(sprzcba sprzcba) {
      this.spr_u251E__u25A1_/* $VF was: spr┞□ */();
      super.spr_u2585__u25A0_/* $VF was: spr▅■ */(sprzcba);
      if (sprzcba.spr_u00B6__u2510_/* $VF was: spr¶┐ */() == sprzeba.spr_u203C_ && sprzcba.spr_u2328__u322F__u20E0_/* $VF was: spr⌨㈯⃠ */() != null) {
         this.spr_u2022_ = sprzcba;
         this.spr_u2013_ = this.spr_u2026_ = false;
      }
   }

   public void spr_u322E__u20DE__u3181_/* $VF was: spr㈮⃞ㆁ */(sprnmga sprnmga) throws sprcqq {
      char[] achar1 = new char[1024];
      boolean flag = true;
      char[] achar = achar1;

      try {
         while (true) {
            this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }
      } catch (sprcqq sprcqq) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqq);
         this.spr_u2018_.spr_u222D__u00AE_/* $VF was: spr∭® */();
         sprpdja a;
         sprpdja sprpdjax = a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2018_.spr_u251A__u250B_/* $VF was: spr┚┋ */(), sprpdja.class);
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("g");
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("7X;InO&S'X1T-Z"),
            sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bT\u0013\\\u0019E\u000eX\u001fa\u000eT\u001fX\u000fX\u0013_")
         );
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("E.QyN3\\ X"), "preserve");
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
            "transform",
            new StringBuilder()
               .insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fR\u001d]\u0019\u0019"))
               .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(this.spr_u2500__u00B6_/* $VF was: spr─¶ */() / this.spr_u201D_))
               .append(',')
               .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(this.spr_u233A__u00B6_/* $VF was: spr⌺¶ */() / this.spr_u201D_))
               .append(')')
               .toString()
         );
         sprnmga.spr_u2525__u00AC_/* $VF was: spr┥¬ */("\n");
         if (sprpdjax != null) {
            byte[] abyte = a.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */();
            sprpdja embeddedData = new sprpdja(abyte, 0, (int)a.spr_u2031__u2013_/* $VF was: spr‱– */(), false);
            spridja spridja = new spridja(embeddedData, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */(), true, 256);

            int ax;
            do {
               if ((ax = spridja.spr_u2532__u2514_/* $VF was: spr┲└ */(achar, 0, 1024)) > 0) {
                  sprnmga.spr_u2541__u2030__uFEFF__u2014_/* $VF was: spr╁‰﻿— */(achar, 0, ax);
               }
            } while (ax > 0);

            spridja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }

         sprnmga.spr_u2525__u00AC_/* $VF was: spr┥¬ */("\n");
         sprnmga.spr_u222D__u00AE_/* $VF was: spr∭® */();
      }
   }

   @Override
   public void spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja sprgeja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      int i = sprmgba != null && sprmgba.spr_u215E__u322E__u20DE_/* $VF was: spr⅞㈮⃞ */() ? 1 : 0;
      int j = sprybba != null && sprybba.spr_u2583_/* $VF was: spr▃ */() != sprbhba.spr_u00B6_ ? 1 : 0;
      if (i != 0 || j != 0) {
         this.spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */();
         String s = null;
         if (sprybba != null
            && sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u203C_
            && !this.spr_u222E_.spr_u224B__u3181_/* $VF was: spr≋ㆁ */()
            && (
               sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201D_ && sprybba.spr_u201D__u322D__u20DF_/* $VF was: spr”㈭⃟ */() == null
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u00AE_
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201C_
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2031_
                  || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2019_
            )) {
            String[] astring1 = new String[1];
            boolean flag = true;
            astring1[0] = s;
            String[] a = astring1;
            this.spr_u2547__u3181_/* $VF was: spr╇ㆁ */(sprybba, a);
            s = astring1[0];
            sprybba = null;
         }

         this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("rect");
         if (s != null) {
            this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("id", s);
         }

         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("x", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("y", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprgeja.spr_u3181_()));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
         this.spr_u252B__u3181_/* $VF was: spr┫ㆁ */(sprmgba, true, sprybba);
         if (this.spr_u2020_ && this.spr_uFEFF__u2014_ != 0L) {
            this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("0U\"M&\u0010*Y"), this.spr_uFEFF__u2014_.toString());
         }

         this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }
   }

   @Override
   public void spr_u2586__u25A0_/* $VF was: spr▆■ */(sprqgp sprqgp) {
      super.spr_u2586__u25A0_/* $VF was: spr▆■ */(sprqgp);
      this.spr_u2023_ = new sprjqaa(sprcsaa.spr_u2520__u25A4_/* $VF was: spr┠▤ */(sprqgp));
   }

   @Override
   public void spr_u2507__u25A1_/* $VF was: spr┇□ */(String s, sprgeja sprgeja, spreoaa spreoaa) {
      spricja spricja = null;

      spricja spricjax;
      label176: {
         try {
            spricja = spreoaa.spr_u3181__u25A4_/* $VF was: sprㆁ▤ */().spr_u2122__u322D__u20DF_/* $VF was: spr™㈭⃟ */();
         } catch (Exception exception) {
            spricjax = spricja;
            exception.printStackTrace();
            break label176;
         }

         spricjax = spricja;
      }

      if (spricjax instanceof sprwuja) {
         sprwuja sprwuja = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spricja, sprwuja.class);
         spreoaa.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprwuja.spr_u2026__u250B_/* $VF was: spr…┋ */().spr_u2020__u250D_/* $VF was: spr†┍ */()[1]);
      }

      if (s != null) {
         sprsuja sprsuja = sprgeja.spr_u2528__u2502_/* $VF was: spr┨│ */();
         if (!this.spr_u2013__u322E__u20DE_/* $VF was: spr–㈮⃞ */(spreoaa)) {
            if (!this.spr_u00A9_) {
               this.spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */();
               this.spr_u2021_ = new StringBuilder();
               this.spr_u2031_ = new StringBuilder();
               this.spr_u00A9_ = true;
               this.spr_u233B_ = spreoaa;
            }

            if (s.length() > 0) {
               if (this.spr_u2022_ != null && !this.spr_u2013_) {
                  StringBuilder stringbuilder1 = this.spr_u2021_;
                  String s7 = spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\\cE/T-VyU1X%\u0000aFs@a\u0003");
                  Object[] aobject3 = new Object[1];
                  boolean flag3 = true;
                  aobject3[0] = this.spr_u2022_.spr_u2328__u322F__u20E0_/* $VF was: spr⌨㈯⃠ */();
                  sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder1, s7, aobject3);
                  this.spr_u2013_ = true;
               }

               int a;
               int j = a = s.length() - 1;

               while (j >= 0 && sprmbka.spr_u251F__u2447__uFEFF__u2014_/* $VF was: spr┟⑇﻿— */(s, a)) {
                  j = --a;
               }

               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2021_, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@E\u000fA\u001d_"));
               sprjwaa sprjwaaxx;
               if (a < 0) {
                  spr_u2023__u322E__u20DE_/* $VF was: spr‣㈮⃞ */(this.spr_u2021_, sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
                  this.spr_u2553__u3181_/* $VF was: spr╓ㆁ */(this.spr_u2021_, spreoaa);
                  if (spreoaa.spr_u2517__u25A2_/* $VF was: spr┗▢ */()) {
                     this.spr_u2578__u322E__u20DE_/* $VF was: spr╸㈮⃞ */(this.spr_u2021_, spreoaa.spr_u2518__u25A2_/* $VF was: spr┘▢ */());
                  }

                  sprjwaaxx = this;
                  this.spr_u2021_.append('>');
                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2021_, s);
               } else {
                  sprsuja.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - spreoaa.spr_u258D__u2513_/* $VF was: spr▍┓ */() / 100.0F * spreoaa.spr_u2530__u3180_/* $VF was: spr┰ㆀ */());
                  String s1 = null;
                  if (a < s.length() - 1) {
                     s1 = s.substring(++a, a + (s.length() - a));
                     s = s.substring(0, 0 + a);
                  }

                  label138: {
                     float ax = this.spr_u2120__u25A0_/* $VF was: spr℠■ */(s, sprsuja, spreoaa).spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     spr_u2023__u322E__u20DE_/* $VF was: spr‣㈮⃞ */(this.spr_u2021_, sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_());
                     this.spr_u2553__u3181_/* $VF was: spr╓ㆁ */(this.spr_u2021_, spreoaa);
                     this.spr_u2578__u322E__u20DE_/* $VF was: spr╸㈮⃞ */(
                        this.spr_u2021_, this.spr_u2539__u3181_/* $VF was: spr┹ㆁ */() ? spreoaa.spr_u2592__u00A7_/* $VF was: spr▒§ */() : spreoaa.spr_u2518__u25A2_/* $VF was: spr┘▢ */()
                     );
                     spr_u2476__u322E__u20DE_/* $VF was: spr⑶㈮⃞ */(this.spr_u2021_, ax);
                     if (!this.spr_u2539__u3181_/* $VF was: spr┹ㆁ */() && (spreoaa.spr_u258A__u25A2_/* $VF was: spr▊▢ */() || spreoaa.spr_u2542__u3180_/* $VF was: spr╂ㆀ */())) {
                        String axx = this.spr_u2530__u322E__u20DE_/* $VF was: spr┰㈮⃞ */(this.spr_u2021_);
                        sprsuja sprsujax = this.spr_u2551__u25A1_/* $VF was: spr║□ */();
                        if (spreoaa.spr_u258A__u25A2_/* $VF was: spr▊▢ */()) {
                           sprmqja color = com.spire.presentation.packages.sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(
                              spreoaa.spr_u2592__u00A7_/* $VF was: spr▒§ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 2,
                              spreoaa.spr_u2592__u00A7_/* $VF was: spr▒§ */().spr_u25D1__u2508_/* $VF was: spr◑┈ */() < 0.5
                                 ? sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */()
                                 : sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */()
                           );
                           StringBuilder stringbuilder4 = this.spr_u2031_;
                           String s5 = spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00017O&[cE/T-VyU1X%\u0000a\u001e8\r>\u001f");
                           Object[] aobject1 = new Object[1];
                           boolean flag1 = true;
                           aobject1[0] = axx;
                           sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder4, s5, aobject1);
                           spr_u2023__u322E__u20DE_/* $VF was: spr‣㈮⃞ */(
                              this.spr_u2031_,
                              sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * spreoaa.spr_u258C__u25A4_/* $VF was: spr▌▤ */() / 15.0F,
                              sprsuja.spr_u3181_() + sprsujax.spr_u3181_() * spreoaa.spr_u258C__u25A4_/* $VF was: spr▌▤ */() / 15.0F
                           );
                           this.spr_u2553__u3181_/* $VF was: spr╓ㆁ */(this.spr_u2031_, spreoaa);
                           this.spr_u2578__u322E__u20DE_/* $VF was: spr╸㈮⃞ */(this.spr_u2031_, color);
                           spr_u2476__u322E__u20DE_/* $VF was: spr⑶㈮⃞ */(this.spr_u2031_, ax);
                           sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2031_, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u000f"));
                           sprjwaaxx = this;
                           break label138;
                        }

                        sprmqja axxx;
                        sprmqja axxxx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                           (axxx = spreoaa.spr_u2515__u250F_/* $VF was: spr┕┏ */()).spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 2,
                           (int)(axxx.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() * 0.6 + 0.5),
                           (int)(axxx.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() * 0.6 + 0.5),
                           (int)(axxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() * 0.6 + 0.5)
                        );
                        sprmqja sprmqjaxx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                           axxx.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 2,
                           255 - (int)((255 - axxx.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */()) * 0.6 + 0.5),
                           255 - (int)((255 - axxx.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */()) * 0.6 + 0.5),
                           255 - (int)((255 - axxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()) * 0.6 + 0.5)
                        );
                        StringBuilder stringbuilder2 = this.spr_u2031_;
                        String s4 = spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00017O&[cE/T-VyU1X%\u0000a\u001e8\r>\u001f");
                        Object[] aobject = new Object[1];
                        boolean flag = true;
                        aobject[0] = axx;
                        sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder2, s4, aobject);
                        spr_u2023__u322E__u20DE_/* $VF was: spr‣㈮⃞ */(
                           this.spr_u2031_,
                           sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * spreoaa.spr_u258C__u25A4_/* $VF was: spr▌▤ */() / 60.0F,
                           sprsuja.spr_u3181_() - sprsujax.spr_u3181_() * spreoaa.spr_u258C__u25A4_/* $VF was: spr▌▤ */() / 60.0F
                        );
                        this.spr_u2553__u3181_/* $VF was: spr╓ㆁ */(this.spr_u2031_, spreoaa);
                        this.spr_u2578__u322E__u20DE_/* $VF was: spr╸㈮⃞ */(this.spr_u2031_, sprmqjaxx);
                        spr_u2476__u322E__u20DE_/* $VF was: spr⑶㈮⃞ */(this.spr_u2031_, ax);
                        sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2031_, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u000f"));
                        StringBuilder stringbuilder3 = this.spr_u2031_;
                        s4 = spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00017O&[cE/T-VyU1X%\u0000a\u001e8\r>\u001f");
                        aobject = new Object[1];
                        flag = true;
                        aobject[0] = axx;
                        sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder3, s4, aobject);
                        spr_u2023__u322E__u20DE_/* $VF was: spr‣㈮⃞ */(
                           this.spr_u2031_,
                           sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * spreoaa.spr_u258C__u25A4_/* $VF was: spr▌▤ */() / 60.0F,
                           sprsuja.spr_u3181_() + sprsujax.spr_u3181_() * spreoaa.spr_u258C__u25A4_/* $VF was: spr▌▤ */() / 60.0F
                        );
                        this.spr_u2553__u3181_/* $VF was: spr╓ㆁ */(this.spr_u2031_, spreoaa);
                        this.spr_u2578__u322E__u20DE_/* $VF was: spr╸㈮⃞ */(this.spr_u2031_, axxxx);
                        spr_u2476__u322E__u20DE_/* $VF was: spr⑶㈮⃞ */(this.spr_u2031_, ax);
                        sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2031_, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u000f"));
                     }

                     sprjwaaxx = this;
                  }

                  sprjwaaxx.spr_u2021_.append('>');
                  spr_u258F__u3181_/* $VF was: spr▏ㆁ */(this.spr_u2021_, s);
                  if (s1 != null) {
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2021_, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u00127N3\\-\u0003"));
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2021_, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@E\u000fA\u001d_"));
                     this.spr_u2553__u3181_/* $VF was: spr╓ㆁ */(this.spr_u2021_, spreoaa);
                     if (spreoaa.spr_u2517__u25A2_/* $VF was: spr┗▢ */()) {
                        this.spr_u2578__u322E__u20DE_/* $VF was: spr╸㈮⃞ */(this.spr_u2021_, spreoaa.spr_u2518__u25A2_/* $VF was: spr┘▢ */());
                     }

                     this.spr_u2021_.append('>');
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(this.spr_u2021_, s1);
                  }

                  sprjwaaxx = this;
               }

               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(sprjwaaxx.spr_u2021_, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u00127N3\\-\u0003"));
               return;
            }
         } else {
            this.spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */();
            sprgpaa sprgpaa;
            float f1 = spr_u2531__u25A1_/* $VF was: spr┱□ */(sprgpaa = spreoaa.spr_u2517__u3180_/* $VF was: spr┗ㆀ */());
            sprsuja sprsujax = new sprsuja(
               sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               sprsuja.spr_u3181_()
                  - spreoaa.spr_u2530__u3180_/* $VF was: spr┰ㆀ */() * spreoaa.spr_u258D__u2513_/* $VF was: spr▍┓ */() / 100.0F
                  + (spreoaa.spr_u258D__u2513_/* $VF was: spr▍┓ */() != 0 ? f1 * 0.3F : 0.0F)
                  - f1
            );
            sprdrja sprdrja = new sprdrja();
            sprklja sprklja = sprlsja.spr_u222D__u233C__uFEFF__u2014_/* $VF was: spr∭⌼﻿— */(new sprklja(sprgpaa.spr_u25A2__u00A9_/* $VF was: spr▢© */(), sprgpaa.spr_u2594__u25A5_/* $VF was: spr▔▥ */()), s);
            sprklja = this.spr_u2155__u3181_/* $VF was: spr⅕ㆁ */(sprklja);
            s = this.spr_u2026__u322E__u20DE_/* $VF was: spr…㈮⃞ */(this.spr_u2506__u322E__u20DE_/* $VF was: spr┆㈮⃞ */(s));
            s = this.spr_u2526__u3181_/* $VF was: spr┦ㆁ */(sprklja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s);
            sprdrja.spr_u251B__u233E__uFEFF__u2014_/* $VF was: spr┛⌾﻿— */(
               s,
               sprklja.spr_u25A2__u00A9_/* $VF was: spr▢© */(),
               sprgpaa.spr_u2156__u00AE_/* $VF was: spr⅖® */(),
               spreoaa.spr_u258C__u25A4_/* $VF was: spr▌▤ */() * this.spr_u232D_ / (spreoaa.spr_u2019_ / 96.0F),
               sprsujax,
               super.spr_u201C_
            );
            if (this.spr_u2022_ != null) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00B6_, sprdrja.getBounds());
            }

            String s3 = null;
            if (this.spr_u2022_ != null && !this.spr_u2026_) {
               this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("a");
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", this.spr_u2022_.spr_u2328__u322F__u20E0_/* $VF was: spr⌨㈯⃠ */());
               this.spr_u2026_ = true;
            }

            label163: {
               if (!this.spr_u2539__u3181_/* $VF was: spr┹ㆁ */() && (spreoaa.spr_u258A__u25A2_/* $VF was: spr▊▢ */() || spreoaa.spr_u2542__u3180_/* $VF was: spr╂ㆀ */())) {
                  StringBuilder stringbuilder5 = new StringBuilder().insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\fn"));
                  String s6 = spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("fE");
                  Object[] aobject2 = new Object[1];
                  boolean flag2 = true;
                  aobject2[0] = this.spr_uFE34_++;
                  s3 = stringbuilder5.append(String.format(s6, aobject2)).toString();
                  sprsuja sprsujaxx;
                  sprsuja sprsujaxxx = sprsujaxx = this.spr_u2551__u25A1_/* $VF was: spr║□ */();
                  sprsujaxxx.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsujaxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * spreoaa.spr_u2530__u3180_/* $VF was: spr┰ㆀ */());
                  sprsujaxxx.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsujaxxx.spr_u3181_() * spreoaa.spr_u2530__u3180_/* $VF was: spr┰ㆀ */());
                  if (spreoaa.spr_u258A__u25A2_/* $VF was: spr▊▢ */()) {
                     sprmqja color = com.spire.presentation.packages.sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(
                        spreoaa.spr_u2592__u00A7_/* $VF was: spr▒§ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 2,
                        spreoaa.spr_u2592__u00A7_/* $VF was: spr▒§ */().spr_u25D1__u2508_/* $VF was: spr◑┈ */() < 0.5
                           ? sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */()
                           : sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */()
                     );
                     this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fT"));
                     this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", '#' + s3);
                     this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(color));
                     if (color.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                        this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("%T/QnR3\\ T7D"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(color));
                     }

                     // receiver is this
                     this.spr_u2018_
                        .spr_u253B__u00A9_/* $VF was: spr┻© */(
                           "transform",
                           new StringBuilder()
                              .insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bC\u001d_\u000f]\u001dE\u0019\u0019"))
                              .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / 15.0F))
                              .append(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001d"))
                              .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprsujaxx.spr_u3181_() / 15.0F))
                              .append(')')
                              .toString()
                        );
                     this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
                     break label163;
                  }

                  if (spreoaa.spr_u2542__u3180_/* $VF was: spr╂ㆀ */()) {
                     sprmqja sprmqjaxxxx;
                     sprmqja sprmqjax = sprmqjaxxxx = spreoaa.spr_u2515__u250F_/* $VF was: spr┕┏ */();
                     sprmqja sprmqjaxx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                        sprmqjax.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 2,
                        255 - (int)((255 - sprmqjaxxxx.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */()) * 0.6 + 0.5),
                        255 - (int)((255 - sprmqjaxxxx.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */()) * 0.6 + 0.5),
                        255 - (int)((255 - sprmqjaxxxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()) * 0.6 + 0.5)
                     );
                     sprmqja sprmqjaxxx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                        sprmqjax.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 2,
                        255 - (int)((255 - sprmqjaxxxx.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */()) * 0.6 + 0.5),
                        255 - (int)((255 - sprmqjaxxxx.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */()) * 0.6 + 0.5),
                        255 - (int)((255 - sprmqjaxxxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()) * 0.6 + 0.5)
                     );
                     this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fT"));
                     this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", '#' + s3);
                     this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprmqjaxx));
                     if (sprmqjaxx.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                        this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("%T/QnR3\\ T7D"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprmqjaxx));
                     }

                     this.spr_u2018_
                        .spr_u253B__u00A9_/* $VF was: spr┻© */(
                           "transform",
                           new StringBuilder()
                              .insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bC\u001d_\u000f]\u001dE\u0019\u0019"))
                              .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(-sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / 60.0F))
                              .append(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001d"))
                              .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(-sprsujaxx.spr_u3181_() / 60.0F))
                              .append(')')
                              .toString()
                        );
                     this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
                     this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fT"));
                     this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", '#' + s3);
                     this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprmqjaxxx));
                     if (sprmqjaxxx.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                        this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("%T/QnR3\\ T7D"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprmqjaxxx));
                     }

                     this.spr_u2018_
                        .spr_u253B__u00A9_/* $VF was: spr┻© */(
                           "transform",
                           new StringBuilder()
                              .insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bC\u001d_\u000f]\u001dE\u0019\u0019"))
                              .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / 60.0F))
                              .append(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001d"))
                              .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprsujaxx.spr_u3181_() / 60.0F))
                              .append(')')
                              .toString()
                        );
                     this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
                  }
               }

               // receiver is this
            }

            sprmqja sprmqja = this.spr_u2539__u3181_/* $VF was: spr┹ㆁ */() ? spreoaa.spr_u2592__u00A7_/* $VF was: spr▒§ */() : spreoaa.spr_u2518__u25A2_/* $VF was: spr┘▢ */();
            StringBuilder stringbuilder = new StringBuilder();
            sprdnaa.spr_u2518__u25A5_/* $VF was: spr┘▥ */(sprdrja, stringbuilder, null);
            if (s3 != null) {
               this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("g");
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprmqja));
               if (sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                  this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aX\u0010]Q^\fP\u001fX\bH"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprmqja));
               }

               this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("id", s3);
               if (stringbuilder.length() > 0) {
                  this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("d", stringbuilder.toString());
               }

               this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
               this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
               return;
            }

            this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
            if (stringbuilder.length() > 0) {
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("d", stringbuilder.toString());
            }

            this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprmqja));
            if (sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("%T/QnR3\\ T7D"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprmqja));
            }

            this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }
      }
   }

   public sprjwaa(int i, int j, float f, float f1, float f2, sprrpaa sprrpaa, sprxqaa sprxqaa) throws sprcqq, sprftaa {
      super(i, j, f, f1);
      this.spr_u2022_ = null;
      this.spr_u232C_ = null;
      this.spr_u00B6_ = new sprwvn();
      this.spr_uFE34_ = 0;
      this.spr_u203C_ = 0;
      this.spr_uFE3B_ = null;
      this.spr_u00AC_ = null;
      this.spr_u2122_ = 0;
      this.spr_u2020_ = false;
      this.spr_uFEFF__u2014_ = 0L;
      if (sprrpaa == null) {
         sprrpaa = new sprrpaa();
      }

      if (sprxqaa == null) {
         sprxqaa = new sprxqaa(new sprewz());
      }

      this.spr_u2042_ = sprxqaa;
      this.spr_u222E_ = sprrpaa;
      this.spr_u201C_ = this.spr_u00A9_ = false;
      sprpdja sprpdja = new sprpdja();
      new sprpdja();
      this.spr_u2018_ = new sprgmga(sprpdja, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
      this.spr_u2018_.spr_u2242__u2022__uFEFF__u2014_/* $VF was: spr≂•﻿— */(1);
      this.spr_u201D_ = f2;
      this.spr_u232D_ = (float)(this.spr_u201D_ / Math.sqrt((double)f * f1));
   }

   @Override
   public void spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja sprdrja, sprmgba sprmgba, sprybba sprybba) throws Exception {
      int i = sprmgba != null && sprmgba.spr_u215E__u322E__u20DE_/* $VF was: spr⅞㈮⃞ */() ? 1 : 0;
      int j = sprybba != null && sprybba.spr_u2583_/* $VF was: spr▃ */() != sprbhba.spr_u00B6_ ? 1 : 0;
      if (i != 0 || j != 0) {
         String a = null;
         this.spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */();
         sprdrja sprdrjax = null;
         if (i != 0 && sprmgba.spr_u253F__u00A7_/* $VF was: spr┿§ */() != sprqkba.spr_u201D_) {
            i = 0;
            sprdrjax = (sprdrja)sprdrja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            sprfvja ax;
            if ((ax = sprmgba.spr_u2528__u322D__u20DF_/* $VF was: spr┨㈭⃟ */()).spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0.0F) {
               sprdrjax.spr_u251B__u233C__uFEFF__u2014_/* $VF was: spr┛⌼﻿— */(ax);
            }

            ax.dispose();
         }

         StringBuilder stringbuilder1 = new StringBuilder();
         StringBuilder stringbuilder = new StringBuilder();
         float f = 0.0F;
         float f1 = 0.0F;
         if (i != 0 && sprmgba.spr_u2524__u2539_/* $VF was: spr┤┹ */() != spreiba.spr_u00B6_) {
            float[] afloat5 = new float[1];
            boolean flag4 = true;
            afloat5[0] = f;
            float[] afloat = afloat5;
            this.spr_u2522__u322E__u20DE_/* $VF was: spr┢㈮⃞ */(
               sprmgba.spr_u2524__u2539_/* $VF was: spr┤┹ */(),
               sprmgba.spr_u25D0__u3180_/* $VF was: spr◐ㆀ */(),
               sprmgba.spr_u215C__u3180_/* $VF was: spr⅜ㆀ */(),
               true,
               sprmgba.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */(),
               afloat
            );
            f = (f = afloat[0]) * (float)(sprmgba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u232D_);
         }

         if (i != 0 && sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */() != spreiba.spr_u00B6_) {
            float f4;
            if (sprmgba.spr_u203C_.spr_u2583_/* $VF was: spr▃ */() != sprbhba.spr_u203C_) {
               float[] afloat4 = new float[1];
               boolean flag1 = true;
               afloat4[0] = f1;
               float[] afloat1 = afloat4;
               this.spr_u2522__u322E__u20DE_/* $VF was: spr┢㈮⃞ */(
                  sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */(),
                  sprmgba.spr_u2444__u3180_/* $VF was: spr⑄ㆀ */(),
                  sprmgba.spr_u250A__u3180_/* $VF was: spr┊ㆀ */(),
                  false,
                  sprmgba.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */(),
                  afloat1
               );
               f1 = afloat1[0];
               f4 = f1;
            } else {
               spragp spragp = sprmgba.spr_u203C_.spr_u25A5__u322D__u20DF_/* $VF was: spr▥㈭⃟ */();
               float f2 = 0.0F;
               Iterator iterator = spragp.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();

               while (iterator.hasNext()) {
                  float ax;
                  if ((ax = (Float)iterator.next()) > f2) {
                     f2 = ax;
                  }
               }

               sprmqja sprmqja = (sprmqja)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(f2);
               float[] afloat3 = new float[1];
               boolean flag = true;
               afloat3[0] = f1;
               float[] afloat2 = afloat3;
               this.spr_u2522__u322E__u20DE_/* $VF was: spr┢㈮⃞ */(
                  sprmgba.spr_u2510__u2539_/* $VF was: spr┐┹ */(), sprmgba.spr_u2444__u3180_/* $VF was: spr⑄ㆀ */(), sprmgba.spr_u250A__u3180_/* $VF was: spr┊ㆀ */(), false, sprmqja, afloat2
               );
               f1 = afloat2[0];
               f4 = f1;
            }

            f1 = f4 * (float)(sprmgba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u232D_);
         }

         if (i != 0 || j != 0) {
            sprdnaa.spr_u251B__u25A5_/* $VF was: spr┛▥ */(
               sprdrja, stringbuilder1, stringbuilder, f, f1, sprmgba != null ? (float)(sprmgba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u232D_) : 0.0F
            );
            if (stringbuilder1.length() > 0) {
               String s1 = stringbuilder1.toString();
               if (sprybba != null
                  && sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u203C_
                  && !this.spr_u222E_.spr_u224B__u3181_/* $VF was: spr≋ㆁ */()
                  && (
                     sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201D_ && sprybba.spr_u201D__u322D__u20DF_/* $VF was: spr”㈭⃟ */() == null
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u00AE_
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201C_
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2031_
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2019_
                  )) {
                  String[] astring2 = new String[1];
                  boolean flag2 = true;
                  astring2[0] = a;
                  String[] astring = astring2;
                  this.spr_u2547__u3181_/* $VF was: spr╇ㆁ */(sprybba, astring);
                  a = astring2[0];
                  sprybba = null;
               }

               this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
               if (a != null) {
                  this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("id", a);
               }

               this.spr_u252B__u3181_/* $VF was: spr┫ㆁ */(i != 0 ? sprmgba : null, true, sprybba);
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("fill-rule", "evenodd");
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("d", s1);
               if (this.spr_u2020_ && this.spr_uFEFF__u2014_ != 0L) {
                  this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fY\u001dA\u0019\u001c\u0015U"), this.spr_uFEFF__u2014_.toString());
               }

               this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
            }

            if (stringbuilder.length() > 0) {
               String s2 = stringbuilder.toString();
               if (sprybba != null
                  && sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u203C_
                  && !this.spr_u222E_.spr_u224B__u3181_/* $VF was: spr≋ㆁ */()
                  && (
                     sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201D_ && sprybba.spr_u201D__u322D__u20DF_/* $VF was: spr”㈭⃟ */() == null
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u00AE_
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u201C_
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2031_
                        || sprybba.spr_u2530__u2539_/* $VF was: spr┰┹ */() == sprdgba.spr_u2019_
                  )) {
                  String[] astring3 = new String[1];
                  boolean flag3 = true;
                  astring3[0] = a;
                  String[] astring1 = astring3;
                  this.spr_u2547__u3181_/* $VF was: spr╇ㆁ */(sprybba, astring1);
                  a = astring3[0];
                  sprybba = null;
               }

               this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
               if (a != null) {
                  this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("id", a);
               }

               this.spr_u252B__u3181_/* $VF was: spr┫ㆁ */(i != 0 ? sprmgba : null, false, sprybba);
               this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("d", s2);
               if (this.spr_u2020_ && this.spr_uFEFF__u2014_ != 0L) {
                  this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("0U\"M&\u0010*Y"), this.spr_uFEFF__u2014_.toString());
               }

               this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
            }
         }

         if (sprdrjax != null) {
            this.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrjax, null, sprmgba.spr_u203C_);
         }
      }
   }

   private void spr_u250E__u3181_/* $VF was: spr┎ㆁ */() {
      if (this.spr_u2022_ == null) return;
      if (this.spr_u2013_) {
         this.spr_u2013_ = false;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_(this.spr_u2021_, sprhdaa.spr_u2156__u201C_("@\u001e\u001d\u000f"));
      }
      if (this.spr_u2026_) {
         this.spr_u2026_ = false;
         if (this.spr_u00B6_.size() > 2) {
            this.spr_u2018_.spr_u251D__u25A7_("g");
            this.spr_u2018_.spr_u253B__u00A9_(spraada.spr_u2156__u201C_("%T/QnR3\\ T7D"), "0");
            for (Object item : this.spr_u00B6_) {
               sprgeja rect = (sprgeja)item;
               this.spr_u2018_.spr_u251D__u25A7_("rect");
               this.spr_u2018_.spr_u253B__u00A9_("x", spr_u215E__u3181_(rect.spr_u2546__uFEFF__u2014_()));
               this.spr_u2018_.spr_u253B__u00A9_("y", spr_u215E__u3181_(rect.spr_u3181_()));
               this.spr_u2018_.spr_u253B__u00A9_("width", spr_u215E__u3181_(rect.spr_u222B__u00AC_()));
               this.spr_u2018_.spr_u253B__u00A9_("height", spr_u215E__u3181_(rect.spr_u2525__uFEFF__u2014_()));
               this.spr_u2018_.spr_u2546__u25A8_();
            }
            this.spr_u2018_.spr_u2546__u25A8_();
         } else {
            for (Object item : this.spr_u00B6_) {
               sprgeja rect = (sprgeja)item;
               this.spr_u2018_.spr_u251D__u25A7_("rect");
               this.spr_u2018_.spr_u253B__u00A9_(sprhdaa.spr_u2156__u201C_("\u001aX\u0010]Q^\fP\u001fX\bH"), "0");
               this.spr_u2018_.spr_u253B__u00A9_("x", spr_u215E__u3181_(rect.spr_u2546__uFEFF__u2014_()));
               this.spr_u2018_.spr_u253B__u00A9_("y", spr_u215E__u3181_(rect.spr_u3181_()));
               this.spr_u2018_.spr_u253B__u00A9_("width", spr_u215E__u3181_(rect.spr_u222B__u00AC_()));
               this.spr_u2018_.spr_u253B__u00A9_("height", spr_u215E__u3181_(rect.spr_u2525__uFEFF__u2014_()));
               this.spr_u2018_.spr_u2546__u25A8_();
            }
         }
         this.spr_u00B6_.clear();
         this.spr_u2018_.spr_u2546__u25A8_();
      }
   }

   public void spr_u2020__u00B6_/* $VF was: spr†¶ */(sprgmja sprgmja, int i, int j) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u251E__u25A1_/* $VF was: spr┞□ */() {
      super.spr_u251E__u25A1_/* $VF was: spr┞□ */();
      if (this.spr_u2022_ != null) {
         this.spr_u250E__u3181_/* $VF was: spr┎ㆁ */();
         this.spr_u2022_ = null;
      }
   }

   @Override
   public void spr_u2546__u00AC_/* $VF was: spr╆¬ */() {
      if (this.spr_uFE3B_ == null
         || this.spr_uFE3B_.spr_u2247__u00A9_/* $VF was: spr≇© */()[0] != super.spr_u2026_.spr_u254B__u2527_/* $VF was: spr╋┧ */()
         || this.spr_uFE3B_.spr_u2247__u00A9_/* $VF was: spr≇© */()[1] != super.spr_u2026_.spr_u2534__u2520_/* $VF was: spr┴┠ */()
         || this.spr_uFE3B_.spr_u2247__u00A9_/* $VF was: spr≇© */()[2] != super.spr_u2026_.spr_u2578__u2520_/* $VF was: spr╸┠ */()
         || this.spr_uFE3B_.spr_u2247__u00A9_/* $VF was: spr≇© */()[3] != super.spr_u2026_.spr_u2539__u2527_/* $VF was: spr┹┧ */()
         || this.spr_uFE3B_.spr_u2247__u00A9_/* $VF was: spr≇© */()[4] != super.spr_u2026_.spr_u251F__u2520_/* $VF was: spr┟┠ */()
         || this.spr_uFE3B_.spr_u2247__u00A9_/* $VF was: spr≇© */()[5] != super.spr_u2026_.spr_u2505__u2527_/* $VF was: spr┅┧ */()) {
         this.spr_u257F__u2013_/* $VF was: spr╿– */();
         if (this.spr_u201C_) {
            this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         this.spr_u201C_ = false;
         if (!super.spr_u2026_.spr_u2555__u2527_/* $VF was: spr╕┧ */()
            && super.spr_u2026_.spr_u254B__u2527_/* $VF was: spr╋┧ */() == 1.0F
            && super.spr_u2026_.spr_u2534__u2520_/* $VF was: spr┴┠ */() == 0.0F
            && super.spr_u2026_.spr_u2578__u2520_/* $VF was: spr╸┠ */() == 0.0F
            && super.spr_u2026_.spr_u2539__u2527_/* $VF was: spr┹┧ */() == 1.0F
            && super.spr_u2026_.spr_u251F__u2520_/* $VF was: spr┟┠ */() == 0.0F
            && super.spr_u2026_.spr_u2505__u2527_/* $VF was: spr┅┧ */() == 0.0F) {
            super.spr_u2026_ = new sprqgp();
         }

         super.spr_u2546__u00AC_/* $VF was: spr╆¬ */();
      }
   }

   public sprjwaa(int i, int j, float f, float f1, sprrpaa sprrpaa, sprxqaa sprxqaa) throws sprcqq, sprftaa {
      this(i, j, f, f1, 576.0F, sprrpaa, sprxqaa);
   }

   @Override
   public sprqgp spr_u21A1__u25A1_/* $VF was: spr↡□ */() {
      return super.spr_u21A1__u25A1_/* $VF was: spr↡□ */();
   }

   @Override
   public void spr_u2541__u25A0_/* $VF was: spr╁■ */(sprvkja sprvkja, int i, int j) {
   }

   @Override
   public void spr_u25A9__u25A0_/* $VF was: spr▩■ */(sprrar sprrar, sprgeja sprgeja, sprgeja sprgeja2, sprqjba sprqjba) throws Exception {
      float a = sprrar.getWidth();
      float f1 = sprrar.getHeight();
      if ("image/x-emf".equals(sprrar.getContentType())) {
         sprgmja sprgmja = sprrar.spr_u2578__u00AE_/* $VF was: spr╸® */();
         int i = 2;
         Integer[] ainteger1 = new Integer[1];
         boolean flag = true;
         ainteger1[0] = i;
         Integer[] ax = ainteger1;
         sprgeja sprgejax;
         sprgeja sprgejaxx = sprgejax = sprgmja.spr_u25A8__u2339__uFEFF__u2014_/* $VF was: spr▨⌹﻿— */(new sprtnca<>(i));
         i = ax[0];
         a = sprgejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         f1 = sprgejaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         sprgeja axx = sprgeja2;
         sprgeja2.spr_u250C__u232D__uFEFF__u2014_/* $VF was: spr┌⌭﻿— */(sprgejax);
         sprgeja = new sprgeja(
            sprgeja.spr_u2546__uFEFF__u2014_() + (sprgeja2.spr_u2546__uFEFF__u2014_() - axx.spr_u2546__uFEFF__u2014_()) / axx.spr_u222B__u00AC_() * sprgeja.spr_u222B__u00AC_(),
            sprgeja.spr_u3181_() + (sprgeja2.spr_u3181_() - axx.spr_u3181_()) / axx.spr_u2525__uFEFF__u2014_() * sprgeja.spr_u2525__uFEFF__u2014_(),
            sprgeja2.spr_u222B__u00AC_() / axx.spr_u222B__u00AC_() * sprgeja.spr_u222B__u00AC_(),
            sprgeja2.spr_u2525__uFEFF__u2014_() / axx.spr_u2525__uFEFF__u2014_() * sprgeja.spr_u2525__uFEFF__u2014_()
         );
         sprgeja2.spr_u25A0__u253F_(sprgeja2.spr_u2546__uFEFF__u2014_() - sprgejax.spr_u2546__uFEFF__u2014_());
         sprgeja2.spr_u2514__u253F_(sprgeja2.spr_u3181_() - sprgejax.spr_u3181_());
      }

      this.spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */();
      if (!(sprgeja2.spr_u222B__u00AC_() <= 0.0F)
         && !(sprgeja2.spr_u2525__uFEFF__u2014_() <= 0.0F)
         && !(sprgeja.spr_u222B__u00AC_() <= 0.0F)
         && !(sprgeja.spr_u2525__uFEFF__u2014_() <= 0.0F)) {
         float f5 = a * sprgeja.spr_u222B__u00AC_() / sprgeja2.spr_u222B__u00AC_();
         float f6 = f1 * sprgeja.spr_u2525__uFEFF__u2014_() / sprgeja2.spr_u2525__uFEFF__u2014_();
         float f7 = sprgeja.spr_u2546__uFEFF__u2014_() - sprgeja2.spr_u2546__uFEFF__u2014_() / a * f5;
         float f8 = sprgeja.spr_u3181_() - sprgeja2.spr_u3181_() / f1 * f6;
         float f9 = sprgeja2.spr_u2580__u2509_() / a * f5;
         float ax = (1.0F - sprgeja2.spr_u2109__u2513_() / a) * f5;
         float f3 = sprgeja2.spr_u250E__u250A_() / f1 * f6;
         float f4 = (1.0F - sprgeja2.spr_u2518__u250A_() / ax) * f6;
         if (f9 < 0.0F) {
            f9 = 0.0F;
         }

         if (f3 < 0.0F) {
            f3 = 0.0F;
         }

         if (ax < 0.0F) {
            ax = 0.0F;
         }

         if (f4 < 0.0F) {
            f4 = 0.0F;
         }

         String axx = this.spr_u2551__u322E__u20DE_/* $VF was: spr║㈮⃞ */(sprrar, f5, f6);
         this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("H0X"));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("x", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f7));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("y", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f8));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f5));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f6));
         if (f9 > 0.0F || ax > 0.0F || f3 > 0.0F || f4 > 0.0F) {
            this.spr_u2018_
               .spr_u253B__u00A9_/* $VF was: spr┻© */(
                  "clip",
                  new StringBuilder()
                     .insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0019R\b\u0019"))
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)f3))
                     .append(',')
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)ax))
                     .append(',')
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)f4))
                     .append(',')
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)f9))
                     .append(')')
                     .toString()
               );
         }

         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("M1X0X1K&|0M&^7o\"I*R"), "none");
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", new StringBuilder().insert(0, "#").append(axx).toString());
         this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2551__u3181_/* $VF was: spr║ㆁ */(sprnmga sprnmga) throws Exception {
      sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018T\u001aB"));
      sprpnja sprpnja = null;
      sprpnja[] a;
      int i = (a = sprpnja.spr_u232B__u233B__uFEFF__u2014_/* $VF was: spr⌫⌻﻿— */()).length;

      int ax;
      for (int l3 = ax = 0; l3 < i; l3 = ++ax) {
         sprpnja sprpnjax = a[ax];
         if ("image/jpeg".equals(sprpnjax.spr_u2031__u2516_/* $VF was: spr‱┖ */())) {
            sprpnja = sprpnjax;
            break;
         }
      }

      sprctja sprctja = new sprctja(1);
      sprjuja[] asprjuja = sprctja.spr_u2544__u2022_/* $VF was: spr╄• */();
      boolean flag8 = false;
      asprjuja[0] = new sprjuja(sprfkja.spr_u00AE_, this.spr_u222E_.spr_u2022__u2508_/* $VF was: spr•┈ */());
      Iterator iterator;
      Iterator iterator7 = iterator = this.spr_u2042_.spr_u00B6_.iterator();

      while (iterator7.hasNext()) {
         Object object;
         sprsuaa sprsuaa;
         if ((sprsuaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)(object = iterator.next())).getValue(), sprsuaa.class)) == null) {
            iterator7 = iterator;
         } else {
            String s = null;
            String s1 = null;
            spruzaa axx;
            spruzaa spruzaax = axx = sprsuaa.spr_u201D_;
            byte[] axxx = sprsuaa.spr_u201D_.spr_u257B__u2476_/* $VF was: spr╻⑶ */();
            if (spruzaax.spr_u25A7__u322D__u20DF_/* $VF was: spr▧㈭⃟ */()) {
               sprgeja axxxx;
               int k = (axxxx = new sprgeja(
                           0.0F,
                           0.0F,
                           sprsuaa.spr_u203C_ * this.spr_u222E_.spr_u2528__u3180_/* $VF was: spr┨ㆀ */() / this.spr_u201D_,
                           sprsuaa.spr_u2031_ * this.spr_u222E_.spr_u2528__u3180_/* $VF was: spr┨ㆀ */() / this.spr_u201D_
                        ))
                        .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                     < 1.0F
                  ? 1
                  : (int)(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 0.5);
               int l = axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 1.0F ? 1 : (int)(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 0.5);
               sprvkja sprvkja = new sprvkja(k, l, 925707);
               sprfrja axxxxx = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkja);
               axxxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(2);
               axxxxx.spr_u253D__u250F_/* $VF was: spr┽┏ */(7);
               axxxxx.spr_u251D__u00A7_/* $VF was: spr┝§ */(4);
               axxxxx.spr_u2544__u2519_/* $VF was: spr╄┙ */(1);
               axxxxx.spr_u2520__u00B6_/* $VF was: spr┠¶ */(sprsuaa.spr_u201D_.spr_u2523__u00A7_/* $VF was: spr┣§ */(), axxxx);
               axxxxx.dispose();
               sprpdja axxxxxx;
               sprvkja.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(axxxxxx = new sprpdja(), sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
               s = "image/png";
               s1 = "png";
               axxx = axxxxxx.spr_u2584__u222B_/* $VF was: spr▄∫ */();
               sprvkja.dispose();
            }

            label228: {
               sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("symbol");
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", (String)((sprnyja)object).getKey());
               String s9 = spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("K*X4_,E");
               String s10 = sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\\\u0001\\JLL\\JML");
               Object[] aobject = new Object[2];
               flag8 = true;
               aobject[0] = spruwga.spr_u2243_/* $VF was: spr≃ */(sprsuaa.spr_u203C_);
               aobject[1] = spruwga.spr_u2243_/* $VF was: spr≃ */(sprsuaa.spr_u2031_);
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(s9, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s10, aobject));
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("M1X0X1K&|0M&^7o\"I*R"), "none");
               if (s == null) {
                  axxx = axx.spr_u257B__u2476_/* $VF was: spr╻⑶ */();
                  sprgmja decoder = sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(new sprpdja(axxx, false));
                  if (sprgmja.spr_u2102__u233A__uFEFF__u2014_/* $VF was: sprℂ⌺﻿— */(decoder.spr_u2582__u2517_/* $VF was: spr▂┗ */())
                     )
                   {
                     sprpdja sprpdjaxxxxx = new sprpdja();
                     decoder.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(sprpdjaxxxxx, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
                     s = "image/png";
                     s1 = "png";
                     axxx = sprpdjaxxxxx.spr_u2584__u222B_/* $VF was: spr▄∫ */();
                     // receiver is this
                     break label228;
                  }

                  long i2 = Long.MAX_VALUE;
                  if (sprlzia.spr_u215C__u2327__uFEFF__u2014_/* $VF was: spr⅜⌧﻿— */(
                     decoder.spr_u2518__u2517_/* $VF was: spr┘┗ */().spr_u2590__u2157_/* $VF was: spr▐⅗ */(), sprclja.spr_u06E9__u233A__uFEFF__u2014_/* $VF was: spr۩⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */()
                  )) {
                     i2 = axxx.length;
                  }

                  sprpdja sprpdja;
                  sprpdja sprpdjax = sprpdja = new sprpdja();
                  decoder.spr_u2553__u233A__uFEFF__u2014_/* $VF was: spr╓⌺﻿— */(sprpdja, sprpnja, sprctja);
                  long l2 = (long)(sprpdjax.spr_u2031__u2013_/* $VF was: spr‱– */() * 1.05);
                  sprpdja axxxx;
                  decoder.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(axxxx = new sprpdja(), sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
                  decoder.dispose();
                  sprpdja sprpdjaxxx;
                  if (i2 < l2) {
                     if (i2 > axxxx.spr_u2031__u2013_/* $VF was: spr‱– */()) {
                        sprpdjaxxx = axxxx;
                        axxx = axxxx.spr_u2584__u222B_/* $VF was: spr▄∫ */();
                        s = "image/png";
                        s1 = "png";
                     } else {
                        s = "image/jpeg";
                        s1 = sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\fV");
                        sprpdjaxxx = axxxx;
                     }
                  } else if (l2 < axxxx.spr_u2031__u2013_/* $VF was: spr‱– */()) {
                     axxx = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
                     s = "image/jpeg";
                     s1 = spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("W3Z");
                     sprpdjaxxx = axxxx;
                  } else {
                     sprpdjaxxx = axxxx;
                     axxx = axxxx.spr_u2584__u222B_/* $VF was: spr▄∫ */();
                     s = "image/png";
                     s1 = "png";
                  }

                  sprpdjaxxx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }

               // receiver is this
            }

            String s8;
            if ((s8 = this.spr_u2019__u322E__u20DE_/* $VF was: spr’㈮⃞ */(axxx, s, s1, this.spr_u2122_)) != null) {
               sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("image");
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spruwga.spr_u2243_/* $VF was: spr≃ */(sprsuaa.spr_u203C_));
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spruwga.spr_u2243_/* $VF was: spr≃ */(sprsuaa.spr_u2031_));
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000eT\u000fT\u000eG\u0019p\u000fA\u0019R\bc\u001dE\u0015^"), "none");
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", s8);
               sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
            }

            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
            iterator7 = iterator;
         }
      }

      for (Iterator iterator1 = this.spr_u2042_.spr_u00A9_.entrySet().iterator(); iterator1.hasNext();) {
         Entry entry = (Entry)iterator1.next();
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("linearGradient");
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", (String)entry.getKey());
         sprnoaa sprnoaa;
         sprnoaa sprnoaax = sprnoaa = (sprnoaa)entry.getValue();
         float f;
         float f2 = (f = sprnoaax.spr_u2031_ / 4096.0F) / 2.0F;
         float f4;
         int l1 = (int)((f4 = sprnoaax.spr_u201D_ * f / 256.0F) * Math.cos(sprnoaa.spr_u203C_ / 180.0F * Math.PI));
         int j2 = (int)(f4 * Math.sin(sprnoaa.spr_u203C_ / 180.0F * Math.PI));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("x1", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(l1));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("y1", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(j2));
         l1 += (int)(f2 * Math.cos(sprnoaa.spr_u203C_ / 180.0F * Math.PI));
         j2 += (int)(f2 * Math.sin(sprnoaa.spr_u203C_ / 180.0F * Math.PI));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("x2", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(l1));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("y2", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(j2));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("0M1X\"Y\u000eX7U,Y"), sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0019W\u0010T\u001fE"));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z1\\'T&S7h-T7N"), "userSpaceOnUse");

         int k2;
         for (int i3 = k2 = 0; i3 < sprnoaa.spr_u2026_.size(); i3 = k2) {
            sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("stop");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("offset", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */((Float)sprnoaa.spr_u2026_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(k2)));
            sprmqja sprmqja = (sprmqja)sprnoaa.spr_u2026_.spr_u253C__u250D_/* $VF was: spr┼┍ */(k2);
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fE\u0013AQR\u0013]\u0013C"), spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprmqja));
            if (sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("0I,MnR3\\ T7D"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprmqja));
            }

            k2++;
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }

      for (Iterator iterator2 = this.spr_u2042_.spr_u203C_.entrySet().iterator(); iterator2.hasNext();) {
         Entry entry1 = (Entry)iterator2.next();
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("radialGradient");
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", (String)entry1.getKey());
         sprhraa sprhraa = (sprhraa)entry1.getValue();
         float f1 = sprhraa.spr_u2031_ / 16.0F;
         float f3 = sprhraa.spr_u203C_ / f1;
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("cx", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhraa.spr_u2026_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("cy", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f3));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("r", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhraa.spr_u2018_));
         if (sprhraa.spr_u2031_ != 16) {
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
               sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u000eP\u0018X\u0019_\be\u000eP\u0012B\u001a^\u000e\\"),
               new StringBuilder()
                  .insert(0, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("N \\/Xk\fo\u001d"))
                  .append(spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f1))
                  .append(')')
                  .toString()
            );
         }

         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fA\u000eT\u001dU1T\bY\u0013U"), spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("O&[/X I"));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u000eP\u0018X\u0019_\bd\u0012X\bB"), "userSpaceOnUse");

         int k1;
         for (int j3 = k1 = 0; j3 < sprhraa.spr_u201D_.size(); j3 = k1) {
            sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("stop");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("offset", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */((Float)sprhraa.spr_u201D_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(k1)));
            sprmqja sprmqja = (sprmqja)sprhraa.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(k1);
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("0I,Mn^,Q,O"), spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprmqja));
            if (sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
               sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fE\u0013AQ^\fP\u001fX\bH"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprmqja));
            }

            k1++;
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }

      for (Iterator iterator3 = this.spr_u2042_.spr_u00AE_.entrySet().iterator(); iterator3.hasNext();) {
         SimpleEntry simpleentry = (SimpleEntry)iterator3.next();
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("pattern");
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", (String)simpleentry.getKey());
         sprbvaa sprbvaa;
         sprbvaa sprbvaax = sprbvaa = (sprbvaa)simpleentry.getValue();
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaa.spr_u2020_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaa.spr_u2026_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\7I&O-h-T7N"), "userSpaceOnUse");
         String s5;
         if ((s5 = sprjqaa.spr_u2595__u3181_/* $VF was: spr▕ㆁ */(sprbvaax.spr_u2031_)) != null) {
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fP\bE\u0019C\u0012e\u000eP\u0012B\u001a^\u000e\\"), s5);
         }

         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("H0X"));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaa.spr_u2020_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaa.spr_u2026_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", new StringBuilder().insert(0, "#").append(sprbvaa.spr_u203C_).toString());
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }

      for (Iterator iterator4 = this.spr_u2042_.spr_u2020_.keySet().iterator(); iterator4.hasNext();) {
         String s2 = (String)iterator4.next();
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("pattern");
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", s2);
         sprbvaa sprbvaax;
         if ((sprbvaax = (sprbvaa)this.spr_u2042_.spr_u2020_.get(s2)).spr_u2018_ != 0) {
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("x", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaax.spr_u2018_ * this.spr_u232D_));
         }

         if (sprbvaax.spr_u201D_ != 0) {
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("y", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaax.spr_u201D_ * this.spr_u232D_));
         }

         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaax.spr_u2020_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaax.spr_u2026_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fP\bE\u0019C\u0012d\u0012X\bB"), "userSpaceOnUse");
         String s6;
         if ((s6 = sprjqaa.spr_u2595__u3181_/* $VF was: spr▕ㆁ */(sprbvaax.spr_u2031_)) != null) {
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\7I&O-i1\\-N%R1P"), s6);
         }

         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fT"));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaax.spr_u2020_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(sprbvaax.spr_u2026_ * this.spr_u232D_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", new StringBuilder().insert(0, "#").append(sprbvaax.spr_u203C_).toString());
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }

      for (Iterator iterator5 = this.spr_u2042_.spr_u201C_.entrySet().iterator(); iterator5.hasNext();) {
         Entry entry2 = (Entry)iterator5.next();
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("pattern");
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", (String)entry2.getKey());
         sprhtaa sprhtaa;
         sprhtaa sprhtaax = sprhtaa = (sprhtaa)entry2.getValue();
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("x", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhtaa.spr_u2020_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("y", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhtaa.spr_u2018_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhtaa.spr_u2026_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhtaa.spr_u2031_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\\7I&O-h-T7N"), "userSpaceOnUse");
         String s7;
         if ((s7 = sprjqaa.spr_u2595__u3181_/* $VF was: spr▕ㆁ */(sprhtaax.spr_u203C_)) != null) {
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fP\bE\u0019C\u0012e\u000eP\u0012B\u001a^\u000e\\"), s7);
         }

         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("H0X"));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhtaa.spr_u2026_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(sprhtaa.spr_u2031_));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", new StringBuilder().insert(0, "#").append(sprhtaa.spr_u201D_).toString());
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000eT\u000fT\u000eG\u0019p\u000fA\u0019R\bc\u001dE\u0015^"), "none");
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }

      Iterator iterator6;
      iterator7 = iterator6 = this.spr_u2042_.spr_u2019_.iterator();

      while (iterator7.hasNext()) {
         label178: {
            sprnyja sprnyja;
            String s4 = (String)(sprnyja = (sprnyja)iterator6.next()).getKey();
            sprxsaa sprxsaa = (sprxsaa)sprnyja.getValue();
            int i1 = 1 + (1 << sprxsaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */());
            int j1 = 1 + (1 << sprxsaa.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
            sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("marker");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", s4);
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\"O(X1j*Y7U"), spruwga.spr_u2243_/* $VF was: spr≃ */(12));
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011P\u000eZ\u0019C4T\u0015V\u0014E"), spruwga.spr_u2243_/* $VF was: spr≃ */(7));
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("viewBox", spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u000bc\u0010p\u0013v\u001dr\u000fc\n"));
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("orient", "auto");
            float f5 = sprxsaa.spr_u2031_ ? -sprxsaa.spr_u2020_ : sprxsaa.spr_u2020_;
            float f6 = 0.0F;
            switch (sprzqaa.spr_u203C_[sprxsaa.spr_u2026_.ordinal()]) {
               case 1: {
                  StringBuilder stringbuilder3 = new StringBuilder();
                  float[] afloat7 = new float[1];
                  boolean flag7 = true;
                  afloat7[0] = f6;
                  float[] afloat3 = afloat7;
                  sprdrja sprdrja;
                  sprdrja sprdrjax = sprdrja = sprmgba.spr_u2156__u322D__u20DF_/* $VF was: spr⅖㈭⃟ */(sprxsaa.spr_u2026_, sprxsaa.spr_u2018_, sprxsaa.spr_u201D_, afloat3);
                  f6 = afloat3[0];
                  boolean flag3 = sprxsaa.spr_u2031_;
                  sprfqja sprfqjaxxx = new sprfqja();
                  if (flag3) {
                     sprfqjaxxx = new sprfqja(0.0F, 1.0F, -1.0F, 0.0F, f5, 0.0F);
                  } else {
                     sprfqjaxxx = new sprfqja(0.0F, -1.0F, 1.0F, 0.0F, f5, 0.0F);
                  }

                  sprdrjax.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqjaxxx);
                  sprdnaa.spr_u2518__u25A5_/* $VF was: spr┘▥ */(sprdrja, stringbuilder3, stringbuilder3);
                  sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("d", stringbuilder3.toString());
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprxsaa.spr_u203C_));
                  if (sprxsaa.spr_u203C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                     sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
                        sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aX\u0010]Q^\fP\u001fX\bH"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprxsaa.spr_u203C_)
                     );
                  }
                  break;
                  }
               case 2: {
                  StringBuilder stringbuilder2 = new StringBuilder();
                  float[] afloat6 = new float[1];
                  boolean flag6 = true;
                  afloat6[0] = f6;
                  float[] afloat2 = afloat6;
                  sprdrja sprdrja;
                  sprdrja sprdrjax = sprdrja = sprmgba.spr_u2156__u322D__u20DF_/* $VF was: spr⅖㈭⃟ */(sprxsaa.spr_u2026_, sprxsaa.spr_u2018_, sprxsaa.spr_u201D_, afloat2);
                  f6 = afloat2[0];
                  boolean flag2 = sprxsaa.spr_u2031_;
                  sprfqja sprfqjaxx = new sprfqja();
                  if (flag2) {
                     sprfqjaxx = new sprfqja(0.0F, 1.0F, -1.0F, 0.0F, f5, 0.0F);
                  } else {
                     sprfqjaxx = new sprfqja(0.0F, -1.0F, 1.0F, 0.0F, f5, 0.0F);
                  }

                  sprdrjax.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqjaxx);
                  sprdnaa.spr_u2518__u25A5_/* $VF was: spr┘▥ */(sprdrja, stringbuilder2, stringbuilder2);
                  sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("d", stringbuilder2.toString());
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprxsaa.spr_u203C_));
                  if (sprxsaa.spr_u203C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                     sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("%T/QnR3\\ T7D"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprxsaa.spr_u203C_));
                  }
                  break;
                  }
               case 3: {
                  StringBuilder stringbuilder1 = new StringBuilder();
                  float[] afloat5 = new float[1];
                  boolean flag5 = true;
                  afloat5[0] = f6;
                  float[] afloat1 = afloat5;
                  sprdrja sprdrja;
                  sprdrja sprdrjax = sprdrja = sprmgba.spr_u2156__u322D__u20DF_/* $VF was: spr⅖㈭⃟ */(sprxsaa.spr_u2026_, sprxsaa.spr_u2018_, sprxsaa.spr_u201D_, afloat1);
                  f6 = afloat1[0];
                  boolean flag1 = sprxsaa.spr_u2031_;
                  sprfqja sprfqjax = new sprfqja();
                  if (flag1) {
                     sprfqjax = new sprfqja(0.0F, 1.0F, -1.0F, 0.0F, f5, 0.0F);
                  } else {
                     sprfqjax = new sprfqja(0.0F, -1.0F, 1.0F, 0.0F, f5, 0.0F);
                  }

                  sprdrjax.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqjax);
                  sprdnaa.spr_u2518__u25A5_/* $VF was: spr┘▥ */(sprdrja, stringbuilder1, stringbuilder1);
                  sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("d", stringbuilder1.toString());
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", "none");
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fE\u000e^\u0017TQ]\u0015_\u0019R\u001dA"), "round");
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("stroke", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprxsaa.spr_u203C_));
                  if (sprxsaa.spr_u203C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                     sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("stroke-opacity", spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprxsaa.spr_u203C_));
                  }
                  break;
                  }
               case 4: {
                  StringBuilder stringbuilder = new StringBuilder();
                  float[] afloat4 = new float[1];
                  boolean flag4 = true;
                  afloat4[0] = f6;
                  float[] afloat = afloat4;
                  sprdrja sprdrja;
                  sprdrja sprdrjax = sprdrja = sprmgba.spr_u2156__u322D__u20DF_/* $VF was: spr⅖㈭⃟ */(sprxsaa.spr_u2026_, sprxsaa.spr_u2018_, sprxsaa.spr_u201D_, afloat);
                  f6 = afloat[0];
                  boolean flag = sprxsaa.spr_u2031_;
                  sprfqja sprfqja = new sprfqja();
                  if (flag) {
                     sprfqja = new sprfqja(0.0F, 1.0F, -1.0F, 0.0F, f5, 0.0F);
                  } else {
                     sprfqja = new sprfqja(0.0F, -1.0F, 1.0F, 0.0F, f5, 0.0F);
                  }

                  sprdrjax.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja);
                  sprdnaa.spr_u2518__u25A5_/* $VF was: spr┘▥ */(sprdrja, stringbuilder, stringbuilder);
                  sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("path");
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("d", stringbuilder.toString());
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprxsaa.spr_u203C_));
                  if (sprxsaa.spr_u203C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                     sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("%T/QnR3\\ T7D"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprxsaa.spr_u203C_));
                  }
                  break;
                  }
               case 5:

                  sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("ellipse");
                  if (Math.abs(f5) > 0.1) {
                     sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("x", spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f5));
                  }

                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("rx", spruwga.spr_u250F__u06E9__uFEFF__u2014_/* $VF was: spr┏۩﻿— */(i1 * 0.5));
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("ry", spruwga.spr_u250F__u06E9__uFEFF__u2014_/* $VF was: spr┏۩﻿— */(j1 * 0.5));
                  sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("fill", spr_u2580__u3181_/* $VF was: spr▀ㆁ */(sprxsaa.spr_u203C_));
                  if (sprxsaa.spr_u203C_.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
                     sprnmga = sprnmga;
                     sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
                        sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aX\u0010]Q^\fP\u001fX\bH"), spr_u215D__u3181_/* $VF was: spr⅝ㆁ */(sprxsaa.spr_u203C_)
                     );
                     break label178;
                  }
            }

            sprnmga = sprnmga;
         }

         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         iterator7 = iterator6;
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }

      for (int k3 = i = 0; k3 < this.spr_u2042_.spr_u201D_.size(); k3 = i) {
         String s3 = (String)this.spr_u2042_.spr_u201D_.get(i);
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Q*M\u0013\\7U"));
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("id", new StringBuilder().insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f]\fn")).append(i).toString());
         sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("H0X"));
         String s11 = '#' + s3;
         i++;
         sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", s11);
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }

      sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
   }

   public void spr_u257F__u2013_/* $VF was: spr╿– */() {
      this.spr_u250E__u3181_/* $VF was: spr┎ㆁ */();
      if (this.spr_u00A9_) {
         this.spr_u00A9_ = false;
         this.spr_u2440__u322E__u20DE_/* $VF was: spr⑀㈮⃞ */(this.spr_u2031_);
         this.spr_u2031_ = null;
         this.spr_u2440__u322E__u20DE_/* $VF was: spr⑀㈮⃞ */(this.spr_u2021_);
         this.spr_u2021_ = null;
         this.spr_u233B_ = null;
      }
   }

   @Override
   public void spr_u2510__u25A0_/* $VF was: spr┐■ */(sprhsaa sprhsaa, sprgeja sprgeja, sprgeja sprgeja2, sprqjba sprqjba) throws Exception {
      float a = sprhsaa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      float ax = sprhsaa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (sprhsaa.spr_u2525__u2506_/* $VF was: spr┥┆ */() == sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */()) {
         sprgmja sprgmja = sprhsaa.spr_u2523__u00A7_/* $VF was: spr┣§ */();
         int i = 2;
         int[] aint1 = new int[1];
         boolean flag = true;
         aint1[0] = i;
         int[] axx = aint1;
         sprgeja sprgejax;
         sprgeja sprgejaxx = sprgejax = sprgmja.spr_u25A8__u2339__uFEFF__u2014_/* $VF was: spr▨⌹﻿— */(new sprtnca<>(i));
         i = axx[0];
         a = sprgejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         ax = sprgejaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         sprgeja axxx = sprgeja2;
         sprgeja2.spr_u250C__u232D__uFEFF__u2014_/* $VF was: spr┌⌭﻿— */(sprgejax);
         sprgeja = new sprgeja(
            sprgeja.spr_u2546__uFEFF__u2014_() + (sprgeja2.spr_u2546__uFEFF__u2014_() - axxx.spr_u2546__uFEFF__u2014_()) / axxx.spr_u222B__u00AC_() * sprgeja.spr_u222B__u00AC_(),
            sprgeja.spr_u3181_() + (sprgeja2.spr_u3181_() - axxx.spr_u3181_()) / axxx.spr_u2525__uFEFF__u2014_() * sprgeja.spr_u2525__uFEFF__u2014_(),
            sprgeja2.spr_u222B__u00AC_() / axxx.spr_u222B__u00AC_() * sprgeja.spr_u222B__u00AC_(),
            sprgeja2.spr_u2525__uFEFF__u2014_() / axxx.spr_u2525__uFEFF__u2014_() * sprgeja.spr_u2525__uFEFF__u2014_()
         );
         sprgeja2.spr_u25A0__u253F_(sprgeja2.spr_u2546__uFEFF__u2014_() - sprgejax.spr_u2546__uFEFF__u2014_());
         sprgeja2.spr_u2514__u253F_(sprgeja2.spr_u3181_() - sprgejax.spr_u3181_());
      }

      this.spr_u21A1__u322E__u20DE_/* $VF was: spr↡㈮⃞ */();
      if (!(sprgeja2.spr_u222B__u00AC_() <= 0.0F)
         && !(sprgeja2.spr_u2525__uFEFF__u2014_() <= 0.0F)
         && !(sprgeja.spr_u222B__u00AC_() <= 0.0F)
         && !(sprgeja.spr_u2525__uFEFF__u2014_() <= 0.0F)) {
         float f5 = a * sprgeja.spr_u222B__u00AC_() / sprgeja2.spr_u222B__u00AC_();
         float f6 = ax * sprgeja.spr_u2525__uFEFF__u2014_() / sprgeja2.spr_u2525__uFEFF__u2014_();
         float f7 = sprgeja.spr_u2546__uFEFF__u2014_() - sprgeja2.spr_u2546__uFEFF__u2014_() / a * f5;
         float f8 = sprgeja.spr_u3181_() - sprgeja2.spr_u3181_() / ax * f6;
         float f9 = sprgeja2.spr_u2580__u2509_() / a * f5;
         float axx = (1.0F - sprgeja2.spr_u2109__u2513_() / a) * f5;
         float f3 = sprgeja2.spr_u250E__u250A_() / ax * f6;
         float f4 = (1.0F - sprgeja2.spr_u2518__u250A_() / ax) * f6;
         if (f9 < 0.0F) {
            f9 = 0.0F;
         }

         if (f3 < 0.0F) {
            f3 = 0.0F;
         }

         if (axx < 0.0F) {
            axx = 0.0F;
         }

         if (f4 < 0.0F) {
            f4 = 0.0F;
         }

         String axxx = this.spr_u258B__u3181_/* $VF was: spr▋ㆁ */(sprhsaa, f5, f6);
         this.spr_u2018_.spr_u251D__u25A7_/* $VF was: spr┝▧ */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000fT"));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("x", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f7));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("y", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f8));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("width", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f5));
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("height", spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(f6));
         if (f9 > 0.0F || axx > 0.0F || f3 > 0.0F || f4 > 0.0F) {
            this.spr_u2018_
               .spr_u253B__u00A9_/* $VF was: spr┻© */(
                  "clip",
                  new StringBuilder()
                     .insert(0, spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("O&^7\u0015"))
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)f3))
                     .append(',')
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)axx))
                     .append(',')
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)f4))
                     .append(',')
                     .append(spruwga.spr_u2243_/* $VF was: spr≃ */((int)f9))
                     .append(')')
                     .toString()
               );
         }

         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000eT\u000fT\u000eG\u0019p\u000fA\u0019R\bc\u001dE\u0015^"), "none");
         this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", new StringBuilder().insert(0, "#").append(axxx).toString());
         if (this.spr_u2020_ && this.spr_uFEFF__u2014_ != 0L) {
            this.spr_u2018_.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("0U\"M&\u0010*Y"), this.spr_uFEFF__u2014_.toString());
         }

         this.spr_u2018_.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }
   }

   static {
      float[][] afloat17 = new float[2][];
      boolean flag = true;
      float[] afloat = new float[6];
      boolean flag1 = true;
      afloat[0] = 0.0F;
      afloat[1] = 0.0F;
      afloat[2] = 10.0F;
      afloat[3] = -5.0F;
      afloat[4] = 10.0F;
      afloat[5] = 5.0F;
      afloat17[0] = afloat;
      float[] afloat1 = new float[6];
      flag1 = true;
      afloat1[0] = 0.0F;
      afloat1[1] = 0.0F;
      afloat1[2] = -10.0F;
      afloat1[3] = -5.0F;
      afloat1[4] = -10.0F;
      afloat1[5] = 5.0F;
      afloat17[1] = afloat1;
      spr_u224B_ = afloat17;
      afloat17 = new float[2][];
      flag = true;
      float[] afloat2 = new float[6];
      flag1 = true;
      afloat2[0] = 10.0F;
      afloat2[1] = -5.0F;
      afloat2[2] = 0.0F;
      afloat2[3] = 0.0F;
      afloat2[4] = 10.0F;
      afloat2[5] = 5.0F;
      afloat17[0] = afloat2;
      float[] afloat3 = new float[6];
      flag1 = true;
      afloat3[0] = -10.0F;
      afloat3[1] = -5.0F;
      afloat3[2] = 0.0F;
      afloat3[3] = 0.0F;
      afloat3[4] = -10.0F;
      afloat3[5] = 5.0F;
      afloat17[1] = afloat3;
      spr_u224C_ = afloat17;
      afloat17 = new float[2][];
      flag = true;
      float[] afloat4 = new float[8];
      flag1 = true;
      afloat4[0] = 6.0F;
      afloat4[1] = 0.0F;
      afloat4[2] = 10.0F;
      afloat4[3] = 5.0F;
      afloat4[4] = 0.0F;
      afloat4[5] = 0.0F;
      afloat4[6] = 10.0F;
      afloat4[7] = -5.0F;
      afloat17[0] = afloat4;
      float[] afloat5 = new float[8];
      flag1 = true;
      afloat5[0] = -6.0F;
      afloat5[1] = 0.0F;
      afloat5[2] = -10.0F;
      afloat5[3] = 5.0F;
      afloat5[4] = 0.0F;
      afloat5[5] = 0.0F;
      afloat5[6] = -10.0F;
      afloat5[7] = -5.0F;
      afloat17[1] = afloat5;
      spr_u00AE_ = afloat17;
      afloat17 = new float[1][];
      flag = true;
      float[] afloat6 = new float[8];
      flag1 = true;
      afloat6[0] = 0.0F;
      afloat6[1] = -5.0F;
      afloat6[2] = -5.0F;
      afloat6[3] = 0.0F;
      afloat6[4] = 0.0F;
      afloat6[5] = 5.0F;
      afloat6[6] = 5.0F;
      afloat6[7] = 0.0F;
      afloat17[0] = afloat6;
      spr_uFE3C_ = afloat17;
      float[] afloat7 = new float[2];
      flag1 = true;
      afloat7[0] = 1.0F;
      afloat7[1] = 1.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2021_, afloat7);
      float[] afloat8 = new float[2];
      flag1 = true;
      afloat8[0] = 3.0F;
      afloat8[1] = 1.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2026_, afloat8);
      float[] afloat9 = new float[4];
      flag1 = true;
      afloat9[0] = 3.0F;
      afloat9[1] = 1.0F;
      afloat9[2] = 1.0F;
      afloat9[3] = 1.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2019_, afloat9);
      float[] afloat10 = new float[6];
      flag1 = true;
      afloat10[0] = 3.0F;
      afloat10[1] = 1.0F;
      afloat10[2] = 1.0F;
      afloat10[3] = 1.0F;
      afloat10[4] = 1.0F;
      afloat10[5] = 1.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2122_, afloat10);
      float[] afloat11 = new float[2];
      flag1 = true;
      afloat11[0] = 1.0F;
      afloat11[1] = 3.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2046_, afloat11);
      float[] afloat12 = new float[2];
      flag1 = true;
      afloat12[0] = 4.0F;
      afloat12[1] = 3.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u00B6_, afloat12);
      float[] afloat13 = new float[4];
      flag1 = true;
      afloat13[0] = 4.0F;
      afloat13[1] = 3.0F;
      afloat13[2] = 1.0F;
      afloat13[3] = 3.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2022_, afloat13);
      float[] afloat14 = new float[2];
      flag1 = true;
      afloat14[0] = 8.0F;
      afloat14[1] = 3.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2018_, afloat14);
      float[] afloat15 = new float[4];
      flag1 = true;
      afloat15[0] = 8.0F;
      afloat15[1] = 3.0F;
      afloat15[2] = 1.0F;
      afloat15[3] = 3.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u203C_, afloat15);
      float[] afloat16 = new float[6];
      flag1 = true;
      afloat16[0] = 8.0F;
      afloat16[1] = 3.0F;
      afloat16[2] = 1.0F;
      afloat16[3] = 3.0F;
      afloat16[4] = 1.0F;
      afloat16[5] = 3.0F;
      spr_u203B_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprejba.spr_u2020_, afloat16);
   }

   public void spr_u25A9__u3181_/* $VF was: spr▩ㆁ */(sprnmga sprnmga) {
      sprnmga.spr_u233E__u25A7_/* $VF was: spr⌾▧ */(true);
      sprnmga.spr_u2543__u2507_/* $VF was: spr╃┇ */(
         "svg",
         sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cS\u001e+\u0002?\u001eSu(u\\b*v\\\u0000R\u0000S\u001e9\u007f"),
         spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("+I7My\u0012lJ4JmJp\u0013,O$\u0012\u0004O\"M+T Nln\u0015zl\fm\fly\u0017ylN5Zr\fmY7Y"),
         null
      );
   }

   public void spr_u2541__u3181_/* $VF was: spr╁ㆁ */(sprnmga sprnmga) {
      sprnmga.spr_u251D__u25A7_/* $VF was: spr┝▧ */("svg");
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("xmlns", "http://www.w3.org/2000/svg");
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(spraada.spr_u2156__u201C_/* $VF was: spr⅖“ */("E.Q-NyE/T-V"), "http://www.w3.org/1999/xlink");
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "width", new StringBuilder().insert(0, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / this.spr_u201D_)).append("in").toString()
      );
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "height", new StringBuilder().insert(0, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / this.spr_u201D_)).append("in").toString()
      );
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */(
         "viewBox",
         new StringBuilder()
            .insert(0, sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0011L\u0011"))
            .append(spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u2500__u00B6_/* $VF was: spr─¶ */() / this.spr_u201D_))
            .append(' ')
            .append(spr_u215E__u3181_/* $VF was: spr⅞ㆁ */(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * this.spr_u233A__u00B6_/* $VF was: spr⌺¶ */() / this.spr_u201D_))
            .toString()
      );
      sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("version", "1.1");
   }

   private java.lang.String spr_u2543__u322E__u20DE_(com.spire.presentation.packages.sprybba arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprbhba recoveredValue0 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2583_();
      com.spire.presentation.packages.sprbhba recoveredValue1 = com.spire.presentation.packages.sprbhba.spr_u2026_;
      if (!(((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1)))) {
         java.lang.String recoveredValue2 = "";
         return (java.lang.String)(recoveredValue2);
      }
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u21AE__u322D__u20DF_();
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprxqaa recoveredValue5 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
      java.lang.String recoveredValue6 = "pic";
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue5)).spr_u00AC__u3180_((java.lang.String)(recoveredValue4), (java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue8 = recoveredValue7;
      float recoveredValue9 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u201D_;
      com.spire.presentation.packages.sprgeja recoveredValue10 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2515__u322D__u20DF_((float)(recoveredValue9));
      com.spire.presentation.packages.sprgeja recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprgeja)(recoveredValue10)).spr_u2546__uFEFF__u2014_();
      float recoveredValue13 = ((com.spire.presentation.packages.sprgeja)(recoveredValue11)).spr_u222B__u00AC_();
      float recoveredValue14 = (recoveredValue12 % recoveredValue13);
      ((com.spire.presentation.packages.sprgeja)(recoveredValue10)).spr_u25A0__u253F_((float)(recoveredValue14));
      float recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(recoveredValue11)).spr_u3181_();
      float recoveredValue16 = ((com.spire.presentation.packages.sprgeja)(recoveredValue11)).spr_u2525__uFEFF__u2014_();
      float recoveredValue17 = (recoveredValue15 % recoveredValue16);
      ((com.spire.presentation.packages.sprgeja)(recoveredValue10)).spr_u2514__u253F_((float)(recoveredValue17));
      float recoveredValue18 = ((com.spire.presentation.packages.sprgeja)(recoveredValue10)).spr_u2546__uFEFF__u2014_();
      double recoveredValue19 = (double)(recoveredValue18);
      double recoveredValue20 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue19));
      int recoveredValue21 = (int)(recoveredValue20);
      int recoveredValue22 = recoveredValue21;
      float recoveredValue23 = ((com.spire.presentation.packages.sprgeja)(recoveredValue10)).spr_u3181_();
      double recoveredValue24 = (double)(recoveredValue23);
      double recoveredValue25 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue24));
      int recoveredValue26 = (int)(recoveredValue25);
      int recoveredValue27 = recoveredValue26;
      float recoveredValue28 = ((com.spire.presentation.packages.sprgeja)(recoveredValue10)).spr_u2109__u2513_();
      double recoveredValue29 = (double)(recoveredValue28);
      double recoveredValue30 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue29));
      int recoveredValue31 = (int)(recoveredValue30);
      int recoveredValue32 = (recoveredValue31 - recoveredValue22);
      int recoveredValue33 = recoveredValue32;
      float recoveredValue34 = ((com.spire.presentation.packages.sprgeja)(recoveredValue10)).spr_u2518__u250A_();
      double recoveredValue35 = (double)(recoveredValue34);
      double recoveredValue36 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue35));
      int recoveredValue37 = (int)(recoveredValue36);
      int recoveredValue38 = (recoveredValue37 - recoveredValue27);
      int recoveredValue39 = recoveredValue38;
      java.lang.Object recoveredValue40 = null;
      float recoveredValue41 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
      int recoveredValue42 = (recoveredValue41 > 0.0F ? 1 : recoveredValue41 == 0.0F ? 0 : -1);
      if (recoveredValue42 == 0) {
         java.lang.String recoveredValue43 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue40)));
         java.lang.String recoveredValue44 = recoveredValue43;
         int recoveredValue45 = ((java.lang.String)(recoveredValue43)).length();
         if (recoveredValue45 == 0) {
            com.spire.presentation.packages.sprxqaa recoveredValue46 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.String recoveredValue47 = "I;b8\r>b8\f>b8\u000f>b8\u000e>b8\t>Fv@";
            java.lang.String recoveredValue48 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
            java.lang.Object[] recoveredValue49 = new java.lang.Object[6];
            ((java.lang.Object[])(recoveredValue49))[0] = recoveredValue4;
            java.lang.String recoveredValue50 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue22));
            ((java.lang.Object[])(recoveredValue49))[1] = recoveredValue50;
            java.lang.String recoveredValue51 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue27));
            ((java.lang.Object[])(recoveredValue49))[2] = recoveredValue51;
            java.lang.String recoveredValue52 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue33));
            ((java.lang.Object[])(recoveredValue49))[3] = recoveredValue52;
            java.lang.String recoveredValue53 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue39));
            ((java.lang.Object[])(recoveredValue49))[4] = recoveredValue53;
            ((java.lang.Object[])(recoveredValue49))[5] = recoveredValue44;
            java.lang.String recoveredValue54 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue48), (java.lang.Object[])(recoveredValue49));
            java.lang.String recoveredValue55 = "tx";
            java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue46)).spr_u00AC__u3180_((java.lang.String)(recoveredValue54), (java.lang.String)(recoveredValue55));
            java.lang.String recoveredValue57 = recoveredValue56;
            com.spire.presentation.packages.sprxqaa recoveredValue58 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue59 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue58)).spr_u2020_;
            java.lang.Object recoveredValue60 = ((com.spire.presentation.packages.spralq)(recoveredValue59)).get((java.lang.Object)(recoveredValue57));
            if (recoveredValue60 != null) {
               return (java.lang.String)(recoveredValue57);
            } else {
               com.spire.presentation.packages.spruzaa recoveredValue61 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u322E__u20DE__u322E__u20DE_();
               com.spire.presentation.packages.spruzaa recoveredValue62 = recoveredValue61;
               int recoveredValue63 = ((com.spire.presentation.packages.spruzaa)(recoveredValue62)).spr_u222B__u00AC_();
               float recoveredValue64 = (float)(recoveredValue63);
               float recoveredValue65 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue66 = (recoveredValue64 * recoveredValue65);
               int recoveredValue67 = ((com.spire.presentation.packages.spruzaa)(recoveredValue62)).spr_u2525__uFEFF__u2014_();
               float recoveredValue68 = (float)(recoveredValue67);
               float recoveredValue69 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue70 = (recoveredValue68 * recoveredValue69);
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue8), (com.spire.presentation.packages.spruzaa)(recoveredValue62), (float)(recoveredValue66), (float)(recoveredValue70), (com.spire.presentation.packages.sprclja)(null));
               com.spire.presentation.packages.sprxqaa recoveredValue71 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue72 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue71)).spr_u2020_;
               com.spire.presentation.packages.sprbvaa recoveredValue74 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue8), (int)(recoveredValue22), (int)(recoveredValue27), (int)(recoveredValue33), (int)(recoveredValue39), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue40)));
               java.lang.Object recoveredValue75 = ((com.spire.presentation.packages.spralq)(recoveredValue72)).put((java.lang.Object)(recoveredValue57), (java.lang.Object)(recoveredValue74));
               return (java.lang.String)(recoveredValue57);
            }
         } else {
            java.lang.StringBuilder recoveredValue77 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue78 = ((java.lang.StringBuilder)(recoveredValue77)).append((char)((char)(95)));
            java.lang.StringBuilder recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue78)).append((java.lang.String)(recoveredValue44));
            java.lang.String recoveredValue80 = ((java.lang.StringBuilder)(recoveredValue79)).toString();
            java.lang.String recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprxqaa recoveredValue82 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.String recoveredValue83 = "I;b8\r>b8\f>b8\u000f>b8\u000e>b8\t>Fv@";
            java.lang.String recoveredValue84 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue83));
            java.lang.Object[] recoveredValue85 = new java.lang.Object[6];
            ((java.lang.Object[])(recoveredValue85))[0] = recoveredValue4;
            java.lang.String recoveredValue86 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue22));
            ((java.lang.Object[])(recoveredValue85))[1] = recoveredValue86;
            java.lang.String recoveredValue87 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue27));
            ((java.lang.Object[])(recoveredValue85))[2] = recoveredValue87;
            java.lang.String recoveredValue88 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue33));
            ((java.lang.Object[])(recoveredValue85))[3] = recoveredValue88;
            java.lang.String recoveredValue89 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue39));
            ((java.lang.Object[])(recoveredValue85))[4] = recoveredValue89;
            ((java.lang.Object[])(recoveredValue85))[5] = recoveredValue81;
            java.lang.String recoveredValue90 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue84), (java.lang.Object[])(recoveredValue85));
            java.lang.String recoveredValue91 = "tx";
            java.lang.String recoveredValue92 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue82)).spr_u00AC__u3180_((java.lang.String)(recoveredValue90), (java.lang.String)(recoveredValue91));
            java.lang.String recoveredValue93 = recoveredValue92;
            com.spire.presentation.packages.sprxqaa recoveredValue94 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue95 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue94)).spr_u2020_;
            java.lang.Object recoveredValue96 = ((com.spire.presentation.packages.spralq)(recoveredValue95)).get((java.lang.Object)(recoveredValue93));
            if (recoveredValue96 != null) {
               return (java.lang.String)(recoveredValue93);
            } else {
               com.spire.presentation.packages.spruzaa recoveredValue97 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u322E__u20DE__u322E__u20DE_();
               com.spire.presentation.packages.spruzaa recoveredValue98 = recoveredValue97;
               int recoveredValue99 = ((com.spire.presentation.packages.spruzaa)(recoveredValue98)).spr_u222B__u00AC_();
               float recoveredValue100 = (float)(recoveredValue99);
               float recoveredValue101 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue102 = (recoveredValue100 * recoveredValue101);
               int recoveredValue103 = ((com.spire.presentation.packages.spruzaa)(recoveredValue98)).spr_u2525__uFEFF__u2014_();
               float recoveredValue104 = (float)(recoveredValue103);
               float recoveredValue105 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue106 = (recoveredValue104 * recoveredValue105);
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue8), (com.spire.presentation.packages.spruzaa)(recoveredValue98), (float)(recoveredValue102), (float)(recoveredValue106), (com.spire.presentation.packages.sprclja)(null));
               com.spire.presentation.packages.sprxqaa recoveredValue107 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue108 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue107)).spr_u2020_;
               com.spire.presentation.packages.sprbvaa recoveredValue110 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue8), (int)(recoveredValue22), (int)(recoveredValue27), (int)(recoveredValue33), (int)(recoveredValue39), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue40)));
               java.lang.Object recoveredValue111 = ((com.spire.presentation.packages.spralq)(recoveredValue108)).put((java.lang.Object)(recoveredValue93), (java.lang.Object)(recoveredValue110));
               return (java.lang.String)(recoveredValue93);
            }
         }
      } else {
         float recoveredValue112 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
         com.spire.presentation.packages.sprsuja recoveredValue113 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
         float recoveredValue114 = ((com.spire.presentation.packages.sprsuja)(recoveredValue113)).spr_u2546__uFEFF__u2014_();
         com.spire.presentation.packages.sprsuja recoveredValue115 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
         float recoveredValue116 = ((com.spire.presentation.packages.sprsuja)(recoveredValue115)).spr_u3181_();
         com.spire.presentation.packages.sprjqaa recoveredValue117 = com.spire.presentation.packages.sprjqaa.spr_u2536__u322E__u20DE_((float)(recoveredValue112), (float)(recoveredValue114), (float)(recoveredValue116));
         com.spire.presentation.packages.sprjqaa recoveredValue118 = recoveredValue117;
         java.lang.String recoveredValue119 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)(recoveredValue118));
         java.lang.String recoveredValue120 = recoveredValue119;
         int recoveredValue121 = ((java.lang.String)(recoveredValue119)).length();
         if (recoveredValue121 == 0) {
            com.spire.presentation.packages.sprxqaa recoveredValue122 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.String recoveredValue123 = "I;b8\r>b8\f>b8\u000f>b8\u000e>b8\t>Fv@";
            java.lang.String recoveredValue124 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue123));
            java.lang.Object[] recoveredValue125 = new java.lang.Object[6];
            ((java.lang.Object[])(recoveredValue125))[0] = recoveredValue4;
            java.lang.String recoveredValue126 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue22));
            ((java.lang.Object[])(recoveredValue125))[1] = recoveredValue126;
            java.lang.String recoveredValue127 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue27));
            ((java.lang.Object[])(recoveredValue125))[2] = recoveredValue127;
            java.lang.String recoveredValue128 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue33));
            ((java.lang.Object[])(recoveredValue125))[3] = recoveredValue128;
            java.lang.String recoveredValue129 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue39));
            ((java.lang.Object[])(recoveredValue125))[4] = recoveredValue129;
            ((java.lang.Object[])(recoveredValue125))[5] = recoveredValue120;
            java.lang.String recoveredValue130 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue124), (java.lang.Object[])(recoveredValue125));
            java.lang.String recoveredValue131 = "tx";
            java.lang.String recoveredValue132 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue122)).spr_u00AC__u3180_((java.lang.String)(recoveredValue130), (java.lang.String)(recoveredValue131));
            java.lang.String recoveredValue133 = recoveredValue132;
            com.spire.presentation.packages.sprxqaa recoveredValue134 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue135 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue134)).spr_u2020_;
            java.lang.Object recoveredValue136 = ((com.spire.presentation.packages.spralq)(recoveredValue135)).get((java.lang.Object)(recoveredValue133));
            if (recoveredValue136 != null) {
               return (java.lang.String)(recoveredValue133);
            } else {
               com.spire.presentation.packages.spruzaa recoveredValue137 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u322E__u20DE__u322E__u20DE_();
               com.spire.presentation.packages.spruzaa recoveredValue138 = recoveredValue137;
               int recoveredValue139 = ((com.spire.presentation.packages.spruzaa)(recoveredValue138)).spr_u222B__u00AC_();
               float recoveredValue140 = (float)(recoveredValue139);
               float recoveredValue141 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue142 = (recoveredValue140 * recoveredValue141);
               int recoveredValue143 = ((com.spire.presentation.packages.spruzaa)(recoveredValue138)).spr_u2525__uFEFF__u2014_();
               float recoveredValue144 = (float)(recoveredValue143);
               float recoveredValue145 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue146 = (recoveredValue144 * recoveredValue145);
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue8), (com.spire.presentation.packages.spruzaa)(recoveredValue138), (float)(recoveredValue142), (float)(recoveredValue146), (com.spire.presentation.packages.sprclja)(null));
               com.spire.presentation.packages.sprxqaa recoveredValue147 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue148 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue147)).spr_u2020_;
               com.spire.presentation.packages.sprbvaa recoveredValue150 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue8), (int)(recoveredValue22), (int)(recoveredValue27), (int)(recoveredValue33), (int)(recoveredValue39), (com.spire.presentation.packages.sprjqaa)(recoveredValue118));
               java.lang.Object recoveredValue151 = ((com.spire.presentation.packages.spralq)(recoveredValue148)).put((java.lang.Object)(recoveredValue133), (java.lang.Object)(recoveredValue150));
               return (java.lang.String)(recoveredValue133);
            }
         } else {
            java.lang.StringBuilder recoveredValue153 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue153)).append((char)((char)(95)));
            java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue154)).append((java.lang.String)(recoveredValue120));
            java.lang.String recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue155)).toString();
            java.lang.String recoveredValue157 = recoveredValue156;
            com.spire.presentation.packages.sprxqaa recoveredValue158 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.String recoveredValue159 = "I;b8\r>b8\f>b8\u000f>b8\u000e>b8\t>Fv@";
            java.lang.String recoveredValue160 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue159));
            java.lang.Object[] recoveredValue161 = new java.lang.Object[6];
            ((java.lang.Object[])(recoveredValue161))[0] = recoveredValue4;
            java.lang.String recoveredValue162 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue22));
            ((java.lang.Object[])(recoveredValue161))[1] = recoveredValue162;
            java.lang.String recoveredValue163 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue27));
            ((java.lang.Object[])(recoveredValue161))[2] = recoveredValue163;
            java.lang.String recoveredValue164 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue33));
            ((java.lang.Object[])(recoveredValue161))[3] = recoveredValue164;
            java.lang.String recoveredValue165 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue39));
            ((java.lang.Object[])(recoveredValue161))[4] = recoveredValue165;
            ((java.lang.Object[])(recoveredValue161))[5] = recoveredValue157;
            java.lang.String recoveredValue166 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue160), (java.lang.Object[])(recoveredValue161));
            java.lang.String recoveredValue167 = "tx";
            java.lang.String recoveredValue168 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue158)).spr_u00AC__u3180_((java.lang.String)(recoveredValue166), (java.lang.String)(recoveredValue167));
            java.lang.String recoveredValue169 = recoveredValue168;
            com.spire.presentation.packages.sprxqaa recoveredValue170 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue171 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue170)).spr_u2020_;
            java.lang.Object recoveredValue172 = ((com.spire.presentation.packages.spralq)(recoveredValue171)).get((java.lang.Object)(recoveredValue169));
            if (recoveredValue172 != null) {
               return (java.lang.String)(recoveredValue169);
            } else {
               com.spire.presentation.packages.spruzaa recoveredValue173 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u322E__u20DE__u322E__u20DE_();
               com.spire.presentation.packages.spruzaa recoveredValue174 = recoveredValue173;
               int recoveredValue175 = ((com.spire.presentation.packages.spruzaa)(recoveredValue174)).spr_u222B__u00AC_();
               float recoveredValue176 = (float)(recoveredValue175);
               float recoveredValue177 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue178 = (recoveredValue176 * recoveredValue177);
               int recoveredValue179 = ((com.spire.presentation.packages.spruzaa)(recoveredValue174)).spr_u2525__uFEFF__u2014_();
               float recoveredValue180 = (float)(recoveredValue179);
               float recoveredValue181 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue182 = (recoveredValue180 * recoveredValue181);
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue8), (com.spire.presentation.packages.spruzaa)(recoveredValue174), (float)(recoveredValue178), (float)(recoveredValue182), (com.spire.presentation.packages.sprclja)(null));
               com.spire.presentation.packages.sprxqaa recoveredValue183 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue184 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue183)).spr_u2020_;
               com.spire.presentation.packages.sprbvaa recoveredValue186 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue8), (int)(recoveredValue22), (int)(recoveredValue27), (int)(recoveredValue33), (int)(recoveredValue39), (com.spire.presentation.packages.sprjqaa)(recoveredValue118));
               java.lang.Object recoveredValue187 = ((com.spire.presentation.packages.spralq)(recoveredValue184)).put((java.lang.Object)(recoveredValue169), (java.lang.Object)(recoveredValue186));
               return (java.lang.String)(recoveredValue169);
            }
         }
      }
   }
   private java.lang.String spr_u25A4__u3181_(com.spire.presentation.packages.sprybba arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprbhba recoveredValue0 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2583_();
      com.spire.presentation.packages.sprbhba recoveredValue1 = com.spire.presentation.packages.sprbhba.spr_u201C_;
      if (!(((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1)))) {
         java.lang.String recoveredValue2 = "";
         return (java.lang.String)(recoveredValue2);
      }
      com.spire.presentation.packages.spruzaa recoveredValue3 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u322E__u20DE__u322E__u20DE_();
      com.spire.presentation.packages.spruzaa recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u21AE__u322D__u20DF_();
      java.lang.String recoveredValue6 = recoveredValue5;
      if (!(recoveredValue5 != null)) {
         java.lang.String recoveredValue7 = "";
         return (java.lang.String)(recoveredValue7);
      }
      com.spire.presentation.packages.sprxqaa recoveredValue8 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
      java.lang.String recoveredValue9 = "pic";
      java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue8)).spr_u00AC__u3180_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue9));
      java.lang.String recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprrpaa recoveredValue12 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u222E_;
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprrpaa)(recoveredValue12)).spr_u203C_;
      if ((recoveredValue13 ? 1 : 0) == 0) {
         float recoveredValue14 = 1.0F;
         com.spire.presentation.packages.sprgeja recoveredValue15 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A0__u322D__u20DF_();
         com.spire.presentation.packages.sprgeja recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.sprgeja recoveredValue17 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue18 = ((com.spire.presentation.packages.sprgeja)(recoveredValue17)).spr_u222B__u00AC_();
         float recoveredValue19 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u222B__u00AC_();
         float recoveredValue20 = (recoveredValue18 / recoveredValue19);
         float recoveredValue21 = recoveredValue20;
         com.spire.presentation.packages.sprgeja recoveredValue22 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue23 = ((com.spire.presentation.packages.sprgeja)(recoveredValue22)).spr_u2525__uFEFF__u2014_();
         float recoveredValue24 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2525__uFEFF__u2014_();
         float recoveredValue25 = (recoveredValue23 / recoveredValue24);
         float recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprgeja recoveredValue27 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue28 = ((com.spire.presentation.packages.sprgeja)(recoveredValue27)).spr_u2546__uFEFF__u2014_();
         float recoveredValue29 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2546__uFEFF__u2014_();
         float recoveredValue30 = (recoveredValue29 * recoveredValue21);
         float recoveredValue31 = (recoveredValue30 / recoveredValue14);
         float recoveredValue32 = (recoveredValue28 - recoveredValue31);
         int recoveredValue33 = (int)(recoveredValue32);
         int recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprgeja recoveredValue35 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue36 = ((com.spire.presentation.packages.sprgeja)(recoveredValue35)).spr_u3181_();
         float recoveredValue37 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u3181_();
         float recoveredValue38 = (recoveredValue37 * recoveredValue21);
         float recoveredValue39 = (recoveredValue38 / recoveredValue14);
         float recoveredValue40 = (recoveredValue36 - recoveredValue39);
         int recoveredValue41 = (int)(recoveredValue40);
         int recoveredValue42 = recoveredValue41;
         int recoveredValue43 = ((com.spire.presentation.packages.spruzaa)(recoveredValue4)).spr_u222B__u00AC_();
         float recoveredValue44 = (float)(recoveredValue43);
         float recoveredValue45 = (recoveredValue44 * recoveredValue21);
         float recoveredValue46 = (recoveredValue45 / recoveredValue14);
         int recoveredValue47 = (int)(recoveredValue46);
         int recoveredValue48 = recoveredValue47;
         int recoveredValue49 = ((com.spire.presentation.packages.spruzaa)(recoveredValue4)).spr_u2525__uFEFF__u2014_();
         float recoveredValue50 = (float)(recoveredValue49);
         float recoveredValue51 = (recoveredValue50 * recoveredValue26);
         float recoveredValue52 = (recoveredValue51 / recoveredValue14);
         int recoveredValue53 = (int)(recoveredValue52);
         int recoveredValue54 = recoveredValue53;
         float recoveredValue55 = (float)(recoveredValue48);
         float recoveredValue56 = (float)(recoveredValue54);
         com.spire.presentation.packages.sprclja recoveredValue57 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
         this.spr_u250D__u3181_((java.lang.String)(recoveredValue11), (com.spire.presentation.packages.spruzaa)(recoveredValue4), (float)(recoveredValue55), (float)(recoveredValue56), (com.spire.presentation.packages.sprclja)(recoveredValue57));
         java.lang.Object recoveredValue58 = null;
         float recoveredValue59 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
         int recoveredValue60 = (recoveredValue59 > 0.0F ? 1 : recoveredValue59 == 0.0F ? 0 : -1);
         if (recoveredValue60 == 0) {
            java.lang.String recoveredValue61 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue58)));
            java.lang.String recoveredValue62 = recoveredValue61;
            int recoveredValue63 = ((java.lang.String)(recoveredValue61)).length();
            if (recoveredValue63 == 0) {
               com.spire.presentation.packages.sprxqaa recoveredValue64 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue66 = new java.lang.StringBuilder();
               java.lang.String recoveredValue67 = "X\u0011n";
               java.lang.String recoveredValue68 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
               java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue66)).insert((int)(0), (java.lang.String)(recoveredValue68));
               java.lang.StringBuilder recoveredValue70 = ((java.lang.StringBuilder)(recoveredValue69)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue71 = ((java.lang.StringBuilder)(recoveredValue70)).append((char)((char)(95)));
               java.lang.String recoveredValue72 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue34));
               java.lang.StringBuilder recoveredValue73 = ((java.lang.StringBuilder)(recoveredValue71)).append((java.lang.String)(recoveredValue72));
               java.lang.StringBuilder recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue73)).append((char)((char)(95)));
               java.lang.String recoveredValue75 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue42));
               java.lang.StringBuilder recoveredValue76 = ((java.lang.StringBuilder)(recoveredValue74)).append((java.lang.String)(recoveredValue75));
               java.lang.StringBuilder recoveredValue77 = ((java.lang.StringBuilder)(recoveredValue76)).append((char)((char)(95)));
               java.lang.String recoveredValue78 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue48));
               java.lang.StringBuilder recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue77)).append((java.lang.String)(recoveredValue78));
               java.lang.StringBuilder recoveredValue80 = ((java.lang.StringBuilder)(recoveredValue79)).append((char)((char)(95)));
               java.lang.String recoveredValue81 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue54));
               java.lang.StringBuilder recoveredValue82 = ((java.lang.StringBuilder)(recoveredValue80)).append((java.lang.String)(recoveredValue81));
               java.lang.StringBuilder recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue82)).append((java.lang.String)(recoveredValue62));
               java.lang.String recoveredValue84 = ((java.lang.StringBuilder)(recoveredValue83)).toString();
               java.lang.String recoveredValue85 = "*P";
               java.lang.String recoveredValue86 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue85));
               java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue64)).spr_u00AC__u3180_((java.lang.String)(recoveredValue84), (java.lang.String)(recoveredValue86));
               java.lang.String recoveredValue88 = recoveredValue87;
               com.spire.presentation.packages.sprxqaa recoveredValue89 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue90 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue89)).spr_u201C_;
               java.lang.Object recoveredValue91 = ((com.spire.presentation.packages.spralq)(recoveredValue90)).get((java.lang.Object)(recoveredValue88));
               if (recoveredValue91 != null) {
                  return (java.lang.String)(recoveredValue88);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue92 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue93 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue92)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue95 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue34), (int)(recoveredValue42), (int)(recoveredValue48), (int)(recoveredValue54), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue58)));
                  java.lang.Object recoveredValue96 = ((com.spire.presentation.packages.spralq)(recoveredValue93)).put((java.lang.Object)(recoveredValue88), (java.lang.Object)(recoveredValue95));
                  return (java.lang.String)(recoveredValue88);
               }
            } else {
               java.lang.StringBuilder recoveredValue98 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue98)).append((char)((char)(95)));
               java.lang.StringBuilder recoveredValue100 = ((java.lang.StringBuilder)(recoveredValue99)).append((java.lang.String)(recoveredValue62));
               java.lang.String recoveredValue101 = ((java.lang.StringBuilder)(recoveredValue100)).toString();
               java.lang.String recoveredValue102 = recoveredValue101;
               com.spire.presentation.packages.sprxqaa recoveredValue103 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue105 = new java.lang.StringBuilder();
               java.lang.String recoveredValue106 = "X\u0011n";
               java.lang.String recoveredValue107 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue106));
               java.lang.StringBuilder recoveredValue108 = ((java.lang.StringBuilder)(recoveredValue105)).insert((int)(0), (java.lang.String)(recoveredValue107));
               java.lang.StringBuilder recoveredValue109 = ((java.lang.StringBuilder)(recoveredValue108)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue110 = ((java.lang.StringBuilder)(recoveredValue109)).append((char)((char)(95)));
               java.lang.String recoveredValue111 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue34));
               java.lang.StringBuilder recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue110)).append((java.lang.String)(recoveredValue111));
               java.lang.StringBuilder recoveredValue113 = ((java.lang.StringBuilder)(recoveredValue112)).append((char)((char)(95)));
               java.lang.String recoveredValue114 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue42));
               java.lang.StringBuilder recoveredValue115 = ((java.lang.StringBuilder)(recoveredValue113)).append((java.lang.String)(recoveredValue114));
               java.lang.StringBuilder recoveredValue116 = ((java.lang.StringBuilder)(recoveredValue115)).append((char)((char)(95)));
               java.lang.String recoveredValue117 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue48));
               java.lang.StringBuilder recoveredValue118 = ((java.lang.StringBuilder)(recoveredValue116)).append((java.lang.String)(recoveredValue117));
               java.lang.StringBuilder recoveredValue119 = ((java.lang.StringBuilder)(recoveredValue118)).append((char)((char)(95)));
               java.lang.String recoveredValue120 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue54));
               java.lang.StringBuilder recoveredValue121 = ((java.lang.StringBuilder)(recoveredValue119)).append((java.lang.String)(recoveredValue120));
               java.lang.StringBuilder recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue121)).append((java.lang.String)(recoveredValue102));
               java.lang.String recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue122)).toString();
               java.lang.String recoveredValue124 = "*P";
               java.lang.String recoveredValue125 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue124));
               java.lang.String recoveredValue126 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue103)).spr_u00AC__u3180_((java.lang.String)(recoveredValue123), (java.lang.String)(recoveredValue125));
               java.lang.String recoveredValue127 = recoveredValue126;
               com.spire.presentation.packages.sprxqaa recoveredValue128 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue129 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue128)).spr_u201C_;
               java.lang.Object recoveredValue130 = ((com.spire.presentation.packages.spralq)(recoveredValue129)).get((java.lang.Object)(recoveredValue127));
               if (recoveredValue130 != null) {
                  return (java.lang.String)(recoveredValue127);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue131 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue132 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue131)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue134 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue34), (int)(recoveredValue42), (int)(recoveredValue48), (int)(recoveredValue54), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue58)));
                  java.lang.Object recoveredValue135 = ((com.spire.presentation.packages.spralq)(recoveredValue132)).put((java.lang.Object)(recoveredValue127), (java.lang.Object)(recoveredValue134));
                  return (java.lang.String)(recoveredValue127);
               }
            }
         } else {
            float recoveredValue136 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
            com.spire.presentation.packages.sprsuja recoveredValue137 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
            float recoveredValue138 = ((com.spire.presentation.packages.sprsuja)(recoveredValue137)).spr_u2546__uFEFF__u2014_();
            com.spire.presentation.packages.sprsuja recoveredValue139 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
            float recoveredValue140 = ((com.spire.presentation.packages.sprsuja)(recoveredValue139)).spr_u3181_();
            com.spire.presentation.packages.sprjqaa recoveredValue141 = com.spire.presentation.packages.sprjqaa.spr_u2536__u322E__u20DE_((float)(recoveredValue136), (float)(recoveredValue138), (float)(recoveredValue140));
            com.spire.presentation.packages.sprjqaa recoveredValue142 = recoveredValue141;
            java.lang.String recoveredValue143 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)(recoveredValue142));
            java.lang.String recoveredValue144 = recoveredValue143;
            int recoveredValue145 = ((java.lang.String)(recoveredValue143)).length();
            if (recoveredValue145 == 0) {
               com.spire.presentation.packages.sprxqaa recoveredValue146 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue148 = new java.lang.StringBuilder();
               java.lang.String recoveredValue149 = "X\u0011n";
               java.lang.String recoveredValue150 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue149));
               java.lang.StringBuilder recoveredValue151 = ((java.lang.StringBuilder)(recoveredValue148)).insert((int)(0), (java.lang.String)(recoveredValue150));
               java.lang.StringBuilder recoveredValue152 = ((java.lang.StringBuilder)(recoveredValue151)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue153 = ((java.lang.StringBuilder)(recoveredValue152)).append((char)((char)(95)));
               java.lang.String recoveredValue154 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue34));
               java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue153)).append((java.lang.String)(recoveredValue154));
               java.lang.StringBuilder recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue155)).append((char)((char)(95)));
               java.lang.String recoveredValue157 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue42));
               java.lang.StringBuilder recoveredValue158 = ((java.lang.StringBuilder)(recoveredValue156)).append((java.lang.String)(recoveredValue157));
               java.lang.StringBuilder recoveredValue159 = ((java.lang.StringBuilder)(recoveredValue158)).append((char)((char)(95)));
               java.lang.String recoveredValue160 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue48));
               java.lang.StringBuilder recoveredValue161 = ((java.lang.StringBuilder)(recoveredValue159)).append((java.lang.String)(recoveredValue160));
               java.lang.StringBuilder recoveredValue162 = ((java.lang.StringBuilder)(recoveredValue161)).append((char)((char)(95)));
               java.lang.String recoveredValue163 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue54));
               java.lang.StringBuilder recoveredValue164 = ((java.lang.StringBuilder)(recoveredValue162)).append((java.lang.String)(recoveredValue163));
               java.lang.StringBuilder recoveredValue165 = ((java.lang.StringBuilder)(recoveredValue164)).append((java.lang.String)(recoveredValue144));
               java.lang.String recoveredValue166 = ((java.lang.StringBuilder)(recoveredValue165)).toString();
               java.lang.String recoveredValue167 = "*P";
               java.lang.String recoveredValue168 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue167));
               java.lang.String recoveredValue169 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue146)).spr_u00AC__u3180_((java.lang.String)(recoveredValue166), (java.lang.String)(recoveredValue168));
               java.lang.String recoveredValue170 = recoveredValue169;
               com.spire.presentation.packages.sprxqaa recoveredValue171 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue172 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue171)).spr_u201C_;
               java.lang.Object recoveredValue173 = ((com.spire.presentation.packages.spralq)(recoveredValue172)).get((java.lang.Object)(recoveredValue170));
               if (recoveredValue173 != null) {
                  return (java.lang.String)(recoveredValue170);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue174 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue175 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue174)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue177 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue34), (int)(recoveredValue42), (int)(recoveredValue48), (int)(recoveredValue54), (com.spire.presentation.packages.sprjqaa)(recoveredValue142));
                  java.lang.Object recoveredValue178 = ((com.spire.presentation.packages.spralq)(recoveredValue175)).put((java.lang.Object)(recoveredValue170), (java.lang.Object)(recoveredValue177));
                  return (java.lang.String)(recoveredValue170);
               }
            } else {
               java.lang.StringBuilder recoveredValue180 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue181 = ((java.lang.StringBuilder)(recoveredValue180)).append((char)((char)(95)));
               java.lang.StringBuilder recoveredValue182 = ((java.lang.StringBuilder)(recoveredValue181)).append((java.lang.String)(recoveredValue144));
               java.lang.String recoveredValue183 = ((java.lang.StringBuilder)(recoveredValue182)).toString();
               java.lang.String recoveredValue184 = recoveredValue183;
               com.spire.presentation.packages.sprxqaa recoveredValue185 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue187 = new java.lang.StringBuilder();
               java.lang.String recoveredValue188 = "X\u0011n";
               java.lang.String recoveredValue189 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue188));
               java.lang.StringBuilder recoveredValue190 = ((java.lang.StringBuilder)(recoveredValue187)).insert((int)(0), (java.lang.String)(recoveredValue189));
               java.lang.StringBuilder recoveredValue191 = ((java.lang.StringBuilder)(recoveredValue190)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue192 = ((java.lang.StringBuilder)(recoveredValue191)).append((char)((char)(95)));
               java.lang.String recoveredValue193 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue34));
               java.lang.StringBuilder recoveredValue194 = ((java.lang.StringBuilder)(recoveredValue192)).append((java.lang.String)(recoveredValue193));
               java.lang.StringBuilder recoveredValue195 = ((java.lang.StringBuilder)(recoveredValue194)).append((char)((char)(95)));
               java.lang.String recoveredValue196 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue42));
               java.lang.StringBuilder recoveredValue197 = ((java.lang.StringBuilder)(recoveredValue195)).append((java.lang.String)(recoveredValue196));
               java.lang.StringBuilder recoveredValue198 = ((java.lang.StringBuilder)(recoveredValue197)).append((char)((char)(95)));
               java.lang.String recoveredValue199 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue48));
               java.lang.StringBuilder recoveredValue200 = ((java.lang.StringBuilder)(recoveredValue198)).append((java.lang.String)(recoveredValue199));
               java.lang.StringBuilder recoveredValue201 = ((java.lang.StringBuilder)(recoveredValue200)).append((char)((char)(95)));
               java.lang.String recoveredValue202 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue54));
               java.lang.StringBuilder recoveredValue203 = ((java.lang.StringBuilder)(recoveredValue201)).append((java.lang.String)(recoveredValue202));
               java.lang.StringBuilder recoveredValue204 = ((java.lang.StringBuilder)(recoveredValue203)).append((java.lang.String)(recoveredValue184));
               java.lang.String recoveredValue205 = ((java.lang.StringBuilder)(recoveredValue204)).toString();
               java.lang.String recoveredValue206 = "*P";
               java.lang.String recoveredValue207 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue206));
               java.lang.String recoveredValue208 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue185)).spr_u00AC__u3180_((java.lang.String)(recoveredValue205), (java.lang.String)(recoveredValue207));
               java.lang.String recoveredValue209 = recoveredValue208;
               com.spire.presentation.packages.sprxqaa recoveredValue210 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue211 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue210)).spr_u201C_;
               java.lang.Object recoveredValue212 = ((com.spire.presentation.packages.spralq)(recoveredValue211)).get((java.lang.Object)(recoveredValue209));
               if (recoveredValue212 != null) {
                  return (java.lang.String)(recoveredValue209);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue213 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue214 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue213)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue216 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue34), (int)(recoveredValue42), (int)(recoveredValue48), (int)(recoveredValue54), (com.spire.presentation.packages.sprjqaa)(recoveredValue142));
                  java.lang.Object recoveredValue217 = ((com.spire.presentation.packages.spralq)(recoveredValue214)).put((java.lang.Object)(recoveredValue209), (java.lang.Object)(recoveredValue216));
                  return (java.lang.String)(recoveredValue209);
               }
            }
         }
      } else {
         float recoveredValue218 = 8.0F;
         com.spire.presentation.packages.sprgeja recoveredValue219 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A0__u322D__u20DF_();
         com.spire.presentation.packages.sprgeja recoveredValue220 = recoveredValue219;
         com.spire.presentation.packages.sprgeja recoveredValue221 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue222 = ((com.spire.presentation.packages.sprgeja)(recoveredValue221)).spr_u222B__u00AC_();
         float recoveredValue223 = ((com.spire.presentation.packages.sprgeja)(recoveredValue220)).spr_u222B__u00AC_();
         float recoveredValue224 = (recoveredValue222 / recoveredValue223);
         float recoveredValue225 = recoveredValue224;
         com.spire.presentation.packages.sprgeja recoveredValue226 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue227 = ((com.spire.presentation.packages.sprgeja)(recoveredValue226)).spr_u2525__uFEFF__u2014_();
         float recoveredValue228 = ((com.spire.presentation.packages.sprgeja)(recoveredValue220)).spr_u2525__uFEFF__u2014_();
         float recoveredValue229 = (recoveredValue227 / recoveredValue228);
         float recoveredValue230 = recoveredValue229;
         com.spire.presentation.packages.sprgeja recoveredValue231 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue232 = ((com.spire.presentation.packages.sprgeja)(recoveredValue231)).spr_u2546__uFEFF__u2014_();
         float recoveredValue233 = ((com.spire.presentation.packages.sprgeja)(recoveredValue220)).spr_u2546__uFEFF__u2014_();
         float recoveredValue234 = (recoveredValue233 * recoveredValue225);
         float recoveredValue235 = (recoveredValue234 / recoveredValue218);
         float recoveredValue236 = (recoveredValue232 - recoveredValue235);
         int recoveredValue237 = (int)(recoveredValue236);
         int recoveredValue238 = recoveredValue237;
         com.spire.presentation.packages.sprgeja recoveredValue239 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         float recoveredValue240 = ((com.spire.presentation.packages.sprgeja)(recoveredValue239)).spr_u3181_();
         float recoveredValue241 = ((com.spire.presentation.packages.sprgeja)(recoveredValue220)).spr_u3181_();
         float recoveredValue242 = (recoveredValue241 * recoveredValue225);
         float recoveredValue243 = (recoveredValue242 / recoveredValue218);
         float recoveredValue244 = (recoveredValue240 - recoveredValue243);
         int recoveredValue245 = (int)(recoveredValue244);
         int recoveredValue246 = recoveredValue245;
         int recoveredValue247 = ((com.spire.presentation.packages.spruzaa)(recoveredValue4)).spr_u222B__u00AC_();
         float recoveredValue248 = (float)(recoveredValue247);
         float recoveredValue249 = (recoveredValue248 * recoveredValue225);
         float recoveredValue250 = (recoveredValue249 / recoveredValue218);
         int recoveredValue251 = (int)(recoveredValue250);
         int recoveredValue252 = recoveredValue251;
         int recoveredValue253 = ((com.spire.presentation.packages.spruzaa)(recoveredValue4)).spr_u2525__uFEFF__u2014_();
         float recoveredValue254 = (float)(recoveredValue253);
         float recoveredValue255 = (recoveredValue254 * recoveredValue230);
         float recoveredValue256 = (recoveredValue255 / recoveredValue218);
         int recoveredValue257 = (int)(recoveredValue256);
         int recoveredValue258 = recoveredValue257;
         float recoveredValue259 = (float)(recoveredValue252);
         float recoveredValue260 = (float)(recoveredValue258);
         com.spire.presentation.packages.sprclja recoveredValue261 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
         this.spr_u250D__u3181_((java.lang.String)(recoveredValue11), (com.spire.presentation.packages.spruzaa)(recoveredValue4), (float)(recoveredValue259), (float)(recoveredValue260), (com.spire.presentation.packages.sprclja)(recoveredValue261));
         java.lang.Object recoveredValue262 = null;
         float recoveredValue263 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
         int recoveredValue264 = (recoveredValue263 > 0.0F ? 1 : recoveredValue263 == 0.0F ? 0 : -1);
         if (recoveredValue264 == 0) {
            java.lang.String recoveredValue265 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue262)));
            java.lang.String recoveredValue266 = recoveredValue265;
            int recoveredValue267 = ((java.lang.String)(recoveredValue265)).length();
            if (recoveredValue267 == 0) {
               com.spire.presentation.packages.sprxqaa recoveredValue268 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue270 = new java.lang.StringBuilder();
               java.lang.String recoveredValue271 = "X\u0011n";
               java.lang.String recoveredValue272 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue271));
               java.lang.StringBuilder recoveredValue273 = ((java.lang.StringBuilder)(recoveredValue270)).insert((int)(0), (java.lang.String)(recoveredValue272));
               java.lang.StringBuilder recoveredValue274 = ((java.lang.StringBuilder)(recoveredValue273)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue275 = ((java.lang.StringBuilder)(recoveredValue274)).append((char)((char)(95)));
               java.lang.String recoveredValue276 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue238));
               java.lang.StringBuilder recoveredValue277 = ((java.lang.StringBuilder)(recoveredValue275)).append((java.lang.String)(recoveredValue276));
               java.lang.StringBuilder recoveredValue278 = ((java.lang.StringBuilder)(recoveredValue277)).append((char)((char)(95)));
               java.lang.String recoveredValue279 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue246));
               java.lang.StringBuilder recoveredValue280 = ((java.lang.StringBuilder)(recoveredValue278)).append((java.lang.String)(recoveredValue279));
               java.lang.StringBuilder recoveredValue281 = ((java.lang.StringBuilder)(recoveredValue280)).append((char)((char)(95)));
               java.lang.String recoveredValue282 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue252));
               java.lang.StringBuilder recoveredValue283 = ((java.lang.StringBuilder)(recoveredValue281)).append((java.lang.String)(recoveredValue282));
               java.lang.StringBuilder recoveredValue284 = ((java.lang.StringBuilder)(recoveredValue283)).append((char)((char)(95)));
               java.lang.String recoveredValue285 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue258));
               java.lang.StringBuilder recoveredValue286 = ((java.lang.StringBuilder)(recoveredValue284)).append((java.lang.String)(recoveredValue285));
               java.lang.StringBuilder recoveredValue287 = ((java.lang.StringBuilder)(recoveredValue286)).append((java.lang.String)(recoveredValue266));
               java.lang.String recoveredValue288 = ((java.lang.StringBuilder)(recoveredValue287)).toString();
               java.lang.String recoveredValue289 = "*P";
               java.lang.String recoveredValue290 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue289));
               java.lang.String recoveredValue291 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue268)).spr_u00AC__u3180_((java.lang.String)(recoveredValue288), (java.lang.String)(recoveredValue290));
               java.lang.String recoveredValue292 = recoveredValue291;
               com.spire.presentation.packages.sprxqaa recoveredValue293 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue294 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue293)).spr_u201C_;
               java.lang.Object recoveredValue295 = ((com.spire.presentation.packages.spralq)(recoveredValue294)).get((java.lang.Object)(recoveredValue292));
               if (recoveredValue295 != null) {
                  return (java.lang.String)(recoveredValue292);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue296 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue297 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue296)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue299 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue238), (int)(recoveredValue246), (int)(recoveredValue252), (int)(recoveredValue258), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue262)));
                  java.lang.Object recoveredValue300 = ((com.spire.presentation.packages.spralq)(recoveredValue297)).put((java.lang.Object)(recoveredValue292), (java.lang.Object)(recoveredValue299));
                  return (java.lang.String)(recoveredValue292);
               }
            } else {
               java.lang.StringBuilder recoveredValue302 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue303 = ((java.lang.StringBuilder)(recoveredValue302)).append((char)((char)(95)));
               java.lang.StringBuilder recoveredValue304 = ((java.lang.StringBuilder)(recoveredValue303)).append((java.lang.String)(recoveredValue266));
               java.lang.String recoveredValue305 = ((java.lang.StringBuilder)(recoveredValue304)).toString();
               java.lang.String recoveredValue306 = recoveredValue305;
               com.spire.presentation.packages.sprxqaa recoveredValue307 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue309 = new java.lang.StringBuilder();
               java.lang.String recoveredValue310 = "X\u0011n";
               java.lang.String recoveredValue311 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue310));
               java.lang.StringBuilder recoveredValue312 = ((java.lang.StringBuilder)(recoveredValue309)).insert((int)(0), (java.lang.String)(recoveredValue311));
               java.lang.StringBuilder recoveredValue313 = ((java.lang.StringBuilder)(recoveredValue312)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue314 = ((java.lang.StringBuilder)(recoveredValue313)).append((char)((char)(95)));
               java.lang.String recoveredValue315 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue238));
               java.lang.StringBuilder recoveredValue316 = ((java.lang.StringBuilder)(recoveredValue314)).append((java.lang.String)(recoveredValue315));
               java.lang.StringBuilder recoveredValue317 = ((java.lang.StringBuilder)(recoveredValue316)).append((char)((char)(95)));
               java.lang.String recoveredValue318 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue246));
               java.lang.StringBuilder recoveredValue319 = ((java.lang.StringBuilder)(recoveredValue317)).append((java.lang.String)(recoveredValue318));
               java.lang.StringBuilder recoveredValue320 = ((java.lang.StringBuilder)(recoveredValue319)).append((char)((char)(95)));
               java.lang.String recoveredValue321 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue252));
               java.lang.StringBuilder recoveredValue322 = ((java.lang.StringBuilder)(recoveredValue320)).append((java.lang.String)(recoveredValue321));
               java.lang.StringBuilder recoveredValue323 = ((java.lang.StringBuilder)(recoveredValue322)).append((char)((char)(95)));
               java.lang.String recoveredValue324 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue258));
               java.lang.StringBuilder recoveredValue325 = ((java.lang.StringBuilder)(recoveredValue323)).append((java.lang.String)(recoveredValue324));
               java.lang.StringBuilder recoveredValue326 = ((java.lang.StringBuilder)(recoveredValue325)).append((java.lang.String)(recoveredValue306));
               java.lang.String recoveredValue327 = ((java.lang.StringBuilder)(recoveredValue326)).toString();
               java.lang.String recoveredValue328 = "*P";
               java.lang.String recoveredValue329 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue328));
               java.lang.String recoveredValue330 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue307)).spr_u00AC__u3180_((java.lang.String)(recoveredValue327), (java.lang.String)(recoveredValue329));
               java.lang.String recoveredValue331 = recoveredValue330;
               com.spire.presentation.packages.sprxqaa recoveredValue332 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue333 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue332)).spr_u201C_;
               java.lang.Object recoveredValue334 = ((com.spire.presentation.packages.spralq)(recoveredValue333)).get((java.lang.Object)(recoveredValue331));
               if (recoveredValue334 != null) {
                  return (java.lang.String)(recoveredValue331);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue335 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue336 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue335)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue338 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue238), (int)(recoveredValue246), (int)(recoveredValue252), (int)(recoveredValue258), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue262)));
                  java.lang.Object recoveredValue339 = ((com.spire.presentation.packages.spralq)(recoveredValue336)).put((java.lang.Object)(recoveredValue331), (java.lang.Object)(recoveredValue338));
                  return (java.lang.String)(recoveredValue331);
               }
            }
         } else {
            float recoveredValue340 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
            com.spire.presentation.packages.sprsuja recoveredValue341 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
            float recoveredValue342 = ((com.spire.presentation.packages.sprsuja)(recoveredValue341)).spr_u2546__uFEFF__u2014_();
            com.spire.presentation.packages.sprsuja recoveredValue343 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
            float recoveredValue344 = ((com.spire.presentation.packages.sprsuja)(recoveredValue343)).spr_u3181_();
            com.spire.presentation.packages.sprjqaa recoveredValue345 = com.spire.presentation.packages.sprjqaa.spr_u2536__u322E__u20DE_((float)(recoveredValue340), (float)(recoveredValue342), (float)(recoveredValue344));
            com.spire.presentation.packages.sprjqaa recoveredValue346 = recoveredValue345;
            java.lang.String recoveredValue347 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)(recoveredValue346));
            java.lang.String recoveredValue348 = recoveredValue347;
            int recoveredValue349 = ((java.lang.String)(recoveredValue347)).length();
            if (recoveredValue349 == 0) {
               com.spire.presentation.packages.sprxqaa recoveredValue350 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue352 = new java.lang.StringBuilder();
               java.lang.String recoveredValue353 = "X\u0011n";
               java.lang.String recoveredValue354 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue353));
               java.lang.StringBuilder recoveredValue355 = ((java.lang.StringBuilder)(recoveredValue352)).insert((int)(0), (java.lang.String)(recoveredValue354));
               java.lang.StringBuilder recoveredValue356 = ((java.lang.StringBuilder)(recoveredValue355)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue357 = ((java.lang.StringBuilder)(recoveredValue356)).append((char)((char)(95)));
               java.lang.String recoveredValue358 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue238));
               java.lang.StringBuilder recoveredValue359 = ((java.lang.StringBuilder)(recoveredValue357)).append((java.lang.String)(recoveredValue358));
               java.lang.StringBuilder recoveredValue360 = ((java.lang.StringBuilder)(recoveredValue359)).append((char)((char)(95)));
               java.lang.String recoveredValue361 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue246));
               java.lang.StringBuilder recoveredValue362 = ((java.lang.StringBuilder)(recoveredValue360)).append((java.lang.String)(recoveredValue361));
               java.lang.StringBuilder recoveredValue363 = ((java.lang.StringBuilder)(recoveredValue362)).append((char)((char)(95)));
               java.lang.String recoveredValue364 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue252));
               java.lang.StringBuilder recoveredValue365 = ((java.lang.StringBuilder)(recoveredValue363)).append((java.lang.String)(recoveredValue364));
               java.lang.StringBuilder recoveredValue366 = ((java.lang.StringBuilder)(recoveredValue365)).append((char)((char)(95)));
               java.lang.String recoveredValue367 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue258));
               java.lang.StringBuilder recoveredValue368 = ((java.lang.StringBuilder)(recoveredValue366)).append((java.lang.String)(recoveredValue367));
               java.lang.StringBuilder recoveredValue369 = ((java.lang.StringBuilder)(recoveredValue368)).append((java.lang.String)(recoveredValue348));
               java.lang.String recoveredValue370 = ((java.lang.StringBuilder)(recoveredValue369)).toString();
               java.lang.String recoveredValue371 = "*P";
               java.lang.String recoveredValue372 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue371));
               java.lang.String recoveredValue373 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue350)).spr_u00AC__u3180_((java.lang.String)(recoveredValue370), (java.lang.String)(recoveredValue372));
               java.lang.String recoveredValue374 = recoveredValue373;
               com.spire.presentation.packages.sprxqaa recoveredValue375 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue376 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue375)).spr_u201C_;
               java.lang.Object recoveredValue377 = ((com.spire.presentation.packages.spralq)(recoveredValue376)).get((java.lang.Object)(recoveredValue374));
               if (recoveredValue377 != null) {
                  return (java.lang.String)(recoveredValue374);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue378 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue379 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue378)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue381 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue238), (int)(recoveredValue246), (int)(recoveredValue252), (int)(recoveredValue258), (com.spire.presentation.packages.sprjqaa)(recoveredValue346));
                  java.lang.Object recoveredValue382 = ((com.spire.presentation.packages.spralq)(recoveredValue379)).put((java.lang.Object)(recoveredValue374), (java.lang.Object)(recoveredValue381));
                  return (java.lang.String)(recoveredValue374);
               }
            } else {
               java.lang.StringBuilder recoveredValue384 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue385 = ((java.lang.StringBuilder)(recoveredValue384)).append((char)((char)(95)));
               java.lang.StringBuilder recoveredValue386 = ((java.lang.StringBuilder)(recoveredValue385)).append((java.lang.String)(recoveredValue348));
               java.lang.String recoveredValue387 = ((java.lang.StringBuilder)(recoveredValue386)).toString();
               java.lang.String recoveredValue388 = recoveredValue387;
               com.spire.presentation.packages.sprxqaa recoveredValue389 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               java.lang.StringBuilder recoveredValue391 = new java.lang.StringBuilder();
               java.lang.String recoveredValue392 = "X\u0011n";
               java.lang.String recoveredValue393 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue392));
               java.lang.StringBuilder recoveredValue394 = ((java.lang.StringBuilder)(recoveredValue391)).insert((int)(0), (java.lang.String)(recoveredValue393));
               java.lang.StringBuilder recoveredValue395 = ((java.lang.StringBuilder)(recoveredValue394)).append((java.lang.String)(recoveredValue6));
               java.lang.StringBuilder recoveredValue396 = ((java.lang.StringBuilder)(recoveredValue395)).append((char)((char)(95)));
               java.lang.String recoveredValue397 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue238));
               java.lang.StringBuilder recoveredValue398 = ((java.lang.StringBuilder)(recoveredValue396)).append((java.lang.String)(recoveredValue397));
               java.lang.StringBuilder recoveredValue399 = ((java.lang.StringBuilder)(recoveredValue398)).append((char)((char)(95)));
               java.lang.String recoveredValue400 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue246));
               java.lang.StringBuilder recoveredValue401 = ((java.lang.StringBuilder)(recoveredValue399)).append((java.lang.String)(recoveredValue400));
               java.lang.StringBuilder recoveredValue402 = ((java.lang.StringBuilder)(recoveredValue401)).append((char)((char)(95)));
               java.lang.String recoveredValue403 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue252));
               java.lang.StringBuilder recoveredValue404 = ((java.lang.StringBuilder)(recoveredValue402)).append((java.lang.String)(recoveredValue403));
               java.lang.StringBuilder recoveredValue405 = ((java.lang.StringBuilder)(recoveredValue404)).append((char)((char)(95)));
               java.lang.String recoveredValue406 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue258));
               java.lang.StringBuilder recoveredValue407 = ((java.lang.StringBuilder)(recoveredValue405)).append((java.lang.String)(recoveredValue406));
               java.lang.StringBuilder recoveredValue408 = ((java.lang.StringBuilder)(recoveredValue407)).append((java.lang.String)(recoveredValue388));
               java.lang.String recoveredValue409 = ((java.lang.StringBuilder)(recoveredValue408)).toString();
               java.lang.String recoveredValue410 = "*P";
               java.lang.String recoveredValue411 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue410));
               java.lang.String recoveredValue412 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue389)).spr_u00AC__u3180_((java.lang.String)(recoveredValue409), (java.lang.String)(recoveredValue411));
               java.lang.String recoveredValue413 = recoveredValue412;
               com.spire.presentation.packages.sprxqaa recoveredValue414 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue415 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue414)).spr_u201C_;
               java.lang.Object recoveredValue416 = ((com.spire.presentation.packages.spralq)(recoveredValue415)).get((java.lang.Object)(recoveredValue413));
               if (recoveredValue416 != null) {
                  return (java.lang.String)(recoveredValue413);
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue417 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue418 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue417)).spr_u201C_;
                  com.spire.presentation.packages.sprhtaa recoveredValue420 = new com.spire.presentation.packages.sprhtaa((java.lang.String)(recoveredValue11), (int)(recoveredValue238), (int)(recoveredValue246), (int)(recoveredValue252), (int)(recoveredValue258), (com.spire.presentation.packages.sprjqaa)(recoveredValue346));
                  java.lang.Object recoveredValue421 = ((com.spire.presentation.packages.spralq)(recoveredValue418)).put((java.lang.Object)(recoveredValue413), (java.lang.Object)(recoveredValue420));
                  return (java.lang.String)(recoveredValue413);
               }
            }
         }
      }
   }
   private java.lang.String spr_u253C__u3181_(com.spire.presentation.packages.sprybba arg0) {
      com.spire.presentation.packages.sprbhba recoveredValue0 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2583_();
      com.spire.presentation.packages.sprbhba recoveredValue1 = com.spire.presentation.packages.sprbhba.spr_u203C_;
      if (!(((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1)))) {
         java.lang.IllegalStateException recoveredValue5 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(("\u000fP\nX\u0012V\\^\u001a\u0011\u001bC\u001dU\u0015T\u0012E\\W\u0013C\\_\u0013_\u001bC\u001dU\u0015T\u0012E\\W\u0015]\u0010\u0011\u001fP\u0010]\u0019U"))))));
         throw recoveredValue5;
      }
      float recoveredValue6 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2120__u322E__u20DE_();
      float recoveredValue7 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
      float recoveredValue8 = (recoveredValue6 + recoveredValue7);
      float recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spragp recoveredValue10 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2535__u322D__u20DF_((boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.spragp recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprdgba recoveredValue12 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2530__u2539_();
      com.spire.presentation.packages.sprdgba recoveredValue13 = com.spire.presentation.packages.sprdgba.spr_u203C_;
      if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue13))) {
         float recoveredValue14 = 0.0F;
         com.spire.presentation.packages.sprgeja recoveredValue15 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
         com.spire.presentation.packages.sprgeja recoveredValue16 = recoveredValue15;
         float recoveredValue17 = ((com.spire.presentation.packages.sprgeja)(recoveredValue15)).spr_u222B__u00AC_();
         int recoveredValue18 = (recoveredValue17 > 0.0F ? 1 : recoveredValue17 == 0.0F ? 0 : -1);
         joinrecoveredValue19: {
   if (recoveredValue18 != 0) {
            
            break joinrecoveredValue19;
         } else {
            ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2339__u00AC_((float)(1.0F));
            
            break joinrecoveredValue19;
         }
         }
         float recoveredValue22 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2525__uFEFF__u2014_();
         float recoveredValue23 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u222B__u00AC_();
         float recoveredValue24 = (recoveredValue22 / recoveredValue23);
         float recoveredValue25 = (recoveredValue24 * 16.0F);
         int recoveredValue26 = (int)(recoveredValue25);
         int recoveredValue27 = recoveredValue26;
         int recoveredValue32;
         joinrecoveredValue28: {
   if (recoveredValue26 != 0) {
            recoveredValue32 = (int)(recoveredValue27);
            break joinrecoveredValue28;
         } else {
            int recoveredValue30 = 1;
            recoveredValue32 = (int)(recoveredValue30);
            break joinrecoveredValue28;
         }
         }
         float recoveredValue33 = (float)(recoveredValue32);
         float recoveredValue34 = (recoveredValue33 / 16.0F);
         float recoveredValue35 = recoveredValue34;
         int[] recoveredValue36 = com.spire.presentation.packages.sprzqaa.spr_u2031_;
         com.spire.presentation.packages.sprdgba recoveredValue37 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2530__u2539_();
         int recoveredValue38 = ((com.spire.presentation.packages.sprdgba)(recoveredValue37)).ordinal();
         int recoveredValue39 = recoveredValue36[recoveredValue38];
         switch ((int)(recoveredValue39)) {
            case 1: default: {
            float recoveredValue40 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
            float recoveredValue41 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
            float recoveredValue42 = (recoveredValue40 + recoveredValue41);
            float recoveredValue43 = (recoveredValue42 / 2.0F);
            float recoveredValue44 = recoveredValue43;
            float recoveredValue45 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
            float recoveredValue46 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
            float recoveredValue47 = (recoveredValue45 + recoveredValue46);
            float recoveredValue48 = (recoveredValue47 / 2.0F);
            float recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.sprdrja recoveredValue50 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
            if (recoveredValue50 == null) {
               float recoveredValue51 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue52 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue53 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue51), (float)(recoveredValue52), (float)(recoveredValue35));
               float recoveredValue54 = recoveredValue53;
               float recoveredValue55 = (recoveredValue14 + recoveredValue54);
               float recoveredValue56 = recoveredValue55;
               float recoveredValue57 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue58 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue59 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue57), (float)(recoveredValue58), (float)(recoveredValue35));
               float recoveredValue60 = recoveredValue59;
               int recoveredValue61 = (recoveredValue59 > recoveredValue54 ? 1 : recoveredValue59 == recoveredValue54 ? 0 : -1);
               float recoveredValue66;
               joinrecoveredValue62: {
         if (recoveredValue61 <= 0) {
                  recoveredValue66 = (float)(recoveredValue54);
                  break joinrecoveredValue62;
               } else {
                  float recoveredValue64 = recoveredValue60;
                  recoveredValue66 = (float)(recoveredValue64);
                  break joinrecoveredValue62;
               }
               }
               float recoveredValue67 = (recoveredValue56 + recoveredValue60);
               float recoveredValue68 = recoveredValue67;
               float recoveredValue69 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue70 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue71 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue69), (float)(recoveredValue70), (float)(recoveredValue35));
               float recoveredValue72 = recoveredValue71;
               float recoveredValue73 = (recoveredValue68 + recoveredValue72);
               float recoveredValue74 = recoveredValue73;
               int recoveredValue75 = (recoveredValue72 > recoveredValue66 ? 1 : recoveredValue72 == recoveredValue66 ? 0 : -1);
               float recoveredValue80;
               joinrecoveredValue76: {
         if (recoveredValue75 <= 0) {
                  recoveredValue80 = (float)(recoveredValue66);
                  break joinrecoveredValue76;
               } else {
                  float recoveredValue78 = recoveredValue72;
                  recoveredValue80 = (float)(recoveredValue78);
                  break joinrecoveredValue76;
               }
               }
               float recoveredValue81 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue82 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue83 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue81), (float)(recoveredValue82), (float)(recoveredValue35));
               float recoveredValue84 = recoveredValue83;
               float recoveredValue85 = (recoveredValue74 + recoveredValue84);
               float recoveredValue86 = recoveredValue85;
               int recoveredValue87 = (recoveredValue84 > recoveredValue80 ? 1 : recoveredValue84 == recoveredValue80 ? 0 : -1);
               float recoveredValue92;
               joinrecoveredValue88: {
         if (recoveredValue87 <= 0) {
                  recoveredValue92 = (float)(recoveredValue80);
                  break joinrecoveredValue88;
               } else {
                  float recoveredValue90 = recoveredValue84;
                  recoveredValue92 = (float)(recoveredValue90);
                  break joinrecoveredValue88;
               }
               }
               int recoveredValue93 = 4;
               com.spire.presentation.packages.sprhraa recoveredValue109 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue44)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue49)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue92)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue86 / ((float)(recoveredValue93)))))) + 0.5D))))), (int)(recoveredValue32));
               com.spire.presentation.packages.sprhraa recoveredValue110 = recoveredValue109;
               java.lang.StringBuilder recoveredValue112 = new java.lang.StringBuilder();
               java.lang.String recoveredValue113 = "C\u001bn";
               java.lang.String recoveredValue114 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue113));
               java.lang.StringBuilder recoveredValue115 = ((java.lang.StringBuilder)(recoveredValue112)).insert((int)(0), (java.lang.String)(recoveredValue114));
               java.lang.String recoveredValue116 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
               java.lang.StringBuilder recoveredValue117 = ((java.lang.StringBuilder)(recoveredValue115)).append((java.lang.String)(recoveredValue116));
               java.lang.StringBuilder recoveredValue118 = ((java.lang.StringBuilder)(recoveredValue117)).append((char)((char)(95)));
               int recoveredValue119 = ((com.spire.presentation.packages.sprhraa)(recoveredValue110)).spr_u2026_;
               java.lang.String recoveredValue120 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue119));
               java.lang.StringBuilder recoveredValue121 = ((java.lang.StringBuilder)(recoveredValue118)).append((java.lang.String)(recoveredValue120));
               java.lang.StringBuilder recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue121)).append((char)((char)(95)));
               int recoveredValue123 = ((com.spire.presentation.packages.sprhraa)(recoveredValue110)).spr_u203C_;
               java.lang.String recoveredValue124 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue123));
               java.lang.StringBuilder recoveredValue125 = ((java.lang.StringBuilder)(recoveredValue122)).append((java.lang.String)(recoveredValue124));
               java.lang.StringBuilder recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue125)).append((char)((char)(95)));
               int recoveredValue127 = ((com.spire.presentation.packages.sprhraa)(recoveredValue110)).spr_u2018_;
               java.lang.String recoveredValue128 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue127));
               java.lang.StringBuilder recoveredValue129 = ((java.lang.StringBuilder)(recoveredValue126)).append((java.lang.String)(recoveredValue128));
               java.lang.StringBuilder recoveredValue130 = ((java.lang.StringBuilder)(recoveredValue129)).append((char)((char)(95)));
               int recoveredValue131 = ((com.spire.presentation.packages.sprhraa)(recoveredValue110)).spr_u2020_;
               java.lang.String recoveredValue132 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue131));
               java.lang.StringBuilder recoveredValue133 = ((java.lang.StringBuilder)(recoveredValue130)).append((java.lang.String)(recoveredValue132));
               java.lang.StringBuilder recoveredValue134 = ((java.lang.StringBuilder)(recoveredValue133)).append((char)((char)(95)));
               java.lang.String recoveredValue135 = "fE";
               java.lang.String recoveredValue136 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
               java.lang.Object[] recoveredValue137 = new java.lang.Object[1];
               int recoveredValue138 = ((com.spire.presentation.packages.sprhraa)(recoveredValue110)).spr_u2031_;
               java.lang.Integer recoveredValue139 = java.lang.Integer.valueOf((int)(recoveredValue138));
               ((java.lang.Object[])(recoveredValue137))[0] = recoveredValue139;
               java.lang.String recoveredValue140 = java.lang.String.format((java.lang.String)(recoveredValue136), (java.lang.Object[])(recoveredValue137));
               java.lang.StringBuilder recoveredValue141 = ((java.lang.StringBuilder)(recoveredValue134)).append((java.lang.String)(recoveredValue140));
               java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue141)).toString();
               java.lang.String recoveredValue143 = recoveredValue142;
               com.spire.presentation.packages.sprxqaa recoveredValue144 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue145 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue144)).spr_u203C_;
               java.lang.Object recoveredValue146 = ((com.spire.presentation.packages.spralq)(recoveredValue145)).get((java.lang.Object)(recoveredValue143));
               joinrecoveredValue147: {
         if (recoveredValue146 != null) {
                  
                  break joinrecoveredValue147;
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue149 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue150 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue149)).spr_u203C_;
                  java.lang.Object recoveredValue151 = ((com.spire.presentation.packages.spralq)(recoveredValue150)).put((java.lang.Object)(recoveredValue143), (java.lang.Object)(recoveredValue110));
                  
                  break joinrecoveredValue147;
               }
               }
               return (java.lang.String)(recoveredValue143);
            } else {
               com.spire.presentation.packages.sprdrja recoveredValue153 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
               int recoveredValue154 = ((com.spire.presentation.packages.sprdrja)(recoveredValue153)).spr_u2528__u2519_();
               if (recoveredValue154 >= 3) {
                  com.spire.presentation.packages.sprdrja recoveredValue155 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue156 = ((com.spire.presentation.packages.sprdrja)(recoveredValue155)).spr_u258D__u2515_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue157 = recoveredValue156;
                  float recoveredValue158 = 0.0F;
                  int recoveredValue159 = 0;
                  float recoveredValue160 = (float)(recoveredValue158);
                  float recoveredValue161 = (float)(recoveredValue14);
                  int recoveredValue162 = (int)(recoveredValue159);
                  int recoveredValue163 = (int)(0);
                  looprecoveredValue164: while (true) {
                     int recoveredValue165 = recoveredValue157.length;
                     if (recoveredValue163 >= recoveredValue165) {
                        int recoveredValue166 = recoveredValue157.length;
                        int recoveredValue167 = recoveredValue166;
                        com.spire.presentation.packages.sprhraa recoveredValue183 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue44)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue49)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue160)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue161 / ((float)(recoveredValue167)))))) + 0.5D))))), (int)(recoveredValue32));
                        com.spire.presentation.packages.sprhraa recoveredValue184 = recoveredValue183;
                        java.lang.StringBuilder recoveredValue186 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue187 = "C\u001bn";
                        java.lang.String recoveredValue188 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue187));
                        java.lang.StringBuilder recoveredValue189 = ((java.lang.StringBuilder)(recoveredValue186)).insert((int)(0), (java.lang.String)(recoveredValue188));
                        java.lang.String recoveredValue190 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                        java.lang.StringBuilder recoveredValue191 = ((java.lang.StringBuilder)(recoveredValue189)).append((java.lang.String)(recoveredValue190));
                        java.lang.StringBuilder recoveredValue192 = ((java.lang.StringBuilder)(recoveredValue191)).append((char)((char)(95)));
                        int recoveredValue193 = ((com.spire.presentation.packages.sprhraa)(recoveredValue184)).spr_u2026_;
                        java.lang.String recoveredValue194 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue193));
                        java.lang.StringBuilder recoveredValue195 = ((java.lang.StringBuilder)(recoveredValue192)).append((java.lang.String)(recoveredValue194));
                        java.lang.StringBuilder recoveredValue196 = ((java.lang.StringBuilder)(recoveredValue195)).append((char)((char)(95)));
                        int recoveredValue197 = ((com.spire.presentation.packages.sprhraa)(recoveredValue184)).spr_u203C_;
                        java.lang.String recoveredValue198 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue197));
                        java.lang.StringBuilder recoveredValue199 = ((java.lang.StringBuilder)(recoveredValue196)).append((java.lang.String)(recoveredValue198));
                        java.lang.StringBuilder recoveredValue200 = ((java.lang.StringBuilder)(recoveredValue199)).append((char)((char)(95)));
                        int recoveredValue201 = ((com.spire.presentation.packages.sprhraa)(recoveredValue184)).spr_u2018_;
                        java.lang.String recoveredValue202 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue201));
                        java.lang.StringBuilder recoveredValue203 = ((java.lang.StringBuilder)(recoveredValue200)).append((java.lang.String)(recoveredValue202));
                        java.lang.StringBuilder recoveredValue204 = ((java.lang.StringBuilder)(recoveredValue203)).append((char)((char)(95)));
                        int recoveredValue205 = ((com.spire.presentation.packages.sprhraa)(recoveredValue184)).spr_u2020_;
                        java.lang.String recoveredValue206 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue205));
                        java.lang.StringBuilder recoveredValue207 = ((java.lang.StringBuilder)(recoveredValue204)).append((java.lang.String)(recoveredValue206));
                        java.lang.StringBuilder recoveredValue208 = ((java.lang.StringBuilder)(recoveredValue207)).append((char)((char)(95)));
                        java.lang.String recoveredValue209 = "fE";
                        java.lang.String recoveredValue210 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue209));
                        java.lang.Object[] recoveredValue211 = new java.lang.Object[1];
                        int recoveredValue212 = ((com.spire.presentation.packages.sprhraa)(recoveredValue184)).spr_u2031_;
                        java.lang.Integer recoveredValue213 = java.lang.Integer.valueOf((int)(recoveredValue212));
                        ((java.lang.Object[])(recoveredValue211))[0] = recoveredValue213;
                        java.lang.String recoveredValue214 = java.lang.String.format((java.lang.String)(recoveredValue210), (java.lang.Object[])(recoveredValue211));
                        java.lang.StringBuilder recoveredValue215 = ((java.lang.StringBuilder)(recoveredValue208)).append((java.lang.String)(recoveredValue214));
                        java.lang.String recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue215)).toString();
                        java.lang.String recoveredValue217 = recoveredValue216;
                        com.spire.presentation.packages.sprxqaa recoveredValue218 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue219 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue218)).spr_u203C_;
                        java.lang.Object recoveredValue220 = ((com.spire.presentation.packages.spralq)(recoveredValue219)).get((java.lang.Object)(recoveredValue217));
                        joinrecoveredValue221: {
                  if (recoveredValue220 != null) {
                           
                           break joinrecoveredValue221;
                        } else {
                           com.spire.presentation.packages.sprxqaa recoveredValue223 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                           com.spire.presentation.packages.spralq recoveredValue224 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue223)).spr_u203C_;
                           java.lang.Object recoveredValue225 = ((com.spire.presentation.packages.spralq)(recoveredValue224)).put((java.lang.Object)(recoveredValue217), (java.lang.Object)(recoveredValue184));
                           
                           break joinrecoveredValue221;
                        }
                        }
                        return (java.lang.String)(recoveredValue217);
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue227 = recoveredValue157[recoveredValue162];
                        float recoveredValue228 = ((com.spire.presentation.packages.sprsuja)(recoveredValue227)).spr_u2546__uFEFF__u2014_();
                        com.spire.presentation.packages.sprsuja recoveredValue229 = recoveredValue157[recoveredValue162];
                        float recoveredValue230 = ((com.spire.presentation.packages.sprsuja)(recoveredValue229)).spr_u3181_();
                        float recoveredValue231 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue228), (float)(recoveredValue230), (float)(recoveredValue35));
                        float recoveredValue232 = recoveredValue231;
                        int recoveredValue233 = (recoveredValue231 > recoveredValue160 ? 1 : recoveredValue231 == recoveredValue160 ? 0 : -1);
                        float recoveredValue238;
                        joinrecoveredValue234: {
                  if (recoveredValue233 <= 0) {
                           recoveredValue238 = (float)(recoveredValue160);
                           break joinrecoveredValue234;
                        } else {
                           float recoveredValue236 = recoveredValue232;
                           recoveredValue238 = (float)(recoveredValue236);
                           break joinrecoveredValue234;
                        }
                        }
                        int recoveredValue239 = recoveredValue162 + (1);
                        float recoveredValue240 = (recoveredValue161 + recoveredValue232);
                        float recoveredValue241 = recoveredValue240;
                        float recoveredValue242 = (float)(recoveredValue238);
                        float recoveredValue243 = (float)(recoveredValue241);
                        int recoveredValue244 = (int)(recoveredValue239);
                        int recoveredValue245 = (int)(recoveredValue239);
                        recoveredValue160 = recoveredValue242;
                        recoveredValue161 = recoveredValue243;
                        recoveredValue162 = recoveredValue244;
                        recoveredValue163 = recoveredValue245;
                        continue looprecoveredValue164;
                     }
                  }
               } else {
                  float recoveredValue246 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue247 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue248 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue246), (float)(recoveredValue247), (float)(recoveredValue35));
                  float recoveredValue249 = recoveredValue248;
                  float recoveredValue250 = (recoveredValue14 + recoveredValue249);
                  float recoveredValue251 = recoveredValue250;
                  float recoveredValue252 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue253 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue254 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue252), (float)(recoveredValue253), (float)(recoveredValue35));
                  float recoveredValue255 = recoveredValue254;
                  int recoveredValue256 = (recoveredValue254 > recoveredValue249 ? 1 : recoveredValue254 == recoveredValue249 ? 0 : -1);
                  float recoveredValue261;
                  joinrecoveredValue257: {
            if (recoveredValue256 <= 0) {
                     recoveredValue261 = (float)(recoveredValue249);
                     break joinrecoveredValue257;
                  } else {
                     float recoveredValue259 = recoveredValue255;
                     recoveredValue261 = (float)(recoveredValue259);
                     break joinrecoveredValue257;
                  }
                  }
                  float recoveredValue262 = (recoveredValue251 + recoveredValue255);
                  float recoveredValue263 = recoveredValue262;
                  float recoveredValue264 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue265 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue266 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue264), (float)(recoveredValue265), (float)(recoveredValue35));
                  float recoveredValue267 = recoveredValue266;
                  float recoveredValue268 = (recoveredValue263 + recoveredValue267);
                  float recoveredValue269 = recoveredValue268;
                  int recoveredValue270 = (recoveredValue267 > recoveredValue261 ? 1 : recoveredValue267 == recoveredValue261 ? 0 : -1);
                  float recoveredValue275;
                  joinrecoveredValue271: {
            if (recoveredValue270 <= 0) {
                     recoveredValue275 = (float)(recoveredValue261);
                     break joinrecoveredValue271;
                  } else {
                     float recoveredValue273 = recoveredValue267;
                     recoveredValue275 = (float)(recoveredValue273);
                     break joinrecoveredValue271;
                  }
                  }
                  float recoveredValue276 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue277 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue278 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue44), (float)(recoveredValue49), (float)(recoveredValue276), (float)(recoveredValue277), (float)(recoveredValue35));
                  float recoveredValue279 = recoveredValue278;
                  float recoveredValue280 = (recoveredValue269 + recoveredValue279);
                  float recoveredValue281 = recoveredValue280;
                  int recoveredValue282 = (recoveredValue279 > recoveredValue275 ? 1 : recoveredValue279 == recoveredValue275 ? 0 : -1);
                  float recoveredValue287;
                  joinrecoveredValue283: {
            if (recoveredValue282 <= 0) {
                     recoveredValue287 = (float)(recoveredValue275);
                     break joinrecoveredValue283;
                  } else {
                     float recoveredValue285 = recoveredValue279;
                     recoveredValue287 = (float)(recoveredValue285);
                     break joinrecoveredValue283;
                  }
                  }
                  int recoveredValue288 = 4;
                  com.spire.presentation.packages.sprhraa recoveredValue304 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue44)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue49)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue287)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue281 / ((float)(recoveredValue288)))))) + 0.5D))))), (int)(recoveredValue32));
                  com.spire.presentation.packages.sprhraa recoveredValue305 = recoveredValue304;
                  java.lang.StringBuilder recoveredValue307 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue308 = "C\u001bn";
                  java.lang.String recoveredValue309 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue308));
                  java.lang.StringBuilder recoveredValue310 = ((java.lang.StringBuilder)(recoveredValue307)).insert((int)(0), (java.lang.String)(recoveredValue309));
                  java.lang.String recoveredValue311 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                  java.lang.StringBuilder recoveredValue312 = ((java.lang.StringBuilder)(recoveredValue310)).append((java.lang.String)(recoveredValue311));
                  java.lang.StringBuilder recoveredValue313 = ((java.lang.StringBuilder)(recoveredValue312)).append((char)((char)(95)));
                  int recoveredValue314 = ((com.spire.presentation.packages.sprhraa)(recoveredValue305)).spr_u2026_;
                  java.lang.String recoveredValue315 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue314));
                  java.lang.StringBuilder recoveredValue316 = ((java.lang.StringBuilder)(recoveredValue313)).append((java.lang.String)(recoveredValue315));
                  java.lang.StringBuilder recoveredValue317 = ((java.lang.StringBuilder)(recoveredValue316)).append((char)((char)(95)));
                  int recoveredValue318 = ((com.spire.presentation.packages.sprhraa)(recoveredValue305)).spr_u203C_;
                  java.lang.String recoveredValue319 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue318));
                  java.lang.StringBuilder recoveredValue320 = ((java.lang.StringBuilder)(recoveredValue317)).append((java.lang.String)(recoveredValue319));
                  java.lang.StringBuilder recoveredValue321 = ((java.lang.StringBuilder)(recoveredValue320)).append((char)((char)(95)));
                  int recoveredValue322 = ((com.spire.presentation.packages.sprhraa)(recoveredValue305)).spr_u2018_;
                  java.lang.String recoveredValue323 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue322));
                  java.lang.StringBuilder recoveredValue324 = ((java.lang.StringBuilder)(recoveredValue321)).append((java.lang.String)(recoveredValue323));
                  java.lang.StringBuilder recoveredValue325 = ((java.lang.StringBuilder)(recoveredValue324)).append((char)((char)(95)));
                  int recoveredValue326 = ((com.spire.presentation.packages.sprhraa)(recoveredValue305)).spr_u2020_;
                  java.lang.String recoveredValue327 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue326));
                  java.lang.StringBuilder recoveredValue328 = ((java.lang.StringBuilder)(recoveredValue325)).append((java.lang.String)(recoveredValue327));
                  java.lang.StringBuilder recoveredValue329 = ((java.lang.StringBuilder)(recoveredValue328)).append((char)((char)(95)));
                  java.lang.String recoveredValue330 = "fE";
                  java.lang.String recoveredValue331 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue330));
                  java.lang.Object[] recoveredValue332 = new java.lang.Object[1];
                  int recoveredValue333 = ((com.spire.presentation.packages.sprhraa)(recoveredValue305)).spr_u2031_;
                  java.lang.Integer recoveredValue334 = java.lang.Integer.valueOf((int)(recoveredValue333));
                  ((java.lang.Object[])(recoveredValue332))[0] = recoveredValue334;
                  java.lang.String recoveredValue335 = java.lang.String.format((java.lang.String)(recoveredValue331), (java.lang.Object[])(recoveredValue332));
                  java.lang.StringBuilder recoveredValue336 = ((java.lang.StringBuilder)(recoveredValue329)).append((java.lang.String)(recoveredValue335));
                  java.lang.String recoveredValue337 = ((java.lang.StringBuilder)(recoveredValue336)).toString();
                  java.lang.String recoveredValue338 = recoveredValue337;
                  com.spire.presentation.packages.sprxqaa recoveredValue339 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue340 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue339)).spr_u203C_;
                  java.lang.Object recoveredValue341 = ((com.spire.presentation.packages.spralq)(recoveredValue340)).get((java.lang.Object)(recoveredValue338));
                  joinrecoveredValue342: {
            if (recoveredValue341 != null) {
                     
                     break joinrecoveredValue342;
                  } else {
                     com.spire.presentation.packages.sprxqaa recoveredValue344 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                     com.spire.presentation.packages.spralq recoveredValue345 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue344)).spr_u203C_;
                     java.lang.Object recoveredValue346 = ((com.spire.presentation.packages.spralq)(recoveredValue345)).put((java.lang.Object)(recoveredValue338), (java.lang.Object)(recoveredValue305));
                     
                     break joinrecoveredValue342;
                  }
                  }
                  return (java.lang.String)(recoveredValue338);
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprgeja recoveredValue348 = (com.spire.presentation.packages.sprgeja)(recoveredValue16);
            looprecoveredValue349: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprgeja recoveredValue350 = (com.spire.presentation.packages.sprgeja)(recoveredValue348);
                  recoveredValue348 = recoveredValue350;
                  continue looprecoveredValue349;
               } else {
                  float recoveredValue351 = ((com.spire.presentation.packages.sprgeja)(recoveredValue348)).spr_u2580__u2509_();
                  float recoveredValue352 = recoveredValue351;
                  float recoveredValue353 = ((com.spire.presentation.packages.sprgeja)(recoveredValue348)).spr_u250E__u250A_();
                  float recoveredValue354 = recoveredValue353;
                  com.spire.presentation.packages.sprdrja recoveredValue355 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
                  if (recoveredValue355 == null) {
                     float recoveredValue356 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                     float recoveredValue357 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                     float recoveredValue358 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue356), (float)(recoveredValue357), (float)(recoveredValue35));
                     float recoveredValue359 = recoveredValue358;
                     float recoveredValue360 = (recoveredValue14 + recoveredValue359);
                     float recoveredValue361 = recoveredValue360;
                     float recoveredValue362 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                     float recoveredValue363 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                     float recoveredValue364 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue362), (float)(recoveredValue363), (float)(recoveredValue35));
                     float recoveredValue365 = recoveredValue364;
                     int recoveredValue366 = (recoveredValue364 > recoveredValue359 ? 1 : recoveredValue364 == recoveredValue359 ? 0 : -1);
                     float recoveredValue371;
                     joinrecoveredValue367: {
               if (recoveredValue366 <= 0) {
                        recoveredValue371 = (float)(recoveredValue359);
                        break joinrecoveredValue367;
                     } else {
                        float recoveredValue369 = recoveredValue365;
                        recoveredValue371 = (float)(recoveredValue369);
                        break joinrecoveredValue367;
                     }
                     }
                     float recoveredValue372 = (recoveredValue361 + recoveredValue365);
                     float recoveredValue373 = recoveredValue372;
                     float recoveredValue374 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                     float recoveredValue375 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                     float recoveredValue376 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue374), (float)(recoveredValue375), (float)(recoveredValue35));
                     float recoveredValue377 = recoveredValue376;
                     float recoveredValue378 = (recoveredValue373 + recoveredValue377);
                     float recoveredValue379 = recoveredValue378;
                     int recoveredValue380 = (recoveredValue377 > recoveredValue371 ? 1 : recoveredValue377 == recoveredValue371 ? 0 : -1);
                     float recoveredValue385;
                     joinrecoveredValue381: {
               if (recoveredValue380 <= 0) {
                        recoveredValue385 = (float)(recoveredValue371);
                        break joinrecoveredValue381;
                     } else {
                        float recoveredValue383 = recoveredValue377;
                        recoveredValue385 = (float)(recoveredValue383);
                        break joinrecoveredValue381;
                     }
                     }
                     float recoveredValue386 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                     float recoveredValue387 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                     float recoveredValue388 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue386), (float)(recoveredValue387), (float)(recoveredValue35));
                     float recoveredValue389 = recoveredValue388;
                     float recoveredValue390 = (recoveredValue379 + recoveredValue389);
                     float recoveredValue391 = recoveredValue390;
                     int recoveredValue392 = (recoveredValue389 > recoveredValue385 ? 1 : recoveredValue389 == recoveredValue385 ? 0 : -1);
                     float recoveredValue397;
                     joinrecoveredValue393: {
               if (recoveredValue392 <= 0) {
                        recoveredValue397 = (float)(recoveredValue385);
                        break joinrecoveredValue393;
                     } else {
                        float recoveredValue395 = recoveredValue389;
                        recoveredValue397 = (float)(recoveredValue395);
                        break joinrecoveredValue393;
                     }
                     }
                     int recoveredValue398 = 4;
                     com.spire.presentation.packages.sprhraa recoveredValue414 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue352)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue354)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue397)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue391 / ((float)(recoveredValue398)))))) + 0.5D))))), (int)(recoveredValue32));
                     com.spire.presentation.packages.sprhraa recoveredValue415 = recoveredValue414;
                     java.lang.StringBuilder recoveredValue417 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue418 = "C\u001bn";
                     java.lang.String recoveredValue419 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue418));
                     java.lang.StringBuilder recoveredValue420 = ((java.lang.StringBuilder)(recoveredValue417)).insert((int)(0), (java.lang.String)(recoveredValue419));
                     java.lang.String recoveredValue421 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                     java.lang.StringBuilder recoveredValue422 = ((java.lang.StringBuilder)(recoveredValue420)).append((java.lang.String)(recoveredValue421));
                     java.lang.StringBuilder recoveredValue423 = ((java.lang.StringBuilder)(recoveredValue422)).append((char)((char)(95)));
                     int recoveredValue424 = ((com.spire.presentation.packages.sprhraa)(recoveredValue415)).spr_u2026_;
                     java.lang.String recoveredValue425 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue424));
                     java.lang.StringBuilder recoveredValue426 = ((java.lang.StringBuilder)(recoveredValue423)).append((java.lang.String)(recoveredValue425));
                     java.lang.StringBuilder recoveredValue427 = ((java.lang.StringBuilder)(recoveredValue426)).append((char)((char)(95)));
                     int recoveredValue428 = ((com.spire.presentation.packages.sprhraa)(recoveredValue415)).spr_u203C_;
                     java.lang.String recoveredValue429 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue428));
                     java.lang.StringBuilder recoveredValue430 = ((java.lang.StringBuilder)(recoveredValue427)).append((java.lang.String)(recoveredValue429));
                     java.lang.StringBuilder recoveredValue431 = ((java.lang.StringBuilder)(recoveredValue430)).append((char)((char)(95)));
                     int recoveredValue432 = ((com.spire.presentation.packages.sprhraa)(recoveredValue415)).spr_u2018_;
                     java.lang.String recoveredValue433 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue432));
                     java.lang.StringBuilder recoveredValue434 = ((java.lang.StringBuilder)(recoveredValue431)).append((java.lang.String)(recoveredValue433));
                     java.lang.StringBuilder recoveredValue435 = ((java.lang.StringBuilder)(recoveredValue434)).append((char)((char)(95)));
                     int recoveredValue436 = ((com.spire.presentation.packages.sprhraa)(recoveredValue415)).spr_u2020_;
                     java.lang.String recoveredValue437 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue436));
                     java.lang.StringBuilder recoveredValue438 = ((java.lang.StringBuilder)(recoveredValue435)).append((java.lang.String)(recoveredValue437));
                     java.lang.StringBuilder recoveredValue439 = ((java.lang.StringBuilder)(recoveredValue438)).append((char)((char)(95)));
                     java.lang.String recoveredValue440 = "fE";
                     java.lang.String recoveredValue441 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue440));
                     java.lang.Object[] recoveredValue442 = new java.lang.Object[1];
                     int recoveredValue443 = ((com.spire.presentation.packages.sprhraa)(recoveredValue415)).spr_u2031_;
                     java.lang.Integer recoveredValue444 = java.lang.Integer.valueOf((int)(recoveredValue443));
                     ((java.lang.Object[])(recoveredValue442))[0] = recoveredValue444;
                     java.lang.String recoveredValue445 = java.lang.String.format((java.lang.String)(recoveredValue441), (java.lang.Object[])(recoveredValue442));
                     java.lang.StringBuilder recoveredValue446 = ((java.lang.StringBuilder)(recoveredValue439)).append((java.lang.String)(recoveredValue445));
                     java.lang.String recoveredValue447 = ((java.lang.StringBuilder)(recoveredValue446)).toString();
                     java.lang.String recoveredValue448 = recoveredValue447;
                     com.spire.presentation.packages.sprxqaa recoveredValue449 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                     com.spire.presentation.packages.spralq recoveredValue450 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue449)).spr_u203C_;
                     java.lang.Object recoveredValue451 = ((com.spire.presentation.packages.spralq)(recoveredValue450)).get((java.lang.Object)(recoveredValue448));
                     joinrecoveredValue452: {
               if (recoveredValue451 != null) {
                        
                        break joinrecoveredValue452;
                     } else {
                        com.spire.presentation.packages.sprxqaa recoveredValue454 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue455 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue454)).spr_u203C_;
                        java.lang.Object recoveredValue456 = ((com.spire.presentation.packages.spralq)(recoveredValue455)).put((java.lang.Object)(recoveredValue448), (java.lang.Object)(recoveredValue415));
                        
                        break joinrecoveredValue452;
                     }
                     }
                     return (java.lang.String)(recoveredValue448);
                  } else {
                     com.spire.presentation.packages.sprdrja recoveredValue458 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
                     int recoveredValue459 = ((com.spire.presentation.packages.sprdrja)(recoveredValue458)).spr_u2528__u2519_();
                     if (recoveredValue459 >= 3) {
                        com.spire.presentation.packages.sprdrja recoveredValue460 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
                        com.spire.presentation.packages.sprsuja[] recoveredValue461 = ((com.spire.presentation.packages.sprdrja)(recoveredValue460)).spr_u258D__u2515_();
                        com.spire.presentation.packages.sprsuja[] recoveredValue462 = recoveredValue461;
                        float recoveredValue463 = 0.0F;
                        int recoveredValue464 = 0;
                        float recoveredValue465 = (float)(recoveredValue463);
                        float recoveredValue466 = (float)(recoveredValue14);
                        int recoveredValue467 = (int)(recoveredValue464);
                        int recoveredValue468 = (int)(0);
                        looprecoveredValue469: while (true) {
                           int recoveredValue470 = recoveredValue462.length;
                           if (recoveredValue468 >= recoveredValue470) {
                              int recoveredValue471 = recoveredValue462.length;
                              int recoveredValue472 = recoveredValue471;
                              com.spire.presentation.packages.sprhraa recoveredValue488 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue352)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue354)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue465)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue466 / ((float)(recoveredValue472)))))) + 0.5D))))), (int)(recoveredValue32));
                              com.spire.presentation.packages.sprhraa recoveredValue489 = recoveredValue488;
                              java.lang.StringBuilder recoveredValue491 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue492 = "C\u001bn";
                              java.lang.String recoveredValue493 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue492));
                              java.lang.StringBuilder recoveredValue494 = ((java.lang.StringBuilder)(recoveredValue491)).insert((int)(0), (java.lang.String)(recoveredValue493));
                              java.lang.String recoveredValue495 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                              java.lang.StringBuilder recoveredValue496 = ((java.lang.StringBuilder)(recoveredValue494)).append((java.lang.String)(recoveredValue495));
                              java.lang.StringBuilder recoveredValue497 = ((java.lang.StringBuilder)(recoveredValue496)).append((char)((char)(95)));
                              int recoveredValue498 = ((com.spire.presentation.packages.sprhraa)(recoveredValue489)).spr_u2026_;
                              java.lang.String recoveredValue499 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue498));
                              java.lang.StringBuilder recoveredValue500 = ((java.lang.StringBuilder)(recoveredValue497)).append((java.lang.String)(recoveredValue499));
                              java.lang.StringBuilder recoveredValue501 = ((java.lang.StringBuilder)(recoveredValue500)).append((char)((char)(95)));
                              int recoveredValue502 = ((com.spire.presentation.packages.sprhraa)(recoveredValue489)).spr_u203C_;
                              java.lang.String recoveredValue503 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue502));
                              java.lang.StringBuilder recoveredValue504 = ((java.lang.StringBuilder)(recoveredValue501)).append((java.lang.String)(recoveredValue503));
                              java.lang.StringBuilder recoveredValue505 = ((java.lang.StringBuilder)(recoveredValue504)).append((char)((char)(95)));
                              int recoveredValue506 = ((com.spire.presentation.packages.sprhraa)(recoveredValue489)).spr_u2018_;
                              java.lang.String recoveredValue507 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue506));
                              java.lang.StringBuilder recoveredValue508 = ((java.lang.StringBuilder)(recoveredValue505)).append((java.lang.String)(recoveredValue507));
                              java.lang.StringBuilder recoveredValue509 = ((java.lang.StringBuilder)(recoveredValue508)).append((char)((char)(95)));
                              int recoveredValue510 = ((com.spire.presentation.packages.sprhraa)(recoveredValue489)).spr_u2020_;
                              java.lang.String recoveredValue511 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue510));
                              java.lang.StringBuilder recoveredValue512 = ((java.lang.StringBuilder)(recoveredValue509)).append((java.lang.String)(recoveredValue511));
                              java.lang.StringBuilder recoveredValue513 = ((java.lang.StringBuilder)(recoveredValue512)).append((char)((char)(95)));
                              java.lang.String recoveredValue514 = "fE";
                              java.lang.String recoveredValue515 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue514));
                              java.lang.Object[] recoveredValue516 = new java.lang.Object[1];
                              int recoveredValue517 = ((com.spire.presentation.packages.sprhraa)(recoveredValue489)).spr_u2031_;
                              java.lang.Integer recoveredValue518 = java.lang.Integer.valueOf((int)(recoveredValue517));
                              ((java.lang.Object[])(recoveredValue516))[0] = recoveredValue518;
                              java.lang.String recoveredValue519 = java.lang.String.format((java.lang.String)(recoveredValue515), (java.lang.Object[])(recoveredValue516));
                              java.lang.StringBuilder recoveredValue520 = ((java.lang.StringBuilder)(recoveredValue513)).append((java.lang.String)(recoveredValue519));
                              java.lang.String recoveredValue521 = ((java.lang.StringBuilder)(recoveredValue520)).toString();
                              java.lang.String recoveredValue522 = recoveredValue521;
                              com.spire.presentation.packages.sprxqaa recoveredValue523 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                              com.spire.presentation.packages.spralq recoveredValue524 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue523)).spr_u203C_;
                              java.lang.Object recoveredValue525 = ((com.spire.presentation.packages.spralq)(recoveredValue524)).get((java.lang.Object)(recoveredValue522));
                              joinrecoveredValue526: {
                        if (recoveredValue525 != null) {
                                 
                                 break joinrecoveredValue526;
                              } else {
                                 com.spire.presentation.packages.sprxqaa recoveredValue528 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                                 com.spire.presentation.packages.spralq recoveredValue529 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue528)).spr_u203C_;
                                 java.lang.Object recoveredValue530 = ((com.spire.presentation.packages.spralq)(recoveredValue529)).put((java.lang.Object)(recoveredValue522), (java.lang.Object)(recoveredValue489));
                                 
                                 break joinrecoveredValue526;
                              }
                              }
                              return (java.lang.String)(recoveredValue522);
                           } else {
                              com.spire.presentation.packages.sprsuja recoveredValue532 = recoveredValue462[recoveredValue467];
                              float recoveredValue533 = ((com.spire.presentation.packages.sprsuja)(recoveredValue532)).spr_u2546__uFEFF__u2014_();
                              com.spire.presentation.packages.sprsuja recoveredValue534 = recoveredValue462[recoveredValue467];
                              float recoveredValue535 = ((com.spire.presentation.packages.sprsuja)(recoveredValue534)).spr_u3181_();
                              float recoveredValue536 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue533), (float)(recoveredValue535), (float)(recoveredValue35));
                              float recoveredValue537 = recoveredValue536;
                              int recoveredValue538 = (recoveredValue536 > recoveredValue465 ? 1 : recoveredValue536 == recoveredValue465 ? 0 : -1);
                              float recoveredValue543;
                              joinrecoveredValue539: {
                        if (recoveredValue538 <= 0) {
                                 recoveredValue543 = (float)(recoveredValue465);
                                 break joinrecoveredValue539;
                              } else {
                                 float recoveredValue541 = recoveredValue537;
                                 recoveredValue543 = (float)(recoveredValue541);
                                 break joinrecoveredValue539;
                              }
                              }
                              int recoveredValue544 = recoveredValue467 + (1);
                              float recoveredValue545 = (recoveredValue466 + recoveredValue537);
                              float recoveredValue546 = recoveredValue545;
                              float recoveredValue547 = (float)(recoveredValue543);
                              float recoveredValue548 = (float)(recoveredValue546);
                              int recoveredValue549 = (int)(recoveredValue544);
                              int recoveredValue550 = (int)(recoveredValue544);
                              recoveredValue465 = recoveredValue547;
                              recoveredValue466 = recoveredValue548;
                              recoveredValue467 = recoveredValue549;
                              recoveredValue468 = recoveredValue550;
                              continue looprecoveredValue469;
                           }
                        }
                     } else {
                        float recoveredValue551 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                        float recoveredValue552 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                        float recoveredValue553 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue551), (float)(recoveredValue552), (float)(recoveredValue35));
                        float recoveredValue554 = recoveredValue553;
                        float recoveredValue555 = (recoveredValue14 + recoveredValue554);
                        float recoveredValue556 = recoveredValue555;
                        float recoveredValue557 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                        float recoveredValue558 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                        float recoveredValue559 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue557), (float)(recoveredValue558), (float)(recoveredValue35));
                        float recoveredValue560 = recoveredValue559;
                        int recoveredValue561 = (recoveredValue559 > recoveredValue554 ? 1 : recoveredValue559 == recoveredValue554 ? 0 : -1);
                        float recoveredValue566;
                        joinrecoveredValue562: {
                  if (recoveredValue561 <= 0) {
                           recoveredValue566 = (float)(recoveredValue554);
                           break joinrecoveredValue562;
                        } else {
                           float recoveredValue564 = recoveredValue560;
                           recoveredValue566 = (float)(recoveredValue564);
                           break joinrecoveredValue562;
                        }
                        }
                        float recoveredValue567 = (recoveredValue556 + recoveredValue560);
                        float recoveredValue568 = recoveredValue567;
                        float recoveredValue569 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                        float recoveredValue570 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                        float recoveredValue571 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue569), (float)(recoveredValue570), (float)(recoveredValue35));
                        float recoveredValue572 = recoveredValue571;
                        float recoveredValue573 = (recoveredValue568 + recoveredValue572);
                        float recoveredValue574 = recoveredValue573;
                        int recoveredValue575 = (recoveredValue572 > recoveredValue566 ? 1 : recoveredValue572 == recoveredValue566 ? 0 : -1);
                        float recoveredValue580;
                        joinrecoveredValue576: {
                  if (recoveredValue575 <= 0) {
                           recoveredValue580 = (float)(recoveredValue566);
                           break joinrecoveredValue576;
                        } else {
                           float recoveredValue578 = recoveredValue572;
                           recoveredValue580 = (float)(recoveredValue578);
                           break joinrecoveredValue576;
                        }
                        }
                        float recoveredValue581 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                        float recoveredValue582 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                        float recoveredValue583 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue352), (float)(recoveredValue354), (float)(recoveredValue581), (float)(recoveredValue582), (float)(recoveredValue35));
                        float recoveredValue584 = recoveredValue583;
                        float recoveredValue585 = (recoveredValue574 + recoveredValue584);
                        float recoveredValue586 = recoveredValue585;
                        int recoveredValue587 = (recoveredValue584 > recoveredValue580 ? 1 : recoveredValue584 == recoveredValue580 ? 0 : -1);
                        float recoveredValue592;
                        joinrecoveredValue588: {
                  if (recoveredValue587 <= 0) {
                           recoveredValue592 = (float)(recoveredValue580);
                           break joinrecoveredValue588;
                        } else {
                           float recoveredValue590 = recoveredValue584;
                           recoveredValue592 = (float)(recoveredValue590);
                           break joinrecoveredValue588;
                        }
                        }
                        int recoveredValue593 = 4;
                        com.spire.presentation.packages.sprhraa recoveredValue609 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue352)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue354)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue592)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue586 / ((float)(recoveredValue593)))))) + 0.5D))))), (int)(recoveredValue32));
                        com.spire.presentation.packages.sprhraa recoveredValue610 = recoveredValue609;
                        java.lang.StringBuilder recoveredValue612 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue613 = "C\u001bn";
                        java.lang.String recoveredValue614 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue613));
                        java.lang.StringBuilder recoveredValue615 = ((java.lang.StringBuilder)(recoveredValue612)).insert((int)(0), (java.lang.String)(recoveredValue614));
                        java.lang.String recoveredValue616 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                        java.lang.StringBuilder recoveredValue617 = ((java.lang.StringBuilder)(recoveredValue615)).append((java.lang.String)(recoveredValue616));
                        java.lang.StringBuilder recoveredValue618 = ((java.lang.StringBuilder)(recoveredValue617)).append((char)((char)(95)));
                        int recoveredValue619 = ((com.spire.presentation.packages.sprhraa)(recoveredValue610)).spr_u2026_;
                        java.lang.String recoveredValue620 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue619));
                        java.lang.StringBuilder recoveredValue621 = ((java.lang.StringBuilder)(recoveredValue618)).append((java.lang.String)(recoveredValue620));
                        java.lang.StringBuilder recoveredValue622 = ((java.lang.StringBuilder)(recoveredValue621)).append((char)((char)(95)));
                        int recoveredValue623 = ((com.spire.presentation.packages.sprhraa)(recoveredValue610)).spr_u203C_;
                        java.lang.String recoveredValue624 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue623));
                        java.lang.StringBuilder recoveredValue625 = ((java.lang.StringBuilder)(recoveredValue622)).append((java.lang.String)(recoveredValue624));
                        java.lang.StringBuilder recoveredValue626 = ((java.lang.StringBuilder)(recoveredValue625)).append((char)((char)(95)));
                        int recoveredValue627 = ((com.spire.presentation.packages.sprhraa)(recoveredValue610)).spr_u2018_;
                        java.lang.String recoveredValue628 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue627));
                        java.lang.StringBuilder recoveredValue629 = ((java.lang.StringBuilder)(recoveredValue626)).append((java.lang.String)(recoveredValue628));
                        java.lang.StringBuilder recoveredValue630 = ((java.lang.StringBuilder)(recoveredValue629)).append((char)((char)(95)));
                        int recoveredValue631 = ((com.spire.presentation.packages.sprhraa)(recoveredValue610)).spr_u2020_;
                        java.lang.String recoveredValue632 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue631));
                        java.lang.StringBuilder recoveredValue633 = ((java.lang.StringBuilder)(recoveredValue630)).append((java.lang.String)(recoveredValue632));
                        java.lang.StringBuilder recoveredValue634 = ((java.lang.StringBuilder)(recoveredValue633)).append((char)((char)(95)));
                        java.lang.String recoveredValue635 = "fE";
                        java.lang.String recoveredValue636 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue635));
                        java.lang.Object[] recoveredValue637 = new java.lang.Object[1];
                        int recoveredValue638 = ((com.spire.presentation.packages.sprhraa)(recoveredValue610)).spr_u2031_;
                        java.lang.Integer recoveredValue639 = java.lang.Integer.valueOf((int)(recoveredValue638));
                        ((java.lang.Object[])(recoveredValue637))[0] = recoveredValue639;
                        java.lang.String recoveredValue640 = java.lang.String.format((java.lang.String)(recoveredValue636), (java.lang.Object[])(recoveredValue637));
                        java.lang.StringBuilder recoveredValue641 = ((java.lang.StringBuilder)(recoveredValue634)).append((java.lang.String)(recoveredValue640));
                        java.lang.String recoveredValue642 = ((java.lang.StringBuilder)(recoveredValue641)).toString();
                        java.lang.String recoveredValue643 = recoveredValue642;
                        com.spire.presentation.packages.sprxqaa recoveredValue644 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue645 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue644)).spr_u203C_;
                        java.lang.Object recoveredValue646 = ((com.spire.presentation.packages.spralq)(recoveredValue645)).get((java.lang.Object)(recoveredValue643));
                        joinrecoveredValue647: {
                  if (recoveredValue646 != null) {
                           
                           break joinrecoveredValue647;
                        } else {
                           com.spire.presentation.packages.sprxqaa recoveredValue649 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                           com.spire.presentation.packages.spralq recoveredValue650 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue649)).spr_u203C_;
                           java.lang.Object recoveredValue651 = ((com.spire.presentation.packages.spralq)(recoveredValue650)).put((java.lang.Object)(recoveredValue643), (java.lang.Object)(recoveredValue610));
                           
                           break joinrecoveredValue647;
                        }
                        }
                        return (java.lang.String)(recoveredValue643);
                     }
                  }
               }
            }
            }
            case 3: {
            float recoveredValue653 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
            float recoveredValue654 = recoveredValue653;
            float recoveredValue655 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
            float recoveredValue656 = recoveredValue655;
            com.spire.presentation.packages.sprdrja recoveredValue657 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
            if (recoveredValue657 == null) {
               float recoveredValue658 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue659 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue660 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue658), (float)(recoveredValue659), (float)(recoveredValue35));
               float recoveredValue661 = recoveredValue660;
               float recoveredValue662 = (recoveredValue14 + recoveredValue661);
               float recoveredValue663 = recoveredValue662;
               float recoveredValue664 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue665 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue666 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue664), (float)(recoveredValue665), (float)(recoveredValue35));
               float recoveredValue667 = recoveredValue666;
               int recoveredValue668 = (recoveredValue666 > recoveredValue661 ? 1 : recoveredValue666 == recoveredValue661 ? 0 : -1);
               float recoveredValue673;
               joinrecoveredValue669: {
         if (recoveredValue668 <= 0) {
                  recoveredValue673 = (float)(recoveredValue661);
                  break joinrecoveredValue669;
               } else {
                  float recoveredValue671 = recoveredValue667;
                  recoveredValue673 = (float)(recoveredValue671);
                  break joinrecoveredValue669;
               }
               }
               float recoveredValue674 = (recoveredValue663 + recoveredValue667);
               float recoveredValue675 = recoveredValue674;
               float recoveredValue676 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue677 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue678 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue676), (float)(recoveredValue677), (float)(recoveredValue35));
               float recoveredValue679 = recoveredValue678;
               float recoveredValue680 = (recoveredValue675 + recoveredValue679);
               float recoveredValue681 = recoveredValue680;
               int recoveredValue682 = (recoveredValue679 > recoveredValue673 ? 1 : recoveredValue679 == recoveredValue673 ? 0 : -1);
               float recoveredValue687;
               joinrecoveredValue683: {
         if (recoveredValue682 <= 0) {
                  recoveredValue687 = (float)(recoveredValue673);
                  break joinrecoveredValue683;
               } else {
                  float recoveredValue685 = recoveredValue679;
                  recoveredValue687 = (float)(recoveredValue685);
                  break joinrecoveredValue683;
               }
               }
               float recoveredValue688 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue689 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue690 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue688), (float)(recoveredValue689), (float)(recoveredValue35));
               float recoveredValue691 = recoveredValue690;
               float recoveredValue692 = (recoveredValue681 + recoveredValue691);
               float recoveredValue693 = recoveredValue692;
               int recoveredValue694 = (recoveredValue691 > recoveredValue687 ? 1 : recoveredValue691 == recoveredValue687 ? 0 : -1);
               float recoveredValue699;
               joinrecoveredValue695: {
         if (recoveredValue694 <= 0) {
                  recoveredValue699 = (float)(recoveredValue687);
                  break joinrecoveredValue695;
               } else {
                  float recoveredValue697 = recoveredValue691;
                  recoveredValue699 = (float)(recoveredValue697);
                  break joinrecoveredValue695;
               }
               }
               int recoveredValue700 = 4;
               com.spire.presentation.packages.sprhraa recoveredValue716 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue654)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue656)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue699)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue693 / ((float)(recoveredValue700)))))) + 0.5D))))), (int)(recoveredValue32));
               com.spire.presentation.packages.sprhraa recoveredValue717 = recoveredValue716;
               java.lang.StringBuilder recoveredValue719 = new java.lang.StringBuilder();
               java.lang.String recoveredValue720 = "C\u001bn";
               java.lang.String recoveredValue721 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue720));
               java.lang.StringBuilder recoveredValue722 = ((java.lang.StringBuilder)(recoveredValue719)).insert((int)(0), (java.lang.String)(recoveredValue721));
               java.lang.String recoveredValue723 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
               java.lang.StringBuilder recoveredValue724 = ((java.lang.StringBuilder)(recoveredValue722)).append((java.lang.String)(recoveredValue723));
               java.lang.StringBuilder recoveredValue725 = ((java.lang.StringBuilder)(recoveredValue724)).append((char)((char)(95)));
               int recoveredValue726 = ((com.spire.presentation.packages.sprhraa)(recoveredValue717)).spr_u2026_;
               java.lang.String recoveredValue727 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue726));
               java.lang.StringBuilder recoveredValue728 = ((java.lang.StringBuilder)(recoveredValue725)).append((java.lang.String)(recoveredValue727));
               java.lang.StringBuilder recoveredValue729 = ((java.lang.StringBuilder)(recoveredValue728)).append((char)((char)(95)));
               int recoveredValue730 = ((com.spire.presentation.packages.sprhraa)(recoveredValue717)).spr_u203C_;
               java.lang.String recoveredValue731 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue730));
               java.lang.StringBuilder recoveredValue732 = ((java.lang.StringBuilder)(recoveredValue729)).append((java.lang.String)(recoveredValue731));
               java.lang.StringBuilder recoveredValue733 = ((java.lang.StringBuilder)(recoveredValue732)).append((char)((char)(95)));
               int recoveredValue734 = ((com.spire.presentation.packages.sprhraa)(recoveredValue717)).spr_u2018_;
               java.lang.String recoveredValue735 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue734));
               java.lang.StringBuilder recoveredValue736 = ((java.lang.StringBuilder)(recoveredValue733)).append((java.lang.String)(recoveredValue735));
               java.lang.StringBuilder recoveredValue737 = ((java.lang.StringBuilder)(recoveredValue736)).append((char)((char)(95)));
               int recoveredValue738 = ((com.spire.presentation.packages.sprhraa)(recoveredValue717)).spr_u2020_;
               java.lang.String recoveredValue739 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue738));
               java.lang.StringBuilder recoveredValue740 = ((java.lang.StringBuilder)(recoveredValue737)).append((java.lang.String)(recoveredValue739));
               java.lang.StringBuilder recoveredValue741 = ((java.lang.StringBuilder)(recoveredValue740)).append((char)((char)(95)));
               java.lang.String recoveredValue742 = "fE";
               java.lang.String recoveredValue743 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue742));
               java.lang.Object[] recoveredValue744 = new java.lang.Object[1];
               int recoveredValue745 = ((com.spire.presentation.packages.sprhraa)(recoveredValue717)).spr_u2031_;
               java.lang.Integer recoveredValue746 = java.lang.Integer.valueOf((int)(recoveredValue745));
               ((java.lang.Object[])(recoveredValue744))[0] = recoveredValue746;
               java.lang.String recoveredValue747 = java.lang.String.format((java.lang.String)(recoveredValue743), (java.lang.Object[])(recoveredValue744));
               java.lang.StringBuilder recoveredValue748 = ((java.lang.StringBuilder)(recoveredValue741)).append((java.lang.String)(recoveredValue747));
               java.lang.String recoveredValue749 = ((java.lang.StringBuilder)(recoveredValue748)).toString();
               java.lang.String recoveredValue750 = recoveredValue749;
               com.spire.presentation.packages.sprxqaa recoveredValue751 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue752 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue751)).spr_u203C_;
               java.lang.Object recoveredValue753 = ((com.spire.presentation.packages.spralq)(recoveredValue752)).get((java.lang.Object)(recoveredValue750));
               joinrecoveredValue754: {
         if (recoveredValue753 != null) {
                  
                  break joinrecoveredValue754;
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue756 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue757 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue756)).spr_u203C_;
                  java.lang.Object recoveredValue758 = ((com.spire.presentation.packages.spralq)(recoveredValue757)).put((java.lang.Object)(recoveredValue750), (java.lang.Object)(recoveredValue717));
                  
                  break joinrecoveredValue754;
               }
               }
               return (java.lang.String)(recoveredValue750);
            } else {
               com.spire.presentation.packages.sprdrja recoveredValue760 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
               int recoveredValue761 = ((com.spire.presentation.packages.sprdrja)(recoveredValue760)).spr_u2528__u2519_();
               if (recoveredValue761 >= 3) {
                  com.spire.presentation.packages.sprdrja recoveredValue762 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue763 = ((com.spire.presentation.packages.sprdrja)(recoveredValue762)).spr_u258D__u2515_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue764 = recoveredValue763;
                  float recoveredValue765 = 0.0F;
                  int recoveredValue766 = 0;
                  float recoveredValue767 = (float)(recoveredValue765);
                  float recoveredValue768 = (float)(recoveredValue14);
                  int recoveredValue769 = (int)(recoveredValue766);
                  int recoveredValue770 = (int)(0);
                  looprecoveredValue771: while (true) {
                     int recoveredValue772 = recoveredValue764.length;
                     if (recoveredValue770 >= recoveredValue772) {
                        int recoveredValue773 = recoveredValue764.length;
                        int recoveredValue774 = recoveredValue773;
                        com.spire.presentation.packages.sprhraa recoveredValue790 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue654)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue656)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue767)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue768 / ((float)(recoveredValue774)))))) + 0.5D))))), (int)(recoveredValue32));
                        com.spire.presentation.packages.sprhraa recoveredValue791 = recoveredValue790;
                        java.lang.StringBuilder recoveredValue793 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue794 = "C\u001bn";
                        java.lang.String recoveredValue795 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue794));
                        java.lang.StringBuilder recoveredValue796 = ((java.lang.StringBuilder)(recoveredValue793)).insert((int)(0), (java.lang.String)(recoveredValue795));
                        java.lang.String recoveredValue797 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                        java.lang.StringBuilder recoveredValue798 = ((java.lang.StringBuilder)(recoveredValue796)).append((java.lang.String)(recoveredValue797));
                        java.lang.StringBuilder recoveredValue799 = ((java.lang.StringBuilder)(recoveredValue798)).append((char)((char)(95)));
                        int recoveredValue800 = ((com.spire.presentation.packages.sprhraa)(recoveredValue791)).spr_u2026_;
                        java.lang.String recoveredValue801 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue800));
                        java.lang.StringBuilder recoveredValue802 = ((java.lang.StringBuilder)(recoveredValue799)).append((java.lang.String)(recoveredValue801));
                        java.lang.StringBuilder recoveredValue803 = ((java.lang.StringBuilder)(recoveredValue802)).append((char)((char)(95)));
                        int recoveredValue804 = ((com.spire.presentation.packages.sprhraa)(recoveredValue791)).spr_u203C_;
                        java.lang.String recoveredValue805 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue804));
                        java.lang.StringBuilder recoveredValue806 = ((java.lang.StringBuilder)(recoveredValue803)).append((java.lang.String)(recoveredValue805));
                        java.lang.StringBuilder recoveredValue807 = ((java.lang.StringBuilder)(recoveredValue806)).append((char)((char)(95)));
                        int recoveredValue808 = ((com.spire.presentation.packages.sprhraa)(recoveredValue791)).spr_u2018_;
                        java.lang.String recoveredValue809 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue808));
                        java.lang.StringBuilder recoveredValue810 = ((java.lang.StringBuilder)(recoveredValue807)).append((java.lang.String)(recoveredValue809));
                        java.lang.StringBuilder recoveredValue811 = ((java.lang.StringBuilder)(recoveredValue810)).append((char)((char)(95)));
                        int recoveredValue812 = ((com.spire.presentation.packages.sprhraa)(recoveredValue791)).spr_u2020_;
                        java.lang.String recoveredValue813 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue812));
                        java.lang.StringBuilder recoveredValue814 = ((java.lang.StringBuilder)(recoveredValue811)).append((java.lang.String)(recoveredValue813));
                        java.lang.StringBuilder recoveredValue815 = ((java.lang.StringBuilder)(recoveredValue814)).append((char)((char)(95)));
                        java.lang.String recoveredValue816 = "fE";
                        java.lang.String recoveredValue817 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue816));
                        java.lang.Object[] recoveredValue818 = new java.lang.Object[1];
                        int recoveredValue819 = ((com.spire.presentation.packages.sprhraa)(recoveredValue791)).spr_u2031_;
                        java.lang.Integer recoveredValue820 = java.lang.Integer.valueOf((int)(recoveredValue819));
                        ((java.lang.Object[])(recoveredValue818))[0] = recoveredValue820;
                        java.lang.String recoveredValue821 = java.lang.String.format((java.lang.String)(recoveredValue817), (java.lang.Object[])(recoveredValue818));
                        java.lang.StringBuilder recoveredValue822 = ((java.lang.StringBuilder)(recoveredValue815)).append((java.lang.String)(recoveredValue821));
                        java.lang.String recoveredValue823 = ((java.lang.StringBuilder)(recoveredValue822)).toString();
                        java.lang.String recoveredValue824 = recoveredValue823;
                        com.spire.presentation.packages.sprxqaa recoveredValue825 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue826 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue825)).spr_u203C_;
                        java.lang.Object recoveredValue827 = ((com.spire.presentation.packages.spralq)(recoveredValue826)).get((java.lang.Object)(recoveredValue824));
                        joinrecoveredValue828: {
                  if (recoveredValue827 != null) {
                           
                           break joinrecoveredValue828;
                        } else {
                           com.spire.presentation.packages.sprxqaa recoveredValue830 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                           com.spire.presentation.packages.spralq recoveredValue831 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue830)).spr_u203C_;
                           java.lang.Object recoveredValue832 = ((com.spire.presentation.packages.spralq)(recoveredValue831)).put((java.lang.Object)(recoveredValue824), (java.lang.Object)(recoveredValue791));
                           
                           break joinrecoveredValue828;
                        }
                        }
                        return (java.lang.String)(recoveredValue824);
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue834 = recoveredValue764[recoveredValue769];
                        float recoveredValue835 = ((com.spire.presentation.packages.sprsuja)(recoveredValue834)).spr_u2546__uFEFF__u2014_();
                        com.spire.presentation.packages.sprsuja recoveredValue836 = recoveredValue764[recoveredValue769];
                        float recoveredValue837 = ((com.spire.presentation.packages.sprsuja)(recoveredValue836)).spr_u3181_();
                        float recoveredValue838 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue835), (float)(recoveredValue837), (float)(recoveredValue35));
                        float recoveredValue839 = recoveredValue838;
                        int recoveredValue840 = (recoveredValue838 > recoveredValue767 ? 1 : recoveredValue838 == recoveredValue767 ? 0 : -1);
                        float recoveredValue845;
                        joinrecoveredValue841: {
                  if (recoveredValue840 <= 0) {
                           recoveredValue845 = (float)(recoveredValue767);
                           break joinrecoveredValue841;
                        } else {
                           float recoveredValue843 = recoveredValue839;
                           recoveredValue845 = (float)(recoveredValue843);
                           break joinrecoveredValue841;
                        }
                        }
                        int recoveredValue846 = recoveredValue769 + (1);
                        float recoveredValue847 = (recoveredValue768 + recoveredValue839);
                        float recoveredValue848 = recoveredValue847;
                        float recoveredValue849 = (float)(recoveredValue845);
                        float recoveredValue850 = (float)(recoveredValue848);
                        int recoveredValue851 = (int)(recoveredValue846);
                        int recoveredValue852 = (int)(recoveredValue846);
                        recoveredValue767 = recoveredValue849;
                        recoveredValue768 = recoveredValue850;
                        recoveredValue769 = recoveredValue851;
                        recoveredValue770 = recoveredValue852;
                        continue looprecoveredValue771;
                     }
                  }
               } else {
                  float recoveredValue853 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue854 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue855 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue853), (float)(recoveredValue854), (float)(recoveredValue35));
                  float recoveredValue856 = recoveredValue855;
                  float recoveredValue857 = (recoveredValue14 + recoveredValue856);
                  float recoveredValue858 = recoveredValue857;
                  float recoveredValue859 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue860 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue861 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue859), (float)(recoveredValue860), (float)(recoveredValue35));
                  float recoveredValue862 = recoveredValue861;
                  int recoveredValue863 = (recoveredValue861 > recoveredValue856 ? 1 : recoveredValue861 == recoveredValue856 ? 0 : -1);
                  float recoveredValue868;
                  joinrecoveredValue864: {
            if (recoveredValue863 <= 0) {
                     recoveredValue868 = (float)(recoveredValue856);
                     break joinrecoveredValue864;
                  } else {
                     float recoveredValue866 = recoveredValue862;
                     recoveredValue868 = (float)(recoveredValue866);
                     break joinrecoveredValue864;
                  }
                  }
                  float recoveredValue869 = (recoveredValue858 + recoveredValue862);
                  float recoveredValue870 = recoveredValue869;
                  float recoveredValue871 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue872 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue873 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue871), (float)(recoveredValue872), (float)(recoveredValue35));
                  float recoveredValue874 = recoveredValue873;
                  float recoveredValue875 = (recoveredValue870 + recoveredValue874);
                  float recoveredValue876 = recoveredValue875;
                  int recoveredValue877 = (recoveredValue874 > recoveredValue868 ? 1 : recoveredValue874 == recoveredValue868 ? 0 : -1);
                  float recoveredValue882;
                  joinrecoveredValue878: {
            if (recoveredValue877 <= 0) {
                     recoveredValue882 = (float)(recoveredValue868);
                     break joinrecoveredValue878;
                  } else {
                     float recoveredValue880 = recoveredValue874;
                     recoveredValue882 = (float)(recoveredValue880);
                     break joinrecoveredValue878;
                  }
                  }
                  float recoveredValue883 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue884 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue885 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue654), (float)(recoveredValue656), (float)(recoveredValue883), (float)(recoveredValue884), (float)(recoveredValue35));
                  float recoveredValue886 = recoveredValue885;
                  float recoveredValue887 = (recoveredValue876 + recoveredValue886);
                  float recoveredValue888 = recoveredValue887;
                  int recoveredValue889 = (recoveredValue886 > recoveredValue882 ? 1 : recoveredValue886 == recoveredValue882 ? 0 : -1);
                  float recoveredValue894;
                  joinrecoveredValue890: {
            if (recoveredValue889 <= 0) {
                     recoveredValue894 = (float)(recoveredValue882);
                     break joinrecoveredValue890;
                  } else {
                     float recoveredValue892 = recoveredValue886;
                     recoveredValue894 = (float)(recoveredValue892);
                     break joinrecoveredValue890;
                  }
                  }
                  int recoveredValue895 = 4;
                  com.spire.presentation.packages.sprhraa recoveredValue911 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue654)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue656)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue894)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue888 / ((float)(recoveredValue895)))))) + 0.5D))))), (int)(recoveredValue32));
                  com.spire.presentation.packages.sprhraa recoveredValue912 = recoveredValue911;
                  java.lang.StringBuilder recoveredValue914 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue915 = "C\u001bn";
                  java.lang.String recoveredValue916 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue915));
                  java.lang.StringBuilder recoveredValue917 = ((java.lang.StringBuilder)(recoveredValue914)).insert((int)(0), (java.lang.String)(recoveredValue916));
                  java.lang.String recoveredValue918 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                  java.lang.StringBuilder recoveredValue919 = ((java.lang.StringBuilder)(recoveredValue917)).append((java.lang.String)(recoveredValue918));
                  java.lang.StringBuilder recoveredValue920 = ((java.lang.StringBuilder)(recoveredValue919)).append((char)((char)(95)));
                  int recoveredValue921 = ((com.spire.presentation.packages.sprhraa)(recoveredValue912)).spr_u2026_;
                  java.lang.String recoveredValue922 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue921));
                  java.lang.StringBuilder recoveredValue923 = ((java.lang.StringBuilder)(recoveredValue920)).append((java.lang.String)(recoveredValue922));
                  java.lang.StringBuilder recoveredValue924 = ((java.lang.StringBuilder)(recoveredValue923)).append((char)((char)(95)));
                  int recoveredValue925 = ((com.spire.presentation.packages.sprhraa)(recoveredValue912)).spr_u203C_;
                  java.lang.String recoveredValue926 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue925));
                  java.lang.StringBuilder recoveredValue927 = ((java.lang.StringBuilder)(recoveredValue924)).append((java.lang.String)(recoveredValue926));
                  java.lang.StringBuilder recoveredValue928 = ((java.lang.StringBuilder)(recoveredValue927)).append((char)((char)(95)));
                  int recoveredValue929 = ((com.spire.presentation.packages.sprhraa)(recoveredValue912)).spr_u2018_;
                  java.lang.String recoveredValue930 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue929));
                  java.lang.StringBuilder recoveredValue931 = ((java.lang.StringBuilder)(recoveredValue928)).append((java.lang.String)(recoveredValue930));
                  java.lang.StringBuilder recoveredValue932 = ((java.lang.StringBuilder)(recoveredValue931)).append((char)((char)(95)));
                  int recoveredValue933 = ((com.spire.presentation.packages.sprhraa)(recoveredValue912)).spr_u2020_;
                  java.lang.String recoveredValue934 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue933));
                  java.lang.StringBuilder recoveredValue935 = ((java.lang.StringBuilder)(recoveredValue932)).append((java.lang.String)(recoveredValue934));
                  java.lang.StringBuilder recoveredValue936 = ((java.lang.StringBuilder)(recoveredValue935)).append((char)((char)(95)));
                  java.lang.String recoveredValue937 = "fE";
                  java.lang.String recoveredValue938 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue937));
                  java.lang.Object[] recoveredValue939 = new java.lang.Object[1];
                  int recoveredValue940 = ((com.spire.presentation.packages.sprhraa)(recoveredValue912)).spr_u2031_;
                  java.lang.Integer recoveredValue941 = java.lang.Integer.valueOf((int)(recoveredValue940));
                  ((java.lang.Object[])(recoveredValue939))[0] = recoveredValue941;
                  java.lang.String recoveredValue942 = java.lang.String.format((java.lang.String)(recoveredValue938), (java.lang.Object[])(recoveredValue939));
                  java.lang.StringBuilder recoveredValue943 = ((java.lang.StringBuilder)(recoveredValue936)).append((java.lang.String)(recoveredValue942));
                  java.lang.String recoveredValue944 = ((java.lang.StringBuilder)(recoveredValue943)).toString();
                  java.lang.String recoveredValue945 = recoveredValue944;
                  com.spire.presentation.packages.sprxqaa recoveredValue946 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue947 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue946)).spr_u203C_;
                  java.lang.Object recoveredValue948 = ((com.spire.presentation.packages.spralq)(recoveredValue947)).get((java.lang.Object)(recoveredValue945));
                  joinrecoveredValue949: {
            if (recoveredValue948 != null) {
                     
                     break joinrecoveredValue949;
                  } else {
                     com.spire.presentation.packages.sprxqaa recoveredValue951 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                     com.spire.presentation.packages.spralq recoveredValue952 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue951)).spr_u203C_;
                     java.lang.Object recoveredValue953 = ((com.spire.presentation.packages.spralq)(recoveredValue952)).put((java.lang.Object)(recoveredValue945), (java.lang.Object)(recoveredValue912));
                     
                     break joinrecoveredValue949;
                  }
                  }
                  return (java.lang.String)(recoveredValue945);
               }
            }
            }
            case 4: {
            float recoveredValue955 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
            float recoveredValue956 = recoveredValue955;
            float recoveredValue957 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
            float recoveredValue958 = recoveredValue957;
            com.spire.presentation.packages.sprdrja recoveredValue959 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
            if (recoveredValue959 == null) {
               float recoveredValue960 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue961 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue962 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue960), (float)(recoveredValue961), (float)(recoveredValue35));
               float recoveredValue963 = recoveredValue962;
               float recoveredValue964 = (recoveredValue14 + recoveredValue963);
               float recoveredValue965 = recoveredValue964;
               float recoveredValue966 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue967 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue968 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue966), (float)(recoveredValue967), (float)(recoveredValue35));
               float recoveredValue969 = recoveredValue968;
               int recoveredValue970 = (recoveredValue968 > recoveredValue963 ? 1 : recoveredValue968 == recoveredValue963 ? 0 : -1);
               float recoveredValue975;
               joinrecoveredValue971: {
         if (recoveredValue970 <= 0) {
                  recoveredValue975 = (float)(recoveredValue963);
                  break joinrecoveredValue971;
               } else {
                  float recoveredValue973 = recoveredValue969;
                  recoveredValue975 = (float)(recoveredValue973);
                  break joinrecoveredValue971;
               }
               }
               float recoveredValue976 = (recoveredValue965 + recoveredValue969);
               float recoveredValue977 = recoveredValue976;
               float recoveredValue978 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue979 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue980 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue978), (float)(recoveredValue979), (float)(recoveredValue35));
               float recoveredValue981 = recoveredValue980;
               float recoveredValue982 = (recoveredValue977 + recoveredValue981);
               float recoveredValue983 = recoveredValue982;
               int recoveredValue984 = (recoveredValue981 > recoveredValue975 ? 1 : recoveredValue981 == recoveredValue975 ? 0 : -1);
               float recoveredValue989;
               joinrecoveredValue985: {
         if (recoveredValue984 <= 0) {
                  recoveredValue989 = (float)(recoveredValue975);
                  break joinrecoveredValue985;
               } else {
                  float recoveredValue987 = recoveredValue981;
                  recoveredValue989 = (float)(recoveredValue987);
                  break joinrecoveredValue985;
               }
               }
               float recoveredValue990 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue991 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue992 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue990), (float)(recoveredValue991), (float)(recoveredValue35));
               float recoveredValue993 = recoveredValue992;
               float recoveredValue994 = (recoveredValue983 + recoveredValue993);
               float recoveredValue995 = recoveredValue994;
               int recoveredValue996 = (recoveredValue993 > recoveredValue989 ? 1 : recoveredValue993 == recoveredValue989 ? 0 : -1);
               float recoveredValue1001;
               joinrecoveredValue997: {
         if (recoveredValue996 <= 0) {
                  recoveredValue1001 = (float)(recoveredValue989);
                  break joinrecoveredValue997;
               } else {
                  float recoveredValue999 = recoveredValue993;
                  recoveredValue1001 = (float)(recoveredValue999);
                  break joinrecoveredValue997;
               }
               }
               int recoveredValue1002 = 4;
               com.spire.presentation.packages.sprhraa recoveredValue1018 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue956)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue958)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1001)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue995 / ((float)(recoveredValue1002)))))) + 0.5D))))), (int)(recoveredValue32));
               com.spire.presentation.packages.sprhraa recoveredValue1019 = recoveredValue1018;
               java.lang.StringBuilder recoveredValue1021 = new java.lang.StringBuilder();
               java.lang.String recoveredValue1022 = "C\u001bn";
               java.lang.String recoveredValue1023 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1022));
               java.lang.StringBuilder recoveredValue1024 = ((java.lang.StringBuilder)(recoveredValue1021)).insert((int)(0), (java.lang.String)(recoveredValue1023));
               java.lang.String recoveredValue1025 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
               java.lang.StringBuilder recoveredValue1026 = ((java.lang.StringBuilder)(recoveredValue1024)).append((java.lang.String)(recoveredValue1025));
               java.lang.StringBuilder recoveredValue1027 = ((java.lang.StringBuilder)(recoveredValue1026)).append((char)((char)(95)));
               int recoveredValue1028 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1019)).spr_u2026_;
               java.lang.String recoveredValue1029 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1028));
               java.lang.StringBuilder recoveredValue1030 = ((java.lang.StringBuilder)(recoveredValue1027)).append((java.lang.String)(recoveredValue1029));
               java.lang.StringBuilder recoveredValue1031 = ((java.lang.StringBuilder)(recoveredValue1030)).append((char)((char)(95)));
               int recoveredValue1032 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1019)).spr_u203C_;
               java.lang.String recoveredValue1033 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1032));
               java.lang.StringBuilder recoveredValue1034 = ((java.lang.StringBuilder)(recoveredValue1031)).append((java.lang.String)(recoveredValue1033));
               java.lang.StringBuilder recoveredValue1035 = ((java.lang.StringBuilder)(recoveredValue1034)).append((char)((char)(95)));
               int recoveredValue1036 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1019)).spr_u2018_;
               java.lang.String recoveredValue1037 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1036));
               java.lang.StringBuilder recoveredValue1038 = ((java.lang.StringBuilder)(recoveredValue1035)).append((java.lang.String)(recoveredValue1037));
               java.lang.StringBuilder recoveredValue1039 = ((java.lang.StringBuilder)(recoveredValue1038)).append((char)((char)(95)));
               int recoveredValue1040 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1019)).spr_u2020_;
               java.lang.String recoveredValue1041 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1040));
               java.lang.StringBuilder recoveredValue1042 = ((java.lang.StringBuilder)(recoveredValue1039)).append((java.lang.String)(recoveredValue1041));
               java.lang.StringBuilder recoveredValue1043 = ((java.lang.StringBuilder)(recoveredValue1042)).append((char)((char)(95)));
               java.lang.String recoveredValue1044 = "fE";
               java.lang.String recoveredValue1045 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1044));
               java.lang.Object[] recoveredValue1046 = new java.lang.Object[1];
               int recoveredValue1047 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1019)).spr_u2031_;
               java.lang.Integer recoveredValue1048 = java.lang.Integer.valueOf((int)(recoveredValue1047));
               ((java.lang.Object[])(recoveredValue1046))[0] = recoveredValue1048;
               java.lang.String recoveredValue1049 = java.lang.String.format((java.lang.String)(recoveredValue1045), (java.lang.Object[])(recoveredValue1046));
               java.lang.StringBuilder recoveredValue1050 = ((java.lang.StringBuilder)(recoveredValue1043)).append((java.lang.String)(recoveredValue1049));
               java.lang.String recoveredValue1051 = ((java.lang.StringBuilder)(recoveredValue1050)).toString();
               java.lang.String recoveredValue1052 = recoveredValue1051;
               com.spire.presentation.packages.sprxqaa recoveredValue1053 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue1054 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1053)).spr_u203C_;
               java.lang.Object recoveredValue1055 = ((com.spire.presentation.packages.spralq)(recoveredValue1054)).get((java.lang.Object)(recoveredValue1052));
               joinrecoveredValue1056: {
         if (recoveredValue1055 != null) {
                  
                  break joinrecoveredValue1056;
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue1058 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue1059 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1058)).spr_u203C_;
                  java.lang.Object recoveredValue1060 = ((com.spire.presentation.packages.spralq)(recoveredValue1059)).put((java.lang.Object)(recoveredValue1052), (java.lang.Object)(recoveredValue1019));
                  
                  break joinrecoveredValue1056;
               }
               }
               return (java.lang.String)(recoveredValue1052);
            } else {
               com.spire.presentation.packages.sprdrja recoveredValue1062 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
               int recoveredValue1063 = ((com.spire.presentation.packages.sprdrja)(recoveredValue1062)).spr_u2528__u2519_();
               if (recoveredValue1063 >= 3) {
                  com.spire.presentation.packages.sprdrja recoveredValue1064 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue1065 = ((com.spire.presentation.packages.sprdrja)(recoveredValue1064)).spr_u258D__u2515_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue1066 = recoveredValue1065;
                  float recoveredValue1067 = 0.0F;
                  int recoveredValue1068 = 0;
                  float recoveredValue1069 = (float)(recoveredValue1067);
                  float recoveredValue1070 = (float)(recoveredValue14);
                  int recoveredValue1071 = (int)(recoveredValue1068);
                  int recoveredValue1072 = (int)(0);
                  looprecoveredValue1073: while (true) {
                     int recoveredValue1074 = recoveredValue1066.length;
                     if (recoveredValue1072 >= recoveredValue1074) {
                        int recoveredValue1075 = recoveredValue1066.length;
                        int recoveredValue1076 = recoveredValue1075;
                        com.spire.presentation.packages.sprhraa recoveredValue1092 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue956)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue958)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1069)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue1070 / ((float)(recoveredValue1076)))))) + 0.5D))))), (int)(recoveredValue32));
                        com.spire.presentation.packages.sprhraa recoveredValue1093 = recoveredValue1092;
                        java.lang.StringBuilder recoveredValue1095 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1096 = "C\u001bn";
                        java.lang.String recoveredValue1097 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1096));
                        java.lang.StringBuilder recoveredValue1098 = ((java.lang.StringBuilder)(recoveredValue1095)).insert((int)(0), (java.lang.String)(recoveredValue1097));
                        java.lang.String recoveredValue1099 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                        java.lang.StringBuilder recoveredValue1100 = ((java.lang.StringBuilder)(recoveredValue1098)).append((java.lang.String)(recoveredValue1099));
                        java.lang.StringBuilder recoveredValue1101 = ((java.lang.StringBuilder)(recoveredValue1100)).append((char)((char)(95)));
                        int recoveredValue1102 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1093)).spr_u2026_;
                        java.lang.String recoveredValue1103 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1102));
                        java.lang.StringBuilder recoveredValue1104 = ((java.lang.StringBuilder)(recoveredValue1101)).append((java.lang.String)(recoveredValue1103));
                        java.lang.StringBuilder recoveredValue1105 = ((java.lang.StringBuilder)(recoveredValue1104)).append((char)((char)(95)));
                        int recoveredValue1106 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1093)).spr_u203C_;
                        java.lang.String recoveredValue1107 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1106));
                        java.lang.StringBuilder recoveredValue1108 = ((java.lang.StringBuilder)(recoveredValue1105)).append((java.lang.String)(recoveredValue1107));
                        java.lang.StringBuilder recoveredValue1109 = ((java.lang.StringBuilder)(recoveredValue1108)).append((char)((char)(95)));
                        int recoveredValue1110 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1093)).spr_u2018_;
                        java.lang.String recoveredValue1111 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1110));
                        java.lang.StringBuilder recoveredValue1112 = ((java.lang.StringBuilder)(recoveredValue1109)).append((java.lang.String)(recoveredValue1111));
                        java.lang.StringBuilder recoveredValue1113 = ((java.lang.StringBuilder)(recoveredValue1112)).append((char)((char)(95)));
                        int recoveredValue1114 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1093)).spr_u2020_;
                        java.lang.String recoveredValue1115 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1114));
                        java.lang.StringBuilder recoveredValue1116 = ((java.lang.StringBuilder)(recoveredValue1113)).append((java.lang.String)(recoveredValue1115));
                        java.lang.StringBuilder recoveredValue1117 = ((java.lang.StringBuilder)(recoveredValue1116)).append((char)((char)(95)));
                        java.lang.String recoveredValue1118 = "fE";
                        java.lang.String recoveredValue1119 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1118));
                        java.lang.Object[] recoveredValue1120 = new java.lang.Object[1];
                        int recoveredValue1121 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1093)).spr_u2031_;
                        java.lang.Integer recoveredValue1122 = java.lang.Integer.valueOf((int)(recoveredValue1121));
                        ((java.lang.Object[])(recoveredValue1120))[0] = recoveredValue1122;
                        java.lang.String recoveredValue1123 = java.lang.String.format((java.lang.String)(recoveredValue1119), (java.lang.Object[])(recoveredValue1120));
                        java.lang.StringBuilder recoveredValue1124 = ((java.lang.StringBuilder)(recoveredValue1117)).append((java.lang.String)(recoveredValue1123));
                        java.lang.String recoveredValue1125 = ((java.lang.StringBuilder)(recoveredValue1124)).toString();
                        java.lang.String recoveredValue1126 = recoveredValue1125;
                        com.spire.presentation.packages.sprxqaa recoveredValue1127 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue1128 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1127)).spr_u203C_;
                        java.lang.Object recoveredValue1129 = ((com.spire.presentation.packages.spralq)(recoveredValue1128)).get((java.lang.Object)(recoveredValue1126));
                        joinrecoveredValue1130: {
                  if (recoveredValue1129 != null) {
                           
                           break joinrecoveredValue1130;
                        } else {
                           com.spire.presentation.packages.sprxqaa recoveredValue1132 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                           com.spire.presentation.packages.spralq recoveredValue1133 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1132)).spr_u203C_;
                           java.lang.Object recoveredValue1134 = ((com.spire.presentation.packages.spralq)(recoveredValue1133)).put((java.lang.Object)(recoveredValue1126), (java.lang.Object)(recoveredValue1093));
                           
                           break joinrecoveredValue1130;
                        }
                        }
                        return (java.lang.String)(recoveredValue1126);
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue1136 = recoveredValue1066[recoveredValue1071];
                        float recoveredValue1137 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1136)).spr_u2546__uFEFF__u2014_();
                        com.spire.presentation.packages.sprsuja recoveredValue1138 = recoveredValue1066[recoveredValue1071];
                        float recoveredValue1139 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1138)).spr_u3181_();
                        float recoveredValue1140 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue1137), (float)(recoveredValue1139), (float)(recoveredValue35));
                        float recoveredValue1141 = recoveredValue1140;
                        int recoveredValue1142 = (recoveredValue1140 > recoveredValue1069 ? 1 : recoveredValue1140 == recoveredValue1069 ? 0 : -1);
                        float recoveredValue1147;
                        joinrecoveredValue1143: {
                  if (recoveredValue1142 <= 0) {
                           recoveredValue1147 = (float)(recoveredValue1069);
                           break joinrecoveredValue1143;
                        } else {
                           float recoveredValue1145 = recoveredValue1141;
                           recoveredValue1147 = (float)(recoveredValue1145);
                           break joinrecoveredValue1143;
                        }
                        }
                        int recoveredValue1148 = recoveredValue1071 + (1);
                        float recoveredValue1149 = (recoveredValue1070 + recoveredValue1141);
                        float recoveredValue1150 = recoveredValue1149;
                        float recoveredValue1151 = (float)(recoveredValue1147);
                        float recoveredValue1152 = (float)(recoveredValue1150);
                        int recoveredValue1153 = (int)(recoveredValue1148);
                        int recoveredValue1154 = (int)(recoveredValue1148);
                        recoveredValue1069 = recoveredValue1151;
                        recoveredValue1070 = recoveredValue1152;
                        recoveredValue1071 = recoveredValue1153;
                        recoveredValue1072 = recoveredValue1154;
                        continue looprecoveredValue1073;
                     }
                  }
               } else {
                  float recoveredValue1155 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue1156 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue1157 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue1155), (float)(recoveredValue1156), (float)(recoveredValue35));
                  float recoveredValue1158 = recoveredValue1157;
                  float recoveredValue1159 = (recoveredValue14 + recoveredValue1158);
                  float recoveredValue1160 = recoveredValue1159;
                  float recoveredValue1161 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue1162 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue1163 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue1161), (float)(recoveredValue1162), (float)(recoveredValue35));
                  float recoveredValue1164 = recoveredValue1163;
                  int recoveredValue1165 = (recoveredValue1163 > recoveredValue1158 ? 1 : recoveredValue1163 == recoveredValue1158 ? 0 : -1);
                  float recoveredValue1170;
                  joinrecoveredValue1166: {
            if (recoveredValue1165 <= 0) {
                     recoveredValue1170 = (float)(recoveredValue1158);
                     break joinrecoveredValue1166;
                  } else {
                     float recoveredValue1168 = recoveredValue1164;
                     recoveredValue1170 = (float)(recoveredValue1168);
                     break joinrecoveredValue1166;
                  }
                  }
                  float recoveredValue1171 = (recoveredValue1160 + recoveredValue1164);
                  float recoveredValue1172 = recoveredValue1171;
                  float recoveredValue1173 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue1174 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue1175 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue1173), (float)(recoveredValue1174), (float)(recoveredValue35));
                  float recoveredValue1176 = recoveredValue1175;
                  float recoveredValue1177 = (recoveredValue1172 + recoveredValue1176);
                  float recoveredValue1178 = recoveredValue1177;
                  int recoveredValue1179 = (recoveredValue1176 > recoveredValue1170 ? 1 : recoveredValue1176 == recoveredValue1170 ? 0 : -1);
                  float recoveredValue1184;
                  joinrecoveredValue1180: {
            if (recoveredValue1179 <= 0) {
                     recoveredValue1184 = (float)(recoveredValue1170);
                     break joinrecoveredValue1180;
                  } else {
                     float recoveredValue1182 = recoveredValue1176;
                     recoveredValue1184 = (float)(recoveredValue1182);
                     break joinrecoveredValue1180;
                  }
                  }
                  float recoveredValue1185 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue1186 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue1187 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue956), (float)(recoveredValue958), (float)(recoveredValue1185), (float)(recoveredValue1186), (float)(recoveredValue35));
                  float recoveredValue1188 = recoveredValue1187;
                  float recoveredValue1189 = (recoveredValue1178 + recoveredValue1188);
                  float recoveredValue1190 = recoveredValue1189;
                  int recoveredValue1191 = (recoveredValue1188 > recoveredValue1184 ? 1 : recoveredValue1188 == recoveredValue1184 ? 0 : -1);
                  float recoveredValue1196;
                  joinrecoveredValue1192: {
            if (recoveredValue1191 <= 0) {
                     recoveredValue1196 = (float)(recoveredValue1184);
                     break joinrecoveredValue1192;
                  } else {
                     float recoveredValue1194 = recoveredValue1188;
                     recoveredValue1196 = (float)(recoveredValue1194);
                     break joinrecoveredValue1192;
                  }
                  }
                  int recoveredValue1197 = 4;
                  com.spire.presentation.packages.sprhraa recoveredValue1213 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue956)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue958)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1196)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue1190 / ((float)(recoveredValue1197)))))) + 0.5D))))), (int)(recoveredValue32));
                  com.spire.presentation.packages.sprhraa recoveredValue1214 = recoveredValue1213;
                  java.lang.StringBuilder recoveredValue1216 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue1217 = "C\u001bn";
                  java.lang.String recoveredValue1218 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1217));
                  java.lang.StringBuilder recoveredValue1219 = ((java.lang.StringBuilder)(recoveredValue1216)).insert((int)(0), (java.lang.String)(recoveredValue1218));
                  java.lang.String recoveredValue1220 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                  java.lang.StringBuilder recoveredValue1221 = ((java.lang.StringBuilder)(recoveredValue1219)).append((java.lang.String)(recoveredValue1220));
                  java.lang.StringBuilder recoveredValue1222 = ((java.lang.StringBuilder)(recoveredValue1221)).append((char)((char)(95)));
                  int recoveredValue1223 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1214)).spr_u2026_;
                  java.lang.String recoveredValue1224 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1223));
                  java.lang.StringBuilder recoveredValue1225 = ((java.lang.StringBuilder)(recoveredValue1222)).append((java.lang.String)(recoveredValue1224));
                  java.lang.StringBuilder recoveredValue1226 = ((java.lang.StringBuilder)(recoveredValue1225)).append((char)((char)(95)));
                  int recoveredValue1227 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1214)).spr_u203C_;
                  java.lang.String recoveredValue1228 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1227));
                  java.lang.StringBuilder recoveredValue1229 = ((java.lang.StringBuilder)(recoveredValue1226)).append((java.lang.String)(recoveredValue1228));
                  java.lang.StringBuilder recoveredValue1230 = ((java.lang.StringBuilder)(recoveredValue1229)).append((char)((char)(95)));
                  int recoveredValue1231 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1214)).spr_u2018_;
                  java.lang.String recoveredValue1232 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1231));
                  java.lang.StringBuilder recoveredValue1233 = ((java.lang.StringBuilder)(recoveredValue1230)).append((java.lang.String)(recoveredValue1232));
                  java.lang.StringBuilder recoveredValue1234 = ((java.lang.StringBuilder)(recoveredValue1233)).append((char)((char)(95)));
                  int recoveredValue1235 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1214)).spr_u2020_;
                  java.lang.String recoveredValue1236 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1235));
                  java.lang.StringBuilder recoveredValue1237 = ((java.lang.StringBuilder)(recoveredValue1234)).append((java.lang.String)(recoveredValue1236));
                  java.lang.StringBuilder recoveredValue1238 = ((java.lang.StringBuilder)(recoveredValue1237)).append((char)((char)(95)));
                  java.lang.String recoveredValue1239 = "fE";
                  java.lang.String recoveredValue1240 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1239));
                  java.lang.Object[] recoveredValue1241 = new java.lang.Object[1];
                  int recoveredValue1242 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1214)).spr_u2031_;
                  java.lang.Integer recoveredValue1243 = java.lang.Integer.valueOf((int)(recoveredValue1242));
                  ((java.lang.Object[])(recoveredValue1241))[0] = recoveredValue1243;
                  java.lang.String recoveredValue1244 = java.lang.String.format((java.lang.String)(recoveredValue1240), (java.lang.Object[])(recoveredValue1241));
                  java.lang.StringBuilder recoveredValue1245 = ((java.lang.StringBuilder)(recoveredValue1238)).append((java.lang.String)(recoveredValue1244));
                  java.lang.String recoveredValue1246 = ((java.lang.StringBuilder)(recoveredValue1245)).toString();
                  java.lang.String recoveredValue1247 = recoveredValue1246;
                  com.spire.presentation.packages.sprxqaa recoveredValue1248 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue1249 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1248)).spr_u203C_;
                  java.lang.Object recoveredValue1250 = ((com.spire.presentation.packages.spralq)(recoveredValue1249)).get((java.lang.Object)(recoveredValue1247));
                  joinrecoveredValue1251: {
            if (recoveredValue1250 != null) {
                     
                     break joinrecoveredValue1251;
                  } else {
                     com.spire.presentation.packages.sprxqaa recoveredValue1253 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                     com.spire.presentation.packages.spralq recoveredValue1254 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1253)).spr_u203C_;
                     java.lang.Object recoveredValue1255 = ((com.spire.presentation.packages.spralq)(recoveredValue1254)).put((java.lang.Object)(recoveredValue1247), (java.lang.Object)(recoveredValue1214));
                     
                     break joinrecoveredValue1251;
                  }
                  }
                  return (java.lang.String)(recoveredValue1247);
               }
            }
            }
            case 5: {
            float recoveredValue1257 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
            float recoveredValue1258 = recoveredValue1257;
            float recoveredValue1259 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
            float recoveredValue1260 = recoveredValue1259;
            com.spire.presentation.packages.sprdrja recoveredValue1261 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
            if (recoveredValue1261 == null) {
               float recoveredValue1262 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue1263 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue1264 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1262), (float)(recoveredValue1263), (float)(recoveredValue35));
               float recoveredValue1265 = recoveredValue1264;
               float recoveredValue1266 = (recoveredValue14 + recoveredValue1265);
               float recoveredValue1267 = recoveredValue1266;
               float recoveredValue1268 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue1269 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
               float recoveredValue1270 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1268), (float)(recoveredValue1269), (float)(recoveredValue35));
               float recoveredValue1271 = recoveredValue1270;
               int recoveredValue1272 = (recoveredValue1270 > recoveredValue1265 ? 1 : recoveredValue1270 == recoveredValue1265 ? 0 : -1);
               float recoveredValue1277;
               joinrecoveredValue1273: {
         if (recoveredValue1272 <= 0) {
                  recoveredValue1277 = (float)(recoveredValue1265);
                  break joinrecoveredValue1273;
               } else {
                  float recoveredValue1275 = recoveredValue1271;
                  recoveredValue1277 = (float)(recoveredValue1275);
                  break joinrecoveredValue1273;
               }
               }
               float recoveredValue1278 = (recoveredValue1267 + recoveredValue1271);
               float recoveredValue1279 = recoveredValue1278;
               float recoveredValue1280 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
               float recoveredValue1281 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue1282 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1280), (float)(recoveredValue1281), (float)(recoveredValue35));
               float recoveredValue1283 = recoveredValue1282;
               float recoveredValue1284 = (recoveredValue1279 + recoveredValue1283);
               float recoveredValue1285 = recoveredValue1284;
               int recoveredValue1286 = (recoveredValue1283 > recoveredValue1277 ? 1 : recoveredValue1283 == recoveredValue1277 ? 0 : -1);
               float recoveredValue1291;
               joinrecoveredValue1287: {
         if (recoveredValue1286 <= 0) {
                  recoveredValue1291 = (float)(recoveredValue1277);
                  break joinrecoveredValue1287;
               } else {
                  float recoveredValue1289 = recoveredValue1283;
                  recoveredValue1291 = (float)(recoveredValue1289);
                  break joinrecoveredValue1287;
               }
               }
               float recoveredValue1292 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
               float recoveredValue1293 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
               float recoveredValue1294 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1292), (float)(recoveredValue1293), (float)(recoveredValue35));
               float recoveredValue1295 = recoveredValue1294;
               float recoveredValue1296 = (recoveredValue1285 + recoveredValue1295);
               float recoveredValue1297 = recoveredValue1296;
               int recoveredValue1298 = (recoveredValue1295 > recoveredValue1291 ? 1 : recoveredValue1295 == recoveredValue1291 ? 0 : -1);
               float recoveredValue1303;
               joinrecoveredValue1299: {
         if (recoveredValue1298 <= 0) {
                  recoveredValue1303 = (float)(recoveredValue1291);
                  break joinrecoveredValue1299;
               } else {
                  float recoveredValue1301 = recoveredValue1295;
                  recoveredValue1303 = (float)(recoveredValue1301);
                  break joinrecoveredValue1299;
               }
               }
               int recoveredValue1304 = 4;
               com.spire.presentation.packages.sprhraa recoveredValue1320 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue1258)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1260)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1303)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue1297 / ((float)(recoveredValue1304)))))) + 0.5D))))), (int)(recoveredValue32));
               com.spire.presentation.packages.sprhraa recoveredValue1321 = recoveredValue1320;
               java.lang.StringBuilder recoveredValue1323 = new java.lang.StringBuilder();
               java.lang.String recoveredValue1324 = "C\u001bn";
               java.lang.String recoveredValue1325 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1324));
               java.lang.StringBuilder recoveredValue1326 = ((java.lang.StringBuilder)(recoveredValue1323)).insert((int)(0), (java.lang.String)(recoveredValue1325));
               java.lang.String recoveredValue1327 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
               java.lang.StringBuilder recoveredValue1328 = ((java.lang.StringBuilder)(recoveredValue1326)).append((java.lang.String)(recoveredValue1327));
               java.lang.StringBuilder recoveredValue1329 = ((java.lang.StringBuilder)(recoveredValue1328)).append((char)((char)(95)));
               int recoveredValue1330 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1321)).spr_u2026_;
               java.lang.String recoveredValue1331 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1330));
               java.lang.StringBuilder recoveredValue1332 = ((java.lang.StringBuilder)(recoveredValue1329)).append((java.lang.String)(recoveredValue1331));
               java.lang.StringBuilder recoveredValue1333 = ((java.lang.StringBuilder)(recoveredValue1332)).append((char)((char)(95)));
               int recoveredValue1334 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1321)).spr_u203C_;
               java.lang.String recoveredValue1335 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1334));
               java.lang.StringBuilder recoveredValue1336 = ((java.lang.StringBuilder)(recoveredValue1333)).append((java.lang.String)(recoveredValue1335));
               java.lang.StringBuilder recoveredValue1337 = ((java.lang.StringBuilder)(recoveredValue1336)).append((char)((char)(95)));
               int recoveredValue1338 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1321)).spr_u2018_;
               java.lang.String recoveredValue1339 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1338));
               java.lang.StringBuilder recoveredValue1340 = ((java.lang.StringBuilder)(recoveredValue1337)).append((java.lang.String)(recoveredValue1339));
               java.lang.StringBuilder recoveredValue1341 = ((java.lang.StringBuilder)(recoveredValue1340)).append((char)((char)(95)));
               int recoveredValue1342 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1321)).spr_u2020_;
               java.lang.String recoveredValue1343 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1342));
               java.lang.StringBuilder recoveredValue1344 = ((java.lang.StringBuilder)(recoveredValue1341)).append((java.lang.String)(recoveredValue1343));
               java.lang.StringBuilder recoveredValue1345 = ((java.lang.StringBuilder)(recoveredValue1344)).append((char)((char)(95)));
               java.lang.String recoveredValue1346 = "fE";
               java.lang.String recoveredValue1347 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1346));
               java.lang.Object[] recoveredValue1348 = new java.lang.Object[1];
               int recoveredValue1349 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1321)).spr_u2031_;
               java.lang.Integer recoveredValue1350 = java.lang.Integer.valueOf((int)(recoveredValue1349));
               ((java.lang.Object[])(recoveredValue1348))[0] = recoveredValue1350;
               java.lang.String recoveredValue1351 = java.lang.String.format((java.lang.String)(recoveredValue1347), (java.lang.Object[])(recoveredValue1348));
               java.lang.StringBuilder recoveredValue1352 = ((java.lang.StringBuilder)(recoveredValue1345)).append((java.lang.String)(recoveredValue1351));
               java.lang.String recoveredValue1353 = ((java.lang.StringBuilder)(recoveredValue1352)).toString();
               java.lang.String recoveredValue1354 = recoveredValue1353;
               com.spire.presentation.packages.sprxqaa recoveredValue1355 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue1356 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1355)).spr_u203C_;
               java.lang.Object recoveredValue1357 = ((com.spire.presentation.packages.spralq)(recoveredValue1356)).get((java.lang.Object)(recoveredValue1354));
               joinrecoveredValue1358: {
         if (recoveredValue1357 != null) {
                  
                  break joinrecoveredValue1358;
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue1360 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue1361 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1360)).spr_u203C_;
                  java.lang.Object recoveredValue1362 = ((com.spire.presentation.packages.spralq)(recoveredValue1361)).put((java.lang.Object)(recoveredValue1354), (java.lang.Object)(recoveredValue1321));
                  
                  break joinrecoveredValue1358;
               }
               }
               return (java.lang.String)(recoveredValue1354);
            } else {
               com.spire.presentation.packages.sprdrja recoveredValue1364 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
               int recoveredValue1365 = ((com.spire.presentation.packages.sprdrja)(recoveredValue1364)).spr_u2528__u2519_();
               if (recoveredValue1365 >= 3) {
                  com.spire.presentation.packages.sprdrja recoveredValue1366 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u201D__u322D__u20DF_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue1367 = ((com.spire.presentation.packages.sprdrja)(recoveredValue1366)).spr_u258D__u2515_();
                  com.spire.presentation.packages.sprsuja[] recoveredValue1368 = recoveredValue1367;
                  float recoveredValue1369 = 0.0F;
                  int recoveredValue1370 = 0;
                  float recoveredValue1371 = (float)(recoveredValue1369);
                  float recoveredValue1372 = (float)(recoveredValue14);
                  int recoveredValue1373 = (int)(recoveredValue1370);
                  int recoveredValue1374 = (int)(0);
                  looprecoveredValue1375: while (true) {
                     int recoveredValue1376 = recoveredValue1368.length;
                     if (recoveredValue1374 >= recoveredValue1376) {
                        int recoveredValue1377 = recoveredValue1368.length;
                        int recoveredValue1378 = recoveredValue1377;
                        com.spire.presentation.packages.sprhraa recoveredValue1394 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue1258)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1260)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1371)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue1372 / ((float)(recoveredValue1378)))))) + 0.5D))))), (int)(recoveredValue32));
                        com.spire.presentation.packages.sprhraa recoveredValue1395 = recoveredValue1394;
                        java.lang.StringBuilder recoveredValue1397 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue1398 = "C\u001bn";
                        java.lang.String recoveredValue1399 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1398));
                        java.lang.StringBuilder recoveredValue1400 = ((java.lang.StringBuilder)(recoveredValue1397)).insert((int)(0), (java.lang.String)(recoveredValue1399));
                        java.lang.String recoveredValue1401 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                        java.lang.StringBuilder recoveredValue1402 = ((java.lang.StringBuilder)(recoveredValue1400)).append((java.lang.String)(recoveredValue1401));
                        java.lang.StringBuilder recoveredValue1403 = ((java.lang.StringBuilder)(recoveredValue1402)).append((char)((char)(95)));
                        int recoveredValue1404 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1395)).spr_u2026_;
                        java.lang.String recoveredValue1405 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1404));
                        java.lang.StringBuilder recoveredValue1406 = ((java.lang.StringBuilder)(recoveredValue1403)).append((java.lang.String)(recoveredValue1405));
                        java.lang.StringBuilder recoveredValue1407 = ((java.lang.StringBuilder)(recoveredValue1406)).append((char)((char)(95)));
                        int recoveredValue1408 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1395)).spr_u203C_;
                        java.lang.String recoveredValue1409 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1408));
                        java.lang.StringBuilder recoveredValue1410 = ((java.lang.StringBuilder)(recoveredValue1407)).append((java.lang.String)(recoveredValue1409));
                        java.lang.StringBuilder recoveredValue1411 = ((java.lang.StringBuilder)(recoveredValue1410)).append((char)((char)(95)));
                        int recoveredValue1412 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1395)).spr_u2018_;
                        java.lang.String recoveredValue1413 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1412));
                        java.lang.StringBuilder recoveredValue1414 = ((java.lang.StringBuilder)(recoveredValue1411)).append((java.lang.String)(recoveredValue1413));
                        java.lang.StringBuilder recoveredValue1415 = ((java.lang.StringBuilder)(recoveredValue1414)).append((char)((char)(95)));
                        int recoveredValue1416 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1395)).spr_u2020_;
                        java.lang.String recoveredValue1417 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1416));
                        java.lang.StringBuilder recoveredValue1418 = ((java.lang.StringBuilder)(recoveredValue1415)).append((java.lang.String)(recoveredValue1417));
                        java.lang.StringBuilder recoveredValue1419 = ((java.lang.StringBuilder)(recoveredValue1418)).append((char)((char)(95)));
                        java.lang.String recoveredValue1420 = "fE";
                        java.lang.String recoveredValue1421 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1420));
                        java.lang.Object[] recoveredValue1422 = new java.lang.Object[1];
                        int recoveredValue1423 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1395)).spr_u2031_;
                        java.lang.Integer recoveredValue1424 = java.lang.Integer.valueOf((int)(recoveredValue1423));
                        ((java.lang.Object[])(recoveredValue1422))[0] = recoveredValue1424;
                        java.lang.String recoveredValue1425 = java.lang.String.format((java.lang.String)(recoveredValue1421), (java.lang.Object[])(recoveredValue1422));
                        java.lang.StringBuilder recoveredValue1426 = ((java.lang.StringBuilder)(recoveredValue1419)).append((java.lang.String)(recoveredValue1425));
                        java.lang.String recoveredValue1427 = ((java.lang.StringBuilder)(recoveredValue1426)).toString();
                        java.lang.String recoveredValue1428 = recoveredValue1427;
                        com.spire.presentation.packages.sprxqaa recoveredValue1429 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue1430 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1429)).spr_u203C_;
                        java.lang.Object recoveredValue1431 = ((com.spire.presentation.packages.spralq)(recoveredValue1430)).get((java.lang.Object)(recoveredValue1428));
                        joinrecoveredValue1432: {
                  if (recoveredValue1431 != null) {
                           
                           break joinrecoveredValue1432;
                        } else {
                           com.spire.presentation.packages.sprxqaa recoveredValue1434 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                           com.spire.presentation.packages.spralq recoveredValue1435 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1434)).spr_u203C_;
                           java.lang.Object recoveredValue1436 = ((com.spire.presentation.packages.spralq)(recoveredValue1435)).put((java.lang.Object)(recoveredValue1428), (java.lang.Object)(recoveredValue1395));
                           
                           break joinrecoveredValue1432;
                        }
                        }
                        return (java.lang.String)(recoveredValue1428);
                     } else {
                        com.spire.presentation.packages.sprsuja recoveredValue1438 = recoveredValue1368[recoveredValue1373];
                        float recoveredValue1439 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1438)).spr_u2546__uFEFF__u2014_();
                        com.spire.presentation.packages.sprsuja recoveredValue1440 = recoveredValue1368[recoveredValue1373];
                        float recoveredValue1441 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1440)).spr_u3181_();
                        float recoveredValue1442 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1439), (float)(recoveredValue1441), (float)(recoveredValue35));
                        float recoveredValue1443 = recoveredValue1442;
                        int recoveredValue1444 = (recoveredValue1442 > recoveredValue1371 ? 1 : recoveredValue1442 == recoveredValue1371 ? 0 : -1);
                        float recoveredValue1449;
                        joinrecoveredValue1445: {
                  if (recoveredValue1444 <= 0) {
                           recoveredValue1449 = (float)(recoveredValue1371);
                           break joinrecoveredValue1445;
                        } else {
                           float recoveredValue1447 = recoveredValue1443;
                           recoveredValue1449 = (float)(recoveredValue1447);
                           break joinrecoveredValue1445;
                        }
                        }
                        int recoveredValue1450 = recoveredValue1373 + (1);
                        float recoveredValue1451 = (recoveredValue1372 + recoveredValue1443);
                        float recoveredValue1452 = recoveredValue1451;
                        float recoveredValue1453 = (float)(recoveredValue1449);
                        float recoveredValue1454 = (float)(recoveredValue1452);
                        int recoveredValue1455 = (int)(recoveredValue1450);
                        int recoveredValue1456 = (int)(recoveredValue1450);
                        recoveredValue1371 = recoveredValue1453;
                        recoveredValue1372 = recoveredValue1454;
                        recoveredValue1373 = recoveredValue1455;
                        recoveredValue1374 = recoveredValue1456;
                        continue looprecoveredValue1375;
                     }
                  }
               } else {
                  float recoveredValue1457 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue1458 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue1459 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1457), (float)(recoveredValue1458), (float)(recoveredValue35));
                  float recoveredValue1460 = recoveredValue1459;
                  float recoveredValue1461 = (recoveredValue14 + recoveredValue1460);
                  float recoveredValue1462 = recoveredValue1461;
                  float recoveredValue1463 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue1464 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u250E__u250A_();
                  float recoveredValue1465 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1463), (float)(recoveredValue1464), (float)(recoveredValue35));
                  float recoveredValue1466 = recoveredValue1465;
                  int recoveredValue1467 = (recoveredValue1465 > recoveredValue1460 ? 1 : recoveredValue1465 == recoveredValue1460 ? 0 : -1);
                  float recoveredValue1472;
                  joinrecoveredValue1468: {
            if (recoveredValue1467 <= 0) {
                     recoveredValue1472 = (float)(recoveredValue1460);
                     break joinrecoveredValue1468;
                  } else {
                     float recoveredValue1470 = recoveredValue1466;
                     recoveredValue1472 = (float)(recoveredValue1470);
                     break joinrecoveredValue1468;
                  }
                  }
                  float recoveredValue1473 = (recoveredValue1462 + recoveredValue1466);
                  float recoveredValue1474 = recoveredValue1473;
                  float recoveredValue1475 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2109__u2513_();
                  float recoveredValue1476 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue1477 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1475), (float)(recoveredValue1476), (float)(recoveredValue35));
                  float recoveredValue1478 = recoveredValue1477;
                  float recoveredValue1479 = (recoveredValue1474 + recoveredValue1478);
                  float recoveredValue1480 = recoveredValue1479;
                  int recoveredValue1481 = (recoveredValue1478 > recoveredValue1472 ? 1 : recoveredValue1478 == recoveredValue1472 ? 0 : -1);
                  float recoveredValue1486;
                  joinrecoveredValue1482: {
            if (recoveredValue1481 <= 0) {
                     recoveredValue1486 = (float)(recoveredValue1472);
                     break joinrecoveredValue1482;
                  } else {
                     float recoveredValue1484 = recoveredValue1478;
                     recoveredValue1486 = (float)(recoveredValue1484);
                     break joinrecoveredValue1482;
                  }
                  }
                  float recoveredValue1487 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2580__u2509_();
                  float recoveredValue1488 = ((com.spire.presentation.packages.sprgeja)(recoveredValue16)).spr_u2518__u250A_();
                  float recoveredValue1489 = com.spire.presentation.packages.sprjwaa.spr_uFE3C__u322E__u20DE_((float)(recoveredValue1258), (float)(recoveredValue1260), (float)(recoveredValue1487), (float)(recoveredValue1488), (float)(recoveredValue35));
                  float recoveredValue1490 = recoveredValue1489;
                  float recoveredValue1491 = (recoveredValue1480 + recoveredValue1490);
                  float recoveredValue1492 = recoveredValue1491;
                  int recoveredValue1493 = (recoveredValue1490 > recoveredValue1486 ? 1 : recoveredValue1490 == recoveredValue1486 ? 0 : -1);
                  float recoveredValue1498;
                  joinrecoveredValue1494: {
            if (recoveredValue1493 <= 0) {
                     recoveredValue1498 = (float)(recoveredValue1486);
                     break joinrecoveredValue1494;
                  } else {
                     float recoveredValue1496 = recoveredValue1490;
                     recoveredValue1498 = (float)(recoveredValue1496);
                     break joinrecoveredValue1494;
                  }
                  }
                  int recoveredValue1499 = 4;
                  com.spire.presentation.packages.sprhraa recoveredValue1515 = new com.spire.presentation.packages.sprhraa((com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)(((((double)(recoveredValue1258)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1260)) + 0.5D))))), (int)(((int)(((((double)(recoveredValue1498)) + 0.5D))))), (int)(((int)(((((double)(((recoveredValue1492 / ((float)(recoveredValue1499)))))) + 0.5D))))), (int)(recoveredValue32));
                  com.spire.presentation.packages.sprhraa recoveredValue1516 = recoveredValue1515;
                  java.lang.StringBuilder recoveredValue1518 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue1519 = "C\u001bn";
                  java.lang.String recoveredValue1520 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1519));
                  java.lang.StringBuilder recoveredValue1521 = ((java.lang.StringBuilder)(recoveredValue1518)).insert((int)(0), (java.lang.String)(recoveredValue1520));
                  java.lang.String recoveredValue1522 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                  java.lang.StringBuilder recoveredValue1523 = ((java.lang.StringBuilder)(recoveredValue1521)).append((java.lang.String)(recoveredValue1522));
                  java.lang.StringBuilder recoveredValue1524 = ((java.lang.StringBuilder)(recoveredValue1523)).append((char)((char)(95)));
                  int recoveredValue1525 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1516)).spr_u2026_;
                  java.lang.String recoveredValue1526 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1525));
                  java.lang.StringBuilder recoveredValue1527 = ((java.lang.StringBuilder)(recoveredValue1524)).append((java.lang.String)(recoveredValue1526));
                  java.lang.StringBuilder recoveredValue1528 = ((java.lang.StringBuilder)(recoveredValue1527)).append((char)((char)(95)));
                  int recoveredValue1529 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1516)).spr_u203C_;
                  java.lang.String recoveredValue1530 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1529));
                  java.lang.StringBuilder recoveredValue1531 = ((java.lang.StringBuilder)(recoveredValue1528)).append((java.lang.String)(recoveredValue1530));
                  java.lang.StringBuilder recoveredValue1532 = ((java.lang.StringBuilder)(recoveredValue1531)).append((char)((char)(95)));
                  int recoveredValue1533 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1516)).spr_u2018_;
                  java.lang.String recoveredValue1534 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1533));
                  java.lang.StringBuilder recoveredValue1535 = ((java.lang.StringBuilder)(recoveredValue1532)).append((java.lang.String)(recoveredValue1534));
                  java.lang.StringBuilder recoveredValue1536 = ((java.lang.StringBuilder)(recoveredValue1535)).append((char)((char)(95)));
                  int recoveredValue1537 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1516)).spr_u2020_;
                  java.lang.String recoveredValue1538 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1537));
                  java.lang.StringBuilder recoveredValue1539 = ((java.lang.StringBuilder)(recoveredValue1536)).append((java.lang.String)(recoveredValue1538));
                  java.lang.StringBuilder recoveredValue1540 = ((java.lang.StringBuilder)(recoveredValue1539)).append((char)((char)(95)));
                  java.lang.String recoveredValue1541 = "fE";
                  java.lang.String recoveredValue1542 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1541));
                  java.lang.Object[] recoveredValue1543 = new java.lang.Object[1];
                  int recoveredValue1544 = ((com.spire.presentation.packages.sprhraa)(recoveredValue1516)).spr_u2031_;
                  java.lang.Integer recoveredValue1545 = java.lang.Integer.valueOf((int)(recoveredValue1544));
                  ((java.lang.Object[])(recoveredValue1543))[0] = recoveredValue1545;
                  java.lang.String recoveredValue1546 = java.lang.String.format((java.lang.String)(recoveredValue1542), (java.lang.Object[])(recoveredValue1543));
                  java.lang.StringBuilder recoveredValue1547 = ((java.lang.StringBuilder)(recoveredValue1540)).append((java.lang.String)(recoveredValue1546));
                  java.lang.String recoveredValue1548 = ((java.lang.StringBuilder)(recoveredValue1547)).toString();
                  java.lang.String recoveredValue1549 = recoveredValue1548;
                  com.spire.presentation.packages.sprxqaa recoveredValue1550 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue1551 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1550)).spr_u203C_;
                  java.lang.Object recoveredValue1552 = ((com.spire.presentation.packages.spralq)(recoveredValue1551)).get((java.lang.Object)(recoveredValue1549));
                  joinrecoveredValue1553: {
            if (recoveredValue1552 != null) {
                     
                     break joinrecoveredValue1553;
                  } else {
                     com.spire.presentation.packages.sprxqaa recoveredValue1555 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                     com.spire.presentation.packages.spralq recoveredValue1556 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1555)).spr_u203C_;
                     java.lang.Object recoveredValue1557 = ((com.spire.presentation.packages.spralq)(recoveredValue1556)).put((java.lang.Object)(recoveredValue1549), (java.lang.Object)(recoveredValue1516));
                     
                     break joinrecoveredValue1553;
                  }
                  }
                  return (java.lang.String)(recoveredValue1549);
               }
            }
            }
         }
      } else {
         float recoveredValue1559 = (recoveredValue9 % 360.0F);
         float recoveredValue1560 = recoveredValue1559;
         int recoveredValue1561 = (recoveredValue1559 < 0.0F ? -1 : recoveredValue1559 == 0.0F ? 0 : 1);
         float recoveredValue1567;
         joinrecoveredValue1562: {
   if (recoveredValue1561 >= 0) {
            recoveredValue1567 = (float)(recoveredValue1560);
            break joinrecoveredValue1562;
         } else {
            float recoveredValue1564 = (recoveredValue1560 + 360.0F);
            float recoveredValue1565 = recoveredValue1564;
            recoveredValue1567 = (float)(recoveredValue1565);
            break joinrecoveredValue1562;
         }
         }
         int recoveredValue1568 = (recoveredValue1567 > 180.0F ? 1 : recoveredValue1567 == 180.0F ? 0 : -1);
         if (recoveredValue1568 < 0) {
            float recoveredValue1569 = (recoveredValue1567 / 1.0F);
            float recoveredValue1570 = (recoveredValue1569 + 0.5F);
            int recoveredValue1571 = (int)(recoveredValue1570);
            int recoveredValue1572 = (recoveredValue1571 * 1);
            float recoveredValue1573 = (float)(recoveredValue1572);
            float recoveredValue1574 = recoveredValue1573;
            com.spire.presentation.packages.sprgeja recoveredValue1575 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
            com.spire.presentation.packages.sprgeja recoveredValue1576 = recoveredValue1575;
            float recoveredValue1577 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
            float recoveredValue1578 = java.lang.Math.abs((float)(recoveredValue1577));
            double recoveredValue1579 = (double)(recoveredValue1578);
            int recoveredValue1580 = (recoveredValue1579 > 0.1D ? 1 : recoveredValue1579 == 0.1D ? 0 : -1);
            if (recoveredValue1580 <= 0) {
               float recoveredValue1581 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2580__u2509_();
               float recoveredValue1582 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u250E__u250A_();
               float recoveredValue1583 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1581), (float)(recoveredValue1582), (float)(recoveredValue1574));
               float recoveredValue1584 = recoveredValue1583;
               float recoveredValue1585 = recoveredValue1583;
               float recoveredValue1586 = recoveredValue1583;
               float recoveredValue1587 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2109__u2513_();
               float recoveredValue1588 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u250E__u250A_();
               float recoveredValue1589 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1587), (float)(recoveredValue1588), (float)(recoveredValue1574));
               float recoveredValue1590 = recoveredValue1589;
               int recoveredValue1591 = (recoveredValue1586 > recoveredValue1590 ? 1 : recoveredValue1586 == recoveredValue1590 ? 0 : -1);
               float recoveredValue1596;
               joinrecoveredValue1592: {
         if (recoveredValue1591 <= 0) {
                  recoveredValue1596 = (float)(recoveredValue1586);
                  break joinrecoveredValue1592;
               } else {
                  float recoveredValue1594 = recoveredValue1590;
                  recoveredValue1596 = (float)(recoveredValue1594);
                  break joinrecoveredValue1592;
               }
               }
               int recoveredValue1597 = (recoveredValue1585 < recoveredValue1590 ? -1 : recoveredValue1585 == recoveredValue1590 ? 0 : 1);
               float recoveredValue1602;
               joinrecoveredValue1598: {
         if (recoveredValue1597 >= 0) {
                  recoveredValue1602 = (float)(recoveredValue1585);
                  break joinrecoveredValue1598;
               } else {
                  float recoveredValue1600 = recoveredValue1590;
                  recoveredValue1602 = (float)(recoveredValue1600);
                  break joinrecoveredValue1598;
               }
               }
               float recoveredValue1603 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2109__u2513_();
               float recoveredValue1604 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2518__u250A_();
               float recoveredValue1605 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1603), (float)(recoveredValue1604), (float)(recoveredValue1574));
               float recoveredValue1606 = recoveredValue1605;
               int recoveredValue1607 = (recoveredValue1596 > recoveredValue1606 ? 1 : recoveredValue1596 == recoveredValue1606 ? 0 : -1);
               float recoveredValue1612;
               joinrecoveredValue1608: {
         if (recoveredValue1607 <= 0) {
                  recoveredValue1612 = (float)(recoveredValue1596);
                  break joinrecoveredValue1608;
               } else {
                  float recoveredValue1610 = recoveredValue1606;
                  recoveredValue1612 = (float)(recoveredValue1610);
                  break joinrecoveredValue1608;
               }
               }
               int recoveredValue1613 = (recoveredValue1602 < recoveredValue1606 ? -1 : recoveredValue1602 == recoveredValue1606 ? 0 : 1);
               float recoveredValue1618;
               joinrecoveredValue1614: {
         if (recoveredValue1613 >= 0) {
                  recoveredValue1618 = (float)(recoveredValue1602);
                  break joinrecoveredValue1614;
               } else {
                  float recoveredValue1616 = recoveredValue1606;
                  recoveredValue1618 = (float)(recoveredValue1616);
                  break joinrecoveredValue1614;
               }
               }
               float recoveredValue1619 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2580__u2509_();
               float recoveredValue1620 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2518__u250A_();
               float recoveredValue1621 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1619), (float)(recoveredValue1620), (float)(recoveredValue1574));
               float recoveredValue1622 = recoveredValue1621;
               int recoveredValue1623 = (recoveredValue1612 > recoveredValue1622 ? 1 : recoveredValue1612 == recoveredValue1622 ? 0 : -1);
               float recoveredValue1628;
               joinrecoveredValue1624: {
         if (recoveredValue1623 <= 0) {
                  recoveredValue1628 = (float)(recoveredValue1612);
                  break joinrecoveredValue1624;
               } else {
                  float recoveredValue1626 = recoveredValue1622;
                  recoveredValue1628 = (float)(recoveredValue1626);
                  break joinrecoveredValue1624;
               }
               }
               int recoveredValue1629 = (recoveredValue1618 < recoveredValue1622 ? -1 : recoveredValue1618 == recoveredValue1622 ? 0 : 1);
               float recoveredValue1634;
               joinrecoveredValue1630: {
         if (recoveredValue1629 >= 0) {
                  recoveredValue1634 = (float)(recoveredValue1618);
                  break joinrecoveredValue1630;
               } else {
                  float recoveredValue1632 = recoveredValue1622;
                  recoveredValue1634 = (float)(recoveredValue1632);
                  break joinrecoveredValue1630;
               }
               }
               float recoveredValue1635 = (recoveredValue1634 - recoveredValue1628);
               float recoveredValue1636 = (recoveredValue1635 * 2.0F);
               float recoveredValue1637 = recoveredValue1636;
               float recoveredValue1638 = (recoveredValue1628 % recoveredValue1637);
               float recoveredValue1639 = recoveredValue1638;
               int recoveredValue1640 = (recoveredValue1638 < 0.0F ? -1 : recoveredValue1638 == 0.0F ? 0 : 1);
               float recoveredValue1646;
               joinrecoveredValue1641: {
         if (recoveredValue1640 >= 0) {
                  recoveredValue1646 = (float)(recoveredValue1639);
                  break joinrecoveredValue1641;
               } else {
                  float recoveredValue1643 = (recoveredValue1639 + recoveredValue1637);
                  float recoveredValue1644 = recoveredValue1643;
                  recoveredValue1646 = (float)(recoveredValue1644);
                  break joinrecoveredValue1641;
               }
               }
               com.spire.presentation.packages.sprnoaa recoveredValue1658 = new com.spire.presentation.packages.sprnoaa((int)(((int)(recoveredValue1574))), (com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((recoveredValue1637 * 4096.0F)))))))))), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((((recoveredValue1646 / recoveredValue1637)) * 256.0F)))))))))));
               com.spire.presentation.packages.sprnoaa recoveredValue1659 = recoveredValue1658;
               java.lang.StringBuilder recoveredValue1661 = new java.lang.StringBuilder();
               java.lang.String recoveredValue1662 = "Q$b";
               java.lang.String recoveredValue1663 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1662));
               java.lang.StringBuilder recoveredValue1664 = ((java.lang.StringBuilder)(recoveredValue1661)).insert((int)(0), (java.lang.String)(recoveredValue1663));
               java.lang.String recoveredValue1665 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
               java.lang.StringBuilder recoveredValue1666 = ((java.lang.StringBuilder)(recoveredValue1664)).append((java.lang.String)(recoveredValue1665));
               java.lang.StringBuilder recoveredValue1667 = ((java.lang.StringBuilder)(recoveredValue1666)).append((char)((char)(95)));
               int recoveredValue1668 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1659)).spr_u203C_;
               java.lang.String recoveredValue1669 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1668));
               java.lang.StringBuilder recoveredValue1670 = ((java.lang.StringBuilder)(recoveredValue1667)).append((java.lang.String)(recoveredValue1669));
               java.lang.StringBuilder recoveredValue1671 = ((java.lang.StringBuilder)(recoveredValue1670)).append((char)((char)(95)));
               java.lang.String recoveredValue1672 = "YI";
               java.lang.String recoveredValue1673 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1672));
               java.lang.Object[] recoveredValue1674 = new java.lang.Object[1];
               int recoveredValue1675 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1659)).spr_u201D_;
               java.lang.Integer recoveredValue1676 = java.lang.Integer.valueOf((int)(recoveredValue1675));
               ((java.lang.Object[])(recoveredValue1674))[0] = recoveredValue1676;
               java.lang.String recoveredValue1677 = java.lang.String.format((java.lang.String)(recoveredValue1673), (java.lang.Object[])(recoveredValue1674));
               java.lang.StringBuilder recoveredValue1678 = ((java.lang.StringBuilder)(recoveredValue1671)).append((java.lang.String)(recoveredValue1677));
               java.lang.StringBuilder recoveredValue1679 = ((java.lang.StringBuilder)(recoveredValue1678)).append((char)((char)(95)));
               java.lang.String recoveredValue1680 = "fE";
               java.lang.String recoveredValue1681 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1680));
               java.lang.Object[] recoveredValue1682 = new java.lang.Object[1];
               int recoveredValue1683 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1659)).spr_u2031_;
               java.lang.Integer recoveredValue1684 = java.lang.Integer.valueOf((int)(recoveredValue1683));
               ((java.lang.Object[])(recoveredValue1682))[0] = recoveredValue1684;
               java.lang.String recoveredValue1685 = java.lang.String.format((java.lang.String)(recoveredValue1681), (java.lang.Object[])(recoveredValue1682));
               java.lang.StringBuilder recoveredValue1686 = ((java.lang.StringBuilder)(recoveredValue1679)).append((java.lang.String)(recoveredValue1685));
               java.lang.String recoveredValue1687 = ((java.lang.StringBuilder)(recoveredValue1686)).toString();
               java.lang.String recoveredValue1688 = recoveredValue1687;
               com.spire.presentation.packages.sprxqaa recoveredValue1689 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue1690 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1689)).spr_u00A9_;
               java.lang.Object recoveredValue1691 = ((com.spire.presentation.packages.spralq)(recoveredValue1690)).get((java.lang.Object)(recoveredValue1688));
               joinrecoveredValue1692: {
         if (recoveredValue1691 != null) {
                  
                  break joinrecoveredValue1692;
               } else {
                  com.spire.presentation.packages.sprxqaa recoveredValue1694 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                  com.spire.presentation.packages.spralq recoveredValue1695 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1694)).spr_u00A9_;
                  java.lang.Object recoveredValue1696 = ((com.spire.presentation.packages.spralq)(recoveredValue1695)).put((java.lang.Object)(recoveredValue1688), (java.lang.Object)(recoveredValue1659));
                  
                  break joinrecoveredValue1692;
               }
               }
               return (java.lang.String)(recoveredValue1688);
            } else {
               com.spire.presentation.packages.sprsuja[] recoveredValue1698 = new com.spire.presentation.packages.sprsuja[4];
               com.spire.presentation.packages.sprsuja recoveredValue1702 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2580__u2509_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u250E__u250A_())));
               ((java.lang.Object[])(recoveredValue1698))[0] = recoveredValue1702;
               com.spire.presentation.packages.sprsuja recoveredValue1706 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2109__u2513_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u250E__u250A_())));
               ((java.lang.Object[])(recoveredValue1698))[1] = recoveredValue1706;
               com.spire.presentation.packages.sprsuja recoveredValue1710 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2109__u2513_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2518__u250A_())));
               ((java.lang.Object[])(recoveredValue1698))[2] = recoveredValue1710;
               com.spire.presentation.packages.sprsuja recoveredValue1714 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2580__u2509_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1576)).spr_u2518__u250A_())));
               ((java.lang.Object[])(recoveredValue1698))[3] = recoveredValue1714;
               com.spire.presentation.packages.sprsuja[] recoveredValue1715 = recoveredValue1698;
               com.spire.presentation.packages.sprfqja recoveredValue1717 = new com.spire.presentation.packages.sprfqja();
               com.spire.presentation.packages.sprfqja recoveredValue1718 = recoveredValue1717;
               float recoveredValue1719 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
               float recoveredValue1720 = -(recoveredValue1719);
               com.spire.presentation.packages.sprsuja recoveredValue1721 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
               ((com.spire.presentation.packages.sprfqja)(recoveredValue1718)).spr_u203C__u2520_((float)(recoveredValue1720), (com.spire.presentation.packages.sprsuja)(recoveredValue1721));
               ((com.spire.presentation.packages.sprfqja)(recoveredValue1718)).spr_u2525__u2515_((com.spire.presentation.packages.sprsuja[])(recoveredValue1715));
               com.spire.presentation.packages.sprsuja recoveredValue1722 = recoveredValue1715[0];
               float recoveredValue1723 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1722)).spr_u2546__uFEFF__u2014_();
               com.spire.presentation.packages.sprsuja recoveredValue1724 = recoveredValue1715[0];
               float recoveredValue1725 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1724)).spr_u3181_();
               float recoveredValue1726 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1723), (float)(recoveredValue1725), (float)(recoveredValue1574));
               float recoveredValue1727 = recoveredValue1726;
               float recoveredValue1728 = recoveredValue1726;
               float recoveredValue1729 = recoveredValue1726;
               int recoveredValue1730 = 1;
               float recoveredValue1731 = (float)(recoveredValue1727);
               float recoveredValue1732 = (float)(recoveredValue1729);
               float recoveredValue1733 = (float)(recoveredValue1728);
               int recoveredValue1734 = (int)(recoveredValue1730);
               int recoveredValue1735 = (int)(1);
               looprecoveredValue1736: while (true) {
                  int recoveredValue1737 = recoveredValue1715.length;
                  if (recoveredValue1735 >= recoveredValue1737) {
                     float recoveredValue1738 = (recoveredValue1733 - recoveredValue1732);
                     float recoveredValue1739 = (recoveredValue1738 * 2.0F);
                     float recoveredValue1740 = recoveredValue1739;
                     float recoveredValue1741 = (recoveredValue1732 % recoveredValue1740);
                     float recoveredValue1742 = recoveredValue1741;
                     int recoveredValue1743 = (recoveredValue1741 < 0.0F ? -1 : recoveredValue1741 == 0.0F ? 0 : 1);
                     float recoveredValue1749;
                     joinrecoveredValue1744: {
               if (recoveredValue1743 >= 0) {
                        recoveredValue1749 = (float)(recoveredValue1742);
                        break joinrecoveredValue1744;
                     } else {
                        float recoveredValue1746 = (recoveredValue1742 + recoveredValue1740);
                        float recoveredValue1747 = recoveredValue1746;
                        recoveredValue1749 = (float)(recoveredValue1747);
                        break joinrecoveredValue1744;
                     }
                     }
                     com.spire.presentation.packages.sprnoaa recoveredValue1761 = new com.spire.presentation.packages.sprnoaa((int)(((int)(recoveredValue1574))), (com.spire.presentation.packages.spragp)(recoveredValue11), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((recoveredValue1740 * 4096.0F)))))))))), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((((recoveredValue1749 / recoveredValue1740)) * 256.0F)))))))))));
                     com.spire.presentation.packages.sprnoaa recoveredValue1762 = recoveredValue1761;
                     java.lang.StringBuilder recoveredValue1764 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue1765 = "Q$b";
                     java.lang.String recoveredValue1766 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1765));
                     java.lang.StringBuilder recoveredValue1767 = ((java.lang.StringBuilder)(recoveredValue1764)).insert((int)(0), (java.lang.String)(recoveredValue1766));
                     java.lang.String recoveredValue1768 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue11));
                     java.lang.StringBuilder recoveredValue1769 = ((java.lang.StringBuilder)(recoveredValue1767)).append((java.lang.String)(recoveredValue1768));
                     java.lang.StringBuilder recoveredValue1770 = ((java.lang.StringBuilder)(recoveredValue1769)).append((char)((char)(95)));
                     int recoveredValue1771 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1762)).spr_u203C_;
                     java.lang.String recoveredValue1772 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1771));
                     java.lang.StringBuilder recoveredValue1773 = ((java.lang.StringBuilder)(recoveredValue1770)).append((java.lang.String)(recoveredValue1772));
                     java.lang.StringBuilder recoveredValue1774 = ((java.lang.StringBuilder)(recoveredValue1773)).append((char)((char)(95)));
                     java.lang.String recoveredValue1775 = "YI";
                     java.lang.String recoveredValue1776 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1775));
                     java.lang.Object[] recoveredValue1777 = new java.lang.Object[1];
                     int recoveredValue1778 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1762)).spr_u201D_;
                     java.lang.Integer recoveredValue1779 = java.lang.Integer.valueOf((int)(recoveredValue1778));
                     ((java.lang.Object[])(recoveredValue1777))[0] = recoveredValue1779;
                     java.lang.String recoveredValue1780 = java.lang.String.format((java.lang.String)(recoveredValue1776), (java.lang.Object[])(recoveredValue1777));
                     java.lang.StringBuilder recoveredValue1781 = ((java.lang.StringBuilder)(recoveredValue1774)).append((java.lang.String)(recoveredValue1780));
                     java.lang.StringBuilder recoveredValue1782 = ((java.lang.StringBuilder)(recoveredValue1781)).append((char)((char)(95)));
                     java.lang.String recoveredValue1783 = "fE";
                     java.lang.String recoveredValue1784 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1783));
                     java.lang.Object[] recoveredValue1785 = new java.lang.Object[1];
                     int recoveredValue1786 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1762)).spr_u2031_;
                     java.lang.Integer recoveredValue1787 = java.lang.Integer.valueOf((int)(recoveredValue1786));
                     ((java.lang.Object[])(recoveredValue1785))[0] = recoveredValue1787;
                     java.lang.String recoveredValue1788 = java.lang.String.format((java.lang.String)(recoveredValue1784), (java.lang.Object[])(recoveredValue1785));
                     java.lang.StringBuilder recoveredValue1789 = ((java.lang.StringBuilder)(recoveredValue1782)).append((java.lang.String)(recoveredValue1788));
                     java.lang.String recoveredValue1790 = ((java.lang.StringBuilder)(recoveredValue1789)).toString();
                     java.lang.String recoveredValue1791 = recoveredValue1790;
                     com.spire.presentation.packages.sprxqaa recoveredValue1792 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                     com.spire.presentation.packages.spralq recoveredValue1793 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1792)).spr_u00A9_;
                     java.lang.Object recoveredValue1794 = ((com.spire.presentation.packages.spralq)(recoveredValue1793)).get((java.lang.Object)(recoveredValue1791));
                     joinrecoveredValue1795: {
               if (recoveredValue1794 != null) {
                        
                        break joinrecoveredValue1795;
                     } else {
                        com.spire.presentation.packages.sprxqaa recoveredValue1797 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue1798 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1797)).spr_u00A9_;
                        java.lang.Object recoveredValue1799 = ((com.spire.presentation.packages.spralq)(recoveredValue1798)).put((java.lang.Object)(recoveredValue1791), (java.lang.Object)(recoveredValue1762));
                        
                        break joinrecoveredValue1795;
                     }
                     }
                     return (java.lang.String)(recoveredValue1791);
                  } else {
                     com.spire.presentation.packages.sprsuja recoveredValue1801 = recoveredValue1715[recoveredValue1734];
                     float recoveredValue1802 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1801)).spr_u2546__uFEFF__u2014_();
                     com.spire.presentation.packages.sprsuja recoveredValue1803 = recoveredValue1715[recoveredValue1734];
                     float recoveredValue1804 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1803)).spr_u3181_();
                     float recoveredValue1805 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1802), (float)(recoveredValue1804), (float)(recoveredValue1574));
                     float recoveredValue1806 = recoveredValue1805;
                     int recoveredValue1807 = (recoveredValue1732 > recoveredValue1806 ? 1 : recoveredValue1732 == recoveredValue1806 ? 0 : -1);
                     float recoveredValue1812;
                     joinrecoveredValue1808: {
               if (recoveredValue1807 <= 0) {
                        recoveredValue1812 = (float)(recoveredValue1732);
                        break joinrecoveredValue1808;
                     } else {
                        float recoveredValue1810 = recoveredValue1806;
                        recoveredValue1812 = (float)(recoveredValue1810);
                        break joinrecoveredValue1808;
                     }
                     }
                     int recoveredValue1813 = (recoveredValue1733 < recoveredValue1806 ? -1 : recoveredValue1733 == recoveredValue1806 ? 0 : 1);
                     float recoveredValue1818;
                     joinrecoveredValue1814: {
               if (recoveredValue1813 >= 0) {
                        recoveredValue1818 = (float)(recoveredValue1733);
                        break joinrecoveredValue1814;
                     } else {
                        float recoveredValue1816 = recoveredValue1806;
                        recoveredValue1818 = (float)(recoveredValue1816);
                        break joinrecoveredValue1814;
                     }
                     }
                     int recoveredValue1819 = recoveredValue1734 + (1);
                     float recoveredValue1820 = (float)(recoveredValue1806);
                     float recoveredValue1821 = (float)(recoveredValue1812);
                     float recoveredValue1822 = (float)(recoveredValue1818);
                     int recoveredValue1823 = (int)(recoveredValue1819);
                     int recoveredValue1824 = (int)(recoveredValue1819);
                     recoveredValue1731 = recoveredValue1820;
                     recoveredValue1732 = recoveredValue1821;
                     recoveredValue1733 = recoveredValue1822;
                     recoveredValue1734 = recoveredValue1823;
                     recoveredValue1735 = recoveredValue1824;
                     continue looprecoveredValue1736;
                  }
               }
            }
         } else {
            float recoveredValue1825 = (recoveredValue1567 - 180.0F);
            float recoveredValue1826 = recoveredValue1825;
            int recoveredValue1827 = ((com.spire.presentation.packages.spragp)(recoveredValue11)).size();
            int recoveredValue1828 = recoveredValue1827;
            com.spire.presentation.packages.spragp recoveredValue1830 = new com.spire.presentation.packages.spragp((int)(recoveredValue1828));
            com.spire.presentation.packages.spragp recoveredValue1831 = recoveredValue1830;
            int recoveredValue1832 = 0;
            int recoveredValue1833 = (int)(recoveredValue1832);
            int recoveredValue1834 = (int)(0);
            looprecoveredValue1835: while (true) {
               if (recoveredValue1834 >= recoveredValue1828) {
                  com.spire.presentation.packages.spragp recoveredValue1836 = recoveredValue1831;
                  float recoveredValue1837 = (recoveredValue1826 / 1.0F);
                  float recoveredValue1838 = (recoveredValue1837 + 0.5F);
                  int recoveredValue1839 = (int)(recoveredValue1838);
                  int recoveredValue1840 = (recoveredValue1839 * 1);
                  float recoveredValue1841 = (float)(recoveredValue1840);
                  float recoveredValue1842 = recoveredValue1841;
                  com.spire.presentation.packages.sprgeja recoveredValue1843 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2534__u2026_();
                  com.spire.presentation.packages.sprgeja recoveredValue1844 = recoveredValue1843;
                  float recoveredValue1845 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
                  float recoveredValue1846 = java.lang.Math.abs((float)(recoveredValue1845));
                  double recoveredValue1847 = (double)(recoveredValue1846);
                  int recoveredValue1848 = (recoveredValue1847 > 0.1D ? 1 : recoveredValue1847 == 0.1D ? 0 : -1);
                  if (recoveredValue1848 <= 0) {
                     float recoveredValue1849 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2580__u2509_();
                     float recoveredValue1850 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u250E__u250A_();
                     float recoveredValue1851 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1849), (float)(recoveredValue1850), (float)(recoveredValue1842));
                     float recoveredValue1852 = recoveredValue1851;
                     float recoveredValue1853 = recoveredValue1851;
                     float recoveredValue1854 = recoveredValue1851;
                     float recoveredValue1855 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2109__u2513_();
                     float recoveredValue1856 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u250E__u250A_();
                     float recoveredValue1857 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1855), (float)(recoveredValue1856), (float)(recoveredValue1842));
                     float recoveredValue1858 = recoveredValue1857;
                     int recoveredValue1859 = (recoveredValue1854 > recoveredValue1858 ? 1 : recoveredValue1854 == recoveredValue1858 ? 0 : -1);
                     float recoveredValue1864;
                     joinrecoveredValue1860: {
               if (recoveredValue1859 <= 0) {
                        recoveredValue1864 = (float)(recoveredValue1854);
                        break joinrecoveredValue1860;
                     } else {
                        float recoveredValue1862 = recoveredValue1858;
                        recoveredValue1864 = (float)(recoveredValue1862);
                        break joinrecoveredValue1860;
                     }
                     }
                     int recoveredValue1865 = (recoveredValue1853 < recoveredValue1858 ? -1 : recoveredValue1853 == recoveredValue1858 ? 0 : 1);
                     float recoveredValue1870;
                     joinrecoveredValue1866: {
               if (recoveredValue1865 >= 0) {
                        recoveredValue1870 = (float)(recoveredValue1853);
                        break joinrecoveredValue1866;
                     } else {
                        float recoveredValue1868 = recoveredValue1858;
                        recoveredValue1870 = (float)(recoveredValue1868);
                        break joinrecoveredValue1866;
                     }
                     }
                     float recoveredValue1871 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2109__u2513_();
                     float recoveredValue1872 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2518__u250A_();
                     float recoveredValue1873 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1871), (float)(recoveredValue1872), (float)(recoveredValue1842));
                     float recoveredValue1874 = recoveredValue1873;
                     int recoveredValue1875 = (recoveredValue1864 > recoveredValue1874 ? 1 : recoveredValue1864 == recoveredValue1874 ? 0 : -1);
                     float recoveredValue1880;
                     joinrecoveredValue1876: {
               if (recoveredValue1875 <= 0) {
                        recoveredValue1880 = (float)(recoveredValue1864);
                        break joinrecoveredValue1876;
                     } else {
                        float recoveredValue1878 = recoveredValue1874;
                        recoveredValue1880 = (float)(recoveredValue1878);
                        break joinrecoveredValue1876;
                     }
                     }
                     int recoveredValue1881 = (recoveredValue1870 < recoveredValue1874 ? -1 : recoveredValue1870 == recoveredValue1874 ? 0 : 1);
                     float recoveredValue1886;
                     joinrecoveredValue1882: {
               if (recoveredValue1881 >= 0) {
                        recoveredValue1886 = (float)(recoveredValue1870);
                        break joinrecoveredValue1882;
                     } else {
                        float recoveredValue1884 = recoveredValue1874;
                        recoveredValue1886 = (float)(recoveredValue1884);
                        break joinrecoveredValue1882;
                     }
                     }
                     float recoveredValue1887 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2580__u2509_();
                     float recoveredValue1888 = ((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2518__u250A_();
                     float recoveredValue1889 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1887), (float)(recoveredValue1888), (float)(recoveredValue1842));
                     float recoveredValue1890 = recoveredValue1889;
                     int recoveredValue1891 = (recoveredValue1880 > recoveredValue1890 ? 1 : recoveredValue1880 == recoveredValue1890 ? 0 : -1);
                     float recoveredValue1896;
                     joinrecoveredValue1892: {
               if (recoveredValue1891 <= 0) {
                        recoveredValue1896 = (float)(recoveredValue1880);
                        break joinrecoveredValue1892;
                     } else {
                        float recoveredValue1894 = recoveredValue1890;
                        recoveredValue1896 = (float)(recoveredValue1894);
                        break joinrecoveredValue1892;
                     }
                     }
                     int recoveredValue1897 = (recoveredValue1886 < recoveredValue1890 ? -1 : recoveredValue1886 == recoveredValue1890 ? 0 : 1);
                     float recoveredValue1902;
                     joinrecoveredValue1898: {
               if (recoveredValue1897 >= 0) {
                        recoveredValue1902 = (float)(recoveredValue1886);
                        break joinrecoveredValue1898;
                     } else {
                        float recoveredValue1900 = recoveredValue1890;
                        recoveredValue1902 = (float)(recoveredValue1900);
                        break joinrecoveredValue1898;
                     }
                     }
                     float recoveredValue1903 = (recoveredValue1902 - recoveredValue1896);
                     float recoveredValue1904 = (recoveredValue1903 * 2.0F);
                     float recoveredValue1905 = recoveredValue1904;
                     float recoveredValue1906 = (recoveredValue1896 % recoveredValue1905);
                     float recoveredValue1907 = recoveredValue1906;
                     int recoveredValue1908 = (recoveredValue1906 < 0.0F ? -1 : recoveredValue1906 == 0.0F ? 0 : 1);
                     float recoveredValue1914;
                     joinrecoveredValue1909: {
               if (recoveredValue1908 >= 0) {
                        recoveredValue1914 = (float)(recoveredValue1907);
                        break joinrecoveredValue1909;
                     } else {
                        float recoveredValue1911 = (recoveredValue1907 + recoveredValue1905);
                        float recoveredValue1912 = recoveredValue1911;
                        recoveredValue1914 = (float)(recoveredValue1912);
                        break joinrecoveredValue1909;
                     }
                     }
                     com.spire.presentation.packages.sprnoaa recoveredValue1926 = new com.spire.presentation.packages.sprnoaa((int)(((int)(recoveredValue1842))), (com.spire.presentation.packages.spragp)(recoveredValue1836), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((recoveredValue1905 * 4096.0F)))))))))), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((((recoveredValue1914 / recoveredValue1905)) * 256.0F)))))))))));
                     com.spire.presentation.packages.sprnoaa recoveredValue1927 = recoveredValue1926;
                     java.lang.StringBuilder recoveredValue1929 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue1930 = "Q$b";
                     java.lang.String recoveredValue1931 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1930));
                     java.lang.StringBuilder recoveredValue1932 = ((java.lang.StringBuilder)(recoveredValue1929)).insert((int)(0), (java.lang.String)(recoveredValue1931));
                     java.lang.String recoveredValue1933 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue1836));
                     java.lang.StringBuilder recoveredValue1934 = ((java.lang.StringBuilder)(recoveredValue1932)).append((java.lang.String)(recoveredValue1933));
                     java.lang.StringBuilder recoveredValue1935 = ((java.lang.StringBuilder)(recoveredValue1934)).append((char)((char)(95)));
                     int recoveredValue1936 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1927)).spr_u203C_;
                     java.lang.String recoveredValue1937 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue1936));
                     java.lang.StringBuilder recoveredValue1938 = ((java.lang.StringBuilder)(recoveredValue1935)).append((java.lang.String)(recoveredValue1937));
                     java.lang.StringBuilder recoveredValue1939 = ((java.lang.StringBuilder)(recoveredValue1938)).append((char)((char)(95)));
                     java.lang.String recoveredValue1940 = "YI";
                     java.lang.String recoveredValue1941 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue1940));
                     java.lang.Object[] recoveredValue1942 = new java.lang.Object[1];
                     int recoveredValue1943 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1927)).spr_u201D_;
                     java.lang.Integer recoveredValue1944 = java.lang.Integer.valueOf((int)(recoveredValue1943));
                     ((java.lang.Object[])(recoveredValue1942))[0] = recoveredValue1944;
                     java.lang.String recoveredValue1945 = java.lang.String.format((java.lang.String)(recoveredValue1941), (java.lang.Object[])(recoveredValue1942));
                     java.lang.StringBuilder recoveredValue1946 = ((java.lang.StringBuilder)(recoveredValue1939)).append((java.lang.String)(recoveredValue1945));
                     java.lang.StringBuilder recoveredValue1947 = ((java.lang.StringBuilder)(recoveredValue1946)).append((char)((char)(95)));
                     java.lang.String recoveredValue1948 = "fE";
                     java.lang.String recoveredValue1949 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue1948));
                     java.lang.Object[] recoveredValue1950 = new java.lang.Object[1];
                     int recoveredValue1951 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue1927)).spr_u2031_;
                     java.lang.Integer recoveredValue1952 = java.lang.Integer.valueOf((int)(recoveredValue1951));
                     ((java.lang.Object[])(recoveredValue1950))[0] = recoveredValue1952;
                     java.lang.String recoveredValue1953 = java.lang.String.format((java.lang.String)(recoveredValue1949), (java.lang.Object[])(recoveredValue1950));
                     java.lang.StringBuilder recoveredValue1954 = ((java.lang.StringBuilder)(recoveredValue1947)).append((java.lang.String)(recoveredValue1953));
                     java.lang.String recoveredValue1955 = ((java.lang.StringBuilder)(recoveredValue1954)).toString();
                     java.lang.String recoveredValue1956 = recoveredValue1955;
                     com.spire.presentation.packages.sprxqaa recoveredValue1957 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                     com.spire.presentation.packages.spralq recoveredValue1958 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1957)).spr_u00A9_;
                     java.lang.Object recoveredValue1959 = ((com.spire.presentation.packages.spralq)(recoveredValue1958)).get((java.lang.Object)(recoveredValue1956));
                     joinrecoveredValue1960: {
               if (recoveredValue1959 != null) {
                        
                        break joinrecoveredValue1960;
                     } else {
                        com.spire.presentation.packages.sprxqaa recoveredValue1962 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                        com.spire.presentation.packages.spralq recoveredValue1963 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue1962)).spr_u00A9_;
                        java.lang.Object recoveredValue1964 = ((com.spire.presentation.packages.spralq)(recoveredValue1963)).put((java.lang.Object)(recoveredValue1956), (java.lang.Object)(recoveredValue1927));
                        
                        break joinrecoveredValue1960;
                     }
                     }
                     return (java.lang.String)(recoveredValue1956);
                  } else {
                     com.spire.presentation.packages.sprsuja[] recoveredValue1966 = new com.spire.presentation.packages.sprsuja[4];
                     com.spire.presentation.packages.sprsuja recoveredValue1970 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2580__u2509_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u250E__u250A_())));
                     ((java.lang.Object[])(recoveredValue1966))[0] = recoveredValue1970;
                     com.spire.presentation.packages.sprsuja recoveredValue1974 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2109__u2513_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u250E__u250A_())));
                     ((java.lang.Object[])(recoveredValue1966))[1] = recoveredValue1974;
                     com.spire.presentation.packages.sprsuja recoveredValue1978 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2109__u2513_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2518__u250A_())));
                     ((java.lang.Object[])(recoveredValue1966))[2] = recoveredValue1978;
                     com.spire.presentation.packages.sprsuja recoveredValue1982 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2580__u2509_())), (float)((((com.spire.presentation.packages.sprgeja)(recoveredValue1844)).spr_u2518__u250A_())));
                     ((java.lang.Object[])(recoveredValue1966))[3] = recoveredValue1982;
                     com.spire.presentation.packages.sprsuja[] recoveredValue1983 = recoveredValue1966;
                     com.spire.presentation.packages.sprfqja recoveredValue1985 = new com.spire.presentation.packages.sprfqja();
                     com.spire.presentation.packages.sprfqja recoveredValue1986 = recoveredValue1985;
                     float recoveredValue1987 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
                     float recoveredValue1988 = -(recoveredValue1987);
                     com.spire.presentation.packages.sprsuja recoveredValue1989 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
                     ((com.spire.presentation.packages.sprfqja)(recoveredValue1986)).spr_u203C__u2520_((float)(recoveredValue1988), (com.spire.presentation.packages.sprsuja)(recoveredValue1989));
                     ((com.spire.presentation.packages.sprfqja)(recoveredValue1986)).spr_u2525__u2515_((com.spire.presentation.packages.sprsuja[])(recoveredValue1983));
                     com.spire.presentation.packages.sprsuja recoveredValue1990 = recoveredValue1983[0];
                     float recoveredValue1991 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1990)).spr_u2546__uFEFF__u2014_();
                     com.spire.presentation.packages.sprsuja recoveredValue1992 = recoveredValue1983[0];
                     float recoveredValue1993 = ((com.spire.presentation.packages.sprsuja)(recoveredValue1992)).spr_u3181_();
                     float recoveredValue1994 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue1991), (float)(recoveredValue1993), (float)(recoveredValue1842));
                     float recoveredValue1995 = recoveredValue1994;
                     float recoveredValue1996 = recoveredValue1994;
                     float recoveredValue1997 = recoveredValue1994;
                     int recoveredValue1998 = 1;
                     float recoveredValue1999 = (float)(recoveredValue1995);
                     float recoveredValue2000 = (float)(recoveredValue1997);
                     float recoveredValue2001 = (float)(recoveredValue1996);
                     int recoveredValue2002 = (int)(recoveredValue1998);
                     int recoveredValue2003 = (int)(1);
                     looprecoveredValue2004: while (true) {
                        int recoveredValue2005 = recoveredValue1983.length;
                        if (recoveredValue2003 >= recoveredValue2005) {
                           float recoveredValue2006 = (recoveredValue2001 - recoveredValue2000);
                           float recoveredValue2007 = (recoveredValue2006 * 2.0F);
                           float recoveredValue2008 = recoveredValue2007;
                           float recoveredValue2009 = (recoveredValue2000 % recoveredValue2008);
                           float recoveredValue2010 = recoveredValue2009;
                           int recoveredValue2011 = (recoveredValue2009 < 0.0F ? -1 : recoveredValue2009 == 0.0F ? 0 : 1);
                           float recoveredValue2017;
                           joinrecoveredValue2012: {
                     if (recoveredValue2011 >= 0) {
                              recoveredValue2017 = (float)(recoveredValue2010);
                              break joinrecoveredValue2012;
                           } else {
                              float recoveredValue2014 = (recoveredValue2010 + recoveredValue2008);
                              float recoveredValue2015 = recoveredValue2014;
                              recoveredValue2017 = (float)(recoveredValue2015);
                              break joinrecoveredValue2012;
                           }
                           }
                           com.spire.presentation.packages.sprnoaa recoveredValue2029 = new com.spire.presentation.packages.sprnoaa((int)(((int)(recoveredValue1842))), (com.spire.presentation.packages.spragp)(recoveredValue1836), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((recoveredValue2008 * 4096.0F)))))))))), (int)(((int)((com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(((double)(((((recoveredValue2017 / recoveredValue2008)) * 256.0F)))))))))));
                           com.spire.presentation.packages.sprnoaa recoveredValue2030 = recoveredValue2029;
                           java.lang.StringBuilder recoveredValue2032 = new java.lang.StringBuilder();
                           java.lang.String recoveredValue2033 = "Q$b";
                           java.lang.String recoveredValue2034 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue2033));
                           java.lang.StringBuilder recoveredValue2035 = ((java.lang.StringBuilder)(recoveredValue2032)).insert((int)(0), (java.lang.String)(recoveredValue2034));
                           java.lang.String recoveredValue2036 = com.spire.presentation.packages.sprjwaa.spr_u3027__u3181_((com.spire.presentation.packages.spragp)(recoveredValue1836));
                           java.lang.StringBuilder recoveredValue2037 = ((java.lang.StringBuilder)(recoveredValue2035)).append((java.lang.String)(recoveredValue2036));
                           java.lang.StringBuilder recoveredValue2038 = ((java.lang.StringBuilder)(recoveredValue2037)).append((char)((char)(95)));
                           int recoveredValue2039 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue2030)).spr_u203C_;
                           java.lang.String recoveredValue2040 = com.spire.presentation.packages.spruwga.spr_u2243_((int)(recoveredValue2039));
                           java.lang.StringBuilder recoveredValue2041 = ((java.lang.StringBuilder)(recoveredValue2038)).append((java.lang.String)(recoveredValue2040));
                           java.lang.StringBuilder recoveredValue2042 = ((java.lang.StringBuilder)(recoveredValue2041)).append((char)((char)(95)));
                           java.lang.String recoveredValue2043 = "YI";
                           java.lang.String recoveredValue2044 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue2043));
                           java.lang.Object[] recoveredValue2045 = new java.lang.Object[1];
                           int recoveredValue2046 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue2030)).spr_u201D_;
                           java.lang.Integer recoveredValue2047 = java.lang.Integer.valueOf((int)(recoveredValue2046));
                           ((java.lang.Object[])(recoveredValue2045))[0] = recoveredValue2047;
                           java.lang.String recoveredValue2048 = java.lang.String.format((java.lang.String)(recoveredValue2044), (java.lang.Object[])(recoveredValue2045));
                           java.lang.StringBuilder recoveredValue2049 = ((java.lang.StringBuilder)(recoveredValue2042)).append((java.lang.String)(recoveredValue2048));
                           java.lang.StringBuilder recoveredValue2050 = ((java.lang.StringBuilder)(recoveredValue2049)).append((char)((char)(95)));
                           java.lang.String recoveredValue2051 = "fE";
                           java.lang.String recoveredValue2052 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue2051));
                           java.lang.Object[] recoveredValue2053 = new java.lang.Object[1];
                           int recoveredValue2054 = ((com.spire.presentation.packages.sprnoaa)(recoveredValue2030)).spr_u2031_;
                           java.lang.Integer recoveredValue2055 = java.lang.Integer.valueOf((int)(recoveredValue2054));
                           ((java.lang.Object[])(recoveredValue2053))[0] = recoveredValue2055;
                           java.lang.String recoveredValue2056 = java.lang.String.format((java.lang.String)(recoveredValue2052), (java.lang.Object[])(recoveredValue2053));
                           java.lang.StringBuilder recoveredValue2057 = ((java.lang.StringBuilder)(recoveredValue2050)).append((java.lang.String)(recoveredValue2056));
                           java.lang.String recoveredValue2058 = ((java.lang.StringBuilder)(recoveredValue2057)).toString();
                           java.lang.String recoveredValue2059 = recoveredValue2058;
                           com.spire.presentation.packages.sprxqaa recoveredValue2060 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                           com.spire.presentation.packages.spralq recoveredValue2061 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue2060)).spr_u00A9_;
                           java.lang.Object recoveredValue2062 = ((com.spire.presentation.packages.spralq)(recoveredValue2061)).get((java.lang.Object)(recoveredValue2059));
                           joinrecoveredValue2063: {
                     if (recoveredValue2062 != null) {
                              
                              break joinrecoveredValue2063;
                           } else {
                              com.spire.presentation.packages.sprxqaa recoveredValue2065 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
                              com.spire.presentation.packages.spralq recoveredValue2066 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue2065)).spr_u00A9_;
                              java.lang.Object recoveredValue2067 = ((com.spire.presentation.packages.spralq)(recoveredValue2066)).put((java.lang.Object)(recoveredValue2059), (java.lang.Object)(recoveredValue2030));
                              
                              break joinrecoveredValue2063;
                           }
                           }
                           return (java.lang.String)(recoveredValue2059);
                        } else {
                           com.spire.presentation.packages.sprsuja recoveredValue2069 = recoveredValue1983[recoveredValue2002];
                           float recoveredValue2070 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2069)).spr_u2546__uFEFF__u2014_();
                           com.spire.presentation.packages.sprsuja recoveredValue2071 = recoveredValue1983[recoveredValue2002];
                           float recoveredValue2072 = ((com.spire.presentation.packages.sprsuja)(recoveredValue2071)).spr_u3181_();
                           float recoveredValue2073 = com.spire.presentation.packages.sprjwaa.spr_u2535__u322E__u20DE_((float)(recoveredValue2070), (float)(recoveredValue2072), (float)(recoveredValue1842));
                           float recoveredValue2074 = recoveredValue2073;
                           int recoveredValue2075 = (recoveredValue2000 > recoveredValue2074 ? 1 : recoveredValue2000 == recoveredValue2074 ? 0 : -1);
                           float recoveredValue2080;
                           joinrecoveredValue2076: {
                     if (recoveredValue2075 <= 0) {
                              recoveredValue2080 = (float)(recoveredValue2000);
                              break joinrecoveredValue2076;
                           } else {
                              float recoveredValue2078 = recoveredValue2074;
                              recoveredValue2080 = (float)(recoveredValue2078);
                              break joinrecoveredValue2076;
                           }
                           }
                           int recoveredValue2081 = (recoveredValue2001 < recoveredValue2074 ? -1 : recoveredValue2001 == recoveredValue2074 ? 0 : 1);
                           float recoveredValue2086;
                           joinrecoveredValue2082: {
                     if (recoveredValue2081 >= 0) {
                              recoveredValue2086 = (float)(recoveredValue2001);
                              break joinrecoveredValue2082;
                           } else {
                              float recoveredValue2084 = recoveredValue2074;
                              recoveredValue2086 = (float)(recoveredValue2084);
                              break joinrecoveredValue2082;
                           }
                           }
                           int recoveredValue2087 = recoveredValue2002 + (1);
                           float recoveredValue2088 = (float)(recoveredValue2074);
                           float recoveredValue2089 = (float)(recoveredValue2080);
                           float recoveredValue2090 = (float)(recoveredValue2086);
                           int recoveredValue2091 = (int)(recoveredValue2087);
                           int recoveredValue2092 = (int)(recoveredValue2087);
                           recoveredValue1999 = recoveredValue2088;
                           recoveredValue2000 = recoveredValue2089;
                           recoveredValue2001 = recoveredValue2090;
                           recoveredValue2002 = recoveredValue2091;
                           recoveredValue2003 = recoveredValue2092;
                           continue looprecoveredValue2004;
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue2093 = ((com.spire.presentation.packages.spragp)(recoveredValue11)).spr_u2153__u2326_((int)(recoveredValue1833));
                  java.lang.Float recoveredValue2094 = (java.lang.Float)((java.lang.Object)(recoveredValue2093));
                  float recoveredValue2095 = ((java.lang.Float)(recoveredValue2094)).floatValue();
                  float recoveredValue2096 = (1.0F - recoveredValue2095);
                  java.lang.Float recoveredValue2097 = java.lang.Float.valueOf((float)(recoveredValue2096));
                  int recoveredValue2098 = recoveredValue1833 + (1);
                  java.lang.Object recoveredValue2099 = ((com.spire.presentation.packages.spragp)(recoveredValue11)).spr_u253C__u250D_((int)(recoveredValue1833));
                  ((com.spire.presentation.packages.spragp)(recoveredValue1831)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue2097), (java.lang.Object)(recoveredValue2099));
                  int recoveredValue2100 = (int)(recoveredValue2098);
                  int recoveredValue2101 = (int)(recoveredValue2098);
                  recoveredValue1833 = recoveredValue2100;
                  recoveredValue1834 = recoveredValue2101;
                  continue looprecoveredValue1835;
               }
            }
         }
      }
   }
   private java.lang.String spr_u2122__u322E__u20DE_(com.spire.presentation.packages.sprybba arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprbhba recoveredValue0 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2583_();
      com.spire.presentation.packages.sprbhba recoveredValue1 = com.spire.presentation.packages.sprbhba.spr_u201D_;
      if (!(((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1)))) {
         java.lang.String recoveredValue2 = "";
         return (java.lang.String)(recoveredValue2);
      }
      java.lang.StringBuilder recoveredValue4 = new java.lang.StringBuilder();
      com.spire.presentation.drawing.PatternFillType recoveredValue5 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2592__u322E__u20DE_();
      java.lang.String recoveredValue6 = ((com.spire.presentation.drawing.PatternFillType)(recoveredValue5)).toString();
      java.lang.StringBuilder recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue4)).insert((int)(0), (java.lang.String)(recoveredValue6));
      java.lang.StringBuilder recoveredValue8 = ((java.lang.StringBuilder)(recoveredValue7)).append((char)((char)(95)));
      java.lang.String recoveredValue9 = "f\rqE";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      java.lang.Object[] recoveredValue11 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue12 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue13 = ((com.spire.presentation.packages.sprmqja)(recoveredValue12)).spr_u2589__u233C__uFEFF__u2014_();
      java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue13));
      ((java.lang.Object[])(recoveredValue11))[0] = recoveredValue14;
      java.lang.String recoveredValue15 = java.lang.String.format((java.lang.String)(recoveredValue10), (java.lang.Object[])(recoveredValue11));
      java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue8)).append((java.lang.String)(recoveredValue15));
      java.lang.String recoveredValue17 = "Y\u0001NI";
      java.lang.String recoveredValue18 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
      java.lang.Object[] recoveredValue19 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue20 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue21 = ((com.spire.presentation.packages.sprmqja)(recoveredValue20)).spr_u201D__u233E__uFEFF__u2014_();
      java.lang.Integer recoveredValue22 = java.lang.Integer.valueOf((int)(recoveredValue21));
      ((java.lang.Object[])(recoveredValue19))[0] = recoveredValue22;
      java.lang.String recoveredValue23 = java.lang.String.format((java.lang.String)(recoveredValue18), (java.lang.Object[])(recoveredValue19));
      java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue23));
      java.lang.String recoveredValue25 = "f\rqE";
      java.lang.String recoveredValue26 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
      java.lang.Object[] recoveredValue27 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue28 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue29 = ((com.spire.presentation.packages.sprmqja)(recoveredValue28)).spr_u2156__u233C__uFEFF__u2014_();
      java.lang.Integer recoveredValue30 = java.lang.Integer.valueOf((int)(recoveredValue29));
      ((java.lang.Object[])(recoveredValue27))[0] = recoveredValue30;
      java.lang.String recoveredValue31 = java.lang.String.format((java.lang.String)(recoveredValue26), (java.lang.Object[])(recoveredValue27));
      java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue24)).append((java.lang.String)(recoveredValue31));
      java.lang.String recoveredValue33 = "Y\u0001NI";
      java.lang.String recoveredValue34 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
      java.lang.Object[] recoveredValue35 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue36 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue37 = ((com.spire.presentation.packages.sprmqja)(recoveredValue36)).spr_u2018__u233E__uFEFF__u2014_();
      java.lang.Integer recoveredValue38 = java.lang.Integer.valueOf((int)(recoveredValue37));
      ((java.lang.Object[])(recoveredValue35))[0] = recoveredValue38;
      java.lang.String recoveredValue39 = java.lang.String.format((java.lang.String)(recoveredValue34), (java.lang.Object[])(recoveredValue35));
      java.lang.StringBuilder recoveredValue40 = ((java.lang.StringBuilder)(recoveredValue32)).append((java.lang.String)(recoveredValue39));
      java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue40)).append((char)((char)(95)));
      java.lang.String recoveredValue42 = "f\rqE";
      java.lang.String recoveredValue43 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
      java.lang.Object[] recoveredValue44 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue45 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue46 = ((com.spire.presentation.packages.sprmqja)(recoveredValue45)).spr_u2589__u233C__uFEFF__u2014_();
      java.lang.Integer recoveredValue47 = java.lang.Integer.valueOf((int)(recoveredValue46));
      ((java.lang.Object[])(recoveredValue44))[0] = recoveredValue47;
      java.lang.String recoveredValue48 = java.lang.String.format((java.lang.String)(recoveredValue43), (java.lang.Object[])(recoveredValue44));
      java.lang.StringBuilder recoveredValue49 = ((java.lang.StringBuilder)(recoveredValue41)).append((java.lang.String)(recoveredValue48));
      java.lang.String recoveredValue50 = "Y\u0001NI";
      java.lang.String recoveredValue51 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
      java.lang.Object[] recoveredValue52 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue53 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue54 = ((com.spire.presentation.packages.sprmqja)(recoveredValue53)).spr_u2589__u233C__uFEFF__u2014_();
      java.lang.Integer recoveredValue55 = java.lang.Integer.valueOf((int)(recoveredValue54));
      ((java.lang.Object[])(recoveredValue52))[0] = recoveredValue55;
      java.lang.String recoveredValue56 = java.lang.String.format((java.lang.String)(recoveredValue51), (java.lang.Object[])(recoveredValue52));
      java.lang.StringBuilder recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue49)).append((java.lang.String)(recoveredValue56));
      java.lang.String recoveredValue58 = "f\rqE";
      java.lang.String recoveredValue59 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
      java.lang.Object[] recoveredValue60 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue61 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue62 = ((com.spire.presentation.packages.sprmqja)(recoveredValue61)).spr_u2589__u233C__uFEFF__u2014_();
      java.lang.Integer recoveredValue63 = java.lang.Integer.valueOf((int)(recoveredValue62));
      ((java.lang.Object[])(recoveredValue60))[0] = recoveredValue63;
      java.lang.String recoveredValue64 = java.lang.String.format((java.lang.String)(recoveredValue59), (java.lang.Object[])(recoveredValue60));
      java.lang.StringBuilder recoveredValue65 = ((java.lang.StringBuilder)(recoveredValue57)).append((java.lang.String)(recoveredValue64));
      java.lang.String recoveredValue66 = "Y\u0001NI";
      java.lang.String recoveredValue67 = com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
      java.lang.Object[] recoveredValue68 = new java.lang.Object[1];
      com.spire.presentation.packages.sprmqja recoveredValue69 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u25A9__u322D__u20DF_();
      int recoveredValue70 = ((com.spire.presentation.packages.sprmqja)(recoveredValue69)).spr_u2589__u233C__uFEFF__u2014_();
      java.lang.Integer recoveredValue71 = java.lang.Integer.valueOf((int)(recoveredValue70));
      ((java.lang.Object[])(recoveredValue68))[0] = recoveredValue71;
      java.lang.String recoveredValue72 = java.lang.String.format((java.lang.String)(recoveredValue67), (java.lang.Object[])(recoveredValue68));
      java.lang.StringBuilder recoveredValue73 = ((java.lang.StringBuilder)(recoveredValue65)).append((java.lang.String)(recoveredValue72));
      java.lang.String recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue73)).toString();
      java.lang.String recoveredValue75 = recoveredValue74;
      com.spire.presentation.packages.sprxqaa recoveredValue76 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
      java.lang.String recoveredValue77 = "pic";
      java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue76)).spr_u00AC__u3180_((java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue77));
      java.lang.String recoveredValue79 = recoveredValue78;
      java.lang.Object recoveredValue80 = null;
      float recoveredValue81 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
      int recoveredValue82 = (recoveredValue81 > 0.0F ? 1 : recoveredValue81 == 0.0F ? 0 : -1);
      if (recoveredValue82 == 0) {
         java.lang.String recoveredValue83 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue80)));
         java.lang.String recoveredValue84 = recoveredValue83;
         int recoveredValue85 = ((java.lang.String)(recoveredValue83)).length();
         if (recoveredValue85 == 0) {
            com.spire.presentation.packages.sprxqaa recoveredValue86 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.StringBuilder recoveredValue88 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue88)).insert((int)(0), (java.lang.String)(recoveredValue75));
            java.lang.StringBuilder recoveredValue90 = ((java.lang.StringBuilder)(recoveredValue89)).append((java.lang.String)(recoveredValue84));
            java.lang.String recoveredValue91 = ((java.lang.StringBuilder)(recoveredValue90)).toString();
            java.lang.String recoveredValue92 = "M7S";
            java.lang.String recoveredValue93 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue92));
            java.lang.String recoveredValue94 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue86)).spr_u00AC__u3180_((java.lang.String)(recoveredValue91), (java.lang.String)(recoveredValue93));
            java.lang.String recoveredValue95 = recoveredValue94;
            com.spire.presentation.packages.sprxqaa recoveredValue96 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue97 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue96)).spr_u00AE_;
            java.lang.Object recoveredValue98 = ((com.spire.presentation.packages.spralq)(recoveredValue97)).get((java.lang.Object)(recoveredValue95));
            if (recoveredValue98 != null) {
               return (java.lang.String)(recoveredValue95);
            } else {
               com.spire.presentation.packages.sprgmja recoveredValue99 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2522__u322D__u20DF_();
               com.spire.presentation.packages.sprgmja recoveredValue100 = recoveredValue99;
               com.spire.presentation.packages.spruzaa recoveredValue104 = new com.spire.presentation.packages.spruzaa((com.spire.presentation.packages.sprgmja)(recoveredValue100), (java.lang.String)((com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(("A\u0015R5U"))))));
               int recoveredValue105 = ((com.spire.presentation.packages.sprgmja)(recoveredValue100)).spr_u222B__u00AC_();
               float recoveredValue106 = (float)(recoveredValue105);
               float recoveredValue107 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue108 = (recoveredValue106 * recoveredValue107);
               int recoveredValue109 = ((com.spire.presentation.packages.sprgmja)(recoveredValue100)).spr_u2525__uFEFF__u2014_();
               float recoveredValue110 = (float)(recoveredValue109);
               float recoveredValue111 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue112 = (recoveredValue110 * recoveredValue111);
               com.spire.presentation.packages.sprclja recoveredValue113 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue79), (com.spire.presentation.packages.spruzaa)(recoveredValue104), (float)(recoveredValue108), (float)(recoveredValue112), (com.spire.presentation.packages.sprclja)(recoveredValue113));
               com.spire.presentation.packages.sprxqaa recoveredValue114 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue115 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue114)).spr_u00AE_;
               com.spire.presentation.packages.sprbvaa recoveredValue119 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue79), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue100)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue100)).spr_u2525__uFEFF__u2014_())), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue80)));
               java.lang.Object recoveredValue120 = ((com.spire.presentation.packages.spralq)(recoveredValue115)).put((java.lang.Object)(recoveredValue95), (java.lang.Object)(recoveredValue119));
               return (java.lang.String)(recoveredValue95);
            }
         } else {
            java.lang.StringBuilder recoveredValue122 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue122)).append((char)((char)(95)));
            java.lang.StringBuilder recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue123)).append((java.lang.String)(recoveredValue84));
            java.lang.String recoveredValue125 = ((java.lang.StringBuilder)(recoveredValue124)).toString();
            java.lang.String recoveredValue126 = recoveredValue125;
            com.spire.presentation.packages.sprxqaa recoveredValue127 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.StringBuilder recoveredValue129 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue130 = ((java.lang.StringBuilder)(recoveredValue129)).insert((int)(0), (java.lang.String)(recoveredValue75));
            java.lang.StringBuilder recoveredValue131 = ((java.lang.StringBuilder)(recoveredValue130)).append((java.lang.String)(recoveredValue126));
            java.lang.String recoveredValue132 = ((java.lang.StringBuilder)(recoveredValue131)).toString();
            java.lang.String recoveredValue133 = "M7S";
            java.lang.String recoveredValue134 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue133));
            java.lang.String recoveredValue135 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue127)).spr_u00AC__u3180_((java.lang.String)(recoveredValue132), (java.lang.String)(recoveredValue134));
            java.lang.String recoveredValue136 = recoveredValue135;
            com.spire.presentation.packages.sprxqaa recoveredValue137 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue138 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue137)).spr_u00AE_;
            java.lang.Object recoveredValue139 = ((com.spire.presentation.packages.spralq)(recoveredValue138)).get((java.lang.Object)(recoveredValue136));
            if (recoveredValue139 != null) {
               return (java.lang.String)(recoveredValue136);
            } else {
               com.spire.presentation.packages.sprgmja recoveredValue140 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2522__u322D__u20DF_();
               com.spire.presentation.packages.sprgmja recoveredValue141 = recoveredValue140;
               com.spire.presentation.packages.spruzaa recoveredValue145 = new com.spire.presentation.packages.spruzaa((com.spire.presentation.packages.sprgmja)(recoveredValue141), (java.lang.String)((com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(("A\u0015R5U"))))));
               int recoveredValue146 = ((com.spire.presentation.packages.sprgmja)(recoveredValue141)).spr_u222B__u00AC_();
               float recoveredValue147 = (float)(recoveredValue146);
               float recoveredValue148 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue149 = (recoveredValue147 * recoveredValue148);
               int recoveredValue150 = ((com.spire.presentation.packages.sprgmja)(recoveredValue141)).spr_u2525__uFEFF__u2014_();
               float recoveredValue151 = (float)(recoveredValue150);
               float recoveredValue152 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue153 = (recoveredValue151 * recoveredValue152);
               com.spire.presentation.packages.sprclja recoveredValue154 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue79), (com.spire.presentation.packages.spruzaa)(recoveredValue145), (float)(recoveredValue149), (float)(recoveredValue153), (com.spire.presentation.packages.sprclja)(recoveredValue154));
               com.spire.presentation.packages.sprxqaa recoveredValue155 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue156 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue155)).spr_u00AE_;
               com.spire.presentation.packages.sprbvaa recoveredValue160 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue79), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue141)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue141)).spr_u2525__uFEFF__u2014_())), (com.spire.presentation.packages.sprjqaa)((com.spire.presentation.packages.sprjqaa)(recoveredValue80)));
               java.lang.Object recoveredValue161 = ((com.spire.presentation.packages.spralq)(recoveredValue156)).put((java.lang.Object)(recoveredValue136), (java.lang.Object)(recoveredValue160));
               return (java.lang.String)(recoveredValue136);
            }
         }
      } else {
         float recoveredValue162 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u3181__u322E__u20DE_();
         com.spire.presentation.packages.sprsuja recoveredValue163 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
         float recoveredValue164 = ((com.spire.presentation.packages.sprsuja)(recoveredValue163)).spr_u2546__uFEFF__u2014_();
         com.spire.presentation.packages.sprsuja recoveredValue165 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2539__u250A_();
         float recoveredValue166 = ((com.spire.presentation.packages.sprsuja)(recoveredValue165)).spr_u3181_();
         com.spire.presentation.packages.sprjqaa recoveredValue167 = com.spire.presentation.packages.sprjqaa.spr_u2536__u322E__u20DE_((float)(recoveredValue162), (float)(recoveredValue164), (float)(recoveredValue166));
         com.spire.presentation.packages.sprjqaa recoveredValue168 = recoveredValue167;
         java.lang.String recoveredValue169 = com.spire.presentation.packages.sprjqaa.spr_u252E__u322E__u20DE_((com.spire.presentation.packages.sprjqaa)(recoveredValue168));
         java.lang.String recoveredValue170 = recoveredValue169;
         int recoveredValue171 = ((java.lang.String)(recoveredValue169)).length();
         if (recoveredValue171 == 0) {
            com.spire.presentation.packages.sprxqaa recoveredValue172 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.StringBuilder recoveredValue174 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue175 = ((java.lang.StringBuilder)(recoveredValue174)).insert((int)(0), (java.lang.String)(recoveredValue75));
            java.lang.StringBuilder recoveredValue176 = ((java.lang.StringBuilder)(recoveredValue175)).append((java.lang.String)(recoveredValue170));
            java.lang.String recoveredValue177 = ((java.lang.StringBuilder)(recoveredValue176)).toString();
            java.lang.String recoveredValue178 = "M7S";
            java.lang.String recoveredValue179 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue178));
            java.lang.String recoveredValue180 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue172)).spr_u00AC__u3180_((java.lang.String)(recoveredValue177), (java.lang.String)(recoveredValue179));
            java.lang.String recoveredValue181 = recoveredValue180;
            com.spire.presentation.packages.sprxqaa recoveredValue182 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue183 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue182)).spr_u00AE_;
            java.lang.Object recoveredValue184 = ((com.spire.presentation.packages.spralq)(recoveredValue183)).get((java.lang.Object)(recoveredValue181));
            if (recoveredValue184 != null) {
               return (java.lang.String)(recoveredValue181);
            } else {
               com.spire.presentation.packages.sprgmja recoveredValue185 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2522__u322D__u20DF_();
               com.spire.presentation.packages.sprgmja recoveredValue186 = recoveredValue185;
               com.spire.presentation.packages.spruzaa recoveredValue190 = new com.spire.presentation.packages.spruzaa((com.spire.presentation.packages.sprgmja)(recoveredValue186), (java.lang.String)((com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(("A\u0015R5U"))))));
               int recoveredValue191 = ((com.spire.presentation.packages.sprgmja)(recoveredValue186)).spr_u222B__u00AC_();
               float recoveredValue192 = (float)(recoveredValue191);
               float recoveredValue193 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue194 = (recoveredValue192 * recoveredValue193);
               int recoveredValue195 = ((com.spire.presentation.packages.sprgmja)(recoveredValue186)).spr_u2525__uFEFF__u2014_();
               float recoveredValue196 = (float)(recoveredValue195);
               float recoveredValue197 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue198 = (recoveredValue196 * recoveredValue197);
               com.spire.presentation.packages.sprclja recoveredValue199 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue79), (com.spire.presentation.packages.spruzaa)(recoveredValue190), (float)(recoveredValue194), (float)(recoveredValue198), (com.spire.presentation.packages.sprclja)(recoveredValue199));
               com.spire.presentation.packages.sprxqaa recoveredValue200 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue201 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue200)).spr_u00AE_;
               com.spire.presentation.packages.sprbvaa recoveredValue205 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue79), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue186)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue186)).spr_u2525__uFEFF__u2014_())), (com.spire.presentation.packages.sprjqaa)(recoveredValue168));
               java.lang.Object recoveredValue206 = ((com.spire.presentation.packages.spralq)(recoveredValue201)).put((java.lang.Object)(recoveredValue181), (java.lang.Object)(recoveredValue205));
               return (java.lang.String)(recoveredValue181);
            }
         } else {
            java.lang.StringBuilder recoveredValue208 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue209 = ((java.lang.StringBuilder)(recoveredValue208)).append((char)((char)(95)));
            java.lang.StringBuilder recoveredValue210 = ((java.lang.StringBuilder)(recoveredValue209)).append((java.lang.String)(recoveredValue170));
            java.lang.String recoveredValue211 = ((java.lang.StringBuilder)(recoveredValue210)).toString();
            java.lang.String recoveredValue212 = recoveredValue211;
            com.spire.presentation.packages.sprxqaa recoveredValue213 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            java.lang.StringBuilder recoveredValue215 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue215)).insert((int)(0), (java.lang.String)(recoveredValue75));
            java.lang.StringBuilder recoveredValue217 = ((java.lang.StringBuilder)(recoveredValue216)).append((java.lang.String)(recoveredValue212));
            java.lang.String recoveredValue218 = ((java.lang.StringBuilder)(recoveredValue217)).toString();
            java.lang.String recoveredValue219 = "M7S";
            java.lang.String recoveredValue220 = com.spire.presentation.packages.spraada.spr_u2156__u201C_((java.lang.String)(recoveredValue219));
            java.lang.String recoveredValue221 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue213)).spr_u00AC__u3180_((java.lang.String)(recoveredValue218), (java.lang.String)(recoveredValue220));
            java.lang.String recoveredValue222 = recoveredValue221;
            com.spire.presentation.packages.sprxqaa recoveredValue223 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
            com.spire.presentation.packages.spralq recoveredValue224 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue223)).spr_u00AE_;
            java.lang.Object recoveredValue225 = ((com.spire.presentation.packages.spralq)(recoveredValue224)).get((java.lang.Object)(recoveredValue222));
            if (recoveredValue225 != null) {
               return (java.lang.String)(recoveredValue222);
            } else {
               com.spire.presentation.packages.sprgmja recoveredValue226 = ((com.spire.presentation.packages.sprybba)(arg0)).spr_u2522__u322D__u20DF_();
               com.spire.presentation.packages.sprgmja recoveredValue227 = recoveredValue226;
               com.spire.presentation.packages.spruzaa recoveredValue231 = new com.spire.presentation.packages.spruzaa((com.spire.presentation.packages.sprgmja)(recoveredValue227), (java.lang.String)((com.spire.presentation.packages.sprhdaa.spr_u2156__u201C_((java.lang.String)(("A\u0015R5U"))))));
               int recoveredValue232 = ((com.spire.presentation.packages.sprgmja)(recoveredValue227)).spr_u222B__u00AC_();
               float recoveredValue233 = (float)(recoveredValue232);
               float recoveredValue234 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue235 = (recoveredValue233 * recoveredValue234);
               int recoveredValue236 = ((com.spire.presentation.packages.sprgmja)(recoveredValue227)).spr_u2525__uFEFF__u2014_();
               float recoveredValue237 = (float)(recoveredValue236);
               float recoveredValue238 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u232D_;
               float recoveredValue239 = (recoveredValue237 * recoveredValue238);
               com.spire.presentation.packages.sprclja recoveredValue240 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
               this.spr_u250D__u3181_((java.lang.String)(recoveredValue79), (com.spire.presentation.packages.spruzaa)(recoveredValue231), (float)(recoveredValue235), (float)(recoveredValue239), (com.spire.presentation.packages.sprclja)(recoveredValue240));
               com.spire.presentation.packages.sprxqaa recoveredValue241 = ((com.spire.presentation.packages.sprjwaa)(this)).spr_u2042_;
               com.spire.presentation.packages.spralq recoveredValue242 = ((com.spire.presentation.packages.sprxqaa)(recoveredValue241)).spr_u00AE_;
               com.spire.presentation.packages.sprbvaa recoveredValue246 = new com.spire.presentation.packages.sprbvaa((java.lang.String)(recoveredValue79), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue227)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprgmja)(recoveredValue227)).spr_u2525__uFEFF__u2014_())), (com.spire.presentation.packages.sprjqaa)(recoveredValue168));
               java.lang.Object recoveredValue247 = ((com.spire.presentation.packages.spralq)(recoveredValue242)).put((java.lang.Object)(recoveredValue222), (java.lang.Object)(recoveredValue246));
               return (java.lang.String)(recoveredValue222);
            }
         }
      }
   }
   private static float spr_uFE3C__u322E__u20DE_(float arg0, float arg1, float arg2, float arg3, float arg4) {
      float recoveredValue0 = (arg0 - arg2);
      float recoveredValue1 = recoveredValue0;
      float recoveredValue2 = (arg1 - arg3);
      float recoveredValue3 = (recoveredValue2 / arg4);
      float recoveredValue4 = recoveredValue3;
      float recoveredValue5 = (recoveredValue1 * recoveredValue1);
      float recoveredValue6 = (recoveredValue4 * recoveredValue4);
      float recoveredValue7 = (recoveredValue5 + recoveredValue6);
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = java.lang.Math.sqrt((double)(recoveredValue8));
      float recoveredValue10 = (float)(recoveredValue9);
      return (float)(recoveredValue10);
   }
}
