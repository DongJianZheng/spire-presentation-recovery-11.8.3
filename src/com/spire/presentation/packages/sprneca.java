package com.spire.presentation.packages;

import com.spire.presentation.IShape;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeElementFillSource;
import com.spire.presentation.ShapeElementStrokeSource;
import com.spire.presentation.drawing.GraphicFrame;

public class sprneca {
   public sprcraa spr_u00AE_;
   public ShapeElementStrokeSource spr_u00A9_;
   public boolean spr_u2019_;
   public boolean spr_u00B6_;
   public sprouaa spr_u201C_ = null;
   public GraphicFrame spr_u2018_;
   public spriyba spr_u2020_;
   public Shape spr_u2026_;
   public sprfqja spr_u203C_;
   public sprdrja spr_u201D_;
   public ShapeElementFillSource spr_u2031_;

   public spriyba spr_u252E__u3180_/* $VF was: spr┮ㆀ */() {
      return this.spr_u2020_;
   }

   public sprneca(
      Shape shape,
      sprdrja sprdrja,
      spriyba spriyba,
      ShapeElementFillSource shapeelementfillsource,
      sprmqja sprmqja,
      ShapeElementStrokeSource shapeelementstrokesource,
      sprcraa sprcraa
   ) {
      this(shape, sprdrja, spriyba, false, shapeelementfillsource, shapeelementfillsource == ShapeElementFillSource.OWN_FILL ? new sprouaa(sprmqja) : null, shapeelementstrokesource, sprcraa);
   }

   public ShapeElementStrokeSource spr_u244A__u3181_/* $VF was: spr⑊ㆁ */() {
      return this.spr_u00A9_;
   }

   public sprneca(
      Shape shape,
      sprdrja sprdrja,
      spriyba spriyba,
      boolean i,
      ShapeElementFillSource shapeelementfillsource,
      sprouaa sprouaa,
      ShapeElementStrokeSource shapeelementstrokesource,
      sprcraa sprcraa
   ) {
      this.spr_u00AE_ = null;
      this.spr_u2018_ = new GraphicFrame();
      this.spr_u203C_ = null;
      this.spr_u2019_ = false;
      this.spr_u2026_ = shape;
      this.spr_u201D_ = sprdrja;
      this.spr_u00B6_ = (boolean)i;
      this.spr_u2020_ = spriyba;
      this.spr_u2031_ = shapeelementfillsource;
      if (shapeelementfillsource == ShapeElementFillSource.OWN_FILL) {
         this.spr_u201C_ = sprouaa;
      }

      this.spr_u00A9_ = shapeelementstrokesource;
      if (shapeelementstrokesource == ShapeElementStrokeSource.OWN_STROKE) {
         this.spr_u00AE_ = sprcraa;
      }
   }

   public sprneca(
      Shape shape,
      sprdrja sprdrja,
      boolean i,
      ShapeElementFillSource shapeelementfillsource,
      sprmqja sprmqja,
      ShapeElementStrokeSource shapeelementstrokesource,
      sprcraa sprcraa
   ) {
      this(shape, sprdrja, spriyba.spr_u2031_, (boolean)i, shapeelementfillsource, shapeelementfillsource == ShapeElementFillSource.OWN_FILL ? new sprouaa(sprmqja) : null, shapeelementstrokesource, sprcraa);
   }

   public IShape spr_u2545__u25A9_/* $VF was: spr╅▩ */() {
      return this.spr_u2026_;
   }

   public java.awt.Shape spr_u00AE__u2516_/* $VF was: spr®┖ */() {
      return sprdrja.spr_u2524__u233E__uFEFF__u2014_/* $VF was: spr┤⌾﻿— */(this.spr_u222E__u2153_/* $VF was: spr∮⅓ */());
   }

   public void spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja sprfqja) {
      if (sprfqja != null) {
         this.spr_u201D_.spr_u00AE__u2154_/* $VF was: spr®⅔ */(sprfqja);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 3;
      int k1 = 3 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public ShapeElementFillSource spr_u2156__u3180_/* $VF was: spr⅖ㆀ */() {
      return this.spr_u2031_;
   }

   public sprdrja spr_u222E__u2153_/* $VF was: spr∮⅓ */() {
      return this.spr_u201D_;
   }
}
