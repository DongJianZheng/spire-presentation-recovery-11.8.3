package com.spire.presentation.packages;


import com.spire.presentation.packages.sprctfa;
import com.spire.presentation.packages.sprdih;
import com.spire.presentation.packages.sprfqfa;
import com.spire.presentation.packages.sprivfa;
import com.spire.presentation.packages.sprnuia;
import com.spire.presentation.packages.sprnvfa;
import com.spire.presentation.packages.sprokfa;
import com.spire.presentation.packages.spryrfa;
import java.io.ByteArrayInputStream;
import javax.imageio.IIOParam;
import javax.imageio.ImageIO;
import javax.imageio.event.IIOReadProgressListener;
import javax.imageio.event.IIOReadUpdateListener;
import javax.imageio.event.IIOReadWarningListener;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.awt.image.ComponentSampleModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferUShort;
import java.awt.image.DirectColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.MultiPixelPackedSampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.Raster;
import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprjlfa extends ImageReader {
   private SampleModel spr_uFE3B_;
   private int[] spr_u203B_;
   private int[] spr_u00A7_;
   private sprivfa spr_u2046_;
   private boolean spr_u2122_;
   private spryrfa spr_u2021_;
   private boolean spr_u2022_;
   private ColorModel spr_u00AE_;
   private ImageInputStream spr_u00A9_ = null;
   private int spr_u2019_;
   private ColorModel spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private boolean spr_u2020_;
   private BufferedImage spr_u2026_;
   private SampleModel spr_u203C_;
   private Rectangle spr_u201D_;
   private Rectangle spr_u2031_;

   public void spr_u2523__u2013_/* $VF was: spr┣– */() throws IOException {
      if (!this.spr_u2022_) {
         if (this.spr_u00A9_ == null) {
            throw new IllegalStateException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("~yGbC7DxBeTr\u0017yXc\u0017dRc\u0016"));
         }

         byte b0 = 0;
         byte b1 = 0;
         this.spr_u00A9_.mark();
         this.spr_u2021_ = new spryrfa(this.spr_u00A9_);
         this.spr_u2046_ = new sprivfa(this.spr_u00A9_, this.spr_u2021_);
         this.spr_u201C_ = 3;
         ColorSpace colorspace = ColorSpace.getInstance(1000);
         if (this.spr_u2046_.spr_u232C_ == 3L || this.spr_u2046_.spr_u232C_ == 4L) {
            this.spr_u00A9_.mark();
            this.spr_u00A9_.skipBytes(b0 - this.spr_u2046_.spr_uFE3B_);
            byte[] abyte10 = new byte[b1];
            boolean flag2 = true;
            byte[] abyte = abyte10;
            this.spr_u00A9_.readFully(abyte, 0, b1);
            this.spr_u00A9_.reset();

            try {
               if (this.spr_u2046_.spr_u232C_ == 3L) {
                  colorspace = new ICC_ColorSpace(ICC_Profile.getInstance(new String(abyte)));
               } else {
                  colorspace = new ICC_ColorSpace(ICC_Profile.getInstance(abyte));
               }
            } catch (Exception exception) {
               colorspace = ColorSpace.getInstance(1000);
            }
         }

         sprjlfa sprjlfa;
         if (this.spr_u2046_.spr_u201D_ == 0 || this.spr_u2046_.spr_u2022_ == 4L || this.spr_u2046_.spr_u2022_ == 5L) {
            sprjlfa = this;
            this.spr_u00B6_ = null;
            this.spr_uFE3B_ = null;
         } else if (this.spr_u2046_.spr_u201D_ == 1 || this.spr_u2046_.spr_u201D_ == 4 || this.spr_u2046_.spr_u201D_ == 8) {
            this.spr_u201C_ = 1;
            if (this.spr_u2046_.spr_u201D_ != 8) {
               sprjlfa = this;
               this.spr_uFE3B_ = new MultiPixelPackedSampleModel(0, this.spr_u2046_.spr_u2023_, this.spr_u2046_.spr_uFE3C_, this.spr_u2046_.spr_u201D_);
            } else {
               int[] aint5 = new int[this.spr_u201C_];
               int i4 = 1;
               int[] aint2 = aint5;

               int i1;
               for (int i2 = i1 = 0; i2 < this.spr_u201C_; i2 = i1) {
                  i4 = this.spr_u201C_ - 1;
                  int i3 = i1;
                  i4 -= i1;
                  i1++;
                  aint2[i3] = i4;
               }

               sprjlfa = this;
               this.spr_uFE3B_ = new PixelInterleavedSampleModel(0, this.spr_u2046_.spr_u2023_, this.spr_u2046_.spr_uFE3C_, this.spr_u201C_, this.spr_u201C_ * this.spr_u2046_.spr_u2023_, aint2);
            }

            byte[] abyte1;
            int j;
            byte[] abyte2;
            byte[] abyte3;
            if (sprjlfa.spr_u2046_.spr_uFEFF__u2014_ != 0 && this.spr_u2046_.spr_uFEFF__u2014_ != 1 && this.spr_u2046_.spr_uFEFF__u2014_ != 2) {
               if ((j = this.spr_u2046_.spr_u00AC_.length / 4) > 256) {
                  j = 256;
               }

               byte[] abyte7 = new byte[j];
               byte b3 = 1;
               abyte2 = abyte7;
               byte[] abyte8 = new byte[j];
               abyte3 = abyte8;
               byte[] abyte9 = new byte[j];
               abyte1 = abyte9;

               int k1;
               for (int k2 = k1 = 0; k2 < j; k2 = k1) {
                  int j1 = 4 * k1;
                  int k3 = k1;
                  abyte1[k1] = this.spr_u2046_.spr_u00AC_[j1];
                  abyte3[k1] = this.spr_u2046_.spr_u00AC_[j1 + 1];
                  b3 = this.spr_u2046_.spr_u00AC_[j1 + 2];
                  k1++;
                  abyte2[k3] = b3;
               }
            } else {
               if ((j = this.spr_u2046_.spr_u00AC_.length / 3) > 256) {
                  j = 256;
               }

               byte[] abyte4 = new byte[j];
               byte b2 = 1;
               abyte2 = abyte4;
               byte[] abyte5 = new byte[j];
               abyte3 = abyte5;
               byte[] abyte6 = new byte[j];
               abyte1 = abyte6;

               int l;
               for (int j2 = l = 0; j2 < j; j2 = l) {
                  int k = 3 * l;
                  int j3 = l;
                  abyte1[l] = this.spr_u2046_.spr_u00AC_[k];
                  abyte3[l] = this.spr_u2046_.spr_u00AC_[k + 1];
                  b2 = this.spr_u2046_.spr_u00AC_[k + 2];
                  l++;
                  abyte2[j3] = b2;
               }
            }

            if (j > this.spr_u2046_.spr_u2018_) {
               j = this.spr_u2046_.spr_u2018_;
            }

            sprjlfa = this;
            this.spr_u00B6_ = new IndexColorModel(this.spr_u2046_.spr_u201D_, j, abyte2, abyte3, abyte1);
         } else if (this.spr_u2046_.spr_u201D_ == 16) {
            sprjlfa = this;
            this.spr_u201C_ = 3;
            int[] aint6 = new int[3];
            boolean flag3 = true;
            aint6[0] = this.spr_u2046_.spr_u21A0_;
            aint6[1] = this.spr_u2046_.spr_u224B_;
            aint6[2] = this.spr_u2046_.spr_u2031_;
            this.spr_uFE3B_ = new SinglePixelPackedSampleModel(1, this.spr_u2046_.spr_u2023_, this.spr_u2046_.spr_uFE3C_, aint6);
            this.spr_u00B6_ = new DirectColorModel(colorspace, 16, this.spr_u2046_.spr_u21A0_, this.spr_u2046_.spr_u224B_, this.spr_u2046_.spr_u2031_, 0, false, 1);
         } else if (this.spr_u2046_.spr_u201D_ == 32) {
            this.spr_u201C_ = this.spr_u2046_.spr_u2019_ == 0 ? 3 : 4;
            int[] aint3;
            if (this.spr_u201C_ == 3) {
               aint3 = new int[3];
               boolean flag1 = true;
               aint3[0] = this.spr_u2046_.spr_u21A0_;
               aint3[1] = this.spr_u2046_.spr_u224B_;
               aint3[2] = this.spr_u2046_.spr_u2031_;
            } else {
               aint3 = new int[4];
               boolean flag = true;
               aint3[0] = this.spr_u2046_.spr_u21A0_;
               aint3[1] = this.spr_u2046_.spr_u224B_;
               aint3[2] = this.spr_u2046_.spr_u2031_;
               aint3[3] = this.spr_u2046_.spr_u2019_;
            }

            int[] aint = aint3;
            sprjlfa = this;
            this.spr_uFE3B_ = new SinglePixelPackedSampleModel(3, this.spr_u2046_.spr_u2023_, this.spr_u2046_.spr_uFE3C_, aint);
            this.spr_u00B6_ = new DirectColorModel(colorspace, 32, this.spr_u2046_.spr_u21A0_, this.spr_u2046_.spr_u224B_, this.spr_u2046_.spr_u2031_, this.spr_u2046_.spr_u2019_, false, 3);
         } else {
            this.spr_u201C_ = 3;
            int[] aint4 = new int[this.spr_u201C_];
            int l3 = 1;
            int[] aint1 = aint4;

            int i;
            for (int l1 = i = 0; l1 < this.spr_u201C_; l1 = i) {
               l3 = this.spr_u201C_ - 1;
               int l2 = i;
               l3 -= i;
               i++;
               aint1[l2] = l3;
            }

            sprjlfa = this;
            this.spr_uFE3B_ = new PixelInterleavedSampleModel(0, this.spr_u2046_.spr_u2023_, this.spr_u2046_.spr_uFE3C_, this.spr_u201C_, this.spr_u201C_ * this.spr_u2046_.spr_u2023_, aint1);
            this.spr_u00B6_ = spr_uFEFF__u2014__u2021__uFEFF__u2014_/* $VF was: spr﻿—‡﻿— */(colorspace, this.spr_uFE3B_);
         }

         sprjlfa.spr_u203C_ = this.spr_uFE3B_;
         this.spr_u00AE_ = this.spr_u00B6_;
         this.spr_u00A9_.reset();
         this.spr_u00A9_.skipBytes(this.spr_u2021_.spr_u201D_);
         this.spr_u2022_ = true;
      }
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      return null;
   }

   public static boolean spr_u258C__u201D__uFEFF__u2014_/* $VF was: spr▌”﻿— */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      if (abyte.length != abyte1.length || abyte.length != abyte2.length) {
         return false;
      }

      int i;
      if ((i = abyte.length) != 256) {
         return false;
      }

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         byte b0 = (byte)j;
         if (abyte[j] != b0 || abyte1[j] != b0 || abyte2[j] != b0) {
            return false;
         }
      }

      return true;
   }

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return null;
   }

   @Override
   public Raster readRaster(int i, ImageReadParam imagereadparam) throws IOException {
      return this.read(i, imagereadparam).getData();
   }

   @Override
   public boolean canReadRaster() {
      return true;
   }

   @Override
   public int getWidth(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u2046_.spr_u2023_;
   }

   @Override
   public Iterator getImageTypes(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      ArrayList arraylist = new ArrayList(1);
      arraylist.add(new ImageTypeSpecifier(this.spr_u00AE_, this.spr_u203C_));
      return arraylist.iterator();
   }

   public static ColorModel spr_uFEFF__u2014__u2021__uFEFF__u2014_/* $VF was: spr﻿—‡﻿— */(ColorSpace colorspace, SampleModel samplemodel) {
      IndexColorModel indexcolormodel = null;
      if (samplemodel == null) {
         throw new IllegalArgumentException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("QEOTNAoKFAN\u0004KW\u0002JWHN"));
      }

      int i;
      if ((i = samplemodel.getNumBands()) >= 1 && i <= 4) {
         int j = samplemodel.getDataType();
         if (samplemodel instanceof ComponentSampleModel) {
            if (j >= 0 && j <= 5) {
               if (colorspace == null) {
                  colorspace = i <= 2 ? ColorSpace.getInstance(1003) : ColorSpace.getInstance(1000);
               }

               boolean flag1 = i == 2 || i == 4;
               int i2 = flag1 ? 3 : 1;
               boolean flag3 = false;
               int l2 = DataBuffer.getDataTypeSize(j);
               int[] aint3 = new int[i];
               boolean flag5 = true;
               int[] aint2 = aint3;

               int j3;
               for (int i4 = j3 = 0; i4 < i; i4 = j3) {
                  aint2[j3++] = l2;
               }

               return new ComponentColorModel(colorspace, aint2, flag1, flag3, i2, j);
            } else {
               return null;
            }
         } else if (samplemodel instanceof SinglePixelPackedSampleModel) {
            int j1;
            int j2;
            int k2;
            int i3;
            SinglePixelPackedSampleModel singlepixelpackedsamplemodel1;
            label84: {
               SinglePixelPackedSampleModel singlepixelpackedsamplemodel;
               int[] aint1 = (singlepixelpackedsamplemodel = (SinglePixelPackedSampleModel)samplemodel).getBitMasks();
               boolean flag2 = false;
               boolean flag4 = false;
               boolean flag = false;
               j1 = 0;
               if ((i = aint1.length) <= 2) {
                  j2 = k2 = i3 = aint1[0];
                  if (i == 2) {
                     singlepixelpackedsamplemodel1 = singlepixelpackedsamplemodel;
                     j1 = aint1[1];
                     break label84;
                  }
               } else {
                  j2 = aint1[0];
                  k2 = aint1[1];
                  i3 = aint1[2];
                  if (i == 4) {
                     j1 = aint1[3];
                  }
               }

               singlepixelpackedsamplemodel1 = singlepixelpackedsamplemodel;
            }

            int[] aint = singlepixelpackedsamplemodel1.getSampleSize();
            int k1 = 0;

            int l1;
            for (int l3 = l1 = 0; l3 < aint.length; l3 = l1) {
               k1 += aint[l1++];
            }

            if (colorspace == null) {
               colorspace = ColorSpace.getInstance(1000);
            }

            return new DirectColorModel(colorspace, k1, j2, k2, i3, j1, false, samplemodel.getDataType());
         } else {
            if (samplemodel instanceof MultiPixelPackedSampleModel) {
               int k = ((MultiPixelPackedSampleModel)samplemodel).getPixelBitStride();
               int l;
               byte[] abyte1 = new byte[l = 1 << k];
               byte b0 = 1;
               byte[] abyte = abyte1;

               int i1;
               for (int k3 = i1 = 0; k3 < l; k3 = i1) {
                  int j4 = i1;
                  b0 = (byte)(255 * i1 / (l - 1));
                  i1++;
                  abyte[j4] = b0;
               }

               indexcolormodel = new IndexColorModel(k, l, abyte, abyte, abyte);
            }

            return indexcolormodel;
         }
      } else {
         return null;
      }
   }

   public sprjlfa(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u2022_ = false;
      this.spr_u2122_ = true;
      this.spr_u2020_ = false;
   }

   @Override
   public boolean isRandomAccessEasy(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u2046_.spr_u2022_ == 0L;
   }

   @Override
   public void setInput(Object object, boolean i, boolean j) {
      super.setInput(object, (boolean)i, (boolean)j);
      this.spr_u00A9_ = (ImageInputStream)object;
      if (this.spr_u00A9_ != null) {
         this.spr_u00A9_.setByteOrder(ByteOrder.LITTLE_ENDIAN);
      }

      this.spr_u2042__u2021__uFEFF__u2014_/* $VF was: spr⁂‡﻿— */();
   }

   @Override
   public BufferedImage read(int i, ImageReadParam imagereadparam) throws IOException {
      if (this.spr_u00A9_ == null) {
         throw new IllegalStateException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("^YgBc\u0017dCeRvZ7^d\u0017yB{["));
      }

      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.clearAbortRequest();
      this.processImageStarted(i);
      if (imagereadparam == null) {
         imagereadparam = this.getDefaultReadParam();
      }

      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2031_ = new Rectangle(0, 0, 0, 0);
      this.spr_u201D_ = new Rectangle(0, 0, 0, 0);
      computeRegions(imagereadparam, this.spr_u2046_.spr_u2023_, this.spr_u2046_.spr_uFE3C_, imagereadparam.getDestination(), this.spr_u2031_, this.spr_u201D_);
      this.spr_u2018_ = imagereadparam.getSourceXSubsampling();
      this.spr_u2019_ = imagereadparam.getSourceYSubsampling();
      this.spr_u00A7_ = imagereadparam.getSourceBands();
      this.spr_u203B_ = imagereadparam.getDestinationBands();
      this.spr_u2020_ = this.spr_u00A7_ != null && this.spr_u203B_ != null;
      this.spr_u2122_ = this.spr_u201D_.equals(new Rectangle(0, 0, this.spr_u2046_.spr_u2023_, this.spr_u2046_.spr_uFE3C_)) || this.spr_u2020_;
      if (!this.spr_u2020_) {
         int l = 0;
         int[] aint2 = new int[this.spr_u201C_];
         boolean flag1 = true;
         this.spr_u00A7_ = aint2;
         int[] aint1 = new int[this.spr_u201C_];
         boolean flag = true;
         this.spr_u203B_ = aint1;

         for (int j = 0; l < this.spr_u201C_; l = j) {
            int i1 = j;
            int k = this.spr_u00A7_[j] = j;
            j++;
            this.spr_u203B_[i1] = k;
         }
      }

      this.spr_u2026_ = imagereadparam.getDestination();
      WritableRaster writableraster = null;
      if (this.spr_u2026_ == null) {
         if (this.spr_uFE3B_ != null && this.spr_u00B6_ != null) {
            this.spr_uFE3B_ = this.spr_uFE3B_.createCompatibleSampleModel(this.spr_u201D_.x + this.spr_u201D_.width, this.spr_u201D_.y + this.spr_u201D_.height);
            if (this.spr_u2020_) {
               this.spr_uFE3B_ = this.spr_uFE3B_.createSubsetSampleModel(this.spr_u00A7_);
            }

            writableraster = Raster.createWritableRaster(this.spr_uFE3B_, new Point());
            this.spr_u2026_ = new BufferedImage(this.spr_u00B6_, writableraster, false, null);
         }
      } else {
         writableraster = this.spr_u2026_.getWritableTile(0, 0);
         this.spr_uFE3B_ = this.spr_u2026_.getSampleModel();
         this.spr_u00B6_ = this.spr_u2026_.getColorModel();
         this.spr_u2122_ = this.spr_u2122_ & this.spr_u201D_.equals(writableraster.getBounds());
      }

      byte[] abyte;
      short[] ashort;
      int[] aint;
      sprjlfa sprjlfa;
      label155: {
         abyte = null;
         ashort = null;
         aint = null;
         if (this.spr_uFE3B_ != null) {
            if (this.spr_uFE3B_.getDataType() == 0) {
               abyte = ((DataBufferByte)writableraster.getDataBuffer()).getData();
               sprjlfa = this;
               break label155;
            }

            if (this.spr_uFE3B_.getDataType() == 1) {
               ashort = ((DataBufferUShort)writableraster.getDataBuffer()).getData();
               sprjlfa = this;
               break label155;
            }

            if (this.spr_uFE3B_.getDataType() == 3) {
               aint = ((DataBufferInt)writableraster.getDataBuffer()).getData();
            }
         }

         sprjlfa = this;
      }

      ImageInputStream imageinputstream = (ImageInputStream)sprjlfa.getInput();
      if (this.spr_u2046_.spr_u201D_ >= 24) {
         if (this.spr_u2046_.spr_u201D_ == 64) {
            imageinputstream.seek(0L);
            BufferedImage bufferedimage = sprnvfa.spr_u2500__u00A9__uFEFF__u2014_/* $VF was: spr─©﻿— */(imageinputstream, false);
            Hashtable hashtable;
            (hashtable = new Hashtable()).put(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("FKPQTrMZAN"), 64);
            this.spr_u2026_ = new BufferedImage(bufferedimage.getColorModel(), bufferedimage.getRaster(), bufferedimage.isAlphaPremultiplied(), hashtable);
            return this.spr_u2026_;
         }

         if (this.spr_u2046_.spr_uFEFF__u2014_ == 9 && this.spr_u00B6_.getPixelSize() > 24) {
            imageinputstream.seek(0L);
            return sprnvfa.spr_u2500__u00A9__uFEFF__u2014_/* $VF was: spr─©﻿— */(imageinputstream, false);
         }
      }

      label144: {
         label142:
         switch (this.spr_u2046_.spr_uFEFF__u2014_) {
            case 0:
               sprjlfa = this;


               this.spr_u25A6__u201C__uFEFF__u2014_/* $VF was: spr▦“﻿— */(abyte);
               break label144;
            case 1:
               sprjlfa = this;
               this.spr_u3180__u201D__uFEFF__u2014_/* $VF was: sprㆀ”﻿— */(abyte);
               break label144;
            case 2:
               sprjlfa = this;
               this.spr_u232D__u201D__uFEFF__u2014_/* $VF was: spr⌭”﻿— */(abyte);
               break label144;
            case 3:
               sprjlfa = this;
               this.spr_u2586__u201D__uFEFF__u2014_/* $VF was: spr▆”﻿— */(abyte);
               break label144;
            case 4:
               sprjlfa = this;
               this.spr_u25A6__u201C__uFEFF__u2014_/* $VF was: spr▦“﻿— */(abyte);
               break label144;
            case 5:
               switch ((int)this.spr_u2046_.spr_u2022_) {
                  case 0:
                     sprjlfa = this;


                     this.spr_u3180__u201D__uFEFF__u2014_/* $VF was: sprㆀ”﻿— */(abyte);
                     break label144;
                  case 2:
                     sprjlfa = this;
                     this.spr_u3028__u201D__uFEFF__u2014_/* $VF was: spr〨”﻿— */(abyte);
                     break label144;
                  default:
                     throw new RuntimeException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("~yAv[~S7TxZgErDd^xY"));
               }
            case 6:
               switch ((int)this.spr_u2046_.spr_u2022_) {
                  case 0:
                     sprjlfa = this;


                     this.spr_u232D__u201D__uFEFF__u2014_/* $VF was: spr⌭”﻿— */(abyte);
                     break label144;
                  case 1:
                     sprjlfa = this;
                     this.spr_u2580__u201D__uFEFF__u2014_/* $VF was: spr▀”﻿— */(abyte);
                     break label144;
                  default:
                     throw new RuntimeException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("kJTENMF\u0004AKOTPAQWKKL"));
               }
            case 7:
               sprjlfa = this;
               this.spr_u2586__u201D__uFEFF__u2014_/* $VF was: spr▆”﻿— */(abyte);
               break label144;
            case 8:
               sprjlfa = this;
               this.spr_u251B__u201D__uFEFF__u2014_/* $VF was: spr┛”﻿— */(ashort);
               break label144;
            case 9:
               throw new IllegalStateException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u007fXb[s\u0017uR7_vYs[rS7^y\u0017UZgsrTxSrE"));
            case 10:
               sprjlfa = this;
               this.spr_u25A6__u201C__uFEFF__u2014_/* $VF was: spr▦“﻿— */(abyte);
               break label144;
            case 11:
               switch ((int)this.spr_u2046_.spr_u2022_) {
                  case 0:
                     sprjlfa = this;


                     this.spr_u3180__u201D__uFEFF__u2014_/* $VF was: sprㆀ”﻿— */(abyte);
                     break label142;
                  case 2:
                     sprjlfa = this;
                     this.spr_u3028__u201D__uFEFF__u2014_/* $VF was: spr〨”﻿— */(abyte);
                     break label142;
                  default:
                     throw new RuntimeException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("kJTENMF\u0004AKOTPAQWKKL"));
               }
            case 12:
               sprjlfa = this;
               break;
            case 13:
               sprjlfa = this;
               this.spr_u251B__u201D__uFEFF__u2014_/* $VF was: spr┛”﻿— */(ashort);
               break label144;
            case 14:
               sprjlfa = this;
               this.spr_u2586__u201D__uFEFF__u2014_/* $VF was: spr▆”﻿— */(abyte);
               break label144;
            case 15:
               this.spr_u2592__u201D__uFEFF__u2014_/* $VF was: spr▒”﻿— */(aint);
            default:
               sprjlfa = this;
               break label144;
            case 16:
            case 17:
            case 18:
               sprjlfa = this;
               this.spr_u2026_ = this.spr_u251D__u201D__uFEFF__u2014_/* $VF was: spr┝”﻿— */((int)this.spr_u2046_.spr_u2022_, this.spr_u2026_, imagereadparam);
               break label144;
         }

         switch ((int)sprjlfa.spr_u2046_.spr_u2022_) {
            case 0:
               sprjlfa = this;


               this.spr_u232D__u201D__uFEFF__u2014_/* $VF was: spr⌭”﻿— */(abyte);
               break;
            case 1:
               sprjlfa = this;
               this.spr_u2580__u201D__uFEFF__u2014_/* $VF was: spr▀”﻿— */(abyte);
               break;
            default:
               throw new RuntimeException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("~yAv[~S7TxZgErDd^xY"));
         }
      }

      if (sprjlfa.abortRequested()) {
         this.processReadAborted();
         sprjlfa = this;
      } else {
         this.processImageComplete();
         sprjlfa = this;
      }

      return sprjlfa.spr_u2026_;
   }

   @Override
   public ImageReadParam getDefaultReadParam() {
      return new ImageReadParam();
   }

   @Override
   public int getHeight(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u2046_.spr_uFE3C_;
   }

   @Override
   public void reset() {
      super.reset();
      this.spr_u00A9_ = null;
      this.spr_u2042__u2021__uFEFF__u2014_/* $VF was: spr⁂‡﻿— */();
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      if (this.spr_u00A9_ == null) {
         throw new IllegalStateException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("~yGbC7DcErVz\u0017~D7YxC7DrC"));
      } else if (this.seekForwardOnly && i) {
         throw new IllegalStateException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("qLE@HG\u0004VK\u0002WGEPGJ"));
      } else {
         return 1;
      }
   }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 != 0) {
               throw new IndexOutOfBoundsException(sprdih.spr_u2156__u201C_((String)"KICCGmL@G\\\u0002\u0005\u001f\u0004\u0012"));
           }
       }

   private void spr_u25A6__u201C__uFEFF__u2014_(byte[] arg0) throws IOException {
      int var2;
      int var3;
      if ((var3 = (var2 = (this.spr_u2046_.spr_u2023_ + 7) / 8) % 4) != 0) {
         var3 = 4 - var3;
      }

      int var4 = var2 + var3;
      if (this.spr_u2122_) {
         int var5 = this.spr_u2046_.spr_u00A9_ ? (this.spr_u2046_.spr_uFE3C_ - 1) * var2 : 0;

         int var6;
         for(int var10000 = var6 = 0; var10000 < this.spr_u2046_.spr_uFE3C_; var10000 = var6) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.readFully(arg0, var5, var2);
            this.spr_u00A9_.skipBytes(var3);
            var5 += this.spr_u2046_.spr_u00A9_ ? -var2 : var2;
            int[] var10010 = new int[1];
            boolean var10012 = true;
            var10010[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var6, this.spr_u201D_.width, 1, 1, 1, var10010);
            float var10001 = 100.0F * (float)var6;
            ++var6;
            this.processImageProgress(var10001 / (float)this.spr_u201D_.height);
         }
      } else {
         byte[] var23 = new byte[var4];
         boolean var10002 = true;
         byte[] var17 = var23;
         int var18 = ((MultiPixelPackedSampleModel)this.spr_uFE3B_).getScanlineStride();
         int var24;
         if (this.spr_u2046_.spr_u00A9_) {
            int var7 = this.spr_u2031_.y + (this.spr_u201D_.height - 1) * this.spr_u2019_;
            var24 = var4;
            this.spr_u00A9_.skipBytes(var4 * (this.spr_u2046_.spr_uFE3C_ - 1 - var7));
         } else {
            this.spr_u00A9_.skipBytes(var4 * this.spr_u2031_.y);
            var24 = var4;
         }

         int var19 = var24 * (this.spr_u2019_ - 1);
         int[] var10005 = new int[this.spr_u201D_.width];
         boolean var10007 = true;
         int[] var8 = var10005;
         int[] var10004 = new int[this.spr_u201D_.width];
         boolean var10006 = true;
         int[] var9 = var10004;
         int[] var10003 = new int[this.spr_u201D_.width];
         boolean var34 = true;
         int[] var10 = var10003;
         int[] var29 = new int[this.spr_u201D_.width];
         boolean var33 = true;
         int[] var11 = var29;
         int var12 = this.spr_u201D_.x;
         int var13 = this.spr_u2031_.x;
         int var14 = 0;

         for(int var25 = var12; var25 < this.spr_u201D_.x + this.spr_u201D_.width; var25 = var12) {
            var10[var14] = var13 >> 3;
            var8[var14] = 7 - (var13 & 7);
            var11[var14] = var12 >> 3;
            int var30 = 7 - (var12 & 7);
            ++var12;
            var9[var14] = var30;
            ++var14;
            var13 += this.spr_u2018_;
         }

         var12 = this.spr_u201D_.y * var18;
         if (this.spr_u2046_.spr_u00A9_) {
            var12 += (this.spr_u201D_.height - 1) * var18;
         }

         var13 = 0;
         var14 = this.spr_u2031_.y;

         for(int var26 = var13; var26 < this.spr_u201D_.height; var26 = var13) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.read(var17, 0, var4);
            int var15 = 0;

            for(int var27 = var15; var27 < this.spr_u201D_.width; var27 = var15) {
               int var16 = var17[var10[var15]] >> var8[var15] & 1;
               int var28 = var12 + var11[var15];
               byte var31 = (byte)(arg0[var12 + var11[var15]] | var16 << var9[var15]);
               ++var15;
               arg0[var28] = var31;
            }

            var12 += this.spr_u2046_.spr_u00A9_ ? -var18 : var18;
            this.spr_u00A9_.skipBytes(var19);
            int[] var10011 = new int[1];
            boolean var10013 = true;
            var10011[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var13, this.spr_u201D_.width, 1, 1, 1, var10011);
            float var32 = 100.0F * (float)var13;
            ++var13;
            this.processImageProgress(var32 / (float)this.spr_u201D_.height);
            var14 += this.spr_u2019_;
         }
      }

   }

   private void spr_u3180__u201D__uFEFF__u2014_(byte[] arg0) throws IOException {
      int var2;
      int var3;
      if ((var3 = (var2 = (this.spr_u2046_.spr_u2023_ + 1) / 2) % 4) != 0) {
         var3 = 4 - var3;
      }

      int var4 = var2 + var3;
      if (this.spr_u2122_) {
         int var5 = this.spr_u2046_.spr_u00A9_ ? (this.spr_u2046_.spr_uFE3C_ - 1) * var2 : 0;

         int var6;
         for(int var10000 = var6 = 0; var10000 < this.spr_u2046_.spr_uFE3C_; var10000 = var6) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.readFully(arg0, var5, var2);
            this.spr_u00A9_.skipBytes(var3);
            var5 += this.spr_u2046_.spr_u00A9_ ? -var2 : var2;
            int[] var10010 = new int[1];
            boolean var10012 = true;
            var10010[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var6, this.spr_u201D_.width, 1, 1, 1, var10010);
            float var10001 = 100.0F * (float)var6;
            ++var6;
            this.processImageProgress(var10001 / (float)this.spr_u201D_.height);
         }
      } else {
         byte[] var23 = new byte[var4];
         boolean var10002 = true;
         byte[] var17 = var23;
         int var18 = ((MultiPixelPackedSampleModel)this.spr_uFE3B_).getScanlineStride();
         int var24;
         if (this.spr_u2046_.spr_u00A9_) {
            int var7 = this.spr_u2031_.y + (this.spr_u201D_.height - 1) * this.spr_u2019_;
            var24 = var4;
            this.spr_u00A9_.skipBytes(var4 * (this.spr_u2046_.spr_uFE3C_ - 1 - var7));
         } else {
            this.spr_u00A9_.skipBytes(var4 * this.spr_u2031_.y);
            var24 = var4;
         }

         int var19 = var24 * (this.spr_u2019_ - 1);
         int[] var10005 = new int[this.spr_u201D_.width];
         boolean var10007 = true;
         int[] var8 = var10005;
         int[] var10004 = new int[this.spr_u201D_.width];
         boolean var10006 = true;
         int[] var9 = var10004;
         int[] var10003 = new int[this.spr_u201D_.width];
         boolean var34 = true;
         int[] var10 = var10003;
         int[] var29 = new int[this.spr_u201D_.width];
         boolean var33 = true;
         int[] var11 = var29;
         int var12 = this.spr_u201D_.x;
         int var13 = this.spr_u2031_.x;
         int var14 = 0;

         for(int var25 = var12; var25 < this.spr_u201D_.x + this.spr_u201D_.width; var25 = var12) {
            var10[var14] = var13 >> 1;
            var8[var14] = 1 - (var13 & 1) << 2;
            var11[var14] = var12 >> 1;
            int var30 = 1 - (var12 & 1) << 2;
            ++var12;
            var9[var14] = var30;
            ++var14;
            var13 += this.spr_u2018_;
         }

         var12 = this.spr_u201D_.y * var18;
         if (this.spr_u2046_.spr_u00A9_) {
            var12 += (this.spr_u201D_.height - 1) * var18;
         }

         var13 = 0;
         var14 = this.spr_u2031_.y;

         for(int var26 = var13; var26 < this.spr_u201D_.height; var26 = var13) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.read(var17, 0, var4);
            int var15 = 0;

            for(int var27 = var15; var27 < this.spr_u201D_.width; var27 = var15) {
               int var16 = var17[var10[var15]] >> var8[var15] & 15;
               int var28 = var12 + var11[var15];
               byte var31 = (byte)(arg0[var12 + var11[var15]] | var16 << var9[var15]);
               ++var15;
               arg0[var28] = var31;
            }

            var12 += this.spr_u2046_.spr_u00A9_ ? -var18 : var18;
            this.spr_u00A9_.skipBytes(var19);
            int[] var10011 = new int[1];
            boolean var10013 = true;
            var10011[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var13, this.spr_u201D_.width, 1, 1, 1, var10011);
            float var32 = 100.0F * (float)var13;
            ++var13;
            this.processImageProgress(var32 / (float)this.spr_u201D_.height);
            var14 += this.spr_u2019_;
         }
      }

   }

   private void spr_u232D__u201D__uFEFF__u2014_(byte[] arg0) throws IOException {
      int var2;
      if ((var2 = this.spr_u2046_.spr_u2023_ % 4) != 0) {
         var2 = 4 - var2;
      }

      int var3 = this.spr_u2046_.spr_u2023_ + var2;
      if (this.spr_u2122_) {
         int var4 = this.spr_u2046_.spr_u00A9_ ? (this.spr_u2046_.spr_uFE3C_ - 1) * this.spr_u2046_.spr_u2023_ : 0;

         int var5;
         for(int var10000 = var5 = 0; var10000 < this.spr_u2046_.spr_uFE3C_; var10000 = var5) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.readFully(arg0, var4, this.spr_u2046_.spr_u2023_);
            this.spr_u00A9_.skipBytes(var2);
            var4 += this.spr_u2046_.spr_u00A9_ ? -this.spr_u2046_.spr_u2023_ : this.spr_u2046_.spr_u2023_;
            int[] var10010 = new int[1];
            boolean var10012 = true;
            var10010[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var5, this.spr_u201D_.width, 1, 1, 1, var10010);
            float var10001 = 100.0F * (float)var5;
            ++var5;
            this.processImageProgress(var10001 / (float)this.spr_u201D_.height);
         }
      } else {
         byte[] var16 = new byte[var3];
         byte var10002 = 1;
         byte[] var12 = var16;
         int var13 = ((ComponentSampleModel)this.spr_uFE3B_).getScanlineStride();
         int var17;
         if (this.spr_u2046_.spr_u00A9_) {
            int var6 = this.spr_u2031_.y + (this.spr_u201D_.height - 1) * this.spr_u2019_;
            var17 = var3;
            this.spr_u00A9_.skipBytes(var3 * (this.spr_u2046_.spr_uFE3C_ - 1 - var6));
         } else {
            this.spr_u00A9_.skipBytes(var3 * this.spr_u2031_.y);
            var17 = var3;
         }

         int var14 = var17 * (this.spr_u2019_ - 1);
         int var7 = this.spr_u201D_.y * var13;
         if (this.spr_u2046_.spr_u00A9_) {
            var7 += (this.spr_u201D_.height - 1) * var13;
         }

         var7 += this.spr_u201D_.x;
         int var8 = 0;
         int var9 = this.spr_u2031_.y;

         for(int var18 = var8; var18 < this.spr_u201D_.height; var18 = var8) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.read(var12, 0, var3);
            int var10 = 0;
            int var11 = this.spr_u2031_.x;

            for(int var19 = var10; var19 < this.spr_u201D_.width; var19 = var10) {
               int var20 = var7 + var10;
               var10002 = var12[var11];
               ++var10;
               arg0[var20] = var10002;
               var11 += this.spr_u2018_;
            }

            var7 += this.spr_u2046_.spr_u00A9_ ? -var13 : var13;
            this.spr_u00A9_.skipBytes(var14);
            int[] var10011 = new int[1];
            boolean var10013 = true;
            var10011[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var8, this.spr_u201D_.width, 1, 1, 1, var10011);
            float var22 = 100.0F * (float)var8;
            ++var8;
            this.processImageProgress(var22 / (float)this.spr_u201D_.height);
            var9 += this.spr_u2019_;
         }
      }

   }

   private void spr_u2586__u201D__uFEFF__u2014_(byte[] arg0) throws IOException {
      int var2;
      if ((var2 = this.spr_u2046_.spr_u2023_ * 3 % 4) != 0) {
         var2 = 4 - var2;
      }

      int var3;
      int var4 = (var3 = this.spr_u2046_.spr_u2023_ * 3) + var2;
      if (this.spr_u2122_) {
         int var5 = this.spr_u2046_.spr_u00A9_ ? (this.spr_u2046_.spr_uFE3C_ - 1) * this.spr_u2046_.spr_u2023_ * 3 : 0;

         int var6;
         for(int var10000 = var6 = 0; var10000 < this.spr_u2046_.spr_uFE3C_; var10000 = var6) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.readFully(arg0, var5, var3);
            this.spr_u00A9_.skipBytes(var2);
            var5 += this.spr_u2046_.spr_u00A9_ ? -var3 : var3;
            int[] var10010 = new int[1];
            boolean var10012 = true;
            var10010[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var6, this.spr_u201D_.width, 1, 1, 1, var10010);
            float var10001 = 100.0F * (float)var6;
            ++var6;
            this.processImageProgress(var10001 / (float)this.spr_u201D_.height);
         }
      } else {
         byte[] var19 = new byte[var4];
         byte var10002 = 1;
         byte[] var15 = var19;
         var3 = ((ComponentSampleModel)this.spr_uFE3B_).getScanlineStride();
         int var20;
         if (this.spr_u2046_.spr_u00A9_) {
            int var16 = this.spr_u2031_.y + (this.spr_u201D_.height - 1) * this.spr_u2019_;
            var20 = var4;
            this.spr_u00A9_.skipBytes(var4 * (this.spr_u2046_.spr_uFE3C_ - 1 - var16));
         } else {
            this.spr_u00A9_.skipBytes(var4 * this.spr_u2031_.y);
            var20 = var4;
         }

         int var17 = var20 * (this.spr_u2019_ - 1);
         int var7 = this.spr_u201D_.y * var3;
         if (this.spr_u2046_.spr_u00A9_) {
            var7 += (this.spr_u201D_.height - 1) * var3;
         }

         var7 += this.spr_u201D_.x * 3;
         int var8 = 0;
         int var9 = this.spr_u2031_.y;

         for(int var21 = var8; var21 < this.spr_u201D_.height; var21 = var8) {
            if (this.abortRequested()) {
               return;
            }

            this.spr_u00A9_.read(var15, 0, var4);
            int var10 = 0;
            int var11 = 3 * this.spr_u2031_.x;

            for(int var22 = var10; var22 < this.spr_u201D_.width; var22 = var10) {
               int var12 = 3 * var10 + var7;

               int var13;
               for(int var23 = var13 = 0; var23 < this.spr_u203B_.length; var23 = var13) {
                  int var24 = var12 + this.spr_u203B_[var13];
                  var10002 = var15[var11 + this.spr_u00A7_[var13]];
                  ++var13;
                  arg0[var24] = var10002;
               }

               ++var10;
               var11 += 3 * this.spr_u2018_;
            }

            var7 += this.spr_u2046_.spr_u00A9_ ? -var3 : var3;
            this.spr_u00A9_.skipBytes(var17);
            int[] var10011 = new int[1];
            boolean var10013 = true;
            var10011[0] = 0;
            this.processImageUpdate(this.spr_u2026_, 0, var8, this.spr_u201D_.width, 1, 1, 1, var10011);
            float var26 = 100.0F * (float)var8;
            ++var8;
            this.processImageProgress(var26 / (float)this.spr_u201D_.height);
            var9 += this.spr_u2019_;
         }
      }

   }

   private /* synthetic */ void spr_u2042__u2021__uFEFF__u2014_() {
        sprjlfa sprjlfa2 = this;
        this.spr_u2022_ = false;
        sprjlfa2.spr_u2026_ = null;
        sprjlfa2.spr_u203C_ = null;
        sprjlfa2.spr_uFE3B_ = null;
        sprjlfa sprjlfa3 = this;
        sprjlfa3.spr_u00AE_ = null;
        sprjlfa3.spr_u00B6_ = null;
    }

   private void spr_u3028__u201D__uFEFF__u2014_(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprivfa recoveredValue0 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprivfa)(recoveredValue0)).spr_uFE34_;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != 0) {
         int recoveredValue4 = 0;
         com.spire.presentation.packages.sprivfa recoveredValue5 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprivfa)(recoveredValue5)).spr_u2023_;
         int recoveredValue7 = (recoveredValue6 % 4);
         int recoveredValue8 = recoveredValue7;
         if (recoveredValue7 == 0) {
            byte[] recoveredValue9 = new byte[recoveredValue3];
            byte[] recoveredValue10 = recoveredValue9;
            javax.imageio.stream.ImageInputStream recoveredValue11 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue11)).readFully((byte[])(recoveredValue10), (int)(0), (int)(recoveredValue3));
            this.spr_u06E9__u2021__uFEFF__u2014_((int)(recoveredValue3), (int)(recoveredValue4), (byte[])(recoveredValue10), (byte[])(arg0));
            return;
         } else {
            int recoveredValue12 = (4 - recoveredValue8);
            int recoveredValue13 = recoveredValue12;
            byte[] recoveredValue14 = new byte[recoveredValue3];
            byte[] recoveredValue15 = recoveredValue14;
            javax.imageio.stream.ImageInputStream recoveredValue16 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue16)).readFully((byte[])(recoveredValue15), (int)(0), (int)(recoveredValue3));
            this.spr_u06E9__u2021__uFEFF__u2014_((int)(recoveredValue3), (int)(recoveredValue13), (byte[])(recoveredValue15), (byte[])(arg0));
            return;
         }
      } else {
         com.spire.presentation.packages.spryrfa recoveredValue17 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2021_;
         long recoveredValue18 = ((com.spire.presentation.packages.spryrfa)(recoveredValue17)).spr_u203C_;
         com.spire.presentation.packages.spryrfa recoveredValue19 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2021_;
         long recoveredValue20 = ((com.spire.presentation.packages.spryrfa)(recoveredValue19)).spr_u201D_;
         long recoveredValue21 = (recoveredValue18 - recoveredValue20);
         int recoveredValue22 = (int)(recoveredValue21);
         int recoveredValue23 = recoveredValue22;
         int recoveredValue24 = 0;
         com.spire.presentation.packages.sprivfa recoveredValue25 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         int recoveredValue26 = ((com.spire.presentation.packages.sprivfa)(recoveredValue25)).spr_u2023_;
         int recoveredValue27 = (recoveredValue26 % 4);
         int recoveredValue28 = recoveredValue27;
         if (recoveredValue27 == 0) {
            byte[] recoveredValue29 = new byte[recoveredValue23];
            byte[] recoveredValue30 = recoveredValue29;
            javax.imageio.stream.ImageInputStream recoveredValue31 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue31)).readFully((byte[])(recoveredValue30), (int)(0), (int)(recoveredValue23));
            this.spr_u06E9__u2021__uFEFF__u2014_((int)(recoveredValue23), (int)(recoveredValue24), (byte[])(recoveredValue30), (byte[])(arg0));
            return;
         } else {
            int recoveredValue32 = (4 - recoveredValue28);
            int recoveredValue33 = recoveredValue32;
            byte[] recoveredValue34 = new byte[recoveredValue23];
            byte[] recoveredValue35 = recoveredValue34;
            javax.imageio.stream.ImageInputStream recoveredValue36 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue36)).readFully((byte[])(recoveredValue35), (int)(0), (int)(recoveredValue23));
            this.spr_u06E9__u2021__uFEFF__u2014_((int)(recoveredValue23), (int)(recoveredValue33), (byte[])(recoveredValue35), (byte[])(arg0));
            return;
         }
      }
   }

   private void spr_u2580__u201D__uFEFF__u2014_(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprivfa recoveredValue0 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprivfa)(recoveredValue0)).spr_uFE34_;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != 0) {
         int recoveredValue4 = 0;
         com.spire.presentation.packages.sprivfa recoveredValue5 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprivfa)(recoveredValue5)).spr_u2023_;
         int recoveredValue7 = (recoveredValue6 % 4);
         int recoveredValue8 = recoveredValue7;
         if (recoveredValue7 == 0) {
            byte[] recoveredValue9 = new byte[recoveredValue3];
            byte[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = 0;
            javax.imageio.stream.ImageInputStream recoveredValue12 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue12)).readFully((byte[])(recoveredValue10), (int)(0), (int)(recoveredValue3));
            this.spr_u252D__u201D__uFEFF__u2014_((int)(recoveredValue3), (int)(recoveredValue4), (byte[])(recoveredValue10), (byte[])(arg0));
            return;
         } else {
            int recoveredValue13 = (4 - recoveredValue8);
            int recoveredValue14 = recoveredValue13;
            byte[] recoveredValue15 = new byte[recoveredValue3];
            byte[] recoveredValue16 = recoveredValue15;
            int recoveredValue17 = 0;
            javax.imageio.stream.ImageInputStream recoveredValue18 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue18)).readFully((byte[])(recoveredValue16), (int)(0), (int)(recoveredValue3));
            this.spr_u252D__u201D__uFEFF__u2014_((int)(recoveredValue3), (int)(recoveredValue14), (byte[])(recoveredValue16), (byte[])(arg0));
            return;
         }
      } else {
         com.spire.presentation.packages.spryrfa recoveredValue19 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2021_;
         long recoveredValue20 = ((com.spire.presentation.packages.spryrfa)(recoveredValue19)).spr_u203C_;
         com.spire.presentation.packages.spryrfa recoveredValue21 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2021_;
         long recoveredValue22 = ((com.spire.presentation.packages.spryrfa)(recoveredValue21)).spr_u201D_;
         long recoveredValue23 = (recoveredValue20 - recoveredValue22);
         int recoveredValue24 = (int)(recoveredValue23);
         int recoveredValue25 = recoveredValue24;
         int recoveredValue26 = 0;
         com.spire.presentation.packages.sprivfa recoveredValue27 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         int recoveredValue28 = ((com.spire.presentation.packages.sprivfa)(recoveredValue27)).spr_u2023_;
         int recoveredValue29 = (recoveredValue28 % 4);
         int recoveredValue30 = recoveredValue29;
         if (recoveredValue29 == 0) {
            byte[] recoveredValue31 = new byte[recoveredValue25];
            byte[] recoveredValue32 = recoveredValue31;
            int recoveredValue33 = 0;
            javax.imageio.stream.ImageInputStream recoveredValue34 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue34)).readFully((byte[])(recoveredValue32), (int)(0), (int)(recoveredValue25));
            this.spr_u252D__u201D__uFEFF__u2014_((int)(recoveredValue25), (int)(recoveredValue26), (byte[])(recoveredValue32), (byte[])(arg0));
            return;
         } else {
            int recoveredValue35 = (4 - recoveredValue30);
            int recoveredValue36 = recoveredValue35;
            byte[] recoveredValue37 = new byte[recoveredValue25];
            byte[] recoveredValue38 = recoveredValue37;
            int recoveredValue39 = 0;
            javax.imageio.stream.ImageInputStream recoveredValue40 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue40)).readFully((byte[])(recoveredValue38), (int)(0), (int)(recoveredValue25));
            this.spr_u252D__u201D__uFEFF__u2014_((int)(recoveredValue25), (int)(recoveredValue36), (byte[])(recoveredValue38), (byte[])(arg0));
            return;
         }
      }
   }

   private /* synthetic */ void spr_u251B__u201D__uFEFF__u2014_(short[] arg0) throws IOException {
        int n = this.spr_u2046_.spr_u2023_ * 2 % 4;
        if (n != 0) {
            n = 4 - n;
        }
        sprjlfa sprjlfa2 = this;
        int n2 = sprjlfa2.spr_u2046_.spr_u2023_ + n / 2;
        if (sprjlfa2.spr_u2122_) {
            int n3;
            int n4 = this.spr_u2046_.spr_u00A9_ ? (this.spr_u2046_.spr_uFE3C_ - 1) * this.spr_u2046_.spr_u2023_ : 0;
            int n5 = n3 = 0;
            while (n5 < this.spr_u2046_.spr_uFE3C_) {
                if (this.abortRequested()) {
                    return;
                }
                sprjlfa sprjlfa3 = this;
                sprjlfa3.spr_u00A9_.readFully(arg0, n4, this.spr_u2046_.spr_u2023_);
                sprjlfa3.spr_u00A9_.skipBytes(n);
                sprjlfa sprjlfa4 = this;
                n4 += this.spr_u2046_.spr_u00A9_ ? -sprjlfa4.spr_u2046_.spr_u2023_ : sprjlfa4.spr_u2046_.spr_u2023_;
                sprjlfa sprjlfa5 = this;
                int[] nArray = new int[1];
                nArray[0] = 0;
                sprjlfa5.processImageUpdate(sprjlfa5.spr_u2026_, 0, n3, this.spr_u201D_.width, 1, 1, 1, nArray);
                float f = 100.0f * (float)n3;
                sprjlfa5.processImageProgress(f / (float)this.spr_u201D_.height);
                n5 = ++n3;
            }
        } else {
            int n6;
            int n7;
            short[] sArray = new short[n2];
            int n8 = ((SinglePixelPackedSampleModel)this.spr_uFE3B_).getScanlineStride();
            sprjlfa sprjlfa6 = this;
            if (this.spr_u2046_.spr_u00A9_) {
                n7 = sprjlfa6.spr_u2031_.y + (this.spr_u201D_.height - 1) * this.spr_u2019_;
                int n9 = n2;
                n6 = n9;
                this.spr_u00A9_.skipBytes(n9 * (this.spr_u2046_.spr_uFE3C_ - 1 - n7) << 1);
            } else {
                sprjlfa6.spr_u00A9_.skipBytes(n2 * this.spr_u2031_.y << 1);
                n6 = n2;
            }
            n7 = n6 * (this.spr_u2019_ - 1) << 1;
            sprjlfa sprjlfa7 = this;
            int n10 = sprjlfa7.spr_u201D_.y * n8;
            if (sprjlfa7.spr_u2046_.spr_u00A9_) {
                n10 += (this.spr_u201D_.height - 1) * n8;
            }
            n10 += this.spr_u201D_.x;
            int n11 = 0;
            int n12 = this.spr_u2031_.y;
            int n13 = n11;
            while (n13 < this.spr_u201D_.height) {
                if (this.abortRequested()) {
                    return;
                }
                this.spr_u00A9_.readFully(sArray, 0, n2);
                int n14 = 0;
                int n15 = this.spr_u2031_.x;
                int n16 = n14;
                while (n16 < this.spr_u201D_.width) {
                    int n17 = n10 + n14;
                    arg0[n17] = sArray[n15];
                    n15 += this.spr_u2018_;
                    n16 = ++n14;
                }
                n10 += this.spr_u2046_.spr_u00A9_ ? -n8 : n8;
                this.spr_u00A9_.skipBytes(n7);
                sprjlfa sprjlfa8 = this;
                int[] nArray = new int[1];
                nArray[0] = 0;
                sprjlfa8.processImageUpdate(sprjlfa8.spr_u2026_, 0, n11, this.spr_u201D_.width, 1, 1, 1, nArray);
                float f = 100.0f * (float)n11;
                sprjlfa8.processImageProgress(f / (float)this.spr_u201D_.height);
                n12 += this.spr_u2019_;
                n13 = ++n11;
            }
        }
    }

   public static void spr_u2031__u201D__uFEFF__u2014_(com.spire.presentation.packages.sprjlfa arg0, java.awt.image.BufferedImage arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int[] arg8) {
      ((com.spire.presentation.packages.sprjlfa)(arg0)).processImageUpdate((java.awt.image.BufferedImage)(arg1), (int)(arg2), (int)(arg3), (int)(arg4), (int)(arg5), (int)(arg6), (int)(arg7), (int[])(arg8));
      return;
   }

   public static void spr_u2155__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprjlfa arg0, java.awt.image.BufferedImage arg1) {
      ((com.spire.presentation.packages.sprjlfa)(arg0)).processPassComplete((java.awt.image.BufferedImage)(arg1));
      return;
   }

   public static void spr_u252C__u201D__uFEFF__u2014_(com.spire.presentation.packages.sprjlfa arg0, java.lang.String arg1) {
      ((com.spire.presentation.packages.sprjlfa)(arg0)).processWarningOccurred((java.lang.String)(arg1));
      return;
   }

   public static void spr_u2556__u201D__uFEFF__u2014_(com.spire.presentation.packages.sprjlfa arg0, float arg1) {
      ((com.spire.presentation.packages.sprjlfa)(arg0)).processImageProgress((float)(arg1));
      return;
   }

   public static void spr_uFE3B__u201D__uFEFF__u2014_(com.spire.presentation.packages.sprjlfa arg0, java.awt.image.BufferedImage arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int[] arg9) {
      ((com.spire.presentation.packages.sprjlfa)(arg0)).processPassStarted((java.awt.image.BufferedImage)(arg1), (int)(arg2), (int)(arg3), (int)(arg4), (int)(arg5), (int)(arg6), (int)(arg7), (int)(arg8), (int[])(arg9));
      return;
   }

   private void spr_u2592__u201D__uFEFF__u2014_(int[] arg0) throws java.io.IOException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2122_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprivfa recoveredValue1 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprivfa)(recoveredValue1)).spr_u2023_;
         int[] recoveredValue3 = new int[recoveredValue2];
         int[] recoveredValue4 = recoveredValue3;
         java.awt.image.SampleModel recoveredValue5 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_uFE3B_;
         java.awt.image.SinglePixelPackedSampleModel recoveredValue6 = (java.awt.image.SinglePixelPackedSampleModel)(recoveredValue5);
         int recoveredValue7 = ((java.awt.image.SinglePixelPackedSampleModel)(recoveredValue6)).getScanlineStride();
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprivfa recoveredValue9 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         boolean recoveredValue10 = ((com.spire.presentation.packages.sprivfa)(recoveredValue9)).spr_u00A9_;
         if ((recoveredValue10 ? 1 : 0) == 0) {
            javax.imageio.stream.ImageInputStream recoveredValue11 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprivfa recoveredValue12 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            int recoveredValue13 = ((com.spire.presentation.packages.sprivfa)(recoveredValue12)).spr_u2023_;
            java.awt.Rectangle recoveredValue14 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
            int recoveredValue15 = ((java.awt.Rectangle)(recoveredValue14)).y;
            int recoveredValue16 = (recoveredValue13 * recoveredValue15);
            int recoveredValue17 = (recoveredValue16 << 2);
            int recoveredValue18 = ((javax.imageio.stream.ImageInputStream)(recoveredValue11)).skipBytes((int)(recoveredValue17));
            com.spire.presentation.packages.sprivfa recoveredValue19 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            int recoveredValue20 = ((com.spire.presentation.packages.sprivfa)(recoveredValue19)).spr_u2023_;
            int recoveredValue21 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
            int recoveredValue22 = (recoveredValue21 - 1);
            int recoveredValue23 = (recoveredValue20 * recoveredValue22);
            int recoveredValue24 = (recoveredValue23 << 2);
            int recoveredValue25 = recoveredValue24;
            java.awt.Rectangle recoveredValue26 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
            int recoveredValue27 = ((java.awt.Rectangle)(recoveredValue26)).y;
            int recoveredValue28 = (recoveredValue27 * recoveredValue8);
            int recoveredValue29 = recoveredValue28;
            com.spire.presentation.packages.sprivfa recoveredValue30 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            boolean recoveredValue31 = ((com.spire.presentation.packages.sprivfa)(recoveredValue30)).spr_u00A9_;
            if ((recoveredValue31 ? 1 : 0) == 0) {
               java.awt.Rectangle recoveredValue32 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
               int recoveredValue33 = ((java.awt.Rectangle)(recoveredValue32)).x;
               int recoveredValue34 = (recoveredValue29 + recoveredValue33);
               int recoveredValue35 = recoveredValue34;
               int recoveredValue36 = 0;
               java.awt.Rectangle recoveredValue37 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
               int recoveredValue38 = ((java.awt.Rectangle)(recoveredValue37)).y;
               int recoveredValue39 = recoveredValue38;
               int recoveredValue40 = (int)(recoveredValue35);
               int recoveredValue41 = (int)(recoveredValue36);
               int recoveredValue42 = (int)(recoveredValue39);
               int recoveredValue43 = (int)(recoveredValue36);
               looprecoveredValue44: while (true) {
                  java.awt.Rectangle recoveredValue45 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue46 = ((java.awt.Rectangle)(recoveredValue45)).height;
                  if (recoveredValue43 >= recoveredValue46) {
                     return;
                  } else {
                     boolean recoveredValue47 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                     if ((recoveredValue47 ? 1 : 0) == 0) {
                        javax.imageio.stream.ImageInputStream recoveredValue48 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                        com.spire.presentation.packages.sprivfa recoveredValue49 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue50 = ((com.spire.presentation.packages.sprivfa)(recoveredValue49)).spr_u2023_;
                        ((javax.imageio.stream.ImageInputStream)(recoveredValue48)).readFully((int[])(recoveredValue4), (int)(0), (int)(recoveredValue50));
                        int recoveredValue51 = 0;
                        java.awt.Rectangle recoveredValue52 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                        int recoveredValue53 = ((java.awt.Rectangle)(recoveredValue52)).x;
                        int recoveredValue54 = recoveredValue53;
                        int recoveredValue55 = (int)(recoveredValue51);
                        int recoveredValue56 = (int)(recoveredValue54);
                        int recoveredValue57 = (int)(recoveredValue51);
                        looprecoveredValue58: while (true) {
                           java.awt.Rectangle recoveredValue59 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                           int recoveredValue60 = ((java.awt.Rectangle)(recoveredValue59)).width;
                           if (recoveredValue57 >= recoveredValue60) {
                              com.spire.presentation.packages.sprivfa recoveredValue61 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                              boolean recoveredValue62 = ((com.spire.presentation.packages.sprivfa)(recoveredValue61)).spr_u00A9_;
                              if ((recoveredValue62 ? 1 : 0) == 0) {
                                 int recoveredValue63 = (recoveredValue40 + recoveredValue8);
                                 int recoveredValue64 = recoveredValue63;
                                 javax.imageio.stream.ImageInputStream recoveredValue65 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue66 = ((javax.imageio.stream.ImageInputStream)(recoveredValue65)).skipBytes((int)(recoveredValue25));
                                 java.awt.image.BufferedImage recoveredValue67 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue68 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue69 = ((java.awt.Rectangle)(recoveredValue68)).width;
                                 int[] recoveredValue70 = new int[1];
                                 recoveredValue70[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue67), (int)(0), (int)(recoveredValue41), (int)(recoveredValue69), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue70));
                                 float recoveredValue71 = (float)(recoveredValue41);
                                 float recoveredValue72 = (100.0F * recoveredValue71);
                                 java.awt.Rectangle recoveredValue73 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue74 = ((java.awt.Rectangle)(recoveredValue73)).height;
                                 int recoveredValue75 = recoveredValue41 + (1);
                                 float recoveredValue76 = (float)(recoveredValue74);
                                 float recoveredValue77 = (recoveredValue72 / recoveredValue76);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue77));
                                 int recoveredValue78 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue79 = (recoveredValue42 + recoveredValue78);
                                 int recoveredValue80 = recoveredValue79;
                                 int recoveredValue81 = (int)(recoveredValue64);
                                 int recoveredValue82 = (int)(recoveredValue75);
                                 int recoveredValue83 = (int)(recoveredValue80);
                                 int recoveredValue84 = (int)(recoveredValue75);
                                 recoveredValue40 = recoveredValue81;
                                 recoveredValue41 = recoveredValue82;
                                 recoveredValue42 = recoveredValue83;
                                 recoveredValue43 = recoveredValue84;
                                 continue looprecoveredValue44;
                              } else {
                                 int recoveredValue85 = -(recoveredValue8);
                                 int recoveredValue86 = (recoveredValue40 + recoveredValue85);
                                 int recoveredValue87 = recoveredValue86;
                                 javax.imageio.stream.ImageInputStream recoveredValue88 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue89 = ((javax.imageio.stream.ImageInputStream)(recoveredValue88)).skipBytes((int)(recoveredValue25));
                                 java.awt.image.BufferedImage recoveredValue90 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue91 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue92 = ((java.awt.Rectangle)(recoveredValue91)).width;
                                 int[] recoveredValue93 = new int[1];
                                 recoveredValue93[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue90), (int)(0), (int)(recoveredValue41), (int)(recoveredValue92), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue93));
                                 float recoveredValue94 = (float)(recoveredValue41);
                                 float recoveredValue95 = (100.0F * recoveredValue94);
                                 java.awt.Rectangle recoveredValue96 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue97 = ((java.awt.Rectangle)(recoveredValue96)).height;
                                 int recoveredValue98 = recoveredValue41 + (1);
                                 float recoveredValue99 = (float)(recoveredValue97);
                                 float recoveredValue100 = (recoveredValue95 / recoveredValue99);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue100));
                                 int recoveredValue101 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue102 = (recoveredValue42 + recoveredValue101);
                                 int recoveredValue103 = recoveredValue102;
                                 int recoveredValue104 = (int)(recoveredValue87);
                                 int recoveredValue105 = (int)(recoveredValue98);
                                 int recoveredValue106 = (int)(recoveredValue103);
                                 int recoveredValue107 = (int)(recoveredValue98);
                                 recoveredValue40 = recoveredValue104;
                                 recoveredValue41 = recoveredValue105;
                                 recoveredValue42 = recoveredValue106;
                                 recoveredValue43 = recoveredValue107;
                                 continue looprecoveredValue44;
                              }
                           } else {
                              int recoveredValue108 = (recoveredValue40 + recoveredValue55);
                              int recoveredValue109 = recoveredValue4[recoveredValue56];
                              int recoveredValue110 = recoveredValue55 + (1);
                              arg0[recoveredValue108] = recoveredValue109;
                              int recoveredValue111 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2018_;
                              int recoveredValue112 = (recoveredValue56 + recoveredValue111);
                              int recoveredValue113 = recoveredValue112;
                              int recoveredValue114 = (int)(recoveredValue110);
                              int recoveredValue115 = (int)(recoveredValue113);
                              int recoveredValue116 = (int)(recoveredValue110);
                              recoveredValue55 = recoveredValue114;
                              recoveredValue56 = recoveredValue115;
                              recoveredValue57 = recoveredValue116;
                              continue looprecoveredValue58;
                           }
                        }
                     } else {
                        return;
                     }
                  }
               }
            } else {
               java.awt.Rectangle recoveredValue117 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
               int recoveredValue118 = ((java.awt.Rectangle)(recoveredValue117)).height;
               int recoveredValue119 = (recoveredValue118 - 1);
               int recoveredValue120 = (recoveredValue119 * recoveredValue8);
               int recoveredValue121 = (recoveredValue29 + recoveredValue120);
               int recoveredValue122 = recoveredValue121;
               java.awt.Rectangle recoveredValue123 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
               int recoveredValue124 = ((java.awt.Rectangle)(recoveredValue123)).x;
               int recoveredValue125 = (recoveredValue122 + recoveredValue124);
               int recoveredValue126 = recoveredValue125;
               int recoveredValue127 = 0;
               java.awt.Rectangle recoveredValue128 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
               int recoveredValue129 = ((java.awt.Rectangle)(recoveredValue128)).y;
               int recoveredValue130 = recoveredValue129;
               int recoveredValue131 = (int)(recoveredValue126);
               int recoveredValue132 = (int)(recoveredValue127);
               int recoveredValue133 = (int)(recoveredValue130);
               int recoveredValue134 = (int)(recoveredValue127);
               looprecoveredValue135: while (true) {
                  java.awt.Rectangle recoveredValue136 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue137 = ((java.awt.Rectangle)(recoveredValue136)).height;
                  if (recoveredValue134 >= recoveredValue137) {
                     return;
                  } else {
                     boolean recoveredValue138 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                     if ((recoveredValue138 ? 1 : 0) == 0) {
                        javax.imageio.stream.ImageInputStream recoveredValue139 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                        com.spire.presentation.packages.sprivfa recoveredValue140 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue141 = ((com.spire.presentation.packages.sprivfa)(recoveredValue140)).spr_u2023_;
                        ((javax.imageio.stream.ImageInputStream)(recoveredValue139)).readFully((int[])(recoveredValue4), (int)(0), (int)(recoveredValue141));
                        int recoveredValue142 = 0;
                        java.awt.Rectangle recoveredValue143 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                        int recoveredValue144 = ((java.awt.Rectangle)(recoveredValue143)).x;
                        int recoveredValue145 = recoveredValue144;
                        int recoveredValue146 = (int)(recoveredValue142);
                        int recoveredValue147 = (int)(recoveredValue145);
                        int recoveredValue148 = (int)(recoveredValue142);
                        looprecoveredValue149: while (true) {
                           java.awt.Rectangle recoveredValue150 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                           int recoveredValue151 = ((java.awt.Rectangle)(recoveredValue150)).width;
                           if (recoveredValue148 >= recoveredValue151) {
                              com.spire.presentation.packages.sprivfa recoveredValue152 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                              boolean recoveredValue153 = ((com.spire.presentation.packages.sprivfa)(recoveredValue152)).spr_u00A9_;
                              if ((recoveredValue153 ? 1 : 0) == 0) {
                                 int recoveredValue154 = (recoveredValue131 + recoveredValue8);
                                 int recoveredValue155 = recoveredValue154;
                                 javax.imageio.stream.ImageInputStream recoveredValue156 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue157 = ((javax.imageio.stream.ImageInputStream)(recoveredValue156)).skipBytes((int)(recoveredValue25));
                                 java.awt.image.BufferedImage recoveredValue158 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue159 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue160 = ((java.awt.Rectangle)(recoveredValue159)).width;
                                 int[] recoveredValue161 = new int[1];
                                 recoveredValue161[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue158), (int)(0), (int)(recoveredValue132), (int)(recoveredValue160), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue161));
                                 float recoveredValue162 = (float)(recoveredValue132);
                                 float recoveredValue163 = (100.0F * recoveredValue162);
                                 java.awt.Rectangle recoveredValue164 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue165 = ((java.awt.Rectangle)(recoveredValue164)).height;
                                 int recoveredValue166 = recoveredValue132 + (1);
                                 float recoveredValue167 = (float)(recoveredValue165);
                                 float recoveredValue168 = (recoveredValue163 / recoveredValue167);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue168));
                                 int recoveredValue169 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue170 = (recoveredValue133 + recoveredValue169);
                                 int recoveredValue171 = recoveredValue170;
                                 int recoveredValue172 = (int)(recoveredValue155);
                                 int recoveredValue173 = (int)(recoveredValue166);
                                 int recoveredValue174 = (int)(recoveredValue171);
                                 int recoveredValue175 = (int)(recoveredValue166);
                                 recoveredValue131 = recoveredValue172;
                                 recoveredValue132 = recoveredValue173;
                                 recoveredValue133 = recoveredValue174;
                                 recoveredValue134 = recoveredValue175;
                                 continue looprecoveredValue135;
                              } else {
                                 int recoveredValue176 = -(recoveredValue8);
                                 int recoveredValue177 = (recoveredValue131 + recoveredValue176);
                                 int recoveredValue178 = recoveredValue177;
                                 javax.imageio.stream.ImageInputStream recoveredValue179 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue180 = ((javax.imageio.stream.ImageInputStream)(recoveredValue179)).skipBytes((int)(recoveredValue25));
                                 java.awt.image.BufferedImage recoveredValue181 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue182 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue183 = ((java.awt.Rectangle)(recoveredValue182)).width;
                                 int[] recoveredValue184 = new int[1];
                                 recoveredValue184[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue181), (int)(0), (int)(recoveredValue132), (int)(recoveredValue183), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue184));
                                 float recoveredValue185 = (float)(recoveredValue132);
                                 float recoveredValue186 = (100.0F * recoveredValue185);
                                 java.awt.Rectangle recoveredValue187 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue188 = ((java.awt.Rectangle)(recoveredValue187)).height;
                                 int recoveredValue189 = recoveredValue132 + (1);
                                 float recoveredValue190 = (float)(recoveredValue188);
                                 float recoveredValue191 = (recoveredValue186 / recoveredValue190);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue191));
                                 int recoveredValue192 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue193 = (recoveredValue133 + recoveredValue192);
                                 int recoveredValue194 = recoveredValue193;
                                 int recoveredValue195 = (int)(recoveredValue178);
                                 int recoveredValue196 = (int)(recoveredValue189);
                                 int recoveredValue197 = (int)(recoveredValue194);
                                 int recoveredValue198 = (int)(recoveredValue189);
                                 recoveredValue131 = recoveredValue195;
                                 recoveredValue132 = recoveredValue196;
                                 recoveredValue133 = recoveredValue197;
                                 recoveredValue134 = recoveredValue198;
                                 continue looprecoveredValue135;
                              }
                           } else {
                              int recoveredValue199 = (recoveredValue131 + recoveredValue146);
                              int recoveredValue200 = recoveredValue4[recoveredValue147];
                              int recoveredValue201 = recoveredValue146 + (1);
                              arg0[recoveredValue199] = recoveredValue200;
                              int recoveredValue202 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2018_;
                              int recoveredValue203 = (recoveredValue147 + recoveredValue202);
                              int recoveredValue204 = recoveredValue203;
                              int recoveredValue205 = (int)(recoveredValue201);
                              int recoveredValue206 = (int)(recoveredValue204);
                              int recoveredValue207 = (int)(recoveredValue201);
                              recoveredValue146 = recoveredValue205;
                              recoveredValue147 = recoveredValue206;
                              recoveredValue148 = recoveredValue207;
                              continue looprecoveredValue149;
                           }
                        }
                     } else {
                        return;
                     }
                  }
               }
            }
         } else {
            java.awt.Rectangle recoveredValue208 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
            int recoveredValue209 = ((java.awt.Rectangle)(recoveredValue208)).y;
            java.awt.Rectangle recoveredValue210 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
            int recoveredValue211 = ((java.awt.Rectangle)(recoveredValue210)).height;
            int recoveredValue212 = (recoveredValue211 - 1);
            int recoveredValue213 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
            int recoveredValue214 = (recoveredValue212 * recoveredValue213);
            int recoveredValue215 = (recoveredValue209 + recoveredValue214);
            int recoveredValue216 = recoveredValue215;
            javax.imageio.stream.ImageInputStream recoveredValue217 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprivfa recoveredValue218 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            int recoveredValue219 = ((com.spire.presentation.packages.sprivfa)(recoveredValue218)).spr_u2023_;
            com.spire.presentation.packages.sprivfa recoveredValue220 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            int recoveredValue221 = ((com.spire.presentation.packages.sprivfa)(recoveredValue220)).spr_uFE3C_;
            int recoveredValue222 = (recoveredValue221 - 1);
            int recoveredValue223 = (recoveredValue222 - recoveredValue216);
            int recoveredValue224 = (recoveredValue219 * recoveredValue223);
            int recoveredValue225 = (recoveredValue224 << 2);
            int recoveredValue226 = ((javax.imageio.stream.ImageInputStream)(recoveredValue217)).skipBytes((int)(recoveredValue225));
            com.spire.presentation.packages.sprivfa recoveredValue227 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            int recoveredValue228 = ((com.spire.presentation.packages.sprivfa)(recoveredValue227)).spr_u2023_;
            int recoveredValue229 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
            int recoveredValue230 = (recoveredValue229 - 1);
            int recoveredValue231 = (recoveredValue228 * recoveredValue230);
            int recoveredValue232 = (recoveredValue231 << 2);
            int recoveredValue233 = recoveredValue232;
            java.awt.Rectangle recoveredValue234 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
            int recoveredValue235 = ((java.awt.Rectangle)(recoveredValue234)).y;
            int recoveredValue236 = (recoveredValue235 * recoveredValue8);
            int recoveredValue237 = recoveredValue236;
            com.spire.presentation.packages.sprivfa recoveredValue238 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            boolean recoveredValue239 = ((com.spire.presentation.packages.sprivfa)(recoveredValue238)).spr_u00A9_;
            if ((recoveredValue239 ? 1 : 0) == 0) {
               java.awt.Rectangle recoveredValue240 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
               int recoveredValue241 = ((java.awt.Rectangle)(recoveredValue240)).x;
               int recoveredValue242 = (recoveredValue237 + recoveredValue241);
               int recoveredValue243 = recoveredValue242;
               int recoveredValue244 = 0;
               java.awt.Rectangle recoveredValue245 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
               int recoveredValue246 = ((java.awt.Rectangle)(recoveredValue245)).y;
               int recoveredValue247 = recoveredValue246;
               int recoveredValue248 = (int)(recoveredValue243);
               int recoveredValue249 = (int)(recoveredValue244);
               int recoveredValue250 = (int)(recoveredValue247);
               int recoveredValue251 = (int)(recoveredValue244);
               looprecoveredValue252: while (true) {
                  java.awt.Rectangle recoveredValue253 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue254 = ((java.awt.Rectangle)(recoveredValue253)).height;
                  if (recoveredValue251 >= recoveredValue254) {
                     return;
                  } else {
                     boolean recoveredValue255 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                     if ((recoveredValue255 ? 1 : 0) == 0) {
                        javax.imageio.stream.ImageInputStream recoveredValue256 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                        com.spire.presentation.packages.sprivfa recoveredValue257 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue258 = ((com.spire.presentation.packages.sprivfa)(recoveredValue257)).spr_u2023_;
                        ((javax.imageio.stream.ImageInputStream)(recoveredValue256)).readFully((int[])(recoveredValue4), (int)(0), (int)(recoveredValue258));
                        int recoveredValue259 = 0;
                        java.awt.Rectangle recoveredValue260 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                        int recoveredValue261 = ((java.awt.Rectangle)(recoveredValue260)).x;
                        int recoveredValue262 = recoveredValue261;
                        int recoveredValue263 = (int)(recoveredValue259);
                        int recoveredValue264 = (int)(recoveredValue262);
                        int recoveredValue265 = (int)(recoveredValue259);
                        looprecoveredValue266: while (true) {
                           java.awt.Rectangle recoveredValue267 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                           int recoveredValue268 = ((java.awt.Rectangle)(recoveredValue267)).width;
                           if (recoveredValue265 >= recoveredValue268) {
                              com.spire.presentation.packages.sprivfa recoveredValue269 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                              boolean recoveredValue270 = ((com.spire.presentation.packages.sprivfa)(recoveredValue269)).spr_u00A9_;
                              if ((recoveredValue270 ? 1 : 0) == 0) {
                                 int recoveredValue271 = (recoveredValue248 + recoveredValue8);
                                 int recoveredValue272 = recoveredValue271;
                                 javax.imageio.stream.ImageInputStream recoveredValue273 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue274 = ((javax.imageio.stream.ImageInputStream)(recoveredValue273)).skipBytes((int)(recoveredValue233));
                                 java.awt.image.BufferedImage recoveredValue275 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue276 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue277 = ((java.awt.Rectangle)(recoveredValue276)).width;
                                 int[] recoveredValue278 = new int[1];
                                 recoveredValue278[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue275), (int)(0), (int)(recoveredValue249), (int)(recoveredValue277), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue278));
                                 float recoveredValue279 = (float)(recoveredValue249);
                                 float recoveredValue280 = (100.0F * recoveredValue279);
                                 java.awt.Rectangle recoveredValue281 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue282 = ((java.awt.Rectangle)(recoveredValue281)).height;
                                 int recoveredValue283 = recoveredValue249 + (1);
                                 float recoveredValue284 = (float)(recoveredValue282);
                                 float recoveredValue285 = (recoveredValue280 / recoveredValue284);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue285));
                                 int recoveredValue286 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue287 = (recoveredValue250 + recoveredValue286);
                                 int recoveredValue288 = recoveredValue287;
                                 int recoveredValue289 = (int)(recoveredValue272);
                                 int recoveredValue290 = (int)(recoveredValue283);
                                 int recoveredValue291 = (int)(recoveredValue288);
                                 int recoveredValue292 = (int)(recoveredValue283);
                                 recoveredValue248 = recoveredValue289;
                                 recoveredValue249 = recoveredValue290;
                                 recoveredValue250 = recoveredValue291;
                                 recoveredValue251 = recoveredValue292;
                                 continue looprecoveredValue252;
                              } else {
                                 int recoveredValue293 = -(recoveredValue8);
                                 int recoveredValue294 = (recoveredValue248 + recoveredValue293);
                                 int recoveredValue295 = recoveredValue294;
                                 javax.imageio.stream.ImageInputStream recoveredValue296 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue297 = ((javax.imageio.stream.ImageInputStream)(recoveredValue296)).skipBytes((int)(recoveredValue233));
                                 java.awt.image.BufferedImage recoveredValue298 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue299 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue300 = ((java.awt.Rectangle)(recoveredValue299)).width;
                                 int[] recoveredValue301 = new int[1];
                                 recoveredValue301[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue298), (int)(0), (int)(recoveredValue249), (int)(recoveredValue300), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue301));
                                 float recoveredValue302 = (float)(recoveredValue249);
                                 float recoveredValue303 = (100.0F * recoveredValue302);
                                 java.awt.Rectangle recoveredValue304 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue305 = ((java.awt.Rectangle)(recoveredValue304)).height;
                                 int recoveredValue306 = recoveredValue249 + (1);
                                 float recoveredValue307 = (float)(recoveredValue305);
                                 float recoveredValue308 = (recoveredValue303 / recoveredValue307);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue308));
                                 int recoveredValue309 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue310 = (recoveredValue250 + recoveredValue309);
                                 int recoveredValue311 = recoveredValue310;
                                 int recoveredValue312 = (int)(recoveredValue295);
                                 int recoveredValue313 = (int)(recoveredValue306);
                                 int recoveredValue314 = (int)(recoveredValue311);
                                 int recoveredValue315 = (int)(recoveredValue306);
                                 recoveredValue248 = recoveredValue312;
                                 recoveredValue249 = recoveredValue313;
                                 recoveredValue250 = recoveredValue314;
                                 recoveredValue251 = recoveredValue315;
                                 continue looprecoveredValue252;
                              }
                           } else {
                              int recoveredValue316 = (recoveredValue248 + recoveredValue263);
                              int recoveredValue317 = recoveredValue4[recoveredValue264];
                              int recoveredValue318 = recoveredValue263 + (1);
                              arg0[recoveredValue316] = recoveredValue317;
                              int recoveredValue319 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2018_;
                              int recoveredValue320 = (recoveredValue264 + recoveredValue319);
                              int recoveredValue321 = recoveredValue320;
                              int recoveredValue322 = (int)(recoveredValue318);
                              int recoveredValue323 = (int)(recoveredValue321);
                              int recoveredValue324 = (int)(recoveredValue318);
                              recoveredValue263 = recoveredValue322;
                              recoveredValue264 = recoveredValue323;
                              recoveredValue265 = recoveredValue324;
                              continue looprecoveredValue266;
                           }
                        }
                     } else {
                        return;
                     }
                  }
               }
            } else {
               java.awt.Rectangle recoveredValue325 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
               int recoveredValue326 = ((java.awt.Rectangle)(recoveredValue325)).height;
               int recoveredValue327 = (recoveredValue326 - 1);
               int recoveredValue328 = (recoveredValue327 * recoveredValue8);
               int recoveredValue329 = (recoveredValue237 + recoveredValue328);
               int recoveredValue330 = recoveredValue329;
               java.awt.Rectangle recoveredValue331 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
               int recoveredValue332 = ((java.awt.Rectangle)(recoveredValue331)).x;
               int recoveredValue333 = (recoveredValue330 + recoveredValue332);
               int recoveredValue334 = recoveredValue333;
               int recoveredValue335 = 0;
               java.awt.Rectangle recoveredValue336 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
               int recoveredValue337 = ((java.awt.Rectangle)(recoveredValue336)).y;
               int recoveredValue338 = recoveredValue337;
               int recoveredValue339 = (int)(recoveredValue334);
               int recoveredValue340 = (int)(recoveredValue335);
               int recoveredValue341 = (int)(recoveredValue338);
               int recoveredValue342 = (int)(recoveredValue335);
               looprecoveredValue343: while (true) {
                  java.awt.Rectangle recoveredValue344 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue345 = ((java.awt.Rectangle)(recoveredValue344)).height;
                  if (recoveredValue342 >= recoveredValue345) {
                     return;
                  } else {
                     boolean recoveredValue346 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                     if ((recoveredValue346 ? 1 : 0) == 0) {
                        javax.imageio.stream.ImageInputStream recoveredValue347 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                        com.spire.presentation.packages.sprivfa recoveredValue348 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue349 = ((com.spire.presentation.packages.sprivfa)(recoveredValue348)).spr_u2023_;
                        ((javax.imageio.stream.ImageInputStream)(recoveredValue347)).readFully((int[])(recoveredValue4), (int)(0), (int)(recoveredValue349));
                        int recoveredValue350 = 0;
                        java.awt.Rectangle recoveredValue351 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                        int recoveredValue352 = ((java.awt.Rectangle)(recoveredValue351)).x;
                        int recoveredValue353 = recoveredValue352;
                        int recoveredValue354 = (int)(recoveredValue350);
                        int recoveredValue355 = (int)(recoveredValue353);
                        int recoveredValue356 = (int)(recoveredValue350);
                        looprecoveredValue357: while (true) {
                           java.awt.Rectangle recoveredValue358 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                           int recoveredValue359 = ((java.awt.Rectangle)(recoveredValue358)).width;
                           if (recoveredValue356 >= recoveredValue359) {
                              com.spire.presentation.packages.sprivfa recoveredValue360 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                              boolean recoveredValue361 = ((com.spire.presentation.packages.sprivfa)(recoveredValue360)).spr_u00A9_;
                              if ((recoveredValue361 ? 1 : 0) == 0) {
                                 int recoveredValue362 = (recoveredValue339 + recoveredValue8);
                                 int recoveredValue363 = recoveredValue362;
                                 javax.imageio.stream.ImageInputStream recoveredValue364 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue365 = ((javax.imageio.stream.ImageInputStream)(recoveredValue364)).skipBytes((int)(recoveredValue233));
                                 java.awt.image.BufferedImage recoveredValue366 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue367 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue368 = ((java.awt.Rectangle)(recoveredValue367)).width;
                                 int[] recoveredValue369 = new int[1];
                                 recoveredValue369[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue366), (int)(0), (int)(recoveredValue340), (int)(recoveredValue368), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue369));
                                 float recoveredValue370 = (float)(recoveredValue340);
                                 float recoveredValue371 = (100.0F * recoveredValue370);
                                 java.awt.Rectangle recoveredValue372 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue373 = ((java.awt.Rectangle)(recoveredValue372)).height;
                                 int recoveredValue374 = recoveredValue340 + (1);
                                 float recoveredValue375 = (float)(recoveredValue373);
                                 float recoveredValue376 = (recoveredValue371 / recoveredValue375);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue376));
                                 int recoveredValue377 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue378 = (recoveredValue341 + recoveredValue377);
                                 int recoveredValue379 = recoveredValue378;
                                 int recoveredValue380 = (int)(recoveredValue363);
                                 int recoveredValue381 = (int)(recoveredValue374);
                                 int recoveredValue382 = (int)(recoveredValue379);
                                 int recoveredValue383 = (int)(recoveredValue374);
                                 recoveredValue339 = recoveredValue380;
                                 recoveredValue340 = recoveredValue381;
                                 recoveredValue341 = recoveredValue382;
                                 recoveredValue342 = recoveredValue383;
                                 continue looprecoveredValue343;
                              } else {
                                 int recoveredValue384 = -(recoveredValue8);
                                 int recoveredValue385 = (recoveredValue339 + recoveredValue384);
                                 int recoveredValue386 = recoveredValue385;
                                 javax.imageio.stream.ImageInputStream recoveredValue387 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                                 int recoveredValue388 = ((javax.imageio.stream.ImageInputStream)(recoveredValue387)).skipBytes((int)(recoveredValue233));
                                 java.awt.image.BufferedImage recoveredValue389 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                 java.awt.Rectangle recoveredValue390 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue391 = ((java.awt.Rectangle)(recoveredValue390)).width;
                                 int[] recoveredValue392 = new int[1];
                                 recoveredValue392[0] = 0;
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue389), (int)(0), (int)(recoveredValue340), (int)(recoveredValue391), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue392));
                                 float recoveredValue393 = (float)(recoveredValue340);
                                 float recoveredValue394 = (100.0F * recoveredValue393);
                                 java.awt.Rectangle recoveredValue395 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                 int recoveredValue396 = ((java.awt.Rectangle)(recoveredValue395)).height;
                                 int recoveredValue397 = recoveredValue340 + (1);
                                 float recoveredValue398 = (float)(recoveredValue396);
                                 float recoveredValue399 = (recoveredValue394 / recoveredValue398);
                                 ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue399));
                                 int recoveredValue400 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue401 = (recoveredValue341 + recoveredValue400);
                                 int recoveredValue402 = recoveredValue401;
                                 int recoveredValue403 = (int)(recoveredValue386);
                                 int recoveredValue404 = (int)(recoveredValue397);
                                 int recoveredValue405 = (int)(recoveredValue402);
                                 int recoveredValue406 = (int)(recoveredValue397);
                                 recoveredValue339 = recoveredValue403;
                                 recoveredValue340 = recoveredValue404;
                                 recoveredValue341 = recoveredValue405;
                                 recoveredValue342 = recoveredValue406;
                                 continue looprecoveredValue343;
                              }
                           } else {
                              int recoveredValue407 = (recoveredValue339 + recoveredValue354);
                              int recoveredValue408 = recoveredValue4[recoveredValue355];
                              int recoveredValue409 = recoveredValue354 + (1);
                              arg0[recoveredValue407] = recoveredValue408;
                              int recoveredValue410 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2018_;
                              int recoveredValue411 = (recoveredValue355 + recoveredValue410);
                              int recoveredValue412 = recoveredValue411;
                              int recoveredValue413 = (int)(recoveredValue409);
                              int recoveredValue414 = (int)(recoveredValue412);
                              int recoveredValue415 = (int)(recoveredValue409);
                              recoveredValue354 = recoveredValue413;
                              recoveredValue355 = recoveredValue414;
                              recoveredValue356 = recoveredValue415;
                              continue looprecoveredValue357;
                           }
                        }
                     } else {
                        return;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprivfa recoveredValue416 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         boolean recoveredValue417 = ((com.spire.presentation.packages.sprivfa)(recoveredValue416)).spr_u00A9_;
         if ((recoveredValue417 ? 1 : 0) == 0) {
            int recoveredValue418 = 0;
            int recoveredValue419 = 0;
            int recoveredValue420 = (int)(recoveredValue418);
            int recoveredValue421 = (int)(recoveredValue419);
            int recoveredValue422 = (int)(0);
            looprecoveredValue423: while (true) {
               com.spire.presentation.packages.sprivfa recoveredValue424 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
               int recoveredValue425 = ((com.spire.presentation.packages.sprivfa)(recoveredValue424)).spr_uFE3C_;
               if (recoveredValue422 >= recoveredValue425) {
                  return;
               } else {
                  boolean recoveredValue426 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                  if ((recoveredValue426 ? 1 : 0) == 0) {
                     javax.imageio.stream.ImageInputStream recoveredValue427 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprivfa recoveredValue428 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                     int recoveredValue429 = ((com.spire.presentation.packages.sprivfa)(recoveredValue428)).spr_u2023_;
                     ((javax.imageio.stream.ImageInputStream)(recoveredValue427)).readFully((int[])(arg0), (int)(recoveredValue420), (int)(recoveredValue429));
                     com.spire.presentation.packages.sprivfa recoveredValue430 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                     boolean recoveredValue431 = ((com.spire.presentation.packages.sprivfa)(recoveredValue430)).spr_u00A9_;
                     if ((recoveredValue431 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprivfa recoveredValue432 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue433 = ((com.spire.presentation.packages.sprivfa)(recoveredValue432)).spr_u2023_;
                        int recoveredValue434 = (recoveredValue420 + recoveredValue433);
                        int recoveredValue435 = recoveredValue434;
                        java.awt.image.BufferedImage recoveredValue436 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                        java.awt.Rectangle recoveredValue437 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue438 = ((java.awt.Rectangle)(recoveredValue437)).width;
                        int[] recoveredValue439 = new int[1];
                        recoveredValue439[0] = 0;
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue436), (int)(0), (int)(recoveredValue421), (int)(recoveredValue438), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue439));
                        float recoveredValue440 = (float)(recoveredValue421);
                        float recoveredValue441 = (100.0F * recoveredValue440);
                        java.awt.Rectangle recoveredValue442 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue443 = ((java.awt.Rectangle)(recoveredValue442)).height;
                        int recoveredValue444 = recoveredValue421 + (1);
                        float recoveredValue445 = (float)(recoveredValue443);
                        float recoveredValue446 = (recoveredValue441 / recoveredValue445);
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue446));
                        int recoveredValue447 = (int)(recoveredValue435);
                        int recoveredValue448 = (int)(recoveredValue444);
                        int recoveredValue449 = (int)(recoveredValue444);
                        recoveredValue420 = recoveredValue447;
                        recoveredValue421 = recoveredValue448;
                        recoveredValue422 = recoveredValue449;
                        continue looprecoveredValue423;
                     } else {
                        com.spire.presentation.packages.sprivfa recoveredValue450 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue451 = ((com.spire.presentation.packages.sprivfa)(recoveredValue450)).spr_u2023_;
                        int recoveredValue452 = -(recoveredValue451);
                        int recoveredValue453 = (recoveredValue420 + recoveredValue452);
                        int recoveredValue454 = recoveredValue453;
                        java.awt.image.BufferedImage recoveredValue455 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                        java.awt.Rectangle recoveredValue456 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue457 = ((java.awt.Rectangle)(recoveredValue456)).width;
                        int[] recoveredValue458 = new int[1];
                        recoveredValue458[0] = 0;
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue455), (int)(0), (int)(recoveredValue421), (int)(recoveredValue457), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue458));
                        float recoveredValue459 = (float)(recoveredValue421);
                        float recoveredValue460 = (100.0F * recoveredValue459);
                        java.awt.Rectangle recoveredValue461 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue462 = ((java.awt.Rectangle)(recoveredValue461)).height;
                        int recoveredValue463 = recoveredValue421 + (1);
                        float recoveredValue464 = (float)(recoveredValue462);
                        float recoveredValue465 = (recoveredValue460 / recoveredValue464);
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue465));
                        int recoveredValue466 = (int)(recoveredValue454);
                        int recoveredValue467 = (int)(recoveredValue463);
                        int recoveredValue468 = (int)(recoveredValue463);
                        recoveredValue420 = recoveredValue466;
                        recoveredValue421 = recoveredValue467;
                        recoveredValue422 = recoveredValue468;
                        continue looprecoveredValue423;
                     }
                  } else {
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprivfa recoveredValue469 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            int recoveredValue470 = ((com.spire.presentation.packages.sprivfa)(recoveredValue469)).spr_uFE3C_;
            int recoveredValue471 = (recoveredValue470 - 1);
            com.spire.presentation.packages.sprivfa recoveredValue472 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
            int recoveredValue473 = ((com.spire.presentation.packages.sprivfa)(recoveredValue472)).spr_u2023_;
            int recoveredValue474 = (recoveredValue471 * recoveredValue473);
            int recoveredValue475 = recoveredValue474;
            int recoveredValue476 = 0;
            int recoveredValue477 = (int)(recoveredValue475);
            int recoveredValue478 = (int)(recoveredValue476);
            int recoveredValue479 = (int)(0);
            looprecoveredValue480: while (true) {
               com.spire.presentation.packages.sprivfa recoveredValue481 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
               int recoveredValue482 = ((com.spire.presentation.packages.sprivfa)(recoveredValue481)).spr_uFE3C_;
               if (recoveredValue479 >= recoveredValue482) {
                  return;
               } else {
                  boolean recoveredValue483 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                  if ((recoveredValue483 ? 1 : 0) == 0) {
                     javax.imageio.stream.ImageInputStream recoveredValue484 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprivfa recoveredValue485 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                     int recoveredValue486 = ((com.spire.presentation.packages.sprivfa)(recoveredValue485)).spr_u2023_;
                     ((javax.imageio.stream.ImageInputStream)(recoveredValue484)).readFully((int[])(arg0), (int)(recoveredValue477), (int)(recoveredValue486));
                     com.spire.presentation.packages.sprivfa recoveredValue487 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                     boolean recoveredValue488 = ((com.spire.presentation.packages.sprivfa)(recoveredValue487)).spr_u00A9_;
                     if ((recoveredValue488 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprivfa recoveredValue489 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue490 = ((com.spire.presentation.packages.sprivfa)(recoveredValue489)).spr_u2023_;
                        int recoveredValue491 = (recoveredValue477 + recoveredValue490);
                        int recoveredValue492 = recoveredValue491;
                        java.awt.image.BufferedImage recoveredValue493 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                        java.awt.Rectangle recoveredValue494 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue495 = ((java.awt.Rectangle)(recoveredValue494)).width;
                        int[] recoveredValue496 = new int[1];
                        recoveredValue496[0] = 0;
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue493), (int)(0), (int)(recoveredValue478), (int)(recoveredValue495), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue496));
                        float recoveredValue497 = (float)(recoveredValue478);
                        float recoveredValue498 = (100.0F * recoveredValue497);
                        java.awt.Rectangle recoveredValue499 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue500 = ((java.awt.Rectangle)(recoveredValue499)).height;
                        int recoveredValue501 = recoveredValue478 + (1);
                        float recoveredValue502 = (float)(recoveredValue500);
                        float recoveredValue503 = (recoveredValue498 / recoveredValue502);
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue503));
                        int recoveredValue504 = (int)(recoveredValue492);
                        int recoveredValue505 = (int)(recoveredValue501);
                        int recoveredValue506 = (int)(recoveredValue501);
                        recoveredValue477 = recoveredValue504;
                        recoveredValue478 = recoveredValue505;
                        recoveredValue479 = recoveredValue506;
                        continue looprecoveredValue480;
                     } else {
                        com.spire.presentation.packages.sprivfa recoveredValue507 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                        int recoveredValue508 = ((com.spire.presentation.packages.sprivfa)(recoveredValue507)).spr_u2023_;
                        int recoveredValue509 = -(recoveredValue508);
                        int recoveredValue510 = (recoveredValue477 + recoveredValue509);
                        int recoveredValue511 = recoveredValue510;
                        java.awt.image.BufferedImage recoveredValue512 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                        java.awt.Rectangle recoveredValue513 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue514 = ((java.awt.Rectangle)(recoveredValue513)).width;
                        int[] recoveredValue515 = new int[1];
                        recoveredValue515[0] = 0;
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue512), (int)(0), (int)(recoveredValue478), (int)(recoveredValue514), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue515));
                        float recoveredValue516 = (float)(recoveredValue478);
                        float recoveredValue517 = (100.0F * recoveredValue516);
                        java.awt.Rectangle recoveredValue518 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                        int recoveredValue519 = ((java.awt.Rectangle)(recoveredValue518)).height;
                        int recoveredValue520 = recoveredValue478 + (1);
                        float recoveredValue521 = (float)(recoveredValue519);
                        float recoveredValue522 = (recoveredValue517 / recoveredValue521);
                        ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue522));
                        int recoveredValue523 = (int)(recoveredValue511);
                        int recoveredValue524 = (int)(recoveredValue520);
                        int recoveredValue525 = (int)(recoveredValue520);
                        recoveredValue477 = recoveredValue523;
                        recoveredValue478 = recoveredValue524;
                        recoveredValue479 = recoveredValue525;
                        continue looprecoveredValue480;
                     }
                  } else {
                     return;
                  }
               }
            }
         }
      }
   }

   private java.awt.image.BufferedImage spr_u251D__u201D__uFEFF__u2014_(int arg0, java.awt.image.BufferedImage arg1, javax.imageio.ImageReadParam arg2) throws java.io.IOException {
      switch (arg0) {
         case 4: {
         java.lang.String recoveredValue0 = "nrae";
         java.lang.String recoveredValue1 = (java.lang.String)(recoveredValue0);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               java.lang.String recoveredValue4 = com.spire.presentation.packages.sprdih.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
               java.lang.String recoveredValue5 = recoveredValue4;
               java.util.Iterator recoveredValue6 = javax.imageio.ImageIO.getImageReadersByFormatName((java.lang.String)(recoveredValue4));
               java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue6)).next();
               javax.imageio.ImageReader recoveredValue8 = (javax.imageio.ImageReader)((java.lang.Object)(recoveredValue7));
               javax.imageio.ImageReader recoveredValue9 = recoveredValue8;
               if (!(recoveredValue8 != null)) {
                  java.lang.RuntimeException recoveredValue18 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnuia.spr_u2156__u201C_((java.lang.String)(("erVsRe\u0017~D7Yb[{\u0017"))))))))).append((java.lang.String)(recoveredValue5))))).toString())));
                  throw recoveredValue18;
               }
               com.spire.presentation.packages.sprivfa recoveredValue19 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
               long recoveredValue20 = ((com.spire.presentation.packages.sprivfa)(recoveredValue19)).spr_uFE34_;
               int recoveredValue21 = (int)(recoveredValue20);
               byte[] recoveredValue22 = new byte[recoveredValue21];
               byte[] recoveredValue23 = recoveredValue22;
               javax.imageio.stream.ImageInputStream recoveredValue24 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
               int recoveredValue25 = ((javax.imageio.stream.ImageInputStream)(recoveredValue24)).read((byte[])(recoveredValue23));
               java.io.ByteArrayInputStream recoveredValue27 = new java.io.ByteArrayInputStream((byte[])(recoveredValue23));
               javax.imageio.stream.ImageInputStream recoveredValue28 = javax.imageio.ImageIO.createImageInputStream((java.lang.Object)(recoveredValue27));
               ((javax.imageio.ImageReader)(recoveredValue9)).setInput((java.lang.Object)(recoveredValue28));
               if (arg1 != null) {
                  com.spire.presentation.packages.sprfqfa recoveredValue30 = new com.spire.presentation.packages.sprfqfa((com.spire.presentation.packages.sprjlfa)(this));
                  ((javax.imageio.ImageReader)(recoveredValue9)).addIIOReadProgressListener((javax.imageio.event.IIOReadProgressListener)(recoveredValue30));
                  com.spire.presentation.packages.sprctfa recoveredValue32 = new com.spire.presentation.packages.sprctfa((com.spire.presentation.packages.sprjlfa)(this));
                  ((javax.imageio.ImageReader)(recoveredValue9)).addIIOReadUpdateListener((javax.imageio.event.IIOReadUpdateListener)(recoveredValue32));
                  com.spire.presentation.packages.sprokfa recoveredValue34 = new com.spire.presentation.packages.sprokfa((com.spire.presentation.packages.sprjlfa)(this));
                  ((javax.imageio.ImageReader)(recoveredValue9)).addIIOReadWarningListener((javax.imageio.event.IIOReadWarningListener)(recoveredValue34));
                  javax.imageio.ImageReadParam recoveredValue35 = ((javax.imageio.ImageReader)(recoveredValue9)).getDefaultReadParam();
                  javax.imageio.ImageReadParam recoveredValue36 = recoveredValue35;
                  ((javax.imageio.ImageReadParam)(recoveredValue36)).setDestination((java.awt.image.BufferedImage)(arg1));
                  int[] recoveredValue37 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationBands();
                  ((javax.imageio.ImageReadParam)(recoveredValue36)).setDestinationBands((int[])(recoveredValue37));
                  java.awt.Point recoveredValue38 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationOffset();
                  ((javax.imageio.ImageReadParam)(recoveredValue36)).setDestinationOffset((java.awt.Point)(recoveredValue38));
                  int[] recoveredValue39 = ((javax.imageio.ImageReadParam)(arg2)).getSourceBands();
                  ((javax.imageio.ImageReadParam)(recoveredValue36)).setSourceBands((int[])(recoveredValue39));
                  java.awt.Rectangle recoveredValue40 = ((javax.imageio.ImageReadParam)(arg2)).getSourceRegion();
                  ((javax.imageio.ImageReadParam)(recoveredValue36)).setSourceRegion((java.awt.Rectangle)(recoveredValue40));
                  int recoveredValue41 = ((javax.imageio.ImageReadParam)(arg2)).getSourceXSubsampling();
                  int recoveredValue42 = ((javax.imageio.ImageReadParam)(arg2)).getSourceYSubsampling();
                  int recoveredValue43 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingXOffset();
                  int recoveredValue44 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingYOffset();
                  ((javax.imageio.ImageReadParam)(recoveredValue36)).setSourceSubsampling((int)(recoveredValue41), (int)(recoveredValue42), (int)(recoveredValue43), (int)(recoveredValue44));
                  java.awt.image.BufferedImage recoveredValue45 = ((javax.imageio.ImageReader)(recoveredValue9)).read((int)(0), (javax.imageio.ImageReadParam)(recoveredValue36));
                  return (java.awt.image.BufferedImage)(arg1);
               } else {
                  java.util.Iterator recoveredValue46 = ((javax.imageio.ImageReader)(recoveredValue9)).getImageTypes((int)(0));
                  java.lang.Object recoveredValue47 = ((java.util.Iterator)(recoveredValue46)).next();
                  javax.imageio.ImageTypeSpecifier recoveredValue48 = (javax.imageio.ImageTypeSpecifier)((java.lang.Object)(recoveredValue47));
                  javax.imageio.ImageTypeSpecifier recoveredValue49 = recoveredValue48;
                  java.awt.Rectangle recoveredValue50 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue51 = ((java.awt.Rectangle)(recoveredValue50)).x;
                  java.awt.Rectangle recoveredValue52 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue53 = ((java.awt.Rectangle)(recoveredValue52)).width;
                  int recoveredValue54 = (recoveredValue51 + recoveredValue53);
                  java.awt.Rectangle recoveredValue55 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue56 = ((java.awt.Rectangle)(recoveredValue55)).y;
                  java.awt.Rectangle recoveredValue57 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                  int recoveredValue58 = ((java.awt.Rectangle)(recoveredValue57)).height;
                  int recoveredValue59 = (recoveredValue56 + recoveredValue58);
                  java.awt.image.BufferedImage recoveredValue60 = ((javax.imageio.ImageTypeSpecifier)(recoveredValue48)).createBufferedImage((int)(recoveredValue54), (int)(recoveredValue59));
                  java.awt.image.BufferedImage recoveredValue61 = recoveredValue60;
                  com.spire.presentation.packages.sprfqfa recoveredValue63 = new com.spire.presentation.packages.sprfqfa((com.spire.presentation.packages.sprjlfa)(this));
                  ((javax.imageio.ImageReader)(recoveredValue9)).addIIOReadProgressListener((javax.imageio.event.IIOReadProgressListener)(recoveredValue63));
                  com.spire.presentation.packages.sprctfa recoveredValue65 = new com.spire.presentation.packages.sprctfa((com.spire.presentation.packages.sprjlfa)(this));
                  ((javax.imageio.ImageReader)(recoveredValue9)).addIIOReadUpdateListener((javax.imageio.event.IIOReadUpdateListener)(recoveredValue65));
                  com.spire.presentation.packages.sprokfa recoveredValue67 = new com.spire.presentation.packages.sprokfa((com.spire.presentation.packages.sprjlfa)(this));
                  ((javax.imageio.ImageReader)(recoveredValue9)).addIIOReadWarningListener((javax.imageio.event.IIOReadWarningListener)(recoveredValue67));
                  javax.imageio.ImageReadParam recoveredValue68 = ((javax.imageio.ImageReader)(recoveredValue9)).getDefaultReadParam();
                  javax.imageio.ImageReadParam recoveredValue69 = recoveredValue68;
                  ((javax.imageio.ImageReadParam)(recoveredValue69)).setDestination((java.awt.image.BufferedImage)(recoveredValue61));
                  int[] recoveredValue70 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationBands();
                  ((javax.imageio.ImageReadParam)(recoveredValue69)).setDestinationBands((int[])(recoveredValue70));
                  java.awt.Point recoveredValue71 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationOffset();
                  ((javax.imageio.ImageReadParam)(recoveredValue69)).setDestinationOffset((java.awt.Point)(recoveredValue71));
                  int[] recoveredValue72 = ((javax.imageio.ImageReadParam)(arg2)).getSourceBands();
                  ((javax.imageio.ImageReadParam)(recoveredValue69)).setSourceBands((int[])(recoveredValue72));
                  java.awt.Rectangle recoveredValue73 = ((javax.imageio.ImageReadParam)(arg2)).getSourceRegion();
                  ((javax.imageio.ImageReadParam)(recoveredValue69)).setSourceRegion((java.awt.Rectangle)(recoveredValue73));
                  int recoveredValue74 = ((javax.imageio.ImageReadParam)(arg2)).getSourceXSubsampling();
                  int recoveredValue75 = ((javax.imageio.ImageReadParam)(arg2)).getSourceYSubsampling();
                  int recoveredValue76 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingXOffset();
                  int recoveredValue77 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingYOffset();
                  ((javax.imageio.ImageReadParam)(recoveredValue69)).setSourceSubsampling((int)(recoveredValue74), (int)(recoveredValue75), (int)(recoveredValue76), (int)(recoveredValue77));
                  java.awt.image.BufferedImage recoveredValue78 = ((javax.imageio.ImageReader)(recoveredValue9)).read((int)(0), (javax.imageio.ImageReadParam)(recoveredValue69));
                  return (java.awt.image.BufferedImage)(recoveredValue61);
               }
            }
         }
         }
         case 5: {
         java.lang.String recoveredValue79 = "gYp";
         java.lang.String recoveredValue80 = com.spire.presentation.packages.sprnuia.spr_u2156__u201C_((java.lang.String)(recoveredValue79));
         java.lang.String recoveredValue81 = recoveredValue80;
         java.util.Iterator recoveredValue82 = javax.imageio.ImageIO.getImageReadersByFormatName((java.lang.String)(recoveredValue80));
         java.lang.Object recoveredValue83 = ((java.util.Iterator)(recoveredValue82)).next();
         javax.imageio.ImageReader recoveredValue84 = (javax.imageio.ImageReader)((java.lang.Object)(recoveredValue83));
         javax.imageio.ImageReader recoveredValue85 = recoveredValue84;
         if (!(recoveredValue84 != null)) {
            java.lang.RuntimeException recoveredValue94 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnuia.spr_u2156__u201C_((java.lang.String)(("erVsRe\u0017~D7Yb[{\u0017"))))))))).append((java.lang.String)(recoveredValue81))))).toString())));
            throw recoveredValue94;
         }
         com.spire.presentation.packages.sprivfa recoveredValue95 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         long recoveredValue96 = ((com.spire.presentation.packages.sprivfa)(recoveredValue95)).spr_uFE34_;
         int recoveredValue97 = (int)(recoveredValue96);
         byte[] recoveredValue98 = new byte[recoveredValue97];
         byte[] recoveredValue99 = recoveredValue98;
         javax.imageio.stream.ImageInputStream recoveredValue100 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u00A9_;
         int recoveredValue101 = ((javax.imageio.stream.ImageInputStream)(recoveredValue100)).read((byte[])(recoveredValue99));
         java.io.ByteArrayInputStream recoveredValue103 = new java.io.ByteArrayInputStream((byte[])(recoveredValue99));
         javax.imageio.stream.ImageInputStream recoveredValue104 = javax.imageio.ImageIO.createImageInputStream((java.lang.Object)(recoveredValue103));
         ((javax.imageio.ImageReader)(recoveredValue85)).setInput((java.lang.Object)(recoveredValue104));
         if (arg1 != null) {
            com.spire.presentation.packages.sprfqfa recoveredValue106 = new com.spire.presentation.packages.sprfqfa((com.spire.presentation.packages.sprjlfa)(this));
            ((javax.imageio.ImageReader)(recoveredValue85)).addIIOReadProgressListener((javax.imageio.event.IIOReadProgressListener)(recoveredValue106));
            com.spire.presentation.packages.sprctfa recoveredValue108 = new com.spire.presentation.packages.sprctfa((com.spire.presentation.packages.sprjlfa)(this));
            ((javax.imageio.ImageReader)(recoveredValue85)).addIIOReadUpdateListener((javax.imageio.event.IIOReadUpdateListener)(recoveredValue108));
            com.spire.presentation.packages.sprokfa recoveredValue110 = new com.spire.presentation.packages.sprokfa((com.spire.presentation.packages.sprjlfa)(this));
            ((javax.imageio.ImageReader)(recoveredValue85)).addIIOReadWarningListener((javax.imageio.event.IIOReadWarningListener)(recoveredValue110));
            javax.imageio.ImageReadParam recoveredValue111 = ((javax.imageio.ImageReader)(recoveredValue85)).getDefaultReadParam();
            javax.imageio.ImageReadParam recoveredValue112 = recoveredValue111;
            ((javax.imageio.ImageReadParam)(recoveredValue112)).setDestination((java.awt.image.BufferedImage)(arg1));
            int[] recoveredValue113 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationBands();
            ((javax.imageio.ImageReadParam)(recoveredValue112)).setDestinationBands((int[])(recoveredValue113));
            java.awt.Point recoveredValue114 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationOffset();
            ((javax.imageio.ImageReadParam)(recoveredValue112)).setDestinationOffset((java.awt.Point)(recoveredValue114));
            int[] recoveredValue115 = ((javax.imageio.ImageReadParam)(arg2)).getSourceBands();
            ((javax.imageio.ImageReadParam)(recoveredValue112)).setSourceBands((int[])(recoveredValue115));
            java.awt.Rectangle recoveredValue116 = ((javax.imageio.ImageReadParam)(arg2)).getSourceRegion();
            ((javax.imageio.ImageReadParam)(recoveredValue112)).setSourceRegion((java.awt.Rectangle)(recoveredValue116));
            int recoveredValue117 = ((javax.imageio.ImageReadParam)(arg2)).getSourceXSubsampling();
            int recoveredValue118 = ((javax.imageio.ImageReadParam)(arg2)).getSourceYSubsampling();
            int recoveredValue119 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingXOffset();
            int recoveredValue120 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingYOffset();
            ((javax.imageio.ImageReadParam)(recoveredValue112)).setSourceSubsampling((int)(recoveredValue117), (int)(recoveredValue118), (int)(recoveredValue119), (int)(recoveredValue120));
            java.awt.image.BufferedImage recoveredValue121 = ((javax.imageio.ImageReader)(recoveredValue85)).read((int)(0), (javax.imageio.ImageReadParam)(recoveredValue112));
            return (java.awt.image.BufferedImage)(arg1);
         } else {
            java.util.Iterator recoveredValue122 = ((javax.imageio.ImageReader)(recoveredValue85)).getImageTypes((int)(0));
            java.lang.Object recoveredValue123 = ((java.util.Iterator)(recoveredValue122)).next();
            javax.imageio.ImageTypeSpecifier recoveredValue124 = (javax.imageio.ImageTypeSpecifier)((java.lang.Object)(recoveredValue123));
            javax.imageio.ImageTypeSpecifier recoveredValue125 = recoveredValue124;
            java.awt.Rectangle recoveredValue126 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
            int recoveredValue127 = ((java.awt.Rectangle)(recoveredValue126)).x;
            java.awt.Rectangle recoveredValue128 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
            int recoveredValue129 = ((java.awt.Rectangle)(recoveredValue128)).width;
            int recoveredValue130 = (recoveredValue127 + recoveredValue129);
            java.awt.Rectangle recoveredValue131 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
            int recoveredValue132 = ((java.awt.Rectangle)(recoveredValue131)).y;
            java.awt.Rectangle recoveredValue133 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
            int recoveredValue134 = ((java.awt.Rectangle)(recoveredValue133)).height;
            int recoveredValue135 = (recoveredValue132 + recoveredValue134);
            java.awt.image.BufferedImage recoveredValue136 = ((javax.imageio.ImageTypeSpecifier)(recoveredValue124)).createBufferedImage((int)(recoveredValue130), (int)(recoveredValue135));
            java.awt.image.BufferedImage recoveredValue137 = recoveredValue136;
            com.spire.presentation.packages.sprfqfa recoveredValue139 = new com.spire.presentation.packages.sprfqfa((com.spire.presentation.packages.sprjlfa)(this));
            ((javax.imageio.ImageReader)(recoveredValue85)).addIIOReadProgressListener((javax.imageio.event.IIOReadProgressListener)(recoveredValue139));
            com.spire.presentation.packages.sprctfa recoveredValue141 = new com.spire.presentation.packages.sprctfa((com.spire.presentation.packages.sprjlfa)(this));
            ((javax.imageio.ImageReader)(recoveredValue85)).addIIOReadUpdateListener((javax.imageio.event.IIOReadUpdateListener)(recoveredValue141));
            com.spire.presentation.packages.sprokfa recoveredValue143 = new com.spire.presentation.packages.sprokfa((com.spire.presentation.packages.sprjlfa)(this));
            ((javax.imageio.ImageReader)(recoveredValue85)).addIIOReadWarningListener((javax.imageio.event.IIOReadWarningListener)(recoveredValue143));
            javax.imageio.ImageReadParam recoveredValue144 = ((javax.imageio.ImageReader)(recoveredValue85)).getDefaultReadParam();
            javax.imageio.ImageReadParam recoveredValue145 = recoveredValue144;
            ((javax.imageio.ImageReadParam)(recoveredValue145)).setDestination((java.awt.image.BufferedImage)(recoveredValue137));
            int[] recoveredValue146 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationBands();
            ((javax.imageio.ImageReadParam)(recoveredValue145)).setDestinationBands((int[])(recoveredValue146));
            java.awt.Point recoveredValue147 = ((javax.imageio.ImageReadParam)(arg2)).getDestinationOffset();
            ((javax.imageio.ImageReadParam)(recoveredValue145)).setDestinationOffset((java.awt.Point)(recoveredValue147));
            int[] recoveredValue148 = ((javax.imageio.ImageReadParam)(arg2)).getSourceBands();
            ((javax.imageio.ImageReadParam)(recoveredValue145)).setSourceBands((int[])(recoveredValue148));
            java.awt.Rectangle recoveredValue149 = ((javax.imageio.ImageReadParam)(arg2)).getSourceRegion();
            ((javax.imageio.ImageReadParam)(recoveredValue145)).setSourceRegion((java.awt.Rectangle)(recoveredValue149));
            int recoveredValue150 = ((javax.imageio.ImageReadParam)(arg2)).getSourceXSubsampling();
            int recoveredValue151 = ((javax.imageio.ImageReadParam)(arg2)).getSourceYSubsampling();
            int recoveredValue152 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingXOffset();
            int recoveredValue153 = ((javax.imageio.ImageReadParam)(arg2)).getSubsamplingYOffset();
            ((javax.imageio.ImageReadParam)(recoveredValue145)).setSourceSubsampling((int)(recoveredValue150), (int)(recoveredValue151), (int)(recoveredValue152), (int)(recoveredValue153));
            java.awt.image.BufferedImage recoveredValue154 = ((javax.imageio.ImageReader)(recoveredValue85)).read((int)(0), (javax.imageio.ImageReadParam)(recoveredValue145));
            return (java.awt.image.BufferedImage)(recoveredValue137);
         }
         }
         default: {
         java.io.IOException recoveredValue163 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdih.spr_u2156__u201C_((java.lang.String)(("wJG\\RAAPG@\u0002GMIRVGWQMMJ\u0002P[TG\u001e\u0002"))))))))).append((int)(arg0))))).toString())));
         throw recoveredValue163;
         }
      }
   }

   private void spr_u252D__u201D__uFEFF__u2014_(int arg0, int arg1, byte[] arg2, byte[] arg3) throws java.io.IOException {
      com.spire.presentation.packages.sprivfa recoveredValue0 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprivfa)(recoveredValue0)).spr_u2023_;
      com.spire.presentation.packages.sprivfa recoveredValue2 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprivfa)(recoveredValue2)).spr_uFE3C_;
      int recoveredValue4 = (recoveredValue1 * recoveredValue3);
      byte[] recoveredValue5 = new byte[recoveredValue4];
      byte[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = 0;
      int recoveredValue9 = 0;
      com.spire.presentation.packages.sprivfa recoveredValue10 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
      boolean recoveredValue11 = ((com.spire.presentation.packages.sprivfa)(recoveredValue10)).spr_u00A9_;
      int recoveredValue18;
      joinrecoveredValue12: {
if ((recoveredValue11 ? 1 : 0) == 0) {
         recoveredValue18 = (int)(0);
         break joinrecoveredValue12;
      } else {
         com.spire.presentation.packages.sprivfa recoveredValue14 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         int recoveredValue15 = ((com.spire.presentation.packages.sprivfa)(recoveredValue14)).spr_uFE3C_;
         int recoveredValue16 = (recoveredValue15 - 1);
         recoveredValue18 = (int)(recoveredValue16);
         break joinrecoveredValue12;
      }
      }
      int recoveredValue19 = recoveredValue18;
      java.awt.image.SampleModel recoveredValue20 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_uFE3B_;
      java.awt.image.ComponentSampleModel recoveredValue21 = (java.awt.image.ComponentSampleModel)((java.lang.Object)(recoveredValue20));
      int recoveredValue22 = ((java.awt.image.ComponentSampleModel)(recoveredValue21)).getScanlineStride();
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 0;
      int recoveredValue25 = (int)(recoveredValue7);
      int recoveredValue26 = (int)(recoveredValue8);
      int recoveredValue27 = (int)(recoveredValue9);
      int recoveredValue28 = (int)(recoveredValue19);
      int recoveredValue29 = (int)(recoveredValue24);
      looprecoveredValue30: while (true) {
         if (recoveredValue25 == arg0) {
            return;
         } else {
            byte recoveredValue31 = arg2[recoveredValue25];
            int recoveredValue32 = (recoveredValue31 & 255);
            int recoveredValue33 = recoveredValue25 + (1);
            int recoveredValue34 = recoveredValue32;
            if (recoveredValue32 != 0) {
               int recoveredValue35 = 0;
               int recoveredValue36 = (int)(recoveredValue26);
               int recoveredValue37 = (int)(recoveredValue35);
               int recoveredValue38 = (int)(0);
               looprecoveredValue39: while (true) {
                  if (recoveredValue38 >= recoveredValue34) {
                     int recoveredValue40 = recoveredValue33 + (1);
                     if (recoveredValue27 == 0) {
                        int recoveredValue41 = (int)(recoveredValue40);
                        int recoveredValue42 = (int)(recoveredValue36);
                        int recoveredValue43 = (int)(recoveredValue27);
                        int recoveredValue44 = (int)(recoveredValue28);
                        int recoveredValue45 = (int)(recoveredValue29);
                        recoveredValue25 = recoveredValue41;
                        recoveredValue26 = recoveredValue42;
                        recoveredValue27 = recoveredValue43;
                        recoveredValue28 = recoveredValue44;
                        recoveredValue29 = recoveredValue45;
                        continue looprecoveredValue30;
                     } else {
                        return;
                     }
                  } else {
                     int recoveredValue46 = recoveredValue36 + (1);
                     byte recoveredValue47 = arg2[recoveredValue33];
                     int recoveredValue48 = (recoveredValue47 & 255);
                     byte recoveredValue49 = (byte)(recoveredValue48);
                     int recoveredValue50 = recoveredValue37 + (1);
                     recoveredValue6[recoveredValue36] = recoveredValue49;
                     int recoveredValue51 = (int)(recoveredValue46);
                     int recoveredValue52 = (int)(recoveredValue50);
                     int recoveredValue53 = (int)(recoveredValue50);
                     recoveredValue36 = recoveredValue51;
                     recoveredValue37 = recoveredValue52;
                     recoveredValue38 = recoveredValue53;
                     continue looprecoveredValue39;
                  }
               }
            } else {
               byte recoveredValue54 = arg2[recoveredValue33];
               int recoveredValue55 = (recoveredValue54 & 255);
               int recoveredValue56 = recoveredValue33 + (1);
               switch (recoveredValue55) {
                  case 0: {
                  int recoveredValue57 = (int)(recoveredValue26);
                  int recoveredValue58 = (int)(recoveredValue27);
                  int recoveredValue59 = (int)(recoveredValue28);
                  int recoveredValue60 = (int)(recoveredValue29);
                  int recoveredValue61 = (int)(recoveredValue28);
                  looprecoveredValue62: while (true) {
                     if (0 != 0) {
                        int recoveredValue63 = (int)(recoveredValue57);
                        int recoveredValue64 = (int)(recoveredValue58);
                        int recoveredValue65 = (int)(recoveredValue59);
                        int recoveredValue66 = (int)(recoveredValue60);
                        int recoveredValue67 = (int)(recoveredValue61);
                        recoveredValue57 = recoveredValue63;
                        recoveredValue58 = recoveredValue64;
                        recoveredValue59 = recoveredValue65;
                        recoveredValue60 = recoveredValue66;
                        recoveredValue61 = recoveredValue67;
                        continue looprecoveredValue62;
                     } else {
                        java.awt.Rectangle recoveredValue68 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                        int recoveredValue69 = ((java.awt.Rectangle)(recoveredValue68)).y;
                        if (recoveredValue61 < recoveredValue69) {
                           float recoveredValue70 = (float)(recoveredValue60);
                           float recoveredValue71 = (100.0F * recoveredValue70);
                           java.awt.Rectangle recoveredValue72 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                           int recoveredValue73 = ((java.awt.Rectangle)(recoveredValue72)).height;
                           float recoveredValue74 = (float)(recoveredValue73);
                           float recoveredValue75 = (recoveredValue71 / recoveredValue74);
                           ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue75));
                           com.spire.presentation.packages.sprivfa recoveredValue76 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                           boolean recoveredValue77 = ((com.spire.presentation.packages.sprivfa)(recoveredValue76)).spr_u00A9_;
                           int recoveredValue81;
                           joinrecoveredValue78: {
                     if ((recoveredValue77 ? 1 : 0) == 0) {
                              recoveredValue81 = (int)(1);
                              break joinrecoveredValue78;
                           } else {
                              recoveredValue81 = (int)(-1);
                              break joinrecoveredValue78;
                           }
                           }
                           int recoveredValue82 = (recoveredValue59 + recoveredValue81);
                           int recoveredValue83 = recoveredValue82;
                           int recoveredValue84 = 0;
                           boolean recoveredValue85 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                           int recoveredValue90;
                           joinrecoveredValue86: {
                     if ((recoveredValue85 ? 1 : 0) == 0) {
                              recoveredValue90 = (int)(recoveredValue58);
                              break joinrecoveredValue86;
                           } else {
                              int recoveredValue88 = 1;
                              recoveredValue90 = (int)(recoveredValue88);
                              break joinrecoveredValue86;
                           }
                           }
                           if (recoveredValue90 == 0) {
                              int recoveredValue91 = (int)(recoveredValue56);
                              int recoveredValue92 = (int)(recoveredValue84);
                              int recoveredValue93 = (int)(recoveredValue90);
                              int recoveredValue94 = (int)(recoveredValue83);
                              int recoveredValue95 = (int)(recoveredValue60);
                              recoveredValue25 = recoveredValue91;
                              recoveredValue26 = recoveredValue92;
                              recoveredValue27 = recoveredValue93;
                              recoveredValue28 = recoveredValue94;
                              recoveredValue29 = recoveredValue95;
                              continue looprecoveredValue30;
                           } else {
                              return;
                           }
                        } else {
                           java.awt.Rectangle recoveredValue96 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                           int recoveredValue97 = ((java.awt.Rectangle)(recoveredValue96)).y;
                           java.awt.Rectangle recoveredValue98 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                           int recoveredValue99 = ((java.awt.Rectangle)(recoveredValue98)).height;
                           int recoveredValue100 = (recoveredValue97 + recoveredValue99);
                           if (recoveredValue59 >= recoveredValue100) {
                              float recoveredValue101 = (float)(recoveredValue60);
                              float recoveredValue102 = (100.0F * recoveredValue101);
                              java.awt.Rectangle recoveredValue103 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                              int recoveredValue104 = ((java.awt.Rectangle)(recoveredValue103)).height;
                              float recoveredValue105 = (float)(recoveredValue104);
                              float recoveredValue106 = (recoveredValue102 / recoveredValue105);
                              ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue106));
                              com.spire.presentation.packages.sprivfa recoveredValue107 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                              boolean recoveredValue108 = ((com.spire.presentation.packages.sprivfa)(recoveredValue107)).spr_u00A9_;
                              int recoveredValue112;
                              joinrecoveredValue109: {
                        if ((recoveredValue108 ? 1 : 0) == 0) {
                                 recoveredValue112 = (int)(1);
                                 break joinrecoveredValue109;
                              } else {
                                 recoveredValue112 = (int)(-1);
                                 break joinrecoveredValue109;
                              }
                              }
                              int recoveredValue113 = (recoveredValue59 + recoveredValue112);
                              int recoveredValue114 = recoveredValue113;
                              int recoveredValue115 = 0;
                              boolean recoveredValue116 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                              int recoveredValue121;
                              joinrecoveredValue117: {
                        if ((recoveredValue116 ? 1 : 0) == 0) {
                                 recoveredValue121 = (int)(recoveredValue58);
                                 break joinrecoveredValue117;
                              } else {
                                 int recoveredValue119 = 1;
                                 recoveredValue121 = (int)(recoveredValue119);
                                 break joinrecoveredValue117;
                              }
                              }
                              if (recoveredValue121 == 0) {
                                 int recoveredValue122 = (int)(recoveredValue56);
                                 int recoveredValue123 = (int)(recoveredValue115);
                                 int recoveredValue124 = (int)(recoveredValue121);
                                 int recoveredValue125 = (int)(recoveredValue114);
                                 int recoveredValue126 = (int)(recoveredValue60);
                                 recoveredValue25 = recoveredValue122;
                                 recoveredValue26 = recoveredValue123;
                                 recoveredValue27 = recoveredValue124;
                                 recoveredValue28 = recoveredValue125;
                                 recoveredValue29 = recoveredValue126;
                                 continue looprecoveredValue30;
                              } else {
                                 return;
                              }
                           } else {
                              boolean recoveredValue127 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2122_;
                              if ((recoveredValue127 ? 1 : 0) == 0) {
                                 java.awt.Rectangle recoveredValue128 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                 int recoveredValue129 = ((java.awt.Rectangle)(recoveredValue128)).y;
                                 int recoveredValue130 = (recoveredValue59 - recoveredValue129);
                                 int recoveredValue131 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue132 = (recoveredValue130 % recoveredValue131);
                                 if (recoveredValue132 != 0) {
                                    float recoveredValue133 = (float)(recoveredValue60);
                                    float recoveredValue134 = (100.0F * recoveredValue133);
                                    java.awt.Rectangle recoveredValue135 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                    int recoveredValue136 = ((java.awt.Rectangle)(recoveredValue135)).height;
                                    float recoveredValue137 = (float)(recoveredValue136);
                                    float recoveredValue138 = (recoveredValue134 / recoveredValue137);
                                    ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue138));
                                    com.spire.presentation.packages.sprivfa recoveredValue139 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                    boolean recoveredValue140 = ((com.spire.presentation.packages.sprivfa)(recoveredValue139)).spr_u00A9_;
                                    int recoveredValue144;
                                    joinrecoveredValue141: {
                              if ((recoveredValue140 ? 1 : 0) == 0) {
                                       recoveredValue144 = (int)(1);
                                       break joinrecoveredValue141;
                                    } else {
                                       recoveredValue144 = (int)(-1);
                                       break joinrecoveredValue141;
                                    }
                                    }
                                    int recoveredValue145 = (recoveredValue59 + recoveredValue144);
                                    int recoveredValue146 = recoveredValue145;
                                    int recoveredValue147 = 0;
                                    boolean recoveredValue148 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                                    int recoveredValue153;
                                    joinrecoveredValue149: {
                              if ((recoveredValue148 ? 1 : 0) == 0) {
                                       recoveredValue153 = (int)(recoveredValue58);
                                       break joinrecoveredValue149;
                                    } else {
                                       int recoveredValue151 = 1;
                                       recoveredValue153 = (int)(recoveredValue151);
                                       break joinrecoveredValue149;
                                    }
                                    }
                                    if (recoveredValue153 == 0) {
                                       int recoveredValue154 = (int)(recoveredValue56);
                                       int recoveredValue155 = (int)(recoveredValue147);
                                       int recoveredValue156 = (int)(recoveredValue153);
                                       int recoveredValue157 = (int)(recoveredValue146);
                                       int recoveredValue158 = (int)(recoveredValue60);
                                       recoveredValue25 = recoveredValue154;
                                       recoveredValue26 = recoveredValue155;
                                       recoveredValue27 = recoveredValue156;
                                       recoveredValue28 = recoveredValue157;
                                       recoveredValue29 = recoveredValue158;
                                       continue looprecoveredValue30;
                                    } else {
                                       return;
                                    }
                                 } else {
                                    java.awt.Rectangle recoveredValue159 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                    int recoveredValue160 = ((java.awt.Rectangle)(recoveredValue159)).y;
                                    int recoveredValue161 = (recoveredValue59 - recoveredValue160);
                                    int recoveredValue162 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                    int recoveredValue163 = (recoveredValue161 / recoveredValue162);
                                    java.awt.Rectangle recoveredValue164 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                    int recoveredValue165 = ((java.awt.Rectangle)(recoveredValue164)).y;
                                    int recoveredValue166 = (recoveredValue163 + recoveredValue165);
                                    int recoveredValue167 = recoveredValue166;
                                    int recoveredValue168 = (recoveredValue166 * recoveredValue23);
                                    int recoveredValue169 = recoveredValue168;
                                    java.awt.Rectangle recoveredValue170 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                    int recoveredValue171 = ((java.awt.Rectangle)(recoveredValue170)).x;
                                    int recoveredValue172 = (recoveredValue168 + recoveredValue171);
                                    int recoveredValue173 = recoveredValue172;
                                    java.awt.Rectangle recoveredValue174 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                    int recoveredValue175 = ((java.awt.Rectangle)(recoveredValue174)).x;
                                    int recoveredValue176 = recoveredValue175;
                                    int recoveredValue177 = (int)(recoveredValue173);
                                    int recoveredValue178 = (int)(recoveredValue176);
                                    int recoveredValue179 = (int)(recoveredValue175);
                                    looprecoveredValue180: while (true) {
                                       java.awt.Rectangle recoveredValue181 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                       int recoveredValue182 = ((java.awt.Rectangle)(recoveredValue181)).x;
                                       java.awt.Rectangle recoveredValue183 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                       int recoveredValue184 = ((java.awt.Rectangle)(recoveredValue183)).width;
                                       int recoveredValue185 = (recoveredValue182 + recoveredValue184);
                                       if (recoveredValue179 >= recoveredValue185) {
                                          java.awt.image.BufferedImage recoveredValue186 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                          java.awt.Rectangle recoveredValue187 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                          int recoveredValue188 = ((java.awt.Rectangle)(recoveredValue187)).width;
                                          int[] recoveredValue189 = new int[1];
                                          int recoveredValue190 = recoveredValue60 + (1);
                                          recoveredValue189[0] = 0;
                                          ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue186), (int)(0), (int)(recoveredValue167), (int)(recoveredValue188), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue189));
                                          float recoveredValue191 = (float)(recoveredValue190);
                                          float recoveredValue192 = (100.0F * recoveredValue191);
                                          java.awt.Rectangle recoveredValue193 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                          int recoveredValue194 = ((java.awt.Rectangle)(recoveredValue193)).height;
                                          float recoveredValue195 = (float)(recoveredValue194);
                                          float recoveredValue196 = (recoveredValue192 / recoveredValue195);
                                          ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue196));
                                          com.spire.presentation.packages.sprivfa recoveredValue197 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                          boolean recoveredValue198 = ((com.spire.presentation.packages.sprivfa)(recoveredValue197)).spr_u00A9_;
                                          int recoveredValue202;
                                          joinrecoveredValue199: {
                                    if ((recoveredValue198 ? 1 : 0) == 0) {
                                             recoveredValue202 = (int)(1);
                                             break joinrecoveredValue199;
                                          } else {
                                             recoveredValue202 = (int)(-1);
                                             break joinrecoveredValue199;
                                          }
                                          }
                                          int recoveredValue203 = (recoveredValue59 + recoveredValue202);
                                          int recoveredValue204 = recoveredValue203;
                                          int recoveredValue205 = 0;
                                          boolean recoveredValue206 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                                          int recoveredValue211;
                                          joinrecoveredValue207: {
                                    if ((recoveredValue206 ? 1 : 0) == 0) {
                                             recoveredValue211 = (int)(recoveredValue58);
                                             break joinrecoveredValue207;
                                          } else {
                                             int recoveredValue209 = 1;
                                             recoveredValue211 = (int)(recoveredValue209);
                                             break joinrecoveredValue207;
                                          }
                                          }
                                          if (recoveredValue211 == 0) {
                                             int recoveredValue212 = (int)(recoveredValue56);
                                             int recoveredValue213 = (int)(recoveredValue205);
                                             int recoveredValue214 = (int)(recoveredValue211);
                                             int recoveredValue215 = (int)(recoveredValue204);
                                             int recoveredValue216 = (int)(recoveredValue190);
                                             recoveredValue25 = recoveredValue212;
                                             recoveredValue26 = recoveredValue213;
                                             recoveredValue27 = recoveredValue214;
                                             recoveredValue28 = recoveredValue215;
                                             recoveredValue29 = recoveredValue216;
                                             continue looprecoveredValue30;
                                          } else {
                                             return;
                                          }
                                       } else {
                                          int recoveredValue217 = recoveredValue177 + (1);
                                          byte recoveredValue218 = recoveredValue6[recoveredValue178];
                                          arg3[recoveredValue177] = recoveredValue218;
                                          int recoveredValue219 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2018_;
                                          int recoveredValue220 = (recoveredValue178 + recoveredValue219);
                                          int recoveredValue221 = recoveredValue220;
                                          int recoveredValue222 = (int)(recoveredValue217);
                                          int recoveredValue223 = (int)(recoveredValue221);
                                          int recoveredValue224 = (int)(recoveredValue220);
                                          recoveredValue177 = recoveredValue222;
                                          recoveredValue178 = recoveredValue223;
                                          recoveredValue179 = recoveredValue224;
                                          continue looprecoveredValue180;
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprivfa recoveredValue225 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                 int recoveredValue226 = ((com.spire.presentation.packages.sprivfa)(recoveredValue225)).spr_u2023_;
                                 int recoveredValue227 = (recoveredValue59 * recoveredValue226);
                                 int recoveredValue228 = recoveredValue227;
                                 int recoveredValue229 = 0;
                                 int recoveredValue230 = (int)(recoveredValue228);
                                 int recoveredValue231 = (int)(recoveredValue229);
                                 int recoveredValue232 = (int)(0);
                                 looprecoveredValue233: while (true) {
                                    com.spire.presentation.packages.sprivfa recoveredValue234 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                    int recoveredValue235 = ((com.spire.presentation.packages.sprivfa)(recoveredValue234)).spr_u2023_;
                                    if (recoveredValue232 >= recoveredValue235) {
                                       java.awt.image.BufferedImage recoveredValue236 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                       java.awt.Rectangle recoveredValue237 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                       int recoveredValue238 = ((java.awt.Rectangle)(recoveredValue237)).width;
                                       int[] recoveredValue239 = new int[1];
                                       int recoveredValue240 = recoveredValue60 + (1);
                                       recoveredValue239[0] = 0;
                                       ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue236), (int)(0), (int)(recoveredValue59), (int)(recoveredValue238), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue239));
                                       float recoveredValue241 = (float)(recoveredValue240);
                                       float recoveredValue242 = (100.0F * recoveredValue241);
                                       java.awt.Rectangle recoveredValue243 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                       int recoveredValue244 = ((java.awt.Rectangle)(recoveredValue243)).height;
                                       float recoveredValue245 = (float)(recoveredValue244);
                                       float recoveredValue246 = (recoveredValue242 / recoveredValue245);
                                       ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue246));
                                       com.spire.presentation.packages.sprivfa recoveredValue247 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                       boolean recoveredValue248 = ((com.spire.presentation.packages.sprivfa)(recoveredValue247)).spr_u00A9_;
                                       int recoveredValue252;
                                       joinrecoveredValue249: {
                                 if ((recoveredValue248 ? 1 : 0) == 0) {
                                          recoveredValue252 = (int)(1);
                                          break joinrecoveredValue249;
                                       } else {
                                          recoveredValue252 = (int)(-1);
                                          break joinrecoveredValue249;
                                       }
                                       }
                                       int recoveredValue253 = (recoveredValue59 + recoveredValue252);
                                       int recoveredValue254 = recoveredValue253;
                                       int recoveredValue255 = 0;
                                       boolean recoveredValue256 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                                       int recoveredValue261;
                                       joinrecoveredValue257: {
                                 if ((recoveredValue256 ? 1 : 0) == 0) {
                                          recoveredValue261 = (int)(recoveredValue58);
                                          break joinrecoveredValue257;
                                       } else {
                                          int recoveredValue259 = 1;
                                          recoveredValue261 = (int)(recoveredValue259);
                                          break joinrecoveredValue257;
                                       }
                                       }
                                       if (recoveredValue261 == 0) {
                                          int recoveredValue262 = (int)(recoveredValue56);
                                          int recoveredValue263 = (int)(recoveredValue255);
                                          int recoveredValue264 = (int)(recoveredValue261);
                                          int recoveredValue265 = (int)(recoveredValue254);
                                          int recoveredValue266 = (int)(recoveredValue240);
                                          recoveredValue25 = recoveredValue262;
                                          recoveredValue26 = recoveredValue263;
                                          recoveredValue27 = recoveredValue264;
                                          recoveredValue28 = recoveredValue265;
                                          recoveredValue29 = recoveredValue266;
                                          continue looprecoveredValue30;
                                       } else {
                                          return;
                                       }
                                    } else {
                                       int recoveredValue267 = recoveredValue230 + (1);
                                       byte recoveredValue268 = recoveredValue6[recoveredValue231];
                                       int recoveredValue269 = recoveredValue231 + (1);
                                       arg3[recoveredValue230] = recoveredValue268;
                                       int recoveredValue270 = (int)(recoveredValue267);
                                       int recoveredValue271 = (int)(recoveredValue269);
                                       int recoveredValue272 = (int)(recoveredValue269);
                                       recoveredValue230 = recoveredValue270;
                                       recoveredValue231 = recoveredValue271;
                                       recoveredValue232 = recoveredValue272;
                                       continue looprecoveredValue233;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  case 1: {
                  int recoveredValue273 = 1;
                  if (recoveredValue273 == 0) {
                     int recoveredValue274 = (int)(recoveredValue56);
                     int recoveredValue275 = (int)(recoveredValue26);
                     int recoveredValue276 = (int)(recoveredValue273);
                     int recoveredValue277 = (int)(recoveredValue28);
                     int recoveredValue278 = (int)(recoveredValue29);
                     recoveredValue25 = recoveredValue274;
                     recoveredValue26 = recoveredValue275;
                     recoveredValue27 = recoveredValue276;
                     recoveredValue28 = recoveredValue277;
                     recoveredValue29 = recoveredValue278;
                     continue looprecoveredValue30;
                  } else {
                     return;
                  }
                  }
                  case 2: {
                  byte recoveredValue279 = arg2[recoveredValue56];
                  int recoveredValue280 = (recoveredValue279 & 255);
                  int recoveredValue281 = recoveredValue56 + (1);
                  int recoveredValue282 = recoveredValue280;
                  byte recoveredValue283 = arg2[recoveredValue281];
                  int recoveredValue284 = (recoveredValue283 & 255);
                  int recoveredValue285 = recoveredValue284;
                  com.spire.presentation.packages.sprivfa recoveredValue286 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                  int recoveredValue287 = ((com.spire.presentation.packages.sprivfa)(recoveredValue286)).spr_u2023_;
                  int recoveredValue288 = (recoveredValue285 * recoveredValue287);
                  int recoveredValue289 = (recoveredValue282 + recoveredValue288);
                  int recoveredValue290 = (recoveredValue26 + recoveredValue289);
                  int recoveredValue291 = recoveredValue290;
                  if (recoveredValue27 == 0) {
                     int recoveredValue292 = (int)(recoveredValue281);
                     int recoveredValue293 = (int)(recoveredValue291);
                     int recoveredValue294 = (int)(recoveredValue27);
                     int recoveredValue295 = (int)(recoveredValue28);
                     int recoveredValue296 = (int)(recoveredValue29);
                     recoveredValue25 = recoveredValue292;
                     recoveredValue26 = recoveredValue293;
                     recoveredValue27 = recoveredValue294;
                     recoveredValue28 = recoveredValue295;
                     recoveredValue29 = recoveredValue296;
                     continue looprecoveredValue30;
                  } else {
                     return;
                  }
                  }
                  default: {
                  int recoveredValue297 = (recoveredValue56 - 1);
                  byte recoveredValue298 = arg2[recoveredValue297];
                  int recoveredValue299 = (recoveredValue298 & 255);
                  int recoveredValue300 = recoveredValue299;
                  int recoveredValue301 = 0;
                  int recoveredValue302 = (int)(recoveredValue56);
                  int recoveredValue303 = (int)(recoveredValue26);
                  int recoveredValue304 = (int)(recoveredValue301);
                  int recoveredValue305 = (int)(0);
                  looprecoveredValue306: while (true) {
                     if (recoveredValue305 >= recoveredValue300) {
                        int recoveredValue307 = (recoveredValue300 & 1);
                        int recoveredValue312;
                        joinrecoveredValue308: {
                  if (recoveredValue307 != 1) {
                           recoveredValue312 = (int)(recoveredValue302);
                           break joinrecoveredValue308;
                        } else {
                           int recoveredValue310 = recoveredValue302 + (1);
                           recoveredValue312 = (int)(recoveredValue310);
                           break joinrecoveredValue308;
                        }
                        }
                        if (recoveredValue27 == 0) {
                           int recoveredValue313 = (int)(recoveredValue312);
                           int recoveredValue314 = (int)(recoveredValue303);
                           int recoveredValue315 = (int)(recoveredValue27);
                           int recoveredValue316 = (int)(recoveredValue28);
                           int recoveredValue317 = (int)(recoveredValue29);
                           recoveredValue25 = recoveredValue313;
                           recoveredValue26 = recoveredValue314;
                           recoveredValue27 = recoveredValue315;
                           recoveredValue28 = recoveredValue316;
                           recoveredValue29 = recoveredValue317;
                           continue looprecoveredValue30;
                        } else {
                           return;
                        }
                     } else {
                        int recoveredValue318 = recoveredValue302 + (1);
                        int recoveredValue319 = recoveredValue303 + (1);
                        byte recoveredValue320 = arg2[recoveredValue302];
                        int recoveredValue321 = (recoveredValue320 & 255);
                        byte recoveredValue322 = (byte)(recoveredValue321);
                        int recoveredValue323 = recoveredValue304 + (1);
                        recoveredValue6[recoveredValue303] = recoveredValue322;
                        int recoveredValue324 = (int)(recoveredValue318);
                        int recoveredValue325 = (int)(recoveredValue319);
                        int recoveredValue326 = (int)(recoveredValue323);
                        int recoveredValue327 = (int)(recoveredValue323);
                        recoveredValue302 = recoveredValue324;
                        recoveredValue303 = recoveredValue325;
                        recoveredValue304 = recoveredValue326;
                        recoveredValue305 = recoveredValue327;
                        continue looprecoveredValue306;
                     }
                  }
                  }
               }
            }
         }
      }
   }

   private void spr_u06E9__u2021__uFEFF__u2014_(int arg0, int arg1, byte[] arg2, byte[] arg3) throws java.io.IOException {
      com.spire.presentation.packages.sprivfa recoveredValue0 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprivfa)(recoveredValue0)).spr_u2023_;
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = 0;
      int recoveredValue6 = 0;
      com.spire.presentation.packages.sprivfa recoveredValue7 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprivfa)(recoveredValue7)).spr_u00A9_;
      int recoveredValue15;
      joinrecoveredValue9: {
if ((recoveredValue8 ? 1 : 0) == 0) {
         recoveredValue15 = (int)(0);
         break joinrecoveredValue9;
      } else {
         com.spire.presentation.packages.sprivfa recoveredValue11 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprivfa)(recoveredValue11)).spr_uFE3C_;
         int recoveredValue13 = (recoveredValue12 - 1);
         recoveredValue15 = (int)(recoveredValue13);
         break joinrecoveredValue9;
      }
      }
      int recoveredValue16 = recoveredValue15;
      java.awt.image.SampleModel recoveredValue17 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_uFE3B_;
      java.awt.image.MultiPixelPackedSampleModel recoveredValue18 = (java.awt.image.MultiPixelPackedSampleModel)((java.lang.Object)(recoveredValue17));
      int recoveredValue19 = ((java.awt.image.MultiPixelPackedSampleModel)(recoveredValue18)).getScanlineStride();
      int recoveredValue20 = recoveredValue19;
      int recoveredValue21 = 0;
      int recoveredValue22 = (int)(recoveredValue4);
      int recoveredValue23 = (int)(recoveredValue5);
      int recoveredValue24 = (int)(recoveredValue6);
      int recoveredValue25 = (int)(recoveredValue16);
      int recoveredValue26 = (int)(recoveredValue21);
      looprecoveredValue27: while (true) {
         if (recoveredValue22 == arg0) {
            return;
         } else {
            byte recoveredValue28 = arg2[recoveredValue22];
            int recoveredValue29 = (recoveredValue28 & 255);
            int recoveredValue30 = recoveredValue22 + (1);
            int recoveredValue31 = recoveredValue29;
            if (recoveredValue29 != 0) {
               int[] recoveredValue32 = new int[2];
               byte recoveredValue33 = arg2[recoveredValue30];
               int recoveredValue34 = (recoveredValue33 & 240);
               int recoveredValue35 = (recoveredValue34 >> 4);
               recoveredValue32[0] = recoveredValue35;
               byte recoveredValue36 = arg2[recoveredValue30];
               int recoveredValue37 = (recoveredValue36 & 15);
               recoveredValue32[1] = recoveredValue37;
               int[] recoveredValue38 = recoveredValue32;
               int recoveredValue39 = 0;
               int recoveredValue40 = (int)(recoveredValue23);
               int recoveredValue41 = (int)(recoveredValue39);
               int recoveredValue42 = (int)(0);
               looprecoveredValue43: while (true) {
                  if (recoveredValue42 >= recoveredValue31) {
                     int recoveredValue44 = recoveredValue30 + (1);
                     if (recoveredValue24 == 0) {
                        int recoveredValue45 = (int)(recoveredValue44);
                        int recoveredValue46 = (int)(recoveredValue40);
                        int recoveredValue47 = (int)(recoveredValue24);
                        int recoveredValue48 = (int)(recoveredValue25);
                        int recoveredValue49 = (int)(recoveredValue26);
                        recoveredValue22 = recoveredValue45;
                        recoveredValue23 = recoveredValue46;
                        recoveredValue24 = recoveredValue47;
                        recoveredValue25 = recoveredValue48;
                        recoveredValue26 = recoveredValue49;
                        continue looprecoveredValue27;
                     } else {
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprivfa recoveredValue50 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                     int recoveredValue51 = ((com.spire.presentation.packages.sprivfa)(recoveredValue50)).spr_u2023_;
                     if (recoveredValue40 >= recoveredValue51) {
                        int recoveredValue52 = recoveredValue30 + (1);
                        if (recoveredValue24 == 0) {
                           int recoveredValue53 = (int)(recoveredValue52);
                           int recoveredValue54 = (int)(recoveredValue40);
                           int recoveredValue55 = (int)(recoveredValue24);
                           int recoveredValue56 = (int)(recoveredValue25);
                           int recoveredValue57 = (int)(recoveredValue26);
                           recoveredValue22 = recoveredValue53;
                           recoveredValue23 = recoveredValue54;
                           recoveredValue24 = recoveredValue55;
                           recoveredValue25 = recoveredValue56;
                           recoveredValue26 = recoveredValue57;
                           continue looprecoveredValue27;
                        } else {
                           return;
                        }
                     } else {
                        int recoveredValue58 = recoveredValue40 + (1);
                        int recoveredValue59 = (recoveredValue41 & 1);
                        int recoveredValue60 = recoveredValue38[recoveredValue59];
                        byte recoveredValue61 = (byte)(recoveredValue60);
                        int recoveredValue62 = recoveredValue41 + (1);
                        recoveredValue3[recoveredValue40] = recoveredValue61;
                        int recoveredValue63 = (int)(recoveredValue58);
                        int recoveredValue64 = (int)(recoveredValue62);
                        int recoveredValue65 = (int)(recoveredValue62);
                        recoveredValue40 = recoveredValue63;
                        recoveredValue41 = recoveredValue64;
                        recoveredValue42 = recoveredValue65;
                        continue looprecoveredValue43;
                     }
                  }
               }
            } else {
               byte recoveredValue66 = arg2[recoveredValue30];
               int recoveredValue67 = (recoveredValue66 & 255);
               int recoveredValue68 = recoveredValue30 + (1);
               switch (recoveredValue67) {
                  case 0: {
                  int recoveredValue69 = (int)(recoveredValue23);
                  int recoveredValue70 = (int)(recoveredValue24);
                  int recoveredValue71 = (int)(recoveredValue25);
                  int recoveredValue72 = (int)(recoveredValue26);
                  int recoveredValue73 = (int)(recoveredValue25);
                  looprecoveredValue74: while (true) {
                     if (0 != 0) {
                        int recoveredValue75 = (int)(recoveredValue69);
                        int recoveredValue76 = (int)(recoveredValue70);
                        int recoveredValue77 = (int)(recoveredValue71);
                        int recoveredValue78 = (int)(recoveredValue72);
                        int recoveredValue79 = (int)(recoveredValue73);
                        recoveredValue69 = recoveredValue75;
                        recoveredValue70 = recoveredValue76;
                        recoveredValue71 = recoveredValue77;
                        recoveredValue72 = recoveredValue78;
                        recoveredValue73 = recoveredValue79;
                        continue looprecoveredValue74;
                     } else {
                        java.awt.Rectangle recoveredValue80 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                        int recoveredValue81 = ((java.awt.Rectangle)(recoveredValue80)).y;
                        if (recoveredValue73 < recoveredValue81) {
                           float recoveredValue82 = (float)(recoveredValue72);
                           float recoveredValue83 = (100.0F * recoveredValue82);
                           java.awt.Rectangle recoveredValue84 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                           int recoveredValue85 = ((java.awt.Rectangle)(recoveredValue84)).height;
                           float recoveredValue86 = (float)(recoveredValue85);
                           float recoveredValue87 = (recoveredValue83 / recoveredValue86);
                           ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue87));
                           com.spire.presentation.packages.sprivfa recoveredValue88 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                           boolean recoveredValue89 = ((com.spire.presentation.packages.sprivfa)(recoveredValue88)).spr_u00A9_;
                           int recoveredValue93;
                           joinrecoveredValue90: {
                     if ((recoveredValue89 ? 1 : 0) == 0) {
                              recoveredValue93 = (int)(1);
                              break joinrecoveredValue90;
                           } else {
                              recoveredValue93 = (int)(-1);
                              break joinrecoveredValue90;
                           }
                           }
                           int recoveredValue94 = (recoveredValue71 + recoveredValue93);
                           int recoveredValue95 = recoveredValue94;
                           int recoveredValue96 = 0;
                           boolean recoveredValue97 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                           int recoveredValue102;
                           joinrecoveredValue98: {
                     if ((recoveredValue97 ? 1 : 0) == 0) {
                              recoveredValue102 = (int)(recoveredValue70);
                              break joinrecoveredValue98;
                           } else {
                              int recoveredValue100 = 1;
                              recoveredValue102 = (int)(recoveredValue100);
                              break joinrecoveredValue98;
                           }
                           }
                           if (recoveredValue102 == 0) {
                              int recoveredValue103 = (int)(recoveredValue68);
                              int recoveredValue104 = (int)(recoveredValue96);
                              int recoveredValue105 = (int)(recoveredValue102);
                              int recoveredValue106 = (int)(recoveredValue95);
                              int recoveredValue107 = (int)(recoveredValue72);
                              recoveredValue22 = recoveredValue103;
                              recoveredValue23 = recoveredValue104;
                              recoveredValue24 = recoveredValue105;
                              recoveredValue25 = recoveredValue106;
                              recoveredValue26 = recoveredValue107;
                              continue looprecoveredValue27;
                           } else {
                              return;
                           }
                        } else {
                           java.awt.Rectangle recoveredValue108 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                           int recoveredValue109 = ((java.awt.Rectangle)(recoveredValue108)).y;
                           java.awt.Rectangle recoveredValue110 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                           int recoveredValue111 = ((java.awt.Rectangle)(recoveredValue110)).height;
                           int recoveredValue112 = (recoveredValue109 + recoveredValue111);
                           if (recoveredValue71 >= recoveredValue112) {
                              float recoveredValue113 = (float)(recoveredValue72);
                              float recoveredValue114 = (100.0F * recoveredValue113);
                              java.awt.Rectangle recoveredValue115 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                              int recoveredValue116 = ((java.awt.Rectangle)(recoveredValue115)).height;
                              float recoveredValue117 = (float)(recoveredValue116);
                              float recoveredValue118 = (recoveredValue114 / recoveredValue117);
                              ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue118));
                              com.spire.presentation.packages.sprivfa recoveredValue119 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                              boolean recoveredValue120 = ((com.spire.presentation.packages.sprivfa)(recoveredValue119)).spr_u00A9_;
                              int recoveredValue124;
                              joinrecoveredValue121: {
                        if ((recoveredValue120 ? 1 : 0) == 0) {
                                 recoveredValue124 = (int)(1);
                                 break joinrecoveredValue121;
                              } else {
                                 recoveredValue124 = (int)(-1);
                                 break joinrecoveredValue121;
                              }
                              }
                              int recoveredValue125 = (recoveredValue71 + recoveredValue124);
                              int recoveredValue126 = recoveredValue125;
                              int recoveredValue127 = 0;
                              boolean recoveredValue128 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                              int recoveredValue133;
                              joinrecoveredValue129: {
                        if ((recoveredValue128 ? 1 : 0) == 0) {
                                 recoveredValue133 = (int)(recoveredValue70);
                                 break joinrecoveredValue129;
                              } else {
                                 int recoveredValue131 = 1;
                                 recoveredValue133 = (int)(recoveredValue131);
                                 break joinrecoveredValue129;
                              }
                              }
                              if (recoveredValue133 == 0) {
                                 int recoveredValue134 = (int)(recoveredValue68);
                                 int recoveredValue135 = (int)(recoveredValue127);
                                 int recoveredValue136 = (int)(recoveredValue133);
                                 int recoveredValue137 = (int)(recoveredValue126);
                                 int recoveredValue138 = (int)(recoveredValue72);
                                 recoveredValue22 = recoveredValue134;
                                 recoveredValue23 = recoveredValue135;
                                 recoveredValue24 = recoveredValue136;
                                 recoveredValue25 = recoveredValue137;
                                 recoveredValue26 = recoveredValue138;
                                 continue looprecoveredValue27;
                              } else {
                                 return;
                              }
                           } else {
                              boolean recoveredValue139 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2122_;
                              if ((recoveredValue139 ? 1 : 0) == 0) {
                                 java.awt.Rectangle recoveredValue140 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                 int recoveredValue141 = ((java.awt.Rectangle)(recoveredValue140)).y;
                                 int recoveredValue142 = (recoveredValue71 - recoveredValue141);
                                 int recoveredValue143 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                 int recoveredValue144 = (recoveredValue142 % recoveredValue143);
                                 if (recoveredValue144 != 0) {
                                    float recoveredValue145 = (float)(recoveredValue72);
                                    float recoveredValue146 = (100.0F * recoveredValue145);
                                    java.awt.Rectangle recoveredValue147 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                    int recoveredValue148 = ((java.awt.Rectangle)(recoveredValue147)).height;
                                    float recoveredValue149 = (float)(recoveredValue148);
                                    float recoveredValue150 = (recoveredValue146 / recoveredValue149);
                                    ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue150));
                                    com.spire.presentation.packages.sprivfa recoveredValue151 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                    boolean recoveredValue152 = ((com.spire.presentation.packages.sprivfa)(recoveredValue151)).spr_u00A9_;
                                    int recoveredValue156;
                                    joinrecoveredValue153: {
                              if ((recoveredValue152 ? 1 : 0) == 0) {
                                       recoveredValue156 = (int)(1);
                                       break joinrecoveredValue153;
                                    } else {
                                       recoveredValue156 = (int)(-1);
                                       break joinrecoveredValue153;
                                    }
                                    }
                                    int recoveredValue157 = (recoveredValue71 + recoveredValue156);
                                    int recoveredValue158 = recoveredValue157;
                                    int recoveredValue159 = 0;
                                    boolean recoveredValue160 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                                    int recoveredValue165;
                                    joinrecoveredValue161: {
                              if ((recoveredValue160 ? 1 : 0) == 0) {
                                       recoveredValue165 = (int)(recoveredValue70);
                                       break joinrecoveredValue161;
                                    } else {
                                       int recoveredValue163 = 1;
                                       recoveredValue165 = (int)(recoveredValue163);
                                       break joinrecoveredValue161;
                                    }
                                    }
                                    if (recoveredValue165 == 0) {
                                       int recoveredValue166 = (int)(recoveredValue68);
                                       int recoveredValue167 = (int)(recoveredValue159);
                                       int recoveredValue168 = (int)(recoveredValue165);
                                       int recoveredValue169 = (int)(recoveredValue158);
                                       int recoveredValue170 = (int)(recoveredValue72);
                                       recoveredValue22 = recoveredValue166;
                                       recoveredValue23 = recoveredValue167;
                                       recoveredValue24 = recoveredValue168;
                                       recoveredValue25 = recoveredValue169;
                                       recoveredValue26 = recoveredValue170;
                                       continue looprecoveredValue27;
                                    } else {
                                       return;
                                    }
                                 } else {
                                    java.awt.Rectangle recoveredValue171 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                    int recoveredValue172 = ((java.awt.Rectangle)(recoveredValue171)).y;
                                    int recoveredValue173 = (recoveredValue71 - recoveredValue172);
                                    int recoveredValue174 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2019_;
                                    int recoveredValue175 = (recoveredValue173 / recoveredValue174);
                                    java.awt.Rectangle recoveredValue176 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                    int recoveredValue177 = ((java.awt.Rectangle)(recoveredValue176)).y;
                                    int recoveredValue178 = (recoveredValue175 + recoveredValue177);
                                    int recoveredValue179 = recoveredValue178;
                                    int recoveredValue180 = (recoveredValue178 * recoveredValue20);
                                    int recoveredValue181 = recoveredValue180;
                                    java.awt.Rectangle recoveredValue182 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                    int recoveredValue183 = ((java.awt.Rectangle)(recoveredValue182)).x;
                                    int recoveredValue184 = (recoveredValue183 >> 1);
                                    int recoveredValue185 = (recoveredValue180 + recoveredValue184);
                                    int recoveredValue186 = recoveredValue185;
                                    java.awt.Rectangle recoveredValue187 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                    int recoveredValue188 = ((java.awt.Rectangle)(recoveredValue187)).x;
                                    int recoveredValue189 = (recoveredValue188 & 1);
                                    int recoveredValue190 = (1 - recoveredValue189);
                                    int recoveredValue191 = (recoveredValue190 << 2);
                                    int recoveredValue192 = recoveredValue191;
                                    java.awt.Rectangle recoveredValue193 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                    int recoveredValue194 = ((java.awt.Rectangle)(recoveredValue193)).x;
                                    int recoveredValue195 = recoveredValue194;
                                    int recoveredValue196 = (int)(recoveredValue186);
                                    int recoveredValue197 = (int)(recoveredValue192);
                                    int recoveredValue198 = (int)(recoveredValue195);
                                    int recoveredValue199 = (int)(recoveredValue194);
                                    looprecoveredValue200: while (true) {
                                       java.awt.Rectangle recoveredValue201 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                       int recoveredValue202 = ((java.awt.Rectangle)(recoveredValue201)).x;
                                       java.awt.Rectangle recoveredValue203 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2031_;
                                       int recoveredValue204 = ((java.awt.Rectangle)(recoveredValue203)).width;
                                       int recoveredValue205 = (recoveredValue202 + recoveredValue204);
                                       if (recoveredValue199 >= recoveredValue205) {
                                          java.awt.image.BufferedImage recoveredValue206 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                          java.awt.Rectangle recoveredValue207 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                          int recoveredValue208 = ((java.awt.Rectangle)(recoveredValue207)).width;
                                          int[] recoveredValue209 = new int[1];
                                          int recoveredValue210 = recoveredValue72 + (1);
                                          recoveredValue209[0] = 0;
                                          ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue206), (int)(0), (int)(recoveredValue179), (int)(recoveredValue208), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue209));
                                          float recoveredValue211 = (float)(recoveredValue210);
                                          float recoveredValue212 = (100.0F * recoveredValue211);
                                          java.awt.Rectangle recoveredValue213 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                          int recoveredValue214 = ((java.awt.Rectangle)(recoveredValue213)).height;
                                          float recoveredValue215 = (float)(recoveredValue214);
                                          float recoveredValue216 = (recoveredValue212 / recoveredValue215);
                                          ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue216));
                                          com.spire.presentation.packages.sprivfa recoveredValue217 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                          boolean recoveredValue218 = ((com.spire.presentation.packages.sprivfa)(recoveredValue217)).spr_u00A9_;
                                          int recoveredValue222;
                                          joinrecoveredValue219: {
                                    if ((recoveredValue218 ? 1 : 0) == 0) {
                                             recoveredValue222 = (int)(1);
                                             break joinrecoveredValue219;
                                          } else {
                                             recoveredValue222 = (int)(-1);
                                             break joinrecoveredValue219;
                                          }
                                          }
                                          int recoveredValue223 = (recoveredValue71 + recoveredValue222);
                                          int recoveredValue224 = recoveredValue223;
                                          int recoveredValue225 = 0;
                                          boolean recoveredValue226 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                                          int recoveredValue231;
                                          joinrecoveredValue227: {
                                    if ((recoveredValue226 ? 1 : 0) == 0) {
                                             recoveredValue231 = (int)(recoveredValue70);
                                             break joinrecoveredValue227;
                                          } else {
                                             int recoveredValue229 = 1;
                                             recoveredValue231 = (int)(recoveredValue229);
                                             break joinrecoveredValue227;
                                          }
                                          }
                                          if (recoveredValue231 == 0) {
                                             int recoveredValue232 = (int)(recoveredValue68);
                                             int recoveredValue233 = (int)(recoveredValue225);
                                             int recoveredValue234 = (int)(recoveredValue231);
                                             int recoveredValue235 = (int)(recoveredValue224);
                                             int recoveredValue236 = (int)(recoveredValue210);
                                             recoveredValue22 = recoveredValue232;
                                             recoveredValue23 = recoveredValue233;
                                             recoveredValue24 = recoveredValue234;
                                             recoveredValue25 = recoveredValue235;
                                             recoveredValue26 = recoveredValue236;
                                             continue looprecoveredValue27;
                                          } else {
                                             return;
                                          }
                                       } else {
                                          byte recoveredValue237 = arg3[recoveredValue196];
                                          byte recoveredValue238 = recoveredValue3[recoveredValue198];
                                          int recoveredValue239 = (recoveredValue238 << recoveredValue197);
                                          int recoveredValue240 = (recoveredValue237 | recoveredValue239);
                                          byte recoveredValue241 = (byte)(recoveredValue240);
                                          int recoveredValue242 = recoveredValue197 + (4);
                                          arg3[recoveredValue196] = recoveredValue241;
                                          int recoveredValue247;
                                          joinrecoveredValue243: {
                                    if (recoveredValue242 != 4) {
                                             recoveredValue247 = (int)(recoveredValue196);
                                             break joinrecoveredValue243;
                                          } else {
                                             int recoveredValue245 = recoveredValue196 + (1);
                                             recoveredValue247 = (int)(recoveredValue245);
                                             break joinrecoveredValue243;
                                          }
                                          }
                                          int recoveredValue248 = (recoveredValue242 & 7);
                                          int recoveredValue249 = recoveredValue248;
                                          int recoveredValue250 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2018_;
                                          int recoveredValue251 = (recoveredValue198 + recoveredValue250);
                                          int recoveredValue252 = recoveredValue251;
                                          int recoveredValue253 = (int)(recoveredValue247);
                                          int recoveredValue254 = (int)(recoveredValue249);
                                          int recoveredValue255 = (int)(recoveredValue252);
                                          int recoveredValue256 = (int)(recoveredValue251);
                                          recoveredValue196 = recoveredValue253;
                                          recoveredValue197 = recoveredValue254;
                                          recoveredValue198 = recoveredValue255;
                                          recoveredValue199 = recoveredValue256;
                                          continue looprecoveredValue200;
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprivfa recoveredValue257 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                 int recoveredValue258 = ((com.spire.presentation.packages.sprivfa)(recoveredValue257)).spr_u2023_;
                                 int recoveredValue259 = (recoveredValue258 + 1);
                                 int recoveredValue260 = (recoveredValue259 >> 1);
                                 int recoveredValue261 = (recoveredValue71 * recoveredValue260);
                                 int recoveredValue262 = recoveredValue261;
                                 int recoveredValue263 = 0;
                                 int recoveredValue264 = 0;
                                 int recoveredValue265 = (int)(recoveredValue262);
                                 int recoveredValue266 = (int)(recoveredValue263);
                                 int recoveredValue267 = (int)(recoveredValue264);
                                 int recoveredValue268 = (int)(recoveredValue263);
                                 looprecoveredValue269: while (true) {
                                    com.spire.presentation.packages.sprivfa recoveredValue270 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                    int recoveredValue271 = ((com.spire.presentation.packages.sprivfa)(recoveredValue270)).spr_u2023_;
                                    int recoveredValue272 = (recoveredValue271 >> 1);
                                    if (recoveredValue268 >= recoveredValue272) {
                                       com.spire.presentation.packages.sprivfa recoveredValue273 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                       int recoveredValue274 = ((com.spire.presentation.packages.sprivfa)(recoveredValue273)).spr_u2023_;
                                       int recoveredValue275 = (recoveredValue274 & 1);
                                       joinrecoveredValue276: {
                                 if (recoveredValue275 != 1) {
                                          
                                          break joinrecoveredValue276;
                                       } else {
                                          byte recoveredValue278 = arg3[recoveredValue265];
                                          com.spire.presentation.packages.sprivfa recoveredValue279 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                          int recoveredValue280 = ((com.spire.presentation.packages.sprivfa)(recoveredValue279)).spr_u2023_;
                                          int recoveredValue281 = (recoveredValue280 - 1);
                                          byte recoveredValue282 = recoveredValue3[recoveredValue281];
                                          int recoveredValue283 = (recoveredValue282 << 4);
                                          int recoveredValue284 = (recoveredValue278 | recoveredValue283);
                                          byte recoveredValue285 = (byte)(recoveredValue284);
                                          arg3[recoveredValue265] = recoveredValue285;
                                          
                                          break joinrecoveredValue276;
                                       }
                                       }
                                       java.awt.image.BufferedImage recoveredValue287 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2026_;
                                       java.awt.Rectangle recoveredValue288 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                       int recoveredValue289 = ((java.awt.Rectangle)(recoveredValue288)).width;
                                       int[] recoveredValue290 = new int[1];
                                       int recoveredValue291 = recoveredValue72 + (1);
                                       recoveredValue290[0] = 0;
                                       ((com.spire.presentation.packages.sprjlfa)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue287), (int)(0), (int)(recoveredValue71), (int)(recoveredValue289), (int)(1), (int)(1), (int)(1), (int[])(recoveredValue290));
                                       float recoveredValue292 = (float)(recoveredValue291);
                                       float recoveredValue293 = (100.0F * recoveredValue292);
                                       java.awt.Rectangle recoveredValue294 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u201D_;
                                       int recoveredValue295 = ((java.awt.Rectangle)(recoveredValue294)).height;
                                       float recoveredValue296 = (float)(recoveredValue295);
                                       float recoveredValue297 = (recoveredValue293 / recoveredValue296);
                                       ((com.spire.presentation.packages.sprjlfa)(this)).processImageProgress((float)(recoveredValue297));
                                       com.spire.presentation.packages.sprivfa recoveredValue298 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                                       boolean recoveredValue299 = ((com.spire.presentation.packages.sprivfa)(recoveredValue298)).spr_u00A9_;
                                       int recoveredValue303;
                                       joinrecoveredValue300: {
                                 if ((recoveredValue299 ? 1 : 0) == 0) {
                                          recoveredValue303 = (int)(1);
                                          break joinrecoveredValue300;
                                       } else {
                                          recoveredValue303 = (int)(-1);
                                          break joinrecoveredValue300;
                                       }
                                       }
                                       int recoveredValue304 = (recoveredValue71 + recoveredValue303);
                                       int recoveredValue305 = recoveredValue304;
                                       int recoveredValue306 = 0;
                                       boolean recoveredValue307 = ((com.spire.presentation.packages.sprjlfa)(this)).abortRequested();
                                       int recoveredValue312;
                                       joinrecoveredValue308: {
                                 if ((recoveredValue307 ? 1 : 0) == 0) {
                                          recoveredValue312 = (int)(recoveredValue70);
                                          break joinrecoveredValue308;
                                       } else {
                                          int recoveredValue310 = 1;
                                          recoveredValue312 = (int)(recoveredValue310);
                                          break joinrecoveredValue308;
                                       }
                                       }
                                       if (recoveredValue312 == 0) {
                                          int recoveredValue313 = (int)(recoveredValue68);
                                          int recoveredValue314 = (int)(recoveredValue306);
                                          int recoveredValue315 = (int)(recoveredValue312);
                                          int recoveredValue316 = (int)(recoveredValue305);
                                          int recoveredValue317 = (int)(recoveredValue291);
                                          recoveredValue22 = recoveredValue313;
                                          recoveredValue23 = recoveredValue314;
                                          recoveredValue24 = recoveredValue315;
                                          recoveredValue25 = recoveredValue316;
                                          recoveredValue26 = recoveredValue317;
                                          continue looprecoveredValue27;
                                       } else {
                                          return;
                                       }
                                    } else {
                                       int recoveredValue318 = recoveredValue267 + (1);
                                       int recoveredValue319 = recoveredValue265 + (1);
                                       byte recoveredValue320 = recoveredValue3[recoveredValue267];
                                       int recoveredValue321 = (recoveredValue320 << 4);
                                       byte recoveredValue322 = recoveredValue3[recoveredValue318];
                                       int recoveredValue323 = (recoveredValue321 | recoveredValue322);
                                       byte recoveredValue324 = (byte)(recoveredValue323);
                                       int recoveredValue325 = recoveredValue318 + (1);
                                       int recoveredValue326 = recoveredValue266 + (1);
                                       arg3[recoveredValue265] = recoveredValue324;
                                       int recoveredValue327 = (int)(recoveredValue319);
                                       int recoveredValue328 = (int)(recoveredValue326);
                                       int recoveredValue329 = (int)(recoveredValue325);
                                       int recoveredValue330 = (int)(recoveredValue326);
                                       recoveredValue265 = recoveredValue327;
                                       recoveredValue266 = recoveredValue328;
                                       recoveredValue267 = recoveredValue329;
                                       recoveredValue268 = recoveredValue330;
                                       continue looprecoveredValue269;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  case 1: {
                  int recoveredValue331 = 1;
                  if (recoveredValue331 == 0) {
                     int recoveredValue332 = (int)(recoveredValue68);
                     int recoveredValue333 = (int)(recoveredValue23);
                     int recoveredValue334 = (int)(recoveredValue331);
                     int recoveredValue335 = (int)(recoveredValue25);
                     int recoveredValue336 = (int)(recoveredValue26);
                     recoveredValue22 = recoveredValue332;
                     recoveredValue23 = recoveredValue333;
                     recoveredValue24 = recoveredValue334;
                     recoveredValue25 = recoveredValue335;
                     recoveredValue26 = recoveredValue336;
                     continue looprecoveredValue27;
                  } else {
                     return;
                  }
                  }
                  case 2: {
                  byte recoveredValue337 = arg2[recoveredValue68];
                  int recoveredValue338 = (recoveredValue337 & 255);
                  int recoveredValue339 = recoveredValue68 + (1);
                  int recoveredValue340 = recoveredValue338;
                  byte recoveredValue341 = arg2[recoveredValue339];
                  int recoveredValue342 = (recoveredValue341 & 255);
                  int recoveredValue343 = recoveredValue342;
                  com.spire.presentation.packages.sprivfa recoveredValue344 = ((com.spire.presentation.packages.sprjlfa)(this)).spr_u2046_;
                  int recoveredValue345 = ((com.spire.presentation.packages.sprivfa)(recoveredValue344)).spr_u2023_;
                  int recoveredValue346 = (recoveredValue343 * recoveredValue345);
                  int recoveredValue347 = (recoveredValue340 + recoveredValue346);
                  int recoveredValue348 = (recoveredValue23 + recoveredValue347);
                  int recoveredValue349 = recoveredValue348;
                  if (recoveredValue24 == 0) {
                     int recoveredValue350 = (int)(recoveredValue339);
                     int recoveredValue351 = (int)(recoveredValue349);
                     int recoveredValue352 = (int)(recoveredValue24);
                     int recoveredValue353 = (int)(recoveredValue25);
                     int recoveredValue354 = (int)(recoveredValue26);
                     recoveredValue22 = recoveredValue350;
                     recoveredValue23 = recoveredValue351;
                     recoveredValue24 = recoveredValue352;
                     recoveredValue25 = recoveredValue353;
                     recoveredValue26 = recoveredValue354;
                     continue looprecoveredValue27;
                  } else {
                     return;
                  }
                  }
                  default: {
                  int recoveredValue355 = (recoveredValue68 - 1);
                  byte recoveredValue356 = arg2[recoveredValue355];
                  int recoveredValue357 = (recoveredValue356 & 255);
                  int recoveredValue358 = recoveredValue357;
                  int recoveredValue359 = 0;
                  int recoveredValue360 = (int)(recoveredValue68);
                  int recoveredValue361 = (int)(recoveredValue23);
                  int recoveredValue362 = (int)(recoveredValue359);
                  int recoveredValue363 = (int)(0);
                  looprecoveredValue364: while (true) {
                     if (recoveredValue363 >= recoveredValue358) {
                        int recoveredValue365 = (recoveredValue358 & 1);
                        int recoveredValue370;
                        joinrecoveredValue366: {
                  if (recoveredValue365 != 1) {
                           recoveredValue370 = (int)(recoveredValue360);
                           break joinrecoveredValue366;
                        } else {
                           int recoveredValue368 = recoveredValue360 + (1);
                           recoveredValue370 = (int)(recoveredValue368);
                           break joinrecoveredValue366;
                        }
                        }
                        int recoveredValue371 = (recoveredValue358 / 2);
                        double recoveredValue372 = (double)(recoveredValue371);
                        double recoveredValue373 = java.lang.Math.ceil((double)(recoveredValue372));
                        int recoveredValue374 = (int)(recoveredValue373);
                        int recoveredValue375 = (recoveredValue374 & 1);
                        int recoveredValue380;
                        joinrecoveredValue376: {
                  if (recoveredValue375 != 1) {
                           recoveredValue380 = (int)(recoveredValue370);
                           break joinrecoveredValue376;
                        } else {
                           int recoveredValue378 = recoveredValue370 + (1);
                           recoveredValue380 = (int)(recoveredValue378);
                           break joinrecoveredValue376;
                        }
                        }
                        if (recoveredValue24 == 0) {
                           int recoveredValue381 = (int)(recoveredValue380);
                           int recoveredValue382 = (int)(recoveredValue361);
                           int recoveredValue383 = (int)(recoveredValue24);
                           int recoveredValue384 = (int)(recoveredValue25);
                           int recoveredValue385 = (int)(recoveredValue26);
                           recoveredValue22 = recoveredValue381;
                           recoveredValue23 = recoveredValue382;
                           recoveredValue24 = recoveredValue383;
                           recoveredValue25 = recoveredValue384;
                           recoveredValue26 = recoveredValue385;
                           continue looprecoveredValue27;
                        } else {
                           return;
                        }
                     } else {
                        int recoveredValue386 = (recoveredValue362 & 1);
                        int recoveredValue387 = recoveredValue361 + (1);
                        int recoveredValue397;
                        int recoveredValue398;
                        joinrecoveredValue388: {
                  if (recoveredValue386 != 0) {
                           byte recoveredValue389 = arg2[recoveredValue360];
                           int recoveredValue390 = (recoveredValue389 & 15);
                           int recoveredValue391 = recoveredValue360 + (1);
                           recoveredValue397 = (int)(recoveredValue391);
                  recoveredValue398 = (int)(recoveredValue390);
                           break joinrecoveredValue388;
                        } else {
                           byte recoveredValue393 = arg2[recoveredValue360];
                           int recoveredValue394 = (recoveredValue393 & 240);
                           int recoveredValue395 = (recoveredValue394 >> 4);
                           recoveredValue397 = (int)(recoveredValue360);
                  recoveredValue398 = (int)(recoveredValue395);
                           break joinrecoveredValue388;
                        }
                        }
                        byte recoveredValue399 = (byte)(recoveredValue398);
                        int recoveredValue400 = recoveredValue362 + (1);
                        recoveredValue3[recoveredValue361] = recoveredValue399;
                        int recoveredValue401 = (int)(recoveredValue397);
                        int recoveredValue402 = (int)(recoveredValue387);
                        int recoveredValue403 = (int)(recoveredValue400);
                        int recoveredValue404 = (int)(recoveredValue400);
                        recoveredValue360 = recoveredValue401;
                        recoveredValue361 = recoveredValue402;
                        recoveredValue362 = recoveredValue403;
                        recoveredValue363 = recoveredValue404;
                        continue looprecoveredValue364;
                     }
                  }
                  }
               }
            }
         }
      }
   }
}
