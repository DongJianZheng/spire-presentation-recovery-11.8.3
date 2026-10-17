package com.spire.presentation.packages;

import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class spricga extends sprwega implements Shape, sprkq, Cloneable {
   private static final int spr_u00AE_ = 500;
   private static final int spr_u00A9_ = 20;
   public static final int spr_u2019_ = 0;
   public static final byte spr_u00B6_ = 1;
   public static final byte spr_u201C_ = 0;
   public static final byte spr_u2018_ = 3;
   public HashSet<Integer> spr_u2020_ = new HashSet<>();
   public static final byte spr_u2026_ = 2;
   public static final int spr_u203C_ = 1;
   public static final byte spr_u201D_ = 4;
   public static final byte spr_u2031_ = 7;

   public HashSet<Integer> spr_u2503__u2042__uFEFF__u2014_/* $VF was: spr┃⁂﻿— */() {
      return this.spr_u2020_;
   }

   public sprmvja spr_u258A__u2515_/* $VF was: spr▊┕ */() {
      return new sprmvja(this);
   }

   public spricga(Shape shape) {
      super(shape);
      if (shape instanceof spricga) {
         this.spr_u2020_ = new HashSet<>(((spricga)shape).spr_u2020_);
      }

      this.spr_u2546__u2046__uFEFF__u2014_/* $VF was: spr╆⁆﻿— */();
   }

   public static int spr_u2509__u2042__uFEFF__u2014_/* $VF was: spr┉⁂﻿— */(int i) {
      if (i == 0) {
         return 0;
      } else {
         return i == 1 ? 1 : i;
      }
   }

   public spricga(GeneralPath generalpath) {
      super(generalpath);
      this.spr_u2546__u2046__uFEFF__u2014_/* $VF was: spr╆⁆﻿— */();
   }

   public void spr_u222C__u2042__uFEFF__u2014_/* $VF was: spr∬⁂﻿— */() {
      this.spr_u2502__u203B__uFEFF__u2014_/* $VF was: spr│※﻿— */(this.spr_u246B__u203B__uFEFF__u2014_/* $VF was: spr⑫※﻿— */());
   }

   public void spr_u250E__u203B__uFEFF__u2014_/* $VF was: spr┎※﻿— */(AffineTransform affinetransform, int i, int j) {
      float[] afloat = this.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();
      ArrayList arraylist = new ArrayList();
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat1 = new float[6];
         boolean flag = true;
         arraylist.add((byte)pathiterator.currentSegment(afloat1));
         pathiterator1 = pathiterator;
         pathiterator.next();
      }

      affinetransform.transform(afloat, i, afloat, i, j / 2);
      this.spr_u2504_/* $VF was: spr┄ */();
      int k = 0;
      Iterator iterator = arraylist.iterator();

      while (iterator.hasNext()) {
         Byte obyte;
         switch (obyte = (Byte)iterator.next()) {
            case 0:

               this.spr_u250F__u2013_/* $VF was: spr┏– */(afloat[k], afloat[++k]);
               k++;
               break;
            case 1:
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(afloat[k], afloat[++k]);
               k++;
               break;
            case 2:
               this.spr_u257D__u2018_/* $VF was: spr╽‘ */(afloat[k], afloat[++k], afloat[++k], afloat[++k]);
               k++;
               break;
            case 3:
               this.spr_u21C6__u2019_/* $VF was: spr⇆’ */(afloat[k], afloat[++k], afloat[++k], afloat[++k], afloat[++k], afloat[++k]);
               k++;
               break;
            case 4:
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
               break;
            default:
               throw new IllegalStateException(
                  new StringBuilder().insert(0, spruaf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bi}fgno'{f\u007fo+wdnes+srwn:")).append(obyte).toString()
               );
         }
      }
   }

   public void spr_u2502__u203B__uFEFF__u2014_/* $VF was: spr│※﻿— */(int i) {
      if (i > 0) {
         this.spr_u2020_.add(i - 1);
      }
   }

   public void spr_u232D__u2519_/* $VF was: spr⌭┙ */() {
      float[] afloat = this.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();
      ArrayList arraylist = new ArrayList();
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat1 = new float[6];
         boolean flag = true;
         arraylist.add((byte)pathiterator.currentSegment(afloat1));
         pathiterator1 = pathiterator;
         pathiterator.next();
      }

int j; // recovered missing int local from for initializer
      for (int l = j = 1; l < arraylist.size(); l = ++j) {
         if ((Byte)arraylist.get(j) == 0 && (Byte)arraylist.get(j - 1) != 4) {
            arraylist.add(j, (byte)4);
         }
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      int k = 0;

      int i;
      for (int i1 = i = 0; i1 < arraylist.size(); i1 = ++i) {
         switch ((Byte)arraylist.get(i)) {
            case 0:

               this.spr_u250F__u2013_/* $VF was: spr┏– */(afloat[k], afloat[++k]);
               k++;
               break;
            case 1:
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(afloat[k], afloat[++k]);
               k++;
               break;
            case 2:
               this.spr_u257D__u2018_/* $VF was: spr╽‘ */(afloat[k], afloat[++k], afloat[++k], afloat[++k]);
               k++;
               break;
            case 3:
               this.spr_u21C6__u2019_/* $VF was: spr⇆’ */(afloat[k], afloat[++k], afloat[++k], afloat[++k], afloat[++k], afloat[++k]);
               k++;
               break;
            case 4:
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
         }
      }
   }

   public spricga(int i) {
      super(i);
   }

   public static List<Byte> spr_u2018__u203B__uFEFF__u2014_/* $VF was: spr‘※﻿— */(Shape shape) {
      ArrayList arraylist = new ArrayList();
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = shape.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat = new float[6];
         boolean flag = true;
         arraylist.add((byte)pathiterator.currentSegment(afloat));
         pathiterator1 = pathiterator;
         pathiterator.next();
      }

      return arraylist;
   }

   public boolean spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */() {
      byte b0 = -1;
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         pathiterator1 = pathiterator;
         float[] afloat = new float[6];
         boolean flag = true;
         b0 = (byte)pathiterator.currentSegment(afloat);
         pathiterator.next();
      }

      return b0 == -1 ? true : b0 == 4;
   }

   public byte[] spr_u215F__u253A_/* $VF was: spr⅟┺ */() {
      byte[] abyte1 = new byte[20];
      int k = 1;
      byte[] abyte = abyte1;
      int i = 0;

      PathIterator pathiterator;
      for (PathIterator pathiterator1 = pathiterator = this.getPathIterator(null); !pathiterator1.isDone(); pathiterator1 = pathiterator) {
         float[] afloat = new float[6];
         boolean flag = true;
         byte b0 = (byte)pathiterator.currentSegment(afloat);
         if (i + 3 >= abyte.length) {
            int j;
            if ((j = abyte.length) > 500) {
               j = 500;
            }

            abyte = Arrays.copyOf(abyte, abyte.length + j);
         }

         PathIterator pathiterator2;
         switch (b0) {
            case 0:
            case 1:

               abyte[i++] = b0;
               pathiterator2 = pathiterator;
               break;
            case 2:
               abyte[i++] = b0;
               abyte[i++] = b0;
               pathiterator2 = pathiterator;
               break;
            case 3:
               abyte[i++] = b0;
               abyte[i++] = b0;
               abyte[i++] = b0;
               pathiterator2 = pathiterator;
               break;
            case 4:
               abyte[i - 1] = (byte)(abyte[i - 1] | 128);
            default:
               pathiterator2 = pathiterator;
         }

         pathiterator2.next();
      }

      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2020_.iterator();

      while (iterator1.hasNext()) {
         Integer integer = (Integer)iterator.next();
         iterator1 = iterator;
         k = integer;
         abyte[k] = (byte)(abyte[k] | 32);
      }

      return Arrays.copyOf(abyte, i);
   }

   public void spr_u2506__u203B__uFEFF__u2014_/* $VF was: spr┆※﻿— */() {
      ArrayList arraylist = new ArrayList();
      float[] afloat = this.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat1 = new float[6];
         boolean flag = true;
         arraylist.add((byte)pathiterator.currentSegment(afloat1));
         pathiterator1 = pathiterator;
         pathiterator.next();
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      int j = 0;

      int i;
      for (int k = i = 0; k < arraylist.size(); k = ++i) {
         switch ((Byte)arraylist.get(i)) {
            case 0:

               float f2 = Math.round(afloat[j]);
               float f6 = Math.round(afloat[++j]);
               j++;
               this.spr_u250F__u2013_/* $VF was: spr┏– */(f2, f6);
               break;
            case 1:
               float f1 = Math.round(afloat[j]);
               float f5 = Math.round(afloat[++j]);
               j++;
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(f1, f5);
               break;
            case 2:
               float f = Math.round(afloat[j]);
               float f4 = Math.round(afloat[++j]);
               float f7 = Math.round(afloat[++j]);
               float f9 = Math.round(afloat[++j]);
               j++;
               this.spr_u257D__u2018_/* $VF was: spr╽‘ */(f, f4, f7, f9);
               break;
            case 3:
               float f10 = Math.round(afloat[j]);
               float f3 = Math.round(afloat[++j]);
               float f11 = Math.round(afloat[++j]);
               float f8 = Math.round(afloat[++j]);
               float f12 = Math.round(afloat[++j]);
               float f13 = Math.round(afloat[++j]);
               j++;
               this.spr_u21C6__u2019_/* $VF was: spr⇆’ */(f10, f3, f11, f8, f12, f13);
               break;
            case 4:
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
         }
      }
   }

   public boolean spr_u2578__u2042__uFEFF__u2014_/* $VF was: spr╸⁂﻿— */(sprtnca<sprgeja> sprtnca, sprfqja sprfqja, sprfvja sprfvja) {
      sprgeja sprgeja = (sprgeja)sprtnca.spr_u2031_;
      spricga spricga = null;
      if (sprgeja == null) {
         return false;
      }

      if (this.getPathIterator(null).isDone()) {
         sprgeja.spr_u25A0__u253F_/* $VF was: spr■┿ */(0.0F);
         sprgeja.spr_u2514__u253F_/* $VF was: spr└┿ */(0.0F);
         sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(0.0F);
         sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(0.0F);
         return true;
      }

      if ((spricga = (spricga)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */()).spr_u2154__u2042__uFEFF__u2014_/* $VF was: spr⅔⁂﻿— */(sprfqja, 25.0F)) {
         float[] afloat = spricga.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();
         sprsuja sprsujax;
         sprsuja sprsujax__local339_18 = sprsujax = new sprsuja(afloat[0], afloat[1]);
         sprgeja.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsujax__local339_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         sprgeja.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsujax__local339_18.spr_u3181_());
         if (spricga.spr_u2528__u2519_/* $VF was: spr┨┙ */() == 1) {
            sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(0.0F);
            sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(0.0F);
            return true;
         }

         sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprsujax__local339_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprsujax__local339_18.spr_u3181_());

         int i;
         for (int j = i = 1; j < afloat.length / 2; j = ++i) {
            if ((sprsujax__local339_18 = new sprsuja(afloat[i * 2], afloat[i * 2 + 1])).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
               sprgeja.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsujax__local339_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            }

            if (sprsujax__local339_18.spr_u3181_() < sprgeja.spr_u3181_()) {
               sprgeja.spr_u2514__u253F_/* $VF was: spr└┿ */(sprsujax__local339_18.spr_u3181_());
            }

            if (sprsujax__local339_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
               sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprsujax__local339_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            }

            if (sprsujax__local339_18.spr_u3181_() > sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
               sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprsujax__local339_18.spr_u3181_());
            }
         }

         sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprgeja.spr_u3181_());
         if (sprfvja != null) {
            float f1 = sprfvja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 1.0F ? 1.0F : sprfvja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            float f = f1 / 2.0F;
            sprgeja.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f);
            sprgeja.spr_u2514__u253F_/* $VF was: spr└┿ */(sprgeja.spr_u3181_() - f);
            sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + f1);
            sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + f1);
         }
      }

      return true;
   }

   public void spr_u21A1__u2042__uFEFF__u2014_/* $VF was: spr↡⁂﻿— */() {
      ArrayList arraylist = new ArrayList();
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat = new float[6];
         boolean flag = true;
         arraylist.add((byte)pathiterator.currentSegment(afloat));
         pathiterator1 = pathiterator;
         pathiterator.next();
      }

      this.spr_u2504_/* $VF was: spr┄ */();

      for (int i = 0; i < arraylist.size(); ++i) {
         switch ((Byte)arraylist.get(i)) {
            case 0:

               this.spr_u250F__u2013_/* $VF was: spr┏– */(Float.NaN, Float.NaN);
               break;
            case 1:
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(Float.NaN, Float.NaN);
               break;
            case 2:
               this.spr_u257D__u2018_/* $VF was: spr╽‘ */(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
               break;
            case 3:
               this.spr_u21C6__u2019_/* $VF was: spr⇆’ */(Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN);
               break;
            case 4:
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
         }
      }
   }

   public int spr_u246B__u203B__uFEFF__u2014_/* $VF was: spr⑫※﻿— */() {
      int i = 0;

      PathIterator pathiterator;
      for (PathIterator pathiterator1 = pathiterator = this.getPathIterator(null); !pathiterator1.isDone(); pathiterator1 = pathiterator) {
         float[] afloat = new float[6];
         boolean flag = true;
         switch ((byte)pathiterator.currentSegment(afloat)) {
            case 0:
               i++;


               pathiterator1 = pathiterator;
               break;
            case 1:
               i++;
               pathiterator1 = pathiterator;
               break;
            case 2:
               i += 2;
               pathiterator1 = pathiterator;
               break;
            case 3:
               i += 3;
               pathiterator1 = pathiterator;
               break;
            case 4:
            default:
               pathiterator1 = pathiterator;
         }

         pathiterator1.next();
      }

      return i;
   }

   public sprsuja spr_u2156__u2509_/* $VF was: spr⅖┉ */() {
      Point2D point2d;
      return (point2d = this.spr_uFE3C__u2046__uFEFF__u2014_/* $VF was: spr︼⁆﻿— */()) != null ? new sprsuja((float)point2d.getX(), (float)point2d.getY()) : null;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new spricga(this);
   }

   public int spr_u2528__u2519_/* $VF was: spr┨┙ */() {
      return this.spr_u2584__u2046__uFEFF__u2014_/* $VF was: spr▄⁆﻿— */() / 2;
   }

   public void spr_u252F__u2042__uFEFF__u2014_/* $VF was: spr┯⁂﻿— */(Shape shape) {
      this.spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(shape, !this.spr_u25A7__u2042__uFEFF__u2014_/* $VF was: spr▧⁂﻿— */());
   }

   public void spr_u2446__u2042__uFEFF__u2014_/* $VF was: spr⑆⁂﻿— */() {
      this.spr_u2020_.clear();
   }

   public float[] spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */() {
      float[] afloat2 = new float[6];
      boolean flag = true;
      float[] afloat = afloat2;
      afloat2 = new float[20];
      flag = true;
      float[] afloat1 = afloat2;
      int i = 0;

      PathIterator pathiterator;
      for (PathIterator pathiterator1 = pathiterator = this.getPathIterator(null); !pathiterator1.isDone(); pathiterator1 = pathiterator) {
         byte b0 = (byte)pathiterator.currentSegment(afloat);
         if (i + 6 >= afloat1.length) {
            int j;
            if ((j = afloat1.length) > 500) {
               j = 500;
            }

            afloat1 = Arrays.copyOf(afloat1, afloat1.length + j);
         }

         PathIterator pathiterator2;
         switch (b0) {
            case 0:

               afloat1[i++] = afloat[0];
               afloat1[i++] = afloat[1];
               pathiterator2 = pathiterator;
               break;
            case 1:
               afloat1[i++] = afloat[0];
               afloat1[i++] = afloat[1];
               pathiterator2 = pathiterator;
               break;
            case 2:
               afloat1[i++] = afloat[0];
               afloat1[i++] = afloat[1];
               afloat1[i++] = afloat[2];
               afloat1[i++] = afloat[3];
               pathiterator2 = pathiterator;
               break;
            case 3:
               afloat1[i++] = afloat[0];
               afloat1[i++] = afloat[1];
               afloat1[i++] = afloat[2];
               afloat1[i++] = afloat[3];
               afloat1[i++] = afloat[4];
               afloat1[i++] = afloat[5];
            default:
               pathiterator2 = pathiterator;
         }

         pathiterator2.next();
      }

      return Arrays.copyOf(afloat1, i);
   }

   @Override
   public Shape spr_u2026__u2046__uFEFF__u2014_/* $VF was: spr…⁆﻿— */(AffineTransform affinetransform) {
      spricga spricga = (spricga)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      if (affinetransform != null) {
         spricga.spr_u251E__u2046__uFEFF__u2014_/* $VF was: spr┞⁆﻿— */(affinetransform);
      }

      return spricga;
   }

   @Override
   public PathIterator getPathIterator(AffineTransform affinetransform, double d0) {
      return new sprlbga(this.getPathIterator(affinetransform), d0);
   }

   public void spr_u2031__u203B__uFEFF__u2014_/* $VF was: spr‱※﻿— */() {
      ArrayList arraylist = new ArrayList();
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat = new float[6];
         boolean flag = true;
         arraylist.add((byte)pathiterator.currentSegment(afloat));
         pathiterator1 = pathiterator;
         pathiterator.next();
      }

      this.spr_u2504_/* $VF was: spr┄ */();

int i; // recovered missing int local from for initializer
      for (int j = i = 0; j < arraylist.size(); j = ++i) {
         switch ((Byte)arraylist.get(i)) {
            case 0:

               this.spr_u250F__u2013_/* $VF was: spr┏– */(0.0F, 0.0F);
               break;
            case 1:
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(0.0F, 0.0F);
               break;
            case 2:
               this.spr_u257D__u2018_/* $VF was: spr╽‘ */(0.0F, 0.0F, 0.0F, 0.0F);
               break;
            case 3:
               this.spr_u21C6__u2019_/* $VF was: spr⇆’ */(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
               break;
            case 4:
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
         }
      }
   }

   public void spr_u25A4__u2444_/* $VF was: spr▤⑄ */() {
      float[] afloat = this.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();
      int i = 0;
      int j = afloat.length / 2;

      for (int l2 = i; l2 < j; l2 = i) {
         int k = i++;
         int l = i;
         l2 = afloat.length;
         i++;
         int i1;
         int j1 = (i1 = l2 - i) + 1;
         float f = afloat[k];
         float f1 = afloat[l];
         afloat[k] = afloat[i1];
         afloat[l] = afloat[j1];
         afloat[i1] = f;
         afloat[j1] = f1;
      }

      byte[] abyte = this.spr_u215F__u253A_/* $VF was: spr⅟┺ */();
      ArrayList arraylist = new ArrayList();
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat1 = new float[6];
         boolean flag2 = true;
         arraylist.add((byte)pathiterator.currentSegment(afloat1));
         pathiterator1 = pathiterator;
         pathiterator.next();
      }

      super.spr_u2504_/* $VF was: spr┄ */();
      ArrayList arraylist1 = new ArrayList(arraylist.size());
      boolean flag = false;
      boolean flag1 = false;

      int l1;
      for (int j2 = l1 = arraylist.size() - 1; j2 >= 0; j2 = --l1) {
         byte b0;
         if ((b0 = (Byte)arraylist.get(l1)) == 4) {
            arraylist1.add((byte)0);
            flag1 = true;
            flag = true;
         } else if (b0 != 1 && b0 != 3 && b0 != 2) {
            if (b0 == 0) {
               if (flag) {
                  arraylist1.add((byte)4);
                  flag = false;
                  flag1 = false;
               } else if (arraylist1.size() < arraylist.size()) {
                  arraylist1.add((byte)0);
               }
            }
         } else if (!flag1) {
            arraylist1.add((byte)0);
            flag1 = true;
            arraylist1.add(b0);
         } else {
            arraylist1.add(b0);
         }
      }

      l1 = 0;

      int i2;
      for (int k2 = i2 = 0; k2 < arraylist1.size(); k2 = ++i2) {
         switch ((Byte)arraylist1.get(i2)) {
            case 0:

               this.spr_u250F__u2013_/* $VF was: spr┏– */(afloat[l1], afloat[++l1]);
               l1++;
               break;
            case 1:
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(afloat[l1], afloat[++l1]);
               l1++;
               break;
            case 2:
               this.spr_u257D__u2018_/* $VF was: spr╽‘ */(afloat[l1], afloat[++l1], afloat[++l1], afloat[++l1]);
               l1++;
               break;
            case 3:
               if (afloat.length < l1 + 6) {
                  this.spr_u257D__u2018_/* $VF was: spr╽‘ */(afloat[l1], afloat[++l1], afloat[++l1], afloat[++l1]);
                  l1++;
               } else {
                  this.spr_u21C6__u2019_/* $VF was: spr⇆’ */(afloat[l1], afloat[++l1], afloat[++l1], afloat[++l1], afloat[++l1], afloat[++l1]);
                  l1++;
               }
               break;
            case 4:
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
         }
      }

      HashSet hashset = new HashSet();

      for (Integer integer : this.spr_u2020_) {
         int k1;
         if ((k1 = abyte.length - 1 - (integer + 1)) <= abyte.length - 1 && k1 > 0) {
            hashset.add(k1);
         }
      }

      this.spr_u2020_ = hashset;
   }

   public boolean spr_u2593__u2042__uFEFF__u2014_/* $VF was: spr▓⁂﻿— */() {
      PathIterator pathiterator;
      PathIterator pathiterator1 = pathiterator = this.getPathIterator(null);

      while (!pathiterator1.isDone()) {
         float[] afloat = new float[6];
         boolean flag = true;
         if ((byte)pathiterator.currentSegment(afloat) == 3) {
            return true;
         }

         pathiterator1 = pathiterator;
         pathiterator.next();
      }

      return false;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u25A4__u2046__uFEFF__u2014_/* $VF was: spr▤⁆﻿— */(spr_u2509__u2042__uFEFF__u2014_/* $VF was: spr┉⁂﻿— */(0));
      this.spr_u2020_.clear();
   }

   public boolean spr_u215C__u2042__uFEFF__u2014_/* $VF was: spr⅜⁂﻿— */(sprtnca<sprpeja> sprtnca, sprfqja sprfqja, sprfvja sprfvja) {
      sprgeja sprgeja = new sprgeja();
      spricga spricga = this;
      sprpeja sprpeja = (sprpeja)sprtnca.spr_u2031_;
      if (spricga != null && sprpeja != null) {
         if (!spricga.spr_u2578__u2042__uFEFF__u2014_/* $VF was: spr╸⁂﻿— */(new sprtnca<>(sprgeja), sprfqja, sprfvja)) {
            return false;
         }

         sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */((int)sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         sprpeja.spr_u2122__u00A7_/* $VF was: spr™§ */((int)sprgeja.spr_u3181_());
         sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */((int)Math.ceil(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
         sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */((int)Math.ceil(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
         return true;
      } else {
         return false;
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2020_.clear();
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public boolean spr_u2154__u2042__uFEFF__u2014_/* $VF was: spr⅔⁂﻿— */(sprfqja sprfqja, float f) {
      ArrayList arraylist = new ArrayList();
      ArrayList arraylist1 = new ArrayList();
      if (sprfqja != null) {
         Rectangle2D rectangle2d = this.getBounds2D();
         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u252F__u2042__uFEFF__u2014_/* $VF was: spr┯⁂﻿— */(sprfqja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().createTransformedShape(rectangle2d));
      }

      if (!this.spr_u2593__u2042__uFEFF__u2014_/* $VF was: spr▓⁂﻿— */()) {
         return true;
      }

      float[] afloat = this.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();
      byte[] abyte = this.spr_u215F__u253A_/* $VF was: spr⅟┺ */();
      int i;
      int l = i = 0;

      while (true) {
         if (l >= afloat.length / 2) {
            break;
         }

         sprsuja sprsujax = new sprsuja(afloat[i * 2], afloat[i * 2 + 1]);
         byte b0;
         if (((b0 = abyte[i]) & 3) == 3) {
            if (!spr_u25A9__u2042__uFEFF__u2014_/* $VF was: spr▩⁂﻿— */(afloat, i, Math.abs(f), arraylist, arraylist1)) {
               sprsuja sprsujax__local774_24 = new sprsuja(0.0F, 0.0F);
               arraylist = new ArrayList();
               arraylist1 = new ArrayList();
               b0 = 0;
               arraylist.add(sprsujax__local774_24);
               arraylist1.add(b0);
               b0 = 1;
               arraylist.add(sprsujax__local774_24);
               arraylist1.add(b0);
               arraylist.add(sprsujax__local774_24);
               arraylist1.add(b0);
               arraylist.add(sprsujax__local774_24);
               arraylist1.add(b0);
               break;
            }

            i += 2;
         } else {
            arraylist.add(sprsujax);
            arraylist1.add(b0);
         }

         l = ++i;
      }

      this.spr_u2504_/* $VF was: spr┄ */();

      for (int k = i = 0; k < arraylist1.size(); k = ++i) {
         int j;
         switch (j = (Byte)arraylist1.get(i) & 0xFF) {
            case 0:

               this.spr_u250F__u2013_/* $VF was: spr┏– */(((sprsuja)arraylist.get(i)).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ((sprsuja)arraylist.get(i)).spr_u3181_());
               break;
            case 1:
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(((sprsuja)arraylist.get(i)).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ((sprsuja)arraylist.get(i)).spr_u3181_());
               break;
            case 2:
            case 3:
            default:
               throw new IllegalStateException(
                  new StringBuilder()
                     .insert(0, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0000)\u000f3\u0007;N/\u000f+\u0006\u007f\u001e0\u00071\u001a\u007f\u001a&\u001e:S"))
                     .append(j)
                     .toString()
               );
            case 4:
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
               break;
            case 129:
            case 161:
               this.spr_u2243__u00A9_/* $VF was: spr≃© */(((sprsuja)arraylist.get(i)).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ((sprsuja)arraylist.get(i)).spr_u3181_());
               this.spr_u252B__u00AE_/* $VF was: spr┫® */();
         }
      }

      return true;
   }

   public spricga() {
   }

   @Override
   public void spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(Shape shape, boolean i) {
      super.spr_u252D__u2046__uFEFF__u2014_/* $VF was: spr┭⁆﻿— */(shape, (boolean)i);
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      return this.clone();
   }

   public static boolean spr_u2581__u2042__uFEFF__u2014_/* $VF was: spr▁⁂﻿— */(
      float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, List<sprsuja> list
   ) {
      float f9;
      float f10;
      float f11;
      float f12;
      float f13;
      float f14;
      float f15;
      float f16;
      float f17;
      float f23;
      boolean flag;
      boolean flag1;
      boolean flag2;
      label65: {
         flag = false;
         flag1 = false;
         f9 = f2 - f;
         f10 = f3 - f1;
         f11 = f4 - f;
         f12 = f5 - f1;
         f13 = f6 - f;
         f14 = f7 - f1;
         f15 = f6 - f4;
         f16 = f7 - f5;
         f23 = f8;
         if ((f17 = f13 * f13 + f14 * f14) < f23) {
            float f35 = f9 * f9 + f10 * f10;
            float f36 = f11 * f11 + f12 * f12;
            if (f35 < f23 && f36 < f23) {
               flag2 = flag = true;
               break label65;
            }

            flag1 = true;
         }

         flag2 = flag;
      }

      label58: {
         if (!flag2 && !flag1) {
            float f24 = f23 * f17;
            float f18 = f9 * f13 + f10 * f14;
            float f19 = f10 * f13 - f9 * f14;
            float f20 = f11 * f13 + f12 * f14;
            float f21 = f12 * f13 - f11 * f14;
            float f22 = f15 * f13 + f16 * f14;
            if (f19 * f19 > f24) {
               flag1 = true;
               flag2 = flag;
               break label58;
            }

            if (f21 * f21 > f24) {
               flag1 = true;
               flag2 = flag;
               break label58;
            }

            if (f18 < 0.0 && f18 * f18 > f24) {
               flag1 = true;
               flag2 = flag;
               break label58;
            }

            if (f22 < 0.0 && f22 * f22 > f24) {
               flag1 = true;
               flag2 = flag;
               break label58;
            }

            if (f18 >= f20) {
               flag1 = true;
            }
         }

         flag2 = flag;
      }

      if (flag2) {
         list.add(new sprsuja(f6, f7));
         return true;
      }

      if (i >= 15) {
         return false;
      }

      float f25 = (f + f2) * 0.5F;
      float f26 = (f1 + f3) * 0.5F;
      float f27 = (f + 2.0F * f2 + f4) * 0.25F;
      float f28 = (f1 + 2.0F * f3 + f5) * 0.25F;
      float f31 = (f2 + 2.0F * f4 + f6) * 0.25F;
      float f32 = (f3 + 2.0F * f5 + f7) * 0.25F;
      float f33 = (f4 + f6) * 0.5F;
      float f34 = (f5 + f7) * 0.5F;
      float f29 = (f27 + f31) * 0.5F;
      float f30 = (f28 + f32) * 0.5F;
      return !spr_u2581__u2042__uFEFF__u2014_/* $VF was: spr▁⁂﻿— */(f, f1, f25, f26, f27, f28, f29, f30, f8, i + 1, list)
         ? false
         : spr_u2581__u2042__uFEFF__u2014_/* $VF was: spr▁⁂﻿— */(f29, f30, f31, f32, f33, f34, f6, f7, f8, i + 1, list);
   }

   public int spr_u2584__u2046__uFEFF__u2014_/* $VF was: spr▄⁆﻿— */() {
      return this.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */().length;
   }

   public boolean spr_u322E__u20DE__u2020__uFEFF__u2014_/* $VF was: spr㈮⃞†﻿— */() {
      byte[] abyte;
      return (abyte = this.spr_u215F__u253A_/* $VF was: spr⅟┺ */()).length == 0 ? true : (abyte[abyte.length - 1] & 255 & 128) == 128;
   }

   public spricga(int i, int j) {
      super(i, j);
   }

   private void spr_u2546__u2046__uFEFF__u2014_() {
      ArrayList var1 = new ArrayList();
      boolean var2 = true;
      PathIterator var3;
      PathIterator var10000 = var3 = this.getPathIterator((AffineTransform)null);

      while(!var10000.isDone()) {
         float[] var10002 = new float[6];
         boolean var10004 = true;
         byte var4;
         var1.add(var4 = (byte)var3.currentSegment(var10002));
         if (var4 == 2) {
            var2 = false;
         }

         var10000 = var3;
         var3.next();
      }

      if (!var2) {
         float[] var15 = this.spr_u25A8__u2042__uFEFF__u2014_();
         this.spr_u2504_();
         int var16 = 0;
         Iterator var5 = var1.iterator();

         while(var5.hasNext()) {
            switch ((Byte)var5.next()) {
               case 0:

                  float var28 = var15[var16];
                  ++var16;
                  this.spr_u250F__u2013_(var28, var15[var16]);
                  ++var16;
                  break;
               case 1:
                  float var27 = var15[var16];
                  ++var16;
                  this.spr_u2243__u00A9_(var27, var15[var16]);
                  ++var16;
                  break;
               case 2:
                  float var7 = var15[var16 - 2];
                  float var11 = var15[var16 - 1];
                  float var31 = var15[var16] - var7;
                  ++var16;
                  float var8 = var7 + 0.6666667F * var31;
                  var31 = var15[var16];
                  ++var16;
                  float var12 = var11 + 0.6666667F * (var31 - var11);
                  float var10 = var15[var16];
                  ++var16;
                  float var14 = var15[var16];
                  ++var16;
                  float var9 = var8 + 0.33333334F * (var10 - var7);
                  float var13 = var12 + 0.33333334F * (var14 - var11);
                  this.spr_u21C6__u2019_(var8, var12, var9, var13, var10, var14);
                  break;
               case 3:
                  float var10001 = var15[var16];
                  ++var16;
                  float var29 = var15[var16];
                  ++var16;
                  float var10003 = var15[var16];
                  ++var16;
                  float var30 = var15[var16];
                  ++var16;
                  float var10005 = var15[var16];
                  ++var16;
                  this.spr_u21C6__u2019_(var10001, var29, var10003, var30, var10005, var15[var16]);
                  ++var16;
                  break;
               case 4:
                  this.spr_u252B__u00AE_();
            }
         }

      }
   }

   private static boolean spr_u25A9__u2042__uFEFF__u2014_(float[] arg0, int arg1, float arg2, java.util.List<com.spire.presentation.packages.sprsuja> arg3, java.util.List<java.lang.Byte> arg4) {
      if (arg1 <= 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = (arg1 + 2);
         int recoveredValue1 = arg0.length;
         int recoveredValue2 = (recoveredValue1 / 2);
         if (recoveredValue0 < recoveredValue2) {
            com.spire.presentation.packages.sprsuja recoveredValue11 = new com.spire.presentation.packages.sprsuja((float)((arg0[((((arg1 - 1)) * 2))])), (float)((arg0[((((((arg1 - 1)) * 2)) + 1))])));
            com.spire.presentation.packages.sprsuja recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprsuja recoveredValue19 = new com.spire.presentation.packages.sprsuja((float)((arg0[((arg1 * 2))])), (float)((arg0[((((arg1 * 2)) + 1))])));
            com.spire.presentation.packages.sprsuja recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.sprsuja recoveredValue29 = new com.spire.presentation.packages.sprsuja((float)((arg0[((((arg1 + 1)) * 2))])), (float)((arg0[((((((arg1 + 1)) * 2)) + 1))])));
            com.spire.presentation.packages.sprsuja recoveredValue30 = recoveredValue29;
            com.spire.presentation.packages.sprsuja recoveredValue39 = new com.spire.presentation.packages.sprsuja((float)((arg0[((((arg1 + 2)) * 2))])), (float)((arg0[((((((arg1 + 2)) * 2)) + 1))])));
            com.spire.presentation.packages.sprsuja recoveredValue40 = recoveredValue39;
            java.util.ArrayList recoveredValue42 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue43 = recoveredValue42;
            float recoveredValue44 = ((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u2546__uFEFF__u2014_();
            float recoveredValue45 = ((com.spire.presentation.packages.sprsuja)(recoveredValue12)).spr_u3181_();
            float recoveredValue46 = ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u2546__uFEFF__u2014_();
            float recoveredValue47 = ((com.spire.presentation.packages.sprsuja)(recoveredValue20)).spr_u3181_();
            float recoveredValue48 = ((com.spire.presentation.packages.sprsuja)(recoveredValue30)).spr_u2546__uFEFF__u2014_();
            float recoveredValue49 = ((com.spire.presentation.packages.sprsuja)(recoveredValue30)).spr_u3181_();
            float recoveredValue50 = ((com.spire.presentation.packages.sprsuja)(recoveredValue40)).spr_u2546__uFEFF__u2014_();
            float recoveredValue51 = ((com.spire.presentation.packages.sprsuja)(recoveredValue40)).spr_u3181_();
            boolean recoveredValue52 = com.spire.presentation.packages.spricga.spr_u2581__u2042__uFEFF__u2014_((float)(recoveredValue44), (float)(recoveredValue45), (float)(recoveredValue46), (float)(recoveredValue47), (float)(recoveredValue48), (float)(recoveredValue49), (float)(recoveredValue50), (float)(recoveredValue51), (float)(arg2), (int)(0), (java.util.List)(recoveredValue43));
            if ((recoveredValue52 ? 1 : 0) != 0) {
               int recoveredValue53 = ((java.util.List)(recoveredValue43)).size();
               if (recoveredValue53 <= 0) {
                  int recoveredValue54 = 1;
                  int recoveredValue55 = 1;
                  int recoveredValue56 = (int)(recoveredValue55);
                  int recoveredValue57 = (int)(1);
                  looprecoveredValue58: while (true) {
                     int recoveredValue59 = ((java.util.List)(recoveredValue43)).size();
                     if (recoveredValue57 >= recoveredValue59) {
                        ((java.util.List)(recoveredValue43)).clear();
                        return ((1 & 1) != 0);
                     } else {
                        java.lang.Object recoveredValue60 = ((java.util.List)(recoveredValue43)).get((int)(recoveredValue56));
                        com.spire.presentation.packages.sprsuja recoveredValue61 = (com.spire.presentation.packages.sprsuja)(recoveredValue60);
                        com.spire.presentation.packages.sprsuja recoveredValue62 = recoveredValue61;
                        boolean recoveredValue63 = ((java.util.List)(arg3)).add((java.lang.Object)(recoveredValue62));
                        int recoveredValue64 = recoveredValue56 + (1);
                        java.lang.Byte recoveredValue65 = java.lang.Byte.valueOf((byte)((byte)(recoveredValue54)));
                        boolean recoveredValue66 = ((java.util.List)(arg4)).add((java.lang.Object)(recoveredValue65));
                        int recoveredValue67 = (int)(recoveredValue64);
                        int recoveredValue68 = (int)(recoveredValue64);
                        recoveredValue56 = recoveredValue67;
                        recoveredValue57 = recoveredValue68;
                        continue looprecoveredValue58;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue69 = ((java.util.List)(recoveredValue43)).get((int)(0));
                  boolean recoveredValue70 = ((java.util.List)(arg3)).add((java.lang.Object)(recoveredValue69));
                  int recoveredValue71 = 1;
                  java.lang.Byte recoveredValue72 = java.lang.Byte.valueOf((byte)((byte)(recoveredValue71)));
                  boolean recoveredValue73 = ((java.util.List)(arg4)).add((java.lang.Object)(recoveredValue72));
                  int recoveredValue74 = 1;
                  int recoveredValue75 = 1;
                  int recoveredValue76 = (int)(recoveredValue75);
                  int recoveredValue77 = (int)(1);
                  looprecoveredValue78: while (true) {
                     int recoveredValue79 = ((java.util.List)(recoveredValue43)).size();
                     if (recoveredValue77 >= recoveredValue79) {
                        ((java.util.List)(recoveredValue43)).clear();
                        return ((1 & 1) != 0);
                     } else {
                        java.lang.Object recoveredValue80 = ((java.util.List)(recoveredValue43)).get((int)(recoveredValue76));
                        com.spire.presentation.packages.sprsuja recoveredValue81 = (com.spire.presentation.packages.sprsuja)(recoveredValue80);
                        com.spire.presentation.packages.sprsuja recoveredValue82 = recoveredValue81;
                        boolean recoveredValue83 = ((java.util.List)(arg3)).add((java.lang.Object)(recoveredValue82));
                        int recoveredValue84 = recoveredValue76 + (1);
                        java.lang.Byte recoveredValue85 = java.lang.Byte.valueOf((byte)((byte)(recoveredValue74)));
                        boolean recoveredValue86 = ((java.util.List)(arg4)).add((java.lang.Object)(recoveredValue85));
                        int recoveredValue87 = (int)(recoveredValue84);
                        int recoveredValue88 = (int)(recoveredValue84);
                        recoveredValue76 = recoveredValue87;
                        recoveredValue77 = recoveredValue88;
                        continue looprecoveredValue78;
                     }
                  }
               }
            } else {
               ((java.util.List)(recoveredValue43)).clear();
               return ((0 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }
}
