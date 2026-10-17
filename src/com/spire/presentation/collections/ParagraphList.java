package com.spire.presentation.collections;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.Cell;
import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.FieldType;
import com.spire.presentation.HyperlinkActionType;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.Presentation;
import com.spire.presentation.TextCapType;
import com.spire.presentation.TextFont;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TextStrikethroughType;
import com.spire.presentation.TextUnderlineType;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.packages.sprbmaa;
import com.spire.presentation.packages.sprbqba;
import com.spire.presentation.packages.sprckz;
import com.spire.presentation.packages.sprdkaa;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfsz;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprgmaa;
import com.spire.presentation.packages.sprheb;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.spridaa;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprleaa;
import com.spire.presentation.packages.sprlla;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprmzz;
import com.spire.presentation.packages.sprnhz;
import com.spire.presentation.packages.sprniga;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprtaaa;
import com.spire.presentation.packages.sprtbaa;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtmz;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprwaaa;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.sprywq;
import com.spire.presentation.packages.sprzyo;
import java.awt.Color;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class ParagraphList implements ISlideComponent, sprlla {
   public static char[] spr_u2022_;
   public static TextParagraphProperties spr_u00AE_ = new TextParagraphProperties();
   public sprwvn spr_u00A9_;
   private static sprvqz spr_u2019_;
   public static sprvqz spr_u00B6_;
   public sprxbca spr_u201C_;
   public static String[] spr_u2018_;
   private static final sprusca spr_u2020_;
   public static String[] spr_u2026_;
   private static sprvqz spr_u203C_;
   private long spr_u201D_ ;
   public static String[] spr_u2031_;

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) throws Exception {
      ParagraphEx paragraphex = null;
      PortionEx portionex = null;
      if (this.getCount() > 0) {
         if ((paragraphex = this.get(0)).getTextRanges().getCount() > 0) {
            portionex = paragraphex.getTextRanges().get(0);
         }

         this.clear();
      }

      int a;
      for (int k = a = 0; k < s.length(); k = a) {
         int ax;
         if ((ax = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(s, spr_u2022_, a)) < 0) {
            ax = s.length();
         }

         ParagraphEx paragraphex1 = null;
         ParagraphEx paragraphex4;

         label73: {
            try {
               paragraphex1 = new ParagraphEx();
            } catch (Exception exception) {
               paragraphex4 = paragraphex1;
               exception.printStackTrace();
               break label73;
            }

            paragraphex4 = paragraphex1;
         }

         paragraphex4.getTextRanges().append(new PortionEx(s.substring(a, a + (ax - a))));
         this.append(paragraphex1);
         a = ax + 1;
      }

      if (a == s.length()) {
         ParagraphEx paragraphex2;
         (paragraphex2 = new ParagraphEx()).getTextRanges().append(new PortionEx(""));
         this.append(paragraphex2);
      }

      if (this.getCount() == 0) {
         this.append(new ParagraphEx());
         this.get(0).getTextRanges().append(new PortionEx(""));
      }

      if (paragraphex != null) {
         if (portionex != null) {
            for (Object __recoveredObject127 : (Iterable)this) { ParagraphEx paragraphex5 = (ParagraphEx)__recoveredObject127;
               paragraphex5.spr_u258B__u2155_/* $VF was: spr▋⅕ */(paragraphex);

               Iterator ax;
               for (Iterator iterator2 = ax = paragraphex5.getTextRanges().iterator(); iterator2.hasNext(); iterator2 = ax) {
                  ((PortionEx)ax.next()).spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
               }
            }
         } else {
            Iterator iterator1;
            Iterator iterator3 = iterator1 = ((Iterable)this).iterator();

            while (iterator3.hasNext()) {
               ParagraphEx paragraphex3 = (ParagraphEx)iterator1.next();
               iterator3 = iterator1;
               paragraphex3.spr_u258B__u2155_/* $VF was: spr▋⅕ */(paragraphex);
            }
         }
      }
   }

   public int getCount() {
      return this.spr_u00A9_.size();
   }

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

   public void spr_u257E__u3004_/* $VF was: spr╾〄 */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      if (this.spr_u00A9_.size() == 0) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("p", s);
      } else {
         for (Object __recoveredObject178 : this.spr_u00A9_) { ParagraphEx paragraphex = (ParagraphEx)__recoveredObject178;
            sprhfr sprhfrx;
            sprhfr sprhfrx__local180_20 = sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("p", s);
            ((com.spire.presentation.ParagraphPropertiesEx)paragraphex).spr_u201D_.spr_u25A0__u3028_/* $VF was: spr■〨 */(sprhfrx__local180_20, "pPr", "http://schemas.openxmlformats.org/drawingml/2006/main", false);
            String a = sprhfrx__local180_20.spr_u25A0__u250E_/* $VF was: spr■┎ */();
            Iterator iterator = paragraphex.getTextRanges().iterator();

            label99:
            while (true) {
               Iterator iterator1 = iterator;

               while (iterator1.hasNext()) {
                  PortionEx portionex = (PortionEx)iterator.next();
                  if (!"".equals(portionex.spr_u2020_)) {
                     sprywq ax = new sprywq();
                     ax.spr_u253C__u253B_/* $VF was: spr┼┻ */(true);
                     ax.spr_u224B__u253B_/* $VF was: spr≋┻ */(portionex.spr_u2020_);
                     sprkgr axx = sprhfr.spr_u25D0__u253A_/* $VF was: spr◐┺ */()
                        .spr_u2026__u253B_/* $VF was: spr…┻ */(ax.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(0), true);
                     iterator1 = iterator;
                     sprhfrx__local180_20.spr_u2554__u253B_/* $VF was: spr╔┻ */(axx);
                     sprhfrx__local180_20.spr_u2515__u253B_/* $VF was: spr┕┻ */();
                  } else {
                     if (!portionex.spr_u251E__u2156_/* $VF was: spr┞⅖ */() && "".equals(portionex.spr_u2531__u3180_/* $VF was: spr┱ㆀ */())) {
                        continue label99;
                     }

                     if (!sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("|J").equals(portionex.spr_u2531__u3180_/* $VF was: spr┱ㆀ */())) {
                        String s2 = portionex.spr_u251E__u2156_/* $VF was: spr┞⅖ */() ? "fld" : "r";
                        String[] astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(portionex.spr_u2531__u3180_/* $VF was: spr┱ㆀ */(), '\u000b');

                        int ax;
                        for (int j = ax = 0; j < astring.length; j = ++ax) {
                           if (astring[ax] != null && astring[ax].equals(Character.toString('\u0016'))
                              || astring[ax].equals(sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".O"))) {
                              astring[ax] = "";
                           }

                           if (!"".equals(astring[ax]) || portionex.spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
                              sprhfr sprhfrxx = sprhfrx__local180_20.spr_u25A1__u253B_/* $VF was: spr□┻ */(s2, a);
                              if (portionex.spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
                                 sprhfrxx.spr_u2026__u253C_/* $VF was: spr…┼ */("id", "", portionex.getField().spr_u2590__u2157_/* $VF was: spr▐⅗ */());
                                 if (portionex.getField().getType() != null
                                    && portionex.getField().getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */() != null
                                    && portionex.getField().getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */().length() != 0) {
                                    sprhfrxx.spr_u25D1__u253A_/* $VF was: spr◑┺ */("type", "", portionex.getField().getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */(), null);
                                 }

                                 portionex.getField()
                                    .spr_u25A8__u2586_/* $VF was: spr▨▆ */()
                                    .spr_u25A0__u3028_/* $VF was: spr■〨 */(sprhfrxx, "pPr", sprhfrxx.spr_u25A0__u250E_/* $VF was: spr■┎ */(), false);
                              }

                              spr_u2102__u3004_/* $VF was: sprℂ〄 */(portionex.getFormat(), sprhfrxx, "rPr", !portionex.spr_u251E__u2156_/* $VF was: spr┞⅖ */());
                              sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("t", a).spr_u2517__u253B_/* $VF was: spr┗┻ */(astring[ax]);
                           }

                           if (ax < astring.length - 1) {
                              spr_u2102__u3004_/* $VF was: sprℂ〄 */(portionex.getFormat(), sprhfrx__local180_20.spr_u25A1__u253B_/* $VF was: spr□┻ */("br", a), "rPr", true);
                           }
                        }
                        continue label99;
                     }

                     iterator1 = iterator;
                  }
               }

               if (paragraphex.getTextRanges().getCount() > 0) {
                  PortionEx portionex1 = paragraphex.getTextRanges().get(paragraphex.getTextRanges().getCount() - 1);
                  if ("".equals(portionex1.spr_u2531__u3180_/* $VF was: spr┱ㆀ */())) {
                     spr_u2102__u3004_/* $VF was: sprℂ〄 */(portionex1.getFormat(), sprhfrx__local180_20, "endParaRPr", false);
                  }
               }
               break;
            }
         }
      }
   }

   public int spr_u203C__u3020_/* $VF was: spr‼〠 */(ParagraphEx paragraphex) {
      return sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, paragraphex.spr_u2031_) ? this.spr_u00A9_.indexOf(paragraphex) : -1;
   }

   public void spr_u251D__u3004_/* $VF was: spr┝〄 */(String s, sprckz sprckz, String s1) throws DocumentEditException {
      sprnhz sprnhz = new sprnhz(this, sprckz, s1);
      if (s.startsWith(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("ﺵ"))) {
         s = s.replace(sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ﺰ"), "");
      }

      char[] achar = s.toCharArray();
      sprnhz.spr_u233A__u2595_/* $VF was: spr⌺▕ */(achar, 0, achar.length);
   }

   public void spr_u2544__u3004_/* $VF was: spr╄〄 */(PortionEx portionex, ParagraphEx paragraphex, TextParagraphProperties[] atextparagraphproperties) {
      float a = this.spr_u215F__u3004_/* $VF was: spr⅟〄 */(paragraphex);
      if (Float.isNaN(portionex.getFormat().getFontHeight())) {
         portionex.getFormat().setFontHeight(a);
      }

      TextFont textfont = null;
      TextFont textfont1 = null;
      ParagraphEx paragraphex1;
      if (paragraphex.getDefaultCharacterProperties().getLatinFont() != null) {
         paragraphex1 = paragraphex;
         textfont = paragraphex.getDefaultCharacterProperties().getLatinFont();
      } else {
         if (atextparagraphproperties[paragraphex.getDepth()].spr_u00B6_.getLatinFont() != null) {
            textfont = atextparagraphproperties[paragraphex.getDepth()].spr_u00B6_.getLatinFont();
         }

         paragraphex1 = paragraphex;
      }

      PortionEx portionex1;
      if (paragraphex1.getDefaultCharacterProperties().getEastAsianFont() != null) {
         textfont1 = paragraphex.getDefaultCharacterProperties().getEastAsianFont();
         portionex1 = portionex;
      } else {
         if (atextparagraphproperties[paragraphex.getDepth()].spr_u00B6_.getEastAsianFont() != null) {
            textfont1 = atextparagraphproperties[paragraphex.getDepth()].spr_u00B6_.getEastAsianFont();
         }

         portionex1 = portionex;
      }

      if (portionex1.getFormat().getLatinFont() == null) {
         portionex.getFormat().setLatinFont(textfont);
      }

      if (portionex.getFormat().getEastAsianFont() == null) {
         portionex.getFormat().setEastAsianFont(textfont1);
      }

      FillFormatType fillformattype = FillFormatType.UN_DEFINED;
      Color color = Color.black;
      if (portionex.getFormat().getFill().getFillType() == FillFormatType.UN_DEFINED) {
         PortionEx portionex2;
         if (paragraphex.getDefaultCharacterProperties().getFormat().getFill().getFillType() != FillFormatType.UN_DEFINED) {
            fillformattype = paragraphex.getDefaultCharacterProperties().getFormat().getFill().getFillType();
            color = paragraphex.getDefaultCharacterProperties().getFormat().getFill().getSolidColor().getColor();
            portionex2 = portionex;
         } else {
            label62: {
               if (fillformattype == FillFormatType.UN_DEFINED) {
                  fillformattype = atextparagraphproperties[paragraphex.getDepth()].spr_u00B6_.getFill().getFillType();
                  ColorFormat ax;
                  if ((ax = atextparagraphproperties[paragraphex.getDepth()].spr_u00B6_.getFill().getSolidColor()).getColorType() == ColorType.SCHEME
                     && ax.getSchemeColor().getValue() == SchemeColor.STYLE_COLOR.getValue()
                     && atextparagraphproperties[paragraphex.getDepth()].spr_u00AE_ != null) {
                     color = sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(atextparagraphproperties[paragraphex.getDepth()].spr_u00AE_);
                     portionex2 = portionex;
                     break label62;
                  }

                  color = atextparagraphproperties[paragraphex.getDepth()].spr_u00B6_.getFill().getSolidColor().getColor();
               }

               portionex2 = portionex;
            }
         }

         portionex2.getFormat().getFill().setFillType(fillformattype);
         portionex.getFormat().getFill().getSolidColor().setColor(color);
      }
   }

   @Override
   public void spr_u00B6__u2026_/* $VF was: spr¶… */(Object object) {
      this.spr_u2102__u2109_/* $VF was: sprℂ℉ */((ParagraphEx)object);
   }

   public int append(ParagraphCollection paragraphcollection) {
      int a = this.getCount();
      if (paragraphcollection.getCount() != 0 && (paragraphcollection.getCount() != 1 || paragraphcollection.get(0).spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length() != 0)) {
         int ax;
         if ((ax = (this.spr_u00A9_.size() + paragraphcollection.getCount() & -16) + 16) > this.spr_u00A9_.spr_u232D__u2507_/* $VF was: spr⌭┇ */()) {
            this.spr_u00A9_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(ax);
         }

         Iterator axx;
         Iterator iterator1 = axx = paragraphcollection.iterator();

         while (iterator1.hasNext()) {
            ParagraphEx paragraphex = (ParagraphEx)axx.next();
            ParagraphEx paragraphex1 = null;
            ParagraphEx paragraphex2;

            label31: {
               try {
                  paragraphex1 = new ParagraphEx(paragraphex);
               } catch (DocumentEditException documenteditexception) {
                  paragraphex2 = paragraphex1;
                  documenteditexception.printStackTrace();
                  break label31;
               } catch (Exception exception) {
                  paragraphex2 = paragraphex1;
                  exception.printStackTrace();
                  break label31;
               }

               paragraphex2 = paragraphex1;
            }

            ((com.spire.presentation.ParagraphPropertiesEx)paragraphex2).spr_u2031_ = this;
            iterator1 = axx;
            this.spr_u3004__u2109_/* $VF was: spr〄℉ */(paragraphex1);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_, paragraphex1);
         }

         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
         return a;
      } else {
         return -1;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2102__u3004_(com.spire.presentation.PortionFormatEx arg0, com.spire.presentation.packages.sprhfr arg1, java.lang.String arg2, boolean arg3) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      java.lang.String recoveredValue0 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      java.lang.String recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u251F__u3028_();
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u00AC__u253B_((java.lang.String)(arg2), (java.lang.String)(recoveredValue1));
         return;
      }
      com.spire.presentation.packages.sprhfr recoveredValue3 = ((com.spire.presentation.packages.sprhfr)(arg1)).spr_u21AE__u253B_((java.lang.String)(arg2), (java.lang.String)(arg2), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprhfr recoveredValue4 = recoveredValue3;
      com.spire.presentation.TextLineFormat recoveredValue5 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextLineFormat();
      java.lang.String recoveredValue6 = "ln";
      ((com.spire.presentation.TextLineFormat)(recoveredValue5)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue4), (java.lang.String)(recoveredValue6));
      com.spire.presentation.drawing.FillFormat recoveredValue7 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
      ((com.spire.presentation.drawing.FillFormat)(recoveredValue7)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue4));
      com.spire.presentation.drawing.EffectDag recoveredValue8 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_uFE3B_;
      ((com.spire.presentation.drawing.EffectDag)(recoveredValue8)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue4));
      com.spire.presentation.drawing.ColorFormat recoveredValue9 = ((com.spire.presentation.PortionFormatEx)(arg0)).getHighlightColor();
      java.lang.String recoveredValue10 = "highlight";
      com.spire.presentation.packages.sprhfr recoveredValue11 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue9)).spr_u2447__u2557_((com.spire.presentation.packages.sprhfr)(recoveredValue4), (java.lang.String)(recoveredValue10), (boolean)(((0 & 1) != 0)));
      int[] recoveredValue12 = com.spire.presentation.packages.sprbqba.spr_u2031_;
      com.spire.presentation.TriState recoveredValue13 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u2154__u2156_();
      int recoveredValue14 = ((com.spire.presentation.TriState)(recoveredValue13)).ordinal();
      int recoveredValue15 = recoveredValue12[recoveredValue14];
      joinrecoveredValue16: {
switch ((int)(recoveredValue15)) {
         case 1: default: {
         
         break joinrecoveredValue16;
         }
         case 2: {
         com.spire.presentation.packages.sprhfr recoveredValue19 = (com.spire.presentation.packages.sprhfr)(recoveredValue4);
         loopExitrecoveredValue18: {
   looprecoveredValue20: while (true) {
            java.lang.String recoveredValue21 = "uLnTx";
            com.spire.presentation.packages.sprhfr recoveredValue22 = ((com.spire.presentation.packages.sprhfr)(recoveredValue19)).spr_u25A1__u253B_((java.lang.String)(recoveredValue21), (java.lang.String)(recoveredValue1));
            
            break loopExitrecoveredValue18;
         }
         }
         
         break joinrecoveredValue16;
         }
         case 3: {
         com.spire.presentation.TextLineFormat recoveredValue25 = ((com.spire.presentation.PortionFormatEx)(arg0)).getUnderlineFormat();
         java.lang.String recoveredValue26 = "uLn";
         ((com.spire.presentation.TextLineFormat)(recoveredValue25)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue4), (java.lang.String)(recoveredValue26));
         
         break joinrecoveredValue16;
         }
      }
      }
      int[] recoveredValue28 = com.spire.presentation.packages.sprbqba.spr_u2031_;
      com.spire.presentation.TriState recoveredValue29 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u2506__u2156_();
      int recoveredValue30 = ((com.spire.presentation.TriState)(recoveredValue29)).ordinal();
      int recoveredValue31 = recoveredValue28[recoveredValue30];
      com.spire.presentation.packages.sprhfr recoveredValue46;
      joinrecoveredValue32: {
switch ((int)(recoveredValue31)) {
         case 1: default: {
         recoveredValue46 = (com.spire.presentation.packages.sprhfr)(recoveredValue4);
         break joinrecoveredValue32;
         }
         case 2: {
         com.spire.presentation.packages.sprhfr recoveredValue35 = (com.spire.presentation.packages.sprhfr)(recoveredValue4);
         com.spire.presentation.packages.sprhfr recoveredValue40;
         loopExitrecoveredValue34: {
   looprecoveredValue36: while (true) {
            java.lang.String recoveredValue37 = "uFillTx";
            com.spire.presentation.packages.sprhfr recoveredValue38 = ((com.spire.presentation.packages.sprhfr)(recoveredValue35)).spr_u25A1__u253B_((java.lang.String)(recoveredValue37), (java.lang.String)(recoveredValue1));
            recoveredValue40 = (com.spire.presentation.packages.sprhfr)(recoveredValue35);
            break loopExitrecoveredValue34;
         }
         }
         recoveredValue46 = (com.spire.presentation.packages.sprhfr)(recoveredValue40);
         break joinrecoveredValue32;
         }
         case 3: {
         com.spire.presentation.drawing.FillFormat recoveredValue42 = ((com.spire.presentation.PortionFormatEx)(arg0)).getUnderlineFill();
         java.lang.String recoveredValue43 = "uFill";
         com.spire.presentation.packages.sprhfr recoveredValue44 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue43), (java.lang.String)(recoveredValue1));
         ((com.spire.presentation.drawing.FillFormat)(recoveredValue42)).spr_u2021__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue44));
         recoveredValue46 = (com.spire.presentation.packages.sprhfr)(recoveredValue4);
         break joinrecoveredValue32;
         }
      }
      }
      java.lang.String recoveredValue47 = "kumimoji";
      java.lang.String recoveredValue48 = "";
      com.spire.presentation.TriState recoveredValue49 = ((com.spire.presentation.PortionFormatEx)(arg0)).getKumimoji();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue46)).spr_u3004__u253B_((java.lang.String)(recoveredValue47), (java.lang.String)(recoveredValue48), (com.spire.presentation.TriState)(recoveredValue49));
      java.lang.String recoveredValue50 = "altLang";
      java.lang.String recoveredValue51 = "lang";
      java.lang.String recoveredValue52 = "";
      java.lang.String recoveredValue53 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLanguage();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25D1__u253A_((java.lang.String)(recoveredValue51), (java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue53), (java.lang.String)(null));
      java.lang.String recoveredValue54 = "";
      java.lang.String recoveredValue55 = ((com.spire.presentation.PortionFormatEx)(arg0)).getAlternativeLanguage();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25D1__u253A_((java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue54), (java.lang.String)(recoveredValue55), (java.lang.String)(null));
      float recoveredValue56 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFontHeight();
      int recoveredValue57 = (recoveredValue56 > 0.0F ? 1 : recoveredValue56 == 0.0F ? 0 : -1);
      joinrecoveredValue58: {
if (recoveredValue57 <= 0) {
         
         break joinrecoveredValue58;
      } else {
         java.lang.String recoveredValue60 = "sz";
         java.lang.String recoveredValue61 = "";
         float recoveredValue62 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFontHeight();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u2019__u253B_((java.lang.String)(recoveredValue60), (java.lang.String)(recoveredValue61), (float)(recoveredValue62), (float)(java.lang.Float.intBitsToFloat(2143289344)));
         
         break joinrecoveredValue58;
      }
      }
      java.lang.String recoveredValue64 = "i";
      java.lang.String recoveredValue65 = "b";
      java.lang.String recoveredValue66 = "";
      com.spire.presentation.TriState recoveredValue67 = ((com.spire.presentation.PortionFormatEx)(arg0)).isBold();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u3004__u253B_((java.lang.String)(recoveredValue65), (java.lang.String)(recoveredValue66), (com.spire.presentation.TriState)(recoveredValue67));
      java.lang.String recoveredValue68 = "";
      com.spire.presentation.TriState recoveredValue69 = ((com.spire.presentation.PortionFormatEx)(arg0)).isItalic();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u3004__u253B_((java.lang.String)(recoveredValue64), (java.lang.String)(recoveredValue68), (com.spire.presentation.TriState)(recoveredValue69));
      com.spire.presentation.TextUnderlineType recoveredValue70 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextUnderlineType();
      com.spire.presentation.TextUnderlineType recoveredValue71 = com.spire.presentation.TextUnderlineType.UN_DEFINED;
      joinrecoveredValue72: {
if (((java.lang.Object)(recoveredValue70)) == ((java.lang.Object)(recoveredValue71))) {
         
         break joinrecoveredValue72;
      } else {
         java.lang.String recoveredValue74 = "u";
         java.lang.String recoveredValue75 = "";
         com.spire.presentation.packages.sprvqz recoveredValue76 = com.spire.presentation.collections.ParagraphList.spr_u00B6_;
         com.spire.presentation.TextUnderlineType recoveredValue77 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextUnderlineType();
         byte recoveredValue78 = ((com.spire.presentation.TextUnderlineType)(recoveredValue77)).getValue();
         java.lang.String recoveredValue79 = ((com.spire.presentation.packages.sprvqz)(recoveredValue76)).spr_u2534_((int)(recoveredValue78));
         ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u250F__u253B_((java.lang.String)(recoveredValue74), (java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue79));
         
         break joinrecoveredValue72;
      }
      }
      com.spire.presentation.TextStrikethroughType recoveredValue81 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextStrikethroughType();
      com.spire.presentation.TextStrikethroughType recoveredValue82 = com.spire.presentation.TextStrikethroughType.UN_DEFINED;
      joinrecoveredValue83: {
if (((java.lang.Object)(recoveredValue81)) == ((java.lang.Object)(recoveredValue82))) {
         
         break joinrecoveredValue83;
      } else {
         java.lang.String recoveredValue85 = "strike";
         java.lang.String recoveredValue86 = "";
         com.spire.presentation.packages.sprvqz recoveredValue87 = com.spire.presentation.collections.ParagraphList.spr_u2019_;
         com.spire.presentation.TextStrikethroughType recoveredValue88 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextStrikethroughType();
         byte recoveredValue89 = ((com.spire.presentation.TextStrikethroughType)(recoveredValue88)).getValue();
         java.lang.String recoveredValue90 = ((com.spire.presentation.packages.sprvqz)(recoveredValue87)).spr_u2534_((int)(recoveredValue89));
         ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u250F__u253B_((java.lang.String)(recoveredValue85), (java.lang.String)(recoveredValue86), (java.lang.String)(recoveredValue90));
         
         break joinrecoveredValue83;
      }
      }
      java.lang.String recoveredValue92 = "kern";
      java.lang.String recoveredValue93 = "";
      float recoveredValue94 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFontMinSize();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u2019__u253B_((java.lang.String)(recoveredValue92), (java.lang.String)(recoveredValue93), (float)(recoveredValue94), (float)(java.lang.Float.intBitsToFloat(2143289344)));
      com.spire.presentation.TextCapType recoveredValue95 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextCapType();
      com.spire.presentation.TextCapType recoveredValue96 = com.spire.presentation.TextCapType.UN_DEFINED;
      joinrecoveredValue97: {
if (((java.lang.Object)(recoveredValue95)) == ((java.lang.Object)(recoveredValue96))) {
         
         break joinrecoveredValue97;
      } else {
         java.lang.String recoveredValue99 = "cap";
         java.lang.String recoveredValue100 = "";
         com.spire.presentation.packages.sprvqz recoveredValue101 = com.spire.presentation.collections.ParagraphList.spr_u203C_;
         com.spire.presentation.TextCapType recoveredValue102 = ((com.spire.presentation.PortionFormatEx)(arg0)).getTextCapType();
         byte recoveredValue103 = ((com.spire.presentation.TextCapType)(recoveredValue102)).getValue();
         java.lang.String recoveredValue104 = ((com.spire.presentation.packages.sprvqz)(recoveredValue101)).spr_u2534_((int)(recoveredValue103));
         ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u250F__u253B_((java.lang.String)(recoveredValue99), (java.lang.String)(recoveredValue100), (java.lang.String)(recoveredValue104));
         
         break joinrecoveredValue97;
      }
      }
      java.lang.String recoveredValue106 = "sym";
      java.lang.String recoveredValue107 = "cs";
      java.lang.String recoveredValue108 = "ea";
      java.lang.String recoveredValue109 = "latin";
      java.lang.String recoveredValue110 = "bmk";
      java.lang.String recoveredValue111 = "smtId";
      java.lang.String recoveredValue112 = "smtClean";
      java.lang.String recoveredValue113 = "dirty";
      java.lang.String recoveredValue114 = "noProof";
      java.lang.String recoveredValue115 = "baseline";
      java.lang.String recoveredValue116 = "normalizeH";
      java.lang.String recoveredValue117 = "spc";
      java.lang.String recoveredValue118 = "";
      float recoveredValue119 = ((com.spire.presentation.PortionFormatEx)(arg0)).getLineSpacing();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u2019__u253B_((java.lang.String)(recoveredValue117), (java.lang.String)(recoveredValue118), (float)(recoveredValue119), (float)(java.lang.Float.intBitsToFloat(2143289344)));
      java.lang.String recoveredValue120 = "";
      com.spire.presentation.TriState recoveredValue121 = ((com.spire.presentation.PortionFormatEx)(arg0)).getNormaliseHeight();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u3004__u253B_((java.lang.String)(recoveredValue116), (java.lang.String)(recoveredValue120), (com.spire.presentation.TriState)(recoveredValue121));
      java.lang.String recoveredValue122 = "";
      float recoveredValue123 = ((com.spire.presentation.PortionFormatEx)(arg0)).getScriptDistance();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u2013__u253C_((java.lang.String)(recoveredValue115), (java.lang.String)(recoveredValue122), (float)(recoveredValue123), (float)(java.lang.Float.intBitsToFloat(2143289344)));
      java.lang.String recoveredValue124 = "";
      com.spire.presentation.TriState recoveredValue125 = ((com.spire.presentation.PortionFormatEx)(arg0)).getNoProofing();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u3004__u253B_((java.lang.String)(recoveredValue114), (java.lang.String)(recoveredValue124), (com.spire.presentation.TriState)(recoveredValue125));
      java.lang.String recoveredValue126 = "";
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u258B__u253A_((java.lang.String)(recoveredValue113), (java.lang.String)(recoveredValue126), (boolean)(arg3), (boolean)(((0 & 1) != 0)));
      java.lang.String recoveredValue127 = "";
      boolean recoveredValue128 = ((com.spire.presentation.PortionFormatEx)(arg0)).getSmartTagClean();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u258B__u253A_((java.lang.String)(recoveredValue112), (java.lang.String)(recoveredValue127), (boolean)(recoveredValue128), (boolean)(((1 & 1) != 0)));
      java.lang.String recoveredValue129 = "";
      long recoveredValue130 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u233B__u2156_();
      long recoveredValue131 = (recoveredValue130 & 4294967295L);
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u2512__u253B_((java.lang.String)(recoveredValue111), (java.lang.String)(recoveredValue129), (long)(recoveredValue131), (long)(0L));
      java.lang.String recoveredValue132 = "";
      java.lang.String recoveredValue133 = ((com.spire.presentation.PortionFormatEx)(arg0)).getBookmarkId();
      ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25D1__u253A_((java.lang.String)(recoveredValue110), (java.lang.String)(recoveredValue132), (java.lang.String)(recoveredValue133), (java.lang.String)(null));
      com.spire.presentation.TextFont recoveredValue134 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u2031_;
      com.spire.presentation.collections.ParagraphList.spr_u215C__u2109_((com.spire.presentation.packages.sprhfr)(recoveredValue4), (java.lang.String)(recoveredValue109), (java.lang.String)(recoveredValue1), (com.spire.presentation.TextFont)(recoveredValue134));
      com.spire.presentation.TextFont recoveredValue135 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u2030_;
      com.spire.presentation.collections.ParagraphList.spr_u215C__u2109_((com.spire.presentation.packages.sprhfr)(recoveredValue4), (java.lang.String)(recoveredValue108), (java.lang.String)(recoveredValue1), (com.spire.presentation.TextFont)(recoveredValue135));
      com.spire.presentation.TextFont recoveredValue136 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u2122_;
      com.spire.presentation.collections.ParagraphList.spr_u215C__u2109_((com.spire.presentation.packages.sprhfr)(recoveredValue4), (java.lang.String)(recoveredValue107), (java.lang.String)(recoveredValue1), (com.spire.presentation.TextFont)(recoveredValue136));
      com.spire.presentation.TextFont recoveredValue137 = ((com.spire.presentation.PortionFormatEx)(arg0)).spr_u2023_;
      com.spire.presentation.collections.ParagraphList.spr_u215C__u2109_((com.spire.presentation.packages.sprhfr)(recoveredValue4), (java.lang.String)(recoveredValue106), (java.lang.String)(recoveredValue1), (com.spire.presentation.TextFont)(recoveredValue137));
      com.spire.presentation.ClickHyperlink recoveredValue138 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
      joinrecoveredValue139: {
if (recoveredValue138 == null) {
         
         break joinrecoveredValue139;
      } else {
         com.spire.presentation.ClickHyperlink recoveredValue141 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
         com.spire.presentation.HyperlinkActionType recoveredValue142 = ((com.spire.presentation.ClickHyperlink)(recoveredValue141)).getActionType();
         com.spire.presentation.HyperlinkActionType recoveredValue143 = com.spire.presentation.HyperlinkActionType.HYPERLINK;
         if (((java.lang.Object)(recoveredValue142)) != ((java.lang.Object)(recoveredValue143))) {
            com.spire.presentation.ClickHyperlink recoveredValue144 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
            com.spire.presentation.HyperlinkActionType recoveredValue145 = ((com.spire.presentation.ClickHyperlink)(recoveredValue144)).getActionType();
            com.spire.presentation.HyperlinkActionType recoveredValue146 = com.spire.presentation.HyperlinkActionType.GOTO_SLIDE;
            if (((java.lang.Object)(recoveredValue145)) == ((java.lang.Object)(recoveredValue146))) {
               java.lang.String recoveredValue147 = "hlinkClick";
               com.spire.presentation.packages.sprhfr recoveredValue148 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue147), (java.lang.String)(recoveredValue1));
               com.spire.presentation.packages.sprhfr recoveredValue149 = recoveredValue148;
               com.spire.presentation.drawing.FillFormat recoveredValue150 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue151 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue150)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue152 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
               joinrecoveredValue153: {
         if (((java.lang.Object)(recoveredValue151)) == ((java.lang.Object)(recoveredValue152))) {
                  
                  break joinrecoveredValue153;
               } else {
                  com.spire.presentation.drawing.FillFormat recoveredValue155 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                  boolean recoveredValue156 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue155)).spr_u00AE_;
                  if ((recoveredValue156 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue153;
                  } else {
                     com.spire.presentation.ClickHyperlink recoveredValue158 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                     ((com.spire.presentation.ClickHyperlink)(recoveredValue158)).spr_u2023_ = ((1 & 1) != 0);
                     
                     break joinrecoveredValue153;
                  }
               }
               }
               com.spire.presentation.ClickHyperlink recoveredValue160 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
               ((com.spire.presentation.ClickHyperlink)(recoveredValue160)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue149));
               
               break joinrecoveredValue139;
            } else {
               com.spire.presentation.ClickHyperlink recoveredValue162 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
               com.spire.presentation.HyperlinkActionType recoveredValue163 = ((com.spire.presentation.ClickHyperlink)(recoveredValue162)).getActionType();
               com.spire.presentation.HyperlinkActionType recoveredValue164 = com.spire.presentation.HyperlinkActionType.GOTO_LAST_SLIDE;
               if (((java.lang.Object)(recoveredValue163)) == ((java.lang.Object)(recoveredValue164))) {
                  java.lang.String recoveredValue165 = "hlinkClick";
                  com.spire.presentation.packages.sprhfr recoveredValue166 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue165), (java.lang.String)(recoveredValue1));
                  com.spire.presentation.packages.sprhfr recoveredValue167 = recoveredValue166;
                  com.spire.presentation.drawing.FillFormat recoveredValue168 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                  com.spire.presentation.drawing.FillFormatType recoveredValue169 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue168)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue170 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                  joinrecoveredValue171: {
            if (((java.lang.Object)(recoveredValue169)) == ((java.lang.Object)(recoveredValue170))) {
                     
                     break joinrecoveredValue171;
                  } else {
                     com.spire.presentation.drawing.FillFormat recoveredValue173 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                     boolean recoveredValue174 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue173)).spr_u00AE_;
                     if ((recoveredValue174 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue171;
                     } else {
                        com.spire.presentation.ClickHyperlink recoveredValue176 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                        ((com.spire.presentation.ClickHyperlink)(recoveredValue176)).spr_u2023_ = ((1 & 1) != 0);
                        
                        break joinrecoveredValue171;
                     }
                  }
                  }
                  com.spire.presentation.ClickHyperlink recoveredValue178 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                  ((com.spire.presentation.ClickHyperlink)(recoveredValue178)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue167));
                  
                  break joinrecoveredValue139;
               } else {
                  com.spire.presentation.ClickHyperlink recoveredValue180 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                  com.spire.presentation.HyperlinkActionType recoveredValue181 = ((com.spire.presentation.ClickHyperlink)(recoveredValue180)).getActionType();
                  com.spire.presentation.HyperlinkActionType recoveredValue182 = com.spire.presentation.HyperlinkActionType.OPEN_PRESENTATION;
                  if (((java.lang.Object)(recoveredValue181)) == ((java.lang.Object)(recoveredValue182))) {
                     java.lang.String recoveredValue183 = "hlinkClick";
                     com.spire.presentation.packages.sprhfr recoveredValue184 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue183), (java.lang.String)(recoveredValue1));
                     com.spire.presentation.packages.sprhfr recoveredValue185 = recoveredValue184;
                     com.spire.presentation.drawing.FillFormat recoveredValue186 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue187 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue186)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue188 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                     joinrecoveredValue189: {
               if (((java.lang.Object)(recoveredValue187)) == ((java.lang.Object)(recoveredValue188))) {
                        
                        break joinrecoveredValue189;
                     } else {
                        com.spire.presentation.drawing.FillFormat recoveredValue191 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                        boolean recoveredValue192 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue191)).spr_u00AE_;
                        if ((recoveredValue192 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue189;
                        } else {
                           com.spire.presentation.ClickHyperlink recoveredValue194 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                           ((com.spire.presentation.ClickHyperlink)(recoveredValue194)).spr_u2023_ = ((1 & 1) != 0);
                           
                           break joinrecoveredValue189;
                        }
                     }
                     }
                     com.spire.presentation.ClickHyperlink recoveredValue196 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                     ((com.spire.presentation.ClickHyperlink)(recoveredValue196)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue185));
                     
                     break joinrecoveredValue139;
                  } else {
                     com.spire.presentation.ClickHyperlink recoveredValue198 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                     com.spire.presentation.HyperlinkActionType recoveredValue199 = ((com.spire.presentation.ClickHyperlink)(recoveredValue198)).getActionType();
                     com.spire.presentation.HyperlinkActionType recoveredValue200 = com.spire.presentation.HyperlinkActionType.OPEN_FILE;
                     if (((java.lang.Object)(recoveredValue199)) != ((java.lang.Object)(recoveredValue200))) {
                        
                        break joinrecoveredValue139;
                     } else {
                        java.lang.String recoveredValue202 = "hlinkClick";
                        com.spire.presentation.packages.sprhfr recoveredValue203 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue202), (java.lang.String)(recoveredValue1));
                        com.spire.presentation.packages.sprhfr recoveredValue204 = recoveredValue203;
                        com.spire.presentation.drawing.FillFormat recoveredValue205 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                        com.spire.presentation.drawing.FillFormatType recoveredValue206 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue205)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue207 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                        joinrecoveredValue208: {
                  if (((java.lang.Object)(recoveredValue206)) == ((java.lang.Object)(recoveredValue207))) {
                           
                           break joinrecoveredValue208;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue210 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                           boolean recoveredValue211 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue210)).spr_u00AE_;
                           if ((recoveredValue211 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue208;
                           } else {
                              com.spire.presentation.ClickHyperlink recoveredValue213 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                              ((com.spire.presentation.ClickHyperlink)(recoveredValue213)).spr_u2023_ = ((1 & 1) != 0);
                              
                              break joinrecoveredValue208;
                           }
                        }
                        }
                        com.spire.presentation.ClickHyperlink recoveredValue215 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                        ((com.spire.presentation.ClickHyperlink)(recoveredValue215)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue204));
                        
                        break joinrecoveredValue139;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.ClickHyperlink recoveredValue217 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
            java.lang.String recoveredValue218 = ((com.spire.presentation.ClickHyperlink)(recoveredValue217)).getAddress();
            if (recoveredValue218 != null) {
               java.lang.String recoveredValue219 = "hlinkClick";
               com.spire.presentation.packages.sprhfr recoveredValue220 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue219), (java.lang.String)(recoveredValue1));
               com.spire.presentation.packages.sprhfr recoveredValue221 = recoveredValue220;
               com.spire.presentation.drawing.FillFormat recoveredValue222 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
               com.spire.presentation.drawing.FillFormatType recoveredValue223 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue222)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue224 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
               joinrecoveredValue225: {
         if (((java.lang.Object)(recoveredValue223)) == ((java.lang.Object)(recoveredValue224))) {
                  
                  break joinrecoveredValue225;
               } else {
                  com.spire.presentation.drawing.FillFormat recoveredValue227 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                  boolean recoveredValue228 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue227)).spr_u00AE_;
                  if ((recoveredValue228 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue225;
                  } else {
                     com.spire.presentation.ClickHyperlink recoveredValue230 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                     ((com.spire.presentation.ClickHyperlink)(recoveredValue230)).spr_u2023_ = ((1 & 1) != 0);
                     
                     break joinrecoveredValue225;
                  }
               }
               }
               com.spire.presentation.ClickHyperlink recoveredValue232 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
               ((com.spire.presentation.ClickHyperlink)(recoveredValue232)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue221));
               
               break joinrecoveredValue139;
            } else {
               com.spire.presentation.ClickHyperlink recoveredValue234 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
               com.spire.presentation.HyperlinkActionType recoveredValue235 = ((com.spire.presentation.ClickHyperlink)(recoveredValue234)).getActionType();
               com.spire.presentation.HyperlinkActionType recoveredValue236 = com.spire.presentation.HyperlinkActionType.GOTO_SLIDE;
               if (((java.lang.Object)(recoveredValue235)) == ((java.lang.Object)(recoveredValue236))) {
                  java.lang.String recoveredValue237 = "hlinkClick";
                  com.spire.presentation.packages.sprhfr recoveredValue238 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue237), (java.lang.String)(recoveredValue1));
                  com.spire.presentation.packages.sprhfr recoveredValue239 = recoveredValue238;
                  com.spire.presentation.drawing.FillFormat recoveredValue240 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                  com.spire.presentation.drawing.FillFormatType recoveredValue241 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue240)).getFillType();
                  com.spire.presentation.drawing.FillFormatType recoveredValue242 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                  joinrecoveredValue243: {
            if (((java.lang.Object)(recoveredValue241)) == ((java.lang.Object)(recoveredValue242))) {
                     
                     break joinrecoveredValue243;
                  } else {
                     com.spire.presentation.drawing.FillFormat recoveredValue245 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                     boolean recoveredValue246 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue245)).spr_u00AE_;
                     if ((recoveredValue246 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue243;
                     } else {
                        com.spire.presentation.ClickHyperlink recoveredValue248 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                        ((com.spire.presentation.ClickHyperlink)(recoveredValue248)).spr_u2023_ = ((1 & 1) != 0);
                        
                        break joinrecoveredValue243;
                     }
                  }
                  }
                  com.spire.presentation.ClickHyperlink recoveredValue250 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                  ((com.spire.presentation.ClickHyperlink)(recoveredValue250)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue239));
                  
                  break joinrecoveredValue139;
               } else {
                  com.spire.presentation.ClickHyperlink recoveredValue252 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                  com.spire.presentation.HyperlinkActionType recoveredValue253 = ((com.spire.presentation.ClickHyperlink)(recoveredValue252)).getActionType();
                  com.spire.presentation.HyperlinkActionType recoveredValue254 = com.spire.presentation.HyperlinkActionType.GOTO_LAST_SLIDE;
                  if (((java.lang.Object)(recoveredValue253)) == ((java.lang.Object)(recoveredValue254))) {
                     java.lang.String recoveredValue255 = "hlinkClick";
                     com.spire.presentation.packages.sprhfr recoveredValue256 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue255), (java.lang.String)(recoveredValue1));
                     com.spire.presentation.packages.sprhfr recoveredValue257 = recoveredValue256;
                     com.spire.presentation.drawing.FillFormat recoveredValue258 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue259 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue258)).getFillType();
                     com.spire.presentation.drawing.FillFormatType recoveredValue260 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                     joinrecoveredValue261: {
               if (((java.lang.Object)(recoveredValue259)) == ((java.lang.Object)(recoveredValue260))) {
                        
                        break joinrecoveredValue261;
                     } else {
                        com.spire.presentation.drawing.FillFormat recoveredValue263 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                        boolean recoveredValue264 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue263)).spr_u00AE_;
                        if ((recoveredValue264 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue261;
                        } else {
                           com.spire.presentation.ClickHyperlink recoveredValue266 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                           ((com.spire.presentation.ClickHyperlink)(recoveredValue266)).spr_u2023_ = ((1 & 1) != 0);
                           
                           break joinrecoveredValue261;
                        }
                     }
                     }
                     com.spire.presentation.ClickHyperlink recoveredValue268 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                     ((com.spire.presentation.ClickHyperlink)(recoveredValue268)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue257));
                     
                     break joinrecoveredValue139;
                  } else {
                     com.spire.presentation.ClickHyperlink recoveredValue270 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                     com.spire.presentation.HyperlinkActionType recoveredValue271 = ((com.spire.presentation.ClickHyperlink)(recoveredValue270)).getActionType();
                     com.spire.presentation.HyperlinkActionType recoveredValue272 = com.spire.presentation.HyperlinkActionType.OPEN_PRESENTATION;
                     if (((java.lang.Object)(recoveredValue271)) == ((java.lang.Object)(recoveredValue272))) {
                        java.lang.String recoveredValue273 = "hlinkClick";
                        com.spire.presentation.packages.sprhfr recoveredValue274 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue273), (java.lang.String)(recoveredValue1));
                        com.spire.presentation.packages.sprhfr recoveredValue275 = recoveredValue274;
                        com.spire.presentation.drawing.FillFormat recoveredValue276 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                        com.spire.presentation.drawing.FillFormatType recoveredValue277 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue276)).getFillType();
                        com.spire.presentation.drawing.FillFormatType recoveredValue278 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                        joinrecoveredValue279: {
                  if (((java.lang.Object)(recoveredValue277)) == ((java.lang.Object)(recoveredValue278))) {
                           
                           break joinrecoveredValue279;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue281 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                           boolean recoveredValue282 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue281)).spr_u00AE_;
                           if ((recoveredValue282 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue279;
                           } else {
                              com.spire.presentation.ClickHyperlink recoveredValue284 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                              ((com.spire.presentation.ClickHyperlink)(recoveredValue284)).spr_u2023_ = ((1 & 1) != 0);
                              
                              break joinrecoveredValue279;
                           }
                        }
                        }
                        com.spire.presentation.ClickHyperlink recoveredValue286 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                        ((com.spire.presentation.ClickHyperlink)(recoveredValue286)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue275));
                        
                        break joinrecoveredValue139;
                     } else {
                        com.spire.presentation.ClickHyperlink recoveredValue288 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                        com.spire.presentation.HyperlinkActionType recoveredValue289 = ((com.spire.presentation.ClickHyperlink)(recoveredValue288)).getActionType();
                        com.spire.presentation.HyperlinkActionType recoveredValue290 = com.spire.presentation.HyperlinkActionType.OPEN_FILE;
                        if (((java.lang.Object)(recoveredValue289)) != ((java.lang.Object)(recoveredValue290))) {
                           
                           break joinrecoveredValue139;
                        } else {
                           java.lang.String recoveredValue292 = "hlinkClick";
                           com.spire.presentation.packages.sprhfr recoveredValue293 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue292), (java.lang.String)(recoveredValue1));
                           com.spire.presentation.packages.sprhfr recoveredValue294 = recoveredValue293;
                           com.spire.presentation.drawing.FillFormat recoveredValue295 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                           com.spire.presentation.drawing.FillFormatType recoveredValue296 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue295)).getFillType();
                           com.spire.presentation.drawing.FillFormatType recoveredValue297 = com.spire.presentation.drawing.FillFormatType.UN_DEFINED;
                           joinrecoveredValue298: {
                     if (((java.lang.Object)(recoveredValue296)) == ((java.lang.Object)(recoveredValue297))) {
                              
                              break joinrecoveredValue298;
                           } else {
                              com.spire.presentation.drawing.FillFormat recoveredValue300 = ((com.spire.presentation.PortionFormatEx)(arg0)).getFill();
                              boolean recoveredValue301 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue300)).spr_u00AE_;
                              if ((recoveredValue301 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue298;
                              } else {
                                 com.spire.presentation.ClickHyperlink recoveredValue303 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                                 ((com.spire.presentation.ClickHyperlink)(recoveredValue303)).spr_u2023_ = ((1 & 1) != 0);
                                 
                                 break joinrecoveredValue298;
                              }
                           }
                           }
                           com.spire.presentation.ClickHyperlink recoveredValue305 = ((com.spire.presentation.PortionFormatEx)(arg0)).getClick();
                           ((com.spire.presentation.ClickHyperlink)(recoveredValue305)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue294));
                           
                           break joinrecoveredValue139;
                        }
                     }
                  }
               }
            }
         }
      }
      }
      com.spire.presentation.ClickHyperlink recoveredValue307 = ((com.spire.presentation.PortionFormatEx)(arg0)).getMouseOver();
      joinrecoveredValue308: {
if (recoveredValue307 == null) {
         
         break joinrecoveredValue308;
      } else {
         com.spire.presentation.ClickHyperlink recoveredValue310 = ((com.spire.presentation.PortionFormatEx)(arg0)).getMouseOver();
         com.spire.presentation.HyperlinkActionType recoveredValue311 = ((com.spire.presentation.ClickHyperlink)(recoveredValue310)).getActionType();
         com.spire.presentation.HyperlinkActionType recoveredValue312 = com.spire.presentation.HyperlinkActionType.HYPERLINK;
         if (((java.lang.Object)(recoveredValue311)) != ((java.lang.Object)(recoveredValue312))) {
            
            break joinrecoveredValue308;
         } else {
            com.spire.presentation.ClickHyperlink recoveredValue314 = ((com.spire.presentation.PortionFormatEx)(arg0)).getMouseOver();
            java.lang.String recoveredValue315 = ((com.spire.presentation.ClickHyperlink)(recoveredValue314)).getAddress();
            if (recoveredValue315 == null) {
               
               break joinrecoveredValue308;
            } else {
               java.lang.String recoveredValue317 = "hlinkMouseOver";
               com.spire.presentation.packages.sprhfr recoveredValue318 = ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A1__u253B_((java.lang.String)(recoveredValue317), (java.lang.String)(recoveredValue1));
               com.spire.presentation.packages.sprhfr recoveredValue319 = recoveredValue318;
               com.spire.presentation.ClickHyperlink recoveredValue320 = ((com.spire.presentation.PortionFormatEx)(arg0)).getMouseOver();
               ((com.spire.presentation.ClickHyperlink)(recoveredValue320)).spr_u203B__u253A_((com.spire.presentation.packages.sprhfr)(recoveredValue319));
               
               break joinrecoveredValue308;
            }
         }
      }
      }
      return;
   }

   @sprtea
   public static void spr_u2547__u3004_/* $VF was: spr╇〄 */(spridaa spridaa, sprwvn sprwvn, boolean i) {
      if (sprwvn.size() > 0) {
         int a;
         for (int k = a = 0; k < sprwvn.size(); k = a) {
            PortionEx ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(a), PortionEx.class);
            a++;
            spr_u322D__u20DF__u2109_/* $VF was: spr㈭⃟℉ */(spridaa, ax);
         }

         if (i) {
            sprwvn.clear();
         }
      }
   }

   public int append(ParagraphEx paragraphex) throws DocumentEditException {
      if (paragraphex.spr_u2031_ != null) {
         throw new DocumentEditException(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("8?\f&\u0015)\u001d>\u0019j\f+\u000e+\u001b8\u001d:\u0014j"));
      }

      ((com.spire.presentation.ParagraphPropertiesEx)paragraphex).spr_u2031_ = this;
      int a = sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_, paragraphex);
      this.spr_u3004__u2109_/* $VF was: spr〄℉ */(paragraphex);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      return a;
   }

   public ParagraphEx get(int i) {
      return (ParagraphEx)this.spr_u00A9_.get(i);
   }

   public void clear() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u00A9_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((ParagraphEx)a.next()).spr_u2031_ = null;
      }

      this.spr_u00A9_.clear();
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      if (this.getCount() == 0) {
         return "";
      }

      StringBuilder stringbuilder = new StringBuilder(this.get(0).spr_u2531__u3180_/* $VF was: spr┱ㆀ */());

      int a;
      for (int j = a = 1; j < this.getCount(); j = a) {
         stringbuilder.append('\r');
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, this.get(a++).spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
      }

      return stringbuilder.toString();
   }

   public static void spr_u322D__u20DF__u2109_/* $VF was: spr㈭⃟℉ */(spridaa spridaa, PortionEx portionex) {
      if (portionex != null) {
         sprleaa a;
         (a = new sprleaa(spridaa.spr_u232B__u2122_/* $VF was: spr⌫™ */())).spr_u222B__u25A8_/* $VF was: spr∫▨ */(portionex.getFormat());
         if (!Float.isNaN(portionex.getFormat().getFontHeight())) {
            a.spr_u2586__u2540_/* $VF was: spr▆╀ */(a.spr_u3004__u2013_/* $VF was: spr〄– */() * 20.0F);
         }

         if (portionex.getText() != null
            && !"".equals(portionex.getText())
            && (
               portionex.getText().charAt(0) >= 9312 && portionex.getText().charAt(0) <= 9321
                  || portionex.getText().charAt(0) > 19968 && portionex.getText().charAt(0) < '龥'
            )) {
            a.spr_u2022__u25A8_/* $VF was: spr•▨ */(1);
         }

         sprtaaa sprtaaa = new sprtaaa(spridaa.spr_u232B__u2122_/* $VF was: spr⌫™ */(), portionex.getText(), a);
         sprtaaa.spr_u2533__u25D1_/* $VF was: spr┳◑ */(spridaa.spr_u2046__u2505_/* $VF was: spr⁆┅ */());
         spridaa.spr_u257D__u25D1_/* $VF was: spr╽◑ */(sprtaaa);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String spr_u250C__u3004_/* $VF was: spr┌〄 */(int i, int j, sprtbaa sprtbaa) {
      if (sprtbaa == null) {
         sprtbaa = new sprtbaa();
      }

      if (i >= 0 && i < this.getCount()) {
         if (j >= 0 && i + j <= this.getCount()) {
            ParagraphEx[] aparagraphex1 = new ParagraphEx[j];
            boolean flag = true;
            ParagraphEx[] aparagraphex = aparagraphex1;
            ActiveSlide activeslide = null;

            try {
               activeslide = this.getSlide();
            } catch (Exception exception) {
               exception.printStackTrace();
            }

            sprodr sprodr = null;
            int a;
            switch (sprbqba.spr_u201D_[sprtbaa.spr_u250C__u25A0_/* $VF was: spr┌■ */().ordinal()]) {
               case 1:

                  TextParagraphProperties[] atextparagraphproperties3 = new TextParagraphProperties[0];
                  flag = true;
                  TextParagraphProperties[] atextparagraphproperties1 = atextparagraphproperties3;

                  ParagraphList paragraphlist1;
                  label119: {
                     try {
                        atextparagraphproperties1 = this.spr_u201C_.getTextStyleCache();
                     } catch (Exception exception1) {
                        paragraphlist1 = this;
                        exception1.printStackTrace();
                        break label119;
                     }

                     paragraphlist1 = this;
                  }

                  sprodr = paragraphlist1.spr_u201C_.spr_uFEFF__u2014_;

                  int j1;
                  for (int i3 = j1 = 0; i3 < j; i3 = ++j1) {
                     try {
                        aparagraphex[j1] = this.get(i + j1).spr_u258D__u3027_/* $VF was: spr▍〧 */(atextparagraphproperties1[this.get(i + j1).getDepth()]);
                     } catch (DocumentEditException documenteditexception2) {
                        documenteditexception2.printStackTrace();
                     }
                  }
                  break;
               case 2:
                  TextParagraphProperties[] atextparagraphproperties2 = new TextParagraphProperties[9];
                  flag = true;
                  TextParagraphProperties[] atextparagraphproperties = atextparagraphproperties2;
                  if (this.spr_u201C_.spr_u06E9_ instanceof Cell) {
                     sprodr = ((Cell)this.spr_u201C_.spr_u06E9_).spr_u2018__u2158_/* $VF was: spr‘⅘ */().spr_u2018_.spr_u2528__u2557_/* $VF was: spr┨╗ */(activeslide, null);

                     int ax;
                     for (int j2 = ax = 0; j2 < atextparagraphproperties.length; j2 = ax) {
                        int j3 = ax;
                        TextParagraphProperties textparagraphproperties2 = this.spr_u201C_.spr_u222D_.getListLevelTextStyle(ax);
                        ax++;
                        atextparagraphproperties[j3] = textparagraphproperties2;
                     }
                  } else {
                     int ax;
                     if (this.spr_u201C_.spr_u06E9_ instanceof sprenr) {
                        for (int i2 = ax = 0; i2 < atextparagraphproperties.length; i2 = ax) {
                           int k3 = ax;
                           TextParagraphProperties textparagraphproperties1 = this.spr_u201C_.spr_u222D_.getListLevelTextStyle(ax);
                           ax++;
                           atextparagraphproperties[k3] = textparagraphproperties1;
                        }
                     }
                  }

                  TextParagraphProperties textparagraphproperties;
                  if ((textparagraphproperties = this.spr_u201C_.spr_u222D_.getDefaultParagraphStyle()) == null) {
                     textparagraphproperties = spr_u00AE_;
                  }

                  int k1;
                  for (int k2 = k1 = 0; k2 < atextparagraphproperties.length; k2 = ++k1) {
                     if (atextparagraphproperties[k1] == null) {
                        atextparagraphproperties[k1] = textparagraphproperties;
                     }
                  }

                  for (int l2 = k1 = 0; l2 < j; l2 = ++k1) {
                     try {
                        aparagraphex[k1] = this.get(i + k1).spr_u258D__u3027_/* $VF was: spr▍〧 */(atextparagraphproperties[this.get(i + k1).getDepth()]);
                     } catch (DocumentEditException documenteditexception1) {
                        documenteditexception1.printStackTrace();
                     }
                  }
                  break;
               case 3:
                  for (int l1 = a = 0; l1 < j; l1 = ++a) {
                     try {
                        aparagraphex[a] = this.get(i + a).spr_u258D__u3027_/* $VF was: spr▍〧 */(spr_u00AE_);
                     } catch (DocumentEditException documenteditexception) {
                        documenteditexception.printStackTrace();
                     }
                  }
            }

            return sprfsz.spr_u2529__u2595_/* $VF was: spr┩▕ */(aparagraphex, sprtbaa, activeslide, sprodr);
         } else {
            throw new IllegalArgumentException(
               sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001d8\u001d'\u0019>\u00198\\$\u001d'\u0019p\\:\u001d8\u001d-\u000e+\f\"\u000f\t\u0013?\u0012>")
            );
         }
      } else {
         throw new IllegalArgumentException(sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fO=O\"K;K=\u000e!O\"Ku\u000e)G=];~.\\.I=O?F\u0006@+K7"));
      }
   }

   public void insert(int i, ParagraphEx paragraphex) throws DocumentEditException {
      if (paragraphex.spr_u2031_ != null) {
         throw new DocumentEditException(sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b[?B&M.Z*\u000e?O=O(\\.^'"));
      }

      ((com.spire.presentation.ParagraphPropertiesEx)paragraphex).spr_u2031_ = this;
      this.spr_u3004__u2109_/* $VF was: spr〄℉ */(paragraphex);
      this.spr_u00A9_.add(i, paragraphex);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public static void spr_u215E__u3004_/* $VF was: spr⅞〄 */(sprhfr sprhfr, PortionFormatEx portionformatex) {
      if (sprhfr != null) {
         portionformatex.spr_u2153__u2156_/* $VF was: spr⅓⅖ */(true);
         String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprhfr sprhfrx;
         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", s)) != null) {
            portionformatex.getTextLineFormat().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         }

         portionformatex.getFill().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
         portionformatex.spr_uFE3B_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("highlight", s)) != null) {
            portionformatex.getHighlightColor().spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfrx, false);
         }

         sprhfr sprhfrxx;
         if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2018_, s)) == null) {
            sprhfrxx = sprhfr;
            portionformatex.spr_u2501__u2156_/* $VF was: spr━⅖ */(TriState.NULL);
         } else if ("uLnTx".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxx = sprhfr;
            portionformatex.spr_u2501__u2156_/* $VF was: spr━⅖ */(TriState.FALSE);
         } else {
            portionformatex.getUnderlineFormat().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
            portionformatex.spr_u2501__u2156_/* $VF was: spr━⅖ */(TriState.TRUE);
            sprhfrxx = sprhfr;
         }

         PortionFormatEx portionformatex1;
         if ((sprhfrx = sprhfrxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2031_, s)) == null) {
            portionformatex1 = portionformatex;
            portionformatex.spr_u2121__u2156_/* $VF was: spr℡⅖ */(TriState.NULL);
         } else if ("uFillTx".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            portionformatex.spr_u2121__u2156_/* $VF was: spr℡⅖ */(TriState.FALSE);
            portionformatex1 = portionformatex;
         } else {
            portionformatex.getUnderlineFill().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
            portionformatex1 = portionformatex;
            portionformatex.spr_u2121__u2156_/* $VF was: spr℡⅖ */(TriState.TRUE);
         }

         portionformatex1.setKumimoji(sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("kumimoji", ""));
         portionformatex.setLanguage(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("lang", "", null));
         portionformatex.setAlternativeLanguage(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("altLang", "", null));
         portionformatex.setFontHeight(sprhfr.spr_u2588__u253B_/* $VF was: spr█┻ */("sz", "", Float.NaN));
         portionformatex.isBold(sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("b", ""));
         portionformatex.isItalic(sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("i", ""));
         portionformatex.setTextUnderlineType(TextUnderlineType.getTextUnderlineTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00B6_, "u", "", -1)));
         portionformatex.setTextStrikethroughType(
            TextStrikethroughType.getTextStrikethroughTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2019_, "strike", "", -1))
         );
         portionformatex.setFontMinSize(sprhfr.spr_u2588__u253B_/* $VF was: spr█┻ */("kern", "", Float.NaN));
         portionformatex.setTextCapType(TextCapType.getTextCapTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "cap", "", -1)));
         portionformatex.setLineSpacing(sprhfr.spr_u2588__u253B_/* $VF was: spr█┻ */("spc", "", Float.NaN));
         portionformatex.setNormaliseHeight(sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("normalizeH", ""));
         portionformatex.setScriptDistance(sprhfr.spr_u2511__u253B_/* $VF was: spr┑┻ */("baseline", "", Float.NaN));
         portionformatex.setNoProofing(sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("noProof", ""));
         portionformatex.setSmartTagClean(sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("smtClean", "", true));
         portionformatex.spr_u25A4__u2155_/* $VF was: spr▤⅕ */(sprhfr.spr_u252D__u253B_/* $VF was: spr┭┻ */("smtId", "", 0L));
         portionformatex.setBookmarkId(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("bmk", "", null));
         portionformatex.spr_u2031_ = spr_u25CD__u2109_/* $VF was: spr◍℉ */(sprhfr, "latin", s);
         portionformatex.spr_u2030_ = spr_u25CD__u2109_/* $VF was: spr◍℉ */(sprhfr, "ea", s);
         portionformatex.spr_u2122_ = spr_u25CD__u2109_/* $VF was: spr◍℉ */(sprhfr, "cs", s);
         portionformatex.spr_u2023_ = spr_u25CD__u2109_/* $VF was: spr◍℉ */(sprhfr, "sym", s);
         sprhfr ax;
         if ((ax = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("hlinkClick", s)) != null) {
            portionformatex.setClick(new ClickHyperlink(ax));
         }

         if ((ax = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("hlinkMouseOver", s)) != null) {
            portionformatex.setMouseOver(new ClickHyperlink(ax));
         }
      }
   }

   public long spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      this.spr_u201D_++;
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   static {
      String[] astring1 = new String[18];
      boolean flag4 = true;
      astring1[0] = "none";
      astring1[1] = "words";
      astring1[2] = "sng";
      astring1[3] = "dbl";
      astring1[4] = "heavy";
      astring1[5] = "dotted";
      astring1[6] = "dottedHeavy";
      astring1[7] = "dash";
      astring1[8] = "dashHeavy";
      astring1[9] = "dashLong";
      astring1[10] = "dashLongHeavy";
      astring1[11] = "dotDash";
      astring1[12] = "dotDashHeavy";
      astring1[13] = "dotDotDash";
      astring1[14] = "dotDotDashHeavy";
      astring1[15] = "wavy";
      astring1[16] = "wavyHeavy";
      astring1[17] = "wavyDbl";
      spr_u00B6_ = new sprvqz(astring1);
      astring1 = new String[3];
      flag4 = true;
      astring1[0] = "noStrike";
      astring1[1] = "sngStrike";
      astring1[2] = "dblStrike";
      spr_u2019_ = new sprvqz(astring1);
      astring1 = new String[3];
      flag4 = true;
      astring1[0] = "none";
      astring1[1] = "small";
      astring1[2] = "all";
      spr_u203C_ = new sprvqz(astring1);
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "br";
      astring[1] = "r";
      astring[2] = "fld";
      spr_u2026_ = astring;
      astring = new String[2];
      boolean flag1 = true;
      astring[0] = "uLn";
      astring[1] = "uLnTx";
      spr_u2018_ = astring;
      astring = new String[2];
      boolean flag2 = true;
      astring[0] = "uFill";
      astring[1] = "uFillTx";
      spr_u2031_ = astring;
      char[] achar = new char[1];
      boolean flag3 = true;
      achar[0] = '\r';
      spr_u2022_ = achar;
      astring1 = new String[4];
      flag4 = true;
      astring1[0] = "fld";
      astring1[1] = "r";
      astring1[2] = "br";
      astring1[3] = "m";
      spr_u2020_ = new sprusca(astring1);
   }

   public void insert(int i, ParagraphCollection paragraphcollection) {
      if (paragraphcollection.getCount() != 0 && (paragraphcollection.getCount() != 1 || paragraphcollection.get(0).spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length() != 0)) {
         this.spr_u00A9_.spr_u2122__u250D_/* $VF was: spr™┍ */(i, paragraphcollection.spr_u00A9_);

         Iterator a;
         for (Iterator iterator1 = a = paragraphcollection.iterator(); iterator1.hasNext(); i++) {
            ParagraphEx paragraphex = (ParagraphEx)a.next();
            ParagraphEx paragraphex1 = null;
            ParagraphEx paragraphex2;

            label27: {
               try {
                  paragraphex1 = new ParagraphEx(paragraphex);
               } catch (DocumentEditException documenteditexception) {
                  paragraphex2 = paragraphex1;
                  documenteditexception.printStackTrace();
                  break label27;
               } catch (Exception exception) {
                  paragraphex2 = paragraphex1;
                  exception.printStackTrace();
                  break label27;
               }

               paragraphex2 = paragraphex1;
            }

            ((com.spire.presentation.ParagraphPropertiesEx)paragraphex2).spr_u2031_ = this;
            iterator1 = a;
            this.spr_u3004__u2109_/* $VF was: spr〄℉ */(paragraphex1);
            this.spr_u00A9_.set(i, paragraphex1);
         }

         this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2122__u3004_/* $VF was: spr™〄 */(sprhfr sprhfr) throws Exception {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.clear();
      sprhfr[] ax;
      int i = (ax = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("p", a)).length;

      int axx;
      label126:
      for (int l = axx = 0; l < i; l = axx) {
         sprhfr axxx;
         sprtmz sprtmz = (axxx = ax[axx]).spr_u25A5__u253A_/* $VF was: spr▥┺ */();
         ParagraphEx axxxx = new ParagraphEx();
         ((com.spire.presentation.ParagraphPropertiesEx)axxxx).spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("pPr", a));
         PortionEx axxxxx = null;
         Iterator iterator = axxx.iterator();

         label116:
         while (true) {
            Iterator iterator1 = iterator;

            PortionEx portionex2;
            PortionEx portionex3;
            label82:
            while (true) {
               if (!iterator1.hasNext()) {
                  sprhfr sprhfrxx;
                  if ((sprhfrxx = axxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("endParaRPr", a)) != null) {
                     PortionEx axxxxxx = new PortionEx();
                     spr_u215E__u3004_/* $VF was: spr⅞〄 */(sprhfrxx, axxxxxx.getFormat());
                     if (axxxx.getTextRanges().getCount() == 0
                        || !axxxxxx.spr_u215C__u2156_/* $VF was: spr⅜⅖ */(axxxx.getTextRanges().get(axxxx.getTextRanges().getCount() - 1))) {
                        axxxx.getTextRanges().append(axxxxxx);
                     }
                  }

                  axx++;
                  this.append(axxxx);
                  continue label126;
               }

               sprhfr axxxxxx;
               if ((axxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null) {
                  portionex2 = new PortionEx();
                  sprhfr sprhfrxxx = null;
                  switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(axxxxxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     case 0:
                     case 1:

                        if ("fld".equals(axxxxxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                           portionex2.addField(null);
                           if (axxxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("pPr", a) != null) {
                              portionex2.getField().spr_u25A8__u2586_/* $VF was: spr▨▆ */().spr_u2504__u2538_/* $VF was: spr┄┸ */(axxxxxx);
                           }

                           String axxxxxxx;
                           if ((axxxxxxx = axxxxxx.spr_u258A__u253B_/* $VF was: spr▊┻ */("type", "", null)) != null && axxxxxxx.length() > 0) {
                              portionex2.getField().setType(new FieldType(axxxxxxx));
                           }

                           portionex2.getField().spr_u2544__u2157_/* $VF was: spr╄⅗ */(axxxxxx.spr_u322E__u20DE__u253A_/* $VF was: spr㈮⃞┺ */("id", "", sprlzia.spr_u2026_));
                        }

                        sprhfrxxx = axxxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("rPr", a);
                        spr_u215E__u3004_/* $VF was: spr⅞〄 */(sprhfrxxx, portionex2.getFormat());
                        sprhfr sprhfrx = axxxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("t", axxxxxx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
                        String s3 = "";
                        char[] axxxxxxx;
                        char axxxxxxxx;
                        if ((sprhfrx != null ? (s3 = sprhfrx.spr_u201D__u253B_/* $VF was: spr”┻ */()) : (s3 = axxxxxx.spr_u201D__u253B_/* $VF was: spr”┻ */())) != null
                           && (axxxxxxx = s3.toCharArray()).length == 1
                           && (axxxxxxxx = axxxxxxx[0]) == 173) {
                           s3 = "";
                        }

                        if (portionex2.getField() != null
                           && portionex2.getField().spr_u2590__u2157_/* $VF was: spr▐⅗ */() != null
                           && portionex2.getField().getType() != null) {
                           portionex3 = portionex2;
                           portionex2.spr_u203C_ = s3;
                           portionex2.spr_u2546__u253F_/* $VF was: spr╆┿ */();
                           break label82;
                        }

                        int k = 0;
                        int[] aint1 = new int[1];
                        boolean flag = true;
                        aint1[0] = k;
                        int[] aint = aint1;
                        String s2 = null;

                        for (ParagraphList paragraphlist1 = this; (s2 = paragraphlist1.spr_u322B__u20E1__u3004_/* $VF was: spr㈫⃡〄 */(s3, aint)) != null; paragraphlist1 = this) {
                           portionex2.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s2);
                           axxxx.getTextRanges().append(portionex2);
                           portionex2 = new PortionEx(portionex2);
                           axxxxx = null;
                           this.append(axxxx);
                           (axxxx = new ParagraphEx(axxxx)).getTextRanges().clear();
                        }

                        portionex2.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(aint[0] > 0 ? s3.substring(aint[0]) : s3);
                        portionex3 = portionex2;
                        break label82;
                     case 2:
                        portionex3 = portionex2;
                        portionex2.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("A"));
                        spr_u215E__u3004_/* $VF was: spr⅞〄 */(axxxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("rPr", a), portionex2.getFormat());
                        break label82;
                     case 3:
                        portionex2.spr_u2020_ = axxxxxx.spr_u2157__u253A_/* $VF was: spr⅗┺ */();
                        axxxx.spr_u201D_ = true;
                        if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201C_.spr_u06E9_, sprenr.class) != null) {
                           spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201C_.spr_u06E9_, sprenr.class).spr_u00A9_ = true;
                           portionex3 = portionex2;
                        } else {
                           portionex3 = portionex2;
                        }
                        break label82;
                     default:
                        continue label116;
                  }
               }

               iterator1 = iterator;
            }

            if (portionex3.spr_u2020_ != "") {
               axxxx.getTextRanges().append(portionex2);
               axxxxx = null;
            } else if (axxxxx != null
               && axxxxx.spr_u215C__u2156_/* $VF was: spr⅜⅖ */(portionex2)
               && !axxxxx.spr_u251E__u2156_/* $VF was: spr┞⅖ */()
               && !portionex2.spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
               axxxxx.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(axxxxx.spr_u2531__u3180_/* $VF was: spr┱ㆀ */() + portionex2.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
            } else {
               axxxx.getTextRanges().append(portionex2);
               axxxxx = portionex2;
            }
         }
      }
   }

   public sprwvn spr_u2534__u3004_/* $VF was: spr┴〄 */(sprwvn sprwvn) throws Exception {
      sprwvn sprwvnx = new sprwvn();
      Iterator iterator = sprwvn.iterator();

      while (iterator.hasNext()) {
         PortionEx a;
         if ((a = (PortionEx)iterator.next()).getText().length() > 1) {
            StringBuilder stringbuilder = new StringBuilder();

            int ax;
            for (int j = ax = 0; j < a.getText().length(); j = ++ax) {
               char axx;
               if (((axx = a.getText().charAt(ax)) < 'A' || axx > 'Z') && (axx < 'a' || axx > 'z')) {
                  if (axx >= '0' && axx <= '9') {
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, Character.toString(axx));
                  } else {
                     if (stringbuilder.length() > 0) {
                        PortionEx portionex1 = new PortionEx(stringbuilder.toString());
                        stringbuilder = new StringBuilder();
                        portionex1.spr_u2504__u2156_/* $VF was: spr┄⅖ */(a);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, portionex1);
                     }

                     PortionEx portionex3 = null;
                     (axx == '\t' ? (portionex3 = new PortionEx("    ")) : (portionex3 = new PortionEx(Character.toString(axx)))).spr_u2504__u2156_/* $VF was: spr┄⅖ */(a);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, portionex3);
                  }
               } else {
                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, Character.toString(axx));
               }
            }

            if (stringbuilder.length() > 0) {
               PortionEx portionex2 = new PortionEx(stringbuilder.toString());
               portionex2.spr_u2504__u2156_/* $VF was: spr┄⅖ */(a);
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, portionex2);
            }
         } else {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, a);
         }
      }

      return sprwvnx;
   }

   public void spr_u2102__u2109_/* $VF was: sprℂ℉ */(ParagraphEx paragraphex) {
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u201C_ != null ? this.spr_u201C_.getPresentation() : null;
   }

   public void addFromHtml(String s) {
      try {
         this.spr_u251D__u3004_/* $VF was: spr┝〄 */(s, null, null);
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      }
   }

   

   @sprtea
   public float spr_u215F__u3004_/* $VF was: spr⅟〄 */(ParagraphEx paragraphex) {
      float f = 18.0F;
      if (!Float.isNaN(paragraphex.getDefaultCharacterProperties().getFontHeight())) {
         return paragraphex.getDefaultCharacterProperties().getFontHeight();
      }

      if (this.spr_u201C_.getTextStyle().spr_u2031_ != null
         && this.spr_u201C_.getTextStyle().spr_u2031_.length > paragraphex.getDepth() + 1
         && this.spr_u201C_.getTextStyle().spr_u2031_[paragraphex.getDepth() + 1] != null) {
         f = this.spr_u201C_.getTextStyle().spr_u2031_[paragraphex.getDepth() + 1].getDefaultTextRangeProperties().getFontHeight();
      }

      return f;
   }

   public void removeAt(int i) {
      this.get(i).spr_u2031_ = null;
      this.spr_u00A9_.remove(i);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public static spridaa spr_u250B__u3004_/* $VF was: spr┋〄 */(sprniga sprniga, ParagraphEx paragraphex, sprwvn sprwvn, float f) throws Exception {
      sprgmaa sprgmaa = null;
      sprbmaa sprbmaa = new sprbmaa();
      sprgmaa sprgmaax = sprgmaa = new sprgmaa(sprniga, sprbmaa);
      sprgmaax.spr_u2026_ = f;
      sprleaa a = new sprleaa(sprgmaa.spr_u232B__u2122_/* $VF was: spr⌫™ */());
      sprgmaax.spr_u2158__u25A6_/* $VF was: spr⅘▦ */(new spridaa(sprgmaa.spr_u232B__u2122_/* $VF was: spr⌫™ */(), new sprmzz(), a));
      spridaa spridaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprgmaa.spr_u252D__u25A6_/* $VF was: spr┭▦ */(), spridaa.class);
      if (paragraphex.getText() != " ") {
         spridaa.spr_u2533__u25D1_/* $VF was: spr┳◑ */(true);
      }

      spr_u2547__u3004_/* $VF was: spr╇〄 */(spridaa, sprwvn, true);
      sprniga.spr_u00A7_/* $VF was: spr§ */();

      label37:
      while (true) {
         sprniga sprnigax = sprniga;

         while (spr_u2542__u25A6_/* $VF was: spr╂▦ */(sprnigax)) {
            if (sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" c.Z'").equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               sprnigax = sprniga;
               sprdkaa.spr_u06E9__u25A6_/* $VF was: spr۩▦ */(sprgmaa);
            } else {
               if (!sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("%1+\b\",+\u000e+").equals(sprniga.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  continue label37;
               }

               sprdkaa.spr_u215A__u25A6_/* $VF was: spr⅚▦ */(sprgmaa);
               if (!(spridaa.spr_u21AE__u25A9_/* $VF was: spr↮▩ */() instanceof sprmzz)
                  || !(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spridaa.spr_u215D__u253A_/* $VF was: spr⅝┺ */(), spridaa.class).spr_u21AE__u25A9_/* $VF was: spr↮▩ */() instanceof sprwaaa)) {
                  continue label37;
               }

               spridaa.spr_u233E__u25CD_/* $VF was: spr⌾◍ */(
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spridaa.spr_u215D__u253A_/* $VF was: spr⅝┺ */(), spridaa.class).spr_u21AE__u25A9_/* $VF was: spr↮▩ */()
               );
               sprnigax = sprniga;
            }
         }

         spridaa spridaax;
         if (paragraphex.spr_u2018_ == null) {
            paragraphex.spr_u2018_ = spridaa;
            spridaax = spridaa;
            paragraphex.spr_u2031_ = sprgmaa;
         } else {
            paragraphex.spr_u2018_.spr_u257D__u25D1_/* $VF was: spr╽◑ */(spridaa);
            spridaax = spridaa;
         }

         spridaax.spr_u00A9_ = paragraphex;
         return paragraphex.spr_u2018_;
      }
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u201C_ != null ? this.spr_u201C_.getSlide() : null;
   }

   private static void spr_u215C__u2109_(sprhfr targetContainer, String localName, String namespaceURI, TextFont font) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (font != null) {
         sprhfr a = targetContainer.spr_u25A1__u253B_(localName, namespaceURI);
         font.spr_u2120__u2539_(a);
      }
   }

   private static TextFont spr_u25CD__u2109_(sprhfr elem, String localName, String namespaceURI) {
      sprhfr a;
      return (a = elem.spr_u2120__u253A_(localName, namespaceURI)) == null ? null : TextFont.spr_u2534__u3027_(a);
   }

   private void spr_u3004__u2109_(ParagraphEx textParagraph) {
      textParagraph.spr_u251D__u2026_(this);
   }

   private String spr_u322B__u20E1__u3004_(String text, int[] startIndex) {
      int separator = sprraia.spr_u2516__u222B__uFEFF__u2014_(text, spr_u2022_, startIndex[0]);
      if (separator < 0) {
         return null;
      }

      String segment = text.substring(startIndex[0], startIndex[0] + (separator - startIndex[0]));
      if (separator < text.length() - 1
         && (text.charAt(separator) == '\r' && text.charAt(separator + 1) == '\n'
            || text.charAt(separator) == '\n' && text.charAt(separator + 1) == '\r')) {
         separator++;
      }

      startIndex[0] = separator + 1;
      return segment;
   }


   public ParagraphList() {
      super();
      this.spr_u201D_ = 0L;
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      this.spr_u00A9_ = recoveredValue1;
      return;
   }
}
