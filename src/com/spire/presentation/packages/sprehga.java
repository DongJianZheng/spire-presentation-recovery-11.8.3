package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Paint;
import java.awt.geom.AffineTransform;
import java.awt.image.ColorModel;
import java.lang.ref.SoftReference;
import java.util.Arrays;

public abstract class sprehga implements Paint {
   public final int spr_u2022_;
   public final AffineTransform spr_u00AE_;
   public SoftReference<int[]> spr_u00A9_;
   public float[] spr_u2019_;
   public int spr_u00B6_;
   public boolean spr_u201C_;
   public final float[] spr_u2018_;
   public final Color[] spr_u2020_;
   public final spruwfa spr_u2026_;
   public SoftReference<int[][]> spr_u203C_;
   public ColorModel spr_u201D_;
   public final sprzbga spr_u2031_;

   public sprehga(float[] afloat, Color[] acolor, spruwfa spruwfa, sprzbga sprzbga, AffineTransform affinetransform) {
      if (afloat == null) {
         throw new NullPointerException(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U%r4g>|9`wr%a6jwp6}9|#35vw}\"\u007f;"));
      }

      if (acolor == null) {
         throw new NullPointerException(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("[6t6j*88j+y 8:y7v6lyz<87m5t"));
      }

      if (spruwfa == null) {
         throw new NullPointerException(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014j4\u007f23:v#{8wwp6}9|#35vw}\"\u007f;"));
      }

      if (sprzbga == null) {
         throw new NullPointerException(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aw5w+8*h8{<8:y7v6lyz<87m5t"));
      }

      if (affinetransform == null) {
         throw new NullPointerException(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010a6w>v9gwg%r9`1|%~wp6}9|#35vw}\"\u007f;"));
      }

      if (afloat.length != acolor.length) {
         throw new IllegalArgumentException(sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("[6t6j*88v=8?j8{-q6v*84m*lyp8n<8<i,y58*q#}"));
      }

      if (acolor.length < 2) {
         throw new IllegalArgumentException(sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002`2aw~\"`#3$c2p>u.36gw\u007f2r$gw!wp8\u007f8a$"));
      }

      float f = -1.0F;
      float[] afloat1 = afloat;
      int i = afloat.length;

      int j;
      for (int j1 = j = 0; j1 < i; j1 = j) {
         float f1;
         if ((f1 = afloat1[j]) < 0.0F || f1 > 1.0F) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprnhl.spr_u2156__u201C_/* $VF was: spr⅖“ */("^+y:l0w78/y5m<kyu,k-8;}yq78-p<8+y7\u007f<8i8-wy)c8")).append(f1).toString()
            );
         }

         if (f1 < f) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprhcb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cv.u%r:vwu%r4g>|9`w~\"`#35vwz9p%v6`>}0)w")).append(f1).toString()
            );
         }

         if (f1 == f) {
            break;
         }

         j++;
         f = f1;
      }

      boolean flag1 = false;
      boolean flag2 = false;
      j = afloat.length;
      int l = 0;
      if (afloat[0] != 0.0F) {
         j++;
         flag1 = true;
         l++;
      }

      if (afloat[afloat.length - 1] != 1.0F) {
         j++;
         flag2 = true;
      }

      float[] afloat2 = new float[j];
      boolean flag3 = true;
      this.spr_u2018_ = afloat2;
      System.arraycopy(afloat, 0, this.spr_u2018_, l, afloat.length);
      Color[] acolor1 = new Color[j];
      flag3 = true;
      this.spr_u2020_ = acolor1;
      System.arraycopy(acolor, 0, this.spr_u2020_, l, acolor.length);
      if (flag1) {
         this.spr_u2018_[0] = 0.0F;
         this.spr_u2020_[0] = acolor[0];
      }

      if (flag2) {
         this.spr_u2018_[j - 1] = 1.0F;
         this.spr_u2020_[j - 1] = acolor[acolor.length - 1];
      }

      this.spr_u2031_ = sprzbga;
      this.spr_u2026_ = spruwfa;
      this.spr_u00AE_ = new AffineTransform(affinetransform);
      boolean flag = true;

      int k;
      for (int i1 = k = 0; i1 < acolor.length; i1 = ++k) {
         flag = flag && acolor[k].getAlpha() == 255;
      }

      this.spr_u2022_ = flag ? 1 : 3;
      return;
   }

   public final sprzbga spr_u2588__u00AC_/* $VF was: spr█¬ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = 5 << 4 ^ 2 << 2 ^ 3;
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

   public final spruwfa spr_u322D__u20DF__u2020__uFEFF__u2014_/* $VF was: spr㈭⃟†﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public final int getTransparency() {
      return this.spr_u2022_;
   }

   public final Color[] spr_u2020__u250D_/* $VF was: spr†┍ */() {
      return Arrays.copyOf(this.spr_u2020_, this.spr_u2020_.length);
   }

   public final AffineTransform spr_u203B__u2122_/* $VF was: spr※™ */() {
      return new AffineTransform(this.spr_u00AE_);
   }

   public final float[] spr_u25A6__u2020__uFEFF__u2014_/* $VF was: spr▦†﻿— */() {
      return Arrays.copyOf(this.spr_u2018_, this.spr_u2018_.length);
   }
}
