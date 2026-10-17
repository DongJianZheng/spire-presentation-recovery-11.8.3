package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.RelativeRectangle;
import com.spire.presentation.TabAlignmentType;
import com.spire.presentation.TabStop;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.LineJoinType;
import com.spire.presentation.LineCapStyle;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.PenAlignmentType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextFont;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TextStrikethroughType;
import com.spire.presentation.TextUnderlineType;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GradientFillFormat;
import com.spire.presentation.drawing.GradientShapeType;
import com.spire.presentation.drawing.GradientStop;
import com.spire.presentation.drawing.SchemeColor;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;

public class sprvlz {
   public static sprvqz spr_u2046_;
   public static sprvqz spr_u2122_;
   public static sprvqz spr_u2021_;
   public static sprvqz spr_u2022_;
   public static sprvqz spr_u00AE_;
   public static sprvqz spr_u00A9_;
   public static sprvqz spr_u2019_;
   public static sprvqz spr_u00B6_;
   public static sprvqz spr_u201C_;
   public static sprvqz spr_u2018_;
   public static sprvqz spr_u2020_;
   public static sprvqz spr_u2026_;
   public static char[] spr_u203C_;
   public static sprvqz spr_u201D_;
   public static sprvqz spr_u2031_;

   public static String spr_u2500__u25A0_/* $VF was: spr─■ */(String s) {
      int a = s.toCharArray()[0];
      int i = s.toCharArray()[s.length() - 1];
      if (a == '\'' && i == 39 || a == '"' && i == 34) {
         s = s.substring(1, s.length() - 1);
      }

      return s;
   }

   public static String spr_u2020__u25A0_/* $VF was: spr†■ */(PortionFormatEx portionformatex, boolean i, ActiveSlide activeslide, sprodr sprodr) {
      sprmy sprmy = new spragp(sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */());
      if (i) {
         if (portionformatex.getLatinFont() != null) {
            spr_u233B__u25A0_/* $VF was: spr⌻■ */(sprmy, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("cEa\u001boEm_g\u001bhY`B#Po[gZw"), portionformatex.getLatinFont().getFontName());
         }

         if (portionformatex.getEastAsianFont() != null) {
            spr_u233B__u25A0_/* $VF was: spr⌻■ */(sprmy, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9-;s2?&;5- s21:*y853=2-"), portionformatex.getEastAsianFont().getFontName());
         }

         if (portionformatex.getComplexScriptFont() != null) {
            spr_u233B__u25A0_/* $VF was: spr⌻■ */(
               sprmy, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}Y#TgRg\u001bhY`B#Po[gZw"), portionformatex.getComplexScriptFont().getFontName()
            );
         }

         spr_u2542__u2595_/* $VF was: spr╂▕ */(sprmy, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3'1y8;0 s?;&0=03"), portionformatex.getFontMinSize(), Float.NaN);
         spr_u222B__u2595_/* $VF was: spr∫▕ */(
            sprmy, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("cEa\u001b}BwZk\u001bzSvBaCzZgXk"), portionformatex.getTextLineFormat(), activeslide, sprodr
         );
         spr_u2510__u2595_/* $VF was: spr┐▕ */(sprmy, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3'1y- '8;y*1& 8=28"), portionformatex.getFill(), activeslide, sprodr);
         if (!Float.isNaN(portionformatex.getScriptDistance())) {
            spr_u2530__u2595_/* $VF was: spr┰▕ */(sprmy, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}Y#BkNz\u001b|WgEk"), portionformatex.getScriptDistance(), 0.0F);
         }
      }

      if (portionformatex.getLatinFont() != null) {
         spr_u233B__u25A0_/* $VF was: spr⌻■ */(sprmy, "font-family", portionformatex.getLatinFont().getFontName(activeslide.getTheme()));
      }

      spr_u2542__u2595_/* $VF was: spr╂▕ */(sprmy, "font-size", portionformatex.getFontHeight(), Float.NaN);
      if (portionformatex.isItalic() == TriState.TRUE) {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */("font-style", "italic");
      }

      if (portionformatex.isBold() == TriState.TRUE) {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */("font-weight", "bold");
      }

      sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */("language", portionformatex.getLanguage());
      if (!Float.isNaN(portionformatex.getScriptDistance()) && portionformatex.getScriptDistance() != 0.0F) {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
            "vertical-align", portionformatex.getScriptDistance() > 0.0F ? sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("'+$;&") : sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("}Cl")
         );
      }

      return spr_u2159__u2595_/* $VF was: spr⅙▕ */(sprmy);
   }

   public static void spr_u2542__u2595_/* $VF was: spr╂▕ */(sprmy sprmy, String s, float f, float f1) {
      if (spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(f, f1)) {
         sprmy.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
      } else {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f) + "pt");
      }
   }

   public static void spr_u3181__u2595_/* $VF was: sprㆁ▕ */(sprxcq sprxcq, ColorFormat colorformat) {
      sprvgka sprvgka = com.spire.presentation.packages.sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */();

      label65:
      while (true) {
         sprxcq sprxcqx = sprxcq;

         while (sprxcqx.spr_u222C__u2530_/* $VF was: spr∬┰ */() > 0) {
            sprxcq.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
            char a;
            if (((a = sprxcq.spr_u2247__u2514_/* $VF was: spr≇└ */()) < 'A' || a > 'Z') && (a < 'a' || a > 'z')) {
               return;
            }

            String s = sprxcq.spr_u2510__u2530_/* $VF was: spr┐┰ */();
            if ("".equals(s)) {
               continue label65;
            }

            sprxcq.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
            if (sprxcq.spr_u257E__u2514_/* $VF was: spr╾└ */() != '=') {
               sprxcqx = sprxcq;
            } else {
               int ax;
               if ((ax = sprxcq.spr_u2553__u2531_/* $VF was: spr╓┱ */(Integer.MIN_VALUE)) != Integer.MIN_VALUE) {
                  if (sprvgka.compare(s, "tint") == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u00A9_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, "shade") == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u224B_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^{Sc")) == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2026_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, "sat") == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2018_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("-5*;")) == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_uFEFF__u2014_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("EoBc")) == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u224C_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, "lum") == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2030_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("2!3;")) == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u00AE_, ax / 100000.0F);
                  } else if (sprvgka.compare(s, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z{[c")) == 0) {
                     colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_uFE3C_, ax / 100000.0F);
                  }
                  continue label65;
               }

               sprxcqx = sprxcq;
            }
         }

         return;
      }
   }

   public static String spr_u2021__u25A0_/* $VF was: spr‡■ */(String s) {
      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u203C_) < 0) {
         String s1 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")M>K)");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      }

      int i = 0;
      StringBuilder stringbuilder = new StringBuilder();
      int k = i;

      while (k < s.length()) {
         int a;
         if ((a = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(s, spr_u203C_, i)) < 0) {
            a = s.length();
         }

         if (i < a) {
            stringbuilder.append(s, i, i + a);
         }

         if (a < s.length()) {
            switch (s.charAt(a)) {
               case '\n':

                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bndndndn5"));
                  break;
               case '\'':
                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("j)"));
                  break;
               case '\\':
                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\b"));
            }

            a++;
         }

         k = i = a;
      }

      return stringbuilder.toString();
   }

   public static void spr_u233B__u25A0_/* $VF was: spr⌻■ */(sprmy sprmy, String s, String s1) {
      sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, spr_u2021__u25A0_/* $VF was: spr‡■ */(s1));
   }

   public static float spr_u06E9__u2595_/* $VF was: spr۩▕ */(sprxxz sprxxz, String s, float f) {
      String a;
      return (a = sprxxz.spr_u251A_/* $VF was: spr┚ */(s)) == null ? f : new sprxcq(a).spr_u2516__u2530_/* $VF was: spr┖┰ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u257A__u2595_/* $VF was: spr╺▕ */(sprxxz sprxxz, String s, GradientFillFormat gradientfillformat) {
      GradientFillFormat gradientfillformat1;
      sprxcq sprxcqx;
      sprxcq sprxcq;
      gradientfillformat.setGradientShape(
         GradientShapeType.getGradientShapeTypeFromValue(
            spr_u2594__u2595_/* $VF was: spr▔▕ */(sprxxz, s + sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s'65:1*-.1"), spr_u2020_, GradientShapeType.NONE.getValue())
         )
      );
      sprxxz sprxxzx;
      switch (sprcmz.spr_u2031_[gradientfillformat.getGradientShape().ordinal()]) {
         case 1:

            gradientfillformat.getLinearGradientFill()
               .setAngle(
                  spr_u250E__u2595_/* $VF was: spr┎▕ */(
                        sprxxz,
                        new StringBuilder().insert(0, s).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b}^oRk\u001bb_`SoD}^oRk\u001boXiZk")).toString(),
                        Float.NaN
                     )
                     / 60000.0F
               );
            gradientfillformat.getLinearGradientFill()
               .isScaled(
                  TriState.getTriStateFromValue(
                     spr_u2594__u2595_/* $VF was: spr▔▕ */(
                        sprxxz,
                        new StringBuilder().insert(0, s).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s'65:1s87:;5,'65:1s2-7?8;0")).toString(),
                        spr_u2022_,
                        TriState.NULL.getValue()
                     )
                  )
               );
            sprxxzx = sprxxz;
            break;
         case 2:
         case 3:
         case 4:
            float a = spr_u2159__u2594_/* $VF was: spr⅙▔ */(
               sprxxz, new StringBuilder().insert(0, s).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("#EfWjS#DkUzPgZb\u001b~UzZkPz")).toString(), Float.NaN
            );
            float ax = spr_u2159__u2594_/* $VF was: spr⅙▔ */(
               sprxxz, new StringBuilder().insert(0, s).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s'65:1s&;7*2782y.7*&736 ")).toString(), Float.NaN
            );
            float axx = spr_u2159__u2594_/* $VF was: spr⅙▔ */(
               sprxxz, new StringBuilder().insert(0, s).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b}^oRk\u001b|SmBh_bZ#FmBzY~")).toString(), Float.NaN
            );
            float f3 = spr_u2159__u2594_/* $VF was: spr⅙▔ */(
               sprxxz, new StringBuilder().insert(0, s).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("y-<?0;y,1= 8=28s$= <;* 19")).toString(), Float.NaN
            );
            gradientfillformat.spr_u00A9_ = new RelativeRectangle(a, axx, ax - a, f3 - axx);
         default:
            sprxxzx = sprxxz;
      }

      String s1 = sprxxzx.spr_u251A_/* $VF was: spr┚ */(new StringBuilder().insert(0, s).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("#EzY~ZgEz")).toString());
      sprxcq sprxcqxx;
      if ((sprxcqxx = new sprxcq(s1)).spr_u2247__u2514_/* $VF was: spr≇└ */() == '\'' || sprxcqxx.spr_u2247__u2514_/* $VF was: spr≇└ */() == '"') {
         sprxcqxx.spr_u257E__u2514_/* $VF was: spr╾└ */();
      }

      while (sprxcqxx.spr_u222C__u2530_/* $VF was: spr∬┰ */() > 0) {
         float f5;
         if (Float.isNaN(f5 = sprxcqxx.spr_u2522__u2530_/* $VF was: spr┢┰ */(Float.NaN))) {
            return;
         }

         label64: {
            try {
               gradientfillformat.getGradientStops().spr_u2501__u3027_/* $VF was: spr━〧 */(f5 / 100000.0F, sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
            } catch (Exception exception2) {
               gradientfillformat1 = gradientfillformat;
               exception2.printStackTrace();
               break label64;
            }

            gradientfillformat1 = gradientfillformat;
         }

         GradientStop gradientstop = gradientfillformat1.getGradientStops().get(gradientfillformat.getGradientStops().getCount() - 1);
         sprxcqxx.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
         int i = sprxcqxx.spr_u257E__u2514_/* $VF was: spr╾└ */();

         label59: {
            try {
               sprxcqxx.spr_u250C__u2530_/* $VF was: spr┌┰ */(gradientstop.getColor());
            } catch (Exception exception1) {
               sprxcqx = sprxcqxx;
               exception1.printStackTrace();
               break label59;
            }

            sprxcqx = sprxcqxx;
         }

         label55: {
            int a;
            label54:
            if ((a = sprxcqx.spr_u2553__u2531_/* $VF was: spr╓┱ */(-1)) >= 0) {
               try {
                  gradientstop.getColor().setSchemeColor(SchemeColor.getSchemeColorFromValue(a));
               } catch (Exception exception) {
                  exception.printStackTrace();
                  break label54;
               }

               sprxcq = sprxcqxx;
               break label55;
            }

            sprxcq = sprxcqxx;
         }

         sprxcq.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
         float a;
         if (!Float.isNaN(a = sprxcqxx.spr_u2522__u2530_/* $VF was: spr┢┰ */(Float.NaN) / 100000.0F)) {
            gradientstop.getColor().spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2504__u253A_/* $VF was: spr┄┺ */(0, sprydr.spr_u2022_, a);
         }

         spr_u3181__u2595_/* $VF was: sprㆁ▕ */(sprxcqxx, gradientstop.getColor());
         sprxcqxx.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
         if (sprxcqxx.spr_u2247__u2514_/* $VF was: spr≇└ */() == '\\') {
            sprxcqxx.spr_u257E__u2514_/* $VF was: spr╾└ */();
         }

         if (sprxcqxx.spr_u2247__u2514_/* $VF was: spr≇└ */() == ',') {
            sprxcqxx.spr_u257E__u2514_/* $VF was: spr╾└ */();
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String spr_u25A1__u2595_/* $VF was: spr□▕ */(ColorFormat colorformat) {
      StringBuilder stringbuilder = new StringBuilder();
      sprvgka sprvgka = com.spire.presentation.packages.sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */();

      int a;
      for (int j = a = 0; j < colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         switch (sprcmz.spr_u203C_[colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u00AC__u253C_/* $VF was: spr¬┼ */().ordinal()]) {
            case 1:

               String s7 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".BgXz\u000bu\u0006s");
               Object[] aobject7 = new Object[1];
               boolean flag7 = true;
               aobject7[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s7, aobject7);
               break;
            case 2:
               String s6 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("~'65:1c/n)");
               Object[] aobject6 = new Object[1];
               boolean flag6 = true;
               aobject6[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s6, aobject6);
               break;
            case 3:
               String s5 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".^{Sc\u000bu\u0006s");
               Object[] aobject5 = new Object[1];
               boolean flag5 = true;
               aobject5[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s5, aobject5);
               break;
            case 4:
               String s4 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("~'? c/n)");
               Object[] aobject4 = new Object[1];
               boolean flag4 = true;
               aobject4[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s4, aobject4);
               break;
            case 5:
               String s3 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".EoBa\u000bu\u0006s");
               Object[] aobject3 = new Object[1];
               boolean flag3 = true;
               aobject3[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s3, aobject3);
               break;
            case 6:
               String s2 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("t-5*9c/n)");
               Object[] aobject2 = new Object[1];
               boolean flag2 = true;
               aobject2[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s2, aobject2);
               break;
            case 7:
               String s1 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016bCc\u000bu\u0006s");
               Object[] aobject1 = new Object[1];
               boolean flag1 = true;
               aobject1[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s1, aobject1);
               break;
            case 8:
               String s = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("t2!3;c/n)");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s, aobject);
               break;
            case 9:
               String s8 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(".Z{[c\u000bu\u0006s");
               Object[] aobject8 = new Object[1];
               boolean flag8 = true;
               aobject8[0] = (int)(colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2534_/* $VF was: spr┴ */(a).spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() * 100000.0F + 0.5F);
               sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s8, aobject8);
         }
      }

      return stringbuilder.length() > 0 ? stringbuilder.substring(1, 1 + (stringbuilder.length() - 1)) : null;
   }

   public static void spr_u2022__u25A0_/* $VF was: spr•■ */(sprxxz sprxxz, PortionFormatEx portionformatex, String s) {
      sprxxz sprxxzx;
      sprxxz sprxxzxxx;
      sprxxz sprxxzxxxx;
      sprxxz sprxxzxx;
      sprvgka sprvgka = com.spire.presentation.packages.sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */();
      String[] a = spr_u201C__u25A0_/* $VF was: spr“■ */(sprxxz, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9-;s5-77=s21:*y853=2-"));
      String[] ax = spr_u201C__u25A0_/* $VF was: spr“■ */(sprxxz, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("cEa\u001bhW|SoEz\u001bhY`B#Po[gZw"));
      String[] axx = spr_u201C__u25A0_/* $VF was: spr“■ */(sprxxz, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3'1y<=:=s21:*y853=2-"));
      String[] astring3 = spr_u201C__u25A0_/* $VF was: spr“■ */(sprxxz, "font-family");
      String[] astring4;
      if (a != null && a.length > 0) {
         astring4 = ax;
         portionformatex.setLatinFont(new TextFont(a[0]));
      } else if (astring3 != null && astring3.length > 0 && !astring3.equals("inherit")) {
         astring4 = ax;
         portionformatex.setLatinFont(new TextFont(astring3[0]));
      } else {
         if (sprxxz.spr_u251A_/* $VF was: spr┚ */("font-family") != null) {
            portionformatex.setLatinFont(new TextFont(sprxxz.spr_u251A_/* $VF was: spr┚ */("font-family")));
         }

         astring4 = ax;
      }

      if (astring4 != null && ax.length > 0) {
         portionformatex.setEastAsianFont(new TextFont(ax[0]));
      }

      if (axx != null && axx.length > 0) {
         portionformatex.setComplexScriptFont(new TextFont(axx[0]));
      }

      label221: {
         try {
            portionformatex.setFontHeight(spr_u06E9__u2595_/* $VF was: spr۩▕ */(sprxxz, "font-size", 18.0F));
         } catch (Exception exception1) {
            sprxxzx = sprxxz;
            break label221;
         }

         sprxxzx = sprxxz;
      }

      label217: {
         String axxx;
         if ((axxx = sprxxzx.spr_u251A_/* $VF was: spr┚ */("background-color")) != null && !axxx.toLowerCase().equals("inherit")) {
            if (axxx.contains("rgb")) {
               String axxxx = spr_u2507__u25A0_/* $VF was: spr┇■ */(axxx);
               sprxxzxxx = sprxxz;
               portionformatex.getHighlightColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(axxxx));
               break label217;
            }

            portionformatex.getHighlightColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(axxx));
         }

         sprxxzxxx = sprxxz;
      }

      String s3;
      if ((s3 = sprxxzxxx.spr_u251A_/* $VF was: spr┚ */("color")) != null && s3.length() == 9) {
         int axxx = Integer.parseInt(s3.substring(1, 3), 16);
         int axxxx = Integer.parseInt(s3.substring(3, 5), 16);
         int axxxxx = Integer.parseInt(s3.substring(5, 7), 16);
         int axxxxxx = Integer.parseInt(s3.substring(7, 9), 16);
         portionformatex.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(axxxxxx, axxx, axxxx, axxxxx));
      }

      if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^?").equalsIgnoreCase(s)
         || sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6f").equalsIgnoreCase(s)
         || sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^=").equalsIgnoreCase(s)
         || sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6`").equalsIgnoreCase(s)
         || sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^;").equalsIgnoreCase(s)
         || sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6b").equalsIgnoreCase(s)) {
         portionformatex.getFill().setFillType(FillFormatType.SOLID);
         portionformatex.getFill().getSolidColor().setColor(Color.BLACK);
         portionformatex.isBold(TriState.TRUE);
      }

      String s4;
      if ((s4 = sprxxz.spr_u251A_/* $VF was: spr┚ */("font-size")) == null) {
         if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^?").equalsIgnoreCase(s)) {
            s4 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("jl.,");
         }

         if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^<").equalsIgnoreCase(s)) {
            s4 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("mb.,");
         }

         if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^=").equalsIgnoreCase(s)) {
            s4 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ffznl.,");
         }

         if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^:").equalsIgnoreCase(s)) {
            s4 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l`.,");
         }

         if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^;").equalsIgnoreCase(s)) {
            s4 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("egzgf.,");
         }

         if (sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^8").equalsIgnoreCase(s)) {
            s4 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ol.,");
         }
      }

      if (s4 != null && !s4.equals("inherit")) {
         sprxcq sprxcq = new sprxcq(s4);
         portionformatex.setFontHeight(sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */());
      }

      String s5;
      if ((s5 = sprxxz.spr_u251A_/* $VF was: spr┚ */("font-style")) != null) {
         if (sprvgka.compare(s5, "normal") == 0) {
            sprxxzx = sprxxz;
            portionformatex.isItalic(TriState.FALSE);
         } else if (sprvgka.compare(s5, "italic") == 0) {
            sprxxzx = sprxxz;
            portionformatex.isItalic(TriState.TRUE);
         } else if (sprvgka.compare(s5, "oblique") == 0) {
            portionformatex.isItalic(TriState.TRUE);
            sprxxzx = sprxxz;
         } else {
            portionformatex.isItalic(TriState.NULL);
            sprxxzx = sprxxz;
         }
      } else {
         portionformatex.isItalic(TriState.NULL);
         sprxxzx = sprxxz;
      }

      if ((s5 = sprxxzx.spr_u251A_/* $VF was: spr┚ */("font-weight")) != null) {
         sprxcq sprxcq;
         sprxcq sprxcqx = sprxcq = new sprxcq(s5);
         sprxcqx.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
         if (sprxcqx.spr_u2247__u2514_/* $VF was: spr≇└ */() < '0' || sprxcq.spr_u2247__u2514_/* $VF was: spr≇└ */() > '9') {
            String s7 = sprxcq.spr_u2510__u2530_/* $VF was: spr┐┰ */();
            if (sprvgka.compare(s7, "bold") == 0 || sprvgka.compare(s7, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("TaZjS|")) == 0) {
               portionformatex.isBold(TriState.TRUE);
            } else if (sprvgka.compare(s7, "normal") != 0 && sprvgka.compare(s7, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("8736 ;&")) != 0) {
               portionformatex.isBold(TriState.NULL);
            } else {
               portionformatex.isBold(TriState.FALSE);
            }
         } else {
            int i1;
            if ((i1 = sprxcq.spr_u2553__u2531_/* $VF was: spr╓┱ */(Integer.MIN_VALUE)) != Integer.MIN_VALUE) {
               if (i1 >= 700) {
                  portionformatex.isBold(TriState.TRUE);
               } else {
                  portionformatex.isBold(TriState.FALSE);
               }
            } else {
               portionformatex.isBold(TriState.NULL);
            }
         }
      } else if (portionformatex.isBold() != TriState.TRUE) {
         portionformatex.isBold(TriState.NULL);
      }

      label182: {
         if ((s5 = sprxxz.spr_u251A_/* $VF was: spr┚ */(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zSvB#RkUaDoBgY`"))) != null) {
            String s6 = new sprxcq(s5).spr_u2510__u2530_/* $VF was: spr┐┰ */();
            if (sprvgka.compare(s6, "line-through") == 0) {
               sprxxzxxxx = sprxxz;
               portionformatex.setTextStrikethroughType(TextStrikethroughType.SINGLE);
               break label182;
            }

            if (sprvgka.compare(s6, "underline") == 0) {
               portionformatex.setTextUnderlineType(TextUnderlineType.SINGLE);
            }
         }

         sprxxzxxxx = sprxxz;
      }

      if ((s5 = sprxxzxxxx.spr_u251A_/* $VF was: spr┚ */(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("*1& s0;71&? 7;0y2=01"))) != null && "underline".equals(s5)) {
         portionformatex.setTextUnderlineType(TextUnderlineType.SINGLE);
      }

      if ((s5 = sprxxz.spr_u251A_/* $VF was: spr┚ */(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}Y#PaXz\u001beS|XgXi"))) != null) {
         portionformatex.setFontMinSize(new sprxcq(s5).spr_u224B__u2530_/* $VF was: spr≋┰ */(Float.NaN));
      }

      if ((s5 = sprxxz.spr_u251A_/* $VF was: spr┚ */("language")) != null) {
         portionformatex.setLanguage(s5);
      }

      label172: {
         spr_u2507__u2595_/* $VF was: spr┇▕ */(sprxxz, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9-;s'*-21s ;,*;+ 2=01"), portionformatex.getTextLineFormat());
         spr_u254B__u2595_/* $VF was: spr╋▕ */(sprxxz, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[}Y#EzObS#BkNzPgZb"), portionformatex.getFill());
         label171:
         if (portionformatex.getFill().getFillType() == FillFormatType.UN_DEFINED
            && sprxxz.spr_u2440__u2516_/* $VF was: spr⑀┖ */("color")
            && !sprxxz.spr_u251A_/* $VF was: spr┚ */("color").equals("inherit")) {
            portionformatex.getFill().setFillType(FillFormatType.SOLID);

            try {
               new sprxcq(sprxxz.spr_u251A_/* $VF was: spr┚ */("color")).spr_u250C__u2530_/* $VF was: spr┌┰ */(portionformatex.getFill().getSolidColor());
            } catch (Exception exception) {
               exception.printStackTrace();
               break label171;
            }

            sprxxzxx = sprxxz;
            break label172;
         }

         sprxxzxx = sprxxz;
      }

      float f;
      if (!Float.isNaN(f = spr_u2159__u2594_/* $VF was: spr⅙▔ */(sprxxzxx, sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3'1y*1& s&?=-1"), Float.NaN))) {
         portionformatex.setScriptDistance(f);
      } else if (!Float.isNaN(f = spr_u2159__u2594_/* $VF was: spr⅙▔ */(sprxxz, "vertical-align", Float.NaN))) {
         portionformatex.setScriptDistance(-f);
      } else {
         switch (spr_u2594__u2595_/* $VF was: spr▔▕ */(sprxxz, "vertical-align", spr_u00AE_, -1)) {
            case -1:
            case 0:

               portionformatex.setScriptDistance(Float.NaN);
               return;
            case 1:
               portionformatex.setScriptDistance(0.0F);
               return;
            case 2:
            case 6:
               portionformatex.setScriptDistance(40.0F);
               return;
            case 3:
               portionformatex.setScriptDistance(20.0F);
               return;
            case 4:
               portionformatex.setScriptDistance(-25.0F);
               return;
            case 5:
               portionformatex.setScriptDistance(30.0F);
            default:
               return;
            case 7:
            case 8:
               portionformatex.setScriptDistance(40.0F);
         }
      }
   }

   public static String spr_u2580__u2595_/* $VF was: spr▀▕ */(TextParagraphProperties textparagraphproperties) {
      spragp a;
      spr_u2542__u2595_/* $VF was: spr╂▕ */(a = new spragp(sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */()), "margin-top", textparagraphproperties.getSpaceBefore(), Float.NaN);
      spragp spragpx;
      if (textparagraphproperties.getLineSpacing() > 0.0F) {
         spragpx = a;
         spr_u2530__u2595_/* $VF was: spr┰▕ */(a, "line-height", textparagraphproperties.getLineSpacing(), Float.NaN);
      } else {
         spragpx = a;
         spr_u2542__u2595_/* $VF was: spr╂▕ */(a, "line-height", -textparagraphproperties.getLineSpacing(), Float.NaN);
      }

      spr_u2542__u2595_/* $VF was: spr╂▕ */(spragpx, "margin-bottom", textparagraphproperties.getSpaceAfter(), Float.NaN);
      spr_u2542__u2595_/* $VF was: spr╂▕ */(a, "text-indent", textparagraphproperties.getIndent(), Float.NaN);
      spr_u2542__u2595_/* $VF was: spr╂▕ */(a, "margin-left", textparagraphproperties.getLeftMargin(), Float.NaN);
      spr_u2542__u2595_/* $VF was: spr╂▕ */(a, "margin-right", textparagraphproperties.getRightMargin(), Float.NaN);
      spr_u2122__u2594_/* $VF was: spr™▔ */(a, "text-align", spr_u2122_, textparagraphproperties.spr_u203C_.getValue(), TextAlignmentType.NONE.getValue());
      spr_u2122__u2594_/* $VF was: spr™▔ */(a, "direction", spr_u2019_, textparagraphproperties.getRightToLeft().getValue(), TriState.NULL.getValue());
      spr_u2122__u2594_/* $VF was: spr™▔ */(a, "punctuation-wrap", spr_u2018_, textparagraphproperties.getHangingPunctuation().getValue(), TriState.NULL.getValue());
      if (textparagraphproperties.getTabStopsList().getCount() > 0) {
         TabAlignmentType tabalignmenttype = textparagraphproperties.getTabStopsList().get(0).getAlignment();
         StringBuilder stringbuilder = new StringBuilder(
            spr_u00A9_.spr_u2534_/* $VF was: spr┴ */(textparagraphproperties.getTabStopsList().get(0).getAlignment().getValue())
         );

         int ax;
         for (int j = ax = 0; j < textparagraphproperties.getTabStopsList().getCount(); j = ax) {
            if (tabalignmenttype != textparagraphproperties.getTabStopsList().get(ax).getAlignment()) {
               tabalignmenttype = textparagraphproperties.getTabStopsList().get(ax).getAlignment();
               stringbuilder.append(' ');
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(
                  stringbuilder, spr_u00A9_.spr_u2534_/* $VF was: spr┴ */(textparagraphproperties.getTabStopsList().get(ax).getAlignment().getValue())
               );
            }

            stringbuilder.append(' ');
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(
               stringbuilder, spruwga.spr_u250F__u06E9__uFEFF__u2014_/* $VF was: spr┏۩﻿— */(textparagraphproperties.getTabStopsList().get(ax).getPosition())
            );
            ax++;
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, "pt");
         }

         a.spr_u257A__u00AC_/* $VF was: spr╺¬ */("tab-stops", stringbuilder.toString());
      }

      return spr_u2159__u2595_/* $VF was: spr⅙▕ */(a);
   }

   public static float spr_u2159__u2594_/* $VF was: spr⅙▔ */(sprxxz sprxxz, String s, float f) {
      String a;
      return (a = sprxxz.spr_u251A_/* $VF was: spr┚ */(s)) == null ? f : new sprxcq(a).spr_u258C__u2531_/* $VF was: spr▌┱ */(f);
   }

   public static void spr_u2018__u2595_/* $VF was: spr‘▕ */(sprmy sprmy, String s, float f, float f1) {
      if (spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(f, f1)) {
         sprmy.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
      } else {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f));
      }
   }

   static {
      char[] achar = new char[3];
      boolean flag = true;
      achar[0] = '\'';
      achar[1] = '\\';
      achar[2] = '\n';
      spr_u203C_ = achar;
      String[] astring = new String[3];
      boolean flag1 = true;
      astring[0] = "inherit";
      astring[1] = "ltr";
      astring[2] = "rtl";
      spr_u2019_ = new sprvqz(-1, true, astring);
      astring = new String[5];
      flag1 = true;
      astring[0] = "inherit";
      astring[1] = "left";
      astring[2] = "center";
      astring[3] = "right";
      astring[4] = "justify";
      spr_u2122_ = new sprvqz(-1, true, astring);
      astring = new String[2];
      flag1 = true;
      astring[0] = "simple";
      astring[1] = "hanging";
      spr_u2018_ = new sprvqz(0, true, astring);
      astring = new String[2];
      flag1 = true;
      astring[0] = "solid";
      astring[1] = "gradient";
      spr_u2031_ = new sprvqz(1, true, astring);
      astring = new String[17];
      flag1 = true;
      astring[0] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6?753,;+::e");
      astring[1] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zSvB?");
      astring[2] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6?753,;+::f");
      astring[3] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("zSvB<");
      astring[4] = "accent1";
      astring[5] = "accent2";
      astring[6] = "accent3";
      astring[7] = "accent4";
      astring[8] = "accent5";
      astring[9] = "accent6";
      astring[10] = "hyperlink";
      astring[11] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("2182;)1:<'$;&2=0?");
      astring[12] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("EzObSmYbY|");
      astring[13] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("0?&5e");
      astring[14] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZgQfB?");
      astring[15] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("0?&5f");
      astring[16] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZgQfB<");
      spr_u201D_ = new sprvqz(0, true, astring);
      astring = new String[4];
      flag1 = true;
      astring[0] = "linear";
      astring[1] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("$? 6y,1= ");
      astring[2] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("~Wz^#UgDmZk");
      astring[3] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".5*<s'65.1");
      spr_u2020_ = new sprvqz(0, true, astring);
      astring = new String[2];
      flag1 = true;
      astring[0] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xa");
      astring[1] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("-;'");
      spr_u2022_ = new sprvqz(0, true, astring);
      astring = new String[11];
      flag1 = true;
      astring[0] = "solid";
      astring[1] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("RaBiSb");
      astring[2] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("0?'63;8");
      astring[3] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("bY`QjW}^iSb");
      astring[4] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */(":5-<:;*3;8");
      astring[5] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZaXiRoEfRaBiSb");
      astring[6] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("81:90?'601 :;*3;8");
      astring[7] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("jW}^}O}");
      astring[8] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */(":;*'''");
      astring[9] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("RoEfRaB}O}");
      astring[10] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("0?'601 :;*'''");
      spr_u2021_ = new sprvqz(0, true, astring);
      astring = new String[3];
      flag1 = true;
      astring[0] = "round";
      astring[1] = "bevel";
      astring[2] = "miter";
      spr_u2026_ = new sprvqz(0, true, astring);
      astring = new String[3];
      flag1 = true;
      astring[0] = "round";
      astring[1] = "square";
      astring[2] = "flat";
      spr_u00B6_ = new sprvqz(0, true, astring);
      astring = new String[5];
      flag1 = true;
      astring[0] = "simple";
      astring[1] = "double";
      astring[2] = "thinthick";
      astring[3] = "thickthin";
      astring[4] = "triple";
      spr_u201C_ = new sprvqz(0, true, astring);
      astring = new String[2];
      flag1 = true;
      astring[0] = "center";
      astring[1] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("gX}Sz");
      spr_u2046_ = new sprvqz(0, true, astring);
      astring = new String[9];
      flag1 = true;
      astring[0] = "inherit";
      astring[1] = "baseline";
      astring[2] = "bottom";
      astring[3] = "middle";
      astring[4] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("'+6");
      astring[5] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("}C~S|");
      astring[6] = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */(" ;,*y<;* 19");
      astring[7] = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("BkNz\u001bzY~");
      astring[8] = "top";
      spr_u00AE_ = new sprvqz(0, true, astring);
      astring = new String[4];
      flag1 = true;
      astring[0] = "left";
      astring[1] = "center";
      astring[2] = "right";
      astring[3] = "decimal";
      spr_u00A9_ = new sprvqz(0, true, astring);
   }

   public static int spr_u2594__u2595_/* $VF was: spr▔▕ */(sprxxz sprxxz, String s, sprvqz sprvqz, int i) {
      String a;
      return (a = sprxxz.spr_u251A_/* $VF was: spr┚ */(s)) != null && sprvqz.spr_u2440__u2516_/* $VF was: spr⑀┖ */(a) ? sprvqz.spr_u251A_/* $VF was: spr┚ */(a) : i;
   }

   public static String[] spr_u201C__u25A0_/* $VF was: spr“■ */(sprxxz sprxxz, String s) {
      String a;
      if ((a = sprxxz.spr_u251A_/* $VF was: spr┚ */(s)) == null) {
         return null;
      }

      sprxcq sprxcq = new sprxcq(a);
      ArrayList arraylist = new ArrayList();
      String[] astring = a.split(",");

      String s2;
      int ax;
      for (int j = ax = 0; j < astring.length && !"".equals(s2 = spr_u2500__u25A0_/* $VF was: spr─■ */(astring[ax])); j = ++ax) {
         sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, s2);
         sprxcq.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
         if (sprxcq.spr_u2247__u2514_/* $VF was: spr≇└ */() == ',') {
            sprxcq.spr_u257E__u2514_/* $VF was: spr╾└ */();
         }
      }

      String[] astring1 = new String[0];
      boolean flag = true;
      return (String[])(String[])arraylist.toArray(astring1);
   }

   public static void spr_u2122__u2594_/* $VF was: spr™▔ */(sprmy sprmy, String s, sprvqz sprvqz, int i, int j) {
      if (i == j) {
         sprmy.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
      } else {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, sprvqz.spr_u2534_/* $VF was: spr┴ */(i));
      }
   }

   public static void spr_u2530__u2595_/* $VF was: spr┰▕ */(sprmy sprmy, String s, float f, float f1) {
      if (spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(f, f1)) {
         sprmy.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
      } else {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, spruwga.spr_u00AC__u06E9__uFEFF__u2014_/* $VF was: spr¬۩﻿— */(f) + '%');
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2519__u2595_/* $VF was: spr┙▕ */(sprmy sprmy, String s, GradientFillFormat gradientfillformat, ActiveSlide activeslide, sprodr sprodr) {
      spr_u2122__u2594_/* $VF was: spr™▔ */(
         sprmy, s + sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s'65:1*-.1"), spr_u2020_, gradientfillformat.getGradientShape().getValue(), GradientShapeType.NONE.getValue()
      );
      switch (sprcmz.spr_u2031_[gradientfillformat.getGradientShape().ordinal()]) {
         case 1:

            spr_u2018__u2595_/* $VF was: spr‘▕ */(
               sprmy,
               new StringBuilder().insert(0, s).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b}^oRk\u001bb_`SoD}^oRk\u001boXiZk")).toString(),
               gradientfillformat.getLinearGradientFill().getAngle() * 60000.0F,
               Float.NaN
            );
            spr_u2122__u2594_/* $VF was: spr™▔ */(
               sprmy,
               new StringBuilder().insert(0, s).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s'65:1s87:;5,'65:1s2-7?8;0")).toString(),
               spr_u2022_,
               gradientfillformat.getLinearGradientFill().isScaled().getValue(),
               TriState.NULL.getValue()
            );
            break;
         case 2:
         case 3:
         case 4:
            spr_u2530__u2595_/* $VF was: spr┰▕ */(
               sprmy,
               new StringBuilder().insert(0, s).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("#EfWjS#DkUzPgZb\u001b~UzZkPz")).toString(),
               gradientfillformat.spr_u00A9_.getLeft(),
               Float.NaN
            );
            spr_u2530__u2595_/* $VF was: spr┰▕ */(
               sprmy,
               new StringBuilder().insert(0, s).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s'65:1s&;7*2782y.7*&736 ")).toString(),
               gradientfillformat.spr_u00A9_.getRight(),
               Float.NaN
            );
            spr_u2530__u2595_/* $VF was: spr┰▕ */(
               sprmy,
               new StringBuilder().insert(0, s).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b}^oRk\u001b|SmBh_bZ#FmBzY~")).toString(),
               gradientfillformat.spr_u00A9_.getTop(),
               Float.NaN
            );
            spr_u2530__u2595_/* $VF was: spr┰▕ */(
               sprmy,
               new StringBuilder().insert(0, s).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("y-<?0;y,1= 8=28s$= <;* 19")).toString(),
               gradientfillformat.spr_u00A9_.getBottom(),
               Float.NaN
            );
      }

      StringBuilder stringbuilder = new StringBuilder();

      int a;
      for (int j = a = 0; j < gradientfillformat.getGradientStops().getCount(); j = ++a) {
         GradientStop ax = gradientfillformat.getGradientStops().get(a);
         sprmqja sprmqja = gradientfillformat.getGradientStops().get(a).getColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         String s2 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\"M>K.j-M?\fv\u0004sM<\fv\u0004sM=\fv\u0004s\u0016u\u0002s");
         Object[] aobject = new Object[5];
         boolean flag = true;
         aobject[0] = (int)(ax.getPosition() * 100000.0F + 0.5F);
         aobject[1] = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
         aobject[2] = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
         aobject[3] = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
         aobject[4] = ax.getColor().getSchemeColor().getValue();
         sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s2, aobject);
         s2 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("~/n)");
         aobject = new Object[1];
         flag = true;
         aobject[0] = (int)(sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() * 100000.0F / 255.0F);
         sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s2, aobject);
         String axx = spr_u25A1__u2595_/* $VF was: spr□▕ */(ax.getColor());
         if (axx != null) {
            s2 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016u\u0006s");
            aobject = new Object[1];
            flag = true;
            aobject[0] = axx;
            sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s2, aobject);
         }
      }

      if (stringbuilder.length() > 2) {
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
            new StringBuilder().insert(0, s).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("y- 1$2=- ")).toString(),
            stringbuilder.substring(2, 2 + (stringbuilder.length() - 2))
         );
      }
   }

   public static float spr_u250E__u2595_/* $VF was: spr┎▕ */(sprxxz sprxxz, String s, float f) {
      String a;
      return (a = sprxxz.spr_u251A_/* $VF was: spr┚ */(s)) == null ? f : new sprxcq(a).spr_u2522__u2530_/* $VF was: spr┢┰ */(f);
   }

   public static void spr_u232E__u25A0_/* $VF was: spr⌮■ */(sprxxz sprxxz, TextParagraphProperties textparagraphproperties, float f) throws DocumentEditException {
      textparagraphproperties.setSpaceBefore(spr_u06E9__u2595_/* $VF was: spr۩▕ */(sprxxz, "margin-top", Float.NaN));
      float f1 = 0.0F;
      boolean a = false;
      if (sprxxz.spr_u251A_/* $VF was: spr┚ */("line-height") != null) {
         try {
            f1 = Float.parseFloat(sprxxz.spr_u251A_/* $VF was: spr┚ */("line-height"));
            a = true;
         } catch (NumberFormatException numberformatexception) {
         }
      }

      TextParagraphProperties textparagraphproperties1;
      if ("normal".equals(sprxxz.spr_u251A_/* $VF was: spr┚ */("line-height"))) {
         textparagraphproperties1 = textparagraphproperties;
         textparagraphproperties.setLineSpacing(Float.NaN);
      } else if (a) {
         textparagraphproperties.setLineSpacing(f1 * 100.0F);
         textparagraphproperties1 = textparagraphproperties;
      } else {
         textparagraphproperties.setLineSpacing(spr_u2545__u2595_/* $VF was: spr╅▕ */(sprxxz, "line-height", Float.NaN));
         textparagraphproperties1 = textparagraphproperties;
      }

      textparagraphproperties1.setSpaceAfter(spr_u06E9__u2595_/* $VF was: spr۩▕ */(sprxxz, "margin-bottom", Float.NaN));
      textparagraphproperties.setIndent(spr_u06E9__u2595_/* $VF was: spr۩▕ */(sprxxz, "text-indent", Float.NaN));
      textparagraphproperties.setLeftMargin(spr_u06E9__u2595_/* $VF was: spr۩▕ */(sprxxz, "margin-left", Float.NaN));
      textparagraphproperties.setRightMargin(spr_u06E9__u2595_/* $VF was: spr۩▕ */(sprxxz, "margin-right", Float.NaN));
      textparagraphproperties.setAlignment(
         TextAlignmentType.getTextAlignmentTypeFromValue(spr_u2594__u2595_/* $VF was: spr▔▕ */(sprxxz, "text-align", spr_u2122_, TextAlignmentType.NONE.getValue()))
      );
      textparagraphproperties.setRightToLeft(TriState.getTriStateFromValue(spr_u2594__u2595_/* $VF was: spr▔▕ */(sprxxz, "direction", spr_u2019_, TriState.NULL.getValue())));
      textparagraphproperties.setHangingPunctuation(
         TriState.getTriStateFromValue(spr_u2594__u2595_/* $VF was: spr▔▕ */(sprxxz, "punctuation-wrap", spr_u2018_, TriState.NULL.getValue()))
      );
      String ax;
      if ((ax = sprxxz.spr_u251A_/* $VF was: spr┚ */("tab-stops")) != null) {
         TabAlignmentType tabalignmenttype = TabAlignmentType.LEFT;
         sprxcq sprxcq = new sprxcq(ax);
         sprvgka sprvgka = com.spire.presentation.packages.sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */();

         while (true) {
            sprxcq sprxcqx = sprxcq;

            while (true) {
               int i = sprxcqx.spr_u25A6_/* $VF was: spr▦ */();
               float axx;
               if (!Float.isNaN(axx = sprxcq.spr_u258C__u2531_/* $VF was: spr▌┱ */(Float.NaN))) {
                  sprxcqx = sprxcq;
                  textparagraphproperties.getTabStopsList().append(new TabStop(f / 100.0 * axx, tabalignmenttype));
               } else {
                  sprxcq.spr_u252A__u2508_/* $VF was: spr┪┈ */(i);
                  float axxx;
                  if (!Float.isNaN(axxx = sprxcq.spr_u224B__u2530_/* $VF was: spr≋┰ */(Float.NaN))) {
                     sprxcqx = sprxcq;
                     textparagraphproperties.getTabStopsList().append(new TabStop(axxx, tabalignmenttype));
                  } else {
                     sprxcq.spr_u252A__u2508_/* $VF was: spr┪┈ */(i);
                     String axxxx;
                     if ((axxxx = sprxcq.spr_u2510__u2530_/* $VF was: spr┐┰ */()) == null || "".equals(axxxx)) {
                        return;
                     }

                     if (sprvgka.compare(axxxx, "left") == 0) {
                        tabalignmenttype = TabAlignmentType.LEFT;
                        sprxcqx = sprxcq;
                     } else if (sprvgka.compare(axxxx, "center") == 0) {
                        tabalignmenttype = TabAlignmentType.CENTER;
                        sprxcqx = sprxcq;
                     } else if (sprvgka.compare(axxxx, "right") == 0) {
                        tabalignmenttype = TabAlignmentType.RIGHT;
                        sprxcqx = sprxcq;
                     } else {
                        if (sprvgka.compare(axxxx, "decimal") != 0) {
                           break;
                        }

                        tabalignmenttype = TabAlignmentType.DECIMAL;
                        sprxcqx = sprxcq;
                     }
                  }
               }
            }
         }
      }
   }

   public static float spr_u2545__u2595_/* $VF was: spr╅▕ */(sprxxz sprxxz, String s, float f) {
      String a;
      if ((a = sprxxz.spr_u251A_/* $VF was: spr┚ */(s)) == null) {
         return f;
      }

      sprxcq sprxcq = new sprxcq(a);
      return a.indexOf("%") >= 0 ? sprxcq.spr_u250B__u2530_/* $VF was: spr┋┰ */() : sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */();
   }

   public static String spr_u2102__u2595_/* $VF was: sprℂ▕ */(ParagraphEx paragraphex, boolean i, ActiveSlide activeslide, sprodr sprodr) {
      sprmy sprmy = new spragp();
      ParagraphEx paragraphex1;
      if (paragraphex.getParagraphProperties().isBulletInheritFont() == TriState.TRUE && paragraphex.getParagraphProperties().getBulletFont() != null) {
         paragraphex1 = paragraphex;
         spr_u233B__u25A0_/* $VF was: spr⌻■ */(sprmy, "font-family", paragraphex.getParagraphProperties().getBulletFont().getFontName(activeslide.getTheme()));
      } else {
         if (paragraphex.getTextRanges().getCount() > 0 && paragraphex.getTextRanges().get(0).getFormat().getLatinFont() != null) {
            spr_u233B__u25A0_/* $VF was: spr⌻■ */(sprmy, "font-family", paragraphex.getTextRanges().get(0).getFormat().getLatinFont().getFontName(activeslide.getTheme()));
         }

         paragraphex1 = paragraphex;
      }

      if (paragraphex1.getTextRanges().getCount() > 0) {
         spr_u2542__u2595_/* $VF was: spr╂▕ */(
            sprmy,
            "font-size",
            paragraphex.getParagraphProperties().getBulletSize() / 100.0F * paragraphex.getTextRanges().get(0).getFormat().getFontHeight(),
            Float.NaN
         );
      }

      if (paragraphex.getParagraphProperties().spr_u250B__u3028_/* $VF was: spr┋〨 */() == TriState.TRUE) {
         sprmqja sprmqja = paragraphex.getParagraphProperties().getBulletColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr);
         String s2 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("-M>\fv\u0004sM?\fv\u0004sM<\fv\u0004s");
         Object[] aobject1 = new Object[3];
         boolean flag1 = true;
         aobject1[0] = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
         aobject1[1] = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
         aobject1[2] = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */("color", sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject1));
      }

      if (i) {
         if (paragraphex.getParagraphProperties().getTextTextBulletType() == TextBulletType.NUMBERED) {
            String s1 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3'1y-$;7752y8;,9? ");
            String s = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")X{[lCbZkBu\u0006sj\"M?K)");
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = Integer.valueOf(paragraphex.getParagraphProperties().getNumberedBulletStyle().getValue());
            aobject[1] = paragraphex.getParagraphProperties().getNumberedBulletStartWith();
            sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
            return spr_u2159__u2595_/* $VF was: spr⅙▕ */(sprmy);
         }

         sprmy.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3'1y-$;7752y8;,9? "), "bullet");
      }

      return spr_u2159__u2595_/* $VF was: spr⅙▕ */(sprmy);
   }

   private static String spr_u2159__u2595_(sprmy style) {
      StringBuilder builder = new StringBuilder();
      Iterator iterator = style.iterator();
      while (iterator.hasNext()) {
         sprnyja entry = (sprnyja)iterator.next();
         String pattern = sprriq.spr_u2156__u201C_("\ru\u0006s\fu\u0007s");
         Object[] arguments = new Object[2];
         arguments[0] = entry.getKey();
         arguments[1] = entry.getValue();
         sprghha.spr_u252B__u21C7__uFEFF__u2014_(builder, pattern, arguments);
      }

      return builder.length() == 0 ? null : builder.substring(0, builder.length());
   }

   private static String spr_u2507__u25A0_/* $VF was: spr┇■ */(String color) {
      String a = "";
      if (color.contains("rgb")) {
         int ax = color.indexOf("(");
         int axx = color.indexOf(")");
         if (ax >= 0 && axx >= 0) {
            String[] axxx = color.substring(ax + 1, axx).split(",");
            Integer axxxx = new Integer(axxx[0].trim());
            Integer axxxxx = new Integer(axxx[1].trim());
            Integer axxxxxx = new Integer(axxx[2].trim());
            StringBuilder var10000 = new StringBuilder().insert(0, "#");
            String var10001 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dl,");
            Object[] var10002 = new Object[1];
            boolean var10004 = true;
            var10002[0] = axxxx;
            var10000 = var10000.append(String.format(var10001, var10002));
            var10001 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013>\u0004v");
            var10002 = new Object[1];
            var10004 = true;
            var10002[0] = axxxxx;
            var10000 = var10000.append(String.format(var10001, var10002));
            var10001 = sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dl,");
            var10002 = new Object[1];
            var10004 = true;
            var10002[0] = axxxxxx;
            a = var10000.append(String.format(var10001, var10002)).toString();
         }
      }

      return a;
   }


   private static void spr_u2523__u2595_/* $VF was: spr┣▕ */(sprmy style, String prefix, ColorFormat colorFormat, ActiveSlide slide, sprodr styleColor) {
      sprmqja a = null;

      sprmy var10000;
      label24: {
         try {
            a = colorFormat.spr_u2121__u2547_/* $VF was: spr℡╇ */(slide, styleColor).spr_u224C__u00B6_/* $VF was: spr≌¶ */();
         } catch (Exception var8) {
            var10000 = style;
            var8.printStackTrace();
            break label24;
         }

         var10000 = style;
      }

      String var10001 = new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s7181&")).toString();
      String var10002 = sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("-M>\fv\u0004sM?\fv\u0004sM<\fv\u0004s");
      Object[] var10003 = new Object[3];
      boolean var10005 = true;
      var10003[0] = a.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
      var10003[1] = a.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
      var10003[2] = a.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
      var10000.spr_u2545__u00AC_/* $VF was: spr╅¬ */(var10001, sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(var10002, var10003));
      if (colorFormat.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2020_) {
         spr_u2122__u2594_/* $VF was: spr™▔ */(
            style, prefix + sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("y*<;9;7181&"), spr_u201D_, colorFormat.getSchemeColor().getValue(), SchemeColor.NONE.getValue()
         );
      }

      float ax = colorFormat.spr_u2528__u2557_/* $VF was: spr┨╗ */(slide, styleColor).spr_u2020_;
      spr_u2530__u2595_/* $VF was: spr┰▕ */(
         style, new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001boZ~^o")).toString(), ax * 100.0F, 100.0F
      );
      String axx;
      if ((axx = spr_u25A1__u2595_/* $VF was: spr□▕ */(colorFormat)) != null && !"".equals(axx)) {
         style.spr_u2545__u00AC_/* $VF was: spr╅¬ */(new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s7181&*&?:-21&3'")).toString(), axx);
      }
   }


   private static void spr_u00A7__u25A0_/* $VF was: spr§■ */(sprxxz style, String prefix, ColorFormat colorFormat) {
      sprxxz var10000;
      label40: {
         String a;
         label39:
         if ((a = style.spr_u251A_/* $VF was: spr┚ */(prefix + sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bmYbY|"))) != null) {
            try {
               new sprxcq(a).spr_u250C__u2530_/* $VF was: spr┌┰ */(colorFormat);
            } catch (Exception ax) {
               ax.printStackTrace();
               break label39;
            }

            var10000 = style;
            break label40;
         }

         var10000 = style;
      }

      label33: {
         SchemeColor a;
         label32:
         if ((
               a = SchemeColor.getSchemeColorFromValue(
                  spr_u2594__u2595_/* $VF was: spr▔▕ */(
                     var10000,
                     new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("y*<;9;7181&")).toString(),
                     spr_u201D_,
                     SchemeColor.NONE.getValue()
                  )
               )
            )
            != SchemeColor.NONE) {
            try {
               colorFormat.setSchemeColor(a);
            } catch (Exception ax) {
               ax.printStackTrace();
               break label32;
            }

            var10000 = style;
            break label33;
         }

         var10000 = style;
      }

      float a;
      if (!Float.isNaN(
         a = spr_u2159__u2594_/* $VF was: spr⅙▔ */(
            var10000, new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001boZ~^o")).toString(), Float.NaN
         )
      )) {
         colorFormat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2022_, a / 100.0F);
      }

      String var8;
      if ((var8 = style.spr_u251A_/* $VF was: spr┚ */(new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s7181&*&?:-21&3'")).toString()))
         != null) {
         spr_u3181__u2595_/* $VF was: sprㆁ▕ */(new sprxcq(var8), colorFormat);
      }
   }


   private static void spr_u222B__u2595_(sprmy style, String prefix, TextLineFormat format, ActiveSlide slide, sprodr styleColor) {
      sprmy var10000;
      switch (sprcmz.spr_u201D_[format.getFillFormat().getFillType().ordinal()]) {
         case 1:
            var10000 = style;


            spr_u2122__u2594_(
               style,
               new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#BwFk")).toString(),
               spr_u2031_,
               format.getFillFormat().getFillType().getValue(),
               FillFormatType.UN_DEFINED.getValue()
            );
            spr_u2523__u2595_(style, prefix + sprctc.spr_u2156__u201C_("y8=28"), format.getFillFormat().getSolidFillColor(), slide, styleColor);
            break;
         case 2:
            spr_u2122__u2594_(
               style,
               new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#BwFk")).toString(),
               spr_u2031_,
               format.getFillFormat().getFillType().getValue(),
               FillFormatType.UN_DEFINED.getValue()
            );
            spr_u2519__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s2782y9&?0710 8=28")).toString(),
               format.getFillFormat().getGradient(),
               slide,
               styleColor
            );
         default:
            var10000 = style;
      }

      spr_u2122__u2594_(
         var10000,
         new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("\u001baCzZgXkEzObS#RoEf")).toString(),
         spr_u2021_,
         format.getDashStyle().getValue(),
         LineDashStyleType.NONE.getValue()
      );
      spr_u2122__u2594_(
         style,
         new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s;+ 2=01- '8;y4;7:")).toString(),
         spr_u2026_,
         format.getJoinStyle().getValue(),
         LineJoinType.NONE.getValue()
      );
      spr_u2122__u2594_(
         style,
         new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#Y{Bb_`S}BwZk\u001bb_`SmW~")).toString(),
         spr_u00B6_,
         format.getCapStyle().getValue(),
         LineCapStyle.NONE.getValue()
      );
      spr_u2122__u2594_(
         style,
         new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s;+ 2=01- '8;y=;3$1!00")).toString(),
         spr_u201C_,
         format.getStyle().getValue(),
         TextLineStyle.NONE.getValue()
      );
      spr_u2122__u2594_(
         style,
         new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#Y{Bb_`S}BwZk\u001boZgQ`")).toString(),
         spr_u2046_,
         format.getAlignment().getValue(),
         PenAlignmentType.NONE.getValue()
      );
   }

   private static void spr_u2510__u2595_(sprmy style, String prefix, FillFormat format, ActiveSlide slide, sprodr styleColor) {
      switch (sprcmz.spr_u201D_[format.getFillType().ordinal()]) {
         case 1:

            spr_u2122__u2594_(
               style,
               new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("y*-.1")).toString(),
               spr_u2031_,
               format.getFillType().getValue(),
               FillFormatType.UN_DEFINED.getValue()
            );
            spr_u2523__u2595_(style, prefix + sprriq.spr_u2156__u201C_("#PgZb"), format.getSolidColor(), slide, styleColor);
            sprmqja a = format.getSolidColor().spr_u258B__u2547_(slide, styleColor);
            String var10002 = sprctc.spr_u2156__u201C_("w%dd,l)%ed,l)%fd,l)");
            Object[] var10003 = new Object[3];
            boolean var10005 = true;
            var10003[0] = a.spr_u201D__u233E__uFEFF__u2014_();
            var10003[1] = a.spr_u2156__u233C__uFEFF__u2014_();
            var10003[2] = a.spr_u2018__u233E__uFEFF__u2014_();
            style.spr_u2545__u00AC_("color", sprraia.spr_u215C__u2031__uFEFF__u2014_(var10002, var10003));
            return;
         case 2:
            spr_u2122__u2594_(
               style,
               new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#BwFk")).toString(),
               spr_u2031_,
               format.getFillType().getValue(),
               FillFormatType.UN_DEFINED.getValue()
            );
            spr_u2519__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s2782y9&?0710 8=28")).toString(),
               format.getGradient(),
               slide,
               styleColor
            );
      }
   }


   private static void spr_u2507__u2595_(sprxxz style, String prefix, TextLineFormat format) {
      format.getFillFormat()
         .setFillType(
            FillFormatType.getFillFormatTypeFromValue(
               spr_u2594__u2595_(style, prefix + sprctc.spr_u2156__u201C_("y*-.1"), spr_u2031_, FillFormatType.UN_DEFINED.getValue())
            )
         );
      TextLineFormat var10000;
      switch (sprcmz.spr_u201D_[format.getFillFormat().getFillType().ordinal()]) {
         case 1:

            spr_u00A7__u25A0_(
               style,
               new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#PgZb")).toString(),
               format.getFillFormat().getSolidFillColor()
            );
            var10000 = format;
            break;
         case 2:
            spr_u257A__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s2782y9&?0710 8=28")).toString(),
               format.getFillFormat().getGradient()
            );
         default:
            var10000 = format;
      }

      var10000.setDashStyle(
         LineDashStyleType.getLineDashStyleTypeFromValue(
            spr_u2594__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("\u001baCzZgXkEzObS#RoEf")).toString(),
               spr_u2021_,
               LineDashStyleType.NONE.getValue()
            )
         )
      );
      format.setJoinStyle(
         LineJoinType.getLineJoinTypeFromValue(
            spr_u2594__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s;+ 2=01- '8;y4;7:")).toString(),
               spr_u2026_,
               LineJoinType.NONE.getValue()
            )
         )
      );
      format.setCapStyle(
         LineCapStyle.getLineCapStyleFromValue(
            spr_u2594__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#Y{Bb_`S}BwZk\u001bb_`SmW~")).toString(),
               spr_u00B6_,
               LineCapStyle.NONE.getValue()
            )
         )
      );
      format.setStyle(
         TextLineStyle.getTextLineStyleFromValue(
            spr_u2594__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s;+ 2=01- '8;y=;3$1!00")).toString(),
               spr_u201C_,
               TextLineStyle.NONE.getValue()
            )
         )
      );
      format.setAlignment(
         PenAlignmentType.getPenAlignmentTypeFromValue(
            spr_u2594__u2595_(
               style,
               new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#Y{Bb_`S}BwZk\u001boZgQ`")).toString(),
               spr_u2046_,
               PenAlignmentType.NONE.getValue()
            )
         )
      );
   }

   private static void spr_u254B__u2595_(sprxxz style, String prefix, FillFormat format) {
      if (FillFormatType.getFillFormatTypeFromValue(
            spr_u2594__u2595_(style, prefix + sprriq.spr_u2156__u201C_("#BwFk"), spr_u2031_, FillFormatType.UN_DEFINED.getValue())
         )
         != FillFormatType.UN_DEFINED) {
         format.setFillType(
            FillFormatType.getFillFormatTypeFromValue(
               spr_u2594__u2595_(
                  style,
                  new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("y*-.1")).toString(),
                  spr_u2031_,
                  FillFormatType.UN_DEFINED.getValue()
               )
            )
         );
      }

      switch (sprcmz.spr_u201D_[format.getFillType().ordinal()]) {
         case 1:

            spr_u00A7__u25A0_(
               style, new StringBuilder().insert(0, prefix).append(sprriq.spr_u2156__u201C_("#PgZb")).toString(), format.getSolidColor()
            );
            return;
         case 2:
            spr_u257A__u2595_(
               style, new StringBuilder().insert(0, prefix).append(sprctc.spr_u2156__u201C_("s2782y9&?0710 8=28")).toString(), format.getGradient()
            );
      }
   }
}
