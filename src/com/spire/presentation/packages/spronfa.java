package com.spire.presentation.packages;

import java.awt.Rectangle;
import java.awt.image.BandedSampleModel;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.awt.image.ComponentSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferShort;
import java.awt.image.DataBufferUShort;
import java.awt.image.DirectColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.MultiPixelPackedSampleModel;
import java.awt.image.Raster;
import java.awt.image.RenderedImage;
import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteOrder;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;

public class spronfa extends ImageWriter {
   private boolean spr_u2021_;
   private int spr_u2022_;
   private ByteArrayOutputStream spr_u00AE_;
   private int spr_u00A9_;
   private ImageOutputStream spr_u2019_ = null;
   private byte[] spr_u00B6_;
   private short[] spr_u201C_;
   private int[] spr_u2018_;
   private int[] spr_u2020_;
   private int spr_u2026_;
   private int[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public boolean canWriteRasters() {
      return true;
   }

   public int spr_u3181__u201D__uFEFF__u2014_/* $VF was: sprㆁ”﻿— */(ImageTypeSpecifier imagetypespecifier) {
      return imagetypespecifier.getBufferedImageType() == 8 ? 3 : 0;
   }

   public boolean spr_u232C__u201D__uFEFF__u2014_/* $VF was: spr⌬”﻿— */(int i, ImageTypeSpecifier imagetypespecifier) {
      if (!this.spr_u2545__u201D__uFEFF__u2014_/* $VF was: spr╅”﻿— */(imagetypespecifier)) {
         return false;
      }

      int j = imagetypespecifier.getBufferedImageType();
      int k = imagetypespecifier.getColorModel().getPixelSize();
      if (this.spr_u201D_ == 2 && k != 4) {
         return false;
      }

      if (this.spr_u201D_ == 1 && k != 8) {
         return false;
      }

      if (k != 16) {
         return true;
      }

      boolean flag = false;
      boolean flag1 = false;
      SampleModel samplemodel;
      if ((samplemodel = imagetypespecifier.getSampleModel()) instanceof SinglePixelPackedSampleModel) {
         int[] aint = ((SinglePixelPackedSampleModel)samplemodel).getSampleSize();
         flag = true;
         flag1 = true;

         int l;
         for (int i1 = l = 0; i1 < aint.length; i1 = l) {
            flag &= aint[l] == 5;
            boolean flag2 = flag1 & (aint[l] == 5 || l == 1 && aint[l] == 6);
            l++;
            flag1 = flag2;
         }
      }

      return this.spr_u201D_ == 0 && flag || this.spr_u201D_ == 3 && flag1;
   }

   @Override
   public ImageWriteParam getDefaultWriteParam() {
      return new sproofa();
   }

   public spronfa(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
      this.spr_u00AE_ = null;
      this.spr_u2021_ = false;
      this.spr_u2026_ = 0;
   }

   public boolean spr_u222B__u2021__uFEFF__u2014_/* $VF was: spr∫‡﻿— */(int i, ColorModel colormodel, SampleModel samplemodel) {
      ImageTypeSpecifier imagetypespecifier = new ImageTypeSpecifier(colormodel, samplemodel);
      return this.spr_u232C__u201D__uFEFF__u2014_/* $VF was: spr⌬”﻿— */(i, imagetypespecifier);
   }

   @Override
   public void setOutput(Object object) {
      super.setOutput(object);
      if (object != null) {
         if (!(object instanceof ImageOutputStream)) {
            throw new IllegalArgumentException(sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0000)\u000f3\u0007;N0\u001b+\u001e*\u001a\u007f\u001a&\u001e:"));
         }

         this.spr_u2019_ = (ImageOutputStream)object;
         this.spr_u2019_.setByteOrder(ByteOrder.LITTLE_ENDIAN);
      } else {
         this.spr_u2019_ = null;
      }
   }

   @Override
   public void reset() {
      super.reset();
      this.spr_u2019_ = null;
   }

   public void spr_u00A7__u201D__uFEFF__u2014_/* $VF was: spr§”﻿— */(int i, int j, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3) {
      abyte2[j] = (byte)(0xFF & i >> 24);
      abyte1[j] = (byte)(0xFF & i >> 16);
      abyte[j] = (byte)(0xFF & i >> 8);
      abyte3[j] = (byte)(0xFF & i);
   }

   @Override
   public IIOMetadata convertImageMetadata(IIOMetadata iiometadata, ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata getDefaultStreamMetadata(ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata convertStreamMetadata(IIOMetadata iiometadata, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void write(IIOMetadata iiometadata, IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (this.spr_u2019_ == null) {
         throw new IllegalStateException(sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d+\u001c:\u000f2NbS\u007f\u0000*\u00023"));
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("FFNLJ\u000b\u0012\u0016\u000fEZGC"));
      }

      this.clearAbortRequest();
      this.processImageStarted(0);
      if (imagewriteparam == null) {
         imagewriteparam = this.getDefaultWriteParam();
      }

      ImageWriteParam imagewriteparam1 = imagewriteparam;
      int i = 24;
      boolean flag = false;
      int j = 0;
      IndexColorModel indexcolormodel = null;
      RenderedImage renderedimage = null;
      Raster raster = null;
      boolean flag1 = iioimage.hasRaster();
      Rectangle rectangle = imagewriteparam.getSourceRegion();
      SampleModel samplemodel = null;
      Object object = null;
      this.spr_u2026_ = 0;
      renderedimage = iioimage.getRenderedImage();
      if ((renderedimage = this.spr_u2529__u201D__uFEFF__u2014_/* $VF was: spr┩”﻿— */(iioimage.getRenderedImage())) != null) {
         ColorModel colormodel;
         Rectangle rectangle3;
         if (flag1) {
            renderedimage = null;
            samplemodel = (raster = iioimage.getRaster()).getSampleModel();
            colormodel = spr_uFEFF__u2014__u2021__uFEFF__u2014_/* $VF was: spr﻿—‡﻿— */(null, samplemodel);
            rectangle3 = rectangle == null ? (rectangle = raster.getBounds()) : (rectangle = rectangle.intersection(raster.getBounds()));
         } else {
            samplemodel = renderedimage.getSampleModel();
            colormodel = renderedimage.getColorModel();
            Rectangle rectangle1 = new Rectangle(renderedimage.getMinX(), renderedimage.getMinY(), renderedimage.getWidth(), renderedimage.getHeight());
            rectangle3 = rectangle == null ? (rectangle = rectangle1) : (rectangle = rectangle.intersection(rectangle1));
         }

         if (rectangle3.isEmpty()) {
            throw new RuntimeException(sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0001*\u001c<\u000b\r\u000b8\u00070\u0000\u007f\u0007,N:\u0003/\u001a&"));
         }

         int l7 = imagewriteparam.getSourceXSubsampling();
         int k = imagewriteparam.getSourceYSubsampling();
         int l = imagewriteparam.getSubsamplingXOffset();
         int i1 = imagewriteparam.getSubsamplingYOffset();
         int j1 = samplemodel.getDataType();
         rectangle.translate(l, i1);
         rectangle.width -= l;
         rectangle.height -= i1;
         int k1 = rectangle.x / l7;
         int l1 = rectangle.y / k;
         this.spr_u2022_ = (rectangle.width + l7 - 1) / l7;
         this.spr_u2031_ = (rectangle.height + k - 1) / k;
         l = rectangle.x % l7;
         i1 = rectangle.y % k;
         boolean flag2 = new Rectangle(k1, l1, this.spr_u2022_, this.spr_u2031_).equals(rectangle);
         int[] aint = imagewriteparam.getSourceBands();
         boolean flag3 = true;
         int i2 = samplemodel.getNumBands();
         if (aint != null) {
            samplemodel = samplemodel.createSubsetSampleModel(aint);
            colormodel = null;
            flag3 = false;
            i2 = samplemodel.getNumBands();
         } else {
            int[] aint9 = new int[i2];
            boolean flag15 = true;
            aint = aint9;

            int j2;
            for (int j12 = j2 = 0; j12 < i2; j12 = j2) {
               aint[j2] = j2++;
            }
         }

         boolean flag4;
         int[] aint2;
         int[] aint10;
         label406: {
            aint2 = null;
            flag4 = true;
            if (samplemodel instanceof ComponentSampleModel) {
               aint2 = ((ComponentSampleModel)samplemodel).getBandOffsets();
               if (samplemodel instanceof BandedSampleModel) {
                  flag4 = false;
                  aint10 = aint2;
                  break label406;
               }

               int k2 = 0;

               for (int k12 = k2; k12 < aint2.length; k12 = k2) {
                  boolean flag5 = flag4 & aint2[k2] == aint2.length - k2 - 1;
                  k2++;
                  flag4 = flag5;
               }
            } else if (samplemodel instanceof SinglePixelPackedSampleModel) {
               int[] aint3 = ((SinglePixelPackedSampleModel)samplemodel).getBitOffsets();

               int l2;
               for (int l12 = l2 = 0; l12 < aint3.length - 1; l12 = l2) {
                  boolean flag6 = flag4 & aint3[l2] > aint3[l2 + 1];
                  l2++;
                  flag4 = flag6;
               }
            }

            aint10 = aint2;
         }

         if (aint10 == null) {
            int[] aint11 = new int[i2];
            boolean flag8 = true;
            aint2 = aint11;

            int i8;
            for (int i13 = i8 = 0; i13 < i2; i13 = i8) {
               aint2[i8] = i8++;
            }
         }

         flag2 &= flag4;
         int[] aint4 = samplemodel.getSampleSize();
         int j8 = this.spr_u2022_ * i2;
         spronfa spronfa;
         switch (imagewriteparam1.getCompressionMode()) {
            case 1:

               spronfa = this;
               this.spr_u201D_ = this.spr_u224C__u201D__uFEFF__u2014_/* $VF was: spr≌”﻿— */(colormodel, samplemodel);
               break;
            case 2:
               spronfa = this;
               this.spr_u201D_ = this.spr_u253A__u201D__uFEFF__u2014_/* $VF was: spr┺”﻿— */(imagewriteparam1.getCompressionType());
               break;
            case 3:
               spronfa = this;
               this.spr_u201D_ = this.spr_u224C__u201D__uFEFF__u2014_/* $VF was: spr≌”﻿— */(colormodel, samplemodel);
               break;
            default:
               spronfa = this;
               this.spr_u201D_ = 0;
         }

         if (!spronfa.spr_u222B__u2021__uFEFF__u2014_/* $VF was: spr∫‡﻿— */(this.spr_u201D_, colormodel, samplemodel)) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprnnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("fFNLJ\u000bLJA\u000bAD[\u000bMN\u000fNAH@OJO\u000f\\F_G\u000bLDB[]N\\XFDA\u000b[R_N\u000f"))
                  .append(sproufa.spr_u224B_[this.spr_u201D_])
                  .toString()
            );
         }

         byte[] abyte = null;
         byte[] abyte1 = null;
         byte[] abyte2 = null;
         byte[] abyte3 = null;
         if (this.spr_u201D_ == 3) {
            if ((i = DataBuffer.getDataTypeSize(samplemodel.getDataType())) != 16 && i != 32) {
               i = 32;
               flag2 = false;
            }

            j8 = this.spr_u2022_ * i + 7 >> 3;
            flag = true;
            j = 3;
            byte[] abyte5 = new byte[3];
            boolean flag9 = true;
            abyte = abyte5;
            byte[] abyte6 = new byte[j];
            flag9 = true;
            abyte1 = abyte6;
            byte[] abyte7 = new byte[j];
            flag9 = true;
            abyte2 = abyte7;
            byte[] abyte8 = new byte[j];
            flag9 = true;
            abyte3 = abyte8;
            int i3 = 16711680;
            int j3 = 65280;
            int k3 = 255;
            spronfa spronfaxxx;
            if (i == 16) {
               if (!(colormodel instanceof DirectColorModel)) {
                  throw new IOException(
                     new StringBuilder()
                        .insert(
                           0,
                           sprzzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "\u0016\u0003>\t:N<\u000f1N1\u0001+N=\u000b\u007f\u000b1\r0\n:\n\u007f\u00196\u001a7N<\u00012\u001e-\u000b,\u001d6\u00011N+\u0017/\u000b\u007f"
                           )
                        )
                        .append(sproufa.spr_u224B_[this.spr_u201D_])
                        .toString()
                  );
               }

               DirectColorModel directcolormodel = (DirectColorModel)colormodel;
               spronfaxxx = this;
               i3 = directcolormodel.getRedMask();
               j3 = directcolormodel.getGreenMask();
               k3 = directcolormodel.getBlueMask();
            } else {
               spronfaxxx = this;
            }

            spronfaxxx.spr_u00A7__u201D__uFEFF__u2014_/* $VF was: spr§”﻿— */(i3, 0, abyte, abyte1, abyte2, abyte3);
            this.spr_u00A7__u201D__uFEFF__u2014_/* $VF was: spr§”﻿— */(j3, 1, abyte, abyte1, abyte2, abyte3);
            this.spr_u00A7__u201D__uFEFF__u2014_/* $VF was: spr§”﻿— */(k3, 2, abyte, abyte1, abyte2, abyte3);
            if (!flag2) {
               int[] aint15 = new int[3];
               boolean flag18 = true;
               this.spr_u203C_ = aint15;
               this.spr_u203C_[0] = i3;
               this.spr_u203C_[1] = j3;
               this.spr_u203C_[2] = k3;
               int[] aint14 = new int[3];
               boolean flag17 = true;
               this.spr_u2018_ = aint14;
               this.spr_u2018_[0] = this.spr_u2531__u201D__uFEFF__u2014_/* $VF was: spr┱”﻿— */(i3);
               this.spr_u2018_[1] = this.spr_u2531__u201D__uFEFF__u2014_/* $VF was: spr┱”﻿— */(j3);
               this.spr_u2018_[2] = this.spr_u2531__u201D__uFEFF__u2014_/* $VF was: spr┱”﻿— */(k3);
            }

            if (colormodel instanceof IndexColorModel) {
               indexcolormodel = (IndexColorModel)colormodel;
            }
         } else if (colormodel instanceof IndexColorModel) {
            flag = true;
            boolean flag7;
            if ((j = (indexcolormodel = (IndexColorModel)colormodel).getMapSize()) <= 2) {
               i = 1;
               j8 = this.spr_u2022_ + 7 >> 3;
               flag7 = flag;
            } else if (j <= 16) {
               i = 4;
               j8 = this.spr_u2022_ + 1 >> 1;
               flag7 = flag;
            } else if (j <= 256) {
               i = 8;
               flag7 = flag;
            } else {
               i = 24;
               flag = false;
               j = 0;
               j8 = this.spr_u2022_ * 3;
               flag7 = flag;
            }

            if (flag7) {
               byte[] abyte9 = new byte[j];
               boolean flag10 = true;
               abyte = abyte9;
               byte[] abyte10 = new byte[j];
               flag10 = true;
               abyte1 = abyte10;
               byte[] abyte11 = new byte[j];
               flag10 = true;
               abyte2 = abyte11;
               byte[] abyte12 = new byte[j];
               flag10 = true;
               abyte3 = abyte12;
               indexcolormodel.getAlphas(abyte3);
               indexcolormodel.getReds(abyte);
               indexcolormodel.getGreens(abyte1);
               indexcolormodel.getBlues(abyte2);
            }
         } else if (!(colormodel instanceof ComponentColorModel) || i2 == 1 && colormodel.getPixelSize() == 8 && j1 == 0) {
            if (i2 == 1) {
               flag = true;
               j = 256;
               i = aint4[0];
               j8 = this.spr_u2022_ * i + 7 >> 3;
               byte[] abyte13 = new byte[256];
               boolean flag11 = true;
               abyte = abyte13;
               byte[] abyte14 = new byte[256];
               flag11 = true;
               abyte1 = abyte14;
               byte[] abyte15 = new byte[256];
               flag11 = true;
               abyte2 = abyte15;
               byte[] abyte16 = new byte[256];
               flag11 = true;
               abyte3 = abyte16;

               int k8;
               for (int j13 = k8 = 0; j13 < 256; j13 = k8) {
                  abyte[k8] = (byte)k8;
                  abyte1[k8] = (byte)k8;
                  int j16 = k8;
                  abyte2[k8] = (byte)k8;
                  k8++;
                  abyte3[j16] = -1;
               }
            } else if (samplemodel instanceof SinglePixelPackedSampleModel && flag3) {
               int[] aint5 = samplemodel.getSampleSize();
               i = 0;
               int[] aint6 = aint5;
               int j9 = aint5.length;

               int k9;
               for (int k13 = k9 = 0; k13 < j9; k13 = k9) {
                  int l3 = aint6[k9];
                  k9++;
                  i += l3;
               }

               if ((i = this.spr_u322E__u20DE__u201C__uFEFF__u2014_/* $VF was: spr㈮⃞“﻿— */(i)) != DataBuffer.getDataTypeSize(samplemodel.getDataType())) {
                  flag2 = false;
               }

               j8 = this.spr_u2022_ * i + 7 >> 3;
            }
         } else {
            ComponentColorModel componentcolormodel;
            i = (componentcolormodel = (ComponentColorModel)colormodel).getPixelSize();
         }

         int l8 = 0;
         int i9 = 0;
         byte b2 = 0;
         int l9 = 0;
         byte b3 = 0;
         byte b0 = 0;
         byte b1 = 0;
         int i4 = j;
         int j4;
         if ((j4 = j8 % 4) != 0) {
            j4 = 4 - j4;
         }

         i9 = 54 + j * 4;
         l8 = (l9 = (j8 + j4) * this.spr_u2031_) + i9;
         b2 = 40;
         long k4 = this.spr_u2019_.getStreamPosition();
         this.spr_u2542__u201D__uFEFF__u2014_/* $VF was: spr╂”﻿— */(l8, i9);
         this.spr_u222D__u2021__uFEFF__u2014_/* $VF was: spr∭‡﻿— */(b2, i);
         this.spr_u2019_.writeInt(this.spr_u201D_);
         this.spr_u2019_.writeInt(l9);
         this.spr_u2019_.writeInt(b3);
         this.spr_u2019_.writeInt(b0);
         this.spr_u2019_.writeInt(b1);
         this.spr_u2019_.writeInt(i4);
         if (flag) {
            int l4;
            if (this.spr_u201D_ == 3) {
               for (int l13 = l4 = 0; l13 < 3; l13 = l4) {
                  int i5 = (abyte3[l4] & 255) + (abyte[l4] & 255) * 256 + (abyte1[l4] & 255) * 65536 + (abyte2[l4] & 255) * 16777216;
                  l4++;
                  this.spr_u2019_.writeInt(i5);
               }
            } else {
               for (int i14 = l4 = 0; i14 < j; i14 = l4) {
                  this.spr_u2019_.writeByte(abyte2[l4]);
                  this.spr_u2019_.writeByte(abyte1[l4]);
                  this.spr_u2019_.writeByte(abyte[l4]);
                  this.spr_u2019_.writeByte(abyte3[l4++]);
               }
            }
         }

         int i10;
         int[] aint13 = new int[(i10 = this.spr_u2022_ * i2) * l7];
         boolean flag16 = true;
         int[] aint7 = aint13;
         byte[] abyte19 = new byte[j8];
         flag16 = true;
         this.spr_u00B6_ = abyte19;
         if (this.spr_u201D_ != 4 && this.spr_u201D_ != 5) {
            int j10 = aint2[0];

            int k5;
            for (int j14 = k5 = 1; j14 < aint2.length; j14 = ++k5) {
               if (aint2[k5] > j10) {
                  j10 = aint2[k5];
               }
            }

            int[] aint12 = new int[j10 + 1];
            boolean flag12 = true;
            int[] aint8 = aint12;
            int l5 = j8;
            if (flag2 && flag3) {
               l5 = j8 / (DataBuffer.getDataTypeSize(j1) >> 3);
            }

            int i6;
            int k14 = i6 = 0;

            while (true) {
               if (k14 >= this.spr_u2031_) {
                  break;
               }

               if (this.abortRequested()) {
                  break;
               }

               int j6 = l1 + i6;
               if (!this.spr_u2021_) {
                  j6 = l1 + this.spr_u2031_ - i6 - 1;
               }

               Raster raster1 = raster;
               Rectangle rectangle2 = new Rectangle(k1 * l7 + l, j6 * k + i1, (this.spr_u2022_ - 1) * l7 + 1, 1);
               if (!flag1) {
                  raster1 = renderedimage.getData(rectangle2);
               }

               if (flag2 && flag3) {
                  int l10;
                  label310: {
                     SampleModel samplemodel1 = raster1.getSampleModel();
                     l10 = 0;
                     int i11 = rectangle2.x - raster1.getSampleModelTranslateX();
                     int j11 = rectangle2.y - raster1.getSampleModelTranslateY();
                     if (samplemodel1 instanceof ComponentSampleModel) {
                        ComponentSampleModel componentsamplemodel;
                        l10 = (componentsamplemodel = (ComponentSampleModel)samplemodel1).getOffset(i11, j11, 0);

                        int k7;
                        for (int j15 = k7 = 1; j15 < componentsamplemodel.getNumBands(); j15 = ++k7) {
                           if (l10 > componentsamplemodel.getOffset(i11, j11, k7)) {
                              l10 = componentsamplemodel.getOffset(i11, j11, k7);
                           }
                        }
                     } else {
                        if (samplemodel1 instanceof MultiPixelPackedSampleModel) {
                           MultiPixelPackedSampleModel multipixelpackedsamplemodel = (MultiPixelPackedSampleModel)samplemodel1;
                           l10 = multipixelpackedsamplemodel.getOffset(i11, j11);
                           break label310;
                        }

                        if (samplemodel1 instanceof SinglePixelPackedSampleModel) {
                           SinglePixelPackedSampleModel singlepixelpackedsamplemodel;
                           l10 = (singlepixelpackedsamplemodel = (SinglePixelPackedSampleModel)samplemodel1).getOffset(i11, j11);
                        }
                     }

                  }

                  if (this.spr_u201D_ == 0 || this.spr_u201D_ == 3) {
                     switch (j1) {
                        case 0:

                           byte[] abyte4 = ((DataBufferByte)raster1.getDataBuffer()).getData();
                           this.spr_u2019_.write(abyte4, l10, l5);
                           break;
                        case 1:
                           short[] ashort = ((DataBufferUShort)raster1.getDataBuffer()).getData();
                           this.spr_u2019_.writeShorts(ashort, l10, l5);
                           break;
                        case 2:
                           short[] ashort1 = ((DataBufferShort)raster1.getDataBuffer()).getData();
                           this.spr_u2019_.writeShorts(ashort1, l10, l5);
                           break;
                        case 3:
                           int[] aint1 = ((DataBufferInt)raster1.getDataBuffer()).getData();
                           this.spr_u2019_.writeInts(aint1, l10, l5);
                     }

                     int i12;
                     for (int i16 = i12 = 0; i16 < j4; i16 = i12) {
                        i12++;
                        this.spr_u2019_.writeByte(0);
                     }
                  } else if (this.spr_u201D_ == 2) {
                     if (this.spr_u00B6_ == null || this.spr_u00B6_.length < i10) {
                        byte[] abyte17 = new byte[i10];
                        boolean flag13 = true;
                        this.spr_u00B6_ = abyte17;
                     }

                     raster1.getPixels(rectangle2.x, rectangle2.y, rectangle2.width, rectangle2.height, aint7);
                     int k11 = 0;

                     for (int k15 = k11; k15 < i10; k15 = k11) {
                        int l16 = k11;
                        byte b4 = (byte)aint7[k11];
                        k11++;
                        this.spr_u00B6_[l16] = b4;
                     }

                     this.spr_u2013__u2021__uFEFF__u2014_/* $VF was: spr–‡﻿— */(this.spr_u00B6_, i10);
                  } else if (this.spr_u201D_ == 1) {
                     if (this.spr_u00B6_ == null || this.spr_u00B6_.length < i10) {
                        byte[] abyte18 = new byte[i10];
                        boolean flag14 = true;
                        this.spr_u00B6_ = abyte18;
                     }

                     raster1.getPixels(rectangle2.x, rectangle2.y, rectangle2.width, rectangle2.height, aint7);
                     int l11 = 0;

                     for (int l15 = l11; l15 < i10; l15 = l11) {
                        int i17 = l11;
                        byte b5 = (byte)aint7[l11];
                        l11++;
                        this.spr_u00B6_[i17] = b5;
                     }

                     this.spr_u250B__u201D__uFEFF__u2014_/* $VF was: spr┋”﻿— */(this.spr_u00B6_, i10);
                  }
               } else {
                  raster1.getPixels(rectangle2.x, rectangle2.y, rectangle2.width, rectangle2.height, aint7);
                  if (l7 != 1 || j10 != i2 - 1) {
                     int k6 = 0;
                     int l6 = 0;
                     int i7 = 0;

                     for (int l14 = k6; l14 < this.spr_u2022_; l14 = k6) {
                        System.arraycopy(aint7, l6, aint8, 0, aint8.length);

                        int j7;
                        for (int i15 = j7 = 0; i15 < i2; i15 = j7) {
                           int k16 = i7 + j7;
                           int j17 = aint8[aint[j7]];
                           j7++;
                           aint7[k16] = j17;
                        }

                        k6++;
                        l6 += l7 * i2;
                        i7 += i2;
                     }
                  }

                  this.spr_u2546__u201D__uFEFF__u2014_/* $VF was: spr╆”﻿— */(0, i10, i, aint7, j4, i2, indexcolormodel);
               }

               float f = i6;
               float f1 = this.spr_u2031_;
               i6++;
               this.processImageProgress(100.0F * (f / f1));
               k14 = i6;
            }

            if (this.spr_u201D_ == 2 || this.spr_u201D_ == 1) {
               this.spr_u2019_.writeByte(0);
               this.spr_u2019_.writeByte(1);
               this.spr_u322C__u20DD__u201D__uFEFF__u2014_/* $VF was: spr㈬⃝”﻿— */(2);
               l9 = this.spr_u2026_;
               l8 = this.spr_u2026_ + i9;
               long k10 = this.spr_u2019_.getStreamPosition();
               this.spr_u2019_.seek(k4);
               this.spr_u250F__u201D__uFEFF__u2014_/* $VF was: spr┏”﻿— */(l8, 2);
               this.spr_u2019_.seek(k4);
               this.spr_u250F__u201D__uFEFF__u2014_/* $VF was: spr┏”﻿— */(l9, 34);
               this.spr_u2019_.seek(k10);
            }

            if (this.abortRequested()) {
               this.processWriteAborted();
            } else {
               this.processImageComplete();
               this.spr_u2019_.flushBefore(this.spr_u2019_.getStreamPosition());
            }
         } else {
            this.spr_u00AE_ = new ByteArrayOutputStream();
            this.spr_u2446__u201D__uFEFF__u2014_/* $VF was: spr⑆”﻿— */(iioimage, imagewriteparam1);
            this.spr_u00AE_.flush();
            l9 = this.spr_u00AE_.size();
            long j5 = this.spr_u2019_.getStreamPosition();
            l8 = i9 + l9;
            this.spr_u2019_.seek(k4);
            this.spr_u250F__u201D__uFEFF__u2014_/* $VF was: spr┏”﻿— */(l8, 2);
            this.spr_u2019_.seek(k4);
            this.spr_u250F__u201D__uFEFF__u2014_/* $VF was: spr┏”﻿— */(l9, 34);
            this.spr_u2019_.seek(j5);
            this.spr_u2019_.write(this.spr_u00AE_.toByteArray());
            this.spr_u00AE_ = null;
            if (this.abortRequested()) {
               this.processWriteAborted();
            } else {
               this.processImageComplete();
               this.spr_u2019_.flushBefore(this.spr_u2019_.getStreamPosition());
            }
         }
      }
   }

   public boolean spr_u2545__u201D__uFEFF__u2014_/* $VF was: spr╅”﻿— */(ImageTypeSpecifier imagetypespecifier) {
      int i;
      if ((i = imagetypespecifier.getSampleModel().getDataType()) >= 0 && i <= 3) {
         SampleModel samplemodel;
         int j;
         if ((j = (samplemodel = imagetypespecifier.getSampleModel()).getNumBands()) != 1 && j != 3 && j != 4) {
            return false;
         } else {
            return j == 1 && i != 0 ? false : i <= 0 || samplemodel instanceof SinglePixelPackedSampleModel;
         }
      } else {
         return false;
      }
   }

   public int spr_u224C__u201D__uFEFF__u2014_/* $VF was: spr≌”﻿— */(ColorModel colormodel, SampleModel samplemodel) {
      ImageTypeSpecifier imagetypespecifier = new ImageTypeSpecifier(colormodel, samplemodel);
      return this.spr_u3181__u201D__uFEFF__u2014_/* $VF was: sprㆁ”﻿— */(imagetypespecifier);
   }

   private void spr_u250F__u201D__uFEFF__u2014_(int arg0, int arg1) throws IOException {
      this.spr_u2019_.skipBytes(arg1);
      this.spr_u2019_.writeInt(arg0);
   }

   private int spr_u2531__u201D__uFEFF__u2014_(int arg0) {
      int var2 = 0;

      for(int var10000 = arg0; (var10000 & 1) == 0; arg0 = var10000) {
         var10000 = arg0 >>> 1;
         ++var2;
      }

      return var2;
   }

   private synchronized void spr_u322C__u20DD__u201D__uFEFF__u2014_(int value) { this.spr_u2026_ += value; }

   public static void spr_u250C__u201D__uFEFF__u2014_(com.spire.presentation.packages.spronfa arg0, int arg1, java.lang.String arg2) {
      ((com.spire.presentation.packages.spronfa)(arg0)).processWarningOccurred((int)(arg1), (java.lang.String)(arg2));
      return;
   }

   private void spr_u2542__u201D__uFEFF__u2014_(int arg0, int arg1) throws java.io.IOException {
      javax.imageio.stream.ImageOutputStream recoveredValue0 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue0)).writeByte((int)(66));
      javax.imageio.stream.ImageOutputStream recoveredValue2 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue2)).writeByte((int)(77));
      javax.imageio.stream.ImageOutputStream recoveredValue4 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue4)).writeInt((int)(arg0));
      javax.imageio.stream.ImageOutputStream recoveredValue6 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue6)).writeInt((int)(0));
      javax.imageio.stream.ImageOutputStream recoveredValue8 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue8)).writeInt((int)(arg1));
      return;
   }

   public static void spr_u203B__u2021__uFEFF__u2014_(com.spire.presentation.packages.spronfa arg0, float arg1) {
      ((com.spire.presentation.packages.spronfa)(arg0)).processImageProgress((float)(arg1));
      return;
   }

   private void spr_u222D__u2021__uFEFF__u2014_(int arg0, int arg1) throws java.io.IOException {
      javax.imageio.stream.ImageOutputStream recoveredValue0 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue0)).writeInt((int)(arg0));
      javax.imageio.stream.ImageOutputStream recoveredValue2 = this.spr_u2019_;
      int recoveredValue3 = this.spr_u2022_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue2)).writeInt((int)(recoveredValue3));
      javax.imageio.stream.ImageOutputStream recoveredValue5 = this.spr_u2019_;
      int recoveredValue6 = this.spr_u2031_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue5)).writeInt((int)(recoveredValue6));
      javax.imageio.stream.ImageOutputStream recoveredValue8 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue8)).writeShort((int)(1));
      javax.imageio.stream.ImageOutputStream recoveredValue10 = this.spr_u2019_;
      ((javax.imageio.stream.ImageOutputStream)(recoveredValue10)).writeShort((int)(arg1));
      return;
   }

   private int spr_u322E__u20DE__u201C__uFEFF__u2014_(int arg0) {
      if (arg0 > 8) {
         if (arg0 > 16) {
            if (arg0 > 24) {
               return (int)(32);
            } else {
               return (int)(24);
            }
         } else {
            return (int)(16);
         }
      } else {
         return (int)(8);
      }
   }

   private void spr_u2446__u201D__uFEFF__u2014_(javax.imageio.IIOImage arg0, javax.imageio.ImageWriteParam arg1) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
      if (recoveredValue0 != 4) {
         java.lang.String recoveredValue1 = "png";
         java.lang.String recoveredValue2 = recoveredValue1;
         java.util.Iterator recoveredValue3 = javax.imageio.ImageIO.getImageWritersByFormatName((java.lang.String)(recoveredValue2));
         java.util.Iterator recoveredValue4 = recoveredValue3;
         java.lang.Object recoveredValue5 = null;
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            if (!(recoveredValue5 == null)) {
               java.io.ByteArrayOutputStream recoveredValue7 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               if (!(recoveredValue7 != null)) {
                  java.lang.RuntimeException recoveredValue11 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprzzz.spr_u2156__u201C_((java.lang.String)(("\u0011\u0001\u007f\u001d+\u001c:\u000f2N9\u0001-N(\u001c6\u001a6\u00008N:\u0003=\u000b;\n:\n\u007f\u00072\u000f8\u000b~"))))));
                  throw recoveredValue11;
               }
               com.spire.presentation.packages.sprfvfa recoveredValue13 = new com.spire.presentation.packages.sprfvfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue5)).addIIOWriteProgressListener((javax.imageio.event.IIOWriteProgressListener)(recoveredValue13));
               com.spire.presentation.packages.sprcnfa recoveredValue15 = new com.spire.presentation.packages.sprcnfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue5)).addIIOWriteWarningListener((javax.imageio.event.IIOWriteWarningListener)(recoveredValue15));
               java.io.ByteArrayOutputStream recoveredValue16 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               javax.imageio.stream.ImageOutputStream recoveredValue17 = javax.imageio.ImageIO.createImageOutputStream((java.lang.Object)(recoveredValue16));
               ((javax.imageio.ImageWriter)(recoveredValue5)).setOutput((java.lang.Object)(recoveredValue17));
               javax.imageio.ImageWriteParam recoveredValue18 = ((javax.imageio.ImageWriter)(recoveredValue5)).getDefaultWriteParam();
               javax.imageio.ImageWriteParam recoveredValue19 = recoveredValue18;
               java.awt.Point recoveredValue20 = ((javax.imageio.ImageWriteParam)(arg1)).getDestinationOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue19)).setDestinationOffset((java.awt.Point)(recoveredValue20));
               int[] recoveredValue21 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceBands();
               ((javax.imageio.ImageWriteParam)(recoveredValue19)).setSourceBands((int[])(recoveredValue21));
               java.awt.Rectangle recoveredValue22 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceRegion();
               ((javax.imageio.ImageWriteParam)(recoveredValue19)).setSourceRegion((java.awt.Rectangle)(recoveredValue22));
               int recoveredValue23 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceXSubsampling();
               int recoveredValue24 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceYSubsampling();
               int recoveredValue25 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingXOffset();
               int recoveredValue26 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingYOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue19)).setSourceSubsampling((int)(recoveredValue23), (int)(recoveredValue24), (int)(recoveredValue25), (int)(recoveredValue26));
               ((javax.imageio.ImageWriter)(recoveredValue5)).write((javax.imageio.metadata.IIOMetadata)(null), (javax.imageio.IIOImage)(arg0), (javax.imageio.ImageWriteParam)(recoveredValue19));
               return;
            }
            java.lang.RuntimeException recoveredValue35 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue2))))).append((java.lang.String)((com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(("\u000f\\]B[N]\u000bXJ\\\u000bAD[\u000bIDZEK"))))))))).toString())));
            throw recoveredValue35;
         } else {
            java.lang.Object recoveredValue36 = ((java.util.Iterator)(recoveredValue4)).next();
            javax.imageio.ImageWriter recoveredValue37 = (javax.imageio.ImageWriter)((java.lang.Object)(recoveredValue36));
            javax.imageio.ImageWriter recoveredValue38 = recoveredValue37;
            if (!(recoveredValue38 == null)) {
               java.io.ByteArrayOutputStream recoveredValue39 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               if (!(recoveredValue39 != null)) {
                  java.lang.RuntimeException recoveredValue43 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprzzz.spr_u2156__u201C_((java.lang.String)(("\u0011\u0001\u007f\u001d+\u001c:\u000f2N9\u0001-N(\u001c6\u001a6\u00008N:\u0003=\u000b;\n:\n\u007f\u00072\u000f8\u000b~"))))));
                  throw recoveredValue43;
               }
               com.spire.presentation.packages.sprfvfa recoveredValue45 = new com.spire.presentation.packages.sprfvfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue38)).addIIOWriteProgressListener((javax.imageio.event.IIOWriteProgressListener)(recoveredValue45));
               com.spire.presentation.packages.sprcnfa recoveredValue47 = new com.spire.presentation.packages.sprcnfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue38)).addIIOWriteWarningListener((javax.imageio.event.IIOWriteWarningListener)(recoveredValue47));
               java.io.ByteArrayOutputStream recoveredValue48 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               javax.imageio.stream.ImageOutputStream recoveredValue49 = javax.imageio.ImageIO.createImageOutputStream((java.lang.Object)(recoveredValue48));
               ((javax.imageio.ImageWriter)(recoveredValue38)).setOutput((java.lang.Object)(recoveredValue49));
               javax.imageio.ImageWriteParam recoveredValue50 = ((javax.imageio.ImageWriter)(recoveredValue38)).getDefaultWriteParam();
               javax.imageio.ImageWriteParam recoveredValue51 = recoveredValue50;
               java.awt.Point recoveredValue52 = ((javax.imageio.ImageWriteParam)(arg1)).getDestinationOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue51)).setDestinationOffset((java.awt.Point)(recoveredValue52));
               int[] recoveredValue53 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceBands();
               ((javax.imageio.ImageWriteParam)(recoveredValue51)).setSourceBands((int[])(recoveredValue53));
               java.awt.Rectangle recoveredValue54 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceRegion();
               ((javax.imageio.ImageWriteParam)(recoveredValue51)).setSourceRegion((java.awt.Rectangle)(recoveredValue54));
               int recoveredValue55 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceXSubsampling();
               int recoveredValue56 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceYSubsampling();
               int recoveredValue57 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingXOffset();
               int recoveredValue58 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingYOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue51)).setSourceSubsampling((int)(recoveredValue55), (int)(recoveredValue56), (int)(recoveredValue57), (int)(recoveredValue58));
               ((javax.imageio.ImageWriter)(recoveredValue38)).write((javax.imageio.metadata.IIOMetadata)(null), (javax.imageio.IIOImage)(arg0), (javax.imageio.ImageWriteParam)(recoveredValue51));
               return;
            }
            java.lang.RuntimeException recoveredValue67 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue2))))).append((java.lang.String)((com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(("\u000f\\]B[N]\u000bXJ\\\u000bAD[\u000bIDZEK"))))))))).toString())));
            throw recoveredValue67;
         }
      } else {
         java.lang.String recoveredValue68 = "A_NH";
         java.lang.String recoveredValue69 = com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(recoveredValue68));
         java.lang.String recoveredValue70 = recoveredValue69;
         java.util.Iterator recoveredValue71 = javax.imageio.ImageIO.getImageWritersByFormatName((java.lang.String)(recoveredValue70));
         java.util.Iterator recoveredValue72 = recoveredValue71;
         java.lang.Object recoveredValue73 = null;
         boolean recoveredValue74 = ((java.util.Iterator)(recoveredValue72)).hasNext();
         if ((recoveredValue74 ? 1 : 0) == 0) {
            if (!(recoveredValue73 == null)) {
               java.io.ByteArrayOutputStream recoveredValue75 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               if (!(recoveredValue75 != null)) {
                  java.lang.RuntimeException recoveredValue79 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprzzz.spr_u2156__u201C_((java.lang.String)(("\u0011\u0001\u007f\u001d+\u001c:\u000f2N9\u0001-N(\u001c6\u001a6\u00008N:\u0003=\u000b;\n:\n\u007f\u00072\u000f8\u000b~"))))));
                  throw recoveredValue79;
               }
               com.spire.presentation.packages.sprfvfa recoveredValue81 = new com.spire.presentation.packages.sprfvfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue73)).addIIOWriteProgressListener((javax.imageio.event.IIOWriteProgressListener)(recoveredValue81));
               com.spire.presentation.packages.sprcnfa recoveredValue83 = new com.spire.presentation.packages.sprcnfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue73)).addIIOWriteWarningListener((javax.imageio.event.IIOWriteWarningListener)(recoveredValue83));
               java.io.ByteArrayOutputStream recoveredValue84 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               javax.imageio.stream.ImageOutputStream recoveredValue85 = javax.imageio.ImageIO.createImageOutputStream((java.lang.Object)(recoveredValue84));
               ((javax.imageio.ImageWriter)(recoveredValue73)).setOutput((java.lang.Object)(recoveredValue85));
               javax.imageio.ImageWriteParam recoveredValue86 = ((javax.imageio.ImageWriter)(recoveredValue73)).getDefaultWriteParam();
               javax.imageio.ImageWriteParam recoveredValue87 = recoveredValue86;
               java.awt.Point recoveredValue88 = ((javax.imageio.ImageWriteParam)(arg1)).getDestinationOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue87)).setDestinationOffset((java.awt.Point)(recoveredValue88));
               int[] recoveredValue89 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceBands();
               ((javax.imageio.ImageWriteParam)(recoveredValue87)).setSourceBands((int[])(recoveredValue89));
               java.awt.Rectangle recoveredValue90 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceRegion();
               ((javax.imageio.ImageWriteParam)(recoveredValue87)).setSourceRegion((java.awt.Rectangle)(recoveredValue90));
               int recoveredValue91 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceXSubsampling();
               int recoveredValue92 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceYSubsampling();
               int recoveredValue93 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingXOffset();
               int recoveredValue94 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingYOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue87)).setSourceSubsampling((int)(recoveredValue91), (int)(recoveredValue92), (int)(recoveredValue93), (int)(recoveredValue94));
               ((javax.imageio.ImageWriter)(recoveredValue73)).write((javax.imageio.metadata.IIOMetadata)(null), (javax.imageio.IIOImage)(arg0), (javax.imageio.ImageWriteParam)(recoveredValue87));
               return;
            }
            java.lang.RuntimeException recoveredValue103 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue70))))).append((java.lang.String)((com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(("\u000f\\]B[N]\u000bXJ\\\u000bAD[\u000bIDZEK"))))))))).toString())));
            throw recoveredValue103;
         } else {
            java.lang.Object recoveredValue104 = ((java.util.Iterator)(recoveredValue72)).next();
            javax.imageio.ImageWriter recoveredValue105 = (javax.imageio.ImageWriter)((java.lang.Object)(recoveredValue104));
            javax.imageio.ImageWriter recoveredValue106 = recoveredValue105;
            if (!(recoveredValue106 == null)) {
               java.io.ByteArrayOutputStream recoveredValue107 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               if (!(recoveredValue107 != null)) {
                  java.lang.RuntimeException recoveredValue111 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprzzz.spr_u2156__u201C_((java.lang.String)(("\u0011\u0001\u007f\u001d+\u001c:\u000f2N9\u0001-N(\u001c6\u001a6\u00008N:\u0003=\u000b;\n:\n\u007f\u00072\u000f8\u000b~"))))));
                  throw recoveredValue111;
               }
               com.spire.presentation.packages.sprfvfa recoveredValue113 = new com.spire.presentation.packages.sprfvfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue106)).addIIOWriteProgressListener((javax.imageio.event.IIOWriteProgressListener)(recoveredValue113));
               com.spire.presentation.packages.sprcnfa recoveredValue115 = new com.spire.presentation.packages.sprcnfa((com.spire.presentation.packages.spronfa)(this));
               ((javax.imageio.ImageWriter)(recoveredValue106)).addIIOWriteWarningListener((javax.imageio.event.IIOWriteWarningListener)(recoveredValue115));
               java.io.ByteArrayOutputStream recoveredValue116 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00AE_;
               javax.imageio.stream.ImageOutputStream recoveredValue117 = javax.imageio.ImageIO.createImageOutputStream((java.lang.Object)(recoveredValue116));
               ((javax.imageio.ImageWriter)(recoveredValue106)).setOutput((java.lang.Object)(recoveredValue117));
               javax.imageio.ImageWriteParam recoveredValue118 = ((javax.imageio.ImageWriter)(recoveredValue106)).getDefaultWriteParam();
               javax.imageio.ImageWriteParam recoveredValue119 = recoveredValue118;
               java.awt.Point recoveredValue120 = ((javax.imageio.ImageWriteParam)(arg1)).getDestinationOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue119)).setDestinationOffset((java.awt.Point)(recoveredValue120));
               int[] recoveredValue121 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceBands();
               ((javax.imageio.ImageWriteParam)(recoveredValue119)).setSourceBands((int[])(recoveredValue121));
               java.awt.Rectangle recoveredValue122 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceRegion();
               ((javax.imageio.ImageWriteParam)(recoveredValue119)).setSourceRegion((java.awt.Rectangle)(recoveredValue122));
               int recoveredValue123 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceXSubsampling();
               int recoveredValue124 = ((javax.imageio.ImageWriteParam)(arg1)).getSourceYSubsampling();
               int recoveredValue125 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingXOffset();
               int recoveredValue126 = ((javax.imageio.ImageWriteParam)(arg1)).getSubsamplingYOffset();
               ((javax.imageio.ImageWriteParam)(recoveredValue119)).setSourceSubsampling((int)(recoveredValue123), (int)(recoveredValue124), (int)(recoveredValue125), (int)(recoveredValue126));
               ((javax.imageio.ImageWriter)(recoveredValue106)).write((javax.imageio.metadata.IIOMetadata)(null), (javax.imageio.IIOImage)(arg0), (javax.imageio.ImageWriteParam)(recoveredValue119));
               return;
            }
            java.lang.RuntimeException recoveredValue135 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue70))))).append((java.lang.String)((com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(("\u000f\\]B[N]\u000bXJ\\\u000bAD[\u000bIDZEK"))))))))).toString())));
            throw recoveredValue135;
         }
      }
   }

   private int spr_u253A__u201D__uFEFF__u2014_(java.lang.String arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         java.lang.String[] recoveredValue4 = com.spire.presentation.packages.sproufa.spr_u224B_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 >= recoveredValue5) {
            return (int)(0);
         } else {
            java.lang.String[] recoveredValue6 = com.spire.presentation.packages.sproufa.spr_u224B_;
            java.lang.String recoveredValue7 = recoveredValue6[recoveredValue1];
            boolean recoveredValue8 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(arg0));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               int recoveredValue9 = recoveredValue1 + (1);
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = (int)(recoveredValue9);
               recoveredValue1 = recoveredValue10;
               recoveredValue2 = recoveredValue11;
               continue looprecoveredValue3;
            } else {
               return (int)(recoveredValue1);
            }
         }
      }
   }

   private void spr_u2546__u201D__uFEFF__u2014_(int arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, java.awt.image.IndexColorModel arg6) throws java.io.IOException {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      switch (arg2) {
         case 1: {
         int recoveredValue2 = (int)(arg0);
         int recoveredValue3 = (int)(recoveredValue0);
         int recoveredValue4 = (int)(recoveredValue1);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            if (0 != 0) {
               int recoveredValue7 = (int)(recoveredValue2);
               int recoveredValue8 = (int)(recoveredValue3);
               int recoveredValue9 = (int)(recoveredValue4);
               int recoveredValue10 = (int)(recoveredValue5);
               recoveredValue2 = recoveredValue7;
               recoveredValue3 = recoveredValue8;
               recoveredValue4 = recoveredValue9;
               recoveredValue5 = recoveredValue10;
               continue looprecoveredValue6;
            } else {
               int recoveredValue11 = recoveredValue5;
               int recoveredValue12 = (int)(recoveredValue2);
               int recoveredValue13 = (int)(recoveredValue4);
               int recoveredValue14 = (int)(recoveredValue11);
               int recoveredValue15 = (int)(recoveredValue5);
               looprecoveredValue16: while (true) {
                  int recoveredValue17 = (arg1 / 8);
                  if (recoveredValue15 >= recoveredValue17) {
                     int recoveredValue18 = (arg1 % 8);
                     if (recoveredValue18 <= 0) {
                        javax.imageio.stream.ImageOutputStream recoveredValue19 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        byte[] recoveredValue20 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                        int recoveredValue21 = (arg1 + 7);
                        int recoveredValue22 = (recoveredValue21 / 8);
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue19)).write((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue22));
                        int recoveredValue23 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                        if (recoveredValue23 != 0) {
                           return;
                        } else {
                           int recoveredValue24 = 0;
                           int recoveredValue25 = (int)(recoveredValue24);
                           int recoveredValue26 = (int)(0);
                           looprecoveredValue27: while (true) {
                              if (recoveredValue26 >= arg4) {
                                 return;
                              } else {
                                 int recoveredValue28 = recoveredValue25 + (1);
                                 javax.imageio.stream.ImageOutputStream recoveredValue29 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue29)).writeByte((int)(0));
                                 int recoveredValue30 = (int)(recoveredValue28);
                                 int recoveredValue31 = (int)(recoveredValue28);
                                 recoveredValue25 = recoveredValue30;
                                 recoveredValue26 = recoveredValue31;
                                 continue looprecoveredValue27;
                              }
                           }
                        }
                     } else {
                        int recoveredValue32 = 0;
                        int recoveredValue33 = 0;
                        int recoveredValue34 = (int)(recoveredValue12);
                        int recoveredValue35 = (int)(recoveredValue32);
                        int recoveredValue36 = (int)(recoveredValue33);
                        int recoveredValue37 = (int)(0);
                        looprecoveredValue38: while (true) {
                           int recoveredValue39 = (arg1 % 8);
                           if (recoveredValue37 >= recoveredValue39) {
                              byte[] recoveredValue40 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                              byte recoveredValue41 = (byte)(recoveredValue35);
                              int recoveredValue42 = recoveredValue13 + (1);
                              recoveredValue40[recoveredValue13] = recoveredValue41;
                              javax.imageio.stream.ImageOutputStream recoveredValue43 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              byte[] recoveredValue44 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                              int recoveredValue45 = (arg1 + 7);
                              int recoveredValue46 = (recoveredValue45 / 8);
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue43)).write((byte[])(recoveredValue44), (int)(0), (int)(recoveredValue46));
                              int recoveredValue47 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                              if (recoveredValue47 != 0) {
                                 return;
                              } else {
                                 int recoveredValue48 = 0;
                                 int recoveredValue49 = (int)(recoveredValue48);
                                 int recoveredValue50 = (int)(0);
                                 looprecoveredValue51: while (true) {
                                    if (recoveredValue50 >= arg4) {
                                       return;
                                    } else {
                                       int recoveredValue52 = recoveredValue49 + (1);
                                       javax.imageio.stream.ImageOutputStream recoveredValue53 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue53)).writeByte((int)(0));
                                       int recoveredValue54 = (int)(recoveredValue52);
                                       int recoveredValue55 = (int)(recoveredValue52);
                                       recoveredValue49 = recoveredValue54;
                                       recoveredValue50 = recoveredValue55;
                                       continue looprecoveredValue51;
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue56 = arg3[recoveredValue34];
                              int recoveredValue57 = recoveredValue34 + (1);
                              int recoveredValue58 = (7 - recoveredValue36);
                              int recoveredValue59 = recoveredValue36 + (1);
                              int recoveredValue60 = (recoveredValue56 << recoveredValue58);
                              int recoveredValue61 = (recoveredValue35 | recoveredValue60);
                              int recoveredValue62 = recoveredValue61;
                              int recoveredValue63 = (int)(recoveredValue57);
                              int recoveredValue64 = (int)(recoveredValue62);
                              int recoveredValue65 = (int)(recoveredValue59);
                              int recoveredValue66 = (int)(recoveredValue59);
                              recoveredValue34 = recoveredValue63;
                              recoveredValue35 = recoveredValue64;
                              recoveredValue36 = recoveredValue65;
                              recoveredValue37 = recoveredValue66;
                              continue looprecoveredValue38;
                           }
                        }
                     }
                  } else {
                     byte[] recoveredValue67 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                     int recoveredValue68 = recoveredValue12 + (1);
                     int recoveredValue69 = recoveredValue13 + (1);
                     int recoveredValue70 = arg3[recoveredValue12];
                     int recoveredValue71 = (recoveredValue70 << 7);
                     int recoveredValue72 = arg3[recoveredValue68];
                     int recoveredValue73 = (recoveredValue72 << 6);
                     int recoveredValue74 = recoveredValue68 + (1);
                     int recoveredValue75 = (recoveredValue71 | recoveredValue73);
                     int recoveredValue76 = arg3[recoveredValue74];
                     int recoveredValue77 = (recoveredValue76 << 5);
                     int recoveredValue78 = recoveredValue74 + (1);
                     int recoveredValue79 = (recoveredValue75 | recoveredValue77);
                     int recoveredValue80 = arg3[recoveredValue78];
                     int recoveredValue81 = (recoveredValue80 << 4);
                     int recoveredValue82 = recoveredValue78 + (1);
                     int recoveredValue83 = (recoveredValue79 | recoveredValue81);
                     int recoveredValue84 = arg3[recoveredValue82];
                     int recoveredValue85 = (recoveredValue84 << 3);
                     int recoveredValue86 = recoveredValue82 + (1);
                     int recoveredValue87 = (recoveredValue83 | recoveredValue85);
                     int recoveredValue88 = arg3[recoveredValue86];
                     int recoveredValue89 = (recoveredValue88 << 2);
                     int recoveredValue90 = recoveredValue86 + (1);
                     int recoveredValue91 = (recoveredValue87 | recoveredValue89);
                     int recoveredValue92 = arg3[recoveredValue90];
                     int recoveredValue93 = (recoveredValue92 << 1);
                     int recoveredValue94 = recoveredValue90 + (1);
                     int recoveredValue95 = (recoveredValue91 | recoveredValue93);
                     int recoveredValue96 = arg3[recoveredValue94];
                     int recoveredValue97 = (recoveredValue95 | recoveredValue96);
                     byte recoveredValue98 = (byte)(recoveredValue97);
                     int recoveredValue99 = recoveredValue94 + (1);
                     int recoveredValue100 = recoveredValue14 + (1);
                     recoveredValue67[recoveredValue13] = recoveredValue98;
                     int recoveredValue101 = (int)(recoveredValue99);
                     int recoveredValue102 = (int)(recoveredValue69);
                     int recoveredValue103 = (int)(recoveredValue100);
                     int recoveredValue104 = (int)(recoveredValue100);
                     recoveredValue12 = recoveredValue101;
                     recoveredValue13 = recoveredValue102;
                     recoveredValue14 = recoveredValue103;
                     recoveredValue15 = recoveredValue104;
                     continue looprecoveredValue16;
                  }
               }
            }
         }
         }
         case 4: {
         int recoveredValue105 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
         if (recoveredValue105 != 2) {
            int recoveredValue106 = 0;
            int recoveredValue107 = (int)(arg0);
            int recoveredValue108 = (int)(recoveredValue0);
            int recoveredValue109 = (int)(recoveredValue1);
            int recoveredValue110 = (int)(recoveredValue106);
            int recoveredValue111 = (int)(0);
            looprecoveredValue112: while (true) {
               int recoveredValue113 = (arg1 / 2);
               if (recoveredValue111 >= recoveredValue113) {
                  int recoveredValue114 = (arg1 % 2);
                  if (recoveredValue114 != 1) {
                     javax.imageio.stream.ImageOutputStream recoveredValue115 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     byte[] recoveredValue116 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                     int recoveredValue117 = (arg1 + 1);
                     int recoveredValue118 = (recoveredValue117 / 2);
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue115)).write((byte[])(recoveredValue116), (int)(0), (int)(recoveredValue118));
                     int recoveredValue119 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                     if (recoveredValue119 != 0) {
                        return;
                     } else {
                        int recoveredValue120 = 0;
                        int recoveredValue121 = (int)(recoveredValue120);
                        int recoveredValue122 = (int)(0);
                        looprecoveredValue123: while (true) {
                           if (recoveredValue122 >= arg4) {
                              return;
                           } else {
                              int recoveredValue124 = recoveredValue121 + (1);
                              javax.imageio.stream.ImageOutputStream recoveredValue125 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue125)).writeByte((int)(0));
                              int recoveredValue126 = (int)(recoveredValue124);
                              int recoveredValue127 = (int)(recoveredValue124);
                              recoveredValue121 = recoveredValue126;
                              recoveredValue122 = recoveredValue127;
                              continue looprecoveredValue123;
                           }
                        }
                     }
                  } else {
                     int recoveredValue128 = arg3[recoveredValue107];
                     int recoveredValue129 = (recoveredValue128 << 4);
                     int recoveredValue130 = recoveredValue129;
                     byte[] recoveredValue131 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                     byte recoveredValue132 = (byte)(recoveredValue130);
                     int recoveredValue133 = recoveredValue109 + (1);
                     recoveredValue131[recoveredValue109] = recoveredValue132;
                     javax.imageio.stream.ImageOutputStream recoveredValue134 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     byte[] recoveredValue135 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                     int recoveredValue136 = (arg1 + 1);
                     int recoveredValue137 = (recoveredValue136 / 2);
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue134)).write((byte[])(recoveredValue135), (int)(0), (int)(recoveredValue137));
                     int recoveredValue138 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                     if (recoveredValue138 != 0) {
                        return;
                     } else {
                        int recoveredValue139 = 0;
                        int recoveredValue140 = (int)(recoveredValue139);
                        int recoveredValue141 = (int)(0);
                        looprecoveredValue142: while (true) {
                           if (recoveredValue141 >= arg4) {
                              return;
                           } else {
                              int recoveredValue143 = recoveredValue140 + (1);
                              javax.imageio.stream.ImageOutputStream recoveredValue144 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue144)).writeByte((int)(0));
                              int recoveredValue145 = (int)(recoveredValue143);
                              int recoveredValue146 = (int)(recoveredValue143);
                              recoveredValue140 = recoveredValue145;
                              recoveredValue141 = recoveredValue146;
                              continue looprecoveredValue142;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue147 = arg3[recoveredValue107];
                  int recoveredValue148 = (recoveredValue147 << 4);
                  int recoveredValue149 = recoveredValue107 + (1);
                  int recoveredValue150 = arg3[recoveredValue149];
                  int recoveredValue151 = (recoveredValue148 | recoveredValue150);
                  int recoveredValue152 = recoveredValue151;
                  int recoveredValue153 = recoveredValue149 + (1);
                  byte[] recoveredValue154 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  byte recoveredValue155 = (byte)(recoveredValue152);
                  int recoveredValue156 = recoveredValue109 + (1);
                  int recoveredValue157 = recoveredValue110 + (1);
                  recoveredValue154[recoveredValue109] = recoveredValue155;
                  int recoveredValue158 = (int)(recoveredValue153);
                  int recoveredValue159 = (int)(recoveredValue152);
                  int recoveredValue160 = (int)(recoveredValue156);
                  int recoveredValue161 = (int)(recoveredValue157);
                  int recoveredValue162 = (int)(recoveredValue157);
                  recoveredValue107 = recoveredValue158;
                  recoveredValue108 = recoveredValue159;
                  recoveredValue109 = recoveredValue160;
                  recoveredValue110 = recoveredValue161;
                  recoveredValue111 = recoveredValue162;
                  continue looprecoveredValue112;
               }
            }
         } else {
            byte[] recoveredValue163 = new byte[arg1];
            byte[] recoveredValue164 = recoveredValue163;
            int recoveredValue165 = 0;
            int recoveredValue166 = (int)(arg0);
            int recoveredValue167 = (int)(recoveredValue165);
            int recoveredValue168 = (int)(0);
            looprecoveredValue169: while (true) {
               if (recoveredValue168 >= arg1) {
                  this.spr_u2013__u2021__uFEFF__u2014_((byte[])(recoveredValue164), (int)(arg1));
                  int recoveredValue170 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue170 != 0) {
                     return;
                  } else {
                     int recoveredValue171 = 0;
                     int recoveredValue172 = (int)(recoveredValue171);
                     int recoveredValue173 = (int)(0);
                     looprecoveredValue174: while (true) {
                        if (recoveredValue173 >= arg4) {
                           return;
                        } else {
                           int recoveredValue175 = recoveredValue172 + (1);
                           javax.imageio.stream.ImageOutputStream recoveredValue176 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue176)).writeByte((int)(0));
                           int recoveredValue177 = (int)(recoveredValue175);
                           int recoveredValue178 = (int)(recoveredValue175);
                           recoveredValue172 = recoveredValue177;
                           recoveredValue173 = recoveredValue178;
                           continue looprecoveredValue174;
                        }
                     }
                  }
               } else {
                  int recoveredValue179 = arg3[recoveredValue166];
                  byte recoveredValue180 = (byte)(recoveredValue179);
                  int recoveredValue181 = recoveredValue166 + (1);
                  int recoveredValue182 = recoveredValue167 + (1);
                  recoveredValue164[recoveredValue167] = recoveredValue180;
                  int recoveredValue183 = (int)(recoveredValue181);
                  int recoveredValue184 = (int)(recoveredValue182);
                  int recoveredValue185 = (int)(recoveredValue182);
                  recoveredValue166 = recoveredValue183;
                  recoveredValue167 = recoveredValue184;
                  recoveredValue168 = recoveredValue185;
                  continue looprecoveredValue169;
               }
            }
         }
         }
         case 8: {
         int recoveredValue186 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
         if (recoveredValue186 != 1) {
            int recoveredValue187 = 0;
            int recoveredValue188 = (int)(arg0);
            int recoveredValue189 = (int)(recoveredValue187);
            int recoveredValue190 = (int)(0);
            looprecoveredValue191: while (true) {
               if (recoveredValue190 >= arg1) {
                  javax.imageio.stream.ImageOutputStream recoveredValue192 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                  byte[] recoveredValue193 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  ((javax.imageio.stream.ImageOutputStream)(recoveredValue192)).write((byte[])(recoveredValue193), (int)(0), (int)(arg1));
                  int recoveredValue194 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue194 != 0) {
                     return;
                  } else {
                     int recoveredValue195 = 0;
                     int recoveredValue196 = (int)(recoveredValue195);
                     int recoveredValue197 = (int)(0);
                     looprecoveredValue198: while (true) {
                        if (recoveredValue197 >= arg4) {
                           return;
                        } else {
                           int recoveredValue199 = recoveredValue196 + (1);
                           javax.imageio.stream.ImageOutputStream recoveredValue200 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue200)).writeByte((int)(0));
                           int recoveredValue201 = (int)(recoveredValue199);
                           int recoveredValue202 = (int)(recoveredValue199);
                           recoveredValue196 = recoveredValue201;
                           recoveredValue197 = recoveredValue202;
                           continue looprecoveredValue198;
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue203 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue204 = arg3[recoveredValue188];
                  byte recoveredValue205 = (byte)(recoveredValue204);
                  int recoveredValue206 = recoveredValue188 + (1);
                  int recoveredValue207 = recoveredValue189 + (1);
                  recoveredValue203[recoveredValue189] = recoveredValue205;
                  int recoveredValue208 = (int)(recoveredValue206);
                  int recoveredValue209 = (int)(recoveredValue207);
                  int recoveredValue210 = (int)(recoveredValue207);
                  recoveredValue188 = recoveredValue208;
                  recoveredValue189 = recoveredValue209;
                  recoveredValue190 = recoveredValue210;
                  continue looprecoveredValue191;
               }
            }
         } else {
            int recoveredValue211 = 0;
            int recoveredValue212 = (int)(arg0);
            int recoveredValue213 = (int)(recoveredValue211);
            int recoveredValue214 = (int)(0);
            looprecoveredValue215: while (true) {
               if (recoveredValue214 >= arg1) {
                  byte[] recoveredValue216 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  this.spr_u250B__u201D__uFEFF__u2014_((byte[])(recoveredValue216), (int)(arg1));
                  int recoveredValue217 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue217 != 0) {
                     return;
                  } else {
                     int recoveredValue218 = 0;
                     int recoveredValue219 = (int)(recoveredValue218);
                     int recoveredValue220 = (int)(0);
                     looprecoveredValue221: while (true) {
                        if (recoveredValue220 >= arg4) {
                           return;
                        } else {
                           int recoveredValue222 = recoveredValue219 + (1);
                           javax.imageio.stream.ImageOutputStream recoveredValue223 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue223)).writeByte((int)(0));
                           int recoveredValue224 = (int)(recoveredValue222);
                           int recoveredValue225 = (int)(recoveredValue222);
                           recoveredValue219 = recoveredValue224;
                           recoveredValue220 = recoveredValue225;
                           continue looprecoveredValue221;
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue226 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue227 = arg3[recoveredValue212];
                  byte recoveredValue228 = (byte)(recoveredValue227);
                  int recoveredValue229 = recoveredValue212 + (1);
                  int recoveredValue230 = recoveredValue213 + (1);
                  recoveredValue226[recoveredValue213] = recoveredValue228;
                  int recoveredValue231 = (int)(recoveredValue229);
                  int recoveredValue232 = (int)(recoveredValue230);
                  int recoveredValue233 = (int)(recoveredValue230);
                  recoveredValue212 = recoveredValue231;
                  recoveredValue213 = recoveredValue232;
                  recoveredValue214 = recoveredValue233;
                  continue looprecoveredValue215;
               }
            }
         }
         }
         case 16: {
         short[] recoveredValue234 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
         if (recoveredValue234 != null) {
            int recoveredValue235 = 0;
            int recoveredValue236 = 0;
            int recoveredValue237 = (int)(recoveredValue235);
            int recoveredValue238 = (int)(recoveredValue236);
            int recoveredValue239 = (int)(recoveredValue235);
            looprecoveredValue240: while (true) {
               if (recoveredValue239 >= arg1) {
                  javax.imageio.stream.ImageOutputStream recoveredValue241 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                  short[] recoveredValue242 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                  short[] recoveredValue243 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                  int recoveredValue244 = recoveredValue243.length;
                  ((javax.imageio.stream.ImageOutputStream)(recoveredValue241)).writeShorts((short[])(recoveredValue242), (int)(0), (int)(recoveredValue244));
                  int recoveredValue245 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue245 != 0) {
                     return;
                  } else {
                     int recoveredValue246 = 0;
                     int recoveredValue247 = (int)(recoveredValue246);
                     int recoveredValue248 = (int)(0);
                     looprecoveredValue249: while (true) {
                        if (recoveredValue248 >= arg4) {
                           return;
                        } else {
                           int recoveredValue250 = recoveredValue247 + (1);
                           javax.imageio.stream.ImageOutputStream recoveredValue251 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue251)).writeByte((int)(0));
                           int recoveredValue252 = (int)(recoveredValue250);
                           int recoveredValue253 = (int)(recoveredValue250);
                           recoveredValue247 = recoveredValue252;
                           recoveredValue248 = recoveredValue253;
                           continue looprecoveredValue249;
                        }
                     }
                  }
               } else {
                  short[] recoveredValue254 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                  recoveredValue254[recoveredValue238] = (short)(0);
                  int recoveredValue255 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue255 != 0) {
                     int recoveredValue256 = 0;
                     int recoveredValue257 = (int)(recoveredValue237);
                     int recoveredValue258 = (int)(recoveredValue256);
                     int recoveredValue259 = (int)(0);
                     looprecoveredValue260: while (true) {
                        if (recoveredValue259 >= arg5) {
                           int recoveredValue261 = recoveredValue238 + (1);
                           int recoveredValue262 = (int)(recoveredValue257);
                           int recoveredValue263 = (int)(recoveredValue261);
                           int recoveredValue264 = (int)(recoveredValue257);
                           recoveredValue237 = recoveredValue262;
                           recoveredValue238 = recoveredValue263;
                           recoveredValue239 = recoveredValue264;
                           continue looprecoveredValue240;
                        } else {
                           short[] recoveredValue265 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                           short recoveredValue266 = recoveredValue265[recoveredValue238];
                           int recoveredValue267 = arg3[recoveredValue257];
                           int[] recoveredValue268 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2018_;
                           int recoveredValue269 = recoveredValue268[recoveredValue258];
                           int recoveredValue270 = (recoveredValue267 << recoveredValue269);
                           int[] recoveredValue271 = ((com.spire.presentation.packages.spronfa)(this)).spr_u203C_;
                           int recoveredValue272 = recoveredValue271[recoveredValue258];
                           int recoveredValue273 = (recoveredValue270 & recoveredValue272);
                           int recoveredValue274 = (recoveredValue266 | recoveredValue273);
                           short recoveredValue275 = (short)(recoveredValue274);
                           int recoveredValue276 = recoveredValue258 + (1);
                           recoveredValue265[recoveredValue238] = recoveredValue275;
                           int recoveredValue277 = recoveredValue257 + (1);
                           int recoveredValue278 = (int)(recoveredValue277);
                           int recoveredValue279 = (int)(recoveredValue276);
                           int recoveredValue280 = (int)(recoveredValue276);
                           recoveredValue257 = recoveredValue278;
                           recoveredValue258 = recoveredValue279;
                           recoveredValue259 = recoveredValue280;
                           continue looprecoveredValue260;
                        }
                     }
                  } else {
                     short[] recoveredValue281 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                     int recoveredValue282 = arg3[recoveredValue237];
                     int recoveredValue283 = (31 & recoveredValue282);
                     int recoveredValue284 = (recoveredValue283 << 10);
                     int recoveredValue285 = (recoveredValue237 + 1);
                     int recoveredValue286 = arg3[recoveredValue285];
                     int recoveredValue287 = (31 & recoveredValue286);
                     int recoveredValue288 = (recoveredValue287 << 5);
                     int recoveredValue289 = (recoveredValue284 | recoveredValue288);
                     int recoveredValue290 = (recoveredValue237 + 2);
                     int recoveredValue291 = arg3[recoveredValue290];
                     int recoveredValue292 = (31 & recoveredValue291);
                     int recoveredValue293 = (recoveredValue289 | recoveredValue292);
                     short recoveredValue294 = (short)(recoveredValue293);
                     int recoveredValue295 = recoveredValue237 + (3);
                     recoveredValue281[recoveredValue238] = recoveredValue294;
                     int recoveredValue296 = recoveredValue238 + (1);
                     int recoveredValue297 = (int)(recoveredValue295);
                     int recoveredValue298 = (int)(recoveredValue296);
                     int recoveredValue299 = (int)(recoveredValue295);
                     recoveredValue237 = recoveredValue297;
                     recoveredValue238 = recoveredValue298;
                     recoveredValue239 = recoveredValue299;
                     continue looprecoveredValue240;
                  }
               }
            }
         } else {
            int recoveredValue300 = (arg1 / arg5);
            short[] recoveredValue301 = new short[recoveredValue300];
            ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_ = recoveredValue301;
            int recoveredValue302 = 0;
            int recoveredValue303 = 0;
            int recoveredValue304 = (int)(recoveredValue302);
            int recoveredValue305 = (int)(recoveredValue303);
            int recoveredValue306 = (int)(recoveredValue302);
            looprecoveredValue307: while (true) {
               if (recoveredValue306 >= arg1) {
                  javax.imageio.stream.ImageOutputStream recoveredValue308 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                  short[] recoveredValue309 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                  short[] recoveredValue310 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                  int recoveredValue311 = recoveredValue310.length;
                  ((javax.imageio.stream.ImageOutputStream)(recoveredValue308)).writeShorts((short[])(recoveredValue309), (int)(0), (int)(recoveredValue311));
                  int recoveredValue312 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue312 != 0) {
                     return;
                  } else {
                     int recoveredValue313 = 0;
                     int recoveredValue314 = (int)(recoveredValue313);
                     int recoveredValue315 = (int)(0);
                     looprecoveredValue316: while (true) {
                        if (recoveredValue315 >= arg4) {
                           return;
                        } else {
                           int recoveredValue317 = recoveredValue314 + (1);
                           javax.imageio.stream.ImageOutputStream recoveredValue318 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue318)).writeByte((int)(0));
                           int recoveredValue319 = (int)(recoveredValue317);
                           int recoveredValue320 = (int)(recoveredValue317);
                           recoveredValue314 = recoveredValue319;
                           recoveredValue315 = recoveredValue320;
                           continue looprecoveredValue316;
                        }
                     }
                  }
               } else {
                  short[] recoveredValue321 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                  recoveredValue321[recoveredValue305] = (short)(0);
                  int recoveredValue322 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue322 != 0) {
                     int recoveredValue323 = 0;
                     int recoveredValue324 = (int)(recoveredValue304);
                     int recoveredValue325 = (int)(recoveredValue323);
                     int recoveredValue326 = (int)(0);
                     looprecoveredValue327: while (true) {
                        if (recoveredValue326 >= arg5) {
                           int recoveredValue328 = recoveredValue305 + (1);
                           int recoveredValue329 = (int)(recoveredValue324);
                           int recoveredValue330 = (int)(recoveredValue328);
                           int recoveredValue331 = (int)(recoveredValue324);
                           recoveredValue304 = recoveredValue329;
                           recoveredValue305 = recoveredValue330;
                           recoveredValue306 = recoveredValue331;
                           continue looprecoveredValue307;
                        } else {
                           short[] recoveredValue332 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                           short recoveredValue333 = recoveredValue332[recoveredValue305];
                           int recoveredValue334 = arg3[recoveredValue324];
                           int[] recoveredValue335 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2018_;
                           int recoveredValue336 = recoveredValue335[recoveredValue325];
                           int recoveredValue337 = (recoveredValue334 << recoveredValue336);
                           int[] recoveredValue338 = ((com.spire.presentation.packages.spronfa)(this)).spr_u203C_;
                           int recoveredValue339 = recoveredValue338[recoveredValue325];
                           int recoveredValue340 = (recoveredValue337 & recoveredValue339);
                           int recoveredValue341 = (recoveredValue333 | recoveredValue340);
                           short recoveredValue342 = (short)(recoveredValue341);
                           int recoveredValue343 = recoveredValue325 + (1);
                           recoveredValue332[recoveredValue305] = recoveredValue342;
                           int recoveredValue344 = recoveredValue324 + (1);
                           int recoveredValue345 = (int)(recoveredValue344);
                           int recoveredValue346 = (int)(recoveredValue343);
                           int recoveredValue347 = (int)(recoveredValue343);
                           recoveredValue324 = recoveredValue345;
                           recoveredValue325 = recoveredValue346;
                           recoveredValue326 = recoveredValue347;
                           continue looprecoveredValue327;
                        }
                     }
                  } else {
                     short[] recoveredValue348 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201C_;
                     int recoveredValue349 = arg3[recoveredValue304];
                     int recoveredValue350 = (31 & recoveredValue349);
                     int recoveredValue351 = (recoveredValue350 << 10);
                     int recoveredValue352 = (recoveredValue304 + 1);
                     int recoveredValue353 = arg3[recoveredValue352];
                     int recoveredValue354 = (31 & recoveredValue353);
                     int recoveredValue355 = (recoveredValue354 << 5);
                     int recoveredValue356 = (recoveredValue351 | recoveredValue355);
                     int recoveredValue357 = (recoveredValue304 + 2);
                     int recoveredValue358 = arg3[recoveredValue357];
                     int recoveredValue359 = (31 & recoveredValue358);
                     int recoveredValue360 = (recoveredValue356 | recoveredValue359);
                     short recoveredValue361 = (short)(recoveredValue360);
                     int recoveredValue362 = recoveredValue304 + (3);
                     recoveredValue348[recoveredValue305] = recoveredValue361;
                     int recoveredValue363 = recoveredValue305 + (1);
                     int recoveredValue364 = (int)(recoveredValue362);
                     int recoveredValue365 = (int)(recoveredValue363);
                     int recoveredValue366 = (int)(recoveredValue362);
                     recoveredValue304 = recoveredValue364;
                     recoveredValue305 = recoveredValue365;
                     recoveredValue306 = recoveredValue366;
                     continue looprecoveredValue307;
                  }
               }
            }
         }
         }
         case 24: {
         if (arg5 != 3) {
            int recoveredValue367 = ((java.awt.image.IndexColorModel)(arg6)).getMapSize();
            int recoveredValue368 = recoveredValue367;
            byte[] recoveredValue369 = new byte[recoveredValue367];
            byte[] recoveredValue370 = recoveredValue369;
            byte[] recoveredValue371 = new byte[recoveredValue368];
            byte[] recoveredValue372 = recoveredValue371;
            byte[] recoveredValue373 = new byte[recoveredValue368];
            byte[] recoveredValue374 = recoveredValue373;
            ((java.awt.image.IndexColorModel)(arg6)).getReds((byte[])(recoveredValue370));
            ((java.awt.image.IndexColorModel)(arg6)).getGreens((byte[])(recoveredValue372));
            ((java.awt.image.IndexColorModel)(arg6)).getBlues((byte[])(recoveredValue374));
            int recoveredValue375 = 0;
            int recoveredValue376 = (int)(arg0);
            int recoveredValue377 = (int)(recoveredValue1);
            int recoveredValue378 = (int)(recoveredValue375);
            int recoveredValue379 = (int)(0);
            looprecoveredValue380: while (true) {
               if (recoveredValue379 >= arg1) {
                  javax.imageio.stream.ImageOutputStream recoveredValue381 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                  byte[] recoveredValue382 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue383 = (arg1 * 3);
                  ((javax.imageio.stream.ImageOutputStream)(recoveredValue381)).write((byte[])(recoveredValue382), (int)(0), (int)(recoveredValue383));
                  int recoveredValue384 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue384 != 0) {
                     return;
                  } else {
                     int recoveredValue385 = 0;
                     int recoveredValue386 = (int)(recoveredValue385);
                     int recoveredValue387 = (int)(0);
                     looprecoveredValue388: while (true) {
                        if (recoveredValue387 >= arg4) {
                           return;
                        } else {
                           int recoveredValue389 = recoveredValue386 + (1);
                           javax.imageio.stream.ImageOutputStream recoveredValue390 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue390)).writeByte((int)(0));
                           int recoveredValue391 = (int)(recoveredValue389);
                           int recoveredValue392 = (int)(recoveredValue389);
                           recoveredValue386 = recoveredValue391;
                           recoveredValue387 = recoveredValue392;
                           continue looprecoveredValue388;
                        }
                     }
                  }
               } else {
                  int recoveredValue393 = arg3[recoveredValue376];
                  int recoveredValue394 = recoveredValue393;
                  byte[] recoveredValue395 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue396 = recoveredValue377 + (1);
                  byte recoveredValue397 = recoveredValue374[recoveredValue394];
                  recoveredValue395[recoveredValue377] = recoveredValue397;
                  byte[] recoveredValue398 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue399 = recoveredValue396 + (1);
                  byte recoveredValue400 = recoveredValue372[recoveredValue394];
                  recoveredValue398[recoveredValue396] = recoveredValue400;
                  byte[] recoveredValue401 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue402 = recoveredValue399 + (1);
                  byte recoveredValue403 = recoveredValue374[recoveredValue394];
                  int recoveredValue404 = recoveredValue376 + (1);
                  recoveredValue401[recoveredValue399] = recoveredValue403;
                  int recoveredValue405 = recoveredValue378 + (1);
                  int recoveredValue406 = (int)(recoveredValue404);
                  int recoveredValue407 = (int)(recoveredValue402);
                  int recoveredValue408 = (int)(recoveredValue405);
                  int recoveredValue409 = (int)(recoveredValue405);
                  recoveredValue376 = recoveredValue406;
                  recoveredValue377 = recoveredValue407;
                  recoveredValue378 = recoveredValue408;
                  recoveredValue379 = recoveredValue409;
                  continue looprecoveredValue380;
               }
            }
         } else {
            int recoveredValue410 = 0;
            int recoveredValue411 = (int)(arg0);
            int recoveredValue412 = (int)(recoveredValue1);
            int recoveredValue413 = (int)(recoveredValue410);
            int recoveredValue414 = (int)(0);
            looprecoveredValue415: while (true) {
               if (recoveredValue414 >= arg1) {
                  javax.imageio.stream.ImageOutputStream recoveredValue416 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                  byte[] recoveredValue417 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  ((javax.imageio.stream.ImageOutputStream)(recoveredValue416)).write((byte[])(recoveredValue417), (int)(0), (int)(arg1));
                  int recoveredValue418 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                  if (recoveredValue418 != 0) {
                     return;
                  } else {
                     int recoveredValue419 = 0;
                     int recoveredValue420 = (int)(recoveredValue419);
                     int recoveredValue421 = (int)(0);
                     looprecoveredValue422: while (true) {
                        if (recoveredValue421 >= arg4) {
                           return;
                        } else {
                           int recoveredValue423 = recoveredValue420 + (1);
                           javax.imageio.stream.ImageOutputStream recoveredValue424 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue424)).writeByte((int)(0));
                           int recoveredValue425 = (int)(recoveredValue423);
                           int recoveredValue426 = (int)(recoveredValue423);
                           recoveredValue420 = recoveredValue425;
                           recoveredValue421 = recoveredValue426;
                           continue looprecoveredValue422;
                        }
                     }
                  }
               } else {
                  byte[] recoveredValue427 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue428 = recoveredValue412 + (1);
                  int recoveredValue429 = (recoveredValue411 + 2);
                  int recoveredValue430 = arg3[recoveredValue429];
                  byte recoveredValue431 = (byte)(recoveredValue430);
                  recoveredValue427[recoveredValue412] = recoveredValue431;
                  byte[] recoveredValue432 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue433 = recoveredValue428 + (1);
                  int recoveredValue434 = (recoveredValue411 + 1);
                  int recoveredValue435 = arg3[recoveredValue434];
                  byte recoveredValue436 = (byte)(recoveredValue435);
                  recoveredValue432[recoveredValue428] = recoveredValue436;
                  byte[] recoveredValue437 = ((com.spire.presentation.packages.spronfa)(this)).spr_u00B6_;
                  int recoveredValue438 = recoveredValue433 + (1);
                  int recoveredValue439 = arg3[recoveredValue411];
                  byte recoveredValue440 = (byte)(recoveredValue439);
                  recoveredValue437[recoveredValue433] = recoveredValue440;
                  int recoveredValue441 = (recoveredValue411 + arg5);
                  int recoveredValue442 = recoveredValue441;
                  int recoveredValue443 = (recoveredValue413 + arg5);
                  int recoveredValue444 = recoveredValue443;
                  int recoveredValue445 = (int)(recoveredValue442);
                  int recoveredValue446 = (int)(recoveredValue438);
                  int recoveredValue447 = (int)(recoveredValue444);
                  int recoveredValue448 = (int)(recoveredValue443);
                  recoveredValue411 = recoveredValue445;
                  recoveredValue412 = recoveredValue446;
                  recoveredValue413 = recoveredValue447;
                  recoveredValue414 = recoveredValue448;
                  continue looprecoveredValue415;
               }
            }
         }
         }
         case 32: {
         int[] recoveredValue449 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
         if (recoveredValue449 != null) {
            if (arg5 != 3) {
               if (arg5 != 4) {
                  int recoveredValue450 = 0;
                  int recoveredValue451 = (int)(recoveredValue450);
                  int recoveredValue452 = (int)(0);
                  looprecoveredValue453: while (true) {
                     if (recoveredValue452 >= arg1) {
                        javax.imageio.stream.ImageOutputStream recoveredValue454 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        int[] recoveredValue455 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int[] recoveredValue456 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int recoveredValue457 = recoveredValue456.length;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue454)).writeInts((int[])(recoveredValue455), (int)(0), (int)(recoveredValue457));
                        int recoveredValue458 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                        if (recoveredValue458 != 0) {
                           return;
                        } else {
                           int recoveredValue459 = 0;
                           int recoveredValue460 = (int)(recoveredValue459);
                           int recoveredValue461 = (int)(0);
                           looprecoveredValue462: while (true) {
                              if (recoveredValue461 >= arg4) {
                                 return;
                              } else {
                                 int recoveredValue463 = recoveredValue460 + (1);
                                 javax.imageio.stream.ImageOutputStream recoveredValue464 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue464)).writeByte((int)(0));
                                 int recoveredValue465 = (int)(recoveredValue463);
                                 int recoveredValue466 = (int)(recoveredValue463);
                                 recoveredValue460 = recoveredValue465;
                                 recoveredValue461 = recoveredValue466;
                                 continue looprecoveredValue462;
                              }
                           }
                        }
                     } else {
                        if (arg6 == null) {
                           int[] recoveredValue467 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                           int recoveredValue468 = arg3[recoveredValue451];
                           int recoveredValue469 = (recoveredValue468 << 16);
                           int recoveredValue470 = arg3[recoveredValue451];
                           int recoveredValue471 = (recoveredValue470 << 8);
                           int recoveredValue472 = (recoveredValue469 | recoveredValue471);
                           int recoveredValue473 = arg3[recoveredValue451];
                           int recoveredValue474 = (recoveredValue472 | recoveredValue473);
                           recoveredValue467[recoveredValue451] = recoveredValue474;
                           int recoveredValue475 = recoveredValue451 + (1);
                           int recoveredValue476 = (int)(recoveredValue475);
                           int recoveredValue477 = (int)(recoveredValue475);
                           recoveredValue451 = recoveredValue476;
                           recoveredValue452 = recoveredValue477;
                           continue looprecoveredValue453;
                        } else {
                           int[] recoveredValue478 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                           int recoveredValue479 = arg3[recoveredValue451];
                           int recoveredValue480 = ((java.awt.image.IndexColorModel)(arg6)).getRGB((int)(recoveredValue479));
                           recoveredValue478[recoveredValue451] = recoveredValue480;
                           int recoveredValue481 = recoveredValue451 + (1);
                           int recoveredValue482 = (int)(recoveredValue481);
                           int recoveredValue483 = (int)(recoveredValue481);
                           recoveredValue451 = recoveredValue482;
                           recoveredValue452 = recoveredValue483;
                           continue looprecoveredValue453;
                        }
                     }
                  }
               } else {
                  int recoveredValue484 = 0;
                  int recoveredValue485 = 0;
                  int recoveredValue486 = (int)(recoveredValue484);
                  int recoveredValue487 = (int)(recoveredValue485);
                  int recoveredValue488 = (int)(recoveredValue484);
                  looprecoveredValue489: while (true) {
                     if (recoveredValue488 >= arg1) {
                        javax.imageio.stream.ImageOutputStream recoveredValue490 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        int[] recoveredValue491 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int[] recoveredValue492 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int recoveredValue493 = recoveredValue492.length;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue490)).writeInts((int[])(recoveredValue491), (int)(0), (int)(recoveredValue493));
                        int recoveredValue494 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                        if (recoveredValue494 != 0) {
                           return;
                        } else {
                           int recoveredValue495 = 0;
                           int recoveredValue496 = (int)(recoveredValue495);
                           int recoveredValue497 = (int)(0);
                           looprecoveredValue498: while (true) {
                              if (recoveredValue497 >= arg4) {
                                 return;
                              } else {
                                 int recoveredValue499 = recoveredValue496 + (1);
                                 javax.imageio.stream.ImageOutputStream recoveredValue500 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue500)).writeByte((int)(0));
                                 int recoveredValue501 = (int)(recoveredValue499);
                                 int recoveredValue502 = (int)(recoveredValue499);
                                 recoveredValue496 = recoveredValue501;
                                 recoveredValue497 = recoveredValue502;
                                 continue looprecoveredValue498;
                              }
                           }
                        }
                     } else {
                        int[] recoveredValue503 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        recoveredValue503[recoveredValue487] = 0;
                        int recoveredValue504 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                        if (recoveredValue504 != 0) {
                           int recoveredValue505 = 0;
                           int recoveredValue506 = (int)(recoveredValue486);
                           int recoveredValue507 = (int)(recoveredValue505);
                           int recoveredValue508 = (int)(0);
                           looprecoveredValue509: while (true) {
                              if (recoveredValue508 >= arg5) {
                                 int recoveredValue510 = recoveredValue487 + (1);
                                 int recoveredValue511 = (int)(recoveredValue506);
                                 int recoveredValue512 = (int)(recoveredValue510);
                                 int recoveredValue513 = (int)(recoveredValue506);
                                 recoveredValue486 = recoveredValue511;
                                 recoveredValue487 = recoveredValue512;
                                 recoveredValue488 = recoveredValue513;
                                 continue looprecoveredValue489;
                              } else {
                                 int[] recoveredValue514 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                                 int recoveredValue515 = recoveredValue514[recoveredValue487];
                                 int recoveredValue516 = arg3[recoveredValue506];
                                 int[] recoveredValue517 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2018_;
                                 int recoveredValue518 = recoveredValue517[recoveredValue507];
                                 int recoveredValue519 = (recoveredValue516 << recoveredValue518);
                                 int[] recoveredValue520 = ((com.spire.presentation.packages.spronfa)(this)).spr_u203C_;
                                 int recoveredValue521 = recoveredValue520[recoveredValue507];
                                 int recoveredValue522 = (recoveredValue519 & recoveredValue521);
                                 int recoveredValue523 = (recoveredValue515 | recoveredValue522);
                                 int recoveredValue524 = recoveredValue507 + (1);
                                 recoveredValue514[recoveredValue487] = recoveredValue523;
                                 int recoveredValue525 = recoveredValue506 + (1);
                                 int recoveredValue526 = (int)(recoveredValue525);
                                 int recoveredValue527 = (int)(recoveredValue524);
                                 int recoveredValue528 = (int)(recoveredValue524);
                                 recoveredValue506 = recoveredValue526;
                                 recoveredValue507 = recoveredValue527;
                                 recoveredValue508 = recoveredValue528;
                                 continue looprecoveredValue509;
                              }
                           }
                        } else {
                           int[] recoveredValue529 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                           int recoveredValue530 = (recoveredValue486 + 3);
                           int recoveredValue531 = arg3[recoveredValue530];
                           int recoveredValue532 = (255 & recoveredValue531);
                           int recoveredValue533 = (recoveredValue532 << 24);
                           int recoveredValue534 = (recoveredValue486 + 2);
                           int recoveredValue535 = arg3[recoveredValue534];
                           int recoveredValue536 = (255 & recoveredValue535);
                           int recoveredValue537 = (recoveredValue536 << 0);
                           int recoveredValue538 = (recoveredValue533 | recoveredValue537);
                           int recoveredValue539 = (recoveredValue486 + 1);
                           int recoveredValue540 = arg3[recoveredValue539];
                           int recoveredValue541 = (255 & recoveredValue540);
                           int recoveredValue542 = (recoveredValue541 << 8);
                           int recoveredValue543 = (recoveredValue538 | recoveredValue542);
                           int recoveredValue544 = (recoveredValue486 + 0);
                           int recoveredValue545 = arg3[recoveredValue544];
                           int recoveredValue546 = (255 & recoveredValue545);
                           int recoveredValue547 = (recoveredValue546 << 16);
                           int recoveredValue548 = (recoveredValue543 | recoveredValue547);
                           int recoveredValue549 = recoveredValue486 + (4);
                           recoveredValue529[recoveredValue487] = recoveredValue548;
                           int recoveredValue550 = recoveredValue487 + (1);
                           int recoveredValue551 = (int)(recoveredValue549);
                           int recoveredValue552 = (int)(recoveredValue550);
                           int recoveredValue553 = (int)(recoveredValue549);
                           recoveredValue486 = recoveredValue551;
                           recoveredValue487 = recoveredValue552;
                           recoveredValue488 = recoveredValue553;
                           continue looprecoveredValue489;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue554 = 0;
               int recoveredValue555 = 0;
               int recoveredValue556 = (int)(recoveredValue554);
               int recoveredValue557 = (int)(recoveredValue555);
               int recoveredValue558 = (int)(recoveredValue554);
               looprecoveredValue559: while (true) {
                  if (recoveredValue558 >= arg1) {
                     javax.imageio.stream.ImageOutputStream recoveredValue560 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     int[] recoveredValue561 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                     int[] recoveredValue562 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                     int recoveredValue563 = recoveredValue562.length;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue560)).writeInts((int[])(recoveredValue561), (int)(0), (int)(recoveredValue563));
                     int recoveredValue564 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                     if (recoveredValue564 != 0) {
                        return;
                     } else {
                        int recoveredValue565 = 0;
                        int recoveredValue566 = (int)(recoveredValue565);
                        int recoveredValue567 = (int)(0);
                        looprecoveredValue568: while (true) {
                           if (recoveredValue567 >= arg4) {
                              return;
                           } else {
                              int recoveredValue569 = recoveredValue566 + (1);
                              javax.imageio.stream.ImageOutputStream recoveredValue570 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue570)).writeByte((int)(0));
                              int recoveredValue571 = (int)(recoveredValue569);
                              int recoveredValue572 = (int)(recoveredValue569);
                              recoveredValue566 = recoveredValue571;
                              recoveredValue567 = recoveredValue572;
                              continue looprecoveredValue568;
                           }
                        }
                     }
                  } else {
                     int[] recoveredValue573 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                     recoveredValue573[recoveredValue557] = 0;
                     int recoveredValue574 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                     if (recoveredValue574 != 0) {
                        int recoveredValue575 = 0;
                        int recoveredValue576 = (int)(recoveredValue556);
                        int recoveredValue577 = (int)(recoveredValue575);
                        int recoveredValue578 = (int)(0);
                        looprecoveredValue579: while (true) {
                           if (recoveredValue578 >= arg5) {
                              int recoveredValue580 = recoveredValue557 + (1);
                              int recoveredValue581 = (int)(recoveredValue576);
                              int recoveredValue582 = (int)(recoveredValue580);
                              int recoveredValue583 = (int)(recoveredValue576);
                              recoveredValue556 = recoveredValue581;
                              recoveredValue557 = recoveredValue582;
                              recoveredValue558 = recoveredValue583;
                              continue looprecoveredValue559;
                           } else {
                              int[] recoveredValue584 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                              int recoveredValue585 = recoveredValue584[recoveredValue557];
                              int recoveredValue586 = arg3[recoveredValue576];
                              int[] recoveredValue587 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2018_;
                              int recoveredValue588 = recoveredValue587[recoveredValue577];
                              int recoveredValue589 = (recoveredValue586 << recoveredValue588);
                              int[] recoveredValue590 = ((com.spire.presentation.packages.spronfa)(this)).spr_u203C_;
                              int recoveredValue591 = recoveredValue590[recoveredValue577];
                              int recoveredValue592 = (recoveredValue589 & recoveredValue591);
                              int recoveredValue593 = (recoveredValue585 | recoveredValue592);
                              int recoveredValue594 = recoveredValue577 + (1);
                              recoveredValue584[recoveredValue557] = recoveredValue593;
                              int recoveredValue595 = recoveredValue576 + (1);
                              int recoveredValue596 = (int)(recoveredValue595);
                              int recoveredValue597 = (int)(recoveredValue594);
                              int recoveredValue598 = (int)(recoveredValue594);
                              recoveredValue576 = recoveredValue596;
                              recoveredValue577 = recoveredValue597;
                              recoveredValue578 = recoveredValue598;
                              continue looprecoveredValue579;
                           }
                        }
                     } else {
                        int[] recoveredValue599 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int recoveredValue600 = (recoveredValue556 + 2);
                        int recoveredValue601 = arg3[recoveredValue600];
                        int recoveredValue602 = (255 & recoveredValue601);
                        int recoveredValue603 = (recoveredValue602 << 16);
                        int recoveredValue604 = (recoveredValue556 + 1);
                        int recoveredValue605 = arg3[recoveredValue604];
                        int recoveredValue606 = (255 & recoveredValue605);
                        int recoveredValue607 = (recoveredValue606 << 8);
                        int recoveredValue608 = (recoveredValue603 | recoveredValue607);
                        int recoveredValue609 = arg3[recoveredValue556];
                        int recoveredValue610 = (255 & recoveredValue609);
                        int recoveredValue611 = (recoveredValue608 | recoveredValue610);
                        int recoveredValue612 = recoveredValue556 + (3);
                        recoveredValue599[recoveredValue557] = recoveredValue611;
                        int recoveredValue613 = recoveredValue557 + (1);
                        int recoveredValue614 = (int)(recoveredValue612);
                        int recoveredValue615 = (int)(recoveredValue613);
                        int recoveredValue616 = (int)(recoveredValue612);
                        recoveredValue556 = recoveredValue614;
                        recoveredValue557 = recoveredValue615;
                        recoveredValue558 = recoveredValue616;
                        continue looprecoveredValue559;
                     }
                  }
               }
            }
         } else {
            int recoveredValue617 = (arg1 / arg5);
            int[] recoveredValue618 = new int[recoveredValue617];
            ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_ = recoveredValue618;
            if (arg5 != 3) {
               if (arg5 != 4) {
                  int recoveredValue619 = 0;
                  int recoveredValue620 = (int)(recoveredValue619);
                  int recoveredValue621 = (int)(0);
                  looprecoveredValue622: while (true) {
                     if (recoveredValue621 >= arg1) {
                        javax.imageio.stream.ImageOutputStream recoveredValue623 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        int[] recoveredValue624 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int[] recoveredValue625 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int recoveredValue626 = recoveredValue625.length;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue623)).writeInts((int[])(recoveredValue624), (int)(0), (int)(recoveredValue626));
                        int recoveredValue627 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                        if (recoveredValue627 != 0) {
                           return;
                        } else {
                           int recoveredValue628 = 0;
                           int recoveredValue629 = (int)(recoveredValue628);
                           int recoveredValue630 = (int)(0);
                           looprecoveredValue631: while (true) {
                              if (recoveredValue630 >= arg4) {
                                 return;
                              } else {
                                 int recoveredValue632 = recoveredValue629 + (1);
                                 javax.imageio.stream.ImageOutputStream recoveredValue633 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue633)).writeByte((int)(0));
                                 int recoveredValue634 = (int)(recoveredValue632);
                                 int recoveredValue635 = (int)(recoveredValue632);
                                 recoveredValue629 = recoveredValue634;
                                 recoveredValue630 = recoveredValue635;
                                 continue looprecoveredValue631;
                              }
                           }
                        }
                     } else {
                        if (arg6 == null) {
                           int[] recoveredValue636 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                           int recoveredValue637 = arg3[recoveredValue620];
                           int recoveredValue638 = (recoveredValue637 << 16);
                           int recoveredValue639 = arg3[recoveredValue620];
                           int recoveredValue640 = (recoveredValue639 << 8);
                           int recoveredValue641 = (recoveredValue638 | recoveredValue640);
                           int recoveredValue642 = arg3[recoveredValue620];
                           int recoveredValue643 = (recoveredValue641 | recoveredValue642);
                           recoveredValue636[recoveredValue620] = recoveredValue643;
                           int recoveredValue644 = recoveredValue620 + (1);
                           int recoveredValue645 = (int)(recoveredValue644);
                           int recoveredValue646 = (int)(recoveredValue644);
                           recoveredValue620 = recoveredValue645;
                           recoveredValue621 = recoveredValue646;
                           continue looprecoveredValue622;
                        } else {
                           int[] recoveredValue647 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                           int recoveredValue648 = arg3[recoveredValue620];
                           int recoveredValue649 = ((java.awt.image.IndexColorModel)(arg6)).getRGB((int)(recoveredValue648));
                           recoveredValue647[recoveredValue620] = recoveredValue649;
                           int recoveredValue650 = recoveredValue620 + (1);
                           int recoveredValue651 = (int)(recoveredValue650);
                           int recoveredValue652 = (int)(recoveredValue650);
                           recoveredValue620 = recoveredValue651;
                           recoveredValue621 = recoveredValue652;
                           continue looprecoveredValue622;
                        }
                     }
                  }
               } else {
                  int recoveredValue653 = 0;
                  int recoveredValue654 = 0;
                  int recoveredValue655 = (int)(recoveredValue653);
                  int recoveredValue656 = (int)(recoveredValue654);
                  int recoveredValue657 = (int)(recoveredValue653);
                  looprecoveredValue658: while (true) {
                     if (recoveredValue657 >= arg1) {
                        javax.imageio.stream.ImageOutputStream recoveredValue659 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        int[] recoveredValue660 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int[] recoveredValue661 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int recoveredValue662 = recoveredValue661.length;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue659)).writeInts((int[])(recoveredValue660), (int)(0), (int)(recoveredValue662));
                        int recoveredValue663 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                        if (recoveredValue663 != 0) {
                           return;
                        } else {
                           int recoveredValue664 = 0;
                           int recoveredValue665 = (int)(recoveredValue664);
                           int recoveredValue666 = (int)(0);
                           looprecoveredValue667: while (true) {
                              if (recoveredValue666 >= arg4) {
                                 return;
                              } else {
                                 int recoveredValue668 = recoveredValue665 + (1);
                                 javax.imageio.stream.ImageOutputStream recoveredValue669 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue669)).writeByte((int)(0));
                                 int recoveredValue670 = (int)(recoveredValue668);
                                 int recoveredValue671 = (int)(recoveredValue668);
                                 recoveredValue665 = recoveredValue670;
                                 recoveredValue666 = recoveredValue671;
                                 continue looprecoveredValue667;
                              }
                           }
                        }
                     } else {
                        int[] recoveredValue672 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        recoveredValue672[recoveredValue656] = 0;
                        int recoveredValue673 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                        if (recoveredValue673 != 0) {
                           int recoveredValue674 = 0;
                           int recoveredValue675 = (int)(recoveredValue655);
                           int recoveredValue676 = (int)(recoveredValue674);
                           int recoveredValue677 = (int)(0);
                           looprecoveredValue678: while (true) {
                              if (recoveredValue677 >= arg5) {
                                 int recoveredValue679 = recoveredValue656 + (1);
                                 int recoveredValue680 = (int)(recoveredValue675);
                                 int recoveredValue681 = (int)(recoveredValue679);
                                 int recoveredValue682 = (int)(recoveredValue675);
                                 recoveredValue655 = recoveredValue680;
                                 recoveredValue656 = recoveredValue681;
                                 recoveredValue657 = recoveredValue682;
                                 continue looprecoveredValue658;
                              } else {
                                 int[] recoveredValue683 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                                 int recoveredValue684 = recoveredValue683[recoveredValue656];
                                 int recoveredValue685 = arg3[recoveredValue675];
                                 int[] recoveredValue686 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2018_;
                                 int recoveredValue687 = recoveredValue686[recoveredValue676];
                                 int recoveredValue688 = (recoveredValue685 << recoveredValue687);
                                 int[] recoveredValue689 = ((com.spire.presentation.packages.spronfa)(this)).spr_u203C_;
                                 int recoveredValue690 = recoveredValue689[recoveredValue676];
                                 int recoveredValue691 = (recoveredValue688 & recoveredValue690);
                                 int recoveredValue692 = (recoveredValue684 | recoveredValue691);
                                 int recoveredValue693 = recoveredValue676 + (1);
                                 recoveredValue683[recoveredValue656] = recoveredValue692;
                                 int recoveredValue694 = recoveredValue675 + (1);
                                 int recoveredValue695 = (int)(recoveredValue694);
                                 int recoveredValue696 = (int)(recoveredValue693);
                                 int recoveredValue697 = (int)(recoveredValue693);
                                 recoveredValue675 = recoveredValue695;
                                 recoveredValue676 = recoveredValue696;
                                 recoveredValue677 = recoveredValue697;
                                 continue looprecoveredValue678;
                              }
                           }
                        } else {
                           int[] recoveredValue698 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                           int recoveredValue699 = (recoveredValue655 + 3);
                           int recoveredValue700 = arg3[recoveredValue699];
                           int recoveredValue701 = (255 & recoveredValue700);
                           int recoveredValue702 = (recoveredValue701 << 24);
                           int recoveredValue703 = (recoveredValue655 + 2);
                           int recoveredValue704 = arg3[recoveredValue703];
                           int recoveredValue705 = (255 & recoveredValue704);
                           int recoveredValue706 = (recoveredValue705 << 0);
                           int recoveredValue707 = (recoveredValue702 | recoveredValue706);
                           int recoveredValue708 = (recoveredValue655 + 1);
                           int recoveredValue709 = arg3[recoveredValue708];
                           int recoveredValue710 = (255 & recoveredValue709);
                           int recoveredValue711 = (recoveredValue710 << 8);
                           int recoveredValue712 = (recoveredValue707 | recoveredValue711);
                           int recoveredValue713 = (recoveredValue655 + 0);
                           int recoveredValue714 = arg3[recoveredValue713];
                           int recoveredValue715 = (255 & recoveredValue714);
                           int recoveredValue716 = (recoveredValue715 << 16);
                           int recoveredValue717 = (recoveredValue712 | recoveredValue716);
                           int recoveredValue718 = recoveredValue655 + (4);
                           recoveredValue698[recoveredValue656] = recoveredValue717;
                           int recoveredValue719 = recoveredValue656 + (1);
                           int recoveredValue720 = (int)(recoveredValue718);
                           int recoveredValue721 = (int)(recoveredValue719);
                           int recoveredValue722 = (int)(recoveredValue718);
                           recoveredValue655 = recoveredValue720;
                           recoveredValue656 = recoveredValue721;
                           recoveredValue657 = recoveredValue722;
                           continue looprecoveredValue658;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue723 = 0;
               int recoveredValue724 = 0;
               int recoveredValue725 = (int)(recoveredValue723);
               int recoveredValue726 = (int)(recoveredValue724);
               int recoveredValue727 = (int)(recoveredValue723);
               looprecoveredValue728: while (true) {
                  if (recoveredValue727 >= arg1) {
                     javax.imageio.stream.ImageOutputStream recoveredValue729 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     int[] recoveredValue730 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                     int[] recoveredValue731 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                     int recoveredValue732 = recoveredValue731.length;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue729)).writeInts((int[])(recoveredValue730), (int)(0), (int)(recoveredValue732));
                     int recoveredValue733 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                     if (recoveredValue733 != 0) {
                        return;
                     } else {
                        int recoveredValue734 = 0;
                        int recoveredValue735 = (int)(recoveredValue734);
                        int recoveredValue736 = (int)(0);
                        looprecoveredValue737: while (true) {
                           if (recoveredValue736 >= arg4) {
                              return;
                           } else {
                              int recoveredValue738 = recoveredValue735 + (1);
                              javax.imageio.stream.ImageOutputStream recoveredValue739 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue739)).writeByte((int)(0));
                              int recoveredValue740 = (int)(recoveredValue738);
                              int recoveredValue741 = (int)(recoveredValue738);
                              recoveredValue735 = recoveredValue740;
                              recoveredValue736 = recoveredValue741;
                              continue looprecoveredValue737;
                           }
                        }
                     }
                  } else {
                     int[] recoveredValue742 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                     recoveredValue742[recoveredValue726] = 0;
                     int recoveredValue743 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
                     if (recoveredValue743 != 0) {
                        int recoveredValue744 = 0;
                        int recoveredValue745 = (int)(recoveredValue725);
                        int recoveredValue746 = (int)(recoveredValue744);
                        int recoveredValue747 = (int)(0);
                        looprecoveredValue748: while (true) {
                           if (recoveredValue747 >= arg5) {
                              int recoveredValue749 = recoveredValue726 + (1);
                              int recoveredValue750 = (int)(recoveredValue745);
                              int recoveredValue751 = (int)(recoveredValue749);
                              int recoveredValue752 = (int)(recoveredValue745);
                              recoveredValue725 = recoveredValue750;
                              recoveredValue726 = recoveredValue751;
                              recoveredValue727 = recoveredValue752;
                              continue looprecoveredValue728;
                           } else {
                              int[] recoveredValue753 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                              int recoveredValue754 = recoveredValue753[recoveredValue726];
                              int recoveredValue755 = arg3[recoveredValue745];
                              int[] recoveredValue756 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2018_;
                              int recoveredValue757 = recoveredValue756[recoveredValue746];
                              int recoveredValue758 = (recoveredValue755 << recoveredValue757);
                              int[] recoveredValue759 = ((com.spire.presentation.packages.spronfa)(this)).spr_u203C_;
                              int recoveredValue760 = recoveredValue759[recoveredValue746];
                              int recoveredValue761 = (recoveredValue758 & recoveredValue760);
                              int recoveredValue762 = (recoveredValue754 | recoveredValue761);
                              int recoveredValue763 = recoveredValue746 + (1);
                              recoveredValue753[recoveredValue726] = recoveredValue762;
                              int recoveredValue764 = recoveredValue745 + (1);
                              int recoveredValue765 = (int)(recoveredValue764);
                              int recoveredValue766 = (int)(recoveredValue763);
                              int recoveredValue767 = (int)(recoveredValue763);
                              recoveredValue745 = recoveredValue765;
                              recoveredValue746 = recoveredValue766;
                              recoveredValue747 = recoveredValue767;
                              continue looprecoveredValue748;
                           }
                        }
                     } else {
                        int[] recoveredValue768 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2020_;
                        int recoveredValue769 = (recoveredValue725 + 2);
                        int recoveredValue770 = arg3[recoveredValue769];
                        int recoveredValue771 = (255 & recoveredValue770);
                        int recoveredValue772 = (recoveredValue771 << 16);
                        int recoveredValue773 = (recoveredValue725 + 1);
                        int recoveredValue774 = arg3[recoveredValue773];
                        int recoveredValue775 = (255 & recoveredValue774);
                        int recoveredValue776 = (recoveredValue775 << 8);
                        int recoveredValue777 = (recoveredValue772 | recoveredValue776);
                        int recoveredValue778 = arg3[recoveredValue725];
                        int recoveredValue779 = (255 & recoveredValue778);
                        int recoveredValue780 = (recoveredValue777 | recoveredValue779);
                        int recoveredValue781 = recoveredValue725 + (3);
                        recoveredValue768[recoveredValue726] = recoveredValue780;
                        int recoveredValue782 = recoveredValue726 + (1);
                        int recoveredValue783 = (int)(recoveredValue781);
                        int recoveredValue784 = (int)(recoveredValue782);
                        int recoveredValue785 = (int)(recoveredValue781);
                        recoveredValue725 = recoveredValue783;
                        recoveredValue726 = recoveredValue784;
                        recoveredValue727 = recoveredValue785;
                        continue looprecoveredValue728;
                     }
                  }
               }
            }
         }
         }
         default: {
         int recoveredValue786 = ((com.spire.presentation.packages.spronfa)(this)).spr_u201D_;
         if (recoveredValue786 != 0) {
            return;
         } else {
            int recoveredValue787 = 0;
            int recoveredValue788 = (int)(recoveredValue787);
            int recoveredValue789 = (int)(0);
            looprecoveredValue790: while (true) {
               if (recoveredValue789 >= arg4) {
                  return;
               } else {
                  int recoveredValue791 = recoveredValue788 + (1);
                  javax.imageio.stream.ImageOutputStream recoveredValue792 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                  ((javax.imageio.stream.ImageOutputStream)(recoveredValue792)).writeByte((int)(0));
                  int recoveredValue793 = (int)(recoveredValue791);
                  int recoveredValue794 = (int)(recoveredValue791);
                  recoveredValue788 = recoveredValue793;
                  recoveredValue789 = recoveredValue794;
                  continue looprecoveredValue790;
               }
            }
         }
         }
      }
   }

   private static java.awt.image.ColorModel spr_uFEFF__u2014__u2021__uFEFF__u2014_(java.awt.color.ColorSpace arg0, java.awt.image.SampleModel arg1) {
      java.lang.Object recoveredValue0 = null;
      if (!(arg1 != null)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(("\\JB[CNbDKNC\u000b\u0012\u0016\u000fEZGC"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = ((java.awt.image.SampleModel)(arg1)).getNumBands();
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 < 1) {
         return (java.awt.image.ColorModel)(null);
      } else {
         if (!(recoveredValue6 <= 4)) {
            return (java.awt.image.ColorModel)(null);
         }
         int recoveredValue7 = ((java.awt.image.SampleModel)(arg1)).getDataType();
         int recoveredValue8 = recoveredValue7;
         boolean recoveredValue9 = ((java.lang.Object)(arg1) instanceof java.awt.image.ComponentSampleModel);
         if ((recoveredValue9 ? 1 : 0) == 0) {
            boolean recoveredValue10 = ((java.lang.Object)(arg1) instanceof java.awt.image.SinglePixelPackedSampleModel);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               boolean recoveredValue11 = ((java.lang.Object)(arg1) instanceof java.awt.image.MultiPixelPackedSampleModel);
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  return (java.awt.image.ColorModel)((java.awt.image.ColorModel)(recoveredValue0));
               } else {
                  java.awt.image.MultiPixelPackedSampleModel recoveredValue12 = (java.awt.image.MultiPixelPackedSampleModel)((java.lang.Object)(arg1));
                  int recoveredValue13 = ((java.awt.image.MultiPixelPackedSampleModel)(recoveredValue12)).getPixelBitStride();
                  int recoveredValue14 = recoveredValue13;
                  int recoveredValue15 = (1 << recoveredValue14);
                  int recoveredValue16 = recoveredValue15;
                  byte[] recoveredValue17 = new byte[recoveredValue15];
                  byte[] recoveredValue18 = recoveredValue17;
                  int recoveredValue19 = 0;
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(0);
                  looprecoveredValue22: while (true) {
                     if (recoveredValue21 >= recoveredValue16) {
                        java.awt.image.IndexColorModel recoveredValue24 = new java.awt.image.IndexColorModel((int)(recoveredValue14), (int)(recoveredValue16), (byte[])(recoveredValue18), (byte[])(recoveredValue18), (byte[])(recoveredValue18));
                        java.awt.image.IndexColorModel recoveredValue25 = recoveredValue24;
                        return (java.awt.image.ColorModel)(recoveredValue25);
                     } else {
                        int recoveredValue26 = (255 * recoveredValue20);
                        int recoveredValue27 = (recoveredValue16 - 1);
                        int recoveredValue28 = (recoveredValue26 / recoveredValue27);
                        byte recoveredValue29 = (byte)(recoveredValue28);
                        int recoveredValue30 = recoveredValue20 + (1);
                        recoveredValue18[recoveredValue20] = recoveredValue29;
                        int recoveredValue31 = (int)(recoveredValue30);
                        int recoveredValue32 = (int)(recoveredValue30);
                        recoveredValue20 = recoveredValue31;
                        recoveredValue21 = recoveredValue32;
                        continue looprecoveredValue22;
                     }
                  }
               }
            } else {
               java.awt.image.SinglePixelPackedSampleModel recoveredValue33 = (java.awt.image.SinglePixelPackedSampleModel)((java.lang.Object)(arg1));
               java.awt.image.SinglePixelPackedSampleModel recoveredValue34 = recoveredValue33;
               int[] recoveredValue35 = ((java.awt.image.SinglePixelPackedSampleModel)(recoveredValue33)).getBitMasks();
               int[] recoveredValue36 = recoveredValue35;
               int recoveredValue37 = 0;
               int recoveredValue38 = 0;
               int recoveredValue39 = 0;
               int recoveredValue40 = 0;
               int recoveredValue41 = recoveredValue36.length;
               int recoveredValue42 = recoveredValue41;
               int recoveredValue65;
               int recoveredValue66;
               int recoveredValue67;
               int recoveredValue68;
               joinrecoveredValue43: {
         if (recoveredValue41 > 2) {
                  int recoveredValue44 = recoveredValue36[0];
                  int recoveredValue45 = recoveredValue44;
                  int recoveredValue46 = recoveredValue36[1];
                  int recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = recoveredValue36[2];
                  int recoveredValue49 = recoveredValue48;
                  int recoveredValue55;
                  joinrecoveredValue50: {
            if (recoveredValue42 != 4) {
                     recoveredValue55 = (int)(recoveredValue40);
                     break joinrecoveredValue50;
                  } else {
                     int recoveredValue52 = recoveredValue36[3];
                     int recoveredValue53 = recoveredValue52;
                     recoveredValue55 = (int)(recoveredValue53);
                     break joinrecoveredValue50;
                  }
                  }
                  recoveredValue65 = (int)(recoveredValue45);
         recoveredValue66 = (int)(recoveredValue47);
         recoveredValue67 = (int)(recoveredValue49);
         recoveredValue68 = (int)(recoveredValue55);
                  break joinrecoveredValue43;
               } else {
                  int recoveredValue57 = recoveredValue36[0];
                  int recoveredValue58 = recoveredValue57;
                  int recoveredValue59 = recoveredValue57;
                  int recoveredValue60 = recoveredValue57;
                  if (recoveredValue42 != 2) {
                     recoveredValue65 = (int)(recoveredValue60);
         recoveredValue66 = (int)(recoveredValue59);
         recoveredValue67 = (int)(recoveredValue58);
         recoveredValue68 = (int)(recoveredValue40);
                     break joinrecoveredValue43;
                  } else {
                     int recoveredValue62 = recoveredValue36[1];
                     int recoveredValue63 = recoveredValue62;
                     recoveredValue65 = (int)(recoveredValue60);
         recoveredValue66 = (int)(recoveredValue59);
         recoveredValue67 = (int)(recoveredValue58);
         recoveredValue68 = (int)(recoveredValue63);
                     break joinrecoveredValue43;
                  }
               }
               }
               int[] recoveredValue69 = ((java.awt.image.SinglePixelPackedSampleModel)(recoveredValue34)).getSampleSize();
               int[] recoveredValue70 = recoveredValue69;
               int recoveredValue71 = 0;
               int recoveredValue72 = 0;
               int recoveredValue73 = (int)(recoveredValue71);
               int recoveredValue74 = (int)(recoveredValue72);
               int recoveredValue75 = (int)(0);
               looprecoveredValue76: while (true) {
                  int recoveredValue77 = recoveredValue70.length;
                  if (recoveredValue75 >= recoveredValue77) {
                     java.awt.color.ColorSpace recoveredValue83;
                     joinrecoveredValue78: {
               if (arg0 != null) {
                        recoveredValue83 = (java.awt.color.ColorSpace)(arg0);
                        break joinrecoveredValue78;
                     } else {
                        java.awt.color.ColorSpace recoveredValue80 = java.awt.color.ColorSpace.getInstance((int)(1000));
                        java.awt.color.ColorSpace recoveredValue81 = recoveredValue80;
                        recoveredValue83 = (java.awt.color.ColorSpace)(recoveredValue81);
                        break joinrecoveredValue78;
                     }
                     }
                     java.awt.image.DirectColorModel recoveredValue86 = new java.awt.image.DirectColorModel((java.awt.color.ColorSpace)(recoveredValue83), (int)(recoveredValue73), (int)(recoveredValue65), (int)(recoveredValue66), (int)(recoveredValue67), (int)(recoveredValue68), (boolean)(((0 & 1) != 0)), (int)((((java.awt.image.SampleModel)(arg1)).getDataType())));
                     java.awt.image.DirectColorModel recoveredValue87 = recoveredValue86;
                     return (java.awt.image.ColorModel)(recoveredValue86);
                  } else {
                     int recoveredValue88 = recoveredValue74 + (1);
                     int recoveredValue89 = recoveredValue70[recoveredValue74];
                     int recoveredValue90 = (recoveredValue73 + recoveredValue89);
                     int recoveredValue91 = recoveredValue90;
                     int recoveredValue92 = (int)(recoveredValue91);
                     int recoveredValue93 = (int)(recoveredValue88);
                     int recoveredValue94 = (int)(recoveredValue88);
                     recoveredValue73 = recoveredValue92;
                     recoveredValue74 = recoveredValue93;
                     recoveredValue75 = recoveredValue94;
                     continue looprecoveredValue76;
                  }
               }
            }
         } else {
            if (recoveredValue8 < 0) {
               return (java.awt.image.ColorModel)(null);
            } else {
               if (!(recoveredValue8 <= 5)) {
                  return (java.awt.image.ColorModel)(null);
               }
               java.awt.color.ColorSpace recoveredValue105;
               joinrecoveredValue95: {
         if (arg0 != null) {
                  recoveredValue105 = (java.awt.color.ColorSpace)(arg0);
                  break joinrecoveredValue95;
               } else {
                  java.awt.color.ColorSpace recoveredValue102;
                  joinrecoveredValue97: {
            if (recoveredValue6 > 2) {
                     java.awt.color.ColorSpace recoveredValue98 = java.awt.color.ColorSpace.getInstance((int)(1000));
                     recoveredValue102 = (java.awt.color.ColorSpace)(recoveredValue98);
                     break joinrecoveredValue97;
                  } else {
                     java.awt.color.ColorSpace recoveredValue100 = java.awt.color.ColorSpace.getInstance((int)(1003));
                     recoveredValue102 = (java.awt.color.ColorSpace)(recoveredValue100);
                     break joinrecoveredValue97;
                  }
                  }
                  java.awt.color.ColorSpace recoveredValue103 = recoveredValue102;
                  recoveredValue105 = (java.awt.color.ColorSpace)(recoveredValue103);
                  break joinrecoveredValue95;
               }
               }
               int recoveredValue110;
               joinrecoveredValue106: {
         if (recoveredValue6 == 2) {
                  recoveredValue110 = (int)(1);
                  break joinrecoveredValue106;
               } else {
                  if (recoveredValue6 != 4) {
                     recoveredValue110 = (int)(0);
                     break joinrecoveredValue106;
                  } else {
                     recoveredValue110 = (int)(1);
                     break joinrecoveredValue106;
                  }
               }
               }
               int recoveredValue111 = recoveredValue110;
               int recoveredValue115;
               joinrecoveredValue112: {
         if (recoveredValue111 == 0) {
                  recoveredValue115 = (int)(1);
                  break joinrecoveredValue112;
               } else {
                  recoveredValue115 = (int)(3);
                  break joinrecoveredValue112;
               }
               }
               int recoveredValue116 = recoveredValue115;
               int recoveredValue117 = 0;
               int recoveredValue118 = java.awt.image.DataBuffer.getDataTypeSize((int)(recoveredValue8));
               int recoveredValue119 = recoveredValue118;
               int[] recoveredValue120 = new int[recoveredValue6];
               int[] recoveredValue121 = recoveredValue120;
               int recoveredValue122 = 0;
               int recoveredValue123 = (int)(recoveredValue122);
               int recoveredValue124 = (int)(0);
               looprecoveredValue125: while (true) {
                  if (recoveredValue124 >= recoveredValue6) {
                     java.awt.image.ComponentColorModel recoveredValue127 = new java.awt.image.ComponentColorModel((java.awt.color.ColorSpace)(recoveredValue105), (int[])(recoveredValue121), (boolean)(((recoveredValue111 & 1) != 0)), (boolean)(((recoveredValue117 & 1) != 0)), (int)(recoveredValue116), (int)(recoveredValue8));
                     java.awt.image.ComponentColorModel recoveredValue128 = recoveredValue127;
                     return (java.awt.image.ColorModel)(recoveredValue127);
                  } else {
                     int recoveredValue129 = recoveredValue123 + (1);
                     recoveredValue121[recoveredValue123] = recoveredValue119;
                     int recoveredValue130 = (int)(recoveredValue129);
                     int recoveredValue131 = (int)(recoveredValue129);
                     recoveredValue123 = recoveredValue130;
                     recoveredValue124 = recoveredValue131;
                     continue looprecoveredValue125;
                  }
               }
            }
         }
      }
   }

   private java.awt.image.RenderedImage spr_u2529__u201D__uFEFF__u2014_(java.awt.image.RenderedImage arg0) throws java.io.IOException {
      java.lang.String recoveredValue0 = "_BWNCm@YBJ[";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object recoveredValue2 = ((java.awt.image.RenderedImage)(arg0)).getProperty((java.lang.String)(recoveredValue1));
      java.lang.Object recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      java.lang.Object recoveredValue5 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue6 = ((java.lang.Object)(recoveredValue3)).equals((java.lang.Object)(recoveredValue5));
      int recoveredValue13;
      joinrecoveredValue7: {
if ((recoveredValue6 ? 1 : 0) != 0) {
         recoveredValue13 = (int)(recoveredValue4);
         break joinrecoveredValue7;
      } else {
         java.lang.Integer recoveredValue9 = (java.lang.Integer)((java.lang.Object)(recoveredValue3));
         int recoveredValue10 = ((java.lang.Integer)(recoveredValue9)).intValue();
         int recoveredValue11 = recoveredValue10;
         recoveredValue13 = (int)(recoveredValue11);
         break joinrecoveredValue7;
      }
      }
      java.lang.String recoveredValue14 = "\f6\u001a,\u001e\u000f\u0007'\u000b3";
      java.lang.String recoveredValue15 = com.spire.presentation.packages.sprzzz.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
      java.lang.Object recoveredValue16 = ((java.awt.image.RenderedImage)(arg0)).getProperty((java.lang.String)(recoveredValue15));
      java.lang.Object recoveredValue17 = recoveredValue16;
      int recoveredValue18 = 0;
      java.lang.Object recoveredValue19 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue20 = ((java.lang.Object)(recoveredValue17)).equals((java.lang.Object)(recoveredValue19));
      int recoveredValue27;
      joinrecoveredValue21: {
if ((recoveredValue20 ? 1 : 0) != 0) {
         recoveredValue27 = (int)(recoveredValue18);
         break joinrecoveredValue21;
      } else {
         java.lang.Integer recoveredValue23 = (java.lang.Integer)((java.lang.Object)(recoveredValue17));
         int recoveredValue24 = ((java.lang.Integer)(recoveredValue23)).intValue();
         int recoveredValue25 = recoveredValue24;
         recoveredValue27 = (int)(recoveredValue25);
         break joinrecoveredValue21;
      }
      }
      java.lang.String recoveredValue28 = "O_Bw";
      java.lang.String recoveredValue29 = com.spire.presentation.packages.sprnnaa.spr_u2156__u201C_((java.lang.String)(recoveredValue28));
      java.lang.Object recoveredValue30 = ((java.awt.image.RenderedImage)(arg0)).getProperty((java.lang.String)(recoveredValue29));
      java.lang.Object recoveredValue31 = recoveredValue30;
      int recoveredValue32 = 0;
      java.lang.Object recoveredValue33 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue34 = ((java.lang.Object)(recoveredValue31)).equals((java.lang.Object)(recoveredValue33));
      int recoveredValue41;
      joinrecoveredValue35: {
if ((recoveredValue34 ? 1 : 0) != 0) {
         recoveredValue41 = (int)(recoveredValue32);
         break joinrecoveredValue35;
      } else {
         java.lang.Float recoveredValue37 = (java.lang.Float)((java.lang.Object)(recoveredValue31));
         int recoveredValue38 = ((java.lang.Float)(recoveredValue37)).intValue();
         int recoveredValue39 = recoveredValue38;
         recoveredValue41 = (int)(recoveredValue39);
         break joinrecoveredValue35;
      }
      }
      java.lang.String recoveredValue42 = "\n/\u0007\u0006";
      java.lang.String recoveredValue43 = com.spire.presentation.packages.sprzzz.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
      java.lang.Object recoveredValue44 = ((java.awt.image.RenderedImage)(arg0)).getProperty((java.lang.String)(recoveredValue43));
      java.lang.Object recoveredValue45 = recoveredValue44;
      int recoveredValue46 = 0;
      java.lang.Object recoveredValue47 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue48 = ((java.lang.Object)(recoveredValue45)).equals((java.lang.Object)(recoveredValue47));
      int recoveredValue55;
      joinrecoveredValue49: {
if ((recoveredValue48 ? 1 : 0) != 0) {
         recoveredValue55 = (int)(recoveredValue46);
         break joinrecoveredValue49;
      } else {
         java.lang.Float recoveredValue51 = (java.lang.Float)((java.lang.Object)(recoveredValue45));
         int recoveredValue52 = ((java.lang.Float)(recoveredValue51)).intValue();
         int recoveredValue53 = recoveredValue52;
         recoveredValue55 = (int)(recoveredValue53);
         break joinrecoveredValue49;
      }
      }
      java.awt.image.ColorModel recoveredValue56 = ((java.awt.image.RenderedImage)(arg0)).getColorModel();
      java.awt.color.ColorSpace recoveredValue57 = ((java.awt.image.ColorModel)(recoveredValue56)).getColorSpace();
      java.awt.color.ColorSpace recoveredValue58 = recoveredValue57;
      boolean recoveredValue59 = ((java.lang.Object)(recoveredValue57) instanceof com.spire.presentation.packages.sprbrfa);
      java.awt.image.RenderedImage recoveredValue70;
      joinrecoveredValue60: {
if ((recoveredValue59 ? 1 : 0) == 0) {
         recoveredValue70 = (java.awt.image.RenderedImage)(arg0);
         break joinrecoveredValue60;
      } else {
         java.awt.image.ColorConvertOp recoveredValue64 = new java.awt.image.ColorConvertOp((java.awt.color.ColorSpace)(recoveredValue58), (java.awt.color.ColorSpace)((java.awt.color.ColorSpace.getInstance((int)(1004)))), (java.awt.RenderingHints)(null));
         java.awt.image.ColorConvertOp recoveredValue65 = recoveredValue64;
         java.awt.image.BufferedImage recoveredValue66 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
         java.awt.image.BufferedImage recoveredValue67 = ((java.awt.image.ColorConvertOp)(recoveredValue64)).filter((java.awt.image.BufferedImage)(recoveredValue66), (java.awt.image.BufferedImage)(null));
         java.awt.image.BufferedImage recoveredValue68 = recoveredValue67;
         recoveredValue70 = (java.awt.image.RenderedImage)(recoveredValue68);
         break joinrecoveredValue60;
      }
      }
      if (recoveredValue27 != 0) {
         if (!(recoveredValue13 != 8207)) {
            java.awt.image.BufferedImage recoveredValue71 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue70));
            java.awt.image.BufferedImage recoveredValue72 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue71));
            return (java.awt.image.RenderedImage)(recoveredValue72);
         }
         if (!(recoveredValue27 != 16)) {
            java.awt.image.BufferedImage recoveredValue73 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue70));
            java.awt.image.BufferedImage recoveredValue74 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue73));
            return (java.awt.image.RenderedImage)(recoveredValue74);
         }
         if (!(recoveredValue27 > 24)) {
            java.awt.image.RenderedImage recoveredValue75 = this.spr_u2021__u2021__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue70), (int)(recoveredValue27), (int)(recoveredValue13));
            java.awt.image.RenderedImage recoveredValue76 = recoveredValue75;
            return (java.awt.image.RenderedImage)(recoveredValue75);
         }
         if (!(recoveredValue27 != 48)) {
            int recoveredValue77 = ((java.awt.image.RenderedImage)(recoveredValue70)).getWidth();
            int recoveredValue78 = recoveredValue77;
            int recoveredValue79 = ((java.awt.image.RenderedImage)(recoveredValue70)).getHeight();
            int recoveredValue80 = recoveredValue79;
            java.awt.image.BufferedImage recoveredValue81 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue70));
            int[] recoveredValue82 = ((java.awt.image.BufferedImage)(recoveredValue81)).getRGB((int)(0), (int)(0), (int)(recoveredValue78), (int)(recoveredValue80), (int[])(null), (int)(0), (int)(recoveredValue78));
            int[] recoveredValue83 = recoveredValue82;
            java.awt.image.BufferedImage recoveredValue85 = new java.awt.image.BufferedImage((int)(recoveredValue78), (int)(recoveredValue80), (int)(1));
            java.awt.image.BufferedImage recoveredValue86 = recoveredValue85;
            java.awt.image.BufferedImage recoveredValue87 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue85));
            ((java.awt.image.BufferedImage)(recoveredValue87)).setRGB((int)(0), (int)(0), (int)(recoveredValue78), (int)(recoveredValue80), (int[])(recoveredValue83), (int)(0), (int)(recoveredValue78));
            return (java.awt.image.RenderedImage)(recoveredValue86);
         }
         if (!(recoveredValue27 != 64)) {
            java.awt.image.RenderedImage recoveredValue88 = this.spr_u2021__u2021__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue70), (int)(recoveredValue27), (int)(recoveredValue13));
            java.awt.image.RenderedImage recoveredValue89 = recoveredValue88;
            java.lang.Object recoveredValue90 = ((com.spire.presentation.packages.spronfa)(this)).getOutput();
            javax.imageio.stream.ImageOutputStream recoveredValue91 = (javax.imageio.stream.ImageOutputStream)((java.lang.Object)(recoveredValue90));
            com.spire.presentation.packages.sprrrfa.spr_u2512__u00A9__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue88), (int)(recoveredValue41), (int)(recoveredValue55), (javax.imageio.stream.ImageOutputStream)(recoveredValue91));
            return (java.awt.image.RenderedImage)(null);
         }
         java.awt.image.RenderedImage recoveredValue92 = this.spr_u2021__u2021__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue70), (int)(32), (int)(2498570));
         java.awt.image.RenderedImage recoveredValue93 = recoveredValue92;
         java.lang.Object recoveredValue94 = ((com.spire.presentation.packages.spronfa)(this)).getOutput();
         javax.imageio.stream.ImageOutputStream recoveredValue95 = (javax.imageio.stream.ImageOutputStream)((java.lang.Object)(recoveredValue94));
         com.spire.presentation.packages.sprrrfa.spr_u233A__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue92), (int)(recoveredValue41), (int)(recoveredValue55), (javax.imageio.stream.ImageOutputStream)(recoveredValue95));
         return (java.awt.image.RenderedImage)(null);
      } else {
         if (!(recoveredValue13 != 0)) {
            return (java.awt.image.RenderedImage)(recoveredValue70);
         }
         if (!(recoveredValue13 != 8207)) {
            java.awt.image.BufferedImage recoveredValue96 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue70));
            java.awt.image.BufferedImage recoveredValue97 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue96));
            return (java.awt.image.RenderedImage)(recoveredValue97);
         }
         if (!(recoveredValue27 != 16)) {
            java.awt.image.BufferedImage recoveredValue98 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue70));
            java.awt.image.BufferedImage recoveredValue99 = com.spire.presentation.packages.sprpdga.spr_u251D__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue98));
            return (java.awt.image.RenderedImage)(recoveredValue99);
         }
         if (!(recoveredValue27 > 24)) {
            java.awt.image.RenderedImage recoveredValue100 = this.spr_u2021__u2021__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue70), (int)(recoveredValue27), (int)(recoveredValue13));
            java.awt.image.RenderedImage recoveredValue101 = recoveredValue100;
            return (java.awt.image.RenderedImage)(recoveredValue100);
         }
         if (!(recoveredValue27 != 48)) {
            int recoveredValue102 = ((java.awt.image.RenderedImage)(recoveredValue70)).getWidth();
            int recoveredValue103 = recoveredValue102;
            int recoveredValue104 = ((java.awt.image.RenderedImage)(recoveredValue70)).getHeight();
            int recoveredValue105 = recoveredValue104;
            java.awt.image.BufferedImage recoveredValue106 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue70));
            int[] recoveredValue107 = ((java.awt.image.BufferedImage)(recoveredValue106)).getRGB((int)(0), (int)(0), (int)(recoveredValue103), (int)(recoveredValue105), (int[])(null), (int)(0), (int)(recoveredValue103));
            int[] recoveredValue108 = recoveredValue107;
            java.awt.image.BufferedImage recoveredValue110 = new java.awt.image.BufferedImage((int)(recoveredValue103), (int)(recoveredValue105), (int)(1));
            java.awt.image.BufferedImage recoveredValue111 = recoveredValue110;
            java.awt.image.BufferedImage recoveredValue112 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue110));
            ((java.awt.image.BufferedImage)(recoveredValue112)).setRGB((int)(0), (int)(0), (int)(recoveredValue103), (int)(recoveredValue105), (int[])(recoveredValue108), (int)(0), (int)(recoveredValue103));
            return (java.awt.image.RenderedImage)(recoveredValue111);
         }
         if (!(recoveredValue27 != 64)) {
            java.awt.image.RenderedImage recoveredValue113 = this.spr_u2021__u2021__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue70), (int)(recoveredValue27), (int)(recoveredValue13));
            java.awt.image.RenderedImage recoveredValue114 = recoveredValue113;
            java.lang.Object recoveredValue115 = ((com.spire.presentation.packages.spronfa)(this)).getOutput();
            javax.imageio.stream.ImageOutputStream recoveredValue116 = (javax.imageio.stream.ImageOutputStream)((java.lang.Object)(recoveredValue115));
            com.spire.presentation.packages.sprrrfa.spr_u2512__u00A9__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue113), (int)(recoveredValue41), (int)(recoveredValue55), (javax.imageio.stream.ImageOutputStream)(recoveredValue116));
            return (java.awt.image.RenderedImage)(null);
         }
         java.awt.image.RenderedImage recoveredValue117 = this.spr_u2021__u2021__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue70), (int)(32), (int)(2498570));
         java.awt.image.RenderedImage recoveredValue118 = recoveredValue117;
         java.lang.Object recoveredValue119 = ((com.spire.presentation.packages.spronfa)(this)).getOutput();
         javax.imageio.stream.ImageOutputStream recoveredValue120 = (javax.imageio.stream.ImageOutputStream)((java.lang.Object)(recoveredValue119));
         com.spire.presentation.packages.sprrrfa.spr_u233A__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(recoveredValue117), (int)(recoveredValue41), (int)(recoveredValue55), (javax.imageio.stream.ImageOutputStream)(recoveredValue120));
         return (java.awt.image.RenderedImage)(null);
      }
   }

   private void spr_u250B__u201D__uFEFF__u2014_(byte[] arg0, int arg1) throws java.io.IOException {
      int recoveredValue0 = 1;
      int recoveredValue1 = -1;
      int recoveredValue2 = -1;
      int recoveredValue3 = 0;
      int recoveredValue4 = recoveredValue2 + (1);
      int recoveredValue5 = 0;
      byte recoveredValue6 = arg0[recoveredValue4];
      byte recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = new byte[256];
      byte[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (int)(recoveredValue0);
      int recoveredValue11 = (int)(recoveredValue1);
      int recoveredValue12 = (int)(recoveredValue4);
      int recoveredValue13 = (int)(recoveredValue7);
      int recoveredValue14 = (int)(recoveredValue5);
      looprecoveredValue15: while (true) {
         int recoveredValue16 = (int)(recoveredValue10);
         int recoveredValue17 = (int)(recoveredValue11);
         int recoveredValue18 = (int)(recoveredValue12);
         int recoveredValue19 = (int)(recoveredValue13);
         int recoveredValue20 = (int)(recoveredValue14);
         int recoveredValue21 = (int)(recoveredValue12);
         looprecoveredValue22: while (true) {
            int recoveredValue23 = (arg1 - 1);
            if (recoveredValue21 >= recoveredValue23) {
               return;
            } else {
               int recoveredValue24 = recoveredValue18 + (1);
               byte recoveredValue25 = arg0[recoveredValue24];
               byte recoveredValue26 = recoveredValue25;
               if (recoveredValue25 != recoveredValue19) {
                  if (recoveredValue16 <= 1) {
                     if (recoveredValue17 >= 0) {
                        if (recoveredValue17 >= 254) {
                           javax.imageio.stream.ImageOutputStream recoveredValue27 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue27)).writeByte((int)(0));
                           javax.imageio.stream.ImageOutputStream recoveredValue28 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           int recoveredValue29 = (recoveredValue17 + 1);
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue28)).writeByte((int)(recoveredValue29));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                           int recoveredValue30 = 0;
                           int recoveredValue31 = (int)(recoveredValue30);
                           int recoveredValue32 = (int)(0);
                           looprecoveredValue33: while (true) {
                              if (recoveredValue32 > recoveredValue17) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue34 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue34)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                 int recoveredValue35 = -1;
                                 byte recoveredValue36 = recoveredValue26;
                                 int recoveredValue37 = 1;
                                 int recoveredValue38 = (arg1 - 1);
                                 if (recoveredValue24 != recoveredValue38) {
                                    int recoveredValue39 = (int)(recoveredValue37);
                                    int recoveredValue40 = (int)(recoveredValue35);
                                    int recoveredValue41 = (int)(recoveredValue24);
                                    int recoveredValue42 = (int)(recoveredValue36);
                                    int recoveredValue43 = (int)(recoveredValue26);
                                    recoveredValue10 = recoveredValue39;
                                    recoveredValue11 = recoveredValue40;
                                    recoveredValue12 = recoveredValue41;
                                    recoveredValue13 = recoveredValue42;
                                    recoveredValue14 = recoveredValue43;
                                    continue looprecoveredValue15;
                                 } else {
                                    if (recoveredValue35 != -1) {
                                       if (recoveredValue35 < 2) {
                                          if (recoveredValue35 <= -1) {
                                             javax.imageio.stream.ImageOutputStream recoveredValue44 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue44)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue45 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue45)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue46 = (int)(recoveredValue37);
                                             int recoveredValue47 = (int)(recoveredValue35);
                                             int recoveredValue48 = (int)(recoveredValue24);
                                             int recoveredValue49 = (int)(recoveredValue36);
                                             int recoveredValue50 = (int)(recoveredValue26);
                                             int recoveredValue51 = (int)(recoveredValue24);
                                             recoveredValue16 = recoveredValue46;
                                             recoveredValue17 = recoveredValue47;
                                             recoveredValue18 = recoveredValue48;
                                             recoveredValue19 = recoveredValue49;
                                             recoveredValue20 = recoveredValue50;
                                             recoveredValue21 = recoveredValue51;
                                             continue looprecoveredValue22;
                                          } else {
                                             int recoveredValue52 = 0;
                                             int recoveredValue53 = (int)(recoveredValue52);
                                             int recoveredValue54 = (int)(0);
                                             looprecoveredValue55: while (true) {
                                                if (recoveredValue54 > recoveredValue35) {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue56 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue56)).writeByte((int)(0));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue57 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue57)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   int recoveredValue58 = (int)(recoveredValue37);
                                                   int recoveredValue59 = (int)(recoveredValue35);
                                                   int recoveredValue60 = (int)(recoveredValue24);
                                                   int recoveredValue61 = (int)(recoveredValue36);
                                                   int recoveredValue62 = (int)(recoveredValue26);
                                                   int recoveredValue63 = (int)(recoveredValue24);
                                                   recoveredValue16 = recoveredValue58;
                                                   recoveredValue17 = recoveredValue59;
                                                   recoveredValue18 = recoveredValue60;
                                                   recoveredValue19 = recoveredValue61;
                                                   recoveredValue20 = recoveredValue62;
                                                   recoveredValue21 = recoveredValue63;
                                                   continue looprecoveredValue22;
                                                } else {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue64 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue64)).writeByte((int)(1));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue65 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   int recoveredValue66 = recoveredValue53 + (1);
                                                   byte recoveredValue67 = recoveredValue9[recoveredValue53];
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue65)).writeByte((int)(recoveredValue67));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   int recoveredValue68 = (int)(recoveredValue66);
                                                   int recoveredValue69 = (int)(recoveredValue66);
                                                   recoveredValue53 = recoveredValue68;
                                                   recoveredValue54 = recoveredValue69;
                                                   continue looprecoveredValue55;
                                                }
                                             }
                                          }
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue70 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue70)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue71 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue72 = (recoveredValue35 + 1);
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue71)).writeByte((int)(recoveredValue72));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue73 = 0;
                                          int recoveredValue74 = (int)(recoveredValue73);
                                          int recoveredValue75 = (int)(0);
                                          looprecoveredValue76: while (true) {
                                             if (recoveredValue75 > recoveredValue35) {
                                                int recoveredValue77 = (recoveredValue35 + 1);
                                                boolean recoveredValue78 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue77));
                                                joinrecoveredValue79: {
                                          if ((recoveredValue78 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue79;
                                                } else {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue81 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue81)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                   
                                                   break joinrecoveredValue79;
                                                }
                                                }
                                                javax.imageio.stream.ImageOutputStream recoveredValue83 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue83)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue84 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue84)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue85 = (int)(recoveredValue37);
                                                int recoveredValue86 = (int)(recoveredValue35);
                                                int recoveredValue87 = (int)(recoveredValue24);
                                                int recoveredValue88 = (int)(recoveredValue36);
                                                int recoveredValue89 = (int)(recoveredValue26);
                                                int recoveredValue90 = (int)(recoveredValue24);
                                                recoveredValue16 = recoveredValue85;
                                                recoveredValue17 = recoveredValue86;
                                                recoveredValue18 = recoveredValue87;
                                                recoveredValue19 = recoveredValue88;
                                                recoveredValue20 = recoveredValue89;
                                                recoveredValue21 = recoveredValue90;
                                                continue looprecoveredValue22;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue91 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                int recoveredValue92 = recoveredValue74 + (1);
                                                byte recoveredValue93 = recoveredValue9[recoveredValue74];
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue91)).writeByte((int)(recoveredValue93));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                int recoveredValue94 = (int)(recoveredValue92);
                                                int recoveredValue95 = (int)(recoveredValue92);
                                                recoveredValue74 = recoveredValue94;
                                                recoveredValue75 = recoveredValue95;
                                                continue looprecoveredValue76;
                                             }
                                          }
                                       }
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue96 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue96)).writeByte((int)(recoveredValue37));
                                       javax.imageio.stream.ImageOutputStream recoveredValue97 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue97)).writeByte((int)(recoveredValue36));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue98 = 1;
                                       javax.imageio.stream.ImageOutputStream recoveredValue99 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue99)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue100 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue100)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue101 = (int)(recoveredValue98);
                                       int recoveredValue102 = (int)(recoveredValue35);
                                       int recoveredValue103 = (int)(recoveredValue24);
                                       int recoveredValue104 = (int)(recoveredValue36);
                                       int recoveredValue105 = (int)(recoveredValue26);
                                       int recoveredValue106 = (int)(recoveredValue24);
                                       recoveredValue16 = recoveredValue101;
                                       recoveredValue17 = recoveredValue102;
                                       recoveredValue18 = recoveredValue103;
                                       recoveredValue19 = recoveredValue104;
                                       recoveredValue20 = recoveredValue105;
                                       recoveredValue21 = recoveredValue106;
                                       continue looprecoveredValue22;
                                    }
                                 }
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue107 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue108 = recoveredValue31 + (1);
                                 byte recoveredValue109 = recoveredValue9[recoveredValue31];
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue107)).writeByte((int)(recoveredValue109));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                 int recoveredValue110 = (int)(recoveredValue108);
                                 int recoveredValue111 = (int)(recoveredValue108);
                                 recoveredValue31 = recoveredValue110;
                                 recoveredValue32 = recoveredValue111;
                                 continue looprecoveredValue33;
                              }
                           }
                        } else {
                           int recoveredValue112 = recoveredValue17 + (1);
                           recoveredValue9[recoveredValue112] = recoveredValue26;
                           byte recoveredValue113 = recoveredValue26;
                           int recoveredValue114 = 1;
                           int recoveredValue115 = (arg1 - 1);
                           if (recoveredValue24 != recoveredValue115) {
                              int recoveredValue116 = (int)(recoveredValue114);
                              int recoveredValue117 = (int)(recoveredValue112);
                              int recoveredValue118 = (int)(recoveredValue24);
                              int recoveredValue119 = (int)(recoveredValue113);
                              int recoveredValue120 = (int)(recoveredValue26);
                              recoveredValue10 = recoveredValue116;
                              recoveredValue11 = recoveredValue117;
                              recoveredValue12 = recoveredValue118;
                              recoveredValue13 = recoveredValue119;
                              recoveredValue14 = recoveredValue120;
                              continue looprecoveredValue15;
                           } else {
                              if (recoveredValue112 != -1) {
                                 if (recoveredValue112 < 2) {
                                    if (recoveredValue112 <= -1) {
                                       javax.imageio.stream.ImageOutputStream recoveredValue121 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue121)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue122 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue122)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue123 = (int)(recoveredValue114);
                                       int recoveredValue124 = (int)(recoveredValue112);
                                       int recoveredValue125 = (int)(recoveredValue24);
                                       int recoveredValue126 = (int)(recoveredValue113);
                                       int recoveredValue127 = (int)(recoveredValue26);
                                       int recoveredValue128 = (int)(recoveredValue24);
                                       recoveredValue16 = recoveredValue123;
                                       recoveredValue17 = recoveredValue124;
                                       recoveredValue18 = recoveredValue125;
                                       recoveredValue19 = recoveredValue126;
                                       recoveredValue20 = recoveredValue127;
                                       recoveredValue21 = recoveredValue128;
                                       continue looprecoveredValue22;
                                    } else {
                                       int recoveredValue129 = 0;
                                       int recoveredValue130 = (int)(recoveredValue129);
                                       int recoveredValue131 = (int)(0);
                                       looprecoveredValue132: while (true) {
                                          if (recoveredValue131 > recoveredValue112) {
                                             javax.imageio.stream.ImageOutputStream recoveredValue133 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue133)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue134 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue134)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue135 = (int)(recoveredValue114);
                                             int recoveredValue136 = (int)(recoveredValue112);
                                             int recoveredValue137 = (int)(recoveredValue24);
                                             int recoveredValue138 = (int)(recoveredValue113);
                                             int recoveredValue139 = (int)(recoveredValue26);
                                             int recoveredValue140 = (int)(recoveredValue24);
                                             recoveredValue16 = recoveredValue135;
                                             recoveredValue17 = recoveredValue136;
                                             recoveredValue18 = recoveredValue137;
                                             recoveredValue19 = recoveredValue138;
                                             recoveredValue20 = recoveredValue139;
                                             recoveredValue21 = recoveredValue140;
                                             continue looprecoveredValue22;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue141 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue141)).writeByte((int)(1));
                                             javax.imageio.stream.ImageOutputStream recoveredValue142 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             int recoveredValue143 = recoveredValue130 + (1);
                                             byte recoveredValue144 = recoveredValue9[recoveredValue130];
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue142)).writeByte((int)(recoveredValue144));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue145 = (int)(recoveredValue143);
                                             int recoveredValue146 = (int)(recoveredValue143);
                                             recoveredValue130 = recoveredValue145;
                                             recoveredValue131 = recoveredValue146;
                                             continue looprecoveredValue132;
                                          }
                                       }
                                    }
                                 } else {
                                    javax.imageio.stream.ImageOutputStream recoveredValue147 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue147)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue148 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    int recoveredValue149 = (recoveredValue112 + 1);
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue148)).writeByte((int)(recoveredValue149));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue150 = 0;
                                    int recoveredValue151 = (int)(recoveredValue150);
                                    int recoveredValue152 = (int)(0);
                                    looprecoveredValue153: while (true) {
                                       if (recoveredValue152 > recoveredValue112) {
                                          int recoveredValue154 = (recoveredValue112 + 1);
                                          boolean recoveredValue155 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue154));
                                          joinrecoveredValue156: {
                                    if ((recoveredValue155 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue156;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue158 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue158)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             
                                             break joinrecoveredValue156;
                                          }
                                          }
                                          javax.imageio.stream.ImageOutputStream recoveredValue160 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue160)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue161 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue161)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue162 = (int)(recoveredValue114);
                                          int recoveredValue163 = (int)(recoveredValue112);
                                          int recoveredValue164 = (int)(recoveredValue24);
                                          int recoveredValue165 = (int)(recoveredValue113);
                                          int recoveredValue166 = (int)(recoveredValue26);
                                          int recoveredValue167 = (int)(recoveredValue24);
                                          recoveredValue16 = recoveredValue162;
                                          recoveredValue17 = recoveredValue163;
                                          recoveredValue18 = recoveredValue164;
                                          recoveredValue19 = recoveredValue165;
                                          recoveredValue20 = recoveredValue166;
                                          recoveredValue21 = recoveredValue167;
                                          continue looprecoveredValue22;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue168 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue169 = recoveredValue151 + (1);
                                          byte recoveredValue170 = recoveredValue9[recoveredValue151];
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue168)).writeByte((int)(recoveredValue170));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          int recoveredValue171 = (int)(recoveredValue169);
                                          int recoveredValue172 = (int)(recoveredValue169);
                                          recoveredValue151 = recoveredValue171;
                                          recoveredValue152 = recoveredValue172;
                                          continue looprecoveredValue153;
                                       }
                                    }
                                 }
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue173 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue173)).writeByte((int)(recoveredValue114));
                                 javax.imageio.stream.ImageOutputStream recoveredValue174 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue174)).writeByte((int)(recoveredValue113));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue175 = 1;
                                 javax.imageio.stream.ImageOutputStream recoveredValue176 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue176)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue177 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue177)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue178 = (int)(recoveredValue175);
                                 int recoveredValue179 = (int)(recoveredValue112);
                                 int recoveredValue180 = (int)(recoveredValue24);
                                 int recoveredValue181 = (int)(recoveredValue113);
                                 int recoveredValue182 = (int)(recoveredValue26);
                                 int recoveredValue183 = (int)(recoveredValue24);
                                 recoveredValue16 = recoveredValue178;
                                 recoveredValue17 = recoveredValue179;
                                 recoveredValue18 = recoveredValue180;
                                 recoveredValue19 = recoveredValue181;
                                 recoveredValue20 = recoveredValue182;
                                 recoveredValue21 = recoveredValue183;
                                 continue looprecoveredValue22;
                              }
                           }
                        }
                     } else {
                        int recoveredValue184 = recoveredValue17 + (1);
                        int recoveredValue185 = recoveredValue184 + (1);
                        recoveredValue9[recoveredValue184] = (byte)(recoveredValue19);
                        recoveredValue9[recoveredValue185] = recoveredValue26;
                        byte recoveredValue186 = recoveredValue26;
                        int recoveredValue187 = 1;
                        int recoveredValue188 = (arg1 - 1);
                        if (recoveredValue24 != recoveredValue188) {
                           int recoveredValue189 = (int)(recoveredValue187);
                           int recoveredValue190 = (int)(recoveredValue185);
                           int recoveredValue191 = (int)(recoveredValue24);
                           int recoveredValue192 = (int)(recoveredValue186);
                           int recoveredValue193 = (int)(recoveredValue26);
                           recoveredValue10 = recoveredValue189;
                           recoveredValue11 = recoveredValue190;
                           recoveredValue12 = recoveredValue191;
                           recoveredValue13 = recoveredValue192;
                           recoveredValue14 = recoveredValue193;
                           continue looprecoveredValue15;
                        } else {
                           if (recoveredValue185 != -1) {
                              if (recoveredValue185 < 2) {
                                 if (recoveredValue185 <= -1) {
                                    javax.imageio.stream.ImageOutputStream recoveredValue194 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue194)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue195 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue195)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue196 = (int)(recoveredValue187);
                                    int recoveredValue197 = (int)(recoveredValue185);
                                    int recoveredValue198 = (int)(recoveredValue24);
                                    int recoveredValue199 = (int)(recoveredValue186);
                                    int recoveredValue200 = (int)(recoveredValue26);
                                    int recoveredValue201 = (int)(recoveredValue24);
                                    recoveredValue16 = recoveredValue196;
                                    recoveredValue17 = recoveredValue197;
                                    recoveredValue18 = recoveredValue198;
                                    recoveredValue19 = recoveredValue199;
                                    recoveredValue20 = recoveredValue200;
                                    recoveredValue21 = recoveredValue201;
                                    continue looprecoveredValue22;
                                 } else {
                                    int recoveredValue202 = 0;
                                    int recoveredValue203 = (int)(recoveredValue202);
                                    int recoveredValue204 = (int)(0);
                                    looprecoveredValue205: while (true) {
                                       if (recoveredValue204 > recoveredValue185) {
                                          javax.imageio.stream.ImageOutputStream recoveredValue206 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue206)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue207 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue207)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue208 = (int)(recoveredValue187);
                                          int recoveredValue209 = (int)(recoveredValue185);
                                          int recoveredValue210 = (int)(recoveredValue24);
                                          int recoveredValue211 = (int)(recoveredValue186);
                                          int recoveredValue212 = (int)(recoveredValue26);
                                          int recoveredValue213 = (int)(recoveredValue24);
                                          recoveredValue16 = recoveredValue208;
                                          recoveredValue17 = recoveredValue209;
                                          recoveredValue18 = recoveredValue210;
                                          recoveredValue19 = recoveredValue211;
                                          recoveredValue20 = recoveredValue212;
                                          recoveredValue21 = recoveredValue213;
                                          continue looprecoveredValue22;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue214 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue214)).writeByte((int)(1));
                                          javax.imageio.stream.ImageOutputStream recoveredValue215 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue216 = recoveredValue203 + (1);
                                          byte recoveredValue217 = recoveredValue9[recoveredValue203];
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue215)).writeByte((int)(recoveredValue217));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue218 = (int)(recoveredValue216);
                                          int recoveredValue219 = (int)(recoveredValue216);
                                          recoveredValue203 = recoveredValue218;
                                          recoveredValue204 = recoveredValue219;
                                          continue looprecoveredValue205;
                                       }
                                    }
                                 }
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue220 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue220)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue221 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue222 = (recoveredValue185 + 1);
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue221)).writeByte((int)(recoveredValue222));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue223 = 0;
                                 int recoveredValue224 = (int)(recoveredValue223);
                                 int recoveredValue225 = (int)(0);
                                 looprecoveredValue226: while (true) {
                                    if (recoveredValue225 > recoveredValue185) {
                                       int recoveredValue227 = (recoveredValue185 + 1);
                                       boolean recoveredValue228 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue227));
                                       joinrecoveredValue229: {
                                 if ((recoveredValue228 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue229;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue231 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue231)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          
                                          break joinrecoveredValue229;
                                       }
                                       }
                                       javax.imageio.stream.ImageOutputStream recoveredValue233 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue233)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue234 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue234)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue235 = (int)(recoveredValue187);
                                       int recoveredValue236 = (int)(recoveredValue185);
                                       int recoveredValue237 = (int)(recoveredValue24);
                                       int recoveredValue238 = (int)(recoveredValue186);
                                       int recoveredValue239 = (int)(recoveredValue26);
                                       int recoveredValue240 = (int)(recoveredValue24);
                                       recoveredValue16 = recoveredValue235;
                                       recoveredValue17 = recoveredValue236;
                                       recoveredValue18 = recoveredValue237;
                                       recoveredValue19 = recoveredValue238;
                                       recoveredValue20 = recoveredValue239;
                                       recoveredValue21 = recoveredValue240;
                                       continue looprecoveredValue22;
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue241 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue242 = recoveredValue224 + (1);
                                       byte recoveredValue243 = recoveredValue9[recoveredValue224];
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue241)).writeByte((int)(recoveredValue243));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                       int recoveredValue244 = (int)(recoveredValue242);
                                       int recoveredValue245 = (int)(recoveredValue242);
                                       recoveredValue224 = recoveredValue244;
                                       recoveredValue225 = recoveredValue245;
                                       continue looprecoveredValue226;
                                    }
                                 }
                              }
                           } else {
                              javax.imageio.stream.ImageOutputStream recoveredValue246 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue246)).writeByte((int)(recoveredValue187));
                              javax.imageio.stream.ImageOutputStream recoveredValue247 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue247)).writeByte((int)(recoveredValue186));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue248 = 1;
                              javax.imageio.stream.ImageOutputStream recoveredValue249 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue249)).writeByte((int)(0));
                              javax.imageio.stream.ImageOutputStream recoveredValue250 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue250)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue251 = (int)(recoveredValue248);
                              int recoveredValue252 = (int)(recoveredValue185);
                              int recoveredValue253 = (int)(recoveredValue24);
                              int recoveredValue254 = (int)(recoveredValue186);
                              int recoveredValue255 = (int)(recoveredValue26);
                              int recoveredValue256 = (int)(recoveredValue24);
                              recoveredValue16 = recoveredValue251;
                              recoveredValue17 = recoveredValue252;
                              recoveredValue18 = recoveredValue253;
                              recoveredValue19 = recoveredValue254;
                              recoveredValue20 = recoveredValue255;
                              recoveredValue21 = recoveredValue256;
                              continue looprecoveredValue22;
                           }
                        }
                     }
                  } else {
                     javax.imageio.stream.ImageOutputStream recoveredValue257 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue257)).writeByte((int)(recoveredValue16));
                     javax.imageio.stream.ImageOutputStream recoveredValue258 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue258)).writeByte((int)(recoveredValue19));
                     this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                     byte recoveredValue259 = recoveredValue26;
                     int recoveredValue260 = 1;
                     int recoveredValue261 = (arg1 - 1);
                     if (recoveredValue24 != recoveredValue261) {
                        int recoveredValue262 = (int)(recoveredValue260);
                        int recoveredValue263 = (int)(recoveredValue17);
                        int recoveredValue264 = (int)(recoveredValue24);
                        int recoveredValue265 = (int)(recoveredValue259);
                        int recoveredValue266 = (int)(recoveredValue26);
                        recoveredValue10 = recoveredValue262;
                        recoveredValue11 = recoveredValue263;
                        recoveredValue12 = recoveredValue264;
                        recoveredValue13 = recoveredValue265;
                        recoveredValue14 = recoveredValue266;
                        continue looprecoveredValue15;
                     } else {
                        if (recoveredValue17 != -1) {
                           if (recoveredValue17 < 2) {
                              if (recoveredValue17 <= -1) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue267 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue267)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue268 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue268)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue269 = (int)(recoveredValue260);
                                 int recoveredValue270 = (int)(recoveredValue17);
                                 int recoveredValue271 = (int)(recoveredValue24);
                                 int recoveredValue272 = (int)(recoveredValue259);
                                 int recoveredValue273 = (int)(recoveredValue26);
                                 int recoveredValue274 = (int)(recoveredValue24);
                                 recoveredValue16 = recoveredValue269;
                                 recoveredValue17 = recoveredValue270;
                                 recoveredValue18 = recoveredValue271;
                                 recoveredValue19 = recoveredValue272;
                                 recoveredValue20 = recoveredValue273;
                                 recoveredValue21 = recoveredValue274;
                                 continue looprecoveredValue22;
                              } else {
                                 int recoveredValue275 = 0;
                                 int recoveredValue276 = (int)(recoveredValue275);
                                 int recoveredValue277 = (int)(0);
                                 looprecoveredValue278: while (true) {
                                    if (recoveredValue277 > recoveredValue17) {
                                       javax.imageio.stream.ImageOutputStream recoveredValue279 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue279)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue280 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue280)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue281 = (int)(recoveredValue260);
                                       int recoveredValue282 = (int)(recoveredValue17);
                                       int recoveredValue283 = (int)(recoveredValue24);
                                       int recoveredValue284 = (int)(recoveredValue259);
                                       int recoveredValue285 = (int)(recoveredValue26);
                                       int recoveredValue286 = (int)(recoveredValue24);
                                       recoveredValue16 = recoveredValue281;
                                       recoveredValue17 = recoveredValue282;
                                       recoveredValue18 = recoveredValue283;
                                       recoveredValue19 = recoveredValue284;
                                       recoveredValue20 = recoveredValue285;
                                       recoveredValue21 = recoveredValue286;
                                       continue looprecoveredValue22;
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue287 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue287)).writeByte((int)(1));
                                       javax.imageio.stream.ImageOutputStream recoveredValue288 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue289 = recoveredValue276 + (1);
                                       byte recoveredValue290 = recoveredValue9[recoveredValue276];
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue288)).writeByte((int)(recoveredValue290));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue291 = (int)(recoveredValue289);
                                       int recoveredValue292 = (int)(recoveredValue289);
                                       recoveredValue276 = recoveredValue291;
                                       recoveredValue277 = recoveredValue292;
                                       continue looprecoveredValue278;
                                    }
                                 }
                              }
                           } else {
                              javax.imageio.stream.ImageOutputStream recoveredValue293 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue293)).writeByte((int)(0));
                              javax.imageio.stream.ImageOutputStream recoveredValue294 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              int recoveredValue295 = (recoveredValue17 + 1);
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue294)).writeByte((int)(recoveredValue295));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue296 = 0;
                              int recoveredValue297 = (int)(recoveredValue296);
                              int recoveredValue298 = (int)(0);
                              looprecoveredValue299: while (true) {
                                 if (recoveredValue298 > recoveredValue17) {
                                    int recoveredValue300 = (recoveredValue17 + 1);
                                    boolean recoveredValue301 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue300));
                                    joinrecoveredValue302: {
                              if ((recoveredValue301 ? 1 : 0) != 0) {
                                       
                                       break joinrecoveredValue302;
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue304 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue304)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                       
                                       break joinrecoveredValue302;
                                    }
                                    }
                                    javax.imageio.stream.ImageOutputStream recoveredValue306 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue306)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue307 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue307)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue308 = (int)(recoveredValue260);
                                    int recoveredValue309 = (int)(recoveredValue17);
                                    int recoveredValue310 = (int)(recoveredValue24);
                                    int recoveredValue311 = (int)(recoveredValue259);
                                    int recoveredValue312 = (int)(recoveredValue26);
                                    int recoveredValue313 = (int)(recoveredValue24);
                                    recoveredValue16 = recoveredValue308;
                                    recoveredValue17 = recoveredValue309;
                                    recoveredValue18 = recoveredValue310;
                                    recoveredValue19 = recoveredValue311;
                                    recoveredValue20 = recoveredValue312;
                                    recoveredValue21 = recoveredValue313;
                                    continue looprecoveredValue22;
                                 } else {
                                    javax.imageio.stream.ImageOutputStream recoveredValue314 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    int recoveredValue315 = recoveredValue297 + (1);
                                    byte recoveredValue316 = recoveredValue9[recoveredValue297];
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue314)).writeByte((int)(recoveredValue316));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                    int recoveredValue317 = (int)(recoveredValue315);
                                    int recoveredValue318 = (int)(recoveredValue315);
                                    recoveredValue297 = recoveredValue317;
                                    recoveredValue298 = recoveredValue318;
                                    continue looprecoveredValue299;
                                 }
                              }
                           }
                        } else {
                           javax.imageio.stream.ImageOutputStream recoveredValue319 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue319)).writeByte((int)(recoveredValue260));
                           javax.imageio.stream.ImageOutputStream recoveredValue320 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue320)).writeByte((int)(recoveredValue259));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                           int recoveredValue321 = 1;
                           javax.imageio.stream.ImageOutputStream recoveredValue322 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue322)).writeByte((int)(0));
                           javax.imageio.stream.ImageOutputStream recoveredValue323 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue323)).writeByte((int)(0));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                           int recoveredValue324 = (int)(recoveredValue321);
                           int recoveredValue325 = (int)(recoveredValue17);
                           int recoveredValue326 = (int)(recoveredValue24);
                           int recoveredValue327 = (int)(recoveredValue259);
                           int recoveredValue328 = (int)(recoveredValue26);
                           int recoveredValue329 = (int)(recoveredValue24);
                           recoveredValue16 = recoveredValue324;
                           recoveredValue17 = recoveredValue325;
                           recoveredValue18 = recoveredValue326;
                           recoveredValue19 = recoveredValue327;
                           recoveredValue20 = recoveredValue328;
                           recoveredValue21 = recoveredValue329;
                           continue looprecoveredValue22;
                        }
                     }
                  }
               } else {
                  if (recoveredValue17 < 3) {
                     if (recoveredValue17 <= -1) {
                        int recoveredValue330 = recoveredValue16 + (1);
                        int recoveredValue331 = -1;
                        int recoveredValue339;
                        joinrecoveredValue332: {
                  if (recoveredValue330 != 256) {
                           recoveredValue339 = (int)(recoveredValue330);
                           break joinrecoveredValue332;
                        } else {
                           javax.imageio.stream.ImageOutputStream recoveredValue334 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           int recoveredValue335 = (recoveredValue330 - 1);
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue334)).writeByte((int)(recoveredValue335));
                           javax.imageio.stream.ImageOutputStream recoveredValue336 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue336)).writeByte((int)(recoveredValue19));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                           int recoveredValue337 = 1;
                           recoveredValue339 = (int)(recoveredValue337);
                           break joinrecoveredValue332;
                        }
                        }
                        int recoveredValue340 = (arg1 - 1);
                        if (recoveredValue24 != recoveredValue340) {
                           int recoveredValue341 = (int)(recoveredValue339);
                           int recoveredValue342 = (int)(recoveredValue331);
                           int recoveredValue343 = (int)(recoveredValue24);
                           int recoveredValue344 = (int)(recoveredValue19);
                           int recoveredValue345 = (int)(recoveredValue26);
                           recoveredValue10 = recoveredValue341;
                           recoveredValue11 = recoveredValue342;
                           recoveredValue12 = recoveredValue343;
                           recoveredValue13 = recoveredValue344;
                           recoveredValue14 = recoveredValue345;
                           continue looprecoveredValue15;
                        } else {
                           if (recoveredValue331 != -1) {
                              if (recoveredValue331 < 2) {
                                 if (recoveredValue331 <= -1) {
                                    javax.imageio.stream.ImageOutputStream recoveredValue346 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue346)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue347 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue347)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue348 = (int)(recoveredValue339);
                                    int recoveredValue349 = (int)(recoveredValue331);
                                    int recoveredValue350 = (int)(recoveredValue24);
                                    int recoveredValue351 = (int)(recoveredValue19);
                                    int recoveredValue352 = (int)(recoveredValue26);
                                    int recoveredValue353 = (int)(recoveredValue24);
                                    recoveredValue16 = recoveredValue348;
                                    recoveredValue17 = recoveredValue349;
                                    recoveredValue18 = recoveredValue350;
                                    recoveredValue19 = recoveredValue351;
                                    recoveredValue20 = recoveredValue352;
                                    recoveredValue21 = recoveredValue353;
                                    continue looprecoveredValue22;
                                 } else {
                                    int recoveredValue354 = 0;
                                    int recoveredValue355 = (int)(recoveredValue354);
                                    int recoveredValue356 = (int)(0);
                                    looprecoveredValue357: while (true) {
                                       if (recoveredValue356 > recoveredValue331) {
                                          javax.imageio.stream.ImageOutputStream recoveredValue358 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue358)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue359 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue359)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue360 = (int)(recoveredValue339);
                                          int recoveredValue361 = (int)(recoveredValue331);
                                          int recoveredValue362 = (int)(recoveredValue24);
                                          int recoveredValue363 = (int)(recoveredValue19);
                                          int recoveredValue364 = (int)(recoveredValue26);
                                          int recoveredValue365 = (int)(recoveredValue24);
                                          recoveredValue16 = recoveredValue360;
                                          recoveredValue17 = recoveredValue361;
                                          recoveredValue18 = recoveredValue362;
                                          recoveredValue19 = recoveredValue363;
                                          recoveredValue20 = recoveredValue364;
                                          recoveredValue21 = recoveredValue365;
                                          continue looprecoveredValue22;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue366 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue366)).writeByte((int)(1));
                                          javax.imageio.stream.ImageOutputStream recoveredValue367 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue368 = recoveredValue355 + (1);
                                          byte recoveredValue369 = recoveredValue9[recoveredValue355];
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue367)).writeByte((int)(recoveredValue369));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue370 = (int)(recoveredValue368);
                                          int recoveredValue371 = (int)(recoveredValue368);
                                          recoveredValue355 = recoveredValue370;
                                          recoveredValue356 = recoveredValue371;
                                          continue looprecoveredValue357;
                                       }
                                    }
                                 }
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue372 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue372)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue373 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue374 = (recoveredValue331 + 1);
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue373)).writeByte((int)(recoveredValue374));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue375 = 0;
                                 int recoveredValue376 = (int)(recoveredValue375);
                                 int recoveredValue377 = (int)(0);
                                 looprecoveredValue378: while (true) {
                                    if (recoveredValue377 > recoveredValue331) {
                                       int recoveredValue379 = (recoveredValue331 + 1);
                                       boolean recoveredValue380 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue379));
                                       joinrecoveredValue381: {
                                 if ((recoveredValue380 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue381;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue383 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue383)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          
                                          break joinrecoveredValue381;
                                       }
                                       }
                                       javax.imageio.stream.ImageOutputStream recoveredValue385 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue385)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue386 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue386)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue387 = (int)(recoveredValue339);
                                       int recoveredValue388 = (int)(recoveredValue331);
                                       int recoveredValue389 = (int)(recoveredValue24);
                                       int recoveredValue390 = (int)(recoveredValue19);
                                       int recoveredValue391 = (int)(recoveredValue26);
                                       int recoveredValue392 = (int)(recoveredValue24);
                                       recoveredValue16 = recoveredValue387;
                                       recoveredValue17 = recoveredValue388;
                                       recoveredValue18 = recoveredValue389;
                                       recoveredValue19 = recoveredValue390;
                                       recoveredValue20 = recoveredValue391;
                                       recoveredValue21 = recoveredValue392;
                                       continue looprecoveredValue22;
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue393 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue394 = recoveredValue376 + (1);
                                       byte recoveredValue395 = recoveredValue9[recoveredValue376];
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue393)).writeByte((int)(recoveredValue395));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                       int recoveredValue396 = (int)(recoveredValue394);
                                       int recoveredValue397 = (int)(recoveredValue394);
                                       recoveredValue376 = recoveredValue396;
                                       recoveredValue377 = recoveredValue397;
                                       continue looprecoveredValue378;
                                    }
                                 }
                              }
                           } else {
                              javax.imageio.stream.ImageOutputStream recoveredValue398 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue398)).writeByte((int)(recoveredValue339));
                              javax.imageio.stream.ImageOutputStream recoveredValue399 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue399)).writeByte((int)(recoveredValue19));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue400 = 1;
                              javax.imageio.stream.ImageOutputStream recoveredValue401 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue401)).writeByte((int)(0));
                              javax.imageio.stream.ImageOutputStream recoveredValue402 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue402)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue403 = (int)(recoveredValue400);
                              int recoveredValue404 = (int)(recoveredValue331);
                              int recoveredValue405 = (int)(recoveredValue24);
                              int recoveredValue406 = (int)(recoveredValue19);
                              int recoveredValue407 = (int)(recoveredValue26);
                              int recoveredValue408 = (int)(recoveredValue24);
                              recoveredValue16 = recoveredValue403;
                              recoveredValue17 = recoveredValue404;
                              recoveredValue18 = recoveredValue405;
                              recoveredValue19 = recoveredValue406;
                              recoveredValue20 = recoveredValue407;
                              recoveredValue21 = recoveredValue408;
                              continue looprecoveredValue22;
                           }
                        }
                     } else {
                        int recoveredValue409 = 0;
                        int recoveredValue410 = (int)(recoveredValue409);
                        int recoveredValue411 = (int)(0);
                        looprecoveredValue412: while (true) {
                           if (recoveredValue411 >= recoveredValue17) {
                              int recoveredValue413 = recoveredValue16 + (1);
                              int recoveredValue414 = -1;
                              int recoveredValue422;
                              joinrecoveredValue415: {
                        if (recoveredValue413 != 256) {
                                 recoveredValue422 = (int)(recoveredValue413);
                                 break joinrecoveredValue415;
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue417 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue418 = (recoveredValue413 - 1);
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue417)).writeByte((int)(recoveredValue418));
                                 javax.imageio.stream.ImageOutputStream recoveredValue419 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue419)).writeByte((int)(recoveredValue19));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue420 = 1;
                                 recoveredValue422 = (int)(recoveredValue420);
                                 break joinrecoveredValue415;
                              }
                              }
                              int recoveredValue423 = (arg1 - 1);
                              if (recoveredValue24 != recoveredValue423) {
                                 int recoveredValue424 = (int)(recoveredValue422);
                                 int recoveredValue425 = (int)(recoveredValue414);
                                 int recoveredValue426 = (int)(recoveredValue24);
                                 int recoveredValue427 = (int)(recoveredValue19);
                                 int recoveredValue428 = (int)(recoveredValue26);
                                 recoveredValue10 = recoveredValue424;
                                 recoveredValue11 = recoveredValue425;
                                 recoveredValue12 = recoveredValue426;
                                 recoveredValue13 = recoveredValue427;
                                 recoveredValue14 = recoveredValue428;
                                 continue looprecoveredValue15;
                              } else {
                                 if (recoveredValue414 != -1) {
                                    if (recoveredValue414 < 2) {
                                       if (recoveredValue414 <= -1) {
                                          javax.imageio.stream.ImageOutputStream recoveredValue429 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue429)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue430 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue430)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue431 = (int)(recoveredValue422);
                                          int recoveredValue432 = (int)(recoveredValue414);
                                          int recoveredValue433 = (int)(recoveredValue24);
                                          int recoveredValue434 = (int)(recoveredValue19);
                                          int recoveredValue435 = (int)(recoveredValue26);
                                          int recoveredValue436 = (int)(recoveredValue24);
                                          recoveredValue16 = recoveredValue431;
                                          recoveredValue17 = recoveredValue432;
                                          recoveredValue18 = recoveredValue433;
                                          recoveredValue19 = recoveredValue434;
                                          recoveredValue20 = recoveredValue435;
                                          recoveredValue21 = recoveredValue436;
                                          continue looprecoveredValue22;
                                       } else {
                                          int recoveredValue437 = 0;
                                          int recoveredValue438 = (int)(recoveredValue437);
                                          int recoveredValue439 = (int)(0);
                                          looprecoveredValue440: while (true) {
                                             if (recoveredValue439 > recoveredValue414) {
                                                javax.imageio.stream.ImageOutputStream recoveredValue441 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue441)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue442 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue442)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue443 = (int)(recoveredValue422);
                                                int recoveredValue444 = (int)(recoveredValue414);
                                                int recoveredValue445 = (int)(recoveredValue24);
                                                int recoveredValue446 = (int)(recoveredValue19);
                                                int recoveredValue447 = (int)(recoveredValue26);
                                                int recoveredValue448 = (int)(recoveredValue24);
                                                recoveredValue16 = recoveredValue443;
                                                recoveredValue17 = recoveredValue444;
                                                recoveredValue18 = recoveredValue445;
                                                recoveredValue19 = recoveredValue446;
                                                recoveredValue20 = recoveredValue447;
                                                recoveredValue21 = recoveredValue448;
                                                continue looprecoveredValue22;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue449 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue449)).writeByte((int)(1));
                                                javax.imageio.stream.ImageOutputStream recoveredValue450 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                int recoveredValue451 = recoveredValue438 + (1);
                                                byte recoveredValue452 = recoveredValue9[recoveredValue438];
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue450)).writeByte((int)(recoveredValue452));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue453 = (int)(recoveredValue451);
                                                int recoveredValue454 = (int)(recoveredValue451);
                                                recoveredValue438 = recoveredValue453;
                                                recoveredValue439 = recoveredValue454;
                                                continue looprecoveredValue440;
                                             }
                                          }
                                       }
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue455 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue455)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue456 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue457 = (recoveredValue414 + 1);
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue456)).writeByte((int)(recoveredValue457));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue458 = 0;
                                       int recoveredValue459 = (int)(recoveredValue458);
                                       int recoveredValue460 = (int)(0);
                                       looprecoveredValue461: while (true) {
                                          if (recoveredValue460 > recoveredValue414) {
                                             int recoveredValue462 = (recoveredValue414 + 1);
                                             boolean recoveredValue463 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue462));
                                             joinrecoveredValue464: {
                                       if ((recoveredValue463 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue464;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue466 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue466)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                
                                                break joinrecoveredValue464;
                                             }
                                             }
                                             javax.imageio.stream.ImageOutputStream recoveredValue468 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue468)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue469 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue469)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue470 = (int)(recoveredValue422);
                                             int recoveredValue471 = (int)(recoveredValue414);
                                             int recoveredValue472 = (int)(recoveredValue24);
                                             int recoveredValue473 = (int)(recoveredValue19);
                                             int recoveredValue474 = (int)(recoveredValue26);
                                             int recoveredValue475 = (int)(recoveredValue24);
                                             recoveredValue16 = recoveredValue470;
                                             recoveredValue17 = recoveredValue471;
                                             recoveredValue18 = recoveredValue472;
                                             recoveredValue19 = recoveredValue473;
                                             recoveredValue20 = recoveredValue474;
                                             recoveredValue21 = recoveredValue475;
                                             continue looprecoveredValue22;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue476 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             int recoveredValue477 = recoveredValue459 + (1);
                                             byte recoveredValue478 = recoveredValue9[recoveredValue459];
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue476)).writeByte((int)(recoveredValue478));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             int recoveredValue479 = (int)(recoveredValue477);
                                             int recoveredValue480 = (int)(recoveredValue477);
                                             recoveredValue459 = recoveredValue479;
                                             recoveredValue460 = recoveredValue480;
                                             continue looprecoveredValue461;
                                          }
                                       }
                                    }
                                 } else {
                                    javax.imageio.stream.ImageOutputStream recoveredValue481 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue481)).writeByte((int)(recoveredValue422));
                                    javax.imageio.stream.ImageOutputStream recoveredValue482 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue482)).writeByte((int)(recoveredValue19));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue483 = 1;
                                    javax.imageio.stream.ImageOutputStream recoveredValue484 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue484)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue485 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue485)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue486 = (int)(recoveredValue483);
                                    int recoveredValue487 = (int)(recoveredValue414);
                                    int recoveredValue488 = (int)(recoveredValue24);
                                    int recoveredValue489 = (int)(recoveredValue19);
                                    int recoveredValue490 = (int)(recoveredValue26);
                                    int recoveredValue491 = (int)(recoveredValue24);
                                    recoveredValue16 = recoveredValue486;
                                    recoveredValue17 = recoveredValue487;
                                    recoveredValue18 = recoveredValue488;
                                    recoveredValue19 = recoveredValue489;
                                    recoveredValue20 = recoveredValue490;
                                    recoveredValue21 = recoveredValue491;
                                    continue looprecoveredValue22;
                                 }
                              }
                           } else {
                              javax.imageio.stream.ImageOutputStream recoveredValue492 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue492)).writeByte((int)(1));
                              javax.imageio.stream.ImageOutputStream recoveredValue493 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              int recoveredValue494 = recoveredValue410 + (1);
                              byte recoveredValue495 = recoveredValue9[recoveredValue410];
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue493)).writeByte((int)(recoveredValue495));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue496 = (int)(recoveredValue494);
                              int recoveredValue497 = (int)(recoveredValue494);
                              recoveredValue410 = recoveredValue496;
                              recoveredValue411 = recoveredValue497;
                              continue looprecoveredValue412;
                           }
                        }
                     }
                  } else {
                     javax.imageio.stream.ImageOutputStream recoveredValue498 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue498)).writeByte((int)(0));
                     javax.imageio.stream.ImageOutputStream recoveredValue499 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue499)).writeByte((int)(recoveredValue17));
                     this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                     int recoveredValue500 = 0;
                     int recoveredValue501 = (int)(recoveredValue500);
                     int recoveredValue502 = (int)(0);
                     looprecoveredValue503: while (true) {
                        if (recoveredValue502 >= recoveredValue17) {
                           boolean recoveredValue504 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue17));
                           joinrecoveredValue505: {
                     if ((recoveredValue504 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue505;
                           } else {
                              javax.imageio.stream.ImageOutputStream recoveredValue507 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue507)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                              
                              break joinrecoveredValue505;
                           }
                           }
                           int recoveredValue509 = recoveredValue16 + (1);
                           int recoveredValue510 = -1;
                           int recoveredValue518;
                           joinrecoveredValue511: {
                     if (recoveredValue509 != 256) {
                              recoveredValue518 = (int)(recoveredValue509);
                              break joinrecoveredValue511;
                           } else {
                              javax.imageio.stream.ImageOutputStream recoveredValue513 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              int recoveredValue514 = (recoveredValue509 - 1);
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue513)).writeByte((int)(recoveredValue514));
                              javax.imageio.stream.ImageOutputStream recoveredValue515 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue515)).writeByte((int)(recoveredValue19));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue516 = 1;
                              recoveredValue518 = (int)(recoveredValue516);
                              break joinrecoveredValue511;
                           }
                           }
                           int recoveredValue519 = (arg1 - 1);
                           if (recoveredValue24 != recoveredValue519) {
                              int recoveredValue520 = (int)(recoveredValue518);
                              int recoveredValue521 = (int)(recoveredValue510);
                              int recoveredValue522 = (int)(recoveredValue24);
                              int recoveredValue523 = (int)(recoveredValue19);
                              int recoveredValue524 = (int)(recoveredValue26);
                              recoveredValue10 = recoveredValue520;
                              recoveredValue11 = recoveredValue521;
                              recoveredValue12 = recoveredValue522;
                              recoveredValue13 = recoveredValue523;
                              recoveredValue14 = recoveredValue524;
                              continue looprecoveredValue15;
                           } else {
                              if (recoveredValue510 != -1) {
                                 if (recoveredValue510 < 2) {
                                    if (recoveredValue510 <= -1) {
                                       javax.imageio.stream.ImageOutputStream recoveredValue525 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue525)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue526 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue526)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue527 = (int)(recoveredValue518);
                                       int recoveredValue528 = (int)(recoveredValue510);
                                       int recoveredValue529 = (int)(recoveredValue24);
                                       int recoveredValue530 = (int)(recoveredValue19);
                                       int recoveredValue531 = (int)(recoveredValue26);
                                       int recoveredValue532 = (int)(recoveredValue24);
                                       recoveredValue16 = recoveredValue527;
                                       recoveredValue17 = recoveredValue528;
                                       recoveredValue18 = recoveredValue529;
                                       recoveredValue19 = recoveredValue530;
                                       recoveredValue20 = recoveredValue531;
                                       recoveredValue21 = recoveredValue532;
                                       continue looprecoveredValue22;
                                    } else {
                                       int recoveredValue533 = 0;
                                       int recoveredValue534 = (int)(recoveredValue533);
                                       int recoveredValue535 = (int)(0);
                                       looprecoveredValue536: while (true) {
                                          if (recoveredValue535 > recoveredValue510) {
                                             javax.imageio.stream.ImageOutputStream recoveredValue537 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue537)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue538 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue538)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue539 = (int)(recoveredValue518);
                                             int recoveredValue540 = (int)(recoveredValue510);
                                             int recoveredValue541 = (int)(recoveredValue24);
                                             int recoveredValue542 = (int)(recoveredValue19);
                                             int recoveredValue543 = (int)(recoveredValue26);
                                             int recoveredValue544 = (int)(recoveredValue24);
                                             recoveredValue16 = recoveredValue539;
                                             recoveredValue17 = recoveredValue540;
                                             recoveredValue18 = recoveredValue541;
                                             recoveredValue19 = recoveredValue542;
                                             recoveredValue20 = recoveredValue543;
                                             recoveredValue21 = recoveredValue544;
                                             continue looprecoveredValue22;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue545 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue545)).writeByte((int)(1));
                                             javax.imageio.stream.ImageOutputStream recoveredValue546 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             int recoveredValue547 = recoveredValue534 + (1);
                                             byte recoveredValue548 = recoveredValue9[recoveredValue534];
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue546)).writeByte((int)(recoveredValue548));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue549 = (int)(recoveredValue547);
                                             int recoveredValue550 = (int)(recoveredValue547);
                                             recoveredValue534 = recoveredValue549;
                                             recoveredValue535 = recoveredValue550;
                                             continue looprecoveredValue536;
                                          }
                                       }
                                    }
                                 } else {
                                    javax.imageio.stream.ImageOutputStream recoveredValue551 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue551)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue552 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    int recoveredValue553 = (recoveredValue510 + 1);
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue552)).writeByte((int)(recoveredValue553));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue554 = 0;
                                    int recoveredValue555 = (int)(recoveredValue554);
                                    int recoveredValue556 = (int)(0);
                                    looprecoveredValue557: while (true) {
                                       if (recoveredValue556 > recoveredValue510) {
                                          int recoveredValue558 = (recoveredValue510 + 1);
                                          boolean recoveredValue559 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue558));
                                          joinrecoveredValue560: {
                                    if ((recoveredValue559 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue560;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue562 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue562)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             
                                             break joinrecoveredValue560;
                                          }
                                          }
                                          javax.imageio.stream.ImageOutputStream recoveredValue564 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue564)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue565 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue565)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue566 = (int)(recoveredValue518);
                                          int recoveredValue567 = (int)(recoveredValue510);
                                          int recoveredValue568 = (int)(recoveredValue24);
                                          int recoveredValue569 = (int)(recoveredValue19);
                                          int recoveredValue570 = (int)(recoveredValue26);
                                          int recoveredValue571 = (int)(recoveredValue24);
                                          recoveredValue16 = recoveredValue566;
                                          recoveredValue17 = recoveredValue567;
                                          recoveredValue18 = recoveredValue568;
                                          recoveredValue19 = recoveredValue569;
                                          recoveredValue20 = recoveredValue570;
                                          recoveredValue21 = recoveredValue571;
                                          continue looprecoveredValue22;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue572 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue573 = recoveredValue555 + (1);
                                          byte recoveredValue574 = recoveredValue9[recoveredValue555];
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue572)).writeByte((int)(recoveredValue574));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          int recoveredValue575 = (int)(recoveredValue573);
                                          int recoveredValue576 = (int)(recoveredValue573);
                                          recoveredValue555 = recoveredValue575;
                                          recoveredValue556 = recoveredValue576;
                                          continue looprecoveredValue557;
                                       }
                                    }
                                 }
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue577 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue577)).writeByte((int)(recoveredValue518));
                                 javax.imageio.stream.ImageOutputStream recoveredValue578 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue578)).writeByte((int)(recoveredValue19));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue579 = 1;
                                 javax.imageio.stream.ImageOutputStream recoveredValue580 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue580)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue581 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue581)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue582 = (int)(recoveredValue579);
                                 int recoveredValue583 = (int)(recoveredValue510);
                                 int recoveredValue584 = (int)(recoveredValue24);
                                 int recoveredValue585 = (int)(recoveredValue19);
                                 int recoveredValue586 = (int)(recoveredValue26);
                                 int recoveredValue587 = (int)(recoveredValue24);
                                 recoveredValue16 = recoveredValue582;
                                 recoveredValue17 = recoveredValue583;
                                 recoveredValue18 = recoveredValue584;
                                 recoveredValue19 = recoveredValue585;
                                 recoveredValue20 = recoveredValue586;
                                 recoveredValue21 = recoveredValue587;
                                 continue looprecoveredValue22;
                              }
                           }
                        } else {
                           javax.imageio.stream.ImageOutputStream recoveredValue588 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           int recoveredValue589 = recoveredValue501 + (1);
                           byte recoveredValue590 = recoveredValue9[recoveredValue501];
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue588)).writeByte((int)(recoveredValue590));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                           int recoveredValue591 = (int)(recoveredValue589);
                           int recoveredValue592 = (int)(recoveredValue589);
                           recoveredValue501 = recoveredValue591;
                           recoveredValue502 = recoveredValue592;
                           continue looprecoveredValue503;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2013__u2021__uFEFF__u2014_(byte[] arg0, int arg1) throws java.io.IOException {
      int recoveredValue0 = 2;
      int recoveredValue1 = -1;
      int recoveredValue2 = -1;
      int recoveredValue3 = 0;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = 0;
      byte[] recoveredValue9 = new byte[256];
      int recoveredValue10 = recoveredValue2 + (1);
      byte[] recoveredValue11 = recoveredValue9;
      int recoveredValue12 = recoveredValue10 + (1);
      byte recoveredValue13 = arg0[recoveredValue10];
      byte recoveredValue14 = recoveredValue13;
      byte recoveredValue15 = arg0[recoveredValue12];
      byte recoveredValue16 = recoveredValue15;
      int recoveredValue17 = (int)(recoveredValue0);
      int recoveredValue18 = (int)(recoveredValue1);
      int recoveredValue19 = (int)(recoveredValue12);
      int recoveredValue20 = (int)(recoveredValue3);
      int recoveredValue21 = (int)(recoveredValue4);
      int recoveredValue22 = (int)(recoveredValue14);
      int recoveredValue23 = (int)(recoveredValue16);
      int recoveredValue24 = (int)(recoveredValue7);
      int recoveredValue25 = (int)(recoveredValue8);
      looprecoveredValue26: while (true) {
         int recoveredValue27 = (int)(recoveredValue17);
         int recoveredValue28 = (int)(recoveredValue18);
         int recoveredValue29 = (int)(recoveredValue19);
         int recoveredValue30 = (int)(recoveredValue20);
         int recoveredValue31 = (int)(recoveredValue21);
         int recoveredValue32 = (int)(recoveredValue22);
         int recoveredValue33 = (int)(recoveredValue23);
         int recoveredValue34 = (int)(recoveredValue24);
         int recoveredValue35 = (int)(recoveredValue25);
         int recoveredValue36 = (int)(recoveredValue19);
         looprecoveredValue37: while (true) {
            int recoveredValue38 = (arg1 - 2);
            if (recoveredValue36 >= recoveredValue38) {
               return;
            } else {
               int recoveredValue39 = recoveredValue29 + (1);
               int recoveredValue40 = recoveredValue39 + (1);
               byte recoveredValue41 = arg0[recoveredValue39];
               byte recoveredValue42 = recoveredValue41;
               byte recoveredValue43 = arg0[recoveredValue40];
               byte recoveredValue44 = recoveredValue43;
               if (recoveredValue42 != recoveredValue32) {
                  if (recoveredValue27 <= 2) {
                     if (recoveredValue28 >= 0) {
                        if (recoveredValue28 >= 253) {
                           javax.imageio.stream.ImageOutputStream recoveredValue45 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue45)).writeByte((int)(0));
                           javax.imageio.stream.ImageOutputStream recoveredValue46 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           int recoveredValue47 = (recoveredValue28 + 1);
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue46)).writeByte((int)(recoveredValue47));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                           int recoveredValue48 = 0;
                           int recoveredValue49 = (int)(recoveredValue30);
                           int recoveredValue50 = (int)(recoveredValue48);
                           int recoveredValue51 = (int)(0);
                           looprecoveredValue52: while (true) {
                              if (recoveredValue51 >= recoveredValue28) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue53 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue53)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                 int recoveredValue54 = -1;
                                 byte recoveredValue55 = recoveredValue42;
                                 byte recoveredValue56 = recoveredValue44;
                                 int recoveredValue57 = 2;
                                 int recoveredValue58 = (arg1 - 2);
                                 if (recoveredValue40 < recoveredValue58) {
                                    int recoveredValue59 = (int)(recoveredValue57);
                                    int recoveredValue60 = (int)(recoveredValue54);
                                    int recoveredValue61 = (int)(recoveredValue40);
                                    int recoveredValue62 = (int)(recoveredValue49);
                                    int recoveredValue63 = (int)(recoveredValue31);
                                    int recoveredValue64 = (int)(recoveredValue55);
                                    int recoveredValue65 = (int)(recoveredValue56);
                                    int recoveredValue66 = (int)(recoveredValue42);
                                    int recoveredValue67 = (int)(recoveredValue44);
                                    recoveredValue17 = recoveredValue59;
                                    recoveredValue18 = recoveredValue60;
                                    recoveredValue19 = recoveredValue61;
                                    recoveredValue20 = recoveredValue62;
                                    recoveredValue21 = recoveredValue63;
                                    recoveredValue22 = recoveredValue64;
                                    recoveredValue23 = recoveredValue65;
                                    recoveredValue24 = recoveredValue66;
                                    recoveredValue25 = recoveredValue67;
                                    continue looprecoveredValue26;
                                 } else {
                                    if (recoveredValue54 != -1) {
                                       if (recoveredValue54 <= -1) {
                                          javax.imageio.stream.ImageOutputStream recoveredValue68 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue68)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue69 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue69)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue70 = (int)(recoveredValue57);
                                          int recoveredValue71 = (int)(recoveredValue54);
                                          int recoveredValue72 = (int)(recoveredValue40);
                                          int recoveredValue73 = (int)(recoveredValue49);
                                          int recoveredValue74 = (int)(recoveredValue31);
                                          int recoveredValue75 = (int)(recoveredValue55);
                                          int recoveredValue76 = (int)(recoveredValue56);
                                          int recoveredValue77 = (int)(recoveredValue42);
                                          int recoveredValue78 = (int)(recoveredValue44);
                                          int recoveredValue79 = (int)(recoveredValue40);
                                          recoveredValue27 = recoveredValue70;
                                          recoveredValue28 = recoveredValue71;
                                          recoveredValue29 = recoveredValue72;
                                          recoveredValue30 = recoveredValue73;
                                          recoveredValue31 = recoveredValue74;
                                          recoveredValue32 = recoveredValue75;
                                          recoveredValue33 = recoveredValue76;
                                          recoveredValue34 = recoveredValue77;
                                          recoveredValue35 = recoveredValue78;
                                          recoveredValue36 = recoveredValue79;
                                          continue looprecoveredValue37;
                                       } else {
                                          int recoveredValue80 = (arg1 - 2);
                                          int recoveredValue87;
                                          int recoveredValue88;
                                          joinrecoveredValue81: {
                                    if (recoveredValue40 != recoveredValue80) {
                                             recoveredValue87 = (int)(recoveredValue54);
                                    recoveredValue88 = (int)(recoveredValue40);
                                             break joinrecoveredValue81;
                                          } else {
                                             int recoveredValue83 = recoveredValue54 + (1);
                                             int recoveredValue84 = recoveredValue40 + (1);
                                             byte recoveredValue85 = arg0[recoveredValue84];
                                             recoveredValue11[recoveredValue83] = recoveredValue85;
                                             recoveredValue87 = (int)(recoveredValue83);
                                    recoveredValue88 = (int)(recoveredValue84);
                                             break joinrecoveredValue81;
                                          }
                                          }
                                          if (recoveredValue87 < 2) {
                                             switch (recoveredValue87) {
                                                case 0: {
                                                com.spire.presentation.packages.spronfa recoveredValue89 = (com.spire.presentation.packages.spronfa)(this);
                                                looprecoveredValue90: while (true) {
                                                   if (0 != 0) {
                                                      com.spire.presentation.packages.spronfa recoveredValue91 = (com.spire.presentation.packages.spronfa)(recoveredValue89);
                                                      recoveredValue89 = recoveredValue91;
                                                      continue looprecoveredValue90;
                                                   } else {
                                                      javax.imageio.stream.ImageOutputStream recoveredValue92 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue92)).writeByte((int)(1));
                                                      byte recoveredValue93 = recoveredValue11[0];
                                                      int recoveredValue94 = (recoveredValue93 << 4);
                                                      int recoveredValue95 = (recoveredValue94 | 0);
                                                      int recoveredValue96 = recoveredValue95;
                                                      javax.imageio.stream.ImageOutputStream recoveredValue97 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue97)).writeByte((int)(recoveredValue96));
                                                      recoveredValue89.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                      javax.imageio.stream.ImageOutputStream recoveredValue98 = ((com.spire.presentation.packages.spronfa)(recoveredValue89)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue98)).writeByte((int)(0));
                                                      javax.imageio.stream.ImageOutputStream recoveredValue99 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue99)).writeByte((int)(0));
                                                      this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                      int recoveredValue100 = (int)(recoveredValue57);
                                                      int recoveredValue101 = (int)(recoveredValue87);
                                                      int recoveredValue102 = (int)(recoveredValue88);
                                                      int recoveredValue103 = (int)(recoveredValue49);
                                                      int recoveredValue104 = (int)(recoveredValue31);
                                                      int recoveredValue105 = (int)(recoveredValue55);
                                                      int recoveredValue106 = (int)(recoveredValue56);
                                                      int recoveredValue107 = (int)(recoveredValue42);
                                                      int recoveredValue108 = (int)(recoveredValue44);
                                                      int recoveredValue109 = (int)(recoveredValue88);
                                                      recoveredValue27 = recoveredValue100;
                                                      recoveredValue28 = recoveredValue101;
                                                      recoveredValue29 = recoveredValue102;
                                                      recoveredValue30 = recoveredValue103;
                                                      recoveredValue31 = recoveredValue104;
                                                      recoveredValue32 = recoveredValue105;
                                                      recoveredValue33 = recoveredValue106;
                                                      recoveredValue34 = recoveredValue107;
                                                      recoveredValue35 = recoveredValue108;
                                                      recoveredValue36 = recoveredValue109;
                                                      continue looprecoveredValue37;
                                                   }
                                                }
                                                }
                                                case 1: {
                                                javax.imageio.stream.ImageOutputStream recoveredValue110 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue110)).writeByte((int)(2));
                                                byte recoveredValue111 = recoveredValue11[0];
                                                int recoveredValue112 = (recoveredValue111 << 4);
                                                byte recoveredValue113 = recoveredValue11[1];
                                                int recoveredValue114 = (recoveredValue112 | recoveredValue113);
                                                int recoveredValue115 = recoveredValue114;
                                                javax.imageio.stream.ImageOutputStream recoveredValue116 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue116)).writeByte((int)(recoveredValue115));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                javax.imageio.stream.ImageOutputStream recoveredValue117 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue117)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue118 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue118)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue119 = (int)(recoveredValue57);
                                                int recoveredValue120 = (int)(recoveredValue87);
                                                int recoveredValue121 = (int)(recoveredValue88);
                                                int recoveredValue122 = (int)(recoveredValue115);
                                                int recoveredValue123 = (int)(recoveredValue31);
                                                int recoveredValue124 = (int)(recoveredValue55);
                                                int recoveredValue125 = (int)(recoveredValue56);
                                                int recoveredValue126 = (int)(recoveredValue42);
                                                int recoveredValue127 = (int)(recoveredValue44);
                                                int recoveredValue128 = (int)(recoveredValue88);
                                                recoveredValue27 = recoveredValue119;
                                                recoveredValue28 = recoveredValue120;
                                                recoveredValue29 = recoveredValue121;
                                                recoveredValue30 = recoveredValue122;
                                                recoveredValue31 = recoveredValue123;
                                                recoveredValue32 = recoveredValue124;
                                                recoveredValue33 = recoveredValue125;
                                                recoveredValue34 = recoveredValue126;
                                                recoveredValue35 = recoveredValue127;
                                                recoveredValue36 = recoveredValue128;
                                                continue looprecoveredValue37;
                                                }
                                                default: {
                                                javax.imageio.stream.ImageOutputStream recoveredValue129 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue129)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue130 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue130)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue131 = (int)(recoveredValue57);
                                                int recoveredValue132 = (int)(recoveredValue87);
                                                int recoveredValue133 = (int)(recoveredValue88);
                                                int recoveredValue134 = (int)(recoveredValue49);
                                                int recoveredValue135 = (int)(recoveredValue31);
                                                int recoveredValue136 = (int)(recoveredValue55);
                                                int recoveredValue137 = (int)(recoveredValue56);
                                                int recoveredValue138 = (int)(recoveredValue42);
                                                int recoveredValue139 = (int)(recoveredValue44);
                                                int recoveredValue140 = (int)(recoveredValue88);
                                                recoveredValue27 = recoveredValue131;
                                                recoveredValue28 = recoveredValue132;
                                                recoveredValue29 = recoveredValue133;
                                                recoveredValue30 = recoveredValue134;
                                                recoveredValue31 = recoveredValue135;
                                                recoveredValue32 = recoveredValue136;
                                                recoveredValue33 = recoveredValue137;
                                                recoveredValue34 = recoveredValue138;
                                                recoveredValue35 = recoveredValue139;
                                                recoveredValue36 = recoveredValue140;
                                                continue looprecoveredValue37;
                                                }
                                             }
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue141 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue141)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue142 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             int recoveredValue143 = (recoveredValue87 + 1);
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue142)).writeByte((int)(recoveredValue143));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue144 = 0;
                                             int recoveredValue145 = (int)(recoveredValue49);
                                             int recoveredValue146 = (int)(recoveredValue144);
                                             int recoveredValue147 = (int)(0);
                                             looprecoveredValue148: while (true) {
                                                if (recoveredValue147 >= recoveredValue87) {
                                                   int recoveredValue149 = (recoveredValue87 + 1);
                                                   boolean recoveredValue150 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue149));
                                                   int recoveredValue159;
                                                   joinrecoveredValue151: {
                                             if ((recoveredValue150 ? 1 : 0) != 0) {
                                                      recoveredValue159 = (int)(recoveredValue31);
                                                      break joinrecoveredValue151;
                                                   } else {
                                                      byte recoveredValue153 = recoveredValue11[recoveredValue87];
                                                      int recoveredValue154 = (recoveredValue153 << 4);
                                                      int recoveredValue155 = (recoveredValue154 | 0);
                                                      int recoveredValue156 = recoveredValue155;
                                                      javax.imageio.stream.ImageOutputStream recoveredValue157 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue157)).writeByte((int)(recoveredValue156));
                                                      this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                      recoveredValue159 = (int)(recoveredValue156);
                                                      break joinrecoveredValue151;
                                                   }
                                                   }
                                                   int recoveredValue160 = (recoveredValue87 + 1);
                                                   int recoveredValue161 = (recoveredValue160 / 2);
                                                   double recoveredValue162 = (double)(recoveredValue161);
                                                   double recoveredValue163 = java.lang.Math.ceil((double)(recoveredValue162));
                                                   int recoveredValue164 = (int)(recoveredValue163);
                                                   boolean recoveredValue165 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue164));
                                                   joinrecoveredValue166: {
                                             if ((recoveredValue165 ? 1 : 0) != 0) {
                                                      
                                                      break joinrecoveredValue166;
                                                   } else {
                                                      javax.imageio.stream.ImageOutputStream recoveredValue168 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue168)).writeByte((int)(0));
                                                      this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                      
                                                      break joinrecoveredValue166;
                                                   }
                                                   }
                                                   javax.imageio.stream.ImageOutputStream recoveredValue170 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue170)).writeByte((int)(0));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue171 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue171)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   int recoveredValue172 = (int)(recoveredValue57);
                                                   int recoveredValue173 = (int)(recoveredValue87);
                                                   int recoveredValue174 = (int)(recoveredValue88);
                                                   int recoveredValue175 = (int)(recoveredValue145);
                                                   int recoveredValue176 = (int)(recoveredValue159);
                                                   int recoveredValue177 = (int)(recoveredValue55);
                                                   int recoveredValue178 = (int)(recoveredValue56);
                                                   int recoveredValue179 = (int)(recoveredValue42);
                                                   int recoveredValue180 = (int)(recoveredValue44);
                                                   int recoveredValue181 = (int)(recoveredValue88);
                                                   recoveredValue27 = recoveredValue172;
                                                   recoveredValue28 = recoveredValue173;
                                                   recoveredValue29 = recoveredValue174;
                                                   recoveredValue30 = recoveredValue175;
                                                   recoveredValue31 = recoveredValue176;
                                                   recoveredValue32 = recoveredValue177;
                                                   recoveredValue33 = recoveredValue178;
                                                   recoveredValue34 = recoveredValue179;
                                                   recoveredValue35 = recoveredValue180;
                                                   recoveredValue36 = recoveredValue181;
                                                   continue looprecoveredValue37;
                                                } else {
                                                   byte recoveredValue182 = recoveredValue11[recoveredValue146];
                                                   int recoveredValue183 = (recoveredValue182 << 4);
                                                   int recoveredValue184 = (recoveredValue146 + 1);
                                                   byte recoveredValue185 = recoveredValue11[recoveredValue184];
                                                   int recoveredValue186 = (recoveredValue183 | recoveredValue185);
                                                   int recoveredValue187 = recoveredValue186;
                                                   javax.imageio.stream.ImageOutputStream recoveredValue188 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   int recoveredValue189 = recoveredValue146 + (2);
                                                   byte recoveredValue190 = (byte)(recoveredValue187);
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue188)).writeByte((int)(recoveredValue190));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                   int recoveredValue191 = (int)(recoveredValue187);
                                                   int recoveredValue192 = (int)(recoveredValue189);
                                                   int recoveredValue193 = (int)(recoveredValue189);
                                                   recoveredValue145 = recoveredValue191;
                                                   recoveredValue146 = recoveredValue192;
                                                   recoveredValue147 = recoveredValue193;
                                                   continue looprecoveredValue148;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       if (recoveredValue57 < 2) {
                                          if (recoveredValue54 <= -1) {
                                             javax.imageio.stream.ImageOutputStream recoveredValue194 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue194)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue195 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue195)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue196 = (int)(recoveredValue57);
                                             int recoveredValue197 = (int)(recoveredValue54);
                                             int recoveredValue198 = (int)(recoveredValue40);
                                             int recoveredValue199 = (int)(recoveredValue49);
                                             int recoveredValue200 = (int)(recoveredValue31);
                                             int recoveredValue201 = (int)(recoveredValue55);
                                             int recoveredValue202 = (int)(recoveredValue56);
                                             int recoveredValue203 = (int)(recoveredValue42);
                                             int recoveredValue204 = (int)(recoveredValue44);
                                             int recoveredValue205 = (int)(recoveredValue40);
                                             recoveredValue27 = recoveredValue196;
                                             recoveredValue28 = recoveredValue197;
                                             recoveredValue29 = recoveredValue198;
                                             recoveredValue30 = recoveredValue199;
                                             recoveredValue31 = recoveredValue200;
                                             recoveredValue32 = recoveredValue201;
                                             recoveredValue33 = recoveredValue202;
                                             recoveredValue34 = recoveredValue203;
                                             recoveredValue35 = recoveredValue204;
                                             recoveredValue36 = recoveredValue205;
                                             continue looprecoveredValue37;
                                          } else {
                                             int recoveredValue206 = (arg1 - 2);
                                             int recoveredValue213;
                                             int recoveredValue214;
                                             joinrecoveredValue207: {
                                       if (recoveredValue40 != recoveredValue206) {
                                                recoveredValue213 = (int)(recoveredValue54);
                                       recoveredValue214 = (int)(recoveredValue40);
                                                break joinrecoveredValue207;
                                             } else {
                                                int recoveredValue209 = recoveredValue54 + (1);
                                                int recoveredValue210 = recoveredValue40 + (1);
                                                byte recoveredValue211 = arg0[recoveredValue210];
                                                recoveredValue11[recoveredValue209] = recoveredValue211;
                                                recoveredValue213 = (int)(recoveredValue209);
                                       recoveredValue214 = (int)(recoveredValue210);
                                                break joinrecoveredValue207;
                                             }
                                             }
                                             if (recoveredValue213 < 2) {
                                                switch (recoveredValue213) {
                                                   case 0: {
                                                   com.spire.presentation.packages.spronfa recoveredValue215 = (com.spire.presentation.packages.spronfa)(this);
                                                   looprecoveredValue216: while (true) {
                                                      if (0 != 0) {
                                                         com.spire.presentation.packages.spronfa recoveredValue217 = (com.spire.presentation.packages.spronfa)(recoveredValue215);
                                                         recoveredValue215 = recoveredValue217;
                                                         continue looprecoveredValue216;
                                                      } else {
                                                         javax.imageio.stream.ImageOutputStream recoveredValue218 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                         ((javax.imageio.stream.ImageOutputStream)(recoveredValue218)).writeByte((int)(1));
                                                         byte recoveredValue219 = recoveredValue11[0];
                                                         int recoveredValue220 = (recoveredValue219 << 4);
                                                         int recoveredValue221 = (recoveredValue220 | 0);
                                                         int recoveredValue222 = recoveredValue221;
                                                         javax.imageio.stream.ImageOutputStream recoveredValue223 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                         ((javax.imageio.stream.ImageOutputStream)(recoveredValue223)).writeByte((int)(recoveredValue222));
                                                         recoveredValue215.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                         javax.imageio.stream.ImageOutputStream recoveredValue224 = ((com.spire.presentation.packages.spronfa)(recoveredValue215)).spr_u2019_;
                                                         ((javax.imageio.stream.ImageOutputStream)(recoveredValue224)).writeByte((int)(0));
                                                         javax.imageio.stream.ImageOutputStream recoveredValue225 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                         ((javax.imageio.stream.ImageOutputStream)(recoveredValue225)).writeByte((int)(0));
                                                         this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                         int recoveredValue226 = (int)(recoveredValue57);
                                                         int recoveredValue227 = (int)(recoveredValue213);
                                                         int recoveredValue228 = (int)(recoveredValue214);
                                                         int recoveredValue229 = (int)(recoveredValue49);
                                                         int recoveredValue230 = (int)(recoveredValue31);
                                                         int recoveredValue231 = (int)(recoveredValue55);
                                                         int recoveredValue232 = (int)(recoveredValue56);
                                                         int recoveredValue233 = (int)(recoveredValue42);
                                                         int recoveredValue234 = (int)(recoveredValue44);
                                                         int recoveredValue235 = (int)(recoveredValue214);
                                                         recoveredValue27 = recoveredValue226;
                                                         recoveredValue28 = recoveredValue227;
                                                         recoveredValue29 = recoveredValue228;
                                                         recoveredValue30 = recoveredValue229;
                                                         recoveredValue31 = recoveredValue230;
                                                         recoveredValue32 = recoveredValue231;
                                                         recoveredValue33 = recoveredValue232;
                                                         recoveredValue34 = recoveredValue233;
                                                         recoveredValue35 = recoveredValue234;
                                                         recoveredValue36 = recoveredValue235;
                                                         continue looprecoveredValue37;
                                                      }
                                                   }
                                                   }
                                                   case 1: {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue236 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue236)).writeByte((int)(2));
                                                   byte recoveredValue237 = recoveredValue11[0];
                                                   int recoveredValue238 = (recoveredValue237 << 4);
                                                   byte recoveredValue239 = recoveredValue11[1];
                                                   int recoveredValue240 = (recoveredValue238 | recoveredValue239);
                                                   int recoveredValue241 = recoveredValue240;
                                                   javax.imageio.stream.ImageOutputStream recoveredValue242 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue242)).writeByte((int)(recoveredValue241));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue243 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue243)).writeByte((int)(0));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue244 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue244)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   int recoveredValue245 = (int)(recoveredValue57);
                                                   int recoveredValue246 = (int)(recoveredValue213);
                                                   int recoveredValue247 = (int)(recoveredValue214);
                                                   int recoveredValue248 = (int)(recoveredValue241);
                                                   int recoveredValue249 = (int)(recoveredValue31);
                                                   int recoveredValue250 = (int)(recoveredValue55);
                                                   int recoveredValue251 = (int)(recoveredValue56);
                                                   int recoveredValue252 = (int)(recoveredValue42);
                                                   int recoveredValue253 = (int)(recoveredValue44);
                                                   int recoveredValue254 = (int)(recoveredValue214);
                                                   recoveredValue27 = recoveredValue245;
                                                   recoveredValue28 = recoveredValue246;
                                                   recoveredValue29 = recoveredValue247;
                                                   recoveredValue30 = recoveredValue248;
                                                   recoveredValue31 = recoveredValue249;
                                                   recoveredValue32 = recoveredValue250;
                                                   recoveredValue33 = recoveredValue251;
                                                   recoveredValue34 = recoveredValue252;
                                                   recoveredValue35 = recoveredValue253;
                                                   recoveredValue36 = recoveredValue254;
                                                   continue looprecoveredValue37;
                                                   }
                                                   default: {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue255 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue255)).writeByte((int)(0));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue256 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue256)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   int recoveredValue257 = (int)(recoveredValue57);
                                                   int recoveredValue258 = (int)(recoveredValue213);
                                                   int recoveredValue259 = (int)(recoveredValue214);
                                                   int recoveredValue260 = (int)(recoveredValue49);
                                                   int recoveredValue261 = (int)(recoveredValue31);
                                                   int recoveredValue262 = (int)(recoveredValue55);
                                                   int recoveredValue263 = (int)(recoveredValue56);
                                                   int recoveredValue264 = (int)(recoveredValue42);
                                                   int recoveredValue265 = (int)(recoveredValue44);
                                                   int recoveredValue266 = (int)(recoveredValue214);
                                                   recoveredValue27 = recoveredValue257;
                                                   recoveredValue28 = recoveredValue258;
                                                   recoveredValue29 = recoveredValue259;
                                                   recoveredValue30 = recoveredValue260;
                                                   recoveredValue31 = recoveredValue261;
                                                   recoveredValue32 = recoveredValue262;
                                                   recoveredValue33 = recoveredValue263;
                                                   recoveredValue34 = recoveredValue264;
                                                   recoveredValue35 = recoveredValue265;
                                                   recoveredValue36 = recoveredValue266;
                                                   continue looprecoveredValue37;
                                                   }
                                                }
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue267 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue267)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue268 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                int recoveredValue269 = (recoveredValue213 + 1);
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue268)).writeByte((int)(recoveredValue269));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue270 = 0;
                                                int recoveredValue271 = (int)(recoveredValue49);
                                                int recoveredValue272 = (int)(recoveredValue270);
                                                int recoveredValue273 = (int)(0);
                                                looprecoveredValue274: while (true) {
                                                   if (recoveredValue273 >= recoveredValue213) {
                                                      int recoveredValue275 = (recoveredValue213 + 1);
                                                      boolean recoveredValue276 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue275));
                                                      int recoveredValue285;
                                                      joinrecoveredValue277: {
                                                if ((recoveredValue276 ? 1 : 0) != 0) {
                                                         recoveredValue285 = (int)(recoveredValue31);
                                                         break joinrecoveredValue277;
                                                      } else {
                                                         byte recoveredValue279 = recoveredValue11[recoveredValue213];
                                                         int recoveredValue280 = (recoveredValue279 << 4);
                                                         int recoveredValue281 = (recoveredValue280 | 0);
                                                         int recoveredValue282 = recoveredValue281;
                                                         javax.imageio.stream.ImageOutputStream recoveredValue283 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                         ((javax.imageio.stream.ImageOutputStream)(recoveredValue283)).writeByte((int)(recoveredValue282));
                                                         this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                         recoveredValue285 = (int)(recoveredValue282);
                                                         break joinrecoveredValue277;
                                                      }
                                                      }
                                                      int recoveredValue286 = (recoveredValue213 + 1);
                                                      int recoveredValue287 = (recoveredValue286 / 2);
                                                      double recoveredValue288 = (double)(recoveredValue287);
                                                      double recoveredValue289 = java.lang.Math.ceil((double)(recoveredValue288));
                                                      int recoveredValue290 = (int)(recoveredValue289);
                                                      boolean recoveredValue291 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue290));
                                                      joinrecoveredValue292: {
                                                if ((recoveredValue291 ? 1 : 0) != 0) {
                                                         
                                                         break joinrecoveredValue292;
                                                      } else {
                                                         javax.imageio.stream.ImageOutputStream recoveredValue294 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                         ((javax.imageio.stream.ImageOutputStream)(recoveredValue294)).writeByte((int)(0));
                                                         this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                         
                                                         break joinrecoveredValue292;
                                                      }
                                                      }
                                                      javax.imageio.stream.ImageOutputStream recoveredValue296 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue296)).writeByte((int)(0));
                                                      javax.imageio.stream.ImageOutputStream recoveredValue297 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue297)).writeByte((int)(0));
                                                      this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                      int recoveredValue298 = (int)(recoveredValue57);
                                                      int recoveredValue299 = (int)(recoveredValue213);
                                                      int recoveredValue300 = (int)(recoveredValue214);
                                                      int recoveredValue301 = (int)(recoveredValue271);
                                                      int recoveredValue302 = (int)(recoveredValue285);
                                                      int recoveredValue303 = (int)(recoveredValue55);
                                                      int recoveredValue304 = (int)(recoveredValue56);
                                                      int recoveredValue305 = (int)(recoveredValue42);
                                                      int recoveredValue306 = (int)(recoveredValue44);
                                                      int recoveredValue307 = (int)(recoveredValue214);
                                                      recoveredValue27 = recoveredValue298;
                                                      recoveredValue28 = recoveredValue299;
                                                      recoveredValue29 = recoveredValue300;
                                                      recoveredValue30 = recoveredValue301;
                                                      recoveredValue31 = recoveredValue302;
                                                      recoveredValue32 = recoveredValue303;
                                                      recoveredValue33 = recoveredValue304;
                                                      recoveredValue34 = recoveredValue305;
                                                      recoveredValue35 = recoveredValue306;
                                                      recoveredValue36 = recoveredValue307;
                                                      continue looprecoveredValue37;
                                                   } else {
                                                      byte recoveredValue308 = recoveredValue11[recoveredValue272];
                                                      int recoveredValue309 = (recoveredValue308 << 4);
                                                      int recoveredValue310 = (recoveredValue272 + 1);
                                                      byte recoveredValue311 = recoveredValue11[recoveredValue310];
                                                      int recoveredValue312 = (recoveredValue309 | recoveredValue311);
                                                      int recoveredValue313 = recoveredValue312;
                                                      javax.imageio.stream.ImageOutputStream recoveredValue314 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                      int recoveredValue315 = recoveredValue272 + (2);
                                                      byte recoveredValue316 = (byte)(recoveredValue313);
                                                      ((javax.imageio.stream.ImageOutputStream)(recoveredValue314)).writeByte((int)(recoveredValue316));
                                                      this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                      int recoveredValue317 = (int)(recoveredValue313);
                                                      int recoveredValue318 = (int)(recoveredValue315);
                                                      int recoveredValue319 = (int)(recoveredValue315);
                                                      recoveredValue271 = recoveredValue317;
                                                      recoveredValue272 = recoveredValue318;
                                                      recoveredValue273 = recoveredValue319;
                                                      continue looprecoveredValue274;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue320 = (arg1 - 2);
                                          int recoveredValue353;
                                          int recoveredValue354;
                                          int recoveredValue355;
                                          joinrecoveredValue321: {
                                    if (recoveredValue40 != recoveredValue320) {
                                             javax.imageio.stream.ImageOutputStream recoveredValue322 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue322)).writeByte((int)(recoveredValue57));
                                             int recoveredValue323 = (recoveredValue55 << 4);
                                             int recoveredValue324 = (recoveredValue323 | recoveredValue56);
                                             int recoveredValue325 = recoveredValue324;
                                             javax.imageio.stream.ImageOutputStream recoveredValue326 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue326)).writeByte((int)(recoveredValue325));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             recoveredValue353 = (int)(recoveredValue57);
                                    recoveredValue354 = (int)(recoveredValue40);
                                    recoveredValue355 = (int)(recoveredValue325);
                                             break joinrecoveredValue321;
                                          } else {
                                             int recoveredValue328 = recoveredValue40 + (1);
                                             byte recoveredValue329 = arg0[recoveredValue328];
                                             if (recoveredValue329 != recoveredValue55) {
                                                int recoveredValue330 = (recoveredValue55 << 4);
                                                int recoveredValue331 = (recoveredValue330 | recoveredValue56);
                                                int recoveredValue332 = recoveredValue331;
                                                javax.imageio.stream.ImageOutputStream recoveredValue333 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue333)).writeByte((int)(recoveredValue57));
                                                javax.imageio.stream.ImageOutputStream recoveredValue334 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue334)).writeByte((int)(recoveredValue332));
                                                javax.imageio.stream.ImageOutputStream recoveredValue335 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue335)).writeByte((int)(1));
                                                byte recoveredValue336 = arg0[recoveredValue328];
                                                int recoveredValue337 = (recoveredValue336 << 4);
                                                int recoveredValue338 = (recoveredValue337 | 0);
                                                int recoveredValue339 = recoveredValue338;
                                                javax.imageio.stream.ImageOutputStream recoveredValue340 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue340)).writeByte((int)(recoveredValue339));
                                                byte recoveredValue341 = arg0[recoveredValue328];
                                                int recoveredValue342 = (recoveredValue341 << 4);
                                                int recoveredValue343 = (recoveredValue342 | 0);
                                                int recoveredValue344 = recoveredValue343;
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(4));
                                                recoveredValue353 = (int)(recoveredValue57);
                                    recoveredValue354 = (int)(recoveredValue328);
                                    recoveredValue355 = (int)(recoveredValue339);
                                                break joinrecoveredValue321;
                                             } else {
                                                int recoveredValue346 = (recoveredValue55 << 4);
                                                int recoveredValue347 = recoveredValue57 + (1);
                                                int recoveredValue348 = (recoveredValue346 | recoveredValue56);
                                                int recoveredValue349 = recoveredValue348;
                                                javax.imageio.stream.ImageOutputStream recoveredValue350 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue350)).writeByte((int)(recoveredValue347));
                                                javax.imageio.stream.ImageOutputStream recoveredValue351 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue351)).writeByte((int)(recoveredValue349));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                recoveredValue353 = (int)(recoveredValue347);
                                    recoveredValue354 = (int)(recoveredValue328);
                                    recoveredValue355 = (int)(recoveredValue349);
                                                break joinrecoveredValue321;
                                             }
                                          }
                                          }
                                          javax.imageio.stream.ImageOutputStream recoveredValue356 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue356)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue357 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue357)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue358 = (int)(recoveredValue353);
                                          int recoveredValue359 = (int)(recoveredValue54);
                                          int recoveredValue360 = (int)(recoveredValue354);
                                          int recoveredValue361 = (int)(recoveredValue355);
                                          int recoveredValue362 = (int)(recoveredValue31);
                                          int recoveredValue363 = (int)(recoveredValue55);
                                          int recoveredValue364 = (int)(recoveredValue56);
                                          int recoveredValue365 = (int)(recoveredValue42);
                                          int recoveredValue366 = (int)(recoveredValue44);
                                          int recoveredValue367 = (int)(recoveredValue354);
                                          recoveredValue27 = recoveredValue358;
                                          recoveredValue28 = recoveredValue359;
                                          recoveredValue29 = recoveredValue360;
                                          recoveredValue30 = recoveredValue361;
                                          recoveredValue31 = recoveredValue362;
                                          recoveredValue32 = recoveredValue363;
                                          recoveredValue33 = recoveredValue364;
                                          recoveredValue34 = recoveredValue365;
                                          recoveredValue35 = recoveredValue366;
                                          recoveredValue36 = recoveredValue367;
                                          continue looprecoveredValue37;
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue368 = recoveredValue11[recoveredValue50];
                                 int recoveredValue369 = (recoveredValue368 << 4);
                                 int recoveredValue370 = (recoveredValue50 + 1);
                                 byte recoveredValue371 = recoveredValue11[recoveredValue370];
                                 int recoveredValue372 = (recoveredValue369 | recoveredValue371);
                                 int recoveredValue373 = recoveredValue372;
                                 javax.imageio.stream.ImageOutputStream recoveredValue374 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue375 = recoveredValue50 + (2);
                                 byte recoveredValue376 = (byte)(recoveredValue373);
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue374)).writeByte((int)(recoveredValue376));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                 int recoveredValue377 = (int)(recoveredValue373);
                                 int recoveredValue378 = (int)(recoveredValue375);
                                 int recoveredValue379 = (int)(recoveredValue375);
                                 recoveredValue49 = recoveredValue377;
                                 recoveredValue50 = recoveredValue378;
                                 recoveredValue51 = recoveredValue379;
                                 continue looprecoveredValue52;
                              }
                           }
                        } else {
                           int recoveredValue380 = recoveredValue28 + (1);
                           int recoveredValue381 = recoveredValue380 + (1);
                           recoveredValue11[recoveredValue380] = recoveredValue42;
                           recoveredValue11[recoveredValue381] = recoveredValue44;
                           byte recoveredValue382 = recoveredValue42;
                           byte recoveredValue383 = recoveredValue44;
                           int recoveredValue384 = 2;
                           int recoveredValue385 = (arg1 - 2);
                           if (recoveredValue40 < recoveredValue385) {
                              int recoveredValue386 = (int)(recoveredValue384);
                              int recoveredValue387 = (int)(recoveredValue381);
                              int recoveredValue388 = (int)(recoveredValue40);
                              int recoveredValue389 = (int)(recoveredValue30);
                              int recoveredValue390 = (int)(recoveredValue31);
                              int recoveredValue391 = (int)(recoveredValue382);
                              int recoveredValue392 = (int)(recoveredValue383);
                              int recoveredValue393 = (int)(recoveredValue42);
                              int recoveredValue394 = (int)(recoveredValue44);
                              recoveredValue17 = recoveredValue386;
                              recoveredValue18 = recoveredValue387;
                              recoveredValue19 = recoveredValue388;
                              recoveredValue20 = recoveredValue389;
                              recoveredValue21 = recoveredValue390;
                              recoveredValue22 = recoveredValue391;
                              recoveredValue23 = recoveredValue392;
                              recoveredValue24 = recoveredValue393;
                              recoveredValue25 = recoveredValue394;
                              continue looprecoveredValue26;
                           } else {
                              if (recoveredValue381 != -1) {
                                 if (recoveredValue381 <= -1) {
                                    javax.imageio.stream.ImageOutputStream recoveredValue395 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue395)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue396 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue396)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue397 = (int)(recoveredValue384);
                                    int recoveredValue398 = (int)(recoveredValue381);
                                    int recoveredValue399 = (int)(recoveredValue40);
                                    int recoveredValue400 = (int)(recoveredValue30);
                                    int recoveredValue401 = (int)(recoveredValue31);
                                    int recoveredValue402 = (int)(recoveredValue382);
                                    int recoveredValue403 = (int)(recoveredValue383);
                                    int recoveredValue404 = (int)(recoveredValue42);
                                    int recoveredValue405 = (int)(recoveredValue44);
                                    int recoveredValue406 = (int)(recoveredValue40);
                                    recoveredValue27 = recoveredValue397;
                                    recoveredValue28 = recoveredValue398;
                                    recoveredValue29 = recoveredValue399;
                                    recoveredValue30 = recoveredValue400;
                                    recoveredValue31 = recoveredValue401;
                                    recoveredValue32 = recoveredValue402;
                                    recoveredValue33 = recoveredValue403;
                                    recoveredValue34 = recoveredValue404;
                                    recoveredValue35 = recoveredValue405;
                                    recoveredValue36 = recoveredValue406;
                                    continue looprecoveredValue37;
                                 } else {
                                    int recoveredValue407 = (arg1 - 2);
                                    int recoveredValue414;
                                    int recoveredValue415;
                                    joinrecoveredValue408: {
                              if (recoveredValue40 != recoveredValue407) {
                                       recoveredValue414 = (int)(recoveredValue381);
                              recoveredValue415 = (int)(recoveredValue40);
                                       break joinrecoveredValue408;
                                    } else {
                                       int recoveredValue410 = recoveredValue381 + (1);
                                       int recoveredValue411 = recoveredValue40 + (1);
                                       byte recoveredValue412 = arg0[recoveredValue411];
                                       recoveredValue11[recoveredValue410] = recoveredValue412;
                                       recoveredValue414 = (int)(recoveredValue410);
                              recoveredValue415 = (int)(recoveredValue411);
                                       break joinrecoveredValue408;
                                    }
                                    }
                                    if (recoveredValue414 < 2) {
                                       switch (recoveredValue414) {
                                          case 0: {
                                          com.spire.presentation.packages.spronfa recoveredValue416 = (com.spire.presentation.packages.spronfa)(this);
                                          looprecoveredValue417: while (true) {
                                             if (0 != 0) {
                                                com.spire.presentation.packages.spronfa recoveredValue418 = (com.spire.presentation.packages.spronfa)(recoveredValue416);
                                                recoveredValue416 = recoveredValue418;
                                                continue looprecoveredValue417;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue419 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue419)).writeByte((int)(1));
                                                byte recoveredValue420 = recoveredValue11[0];
                                                int recoveredValue421 = (recoveredValue420 << 4);
                                                int recoveredValue422 = (recoveredValue421 | 0);
                                                int recoveredValue423 = recoveredValue422;
                                                javax.imageio.stream.ImageOutputStream recoveredValue424 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue424)).writeByte((int)(recoveredValue423));
                                                recoveredValue416.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                javax.imageio.stream.ImageOutputStream recoveredValue425 = ((com.spire.presentation.packages.spronfa)(recoveredValue416)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue425)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue426 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue426)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue427 = (int)(recoveredValue384);
                                                int recoveredValue428 = (int)(recoveredValue414);
                                                int recoveredValue429 = (int)(recoveredValue415);
                                                int recoveredValue430 = (int)(recoveredValue30);
                                                int recoveredValue431 = (int)(recoveredValue31);
                                                int recoveredValue432 = (int)(recoveredValue382);
                                                int recoveredValue433 = (int)(recoveredValue383);
                                                int recoveredValue434 = (int)(recoveredValue42);
                                                int recoveredValue435 = (int)(recoveredValue44);
                                                int recoveredValue436 = (int)(recoveredValue415);
                                                recoveredValue27 = recoveredValue427;
                                                recoveredValue28 = recoveredValue428;
                                                recoveredValue29 = recoveredValue429;
                                                recoveredValue30 = recoveredValue430;
                                                recoveredValue31 = recoveredValue431;
                                                recoveredValue32 = recoveredValue432;
                                                recoveredValue33 = recoveredValue433;
                                                recoveredValue34 = recoveredValue434;
                                                recoveredValue35 = recoveredValue435;
                                                recoveredValue36 = recoveredValue436;
                                                continue looprecoveredValue37;
                                             }
                                          }
                                          }
                                          case 1: {
                                          javax.imageio.stream.ImageOutputStream recoveredValue437 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue437)).writeByte((int)(2));
                                          byte recoveredValue438 = recoveredValue11[0];
                                          int recoveredValue439 = (recoveredValue438 << 4);
                                          byte recoveredValue440 = recoveredValue11[1];
                                          int recoveredValue441 = (recoveredValue439 | recoveredValue440);
                                          int recoveredValue442 = recoveredValue441;
                                          javax.imageio.stream.ImageOutputStream recoveredValue443 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue443)).writeByte((int)(recoveredValue442));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          javax.imageio.stream.ImageOutputStream recoveredValue444 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue444)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue445 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue445)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue446 = (int)(recoveredValue384);
                                          int recoveredValue447 = (int)(recoveredValue414);
                                          int recoveredValue448 = (int)(recoveredValue415);
                                          int recoveredValue449 = (int)(recoveredValue442);
                                          int recoveredValue450 = (int)(recoveredValue31);
                                          int recoveredValue451 = (int)(recoveredValue382);
                                          int recoveredValue452 = (int)(recoveredValue383);
                                          int recoveredValue453 = (int)(recoveredValue42);
                                          int recoveredValue454 = (int)(recoveredValue44);
                                          int recoveredValue455 = (int)(recoveredValue415);
                                          recoveredValue27 = recoveredValue446;
                                          recoveredValue28 = recoveredValue447;
                                          recoveredValue29 = recoveredValue448;
                                          recoveredValue30 = recoveredValue449;
                                          recoveredValue31 = recoveredValue450;
                                          recoveredValue32 = recoveredValue451;
                                          recoveredValue33 = recoveredValue452;
                                          recoveredValue34 = recoveredValue453;
                                          recoveredValue35 = recoveredValue454;
                                          recoveredValue36 = recoveredValue455;
                                          continue looprecoveredValue37;
                                          }
                                          default: {
                                          javax.imageio.stream.ImageOutputStream recoveredValue456 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue456)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue457 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue457)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue458 = (int)(recoveredValue384);
                                          int recoveredValue459 = (int)(recoveredValue414);
                                          int recoveredValue460 = (int)(recoveredValue415);
                                          int recoveredValue461 = (int)(recoveredValue30);
                                          int recoveredValue462 = (int)(recoveredValue31);
                                          int recoveredValue463 = (int)(recoveredValue382);
                                          int recoveredValue464 = (int)(recoveredValue383);
                                          int recoveredValue465 = (int)(recoveredValue42);
                                          int recoveredValue466 = (int)(recoveredValue44);
                                          int recoveredValue467 = (int)(recoveredValue415);
                                          recoveredValue27 = recoveredValue458;
                                          recoveredValue28 = recoveredValue459;
                                          recoveredValue29 = recoveredValue460;
                                          recoveredValue30 = recoveredValue461;
                                          recoveredValue31 = recoveredValue462;
                                          recoveredValue32 = recoveredValue463;
                                          recoveredValue33 = recoveredValue464;
                                          recoveredValue34 = recoveredValue465;
                                          recoveredValue35 = recoveredValue466;
                                          recoveredValue36 = recoveredValue467;
                                          continue looprecoveredValue37;
                                          }
                                       }
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue468 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue468)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue469 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue470 = (recoveredValue414 + 1);
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue469)).writeByte((int)(recoveredValue470));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue471 = 0;
                                       int recoveredValue472 = (int)(recoveredValue30);
                                       int recoveredValue473 = (int)(recoveredValue471);
                                       int recoveredValue474 = (int)(0);
                                       looprecoveredValue475: while (true) {
                                          if (recoveredValue474 >= recoveredValue414) {
                                             int recoveredValue476 = (recoveredValue414 + 1);
                                             boolean recoveredValue477 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue476));
                                             int recoveredValue486;
                                             joinrecoveredValue478: {
                                       if ((recoveredValue477 ? 1 : 0) != 0) {
                                                recoveredValue486 = (int)(recoveredValue31);
                                                break joinrecoveredValue478;
                                             } else {
                                                byte recoveredValue480 = recoveredValue11[recoveredValue414];
                                                int recoveredValue481 = (recoveredValue480 << 4);
                                                int recoveredValue482 = (recoveredValue481 | 0);
                                                int recoveredValue483 = recoveredValue482;
                                                javax.imageio.stream.ImageOutputStream recoveredValue484 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue484)).writeByte((int)(recoveredValue483));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                recoveredValue486 = (int)(recoveredValue483);
                                                break joinrecoveredValue478;
                                             }
                                             }
                                             int recoveredValue487 = (recoveredValue414 + 1);
                                             int recoveredValue488 = (recoveredValue487 / 2);
                                             double recoveredValue489 = (double)(recoveredValue488);
                                             double recoveredValue490 = java.lang.Math.ceil((double)(recoveredValue489));
                                             int recoveredValue491 = (int)(recoveredValue490);
                                             boolean recoveredValue492 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue491));
                                             joinrecoveredValue493: {
                                       if ((recoveredValue492 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue493;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue495 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue495)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                
                                                break joinrecoveredValue493;
                                             }
                                             }
                                             javax.imageio.stream.ImageOutputStream recoveredValue497 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue497)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue498 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue498)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue499 = (int)(recoveredValue384);
                                             int recoveredValue500 = (int)(recoveredValue414);
                                             int recoveredValue501 = (int)(recoveredValue415);
                                             int recoveredValue502 = (int)(recoveredValue472);
                                             int recoveredValue503 = (int)(recoveredValue486);
                                             int recoveredValue504 = (int)(recoveredValue382);
                                             int recoveredValue505 = (int)(recoveredValue383);
                                             int recoveredValue506 = (int)(recoveredValue42);
                                             int recoveredValue507 = (int)(recoveredValue44);
                                             int recoveredValue508 = (int)(recoveredValue415);
                                             recoveredValue27 = recoveredValue499;
                                             recoveredValue28 = recoveredValue500;
                                             recoveredValue29 = recoveredValue501;
                                             recoveredValue30 = recoveredValue502;
                                             recoveredValue31 = recoveredValue503;
                                             recoveredValue32 = recoveredValue504;
                                             recoveredValue33 = recoveredValue505;
                                             recoveredValue34 = recoveredValue506;
                                             recoveredValue35 = recoveredValue507;
                                             recoveredValue36 = recoveredValue508;
                                             continue looprecoveredValue37;
                                          } else {
                                             byte recoveredValue509 = recoveredValue11[recoveredValue473];
                                             int recoveredValue510 = (recoveredValue509 << 4);
                                             int recoveredValue511 = (recoveredValue473 + 1);
                                             byte recoveredValue512 = recoveredValue11[recoveredValue511];
                                             int recoveredValue513 = (recoveredValue510 | recoveredValue512);
                                             int recoveredValue514 = recoveredValue513;
                                             javax.imageio.stream.ImageOutputStream recoveredValue515 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             int recoveredValue516 = recoveredValue473 + (2);
                                             byte recoveredValue517 = (byte)(recoveredValue514);
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue515)).writeByte((int)(recoveredValue517));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             int recoveredValue518 = (int)(recoveredValue514);
                                             int recoveredValue519 = (int)(recoveredValue516);
                                             int recoveredValue520 = (int)(recoveredValue516);
                                             recoveredValue472 = recoveredValue518;
                                             recoveredValue473 = recoveredValue519;
                                             recoveredValue474 = recoveredValue520;
                                             continue looprecoveredValue475;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue384 < 2) {
                                    if (recoveredValue381 <= -1) {
                                       javax.imageio.stream.ImageOutputStream recoveredValue521 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue521)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue522 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue522)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue523 = (int)(recoveredValue384);
                                       int recoveredValue524 = (int)(recoveredValue381);
                                       int recoveredValue525 = (int)(recoveredValue40);
                                       int recoveredValue526 = (int)(recoveredValue30);
                                       int recoveredValue527 = (int)(recoveredValue31);
                                       int recoveredValue528 = (int)(recoveredValue382);
                                       int recoveredValue529 = (int)(recoveredValue383);
                                       int recoveredValue530 = (int)(recoveredValue42);
                                       int recoveredValue531 = (int)(recoveredValue44);
                                       int recoveredValue532 = (int)(recoveredValue40);
                                       recoveredValue27 = recoveredValue523;
                                       recoveredValue28 = recoveredValue524;
                                       recoveredValue29 = recoveredValue525;
                                       recoveredValue30 = recoveredValue526;
                                       recoveredValue31 = recoveredValue527;
                                       recoveredValue32 = recoveredValue528;
                                       recoveredValue33 = recoveredValue529;
                                       recoveredValue34 = recoveredValue530;
                                       recoveredValue35 = recoveredValue531;
                                       recoveredValue36 = recoveredValue532;
                                       continue looprecoveredValue37;
                                    } else {
                                       int recoveredValue533 = (arg1 - 2);
                                       int recoveredValue540;
                                       int recoveredValue541;
                                       joinrecoveredValue534: {
                                 if (recoveredValue40 != recoveredValue533) {
                                          recoveredValue540 = (int)(recoveredValue381);
                                 recoveredValue541 = (int)(recoveredValue40);
                                          break joinrecoveredValue534;
                                       } else {
                                          int recoveredValue536 = recoveredValue381 + (1);
                                          int recoveredValue537 = recoveredValue40 + (1);
                                          byte recoveredValue538 = arg0[recoveredValue537];
                                          recoveredValue11[recoveredValue536] = recoveredValue538;
                                          recoveredValue540 = (int)(recoveredValue536);
                                 recoveredValue541 = (int)(recoveredValue537);
                                          break joinrecoveredValue534;
                                       }
                                       }
                                       if (recoveredValue540 < 2) {
                                          switch (recoveredValue540) {
                                             case 0: {
                                             com.spire.presentation.packages.spronfa recoveredValue542 = (com.spire.presentation.packages.spronfa)(this);
                                             looprecoveredValue543: while (true) {
                                                if (0 != 0) {
                                                   com.spire.presentation.packages.spronfa recoveredValue544 = (com.spire.presentation.packages.spronfa)(recoveredValue542);
                                                   recoveredValue542 = recoveredValue544;
                                                   continue looprecoveredValue543;
                                                } else {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue545 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue545)).writeByte((int)(1));
                                                   byte recoveredValue546 = recoveredValue11[0];
                                                   int recoveredValue547 = (recoveredValue546 << 4);
                                                   int recoveredValue548 = (recoveredValue547 | 0);
                                                   int recoveredValue549 = recoveredValue548;
                                                   javax.imageio.stream.ImageOutputStream recoveredValue550 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue550)).writeByte((int)(recoveredValue549));
                                                   recoveredValue542.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue551 = ((com.spire.presentation.packages.spronfa)(recoveredValue542)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue551)).writeByte((int)(0));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue552 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue552)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   int recoveredValue553 = (int)(recoveredValue384);
                                                   int recoveredValue554 = (int)(recoveredValue540);
                                                   int recoveredValue555 = (int)(recoveredValue541);
                                                   int recoveredValue556 = (int)(recoveredValue30);
                                                   int recoveredValue557 = (int)(recoveredValue31);
                                                   int recoveredValue558 = (int)(recoveredValue382);
                                                   int recoveredValue559 = (int)(recoveredValue383);
                                                   int recoveredValue560 = (int)(recoveredValue42);
                                                   int recoveredValue561 = (int)(recoveredValue44);
                                                   int recoveredValue562 = (int)(recoveredValue541);
                                                   recoveredValue27 = recoveredValue553;
                                                   recoveredValue28 = recoveredValue554;
                                                   recoveredValue29 = recoveredValue555;
                                                   recoveredValue30 = recoveredValue556;
                                                   recoveredValue31 = recoveredValue557;
                                                   recoveredValue32 = recoveredValue558;
                                                   recoveredValue33 = recoveredValue559;
                                                   recoveredValue34 = recoveredValue560;
                                                   recoveredValue35 = recoveredValue561;
                                                   recoveredValue36 = recoveredValue562;
                                                   continue looprecoveredValue37;
                                                }
                                             }
                                             }
                                             case 1: {
                                             javax.imageio.stream.ImageOutputStream recoveredValue563 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue563)).writeByte((int)(2));
                                             byte recoveredValue564 = recoveredValue11[0];
                                             int recoveredValue565 = (recoveredValue564 << 4);
                                             byte recoveredValue566 = recoveredValue11[1];
                                             int recoveredValue567 = (recoveredValue565 | recoveredValue566);
                                             int recoveredValue568 = recoveredValue567;
                                             javax.imageio.stream.ImageOutputStream recoveredValue569 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue569)).writeByte((int)(recoveredValue568));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             javax.imageio.stream.ImageOutputStream recoveredValue570 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue570)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue571 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue571)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue572 = (int)(recoveredValue384);
                                             int recoveredValue573 = (int)(recoveredValue540);
                                             int recoveredValue574 = (int)(recoveredValue541);
                                             int recoveredValue575 = (int)(recoveredValue568);
                                             int recoveredValue576 = (int)(recoveredValue31);
                                             int recoveredValue577 = (int)(recoveredValue382);
                                             int recoveredValue578 = (int)(recoveredValue383);
                                             int recoveredValue579 = (int)(recoveredValue42);
                                             int recoveredValue580 = (int)(recoveredValue44);
                                             int recoveredValue581 = (int)(recoveredValue541);
                                             recoveredValue27 = recoveredValue572;
                                             recoveredValue28 = recoveredValue573;
                                             recoveredValue29 = recoveredValue574;
                                             recoveredValue30 = recoveredValue575;
                                             recoveredValue31 = recoveredValue576;
                                             recoveredValue32 = recoveredValue577;
                                             recoveredValue33 = recoveredValue578;
                                             recoveredValue34 = recoveredValue579;
                                             recoveredValue35 = recoveredValue580;
                                             recoveredValue36 = recoveredValue581;
                                             continue looprecoveredValue37;
                                             }
                                             default: {
                                             javax.imageio.stream.ImageOutputStream recoveredValue582 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue582)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue583 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue583)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue584 = (int)(recoveredValue384);
                                             int recoveredValue585 = (int)(recoveredValue540);
                                             int recoveredValue586 = (int)(recoveredValue541);
                                             int recoveredValue587 = (int)(recoveredValue30);
                                             int recoveredValue588 = (int)(recoveredValue31);
                                             int recoveredValue589 = (int)(recoveredValue382);
                                             int recoveredValue590 = (int)(recoveredValue383);
                                             int recoveredValue591 = (int)(recoveredValue42);
                                             int recoveredValue592 = (int)(recoveredValue44);
                                             int recoveredValue593 = (int)(recoveredValue541);
                                             recoveredValue27 = recoveredValue584;
                                             recoveredValue28 = recoveredValue585;
                                             recoveredValue29 = recoveredValue586;
                                             recoveredValue30 = recoveredValue587;
                                             recoveredValue31 = recoveredValue588;
                                             recoveredValue32 = recoveredValue589;
                                             recoveredValue33 = recoveredValue590;
                                             recoveredValue34 = recoveredValue591;
                                             recoveredValue35 = recoveredValue592;
                                             recoveredValue36 = recoveredValue593;
                                             continue looprecoveredValue37;
                                             }
                                          }
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue594 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue594)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue595 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue596 = (recoveredValue540 + 1);
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue595)).writeByte((int)(recoveredValue596));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue597 = 0;
                                          int recoveredValue598 = (int)(recoveredValue30);
                                          int recoveredValue599 = (int)(recoveredValue597);
                                          int recoveredValue600 = (int)(0);
                                          looprecoveredValue601: while (true) {
                                             if (recoveredValue600 >= recoveredValue540) {
                                                int recoveredValue602 = (recoveredValue540 + 1);
                                                boolean recoveredValue603 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue602));
                                                int recoveredValue612;
                                                joinrecoveredValue604: {
                                          if ((recoveredValue603 ? 1 : 0) != 0) {
                                                   recoveredValue612 = (int)(recoveredValue31);
                                                   break joinrecoveredValue604;
                                                } else {
                                                   byte recoveredValue606 = recoveredValue11[recoveredValue540];
                                                   int recoveredValue607 = (recoveredValue606 << 4);
                                                   int recoveredValue608 = (recoveredValue607 | 0);
                                                   int recoveredValue609 = recoveredValue608;
                                                   javax.imageio.stream.ImageOutputStream recoveredValue610 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue610)).writeByte((int)(recoveredValue609));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                   recoveredValue612 = (int)(recoveredValue609);
                                                   break joinrecoveredValue604;
                                                }
                                                }
                                                int recoveredValue613 = (recoveredValue540 + 1);
                                                int recoveredValue614 = (recoveredValue613 / 2);
                                                double recoveredValue615 = (double)(recoveredValue614);
                                                double recoveredValue616 = java.lang.Math.ceil((double)(recoveredValue615));
                                                int recoveredValue617 = (int)(recoveredValue616);
                                                boolean recoveredValue618 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue617));
                                                joinrecoveredValue619: {
                                          if ((recoveredValue618 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue619;
                                                } else {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue621 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue621)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                   
                                                   break joinrecoveredValue619;
                                                }
                                                }
                                                javax.imageio.stream.ImageOutputStream recoveredValue623 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue623)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue624 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue624)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue625 = (int)(recoveredValue384);
                                                int recoveredValue626 = (int)(recoveredValue540);
                                                int recoveredValue627 = (int)(recoveredValue541);
                                                int recoveredValue628 = (int)(recoveredValue598);
                                                int recoveredValue629 = (int)(recoveredValue612);
                                                int recoveredValue630 = (int)(recoveredValue382);
                                                int recoveredValue631 = (int)(recoveredValue383);
                                                int recoveredValue632 = (int)(recoveredValue42);
                                                int recoveredValue633 = (int)(recoveredValue44);
                                                int recoveredValue634 = (int)(recoveredValue541);
                                                recoveredValue27 = recoveredValue625;
                                                recoveredValue28 = recoveredValue626;
                                                recoveredValue29 = recoveredValue627;
                                                recoveredValue30 = recoveredValue628;
                                                recoveredValue31 = recoveredValue629;
                                                recoveredValue32 = recoveredValue630;
                                                recoveredValue33 = recoveredValue631;
                                                recoveredValue34 = recoveredValue632;
                                                recoveredValue35 = recoveredValue633;
                                                recoveredValue36 = recoveredValue634;
                                                continue looprecoveredValue37;
                                             } else {
                                                byte recoveredValue635 = recoveredValue11[recoveredValue599];
                                                int recoveredValue636 = (recoveredValue635 << 4);
                                                int recoveredValue637 = (recoveredValue599 + 1);
                                                byte recoveredValue638 = recoveredValue11[recoveredValue637];
                                                int recoveredValue639 = (recoveredValue636 | recoveredValue638);
                                                int recoveredValue640 = recoveredValue639;
                                                javax.imageio.stream.ImageOutputStream recoveredValue641 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                int recoveredValue642 = recoveredValue599 + (2);
                                                byte recoveredValue643 = (byte)(recoveredValue640);
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue641)).writeByte((int)(recoveredValue643));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                int recoveredValue644 = (int)(recoveredValue640);
                                                int recoveredValue645 = (int)(recoveredValue642);
                                                int recoveredValue646 = (int)(recoveredValue642);
                                                recoveredValue598 = recoveredValue644;
                                                recoveredValue599 = recoveredValue645;
                                                recoveredValue600 = recoveredValue646;
                                                continue looprecoveredValue601;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue647 = (arg1 - 2);
                                    int recoveredValue680;
                                    int recoveredValue681;
                                    int recoveredValue682;
                                    joinrecoveredValue648: {
                              if (recoveredValue40 != recoveredValue647) {
                                       javax.imageio.stream.ImageOutputStream recoveredValue649 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue649)).writeByte((int)(recoveredValue384));
                                       int recoveredValue650 = (recoveredValue382 << 4);
                                       int recoveredValue651 = (recoveredValue650 | recoveredValue383);
                                       int recoveredValue652 = recoveredValue651;
                                       javax.imageio.stream.ImageOutputStream recoveredValue653 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue653)).writeByte((int)(recoveredValue652));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       recoveredValue680 = (int)(recoveredValue384);
                              recoveredValue681 = (int)(recoveredValue40);
                              recoveredValue682 = (int)(recoveredValue652);
                                       break joinrecoveredValue648;
                                    } else {
                                       int recoveredValue655 = recoveredValue40 + (1);
                                       byte recoveredValue656 = arg0[recoveredValue655];
                                       if (recoveredValue656 != recoveredValue382) {
                                          int recoveredValue657 = (recoveredValue382 << 4);
                                          int recoveredValue658 = (recoveredValue657 | recoveredValue383);
                                          int recoveredValue659 = recoveredValue658;
                                          javax.imageio.stream.ImageOutputStream recoveredValue660 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue660)).writeByte((int)(recoveredValue384));
                                          javax.imageio.stream.ImageOutputStream recoveredValue661 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue661)).writeByte((int)(recoveredValue659));
                                          javax.imageio.stream.ImageOutputStream recoveredValue662 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue662)).writeByte((int)(1));
                                          byte recoveredValue663 = arg0[recoveredValue655];
                                          int recoveredValue664 = (recoveredValue663 << 4);
                                          int recoveredValue665 = (recoveredValue664 | 0);
                                          int recoveredValue666 = recoveredValue665;
                                          javax.imageio.stream.ImageOutputStream recoveredValue667 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue667)).writeByte((int)(recoveredValue666));
                                          byte recoveredValue668 = arg0[recoveredValue655];
                                          int recoveredValue669 = (recoveredValue668 << 4);
                                          int recoveredValue670 = (recoveredValue669 | 0);
                                          int recoveredValue671 = recoveredValue670;
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(4));
                                          recoveredValue680 = (int)(recoveredValue384);
                              recoveredValue681 = (int)(recoveredValue655);
                              recoveredValue682 = (int)(recoveredValue666);
                                          break joinrecoveredValue648;
                                       } else {
                                          int recoveredValue673 = (recoveredValue382 << 4);
                                          int recoveredValue674 = recoveredValue384 + (1);
                                          int recoveredValue675 = (recoveredValue673 | recoveredValue383);
                                          int recoveredValue676 = recoveredValue675;
                                          javax.imageio.stream.ImageOutputStream recoveredValue677 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue677)).writeByte((int)(recoveredValue674));
                                          javax.imageio.stream.ImageOutputStream recoveredValue678 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue678)).writeByte((int)(recoveredValue676));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          recoveredValue680 = (int)(recoveredValue674);
                              recoveredValue681 = (int)(recoveredValue655);
                              recoveredValue682 = (int)(recoveredValue676);
                                          break joinrecoveredValue648;
                                       }
                                    }
                                    }
                                    javax.imageio.stream.ImageOutputStream recoveredValue683 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue683)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue684 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue684)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue685 = (int)(recoveredValue680);
                                    int recoveredValue686 = (int)(recoveredValue381);
                                    int recoveredValue687 = (int)(recoveredValue681);
                                    int recoveredValue688 = (int)(recoveredValue682);
                                    int recoveredValue689 = (int)(recoveredValue31);
                                    int recoveredValue690 = (int)(recoveredValue382);
                                    int recoveredValue691 = (int)(recoveredValue383);
                                    int recoveredValue692 = (int)(recoveredValue42);
                                    int recoveredValue693 = (int)(recoveredValue44);
                                    int recoveredValue694 = (int)(recoveredValue681);
                                    recoveredValue27 = recoveredValue685;
                                    recoveredValue28 = recoveredValue686;
                                    recoveredValue29 = recoveredValue687;
                                    recoveredValue30 = recoveredValue688;
                                    recoveredValue31 = recoveredValue689;
                                    recoveredValue32 = recoveredValue690;
                                    recoveredValue33 = recoveredValue691;
                                    recoveredValue34 = recoveredValue692;
                                    recoveredValue35 = recoveredValue693;
                                    recoveredValue36 = recoveredValue694;
                                    continue looprecoveredValue37;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue695 = recoveredValue28 + (1);
                        int recoveredValue696 = recoveredValue695 + (1);
                        recoveredValue11[recoveredValue695] = (byte)(recoveredValue32);
                        int recoveredValue697 = recoveredValue696 + (1);
                        recoveredValue11[recoveredValue696] = (byte)(recoveredValue33);
                        int recoveredValue698 = recoveredValue697 + (1);
                        recoveredValue11[recoveredValue697] = recoveredValue42;
                        recoveredValue11[recoveredValue698] = recoveredValue44;
                        byte recoveredValue699 = recoveredValue42;
                        byte recoveredValue700 = recoveredValue44;
                        int recoveredValue701 = 2;
                        int recoveredValue702 = (arg1 - 2);
                        if (recoveredValue40 < recoveredValue702) {
                           int recoveredValue703 = (int)(recoveredValue701);
                           int recoveredValue704 = (int)(recoveredValue698);
                           int recoveredValue705 = (int)(recoveredValue40);
                           int recoveredValue706 = (int)(recoveredValue30);
                           int recoveredValue707 = (int)(recoveredValue31);
                           int recoveredValue708 = (int)(recoveredValue699);
                           int recoveredValue709 = (int)(recoveredValue700);
                           int recoveredValue710 = (int)(recoveredValue42);
                           int recoveredValue711 = (int)(recoveredValue44);
                           recoveredValue17 = recoveredValue703;
                           recoveredValue18 = recoveredValue704;
                           recoveredValue19 = recoveredValue705;
                           recoveredValue20 = recoveredValue706;
                           recoveredValue21 = recoveredValue707;
                           recoveredValue22 = recoveredValue708;
                           recoveredValue23 = recoveredValue709;
                           recoveredValue24 = recoveredValue710;
                           recoveredValue25 = recoveredValue711;
                           continue looprecoveredValue26;
                        } else {
                           if (recoveredValue698 != -1) {
                              if (recoveredValue698 <= -1) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue712 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue712)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue713 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue713)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue714 = (int)(recoveredValue701);
                                 int recoveredValue715 = (int)(recoveredValue698);
                                 int recoveredValue716 = (int)(recoveredValue40);
                                 int recoveredValue717 = (int)(recoveredValue30);
                                 int recoveredValue718 = (int)(recoveredValue31);
                                 int recoveredValue719 = (int)(recoveredValue699);
                                 int recoveredValue720 = (int)(recoveredValue700);
                                 int recoveredValue721 = (int)(recoveredValue42);
                                 int recoveredValue722 = (int)(recoveredValue44);
                                 int recoveredValue723 = (int)(recoveredValue40);
                                 recoveredValue27 = recoveredValue714;
                                 recoveredValue28 = recoveredValue715;
                                 recoveredValue29 = recoveredValue716;
                                 recoveredValue30 = recoveredValue717;
                                 recoveredValue31 = recoveredValue718;
                                 recoveredValue32 = recoveredValue719;
                                 recoveredValue33 = recoveredValue720;
                                 recoveredValue34 = recoveredValue721;
                                 recoveredValue35 = recoveredValue722;
                                 recoveredValue36 = recoveredValue723;
                                 continue looprecoveredValue37;
                              } else {
                                 int recoveredValue724 = (arg1 - 2);
                                 int recoveredValue731;
                                 int recoveredValue732;
                                 joinrecoveredValue725: {
                           if (recoveredValue40 != recoveredValue724) {
                                    recoveredValue731 = (int)(recoveredValue698);
                           recoveredValue732 = (int)(recoveredValue40);
                                    break joinrecoveredValue725;
                                 } else {
                                    int recoveredValue727 = recoveredValue698 + (1);
                                    int recoveredValue728 = recoveredValue40 + (1);
                                    byte recoveredValue729 = arg0[recoveredValue728];
                                    recoveredValue11[recoveredValue727] = recoveredValue729;
                                    recoveredValue731 = (int)(recoveredValue727);
                           recoveredValue732 = (int)(recoveredValue728);
                                    break joinrecoveredValue725;
                                 }
                                 }
                                 if (recoveredValue731 < 2) {
                                    switch (recoveredValue731) {
                                       case 0: {
                                       com.spire.presentation.packages.spronfa recoveredValue733 = (com.spire.presentation.packages.spronfa)(this);
                                       looprecoveredValue734: while (true) {
                                          if (0 != 0) {
                                             com.spire.presentation.packages.spronfa recoveredValue735 = (com.spire.presentation.packages.spronfa)(recoveredValue733);
                                             recoveredValue733 = recoveredValue735;
                                             continue looprecoveredValue734;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue736 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue736)).writeByte((int)(1));
                                             byte recoveredValue737 = recoveredValue11[0];
                                             int recoveredValue738 = (recoveredValue737 << 4);
                                             int recoveredValue739 = (recoveredValue738 | 0);
                                             int recoveredValue740 = recoveredValue739;
                                             javax.imageio.stream.ImageOutputStream recoveredValue741 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue741)).writeByte((int)(recoveredValue740));
                                             recoveredValue733.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             javax.imageio.stream.ImageOutputStream recoveredValue742 = ((com.spire.presentation.packages.spronfa)(recoveredValue733)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue742)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue743 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue743)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue744 = (int)(recoveredValue701);
                                             int recoveredValue745 = (int)(recoveredValue731);
                                             int recoveredValue746 = (int)(recoveredValue732);
                                             int recoveredValue747 = (int)(recoveredValue30);
                                             int recoveredValue748 = (int)(recoveredValue31);
                                             int recoveredValue749 = (int)(recoveredValue699);
                                             int recoveredValue750 = (int)(recoveredValue700);
                                             int recoveredValue751 = (int)(recoveredValue42);
                                             int recoveredValue752 = (int)(recoveredValue44);
                                             int recoveredValue753 = (int)(recoveredValue732);
                                             recoveredValue27 = recoveredValue744;
                                             recoveredValue28 = recoveredValue745;
                                             recoveredValue29 = recoveredValue746;
                                             recoveredValue30 = recoveredValue747;
                                             recoveredValue31 = recoveredValue748;
                                             recoveredValue32 = recoveredValue749;
                                             recoveredValue33 = recoveredValue750;
                                             recoveredValue34 = recoveredValue751;
                                             recoveredValue35 = recoveredValue752;
                                             recoveredValue36 = recoveredValue753;
                                             continue looprecoveredValue37;
                                          }
                                       }
                                       }
                                       case 1: {
                                       javax.imageio.stream.ImageOutputStream recoveredValue754 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue754)).writeByte((int)(2));
                                       byte recoveredValue755 = recoveredValue11[0];
                                       int recoveredValue756 = (recoveredValue755 << 4);
                                       byte recoveredValue757 = recoveredValue11[1];
                                       int recoveredValue758 = (recoveredValue756 | recoveredValue757);
                                       int recoveredValue759 = recoveredValue758;
                                       javax.imageio.stream.ImageOutputStream recoveredValue760 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue760)).writeByte((int)(recoveredValue759));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       javax.imageio.stream.ImageOutputStream recoveredValue761 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue761)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue762 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue762)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue763 = (int)(recoveredValue701);
                                       int recoveredValue764 = (int)(recoveredValue731);
                                       int recoveredValue765 = (int)(recoveredValue732);
                                       int recoveredValue766 = (int)(recoveredValue759);
                                       int recoveredValue767 = (int)(recoveredValue31);
                                       int recoveredValue768 = (int)(recoveredValue699);
                                       int recoveredValue769 = (int)(recoveredValue700);
                                       int recoveredValue770 = (int)(recoveredValue42);
                                       int recoveredValue771 = (int)(recoveredValue44);
                                       int recoveredValue772 = (int)(recoveredValue732);
                                       recoveredValue27 = recoveredValue763;
                                       recoveredValue28 = recoveredValue764;
                                       recoveredValue29 = recoveredValue765;
                                       recoveredValue30 = recoveredValue766;
                                       recoveredValue31 = recoveredValue767;
                                       recoveredValue32 = recoveredValue768;
                                       recoveredValue33 = recoveredValue769;
                                       recoveredValue34 = recoveredValue770;
                                       recoveredValue35 = recoveredValue771;
                                       recoveredValue36 = recoveredValue772;
                                       continue looprecoveredValue37;
                                       }
                                       default: {
                                       javax.imageio.stream.ImageOutputStream recoveredValue773 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue773)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue774 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue774)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue775 = (int)(recoveredValue701);
                                       int recoveredValue776 = (int)(recoveredValue731);
                                       int recoveredValue777 = (int)(recoveredValue732);
                                       int recoveredValue778 = (int)(recoveredValue30);
                                       int recoveredValue779 = (int)(recoveredValue31);
                                       int recoveredValue780 = (int)(recoveredValue699);
                                       int recoveredValue781 = (int)(recoveredValue700);
                                       int recoveredValue782 = (int)(recoveredValue42);
                                       int recoveredValue783 = (int)(recoveredValue44);
                                       int recoveredValue784 = (int)(recoveredValue732);
                                       recoveredValue27 = recoveredValue775;
                                       recoveredValue28 = recoveredValue776;
                                       recoveredValue29 = recoveredValue777;
                                       recoveredValue30 = recoveredValue778;
                                       recoveredValue31 = recoveredValue779;
                                       recoveredValue32 = recoveredValue780;
                                       recoveredValue33 = recoveredValue781;
                                       recoveredValue34 = recoveredValue782;
                                       recoveredValue35 = recoveredValue783;
                                       recoveredValue36 = recoveredValue784;
                                       continue looprecoveredValue37;
                                       }
                                    }
                                 } else {
                                    javax.imageio.stream.ImageOutputStream recoveredValue785 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue785)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue786 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    int recoveredValue787 = (recoveredValue731 + 1);
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue786)).writeByte((int)(recoveredValue787));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue788 = 0;
                                    int recoveredValue789 = (int)(recoveredValue30);
                                    int recoveredValue790 = (int)(recoveredValue788);
                                    int recoveredValue791 = (int)(0);
                                    looprecoveredValue792: while (true) {
                                       if (recoveredValue791 >= recoveredValue731) {
                                          int recoveredValue793 = (recoveredValue731 + 1);
                                          boolean recoveredValue794 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue793));
                                          int recoveredValue803;
                                          joinrecoveredValue795: {
                                    if ((recoveredValue794 ? 1 : 0) != 0) {
                                             recoveredValue803 = (int)(recoveredValue31);
                                             break joinrecoveredValue795;
                                          } else {
                                             byte recoveredValue797 = recoveredValue11[recoveredValue731];
                                             int recoveredValue798 = (recoveredValue797 << 4);
                                             int recoveredValue799 = (recoveredValue798 | 0);
                                             int recoveredValue800 = recoveredValue799;
                                             javax.imageio.stream.ImageOutputStream recoveredValue801 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue801)).writeByte((int)(recoveredValue800));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             recoveredValue803 = (int)(recoveredValue800);
                                             break joinrecoveredValue795;
                                          }
                                          }
                                          int recoveredValue804 = (recoveredValue731 + 1);
                                          int recoveredValue805 = (recoveredValue804 / 2);
                                          double recoveredValue806 = (double)(recoveredValue805);
                                          double recoveredValue807 = java.lang.Math.ceil((double)(recoveredValue806));
                                          int recoveredValue808 = (int)(recoveredValue807);
                                          boolean recoveredValue809 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue808));
                                          joinrecoveredValue810: {
                                    if ((recoveredValue809 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue810;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue812 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue812)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             
                                             break joinrecoveredValue810;
                                          }
                                          }
                                          javax.imageio.stream.ImageOutputStream recoveredValue814 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue814)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue815 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue815)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue816 = (int)(recoveredValue701);
                                          int recoveredValue817 = (int)(recoveredValue731);
                                          int recoveredValue818 = (int)(recoveredValue732);
                                          int recoveredValue819 = (int)(recoveredValue789);
                                          int recoveredValue820 = (int)(recoveredValue803);
                                          int recoveredValue821 = (int)(recoveredValue699);
                                          int recoveredValue822 = (int)(recoveredValue700);
                                          int recoveredValue823 = (int)(recoveredValue42);
                                          int recoveredValue824 = (int)(recoveredValue44);
                                          int recoveredValue825 = (int)(recoveredValue732);
                                          recoveredValue27 = recoveredValue816;
                                          recoveredValue28 = recoveredValue817;
                                          recoveredValue29 = recoveredValue818;
                                          recoveredValue30 = recoveredValue819;
                                          recoveredValue31 = recoveredValue820;
                                          recoveredValue32 = recoveredValue821;
                                          recoveredValue33 = recoveredValue822;
                                          recoveredValue34 = recoveredValue823;
                                          recoveredValue35 = recoveredValue824;
                                          recoveredValue36 = recoveredValue825;
                                          continue looprecoveredValue37;
                                       } else {
                                          byte recoveredValue826 = recoveredValue11[recoveredValue790];
                                          int recoveredValue827 = (recoveredValue826 << 4);
                                          int recoveredValue828 = (recoveredValue790 + 1);
                                          byte recoveredValue829 = recoveredValue11[recoveredValue828];
                                          int recoveredValue830 = (recoveredValue827 | recoveredValue829);
                                          int recoveredValue831 = recoveredValue830;
                                          javax.imageio.stream.ImageOutputStream recoveredValue832 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue833 = recoveredValue790 + (2);
                                          byte recoveredValue834 = (byte)(recoveredValue831);
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue832)).writeByte((int)(recoveredValue834));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          int recoveredValue835 = (int)(recoveredValue831);
                                          int recoveredValue836 = (int)(recoveredValue833);
                                          int recoveredValue837 = (int)(recoveredValue833);
                                          recoveredValue789 = recoveredValue835;
                                          recoveredValue790 = recoveredValue836;
                                          recoveredValue791 = recoveredValue837;
                                          continue looprecoveredValue792;
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue701 < 2) {
                                 if (recoveredValue698 <= -1) {
                                    javax.imageio.stream.ImageOutputStream recoveredValue838 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue838)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue839 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue839)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue840 = (int)(recoveredValue701);
                                    int recoveredValue841 = (int)(recoveredValue698);
                                    int recoveredValue842 = (int)(recoveredValue40);
                                    int recoveredValue843 = (int)(recoveredValue30);
                                    int recoveredValue844 = (int)(recoveredValue31);
                                    int recoveredValue845 = (int)(recoveredValue699);
                                    int recoveredValue846 = (int)(recoveredValue700);
                                    int recoveredValue847 = (int)(recoveredValue42);
                                    int recoveredValue848 = (int)(recoveredValue44);
                                    int recoveredValue849 = (int)(recoveredValue40);
                                    recoveredValue27 = recoveredValue840;
                                    recoveredValue28 = recoveredValue841;
                                    recoveredValue29 = recoveredValue842;
                                    recoveredValue30 = recoveredValue843;
                                    recoveredValue31 = recoveredValue844;
                                    recoveredValue32 = recoveredValue845;
                                    recoveredValue33 = recoveredValue846;
                                    recoveredValue34 = recoveredValue847;
                                    recoveredValue35 = recoveredValue848;
                                    recoveredValue36 = recoveredValue849;
                                    continue looprecoveredValue37;
                                 } else {
                                    int recoveredValue850 = (arg1 - 2);
                                    int recoveredValue857;
                                    int recoveredValue858;
                                    joinrecoveredValue851: {
                              if (recoveredValue40 != recoveredValue850) {
                                       recoveredValue857 = (int)(recoveredValue698);
                              recoveredValue858 = (int)(recoveredValue40);
                                       break joinrecoveredValue851;
                                    } else {
                                       int recoveredValue853 = recoveredValue698 + (1);
                                       int recoveredValue854 = recoveredValue40 + (1);
                                       byte recoveredValue855 = arg0[recoveredValue854];
                                       recoveredValue11[recoveredValue853] = recoveredValue855;
                                       recoveredValue857 = (int)(recoveredValue853);
                              recoveredValue858 = (int)(recoveredValue854);
                                       break joinrecoveredValue851;
                                    }
                                    }
                                    if (recoveredValue857 < 2) {
                                       switch (recoveredValue857) {
                                          case 0: {
                                          com.spire.presentation.packages.spronfa recoveredValue859 = (com.spire.presentation.packages.spronfa)(this);
                                          looprecoveredValue860: while (true) {
                                             if (0 != 0) {
                                                com.spire.presentation.packages.spronfa recoveredValue861 = (com.spire.presentation.packages.spronfa)(recoveredValue859);
                                                recoveredValue859 = recoveredValue861;
                                                continue looprecoveredValue860;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue862 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue862)).writeByte((int)(1));
                                                byte recoveredValue863 = recoveredValue11[0];
                                                int recoveredValue864 = (recoveredValue863 << 4);
                                                int recoveredValue865 = (recoveredValue864 | 0);
                                                int recoveredValue866 = recoveredValue865;
                                                javax.imageio.stream.ImageOutputStream recoveredValue867 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue867)).writeByte((int)(recoveredValue866));
                                                recoveredValue859.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                javax.imageio.stream.ImageOutputStream recoveredValue868 = ((com.spire.presentation.packages.spronfa)(recoveredValue859)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue868)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue869 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue869)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue870 = (int)(recoveredValue701);
                                                int recoveredValue871 = (int)(recoveredValue857);
                                                int recoveredValue872 = (int)(recoveredValue858);
                                                int recoveredValue873 = (int)(recoveredValue30);
                                                int recoveredValue874 = (int)(recoveredValue31);
                                                int recoveredValue875 = (int)(recoveredValue699);
                                                int recoveredValue876 = (int)(recoveredValue700);
                                                int recoveredValue877 = (int)(recoveredValue42);
                                                int recoveredValue878 = (int)(recoveredValue44);
                                                int recoveredValue879 = (int)(recoveredValue858);
                                                recoveredValue27 = recoveredValue870;
                                                recoveredValue28 = recoveredValue871;
                                                recoveredValue29 = recoveredValue872;
                                                recoveredValue30 = recoveredValue873;
                                                recoveredValue31 = recoveredValue874;
                                                recoveredValue32 = recoveredValue875;
                                                recoveredValue33 = recoveredValue876;
                                                recoveredValue34 = recoveredValue877;
                                                recoveredValue35 = recoveredValue878;
                                                recoveredValue36 = recoveredValue879;
                                                continue looprecoveredValue37;
                                             }
                                          }
                                          }
                                          case 1: {
                                          javax.imageio.stream.ImageOutputStream recoveredValue880 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue880)).writeByte((int)(2));
                                          byte recoveredValue881 = recoveredValue11[0];
                                          int recoveredValue882 = (recoveredValue881 << 4);
                                          byte recoveredValue883 = recoveredValue11[1];
                                          int recoveredValue884 = (recoveredValue882 | recoveredValue883);
                                          int recoveredValue885 = recoveredValue884;
                                          javax.imageio.stream.ImageOutputStream recoveredValue886 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue886)).writeByte((int)(recoveredValue885));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          javax.imageio.stream.ImageOutputStream recoveredValue887 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue887)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue888 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue888)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue889 = (int)(recoveredValue701);
                                          int recoveredValue890 = (int)(recoveredValue857);
                                          int recoveredValue891 = (int)(recoveredValue858);
                                          int recoveredValue892 = (int)(recoveredValue885);
                                          int recoveredValue893 = (int)(recoveredValue31);
                                          int recoveredValue894 = (int)(recoveredValue699);
                                          int recoveredValue895 = (int)(recoveredValue700);
                                          int recoveredValue896 = (int)(recoveredValue42);
                                          int recoveredValue897 = (int)(recoveredValue44);
                                          int recoveredValue898 = (int)(recoveredValue858);
                                          recoveredValue27 = recoveredValue889;
                                          recoveredValue28 = recoveredValue890;
                                          recoveredValue29 = recoveredValue891;
                                          recoveredValue30 = recoveredValue892;
                                          recoveredValue31 = recoveredValue893;
                                          recoveredValue32 = recoveredValue894;
                                          recoveredValue33 = recoveredValue895;
                                          recoveredValue34 = recoveredValue896;
                                          recoveredValue35 = recoveredValue897;
                                          recoveredValue36 = recoveredValue898;
                                          continue looprecoveredValue37;
                                          }
                                          default: {
                                          javax.imageio.stream.ImageOutputStream recoveredValue899 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue899)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue900 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue900)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue901 = (int)(recoveredValue701);
                                          int recoveredValue902 = (int)(recoveredValue857);
                                          int recoveredValue903 = (int)(recoveredValue858);
                                          int recoveredValue904 = (int)(recoveredValue30);
                                          int recoveredValue905 = (int)(recoveredValue31);
                                          int recoveredValue906 = (int)(recoveredValue699);
                                          int recoveredValue907 = (int)(recoveredValue700);
                                          int recoveredValue908 = (int)(recoveredValue42);
                                          int recoveredValue909 = (int)(recoveredValue44);
                                          int recoveredValue910 = (int)(recoveredValue858);
                                          recoveredValue27 = recoveredValue901;
                                          recoveredValue28 = recoveredValue902;
                                          recoveredValue29 = recoveredValue903;
                                          recoveredValue30 = recoveredValue904;
                                          recoveredValue31 = recoveredValue905;
                                          recoveredValue32 = recoveredValue906;
                                          recoveredValue33 = recoveredValue907;
                                          recoveredValue34 = recoveredValue908;
                                          recoveredValue35 = recoveredValue909;
                                          recoveredValue36 = recoveredValue910;
                                          continue looprecoveredValue37;
                                          }
                                       }
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue911 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue911)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue912 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue913 = (recoveredValue857 + 1);
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue912)).writeByte((int)(recoveredValue913));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue914 = 0;
                                       int recoveredValue915 = (int)(recoveredValue30);
                                       int recoveredValue916 = (int)(recoveredValue914);
                                       int recoveredValue917 = (int)(0);
                                       looprecoveredValue918: while (true) {
                                          if (recoveredValue917 >= recoveredValue857) {
                                             int recoveredValue919 = (recoveredValue857 + 1);
                                             boolean recoveredValue920 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue919));
                                             int recoveredValue929;
                                             joinrecoveredValue921: {
                                       if ((recoveredValue920 ? 1 : 0) != 0) {
                                                recoveredValue929 = (int)(recoveredValue31);
                                                break joinrecoveredValue921;
                                             } else {
                                                byte recoveredValue923 = recoveredValue11[recoveredValue857];
                                                int recoveredValue924 = (recoveredValue923 << 4);
                                                int recoveredValue925 = (recoveredValue924 | 0);
                                                int recoveredValue926 = recoveredValue925;
                                                javax.imageio.stream.ImageOutputStream recoveredValue927 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue927)).writeByte((int)(recoveredValue926));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                recoveredValue929 = (int)(recoveredValue926);
                                                break joinrecoveredValue921;
                                             }
                                             }
                                             int recoveredValue930 = (recoveredValue857 + 1);
                                             int recoveredValue931 = (recoveredValue930 / 2);
                                             double recoveredValue932 = (double)(recoveredValue931);
                                             double recoveredValue933 = java.lang.Math.ceil((double)(recoveredValue932));
                                             int recoveredValue934 = (int)(recoveredValue933);
                                             boolean recoveredValue935 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue934));
                                             joinrecoveredValue936: {
                                       if ((recoveredValue935 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue936;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue938 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue938)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                
                                                break joinrecoveredValue936;
                                             }
                                             }
                                             javax.imageio.stream.ImageOutputStream recoveredValue940 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue940)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue941 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue941)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue942 = (int)(recoveredValue701);
                                             int recoveredValue943 = (int)(recoveredValue857);
                                             int recoveredValue944 = (int)(recoveredValue858);
                                             int recoveredValue945 = (int)(recoveredValue915);
                                             int recoveredValue946 = (int)(recoveredValue929);
                                             int recoveredValue947 = (int)(recoveredValue699);
                                             int recoveredValue948 = (int)(recoveredValue700);
                                             int recoveredValue949 = (int)(recoveredValue42);
                                             int recoveredValue950 = (int)(recoveredValue44);
                                             int recoveredValue951 = (int)(recoveredValue858);
                                             recoveredValue27 = recoveredValue942;
                                             recoveredValue28 = recoveredValue943;
                                             recoveredValue29 = recoveredValue944;
                                             recoveredValue30 = recoveredValue945;
                                             recoveredValue31 = recoveredValue946;
                                             recoveredValue32 = recoveredValue947;
                                             recoveredValue33 = recoveredValue948;
                                             recoveredValue34 = recoveredValue949;
                                             recoveredValue35 = recoveredValue950;
                                             recoveredValue36 = recoveredValue951;
                                             continue looprecoveredValue37;
                                          } else {
                                             byte recoveredValue952 = recoveredValue11[recoveredValue916];
                                             int recoveredValue953 = (recoveredValue952 << 4);
                                             int recoveredValue954 = (recoveredValue916 + 1);
                                             byte recoveredValue955 = recoveredValue11[recoveredValue954];
                                             int recoveredValue956 = (recoveredValue953 | recoveredValue955);
                                             int recoveredValue957 = recoveredValue956;
                                             javax.imageio.stream.ImageOutputStream recoveredValue958 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             int recoveredValue959 = recoveredValue916 + (2);
                                             byte recoveredValue960 = (byte)(recoveredValue957);
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue958)).writeByte((int)(recoveredValue960));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             int recoveredValue961 = (int)(recoveredValue957);
                                             int recoveredValue962 = (int)(recoveredValue959);
                                             int recoveredValue963 = (int)(recoveredValue959);
                                             recoveredValue915 = recoveredValue961;
                                             recoveredValue916 = recoveredValue962;
                                             recoveredValue917 = recoveredValue963;
                                             continue looprecoveredValue918;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue964 = (arg1 - 2);
                                 int recoveredValue997;
                                 int recoveredValue998;
                                 int recoveredValue999;
                                 joinrecoveredValue965: {
                           if (recoveredValue40 != recoveredValue964) {
                                    javax.imageio.stream.ImageOutputStream recoveredValue966 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue966)).writeByte((int)(recoveredValue701));
                                    int recoveredValue967 = (recoveredValue699 << 4);
                                    int recoveredValue968 = (recoveredValue967 | recoveredValue700);
                                    int recoveredValue969 = recoveredValue968;
                                    javax.imageio.stream.ImageOutputStream recoveredValue970 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue970)).writeByte((int)(recoveredValue969));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    recoveredValue997 = (int)(recoveredValue701);
                           recoveredValue998 = (int)(recoveredValue40);
                           recoveredValue999 = (int)(recoveredValue969);
                                    break joinrecoveredValue965;
                                 } else {
                                    int recoveredValue972 = recoveredValue40 + (1);
                                    byte recoveredValue973 = arg0[recoveredValue972];
                                    if (recoveredValue973 != recoveredValue699) {
                                       int recoveredValue974 = (recoveredValue699 << 4);
                                       int recoveredValue975 = (recoveredValue974 | recoveredValue700);
                                       int recoveredValue976 = recoveredValue975;
                                       javax.imageio.stream.ImageOutputStream recoveredValue977 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue977)).writeByte((int)(recoveredValue701));
                                       javax.imageio.stream.ImageOutputStream recoveredValue978 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue978)).writeByte((int)(recoveredValue976));
                                       javax.imageio.stream.ImageOutputStream recoveredValue979 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue979)).writeByte((int)(1));
                                       byte recoveredValue980 = arg0[recoveredValue972];
                                       int recoveredValue981 = (recoveredValue980 << 4);
                                       int recoveredValue982 = (recoveredValue981 | 0);
                                       int recoveredValue983 = recoveredValue982;
                                       javax.imageio.stream.ImageOutputStream recoveredValue984 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue984)).writeByte((int)(recoveredValue983));
                                       byte recoveredValue985 = arg0[recoveredValue972];
                                       int recoveredValue986 = (recoveredValue985 << 4);
                                       int recoveredValue987 = (recoveredValue986 | 0);
                                       int recoveredValue988 = recoveredValue987;
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(4));
                                       recoveredValue997 = (int)(recoveredValue701);
                           recoveredValue998 = (int)(recoveredValue972);
                           recoveredValue999 = (int)(recoveredValue983);
                                       break joinrecoveredValue965;
                                    } else {
                                       int recoveredValue990 = (recoveredValue699 << 4);
                                       int recoveredValue991 = recoveredValue701 + (1);
                                       int recoveredValue992 = (recoveredValue990 | recoveredValue700);
                                       int recoveredValue993 = recoveredValue992;
                                       javax.imageio.stream.ImageOutputStream recoveredValue994 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue994)).writeByte((int)(recoveredValue991));
                                       javax.imageio.stream.ImageOutputStream recoveredValue995 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue995)).writeByte((int)(recoveredValue993));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       recoveredValue997 = (int)(recoveredValue991);
                           recoveredValue998 = (int)(recoveredValue972);
                           recoveredValue999 = (int)(recoveredValue993);
                                       break joinrecoveredValue965;
                                    }
                                 }
                                 }
                                 javax.imageio.stream.ImageOutputStream recoveredValue1000 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1000)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue1001 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1001)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue1002 = (int)(recoveredValue997);
                                 int recoveredValue1003 = (int)(recoveredValue698);
                                 int recoveredValue1004 = (int)(recoveredValue998);
                                 int recoveredValue1005 = (int)(recoveredValue999);
                                 int recoveredValue1006 = (int)(recoveredValue31);
                                 int recoveredValue1007 = (int)(recoveredValue699);
                                 int recoveredValue1008 = (int)(recoveredValue700);
                                 int recoveredValue1009 = (int)(recoveredValue42);
                                 int recoveredValue1010 = (int)(recoveredValue44);
                                 int recoveredValue1011 = (int)(recoveredValue998);
                                 recoveredValue27 = recoveredValue1002;
                                 recoveredValue28 = recoveredValue1003;
                                 recoveredValue29 = recoveredValue1004;
                                 recoveredValue30 = recoveredValue1005;
                                 recoveredValue31 = recoveredValue1006;
                                 recoveredValue32 = recoveredValue1007;
                                 recoveredValue33 = recoveredValue1008;
                                 recoveredValue34 = recoveredValue1009;
                                 recoveredValue35 = recoveredValue1010;
                                 recoveredValue36 = recoveredValue1011;
                                 continue looprecoveredValue37;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue1012 = (recoveredValue32 << 4);
                     int recoveredValue1013 = (recoveredValue1012 | recoveredValue33);
                     int recoveredValue1014 = recoveredValue1013;
                     javax.imageio.stream.ImageOutputStream recoveredValue1015 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue1015)).writeByte((int)(recoveredValue27));
                     javax.imageio.stream.ImageOutputStream recoveredValue1016 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue1016)).writeByte((int)(recoveredValue1014));
                     this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                     byte recoveredValue1017 = recoveredValue42;
                     byte recoveredValue1018 = recoveredValue44;
                     int recoveredValue1019 = 2;
                     int recoveredValue1020 = (arg1 - 2);
                     if (recoveredValue40 < recoveredValue1020) {
                        int recoveredValue1021 = (int)(recoveredValue1019);
                        int recoveredValue1022 = (int)(recoveredValue28);
                        int recoveredValue1023 = (int)(recoveredValue40);
                        int recoveredValue1024 = (int)(recoveredValue1014);
                        int recoveredValue1025 = (int)(recoveredValue31);
                        int recoveredValue1026 = (int)(recoveredValue1017);
                        int recoveredValue1027 = (int)(recoveredValue1018);
                        int recoveredValue1028 = (int)(recoveredValue42);
                        int recoveredValue1029 = (int)(recoveredValue44);
                        recoveredValue17 = recoveredValue1021;
                        recoveredValue18 = recoveredValue1022;
                        recoveredValue19 = recoveredValue1023;
                        recoveredValue20 = recoveredValue1024;
                        recoveredValue21 = recoveredValue1025;
                        recoveredValue22 = recoveredValue1026;
                        recoveredValue23 = recoveredValue1027;
                        recoveredValue24 = recoveredValue1028;
                        recoveredValue25 = recoveredValue1029;
                        continue looprecoveredValue26;
                     } else {
                        if (recoveredValue28 != -1) {
                           if (recoveredValue28 <= -1) {
                              javax.imageio.stream.ImageOutputStream recoveredValue1030 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1030)).writeByte((int)(0));
                              javax.imageio.stream.ImageOutputStream recoveredValue1031 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1031)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue1032 = (int)(recoveredValue1019);
                              int recoveredValue1033 = (int)(recoveredValue28);
                              int recoveredValue1034 = (int)(recoveredValue40);
                              int recoveredValue1035 = (int)(recoveredValue1014);
                              int recoveredValue1036 = (int)(recoveredValue31);
                              int recoveredValue1037 = (int)(recoveredValue1017);
                              int recoveredValue1038 = (int)(recoveredValue1018);
                              int recoveredValue1039 = (int)(recoveredValue42);
                              int recoveredValue1040 = (int)(recoveredValue44);
                              int recoveredValue1041 = (int)(recoveredValue40);
                              recoveredValue27 = recoveredValue1032;
                              recoveredValue28 = recoveredValue1033;
                              recoveredValue29 = recoveredValue1034;
                              recoveredValue30 = recoveredValue1035;
                              recoveredValue31 = recoveredValue1036;
                              recoveredValue32 = recoveredValue1037;
                              recoveredValue33 = recoveredValue1038;
                              recoveredValue34 = recoveredValue1039;
                              recoveredValue35 = recoveredValue1040;
                              recoveredValue36 = recoveredValue1041;
                              continue looprecoveredValue37;
                           } else {
                              int recoveredValue1042 = (arg1 - 2);
                              int recoveredValue1049;
                              int recoveredValue1050;
                              joinrecoveredValue1043: {
                        if (recoveredValue40 != recoveredValue1042) {
                                 recoveredValue1049 = (int)(recoveredValue28);
                        recoveredValue1050 = (int)(recoveredValue40);
                                 break joinrecoveredValue1043;
                              } else {
                                 int recoveredValue1045 = recoveredValue28 + (1);
                                 int recoveredValue1046 = recoveredValue40 + (1);
                                 byte recoveredValue1047 = arg0[recoveredValue1046];
                                 recoveredValue11[recoveredValue1045] = recoveredValue1047;
                                 recoveredValue1049 = (int)(recoveredValue1045);
                        recoveredValue1050 = (int)(recoveredValue1046);
                                 break joinrecoveredValue1043;
                              }
                              }
                              if (recoveredValue1049 < 2) {
                                 switch (recoveredValue1049) {
                                    case 0: {
                                    com.spire.presentation.packages.spronfa recoveredValue1051 = (com.spire.presentation.packages.spronfa)(this);
                                    looprecoveredValue1052: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.spronfa recoveredValue1053 = (com.spire.presentation.packages.spronfa)(recoveredValue1051);
                                          recoveredValue1051 = recoveredValue1053;
                                          continue looprecoveredValue1052;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue1054 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1054)).writeByte((int)(1));
                                          byte recoveredValue1055 = recoveredValue11[0];
                                          int recoveredValue1056 = (recoveredValue1055 << 4);
                                          int recoveredValue1057 = (recoveredValue1056 | 0);
                                          int recoveredValue1058 = recoveredValue1057;
                                          javax.imageio.stream.ImageOutputStream recoveredValue1059 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1059)).writeByte((int)(recoveredValue1058));
                                          recoveredValue1051.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1060 = ((com.spire.presentation.packages.spronfa)(recoveredValue1051)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1060)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1061 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1061)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue1062 = (int)(recoveredValue1019);
                                          int recoveredValue1063 = (int)(recoveredValue1049);
                                          int recoveredValue1064 = (int)(recoveredValue1050);
                                          int recoveredValue1065 = (int)(recoveredValue1014);
                                          int recoveredValue1066 = (int)(recoveredValue31);
                                          int recoveredValue1067 = (int)(recoveredValue1017);
                                          int recoveredValue1068 = (int)(recoveredValue1018);
                                          int recoveredValue1069 = (int)(recoveredValue42);
                                          int recoveredValue1070 = (int)(recoveredValue44);
                                          int recoveredValue1071 = (int)(recoveredValue1050);
                                          recoveredValue27 = recoveredValue1062;
                                          recoveredValue28 = recoveredValue1063;
                                          recoveredValue29 = recoveredValue1064;
                                          recoveredValue30 = recoveredValue1065;
                                          recoveredValue31 = recoveredValue1066;
                                          recoveredValue32 = recoveredValue1067;
                                          recoveredValue33 = recoveredValue1068;
                                          recoveredValue34 = recoveredValue1069;
                                          recoveredValue35 = recoveredValue1070;
                                          recoveredValue36 = recoveredValue1071;
                                          continue looprecoveredValue37;
                                       }
                                    }
                                    }
                                    case 1: {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1072 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1072)).writeByte((int)(2));
                                    byte recoveredValue1073 = recoveredValue11[0];
                                    int recoveredValue1074 = (recoveredValue1073 << 4);
                                    byte recoveredValue1075 = recoveredValue11[1];
                                    int recoveredValue1076 = (recoveredValue1074 | recoveredValue1075);
                                    int recoveredValue1077 = recoveredValue1076;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1078 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1078)).writeByte((int)(recoveredValue1077));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1079 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1079)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1080 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1080)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1081 = (int)(recoveredValue1019);
                                    int recoveredValue1082 = (int)(recoveredValue1049);
                                    int recoveredValue1083 = (int)(recoveredValue1050);
                                    int recoveredValue1084 = (int)(recoveredValue1077);
                                    int recoveredValue1085 = (int)(recoveredValue31);
                                    int recoveredValue1086 = (int)(recoveredValue1017);
                                    int recoveredValue1087 = (int)(recoveredValue1018);
                                    int recoveredValue1088 = (int)(recoveredValue42);
                                    int recoveredValue1089 = (int)(recoveredValue44);
                                    int recoveredValue1090 = (int)(recoveredValue1050);
                                    recoveredValue27 = recoveredValue1081;
                                    recoveredValue28 = recoveredValue1082;
                                    recoveredValue29 = recoveredValue1083;
                                    recoveredValue30 = recoveredValue1084;
                                    recoveredValue31 = recoveredValue1085;
                                    recoveredValue32 = recoveredValue1086;
                                    recoveredValue33 = recoveredValue1087;
                                    recoveredValue34 = recoveredValue1088;
                                    recoveredValue35 = recoveredValue1089;
                                    recoveredValue36 = recoveredValue1090;
                                    continue looprecoveredValue37;
                                    }
                                    default: {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1091 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1091)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1092 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1092)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1093 = (int)(recoveredValue1019);
                                    int recoveredValue1094 = (int)(recoveredValue1049);
                                    int recoveredValue1095 = (int)(recoveredValue1050);
                                    int recoveredValue1096 = (int)(recoveredValue1014);
                                    int recoveredValue1097 = (int)(recoveredValue31);
                                    int recoveredValue1098 = (int)(recoveredValue1017);
                                    int recoveredValue1099 = (int)(recoveredValue1018);
                                    int recoveredValue1100 = (int)(recoveredValue42);
                                    int recoveredValue1101 = (int)(recoveredValue44);
                                    int recoveredValue1102 = (int)(recoveredValue1050);
                                    recoveredValue27 = recoveredValue1093;
                                    recoveredValue28 = recoveredValue1094;
                                    recoveredValue29 = recoveredValue1095;
                                    recoveredValue30 = recoveredValue1096;
                                    recoveredValue31 = recoveredValue1097;
                                    recoveredValue32 = recoveredValue1098;
                                    recoveredValue33 = recoveredValue1099;
                                    recoveredValue34 = recoveredValue1100;
                                    recoveredValue35 = recoveredValue1101;
                                    recoveredValue36 = recoveredValue1102;
                                    continue looprecoveredValue37;
                                    }
                                 }
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1103 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1103)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue1104 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue1105 = (recoveredValue1049 + 1);
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1104)).writeByte((int)(recoveredValue1105));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue1106 = 0;
                                 int recoveredValue1107 = (int)(recoveredValue1014);
                                 int recoveredValue1108 = (int)(recoveredValue1106);
                                 int recoveredValue1109 = (int)(0);
                                 looprecoveredValue1110: while (true) {
                                    if (recoveredValue1109 >= recoveredValue1049) {
                                       int recoveredValue1111 = (recoveredValue1049 + 1);
                                       boolean recoveredValue1112 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1111));
                                       int recoveredValue1121;
                                       joinrecoveredValue1113: {
                                 if ((recoveredValue1112 ? 1 : 0) != 0) {
                                          recoveredValue1121 = (int)(recoveredValue31);
                                          break joinrecoveredValue1113;
                                       } else {
                                          byte recoveredValue1115 = recoveredValue11[recoveredValue1049];
                                          int recoveredValue1116 = (recoveredValue1115 << 4);
                                          int recoveredValue1117 = (recoveredValue1116 | 0);
                                          int recoveredValue1118 = recoveredValue1117;
                                          javax.imageio.stream.ImageOutputStream recoveredValue1119 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1119)).writeByte((int)(recoveredValue1118));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          recoveredValue1121 = (int)(recoveredValue1118);
                                          break joinrecoveredValue1113;
                                       }
                                       }
                                       int recoveredValue1122 = (recoveredValue1049 + 1);
                                       int recoveredValue1123 = (recoveredValue1122 / 2);
                                       double recoveredValue1124 = (double)(recoveredValue1123);
                                       double recoveredValue1125 = java.lang.Math.ceil((double)(recoveredValue1124));
                                       int recoveredValue1126 = (int)(recoveredValue1125);
                                       boolean recoveredValue1127 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1126));
                                       joinrecoveredValue1128: {
                                 if ((recoveredValue1127 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue1128;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue1130 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1130)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          
                                          break joinrecoveredValue1128;
                                       }
                                       }
                                       javax.imageio.stream.ImageOutputStream recoveredValue1132 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1132)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1133 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1133)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1134 = (int)(recoveredValue1019);
                                       int recoveredValue1135 = (int)(recoveredValue1049);
                                       int recoveredValue1136 = (int)(recoveredValue1050);
                                       int recoveredValue1137 = (int)(recoveredValue1107);
                                       int recoveredValue1138 = (int)(recoveredValue1121);
                                       int recoveredValue1139 = (int)(recoveredValue1017);
                                       int recoveredValue1140 = (int)(recoveredValue1018);
                                       int recoveredValue1141 = (int)(recoveredValue42);
                                       int recoveredValue1142 = (int)(recoveredValue44);
                                       int recoveredValue1143 = (int)(recoveredValue1050);
                                       recoveredValue27 = recoveredValue1134;
                                       recoveredValue28 = recoveredValue1135;
                                       recoveredValue29 = recoveredValue1136;
                                       recoveredValue30 = recoveredValue1137;
                                       recoveredValue31 = recoveredValue1138;
                                       recoveredValue32 = recoveredValue1139;
                                       recoveredValue33 = recoveredValue1140;
                                       recoveredValue34 = recoveredValue1141;
                                       recoveredValue35 = recoveredValue1142;
                                       recoveredValue36 = recoveredValue1143;
                                       continue looprecoveredValue37;
                                    } else {
                                       byte recoveredValue1144 = recoveredValue11[recoveredValue1108];
                                       int recoveredValue1145 = (recoveredValue1144 << 4);
                                       int recoveredValue1146 = (recoveredValue1108 + 1);
                                       byte recoveredValue1147 = recoveredValue11[recoveredValue1146];
                                       int recoveredValue1148 = (recoveredValue1145 | recoveredValue1147);
                                       int recoveredValue1149 = recoveredValue1148;
                                       javax.imageio.stream.ImageOutputStream recoveredValue1150 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue1151 = recoveredValue1108 + (2);
                                       byte recoveredValue1152 = (byte)(recoveredValue1149);
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1150)).writeByte((int)(recoveredValue1152));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                       int recoveredValue1153 = (int)(recoveredValue1149);
                                       int recoveredValue1154 = (int)(recoveredValue1151);
                                       int recoveredValue1155 = (int)(recoveredValue1151);
                                       recoveredValue1107 = recoveredValue1153;
                                       recoveredValue1108 = recoveredValue1154;
                                       recoveredValue1109 = recoveredValue1155;
                                       continue looprecoveredValue1110;
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue1019 < 2) {
                              if (recoveredValue28 <= -1) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1156 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1156)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue1157 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1157)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue1158 = (int)(recoveredValue1019);
                                 int recoveredValue1159 = (int)(recoveredValue28);
                                 int recoveredValue1160 = (int)(recoveredValue40);
                                 int recoveredValue1161 = (int)(recoveredValue1014);
                                 int recoveredValue1162 = (int)(recoveredValue31);
                                 int recoveredValue1163 = (int)(recoveredValue1017);
                                 int recoveredValue1164 = (int)(recoveredValue1018);
                                 int recoveredValue1165 = (int)(recoveredValue42);
                                 int recoveredValue1166 = (int)(recoveredValue44);
                                 int recoveredValue1167 = (int)(recoveredValue40);
                                 recoveredValue27 = recoveredValue1158;
                                 recoveredValue28 = recoveredValue1159;
                                 recoveredValue29 = recoveredValue1160;
                                 recoveredValue30 = recoveredValue1161;
                                 recoveredValue31 = recoveredValue1162;
                                 recoveredValue32 = recoveredValue1163;
                                 recoveredValue33 = recoveredValue1164;
                                 recoveredValue34 = recoveredValue1165;
                                 recoveredValue35 = recoveredValue1166;
                                 recoveredValue36 = recoveredValue1167;
                                 continue looprecoveredValue37;
                              } else {
                                 int recoveredValue1168 = (arg1 - 2);
                                 int recoveredValue1175;
                                 int recoveredValue1176;
                                 joinrecoveredValue1169: {
                           if (recoveredValue40 != recoveredValue1168) {
                                    recoveredValue1175 = (int)(recoveredValue28);
                           recoveredValue1176 = (int)(recoveredValue40);
                                    break joinrecoveredValue1169;
                                 } else {
                                    int recoveredValue1171 = recoveredValue28 + (1);
                                    int recoveredValue1172 = recoveredValue40 + (1);
                                    byte recoveredValue1173 = arg0[recoveredValue1172];
                                    recoveredValue11[recoveredValue1171] = recoveredValue1173;
                                    recoveredValue1175 = (int)(recoveredValue1171);
                           recoveredValue1176 = (int)(recoveredValue1172);
                                    break joinrecoveredValue1169;
                                 }
                                 }
                                 if (recoveredValue1175 < 2) {
                                    switch (recoveredValue1175) {
                                       case 0: {
                                       com.spire.presentation.packages.spronfa recoveredValue1177 = (com.spire.presentation.packages.spronfa)(this);
                                       looprecoveredValue1178: while (true) {
                                          if (0 != 0) {
                                             com.spire.presentation.packages.spronfa recoveredValue1179 = (com.spire.presentation.packages.spronfa)(recoveredValue1177);
                                             recoveredValue1177 = recoveredValue1179;
                                             continue looprecoveredValue1178;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue1180 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1180)).writeByte((int)(1));
                                             byte recoveredValue1181 = recoveredValue11[0];
                                             int recoveredValue1182 = (recoveredValue1181 << 4);
                                             int recoveredValue1183 = (recoveredValue1182 | 0);
                                             int recoveredValue1184 = recoveredValue1183;
                                             javax.imageio.stream.ImageOutputStream recoveredValue1185 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1185)).writeByte((int)(recoveredValue1184));
                                             recoveredValue1177.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1186 = ((com.spire.presentation.packages.spronfa)(recoveredValue1177)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1186)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1187 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1187)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue1188 = (int)(recoveredValue1019);
                                             int recoveredValue1189 = (int)(recoveredValue1175);
                                             int recoveredValue1190 = (int)(recoveredValue1176);
                                             int recoveredValue1191 = (int)(recoveredValue1014);
                                             int recoveredValue1192 = (int)(recoveredValue31);
                                             int recoveredValue1193 = (int)(recoveredValue1017);
                                             int recoveredValue1194 = (int)(recoveredValue1018);
                                             int recoveredValue1195 = (int)(recoveredValue42);
                                             int recoveredValue1196 = (int)(recoveredValue44);
                                             int recoveredValue1197 = (int)(recoveredValue1176);
                                             recoveredValue27 = recoveredValue1188;
                                             recoveredValue28 = recoveredValue1189;
                                             recoveredValue29 = recoveredValue1190;
                                             recoveredValue30 = recoveredValue1191;
                                             recoveredValue31 = recoveredValue1192;
                                             recoveredValue32 = recoveredValue1193;
                                             recoveredValue33 = recoveredValue1194;
                                             recoveredValue34 = recoveredValue1195;
                                             recoveredValue35 = recoveredValue1196;
                                             recoveredValue36 = recoveredValue1197;
                                             continue looprecoveredValue37;
                                          }
                                       }
                                       }
                                       case 1: {
                                       javax.imageio.stream.ImageOutputStream recoveredValue1198 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1198)).writeByte((int)(2));
                                       byte recoveredValue1199 = recoveredValue11[0];
                                       int recoveredValue1200 = (recoveredValue1199 << 4);
                                       byte recoveredValue1201 = recoveredValue11[1];
                                       int recoveredValue1202 = (recoveredValue1200 | recoveredValue1201);
                                       int recoveredValue1203 = recoveredValue1202;
                                       javax.imageio.stream.ImageOutputStream recoveredValue1204 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1204)).writeByte((int)(recoveredValue1203));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1205 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1205)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1206 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1206)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1207 = (int)(recoveredValue1019);
                                       int recoveredValue1208 = (int)(recoveredValue1175);
                                       int recoveredValue1209 = (int)(recoveredValue1176);
                                       int recoveredValue1210 = (int)(recoveredValue1203);
                                       int recoveredValue1211 = (int)(recoveredValue31);
                                       int recoveredValue1212 = (int)(recoveredValue1017);
                                       int recoveredValue1213 = (int)(recoveredValue1018);
                                       int recoveredValue1214 = (int)(recoveredValue42);
                                       int recoveredValue1215 = (int)(recoveredValue44);
                                       int recoveredValue1216 = (int)(recoveredValue1176);
                                       recoveredValue27 = recoveredValue1207;
                                       recoveredValue28 = recoveredValue1208;
                                       recoveredValue29 = recoveredValue1209;
                                       recoveredValue30 = recoveredValue1210;
                                       recoveredValue31 = recoveredValue1211;
                                       recoveredValue32 = recoveredValue1212;
                                       recoveredValue33 = recoveredValue1213;
                                       recoveredValue34 = recoveredValue1214;
                                       recoveredValue35 = recoveredValue1215;
                                       recoveredValue36 = recoveredValue1216;
                                       continue looprecoveredValue37;
                                       }
                                       default: {
                                       javax.imageio.stream.ImageOutputStream recoveredValue1217 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1217)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1218 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1218)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1219 = (int)(recoveredValue1019);
                                       int recoveredValue1220 = (int)(recoveredValue1175);
                                       int recoveredValue1221 = (int)(recoveredValue1176);
                                       int recoveredValue1222 = (int)(recoveredValue1014);
                                       int recoveredValue1223 = (int)(recoveredValue31);
                                       int recoveredValue1224 = (int)(recoveredValue1017);
                                       int recoveredValue1225 = (int)(recoveredValue1018);
                                       int recoveredValue1226 = (int)(recoveredValue42);
                                       int recoveredValue1227 = (int)(recoveredValue44);
                                       int recoveredValue1228 = (int)(recoveredValue1176);
                                       recoveredValue27 = recoveredValue1219;
                                       recoveredValue28 = recoveredValue1220;
                                       recoveredValue29 = recoveredValue1221;
                                       recoveredValue30 = recoveredValue1222;
                                       recoveredValue31 = recoveredValue1223;
                                       recoveredValue32 = recoveredValue1224;
                                       recoveredValue33 = recoveredValue1225;
                                       recoveredValue34 = recoveredValue1226;
                                       recoveredValue35 = recoveredValue1227;
                                       recoveredValue36 = recoveredValue1228;
                                       continue looprecoveredValue37;
                                       }
                                    }
                                 } else {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1229 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1229)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1230 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    int recoveredValue1231 = (recoveredValue1175 + 1);
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1230)).writeByte((int)(recoveredValue1231));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1232 = 0;
                                    int recoveredValue1233 = (int)(recoveredValue1014);
                                    int recoveredValue1234 = (int)(recoveredValue1232);
                                    int recoveredValue1235 = (int)(0);
                                    looprecoveredValue1236: while (true) {
                                       if (recoveredValue1235 >= recoveredValue1175) {
                                          int recoveredValue1237 = (recoveredValue1175 + 1);
                                          boolean recoveredValue1238 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1237));
                                          int recoveredValue1247;
                                          joinrecoveredValue1239: {
                                    if ((recoveredValue1238 ? 1 : 0) != 0) {
                                             recoveredValue1247 = (int)(recoveredValue31);
                                             break joinrecoveredValue1239;
                                          } else {
                                             byte recoveredValue1241 = recoveredValue11[recoveredValue1175];
                                             int recoveredValue1242 = (recoveredValue1241 << 4);
                                             int recoveredValue1243 = (recoveredValue1242 | 0);
                                             int recoveredValue1244 = recoveredValue1243;
                                             javax.imageio.stream.ImageOutputStream recoveredValue1245 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1245)).writeByte((int)(recoveredValue1244));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             recoveredValue1247 = (int)(recoveredValue1244);
                                             break joinrecoveredValue1239;
                                          }
                                          }
                                          int recoveredValue1248 = (recoveredValue1175 + 1);
                                          int recoveredValue1249 = (recoveredValue1248 / 2);
                                          double recoveredValue1250 = (double)(recoveredValue1249);
                                          double recoveredValue1251 = java.lang.Math.ceil((double)(recoveredValue1250));
                                          int recoveredValue1252 = (int)(recoveredValue1251);
                                          boolean recoveredValue1253 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1252));
                                          joinrecoveredValue1254: {
                                    if ((recoveredValue1253 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue1254;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue1256 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1256)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             
                                             break joinrecoveredValue1254;
                                          }
                                          }
                                          javax.imageio.stream.ImageOutputStream recoveredValue1258 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1258)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1259 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1259)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue1260 = (int)(recoveredValue1019);
                                          int recoveredValue1261 = (int)(recoveredValue1175);
                                          int recoveredValue1262 = (int)(recoveredValue1176);
                                          int recoveredValue1263 = (int)(recoveredValue1233);
                                          int recoveredValue1264 = (int)(recoveredValue1247);
                                          int recoveredValue1265 = (int)(recoveredValue1017);
                                          int recoveredValue1266 = (int)(recoveredValue1018);
                                          int recoveredValue1267 = (int)(recoveredValue42);
                                          int recoveredValue1268 = (int)(recoveredValue44);
                                          int recoveredValue1269 = (int)(recoveredValue1176);
                                          recoveredValue27 = recoveredValue1260;
                                          recoveredValue28 = recoveredValue1261;
                                          recoveredValue29 = recoveredValue1262;
                                          recoveredValue30 = recoveredValue1263;
                                          recoveredValue31 = recoveredValue1264;
                                          recoveredValue32 = recoveredValue1265;
                                          recoveredValue33 = recoveredValue1266;
                                          recoveredValue34 = recoveredValue1267;
                                          recoveredValue35 = recoveredValue1268;
                                          recoveredValue36 = recoveredValue1269;
                                          continue looprecoveredValue37;
                                       } else {
                                          byte recoveredValue1270 = recoveredValue11[recoveredValue1234];
                                          int recoveredValue1271 = (recoveredValue1270 << 4);
                                          int recoveredValue1272 = (recoveredValue1234 + 1);
                                          byte recoveredValue1273 = recoveredValue11[recoveredValue1272];
                                          int recoveredValue1274 = (recoveredValue1271 | recoveredValue1273);
                                          int recoveredValue1275 = recoveredValue1274;
                                          javax.imageio.stream.ImageOutputStream recoveredValue1276 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue1277 = recoveredValue1234 + (2);
                                          byte recoveredValue1278 = (byte)(recoveredValue1275);
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1276)).writeByte((int)(recoveredValue1278));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          int recoveredValue1279 = (int)(recoveredValue1275);
                                          int recoveredValue1280 = (int)(recoveredValue1277);
                                          int recoveredValue1281 = (int)(recoveredValue1277);
                                          recoveredValue1233 = recoveredValue1279;
                                          recoveredValue1234 = recoveredValue1280;
                                          recoveredValue1235 = recoveredValue1281;
                                          continue looprecoveredValue1236;
                                       }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue1282 = (arg1 - 2);
                              int recoveredValue1315;
                              int recoveredValue1316;
                              int recoveredValue1317;
                              joinrecoveredValue1283: {
                        if (recoveredValue40 != recoveredValue1282) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1284 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1284)).writeByte((int)(recoveredValue1019));
                                 int recoveredValue1285 = (recoveredValue1017 << 4);
                                 int recoveredValue1286 = (recoveredValue1285 | recoveredValue1018);
                                 int recoveredValue1287 = recoveredValue1286;
                                 javax.imageio.stream.ImageOutputStream recoveredValue1288 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1288)).writeByte((int)(recoveredValue1287));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 recoveredValue1315 = (int)(recoveredValue1019);
                        recoveredValue1316 = (int)(recoveredValue40);
                        recoveredValue1317 = (int)(recoveredValue1287);
                                 break joinrecoveredValue1283;
                              } else {
                                 int recoveredValue1290 = recoveredValue40 + (1);
                                 byte recoveredValue1291 = arg0[recoveredValue1290];
                                 if (recoveredValue1291 != recoveredValue1017) {
                                    int recoveredValue1292 = (recoveredValue1017 << 4);
                                    int recoveredValue1293 = (recoveredValue1292 | recoveredValue1018);
                                    int recoveredValue1294 = recoveredValue1293;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1295 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1295)).writeByte((int)(recoveredValue1019));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1296 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1296)).writeByte((int)(recoveredValue1294));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1297 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1297)).writeByte((int)(1));
                                    byte recoveredValue1298 = arg0[recoveredValue1290];
                                    int recoveredValue1299 = (recoveredValue1298 << 4);
                                    int recoveredValue1300 = (recoveredValue1299 | 0);
                                    int recoveredValue1301 = recoveredValue1300;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1302 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1302)).writeByte((int)(recoveredValue1301));
                                    byte recoveredValue1303 = arg0[recoveredValue1290];
                                    int recoveredValue1304 = (recoveredValue1303 << 4);
                                    int recoveredValue1305 = (recoveredValue1304 | 0);
                                    int recoveredValue1306 = recoveredValue1305;
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(4));
                                    recoveredValue1315 = (int)(recoveredValue1019);
                        recoveredValue1316 = (int)(recoveredValue1290);
                        recoveredValue1317 = (int)(recoveredValue1301);
                                    break joinrecoveredValue1283;
                                 } else {
                                    int recoveredValue1308 = (recoveredValue1017 << 4);
                                    int recoveredValue1309 = recoveredValue1019 + (1);
                                    int recoveredValue1310 = (recoveredValue1308 | recoveredValue1018);
                                    int recoveredValue1311 = recoveredValue1310;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1312 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1312)).writeByte((int)(recoveredValue1309));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1313 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1313)).writeByte((int)(recoveredValue1311));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    recoveredValue1315 = (int)(recoveredValue1309);
                        recoveredValue1316 = (int)(recoveredValue1290);
                        recoveredValue1317 = (int)(recoveredValue1311);
                                    break joinrecoveredValue1283;
                                 }
                              }
                              }
                              javax.imageio.stream.ImageOutputStream recoveredValue1318 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1318)).writeByte((int)(0));
                              javax.imageio.stream.ImageOutputStream recoveredValue1319 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1319)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue1320 = (int)(recoveredValue1315);
                              int recoveredValue1321 = (int)(recoveredValue28);
                              int recoveredValue1322 = (int)(recoveredValue1316);
                              int recoveredValue1323 = (int)(recoveredValue1317);
                              int recoveredValue1324 = (int)(recoveredValue31);
                              int recoveredValue1325 = (int)(recoveredValue1017);
                              int recoveredValue1326 = (int)(recoveredValue1018);
                              int recoveredValue1327 = (int)(recoveredValue42);
                              int recoveredValue1328 = (int)(recoveredValue44);
                              int recoveredValue1329 = (int)(recoveredValue1316);
                              recoveredValue27 = recoveredValue1320;
                              recoveredValue28 = recoveredValue1321;
                              recoveredValue29 = recoveredValue1322;
                              recoveredValue30 = recoveredValue1323;
                              recoveredValue31 = recoveredValue1324;
                              recoveredValue32 = recoveredValue1325;
                              recoveredValue33 = recoveredValue1326;
                              recoveredValue34 = recoveredValue1327;
                              recoveredValue35 = recoveredValue1328;
                              recoveredValue36 = recoveredValue1329;
                              continue looprecoveredValue37;
                           }
                        }
                     }
                  }
               } else {
                  if (recoveredValue28 < 4) {
                     int recoveredValue1340;
                     joinrecoveredValue1330: {
               if (recoveredValue28 <= -1) {
                        recoveredValue1340 = (int)(recoveredValue30);
                        break joinrecoveredValue1330;
                     } else {
                        javax.imageio.stream.ImageOutputStream recoveredValue1332 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue1332)).writeByte((int)(2));
                        byte recoveredValue1333 = recoveredValue11[0];
                        int recoveredValue1334 = (recoveredValue1333 << 4);
                        byte recoveredValue1335 = recoveredValue11[1];
                        int recoveredValue1336 = (recoveredValue1334 | recoveredValue1335);
                        int recoveredValue1337 = recoveredValue1336;
                        javax.imageio.stream.ImageOutputStream recoveredValue1338 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue1338)).writeByte((int)(recoveredValue1337));
                        this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                        recoveredValue1340 = (int)(recoveredValue1337);
                        break joinrecoveredValue1330;
                     }
                     }
                     int recoveredValue1341 = -1;
                     int recoveredValue1385;
                     int recoveredValue1386;
                     int recoveredValue1387;
                     int recoveredValue1388;
                     int recoveredValue1389;
                     int recoveredValue1390;
                     joinrecoveredValue1342: {
               if (recoveredValue44 != recoveredValue33) {
                        int recoveredValue1343 = recoveredValue27 + (1);
                        int recoveredValue1344 = (recoveredValue32 << 4);
                        int recoveredValue1345 = (recoveredValue1344 | recoveredValue33);
                        int recoveredValue1346 = recoveredValue1345;
                        javax.imageio.stream.ImageOutputStream recoveredValue1347 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue1347)).writeByte((int)(recoveredValue1343));
                        javax.imageio.stream.ImageOutputStream recoveredValue1348 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                        ((javax.imageio.stream.ImageOutputStream)(recoveredValue1348)).writeByte((int)(recoveredValue1346));
                        this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                        int recoveredValue1349 = 2;
                        byte recoveredValue1350 = recoveredValue44;
                        int recoveredValue1351 = (arg1 - 1);
                        if (recoveredValue40 >= recoveredValue1351) {
                           javax.imageio.stream.ImageOutputStream recoveredValue1352 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue1352)).writeByte((int)(1));
                           int recoveredValue1353 = (recoveredValue44 << 4);
                           int recoveredValue1354 = (recoveredValue1353 | 0);
                           int recoveredValue1355 = recoveredValue1354;
                           javax.imageio.stream.ImageOutputStream recoveredValue1356 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue1356)).writeByte((int)(recoveredValue1355));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                           int recoveredValue1357 = -1;
                           recoveredValue1385 = (int)(recoveredValue1357);
               recoveredValue1386 = (int)(recoveredValue40);
               recoveredValue1387 = (int)(recoveredValue1346);
               recoveredValue1388 = (int)(recoveredValue1350);
               recoveredValue1389 = (int)(recoveredValue33);
               recoveredValue1390 = (int)(recoveredValue40);
                           break joinrecoveredValue1342;
                        } else {
                           int recoveredValue1359 = recoveredValue40 + (1);
                           byte recoveredValue1360 = arg0[recoveredValue1359];
                           byte recoveredValue1361 = recoveredValue1360;
                           recoveredValue1385 = (int)(recoveredValue1349);
               recoveredValue1386 = (int)(recoveredValue1359);
               recoveredValue1387 = (int)(recoveredValue1346);
               recoveredValue1388 = (int)(recoveredValue1350);
               recoveredValue1389 = (int)(recoveredValue1361);
               recoveredValue1390 = (int)(recoveredValue1359);
                           break joinrecoveredValue1342;
                        }
                     } else {
                        int recoveredValue1363 = recoveredValue27 + (2);
                        if (recoveredValue1363 != 256) {
                           recoveredValue1385 = (int)(recoveredValue1363);
               recoveredValue1386 = (int)(recoveredValue40);
               recoveredValue1387 = (int)(recoveredValue1340);
               recoveredValue1388 = (int)(recoveredValue32);
               recoveredValue1389 = (int)(recoveredValue33);
               recoveredValue1390 = (int)(recoveredValue40);
                           break joinrecoveredValue1342;
                        } else {
                           javax.imageio.stream.ImageOutputStream recoveredValue1365 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           int recoveredValue1366 = (recoveredValue1363 - 1);
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue1365)).writeByte((int)(recoveredValue1366));
                           int recoveredValue1367 = (recoveredValue32 << 4);
                           int recoveredValue1368 = (recoveredValue1367 | recoveredValue33);
                           int recoveredValue1369 = recoveredValue1368;
                           javax.imageio.stream.ImageOutputStream recoveredValue1370 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue1370)).writeByte((int)(recoveredValue1369));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                           int recoveredValue1371 = 2;
                           int recoveredValue1372 = (arg1 - 1);
                           if (recoveredValue40 >= recoveredValue1372) {
                              javax.imageio.stream.ImageOutputStream recoveredValue1373 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1373)).writeByte((int)(1));
                              int recoveredValue1374 = (recoveredValue33 << 4);
                              int recoveredValue1375 = (recoveredValue1374 | 0);
                              int recoveredValue1376 = recoveredValue1375;
                              javax.imageio.stream.ImageOutputStream recoveredValue1377 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1377)).writeByte((int)(recoveredValue1376));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue1378 = -1;
                              recoveredValue1385 = (int)(recoveredValue1378);
               recoveredValue1386 = (int)(recoveredValue40);
               recoveredValue1387 = (int)(recoveredValue1369);
               recoveredValue1388 = (int)(recoveredValue32);
               recoveredValue1389 = (int)(recoveredValue33);
               recoveredValue1390 = (int)(recoveredValue40);
                              break joinrecoveredValue1342;
                           } else {
                              int recoveredValue1380 = recoveredValue40 + (1);
                              int recoveredValue1381 = recoveredValue33;
                              byte recoveredValue1382 = arg0[recoveredValue1380];
                              byte recoveredValue1383 = recoveredValue1382;
                              recoveredValue1385 = (int)(recoveredValue1371);
               recoveredValue1386 = (int)(recoveredValue1380);
               recoveredValue1387 = (int)(recoveredValue1369);
               recoveredValue1388 = (int)(recoveredValue1381);
               recoveredValue1389 = (int)(recoveredValue1383);
               recoveredValue1390 = (int)(recoveredValue1380);
                              break joinrecoveredValue1342;
                           }
                        }
                     }
                     }
                     int recoveredValue1391 = (arg1 - 2);
                     if (recoveredValue1390 < recoveredValue1391) {
                        int recoveredValue1392 = (int)(recoveredValue1385);
                        int recoveredValue1393 = (int)(recoveredValue1341);
                        int recoveredValue1394 = (int)(recoveredValue1386);
                        int recoveredValue1395 = (int)(recoveredValue1387);
                        int recoveredValue1396 = (int)(recoveredValue31);
                        int recoveredValue1397 = (int)(recoveredValue1388);
                        int recoveredValue1398 = (int)(recoveredValue1389);
                        int recoveredValue1399 = (int)(recoveredValue42);
                        int recoveredValue1400 = (int)(recoveredValue44);
                        recoveredValue17 = recoveredValue1392;
                        recoveredValue18 = recoveredValue1393;
                        recoveredValue19 = recoveredValue1394;
                        recoveredValue20 = recoveredValue1395;
                        recoveredValue21 = recoveredValue1396;
                        recoveredValue22 = recoveredValue1397;
                        recoveredValue23 = recoveredValue1398;
                        recoveredValue24 = recoveredValue1399;
                        recoveredValue25 = recoveredValue1400;
                        continue looprecoveredValue26;
                     } else {
                        if (recoveredValue1341 != -1) {
                           if (recoveredValue1341 <= -1) {
                              javax.imageio.stream.ImageOutputStream recoveredValue1401 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1401)).writeByte((int)(0));
                              javax.imageio.stream.ImageOutputStream recoveredValue1402 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1402)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue1403 = (int)(recoveredValue1385);
                              int recoveredValue1404 = (int)(recoveredValue1341);
                              int recoveredValue1405 = (int)(recoveredValue1386);
                              int recoveredValue1406 = (int)(recoveredValue1387);
                              int recoveredValue1407 = (int)(recoveredValue31);
                              int recoveredValue1408 = (int)(recoveredValue1388);
                              int recoveredValue1409 = (int)(recoveredValue1389);
                              int recoveredValue1410 = (int)(recoveredValue42);
                              int recoveredValue1411 = (int)(recoveredValue44);
                              int recoveredValue1412 = (int)(recoveredValue1386);
                              recoveredValue27 = recoveredValue1403;
                              recoveredValue28 = recoveredValue1404;
                              recoveredValue29 = recoveredValue1405;
                              recoveredValue30 = recoveredValue1406;
                              recoveredValue31 = recoveredValue1407;
                              recoveredValue32 = recoveredValue1408;
                              recoveredValue33 = recoveredValue1409;
                              recoveredValue34 = recoveredValue1410;
                              recoveredValue35 = recoveredValue1411;
                              recoveredValue36 = recoveredValue1412;
                              continue looprecoveredValue37;
                           } else {
                              int recoveredValue1413 = (arg1 - 2);
                              int recoveredValue1420;
                              int recoveredValue1421;
                              joinrecoveredValue1414: {
                        if (recoveredValue1386 != recoveredValue1413) {
                                 recoveredValue1420 = (int)(recoveredValue1341);
                        recoveredValue1421 = (int)(recoveredValue1386);
                                 break joinrecoveredValue1414;
                              } else {
                                 int recoveredValue1416 = recoveredValue1341 + (1);
                                 int recoveredValue1417 = recoveredValue1386 + (1);
                                 byte recoveredValue1418 = arg0[recoveredValue1417];
                                 recoveredValue11[recoveredValue1416] = recoveredValue1418;
                                 recoveredValue1420 = (int)(recoveredValue1416);
                        recoveredValue1421 = (int)(recoveredValue1417);
                                 break joinrecoveredValue1414;
                              }
                              }
                              if (recoveredValue1420 < 2) {
                                 switch (recoveredValue1420) {
                                    case 0: {
                                    com.spire.presentation.packages.spronfa recoveredValue1422 = (com.spire.presentation.packages.spronfa)(this);
                                    looprecoveredValue1423: while (true) {
                                       if (0 != 0) {
                                          com.spire.presentation.packages.spronfa recoveredValue1424 = (com.spire.presentation.packages.spronfa)(recoveredValue1422);
                                          recoveredValue1422 = recoveredValue1424;
                                          continue looprecoveredValue1423;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue1425 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1425)).writeByte((int)(1));
                                          byte recoveredValue1426 = recoveredValue11[0];
                                          int recoveredValue1427 = (recoveredValue1426 << 4);
                                          int recoveredValue1428 = (recoveredValue1427 | 0);
                                          int recoveredValue1429 = recoveredValue1428;
                                          javax.imageio.stream.ImageOutputStream recoveredValue1430 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1430)).writeByte((int)(recoveredValue1429));
                                          recoveredValue1422.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1431 = ((com.spire.presentation.packages.spronfa)(recoveredValue1422)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1431)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1432 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1432)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue1433 = (int)(recoveredValue1385);
                                          int recoveredValue1434 = (int)(recoveredValue1420);
                                          int recoveredValue1435 = (int)(recoveredValue1421);
                                          int recoveredValue1436 = (int)(recoveredValue1387);
                                          int recoveredValue1437 = (int)(recoveredValue31);
                                          int recoveredValue1438 = (int)(recoveredValue1388);
                                          int recoveredValue1439 = (int)(recoveredValue1389);
                                          int recoveredValue1440 = (int)(recoveredValue42);
                                          int recoveredValue1441 = (int)(recoveredValue44);
                                          int recoveredValue1442 = (int)(recoveredValue1421);
                                          recoveredValue27 = recoveredValue1433;
                                          recoveredValue28 = recoveredValue1434;
                                          recoveredValue29 = recoveredValue1435;
                                          recoveredValue30 = recoveredValue1436;
                                          recoveredValue31 = recoveredValue1437;
                                          recoveredValue32 = recoveredValue1438;
                                          recoveredValue33 = recoveredValue1439;
                                          recoveredValue34 = recoveredValue1440;
                                          recoveredValue35 = recoveredValue1441;
                                          recoveredValue36 = recoveredValue1442;
                                          continue looprecoveredValue37;
                                       }
                                    }
                                    }
                                    case 1: {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1443 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1443)).writeByte((int)(2));
                                    byte recoveredValue1444 = recoveredValue11[0];
                                    int recoveredValue1445 = (recoveredValue1444 << 4);
                                    byte recoveredValue1446 = recoveredValue11[1];
                                    int recoveredValue1447 = (recoveredValue1445 | recoveredValue1446);
                                    int recoveredValue1448 = recoveredValue1447;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1449 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1449)).writeByte((int)(recoveredValue1448));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1450 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1450)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1451 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1451)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1452 = (int)(recoveredValue1385);
                                    int recoveredValue1453 = (int)(recoveredValue1420);
                                    int recoveredValue1454 = (int)(recoveredValue1421);
                                    int recoveredValue1455 = (int)(recoveredValue1448);
                                    int recoveredValue1456 = (int)(recoveredValue31);
                                    int recoveredValue1457 = (int)(recoveredValue1388);
                                    int recoveredValue1458 = (int)(recoveredValue1389);
                                    int recoveredValue1459 = (int)(recoveredValue42);
                                    int recoveredValue1460 = (int)(recoveredValue44);
                                    int recoveredValue1461 = (int)(recoveredValue1421);
                                    recoveredValue27 = recoveredValue1452;
                                    recoveredValue28 = recoveredValue1453;
                                    recoveredValue29 = recoveredValue1454;
                                    recoveredValue30 = recoveredValue1455;
                                    recoveredValue31 = recoveredValue1456;
                                    recoveredValue32 = recoveredValue1457;
                                    recoveredValue33 = recoveredValue1458;
                                    recoveredValue34 = recoveredValue1459;
                                    recoveredValue35 = recoveredValue1460;
                                    recoveredValue36 = recoveredValue1461;
                                    continue looprecoveredValue37;
                                    }
                                    default: {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1462 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1462)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1463 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1463)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1464 = (int)(recoveredValue1385);
                                    int recoveredValue1465 = (int)(recoveredValue1420);
                                    int recoveredValue1466 = (int)(recoveredValue1421);
                                    int recoveredValue1467 = (int)(recoveredValue1387);
                                    int recoveredValue1468 = (int)(recoveredValue31);
                                    int recoveredValue1469 = (int)(recoveredValue1388);
                                    int recoveredValue1470 = (int)(recoveredValue1389);
                                    int recoveredValue1471 = (int)(recoveredValue42);
                                    int recoveredValue1472 = (int)(recoveredValue44);
                                    int recoveredValue1473 = (int)(recoveredValue1421);
                                    recoveredValue27 = recoveredValue1464;
                                    recoveredValue28 = recoveredValue1465;
                                    recoveredValue29 = recoveredValue1466;
                                    recoveredValue30 = recoveredValue1467;
                                    recoveredValue31 = recoveredValue1468;
                                    recoveredValue32 = recoveredValue1469;
                                    recoveredValue33 = recoveredValue1470;
                                    recoveredValue34 = recoveredValue1471;
                                    recoveredValue35 = recoveredValue1472;
                                    recoveredValue36 = recoveredValue1473;
                                    continue looprecoveredValue37;
                                    }
                                 }
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1474 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1474)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue1475 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue1476 = (recoveredValue1420 + 1);
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1475)).writeByte((int)(recoveredValue1476));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue1477 = 0;
                                 int recoveredValue1478 = (int)(recoveredValue1387);
                                 int recoveredValue1479 = (int)(recoveredValue1477);
                                 int recoveredValue1480 = (int)(0);
                                 looprecoveredValue1481: while (true) {
                                    if (recoveredValue1480 >= recoveredValue1420) {
                                       int recoveredValue1482 = (recoveredValue1420 + 1);
                                       boolean recoveredValue1483 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1482));
                                       int recoveredValue1492;
                                       joinrecoveredValue1484: {
                                 if ((recoveredValue1483 ? 1 : 0) != 0) {
                                          recoveredValue1492 = (int)(recoveredValue31);
                                          break joinrecoveredValue1484;
                                       } else {
                                          byte recoveredValue1486 = recoveredValue11[recoveredValue1420];
                                          int recoveredValue1487 = (recoveredValue1486 << 4);
                                          int recoveredValue1488 = (recoveredValue1487 | 0);
                                          int recoveredValue1489 = recoveredValue1488;
                                          javax.imageio.stream.ImageOutputStream recoveredValue1490 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1490)).writeByte((int)(recoveredValue1489));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          recoveredValue1492 = (int)(recoveredValue1489);
                                          break joinrecoveredValue1484;
                                       }
                                       }
                                       int recoveredValue1493 = (recoveredValue1420 + 1);
                                       int recoveredValue1494 = (recoveredValue1493 / 2);
                                       double recoveredValue1495 = (double)(recoveredValue1494);
                                       double recoveredValue1496 = java.lang.Math.ceil((double)(recoveredValue1495));
                                       int recoveredValue1497 = (int)(recoveredValue1496);
                                       boolean recoveredValue1498 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1497));
                                       joinrecoveredValue1499: {
                                 if ((recoveredValue1498 ? 1 : 0) != 0) {
                                          
                                          break joinrecoveredValue1499;
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue1501 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1501)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          
                                          break joinrecoveredValue1499;
                                       }
                                       }
                                       javax.imageio.stream.ImageOutputStream recoveredValue1503 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1503)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1504 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1504)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1505 = (int)(recoveredValue1385);
                                       int recoveredValue1506 = (int)(recoveredValue1420);
                                       int recoveredValue1507 = (int)(recoveredValue1421);
                                       int recoveredValue1508 = (int)(recoveredValue1478);
                                       int recoveredValue1509 = (int)(recoveredValue1492);
                                       int recoveredValue1510 = (int)(recoveredValue1388);
                                       int recoveredValue1511 = (int)(recoveredValue1389);
                                       int recoveredValue1512 = (int)(recoveredValue42);
                                       int recoveredValue1513 = (int)(recoveredValue44);
                                       int recoveredValue1514 = (int)(recoveredValue1421);
                                       recoveredValue27 = recoveredValue1505;
                                       recoveredValue28 = recoveredValue1506;
                                       recoveredValue29 = recoveredValue1507;
                                       recoveredValue30 = recoveredValue1508;
                                       recoveredValue31 = recoveredValue1509;
                                       recoveredValue32 = recoveredValue1510;
                                       recoveredValue33 = recoveredValue1511;
                                       recoveredValue34 = recoveredValue1512;
                                       recoveredValue35 = recoveredValue1513;
                                       recoveredValue36 = recoveredValue1514;
                                       continue looprecoveredValue37;
                                    } else {
                                       byte recoveredValue1515 = recoveredValue11[recoveredValue1479];
                                       int recoveredValue1516 = (recoveredValue1515 << 4);
                                       int recoveredValue1517 = (recoveredValue1479 + 1);
                                       byte recoveredValue1518 = recoveredValue11[recoveredValue1517];
                                       int recoveredValue1519 = (recoveredValue1516 | recoveredValue1518);
                                       int recoveredValue1520 = recoveredValue1519;
                                       javax.imageio.stream.ImageOutputStream recoveredValue1521 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue1522 = recoveredValue1479 + (2);
                                       byte recoveredValue1523 = (byte)(recoveredValue1520);
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1521)).writeByte((int)(recoveredValue1523));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                       int recoveredValue1524 = (int)(recoveredValue1520);
                                       int recoveredValue1525 = (int)(recoveredValue1522);
                                       int recoveredValue1526 = (int)(recoveredValue1522);
                                       recoveredValue1478 = recoveredValue1524;
                                       recoveredValue1479 = recoveredValue1525;
                                       recoveredValue1480 = recoveredValue1526;
                                       continue looprecoveredValue1481;
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue1385 < 2) {
                              if (recoveredValue1341 <= -1) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1527 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1527)).writeByte((int)(0));
                                 javax.imageio.stream.ImageOutputStream recoveredValue1528 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1528)).writeByte((int)(0));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue1529 = (int)(recoveredValue1385);
                                 int recoveredValue1530 = (int)(recoveredValue1341);
                                 int recoveredValue1531 = (int)(recoveredValue1386);
                                 int recoveredValue1532 = (int)(recoveredValue1387);
                                 int recoveredValue1533 = (int)(recoveredValue31);
                                 int recoveredValue1534 = (int)(recoveredValue1388);
                                 int recoveredValue1535 = (int)(recoveredValue1389);
                                 int recoveredValue1536 = (int)(recoveredValue42);
                                 int recoveredValue1537 = (int)(recoveredValue44);
                                 int recoveredValue1538 = (int)(recoveredValue1386);
                                 recoveredValue27 = recoveredValue1529;
                                 recoveredValue28 = recoveredValue1530;
                                 recoveredValue29 = recoveredValue1531;
                                 recoveredValue30 = recoveredValue1532;
                                 recoveredValue31 = recoveredValue1533;
                                 recoveredValue32 = recoveredValue1534;
                                 recoveredValue33 = recoveredValue1535;
                                 recoveredValue34 = recoveredValue1536;
                                 recoveredValue35 = recoveredValue1537;
                                 recoveredValue36 = recoveredValue1538;
                                 continue looprecoveredValue37;
                              } else {
                                 int recoveredValue1539 = (arg1 - 2);
                                 int recoveredValue1546;
                                 int recoveredValue1547;
                                 joinrecoveredValue1540: {
                           if (recoveredValue1386 != recoveredValue1539) {
                                    recoveredValue1546 = (int)(recoveredValue1341);
                           recoveredValue1547 = (int)(recoveredValue1386);
                                    break joinrecoveredValue1540;
                                 } else {
                                    int recoveredValue1542 = recoveredValue1341 + (1);
                                    int recoveredValue1543 = recoveredValue1386 + (1);
                                    byte recoveredValue1544 = arg0[recoveredValue1543];
                                    recoveredValue11[recoveredValue1542] = recoveredValue1544;
                                    recoveredValue1546 = (int)(recoveredValue1542);
                           recoveredValue1547 = (int)(recoveredValue1543);
                                    break joinrecoveredValue1540;
                                 }
                                 }
                                 if (recoveredValue1546 < 2) {
                                    switch (recoveredValue1546) {
                                       case 0: {
                                       com.spire.presentation.packages.spronfa recoveredValue1548 = (com.spire.presentation.packages.spronfa)(this);
                                       looprecoveredValue1549: while (true) {
                                          if (0 != 0) {
                                             com.spire.presentation.packages.spronfa recoveredValue1550 = (com.spire.presentation.packages.spronfa)(recoveredValue1548);
                                             recoveredValue1548 = recoveredValue1550;
                                             continue looprecoveredValue1549;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue1551 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1551)).writeByte((int)(1));
                                             byte recoveredValue1552 = recoveredValue11[0];
                                             int recoveredValue1553 = (recoveredValue1552 << 4);
                                             int recoveredValue1554 = (recoveredValue1553 | 0);
                                             int recoveredValue1555 = recoveredValue1554;
                                             javax.imageio.stream.ImageOutputStream recoveredValue1556 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1556)).writeByte((int)(recoveredValue1555));
                                             recoveredValue1548.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1557 = ((com.spire.presentation.packages.spronfa)(recoveredValue1548)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1557)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1558 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1558)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue1559 = (int)(recoveredValue1385);
                                             int recoveredValue1560 = (int)(recoveredValue1546);
                                             int recoveredValue1561 = (int)(recoveredValue1547);
                                             int recoveredValue1562 = (int)(recoveredValue1387);
                                             int recoveredValue1563 = (int)(recoveredValue31);
                                             int recoveredValue1564 = (int)(recoveredValue1388);
                                             int recoveredValue1565 = (int)(recoveredValue1389);
                                             int recoveredValue1566 = (int)(recoveredValue42);
                                             int recoveredValue1567 = (int)(recoveredValue44);
                                             int recoveredValue1568 = (int)(recoveredValue1547);
                                             recoveredValue27 = recoveredValue1559;
                                             recoveredValue28 = recoveredValue1560;
                                             recoveredValue29 = recoveredValue1561;
                                             recoveredValue30 = recoveredValue1562;
                                             recoveredValue31 = recoveredValue1563;
                                             recoveredValue32 = recoveredValue1564;
                                             recoveredValue33 = recoveredValue1565;
                                             recoveredValue34 = recoveredValue1566;
                                             recoveredValue35 = recoveredValue1567;
                                             recoveredValue36 = recoveredValue1568;
                                             continue looprecoveredValue37;
                                          }
                                       }
                                       }
                                       case 1: {
                                       javax.imageio.stream.ImageOutputStream recoveredValue1569 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1569)).writeByte((int)(2));
                                       byte recoveredValue1570 = recoveredValue11[0];
                                       int recoveredValue1571 = (recoveredValue1570 << 4);
                                       byte recoveredValue1572 = recoveredValue11[1];
                                       int recoveredValue1573 = (recoveredValue1571 | recoveredValue1572);
                                       int recoveredValue1574 = recoveredValue1573;
                                       javax.imageio.stream.ImageOutputStream recoveredValue1575 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1575)).writeByte((int)(recoveredValue1574));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1576 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1576)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1577 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1577)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1578 = (int)(recoveredValue1385);
                                       int recoveredValue1579 = (int)(recoveredValue1546);
                                       int recoveredValue1580 = (int)(recoveredValue1547);
                                       int recoveredValue1581 = (int)(recoveredValue1574);
                                       int recoveredValue1582 = (int)(recoveredValue31);
                                       int recoveredValue1583 = (int)(recoveredValue1388);
                                       int recoveredValue1584 = (int)(recoveredValue1389);
                                       int recoveredValue1585 = (int)(recoveredValue42);
                                       int recoveredValue1586 = (int)(recoveredValue44);
                                       int recoveredValue1587 = (int)(recoveredValue1547);
                                       recoveredValue27 = recoveredValue1578;
                                       recoveredValue28 = recoveredValue1579;
                                       recoveredValue29 = recoveredValue1580;
                                       recoveredValue30 = recoveredValue1581;
                                       recoveredValue31 = recoveredValue1582;
                                       recoveredValue32 = recoveredValue1583;
                                       recoveredValue33 = recoveredValue1584;
                                       recoveredValue34 = recoveredValue1585;
                                       recoveredValue35 = recoveredValue1586;
                                       recoveredValue36 = recoveredValue1587;
                                       continue looprecoveredValue37;
                                       }
                                       default: {
                                       javax.imageio.stream.ImageOutputStream recoveredValue1588 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1588)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1589 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1589)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1590 = (int)(recoveredValue1385);
                                       int recoveredValue1591 = (int)(recoveredValue1546);
                                       int recoveredValue1592 = (int)(recoveredValue1547);
                                       int recoveredValue1593 = (int)(recoveredValue1387);
                                       int recoveredValue1594 = (int)(recoveredValue31);
                                       int recoveredValue1595 = (int)(recoveredValue1388);
                                       int recoveredValue1596 = (int)(recoveredValue1389);
                                       int recoveredValue1597 = (int)(recoveredValue42);
                                       int recoveredValue1598 = (int)(recoveredValue44);
                                       int recoveredValue1599 = (int)(recoveredValue1547);
                                       recoveredValue27 = recoveredValue1590;
                                       recoveredValue28 = recoveredValue1591;
                                       recoveredValue29 = recoveredValue1592;
                                       recoveredValue30 = recoveredValue1593;
                                       recoveredValue31 = recoveredValue1594;
                                       recoveredValue32 = recoveredValue1595;
                                       recoveredValue33 = recoveredValue1596;
                                       recoveredValue34 = recoveredValue1597;
                                       recoveredValue35 = recoveredValue1598;
                                       recoveredValue36 = recoveredValue1599;
                                       continue looprecoveredValue37;
                                       }
                                    }
                                 } else {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1600 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1600)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1601 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    int recoveredValue1602 = (recoveredValue1546 + 1);
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1601)).writeByte((int)(recoveredValue1602));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1603 = 0;
                                    int recoveredValue1604 = (int)(recoveredValue1387);
                                    int recoveredValue1605 = (int)(recoveredValue1603);
                                    int recoveredValue1606 = (int)(0);
                                    looprecoveredValue1607: while (true) {
                                       if (recoveredValue1606 >= recoveredValue1546) {
                                          int recoveredValue1608 = (recoveredValue1546 + 1);
                                          boolean recoveredValue1609 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1608));
                                          int recoveredValue1618;
                                          joinrecoveredValue1610: {
                                    if ((recoveredValue1609 ? 1 : 0) != 0) {
                                             recoveredValue1618 = (int)(recoveredValue31);
                                             break joinrecoveredValue1610;
                                          } else {
                                             byte recoveredValue1612 = recoveredValue11[recoveredValue1546];
                                             int recoveredValue1613 = (recoveredValue1612 << 4);
                                             int recoveredValue1614 = (recoveredValue1613 | 0);
                                             int recoveredValue1615 = recoveredValue1614;
                                             javax.imageio.stream.ImageOutputStream recoveredValue1616 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1616)).writeByte((int)(recoveredValue1615));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             recoveredValue1618 = (int)(recoveredValue1615);
                                             break joinrecoveredValue1610;
                                          }
                                          }
                                          int recoveredValue1619 = (recoveredValue1546 + 1);
                                          int recoveredValue1620 = (recoveredValue1619 / 2);
                                          double recoveredValue1621 = (double)(recoveredValue1620);
                                          double recoveredValue1622 = java.lang.Math.ceil((double)(recoveredValue1621));
                                          int recoveredValue1623 = (int)(recoveredValue1622);
                                          boolean recoveredValue1624 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1623));
                                          joinrecoveredValue1625: {
                                    if ((recoveredValue1624 ? 1 : 0) != 0) {
                                             
                                             break joinrecoveredValue1625;
                                          } else {
                                             javax.imageio.stream.ImageOutputStream recoveredValue1627 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1627)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             
                                             break joinrecoveredValue1625;
                                          }
                                          }
                                          javax.imageio.stream.ImageOutputStream recoveredValue1629 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1629)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1630 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1630)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue1631 = (int)(recoveredValue1385);
                                          int recoveredValue1632 = (int)(recoveredValue1546);
                                          int recoveredValue1633 = (int)(recoveredValue1547);
                                          int recoveredValue1634 = (int)(recoveredValue1604);
                                          int recoveredValue1635 = (int)(recoveredValue1618);
                                          int recoveredValue1636 = (int)(recoveredValue1388);
                                          int recoveredValue1637 = (int)(recoveredValue1389);
                                          int recoveredValue1638 = (int)(recoveredValue42);
                                          int recoveredValue1639 = (int)(recoveredValue44);
                                          int recoveredValue1640 = (int)(recoveredValue1547);
                                          recoveredValue27 = recoveredValue1631;
                                          recoveredValue28 = recoveredValue1632;
                                          recoveredValue29 = recoveredValue1633;
                                          recoveredValue30 = recoveredValue1634;
                                          recoveredValue31 = recoveredValue1635;
                                          recoveredValue32 = recoveredValue1636;
                                          recoveredValue33 = recoveredValue1637;
                                          recoveredValue34 = recoveredValue1638;
                                          recoveredValue35 = recoveredValue1639;
                                          recoveredValue36 = recoveredValue1640;
                                          continue looprecoveredValue37;
                                       } else {
                                          byte recoveredValue1641 = recoveredValue11[recoveredValue1605];
                                          int recoveredValue1642 = (recoveredValue1641 << 4);
                                          int recoveredValue1643 = (recoveredValue1605 + 1);
                                          byte recoveredValue1644 = recoveredValue11[recoveredValue1643];
                                          int recoveredValue1645 = (recoveredValue1642 | recoveredValue1644);
                                          int recoveredValue1646 = recoveredValue1645;
                                          javax.imageio.stream.ImageOutputStream recoveredValue1647 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue1648 = recoveredValue1605 + (2);
                                          byte recoveredValue1649 = (byte)(recoveredValue1646);
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1647)).writeByte((int)(recoveredValue1649));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                          int recoveredValue1650 = (int)(recoveredValue1646);
                                          int recoveredValue1651 = (int)(recoveredValue1648);
                                          int recoveredValue1652 = (int)(recoveredValue1648);
                                          recoveredValue1604 = recoveredValue1650;
                                          recoveredValue1605 = recoveredValue1651;
                                          recoveredValue1606 = recoveredValue1652;
                                          continue looprecoveredValue1607;
                                       }
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue1653 = (arg1 - 2);
                              int recoveredValue1686;
                              int recoveredValue1687;
                              int recoveredValue1688;
                              joinrecoveredValue1654: {
                        if (recoveredValue1386 != recoveredValue1653) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1655 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1655)).writeByte((int)(recoveredValue1385));
                                 int recoveredValue1656 = (recoveredValue1388 << 4);
                                 int recoveredValue1657 = (recoveredValue1656 | recoveredValue1389);
                                 int recoveredValue1658 = recoveredValue1657;
                                 javax.imageio.stream.ImageOutputStream recoveredValue1659 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1659)).writeByte((int)(recoveredValue1658));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 recoveredValue1686 = (int)(recoveredValue1385);
                        recoveredValue1687 = (int)(recoveredValue1386);
                        recoveredValue1688 = (int)(recoveredValue1658);
                                 break joinrecoveredValue1654;
                              } else {
                                 int recoveredValue1661 = recoveredValue1386 + (1);
                                 byte recoveredValue1662 = arg0[recoveredValue1661];
                                 if (recoveredValue1662 != recoveredValue1388) {
                                    int recoveredValue1663 = (recoveredValue1388 << 4);
                                    int recoveredValue1664 = (recoveredValue1663 | recoveredValue1389);
                                    int recoveredValue1665 = recoveredValue1664;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1666 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1666)).writeByte((int)(recoveredValue1385));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1667 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1667)).writeByte((int)(recoveredValue1665));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1668 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1668)).writeByte((int)(1));
                                    byte recoveredValue1669 = arg0[recoveredValue1661];
                                    int recoveredValue1670 = (recoveredValue1669 << 4);
                                    int recoveredValue1671 = (recoveredValue1670 | 0);
                                    int recoveredValue1672 = recoveredValue1671;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1673 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1673)).writeByte((int)(recoveredValue1672));
                                    byte recoveredValue1674 = arg0[recoveredValue1661];
                                    int recoveredValue1675 = (recoveredValue1674 << 4);
                                    int recoveredValue1676 = (recoveredValue1675 | 0);
                                    int recoveredValue1677 = recoveredValue1676;
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(4));
                                    recoveredValue1686 = (int)(recoveredValue1385);
                        recoveredValue1687 = (int)(recoveredValue1661);
                        recoveredValue1688 = (int)(recoveredValue1672);
                                    break joinrecoveredValue1654;
                                 } else {
                                    int recoveredValue1679 = (recoveredValue1388 << 4);
                                    int recoveredValue1680 = recoveredValue1385 + (1);
                                    int recoveredValue1681 = (recoveredValue1679 | recoveredValue1389);
                                    int recoveredValue1682 = recoveredValue1681;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1683 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1683)).writeByte((int)(recoveredValue1680));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1684 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1684)).writeByte((int)(recoveredValue1682));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    recoveredValue1686 = (int)(recoveredValue1680);
                        recoveredValue1687 = (int)(recoveredValue1661);
                        recoveredValue1688 = (int)(recoveredValue1682);
                                    break joinrecoveredValue1654;
                                 }
                              }
                              }
                              javax.imageio.stream.ImageOutputStream recoveredValue1689 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1689)).writeByte((int)(0));
                              javax.imageio.stream.ImageOutputStream recoveredValue1690 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1690)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue1691 = (int)(recoveredValue1686);
                              int recoveredValue1692 = (int)(recoveredValue1341);
                              int recoveredValue1693 = (int)(recoveredValue1687);
                              int recoveredValue1694 = (int)(recoveredValue1688);
                              int recoveredValue1695 = (int)(recoveredValue31);
                              int recoveredValue1696 = (int)(recoveredValue1388);
                              int recoveredValue1697 = (int)(recoveredValue1389);
                              int recoveredValue1698 = (int)(recoveredValue42);
                              int recoveredValue1699 = (int)(recoveredValue44);
                              int recoveredValue1700 = (int)(recoveredValue1687);
                              recoveredValue27 = recoveredValue1691;
                              recoveredValue28 = recoveredValue1692;
                              recoveredValue29 = recoveredValue1693;
                              recoveredValue30 = recoveredValue1694;
                              recoveredValue31 = recoveredValue1695;
                              recoveredValue32 = recoveredValue1696;
                              recoveredValue33 = recoveredValue1697;
                              recoveredValue34 = recoveredValue1698;
                              recoveredValue35 = recoveredValue1699;
                              recoveredValue36 = recoveredValue1700;
                              continue looprecoveredValue37;
                           }
                        }
                     }
                  } else {
                     javax.imageio.stream.ImageOutputStream recoveredValue1701 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue1701)).writeByte((int)(0));
                     javax.imageio.stream.ImageOutputStream recoveredValue1702 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                     int recoveredValue1703 = (recoveredValue28 - 1);
                     ((javax.imageio.stream.ImageOutputStream)(recoveredValue1702)).writeByte((int)(recoveredValue1703));
                     this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                     int recoveredValue1704 = 0;
                     int recoveredValue1705 = (int)(recoveredValue30);
                     int recoveredValue1706 = (int)(recoveredValue1704);
                     int recoveredValue1707 = (int)(0);
                     looprecoveredValue1708: while (true) {
                        int recoveredValue1709 = (recoveredValue28 - 2);
                        if (recoveredValue1707 >= recoveredValue1709) {
                           int recoveredValue1710 = (recoveredValue28 - 1);
                           boolean recoveredValue1711 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1710));
                           int recoveredValue1721;
                           joinrecoveredValue1712: {
                     if ((recoveredValue1711 ? 1 : 0) != 0) {
                              recoveredValue1721 = (int)(recoveredValue31);
                              break joinrecoveredValue1712;
                           } else {
                              int recoveredValue1714 = (recoveredValue28 - 2);
                              byte recoveredValue1715 = recoveredValue11[recoveredValue1714];
                              int recoveredValue1716 = (recoveredValue1715 << 4);
                              int recoveredValue1717 = (recoveredValue1716 | 0);
                              int recoveredValue1718 = recoveredValue1717;
                              javax.imageio.stream.ImageOutputStream recoveredValue1719 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1719)).writeByte((int)(recoveredValue1718));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                              recoveredValue1721 = (int)(recoveredValue1718);
                              break joinrecoveredValue1712;
                           }
                           }
                           int recoveredValue1722 = (recoveredValue28 - 1);
                           int recoveredValue1723 = (recoveredValue1722 / 2);
                           double recoveredValue1724 = (double)(recoveredValue1723);
                           double recoveredValue1725 = java.lang.Math.ceil((double)(recoveredValue1724));
                           int recoveredValue1726 = (int)(recoveredValue1725);
                           boolean recoveredValue1727 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1726));
                           joinrecoveredValue1728: {
                     if ((recoveredValue1727 ? 1 : 0) != 0) {
                              
                              break joinrecoveredValue1728;
                           } else {
                              javax.imageio.stream.ImageOutputStream recoveredValue1730 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1730)).writeByte((int)(0));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                              
                              break joinrecoveredValue1728;
                           }
                           }
                           int recoveredValue1732 = -1;
                           int recoveredValue1776;
                           int recoveredValue1777;
                           int recoveredValue1778;
                           int recoveredValue1779;
                           int recoveredValue1780;
                           int recoveredValue1781;
                           joinrecoveredValue1733: {
                     if (recoveredValue44 != recoveredValue33) {
                              int recoveredValue1734 = recoveredValue27 + (1);
                              int recoveredValue1735 = (recoveredValue32 << 4);
                              int recoveredValue1736 = (recoveredValue1735 | recoveredValue33);
                              int recoveredValue1737 = recoveredValue1736;
                              javax.imageio.stream.ImageOutputStream recoveredValue1738 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1738)).writeByte((int)(recoveredValue1734));
                              javax.imageio.stream.ImageOutputStream recoveredValue1739 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                              ((javax.imageio.stream.ImageOutputStream)(recoveredValue1739)).writeByte((int)(recoveredValue1737));
                              this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                              int recoveredValue1740 = 2;
                              byte recoveredValue1741 = recoveredValue44;
                              int recoveredValue1742 = (arg1 - 1);
                              if (recoveredValue40 >= recoveredValue1742) {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1743 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1743)).writeByte((int)(1));
                                 int recoveredValue1744 = (recoveredValue44 << 4);
                                 int recoveredValue1745 = (recoveredValue1744 | 0);
                                 int recoveredValue1746 = recoveredValue1745;
                                 javax.imageio.stream.ImageOutputStream recoveredValue1747 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1747)).writeByte((int)(recoveredValue1746));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue1748 = -1;
                                 recoveredValue1776 = (int)(recoveredValue1748);
                     recoveredValue1777 = (int)(recoveredValue40);
                     recoveredValue1778 = (int)(recoveredValue1737);
                     recoveredValue1779 = (int)(recoveredValue1741);
                     recoveredValue1780 = (int)(recoveredValue33);
                     recoveredValue1781 = (int)(recoveredValue40);
                                 break joinrecoveredValue1733;
                              } else {
                                 int recoveredValue1750 = recoveredValue40 + (1);
                                 byte recoveredValue1751 = arg0[recoveredValue1750];
                                 byte recoveredValue1752 = recoveredValue1751;
                                 recoveredValue1776 = (int)(recoveredValue1740);
                     recoveredValue1777 = (int)(recoveredValue1750);
                     recoveredValue1778 = (int)(recoveredValue1737);
                     recoveredValue1779 = (int)(recoveredValue1741);
                     recoveredValue1780 = (int)(recoveredValue1752);
                     recoveredValue1781 = (int)(recoveredValue1750);
                                 break joinrecoveredValue1733;
                              }
                           } else {
                              int recoveredValue1754 = recoveredValue27 + (2);
                              if (recoveredValue1754 != 256) {
                                 recoveredValue1776 = (int)(recoveredValue1754);
                     recoveredValue1777 = (int)(recoveredValue40);
                     recoveredValue1778 = (int)(recoveredValue1705);
                     recoveredValue1779 = (int)(recoveredValue32);
                     recoveredValue1780 = (int)(recoveredValue33);
                     recoveredValue1781 = (int)(recoveredValue40);
                                 break joinrecoveredValue1733;
                              } else {
                                 javax.imageio.stream.ImageOutputStream recoveredValue1756 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 int recoveredValue1757 = (recoveredValue1754 - 1);
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1756)).writeByte((int)(recoveredValue1757));
                                 int recoveredValue1758 = (recoveredValue32 << 4);
                                 int recoveredValue1759 = (recoveredValue1758 | recoveredValue33);
                                 int recoveredValue1760 = recoveredValue1759;
                                 javax.imageio.stream.ImageOutputStream recoveredValue1761 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                 ((javax.imageio.stream.ImageOutputStream)(recoveredValue1761)).writeByte((int)(recoveredValue1760));
                                 this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                 int recoveredValue1762 = 2;
                                 int recoveredValue1763 = (arg1 - 1);
                                 if (recoveredValue40 >= recoveredValue1763) {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1764 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1764)).writeByte((int)(1));
                                    int recoveredValue1765 = (recoveredValue33 << 4);
                                    int recoveredValue1766 = (recoveredValue1765 | 0);
                                    int recoveredValue1767 = recoveredValue1766;
                                    javax.imageio.stream.ImageOutputStream recoveredValue1768 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1768)).writeByte((int)(recoveredValue1767));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1769 = -1;
                                    recoveredValue1776 = (int)(recoveredValue1769);
                     recoveredValue1777 = (int)(recoveredValue40);
                     recoveredValue1778 = (int)(recoveredValue1760);
                     recoveredValue1779 = (int)(recoveredValue32);
                     recoveredValue1780 = (int)(recoveredValue33);
                     recoveredValue1781 = (int)(recoveredValue40);
                                    break joinrecoveredValue1733;
                                 } else {
                                    int recoveredValue1771 = recoveredValue40 + (1);
                                    int recoveredValue1772 = recoveredValue33;
                                    byte recoveredValue1773 = arg0[recoveredValue1771];
                                    byte recoveredValue1774 = recoveredValue1773;
                                    recoveredValue1776 = (int)(recoveredValue1762);
                     recoveredValue1777 = (int)(recoveredValue1771);
                     recoveredValue1778 = (int)(recoveredValue1760);
                     recoveredValue1779 = (int)(recoveredValue1772);
                     recoveredValue1780 = (int)(recoveredValue1774);
                     recoveredValue1781 = (int)(recoveredValue1771);
                                    break joinrecoveredValue1733;
                                 }
                              }
                           }
                           }
                           int recoveredValue1782 = (arg1 - 2);
                           if (recoveredValue1781 < recoveredValue1782) {
                              int recoveredValue1783 = (int)(recoveredValue1776);
                              int recoveredValue1784 = (int)(recoveredValue1732);
                              int recoveredValue1785 = (int)(recoveredValue1777);
                              int recoveredValue1786 = (int)(recoveredValue1778);
                              int recoveredValue1787 = (int)(recoveredValue1721);
                              int recoveredValue1788 = (int)(recoveredValue1779);
                              int recoveredValue1789 = (int)(recoveredValue1780);
                              int recoveredValue1790 = (int)(recoveredValue42);
                              int recoveredValue1791 = (int)(recoveredValue44);
                              recoveredValue17 = recoveredValue1783;
                              recoveredValue18 = recoveredValue1784;
                              recoveredValue19 = recoveredValue1785;
                              recoveredValue20 = recoveredValue1786;
                              recoveredValue21 = recoveredValue1787;
                              recoveredValue22 = recoveredValue1788;
                              recoveredValue23 = recoveredValue1789;
                              recoveredValue24 = recoveredValue1790;
                              recoveredValue25 = recoveredValue1791;
                              continue looprecoveredValue26;
                           } else {
                              if (recoveredValue1732 != -1) {
                                 if (recoveredValue1732 <= -1) {
                                    javax.imageio.stream.ImageOutputStream recoveredValue1792 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1792)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue1793 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue1793)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue1794 = (int)(recoveredValue1776);
                                    int recoveredValue1795 = (int)(recoveredValue1732);
                                    int recoveredValue1796 = (int)(recoveredValue1777);
                                    int recoveredValue1797 = (int)(recoveredValue1778);
                                    int recoveredValue1798 = (int)(recoveredValue1721);
                                    int recoveredValue1799 = (int)(recoveredValue1779);
                                    int recoveredValue1800 = (int)(recoveredValue1780);
                                    int recoveredValue1801 = (int)(recoveredValue42);
                                    int recoveredValue1802 = (int)(recoveredValue44);
                                    int recoveredValue1803 = (int)(recoveredValue1777);
                                    recoveredValue27 = recoveredValue1794;
                                    recoveredValue28 = recoveredValue1795;
                                    recoveredValue29 = recoveredValue1796;
                                    recoveredValue30 = recoveredValue1797;
                                    recoveredValue31 = recoveredValue1798;
                                    recoveredValue32 = recoveredValue1799;
                                    recoveredValue33 = recoveredValue1800;
                                    recoveredValue34 = recoveredValue1801;
                                    recoveredValue35 = recoveredValue1802;
                                    recoveredValue36 = recoveredValue1803;
                                    continue looprecoveredValue37;
                                 } else {
                                    int recoveredValue1804 = (arg1 - 2);
                                    int recoveredValue1811;
                                    int recoveredValue1812;
                                    joinrecoveredValue1805: {
                              if (recoveredValue1777 != recoveredValue1804) {
                                       recoveredValue1811 = (int)(recoveredValue1732);
                              recoveredValue1812 = (int)(recoveredValue1777);
                                       break joinrecoveredValue1805;
                                    } else {
                                       int recoveredValue1807 = recoveredValue1732 + (1);
                                       int recoveredValue1808 = recoveredValue1777 + (1);
                                       byte recoveredValue1809 = arg0[recoveredValue1808];
                                       recoveredValue11[recoveredValue1807] = recoveredValue1809;
                                       recoveredValue1811 = (int)(recoveredValue1807);
                              recoveredValue1812 = (int)(recoveredValue1808);
                                       break joinrecoveredValue1805;
                                    }
                                    }
                                    if (recoveredValue1811 < 2) {
                                       switch (recoveredValue1811) {
                                          case 0: {
                                          com.spire.presentation.packages.spronfa recoveredValue1813 = (com.spire.presentation.packages.spronfa)(this);
                                          looprecoveredValue1814: while (true) {
                                             if (0 != 0) {
                                                com.spire.presentation.packages.spronfa recoveredValue1815 = (com.spire.presentation.packages.spronfa)(recoveredValue1813);
                                                recoveredValue1813 = recoveredValue1815;
                                                continue looprecoveredValue1814;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue1816 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue1816)).writeByte((int)(1));
                                                byte recoveredValue1817 = recoveredValue11[0];
                                                int recoveredValue1818 = (recoveredValue1817 << 4);
                                                int recoveredValue1819 = (recoveredValue1818 | 0);
                                                int recoveredValue1820 = recoveredValue1819;
                                                javax.imageio.stream.ImageOutputStream recoveredValue1821 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue1821)).writeByte((int)(recoveredValue1820));
                                                recoveredValue1813.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                javax.imageio.stream.ImageOutputStream recoveredValue1822 = ((com.spire.presentation.packages.spronfa)(recoveredValue1813)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue1822)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue1823 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue1823)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue1824 = (int)(recoveredValue1776);
                                                int recoveredValue1825 = (int)(recoveredValue1811);
                                                int recoveredValue1826 = (int)(recoveredValue1812);
                                                int recoveredValue1827 = (int)(recoveredValue1778);
                                                int recoveredValue1828 = (int)(recoveredValue1721);
                                                int recoveredValue1829 = (int)(recoveredValue1779);
                                                int recoveredValue1830 = (int)(recoveredValue1780);
                                                int recoveredValue1831 = (int)(recoveredValue42);
                                                int recoveredValue1832 = (int)(recoveredValue44);
                                                int recoveredValue1833 = (int)(recoveredValue1812);
                                                recoveredValue27 = recoveredValue1824;
                                                recoveredValue28 = recoveredValue1825;
                                                recoveredValue29 = recoveredValue1826;
                                                recoveredValue30 = recoveredValue1827;
                                                recoveredValue31 = recoveredValue1828;
                                                recoveredValue32 = recoveredValue1829;
                                                recoveredValue33 = recoveredValue1830;
                                                recoveredValue34 = recoveredValue1831;
                                                recoveredValue35 = recoveredValue1832;
                                                recoveredValue36 = recoveredValue1833;
                                                continue looprecoveredValue37;
                                             }
                                          }
                                          }
                                          case 1: {
                                          javax.imageio.stream.ImageOutputStream recoveredValue1834 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1834)).writeByte((int)(2));
                                          byte recoveredValue1835 = recoveredValue11[0];
                                          int recoveredValue1836 = (recoveredValue1835 << 4);
                                          byte recoveredValue1837 = recoveredValue11[1];
                                          int recoveredValue1838 = (recoveredValue1836 | recoveredValue1837);
                                          int recoveredValue1839 = recoveredValue1838;
                                          javax.imageio.stream.ImageOutputStream recoveredValue1840 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1840)).writeByte((int)(recoveredValue1839));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1841 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1841)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1842 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1842)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue1843 = (int)(recoveredValue1776);
                                          int recoveredValue1844 = (int)(recoveredValue1811);
                                          int recoveredValue1845 = (int)(recoveredValue1812);
                                          int recoveredValue1846 = (int)(recoveredValue1839);
                                          int recoveredValue1847 = (int)(recoveredValue1721);
                                          int recoveredValue1848 = (int)(recoveredValue1779);
                                          int recoveredValue1849 = (int)(recoveredValue1780);
                                          int recoveredValue1850 = (int)(recoveredValue42);
                                          int recoveredValue1851 = (int)(recoveredValue44);
                                          int recoveredValue1852 = (int)(recoveredValue1812);
                                          recoveredValue27 = recoveredValue1843;
                                          recoveredValue28 = recoveredValue1844;
                                          recoveredValue29 = recoveredValue1845;
                                          recoveredValue30 = recoveredValue1846;
                                          recoveredValue31 = recoveredValue1847;
                                          recoveredValue32 = recoveredValue1848;
                                          recoveredValue33 = recoveredValue1849;
                                          recoveredValue34 = recoveredValue1850;
                                          recoveredValue35 = recoveredValue1851;
                                          recoveredValue36 = recoveredValue1852;
                                          continue looprecoveredValue37;
                                          }
                                          default: {
                                          javax.imageio.stream.ImageOutputStream recoveredValue1853 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1853)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1854 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1854)).writeByte((int)(0));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue1855 = (int)(recoveredValue1776);
                                          int recoveredValue1856 = (int)(recoveredValue1811);
                                          int recoveredValue1857 = (int)(recoveredValue1812);
                                          int recoveredValue1858 = (int)(recoveredValue1778);
                                          int recoveredValue1859 = (int)(recoveredValue1721);
                                          int recoveredValue1860 = (int)(recoveredValue1779);
                                          int recoveredValue1861 = (int)(recoveredValue1780);
                                          int recoveredValue1862 = (int)(recoveredValue42);
                                          int recoveredValue1863 = (int)(recoveredValue44);
                                          int recoveredValue1864 = (int)(recoveredValue1812);
                                          recoveredValue27 = recoveredValue1855;
                                          recoveredValue28 = recoveredValue1856;
                                          recoveredValue29 = recoveredValue1857;
                                          recoveredValue30 = recoveredValue1858;
                                          recoveredValue31 = recoveredValue1859;
                                          recoveredValue32 = recoveredValue1860;
                                          recoveredValue33 = recoveredValue1861;
                                          recoveredValue34 = recoveredValue1862;
                                          recoveredValue35 = recoveredValue1863;
                                          recoveredValue36 = recoveredValue1864;
                                          continue looprecoveredValue37;
                                          }
                                       }
                                    } else {
                                       javax.imageio.stream.ImageOutputStream recoveredValue1865 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1865)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1866 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       int recoveredValue1867 = (recoveredValue1811 + 1);
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1866)).writeByte((int)(recoveredValue1867));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1868 = 0;
                                       int recoveredValue1869 = (int)(recoveredValue1778);
                                       int recoveredValue1870 = (int)(recoveredValue1868);
                                       int recoveredValue1871 = (int)(0);
                                       looprecoveredValue1872: while (true) {
                                          if (recoveredValue1871 >= recoveredValue1811) {
                                             int recoveredValue1873 = (recoveredValue1811 + 1);
                                             boolean recoveredValue1874 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1873));
                                             int recoveredValue1883;
                                             joinrecoveredValue1875: {
                                       if ((recoveredValue1874 ? 1 : 0) != 0) {
                                                recoveredValue1883 = (int)(recoveredValue1721);
                                                break joinrecoveredValue1875;
                                             } else {
                                                byte recoveredValue1877 = recoveredValue11[recoveredValue1811];
                                                int recoveredValue1878 = (recoveredValue1877 << 4);
                                                int recoveredValue1879 = (recoveredValue1878 | 0);
                                                int recoveredValue1880 = recoveredValue1879;
                                                javax.imageio.stream.ImageOutputStream recoveredValue1881 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue1881)).writeByte((int)(recoveredValue1880));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                recoveredValue1883 = (int)(recoveredValue1880);
                                                break joinrecoveredValue1875;
                                             }
                                             }
                                             int recoveredValue1884 = (recoveredValue1811 + 1);
                                             int recoveredValue1885 = (recoveredValue1884 / 2);
                                             double recoveredValue1886 = (double)(recoveredValue1885);
                                             double recoveredValue1887 = java.lang.Math.ceil((double)(recoveredValue1886));
                                             int recoveredValue1888 = (int)(recoveredValue1887);
                                             boolean recoveredValue1889 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1888));
                                             joinrecoveredValue1890: {
                                       if ((recoveredValue1889 ? 1 : 0) != 0) {
                                                
                                                break joinrecoveredValue1890;
                                             } else {
                                                javax.imageio.stream.ImageOutputStream recoveredValue1892 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue1892)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                
                                                break joinrecoveredValue1890;
                                             }
                                             }
                                             javax.imageio.stream.ImageOutputStream recoveredValue1894 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1894)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1895 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1895)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue1896 = (int)(recoveredValue1776);
                                             int recoveredValue1897 = (int)(recoveredValue1811);
                                             int recoveredValue1898 = (int)(recoveredValue1812);
                                             int recoveredValue1899 = (int)(recoveredValue1869);
                                             int recoveredValue1900 = (int)(recoveredValue1883);
                                             int recoveredValue1901 = (int)(recoveredValue1779);
                                             int recoveredValue1902 = (int)(recoveredValue1780);
                                             int recoveredValue1903 = (int)(recoveredValue42);
                                             int recoveredValue1904 = (int)(recoveredValue44);
                                             int recoveredValue1905 = (int)(recoveredValue1812);
                                             recoveredValue27 = recoveredValue1896;
                                             recoveredValue28 = recoveredValue1897;
                                             recoveredValue29 = recoveredValue1898;
                                             recoveredValue30 = recoveredValue1899;
                                             recoveredValue31 = recoveredValue1900;
                                             recoveredValue32 = recoveredValue1901;
                                             recoveredValue33 = recoveredValue1902;
                                             recoveredValue34 = recoveredValue1903;
                                             recoveredValue35 = recoveredValue1904;
                                             recoveredValue36 = recoveredValue1905;
                                             continue looprecoveredValue37;
                                          } else {
                                             byte recoveredValue1906 = recoveredValue11[recoveredValue1870];
                                             int recoveredValue1907 = (recoveredValue1906 << 4);
                                             int recoveredValue1908 = (recoveredValue1870 + 1);
                                             byte recoveredValue1909 = recoveredValue11[recoveredValue1908];
                                             int recoveredValue1910 = (recoveredValue1907 | recoveredValue1909);
                                             int recoveredValue1911 = recoveredValue1910;
                                             javax.imageio.stream.ImageOutputStream recoveredValue1912 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             int recoveredValue1913 = recoveredValue1870 + (2);
                                             byte recoveredValue1914 = (byte)(recoveredValue1911);
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1912)).writeByte((int)(recoveredValue1914));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                             int recoveredValue1915 = (int)(recoveredValue1911);
                                             int recoveredValue1916 = (int)(recoveredValue1913);
                                             int recoveredValue1917 = (int)(recoveredValue1913);
                                             recoveredValue1869 = recoveredValue1915;
                                             recoveredValue1870 = recoveredValue1916;
                                             recoveredValue1871 = recoveredValue1917;
                                             continue looprecoveredValue1872;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue1776 < 2) {
                                    if (recoveredValue1732 <= -1) {
                                       javax.imageio.stream.ImageOutputStream recoveredValue1918 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1918)).writeByte((int)(0));
                                       javax.imageio.stream.ImageOutputStream recoveredValue1919 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue1919)).writeByte((int)(0));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       int recoveredValue1920 = (int)(recoveredValue1776);
                                       int recoveredValue1921 = (int)(recoveredValue1732);
                                       int recoveredValue1922 = (int)(recoveredValue1777);
                                       int recoveredValue1923 = (int)(recoveredValue1778);
                                       int recoveredValue1924 = (int)(recoveredValue1721);
                                       int recoveredValue1925 = (int)(recoveredValue1779);
                                       int recoveredValue1926 = (int)(recoveredValue1780);
                                       int recoveredValue1927 = (int)(recoveredValue42);
                                       int recoveredValue1928 = (int)(recoveredValue44);
                                       int recoveredValue1929 = (int)(recoveredValue1777);
                                       recoveredValue27 = recoveredValue1920;
                                       recoveredValue28 = recoveredValue1921;
                                       recoveredValue29 = recoveredValue1922;
                                       recoveredValue30 = recoveredValue1923;
                                       recoveredValue31 = recoveredValue1924;
                                       recoveredValue32 = recoveredValue1925;
                                       recoveredValue33 = recoveredValue1926;
                                       recoveredValue34 = recoveredValue1927;
                                       recoveredValue35 = recoveredValue1928;
                                       recoveredValue36 = recoveredValue1929;
                                       continue looprecoveredValue37;
                                    } else {
                                       int recoveredValue1930 = (arg1 - 2);
                                       int recoveredValue1937;
                                       int recoveredValue1938;
                                       joinrecoveredValue1931: {
                                 if (recoveredValue1777 != recoveredValue1930) {
                                          recoveredValue1937 = (int)(recoveredValue1732);
                                 recoveredValue1938 = (int)(recoveredValue1777);
                                          break joinrecoveredValue1931;
                                       } else {
                                          int recoveredValue1933 = recoveredValue1732 + (1);
                                          int recoveredValue1934 = recoveredValue1777 + (1);
                                          byte recoveredValue1935 = arg0[recoveredValue1934];
                                          recoveredValue11[recoveredValue1933] = recoveredValue1935;
                                          recoveredValue1937 = (int)(recoveredValue1933);
                                 recoveredValue1938 = (int)(recoveredValue1934);
                                          break joinrecoveredValue1931;
                                       }
                                       }
                                       if (recoveredValue1937 < 2) {
                                          switch (recoveredValue1937) {
                                             case 0: {
                                             com.spire.presentation.packages.spronfa recoveredValue1939 = (com.spire.presentation.packages.spronfa)(this);
                                             looprecoveredValue1940: while (true) {
                                                if (0 != 0) {
                                                   com.spire.presentation.packages.spronfa recoveredValue1941 = (com.spire.presentation.packages.spronfa)(recoveredValue1939);
                                                   recoveredValue1939 = recoveredValue1941;
                                                   continue looprecoveredValue1940;
                                                } else {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue1942 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue1942)).writeByte((int)(1));
                                                   byte recoveredValue1943 = recoveredValue11[0];
                                                   int recoveredValue1944 = (recoveredValue1943 << 4);
                                                   int recoveredValue1945 = (recoveredValue1944 | 0);
                                                   int recoveredValue1946 = recoveredValue1945;
                                                   javax.imageio.stream.ImageOutputStream recoveredValue1947 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue1947)).writeByte((int)(recoveredValue1946));
                                                   recoveredValue1939.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue1948 = ((com.spire.presentation.packages.spronfa)(recoveredValue1939)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue1948)).writeByte((int)(0));
                                                   javax.imageio.stream.ImageOutputStream recoveredValue1949 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue1949)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                   int recoveredValue1950 = (int)(recoveredValue1776);
                                                   int recoveredValue1951 = (int)(recoveredValue1937);
                                                   int recoveredValue1952 = (int)(recoveredValue1938);
                                                   int recoveredValue1953 = (int)(recoveredValue1778);
                                                   int recoveredValue1954 = (int)(recoveredValue1721);
                                                   int recoveredValue1955 = (int)(recoveredValue1779);
                                                   int recoveredValue1956 = (int)(recoveredValue1780);
                                                   int recoveredValue1957 = (int)(recoveredValue42);
                                                   int recoveredValue1958 = (int)(recoveredValue44);
                                                   int recoveredValue1959 = (int)(recoveredValue1938);
                                                   recoveredValue27 = recoveredValue1950;
                                                   recoveredValue28 = recoveredValue1951;
                                                   recoveredValue29 = recoveredValue1952;
                                                   recoveredValue30 = recoveredValue1953;
                                                   recoveredValue31 = recoveredValue1954;
                                                   recoveredValue32 = recoveredValue1955;
                                                   recoveredValue33 = recoveredValue1956;
                                                   recoveredValue34 = recoveredValue1957;
                                                   recoveredValue35 = recoveredValue1958;
                                                   recoveredValue36 = recoveredValue1959;
                                                   continue looprecoveredValue37;
                                                }
                                             }
                                             }
                                             case 1: {
                                             javax.imageio.stream.ImageOutputStream recoveredValue1960 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1960)).writeByte((int)(2));
                                             byte recoveredValue1961 = recoveredValue11[0];
                                             int recoveredValue1962 = (recoveredValue1961 << 4);
                                             byte recoveredValue1963 = recoveredValue11[1];
                                             int recoveredValue1964 = (recoveredValue1962 | recoveredValue1963);
                                             int recoveredValue1965 = recoveredValue1964;
                                             javax.imageio.stream.ImageOutputStream recoveredValue1966 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1966)).writeByte((int)(recoveredValue1965));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1967 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1967)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1968 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1968)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue1969 = (int)(recoveredValue1776);
                                             int recoveredValue1970 = (int)(recoveredValue1937);
                                             int recoveredValue1971 = (int)(recoveredValue1938);
                                             int recoveredValue1972 = (int)(recoveredValue1965);
                                             int recoveredValue1973 = (int)(recoveredValue1721);
                                             int recoveredValue1974 = (int)(recoveredValue1779);
                                             int recoveredValue1975 = (int)(recoveredValue1780);
                                             int recoveredValue1976 = (int)(recoveredValue42);
                                             int recoveredValue1977 = (int)(recoveredValue44);
                                             int recoveredValue1978 = (int)(recoveredValue1938);
                                             recoveredValue27 = recoveredValue1969;
                                             recoveredValue28 = recoveredValue1970;
                                             recoveredValue29 = recoveredValue1971;
                                             recoveredValue30 = recoveredValue1972;
                                             recoveredValue31 = recoveredValue1973;
                                             recoveredValue32 = recoveredValue1974;
                                             recoveredValue33 = recoveredValue1975;
                                             recoveredValue34 = recoveredValue1976;
                                             recoveredValue35 = recoveredValue1977;
                                             recoveredValue36 = recoveredValue1978;
                                             continue looprecoveredValue37;
                                             }
                                             default: {
                                             javax.imageio.stream.ImageOutputStream recoveredValue1979 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1979)).writeByte((int)(0));
                                             javax.imageio.stream.ImageOutputStream recoveredValue1980 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                             ((javax.imageio.stream.ImageOutputStream)(recoveredValue1980)).writeByte((int)(0));
                                             this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                             int recoveredValue1981 = (int)(recoveredValue1776);
                                             int recoveredValue1982 = (int)(recoveredValue1937);
                                             int recoveredValue1983 = (int)(recoveredValue1938);
                                             int recoveredValue1984 = (int)(recoveredValue1778);
                                             int recoveredValue1985 = (int)(recoveredValue1721);
                                             int recoveredValue1986 = (int)(recoveredValue1779);
                                             int recoveredValue1987 = (int)(recoveredValue1780);
                                             int recoveredValue1988 = (int)(recoveredValue42);
                                             int recoveredValue1989 = (int)(recoveredValue44);
                                             int recoveredValue1990 = (int)(recoveredValue1938);
                                             recoveredValue27 = recoveredValue1981;
                                             recoveredValue28 = recoveredValue1982;
                                             recoveredValue29 = recoveredValue1983;
                                             recoveredValue30 = recoveredValue1984;
                                             recoveredValue31 = recoveredValue1985;
                                             recoveredValue32 = recoveredValue1986;
                                             recoveredValue33 = recoveredValue1987;
                                             recoveredValue34 = recoveredValue1988;
                                             recoveredValue35 = recoveredValue1989;
                                             recoveredValue36 = recoveredValue1990;
                                             continue looprecoveredValue37;
                                             }
                                          }
                                       } else {
                                          javax.imageio.stream.ImageOutputStream recoveredValue1991 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1991)).writeByte((int)(0));
                                          javax.imageio.stream.ImageOutputStream recoveredValue1992 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          int recoveredValue1993 = (recoveredValue1937 + 1);
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue1992)).writeByte((int)(recoveredValue1993));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          int recoveredValue1994 = 0;
                                          int recoveredValue1995 = (int)(recoveredValue1778);
                                          int recoveredValue1996 = (int)(recoveredValue1994);
                                          int recoveredValue1997 = (int)(0);
                                          looprecoveredValue1998: while (true) {
                                             if (recoveredValue1997 >= recoveredValue1937) {
                                                int recoveredValue1999 = (recoveredValue1937 + 1);
                                                boolean recoveredValue2000 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue1999));
                                                int recoveredValue2009;
                                                joinrecoveredValue2001: {
                                          if ((recoveredValue2000 ? 1 : 0) != 0) {
                                                   recoveredValue2009 = (int)(recoveredValue1721);
                                                   break joinrecoveredValue2001;
                                                } else {
                                                   byte recoveredValue2003 = recoveredValue11[recoveredValue1937];
                                                   int recoveredValue2004 = (recoveredValue2003 << 4);
                                                   int recoveredValue2005 = (recoveredValue2004 | 0);
                                                   int recoveredValue2006 = recoveredValue2005;
                                                   javax.imageio.stream.ImageOutputStream recoveredValue2007 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue2007)).writeByte((int)(recoveredValue2006));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                   recoveredValue2009 = (int)(recoveredValue2006);
                                                   break joinrecoveredValue2001;
                                                }
                                                }
                                                int recoveredValue2010 = (recoveredValue1937 + 1);
                                                int recoveredValue2011 = (recoveredValue2010 / 2);
                                                double recoveredValue2012 = (double)(recoveredValue2011);
                                                double recoveredValue2013 = java.lang.Math.ceil((double)(recoveredValue2012));
                                                int recoveredValue2014 = (int)(recoveredValue2013);
                                                boolean recoveredValue2015 = this.spr_u232D__u2021__uFEFF__u2014_((int)(recoveredValue2014));
                                                joinrecoveredValue2016: {
                                          if ((recoveredValue2015 ? 1 : 0) != 0) {
                                                   
                                                   break joinrecoveredValue2016;
                                                } else {
                                                   javax.imageio.stream.ImageOutputStream recoveredValue2018 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                   ((javax.imageio.stream.ImageOutputStream)(recoveredValue2018)).writeByte((int)(0));
                                                   this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                   
                                                   break joinrecoveredValue2016;
                                                }
                                                }
                                                javax.imageio.stream.ImageOutputStream recoveredValue2020 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue2020)).writeByte((int)(0));
                                                javax.imageio.stream.ImageOutputStream recoveredValue2021 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue2021)).writeByte((int)(0));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                                int recoveredValue2022 = (int)(recoveredValue1776);
                                                int recoveredValue2023 = (int)(recoveredValue1937);
                                                int recoveredValue2024 = (int)(recoveredValue1938);
                                                int recoveredValue2025 = (int)(recoveredValue1995);
                                                int recoveredValue2026 = (int)(recoveredValue2009);
                                                int recoveredValue2027 = (int)(recoveredValue1779);
                                                int recoveredValue2028 = (int)(recoveredValue1780);
                                                int recoveredValue2029 = (int)(recoveredValue42);
                                                int recoveredValue2030 = (int)(recoveredValue44);
                                                int recoveredValue2031 = (int)(recoveredValue1938);
                                                recoveredValue27 = recoveredValue2022;
                                                recoveredValue28 = recoveredValue2023;
                                                recoveredValue29 = recoveredValue2024;
                                                recoveredValue30 = recoveredValue2025;
                                                recoveredValue31 = recoveredValue2026;
                                                recoveredValue32 = recoveredValue2027;
                                                recoveredValue33 = recoveredValue2028;
                                                recoveredValue34 = recoveredValue2029;
                                                recoveredValue35 = recoveredValue2030;
                                                recoveredValue36 = recoveredValue2031;
                                                continue looprecoveredValue37;
                                             } else {
                                                byte recoveredValue2032 = recoveredValue11[recoveredValue1996];
                                                int recoveredValue2033 = (recoveredValue2032 << 4);
                                                int recoveredValue2034 = (recoveredValue1996 + 1);
                                                byte recoveredValue2035 = recoveredValue11[recoveredValue2034];
                                                int recoveredValue2036 = (recoveredValue2033 | recoveredValue2035);
                                                int recoveredValue2037 = recoveredValue2036;
                                                javax.imageio.stream.ImageOutputStream recoveredValue2038 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                                int recoveredValue2039 = recoveredValue1996 + (2);
                                                byte recoveredValue2040 = (byte)(recoveredValue2037);
                                                ((javax.imageio.stream.ImageOutputStream)(recoveredValue2038)).writeByte((int)(recoveredValue2040));
                                                this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                                                int recoveredValue2041 = (int)(recoveredValue2037);
                                                int recoveredValue2042 = (int)(recoveredValue2039);
                                                int recoveredValue2043 = (int)(recoveredValue2039);
                                                recoveredValue1995 = recoveredValue2041;
                                                recoveredValue1996 = recoveredValue2042;
                                                recoveredValue1997 = recoveredValue2043;
                                                continue looprecoveredValue1998;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue2044 = (arg1 - 2);
                                    int recoveredValue2077;
                                    int recoveredValue2078;
                                    int recoveredValue2079;
                                    joinrecoveredValue2045: {
                              if (recoveredValue1777 != recoveredValue2044) {
                                       javax.imageio.stream.ImageOutputStream recoveredValue2046 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue2046)).writeByte((int)(recoveredValue1776));
                                       int recoveredValue2047 = (recoveredValue1779 << 4);
                                       int recoveredValue2048 = (recoveredValue2047 | recoveredValue1780);
                                       int recoveredValue2049 = recoveredValue2048;
                                       javax.imageio.stream.ImageOutputStream recoveredValue2050 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                       ((javax.imageio.stream.ImageOutputStream)(recoveredValue2050)).writeByte((int)(recoveredValue2049));
                                       this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                       recoveredValue2077 = (int)(recoveredValue1776);
                              recoveredValue2078 = (int)(recoveredValue1777);
                              recoveredValue2079 = (int)(recoveredValue2049);
                                       break joinrecoveredValue2045;
                                    } else {
                                       int recoveredValue2052 = recoveredValue1777 + (1);
                                       byte recoveredValue2053 = arg0[recoveredValue2052];
                                       if (recoveredValue2053 != recoveredValue1779) {
                                          int recoveredValue2054 = (recoveredValue1779 << 4);
                                          int recoveredValue2055 = (recoveredValue2054 | recoveredValue1780);
                                          int recoveredValue2056 = recoveredValue2055;
                                          javax.imageio.stream.ImageOutputStream recoveredValue2057 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue2057)).writeByte((int)(recoveredValue1776));
                                          javax.imageio.stream.ImageOutputStream recoveredValue2058 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue2058)).writeByte((int)(recoveredValue2056));
                                          javax.imageio.stream.ImageOutputStream recoveredValue2059 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue2059)).writeByte((int)(1));
                                          byte recoveredValue2060 = arg0[recoveredValue2052];
                                          int recoveredValue2061 = (recoveredValue2060 << 4);
                                          int recoveredValue2062 = (recoveredValue2061 | 0);
                                          int recoveredValue2063 = recoveredValue2062;
                                          javax.imageio.stream.ImageOutputStream recoveredValue2064 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue2064)).writeByte((int)(recoveredValue2063));
                                          byte recoveredValue2065 = arg0[recoveredValue2052];
                                          int recoveredValue2066 = (recoveredValue2065 << 4);
                                          int recoveredValue2067 = (recoveredValue2066 | 0);
                                          int recoveredValue2068 = recoveredValue2067;
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(4));
                                          recoveredValue2077 = (int)(recoveredValue1776);
                              recoveredValue2078 = (int)(recoveredValue2052);
                              recoveredValue2079 = (int)(recoveredValue2063);
                                          break joinrecoveredValue2045;
                                       } else {
                                          int recoveredValue2070 = (recoveredValue1779 << 4);
                                          int recoveredValue2071 = recoveredValue1776 + (1);
                                          int recoveredValue2072 = (recoveredValue2070 | recoveredValue1780);
                                          int recoveredValue2073 = recoveredValue2072;
                                          javax.imageio.stream.ImageOutputStream recoveredValue2074 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue2074)).writeByte((int)(recoveredValue2071));
                                          javax.imageio.stream.ImageOutputStream recoveredValue2075 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                          ((javax.imageio.stream.ImageOutputStream)(recoveredValue2075)).writeByte((int)(recoveredValue2073));
                                          this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                          recoveredValue2077 = (int)(recoveredValue2071);
                              recoveredValue2078 = (int)(recoveredValue2052);
                              recoveredValue2079 = (int)(recoveredValue2073);
                                          break joinrecoveredValue2045;
                                       }
                                    }
                                    }
                                    javax.imageio.stream.ImageOutputStream recoveredValue2080 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue2080)).writeByte((int)(0));
                                    javax.imageio.stream.ImageOutputStream recoveredValue2081 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                                    ((javax.imageio.stream.ImageOutputStream)(recoveredValue2081)).writeByte((int)(0));
                                    this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(2));
                                    int recoveredValue2082 = (int)(recoveredValue2077);
                                    int recoveredValue2083 = (int)(recoveredValue1732);
                                    int recoveredValue2084 = (int)(recoveredValue2078);
                                    int recoveredValue2085 = (int)(recoveredValue2079);
                                    int recoveredValue2086 = (int)(recoveredValue1721);
                                    int recoveredValue2087 = (int)(recoveredValue1779);
                                    int recoveredValue2088 = (int)(recoveredValue1780);
                                    int recoveredValue2089 = (int)(recoveredValue42);
                                    int recoveredValue2090 = (int)(recoveredValue44);
                                    int recoveredValue2091 = (int)(recoveredValue2078);
                                    recoveredValue27 = recoveredValue2082;
                                    recoveredValue28 = recoveredValue2083;
                                    recoveredValue29 = recoveredValue2084;
                                    recoveredValue30 = recoveredValue2085;
                                    recoveredValue31 = recoveredValue2086;
                                    recoveredValue32 = recoveredValue2087;
                                    recoveredValue33 = recoveredValue2088;
                                    recoveredValue34 = recoveredValue2089;
                                    recoveredValue35 = recoveredValue2090;
                                    recoveredValue36 = recoveredValue2091;
                                    continue looprecoveredValue37;
                                 }
                              }
                           }
                        } else {
                           byte recoveredValue2092 = recoveredValue11[recoveredValue1706];
                           int recoveredValue2093 = (recoveredValue2092 << 4);
                           int recoveredValue2094 = (recoveredValue1706 + 1);
                           byte recoveredValue2095 = recoveredValue11[recoveredValue2094];
                           int recoveredValue2096 = (recoveredValue2093 | recoveredValue2095);
                           int recoveredValue2097 = recoveredValue2096;
                           javax.imageio.stream.ImageOutputStream recoveredValue2098 = ((com.spire.presentation.packages.spronfa)(this)).spr_u2019_;
                           int recoveredValue2099 = recoveredValue1706 + (2);
                           byte recoveredValue2100 = (byte)(recoveredValue2097);
                           ((javax.imageio.stream.ImageOutputStream)(recoveredValue2098)).writeByte((int)(recoveredValue2100));
                           this.spr_u322C__u20DD__u201D__uFEFF__u2014_((int)(1));
                           int recoveredValue2101 = (int)(recoveredValue2097);
                           int recoveredValue2102 = (int)(recoveredValue2099);
                           int recoveredValue2103 = (int)(recoveredValue2099);
                           recoveredValue1705 = recoveredValue2101;
                           recoveredValue1706 = recoveredValue2102;
                           recoveredValue1707 = recoveredValue2103;
                           continue looprecoveredValue1708;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean spr_u232D__u2021__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = (arg0 % 2);
      if (!(recoveredValue0 != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }

   private java.awt.image.RenderedImage spr_u2021__u2021__uFEFF__u2014_(java.awt.image.RenderedImage arg0, int arg1, int arg2) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.RenderedImage)(arg0)).getColorModel();
      java.awt.image.ColorModel recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((java.lang.Object)(recoveredValue0) instanceof java.awt.image.DirectColorModel);
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.awt.image.BufferedImage recoveredValue3 = (java.awt.image.BufferedImage)((java.lang.Object)(arg0));
         java.awt.image.WritableRaster recoveredValue4 = ((java.awt.image.BufferedImage)(recoveredValue3)).getRaster();
         java.awt.image.DataBuffer recoveredValue5 = ((java.awt.image.Raster)(recoveredValue4)).getDataBuffer();
         java.awt.image.DataBuffer recoveredValue6 = recoveredValue5;
         java.awt.image.DirectColorModel recoveredValue7 = (java.awt.image.DirectColorModel)((java.lang.Object)(recoveredValue1));
         java.awt.image.DirectColorModel recoveredValue8 = recoveredValue7;
         java.lang.Object recoveredValue9 = null;
         java.lang.Object recoveredValue10 = null;
         int recoveredValue11 = ((java.awt.image.DirectColorModel)(recoveredValue8)).getNumColorComponents();
         java.awt.image.DirectColorModel recoveredValue87;
         int[] recoveredValue88;
         joinrecoveredValue12: {
   if (recoveredValue11 > 3) {
            int recoveredValue13 = ((java.awt.image.DirectColorModel)(recoveredValue8)).getNumColorComponents();
            if (recoveredValue13 > 3) {
               recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue8);
   recoveredValue88 = (int[])((int[])(recoveredValue10));
               break joinrecoveredValue12;
            } else {
               if (arg1 <= 24) {
                  recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue8);
   recoveredValue88 = (int[])((int[])(recoveredValue10));
                  break joinrecoveredValue12;
               } else {
                  boolean recoveredValue16 = ((java.awt.image.ColorModel)(recoveredValue1)).hasAlpha();
                  if ((recoveredValue16 ? 1 : 0) != 0) {
                     java.awt.image.DirectColorModel recoveredValue18 = new java.awt.image.DirectColorModel((int)(32), (int)(16711680), (int)(65280), (int)(255), (int)(-16777216));
                     java.awt.image.DirectColorModel recoveredValue19 = recoveredValue18;
                     int[] recoveredValue20 = new int[4];
                     int recoveredValue21 = ((java.awt.image.DirectColorModel)(recoveredValue19)).getRedMask();
                     recoveredValue20[0] = recoveredValue21;
                     int recoveredValue22 = ((java.awt.image.DirectColorModel)(recoveredValue19)).getGreenMask();
                     recoveredValue20[1] = recoveredValue22;
                     int recoveredValue23 = ((java.awt.image.DirectColorModel)(recoveredValue19)).getBlueMask();
                     recoveredValue20[2] = recoveredValue23;
                     int recoveredValue24 = ((java.awt.image.DirectColorModel)(recoveredValue19)).getAlphaMask();
                     recoveredValue20[3] = recoveredValue24;
                     int[] recoveredValue25 = recoveredValue20;
                     recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue19);
   recoveredValue88 = (int[])(recoveredValue25);
                     break joinrecoveredValue12;
                  } else {
                     boolean recoveredValue27 = com.spire.presentation.packages.spryoja.spr_u2593__u2339__uFEFF__u2014_((int)(arg2), (int)(262144));
                     if ((recoveredValue27 ? 1 : 0) == 0) {
                        java.awt.image.DirectColorModel recoveredValue29 = new java.awt.image.DirectColorModel((int)(32), (int)(16711680), (int)(65280), (int)(255));
                        java.awt.image.DirectColorModel recoveredValue30 = recoveredValue29;
                        int[] recoveredValue31 = new int[3];
                        int recoveredValue32 = ((java.awt.image.DirectColorModel)(recoveredValue30)).getRedMask();
                        recoveredValue31[0] = recoveredValue32;
                        int recoveredValue33 = ((java.awt.image.DirectColorModel)(recoveredValue30)).getGreenMask();
                        recoveredValue31[1] = recoveredValue33;
                        int recoveredValue34 = ((java.awt.image.DirectColorModel)(recoveredValue30)).getBlueMask();
                        recoveredValue31[2] = recoveredValue34;
                        int[] recoveredValue35 = recoveredValue31;
                        recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue30);
   recoveredValue88 = (int[])(recoveredValue35);
                        break joinrecoveredValue12;
                     } else {
                        java.awt.image.DirectColorModel recoveredValue38 = new java.awt.image.DirectColorModel((int)(32), (int)(16711680), (int)(65280), (int)(255), (int)(-16777216));
                        java.awt.image.DirectColorModel recoveredValue39 = recoveredValue38;
                        int[] recoveredValue40 = new int[4];
                        int recoveredValue41 = ((java.awt.image.DirectColorModel)(recoveredValue39)).getRedMask();
                        recoveredValue40[0] = recoveredValue41;
                        int recoveredValue42 = ((java.awt.image.DirectColorModel)(recoveredValue39)).getGreenMask();
                        recoveredValue40[1] = recoveredValue42;
                        int recoveredValue43 = ((java.awt.image.DirectColorModel)(recoveredValue39)).getBlueMask();
                        recoveredValue40[2] = recoveredValue43;
                        int recoveredValue44 = ((java.awt.image.DirectColorModel)(recoveredValue39)).getAlphaMask();
                        recoveredValue40[3] = recoveredValue44;
                        int[] recoveredValue45 = recoveredValue40;
                        recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue39);
   recoveredValue88 = (int[])(recoveredValue45);
                        break joinrecoveredValue12;
                     }
                  }
               }
            }
         } else {
            if (arg1 > 24) {
               int recoveredValue47 = ((java.awt.image.DirectColorModel)(recoveredValue8)).getNumColorComponents();
               if (recoveredValue47 > 3) {
                  recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue8);
   recoveredValue88 = (int[])((int[])(recoveredValue10));
                  break joinrecoveredValue12;
               } else {
                  if (arg1 <= 24) {
                     recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue8);
   recoveredValue88 = (int[])((int[])(recoveredValue10));
                     break joinrecoveredValue12;
                  } else {
                     boolean recoveredValue50 = ((java.awt.image.ColorModel)(recoveredValue1)).hasAlpha();
                     if ((recoveredValue50 ? 1 : 0) != 0) {
                        java.awt.image.DirectColorModel recoveredValue52 = new java.awt.image.DirectColorModel((int)(32), (int)(16711680), (int)(65280), (int)(255), (int)(-16777216));
                        java.awt.image.DirectColorModel recoveredValue53 = recoveredValue52;
                        int[] recoveredValue54 = new int[4];
                        int recoveredValue55 = ((java.awt.image.DirectColorModel)(recoveredValue53)).getRedMask();
                        recoveredValue54[0] = recoveredValue55;
                        int recoveredValue56 = ((java.awt.image.DirectColorModel)(recoveredValue53)).getGreenMask();
                        recoveredValue54[1] = recoveredValue56;
                        int recoveredValue57 = ((java.awt.image.DirectColorModel)(recoveredValue53)).getBlueMask();
                        recoveredValue54[2] = recoveredValue57;
                        int recoveredValue58 = ((java.awt.image.DirectColorModel)(recoveredValue53)).getAlphaMask();
                        recoveredValue54[3] = recoveredValue58;
                        int[] recoveredValue59 = recoveredValue54;
                        recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue53);
   recoveredValue88 = (int[])(recoveredValue59);
                        break joinrecoveredValue12;
                     } else {
                        boolean recoveredValue61 = com.spire.presentation.packages.spryoja.spr_u2593__u2339__uFEFF__u2014_((int)(arg2), (int)(262144));
                        if ((recoveredValue61 ? 1 : 0) == 0) {
                           java.awt.image.DirectColorModel recoveredValue63 = new java.awt.image.DirectColorModel((int)(32), (int)(16711680), (int)(65280), (int)(255));
                           java.awt.image.DirectColorModel recoveredValue64 = recoveredValue63;
                           int[] recoveredValue65 = new int[3];
                           int recoveredValue66 = ((java.awt.image.DirectColorModel)(recoveredValue64)).getRedMask();
                           recoveredValue65[0] = recoveredValue66;
                           int recoveredValue67 = ((java.awt.image.DirectColorModel)(recoveredValue64)).getGreenMask();
                           recoveredValue65[1] = recoveredValue67;
                           int recoveredValue68 = ((java.awt.image.DirectColorModel)(recoveredValue64)).getBlueMask();
                           recoveredValue65[2] = recoveredValue68;
                           int[] recoveredValue69 = recoveredValue65;
                           recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue64);
   recoveredValue88 = (int[])(recoveredValue69);
                           break joinrecoveredValue12;
                        } else {
                           java.awt.image.DirectColorModel recoveredValue72 = new java.awt.image.DirectColorModel((int)(32), (int)(16711680), (int)(65280), (int)(255), (int)(-16777216));
                           java.awt.image.DirectColorModel recoveredValue73 = recoveredValue72;
                           int[] recoveredValue74 = new int[4];
                           int recoveredValue75 = ((java.awt.image.DirectColorModel)(recoveredValue73)).getRedMask();
                           recoveredValue74[0] = recoveredValue75;
                           int recoveredValue76 = ((java.awt.image.DirectColorModel)(recoveredValue73)).getGreenMask();
                           recoveredValue74[1] = recoveredValue76;
                           int recoveredValue77 = ((java.awt.image.DirectColorModel)(recoveredValue73)).getBlueMask();
                           recoveredValue74[2] = recoveredValue77;
                           int recoveredValue78 = ((java.awt.image.DirectColorModel)(recoveredValue73)).getAlphaMask();
                           recoveredValue74[3] = recoveredValue78;
                           int[] recoveredValue79 = recoveredValue74;
                           recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue73);
   recoveredValue88 = (int[])(recoveredValue79);
                           break joinrecoveredValue12;
                        }
                     }
                  }
               }
            } else {
               int[] recoveredValue81 = new int[3];
               int recoveredValue82 = ((java.awt.image.DirectColorModel)(recoveredValue8)).getRedMask();
               recoveredValue81[0] = recoveredValue82;
               int recoveredValue83 = ((java.awt.image.DirectColorModel)(recoveredValue8)).getGreenMask();
               recoveredValue81[1] = recoveredValue83;
               int recoveredValue84 = ((java.awt.image.DirectColorModel)(recoveredValue8)).getBlueMask();
               recoveredValue81[2] = recoveredValue84;
               int[] recoveredValue85 = recoveredValue81;
               recoveredValue87 = (java.awt.image.DirectColorModel)(recoveredValue8);
   recoveredValue88 = (int[])(recoveredValue85);
               break joinrecoveredValue12;
            }
         }
         }
         boolean recoveredValue90;
         int recoveredValue94;
         int recoveredValue95;
         int recoveredValue96;
         java.awt.image.SinglePixelPackedSampleModel recoveredValue97 = new java.awt.image.SinglePixelPackedSampleModel((switch (0) { default -> {
            recoveredValue90 = ((java.lang.Object)(recoveredValue6) instanceof java.awt.image.DataBufferUShort);
            joinrecoveredValue91: {
   if ((recoveredValue90 ? 1 : 0) == 0) {
            recoveredValue94 = (int)(3);
            break joinrecoveredValue91;
         } else {
            recoveredValue94 = (int)(1);
            break joinrecoveredValue91;
         }
         }
            recoveredValue95 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
            recoveredValue96 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
            yield (int)(recoveredValue94);
         } }), (int)(recoveredValue95), (int)(recoveredValue96), (int[])(recoveredValue88));
         java.awt.image.SinglePixelPackedSampleModel recoveredValue98 = recoveredValue97;
         java.awt.image.BufferedImage recoveredValue102 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue87), (java.awt.image.WritableRaster)((java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue98), (java.awt.image.DataBuffer)(recoveredValue6), (java.awt.Point)(null)))), (boolean)((com.spire.presentation.packages.spryoja.spr_u2593__u2339__uFEFF__u2014_((int)(arg2), (int)(524288)))), (java.util.Hashtable)(null));
         return (java.awt.image.RenderedImage)(recoveredValue102);
      }
      return (java.awt.image.RenderedImage)(arg0);
   }
}
