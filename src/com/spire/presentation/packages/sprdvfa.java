package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.ComponentColorModel;
import java.awt.image.ComponentSampleModel;
import java.awt.image.DirectColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.WritableRaster;
import java.util.Arrays;

public class sprdvfa {
   public static final int[] spr_u2031_;

   public static BufferedImage spr_u2120__u201D__uFEFF__u2014_/* $VF was: spr℠”﻿— */(int i, int j) {
      sprtqfa sprtqfa;
      WritableRaster writableraster = (sprtqfa = new sprtqfa()).createCompatibleWritableRaster(i, j);
      return new BufferedImage(sprtqfa, writableraster, false, null);
   }

   static {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 2;
      aint[1] = 1;
      aint[2] = 0;
      aint[3] = 3;
      spr_u2031_ = aint;
   }

   public static BufferedImage spr_u2511__u201D__uFEFF__u2014_/* $VF was: spr┑”﻿— */(int i, int j, int k, int l) {
      return new BufferedImage(i, j, k, new IndexColorModel(l, 256, sprcmja.spr_u00AE_, 0, true, -1, 0));
   }

   public static BufferedImage spr_u2594__u201D__uFEFF__u2014_/* $VF was: spr▔”﻿— */(int i, int j, int k) {
      if (i > 0 && j > 0) {
         int l = sprgmja.spr_u2538__u233A__uFEFF__u2014_/* $VF was: spr┸⌺﻿— */(k);
         int i1 = sprgmja.spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(k);
         if (k == 1060876) {
            return spr_u257A__u201D__uFEFF__u2014_/* $VF was: spr╺”﻿— */(i, j);
         } else if (k == 3424269) {
            return spr_u2153__u201C__uFEFF__u2014_/* $VF was: spr⅓“﻿— */(i, j);
         } else if (k == 1851406) {
            return spr_u2120__u201D__uFEFF__u2014_/* $VF was: spr℠”﻿— */(i, j);
         } else if (k == 397319) {
            return spr_u25A7__u201D__uFEFF__u2014_/* $VF was: spr▧”﻿— */(i, j);
         } else if (k == 139273) {
            return spr_u215E__u201C__uFEFF__u2014_/* $VF was: spr⅞“﻿— */(i, j);
         } else if (k == 2498570) {
            return spr_u2541__u201D__uFEFF__u2014_/* $VF was: spr╁”﻿— */(i, j);
         } else if (k == 925707) {
            return spr_u222E__u2021__uFEFF__u2014_/* $VF was: spr∮‡﻿— */(i, j);
         } else if (k == 198659) {
            return spr_u2511__u201D__uFEFF__u2014_/* $VF was: spr┑”﻿— */(i, j, l, i1);
         } else {
            return k == 197634 ? spr_uFE3C__u201D__uFEFF__u2014_/* $VF was: spr︼”﻿— */(i, j, l, i1) : new BufferedImage(i, j, l);
         }
      } else {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprcbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C|e{oklz\"ykjvfY"))
               .append(i)
               .append(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\b\u0015ZZ@\u001fA\u001d@\u000es"))
               .append(j)
               .append(sprcbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_.aol`mz\"lg.nkq}\"ap.g\u007fwon.va\"tg|m"))
               .toString()
         );
      }
   }

   public static boolean spr_u25A4__u201D__uFEFF__u2014_/* $VF was: spr▤”﻿— */(BufferedImage bufferedimage) {
      if (bufferedimage.getType() == 0
         && bufferedimage.getColorModel() instanceof ComponentColorModel
         && bufferedimage.getSampleModel() instanceof ComponentSampleModel) {
         ComponentColorModel componentcolormodel = (ComponentColorModel)bufferedimage.getColorModel();
         ComponentSampleModel componentsamplemodel = (ComponentSampleModel)bufferedimage.getSampleModel();
         if (componentcolormodel.getNumComponents() == 4) {
            int[] aint = componentcolormodel.getComponentSize();
            int[] aint1 = new int[4];
            boolean flag = true;
            aint1[0] = 8;
            aint1[1] = 8;
            aint1[2] = 8;
            aint1[3] = 8;
            if (Arrays.equals(aint, aint1)
               && componentcolormodel.getTransferType() == 0
               && componentsamplemodel.getTransferType() == 0
               && Arrays.equals(componentsamplemodel.getBandOffsets(), spr_u2031_)) {
               return true;
            }
         }
      }

      return false;
   }

   public static BufferedImage spr_u2153__u201C__uFEFF__u2014_/* $VF was: spr⅓“﻿— */(int i, int j) {
      sprrufa sprrufa;
      WritableRaster writableraster = (sprrufa = new sprrufa()).createCompatibleWritableRaster(i, j);
      return new BufferedImage(sprrufa, writableraster, false, null);
   }

   public static BufferedImage spr_uFE3C__u201D__uFEFF__u2014_/* $VF was: spr︼”﻿— */(int i, int j, int k, int l) {
      return new BufferedImage(i, j, k, new IndexColorModel(l, 16, sprcmja.spr_u201D_, 0, true, -1, 0));
   }

   public static BufferedImage spr_u257A__u201D__uFEFF__u2014_/* $VF was: spr╺”﻿— */(int i, int j) {
      spralfa spralfa;
      WritableRaster writableraster = (spralfa = new spralfa()).createCompatibleWritableRaster(i, j);
      return new BufferedImage(spralfa, writableraster, false, null);
   }

   public static BufferedImage spr_u25A7__u201D__uFEFF__u2014_/* $VF was: spr▧”﻿— */(int i, int j) {
      DirectColorModel directcolormodel;
      WritableRaster writableraster = (directcolormodel = new DirectColorModel(16, 31744, 992, 31, 32768)).createCompatibleWritableRaster(i, j);
      return new BufferedImage(directcolormodel, writableraster, false, null);
   }

   private static java.awt.image.BufferedImage spr_u215E__u201C__uFEFF__u2014_(int arg0, int arg1) {
      java.awt.image.BufferedImage recoveredValue1 = new java.awt.image.BufferedImage((int)(arg0), (int)(arg1), (int)(1));
      return (java.awt.image.BufferedImage)(recoveredValue1);
   }

   private static java.awt.image.BufferedImage spr_u2541__u201D__uFEFF__u2014_(int arg0, int arg1) {
      java.awt.image.BufferedImage recoveredValue1 = new java.awt.image.BufferedImage((int)(arg0), (int)(arg1), (int)(6));
      return (java.awt.image.BufferedImage)(recoveredValue1);
   }

   private static java.awt.image.BufferedImage spr_u222E__u2021__uFEFF__u2014_(int arg0, int arg1) {
      java.awt.image.BufferedImage recoveredValue1 = new java.awt.image.BufferedImage((int)(arg0), (int)(arg1), (int)(7));
      return (java.awt.image.BufferedImage)(recoveredValue1);
   }
}
