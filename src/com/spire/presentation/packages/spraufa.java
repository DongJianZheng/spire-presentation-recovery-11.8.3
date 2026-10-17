package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabz;
import com.spire.presentation.packages.sprkgka;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.AlphaComposite;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Rectangle2D.Float;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ColorModel;
import java.awt.image.ImagingOpException;
import java.awt.image.IndexColorModel;
import java.awt.image.Raster;
import java.awt.image.RasterFormatException;
import java.awt.image.RasterOp;
import java.awt.image.WritableRaster;

public class spraufa implements BufferedImageOp, RasterOp {
   private int spr_u2018_;
   private RenderingHints spr_u2020_;
   public static final int spr_u2026_ = 2;
   private AffineTransform spr_u203C_;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   @Override
   public final Rectangle2D getBounds2D(BufferedImage bufferedimage) {
      return this.getBounds2D(bufferedimage.getRaster());
   }

   @Override
   public final Rectangle2D getBounds2D(Raster raster) {
      int i = raster.getWidth();
      int j = raster.getHeight();
      float[] afloat1 = new float[8];
      boolean flag = true;
      afloat1[0] = 0.0F;
      afloat1[1] = 0.0F;
      afloat1[2] = i;
      afloat1[3] = 0.0F;
      afloat1[4] = i;
      afloat1[5] = j;
      afloat1[6] = 0.0F;
      afloat1[7] = j;
      float[] afloat = afloat1;
      this.spr_u203C_.transform(afloat, 0, afloat, 0, 4);
      Float f = new Float(afloat[0], afloat[1], 0.0F, 0.0F);
      f.add(afloat[2], afloat[3]);
      f.add(afloat[4], afloat[5]);
      f.add(afloat[6], afloat[7]);
      return f;
   }

   @Override
   public final BufferedImage filter(BufferedImage bufferedimage, BufferedImage bufferedimage1) {
      if (bufferedimage == bufferedimage1) {
         throw new IllegalArgumentException(sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("fr@oVx\u0015~Ts\u0012i\u0015\u007fP=F|Xx\u0015|F=AuP=QxFi\\sTi\\r["));
      }

      ColorModel colormodel = bufferedimage.getColorModel();
      BufferedImage bufferedimage2 = null;
      if (colormodel instanceof IndexColorModel && (this.spr_u2018_ != 1 || colormodel.getPixelSize() % 8 != 0)) {
         colormodel = (bufferedimage = ((IndexColorModel)colormodel).convertToIntDiscrete(bufferedimage.getRaster(), true)).getColorModel();
      }

      spraufa spraufa;
      if (bufferedimage1 == null) {
         spraufa = this;
         bufferedimage1 = this.createCompatibleDestImage(bufferedimage, colormodel);
      } else {
         if (!colormodel.equals(bufferedimage1.getColorModel())
            && (bufferedimage.getType() != 1 && bufferedimage.getType() != 2 || bufferedimage1.getType() != 1 && bufferedimage1.getType() != 2)) {
            bufferedimage2 = bufferedimage1;
            bufferedimage1 = this.createCompatibleDestImage(bufferedimage, colormodel);
         }

         spraufa = this;
      }

      if (spraufa.spr_u2031__u2021__uFEFF__u2014_/* $VF was: spr‱‡﻿— */(bufferedimage.getRaster(), bufferedimage1.getRaster()) != 0) {
         throw new ImagingOpException(
            sprkgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u001b\u0013\u0017\u001e\u0010R\u0001\u001dU\u0006\u0007\u0013\u001b\u0001\u0013\u001d\u0007\u001fU\u0001\u001a\u0007\u0007\u0011\u0010"
            )
         );
      } else if (bufferedimage2 != null) {
         Graphics2D graphics2d = bufferedimage2.createGraphics();
         graphics2d.setComposite(AlphaComposite.Src);
         graphics2d.drawImage(bufferedimage1, 0, 0, null);
         return bufferedimage2;
      } else {
         return bufferedimage1;
      }
   }

   @Override
   public WritableRaster createCompatibleDestRaster(Raster raster) {
      Rectangle2D rectangle2d = this.getBounds2D(raster);
      return raster.createCompatibleWritableRaster((int)rectangle2d.getX(), (int)rectangle2d.getY(), (int)rectangle2d.getWidth(), (int)rectangle2d.getHeight());
   }

   @Override
   public final WritableRaster filter(Raster raster, WritableRaster writableraster) {
      if (raster == writableraster) {
         throw new IllegalArgumentException(sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("fr@oVx\u0015~Ts\u0012i\u0015\u007fP=F|Xx\u0015|F=AuP=QxFi\\sTi\\r["));
      }

      spraufa spraufa;
      if (writableraster == null) {
         spraufa = this;
         writableraster = this.createCompatibleDestRaster(raster);
      } else {
         if (raster.getNumBands() != writableraster.getNumBands()) {
            throw new IllegalArgumentException(
               sprkgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "1\u001b\u0013\u0014\u0010\u0000\u0010\u001c\u0001R\u001b\u0007\u0018\u0010\u0010\u0000U\u001d\u0013R\u0017\u0013\u001b\u0016\u0006R\u001c\u001cU\u0001\u001a\u0007\u0007\u0011\u0010R\u0014\u001c\u0011R\u0011\u0017\u0006\u0006\u001c\u001c\u0014\u0006\u001c\u001d\u001b"
               )
            );
         }

         spraufa = this;
      }

      if (spraufa.spr_u2031__u2021__uFEFF__u2014_/* $VF was: spr‱‡﻿— */(raster, writableraster) != 0) {
         throw new ImagingOpException(sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("H[|WqP=Ar\u0015iG|[nSrGp\u0015nZhG~P"));
      } else {
         return writableraster;
      }
   }

   @Override
   public final Point2D getPoint2D(Point2D point2d, Point2D point2d1) {
      return this.spr_u203C_.transform(point2d, point2d1);
   }

   @Override
   public BufferedImage createCompatibleDestImage(BufferedImage bufferedimage, ColorModel colormodel) {
      Rectangle2D rectangle2d;
      double d0 = (rectangle2d = this.getBounds2D(bufferedimage)).getX() + rectangle2d.getWidth();
      double d1 = rectangle2d.getY() + rectangle2d.getHeight();
      if (d0 <= 0.0 || d1 <= 0.0) {
         String s = sprkgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "!\u0000\u0014\u001c\u0006\u0014\u001a\u0000\u0018\u0017\u0011R\u0002\u001b\u0011\u0006\u001dR]W\u0011[U\u0013\u001b\u0016U\u001a\u0010\u001b\u0012\u001a\u0001R]W\u0011[U\u0001\u001d\u001d\u0000\u001e\u0011R\u0017\u0017U\u0015\u0007\u0017\u0014\u0006\u0010\u0000U\u0006\u001d\u0013\u001bRE"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = d0;
         aobject[1] = d1;
         throw new RasterFormatException(String.format(s, aobject));
      }

      if (colormodel != null) {
         return new BufferedImage(colormodel, colormodel.createCompatibleWritableRaster((int)d0, (int)d1), colormodel.isAlphaPremultiplied(), null);
      }

      ColorModel colormodel1 = bufferedimage.getColorModel();
      return this.spr_u2018_ != 1 && colormodel1 instanceof IndexColorModel
         ? new BufferedImage((int)d0, (int)d1, 2)
         : new BufferedImage(colormodel1, bufferedimage.getRaster().createCompatibleWritableRaster((int)d0, (int)d1), colormodel1.isAlphaPremultiplied(), null);
   }

   public spraufa(AffineTransform affinetransform, int i) {
      if (Math.abs(affinetransform.getDeterminant()) <= Double.MIN_VALUE) {
         throw new ImagingOpException(
            new StringBuilder().insert(0, sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("H[|WqP=Ar\u0015t[kPoA=AoTsF{ZoX")).append(affinetransform).toString()
         );
      }

      this.spr_u203C_ = (AffineTransform)affinetransform.clone();
      if (i != 1 && i != 2 && i != 3) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprkgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     " \u001c\u001e\u001c\u001a\u0005\u001bR\u001c\u001c\u0001\u0017\u0007\u0002\u001a\u001e\u0014\u0006\u001c\u001d\u001bR\u0001\u000b\u0005\u0017O"
                  )
               )
               .append(i)
               .toString()
         );
      }

      this.spr_u2018_ = i;
   }

   public final AffineTransform spr_u203B__u2122_/* $VF was: spr※™ */() {
      return (AffineTransform)this.spr_u203C_.clone();
   }

   public spraufa(AffineTransform affinetransform, RenderingHints renderinghints) {
      this(affinetransform, 1);
      this.spr_u2020_ = renderinghints;
      if (renderinghints != null) {
         Object object;
         if ((object = renderinghints.get(RenderingHints.KEY_INTERPOLATION)) != null) {
            if (object == RenderingHints.VALUE_INTERPOLATION_BILINEAR) {
               this.spr_u2018_ = 2;
               return;
            }

            if (object == RenderingHints.VALUE_INTERPOLATION_BICUBIC) {
               this.spr_u2018_ = 3;
               return;
            }
         } else if (renderinghints.get(RenderingHints.KEY_RENDERING) == RenderingHints.VALUE_RENDER_QUALITY) {
            this.spr_u2018_ = 2;
         }
      }
   }

   public final int spr_u224B__u2021__uFEFF__u2014_/* $VF was: spr≋‡﻿— */() {
      return this.spr_u2018_;
   }

   @Override
   public final RenderingHints getRenderingHints() {
      if (this.spr_u2020_ == null) {
         Object object = null;
         spraufa spraufa;
         switch (this.spr_u2018_) {
            case 1:

               object = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
               spraufa = this;
               break;
            case 2:
               object = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
               spraufa = this;
               break;
            case 3:
               object = RenderingHints.VALUE_INTERPOLATION_BICUBIC;
               spraufa = this;
               break;
            default:
               object = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
               spraufa = this;
         }

         spraufa.spr_u2020_ = new RenderingHints(RenderingHints.KEY_INTERPOLATION, object);
      }

      return this.spr_u2020_;
   }

   private int spr_u2031__u2021__uFEFF__u2014_(java.awt.image.Raster arg0, java.awt.image.WritableRaster arg1) {
      java.awt.Rectangle recoveredValue0 = ((java.awt.image.Raster)(arg0)).getBounds();
      java.awt.Rectangle recoveredValue1 = recoveredValue0;
      java.awt.Rectangle recoveredValue2 = ((java.awt.image.WritableRaster)(arg1)).getBounds();
      java.awt.Rectangle recoveredValue3 = recoveredValue2;
      java.awt.Rectangle recoveredValue7 = new java.awt.Rectangle((int)(0), (int)(0), (int)((((java.awt.Rectangle)(recoveredValue3)).width)), (int)((((java.awt.Rectangle)(recoveredValue3)).height)));
      java.awt.Rectangle recoveredValue8 = recoveredValue7;
      java.awt.geom.Rectangle2D recoveredValue9 = ((com.spire.presentation.packages.spraufa)(this)).getBounds2D((java.awt.image.Raster)(arg0));
      java.awt.Rectangle recoveredValue10 = ((java.awt.geom.Rectangle2D)(recoveredValue9)).getBounds();
      java.awt.Rectangle recoveredValue11 = ((java.awt.Rectangle)(recoveredValue10)).intersection((java.awt.Rectangle)(recoveredValue8));
      java.awt.Rectangle recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = null;
      java.awt.geom.AffineTransform recoveredValue20;
      tryExitrecoveredValue14: {
try {
         java.awt.geom.AffineTransform recoveredValue15 = ((com.spire.presentation.packages.spraufa)(this)).spr_u203C_;
         java.awt.geom.AffineTransform recoveredValue16 = ((java.awt.geom.AffineTransform)(recoveredValue15)).createInverse();
         java.awt.geom.AffineTransform recoveredValue17 = recoveredValue16;
         recoveredValue20 = (java.awt.geom.AffineTransform)(recoveredValue17);
         break tryExitrecoveredValue14;
      } catch (java.awt.geom.NoninvertibleTransformException recoveredValue19) {
         return (int)(-1);
      }
      }
      double[] recoveredValue21 = new double[6];
      double[] recoveredValue22 = recoveredValue21;
      ((java.awt.geom.AffineTransform)(recoveredValue20)).getMatrix((double[])(recoveredValue22));
      int recoveredValue23 = ((java.awt.Rectangle)(recoveredValue1)).x;
      int recoveredValue24 = recoveredValue23;
      int recoveredValue25 = ((java.awt.Rectangle)(recoveredValue1)).y;
      int recoveredValue26 = recoveredValue25;
      int recoveredValue27 = ((java.awt.Rectangle)(recoveredValue1)).x;
      int recoveredValue28 = ((java.awt.Rectangle)(recoveredValue1)).width;
      int recoveredValue29 = (recoveredValue27 + recoveredValue28);
      int recoveredValue30 = recoveredValue29;
      int recoveredValue31 = ((java.awt.Rectangle)(recoveredValue1)).y;
      int recoveredValue32 = ((java.awt.Rectangle)(recoveredValue1)).height;
      int recoveredValue33 = (recoveredValue31 + recoveredValue32);
      int recoveredValue34 = recoveredValue33;
      int recoveredValue35 = ((java.awt.Rectangle)(recoveredValue12)).x;
      int recoveredValue36 = ((java.awt.Rectangle)(recoveredValue3)).x;
      int recoveredValue37 = (recoveredValue35 + recoveredValue36);
      int recoveredValue38 = recoveredValue37;
      int recoveredValue39 = ((java.awt.Rectangle)(recoveredValue12)).y;
      int recoveredValue40 = ((java.awt.Rectangle)(recoveredValue3)).y;
      int recoveredValue41 = (recoveredValue39 + recoveredValue40);
      int recoveredValue42 = recoveredValue41;
      int recoveredValue43 = ((java.awt.Rectangle)(recoveredValue12)).width;
      int recoveredValue44 = (recoveredValue38 + recoveredValue43);
      int recoveredValue45 = recoveredValue44;
      int recoveredValue46 = ((java.awt.Rectangle)(recoveredValue12)).height;
      int recoveredValue47 = (recoveredValue42 + recoveredValue46);
      int recoveredValue48 = recoveredValue47;
      double recoveredValue49 = recoveredValue22[0];
      double recoveredValue50 = (recoveredValue49 * 256.0D);
      int recoveredValue51 = (int)(recoveredValue50);
      int recoveredValue52 = recoveredValue51;
      double recoveredValue53 = recoveredValue22[1];
      double recoveredValue54 = (recoveredValue53 * 256.0D);
      int recoveredValue55 = (int)(recoveredValue54);
      int recoveredValue56 = recoveredValue55;
      double recoveredValue57 = recoveredValue22[2];
      double recoveredValue58 = (recoveredValue57 * 256.0D);
      int recoveredValue59 = (int)(recoveredValue58);
      int recoveredValue60 = recoveredValue59;
      double recoveredValue61 = recoveredValue22[3];
      double recoveredValue62 = (recoveredValue61 * 256.0D);
      int recoveredValue63 = (int)(recoveredValue62);
      int recoveredValue64 = recoveredValue63;
      double recoveredValue65 = recoveredValue22[4];
      double recoveredValue66 = (recoveredValue65 * 256.0D);
      int recoveredValue67 = (int)(recoveredValue66);
      int recoveredValue68 = ((java.awt.Rectangle)(recoveredValue12)).x;
      int recoveredValue69 = (recoveredValue52 * recoveredValue68);
      int recoveredValue70 = (recoveredValue67 + recoveredValue69);
      int recoveredValue71 = ((java.awt.Rectangle)(recoveredValue12)).y;
      int recoveredValue72 = (recoveredValue60 * recoveredValue71);
      int recoveredValue73 = (recoveredValue70 + recoveredValue72);
      int recoveredValue74 = ((java.awt.Rectangle)(recoveredValue1)).x;
      int recoveredValue75 = (recoveredValue74 * 256);
      int recoveredValue76 = (recoveredValue73 + recoveredValue75);
      int recoveredValue77 = recoveredValue76;
      double recoveredValue78 = recoveredValue22[5];
      double recoveredValue79 = (recoveredValue78 * 256.0D);
      int recoveredValue80 = (int)(recoveredValue79);
      int recoveredValue81 = ((java.awt.Rectangle)(recoveredValue12)).x;
      int recoveredValue82 = (recoveredValue56 * recoveredValue81);
      int recoveredValue83 = (recoveredValue80 + recoveredValue82);
      int recoveredValue84 = ((java.awt.Rectangle)(recoveredValue12)).y;
      int recoveredValue85 = (recoveredValue64 * recoveredValue84);
      int recoveredValue86 = (recoveredValue83 + recoveredValue85);
      int recoveredValue87 = ((java.awt.Rectangle)(recoveredValue1)).y;
      int recoveredValue88 = (recoveredValue87 * 256);
      int recoveredValue89 = (recoveredValue86 + recoveredValue88);
      int recoveredValue90 = recoveredValue89;
      int recoveredValue91 = ((java.awt.Rectangle)(recoveredValue12)).width;
      int recoveredValue92 = (recoveredValue52 * recoveredValue91);
      int recoveredValue93 = (recoveredValue60 - recoveredValue92);
      int recoveredValue94 = recoveredValue93;
      int recoveredValue95 = ((java.awt.Rectangle)(recoveredValue12)).width;
      int recoveredValue96 = (recoveredValue56 * recoveredValue95);
      int recoveredValue97 = (recoveredValue64 - recoveredValue96);
      int recoveredValue98 = recoveredValue97;
      int recoveredValue99 = ((java.awt.image.Raster)(arg0)).getTransferType();
      int recoveredValue100 = ((java.awt.image.WritableRaster)(arg1)).getTransferType();
      if (recoveredValue99 != recoveredValue100) {
         java.lang.Object recoveredValue101 = null;
         int recoveredValue102 = recoveredValue42;
         int recoveredValue103 = (int)(recoveredValue77);
         int recoveredValue104 = (int)(recoveredValue90);
         float[] recoveredValue105 = (float[])((float[])(recoveredValue101));
         int recoveredValue106 = (int)(recoveredValue102);
         int recoveredValue107 = (int)(recoveredValue42);
         looprecoveredValue108: while (true) {
            if (recoveredValue107 >= recoveredValue48) {
               return (int)(0);
            } else {
               int recoveredValue109 = recoveredValue38;
               int recoveredValue110 = (int)(recoveredValue103);
               int recoveredValue111 = (int)(recoveredValue104);
               float[] recoveredValue112 = (float[])(recoveredValue105);
               int recoveredValue113 = (int)(recoveredValue109);
               int recoveredValue114 = (int)(recoveredValue38);
               looprecoveredValue115: while (true) {
                  if (recoveredValue114 >= recoveredValue45) {
                     int recoveredValue116 = (recoveredValue110 + recoveredValue94);
                     int recoveredValue117 = recoveredValue116;
                     int recoveredValue118 = recoveredValue106 + (1);
                     int recoveredValue119 = (recoveredValue111 + recoveredValue98);
                     int recoveredValue120 = recoveredValue119;
                     int recoveredValue121 = (int)(recoveredValue117);
                     int recoveredValue122 = (int)(recoveredValue120);
                     float[] recoveredValue123 = (float[])(recoveredValue112);
                     int recoveredValue124 = (int)(recoveredValue118);
                     int recoveredValue125 = (int)(recoveredValue118);
                     recoveredValue103 = recoveredValue121;
                     recoveredValue104 = recoveredValue122;
                     recoveredValue105 = recoveredValue123;
                     recoveredValue106 = recoveredValue124;
                     recoveredValue107 = recoveredValue125;
                     continue looprecoveredValue108;
                  } else {
                     int recoveredValue126 = (recoveredValue110 >> 8);
                     int recoveredValue127 = recoveredValue126;
                     int recoveredValue128 = (recoveredValue111 >> 8);
                     int recoveredValue129 = recoveredValue128;
                     if (recoveredValue127 < recoveredValue24) {
                        int recoveredValue130 = (recoveredValue110 + recoveredValue52);
                        int recoveredValue131 = recoveredValue130;
                        int recoveredValue132 = recoveredValue113 + (1);
                        int recoveredValue133 = (recoveredValue111 + recoveredValue56);
                        int recoveredValue134 = recoveredValue133;
                        int recoveredValue135 = (int)(recoveredValue131);
                        int recoveredValue136 = (int)(recoveredValue134);
                        float[] recoveredValue137 = (float[])(recoveredValue112);
                        int recoveredValue138 = (int)(recoveredValue132);
                        int recoveredValue139 = (int)(recoveredValue132);
                        recoveredValue110 = recoveredValue135;
                        recoveredValue111 = recoveredValue136;
                        recoveredValue112 = recoveredValue137;
                        recoveredValue113 = recoveredValue138;
                        recoveredValue114 = recoveredValue139;
                        continue looprecoveredValue115;
                     } else {
                        if (recoveredValue129 < recoveredValue26) {
                           int recoveredValue140 = (recoveredValue110 + recoveredValue52);
                           int recoveredValue141 = recoveredValue140;
                           int recoveredValue142 = recoveredValue113 + (1);
                           int recoveredValue143 = (recoveredValue111 + recoveredValue56);
                           int recoveredValue144 = recoveredValue143;
                           int recoveredValue145 = (int)(recoveredValue141);
                           int recoveredValue146 = (int)(recoveredValue144);
                           float[] recoveredValue147 = (float[])(recoveredValue112);
                           int recoveredValue148 = (int)(recoveredValue142);
                           int recoveredValue149 = (int)(recoveredValue142);
                           recoveredValue110 = recoveredValue145;
                           recoveredValue111 = recoveredValue146;
                           recoveredValue112 = recoveredValue147;
                           recoveredValue113 = recoveredValue148;
                           recoveredValue114 = recoveredValue149;
                           continue looprecoveredValue115;
                        } else {
                           if (recoveredValue127 >= recoveredValue30) {
                              int recoveredValue150 = (recoveredValue110 + recoveredValue52);
                              int recoveredValue151 = recoveredValue150;
                              int recoveredValue152 = recoveredValue113 + (1);
                              int recoveredValue153 = (recoveredValue111 + recoveredValue56);
                              int recoveredValue154 = recoveredValue153;
                              int recoveredValue155 = (int)(recoveredValue151);
                              int recoveredValue156 = (int)(recoveredValue154);
                              float[] recoveredValue157 = (float[])(recoveredValue112);
                              int recoveredValue158 = (int)(recoveredValue152);
                              int recoveredValue159 = (int)(recoveredValue152);
                              recoveredValue110 = recoveredValue155;
                              recoveredValue111 = recoveredValue156;
                              recoveredValue112 = recoveredValue157;
                              recoveredValue113 = recoveredValue158;
                              recoveredValue114 = recoveredValue159;
                              continue looprecoveredValue115;
                           } else {
                              if (recoveredValue129 >= recoveredValue34) {
                                 int recoveredValue160 = (recoveredValue110 + recoveredValue52);
                                 int recoveredValue161 = recoveredValue160;
                                 int recoveredValue162 = recoveredValue113 + (1);
                                 int recoveredValue163 = (recoveredValue111 + recoveredValue56);
                                 int recoveredValue164 = recoveredValue163;
                                 int recoveredValue165 = (int)(recoveredValue161);
                                 int recoveredValue166 = (int)(recoveredValue164);
                                 float[] recoveredValue167 = (float[])(recoveredValue112);
                                 int recoveredValue168 = (int)(recoveredValue162);
                                 int recoveredValue169 = (int)(recoveredValue162);
                                 recoveredValue110 = recoveredValue165;
                                 recoveredValue111 = recoveredValue166;
                                 recoveredValue112 = recoveredValue167;
                                 recoveredValue113 = recoveredValue168;
                                 recoveredValue114 = recoveredValue169;
                                 continue looprecoveredValue115;
                              } else {
                                 float[] recoveredValue170 = ((java.awt.image.Raster)(arg0)).getPixel((int)(recoveredValue127), (int)(recoveredValue129), (float[])(recoveredValue112));
                                 float[] recoveredValue171 = recoveredValue170;
                                 ((java.awt.image.WritableRaster)(arg1)).setPixel((int)(recoveredValue113), (int)(recoveredValue106), (float[])(recoveredValue171));
                                 int recoveredValue172 = (recoveredValue110 + recoveredValue52);
                                 int recoveredValue173 = recoveredValue172;
                                 int recoveredValue174 = recoveredValue113 + (1);
                                 int recoveredValue175 = (recoveredValue111 + recoveredValue56);
                                 int recoveredValue176 = recoveredValue175;
                                 int recoveredValue177 = (int)(recoveredValue173);
                                 int recoveredValue178 = (int)(recoveredValue176);
                                 float[] recoveredValue179 = (float[])(recoveredValue171);
                                 int recoveredValue180 = (int)(recoveredValue174);
                                 int recoveredValue181 = (int)(recoveredValue174);
                                 recoveredValue110 = recoveredValue177;
                                 recoveredValue111 = recoveredValue178;
                                 recoveredValue112 = recoveredValue179;
                                 recoveredValue113 = recoveredValue180;
                                 recoveredValue114 = recoveredValue181;
                                 continue looprecoveredValue115;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue182 = recoveredValue42;
         int recoveredValue183 = (int)(recoveredValue77);
         int recoveredValue184 = (int)(recoveredValue90);
         int recoveredValue185 = (int)(recoveredValue182);
         int recoveredValue186 = (int)(recoveredValue42);
         looprecoveredValue187: while (true) {
            if (recoveredValue186 >= recoveredValue48) {
               return (int)(0);
            } else {
               int recoveredValue188 = recoveredValue38;
               int recoveredValue189 = (int)(recoveredValue183);
               int recoveredValue190 = (int)(recoveredValue184);
               int recoveredValue191 = (int)(recoveredValue188);
               int recoveredValue192 = (int)(recoveredValue38);
               looprecoveredValue193: while (true) {
                  if (recoveredValue192 >= recoveredValue45) {
                     int recoveredValue194 = (recoveredValue189 + recoveredValue94);
                     int recoveredValue195 = recoveredValue194;
                     int recoveredValue196 = recoveredValue185 + (1);
                     int recoveredValue197 = (recoveredValue190 + recoveredValue98);
                     int recoveredValue198 = recoveredValue197;
                     int recoveredValue199 = (int)(recoveredValue195);
                     int recoveredValue200 = (int)(recoveredValue198);
                     int recoveredValue201 = (int)(recoveredValue196);
                     int recoveredValue202 = (int)(recoveredValue196);
                     recoveredValue183 = recoveredValue199;
                     recoveredValue184 = recoveredValue200;
                     recoveredValue185 = recoveredValue201;
                     recoveredValue186 = recoveredValue202;
                     continue looprecoveredValue187;
                  } else {
                     int recoveredValue203 = (recoveredValue189 >> 8);
                     int recoveredValue204 = recoveredValue203;
                     int recoveredValue205 = (recoveredValue190 >> 8);
                     int recoveredValue206 = recoveredValue205;
                     if (recoveredValue204 < recoveredValue24) {
                        int recoveredValue207 = (recoveredValue189 + recoveredValue52);
                        int recoveredValue208 = recoveredValue207;
                        int recoveredValue209 = recoveredValue191 + (1);
                        int recoveredValue210 = (recoveredValue190 + recoveredValue56);
                        int recoveredValue211 = recoveredValue210;
                        int recoveredValue212 = (int)(recoveredValue208);
                        int recoveredValue213 = (int)(recoveredValue211);
                        int recoveredValue214 = (int)(recoveredValue209);
                        int recoveredValue215 = (int)(recoveredValue209);
                        recoveredValue189 = recoveredValue212;
                        recoveredValue190 = recoveredValue213;
                        recoveredValue191 = recoveredValue214;
                        recoveredValue192 = recoveredValue215;
                        continue looprecoveredValue193;
                     } else {
                        if (recoveredValue206 < recoveredValue26) {
                           int recoveredValue216 = (recoveredValue189 + recoveredValue52);
                           int recoveredValue217 = recoveredValue216;
                           int recoveredValue218 = recoveredValue191 + (1);
                           int recoveredValue219 = (recoveredValue190 + recoveredValue56);
                           int recoveredValue220 = recoveredValue219;
                           int recoveredValue221 = (int)(recoveredValue217);
                           int recoveredValue222 = (int)(recoveredValue220);
                           int recoveredValue223 = (int)(recoveredValue218);
                           int recoveredValue224 = (int)(recoveredValue218);
                           recoveredValue189 = recoveredValue221;
                           recoveredValue190 = recoveredValue222;
                           recoveredValue191 = recoveredValue223;
                           recoveredValue192 = recoveredValue224;
                           continue looprecoveredValue193;
                        } else {
                           if (recoveredValue204 >= recoveredValue30) {
                              int recoveredValue225 = (recoveredValue189 + recoveredValue52);
                              int recoveredValue226 = recoveredValue225;
                              int recoveredValue227 = recoveredValue191 + (1);
                              int recoveredValue228 = (recoveredValue190 + recoveredValue56);
                              int recoveredValue229 = recoveredValue228;
                              int recoveredValue230 = (int)(recoveredValue226);
                              int recoveredValue231 = (int)(recoveredValue229);
                              int recoveredValue232 = (int)(recoveredValue227);
                              int recoveredValue233 = (int)(recoveredValue227);
                              recoveredValue189 = recoveredValue230;
                              recoveredValue190 = recoveredValue231;
                              recoveredValue191 = recoveredValue232;
                              recoveredValue192 = recoveredValue233;
                              continue looprecoveredValue193;
                           } else {
                              if (recoveredValue206 >= recoveredValue34) {
                                 int recoveredValue234 = (recoveredValue189 + recoveredValue52);
                                 int recoveredValue235 = recoveredValue234;
                                 int recoveredValue236 = recoveredValue191 + (1);
                                 int recoveredValue237 = (recoveredValue190 + recoveredValue56);
                                 int recoveredValue238 = recoveredValue237;
                                 int recoveredValue239 = (int)(recoveredValue235);
                                 int recoveredValue240 = (int)(recoveredValue238);
                                 int recoveredValue241 = (int)(recoveredValue236);
                                 int recoveredValue242 = (int)(recoveredValue236);
                                 recoveredValue189 = recoveredValue239;
                                 recoveredValue190 = recoveredValue240;
                                 recoveredValue191 = recoveredValue241;
                                 recoveredValue192 = recoveredValue242;
                                 continue looprecoveredValue193;
                              } else {
                                 java.lang.Object recoveredValue243 = ((java.awt.image.Raster)(arg0)).getDataElements((int)(recoveredValue204), (int)(recoveredValue206), (java.lang.Object)(null));
                                 java.lang.Object recoveredValue244 = recoveredValue243;
                                 ((java.awt.image.WritableRaster)(arg1)).setDataElements((int)(recoveredValue191), (int)(recoveredValue185), (java.lang.Object)(recoveredValue244));
                                 int recoveredValue245 = (recoveredValue189 + recoveredValue52);
                                 int recoveredValue246 = recoveredValue245;
                                 int recoveredValue247 = recoveredValue191 + (1);
                                 int recoveredValue248 = (recoveredValue190 + recoveredValue56);
                                 int recoveredValue249 = recoveredValue248;
                                 int recoveredValue250 = (int)(recoveredValue246);
                                 int recoveredValue251 = (int)(recoveredValue249);
                                 int recoveredValue252 = (int)(recoveredValue247);
                                 int recoveredValue253 = (int)(recoveredValue247);
                                 recoveredValue189 = recoveredValue250;
                                 recoveredValue190 = recoveredValue251;
                                 recoveredValue191 = recoveredValue252;
                                 recoveredValue192 = recoveredValue253;
                                 continue looprecoveredValue193;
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
