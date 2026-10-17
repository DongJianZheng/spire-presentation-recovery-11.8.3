package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcfja;
import com.spire.presentation.packages.sprcuja;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprklja;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprteja;
import com.spire.presentation.packages.sprtnca;
import com.spire.presentation.packages.sprvjja;
import com.spire.presentation.packages.spryzha;
import java.awt.font.TextAttribute;
import java.awt.geom.AffineTransform;
import java.util.HashMap;
import java.util.HashSet;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphMetrics;
import java.awt.font.GlyphVector;

public abstract class sprvyia {
   private double spr_u203B_;
   private GlyphMetrics spr_u00A7_;
   private FontMetrics spr_u2046_;
   private sprmqja spr_u2122_;
   private Font spr_u2021_;
   private double spr_u2022_;
   private sprfrja spr_u00AE_;
   private GlyphVector spr_u00A9_;
   private float spr_u2019_;
   private sprvjja spr_u00B6_;
   private int spr_u201C_;
   private char[] spr_u2018_;
   private char spr_u2020_;
   private char spr_u2026_;
   private sprklja spr_u203C_;
   private int spr_u201D_;
   private GlyphVector spr_u2031_;

   public boolean spr_u2120__u232D__uFEFF__u2014_/* $VF was: spr℠⌭﻿— */() {
      return this.spr_u00B6_.spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */() == 0;
   }

   public float spr_u215C__u232D__uFEFF__u2014_/* $VF was: spr⅜⌭﻿— */() {
      return this.spr_u2019_;
   }

   public boolean spr_u2153__u232D__uFEFF__u2014_/* $VF was: spr⅓⌭﻿— */() {
      return this.spr_u00B6_.spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */() == 1;
   }

   public sprphja spr_u2584__u232D__uFEFF__u2014_/* $VF was: spr▄⌭﻿— */(int i, int j, sprtnca<Float> sprtnca, sprtnca<Float> sprtnca2, sprvjja sprvjja) {
      float f = 0.0F;
      double d0 = this.spr_u215C__u232D__uFEFF__u2014_/* $VF was: spr⅜⌭﻿— */();
      double d1 = this.spr_u00AE__u232E__uFEFF__u2014_/* $VF was: spr®⌮﻿— */().getLSB();
      double d2 = this.spr_u00AE__u232E__uFEFF__u2014_/* $VF was: spr®⌮﻿— */().getRSB();
      double d3 = 0.0;
      double d4 = 0.0;
      double d5 = 0.0;
      if (j != -1) {
         d5 = this.spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */().getGlyphMetrics(j).getRSB();
         Font font = this.spr_u2154__u232D__uFEFF__u2014_/* $VF was: spr⅔⌭﻿— */();
         FontRenderContext fontrendercontext = this.spr_u2046__u232E__uFEFF__u2014_/* $VF was: spr⁆⌮﻿— */().getFontRenderContext();
         char[] achar = new char[2];
         boolean flag = true;
         achar[0] = this.spr_u2544__u232D__uFEFF__u2014_/* $VF was: spr╄⌭﻿— */();
         achar[1] = this.spr_u2022__u232E__uFEFF__u2014_/* $VF was: spr•⌮﻿— */();
         d3 = font.createGlyphVector(fontrendercontext, String.valueOf(achar)).getLogicalBounds().getWidth();
         d4 = this.spr_u25D0__u232C__uFEFF__u2014_/* $VF was: spr◐⌬﻿— */(j) + this.spr_u2536__u232D__uFEFF__u2014_/* $VF was: spr┶⌭﻿— */() - d3;
      }

      f += (float)d4;
      if (this.spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_ + f;
      } else {
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_ + f;
      }

      double d6 = 2.0E-5;
      double d7 = 2.0E-5;
      double d8 = 0.0;
      double d9 = 0.007;
      float f1 = 0.0F;
      float f2 = 0.0F;
      if (j >= 0) {
         f1 = (float)(
            d6 * d5
               + d7 * d1
               + d8 * this.spr_u00AE__u232E__uFEFF__u2014_/* $VF was: spr®⌮﻿— */().getBounds2D().getWidth()
               + d9 * Math.pow(Math.E, this.spr_u2154__u232D__uFEFF__u2014_/* $VF was: spr⅔⌭﻿— */().getSize() * 0.05)
         );
      }

      sprphja sprphja = new sprphja(
         (float)(f + (this.spr_u2536__u232D__uFEFF__u2014_/* $VF was: spr┶⌭﻿— */() + f1 + f2)), this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
      float f3 = sprteja.spr_u253C__u232D__uFEFF__u2014_/* $VF was: spr┼⌭﻿— */(
         sprvjja, this.spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */().getFont().getSize(), this.spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */().getLogicalBounds().getWidth()
      );
      if (this.spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()) {
         float f4;
         f3 = (f4 = f3 * -1.0F) - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      if (this.spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_
            + this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            - this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getAscent()
            + this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getDescent()
            - this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getLeading();
         if (this.spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()) {
            sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_
               - (this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getDescent());
         }

         sprtnca.spr_u2031_ = (Float)f1 + (Float)sprtnca.spr_u2031_ + f3;
         return sprphja;
      } else {
         sprtnca.spr_u2031_ = (Float)f1 + ((Float)sprtnca.spr_u2031_ + f3);
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_
            + this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            - this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getDescent();
         return sprphja;
      }
   }

   public sprfrja spr_u2504__u224B_/* $VF was: spr┄≋ */() {
      return this.spr_u00AE_;
   }

   public boolean spr_u00A7__u232D__uFEFF__u2014_/* $VF was: spr§⌭﻿— */() {
      return this.spr_u00B6_.spr_u2526__u00AC_/* $VF was: spr┦¬ */() == 0;
   }

   public float spr_u322E__u20DE__u232C__uFEFF__u2014_/* $VF was: spr㈮⃞⌬﻿— */() {
      return this.spr_u250D__u232D__uFEFF__u2014_/* $VF was: spr┍⌭﻿— */(
         true,
         this.spr_u2504__u224B_/* $VF was: spr┄≋ */(),
         new String(this.spr_u2593__u232D__uFEFF__u2014_/* $VF was: spr▓⌭﻿— */()),
         this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */(),
         0.0F,
         0.0F,
         this.spr_uFE3C__u232D__uFEFF__u2014_/* $VF was: spr︼⌭﻿— */(),
         this.spr_u00B6_
      );
   }

   public GlyphVector spr_u00A9__u232E__uFEFF__u2014_/* $VF was: spr©⌮﻿— */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2582__u232D__uFEFF__u2014_/* $VF was: spr▂⌭﻿— */() {
      return this.spr_u00B6_.spr_u2526__u00AC_/* $VF was: spr┦¬ */() == 1;
   }

   public double spr_u2446__u232D__uFEFF__u2014_/* $VF was: spr⑆⌭﻿— */() {
      return this.spr_u2022_;
   }

   public char spr_u2022__u232E__uFEFF__u2014_/* $VF was: spr•⌮﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u25A6__u232D__uFEFF__u2014_/* $VF was: spr▦⌭﻿— */(float f, float f1) {
      this.spr_u2046__u232E__uFEFF__u2014_/* $VF was: spr⁆⌮﻿— */().drawGlyphVector(this.spr_u00A9__u232E__uFEFF__u2014_/* $VF was: spr©⌮﻿— */(), f, f1);
   }

   public GlyphVector spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */() {
      return this.spr_u00A9_;
   }

   public double spr_u2536__u232D__uFEFF__u2014_/* $VF was: spr┶⌭﻿— */() {
      return this.spr_u203B_;
   }

   public Graphics2D spr_u2046__u232E__uFEFF__u2014_/* $VF was: spr⁆⌮﻿— */() {
      return this.spr_u2504__u224B_/* $VF was: spr┄≋ */().spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
   }

   public double spr_u25D0__u232C__uFEFF__u2014_/* $VF was: spr◐⌬﻿— */(int i) {
      return this.spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */().getGlyphMetrics(i).getAdvanceX();
   }

   public static sprfqja spr_u2514__u232D__uFEFF__u2014_/* $VF was: spr└⌭﻿— */(boolean i, sprfqja sprfqja) {
      sprfqja sprfqjax = new sprfqja();
      if (i) {
         sprfqjax.spr_uFE34__u2520_/* $VF was: spr︴┠ */(90.0F);
         sprfqja.spr_u00B6__u233B__uFEFF__u2014_/* $VF was: spr¶⌻﻿— */(sprfqjax, 1);
      }

      return sprfqja;
   }

   public int spr_u215F__u232C__uFEFF__u2014_/* $VF was: spr⅟⌬﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u2588__u232D__uFEFF__u2014_/* $VF was: spr█⌭﻿— */(sprdrja sprdrja, float f, float f1) {
      sprfqja sprfqja = new sprfqja(1.0F, 0.0F, 0.0F, -1.0F, f, f1);
      sprdrja.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja);
   }

   public char spr_u2544__u232D__uFEFF__u2014_/* $VF was: spr╄⌭﻿— */() {
      return this.spr_u2026_;
   }

   public final GlyphVector spr_u2030__u232E__uFEFF__u2014_/* $VF was: spr‰⌮﻿— */(char i) {
      return this.spr_u2510__u232D__uFEFF__u2014_/* $VF was: spr┐⌭﻿— */(this.spr_u2154__u232D__uFEFF__u2014_/* $VF was: spr⅔⌭﻿— */(), (char)i);
   }

   public sprfqja spr_u2158__u232D__uFEFF__u2014_/* $VF was: spr⅘⌭﻿— */(sprfqja sprfqja, float f, float f1) {
      sprfqja sprfqjax = new sprfqja(1.0F, 0.0F, 0.0F, -1.0F, f, f1);
      sprfqja.spr_u00B6__u233B__uFEFF__u2014_/* $VF was: spr¶⌻﻿— */(sprfqjax, 1);
      return sprfqja;
   }

   public boolean spr_u2501__u232D__uFEFF__u2014_/* $VF was: spr━⌭﻿— */() {
      return this.spr_u00B6_.spr_u2526__u00AC_/* $VF was: spr┦¬ */() == 2;
   }

   public void spr_u2154__u232C__uFEFF__u2014_/* $VF was: spr⅔⌬﻿— */(sprfrja sprfrja, String s, sprklja sprklja, float f, float f1, sprmqja sprmqja, sprvjja sprvjja) {
      this.spr_u250D__u232D__uFEFF__u2014_/* $VF was: spr┍⌭﻿— */(false, sprfrja, s, sprklja, f, f1, sprmqja, sprvjja);
   }

   public sprphja spr_u250F__u232D__uFEFF__u2014_/* $VF was: spr┏⌭﻿— */(int i, int j, sprtnca<Float> sprtnca, sprtnca<Float> sprtnca2, sprvjja sprvjja) {
      float f = 0.0F;
      double d0 = this.spr_u215C__u232D__uFEFF__u2014_/* $VF was: spr⅜⌭﻿— */();
      double d1 = this.spr_u00AE__u232E__uFEFF__u2014_/* $VF was: spr®⌮﻿— */().getLSB();
      double d2 = this.spr_u00AE__u232E__uFEFF__u2014_/* $VF was: spr®⌮﻿— */().getRSB();
      double d3 = 0.0;
      double d4 = 0.0;
      double d5 = 0.0;
      if (j != -1) {
         d5 = this.spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */().getGlyphMetrics(j).getRSB();
         Font font = this.spr_u2154__u232D__uFEFF__u2014_/* $VF was: spr⅔⌭﻿— */();
         FontRenderContext fontrendercontext = this.spr_u2046__u232E__uFEFF__u2014_/* $VF was: spr⁆⌮﻿— */().getFontRenderContext();
         char[] achar = new char[2];
         boolean flag = true;
         achar[0] = this.spr_u2544__u232D__uFEFF__u2014_/* $VF was: spr╄⌭﻿— */();
         achar[1] = this.spr_u2022__u232E__uFEFF__u2014_/* $VF was: spr•⌮﻿— */();
         d3 = font.createGlyphVector(fontrendercontext, String.valueOf(achar)).getLogicalBounds().getWidth();
         d4 = this.spr_u25D0__u232C__uFEFF__u2014_/* $VF was: spr◐⌬﻿— */(j) + this.spr_u2536__u232D__uFEFF__u2014_/* $VF was: spr┶⌭﻿— */() - d3;
      }

      f += (float)d4;
      if (this.spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_ + f;
      } else {
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_ + f;
      }

      double d6 = 2.0E-5;
      double d7 = 2.0E-5;
      double d8 = 0.0;
      double d9 = 0.007;
      float f1 = 0.0F;
      float f2 = 0.0F;
      if (j >= 0) {
         f1 = (float)(
            d6 * d5
               + d7 * d1
               + d8 * this.spr_u00AE__u232E__uFEFF__u2014_/* $VF was: spr®⌮﻿— */().getBounds2D().getWidth()
               + d9 * Math.pow(Math.E, this.spr_u2154__u232D__uFEFF__u2014_/* $VF was: spr⅔⌭﻿— */().getSize() * 0.05)
         );
      }

      sprphja sprphja = new sprphja(
         (float)(f + (this.spr_u2536__u232D__uFEFF__u2014_/* $VF was: spr┶⌭﻿— */() + f1 + f2)), this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
      float f3 = sprteja.spr_u253C__u232D__uFEFF__u2014_/* $VF was: spr┼⌭﻿— */(
         sprvjja, this.spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */().getFont().getSize(), this.spr_u2538__u232D__uFEFF__u2014_/* $VF was: spr┸⌭﻿— */().getLogicalBounds().getWidth()
      );
      if (this.spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()) {
         float f4;
         f3 = (f4 = f3 * -1.0F) - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      if (this.spr_u2533__u00A7_/* $VF was: spr┳§ */()) {
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_
            + this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            - this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getAscent()
            + this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getDescent()
            - this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getLeading();
         if (this.spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()) {
            sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_
               - (this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getDescent());
         }

         sprtnca.spr_u2031_ = (Float)f1 + (Float)sprtnca.spr_u2031_ + f3;
         return sprphja;
      } else {
         sprtnca.spr_u2031_ = (Float)f1 + ((Float)sprtnca.spr_u2031_ + f3);
         sprtnca.spr_u2031_ = (Float)(Float)sprtnca.spr_u2031_
            + this.spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            - this.spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */().getDescent();
         return sprphja;
      }
   }

   public boolean spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */() {
      return this.spr_u00B6_.spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */();
   }

   public char[] spr_u2593__u232D__uFEFF__u2014_/* $VF was: spr▓⌭﻿— */() {
      return this.spr_u2018_;
   }

   public sprklja spr_u25A8__u232D__uFEFF__u2014_/* $VF was: spr▨⌭﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u2581__u232D__uFEFF__u2014_/* $VF was: spr▁⌭﻿— */() {
      return this.spr_u201C_;
   }

   public abstract void spr_u2159__u232D__uFEFF__u2014_/* $VF was: spr⅙⌭﻿— */();

   public sprmqja spr_uFE3C__u232D__uFEFF__u2014_/* $VF was: spr︼⌭﻿— */() {
      return this.spr_u2122_;
   }

   public boolean spr_u2533__u00A7_/* $VF was: spr┳§ */() {
      return this.spr_u00B6_.spr_u2533__u00A7_/* $VF was: spr┳§ */();
   }

   public static float spr_u2157__u232C__uFEFF__u2014_/* $VF was: spr⅗⌬﻿— */(sprvyia sprvyia, sprfrja sprfrja, String s, sprklja sprklja, sprvjja sprvjja) {
      return sprvyia.spr_u2524__u232D__uFEFF__u2014_/* $VF was: spr┤⌭﻿— */()
         .spr_u250D__u232D__uFEFF__u2014_/* $VF was: spr┍⌭﻿— */(true, sprfrja, s, sprklja, 0.0F, 0.0F, sprvyia.spr_uFE3C__u232D__uFEFF__u2014_/* $VF was: spr︼⌭﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprvjja);
   }

   public Font spr_u2154__u232D__uFEFF__u2014_/* $VF was: spr⅔⌭﻿— */() {
      return this.spr_u2021_;
   }

   public FontMetrics spr_u244A__u232D__uFEFF__u2014_/* $VF was: spr⑊⌭﻿— */() {
      return this.spr_u2046_;
   }

   public boolean spr_u25D1__u232C__uFEFF__u2014_/* $VF was: spr◑⌬﻿— */() {
      return this.spr_u00B6_.spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */() == 2;
   }

   public abstract sprphja spr_u2518__u232D__uFEFF__u2014_/* $VF was: spr┘⌭﻿— */(int i, int j, sprtnca<Float> sprtnca, sprtnca<Float> sprtnca2, sprvjja sprvjja);

   public GlyphMetrics spr_u00AE__u232E__uFEFF__u2014_/* $VF was: spr®⌮﻿— */() {
      return this.spr_u00A7_;
   }

   private /* synthetic */ float spr_u250D__u232D__uFEFF__u2014_(boolean arg0, sprfrja arg1, String arg2, sprklja arg3, float arg4, float arg5, sprmqja arg6, sprvjja arg7) {
        sprcuja sprcuja2;
        sprcuja sprcuja3 = new sprcuja(arg1, new sprfqja(), false);
        sprvyia sprvyia2 = this;
        sprvyia2.spr_u3004__u232C__uFEFF__u2014_(arg1, arg2, arg3, arg6, arg7);
        sprvyia2.spr_u2159__u232D__uFEFF__u2014_();
        int n = -1;
        sprtnca sprtnca2 = new sprtnca((Float)Float.valueOf(arg4));
        sprtnca sprtnca3 = new sprtnca((Float)Float.valueOf(arg5));
        double d = 0.0;
        float f = 0.0f;
        sprfrja sprfrja2 = arg1;
        float f2 = sprvyia.spr_u06E9__u232E__uFEFF__u2014_(sprfrja2, arg3);
        if (!sprvyia.spr_u25D0__u232D__uFEFF__u2014_(sprfrja2, arg3)) {
            sprcuja2 = sprcuja3;
            sprvyia.spr_u2023__u232E__uFEFF__u2014_(this.spr_u25A8__u232D__uFEFF__u2014_(), this.spr_u2538__u232D__uFEFF__u2014_());
            float f3 = sprteja.spr_u253C__u232D__uFEFF__u2014_((sprvjja)new sprvjja(), (double)this.spr_u2538__u232D__uFEFF__u2014_().getFont().getSize(), (double)this.spr_u2538__u232D__uFEFF__u2014_().getLogicalBounds().getWidth());
            arg4 = 0.0f + (arg4 + f3);
            this.spr_u2046__u232E__uFEFF__u2014_().drawGlyphVector(this.spr_u2538__u232D__uFEFF__u2014_(), arg4, arg5 += (float)this.spr_u244A__u232D__uFEFF__u2014_().getAscent());
        } else {
            sprvyia.spr_u2023__u232E__uFEFF__u2014_(this.spr_u25A8__u232D__uFEFF__u2014_(), this.spr_u2538__u232D__uFEFF__u2014_());
            float f4 = sprteja.spr_u253C__u232D__uFEFF__u2014_((sprvjja)new sprvjja(), (double)this.spr_u2538__u232D__uFEFF__u2014_().getFont().getSize(), (double)this.spr_u2538__u232D__uFEFF__u2014_().getLogicalBounds().getWidth());
            arg4 = 0.0f + (arg4 + f4);
            arg5 += (float)this.spr_u244A__u232D__uFEFF__u2014_().getAscent();
            HashSet<String> hashSet = new HashSet<String>();
            double d2 = 0.0;
            double d3 = (double)this.spr_u25A8__u232D__uFEFF__u2014_().spr_u2243__u233C__uFEFF__u2014_(this.spr_u2504__u224B_()) / 72.0;
            int n2 = 0;
            int n3 = n2;
            while (n3 < this.spr_u2538__u232D__uFEFF__u2014_().getNumGlyphs()) {
                this.spr_u201D_ = this.spr_u2538__u232D__uFEFF__u2014_().getGlyphCode(n2);
                this.spr_u2020_ = this.spr_u2593__u232D__uFEFF__u2014_()[n2];
                this.spr_u2026_ = n != -1 ? this.spr_u2593__u232D__uFEFF__u2014_()[n] : (char)'\u0000';
                sprvyia sprvyia3 = this;
                this.spr_u2031_ = sprvyia3.spr_u2030__u232E__uFEFF__u2014_(sprvyia3.spr_u2020_);
                this.spr_u25A6__u232D__uFEFF__u2014_(arg4, arg5);
                this.spr_u00A7_ = this.spr_u2538__u232D__uFEFF__u2014_().getGlyphMetrics(n2);
                char[] cArray = new char[1];
                cArray[0] = this.spr_u2020_;
                String string = new String(cArray);
                hashSet.add(string);
                d = sprvyia.spr_u2328__u232D__uFEFF__u2014_(arg1, this.spr_u25A8__u232D__uFEFF__u2014_());
                arg4 = (float)((double)arg4 + (d += d3));
                n3 = ++n2;
            }
            sprcuja2 = sprcuja3;
        }
        sprcuja2.spr_u2588__u233E__uFEFF__u2014_(arg1);
        return f;
    }

   private static java.awt.font.GlyphVector spr_u2023__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprklja arg0, java.awt.font.GlyphVector arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprklja)(arg0)).spr_u322D__u20DF__u2511_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return (java.awt.font.GlyphVector)(arg1);
      } else {
         java.awt.Font recoveredValue1 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg0));
         float recoveredValue2 = ((java.awt.Font)(recoveredValue1)).getItalicAngle();
         int recoveredValue3 = (recoveredValue2 > 0.0F ? 1 : recoveredValue2 == 0.0F ? 0 : -1);
         if (recoveredValue3 != 0) {
            return (java.awt.font.GlyphVector)(arg1);
         } else {
            java.awt.font.GlyphVector recoveredValue4 = com.spire.presentation.packages.sprvyia.spr_u2529__u232D__uFEFF__u2014_((java.awt.font.GlyphVector)(arg1));
            return (java.awt.font.GlyphVector)(recoveredValue4);
         }
      }
   }

   private static boolean spr_u25D0__u232D__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, com.spire.presentation.packages.sprklja arg1) {
      float recoveredValue0 = com.spire.presentation.packages.sprvyia.spr_u06E9__u232E__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0), (com.spire.presentation.packages.sprklja)(arg1));
      int recoveredValue1 = (recoveredValue0 > -1.0F ? 1 : recoveredValue0 == -1.0F ? 0 : -1);
      if (recoveredValue1 == 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private com.spire.presentation.packages.sprvyia spr_u2524__u232D__uFEFF__u2014_() {
      com.spire.presentation.packages.sprvyia recoveredValue0 = this;
      com.spire.presentation.packages.sprcfja recoveredValue2 = new com.spire.presentation.packages.sprcfja((com.spire.presentation.packages.sprvyia)(this), (com.spire.presentation.packages.sprvyia)(recoveredValue0));
      return (com.spire.presentation.packages.sprvyia)(recoveredValue2);
   }

   private final java.awt.font.GlyphVector spr_u2510__u232D__uFEFF__u2014_(java.awt.Font arg0, char arg1) {
      java.awt.Graphics2D recoveredValue0 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
      java.awt.font.FontRenderContext recoveredValue1 = ((java.awt.Graphics2D)(recoveredValue0)).getFontRenderContext();
      char[] recoveredValue2 = new char[1];
      recoveredValue2[0] = arg1;
      java.awt.font.GlyphVector recoveredValue3 = ((java.awt.Font)(arg0)).createGlyphVector((java.awt.font.FontRenderContext)(recoveredValue1), (char[])(recoveredValue2));
      return (java.awt.font.GlyphVector)(recoveredValue3);
   }

   private final void spr_u3004__u232C__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, java.lang.String arg1, com.spire.presentation.packages.sprklja arg2, com.spire.presentation.packages.sprmqja arg3, com.spire.presentation.packages.sprvjja arg4) {
      ((com.spire.presentation.packages.sprvyia)(this)).spr_u00AE_ = arg0;
      ((com.spire.presentation.packages.sprvyia)(this)).spr_u2122_ = arg3;
      ((com.spire.presentation.packages.sprvyia)(this)).spr_u00B6_ = arg4;
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprklja)(arg2)).spr_u322D__u20DF__u2511_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprvyia)(this)).spr_u203C_ = arg2;
         java.util.HashMap recoveredValue2 = new java.util.HashMap();
         java.util.HashMap recoveredValue3 = recoveredValue2;
         java.awt.font.TextAttribute recoveredValue4 = java.awt.font.TextAttribute.KERNING;
         java.lang.Integer recoveredValue5 = java.awt.font.TextAttribute.KERNING_ON;
         java.lang.Object recoveredValue6 = ((java.util.Map)(recoveredValue3)).put((java.lang.Object)(recoveredValue4), (java.lang.Object)(recoveredValue5));
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprklja)(arg2)).spr_u232D__uFEFF__u2014_();
         java.lang.String recoveredValue8 = "/p\u0019m\u0005z\u001e?\"z\u001b";
         java.lang.String recoveredValue9 = com.spire.presentation.packages.spryzha.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
         boolean recoveredValue10 = ((java.lang.String)(recoveredValue7)).equalsIgnoreCase((java.lang.String)(recoveredValue9));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            long recoveredValue11 = java.lang.System.currentTimeMillis();
            java.awt.Font recoveredValue12 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg2));
            java.awt.Font recoveredValue13 = ((java.awt.Font)(recoveredValue12)).deriveFont((java.util.Map)(recoveredValue3));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2021_ = recoveredValue13;
            com.spire.presentation.packages.sprklja recoveredValue14 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u25A8__u232D__uFEFF__u2014_();
            float recoveredValue15 = ((com.spire.presentation.packages.sprklja)(recoveredValue14)).spr_u2583__u25A5_();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2019_ = recoveredValue15;
            java.awt.Font recoveredValue16 = ((com.spire.presentation.packages.sprklja)(arg2)).spr_u21A0__u00AC_();
            java.awt.Graphics2D recoveredValue17 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.font.FontRenderContext recoveredValue18 = ((java.awt.Graphics2D)(recoveredValue17)).getFontRenderContext();
            java.awt.font.GlyphVector recoveredValue19 = ((java.awt.Font)(recoveredValue16)).createGlyphVector((java.awt.font.FontRenderContext)(recoveredValue18), (java.lang.String)(arg1));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u00A9_ = recoveredValue19;
            char[] recoveredValue20 = ((java.lang.String)(arg1)).toCharArray();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2018_ = recoveredValue20;
            float recoveredValue21 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u233A__u00B6_();
            float recoveredValue22 = (recoveredValue21 / 72.0F);
            double recoveredValue23 = (double)(recoveredValue22);
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2022_ = recoveredValue23;
            java.awt.Graphics2D recoveredValue24 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            com.spire.presentation.packages.sprmqja recoveredValue25 = ((com.spire.presentation.packages.sprvyia)(this)).spr_uFE3C__u232D__uFEFF__u2014_();
            java.awt.Color recoveredValue26 = ((com.spire.presentation.packages.sprmqja)(recoveredValue25)).spr_u21A0__u00AC_();
            ((java.awt.Graphics2D)(recoveredValue24)).setPaint((java.awt.Paint)(recoveredValue26));
            java.awt.Graphics2D recoveredValue27 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.Font recoveredValue28 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2154__u232D__uFEFF__u2014_();
            java.awt.FontMetrics recoveredValue29 = ((java.awt.Graphics2D)(recoveredValue27)).getFontMetrics((java.awt.Font)(recoveredValue28));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046_ = recoveredValue29;
            return;
         } else {
            boolean recoveredValue30 = com.spire.presentation.packages.sprvyia.spr_u25D0__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0), (com.spire.presentation.packages.sprklja)(arg2));
            long recoveredValue31 = java.lang.System.currentTimeMillis();
            java.awt.Font recoveredValue32 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg2));
            java.awt.Font recoveredValue33 = ((java.awt.Font)(recoveredValue32)).deriveFont((java.util.Map)(recoveredValue3));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2021_ = recoveredValue33;
            com.spire.presentation.packages.sprklja recoveredValue34 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u25A8__u232D__uFEFF__u2014_();
            float recoveredValue35 = ((com.spire.presentation.packages.sprklja)(recoveredValue34)).spr_u2583__u25A5_();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2019_ = recoveredValue35;
            java.awt.Font recoveredValue36 = ((com.spire.presentation.packages.sprklja)(arg2)).spr_u21A0__u00AC_();
            java.awt.Graphics2D recoveredValue37 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.font.FontRenderContext recoveredValue38 = ((java.awt.Graphics2D)(recoveredValue37)).getFontRenderContext();
            java.awt.font.GlyphVector recoveredValue39 = ((java.awt.Font)(recoveredValue36)).createGlyphVector((java.awt.font.FontRenderContext)(recoveredValue38), (java.lang.String)(arg1));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u00A9_ = recoveredValue39;
            char[] recoveredValue40 = ((java.lang.String)(arg1)).toCharArray();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2018_ = recoveredValue40;
            float recoveredValue41 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u233A__u00B6_();
            float recoveredValue42 = (recoveredValue41 / 72.0F);
            double recoveredValue43 = (double)(recoveredValue42);
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2022_ = recoveredValue43;
            java.awt.Graphics2D recoveredValue44 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            com.spire.presentation.packages.sprmqja recoveredValue45 = ((com.spire.presentation.packages.sprvyia)(this)).spr_uFE3C__u232D__uFEFF__u2014_();
            java.awt.Color recoveredValue46 = ((com.spire.presentation.packages.sprmqja)(recoveredValue45)).spr_u21A0__u00AC_();
            ((java.awt.Graphics2D)(recoveredValue44)).setPaint((java.awt.Paint)(recoveredValue46));
            java.awt.Graphics2D recoveredValue47 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.Font recoveredValue48 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2154__u232D__uFEFF__u2014_();
            java.awt.FontMetrics recoveredValue49 = ((java.awt.Graphics2D)(recoveredValue47)).getFontMetrics((java.awt.Font)(recoveredValue48));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046_ = recoveredValue49;
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprvyia)(this)).spr_u203C_ = arg2;
         java.util.HashMap recoveredValue51 = new java.util.HashMap();
         java.util.HashMap recoveredValue52 = recoveredValue51;
         java.awt.font.TextAttribute recoveredValue53 = java.awt.font.TextAttribute.KERNING;
         java.lang.Integer recoveredValue54 = java.awt.font.TextAttribute.KERNING_ON;
         java.lang.Object recoveredValue55 = ((java.util.Map)(recoveredValue52)).put((java.lang.Object)(recoveredValue53), (java.lang.Object)(recoveredValue54));
         java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprklja)(arg2)).spr_u232D__uFEFF__u2014_();
         java.lang.String recoveredValue57 = "/p\u0019m\u0005z\u001e?\"z\u001b";
         java.lang.String recoveredValue58 = com.spire.presentation.packages.spryzha.spr_u2156__u201C_((java.lang.String)(recoveredValue57));
         boolean recoveredValue59 = ((java.lang.String)(recoveredValue56)).equalsIgnoreCase((java.lang.String)(recoveredValue58));
         if ((recoveredValue59 ? 1 : 0) == 0) {
            long recoveredValue60 = java.lang.System.currentTimeMillis();
            java.awt.Font recoveredValue61 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg2));
            java.awt.Font recoveredValue62 = ((java.awt.Font)(recoveredValue61)).deriveFont((java.util.Map)(recoveredValue52));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2021_ = recoveredValue62;
            com.spire.presentation.packages.sprklja recoveredValue63 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u25A8__u232D__uFEFF__u2014_();
            float recoveredValue64 = ((com.spire.presentation.packages.sprklja)(recoveredValue63)).spr_u2583__u25A5_();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2019_ = recoveredValue64;
            java.awt.Font recoveredValue65 = ((com.spire.presentation.packages.sprklja)(arg2)).spr_u21A0__u00AC_();
            java.awt.Graphics2D recoveredValue66 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.font.FontRenderContext recoveredValue67 = ((java.awt.Graphics2D)(recoveredValue66)).getFontRenderContext();
            java.awt.font.GlyphVector recoveredValue68 = ((java.awt.Font)(recoveredValue65)).createGlyphVector((java.awt.font.FontRenderContext)(recoveredValue67), (java.lang.String)(arg1));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u00A9_ = recoveredValue68;
            char[] recoveredValue69 = ((java.lang.String)(arg1)).toCharArray();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2018_ = recoveredValue69;
            float recoveredValue70 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u233A__u00B6_();
            float recoveredValue71 = (recoveredValue70 / 72.0F);
            double recoveredValue72 = (double)(recoveredValue71);
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2022_ = recoveredValue72;
            java.awt.Graphics2D recoveredValue73 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            com.spire.presentation.packages.sprmqja recoveredValue74 = ((com.spire.presentation.packages.sprvyia)(this)).spr_uFE3C__u232D__uFEFF__u2014_();
            java.awt.Color recoveredValue75 = ((com.spire.presentation.packages.sprmqja)(recoveredValue74)).spr_u21A0__u00AC_();
            ((java.awt.Graphics2D)(recoveredValue73)).setPaint((java.awt.Paint)(recoveredValue75));
            java.awt.Graphics2D recoveredValue76 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.Font recoveredValue77 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2154__u232D__uFEFF__u2014_();
            java.awt.FontMetrics recoveredValue78 = ((java.awt.Graphics2D)(recoveredValue76)).getFontMetrics((java.awt.Font)(recoveredValue77));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046_ = recoveredValue78;
            return;
         } else {
            boolean recoveredValue79 = com.spire.presentation.packages.sprvyia.spr_u25D0__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0), (com.spire.presentation.packages.sprklja)(arg2));
            long recoveredValue80 = java.lang.System.currentTimeMillis();
            java.awt.Font recoveredValue81 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg2));
            java.awt.Font recoveredValue82 = ((java.awt.Font)(recoveredValue81)).deriveFont((java.util.Map)(recoveredValue52));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2021_ = recoveredValue82;
            com.spire.presentation.packages.sprklja recoveredValue83 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u25A8__u232D__uFEFF__u2014_();
            float recoveredValue84 = ((com.spire.presentation.packages.sprklja)(recoveredValue83)).spr_u2583__u25A5_();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2019_ = recoveredValue84;
            java.awt.Font recoveredValue85 = ((com.spire.presentation.packages.sprklja)(arg2)).spr_u21A0__u00AC_();
            java.awt.Graphics2D recoveredValue86 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.font.FontRenderContext recoveredValue87 = ((java.awt.Graphics2D)(recoveredValue86)).getFontRenderContext();
            java.awt.font.GlyphVector recoveredValue88 = ((java.awt.Font)(recoveredValue85)).createGlyphVector((java.awt.font.FontRenderContext)(recoveredValue87), (java.lang.String)(arg1));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u00A9_ = recoveredValue88;
            char[] recoveredValue89 = ((java.lang.String)(arg1)).toCharArray();
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2018_ = recoveredValue89;
            float recoveredValue90 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u233A__u00B6_();
            float recoveredValue91 = (recoveredValue90 / 72.0F);
            double recoveredValue92 = (double)(recoveredValue91);
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2022_ = recoveredValue92;
            java.awt.Graphics2D recoveredValue93 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            com.spire.presentation.packages.sprmqja recoveredValue94 = ((com.spire.presentation.packages.sprvyia)(this)).spr_uFE3C__u232D__uFEFF__u2014_();
            java.awt.Color recoveredValue95 = ((com.spire.presentation.packages.sprmqja)(recoveredValue94)).spr_u21A0__u00AC_();
            ((java.awt.Graphics2D)(recoveredValue93)).setPaint((java.awt.Paint)(recoveredValue95));
            java.awt.Graphics2D recoveredValue96 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046__u232E__uFEFF__u2014_();
            java.awt.Font recoveredValue97 = ((com.spire.presentation.packages.sprvyia)(this)).spr_u2154__u232D__uFEFF__u2014_();
            java.awt.FontMetrics recoveredValue98 = ((java.awt.Graphics2D)(recoveredValue96)).getFontMetrics((java.awt.Font)(recoveredValue97));
            ((com.spire.presentation.packages.sprvyia)(this)).spr_u2046_ = recoveredValue98;
            return;
         }
      }
   }

   private static java.awt.font.GlyphVector spr_u2529__u232D__uFEFF__u2014_(java.awt.font.GlyphVector arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((java.awt.font.GlyphVector)(arg0)).getNumGlyphs();
         if (recoveredValue2 >= recoveredValue4) {
            return (java.awt.font.GlyphVector)(arg0);
         } else {
            int recoveredValue5 = recoveredValue1 + (1);
            java.awt.geom.AffineTransform recoveredValue6 = java.awt.geom.AffineTransform.getShearInstance((double)(-0.17D), (double)(0.0D));
            ((java.awt.font.GlyphVector)(arg0)).setGlyphTransform((int)(recoveredValue1), (java.awt.geom.AffineTransform)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }

   private static float spr_u06E9__u232E__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, com.spire.presentation.packages.sprklja arg1) {
      java.awt.Graphics2D recoveredValue0 = com.spire.presentation.packages.sprfrja.spr_u203B__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0));
      java.awt.Font recoveredValue1 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg1));
      java.awt.FontMetrics recoveredValue2 = ((java.awt.Graphics2D)(recoveredValue0)).getFontMetrics((java.awt.Font)(recoveredValue1));
      java.awt.FontMetrics recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = ((java.awt.FontMetrics)(recoveredValue2)).getWidths();
      int[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = recoveredValue4.length;
      if (recoveredValue6 <= 8) {
         int[] recoveredValue7 = new int[0];
         int[] recoveredValue8 = recoveredValue7;
         char[] recoveredValue9 = new char[10];
         recoveredValue9[0] = (char)(32);
         recoveredValue9[1] = (char)(51);
         recoveredValue9[2] = (char)(105);
         recoveredValue9[3] = (char)(73);
         recoveredValue9[4] = (char)(124);
         recoveredValue9[5] = (char)(46);
         recoveredValue9[6] = (char)(87);
         recoveredValue9[7] = (char)(109);
         recoveredValue9[8] = (char)(88);
         recoveredValue9[9] = (char)(64);
         char[] recoveredValue10 = recoveredValue9;
         int recoveredValue11 = 0;
         int[] recoveredValue12 = recoveredValue8;
         int recoveredValue13 = recoveredValue8.length;
         int recoveredValue14 = recoveredValue13;
         int recoveredValue15 = 0;
         int recoveredValue16 = (int)(recoveredValue11);
         int recoveredValue17 = (int)(recoveredValue15);
         int recoveredValue18 = (int)(0);
         looprecoveredValue19: while (true) {
            if (recoveredValue18 >= recoveredValue14) {
               if (recoveredValue16 != 0) {
                  char[] recoveredValue20 = recoveredValue10;
                  int recoveredValue21 = recoveredValue10.length;
                  int recoveredValue22 = recoveredValue21;
                  int recoveredValue23 = 0;
                  int recoveredValue24 = (int)(recoveredValue16);
                  int recoveredValue25 = (int)(recoveredValue23);
                  int recoveredValue26 = (int)(0);
                  looprecoveredValue27: while (true) {
                     if (recoveredValue26 >= recoveredValue22) {
                        float recoveredValue28 = (float)(recoveredValue24);
                        return (float)(recoveredValue28);
                     } else {
                        char recoveredValue29 = recoveredValue20[recoveredValue25];
                        char recoveredValue30 = recoveredValue29;
                        int recoveredValue31 = ((java.awt.FontMetrics)(recoveredValue3)).charWidth((char)(recoveredValue29));
                        int recoveredValue32 = recoveredValue31;
                        if (recoveredValue24 != 0) {
                           if (recoveredValue24 == 0) {
                              int recoveredValue33 = recoveredValue25 + (1);
                              int recoveredValue34 = (int)(recoveredValue24);
                              int recoveredValue35 = (int)(recoveredValue33);
                              int recoveredValue36 = (int)(recoveredValue33);
                              recoveredValue24 = recoveredValue34;
                              recoveredValue25 = recoveredValue35;
                              recoveredValue26 = recoveredValue36;
                              continue looprecoveredValue27;
                           } else {
                              if (recoveredValue32 == recoveredValue24) {
                                 int recoveredValue37 = recoveredValue25 + (1);
                                 int recoveredValue38 = (int)(recoveredValue24);
                                 int recoveredValue39 = (int)(recoveredValue37);
                                 int recoveredValue40 = (int)(recoveredValue37);
                                 recoveredValue24 = recoveredValue38;
                                 recoveredValue25 = recoveredValue39;
                                 recoveredValue26 = recoveredValue40;
                                 continue looprecoveredValue27;
                              } else {
                                 return (float)(-1.0F);
                              }
                           }
                        } else {
                           if (recoveredValue32 == 0) {
                              if (recoveredValue24 == 0) {
                                 int recoveredValue41 = recoveredValue25 + (1);
                                 int recoveredValue42 = (int)(recoveredValue24);
                                 int recoveredValue43 = (int)(recoveredValue41);
                                 int recoveredValue44 = (int)(recoveredValue41);
                                 recoveredValue24 = recoveredValue42;
                                 recoveredValue25 = recoveredValue43;
                                 recoveredValue26 = recoveredValue44;
                                 continue looprecoveredValue27;
                              } else {
                                 if (recoveredValue32 == recoveredValue24) {
                                    int recoveredValue45 = recoveredValue25 + (1);
                                    int recoveredValue46 = (int)(recoveredValue24);
                                    int recoveredValue47 = (int)(recoveredValue45);
                                    int recoveredValue48 = (int)(recoveredValue45);
                                    recoveredValue24 = recoveredValue46;
                                    recoveredValue25 = recoveredValue47;
                                    recoveredValue26 = recoveredValue48;
                                    continue looprecoveredValue27;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           } else {
                              int recoveredValue49 = recoveredValue32;
                              if (recoveredValue49 == 0) {
                                 int recoveredValue50 = recoveredValue25 + (1);
                                 int recoveredValue51 = (int)(recoveredValue49);
                                 int recoveredValue52 = (int)(recoveredValue50);
                                 int recoveredValue53 = (int)(recoveredValue50);
                                 recoveredValue24 = recoveredValue51;
                                 recoveredValue25 = recoveredValue52;
                                 recoveredValue26 = recoveredValue53;
                                 continue looprecoveredValue27;
                              } else {
                                 if (recoveredValue32 == recoveredValue49) {
                                    int recoveredValue54 = recoveredValue25 + (1);
                                    int recoveredValue55 = (int)(recoveredValue49);
                                    int recoveredValue56 = (int)(recoveredValue54);
                                    int recoveredValue57 = (int)(recoveredValue54);
                                    recoveredValue24 = recoveredValue55;
                                    recoveredValue25 = recoveredValue56;
                                    recoveredValue26 = recoveredValue57;
                                    continue looprecoveredValue27;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  char recoveredValue58 = recoveredValue10[0];
                  int recoveredValue59 = ((java.awt.FontMetrics)(recoveredValue3)).charWidth((char)(recoveredValue58));
                  int recoveredValue60 = recoveredValue59;
                  char[] recoveredValue61 = recoveredValue10;
                  int recoveredValue62 = recoveredValue10.length;
                  int recoveredValue63 = recoveredValue62;
                  int recoveredValue64 = 0;
                  int recoveredValue65 = (int)(recoveredValue60);
                  int recoveredValue66 = (int)(recoveredValue64);
                  int recoveredValue67 = (int)(0);
                  looprecoveredValue68: while (true) {
                     if (recoveredValue67 >= recoveredValue63) {
                        float recoveredValue69 = (float)(recoveredValue65);
                        return (float)(recoveredValue69);
                     } else {
                        char recoveredValue70 = recoveredValue61[recoveredValue66];
                        char recoveredValue71 = recoveredValue70;
                        int recoveredValue72 = ((java.awt.FontMetrics)(recoveredValue3)).charWidth((char)(recoveredValue70));
                        int recoveredValue73 = recoveredValue72;
                        if (recoveredValue65 != 0) {
                           if (recoveredValue65 == 0) {
                              int recoveredValue74 = recoveredValue66 + (1);
                              int recoveredValue75 = (int)(recoveredValue65);
                              int recoveredValue76 = (int)(recoveredValue74);
                              int recoveredValue77 = (int)(recoveredValue74);
                              recoveredValue65 = recoveredValue75;
                              recoveredValue66 = recoveredValue76;
                              recoveredValue67 = recoveredValue77;
                              continue looprecoveredValue68;
                           } else {
                              if (recoveredValue73 == recoveredValue65) {
                                 int recoveredValue78 = recoveredValue66 + (1);
                                 int recoveredValue79 = (int)(recoveredValue65);
                                 int recoveredValue80 = (int)(recoveredValue78);
                                 int recoveredValue81 = (int)(recoveredValue78);
                                 recoveredValue65 = recoveredValue79;
                                 recoveredValue66 = recoveredValue80;
                                 recoveredValue67 = recoveredValue81;
                                 continue looprecoveredValue68;
                              } else {
                                 return (float)(-1.0F);
                              }
                           }
                        } else {
                           if (recoveredValue73 == 0) {
                              if (recoveredValue65 == 0) {
                                 int recoveredValue82 = recoveredValue66 + (1);
                                 int recoveredValue83 = (int)(recoveredValue65);
                                 int recoveredValue84 = (int)(recoveredValue82);
                                 int recoveredValue85 = (int)(recoveredValue82);
                                 recoveredValue65 = recoveredValue83;
                                 recoveredValue66 = recoveredValue84;
                                 recoveredValue67 = recoveredValue85;
                                 continue looprecoveredValue68;
                              } else {
                                 if (recoveredValue73 == recoveredValue65) {
                                    int recoveredValue86 = recoveredValue66 + (1);
                                    int recoveredValue87 = (int)(recoveredValue65);
                                    int recoveredValue88 = (int)(recoveredValue86);
                                    int recoveredValue89 = (int)(recoveredValue86);
                                    recoveredValue65 = recoveredValue87;
                                    recoveredValue66 = recoveredValue88;
                                    recoveredValue67 = recoveredValue89;
                                    continue looprecoveredValue68;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           } else {
                              int recoveredValue90 = recoveredValue73;
                              if (recoveredValue90 == 0) {
                                 int recoveredValue91 = recoveredValue66 + (1);
                                 int recoveredValue92 = (int)(recoveredValue90);
                                 int recoveredValue93 = (int)(recoveredValue91);
                                 int recoveredValue94 = (int)(recoveredValue91);
                                 recoveredValue65 = recoveredValue92;
                                 recoveredValue66 = recoveredValue93;
                                 recoveredValue67 = recoveredValue94;
                                 continue looprecoveredValue68;
                              } else {
                                 if (recoveredValue73 == recoveredValue90) {
                                    int recoveredValue95 = recoveredValue66 + (1);
                                    int recoveredValue96 = (int)(recoveredValue90);
                                    int recoveredValue97 = (int)(recoveredValue95);
                                    int recoveredValue98 = (int)(recoveredValue95);
                                    recoveredValue65 = recoveredValue96;
                                    recoveredValue66 = recoveredValue97;
                                    recoveredValue67 = recoveredValue98;
                                    continue looprecoveredValue68;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue99 = recoveredValue12[recoveredValue17];
               int recoveredValue100 = recoveredValue99;
               if (recoveredValue16 != 0) {
                  if (recoveredValue16 == 0) {
                     int recoveredValue101 = recoveredValue17 + (1);
                     int recoveredValue102 = (int)(recoveredValue16);
                     int recoveredValue103 = (int)(recoveredValue101);
                     int recoveredValue104 = (int)(recoveredValue101);
                     recoveredValue16 = recoveredValue102;
                     recoveredValue17 = recoveredValue103;
                     recoveredValue18 = recoveredValue104;
                     continue looprecoveredValue19;
                  } else {
                     int recoveredValue105 = recoveredValue5[recoveredValue100];
                     if (recoveredValue105 == recoveredValue16) {
                        int recoveredValue106 = recoveredValue17 + (1);
                        int recoveredValue107 = (int)(recoveredValue16);
                        int recoveredValue108 = (int)(recoveredValue106);
                        int recoveredValue109 = (int)(recoveredValue106);
                        recoveredValue16 = recoveredValue107;
                        recoveredValue17 = recoveredValue108;
                        recoveredValue18 = recoveredValue109;
                        continue looprecoveredValue19;
                     } else {
                        return (float)(-1.0F);
                     }
                  }
               } else {
                  int recoveredValue110 = recoveredValue5[recoveredValue100];
                  if (recoveredValue110 == 0) {
                     if (recoveredValue16 == 0) {
                        int recoveredValue111 = recoveredValue17 + (1);
                        int recoveredValue112 = (int)(recoveredValue16);
                        int recoveredValue113 = (int)(recoveredValue111);
                        int recoveredValue114 = (int)(recoveredValue111);
                        recoveredValue16 = recoveredValue112;
                        recoveredValue17 = recoveredValue113;
                        recoveredValue18 = recoveredValue114;
                        continue looprecoveredValue19;
                     } else {
                        int recoveredValue115 = recoveredValue5[recoveredValue100];
                        if (recoveredValue115 == recoveredValue16) {
                           int recoveredValue116 = recoveredValue17 + (1);
                           int recoveredValue117 = (int)(recoveredValue16);
                           int recoveredValue118 = (int)(recoveredValue116);
                           int recoveredValue119 = (int)(recoveredValue116);
                           recoveredValue16 = recoveredValue117;
                           recoveredValue17 = recoveredValue118;
                           recoveredValue18 = recoveredValue119;
                           continue looprecoveredValue19;
                        } else {
                           return (float)(-1.0F);
                        }
                     }
                  } else {
                     int recoveredValue120 = recoveredValue5[recoveredValue100];
                     int recoveredValue121 = recoveredValue120;
                     if (recoveredValue121 == 0) {
                        int recoveredValue122 = recoveredValue17 + (1);
                        int recoveredValue123 = (int)(recoveredValue121);
                        int recoveredValue124 = (int)(recoveredValue122);
                        int recoveredValue125 = (int)(recoveredValue122);
                        recoveredValue16 = recoveredValue123;
                        recoveredValue17 = recoveredValue124;
                        recoveredValue18 = recoveredValue125;
                        continue looprecoveredValue19;
                     } else {
                        int recoveredValue126 = recoveredValue5[recoveredValue100];
                        if (recoveredValue126 == recoveredValue121) {
                           int recoveredValue127 = recoveredValue17 + (1);
                           int recoveredValue128 = (int)(recoveredValue121);
                           int recoveredValue129 = (int)(recoveredValue127);
                           int recoveredValue130 = (int)(recoveredValue127);
                           recoveredValue16 = recoveredValue128;
                           recoveredValue17 = recoveredValue129;
                           recoveredValue18 = recoveredValue130;
                           continue looprecoveredValue19;
                        } else {
                           return (float)(-1.0F);
                        }
                     }
                  }
               }
            }
         }
      } else {
         int[] recoveredValue131 = new int[5];
         recoveredValue131[0] = 0;
         recoveredValue131[1] = 1;
         recoveredValue131[2] = 2;
         recoveredValue131[3] = 5;
         recoveredValue131[4] = 8;
         int[] recoveredValue132 = recoveredValue131;
         char[] recoveredValue133 = new char[10];
         recoveredValue133[0] = (char)(32);
         recoveredValue133[1] = (char)(51);
         recoveredValue133[2] = (char)(105);
         recoveredValue133[3] = (char)(73);
         recoveredValue133[4] = (char)(124);
         recoveredValue133[5] = (char)(46);
         recoveredValue133[6] = (char)(87);
         recoveredValue133[7] = (char)(109);
         recoveredValue133[8] = (char)(88);
         recoveredValue133[9] = (char)(64);
         char[] recoveredValue134 = recoveredValue133;
         int recoveredValue135 = 0;
         int[] recoveredValue136 = recoveredValue132;
         int recoveredValue137 = recoveredValue132.length;
         int recoveredValue138 = recoveredValue137;
         int recoveredValue139 = 0;
         int recoveredValue140 = (int)(recoveredValue135);
         int recoveredValue141 = (int)(recoveredValue139);
         int recoveredValue142 = (int)(0);
         looprecoveredValue143: while (true) {
            if (recoveredValue142 >= recoveredValue138) {
               if (recoveredValue140 != 0) {
                  char[] recoveredValue144 = recoveredValue134;
                  int recoveredValue145 = recoveredValue134.length;
                  int recoveredValue146 = recoveredValue145;
                  int recoveredValue147 = 0;
                  int recoveredValue148 = (int)(recoveredValue140);
                  int recoveredValue149 = (int)(recoveredValue147);
                  int recoveredValue150 = (int)(0);
                  looprecoveredValue151: while (true) {
                     if (recoveredValue150 >= recoveredValue146) {
                        float recoveredValue152 = (float)(recoveredValue148);
                        return (float)(recoveredValue152);
                     } else {
                        char recoveredValue153 = recoveredValue144[recoveredValue149];
                        char recoveredValue154 = recoveredValue153;
                        int recoveredValue155 = ((java.awt.FontMetrics)(recoveredValue3)).charWidth((char)(recoveredValue153));
                        int recoveredValue156 = recoveredValue155;
                        if (recoveredValue148 != 0) {
                           if (recoveredValue148 == 0) {
                              int recoveredValue157 = recoveredValue149 + (1);
                              int recoveredValue158 = (int)(recoveredValue148);
                              int recoveredValue159 = (int)(recoveredValue157);
                              int recoveredValue160 = (int)(recoveredValue157);
                              recoveredValue148 = recoveredValue158;
                              recoveredValue149 = recoveredValue159;
                              recoveredValue150 = recoveredValue160;
                              continue looprecoveredValue151;
                           } else {
                              if (recoveredValue156 == recoveredValue148) {
                                 int recoveredValue161 = recoveredValue149 + (1);
                                 int recoveredValue162 = (int)(recoveredValue148);
                                 int recoveredValue163 = (int)(recoveredValue161);
                                 int recoveredValue164 = (int)(recoveredValue161);
                                 recoveredValue148 = recoveredValue162;
                                 recoveredValue149 = recoveredValue163;
                                 recoveredValue150 = recoveredValue164;
                                 continue looprecoveredValue151;
                              } else {
                                 return (float)(-1.0F);
                              }
                           }
                        } else {
                           if (recoveredValue156 == 0) {
                              if (recoveredValue148 == 0) {
                                 int recoveredValue165 = recoveredValue149 + (1);
                                 int recoveredValue166 = (int)(recoveredValue148);
                                 int recoveredValue167 = (int)(recoveredValue165);
                                 int recoveredValue168 = (int)(recoveredValue165);
                                 recoveredValue148 = recoveredValue166;
                                 recoveredValue149 = recoveredValue167;
                                 recoveredValue150 = recoveredValue168;
                                 continue looprecoveredValue151;
                              } else {
                                 if (recoveredValue156 == recoveredValue148) {
                                    int recoveredValue169 = recoveredValue149 + (1);
                                    int recoveredValue170 = (int)(recoveredValue148);
                                    int recoveredValue171 = (int)(recoveredValue169);
                                    int recoveredValue172 = (int)(recoveredValue169);
                                    recoveredValue148 = recoveredValue170;
                                    recoveredValue149 = recoveredValue171;
                                    recoveredValue150 = recoveredValue172;
                                    continue looprecoveredValue151;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           } else {
                              int recoveredValue173 = recoveredValue156;
                              if (recoveredValue173 == 0) {
                                 int recoveredValue174 = recoveredValue149 + (1);
                                 int recoveredValue175 = (int)(recoveredValue173);
                                 int recoveredValue176 = (int)(recoveredValue174);
                                 int recoveredValue177 = (int)(recoveredValue174);
                                 recoveredValue148 = recoveredValue175;
                                 recoveredValue149 = recoveredValue176;
                                 recoveredValue150 = recoveredValue177;
                                 continue looprecoveredValue151;
                              } else {
                                 if (recoveredValue156 == recoveredValue173) {
                                    int recoveredValue178 = recoveredValue149 + (1);
                                    int recoveredValue179 = (int)(recoveredValue173);
                                    int recoveredValue180 = (int)(recoveredValue178);
                                    int recoveredValue181 = (int)(recoveredValue178);
                                    recoveredValue148 = recoveredValue179;
                                    recoveredValue149 = recoveredValue180;
                                    recoveredValue150 = recoveredValue181;
                                    continue looprecoveredValue151;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  char recoveredValue182 = recoveredValue134[0];
                  int recoveredValue183 = ((java.awt.FontMetrics)(recoveredValue3)).charWidth((char)(recoveredValue182));
                  int recoveredValue184 = recoveredValue183;
                  char[] recoveredValue185 = recoveredValue134;
                  int recoveredValue186 = recoveredValue134.length;
                  int recoveredValue187 = recoveredValue186;
                  int recoveredValue188 = 0;
                  int recoveredValue189 = (int)(recoveredValue184);
                  int recoveredValue190 = (int)(recoveredValue188);
                  int recoveredValue191 = (int)(0);
                  looprecoveredValue192: while (true) {
                     if (recoveredValue191 >= recoveredValue187) {
                        float recoveredValue193 = (float)(recoveredValue189);
                        return (float)(recoveredValue193);
                     } else {
                        char recoveredValue194 = recoveredValue185[recoveredValue190];
                        char recoveredValue195 = recoveredValue194;
                        int recoveredValue196 = ((java.awt.FontMetrics)(recoveredValue3)).charWidth((char)(recoveredValue194));
                        int recoveredValue197 = recoveredValue196;
                        if (recoveredValue189 != 0) {
                           if (recoveredValue189 == 0) {
                              int recoveredValue198 = recoveredValue190 + (1);
                              int recoveredValue199 = (int)(recoveredValue189);
                              int recoveredValue200 = (int)(recoveredValue198);
                              int recoveredValue201 = (int)(recoveredValue198);
                              recoveredValue189 = recoveredValue199;
                              recoveredValue190 = recoveredValue200;
                              recoveredValue191 = recoveredValue201;
                              continue looprecoveredValue192;
                           } else {
                              if (recoveredValue197 == recoveredValue189) {
                                 int recoveredValue202 = recoveredValue190 + (1);
                                 int recoveredValue203 = (int)(recoveredValue189);
                                 int recoveredValue204 = (int)(recoveredValue202);
                                 int recoveredValue205 = (int)(recoveredValue202);
                                 recoveredValue189 = recoveredValue203;
                                 recoveredValue190 = recoveredValue204;
                                 recoveredValue191 = recoveredValue205;
                                 continue looprecoveredValue192;
                              } else {
                                 return (float)(-1.0F);
                              }
                           }
                        } else {
                           if (recoveredValue197 == 0) {
                              if (recoveredValue189 == 0) {
                                 int recoveredValue206 = recoveredValue190 + (1);
                                 int recoveredValue207 = (int)(recoveredValue189);
                                 int recoveredValue208 = (int)(recoveredValue206);
                                 int recoveredValue209 = (int)(recoveredValue206);
                                 recoveredValue189 = recoveredValue207;
                                 recoveredValue190 = recoveredValue208;
                                 recoveredValue191 = recoveredValue209;
                                 continue looprecoveredValue192;
                              } else {
                                 if (recoveredValue197 == recoveredValue189) {
                                    int recoveredValue210 = recoveredValue190 + (1);
                                    int recoveredValue211 = (int)(recoveredValue189);
                                    int recoveredValue212 = (int)(recoveredValue210);
                                    int recoveredValue213 = (int)(recoveredValue210);
                                    recoveredValue189 = recoveredValue211;
                                    recoveredValue190 = recoveredValue212;
                                    recoveredValue191 = recoveredValue213;
                                    continue looprecoveredValue192;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           } else {
                              int recoveredValue214 = recoveredValue197;
                              if (recoveredValue214 == 0) {
                                 int recoveredValue215 = recoveredValue190 + (1);
                                 int recoveredValue216 = (int)(recoveredValue214);
                                 int recoveredValue217 = (int)(recoveredValue215);
                                 int recoveredValue218 = (int)(recoveredValue215);
                                 recoveredValue189 = recoveredValue216;
                                 recoveredValue190 = recoveredValue217;
                                 recoveredValue191 = recoveredValue218;
                                 continue looprecoveredValue192;
                              } else {
                                 if (recoveredValue197 == recoveredValue214) {
                                    int recoveredValue219 = recoveredValue190 + (1);
                                    int recoveredValue220 = (int)(recoveredValue214);
                                    int recoveredValue221 = (int)(recoveredValue219);
                                    int recoveredValue222 = (int)(recoveredValue219);
                                    recoveredValue189 = recoveredValue220;
                                    recoveredValue190 = recoveredValue221;
                                    recoveredValue191 = recoveredValue222;
                                    continue looprecoveredValue192;
                                 } else {
                                    return (float)(-1.0F);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue223 = recoveredValue136[recoveredValue141];
               int recoveredValue224 = recoveredValue223;
               if (recoveredValue140 != 0) {
                  if (recoveredValue140 == 0) {
                     int recoveredValue225 = recoveredValue141 + (1);
                     int recoveredValue226 = (int)(recoveredValue140);
                     int recoveredValue227 = (int)(recoveredValue225);
                     int recoveredValue228 = (int)(recoveredValue225);
                     recoveredValue140 = recoveredValue226;
                     recoveredValue141 = recoveredValue227;
                     recoveredValue142 = recoveredValue228;
                     continue looprecoveredValue143;
                  } else {
                     int recoveredValue229 = recoveredValue5[recoveredValue224];
                     if (recoveredValue229 == recoveredValue140) {
                        int recoveredValue230 = recoveredValue141 + (1);
                        int recoveredValue231 = (int)(recoveredValue140);
                        int recoveredValue232 = (int)(recoveredValue230);
                        int recoveredValue233 = (int)(recoveredValue230);
                        recoveredValue140 = recoveredValue231;
                        recoveredValue141 = recoveredValue232;
                        recoveredValue142 = recoveredValue233;
                        continue looprecoveredValue143;
                     } else {
                        return (float)(-1.0F);
                     }
                  }
               } else {
                  int recoveredValue234 = recoveredValue5[recoveredValue224];
                  if (recoveredValue234 == 0) {
                     if (recoveredValue140 == 0) {
                        int recoveredValue235 = recoveredValue141 + (1);
                        int recoveredValue236 = (int)(recoveredValue140);
                        int recoveredValue237 = (int)(recoveredValue235);
                        int recoveredValue238 = (int)(recoveredValue235);
                        recoveredValue140 = recoveredValue236;
                        recoveredValue141 = recoveredValue237;
                        recoveredValue142 = recoveredValue238;
                        continue looprecoveredValue143;
                     } else {
                        int recoveredValue239 = recoveredValue5[recoveredValue224];
                        if (recoveredValue239 == recoveredValue140) {
                           int recoveredValue240 = recoveredValue141 + (1);
                           int recoveredValue241 = (int)(recoveredValue140);
                           int recoveredValue242 = (int)(recoveredValue240);
                           int recoveredValue243 = (int)(recoveredValue240);
                           recoveredValue140 = recoveredValue241;
                           recoveredValue141 = recoveredValue242;
                           recoveredValue142 = recoveredValue243;
                           continue looprecoveredValue143;
                        } else {
                           return (float)(-1.0F);
                        }
                     }
                  } else {
                     int recoveredValue244 = recoveredValue5[recoveredValue224];
                     int recoveredValue245 = recoveredValue244;
                     if (recoveredValue245 == 0) {
                        int recoveredValue246 = recoveredValue141 + (1);
                        int recoveredValue247 = (int)(recoveredValue245);
                        int recoveredValue248 = (int)(recoveredValue246);
                        int recoveredValue249 = (int)(recoveredValue246);
                        recoveredValue140 = recoveredValue247;
                        recoveredValue141 = recoveredValue248;
                        recoveredValue142 = recoveredValue249;
                        continue looprecoveredValue143;
                     } else {
                        int recoveredValue250 = recoveredValue5[recoveredValue224];
                        if (recoveredValue250 == recoveredValue245) {
                           int recoveredValue251 = recoveredValue141 + (1);
                           int recoveredValue252 = (int)(recoveredValue245);
                           int recoveredValue253 = (int)(recoveredValue251);
                           int recoveredValue254 = (int)(recoveredValue251);
                           recoveredValue140 = recoveredValue252;
                           recoveredValue141 = recoveredValue253;
                           recoveredValue142 = recoveredValue254;
                           continue looprecoveredValue143;
                        } else {
                           return (float)(-1.0F);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static float spr_u2328__u232D__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, com.spire.presentation.packages.sprklja arg1) {
      java.awt.Graphics2D recoveredValue0 = com.spire.presentation.packages.sprfrja.spr_u203B__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0));
      java.awt.Font recoveredValue1 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg1));
      java.awt.FontMetrics recoveredValue2 = ((java.awt.Graphics2D)(recoveredValue0)).getFontMetrics((java.awt.Font)(recoveredValue1));
      java.awt.FontMetrics recoveredValue3 = recoveredValue2;
      char[] recoveredValue4 = new char[10];
      recoveredValue4[0] = (char)(32);
      recoveredValue4[1] = (char)(51);
      recoveredValue4[2] = (char)(105);
      recoveredValue4[3] = (char)(73);
      recoveredValue4[4] = (char)(124);
      recoveredValue4[5] = (char)(46);
      recoveredValue4[6] = (char)(87);
      recoveredValue4[7] = (char)(109);
      recoveredValue4[8] = (char)(88);
      recoveredValue4[9] = (char)(64);
      char[] recoveredValue5 = recoveredValue4;
      char recoveredValue6 = recoveredValue5[0];
      int recoveredValue7 = ((java.awt.FontMetrics)(recoveredValue3)).charWidth((char)(recoveredValue6));
      float recoveredValue8 = (float)(recoveredValue7);
      float recoveredValue9 = recoveredValue8;
      char[] recoveredValue10 = recoveredValue5;
      int recoveredValue11 = recoveredValue5.length;
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      float recoveredValue14 = (float)(recoveredValue9);
      int recoveredValue15 = (int)(recoveredValue13);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 >= recoveredValue12) {
            return (float)(recoveredValue14);
         } else {
            char recoveredValue18 = recoveredValue10[recoveredValue15];
            char recoveredValue19 = recoveredValue18;
            int recoveredValue20 = recoveredValue15 + (1);
            float recoveredValue21 = com.spire.presentation.packages.sprvyia.spr_u3004__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0), (com.spire.presentation.packages.sprklja)(arg1), (char)(recoveredValue19));
            float recoveredValue22 = recoveredValue21;
            float recoveredValue23 = (float)(recoveredValue22);
            int recoveredValue24 = (int)(recoveredValue20);
            int recoveredValue25 = (int)(recoveredValue20);
            recoveredValue14 = recoveredValue23;
            recoveredValue15 = recoveredValue24;
            recoveredValue16 = recoveredValue25;
            continue looprecoveredValue17;
         }
      }
   }

   private static float spr_u3004__u232D__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, com.spire.presentation.packages.sprklja arg1, char arg2) {
      java.awt.Font recoveredValue0 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(arg1));
      java.awt.font.GlyphVector recoveredValue1 = com.spire.presentation.packages.sprvyia.spr_u215A__u232C__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0), (java.awt.Font)(recoveredValue0), (char)(arg2));
      java.awt.font.GlyphMetrics recoveredValue2 = ((java.awt.font.GlyphVector)(recoveredValue1)).getGlyphMetrics((int)(0));
      java.awt.font.GlyphMetrics recoveredValue3 = recoveredValue2;
      java.awt.Shape recoveredValue4 = ((java.awt.font.GlyphVector)(recoveredValue1)).getGlyphVisualBounds((int)(0));
      java.awt.Rectangle recoveredValue5 = ((java.awt.Shape)(recoveredValue4)).getBounds();
      double recoveredValue6 = ((java.awt.Rectangle)(recoveredValue5)).getWidth();
      float recoveredValue7 = ((java.awt.font.GlyphMetrics)(recoveredValue3)).getLSB();
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = (recoveredValue6 + recoveredValue8);
      float recoveredValue10 = ((java.awt.font.GlyphMetrics)(recoveredValue3)).getRSB();
      double recoveredValue11 = (double)(recoveredValue10);
      double recoveredValue12 = (recoveredValue9 + recoveredValue11);
      float recoveredValue13 = (float)(recoveredValue12);
      return (float)(recoveredValue13);
   }

   private static final java.awt.font.GlyphVector spr_u215A__u232C__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, java.awt.Font arg1, char arg2) {
      java.awt.Graphics2D recoveredValue0 = com.spire.presentation.packages.sprfrja.spr_u203B__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprfrja)(arg0));
      java.awt.font.FontRenderContext recoveredValue1 = ((java.awt.Graphics2D)(recoveredValue0)).getFontRenderContext();
      char[] recoveredValue2 = new char[1];
      recoveredValue2[0] = arg2;
      java.awt.font.GlyphVector recoveredValue3 = ((java.awt.Font)(arg1)).createGlyphVector((java.awt.font.FontRenderContext)(recoveredValue1), (char[])(recoveredValue2));
      return (java.awt.font.GlyphVector)(recoveredValue3);
   }
}
