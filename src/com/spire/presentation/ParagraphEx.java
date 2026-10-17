package com.spire.presentation;

import com.spire.presentation.packages.sprxbca;

import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.TextRangeCollection;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprcka;
import com.spire.presentation.packages.sprdgz;
import com.spire.presentation.packages.sprelca;
import com.spire.presentation.packages.sprelz;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfdca;
import com.spire.presentation.packages.sprfoz;
import com.spire.presentation.packages.sprgmaa;
import com.spire.presentation.packages.sprhln;
import com.spire.presentation.packages.spridaa;
import com.spire.presentation.packages.sprigz;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkmz;
import com.spire.presentation.packages.sprlla;
import com.spire.presentation.packages.sprmgz;
import com.spire.presentation.packages.sprmmz;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnoca;
import com.spire.presentation.packages.sprnhca;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprokz;
import com.spire.presentation.packages.sprpica;
import com.spire.presentation.packages.sprpmz;
import com.spire.presentation.packages.sprpoz;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprsgz;
import com.spire.presentation.packages.sprspga;
import com.spire.presentation.packages.sprshha;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtnz;
import com.spire.presentation.packages.sprvrx;
import com.spire.presentation.packages.sprvxaa;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprykca;
import com.spire.presentation.packages.sprzmz;
import java.awt.geom.Point2D.Float;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.Iterator;
import java.util.regex.Pattern;

public final class ParagraphEx extends ParagraphPropertiesEx implements sprcka {
   public spridaa spr_u2018_;
   private sprelca spr_u2020_;
   private sprvxaa spr_u2026_;
   private TextRangeCollection spr_u203C_ = new TextRangeCollection();
   public boolean spr_u201D_;
   public sprgmaa spr_u2031_;

   public ParagraphEx spr_u258D__u3027_/* $VF was: spr▍〧 */(TextParagraphProperties textparagraphproperties) throws DocumentEditException {
      ParagraphEx paragraphex1 = null;

      ParagraphEx paragraphex2;
      label33: {
         try {
            paragraphex1 = new ParagraphEx(textparagraphproperties);
         } catch (Exception exception1) {
            paragraphex2 = this;
            exception1.printStackTrace();
            break label33;
         }

         paragraphex2 = this;
      }

      ((ParagraphPropertiesEx)paragraphex2).spr_u201D_.spr_u2590__u3027_/* $VF was: spr▐〧 */(((ParagraphPropertiesEx)paragraphex1).spr_u201D_);
      int a;
      if (this.spr_u203C_.getCount() > 0) {
         for (int j = a = 0; j < this.spr_u203C_.getCount(); j = a) {
            TextRangeCollection textrangecollection = paragraphex1.spr_u203C_;
            PortionEx portionex = this.spr_u203C_.get(a);
            a++;
            textrangecollection.append(portionex.spr_u2542__u2156_/* $VF was: spr╂⅖ */(((ParagraphPropertiesEx)paragraphex1).spr_u201D_.spr_u00B6_));
         }
      } else {
         try {
            paragraphex1.spr_u203C_.append(new PortionEx(((ParagraphPropertiesEx)paragraphex1).spr_u201D_.spr_u00B6_));
            return paragraphex1;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return paragraphex1;
   }

   public String getText() {
      return this.spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
   }

   public TextParagraphProperties spr_u2515__u2156_/* $VF was: spr┕⅖ */(ActiveSlide[] aactiveslide, sprodr[] asprodr) {
      sprelca a = this.spr_u2020_;
      if (this.spr_u2020_ == null || a.spr_u2031_.spr_u201D_ != a.spr_u203C_) {
         this.spr_u2020_ = a = this.spr_u2523__u2156_/* $VF was: spr┣⅖ */();
      }

      aactiveslide[0] = a.spr_u2018_;
      asprodr[0] = a.spr_u2020_;
      return a.spr_u201D_;
   }

   public void spr_u2019__u2156_/* $VF was: spr’⅖ */(sprmmz sprmmz, sprwvn sprwvn, int i) throws Exception {
      this.getTextRanges().clear();
      this.spr_u322C__u20DD__u2155_/* $VF was: spr㈬⃝⅕ */(sprwvn, i);

      for (Object __recoveredObject114 : sprmmz.spr_u25CF__u253A_/* $VF was: spr●┺ */()) { sprkgr sprkgr = (sprkgr)__recoveredObject114;
         int j = this.getTextRanges().append(new PortionEx());
         if (sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("sl\u007f}=zwhi").equals(sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            sprdgz a;
            if ((a = (sprdgz)sprkgr).spr_u2523__u00AC_/* $VF was: spr┣¬ */() != null
               && a.spr_u2523__u00AC_/* $VF was: spr┣¬ */().contains(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("|G2\n~"))) {
               String[] astring = a.spr_u2523__u00AC_/* $VF was: spr┣¬ */().split(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */(";ku&9"));

               int ax;
               for (int l = ax = 0; l < astring.length; l = ax) {
                  if (ax != 0) {
                     j = this.getTextRanges().append(new PortionEx());
                     this.getTextRanges().get(j).spr_u2523__u3180_/* $VF was: spr┣ㆀ */(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("K"));
                     j = this.getTextRanges().append(new PortionEx());
                  }

                  PortionEx portionex = this.getTextRanges().get(j);
                  String s = astring[ax];
                  ax++;
                  portionex.spr_u2595__u2155_/* $VF was: spr▕⅕ */(s, sprwvn, a.spr_u2155__u2516_/* $VF was: spr⅕┖ */());
               }
            } else if (a.spr_u2523__u00AC_/* $VF was: spr┣¬ */() != null && a.spr_u2523__u00AC_/* $VF was: spr┣¬ */().equals("<#>") && this.getTextRanges().get(j).getField() == null) {
               this.getTextRanges().get(j).spr_u251F__u2156_/* $VF was: spr┟⅖ */(new Field(FieldType.spr_u2500__u2540_/* $VF was: spr─╀ */()));
            } else {
               this.getTextRanges().get(j).spr_u2595__u2155_/* $VF was: spr▕⅕ */(a.spr_u2523__u00AC_/* $VF was: spr┣¬ */(), sprwvn, a.spr_u2155__u2516_/* $VF was: spr⅕┖ */());
            }
         } else if (sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("}bqs3she").equals(sprkgr.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            this.getTextRanges().get(j).spr_u2595__u2155_/* $VF was: spr▕⅕ */(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("I"), sprwvn, null);
         } else {
            this.getTextRanges().get(j).spr_u2595__u2155_/* $VF was: spr▕⅕ */(sprkgr.spr_u201D__u253B_/* $VF was: spr”┻ */(), sprwvn, null);
         }
      }
   }

   public sprykca spr_u258D__u2155_/* $VF was: spr▍⅕ */() {
      sprelca a = this.spr_u2020_;
      if (this.spr_u2020_ == null || a.spr_u2031_.spr_u201D_ != a.spr_u203C_) {
         this.spr_u2020_ = a = this.spr_u2523__u2156_/* $VF was: spr┣⅖ */();
      }

      return a.spr_u224C__u2533_/* $VF was: spr≌┳ */();
   }

   public void addComment(ICommentAuthor icommentauthor, ISlide islide, IAutoShape iautoshape, PortionEx portionex, String s) throws Exception {
      float f = 0.0F;
      float a = iautoshape.getLeft();
      float ax = iautoshape.getTop();
      float axx = iautoshape.getWidth();
      float axxx = iautoshape.getHeight();
      if (iautoshape.getTextFrame() != null) {
         int i = 0;

         int axxxx;
         for (int l4 = axxxx = 0; l4 < iautoshape.getTextFrame().getParagraphs().getCount(); i++) {
            l4 = ++axxxx;
         }

         TextParagraphProperties[] atextparagraphproperties = iautoshape.getTextFrame().getTextStyleCache();
         ParagraphCollection axxxxx = iautoshape.getTextFrame().getParagraphs();
         float axxxxxx = iautoshape.getTextFrame().getTextRange().getParagraph().getLineSpacing();
         TextAnchorType axxxxxxx = iautoshape.getTextFrame().getAnchoringType();
         VerticalTextType verticaltexttype = iautoshape.getTextFrame().getVerticalTextType();
         sprnhca sprnhca = new sprnhca(
            atextparagraphproperties,
            axxxxx,
            axx,
            axxx,
            i,
            axxxxxx,
            true,
            axxxxxxx,
            true,
            iautoshape.getSlide(),
            null,
            null,
            FontCollectionIndex.NONE,
            1.0F,
            0.0F,
            islide.getSlideNumber(),
            iautoshape,
            verticaltexttype,
            null
         );
         String s1 = portionex.getText();
         float f6 = sprnhca.spr_u21A1_[0].spr_u2122_ / sprnhca.spr_u21A1_[0].spr_u201D_.spr_u201D_;
         float f7 = 0.0F;
         float f8 = (axxx - sprnhca.spr_u232E__u2013_/* $VF was: spr⌮– */()) / 2.0F;
         float f9 = 0.0F;
         float f10 = 0.0F;

         int axxxxxxxx;
         for (int l3 = axxxxxxxx = 0; l3 < axxxxx.get(0).getTextRanges().getCount(); l3 = ++axxxxxxxx) {
            if (axxxxx.get(0).getTextRanges().get(axxxxxxxx).getText().contains(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e"))) {
               f += 15.0F;
            }

            String s2 = axxxxx.get(0).getTextRanges().get(axxxxxxxx).getText();
            if (s1.equals(s2)) {
               String axxxxxxxxx = sprnhca.spr_u21A1_[0].spr_u00B6_.getText();
               int axxxxxxxxxx = sprnhca.spr_u21A1_[0].spr_u201D_.spr_u201D_;
               int axxxxxxxxxxx;
               int axxxxxxxxxxxx = (axxxxxxxxxxx = axxxxxxxxx.indexOf(s2)) / axxxxxxxxxx + 1;
               int k1 = axxxxx.get(0).getTextRanges().get(axxxxxxxx).getText().length();
               int l1 = 1;
               int i2 = 1;
               int j2 = 0;
               int k2 = 0;
               sprvrx sprvrx = new sprvrx();

               int axxxxxxxxxxxxx;
               for (int i4 = axxxxxxxxxxxxx = 0; i4 < sprnhca.spr_u21A1_.length; i4 = axxxxxxxxxxxxx) {
                  int i5 = sprnhca.spr_u21A1_[axxxxxxxxxxxxx].spr_u201D_.spr_u201D_;
                  axxxxxxxxxxxxx++;
                  sprvrx.add(i5);
               }

               int[] aint1 = new int[sprvrx.size()];
               int k5 = 1;
               int[] aint = aint1;
               int axxxxxxxxxxxxxx = 0;
               Iterator axxxxxxxxxxxxxxx;
               Iterator iterator1 = axxxxxxxxxxxxxxx = sprvrx.iterator();

               while (iterator1.hasNext()) {
                  Integer axxxxxxxxxxxxxxxx = (Integer)axxxxxxxxxxxxxxx.next();
                  iterator1 = axxxxxxxxxxxxxxx;
                  int j5 = axxxxxxxxxxxxxx;
                  k5 = axxxxxxxxxxxxxxxx;
                  axxxxxxxxxxxxxx++;
                  aint[j5] = k5;
               }

int j3; // recovered missing int local from for initializer
               for (int j4 = j3 = 0; j4 < aint.length; j4 = ++j3) {
                  if (axxxxxxxxxxx <= aint[j3]) {
                     j2 = axxxxxxxxxxx - (j3 > 0 ? aint[j3 - 1] : 0);
                     l1 = j3 + 1;
                     break;
                  }
               }

               int k3;
               l3 = k3 = 0;

               while (true) {
                  if (l3 >= aint.length) {
                     l3 = l1;
                     break;
                  }

                  if (k1 <= aint[k3]) {
                     k2 = k1 - (k3 > 0 ? aint[k3 - 1] : 0);
                     i2 = k3 + 1;
                     l3 = l1;
                     break;
                  }

                  l3 = ++k3;
               }

               float f13;
               if (l3 == i2) {
                  f7 = (j2 + k2) * f6;
                  f13 = axx;
               } else {
                  f7 = k2 * f6;
                  f13 = axx;
               }

               f9 = (f13 - sprnhca.spr_u21A1_[i2 - 1].spr_u2122_) / 2.0F + f;
               if (axxxxxxxxxxxx == 1 && i2 == 1) {
                  f10 = ax + f8;
               } else {
                  axxxxxxxxxxxx = i2;
                  float f12 = 0.0F;

                  for (int k4 = axxxxxxxxxxxx; k4 > 1; k4 = axxxxxxxxxxxx) {
                     sprfdca sprfdca = sprnhca.spr_u21A1_[axxxxxxxxxxxx - 1];
                     axxxxxxxxxxxx--;
                     f12 += sprfdca.spr_u00A9_;
                  }

                  f10 = ax + f8 + f12;
               }
            }
         }

         float f11 = a + f7 + f9;
         islide.addComment(icommentauthor, s, new Float(f11, f10), new Date());
      }
   }

   public void setText(String s) {
      try {
         this.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
      } catch (AppException appexception) {
         appexception.printStackTrace();
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      }
   }

   public String spr_u2531__u3180_/* $VF was: spr┱ㆀ */() {
      String s = "";

      int a;
      for (int j = a = 0; j < this.spr_u203C_.getCount(); j = a) {
         PortionEx portionex = this.spr_u203C_.get(a);
         a++;
         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, portionex.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
      }

      return s;
   }

   public int spr_u2534__u2156_/* $VF was: spr┴⅖ */() {
      ParagraphCollection a;
      return (a = (ParagraphCollection)((ParagraphPropertiesEx)this).spr_u2031_) != null ? a.spr_u203C__u3020_/* $VF was: spr‼〠 */(this) : -1;
   }

   public String spr_u2242__u253F_/* $VF was: spr≂┿ */() {
      StringBuilder stringbuilder = new StringBuilder();
      Iterator a;
      Iterator iterator1 = a = this.spr_u203C_.iterator();

      while (iterator1.hasNext()) {
         PortionEx ax = (PortionEx)a.next();
         iterator1 = a;
         stringbuilder.append(ax.spr_u203C_);
      }

      return stringbuilder.toString();
   }

   public void appendFromLatexMathCode(String s) throws Exception {
      this.spr_u2594__u2156_/* $VF was: spr▔⅖ */().spr_u21C7__u3004_/* $VF was: spr⇇〄 */(s, this);
   }

   public void spr_u2523__u3180_/* $VF was: spr┣ㆀ */(String s) throws AppException, DocumentEditException {
      try {
         if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, ParagraphCollection.spr_u2022_) == -1) {
            if (this.getTextRanges().getCount() < 1) {
               this.getTextRanges().clear();
               this.getTextRanges().append(new PortionEx(s));
               return;
            }

            PortionFormatEx portionformatex = this.getTextRanges().get(0).getFormat();
            this.getTextRanges().clear();
            this.getTextRanges().append(new PortionEx(portionformatex, s));
            return;
         }

         sprvrx sprvrx = new sprvrx();
         sprvrx = this.spr_u2525__u2156_/* $VF was: spr┥⅖ */(s, sprvrx);
         if (this.getTextRanges().getCount() < 1) {
            this.getTextRanges().clear();
            Iterator a;
            Iterator iterator3 = a = sprvrx.iterator();

            while (iterator3.hasNext()) {
               String ax = (String)a.next();
               iterator3 = a;
               this.getTextRanges().append(new PortionEx(ax));
            }
         } else {
            PortionFormatEx portionformatex1 = this.getTextRanges().get(0).getFormat();
            this.getTextRanges().clear();
            Iterator iterator1;
            Iterator iterator2 = iterator1 = sprvrx.iterator();

            while (iterator2.hasNext()) {
               String a = (String)iterator1.next();
               iterator2 = iterator1;
               this.getTextRanges().append(new PortionEx(portionformatex1, a));
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void spr_u253F__u2156_/* $VF was: spr┿⅖ */(ParagraphEx paragraphex1) throws DocumentEditException {
      int j = 0;
      ((ParagraphPropertiesEx)this).spr_u201D_.spr_u258E__u3027_/* $VF was: spr▎〧 */(paragraphex1.getParagraphProperties());

      for (int a = 0; j < paragraphex1.getTextRanges().getCount(); j = ++a) {
         try {
            this.spr_u203C_.append(new PortionEx(paragraphex1.getTextRanges().get(a)));
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void spr_u2556__u2156_/* $VF was: spr╖⅖ */(TextCharacterProperties textcharacterproperties) {
      if (this.spr_u203C_ != null && sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this.spr_u203C_, textcharacterproperties)) {
         this.spr_u2020_ = null;
      }

      this.spr_u2026_.spr_u222E__u25A4_/* $VF was: spr∮▤ */(this);
   }

   public ParagraphEx(ParagraphEx paragraphex1) throws Exception {
      this();
      this.spr_u253F__u2156_/* $VF was: spr┿⅖ */(paragraphex1);
   }

   public void spr_u258B__u2155_/* $VF was: spr▋⅕ */(ParagraphEx paragraphex1) throws DocumentEditException {
      ((ParagraphPropertiesEx)this).spr_u201D_.spr_u258E__u3027_/* $VF was: spr▎〧 */(((ParagraphPropertiesEx)paragraphex1).spr_u201D_);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2030__u2156_/* $VF was: spr‰⅖ */(sprcjz sprcjz, sprfoz sprfoz, sprzmz sprzmz) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String s = "urn:oasis:names:tc:opendocument:xmlns:text:1.0";
      sprykca a;
      sprmmz sprmmz;
      sprfoz sprfozx;
      if ((a = this.spr_u258D__u2155_/* $VF was: spr▍⅕ */()).spr_u2155__u2155_/* $VF was: spr⅕⅕ */() != TextBulletType.NONE
         && a.spr_u2155__u2155_/* $VF was: spr⅕⅕ */() != TextBulletType.UN_DEFINED) {
         int ax = this.getDepth() + 1;
         sprkmz axx = sprfoz.spr_u3020__u2592_/* $VF was: spr〠▒ */(sprcjz, this, ax);
         sprmmz = (sprmmz)this.spr_u2326__u2156_/* $VF was: spr⌦⅖ */(ax, sprzmz, axx).spr_u25A1__u253B_/* $VF was: spr□┻ */("p", s);
         sprfozx = sprfoz;
      } else {
         sprmmz = (sprmmz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("p", s);
         sprfozx = sprfoz;
      }

      sprokz sprokz = sprfozx.spr_u2518__u2592_/* $VF was: spr┘▒ */(new StringBuilder().insert(0, "P").append(sprcjz.spr_u203B_++).toString());
      sprokz.spr_u252A__u2593_/* $VF was: spr┪▓ */(sprsgz.spr_u2020_);
      sprmmz.spr_u2154__u2591_/* $VF was: spr⅔░ */(sprokz);
      sprokz.spr_u2504__u2593_/* $VF was: spr┄▓ */();
      sprykca sprykcax;
      switch (sprpica.spr_u203C_[a.spr_u2526__u00AC_/* $VF was: spr┦¬ */().ordinal()]) {
         case 1:

            sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2526__u2592_/* $VF was: spr┦▒ */(sprmgz.spr_u00B6_);
            sprykcax = a;
            break;
         case 2:
            sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2526__u2592_/* $VF was: spr┦▒ */(sprmgz.spr_u2019_);
            sprykcax = a;
            break;
         case 3:
            sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2526__u2592_/* $VF was: spr┦▒ */(sprmgz.spr_u00A9_);
            sprykcax = a;
            break;
         case 4:
            sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2526__u2592_/* $VF was: spr┦▒ */(sprmgz.spr_u2018_);
            sprykcax = a;
            break;
         default:
            sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2526__u2592_/* $VF was: spr┦▒ */(sprmgz.spr_u201D_);
            sprykcax = a;
      }

      if (!Double.isNaN(sprykcax.spr_u21AE__u00A9_/* $VF was: spr↮© */())) {
         sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u322D__u20DF__u2592_/* $VF was: spr㈭⃟▒ */(a.spr_u21AE__u00A9_/* $VF was: spr↮© */());
      }

      if (!Double.isNaN(a.spr_u2534__u00A9_/* $VF was: spr┴© */())) {
         sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2525__u2593_/* $VF was: spr┥▓ */(a.spr_u2534__u00A9_/* $VF was: spr┴© */());
      }

      if (!Double.isNaN(a.spr_u2508__u00AC_/* $VF was: spr┈¬ */())) {
         sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u203C__u2593_/* $VF was: spr‼▓ */(a.spr_u2508__u00AC_/* $VF was: spr┈¬ */() * -1.0F);
      }

      if (!Double.isNaN(a.spr_u322F__u20E0__u00AC_/* $VF was: spr㈯⃠¬ */())) {
         sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2581__u2592_/* $VF was: spr▁▒ */(a.spr_u322F__u20E0__u00AC_/* $VF was: spr㈯⃠¬ */() * -1.0F);
      }

      if (!Double.isNaN(a.spr_u2595__u2544_/* $VF was: spr▕╄ */())) {
         sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u250A__u2593_/* $VF was: spr┊▓ */(a.spr_u2595__u2544_/* $VF was: spr▕╄ */());
      }

      if (!Double.isNaN(a.spr_u2542__u00AC_/* $VF was: spr╂¬ */())) {
         sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2520__u2593_/* $VF was: spr┠▓ */(a.spr_u2542__u00AC_/* $VF was: spr╂¬ */());
      }

      Iterator iterator;
      Iterator iterator1 = iterator = this.getTextRanges().iterator();

      while (iterator1.hasNext()) {
         PortionEx ax = (PortionEx)iterator.next();
         iterator1 = iterator;
         ax.spr_u2156__u2155_/* $VF was: spr⅖⅕ */(sprcjz, sprfoz, sprmmz);
      }
   }

   public ParagraphEx(TextParagraphProperties textparagraphproperties) throws Exception {
      this();
      ((ParagraphPropertiesEx)this).spr_u201D_.spr_u258E__u3027_/* $VF was: spr▎〧 */(textparagraphproperties);
   }

   public sprzmz spr_u2326__u2156_/* $VF was: spr⌦⅖ */(int i, sprzmz sprzmz, sprkmz sprkmz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s = "urn:oasis:names:tc:opendocument:xmlns:text:1.0";
      sprpoz a = (sprpoz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("list", s);
      a.spr_u2021__u2592_/* $VF was: spr‡▒ */(sprkmz);
      sprzmz sprzmzx = a.spr_u25A1__u253B_/* $VF was: spr□┻ */("list-item", s);
      return i > 1 ? this.spr_u2326__u2156_/* $VF was: spr⌦⅖ */(i - 1, sprzmzx, sprkmz) : sprzmzx;
   }

   public ParagraphCollection spr_u2594__u2156_/* $VF was: spr▔⅖ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_, ParagraphCollection.class);
   }

   @sprtea
   public void spr_u00B6__u2157_/* $VF was: spr¶⅗ */() throws Exception {
      int a;
      int l = a = 0;

      while (l < this.getTextRanges().getCount()) {
         sprspga sprspga = null;
         int j = 0;
         int k = 0;
         int[] aint2 = new int[1];
         boolean flag = true;
         aint2[0] = j;
         int[] aint = aint2;
         int[] aint3 = new int[1];
         flag = true;
         aint3[0] = k;
         int[] aint1 = aint3;
         sprspga[] asprspga1 = new sprspga[1];
         flag = true;
         asprspga1[0] = sprspga;
         sprspga[] ax = asprspga1;
         this.spr_u2446__u2156_/* $VF was: spr⑆⅖ */(a, aint, aint1, ax);
         j = aint[0];
         k = aint1[0];
         ClickHyperlink axx;
         if ((sprspga = asprspga1[0]) != null
            && j >= 0
            && k >= 0
            && (axx = this.spr_u00A9__u2157_/* $VF was: spr©⅗ */(j, k)) != null
            && !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(axx.getAddress())) {
            this.spr_u257E__u2156_/* $VF was: spr╾⅖ */(j, k, sprspga, axx);
         }

         if (k == -1) {
            break;
         }

         l = a = k + 1;
      }
   }

   public void addStrComment(ICommentAuthor icommentauthor, ISlide islide, IAutoShape iautoshape, String s, String s1) throws Exception {
      if (iautoshape.getTextFrame() != null) {
         sprvrx sprvrx = new sprvrx();
         StringBuilder stringbuilder = new StringBuilder();
         sprnhca sprnhca = ((sprenr)iautoshape).spr_u201C_.spr_u2551__u3027_/* $VF was: spr║〧 */((ShapeNode)iautoshape);

         int a;
         for (int j4 = a = 0; j4 < iautoshape.getTextFrame().getParagraphs().getCount(); j4 = a) {
            sprvrx sprvrxx = new sprvrx();

            int ax;
            for (int i3 = ax = 0; i3 < iautoshape.getTextFrame().getParagraphs().get(a).getTextRanges().getCount(); i3 = ax) {
               PortionEx portionex = iautoshape.getTextFrame().getParagraphs().get(a).getTextRanges().get(ax);
               stringbuilder.append(portionex.getText());
               ax++;
               sprvrxx.add(portionex.getText());
            }

            a++;
            sprvrx.add(sprvrxx);
         }

         String s4 = stringbuilder.toString().replaceAll(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("K"), "");
         sprvrx sprvrxx = new sprvrx();
         int i2 = 0;

         int j2;
         for (int j3 = j2 = 0; j3 < sprnhca.spr_u21A1_.length; j3 = j2) {
            sprfdca sprfdca = sprnhca.spr_u21A1_[j2];
            int k = 0;
            int ax = sprfdca.spr_u00AE_.spr_u2031_;
            int i1 = sprfdca.spr_u00AE_.spr_u201D_;
            if (j2 > 0 && ax == 0 && i1 == 0) {
               i2++;
            }

            for (int k3 = ax; k3 <= sprfdca.spr_u201D_.spr_u2031_; k3 = ++ax) {
               String axx;
               int j1 = (axx = (String)((sprvrx)sprvrx.get(i2)).get(ax)).length();
               int k1;
               String s7;
               if (ax == sprfdca.spr_u00AE_.spr_u2031_ && ax == sprfdca.spr_u201D_.spr_u2031_) {
                  s7 = axx;
                  k1 = sprfdca.spr_u201D_.spr_u201D_ - sprfdca.spr_u00AE_.spr_u201D_;
               } else if (ax == sprfdca.spr_u00AE_.spr_u2031_) {
                  k1 = j1 - i1;
                  s7 = axx;
               } else if (ax == sprfdca.spr_u201D_.spr_u2031_) {
                  s7 = axx;
                  k1 = sprfdca.spr_u201D_.spr_u201D_;
               } else {
                  k1 = j1;
                  s7 = axx;
               }

               String axxx = s7.substring(i1, Math.min(i1 + k1, j1)).replaceAll(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f"), "");
               k += axxx.length();
               if (ax >= sprfdca.spr_u201D_.spr_u2031_) {
                  break;
               }

               i1 = 0;
            }

            j2++;
            sprvrxx.add(k);
         }

         String s5 = s;
         sprvrx sprvrxxx = this.spr_u257B__u2156_/* $VF was: spr╻⅖ */(sprvrxx, s4);
         Pattern pattern = Pattern.compile(AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("~p\by\n\u001d"));

         int k2;
         for (int l3 = k2 = 0; l3 < sprnhca.spr_u21A1_.length; l3 = ++k2) {
            float f2 = (int)sprnhca.spr_u21A1_[k2].spr_u203C_ * s5.length();
            String s6 = (String)sprvrxxx.get(k2);
            int l2 = -1;

            for (String s8 = s6; (l2 = s8.indexOf(s5, l2 + 1)) != -1; s8 = s6) {
               float f3 = sprnhca.spr_u21A1_[k2].spr_u2019_;
               float f4 = 0.0F;

               int ax;
               for (int i4 = ax = 0; i4 < l2; i4 = ++ax) {
                  int axx = s6.charAt(ax);
                  float f = (int)sprnhca.spr_u21A1_[k2].spr_u203C_;
                  if (axx >= 'A' && axx <= 'Z' || axx >= 'a' && axx <= 'z') {
                     f = (float)(f * 0.45);
                  }

                  if (pattern.matcher(String.valueOf(axx)).matches()) {
                     f = (float)(f / 1.7);
                  }

                  if (axx == '\t') {
                     float f1 = (float)Math.floor(1.0F + f3 / 72.0F) * 72.0F - f3;
                     f3 += f1;
                  } else {
                     f3 += f;
                  }
               }

               if (l2 == 0 && !this.spr_u2516__u2156_/* $VF was: spr┖⅖ */(s5)) {
                  f2 *= 0.456F;
               }

               f3 = f3 + iautoshape.getLeft() + f2;
               ISlide islide1;
               if (k2 == 0) {
                  islide1 = islide;
                  f4 = iautoshape.getTop();
               } else if (sprnhca.spr_u21AE_ == TextAnchorType.BOTTOM) {
                  islide1 = islide;
                  f4 = iautoshape.getTop() + sprnhca.spr_u21A1_[k2 - 1].spr_u2031_ + (iautoshape.getHeight() - sprnhca.spr_u232E__u2013_/* $VF was: spr⌮– */());
               } else {
                  f4 = iautoshape.getTop() + sprnhca.spr_u21A1_[k2 - 1].spr_u2031_;
                  islide1 = islide;
               }

               islide1.addComment(icommentauthor, s1, new Float(f3, f4), new Date());
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u322C__u20DD__u2155_/* $VF was: spr㈬⃝⅕ */(sprwvn sprwvn, int i) {
      Iterator iterator = sprwvn.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = (sprzmz)iterator.next()) instanceof sprokz) {
            sprokz ax;
            if ((ax = (sprokz)a) != null && ax.spr_u2582__u2592_/* $VF was: spr▂▒ */() != null) {
               switch (sprpica.spr_u201D_[ax.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2476__u2594_/* $VF was: spr⑶▔ */().ordinal()]) {
                  case 1:

                     this.getParagraphProperties().setAlignment(TextAlignmentType.CENTER);
               }
            }

            if (ax != null && ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */() != null) {
               sprokz sprokzx;
               switch (sprpica.spr_u2031_[ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2121__u2518_/* $VF was: spr℡┘ */().ordinal()]) {
                  case 1:

                     this.getParagraphProperties().setAlignment(TextAlignmentType.LEFT);
                     sprokzx = ax;
                     break;
                  case 2:
                     this.getParagraphProperties().setAlignment(TextAlignmentType.RIGHT);
                     sprokzx = ax;
                     break;
                  case 3:
                     this.getParagraphProperties().setAlignment(TextAlignmentType.RIGHT);
                     sprokzx = ax;
                     break;
                  case 4:
                     this.getParagraphProperties().setAlignment(TextAlignmentType.LEFT);
                     sprokzx = ax;
                     break;
                  case 5:
                     this.getParagraphProperties().setAlignment(TextAlignmentType.CENTER);
                     sprokzx = ax;
                     break;
                  case 6:
                     this.getParagraphProperties().setAlignment(TextAlignmentType.JUSTIFY);
                  default:
                     sprokzx = ax;
               }

               if (!Double.isNaN(sprokzx.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u215C__u2544_/* $VF was: spr⅜╄ */())) {
                  this.getParagraphProperties().setLeftMargin((float)ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u215C__u2544_/* $VF was: spr⅜╄ */());
               }

               if (!Double.isNaN(ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2556__u2545_/* $VF was: spr╖╅ */())) {
                  this.getParagraphProperties().setRightMargin((float)ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2556__u2545_/* $VF was: spr╖╅ */());
               }

               if (!Double.isNaN(ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_uFE3B__u2593_/* $VF was: spr︻▓ */())) {
                  this.getParagraphProperties().setSpaceBefore((float)ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_uFE3B__u2593_/* $VF was: spr︻▓ */() * -1.0F);
               }

               if (!Double.isNaN(ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2531__u2593_/* $VF was: spr┱▓ */())) {
                  this.getParagraphProperties().setSpaceAfter((float)ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u2531__u2593_/* $VF was: spr┱▓ */() * -1.0F);
               }

               if (!Double.isNaN(ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u250C__u2593_/* $VF was: spr┌▓ */())) {
                  this.getParagraphProperties().setIndent((float)ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u250C__u2593_/* $VF was: spr┌▓ */());
               }

               if (!Double.isNaN(ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u06E9__u2509_/* $VF was: spr۩┉ */())) {
                  this.getParagraphProperties().setLineSpacing((float)ax.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u06E9__u2509_/* $VF was: spr۩┉ */());
               }
            }
         }

         if (a instanceof sprkmz) {
            sprkmz sprkmz = (sprkmz)a;
            sprpmz sprpmz = null;
            sprelz sprelz = null;
            Iterator iterator1 = sprkmz.spr_u253C__u2594_/* $VF was: spr┼▔ */().iterator();

            while (iterator1.hasNext()) {
               sprzmz ax;
               ParagraphEx paragraphex1;
               if ((ax = (sprzmz)iterator1.next()) instanceof sprigz && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprigz.class).spr_u203C__u2508_/* $VF was: spr‼┈ */() == i) {
                  sprigz sprigzx;
                  sprigz sprigzx__local770_26 = sprigzx = (sprigz)ax;
                  paragraphex1 = this;
                  this.getParagraphProperties().setBulletChar(sprigzx__local770_26.spr_u2580__u2545_/* $VF was: spr▀╅ */());
                  this.getParagraphProperties().setTextTextBulletType(TextBulletType.SYMBOL);
                  sprpmz = sprigzx__local770_26.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */();
                  sprelz = sprigzx__local770_26.spr_u2582__u2593_/* $VF was: spr▂▓ */();
               } else {
                  label285: {
                     if ("list-level-style-number".equals(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
                        && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprtnz.class).spr_u203C__u2508_/* $VF was: spr‼┈ */() == i) {
                        sprtnz axx;
                        sprtnz sprtnzx = axx = (sprtnz)ax;
                        this.getParagraphProperties().setTextTextBulletType(TextBulletType.NUMBERED);
                        sprpmz = sprtnzx.spr_u322F__u20E0__u2592_/* $VF was: spr㈯⃠▒ */();
                        sprelz = sprtnzx.spr_u2582__u2593_/* $VF was: spr▂▓ */();
                        if ("(".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "a".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ALPHA_LC_PAREN_BOTH);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "a".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ALPHA_LC_PAREN_RIGHT);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ".".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "a".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD);
                           break label285;
                        }

                        if ("(".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("F").equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ALPHA_UC_PAREN_BOTH);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001").equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ALPHA_UC_PAREN_RIGHT);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ".".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("F").equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ALPHA_UC_PERIOD);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ".".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "1".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ARABIC_DB_PERIOD);
                           break label285;
                        }

                        if ("(".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "1".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ARABIC_PAREN_BOTH);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "1".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ARABIC_PAREN_RIGHT);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && "".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "1".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ARABIC_DB_PLAIN);
                           break label285;
                        }

                        if ("(".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "i".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ROMAN_LC_PAREN_BOTH);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "i".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ROMAN_LC_PAREN_RIGHT);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ".".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && "i".equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ROMAN_LC_PERIOD);
                           break label285;
                        }

                        if ("(".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t").equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ROMAN_UC_PAREN_BOTH);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ")".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("N").equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ROMAN_UC_PAREN_RIGHT);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())
                           && ".".equals(axx.spr_u2593__u2593_/* $VF was: spr▓▓ */())
                           && AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t").equals(axx.spr_u2242__u2593_/* $VF was: spr≂▓ */())) {
                           paragraphex1 = this;
                           this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ROMAN_UC_PERIOD);
                           break label285;
                        }

                        if ("".equals(axx.spr_u2103__u2593_/* $VF was: spr℃▓ */())) {
                           this.getParagraphProperties().setTextTextBulletType(TextBulletType.NONE);
                           break;
                        }

                        this.getParagraphProperties().setNumberedBulletStyle(NumberedBulletStyle.BULLET_ARABIC_DB_PERIOD);
                     }

                     paragraphex1 = this;
                  }
               }

               if (paragraphex1.getParagraphProperties().getTextTextBulletType() != TextBulletType.NONE
                  && this.getParagraphProperties().getTextTextBulletType() != TextBulletType.UN_DEFINED) {
                  this.getParagraphProperties().setLevel((short)(i - 1));
                  if (sprelz != null) {
                     if (!Double.isNaN(sprelz.spr_u2508__u00AC_/* $VF was: spr┈¬ */())) {
                        this.getParagraphProperties().setSpaceBefore((float)sprelz.spr_u2508__u00AC_/* $VF was: spr┈¬ */() * -1.0F);
                     }

                     if (!Double.isNaN(sprelz.spr_u21C6__u2594_/* $VF was: spr⇆▔ */())) {
                        this.getParagraphProperties().setIndent((float)sprelz.spr_u21C6__u2594_/* $VF was: spr⇆▔ */() * -1.0F);
                     }
                  }

                  if (sprpmz != null) {
                     if (!Double.isNaN(sprpmz.spr_u3004__u2013_/* $VF was: spr〄– */())) {
                        this.getParagraphProperties().setBulletSize((float)sprpmz.spr_u3004__u2013_/* $VF was: spr〄– */());
                     }

                     if (!"".equals(sprpmz.spr_u25A2__u00A9_/* $VF was: spr▢© */())) {
                        this.getParagraphProperties()
                           .setBulletFont(new TextFont(sprpmz.spr_u25A2__u00A9_/* $VF was: spr▢© */().replace(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */(" "), "")));
                        ((ParagraphPropertiesEx)this).spr_u201D_.spr_u2328_ = TriState.TRUE;
                     }

                     if (sprpmz.spr_u232E__u2515_/* $VF was: spr⌮┕ */() != sprmqja.spr_u2031_) {
                        this.getParagraphProperties().getBulletColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprpmz.spr_u232E__u2515_/* $VF was: spr⌮┕ */());
                        this.getParagraphProperties().spr_u21A1_ = TriState.TRUE;
                     }
                  }
                  break;
               }
            }
         }
      }
   }

   public PortionEx getFirstTextRange() {
      return this.spr_u203C_.getCount() > 0 ? this.spr_u203C_.get(0) : null;
   }

   public ParagraphEx spr_u25A5__u2155_/* $VF was: spr▥⅕ */(TextParagraphProperties textparagraphproperties, sprrbca sprrbca, int i) throws Exception {
      ParagraphEx paragraphex1 = new ParagraphEx(textparagraphproperties);
      ((ParagraphPropertiesEx)this).spr_u201D_.spr_u2590__u3027_/* $VF was: spr▐〧 */(((ParagraphPropertiesEx)paragraphex1).spr_u201D_);
      int a;
      if (this.spr_u203C_.getCount() > 0) {
         for (int k = a = 0; k < this.spr_u203C_.getCount(); k = a) {
            TextRangeCollection textrangecollection = paragraphex1.spr_u203C_;
            PortionEx portionex = this.spr_u203C_.get(a);
            a++;
            textrangecollection.append(portionex.spr_u2580__u2156_/* $VF was: spr▀⅖ */(((ParagraphPropertiesEx)paragraphex1).spr_u201D_.spr_u00B6_, sprrbca, i));
         }
      } else {
         paragraphex1.spr_u203C_.append(new PortionEx(((ParagraphPropertiesEx)paragraphex1).spr_u201D_.spr_u00B6_));
      }

      return paragraphex1;
   }

   public void spr_u2581__u3028_/* $VF was: spr▁〨 */() {
      this.spr_u2020_ = null;
      this.spr_u2026_.spr_u222E__u25A4_/* $VF was: spr∮▤ */(this);
   }

   @Override
   public void spr_u222B__u2018_/* $VF was: spr∫‘ */(sprlla sprlla) {
      this.spr_u2026_.spr_u222B__u2018_/* $VF was: spr∫‘ */(sprlla);
   }

   @Override
   public void spr_u251D__u2026_/* $VF was: spr┝… */(sprlla sprlla) {
      this.spr_u2026_.spr_u251D__u2026_/* $VF was: spr┝… */(sprlla);
   }

   public ParagraphEx() throws Exception {
      this.spr_u2026_ = new sprvxaa();
      ((ParagraphPropertiesEx)this).spr_u201D_ = new TextParagraphProperties();
      ((ParagraphPropertiesEx)this).spr_u201D_.spr_u222E_ = this;
      ((ParagraphPropertiesEx)this).spr_u203C_ = TextCharacterProperties.spr_u257A__u2156_/* $VF was: spr╺⅖ */(((ParagraphPropertiesEx)this).spr_u201D_.getDefaultTextRangeProperties());
      this.spr_u203C_.spr_u201D_ = this;
   }

   public sprvrx spr_u2525__u2156_/* $VF was: spr┥⅖ */(String s, sprvrx sprvrx) {
      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, ParagraphCollection.spr_u2022_) != -1) {
         int a;
         if ((a = sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, ParagraphCollection.spr_u2022_)) == 0) {
            sprvrx.add(s.substring(0, 1));
            s = s.substring(1);
            this.spr_u2525__u2156_/* $VF was: spr┥⅖ */(s, sprvrx);
         } else {
            sprvrx.add(s.substring(0, 0 + a));
            s = s.substring(a);
            this.spr_u2525__u2156_/* $VF was: spr┥⅖ */(s, sprvrx);
         }
      } else {
         sprvrx.add(s);
      }

      return sprvrx;
   }

   public TextRangeCollection getTextRanges() {
      return this.spr_u203C_;
   }

   public TextParagraphProperties getParagraphProperties() {
      return ((ParagraphPropertiesEx)this).spr_u201D_;
   }

   private void spr_u257E__u2156_(int startIndex, int endIndex, sprspga uri, ClickHyperlink hyperlink) throws Exception {
      if (uri == null) throw new NullPointerException("uri");
      if (hyperlink == null) throw new NullPointerException("hyperlink");
      if (startIndex < 0) {
         throw new IllegalArgumentException(AppException.spr_u2156__u201C_("3Q!W4u/W4L/K\tK$@8"));
      }
      if (endIndex < startIndex) {
         throw new IllegalArgumentException(sprhln.spr_u2156__u201C_("efzsYh{s`hgNgcl\u007f"));
      }

      sprshha address;
      try {
         address = new sprshha(hyperlink.getAddress());
      } catch (Exception exception) {
         return;
      }
      if (sprspga.spr_u258C__u2023__uFEFF__u2014_(uri) == address.spr_u250A__u21C7_()) return;

      PortionFormatEx format = this.getTextRanges().get(startIndex).getFormat();
      for (int index = startIndex; index <= endIndex; index++) {
         this.getTextRanges().removeAt(startIndex);
      }
      PortionEx portion = new PortionEx(format);
      if (uri.spr_u2584__u2022__uFEFF__u2014_()) {
         portion.setText(hyperlink.getAddress());
      } else {
         String path = address.spr_u250A__u21C7_().getPath();
         portion.setText(new StringBuilder().insert(0, address.spr_u250A__u21C7_().getHost())
            .append("/").append("/".equals(path) ? "" : path).toString());
      }
      this.getTextRanges().insert(startIndex, portion);
   }

   private sprvrx<String> spr_u257B__u2156_(sprvrx<Integer> lengths, String text) {
      sprvrx<String> parts = new sprvrx<String>();
      int offset = 0;
      for (Integer lengthValue : lengths) {
         int length = lengthValue.intValue();
         if (offset < text.length()) {
            int end = Math.min(offset + length, text.length());
            parts.add(text.substring(offset, end));
            offset += length;
         } else {
            parts.add("");
         }
      }
      return parts;
   }

   private ClickHyperlink spr_u00A9__u2157_(int startIndex, int endIndex) {
      for (int index = startIndex; index <= endIndex; index++) {
         ClickHyperlink hyperlink = this.getTextRanges().get(0).getFormat().spr_u201D_;
         if (hyperlink != null) {
            return hyperlink;
         }
      }
      return null;
   }

   private void spr_u2446__u2156_(int portionIndex, int[] startIndex, int[] lastIndex, sprspga[] uri) {
      uri[0] = null;
      startIndex[0] = -1;
      lastIndex[0] = -1;
      if (portionIndex < 0 || portionIndex >= this.getTextRanges().getCount()) {
         return;
      }
      StringBuilder text = new StringBuilder();
      for (int index = portionIndex; index < this.getTextRanges().getCount(); index++) {
         PortionEx portion = this.getTextRanges().get(index);
         String normalized = sprraia.spr_u2542__u222B__uFEFF__u2014_(
            portion.getText().replace(AppException.spr_u2156__u201C_("K"), "")
         );
         if (uri[0] != null && !normalized.equals("")) {
            lastIndex[0] = index;
         }
         if (normalized.equals("")) {
            continue;
         }
         sprghha.spr_u2018__u21C6__uFEFF__u2014_(text, portion.getText());
         String joined = text.toString();
         if (index == portionIndex) {
            if (portion.getText().startsWith(sprhln.spr_u2156__u201C_("~p~)"))) {
               if (!sprspga.spr_u254B__u2022__uFEFF__u2014_(joined, 0, uri)) return;
            } else if (!sprspga.spr_u254B__u2022__uFEFF__u2014_(joined, 1, uri)) {
               return;
            }
         } else if (!sprspga.spr_u254B__u2022__uFEFF__u2014_(joined, 0, uri)) {
            return;
         }
         if (index == this.getTextRanges().getCount() - 1) return;
         if (startIndex[0] == -1) startIndex[0] = index;
      }
   }

   private boolean spr_u2516__u2156_(String text) {
      return text.matches(AppException.spr_u2156__u201C_("~\u001cPt@p\u0015my5\u001c&Duxk"));
   }

   private sprelca spr_u2523__u2156_() {
      sprxbca textBody;
      if ((textBody = ((ParagraphCollection)((ParagraphPropertiesEx)this).spr_u2031_).spr_u201C_) != null) {
         ActiveSlide activeSlide = null;
         try {
            activeSlide = textBody.getSlide();
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         TextParagraphProperties paragraphProperties = null;
         try {
            TextParagraphProperties current = ((ParagraphPropertiesEx)this).spr_u201D_;
            TextParagraphProperties[] cache = textBody.getTextStyleCache();
            int level = current.getLevel();
            paragraphProperties = current.spr_u258D__u3027_(cache[level > 0 ? level : 0]);
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         return new sprelca(paragraphProperties, textBody.spr_u2247_, activeSlide, textBody.spr_uFEFF__u2014_);
      }
      return new sprelca(((ParagraphPropertiesEx)this).spr_u201D_, sprnoca.spr_u2031_, null, sprodr.spr_u201D_);
   }

}
