package com.spire.presentation.packages;


import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.packages.spradr;
import com.spire.presentation.packages.sprbiaa;
import com.spire.presentation.packages.sprcta;
import com.spire.presentation.packages.sprdkaa;
import com.spire.presentation.packages.sprduo;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprexo;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.spridaa;
import com.spire.presentation.packages.sprjlaa;
import com.spire.presentation.packages.sprleaa;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprniga;
import com.spire.presentation.packages.sproqda;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprriaa;
import com.spire.presentation.packages.sprsvda;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprvjaa;
import com.spire.presentation.packages.sprwiaa;
import com.spire.presentation.packages.sprydr;
import com.spire.presentation.packages.sprylaa;
import com.spire.presentation.packages.sprzgaa;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.TextFont;
import com.spire.presentation.TextStrikethroughType;
import com.spire.presentation.TextUnderlineType;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.ParagraphList;
import com.spire.presentation.drawing.FillFormatType;

@sprtea
public class sprhnaa {
   @sprtea
   public static boolean spr_u2542__u25A6_/* $VF was: spr╂▦ */(sprniga sprniga) {
      sprniga sprnigax = sprniga;

      while (true) {
         switch (sprnigax.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
            case 0:

               return false;
            case 1:
               return true;
            case 15:
               sprniga.spr_u3028__u203B__uFEFF__u2014_/* $VF was: spr〨※﻿— */();
               return false;
            default:
               sprnigax = sprniga;
               sprniga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
         }
      }
   }

   @sprtea
   public static PortionFormatEx spr_u2595__u25A7_/* $VF was: spr▕▧ */(sprniga sprniga, boolean i) {
      PortionFormatEx portionformatex = new PortionFormatEx();
      if (sprniga.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
         label118:
         while (true) {
            sprniga sprnigax = sprniga;

            while (sprnigax.spr_u252D__u2542_/* $VF was: spr┭╂ */()) {
               if ("lang".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprnigax = sprniga;
                  portionformatex.setLanguage(sprniga.spr_u2540_/* $VF was: spr╀ */());
               } else if ("altLang".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprnigax = sprniga;
                  portionformatex.spr_uFE3C_ = sprniga.spr_u2540_/* $VF was: spr╀ */();
               } else if ("sz".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprnigax = sprniga;
                  portionformatex.setFontHeight(
                     sprsvda.spr_u258C__u215A_/* $VF was: spr▌⅚ */(sprniga.spr_u2540_/* $VF was: spr╀ */(), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) / 5
                  );
               } else if ("b".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  portionformatex.isBold("1".equals(sprniga.spr_u2540_/* $VF was: spr╀ */()) ? TriState.TRUE : TriState.FALSE);
                  sprnigax = sprniga;
               } else if ("i".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  portionformatex.isItalic("1".equals(sprniga.spr_u2540_/* $VF was: spr╀ */()) ? TriState.TRUE : TriState.FALSE);
                  sprnigax = sprniga;
               } else if ("u".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  if (!ParagraphList.spr_u00B6_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(sprniga.spr_u2540_/* $VF was: spr╀ */())) {
                     continue label118;
                  }

                  sprnigax = sprniga;
                  portionformatex.setTextUnderlineType(
                     TextUnderlineType.getTextUnderlineTypeFromValue(ParagraphList.spr_u00B6_.spr_u251A_/* $VF was: spr┚ */(sprniga.spr_u2540_/* $VF was: spr╀ */()))
                  );
               } else {
                  if (!"strike".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     if ("baseline".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */()) && Double.parseDouble(sprniga.spr_u2540_/* $VF was: spr╀ */()) != 0.0) {
                     }
                     continue label118;
                  }

                  if ("dblStrike".equals(sprniga.spr_u2540_/* $VF was: spr╀ */())) {
                     sprnigax = sprniga;
                     portionformatex.setTextStrikethroughType(TextStrikethroughType.DOUBLE);
                  } else {
                     if (!"sngStrike".equals(sprniga.spr_u2540_/* $VF was: spr╀ */())) {
                        continue label118;
                     }

                     sprnigax = sprniga;
                     portionformatex.setTextStrikethroughType(TextStrikethroughType.SINGLE);
                  }
               }
            }

            sprniga.spr_u2042__u2542_/* $VF was: spr⁂╂ */();
            break;
         }
      }

      sprniga sprnigax;
      if (sprniga.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         if (!i) {
            return portionformatex;
         }

         sprnigax = sprniga;
         sprniga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
      } else {
         sprnigax = sprniga;
      }

      sprnigax.spr_u00A7_/* $VF was: spr§ */();

      while (spr_u2542__u25A6_/* $VF was: spr╂▦ */(sprniga)) {
         boolean flag;
         if ("solidFill".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            portionformatex.getFill().setFillType(FillFormatType.SOLID);

            label87: {
               try {
                  portionformatex.getFill().spr_u203C_ = spr_u25A6__u25A6_/* $VF was: spr▦▦ */(sprniga);
               } catch (Exception exception) {
                  sprnigax = sprniga;
                  exception.printStackTrace();
                  break label87;
               }

               sprnigax = sprniga;
            }

            sprnigax.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
            flag = (boolean)i;
         } else if ("latin".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            String a = sprniga.spr_u251B__u253B_/* $VF was: spr┛┻ */("typeface");
            portionformatex.setLatinFont(new TextFont(a));
            sprniga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
            flag = (boolean)i;
         } else if ("ea".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            String s1 = sprniga.spr_u251B__u253B_/* $VF was: spr┛┻ */("typeface");
            portionformatex.setEastAsianFont(new TextFont(s1));
            sprniga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
            flag = (boolean)i;
         } else if ("cs".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            String s2 = sprniga.spr_u251B__u253B_/* $VF was: spr┛┻ */("typeface");
            portionformatex.spr_u2122_ = new TextFont(s2);
            sprniga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
            flag = (boolean)i;
         } else if ("sym".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            String s3 = sprniga.spr_u251B__u253B_/* $VF was: spr┛┻ */("typeface");
            flag = (boolean)i;
            portionformatex.setSymbolFont(new TextFont(s3));
            sprniga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
         } else {
            sprniga.spr_u252D__u203C__uFEFF__u2014_/* $VF was: spr┭‼﻿— */();
            flag = (boolean)i;
         }

         if (!flag && "rPr".equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */()) && sprniga.spr_u2586__u2122_/* $VF was: spr▆™ */() == 15) {
            return portionformatex;
         }
      }

      return portionformatex;
   }

   @sprtea
   public static void spr_u2021__u25A5_/* $VF was: spr‡▥ */(sprylaa sprylaa, sprleaa sprleaa) throws Exception {
      sprjlaa a;
      String s = (a = sprylaa.spr_u2501__u25A6_/* $VF was: spr━▦ */()).spr_u25A0__u250E_/* $VF was: spr■┎ */();
      if ("http://schemas.openxmlformats.org/drawingml/2006/main".equals(s)) {
         PortionFormatEx ax;
         if (Float.isNaN(
               (ax = spr_u2595__u25A7_/* $VF was: spr▕▧ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.spr_u2586__u2542_/* $VF was: spr▆╂ */(), sprniga.class), false)).getFontHeight()
            )
            && sprylaa instanceof sprzgaa) {
            ax.setFontHeight(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprylaa, sprzgaa.class).spr_u2026_ * 20.0F);
         }

         sprleaa.spr_u222B__u25A8_/* $VF was: spr∫▨ */(ax);
         sprleaa.spr_u2553__u250E_/* $VF was: spr╓┎ */("Cambria Math");
         spridaa axx;
         if (sprleaa.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0
            && (axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprylaa.spr_u252D__u25A6_/* $VF was: spr┭▦ */(), spridaa.class))
                  .spr_u2508__u2122_/* $VF was: spr┈™ */()
                  .spr_u2593__u00AC_/* $VF was: spr▓¬ */()
               == 0) {
            axx.spr_u250E__u25D1_/* $VF was: spr┎◑ */(sprleaa);
            return;
         }
      } else {
         sprjlaa sprjlaax = a;

         while (sprjlaax.spr_u2327__u2542_/* $VF was: spr⌧╂ */("rPr")) {
            sprjlaax = a;
            spr_uFE34__u25A5_/* $VF was: spr︴▥ */(sprylaa, sprleaa);
         }
      }
   }

   @sprtea
   public static boolean spr_u2102__u25A7_/* $VF was: sprℂ▧ */(String s) {
      int i = 0;
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s) || s.length() <= 1) {
         return false;
      }

      if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(s, 1, sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z8\u001a"), 0, 3) == 0) {
         boolean flag = true;
         return true;
      }

      if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(s, 1, sprexo.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u000f\u000b"), 0, 3) == 0) {
         i = 1;
      }

      return i != 0;
   }

   @sprtea
   public static void spr_uFE34__u25A5_(com.spire.presentation.packages.sprylaa arg0, com.spire.presentation.packages.sprleaa arg1) throws java.lang.Exception {
      if (!(arg1 != null)) {
         return;
      }
      com.spire.presentation.packages.sprjlaa recoveredValue0 = ((com.spire.presentation.packages.sprylaa)(arg0)).spr_u2501__u25A6_();
      com.spire.presentation.packages.sprjlaa recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "\u0017`\nH\u0011U";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
      boolean recoveredValue5 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprhnaa.spr_u2557__u25A6_((com.spire.presentation.packages.sprjlaa)(recoveredValue1), (com.spire.presentation.packages.sprleaa)(arg1));
         return;
      }
      java.lang.String recoveredValue6 = "font";
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
      boolean recoveredValue8 = ((java.lang.String)(recoveredValue6)).equals((java.lang.Object)(recoveredValue7));
      if ((recoveredValue8 ? 1 : 0) == 0) {
         java.lang.String recoveredValue9 = "b";
         java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue11 = ((java.lang.String)(recoveredValue9)).equals((java.lang.Object)(recoveredValue10));
         if (!((recoveredValue11 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue12 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(60), (java.lang.Object)(recoveredValue12));
            return;
         }
         java.lang.String recoveredValue13 = "U\u0015D";
         java.lang.String recoveredValue14 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
         java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue16 = ((java.lang.String)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
         if (!((recoveredValue16 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue17 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(250), (java.lang.Object)(recoveredValue17));
            return;
         }
         java.lang.String recoveredValue18 = "i";
         java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue20 = ((java.lang.String)(recoveredValue18)).equals((java.lang.Object)(recoveredValue19));
         if (!((recoveredValue20 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue21 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(70), (java.lang.Object)(recoveredValue21));
            return;
         }
         java.lang.String recoveredValue22 = "O&U";
         java.lang.String recoveredValue23 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
         java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue25 = ((java.lang.String)(recoveredValue23)).equals((java.lang.Object)(recoveredValue24));
         if (!((recoveredValue25 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue26 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(260), (java.lang.Object)(recoveredValue26));
            return;
         }
         java.lang.String recoveredValue27 = "5V&D";
         java.lang.String recoveredValue28 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
         java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue30 = ((java.lang.String)(recoveredValue28)).equals((java.lang.Object)(recoveredValue29));
         if (!((recoveredValue30 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue31 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(120), (java.lang.Object)(recoveredValue31));
            return;
         }
         java.lang.String recoveredValue32 = "U\bG\tJ&G\u0015U";
         java.lang.String recoveredValue33 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
         java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue35 = ((java.lang.String)(recoveredValue33)).equals((java.lang.Object)(recoveredValue34));
         if (!((recoveredValue35 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue36 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(110), (java.lang.Object)(recoveredValue36));
            return;
         }
         java.lang.String recoveredValue37 = "strike";
         java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue39 = ((java.lang.String)(recoveredValue37)).equals((java.lang.Object)(recoveredValue38));
         if (!((recoveredValue39 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue40 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(80), (java.lang.Object)(recoveredValue40));
            return;
         }
         java.lang.String recoveredValue41 = "S%C$^=R";
         java.lang.String recoveredValue42 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
         java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue44 = ((java.lang.String)(recoveredValue42)).equals((java.lang.Object)(recoveredValue43));
         if (!((recoveredValue44 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue45 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(300), (java.lang.Object)(recoveredValue45));
            return;
         }
         java.lang.String recoveredValue46 = "outline";
         java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue48 = ((java.lang.String)(recoveredValue46)).equals((java.lang.Object)(recoveredValue47));
         if (!((recoveredValue48 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue49 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(90), (java.lang.Object)(recoveredValue49));
            return;
         }
         java.lang.String recoveredValue50 = "\u0000K\u0007I\u0016U";
         java.lang.String recoveredValue51 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
         java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue53 = ((java.lang.String)(recoveredValue51)).equals((java.lang.Object)(recoveredValue52));
         if (!((recoveredValue53 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue54 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(170), (java.lang.Object)(recoveredValue54));
            return;
         }
         java.lang.String recoveredValue55 = "^;G$^8C";
         java.lang.String recoveredValue56 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue55));
         java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue58 = ((java.lang.String)(recoveredValue56)).equals((java.lang.Object)(recoveredValue57));
         if (!((recoveredValue58 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue59 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(180), (java.lang.Object)(recoveredValue59));
            return;
         }
         java.lang.String recoveredValue60 = "noProof";
         java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue62 = ((java.lang.String)(recoveredValue60)).equals((java.lang.Object)(recoveredValue61));
         if (!((recoveredValue62 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue63 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(440), (java.lang.Object)(recoveredValue63));
            return;
         }
         java.lang.String recoveredValue64 = "\u0013G\u000bO\u0016N";
         java.lang.String recoveredValue65 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue64));
         java.lang.String recoveredValue66 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue67 = ((java.lang.String)(recoveredValue65)).equals((java.lang.Object)(recoveredValue66));
         if (!((recoveredValue67 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue68 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(130), (java.lang.Object)(recoveredValue68));
            return;
         }
         java.lang.String recoveredValue69 = "snapToGrid";
         java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue71 = ((java.lang.String)(recoveredValue69)).equals((java.lang.Object)(recoveredValue70));
         if (!((recoveredValue71 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue72 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(330), (java.lang.Object)(recoveredValue72));
            return;
         }
         java.lang.String recoveredValue73 = "@3U\u001e^2S3Y";
         java.lang.String recoveredValue74 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
         java.lang.String recoveredValue75 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue76 = ((java.lang.String)(recoveredValue74)).equals((java.lang.Object)(recoveredValue75));
         if (!((recoveredValue76 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprejaa recoveredValue77 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(132), (java.lang.Object)(recoveredValue77));
            return;
         }
         java.lang.String recoveredValue78 = "color";
         java.lang.String recoveredValue79 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue80 = ((java.lang.String)(recoveredValue78)).equals((java.lang.Object)(recoveredValue79));
         if (!((recoveredValue80 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprhnaa.spr_u00B6__u25A5_((com.spire.presentation.packages.sprjlaa)(recoveredValue1), (com.spire.presentation.packages.sprleaa)(arg1));
            return;
         }
         java.lang.String recoveredValue81 = "U\u0015G\u0006O\u000bA";
         java.lang.String recoveredValue82 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue81));
         java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
         boolean recoveredValue84 = ((java.lang.String)(recoveredValue82)).equals((java.lang.Object)(recoveredValue83));
         if ((recoveredValue84 ? 1 : 0) == 0) {
            java.lang.String recoveredValue85 = "w";
            java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
            boolean recoveredValue87 = ((java.lang.String)(recoveredValue85)).equals((java.lang.Object)(recoveredValue86));
            if ((recoveredValue87 ? 1 : 0) == 0) {
               java.lang.String recoveredValue88 = "kern";
               java.lang.String recoveredValue89 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue90 = ((java.lang.String)(recoveredValue88)).equals((java.lang.Object)(recoveredValue89));
               if (!((recoveredValue90 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue91 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                  double recoveredValue92 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2508__u25A6_((java.lang.String)(recoveredValue91), (int)(6));
                  float recoveredValue93 = (float)(recoveredValue92);
                  float recoveredValue94 = (recoveredValue93 / 2.0F);
                  java.lang.Float recoveredValue95 = java.lang.Float.valueOf((float)(recoveredValue94));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(220), (java.lang.Object)(recoveredValue95));
                  return;
               }
               java.lang.String recoveredValue96 = "position";
               java.lang.String recoveredValue97 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue98 = ((java.lang.String)(recoveredValue96)).equals((java.lang.Object)(recoveredValue97));
               if (!((recoveredValue98 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue99 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                  double recoveredValue100 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2508__u25A6_((java.lang.String)(recoveredValue99), (int)(6));
                  float recoveredValue101 = (float)(recoveredValue100);
                  float recoveredValue102 = (recoveredValue101 / 2.0F);
                  java.lang.Float recoveredValue103 = java.lang.Float.valueOf((float)(recoveredValue102));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(200), (java.lang.Object)(recoveredValue103));
                  return;
               }
               java.lang.String recoveredValue104 = "sz";
               java.lang.String recoveredValue105 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue106 = ((java.lang.String)(recoveredValue104)).equals((java.lang.Object)(recoveredValue105));
               if (!((recoveredValue106 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue107 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                  double recoveredValue108 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2508__u25A6_((java.lang.String)(recoveredValue107), (int)(6));
                  float recoveredValue109 = (float)(recoveredValue108);
                  float recoveredValue110 = (recoveredValue109 / 2.0F);
                  java.lang.Float recoveredValue111 = java.lang.Float.valueOf((float)(recoveredValue110));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(190), (java.lang.Object)(recoveredValue111));
                  return;
               }
               java.lang.String recoveredValue112 = "%M\u0015D";
               java.lang.String recoveredValue113 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue112));
               java.lang.String recoveredValue114 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue115 = ((java.lang.String)(recoveredValue113)).equals((java.lang.Object)(recoveredValue114));
               if (!((recoveredValue115 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue116 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                  double recoveredValue117 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2508__u25A6_((java.lang.String)(recoveredValue116), (int)(6));
                  float recoveredValue118 = (float)(recoveredValue117);
                  float recoveredValue119 = (recoveredValue118 / 2.0F);
                  java.lang.Float recoveredValue120 = java.lang.Float.valueOf((float)(recoveredValue119));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(350), (java.lang.Object)(recoveredValue120));
                  return;
               }
               java.lang.String recoveredValue121 = "highlight";
               java.lang.String recoveredValue122 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue123 = ((java.lang.String)(recoveredValue121)).equals((java.lang.Object)(recoveredValue122));
               if (!((recoveredValue123 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue124 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                  com.spire.presentation.packages.sprmqja recoveredValue125 = com.spire.presentation.packages.sprwiaa.spr_u2540__u25A6_((java.lang.String)(recoveredValue124));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(20), (java.lang.Object)(recoveredValue125));
                  return;
               }
               java.lang.String recoveredValue126 = "u";
               java.lang.String recoveredValue127 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue128 = ((java.lang.String)(recoveredValue126)).equals((java.lang.Object)(recoveredValue127));
               if (!((recoveredValue128 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprhnaa.spr_u3180__u25A6_((com.spire.presentation.packages.sprjlaa)(recoveredValue1), (com.spire.presentation.packages.sprleaa)(arg1));
                  return;
               }
               java.lang.String recoveredValue129 = "effect";
               java.lang.String recoveredValue130 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue131 = ((java.lang.String)(recoveredValue129)).equals((java.lang.Object)(recoveredValue130));
               if (!((recoveredValue131 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue132 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                  int recoveredValue133 = com.spire.presentation.packages.sprwiaa.spr_u232C__u25A6_((java.lang.String)(recoveredValue132));
                  java.lang.Integer recoveredValue134 = java.lang.Integer.valueOf((int)(recoveredValue133));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(310), (java.lang.Object)(recoveredValue134));
                  return;
               }
               java.lang.String recoveredValue135 = "@\fR1C\u001dR";
               java.lang.String recoveredValue136 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
               java.lang.String recoveredValue137 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue138 = ((java.lang.String)(recoveredValue136)).equals((java.lang.Object)(recoveredValue137));
               if ((recoveredValue138 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue139 = "vertAlign";
                  java.lang.String recoveredValue140 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue141 = ((java.lang.String)(recoveredValue139)).equals((java.lang.Object)(recoveredValue140));
                  if (!((recoveredValue141 ? 1 : 0) == 0)) {
                     java.lang.String recoveredValue142 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                     int recoveredValue143 = com.spire.presentation.packages.sprwiaa.spr_u2019__u25A5_((java.lang.String)(recoveredValue142));
                     java.lang.Integer recoveredValue144 = java.lang.Integer.valueOf((int)(recoveredValue143));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(210), (java.lang.Object)(recoveredValue144));
                     return;
                  }
                  java.lang.String recoveredValue145 = "rtl";
                  java.lang.String recoveredValue146 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue147 = ((java.lang.String)(recoveredValue145)).equals((java.lang.Object)(recoveredValue146));
                  if (!((recoveredValue147 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprejaa recoveredValue148 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(265), (java.lang.Object)(recoveredValue148));
                     return;
                  }
                  java.lang.String recoveredValue149 = "cs";
                  java.lang.String recoveredValue150 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue151 = ((java.lang.String)(recoveredValue149)).equals((java.lang.Object)(recoveredValue150));
                  if (!((recoveredValue151 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprejaa recoveredValue152 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(268), (java.lang.Object)(recoveredValue152));
                     return;
                  }
                  java.lang.String recoveredValue153 = "3Z";
                  java.lang.String recoveredValue154 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue153));
                  java.lang.String recoveredValue155 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue156 = ((java.lang.String)(recoveredValue154)).equals((java.lang.Object)(recoveredValue155));
                  if (!((recoveredValue156 ? 1 : 0) == 0)) {
                     java.lang.String recoveredValue157 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                     int recoveredValue158 = com.spire.presentation.packages.sprwiaa.spr_u2582__u25A6_((java.lang.String)(recoveredValue157));
                     java.lang.Integer recoveredValue159 = java.lang.Integer.valueOf((int)(recoveredValue158));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(770), (java.lang.Object)(recoveredValue159));
                     return;
                  }
                  java.lang.String recoveredValue160 = "lang";
                  java.lang.String recoveredValue161 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue162 = ((java.lang.String)(recoveredValue160)).equals((java.lang.Object)(recoveredValue161));
                  if (!((recoveredValue162 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprhnaa.spr_u258C__u25A6_((com.spire.presentation.packages.sprjlaa)(recoveredValue1), (com.spire.presentation.packages.sprleaa)(arg1));
                     return;
                  }
                  java.lang.String recoveredValue163 = "\u0016V\u0000E3G\u000bO\u0016N";
                  java.lang.String recoveredValue164 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue163));
                  java.lang.String recoveredValue165 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue166 = ((java.lang.String)(recoveredValue164)).equals((java.lang.Object)(recoveredValue165));
                  if (!((recoveredValue166 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprejaa recoveredValue167 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u224B__u25A7_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(10), (java.lang.Object)(recoveredValue167));
                     return;
                  }
                  java.lang.String recoveredValue168 = "[?C";
                  java.lang.String recoveredValue169 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue168));
                  java.lang.String recoveredValue170 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue171 = ((java.lang.String)(recoveredValue169)).equals((java.lang.Object)(recoveredValue170));
                  if (!((recoveredValue171 ? 1 : 0) == 0)) {
                     boolean recoveredValue172 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u233E__u25A6_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2556__u25A9_((boolean)(recoveredValue172));
                     return;
                  }
                  java.lang.String recoveredValue173 = "H\nT";
                  java.lang.String recoveredValue174 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue173));
                  java.lang.String recoveredValue175 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue176 = ((java.lang.String)(recoveredValue174)).equals((java.lang.Object)(recoveredValue175));
                  if (!((recoveredValue176 ? 1 : 0) == 0)) {
                     boolean recoveredValue177 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u233E__u25A6_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2518__u25A9_((boolean)(recoveredValue177));
                     return;
                  }
                  java.lang.String recoveredValue178 = "D5E";
                  java.lang.String recoveredValue179 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue178));
                  java.lang.String recoveredValue180 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue181 = ((java.lang.String)(recoveredValue179)).equals((java.lang.Object)(recoveredValue180));
                  if (!((recoveredValue181 ? 1 : 0) == 0)) {
                     java.lang.String recoveredValue182 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                     int recoveredValue183 = com.spire.presentation.packages.sprvjaa.spr_u2579__u25A6_((java.lang.String)(recoveredValue182));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25A9_((int)(recoveredValue183));
                     return;
                  }
                  java.lang.String recoveredValue184 = "U\u0011_";
                  java.lang.String recoveredValue185 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue184));
                  java.lang.String recoveredValue186 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue187 = ((java.lang.String)(recoveredValue185)).equals((java.lang.Object)(recoveredValue186));
                  if (!((recoveredValue187 ? 1 : 0) == 0)) {
                     java.lang.String recoveredValue188 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                     int recoveredValue189 = com.spire.presentation.packages.sprvjaa.spr_u250B__u25A6_((java.lang.String)(recoveredValue188));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2524__u25A9_((int)(recoveredValue189));
                     return;
                  }
                  java.lang.String recoveredValue190 = "brk";
                  java.lang.String recoveredValue191 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue192 = ((java.lang.String)(recoveredValue190)).equals((java.lang.Object)(recoveredValue191));
                  if (!((recoveredValue192 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprilaa recoveredValue193 = com.spire.presentation.packages.sprdkaa.spr_u2476__u25A6_((com.spire.presentation.packages.sprjlaa)(recoveredValue1));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2544__u25A9_((com.spire.presentation.packages.sprilaa)(recoveredValue193));
                     return;
                  }
                  java.lang.String recoveredValue194 = "V:Y";
                  java.lang.String recoveredValue195 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue194));
                  java.lang.String recoveredValue196 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue197 = ((java.lang.String)(recoveredValue195)).equals((java.lang.Object)(recoveredValue196));
                  if (!((recoveredValue197 ? 1 : 0) == 0)) {
                     boolean recoveredValue198 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u233E__u25A6_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u222D__u25A9_((boolean)(recoveredValue198));
                     return;
                  }
                  java.lang.String recoveredValue199 = "I(G\u0011N";
                  java.lang.String recoveredValue200 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue199));
                  java.lang.String recoveredValue201 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue202 = ((java.lang.String)(recoveredValue200)).equals((java.lang.Object)(recoveredValue201));
                  if (!((recoveredValue202 ? 1 : 0) == 0)) {
                     boolean recoveredValue203 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u233E__u25A6_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u25A4__u25A9_((boolean)(recoveredValue203));
                     return;
                  }
                  java.lang.String recoveredValue204 = "C3O\"x#C:^8R";
                  java.lang.String recoveredValue205 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue204));
                  java.lang.String recoveredValue206 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue207 = ((java.lang.String)(recoveredValue205)).equals((java.lang.Object)(recoveredValue206));
                  if (!((recoveredValue207 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprhnaa.spr_u2539__u25A6_((com.spire.presentation.packages.sprjlaa)(recoveredValue1), (com.spire.presentation.packages.sprleaa)(arg1));
                     ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2528__u2542_((boolean)(((1 & 1) != 0)));
                     return;
                  }
                  java.lang.String recoveredValue208 = "\u0011C\u001dR#O\tJ";
                  java.lang.String recoveredValue209 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue208));
                  java.lang.String recoveredValue210 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue211 = ((java.lang.String)(recoveredValue209)).equals((java.lang.Object)(recoveredValue210));
                  if (!((recoveredValue211 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprhnaa.spr_u2539__u25A6_((com.spire.presentation.packages.sprjlaa)(recoveredValue1), (com.spire.presentation.packages.sprleaa)(arg1));
                     ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2528__u2542_((boolean)(((1 & 1) != 0)));
                     return;
                  }
                  java.lang.String recoveredValue212 = "Choice";
                  java.lang.String recoveredValue213 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue214 = ((java.lang.String)(recoveredValue212)).equals((java.lang.Object)(recoveredValue213));
                  if (!((recoveredValue214 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprhnaa.spr_u250E__u25A6_((com.spire.presentation.packages.sprjlaa)(recoveredValue1), (com.spire.presentation.packages.sprleaa)(arg1));
                     return;
                  }
                  ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u252F__u2542_();
                  return;
               } else {
                  java.lang.String recoveredValue215 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
                  java.lang.String recoveredValue216 = recoveredValue215;
                  boolean recoveredValue217 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue215));
                  if (!((recoveredValue217 ? 1 : 0) != 0)) {
                     double recoveredValue218 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2508__u25A6_((java.lang.String)(recoveredValue216), (int)(7));
                     float recoveredValue219 = (float)(recoveredValue218);
                     float recoveredValue220 = (recoveredValue219 / 20.0F);
                     java.lang.Float recoveredValue221 = java.lang.Float.valueOf((float)(recoveredValue220));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(810), (java.lang.Object)(recoveredValue221));
                     return;
                  }
                  return;
               }
            } else {
               long recoveredValue222 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u232B__u25A6_();
               long recoveredValue223 = recoveredValue222;
               int recoveredValue224 = (recoveredValue222 > 1L ? 1 : recoveredValue222 == 1L ? 0 : -1);
               if (recoveredValue224 < 0) {
                  return;
               } else {
                  int recoveredValue225 = (recoveredValue223 > 600L ? 1 : recoveredValue223 == 600L ? 0 : -1);
                  if (!(recoveredValue225 > 0)) {
                     int recoveredValue226 = (int)(recoveredValue223);
                     short recoveredValue227 = (short)(recoveredValue226);
                     java.lang.Short recoveredValue228 = java.lang.Short.valueOf((short)(recoveredValue227));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(290), (java.lang.Object)(recoveredValue228));
                     return;
                  }
                  return;
               }
            }
         } else {
            java.lang.String recoveredValue229 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
            java.lang.String recoveredValue230 = recoveredValue229;
            boolean recoveredValue231 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue229));
            if (!((recoveredValue231 ? 1 : 0) != 0)) {
               double recoveredValue232 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2508__u25A6_((java.lang.String)(recoveredValue230), (int)(7));
               float recoveredValue233 = (float)(recoveredValue232);
               float recoveredValue234 = (recoveredValue233 / 20.0F);
               java.lang.Float recoveredValue235 = java.lang.Float.valueOf((float)(recoveredValue234));
               ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(150), (java.lang.Object)(recoveredValue235));
               return;
            }
            return;
         }
      } else {
         boolean recoveredValue236 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u252B__u2529_((int)(230));
         if (!((recoveredValue236 ? 1 : 0) != 0)) {
            java.lang.String recoveredValue237 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A2__u25A6_();
            ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(230), (java.lang.String)(recoveredValue237));
            return;
         }
         return;
      }
   }

   private static void spr_u2539__u25A6_(com.spire.presentation.packages.sprjlaa arg0, com.spire.presentation.packages.sprleaa arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprvrx recoveredValue0 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2525__u25D1_();
      com.spire.presentation.packages.sprpdja recoveredValue1 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2525__u2542_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).add((java.lang.Object)(recoveredValue1));
      return;
   }

   private static void spr_u00B6__u25A5_(com.spire.presentation.packages.sprjlaa arg0, com.spire.presentation.packages.sprleaa arg1) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.lang.Object recoveredValue2 = null;
      java.lang.Object recoveredValue3 = null;
      java.lang.String recoveredValue4 = (java.lang.String)((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue5 = (java.lang.String)((java.lang.String)(recoveredValue1));
      java.lang.String recoveredValue6 = (java.lang.String)((java.lang.String)(recoveredValue2));
      looprecoveredValue7: while (true) {
         java.lang.String recoveredValue8 = (java.lang.String)(recoveredValue4);
         java.lang.String recoveredValue9 = (java.lang.String)(recoveredValue5);
         java.lang.String recoveredValue10 = (java.lang.String)(recoveredValue6);
         java.lang.String recoveredValue11 = (java.lang.String)((java.lang.String)(recoveredValue3));
         com.spire.presentation.packages.sprjlaa recoveredValue12 = (com.spire.presentation.packages.sprjlaa)(arg0);
         looprecoveredValue13: while (true) {
            boolean recoveredValue14 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue12)).spr_u252D__u2542_();
            if ((recoveredValue14 ? 1 : 0) == 0) {
               boolean recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue9));
               if (!((recoveredValue15 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.spralaa recoveredValue16 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                  ((com.spire.presentation.packages.spralaa)(recoveredValue16)).spr_u2506__u25A8_((java.lang.String)(recoveredValue9));
                  boolean recoveredValue17 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue10));
                  if ((recoveredValue17 ? 1 : 0) != 0) {
                     boolean recoveredValue18 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue11));
                     if ((recoveredValue18 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.spralaa recoveredValue19 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                        com.spire.presentation.packages.sprmqja recoveredValue20 = ((com.spire.presentation.packages.spralaa)(recoveredValue19)).spr_u2026__u25A8_();
                        com.spire.presentation.packages.sprmqja recoveredValue21 = recoveredValue20;
                        boolean recoveredValue22 = ((com.spire.presentation.packages.sprmqja)(recoveredValue20)).spr_u250A__u2013_();
                        if ((recoveredValue22 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue21));
                           return;
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue23 = com.spire.presentation.packages.sprriaa.spr_u2516__u25A6_((java.lang.String)(recoveredValue8));
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue23));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spralaa recoveredValue24 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                        ((com.spire.presentation.packages.spralaa)(recoveredValue24)).spr_u2514__u25A9_((java.lang.String)(recoveredValue11));
                        com.spire.presentation.packages.spralaa recoveredValue25 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                        com.spire.presentation.packages.sprmqja recoveredValue26 = ((com.spire.presentation.packages.spralaa)(recoveredValue25)).spr_u2026__u25A8_();
                        com.spire.presentation.packages.sprmqja recoveredValue27 = recoveredValue26;
                        boolean recoveredValue28 = ((com.spire.presentation.packages.sprmqja)(recoveredValue26)).spr_u250A__u2013_();
                        if ((recoveredValue28 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue27));
                           return;
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue29 = com.spire.presentation.packages.sprriaa.spr_u2516__u25A6_((java.lang.String)(recoveredValue8));
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue29));
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spralaa recoveredValue30 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                     ((com.spire.presentation.packages.spralaa)(recoveredValue30)).spr_u2446__u25A9_((java.lang.String)(recoveredValue10));
                     boolean recoveredValue31 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue11));
                     if ((recoveredValue31 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.spralaa recoveredValue32 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                        com.spire.presentation.packages.sprmqja recoveredValue33 = ((com.spire.presentation.packages.spralaa)(recoveredValue32)).spr_u2026__u25A8_();
                        com.spire.presentation.packages.sprmqja recoveredValue34 = recoveredValue33;
                        boolean recoveredValue35 = ((com.spire.presentation.packages.sprmqja)(recoveredValue33)).spr_u250A__u2013_();
                        if ((recoveredValue35 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue34));
                           return;
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue36 = com.spire.presentation.packages.sprriaa.spr_u2516__u25A6_((java.lang.String)(recoveredValue8));
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue36));
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spralaa recoveredValue37 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                        ((com.spire.presentation.packages.spralaa)(recoveredValue37)).spr_u2514__u25A9_((java.lang.String)(recoveredValue11));
                        com.spire.presentation.packages.spralaa recoveredValue38 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2339__u25A9_();
                        com.spire.presentation.packages.sprmqja recoveredValue39 = ((com.spire.presentation.packages.spralaa)(recoveredValue38)).spr_u2026__u25A8_();
                        com.spire.presentation.packages.sprmqja recoveredValue40 = recoveredValue39;
                        boolean recoveredValue41 = ((com.spire.presentation.packages.sprmqja)(recoveredValue39)).spr_u250A__u2013_();
                        if ((recoveredValue41 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue40));
                           return;
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue42 = com.spire.presentation.packages.sprriaa.spr_u2516__u25A6_((java.lang.String)(recoveredValue8));
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue42));
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue8 == null) {
                  return;
               } else {
                  java.lang.String recoveredValue43 = "auto";
                  boolean recoveredValue44 = ((java.lang.String)(recoveredValue43)).equals((java.lang.Object)(recoveredValue8));
                  if ((recoveredValue44 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprmqja recoveredValue45 = com.spire.presentation.packages.sprriaa.spr_u2516__u25A6_((java.lang.String)(recoveredValue8));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue45));
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u251C__u25A9_((boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprmqja recoveredValue46 = com.spire.presentation.packages.sprriaa.spr_u2516__u25A6_((java.lang.String)(recoveredValue8));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u2580__u2591_((com.spire.presentation.packages.sprmqja)(recoveredValue46));
                     return;
                  }
               }
            } else {
               java.lang.String recoveredValue47 = "val";
               java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
               boolean recoveredValue49 = ((java.lang.String)(recoveredValue47)).equals((java.lang.Object)(recoveredValue48));
               if ((recoveredValue49 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue50 = "\u0011N\u0000K\u0000e\nJ\nT";
                  java.lang.String recoveredValue51 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
                  java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                  boolean recoveredValue53 = ((java.lang.String)(recoveredValue51)).equals((java.lang.Object)(recoveredValue52));
                  if ((recoveredValue53 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue54 = "\"_3Z3d>V2R";
                     java.lang.String recoveredValue55 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
                     java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue57 = ((java.lang.String)(recoveredValue55)).equals((java.lang.Object)(recoveredValue56));
                     if ((recoveredValue57 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue58 = "R\rC\bC1O\u000bR";
                        java.lang.String recoveredValue59 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue58));
                        java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue61 = ((java.lang.String)(recoveredValue59)).equals((java.lang.Object)(recoveredValue60));
                        if ((recoveredValue61 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue62 = (java.lang.String)(recoveredValue8);
                           java.lang.String recoveredValue63 = (java.lang.String)(recoveredValue9);
                           java.lang.String recoveredValue64 = (java.lang.String)(recoveredValue10);
                           recoveredValue4 = recoveredValue62;
                           recoveredValue5 = recoveredValue63;
                           recoveredValue6 = recoveredValue64;
                           continue looprecoveredValue7;
                        } else {
                           java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                           java.lang.String recoveredValue66 = recoveredValue65;
                           java.lang.String recoveredValue67 = (java.lang.String)(recoveredValue8);
                           java.lang.String recoveredValue68 = (java.lang.String)(recoveredValue9);
                           java.lang.String recoveredValue69 = (java.lang.String)(recoveredValue10);
                           java.lang.String recoveredValue70 = (java.lang.String)(recoveredValue66);
                           com.spire.presentation.packages.sprjlaa recoveredValue71 = (com.spire.presentation.packages.sprjlaa)(arg0);
                           recoveredValue8 = recoveredValue67;
                           recoveredValue9 = recoveredValue68;
                           recoveredValue10 = recoveredValue69;
                           recoveredValue11 = recoveredValue70;
                           recoveredValue12 = recoveredValue71;
                           continue looprecoveredValue13;
                        }
                     } else {
                        java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                        java.lang.String recoveredValue73 = recoveredValue72;
                        java.lang.String recoveredValue74 = (java.lang.String)(recoveredValue8);
                        java.lang.String recoveredValue75 = (java.lang.String)(recoveredValue9);
                        java.lang.String recoveredValue76 = (java.lang.String)(recoveredValue73);
                        java.lang.String recoveredValue77 = (java.lang.String)(recoveredValue11);
                        com.spire.presentation.packages.sprjlaa recoveredValue78 = (com.spire.presentation.packages.sprjlaa)(arg0);
                        recoveredValue8 = recoveredValue74;
                        recoveredValue9 = recoveredValue75;
                        recoveredValue10 = recoveredValue76;
                        recoveredValue11 = recoveredValue77;
                        recoveredValue12 = recoveredValue78;
                        continue looprecoveredValue13;
                     }
                  } else {
                     java.lang.String recoveredValue79 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                     java.lang.String recoveredValue80 = recoveredValue79;
                     java.lang.String recoveredValue81 = (java.lang.String)(recoveredValue8);
                     java.lang.String recoveredValue82 = (java.lang.String)(recoveredValue80);
                     java.lang.String recoveredValue83 = (java.lang.String)(recoveredValue10);
                     java.lang.String recoveredValue84 = (java.lang.String)(recoveredValue11);
                     com.spire.presentation.packages.sprjlaa recoveredValue85 = (com.spire.presentation.packages.sprjlaa)(arg0);
                     recoveredValue8 = recoveredValue81;
                     recoveredValue9 = recoveredValue82;
                     recoveredValue10 = recoveredValue83;
                     recoveredValue11 = recoveredValue84;
                     recoveredValue12 = recoveredValue85;
                     continue looprecoveredValue13;
                  }
               } else {
                  java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                  java.lang.String recoveredValue87 = recoveredValue86;
                  java.lang.String recoveredValue88 = (java.lang.String)(recoveredValue87);
                  java.lang.String recoveredValue89 = (java.lang.String)(recoveredValue9);
                  java.lang.String recoveredValue90 = (java.lang.String)(recoveredValue10);
                  java.lang.String recoveredValue91 = (java.lang.String)(recoveredValue11);
                  com.spire.presentation.packages.sprjlaa recoveredValue92 = (com.spire.presentation.packages.sprjlaa)(arg0);
                  recoveredValue8 = recoveredValue88;
                  recoveredValue9 = recoveredValue89;
                  recoveredValue10 = recoveredValue90;
                  recoveredValue11 = recoveredValue91;
                  recoveredValue12 = recoveredValue92;
                  continue looprecoveredValue13;
               }
            }
         }
      }
   }

   private static void spr_u250E__u25A6_(com.spire.presentation.packages.sprjlaa arg0, com.spire.presentation.packages.sprleaa arg1) {
      looprecoveredValue0: while (true) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u252D__u2542_();
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.String recoveredValue2 = "Requires";
            java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
            boolean recoveredValue4 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue3));
            if ((recoveredValue4 ? 1 : 0) == 0) {
               continue looprecoveredValue0;
            } else {
               java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
               java.lang.String recoveredValue6 = "@g\u0001%R";
               java.lang.String recoveredValue7 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
               boolean recoveredValue8 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue7));
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  continue looprecoveredValue0;
               } else {
                  java.lang.Boolean recoveredValue9 = java.lang.Boolean.valueOf((boolean)(((1 & 1) != 0)));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(820), (java.lang.Object)(recoveredValue9));
                  continue looprecoveredValue0;
               }
            }
         }
      }
   }

   private static void spr_u258C__u25A6_(com.spire.presentation.packages.sprjlaa arg0, com.spire.presentation.packages.sprleaa arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      looprecoveredValue2: while (true) {
         int recoveredValue3 = (int)(recoveredValue1);
         com.spire.presentation.packages.sprjlaa recoveredValue4 = (com.spire.presentation.packages.sprjlaa)(arg0);
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue4)).spr_u252D__u2542_();
            if ((recoveredValue6 ? 1 : 0) == 0) {
               if (recoveredValue3 != 0) {
                  return;
               } else {
                  java.lang.Short recoveredValue7 = java.lang.Short.valueOf((short)((short)(0)));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(380), (java.lang.Object)(recoveredValue7));
                  return;
               }
            } else {
               java.lang.String recoveredValue8 = "val";
               java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
               boolean recoveredValue10 = ((java.lang.String)(recoveredValue8)).equals((java.lang.Object)(recoveredValue9));
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue11 = "\u0000G\u0016R$U\fG";
                  java.lang.String recoveredValue12 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
                  java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                  boolean recoveredValue14 = ((java.lang.String)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
                  if ((recoveredValue14 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue15 = "4^2^";
                     java.lang.String recoveredValue16 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
                     java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue18 = ((java.lang.String)(recoveredValue16)).equals((java.lang.Object)(recoveredValue17));
                     if ((recoveredValue18 ? 1 : 0) == 0) {
                        int recoveredValue19 = (int)(recoveredValue3);
                        recoveredValue1 = recoveredValue19;
                        continue looprecoveredValue2;
                     } else {
                        java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                        int recoveredValue21 = com.spire.presentation.packages.sprwiaa.spr_u2553__u25A6_((java.lang.String)(recoveredValue20), (boolean)(((1 & 1) != 0)));
                        short recoveredValue22 = (short)(recoveredValue21);
                        java.lang.Short recoveredValue23 = java.lang.Short.valueOf((short)(recoveredValue22));
                        ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(340), (java.lang.Object)(recoveredValue23));
                        int recoveredValue24 = 1;
                        int recoveredValue25 = (int)(recoveredValue24);
                        com.spire.presentation.packages.sprjlaa recoveredValue26 = (com.spire.presentation.packages.sprjlaa)(arg0);
                        recoveredValue3 = recoveredValue25;
                        recoveredValue4 = recoveredValue26;
                        continue looprecoveredValue5;
                     }
                  } else {
                     java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                     int recoveredValue28 = com.spire.presentation.packages.sprwiaa.spr_u2553__u25A6_((java.lang.String)(recoveredValue27), (boolean)(((1 & 1) != 0)));
                     short recoveredValue29 = (short)(recoveredValue28);
                     java.lang.Short recoveredValue30 = java.lang.Short.valueOf((short)(recoveredValue29));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(390), (java.lang.Object)(recoveredValue30));
                     int recoveredValue31 = 1;
                     int recoveredValue32 = (int)(recoveredValue31);
                     com.spire.presentation.packages.sprjlaa recoveredValue33 = (com.spire.presentation.packages.sprjlaa)(arg0);
                     recoveredValue3 = recoveredValue32;
                     recoveredValue4 = recoveredValue33;
                     continue looprecoveredValue5;
                  }
               } else {
                  java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                  int recoveredValue35 = com.spire.presentation.packages.sprwiaa.spr_u2553__u25A6_((java.lang.String)(recoveredValue34), (boolean)(((1 & 1) != 0)));
                  short recoveredValue36 = (short)(recoveredValue35);
                  java.lang.Short recoveredValue37 = java.lang.Short.valueOf((short)(recoveredValue36));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(380), (java.lang.Object)(recoveredValue37));
                  int recoveredValue38 = 1;
                  int recoveredValue39 = (int)(recoveredValue38);
                  com.spire.presentation.packages.sprjlaa recoveredValue40 = (com.spire.presentation.packages.sprjlaa)(arg0);
                  recoveredValue3 = recoveredValue39;
                  recoveredValue4 = recoveredValue40;
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }

   private static void spr_u3180__u25A6_(com.spire.presentation.packages.sprjlaa arg0, com.spire.presentation.packages.sprleaa arg1) {
      looprecoveredValue0: while (true) {
         com.spire.presentation.packages.sprjlaa recoveredValue1 = (com.spire.presentation.packages.sprjlaa)(arg0);
         looprecoveredValue2: while (true) {
            boolean recoveredValue3 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u252D__u2542_();
            if ((recoveredValue3 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.String recoveredValue4 = "val";
               java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
               boolean recoveredValue6 = ((java.lang.String)(recoveredValue4)).equals((java.lang.Object)(recoveredValue5));
               if ((recoveredValue6 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue7 = "color";
                  java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                  boolean recoveredValue9 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
                  if ((recoveredValue9 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue10 = "\"_3Z3t9[9E";
                     java.lang.String recoveredValue11 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
                     java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue13 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue12));
                     if ((recoveredValue13 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue14 = "\u0011N\u0000K\u0000u\rG\u0001C";
                        java.lang.String recoveredValue15 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
                        java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue17 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue16));
                        if ((recoveredValue17 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue18 = "C>R;R\u0002^8C";
                           java.lang.String recoveredValue19 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
                           java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                           boolean recoveredValue21 = ((java.lang.String)(recoveredValue19)).equals((java.lang.Object)(recoveredValue20));
                           if ((recoveredValue21 ? 1 : 0) == 0) {
                              continue looprecoveredValue0;
                           } else {
                              java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                              ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(523), (java.lang.Object)(recoveredValue22));
                              com.spire.presentation.packages.sprjlaa recoveredValue23 = (com.spire.presentation.packages.sprjlaa)(arg0);
                              recoveredValue1 = recoveredValue23;
                              continue looprecoveredValue2;
                           }
                        } else {
                           java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(522), (java.lang.Object)(recoveredValue24));
                           com.spire.presentation.packages.sprjlaa recoveredValue25 = (com.spire.presentation.packages.sprjlaa)(arg0);
                           recoveredValue1 = recoveredValue25;
                           continue looprecoveredValue2;
                        }
                     } else {
                        java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                        ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(521), (java.lang.Object)(recoveredValue26));
                        com.spire.presentation.packages.sprjlaa recoveredValue27 = (com.spire.presentation.packages.sprjlaa)(arg0);
                        recoveredValue1 = recoveredValue27;
                        continue looprecoveredValue2;
                     }
                  } else {
                     java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                     com.spire.presentation.packages.sprmqja recoveredValue29 = com.spire.presentation.packages.sprriaa.spr_u2516__u25A6_((java.lang.String)(recoveredValue28));
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(450), (java.lang.Object)(recoveredValue29));
                     com.spire.presentation.packages.sprjlaa recoveredValue30 = (com.spire.presentation.packages.sprjlaa)(arg0);
                     recoveredValue1 = recoveredValue30;
                     continue looprecoveredValue2;
                  }
               } else {
                  java.lang.String recoveredValue31 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                  int recoveredValue32 = com.spire.presentation.packages.sprwiaa.spr_u2502__u25A6_((java.lang.String)(recoveredValue31));
                  java.lang.Integer recoveredValue33 = java.lang.Integer.valueOf((int)(recoveredValue32));
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(140), (java.lang.Object)(recoveredValue33));
                  com.spire.presentation.packages.sprjlaa recoveredValue34 = (com.spire.presentation.packages.sprjlaa)(arg0);
                  recoveredValue1 = recoveredValue34;
                  continue looprecoveredValue2;
               }
            }
         }
      }
   }

   private static com.spire.presentation.drawing.ColorFormat spr_u25A6__u25A6_(com.spire.presentation.packages.sprniga arg0) throws java.lang.Exception {
      com.spire.presentation.drawing.ColorFormat recoveredValue1 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(null));
      com.spire.presentation.drawing.ColorFormat recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u00A7_();
      java.lang.Object recoveredValue4 = null;
      java.lang.String recoveredValue5 = (java.lang.String)((java.lang.String)(recoveredValue4));
      com.spire.presentation.packages.sprniga recoveredValue6 = (com.spire.presentation.packages.sprniga)(arg0);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = com.spire.presentation.packages.sprhnaa.spr_u2542__u25A6_((com.spire.presentation.packages.sprniga)(recoveredValue6));
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return (com.spire.presentation.drawing.ColorFormat)(recoveredValue2);
         } else {
            java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
            boolean recoveredValue10 = ((java.lang.String)(recoveredValue9)).equals((java.lang.Object)(recoveredValue5));
            if (!((recoveredValue10 ? 1 : 0) == 0)) {
               return (com.spire.presentation.drawing.ColorFormat)(recoveredValue2);
            }
            java.lang.String recoveredValue11 = "srgbClr";
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
            boolean recoveredValue13 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue12));
            joinrecoveredValue14: {
      if ((recoveredValue13 ? 1 : 0) == 0) {
               java.lang.String recoveredValue15 = "scrgbClr";
               java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
               boolean recoveredValue17 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue16));
               if ((recoveredValue17 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue18 = "schemeClr";
                  java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
                  boolean recoveredValue20 = ((java.lang.String)(recoveredValue18)).equals((java.lang.Object)(recoveredValue19));
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue21 = "sysClr";
                     java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue23 = ((java.lang.String)(recoveredValue21)).equals((java.lang.Object)(recoveredValue22));
                     if ((recoveredValue23 ? 1 : 0) == 0) {
                        ((com.spire.presentation.packages.sprniga)(arg0)).spr_u252D__u203C__uFEFF__u2014_();
                        
                        break joinrecoveredValue14;
                     } else {
                        java.lang.String recoveredValue25 = "val";
                        java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue25));
                        java.lang.String recoveredValue27 = recoveredValue26;
                        java.lang.String recoveredValue28 = "lastClr";
                        java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue28));
                        java.lang.String recoveredValue30 = recoveredValue29;
                        java.lang.String recoveredValue49;
                        java.lang.String recoveredValue50;
                        joinrecoveredValue31: {
                  if (recoveredValue29 != null) {
                           recoveredValue49 = (java.lang.String)(recoveredValue30);
                  recoveredValue50 = (java.lang.String)(recoveredValue30);
                           break joinrecoveredValue31;
                        } else {
                           java.lang.String recoveredValue33 = "window";
                           boolean recoveredValue34 = ((java.lang.String)(recoveredValue27)).equals((java.lang.Object)(recoveredValue33));
                           if ((recoveredValue34 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue35 = "windowText";
                              boolean recoveredValue36 = ((java.lang.String)(recoveredValue27)).equals((java.lang.Object)(recoveredValue35));
                              java.lang.String recoveredValue43;
                              joinrecoveredValue37: {
                        if ((recoveredValue36 ? 1 : 0) == 0) {
                                 recoveredValue43 = (java.lang.String)(recoveredValue30);
                                 break joinrecoveredValue37;
                              } else {
                                 java.lang.String recoveredValue39 = "f\u0007f\u0007f\u0007";
                                 java.lang.String recoveredValue40 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue39));
                                 java.lang.String recoveredValue41 = recoveredValue40;
                                 recoveredValue43 = (java.lang.String)(recoveredValue41);
                                 break joinrecoveredValue37;
                              }
                              }
                              recoveredValue49 = (java.lang.String)(recoveredValue43);
                  recoveredValue50 = (java.lang.String)(recoveredValue43);
                              break joinrecoveredValue31;
                           } else {
                              java.lang.String recoveredValue45 = "\u0003@\u0003@\u0003@";
                              java.lang.String recoveredValue46 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
                              java.lang.String recoveredValue47 = recoveredValue46;
                              recoveredValue49 = (java.lang.String)(recoveredValue47);
                  recoveredValue50 = (java.lang.String)(recoveredValue46);
                              break joinrecoveredValue31;
                           }
                        }
                        }
                        joinrecoveredValue51: {
                  if (recoveredValue50 == null) {
                           
                           break joinrecoveredValue51;
                        } else {
                           com.spire.presentation.packages.sprgfr recoveredValue53 = com.spire.presentation.packages.sprgfr.spr_u203C_;
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2522__u2557_((com.spire.presentation.packages.sprgfr)(recoveredValue53));
                           long recoveredValue54 = com.spire.presentation.packages.sproqda.spr_u215F__u2159_((java.lang.String)(recoveredValue49), (int)(515));
                           long recoveredValue55 = recoveredValue54;
                           long recoveredValue56 = (recoveredValue54 & 4294967295L);
                           long recoveredValue57 = (recoveredValue56 >> 16);
                           int recoveredValue58 = (int)(recoveredValue57);
                           byte recoveredValue59 = (byte)(recoveredValue58);
                           int recoveredValue60 = (recoveredValue59 & 255);
                           float recoveredValue61 = (float)(recoveredValue60);
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u201C_ = recoveredValue61;
                           long recoveredValue62 = (recoveredValue55 & 4294967295L);
                           long recoveredValue63 = (recoveredValue62 >> 8);
                           long recoveredValue64 = (recoveredValue63 & 255L);
                           int recoveredValue65 = (int)(recoveredValue64);
                           byte recoveredValue66 = (byte)(recoveredValue65);
                           int recoveredValue67 = (recoveredValue66 & 255);
                           float recoveredValue68 = (float)(recoveredValue67);
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2031_ = recoveredValue68;
                           long recoveredValue69 = (recoveredValue55 & 4294967295L);
                           long recoveredValue70 = (recoveredValue69 & 255L);
                           int recoveredValue71 = (int)(recoveredValue70);
                           byte recoveredValue72 = (byte)(recoveredValue71);
                           int recoveredValue73 = (recoveredValue72 & 255);
                           float recoveredValue74 = (float)(recoveredValue73);
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u203B_ = recoveredValue74;
                           
                           break joinrecoveredValue51;
                        }
                        }
                        com.spire.presentation.packages.sprhnaa.spr_u233B__u25A6_((com.spire.presentation.packages.sprniga)(arg0), (com.spire.presentation.drawing.ColorFormat)(recoveredValue2));
                        
                        break joinrecoveredValue14;
                     }
                  } else {
                     java.lang.String recoveredValue77 = "val";
                     java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue77));
                     java.lang.String recoveredValue79 = recoveredValue78;
                     joinrecoveredValue80: {
               if (recoveredValue78 == null) {
                        
                        break joinrecoveredValue80;
                     } else {
                        com.spire.presentation.packages.sprgfr recoveredValue82 = com.spire.presentation.packages.sprgfr.spr_u2020_;
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2522__u2557_((com.spire.presentation.packages.sprgfr)(recoveredValue82));
                        com.spire.presentation.packages.sprvqz recoveredValue83 = com.spire.presentation.drawing.ColorFormat.spr_u201D_;
                        int recoveredValue84 = ((com.spire.presentation.packages.sprvqz)(recoveredValue83)).spr_u251A_((java.lang.String)(recoveredValue79));
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2018_ = recoveredValue84;
                        
                        break joinrecoveredValue80;
                     }
                     }
                     com.spire.presentation.packages.sprhnaa.spr_u233B__u25A6_((com.spire.presentation.packages.sprniga)(arg0), (com.spire.presentation.drawing.ColorFormat)(recoveredValue2));
                     
                     break joinrecoveredValue14;
                  }
               } else {
                  com.spire.presentation.packages.sprgfr recoveredValue87 = com.spire.presentation.packages.sprgfr.spr_u2019_;
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2522__u2557_((com.spire.presentation.packages.sprgfr)(recoveredValue87));
                  java.lang.String recoveredValue88 = "r";
                  java.lang.String recoveredValue89 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue88));
                  java.lang.String recoveredValue90 = recoveredValue89;
                  java.lang.String recoveredValue91 = "g";
                  java.lang.String recoveredValue92 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue91));
                  java.lang.String recoveredValue93 = recoveredValue92;
                  java.lang.String recoveredValue94 = "b";
                  java.lang.String recoveredValue95 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue94));
                  java.lang.String recoveredValue96 = recoveredValue95;
                  joinrecoveredValue97: {
            if (recoveredValue90 == null) {
                     
                     break joinrecoveredValue97;
                  } else {
                     if (recoveredValue93 == null) {
                        
                        break joinrecoveredValue97;
                     } else {
                        if (recoveredValue96 == null) {
                           
                           break joinrecoveredValue97;
                        } else {
                           int recoveredValue101 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue90));
                           float recoveredValue102 = (float)(recoveredValue101);
                           float recoveredValue103 = (recoveredValue102 / 100000.0F);
                           float recoveredValue104 = recoveredValue103;
                           int recoveredValue105 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue93));
                           float recoveredValue106 = (float)(recoveredValue105);
                           float recoveredValue107 = (recoveredValue106 / 100000.0F);
                           float recoveredValue108 = recoveredValue107;
                           int recoveredValue109 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue96));
                           float recoveredValue110 = (float)(recoveredValue109);
                           float recoveredValue111 = (recoveredValue110 / 100000.0F);
                           float recoveredValue112 = recoveredValue111;
                           float[] recoveredValue113 = new float[1];
                           recoveredValue113[0] = recoveredValue104;
                           float[] recoveredValue114 = recoveredValue113;
                           float[] recoveredValue115 = new float[1];
                           recoveredValue115[0] = recoveredValue108;
                           float[] recoveredValue116 = recoveredValue115;
                           float[] recoveredValue117 = new float[1];
                           recoveredValue117[0] = recoveredValue112;
                           float[] recoveredValue118 = recoveredValue117;
                           com.spire.presentation.packages.spradr.spr_u21C7__u253B_((float[])(recoveredValue114), (float[])(recoveredValue116), (float[])(recoveredValue118));
                           float recoveredValue119 = recoveredValue114[0];
                           float recoveredValue120 = recoveredValue119;
                           float recoveredValue121 = recoveredValue116[0];
                           float recoveredValue122 = recoveredValue121;
                           float recoveredValue123 = recoveredValue117[0];
                           float recoveredValue124 = recoveredValue123;
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u201C_ = recoveredValue120;
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2031_ = recoveredValue122;
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u203B_ = recoveredValue123;
                           
                           break joinrecoveredValue97;
                        }
                     }
                  }
                  }
                  com.spire.presentation.packages.sprhnaa.spr_u233B__u25A6_((com.spire.presentation.packages.sprniga)(arg0), (com.spire.presentation.drawing.ColorFormat)(recoveredValue2));
                  
                  break joinrecoveredValue14;
               }
            } else {
               java.lang.String recoveredValue127 = "val";
               java.lang.String recoveredValue128 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue127));
               java.lang.String recoveredValue129 = recoveredValue128;
               com.spire.presentation.packages.sprgfr recoveredValue130 = com.spire.presentation.packages.sprgfr.spr_u203C_;
               ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2522__u2557_((com.spire.presentation.packages.sprgfr)(recoveredValue130));
               joinrecoveredValue131: {
         if (recoveredValue128 == null) {
                  
                  break joinrecoveredValue131;
               } else {
                  long recoveredValue133 = com.spire.presentation.packages.sproqda.spr_u215F__u2159_((java.lang.String)(recoveredValue129), (int)(515));
                  long recoveredValue134 = recoveredValue133;
                  long recoveredValue135 = (recoveredValue134 & 4294967295L);
                  long recoveredValue136 = (recoveredValue135 >> 16);
                  int recoveredValue137 = (int)(recoveredValue136);
                  byte recoveredValue138 = (byte)(recoveredValue137);
                  int recoveredValue139 = (recoveredValue138 & 255);
                  float recoveredValue140 = (float)(recoveredValue139);
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u201C_ = recoveredValue140;
                  long recoveredValue141 = (recoveredValue134 & 4294967295L);
                  long recoveredValue142 = (recoveredValue141 >> 8);
                  long recoveredValue143 = (recoveredValue142 & 255L);
                  int recoveredValue144 = (int)(recoveredValue143);
                  byte recoveredValue145 = (byte)(recoveredValue144);
                  int recoveredValue146 = (recoveredValue145 & 255);
                  float recoveredValue147 = (float)(recoveredValue146);
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u2031_ = recoveredValue147;
                  long recoveredValue148 = (recoveredValue133 & 4294967295L);
                  long recoveredValue149 = (recoveredValue148 & 255L);
                  int recoveredValue150 = (int)(recoveredValue149);
                  byte recoveredValue151 = (byte)(recoveredValue150);
                  int recoveredValue152 = (recoveredValue151 & 255);
                  float recoveredValue153 = (float)(recoveredValue152);
                  ((com.spire.presentation.drawing.ColorFormat)(recoveredValue2)).spr_u203B_ = recoveredValue153;
                  
                  break joinrecoveredValue131;
               }
               }
               com.spire.presentation.packages.sprhnaa.spr_u233B__u25A6_((com.spire.presentation.packages.sprniga)(arg0), (com.spire.presentation.drawing.ColorFormat)(recoveredValue2));
               
               break joinrecoveredValue14;
            }
            }
            java.lang.String recoveredValue156 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
            java.lang.String recoveredValue157 = recoveredValue156;
            java.lang.String recoveredValue158 = (java.lang.String)(recoveredValue157);
            com.spire.presentation.packages.sprniga recoveredValue159 = (com.spire.presentation.packages.sprniga)(arg0);
            recoveredValue5 = recoveredValue158;
            recoveredValue6 = recoveredValue159;
            continue looprecoveredValue7;
         }
      }
   }

   private static void spr_u233B__u25A6_(com.spire.presentation.packages.sprniga arg0, com.spire.presentation.drawing.ColorFormat arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2589__u2542_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u2586__u2122_();
         if (!(recoveredValue1 != 1)) {
            return;
         }
         ((com.spire.presentation.packages.sprniga)(arg0)).spr_u252D__u203C__uFEFF__u2014_();
         return;
      }
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u00A7_();
      com.spire.presentation.packages.sprniga recoveredValue3 = (com.spire.presentation.packages.sprniga)(arg0);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = com.spire.presentation.packages.sprhnaa.spr_u2542__u25A6_((com.spire.presentation.packages.sprniga)(recoveredValue3));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprvqz recoveredValue6 = com.spire.presentation.drawing.ColorFormat.spr_u00B6_;
            java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u25A7__u253B_();
            int recoveredValue8 = ((com.spire.presentation.packages.sprvqz)(recoveredValue6)).spr_u251A_((java.lang.String)(recoveredValue7));
            java.lang.Integer recoveredValue9 = java.lang.Integer.valueOf((int)(recoveredValue8));
            java.lang.Integer recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprydr recoveredValue11 = com.spire.presentation.packages.sprydr.spr_u00A9_;
            com.spire.presentation.packages.sprydr recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprydr recoveredValue21;
            joinrecoveredValue13: {
      if (recoveredValue10 == null) {
               recoveredValue21 = (com.spire.presentation.packages.sprydr)(recoveredValue12);
               break joinrecoveredValue13;
            } else {
               java.lang.Integer recoveredValue15 = (java.lang.Integer)((java.lang.Object)(recoveredValue10));
               int recoveredValue16 = ((java.lang.Integer)(recoveredValue15)).intValue();
               long recoveredValue17 = (long)(recoveredValue16);
               com.spire.presentation.packages.sprydr recoveredValue18 = com.spire.presentation.packages.sprydr.spr_u2584__u2539_((long)(recoveredValue17));
               com.spire.presentation.packages.sprydr recoveredValue19 = recoveredValue18;
               recoveredValue21 = (com.spire.presentation.packages.sprydr)(recoveredValue19);
               break joinrecoveredValue13;
            }
            }
            int[] recoveredValue22 = com.spire.presentation.packages.sprbiaa.spr_u2031_;
            int recoveredValue23 = ((com.spire.presentation.packages.sprydr)(recoveredValue21)).ordinal();
            int recoveredValue24 = recoveredValue22[recoveredValue23];
            switch (recoveredValue24) {
               case 1: case 2: case 3: case 4: case 5: {
               float recoveredValue25 = (float)(0.0F);
               looprecoveredValue26: while (true) {
                  if (0 != 0) {
                     float recoveredValue27 = (float)(recoveredValue25);
                     recoveredValue25 = recoveredValue27;
                     continue looprecoveredValue26;
                  } else {
                     float recoveredValue28 = recoveredValue25;
                     com.spire.presentation.packages.spricr recoveredValue29 = ((com.spire.presentation.drawing.ColorFormat)(arg1)).spr_u2122__u2557_();
                     int recoveredValue30 = ((com.spire.presentation.packages.spricr)(recoveredValue29)).spr_u2551__u2539_((com.spire.presentation.packages.sprydr)(recoveredValue21), (float)(recoveredValue28));
                     com.spire.presentation.packages.sprniga recoveredValue31 = (com.spire.presentation.packages.sprniga)(arg0);
                     recoveredValue3 = recoveredValue31;
                     continue looprecoveredValue4;
                  }
               }
               }
               case 6: case 7: {
               java.lang.String recoveredValue32 = com.spire.presentation.packages.sprhnaa.spr_u2594__u25A7_((com.spire.presentation.packages.sprniga)(arg0));
               float recoveredValue33 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue32));
               float recoveredValue34 = recoveredValue33;
               com.spire.presentation.packages.spricr recoveredValue35 = ((com.spire.presentation.drawing.ColorFormat)(arg1)).spr_u2122__u2557_();
               int recoveredValue36 = ((com.spire.presentation.packages.spricr)(recoveredValue35)).spr_u2551__u2539_((com.spire.presentation.packages.sprydr)(recoveredValue21), (float)(recoveredValue34));
               com.spire.presentation.packages.sprniga recoveredValue37 = (com.spire.presentation.packages.sprniga)(arg0);
               recoveredValue3 = recoveredValue37;
               continue looprecoveredValue4;
               }
               default: {
               java.lang.String recoveredValue38 = com.spire.presentation.packages.sprhnaa.spr_u2594__u25A7_((com.spire.presentation.packages.sprniga)(arg0));
               float recoveredValue39 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue38));
               float recoveredValue40 = (recoveredValue39 / 100000.0F);
               float recoveredValue41 = recoveredValue40;
               com.spire.presentation.packages.spricr recoveredValue42 = ((com.spire.presentation.drawing.ColorFormat)(arg1)).spr_u2122__u2557_();
               int recoveredValue43 = ((com.spire.presentation.packages.spricr)(recoveredValue42)).spr_u2551__u2539_((com.spire.presentation.packages.sprydr)(recoveredValue21), (float)(recoveredValue41));
               com.spire.presentation.packages.sprniga recoveredValue44 = (com.spire.presentation.packages.sprniga)(arg0);
               recoveredValue3 = recoveredValue44;
               continue looprecoveredValue4;
               }
            }
         }
      }
   }

   private static java.lang.String spr_u2594__u25A7_(com.spire.presentation.packages.sprniga arg0) {
      java.lang.String recoveredValue0 = "val";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprniga)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprniga)(arg0)).spr_u252D__u203C__uFEFF__u2014_();
      return (java.lang.String)(recoveredValue2);
   }

   private static void spr_u2557__u25A6_(com.spire.presentation.packages.sprjlaa arg0, com.spire.presentation.packages.sprleaa arg1) {
      looprecoveredValue0: while (true) {
         com.spire.presentation.packages.sprjlaa recoveredValue1 = (com.spire.presentation.packages.sprjlaa)(arg0);
         looprecoveredValue2: while (true) {
            boolean recoveredValue3 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u252D__u2542_();
            if ((recoveredValue3 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.String recoveredValue4 = "G\u0016E\fO";
               java.lang.String recoveredValue5 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
               java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
               boolean recoveredValue7 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue6));
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue8 = "_\u0017Y%^";
                  java.lang.String recoveredValue9 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
                  java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                  boolean recoveredValue11 = ((java.lang.String)(recoveredValue9)).equals((java.lang.Object)(recoveredValue10));
                  if ((recoveredValue11 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue12 = "\u0000G\u0016R$U\fG";
                     java.lang.String recoveredValue13 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
                     java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                     boolean recoveredValue15 = ((java.lang.String)(recoveredValue13)).equals((java.lang.Object)(recoveredValue14));
                     if ((recoveredValue15 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue16 = "cs";
                        java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                        boolean recoveredValue18 = ((java.lang.String)(recoveredValue16)).equals((java.lang.Object)(recoveredValue17));
                        if ((recoveredValue18 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue19 = ">^8C";
                           java.lang.String recoveredValue20 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
                           java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                           boolean recoveredValue22 = ((java.lang.String)(recoveredValue20)).equals((java.lang.Object)(recoveredValue21));
                           if ((recoveredValue22 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue23 = "\u0004U\u0006O\fr\rC\bC";
                              java.lang.String recoveredValue24 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
                              java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                              boolean recoveredValue26 = ((java.lang.String)(recoveredValue24)).equals((java.lang.Object)(recoveredValue25));
                              if ((recoveredValue26 ? 1 : 0) == 0) {
                                 java.lang.String recoveredValue27 = ">v8D?c>R;R";
                                 java.lang.String recoveredValue28 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
                                 java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                                 boolean recoveredValue30 = ((java.lang.String)(recoveredValue28)).equals((java.lang.Object)(recoveredValue29));
                                 if ((recoveredValue30 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue31 = "C\u0004U\u0011g\u0016O\u0004r\rC\bC";
                                    java.lang.String recoveredValue32 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
                                    java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                                    boolean recoveredValue34 = ((java.lang.String)(recoveredValue32)).equals((java.lang.Object)(recoveredValue33));
                                    if ((recoveredValue34 ? 1 : 0) == 0) {
                                       java.lang.String recoveredValue35 = "T%C>R;R";
                                       java.lang.String recoveredValue36 = com.spire.presentation.packages.sprduo.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
                                       java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                                       boolean recoveredValue38 = ((java.lang.String)(recoveredValue36)).equals((java.lang.Object)(recoveredValue37));
                                       if ((recoveredValue38 ? 1 : 0) != 0) {
                                          java.lang.String recoveredValue39 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                                          java.lang.String recoveredValue40 = recoveredValue39;
                                          int recoveredValue41 = com.spire.presentation.packages.sprwiaa.spr_u21AE__u25A6_((java.lang.String)(recoveredValue40));
                                          java.lang.Integer recoveredValue42 = java.lang.Integer.valueOf((int)(recoveredValue41));
                                          ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(560), (java.lang.Object)(recoveredValue42));
                                          com.spire.presentation.packages.sprbmaa recoveredValue43 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                          com.spire.presentation.packages.sprfeaa recoveredValue44 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue43)).spr_u2507__u25A8_();
                                          if (recoveredValue44 == null) {
                                             continue looprecoveredValue0;
                                          } else {
                                             com.spire.presentation.packages.sprbmaa recoveredValue45 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                             com.spire.presentation.packages.sprfeaa recoveredValue46 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue45)).spr_u2507__u25A8_();
                                             java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprfeaa)(recoveredValue46)).spr_u2021__u25A9_((java.lang.String)(recoveredValue40), (int)(2));
                                             java.lang.String recoveredValue48 = recoveredValue47;
                                             boolean recoveredValue49 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue47));
                                             if ((recoveredValue49 ? 1 : 0) != 0) {
                                                continue looprecoveredValue0;
                                             } else {
                                                ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(270), (java.lang.String)(recoveredValue48));
                                                continue looprecoveredValue0;
                                             }
                                          }
                                       } else {
                                          java.lang.String recoveredValue50 = "E\u0016r\rC\bC";
                                          java.lang.String recoveredValue51 = com.spire.presentation.packages.sprexo.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
                                          java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u25A7__u253B_();
                                          boolean recoveredValue53 = ((java.lang.String)(recoveredValue51)).equals((java.lang.Object)(recoveredValue52));
                                          if ((recoveredValue53 ? 1 : 0) == 0) {
                                             continue looprecoveredValue0;
                                          } else {
                                             java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                                             java.lang.String recoveredValue55 = recoveredValue54;
                                             int recoveredValue56 = com.spire.presentation.packages.sprwiaa.spr_u21AE__u25A6_((java.lang.String)(recoveredValue55));
                                             java.lang.Integer recoveredValue57 = java.lang.Integer.valueOf((int)(recoveredValue56));
                                             ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(560), (java.lang.Object)(recoveredValue57));
                                             com.spire.presentation.packages.sprbmaa recoveredValue58 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                             com.spire.presentation.packages.sprfeaa recoveredValue59 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue58)).spr_u2507__u25A8_();
                                             if (recoveredValue59 == null) {
                                                continue looprecoveredValue0;
                                             } else {
                                                com.spire.presentation.packages.sprbmaa recoveredValue60 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                                com.spire.presentation.packages.sprfeaa recoveredValue61 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue60)).spr_u2507__u25A8_();
                                                java.lang.String recoveredValue62 = ((com.spire.presentation.packages.sprfeaa)(recoveredValue61)).spr_u2021__u25A9_((java.lang.String)(recoveredValue55), (int)(2));
                                                java.lang.String recoveredValue63 = recoveredValue62;
                                                boolean recoveredValue64 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue62));
                                                if ((recoveredValue64 ? 1 : 0) != 0) {
                                                   continue looprecoveredValue0;
                                                } else {
                                                   ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(270), (java.lang.String)(recoveredValue63));
                                                   continue looprecoveredValue0;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                                       java.lang.String recoveredValue66 = recoveredValue65;
                                       int recoveredValue67 = com.spire.presentation.packages.sprwiaa.spr_u21AE__u25A6_((java.lang.String)(recoveredValue66));
                                       java.lang.Integer recoveredValue68 = java.lang.Integer.valueOf((int)(recoveredValue67));
                                       ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(550), (java.lang.Object)(recoveredValue68));
                                       com.spire.presentation.packages.sprbmaa recoveredValue69 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                       com.spire.presentation.packages.sprfeaa recoveredValue70 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue69)).spr_u2507__u25A8_();
                                       if (recoveredValue70 == null) {
                                          continue looprecoveredValue0;
                                       } else {
                                          com.spire.presentation.packages.sprbmaa recoveredValue71 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                          com.spire.presentation.packages.sprfeaa recoveredValue72 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue71)).spr_u2507__u25A8_();
                                          java.lang.String recoveredValue73 = ((com.spire.presentation.packages.sprfeaa)(recoveredValue72)).spr_u2021__u25A9_((java.lang.String)(recoveredValue66), (int)(1));
                                          java.lang.String recoveredValue74 = recoveredValue73;
                                          boolean recoveredValue75 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue73));
                                          if ((recoveredValue75 ? 1 : 0) != 0) {
                                             continue looprecoveredValue0;
                                          } else {
                                             ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(235), (java.lang.String)(recoveredValue74));
                                             continue looprecoveredValue0;
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                                    java.lang.String recoveredValue77 = recoveredValue76;
                                    int recoveredValue78 = com.spire.presentation.packages.sprwiaa.spr_u21AE__u25A6_((java.lang.String)(recoveredValue77));
                                    java.lang.Integer recoveredValue79 = java.lang.Integer.valueOf((int)(recoveredValue78));
                                    ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(540), (java.lang.Object)(recoveredValue79));
                                    com.spire.presentation.packages.sprbmaa recoveredValue80 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                    com.spire.presentation.packages.sprfeaa recoveredValue81 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue80)).spr_u2507__u25A8_();
                                    if (recoveredValue81 == null) {
                                       continue looprecoveredValue0;
                                    } else {
                                       com.spire.presentation.packages.sprbmaa recoveredValue82 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                       com.spire.presentation.packages.sprfeaa recoveredValue83 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue82)).spr_u2507__u25A8_();
                                       java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprfeaa)(recoveredValue83)).spr_u2021__u25A9_((java.lang.String)(recoveredValue77), (int)(0));
                                       java.lang.String recoveredValue85 = recoveredValue84;
                                       boolean recoveredValue86 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue84));
                                       if ((recoveredValue86 ? 1 : 0) != 0) {
                                          continue looprecoveredValue0;
                                       } else {
                                          ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(240), (java.lang.String)(recoveredValue85));
                                          continue looprecoveredValue0;
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.String recoveredValue87 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                                 java.lang.String recoveredValue88 = recoveredValue87;
                                 int recoveredValue89 = com.spire.presentation.packages.sprwiaa.spr_u21AE__u25A6_((java.lang.String)(recoveredValue88));
                                 java.lang.Integer recoveredValue90 = java.lang.Integer.valueOf((int)(recoveredValue89));
                                 ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(530), (java.lang.Object)(recoveredValue90));
                                 com.spire.presentation.packages.sprbmaa recoveredValue91 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                 com.spire.presentation.packages.sprfeaa recoveredValue92 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue91)).spr_u2507__u25A8_();
                                 if (recoveredValue92 == null) {
                                    continue looprecoveredValue0;
                                 } else {
                                    com.spire.presentation.packages.sprbmaa recoveredValue93 = ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232B__u2122_();
                                    com.spire.presentation.packages.sprfeaa recoveredValue94 = ((com.spire.presentation.packages.sprbmaa)(recoveredValue93)).spr_u2507__u25A8_();
                                    java.lang.String recoveredValue95 = ((com.spire.presentation.packages.sprfeaa)(recoveredValue94)).spr_u2021__u25A9_((java.lang.String)(recoveredValue88), (int)(0));
                                    java.lang.String recoveredValue96 = recoveredValue95;
                                    boolean recoveredValue97 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue95));
                                    if ((recoveredValue97 ? 1 : 0) != 0) {
                                       continue looprecoveredValue0;
                                    } else {
                                       ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(230), (java.lang.String)(recoveredValue96));
                                       continue looprecoveredValue0;
                                    }
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue98 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                              int recoveredValue99 = com.spire.presentation.packages.sprwiaa.spr_u2500__u25A6_((java.lang.String)(recoveredValue98));
                              java.lang.Integer recoveredValue100 = java.lang.Integer.valueOf((int)(recoveredValue99));
                              ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(400), (java.lang.Object)(recoveredValue100));
                              com.spire.presentation.packages.sprjlaa recoveredValue101 = (com.spire.presentation.packages.sprjlaa)(arg0);
                              recoveredValue1 = recoveredValue101;
                              continue looprecoveredValue2;
                           }
                        } else {
                           java.lang.String recoveredValue102 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                           ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(270), (java.lang.String)(recoveredValue102));
                           com.spire.presentation.packages.sprjlaa recoveredValue103 = (com.spire.presentation.packages.sprjlaa)(arg0);
                           recoveredValue1 = recoveredValue103;
                           continue looprecoveredValue2;
                        }
                     } else {
                        java.lang.String recoveredValue104 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                        ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(235), (java.lang.String)(recoveredValue104));
                        com.spire.presentation.packages.sprjlaa recoveredValue105 = (com.spire.presentation.packages.sprjlaa)(arg0);
                        recoveredValue1 = recoveredValue105;
                        continue looprecoveredValue2;
                     }
                  } else {
                     java.lang.String recoveredValue106 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                     ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(240), (java.lang.String)(recoveredValue106));
                     com.spire.presentation.packages.sprjlaa recoveredValue107 = (com.spire.presentation.packages.sprjlaa)(arg0);
                     recoveredValue1 = recoveredValue107;
                     continue looprecoveredValue2;
                  }
               } else {
                  java.lang.String recoveredValue108 = ((com.spire.presentation.packages.sprjlaa)(arg0)).spr_u2540_();
                  ((com.spire.presentation.packages.sprleaa)(arg1)).spr_u232C__u25D0_((int)(230), (java.lang.String)(recoveredValue108));
                  com.spire.presentation.packages.sprjlaa recoveredValue109 = (com.spire.presentation.packages.sprjlaa)(arg0);
                  recoveredValue1 = recoveredValue109;
                  continue looprecoveredValue2;
               }
            }
         }
      }
   }
}
