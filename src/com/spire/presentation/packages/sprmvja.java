package com.spire.presentation.packages;

import java.awt.Shape;
import java.awt.geom.PathIterator;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public final class sprmvja implements sprkq {
   private byte[] spr_u201D_;
   private sprsuja[] spr_u2031_;

   public byte[] spr_u215F__u253A_/* $VF was: spr⅟┺ */() {
      return this.spr_u201D_;
   }

   public void spr_u250A__u2539_/* $VF was: spr┊┹ */(sprsuja[] asprsuja) {
      this.spr_u2031_ = asprsuja;
   }

   public void spr_u25A5__u233B__uFEFF__u2014_/* $VF was: spr▥⌻﻿— */(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprmvja sprmvja = new sprmvja();
      if (this.spr_u201D_ == null || this.spr_u2031_ == null) {
         return sprmvja;
      }

      if (this.spr_u201D_.length != 0 && this.spr_u2031_.length != 0) {
         byte[] abyte1 = new byte[this.spr_u201D_.length];
         boolean flag = true;
         byte[] abyte = abyte1;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, this.spr_u201D_.length);
         sprsuja[] asprsuja1 = new sprsuja[this.spr_u2031_.length];
         flag = true;
         sprsuja[] asprsuja = asprsuja1;

         int i;
         for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
            int k = i;
            sprsuja sprsuja = new sprsuja(this.spr_u2031_[i].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u2031_[i].spr_u3181_());
            i++;
            asprsuja[k] = sprsuja;
         }

         sprmvja.spr_u250A__u2539_/* $VF was: spr┊┹ */(asprsuja);
         sprmvja.spr_u25A5__u233B__uFEFF__u2014_/* $VF was: spr▥⌻﻿— */(abyte);
         return sprmvja;
      } else {
         sprsuja[] asprsuja2 = new sprsuja[0];
         boolean flag1 = true;
         sprmvja.spr_u250A__u2539_/* $VF was: spr┊┹ */(asprsuja2);
         byte[] abyte2 = new byte[0];
         boolean flag2 = true;
         sprmvja.spr_u25A5__u233B__uFEFF__u2014_/* $VF was: spr▥⌻﻿— */(abyte2);
         return sprmvja;
      }
   }

   public sprsuja[] spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      return this.spr_u2031_;
   }

   public sprmvja(Shape shape) {
      spricga spricga;
      HashSet hashset;
      if (shape instanceof spricga) {
         hashset = (spricga = (spricga)shape).spr_u2503__u2042__uFEFF__u2014_/* $VF was: spr┃⁂﻿— */();
      } else {
         spricga = new spricga(shape);
         hashset = new HashSet();
      }

      byte[] abyte1 = new byte[20];
      int i1 = 1;
      byte[] abyte = abyte1;
      float[] afloat1 = new float[6];
      i1 = 1;
      float[] afloat = afloat1;
      sprsuja[] asprsuja1 = new sprsuja[20];
      i1 = 1;
      sprsuja[] asprsuja = asprsuja1;
      int i = 0;
      int j = 0;

      PathIterator pathiterator;
      for (PathIterator pathiterator1 = pathiterator = spricga.getPathIterator(null); !pathiterator1.isDone(); pathiterator1 = pathiterator) {
         byte b0 = (byte)pathiterator.currentSegment(afloat);
         if (i + 3 >= abyte.length) {
            int k;
            if ((k = abyte.length) > 500) {
               k = 500;
            }

            abyte = Arrays.copyOf(abyte, abyte.length + k);
         }

         if (j + 6 >= asprsuja.length) {
            int l;
            if ((l = asprsuja.length) > 500) {
               l = 500;
            }

            asprsuja = Arrays.copyOf(asprsuja, asprsuja.length + l);
         }

         PathIterator pathiterator2;
         switch (b0) {
            case 0:

               abyte[i++] = b0;
               pathiterator2 = pathiterator;
               asprsuja[j++] = new sprsuja(afloat[0], afloat[1]);
               break;
            case 1:
               abyte[i++] = b0;
               pathiterator2 = pathiterator;
               asprsuja[j++] = new sprsuja(afloat[0], afloat[1]);
               break;
            case 2:
               abyte[i++] = b0;
               abyte[i++] = b0;
               pathiterator2 = pathiterator;
               asprsuja[j++] = new sprsuja(afloat[0], afloat[1]);
               asprsuja[j++] = new sprsuja(afloat[2], afloat[3]);
               break;
            case 3:
               abyte[i++] = b0;
               abyte[i++] = b0;
               abyte[i++] = b0;
               pathiterator2 = pathiterator;
               asprsuja[j++] = new sprsuja(afloat[0], afloat[1]);
               asprsuja[j++] = new sprsuja(afloat[2], afloat[3]);
               asprsuja[j++] = new sprsuja(afloat[4], afloat[5]);
               break;
            case 4:
               abyte[i - 1] = (byte)(abyte[i - 1] | 128);
            default:
               pathiterator2 = pathiterator;
         }

         pathiterator2.next();
      }

      Iterator iterator;
      Iterator iterator1 = iterator = hashset.iterator();

      while (iterator1.hasNext()) {
         Integer integer = (Integer)iterator.next();
         iterator1 = iterator;
         i1 = integer;
         abyte[i1] = (byte)(abyte[i1] | 32);
      }

      this.spr_u25A5__u233B__uFEFF__u2014_/* $VF was: spr▥⌻﻿— */(Arrays.copyOf(abyte, i));
      this.spr_u250A__u2539_/* $VF was: spr┊┹ */(Arrays.copyOf(asprsuja, j));
   }

   public sprmvja() {
   }
}
