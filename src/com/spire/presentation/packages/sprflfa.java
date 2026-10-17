package com.spire.presentation.packages;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ColorModel;
import java.awt.image.ImagingOpException;
import java.awt.image.Raster;
import java.awt.image.RasterFormatException;
import java.awt.image.RasterOp;
import java.awt.image.WritableRaster;

public class sprflfa implements BufferedImageOp, RasterOp {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 2;
   private RenderingHints spr_u203C_;
   public static final int spr_u201D_ = 1;
   private AffineTransform spr_u2031_;

   public final AffineTransform spr_u203B__u2122_/* $VF was: spr※™ */() {
      return this.spr_u2031_;
   }

   @Override
   public final RenderingHints getRenderingHints() {
      return this.spr_u203C_;
   }

   public sprflfa(AffineTransform affinetransform, RenderingHints renderinghints) {
      this.spr_u2031_ = affinetransform;
      this.spr_u203C_ = renderinghints;
      if (affinetransform.getDeterminant() == 0.0) {
         throw new ImagingOpException(null);
      }
   }

   public final int spr_u224B__u2021__uFEFF__u2014_/* $VF was: spr≋‡﻿— */() {
      if (this.spr_u203C_.containsValue(RenderingHints.VALUE_INTERPOLATION_BILINEAR)) {
         return 2;
      } else {
         return this.spr_u203C_.containsValue(RenderingHints.VALUE_INTERPOLATION_BICUBIC) ? 3 : 1;
      }
   }

   @Override
   public final Rectangle2D getBounds2D(Raster raster) {
      return this.spr_u2031_.createTransformedShape(raster.getBounds()).getBounds2D();
   }

   @Override
   public BufferedImage createCompatibleDestImage(BufferedImage bufferedimage, ColorModel colormodel) {
      if (colormodel != null) {
         return new BufferedImage(colormodel, this.createCompatibleDestRaster(bufferedimage.getRaster()), bufferedimage.isAlphaPremultiplied(), null);
      } else {
         return bufferedimage.getType() != 3 && bufferedimage.getType() != 6 && bufferedimage.getType() != 7
            ? new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 2)
            : new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), bufferedimage.getType());
      }
   }

   public sprflfa(AffineTransform affinetransform, int i) {
      this.spr_u2031_ = affinetransform;
      if (affinetransform.getDeterminant() == 0.0) {
         throw new ImagingOpException(null);
      }

      switch (i) {
         case 2:

            this.spr_u203C_ = new RenderingHints(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            return;
         case 3:
            this.spr_u203C_ = new RenderingHints(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            return;
         default:
            this.spr_u203C_ = new RenderingHints(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
      }
   }

   @Override
   public final Point2D getPoint2D(Point2D point2d, Point2D point2d1) {
      return this.spr_u2031_.transform(point2d, point2d1);
   }

   @Override
   public WritableRaster createCompatibleDestRaster(Raster raster) {
      Rectangle2D rectangle2d;
      if ((rectangle2d = this.getBounds2D(raster)).getWidth() != 0.0 && rectangle2d.getHeight() != 0.0) {
         return raster.createCompatibleWritableRaster((int)rectangle2d.getWidth(), (int)rectangle2d.getHeight());
      } else {
         throw new RasterFormatException(sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0001v\u001czH}\u001a2\u0000w\u0001u\u0000fH{\u001b2X"));
      }
   }

   @Override
   public final Rectangle2D getBounds2D(BufferedImage bufferedimage) {
      return this.getBounds2D(bufferedimage.getRaster());
   }

   @Override
   public final BufferedImage filter(BufferedImage bufferedimage, BufferedImage bufferedimage1) {
      if (bufferedimage1 == bufferedimage) {
         throw new IllegalArgumentException(
            sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004\"\u0014p\u001e=\u00167\u0012p\u00141\u0019>\u0018$W2\u0012p\u00038\u0012p\u00041\u001a5W1\u0004p\u00038\u0012p\u0013#\u0003p\u001e=\u00167\u0012"
            )
         );
      }

      if (bufferedimage1 == null) {
         bufferedimage1 = this.createCompatibleDestImage(bufferedimage, null);
      }

      Graphics2D graphics2d = bufferedimage1.createGraphics();
      graphics2d.setRenderingHints(this.spr_u203C_);
      graphics2d.drawImage(bufferedimage, this.spr_u2031_, null);
      return bufferedimage1;
   }

   @Override
   public final WritableRaster filter(Raster raster, WritableRaster writableraster) {
      if (writableraster == raster) {
         throw new IllegalArgumentException(
            sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001b`\u000b2\u0001\u007f\tu\r2\u000bs\u0006|\u0007fHp\r2\u001cz\r2\u001bs\u0005wHs\u001b2\u001cz\r2\fa\u001c2\u0001\u007f\tu\r"
            )
         );
      }

      if (writableraster == null) {
         writableraster = this.createCompatibleDestRaster(raster);
      }

      if (raster.getNumBands() != writableraster.getNumBands()) {
         throw new IllegalArgumentException(
            sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "#\u00053W1\u00194W4\u0004$W=\u0002#\u0003p\u001f1\u00015W#\u0016=\u0012p\u0019%\u001a2\u0012\"W?\u0011p\u00151\u00194\u0004"
            )
         );
      }

      if (ColorModel.getRGBdefault().isCompatibleSampleModel(raster.getSampleModel())
         && ColorModel.getRGBdefault().isCompatibleSampleModel(writableraster.getSampleModel())) {
         WritableRaster writableraster1 = Raster.createWritableRaster(
            raster.getSampleModel(), raster.getDataBuffer(), new Point(raster.getMinX(), raster.getMinY())
         );
         BufferedImage bufferedimage = new BufferedImage(ColorModel.getRGBdefault(), writableraster1, false, null);
         BufferedImage bufferedimage1 = new BufferedImage(ColorModel.getRGBdefault(), writableraster, false, null);
         return this.filter(bufferedimage, bufferedimage1).getRaster();
      }

      double[] adouble3 = new double[writableraster.getHeight() * writableraster.getWidth() * 2];
      boolean flag = true;
      double[] adouble = adouble3;
      double[] adouble2 = new double[writableraster.getHeight() * writableraster.getWidth() * 2];
      int k1 = 1;
      double[] adouble1 = adouble2;
      int i = 0;

      int j;
      int k;
      for (int l = j = 0; l < writableraster.getWidth(); l = ++j) {
         for (int i1 = k = 0; i1 < writableraster.getHeight(); i1 = k) {
            k1 = i;
            double d1 = j;
            i++;
            adouble[k1] = d1;
            int j1 = i;
            double d0 = k;
            i++;
            k++;
            adouble[j1] = d0;
         }
      }

      Rectangle rectangle = raster.getBounds();

      try {
         this.spr_u2031_.createInverse().transform(adouble, 0, adouble1, 0, adouble.length / 2);
      } catch (NoninvertibleTransformException noninvertibletransformexception) {
         throw new ImagingOpException(noninvertibletransformexception.getMessage());
      }

      if (this.spr_u203C_.containsValue(RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR)) {
         this.spr_u2440__u201D__uFEFF__u2014_/* $VF was: spr⑀”﻿— */(raster, writableraster, adouble, adouble1);
         return writableraster;
      } else if (this.spr_u203C_.containsValue(RenderingHints.VALUE_INTERPOLATION_BILINEAR)) {
         this.spr_u25A4__u201C__uFEFF__u2014_/* $VF was: spr▤“﻿— */(raster, writableraster, adouble, adouble1);
         return writableraster;
      } else {
         this.spr_u2019__u2021__uFEFF__u2014_/* $VF was: spr’‡﻿— */(raster, writableraster, adouble, adouble1);
         return writableraster;
      }
   }

   private void spr_u2440__u201D__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.image.WritableRaster arg1, double[] arg2, double[] arg3) {
      java.awt.Rectangle recoveredValue0 = ((java.awt.image.Raster)(arg0)).getBounds();
      java.awt.Rectangle recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg2.length;
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            double recoveredValue7 = arg3[recoveredValue3];
            long recoveredValue8 = java.lang.Math.round((double)(recoveredValue7));
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = ((java.awt.image.Raster)(arg0)).getMinX();
            int recoveredValue11 = (recoveredValue9 + recoveredValue10);
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (recoveredValue3 + 1);
            double recoveredValue14 = arg3[recoveredValue13];
            long recoveredValue15 = java.lang.Math.round((double)(recoveredValue14));
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = ((java.awt.image.Raster)(arg0)).getMinY();
            int recoveredValue18 = (recoveredValue16 + recoveredValue17);
            int recoveredValue19 = recoveredValue18;
            boolean recoveredValue20 = ((java.awt.Rectangle)(recoveredValue1)).contains((int)(recoveredValue12), (int)(recoveredValue19));
            if ((recoveredValue20 ? 1 : 0) == 0) {
               int recoveredValue21 = recoveredValue3 + (2);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue3 = recoveredValue22;
               recoveredValue4 = recoveredValue23;
               continue looprecoveredValue5;
            } else {
               double recoveredValue24 = arg2[recoveredValue3];
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = ((java.awt.image.WritableRaster)(arg1)).getMinX();
               int recoveredValue27 = (recoveredValue25 + recoveredValue26);
               int recoveredValue28 = (recoveredValue3 + 1);
               double recoveredValue29 = arg2[recoveredValue28];
               int recoveredValue30 = (int)(recoveredValue29);
               int recoveredValue31 = ((java.awt.image.WritableRaster)(arg1)).getMinY();
               int recoveredValue32 = (recoveredValue30 + recoveredValue31);
               java.lang.Object recoveredValue33 = ((java.awt.image.Raster)(arg0)).getDataElements((int)(recoveredValue12), (int)(recoveredValue19), (java.lang.Object)(null));
               ((java.awt.image.WritableRaster)(arg1)).setDataElements((int)(recoveredValue27), (int)(recoveredValue32), (java.lang.Object)(recoveredValue33));
               int recoveredValue34 = recoveredValue3 + (2);
               int recoveredValue35 = (int)(recoveredValue34);
               int recoveredValue36 = (int)(recoveredValue34);
               recoveredValue3 = recoveredValue35;
               recoveredValue4 = recoveredValue36;
               continue looprecoveredValue5;
            }
         }
      }
   }

   private void spr_u25A4__u201C__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.image.WritableRaster arg1, double[] arg2, double[] arg3) {
      java.awt.Rectangle recoveredValue0 = ((java.awt.image.Raster)(arg0)).getBounds();
      java.awt.Rectangle recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = null;
      java.lang.Object recoveredValue3 = null;
      java.lang.Object recoveredValue4 = null;
      java.lang.Object recoveredValue5 = null;
      int recoveredValue6 = ((java.awt.image.Raster)(arg0)).getNumBands();
      double[] recoveredValue7 = new double[recoveredValue6];
      double[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      java.lang.Object recoveredValue10 = (java.lang.Object)((java.lang.Object)(recoveredValue2));
      java.lang.Object recoveredValue11 = (java.lang.Object)((java.lang.Object)(recoveredValue3));
      java.lang.Object recoveredValue12 = (java.lang.Object)((java.lang.Object)(recoveredValue4));
      java.lang.Object recoveredValue13 = (java.lang.Object)((java.lang.Object)(recoveredValue5));
      int recoveredValue14 = (int)(recoveredValue9);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = arg2.length;
         if (recoveredValue15 >= recoveredValue17) {
            return;
         } else {
            double recoveredValue18 = arg3[recoveredValue14];
            long recoveredValue19 = java.lang.Math.round((double)(recoveredValue18));
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = ((java.awt.image.Raster)(arg0)).getMinX();
            int recoveredValue22 = (recoveredValue20 + recoveredValue21);
            int recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (recoveredValue14 + 1);
            double recoveredValue25 = arg3[recoveredValue24];
            long recoveredValue26 = java.lang.Math.round((double)(recoveredValue25));
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = ((java.awt.image.Raster)(arg0)).getMinY();
            int recoveredValue29 = (recoveredValue27 + recoveredValue28);
            int recoveredValue30 = recoveredValue29;
            boolean recoveredValue31 = ((java.awt.Rectangle)(recoveredValue1)).contains((int)(recoveredValue23), (int)(recoveredValue30));
            if ((recoveredValue31 ? 1 : 0) == 0) {
               int recoveredValue32 = recoveredValue14 + (2);
               java.lang.Object recoveredValue33 = (java.lang.Object)(recoveredValue10);
               java.lang.Object recoveredValue34 = (java.lang.Object)(recoveredValue11);
               java.lang.Object recoveredValue35 = (java.lang.Object)(recoveredValue12);
               java.lang.Object recoveredValue36 = (java.lang.Object)(recoveredValue13);
               int recoveredValue37 = (int)(recoveredValue32);
               int recoveredValue38 = (int)(recoveredValue32);
               recoveredValue10 = recoveredValue33;
               recoveredValue11 = recoveredValue34;
               recoveredValue12 = recoveredValue35;
               recoveredValue13 = recoveredValue36;
               recoveredValue14 = recoveredValue37;
               recoveredValue15 = recoveredValue38;
               continue looprecoveredValue16;
            } else {
               double recoveredValue39 = arg3[recoveredValue14];
               int recoveredValue40 = ((java.awt.image.Raster)(arg0)).getWidth();
               int recoveredValue41 = (recoveredValue40 - 1);
               double recoveredValue42 = (double)(recoveredValue41);
               int recoveredValue43 = (recoveredValue39 > recoveredValue42 ? 1 : recoveredValue39 == recoveredValue42 ? 0 : -1);
               if (recoveredValue43 >= 0) {
                  double recoveredValue44 = arg2[recoveredValue14];
                  int recoveredValue45 = (int)(recoveredValue44);
                  int recoveredValue46 = ((java.awt.image.WritableRaster)(arg1)).getMinX();
                  int recoveredValue47 = (recoveredValue45 + recoveredValue46);
                  int recoveredValue48 = (recoveredValue14 + 1);
                  double recoveredValue49 = arg2[recoveredValue48];
                  int recoveredValue50 = (int)(recoveredValue49);
                  int recoveredValue51 = ((java.awt.image.WritableRaster)(arg1)).getMinY();
                  int recoveredValue52 = (recoveredValue50 + recoveredValue51);
                  java.lang.Object recoveredValue53 = ((java.awt.image.Raster)(arg0)).getDataElements((int)(recoveredValue23), (int)(recoveredValue30), (java.lang.Object)(null));
                  ((java.awt.image.WritableRaster)(arg1)).setDataElements((int)(recoveredValue47), (int)(recoveredValue52), (java.lang.Object)(recoveredValue53));
                  int recoveredValue54 = recoveredValue14 + (2);
                  java.lang.Object recoveredValue55 = (java.lang.Object)(recoveredValue10);
                  java.lang.Object recoveredValue56 = (java.lang.Object)(recoveredValue11);
                  java.lang.Object recoveredValue57 = (java.lang.Object)(recoveredValue12);
                  java.lang.Object recoveredValue58 = (java.lang.Object)(recoveredValue13);
                  int recoveredValue59 = (int)(recoveredValue54);
                  int recoveredValue60 = (int)(recoveredValue54);
                  recoveredValue10 = recoveredValue55;
                  recoveredValue11 = recoveredValue56;
                  recoveredValue12 = recoveredValue57;
                  recoveredValue13 = recoveredValue58;
                  recoveredValue14 = recoveredValue59;
                  recoveredValue15 = recoveredValue60;
                  continue looprecoveredValue16;
               } else {
                  int recoveredValue61 = (recoveredValue14 + 1);
                  double recoveredValue62 = arg3[recoveredValue61];
                  int recoveredValue63 = ((java.awt.image.Raster)(arg0)).getHeight();
                  int recoveredValue64 = (recoveredValue63 - 1);
                  double recoveredValue65 = (double)(recoveredValue64);
                  int recoveredValue66 = (recoveredValue62 > recoveredValue65 ? 1 : recoveredValue62 == recoveredValue65 ? 0 : -1);
                  if (recoveredValue66 < 0) {
                     double recoveredValue67 = arg3[recoveredValue14];
                     int recoveredValue68 = ((java.awt.image.Raster)(arg0)).getMinX();
                     double recoveredValue69 = (double)(recoveredValue68);
                     double recoveredValue70 = (recoveredValue67 + recoveredValue69);
                     double recoveredValue71 = java.lang.Math.floor((double)(recoveredValue70));
                     int recoveredValue72 = (int)(recoveredValue71);
                     int recoveredValue73 = recoveredValue72;
                     int recoveredValue74 = (recoveredValue14 + 1);
                     double recoveredValue75 = arg3[recoveredValue74];
                     int recoveredValue76 = ((java.awt.image.Raster)(arg0)).getMinY();
                     double recoveredValue77 = (double)(recoveredValue76);
                     double recoveredValue78 = (recoveredValue75 + recoveredValue77);
                     double recoveredValue79 = java.lang.Math.floor((double)(recoveredValue78));
                     int recoveredValue80 = (int)(recoveredValue79);
                     int recoveredValue81 = recoveredValue80;
                     double recoveredValue82 = arg3[recoveredValue14];
                     int recoveredValue83 = ((java.awt.image.Raster)(arg0)).getMinX();
                     double recoveredValue84 = (double)(recoveredValue83);
                     double recoveredValue85 = (recoveredValue82 + recoveredValue84);
                     double recoveredValue86 = (double)(recoveredValue73);
                     double recoveredValue87 = (recoveredValue85 - recoveredValue86);
                     double recoveredValue88 = recoveredValue87;
                     int recoveredValue89 = (recoveredValue14 + 1);
                     double recoveredValue90 = arg3[recoveredValue89];
                     int recoveredValue91 = ((java.awt.image.Raster)(arg0)).getMinY();
                     double recoveredValue92 = (double)(recoveredValue91);
                     double recoveredValue93 = (recoveredValue90 + recoveredValue92);
                     double recoveredValue94 = (double)(recoveredValue81);
                     double recoveredValue95 = (recoveredValue93 - recoveredValue94);
                     double recoveredValue96 = recoveredValue95;
                     int recoveredValue97 = ((java.awt.image.Raster)(arg0)).getTransferType();
                     java.lang.Object recoveredValue163;
                     java.lang.Object recoveredValue164;
                     java.lang.Object recoveredValue165;
                     java.lang.Object recoveredValue166;
                     joinrecoveredValue98: {
               if (recoveredValue97 == 5) {
                        double[] recoveredValue99 = (double[])((java.lang.Object)(recoveredValue10));
                        double[] recoveredValue100 = (double[])((java.lang.Object)(recoveredValue99));
                        double[] recoveredValue101 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue73), (int)(recoveredValue81), (double[])(recoveredValue100));
                        double[] recoveredValue102 = recoveredValue101;
                        int recoveredValue103 = (recoveredValue73 + 1);
                        double[] recoveredValue104 = (double[])((java.lang.Object)(recoveredValue11));
                        double[] recoveredValue105 = (double[])((java.lang.Object)(recoveredValue104));
                        double[] recoveredValue106 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue103), (int)(recoveredValue81), (double[])(recoveredValue105));
                        double[] recoveredValue107 = recoveredValue106;
                        int recoveredValue108 = (recoveredValue81 + 1);
                        double[] recoveredValue109 = (double[])((java.lang.Object)(recoveredValue12));
                        double[] recoveredValue110 = (double[])((java.lang.Object)(recoveredValue109));
                        double[] recoveredValue111 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue73), (int)(recoveredValue108), (double[])(recoveredValue110));
                        double[] recoveredValue112 = recoveredValue111;
                        int recoveredValue113 = (recoveredValue73 + 1);
                        int recoveredValue114 = (recoveredValue81 + 1);
                        double[] recoveredValue115 = (double[])((java.lang.Object)(recoveredValue13));
                        double[] recoveredValue116 = (double[])((java.lang.Object)(recoveredValue115));
                        double[] recoveredValue117 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue113), (int)(recoveredValue114), (double[])(recoveredValue116));
                        double[] recoveredValue118 = recoveredValue117;
                        recoveredValue163 = (java.lang.Object)(recoveredValue102);
               recoveredValue164 = (java.lang.Object)(recoveredValue107);
               recoveredValue165 = (java.lang.Object)(recoveredValue112);
               recoveredValue166 = (java.lang.Object)(recoveredValue118);
                        break joinrecoveredValue98;
                     } else {
                        int recoveredValue120 = ((java.awt.image.Raster)(arg0)).getTransferType();
                        if (recoveredValue120 != 4) {
                           int[] recoveredValue121 = (int[])((java.lang.Object)(recoveredValue10));
                           int[] recoveredValue122 = (int[])((java.lang.Object)(recoveredValue121));
                           int[] recoveredValue123 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue73), (int)(recoveredValue81), (int[])(recoveredValue122));
                           int[] recoveredValue124 = recoveredValue123;
                           int recoveredValue125 = (recoveredValue73 + 1);
                           int[] recoveredValue126 = (int[])((java.lang.Object)(recoveredValue11));
                           int[] recoveredValue127 = (int[])((java.lang.Object)(recoveredValue126));
                           int[] recoveredValue128 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue125), (int)(recoveredValue81), (int[])(recoveredValue127));
                           int[] recoveredValue129 = recoveredValue128;
                           int recoveredValue130 = (recoveredValue81 + 1);
                           int[] recoveredValue131 = (int[])((java.lang.Object)(recoveredValue12));
                           int[] recoveredValue132 = (int[])((java.lang.Object)(recoveredValue131));
                           int[] recoveredValue133 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue73), (int)(recoveredValue130), (int[])(recoveredValue132));
                           int[] recoveredValue134 = recoveredValue133;
                           int recoveredValue135 = (recoveredValue73 + 1);
                           int recoveredValue136 = (recoveredValue81 + 1);
                           int[] recoveredValue137 = (int[])((java.lang.Object)(recoveredValue13));
                           int[] recoveredValue138 = (int[])((java.lang.Object)(recoveredValue137));
                           int[] recoveredValue139 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue135), (int)(recoveredValue136), (int[])(recoveredValue138));
                           int[] recoveredValue140 = recoveredValue139;
                           recoveredValue163 = (java.lang.Object)(recoveredValue124);
               recoveredValue164 = (java.lang.Object)(recoveredValue129);
               recoveredValue165 = (java.lang.Object)(recoveredValue134);
               recoveredValue166 = (java.lang.Object)(recoveredValue140);
                           break joinrecoveredValue98;
                        } else {
                           double[] recoveredValue142 = (double[])((java.lang.Object)(recoveredValue10));
                           double[] recoveredValue143 = (double[])((java.lang.Object)(recoveredValue142));
                           double[] recoveredValue144 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue73), (int)(recoveredValue81), (double[])(recoveredValue143));
                           double[] recoveredValue145 = recoveredValue144;
                           int recoveredValue146 = (recoveredValue73 + 1);
                           double[] recoveredValue147 = (double[])((java.lang.Object)(recoveredValue11));
                           double[] recoveredValue148 = (double[])((java.lang.Object)(recoveredValue147));
                           double[] recoveredValue149 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue146), (int)(recoveredValue81), (double[])(recoveredValue148));
                           double[] recoveredValue150 = recoveredValue149;
                           int recoveredValue151 = (recoveredValue81 + 1);
                           double[] recoveredValue152 = (double[])((java.lang.Object)(recoveredValue12));
                           double[] recoveredValue153 = (double[])((java.lang.Object)(recoveredValue152));
                           double[] recoveredValue154 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue73), (int)(recoveredValue151), (double[])(recoveredValue153));
                           double[] recoveredValue155 = recoveredValue154;
                           int recoveredValue156 = (recoveredValue73 + 1);
                           int recoveredValue157 = (recoveredValue81 + 1);
                           double[] recoveredValue158 = (double[])((java.lang.Object)(recoveredValue13));
                           double[] recoveredValue159 = (double[])((java.lang.Object)(recoveredValue158));
                           double[] recoveredValue160 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue156), (int)(recoveredValue157), (double[])(recoveredValue159));
                           double[] recoveredValue161 = recoveredValue160;
                           recoveredValue163 = (java.lang.Object)(recoveredValue145);
               recoveredValue164 = (java.lang.Object)(recoveredValue150);
               recoveredValue165 = (java.lang.Object)(recoveredValue155);
               recoveredValue166 = (java.lang.Object)(recoveredValue161);
                           break joinrecoveredValue98;
                        }
                     }
                     }
                     int recoveredValue167 = 0;
                     int recoveredValue168 = (int)(recoveredValue167);
                     int recoveredValue169 = (int)(0);
                     looprecoveredValue170: while (true) {
                        int recoveredValue171 = ((java.awt.image.Raster)(arg0)).getNumBands();
                        if (recoveredValue169 >= recoveredValue171) {
                           double recoveredValue172 = arg2[recoveredValue14];
                           int recoveredValue173 = (int)(recoveredValue172);
                           int recoveredValue174 = ((java.awt.image.WritableRaster)(arg1)).getMinX();
                           int recoveredValue175 = (recoveredValue173 + recoveredValue174);
                           int recoveredValue176 = (recoveredValue14 + 1);
                           double recoveredValue177 = arg2[recoveredValue176];
                           int recoveredValue178 = (int)(recoveredValue177);
                           int recoveredValue179 = ((java.awt.image.WritableRaster)(arg1)).getMinY();
                           int recoveredValue180 = (recoveredValue178 + recoveredValue179);
                           ((java.awt.image.WritableRaster)(arg1)).setPixel((int)(recoveredValue175), (int)(recoveredValue180), (double[])(recoveredValue8));
                           int recoveredValue181 = recoveredValue14 + (2);
                           java.lang.Object recoveredValue182 = (java.lang.Object)(recoveredValue163);
                           java.lang.Object recoveredValue183 = (java.lang.Object)(recoveredValue164);
                           java.lang.Object recoveredValue184 = (java.lang.Object)(recoveredValue165);
                           java.lang.Object recoveredValue185 = (java.lang.Object)(recoveredValue166);
                           int recoveredValue186 = (int)(recoveredValue181);
                           int recoveredValue187 = (int)(recoveredValue181);
                           recoveredValue10 = recoveredValue182;
                           recoveredValue11 = recoveredValue183;
                           recoveredValue12 = recoveredValue184;
                           recoveredValue13 = recoveredValue185;
                           recoveredValue14 = recoveredValue186;
                           recoveredValue15 = recoveredValue187;
                           continue looprecoveredValue16;
                        } else {
                           int recoveredValue188 = ((java.awt.image.Raster)(arg0)).getTransferType();
                           double recoveredValue246;
                           double recoveredValue247;
                           double recoveredValue248;
                           double recoveredValue249;
                           double recoveredValue250;
                           joinrecoveredValue189: {
                     if (recoveredValue188 == 5) {
                              double[] recoveredValue190 = (double[])((java.lang.Object)(recoveredValue163));
                              double[] recoveredValue191 = (double[])((java.lang.Object)(recoveredValue190));
                              double recoveredValue192 = recoveredValue191[recoveredValue168];
                              double recoveredValue193 = recoveredValue192;
                              double[] recoveredValue194 = (double[])((java.lang.Object)(recoveredValue164));
                              double[] recoveredValue195 = (double[])((java.lang.Object)(recoveredValue194));
                              double recoveredValue196 = recoveredValue195[recoveredValue168];
                              double recoveredValue197 = recoveredValue196;
                              double[] recoveredValue198 = (double[])((java.lang.Object)(recoveredValue165));
                              double[] recoveredValue199 = (double[])((java.lang.Object)(recoveredValue198));
                              double recoveredValue200 = recoveredValue199[recoveredValue168];
                              double recoveredValue201 = recoveredValue200;
                              double[] recoveredValue202 = (double[])((java.lang.Object)(recoveredValue166));
                              double[] recoveredValue203 = (double[])((java.lang.Object)(recoveredValue202));
                              double recoveredValue204 = recoveredValue203[recoveredValue168];
                              double recoveredValue205 = recoveredValue204;
                              recoveredValue246 = (double)(recoveredValue193);
                     recoveredValue247 = (double)(recoveredValue197);
                     recoveredValue248 = (double)(recoveredValue201);
                     recoveredValue249 = (double)(recoveredValue205);
                     recoveredValue250 = (double)(recoveredValue193);
                              break joinrecoveredValue189;
                           } else {
                              int recoveredValue207 = ((java.awt.image.Raster)(arg0)).getTransferType();
                              if (recoveredValue207 != 4) {
                                 int[] recoveredValue208 = (int[])((java.lang.Object)(recoveredValue163));
                                 int[] recoveredValue209 = (int[])((java.lang.Object)(recoveredValue208));
                                 int recoveredValue210 = recoveredValue209[recoveredValue168];
                                 double recoveredValue211 = (double)(recoveredValue210);
                                 double recoveredValue212 = recoveredValue211;
                                 int[] recoveredValue213 = (int[])((java.lang.Object)(recoveredValue164));
                                 int[] recoveredValue214 = (int[])((java.lang.Object)(recoveredValue213));
                                 int recoveredValue215 = recoveredValue214[recoveredValue168];
                                 double recoveredValue216 = (double)(recoveredValue215);
                                 double recoveredValue217 = recoveredValue216;
                                 int[] recoveredValue218 = (int[])((java.lang.Object)(recoveredValue165));
                                 int[] recoveredValue219 = (int[])((java.lang.Object)(recoveredValue218));
                                 int recoveredValue220 = recoveredValue219[recoveredValue168];
                                 double recoveredValue221 = (double)(recoveredValue220);
                                 double recoveredValue222 = recoveredValue221;
                                 int[] recoveredValue223 = (int[])((java.lang.Object)(recoveredValue166));
                                 int[] recoveredValue224 = (int[])((java.lang.Object)(recoveredValue223));
                                 int recoveredValue225 = recoveredValue224[recoveredValue168];
                                 double recoveredValue226 = (double)(recoveredValue225);
                                 double recoveredValue227 = recoveredValue226;
                                 recoveredValue246 = (double)(recoveredValue212);
                     recoveredValue247 = (double)(recoveredValue217);
                     recoveredValue248 = (double)(recoveredValue222);
                     recoveredValue249 = (double)(recoveredValue227);
                     recoveredValue250 = (double)(recoveredValue212);
                                 break joinrecoveredValue189;
                              } else {
                                 double[] recoveredValue229 = (double[])((java.lang.Object)(recoveredValue163));
                                 double[] recoveredValue230 = (double[])((java.lang.Object)(recoveredValue229));
                                 double recoveredValue231 = recoveredValue230[recoveredValue168];
                                 double recoveredValue232 = recoveredValue231;
                                 double[] recoveredValue233 = (double[])((java.lang.Object)(recoveredValue164));
                                 double[] recoveredValue234 = (double[])((java.lang.Object)(recoveredValue233));
                                 double recoveredValue235 = recoveredValue234[recoveredValue168];
                                 double recoveredValue236 = recoveredValue235;
                                 double[] recoveredValue237 = (double[])((java.lang.Object)(recoveredValue165));
                                 double[] recoveredValue238 = (double[])((java.lang.Object)(recoveredValue237));
                                 double recoveredValue239 = recoveredValue238[recoveredValue168];
                                 double recoveredValue240 = recoveredValue239;
                                 double[] recoveredValue241 = (double[])((java.lang.Object)(recoveredValue166));
                                 double[] recoveredValue242 = (double[])((java.lang.Object)(recoveredValue241));
                                 double recoveredValue243 = recoveredValue242[recoveredValue168];
                                 double recoveredValue244 = recoveredValue243;
                                 recoveredValue246 = (double)(recoveredValue232);
                     recoveredValue247 = (double)(recoveredValue236);
                     recoveredValue248 = (double)(recoveredValue240);
                     recoveredValue249 = (double)(recoveredValue244);
                     recoveredValue250 = (double)(recoveredValue232);
                                 break joinrecoveredValue189;
                              }
                           }
                           }
                           int recoveredValue251 = (recoveredValue250 > recoveredValue247 ? 1 : recoveredValue250 == recoveredValue247 ? 0 : -1);
                           joinrecoveredValue252: {
                     if (recoveredValue251 != 0) {
                              double recoveredValue253 = (1.0D - recoveredValue88);
                              double recoveredValue254 = (recoveredValue246 * recoveredValue253);
                              double recoveredValue255 = (recoveredValue247 * recoveredValue88);
                              double recoveredValue256 = (recoveredValue254 + recoveredValue255);
                              double recoveredValue257 = (1.0D - recoveredValue96);
                              double recoveredValue258 = (recoveredValue256 * recoveredValue257);
                              double recoveredValue259 = (1.0D - recoveredValue88);
                              double recoveredValue260 = (recoveredValue248 * recoveredValue259);
                              double recoveredValue261 = (recoveredValue249 * recoveredValue88);
                              double recoveredValue262 = (recoveredValue260 + recoveredValue261);
                              double recoveredValue263 = (recoveredValue262 * recoveredValue96);
                              double recoveredValue264 = (recoveredValue258 + recoveredValue263);
                              recoveredValue8[recoveredValue168] = recoveredValue264;
                              
                              break joinrecoveredValue252;
                           } else {
                              int recoveredValue266 = (recoveredValue246 > recoveredValue248 ? 1 : recoveredValue246 == recoveredValue248 ? 0 : -1);
                              if (recoveredValue266 != 0) {
                                 double recoveredValue267 = (1.0D - recoveredValue88);
                                 double recoveredValue268 = (recoveredValue246 * recoveredValue267);
                                 double recoveredValue269 = (recoveredValue247 * recoveredValue88);
                                 double recoveredValue270 = (recoveredValue268 + recoveredValue269);
                                 double recoveredValue271 = (1.0D - recoveredValue96);
                                 double recoveredValue272 = (recoveredValue270 * recoveredValue271);
                                 double recoveredValue273 = (1.0D - recoveredValue88);
                                 double recoveredValue274 = (recoveredValue248 * recoveredValue273);
                                 double recoveredValue275 = (recoveredValue249 * recoveredValue88);
                                 double recoveredValue276 = (recoveredValue274 + recoveredValue275);
                                 double recoveredValue277 = (recoveredValue276 * recoveredValue96);
                                 double recoveredValue278 = (recoveredValue272 + recoveredValue277);
                                 recoveredValue8[recoveredValue168] = recoveredValue278;
                                 
                                 break joinrecoveredValue252;
                              } else {
                                 int recoveredValue280 = (recoveredValue246 > recoveredValue249 ? 1 : recoveredValue246 == recoveredValue249 ? 0 : -1);
                                 if (recoveredValue280 != 0) {
                                    double recoveredValue281 = (1.0D - recoveredValue88);
                                    double recoveredValue282 = (recoveredValue246 * recoveredValue281);
                                    double recoveredValue283 = (recoveredValue247 * recoveredValue88);
                                    double recoveredValue284 = (recoveredValue282 + recoveredValue283);
                                    double recoveredValue285 = (1.0D - recoveredValue96);
                                    double recoveredValue286 = (recoveredValue284 * recoveredValue285);
                                    double recoveredValue287 = (1.0D - recoveredValue88);
                                    double recoveredValue288 = (recoveredValue248 * recoveredValue287);
                                    double recoveredValue289 = (recoveredValue249 * recoveredValue88);
                                    double recoveredValue290 = (recoveredValue288 + recoveredValue289);
                                    double recoveredValue291 = (recoveredValue290 * recoveredValue96);
                                    double recoveredValue292 = (recoveredValue286 + recoveredValue291);
                                    recoveredValue8[recoveredValue168] = recoveredValue292;
                                    
                                    break joinrecoveredValue252;
                                 } else {
                                    recoveredValue8[recoveredValue168] = recoveredValue246;
                                    
                                    break joinrecoveredValue252;
                                 }
                              }
                           }
                           }
                           int recoveredValue295 = recoveredValue168 + (1);
                           int recoveredValue296 = (int)(recoveredValue295);
                           int recoveredValue297 = (int)(recoveredValue295);
                           recoveredValue168 = recoveredValue296;
                           recoveredValue169 = recoveredValue297;
                           continue looprecoveredValue170;
                        }
                     }
                  } else {
                     double recoveredValue298 = arg2[recoveredValue14];
                     int recoveredValue299 = (int)(recoveredValue298);
                     int recoveredValue300 = ((java.awt.image.WritableRaster)(arg1)).getMinX();
                     int recoveredValue301 = (recoveredValue299 + recoveredValue300);
                     int recoveredValue302 = (recoveredValue14 + 1);
                     double recoveredValue303 = arg2[recoveredValue302];
                     int recoveredValue304 = (int)(recoveredValue303);
                     int recoveredValue305 = ((java.awt.image.WritableRaster)(arg1)).getMinY();
                     int recoveredValue306 = (recoveredValue304 + recoveredValue305);
                     java.lang.Object recoveredValue307 = ((java.awt.image.Raster)(arg0)).getDataElements((int)(recoveredValue23), (int)(recoveredValue30), (java.lang.Object)(null));
                     ((java.awt.image.WritableRaster)(arg1)).setDataElements((int)(recoveredValue301), (int)(recoveredValue306), (java.lang.Object)(recoveredValue307));
                     int recoveredValue308 = recoveredValue14 + (2);
                     java.lang.Object recoveredValue309 = (java.lang.Object)(recoveredValue10);
                     java.lang.Object recoveredValue310 = (java.lang.Object)(recoveredValue11);
                     java.lang.Object recoveredValue311 = (java.lang.Object)(recoveredValue12);
                     java.lang.Object recoveredValue312 = (java.lang.Object)(recoveredValue13);
                     int recoveredValue313 = (int)(recoveredValue308);
                     int recoveredValue314 = (int)(recoveredValue308);
                     recoveredValue10 = recoveredValue309;
                     recoveredValue11 = recoveredValue310;
                     recoveredValue12 = recoveredValue311;
                     recoveredValue13 = recoveredValue312;
                     recoveredValue14 = recoveredValue313;
                     recoveredValue15 = recoveredValue314;
                     continue looprecoveredValue16;
                  }
               }
            }
         }
      }
   }

   private void spr_u2019__u2021__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.image.WritableRaster arg1, double[] arg2, double[] arg3) {
      java.awt.Rectangle recoveredValue0 = ((java.awt.image.Raster)(arg0)).getBounds();
      java.awt.Rectangle recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.Raster)(arg0)).getNumBands();
      double[] recoveredValue3 = new double[recoveredValue2];
      double[] recoveredValue4 = recoveredValue3;
      java.lang.Object recoveredValue5 = null;
      int recoveredValue6 = 0;
      java.lang.Object recoveredValue7 = (java.lang.Object)((java.lang.Object)(recoveredValue5));
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = arg2.length;
         if (recoveredValue9 >= recoveredValue11) {
            return;
         } else {
            double recoveredValue12 = arg3[recoveredValue8];
            long recoveredValue13 = java.lang.Math.round((double)(recoveredValue12));
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = ((java.awt.image.Raster)(arg0)).getMinX();
            int recoveredValue16 = (recoveredValue14 + recoveredValue15);
            int recoveredValue17 = (recoveredValue8 + 1);
            double recoveredValue18 = arg3[recoveredValue17];
            long recoveredValue19 = java.lang.Math.round((double)(recoveredValue18));
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = ((java.awt.image.Raster)(arg0)).getMinY();
            int recoveredValue22 = (recoveredValue20 + recoveredValue21);
            boolean recoveredValue23 = ((java.awt.Rectangle)(recoveredValue1)).contains((int)(recoveredValue16), (int)(recoveredValue22));
            if ((recoveredValue23 ? 1 : 0) == 0) {
               int recoveredValue24 = recoveredValue8 + (2);
               java.lang.Object recoveredValue25 = (java.lang.Object)(recoveredValue7);
               int recoveredValue26 = (int)(recoveredValue24);
               int recoveredValue27 = (int)(recoveredValue24);
               recoveredValue7 = recoveredValue25;
               recoveredValue8 = recoveredValue26;
               recoveredValue9 = recoveredValue27;
               continue looprecoveredValue10;
            } else {
               double recoveredValue28 = arg3[recoveredValue8];
               int recoveredValue29 = ((java.awt.image.Raster)(arg0)).getMinX();
               double recoveredValue30 = (double)(recoveredValue29);
               double recoveredValue31 = (recoveredValue28 + recoveredValue30);
               double recoveredValue32 = java.lang.Math.floor((double)(recoveredValue31));
               int recoveredValue33 = (int)(recoveredValue32);
               int recoveredValue34 = recoveredValue33;
               int recoveredValue35 = (recoveredValue8 + 1);
               double recoveredValue36 = arg3[recoveredValue35];
               int recoveredValue37 = ((java.awt.image.Raster)(arg0)).getMinY();
               double recoveredValue38 = (double)(recoveredValue37);
               double recoveredValue39 = (recoveredValue36 + recoveredValue38);
               double recoveredValue40 = java.lang.Math.floor((double)(recoveredValue39));
               int recoveredValue41 = (int)(recoveredValue40);
               int recoveredValue42 = recoveredValue41;
               double recoveredValue43 = arg3[recoveredValue8];
               int recoveredValue44 = ((java.awt.image.Raster)(arg0)).getMinX();
               double recoveredValue45 = (double)(recoveredValue44);
               double recoveredValue46 = (recoveredValue43 + recoveredValue45);
               double recoveredValue47 = (double)(recoveredValue34);
               double recoveredValue48 = (recoveredValue46 - recoveredValue47);
               double recoveredValue49 = recoveredValue48;
               int recoveredValue50 = (recoveredValue8 + 1);
               double recoveredValue51 = arg3[recoveredValue50];
               int recoveredValue52 = ((java.awt.image.Raster)(arg0)).getMinY();
               double recoveredValue53 = (double)(recoveredValue52);
               double recoveredValue54 = (recoveredValue51 + recoveredValue53);
               double recoveredValue55 = (double)(recoveredValue42);
               double recoveredValue56 = (recoveredValue54 - recoveredValue55);
               double recoveredValue57 = recoveredValue56;
               java.util.Arrays.fill((double[])(recoveredValue4), (double)(0.0D));
               int recoveredValue58 = -1;
               java.lang.Object recoveredValue59 = (java.lang.Object)(recoveredValue7);
               int recoveredValue60 = (int)(recoveredValue58);
               int recoveredValue61 = (int)(-1);
               looprecoveredValue62: while (true) {
                  if (recoveredValue61 >= 3) {
                     double recoveredValue63 = arg2[recoveredValue8];
                     int recoveredValue64 = (int)(recoveredValue63);
                     int recoveredValue65 = ((java.awt.image.WritableRaster)(arg1)).getMinX();
                     int recoveredValue66 = (recoveredValue64 + recoveredValue65);
                     int recoveredValue67 = (recoveredValue8 + 1);
                     double recoveredValue68 = arg2[recoveredValue67];
                     int recoveredValue69 = (int)(recoveredValue68);
                     int recoveredValue70 = ((java.awt.image.WritableRaster)(arg1)).getMinY();
                     int recoveredValue71 = (recoveredValue69 + recoveredValue70);
                     ((java.awt.image.WritableRaster)(arg1)).setPixel((int)(recoveredValue66), (int)(recoveredValue71), (double[])(recoveredValue4));
                     int recoveredValue72 = recoveredValue8 + (2);
                     java.lang.Object recoveredValue73 = (java.lang.Object)(recoveredValue59);
                     int recoveredValue74 = (int)(recoveredValue72);
                     int recoveredValue75 = (int)(recoveredValue72);
                     recoveredValue7 = recoveredValue73;
                     recoveredValue8 = recoveredValue74;
                     recoveredValue9 = recoveredValue75;
                     continue looprecoveredValue10;
                  } else {
                     int recoveredValue76 = -1;
                     java.lang.Object recoveredValue77 = (java.lang.Object)(recoveredValue59);
                     int recoveredValue78 = (int)(recoveredValue76);
                     int recoveredValue79 = (int)(-1);
                     looprecoveredValue80: while (true) {
                        if (recoveredValue79 >= 3) {
                           int recoveredValue81 = recoveredValue60 + (1);
                           java.lang.Object recoveredValue82 = (java.lang.Object)(recoveredValue77);
                           int recoveredValue83 = (int)(recoveredValue81);
                           int recoveredValue84 = (int)(recoveredValue81);
                           recoveredValue59 = recoveredValue82;
                           recoveredValue60 = recoveredValue83;
                           recoveredValue61 = recoveredValue84;
                           continue looprecoveredValue62;
                        } else {
                           double recoveredValue85 = 0.0D;
                           double recoveredValue86 = 0.0D;
                           double recoveredValue87 = (double)(recoveredValue60);
                           double recoveredValue88 = (recoveredValue87 - recoveredValue49);
                           double recoveredValue89 = (recoveredValue88 + 2.0D);
                           double recoveredValue90 = recoveredValue89;
                           double recoveredValue91 = (recoveredValue90 * recoveredValue90);
                           double recoveredValue92 = (recoveredValue91 * recoveredValue90);
                           double recoveredValue93 = (recoveredValue85 + recoveredValue92);
                           double recoveredValue94 = recoveredValue93;
                           double recoveredValue95 = (double)(recoveredValue60);
                           double recoveredValue96 = (recoveredValue95 - recoveredValue49);
                           double recoveredValue97 = (recoveredValue96 + 1.0D);
                           double recoveredValue98 = recoveredValue97;
                           int recoveredValue99 = (recoveredValue97 > 0.0D ? 1 : recoveredValue97 == 0.0D ? 0 : -1);
                           double recoveredValue108;
                           joinrecoveredValue100: {
                     if (recoveredValue99 <= 0) {
                              recoveredValue108 = (double)(recoveredValue94);
                              break joinrecoveredValue100;
                           } else {
                              double recoveredValue102 = (4.0D * recoveredValue98);
                              double recoveredValue103 = (recoveredValue102 * recoveredValue98);
                              double recoveredValue104 = (recoveredValue103 * recoveredValue98);
                              double recoveredValue105 = (recoveredValue94 - recoveredValue104);
                              double recoveredValue106 = recoveredValue105;
                              recoveredValue108 = (double)(recoveredValue106);
                              break joinrecoveredValue100;
                           }
                           }
                           double recoveredValue109 = (double)(recoveredValue60);
                           double recoveredValue110 = (recoveredValue109 - recoveredValue49);
                           double recoveredValue111 = recoveredValue110;
                           int recoveredValue112 = (recoveredValue110 > 0.0D ? 1 : recoveredValue110 == 0.0D ? 0 : -1);
                           double recoveredValue121;
                           joinrecoveredValue113: {
                     if (recoveredValue112 <= 0) {
                              recoveredValue121 = (double)(recoveredValue108);
                              break joinrecoveredValue113;
                           } else {
                              double recoveredValue115 = (6.0D * recoveredValue111);
                              double recoveredValue116 = (recoveredValue115 * recoveredValue111);
                              double recoveredValue117 = (recoveredValue116 * recoveredValue111);
                              double recoveredValue118 = (recoveredValue108 + recoveredValue117);
                              double recoveredValue119 = recoveredValue118;
                              recoveredValue121 = (double)(recoveredValue119);
                              break joinrecoveredValue113;
                           }
                           }
                           double recoveredValue122 = (double)(recoveredValue60);
                           double recoveredValue123 = (recoveredValue122 - recoveredValue49);
                           double recoveredValue124 = (recoveredValue123 - 1.0D);
                           double recoveredValue125 = recoveredValue124;
                           int recoveredValue126 = (recoveredValue124 > 0.0D ? 1 : recoveredValue124 == 0.0D ? 0 : -1);
                           double recoveredValue135;
                           joinrecoveredValue127: {
                     if (recoveredValue126 <= 0) {
                              recoveredValue135 = (double)(recoveredValue121);
                              break joinrecoveredValue127;
                           } else {
                              double recoveredValue129 = (4.0D * recoveredValue125);
                              double recoveredValue130 = (recoveredValue129 * recoveredValue125);
                              double recoveredValue131 = (recoveredValue130 * recoveredValue125);
                              double recoveredValue132 = (recoveredValue121 - recoveredValue131);
                              double recoveredValue133 = recoveredValue132;
                              recoveredValue135 = (double)(recoveredValue133);
                              break joinrecoveredValue127;
                           }
                           }
                           double recoveredValue136 = (recoveredValue135 / 6.0D);
                           double recoveredValue137 = recoveredValue136;
                           double recoveredValue138 = (double)(recoveredValue78);
                           double recoveredValue139 = (recoveredValue57 - recoveredValue138);
                           double recoveredValue140 = (recoveredValue139 + 2.0D);
                           double recoveredValue141 = recoveredValue140;
                           int recoveredValue142 = (recoveredValue140 > 0.0D ? 1 : recoveredValue140 == 0.0D ? 0 : -1);
                           double recoveredValue150;
                           joinrecoveredValue143: {
                     if (recoveredValue142 <= 0) {
                              recoveredValue150 = (double)(recoveredValue86);
                              break joinrecoveredValue143;
                           } else {
                              double recoveredValue145 = (recoveredValue141 * recoveredValue141);
                              double recoveredValue146 = (recoveredValue145 * recoveredValue141);
                              double recoveredValue147 = (recoveredValue86 + recoveredValue146);
                              double recoveredValue148 = recoveredValue147;
                              recoveredValue150 = (double)(recoveredValue148);
                              break joinrecoveredValue143;
                           }
                           }
                           double recoveredValue151 = (double)(recoveredValue78);
                           double recoveredValue152 = (recoveredValue57 - recoveredValue151);
                           double recoveredValue153 = (recoveredValue152 + 1.0D);
                           double recoveredValue154 = recoveredValue153;
                           int recoveredValue155 = (recoveredValue153 > 0.0D ? 1 : recoveredValue153 == 0.0D ? 0 : -1);
                           double recoveredValue164;
                           joinrecoveredValue156: {
                     if (recoveredValue155 <= 0) {
                              recoveredValue164 = (double)(recoveredValue150);
                              break joinrecoveredValue156;
                           } else {
                              double recoveredValue158 = (4.0D * recoveredValue154);
                              double recoveredValue159 = (recoveredValue158 * recoveredValue154);
                              double recoveredValue160 = (recoveredValue159 * recoveredValue154);
                              double recoveredValue161 = (recoveredValue150 - recoveredValue160);
                              double recoveredValue162 = recoveredValue161;
                              recoveredValue164 = (double)(recoveredValue162);
                              break joinrecoveredValue156;
                           }
                           }
                           double recoveredValue165 = (double)(recoveredValue78);
                           double recoveredValue166 = (recoveredValue57 - recoveredValue165);
                           double recoveredValue167 = recoveredValue166;
                           int recoveredValue168 = (recoveredValue166 > 0.0D ? 1 : recoveredValue166 == 0.0D ? 0 : -1);
                           double recoveredValue177;
                           joinrecoveredValue169: {
                     if (recoveredValue168 <= 0) {
                              recoveredValue177 = (double)(recoveredValue164);
                              break joinrecoveredValue169;
                           } else {
                              double recoveredValue171 = (6.0D * recoveredValue167);
                              double recoveredValue172 = (recoveredValue171 * recoveredValue167);
                              double recoveredValue173 = (recoveredValue172 * recoveredValue167);
                              double recoveredValue174 = (recoveredValue164 + recoveredValue173);
                              double recoveredValue175 = recoveredValue174;
                              recoveredValue177 = (double)(recoveredValue175);
                              break joinrecoveredValue169;
                           }
                           }
                           double recoveredValue178 = (double)(recoveredValue78);
                           double recoveredValue179 = (recoveredValue57 - recoveredValue178);
                           double recoveredValue180 = (recoveredValue179 - 1.0D);
                           double recoveredValue181 = recoveredValue180;
                           int recoveredValue182 = (recoveredValue180 > 0.0D ? 1 : recoveredValue180 == 0.0D ? 0 : -1);
                           double recoveredValue191;
                           joinrecoveredValue183: {
                     if (recoveredValue182 <= 0) {
                              recoveredValue191 = (double)(recoveredValue177);
                              break joinrecoveredValue183;
                           } else {
                              double recoveredValue185 = (4.0D * recoveredValue181);
                              double recoveredValue186 = (recoveredValue185 * recoveredValue181);
                              double recoveredValue187 = (recoveredValue186 * recoveredValue181);
                              double recoveredValue188 = (recoveredValue177 - recoveredValue187);
                              double recoveredValue189 = recoveredValue188;
                              recoveredValue191 = (double)(recoveredValue189);
                              break joinrecoveredValue183;
                           }
                           }
                           double recoveredValue192 = (recoveredValue191 / 6.0D);
                           double recoveredValue193 = recoveredValue192;
                           int recoveredValue194 = (recoveredValue34 + recoveredValue60);
                           int recoveredValue195 = recoveredValue194;
                           int recoveredValue196 = ((java.awt.image.Raster)(arg0)).getMinX();
                           int recoveredValue197 = ((java.awt.image.Raster)(arg0)).getWidth();
                           int recoveredValue198 = (recoveredValue196 + recoveredValue197);
                           int recoveredValue214;
                           joinrecoveredValue199: {
                     if (recoveredValue194 < recoveredValue198) {
                              int recoveredValue200 = ((java.awt.image.Raster)(arg0)).getMinX();
                              int recoveredValue206;
                              joinrecoveredValue201: {
                        if (recoveredValue195 >= recoveredValue200) {
                                 recoveredValue206 = (int)(recoveredValue195);
                                 break joinrecoveredValue201;
                              } else {
                                 int recoveredValue203 = ((java.awt.image.Raster)(arg0)).getMinX();
                                 int recoveredValue204 = recoveredValue203;
                                 recoveredValue206 = (int)(recoveredValue204);
                                 break joinrecoveredValue201;
                              }
                              }
                              recoveredValue214 = (int)(recoveredValue206);
                              break joinrecoveredValue199;
                           } else {
                              int recoveredValue208 = ((java.awt.image.Raster)(arg0)).getMinX();
                              int recoveredValue209 = ((java.awt.image.Raster)(arg0)).getWidth();
                              int recoveredValue210 = (recoveredValue208 + recoveredValue209);
                              int recoveredValue211 = (recoveredValue210 - 1);
                              int recoveredValue212 = recoveredValue211;
                              recoveredValue214 = (int)(recoveredValue212);
                              break joinrecoveredValue199;
                           }
                           }
                           int recoveredValue215 = (recoveredValue42 + recoveredValue78);
                           int recoveredValue216 = recoveredValue215;
                           int recoveredValue217 = ((java.awt.image.Raster)(arg0)).getMinY();
                           int recoveredValue218 = ((java.awt.image.Raster)(arg0)).getHeight();
                           int recoveredValue219 = (recoveredValue217 + recoveredValue218);
                           int recoveredValue235;
                           joinrecoveredValue220: {
                     if (recoveredValue215 < recoveredValue219) {
                              int recoveredValue221 = ((java.awt.image.Raster)(arg0)).getMinY();
                              int recoveredValue227;
                              joinrecoveredValue222: {
                        if (recoveredValue216 >= recoveredValue221) {
                                 recoveredValue227 = (int)(recoveredValue216);
                                 break joinrecoveredValue222;
                              } else {
                                 int recoveredValue224 = ((java.awt.image.Raster)(arg0)).getMinY();
                                 int recoveredValue225 = recoveredValue224;
                                 recoveredValue227 = (int)(recoveredValue225);
                                 break joinrecoveredValue222;
                              }
                              }
                              recoveredValue235 = (int)(recoveredValue227);
                              break joinrecoveredValue220;
                           } else {
                              int recoveredValue229 = ((java.awt.image.Raster)(arg0)).getMinY();
                              int recoveredValue230 = ((java.awt.image.Raster)(arg0)).getHeight();
                              int recoveredValue231 = (recoveredValue229 + recoveredValue230);
                              int recoveredValue232 = (recoveredValue231 - 1);
                              int recoveredValue233 = recoveredValue232;
                              recoveredValue235 = (int)(recoveredValue233);
                              break joinrecoveredValue220;
                           }
                           }
                           int recoveredValue236 = ((java.awt.image.Raster)(arg0)).getTransferType();
                           if (recoveredValue236 == 5) {
                              double[] recoveredValue237 = (double[])((java.lang.Object)(recoveredValue77));
                              double[] recoveredValue238 = (double[])((java.lang.Object)(recoveredValue237));
                              double[] recoveredValue239 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue214), (int)(recoveredValue235), (double[])(recoveredValue238));
                              double[] recoveredValue240 = recoveredValue239;
                              int recoveredValue241 = 0;
                              int recoveredValue242 = (int)(recoveredValue241);
                              int recoveredValue243 = (int)(0);
                              looprecoveredValue244: while (true) {
                                 int recoveredValue245 = recoveredValue4.length;
                                 if (recoveredValue243 >= recoveredValue245) {
                                    int recoveredValue246 = recoveredValue78 + (1);
                                    java.lang.Object recoveredValue247 = (java.lang.Object)(recoveredValue240);
                                    int recoveredValue248 = (int)(recoveredValue246);
                                    int recoveredValue249 = (int)(recoveredValue246);
                                    recoveredValue77 = recoveredValue247;
                                    recoveredValue78 = recoveredValue248;
                                    recoveredValue79 = recoveredValue249;
                                    continue looprecoveredValue80;
                                 } else {
                                    double recoveredValue250 = recoveredValue4[recoveredValue242];
                                    double[] recoveredValue251 = (double[])((java.lang.Object)(recoveredValue240));
                                    double[] recoveredValue252 = (double[])((java.lang.Object)(recoveredValue251));
                                    double recoveredValue253 = recoveredValue252[recoveredValue242];
                                    double recoveredValue254 = (recoveredValue253 * recoveredValue137);
                                    double recoveredValue255 = (recoveredValue254 * recoveredValue193);
                                    double recoveredValue256 = (recoveredValue250 + recoveredValue255);
                                    int recoveredValue257 = recoveredValue242 + (1);
                                    recoveredValue4[recoveredValue242] = recoveredValue256;
                                    int recoveredValue258 = (int)(recoveredValue257);
                                    int recoveredValue259 = (int)(recoveredValue257);
                                    recoveredValue242 = recoveredValue258;
                                    recoveredValue243 = recoveredValue259;
                                    continue looprecoveredValue244;
                                 }
                              }
                           } else {
                              int recoveredValue260 = ((java.awt.image.Raster)(arg0)).getTransferType();
                              if (recoveredValue260 != 4) {
                                 int[] recoveredValue261 = (int[])((java.lang.Object)(recoveredValue77));
                                 int[] recoveredValue262 = (int[])((java.lang.Object)(recoveredValue261));
                                 int[] recoveredValue263 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue214), (int)(recoveredValue235), (int[])(recoveredValue262));
                                 int[] recoveredValue264 = recoveredValue263;
                                 int recoveredValue265 = 0;
                                 int recoveredValue266 = (int)(recoveredValue265);
                                 int recoveredValue267 = (int)(0);
                                 looprecoveredValue268: while (true) {
                                    int recoveredValue269 = recoveredValue4.length;
                                    if (recoveredValue267 >= recoveredValue269) {
                                       int recoveredValue270 = recoveredValue78 + (1);
                                       java.lang.Object recoveredValue271 = (java.lang.Object)(recoveredValue264);
                                       int recoveredValue272 = (int)(recoveredValue270);
                                       int recoveredValue273 = (int)(recoveredValue270);
                                       recoveredValue77 = recoveredValue271;
                                       recoveredValue78 = recoveredValue272;
                                       recoveredValue79 = recoveredValue273;
                                       continue looprecoveredValue80;
                                    } else {
                                       double recoveredValue274 = recoveredValue4[recoveredValue266];
                                       int[] recoveredValue275 = (int[])((java.lang.Object)(recoveredValue264));
                                       int[] recoveredValue276 = (int[])((java.lang.Object)(recoveredValue275));
                                       int recoveredValue277 = recoveredValue276[recoveredValue266];
                                       double recoveredValue278 = (double)(recoveredValue277);
                                       double recoveredValue279 = (recoveredValue278 * recoveredValue137);
                                       double recoveredValue280 = (recoveredValue279 * recoveredValue193);
                                       double recoveredValue281 = (recoveredValue274 + recoveredValue280);
                                       int recoveredValue282 = recoveredValue266 + (1);
                                       recoveredValue4[recoveredValue266] = recoveredValue281;
                                       int recoveredValue283 = (int)(recoveredValue282);
                                       int recoveredValue284 = (int)(recoveredValue282);
                                       recoveredValue266 = recoveredValue283;
                                       recoveredValue267 = recoveredValue284;
                                       continue looprecoveredValue268;
                                    }
                                 }
                              } else {
                                 double[] recoveredValue285 = (double[])((java.lang.Object)(recoveredValue77));
                                 double[] recoveredValue286 = (double[])((java.lang.Object)(recoveredValue285));
                                 double[] recoveredValue287 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue214), (int)(recoveredValue235), (double[])(recoveredValue286));
                                 double[] recoveredValue288 = recoveredValue287;
                                 int recoveredValue289 = 0;
                                 int recoveredValue290 = (int)(recoveredValue289);
                                 int recoveredValue291 = (int)(0);
                                 looprecoveredValue292: while (true) {
                                    int recoveredValue293 = recoveredValue4.length;
                                    if (recoveredValue291 >= recoveredValue293) {
                                       int recoveredValue294 = recoveredValue78 + (1);
                                       java.lang.Object recoveredValue295 = (java.lang.Object)(recoveredValue288);
                                       int recoveredValue296 = (int)(recoveredValue294);
                                       int recoveredValue297 = (int)(recoveredValue294);
                                       recoveredValue77 = recoveredValue295;
                                       recoveredValue78 = recoveredValue296;
                                       recoveredValue79 = recoveredValue297;
                                       continue looprecoveredValue80;
                                    } else {
                                       double recoveredValue298 = recoveredValue4[recoveredValue290];
                                       double[] recoveredValue299 = (double[])((java.lang.Object)(recoveredValue288));
                                       double[] recoveredValue300 = (double[])((java.lang.Object)(recoveredValue299));
                                       double recoveredValue301 = recoveredValue300[recoveredValue290];
                                       double recoveredValue302 = (recoveredValue301 * recoveredValue137);
                                       double recoveredValue303 = (recoveredValue302 * recoveredValue193);
                                       double recoveredValue304 = (recoveredValue298 + recoveredValue303);
                                       int recoveredValue305 = recoveredValue290 + (1);
                                       recoveredValue4[recoveredValue290] = recoveredValue304;
                                       int recoveredValue306 = (int)(recoveredValue305);
                                       int recoveredValue307 = (int)(recoveredValue305);
                                       recoveredValue290 = recoveredValue306;
                                       recoveredValue291 = recoveredValue307;
                                       continue looprecoveredValue292;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
