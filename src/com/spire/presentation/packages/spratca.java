package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbkca;
import com.spire.presentation.packages.sprbkn;
import com.spire.presentation.packages.sprdcea;
import com.spire.presentation.packages.sprdjea;
import com.spire.presentation.packages.sprfnca;
import com.spire.presentation.packages.sprghea;
import com.spire.presentation.packages.sprhjea;
import com.spire.presentation.packages.sprimea;
import com.spire.presentation.packages.sprinea;
import com.spire.presentation.packages.sprjnea;
import com.spire.presentation.packages.sprkica;
import com.spire.presentation.packages.sprloca;
import com.spire.presentation.packages.sprsica;
import com.spire.presentation.packages.sprskea;
import com.spire.presentation.packages.sprxra;
import java.awt.Rectangle;
import java.awt.color.ColorSpace;
import java.awt.image.ColorConvertOp;
import java.awt.image.ColorModel;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;
import java.io.InputStream;
import java.nio.ByteOrder;
import javax.imageio.stream.ImageInputStream;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.IIOException;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;

public final class spratca extends sprsica {
   private sprskea spr_u2018_;
   private final List<sprfnca> spr_u2020_ = new ArrayList<>();
   private sprbkca spr_u2026_;
   private ICC_Profile spr_u203C_;
   private ICC_Profile spr_u201D_;
   private long spr_u2031_;

   public static String spr_u2546__u2157_/* $VF was: spr╆⅗ */(int i) {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = (byte)(i & 0xFF);
      abyte[1] = (byte)((i & 0xFF00) >> 8);
      abyte[2] = (byte)((i & 0xFF0000) >> 16);
      abyte[3] = (byte)((i & 0xFF000000) >>> 24);
      return new String(abyte, Charset.forName(sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("W+/9Q;K1")));
   }

   @Override
   public void spr_u2501__u2158_/* $VF was: spr━⅘ */() {
      this.spr_u2031_ = -1L;
      this.spr_u2026_ = null;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2018_ = null;
      this.spr_u2020_.clear();
   }

   @Override
   public Iterator<ImageTypeSpecifier> getImageTypes(int i) throws IOException {
      ImageTypeSpecifier imagetypespecifier = this.getRawImageType(i);
      ArrayList arraylist = new ArrayList();
      if (imagetypespecifier.getBufferedImageType() == 0) {
         arraylist.add(sprghea.spr_u203C__u2121_/* $VF was: spr‼℡ */(this.spr_u2026_.spr_u2026_ ? 6 : 5));
      }

      arraylist.add(imagetypespecifier);
      arraylist.add(sprghea.spr_u203C__u2121_/* $VF was: spr‼℡ */(this.spr_u2026_.spr_u2026_ ? 2 : 1));
      arraylist.add(sprghea.spr_u203C__u2121_/* $VF was: spr‼℡ */(this.spr_u2026_.spr_u2026_ ? 3 : 4));
      return arraylist.iterator();
   }

   public spratca(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
   }

   @Override
   public BufferedImage read(int i, ImageReadParam imagereadparam) throws IOException {
      int j = this.getWidth(i);
      int k = this.getHeight(i);
      BufferedImage bufferedimage = spr_u2554__u2157_/* $VF was: spr╔⅗ */(imagereadparam, this.getImageTypes(i), j, k);
      this.processImageStarted(i);
      spratca spratca;
      switch (((sprkica)this.spr_u2026_).spr_u203C_) {
         case 540561494:
            spratca = this;


            ((sprsica)this).spr_u201D_.seek(((sprkica)this.spr_u2026_).spr_u201D_);
            this.spr_u222B__u2157_/* $VF was: spr∫⅗ */(sprhjea.spr_u2020__u2121_/* $VF was: spr†℡ */(bufferedimage.getRaster()), imagereadparam);
            break;
         case 1278758998:
            spratca = this;
            ((sprsica)this).spr_u201D_.seek(((sprkica)this.spr_u2026_).spr_u201D_);
            this.spr_u2553__u2157_/* $VF was: spr╓⅗ */(sprhjea.spr_u2020__u2121_/* $VF was: spr†℡ */(bufferedimage.getRaster()), imagereadparam);
            break;
         case 1480085590:
            if (this.spr_u2026_.spr_u2018_) {
               sprfnca sprfnca = this.spr_u2020_.get(i);
               spratca = this;
               ((sprsica)this).spr_u201D_.seek(((sprkica)sprfnca).spr_u201D_ + 16L);
               this.spr_u258A__u2157_/* $VF was: spr▊⅗ */(bufferedimage, imagereadparam, ((sprkica)sprfnca).spr_u201D_ + ((sprkica)sprfnca).spr_u2031_, sprfnca.spr_u201D_.width, sprfnca.spr_u201D_.height);
            } else {
               ((sprsica)this).spr_u201D_.seek(((sprkica)this.spr_u2026_).spr_u201D_ + ((sprkica)this.spr_u2026_).spr_u2031_);
               spratca = this;
               this.spr_u25D1__u2157_/* $VF was: spr◑⅗ */(bufferedimage, imagereadparam, this.spr_u2031_);
            }
            break;
         default:
            throw new IIOException(
               new StringBuilder()
                  .insert(0, sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0016i\u0016m\u000flXd\u0011p\u000bvXa\u0010w\u0016iXd\u0017pXU\u001d`(8X"))
                  .append(spr_u2546__u2157_/* $VF was: spr╆⅗ */(((sprkica)this.spr_u2026_).spr_u203C_))
                  .toString()
            );
      }

      spratca.spr_u244A__u2157_/* $VF was: spr⑊⅗ */(bufferedimage);
      if (this.abortRequested()) {
         this.processReadAborted();
         return bufferedimage;
      } else {
         this.processImageComplete();
         return bufferedimage;
      }
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      this.spr_u06E9__u2158_/* $VF was: spr۩⅘ */();
      this.spr_u253F__u2514_/* $VF was: spr┿└ */();
      if (this.spr_u2026_.spr_u2018_ && i) {
         if (this.isSeekForwardOnly()) {
            throw new IllegalStateException(
               sprbkn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "*F\u000fO\u0004K\u000f\n\u0000E\u000eH\nD\u0002^\nE\r\n\fLCK\u000fF\f]0O\u0002X\u0000BC]\n^\u000b\n\u0010O\u0006A%E\u0011]\u0002X\u0007e\rF\u001a"
               )
            );
         }

         this.spr_u232D__u2157_/* $VF was: spr⌭⅗ */();
         return this.spr_u2020_.size();
      } else {
         return this.spr_u2026_.spr_u2018_ ? -1 : 1;
      }
   }

   @Override
   public void setInput(Object object, boolean i, boolean j) {
      super.setInput(object, (boolean)i, (boolean)j);
      if (((sprsica)this).spr_u201D_ != null) {
         this.spr_u2018_ = new sprskea(((sprsica)this).spr_u201D_);
      }
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      return new sprloca(this.getRawImageType(i), this.spr_u2026_);
   }

   @Override
   public int getWidth(int i) throws IOException {
      this.spr_u251D__u2158_/* $VF was: spr┝⅘ */(i);
      return this.spr_u2026_.spr_u2018_ ? this.spr_u2020_.get(i).spr_u201D_.width : this.spr_u2026_.spr_u00B6_;
   }

   @Override
   public ImageTypeSpecifier getRawImageType(int i) throws IOException {
      this.spr_u251D__u2158_/* $VF was: spr┝⅘ */(i);
      if (this.spr_u203C_ != null && !sprdcea.spr_u246B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⑫﻿—﻿— */(this.spr_u203C_)) {
         ICC_ColorSpace icc_colorspace = sprjnea.spr_u2518__u2120_/* $VF was: spr┘℠ */(this.spr_u203C_);
         int[] aint1;
         if (this.spr_u2026_.spr_u2026_) {
            aint1 = new int[4];
            boolean flag1 = true;
            aint1[0] = 0;
            aint1[1] = 1;
            aint1[2] = 2;
            aint1[3] = 3;
         } else {
            aint1 = new int[3];
            boolean flag = true;
            aint1[0] = 0;
            aint1[1] = 1;
            aint1[2] = 2;
         }

         int[] aint = aint1;
         return sprghea.spr_u254B__u2121_/* $VF was: spr╋℡ */(icc_colorspace, aint, 0, this.spr_u2026_.spr_u2026_, false);
      } else {
         return sprghea.spr_u203C__u2121_/* $VF was: spr‼℡ */(this.spr_u2026_.spr_u2026_ ? 6 : 5);
      }
   }

   @Override
   public int getHeight(int i) throws IOException {
      this.spr_u251D__u2158_/* $VF was: spr┝⅘ */(i);
      return this.spr_u2026_.spr_u2018_ ? this.spr_u2020_.get(i).spr_u201D_.height : this.spr_u2026_.spr_u2020_;
   }

   private void spr_u251D__u2158_(int arg0) throws IOException {
      this.spr_u2511__u2157_(arg0);
      this.spr_u253F__u2514_();
      if (this.spr_u2026_.spr_u2018_) {
         this.spr_u246B__u2157_(arg0);
      }

   }


    private /* synthetic */ void spr_u257A__u2157_(WritableRaster arg0, int arg1) {
        if (arg1 != 0) {
            int n;
            int n2 = n = 0;
            while (n2 < arg0.getHeight()) {
                int n3;
                int n4 = n3 = 0;
                while (n4 < arg0.getWidth()) {
                    WritableRaster writableRaster = arg0;
                    int n5 = this.spr_u232B__u2157_(writableRaster, arg1, n, n3);
                    int n6 = n3;
                    int n7 = arg0.getSample(n3, n, 0);
                    writableRaster.setSample(n6, n, 0, n7 + n5 % 256);
                    n4 = ++n3;
                }
                n2 = ++n;
            }
        }
    }
    private /* synthetic */ void spr_u25A7__u2157_(WritableRaster arg0, ImageReadParam arg1, int arg2, int arg3) throws IOException {
        new sprinea((ImageInputStream)((Object)((sprsica)this).spr_u201D_)).spr_u2328__uFEFF__u2014__uFEFF__u2014_(arg0, true, arg1, arg2, arg3);
    }
    private /* synthetic */ void spr_u244A__u2157_(BufferedImage arg0) {
        ColorModel colorModel;
        ICC_Profile iCC_Profile;
        if (this.spr_u203C_ != null && !this.spr_u203C_.equals(iCC_Profile = ((ICC_ColorSpace)(colorModel = arg0.getColorModel()).getColorSpace()).getProfile())) {
            WritableRaster writableRaster;
            if (colorModel.hasAlpha()) {
                int[] nArray = new int[3];
                nArray[0] = 0;
                nArray[1] = 1;
                nArray[2] = 2;
                writableRaster = arg0.getRaster().createWritableChild(0, 0, arg0.getWidth(), arg0.getHeight(), 0, 0, nArray);
            } else {
                writableRaster = arg0.getRaster();
            }
            WritableRaster writableRaster2 = writableRaster;
            ICC_Profile[] iCC_ProfileArray = new ICC_Profile[2];
            iCC_ProfileArray[0] = this.spr_u203C_;
            iCC_ProfileArray[1] = iCC_Profile;
            WritableRaster writableRaster3 = writableRaster2;
            new ColorConvertOp(iCC_ProfileArray, null).filter(writableRaster3, writableRaster3);
        }
    }
    private /* synthetic */ void spr_u25D1__u2157_(BufferedImage arg0, ImageReadParam arg1, long arg2) throws IOException {
        this.spr_u258A__u2157_(arg0, arg1, arg2, this.spr_u2026_.spr_u00B6_, this.spr_u2026_.spr_u2020_);
    }
    private /* synthetic */ void spr_u222C__u2158_(WritableRaster writableRaster) throws IOException {
        spratca spratca2 = this;
        spratca2.processWarningOccurred(sprbkn.spr_u2156__u201C_((String)"6D\u0000E\u000eZ\u0011O\u0010Y\u0006NC}\u0006H3\n\u0002F\u0013B\u0002\n\rE\u0017\n\nG\u0013F\u0006G\u0006D\u0017O\u0007"));
        spratca2.spr_u2578__u2157_(writableRaster);
    }
    private /* synthetic */ void spr_u246B__u2157_(int arg0) throws IOException {
        sprkica sprbkca2;
        if (!this.spr_u2026_.spr_u2018_) {
            throw new IndexOutOfBoundsException(new StringBuilder().insert(0, sprxra.spr_u2156__u201C_((String)"\u0011o\u0019e\u001dK\u0016f\u001dzX<E\"I\"\u001em\n\"\u0016m\u0016/\u0019l\u0011o\u0019v\u001dfXU\u001d`(8X")).append(arg0).toString());
        }
        if (arg0 < this.spr_u2020_.size()) {
            return;
        }
        if (this.spr_u2020_.isEmpty()) {
            sprbkca2 = this.spr_u2026_;
        } else {
            spratca spratca2 = this;
            sprbkca2 = (sprkica)spratca2.spr_u2020_.get(spratca2.spr_u2020_.size() - 1);
        }
        sprkica sprbkca3 = sprbkca2;
        spratca spratca3 = this;
        spratca spratca4 = spratca3;
        ((sprsica)spratca3).spr_u201D_.seek(((sprkica)sprbkca3).spr_u201D_ + ((sprkica)sprbkca3).spr_u2031_);
        while (true) {
            int n;
            long l;
            long l2;
            block11: {
                if (((sprsica)spratca4).spr_u201D_.getStreamPosition() >= this.spr_u2031_) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = this.spr_u2020_.size();
                    objectArray[1] = arg0;
                    throw new IndexOutOfBoundsException(String.format(sprbkn.spr_u2156__u201C_((String)"\nG\u0002M\u0006c\rN\u0006RC\u0014C\u000f\u0007\u0010C\u000f\u0007"), objectArray));
                }
                spratca spratca5 = this;
                int n2 = ((sprsica)spratca5).spr_u201D_.readInt();
                l2 = ((sprsica)spratca5).spr_u201D_.readUnsignedInt();
                l = ((sprsica)spratca5).spr_u201D_.getStreamPosition();
                switch (n2) {
                    case 1296649793: {
                        break;
                    }
                    case 1179471425: {
                        int n3 = 2 * (int)this.spr_u2018_.spr_u21AE__u2504_(24);
                        int n4 = 2 * (int)this.spr_u2018_.spr_u21AE__u2504_(24);
                        int n5 = 1 + (int)this.spr_u2018_.spr_u21AE__u2504_(24);
                        int n6 = 1 + (int)this.spr_u2018_.spr_u21AE__u2504_(24);
                        Rectangle rectangle = new Rectangle(n3, n4, n5, n6);
                        spratca spratca6 = this;
                        int n7 = (int)spratca6.spr_u2018_.spr_u21AE__u2504_(24);
                        int n8 = ((sprsica)spratca6).spr_u201D_.readUnsignedByte();
                        spratca6.spr_u2020_.add(new sprfnca(l2, l, rectangle, n7, n8));
                        n = arg0;
                        break block11;
                    }
                }
                n = arg0;
            }
            if (n < this.spr_u2020_.size()) {
                return;
            }
            spratca spratca7 = this;
            spratca4 = spratca7;
            ((sprsica)spratca7).spr_u201D_.seek(l + l2 + (l2 & 1L));
        }
    }
    private /* synthetic */ int spr_u232B__u2157_(WritableRaster arg0, int arg1, int arg2, int arg3) {
        switch (arg1) {
            case 0: {
                return 0;
            }
            case 1: {
                if (arg3 != 0) {
                    return arg0.getSample(arg3 - 1, arg2, 0);
                }
                if (arg2 == 0) {
                    return 0;
                }
                return arg0.getSample(0, arg2 - 1, 0);
            }
            case 2: {
                if (arg2 != 0) {
                    return arg0.getSample(arg3, arg2 - 1, 0);
                }
                if (arg3 == 0) {
                    return 0;
                }
                return arg0.getSample(arg3 - 1, 0, 0);
            }
            case 3: {
                if (arg3 == 0) {
                    if (arg2 == 0) {
                        return 0;
                    }
                    return arg0.getSample(0, arg2 - 1, 0);
                }
                if (arg2 == 0) {
                    return arg0.getSample(arg3 - 1, 0, 0);
                }
                WritableRaster writableRaster = arg0;
                int n = writableRaster.getSample(arg3 - 1, arg2, 0);
                int n2 = writableRaster.getSample(arg3, arg2 - 1, 0);
                int n3 = writableRaster.getSample(arg3 - 1, arg2 - 1, 0);
                return Math.max(0, Math.min(n + n2 - n3, 255));
            }
        }
        this.processWarningOccurred(new StringBuilder().insert(0, sprxra.spr_u2156__u201C_((String)"W\u0016i\u0016m\u000flXU\u001d`(\"\u0019n\bj\u0019\"\u001ek\u0014v\u001dp\u0011l\u001f8X")).append(arg1).toString());
        return 0;
    }
    private /* synthetic */ void spr_u2587__u2157_(BufferedImage arg0, ImageReadParam arg1, int arg2, int arg3) throws IOException {
        spratca spratca2 = this;
        int n = (int)spratca2.spr_u2018_.spr_u21AE__u2504_(2);
        int n2 = (int)spratca2.spr_u2018_.spr_u21AE__u2504_(2);
        int n3 = (int)spratca2.spr_u2018_.spr_u21AE__u2504_(2);
        int n4 = (int)spratca2.spr_u2018_.spr_u21AE__u2504_(2);
        if (n4 != 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = n4;
            this.processWarningOccurred(String.format(sprbkn.spr_u2156__u201C_((String)"\u007f\rO\u001bZ\u0006I\u0017O\u0007\nDk/z+\rCI\u000b_\rACX\u0006Y\u0006X\u0015O\u0007\n\u0015K\u000f_\u0006\u0006CO\u001bZ\u0006I\u0017O\u0007\nS\u0010C\u000f\u0007"), objectArray));
        }
        WritableRaster writableRaster = arg0.getAlphaRaster();
        switch (n) {
            case 0: {
                this.spr_u222C__u2158_(writableRaster);
                return;
            }
            case 1: {
                spratca spratca3 = this;
                ((sprsica)this).spr_u201D_.seek(((sprsica)spratca3).spr_u201D_.getStreamPosition() - 5L);
                WritableRaster writableRaster2 = Raster.createInterleavedRaster(0, arg2, arg3, 4, null);
                spratca3.spr_u25A7__u2157_(writableRaster2, null, arg2, arg3);
                WritableRaster writableRaster3 = writableRaster2;
                int[] nArray = new int[1];
                nArray[0] = 1;
                WritableRaster writableRaster4 = writableRaster3.createWritableChild(0, 0, writableRaster3.getWidth(), writableRaster2.getHeight(), 0, 0, nArray);
                this.spr_u257A__u2157_(writableRaster4, n2);
                sprinea.spr_u3004__u2120_((Raster)writableRaster4, (WritableRaster)writableRaster, (ImageReadParam)arg1);
                return;
            }
        }
        this.processWarningOccurred(new StringBuilder().insert(0, sprxra.spr_u2156__u201C_((String)"W\u0016i\u0016m\u000flXU\u001d`(\"\u0019n\bj\u0019\"\u001bm\u0015r\ng\u000bq\u0011m\u00168X")).append(n).toString());
        this.spr_u2578__u2157_(writableRaster);
    }
    private /* synthetic */ void spr_u222B__u2157_(WritableRaster arg0, ImageReadParam arg1) throws IOException {
        if (!new sprimea((ImageInputStream)((Object)((sprsica)this).spr_u201D_)).spr_u232D__u2121_(arg0, arg1)) {
            this.processWarningOccurred(sprbkn.spr_u2156__u201C_((String)"-E\u0017B\nD\u0004\n\u0017ECN\u0006I\fN\u0006"));
        }
    }
    private /* synthetic */ void spr_u232D__u2157_() throws IOException {
        try {
            this.spr_u246B__u2157_(Integer.MAX_VALUE);
            return;
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            return;
        }
    }
    private /* synthetic */ void spr_u258A__u2157_(BufferedImage arg0, ImageReadParam arg1, long arg2, int arg3, int arg4) throws IOException {
        boolean bl = false;
        spratca spratca2 = this;
        while (((sprsica)spratca2).spr_u201D_.getStreamPosition() < arg2) {
            spratca spratca3;
            long l;
            long l2;
            block9: {
                spratca spratca4 = this;
                int n = ((sprsica)spratca4).spr_u201D_.readInt();
                l2 = ((sprsica)spratca4).spr_u201D_.readUnsignedInt();
                l = ((sprsica)spratca4).spr_u201D_.getStreamPosition();
                switch (n) {
                    case 1213221953: {
                        bl = true;
                        spratca spratca5 = this;
                        spratca3 = spratca5;
                        spratca5.spr_u2587__u2157_(arg0, arg1, arg3, arg4);
                        break block9;
                    }
                    case 540561494: {
                        spratca spratca6 = this;
                        int[] nArray = new int[3];
                        nArray[0] = 0;
                        nArray[1] = 1;
                        nArray[2] = 2;
                        spratca6.spr_u222B__u2157_(sprhjea.spr_u2020__u2121_((WritableRaster)arg0.getRaster()).createWritableChild(0, 0, arg0.getWidth(), arg0.getHeight(), 0, 0, nArray), arg1);
                        if (!spratca6.spr_u2026_.spr_u2026_ || bl) break;
                        spratca spratca7 = this;
                        spratca3 = spratca7;
                        spratca7.spr_u2578__u2157_(arg0.getAlphaRaster());
                        break block9;
                    }
                    case 1278758998: {
                        spratca spratca8 = this;
                        spratca3 = spratca8;
                        spratca8.spr_u25A7__u2157_(sprhjea.spr_u2020__u2121_((WritableRaster)arg0.getRaster()), arg1, arg3, arg4);
                        break block9;
                    }
                    case 1179471425: 
                    case 1296649793: {
                        if (this.spr_u2026_.spr_u2018_) break;
                        this.processWarningOccurred(sprxra.spr_u2156__u201C_((String)"K\u001fl\u0017p\u0011l\u001f\"\rl\u000bw\br\u0017p\fg\u001c\"\u001bj\rl\u00138X") + spratca.spr_u2546__u2157_(n));
                    }
                    case 542133592: 
                    case 1179211845: 
                    case 1346585417: {
                        break;
                    }
                    default: {
                        this.processWarningOccurred(new StringBuilder().insert(0, sprbkn.spr_u2156__u201C_((String)"*M\rE\u0011C\rMC_\rO\u001bZ\u0006I\u0017O\u0007\n\u0000B\u0016D\b\u0010C")).append(spratca.spr_u2546__u2157_(n)).toString());
                    }
                }
                spratca3 = this;
            }
            ((sprsica)spratca3).spr_u201D_.seek(l + l2 + (l2 & 1L));
            spratca2 = this;
        }
    }
    private /* synthetic */ void spr_u2578__u2157_(WritableRaster arg0) {
        int n;
        WritableRaster writableRaster = arg0;
        int n2 = writableRaster.getHeight();
        int n3 = writableRaster.getWidth();
        int n4 = n = 0;
        while (n4 < n2) {
            int n5;
            int n6 = n5 = 0;
            while (n6 < n3) {
                arg0.setSample(n5++, n, 0, 255);
                n6 = n5;
            }
            n4 = ++n;
        }
    }
   private void spr_u2553__u2157_(WritableRaster raster, ImageReadParam param) throws IOException {
      this.spr_u25A7__u2157_(raster, param, this.spr_u2026_.spr_u00B6_, this.spr_u2026_.spr_u2020_);
   }

   private void spr_u253F__u2514_() throws IOException {
      if (this.spr_u2026_ != null) return;
      ImageInputStream in = ((sprsica)this).spr_u201D_;
      in.setByteOrder(ByteOrder.LITTLE_ENDIAN);
      in.seek(0L);
      int riff = in.readInt();
      if (riff != 1179011410) {
         throw new IIOException(String.format(sprxra.spr_u2156__u201C_("6m\\f\\u0019\\\"/g\\u001aRXd\\u0011n\\u001d.Xk\\u0016t\\u0019n\\u0011fX%*K>D_\\\"\\u0015c\\u001fk\\u001b8X%]q_"), spr_u2546__u2157_(riff)));
      }
      this.spr_u2031_ = 8L + in.readUnsignedInt();
      int webp = in.readInt();
      if (webp != 1346520407) {
         throw new IIOException(String.format(sprbkn.spr_u2156__u201C_("-E\\u0017\\n\\u0002\\n4O\\u0001zCL\\nF\\u0006\\u0006CC\\r\\\\\\u0002F\\nNC\\r4o!zD\\n\\u000eK\\u0004C\\u0000\\u0010C\\rFYD"), spr_u2546__u2157_(webp)));
      }
      int format = in.readInt();
      long length = in.readUnsignedInt();
      this.spr_u2026_ = new sprbkca(format, length, in.getStreamPosition());
      switch (format) {
         case 540561494: {
            int reserved = this.spr_u2018_.spr_u2018__u2517_();
            if (reserved != 0) throw new IIOException(new StringBuilder().insert(0, sprxra.spr_u2156__u201C_("W\\u0016g\\u0000r\\u001da\\fg\\u001c\\\"/g\\u001aRXd\\nc\\u0015gXv\\u0001r\\u001d.Xg\\u0000r\\u001da\\fg\\u001c\\\"\\u0013g\\u0001\\\"\\u001ep\\u0019o\\u001d\\\"P2Q8X")).append(reserved).toString());
            this.spr_u2018_.spr_u21AE__u2504_(3);
            this.spr_u2018_.spr_u2018__u2517_();
            this.spr_u2018_.spr_u21AE__u2504_(19);
            in.readUnsignedByte(); in.readUnsignedByte(); in.readUnsignedByte();
            this.spr_u2026_.spr_u00B6_ = in.readUnsignedShort() & 16383;
            this.spr_u2026_.spr_u2020_ = in.readUnsignedShort() & 16383;
            return;
         }
         case 1278758998: {
            byte marker = in.readByte();
            if (marker != 47) throw new IIOException(String.format(sprbkn.spr_u2156__u201C_("\\u007f\\rO\\u001bZ\\u0006I\\u0017O\\u0007\\nD|3\\u0012/\\rCY\\nM\\rK\\u0017_\\u0011OO\\n\\u0006R\\u0013O\\u0000^\\u0006NC\\u001a\\u001b\\u001a\\u000fQRY\\nSRF\\u0018\\u001b"), Byte.valueOf((byte)47), Byte.valueOf(marker)));
            this.spr_u2026_.spr_u2031_ = true;
            this.spr_u2026_.spr_u00B6_ = 1 + (int)this.spr_u2018_.spr_u21AE__u2504_(14);
            this.spr_u2026_.spr_u2020_ = 1 + (int)this.spr_u2018_.spr_u21AE__u2504_(14);
            this.spr_u2026_.spr_u2026_ = this.spr_u2018_.spr_u2018__u2517_() == 1;
            int compression = (int)this.spr_u2018_.spr_u21AE__u2504_(3);
            if (compression != 0) throw new IIOException(String.format(sprxra.spr_u2156__u201C_("-l\\u001dz\\bg\\u001bv\\u001dfX%.R@N_\\\"\\u000eg\\nq\\u0011m\\u0016.Xg\\u0000r\\u001da\\fg\\u001c\\\"H8X'\\u001c"), compression));
            return;
         }
         case 1480085590: {
            if (length != 10L) throw new IIOException(new StringBuilder().insert(0, sprbkn.spr_u2156__u201C_("6D\\u0006R\\u0013O\\u0000^\\u0006NC\\r5z[rD\\n\\u0000B\\u0016D\\b\\n\\u000fO\\rM\\u0017BO\\n\\u0006R\\u0013O\\u0000^\\u0006NC\\u001bS\\u0010C")).append(length).toString());
            int reserved = this.spr_u2018_.spr_u2018__u2517_();
            if (reserved != 0) throw new IIOException(String.format(sprxra.spr_u2156__u201C_("W\\u0016g\\u0000r\\u001da\\fg\\u001c\\\"_T(: %Xa\\u0010w\\u0016iXp\\u001dq\\u001dp\\u000eg\\u001c\\\"\\u000ec\\u0014w\\u001d.Xg\\u0000r\\u001da\\fg\\u001c\\\"H8X'\\u001c"), reserved));
            this.spr_u2026_.spr_u2018_ = this.spr_u2018_.spr_u2018__u2517_() == 1;
            this.spr_u2026_.spr_u201D_ = this.spr_u2018_.spr_u2018__u2517_() == 1;
            this.spr_u2026_.spr_u203C_ = this.spr_u2018_.spr_u2018__u2517_() == 1;
            this.spr_u2026_.spr_u2026_ = this.spr_u2018_.spr_u2018__u2517_() == 1;
            this.spr_u2026_.spr_u201C_ = this.spr_u2018_.spr_u2018__u2517_() == 1;
            int reservedBits = (int)this.spr_u2018_.spr_u21AE__u2504_(26);
            if (reservedBits != 0) throw new IIOException(String.format(sprbkn.spr_u2156__u201C_("\\u007f\\rO\\u001bZ\\u0006I\\u0017O\\u0007\\nD|3\\u0012;\\rCI\\u000b_\\rACX\\u0006Y\\u0006X\\u0015O\\u0007\\n\\u0015K\\u000f_\\u0006\\u0006CO\\u001bZ\\u0006I\\u0017O\\u0007\\nS\\u0010C\\u000f\\u0007"), reservedBits));
            this.spr_u2026_.spr_u00B6_ = 1 + (int)this.spr_u2018_.spr_u21AE__u2504_(24);
            this.spr_u2026_.spr_u2020_ = 1 + (int)this.spr_u2018_.spr_u21AE__u2504_(24);
            if (this.spr_u2026_.spr_u201C_ && this.spr_u201D_ == null && in.getStreamPosition() < this.spr_u2031_) {
               while (this.spr_u201D_ == null && in.getStreamPosition() < this.spr_u2031_) {
                  int chunk = in.readInt();
                  long chunkLength = in.readUnsignedInt();
                  long dataStart = in.getStreamPosition();
                  if (chunk == 1346585417) {
                     this.spr_u201D_ = sprdcea.spr_u2510__uFEFF__u2014__uFEFF__u2014_(sprdjea.spr_u215C__u2121_(in, chunkLength));
                     if (this.spr_u201D_.getColorSpaceType() == 5) {
                        this.spr_u203C_ = this.spr_u201D_;
                     } else {
                        this.processWarningOccurred(sprxra.spr_u2156__u201C_("G\\u0016a\\u0017w\\u0016v\\u001dp\\u001dfXl\\u0017lUP?@XK;AXR\\nm\\u001ek\\u0014gT\\\"\\u0011e\\u0016m\\nk\\u0016eXa\\u0017n\\u0017pXr\\nm\\u001ek\\u0014gT\\\"\\u001bm\\u0014m\\nqXo\\u0019{Xc\\br\\u001dc\\n\\\"\\u0011l\\u001bm\\np\\u001da\\f"));
                     }
                  } else {
                     this.processWarningOccurred(String.format(sprbkn.spr_u2156__u201C_("&R\\u0013O\\u0000^\\u0006NC\\r*i zD\\n\\u0000B\\u0016D\\b\\u0006C\\rFYD\\n\\u0000B\\u0016D\\b\\n\\u0006D\\u0000E\\u0016D\\u0017O\\u0011O\\u0007"), spr_u2546__u2157_(chunk)));
                  }
                  in.seek(dataStart + chunkLength + (chunkLength & 1L));
               }
            }
            return;
         }
         default:
            throw new IIOException(String.format(sprxra.spr_u2156__u201C_("W\\u0016i\\u0016m\\u000flXU\\u001d`(\\\"\\u001bj\\rl\\u00138X%]q_"), spr_u2546__u2157_(format)));
      }
   }

}
