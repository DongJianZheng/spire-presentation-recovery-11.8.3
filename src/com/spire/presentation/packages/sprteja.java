package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbcja;
import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprklja;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprlsja;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprniy;
import com.spire.presentation.packages.sprpaia;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprquq;
import com.spire.presentation.packages.sprvjja;
import com.spire.presentation.packages.sprwhja;
import java.awt.font.GlyphVector;
import java.awt.font.TextLayout;
import java.util.HashMap;
import java.awt.Font;
import java.awt.font.FontRenderContext;
import java.awt.font.TextAttribute;
import java.awt.font.TextMeasurer;
import java.awt.geom.AffineTransform;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.util.Map;

public final class sprteja {
   private int spr_u2030_;
   private TextMeasurer spr_uFE3C_;
   public FontRenderContext spr_u2023_;
   public static AffineTransform spr_u2013_ = AffineTransform.getRotateInstance(Math.PI / 2);
   public sprvjja spr_uFEFF__u2014_;
   public sprklja spr_u00AC_;
   public boolean spr_uFE3B_ = false;
   public float spr_u203B_;
   public float spr_u00A7_;
   public int spr_u2046_;
   public String spr_u2122_;
   public static final int spr_u2021_ = 1;
   public float spr_u2022_;
   public static final int spr_u00AE_ = 0;
   private TextMeasurer spr_u00A9_;
   private int spr_u2019_;
   public Map<TextAttribute, Object> spr_u00B6_;
   private int spr_u201C_;
   public static String spr_u2018_;
   private int spr_u2020_;
   private static int spr_u2026_ = 999999;
   public sprfrja spr_u203C_;
   public String spr_u201D_;
   private float spr_u2031_;

   public float spr_u257A__u232D__uFEFF__u2014_/* $VF was: spr╺⌭﻿— */(int i, int j) {
      return this.spr_u00A9_.getAdvanceBetween(i, j);
   }

   public int spr_u257A__u2518_/* $VF was: spr╺┘ */() {
      return this.spr_u2019_;
   }

   public int spr_u203B__u232E__uFEFF__u2014_/* $VF was: spr※⌮﻿— */(int i, float f) {
      return this.spr_u2440__u232D__uFEFF__u2014_/* $VF was: spr⑀⌭﻿— */(this.spr_u201D_, i, f);
   }

   public sprteja(sprfrja sprfrja, String s, sprklja sprklja, FontRenderContext fontrendercontext, sprvjja sprvjja, float f, float f1, boolean i) {
      this(sprfrja, s, sprklja, sprklja != null ? sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() : 0, fontrendercontext, sprvjja, f, f1, false, 0);
   }

   public float spr_u201D__u232E__uFEFF__u2014_/* $VF was: spr”⌮﻿— */() {
      return this.spr_u2031_;
   }

   public sprwhja spr_u2019__u232D__uFEFF__u2014_/* $VF was: spr’⌭﻿— */() {
      if (this.spr_u2019_ < this.spr_u2020_ && !this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u21C6__u2514_/* $VF was: spr⇆└ */()) {
         return this.spr_u322C__u20DD__u232C__uFEFF__u2014_/* $VF was: spr㈬⃝⌬﻿— */();
      }

      this.spr_u2030_ = this.spr_u2030_ + this.spr_u2020_;
      if (this.spr_u2030_ >= this.spr_u201D_.length()) {
         return null;
      }

      String s;
      int i;
      sprteja sprteja;
      if ((i = this.spr_u201D_.indexOf(spr_u2018_, this.spr_u2030_)) >= 0) {
         s = this.spr_u201D_.substring(this.spr_u2030_, this.spr_u2030_ + i - this.spr_u2030_ + spr_u2018_.length());
         sprteja = this;
      } else {
         s = this.spr_u201D_.substring(this.spr_u2030_);
         sprteja = this;
      }

      sprteja.spr_u2122_ = s;
      this.spr_u2020_ = s.length();
      this.spr_u2019_ = 0;
      AttributedString attributedstring = this.spr_u2528__u232D__uFEFF__u2014_/* $VF was: spr┨⌭﻿— */(s);
      if (this.spr_u2523__u232D__uFEFF__u2014_/* $VF was: spr┣⌭﻿— */()) {
         AttributedCharacterIterator attributedcharacteriterator1 = this.spr_u2528__u232D__uFEFF__u2014_/* $VF was: spr┨⌭﻿— */(s.substring(0, s.length() - 1)).getIterator();
         this.spr_uFE3C_ = new TextMeasurer(attributedcharacteriterator1, this.spr_u2023_);
      }

      AttributedCharacterIterator attributedcharacteriterator = attributedstring.getIterator();
      this.spr_u00A9_ = new TextMeasurer(attributedcharacteriterator, this.spr_u2023_);
      return this.spr_u322C__u20DD__u232C__uFEFF__u2014_/* $VF was: spr㈬⃝⌬﻿— */();
   }

   public sprteja(sprfrja sprfrja, String s, sprklja sprklja, FontRenderContext fontrendercontext, sprvjja sprvjja, float f, float f1) {
      this(sprfrja, s, sprklja, sprklja != null ? sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() : 0, fontrendercontext, sprvjja, f, f1, false, 0);
   }

   public float spr_uFE3C__u232E__uFEFF__u2014_/* $VF was: spr︼⌮﻿— */(float f) {
      return this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */() ? f : 1.08864F * f;
   }

   static {
      String s = sprbcja.spr_u2026_;
      if (sprbcja.spr_u2026_ == null || s.length() == 0 || s.charAt(s.length() - 1) == '\n') {
         s = "\n";
      }

      spr_u2018_ = s;
   }

   public boolean spr_u2523__u232D__uFEFF__u2014_/* $VF was: spr┣⌭﻿— */() {
      return this.spr_u00AC_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equalsIgnoreCase(sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("X}wuynr"))
         && this.spr_uFEFF__u2014_ != null
         && this.spr_uFEFF__u2014_.spr_u2507__u2514_/* $VF was: spr┇└ */()
         && this.spr_uFEFF__u2014_.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */()
         && this.spr_u2585__u232D__uFEFF__u2014_/* $VF was: spr▅⌭﻿— */() > 1
         && this.spr_u2122_.endsWith(" ");
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u00A7_;
   }

   public sprteja(sprfrja sprfrja, String s, sprklja sprklja, int i, FontRenderContext fontrendercontext, sprvjja sprvjja, float f, float f1, boolean j, int k) {
      this.spr_u2030_ = 0;
      this.spr_u2019_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u2031_ = 0.0F;
      this.spr_u201C_ = 0;
      this.spr_u00B6_ = null;
      if (sprklja == null) {
         throw new sprkyja(sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u001b!\u000f(Z\"\u001cm]+\u0015#\u000ejZ.\u001b#\u0014\"\u000em\u0018(Z#\u000f!\u0016"));
      }

      this.spr_uFEFF__u2014_ = sprvjja != null ? sprvjja : new sprvjja();
      this.spr_uFE3B_ = (boolean)j;
      this.spr_u00AC_ = sprklja;
      this.spr_u201D_ = s != null ? s.replaceAll(sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("￤"), sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ﾄ")) : "";
      this.spr_u2023_ = fontrendercontext;
      sprlsja sprlsja = sprklja.spr_u25A2__u00A9_/* $VF was: spr▢© */();
      this.spr_u203B_ = sprklja.spr_u252F__u2013_/* $VF was: spr┯– */()
         * sprlsja.spr_u06E9__u233B__uFEFF__u2014_/* $VF was: spr۩⌻﻿— */(sprklja.spr_u2156__u00AE_/* $VF was: spr⅖® */())
         / sprlsja.spr_u25CD__u233B__uFEFF__u2014_/* $VF was: spr◍⌻﻿— */(sprklja.spr_u2156__u00AE_/* $VF was: spr⅖® */());
      this.spr_u00A7_ = f;
      this.spr_u2022_ = f1;
      this.spr_u203C_ = sprfrja;
      this.spr_u2046_ = i;
      this.spr_u201C_ = k;
   }

   public static float spr_u252E__u232D__uFEFF__u2014_/* $VF was: spr┮⌭﻿— */(sprvjja sprvjja, sprklja sprklja, float f, float f1) {
      if (sprvjja == null) {
         sprvjja = new sprvjja();
      }

      float f2 = sprvjja.spr_u2533__u00A7_/* $VF was: spr┳§ */() ? f1 : f;
      if (!sprvjja.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */()) {
         f2 = ((sprvjja.spr_u2533__u00A7_/* $VF was: spr┳§ */() ? f1 : f) - 0.463F * spr_u2109__u232C__uFEFF__u2014_/* $VF was: spr℉⌬﻿— */(sprklja)) / 1.028F;
      }

      return f2;
   }

   public float spr_u3004__u2013_/* $VF was: spr〄– */() {
      return this.spr_u00AC_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getSize2D();
   }

   public boolean spr_u222E__u232D__uFEFF__u2014_/* $VF was: spr∮⌭﻿— */() {
      return this.spr_u201C_ == 0;
   }

   public AffineTransform spr_u2522__u232D__uFEFF__u2014_/* $VF was: spr┢⌭﻿— */() {
      if (this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */() == 0) {
         return null;
      }

      float f;
      if (sprpaia.spr_u2517__u222B__uFEFF__u2014_/* $VF was: spr┗∫﻿— */(f = this.spr_u21A0__u232D__uFEFF__u2014_/* $VF was: spr↠⌭﻿— */())) {
         f = 0.0F;
      }

      float f1 = f - this.spr_u201D__u232E__uFEFF__u2014_/* $VF was: spr”⌮﻿— */();
      if (f > 0.0F && f1 <= 0.0F) {
         return null;
      }

      sprteja sprteja;
      if (this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */() == 1) {
         f1 /= 2.0F;
         sprteja = this;
      } else {
         if (this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */() && this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */()) {
            return null;
         }

         sprteja = this;
      }

      return sprteja.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */()
         ? AffineTransform.getTranslateInstance(f1, 0.0)
         : AffineTransform.getTranslateInstance(0.0, f1);
   }

   public float spr_u2503__u232D__uFEFF__u2014_/* $VF was: spr┃⌭﻿— */(float f) {
      return spr_u2327__u232D__uFEFF__u2014_/* $VF was: spr⌧⌭﻿— */(this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */(), this.spr_u2023_, this.spr_u00AC_, f);
   }

   public int spr_u252D__u232D__uFEFF__u2014_/* $VF was: spr┭⌭﻿— */() {
      return this.spr_u2030_;
   }

   public static float spr_u2506__u232D__uFEFF__u2014_/* $VF was: spr┆⌭﻿— */(sprvjja sprvjja, char i, FontRenderContext fontrendercontext, sprklja sprklja, double d0) {
      double d1 = sprklja.spr_u2542__u233B__uFEFF__u2014_/* $VF was: spr╂⌻﻿— */(sprklja).getMaxCharBounds(fontrendercontext).getWidth();
      Font font = sprklja.spr_u2542__u233B__uFEFF__u2014_/* $VF was: spr╂⌻﻿— */(sprklja);
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = (char)i;
      double d2 = font.getStringBounds(achar, 0, 1, fontrendercontext).getWidth();
      double d3 = Math.log(sprklja.spr_u252F__u2013_/* $VF was: spr┯– */());
      double d4 = 0.19 - (d3 > 1.0 ? Math.pow(d3, 0.25) / 100.0 : 0.0);
      d3 = Math.log(d1);
      double d5 = 0.15 - (d3 > 1.0 ? Math.pow(d3, 0.25) / 100.0 : 0.0);
      d3 = 0.0536;
      double d6 = 0.0536 * 0.25;
      double d7 = d3 * 0.0;
      double d8 = d3 * 41.2;
      double d9 = d3 * 0.15;
      return (float)(d6 * d2 + d5 * d7 + d4 * d8 + d0 * d9);
   }

   public static float spr_u2109__u232C__uFEFF__u2014_/* $VF was: spr℉⌬﻿— */(sprklja sprklja) {
      return sprklja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getSize2D();
   }

   public boolean spr_u25A1__u232C__uFEFF__u2014_/* $VF was: spr□⌬﻿— */() {
      return this.spr_uFE3B_;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2022_;
   }

   public static float spr_u2327__u232D__uFEFF__u2014_/* $VF was: spr⌧⌭﻿— */(sprvjja sprvjja, FontRenderContext fontrendercontext, sprklja sprklja, double d0) {
      double d1 = 0.0;
      return (float)((sprvjja.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */() ? d0 : d0 * 1.028F + 0.463F * sprklja.spr_u252F__u2013_/* $VF was: spr┯– */()) - d0) / 2.0F;
   }

   public static float spr_u253C__u232D__uFEFF__u2014_/* $VF was: spr┼⌭﻿— */(sprvjja sprvjja, double d0, double d1) {
      if (sprvjja.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */()) {
         return 0.0F;
      }

      double d2 = d0;
      double d3 = Math.log(d0);
      return (float)(d2 * (0.19 - (d3 > 1.0 ? Math.pow(d3, 0.25) / 100.0 : 0.0)));
   }

   public sprteja(sprfrja sprfrja, String s, sprklja sprklja, FontRenderContext fontrendercontext, sprvjja sprvjja, float f, float f1, int i) {
      this(sprfrja, s, sprklja, sprklja != null ? sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */() : 0, fontrendercontext, sprvjja, f, f1, false, i);
   }

   public float spr_u2578__u232D__uFEFF__u2014_/* $VF was: spr╸⌭﻿— */(float f) {
      return spr_u253C__u232D__uFEFF__u2014_/* $VF was: spr┼⌭﻿— */(this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */(), this.spr_u3004__u2013_/* $VF was: spr〄– */(), f);
   }

   public int spr_u2440__u232D__uFEFF__u2014_/* $VF was: spr⑀⌭﻿— */(String s, int i, float f) {
      if (this.spr_u203C_ != null
         && !this.spr_u222E__u232D__uFEFF__u2014_/* $VF was: spr∮⌭﻿— */()
         && this.spr_uFEFF__u2014_ != null
         && this.spr_uFEFF__u2014_.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */()
         && !s.contains(sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012"))) {
         int j = s.length();
         Object object = null;

         int k;
         for (int l = k = i; l < s.length(); l = ++k) {
            if (s.charAt(k) == '\n') {
               return j = k + 1;
            }

            String s1 = s.substring(i, k + 1);
            if (this.spr_u203C_.spr_u250D__u2339__uFEFF__u2014_/* $VF was: spr┍⌹﻿— */(s1, this.spr_u00AC_, Integer.MAX_VALUE, this.spr_uFEFF__u2014_).spr_u215C__u2530_/* $VF was: spr⅜┰ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               > f) {
               j = k;
               if (k == i) {
                  return j + 1;
               }
               break;
            }
         }

         return j;
      } else {
         return this.spr_u00A9_.getLineBreakIndex(i, f);
      }
   }

   public sprteja(sprfrja sprfrja, String s, sprklja sprklja, int i, FontRenderContext fontrendercontext, sprvjja sprvjja, float f, float f1) {
      this(sprfrja, s, sprklja, i, fontrendercontext, sprvjja, f, f1, false, 0);
   }

   public AffineTransform spr_u203B__u2122_/* $VF was: spr※™ */() {
      return this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2533__u00A7_/* $VF was: spr┳§ */() ? spr_u2013_ : sprfqja.spr_u2031_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
   }

   public float spr_u2557__u232D__uFEFF__u2014_/* $VF was: spr╗⌭﻿— */(float f) {
      return this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */().spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */() ? f : f * 1.028F + 0.463F * this.spr_u3004__u2013_/* $VF was: spr〄– */();
   }

   public int spr_u2585__u232D__uFEFF__u2014_/* $VF was: spr▅⌭﻿— */() {
      return this.spr_u2020_;
   }

   public float spr_u2018__u232E__uFEFF__u2014_/* $VF was: spr‘⌮﻿— */(float f) {
      return this.spr_u2557__u232D__uFEFF__u2014_/* $VF was: spr╗⌭﻿— */(f);
   }

   public float spr_u25A1__u232D__uFEFF__u2014_/* $VF was: spr□⌭﻿— */() {
      float f = this.spr_uFEFF__u2014_.spr_u2533__u00A7_/* $VF was: spr┳§ */() ? this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      if (!this.spr_uFEFF__u2014_.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */()) {
         f = (
               (this.spr_uFEFF__u2014_.spr_u2533__u00A7_/* $VF was: spr┳§ */() ? this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : this.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                  - 0.463F * this.spr_u3004__u2013_/* $VF was: spr〄– */()
            )
            / 1.028F;
      }

      return f;
   }

   public sprteja(sprfrja sprfrja, String s, sprklja sprklja, int i, FontRenderContext fontrendercontext, sprvjja sprvjja, float f, float f1, boolean j) {
      this(sprfrja, s, sprklja, i, fontrendercontext, sprvjja, f, f1, (boolean)j, 0);
   }

   public sprvjja spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_uFEFF__u2014_;
   }

   public float spr_u21A0__u232D__uFEFF__u2014_/* $VF was: spr↠⌭﻿— */() {
      float f = this.spr_uFEFF__u2014_.spr_u2533__u00A7_/* $VF was: spr┳§ */() ? this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() : this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (!this.spr_uFEFF__u2014_.spr_u2155__u232C__uFEFF__u2014_/* $VF was: spr⅕⌬﻿— */()) {
         f = (this.spr_uFEFF__u2014_.spr_u2533__u00A7_/* $VF was: spr┳§ */() ? this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() : this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 1.08864F;
      }

      return f;
   }

   private com.spire.presentation.packages.sprwhja spr_u322C__u20DD__u232C__uFEFF__u2014_() {
      float recoveredValue0 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 < 0) {
         float recoveredValue3 = ((com.spire.presentation.packages.sprteja)(this)).spr_u222B__u00AC_();
         float recoveredValue4 = recoveredValue3;
         int recoveredValue5 = (recoveredValue3 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue3 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
         float recoveredValue46;
         joinrecoveredValue6: {
   if (recoveredValue5 == 0) {
            recoveredValue46 = (float)(recoveredValue4);
            break joinrecoveredValue6;
         } else {
            com.spire.presentation.packages.sprvjja recoveredValue8 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
            if (recoveredValue8 == null) {
               com.spire.presentation.packages.sprvjja recoveredValue9 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
               com.spire.presentation.packages.sprvjja recoveredValue16;
               joinrecoveredValue10: {
         if (recoveredValue9 != null) {
                  com.spire.presentation.packages.sprvjja recoveredValue11 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
                  recoveredValue16 = (com.spire.presentation.packages.sprvjja)(recoveredValue11);
                  break joinrecoveredValue10;
               } else {
                  com.spire.presentation.packages.sprvjja recoveredValue14 = new com.spire.presentation.packages.sprvjja();
                  recoveredValue16 = (com.spire.presentation.packages.sprvjja)(recoveredValue14);
                  break joinrecoveredValue10;
               }
               }
               com.spire.presentation.packages.sprklja recoveredValue17 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00AC_;
               float recoveredValue18 = ((com.spire.presentation.packages.sprklja)(recoveredValue17)).spr_u252F__u2013_();
               double recoveredValue19 = (double)(recoveredValue18);
               float recoveredValue20 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
               double recoveredValue21 = (double)(recoveredValue20);
               float recoveredValue22 = com.spire.presentation.packages.sprteja.spr_u253C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprvjja)(recoveredValue16), (double)(recoveredValue19), (double)(recoveredValue21));
               float recoveredValue23 = (recoveredValue4 - recoveredValue22);
               float recoveredValue24 = recoveredValue23;
               recoveredValue46 = (float)(recoveredValue24);
               break joinrecoveredValue6;
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue26 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
               boolean recoveredValue27 = ((com.spire.presentation.packages.sprvjja)(recoveredValue26)).spr_u2533__u00A7_();
               if ((recoveredValue27 ? 1 : 0) != 0) {
                  recoveredValue46 = (float)(recoveredValue4);
                  break joinrecoveredValue6;
               } else {
                  com.spire.presentation.packages.sprvjja recoveredValue29 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
                  com.spire.presentation.packages.sprvjja recoveredValue36;
                  joinrecoveredValue30: {
            if (recoveredValue29 != null) {
                     com.spire.presentation.packages.sprvjja recoveredValue31 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
                     recoveredValue36 = (com.spire.presentation.packages.sprvjja)(recoveredValue31);
                     break joinrecoveredValue30;
                  } else {
                     com.spire.presentation.packages.sprvjja recoveredValue34 = new com.spire.presentation.packages.sprvjja();
                     recoveredValue36 = (com.spire.presentation.packages.sprvjja)(recoveredValue34);
                     break joinrecoveredValue30;
                  }
                  }
                  com.spire.presentation.packages.sprklja recoveredValue37 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00AC_;
                  float recoveredValue38 = ((com.spire.presentation.packages.sprklja)(recoveredValue37)).spr_u252F__u2013_();
                  double recoveredValue39 = (double)(recoveredValue38);
                  float recoveredValue40 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
                  double recoveredValue41 = (double)(recoveredValue40);
                  float recoveredValue42 = com.spire.presentation.packages.sprteja.spr_u253C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprvjja)(recoveredValue36), (double)(recoveredValue39), (double)(recoveredValue41));
                  float recoveredValue43 = (recoveredValue4 - recoveredValue42);
                  float recoveredValue44 = recoveredValue43;
                  recoveredValue46 = (float)(recoveredValue44);
                  break joinrecoveredValue6;
               }
            }
         }
         }
         int recoveredValue47 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
         int recoveredValue48 = recoveredValue47;
         com.spire.presentation.packages.sprvjja recoveredValue49 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
         int recoveredValue153;
         float recoveredValue154;
         int recoveredValue155;
         joinrecoveredValue50: {
   if (recoveredValue49 == null) {
            float recoveredValue51 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
            int recoveredValue52 = (recoveredValue51 > 0.0F ? 1 : recoveredValue51 == 0.0F ? 0 : -1);
            float recoveredValue58;
            joinrecoveredValue53: {
      if (recoveredValue52 == 0) {
               recoveredValue58 = (float)(2147483648.0F);
               break joinrecoveredValue53;
            } else {
               int recoveredValue55 = (recoveredValue46 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue46 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
               if (recoveredValue55 != 0) {
                  recoveredValue58 = (float)(recoveredValue46);
                  break joinrecoveredValue53;
               } else {
                  recoveredValue58 = (float)(2147483648.0F);
                  break joinrecoveredValue53;
               }
            }
            }
            float recoveredValue59 = recoveredValue58;
            int recoveredValue81;
            int recoveredValue82;
            tryExitrecoveredValue60: {
      tryExitrecoveredValue61: {
      try {
               int recoveredValue62 = com.spire.presentation.packages.sprteja.spr_u2026_;
               float recoveredValue63 = (float)(recoveredValue62);
               int recoveredValue64 = (recoveredValue59 > recoveredValue63 ? 1 : recoveredValue59 == recoveredValue63 ? 0 : -1);
               if (recoveredValue64 < 0) {
                  java.lang.String recoveredValue65 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                  int recoveredValue66 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                  int recoveredValue67 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u232D__uFEFF__u2014_((java.lang.String)(recoveredValue65), (int)(recoveredValue66), (float)(recoveredValue59));
                  int recoveredValue68 = recoveredValue67;
                  recoveredValue81 = (int)(recoveredValue68);
                  break tryExitrecoveredValue60;
               } else {
                  java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                  java.lang.String recoveredValue71 = "\n";
                  int recoveredValue72 = ((java.lang.String)(recoveredValue70)).indexOf((java.lang.String)(recoveredValue71));
                  int recoveredValue73 = recoveredValue72;
                  if (recoveredValue72 < 0) {
                     recoveredValue82 = (int)(recoveredValue48);
                     break tryExitrecoveredValue61;
                  } else {
                     int recoveredValue75 = recoveredValue73;
                     recoveredValue82 = (int)(recoveredValue75);
                     break tryExitrecoveredValue61;
                  }
               }
            } catch (java.lang.ArrayIndexOutOfBoundsException recoveredValue77) {
               int recoveredValue78 = this.spr_u233B__u232D__uFEFF__u2014_((float)(recoveredValue59));
               int recoveredValue79 = recoveredValue78;
               recoveredValue82 = (int)(recoveredValue79);
               break tryExitrecoveredValue61;
            }
            }
            recoveredValue153 = (int)(recoveredValue82);
   recoveredValue154 = (float)(recoveredValue59);
   recoveredValue155 = (int)(recoveredValue82);
            break joinrecoveredValue50;
      
            }
            recoveredValue153 = (int)(recoveredValue81);
   recoveredValue154 = (float)(recoveredValue59);
   recoveredValue155 = (int)(recoveredValue81);
            break joinrecoveredValue50;
         } else {
            com.spire.presentation.packages.sprvjja recoveredValue85 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
            boolean recoveredValue86 = ((com.spire.presentation.packages.sprvjja)(recoveredValue85)).spr_u2533__u00A7_();
            if ((recoveredValue86 ? 1 : 0) != 0) {
               float recoveredValue87 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
               int recoveredValue88 = (recoveredValue87 > 0.0F ? 1 : recoveredValue87 == 0.0F ? 0 : -1);
               float recoveredValue95;
               joinrecoveredValue89: {
         if (recoveredValue88 == 0) {
                  recoveredValue95 = (float)(2147483648.0F);
                  break joinrecoveredValue89;
               } else {
                  int recoveredValue91 = (recoveredValue46 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue46 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
                  if (recoveredValue91 != 0) {
                     float recoveredValue92 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2525__uFEFF__u2014_();
                     recoveredValue95 = (float)(recoveredValue92);
                     break joinrecoveredValue89;
                  } else {
                     recoveredValue95 = (float)(2147483648.0F);
                     break joinrecoveredValue89;
                  }
               }
               }
               float recoveredValue96 = recoveredValue95;
               int recoveredValue116;
               int recoveredValue117;
               tryExitrecoveredValue97: {
         try {
                  int recoveredValue98 = com.spire.presentation.packages.sprteja.spr_u2026_;
                  float recoveredValue99 = (float)(recoveredValue98);
                  int recoveredValue100 = (recoveredValue96 > recoveredValue99 ? 1 : recoveredValue96 == recoveredValue99 ? 0 : -1);
                  int recoveredValue109;
                  joinrecoveredValue101: {
            if (recoveredValue100 < 0) {
                     int recoveredValue102 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue103 = ((com.spire.presentation.packages.sprteja)(this)).spr_u203B__u232E__uFEFF__u2014_((int)(recoveredValue102), (float)(recoveredValue96));
                     recoveredValue109 = (int)(recoveredValue103);
                     break joinrecoveredValue101;
                  } else {
                     java.awt.font.TextMeasurer recoveredValue105 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00A9_;
                     int recoveredValue106 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue107 = ((java.awt.font.TextMeasurer)(recoveredValue105)).getLineBreakIndex((int)(recoveredValue106), (float)(recoveredValue96));
                     recoveredValue109 = (int)(recoveredValue107);
                     break joinrecoveredValue101;
                  }
                  }
                  int recoveredValue110 = recoveredValue109;
                  recoveredValue116 = (int)(recoveredValue110);
         recoveredValue117 = (int)(recoveredValue110);
                  break tryExitrecoveredValue97;
               } catch (java.lang.ArrayIndexOutOfBoundsException recoveredValue112) {
                  int recoveredValue113 = this.spr_u233B__u232D__uFEFF__u2014_((float)(recoveredValue96));
                  int recoveredValue114 = recoveredValue113;
                  recoveredValue116 = (int)(recoveredValue114);
         recoveredValue117 = (int)(recoveredValue114);
                  break tryExitrecoveredValue97;
               }
               }
               recoveredValue153 = (int)(recoveredValue116);
   recoveredValue154 = (float)(recoveredValue96);
   recoveredValue155 = (int)(recoveredValue117);
               break joinrecoveredValue50;
            } else {
               float recoveredValue119 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
               int recoveredValue120 = (recoveredValue119 > 0.0F ? 1 : recoveredValue119 == 0.0F ? 0 : -1);
               float recoveredValue126;
               joinrecoveredValue121: {
         if (recoveredValue120 == 0) {
                  recoveredValue126 = (float)(2147483648.0F);
                  break joinrecoveredValue121;
               } else {
                  int recoveredValue123 = (recoveredValue46 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue46 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
                  if (recoveredValue123 != 0) {
                     recoveredValue126 = (float)(recoveredValue46);
                     break joinrecoveredValue121;
                  } else {
                     recoveredValue126 = (float)(2147483648.0F);
                     break joinrecoveredValue121;
                  }
               }
               }
               float recoveredValue127 = recoveredValue126;
               int recoveredValue149;
               int recoveredValue150;
               tryExitrecoveredValue128: {
         tryExitrecoveredValue129: {
         try {
                  int recoveredValue130 = com.spire.presentation.packages.sprteja.spr_u2026_;
                  float recoveredValue131 = (float)(recoveredValue130);
                  int recoveredValue132 = (recoveredValue127 > recoveredValue131 ? 1 : recoveredValue127 == recoveredValue131 ? 0 : -1);
                  if (recoveredValue132 < 0) {
                     java.lang.String recoveredValue133 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                     int recoveredValue134 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue135 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u232D__uFEFF__u2014_((java.lang.String)(recoveredValue133), (int)(recoveredValue134), (float)(recoveredValue127));
                     int recoveredValue136 = recoveredValue135;
                     recoveredValue149 = (int)(recoveredValue136);
                     break tryExitrecoveredValue128;
                  } else {
                     java.lang.String recoveredValue138 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                     java.lang.String recoveredValue139 = "\n";
                     int recoveredValue140 = ((java.lang.String)(recoveredValue138)).indexOf((java.lang.String)(recoveredValue139));
                     int recoveredValue141 = recoveredValue140;
                     if (recoveredValue140 < 0) {
                        recoveredValue150 = (int)(recoveredValue48);
                        break tryExitrecoveredValue129;
                     } else {
                        int recoveredValue143 = recoveredValue141;
                        recoveredValue150 = (int)(recoveredValue143);
                        break tryExitrecoveredValue129;
                     }
                  }
               } catch (java.lang.ArrayIndexOutOfBoundsException recoveredValue145) {
                  int recoveredValue146 = this.spr_u233B__u232D__uFEFF__u2014_((float)(recoveredValue127));
                  int recoveredValue147 = recoveredValue146;
                  recoveredValue150 = (int)(recoveredValue147);
                  break tryExitrecoveredValue129;
               }
               }
               recoveredValue153 = (int)(recoveredValue150);
   recoveredValue154 = (float)(recoveredValue127);
   recoveredValue155 = (int)(recoveredValue150);
               break joinrecoveredValue50;
         
               }
               recoveredValue153 = (int)(recoveredValue149);
   recoveredValue154 = (float)(recoveredValue127);
   recoveredValue155 = (int)(recoveredValue149);
               break joinrecoveredValue50;
            }
         }
         }
         int recoveredValue156 = recoveredValue155;
         int recoveredValue157 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
         if (recoveredValue156 >= recoveredValue157) {
            java.lang.Object recoveredValue158 = null;
            java.lang.Object recoveredValue159 = null;
            java.awt.font.TextLayout recoveredValue183;
            java.awt.font.TextLayout recoveredValue184;
            java.awt.font.TextLayout recoveredValue185;
            tryExitrecoveredValue160: {
      tryExitrecoveredValue161: {
      try {
               int recoveredValue162 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               if (!(recoveredValue162 < recoveredValue153)) {
                  return (com.spire.presentation.packages.sprwhja)(null);
               }
               java.awt.font.TextMeasurer recoveredValue163 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00A9_;
               int recoveredValue164 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               java.awt.font.TextLayout recoveredValue165 = ((java.awt.font.TextMeasurer)(recoveredValue163)).getLayout((int)(recoveredValue164), (int)(recoveredValue153));
               java.awt.font.TextLayout recoveredValue166 = recoveredValue165;
               boolean recoveredValue167 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
               if ((recoveredValue167 ? 1 : 0) == 0) {
                  recoveredValue185 = (java.awt.font.TextLayout)(recoveredValue166);
                  break tryExitrecoveredValue161;
               } else {
                  java.awt.font.TextMeasurer recoveredValue169 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C_;
                  int recoveredValue170 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                  java.lang.String recoveredValue171 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                  int recoveredValue172 = ((java.lang.String)(recoveredValue171)).length();
                  int recoveredValue177;
                  joinrecoveredValue173: {
            if (recoveredValue153 != recoveredValue172) {
                     recoveredValue177 = (int)(recoveredValue153);
                     break joinrecoveredValue173;
                  } else {
                     int recoveredValue175 = (recoveredValue153 - 1);
                     recoveredValue177 = (int)(recoveredValue175);
                     break joinrecoveredValue173;
                  }
                  }
                  java.awt.font.TextLayout recoveredValue178 = ((java.awt.font.TextMeasurer)(recoveredValue169)).getLayout((int)(recoveredValue170), (int)(recoveredValue177));
                  java.awt.font.TextLayout recoveredValue179 = recoveredValue178;
                  recoveredValue183 = (java.awt.font.TextLayout)(recoveredValue166);
      recoveredValue184 = (java.awt.font.TextLayout)(recoveredValue179);
                  break tryExitrecoveredValue160;
               }
            } catch (java.lang.NullPointerException recoveredValue181) {
               return (com.spire.presentation.packages.sprwhja)(null);
            } catch (java.lang.IllegalArgumentException recoveredValue182) {
               return (com.spire.presentation.packages.sprwhja)(null);
            }
            }
            com.spire.presentation.packages.sprwhja recoveredValue188 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue185), (java.awt.font.TextLayout)((java.awt.font.TextLayout)(recoveredValue159)), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue189 = recoveredValue188;
            boolean recoveredValue190 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue200;
            joinrecoveredValue191: {
      if ((recoveredValue190 ? 1 : 0) == 0) {
               float recoveredValue192 = ((com.spire.presentation.packages.sprwhja)(recoveredValue189)).spr_u252F__u00AC_();
               float recoveredValue193 = ((com.spire.presentation.packages.sprwhja)(recoveredValue189)).spr_u258F__u00AC_();
               float recoveredValue194 = (recoveredValue192 + recoveredValue193);
               recoveredValue200 = (float)(recoveredValue194);
               break joinrecoveredValue191;
            } else {
               float recoveredValue196 = ((java.awt.font.TextLayout)(recoveredValue159)).getAscent();
               float recoveredValue197 = ((java.awt.font.TextLayout)(recoveredValue159)).getDescent();
               float recoveredValue198 = (recoveredValue196 + recoveredValue197);
               recoveredValue200 = (float)(recoveredValue198);
               break joinrecoveredValue191;
            }
            }
            float recoveredValue201 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue200));
            float recoveredValue202 = recoveredValue201;
            com.spire.presentation.packages.sprvjja recoveredValue203 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue204 = ((com.spire.presentation.packages.sprvjja)(recoveredValue203)).spr_u25A6__u2514_();
            if ((recoveredValue204 ? 1 : 0) == 0) {
               float recoveredValue205 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue206 = (recoveredValue205 + recoveredValue202);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue206;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
               com.spire.presentation.packages.sprteja recoveredValue208 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue207: {
         looprecoveredValue209: while (true) {
                  int recoveredValue210 = ((com.spire.presentation.packages.sprteja)(recoveredValue208)).spr_u2019_;
                  int recoveredValue211 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue210 >= recoveredValue211) {
                     
                     break loopExitrecoveredValue207;
                  } else {
                     java.lang.String recoveredValue213 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue214 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue215 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue216 = (recoveredValue214 + recoveredValue215);
                     boolean recoveredValue217 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue213), (int)(recoveredValue216));
                     if ((recoveredValue217 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue207;
                     } else {
                        int recoveredValue219 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue220 = (recoveredValue219 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue220;
                        com.spire.presentation.packages.sprteja recoveredValue221 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue208 = recoveredValue221;
                        continue looprecoveredValue209;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue189);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue222 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue223 = ((com.spire.presentation.packages.sprvjja)(recoveredValue222)).spr_u2508__u2514_();
               if ((recoveredValue223 ? 1 : 0) == 0) {
                  float recoveredValue224 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue225 = (recoveredValue224 + recoveredValue202);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue225;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
                  com.spire.presentation.packages.sprteja recoveredValue227 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue226: {
            looprecoveredValue228: while (true) {
                     int recoveredValue229 = ((com.spire.presentation.packages.sprteja)(recoveredValue227)).spr_u2019_;
                     int recoveredValue230 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue229 >= recoveredValue230) {
                        
                        break loopExitrecoveredValue226;
                     } else {
                        java.lang.String recoveredValue232 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue233 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue234 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue235 = (recoveredValue233 + recoveredValue234);
                        boolean recoveredValue236 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue232), (int)(recoveredValue235));
                        if ((recoveredValue236 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue226;
                        } else {
                           int recoveredValue238 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue239 = (recoveredValue238 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue239;
                           com.spire.presentation.packages.sprteja recoveredValue240 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue227 = recoveredValue240;
                           continue looprecoveredValue228;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue189);
               } else {
                  float recoveredValue241 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue242 = (recoveredValue241 + recoveredValue202);
                  float recoveredValue243 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue244 = (recoveredValue242 > recoveredValue243 ? 1 : recoveredValue242 == recoveredValue243 ? 0 : -1);
                  if (recoveredValue244 <= 0) {
                     float recoveredValue245 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue246 = (recoveredValue245 + recoveredValue202);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue246;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
                     com.spire.presentation.packages.sprteja recoveredValue248 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue247: {
               looprecoveredValue249: while (true) {
                        int recoveredValue250 = ((com.spire.presentation.packages.sprteja)(recoveredValue248)).spr_u2019_;
                        int recoveredValue251 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue250 >= recoveredValue251) {
                           
                           break loopExitrecoveredValue247;
                        } else {
                           java.lang.String recoveredValue253 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue254 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue255 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue256 = (recoveredValue254 + recoveredValue255);
                           boolean recoveredValue257 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue253), (int)(recoveredValue256));
                           if ((recoveredValue257 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue247;
                           } else {
                              int recoveredValue259 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue260 = (recoveredValue259 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue260;
                              com.spire.presentation.packages.sprteja recoveredValue261 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue248 = recoveredValue261;
                              continue looprecoveredValue249;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue189);
                  } else {
                     float recoveredValue262 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue263 = (recoveredValue262 > 0.0F ? 1 : recoveredValue262 == 0.0F ? 0 : -1);
                     if (!(recoveredValue263 <= 0)) {
                        int recoveredValue264 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue265 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue266 = (recoveredValue264 + recoveredValue265);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue266;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue267 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue268 = (recoveredValue267 + recoveredValue202);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue268;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
                     com.spire.presentation.packages.sprteja recoveredValue270 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue269: {
               looprecoveredValue271: while (true) {
                        int recoveredValue272 = ((com.spire.presentation.packages.sprteja)(recoveredValue270)).spr_u2019_;
                        int recoveredValue273 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue272 >= recoveredValue273) {
                           
                           break loopExitrecoveredValue269;
                        } else {
                           java.lang.String recoveredValue275 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue276 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue277 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue278 = (recoveredValue276 + recoveredValue277);
                           boolean recoveredValue279 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue275), (int)(recoveredValue278));
                           if ((recoveredValue279 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue269;
                           } else {
                              int recoveredValue281 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue282 = (recoveredValue281 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue282;
                              com.spire.presentation.packages.sprteja recoveredValue283 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue270 = recoveredValue283;
                              continue looprecoveredValue271;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue189);
                  }
               }
            }
      
            }
            com.spire.presentation.packages.sprwhja recoveredValue286 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue183), (java.awt.font.TextLayout)(recoveredValue184), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue287 = recoveredValue286;
            boolean recoveredValue288 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue298;
            joinrecoveredValue289: {
      if ((recoveredValue288 ? 1 : 0) == 0) {
               float recoveredValue290 = ((com.spire.presentation.packages.sprwhja)(recoveredValue287)).spr_u252F__u00AC_();
               float recoveredValue291 = ((com.spire.presentation.packages.sprwhja)(recoveredValue287)).spr_u258F__u00AC_();
               float recoveredValue292 = (recoveredValue290 + recoveredValue291);
               recoveredValue298 = (float)(recoveredValue292);
               break joinrecoveredValue289;
            } else {
               float recoveredValue294 = ((java.awt.font.TextLayout)(recoveredValue184)).getAscent();
               float recoveredValue295 = ((java.awt.font.TextLayout)(recoveredValue184)).getDescent();
               float recoveredValue296 = (recoveredValue294 + recoveredValue295);
               recoveredValue298 = (float)(recoveredValue296);
               break joinrecoveredValue289;
            }
            }
            float recoveredValue299 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue298));
            float recoveredValue300 = recoveredValue299;
            com.spire.presentation.packages.sprvjja recoveredValue301 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue302 = ((com.spire.presentation.packages.sprvjja)(recoveredValue301)).spr_u25A6__u2514_();
            if ((recoveredValue302 ? 1 : 0) == 0) {
               float recoveredValue303 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue304 = (recoveredValue303 + recoveredValue300);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue304;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
               com.spire.presentation.packages.sprteja recoveredValue306 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue305: {
         looprecoveredValue307: while (true) {
                  int recoveredValue308 = ((com.spire.presentation.packages.sprteja)(recoveredValue306)).spr_u2019_;
                  int recoveredValue309 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue308 >= recoveredValue309) {
                     
                     break loopExitrecoveredValue305;
                  } else {
                     java.lang.String recoveredValue311 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue312 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue313 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue314 = (recoveredValue312 + recoveredValue313);
                     boolean recoveredValue315 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue311), (int)(recoveredValue314));
                     if ((recoveredValue315 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue305;
                     } else {
                        int recoveredValue317 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue318 = (recoveredValue317 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue318;
                        com.spire.presentation.packages.sprteja recoveredValue319 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue306 = recoveredValue319;
                        continue looprecoveredValue307;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue287);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue320 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue321 = ((com.spire.presentation.packages.sprvjja)(recoveredValue320)).spr_u2508__u2514_();
               if ((recoveredValue321 ? 1 : 0) == 0) {
                  float recoveredValue322 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue323 = (recoveredValue322 + recoveredValue300);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue323;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
                  com.spire.presentation.packages.sprteja recoveredValue325 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue324: {
            looprecoveredValue326: while (true) {
                     int recoveredValue327 = ((com.spire.presentation.packages.sprteja)(recoveredValue325)).spr_u2019_;
                     int recoveredValue328 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue327 >= recoveredValue328) {
                        
                        break loopExitrecoveredValue324;
                     } else {
                        java.lang.String recoveredValue330 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue331 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue332 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue333 = (recoveredValue331 + recoveredValue332);
                        boolean recoveredValue334 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue330), (int)(recoveredValue333));
                        if ((recoveredValue334 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue324;
                        } else {
                           int recoveredValue336 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue337 = (recoveredValue336 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue337;
                           com.spire.presentation.packages.sprteja recoveredValue338 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue325 = recoveredValue338;
                           continue looprecoveredValue326;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue287);
               } else {
                  float recoveredValue339 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue340 = (recoveredValue339 + recoveredValue300);
                  float recoveredValue341 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue342 = (recoveredValue340 > recoveredValue341 ? 1 : recoveredValue340 == recoveredValue341 ? 0 : -1);
                  if (recoveredValue342 <= 0) {
                     float recoveredValue343 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue344 = (recoveredValue343 + recoveredValue300);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue344;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
                     com.spire.presentation.packages.sprteja recoveredValue346 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue345: {
               looprecoveredValue347: while (true) {
                        int recoveredValue348 = ((com.spire.presentation.packages.sprteja)(recoveredValue346)).spr_u2019_;
                        int recoveredValue349 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue348 >= recoveredValue349) {
                           
                           break loopExitrecoveredValue345;
                        } else {
                           java.lang.String recoveredValue351 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue352 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue353 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue354 = (recoveredValue352 + recoveredValue353);
                           boolean recoveredValue355 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue351), (int)(recoveredValue354));
                           if ((recoveredValue355 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue345;
                           } else {
                              int recoveredValue357 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue358 = (recoveredValue357 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue358;
                              com.spire.presentation.packages.sprteja recoveredValue359 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue346 = recoveredValue359;
                              continue looprecoveredValue347;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue287);
                  } else {
                     float recoveredValue360 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue361 = (recoveredValue360 > 0.0F ? 1 : recoveredValue360 == 0.0F ? 0 : -1);
                     if (!(recoveredValue361 <= 0)) {
                        int recoveredValue362 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue363 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue364 = (recoveredValue362 + recoveredValue363);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue364;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue365 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue366 = (recoveredValue365 + recoveredValue300);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue366;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue153;
                     com.spire.presentation.packages.sprteja recoveredValue368 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue367: {
               looprecoveredValue369: while (true) {
                        int recoveredValue370 = ((com.spire.presentation.packages.sprteja)(recoveredValue368)).spr_u2019_;
                        int recoveredValue371 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue370 >= recoveredValue371) {
                           
                           break loopExitrecoveredValue367;
                        } else {
                           java.lang.String recoveredValue373 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue374 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue375 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue376 = (recoveredValue374 + recoveredValue375);
                           boolean recoveredValue377 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue373), (int)(recoveredValue376));
                           if ((recoveredValue377 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue367;
                           } else {
                              int recoveredValue379 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue380 = (recoveredValue379 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue380;
                              com.spire.presentation.packages.sprteja recoveredValue381 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue368 = recoveredValue381;
                              continue looprecoveredValue369;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue287);
                  }
               }
            }
         } else {
            int recoveredValue383 = (int)(recoveredValue156);
            int recoveredValue384 = (int)(recoveredValue156);
            int recoveredValue410;
            loopExitrecoveredValue382: {
      looprecoveredValue385: while (true) {
               int recoveredValue386 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               if (recoveredValue384 < recoveredValue386) {
                  recoveredValue410 = (int)(recoveredValue383);
                  break loopExitrecoveredValue382;
               } else {
                  java.lang.String recoveredValue388 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                  int recoveredValue389 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                  int recoveredValue390 = (recoveredValue389 + recoveredValue383);
                  boolean recoveredValue391 = com.spire.presentation.packages.sprmbka.spr_u25A1__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue388), (int)(recoveredValue390));
                  if ((recoveredValue391 ? 1 : 0) != 0) {
                     int recoveredValue392 = recoveredValue383 + (-1);
                     int recoveredValue393 = (int)(recoveredValue392);
                     int recoveredValue394 = (int)(recoveredValue392);
                     recoveredValue383 = recoveredValue393;
                     recoveredValue384 = recoveredValue394;
                     continue looprecoveredValue385;
                  } else {
                     java.lang.String recoveredValue395 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue396 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue397 = (recoveredValue396 + recoveredValue383);
                     boolean recoveredValue398 = com.spire.presentation.packages.sprmbka.spr_u25CF__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue395), (int)(recoveredValue397));
                     if ((recoveredValue398 ? 1 : 0) != 0) {
                        int recoveredValue399 = recoveredValue383 + (-1);
                        int recoveredValue400 = (int)(recoveredValue399);
                        int recoveredValue401 = (int)(recoveredValue399);
                        recoveredValue383 = recoveredValue400;
                        recoveredValue384 = recoveredValue401;
                        continue looprecoveredValue385;
                     } else {
                        java.lang.String recoveredValue402 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue403 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue404 = (recoveredValue403 + recoveredValue383);
                        boolean recoveredValue405 = com.spire.presentation.packages.sprmbka.spr_u2557__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue402), (int)(recoveredValue404));
                        if ((recoveredValue405 ? 1 : 0) == 0) {
                           recoveredValue410 = (int)(recoveredValue383);
                           break loopExitrecoveredValue382;
                        } else {
                           int recoveredValue407 = recoveredValue383 + (-1);
                           int recoveredValue408 = (int)(recoveredValue407);
                           int recoveredValue409 = (int)(recoveredValue407);
                           recoveredValue383 = recoveredValue408;
                           recoveredValue384 = recoveredValue409;
                           continue looprecoveredValue385;
                        }
                     }
                  }
               }
            }
            }
            int recoveredValue411 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
            int recoveredValue425;
            joinrecoveredValue412: {
      if (recoveredValue410 <= recoveredValue411) {
               recoveredValue425 = (int)(recoveredValue153);
               break joinrecoveredValue412;
            } else {
               java.lang.String recoveredValue414 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
               int recoveredValue415 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
               int recoveredValue416 = (recoveredValue415 + recoveredValue410);
               char recoveredValue417 = ((java.lang.String)(recoveredValue414)).charAt((int)(recoveredValue416));
               int recoveredValue421;
               joinrecoveredValue418: {
         if (recoveredValue417 != 32) {
                  recoveredValue421 = (int)(0);
                  break joinrecoveredValue418;
               } else {
                  recoveredValue421 = (int)(1);
                  break joinrecoveredValue418;
               }
               }
               int recoveredValue422 = (recoveredValue410 + recoveredValue421);
               int recoveredValue423 = recoveredValue422;
               recoveredValue425 = (int)(recoveredValue423);
               break joinrecoveredValue412;
            }
            }
            java.lang.Object recoveredValue426 = null;
            java.lang.Object recoveredValue427 = null;
            java.awt.font.TextLayout recoveredValue451;
            java.awt.font.TextLayout recoveredValue452;
            java.awt.font.TextLayout recoveredValue453;
            tryExitrecoveredValue428: {
      tryExitrecoveredValue429: {
      try {
               int recoveredValue430 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               if (!(recoveredValue430 < recoveredValue425)) {
                  return (com.spire.presentation.packages.sprwhja)(null);
               }
               java.awt.font.TextMeasurer recoveredValue431 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00A9_;
               int recoveredValue432 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               java.awt.font.TextLayout recoveredValue433 = ((java.awt.font.TextMeasurer)(recoveredValue431)).getLayout((int)(recoveredValue432), (int)(recoveredValue425));
               java.awt.font.TextLayout recoveredValue434 = recoveredValue433;
               boolean recoveredValue435 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
               if ((recoveredValue435 ? 1 : 0) == 0) {
                  recoveredValue453 = (java.awt.font.TextLayout)(recoveredValue434);
                  break tryExitrecoveredValue429;
               } else {
                  java.awt.font.TextMeasurer recoveredValue437 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C_;
                  int recoveredValue438 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                  java.lang.String recoveredValue439 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                  int recoveredValue440 = ((java.lang.String)(recoveredValue439)).length();
                  int recoveredValue445;
                  joinrecoveredValue441: {
            if (recoveredValue425 != recoveredValue440) {
                     recoveredValue445 = (int)(recoveredValue425);
                     break joinrecoveredValue441;
                  } else {
                     int recoveredValue443 = (recoveredValue425 - 1);
                     recoveredValue445 = (int)(recoveredValue443);
                     break joinrecoveredValue441;
                  }
                  }
                  java.awt.font.TextLayout recoveredValue446 = ((java.awt.font.TextMeasurer)(recoveredValue437)).getLayout((int)(recoveredValue438), (int)(recoveredValue445));
                  java.awt.font.TextLayout recoveredValue447 = recoveredValue446;
                  recoveredValue451 = (java.awt.font.TextLayout)(recoveredValue434);
      recoveredValue452 = (java.awt.font.TextLayout)(recoveredValue447);
                  break tryExitrecoveredValue428;
               }
            } catch (java.lang.NullPointerException recoveredValue449) {
               return (com.spire.presentation.packages.sprwhja)(null);
            } catch (java.lang.IllegalArgumentException recoveredValue450) {
               return (com.spire.presentation.packages.sprwhja)(null);
            }
            }
            com.spire.presentation.packages.sprwhja recoveredValue456 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue453), (java.awt.font.TextLayout)((java.awt.font.TextLayout)(recoveredValue427)), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue457 = recoveredValue456;
            boolean recoveredValue458 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue468;
            joinrecoveredValue459: {
      if ((recoveredValue458 ? 1 : 0) == 0) {
               float recoveredValue460 = ((com.spire.presentation.packages.sprwhja)(recoveredValue457)).spr_u252F__u00AC_();
               float recoveredValue461 = ((com.spire.presentation.packages.sprwhja)(recoveredValue457)).spr_u258F__u00AC_();
               float recoveredValue462 = (recoveredValue460 + recoveredValue461);
               recoveredValue468 = (float)(recoveredValue462);
               break joinrecoveredValue459;
            } else {
               float recoveredValue464 = ((java.awt.font.TextLayout)(recoveredValue427)).getAscent();
               float recoveredValue465 = ((java.awt.font.TextLayout)(recoveredValue427)).getDescent();
               float recoveredValue466 = (recoveredValue464 + recoveredValue465);
               recoveredValue468 = (float)(recoveredValue466);
               break joinrecoveredValue459;
            }
            }
            float recoveredValue469 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue468));
            float recoveredValue470 = recoveredValue469;
            com.spire.presentation.packages.sprvjja recoveredValue471 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue472 = ((com.spire.presentation.packages.sprvjja)(recoveredValue471)).spr_u25A6__u2514_();
            if ((recoveredValue472 ? 1 : 0) == 0) {
               float recoveredValue473 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue474 = (recoveredValue473 + recoveredValue470);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue474;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
               com.spire.presentation.packages.sprteja recoveredValue476 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue475: {
         looprecoveredValue477: while (true) {
                  int recoveredValue478 = ((com.spire.presentation.packages.sprteja)(recoveredValue476)).spr_u2019_;
                  int recoveredValue479 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue478 >= recoveredValue479) {
                     
                     break loopExitrecoveredValue475;
                  } else {
                     java.lang.String recoveredValue481 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue482 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue483 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue484 = (recoveredValue482 + recoveredValue483);
                     boolean recoveredValue485 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue481), (int)(recoveredValue484));
                     if ((recoveredValue485 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue475;
                     } else {
                        int recoveredValue487 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue488 = (recoveredValue487 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue488;
                        com.spire.presentation.packages.sprteja recoveredValue489 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue476 = recoveredValue489;
                        continue looprecoveredValue477;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue457);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue490 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue491 = ((com.spire.presentation.packages.sprvjja)(recoveredValue490)).spr_u2508__u2514_();
               if ((recoveredValue491 ? 1 : 0) == 0) {
                  float recoveredValue492 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue493 = (recoveredValue492 + recoveredValue470);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue493;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
                  com.spire.presentation.packages.sprteja recoveredValue495 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue494: {
            looprecoveredValue496: while (true) {
                     int recoveredValue497 = ((com.spire.presentation.packages.sprteja)(recoveredValue495)).spr_u2019_;
                     int recoveredValue498 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue497 >= recoveredValue498) {
                        
                        break loopExitrecoveredValue494;
                     } else {
                        java.lang.String recoveredValue500 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue501 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue502 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue503 = (recoveredValue501 + recoveredValue502);
                        boolean recoveredValue504 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue500), (int)(recoveredValue503));
                        if ((recoveredValue504 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue494;
                        } else {
                           int recoveredValue506 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue507 = (recoveredValue506 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue507;
                           com.spire.presentation.packages.sprteja recoveredValue508 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue495 = recoveredValue508;
                           continue looprecoveredValue496;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue457);
               } else {
                  float recoveredValue509 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue510 = (recoveredValue509 + recoveredValue470);
                  float recoveredValue511 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue512 = (recoveredValue510 > recoveredValue511 ? 1 : recoveredValue510 == recoveredValue511 ? 0 : -1);
                  if (recoveredValue512 <= 0) {
                     float recoveredValue513 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue514 = (recoveredValue513 + recoveredValue470);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue514;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
                     com.spire.presentation.packages.sprteja recoveredValue516 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue515: {
               looprecoveredValue517: while (true) {
                        int recoveredValue518 = ((com.spire.presentation.packages.sprteja)(recoveredValue516)).spr_u2019_;
                        int recoveredValue519 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue518 >= recoveredValue519) {
                           
                           break loopExitrecoveredValue515;
                        } else {
                           java.lang.String recoveredValue521 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue522 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue523 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue524 = (recoveredValue522 + recoveredValue523);
                           boolean recoveredValue525 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue521), (int)(recoveredValue524));
                           if ((recoveredValue525 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue515;
                           } else {
                              int recoveredValue527 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue528 = (recoveredValue527 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue528;
                              com.spire.presentation.packages.sprteja recoveredValue529 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue516 = recoveredValue529;
                              continue looprecoveredValue517;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue457);
                  } else {
                     float recoveredValue530 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue531 = (recoveredValue530 > 0.0F ? 1 : recoveredValue530 == 0.0F ? 0 : -1);
                     if (!(recoveredValue531 <= 0)) {
                        int recoveredValue532 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue533 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue534 = (recoveredValue532 + recoveredValue533);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue534;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue535 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue536 = (recoveredValue535 + recoveredValue470);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue536;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
                     com.spire.presentation.packages.sprteja recoveredValue538 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue537: {
               looprecoveredValue539: while (true) {
                        int recoveredValue540 = ((com.spire.presentation.packages.sprteja)(recoveredValue538)).spr_u2019_;
                        int recoveredValue541 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue540 >= recoveredValue541) {
                           
                           break loopExitrecoveredValue537;
                        } else {
                           java.lang.String recoveredValue543 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue544 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue545 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue546 = (recoveredValue544 + recoveredValue545);
                           boolean recoveredValue547 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue543), (int)(recoveredValue546));
                           if ((recoveredValue547 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue537;
                           } else {
                              int recoveredValue549 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue550 = (recoveredValue549 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue550;
                              com.spire.presentation.packages.sprteja recoveredValue551 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue538 = recoveredValue551;
                              continue looprecoveredValue539;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue457);
                  }
               }
            }
      
            }
            com.spire.presentation.packages.sprwhja recoveredValue554 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue451), (java.awt.font.TextLayout)(recoveredValue452), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue555 = recoveredValue554;
            boolean recoveredValue556 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue566;
            joinrecoveredValue557: {
      if ((recoveredValue556 ? 1 : 0) == 0) {
               float recoveredValue558 = ((com.spire.presentation.packages.sprwhja)(recoveredValue555)).spr_u252F__u00AC_();
               float recoveredValue559 = ((com.spire.presentation.packages.sprwhja)(recoveredValue555)).spr_u258F__u00AC_();
               float recoveredValue560 = (recoveredValue558 + recoveredValue559);
               recoveredValue566 = (float)(recoveredValue560);
               break joinrecoveredValue557;
            } else {
               float recoveredValue562 = ((java.awt.font.TextLayout)(recoveredValue452)).getAscent();
               float recoveredValue563 = ((java.awt.font.TextLayout)(recoveredValue452)).getDescent();
               float recoveredValue564 = (recoveredValue562 + recoveredValue563);
               recoveredValue566 = (float)(recoveredValue564);
               break joinrecoveredValue557;
            }
            }
            float recoveredValue567 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue566));
            float recoveredValue568 = recoveredValue567;
            com.spire.presentation.packages.sprvjja recoveredValue569 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue570 = ((com.spire.presentation.packages.sprvjja)(recoveredValue569)).spr_u25A6__u2514_();
            if ((recoveredValue570 ? 1 : 0) == 0) {
               float recoveredValue571 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue572 = (recoveredValue571 + recoveredValue568);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue572;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
               com.spire.presentation.packages.sprteja recoveredValue574 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue573: {
         looprecoveredValue575: while (true) {
                  int recoveredValue576 = ((com.spire.presentation.packages.sprteja)(recoveredValue574)).spr_u2019_;
                  int recoveredValue577 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue576 >= recoveredValue577) {
                     
                     break loopExitrecoveredValue573;
                  } else {
                     java.lang.String recoveredValue579 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue580 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue581 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue582 = (recoveredValue580 + recoveredValue581);
                     boolean recoveredValue583 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue579), (int)(recoveredValue582));
                     if ((recoveredValue583 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue573;
                     } else {
                        int recoveredValue585 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue586 = (recoveredValue585 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue586;
                        com.spire.presentation.packages.sprteja recoveredValue587 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue574 = recoveredValue587;
                        continue looprecoveredValue575;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue555);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue588 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue589 = ((com.spire.presentation.packages.sprvjja)(recoveredValue588)).spr_u2508__u2514_();
               if ((recoveredValue589 ? 1 : 0) == 0) {
                  float recoveredValue590 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue591 = (recoveredValue590 + recoveredValue568);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue591;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
                  com.spire.presentation.packages.sprteja recoveredValue593 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue592: {
            looprecoveredValue594: while (true) {
                     int recoveredValue595 = ((com.spire.presentation.packages.sprteja)(recoveredValue593)).spr_u2019_;
                     int recoveredValue596 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue595 >= recoveredValue596) {
                        
                        break loopExitrecoveredValue592;
                     } else {
                        java.lang.String recoveredValue598 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue599 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue600 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue601 = (recoveredValue599 + recoveredValue600);
                        boolean recoveredValue602 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue598), (int)(recoveredValue601));
                        if ((recoveredValue602 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue592;
                        } else {
                           int recoveredValue604 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue605 = (recoveredValue604 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue605;
                           com.spire.presentation.packages.sprteja recoveredValue606 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue593 = recoveredValue606;
                           continue looprecoveredValue594;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue555);
               } else {
                  float recoveredValue607 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue608 = (recoveredValue607 + recoveredValue568);
                  float recoveredValue609 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue610 = (recoveredValue608 > recoveredValue609 ? 1 : recoveredValue608 == recoveredValue609 ? 0 : -1);
                  if (recoveredValue610 <= 0) {
                     float recoveredValue611 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue612 = (recoveredValue611 + recoveredValue568);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue612;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
                     com.spire.presentation.packages.sprteja recoveredValue614 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue613: {
               looprecoveredValue615: while (true) {
                        int recoveredValue616 = ((com.spire.presentation.packages.sprteja)(recoveredValue614)).spr_u2019_;
                        int recoveredValue617 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue616 >= recoveredValue617) {
                           
                           break loopExitrecoveredValue613;
                        } else {
                           java.lang.String recoveredValue619 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue620 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue621 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue622 = (recoveredValue620 + recoveredValue621);
                           boolean recoveredValue623 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue619), (int)(recoveredValue622));
                           if ((recoveredValue623 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue613;
                           } else {
                              int recoveredValue625 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue626 = (recoveredValue625 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue626;
                              com.spire.presentation.packages.sprteja recoveredValue627 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue614 = recoveredValue627;
                              continue looprecoveredValue615;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue555);
                  } else {
                     float recoveredValue628 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue629 = (recoveredValue628 > 0.0F ? 1 : recoveredValue628 == 0.0F ? 0 : -1);
                     if (!(recoveredValue629 <= 0)) {
                        int recoveredValue630 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue631 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue632 = (recoveredValue630 + recoveredValue631);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue632;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue633 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue634 = (recoveredValue633 + recoveredValue568);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue634;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue425;
                     com.spire.presentation.packages.sprteja recoveredValue636 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue635: {
               looprecoveredValue637: while (true) {
                        int recoveredValue638 = ((com.spire.presentation.packages.sprteja)(recoveredValue636)).spr_u2019_;
                        int recoveredValue639 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue638 >= recoveredValue639) {
                           
                           break loopExitrecoveredValue635;
                        } else {
                           java.lang.String recoveredValue641 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue642 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue643 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue644 = (recoveredValue642 + recoveredValue643);
                           boolean recoveredValue645 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue641), (int)(recoveredValue644));
                           if ((recoveredValue645 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue635;
                           } else {
                              int recoveredValue647 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue648 = (recoveredValue647 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue648;
                              com.spire.presentation.packages.sprteja recoveredValue649 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue636 = recoveredValue649;
                              continue looprecoveredValue637;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue555);
                  }
               }
            }
         }
      } else {
         float recoveredValue650 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
         int recoveredValue651 = (recoveredValue650 > 0.0F ? 1 : recoveredValue650 == 0.0F ? 0 : -1);
         if (!(recoveredValue651 <= 0)) {
            int recoveredValue652 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
            int recoveredValue653 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
            int recoveredValue654 = (recoveredValue652 + recoveredValue653);
            ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue654;
            return (com.spire.presentation.packages.sprwhja)(null);
         }
         float recoveredValue655 = ((com.spire.presentation.packages.sprteja)(this)).spr_u222B__u00AC_();
         float recoveredValue656 = recoveredValue655;
         int recoveredValue657 = (recoveredValue655 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue655 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
         float recoveredValue698;
         joinrecoveredValue658: {
   if (recoveredValue657 == 0) {
            recoveredValue698 = (float)(recoveredValue656);
            break joinrecoveredValue658;
         } else {
            com.spire.presentation.packages.sprvjja recoveredValue660 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
            if (recoveredValue660 == null) {
               com.spire.presentation.packages.sprvjja recoveredValue661 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
               com.spire.presentation.packages.sprvjja recoveredValue668;
               joinrecoveredValue662: {
         if (recoveredValue661 != null) {
                  com.spire.presentation.packages.sprvjja recoveredValue663 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
                  recoveredValue668 = (com.spire.presentation.packages.sprvjja)(recoveredValue663);
                  break joinrecoveredValue662;
               } else {
                  com.spire.presentation.packages.sprvjja recoveredValue666 = new com.spire.presentation.packages.sprvjja();
                  recoveredValue668 = (com.spire.presentation.packages.sprvjja)(recoveredValue666);
                  break joinrecoveredValue662;
               }
               }
               com.spire.presentation.packages.sprklja recoveredValue669 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00AC_;
               float recoveredValue670 = ((com.spire.presentation.packages.sprklja)(recoveredValue669)).spr_u252F__u2013_();
               double recoveredValue671 = (double)(recoveredValue670);
               float recoveredValue672 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
               double recoveredValue673 = (double)(recoveredValue672);
               float recoveredValue674 = com.spire.presentation.packages.sprteja.spr_u253C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprvjja)(recoveredValue668), (double)(recoveredValue671), (double)(recoveredValue673));
               float recoveredValue675 = (recoveredValue656 - recoveredValue674);
               float recoveredValue676 = recoveredValue675;
               recoveredValue698 = (float)(recoveredValue676);
               break joinrecoveredValue658;
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue678 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
               boolean recoveredValue679 = ((com.spire.presentation.packages.sprvjja)(recoveredValue678)).spr_u2533__u00A7_();
               if ((recoveredValue679 ? 1 : 0) != 0) {
                  recoveredValue698 = (float)(recoveredValue656);
                  break joinrecoveredValue658;
               } else {
                  com.spire.presentation.packages.sprvjja recoveredValue681 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
                  com.spire.presentation.packages.sprvjja recoveredValue688;
                  joinrecoveredValue682: {
            if (recoveredValue681 != null) {
                     com.spire.presentation.packages.sprvjja recoveredValue683 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
                     recoveredValue688 = (com.spire.presentation.packages.sprvjja)(recoveredValue683);
                     break joinrecoveredValue682;
                  } else {
                     com.spire.presentation.packages.sprvjja recoveredValue686 = new com.spire.presentation.packages.sprvjja();
                     recoveredValue688 = (com.spire.presentation.packages.sprvjja)(recoveredValue686);
                     break joinrecoveredValue682;
                  }
                  }
                  com.spire.presentation.packages.sprklja recoveredValue689 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00AC_;
                  float recoveredValue690 = ((com.spire.presentation.packages.sprklja)(recoveredValue689)).spr_u252F__u2013_();
                  double recoveredValue691 = (double)(recoveredValue690);
                  float recoveredValue692 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
                  double recoveredValue693 = (double)(recoveredValue692);
                  float recoveredValue694 = com.spire.presentation.packages.sprteja.spr_u253C__u232D__uFEFF__u2014_((com.spire.presentation.packages.sprvjja)(recoveredValue688), (double)(recoveredValue691), (double)(recoveredValue693));
                  float recoveredValue695 = (recoveredValue656 - recoveredValue694);
                  float recoveredValue696 = recoveredValue695;
                  recoveredValue698 = (float)(recoveredValue696);
                  break joinrecoveredValue658;
               }
            }
         }
         }
         int recoveredValue699 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
         int recoveredValue700 = recoveredValue699;
         com.spire.presentation.packages.sprvjja recoveredValue701 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
         int recoveredValue805;
         float recoveredValue806;
         int recoveredValue807;
         joinrecoveredValue702: {
   if (recoveredValue701 == null) {
            float recoveredValue703 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
            int recoveredValue704 = (recoveredValue703 > 0.0F ? 1 : recoveredValue703 == 0.0F ? 0 : -1);
            float recoveredValue710;
            joinrecoveredValue705: {
      if (recoveredValue704 == 0) {
               recoveredValue710 = (float)(2147483648.0F);
               break joinrecoveredValue705;
            } else {
               int recoveredValue707 = (recoveredValue698 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue698 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
               if (recoveredValue707 != 0) {
                  recoveredValue710 = (float)(recoveredValue698);
                  break joinrecoveredValue705;
               } else {
                  recoveredValue710 = (float)(2147483648.0F);
                  break joinrecoveredValue705;
               }
            }
            }
            float recoveredValue711 = recoveredValue710;
            int recoveredValue733;
            int recoveredValue734;
            tryExitrecoveredValue712: {
      tryExitrecoveredValue713: {
      try {
               int recoveredValue714 = com.spire.presentation.packages.sprteja.spr_u2026_;
               float recoveredValue715 = (float)(recoveredValue714);
               int recoveredValue716 = (recoveredValue711 > recoveredValue715 ? 1 : recoveredValue711 == recoveredValue715 ? 0 : -1);
               if (recoveredValue716 < 0) {
                  java.lang.String recoveredValue717 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                  int recoveredValue718 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                  int recoveredValue719 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u232D__uFEFF__u2014_((java.lang.String)(recoveredValue717), (int)(recoveredValue718), (float)(recoveredValue711));
                  int recoveredValue720 = recoveredValue719;
                  recoveredValue733 = (int)(recoveredValue720);
                  break tryExitrecoveredValue712;
               } else {
                  java.lang.String recoveredValue722 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                  java.lang.String recoveredValue723 = "\n";
                  int recoveredValue724 = ((java.lang.String)(recoveredValue722)).indexOf((java.lang.String)(recoveredValue723));
                  int recoveredValue725 = recoveredValue724;
                  if (recoveredValue724 < 0) {
                     recoveredValue734 = (int)(recoveredValue700);
                     break tryExitrecoveredValue713;
                  } else {
                     int recoveredValue727 = recoveredValue725;
                     recoveredValue734 = (int)(recoveredValue727);
                     break tryExitrecoveredValue713;
                  }
               }
            } catch (java.lang.ArrayIndexOutOfBoundsException recoveredValue729) {
               int recoveredValue730 = this.spr_u233B__u232D__uFEFF__u2014_((float)(recoveredValue711));
               int recoveredValue731 = recoveredValue730;
               recoveredValue734 = (int)(recoveredValue731);
               break tryExitrecoveredValue713;
            }
            }
            recoveredValue805 = (int)(recoveredValue734);
   recoveredValue806 = (float)(recoveredValue711);
   recoveredValue807 = (int)(recoveredValue734);
            break joinrecoveredValue702;
      
            }
            recoveredValue805 = (int)(recoveredValue733);
   recoveredValue806 = (float)(recoveredValue711);
   recoveredValue807 = (int)(recoveredValue733);
            break joinrecoveredValue702;
         } else {
            com.spire.presentation.packages.sprvjja recoveredValue737 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFEFF__u2014_;
            boolean recoveredValue738 = ((com.spire.presentation.packages.sprvjja)(recoveredValue737)).spr_u2533__u00A7_();
            if ((recoveredValue738 ? 1 : 0) != 0) {
               float recoveredValue739 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
               int recoveredValue740 = (recoveredValue739 > 0.0F ? 1 : recoveredValue739 == 0.0F ? 0 : -1);
               float recoveredValue747;
               joinrecoveredValue741: {
         if (recoveredValue740 == 0) {
                  recoveredValue747 = (float)(2147483648.0F);
                  break joinrecoveredValue741;
               } else {
                  int recoveredValue743 = (recoveredValue698 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue698 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
                  if (recoveredValue743 != 0) {
                     float recoveredValue744 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2525__uFEFF__u2014_();
                     recoveredValue747 = (float)(recoveredValue744);
                     break joinrecoveredValue741;
                  } else {
                     recoveredValue747 = (float)(2147483648.0F);
                     break joinrecoveredValue741;
                  }
               }
               }
               float recoveredValue748 = recoveredValue747;
               int recoveredValue768;
               int recoveredValue769;
               tryExitrecoveredValue749: {
         try {
                  int recoveredValue750 = com.spire.presentation.packages.sprteja.spr_u2026_;
                  float recoveredValue751 = (float)(recoveredValue750);
                  int recoveredValue752 = (recoveredValue748 > recoveredValue751 ? 1 : recoveredValue748 == recoveredValue751 ? 0 : -1);
                  int recoveredValue761;
                  joinrecoveredValue753: {
            if (recoveredValue752 < 0) {
                     int recoveredValue754 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue755 = ((com.spire.presentation.packages.sprteja)(this)).spr_u203B__u232E__uFEFF__u2014_((int)(recoveredValue754), (float)(recoveredValue748));
                     recoveredValue761 = (int)(recoveredValue755);
                     break joinrecoveredValue753;
                  } else {
                     java.awt.font.TextMeasurer recoveredValue757 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00A9_;
                     int recoveredValue758 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue759 = ((java.awt.font.TextMeasurer)(recoveredValue757)).getLineBreakIndex((int)(recoveredValue758), (float)(recoveredValue748));
                     recoveredValue761 = (int)(recoveredValue759);
                     break joinrecoveredValue753;
                  }
                  }
                  int recoveredValue762 = recoveredValue761;
                  recoveredValue768 = (int)(recoveredValue762);
         recoveredValue769 = (int)(recoveredValue762);
                  break tryExitrecoveredValue749;
               } catch (java.lang.ArrayIndexOutOfBoundsException recoveredValue764) {
                  int recoveredValue765 = this.spr_u233B__u232D__uFEFF__u2014_((float)(recoveredValue748));
                  int recoveredValue766 = recoveredValue765;
                  recoveredValue768 = (int)(recoveredValue766);
         recoveredValue769 = (int)(recoveredValue766);
                  break tryExitrecoveredValue749;
               }
               }
               recoveredValue805 = (int)(recoveredValue768);
   recoveredValue806 = (float)(recoveredValue748);
   recoveredValue807 = (int)(recoveredValue769);
               break joinrecoveredValue702;
            } else {
               float recoveredValue771 = ((com.spire.presentation.packages.sprteja)(this)).spr_u25A1__u232D__uFEFF__u2014_();
               int recoveredValue772 = (recoveredValue771 > 0.0F ? 1 : recoveredValue771 == 0.0F ? 0 : -1);
               float recoveredValue778;
               joinrecoveredValue773: {
         if (recoveredValue772 == 0) {
                  recoveredValue778 = (float)(2147483648.0F);
                  break joinrecoveredValue773;
               } else {
                  int recoveredValue775 = (recoveredValue698 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue698 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
                  if (recoveredValue775 != 0) {
                     recoveredValue778 = (float)(recoveredValue698);
                     break joinrecoveredValue773;
                  } else {
                     recoveredValue778 = (float)(2147483648.0F);
                     break joinrecoveredValue773;
                  }
               }
               }
               float recoveredValue779 = recoveredValue778;
               int recoveredValue801;
               int recoveredValue802;
               tryExitrecoveredValue780: {
         tryExitrecoveredValue781: {
         try {
                  int recoveredValue782 = com.spire.presentation.packages.sprteja.spr_u2026_;
                  float recoveredValue783 = (float)(recoveredValue782);
                  int recoveredValue784 = (recoveredValue779 > recoveredValue783 ? 1 : recoveredValue779 == recoveredValue783 ? 0 : -1);
                  if (recoveredValue784 < 0) {
                     java.lang.String recoveredValue785 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                     int recoveredValue786 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue787 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u232D__uFEFF__u2014_((java.lang.String)(recoveredValue785), (int)(recoveredValue786), (float)(recoveredValue779));
                     int recoveredValue788 = recoveredValue787;
                     recoveredValue801 = (int)(recoveredValue788);
                     break tryExitrecoveredValue780;
                  } else {
                     java.lang.String recoveredValue790 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2122_;
                     java.lang.String recoveredValue791 = "\n";
                     int recoveredValue792 = ((java.lang.String)(recoveredValue790)).indexOf((java.lang.String)(recoveredValue791));
                     int recoveredValue793 = recoveredValue792;
                     if (recoveredValue792 < 0) {
                        recoveredValue802 = (int)(recoveredValue700);
                        break tryExitrecoveredValue781;
                     } else {
                        int recoveredValue795 = recoveredValue793;
                        recoveredValue802 = (int)(recoveredValue795);
                        break tryExitrecoveredValue781;
                     }
                  }
               } catch (java.lang.ArrayIndexOutOfBoundsException recoveredValue797) {
                  int recoveredValue798 = this.spr_u233B__u232D__uFEFF__u2014_((float)(recoveredValue779));
                  int recoveredValue799 = recoveredValue798;
                  recoveredValue802 = (int)(recoveredValue799);
                  break tryExitrecoveredValue781;
               }
               }
               recoveredValue805 = (int)(recoveredValue802);
   recoveredValue806 = (float)(recoveredValue779);
   recoveredValue807 = (int)(recoveredValue802);
               break joinrecoveredValue702;
         
               }
               recoveredValue805 = (int)(recoveredValue801);
   recoveredValue806 = (float)(recoveredValue779);
   recoveredValue807 = (int)(recoveredValue801);
               break joinrecoveredValue702;
            }
         }
         }
         int recoveredValue808 = recoveredValue807;
         int recoveredValue809 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
         if (recoveredValue808 >= recoveredValue809) {
            java.lang.Object recoveredValue810 = null;
            java.lang.Object recoveredValue811 = null;
            java.awt.font.TextLayout recoveredValue835;
            java.awt.font.TextLayout recoveredValue836;
            java.awt.font.TextLayout recoveredValue837;
            tryExitrecoveredValue812: {
      tryExitrecoveredValue813: {
      try {
               int recoveredValue814 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               if (!(recoveredValue814 < recoveredValue805)) {
                  return (com.spire.presentation.packages.sprwhja)(null);
               }
               java.awt.font.TextMeasurer recoveredValue815 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00A9_;
               int recoveredValue816 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               java.awt.font.TextLayout recoveredValue817 = ((java.awt.font.TextMeasurer)(recoveredValue815)).getLayout((int)(recoveredValue816), (int)(recoveredValue805));
               java.awt.font.TextLayout recoveredValue818 = recoveredValue817;
               boolean recoveredValue819 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
               if ((recoveredValue819 ? 1 : 0) == 0) {
                  recoveredValue837 = (java.awt.font.TextLayout)(recoveredValue818);
                  break tryExitrecoveredValue813;
               } else {
                  java.awt.font.TextMeasurer recoveredValue821 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C_;
                  int recoveredValue822 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                  java.lang.String recoveredValue823 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                  int recoveredValue824 = ((java.lang.String)(recoveredValue823)).length();
                  int recoveredValue829;
                  joinrecoveredValue825: {
            if (recoveredValue805 != recoveredValue824) {
                     recoveredValue829 = (int)(recoveredValue805);
                     break joinrecoveredValue825;
                  } else {
                     int recoveredValue827 = (recoveredValue805 - 1);
                     recoveredValue829 = (int)(recoveredValue827);
                     break joinrecoveredValue825;
                  }
                  }
                  java.awt.font.TextLayout recoveredValue830 = ((java.awt.font.TextMeasurer)(recoveredValue821)).getLayout((int)(recoveredValue822), (int)(recoveredValue829));
                  java.awt.font.TextLayout recoveredValue831 = recoveredValue830;
                  recoveredValue835 = (java.awt.font.TextLayout)(recoveredValue818);
      recoveredValue836 = (java.awt.font.TextLayout)(recoveredValue831);
                  break tryExitrecoveredValue812;
               }
            } catch (java.lang.NullPointerException recoveredValue833) {
               return (com.spire.presentation.packages.sprwhja)(null);
            } catch (java.lang.IllegalArgumentException recoveredValue834) {
               return (com.spire.presentation.packages.sprwhja)(null);
            }
            }
            com.spire.presentation.packages.sprwhja recoveredValue840 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue837), (java.awt.font.TextLayout)((java.awt.font.TextLayout)(recoveredValue811)), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue841 = recoveredValue840;
            boolean recoveredValue842 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue852;
            joinrecoveredValue843: {
      if ((recoveredValue842 ? 1 : 0) == 0) {
               float recoveredValue844 = ((com.spire.presentation.packages.sprwhja)(recoveredValue841)).spr_u252F__u00AC_();
               float recoveredValue845 = ((com.spire.presentation.packages.sprwhja)(recoveredValue841)).spr_u258F__u00AC_();
               float recoveredValue846 = (recoveredValue844 + recoveredValue845);
               recoveredValue852 = (float)(recoveredValue846);
               break joinrecoveredValue843;
            } else {
               float recoveredValue848 = ((java.awt.font.TextLayout)(recoveredValue811)).getAscent();
               float recoveredValue849 = ((java.awt.font.TextLayout)(recoveredValue811)).getDescent();
               float recoveredValue850 = (recoveredValue848 + recoveredValue849);
               recoveredValue852 = (float)(recoveredValue850);
               break joinrecoveredValue843;
            }
            }
            float recoveredValue853 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue852));
            float recoveredValue854 = recoveredValue853;
            com.spire.presentation.packages.sprvjja recoveredValue855 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue856 = ((com.spire.presentation.packages.sprvjja)(recoveredValue855)).spr_u25A6__u2514_();
            if ((recoveredValue856 ? 1 : 0) == 0) {
               float recoveredValue857 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue858 = (recoveredValue857 + recoveredValue854);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue858;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
               com.spire.presentation.packages.sprteja recoveredValue860 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue859: {
         looprecoveredValue861: while (true) {
                  int recoveredValue862 = ((com.spire.presentation.packages.sprteja)(recoveredValue860)).spr_u2019_;
                  int recoveredValue863 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue862 >= recoveredValue863) {
                     
                     break loopExitrecoveredValue859;
                  } else {
                     java.lang.String recoveredValue865 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue866 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue867 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue868 = (recoveredValue866 + recoveredValue867);
                     boolean recoveredValue869 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue865), (int)(recoveredValue868));
                     if ((recoveredValue869 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue859;
                     } else {
                        int recoveredValue871 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue872 = (recoveredValue871 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue872;
                        com.spire.presentation.packages.sprteja recoveredValue873 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue860 = recoveredValue873;
                        continue looprecoveredValue861;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue841);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue874 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue875 = ((com.spire.presentation.packages.sprvjja)(recoveredValue874)).spr_u2508__u2514_();
               if ((recoveredValue875 ? 1 : 0) == 0) {
                  float recoveredValue876 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue877 = (recoveredValue876 + recoveredValue854);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue877;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
                  com.spire.presentation.packages.sprteja recoveredValue879 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue878: {
            looprecoveredValue880: while (true) {
                     int recoveredValue881 = ((com.spire.presentation.packages.sprteja)(recoveredValue879)).spr_u2019_;
                     int recoveredValue882 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue881 >= recoveredValue882) {
                        
                        break loopExitrecoveredValue878;
                     } else {
                        java.lang.String recoveredValue884 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue885 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue886 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue887 = (recoveredValue885 + recoveredValue886);
                        boolean recoveredValue888 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue884), (int)(recoveredValue887));
                        if ((recoveredValue888 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue878;
                        } else {
                           int recoveredValue890 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue891 = (recoveredValue890 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue891;
                           com.spire.presentation.packages.sprteja recoveredValue892 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue879 = recoveredValue892;
                           continue looprecoveredValue880;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue841);
               } else {
                  float recoveredValue893 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue894 = (recoveredValue893 + recoveredValue854);
                  float recoveredValue895 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue896 = (recoveredValue894 > recoveredValue895 ? 1 : recoveredValue894 == recoveredValue895 ? 0 : -1);
                  if (recoveredValue896 <= 0) {
                     float recoveredValue897 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue898 = (recoveredValue897 + recoveredValue854);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue898;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
                     com.spire.presentation.packages.sprteja recoveredValue900 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue899: {
               looprecoveredValue901: while (true) {
                        int recoveredValue902 = ((com.spire.presentation.packages.sprteja)(recoveredValue900)).spr_u2019_;
                        int recoveredValue903 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue902 >= recoveredValue903) {
                           
                           break loopExitrecoveredValue899;
                        } else {
                           java.lang.String recoveredValue905 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue906 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue907 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue908 = (recoveredValue906 + recoveredValue907);
                           boolean recoveredValue909 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue905), (int)(recoveredValue908));
                           if ((recoveredValue909 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue899;
                           } else {
                              int recoveredValue911 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue912 = (recoveredValue911 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue912;
                              com.spire.presentation.packages.sprteja recoveredValue913 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue900 = recoveredValue913;
                              continue looprecoveredValue901;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue841);
                  } else {
                     float recoveredValue914 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue915 = (recoveredValue914 > 0.0F ? 1 : recoveredValue914 == 0.0F ? 0 : -1);
                     if (!(recoveredValue915 <= 0)) {
                        int recoveredValue916 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue917 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue918 = (recoveredValue916 + recoveredValue917);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue918;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue919 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue920 = (recoveredValue919 + recoveredValue854);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue920;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
                     com.spire.presentation.packages.sprteja recoveredValue922 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue921: {
               looprecoveredValue923: while (true) {
                        int recoveredValue924 = ((com.spire.presentation.packages.sprteja)(recoveredValue922)).spr_u2019_;
                        int recoveredValue925 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue924 >= recoveredValue925) {
                           
                           break loopExitrecoveredValue921;
                        } else {
                           java.lang.String recoveredValue927 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue928 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue929 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue930 = (recoveredValue928 + recoveredValue929);
                           boolean recoveredValue931 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue927), (int)(recoveredValue930));
                           if ((recoveredValue931 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue921;
                           } else {
                              int recoveredValue933 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue934 = (recoveredValue933 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue934;
                              com.spire.presentation.packages.sprteja recoveredValue935 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue922 = recoveredValue935;
                              continue looprecoveredValue923;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue841);
                  }
               }
            }
      
            }
            com.spire.presentation.packages.sprwhja recoveredValue938 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue835), (java.awt.font.TextLayout)(recoveredValue836), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue939 = recoveredValue938;
            boolean recoveredValue940 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue950;
            joinrecoveredValue941: {
      if ((recoveredValue940 ? 1 : 0) == 0) {
               float recoveredValue942 = ((com.spire.presentation.packages.sprwhja)(recoveredValue939)).spr_u252F__u00AC_();
               float recoveredValue943 = ((com.spire.presentation.packages.sprwhja)(recoveredValue939)).spr_u258F__u00AC_();
               float recoveredValue944 = (recoveredValue942 + recoveredValue943);
               recoveredValue950 = (float)(recoveredValue944);
               break joinrecoveredValue941;
            } else {
               float recoveredValue946 = ((java.awt.font.TextLayout)(recoveredValue836)).getAscent();
               float recoveredValue947 = ((java.awt.font.TextLayout)(recoveredValue836)).getDescent();
               float recoveredValue948 = (recoveredValue946 + recoveredValue947);
               recoveredValue950 = (float)(recoveredValue948);
               break joinrecoveredValue941;
            }
            }
            float recoveredValue951 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue950));
            float recoveredValue952 = recoveredValue951;
            com.spire.presentation.packages.sprvjja recoveredValue953 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue954 = ((com.spire.presentation.packages.sprvjja)(recoveredValue953)).spr_u25A6__u2514_();
            if ((recoveredValue954 ? 1 : 0) == 0) {
               float recoveredValue955 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue956 = (recoveredValue955 + recoveredValue952);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue956;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
               com.spire.presentation.packages.sprteja recoveredValue958 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue957: {
         looprecoveredValue959: while (true) {
                  int recoveredValue960 = ((com.spire.presentation.packages.sprteja)(recoveredValue958)).spr_u2019_;
                  int recoveredValue961 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue960 >= recoveredValue961) {
                     
                     break loopExitrecoveredValue957;
                  } else {
                     java.lang.String recoveredValue963 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue964 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue965 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue966 = (recoveredValue964 + recoveredValue965);
                     boolean recoveredValue967 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue963), (int)(recoveredValue966));
                     if ((recoveredValue967 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue957;
                     } else {
                        int recoveredValue969 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue970 = (recoveredValue969 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue970;
                        com.spire.presentation.packages.sprteja recoveredValue971 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue958 = recoveredValue971;
                        continue looprecoveredValue959;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue939);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue972 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue973 = ((com.spire.presentation.packages.sprvjja)(recoveredValue972)).spr_u2508__u2514_();
               if ((recoveredValue973 ? 1 : 0) == 0) {
                  float recoveredValue974 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue975 = (recoveredValue974 + recoveredValue952);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue975;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
                  com.spire.presentation.packages.sprteja recoveredValue977 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue976: {
            looprecoveredValue978: while (true) {
                     int recoveredValue979 = ((com.spire.presentation.packages.sprteja)(recoveredValue977)).spr_u2019_;
                     int recoveredValue980 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue979 >= recoveredValue980) {
                        
                        break loopExitrecoveredValue976;
                     } else {
                        java.lang.String recoveredValue982 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue983 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue984 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue985 = (recoveredValue983 + recoveredValue984);
                        boolean recoveredValue986 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue982), (int)(recoveredValue985));
                        if ((recoveredValue986 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue976;
                        } else {
                           int recoveredValue988 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue989 = (recoveredValue988 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue989;
                           com.spire.presentation.packages.sprteja recoveredValue990 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue977 = recoveredValue990;
                           continue looprecoveredValue978;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue939);
               } else {
                  float recoveredValue991 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue992 = (recoveredValue991 + recoveredValue952);
                  float recoveredValue993 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue994 = (recoveredValue992 > recoveredValue993 ? 1 : recoveredValue992 == recoveredValue993 ? 0 : -1);
                  if (recoveredValue994 <= 0) {
                     float recoveredValue995 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue996 = (recoveredValue995 + recoveredValue952);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue996;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
                     com.spire.presentation.packages.sprteja recoveredValue998 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue997: {
               looprecoveredValue999: while (true) {
                        int recoveredValue1000 = ((com.spire.presentation.packages.sprteja)(recoveredValue998)).spr_u2019_;
                        int recoveredValue1001 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue1000 >= recoveredValue1001) {
                           
                           break loopExitrecoveredValue997;
                        } else {
                           java.lang.String recoveredValue1003 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue1004 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue1005 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1006 = (recoveredValue1004 + recoveredValue1005);
                           boolean recoveredValue1007 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1003), (int)(recoveredValue1006));
                           if ((recoveredValue1007 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue997;
                           } else {
                              int recoveredValue1009 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue1010 = (recoveredValue1009 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1010;
                              com.spire.presentation.packages.sprteja recoveredValue1011 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue998 = recoveredValue1011;
                              continue looprecoveredValue999;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue939);
                  } else {
                     float recoveredValue1012 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue1013 = (recoveredValue1012 > 0.0F ? 1 : recoveredValue1012 == 0.0F ? 0 : -1);
                     if (!(recoveredValue1013 <= 0)) {
                        int recoveredValue1014 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue1015 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue1016 = (recoveredValue1014 + recoveredValue1015);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue1016;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue1017 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue1018 = (recoveredValue1017 + recoveredValue952);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1018;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue805;
                     com.spire.presentation.packages.sprteja recoveredValue1020 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue1019: {
               looprecoveredValue1021: while (true) {
                        int recoveredValue1022 = ((com.spire.presentation.packages.sprteja)(recoveredValue1020)).spr_u2019_;
                        int recoveredValue1023 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue1022 >= recoveredValue1023) {
                           
                           break loopExitrecoveredValue1019;
                        } else {
                           java.lang.String recoveredValue1025 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue1026 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue1027 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1028 = (recoveredValue1026 + recoveredValue1027);
                           boolean recoveredValue1029 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1025), (int)(recoveredValue1028));
                           if ((recoveredValue1029 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue1019;
                           } else {
                              int recoveredValue1031 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue1032 = (recoveredValue1031 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1032;
                              com.spire.presentation.packages.sprteja recoveredValue1033 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue1020 = recoveredValue1033;
                              continue looprecoveredValue1021;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue939);
                  }
               }
            }
         } else {
            int recoveredValue1035 = (int)(recoveredValue808);
            int recoveredValue1036 = (int)(recoveredValue808);
            int recoveredValue1062;
            loopExitrecoveredValue1034: {
      looprecoveredValue1037: while (true) {
               int recoveredValue1038 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               if (recoveredValue1036 < recoveredValue1038) {
                  recoveredValue1062 = (int)(recoveredValue1035);
                  break loopExitrecoveredValue1034;
               } else {
                  java.lang.String recoveredValue1040 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                  int recoveredValue1041 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                  int recoveredValue1042 = (recoveredValue1041 + recoveredValue1035);
                  boolean recoveredValue1043 = com.spire.presentation.packages.sprmbka.spr_u25A1__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue1040), (int)(recoveredValue1042));
                  if ((recoveredValue1043 ? 1 : 0) != 0) {
                     int recoveredValue1044 = recoveredValue1035 + (-1);
                     int recoveredValue1045 = (int)(recoveredValue1044);
                     int recoveredValue1046 = (int)(recoveredValue1044);
                     recoveredValue1035 = recoveredValue1045;
                     recoveredValue1036 = recoveredValue1046;
                     continue looprecoveredValue1037;
                  } else {
                     java.lang.String recoveredValue1047 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue1048 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue1049 = (recoveredValue1048 + recoveredValue1035);
                     boolean recoveredValue1050 = com.spire.presentation.packages.sprmbka.spr_u25CF__u2446__uFEFF__u2014_((java.lang.String)(recoveredValue1047), (int)(recoveredValue1049));
                     if ((recoveredValue1050 ? 1 : 0) != 0) {
                        int recoveredValue1051 = recoveredValue1035 + (-1);
                        int recoveredValue1052 = (int)(recoveredValue1051);
                        int recoveredValue1053 = (int)(recoveredValue1051);
                        recoveredValue1035 = recoveredValue1052;
                        recoveredValue1036 = recoveredValue1053;
                        continue looprecoveredValue1037;
                     } else {
                        java.lang.String recoveredValue1054 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue1055 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue1056 = (recoveredValue1055 + recoveredValue1035);
                        boolean recoveredValue1057 = com.spire.presentation.packages.sprmbka.spr_u2557__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1054), (int)(recoveredValue1056));
                        if ((recoveredValue1057 ? 1 : 0) == 0) {
                           recoveredValue1062 = (int)(recoveredValue1035);
                           break loopExitrecoveredValue1034;
                        } else {
                           int recoveredValue1059 = recoveredValue1035 + (-1);
                           int recoveredValue1060 = (int)(recoveredValue1059);
                           int recoveredValue1061 = (int)(recoveredValue1059);
                           recoveredValue1035 = recoveredValue1060;
                           recoveredValue1036 = recoveredValue1061;
                           continue looprecoveredValue1037;
                        }
                     }
                  }
               }
            }
            }
            int recoveredValue1063 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
            int recoveredValue1077;
            joinrecoveredValue1064: {
      if (recoveredValue1062 <= recoveredValue1063) {
               recoveredValue1077 = (int)(recoveredValue805);
               break joinrecoveredValue1064;
            } else {
               java.lang.String recoveredValue1066 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
               int recoveredValue1067 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
               int recoveredValue1068 = (recoveredValue1067 + recoveredValue1062);
               char recoveredValue1069 = ((java.lang.String)(recoveredValue1066)).charAt((int)(recoveredValue1068));
               int recoveredValue1073;
               joinrecoveredValue1070: {
         if (recoveredValue1069 != 32) {
                  recoveredValue1073 = (int)(0);
                  break joinrecoveredValue1070;
               } else {
                  recoveredValue1073 = (int)(1);
                  break joinrecoveredValue1070;
               }
               }
               int recoveredValue1074 = (recoveredValue1062 + recoveredValue1073);
               int recoveredValue1075 = recoveredValue1074;
               recoveredValue1077 = (int)(recoveredValue1075);
               break joinrecoveredValue1064;
            }
            }
            java.lang.Object recoveredValue1078 = null;
            java.lang.Object recoveredValue1079 = null;
            java.awt.font.TextLayout recoveredValue1103;
            java.awt.font.TextLayout recoveredValue1104;
            java.awt.font.TextLayout recoveredValue1105;
            tryExitrecoveredValue1080: {
      tryExitrecoveredValue1081: {
      try {
               int recoveredValue1082 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               if (!(recoveredValue1082 < recoveredValue1077)) {
                  return (com.spire.presentation.packages.sprwhja)(null);
               }
               java.awt.font.TextMeasurer recoveredValue1083 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00A9_;
               int recoveredValue1084 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               java.awt.font.TextLayout recoveredValue1085 = ((java.awt.font.TextMeasurer)(recoveredValue1083)).getLayout((int)(recoveredValue1084), (int)(recoveredValue1077));
               java.awt.font.TextLayout recoveredValue1086 = recoveredValue1085;
               boolean recoveredValue1087 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
               if ((recoveredValue1087 ? 1 : 0) == 0) {
                  recoveredValue1105 = (java.awt.font.TextLayout)(recoveredValue1086);
                  break tryExitrecoveredValue1081;
               } else {
                  java.awt.font.TextMeasurer recoveredValue1089 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C_;
                  int recoveredValue1090 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                  java.lang.String recoveredValue1091 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                  int recoveredValue1092 = ((java.lang.String)(recoveredValue1091)).length();
                  int recoveredValue1097;
                  joinrecoveredValue1093: {
            if (recoveredValue1077 != recoveredValue1092) {
                     recoveredValue1097 = (int)(recoveredValue1077);
                     break joinrecoveredValue1093;
                  } else {
                     int recoveredValue1095 = (recoveredValue1077 - 1);
                     recoveredValue1097 = (int)(recoveredValue1095);
                     break joinrecoveredValue1093;
                  }
                  }
                  java.awt.font.TextLayout recoveredValue1098 = ((java.awt.font.TextMeasurer)(recoveredValue1089)).getLayout((int)(recoveredValue1090), (int)(recoveredValue1097));
                  java.awt.font.TextLayout recoveredValue1099 = recoveredValue1098;
                  recoveredValue1103 = (java.awt.font.TextLayout)(recoveredValue1086);
      recoveredValue1104 = (java.awt.font.TextLayout)(recoveredValue1099);
                  break tryExitrecoveredValue1080;
               }
            } catch (java.lang.NullPointerException recoveredValue1101) {
               return (com.spire.presentation.packages.sprwhja)(null);
            } catch (java.lang.IllegalArgumentException recoveredValue1102) {
               return (com.spire.presentation.packages.sprwhja)(null);
            }
            }
            com.spire.presentation.packages.sprwhja recoveredValue1108 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue1105), (java.awt.font.TextLayout)((java.awt.font.TextLayout)(recoveredValue1079)), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue1109 = recoveredValue1108;
            boolean recoveredValue1110 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue1120;
            joinrecoveredValue1111: {
      if ((recoveredValue1110 ? 1 : 0) == 0) {
               float recoveredValue1112 = ((com.spire.presentation.packages.sprwhja)(recoveredValue1109)).spr_u252F__u00AC_();
               float recoveredValue1113 = ((com.spire.presentation.packages.sprwhja)(recoveredValue1109)).spr_u258F__u00AC_();
               float recoveredValue1114 = (recoveredValue1112 + recoveredValue1113);
               recoveredValue1120 = (float)(recoveredValue1114);
               break joinrecoveredValue1111;
            } else {
               float recoveredValue1116 = ((java.awt.font.TextLayout)(recoveredValue1079)).getAscent();
               float recoveredValue1117 = ((java.awt.font.TextLayout)(recoveredValue1079)).getDescent();
               float recoveredValue1118 = (recoveredValue1116 + recoveredValue1117);
               recoveredValue1120 = (float)(recoveredValue1118);
               break joinrecoveredValue1111;
            }
            }
            float recoveredValue1121 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue1120));
            float recoveredValue1122 = recoveredValue1121;
            com.spire.presentation.packages.sprvjja recoveredValue1123 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue1124 = ((com.spire.presentation.packages.sprvjja)(recoveredValue1123)).spr_u25A6__u2514_();
            if ((recoveredValue1124 ? 1 : 0) == 0) {
               float recoveredValue1125 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue1126 = (recoveredValue1125 + recoveredValue1122);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1126;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
               com.spire.presentation.packages.sprteja recoveredValue1128 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue1127: {
         looprecoveredValue1129: while (true) {
                  int recoveredValue1130 = ((com.spire.presentation.packages.sprteja)(recoveredValue1128)).spr_u2019_;
                  int recoveredValue1131 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue1130 >= recoveredValue1131) {
                     
                     break loopExitrecoveredValue1127;
                  } else {
                     java.lang.String recoveredValue1133 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue1134 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue1135 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue1136 = (recoveredValue1134 + recoveredValue1135);
                     boolean recoveredValue1137 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1133), (int)(recoveredValue1136));
                     if ((recoveredValue1137 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue1127;
                     } else {
                        int recoveredValue1139 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue1140 = (recoveredValue1139 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1140;
                        com.spire.presentation.packages.sprteja recoveredValue1141 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue1128 = recoveredValue1141;
                        continue looprecoveredValue1129;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue1109);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue1142 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue1143 = ((com.spire.presentation.packages.sprvjja)(recoveredValue1142)).spr_u2508__u2514_();
               if ((recoveredValue1143 ? 1 : 0) == 0) {
                  float recoveredValue1144 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue1145 = (recoveredValue1144 + recoveredValue1122);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1145;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
                  com.spire.presentation.packages.sprteja recoveredValue1147 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue1146: {
            looprecoveredValue1148: while (true) {
                     int recoveredValue1149 = ((com.spire.presentation.packages.sprteja)(recoveredValue1147)).spr_u2019_;
                     int recoveredValue1150 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue1149 >= recoveredValue1150) {
                        
                        break loopExitrecoveredValue1146;
                     } else {
                        java.lang.String recoveredValue1152 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue1153 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue1154 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue1155 = (recoveredValue1153 + recoveredValue1154);
                        boolean recoveredValue1156 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1152), (int)(recoveredValue1155));
                        if ((recoveredValue1156 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue1146;
                        } else {
                           int recoveredValue1158 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1159 = (recoveredValue1158 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1159;
                           com.spire.presentation.packages.sprteja recoveredValue1160 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue1147 = recoveredValue1160;
                           continue looprecoveredValue1148;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue1109);
               } else {
                  float recoveredValue1161 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue1162 = (recoveredValue1161 + recoveredValue1122);
                  float recoveredValue1163 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue1164 = (recoveredValue1162 > recoveredValue1163 ? 1 : recoveredValue1162 == recoveredValue1163 ? 0 : -1);
                  if (recoveredValue1164 <= 0) {
                     float recoveredValue1165 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue1166 = (recoveredValue1165 + recoveredValue1122);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1166;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
                     com.spire.presentation.packages.sprteja recoveredValue1168 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue1167: {
               looprecoveredValue1169: while (true) {
                        int recoveredValue1170 = ((com.spire.presentation.packages.sprteja)(recoveredValue1168)).spr_u2019_;
                        int recoveredValue1171 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue1170 >= recoveredValue1171) {
                           
                           break loopExitrecoveredValue1167;
                        } else {
                           java.lang.String recoveredValue1173 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue1174 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue1175 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1176 = (recoveredValue1174 + recoveredValue1175);
                           boolean recoveredValue1177 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1173), (int)(recoveredValue1176));
                           if ((recoveredValue1177 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue1167;
                           } else {
                              int recoveredValue1179 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue1180 = (recoveredValue1179 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1180;
                              com.spire.presentation.packages.sprteja recoveredValue1181 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue1168 = recoveredValue1181;
                              continue looprecoveredValue1169;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue1109);
                  } else {
                     float recoveredValue1182 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue1183 = (recoveredValue1182 > 0.0F ? 1 : recoveredValue1182 == 0.0F ? 0 : -1);
                     if (!(recoveredValue1183 <= 0)) {
                        int recoveredValue1184 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue1185 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue1186 = (recoveredValue1184 + recoveredValue1185);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue1186;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue1187 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue1188 = (recoveredValue1187 + recoveredValue1122);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1188;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
                     com.spire.presentation.packages.sprteja recoveredValue1190 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue1189: {
               looprecoveredValue1191: while (true) {
                        int recoveredValue1192 = ((com.spire.presentation.packages.sprteja)(recoveredValue1190)).spr_u2019_;
                        int recoveredValue1193 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue1192 >= recoveredValue1193) {
                           
                           break loopExitrecoveredValue1189;
                        } else {
                           java.lang.String recoveredValue1195 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue1196 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue1197 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1198 = (recoveredValue1196 + recoveredValue1197);
                           boolean recoveredValue1199 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1195), (int)(recoveredValue1198));
                           if ((recoveredValue1199 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue1189;
                           } else {
                              int recoveredValue1201 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue1202 = (recoveredValue1201 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1202;
                              com.spire.presentation.packages.sprteja recoveredValue1203 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue1190 = recoveredValue1203;
                              continue looprecoveredValue1191;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue1109);
                  }
               }
            }
      
            }
            com.spire.presentation.packages.sprwhja recoveredValue1206 = new com.spire.presentation.packages.sprwhja((java.awt.font.TextLayout)(recoveredValue1103), (java.awt.font.TextLayout)(recoveredValue1104), (com.spire.presentation.packages.sprteja)(this), (float)((((com.spire.presentation.packages.sprteja)(this)).spr_u2031_)));
            com.spire.presentation.packages.sprwhja recoveredValue1207 = recoveredValue1206;
            boolean recoveredValue1208 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2523__u232D__uFEFF__u2014_();
            float recoveredValue1218;
            joinrecoveredValue1209: {
      if ((recoveredValue1208 ? 1 : 0) == 0) {
               float recoveredValue1210 = ((com.spire.presentation.packages.sprwhja)(recoveredValue1207)).spr_u252F__u00AC_();
               float recoveredValue1211 = ((com.spire.presentation.packages.sprwhja)(recoveredValue1207)).spr_u258F__u00AC_();
               float recoveredValue1212 = (recoveredValue1210 + recoveredValue1211);
               recoveredValue1218 = (float)(recoveredValue1212);
               break joinrecoveredValue1209;
            } else {
               float recoveredValue1214 = ((java.awt.font.TextLayout)(recoveredValue1104)).getAscent();
               float recoveredValue1215 = ((java.awt.font.TextLayout)(recoveredValue1104)).getDescent();
               float recoveredValue1216 = (recoveredValue1214 + recoveredValue1215);
               recoveredValue1218 = (float)(recoveredValue1216);
               break joinrecoveredValue1209;
            }
            }
            float recoveredValue1219 = ((com.spire.presentation.packages.sprteja)(this)).spr_uFE3C__u232E__uFEFF__u2014_((float)(recoveredValue1218));
            float recoveredValue1220 = recoveredValue1219;
            com.spire.presentation.packages.sprvjja recoveredValue1221 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
            boolean recoveredValue1222 = ((com.spire.presentation.packages.sprvjja)(recoveredValue1221)).spr_u25A6__u2514_();
            if ((recoveredValue1222 ? 1 : 0) == 0) {
               float recoveredValue1223 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
               float recoveredValue1224 = (recoveredValue1223 + recoveredValue1220);
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1224;
               ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
               com.spire.presentation.packages.sprteja recoveredValue1226 = (com.spire.presentation.packages.sprteja)(this);
               loopExitrecoveredValue1225: {
         looprecoveredValue1227: while (true) {
                  int recoveredValue1228 = ((com.spire.presentation.packages.sprteja)(recoveredValue1226)).spr_u2019_;
                  int recoveredValue1229 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                  if (recoveredValue1228 >= recoveredValue1229) {
                     
                     break loopExitrecoveredValue1225;
                  } else {
                     java.lang.String recoveredValue1231 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                     int recoveredValue1232 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                     int recoveredValue1233 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue1234 = (recoveredValue1232 + recoveredValue1233);
                     boolean recoveredValue1235 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1231), (int)(recoveredValue1234));
                     if ((recoveredValue1235 ? 1 : 0) == 0) {
                        
                        break loopExitrecoveredValue1225;
                     } else {
                        int recoveredValue1237 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue1238 = (recoveredValue1237 + 1);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1238;
                        com.spire.presentation.packages.sprteja recoveredValue1239 = (com.spire.presentation.packages.sprteja)(this);
                        recoveredValue1226 = recoveredValue1239;
                        continue looprecoveredValue1227;
                     }
                  }
               }
               }
               return (com.spire.presentation.packages.sprwhja)(recoveredValue1207);
            } else {
               com.spire.presentation.packages.sprvjja recoveredValue1240 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2440__u00AC_();
               boolean recoveredValue1241 = ((com.spire.presentation.packages.sprvjja)(recoveredValue1240)).spr_u2508__u2514_();
               if ((recoveredValue1241 ? 1 : 0) == 0) {
                  float recoveredValue1242 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue1243 = (recoveredValue1242 + recoveredValue1220);
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1243;
                  ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
                  com.spire.presentation.packages.sprteja recoveredValue1245 = (com.spire.presentation.packages.sprteja)(this);
                  loopExitrecoveredValue1244: {
            looprecoveredValue1246: while (true) {
                     int recoveredValue1247 = ((com.spire.presentation.packages.sprteja)(recoveredValue1245)).spr_u2019_;
                     int recoveredValue1248 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                     if (recoveredValue1247 >= recoveredValue1248) {
                        
                        break loopExitrecoveredValue1244;
                     } else {
                        java.lang.String recoveredValue1250 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                        int recoveredValue1251 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue1252 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue1253 = (recoveredValue1251 + recoveredValue1252);
                        boolean recoveredValue1254 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1250), (int)(recoveredValue1253));
                        if ((recoveredValue1254 ? 1 : 0) == 0) {
                           
                           break loopExitrecoveredValue1244;
                        } else {
                           int recoveredValue1256 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1257 = (recoveredValue1256 + 1);
                           ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1257;
                           com.spire.presentation.packages.sprteja recoveredValue1258 = (com.spire.presentation.packages.sprteja)(this);
                           recoveredValue1245 = recoveredValue1258;
                           continue looprecoveredValue1246;
                        }
                     }
                  }
                  }
                  return (com.spire.presentation.packages.sprwhja)(recoveredValue1207);
               } else {
                  float recoveredValue1259 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                  float recoveredValue1260 = (recoveredValue1259 + recoveredValue1220);
                  float recoveredValue1261 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                  int recoveredValue1262 = (recoveredValue1260 > recoveredValue1261 ? 1 : recoveredValue1260 == recoveredValue1261 ? 0 : -1);
                  if (recoveredValue1262 <= 0) {
                     float recoveredValue1263 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue1264 = (recoveredValue1263 + recoveredValue1220);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1264;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
                     com.spire.presentation.packages.sprteja recoveredValue1266 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue1265: {
               looprecoveredValue1267: while (true) {
                        int recoveredValue1268 = ((com.spire.presentation.packages.sprteja)(recoveredValue1266)).spr_u2019_;
                        int recoveredValue1269 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue1268 >= recoveredValue1269) {
                           
                           break loopExitrecoveredValue1265;
                        } else {
                           java.lang.String recoveredValue1271 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue1272 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue1273 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1274 = (recoveredValue1272 + recoveredValue1273);
                           boolean recoveredValue1275 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1271), (int)(recoveredValue1274));
                           if ((recoveredValue1275 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue1265;
                           } else {
                              int recoveredValue1277 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue1278 = (recoveredValue1277 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1278;
                              com.spire.presentation.packages.sprteja recoveredValue1279 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue1266 = recoveredValue1279;
                              continue looprecoveredValue1267;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue1207);
                  } else {
                     float recoveredValue1280 = ((com.spire.presentation.packages.sprteja)(this)).spr_u21A0__u232D__uFEFF__u2014_();
                     int recoveredValue1281 = (recoveredValue1280 > 0.0F ? 1 : recoveredValue1280 == 0.0F ? 0 : -1);
                     if (!(recoveredValue1281 <= 0)) {
                        int recoveredValue1282 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                        int recoveredValue1283 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                        int recoveredValue1284 = (recoveredValue1282 + recoveredValue1283);
                        ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_ = recoveredValue1284;
                        return (com.spire.presentation.packages.sprwhja)(null);
                     }
                     float recoveredValue1285 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_;
                     float recoveredValue1286 = (recoveredValue1285 + recoveredValue1220);
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2031_ = recoveredValue1286;
                     ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1077;
                     com.spire.presentation.packages.sprteja recoveredValue1288 = (com.spire.presentation.packages.sprteja)(this);
                     loopExitrecoveredValue1287: {
               looprecoveredValue1289: while (true) {
                        int recoveredValue1290 = ((com.spire.presentation.packages.sprteja)(recoveredValue1288)).spr_u2019_;
                        int recoveredValue1291 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2020_;
                        if (recoveredValue1290 >= recoveredValue1291) {
                           
                           break loopExitrecoveredValue1287;
                        } else {
                           java.lang.String recoveredValue1293 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
                           int recoveredValue1294 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2030_;
                           int recoveredValue1295 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                           int recoveredValue1296 = (recoveredValue1294 + recoveredValue1295);
                           boolean recoveredValue1297 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue1293), (int)(recoveredValue1296));
                           if ((recoveredValue1297 ? 1 : 0) == 0) {
                              
                              break loopExitrecoveredValue1287;
                           } else {
                              int recoveredValue1299 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                              int recoveredValue1300 = (recoveredValue1299 + 1);
                              ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_ = recoveredValue1300;
                              com.spire.presentation.packages.sprteja recoveredValue1301 = (com.spire.presentation.packages.sprteja)(this);
                              recoveredValue1288 = recoveredValue1301;
                              continue looprecoveredValue1289;
                           }
                        }
                     }
                     }
                     return (com.spire.presentation.packages.sprwhja)(recoveredValue1207);
                  }
               }
            }
         }
      }
   }

   private /* synthetic */ AttributedString spr_u2528__u232D__uFEFF__u2014_(String arg0) {
        sprteja sprteja2;
        AttributedString attributedString = new AttributedString(arg0);
        if (arg0.length() == 0) {
            return attributedString;
        }
        if (this.spr_u00B6_ != null) {
            AttributedString attributedString2 = attributedString;
            attributedString2.addAttributes(this.spr_u00B6_, 0, arg0.length());
            return attributedString2;
        }
        sprteja sprteja3 = this;
        sprteja3.spr_u00B6_ = new HashMap<TextAttribute, Object>();
        sprteja3.spr_u00B6_.put(TextAttribute.FONT, this.spr_u00AC_.spr_u21A0__u00AC_());
        if ((sprteja3.spr_u00AC_.spr_u2156__u00AE_() & 4) != 0) {
            this.spr_u00B6_.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        }
        if ((this.spr_u00AC_.spr_u2156__u00AE_() & 8) != 0) {
            this.spr_u00B6_.put(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON);
        }
        sprteja sprteja4 = this;
        if ((this.spr_u00AC_.spr_u2156__u00AE_() & 2) != 0) {
            sprteja4.spr_u00B6_.put(TextAttribute.POSTURE, TextAttribute.POSTURE_OBLIQUE);
            sprteja2 = this;
        } else {
            sprteja4.spr_u00B6_.put(TextAttribute.POSTURE, TextAttribute.POSTURE_REGULAR);
            sprteja2 = this;
        }
        if ((sprteja2.spr_u00AC_.spr_u2156__u00AE_() & 1) != 0) {
            this.spr_u00B6_.put(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD);
        }
        this.spr_u00B6_.put(TextAttribute.CHAR_REPLACEMENT, null);
        this.spr_u00B6_.put(TextAttribute.FAMILY, sprklja.spr_u2542__u233B__uFEFF__u2014_((sprklja)this.spr_u00AC_).getFamily());
        this.spr_u00B6_.put(TextAttribute.JUSTIFICATION, TextAttribute.JUSTIFICATION_FULL);
        this.spr_u00B6_.put(TextAttribute.SIZE, sprklja.spr_u2542__u233B__uFEFF__u2014_((sprklja)this.spr_u00AC_).getSize());
        this.spr_u00B6_.put(TextAttribute.WIDTH, TextAttribute.WIDTH_REGULAR);
        this.spr_u00B6_.put(TextAttribute.RUN_DIRECTION, TextAttribute.RUN_DIRECTION_LTR);
        attributedString.addAttributes(this.spr_u00B6_, 0, arg0.length());
        return attributedString;
    }


   private int spr_u233B__u232D__uFEFF__u2014_(float arg0) {
      com.spire.presentation.packages.sprklja recoveredValue0 = ((com.spire.presentation.packages.sprteja)(this)).spr_u00AC_;
      java.awt.Font recoveredValue1 = com.spire.presentation.packages.sprklja.spr_u2542__u233B__uFEFF__u2014_((com.spire.presentation.packages.sprklja)(recoveredValue0));
      java.awt.font.FontRenderContext recoveredValue2 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2023_;
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
      java.awt.font.GlyphVector recoveredValue4 = ((java.awt.Font)(recoveredValue1)).createGlyphVector((java.awt.font.FontRenderContext)(recoveredValue2), (java.lang.String)(recoveredValue3));
      java.awt.font.GlyphVector recoveredValue5 = recoveredValue4;
      float recoveredValue6 = 0.0F;
      int recoveredValue7 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
      int recoveredValue8 = recoveredValue7;
      float recoveredValue9 = (float)(recoveredValue6);
      int recoveredValue10 = (int)(recoveredValue8);
      int recoveredValue11 = (int)(recoveredValue7);
      looprecoveredValue12: while (true) {
         java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
         int recoveredValue14 = ((java.lang.String)(recoveredValue13)).length();
         if (recoveredValue11 >= recoveredValue14) {
            int recoveredValue15 = (recoveredValue9 > 0.0F ? 1 : recoveredValue9 == 0.0F ? 0 : -1);
            if (recoveredValue15 != 0) {
               java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
               int recoveredValue17 = ((java.lang.String)(recoveredValue16)).length();
               int recoveredValue18 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               int recoveredValue19 = (recoveredValue17 - recoveredValue18);
               return (int)(recoveredValue19);
            } else {
               return (int)(0);
            }
         } else {
            java.lang.String recoveredValue20 = ((com.spire.presentation.packages.sprteja)(this)).spr_u201D_;
            char recoveredValue21 = ((java.lang.String)(recoveredValue20)).charAt((int)(recoveredValue10));
            if (recoveredValue21 != 10) {
               java.awt.font.GlyphMetrics recoveredValue22 = ((java.awt.font.GlyphVector)(recoveredValue5)).getGlyphMetrics((int)(recoveredValue10));
               float recoveredValue23 = ((java.awt.font.GlyphMetrics)(recoveredValue22)).getAdvanceX();
               float recoveredValue24 = recoveredValue23;
               float recoveredValue25 = (recoveredValue9 + recoveredValue24);
               float recoveredValue26 = recoveredValue25;
               int recoveredValue27 = (recoveredValue24 > arg0 ? 1 : recoveredValue24 == arg0 ? 0 : -1);
               if (recoveredValue27 <= 0) {
                  int recoveredValue28 = recoveredValue10 + (1);
                  float recoveredValue29 = (float)(recoveredValue26);
                  int recoveredValue30 = (int)(recoveredValue28);
                  int recoveredValue31 = (int)(recoveredValue28);
                  recoveredValue9 = recoveredValue29;
                  recoveredValue10 = recoveredValue30;
                  recoveredValue11 = recoveredValue31;
                  continue looprecoveredValue12;
               } else {
                  int recoveredValue32 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                  int recoveredValue33 = (recoveredValue10 - recoveredValue32);
                  if (recoveredValue33 >= 0) {
                     int recoveredValue34 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
                     int recoveredValue35 = (recoveredValue10 - recoveredValue34);
                     return (int)(recoveredValue35);
                  } else {
                     return (int)(0);
                  }
               }
            } else {
               int recoveredValue36 = ((com.spire.presentation.packages.sprteja)(this)).spr_u2019_;
               int recoveredValue37 = (recoveredValue10 - recoveredValue36);
               return (int)(recoveredValue37);
            }
         }
      }
   }
}
