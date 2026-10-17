package com.spire.presentation.packages;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.print.PageFormat;
import java.awt.print.Pageable;
import java.awt.print.Printable;
import java.awt.print.PrinterException;

public class sprsbka implements Pageable, Printable {
   public final sprpdq spr_u2031_;

   @Override
   public int getNumberOfPages() {
      return sprpdq.spr_u232E__u2530_/* $VF was: spr⌮┰ */(this.spr_u2031_).size();
   }

   @Override
   public int print(java.awt.Graphics arg0, java.awt.print.PageFormat arg1, int arg2) throws java.awt.print.PrinterException {
      com.spire.presentation.packages.sprpdq recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprvrx recoveredValue1 = com.spire.presentation.packages.sprpdq.spr_u232E__u2530_((com.spire.presentation.packages.sprpdq)(recoveredValue0));
      int recoveredValue2 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).size();
      if (arg2 < recoveredValue2) {
         double recoveredValue3 = ((java.awt.print.PageFormat)(arg1)).getImageableX();
         int recoveredValue4 = (int)(recoveredValue3);
         double recoveredValue5 = ((java.awt.print.PageFormat)(arg1)).getImageableY();
         int recoveredValue6 = (int)(recoveredValue5);
         ((java.awt.Graphics)(arg0)).translate((int)(recoveredValue4), (int)(recoveredValue6));
         com.spire.presentation.packages.sprpdq recoveredValue7 = this.spr_u2031_;
         com.spire.presentation.packages.sprvrx recoveredValue8 = com.spire.presentation.packages.sprpdq.spr_u232E__u2530_((com.spire.presentation.packages.sprpdq)(recoveredValue7));
         java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprvrx)(recoveredValue8)).spr_u232C__u00A9_((int)(arg2));
         com.spire.presentation.packages.spruyja recoveredValue10 = (com.spire.presentation.packages.spruyja)(recoveredValue9);
         com.spire.presentation.packages.sprgmja recoveredValue11 = ((com.spire.presentation.packages.spruyja)(recoveredValue10)).spr_u2523__u00A7_();
         com.spire.presentation.packages.sprgmja recoveredValue12 = recoveredValue11;
         java.awt.Graphics2D recoveredValue13 = (java.awt.Graphics2D)(arg0);
         this.spr_u232C__u244A__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue13));
         double recoveredValue14 = ((java.awt.print.PageFormat)(arg1)).getHeight();
         int recoveredValue15 = ((com.spire.presentation.packages.sprgmja)(recoveredValue12)).spr_u2525__uFEFF__u2014_();
         double recoveredValue16 = (double)(recoveredValue15);
         double recoveredValue17 = (recoveredValue14 / recoveredValue16);
         double recoveredValue18 = ((java.awt.print.PageFormat)(arg1)).getWidth();
         int recoveredValue19 = ((com.spire.presentation.packages.sprgmja)(recoveredValue12)).spr_u222B__u00AC_();
         double recoveredValue20 = (double)(recoveredValue19);
         double recoveredValue21 = (recoveredValue18 / recoveredValue20);
         double recoveredValue22 = java.lang.Math.max((double)(recoveredValue17), (double)(recoveredValue21));
         double recoveredValue23 = (recoveredValue22 * 96.0D);
         double recoveredValue24 = (recoveredValue23 / 72.0D);
         double recoveredValue25 = recoveredValue24;
         java.awt.Graphics2D recoveredValue26 = (java.awt.Graphics2D)(arg0);
         ((java.awt.Graphics2D)(recoveredValue26)).scale((double)(recoveredValue25), (double)(recoveredValue25));
         boolean recoveredValue27 = (recoveredValue12 instanceof com.spire.presentation.packages.sprznja);
         if ((recoveredValue27 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvkja recoveredValue28 = (com.spire.presentation.packages.sprvkja)(recoveredValue12);
            java.awt.image.BufferedImage recoveredValue29 = this.spr_u2159__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue28), (java.awt.print.PageFormat)(arg1));
            java.awt.image.BufferedImage recoveredValue30 = recoveredValue29;
            boolean recoveredValue31 = ((java.awt.Graphics)(arg0)).drawImage((java.awt.Image)(recoveredValue30), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
            return (int)(0);
         } else {
            com.spire.presentation.packages.sprznja recoveredValue32 = (com.spire.presentation.packages.sprznja)(recoveredValue12);
            com.spire.presentation.packages.sprgsfa recoveredValue33 = ((com.spire.presentation.packages.sprznja)(recoveredValue32)).spr_u2583__u233A__uFEFF__u2014_();
            java.awt.Graphics2D recoveredValue34 = (java.awt.Graphics2D)(arg0);
            ((com.spire.presentation.packages.sprgsfa)(recoveredValue33)).spr_u251B__u2020__uFEFF__u2014_((java.awt.Graphics2D)(recoveredValue34));
            return (int)(0);
         }
      } else {
         return (int)(1);
      }
   }

   @Override
   public Printable getPrintable(int i) throws IndexOutOfBoundsException {
      return this;
   }

   @Override
   public PageFormat getPageFormat(int i) throws IndexOutOfBoundsException {
      return ((spruyja)sprpdq.spr_u232E__u2530_/* $VF was: spr⌮┰ */(this.spr_u2031_).spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u224C__u2449__uFEFF__u2014_/* $VF was: spr≌⑉﻿— */();
   }

   public sprsbka(sprpdq sprpdq) {
      this.spr_u2031_ = sprpdq;
   }

   private java.awt.image.BufferedImage spr_u2159__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvkja arg0, java.awt.print.PageFormat arg1) {
      java.awt.image.BufferedImage recoveredValue0 = ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2593__u233A__uFEFF__u2014_();
      return recoveredValue0;
   }

   private void spr_u232C__u244A__uFEFF__u2014_(java.awt.Graphics2D arg0) {
      java.awt.RenderingHints.Key recoveredValue0 = java.awt.RenderingHints.KEY_INTERPOLATION;
      java.lang.Object recoveredValue1 = java.awt.RenderingHints.VALUE_INTERPOLATION_BICUBIC;
      ((java.awt.Graphics2D)(arg0)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      java.awt.RenderingHints.Key recoveredValue2 = java.awt.RenderingHints.KEY_COLOR_RENDERING;
      java.lang.Object recoveredValue3 = java.awt.RenderingHints.VALUE_COLOR_RENDER_QUALITY;
      ((java.awt.Graphics2D)(arg0)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue2), (java.lang.Object)(recoveredValue3));
      java.awt.RenderingHints.Key recoveredValue4 = java.awt.RenderingHints.KEY_ALPHA_INTERPOLATION;
      java.lang.Object recoveredValue5 = java.awt.RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY;
      ((java.awt.Graphics2D)(arg0)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue4), (java.lang.Object)(recoveredValue5));
      java.awt.RenderingHints.Key recoveredValue6 = java.awt.RenderingHints.KEY_ANTIALIASING;
      java.lang.Object recoveredValue7 = java.awt.RenderingHints.VALUE_ANTIALIAS_OFF;
      ((java.awt.Graphics2D)(arg0)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue6), (java.lang.Object)(recoveredValue7));
      java.awt.RenderingHints.Key recoveredValue8 = java.awt.RenderingHints.KEY_RENDERING;
      java.lang.Object recoveredValue9 = java.awt.RenderingHints.VALUE_RENDER_QUALITY;
      ((java.awt.Graphics2D)(arg0)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue8), (java.lang.Object)(recoveredValue9));
      java.awt.RenderingHints.Key recoveredValue10 = java.awt.RenderingHints.KEY_TEXT_ANTIALIASING;
      java.lang.Object recoveredValue11 = java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_OFF;
      ((java.awt.Graphics2D)(arg0)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue10), (java.lang.Object)(recoveredValue11));
      java.awt.RenderingHints.Key recoveredValue12 = java.awt.RenderingHints.KEY_FRACTIONALMETRICS;
      java.lang.Object recoveredValue13 = java.awt.RenderingHints.VALUE_FRACTIONALMETRICS_ON;
      ((java.awt.Graphics2D)(arg0)).setRenderingHint((java.awt.RenderingHints.Key)(recoveredValue12), (java.lang.Object)(recoveredValue13));
      return;
   }
}
