package com.spire.presentation.packages;

import java.awt.font.FontRenderContext;

import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.awt.geom.Arc2D.Double;
import java.awt.geom.Ellipse2D.Float;
import java.util.ArrayList;

public final class sprdrja extends sprcgja implements sprkq {
   private boolean spr_u201D_;
   private int spr_u2031_ = 0;

   private sprdrja(spricga shape) {
      super(shape);
      this.spr_u201D_ = false;
      this.spr_u2031_ = 1;
   }

   private sprdrja(GeneralPath path) {
      this(new spricga(path));
   }

   public void spr_u25A9__u2519_/* $VF was: spr▩┙ */(sprgeja sprgeja, float f, float f1) {
      this.spr_u250B__u2519_/* $VF was: spr┋┙ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), f, f1
      );
   }

   public boolean spr_uFE3B__u00A7_/* $VF was: spr︻§ */(int i, int j) {
      return this.spr_u250D__u232E__uFEFF__u2014_/* $VF was: spr┍⌮﻿— */(i, j, null);
   }

   public void spr_u257D__u2519_/* $VF was: spr╽┙ */(sprsuja[] asprsuja) {
      if (asprsuja == null) {
         throw new sprkyja(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c+T2U/H|\u001b8Z5U4O{Y>\u001b5N7W"));
      }

      if (asprsuja.length == 0) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PHj\\c\tiO&\u000evFoGrZ!\teHhGi]&Kc\tcDv]\u007f"));
      }

      if (!this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */() && !this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         if (asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != this.spr_u2156__u2509_/* $VF was: spr⅖┉ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
            || asprsuja[0].spr_u3181_() != this.spr_u2156__u2509_/* $VF was: spr⅖┉ */().spr_u3181_()) {
            this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[0].spr_u3181_());
         }
      } else {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u250F__u2013_/* $VF was: spr┏– */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[0].spr_u3181_());
      }

      int i;
      for (int j = i = 1; j < asprsuja.length; j = i) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[i++].spr_u3181_());
      }
   }

   public void spr_u2508__u3180_/* $VF was: spr┈ㆀ */(int i, int j, int k, int l) {
      this.spr_u2542__u2519_/* $VF was: spr╂┙ */(i, j, k, l);
   }

   public void spr_u2542__u2519_/* $VF was: spr╂┙ */(float f, float f1, float f2, float f3) {
      Float f4 = new Float(f, f1, f2, f3);
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(f4, false);
      this.spr_u201D_ = true;
   }

   public sprsuja[] spr_u258D__u2515_/* $VF was: spr▍┕ */() {
      if (this.spr_u2528__u2519_/* $VF was: spr┨┙ */() < 1) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bZ)Z6^/^)\u001b2H{R5M:W2_"));
      } else {
         return this.spr_u258A__u2515_/* $VF was: spr▊┕ */().spr_u2593__u00A7_/* $VF was: spr▓§ */();
      }
   }

   public void spr_u2547__u233C__uFEFF__u2014_/* $VF was: spr╇⌼﻿— */(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7) {
      java.awt.geom.CubicCurve2D.Float f8 = new java.awt.geom.CubicCurve2D.Float(f, f1, f2, f3, f4, f5, f6, f7);
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(f8, !this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */());
   }

   public void spr_u2512__u2515_/* $VF was: spr┒┕ */() {
      if (new sprmvja(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()).spr_u215F__u253A_/* $VF was: spr⅟┺ */().length > 0) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
      }

      this.spr_u201D_ = true;
   }

   public void spr_u2526__u233E__uFEFF__u2014_/* $VF was: spr┦⌾﻿— */(sprgvja[] asprgvja, float f) {
      if (asprgvja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!Yi@h]u\u000e&JgGhFr\tdL&GsEj"));
      }

      this.spr_u3027__u233C__uFEFF__u2014_/* $VF was: spr〧⌼﻿— */(asprgvja, 0, asprgvja.length - 1, f);
   }

   public void spr_uFE3C__u2519_/* $VF was: spr︼┙ */(float f, float f1, float f2, float f3) {
      java.awt.geom.Line2D.Float f4 = new java.awt.geom.Line2D.Float(f, f1, f2, f3);
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(f4, !this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */());
   }

   public boolean spr_u2524__u233C__uFEFF__u2014_/* $VF was: spr┤⌼﻿— */(sprgvja sprgvja, sprfvja sprfvja) {
      return this.spr_u25A8__u233C__uFEFF__u2014_/* $VF was: spr▨⌼﻿— */(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_(), sprfvja, null);
   }

   public void spr_u253D__u233E__uFEFF__u2014_/* $VF was: spr┽⌾﻿— */(sprsuja[] asprsuja, float f) {
      if (asprsuja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!Yi@h]u\u000e&JgGhFr\tdL&GsEj"));
      }

      this.spr_u257E__u233C__uFEFF__u2014_/* $VF was: spr╾⌼﻿— */(asprsuja, 0, asprsuja.length - 1, f);
   }

   public void spr_u251B__u233C__uFEFF__u2014_/* $VF was: spr┛⌼﻿— */(sprfvja sprfvja) {
      this.spr_u2555__u233E__uFEFF__u2014_/* $VF was: spr╕⌾﻿— */(sprfvja, null);
   }

   public sprdrja(sprsuja[] asprsuja, byte[] abyte, int i) {
      this(new spricga());
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A4__u2046__uFEFF__u2014_/* $VF was: spr▤⁆﻿— */(spricga.spr_u2509__u2042__uFEFF__u2014_/* $VF was: spr┉⁂﻿— */(i));
      this.spr_u2546__u233C__uFEFF__u2014_/* $VF was: spr╆⌼﻿— */(asprsuja, abyte);
   }

   public void spr_u2511__u233C__uFEFF__u2014_/* $VF was: spr┑⌼﻿— */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      this.spr_u2547__u233C__uFEFF__u2014_/* $VF was: spr╇⌼﻿— */(i, j, k, l, i1, j1, k1, l1);
   }

   public void spr_u257E__u233C__uFEFF__u2014_/* $VF was: spr╾⌼﻿— */(sprsuja[] asprsuja, int i, int j, float f) {
      if (asprsuja == null) {
         throw new sprkyja(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c+T2U/H|\u001b8Z5U4O{Y>\u001b5N7W"));
      }

      if (asprsuja.length < 2) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!Yi@h]u\u000e&@u\thFr\tpHj@b"));
      }

      if (j <= 0) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c5N6Y>I\u0014]\b^<V>U/H|\u001b2H{U4O{M:W2_"));
      }

      if (i < 0) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!F`OuLr\u000e&@u\thFr\tpHj@b"));
      }

      if (i + j >= asprsuja.length) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c4]=H>O|\u001b4I{\u001c5N6Y>I\u0014]\b^<V>U/H|\u001b2H{U4O{M:W2_"));
      }

      int k;
      int l;
      float[] afloat1 = new float[l = (k = j + 1) * 2 + 4];
      int k1 = 1;
      float[] afloat = afloat1;
      int i1;
      if ((i1 = i + k) == asprsuja.length) {
         l--;
         i1--;
         k1 = l;
         float f4 = asprsuja[i1].spr_u3181_();
         l--;
         afloat[k1] = f4;
         afloat[l] = asprsuja[i1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      }

      for (int j1 = l; j1 > 0 && i1 >= 0; j1 = l) {
         k1 = --l;
         float f2 = asprsuja[i1].spr_u3181_();
         l--;
         afloat[k1] = f2;
         float f1 = asprsuja[i1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         i1--;
         afloat[l] = f1;
      }

      if (l > 0) {
         afloat[1] = asprsuja[0].spr_u3181_();
         afloat[0] = asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      }

      boolean flag;
      float f3;
      if (!this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */() && !this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         flag = true;
         f3 = f;
      } else {
         flag = false;
         f3 = f;
      }

      this.spr_u21A1__u233E__uFEFF__u2014_/* $VF was: spr↡⌾﻿— */(afloat, flag, f3);
   }

   public void spr_u00B6__u2519_/* $VF was: spr¶┙ */() {
      this.spr_u201D_ = true;
   }

   public void spr_u2595__u2515_/* $VF was: spr▕┕ */(float f, float f1, float f2, float f3, float f4, float f5) {
      Shape shape = null;
      double d0;
      double d4 = d0 = f2 / f3;
      double d1;
      double d2 = spr_u2586__u233E__uFEFF__u2014_/* $VF was: spr▆⌾﻿— */(d1 = d4 * d4, f4);
      double d3 = spr_u2586__u233E__uFEFF__u2014_/* $VF was: spr▆⌾﻿— */(d1, f4 + f5) - d2;
      shape = new Double(f, f1, f2, f3, -d2, -d3, 2);
      sprdrja sprdrja = new sprdrja();
      sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(shape, false);
      sprsuja[] asprsuja = sprdrja.spr_u258D__u2515_/* $VF was: spr▍┕ */();
      byte[] abyte = sprdrja.spr_u203B__u2516_/* $VF was: spr※┖ */();
      sprsuja sprsujax = asprsuja[asprsuja.length - 1];

      for (int i = abyte.length - 1; i >= 1; ) {
         int k = i;
         sprsuja sprsujax__local204_18 = asprsuja[i - 1];
         i--;
         asprsuja[k] = sprsujax__local204_18;
      }

      asprsuja[0] = sprsujax;
      abyte[1] = 1;
      abyte[abyte.length - 1] = -125;
      if (f4 == 0.0F && f5 % 360.0F == 0.0F) {
         asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */((int)(f1 + f3 / 2.0F));
         asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
         asprsuja[asprsuja.length - 1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(new sprdrja(asprsuja, abyte).spr_u21A0__u00AC_/* $VF was: spr↠¬ */(), false);
      this.spr_u201D_ = true;
   }

   public void spr_u2102__u233C__uFEFF__u2014_/* $VF was: sprℂ⌼﻿— */(String s, sprlsja sprlsja, int i, float f, sprgeja sprgeja, sprvjja sprvjja) {
      this.spr_u2515__u233E__uFEFF__u2014_/* $VF was: spr┕⌾﻿— */(
         s,
         sprlsja,
         f,
         i,
         2,
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprgeja.spr_u3181_(),
         sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         sprvjja
      );
   }

   public boolean spr_u2584__u233E__uFEFF__u2014_/* $VF was: spr▄⌾﻿— */(int i, int j, sprfvja sprfvja) {
      return this.spr_u25A8__u233C__uFEFF__u2014_/* $VF was: spr▨⌼﻿— */(i, j, sprfvja, null);
   }

   public void spr_u2158__u233C__uFEFF__u2014_/* $VF was: spr⅘⌼﻿— */(sprsuja[] asprsuja, sprgeja sprgeja) {
      this.spr_u2543__u233C__uFEFF__u2014_/* $VF was: spr╃⌼﻿— */(asprsuja, sprgeja.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), null, 0, 0.25F);
   }

   public int spr_u21C7__u00AC_/* $VF was: spr⇇¬ */() {
      int i;
      if ((i = this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u257F__u2021__uFEFF__u2014_/* $VF was: spr╿‡﻿— */()) != this.spr_u2031_) {
         return this.spr_u2031_;
      } else if (i == 0) {
         return 0;
      } else {
         return i == 1 ? 1 : i;
      }
   }

   public boolean spr_u250C__u233E__uFEFF__u2014_/* $VF was: spr┌⌾﻿— */() {
      if (!this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         return true;
      }

      byte[] abyte = this.spr_u203B__u2516_/* $VF was: spr※┖ */();

      int i;
      for (int j = i = 1; j < abyte.length; j = ++i) {
         if (abyte[i] == 0 && (abyte[i - 1] & 128) == 0) {
            return true;
         }
      }

      return false;
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
   }

   public void spr_u222D__u2013_/* $VF was: spr∭– */(int i) {
      if (i >= 0 && i <= 1) {
         this.spr_u2031_ = i;
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A4__u2046__uFEFF__u2014_/* $VF was: spr▤⁆﻿— */(spricga.spr_u2509__u2042__uFEFF__u2014_/* $VF was: spr┉⁂﻿— */(i));
      } else {
         throw new sprutja("value");
      }
   }

   public void spr_u2154__u2519_/* $VF was: spr⅔┙ */(sprpeja sprpeja, float f, float f1) {
      this.spr_u2595__u2515_/* $VF was: spr▕┕ */(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), f, f1
      );
   }

   public boolean spr_u232B__u232D__uFEFF__u2014_/* $VF was: spr⌫⌭﻿— */(sprgvja sprgvja, sprfrja sprfrja) {
      return this.spr_u250D__u232E__uFEFF__u2014_/* $VF was: spr┍⌮﻿— */(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_(), sprfrja);
   }

   public void spr_u2546__u233C__uFEFF__u2014_/* $VF was: spr╆⌼﻿— */(sprsuja[] asprsuja, byte[] abyte) {
      if (asprsuja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PHj\\c\tiO&\u000ev]u\u000e&JgGhFr\tdL&GsEj"));
      }

      if (abyte == null) {
         throw new sprdmia(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("m:W.^{T=\u001b|O\"K>H|\u001b8Z5U4O{Y>\u001b5N7W"));
      }

      if (asprsuja.length != abyte.length) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PHj\\c\tiO&\u000ev]u\u0007jLhNrA!\tk\\u]&Kc\tcXsHj\trF&\u000erPvLu\u0007jLhNrA!"));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2504_/* $VF was: spr┄ */();
      if (abyte.length > 0 && (abyte[0] & 255 & 7) != 0) {
         abyte[0] = 0;
      }

      int i;
      for (int j = i = 0; j < asprsuja.length; j = ++i) {
         byte[] abyte1;
         switch (abyte[i] & 0xFF & 7) {
            case 0:

               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u250F__u2013_/* $VF was: spr┏– */(asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[i].spr_u3181_());
               abyte1 = abyte;
               break;
            case 1:
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[i].spr_u3181_());
               abyte1 = abyte;
               break;
            case 3:
               if (i + 2 >= asprsuja.length || (abyte[i + 1] & 255 & 7) != 3 || (abyte[i + 2] & 255 & 7) != 3) {
                  sprsuja[] asprsuja1 = new sprsuja[0];
                  boolean flag = true;
                  byte[] abyte2 = new byte[0];
                  boolean flag1 = true;
                  this.spr_u2546__u233C__uFEFF__u2014_/* $VF was: spr╆⌼﻿— */(asprsuja1, abyte2);
                  return;
               }

               float f = asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f1 = asprsuja[i++].spr_u3181_();
               float f2 = asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f3 = asprsuja[i++].spr_u3181_();
               float f4 = asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f5 = asprsuja[i].spr_u3181_();
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u21C6__u2019_/* $VF was: spr⇆’ */(f, f1, f2, f3, f4, f5);
            case 2:
            default:
               abyte1 = abyte;
         }

         if ((abyte1[i] & 255 & 128) != 0) {
            this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
         }

         if ((abyte[i] & 255 & 4) != 0) {
            this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
         }

         if (i == asprsuja.length - 1 && asprsuja.length == abyte.length - 1) {
            if ((abyte[i + 1] & 255 & 128) != 0) {
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
            }

            if ((abyte[i + 1] & 255 & 4) != 0) {
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
            }
         }

         if ((abyte[i] & 255 & 32) != 0) {
            this.spr_u222C__u2042__uFEFF__u2014_/* $VF was: spr∬⁂﻿— */();
         }
      }
   }

   public void spr_u2588__u233C__uFEFF__u2014_/* $VF was: spr█⌼﻿— */(float f, float f1, float f2, float f3) {
      if (f2 > 0.0F && f3 > 0.0F) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u250F__u2013_/* $VF was: spr┏– */(f, f1);
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(f + f2, f1);
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(f + f2, f1 + f3);
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(f, f1 + f3);
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
         this.spr_u201D_ = true;
      }
   }

   public void spr_u2582__u233E__uFEFF__u2014_/* $VF was: spr▂⌾﻿— */(sprpeja sprpeja, float f, float f1) {
      this.spr_u2538__u233E__uFEFF__u2014_/* $VF was: spr┸⌾﻿— */(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), f, f1
      );
   }

   public boolean spr_u00A9__u233E__uFEFF__u2014_/* $VF was: spr©⌾﻿— */() {
      if (this.spr_u2528__u2519_/* $VF was: spr┨┙ */() == 0) {
         return false;
      }

      if (this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         return true;
      }

      byte[] abyte = this.spr_u203B__u2516_/* $VF was: spr※┖ */();

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if ((abyte[i] & 128) != 0) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_u232B__u233E__uFEFF__u2014_/* $VF was: spr⌫⌾﻿— */() {
      if (!this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         return false;
      }

      byte[] abyte = this.spr_u203B__u2516_/* $VF was: spr※┖ */();
      sprsuja[] asprsuja = this.spr_u258D__u2515_/* $VF was: spr▍┕ */();
      int i = 0;

      int j;
      for (int i1 = j = 0; i1 < abyte.length; i1 = ++j) {
         if ((abyte[j] & 128) != 0) {
            int k;
            if (j - i >= 2) {
               for (int l = k = i; l + 2 <= j; l = ++k) {
                  if (!sprudga.spr_u2554__u2046__uFEFF__u2014_/* $VF was: spr╔⁆﻿— */(asprsuja[k], asprsuja[k + 1], asprsuja[k + 2], 0.499F)) {
                     return true;
                  }
               }
            }

            i = j + 1;
         }
      }

      return false;
   }

   public int spr_u2528__u2519_/* $VF was: spr┨┙ */() {
      return this.spr_u258A__u2515_/* $VF was: spr▊┕ */().spr_u2593__u00A7_/* $VF was: spr▓§ */().length;
   }

   public void spr_u2595__u233C__uFEFF__u2014_/* $VF was: spr▕⌼﻿— */(sprsuja[] asprsuja) {
      if (asprsuja == null) {
         throw new sprkyja("points");
      }

      if (asprsuja.length >= 4 && asprsuja.length % 3 == 1) {
         this.spr_u2547__u233C__uFEFF__u2014_/* $VF was: spr╇⌼﻿— */(
            asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprsuja[0].spr_u3181_(),
            asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprsuja[1].spr_u3181_(),
            asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprsuja[2].spr_u3181_(),
            asprsuja[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprsuja[3].spr_u3181_()
         );

         byte b0;
         for (byte b1 = b0 = 4; b1 < asprsuja.length; b1 = b0) {
            spricga spricga = this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
            float f = asprsuja[b0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            float f1 = asprsuja[b0].spr_u3181_();
            float f2 = asprsuja[b0 + 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            float f3 = asprsuja[b0 + 1].spr_u3181_();
            float f4 = asprsuja[b0 + 2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            int i = b0 + 2;
            b0 += 3;
            spricga.spr_u21C6__u2019_/* $VF was: spr⇆’ */(f, f1, f2, f3, f4, asprsuja[i].spr_u3181_());
         }
      } else {
         throw new sprquha("points");
      }
   }

   public void spr_u2511__u233E__uFEFF__u2014_/* $VF was: spr┑⌾﻿— */(sprsuja[] asprsuja, sprgeja sprgeja, sprfqja sprfqja) {
      this.spr_u2543__u233C__uFEFF__u2014_/* $VF was: spr╃⌼﻿— */(asprsuja, sprgeja.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprfqja, 0, 0.25F);
   }

      public com.spire.presentation.packages.sprgeja spr_u2526__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprfqja arg0, com.spire.presentation.packages.sprfvja arg1) {
      com.spire.presentation.packages.sprgeja recoveredValue3 = new com.spire.presentation.packages.sprgeja((java.awt.geom.RectangularShape)((((com.spire.presentation.packages.sprhbja)((com.spire.presentation.packages.sprhbja.spr_u201D_))).getBounds())));
      com.spire.presentation.packages.sprgeja recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprgeja recoveredValue8 = new com.spire.presentation.packages.sprgeja((java.awt.geom.RectangularShape)((((com.spire.presentation.packages.spricga)((((com.spire.presentation.packages.sprdrja)(this)).spr_u21A0__u00AC_()))).getBounds2D())));
      com.spire.presentation.packages.sprgeja recoveredValue9 = recoveredValue8;
      float recoveredValue10 = ((com.spire.presentation.packages.sprgeja)(recoveredValue8)).spr_u2546__uFEFF__u2014_();
      float recoveredValue11 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
      int recoveredValue12 = (recoveredValue10 < recoveredValue11 ? -1 : recoveredValue10 == recoveredValue11 ? 0 : 1);
      if (recoveredValue12 <= 0) {
         com.spire.presentation.packages.sprgeja recoveredValue13 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u215C__u2530_();
         return (com.spire.presentation.packages.sprgeja)(recoveredValue13);
      } else {
         float recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(recoveredValue9)).spr_u3181_();
         float recoveredValue15 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u3181_();
         int recoveredValue16 = (recoveredValue14 < recoveredValue15 ? -1 : recoveredValue14 == recoveredValue15 ? 0 : 1);
         if (recoveredValue16 <= 0) {
            com.spire.presentation.packages.sprgeja recoveredValue17 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u215C__u2530_();
            return (com.spire.presentation.packages.sprgeja)(recoveredValue17);
         } else {
            float recoveredValue18 = ((com.spire.presentation.packages.sprgeja)(recoveredValue9)).spr_u222B__u00AC_();
            float recoveredValue19 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u222B__u00AC_();
            int recoveredValue20 = (recoveredValue18 > recoveredValue19 ? 1 : recoveredValue18 == recoveredValue19 ? 0 : -1);
            if (recoveredValue20 >= 0) {
               com.spire.presentation.packages.sprgeja recoveredValue21 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u215C__u2530_();
               return (com.spire.presentation.packages.sprgeja)(recoveredValue21);
            } else {
               float recoveredValue22 = ((com.spire.presentation.packages.sprgeja)(recoveredValue9)).spr_u2525__uFEFF__u2014_();
               float recoveredValue23 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u2525__uFEFF__u2014_();
               int recoveredValue24 = (recoveredValue22 > recoveredValue23 ? 1 : recoveredValue22 == recoveredValue23 ? 0 : -1);
               if (!(recoveredValue24 < 0)) {
                  com.spire.presentation.packages.sprgeja recoveredValue25 = ((com.spire.presentation.packages.sprgeja)(recoveredValue4)).spr_u215C__u2530_();
                  return (com.spire.presentation.packages.sprgeja)(recoveredValue25);
               }
               com.spire.presentation.packages.sprgeja recoveredValue26 = this.spr_u2534__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprfqja)(arg0), (com.spire.presentation.packages.sprfvja)(arg1));
               return (com.spire.presentation.packages.sprgeja)(recoveredValue26);
            }
         }
      }
   }


   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2504_/* $VF was: spr┄ */();
   }

   public boolean spr_u25A8__u233C__uFEFF__u2014_/* $VF was: spr▨⌼﻿— */(int i, int j, sprfvja sprfvja, sprfrja sprfrja) {
      return this.spr_u253C__u233E__uFEFF__u2014_/* $VF was: spr┼⌾﻿— */(i, j, sprfvja, sprfrja);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprdrja sprdrja = new sprdrja((spricga)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      sprdrja.spr_u2031_ = this.spr_u2031_;
      sprdrja.spr_u201D_ = this.spr_u201D_;
      return sprdrja;
   }

   public sprdrja[] spr_u00AC__u233E__uFEFF__u2014_/* $VF was: spr¬⌾﻿— */(boolean i) {
      sprmvja sprmvja;
      if ((sprmvja = this.spr_u258A__u2515_/* $VF was: spr▊┕ */()).spr_u2593__u00A7_/* $VF was: spr▓§ */().length < 2) {
         sprdrja[] asprdrja1 = new sprdrja[1];
         boolean flag = true;
         asprdrja1[0] = (sprdrja)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         return asprdrja1;
      }

      byte[] abyte;
      int[] aint2 = new int[(abyte = sprmvja.spr_u215F__u253A_/* $VF was: spr⅟┺ */()).length];
      byte b0 = 1;
      int[] aint = aint2;
      int j = 0;

      int k;
      for (int k1 = k = 0; k1 < abyte.length; k1 = ++k) {
         if (abyte[k] == 0) {
            aint[j++] = k;
         }
      }

      if (j == 1) {
         sprdrja[] asprdrja = new sprdrja[1];
         
         asprdrja[0] = (sprdrja)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         return asprdrja;
      }

      sprsuja[] asprsuja1 = sprmvja.spr_u2593__u00A7_/* $VF was: spr▓§ */();
      ArrayList arraylist = new ArrayList();

      int l;
      for (int l1 = l = 0; l1 < j; l1 = ++l) {
         int i2;
         int[] aint1;
         if (l == j - 1) {
            i2 = abyte.length;
            aint1 = aint;
         } else {
            i2 = aint[l + 1];
            aint1 = aint;
         }

         int i1;
         byte[] abyte2 = new byte[i1 = i2 - aint1[l]];
         
         byte[] abyte1 = abyte2;
         sprsuja[] asprsuja2 = new sprsuja[i1];
         
         sprsuja[] asprsuja = asprsuja2;

         int j1;
         for (int j2 = j1 = 0; j2 < i1; j2 = j1) {
            asprsuja[j1] = asprsuja1[aint[l] + j1].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            int l2 = aint[l];
            int k2 = j1;
            b0 = abyte[l2 + j1];
            j1++;
            abyte1[k2] = b0;
         }

         sprdrja sprdrja = new sprdrja(asprsuja, abyte1);
         if (i) {
            throw new sprrdia();
         }

         arraylist.add(sprdrja);
      }

      sprdrja[] asprdrja2 = new sprdrja[arraylist.size()];
      boolean flag1 = true;
      return (sprdrja[])arraylist.toArray(asprdrja2);
   }

   public void spr_u253B__u233E__uFEFF__u2014_/* $VF was: spr┻⌾﻿— */(sprgvja[] asprgvja) {
      this.spr_u2526__u233E__uFEFF__u2014_/* $VF was: spr┦⌾﻿— */(asprgvja, 0.5F);
   }

   public void spr_u3020__u2519_/* $VF was: spr〠┙ */(sprsuja[] asprsuja) {
      if (asprsuja == null) {
         throw new sprkyja("points");
      }

      if (asprsuja.length < 3) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("r5M:W2_{K:I:V>O>I{N(^?\u0015"));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u250F__u2013_/* $VF was: spr┏– */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[0].spr_u3181_());
      int i;
      int j = i = 1;

      while (true) {
         if (j >= asprsuja.length) {
            break;
         }

         if (asprsuja.length > 3 && i == asprsuja.length - 1 && asprsuja[i].equals(asprsuja[0])) {
            break;
         }

         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(asprsuja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja[i++].spr_u3181_());
         j = i;
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
      this.spr_u201D_ = true;
   }

   public void spr_u222C__u2042__uFEFF__u2014_/* $VF was: spr∬⁂﻿— */() {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u222C__u2042__uFEFF__u2014_/* $VF was: spr∬⁂﻿— */();
   }

   public boolean spr_u2593__u2042__uFEFF__u2014_/* $VF was: spr▓⁂﻿— */() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2593__u2042__uFEFF__u2014_/* $VF was: spr▓⁂﻿— */();
   }

   public boolean spr_u00AE__u00B6_/* $VF was: spr®¶ */(sprsuja sprsuja) {
      return this.spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), null);
   }

   public void spr_u21A0__u233E__uFEFF__u2014_/* $VF was: spr↠⌾﻿— */(String s, sprlsja sprlsja, int i, float f, sprpeja sprpeja, sprvjja sprvjja) {
      this.spr_u2515__u233E__uFEFF__u2014_/* $VF was: spr┕⌾﻿— */(
         s,
         sprlsja,
         f,
         i,
         2,
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprpeja.spr_u3181_(),
         sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         sprvjja
      );
   }

   public void spr_u2555__u233E__uFEFF__u2014_/* $VF was: spr╕⌾﻿— */(sprfvja sprfvja, sprfqja sprfqja) {
      this.spr_u2243__u233E__uFEFF__u2014_/* $VF was: spr≃⌾﻿— */(sprfvja, sprfqja, 0.6666667F);
   }

   public sprdrja(int i) {
      this(new spricga());
      if (i == 0 || i == 1) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A4__u2046__uFEFF__u2014_/* $VF was: spr▤⁆﻿— */(spricga.spr_u2509__u2042__uFEFF__u2014_/* $VF was: spr┉⁂﻿— */(i));
      }

      this.spr_u2031_ = i;
   }

   public boolean spr_u00AC__u00B6_/* $VF was: spr¬¶ */(sprgvja sprgvja) {
      return this.spr_u250D__u232E__uFEFF__u2014_/* $VF was: spr┍⌮﻿— */(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_(), null);
   }

   public sprgeja spr_u00A7__u233E__uFEFF__u2014_/* $VF was: spr§⌾﻿— */(sprfqja sprfqja) {
      return this.spr_u2526__u233C__uFEFF__u2014_/* $VF was: spr┦⌼﻿— */(sprfqja, null);
   }

   public sprsuja spr_u2156__u2509_/* $VF was: spr⅖┉ */() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2156__u2509_/* $VF was: spr⅖┉ */();
   }

   public void spr_u2585__u233C__uFEFF__u2014_/* $VF was: spr▅⌼﻿— */(sprpeja sprpeja) {
      this.spr_u2508__u3180_/* $VF was: spr┈ㆀ */(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public void spr_u2546__u233E__uFEFF__u2014_/* $VF was: spr╆⌾﻿— */(sprdrja sprdrja, boolean i) {
      if (sprdrja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!HbMoGayg]n\u000e&JgGhFr\tdL&GsEj"));
      }

      if (this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */()
         || this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()
         || sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         i = false;
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */(), (boolean)i);
   }

   public boolean spr_u2154__u233C__uFEFF__u2014_/* $VF was: spr⅔⌼﻿— */(sprsuja sprsuja, sprfvja sprfvja, sprfrja sprfrja) {
      return this.spr_u253C__u233E__uFEFF__u2014_/* $VF was: spr┼⌾﻿— */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), sprfvja, sprfrja);
   }

   public void spr_u232D__u2519_/* $VF was: spr⌭┙ */() {
      if (this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2156__u2509_/* $VF was: spr⅖┉ */() != null) {
         spricga spricgax;
         spricga spricgax__local698_18 = spricgax = this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
         spricgax__local698_18.spr_u232D__u2519_/* $VF was: spr⌭┙ */();
         if (!spricgax__local698_18.spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
            spricgax__local698_18.spr_u252B__u00AE_/* $VF was: spr┫® */();
         }

         this.spr_u201D_ = true;
      }
   }

   public void spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja sprfqja) {
      if (sprfqja == null) {
         throw new sprkyja("matrix");
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u251E__u2046__uFEFF__u2014_/* $VF was: spr┞⁆﻿— */(sprfqja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   public void spr_u251B__u233E__uFEFF__u2014_/* $VF was: spr┛⌾﻿— */(String s, sprlsja sprlsja, int i, float f, sprsuja sprsuja, sprvjja sprvjja) {
      this.spr_u2515__u233E__uFEFF__u2014_/* $VF was: spr┕⌾﻿— */(
         s,
         sprlsja,
         f,
         i,
         2,
         sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprsuja.spr_u3181_(),
         java.lang.Float.POSITIVE_INFINITY,
         java.lang.Float.POSITIVE_INFINITY,
         sprvjja
      );
   }

   public void spr_u2543__u233C__uFEFF__u2014_/* $VF was: spr╃⌼﻿— */(sprsuja[] asprsuja, sprgeja sprgeja, sprfqja sprfqja, int i, float f) {
      if (asprsuja == null) {
         throw new sprkyja(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("?^(O\u000bT2U/H"));
      }

      if (asprsuja.length < 1) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("McZryi@h]u"));
      }

      int j;
      if ((j = this.spr_u2528__u2519_/* $VF was: spr┨┙ */()) != 0) {
         if ((i == 0 || i == 1) && j != 1) {
            if (!(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 0.0F)) {
               if (sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 0.0F) {
                  return;
               }

               if (sprgeja.spr_u250A__u2013_/* $VF was: spr┊– */()) {
                  this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u21A1__u2042__uFEFF__u2014_/* $VF was: spr↡⁂﻿— */();
                  return;
               }

               if (asprsuja.length < 3) {
                  this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2031__u203B__uFEFF__u2014_/* $VF was: spr‱※﻿— */();
                  if (sprfqja != null) {
                     this.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja);
                  }

                  return;
               }

               sprsuja[] asprsuja1 = asprsuja;
               if (asprsuja.length >= 3) {
                  asprsuja1 = sprudga.spr_u252E__u2046__uFEFF__u2014_/* $VF was: spr┮⁆﻿— */(asprsuja[0], asprsuja[1], asprsuja[2]);
               }

               sprsuja[] asprsuja3;
               sprsuja[] asprsuja4 = asprsuja3 = sprudga.spr_u215C__u2020__uFEFF__u2014_/* $VF was: spr⅜†﻿— */(asprsuja1[0], asprsuja1[1], asprsuja1[2], asprsuja1[3]);
               double d0 = sprudga.spr_u2547__u2046__uFEFF__u2014_/* $VF was: spr╇⁆﻿— */(asprsuja4[0], asprsuja3[1]);
               double d1 = sprudga.spr_u2547__u2046__uFEFF__u2014_/* $VF was: spr╇⁆﻿— */(asprsuja4[1], asprsuja3[2]);
               double d2 = sprudga.spr_u25D1__u2020__uFEFF__u2014_/* $VF was: spr◑†﻿— */(asprsuja3[0], asprsuja3[1]);
               double d3 = sprudga.spr_u25D1__u2020__uFEFF__u2014_/* $VF was: spr◑†﻿— */(asprsuja4[0], asprsuja3[3]);
               sprgeja sprgejax = new sprgeja();
               float f2 = (float)this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds2D().getX();
               float f3 = (float)this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds2D().getY();
               float f4;
               sprdrja sprdrjaxx;
               if ((float)this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds2D().getWidth() == 0.0F) {
                  f4 = 1.0F;
                  sprdrjaxx = this;
               } else {
                  f4 = (float)this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds2D().getWidth();
                  sprdrjaxx = this;
               }

               sprgejax = new sprgeja(
                  f2,
                  f3,
                  f4,
                  (float)sprdrjaxx.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds2D().getHeight() == 0.0F
                     ? 1.0F
                     : (float)this.spr_u2582__u2520_/* $VF was: spr▂┠ */().getBounds2D().getHeight()
               );
               sprgeja sprgejaxx = sprgejax.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
               sprdrja sprdrjax;
               sprdrja sprdrjaxx__local796_24 = sprdrjax = new sprdrja();
               sprdrjaxx__local796_24.spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgejaxx);
               sprfqja sprfqjax;
               sprfqja sprfqjaxx = sprfqjax = new sprfqja();
               double d4 = sprgejaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               double d5 = sprgejaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               sprfqjax.spr_u2539__u2520_/* $VF was: spr┹┠ */((float)(1.0 / d4), (float)(1.0 / d5));
               sprdrjaxx__local796_24.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqjaxx);
               sprfqja sprfqjaxxx = new sprfqja();
               sprfqjaxxx.spr_u252F__u00A9_/* $VF was: spr┯© */(-((float)(sprgejaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * 1.0F / d4)), -((float)(sprgejaxx.spr_u3181_() * 1.0F / d5)));
               sprfqjaxxx.spr_u252F__u00A9_/* $VF was: spr┯© */(-(-sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * 1.0F), -(-sprgeja.spr_u3181_() * 1.0F));
               sprdrjaxx__local796_24.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqjaxxx);
               sprsuja[] asprsuja2 = this.spr_u258D__u2515_/* $VF was: spr▍┕ */();
               if (i == 0) {
                  int l;
                  for (int j1 = l = 0; j1 < asprsuja2.length; j1 = l) {
                     int k1 = l;
                     sprsuja sprsuja = sprfega.spr_u2159__u2020__uFEFF__u2014_/* $VF was: spr⅙†﻿— */(
                        sprdrjax.spr_u251C__u233C__uFEFF__u2014_/* $VF was: spr├⌼﻿— */(), asprsuja3[0], d0, d1, d2, d3, asprsuja2[l]
                     );
                     l++;
                     asprsuja2[k1] = sprsuja;
                  }

                  this.spr_u2546__u233C__uFEFF__u2014_/* $VF was: spr╆⌼﻿— */(asprsuja2, this.spr_u203B__u2516_/* $VF was: spr※┖ */());
                  this.spr_u2593__u233C__uFEFF__u2014_/* $VF was: spr▓⌼﻿— */(sprfqja, !(f < 0.0F) && !(f > 1.0F) ? f : 0.5F);
                  return;
               }

               asprsuja2 = this.spr_u258D__u2515_/* $VF was: spr▍┕ */();
               f2 = sprdrjax.spr_u251C__u233C__uFEFF__u2014_/* $VF was: spr├⌼﻿— */().spr_u2580__u2509_/* $VF was: spr▀┉ */();
               f3 = sprdrjax.spr_u251C__u233C__uFEFF__u2014_/* $VF was: spr├⌼﻿— */().spr_u250E__u250A_/* $VF was: spr┎┊ */();
               f4 = sprdrjax.spr_u251C__u233C__uFEFF__u2014_/* $VF was: spr├⌼﻿— */().spr_u2109__u2513_/* $VF was: spr℉┓ */();
               float f1 = sprdrjax.spr_u251C__u233C__uFEFF__u2014_/* $VF was: spr├⌼﻿— */().spr_u2518__u250A_/* $VF was: spr┘┊ */();
               float[] afloat = new float[8];
               boolean flag = true;
               afloat[0] = asprsuja3[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat[1] = asprsuja3[0].spr_u3181_();
               afloat[2] = asprsuja3[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat[3] = asprsuja3[1].spr_u3181_();
               afloat[4] = asprsuja3[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat[5] = asprsuja3[2].spr_u3181_();
               afloat[6] = asprsuja3[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               afloat[7] = asprsuja3[3].spr_u3181_();
               sprfzfa sprfzfa = new sprfzfa(f2, f3, f4, f1, afloat);

               int k;
               for (int i1 = k = 0; i1 < asprsuja2.length; i1 = k) {
                  int l1 = k;
                  sprsuja sprsujax = sprfzfa.spr_u2446__u250C_/* $VF was: spr⑆┌ */(asprsuja2[k]);
                  k++;
                  asprsuja2[l1] = sprsujax;
               }

               this.spr_u2546__u233C__uFEFF__u2014_/* $VF was: spr╆⌼﻿— */(asprsuja2, this.spr_u203B__u2516_/* $VF was: spr※┖ */());
               if (sprfqja != null) {
                  this.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja);
               }

               this.spr_u2593__u233C__uFEFF__u2014_/* $VF was: spr▓⌼﻿— */(new sprfqja(), !(f < 0.0F) && !(f > 1.0F) ? f : 0.5F);
            }
         } else {
            this.spr_u2504_/* $VF was: spr┄ */();
         }
      }
   }

   public sprdrja() {
      this(0);
   }

   public byte[] spr_u203B__u2516_/* $VF was: spr※┖ */() {
      if (this.spr_u258A__u2515_/* $VF was: spr▊┕ */().spr_u215F__u253A_/* $VF was: spr⅟┺ */().length < 1) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bZ)Z6^/^)\u001b2H{R5M:W2_"));
      } else {
         return this.spr_u258A__u2515_/* $VF was: spr▊┕ */().spr_u215F__u253A_/* $VF was: spr⅟┺ */();
      }
   }

   public void spr_u2527__u233E__uFEFF__u2014_/* $VF was: spr┧⌾﻿— */(sprgvja[] asprgvja) {
      if (asprgvja == null) {
         throw new sprkyja("points");
      }

      if (asprgvja.length >= 4 && asprgvja.length % 3 == 1) {
         this.spr_u2511__u233C__uFEFF__u2014_/* $VF was: spr┑⌼﻿— */(
            asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprgvja[0].spr_u3181_(),
            asprgvja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprgvja[1].spr_u3181_(),
            asprgvja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprgvja[2].spr_u3181_(),
            asprgvja[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            asprgvja[3].spr_u3181_()
         );
      } else {
         throw new sprquha("points");
      }
   }

   public sprgeja spr_u251C__u233C__uFEFF__u2014_/* $VF was: spr├⌼﻿— */() {
      return this.spr_u2526__u233C__uFEFF__u2014_/* $VF was: spr┦⌼﻿— */(null, null);
   }

   public void spr_u251D__u2519_/* $VF was: spr┝┙ */(sprgvja[] asprgvja) {
      if (asprgvja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!Yi@h]u\u000e&JgGhFr\tdL&GsEj"));
      }

      if (asprgvja.length == 0) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("m:W.^{T=\u001b|K4R5O(\u001c{X:U5T/\u001b9^{^6K/B"));
      }

      if (!this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */() && !this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         if (asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != this.spr_u2156__u2509_/* $VF was: spr⅖┉ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
            || asprgvja[0].spr_u3181_() != this.spr_u2156__u2509_/* $VF was: spr⅖┉ */().spr_u3181_()) {
            this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprgvja[0].spr_u3181_());
         }
      } else {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u250F__u2013_/* $VF was: spr┏– */(asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprgvja[0].spr_u3181_());
      }

      int i;
      for (int j = i = 1; j < asprgvja.length; j = i) {
         spricga spricga = this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
         float f = asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         sprgvja sprgvja = asprgvja[i];
         i++;
         spricga.spr_u2243__u00A9_/* $VF was: spr≃© */(f, sprgvja.spr_u3181_());
      }
   }

   public void spr_u2157__u2519_/* $VF was: spr⅗┙ */(sprsuja[] asprsuja) {
      this.spr_u253D__u233E__uFEFF__u2014_/* $VF was: spr┽⌾﻿— */(asprsuja, 0.5F);
   }

   public void spr_u251A__u233E__uFEFF__u2014_/* $VF was: spr┚⌾﻿— */(sprgvja[] asprgvja) {
      this.spr_u2538__u233C__uFEFF__u2014_/* $VF was: spr┸⌼﻿— */(asprgvja, 0.5F);
   }

   public boolean spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(float f, float f1, sprfrja sprfrja) {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().contains(Math.round(f), Math.round(f1));
   }

   public void spr_u2592__u233C__uFEFF__u2014_/* $VF was: spr▒⌼﻿— */(int i, int j, int k, int l) {
      this.spr_uFE3C__u2519_/* $VF was: spr︼┙ */(i, j, k, l);
   }

   public void spr_u2538__u233E__uFEFF__u2014_/* $VF was: spr┸⌾﻿— */(int i, int j, int k, int l, float f, float f1) {
      this.spr_u250B__u2519_/* $VF was: spr┋┙ */(i, j, k, l, f, f1);
   }

   public void spr_u2593__u233C__uFEFF__u2014_/* $VF was: spr▓⌼﻿— */(sprfqja sprfqja, float f) {
      AffineTransform affinetransform = null;
      if (sprfqja != null) {
         affinetransform = sprfqja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
      }

      if (this.spr_u2593__u2042__uFEFF__u2014_/* $VF was: spr▓⁂﻿— */()) {
         this.spr_u2581__u233C__uFEFF__u2014_/* $VF was: spr▁⌼﻿— */((sprlbga)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().getPathIterator(affinetransform, f));
      }
   }

      public void spr_u2156__u2515_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2, com.spire.presentation.packages.sprsuja arg3) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue4 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u2546__uFEFF__u2014_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u3181_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u2546__uFEFF__u2014_();
      float recoveredValue7 = ((com.spire.presentation.packages.sprsuja)(arg3)).spr_u3181_();
      ((com.spire.presentation.packages.sprdrja)(this)).spr_u2547__u233C__uFEFF__u2014_((float)(recoveredValue0), (float)(recoveredValue1), (float)(recoveredValue2), (float)(recoveredValue3), (float)(recoveredValue4), (float)(recoveredValue5), (float)(recoveredValue6), (float)(recoveredValue7));
      return;
   }


   public void spr_u252B__u233C__uFEFF__u2014_/* $VF was: spr┫⌼﻿— */(sprsuja[] asprsuja) {
      this.spr_u222D__u233E__uFEFF__u2014_/* $VF was: spr∭⌾﻿— */(asprsuja, 0.5F);
   }

   public void spr_u2242__u233E__uFEFF__u2014_/* $VF was: spr≂⌾﻿— */(sprfqja sprfqja) {
      this.spr_u2593__u233C__uFEFF__u2014_/* $VF was: spr▓⌼﻿— */(sprfqja, 0.25F);
   }

      public void spr_u2018__u3180_(com.spire.presentation.packages.sprgvja arg0, com.spire.presentation.packages.sprgvja arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u3181_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u3181_();
      ((com.spire.presentation.packages.sprdrja)(this)).spr_u2592__u233C__uFEFF__u2014_((int)(recoveredValue0), (int)(recoveredValue1), (int)(recoveredValue2), (int)(recoveredValue3));
      return;
   }


   public sprdrja(sprsuja[] asprsuja, byte[] abyte) {
      this(asprsuja, abyte, 0);
   }

   public boolean spr_u253C__u233E__uFEFF__u2014_/* $VF was: spr┼⌾﻿— */(float f, float f1, sprfvja sprfvja, sprfrja sprfrja) {
      if (sprfvja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("vLh"));
      } else {
         return spr_u00B6__u233E__uFEFF__u2014_/* $VF was: spr¶⌾﻿— */(this, f, f1, sprfvja, sprfrja);
      }
   }

   public void spr_u3027__u233C__uFEFF__u2014_/* $VF was: spr〧⌼﻿— */(sprgvja[] asprgvja, int i, int j, float f) {
      if (asprgvja == null) {
         throw new sprkyja(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c+T2U/H|\u001b8Z5U4O{Y>\u001b5N7W"));
      }

      if (asprgvja.length < 2) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!Yi@h]u\u000e&@u\thFr\tpHj@b"));
      }

      if (j <= 0) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c5N6Y>I\u0014]\b^<V>U/H|\u001b2H{U4O{M:W2_"));
      }

      if (i < 0) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!F`OuLr\u000e&@u\thFr\tpHj@b"));
      }

      if (i + j >= asprgvja.length) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c4]=H>O|\u001b4I{\u001c5N6Y>I\u0014]\b^<V>U/H|\u001b2H{U4O{M:W2_"));
      }

      int k;
      int l;
      float[] afloat1 = new float[l = (k = j + 1) * 2 + 4];
      int k1 = 1;
      float[] afloat = afloat1;
      int i1;
      if ((i1 = i + k) == asprgvja.length) {
         l--;
         i1--;
         k1 = l;
         float f4 = asprgvja[i1].spr_u3181_();
         l--;
         afloat[k1] = f4;
         afloat[l] = asprgvja[i1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      }

      for (int j1 = l; j1 > 0 && i1 >= 0; j1 = l) {
         k1 = --l;
         float f2 = asprgvja[i1].spr_u3181_();
         l--;
         afloat[k1] = f2;
         float f1 = asprgvja[i1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         i1--;
         afloat[l] = f1;
      }

      if (l > 0) {
         afloat[1] = asprgvja[0].spr_u3181_();
         afloat[0] = asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      }

      boolean flag;
      float f3;
      if (!this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */() && !this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         flag = true;
         f3 = f;
      } else {
         flag = false;
         f3 = f;
      }

      this.spr_u21A1__u233E__uFEFF__u2014_/* $VF was: spr↡⌾﻿— */(afloat, flag, f3);
   }

   public int spr_u2523__u232E__uFEFF__u2014_/* $VF was: spr┣⌮﻿— */() {
      int i = 0;
      PathIterator pathiterator;
      if ((pathiterator = this.getPathIterator(null)) != null) {
         PathIterator pathiterator1 = pathiterator;

         while (!pathiterator1.isDone()) {
            i++;
            pathiterator1 = pathiterator;
            pathiterator.next();
         }
      }

      return i;
   }

   public sprmvja spr_u258A__u2515_/* $VF was: spr▊┕ */() {
      return new sprmvja(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   public boolean spr_u2585__u233E__uFEFF__u2014_/* $VF was: spr▅⌾﻿— */(sprgvja sprgvja, sprfvja sprfvja, sprfrja sprfrja) {
      return this.spr_u25A8__u233C__uFEFF__u2014_/* $VF was: spr▨⌼﻿— */(sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgvja.spr_u3181_(), sprfvja, sprfrja);
   }

   public static double spr_u2586__u233E__uFEFF__u2014_/* $VF was: spr▆⌾﻿— */(double d0, double d1) {
      double d2 = Math.tan(Math.toRadians(d1));
      double d3 = Math.toDegrees(Math.acos(1.0 / Math.sqrt(d0 * (d2 * d2) + 1.0)));
      double d5;
      switch (Math.abs((int)d1) / 90 & 3) {
         case 1:

            d3 = 180.0 - d3;
            d5 = d1;
            break;
         case 2:
            d3 += 180.0;
            d5 = d1;
            break;
         case 3:
            d3 = 360.0 - d3;
         default:
            d5 = d1;
      }

      if (d5 < 0.0) {
         d3 = -d3;
      }

      double d4;
      return d4 = d3 + (int)d1 / 360 * 360;
   }

   public void spr_u2502__u233E__uFEFF__u2014_/* $VF was: spr│⌾﻿— */(sprsuja[] asprsuja, sprgeja sprgeja, sprfqja sprfqja, int i) {
      this.spr_u2543__u233C__uFEFF__u2014_/* $VF was: spr╃⌼﻿— */(asprsuja, sprgeja.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprfqja, i, 0.25F);
   }

   public void spr_u222D__u233E__uFEFF__u2014_/* $VF was: spr∭⌾﻿— */(sprsuja[] asprsuja, float f) {
      if (asprsuja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!Yi@h]u\u000e&JgGhFr\tdL&GsEj"));
      }

      if (asprsuja.length < 3) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c+T2U/H|\u001b2H{U4O{M:W2_"));
      }

      int i;
      float[] afloat1 = new float[i = (asprsuja.length + 3) * 2];
      int i1 = 1;
      i--;
      float[] afloat = afloat1;
      int k1 = i;
      float f6 = asprsuja[1].spr_u3181_();
      i--;
      afloat1[k1] = f6;
      int j1 = i;
      float f5 = asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      i--;
      afloat1[j1] = f5;
      i1 = i;
      float f3 = asprsuja[0].spr_u3181_();
      i--;
      afloat1[i1] = f3;
      afloat1[i] = asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();

      int j;
      for (int k = j = asprsuja.length - 1; k >= 0; k = j) {
         i1 = --i;
         float f4 = asprsuja[j].spr_u3181_();
         i--;
         afloat[i1] = f4;
         float f1 = asprsuja[j].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         j--;
         afloat[i] = f1;
      }

      int l = --i;
      float f2 = asprsuja[asprsuja.length - 1].spr_u3181_();
      i--;
      afloat[l] = f2;
      afloat[i] = asprsuja[asprsuja.length - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u21A1__u233E__uFEFF__u2014_/* $VF was: spr↡⌾﻿— */(afloat, false, f);
      this.spr_u2512__u2515_/* $VF was: spr┒┕ */();
   }

   public void spr_u250F__u233C__uFEFF__u2014_/* $VF was: spr┏⌼﻿— */(sprgvja[] asprgvja, byte[] abyte) {
      if (asprgvja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PHj\\c\tiO&\u000ev]u\u000e&JgGhFr\tdL&GsEj"));
      }

      if (abyte == null) {
         throw new sprdmia(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("m:W.^{T=\u001b|O\"K>H|\u001b8Z5U4O{Y>\u001b5N7W"));
      }

      if (asprgvja.length != abyte.length) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PHj\\c\tiO&\u000ev]u\u0007jLhNrA!\tk\\u]&Kc\tcXsHj\trF&\u000erPvLu\u0007jLhNrA!"));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2504_/* $VF was: spr┄ */();
      if (abyte.length > 0 && (abyte[0] & 255 & 7) != 0) {
         abyte[0] = 0;
      }

      int i;
      for (int j = i = 0; j < asprgvja.length; j = ++i) {
         byte[] abyte1;
         switch (abyte[i] & 0xFF & 7) {
            case 0:

               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u250F__u2013_/* $VF was: spr┏– */(asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprgvja[i].spr_u3181_());
               abyte1 = abyte;
               break;
            case 1:
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2243__u00A9_/* $VF was: spr≃© */(asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprgvja[i].spr_u3181_());
               abyte1 = abyte;
               break;
            case 3:
               if (i + 2 >= asprgvja.length || (abyte[i + 1] & 255 & 7) != 3 || (abyte[i + 2] & 255 & 7) != 3) {
                  sprsuja[] asprsuja = new sprsuja[0];
                  boolean flag1 = true;
                  byte[] abyte2 = new byte[0];
                  boolean flag = true;
                  this.spr_u2546__u233C__uFEFF__u2014_/* $VF was: spr╆⌼﻿— */(asprsuja, abyte2);
                  return;
               }

               float f = asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               sprgvja sprgvja = asprgvja[i];
               i++;
               float f1 = sprgvja.spr_u3181_();
               float f2 = asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               sprgvja sprgvjax = asprgvja[i];
               i++;
               float f3 = sprgvjax.spr_u3181_();
               float f4 = asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float f5 = asprgvja[i].spr_u3181_();
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u21C6__u2019_/* $VF was: spr⇆’ */(f, f1, f2, f3, f4, f5);
            case 2:
            default:
               abyte1 = abyte;
         }

         if ((abyte1[i] & 255 & 128) != 0) {
            this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
         }

         if ((abyte[i] & 255 & 4) != 0) {
            this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
         }

         if (i == asprgvja.length - 1 && asprgvja.length == abyte.length - 1) {
            if ((abyte[i + 1] & 255 & 128) != 0) {
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
            }

            if ((abyte[i + 1] & 255 & 4) != 0) {
               this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
            }
         }

         if ((abyte[i] & 255 & 32) != 0) {
            this.spr_u222C__u2042__uFEFF__u2014_/* $VF was: spr∬⁂﻿— */();
         }
      }
   }

   public void spr_u2587__u233C__uFEFF__u2014_/* $VF was: spr▇⌼﻿— */() {
      this.spr_u2593__u233C__uFEFF__u2014_/* $VF was: spr▓⌼﻿— */(null, 0.25F);
   }

   public boolean spr_u251D__u233C__uFEFF__u2014_/* $VF was: spr┝⌼﻿— */(sprsuja sprsuja, sprfvja sprfvja) {
      return this.spr_u253C__u233E__uFEFF__u2014_/* $VF was: spr┼⌾﻿— */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), sprfvja, null);
   }

   public void spr_u250B__u2519_/* $VF was: spr┋┙ */(float f, float f1, float f2, float f3, float f4, float f5) {
      Shape shape = null;
      sprdrja sprdrja;
      if (f5 > 360.0F) {
         shape = new Float(f, f1, f2, f3);
         sprdrja = this;
      } else {
         double d0;
         double d1 = spr_u2586__u233E__uFEFF__u2014_/* $VF was: spr▆⌾﻿— */(d0 = (double)(f2 / f3) * (f2 / f3), f4);
         double d2 = spr_u2586__u233E__uFEFF__u2014_/* $VF was: spr▆⌾﻿— */(d0, f4 + f5) - d1;
         shape = new Double(f, f1, f2, f3, -d1, -d2, 0);
         sprdrja = this;
      }

      sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(shape, !this.spr_u254B__u233C__uFEFF__u2014_/* $VF was: spr╋⌼﻿— */());
   }

   public boolean spr_u250D__u232E__uFEFF__u2014_/* $VF was: spr┍⌮﻿— */(int i, int j, sprfrja sprfrja) {
      return this.spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(i, j, null);
   }

   public boolean spr_u2550__u233C__uFEFF__u2014_/* $VF was: spr═⌼﻿— */(float f, float f1, sprfvja sprfvja) {
      return this.spr_u253C__u233E__uFEFF__u2014_/* $VF was: spr┼⌾﻿— */(f, f1, sprfvja, null);
   }

   public void spr_u2541__u233E__uFEFF__u2014_/* $VF was: spr╁⌾﻿— */(String s, sprlsja sprlsja, int i, float f, sprgvja sprgvja, sprvjja sprvjja) {
      this.spr_u2515__u233E__uFEFF__u2014_/* $VF was: spr┕⌾﻿— */(
         s,
         sprlsja,
         f,
         i,
         2,
         sprgvja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
         sprgvja.spr_u3181_(),
         java.lang.Float.POSITIVE_INFINITY,
         java.lang.Float.POSITIVE_INFINITY,
         sprvjja
      );
   }

   public spricga spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return (spricga)this.spr_u2582__u2520_/* $VF was: spr▂┠ */();
   }

      public void spr_u2157__u2508_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.packages.sprsuja arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue2 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      ((com.spire.presentation.packages.sprdrja)(this)).spr_uFE3C__u2519_((float)(recoveredValue0), (float)(recoveredValue1), (float)(recoveredValue2), (float)(recoveredValue3));
      return;
   }


   public static sprdrja spr_u224C__u233E__uFEFF__u2014_/* $VF was: spr≌⌾﻿— */(Shape shape) {
      if (shape == null) {
         return null;
      } else {
         return shape instanceof GeneralPath ? new sprdrja((GeneralPath)shape) : new sprdrja(new spricga(shape));
      }
   }

      public void spr_u25A5__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprgvja arg0, com.spire.presentation.packages.sprgvja arg1, com.spire.presentation.packages.sprgvja arg2, com.spire.presentation.packages.sprgvja arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u3181_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u3181_();
      int recoveredValue4 = ((com.spire.presentation.packages.sprgvja)(arg2)).spr_u2546__uFEFF__u2014_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprgvja)(arg2)).spr_u3181_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprgvja)(arg3)).spr_u2546__uFEFF__u2014_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprgvja)(arg3)).spr_u3181_();
      ((com.spire.presentation.packages.sprdrja)(this)).spr_u2511__u233C__uFEFF__u2014_((int)(recoveredValue0), (int)(recoveredValue1), (int)(recoveredValue2), (int)(recoveredValue3), (int)(recoveredValue4), (int)(recoveredValue5), (int)(recoveredValue6), (int)(recoveredValue7));
      return;
   }


   public static Shape spr_u2524__u233E__uFEFF__u2014_/* $VF was: spr┤⌾﻿— */(sprdrja sprdrja) {
      return sprdrja == null ? null : sprdrja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
   }

   public void spr_u2538__u233C__uFEFF__u2014_/* $VF was: spr┸⌼﻿— */(sprgvja[] asprgvja, float f) {
      if (asprgvja == null) {
         throw new sprkyja(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c+T2U/H|\u001b8Z5U4O{Y>\u001b5N7W"));
      }

      if (asprgvja.length < 3) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t!Yi@h]u\u000e&@u\thFr\tpHj@b"));
      }

      int i;
      float[] afloat1 = new float[i = (asprgvja.length + 3) * 2];
      int i1 = 1;
      i--;
      float[] afloat = afloat1;
      int k1 = i;
      float f6 = asprgvja[1].spr_u3181_();
      i--;
      afloat1[k1] = f6;
      int j1 = i;
      float f5 = asprgvja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      i--;
      afloat1[j1] = f5;
      i1 = i;
      float f3 = asprgvja[0].spr_u3181_();
      i--;
      afloat1[i1] = f3;
      afloat1[i] = asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();

      int j;
      for (int k = j = asprgvja.length - 1; k >= 0; k = j) {
         i1 = --i;
         float f4 = asprgvja[j].spr_u3181_();
         i--;
         afloat[i1] = f4;
         float f1 = asprgvja[j].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         j--;
         afloat[i] = f1;
      }

      int l = --i;
      float f2 = asprgvja[asprgvja.length - 1].spr_u3181_();
      i--;
      afloat[l] = f2;
      afloat[i] = asprgvja[asprgvja.length - 1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u21A1__u233E__uFEFF__u2014_/* $VF was: spr↡⌾﻿— */(afloat, false, f);
      this.spr_u2512__u2515_/* $VF was: spr┒┕ */();
   }

   public void spr_u2023__u250A_/* $VF was: spr‣┊ */(sprgeja sprgeja) {
      this.spr_u2588__u233C__uFEFF__u2014_/* $VF was: spr█⌼﻿— */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public void spr_u2446__u2042__uFEFF__u2014_/* $VF was: spr⑆⁂﻿— */() {
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2446__u2042__uFEFF__u2014_/* $VF was: spr⑆⁂﻿— */();
   }

   public void spr_u2243__u233E__uFEFF__u2014_/* $VF was: spr≃⌾﻿— */(sprfvja sprfvja, sprfqja sprfqja, float f) {
      if (sprfvja == null) {
         throw new sprkyja(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("K>U"));
      }

      sprmvja sprmvja;
      if ((sprmvja = this.spr_u258A__u2515_/* $VF was: spr▊┕ */()).spr_u2593__u00A7_/* $VF was: spr▓§ */().length != 0) {
         if (sprmvja.spr_u2593__u00A7_/* $VF was: spr▓§ */().length <= 1) {
            throw new sprxlia(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("VHrA&Ji\\h]&DsZr\tdL&NtLg]c[&]nHh\t7"));
         }

         boolean flag = this.spr_u2541__u233C__uFEFF__u2014_/* $VF was: spr╁⌼﻿— */(sprmvja) && sprmvja.spr_u2593__u00A7_/* $VF was: spr▓§ */().length >= 2;
         sprdvja[] asprdvja1;
         if (flag) {
            asprdvja1 = sprfvja.spr_uFE3C__u233A__uFEFF__u2014_/* $VF was: spr︼⌺﻿— */();
         } else {
            asprdvja1 = new sprdvja[2];
            boolean flag2 = true;
            asprdvja1[0] = null;
            asprdvja1[1] = null;
         }

         sprdvja[] asprdvja = asprdvja1;
         flag = asprdvja[0] != null || asprdvja[1] != null;
         sprdrja sprdrjaxxxx = (sprdrja)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         if (asprdvja[0] != null) {
            sprdrjaxxxx = sprdvja.spr_u233E__u233E__uFEFF__u2014_/* $VF was: spr⌾⌾﻿— */(sprdrjaxxxx, sprfvja.spr_u222E__u233A__uFEFF__u2014_/* $VF was: spr∮⌺﻿— */(), asprdvja[0], true)[1];
         }

         if (asprdvja[1] != null) {
            sprdrjaxxxx = sprdvja.spr_u233E__u233E__uFEFF__u2014_/* $VF was: spr⌾⌾﻿— */(sprdrjaxxxx, sprfvja.spr_u222E__u233A__uFEFF__u2014_/* $VF was: spr∮⌺﻿— */(), asprdvja[1], false)[1];
         }

         sprdrja[] asprdrja = sprdrjaxxxx.spr_u00AC__u233E__uFEFF__u2014_/* $VF was: spr¬⌾﻿— */(false);
         sprdrjaxxxx = new sprdrja();
         sprdrja[] asprdrja1 = asprdrja;
         int i = asprdrja.length;

         int j;
         for (int l = j = 0; l < i; l = ++j) {
            sprdrja sprdrjax;
            sprdrja sprdrjaxx;
            (sprdrjaxx = spr_u246B__u233E__uFEFF__u2014_/* $VF was: spr⑫⌾﻿— */(sprdrjax = asprdrja1[j], sprfvja, sprfqja, f)).spr_u232D__u2519_/* $VF was: spr⌭┙ */();

            try {
               if (!sprdrjax.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
                  byte[] abyte = sprdrjaxx.spr_u203B__u2516_/* $VF was: spr※┖ */();
                  int k1 = sprdrjaxx.spr_u2528__u2519_/* $VF was: spr┨┙ */() - 1;
                  abyte[k1] = (byte)(abyte[k1] & -129);
               }

               sprdrjaxxxx.spr_u2546__u233E__uFEFF__u2014_/* $VF was: spr╆⌾﻿— */(sprdrjaxx, false);
            } catch (Exception exception) {
            }
         }

         sprfvja sprfvjax;
         (sprfvjax = (sprfvja)sprfvja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u2589__u00AC_/* $VF was: spr▉¬ */(0);
         sprfvjax.spr_u252F__u233A__uFEFF__u2014_/* $VF was: spr┯⌺﻿— */(0, 0, sprfvjax.spr_u252A__u2527_/* $VF was: spr┪┧ */());
         sprdrja sprdrjax = new sprdrja();
         sprfqja[] asprfqja1 = new sprfqja[2];
         boolean flag1 = true;
         boolean flag3 = false;
         asprfqja1[0] = new sprfqja();
         asprfqja1[1] = new sprfqja();
         sprfqja[] asprfqja = asprfqja1;
         if (flag) {
            sprdvja.spr_u2504__u233E__uFEFF__u2014_/* $VF was: spr┄⌾﻿— */(
               sprfvjax, sprxaga.spr_u2013__u2042__uFEFF__u2014_/* $VF was: spr–⁂﻿— */(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()), asprdvja[0], asprdvja[1], asprfqja
            );
         }

         sprdrja sprdrjaxx = null;
         float f1 = 1.0F;
         int k;
         if (flag) {
            for (int i1 = k = 0; i1 < 2; i1 = ++k) {
               if (asprdvja[k] != null) {
                  int j1;
                  if (asprdvja[k].spr_u2031_ != null) {
                     sprdrjaxx = asprdvja[k].spr_u2031_;
                     j1 = k;
                  } else {
                     if (asprdvja[k].spr_u2026_ == null) {
                        continue;
                     }

                     sprdrjaxx = asprdvja[k].spr_u2026_;
                     j1 = k;
                  }

                  if (j1 == 0) {
                     sprdrja sprdrjaxxx;
                     if (asprdvja[k].spr_u2031_ != null) {
                        sprdrjaxx.spr_u00AE__u2154_/* $VF was: spr®⅔ */(asprfqja[0]);
                        sprdrjaxx = spr_u246B__u233E__uFEFF__u2014_/* $VF was: spr⑫⌾﻿— */(sprdrjaxx, sprfvjax, sprfqja, f);
                        sprdrjaxxx = sprdrjax;
                     } else {
                        asprfqja[0].spr_u2539__u2520_/* $VF was: spr┹┠ */(f1, f1);
                        sprdrjaxxx = sprdrjax;
                        sprdrjaxx.spr_u00AE__u2154_/* $VF was: spr®⅔ */(asprfqja[0]);
                     }

                     sprdrjaxxx.spr_u2546__u233E__uFEFF__u2014_/* $VF was: spr╆⌾﻿— */(sprdrjaxx, false);
                     sprdrjax.spr_u2546__u233E__uFEFF__u2014_/* $VF was: spr╆⌾﻿— */(sprdrjaxxxx, false);
                  } else {
                     sprdrja sprdrjaxxx;
                     if (asprdvja[k].spr_u2031_ != null) {
                        sprdrjaxx.spr_u00AE__u2154_/* $VF was: spr®⅔ */(asprfqja[1]);
                        sprdrjaxx = spr_u246B__u233E__uFEFF__u2014_/* $VF was: spr⑫⌾﻿— */(sprdrjaxx, sprfvjax, sprfqja, f);
                        sprdrjaxxx = sprdrjax;
                     } else {
                        if (sprdrjaxx != null) {
                           asprfqja[1].spr_u2539__u2520_/* $VF was: spr┹┠ */(f1, f1);
                           sprdrjaxx.spr_u00AE__u2154_/* $VF was: spr®⅔ */(asprfqja[1]);
                        }

                        sprdrjaxxx = sprdrjax;
                     }

                     if (sprdrjaxxx.spr_u2528__u2519_/* $VF was: spr┨┙ */() <= 0) {
                        sprdrjax.spr_u2546__u233E__uFEFF__u2014_/* $VF was: spr╆⌾﻿— */(sprdrjaxxxx, false);
                     }

                     if (sprdrjaxx != null) {
                        sprdrjax.spr_u2546__u233E__uFEFF__u2014_/* $VF was: spr╆⌾﻿— */(sprdrjaxx, false);
                     }
                  }
               }
            }
         }

         if (sprdrjax.spr_u2528__u2519_/* $VF was: spr┨┙ */() <= 0) {
            sprdrjax.spr_u2546__u233E__uFEFF__u2014_/* $VF was: spr╆⌾﻿— */(sprdrjaxxxx, true);
         }

         this.spr_u2042__u232D__uFEFF__u2014_/* $VF was: spr⁂⌭﻿— */(sprdrjax.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
         this.spr_u222D__u2013_/* $VF was: spr∭– */(1);
      }
   }

   public void spr_u252E__u233E__uFEFF__u2014_/* $VF was: spr┮⌾﻿— */(sprgeja[] asprgeja) {
      if (asprgeja == null) {
         throw new sprkyja(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("m:W.^{T=\u001b|I>X/H|\u001b8Z5U4O{Y>\u001b5N7W"));
      }

      if (asprgeja.length == 0) {
         throw new sprquha(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fgEsL&F`\t![cJrZ!\teHhGi]&Kc\tcDv]\u007f"));
      }

      sprgeja[] asprgeja1 = asprgeja;
      int i = asprgeja.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprgeja sprgeja = asprgeja1[j];
         float f = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float f1 = sprgeja.spr_u3181_();
         float f2 = sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         j++;
         this.spr_u2588__u233C__uFEFF__u2014_/* $VF was: spr█⌼﻿— */(f, f1, f2, sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      }
   }

   public void spr_u322C__u20DD__u233C__uFEFF__u2014_/* $VF was: spr㈬⃝⌼﻿— */(sprpeja sprpeja) {
      this.spr_u2588__u233C__uFEFF__u2014_/* $VF was: spr█⌼﻿— */(
         sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public sprdrja(sprgvja[] asprgvja, byte[] abyte) {
      this(asprgvja, abyte, 0);
   }

   public sprdrja(sprgvja[] asprgvja, byte[] abyte, int i) {
      this(new spricga());
      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A4__u2046__uFEFF__u2014_/* $VF was: spr▤⁆﻿— */(spricga.spr_u2509__u2042__uFEFF__u2014_/* $VF was: spr┉⁂﻿— */(i));
      this.spr_u250F__u233C__uFEFF__u2014_/* $VF was: spr┏⌼﻿— */(asprgvja, abyte);
   }

   public void spr_u258B__u2515_/* $VF was: spr▋┕ */(sprgeja sprgeja) {
      this.spr_u2542__u2519_/* $VF was: spr╂┙ */(
         sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public void spr_u253F__u233C__uFEFF__u2014_/* $VF was: spr┿⌼﻿— */(sprgvja[] asprgvja) {
      if (asprgvja == null) {
         throw new sprkyja("points");
      }

      if (asprgvja.length < 3) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("r5M:W2_{K:I:V>O>I{N(^?\u0015"));
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u250F__u2013_/* $VF was: spr┏– */(asprgvja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprgvja[0].spr_u3181_());
      int i;
      int j = i = 1;

      while (true) {
         if (j >= asprgvja.length) {
            break;
         }

         if (asprgvja.length > 3 && i == asprgvja.length - 1 && asprgvja[i].equals(asprgvja[0])) {
            break;
         }

         spricga spricga = this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
         float f = asprgvja[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         sprgvja sprgvja = asprgvja[i];
         i++;
         spricga.spr_u2243__u00A9_/* $VF was: spr≃© */(f, sprgvja.spr_u3181_());
         j = i;
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u252B__u00AE_/* $VF was: spr┫® */();
      this.spr_u201D_ = true;
   }

   public void spr_u3180__u233C__uFEFF__u2014_/* $VF was: sprㆀ⌼﻿— */(int i, int j, int k, int l, float f, float f1) {
      this.spr_u2595__u2515_/* $VF was: spr▕┕ */(i, j, k, l, f, f1);
   }

   public boolean spr_u2541__u233C__uFEFF__u2014_/* $VF was: spr╁⌼﻿— */(sprmvja sprmvja) {
      if (!this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */()) {
         return true;
      }

      byte[] abyte = sprmvja.spr_u215F__u253A_/* $VF was: spr⅟┺ */();

      int i;
      for (int j = i = 1; j < abyte.length; j = ++i) {
         if (abyte[i] == 0 && (abyte[i - 1] & 128) == 0) {
            return true;
         }
      }

      return false;
   }

   public void spr_u2581__u233E__uFEFF__u2014_/* $VF was: spr▁⌾﻿— */(sprpeja[] asprpeja) {
      if (asprpeja == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PHj\\c\tiO&\u000etLe]u\u000e&JgGhFr\tdL&GsEj"));
      }

      if (asprpeja.length == 0) {
         throw new sprquha(sprtkc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ7N>\u001b4]{\u001c)^8O(\u001c{X:U5T/\u001b9^{^6K/B"));
      }

      sprpeja[] asprpeja1 = asprpeja;
      int i = asprpeja.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprpeja sprpeja = asprpeja1[j];
         float f = sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         float f1 = sprpeja.spr_u3181_();
         float f2 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         j++;
         this.spr_u2588__u233C__uFEFF__u2014_/* $VF was: spr█⌼﻿— */(f, f1, f2, sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      }
   }

   public boolean spr_u3020__u2013_/* $VF was: spr〠– */(float f, float f1) {
      return this.spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(f, f1, null);
   }

   public boolean spr_u2516__u2339__uFEFF__u2014_/* $VF was: spr┖⌹﻿— */(sprsuja sprsuja, sprfrja sprfrja) {
      return this.spr_u2511__u232D__uFEFF__u2014_/* $VF was: spr┑⌭﻿— */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsuja.spr_u3181_(), sprfrja);
   }

   private static sprdrja spr_u246B__u233E__uFEFF__u2014_(sprdrja arg0, sprfvja arg1, sprfqja arg2, float arg3) {
      arg0 = (sprdrja)arg0.spr_u322E__u20DE__u2013_();
      sprdrja var4 = new sprdrja();
      if (arg2 != null) {
         arg0.spr_u00AE__u2154_(arg2);
         arg0.spr_u2593__u233C__uFEFF__u2014_((sprfqja)null, arg3);
         sprfqja var10001 = arg2.spr_u322E__u20DE__u2013_();
         var10001.spr_u233A_();
         arg0.spr_u00AE__u2154_(var10001);
         Shape var6 = arg1.spr_u2518__u233A__uFEFF__u2014_(sprxaga.spr_u2013__u2042__uFEFF__u2014_(arg0.spr_u21A0__u00AC_()));
         var4.spr_u2042__u232D__uFEFF__u2014_(sprxaga.spr_u203C__u2046__uFEFF__u2014_(var6));
         var4.spr_u00AE__u2154_(arg2);
         return var4;
      } else {
         arg0.spr_u2593__u233C__uFEFF__u2014_((sprfqja)null, arg3);
         Shape var5 = arg1.spr_u2518__u233A__uFEFF__u2014_(sprxaga.spr_u2013__u2042__uFEFF__u2014_(arg0.spr_u21A0__u00AC_()));
         var4.spr_u2042__u232D__uFEFF__u2014_(sprxaga.spr_u203C__u2046__uFEFF__u2014_(var5));
         return var4;
      }
   }

   private boolean spr_u254B__u233C__uFEFF__u2014_() {
      boolean var1 = this.spr_u201D_;
      this.spr_u201D_ = false;
      return var1;
   }

   private void spr_u21A1__u233E__uFEFF__u2014_(float[] arg0, boolean arg1, float arg2) {
      float[] var10000;
      label28: {
         arg2 /= 3.0F;
         if (arg1) {
            if (arg0[2] != this.spr_u2156__u2509_().spr_u2546__uFEFF__u2014_() || arg0[3] != this.spr_u2156__u2509_().spr_u3181_()) {
               this.spr_u21A0__u00AC_().spr_u2243__u00A9_(arg0[2], arg0[3]);
               var10000 = arg0;
               break label28;
            }
         } else {
            this.spr_u21A0__u00AC_().spr_u250F__u2013_(arg0[2], arg0[3]);
         }

         var10000 = arg0;
      }

      float var4 = var10000[4] - arg0[0];
      float var5 = arg0[5] - arg0[1];
      float var6 = arg0[2] + arg2 * var4;
      float var7 = arg0[3] + arg2 * var5;
      int var8 = 2;
      int var9 = arg0.length - 4;

      for(int var27 = var8; var27 < var9; var27 = var8) {
         int var10 = var8 + 1;
         int var12 = var10++;
         int var13 = var10++;
         int var14 = var10++;
         int var15 = var10++;
         int var16 = var10++;
         var4 = arg0[var15] - arg0[var8];
         var5 = arg0[var16] - arg0[var12];
         float var17 = arg0[var13] - arg2 * var4;
         float var18 = arg0[var14] - arg2 * var5;
         this.spr_u21A0__u00AC_().spr_u21C6__u2019_(var6, var7, var17, var18, arg0[var13], arg0[var14]);
         var6 = arg0[var13] + arg2 * var4;
         float var28 = arg0[var14];
         var8 += 2;
         var7 = var28 + arg2 * var5;
      }

   }

   private void spr_u2515__u233E__uFEFF__u2014_(String arg0, sprlsja arg1, float arg2, int arg3, int arg4, float arg5, float arg6, float arg7, float arg8, sprvjja arg9) {
      if (arg0 == null) {
         throw new sprdmia(sprtkc.spr_u2156__u201C_("m:W.^{T=\u001b|H|\u001b8Z5U4O{Y>\u001b5N7W"));
      } else if (arg1 == null) {
         throw new sprquha(sprwqc.spr_u2156__u201C_("\u007fgEsL&F`\t!OgDoE\u007f\u000e&JgGhFr\tdL&GsEj"));
      } else {
         arg0 = arg0.replaceAll(sprtkc.spr_u2156__u201C_(";"), "");
         Object var11 = null;
         sprklja var12 = null;
         short var13 = 128;
         sprklja var16;
         sprklja var10000;
         if (arg2 <= 0.0F) {
            var16 = sprlsja.spr_u222D__u233C__uFEFF__u2014_(new sprklja(arg1, 1.0E-4F, arg3, arg4), arg0);
            var10000 = var12;
         } else {
            var16 = sprlsja.spr_u222D__u233C__uFEFF__u2014_(new sprklja(arg1, arg2, arg3, arg4), arg0);
            var10000 = var12 = new sprklja(var16.spr_u25A2__u00A9_(), arg2 * (float)var13, arg3, arg4);
         }

         if (var10000 != null && arg2 < 80.0F) {
            sprdrja var14 = new sprdrja();
            var14.spr_u2510__u233E__uFEFF__u2014_((sprdrja)null, var12, arg0, 0.0F, 0.0F, arg7 * (float)var13, arg8 * (float)var13, arg9);
            var14.spr_u00AE__u2154_(new sprfqja(1.0F / (float)var13, 0.0F, 0.0F, 1.0F / (float)var13, arg5, arg6));
            this.spr_u2510__u233E__uFEFF__u2014_(var14, var16, arg0, arg5, arg6, arg7, arg8, arg9);
         } else {
            this.spr_u2510__u233E__uFEFF__u2014_((sprdrja)null, var16, arg0, arg5, arg6, arg7, arg8, arg9);
         }
      }
   }

   private void spr_u2510__u233E__uFEFF__u2014_(sprdrja arg0, sprklja arg1, String arg2, float arg3, float arg4, float arg5, float arg6, sprvjja arg7) {
      sprteja var9 = new sprteja((sprfrja)null, arg2, arg1, new FontRenderContext((AffineTransform)null, true, true), arg7, arg5, arg6);
      int var10;
      int var11;
      if ((var11 = (var10 = this.spr_u21A0__u00AC_().spr_u246B__u203B__uFEFF__u2014_()) * 2) > 0) {
         this.spr_u21A0__u00AC_().spr_u2502__u203B__uFEFF__u2014_(var10);
      }

      if (arg0 == null) {
         boolean var12 = arg1.spr_u322D__u20DF__u2511_() && arg1.spr_u21A0__u00AC_().getItalicAngle() == 0.0F;

         sprwhja var13;
         for(sprwhja var10000 = var13 = var9.spr_u2019__u232D__uFEFF__u2014_(); var10000 != null; var10000 = var13 = var9.spr_u2019__u232D__uFEFF__u2014_()) {
            Shape var14 = var12 ? var13.spr_u21C7__u232E__uFEFF__u2014_(arg3, arg4, arg1) : var13.spr_u258B__u232D__uFEFF__u2014_(arg3, arg4);
            this.spr_u21A0__u00AC_().spr_u252D__u2046__uFEFF__u2014_(var14, false);
         }
      } else {
         this.spr_u2546__u233E__uFEFF__u2014_(arg0, false);
      }

      this.spr_u222C__u2042__uFEFF__u2014_();
      AffineTransform var15;
      if ((var15 = var9.spr_u2522__u232D__uFEFF__u2014_()) != null) {
         this.spr_u21A0__u00AC_().spr_u250E__u203B__uFEFF__u2014_(var15, var11, this.spr_u21A0__u00AC_().spr_u2584__u2046__uFEFF__u2014_() - var11);
      }

   }


    private static  boolean spr_u00B6__u233E__uFEFF__u2014_(sprdrja arg0, float arg1, float arg2, sprfvja arg3, sprfrja arg4) {
        sprfvja sprfvja2;
        sprfrja sprfrja2;
        int n = 3;
        boolean bl = true;
        float f = 0.5f;
        boolean bl2 = true;
        sprfrja sprfrja3 = null;
        int n2 = 2;
        if (arg0 == null || arg3 == null) {
            throw new sprkyja();
        }
        sprcuja sprcuja2 = null;
        if (arg4 != null) {
            sprfrja3 = arg4;
            sprcuja2 = sprfrja3.spr_u2513__u00A9_();
            sprfrja sprfrja4 = sprfrja3;
            sprfrja2 = sprfrja4;
            n2 = sprfrja4.spr_u222B__u00A7_();
        } else {
            sprfrja2 = sprfrja3 = sprfrja.spr_u222C__u2339__uFEFF__u2014_(new sprvkja(1, 1));
        }
        sprfrja2.spr_uFEFF__u2014__u00A7_(2);
        sprfvja sprfvja3 = sprfvja2 = new sprfvja(arg3.spr_u2120__u2013_(), arg3.spr_u222B__u00AC_() - f);
        sprfrja3.spr_u2446__u00B6_(sprfvja3, arg0);
        bl2 = sprfvja3.createStrokedShape(sprxaga.spr_u2013__u2042__uFEFF__u2014_(arg0.spr_u21A0__u00AC_())).contains(Math.round(arg1), Math.round(arg2));
        if (arg4 != null) {
            arg4.spr_u2550__u00B6_(sprcuja2);
            sprfrja3.spr_uFEFF__u2014__u00A7_(n2);
        }
        return bl2;
    }

   private void spr_u2581__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprlbga arg0) {
      com.spire.presentation.packages.spricga recoveredValue1 = new com.spire.presentation.packages.spricga();
      com.spire.presentation.packages.spricga recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.spricga)(recoveredValue2)).spr_u250F__u2046__uFEFF__u2014_((java.awt.geom.PathIterator)(arg0), (boolean)(((0 & 1) != 0)));
      ((com.spire.presentation.packages.sprdrja)(this)).spr_u2042__u232D__uFEFF__u2014_((java.awt.Shape)(recoveredValue2));
      return;
   }

      private com.spire.presentation.packages.sprgeja spr_u2534__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprfqja arg0, com.spire.presentation.packages.sprfvja arg1) {
      com.spire.presentation.packages.sprtnca recoveredValue3 = new com.spire.presentation.packages.sprtnca((java.lang.Object)((new com.spire.presentation.packages.sprgeja())));
      com.spire.presentation.packages.sprtnca recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spricga recoveredValue5 = ((com.spire.presentation.packages.sprdrja)(this)).spr_u21A0__u00AC_();
      boolean recoveredValue6 = ((com.spire.presentation.packages.spricga)(recoveredValue5)).spr_u2578__u2042__uFEFF__u2014_((com.spire.presentation.packages.sprtnca)(recoveredValue4), (com.spire.presentation.packages.sprfqja)(arg0), (com.spire.presentation.packages.sprfvja)(arg1));
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprtnca)(recoveredValue4)).spr_u2031_;
         com.spire.presentation.packages.sprgeja recoveredValue8 = (com.spire.presentation.packages.sprgeja)((java.lang.Object)(recoveredValue7));
         return (com.spire.presentation.packages.sprgeja)(recoveredValue8);
      }
      com.spire.presentation.packages.sprquha recoveredValue10 = new com.spire.presentation.packages.sprquha();
      throw recoveredValue10;
   }

}
