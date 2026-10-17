package com.spire.presentation.packages;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.util.Hashtable;

public class sprqsfa extends BufferedImage {
   public BufferedImage spr_u2031_;

   public void spr_u2555__u201D__uFEFF__u2014_/* $VF was: spr╕”﻿— */() {
      int i = this.getWidth();
      int j = this.getHeight();

      int k;
      int l;
      for (int k1 = k = 0; k1 < j; k1 = ++k) {
         for (int j1 = l = 0; j1 < i; j1 = l) {
            int i1 = this.getRGB(l, k);
            this.spr_u2031_.setRGB(l++, k, i1);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public sprqsfa(ColorModel colormodel, WritableRaster writableraster, boolean i, Hashtable<?, ?> hashtable, int j) {
      super(colormodel, writableraster, (boolean)i, hashtable);
      this.spr_u2031_ = new BufferedImage(writableraster.getWidth(), writableraster.getHeight(), j);
   }

   @Override
   public Graphics2D createGraphics() {
      return this.spr_u2031_.createGraphics();
   }

   public void spr_u3181__u201C__uFEFF__u2014_/* $VF was: sprㆁ“﻿— */() {
      int i = this.getWidth();
      int j = this.getHeight();

      int k;
      int l;
      for (int k1 = k = 0; k1 < j; k1 = ++k) {
         for (int j1 = l = 0; j1 < i; j1 = l) {
            int i1 = this.spr_u2031_.getRGB(l, k);
            this.setRGB(l++, k, i1);
         }
      }
   }
}
