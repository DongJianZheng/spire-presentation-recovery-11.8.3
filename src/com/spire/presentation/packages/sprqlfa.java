package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public final class sprqlfa implements Shape, Cloneable {
   public Rectangle[] spr_u203C_;
   public Rectangle spr_u201D_;
   public sprqlfa spr_u2031_ = null;

   @Override
   public boolean contains(Point2D point2d) {
      return this.contains(point2d.getX(), point2d.getY());
   }

   @Override
   public boolean intersects(double d0, double d1, double d2, double d3) {
      if (!this.spr_u201D_.intersects(d0, d1, d2, d3)) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = ++i) {
         if (this.spr_u203C_[i].intersects(d0, d1, d2, d3)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean intersects(Rectangle2D rectangle2d) {
      return this.intersects(rectangle2d.getX(), rectangle2d.getY(), rectangle2d.getWidth(), rectangle2d.getHeight());
   }

   @Override
   public PathIterator getPathIterator(AffineTransform affinetransform, double d0) {
      return new spretfa(this, affinetransform);
   }

   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int k = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, 32);
      i = k + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k, 1);
      int l = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u203C_.length);
      int k1 = this.spr_u203C_.length;
      i = l + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, k1 * 16);
      int i1 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u201D_);

      int j;
      for (int l1 = j = 0; l1 < this.spr_u203C_.length; l1 = ++j) {
         int j1 = i1;
         i1 += 16;
         sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, j1, this.spr_u203C_[j]);
      }

      return i1;
   }

   @Override
   public Rectangle getBounds() {
      return (Rectangle)this.spr_u201D_.clone();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = 3 << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 4;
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

   public int spr_u2594__u2021__uFEFF__u2014_/* $VF was: spr▔‡﻿— */(byte[] abyte, int i) throws sprrofa {
      int j = i;
      i += 8;
      int i3 = i + 2;
      int k = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, i);
      i = i3 + 2;
      int l = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, i3);
      int i5 = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, i);
      i += 2;
      int i1 = i5 / 2;
      int j3 = i + 8;
      this.spr_u201D_ = sprjsfa.spr_u322C__u20DD__u2021__uFEFF__u2014_/* $VF was: spr㈬⃝‡﻿— */(abyte, i);
      int j1 = 0;
      int k1 = j3;

      int l1;
      for (int l4 = l1 = 0; l4 < l; l4 = ++l1) {
         int i2 = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, k1);
         l4 = i2 & 1;
         k1 += 2;
         if (l4 == 1) {
            throw new sprrofa(sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("NNySy\u001cyYjXbRl\u001c\\qM\u001cyYlUdR"));
         }

         j1 += i2 / 2;
         k1 += 4 + i2 + i2;
         if (i2 != sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, k1)) {
            throw new sprrofa(sprgzda.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0011\u0013\f\u0013C\u0013\u0006\u0000\u0007\b\r\u0006C6.'C\u0013\u0006\u0006\n\u000e\r"));
         }

         k1 += 2;
      }

      if (k1 - j > k) {
         throw new sprrofa(sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("NNySy\u001cyYjXbRl\u001c\\qM\u001cyYlUdR"));
      }

      Rectangle[] arectangle1 = new Rectangle[j1];
      boolean flag = true;
      this.spr_u203C_ = arectangle1;
      l1 = 0;

      int i4;
      for (int j4 = i4 = 0; j4 < l; j4 = ++i4) {
         int j2 = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, j3);
         int k4 = j2 / 2;
         i = j3 + 2;
         int k2 = k4;
         int k3 = i + 2;
         short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
         short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k3);
         int l2;
         j4 = l2 = 0;
         i = k3 + 2;

         while (j4 < k2) {
            int l3 = i + 2;
            short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
            short short4 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l3);
            Rectangle[] arectangle = this.spr_u203C_;
            i5 = l1++;
            i = l3 + 2;
            Rectangle rectangle = new Rectangle(short3, short1, short4 - short3, short2 - short1);
            l2++;
            arectangle[i5] = rectangle;
            j4 = l2;
         }

         j3 = i + 2;
      }

      this.spr_u2031_ = this;
      return Math.max(j3 - j, k);
   }

   @Override
   public boolean contains(double d0, double d1) {
      if (!this.spr_u201D_.contains(d0, d1)) {
         return false;
      }

      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = ++i) {
         if (this.spr_u203C_[i].contains(d0, d1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean contains(double d0, double d1, double d2, double d3) {
      return false;
   }

   @Override
   public PathIterator getPathIterator(AffineTransform affinetransform) {
      return new spretfa(this, affinetransform);
   }

   @Override
   public Object clone() {
      sprqlfa sprqlfa = null;

      try {
         (sprqlfa = (sprqlfa)super.clone()).spr_u201D_ = (Rectangle)this.spr_u201D_.clone();
         Rectangle[] arectangle1 = new Rectangle[sprqlfa.spr_u203C_.length];
         boolean flag = true;
         sprqlfa.spr_u203C_ = arectangle1;
         int i = 0;

         while (i < sprqlfa.spr_u203C_.length) {
            Rectangle[] arectangle = sprqlfa.spr_u203C_;
            int j = i;
            Rectangle rectangle = (Rectangle)this.spr_u203C_[i].clone();
            i++;
            arectangle[j] = rectangle;
         }
      } catch (CloneNotSupportedException clonenotsupportedexception) {
      }

      return sprqlfa;
   }

   public sprqlfa(Rectangle[] arectangle) {
      this.spr_u201D_ = (Rectangle)arectangle[0].clone();
      int j = 1;
      this.spr_u203C_ = arectangle;

      for (int i = 1; j < arectangle.length; j = i) {
         this.spr_u201D_ = this.spr_u201D_.union(arectangle[i++]);
      }

      this.spr_u2031_ = this;
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      int i = this.spr_u203C_ != null ? this.spr_u203C_.length : 0;
      return 32 + i * 16;
   }

   @Override
   public boolean contains(Rectangle2D rectangle2d) {
      return this.contains(rectangle2d.getX(), rectangle2d.getY(), rectangle2d.getWidth(), rectangle2d.getHeight());
   }

   public int spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(byte[] abyte, int i) {
      sprqlfa sprqlfa;
      if ((sprqlfa = this.spr_u2529__u2021__uFEFF__u2014_/* $VF was: spr┩‡﻿— */()) == null) {
         return i;
      }

      int j = i;
      int i2 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)0);
      i = i2 + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i2, (short)6);
      int j2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, sprqlfa.spr_u203C_.length);
      i = j2 + 6;
      int k = j2;
      int k2 = i + 8;
      sprjsfa.spr_u2544__u2020__uFEFF__u2014_/* $VF was: spr╄†﻿— */(abyte, i, sprqlfa.spr_u201D_);
      int l = 0;
      int i1 = 0;
      int j1 = 0;

      for (int j3 = i1; j3 < this.spr_u203C_.length; j3 = i1) {
         int k1 = i1 + 1;
         Rectangle rectangle = this.spr_u203C_[i1];
         j3 = k1;

         while (j3 < this.spr_u203C_.length && rectangle.y == this.spr_u203C_[k1].y) {
            j3 = ++k1;
         }

         if (j1 < k1 - i1) {
            j1 = k1 - i1;
         }

         l++;
         int l3 = k1 - i1;
         i = k2 + 2;
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k2, (short)(l3 * 2));
         int l2 = i + 2;
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)rectangle.y);
         i = l2 + 2;
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, l2, (short)(rectangle.y + rectangle.height));

         int l1;
         for (int k3 = l1 = i1; k3 < k1; k3 = ++l1) {
            Rectangle rectangle1 = this.spr_u203C_[l1];
            int i3 = i + 2;
            sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)rectangle1.x);
            i = i3 + 2;
            sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i3, (short)(this.spr_u203C_[l1].x + this.spr_u203C_[l1].width));
         }

         short short1 = (short)((k1 - i1) * 2);
         k2 = i + 2;
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, short1);
         i1 = k1;
      }

      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)(k2 - j));
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k + 2, (short)l);
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k + 4, (short)(j1 * 2));
      return k2;
   }

   public sprqlfa() {
   }

   public sprqlfa(Rectangle rectangle) {
      this.spr_u201D_ = rectangle;
      Rectangle[] arectangle = new Rectangle[1];
      boolean flag = true;
      arectangle[0] = rectangle;
      this.spr_u203C_ = arectangle;
      this.spr_u2031_ = this;
   }

   public int spr_u2542__u2021__uFEFF__u2014_/* $VF was: spr╂‡﻿— */() {
      if (this.spr_u2529__u2021__uFEFF__u2014_/* $VF was: spr┩‡﻿— */() == null) {
         return 0;
      }

      int i = 0;

      int j;
      for (int l = j = 0; l < this.spr_u203C_.length; l = j) {
         int k = j + 1;
         Rectangle rectangle = this.spr_u203C_[j];
         l = k;

         while (l < this.spr_u203C_.length && rectangle.y == this.spr_u203C_[k].y) {
            l = ++k;
         }

         i++;
         j = k;
      }

      return 22 + this.spr_u203C_.length * 4 + i * 8;
   }

   public int spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(byte[] abyte, int i) {
      int j = i;
      int k1 = i + 4;
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k1 + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k1);
      int l1 = i + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = l1 + 4;
      int i2 = i + 16;
      this.spr_u201D_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      if (k > 0) {
         i2 = j + k;
      }

      Rectangle[] arectangle1 = new Rectangle[i1];
      boolean flag = true;
      this.spr_u203C_ = arectangle1;

      int j1;
      for (int k2 = j1 = 0; k2 < i1; k2 = j1) {
         Rectangle[] arectangle = this.spr_u203C_;
         int j2 = j1;
         Rectangle rectangle = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i2);
         j1++;
         arectangle[j2] = rectangle;
         i2 += 16;
      }

      return i2 - j;
   }

   @Override
   public Rectangle2D getBounds2D() {
      return (Rectangle)this.spr_u201D_.clone();
   }

   private sprqlfa spr_u2529__u2021__uFEFF__u2014_() {
      return this.spr_u2031_;
   }
}
