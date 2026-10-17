package com.spire.presentation.packages;

import java.util.Arrays;

public class spraaea {
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 4;
   private float[] spr_u2020_;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 10;
   private int spr_u201D_;
   public static final int spr_u2031_ = 6;

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u201D_ = i;
   }

   public static spraaea spr_u232B__u2120_/* $VF was: spr⌫℠ */(float f, float f1, float f2, float f3) {
      float[] afloat = new float[4];
      boolean flag = true;
      afloat[0] = f;
      afloat[1] = f1;
      afloat[2] = f2;
      afloat[3] = f3;
      return new spraaea(6, afloat);
   }

   public sprsuja spr_u2521__u2121_/* $VF was: spr┡℡ */() {
      switch (this.spr_u201D_) {
         case 2:
            return new sprsuja(this.spr_u2020_[0], this.spr_u2020_[1]);
         case 3:
         case 5:
         case 7:
         case 9:
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("=)\u0018 \u0013$\u0018e\u0000<\u0004 T"))
                  .append(this.spr_u201D_)
                  .append(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("`P/D`e4D/]%\u007f4S-\u0016"))
                  .toString()
            );
         case 4:
            return new sprsuja(this.spr_u2020_[0], this.spr_u2020_[1]);
         case 6:
            return new sprsuja(this.spr_u2020_[2], this.spr_u2020_[3]);
         case 8:
            return new sprsuja(this.spr_u2020_[4], this.spr_u2020_[5]);
         case 10:

            return null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 4 << 4 ^ 2 << 1;
      int i2 = 4 << 4 ^ 3 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public spraaea(spraaea spraaea) {
      this(spraaea.spr_u2583_/* $VF was: spr▃ */(), Arrays.copyOf(spraaea.spr_u2020_, spraaea.spr_u2020_.length));
   }

   public static spraaea spr_u322C__u20DD__u2122_/* $VF was: spr㈬⃝™ */(float f, float f1, float f2, float f3, float f4, float f5) {
      float[] afloat = new float[6];
      boolean flag = true;
      afloat[0] = f;
      afloat[1] = f1;
      afloat[2] = f2;
      afloat[3] = f3;
      afloat[4] = f4;
      afloat[5] = f5;
      return new spraaea(8, afloat);
   }

   public static spraaea spr_u252F__u2121_/* $VF was: spr┯℡ */(float f, float f1) {
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = f;
      afloat[1] = f1;
      return new spraaea(4, afloat);
   }

   public static spraaea spr_u25A8__u2121_/* $VF was: spr▨℡ */() {
      float[] afloat = new float[0];
      boolean flag = true;
      return new spraaea(10, afloat);
   }

   public void spr_u233A__u2121_/* $VF was: spr⌺℡ */(sprjea sprjea) {
      switch (this.spr_u201D_) {
         case 2:

            sprjea.spr_u250F__u2013_/* $VF was: spr┏– */(this.spr_u2020_[0], this.spr_u2020_[1]);
         case 3:
         case 5:
         case 7:
         case 9:
         default:
            return;
         case 4:
            sprjea.spr_u2243__u00A9_/* $VF was: spr≃© */(this.spr_u2020_[0], this.spr_u2020_[1]);
            return;
         case 6:
            sprjea.spr_u257D__u2018_/* $VF was: spr╽‘ */(this.spr_u2020_[0], this.spr_u2020_[1], this.spr_u2020_[2], this.spr_u2020_[3]);
            return;
         case 8:
            sprjea.spr_u21C6__u2019_/* $VF was: spr⇆’ */(this.spr_u2020_[0], this.spr_u2020_[1], this.spr_u2020_[2], this.spr_u2020_[3], this.spr_u2020_[4], this.spr_u2020_[5]);
            return;
         case 10:
            sprjea.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public static spraaea spr_u21A1__u2121_/* $VF was: spr↡℡ */(float f, float f1) {
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = f;
      afloat[1] = f1;
      return new spraaea(2, afloat);
   }

   private spraaea(int kind, float[] values) {
      super();
      if (kind != 2 && kind != 4 && kind != 6 && kind != 8 && kind != 10) {
         throw new IllegalArgumentException(new StringBuilder()
            .insert(0, sprxjg.spr_u2156__u201C_("=)\u0018 \u0013$\u0018e\u0000<\u0004 T"))
            .append(kind)
            .append(sprwob.spr_u2156__u201C_("\u0016&Y2\u0016\u0013B2Y+S\tB%["))
            .toString());
      }
      this.spr_u201D_ = kind;
      this.spr_u2020_ = values;
   }
}
