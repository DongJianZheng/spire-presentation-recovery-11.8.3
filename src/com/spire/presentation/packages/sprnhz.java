package com.spire.presentation.packages;

import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.GroupShape;
import com.spire.presentation.IAutoShape;
import com.spire.presentation.IEmbedImage;
import com.spire.presentation.ITable;
import com.spire.presentation.NumberedBulletStyle;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.ShapeType;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextAutofitType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextCharacterProperties;
import com.spire.presentation.TextFont;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TextStrikethroughType;
import com.spire.presentation.TextUnderlineType;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.ParagraphList;
import com.spire.presentation.collections.ShapeList;
import com.spire.presentation.drawing.BackgroundType;
import com.spire.presentation.drawing.FillFormatType;
import java.util.ArrayList;
import java.util.Iterator;

public class sprnhz extends sprpiz {
   private sprrtz spr_u2046_;
   private static final sprusca spr_u2122_;
   private ParagraphList spr_u2021_;
   private sprwvn spr_u2022_;
   private sprckz spr_u00AE_;
   private sprwvn spr_u00A9_;
   private String spr_u2019_;
   private sprwvn spr_u00B6_;
   private sprwvn spr_u201C_ = new sprwvn();
   private int spr_u2018_;
   private ParagraphCollection spr_u2020_;
   private ShapeList spr_u2026_;
   private static char[] spr_u203C_;
   private static int[] spr_u201D_;
   private spreiz spr_u2031_;

   static {
      char[] achar = new char[2];
      boolean flag = true;
      achar[0] = 13;
      achar[1] = 10;
      spr_u203C_ = achar;
      int[] aint = new int[7];
      flag = true;
      aint[0] = 10;
      aint[1] = 13;
      aint[2] = 16;
      aint[3] = 18;
      aint[4] = 24;
      aint[5] = 32;
      aint[6] = 48;
      spr_u201D_ = aint;
      String[] astring = new String[33];
      boolean flag1 = true;
      astring[0] = "i";
      astring[1] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0011");
      astring[2] = "b";
      astring[3] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017|\u0016g\no");
      astring[4] = "u";
      astring[5] = "font";
      astring[6] = "a";
      astring[7] = "br";
      astring[8] = "s";
      astring[9] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0010");
      astring[10] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011d");
      astring[11] = "span";
      astring[12] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018Q\n");
      astring[13] = "p";
      astring[14] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f9");
      astring[15] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PN");
      astring[16] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f;");
      astring[17] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PH");
      astring[18] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f=");
      astring[19] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PJ");
      astring[20] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ng\u0017k\u0016a\u0014|");
      astring[21] = "hr";
      astring[22] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0015");
      astring[23] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010l");
      astring[24] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0010W\u001fS\rM\u0013L\u0019");
      astring[25] = "img";
      astring[26] = "center";
      astring[27] = "left";
      astring[28] = "right";
      astring[29] = "audio";
      astring[30] = "video";
      astring[31] = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0011x");
      astring[32] = sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fM\u001e");
      spr_u2122_ = new sprusca(astring);
   }

   public sprnhz(ParagraphList paragraphlist, sprckz sprckz, String s) throws DocumentEditException {
      this.spr_u2022_ = new sprwvn();
      this.spr_u00A9_ = new sprwvn();
      this.spr_u2020_ = new ParagraphCollection();
      this.spr_u2031_ = new spreiz();
      this.spr_u00B6_ = new sprwvn();
      this.spr_u2046_ = new sprrtz();
      this.spr_u00AE_ = sprckz != null ? sprckz : sprynz.spr_u2031_;
      this.spr_u2019_ = s;
      this.spr_u2021_ = paragraphlist;
      this.spr_u2018_ = paragraphlist.getCount();

      try {
         this.spr_u2021_.append(new ParagraphEx());
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public sprnhz(ShapeList shapelist, sprckz sprckz, String s) {
      this.spr_u2022_ = new sprwvn();
      this.spr_u00A9_ = new sprwvn();
      this.spr_u2020_ = new ParagraphCollection();
      this.spr_u2031_ = new spreiz();
      this.spr_u00B6_ = new sprwvn();
      this.spr_u2046_ = new sprrtz();
      this.spr_u00AE_ = sprckz != null ? sprckz : sprynz.spr_u2031_;
      this.spr_u2019_ = s;
      this.spr_u2026_ = shapelist;
      this.spr_u2018_ = shapelist.getCount();
   }

   @Override
   public void spr_u258B__u2511_/* $VF was: spr▋┑ */(String s) throws Exception {
      if (this.spr_u2031_.spr_u203C_) {
         int a;
         int i1 = a = 0;

         while (i1 < s.length() && s.charAt(a) <= ' ') {
            i1 = ++a;
         }

         if (a < s.length()) {
            this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().setBulletChar(s.charAt(a));
         }
      }

      if (!this.spr_u2031_.spr_u2026_ && this.spr_u201C_.size() != 0 || !super.spr_u2021_) {
         if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u203C_) >= 0) {
            int k = 0;

            while (k < s.length()) {
               int a;
               if ((a = sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u203C_)) < 0) {
                  a = s.length();
               }

               PortionEx portionex = null;

               PortionEx portionex2;
               label88: {
                  try {
                     portionex = new PortionEx(this.spr_u2031_.spr_u2019_);
                  } catch (Exception exception1) {
                     portionex2 = portionex;
                     exception1.printStackTrace();
                     break label88;
                  }

                  portionex2 = portionex;
               }

               portionex2.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(k < a ? s.substring(k, k + (a - k)) : "");
               this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getTextRanges().append(portionex);
               if (this.spr_u2031_.spr_u2021_) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00B6_, portionex);
               }

               if (a < s.length()) {
                  label97: {
                     try {
                        this.spr_u2021_.append(new ParagraphEx(this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties()));
                     } catch (Exception exception2) {
                        exception2.printStackTrace();
                        break label97;
                     }
                  }

                  if ((k = a + 1) < s.length() && (s.charAt(k - 1) == '\r' && s.charAt(k) == '\n' || s.charAt(k - 1) == '\n' && s.charAt(k) == '\r')) {
                     k++;
                  }
               }
            }
         } else {
            PortionEx portionex1 = null;

            PortionEx portionex3;
            label76: {
               try {
                  portionex1 = new PortionEx(this.spr_u2031_.spr_u2019_);
               } catch (Exception exception) {
                  portionex3 = portionex1;
                  exception.printStackTrace();
                  break label76;
               }

               portionex3 = portionex1;
            }

            portionex3.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
            if (!super.spr_u2021_ && !portionex1.getText().equals("")) {
               portionex1.setFontHeight(18.0F);
               this.spr_u2021_.append(new ParagraphEx(this.spr_u2031_.spr_u201D_));
            }

            if (this.spr_u2031_.spr_u2021_) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00B6_, portionex1);
            }

            sprnhz sprnhz = this;
            this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getTextRanges().append(portionex1);

            while (sprnhz.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getTextRanges().spr_u201D_.getText().startsWith(" ")) {
               char[] achar1 = new char[1];
               boolean flag = true;
               achar1[0] = ' ';
               char[] achar = achar1;
               sprnhz = this;
               String s1 = sprraia.spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getTextRanges().spr_u201D_.getText(), achar);
               this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getTextRanges().spr_u201D_.setText(s1);
            }
         }
      }
   }

   @Override
   public void spr_u2555__u2595_/* $VF was: spr╕▕ */(String s) throws DocumentEditException {
      int a;
      sprnhz sprnhz;
      label84: {
         spreiz ax = this.spr_u2031_;
         a = this.spr_u201C_.size() - 1;
         this.spr_u2031_ = (spreiz)this.spr_u201C_.get(a);
         this.spr_u201C_.remove(a);
         label83:
         if (ax.spr_u2018_ && !sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ba").equals(s.toLowerCase())) {
            try {
               this.spr_u2021_.append(new ParagraphEx(this.spr_u2031_.spr_u201D_));
            } catch (Exception exception) {
               exception.printStackTrace();
               break label83;
            }

            sprnhz = this;
            break label84;
         }

         sprnhz = this;
      }

      sprwwz sprwwz = (sprwwz)sprnhz.spr_u2022_.get(a);
      this.spr_u2022_.remove(a);
      if (a == this.spr_u00A9_.size()) {
         this.spr_u00A9_.remove(a + 1);
      }

      sprwvn ax;
      if ((ax = (sprwvn)this.spr_u00A9_.get(a)) == null) {
         this.spr_u00A9_.set(a, ax = new sprwvn());
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(ax, sprwwz);
      if (this.spr_u2022_.size() == 0) {
         while (this.spr_u2018_ < this.spr_u2021_.getCount()) {
            String s1 = this.spr_u2021_.get(this.spr_u2018_).spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
            if ((!"".equals(s1.trim()) || sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("w").equals(s1)) && s1 != null && (s1.length() != 1 || s1.charAt(0) != 160)) {
               int nonSpace = 0;
               int axx = 0;
               while (axx < s1.length()) {
                  if (s1.charAt(axx) != ' ') {
                     nonSpace = 1;
                     break;
                  }
                  axx++;
               }

               if (nonSpace != 0) {
                  this.spr_u2018_++;
               } else {
                  this.spr_u2021_.removeAt(this.spr_u2018_);
               }
            } else {
               this.spr_u2021_.removeAt(this.spr_u2018_);
            }
         }

         Iterator iterator;
         Iterator iterator1 = iterator = this.spr_u00B6_.iterator();

         while (iterator1.hasNext()) {
            PortionEx portionex = (PortionEx)iterator.next();
            iterator1 = iterator;
            portionex.setText(portionex.getText().replace(' ', ' '));
         }

         this.spr_u00B6_.clear();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u250B__u2595_/* $VF was: spr┋▕ */(int i, String s, sprtyo sprtyo) {
      sprnhz sprnhz;
      label531: {
         label530:
         if (!super.spr_u2122_) {
            this.spr_u2020_ = new ParagraphCollection();

            try {
               this.spr_u2020_.append(new ParagraphEx());
            } catch (Exception exception5) {
               exception5.printStackTrace();
               break label530;
            }

            sprnhz = this;
            break label531;
         }

         sprnhz = this;
      }

      if (super.spr_u201D_) {
         this.spr_u2031_ = new spreiz();
      }

      sprnwba sprnwba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class);
      float f = 700.0F;
      float f1 = 30.0F;
      String s1 = "Arial";
      float f2 = 18.0F;
      sprmqja sprmqjaCurrent = sprmqja.spr_u2031_;
      sprmqja sprmqjax = sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */();
      if (super.spr_u2019_) {
         this.spr_u2031_.spr_u00A9_ = null;
      }

      if (this.spr_u2031_.spr_u00A9_ != null && !"".equals(this.spr_u2031_.spr_u00A9_)) {
         sprmqjax = sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(this.spr_u2031_.spr_u00A9_);
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(
         this.spr_u2031_.spr_u2019_.getFill().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprmqjaCurrent.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
      )) {
         sprmqjaCurrent = this.spr_u2031_.spr_u2019_.getFill().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */();
      }

      s1 = this.spr_u2031_.spr_u2019_.getLatinFont() == null ? s1 : this.spr_u2031_.spr_u2019_.getLatinFont().getFontName();
      f2 = Float.isNaN(this.spr_u2031_.spr_u2019_.getFontHeight()) ? f2 : this.spr_u2031_.spr_u2019_.getFontHeight();
      if (s != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s))) {
         if (this.spr_u2031_.spr_u203C_) {
            int a;
            int k1 = a = 0;

            while (k1 < s.length() && s.charAt(a) <= ' ') {
               k1 = ++a;
            }

            if (a < s.length()) {
               this.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getParagraphProperties().setBulletChar(s.charAt(a));
            }
         }

         if (this.spr_u2031_.spr_u2026_ || this.spr_u201C_.size() == 0) {
            return;
         }

         if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u203C_) >= 0) {
            int l = 0;

            while (l < s.length()) {
               int a;
               if ((a = sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u203C_)) < 0) {
                  a = s.length();
               }

               PortionEx portionex = null;
               PortionEx portionex2;
               String s4 = s1;

               label461: {
                  try {
                     portionex = new PortionEx(this.spr_u2031_.spr_u2019_);
                  } catch (Exception exception3) {
                     portionex2 = portionex;
                     exception3.printStackTrace();
                     break label461;
                  }

                  portionex2 = portionex;
               }

               label539: {
                  portionex2.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(l < a ? s.substring(l, l + (a - l)) : "");
                  portionex.getFill().setFillType(FillFormatType.SOLID);
                  portionex.setLatinFont(new TextFont(s1));
                  portionex.setFontHeight(f2);
                  if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprmqjaCurrent.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprmqjaCurrent.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
                     portionex.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjaCurrent);
                     sprnhz = this;
                  } else {
                     portionex.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr╋□ */(sprmqjaCurrent.spr_u254B__u25A1_/* $VF was: spr╋□ */());

                     sprnhz = this;
                  }

                  try {
                     sprnhz.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().append(portionex);
                  } catch (DocumentEditException documenteditexception1) {
                     s4 = s1;
                     documenteditexception1.printStackTrace();
                     break label539;
                  }

                  s4 = s1;
               }

               sprphja ax = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(s4, f2 * 4.0F / 3.0F), portionex.getText());
               ax.spr_u2581__u2539_/* $VF was: spr▁┹ */(f2 * 4.0F / 3.0F * 1.2F);
               f = ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               f1 += ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               if (this.spr_u2031_.spr_u2021_) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00B6_, portionex);
               }

               if (a < s.length()) {
                  label479: {
                     try {
                        this.spr_u2020_.append(new ParagraphEx(this.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getParagraphProperties()));
                     } catch (Exception exception4) {
                        sprnhz = this;
                        exception4.printStackTrace();
                        break label479;
                     }

                     sprnhz = this;
                  }

                  while (sprnhz.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().spr_u201D_.getText().startsWith(" ")) {
                     char[] achar2 = new char[1];
                     boolean flag1 = true;
                     achar2[0] = ' ';
                     char[] axx = achar2;
                     sprnhz = this;
                     String axxx = sprraia.spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(this.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().spr_u201D_.getText(), axx);
                     this.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().spr_u201D_.setText(axxx);
                  }

                  if ((l = a + 1) < s.length() && (s.charAt(l - 1) == '\r' && s.charAt(l) == '\n' || s.charAt(l - 1) == '\n' && s.charAt(l) == '\r')) {
                     l++;
                  }
               }
            }
         } else {
            PortionEx portionex1 = null;
            PortionEx portionex3;

            label449: {
               try {
                  portionex1 = new PortionEx(this.spr_u2031_.spr_u2019_);
               } catch (Exception exception2) {
                  portionex3 = portionex1;
                  exception2.printStackTrace();
                  break label449;
               }

               portionex3 = portionex1;
            }

            portionex3.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
            portionex1.getFill().setFillType(FillFormatType.SOLID);
            portionex1.setLatinFont(new TextFont(s1));
            portionex1.setFontHeight(f2);
            if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprmqjaCurrent.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprmqjaCurrent.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
               portionex1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjaCurrent);
               sprnhz = this;
            } else {
               portionex1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjaCurrent.spr_u254B__u25A1_/* $VF was: spr╋□ */());
               sprnhz = this;
            }

            if (sprnhz.spr_u2031_.spr_u2021_) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00B6_, portionex1);
            }

            label437: {
               try {
                  this.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().append(portionex1);
               } catch (DocumentEditException documenteditexception) {
                  sprnhz = this;
                  documenteditexception.printStackTrace();
                  break label437;
               }

               sprnhz = this;
            }

            while (sprnhz.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().spr_u201D_.getText().startsWith(" ")) {
               char[] achar3 = new char[1];
               boolean flag = true;
               achar3[0] = ' ';
               char[] achar1 = achar3;
               sprnhz = this;
               String s3 = sprraia.spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(this.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().spr_u201D_.getText(), achar1);
               this.spr_u2020_.get(this.spr_u2020_.getCount() - 1).getTextRanges().spr_u201D_.setText(s3);
            }

            sprphja sprphja = sprmkba.spr_u2511__u322B__u20E1_/* $VF was: spr┑㈫⃡ */(sprhhp.spr_u2554__u2520_/* $VF was: spr╔┠ */(s1, f2 * 4.0F / 3.0F), portionex1.getText());
            sprphja.spr_u2581__u2539_/* $VF was: spr▁┹ */(f2 * 4.0F / 3.0F * 1.2F);
            f1 = sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         }
      }

      if (this.spr_u2020_.getCount() > 0 && this.spr_u2020_.get(0).getText() != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(this.spr_u2020_.get(0).getText()))) {
         float f3 = 10.0F;
         float f4 = 50.0F;
         TextAlignmentType textalignmenttype = TextAlignmentType.LEFT;
         if (i == 0) {
            if (super.spr_u2122_ && this.spr_u2026_.getCount() > 0) {
               this.spr_u2026_.removeAt(this.spr_u2026_.getCount() - 1);
            }

            IAutoShape iautoshape = null;

            label369: {
               try {
                  iautoshape = this.spr_u2026_.spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType.RECTANGLE, new sprgeja(f3, f4, f, f1));
               } catch (Exception exception) {
                  iautoshape = iautoshape;
                  exception.printStackTrace();
                  break label369;
               }

               iautoshape = iautoshape;
            }

            label365: {
               iautoshape.getFill().setFillType(FillFormatType.SOLID);
               iautoshape.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
               iautoshape.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjax);
               iautoshape.getTextFrame().isCentered(false);
               iautoshape.getTextFrame().getParagraphs().append(this.spr_u2020_);
               iautoshape.getTextFrame().setAutofitType(TextAutofitType.SHAPE);
               if (this.spr_u2031_.spr_u00AE_ != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(this.spr_u2031_.spr_u00AE_))) {
                  switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2031_.spr_u00AE_)) {
                     case 26:

                        f3 = 10.0F;
                        sprnhz = this;
                        break label365;
                     case 27:
                        f3 = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F
                           - f / 2.0F;
                        sprnhz = this;
                        break label365;
                     case 28:
                        f3 = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f;
                  }
               }

               sprnhz = this;
            }

            if (sprnhz.spr_u2031_.spr_u00A9_ != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(this.spr_u2031_.spr_u00A9_))) {
               iautoshape.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(this.spr_u2031_.spr_u00A9_));
            }

            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body") && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null) {
               spralq spralqx;
               label350: {
                  if ((spralqx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("text-align") != null) {
                     switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralqx.get("text-align").toString())) {
                        case 26:

                           f3 = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F
                              - f / 2.0F;
                           textalignmenttype = TextAlignmentType.CENTER;
                           spralqx = spralqx;
                           break label350;
                        case 27:
                           f3 = 10.0F;
                           textalignmenttype = TextAlignmentType.LEFT;
                           spralqx = spralqx;
                           break label350;
                        case 28:
                           f3 = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f;
                           textalignmenttype = TextAlignmentType.RIGHT;
                     }
                  }

                  spralqx = spralqx;
               }

               if (spralqx.get("background") != null) {
                  sprmqjax = sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(spralqx.get("background").toString());
               }
            }

            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(this.spr_u2031_.spr_u2022_) && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2031_.spr_u2022_) != null) {
               spralq ax;
               if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2031_.spr_u2022_), spralq.class)).get("width") != null) {
                  f = new sprxcq(ax.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (ax.get("height") != null) {
                  f1 = new sprxcq(ax.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (ax.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                  f3 = new sprxcq(ax.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (ax.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                  f4 = new sprxcq(ax.get("margin-top").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (ax.get("margin-left") != null) {
                  f3 = new sprxcq(ax.get("margin-left").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (ax.get("margin-top") != null) {
                  f4 = new sprxcq(ax.get("margin-top").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (ax.get("text-align") != null) {
                  switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(ax.get("text-align").toString())) {
                     case 0:

                        textalignmenttype = TextAlignmentType.LEFT;
                        break;
                     case 1:
                        textalignmenttype = TextAlignmentType.CENTER;
                        break;
                     case 2:
                        textalignmenttype = TextAlignmentType.RIGHT;
                  }
               }
            }

            switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2031_.spr_u00AE_)) {
               case 26:

                  textalignmenttype = TextAlignmentType.CENTER;
                  break;
               case 27:
                  textalignmenttype = TextAlignmentType.LEFT;
                  break;
               case 28:
                  textalignmenttype = TextAlignmentType.RIGHT;
            }

            int i1;
            for (int l1 = i1 = 0; l1 < iautoshape.getTextFrame().getParagraphs().getCount(); l1 = i1) {
               if ("".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(iautoshape.getTextFrame().getParagraphs().get(i1).getText()))) {
                  iautoshape.getTextFrame().getParagraphs().removeAt(i1);
               }

               iautoshape.getTextFrame().getParagraphs().get(i1++).setAlignment(textalignmenttype);
            }

            iautoshape.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjax);
            iautoshape.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjax);
            iautoshape.setTop(f4);
            iautoshape.setLeft(f3);
            if (sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() < f) {
               f = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            }

            iautoshape.setWidth(f);
            iautoshape.setHeight(f1);
            if (this.spr_u2031_.spr_u2020_ > 0.0F) {
               iautoshape.setLeft(iautoshape.getLeft() + this.spr_u2031_.spr_u2020_);
            }

            if (this.spr_u2031_.spr_u00B6_ > 0.0F) {
               iautoshape.setTop(iautoshape.getTop() + this.spr_u2031_.spr_u00B6_);
            }

            if (this.spr_u2031_.spr_u2031_ > 0.0F) {
               iautoshape.setWidth(this.spr_u2031_.spr_u2031_);
            }

            if (this.spr_u2031_.spr_u201C_ > 0.0F) {
               iautoshape.setHeight(this.spr_u2031_.spr_u201C_);
            }
         } else {
            IAutoShape iautoshape1 = null;
            if (super.spr_u2122_ && this.spr_u2026_.getCount() > 0) {
               this.spr_u2026_.removeAt(this.spr_u2026_.getCount() - 1);
            }

            label426: {
               try {
                  f4 = this.spr_u2026_.getCount() == 0
                     ? 10.0F
                     : this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
                  IAutoShape iautoshape3 = iautoshape1 = this.spr_u2026_.spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType.RECTANGLE, new sprgeja(f3, f4, f, f1));
                  iautoshape3.getFill().setFillType(FillFormatType.SOLID);
                  iautoshape3.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
                  iautoshape3.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjax);
                  iautoshape3.getTextFrame().isCentered(false);
                  iautoshape3.getTextFrame().getParagraphs().append(this.spr_u2020_);
                  iautoshape3.getTextFrame().setAutofitType(TextAutofitType.SHAPE);
               } catch (Exception exception1) {
                  sprtyo = sprtyo;
                  exception1.printStackTrace();
                  break label426;
               }

               sprtyo = sprtyo;
            }

            label422: {
               spralq ax;
               if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body")
                  && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null
                  && (ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("text-align") != null) {
                  switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(ax.get("text-align").toString())) {
                     case 26:

                        textalignmenttype = TextAlignmentType.CENTER;
                        sprtyo = sprtyo;
                        break label422;
                     case 27:
                        textalignmenttype = TextAlignmentType.LEFT;
                        sprtyo = sprtyo;
                        break label422;
                     case 28:
                        textalignmenttype = TextAlignmentType.RIGHT;
                  }
               }

               sprtyo = sprtyo;
            }

            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(this.spr_u2031_.spr_u2022_)) {
               spralq spralq;
               if ((spralq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2031_.spr_u2022_), spralq.class)).get("width") != null) {
                  f = new sprxcq(spralq.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("height") != null) {
                  f1 = new sprxcq(spralq.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")) != null) {
                  f3 = new sprxcq(spralq.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")).toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")) != null) {
                  f4 = new sprxcq(spralq.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")).toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("margin-left") != null) {
                  f3 = new sprxcq(spralq.get("margin-left").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("margin-top") != null) {
                  f4 = new sprxcq(spralq.get("margin-top").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("text-align") != null) {
                  switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralq.get("text-align").toString())) {
                     case 26:

                        textalignmenttype = TextAlignmentType.CENTER;
                        break;
                     case 27:
                        textalignmenttype = TextAlignmentType.LEFT;
                        break;
                     case 28:
                        textalignmenttype = TextAlignmentType.RIGHT;
                  }
               }
            }

            switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(this.spr_u2031_.spr_u00AE_)) {
               case 26:

                  textalignmenttype = TextAlignmentType.CENTER;
                  break;
               case 27:
                  textalignmenttype = TextAlignmentType.LEFT;
                  break;
               case 28:
                  textalignmenttype = TextAlignmentType.RIGHT;
            }

            int j1;
            for (int i2 = j1 = 0; i2 < iautoshape1.getTextFrame().getParagraphs().getCount(); i2 = j1) {
               if ("".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(iautoshape1.getTextFrame().getParagraphs().get(j1).getText()))) {
                  iautoshape1.getTextFrame().getParagraphs().removeAt(j1);
               }

               iautoshape1.getTextFrame().getParagraphs().get(j1++).setAlignment(textalignmenttype);
            }

            if (this.spr_u2031_.spr_u00A9_ != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(this.spr_u2031_.spr_u00A9_))) {
               iautoshape1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(this.spr_u2031_.spr_u00A9_));
            }

            iautoshape1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqjax);
            iautoshape1.setTop(f4);
            iautoshape1.setLeft(f3);
            if (sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() < f) {
               f = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            }

            iautoshape1.setWidth(f);
            if (f < 700.0F) {
               iautoshape1.setHeight(f1);
            }

            if (this.spr_u2031_.spr_u2020_ > 0.0F) {
               iautoshape1.setLeft(iautoshape1.getLeft() + this.spr_u2031_.spr_u2020_);
            }

            if (this.spr_u2031_.spr_u00B6_ > 0.0F) {
               iautoshape1.setTop(iautoshape1.getTop() + this.spr_u2031_.spr_u00B6_);
            }

            if (this.spr_u2031_.spr_u2031_ > 0.0F) {
               iautoshape1.setWidth(this.spr_u2031_.spr_u2031_);
            }

            if (this.spr_u2031_.spr_u201C_ > 0.0F) {
               iautoshape1.setHeight(this.spr_u2031_.spr_u201C_);
            }
         }
      }

      super.spr_u2122_ = false;
   }

   @Override
   public void spr_u251C__u2595_/* $VF was: spr├▕ */(String s) {
   }

   @Override
   public void spr_u2591__u2595_/* $VF was: spr░▕ */(String s) {
   }

   @Override
   public void spr_u222D__u25A0_/* $VF was: spr∭■ */(int i, String s, sprmy sprmy, sprtyo sprtyo, sprwvn sprwvn) throws Exception {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201C_, this.spr_u2031_);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2022_, new sprwwz(s, sprmy));
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_, null);
      if (i > 0) {
         this.spr_u2031_ = new spreiz(this.spr_u2031_);
      } else {
         this.spr_u2031_ = new spreiz();
      }

      Iterator iterator = sprtyo.spr_u232D__u2525_/* $VF was: spr⌭┥ */().iterator();

      while (iterator.hasNext()) {
         sprnyja a;
         if (((String)(a = (sprnyja)iterator.next()).getKey()).contains("body")) {
            spralq ax;
            if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(a.getKey()), spralq.class)).get("color") != null) {
               this.spr_u2031_.spr_u2019_.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(ax.get("color").toString()));
               this.spr_u2031_.spr_u2019_.getFill().setFillType(FillFormatType.SOLID);
            }

            label971: {
               if (ax.get("font") != null) {
                  if (ax.get("font").toString().contains(",")) {
                     String[] astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(ax.get("font").toString(), ',');
                     this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(astring[0]));
                     break label971;
                  }

                  this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(ax.get("font").toString()));
               }
            }

            if (ax.get("background") != null) {
               this.spr_u2031_.spr_u00A9_ = ax.get("background").toString();
            }

            if (ax.get("background-color") != null) {
               this.spr_u2031_.spr_u00A9_ = ax.get("background-color").toString();
            }

            label962: {
               if (ax.get("font-family") != null) {
                  if (ax.get("font-family").toString().contains(",")) {
                     String[] astring3 = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(ax.get("font-family").toString(), ',');
                     this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(astring3[0]));
                     break label962;
                  }

                  this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(ax.get("font").toString()));
               }
            }

            if (ax.get("font-size") != null) {
               if ("inherit".equals(ax.get("font-size").toString())) {
                  this.spr_u2031_.spr_u2019_.setFontHeight(18.0F);
               } else {
                  sprxcq sprxcq = new sprxcq(ax.get("font-size").toString());
                  this.spr_u2031_.spr_u2019_.setFontHeight(sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */());
               }
            }
         }
      }

      if (sprwvn != null) {
         for (int j = 0; j < sprwvn.size(); j++) {
            String s6 = (String)sprwvn.get(j);
            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s6) && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(s6) != null) {
               spralq spralqxxxxxxxxxxxxxxxxxxxx;
               label943: {
                  if ((spralqxxxxxxxxxxxxxxxxxxxx = (spralq)sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(s6)).spr_u2447__u00A9_/* $VF was: spr⑇© */("color") != null) {
                     if (sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015V\u0015L\u0015Y\u0010")
                        .equals(spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("color").toString())) {
                        this.spr_u2031_.spr_u2019_.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031_);
                        this.spr_u2031_.spr_u2019_.getFill().setFillType(FillFormatType.SOLID);
                        break label943;
                     }

                     this.spr_u2031_
                        .spr_u2019_
                        .getFill()
                        .getSolidColor()
                        .spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("color").toString()));
                     this.spr_u2031_.spr_u2019_.getFill().setFillType(FillFormatType.SOLID);
                  }
               }

               label937: {
                  if (spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font") != null) {
                     if (spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString().contains(",")) {
                        String[] astring4 = spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString().split(",");
                        this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(astring4[0]));
                        break label937;
                     }

                     this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString()));
                  }
               }

               if (spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("background") != null) {
                  this.spr_u2031_.spr_u00A9_ = spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("background").toString();
               }

               if (spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("background-color") != null) {
                  this.spr_u2031_.spr_u00A9_ = spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("background-color").toString();
               }

               label928: {
                  if (spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-family") != null) {
                     if (spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-family").toString().contains(",")) {
                        String[] astring5 = spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-family").toString().split(",");
                        this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(astring5[0]));
                        break label928;
                     }

                     this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString()));
                  }
               }

               if (spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-size") != null) {
                  sprxcq sprxcq = new sprxcq(spralqxxxxxxxxxxxxxxxxxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-size").toString());
                  this.spr_u2031_.spr_u2019_.setFontHeight(sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */());
               }
            }
         }

         String s5;
         if ((s5 = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class")) != null && s5.trim() != "") {
            String[] astring2 = null;
            if (s5.contains(" ")) {
               astring2 = s5.split(" ");
            }

            int k;
            if (astring2 != null) {
               for (int l1 = k = 0; l1 < astring2.length; l1 = ++k) {
                  Iterator iterator1 = sprtyo.spr_u232D__u2525_/* $VF was: spr⌭┥ */().iterator();

                  while (iterator1.hasNext()) {
                     sprnyja a;
                     if ((a = (sprnyja)iterator1.next()).getKey().toString().contains(new StringBuilder().insert(0, ".").append(astring2[k]).toString())) {
                        spralq ax;
                        if ((ax = (spralq)sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(a.getKey())).spr_u2447__u00A9_/* $VF was: spr⑇© */("color") != null) {
                           this.spr_u2031_
                              .spr_u2019_
                              .getFill()
                              .getSolidColor()
                              .spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("color").toString()));
                           this.spr_u2031_.spr_u2019_.getFill().setFillType(FillFormatType.SOLID);
                        }

                        label909: {
                           if (ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font") != null) {
                              if (ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString().contains(",")) {
                                 ax = ax;
                                 String[] astring1 = ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString().split(",");
                                 this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(astring1[0]));
                                 break label909;
                              }

                              this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString()));
                           }

                           ax = ax;
                        }

                        if (ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("background") != null) {
                           this.spr_u2031_.spr_u00A9_ = ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("background").toString();
                        }

                        if (ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("background-color") != null) {
                           this.spr_u2031_.spr_u00A9_ = ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("background-color").toString();
                        }

                        label900: {
                           if (ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-family") != null) {
                              if (ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-family").toString().contains(",")) {
                                 ax = ax;
                                 String[] astring7 = ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-family").toString().split(",");
                                 this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(astring7[0]));
                                 break label900;
                              }

                              this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString()));
                           }

                           ax = ax;
                        }

                        if (ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-size") != null) {
                           sprxcq sprxcq = new sprxcq(ax.spr_u2447__u00A9_/* $VF was: spr⑇© */("font-size").toString());
                           this.spr_u2031_.spr_u2019_.setFontHeight(sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */());
                        }
                     }
                  }
               }
            }
         }
      }

      sprxxz sprxxz = this.spr_u2046_.spr_u2446__u25A1_/* $VF was: spr⑆□ */(this.spr_u2022_, this.spr_u00A9_);
      PortionFormatEx portionformatex = new PortionFormatEx();
      String s7 = "";
      s7 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "font-family");
      if ("".equals(s7)) {
         s7 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "font");
         if ("".equals(s7)) {
            s7 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "font-family");
            if ("".equals(s7)) {
               s7 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "font");
            }
         }
      }

      if (!"".equals(s7)) {
         if (s7.contains(",")) {
            String[] astring6 = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s7, ',');
            this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(astring6[0]));
         } else {
            this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(s7));
         }
      }

      String s8 = "";
      s8 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "font-size");
      if ("".equals(s8)) {
         s8 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "font-size");
      }

      if (!"".equals(s8)) {
         sprxcq sprxcq = new sprxcq(s8);
         this.spr_u2031_.spr_u2019_.setFontHeight(sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */());
      }

      String s9 = "";
      s9 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "color");
      if ("".equals(s9)) {
         s9 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "color");
      }

      if (!"".equals(s9)) {
         this.spr_u2031_.spr_u2019_.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(s9));
         portionformatex.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(s9));
      }

      String s10 = "";
      s10 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "line-height");
      if ("".equals(s10)) {
         s10 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "line-height");
      }

      if (!"".equals(s10)) {
         sprxcq sprxcq = new sprxcq(s10);
         this.spr_u2031_.spr_u201C_ = sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */();
      }

      String s11 = "";
      s11 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "background");
      if ("".equals(s11)) {
         s11 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "background-color");
         if ("".equals(s11)) {
            s11 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "background");
            if ("".equals(s11)) {
               s11 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "background-color");
            }
         }
      }

      String s1 = "";
      if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body") && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null) {
         spralq a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("background") != null) {
            sprnwba ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
            );
            ax.getSlideBackground().setType(BackgroundType.CUSTOM);
            ax.getSlideBackground().getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(a.get("background").toString()));
            ax.getSlideBackground().getFill().setFillType(FillFormatType.SOLID);
            s1 = a.get("background").toString();
         }

         if (a.get("background-color") != null) {
            sprnwba sprnwbaxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
            );
            sprnwbaxxx.getSlideBackground().setType(BackgroundType.CUSTOM);
            sprnwbaxxx.getSlideBackground().getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(a.get("background-color").toString()));
            sprnwbaxxx.getSlideBackground().getFill().setFillType(FillFormatType.SOLID);
            s1 = a.get("background-color").toString();
         }
      }

      label869: {
         switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
            case 0:
            case 1:

               this.spr_u2031_.spr_u2019_.isItalic(TriState.TRUE);
               break label869;
            case 2:
            case 3:
               this.spr_u2031_.spr_u2019_.isBold(TriState.TRUE);
               break label869;
            case 4:
               this.spr_u2031_.spr_u2019_.setTextUnderlineType(TextUnderlineType.SINGLE);
               break label869;
            case 5:
               String s12;
               if ((s12 = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("size")) != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s12))) {
                  sprxcq sprxcqxxxxxxxxxxxx;
                  sprxcq sprxcqx = sprxcqxxxxxxxxxxxx = new sprxcq(s12);
                  sprxcqx.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
                  if (sprxcqx.spr_u2247__u2514_/* $VF was: spr≇└ */() != '-' && sprxcqxxxxxxxxxxxx.spr_u2247__u2514_/* $VF was: spr≇└ */() != '+') {
                     float f8;
                     if (!Float.isNaN(f8 = sprxcqxxxxxxxxxxxx.spr_u2522__u2530_/* $VF was: spr┢┰ */(Float.NaN))) {
                        this.spr_u2031_.spr_u2019_.setFontHeight(spr_u201D_[(int)spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f8), 1.0, 7.0) - 1]);
                     }
                  } else {
                     float f7;
                     if (!Float.isNaN(f7 = sprxcqxxxxxxxxxxxx.spr_u2522__u2530_/* $VF was: spr┢┰ */(Float.NaN))) {
                        this.spr_u2031_.spr_u2019_.setFontHeight(spr_u201D_[(int)spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f7), -2.0, 4.0) + 2]);
                     }
                  }
               }

               if ((s12 = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002i\u0007m"))) != null && !"".equals(s12)) {
                  TextFont textfont = new TextFont(s12);
                     this.spr_u2031_.spr_u2019_.setComplexScriptFont(textfont);
                  this.spr_u2031_.spr_u2019_.setEastAsianFont(textfont);
                  this.spr_u2031_.spr_u2019_.setLatinFont(textfont);
                  break label869;
               }
               break;
            case 6:
               String ax;
               if ((ax = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("href")) != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(ax))) {
                     this.spr_u2031_.spr_u2019_.setClick(new ClickHyperlink(ax));
                  break label869;
               }
               break;
            case 7:
               float f6 = 20.0F;
               if (this.spr_u2026_.getCount() > 0) {
                  f6 = this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
               }

               sprnwba sprnwba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
               );
               IAutoShape iautoshape = this.spr_u2026_
                  .spr_u2103__u2153_/* $VF was: spr℃⅓ */(
                     ShapeType.RECTANGLE,
                     new sprgeja(
                        0.0F, f6, sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), 5.0F
                     )
                  );
               iautoshape.getFill().setFillType(FillFormatType.SOLID);
               if (!"".equals(s1)) {
                  iautoshape.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(s1));
                  iautoshape.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(s1));
               } else {
                  iautoshape.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031_);
                  iautoshape.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031_);
               }
               break;
            case 8:
               this.spr_u2031_.spr_u2019_.setTextStrikethroughType(TextStrikethroughType.SINGLE);
               break label869;
            case 9:
            case 10:
            case 23:
            case 26:
            case 27:
            case 28:
            default:
               break;
            case 11:
               if (sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */()
                     .compare(
                        sprxxz.spr_u251A_/* $VF was: spr┚ */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u000fWQK\fY\u001f]\u000eM\u0012")),
                        sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0001{")
                     )
                  == 0) {
                  this.spr_u2031_.spr_u2021_ = true;
               }

               String s14;
               if ((s14 = sprxxz.spr_u251A_/* $VF was: spr┚ */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u000fWQK\f]\u001fQ\u001dTQ^\u0013J\u0011Y\b"))) != null) {
                  this.spr_u2031_.spr_u2026_ = true;
                  if (sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */().compare(s14, "bullet") == 0) {
                     this.spr_u2031_.spr_u203C_ = true;
                     this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().setTextTextBulletType(TextBulletType.SYMBOL);
                     String[] astring8;
                     if (sprxxz.spr_u2440__u2516_/* $VF was: spr⑀┖ */("font-family")
                        && (astring8 = sprvlz.spr_u201C__u25A0_/* $VF was: spr“■ */(sprxxz, "font-family")) != null
                        && astring8.length > 0) {
                        this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().isBulletInheritFont(TriState.TRUE);
                        this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().setBulletFont(new TextFont(astring8[0]));
                     }
                  } else if (s14.toLowerCase().startsWith(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ff\u0011e\u0006}\bd\u0001|"))
                     || s14.toLowerCase().startsWith(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0012M\u0011Z\tT\u0010]\b"))) {
                     int l = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ff\u0011e\u0006}\bd\u0001|").length();
                     sprxcq sprxcqxxxxxxxxxx;
                     sprxcq sprxcqx = sprxcqxxxxxxxxxx = new sprxcq(s14, l, s14.length() - 1 - l);
                     NumberedBulletStyle numberedbulletstyle = NumberedBulletStyle.getNumberedBulletStyleFromValue(sprxcqx.spr_u2553__u2531_/* $VF was: spr╓┱ */(-1));
                     sprxcqx.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
                     if (sprxcqx.spr_u2247__u2514_/* $VF was: spr≇└ */() == '\\') {
                        sprxcqxxxxxxxxxx.spr_u257E__u2514_/* $VF was: spr╾└ */();
                     }

                     sprxcqxxxxxxxxxx.spr_u257E__u2514_/* $VF was: spr╾└ */();
                     int j1 = sprxcqxxxxxxxxxx.spr_u2553__u2531_/* $VF was: spr╓┱ */(-1);
                     if (numberedbulletstyle.getValue() >= 0 && j1 >= 0) {
                        ParagraphEx paragraphex = this.spr_u2021_.get(this.spr_u2021_.getCount() - 1);
                        paragraphex.getParagraphProperties().setTextTextBulletType(TextBulletType.NUMBERED);
                        paragraphex.getParagraphProperties().setNumberedBulletStyle(numberedbulletstyle);
                        paragraphex.getParagraphProperties().setNumberedBulletStartWith((short)j1);
                     }

                     String[] astring9;
                     if (sprxxz.spr_u2440__u2516_/* $VF was: spr⑀┖ */("font-family")
                        && (astring9 = sprvlz.spr_u201C__u25A0_/* $VF was: spr“■ */(sprxxz, "font-family")) != null
                        && astring9.length > 0) {
                        this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().isBulletInheritFont(TriState.TRUE);
                        this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().setBulletFont(new TextFont(astring9[0]));
                     }
                  }
               } else if (sprxxz.spr_u2440__u2516_/* $VF was: spr⑀┖ */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011K\u0013\u0015\bY\u001e\u0015\u001fW\tV\b"))) {
                  String s17 = sprxxz.spr_u251A_/* $VF was: spr┚ */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0017gI|\u0005jIk\u000b}\n|"));
                  int i1;
                  if ((i1 = new sprxcq(s17).spr_u2553__u2531_/* $VF was: spr╓┱ */(-1)) > 0) {
                     this.spr_u258B__u2511_/* $VF was: spr▋┑ */(sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */('\t', i1));
                  }

                  this.spr_u2031_.spr_u2026_ = true;
               }
               break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 24:
               new TextParagraphProperties();
               TextParagraphProperties textparagraphproperties = this.spr_u2031_.spr_u201D_;
               sprvlz.spr_u232E__u25A0_/* $VF was: spr⌮■ */(sprxxz, textparagraphproperties, 1024.0F);
               if (!"".equals(s11)) {
                  this.spr_u2031_.spr_u00A9_ = s11;
               }

               if (!"".equals(s7)) {
                  this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(s7));
               }

               if (!"".equals(s9)) {
                  this.spr_u2031_.spr_u2019_.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(s9));
                  this.spr_u2031_.spr_u2019_.getFill().setFillType(FillFormatType.SOLID);
               }

               if (!"".equals(s10)) {
                  sprxcq sprxcq = new sprxcq(s10);
                  this.spr_u2031_.spr_u201C_ = sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               this.spr_u2031_.spr_u201D_.spr_u258E__u3027_/* $VF was: spr▎〧 */(textparagraphproperties);
               this.spr_u2031_.spr_u2018_ = true;
               if (sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0010W\u001fS\rM\u0013L\u0019").equals(s)) {
                  this.spr_u2031_.spr_u2020_ = 30.0F;
               }

               if (sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f9").equals(s)
                  || sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PN").equals(s)
                  || sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f;").equals(s)
                  || sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PH").equals(s)
                  || sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f=").equals(s)
                  || sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PJ").equals(s)) {
                  this.spr_u2031_.spr_u2019_.isBold(TriState.TRUE);
                     break label869;
               }
               break;
            case 21:
               if (super.spr_u2031_) {
                  float f5 = 20.0F;
                  if (this.spr_u2026_.getCount() > 0) {
                     f5 = this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
                  }

                  float f9 = 10.0F;
                  float f10 = 100.0F;
                  float f13 = 5.0F;
                  sprnwba sprnwbaxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                     spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
                  );
                  f10 = sprnwbaxxxxxx.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  IAutoShape iautoshape1 = this.spr_u2026_.spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType.RECTANGLE, new sprgeja(f9, f5, 700.0F, 0.1F));
                  iautoshape1.getFill().setFillType(FillFormatType.SOLID);
                  iautoshape1.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
                  super.spr_u2031_ = false;
                     break label869;
               }
               break;
            case 25:
               String s16;
               if ((s16 = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("src")) != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s16))) {
                  spreen spreenx;
                  if ((spreenx = this.spr_u2504__u203B_/* $VF was: spr┄※ */(s16)) == null) {
                     try {
                        spreenx = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s16);
                     } catch (Exception exception1) {
                     }
                  }

                  float f12 = 50.0F;
                  if (this.spr_u2026_.getCount() > 0) {
                     f12 = this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
                  }

                  float f15 = 10.0F;
                  float f17 = 100.0F;
                  float f19 = 100.0F;
                  if (spreenx != null && spreenx.spr_u2031__u2013_/* $VF was: spr‱– */() > 0L) {
                     try {
                        sprgeja sprgeja = new sprgeja(f15, f12, f17, f19);
                        this.spr_u2026_.spr_u222C__u2153_/* $VF was: spr∬⅓ */(ShapeType.RECTANGLE, spreenx, sprgeja);
                        IEmbedImage iembedimage = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.get(this.spr_u2026_.getCount() - 1), IEmbedImage.class);
                        iembedimage.getFill().setFillType(FillFormatType.NONE);
                        sprgmja imageSize = sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(spreenx);
                        f17 = imageSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 72 / 96;
                        f19 = imageSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 72 / 96;
                        sprnwba sprnwbaFit = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                           spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
                        );
                        if (f17 > sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                           f17 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                        }

                        label820: {
                           spralq axxx;
                           if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body")
                              && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null
                              && (axxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("align") != null) {
                              switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(axxx.get("align").toString())) {
                                 case 26:

                                    f15 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                             .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                             .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                             .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                          / 2.0F
                                       - f17 / 2.0F;
                                    break label820;
                                 case 27:
                                    f15 = 10.0F;
                                    break label820;
                                 case 28:
                                    f15 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                          .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                          .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                          .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                       - f17;
                              }
                           }
                        }

                        if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("img") != null
                           && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("img").toString())) {
                           spralq spralq;
                           label805: {
                              if ((spralq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                                       sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("img").toString()), spralq.class
                                    ))
                                    .get("align")
                                 != null) {
                                 switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralq.get("align").toString())) {
                                    case 26:

                                       f15 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                                .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                                .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                                .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                             / 2.0F
                                          - f17 / 2.0F;
                                       break label805;
                                    case 27:
                                       f15 = 10.0F;
                                       break label805;
                                    case 28:
                                       f15 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                             .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                             .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                             .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                          - f17;
                                 }
                              }
                           }

                           if (spralq.get("color") != null) {
                              iembedimage.getFill()
                                 .getSolidColor()
                                 .spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(spralq.get("color").toString()));
                           }

                           if (spralq.get("width") != null) {
                              f17 = new sprxcq(spralq.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }

                           if (spralq.get("height") != null) {
                              f19 = new sprxcq(spralq.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }

                           if (spralq.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                              f12 = new sprxcq(spralq.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                                 .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }

                           if (spralq.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                              f15 = new sprxcq(spralq.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
                                 .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }
                        }

                        if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class") != null
                           && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class").toString())) {
                           spralq spralqxxx;
                           label788: {
                              if ((spralqxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                                       sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class").toString()), spralq.class
                                    ))
                                    .get("align")
                                 != null) {
                                 switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralqxxx.get("align").toString())) {
                                    case 26:

                                       iembedimage.setLeft(
                                          sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                                   .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                                   .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                                   .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                                / 2.0F
                                             - f17 / 2.0F
                                       );
                                       break label788;
                                    case 27:
                                       iembedimage.setLeft(10.0);
                                       break label788;
                                    case 28:
                                       f15 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                             .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                             .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                             .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                          - f17;
                                 }
                              }
                           }

                           if (spralqxxx.get("color") != null) {
                              iembedimage.getFill()
                                 .getSolidColor()
                                 .spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(spralqxxx.get("color").toString()));
                           }

                           if (spralqxxx.get("width") != null) {
                              f17 = new sprxcq(spralqxxx.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }

                           if (spralqxxx.get("height") != null) {
                              f19 = new sprxcq(spralqxxx.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }

                           if (spralqxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                              f15 = new sprxcq(spralqxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                                 .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }

                           if (spralqxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                              f12 = new sprxcq(spralqxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
                                 .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                           }
                        }

                        if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                           f12 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
                              .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                           f15 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                              .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width") != null) {
                           f17 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
                           f19 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        label767: {
                           if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("align") != null) {
                              switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("align").toString())) {
                                 case 26:

                                    f15 = 10.0F;
                                    break label767;
                                 case 27:
                                    f15 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                             .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                             .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                             .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                          / 2.0F
                                       - f17 / 2.0F;
                                    break label767;
                                 case 28:
                                    f15 = sprnwbaFit.spr_u222F__u2026_/* $VF was: spr∯… */()
                                          .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                          .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                          .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                       - f17;
                              }
                           }
                        }

                        iembedimage.setTop(f12);
                        iembedimage.setLeft(f15);
                        iembedimage.setWidth(f17);
                        iembedimage.setHeight(f19);
                     } catch (Exception exception2) {
                     }
                  } else if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt") != null && !"".equals((String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt"))) {
                     this.spr_u250B__u2595_/* $VF was: spr┋▕ */(i, (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt"), sprtyo);
                  }
               } else if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt") != null) {
                  this.spr_u250B__u2595_/* $VF was: spr┋▕ */(i, (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt"), sprtyo);
               }
               break;
            case 29:
               String axx;
               if ((axx = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("src")) != null && !"".equals(axx)) {
                  spreen spreen = null;

                  try {
                     spreen = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(axx);
                  } catch (Exception exception) {
                  }

                  float f11 = 50.0F;
                  if (this.spr_u2026_.getCount() > 0) {
                     f11 = this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
                  }

                  float f14 = 10.0F;
                  float f16 = 20.0F;
                  float f18 = 20.0F;
                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width") != null) {
                     f16 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
                     f18 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  sprgeja sprgeja = new sprgeja(f14, f11, f16, f18);
                  sprnwba sprnwbaImage = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                     spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
                  );
                  if (spreen != null) {
                     sprhjca sprhjca;
                     label749: {
                        this.spr_u2026_.spr_u215B__u2153_/* $VF was: spr⅛⅓ */(spreen, sprgeja);
                        sprhjca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.get(this.spr_u2026_.getCount() - 1), sprhjca.class);
                        spralq spralqxxxxxxxxxxxxx;
                        if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body")
                           && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null
                           && (spralqxxxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("align")
                              != null) {
                           switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralqxxxxxxxxxxxxx.get("align").toString())) {
                              case 26:

                                 f14 = sprnwbaImage.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                       / 2.0F
                                    - sprhjca.getWidth() / 2.0F;
                                 break label749;
                              case 27:
                                 f14 = 10.0F;
                                 break label749;
                              case 28:
                                 f14 = sprnwbaImage.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    - f16;
                           }
                        }
                     }

                     if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("audio") != null
                        && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("audio").toString())) {
                        spralq spralqxxxxxxxxxxxxxxxxx;
                        label734: {
                           if ((spralqxxxxxxxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                                    sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("audio").toString()), spralq.class
                                 ))
                                 .get("align")
                              != null) {
                              switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralqxxxxxxxxxxxxxxxxx.get("align").toString())) {
                                 case 26:

                                    f14 = sprnwbaImage.spr_u222F__u2026_/* $VF was: spr∯… */()
                                             .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                             .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                             .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                          / 2.0F
                                       - sprhjca.getWidth() / 2.0F;
                                    break label734;
                                 case 27:
                                    f14 = 10.0F;
                                    break label734;
                                 case 28:
                                    f14 = sprnwbaImage.spr_u222F__u2026_/* $VF was: spr∯… */()
                                          .spr_u2539__u2589_/* $VF was: spr┹▉ */()
                                          .spr_u2020__u2153_/* $VF was: spr†⅓ */()
                                          .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                       - f16;
                              }
                           }
                        }

                        if (spralqxxxxxxxxxxxxxxxxx.get("width") != null) {
                           f16 = new sprxcq(spralqxxxxxxxxxxxxxxxxx.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (spralqxxxxxxxxxxxxxxxxx.get("height") != null) {
                           f18 = new sprxcq(spralqxxxxxxxxxxxxxxxxx.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (spralqxxxxxxxxxxxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                           f14 = new sprxcq(spralqxxxxxxxxxxxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                              .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (spralqxxxxxxxxxxxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                           f11 = new sprxcq(spralqxxxxxxxxxxxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
                              .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }
                     }

                     if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class") != null
                        && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class").toString())) {
                        spralq spralqxxxxxxxxxxxxxxxxxxxxxx;
                        if ((spralqxxxxxxxxxxxxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                                 sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class").toString()), spralq.class
                              ))
                              .get("width")
                           != null) {
                           f16 = new sprxcq(spralqxxxxxxxxxxxxxxxxxxxxxx.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (spralqxxxxxxxxxxxxxxxxxxxxxx.get("height") != null) {
                           f18 = new sprxcq(spralqxxxxxxxxxxxxxxxxxxxxxx.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (spralqxxxxxxxxxxxxxxxxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                           f14 = new sprxcq(spralqxxxxxxxxxxxxxxxxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                              .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }

                        if (spralqxxxxxxxxxxxxxxxxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                           f11 = new sprxcq(spralqxxxxxxxxxxxxxxxxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                              .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                        }
                     }

                     if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                        f11 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                           .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                        f14 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                           .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width") != null) {
                        f16 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
                        f18 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     label712: {
                        if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("align") != null) {
                           switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("align").toString())) {
                              case 26:

                                 f14 = 10.0F;
                                 break label712;
                              case 27:
                                 f14 = sprnwbaImage.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                       / 2.0F
                                    - f16 / 2.0F;
                                 break label712;
                              case 28:
                                 f14 = sprnwbaImage.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    - f16;
                           }
                        }
                     }

                     sprhjca.setTop(f11);
                     sprhjca.setLeft(f14);
                     sprhjca.setWidth(f16);
                     sprhjca.setHeight(f18);
                  }
               }
               break;
            case 30:
               String a;
               if ((a = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("src")) != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(a))) {
                  float f = 50.0F;
                  if (this.spr_u2026_.getCount() > 0) {
                     f = this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
                  }

                  float f1 = 20.0F;
                  float f2 = 20.0F;
                  float f3 = 10.0F;
                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width") != null) {
                     f1 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
                     f2 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  sprzwba sprzwba;
                  sprnwba sprnwbaGroup;
                  label675: {
                     sprgeja sprgeja = new sprgeja(10.0F, f, f1, f2);
                     this.spr_u2026_.spr_u2339__u2154_/* $VF was: spr⌹⅔ */(sprazia.spr_u233B__u232B__uFEFF__u2014_/* $VF was: spr⌻⌫﻿— */(a), sprgeja);
                     sprzwba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.get(this.spr_u2026_.getCount() - 1), sprzwba.class);
                     sprnwbaGroup = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
                     );
                     spralq axGroup;
                     if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body")
                        && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null
                        && (axGroup = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("align") != null) {
                        switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(axGroup.get("align").toString())) {
                           case 26:

                              f3 = sprnwbaGroup.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    / 2.0F
                                 - sprzwba.getWidth() / 2.0F;
                              break label675;
                           case 27:
                              f3 = 10.0F;
                              break label675;
                           case 28:
                              f3 = sprnwbaGroup.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f1;
                        }
                     }
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("video") != null
                     && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("video").toString())) {
                     spralq spralqxxxxxxx;
                     label660: {
                        if ((spralqxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                                 sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("video").toString()), spralq.class
                              ))
                              .get("align")
                           != null) {
                           switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralqxxxxxxx.get("align").toString())) {
                              case 26:

                                 f3 = (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class)).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                       / 2.0F
                                    - sprzwba.getWidth() / 2.0F;
                                 break label660;
                              case 27:
                                 f3 = 10.0F;
                                 break label660;
                              case 28:
                                 f3 = (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class)).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    - f1;
                           }
                        }
                     }

                     if (spralqxxxxxxx.get("width") != null) {
                        f1 = new sprxcq(spralqxxxxxxx.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (spralqxxxxxxx.get("height") != null) {
                        f2 = new sprxcq(spralqxxxxxxx.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (spralqxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                        f3 = new sprxcq(spralqxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                           .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (spralqxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                        f = new sprxcq(spralqxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
                           .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class") != null && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class").toString())
                     )
                   {
                     spralq spralqxxxxxxxxxxx;
                     label643: {
                        if ((spralqxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                                 sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class").toString()), spralq.class
                              ))
                              .get("align")
                           != null) {
                           switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralqxxxxxxxxxxx.get("align").toString())) {
                              case 26:

                                 sprzwba.setLeft(
                                    (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class)).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                          / 2.0F
                                       - sprzwba.getWidth() / 2.0F
                                 );
                                 break label643;
                              case 27:
                                 sprzwba.setLeft(10.0);
                                 break label643;
                              case 28:
                                 f3 = (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class)).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    - f1;
                           }
                        }
                     }

                     if (spralqxxxxxxxxxxx.get("width") != null) {
                        f1 = new sprxcq(spralqxxxxxxxxxxx.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (spralqxxxxxxxxxxx.get("height") != null) {
                        f2 = new sprxcq(spralqxxxxxxxxxxx.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (spralqxxxxxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                        f3 = new sprxcq(spralqxxxxxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                           .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }

                     if (spralqxxxxxxxxxxx.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                        f = new sprxcq(spralqxxxxxxxxxxx.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
                           .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                     }
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
                     f = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
                        .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")) != null) {
                     f3 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
                        .spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width") != null) {
                     f1 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
                     f2 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
                  }

                  label622: {
                     if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("align") != null) {
                        switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("align").toString())) {
                           case 26:

                              f3 = 10.0F;
                              sprzwba = sprzwba;
                              break label622;
                           case 27:
                              f3 = (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class)).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    / 2.0F
                                 - f1 / 2.0F;
                              sprzwba = sprzwba;
                              break label622;
                           case 28:
                              f3 = (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class)).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f1;
                        }
                     }

                     sprzwba = sprzwba;
                  }

                  sprzwba.setTop(f);
                     sprzwba.setLeft(f3);
                  sprzwba.setWidth(f1);
                  sprzwba.setHeight(f2);
                  break label869;
               }
               break;
            case 31:
               this.spr_u2031_.spr_u2019_.spr_u2046_ = 30.0F;
               break label869;
            case 32:
               this.spr_u2031_.spr_u2019_.spr_u2046_ = -25.0F;
         }

      }

      sprvlz.spr_u2022__u25A0_/* $VF was: spr•■ */(sprxxz, portionformatex, s);
      float f4 = this.spr_u2031_.spr_u2019_.getFontHeight();
      this.spr_u2031_.spr_u2019_.spr_u2586__u2155_/* $VF was: spr▆⅕ */(portionformatex);
      if (f4 != 18.0F && this.spr_u2031_.spr_u2019_.getFontHeight() == 18.0F) {
         this.spr_u2031_.spr_u2019_.setFontHeight(f4);
      }

      this.spr_u2031_.spr_u2022_ = s;
      String s13 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|"));
      if ("".equals(s13)) {
         s13 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b"));
         if ("".equals(s13)) {
            s13 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "margin-left");
            if ("".equals(s13)) {
               s13 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "margin-left");
            }
         }
      }

      if (!"".equals(s13)) {
         sprxcq sprxcq = new sprxcq(s13);
         this.spr_u2031_.spr_u2020_ = sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */();
      }

      String s15 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx"));
      if ("".equals(s15)) {
         s15 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f"));
         if ("".equals(s15)) {
            s15 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "margin-top");
            if ("".equals(s15)) {
               s15 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "margin-top");
            }
         }
      }

      if (!"".equals(s15)) {
         sprxcq sprxcq = new sprxcq(s15);
         this.spr_u2031_.spr_u00B6_ = sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */();
      }

      String s18 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "width");
      if ("".equals(s18)) {
         s18 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "width");
      }

      if (!"".equals(s18)) {
         sprxcq sprxcq = new sprxcq(s18);
         this.spr_u2031_.spr_u2031_ = sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */();
      }

      String s19 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "height");
      if ("".equals(s19)) {
         s19 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "height");
      }

      if (!"".equals(s19)) {
         sprxcq sprxcq = new sprxcq(s19);
         this.spr_u2031_.spr_u201C_ = sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */();
      }

      String s20 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "align");
      if ("".equals(s20)) {
         s20 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "align");
      }

      if ("".equals(s20)) {
         s20 = this.spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz, "text-align");
      }

      if ("".equals(s20)) {
         s20 = this.spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy, "text-align");
      }

      if (!"".equals(s20)) {
         this.spr_u2031_.spr_u00AE_ = s20;
      }
   }

   @Override
   public void spr_u2501__u25A0_/* $VF was: spr━■ */(int i, sprtyo sprtyo, sprtyo sprtyo2, sprtyo sprtyo3, sprtyo sprtyo4, sprtyo sprtyo5) throws Exception {
      ArrayList arraylist = new ArrayList();
      double d0 = 15.0;

      Iterator a;
      for (Iterator iterator4 = a = sprtyo.spr_u232D__u2525_/* $VF was: spr⌭┥ */().iterator(); iterator4.hasNext(); iterator4 = a) {
         sprnyja sprnyja = (sprnyja)a.next();
         spralq ax;
         if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("tr")
            && (ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("tr"), spralq.class)).get("height") != null) {
            d0 = new sprxcq(ax.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
         }

         String axx;
         spralq axxx;
         sprmy sprmy;
         if ((axx = (String)(sprmy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprnyja.getValue(), sprmy.class)).spr_u2447__u00A9_/* $VF was: spr⑇© */("class")) != null
            && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(axx))
            && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(axx)
            && (axxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(axx), spralq.class)).spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
            d0 = new sprxcq(axxx.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
         }

         if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
            d0 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
         }

         sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, d0);
         d0 = 15.0;
      }

      ArrayList arraylist1 = new ArrayList();
      double d1 = 100.0;
      int k = 0;
      Iterator iterator2 = sprtyo.spr_u232D__u2525_/* $VF was: spr⌭┥ */().iterator();

      while (iterator2.hasNext()) {
         sprnyja ax;
         String[] axx;
         String[] axxx;
         if ((axx = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(String.valueOf((ax = (sprnyja)iterator2.next()).getKey()), ':')).length > 0
            && (axxx = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(axx[1], '|')).length > 0) {
            k = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(axxx[0]);
         }

         if (k == 0) {
            spralq spralqxxx;
            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010l"))
               && (spralqxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0018")), spralq.class))
                     .spr_u2447__u00A9_/* $VF was: spr⑇© */("width")
                  != null) {
               d1 = new sprxcq(spralqxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
            }

            String axxxx;
            spralq axxxxx;
            sprmy sprmyx;
            if ((axxxx = (String)(sprmyx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax.getValue(), sprmy.class)).spr_u2447__u00A9_/* $VF was: spr⑇© */("class")) != null
               && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(axxxx))
               && sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(axxxx)
               && (axxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(axxxx), spralq.class)).get("width") != null) {
               d1 = new sprxcq(axxxxx.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
            }

            if (sprmyx.spr_u2447__u00A9_/* $VF was: spr⑇© */("width") != null) {
               d1 = new sprxcq(sprmyx.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
            }

            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist1, d1);
            d1 = 100.0;
         }
      }

      float f = 10.0F;
      float f1 = 50.0F;
      if (this.spr_u2026_.getCount() > 0) {
         f1 = this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
      }

      Iterator iterator3 = sprtyo.spr_u232D__u2525_/* $VF was: spr⌭┥ */().iterator();

      while (iterator3.hasNext()) {
         sprmy sprmy;
         if ((sprmy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)iterator3.next()).getValue(), sprmy.class))
               .spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|"))
            != null) {
            f = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")).toString())
               .spr_u2516__u2530_/* $VF was: spr┖┰ */();
         }

         if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")) != null) {
            f1 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")).toString())
               .spr_u2516__u2530_/* $VF was: spr┖┰ */();
         }

         if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("margin-left") != null) {
            f = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("margin-left").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
         }

         if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("margin-top") != null) {
            f1 = new sprxcq(sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("margin-top").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
         }
      }

      Double[] adouble = (Double[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(arraylist1, Double.class);
      Double[] adouble1 = (Double[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(arraylist, Double.class);
      ITable itable = this.spr_u2026_.appendTable(f, f1, adouble, adouble1);
      int l = 0;
      int j = 0;
      Iterator iterator1 = sprtyo.spr_u232D__u2525_/* $VF was: spr⌭┥ */().iterator();

      while (iterator1.hasNext()) {
         sprnyja ax;
         String[] axx;
         String[] axxx;
         if ((axx = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(String.valueOf((ax = (sprnyja)iterator1.next()).getKey()), ':')).length > 0
            && (axxx = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(axx[1], '|')).length > 0) {
            l = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(axxx[0]);
            j = sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(axxx[1]);
         }

         itable.get(j, l).getTextFrame().setText(ax.getValue().toString());
         itable.get(j, l)
            .getTextFrame()
            .getParagraphs()
            .get(0)
            .getTextRanges()
            .get(0)
            .setLatinFont(new TextFont(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("%z\ri\b(*i\u0016z\u000b\u007f")));
         itable.get(j, l).getTextFrame().getParagraphs().get(0).setAlignment(TextAlignmentType.CENTER);
         if (sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax.getKey()) != null) {
            sprmy sprmyxxxx;
            if ((sprmyxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax.getKey()), sprmy.class)).spr_u2447__u00A9_/* $VF was: spr⑇© */("font")
               != null) {
               itable.get(j, l)
                  .getTextFrame()
                  .getParagraphs()
                  .get(0)
                  .getTextRanges()
                  .get(0)
                  .setLatinFont(new TextFont(sprmyxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("font").toString()));
            }

            sprmy sprmyx;
            label125: {
               if (sprmyxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("text-align") != null) {
                  switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprmyxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("text-align").toString())) {
                     case 26:

                        itable.get(j, l).getTextFrame().getParagraphs().get(0).setAlignment(TextAlignmentType.CENTER);
                        sprmyx = sprmyxxxx;
                        break label125;
                     case 27:
                        itable.get(j, l).getTextFrame().getParagraphs().get(0).setAlignment(TextAlignmentType.LEFT);
                        sprmyx = sprmyxxxx;
                        break label125;
                     case 28:
                        itable.get(j, l).getTextFrame().getParagraphs().get(0).setAlignment(TextAlignmentType.RIGHT);
                  }
               }

               sprmyx = sprmyxxxx;
            }

            if (sprmyx.spr_u2447__u00A9_/* $VF was: spr⑇© */("height") != null) {
               sprxcq sprxcq = new sprxcq(sprmyxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("height").toString());
               itable.getTableRows().get(l).setHeight(sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */());
            }

            if (sprmyxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("width") != null) {
               sprxcq sprxcq = new sprxcq(sprmyxxxx.spr_u2447__u00A9_/* $VF was: spr⑇© */("width").toString());
               itable.getColumnsList().get(j).setWidth(sprxcq.spr_u2516__u2530_/* $VF was: spr┖┰ */());
            }
         }
      }
   }

   @Override
   public void spr_u215D__u2595_/* $VF was: spr⅝▕ */(int i, float f, float f1, ParagraphCollection paragraphcollection, sprtyo sprtyo) throws Exception {
      int a;
      for (int k1 = a = 0; k1 < paragraphcollection.getCount(); k1 = ++a) {
         if (paragraphcollection.get(a).getText() == null || "".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(paragraphcollection.get(a).getText()))) {
            paragraphcollection.removeAt(a);
         }
      }

      if (paragraphcollection.getCount() > 0
         && paragraphcollection.get(0).getText() != null
         && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(paragraphcollection.get(0).getText()))) {
         float f3 = 10.0F;
         float f2 = 50.0F;
         TextAlignmentType textalignmenttype = TextAlignmentType.LEFT;
         if (i == 0) {
            IAutoShape ax;
            IAutoShape iautoshape4 = ax = this.spr_u2026_.spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType.RECTANGLE, new sprgeja(f3, f2, f, f1));
            iautoshape4.getFill().setFillType(FillFormatType.SOLID);
            iautoshape4.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
            iautoshape4.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
            iautoshape4.getTextFrame().isCentered(false);
            iautoshape4.getTextFrame().getParagraphs().append(paragraphcollection);
            if (this.spr_u2031_.spr_u00A9_ != null && !"".equals(this.spr_u2031_.spr_u00A9_)) {
               ax.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(this.spr_u2031_.spr_u00A9_));
            }

            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body") && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null) {
               spralq axx;
               spralq spralqx;
               label198: {
                  if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("text-align") != null) {
                     sprnwba sprnwba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
                     );
                     switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(axx.get("text-align").toString())) {
                        case 26:

                           textalignmenttype = TextAlignmentType.CENTER;
                           spralqx = axx;
                           break label198;
                        case 27:
                           f3 = 10.0F;
                           textalignmenttype = TextAlignmentType.LEFT;
                           spralqx = axx;
                           break label198;
                        case 28:
                           textalignmenttype = TextAlignmentType.RIGHT;
                     }
                  }

                  spralqx = axx;
               }

               if (spralqx.get("background") != null) {
                  ax.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(axx.get("background").toString()));
                  ax.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(axx.get("background").toString()));
               }
            }

            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(this.spr_u2031_.spr_u2022_)) {
               spralq axStyle;
               if ((axStyle = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2031_.spr_u2022_), spralq.class)).get("width") != null) {
                  f = new sprxcq(axStyle.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (axStyle.get("height") != null) {
                  f1 = new sprxcq(axStyle.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (axStyle.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")) != null) {
                  f3 = new sprxcq(axStyle.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")).toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (axStyle.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")) != null) {
                  f2 = new sprxcq(axStyle.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")).toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (axStyle.get("margin-left") != null) {
                  f3 = new sprxcq(axStyle.get("margin-left").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (axStyle.get("margin-top") != null) {
                  f2 = new sprxcq(axStyle.get("margin-top").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (axStyle.get("background") != null) {
                  ax.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(axStyle.get("background").toString()));
               }

               if (axStyle.get("text-align") != null) {
                  switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(axStyle.get("text-align").toString())) {
                     case 26:

                        textalignmenttype = TextAlignmentType.CENTER;
                        break;
                     case 27:
                        textalignmenttype = TextAlignmentType.LEFT;
                        break;
                     case 28:
                        textalignmenttype = TextAlignmentType.RIGHT;
                  }
               }
            }

            int k;
            for (int i1 = k = 0; i1 < ax.getTextFrame().getParagraphs().getCount(); i1 = k) {
               IAutoShape iautoshape2;
               if ("".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(ax.getTextFrame().getParagraphs().get(k).getText()))) {
                  ax.getTextFrame().getParagraphs().removeAt(k);
                  iautoshape2 = ax;
               } else {
                  ax.getTextFrame().getParagraphs().get(k).setAlignment(textalignmenttype);
                  iautoshape2 = ax;
               }

               iautoshape2.getTextFrame().getParagraphs().get(k).getDefaultCharacterProperties().isBold(this.spr_u2031_.spr_u2019_.isBold());
               TextCharacterProperties textcharacterproperties = ax.getTextFrame().getParagraphs().get(k).getDefaultCharacterProperties();
               k++;
               textcharacterproperties.isItalic(this.spr_u2031_.spr_u2019_.isItalic());
            }

            ax.setTop(f2);
            ax.setLeft(f3);
            ax.setWidth(f);
            ax.setHeight(f1);
            if (this.spr_u2031_.spr_u2020_ > 0.0F) {
               ax.setLeft(this.spr_u2031_.spr_u2020_);
            }

            if (this.spr_u2031_.spr_u00B6_ > 0.0F) {
               ax.setTop(this.spr_u2031_.spr_u00B6_);
            }

            if (this.spr_u2031_.spr_u2031_ > 0.0F) {
               ax.setWidth(this.spr_u2031_.spr_u2031_);
            }

            if (this.spr_u2031_.spr_u201C_ > 0.0F) {
               ax.setHeight(this.spr_u2031_.spr_u201C_);
               return;
            }
         } else {
            f2 = this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getTop() + this.spr_u2026_.get(this.spr_u2026_.getCount() - 1).getHeight() + 10.0F;
            IAutoShape iautoshape1 = this.spr_u2026_.spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType.RECTANGLE, new sprgeja(f3, f2, f, f1));
            iautoshape1.getFill().setFillType(FillFormatType.SOLID);
            iautoshape1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
            iautoshape1.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
            iautoshape1.getTextFrame().isCentered(false);
            iautoshape1.getTextFrame().getParagraphs().append(paragraphcollection);
            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */("body") && sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body") != null) {
               spralq spralqxxx;
               spralq spralqx;
               label245: {
                  if ((spralqxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */("body"), spralq.class)).get("text-align") != null) {
                     sprnwba sprnwba = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.getParent(), GroupShape.class).getParent(), sprnwba.class
                     );
                     switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralqxxx.get("text-align").toString())) {
                        case 26:

                           f3 = sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F
                              - f / 2.0F;
                           textalignmenttype = TextAlignmentType.CENTER;
                           spralqx = spralqxxx;
                           break label245;
                        case 27:
                           f3 = 10.0F;
                           textalignmenttype = TextAlignmentType.LEFT;
                           spralqx = spralqxxx;
                           break label245;
                        case 28:
                           textalignmenttype = TextAlignmentType.RIGHT;
                     }
                  }

                  spralqx = spralqxxx;
               }

               if (spralqx.get("background") != null) {
                  iautoshape1.getShapeStyle()
                     .getLineColor()
                     .spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(spralqxxx.get("background").toString()));
                  iautoshape1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(spralqxxx.get("background").toString()));
               }
            }

            if (sprtyo.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(this.spr_u2031_.spr_u2022_)) {
               spralq spralq;
               if ((spralq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2031_.spr_u2022_), spralq.class)).get("width") != null) {
                  f = new sprxcq(spralq.get("width").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("height") != null) {
                  f1 = new sprxcq(spralq.get("height").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u001dJ\u001bQ\u0012T\u0019^\b")) != null) {
                  f3 = new sprxcq(spralq.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ti\u0016o\rf\bm\u0002|")).toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u000e_\u0015V\bW\f")) != null) {
                  f2 = new sprxcq(spralq.get(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0005z\u0003a\n|\u000bx")).toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("margin-left") != null) {
                  f3 = new sprxcq(spralq.get("margin-left").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("margin-top") != null) {
                  f2 = new sprxcq(spralq.get("margin-top").toString()).spr_u2516__u2530_/* $VF was: spr┖┰ */();
               }

               if (spralq.get("background") != null) {
                  iautoshape1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(spralq.get("background").toString()));
               }

               if (spralq.get("text-align") != null) {
                  switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spralq.get("text-align").toString())) {
                     case 26:

                        textalignmenttype = TextAlignmentType.CENTER;
                        break;
                     case 27:
                        textalignmenttype = TextAlignmentType.LEFT;
                        break;
                     case 28:
                        textalignmenttype = TextAlignmentType.RIGHT;
                  }
               }
            }

            int l;
            for (int j1 = l = 0; j1 < iautoshape1.getTextFrame().getParagraphs().getCount(); j1 = l) {
               IAutoShape iautoshape3;
               if ("".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(iautoshape1.getTextFrame().getParagraphs().get(l).getText()))) {
                  iautoshape1.getTextFrame().getParagraphs().removeAt(l);
                  iautoshape3 = iautoshape1;
               } else {
                  iautoshape1.getTextFrame().getParagraphs().get(l).setAlignment(textalignmenttype);
                  iautoshape3 = iautoshape1;
               }

               iautoshape3.getTextFrame().getParagraphs().get(l).getDefaultCharacterProperties().isBold(this.spr_u2031_.spr_u2019_.isBold());
               TextCharacterProperties textcharacterproperties1 = iautoshape1.getTextFrame().getParagraphs().get(l).getDefaultCharacterProperties();
               l++;
               textcharacterproperties1.isItalic(this.spr_u2031_.spr_u2019_.isItalic());
            }

            if (this.spr_u2031_.spr_u00A9_ != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(this.spr_u2031_.spr_u00A9_))) {
               iautoshape1.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprarja.spr_u257F__u2520_/* $VF was: spr╿┠ */(this.spr_u2031_.spr_u00A9_));
            }

            iautoshape1.setTop(f2);
            iautoshape1.setLeft(f3);
            iautoshape1.setWidth(f);
            iautoshape1.setHeight(f1);
            if (this.spr_u2031_.spr_u2020_ > 0.0F) {
               iautoshape1.setLeft(this.spr_u2031_.spr_u2020_);
            }

            if (this.spr_u2031_.spr_u00B6_ > 0.0F) {
               iautoshape1.setTop(this.spr_u2031_.spr_u00B6_);
            }

            if (this.spr_u2031_.spr_u2031_ > 0.0F) {
               iautoshape1.setWidth(this.spr_u2031_.spr_u2031_);
            }

            if (this.spr_u2031_.spr_u201C_ > 0.0F) {
               iautoshape1.setHeight(this.spr_u2031_.spr_u201C_);
            }
         }
      }
   }

   @Override
   public void spr_u244A__u25A0_/* $VF was: spr⑊■ */(String s, sprmy sprmy) throws Exception {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201C_, this.spr_u2031_);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2022_, new sprwwz(s, sprmy));
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_, null);
      this.spr_u2031_ = new spreiz(this.spr_u2031_);
      sprxxz a = this.spr_u2046_.spr_u2446__u25A1_/* $VF was: spr⑆□ */(this.spr_u2022_, this.spr_u00A9_);
      switch (spr_u2122_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:
         case 1:

            this.spr_u2031_.spr_u2019_.isItalic(TriState.TRUE);
            break;
         case 2:
         case 3:
            this.spr_u2031_.spr_u2019_.isBold(TriState.TRUE);
            break;
         case 4:
            this.spr_u2031_.spr_u2019_.setTextUnderlineType(TextUnderlineType.SINGLE);
            break;
         case 5:
            String axx;
            if ((axx = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("size")) != null && !"".equals(axx.replaceAll(" ", ""))) {
               sprxcq sprxcqxx;
               sprxcq sprxcqx = sprxcqxx = new sprxcq(axx);
               sprxcqx.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
               if (sprxcqx.spr_u2247__u2514_/* $VF was: spr≇└ */() != '-' && sprxcqxx.spr_u2247__u2514_/* $VF was: spr≇└ */() != '+') {
                  float f2;
                  if (!Float.isNaN(f2 = sprxcqxx.spr_u2522__u2530_/* $VF was: spr┢┰ */(Float.NaN))) {
                     this.spr_u2031_.spr_u2019_.setFontHeight(spr_u201D_[(int)spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f2), 1.0, 7.0) - 1]);
                  }
               } else {
                  float f1;
                  if (!Float.isNaN(f1 = sprxcqxx.spr_u2522__u2530_/* $VF was: spr┢┰ */(Float.NaN))) {
                     this.spr_u2031_.spr_u2019_.setFontHeight(spr_u201D_[(int)spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f1), -2.0, 4.0) + 2]);
                  }
               }
            }

            if ((axx = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u001d[\u0019"))) != null
               && !"".equals(axx.replaceAll(" ", ""))) {
               this.spr_u2031_.spr_u2019_.setComplexScriptFont(new TextFont(axx));
               this.spr_u2031_.spr_u2019_.setEastAsianFont(new TextFont(axx));
               this.spr_u2031_.spr_u2019_.setLatinFont(new TextFont(axx));
            }

            if ((axx = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("color")) != null && !"".equals(axx.replaceAll(" ", ""))) {
               new sprxcq(axx).spr_u250C__u2530_/* $VF was: spr┌┰ */(this.spr_u2031_.spr_u2019_.getFill().getSolidColor());
               if (this.spr_u2031_.spr_u2019_.getFill().getSolidColor().spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                  this.spr_u2031_.spr_u2019_.getFill().setFillType(FillFormatType.SOLID);
               }
            }
            break;
         case 6:
            String ax;
            if ((ax = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("href")) != null && !"".equals(ax)) {
               this.spr_u2031_.spr_u2019_.setClick(new ClickHyperlink(ax));
            }
            break;
         case 7:
            if (this.spr_u2021_.getCount() > 1) {
               ParagraphEx paragraphex1;
               int j = (paragraphex1 = this.spr_u2021_.get(this.spr_u2021_.getCount() - 1)).getTextRanges().getCount() - 1 > 0
                  ? paragraphex1.getTextRanges().getCount() - 1
                  : 0;
               if (j > 0 && paragraphex1.getTextRanges().get(j).getFormat().spr_u25A2__u2155_/* $VF was: spr▢⅕ */(this.spr_u2031_.spr_u2019_)) {
                  paragraphex1.getTextRanges()
                     .get(paragraphex1.getTextRanges().getCount() - 1)
                     .spr_u2523__u3180_/* $VF was: spr┣ㆀ */(
                        new StringBuilder()
                           .insert(0, paragraphex1.getTextRanges().get(paragraphex1.getTextRanges().getCount() - 1).spr_u2531__u3180_/* $VF was: spr┱ㆀ */())
                           .append('\u000b')
                           .toString()
                     );
               } else {
                  PortionEx portionex = new PortionEx(this.spr_u2031_.spr_u2019_);
                  portionex.setText(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003"));
                  paragraphex1.getTextRanges().append(portionex);
               }
            }
            break;
         case 8:
            this.spr_u2031_.spr_u2019_.setTextStrikethroughType(TextStrikethroughType.SINGLE);
            break;
         case 9:
            this.spr_u2031_.spr_u201D_.setLevel((short)(this.spr_u2031_.spr_u201D_.getLevel() + 1));
            this.spr_u2031_.spr_u201D_.setTextTextBulletType(TextBulletType.NUMBERED);
            this.spr_u2031_.spr_u201D_.setNumberedBulletStyle(NumberedBulletStyle.BULLET_ARABIC_PERIOD);
            int i = 1;
            if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("start") != null) {
               i = Short.parseShort((String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("start"));
            }

            this.spr_u2031_.spr_u201D_.setNumberedBulletStartWith((short)i);
            break;
         case 10:
            this.spr_u2031_.spr_u201D_.setLevel((short)(this.spr_u2031_.spr_u201D_.getLevel() + 1));
            this.spr_u2031_.spr_u201D_.setTextTextBulletType(TextBulletType.SYMBOL);
            this.spr_u2031_.spr_u201D_.setBulletChar('•');
            break;
         case 11:
            if (sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */()
                  .compare(
                     a.spr_u251A_/* $VF was: spr┚ */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u000fWQK\fY\u001f]\u000eM\u0012")),
                     sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0001{")
                  )
               == 0) {
               this.spr_u2031_.spr_u2021_ = true;
            }

            String s6;
            if ((s6 = a.spr_u251A_/* $VF was: spr┚ */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u000fWQK\f]\u001fQ\u001dTQ^\u0013J\u0011Y\b"))) != null) {
               this.spr_u2031_.spr_u2026_ = true;
               if (sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */().compare(s6, "bullet") == 0) {
                  this.spr_u2031_.spr_u203C_ = true;
                  this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().setTextTextBulletType(TextBulletType.SYMBOL);
                  String[] astring;
                  if (a.spr_u2440__u2516_/* $VF was: spr⑀┖ */("font-family")
                     && (astring = sprvlz.spr_u201C__u25A0_/* $VF was: spr“■ */(a, "font-family")) != null
                     && astring.length > 0) {
                     this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().isBulletInheritFont(TriState.TRUE);
                     this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().setBulletFont(new TextFont(astring[0]));
                  }
               } else if (s6.toLowerCase().startsWith(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ff\u0011e\u0006}\bd\u0001|"))
                  || s6.toLowerCase().startsWith(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0012M\u0011Z\tT\u0010]\b"))) {
                  int k = sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ff\u0011e\u0006}\bd\u0001|").length();
                  sprxcq sprxcqx = new sprxcq(s6, k, s6.length() - 1 - k);
                  int j1 = sprxcqx.spr_u2553__u2531_/* $VF was: spr╓┱ */(-1);
                  sprxcqx.spr_u2326__u2530_/* $VF was: spr⌦┰ */();
                  if (sprxcqx.spr_u2247__u2514_/* $VF was: spr≇└ */() == '\\') {
                     sprxcqx.spr_u257E__u2514_/* $VF was: spr╾└ */();
                  }

                  sprxcqx.spr_u257E__u2514_/* $VF was: spr╾└ */();
                  int k1 = sprxcqx.spr_u2553__u2531_/* $VF was: spr╓┱ */(-1);
                  if (j1 >= 0 && k1 >= 0) {
                     ParagraphEx paragraphex2 = this.spr_u2021_.get(this.spr_u2021_.getCount() - 1);
                     paragraphex2.getParagraphProperties().setTextTextBulletType(TextBulletType.NUMBERED);
                     paragraphex2.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.getNumberedBulletStyleFromValue(j1));
                     paragraphex2.getParagraphProperties().setNumberedBulletStartWith((short)k1);
                  }

                  String[] astring1;
                  if (a.spr_u2440__u2516_/* $VF was: spr⑀┖ */("font-family")
                     && (astring1 = sprvlz.spr_u201C__u25A0_/* $VF was: spr“■ */(a, "font-family")) != null
                     && astring1.length > 0) {
                     this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().isBulletInheritFont(TriState.TRUE);
                     this.spr_u2021_.get(this.spr_u2021_.getCount() - 1).getParagraphProperties().setBulletFont(new TextFont(astring1[0]));
                  }
               }
            } else if (a.spr_u2440__u2516_/* $VF was: spr⑀┖ */(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011K\u0013\u0015\bY\u001e\u0015\u001fW\tV\b"))) {
               String s7 = a.spr_u251A_/* $VF was: spr┚ */(sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0017gI|\u0005jIk\u000b}\n|"));
               int l;
               if ((l = new sprxcq(s7).spr_u2553__u2531_/* $VF was: spr╓┱ */(-1)) > 0) {
                  this.spr_u258B__u2511_/* $VF was: spr▋┑ */(sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */('\t', l));
               }

               this.spr_u2031_.spr_u2026_ = true;
            }
            break;
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
            new TextParagraphProperties();
            TextParagraphProperties paragraphProperties = this.spr_u2031_.spr_u201D_;
            sprvlz.spr_u232E__u25A0_/* $VF was: spr⌮■ */(a, paragraphProperties, 1024.0F);
            String axxx;
            sprxcq sprxcq;
            int i1;
            if ((axxx = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("class")) != null
               && axxx != ""
               && (axxx.charAt(0) == 'O' || axxx.charAt(0) == 'o')
               && (i1 = (sprxcq = new sprxcq(axxx, 1, axxx.length() - 1)).spr_u2553__u2531_/* $VF was: spr╓┱ */(-1)) > 0
               && i1 < 8
               && sprxcq.spr_u222C__u2530_/* $VF was: spr∬┰ */() == 0) {
               paragraphProperties.setLevel((short)i1);
            }

            this.spr_u2031_.spr_u201D_.spr_u258E__u3027_/* $VF was: spr▎〧 */(paragraphProperties);
            this.spr_u2031_.spr_u2018_ = true;
            this.spr_u2021_.append(new ParagraphEx(this.spr_u2031_.spr_u201D_));
            if (sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PM").equals(s)
               || sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f:").equals(s)
               || sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PO").equals(s)
               || sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f<").equals(s)
               || sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("PI").equals(s)
               || sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f>").equals(s)) {
               this.spr_u2031_.spr_u2019_.isBold(TriState.TRUE);
            }
            break;
         case 25:
            ParagraphEx paragraphex = this.spr_u2021_.get(this.spr_u2021_.getCount() - 1);
            String s4 = (String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("src");
            if (paragraphex.getTextRanges().getCount() == 0 && s4 != null && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s4))) {
               String s5 = this.spr_u00AE_.spr_u2339__u2595_/* $VF was: spr⌹▕ */(this.spr_u2019_, s4);

               try {
                  sprgfja imageShape;
                  if ((imageShape = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s5)) != null) {
                     sprrar sprrar = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        this.spr_u2021_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u2580__u3004_/* $VF was: spr▀〄 */(imageShape), sprrar.class
                     );
                     paragraphex.getParagraphProperties().spr_u257A__u3027_/* $VF was: spr╺〧 */().setEmbedImage(sprrar);
                     paragraphex.getParagraphProperties().setTextTextBulletType(TextBulletType.PICTURE);
                  } else if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt") != null && !"".equals((String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt"))) {
                     paragraphex.getParagraphProperties().setTextTextBulletType(TextBulletType.SYMBOL);
                     paragraphex.getParagraphProperties().setBulletChar(((String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt")).charAt(0));
                  }
               } catch (Exception exception) {
                  if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt") != null && !"".equals((String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt"))) {
                     paragraphex.getParagraphProperties().setTextTextBulletType(TextBulletType.SYMBOL);
                     paragraphex.getParagraphProperties().setBulletChar(((String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt")).charAt(0));
                  }
               }
            } else if (sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt") != null) {
               this.spr_u258B__u2511_/* $VF was: spr▋┑ */((String)sprmy.spr_u2447__u00A9_/* $VF was: spr⑇© */("alt"));
            }
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         default:
            break;
         case 31:
            this.spr_u2031_.spr_u2019_.spr_u2046_ = 30.0F;
            break;
         case 32:
            this.spr_u2031_.spr_u2019_.spr_u2046_ = -25.0F;
      }

      PortionFormatEx portionformatex = new PortionFormatEx();
      sprvlz.spr_u2022__u25A0_/* $VF was: spr•■ */(a, portionformatex, s);
      float f = this.spr_u2031_.spr_u2019_.getFontHeight();
      this.spr_u2031_.spr_u2019_.spr_u2586__u2155_/* $VF was: spr▆⅕ */(portionformatex);
      if (!Float.isNaN(f) && f != 18.0F && portionformatex.getFontHeight() == 18.0F) {
         this.spr_u2031_.spr_u2019_.setFontHeight(f);
      }

      if (a.spr_u251A_/* $VF was: spr┚ */("background-color") != null) {
         this.spr_u2031_.spr_u00A9_ = a.spr_u251A_/* $VF was: spr┚ */("background-color").toString();
      }
   }

   private spreen spr_u2504__u203B_/* $VF was: spr┄※ */(String name) throws Exception {
      String resolved = this.spr_u00AE_.spr_u2339__u2595_/* $VF was: spr⌹▕ */(this.spr_u2019_, name);
      return resolved == null ? null : this.spr_u00AE_.spr_u257F__u2595_/* $VF was: spr╿▕ */(resolved);
   }

   private String spr_u25D0__u2595_/* $VF was: spr◐▕ */(sprmy attributes, String name) {
      if (attributes.spr_u2447__u00A9_/* $VF was: spr⑇© */(name) != null) {
         if (!"".equals(
            sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(
               attributes.spr_u2447__u00A9_/* $VF was: spr⑇© */(name).toString()
            )
         )) {
            return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(
               attributes.spr_u2447__u00A9_/* $VF was: spr⑇© */(name).toString()
            );
         }
      }
      return "";
   }

   private String spr_u2521__u2595_/* $VF was: spr┡▕ */(sprxxz attributes, String name) {
      if (attributes.spr_u251A_/* $VF was: spr┚ */(name) != null) {
         if (!"".equals(
            sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(attributes.spr_u251A_/* $VF was: spr┚ */(name))
         )) {
            return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(attributes.spr_u251A_/* $VF was: spr┚ */(name));
         }
      }
      return "";
   }

   public void spr_u215E__u2594_(char[] arg0, int arg1, int arg2) throws java.lang.Exception {
      super.spr_u215E__u2594_((char[])(arg0), (int)(arg1), (int)(arg2));
      return;
   }

   public void spr_u233A__u2595_(char[] arg0, int arg1, int arg2) {
      super.spr_u233A__u2595_((char[])(arg0), (int)(arg1), (int)(arg2));
      return;
   }

}
