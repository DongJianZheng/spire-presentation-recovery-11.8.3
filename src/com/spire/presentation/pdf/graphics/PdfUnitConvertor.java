package com.spire.presentation.pdf.graphics;


import com.spire.presentation.pdf.graphics.PdfGraphicsUnit;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprsuja;
import java.awt.Toolkit;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class PdfUnitConvertor {
   public static float spr_u2020_ = 96.0F;
   public static float spr_u2026_ = 96.0F;
   public static float spr_u203C_;
   public static float spr_u201D_;
   private double[] spr_u2031_;

   public Rectangle2D spr_u253F__u252F_/* $VF was: spr┿┯ */(Rectangle2D rectangle2d, PdfGraphicsUnit pdfgraphicsunit) {
      return sprgeja.spr_u257D__u232E__uFEFF__u2014_/* $VF was: spr╽⌮﻿— */(this.spr_u2502__u252F_/* $VF was: spr│┯ */(sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), pdfgraphicsunit));
   }

   public float spr_u2591__u252F_/* $VF was: spr░┯ */(float f, PdfGraphicsUnit pdfgraphicsunit) {
      int i = pdfgraphicsunit.getValue();
      return (float)(f / this.spr_u2031_[i]);
   }

   static {
      try {
         spr_u2020_ = Toolkit.getDefaultToolkit().getScreenResolution();
         spr_u2026_ = Toolkit.getDefaultToolkit().getScreenResolution();
      } catch (Exception exception) {
         spr_u2020_ = 96.0F;
         spr_u2026_ = 96.0F;
      }

      spr_u201D_ = 320.0F;
      spr_u203C_ = 240.0F;
   }

   public PdfUnitConvertor(sprfrja sprfrja) {
      if (sprfrja == null) {
         throw new NullPointerException("g");
      }

      this.spr_u25A1__u2530_/* $VF was: spr□┰ */(sprfrja.spr_u2500__u00B6_/* $VF was: spr─¶ */());
   }

   public PdfUnitConvertor() {
      this.spr_u25A1__u2530_/* $VF was: spr□┰ */(spr_u2020_);
   }

   public Point2D spr_u2501__u252F_/* $VF was: spr━┯ */(Point2D point2d, PdfGraphicsUnit pdfgraphicsunit) {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u2046__u252F_/* $VF was: spr⁆┯ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d), pdfgraphicsunit));
   }

   public float spr_u2532__u252F_/* $VF was: spr┲┯ */(float f, PdfGraphicsUnit pdfgraphicsunit) {
      int i = pdfgraphicsunit.getValue();
      return (float)(f * this.spr_u2031_[i]);
   }

   public Rectangle2D spr_u2583__u252F_/* $VF was: spr▃┯ */(Rectangle2D rectangle2d, PdfGraphicsUnit pdfgraphicsunit) {
      return sprgeja.spr_u257D__u232E__uFEFF__u2014_/* $VF was: spr╽⌮﻿— */(this.spr_u2502__u252F_/* $VF was: spr│┯ */(sprgeja.spr_u2595__u232E__uFEFF__u2014_/* $VF was: spr▕⌮﻿— */(rectangle2d), pdfgraphicsunit));
   }

   public Dimension2D spr_u253C__u252F_/* $VF was: spr┼┯ */(Dimension2D dimension2d, PdfGraphicsUnit pdfgraphicsunit) {
      return sprphja.spr_u252F__u232D__uFEFF__u2014_/* $VF was: spr┯⌭﻿— */(this.spr_u322B__u20E1__u2530_/* $VF was: spr㈫⃡┰ */(sprphja.spr_u2013__u232E__uFEFF__u2014_/* $VF was: spr–⌮﻿— */(dimension2d), pdfgraphicsunit));
   }

   public Dimension2D spr_u2556__u252F_/* $VF was: spr╖┯ */(Dimension2D dimension2d, PdfGraphicsUnit pdfgraphicsunit) {
      return sprphja.spr_u252F__u232D__uFEFF__u2014_/* $VF was: spr┯⌭﻿— */(this.spr_u2593__u2530_/* $VF was: spr▓┰ */(sprphja.spr_u2013__u232E__uFEFF__u2014_/* $VF was: spr–⌮﻿— */(dimension2d), pdfgraphicsunit));
   }

   public static PdfGraphicsUnit spr_u2339__u252F_/* $VF was: spr⌹┯ */(int i) {
      switch (i) {
         case 1:

            return PdfGraphicsUnit.Pixel;
         case 2:
            return PdfGraphicsUnit.Pixel;
         case 3:
            return PdfGraphicsUnit.Point;
         case 4:
            return PdfGraphicsUnit.Inch;
         case 5:
            return PdfGraphicsUnit.Document;
         case 6:
            return PdfGraphicsUnit.Millimeter;
         default:
            return PdfGraphicsUnit.Point;
      }
   }

   public float convertUnits(float f, PdfGraphicsUnit pdfgraphicsunit, PdfGraphicsUnit pdfgraphicsunit1) {
      return this.spr_u2591__u252F_/* $VF was: spr░┯ */(this.spr_u2532__u252F_/* $VF was: spr┲┯ */(f, pdfgraphicsunit), pdfgraphicsunit1);
   }

   public Point2D spr_u2506__u252F_/* $VF was: spr┆┯ */(Point2D point2d, PdfGraphicsUnit pdfgraphicsunit) {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u2594__u252F_/* $VF was: spr▔┯ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d), pdfgraphicsunit));
   }

   public PdfUnitConvertor(float f) {
      this.spr_u25A1__u2530_/* $VF was: spr□┰ */(f);
   }

   private void spr_u25A1__u2530_(float pixelPerInch) {
      double[] var10001 = new double[7];
      boolean var10003 = true;
      var10001[0] = (double)pixelPerInch / 2.54;
      var10001[1] = (double)pixelPerInch / (double)6.0F;
      var10001[2] = (double)1.0F;
      var10001[3] = (double)pixelPerInch / (double)72.0F;
      var10001[4] = (double)pixelPerInch;
      var10001[5] = (double)pixelPerInch / (double)300.0F;
      var10001[6] = (double)pixelPerInch / 25.4;
      this.spr_u2031_ = var10001;
   }


   private com.spire.presentation.packages.sprphja spr_u322B__u20E1__u2530_(com.spire.presentation.packages.sprphja arg0, com.spire.presentation.pdf.graphics.PdfGraphicsUnit arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprphja)(arg0)).spr_u222B__u00AC_();
      float recoveredValue1 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2532__u252F_((float)(recoveredValue0), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprphja)(arg0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue4 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2532__u252F_((float)(recoveredValue3), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprphja recoveredValue7 = new com.spire.presentation.packages.sprphja((float)(recoveredValue2), (float)(recoveredValue5));
      return (com.spire.presentation.packages.sprphja)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprsuja spr_u2046__u252F_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.pdf.graphics.PdfGraphicsUnit arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue0), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue4 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue3), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprsuja recoveredValue7 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue2), (float)(recoveredValue5));
      return (com.spire.presentation.packages.sprsuja)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprphja spr_u2593__u2530_(com.spire.presentation.packages.sprphja arg0, com.spire.presentation.pdf.graphics.PdfGraphicsUnit arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprphja)(arg0)).spr_u222B__u00AC_();
      float recoveredValue1 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue0), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprphja)(arg0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue4 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue3), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprphja recoveredValue7 = new com.spire.presentation.packages.sprphja((float)(recoveredValue2), (float)(recoveredValue5));
      return (com.spire.presentation.packages.sprphja)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprsuja spr_u2594__u252F_(com.spire.presentation.packages.sprsuja arg0, com.spire.presentation.pdf.graphics.PdfGraphicsUnit arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2532__u252F_((float)(recoveredValue0), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprsuja)(arg0)).spr_u3181_();
      float recoveredValue4 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2532__u252F_((float)(recoveredValue3), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprsuja recoveredValue7 = new com.spire.presentation.packages.sprsuja((float)(recoveredValue2), (float)(recoveredValue5));
      return (com.spire.presentation.packages.sprsuja)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprgeja spr_u2502__u252F_(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.pdf.graphics.PdfGraphicsUnit arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue0), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
      float recoveredValue4 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue3), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue5 = recoveredValue4;
      float recoveredValue6 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
      float recoveredValue7 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue6), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue8 = recoveredValue7;
      float recoveredValue9 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue10 = ((com.spire.presentation.pdf.graphics.PdfUnitConvertor)(this)).spr_u2591__u252F_((float)(recoveredValue9), (com.spire.presentation.pdf.graphics.PdfGraphicsUnit)(arg1));
      float recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprgeja recoveredValue13 = new com.spire.presentation.packages.sprgeja((float)(recoveredValue2), (float)(recoveredValue5), (float)(recoveredValue8), (float)(recoveredValue11));
      return (com.spire.presentation.packages.sprgeja)(recoveredValue13);
   }
}
