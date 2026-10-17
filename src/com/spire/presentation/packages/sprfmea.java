package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbifa;
import com.spire.presentation.packages.sprcmea;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.spriofa;
import com.spire.presentation.packages.sprjeea;
import com.spire.presentation.packages.sprjgfa;
import com.spire.presentation.packages.sprlufa;
import com.spire.presentation.packages.sprmefa;
import com.spire.presentation.packages.sprmmia;
import com.spire.presentation.packages.sprnna;
import com.spire.presentation.packages.sprouaa;
import com.spire.presentation.packages.sprovy;
import com.spire.presentation.packages.sprrbfa;
import com.spire.presentation.packages.sprrfea;
import com.spire.presentation.packages.sprvna;
import com.spire.presentation.packages.sprvqfa;
import com.spire.presentation.packages.sprvsea;
import com.spire.presentation.packages.sprwifa;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.SampleModel;
import java.util.LinkedHashSet;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.IOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;

public class sprfmea extends ImageWriter {
   private spreen spr_u00B6_ = null;
   private static boolean spr_u201C_ = false;
   private static byte spr_u2018_ = 0;
   private static byte spr_u2020_ = -1;
   private boolean spr_u2026_ = false;
   private sprvsea spr_u203C_;
   private boolean spr_u201D_ = false;
   private static byte spr_u2031_ = 0;

   @Override
   public void endWriteSequence() throws IOException {
      this.spr_u232E__u00A9__uFEFF__u2014_/* $VF was: spr⌮©﻿— */(this.spr_u203C_);
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.dispose();
      }

      this.spr_u2026_ = false;
   }

   @Override
   public void writeToSequence(IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (this.spr_u00B6_ == null) {
         throw new spreica(sprovy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e`\u0015e\u0014aA(\\5\u000f`\ry@"));
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("E.M$Ic\u0011~\f-Y/@b"));
      }

      if (iioimage.hasRaster()) {
         throw new sprmmia(sprovy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002t\u000fB\u0013|\u0015p3t\u0012a\u0004g\u0012=H5\\(As\u0000y\u0012p@"));
      }

      if (!this.spr_u2026_) {
         throw new spreica(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3^&\\\"^&{1E7I\u0010I2Y&B Ik\u0005c[\"_cB,XcE-Z,G&Hb"));
      }

      RenderedImage renderedimage = iioimage.getRenderedImage();
      sprrfea sprrfea = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iioimage.getMetadata(), sprrfea.class);
      if (this.spr_u2103__u00AC__uFEFF__u2014_/* $VF was: spr℃¬﻿— */(renderedimage)) {
         renderedimage = this.spr_u251E__u00AC__uFEFF__u2014_/* $VF was: spr┞¬﻿— */((BufferedImage)renderedimage);
      }

      sprvna sprvna = this.spr_u251A__u00AC__uFEFF__u2014_/* $VF was: spr┚¬﻿— */(renderedimage, sprrfea);
      if (this.spr_u201D_) {
         this.spr_u2030__u00A9__uFEFF__u2014_/* $VF was: spr‰©﻿— */(renderedimage, sprrfea, sprvna, this.spr_u203C_);
         this.spr_u2501__u00A9__uFEFF__u2014_/* $VF was: spr━©﻿— */(sprvna, this.spr_u203C_);
         this.spr_u2514__u00A9__uFEFF__u2014_/* $VF was: spr└©﻿— */(sprrfea);
         this.spr_u201D_ = false;
      }

      this.spr_u2102__u00AC__uFEFF__u2014_/* $VF was: sprℂ¬﻿— */(renderedimage, sprrfea, sprvna, this.spr_u203C_);
   }

   @Override
   public void setOutput(Object object) {
      if (object != null && object instanceof spreen) {
         this.spr_u00B6_ = (spreen)object;
      }
   }

   @Override
   public IIOMetadata convertImageMetadata(IIOMetadata iiometadata, ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void write(IIOMetadata iiometadata, IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (this.spr_u00B6_ == null) {
         throw new spreica(sprovy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e`\u0015e\u0014aA(\\5\u000f`\ry@"));
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*E,E.M$Ic\u0011~\f-Y/@b"));
      }

      if (iioimage.hasRaster()) {
         throw new sprmmia(sprovy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002t\u000fB\u0013|\u0015p3t\u0012a\u0004g\u0012=H5\\(As\u0000y\u0012p@"));
      }

      RenderedImage renderedimage = iioimage.getRenderedImage();
      sprrfea sprrfea;
      if ((sprrfea = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iioimage.getMetadata(), sprrfea.class)) != null) {
         sprrfea.spr_u2501__u00AC__uFEFF__u2014_/* $VF was: spr━¬﻿— */().spr_uFE34__u00AC_/* $VF was: spr︴¬ */(this.spr_u00B6_);
         this.spr_u00B6_.spr_u222D__u00AE_/* $VF was: spr∭® */();
      } else {
         if (this.spr_u2103__u00AC__uFEFF__u2014_/* $VF was: spr℃¬﻿— */(renderedimage)) {
            renderedimage = sprcmea.spr_u2502__u00AC__uFEFF__u2014_/* $VF was: spr│¬﻿— */(renderedimage);
         }

         sprvsea sprvsea = new sprvsea(this.spr_u00B6_);

         try {
            sprvna sprvna = this.spr_u251A__u00AC__uFEFF__u2014_/* $VF was: spr┚¬﻿— */(renderedimage, null);
            this.spr_u2030__u00A9__uFEFF__u2014_/* $VF was: spr‰©﻿— */(renderedimage, null, sprvna, sprvsea);
            this.spr_u2501__u00A9__uFEFF__u2014_/* $VF was: spr━©﻿— */(sprvna, sprvsea);
            this.spr_u2102__u00AC__uFEFF__u2014_/* $VF was: sprℂ¬﻿— */(renderedimage, null, sprvna, sprvsea);
            this.spr_u232E__u00A9__uFEFF__u2014_/* $VF was: spr⌮©﻿— */(sprvsea);
         } catch (Throwable throwable) {
            sprvsea.dispose();
            throw throwable;
         }

         sprvsea.dispose();
      }
   }

   @Override
   public IIOMetadata convertStreamMetadata(IIOMetadata iiometadata, ImageWriteParam imagewriteparam) {
      return null;
   }

   public sprfmea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
   }

   @Override
   public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return new sprrfea();
   }

   @Override
   public void prepareWriteSequence(IIOMetadata iiometadata) throws IOException {
      this.spr_u2026_ = true;
      this.spr_u201D_ = true;
      this.spr_u203C_ = new sprvsea(this.spr_u00B6_);
   }

   @Override
   public boolean canWriteSequence() {
      return true;
   }

   @Override
   public IIOMetadata getDefaultStreamMetadata(ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void reset() {
      this.spr_u201D_ = this.spr_u2026_ = false;
      this.spr_u00B6_ = null;
   }

   private /* synthetic */ void spr_u232E__u00A9__uFEFF__u2014_(sprvsea arg0) {
        sprvsea sprvsea2 = arg0;
        sprvsea2.spr_u00AE__u2503_((byte)59);
        sprvsea2.spr_u215C__u2501_(sprvsea2.spr_u25A6_());
    }

   private /* synthetic */ boolean spr_u2103__u00AC__uFEFF__u2014_(RenderedImage arg0) {
        RenderedImage renderedImage = arg0;
        SampleModel sampleModel = renderedImage.getSampleModel();
        ColorModel colorModel = renderedImage.getColorModel();
        return sampleModel.getNumBands() != 1 || sampleModel.getSampleSize()[0] > 8 || colorModel.getComponentSize()[0] > 8;
    }

   private com.spire.presentation.packages.sprvna spr_u251A__u00AC__uFEFF__u2014_(java.awt.image.RenderedImage arg0, com.spire.presentation.packages.sprrfea arg1) {
      java.lang.Object recoveredValue0 = null;
      if (arg1 == null) {
         java.awt.image.ColorModel recoveredValue1 = ((java.awt.image.RenderedImage)(arg0)).getColorModel();
         java.awt.image.IndexColorModel recoveredValue2 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue1));
         java.awt.image.IndexColorModel recoveredValue3 = recoveredValue2;
         int recoveredValue4 = ((java.awt.image.IndexColorModel)(recoveredValue2)).getMapSize();
         int[] recoveredValue5 = new int[recoveredValue4];
         int[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = recoveredValue6.length;
            if (recoveredValue9 >= recoveredValue11) {
               com.spire.presentation.packages.spriofa recoveredValue13 = new com.spire.presentation.packages.spriofa((int[])(recoveredValue6));
               com.spire.presentation.packages.spriofa recoveredValue14 = recoveredValue13;
               com.spire.presentation.packages.sprjeea recoveredValue16 = new com.spire.presentation.packages.sprjeea((com.spire.presentation.packages.sprfmea)(this), (byte)((byte)(0)), (com.spire.presentation.packages.sprvna)(recoveredValue14));
               com.spire.presentation.packages.sprjeea recoveredValue17 = ((com.spire.presentation.packages.sprjeea)(recoveredValue16)).spr_u322F__u20E0__u00AE_();
               com.spire.presentation.packages.sprjeea recoveredValue18 = recoveredValue17;
               com.spire.presentation.packages.sprvna recoveredValue19 = ((com.spire.presentation.packages.sprjeea)(recoveredValue17)).spr_u2579__u2512_();
               return (com.spire.presentation.packages.sprvna)(recoveredValue19);
            } else {
               int recoveredValue20 = ((java.awt.image.IndexColorModel)(recoveredValue3)).getAlpha((int)(recoveredValue8));
               int recoveredValue21 = recoveredValue20;
               int recoveredValue22 = ((java.awt.image.IndexColorModel)(recoveredValue3)).getRed((int)(recoveredValue8));
               int recoveredValue23 = recoveredValue22;
               int recoveredValue24 = ((java.awt.image.IndexColorModel)(recoveredValue3)).getGreen((int)(recoveredValue8));
               int recoveredValue25 = recoveredValue24;
               int recoveredValue26 = ((java.awt.image.IndexColorModel)(recoveredValue3)).getBlue((int)(recoveredValue8));
               int recoveredValue27 = recoveredValue26;
               java.awt.Color recoveredValue29 = new java.awt.Color((int)(recoveredValue23), (int)(recoveredValue25), (int)(recoveredValue27), (int)(recoveredValue21));
               int recoveredValue30 = com.spire.presentation.packages.sprlufa.spr_u2593__u2019__uFEFF__u2014_((java.awt.Color)(recoveredValue29));
               int recoveredValue31 = recoveredValue8 + (1);
               recoveredValue6[recoveredValue8] = recoveredValue30;
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue8 = recoveredValue32;
               recoveredValue9 = recoveredValue33;
               continue looprecoveredValue10;
            }
         }
      } else {
         com.spire.presentation.packages.sprjgfa recoveredValue34 = ((com.spire.presentation.packages.sprrfea)(arg1)).spr_u2501__u00AC__uFEFF__u2014_();
         com.spire.presentation.packages.sprvna recoveredValue35 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue34)).spr_u2579__u2512_();
         com.spire.presentation.packages.sprvna recoveredValue36 = recoveredValue35;
         com.spire.presentation.packages.sprjeea recoveredValue38 = new com.spire.presentation.packages.sprjeea((com.spire.presentation.packages.sprfmea)(this), (byte)((byte)(0)), (com.spire.presentation.packages.sprvna)(recoveredValue36));
         com.spire.presentation.packages.sprjeea recoveredValue39 = ((com.spire.presentation.packages.sprjeea)(recoveredValue38)).spr_u322F__u20E0__u00AE_();
         com.spire.presentation.packages.sprjeea recoveredValue40 = recoveredValue39;
         com.spire.presentation.packages.sprvna recoveredValue41 = ((com.spire.presentation.packages.sprjeea)(recoveredValue39)).spr_u2579__u2512_();
         return (com.spire.presentation.packages.sprvna)(recoveredValue41);
      }
   }

   private /* synthetic */ void spr_u2030__u00A9__uFEFF__u2014_(RenderedImage arg0, sprrfea arg1, sprvna arg2, sprvsea arg3) {
        sprrbfa sprrbfa2;
        sprrbfa sprrbfa3 = sprrbfa2 = arg1 != null ? arg1.spr_u2530__u2122_() : null;
        if (sprrbfa2 == null) {
            byte by = arg2 == null ? sprrbfa.spr_u215F__u00B6__uFEFF__u2014_(0, (boolean)false, (boolean)false, (byte)spr_u2018_) : sprrbfa.spr_u215F__u00B6__uFEFF__u2014_((int)arg2.spr_u322F__u20E0__u2018_(), (boolean)true, (boolean)false, (byte)spr_u2018_);
            sprrbfa2 = new sprrbfa(arg0.getWidth(), arg0.getHeight(), by, spr_u2020_, spr_u2031_);
        }
        sprrbfa2.spr_u25CF__u00B6__uFEFF__u2014_(arg3);
    }

   private /* synthetic */ void spr_u2501__u00A9__uFEFF__u2014_(sprvna arg0, sprvsea arg1) {
        if (arg0 != null) {
            sprbifa.spr_u06E9__u2026__uFEFF__u2014_((sprvsea)arg1, (sprvna)arg0);
        }
    }

   private /* synthetic */ void spr_u2102__u00AC__uFEFF__u2014_(RenderedImage arg0, sprrfea arg1, sprvna arg2, sprvsea arg3) throws IOException {
        byte by;
        boolean bl;
        if (arg1 != null) {
            sprmefa sprmefa2 = arg1.spr_u2446__uFEFF__u2014__uFEFF__u2014_();
            sprwifa sprwifa2 = sprmefa2.spr_u2533__u2026__uFEFF__u2014_();
            if (sprwifa2 != null) {
                sprwifa2.spr_uFE34__u00AC_(arg3.spr_u25D1__u250D_());
            }
            sprmefa2.spr_uFE34__u00AC_(arg3.spr_u25D1__u250D_());
            return;
        }
        byte by2 = this.spr_u252D__u00AC__uFEFF__u2014_(arg0);
        if (by2 != -1) {
            bl = true;
            by = by2;
        } else {
            bl = false;
            by = by2;
        }
        sprwifa sprwifa3 = new sprwifa(0, bl, by, false, by2 >= 0 ? 2 : 0);
        sprwifa3.spr_uFE34__u00AC_(arg3.spr_u25D1__u250D_());
        sprmefa sprmefa3 = new sprmefa(arg0.getMinX(), arg0.getMinY(), arg0.getWidth(), arg0.getHeight(), arg2, false, spr_u201C_, this.spr_u253B__u00AC__uFEFF__u2014_(arg2));
        int[] nArray = sprvqfa.spr_u222F__u2021__uFEFF__u2014_((BufferedImage)((BufferedImage)arg0));
        sprmefa sprmefa4 = sprmefa3;
        sprmefa4.spr_u00AE__u00A7__uFEFF__u2014_(sprmefa4.spr_u2122__u2013_(), nArray);
        sprmefa4.spr_uFE34__u00AC_(arg3.spr_u25D1__u250D_());
    }

   private byte spr_u252D__u00AC__uFEFF__u2014_(java.awt.image.RenderedImage arg0) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.RenderedImage)(arg0)).getColorModel();
      java.awt.image.IndexColorModel recoveredValue1 = (java.awt.image.IndexColorModel)(recoveredValue0);
      int recoveredValue2 = ((java.awt.image.IndexColorModel)(recoveredValue1)).getTransparentPixel();
      byte recoveredValue3 = (byte)(recoveredValue2);
      return (byte)(recoveredValue3);
   }

   private byte spr_u253B__u00AC__uFEFF__u2014_(com.spire.presentation.packages.sprvna arg0) {
      com.spire.presentation.packages.sprjeea recoveredValue1 = new com.spire.presentation.packages.sprjeea((com.spire.presentation.packages.sprfmea)(this), (byte)((byte)0), (com.spire.presentation.packages.sprvna)(arg0));
      com.spire.presentation.packages.sprjeea recoveredValue2 = ((com.spire.presentation.packages.sprjeea)(recoveredValue1)).spr_u322F__u20E0__u00AE_();
      byte recoveredValue3 = ((com.spire.presentation.packages.sprjeea)(recoveredValue2)).spr_u25CF__u203B_();
      return (byte)(recoveredValue3);
   }

   private java.awt.image.RenderedImage spr_u251E__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0) {
      int recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      java.util.LinkedHashSet recoveredValue5 = new java.util.LinkedHashSet();
      java.util.LinkedHashSet recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue3) {
            int recoveredValue11 = ((java.util.Set)(recoveredValue6)).size();
            if (recoveredValue11 <= 256) {
               int recoveredValue12 = ((java.util.Set)(recoveredValue6)).size();
               byte[] recoveredValue13 = new byte[recoveredValue12];
               byte[] recoveredValue14 = recoveredValue13;
               int recoveredValue15 = ((java.util.Set)(recoveredValue6)).size();
               byte[] recoveredValue16 = new byte[recoveredValue15];
               byte[] recoveredValue17 = recoveredValue16;
               int recoveredValue18 = ((java.util.Set)(recoveredValue6)).size();
               byte[] recoveredValue19 = new byte[recoveredValue18];
               byte[] recoveredValue20 = recoveredValue19;
               int recoveredValue21 = ((java.util.Set)(recoveredValue6)).size();
               byte[] recoveredValue22 = new byte[recoveredValue21];
               byte[] recoveredValue23 = recoveredValue22;
               int recoveredValue24 = 0;
               java.util.Iterator recoveredValue25 = ((java.util.Set)(recoveredValue6)).iterator();
               java.util.Iterator recoveredValue26 = recoveredValue25;
               int recoveredValue27 = (int)(recoveredValue24);
               java.util.Iterator recoveredValue28 = (java.util.Iterator)(recoveredValue25);
               looprecoveredValue29: while (true) {
                  boolean recoveredValue30 = ((java.util.Iterator)(recoveredValue28)).hasNext();
                  if ((recoveredValue30 ? 1 : 0) == 0) {
                     java.awt.image.IndexColorModel recoveredValue33 = new java.awt.image.IndexColorModel((int)(8), (int)((((java.util.Set)(recoveredValue6)).size())), (byte[])(recoveredValue17), (byte[])(recoveredValue20), (byte[])(recoveredValue23), (byte[])(recoveredValue14));
                     java.awt.image.IndexColorModel recoveredValue34 = recoveredValue33;
                     java.awt.image.BufferedImage recoveredValue38 = new java.awt.image.BufferedImage((int)((((java.awt.image.BufferedImage)(arg0)).getWidth())), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight())), (int)(13), (java.awt.image.IndexColorModel)(recoveredValue34));
                     java.awt.image.BufferedImage recoveredValue39 = recoveredValue38;
                     int recoveredValue40 = 0;
                     int recoveredValue41 = (int)(recoveredValue40);
                     int recoveredValue42 = (int)(0);
                     looprecoveredValue43: while (true) {
                        int recoveredValue44 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
                        if (recoveredValue42 >= recoveredValue44) {
                           return (java.awt.image.RenderedImage)(recoveredValue39);
                        } else {
                           int recoveredValue45 = 0;
                           int recoveredValue46 = (int)(recoveredValue45);
                           int recoveredValue47 = (int)(0);
                           looprecoveredValue48: while (true) {
                              int recoveredValue49 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
                              if (recoveredValue47 >= recoveredValue49) {
                                 int recoveredValue50 = recoveredValue41 + (1);
                                 int recoveredValue51 = (int)(recoveredValue50);
                                 int recoveredValue52 = (int)(recoveredValue50);
                                 recoveredValue41 = recoveredValue51;
                                 recoveredValue42 = recoveredValue52;
                                 continue looprecoveredValue43;
                              } else {
                                 int recoveredValue53 = recoveredValue46 + (1);
                                 int recoveredValue54 = ((java.awt.image.BufferedImage)(arg0)).getRGB((int)(recoveredValue46), (int)(recoveredValue41));
                                 ((java.awt.image.BufferedImage)(recoveredValue39)).setRGB((int)(recoveredValue46), (int)(recoveredValue41), (int)(recoveredValue54));
                                 int recoveredValue55 = (int)(recoveredValue53);
                                 int recoveredValue56 = (int)(recoveredValue53);
                                 recoveredValue46 = recoveredValue55;
                                 recoveredValue47 = recoveredValue56;
                                 continue looprecoveredValue48;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue57 = ((java.util.Iterator)(recoveredValue26)).next();
                     java.lang.Integer recoveredValue58 = (java.lang.Integer)(recoveredValue57);
                     java.lang.Integer recoveredValue59 = recoveredValue58;
                     int recoveredValue60 = ((java.lang.Integer)(recoveredValue59)).intValue();
                     int recoveredValue61 = (recoveredValue60 >> 24);
                     int recoveredValue62 = (recoveredValue61 & 255);
                     byte recoveredValue63 = (byte)(recoveredValue62);
                     recoveredValue14[recoveredValue27] = recoveredValue63;
                     int recoveredValue64 = ((java.lang.Integer)(recoveredValue59)).intValue();
                     int recoveredValue65 = (recoveredValue64 >> 16);
                     int recoveredValue66 = (recoveredValue65 & 255);
                     byte recoveredValue67 = (byte)(recoveredValue66);
                     recoveredValue17[recoveredValue27] = recoveredValue67;
                     int recoveredValue68 = ((java.lang.Integer)(recoveredValue59)).intValue();
                     int recoveredValue69 = (recoveredValue68 >> 8);
                     int recoveredValue70 = (recoveredValue69 & 255);
                     byte recoveredValue71 = (byte)(recoveredValue70);
                     recoveredValue20[recoveredValue27] = recoveredValue71;
                     int recoveredValue72 = ((java.lang.Integer)(recoveredValue59)).intValue();
                     int recoveredValue73 = (recoveredValue72 >> 0);
                     int recoveredValue74 = (recoveredValue73 & 255);
                     byte recoveredValue75 = (byte)(recoveredValue74);
                     int recoveredValue76 = recoveredValue27 + (1);
                     recoveredValue23[recoveredValue27] = recoveredValue75;
                     int recoveredValue77 = (int)(recoveredValue76);
                     java.util.Iterator recoveredValue78 = (java.util.Iterator)(recoveredValue26);
                     recoveredValue27 = recoveredValue77;
                     recoveredValue28 = recoveredValue78;
                     continue looprecoveredValue29;
                  }
               }
            } else {
               java.awt.image.RenderedImage recoveredValue79 = com.spire.presentation.packages.sprcmea.spr_u2502__u00AC__uFEFF__u2014_((java.awt.image.RenderedImage)(arg0));
               return (java.awt.image.RenderedImage)(recoveredValue79);
            }
         } else {
            int recoveredValue80 = 0;
            int recoveredValue81 = (int)(recoveredValue80);
            int recoveredValue82 = (int)(0);
            looprecoveredValue83: while (true) {
               if (recoveredValue82 >= recoveredValue1) {
                  int recoveredValue84 = recoveredValue8 + (1);
                  int recoveredValue85 = (int)(recoveredValue84);
                  int recoveredValue86 = (int)(recoveredValue84);
                  recoveredValue8 = recoveredValue85;
                  recoveredValue9 = recoveredValue86;
                  continue looprecoveredValue10;
               } else {
                  int recoveredValue87 = ((java.awt.image.BufferedImage)(arg0)).getRGB((int)(recoveredValue81), (int)(recoveredValue8));
                  int recoveredValue88 = recoveredValue81 + (1);
                  int recoveredValue89 = recoveredValue87;
                  java.lang.Integer recoveredValue90 = java.lang.Integer.valueOf((int)(recoveredValue87));
                  boolean recoveredValue91 = ((java.util.Set)(recoveredValue6)).add((java.lang.Object)(recoveredValue90));
                  int recoveredValue92 = (int)(recoveredValue88);
                  int recoveredValue93 = (int)(recoveredValue88);
                  recoveredValue81 = recoveredValue92;
                  recoveredValue82 = recoveredValue93;
                  continue looprecoveredValue83;
               }
            }
         }
      }
   }

   private void spr_u2514__u00A9__uFEFF__u2014_(com.spire.presentation.packages.sprrfea arg0) {
      if (arg0 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprjgfa recoveredValue0 = ((com.spire.presentation.packages.sprrfea)(arg0)).spr_u2501__u00AC__uFEFF__u2014_();
         com.spire.presentation.packages.sprnna[] recoveredValue1 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue0)).spr_u2476__u2516_();
         com.spire.presentation.packages.sprnna[] recoveredValue2 = recoveredValue1;
         int recoveredValue3 = recoveredValue1.length;
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(0);
         looprecoveredValue8: while (true) {
            if (recoveredValue7 >= recoveredValue4) {
               return;
            } else {
               com.spire.presentation.packages.sprnna recoveredValue9 = recoveredValue2[recoveredValue6];
               com.spire.presentation.packages.sprnna recoveredValue10 = recoveredValue9;
               boolean recoveredValue11 = (recoveredValue9 instanceof com.spire.presentation.packages.sprwifa);
               if ((recoveredValue11 ? 1 : 0) != 0) {
                  int recoveredValue12 = recoveredValue6 + (1);
                  int recoveredValue13 = (int)(recoveredValue12);
                  int recoveredValue14 = (int)(recoveredValue12);
                  recoveredValue6 = recoveredValue13;
                  recoveredValue7 = recoveredValue14;
                  continue looprecoveredValue8;
               } else {
                  boolean recoveredValue15 = (recoveredValue10 instanceof com.spire.presentation.packages.sprmefa);
                  if ((recoveredValue15 ? 1 : 0) != 0) {
                     int recoveredValue16 = recoveredValue6 + (1);
                     int recoveredValue17 = (int)(recoveredValue16);
                     int recoveredValue18 = (int)(recoveredValue16);
                     recoveredValue6 = recoveredValue17;
                     recoveredValue7 = recoveredValue18;
                     continue looprecoveredValue8;
                  } else {
                     com.spire.presentation.packages.sprvsea recoveredValue19 = ((com.spire.presentation.packages.sprfmea)(this)).spr_u203C_;
                     com.spire.presentation.packages.spreen recoveredValue20 = ((com.spire.presentation.packages.sprvsea)(recoveredValue19)).spr_u25D1__u250D_();
                     ((com.spire.presentation.packages.sprnna)(recoveredValue10)).spr_uFE34__u00AC_((com.spire.presentation.packages.spreen)(recoveredValue20));
                     int recoveredValue21 = recoveredValue6 + (1);
                     int recoveredValue22 = (int)(recoveredValue21);
                     int recoveredValue23 = (int)(recoveredValue21);
                     recoveredValue6 = recoveredValue22;
                     recoveredValue7 = recoveredValue23;
                     continue looprecoveredValue8;
                  }
               }
            }
         }
      }
   }
}
