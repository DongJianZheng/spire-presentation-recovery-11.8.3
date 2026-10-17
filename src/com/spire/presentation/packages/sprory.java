package com.spire.presentation.packages;

import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.FieldType;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.TextAnchorType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextCapType;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TextStyle;
import com.spire.presentation.TriState;
import com.spire.presentation.VerticalTextType;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.drawing.FillFormatType;
import java.util.Iterator;

@sprtea
public class sprory {
   public static void spr_u251F__u258D_/* $VF was: spr┟▍ */(sprxbca sprxbca, sprtyx sprtyx, sprjoy sprjoy) throws Exception {
      int k;
      int i = 0;
      sprcny sprcny = null;
      int j = 0;

      Iterator a;
      for (Iterator iterator3 = a = sprxbca.getParagraphs().iterator(); iterator3.hasNext(); iterator3 = a) {
         ParagraphEx paragraphex = (ParagraphEx)a.next();
         paragraphex.spr_u00B6__u2157_/* $VF was: spr¶⅗ */();

         Iterator ax;
         for (Iterator iterator2 = ax = paragraphex.getTextRanges().iterator(); iterator2.hasNext(); iterator2 = ax) {
            PortionEx axx;
            label36: {
               PortionFormatEx axxx;
               if ((axxx = (axx = (PortionEx)ax.next()).getFormat()).spr_u201D_ != null) {
                  if (sprcny == null) {
                     sprcny sprcnyx = sprcny = new sprcny(null);
                     k = i;
                     sprcny.spr_u2031_ = axxx.spr_u201D_;
                     sprcnyx.spr_u203C_ = i;
                     break label36;
                  }

                  if (ClickHyperlink.op_Inequality(sprcny.spr_u2031_, axxx.spr_u201D_)) {
                     sprcny.spr_u201D_ = i;
                     spr_u3181__u258C_/* $VF was: sprㆁ▌ */(sprcny, sprtyx, sprjoy);
                     sprcny sprcnyx = sprcny = new sprcny(null);
                     k = i;
                     sprcny.spr_u2031_ = axxx.spr_u201D_;
                     sprcnyx.spr_u203C_ = i;
                     break label36;
                  }
               } else if (sprcny != null) {
                  sprcny.spr_u201D_ = i;
                  spr_u3181__u258C_/* $VF was: sprㆁ▌ */(sprcny, sprtyx, sprjoy);
                  sprcny = null;
               }

               k = i;
            }

            i = k + axx.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length();
         }

         i++;
      }

      if (sprcny != null) {
         sprcny.spr_u201D_ = i;
         spr_u3181__u258C_/* $VF was: sprㆁ▌ */(sprcny, sprtyx, sprjoy);
      }
   }

   public static void spr_u250C__u258D_/* $VF was: spr┌▍ */(sprxbca sprxbca, sprlay sprlay, sprlny sprlny) throws Exception {
      sprjoy sprjoy = sprlny.spr_u2247__u258F_/* $VF was: spr≇▏ */().spr_u2103__u258C_/* $VF was: spr℃▌ */().spr_u322F__u20E0__u258E_/* $VF was: spr㈯⃠▎ */();
      Integer integer = null;
      TextStyle a;
      if ((a = sprxbca.getTextStyle()) != null) {
         integer = sprxbca.getTextStyle().spr_u201C_;
      }

      sprxbca sprxbcax;
      if (integer != null) {
         sprxbcax = sprxbca;
         sprlay.spr_u232B__u2586_/* $VF was: spr⌫▆ */(integer);
      } else {
         if (sprlay.spr_u2535__u00A7_/* $VF was: spr┵§ */() != 4 && !sprlny.spr_u2527__u258D_/* $VF was: spr┧▍ */()) {
            sprlay.spr_u232B__u2586_/* $VF was: spr⌫▆ */(4);
         }

         sprxbcax = sprxbca;
      }

      if (sprxbcax.getTextStyle() != null) {
         sprxbca.getTextStyle().spr_u201C_ = sprlay.spr_u2535__u00A7_/* $VF was: spr┵§ */();
      }

      sprlny.spr_u2521__u258D_/* $VF was: spr┡▍ */(sprlay.spr_u2535__u00A7_/* $VF was: spr┵§ */());
      if (a != null && sprlny.spr_u224C__u258F_/* $VF was: spr≌▏ */()) {
         sprqoy.spr_u2157__u258C_/* $VF was: spr⅗▌ */(sprlny.spr_u2595__u258E_/* $VF was: spr▕▎ */(), a, sprjoy);
      }
   }

   public static void spr_u257B__u258C_/* $VF was: spr╻▌ */(sprxbca sprxbca, sprtyx sprtyx, sprlny sprlny) throws Exception {
      sprxmy a;
      sprjoy sprjoy = (a = sprlny.spr_u2247__u258F_/* $VF was: spr≇▏ */().spr_u2103__u258C_/* $VF was: spr℃▌ */()).spr_u322F__u20E0__u258E_/* $VF was: spr㈯⃠▎ */();
      int i = 1;
      sprjhca sprjhca = new sprjhca();
      spralq ax = new spralq();
      if (sprlny.spr_u2031__u258E_/* $VF was: spr‱▎ */() != null) {
         spraeca axx = new spraeca(sprlny.spr_u2031__u258E_/* $VF was: spr‱▎ */().getParent(), ax, sprjhca);
         float axxx = sprxbca.spr_u21A0_;
         sprxbca.spr_u2594__u3027_/* $VF was: spr▔〧 */((ShapeNode)sprlny.spr_u2031__u258E_/* $VF was: spr‱▎ */(), axx);
         sprxbca.spr_u21A0_ = axxx;
         int j = 0;
         int k = 0;
         int l = 0;
         int i1 = -1;
         int j1 = -1;
         int k1 = 0;
         int l1 = 0;

         for (sprxbca sprxbcax = sprxbca; sprxbcax.spr_u2326_.spr_u232D_ != null && l1 < sprxbca.spr_u2326_.spr_u232D_.length; sprxbcax = sprxbca) {
            if (sprxbca.spr_u2326_.spr_u232D_[l1] == null) {
               l = 1;
            } else {
               k = 1;
            }

            l1++;
         }

         l1 = 0;

         sprxbca sprxbcax;
         label362: {
            for (sprxbca sprxbcaxx = sprxbca; sprxbcaxx.spr_u2326_.spr_u232D_ != null && l1 < sprxbca.spr_u2326_.spr_u232D_.length; sprxbcaxx = sprxbca) {
               String s = sprxbca.spr_u2326_.spr_u232D_[l1];
               int j4 = l1;
               if (s == null) {
                  j1 = l1;
               } else {
                  i1 = l1;
                  j4 = j1;
               }

               if (j4 >= 0 && i1 >= 0) {
                  sprxbcax = sprxbca;
                  break label362;
               }

               l1++;
            }

            sprxbcax = sprxbca;
         }

         if (sprxbcax.getParagraphs() != null
            && j1 >= 0
            && i1 >= 0
            && j1 < sprxbca.getParagraphs().getCount()
            && i1 < sprxbca.getParagraphs().getCount()
            && sprxbca.getParagraphs().get(j1).getDepth() == sprxbca.getParagraphs().get(i1).getDepth()) {
            k1 = 1;
         }

         if (k != 0 && l != 0 && k1 != 0) {
            l1 = 0;

            int axxxx;
            for (int k4 = axxxx = 0; k4 < sprxbca.spr_u2326_.spr_u21A1_.length; k4 = ++axxxx) {
               if (sprxbca.spr_u2326_.spr_u21A1_[axxxx].spr_u2026_) {
                  if (j < sprxbca.spr_u2326_.spr_u232D_.length) {
                     if (sprxbca.spr_u2326_.spr_u232D_[j] == null) {
                        l1 = 0;
                     } else {
                        l1 = 1;
                     }

                     j++;
                  }
               } else if (l1 == 0) {
                  i = 0;
                  break;
               }
            }
         }
      }

      sprhyx sprhyx = null;
      TextStyle textstyle;
      if ((textstyle = sprxbca.getTextStyle()) != null && textstyle.getListLevelTextStyle(0) != null) {
         sprhyx = sprqoy.spr_u2122__u258C_/* $VF was: spr™▌ */(textstyle, sprjoy);
      }

      sprlny.spr_u2019__u258F_/* $VF was: spr’▏ */(false);
      int l2 = 0;
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(sprxbca.spr_u2531__u3180_/* $VF was: spr┱ㆀ */())) {
         TextParagraphProperties[] atextparagraphproperties = sprxbca.getTextStyleCache();

         Iterator iterator1;
         for (Iterator iterator4 = iterator1 = sprxbca.getParagraphs().iterator(); iterator4.hasNext(); iterator4 = iterator1) {
            ParagraphEx paragraphex2 = (ParagraphEx)iterator1.next();
            paragraphex2.spr_u00B6__u2157_/* $VF was: spr¶⅗ */();
            ParagraphEx paragraphex3 = null;
            if (((com.spire.presentation.ParagraphPropertiesEx)paragraphex2).spr_u2031_.getSlide() instanceof sprnwba) {
               int i3 = ((com.spire.presentation.ParagraphPropertiesEx)paragraphex2).spr_u2031_.getSlide() == null
                  ? 0
                  : spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((com.spire.presentation.ParagraphPropertiesEx)paragraphex2).spr_u2031_.getSlide(), sprnwba.class).spr_u2553__u2153_/* $VF was: spr╓⅓ */();
               paragraphex3 = paragraphex2.spr_u25A5__u2155_/* $VF was: spr▥⅕ */(
                  atextparagraphproperties[paragraphex2.getDepth()], ((com.spire.presentation.ParagraphPropertiesEx)paragraphex2).spr_u2031_.getSlide().spr_u222F__u2026_/* $VF was: spr∯… */(), i3
               );

               int k3;
               for (int l4 = k3 = 0; l4 < paragraphex3.getTextRanges().getCount() && k3 < paragraphex2.getTextRanges().getCount(); l4 = k3) {
                  PortionFormatEx portionformatex = paragraphex2.getTextRanges().get(k3).getFormat();
                  PortionEx portionex3 = paragraphex3.getTextRanges().get(k3);
                  k3++;
                  portionformatex.setTextCapType(portionex3.getFormat().getTextCapType());
               }
            }

            Iterator iterator2;
            for (Iterator iterator5 = iterator2 = paragraphex2.getTextRanges().iterator(); iterator5.hasNext(); iterator5 = iterator2) {
               PortionEx portionex1;
               if ((portionex1 = (PortionEx)iterator2.next()).getFormat().getTextCapType() == TextCapType.ALL) {
                  portionex1.setText(portionex1.getText().toUpperCase());
               }

               if (portionex1.spr_u251E__u2156_/* $VF was: spr┞⅖ */()
                  && portionex1.getText() != null
                  && !portionex1.getText().contains("‹#›")
                  && portionex1.getField() != null
                  && !portionex1.getField().spr_u224C__u2157_/* $VF was: spr≌⅗ */()) {
                  portionex1.spr_u251F__u2156_/* $VF was: spr┟⅖ */(null);
               }

               if (portionex1.spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
                  FieldType fieldtype = portionex1.getField().getType();
                  sprvdy sprvdy = null;
                  sprvdy sprvdyx;
                  if (fieldtype.spr_u2447__u2158_/* $VF was: spr⑇⅘ */().equals(FieldType.spr_u2500__u2540_/* $VF was: spr─╀ */().spr_u2447__u2158_/* $VF was: spr⑇⅘ */())) {
                     sprvdyx = sprvdy = new sprwgy(null);
                     portionex1.spr_u2523__u3180_/* $VF was: spr┣ㆀ */("*");
                  } else {
                     if (fieldtype.spr_u2447__u2158_/* $VF was: spr⑇⅘ */().contains(FieldType.getDateTime().spr_u2447__u2158_/* $VF was: spr⑇⅘ */())) {
                        sprvdy = new sprayx(null);
                        if (portionex1.getFormat().getLanguage() == null) {
                           portionex1.getFormat().setLanguage(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("`P(kV"));
                        }

                        ((sprayx)sprvdy)
                           .spr_u06E9__u2589_/* $VF was: spr۩▉ */(
                              spronca.spr_u2538__u2154_/* $VF was: spr┸⅔ */(
                                 fieldtype.spr_u2447__u2158_/* $VF was: spr⑇⅘ */(), sprqoy.spr_u2554__u258D_/* $VF was: spr╔▍ */(portionex1.getFormat().getLanguage())
                              )
                           );
                        portionex1.spr_u2523__u3180_/* $VF was: spr┣ㆀ */("*");
                     }

                     sprvdyx = sprvdy;
                  }

                  if (sprvdyx != null) {
                     sprvdy.spr_u252A__u2508_/* $VF was: spr┪┈ */(l2);
                     sprtyx.spr_u2545__u2584_/* $VF was: spr╅▄ */(sprvdy);
                  }
               }

               l2 += portionex1.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length();
            }

            l2++;
         }

         sprdfy sprdfy = new sprdfy(null);
         sprtyx.spr_u2545__u2584_/* $VF was: spr╅▄ */(sprdfy);
         sprdfy.spr_u2511__u00A7_/* $VF was: spr┑§ */(sprxbca.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
      }

      sprvrx sprvrx = new sprvrx();
      sprvrx sprvrxx = new sprvrx();
      sprvrx sprvrxxx = new sprvrx();
      sprvrx sprvrxxxx = new sprvrx();
      l2 = 0;
      int j3 = 0;
      ParagraphCollection paragraphcollection = sprxbca.getParagraphs();

      Iterator iterator3;
      for (Iterator iterator6 = iterator3 = sprxbca.getParagraphs().iterator(); iterator6.hasNext(); iterator6 = iterator3) {
         ParagraphEx paragraphex4;
         (paragraphex4 = (ParagraphEx)iterator3.next()).spr_u00B6__u2157_/* $VF was: spr¶⅗ */();
         sprzhy axx = new sprzhy();
         axx.spr_u25A5__u2585_/* $VF was: spr▥▅ */((paragraphex4.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length() & 4294967295L) + 1L);
         axx.spr_u3004__u2515_/* $VF was: spr〄┕ */(paragraphex4.getDepth());
         sprgcy axxx = new sprgcy(axx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), axx.spr_u2523__u2523_/* $VF was: spr┣┣ */());
         sprvrxxxx.add(axxx);
         if (sprxbca.spr_u2019_ != 0.0F && Float.isNaN(paragraphex4.getParagraphProperties().spr_u2546__u3027_/* $VF was: spr╆〧 */())) {
            paragraphex4.getParagraphProperties().spr_u222B__u3028_/* $VF was: spr∫〨 */(100.0F - sprxbca.spr_u2019_ * 100.0F);
         }

         if (paragraphex4.getParagraphProperties().spr_u250B__u3028_/* $VF was: spr┋〨 */() == TriState.TRUE
            && paragraphex4.getParagraphProperties().spr_u257B__u3027_/* $VF was: spr╻〧 */() != null) {
            paragraphex4.getBulletColor()
               .spr_u25A9__u00A7_/* $VF was: spr▩§ */(
                  paragraphex4.getParagraphProperties()
                     .spr_u257B__u3027_/* $VF was: spr╻〧 */()
                     .spr_u258B__u2547_/* $VF was: spr▋╇ */(((com.spire.presentation.ParagraphPropertiesEx)paragraphex4).spr_u2031_.getSlide(), new sprodr(255.0F, 0.0F, 0.0F, 0.0F))
               );
         }

         ParagraphEx axxxx;
         if (paragraphex4.getBulletType() == TextBulletType.UN_DEFINED
            && "".equals(paragraphex4.getText())
            && j3 + 1 < sprxbca.getParagraphs().getCount()
            && (axxxx = (ParagraphEx)sprxbca.getParagraphs().spr_u00A9_.get(j3 + 1)).getBulletType() != TextBulletType.UN_DEFINED
            && !"".equals(axxxx.getText())) {
            paragraphex4.setBulletType(TextBulletType.NONE);
         }

         j3++;
         TextParagraphProperties[] atextparagraphproperties1 = sprxbca.getTextStyleCache();
         sprodr axxxxx = null;
         if (sprxbca.spr_u06E9_ instanceof ShapeNode && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprxbca.spr_u06E9_, ShapeNode.class).getShapeStyle() != null) {
            sprodr sprodrx = axxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprxbca.spr_u06E9_, ShapeNode.class)
               .getShapeStyle()
               .getFontColor()
               .spr_u2554__u2547_/* $VF was: spr╔╇ */();
            if (Float.isNaN(sprodrx.spr_u2020_ + sprodrx.spr_u203C_ + axxxxx.spr_u2026_ + axxxxx.spr_u2031_)) {
               axxxxx = new sprodr(0.0F, 0.0F, 0.0F);
            }
         }

         if (axxxxx == null) {
            axxxxx = new sprodr(0.0F, 0.0F, 0.0F);
         }

         int axxxxxx;
         for (int i5 = axxxxxx = 0; i5 < atextparagraphproperties1.length; i5 = ++axxxxxx) {
            if (atextparagraphproperties1[axxxxxx].getDefaultTextRangeProperties().getFill().spr_u00B6_ == FillFormatType.UN_DEFINED) {
               atextparagraphproperties1[axxxxxx].getDefaultTextRangeProperties().getFill().spr_u00B6_ = FillFormatType.SOLID;
               atextparagraphproperties1[axxxxxx]
                  .getDefaultTextRangeProperties()
                  .getFill()
                  .getSolidColor()
                  .spr_u25A9__u00A7_/* $VF was: spr▩§ */(axxxxx.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
            }
         }

         for (int j5 = axxxxxx = 0; j5 < atextparagraphproperties1.length; j5 = axxxxxx) {
            spr_u322C__u20DD__u258D_/* $VF was: spr㈬⃝▍ */(atextparagraphproperties1[axxxxxx++]);
         }

         ParagraphEx paragraphex5 = null;
         if (((com.spire.presentation.ParagraphPropertiesEx)paragraphex4).spr_u2031_.getSlide() instanceof sprnwba) {
            int axxxxxxx = ((com.spire.presentation.ParagraphPropertiesEx)paragraphex4).spr_u2031_.getSlide() == null
               ? 0
               : spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((com.spire.presentation.ParagraphPropertiesEx)paragraphex4).spr_u2031_.getSlide(), sprnwba.class).spr_u2553__u2153_/* $VF was: spr╓⅓ */();
            paragraphex5 = paragraphex4.spr_u25A5__u2155_/* $VF was: spr▥⅕ */(
               atextparagraphproperties1[paragraphex4.getDepth()], ((com.spire.presentation.ParagraphPropertiesEx)paragraphex4).spr_u2031_.getSlide().spr_u222F__u2026_/* $VF was: spr∯… */(), axxxxxxx
            );
         }

         sprzhy sprzhyx;
         if (paragraphex5 != null) {
            TextParagraphProperties textparagraphproperties = paragraphex5.getParagraphProperties();
            sprzhyx = axx;
            sprqoy.spr_u253A__u258D_/* $VF was: spr┺▍ */(textparagraphproperties, axx.spr_u25A8__u2586_/* $VF was: spr▨▆ */(), sprjoy);
         } else {
            sprqoy.spr_u253A__u258D_/* $VF was: spr┺▍ */(paragraphex4.getParagraphProperties(), axx.spr_u25A8__u2586_/* $VF was: spr▨▆ */(), sprjoy);
            sprzhyx = axx;
         }

         int k5 = sprzhyx.spr_u25A8__u2586_/* $VF was: spr▨▆ */().spr_u252F__u2586_/* $VF was: spr┯▆ */();
         sprqoy.spr_u25A6__u258C_/* $VF was: spr▦▌ */(sprhyx, axx.spr_u2523__u2523_/* $VF was: spr┣┣ */(), sprlny);
         sprqoy.spr_u2538__u258D_/* $VF was: spr┸▍ */(axx.spr_u25A8__u2586_/* $VF was: spr▨▆ */(), sprlny);
         if (k5 == TriState.FALSE.getValue()) {
            axx.spr_u25A8__u2586_/* $VF was: spr▨▆ */().spr_u25A9__u2585_/* $VF was: spr▩▅ */(TriState.FALSE.getValue());
         }

         sprvrx.add(axx);
         sprjdy sprjdy = null;
         sprhxx sprhxx = null;
         ParagraphEx axxxxxxx = null;
         Iterator axxxxxxxx;
         iterator6 = axxxxxxxx = (paragraphex5 != null ? (axxxxxxx = paragraphex5) : (axxxxxxx = paragraphex4)).getTextRanges().iterator();

         while (iterator6.hasNext()) {
            PortionEx portionex = (PortionEx)axxxxxxxx.next();
            sprjdy = new sprjdy();
            sprhxx sprhxxx = sprhxx = new sprhxx();
            sprjdy.spr_u25A5__u2585_/* $VF was: spr▥▅ */(portionex.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length());
            sprhxxx.spr_u25A5__u2585_/* $VF was: spr▥▅ */(portionex.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length());
            if (portionex.getFormat().getFill().getFillType() == FillFormatType.SOLID) {
               sprmqja axxxxxxxxx = portionex.getFormat().getFill().spr_u203C_.spr_u2528__u2557_/* $VF was: spr┨╗ */(sprxbca.getSlide(), axxxxx).spr_u224C__u00B6_/* $VF was: spr≌¶ */();
               portionex.getFormat().getFill().spr_u203C_.spr_u25A9__u00A7_/* $VF was: spr▩§ */(axxxxxxxxx);
            }

            PortionEx portionex2;
            if (sprxbca.spr_u21A0_ != 1.0F && !Float.isNaN(portionex.getFormat().getFontHeight())) {
               PortionFormatEx portionformatex1 = portionex.getFormat();
               portionex2 = portionex;
               portionformatex1.setFontHeight((short)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprxbca.spr_u21A0_ * portionex.getFormat().getFontHeight()));
            } else {
               if (!Float.isNaN(portionex.getFormat().getFontHeight())) {
                  portionex.getFormat().setFontHeight((short)sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(sprxbca.spr_u21A0_ * portionex.getFormat().getFontHeight(), 1));
               }

               portionex2 = portionex;
            }

            if (portionex2.getFormat().getLatinFont() == null
               && portionex.spr_u201D_.getDefaultCharacterProperties() != null
               && portionex.spr_u201D_.getDefaultCharacterProperties().getLatinFont() != null) {
               portionex.setLatinFont(portionex.spr_u201D_.getDefaultCharacterProperties().getLatinFont());
            }

            if (portionex.getFormat().getEastAsianFont() == null
               && portionex.spr_u201D_.getDefaultCharacterProperties() != null
               && portionex.spr_u201D_.getDefaultCharacterProperties().getEastAsianFont() != null) {
               portionex.setEastAsianFont(portionex.spr_u201D_.getDefaultCharacterProperties().getEastAsianFont());
            }

            sprqoy.spr_u322F__u20E0__u258C_/* $VF was: spr㈯⃠▌ */(portionex.getFormat(), sprjdy.spr_u2122__u2586_/* $VF was: spr™▆ */(), sprjoy, sprxbca.getSlide());
            spr_u2545__u258C_/* $VF was: spr╅▌ */(paragraphex4.getParagraphProperties(), sprjdy.spr_u2122__u2586_/* $VF was: spr™▆ */(), sprlny);
            sprqoy.spr_u2546__u258C_/* $VF was: spr╆▌ */(sprjdy.spr_u2122__u2586_/* $VF was: spr™▆ */(), sprhyx, sprlny, axx.spr_u2523__u2523_/* $VF was: spr┣┣ */() & 65535);
            sprvrxx.add(sprjdy);
            if (portionex.getText().length() == 1 && portionex.getText().toCharArray()[0] > '\uf000') {
               portionex.getFormat().setLanguage(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("2<z\u0007\u0004"));
            }

            sprqoy.spr_u2524__u258D_/* $VF was: spr┤▍ */(sprhxx.spr_u2328__u2586_/* $VF was: spr⌨▆ */(), axxxxxxx.getParagraphProperties(), portionex.getFormat());
            iterator6 = axxxxxxxx;
            sprvrxxx.add(sprhxx);
            l2 += portionex.spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length();
         }

         if (sprjdy != null) {
            sprjdy.spr_u25A5__u2585_/* $VF was: spr▥▅ */(sprjdy.spr_u2593__u00AC_/* $VF was: spr▓¬ */() + 1L);
         }

         if (sprhxx != null) {
            sprhxx.spr_u25A5__u2585_/* $VF was: spr▥▅ */(sprhxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() + 1L);
         }

         l2++;
      }

      if (a.spr_u244A__u258E_/* $VF was: spr⑊▎ */() == 0 && sprlny.spr_u203C__u258F_/* $VF was: spr‼▏ */() != 4) {
         if (sprvrxxxx.size() > 0) {
            sprazx sprazx;
            sprazx sprazxx = sprazx = new sprazx(null);
            sprazxx.spr_u2500__u2588_/* $VF was: spr─█ */(sprvrxxxx);
            if (!sprazxx.spr_u250A__u2013_/* $VF was: spr┊– */()) {
               sprtyx.spr_u2545__u2584_/* $VF was: spr╅▄ */(sprazx);
            }
         }
      } else if (sprvrx.size() > 0 && sprvrxx.size() > 0) {
         spr_u258B__u258C_/* $VF was: spr▋▌ */(sprvrx, sprtyx, i != 0);
         sprvzx sprvzx = new sprvzx(null);
         sprzhy[] asprzhy1 = new sprzhy[sprvrx.size()];
         boolean flag1 = true;
         sprzhy[] asprzhy = asprzhy1;
         sprjdy[] asprjdy1 = new sprjdy[sprvrxx.size()];
         flag1 = true;
         sprjdy[] asprjdy = asprjdy1;

         int i4;
         for (int l5 = i4 = 0; l5 < asprzhy.length; l5 = i4) {
            int k6 = i4;
            sprzhy sprzhyx = (sprzhy)sprvrx.get(i4);
            i4++;
            asprzhy[k6] = sprzhyx;
         }

         for (int i6 = i4 = 0; i6 < asprjdy.length; i6 = i4) {
            int l6 = i4;
            sprjdy sprjdyx = (sprjdy)sprvrxx.get(i4);
            i4++;
            asprjdy[l6] = sprjdyx;
         }

         sprvzx.spr_u244A__u2586_/* $VF was: spr⑊▆ */(asprzhy);
         sprvzx.spr_u2153__u2585_/* $VF was: spr⅓▅ */(asprjdy);
         sprvzx.spr_u2449__u2586_/* $VF was: spr⑉▆ */();
         if (!sprvzx.spr_u250A__u2013_/* $VF was: spr┊– */()) {
            sprtyx.spr_u2545__u2584_/* $VF was: spr╅▄ */(sprvzx);
         }
      }

      if (sprvrxxx.size() > 0) {
         sprgiy sprgiy = new sprgiy(null);
         sprhxx[] asprhxx1 = new sprhxx[sprvrxxx.size()];
         boolean flag = true;
         sprhxx[] asprhxx = asprhxx1;

         int l3;
         for (int j6 = l3 = 0; j6 < sprvrxxx.size(); j6 = l3) {
            int i7 = l3;
            sprhxx sprhxxxx = (sprhxx)sprvrxxx.get(l3);
            l3++;
            asprhxx[i7] = sprhxxxx;
         }

         sprgiy.spr_u2447__u2585_/* $VF was: spr⑇▅ */(asprhxx);
         sprgiy.spr_u2449__u2586_/* $VF was: spr⑉▆ */();
         if (!sprgiy.spr_u250A__u2013_/* $VF was: spr┊– */()) {
            sprtyx.spr_u2545__u2584_/* $VF was: spr╅▄ */(sprgiy);
         }
      }

      spr_u251F__u258D_/* $VF was: spr┟▍ */(sprxbca, sprtyx, sprjoy);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 5;
      int l1 = 4 << 4 ^ 3 << 2 ^ 3;
      int i2 = 4 << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public static void spr_u2583__u258D_/* $VF was: spr▃▍ */(ITextFrameProperties itextframeproperties, spruny spruny, sprlny sprlny) throws Exception {
      sprnqy a = new sprnqy(128, sprlny.spr_u2247__u258F_/* $VF was: spr≇▏ */().spr_u2103__u258C_/* $VF was: spr℃▌ */().spr_u322F__u20E0__u258E_/* $VF was: spr㈯⃠▎ */().spr_u25A4__u258E_/* $VF was: spr▤▎ */());
      spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(a);
      if (!Double.isNaN(itextframeproperties.getMarginLeft())) {
         sprnqy sprnqyx = new sprnqy(129, (long)(itextframeproperties.getMarginLeft() * 12700.0));
         spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx);
      }

      if (!Double.isNaN(itextframeproperties.getMarginTop())) {
         sprnqy sprnqyx = new sprnqy(130, (long)(itextframeproperties.getMarginTop() * 12700.0));
         spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx);
      }

      if (!Double.isNaN(itextframeproperties.getMarginRight())) {
         sprnqy sprnqyx = new sprnqy(131, (long)(itextframeproperties.getMarginRight() * 12700.0));
         spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx);
      }

      if (!Double.isNaN(itextframeproperties.getMarginBottom())) {
         sprnqy sprnqyx = new sprnqy(132, (long)(itextframeproperties.getMarginBottom() * 12700.0));
         spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx);
      }

      long i = itextframeproperties.getWordWrap() ? 0L : 2L;
      sprnqy sprnqyx = new sprnqy(133, i);
      spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx);
      if (itextframeproperties.getAnchoringType() != TextAnchorType.NONE || itextframeproperties.isCentered()) {
         i = 10L;
         if ((
               (i = spronca.spr_u233B__u2155_/* $VF was: spr⌻⅕ */(itextframeproperties.getAnchoringType(), itextframeproperties.isCentered()).spr_u2540_/* $VF was: spr╀ */())
                  & 4294967295L
            )
            != 10L) {
            sprnqyx = new sprnqy(135, i);
            spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx);
         }
      }

      if (((sprxbca)itextframeproperties).spr_u00AC_ != VerticalTextType.NONE) {
         sprnqy sprnqyx__local589_17 = new sprnqy(136, spronca.spr_u251B__u2154_/* $VF was: spr┛⅔ */(((sprxbca)itextframeproperties).spr_u00AC_));
         spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx__local589_17);
      }

      if (!Float.isNaN(((sprxbca)itextframeproperties).spr_u2021_)) {
         float f;
         if ((f = ((sprxbca)itextframeproperties).spr_u2021_ % 360.0F) < 0.0F) {
            f = 360.0F - f;
         }

         sprnqy sprnqyx__local599_17 = new sprnqy(137, (long)(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f / 90.0F) % 4.0));
         spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnqyx__local599_17);
      }

      sprnpy sprnpy = new sprnpy();
      spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2505__u258C_/* $VF was: spr┅▌ */(sprnpy);
   }

   private static void spr_u3181__u258C_(sprcny hyperLinkInstance, sprtyx textSubRecordsList, sprjoy pptBuilderContext) throws Exception {
      sprwqy.spr_u3028__u258E_(hyperLinkInstance.spr_u2031_, textSubRecordsList, pptBuilderContext);
      sprqhy a = new sprqhy((sprfgy)null);
      a.spr_u2544__u2586_(hyperLinkInstance.spr_u203C_);
      a.spr_u2519__uFE3B_(hyperLinkInstance.spr_u201D_);
      textSubRecordsList.spr_u2545__u2584_(a);
   }
    private static /* synthetic */ void spr_u258B__u258C_(sprvrx textPfRunList, sprtyx textSubRecordsList, boolean marginAndIndent) throws Exception {
        Iterator a;
        sprfby a2 = new sprfby(null);
        sprfyx a3 = null;
        boolean[] blArray = new boolean[7];
        blArray[0] = true;
        blArray[1] = true;
        blArray[2] = true;
        blArray[3] = true;
        blArray[4] = true;
        blArray[5] = true;
        blArray[6] = true;
        boolean[] a4 = blArray;
        Iterator iterator = a = textPfRunList.iterator();
        while (iterator.hasNext()) {
            sprzhy sprzhy2 = (sprzhy)a.next();
            sprvfy a5 = sprzhy2.spr_u25A8__u2586_();
            int a6 = sprzhy2.spr_u2523__u2523_() & 0xFFFF;
            if (a5.spr_u2517__u2586_()) {
                if (a3 == null) {
                    a3 = a2.spr_u250C__u2122_();
                }
                if (a4[5] && a5.spr_u3004__u2544_() != null) {
                    a4[5] = false;
                    a3.spr_u322E__u20DE__u2585_(Short.valueOf(a5.spr_u3004__u2544_()));
                }
                if (a4[6] && a5.spr_u2583__u2544_() != null) {
                    a4[6] = false;
                    a3.spr_u250D__u2586_(a5.spr_u2583__u2544_());
                }
                if (a4[a6]) {
                    sprvfy sprvfy2;
                    sprddy a7 = new sprddy();
                    if (!marginAndIndent) {
                        sprvfy2 = a5;
                        sprddy sprddy2 = a7;
                        sprddy2.spr_u2018__u2586_(Short.valueOf((short)0));
                        sprddy2.spr_u222F__u2586_(Short.valueOf((short)0));
                    } else {
                        sprddy sprddy3 = a7;
                        sprvfy sprvfy3 = a5;
                        sprddy3.spr_u2018__u2586_(sprvfy3.spr_u21AE__u00A9_());
                        sprddy3.spr_u222F__u2586_(sprvfy3.spr_u2595__u2544_());
                        sprvfy2 = a5;
                    }
                    if (sprvfy2.spr_u21AE__u00A9_() != null || a5.spr_u2595__u2544_() != null) {
                        a4[a6] = false;
                        a3.spr_u203B__u2586_(a6, a7);
                    }
                }
            }
            a5.spr_u224B__u2586_(false);
            iterator = a;
        }
        if (a3 != null) {
            textSubRecordsList.spr_u2545__u2584_((sprppx)a2);
        }
    }

   private static void spr_u322C__u20DD__u258D_(com.spire.presentation.TextParagraphProperties arg0) {
      float recoveredValue0 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u232D_;
      boolean recoveredValue1 = java.lang.Float.isNaN((float)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         double recoveredValue2 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_;
         boolean recoveredValue3 = java.lang.Double.isNaN((double)(recoveredValue2));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            double recoveredValue4 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue5 = java.lang.Double.isNaN((double)(recoveredValue4));
            if ((recoveredValue5 ? 1 : 0) == 0) {
               double recoveredValue6 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue7 = java.lang.Double.isNaN((double)(recoveredValue6));
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue8 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue9 = recoveredValue8;
                  float recoveredValue10 = ((com.spire.presentation.PortionFormatEx)(recoveredValue8)).getScriptDistance();
                  boolean recoveredValue11 = java.lang.Float.isNaN((float)(recoveredValue10));
                  if ((recoveredValue11 ? 1 : 0) == 0) {
                     float recoveredValue12 = ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).getFontHeight();
                     boolean recoveredValue13 = java.lang.Float.isNaN((float)(recoveredValue12));
                     if ((recoveredValue13 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue14 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue15 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue15))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue16 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue16));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue17 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue18 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue17)) != ((java.lang.Object)(recoveredValue18))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue19 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue19));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).setScriptDistance((float)(0.0F));
                     float recoveredValue20 = ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).getFontHeight();
                     boolean recoveredValue21 = java.lang.Float.isNaN((float)(recoveredValue20));
                     if ((recoveredValue21 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue22 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue23 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(recoveredValue23))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue24 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue24));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue9)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue25 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue26 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue25)) != ((java.lang.Object)(recoveredValue26))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue27 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue27));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue28 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue29 = recoveredValue28;
                  float recoveredValue30 = ((com.spire.presentation.PortionFormatEx)(recoveredValue28)).getScriptDistance();
                  boolean recoveredValue31 = java.lang.Float.isNaN((float)(recoveredValue30));
                  if ((recoveredValue31 ? 1 : 0) == 0) {
                     float recoveredValue32 = ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).getFontHeight();
                     boolean recoveredValue33 = java.lang.Float.isNaN((float)(recoveredValue32));
                     if ((recoveredValue33 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue34 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue35 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue34)) != ((java.lang.Object)(recoveredValue35))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue36 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue36));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue37 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue38 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue37)) != ((java.lang.Object)(recoveredValue38))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue39 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue39));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).setScriptDistance((float)(0.0F));
                     float recoveredValue40 = ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).getFontHeight();
                     boolean recoveredValue41 = java.lang.Float.isNaN((float)(recoveredValue40));
                     if ((recoveredValue41 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue42 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue43 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue42)) != ((java.lang.Object)(recoveredValue43))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue44 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue44));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue29)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue45 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue46 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue45)) != ((java.lang.Object)(recoveredValue46))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue47 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue47));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue48 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue49 = java.lang.Double.isNaN((double)(recoveredValue48));
               if ((recoveredValue49 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue50 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue51 = recoveredValue50;
                  float recoveredValue52 = ((com.spire.presentation.PortionFormatEx)(recoveredValue50)).getScriptDistance();
                  boolean recoveredValue53 = java.lang.Float.isNaN((float)(recoveredValue52));
                  if ((recoveredValue53 ? 1 : 0) == 0) {
                     float recoveredValue54 = ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).getFontHeight();
                     boolean recoveredValue55 = java.lang.Float.isNaN((float)(recoveredValue54));
                     if ((recoveredValue55 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue56 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue57 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue56)) != ((java.lang.Object)(recoveredValue57))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue58 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue58));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue59 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue60 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue59)) != ((java.lang.Object)(recoveredValue60))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue61 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue61));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).setScriptDistance((float)(0.0F));
                     float recoveredValue62 = ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).getFontHeight();
                     boolean recoveredValue63 = java.lang.Float.isNaN((float)(recoveredValue62));
                     if ((recoveredValue63 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue64 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue65 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue64)) != ((java.lang.Object)(recoveredValue65))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue66 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue66));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue51)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue67 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue68 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue67)) != ((java.lang.Object)(recoveredValue68))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue69 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue69));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue70 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue71 = recoveredValue70;
                  float recoveredValue72 = ((com.spire.presentation.PortionFormatEx)(recoveredValue70)).getScriptDistance();
                  boolean recoveredValue73 = java.lang.Float.isNaN((float)(recoveredValue72));
                  if ((recoveredValue73 ? 1 : 0) == 0) {
                     float recoveredValue74 = ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).getFontHeight();
                     boolean recoveredValue75 = java.lang.Float.isNaN((float)(recoveredValue74));
                     if ((recoveredValue75 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue76 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue77 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue76)) != ((java.lang.Object)(recoveredValue77))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue78 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue78));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue79 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue80 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue79)) != ((java.lang.Object)(recoveredValue80))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue81 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue81));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).setScriptDistance((float)(0.0F));
                     float recoveredValue82 = ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).getFontHeight();
                     boolean recoveredValue83 = java.lang.Float.isNaN((float)(recoveredValue82));
                     if ((recoveredValue83 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue84 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue85 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue84)) != ((java.lang.Object)(recoveredValue85))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue86 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue86));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue71)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue87 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue88 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue87)) != ((java.lang.Object)(recoveredValue88))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue89 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue89));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_ = 0.0D;
            double recoveredValue90 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue91 = java.lang.Double.isNaN((double)(recoveredValue90));
            if ((recoveredValue91 ? 1 : 0) == 0) {
               double recoveredValue92 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue93 = java.lang.Double.isNaN((double)(recoveredValue92));
               if ((recoveredValue93 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue94 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue95 = recoveredValue94;
                  float recoveredValue96 = ((com.spire.presentation.PortionFormatEx)(recoveredValue94)).getScriptDistance();
                  boolean recoveredValue97 = java.lang.Float.isNaN((float)(recoveredValue96));
                  if ((recoveredValue97 ? 1 : 0) == 0) {
                     float recoveredValue98 = ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).getFontHeight();
                     boolean recoveredValue99 = java.lang.Float.isNaN((float)(recoveredValue98));
                     if ((recoveredValue99 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue100 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue101 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue100)) != ((java.lang.Object)(recoveredValue101))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue102 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue102));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue103 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue104 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue103)) != ((java.lang.Object)(recoveredValue104))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue105 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue105));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).setScriptDistance((float)(0.0F));
                     float recoveredValue106 = ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).getFontHeight();
                     boolean recoveredValue107 = java.lang.Float.isNaN((float)(recoveredValue106));
                     if ((recoveredValue107 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue108 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue109 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue108)) != ((java.lang.Object)(recoveredValue109))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue110 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue110));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue95)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue111 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue112 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue111)) != ((java.lang.Object)(recoveredValue112))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue113 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue113));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue114 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue115 = recoveredValue114;
                  float recoveredValue116 = ((com.spire.presentation.PortionFormatEx)(recoveredValue114)).getScriptDistance();
                  boolean recoveredValue117 = java.lang.Float.isNaN((float)(recoveredValue116));
                  if ((recoveredValue117 ? 1 : 0) == 0) {
                     float recoveredValue118 = ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).getFontHeight();
                     boolean recoveredValue119 = java.lang.Float.isNaN((float)(recoveredValue118));
                     if ((recoveredValue119 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue120 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue121 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue120)) != ((java.lang.Object)(recoveredValue121))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue122 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue122));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue123 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue124 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue123)) != ((java.lang.Object)(recoveredValue124))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue125 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue125));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).setScriptDistance((float)(0.0F));
                     float recoveredValue126 = ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).getFontHeight();
                     boolean recoveredValue127 = java.lang.Float.isNaN((float)(recoveredValue126));
                     if ((recoveredValue127 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue128 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue129 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue128)) != ((java.lang.Object)(recoveredValue129))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue130 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue130));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue115)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue131 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue132 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue131)) != ((java.lang.Object)(recoveredValue132))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue133 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue133));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue134 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue135 = java.lang.Double.isNaN((double)(recoveredValue134));
               if ((recoveredValue135 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue136 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue137 = recoveredValue136;
                  float recoveredValue138 = ((com.spire.presentation.PortionFormatEx)(recoveredValue136)).getScriptDistance();
                  boolean recoveredValue139 = java.lang.Float.isNaN((float)(recoveredValue138));
                  if ((recoveredValue139 ? 1 : 0) == 0) {
                     float recoveredValue140 = ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).getFontHeight();
                     boolean recoveredValue141 = java.lang.Float.isNaN((float)(recoveredValue140));
                     if ((recoveredValue141 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue142 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue143 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue142)) != ((java.lang.Object)(recoveredValue143))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue144 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue144));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue145 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue146 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue145)) != ((java.lang.Object)(recoveredValue146))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue147 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue147));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).setScriptDistance((float)(0.0F));
                     float recoveredValue148 = ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).getFontHeight();
                     boolean recoveredValue149 = java.lang.Float.isNaN((float)(recoveredValue148));
                     if ((recoveredValue149 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue150 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue151 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue150)) != ((java.lang.Object)(recoveredValue151))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue152 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue152));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue137)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue153 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue154 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue153)) != ((java.lang.Object)(recoveredValue154))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue155 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue155));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue156 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue157 = recoveredValue156;
                  float recoveredValue158 = ((com.spire.presentation.PortionFormatEx)(recoveredValue156)).getScriptDistance();
                  boolean recoveredValue159 = java.lang.Float.isNaN((float)(recoveredValue158));
                  if ((recoveredValue159 ? 1 : 0) == 0) {
                     float recoveredValue160 = ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).getFontHeight();
                     boolean recoveredValue161 = java.lang.Float.isNaN((float)(recoveredValue160));
                     if ((recoveredValue161 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue162 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue163 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue162)) != ((java.lang.Object)(recoveredValue163))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue164 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue164));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue165 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue166 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue165)) != ((java.lang.Object)(recoveredValue166))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue167 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue167));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).setScriptDistance((float)(0.0F));
                     float recoveredValue168 = ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).getFontHeight();
                     boolean recoveredValue169 = java.lang.Float.isNaN((float)(recoveredValue168));
                     if ((recoveredValue169 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue170 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue171 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue170)) != ((java.lang.Object)(recoveredValue171))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue172 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue172));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue157)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue173 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue174 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue173)) != ((java.lang.Object)(recoveredValue174))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue175 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue175));
                           return;
                        }
                     }
                  }
               }
            }
         }
      } else {
         ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u232D_ = 100.0F;
         double recoveredValue176 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_;
         boolean recoveredValue177 = java.lang.Double.isNaN((double)(recoveredValue176));
         if ((recoveredValue177 ? 1 : 0) == 0) {
            double recoveredValue178 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue179 = java.lang.Double.isNaN((double)(recoveredValue178));
            if ((recoveredValue179 ? 1 : 0) == 0) {
               double recoveredValue180 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue181 = java.lang.Double.isNaN((double)(recoveredValue180));
               if ((recoveredValue181 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue182 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue183 = recoveredValue182;
                  float recoveredValue184 = ((com.spire.presentation.PortionFormatEx)(recoveredValue182)).getScriptDistance();
                  boolean recoveredValue185 = java.lang.Float.isNaN((float)(recoveredValue184));
                  if ((recoveredValue185 ? 1 : 0) == 0) {
                     float recoveredValue186 = ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).getFontHeight();
                     boolean recoveredValue187 = java.lang.Float.isNaN((float)(recoveredValue186));
                     if ((recoveredValue187 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue188 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue189 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue188)) != ((java.lang.Object)(recoveredValue189))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue190 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue190));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue191 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue192 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue191)) != ((java.lang.Object)(recoveredValue192))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue193 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue193));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).setScriptDistance((float)(0.0F));
                     float recoveredValue194 = ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).getFontHeight();
                     boolean recoveredValue195 = java.lang.Float.isNaN((float)(recoveredValue194));
                     if ((recoveredValue195 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue196 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue197 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue196)) != ((java.lang.Object)(recoveredValue197))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue198 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue198));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue183)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue199 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue200 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue199)) != ((java.lang.Object)(recoveredValue200))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue201 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue201));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue202 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue203 = recoveredValue202;
                  float recoveredValue204 = ((com.spire.presentation.PortionFormatEx)(recoveredValue202)).getScriptDistance();
                  boolean recoveredValue205 = java.lang.Float.isNaN((float)(recoveredValue204));
                  if ((recoveredValue205 ? 1 : 0) == 0) {
                     float recoveredValue206 = ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).getFontHeight();
                     boolean recoveredValue207 = java.lang.Float.isNaN((float)(recoveredValue206));
                     if ((recoveredValue207 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue208 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue209 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue208)) != ((java.lang.Object)(recoveredValue209))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue210 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue210));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue211 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue212 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue211)) != ((java.lang.Object)(recoveredValue212))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue213 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue213));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).setScriptDistance((float)(0.0F));
                     float recoveredValue214 = ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).getFontHeight();
                     boolean recoveredValue215 = java.lang.Float.isNaN((float)(recoveredValue214));
                     if ((recoveredValue215 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue216 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue217 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue216)) != ((java.lang.Object)(recoveredValue217))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue218 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue218));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue203)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue219 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue220 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue219)) != ((java.lang.Object)(recoveredValue220))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue221 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue221));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue222 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue223 = java.lang.Double.isNaN((double)(recoveredValue222));
               if ((recoveredValue223 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue224 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue225 = recoveredValue224;
                  float recoveredValue226 = ((com.spire.presentation.PortionFormatEx)(recoveredValue224)).getScriptDistance();
                  boolean recoveredValue227 = java.lang.Float.isNaN((float)(recoveredValue226));
                  if ((recoveredValue227 ? 1 : 0) == 0) {
                     float recoveredValue228 = ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).getFontHeight();
                     boolean recoveredValue229 = java.lang.Float.isNaN((float)(recoveredValue228));
                     if ((recoveredValue229 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue230 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue231 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue230)) != ((java.lang.Object)(recoveredValue231))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue232 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue232));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue233 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue234 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue233)) != ((java.lang.Object)(recoveredValue234))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue235 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue235));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).setScriptDistance((float)(0.0F));
                     float recoveredValue236 = ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).getFontHeight();
                     boolean recoveredValue237 = java.lang.Float.isNaN((float)(recoveredValue236));
                     if ((recoveredValue237 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue238 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue239 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue238)) != ((java.lang.Object)(recoveredValue239))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue240 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue240));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue225)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue241 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue242 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue241)) != ((java.lang.Object)(recoveredValue242))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue243 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue243));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue244 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue245 = recoveredValue244;
                  float recoveredValue246 = ((com.spire.presentation.PortionFormatEx)(recoveredValue244)).getScriptDistance();
                  boolean recoveredValue247 = java.lang.Float.isNaN((float)(recoveredValue246));
                  if ((recoveredValue247 ? 1 : 0) == 0) {
                     float recoveredValue248 = ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).getFontHeight();
                     boolean recoveredValue249 = java.lang.Float.isNaN((float)(recoveredValue248));
                     if ((recoveredValue249 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue250 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue251 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue250)) != ((java.lang.Object)(recoveredValue251))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue252 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue252));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue253 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue254 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue253)) != ((java.lang.Object)(recoveredValue254))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue255 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue255));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).setScriptDistance((float)(0.0F));
                     float recoveredValue256 = ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).getFontHeight();
                     boolean recoveredValue257 = java.lang.Float.isNaN((float)(recoveredValue256));
                     if ((recoveredValue257 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue258 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue259 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue258)) != ((java.lang.Object)(recoveredValue259))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue260 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue260));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue245)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue261 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue262 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue261)) != ((java.lang.Object)(recoveredValue262))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue263 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue263));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2018_ = 0.0D;
            double recoveredValue264 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_;
            boolean recoveredValue265 = java.lang.Double.isNaN((double)(recoveredValue264));
            if ((recoveredValue265 ? 1 : 0) == 0) {
               double recoveredValue266 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue267 = java.lang.Double.isNaN((double)(recoveredValue266));
               if ((recoveredValue267 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue268 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue269 = recoveredValue268;
                  float recoveredValue270 = ((com.spire.presentation.PortionFormatEx)(recoveredValue268)).getScriptDistance();
                  boolean recoveredValue271 = java.lang.Float.isNaN((float)(recoveredValue270));
                  if ((recoveredValue271 ? 1 : 0) == 0) {
                     float recoveredValue272 = ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).getFontHeight();
                     boolean recoveredValue273 = java.lang.Float.isNaN((float)(recoveredValue272));
                     if ((recoveredValue273 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue274 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue275 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue274)) != ((java.lang.Object)(recoveredValue275))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue276 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue276));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue277 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue278 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue277)) != ((java.lang.Object)(recoveredValue278))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue279 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue279));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).setScriptDistance((float)(0.0F));
                     float recoveredValue280 = ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).getFontHeight();
                     boolean recoveredValue281 = java.lang.Float.isNaN((float)(recoveredValue280));
                     if ((recoveredValue281 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue282 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue283 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue282)) != ((java.lang.Object)(recoveredValue283))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue284 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue284));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue285 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue286 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue285)) != ((java.lang.Object)(recoveredValue286))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue287 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue287));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue288 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue289 = recoveredValue288;
                  float recoveredValue290 = ((com.spire.presentation.PortionFormatEx)(recoveredValue288)).getScriptDistance();
                  boolean recoveredValue291 = java.lang.Float.isNaN((float)(recoveredValue290));
                  if ((recoveredValue291 ? 1 : 0) == 0) {
                     float recoveredValue292 = ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).getFontHeight();
                     boolean recoveredValue293 = java.lang.Float.isNaN((float)(recoveredValue292));
                     if ((recoveredValue293 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue294 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue295 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue294)) != ((java.lang.Object)(recoveredValue295))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue296 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue296));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue297 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue298 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue297)) != ((java.lang.Object)(recoveredValue298))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue299 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue299));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).setScriptDistance((float)(0.0F));
                     float recoveredValue300 = ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).getFontHeight();
                     boolean recoveredValue301 = java.lang.Float.isNaN((float)(recoveredValue300));
                     if ((recoveredValue301 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue302 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue303 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue302)) != ((java.lang.Object)(recoveredValue303))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue304 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue304));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue289)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue305 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue306 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue305)) != ((java.lang.Object)(recoveredValue306))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue307 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue307));
                           return;
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_uFE3C_ = 0.0D;
               double recoveredValue308 = ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_;
               boolean recoveredValue309 = java.lang.Double.isNaN((double)(recoveredValue308));
               if ((recoveredValue309 ? 1 : 0) == 0) {
                  com.spire.presentation.PortionFormatEx recoveredValue310 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue311 = recoveredValue310;
                  float recoveredValue312 = ((com.spire.presentation.PortionFormatEx)(recoveredValue310)).getScriptDistance();
                  boolean recoveredValue313 = java.lang.Float.isNaN((float)(recoveredValue312));
                  if ((recoveredValue313 ? 1 : 0) == 0) {
                     float recoveredValue314 = ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).getFontHeight();
                     boolean recoveredValue315 = java.lang.Float.isNaN((float)(recoveredValue314));
                     if ((recoveredValue315 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue316 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue317 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue316)) != ((java.lang.Object)(recoveredValue317))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue318 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue318));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue319 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue320 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue319)) != ((java.lang.Object)(recoveredValue320))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue321 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue321));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).setScriptDistance((float)(0.0F));
                     float recoveredValue322 = ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).getFontHeight();
                     boolean recoveredValue323 = java.lang.Float.isNaN((float)(recoveredValue322));
                     if ((recoveredValue323 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue324 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue325 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue324)) != ((java.lang.Object)(recoveredValue325))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue326 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue326));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue311)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue327 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue328 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue327)) != ((java.lang.Object)(recoveredValue328))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue329 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue329));
                           return;
                        }
                     }
                  }
               } else {
                  ((com.spire.presentation.TextParagraphProperties)(arg0)).spr_u2021_ = 0.0D;
                  com.spire.presentation.PortionFormatEx recoveredValue330 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getDefaultTextRangeProperties();
                  com.spire.presentation.PortionFormatEx recoveredValue331 = recoveredValue330;
                  float recoveredValue332 = ((com.spire.presentation.PortionFormatEx)(recoveredValue330)).getScriptDistance();
                  boolean recoveredValue333 = java.lang.Float.isNaN((float)(recoveredValue332));
                  if ((recoveredValue333 ? 1 : 0) == 0) {
                     float recoveredValue334 = ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).getFontHeight();
                     boolean recoveredValue335 = java.lang.Float.isNaN((float)(recoveredValue334));
                     if ((recoveredValue335 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue336 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue337 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue336)) != ((java.lang.Object)(recoveredValue337))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue338 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue338));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue339 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue340 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue339)) != ((java.lang.Object)(recoveredValue340))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue341 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue341));
                           return;
                        }
                     }
                  } else {
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).setScriptDistance((float)(0.0F));
                     float recoveredValue342 = ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).getFontHeight();
                     boolean recoveredValue343 = java.lang.Float.isNaN((float)(recoveredValue342));
                     if ((recoveredValue343 ? 1 : 0) == 0) {
                        com.spire.presentation.TriState recoveredValue344 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue345 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue344)) != ((java.lang.Object)(recoveredValue345))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue346 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue346));
                           return;
                        }
                     } else {
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue331)).setFontHeight((float)(18.0F));
                        com.spire.presentation.TriState recoveredValue347 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getHangingPunctuation();
                        com.spire.presentation.TriState recoveredValue348 = com.spire.presentation.TriState.NULL;
                        if (((java.lang.Object)(recoveredValue347)) != ((java.lang.Object)(recoveredValue348))) {
                           return;
                        } else {
                           com.spire.presentation.TriState recoveredValue349 = com.spire.presentation.TriState.TRUE;
                           ((com.spire.presentation.TextParagraphProperties)(arg0)).setHangingPunctuation((com.spire.presentation.TriState)(recoveredValue349));
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u2545__u258C_(com.spire.presentation.TextParagraphProperties arg0, com.spire.presentation.packages.sprney arg1, com.spire.presentation.packages.sprlny arg2) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.NumberedBulletStyle recoveredValue1 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle();
      com.spire.presentation.NumberedBulletStyle recoveredValue2 = com.spire.presentation.NumberedBulletStyle.NONE;
      if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue2))) {
         int[] recoveredValue3 = com.spire.presentation.packages.sprwmy.spr_u2031_;
         com.spire.presentation.TextBulletType recoveredValue4 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTextTextBulletType();
         int recoveredValue5 = ((com.spire.presentation.TextBulletType)(recoveredValue4)).ordinal();
         int recoveredValue6 = recoveredValue3[recoveredValue5];
         com.spire.presentation.packages.sprhgy recoveredValue69;
         joinrecoveredValue7: {
   switch (recoveredValue6) {
            case 1: {
            com.spire.presentation.packages.sprhgy recoveredValue9 = new com.spire.presentation.packages.sprhgy();
            com.spire.presentation.packages.sprhgy recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprzcy recoveredValue11 = ((com.spire.presentation.packages.sprhgy)(recoveredValue10)).spr_u2021__u2586_();
            com.spire.presentation.TriState recoveredValue12 = com.spire.presentation.TriState.TRUE;
            int recoveredValue13 = ((com.spire.presentation.TriState)(recoveredValue12)).getValue();
            ((com.spire.presentation.packages.sprzcy)(recoveredValue11)).spr_u2543__u2585_((int)(recoveredValue13));
            short recoveredValue14 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith();
            short recoveredValue15 = recoveredValue14;
            int recoveredValue20;
            joinrecoveredValue16: {
      if (recoveredValue14 >= 0) {
               recoveredValue20 = (int)(recoveredValue15);
               break joinrecoveredValue16;
            } else {
               int recoveredValue18 = 1;
               recoveredValue20 = (int)(recoveredValue18);
               break joinrecoveredValue16;
            }
            }
            com.spire.presentation.NumberedBulletStyle recoveredValue21 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle();
            byte recoveredValue22 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue21)).getValue();
            byte recoveredValue23 = recoveredValue22;
            com.spire.presentation.NumberedBulletStyle recoveredValue24 = com.spire.presentation.NumberedBulletStyle.NONE;
            byte recoveredValue25 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue24)).getValue();
            int recoveredValue32;
            joinrecoveredValue26: {
      if (recoveredValue22 != recoveredValue25) {
               recoveredValue32 = (int)(recoveredValue23);
               break joinrecoveredValue26;
            } else {
               com.spire.presentation.NumberedBulletStyle recoveredValue28 = com.spire.presentation.NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD;
               byte recoveredValue29 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue28)).getValue();
               byte recoveredValue30 = recoveredValue29;
               recoveredValue32 = (int)(recoveredValue30);
               break joinrecoveredValue26;
            }
            }
            if (recoveredValue20 != 1) {
               com.spire.presentation.packages.sprzcy recoveredValue33 = ((com.spire.presentation.packages.sprhgy)(recoveredValue10)).spr_u2021__u2586_();
               com.spire.presentation.packages.sprfey recoveredValue35 = new com.spire.presentation.packages.sprfey((int)(recoveredValue32), (short)((short)(recoveredValue20)));
               ((com.spire.presentation.packages.sprzcy)(recoveredValue33)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue35));
               recoveredValue69 = (com.spire.presentation.packages.sprhgy)(recoveredValue10);
               break joinrecoveredValue7;
            } else {
               com.spire.presentation.NumberedBulletStyle recoveredValue37 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
               byte recoveredValue38 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue37)).getValue();
               if (recoveredValue32 != recoveredValue38) {
                  com.spire.presentation.packages.sprzcy recoveredValue39 = ((com.spire.presentation.packages.sprhgy)(recoveredValue10)).spr_u2021__u2586_();
                  com.spire.presentation.packages.sprfey recoveredValue41 = new com.spire.presentation.packages.sprfey((int)(recoveredValue32), (short)((short)(recoveredValue20)));
                  ((com.spire.presentation.packages.sprzcy)(recoveredValue39)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue41));
                  recoveredValue69 = (com.spire.presentation.packages.sprhgy)(recoveredValue10);
                  break joinrecoveredValue7;
               } else {
                  recoveredValue69 = (com.spire.presentation.packages.sprhgy)(recoveredValue10);
                  break joinrecoveredValue7;
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprhgy recoveredValue45 = new com.spire.presentation.packages.sprhgy();
            com.spire.presentation.packages.sprhgy recoveredValue46 = recoveredValue45;
            com.spire.presentation.packages.sprzcy recoveredValue47 = ((com.spire.presentation.packages.sprhgy)(recoveredValue46)).spr_u2021__u2586_();
            com.spire.presentation.TriState recoveredValue48 = com.spire.presentation.TriState.TRUE;
            int recoveredValue49 = ((com.spire.presentation.TriState)(recoveredValue48)).getValue();
            ((com.spire.presentation.packages.sprzcy)(recoveredValue47)).spr_u2543__u2585_((int)(recoveredValue49));
            short recoveredValue50 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith();
            if (recoveredValue50 != 1) {
               com.spire.presentation.packages.sprzcy recoveredValue51 = ((com.spire.presentation.packages.sprhgy)(recoveredValue46)).spr_u2021__u2586_();
               com.spire.presentation.packages.sprfey recoveredValue56 = new com.spire.presentation.packages.sprfey((int)((((com.spire.presentation.NumberedBulletStyle)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle()))).getValue())), (short)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith())));
               ((com.spire.presentation.packages.sprzcy)(recoveredValue51)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue56));
               recoveredValue69 = (com.spire.presentation.packages.sprhgy)(recoveredValue46);
               break joinrecoveredValue7;
            } else {
               com.spire.presentation.NumberedBulletStyle recoveredValue58 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle();
               com.spire.presentation.NumberedBulletStyle recoveredValue59 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
               if (((java.lang.Object)(recoveredValue58)) != ((java.lang.Object)(recoveredValue59))) {
                  com.spire.presentation.packages.sprzcy recoveredValue60 = ((com.spire.presentation.packages.sprhgy)(recoveredValue46)).spr_u2021__u2586_();
                  com.spire.presentation.packages.sprfey recoveredValue65 = new com.spire.presentation.packages.sprfey((int)((((com.spire.presentation.NumberedBulletStyle)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle()))).getValue())), (short)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith())));
                  ((com.spire.presentation.packages.sprzcy)(recoveredValue60)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue65));
                  recoveredValue69 = (com.spire.presentation.packages.sprhgy)(recoveredValue46);
                  break joinrecoveredValue7;
               } else {
                  recoveredValue69 = (com.spire.presentation.packages.sprhgy)(recoveredValue46);
                  break joinrecoveredValue7;
               }
            }
            }
            case 3: default: {
            recoveredValue69 = (com.spire.presentation.packages.sprhgy)((com.spire.presentation.packages.sprhgy)(recoveredValue0));
            break joinrecoveredValue7;
            }
         }
         }
         boolean recoveredValue70 = ((com.spire.presentation.packages.sprlny)(arg2)).spr_u2581__u258D_();
         com.spire.presentation.packages.sprhgy recoveredValue78;
         joinrecoveredValue71: {
   if ((recoveredValue70 ? 1 : 0) == 0) {
            recoveredValue78 = (com.spire.presentation.packages.sprhgy)(recoveredValue69);
            break joinrecoveredValue71;
         } else {
            if (recoveredValue69 != null) {
               recoveredValue78 = (com.spire.presentation.packages.sprhgy)(recoveredValue69);
               break joinrecoveredValue71;
            } else {
               com.spire.presentation.packages.sprhgy recoveredValue75 = new com.spire.presentation.packages.sprhgy();
               com.spire.presentation.packages.sprhgy recoveredValue76 = recoveredValue75;
               recoveredValue78 = (com.spire.presentation.packages.sprhgy)(recoveredValue76);
               break joinrecoveredValue71;
            }
         }
         }
         joinrecoveredValue79: {
   if (recoveredValue78 == null) {
            
            break joinrecoveredValue79;
         } else {
            ((com.spire.presentation.packages.sprlny)(arg2)).spr_u2019__u258F_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.packages.sprqny recoveredValue81 = ((com.spire.presentation.packages.sprlny)(arg2)).spr_u222E__u258F_();
            com.spire.presentation.packages.sprqny recoveredValue82 = recoveredValue81;
            com.spire.presentation.packages.sprday recoveredValue83 = ((com.spire.presentation.packages.sprqny)(recoveredValue81)).spr_u250F__u2584_();
            com.spire.presentation.packages.sprchy recoveredValue84 = ((com.spire.presentation.packages.sprday)(recoveredValue83)).spr_u2440__u2587_();
            com.spire.presentation.packages.sprchy recoveredValue85 = recoveredValue84;
            ((com.spire.presentation.packages.sprchy)(recoveredValue85)).spr_u2587__u2584_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.packages.sprfcy recoveredValue86 = ((com.spire.presentation.packages.sprchy)(recoveredValue85)).spr_u258C__u2587_();
            int recoveredValue87 = ((com.spire.presentation.packages.sprfcy)(recoveredValue86)).spr_u21A0__u2586_((com.spire.presentation.packages.sprhgy)(recoveredValue78));
            byte recoveredValue88 = (byte)(recoveredValue87);
            java.lang.Byte recoveredValue89 = java.lang.Byte.valueOf((byte)(recoveredValue88));
            ((com.spire.presentation.packages.sprney)(arg1)).spr_u2514__u2586_((java.lang.Byte)(recoveredValue89));
            
            break joinrecoveredValue79;
         }
         }
         return;
      } else {
         boolean recoveredValue91 = ((com.spire.presentation.packages.sprlny)(arg2)).spr_u2581__u258D_();
         if ((recoveredValue91 ? 1 : 0) != 0) {
            int[] recoveredValue92 = com.spire.presentation.packages.sprwmy.spr_u2031_;
            com.spire.presentation.TextBulletType recoveredValue93 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTextTextBulletType();
            int recoveredValue94 = ((com.spire.presentation.TextBulletType)(recoveredValue93)).ordinal();
            int recoveredValue95 = recoveredValue92[recoveredValue94];
            com.spire.presentation.packages.sprhgy recoveredValue158;
            joinrecoveredValue96: {
      switch (recoveredValue95) {
               case 1: {
               com.spire.presentation.packages.sprhgy recoveredValue98 = new com.spire.presentation.packages.sprhgy();
               com.spire.presentation.packages.sprhgy recoveredValue99 = recoveredValue98;
               com.spire.presentation.packages.sprzcy recoveredValue100 = ((com.spire.presentation.packages.sprhgy)(recoveredValue99)).spr_u2021__u2586_();
               com.spire.presentation.TriState recoveredValue101 = com.spire.presentation.TriState.TRUE;
               int recoveredValue102 = ((com.spire.presentation.TriState)(recoveredValue101)).getValue();
               ((com.spire.presentation.packages.sprzcy)(recoveredValue100)).spr_u2543__u2585_((int)(recoveredValue102));
               short recoveredValue103 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith();
               short recoveredValue104 = recoveredValue103;
               int recoveredValue109;
               joinrecoveredValue105: {
         if (recoveredValue103 >= 0) {
                  recoveredValue109 = (int)(recoveredValue104);
                  break joinrecoveredValue105;
               } else {
                  int recoveredValue107 = 1;
                  recoveredValue109 = (int)(recoveredValue107);
                  break joinrecoveredValue105;
               }
               }
               com.spire.presentation.NumberedBulletStyle recoveredValue110 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle();
               byte recoveredValue111 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue110)).getValue();
               byte recoveredValue112 = recoveredValue111;
               com.spire.presentation.NumberedBulletStyle recoveredValue113 = com.spire.presentation.NumberedBulletStyle.NONE;
               byte recoveredValue114 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue113)).getValue();
               int recoveredValue121;
               joinrecoveredValue115: {
         if (recoveredValue111 != recoveredValue114) {
                  recoveredValue121 = (int)(recoveredValue112);
                  break joinrecoveredValue115;
               } else {
                  com.spire.presentation.NumberedBulletStyle recoveredValue117 = com.spire.presentation.NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD;
                  byte recoveredValue118 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue117)).getValue();
                  byte recoveredValue119 = recoveredValue118;
                  recoveredValue121 = (int)(recoveredValue119);
                  break joinrecoveredValue115;
               }
               }
               if (recoveredValue109 != 1) {
                  com.spire.presentation.packages.sprzcy recoveredValue122 = ((com.spire.presentation.packages.sprhgy)(recoveredValue99)).spr_u2021__u2586_();
                  com.spire.presentation.packages.sprfey recoveredValue124 = new com.spire.presentation.packages.sprfey((int)(recoveredValue121), (short)((short)(recoveredValue109)));
                  ((com.spire.presentation.packages.sprzcy)(recoveredValue122)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue124));
                  recoveredValue158 = (com.spire.presentation.packages.sprhgy)(recoveredValue99);
                  break joinrecoveredValue96;
               } else {
                  com.spire.presentation.NumberedBulletStyle recoveredValue126 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
                  byte recoveredValue127 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue126)).getValue();
                  if (recoveredValue121 != recoveredValue127) {
                     com.spire.presentation.packages.sprzcy recoveredValue128 = ((com.spire.presentation.packages.sprhgy)(recoveredValue99)).spr_u2021__u2586_();
                     com.spire.presentation.packages.sprfey recoveredValue130 = new com.spire.presentation.packages.sprfey((int)(recoveredValue121), (short)((short)(recoveredValue109)));
                     ((com.spire.presentation.packages.sprzcy)(recoveredValue128)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue130));
                     recoveredValue158 = (com.spire.presentation.packages.sprhgy)(recoveredValue99);
                     break joinrecoveredValue96;
                  } else {
                     recoveredValue158 = (com.spire.presentation.packages.sprhgy)(recoveredValue99);
                     break joinrecoveredValue96;
                  }
               }
               }
               case 2: {
               com.spire.presentation.packages.sprhgy recoveredValue134 = new com.spire.presentation.packages.sprhgy();
               com.spire.presentation.packages.sprhgy recoveredValue135 = recoveredValue134;
               com.spire.presentation.packages.sprzcy recoveredValue136 = ((com.spire.presentation.packages.sprhgy)(recoveredValue135)).spr_u2021__u2586_();
               com.spire.presentation.TriState recoveredValue137 = com.spire.presentation.TriState.TRUE;
               int recoveredValue138 = ((com.spire.presentation.TriState)(recoveredValue137)).getValue();
               ((com.spire.presentation.packages.sprzcy)(recoveredValue136)).spr_u2543__u2585_((int)(recoveredValue138));
               short recoveredValue139 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith();
               if (recoveredValue139 != 1) {
                  com.spire.presentation.packages.sprzcy recoveredValue140 = ((com.spire.presentation.packages.sprhgy)(recoveredValue135)).spr_u2021__u2586_();
                  com.spire.presentation.packages.sprfey recoveredValue145 = new com.spire.presentation.packages.sprfey((int)((((com.spire.presentation.NumberedBulletStyle)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle()))).getValue())), (short)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith())));
                  ((com.spire.presentation.packages.sprzcy)(recoveredValue140)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue145));
                  recoveredValue158 = (com.spire.presentation.packages.sprhgy)(recoveredValue135);
                  break joinrecoveredValue96;
               } else {
                  com.spire.presentation.NumberedBulletStyle recoveredValue147 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle();
                  com.spire.presentation.NumberedBulletStyle recoveredValue148 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
                  if (((java.lang.Object)(recoveredValue147)) != ((java.lang.Object)(recoveredValue148))) {
                     com.spire.presentation.packages.sprzcy recoveredValue149 = ((com.spire.presentation.packages.sprhgy)(recoveredValue135)).spr_u2021__u2586_();
                     com.spire.presentation.packages.sprfey recoveredValue154 = new com.spire.presentation.packages.sprfey((int)((((com.spire.presentation.NumberedBulletStyle)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle()))).getValue())), (short)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith())));
                     ((com.spire.presentation.packages.sprzcy)(recoveredValue149)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue154));
                     recoveredValue158 = (com.spire.presentation.packages.sprhgy)(recoveredValue135);
                     break joinrecoveredValue96;
                  } else {
                     recoveredValue158 = (com.spire.presentation.packages.sprhgy)(recoveredValue135);
                     break joinrecoveredValue96;
                  }
               }
               }
               case 3: default: {
               recoveredValue158 = (com.spire.presentation.packages.sprhgy)((com.spire.presentation.packages.sprhgy)(recoveredValue0));
               break joinrecoveredValue96;
               }
            }
            }
            boolean recoveredValue159 = ((com.spire.presentation.packages.sprlny)(arg2)).spr_u2581__u258D_();
            com.spire.presentation.packages.sprhgy recoveredValue167;
            joinrecoveredValue160: {
      if ((recoveredValue159 ? 1 : 0) == 0) {
               recoveredValue167 = (com.spire.presentation.packages.sprhgy)(recoveredValue158);
               break joinrecoveredValue160;
            } else {
               if (recoveredValue158 != null) {
                  recoveredValue167 = (com.spire.presentation.packages.sprhgy)(recoveredValue158);
                  break joinrecoveredValue160;
               } else {
                  com.spire.presentation.packages.sprhgy recoveredValue164 = new com.spire.presentation.packages.sprhgy();
                  com.spire.presentation.packages.sprhgy recoveredValue165 = recoveredValue164;
                  recoveredValue167 = (com.spire.presentation.packages.sprhgy)(recoveredValue165);
                  break joinrecoveredValue160;
               }
            }
            }
            joinrecoveredValue168: {
      if (recoveredValue167 == null) {
               
               break joinrecoveredValue168;
            } else {
               ((com.spire.presentation.packages.sprlny)(arg2)).spr_u2019__u258F_((boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprqny recoveredValue170 = ((com.spire.presentation.packages.sprlny)(arg2)).spr_u222E__u258F_();
               com.spire.presentation.packages.sprqny recoveredValue171 = recoveredValue170;
               com.spire.presentation.packages.sprday recoveredValue172 = ((com.spire.presentation.packages.sprqny)(recoveredValue170)).spr_u250F__u2584_();
               com.spire.presentation.packages.sprchy recoveredValue173 = ((com.spire.presentation.packages.sprday)(recoveredValue172)).spr_u2440__u2587_();
               com.spire.presentation.packages.sprchy recoveredValue174 = recoveredValue173;
               ((com.spire.presentation.packages.sprchy)(recoveredValue174)).spr_u2587__u2584_((boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprfcy recoveredValue175 = ((com.spire.presentation.packages.sprchy)(recoveredValue174)).spr_u258C__u2587_();
               int recoveredValue176 = ((com.spire.presentation.packages.sprfcy)(recoveredValue175)).spr_u21A0__u2586_((com.spire.presentation.packages.sprhgy)(recoveredValue167));
               byte recoveredValue177 = (byte)(recoveredValue176);
               java.lang.Byte recoveredValue178 = java.lang.Byte.valueOf((byte)(recoveredValue177));
               ((com.spire.presentation.packages.sprney)(arg1)).spr_u2514__u2586_((java.lang.Byte)(recoveredValue178));
               
               break joinrecoveredValue168;
            }
            }
            return;
         } else {
            com.spire.presentation.TextBulletType recoveredValue180 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTextTextBulletType();
            com.spire.presentation.TextBulletType recoveredValue181 = com.spire.presentation.TextBulletType.UN_DEFINED;
            if (!(((java.lang.Object)(recoveredValue180)) != ((java.lang.Object)(recoveredValue181)))) {
               return;
            }
            com.spire.presentation.TextBulletType recoveredValue182 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTextTextBulletType();
            com.spire.presentation.TextBulletType recoveredValue183 = com.spire.presentation.TextBulletType.NONE;
            if (!(((java.lang.Object)(recoveredValue182)) != ((java.lang.Object)(recoveredValue183)))) {
               return;
            }
            int[] recoveredValue184 = com.spire.presentation.packages.sprwmy.spr_u2031_;
            com.spire.presentation.TextBulletType recoveredValue185 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getTextTextBulletType();
            int recoveredValue186 = ((com.spire.presentation.TextBulletType)(recoveredValue185)).ordinal();
            int recoveredValue187 = recoveredValue184[recoveredValue186];
            com.spire.presentation.packages.sprhgy recoveredValue250;
            joinrecoveredValue188: {
      switch (recoveredValue187) {
               case 1: {
               com.spire.presentation.packages.sprhgy recoveredValue190 = new com.spire.presentation.packages.sprhgy();
               com.spire.presentation.packages.sprhgy recoveredValue191 = recoveredValue190;
               com.spire.presentation.packages.sprzcy recoveredValue192 = ((com.spire.presentation.packages.sprhgy)(recoveredValue191)).spr_u2021__u2586_();
               com.spire.presentation.TriState recoveredValue193 = com.spire.presentation.TriState.TRUE;
               int recoveredValue194 = ((com.spire.presentation.TriState)(recoveredValue193)).getValue();
               ((com.spire.presentation.packages.sprzcy)(recoveredValue192)).spr_u2543__u2585_((int)(recoveredValue194));
               short recoveredValue195 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith();
               short recoveredValue196 = recoveredValue195;
               int recoveredValue201;
               joinrecoveredValue197: {
         if (recoveredValue195 >= 0) {
                  recoveredValue201 = (int)(recoveredValue196);
                  break joinrecoveredValue197;
               } else {
                  int recoveredValue199 = 1;
                  recoveredValue201 = (int)(recoveredValue199);
                  break joinrecoveredValue197;
               }
               }
               com.spire.presentation.NumberedBulletStyle recoveredValue202 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle();
               byte recoveredValue203 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue202)).getValue();
               byte recoveredValue204 = recoveredValue203;
               com.spire.presentation.NumberedBulletStyle recoveredValue205 = com.spire.presentation.NumberedBulletStyle.NONE;
               byte recoveredValue206 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue205)).getValue();
               int recoveredValue213;
               joinrecoveredValue207: {
         if (recoveredValue203 != recoveredValue206) {
                  recoveredValue213 = (int)(recoveredValue204);
                  break joinrecoveredValue207;
               } else {
                  com.spire.presentation.NumberedBulletStyle recoveredValue209 = com.spire.presentation.NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD;
                  byte recoveredValue210 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue209)).getValue();
                  byte recoveredValue211 = recoveredValue210;
                  recoveredValue213 = (int)(recoveredValue211);
                  break joinrecoveredValue207;
               }
               }
               if (recoveredValue201 != 1) {
                  com.spire.presentation.packages.sprzcy recoveredValue214 = ((com.spire.presentation.packages.sprhgy)(recoveredValue191)).spr_u2021__u2586_();
                  com.spire.presentation.packages.sprfey recoveredValue216 = new com.spire.presentation.packages.sprfey((int)(recoveredValue213), (short)((short)(recoveredValue201)));
                  ((com.spire.presentation.packages.sprzcy)(recoveredValue214)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue216));
                  recoveredValue250 = (com.spire.presentation.packages.sprhgy)(recoveredValue191);
                  break joinrecoveredValue188;
               } else {
                  com.spire.presentation.NumberedBulletStyle recoveredValue218 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
                  byte recoveredValue219 = ((com.spire.presentation.NumberedBulletStyle)(recoveredValue218)).getValue();
                  if (recoveredValue213 != recoveredValue219) {
                     com.spire.presentation.packages.sprzcy recoveredValue220 = ((com.spire.presentation.packages.sprhgy)(recoveredValue191)).spr_u2021__u2586_();
                     com.spire.presentation.packages.sprfey recoveredValue222 = new com.spire.presentation.packages.sprfey((int)(recoveredValue213), (short)((short)(recoveredValue201)));
                     ((com.spire.presentation.packages.sprzcy)(recoveredValue220)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue222));
                     recoveredValue250 = (com.spire.presentation.packages.sprhgy)(recoveredValue191);
                     break joinrecoveredValue188;
                  } else {
                     recoveredValue250 = (com.spire.presentation.packages.sprhgy)(recoveredValue191);
                     break joinrecoveredValue188;
                  }
               }
               }
               case 2: {
               com.spire.presentation.packages.sprhgy recoveredValue226 = new com.spire.presentation.packages.sprhgy();
               com.spire.presentation.packages.sprhgy recoveredValue227 = recoveredValue226;
               com.spire.presentation.packages.sprzcy recoveredValue228 = ((com.spire.presentation.packages.sprhgy)(recoveredValue227)).spr_u2021__u2586_();
               com.spire.presentation.TriState recoveredValue229 = com.spire.presentation.TriState.TRUE;
               int recoveredValue230 = ((com.spire.presentation.TriState)(recoveredValue229)).getValue();
               ((com.spire.presentation.packages.sprzcy)(recoveredValue228)).spr_u2543__u2585_((int)(recoveredValue230));
               short recoveredValue231 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith();
               if (recoveredValue231 != 1) {
                  com.spire.presentation.packages.sprzcy recoveredValue232 = ((com.spire.presentation.packages.sprhgy)(recoveredValue227)).spr_u2021__u2586_();
                  com.spire.presentation.packages.sprfey recoveredValue237 = new com.spire.presentation.packages.sprfey((int)((((com.spire.presentation.NumberedBulletStyle)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle()))).getValue())), (short)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith())));
                  ((com.spire.presentation.packages.sprzcy)(recoveredValue232)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue237));
                  recoveredValue250 = (com.spire.presentation.packages.sprhgy)(recoveredValue227);
                  break joinrecoveredValue188;
               } else {
                  com.spire.presentation.NumberedBulletStyle recoveredValue239 = ((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle();
                  com.spire.presentation.NumberedBulletStyle recoveredValue240 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
                  if (((java.lang.Object)(recoveredValue239)) != ((java.lang.Object)(recoveredValue240))) {
                     com.spire.presentation.packages.sprzcy recoveredValue241 = ((com.spire.presentation.packages.sprhgy)(recoveredValue227)).spr_u2021__u2586_();
                     com.spire.presentation.packages.sprfey recoveredValue246 = new com.spire.presentation.packages.sprfey((int)((((com.spire.presentation.NumberedBulletStyle)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStyle()))).getValue())), (short)((((com.spire.presentation.TextParagraphProperties)(arg0)).getNumberedBulletStartWith())));
                     ((com.spire.presentation.packages.sprzcy)(recoveredValue241)).spr_u2522__u2586_((com.spire.presentation.packages.sprfey)(recoveredValue246));
                     recoveredValue250 = (com.spire.presentation.packages.sprhgy)(recoveredValue227);
                     break joinrecoveredValue188;
                  } else {
                     recoveredValue250 = (com.spire.presentation.packages.sprhgy)(recoveredValue227);
                     break joinrecoveredValue188;
                  }
               }
               }
               case 3: default: {
               recoveredValue250 = (com.spire.presentation.packages.sprhgy)((com.spire.presentation.packages.sprhgy)(recoveredValue0));
               break joinrecoveredValue188;
               }
            }
            }
            boolean recoveredValue251 = ((com.spire.presentation.packages.sprlny)(arg2)).spr_u2581__u258D_();
            com.spire.presentation.packages.sprhgy recoveredValue259;
            joinrecoveredValue252: {
      if ((recoveredValue251 ? 1 : 0) == 0) {
               recoveredValue259 = (com.spire.presentation.packages.sprhgy)(recoveredValue250);
               break joinrecoveredValue252;
            } else {
               if (recoveredValue250 != null) {
                  recoveredValue259 = (com.spire.presentation.packages.sprhgy)(recoveredValue250);
                  break joinrecoveredValue252;
               } else {
                  com.spire.presentation.packages.sprhgy recoveredValue256 = new com.spire.presentation.packages.sprhgy();
                  com.spire.presentation.packages.sprhgy recoveredValue257 = recoveredValue256;
                  recoveredValue259 = (com.spire.presentation.packages.sprhgy)(recoveredValue257);
                  break joinrecoveredValue252;
               }
            }
            }
            joinrecoveredValue260: {
      if (recoveredValue259 == null) {
               
               break joinrecoveredValue260;
            } else {
               ((com.spire.presentation.packages.sprlny)(arg2)).spr_u2019__u258F_((boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprqny recoveredValue262 = ((com.spire.presentation.packages.sprlny)(arg2)).spr_u222E__u258F_();
               com.spire.presentation.packages.sprqny recoveredValue263 = recoveredValue262;
               com.spire.presentation.packages.sprday recoveredValue264 = ((com.spire.presentation.packages.sprqny)(recoveredValue262)).spr_u250F__u2584_();
               com.spire.presentation.packages.sprchy recoveredValue265 = ((com.spire.presentation.packages.sprday)(recoveredValue264)).spr_u2440__u2587_();
               com.spire.presentation.packages.sprchy recoveredValue266 = recoveredValue265;
               ((com.spire.presentation.packages.sprchy)(recoveredValue266)).spr_u2587__u2584_((boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprfcy recoveredValue267 = ((com.spire.presentation.packages.sprchy)(recoveredValue266)).spr_u258C__u2587_();
               int recoveredValue268 = ((com.spire.presentation.packages.sprfcy)(recoveredValue267)).spr_u21A0__u2586_((com.spire.presentation.packages.sprhgy)(recoveredValue259));
               byte recoveredValue269 = (byte)(recoveredValue268);
               java.lang.Byte recoveredValue270 = java.lang.Byte.valueOf((byte)(recoveredValue269));
               ((com.spire.presentation.packages.sprney)(arg1)).spr_u2514__u2586_((java.lang.Byte)(recoveredValue270));
               
               break joinrecoveredValue260;
            }
            }
            return;
         }
      }
   }
}
