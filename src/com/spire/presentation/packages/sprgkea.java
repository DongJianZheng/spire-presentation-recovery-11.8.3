package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbsea;
import com.spire.presentation.packages.sprcrfa;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.spresea;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprmuea;
import com.spire.presentation.packages.sprovea;
import com.spire.presentation.packages.sprqlea;
import com.spire.presentation.packages.sprrfi;
import com.spire.presentation.packages.sprsffa;
import com.spire.presentation.packages.sprtno;
import com.spire.presentation.packages.sprtqea;
import com.spire.presentation.packages.sprvqfa;
import com.spire.presentation.packages.sprxhea;
import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.awt.image.RenderedImage;
import java.io.IOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;

public class sprgkea extends ImageWriter {
   private boolean spr_u2018_ = false;
   private long[] spr_u2020_;
   private sprbsea spr_u2026_;
   private int spr_u203C_ = 0;
   private boolean spr_u201D_ = false;
   private spreen spr_u2031_;

   @Override
   public void endWriteSequence() throws IOException {
      this.spr_u2018_ = this.spr_u201D_ = false;
      this.spr_u203C_ = 0;
      this.spr_u2020_ = null;
      this.spr_u2026_.dispose();
      this.spr_u2026_ = null;
   }

   @Override
   public IIOMetadata convertStreamMetadata(IIOMetadata iiometadata, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public boolean canWriteSequence() {
      return true;
   }

   public sprgkea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
      this.spr_u2026_ = null;
      this.spr_u2020_ = null;
   }

   @Override
   public IIOMetadata convertImageMetadata(IIOMetadata iiometadata, ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void writeToSequence(IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (!this.spr_u2018_) {
         throw new spreica(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("{wpv5fz2vsy~5bgwesgwB`|fpApc`w{qp2xwazzv"));
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u007f+u/2w/j|?~&3"));
      }

      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = this.spr_u203C_;
      int[] aint = aint1;
      spresea spresea = this.spr_u2156__u2120_/* $VF was: spr⅖℠ */(iioimage, aint);
      this.spr_u203C_ = aint[0];
      if (this.spr_u201D_) {
         this.spr_u2026_ = sprmuea.spr_u203B__u2122__uFEFF__u2014_/* $VF was: spr※™﻿— */(this.spr_u2031_, this.spr_u203C_);
         this.spr_u2026_.spr_u25D1__u250D_/* $VF was: spr◑┍ */().spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
         this.spr_u2026_.spr_u232B__u2122__uFEFF__u2014_/* $VF was: spr⌫™﻿— */((short)this.spr_u203C_);
         this.spr_u2026_.spr_u232B__u2122__uFEFF__u2014_/* $VF was: spr⌫™﻿— */((short)42);
         this.spr_u2026_.spr_u2553__u2122__uFEFF__u2014_/* $VF was: spr╓™﻿— */(8L);
         this.spr_u201D_ = false;
      }

      long[][] along = new long[1][];
      flag = true;
      along[0] = this.spr_u2020_;
      spresea.spr_u2547__u00A7__uFEFF__u2014_/* $VF was: spr╇§﻿— */(spresea, this.spr_u2026_, false, spresea.spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */(), spresea.spr_u2018__u00AE__uFEFF__u2014_/* $VF was: spr‘®﻿— */());
      this.spr_u2020_ = along[0];
   }

   @Override
   public IIOMetadata getDefaultStreamMetadata(ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return sprqlea.spr_u2592__u2534_/* $VF was: spr▒┴ */();
   }

   @Override
   public void write(IIOMetadata iiometadata, IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (this.spr_u2031_ == null) {
         throw new spreica(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("}`fega2(/5|`~y3"));
      }

      if (iioimage == null) {
         throw new IllegalArgumentException(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u007f+u/2w/j|?~&3"));
      }

      int i = 19789;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      spresea spresea = this.spr_u2156__u2120_/* $VF was: spr⅖℠ */(iioimage, aint);
      i = aint[0];
      sprbsea sprbsea = sprmuea.spr_u203B__u2122__uFEFF__u2014_/* $VF was: spr※™﻿— */(this.spr_u2031_, i);
      sprbsea.spr_u25D1__u250D_/* $VF was: spr◑┍ */().spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      sprbsea.spr_u232B__u2122__uFEFF__u2014_/* $VF was: spr⌫™﻿— */((short)i);
      sprbsea.spr_u232B__u2122__uFEFF__u2014_/* $VF was: spr⌫™﻿— */((short)42);
      sprbsea.spr_u2553__u2122__uFEFF__u2014_/* $VF was: spr╓™﻿— */(8L);
      if (spresea.spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u2503__uFEFF__u2014_/* $VF was: spr┃﻿— */() == 6) {
         spresea.spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */().spr_u215E__u2517_/* $VF was: spr⅞┗ */(7);
      }

      spresea.spr_u2547__u00A7__uFEFF__u2014_/* $VF was: spr╇§﻿— */(spresea, sprbsea, true, spresea.spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */(), spresea.spr_u2018__u00AE__uFEFF__u2014_/* $VF was: spr‘®﻿— */());
      sprbsea.dispose();
   }

   @Override
   public void prepareWriteSequence(IIOMetadata iiometadata) throws IOException {
      if (this.spr_u2031_ == null) {
         throw new spreica(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("ffgwt\u007f5{f2{gy~"));
      }

      this.spr_u2018_ = true;
      this.spr_u201D_ = true;
      boolean flag = false;
      this.spr_u2026_ = null;
   }

   @Override
   public void setOutput(Object object) {
      if (object instanceof spreen) {
         this.spr_u2031_ = (spreen)object;
      } else {
         if (this.spr_u2031_ != null) {
            throw new IllegalArgumentException(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003~&w-s&2%g>b?fjf3b/3"));
         }
      }
   }

   private com.spire.presentation.packages.spresea spr_u2156__u2120_(javax.imageio.IIOImage arg0, int[] arg1) {
      java.awt.image.RenderedImage recoveredValue0 = ((javax.imageio.IIOImage)(arg0)).getRenderedImage();
      java.awt.image.RenderedImage recoveredValue1 = recoveredValue0;
      javax.imageio.metadata.IIOMetadata recoveredValue2 = ((javax.imageio.IIOImage)(arg0)).getMetadata();
      javax.imageio.metadata.IIOMetadata recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = null;
      java.lang.Object recoveredValue5 = null;
      int recoveredValue6 = ((java.awt.image.RenderedImage)(recoveredValue1)).getWidth();
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((java.awt.image.RenderedImage)(recoveredValue1)).getHeight();
      int recoveredValue9 = recoveredValue8;
      java.awt.image.BufferedImage recoveredValue10 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue1));
      int[] recoveredValue11 = com.spire.presentation.packages.sprvqfa.spr_u222F__u2021__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue10));
      int[] recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = null;
      int recoveredValue14 = arg1[0];
      int recoveredValue15 = recoveredValue14;
      if (recoveredValue3 == null) {
         com.spire.presentation.packages.sprxhea recoveredValue17 = new com.spire.presentation.packages.sprxhea();
         com.spire.presentation.packages.sprxhea recoveredValue18 = recoveredValue17;
         java.lang.String recoveredValue19 = ".b#J";
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprtno.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
         java.lang.Object recoveredValue21 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue20));
         java.lang.Object recoveredValue22 = recoveredValue21;
         java.lang.String recoveredValue23 = "qb|K";
         java.lang.String recoveredValue24 = com.spire.presentation.packages.sprrfi.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
         java.lang.Object recoveredValue25 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue24));
         java.lang.Object recoveredValue26 = recoveredValue25;
         java.lang.Object recoveredValue27 = java.awt.Image.UndefinedProperty;
         if (((java.lang.Object)(recoveredValue22)) == ((java.lang.Object)(recoveredValue27))) {
            java.lang.Object recoveredValue28 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue26)) == ((java.lang.Object)(recoveredValue28))) {
               ((com.spire.presentation.packages.sprxhea)(recoveredValue18)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
               com.spire.presentation.packages.sprxhea recoveredValue29 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue18));
               com.spire.presentation.packages.sprxhea recoveredValue30 = recoveredValue29;
               com.spire.presentation.packages.spresea recoveredValue32 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue30), (int)(recoveredValue7), (int)(recoveredValue9));
               com.spire.presentation.packages.spresea recoveredValue33 = recoveredValue32;
               com.spire.presentation.packages.sprcrfa recoveredValue35 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
               ((com.spire.presentation.packages.spresea)(recoveredValue33)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue35), (int[])(recoveredValue12));
               int recoveredValue36 = ((com.spire.presentation.packages.sprxhea)(recoveredValue30)).spr_u25CF__u00A9__uFEFF__u2014_();
               int recoveredValue37 = recoveredValue36;
               arg1[0] = recoveredValue37;
               return (com.spire.presentation.packages.spresea)(recoveredValue33);
            } else {
               com.spire.presentation.packages.sprovea recoveredValue44 = new com.spire.presentation.packages.sprovea((long)((((java.lang.Float)((java.lang.Float.valueOf((float)((((((java.lang.Float)(((java.lang.Float)((java.lang.Object)(recoveredValue26))))).floatValue()) * 100.0F))))))).longValue())), (long)(100L));
               ((com.spire.presentation.packages.sprxhea)(recoveredValue18)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue44));
               ((com.spire.presentation.packages.sprxhea)(recoveredValue18)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
               com.spire.presentation.packages.sprxhea recoveredValue45 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue18));
               com.spire.presentation.packages.sprxhea recoveredValue46 = recoveredValue45;
               com.spire.presentation.packages.spresea recoveredValue48 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue46), (int)(recoveredValue7), (int)(recoveredValue9));
               com.spire.presentation.packages.spresea recoveredValue49 = recoveredValue48;
               com.spire.presentation.packages.sprcrfa recoveredValue51 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
               ((com.spire.presentation.packages.spresea)(recoveredValue49)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue51), (int[])(recoveredValue12));
               int recoveredValue52 = ((com.spire.presentation.packages.sprxhea)(recoveredValue46)).spr_u25CF__u00A9__uFEFF__u2014_();
               int recoveredValue53 = recoveredValue52;
               arg1[0] = recoveredValue53;
               return (com.spire.presentation.packages.spresea)(recoveredValue49);
            }
         } else {
            com.spire.presentation.packages.sprovea recoveredValue60 = new com.spire.presentation.packages.sprovea((long)((((java.lang.Float)((java.lang.Float.valueOf((float)((((((java.lang.Float)(((java.lang.Float)((java.lang.Object)(recoveredValue22))))).floatValue()) * 100.0F))))))).longValue())), (long)(100L));
            ((com.spire.presentation.packages.sprxhea)(recoveredValue18)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue60));
            java.lang.Object recoveredValue61 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue26)) == ((java.lang.Object)(recoveredValue61))) {
               ((com.spire.presentation.packages.sprxhea)(recoveredValue18)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
               com.spire.presentation.packages.sprxhea recoveredValue62 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue18));
               com.spire.presentation.packages.sprxhea recoveredValue63 = recoveredValue62;
               com.spire.presentation.packages.spresea recoveredValue65 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue63), (int)(recoveredValue7), (int)(recoveredValue9));
               com.spire.presentation.packages.spresea recoveredValue66 = recoveredValue65;
               com.spire.presentation.packages.sprcrfa recoveredValue68 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
               ((com.spire.presentation.packages.spresea)(recoveredValue66)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue68), (int[])(recoveredValue12));
               int recoveredValue69 = ((com.spire.presentation.packages.sprxhea)(recoveredValue63)).spr_u25CF__u00A9__uFEFF__u2014_();
               int recoveredValue70 = recoveredValue69;
               arg1[0] = recoveredValue70;
               return (com.spire.presentation.packages.spresea)(recoveredValue66);
            } else {
               com.spire.presentation.packages.sprovea recoveredValue77 = new com.spire.presentation.packages.sprovea((long)((((java.lang.Float)((java.lang.Float.valueOf((float)((((((java.lang.Float)(((java.lang.Float)((java.lang.Object)(recoveredValue26))))).floatValue()) * 100.0F))))))).longValue())), (long)(100L));
               ((com.spire.presentation.packages.sprxhea)(recoveredValue18)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue77));
               ((com.spire.presentation.packages.sprxhea)(recoveredValue18)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
               com.spire.presentation.packages.sprxhea recoveredValue78 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue18));
               com.spire.presentation.packages.sprxhea recoveredValue79 = recoveredValue78;
               com.spire.presentation.packages.spresea recoveredValue81 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue79), (int)(recoveredValue7), (int)(recoveredValue9));
               com.spire.presentation.packages.spresea recoveredValue82 = recoveredValue81;
               com.spire.presentation.packages.sprcrfa recoveredValue84 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
               ((com.spire.presentation.packages.spresea)(recoveredValue82)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue84), (int[])(recoveredValue12));
               int recoveredValue85 = ((com.spire.presentation.packages.sprxhea)(recoveredValue79)).spr_u25CF__u00A9__uFEFF__u2014_();
               int recoveredValue86 = recoveredValue85;
               arg1[0] = recoveredValue86;
               return (com.spire.presentation.packages.spresea)(recoveredValue82);
            }
         }
      } else {
         boolean recoveredValue87 = ((java.lang.Object)(recoveredValue3) instanceof com.spire.presentation.packages.sprqlea);
         if ((recoveredValue87 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprxhea recoveredValue89 = new com.spire.presentation.packages.sprxhea();
            com.spire.presentation.packages.sprxhea recoveredValue90 = recoveredValue89;
            java.lang.String recoveredValue91 = ".b#J";
            java.lang.String recoveredValue92 = com.spire.presentation.packages.sprtno.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
            java.lang.Object recoveredValue93 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue92));
            java.lang.Object recoveredValue94 = recoveredValue93;
            java.lang.String recoveredValue95 = "qb|K";
            java.lang.String recoveredValue96 = com.spire.presentation.packages.sprrfi.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
            java.lang.Object recoveredValue97 = ((java.awt.image.RenderedImage)(recoveredValue1)).getProperty((java.lang.String)(recoveredValue96));
            java.lang.Object recoveredValue98 = recoveredValue97;
            java.lang.Object recoveredValue99 = java.awt.Image.UndefinedProperty;
            if (((java.lang.Object)(recoveredValue94)) == ((java.lang.Object)(recoveredValue99))) {
               java.lang.Object recoveredValue100 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue98)) == ((java.lang.Object)(recoveredValue100))) {
                  ((com.spire.presentation.packages.sprxhea)(recoveredValue90)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
                  com.spire.presentation.packages.sprxhea recoveredValue101 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue90));
                  com.spire.presentation.packages.sprxhea recoveredValue102 = recoveredValue101;
                  com.spire.presentation.packages.spresea recoveredValue104 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue102), (int)(recoveredValue7), (int)(recoveredValue9));
                  com.spire.presentation.packages.spresea recoveredValue105 = recoveredValue104;
                  com.spire.presentation.packages.sprcrfa recoveredValue107 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
                  ((com.spire.presentation.packages.spresea)(recoveredValue105)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue107), (int[])(recoveredValue12));
                  int recoveredValue108 = ((com.spire.presentation.packages.sprxhea)(recoveredValue102)).spr_u25CF__u00A9__uFEFF__u2014_();
                  int recoveredValue109 = recoveredValue108;
                  arg1[0] = recoveredValue109;
                  return (com.spire.presentation.packages.spresea)(recoveredValue105);
               } else {
                  com.spire.presentation.packages.sprovea recoveredValue116 = new com.spire.presentation.packages.sprovea((long)((((java.lang.Float)((java.lang.Float.valueOf((float)((((((java.lang.Float)(((java.lang.Float)((java.lang.Object)(recoveredValue98))))).floatValue()) * 100.0F))))))).longValue())), (long)(100L));
                  ((com.spire.presentation.packages.sprxhea)(recoveredValue90)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue116));
                  ((com.spire.presentation.packages.sprxhea)(recoveredValue90)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
                  com.spire.presentation.packages.sprxhea recoveredValue117 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue90));
                  com.spire.presentation.packages.sprxhea recoveredValue118 = recoveredValue117;
                  com.spire.presentation.packages.spresea recoveredValue120 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue118), (int)(recoveredValue7), (int)(recoveredValue9));
                  com.spire.presentation.packages.spresea recoveredValue121 = recoveredValue120;
                  com.spire.presentation.packages.sprcrfa recoveredValue123 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
                  ((com.spire.presentation.packages.spresea)(recoveredValue121)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue123), (int[])(recoveredValue12));
                  int recoveredValue124 = ((com.spire.presentation.packages.sprxhea)(recoveredValue118)).spr_u25CF__u00A9__uFEFF__u2014_();
                  int recoveredValue125 = recoveredValue124;
                  arg1[0] = recoveredValue125;
                  return (com.spire.presentation.packages.spresea)(recoveredValue121);
               }
            } else {
               com.spire.presentation.packages.sprovea recoveredValue132 = new com.spire.presentation.packages.sprovea((long)((((java.lang.Float)((java.lang.Float.valueOf((float)((((((java.lang.Float)(((java.lang.Float)((java.lang.Object)(recoveredValue94))))).floatValue()) * 100.0F))))))).longValue())), (long)(100L));
               ((com.spire.presentation.packages.sprxhea)(recoveredValue90)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue132));
               java.lang.Object recoveredValue133 = java.awt.Image.UndefinedProperty;
               if (((java.lang.Object)(recoveredValue98)) == ((java.lang.Object)(recoveredValue133))) {
                  ((com.spire.presentation.packages.sprxhea)(recoveredValue90)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
                  com.spire.presentation.packages.sprxhea recoveredValue134 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue90));
                  com.spire.presentation.packages.sprxhea recoveredValue135 = recoveredValue134;
                  com.spire.presentation.packages.spresea recoveredValue137 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue135), (int)(recoveredValue7), (int)(recoveredValue9));
                  com.spire.presentation.packages.spresea recoveredValue138 = recoveredValue137;
                  com.spire.presentation.packages.sprcrfa recoveredValue140 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
                  ((com.spire.presentation.packages.spresea)(recoveredValue138)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue140), (int[])(recoveredValue12));
                  int recoveredValue141 = ((com.spire.presentation.packages.sprxhea)(recoveredValue135)).spr_u25CF__u00A9__uFEFF__u2014_();
                  int recoveredValue142 = recoveredValue141;
                  arg1[0] = recoveredValue142;
                  return (com.spire.presentation.packages.spresea)(recoveredValue138);
               } else {
                  com.spire.presentation.packages.sprovea recoveredValue149 = new com.spire.presentation.packages.sprovea((long)((((java.lang.Float)((java.lang.Float.valueOf((float)((((((java.lang.Float)(((java.lang.Float)((java.lang.Object)(recoveredValue98))))).floatValue()) * 100.0F))))))).longValue())), (long)(100L));
                  ((com.spire.presentation.packages.sprxhea)(recoveredValue90)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue149));
                  ((com.spire.presentation.packages.sprxhea)(recoveredValue90)).spr_u2554__u00A9__uFEFF__u2014_((int)(2));
                  com.spire.presentation.packages.sprxhea recoveredValue150 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue90));
                  com.spire.presentation.packages.sprxhea recoveredValue151 = recoveredValue150;
                  com.spire.presentation.packages.spresea recoveredValue153 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue151), (int)(recoveredValue7), (int)(recoveredValue9));
                  com.spire.presentation.packages.spresea recoveredValue154 = recoveredValue153;
                  com.spire.presentation.packages.sprcrfa recoveredValue156 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
                  ((com.spire.presentation.packages.spresea)(recoveredValue154)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue156), (int[])(recoveredValue12));
                  int recoveredValue157 = ((com.spire.presentation.packages.sprxhea)(recoveredValue151)).spr_u25CF__u00A9__uFEFF__u2014_();
                  int recoveredValue158 = recoveredValue157;
                  arg1[0] = recoveredValue158;
                  return (com.spire.presentation.packages.spresea)(recoveredValue154);
               }
            }
         } else {
            com.spire.presentation.packages.sprqlea recoveredValue159 = (com.spire.presentation.packages.sprqlea)((java.lang.Object)(recoveredValue3));
            com.spire.presentation.packages.sprqlea recoveredValue160 = recoveredValue159;
            com.spire.presentation.packages.spresea recoveredValue161 = ((com.spire.presentation.packages.sprqlea)(recoveredValue159)).spr_u2446__uFEFF__u2014__uFEFF__u2014_();
            com.spire.presentation.packages.spresea recoveredValue162 = recoveredValue161;
            if (recoveredValue15 != 0) {
               if (recoveredValue5 != null) {
                  arg1[0] = recoveredValue15;
                  return (com.spire.presentation.packages.spresea)((com.spire.presentation.packages.spresea)(recoveredValue5));
               } else {
                  com.spire.presentation.packages.sprxhea recoveredValue165 = new com.spire.presentation.packages.sprxhea((com.spire.presentation.packages.sprxhea)((((com.spire.presentation.packages.spresea)(recoveredValue162)).spr_u25CF__u00A7__uFEFF__u2014_())));
                  com.spire.presentation.packages.sprxhea recoveredValue166 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue165));
                  com.spire.presentation.packages.sprxhea recoveredValue167 = recoveredValue166;
                  com.spire.presentation.packages.spresea recoveredValue169 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue167), (int)(recoveredValue7), (int)(recoveredValue9));
                  com.spire.presentation.packages.spresea recoveredValue170 = recoveredValue169;
                  com.spire.presentation.packages.sprsffa recoveredValue171 = ((com.spire.presentation.packages.spresea)(recoveredValue162)).spr_u2018__u00AE__uFEFF__u2014_();
                  ((com.spire.presentation.packages.spresea)(recoveredValue169)).spr_u2510__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprsffa)(recoveredValue171));
                  com.spire.presentation.packages.sprcrfa recoveredValue173 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
                  ((com.spire.presentation.packages.spresea)(recoveredValue169)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue173), (int[])(recoveredValue12));
                  arg1[0] = recoveredValue15;
                  return (com.spire.presentation.packages.spresea)(recoveredValue170);
               }
            } else {
               com.spire.presentation.packages.spripea recoveredValue174 = ((com.spire.presentation.packages.sprqlea)(recoveredValue160)).spr_u2582__u2120_();
               int recoveredValue175 = ((com.spire.presentation.packages.spripea)(recoveredValue174)).spr_u25CF__u00A9__uFEFF__u2014_();
               int recoveredValue176 = recoveredValue175;
               if (recoveredValue5 != null) {
                  arg1[0] = recoveredValue176;
                  return (com.spire.presentation.packages.spresea)((com.spire.presentation.packages.spresea)(recoveredValue5));
               } else {
                  com.spire.presentation.packages.sprxhea recoveredValue179 = new com.spire.presentation.packages.sprxhea((com.spire.presentation.packages.sprxhea)((((com.spire.presentation.packages.spresea)(recoveredValue162)).spr_u25CF__u00A7__uFEFF__u2014_())));
                  com.spire.presentation.packages.sprxhea recoveredValue180 = this.spr_u2587__u2120_((java.awt.image.RenderedImage)(recoveredValue1), (com.spire.presentation.packages.sprxhea)(recoveredValue179));
                  com.spire.presentation.packages.sprxhea recoveredValue181 = recoveredValue180;
                  com.spire.presentation.packages.spresea recoveredValue183 = new com.spire.presentation.packages.spresea((com.spire.presentation.packages.sprxhea)(recoveredValue181), (int)(recoveredValue7), (int)(recoveredValue9));
                  com.spire.presentation.packages.spresea recoveredValue184 = recoveredValue183;
                  com.spire.presentation.packages.sprsffa recoveredValue185 = ((com.spire.presentation.packages.spresea)(recoveredValue162)).spr_u2018__u00AE__uFEFF__u2014_();
                  ((com.spire.presentation.packages.spresea)(recoveredValue183)).spr_u2510__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprsffa)(recoveredValue185));
                  com.spire.presentation.packages.sprcrfa recoveredValue187 = new com.spire.presentation.packages.sprcrfa((int)(0), (int)(0), (int)(recoveredValue7), (int)(recoveredValue9));
                  ((com.spire.presentation.packages.spresea)(recoveredValue183)).spr_u00AE__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue187), (int[])(recoveredValue12));
                  arg1[0] = recoveredValue176;
                  return (com.spire.presentation.packages.spresea)(recoveredValue184);
               }
            }
         }
      }
   }


   private int spr_u252A__u2120_(java.lang.Object arg0, int arg1) {
      com.spire.presentation.packages.sprlzia recoveredValue3 = new com.spire.presentation.packages.sprlzia((java.lang.String)((com.spire.presentation.packages.sprtno.spr_u2156__u201C_((java.lang.String)(("/\"sv}!svgq)v~?~&/wg*/p+?yt(trp/&,q\u007f*"))))));
      com.spire.presentation.packages.sprlzia recoveredValue4 = recoveredValue3;
      java.lang.Object[] recoveredValue5 = (java.lang.Object[])((java.lang.Object)(arg0));
      java.lang.Object[] recoveredValue6 = (java.lang.Object[])((java.lang.Object)(recoveredValue5));
      java.lang.Object[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = arg1;
      java.lang.Object[] recoveredValue9 = recoveredValue7;
      int recoveredValue10 = recoveredValue7.length;
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue8);
      int recoveredValue14 = (int)(recoveredValue12);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 >= recoveredValue11) {
            return (int)(recoveredValue13);
         } else {
            java.lang.Object recoveredValue17 = recoveredValue9[recoveredValue14];
            java.lang.Object[] recoveredValue18 = (java.lang.Object[])((java.lang.Object)(recoveredValue17));
            java.lang.Object[] recoveredValue19 = (java.lang.Object[])((java.lang.Object)(recoveredValue18));
            java.lang.Object[] recoveredValue20 = recoveredValue19;
            java.lang.Object recoveredValue21 = recoveredValue19[0];
            com.spire.presentation.packages.sprlzia recoveredValue22 = (com.spire.presentation.packages.sprlzia)((java.lang.Object)(recoveredValue21));
            com.spire.presentation.packages.sprlzia recoveredValue23 = recoveredValue22;
            java.lang.Object recoveredValue24 = recoveredValue20[1];
            java.lang.Integer recoveredValue25 = (java.lang.Integer)((java.lang.Object)(recoveredValue24));
            int recoveredValue26 = ((java.lang.Integer)(recoveredValue25)).intValue();
            int recoveredValue27 = recoveredValue26;
            boolean recoveredValue28 = ((com.spire.presentation.packages.sprlzia)(recoveredValue23)).equals((java.lang.Object)(recoveredValue4));
            if ((recoveredValue28 ? 1 : 0) == 0) {
               int recoveredValue29 = recoveredValue14 + (1);
               int recoveredValue30 = (int)(recoveredValue13);
               int recoveredValue31 = (int)(recoveredValue29);
               int recoveredValue32 = (int)(recoveredValue29);
               recoveredValue13 = recoveredValue30;
               recoveredValue14 = recoveredValue31;
               recoveredValue15 = recoveredValue32;
               continue looprecoveredValue16;
            } else {
               switch ((int)(recoveredValue27)) {
                  case 2: {
                  int recoveredValue33 = (int)(recoveredValue13);
                  int recoveredValue34 = (int)(5);
                  looprecoveredValue35: while (true) {
                     if (0 != 0) {
                        int recoveredValue36 = (int)(recoveredValue33);
                        int recoveredValue37 = (int)(recoveredValue34);
                        recoveredValue33 = recoveredValue36;
                        recoveredValue34 = recoveredValue37;
                        continue looprecoveredValue35;
                     } else {
                        int recoveredValue38 = recoveredValue34;
                        return (int)(recoveredValue38);
                     }
                  }
                  }
                  case 3: {
                  int recoveredValue39 = 3;
                  return (int)(recoveredValue39);
                  }
                  case 4: {
                  int recoveredValue40 = 4;
                  return (int)(recoveredValue40);
                  }
                  case 5: {
                  int recoveredValue41 = 2;
                  return (int)(recoveredValue41);
                  }
                  default: {
                  return (int)(recoveredValue13);
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprxhea spr_u2587__u2120_(java.awt.image.RenderedImage arg0, com.spire.presentation.packages.sprxhea arg1) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.RenderedImage)(arg0)).getColorModel();
      java.awt.image.ColorModel recoveredValue1 = recoveredValue0;
      java.awt.image.SampleModel recoveredValue2 = ((java.awt.image.RenderedImage)(arg0)).getSampleModel();
      java.awt.image.SampleModel recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2440__u00AE__uFEFF__u2014_();
      joinrecoveredValue5: {
if (recoveredValue4 == 1) {
         
         break joinrecoveredValue5;
      } else {
         ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2156__u00A9__uFEFF__u2014_((int)(1));
         
         break joinrecoveredValue5;
      }
      }
      java.lang.Object recoveredValue8 = null;
      int recoveredValue9 = -1;
      com.spire.presentation.packages.sprxpea recoveredValue10 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(262));
      int recoveredValue20;
      joinrecoveredValue11: {
if (recoveredValue10 == null) {
         recoveredValue20 = (int)(recoveredValue9);
         break joinrecoveredValue11;
      } else {
         int recoveredValue13 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u25A2__u00A9__uFEFF__u2014_();
         int recoveredValue14 = recoveredValue13;
         if (recoveredValue13 != 3) {
            recoveredValue20 = (int)(recoveredValue14);
            break joinrecoveredValue11;
         } else {
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue1) instanceof java.awt.image.IndexColorModel);
            if ((recoveredValue16 ? 1 : 0) != 0) {
               recoveredValue20 = (int)(recoveredValue14);
               break joinrecoveredValue11;
            } else {
               int recoveredValue18 = -1;
               recoveredValue20 = (int)(recoveredValue18);
               break joinrecoveredValue11;
            }
         }
      }
      }
      int[] recoveredValue21 = ((java.awt.image.SampleModel)(recoveredValue3)).getSampleSize();
      int[] recoveredValue22 = recoveredValue21;
      int recoveredValue23 = ((java.awt.image.SampleModel)(recoveredValue3)).getNumBands();
      int recoveredValue24 = recoveredValue23;
      int recoveredValue25 = 0;
      short[] recoveredValue38;
      int recoveredValue39;
      int recoveredValue40;
      joinrecoveredValue26: {
if (recoveredValue24 <= 1) {
         recoveredValue38 = (short[])((short[])(recoveredValue8));
recoveredValue39 = (int)(recoveredValue24);
recoveredValue40 = (int)(recoveredValue25);
         break joinrecoveredValue26;
      } else {
         if (recoveredValue1 == null) {
            recoveredValue38 = (short[])((short[])(recoveredValue8));
recoveredValue39 = (int)(recoveredValue24);
recoveredValue40 = (int)(recoveredValue25);
            break joinrecoveredValue26;
         } else {
            boolean recoveredValue29 = ((java.awt.image.ColorModel)(recoveredValue1)).hasAlpha();
            if ((recoveredValue29 ? 1 : 0) == 0) {
               recoveredValue38 = (short[])((short[])(recoveredValue8));
recoveredValue39 = (int)(recoveredValue24);
recoveredValue40 = (int)(recoveredValue25);
               break joinrecoveredValue26;
            } else {
               int recoveredValue31 = 1;
               int recoveredValue32 = recoveredValue24 + (-1);
               short[] recoveredValue33 = new short[1];
               short[] recoveredValue34 = recoveredValue33;
               boolean recoveredValue35 = ((java.awt.image.ColorModel)(recoveredValue1)).isAlphaPremultiplied();
               if ((recoveredValue35 ? 1 : 0) == 0) {
                  recoveredValue34[0] = (short)(2);
                  recoveredValue38 = (short[])(recoveredValue34);
recoveredValue39 = (int)(recoveredValue32);
recoveredValue40 = (int)(recoveredValue31);
                  break joinrecoveredValue26;
               } else {
                  recoveredValue34[0] = (short)(1);
                  recoveredValue38 = (short[])(recoveredValue34);
recoveredValue39 = (int)(recoveredValue32);
recoveredValue40 = (int)(recoveredValue31);
                  break joinrecoveredValue26;
               }
            }
         }
      }
      }
      java.lang.String recoveredValue41 = "w{aaeB|jp~";
      java.lang.String recoveredValue42 = com.spire.presentation.packages.sprrfi.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
      java.lang.Object recoveredValue43 = ((java.awt.image.RenderedImage)(arg0)).getProperty((java.lang.String)(recoveredValue42));
      java.lang.Object recoveredValue44 = recoveredValue43;
      int recoveredValue45 = 0;
      java.lang.Object recoveredValue46 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue47 = ((java.lang.Object)(recoveredValue44)).equals((java.lang.Object)(recoveredValue46));
      int recoveredValue54;
      joinrecoveredValue48: {
if ((recoveredValue47 ? 1 : 0) != 0) {
         recoveredValue54 = (int)(recoveredValue45);
         break joinrecoveredValue48;
      } else {
         java.lang.Integer recoveredValue50 = (java.lang.Integer)((java.lang.Object)(recoveredValue44));
         int recoveredValue51 = ((java.lang.Integer)(recoveredValue50)).intValue();
         int recoveredValue52 = recoveredValue51;
         recoveredValue54 = (int)(recoveredValue52);
         break joinrecoveredValue48;
      }
      }
      int recoveredValue67;
      int recoveredValue68;
      int recoveredValue69;
      joinrecoveredValue55: {
if (recoveredValue54 != 48) {
         int recoveredValue61;
         int recoveredValue62;
         joinrecoveredValue56: {
   if (recoveredValue54 != 32) {
            recoveredValue61 = (int)(recoveredValue39);
   recoveredValue62 = (int)(recoveredValue40);
            break joinrecoveredValue56;
         } else {
            int recoveredValue58 = 3;
            int recoveredValue59 = 1;
            recoveredValue61 = (int)(recoveredValue58);
   recoveredValue62 = (int)(recoveredValue59);
            break joinrecoveredValue56;
         }
         }
         recoveredValue67 = (int)(recoveredValue61);
recoveredValue68 = (int)(recoveredValue62);
recoveredValue69 = (int)(recoveredValue61);
         break joinrecoveredValue55;
      } else {
         int recoveredValue64 = 3;
         int recoveredValue65 = 0;
         recoveredValue67 = (int)(recoveredValue64);
recoveredValue68 = (int)(recoveredValue65);
recoveredValue69 = (int)(recoveredValue64);
         break joinrecoveredValue55;
      }
      }
      int recoveredValue222;
      int recoveredValue223;
      joinrecoveredValue70: {
if (recoveredValue69 != 3) {
         int recoveredValue71 = ((java.awt.image.SampleModel)(recoveredValue3)).getNumBands();
         int recoveredValue215;
         int recoveredValue216;
         joinrecoveredValue72: {
   if (recoveredValue71 != 1) {
            int recoveredValue88;
            joinrecoveredValue73: {
      if (recoveredValue1 == null) {
               int recoveredValue74 = 1;
               recoveredValue88 = (int)(recoveredValue74);
               break joinrecoveredValue73;
            } else {
               java.awt.color.ColorSpace recoveredValue76 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
               int recoveredValue77 = ((java.awt.color.ColorSpace)(recoveredValue76)).getType();
               switch ((int)(recoveredValue77)) {
                  case 1: {
                  int recoveredValue78 = (int)(8);
                  looprecoveredValue79: while (true) {
                     int recoveredValue80 = recoveredValue78;
                     recoveredValue88 = (int)(recoveredValue80);
                     break joinrecoveredValue73;
                  }
                  }
                  case 3: {
                  int recoveredValue82 = 6;
                  recoveredValue88 = (int)(recoveredValue82);
                  break joinrecoveredValue73;
                  }
                  case 9: {
                  int recoveredValue84 = 5;
                  recoveredValue88 = (int)(recoveredValue84);
                  break joinrecoveredValue73;
                  }
                  default: {
                  int recoveredValue86 = 1;
                  recoveredValue88 = (int)(recoveredValue86);
                  break joinrecoveredValue73;
                  }
               }
            }
            }
            if (recoveredValue20 != -1) {
               recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue88);
               break joinrecoveredValue72;
            } else {
               int recoveredValue90 = recoveredValue88;
               recoveredValue215 = (int)(recoveredValue90);
   recoveredValue216 = (int)(recoveredValue88);
               break joinrecoveredValue72;
            }
         } else {
            boolean recoveredValue92 = ((java.lang.Object)(recoveredValue1) instanceof java.awt.image.IndexColorModel);
            if ((recoveredValue92 ? 1 : 0) == 0) {
               int recoveredValue108;
               joinrecoveredValue93: {
         if (recoveredValue1 == null) {
                  int recoveredValue94 = 1;
                  recoveredValue108 = (int)(recoveredValue94);
                  break joinrecoveredValue93;
               } else {
                  java.awt.color.ColorSpace recoveredValue96 = ((java.awt.image.ColorModel)(recoveredValue1)).getColorSpace();
                  int recoveredValue97 = ((java.awt.color.ColorSpace)(recoveredValue96)).getType();
                  switch ((int)(recoveredValue97)) {
                     case 1: {
                     int recoveredValue98 = (int)(8);
                     looprecoveredValue99: while (true) {
                        int recoveredValue100 = recoveredValue98;
                        recoveredValue108 = (int)(recoveredValue100);
                        break joinrecoveredValue93;
                     }
                     }
                     case 3: {
                     int recoveredValue102 = 6;
                     recoveredValue108 = (int)(recoveredValue102);
                     break joinrecoveredValue93;
                     }
                     case 9: {
                     int recoveredValue104 = 5;
                     recoveredValue108 = (int)(recoveredValue104);
                     break joinrecoveredValue93;
                     }
                     default: {
                     int recoveredValue106 = 1;
                     recoveredValue108 = (int)(recoveredValue106);
                     break joinrecoveredValue93;
                     }
                  }
               }
               }
               if (recoveredValue20 != -1) {
                  recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue108);
                  break joinrecoveredValue72;
               } else {
                  int recoveredValue110 = recoveredValue108;
                  recoveredValue215 = (int)(recoveredValue110);
   recoveredValue216 = (int)(recoveredValue108);
                  break joinrecoveredValue72;
               }
            } else {
               java.awt.image.IndexColorModel recoveredValue112 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue1));
               java.awt.image.IndexColorModel recoveredValue113 = recoveredValue112;
               int recoveredValue114 = ((java.awt.image.IndexColorModel)(recoveredValue112)).getRed((int)(0));
               int recoveredValue115 = recoveredValue114;
               int recoveredValue116 = ((java.awt.image.IndexColorModel)(recoveredValue112)).getRed((int)(1));
               int recoveredValue117 = recoveredValue116;
               int recoveredValue118 = ((java.awt.image.IndexColorModel)(recoveredValue112)).getMapSize();
               if (recoveredValue118 != 2) {
                  int recoveredValue119 = 3;
                  int recoveredValue120 = 3;
                  recoveredValue215 = (int)(recoveredValue119);
   recoveredValue216 = (int)(recoveredValue120);
                  break joinrecoveredValue72;
               } else {
                  int recoveredValue122 = ((java.awt.image.IndexColorModel)(recoveredValue113)).getGreen((int)(0));
                  if (recoveredValue115 != recoveredValue122) {
                     int recoveredValue123 = 3;
                     int recoveredValue124 = 3;
                     recoveredValue215 = (int)(recoveredValue123);
   recoveredValue216 = (int)(recoveredValue124);
                     break joinrecoveredValue72;
                  } else {
                     int recoveredValue126 = ((java.awt.image.IndexColorModel)(recoveredValue113)).getBlue((int)(0));
                     if (recoveredValue115 != recoveredValue126) {
                        int recoveredValue127 = 3;
                        int recoveredValue128 = 3;
                        recoveredValue215 = (int)(recoveredValue127);
   recoveredValue216 = (int)(recoveredValue128);
                        break joinrecoveredValue72;
                     } else {
                        int recoveredValue130 = ((java.awt.image.IndexColorModel)(recoveredValue113)).getGreen((int)(1));
                        if (recoveredValue117 != recoveredValue130) {
                           int recoveredValue131 = 3;
                           int recoveredValue132 = 3;
                           recoveredValue215 = (int)(recoveredValue131);
   recoveredValue216 = (int)(recoveredValue132);
                           break joinrecoveredValue72;
                        } else {
                           int recoveredValue134 = ((java.awt.image.IndexColorModel)(recoveredValue113)).getBlue((int)(1));
                           if (recoveredValue117 != recoveredValue134) {
                              int recoveredValue135 = 3;
                              int recoveredValue136 = 3;
                              recoveredValue215 = (int)(recoveredValue135);
   recoveredValue216 = (int)(recoveredValue136);
                              break joinrecoveredValue72;
                           } else {
                              if (recoveredValue115 == 0) {
                                 if (recoveredValue117 == 0) {
                                    if (recoveredValue115 == recoveredValue117) {
                                       int recoveredValue138 = 3;
                                       int recoveredValue139 = 3;
                                       recoveredValue215 = (int)(recoveredValue138);
   recoveredValue216 = (int)(recoveredValue139);
                                       break joinrecoveredValue72;
                                    } else {
                                       int recoveredValue146;
                                       joinrecoveredValue141: {
                                 if (recoveredValue115 != 0) {
                                          int recoveredValue142 = 0;
                                          recoveredValue146 = (int)(recoveredValue142);
                                          break joinrecoveredValue141;
                                       } else {
                                          int recoveredValue144 = 1;
                                          recoveredValue146 = (int)(recoveredValue144);
                                          break joinrecoveredValue141;
                                       }
                                       }
                                       if (recoveredValue20 == 1) {
                                          recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue146);
                                          break joinrecoveredValue72;
                                       } else {
                                          if (recoveredValue20 == 0) {
                                             recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue146);
                                             break joinrecoveredValue72;
                                          } else {
                                             int recoveredValue152;
                                             joinrecoveredValue149: {
                                       if (recoveredValue115 != 0) {
                                                recoveredValue152 = (int)(0);
                                                break joinrecoveredValue149;
                                             } else {
                                                recoveredValue152 = (int)(1);
                                                break joinrecoveredValue149;
                                             }
                                             }
                                             int recoveredValue153 = recoveredValue152;
                                             recoveredValue215 = (int)(recoveredValue153);
   recoveredValue216 = (int)(recoveredValue146);
                                             break joinrecoveredValue72;
                                          }
                                       }
                                    }
                                 } else {
                                    if (recoveredValue117 != 255) {
                                       int recoveredValue155 = 3;
                                       int recoveredValue156 = 3;
                                       recoveredValue215 = (int)(recoveredValue155);
   recoveredValue216 = (int)(recoveredValue156);
                                       break joinrecoveredValue72;
                                    } else {
                                       if (recoveredValue115 == recoveredValue117) {
                                          int recoveredValue158 = 3;
                                          int recoveredValue159 = 3;
                                          recoveredValue215 = (int)(recoveredValue158);
   recoveredValue216 = (int)(recoveredValue159);
                                          break joinrecoveredValue72;
                                       } else {
                                          int recoveredValue166;
                                          joinrecoveredValue161: {
                                    if (recoveredValue115 != 0) {
                                             int recoveredValue162 = 0;
                                             recoveredValue166 = (int)(recoveredValue162);
                                             break joinrecoveredValue161;
                                          } else {
                                             int recoveredValue164 = 1;
                                             recoveredValue166 = (int)(recoveredValue164);
                                             break joinrecoveredValue161;
                                          }
                                          }
                                          if (recoveredValue20 == 1) {
                                             recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue166);
                                             break joinrecoveredValue72;
                                          } else {
                                             if (recoveredValue20 == 0) {
                                                recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue166);
                                                break joinrecoveredValue72;
                                             } else {
                                                int recoveredValue172;
                                                joinrecoveredValue169: {
                                          if (recoveredValue115 != 0) {
                                                   recoveredValue172 = (int)(0);
                                                   break joinrecoveredValue169;
                                                } else {
                                                   recoveredValue172 = (int)(1);
                                                   break joinrecoveredValue169;
                                                }
                                                }
                                                int recoveredValue173 = recoveredValue172;
                                                recoveredValue215 = (int)(recoveredValue173);
   recoveredValue216 = (int)(recoveredValue166);
                                                break joinrecoveredValue72;
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue115 != 255) {
                                    int recoveredValue175 = 3;
                                    int recoveredValue176 = 3;
                                    recoveredValue215 = (int)(recoveredValue175);
   recoveredValue216 = (int)(recoveredValue176);
                                    break joinrecoveredValue72;
                                 } else {
                                    if (recoveredValue117 == 0) {
                                       if (recoveredValue115 == recoveredValue117) {
                                          int recoveredValue178 = 3;
                                          int recoveredValue179 = 3;
                                          recoveredValue215 = (int)(recoveredValue178);
   recoveredValue216 = (int)(recoveredValue179);
                                          break joinrecoveredValue72;
                                       } else {
                                          int recoveredValue186;
                                          joinrecoveredValue181: {
                                    if (recoveredValue115 != 0) {
                                             int recoveredValue182 = 0;
                                             recoveredValue186 = (int)(recoveredValue182);
                                             break joinrecoveredValue181;
                                          } else {
                                             int recoveredValue184 = 1;
                                             recoveredValue186 = (int)(recoveredValue184);
                                             break joinrecoveredValue181;
                                          }
                                          }
                                          if (recoveredValue20 == 1) {
                                             recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue186);
                                             break joinrecoveredValue72;
                                          } else {
                                             if (recoveredValue20 == 0) {
                                                recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue186);
                                                break joinrecoveredValue72;
                                             } else {
                                                int recoveredValue192;
                                                joinrecoveredValue189: {
                                          if (recoveredValue115 != 0) {
                                                   recoveredValue192 = (int)(0);
                                                   break joinrecoveredValue189;
                                                } else {
                                                   recoveredValue192 = (int)(1);
                                                   break joinrecoveredValue189;
                                                }
                                                }
                                                int recoveredValue193 = recoveredValue192;
                                                recoveredValue215 = (int)(recoveredValue193);
   recoveredValue216 = (int)(recoveredValue186);
                                                break joinrecoveredValue72;
                                             }
                                          }
                                       }
                                    } else {
                                       if (recoveredValue117 != 255) {
                                          int recoveredValue195 = 3;
                                          int recoveredValue196 = 3;
                                          recoveredValue215 = (int)(recoveredValue195);
   recoveredValue216 = (int)(recoveredValue196);
                                          break joinrecoveredValue72;
                                       } else {
                                          if (recoveredValue115 == recoveredValue117) {
                                             int recoveredValue198 = 3;
                                             int recoveredValue199 = 3;
                                             recoveredValue215 = (int)(recoveredValue198);
   recoveredValue216 = (int)(recoveredValue199);
                                             break joinrecoveredValue72;
                                          } else {
                                             int recoveredValue206;
                                             joinrecoveredValue201: {
                                       if (recoveredValue115 != 0) {
                                                int recoveredValue202 = 0;
                                                recoveredValue206 = (int)(recoveredValue202);
                                                break joinrecoveredValue201;
                                             } else {
                                                int recoveredValue204 = 1;
                                                recoveredValue206 = (int)(recoveredValue204);
                                                break joinrecoveredValue201;
                                             }
                                             }
                                             if (recoveredValue20 == 1) {
                                                recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue206);
                                                break joinrecoveredValue72;
                                             } else {
                                                if (recoveredValue20 == 0) {
                                                   recoveredValue215 = (int)(recoveredValue20);
   recoveredValue216 = (int)(recoveredValue206);
                                                   break joinrecoveredValue72;
                                                } else {
                                                   int recoveredValue212;
                                                   joinrecoveredValue209: {
                                             if (recoveredValue115 != 0) {
                                                      recoveredValue212 = (int)(0);
                                                      break joinrecoveredValue209;
                                                   } else {
                                                      recoveredValue212 = (int)(1);
                                                      break joinrecoveredValue209;
                                                   }
                                                   }
                                                   int recoveredValue213 = recoveredValue212;
                                                   recoveredValue215 = (int)(recoveredValue213);
   recoveredValue216 = (int)(recoveredValue206);
                                                   break joinrecoveredValue72;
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
         }
         }
         recoveredValue222 = (int)(recoveredValue215);
recoveredValue223 = (int)(recoveredValue216);
         break joinrecoveredValue70;
      } else {
         int recoveredValue218 = 2;
         if (recoveredValue20 != -1) {
            recoveredValue222 = (int)(recoveredValue20);
recoveredValue223 = (int)(recoveredValue218);
            break joinrecoveredValue70;
         } else {
            int recoveredValue220 = 2;
            recoveredValue222 = (int)(recoveredValue220);
recoveredValue223 = (int)(recoveredValue218);
            break joinrecoveredValue70;
         }
      }
      }
      ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u258E__u00A9__uFEFF__u2014_((int)(recoveredValue222));
      java.lang.String recoveredValue224 = "w$q%v/`\u001as8s'w>w8a";
      java.lang.String recoveredValue225 = com.spire.presentation.packages.sprtno.spr_u2156__u201C_((java.lang.String)(recoveredValue224));
      java.lang.Object recoveredValue226 = ((java.awt.image.RenderedImage)(arg0)).getProperty((java.lang.String)(recoveredValue225));
      java.lang.Object recoveredValue227 = recoveredValue226;
      java.lang.Object recoveredValue228 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue229 = ((java.lang.Object)(recoveredValue226)).equals((java.lang.Object)(recoveredValue228));
      joinrecoveredValue230: {
if ((recoveredValue229 ? 1 : 0) != 0) {
         
         break joinrecoveredValue230;
      } else {
         int recoveredValue232 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
         int recoveredValue233 = this.spr_u252A__u2120_((java.lang.Object)(recoveredValue227), (int)(recoveredValue232));
         int recoveredValue234 = recoveredValue233;
         ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u215E__u2517_((int)(recoveredValue233));
         
         break joinrecoveredValue230;
      }
      }
      int recoveredValue236 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2536__u00A9__uFEFF__u2014_();
      int recoveredValue237 = recoveredValue236;
      int recoveredValue238 = recoveredValue22[0];
      int recoveredValue246;
      joinrecoveredValue239: {
if (recoveredValue238 != 8) {
         int recoveredValue240 = 1;
         ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232E__u00AE__uFEFF__u2014_((int)(recoveredValue240));
         recoveredValue246 = (int)(recoveredValue240);
         break joinrecoveredValue239;
      } else {
         if (recoveredValue237 == 1) {
            recoveredValue246 = (int)(recoveredValue237);
            break joinrecoveredValue239;
         } else {
            if (recoveredValue237 == 2) {
               recoveredValue246 = (int)(recoveredValue237);
               break joinrecoveredValue239;
            } else {
               int recoveredValue244 = 1;
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232E__u00AE__uFEFF__u2014_((int)(recoveredValue244));
               recoveredValue246 = (int)(recoveredValue244);
               break joinrecoveredValue239;
            }
         }
      }
      }
      int recoveredValue247 = 0;
      int recoveredValue277;
      int recoveredValue278;
      joinrecoveredValue248: {
if (recoveredValue67 != 3) {
         recoveredValue277 = (int)(recoveredValue247);
recoveredValue278 = (int)(recoveredValue247);
         break joinrecoveredValue248;
      } else {
         int recoveredValue250 = recoveredValue22[0];
         if (recoveredValue250 != 8) {
            recoveredValue277 = (int)(recoveredValue247);
recoveredValue278 = (int)(recoveredValue247);
            break joinrecoveredValue248;
         } else {
            int recoveredValue252 = recoveredValue22[1];
            if (recoveredValue252 != 8) {
               recoveredValue277 = (int)(recoveredValue247);
recoveredValue278 = (int)(recoveredValue247);
               break joinrecoveredValue248;
            } else {
               int recoveredValue254 = recoveredValue22[2];
               if (recoveredValue254 != 8) {
                  recoveredValue277 = (int)(recoveredValue247);
recoveredValue278 = (int)(recoveredValue247);
                  break joinrecoveredValue248;
               } else {
                  com.spire.presentation.packages.sprxpea recoveredValue256 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(34665));
                  if (recoveredValue256 == null) {
                     recoveredValue277 = (int)(recoveredValue247);
recoveredValue278 = (int)(recoveredValue247);
                     break joinrecoveredValue248;
                  } else {
                     int recoveredValue258 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                     if (recoveredValue258 != 1) {
                        int recoveredValue259 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                        int recoveredValue264;
                        joinrecoveredValue260: {
                  if (recoveredValue259 != 6) {
                           recoveredValue264 = (int)(recoveredValue247);
                           break joinrecoveredValue260;
                        } else {
                           int recoveredValue262 = 1;
                           recoveredValue264 = (int)(recoveredValue262);
                           break joinrecoveredValue260;
                        }
                        }
                        recoveredValue277 = (int)(recoveredValue264);
recoveredValue278 = (int)(recoveredValue264);
                        break joinrecoveredValue248;
                     } else {
                        if (recoveredValue222 == 2) {
                           int recoveredValue266 = 1;
                           recoveredValue277 = (int)(recoveredValue266);
recoveredValue278 = (int)(1);
                           break joinrecoveredValue248;
                        } else {
                           if (recoveredValue222 != 6) {
                              int recoveredValue268 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                              int recoveredValue273;
                              joinrecoveredValue269: {
                        if (recoveredValue268 != 6) {
                                 recoveredValue273 = (int)(recoveredValue247);
                                 break joinrecoveredValue269;
                              } else {
                                 int recoveredValue271 = 1;
                                 recoveredValue273 = (int)(recoveredValue271);
                                 break joinrecoveredValue269;
                              }
                              }
                              recoveredValue277 = (int)(recoveredValue273);
recoveredValue278 = (int)(recoveredValue273);
                              break joinrecoveredValue248;
                           } else {
                              int recoveredValue275 = 1;
                              recoveredValue277 = (int)(recoveredValue275);
recoveredValue278 = (int)(1);
                              break joinrecoveredValue248;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
      }
      int recoveredValue284;
      joinrecoveredValue279: {
if (recoveredValue278 == 0) {
         recoveredValue284 = (int)(0);
         break joinrecoveredValue279;
      } else {
         int recoveredValue281 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
         if (recoveredValue281 != 6) {
            recoveredValue284 = (int)(0);
            break joinrecoveredValue279;
         } else {
            recoveredValue284 = (int)(1);
            break joinrecoveredValue279;
         }
      }
      }
      int recoveredValue285 = recoveredValue284;
      int recoveredValue286 = (recoveredValue67 + recoveredValue68);
      int[] recoveredValue287 = new int[recoveredValue286];
      int[] recoveredValue288 = recoveredValue287;
      int recoveredValue289 = 0;
      int recoveredValue290 = 0;
      int recoveredValue292 = (int)(recoveredValue289);
      int recoveredValue293 = (int)(recoveredValue290);
      int recoveredValue294 = (int)(0);
      int recoveredValue304;
      int recoveredValue305;
      loopExitrecoveredValue291: {
looprecoveredValue295: while (true) {
         if (recoveredValue294 >= recoveredValue67) {
            recoveredValue304 = (int)(recoveredValue292);
recoveredValue305 = (int)(recoveredValue293);
            break loopExitrecoveredValue291;
         } else {
            int recoveredValue297 = recoveredValue293 + (1);
            int recoveredValue298 = recoveredValue22[recoveredValue293];
            int recoveredValue299 = java.lang.Math.max((int)(recoveredValue292), (int)(recoveredValue298));
            int recoveredValue300 = recoveredValue299;
            int recoveredValue301 = (int)(recoveredValue300);
            int recoveredValue302 = (int)(recoveredValue297);
            int recoveredValue303 = (int)(recoveredValue297);
            recoveredValue292 = recoveredValue301;
            recoveredValue293 = recoveredValue302;
            recoveredValue294 = recoveredValue303;
            continue looprecoveredValue295;
         }
      }
      }
      int recoveredValue339;
      joinrecoveredValue306: {
if (recoveredValue304 != 3) {
         if (recoveredValue304 <= 4) {
            if (recoveredValue304 <= 8) {
               int recoveredValue311;
               joinrecoveredValue307: {
         if (recoveredValue304 <= 16) {
                  recoveredValue311 = (int)(recoveredValue304);
                  break joinrecoveredValue307;
               } else {
                  int recoveredValue309 = 32;
                  recoveredValue311 = (int)(recoveredValue309);
                  break joinrecoveredValue307;
               }
               }
               recoveredValue339 = (int)(recoveredValue311);
               break joinrecoveredValue306;
            } else {
               if (recoveredValue304 >= 16) {
                  int recoveredValue317;
                  joinrecoveredValue313: {
            if (recoveredValue304 <= 16) {
                     recoveredValue317 = (int)(recoveredValue304);
                     break joinrecoveredValue313;
                  } else {
                     int recoveredValue315 = 32;
                     recoveredValue317 = (int)(recoveredValue315);
                     break joinrecoveredValue313;
                  }
                  }
                  recoveredValue339 = (int)(recoveredValue317);
                  break joinrecoveredValue306;
               } else {
                  int recoveredValue319 = 16;
                  recoveredValue339 = (int)(recoveredValue319);
                  break joinrecoveredValue306;
               }
            }
         } else {
            if (recoveredValue304 >= 8) {
               if (recoveredValue304 <= 8) {
                  int recoveredValue325;
                  joinrecoveredValue321: {
            if (recoveredValue304 <= 16) {
                     recoveredValue325 = (int)(recoveredValue304);
                     break joinrecoveredValue321;
                  } else {
                     int recoveredValue323 = 32;
                     recoveredValue325 = (int)(recoveredValue323);
                     break joinrecoveredValue321;
                  }
                  }
                  recoveredValue339 = (int)(recoveredValue325);
                  break joinrecoveredValue306;
               } else {
                  if (recoveredValue304 >= 16) {
                     int recoveredValue331;
                     joinrecoveredValue327: {
               if (recoveredValue304 <= 16) {
                        recoveredValue331 = (int)(recoveredValue304);
                        break joinrecoveredValue327;
                     } else {
                        int recoveredValue329 = 32;
                        recoveredValue331 = (int)(recoveredValue329);
                        break joinrecoveredValue327;
                     }
                     }
                     recoveredValue339 = (int)(recoveredValue331);
                     break joinrecoveredValue306;
                  } else {
                     int recoveredValue333 = 16;
                     recoveredValue339 = (int)(recoveredValue333);
                     break joinrecoveredValue306;
                  }
               }
            } else {
               int recoveredValue335 = 8;
               recoveredValue339 = (int)(recoveredValue335);
               break joinrecoveredValue306;
            }
         }
      } else {
         int recoveredValue337 = 4;
         recoveredValue339 = (int)(recoveredValue337);
         break joinrecoveredValue306;
      }
      }
      int recoveredValue340 = recoveredValue288.length;
      int recoveredValue346;
      joinrecoveredValue341: {
if (recoveredValue340 != 3) {
         recoveredValue346 = (int)(recoveredValue339);
         break joinrecoveredValue341;
      } else {
         if (recoveredValue339 != 16) {
            recoveredValue346 = (int)(recoveredValue339);
            break joinrecoveredValue341;
         } else {
            int recoveredValue344 = 8;
            recoveredValue346 = (int)(recoveredValue344);
            break joinrecoveredValue341;
         }
      }
      }
      int recoveredValue347 = recoveredValue288.length;
      int recoveredValue353;
      joinrecoveredValue348: {
if (recoveredValue347 != 4) {
         recoveredValue353 = (int)(recoveredValue346);
         break joinrecoveredValue348;
      } else {
         if (recoveredValue346 != 16) {
            recoveredValue353 = (int)(recoveredValue346);
            break joinrecoveredValue348;
         } else {
            int recoveredValue351 = 8;
            recoveredValue353 = (int)(recoveredValue351);
            break joinrecoveredValue348;
         }
      }
      }
      int recoveredValue354 = 0;
      int recoveredValue356 = (int)(recoveredValue354);
      int recoveredValue357 = (int)(0);
      int recoveredValue365;
      loopExitrecoveredValue355: {
looprecoveredValue358: while (true) {
         int recoveredValue359 = recoveredValue288.length;
         if (recoveredValue357 >= recoveredValue359) {
            recoveredValue365 = (int)(recoveredValue356);
            break loopExitrecoveredValue355;
         } else {
            short recoveredValue361 = (short)(recoveredValue353);
            int recoveredValue362 = recoveredValue356 + (1);
            recoveredValue288[recoveredValue356] = recoveredValue361;
            int recoveredValue363 = (int)(recoveredValue362);
            int recoveredValue364 = (int)(recoveredValue362);
            recoveredValue356 = recoveredValue363;
            recoveredValue357 = recoveredValue364;
            continue looprecoveredValue358;
         }
      }
      }
      int[] recoveredValue394;
      joinrecoveredValue366: {
if (recoveredValue222 == 1) {
         int recoveredValue367 = recoveredValue288.length;
         if (recoveredValue367 != 4) {
            recoveredValue394 = (int[])(recoveredValue288);
            break joinrecoveredValue366;
         } else {
            int recoveredValue369 = recoveredValue288[0];
            if (recoveredValue369 != 8) {
               recoveredValue394 = (int[])(recoveredValue288);
               break joinrecoveredValue366;
            } else {
               int recoveredValue371 = recoveredValue288[1];
               if (recoveredValue371 != 8) {
                  recoveredValue394 = (int[])(recoveredValue288);
                  break joinrecoveredValue366;
               } else {
                  int recoveredValue373 = recoveredValue288[2];
                  if (recoveredValue373 != 8) {
                     recoveredValue394 = (int[])(recoveredValue288);
                     break joinrecoveredValue366;
                  } else {
                     int recoveredValue375 = recoveredValue288[3];
                     if (recoveredValue375 != 8) {
                        recoveredValue394 = (int[])(recoveredValue288);
                        break joinrecoveredValue366;
                     } else {
                        int[] recoveredValue377 = new int[1];
                        recoveredValue377[0] = 16;
                        int[] recoveredValue378 = recoveredValue377;
                        recoveredValue394 = (int[])(recoveredValue378);
                        break joinrecoveredValue366;
                     }
                  }
               }
            }
         }
      } else {
         if (recoveredValue222 != 0) {
            recoveredValue394 = (int[])(recoveredValue288);
            break joinrecoveredValue366;
         } else {
            int recoveredValue381 = recoveredValue288.length;
            if (recoveredValue381 != 4) {
               recoveredValue394 = (int[])(recoveredValue288);
               break joinrecoveredValue366;
            } else {
               int recoveredValue383 = recoveredValue288[0];
               if (recoveredValue383 != 8) {
                  recoveredValue394 = (int[])(recoveredValue288);
                  break joinrecoveredValue366;
               } else {
                  int recoveredValue385 = recoveredValue288[1];
                  if (recoveredValue385 != 8) {
                     recoveredValue394 = (int[])(recoveredValue288);
                     break joinrecoveredValue366;
                  } else {
                     int recoveredValue387 = recoveredValue288[2];
                     if (recoveredValue387 != 8) {
                        recoveredValue394 = (int[])(recoveredValue288);
                        break joinrecoveredValue366;
                     } else {
                        int recoveredValue389 = recoveredValue288[3];
                        if (recoveredValue389 != 8) {
                           recoveredValue394 = (int[])(recoveredValue288);
                           break joinrecoveredValue366;
                        } else {
                           int[] recoveredValue391 = new int[1];
                           recoveredValue391[0] = 16;
                           int[] recoveredValue392 = recoveredValue391;
                           recoveredValue394 = (int[])(recoveredValue392);
                           break joinrecoveredValue366;
                        }
                     }
                  }
               }
            }
         }
      }
      }
      int recoveredValue395 = recoveredValue394.length;
      joinrecoveredValue396: {
if (recoveredValue395 != 1) {
         ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2122__u00A9__uFEFF__u2014_((int[])(recoveredValue394));
         
         break joinrecoveredValue396;
      } else {
         int recoveredValue398 = recoveredValue394[0];
         if (recoveredValue398 == 1) {
            int[] recoveredValue399 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u215A__u250A_();
            int[] recoveredValue400 = recoveredValue399;
            joinrecoveredValue401: {
      if (recoveredValue399 == null) {
               boolean recoveredValue402 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(258));
               
               break joinrecoveredValue401;
            } else {
               int recoveredValue404 = recoveredValue400.length;
               if (recoveredValue404 != 1) {
                  boolean recoveredValue405 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(258));
                  
                  break joinrecoveredValue401;
               } else {
                  int recoveredValue407 = recoveredValue400[0];
                  if (recoveredValue407 == 1) {
                     
                     break joinrecoveredValue401;
                  } else {
                     boolean recoveredValue409 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(258));
                     
                     break joinrecoveredValue401;
                  }
               }
            }
            }
            
            break joinrecoveredValue396;
         } else {
            ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2122__u00A9__uFEFF__u2014_((int[])(recoveredValue394));
            
            break joinrecoveredValue396;
         }
      }
      }
      com.spire.presentation.packages.sprxpea recoveredValue413 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(339));
      com.spire.presentation.packages.sprxpea recoveredValue414 = recoveredValue413;
      java.lang.Object recoveredValue415 = null;
      if (recoveredValue414 != null) {
         int[] recoveredValue416 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2580__u00AE__uFEFF__u2014_();
         int[] recoveredValue417 = recoveredValue416;
         joinrecoveredValue418: {
   if (recoveredValue38 == null) {
            boolean recoveredValue419 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(338));
            
            break joinrecoveredValue418;
         } else {
            short recoveredValue421 = recoveredValue38[0];
            ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2521__u00AE__uFEFF__u2014_((int)(recoveredValue421));
            
            break joinrecoveredValue418;
         }
         }
         ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2122__u00A9__uFEFF__u2014_((int[])(recoveredValue394));
         if (recoveredValue222 != 3) {
            boolean recoveredValue423 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
            com.spire.presentation.packages.sprxpea recoveredValue424 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
            com.spire.presentation.packages.sprxpea recoveredValue425 = recoveredValue424;
            com.spire.presentation.packages.sprxpea recoveredValue426 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
            com.spire.presentation.packages.sprxpea recoveredValue427 = recoveredValue426;
            joinrecoveredValue428: {
      if (recoveredValue425 != null) {
               if (recoveredValue425 != null) {
                  joinrecoveredValue429: {
            if (recoveredValue425 == null) {
                     
                     break joinrecoveredValue429;
                  } else {
                     if (recoveredValue427 != null) {
                        
                        break joinrecoveredValue429;
                     } else {
                        com.spire.presentation.packages.sprovea recoveredValue432 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue432));
                        
                        break joinrecoveredValue429;
                     }
                  }
                  }
                  
                  break joinrecoveredValue428;
               } else {
                  if (recoveredValue427 == null) {
                     joinrecoveredValue435: {
               if (recoveredValue425 == null) {
                        
                        break joinrecoveredValue435;
                     } else {
                        if (recoveredValue427 != null) {
                           
                           break joinrecoveredValue435;
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue438 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue438));
                           
                           break joinrecoveredValue435;
                        }
                     }
                     }
                     
                     break joinrecoveredValue428;
                  } else {
                     com.spire.presentation.packages.sprovea recoveredValue441 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue441));
                     
                     break joinrecoveredValue428;
                  }
               }
            } else {
               if (recoveredValue427 != null) {
                  if (recoveredValue425 != null) {
                     joinrecoveredValue443: {
               if (recoveredValue425 == null) {
                        
                        break joinrecoveredValue443;
                     } else {
                        if (recoveredValue427 != null) {
                           
                           break joinrecoveredValue443;
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue446 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue446));
                           
                           break joinrecoveredValue443;
                        }
                     }
                     }
                     
                     break joinrecoveredValue428;
                  } else {
                     if (recoveredValue427 == null) {
                        joinrecoveredValue449: {
                  if (recoveredValue425 == null) {
                           
                           break joinrecoveredValue449;
                        } else {
                           if (recoveredValue427 != null) {
                              
                              break joinrecoveredValue449;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue452 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue452));
                              
                              break joinrecoveredValue449;
                           }
                        }
                        }
                        
                        break joinrecoveredValue428;
                     } else {
                        com.spire.presentation.packages.sprovea recoveredValue455 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue455));
                        
                        break joinrecoveredValue428;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprxpea recoveredValue457 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                  com.spire.presentation.packages.sprxpea recoveredValue458 = recoveredValue457;
                  com.spire.presentation.packages.sprovea[] recoveredValue459 = new com.spire.presentation.packages.sprovea[1];
                  com.spire.presentation.packages.sprovea[] recoveredValue460 = recoveredValue459;
                  joinrecoveredValue461: {
            if (recoveredValue458 != null) {
                     int recoveredValue462 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                     int recoveredValue463 = recoveredValue462;
                     int recoveredValue464 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                     int recoveredValue465 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                     int recoveredValue466 = java.lang.Math.max((int)(recoveredValue464), (int)(recoveredValue465));
                     int recoveredValue467 = recoveredValue466;
                     switch ((int)(recoveredValue463)) {
                        case 2: {
                        com.spire.presentation.packages.sprovea[] recoveredValue468 = (com.spire.presentation.packages.sprovea[])(recoveredValue460);
                        looprecoveredValue469: while (true) {
                           com.spire.presentation.packages.sprovea recoveredValue472 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue467))), (long)(4L));
                           ((java.lang.Object[])(recoveredValue468))[0] = recoveredValue472;
                           
                           break joinrecoveredValue461;
                        }
                        }
                        case 3: {
                        com.spire.presentation.packages.sprovea recoveredValue479 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue467))))))))), (long)(1016L));
                        ((java.lang.Object[])(recoveredValue460))[0] = recoveredValue479;
                        
                        break joinrecoveredValue461;
                        }
                        default: {
                        com.spire.presentation.packages.sprovea recoveredValue482 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                        ((java.lang.Object[])(recoveredValue460))[0] = recoveredValue482;
                        
                        break joinrecoveredValue461;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpea recoveredValue484 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                     if (recoveredValue484 != null) {
                        int recoveredValue485 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                        int recoveredValue486 = recoveredValue485;
                        int recoveredValue487 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                        int recoveredValue488 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                        int recoveredValue489 = java.lang.Math.max((int)(recoveredValue487), (int)(recoveredValue488));
                        int recoveredValue490 = recoveredValue489;
                        switch ((int)(recoveredValue486)) {
                           case 2: {
                           com.spire.presentation.packages.sprovea[] recoveredValue491 = (com.spire.presentation.packages.sprovea[])(recoveredValue460);
                           looprecoveredValue492: while (true) {
                              com.spire.presentation.packages.sprovea recoveredValue495 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue490))), (long)(4L));
                              ((java.lang.Object[])(recoveredValue491))[0] = recoveredValue495;
                              
                              break joinrecoveredValue461;
                           }
                           }
                           case 3: {
                           com.spire.presentation.packages.sprovea recoveredValue502 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue490))))))))), (long)(1016L));
                           ((java.lang.Object[])(recoveredValue460))[0] = recoveredValue502;
                           
                           break joinrecoveredValue461;
                           }
                           default: {
                           com.spire.presentation.packages.sprovea recoveredValue505 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                           ((java.lang.Object[])(recoveredValue460))[0] = recoveredValue505;
                           
                           break joinrecoveredValue461;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprxpea recoveredValue507 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                        if (recoveredValue507 != null) {
                           int recoveredValue508 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                           int recoveredValue509 = recoveredValue508;
                           int recoveredValue510 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                           int recoveredValue511 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                           int recoveredValue512 = java.lang.Math.max((int)(recoveredValue510), (int)(recoveredValue511));
                           int recoveredValue513 = recoveredValue512;
                           switch ((int)(recoveredValue509)) {
                              case 2: {
                              com.spire.presentation.packages.sprovea[] recoveredValue514 = (com.spire.presentation.packages.sprovea[])(recoveredValue460);
                              looprecoveredValue515: while (true) {
                                 com.spire.presentation.packages.sprovea recoveredValue518 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue513))), (long)(4L));
                                 ((java.lang.Object[])(recoveredValue514))[0] = recoveredValue518;
                                 
                                 break joinrecoveredValue461;
                              }
                              }
                              case 3: {
                              com.spire.presentation.packages.sprovea recoveredValue525 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue513))))))))), (long)(1016L));
                              ((java.lang.Object[])(recoveredValue460))[0] = recoveredValue525;
                              
                              break joinrecoveredValue461;
                              }
                              default: {
                              com.spire.presentation.packages.sprovea recoveredValue528 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                              ((java.lang.Object[])(recoveredValue460))[0] = recoveredValue528;
                              
                              break joinrecoveredValue461;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue531 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                           ((java.lang.Object[])(recoveredValue460))[0] = recoveredValue531;
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                           
                           break joinrecoveredValue461;
                        }
                     }
                  }
                  }
                  com.spire.presentation.packages.sprovea recoveredValue533 = recoveredValue460[0];
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue533));
                  com.spire.presentation.packages.sprovea recoveredValue534 = recoveredValue460[0];
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue534));
                  
                  break joinrecoveredValue428;
               }
            }
            }
            int recoveredValue536 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
            int recoveredValue537 = recoveredValue536;
            long recoveredValue538 = (long)(recoveredValue537);
            ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue538));
            int recoveredValue539 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
            int recoveredValue540 = recoveredValue539;
            long recoveredValue541 = (long)(recoveredValue539);
            ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue541));
            com.spire.presentation.packages.sprxpea recoveredValue542 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
            long recoveredValue564;
            long recoveredValue565;
            joinrecoveredValue543: {
      if (recoveredValue542 == null) {
               int recoveredValue544 = (recoveredValue67 + recoveredValue68);
               int recoveredValue545 = (recoveredValue353 * recoveredValue544);
               int recoveredValue546 = recoveredValue545;
               int recoveredValue547 = (recoveredValue545 * recoveredValue537);
               int recoveredValue548 = (recoveredValue547 + 7);
               int recoveredValue549 = (recoveredValue548 / 8);
               int recoveredValue550 = recoveredValue549;
               int recoveredValue551 = (8192 / recoveredValue550);
               int recoveredValue552 = java.lang.Math.max((int)(recoveredValue551), (int)(1));
               int recoveredValue553 = java.lang.Math.max((int)(recoveredValue552), (int)(8));
               long recoveredValue554 = (long)(recoveredValue553);
               long recoveredValue555 = recoveredValue554;
               recoveredValue564 = (long)(recoveredValue555);
      recoveredValue565 = (long)(recoveredValue555);
               break joinrecoveredValue543;
            } else {
               long recoveredValue557 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
               long recoveredValue558 = recoveredValue557;
               int recoveredValue559 = (recoveredValue557 > 0L ? 1 : recoveredValue557 == 0L ? 0 : -1);
               if (recoveredValue559 >= 0) {
                  recoveredValue564 = (long)(recoveredValue558);
      recoveredValue565 = (long)(recoveredValue558);
                  break joinrecoveredValue543;
               } else {
                  long recoveredValue561 = (long)(recoveredValue540);
                  long recoveredValue562 = recoveredValue561;
                  recoveredValue564 = (long)(recoveredValue562);
      recoveredValue565 = (long)(recoveredValue561);
                  break joinrecoveredValue543;
               }
            }
            }
            long recoveredValue566 = (long)(recoveredValue540);
            long recoveredValue567 = java.lang.Math.min((long)(recoveredValue565), (long)(recoveredValue566));
            long recoveredValue568 = recoveredValue567;
            int recoveredValue569 = 0;
            int recoveredValue570 = recoveredValue537;
            int recoveredValue571 = (int)(recoveredValue568);
            int recoveredValue572 = recoveredValue571;
            int recoveredValue573 = 0;
            int recoveredValue574 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
            long recoveredValue650;
            int recoveredValue651;
            int recoveredValue652;
            joinrecoveredValue575: {
      if (recoveredValue574 != 7) {
               if (recoveredValue285 == 0) {
                  int recoveredValue598;
                  int recoveredValue599;
                  joinrecoveredValue576: {
            if (recoveredValue573 == 0) {
                     recoveredValue598 = (int)(recoveredValue570);
            recoveredValue599 = (int)(recoveredValue572);
                     break joinrecoveredValue576;
                  } else {
                     int recoveredValue578 = (recoveredValue570 % 16);
                     int recoveredValue579 = recoveredValue578;
                     int recoveredValue588;
                     joinrecoveredValue580: {
               if (recoveredValue578 == 0) {
                        recoveredValue588 = (int)(recoveredValue570);
                        break joinrecoveredValue580;
                     } else {
                        int recoveredValue582 = (recoveredValue570 + 8);
                        int recoveredValue583 = (recoveredValue582 / 16);
                        int recoveredValue584 = (16 * recoveredValue583);
                        int recoveredValue585 = java.lang.Math.max((int)(recoveredValue584), (int)(16));
                        int recoveredValue586 = recoveredValue585;
                        recoveredValue588 = (int)(recoveredValue586);
                        break joinrecoveredValue580;
                     }
                     }
                     int recoveredValue589 = (recoveredValue572 % 16);
                     int recoveredValue590 = recoveredValue589;
                     if (recoveredValue589 == 0) {
                        recoveredValue598 = (int)(recoveredValue588);
            recoveredValue599 = (int)(recoveredValue572);
                        break joinrecoveredValue576;
                     } else {
                        int recoveredValue592 = (recoveredValue572 + 8);
                        int recoveredValue593 = (recoveredValue592 / 16);
                        int recoveredValue594 = (16 * recoveredValue593);
                        int recoveredValue595 = java.lang.Math.max((int)(recoveredValue594), (int)(16));
                        int recoveredValue596 = recoveredValue595;
                        recoveredValue598 = (int)(recoveredValue588);
            recoveredValue599 = (int)(recoveredValue596);
                        break joinrecoveredValue576;
                     }
                  }
                  }
                  recoveredValue650 = (long)(recoveredValue568);
      recoveredValue651 = (int)(recoveredValue598);
      recoveredValue652 = (int)(recoveredValue599);
                  break joinrecoveredValue575;
               } else {
                  int recoveredValue601 = recoveredValue537;
                  int recoveredValue602 = recoveredValue540;
                  recoveredValue650 = (long)(recoveredValue568);
      recoveredValue651 = (int)(recoveredValue601);
      recoveredValue652 = (int)(recoveredValue602);
                  break joinrecoveredValue575;
               }
            } else {
               int recoveredValue611;
               int recoveredValue612;
               joinrecoveredValue604: {
         if (recoveredValue67 != 1) {
                  int recoveredValue605 = 2;
                  int recoveredValue606 = 2;
                  recoveredValue611 = (int)(recoveredValue606);
         recoveredValue612 = (int)(recoveredValue605);
                  break joinrecoveredValue604;
               } else {
                  int recoveredValue608 = 1;
                  int recoveredValue609 = 1;
                  recoveredValue611 = (int)(recoveredValue609);
         recoveredValue612 = (int)(recoveredValue608);
                  break joinrecoveredValue604;
               }
               }
               long recoveredValue646;
               int recoveredValue647;
               int recoveredValue648;
               joinrecoveredValue613: {
         if (recoveredValue573 == 0) {
                  long recoveredValue614 = (long)(recoveredValue540);
                  int recoveredValue615 = (recoveredValue568 > recoveredValue614 ? 1 : recoveredValue568 == recoveredValue614 ? 0 : -1);
                  if (recoveredValue615 >= 0) {
                     recoveredValue646 = (long)(recoveredValue568);
         recoveredValue647 = (int)(recoveredValue570);
         recoveredValue648 = (int)(recoveredValue572);
                     break joinrecoveredValue613;
                  } else {
                     int recoveredValue617 = java.lang.Math.max((int)(recoveredValue611), (int)(recoveredValue612));
                     int recoveredValue618 = (8 * recoveredValue617);
                     int recoveredValue619 = recoveredValue618;
                     int recoveredValue620 = (recoveredValue619 / 2);
                     int recoveredValue621 = (recoveredValue572 + recoveredValue620);
                     int recoveredValue622 = (recoveredValue621 / recoveredValue619);
                     int recoveredValue623 = (recoveredValue619 * recoveredValue622);
                     int recoveredValue624 = java.lang.Math.max((int)(recoveredValue623), (int)(recoveredValue619));
                     int recoveredValue625 = recoveredValue624;
                     long recoveredValue626 = (long)(recoveredValue624);
                     long recoveredValue627 = recoveredValue626;
                     recoveredValue646 = (long)(recoveredValue627);
         recoveredValue647 = (int)(recoveredValue570);
         recoveredValue648 = (int)(recoveredValue625);
                     break joinrecoveredValue613;
                  }
               } else {
                  int recoveredValue629 = (8 * recoveredValue611);
                  int recoveredValue630 = recoveredValue629;
                  int recoveredValue631 = (8 * recoveredValue612);
                  int recoveredValue632 = recoveredValue631;
                  int recoveredValue633 = (recoveredValue630 / 2);
                  int recoveredValue634 = (recoveredValue570 + recoveredValue633);
                  int recoveredValue635 = (recoveredValue634 / recoveredValue630);
                  int recoveredValue636 = (recoveredValue630 * recoveredValue635);
                  int recoveredValue637 = java.lang.Math.max((int)(recoveredValue636), (int)(recoveredValue630));
                  int recoveredValue638 = recoveredValue637;
                  int recoveredValue639 = (recoveredValue632 / 2);
                  int recoveredValue640 = (recoveredValue572 + recoveredValue639);
                  int recoveredValue641 = (recoveredValue640 / recoveredValue632);
                  int recoveredValue642 = (recoveredValue632 * recoveredValue641);
                  int recoveredValue643 = java.lang.Math.max((int)(recoveredValue642), (int)(recoveredValue632));
                  int recoveredValue644 = recoveredValue643;
                  recoveredValue646 = (long)(recoveredValue568);
         recoveredValue647 = (int)(recoveredValue638);
         recoveredValue648 = (int)(recoveredValue644);
                  break joinrecoveredValue613;
               }
               }
               recoveredValue650 = (long)(recoveredValue646);
      recoveredValue651 = (int)(recoveredValue647);
      recoveredValue652 = (int)(recoveredValue648);
               break joinrecoveredValue575;
            }
            }
            int recoveredValue653 = (recoveredValue537 + recoveredValue651);
            int recoveredValue654 = (recoveredValue653 - 1);
            int recoveredValue655 = (recoveredValue654 / recoveredValue651);
            int recoveredValue656 = recoveredValue655;
            int recoveredValue657 = (recoveredValue540 + recoveredValue652);
            int recoveredValue658 = (recoveredValue657 - 1);
            int recoveredValue659 = (recoveredValue658 / recoveredValue652);
            int recoveredValue660 = recoveredValue659;
            joinrecoveredValue661: {
      if (recoveredValue573 != 0) {
               
               break joinrecoveredValue661;
            } else {
               boolean recoveredValue663 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
               boolean recoveredValue664 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
               boolean recoveredValue665 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
               boolean recoveredValue666 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue650));
               long[] recoveredValue667 = new long[1];
               long recoveredValue668 = (long)(recoveredValue660);
               recoveredValue667[0] = recoveredValue668;
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue667));
               long[] recoveredValue669 = new long[1];
               long recoveredValue670 = (long)(recoveredValue660);
               recoveredValue669[0] = recoveredValue670;
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue669));
               
               break joinrecoveredValue661;
            }
            }
            return (com.spire.presentation.packages.sprxhea)(arg1);
         } else {
            boolean recoveredValue672 = ((java.lang.Object)(recoveredValue1) instanceof java.awt.image.IndexColorModel);
            if ((recoveredValue672 ? 1 : 0) == 0) {
               boolean recoveredValue673 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
               com.spire.presentation.packages.sprxpea recoveredValue674 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
               com.spire.presentation.packages.sprxpea recoveredValue675 = recoveredValue674;
               com.spire.presentation.packages.sprxpea recoveredValue676 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
               com.spire.presentation.packages.sprxpea recoveredValue677 = recoveredValue676;
               joinrecoveredValue678: {
         if (recoveredValue675 != null) {
                  if (recoveredValue675 != null) {
                     joinrecoveredValue679: {
               if (recoveredValue675 == null) {
                        
                        break joinrecoveredValue679;
                     } else {
                        if (recoveredValue677 != null) {
                           
                           break joinrecoveredValue679;
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue682 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue682));
                           
                           break joinrecoveredValue679;
                        }
                     }
                     }
                     
                     break joinrecoveredValue678;
                  } else {
                     if (recoveredValue677 == null) {
                        joinrecoveredValue685: {
                  if (recoveredValue675 == null) {
                           
                           break joinrecoveredValue685;
                        } else {
                           if (recoveredValue677 != null) {
                              
                              break joinrecoveredValue685;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue688 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue688));
                              
                              break joinrecoveredValue685;
                           }
                        }
                        }
                        
                        break joinrecoveredValue678;
                     } else {
                        com.spire.presentation.packages.sprovea recoveredValue691 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue691));
                        
                        break joinrecoveredValue678;
                     }
                  }
               } else {
                  if (recoveredValue677 != null) {
                     if (recoveredValue675 != null) {
                        joinrecoveredValue693: {
                  if (recoveredValue675 == null) {
                           
                           break joinrecoveredValue693;
                        } else {
                           if (recoveredValue677 != null) {
                              
                              break joinrecoveredValue693;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue696 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue696));
                              
                              break joinrecoveredValue693;
                           }
                        }
                        }
                        
                        break joinrecoveredValue678;
                     } else {
                        if (recoveredValue677 == null) {
                           joinrecoveredValue699: {
                     if (recoveredValue675 == null) {
                              
                              break joinrecoveredValue699;
                           } else {
                              if (recoveredValue677 != null) {
                                 
                                 break joinrecoveredValue699;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue702 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue702));
                                 
                                 break joinrecoveredValue699;
                              }
                           }
                           }
                           
                           break joinrecoveredValue678;
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue705 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue705));
                           
                           break joinrecoveredValue678;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpea recoveredValue707 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                     com.spire.presentation.packages.sprxpea recoveredValue708 = recoveredValue707;
                     com.spire.presentation.packages.sprovea[] recoveredValue709 = new com.spire.presentation.packages.sprovea[1];
                     com.spire.presentation.packages.sprovea[] recoveredValue710 = recoveredValue709;
                     joinrecoveredValue711: {
               if (recoveredValue708 != null) {
                        int recoveredValue712 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                        int recoveredValue713 = recoveredValue712;
                        int recoveredValue714 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                        int recoveredValue715 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                        int recoveredValue716 = java.lang.Math.max((int)(recoveredValue714), (int)(recoveredValue715));
                        int recoveredValue717 = recoveredValue716;
                        switch ((int)(recoveredValue713)) {
                           case 2: {
                           com.spire.presentation.packages.sprovea[] recoveredValue718 = (com.spire.presentation.packages.sprovea[])(recoveredValue710);
                           looprecoveredValue719: while (true) {
                              com.spire.presentation.packages.sprovea recoveredValue722 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue717))), (long)(4L));
                              ((java.lang.Object[])(recoveredValue718))[0] = recoveredValue722;
                              
                              break joinrecoveredValue711;
                           }
                           }
                           case 3: {
                           com.spire.presentation.packages.sprovea recoveredValue729 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue717))))))))), (long)(1016L));
                           ((java.lang.Object[])(recoveredValue710))[0] = recoveredValue729;
                           
                           break joinrecoveredValue711;
                           }
                           default: {
                           com.spire.presentation.packages.sprovea recoveredValue732 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                           ((java.lang.Object[])(recoveredValue710))[0] = recoveredValue732;
                           
                           break joinrecoveredValue711;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprxpea recoveredValue734 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                        if (recoveredValue734 != null) {
                           int recoveredValue735 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                           int recoveredValue736 = recoveredValue735;
                           int recoveredValue737 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                           int recoveredValue738 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                           int recoveredValue739 = java.lang.Math.max((int)(recoveredValue737), (int)(recoveredValue738));
                           int recoveredValue740 = recoveredValue739;
                           switch ((int)(recoveredValue736)) {
                              case 2: {
                              com.spire.presentation.packages.sprovea[] recoveredValue741 = (com.spire.presentation.packages.sprovea[])(recoveredValue710);
                              looprecoveredValue742: while (true) {
                                 com.spire.presentation.packages.sprovea recoveredValue745 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue740))), (long)(4L));
                                 ((java.lang.Object[])(recoveredValue741))[0] = recoveredValue745;
                                 
                                 break joinrecoveredValue711;
                              }
                              }
                              case 3: {
                              com.spire.presentation.packages.sprovea recoveredValue752 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue740))))))))), (long)(1016L));
                              ((java.lang.Object[])(recoveredValue710))[0] = recoveredValue752;
                              
                              break joinrecoveredValue711;
                              }
                              default: {
                              com.spire.presentation.packages.sprovea recoveredValue755 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                              ((java.lang.Object[])(recoveredValue710))[0] = recoveredValue755;
                              
                              break joinrecoveredValue711;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprxpea recoveredValue757 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                           if (recoveredValue757 != null) {
                              int recoveredValue758 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                              int recoveredValue759 = recoveredValue758;
                              int recoveredValue760 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                              int recoveredValue761 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                              int recoveredValue762 = java.lang.Math.max((int)(recoveredValue760), (int)(recoveredValue761));
                              int recoveredValue763 = recoveredValue762;
                              switch ((int)(recoveredValue759)) {
                                 case 2: {
                                 com.spire.presentation.packages.sprovea[] recoveredValue764 = (com.spire.presentation.packages.sprovea[])(recoveredValue710);
                                 looprecoveredValue765: while (true) {
                                    com.spire.presentation.packages.sprovea recoveredValue768 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue763))), (long)(4L));
                                    ((java.lang.Object[])(recoveredValue764))[0] = recoveredValue768;
                                    
                                    break joinrecoveredValue711;
                                 }
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprovea recoveredValue775 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue763))))))))), (long)(1016L));
                                 ((java.lang.Object[])(recoveredValue710))[0] = recoveredValue775;
                                 
                                 break joinrecoveredValue711;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprovea recoveredValue778 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                 ((java.lang.Object[])(recoveredValue710))[0] = recoveredValue778;
                                 
                                 break joinrecoveredValue711;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue781 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                              ((java.lang.Object[])(recoveredValue710))[0] = recoveredValue781;
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                              
                              break joinrecoveredValue711;
                           }
                        }
                     }
                     }
                     com.spire.presentation.packages.sprovea recoveredValue783 = recoveredValue710[0];
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue783));
                     com.spire.presentation.packages.sprovea recoveredValue784 = recoveredValue710[0];
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue784));
                     
                     break joinrecoveredValue678;
                  }
               }
               }
               int recoveredValue786 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
               int recoveredValue787 = recoveredValue786;
               long recoveredValue788 = (long)(recoveredValue787);
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue788));
               int recoveredValue789 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
               int recoveredValue790 = recoveredValue789;
               long recoveredValue791 = (long)(recoveredValue789);
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue791));
               com.spire.presentation.packages.sprxpea recoveredValue792 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
               long recoveredValue814;
               long recoveredValue815;
               joinrecoveredValue793: {
         if (recoveredValue792 == null) {
                  int recoveredValue794 = (recoveredValue67 + recoveredValue68);
                  int recoveredValue795 = (recoveredValue353 * recoveredValue794);
                  int recoveredValue796 = recoveredValue795;
                  int recoveredValue797 = (recoveredValue795 * recoveredValue787);
                  int recoveredValue798 = (recoveredValue797 + 7);
                  int recoveredValue799 = (recoveredValue798 / 8);
                  int recoveredValue800 = recoveredValue799;
                  int recoveredValue801 = (8192 / recoveredValue800);
                  int recoveredValue802 = java.lang.Math.max((int)(recoveredValue801), (int)(1));
                  int recoveredValue803 = java.lang.Math.max((int)(recoveredValue802), (int)(8));
                  long recoveredValue804 = (long)(recoveredValue803);
                  long recoveredValue805 = recoveredValue804;
                  recoveredValue814 = (long)(recoveredValue805);
         recoveredValue815 = (long)(recoveredValue805);
                  break joinrecoveredValue793;
               } else {
                  long recoveredValue807 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                  long recoveredValue808 = recoveredValue807;
                  int recoveredValue809 = (recoveredValue807 > 0L ? 1 : recoveredValue807 == 0L ? 0 : -1);
                  if (recoveredValue809 >= 0) {
                     recoveredValue814 = (long)(recoveredValue808);
         recoveredValue815 = (long)(recoveredValue808);
                     break joinrecoveredValue793;
                  } else {
                     long recoveredValue811 = (long)(recoveredValue790);
                     long recoveredValue812 = recoveredValue811;
                     recoveredValue814 = (long)(recoveredValue812);
         recoveredValue815 = (long)(recoveredValue811);
                     break joinrecoveredValue793;
                  }
               }
               }
               long recoveredValue816 = (long)(recoveredValue790);
               long recoveredValue817 = java.lang.Math.min((long)(recoveredValue815), (long)(recoveredValue816));
               long recoveredValue818 = recoveredValue817;
               int recoveredValue819 = 0;
               int recoveredValue820 = recoveredValue787;
               int recoveredValue821 = (int)(recoveredValue818);
               int recoveredValue822 = recoveredValue821;
               int recoveredValue823 = 0;
               int recoveredValue824 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
               long recoveredValue900;
               int recoveredValue901;
               int recoveredValue902;
               joinrecoveredValue825: {
         if (recoveredValue824 != 7) {
                  if (recoveredValue285 == 0) {
                     int recoveredValue848;
                     int recoveredValue849;
                     joinrecoveredValue826: {
               if (recoveredValue823 == 0) {
                        recoveredValue848 = (int)(recoveredValue820);
               recoveredValue849 = (int)(recoveredValue822);
                        break joinrecoveredValue826;
                     } else {
                        int recoveredValue828 = (recoveredValue820 % 16);
                        int recoveredValue829 = recoveredValue828;
                        int recoveredValue838;
                        joinrecoveredValue830: {
                  if (recoveredValue828 == 0) {
                           recoveredValue838 = (int)(recoveredValue820);
                           break joinrecoveredValue830;
                        } else {
                           int recoveredValue832 = (recoveredValue820 + 8);
                           int recoveredValue833 = (recoveredValue832 / 16);
                           int recoveredValue834 = (16 * recoveredValue833);
                           int recoveredValue835 = java.lang.Math.max((int)(recoveredValue834), (int)(16));
                           int recoveredValue836 = recoveredValue835;
                           recoveredValue838 = (int)(recoveredValue836);
                           break joinrecoveredValue830;
                        }
                        }
                        int recoveredValue839 = (recoveredValue822 % 16);
                        int recoveredValue840 = recoveredValue839;
                        if (recoveredValue839 == 0) {
                           recoveredValue848 = (int)(recoveredValue838);
               recoveredValue849 = (int)(recoveredValue822);
                           break joinrecoveredValue826;
                        } else {
                           int recoveredValue842 = (recoveredValue822 + 8);
                           int recoveredValue843 = (recoveredValue842 / 16);
                           int recoveredValue844 = (16 * recoveredValue843);
                           int recoveredValue845 = java.lang.Math.max((int)(recoveredValue844), (int)(16));
                           int recoveredValue846 = recoveredValue845;
                           recoveredValue848 = (int)(recoveredValue838);
               recoveredValue849 = (int)(recoveredValue846);
                           break joinrecoveredValue826;
                        }
                     }
                     }
                     recoveredValue900 = (long)(recoveredValue818);
         recoveredValue901 = (int)(recoveredValue848);
         recoveredValue902 = (int)(recoveredValue849);
                     break joinrecoveredValue825;
                  } else {
                     int recoveredValue851 = recoveredValue787;
                     int recoveredValue852 = recoveredValue790;
                     recoveredValue900 = (long)(recoveredValue818);
         recoveredValue901 = (int)(recoveredValue851);
         recoveredValue902 = (int)(recoveredValue852);
                     break joinrecoveredValue825;
                  }
               } else {
                  int recoveredValue861;
                  int recoveredValue862;
                  joinrecoveredValue854: {
            if (recoveredValue67 != 1) {
                     int recoveredValue855 = 2;
                     int recoveredValue856 = 2;
                     recoveredValue861 = (int)(recoveredValue856);
            recoveredValue862 = (int)(recoveredValue855);
                     break joinrecoveredValue854;
                  } else {
                     int recoveredValue858 = 1;
                     int recoveredValue859 = 1;
                     recoveredValue861 = (int)(recoveredValue859);
            recoveredValue862 = (int)(recoveredValue858);
                     break joinrecoveredValue854;
                  }
                  }
                  long recoveredValue896;
                  int recoveredValue897;
                  int recoveredValue898;
                  joinrecoveredValue863: {
            if (recoveredValue823 == 0) {
                     long recoveredValue864 = (long)(recoveredValue790);
                     int recoveredValue865 = (recoveredValue818 > recoveredValue864 ? 1 : recoveredValue818 == recoveredValue864 ? 0 : -1);
                     if (recoveredValue865 >= 0) {
                        recoveredValue896 = (long)(recoveredValue818);
            recoveredValue897 = (int)(recoveredValue820);
            recoveredValue898 = (int)(recoveredValue822);
                        break joinrecoveredValue863;
                     } else {
                        int recoveredValue867 = java.lang.Math.max((int)(recoveredValue861), (int)(recoveredValue862));
                        int recoveredValue868 = (8 * recoveredValue867);
                        int recoveredValue869 = recoveredValue868;
                        int recoveredValue870 = (recoveredValue869 / 2);
                        int recoveredValue871 = (recoveredValue822 + recoveredValue870);
                        int recoveredValue872 = (recoveredValue871 / recoveredValue869);
                        int recoveredValue873 = (recoveredValue869 * recoveredValue872);
                        int recoveredValue874 = java.lang.Math.max((int)(recoveredValue873), (int)(recoveredValue869));
                        int recoveredValue875 = recoveredValue874;
                        long recoveredValue876 = (long)(recoveredValue874);
                        long recoveredValue877 = recoveredValue876;
                        recoveredValue896 = (long)(recoveredValue877);
            recoveredValue897 = (int)(recoveredValue820);
            recoveredValue898 = (int)(recoveredValue875);
                        break joinrecoveredValue863;
                     }
                  } else {
                     int recoveredValue879 = (8 * recoveredValue861);
                     int recoveredValue880 = recoveredValue879;
                     int recoveredValue881 = (8 * recoveredValue862);
                     int recoveredValue882 = recoveredValue881;
                     int recoveredValue883 = (recoveredValue880 / 2);
                     int recoveredValue884 = (recoveredValue820 + recoveredValue883);
                     int recoveredValue885 = (recoveredValue884 / recoveredValue880);
                     int recoveredValue886 = (recoveredValue880 * recoveredValue885);
                     int recoveredValue887 = java.lang.Math.max((int)(recoveredValue886), (int)(recoveredValue880));
                     int recoveredValue888 = recoveredValue887;
                     int recoveredValue889 = (recoveredValue882 / 2);
                     int recoveredValue890 = (recoveredValue822 + recoveredValue889);
                     int recoveredValue891 = (recoveredValue890 / recoveredValue882);
                     int recoveredValue892 = (recoveredValue882 * recoveredValue891);
                     int recoveredValue893 = java.lang.Math.max((int)(recoveredValue892), (int)(recoveredValue882));
                     int recoveredValue894 = recoveredValue893;
                     recoveredValue896 = (long)(recoveredValue818);
            recoveredValue897 = (int)(recoveredValue888);
            recoveredValue898 = (int)(recoveredValue894);
                     break joinrecoveredValue863;
                  }
                  }
                  recoveredValue900 = (long)(recoveredValue896);
         recoveredValue901 = (int)(recoveredValue897);
         recoveredValue902 = (int)(recoveredValue898);
                  break joinrecoveredValue825;
               }
               }
               int recoveredValue903 = (recoveredValue787 + recoveredValue901);
               int recoveredValue904 = (recoveredValue903 - 1);
               int recoveredValue905 = (recoveredValue904 / recoveredValue901);
               int recoveredValue906 = recoveredValue905;
               int recoveredValue907 = (recoveredValue790 + recoveredValue902);
               int recoveredValue908 = (recoveredValue907 - 1);
               int recoveredValue909 = (recoveredValue908 / recoveredValue902);
               int recoveredValue910 = recoveredValue909;
               joinrecoveredValue911: {
         if (recoveredValue823 != 0) {
                  
                  break joinrecoveredValue911;
               } else {
                  boolean recoveredValue913 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                  boolean recoveredValue914 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                  boolean recoveredValue915 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                  boolean recoveredValue916 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue900));
                  long[] recoveredValue917 = new long[1];
                  long recoveredValue918 = (long)(recoveredValue910);
                  recoveredValue917[0] = recoveredValue918;
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue917));
                  long[] recoveredValue919 = new long[1];
                  long recoveredValue920 = (long)(recoveredValue910);
                  recoveredValue919[0] = recoveredValue920;
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue919));
                  
                  break joinrecoveredValue911;
               }
               }
               return (com.spire.presentation.packages.sprxhea)(arg1);
            } else {
               int recoveredValue922 = recoveredValue394[0];
               int recoveredValue923 = (1 << recoveredValue922);
               int recoveredValue924 = (3 * recoveredValue923);
               int[] recoveredValue925 = new int[recoveredValue924];
               int[] recoveredValue926 = recoveredValue925;
               java.awt.image.IndexColorModel recoveredValue927 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue1));
               java.awt.image.IndexColorModel recoveredValue928 = recoveredValue927;
               int recoveredValue929 = recoveredValue394[0];
               int recoveredValue930 = (1 << recoveredValue929);
               int recoveredValue931 = recoveredValue930;
               int recoveredValue932 = ((java.awt.image.IndexColorModel)(recoveredValue928)).getMapSize();
               int recoveredValue933 = java.lang.Math.min((int)(recoveredValue930), (int)(recoveredValue932));
               int recoveredValue934 = recoveredValue933;
               int recoveredValue935 = 0;
               int recoveredValue937 = (int)(recoveredValue935);
               int recoveredValue938 = (int)(0);
               int recoveredValue956;
               loopExitrecoveredValue936: {
         looprecoveredValue939: while (true) {
                  if (recoveredValue938 >= recoveredValue934) {
                     recoveredValue956 = (int)(recoveredValue937);
                     break loopExitrecoveredValue936;
                  } else {
                     int recoveredValue941 = ((java.awt.image.IndexColorModel)(recoveredValue928)).getRed((int)(recoveredValue937));
                     int recoveredValue942 = (recoveredValue941 * 65535);
                     int recoveredValue943 = (recoveredValue942 / 255);
                     recoveredValue926[recoveredValue937] = recoveredValue943;
                     int recoveredValue944 = (recoveredValue931 + recoveredValue937);
                     int recoveredValue945 = ((java.awt.image.IndexColorModel)(recoveredValue928)).getGreen((int)(recoveredValue937));
                     int recoveredValue946 = (recoveredValue945 * 65535);
                     int recoveredValue947 = (recoveredValue946 / 255);
                     recoveredValue926[recoveredValue944] = recoveredValue947;
                     int recoveredValue948 = (2 * recoveredValue931);
                     int recoveredValue949 = (recoveredValue948 + recoveredValue937);
                     int recoveredValue950 = ((java.awt.image.IndexColorModel)(recoveredValue928)).getBlue((int)(recoveredValue937));
                     int recoveredValue951 = (recoveredValue950 * 65535);
                     int recoveredValue952 = (recoveredValue951 / 255);
                     int recoveredValue953 = recoveredValue937 + (1);
                     recoveredValue926[recoveredValue949] = recoveredValue952;
                     int recoveredValue954 = (int)(recoveredValue953);
                     int recoveredValue955 = (int)(recoveredValue953);
                     recoveredValue937 = recoveredValue954;
                     recoveredValue938 = recoveredValue955;
                     continue looprecoveredValue939;
                  }
               }
               }
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2539__u00A9__uFEFF__u2014_((int[])(recoveredValue926));
               com.spire.presentation.packages.sprxpea recoveredValue957 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
               com.spire.presentation.packages.sprxpea recoveredValue958 = recoveredValue957;
               com.spire.presentation.packages.sprxpea recoveredValue959 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
               com.spire.presentation.packages.sprxpea recoveredValue960 = recoveredValue959;
               joinrecoveredValue961: {
         if (recoveredValue958 != null) {
                  if (recoveredValue958 != null) {
                     joinrecoveredValue962: {
               if (recoveredValue958 == null) {
                        
                        break joinrecoveredValue962;
                     } else {
                        if (recoveredValue960 != null) {
                           
                           break joinrecoveredValue962;
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue965 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue965));
                           
                           break joinrecoveredValue962;
                        }
                     }
                     }
                     
                     break joinrecoveredValue961;
                  } else {
                     if (recoveredValue960 == null) {
                        joinrecoveredValue968: {
                  if (recoveredValue958 == null) {
                           
                           break joinrecoveredValue968;
                        } else {
                           if (recoveredValue960 != null) {
                              
                              break joinrecoveredValue968;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue971 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue971));
                              
                              break joinrecoveredValue968;
                           }
                        }
                        }
                        
                        break joinrecoveredValue961;
                     } else {
                        com.spire.presentation.packages.sprovea recoveredValue974 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue974));
                        
                        break joinrecoveredValue961;
                     }
                  }
               } else {
                  if (recoveredValue960 != null) {
                     if (recoveredValue958 != null) {
                        joinrecoveredValue976: {
                  if (recoveredValue958 == null) {
                           
                           break joinrecoveredValue976;
                        } else {
                           if (recoveredValue960 != null) {
                              
                              break joinrecoveredValue976;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue979 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue979));
                              
                              break joinrecoveredValue976;
                           }
                        }
                        }
                        
                        break joinrecoveredValue961;
                     } else {
                        if (recoveredValue960 == null) {
                           joinrecoveredValue982: {
                     if (recoveredValue958 == null) {
                              
                              break joinrecoveredValue982;
                           } else {
                              if (recoveredValue960 != null) {
                                 
                                 break joinrecoveredValue982;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue985 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue985));
                                 
                                 break joinrecoveredValue982;
                              }
                           }
                           }
                           
                           break joinrecoveredValue961;
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue988 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue988));
                           
                           break joinrecoveredValue961;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpea recoveredValue990 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                     com.spire.presentation.packages.sprxpea recoveredValue991 = recoveredValue990;
                     com.spire.presentation.packages.sprovea[] recoveredValue992 = new com.spire.presentation.packages.sprovea[1];
                     com.spire.presentation.packages.sprovea[] recoveredValue993 = recoveredValue992;
                     joinrecoveredValue994: {
               if (recoveredValue991 != null) {
                        int recoveredValue995 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                        int recoveredValue996 = recoveredValue995;
                        int recoveredValue997 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                        int recoveredValue998 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                        int recoveredValue999 = java.lang.Math.max((int)(recoveredValue997), (int)(recoveredValue998));
                        int recoveredValue1000 = recoveredValue999;
                        switch ((int)(recoveredValue996)) {
                           case 2: {
                           com.spire.presentation.packages.sprovea[] recoveredValue1001 = (com.spire.presentation.packages.sprovea[])(recoveredValue993);
                           looprecoveredValue1002: while (true) {
                              com.spire.presentation.packages.sprovea recoveredValue1005 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1000))), (long)(4L));
                              ((java.lang.Object[])(recoveredValue1001))[0] = recoveredValue1005;
                              
                              break joinrecoveredValue994;
                           }
                           }
                           case 3: {
                           com.spire.presentation.packages.sprovea recoveredValue1012 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1000))))))))), (long)(1016L));
                           ((java.lang.Object[])(recoveredValue993))[0] = recoveredValue1012;
                           
                           break joinrecoveredValue994;
                           }
                           default: {
                           com.spire.presentation.packages.sprovea recoveredValue1015 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                           ((java.lang.Object[])(recoveredValue993))[0] = recoveredValue1015;
                           
                           break joinrecoveredValue994;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprxpea recoveredValue1017 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                        if (recoveredValue1017 != null) {
                           int recoveredValue1018 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                           int recoveredValue1019 = recoveredValue1018;
                           int recoveredValue1020 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                           int recoveredValue1021 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                           int recoveredValue1022 = java.lang.Math.max((int)(recoveredValue1020), (int)(recoveredValue1021));
                           int recoveredValue1023 = recoveredValue1022;
                           switch ((int)(recoveredValue1019)) {
                              case 2: {
                              com.spire.presentation.packages.sprovea[] recoveredValue1024 = (com.spire.presentation.packages.sprovea[])(recoveredValue993);
                              looprecoveredValue1025: while (true) {
                                 com.spire.presentation.packages.sprovea recoveredValue1028 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1023))), (long)(4L));
                                 ((java.lang.Object[])(recoveredValue1024))[0] = recoveredValue1028;
                                 
                                 break joinrecoveredValue994;
                              }
                              }
                              case 3: {
                              com.spire.presentation.packages.sprovea recoveredValue1035 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1023))))))))), (long)(1016L));
                              ((java.lang.Object[])(recoveredValue993))[0] = recoveredValue1035;
                              
                              break joinrecoveredValue994;
                              }
                              default: {
                              com.spire.presentation.packages.sprovea recoveredValue1038 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                              ((java.lang.Object[])(recoveredValue993))[0] = recoveredValue1038;
                              
                              break joinrecoveredValue994;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprxpea recoveredValue1040 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                           if (recoveredValue1040 != null) {
                              int recoveredValue1041 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                              int recoveredValue1042 = recoveredValue1041;
                              int recoveredValue1043 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                              int recoveredValue1044 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                              int recoveredValue1045 = java.lang.Math.max((int)(recoveredValue1043), (int)(recoveredValue1044));
                              int recoveredValue1046 = recoveredValue1045;
                              switch ((int)(recoveredValue1042)) {
                                 case 2: {
                                 com.spire.presentation.packages.sprovea[] recoveredValue1047 = (com.spire.presentation.packages.sprovea[])(recoveredValue993);
                                 looprecoveredValue1048: while (true) {
                                    com.spire.presentation.packages.sprovea recoveredValue1051 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1046))), (long)(4L));
                                    ((java.lang.Object[])(recoveredValue1047))[0] = recoveredValue1051;
                                    
                                    break joinrecoveredValue994;
                                 }
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprovea recoveredValue1058 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1046))))))))), (long)(1016L));
                                 ((java.lang.Object[])(recoveredValue993))[0] = recoveredValue1058;
                                 
                                 break joinrecoveredValue994;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprovea recoveredValue1061 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                 ((java.lang.Object[])(recoveredValue993))[0] = recoveredValue1061;
                                 
                                 break joinrecoveredValue994;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue1064 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                              ((java.lang.Object[])(recoveredValue993))[0] = recoveredValue1064;
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                              
                              break joinrecoveredValue994;
                           }
                        }
                     }
                     }
                     com.spire.presentation.packages.sprovea recoveredValue1066 = recoveredValue993[0];
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1066));
                     com.spire.presentation.packages.sprovea recoveredValue1067 = recoveredValue993[0];
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1067));
                     
                     break joinrecoveredValue961;
                  }
               }
               }
               int recoveredValue1069 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
               int recoveredValue1070 = recoveredValue1069;
               long recoveredValue1071 = (long)(recoveredValue1070);
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue1071));
               int recoveredValue1072 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
               int recoveredValue1073 = recoveredValue1072;
               long recoveredValue1074 = (long)(recoveredValue1072);
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue1074));
               com.spire.presentation.packages.sprxpea recoveredValue1075 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
               long recoveredValue1097;
               long recoveredValue1098;
               joinrecoveredValue1076: {
         if (recoveredValue1075 == null) {
                  int recoveredValue1077 = (recoveredValue67 + recoveredValue68);
                  int recoveredValue1078 = (recoveredValue353 * recoveredValue1077);
                  int recoveredValue1079 = recoveredValue1078;
                  int recoveredValue1080 = (recoveredValue1078 * recoveredValue1070);
                  int recoveredValue1081 = (recoveredValue1080 + 7);
                  int recoveredValue1082 = (recoveredValue1081 / 8);
                  int recoveredValue1083 = recoveredValue1082;
                  int recoveredValue1084 = (8192 / recoveredValue1083);
                  int recoveredValue1085 = java.lang.Math.max((int)(recoveredValue1084), (int)(1));
                  int recoveredValue1086 = java.lang.Math.max((int)(recoveredValue1085), (int)(8));
                  long recoveredValue1087 = (long)(recoveredValue1086);
                  long recoveredValue1088 = recoveredValue1087;
                  recoveredValue1097 = (long)(recoveredValue1088);
         recoveredValue1098 = (long)(recoveredValue1088);
                  break joinrecoveredValue1076;
               } else {
                  long recoveredValue1090 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                  long recoveredValue1091 = recoveredValue1090;
                  int recoveredValue1092 = (recoveredValue1090 > 0L ? 1 : recoveredValue1090 == 0L ? 0 : -1);
                  if (recoveredValue1092 >= 0) {
                     recoveredValue1097 = (long)(recoveredValue1091);
         recoveredValue1098 = (long)(recoveredValue1091);
                     break joinrecoveredValue1076;
                  } else {
                     long recoveredValue1094 = (long)(recoveredValue1073);
                     long recoveredValue1095 = recoveredValue1094;
                     recoveredValue1097 = (long)(recoveredValue1095);
         recoveredValue1098 = (long)(recoveredValue1094);
                     break joinrecoveredValue1076;
                  }
               }
               }
               long recoveredValue1099 = (long)(recoveredValue1073);
               long recoveredValue1100 = java.lang.Math.min((long)(recoveredValue1098), (long)(recoveredValue1099));
               long recoveredValue1101 = recoveredValue1100;
               int recoveredValue1102 = 0;
               int recoveredValue1103 = recoveredValue1070;
               int recoveredValue1104 = (int)(recoveredValue1101);
               int recoveredValue1105 = recoveredValue1104;
               int recoveredValue1106 = 0;
               int recoveredValue1107 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
               long recoveredValue1183;
               int recoveredValue1184;
               int recoveredValue1185;
               joinrecoveredValue1108: {
         if (recoveredValue1107 != 7) {
                  if (recoveredValue285 == 0) {
                     int recoveredValue1131;
                     int recoveredValue1132;
                     joinrecoveredValue1109: {
               if (recoveredValue1106 == 0) {
                        recoveredValue1131 = (int)(recoveredValue1103);
               recoveredValue1132 = (int)(recoveredValue1105);
                        break joinrecoveredValue1109;
                     } else {
                        int recoveredValue1111 = (recoveredValue1103 % 16);
                        int recoveredValue1112 = recoveredValue1111;
                        int recoveredValue1121;
                        joinrecoveredValue1113: {
                  if (recoveredValue1111 == 0) {
                           recoveredValue1121 = (int)(recoveredValue1103);
                           break joinrecoveredValue1113;
                        } else {
                           int recoveredValue1115 = (recoveredValue1103 + 8);
                           int recoveredValue1116 = (recoveredValue1115 / 16);
                           int recoveredValue1117 = (16 * recoveredValue1116);
                           int recoveredValue1118 = java.lang.Math.max((int)(recoveredValue1117), (int)(16));
                           int recoveredValue1119 = recoveredValue1118;
                           recoveredValue1121 = (int)(recoveredValue1119);
                           break joinrecoveredValue1113;
                        }
                        }
                        int recoveredValue1122 = (recoveredValue1105 % 16);
                        int recoveredValue1123 = recoveredValue1122;
                        if (recoveredValue1122 == 0) {
                           recoveredValue1131 = (int)(recoveredValue1121);
               recoveredValue1132 = (int)(recoveredValue1105);
                           break joinrecoveredValue1109;
                        } else {
                           int recoveredValue1125 = (recoveredValue1105 + 8);
                           int recoveredValue1126 = (recoveredValue1125 / 16);
                           int recoveredValue1127 = (16 * recoveredValue1126);
                           int recoveredValue1128 = java.lang.Math.max((int)(recoveredValue1127), (int)(16));
                           int recoveredValue1129 = recoveredValue1128;
                           recoveredValue1131 = (int)(recoveredValue1121);
               recoveredValue1132 = (int)(recoveredValue1129);
                           break joinrecoveredValue1109;
                        }
                     }
                     }
                     recoveredValue1183 = (long)(recoveredValue1101);
         recoveredValue1184 = (int)(recoveredValue1131);
         recoveredValue1185 = (int)(recoveredValue1132);
                     break joinrecoveredValue1108;
                  } else {
                     int recoveredValue1134 = recoveredValue1070;
                     int recoveredValue1135 = recoveredValue1073;
                     recoveredValue1183 = (long)(recoveredValue1101);
         recoveredValue1184 = (int)(recoveredValue1134);
         recoveredValue1185 = (int)(recoveredValue1135);
                     break joinrecoveredValue1108;
                  }
               } else {
                  int recoveredValue1144;
                  int recoveredValue1145;
                  joinrecoveredValue1137: {
            if (recoveredValue67 != 1) {
                     int recoveredValue1138 = 2;
                     int recoveredValue1139 = 2;
                     recoveredValue1144 = (int)(recoveredValue1139);
            recoveredValue1145 = (int)(recoveredValue1138);
                     break joinrecoveredValue1137;
                  } else {
                     int recoveredValue1141 = 1;
                     int recoveredValue1142 = 1;
                     recoveredValue1144 = (int)(recoveredValue1142);
            recoveredValue1145 = (int)(recoveredValue1141);
                     break joinrecoveredValue1137;
                  }
                  }
                  long recoveredValue1179;
                  int recoveredValue1180;
                  int recoveredValue1181;
                  joinrecoveredValue1146: {
            if (recoveredValue1106 == 0) {
                     long recoveredValue1147 = (long)(recoveredValue1073);
                     int recoveredValue1148 = (recoveredValue1101 > recoveredValue1147 ? 1 : recoveredValue1101 == recoveredValue1147 ? 0 : -1);
                     if (recoveredValue1148 >= 0) {
                        recoveredValue1179 = (long)(recoveredValue1101);
            recoveredValue1180 = (int)(recoveredValue1103);
            recoveredValue1181 = (int)(recoveredValue1105);
                        break joinrecoveredValue1146;
                     } else {
                        int recoveredValue1150 = java.lang.Math.max((int)(recoveredValue1144), (int)(recoveredValue1145));
                        int recoveredValue1151 = (8 * recoveredValue1150);
                        int recoveredValue1152 = recoveredValue1151;
                        int recoveredValue1153 = (recoveredValue1152 / 2);
                        int recoveredValue1154 = (recoveredValue1105 + recoveredValue1153);
                        int recoveredValue1155 = (recoveredValue1154 / recoveredValue1152);
                        int recoveredValue1156 = (recoveredValue1152 * recoveredValue1155);
                        int recoveredValue1157 = java.lang.Math.max((int)(recoveredValue1156), (int)(recoveredValue1152));
                        int recoveredValue1158 = recoveredValue1157;
                        long recoveredValue1159 = (long)(recoveredValue1157);
                        long recoveredValue1160 = recoveredValue1159;
                        recoveredValue1179 = (long)(recoveredValue1160);
            recoveredValue1180 = (int)(recoveredValue1103);
            recoveredValue1181 = (int)(recoveredValue1158);
                        break joinrecoveredValue1146;
                     }
                  } else {
                     int recoveredValue1162 = (8 * recoveredValue1144);
                     int recoveredValue1163 = recoveredValue1162;
                     int recoveredValue1164 = (8 * recoveredValue1145);
                     int recoveredValue1165 = recoveredValue1164;
                     int recoveredValue1166 = (recoveredValue1163 / 2);
                     int recoveredValue1167 = (recoveredValue1103 + recoveredValue1166);
                     int recoveredValue1168 = (recoveredValue1167 / recoveredValue1163);
                     int recoveredValue1169 = (recoveredValue1163 * recoveredValue1168);
                     int recoveredValue1170 = java.lang.Math.max((int)(recoveredValue1169), (int)(recoveredValue1163));
                     int recoveredValue1171 = recoveredValue1170;
                     int recoveredValue1172 = (recoveredValue1165 / 2);
                     int recoveredValue1173 = (recoveredValue1105 + recoveredValue1172);
                     int recoveredValue1174 = (recoveredValue1173 / recoveredValue1165);
                     int recoveredValue1175 = (recoveredValue1165 * recoveredValue1174);
                     int recoveredValue1176 = java.lang.Math.max((int)(recoveredValue1175), (int)(recoveredValue1165));
                     int recoveredValue1177 = recoveredValue1176;
                     recoveredValue1179 = (long)(recoveredValue1101);
            recoveredValue1180 = (int)(recoveredValue1171);
            recoveredValue1181 = (int)(recoveredValue1177);
                     break joinrecoveredValue1146;
                  }
                  }
                  recoveredValue1183 = (long)(recoveredValue1179);
         recoveredValue1184 = (int)(recoveredValue1180);
         recoveredValue1185 = (int)(recoveredValue1181);
                  break joinrecoveredValue1108;
               }
               }
               int recoveredValue1186 = (recoveredValue1070 + recoveredValue1184);
               int recoveredValue1187 = (recoveredValue1186 - 1);
               int recoveredValue1188 = (recoveredValue1187 / recoveredValue1184);
               int recoveredValue1189 = recoveredValue1188;
               int recoveredValue1190 = (recoveredValue1073 + recoveredValue1185);
               int recoveredValue1191 = (recoveredValue1190 - 1);
               int recoveredValue1192 = (recoveredValue1191 / recoveredValue1185);
               int recoveredValue1193 = recoveredValue1192;
               joinrecoveredValue1194: {
         if (recoveredValue1106 != 0) {
                  
                  break joinrecoveredValue1194;
               } else {
                  boolean recoveredValue1196 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                  boolean recoveredValue1197 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                  boolean recoveredValue1198 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                  boolean recoveredValue1199 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue1183));
                  long[] recoveredValue1200 = new long[1];
                  long recoveredValue1201 = (long)(recoveredValue1193);
                  recoveredValue1200[0] = recoveredValue1201;
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue1200));
                  long[] recoveredValue1202 = new long[1];
                  long recoveredValue1203 = (long)(recoveredValue1193);
                  recoveredValue1202[0] = recoveredValue1203;
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue1202));
                  
                  break joinrecoveredValue1194;
               }
               }
               return (com.spire.presentation.packages.sprxhea)(arg1);
            }
         }
      } else {
         if (recoveredValue353 == 16) {
            int recoveredValue1205 = ((java.awt.image.SampleModel)(recoveredValue3)).getDataType();
            int recoveredValue1206 = recoveredValue1205;
            int recoveredValue1222;
            joinrecoveredValue1207: {
      if (recoveredValue353 != 16) {
               if (recoveredValue353 != 32) {
                  int recoveredValue1208 = 2;
                  recoveredValue1222 = (int)(recoveredValue1208);
                  break joinrecoveredValue1207;
               } else {
                  if (recoveredValue1206 != 4) {
                     int recoveredValue1210 = 2;
                     recoveredValue1222 = (int)(recoveredValue1210);
                     break joinrecoveredValue1207;
                  } else {
                     int recoveredValue1212 = 3;
                     recoveredValue1222 = (int)(recoveredValue1212);
                     break joinrecoveredValue1207;
                  }
               }
            } else {
               if (recoveredValue1206 != 1) {
                  if (recoveredValue353 != 32) {
                     int recoveredValue1214 = 2;
                     recoveredValue1222 = (int)(recoveredValue1214);
                     break joinrecoveredValue1207;
                  } else {
                     if (recoveredValue1206 != 4) {
                        int recoveredValue1216 = 2;
                        recoveredValue1222 = (int)(recoveredValue1216);
                        break joinrecoveredValue1207;
                     } else {
                        int recoveredValue1218 = 3;
                        recoveredValue1222 = (int)(recoveredValue1218);
                        break joinrecoveredValue1207;
                     }
                  }
               } else {
                  int recoveredValue1220 = 1;
                  recoveredValue1222 = (int)(recoveredValue1220);
                  break joinrecoveredValue1207;
               }
            }
            }
            int recoveredValue1223 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2557__u00AE__uFEFF__u2014_();
            int[] recoveredValue1224 = new int[recoveredValue1223];
            int[] recoveredValue1225 = recoveredValue1224;
            int recoveredValue1226 = 0;
            int recoveredValue1227 = (int)(recoveredValue1226);
            int recoveredValue1228 = (int)(0);
            looprecoveredValue1229: while (true) {
               int recoveredValue1230 = recoveredValue1225.length;
               if (recoveredValue1228 >= recoveredValue1230) {
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u222D__u00AE__uFEFF__u2014_((int[])(recoveredValue1225));
                  joinrecoveredValue1231: {
            if (recoveredValue38 == null) {
                     boolean recoveredValue1232 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(338));
                     
                     break joinrecoveredValue1231;
                  } else {
                     short recoveredValue1234 = recoveredValue38[0];
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2521__u00AE__uFEFF__u2014_((int)(recoveredValue1234));
                     
                     break joinrecoveredValue1231;
                  }
                  }
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2122__u00A9__uFEFF__u2014_((int[])(recoveredValue394));
                  if (recoveredValue222 != 3) {
                     boolean recoveredValue1236 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
                     com.spire.presentation.packages.sprxpea recoveredValue1237 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                     com.spire.presentation.packages.sprxpea recoveredValue1238 = recoveredValue1237;
                     com.spire.presentation.packages.sprxpea recoveredValue1239 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                     com.spire.presentation.packages.sprxpea recoveredValue1240 = recoveredValue1239;
                     joinrecoveredValue1241: {
               if (recoveredValue1238 != null) {
                        if (recoveredValue1238 != null) {
                           joinrecoveredValue1242: {
                     if (recoveredValue1238 == null) {
                              
                              break joinrecoveredValue1242;
                           } else {
                              if (recoveredValue1240 != null) {
                                 
                                 break joinrecoveredValue1242;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue1245 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1245));
                                 
                                 break joinrecoveredValue1242;
                              }
                           }
                           }
                           
                           break joinrecoveredValue1241;
                        } else {
                           if (recoveredValue1240 == null) {
                              joinrecoveredValue1248: {
                        if (recoveredValue1238 == null) {
                                 
                                 break joinrecoveredValue1248;
                              } else {
                                 if (recoveredValue1240 != null) {
                                    
                                    break joinrecoveredValue1248;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue1251 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1251));
                                    
                                    break joinrecoveredValue1248;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue1241;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue1254 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1254));
                              
                              break joinrecoveredValue1241;
                           }
                        }
                     } else {
                        if (recoveredValue1240 != null) {
                           if (recoveredValue1238 != null) {
                              joinrecoveredValue1256: {
                        if (recoveredValue1238 == null) {
                                 
                                 break joinrecoveredValue1256;
                              } else {
                                 if (recoveredValue1240 != null) {
                                    
                                    break joinrecoveredValue1256;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue1259 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1259));
                                    
                                    break joinrecoveredValue1256;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue1241;
                           } else {
                              if (recoveredValue1240 == null) {
                                 joinrecoveredValue1262: {
                           if (recoveredValue1238 == null) {
                                    
                                    break joinrecoveredValue1262;
                                 } else {
                                    if (recoveredValue1240 != null) {
                                       
                                       break joinrecoveredValue1262;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue1265 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1265));
                                       
                                       break joinrecoveredValue1262;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue1241;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue1268 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1268));
                                 
                                 break joinrecoveredValue1241;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprxpea recoveredValue1270 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                           com.spire.presentation.packages.sprxpea recoveredValue1271 = recoveredValue1270;
                           com.spire.presentation.packages.sprovea[] recoveredValue1272 = new com.spire.presentation.packages.sprovea[1];
                           com.spire.presentation.packages.sprovea[] recoveredValue1273 = recoveredValue1272;
                           joinrecoveredValue1274: {
                     if (recoveredValue1271 != null) {
                              int recoveredValue1275 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                              int recoveredValue1276 = recoveredValue1275;
                              int recoveredValue1277 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                              int recoveredValue1278 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                              int recoveredValue1279 = java.lang.Math.max((int)(recoveredValue1277), (int)(recoveredValue1278));
                              int recoveredValue1280 = recoveredValue1279;
                              switch ((int)(recoveredValue1276)) {
                                 case 2: {
                                 com.spire.presentation.packages.sprovea[] recoveredValue1281 = (com.spire.presentation.packages.sprovea[])(recoveredValue1273);
                                 looprecoveredValue1282: while (true) {
                                    com.spire.presentation.packages.sprovea recoveredValue1285 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1280))), (long)(4L));
                                    ((java.lang.Object[])(recoveredValue1281))[0] = recoveredValue1285;
                                    
                                    break joinrecoveredValue1274;
                                 }
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprovea recoveredValue1292 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1280))))))))), (long)(1016L));
                                 ((java.lang.Object[])(recoveredValue1273))[0] = recoveredValue1292;
                                 
                                 break joinrecoveredValue1274;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprovea recoveredValue1295 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                 ((java.lang.Object[])(recoveredValue1273))[0] = recoveredValue1295;
                                 
                                 break joinrecoveredValue1274;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxpea recoveredValue1297 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                              if (recoveredValue1297 != null) {
                                 int recoveredValue1298 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                 int recoveredValue1299 = recoveredValue1298;
                                 int recoveredValue1300 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                 int recoveredValue1301 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                 int recoveredValue1302 = java.lang.Math.max((int)(recoveredValue1300), (int)(recoveredValue1301));
                                 int recoveredValue1303 = recoveredValue1302;
                                 switch ((int)(recoveredValue1299)) {
                                    case 2: {
                                    com.spire.presentation.packages.sprovea[] recoveredValue1304 = (com.spire.presentation.packages.sprovea[])(recoveredValue1273);
                                    looprecoveredValue1305: while (true) {
                                       com.spire.presentation.packages.sprovea recoveredValue1308 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1303))), (long)(4L));
                                       ((java.lang.Object[])(recoveredValue1304))[0] = recoveredValue1308;
                                       
                                       break joinrecoveredValue1274;
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprovea recoveredValue1315 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1303))))))))), (long)(1016L));
                                    ((java.lang.Object[])(recoveredValue1273))[0] = recoveredValue1315;
                                    
                                    break joinrecoveredValue1274;
                                    }
                                    default: {
                                    com.spire.presentation.packages.sprovea recoveredValue1318 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue1273))[0] = recoveredValue1318;
                                    
                                    break joinrecoveredValue1274;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue1320 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                 if (recoveredValue1320 != null) {
                                    int recoveredValue1321 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue1322 = recoveredValue1321;
                                    int recoveredValue1323 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue1324 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue1325 = java.lang.Math.max((int)(recoveredValue1323), (int)(recoveredValue1324));
                                    int recoveredValue1326 = recoveredValue1325;
                                    switch ((int)(recoveredValue1322)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue1327 = (com.spire.presentation.packages.sprovea[])(recoveredValue1273);
                                       looprecoveredValue1328: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue1331 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1326))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue1327))[0] = recoveredValue1331;
                                          
                                          break joinrecoveredValue1274;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue1338 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1326))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue1273))[0] = recoveredValue1338;
                                       
                                       break joinrecoveredValue1274;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue1341 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue1273))[0] = recoveredValue1341;
                                       
                                       break joinrecoveredValue1274;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue1344 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue1273))[0] = recoveredValue1344;
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                    
                                    break joinrecoveredValue1274;
                                 }
                              }
                           }
                           }
                           com.spire.presentation.packages.sprovea recoveredValue1346 = recoveredValue1273[0];
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1346));
                           com.spire.presentation.packages.sprovea recoveredValue1347 = recoveredValue1273[0];
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1347));
                           
                           break joinrecoveredValue1241;
                        }
                     }
                     }
                     int recoveredValue1349 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                     int recoveredValue1350 = recoveredValue1349;
                     long recoveredValue1351 = (long)(recoveredValue1350);
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue1351));
                     int recoveredValue1352 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                     int recoveredValue1353 = recoveredValue1352;
                     long recoveredValue1354 = (long)(recoveredValue1352);
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue1354));
                     com.spire.presentation.packages.sprxpea recoveredValue1355 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                     long recoveredValue1377;
                     long recoveredValue1378;
                     joinrecoveredValue1356: {
               if (recoveredValue1355 == null) {
                        int recoveredValue1357 = (recoveredValue67 + recoveredValue68);
                        int recoveredValue1358 = (recoveredValue353 * recoveredValue1357);
                        int recoveredValue1359 = recoveredValue1358;
                        int recoveredValue1360 = (recoveredValue1358 * recoveredValue1350);
                        int recoveredValue1361 = (recoveredValue1360 + 7);
                        int recoveredValue1362 = (recoveredValue1361 / 8);
                        int recoveredValue1363 = recoveredValue1362;
                        int recoveredValue1364 = (8192 / recoveredValue1363);
                        int recoveredValue1365 = java.lang.Math.max((int)(recoveredValue1364), (int)(1));
                        int recoveredValue1366 = java.lang.Math.max((int)(recoveredValue1365), (int)(8));
                        long recoveredValue1367 = (long)(recoveredValue1366);
                        long recoveredValue1368 = recoveredValue1367;
                        recoveredValue1377 = (long)(recoveredValue1368);
               recoveredValue1378 = (long)(recoveredValue1368);
                        break joinrecoveredValue1356;
                     } else {
                        long recoveredValue1370 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                        long recoveredValue1371 = recoveredValue1370;
                        int recoveredValue1372 = (recoveredValue1370 > 0L ? 1 : recoveredValue1370 == 0L ? 0 : -1);
                        if (recoveredValue1372 >= 0) {
                           recoveredValue1377 = (long)(recoveredValue1371);
               recoveredValue1378 = (long)(recoveredValue1371);
                           break joinrecoveredValue1356;
                        } else {
                           long recoveredValue1374 = (long)(recoveredValue1353);
                           long recoveredValue1375 = recoveredValue1374;
                           recoveredValue1377 = (long)(recoveredValue1375);
               recoveredValue1378 = (long)(recoveredValue1374);
                           break joinrecoveredValue1356;
                        }
                     }
                     }
                     long recoveredValue1379 = (long)(recoveredValue1353);
                     long recoveredValue1380 = java.lang.Math.min((long)(recoveredValue1378), (long)(recoveredValue1379));
                     long recoveredValue1381 = recoveredValue1380;
                     int recoveredValue1382 = 0;
                     int recoveredValue1383 = recoveredValue1350;
                     int recoveredValue1384 = (int)(recoveredValue1381);
                     int recoveredValue1385 = recoveredValue1384;
                     int recoveredValue1386 = 0;
                     int recoveredValue1387 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                     long recoveredValue1463;
                     int recoveredValue1464;
                     int recoveredValue1465;
                     joinrecoveredValue1388: {
               if (recoveredValue1387 != 7) {
                        if (recoveredValue285 == 0) {
                           int recoveredValue1411;
                           int recoveredValue1412;
                           joinrecoveredValue1389: {
                     if (recoveredValue1386 == 0) {
                              recoveredValue1411 = (int)(recoveredValue1383);
                     recoveredValue1412 = (int)(recoveredValue1385);
                              break joinrecoveredValue1389;
                           } else {
                              int recoveredValue1391 = (recoveredValue1383 % 16);
                              int recoveredValue1392 = recoveredValue1391;
                              int recoveredValue1401;
                              joinrecoveredValue1393: {
                        if (recoveredValue1391 == 0) {
                                 recoveredValue1401 = (int)(recoveredValue1383);
                                 break joinrecoveredValue1393;
                              } else {
                                 int recoveredValue1395 = (recoveredValue1383 + 8);
                                 int recoveredValue1396 = (recoveredValue1395 / 16);
                                 int recoveredValue1397 = (16 * recoveredValue1396);
                                 int recoveredValue1398 = java.lang.Math.max((int)(recoveredValue1397), (int)(16));
                                 int recoveredValue1399 = recoveredValue1398;
                                 recoveredValue1401 = (int)(recoveredValue1399);
                                 break joinrecoveredValue1393;
                              }
                              }
                              int recoveredValue1402 = (recoveredValue1385 % 16);
                              int recoveredValue1403 = recoveredValue1402;
                              if (recoveredValue1402 == 0) {
                                 recoveredValue1411 = (int)(recoveredValue1401);
                     recoveredValue1412 = (int)(recoveredValue1385);
                                 break joinrecoveredValue1389;
                              } else {
                                 int recoveredValue1405 = (recoveredValue1385 + 8);
                                 int recoveredValue1406 = (recoveredValue1405 / 16);
                                 int recoveredValue1407 = (16 * recoveredValue1406);
                                 int recoveredValue1408 = java.lang.Math.max((int)(recoveredValue1407), (int)(16));
                                 int recoveredValue1409 = recoveredValue1408;
                                 recoveredValue1411 = (int)(recoveredValue1401);
                     recoveredValue1412 = (int)(recoveredValue1409);
                                 break joinrecoveredValue1389;
                              }
                           }
                           }
                           recoveredValue1463 = (long)(recoveredValue1381);
               recoveredValue1464 = (int)(recoveredValue1411);
               recoveredValue1465 = (int)(recoveredValue1412);
                           break joinrecoveredValue1388;
                        } else {
                           int recoveredValue1414 = recoveredValue1350;
                           int recoveredValue1415 = recoveredValue1353;
                           recoveredValue1463 = (long)(recoveredValue1381);
               recoveredValue1464 = (int)(recoveredValue1414);
               recoveredValue1465 = (int)(recoveredValue1415);
                           break joinrecoveredValue1388;
                        }
                     } else {
                        int recoveredValue1424;
                        int recoveredValue1425;
                        joinrecoveredValue1417: {
                  if (recoveredValue67 != 1) {
                           int recoveredValue1418 = 2;
                           int recoveredValue1419 = 2;
                           recoveredValue1424 = (int)(recoveredValue1419);
                  recoveredValue1425 = (int)(recoveredValue1418);
                           break joinrecoveredValue1417;
                        } else {
                           int recoveredValue1421 = 1;
                           int recoveredValue1422 = 1;
                           recoveredValue1424 = (int)(recoveredValue1422);
                  recoveredValue1425 = (int)(recoveredValue1421);
                           break joinrecoveredValue1417;
                        }
                        }
                        long recoveredValue1459;
                        int recoveredValue1460;
                        int recoveredValue1461;
                        joinrecoveredValue1426: {
                  if (recoveredValue1386 == 0) {
                           long recoveredValue1427 = (long)(recoveredValue1353);
                           int recoveredValue1428 = (recoveredValue1381 > recoveredValue1427 ? 1 : recoveredValue1381 == recoveredValue1427 ? 0 : -1);
                           if (recoveredValue1428 >= 0) {
                              recoveredValue1459 = (long)(recoveredValue1381);
                  recoveredValue1460 = (int)(recoveredValue1383);
                  recoveredValue1461 = (int)(recoveredValue1385);
                              break joinrecoveredValue1426;
                           } else {
                              int recoveredValue1430 = java.lang.Math.max((int)(recoveredValue1424), (int)(recoveredValue1425));
                              int recoveredValue1431 = (8 * recoveredValue1430);
                              int recoveredValue1432 = recoveredValue1431;
                              int recoveredValue1433 = (recoveredValue1432 / 2);
                              int recoveredValue1434 = (recoveredValue1385 + recoveredValue1433);
                              int recoveredValue1435 = (recoveredValue1434 / recoveredValue1432);
                              int recoveredValue1436 = (recoveredValue1432 * recoveredValue1435);
                              int recoveredValue1437 = java.lang.Math.max((int)(recoveredValue1436), (int)(recoveredValue1432));
                              int recoveredValue1438 = recoveredValue1437;
                              long recoveredValue1439 = (long)(recoveredValue1437);
                              long recoveredValue1440 = recoveredValue1439;
                              recoveredValue1459 = (long)(recoveredValue1440);
                  recoveredValue1460 = (int)(recoveredValue1383);
                  recoveredValue1461 = (int)(recoveredValue1438);
                              break joinrecoveredValue1426;
                           }
                        } else {
                           int recoveredValue1442 = (8 * recoveredValue1424);
                           int recoveredValue1443 = recoveredValue1442;
                           int recoveredValue1444 = (8 * recoveredValue1425);
                           int recoveredValue1445 = recoveredValue1444;
                           int recoveredValue1446 = (recoveredValue1443 / 2);
                           int recoveredValue1447 = (recoveredValue1383 + recoveredValue1446);
                           int recoveredValue1448 = (recoveredValue1447 / recoveredValue1443);
                           int recoveredValue1449 = (recoveredValue1443 * recoveredValue1448);
                           int recoveredValue1450 = java.lang.Math.max((int)(recoveredValue1449), (int)(recoveredValue1443));
                           int recoveredValue1451 = recoveredValue1450;
                           int recoveredValue1452 = (recoveredValue1445 / 2);
                           int recoveredValue1453 = (recoveredValue1385 + recoveredValue1452);
                           int recoveredValue1454 = (recoveredValue1453 / recoveredValue1445);
                           int recoveredValue1455 = (recoveredValue1445 * recoveredValue1454);
                           int recoveredValue1456 = java.lang.Math.max((int)(recoveredValue1455), (int)(recoveredValue1445));
                           int recoveredValue1457 = recoveredValue1456;
                           recoveredValue1459 = (long)(recoveredValue1381);
                  recoveredValue1460 = (int)(recoveredValue1451);
                  recoveredValue1461 = (int)(recoveredValue1457);
                           break joinrecoveredValue1426;
                        }
                        }
                        recoveredValue1463 = (long)(recoveredValue1459);
               recoveredValue1464 = (int)(recoveredValue1460);
               recoveredValue1465 = (int)(recoveredValue1461);
                        break joinrecoveredValue1388;
                     }
                     }
                     int recoveredValue1466 = (recoveredValue1350 + recoveredValue1464);
                     int recoveredValue1467 = (recoveredValue1466 - 1);
                     int recoveredValue1468 = (recoveredValue1467 / recoveredValue1464);
                     int recoveredValue1469 = recoveredValue1468;
                     int recoveredValue1470 = (recoveredValue1353 + recoveredValue1465);
                     int recoveredValue1471 = (recoveredValue1470 - 1);
                     int recoveredValue1472 = (recoveredValue1471 / recoveredValue1465);
                     int recoveredValue1473 = recoveredValue1472;
                     joinrecoveredValue1474: {
               if (recoveredValue1386 != 0) {
                        
                        break joinrecoveredValue1474;
                     } else {
                        boolean recoveredValue1476 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                        boolean recoveredValue1477 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                        boolean recoveredValue1478 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                        boolean recoveredValue1479 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue1463));
                        long[] recoveredValue1480 = new long[1];
                        long recoveredValue1481 = (long)(recoveredValue1473);
                        recoveredValue1480[0] = recoveredValue1481;
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue1480));
                        long[] recoveredValue1482 = new long[1];
                        long recoveredValue1483 = (long)(recoveredValue1473);
                        recoveredValue1482[0] = recoveredValue1483;
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue1482));
                        
                        break joinrecoveredValue1474;
                     }
                     }
                     return (com.spire.presentation.packages.sprxhea)(arg1);
                  } else {
                     boolean recoveredValue1485 = ((java.lang.Object)(recoveredValue1) instanceof java.awt.image.IndexColorModel);
                     if ((recoveredValue1485 ? 1 : 0) == 0) {
                        boolean recoveredValue1486 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
                        com.spire.presentation.packages.sprxpea recoveredValue1487 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                        com.spire.presentation.packages.sprxpea recoveredValue1488 = recoveredValue1487;
                        com.spire.presentation.packages.sprxpea recoveredValue1489 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                        com.spire.presentation.packages.sprxpea recoveredValue1490 = recoveredValue1489;
                        joinrecoveredValue1491: {
                  if (recoveredValue1488 != null) {
                           if (recoveredValue1488 != null) {
                              joinrecoveredValue1492: {
                        if (recoveredValue1488 == null) {
                                 
                                 break joinrecoveredValue1492;
                              } else {
                                 if (recoveredValue1490 != null) {
                                    
                                    break joinrecoveredValue1492;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue1495 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1495));
                                    
                                    break joinrecoveredValue1492;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue1491;
                           } else {
                              if (recoveredValue1490 == null) {
                                 joinrecoveredValue1498: {
                           if (recoveredValue1488 == null) {
                                    
                                    break joinrecoveredValue1498;
                                 } else {
                                    if (recoveredValue1490 != null) {
                                       
                                       break joinrecoveredValue1498;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue1501 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1501));
                                       
                                       break joinrecoveredValue1498;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue1491;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue1504 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1504));
                                 
                                 break joinrecoveredValue1491;
                              }
                           }
                        } else {
                           if (recoveredValue1490 != null) {
                              if (recoveredValue1488 != null) {
                                 joinrecoveredValue1506: {
                           if (recoveredValue1488 == null) {
                                    
                                    break joinrecoveredValue1506;
                                 } else {
                                    if (recoveredValue1490 != null) {
                                       
                                       break joinrecoveredValue1506;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue1509 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1509));
                                       
                                       break joinrecoveredValue1506;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue1491;
                              } else {
                                 if (recoveredValue1490 == null) {
                                    joinrecoveredValue1512: {
                              if (recoveredValue1488 == null) {
                                       
                                       break joinrecoveredValue1512;
                                    } else {
                                       if (recoveredValue1490 != null) {
                                          
                                          break joinrecoveredValue1512;
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue1515 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1515));
                                          
                                          break joinrecoveredValue1512;
                                       }
                                    }
                                    }
                                    
                                    break joinrecoveredValue1491;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue1518 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1518));
                                    
                                    break joinrecoveredValue1491;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxpea recoveredValue1520 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                              com.spire.presentation.packages.sprxpea recoveredValue1521 = recoveredValue1520;
                              com.spire.presentation.packages.sprovea[] recoveredValue1522 = new com.spire.presentation.packages.sprovea[1];
                              com.spire.presentation.packages.sprovea[] recoveredValue1523 = recoveredValue1522;
                              joinrecoveredValue1524: {
                        if (recoveredValue1521 != null) {
                                 int recoveredValue1525 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                 int recoveredValue1526 = recoveredValue1525;
                                 int recoveredValue1527 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                 int recoveredValue1528 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                 int recoveredValue1529 = java.lang.Math.max((int)(recoveredValue1527), (int)(recoveredValue1528));
                                 int recoveredValue1530 = recoveredValue1529;
                                 switch ((int)(recoveredValue1526)) {
                                    case 2: {
                                    com.spire.presentation.packages.sprovea[] recoveredValue1531 = (com.spire.presentation.packages.sprovea[])(recoveredValue1523);
                                    looprecoveredValue1532: while (true) {
                                       com.spire.presentation.packages.sprovea recoveredValue1535 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1530))), (long)(4L));
                                       ((java.lang.Object[])(recoveredValue1531))[0] = recoveredValue1535;
                                       
                                       break joinrecoveredValue1524;
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprovea recoveredValue1542 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1530))))))))), (long)(1016L));
                                    ((java.lang.Object[])(recoveredValue1523))[0] = recoveredValue1542;
                                    
                                    break joinrecoveredValue1524;
                                    }
                                    default: {
                                    com.spire.presentation.packages.sprovea recoveredValue1545 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue1523))[0] = recoveredValue1545;
                                    
                                    break joinrecoveredValue1524;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue1547 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                                 if (recoveredValue1547 != null) {
                                    int recoveredValue1548 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue1549 = recoveredValue1548;
                                    int recoveredValue1550 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue1551 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue1552 = java.lang.Math.max((int)(recoveredValue1550), (int)(recoveredValue1551));
                                    int recoveredValue1553 = recoveredValue1552;
                                    switch ((int)(recoveredValue1549)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue1554 = (com.spire.presentation.packages.sprovea[])(recoveredValue1523);
                                       looprecoveredValue1555: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue1558 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1553))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue1554))[0] = recoveredValue1558;
                                          
                                          break joinrecoveredValue1524;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue1565 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1553))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue1523))[0] = recoveredValue1565;
                                       
                                       break joinrecoveredValue1524;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue1568 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue1523))[0] = recoveredValue1568;
                                       
                                       break joinrecoveredValue1524;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprxpea recoveredValue1570 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                    if (recoveredValue1570 != null) {
                                       int recoveredValue1571 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                       int recoveredValue1572 = recoveredValue1571;
                                       int recoveredValue1573 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                       int recoveredValue1574 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                       int recoveredValue1575 = java.lang.Math.max((int)(recoveredValue1573), (int)(recoveredValue1574));
                                       int recoveredValue1576 = recoveredValue1575;
                                       switch ((int)(recoveredValue1572)) {
                                          case 2: {
                                          com.spire.presentation.packages.sprovea[] recoveredValue1577 = (com.spire.presentation.packages.sprovea[])(recoveredValue1523);
                                          looprecoveredValue1578: while (true) {
                                             com.spire.presentation.packages.sprovea recoveredValue1581 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1576))), (long)(4L));
                                             ((java.lang.Object[])(recoveredValue1577))[0] = recoveredValue1581;
                                             
                                             break joinrecoveredValue1524;
                                          }
                                          }
                                          case 3: {
                                          com.spire.presentation.packages.sprovea recoveredValue1588 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1576))))))))), (long)(1016L));
                                          ((java.lang.Object[])(recoveredValue1523))[0] = recoveredValue1588;
                                          
                                          break joinrecoveredValue1524;
                                          }
                                          default: {
                                          com.spire.presentation.packages.sprovea recoveredValue1591 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                          ((java.lang.Object[])(recoveredValue1523))[0] = recoveredValue1591;
                                          
                                          break joinrecoveredValue1524;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue1594 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue1523))[0] = recoveredValue1594;
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                       
                                       break joinrecoveredValue1524;
                                    }
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprovea recoveredValue1596 = recoveredValue1523[0];
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1596));
                              com.spire.presentation.packages.sprovea recoveredValue1597 = recoveredValue1523[0];
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1597));
                              
                              break joinrecoveredValue1491;
                           }
                        }
                        }
                        int recoveredValue1599 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                        int recoveredValue1600 = recoveredValue1599;
                        long recoveredValue1601 = (long)(recoveredValue1600);
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue1601));
                        int recoveredValue1602 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                        int recoveredValue1603 = recoveredValue1602;
                        long recoveredValue1604 = (long)(recoveredValue1602);
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue1604));
                        com.spire.presentation.packages.sprxpea recoveredValue1605 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                        long recoveredValue1627;
                        long recoveredValue1628;
                        joinrecoveredValue1606: {
                  if (recoveredValue1605 == null) {
                           int recoveredValue1607 = (recoveredValue67 + recoveredValue68);
                           int recoveredValue1608 = (recoveredValue353 * recoveredValue1607);
                           int recoveredValue1609 = recoveredValue1608;
                           int recoveredValue1610 = (recoveredValue1608 * recoveredValue1600);
                           int recoveredValue1611 = (recoveredValue1610 + 7);
                           int recoveredValue1612 = (recoveredValue1611 / 8);
                           int recoveredValue1613 = recoveredValue1612;
                           int recoveredValue1614 = (8192 / recoveredValue1613);
                           int recoveredValue1615 = java.lang.Math.max((int)(recoveredValue1614), (int)(1));
                           int recoveredValue1616 = java.lang.Math.max((int)(recoveredValue1615), (int)(8));
                           long recoveredValue1617 = (long)(recoveredValue1616);
                           long recoveredValue1618 = recoveredValue1617;
                           recoveredValue1627 = (long)(recoveredValue1618);
                  recoveredValue1628 = (long)(recoveredValue1618);
                           break joinrecoveredValue1606;
                        } else {
                           long recoveredValue1620 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                           long recoveredValue1621 = recoveredValue1620;
                           int recoveredValue1622 = (recoveredValue1620 > 0L ? 1 : recoveredValue1620 == 0L ? 0 : -1);
                           if (recoveredValue1622 >= 0) {
                              recoveredValue1627 = (long)(recoveredValue1621);
                  recoveredValue1628 = (long)(recoveredValue1621);
                              break joinrecoveredValue1606;
                           } else {
                              long recoveredValue1624 = (long)(recoveredValue1603);
                              long recoveredValue1625 = recoveredValue1624;
                              recoveredValue1627 = (long)(recoveredValue1625);
                  recoveredValue1628 = (long)(recoveredValue1624);
                              break joinrecoveredValue1606;
                           }
                        }
                        }
                        long recoveredValue1629 = (long)(recoveredValue1603);
                        long recoveredValue1630 = java.lang.Math.min((long)(recoveredValue1628), (long)(recoveredValue1629));
                        long recoveredValue1631 = recoveredValue1630;
                        int recoveredValue1632 = 0;
                        int recoveredValue1633 = recoveredValue1600;
                        int recoveredValue1634 = (int)(recoveredValue1631);
                        int recoveredValue1635 = recoveredValue1634;
                        int recoveredValue1636 = 0;
                        int recoveredValue1637 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                        long recoveredValue1713;
                        int recoveredValue1714;
                        int recoveredValue1715;
                        joinrecoveredValue1638: {
                  if (recoveredValue1637 != 7) {
                           if (recoveredValue285 == 0) {
                              int recoveredValue1661;
                              int recoveredValue1662;
                              joinrecoveredValue1639: {
                        if (recoveredValue1636 == 0) {
                                 recoveredValue1661 = (int)(recoveredValue1633);
                        recoveredValue1662 = (int)(recoveredValue1635);
                                 break joinrecoveredValue1639;
                              } else {
                                 int recoveredValue1641 = (recoveredValue1633 % 16);
                                 int recoveredValue1642 = recoveredValue1641;
                                 int recoveredValue1651;
                                 joinrecoveredValue1643: {
                           if (recoveredValue1641 == 0) {
                                    recoveredValue1651 = (int)(recoveredValue1633);
                                    break joinrecoveredValue1643;
                                 } else {
                                    int recoveredValue1645 = (recoveredValue1633 + 8);
                                    int recoveredValue1646 = (recoveredValue1645 / 16);
                                    int recoveredValue1647 = (16 * recoveredValue1646);
                                    int recoveredValue1648 = java.lang.Math.max((int)(recoveredValue1647), (int)(16));
                                    int recoveredValue1649 = recoveredValue1648;
                                    recoveredValue1651 = (int)(recoveredValue1649);
                                    break joinrecoveredValue1643;
                                 }
                                 }
                                 int recoveredValue1652 = (recoveredValue1635 % 16);
                                 int recoveredValue1653 = recoveredValue1652;
                                 if (recoveredValue1652 == 0) {
                                    recoveredValue1661 = (int)(recoveredValue1651);
                        recoveredValue1662 = (int)(recoveredValue1635);
                                    break joinrecoveredValue1639;
                                 } else {
                                    int recoveredValue1655 = (recoveredValue1635 + 8);
                                    int recoveredValue1656 = (recoveredValue1655 / 16);
                                    int recoveredValue1657 = (16 * recoveredValue1656);
                                    int recoveredValue1658 = java.lang.Math.max((int)(recoveredValue1657), (int)(16));
                                    int recoveredValue1659 = recoveredValue1658;
                                    recoveredValue1661 = (int)(recoveredValue1651);
                        recoveredValue1662 = (int)(recoveredValue1659);
                                    break joinrecoveredValue1639;
                                 }
                              }
                              }
                              recoveredValue1713 = (long)(recoveredValue1631);
                  recoveredValue1714 = (int)(recoveredValue1661);
                  recoveredValue1715 = (int)(recoveredValue1662);
                              break joinrecoveredValue1638;
                           } else {
                              int recoveredValue1664 = recoveredValue1600;
                              int recoveredValue1665 = recoveredValue1603;
                              recoveredValue1713 = (long)(recoveredValue1631);
                  recoveredValue1714 = (int)(recoveredValue1664);
                  recoveredValue1715 = (int)(recoveredValue1665);
                              break joinrecoveredValue1638;
                           }
                        } else {
                           int recoveredValue1674;
                           int recoveredValue1675;
                           joinrecoveredValue1667: {
                     if (recoveredValue67 != 1) {
                              int recoveredValue1668 = 2;
                              int recoveredValue1669 = 2;
                              recoveredValue1674 = (int)(recoveredValue1669);
                     recoveredValue1675 = (int)(recoveredValue1668);
                              break joinrecoveredValue1667;
                           } else {
                              int recoveredValue1671 = 1;
                              int recoveredValue1672 = 1;
                              recoveredValue1674 = (int)(recoveredValue1672);
                     recoveredValue1675 = (int)(recoveredValue1671);
                              break joinrecoveredValue1667;
                           }
                           }
                           long recoveredValue1709;
                           int recoveredValue1710;
                           int recoveredValue1711;
                           joinrecoveredValue1676: {
                     if (recoveredValue1636 == 0) {
                              long recoveredValue1677 = (long)(recoveredValue1603);
                              int recoveredValue1678 = (recoveredValue1631 > recoveredValue1677 ? 1 : recoveredValue1631 == recoveredValue1677 ? 0 : -1);
                              if (recoveredValue1678 >= 0) {
                                 recoveredValue1709 = (long)(recoveredValue1631);
                     recoveredValue1710 = (int)(recoveredValue1633);
                     recoveredValue1711 = (int)(recoveredValue1635);
                                 break joinrecoveredValue1676;
                              } else {
                                 int recoveredValue1680 = java.lang.Math.max((int)(recoveredValue1674), (int)(recoveredValue1675));
                                 int recoveredValue1681 = (8 * recoveredValue1680);
                                 int recoveredValue1682 = recoveredValue1681;
                                 int recoveredValue1683 = (recoveredValue1682 / 2);
                                 int recoveredValue1684 = (recoveredValue1635 + recoveredValue1683);
                                 int recoveredValue1685 = (recoveredValue1684 / recoveredValue1682);
                                 int recoveredValue1686 = (recoveredValue1682 * recoveredValue1685);
                                 int recoveredValue1687 = java.lang.Math.max((int)(recoveredValue1686), (int)(recoveredValue1682));
                                 int recoveredValue1688 = recoveredValue1687;
                                 long recoveredValue1689 = (long)(recoveredValue1687);
                                 long recoveredValue1690 = recoveredValue1689;
                                 recoveredValue1709 = (long)(recoveredValue1690);
                     recoveredValue1710 = (int)(recoveredValue1633);
                     recoveredValue1711 = (int)(recoveredValue1688);
                                 break joinrecoveredValue1676;
                              }
                           } else {
                              int recoveredValue1692 = (8 * recoveredValue1674);
                              int recoveredValue1693 = recoveredValue1692;
                              int recoveredValue1694 = (8 * recoveredValue1675);
                              int recoveredValue1695 = recoveredValue1694;
                              int recoveredValue1696 = (recoveredValue1693 / 2);
                              int recoveredValue1697 = (recoveredValue1633 + recoveredValue1696);
                              int recoveredValue1698 = (recoveredValue1697 / recoveredValue1693);
                              int recoveredValue1699 = (recoveredValue1693 * recoveredValue1698);
                              int recoveredValue1700 = java.lang.Math.max((int)(recoveredValue1699), (int)(recoveredValue1693));
                              int recoveredValue1701 = recoveredValue1700;
                              int recoveredValue1702 = (recoveredValue1695 / 2);
                              int recoveredValue1703 = (recoveredValue1635 + recoveredValue1702);
                              int recoveredValue1704 = (recoveredValue1703 / recoveredValue1695);
                              int recoveredValue1705 = (recoveredValue1695 * recoveredValue1704);
                              int recoveredValue1706 = java.lang.Math.max((int)(recoveredValue1705), (int)(recoveredValue1695));
                              int recoveredValue1707 = recoveredValue1706;
                              recoveredValue1709 = (long)(recoveredValue1631);
                     recoveredValue1710 = (int)(recoveredValue1701);
                     recoveredValue1711 = (int)(recoveredValue1707);
                              break joinrecoveredValue1676;
                           }
                           }
                           recoveredValue1713 = (long)(recoveredValue1709);
                  recoveredValue1714 = (int)(recoveredValue1710);
                  recoveredValue1715 = (int)(recoveredValue1711);
                           break joinrecoveredValue1638;
                        }
                        }
                        int recoveredValue1716 = (recoveredValue1600 + recoveredValue1714);
                        int recoveredValue1717 = (recoveredValue1716 - 1);
                        int recoveredValue1718 = (recoveredValue1717 / recoveredValue1714);
                        int recoveredValue1719 = recoveredValue1718;
                        int recoveredValue1720 = (recoveredValue1603 + recoveredValue1715);
                        int recoveredValue1721 = (recoveredValue1720 - 1);
                        int recoveredValue1722 = (recoveredValue1721 / recoveredValue1715);
                        int recoveredValue1723 = recoveredValue1722;
                        joinrecoveredValue1724: {
                  if (recoveredValue1636 != 0) {
                           
                           break joinrecoveredValue1724;
                        } else {
                           boolean recoveredValue1726 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                           boolean recoveredValue1727 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                           boolean recoveredValue1728 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                           boolean recoveredValue1729 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue1713));
                           long[] recoveredValue1730 = new long[1];
                           long recoveredValue1731 = (long)(recoveredValue1723);
                           recoveredValue1730[0] = recoveredValue1731;
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue1730));
                           long[] recoveredValue1732 = new long[1];
                           long recoveredValue1733 = (long)(recoveredValue1723);
                           recoveredValue1732[0] = recoveredValue1733;
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue1732));
                           
                           break joinrecoveredValue1724;
                        }
                        }
                        return (com.spire.presentation.packages.sprxhea)(arg1);
                     } else {
                        int recoveredValue1735 = recoveredValue394[0];
                        int recoveredValue1736 = (1 << recoveredValue1735);
                        int recoveredValue1737 = (3 * recoveredValue1736);
                        int[] recoveredValue1738 = new int[recoveredValue1737];
                        int[] recoveredValue1739 = recoveredValue1738;
                        java.awt.image.IndexColorModel recoveredValue1740 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue1));
                        java.awt.image.IndexColorModel recoveredValue1741 = recoveredValue1740;
                        int recoveredValue1742 = recoveredValue394[0];
                        int recoveredValue1743 = (1 << recoveredValue1742);
                        int recoveredValue1744 = recoveredValue1743;
                        int recoveredValue1745 = ((java.awt.image.IndexColorModel)(recoveredValue1741)).getMapSize();
                        int recoveredValue1746 = java.lang.Math.min((int)(recoveredValue1743), (int)(recoveredValue1745));
                        int recoveredValue1747 = recoveredValue1746;
                        int recoveredValue1748 = 0;
                        int recoveredValue1750 = (int)(recoveredValue1748);
                        int recoveredValue1751 = (int)(0);
                        int recoveredValue1769;
                        loopExitrecoveredValue1749: {
                  looprecoveredValue1752: while (true) {
                           if (recoveredValue1751 >= recoveredValue1747) {
                              recoveredValue1769 = (int)(recoveredValue1750);
                              break loopExitrecoveredValue1749;
                           } else {
                              int recoveredValue1754 = ((java.awt.image.IndexColorModel)(recoveredValue1741)).getRed((int)(recoveredValue1750));
                              int recoveredValue1755 = (recoveredValue1754 * 65535);
                              int recoveredValue1756 = (recoveredValue1755 / 255);
                              recoveredValue1739[recoveredValue1750] = recoveredValue1756;
                              int recoveredValue1757 = (recoveredValue1744 + recoveredValue1750);
                              int recoveredValue1758 = ((java.awt.image.IndexColorModel)(recoveredValue1741)).getGreen((int)(recoveredValue1750));
                              int recoveredValue1759 = (recoveredValue1758 * 65535);
                              int recoveredValue1760 = (recoveredValue1759 / 255);
                              recoveredValue1739[recoveredValue1757] = recoveredValue1760;
                              int recoveredValue1761 = (2 * recoveredValue1744);
                              int recoveredValue1762 = (recoveredValue1761 + recoveredValue1750);
                              int recoveredValue1763 = ((java.awt.image.IndexColorModel)(recoveredValue1741)).getBlue((int)(recoveredValue1750));
                              int recoveredValue1764 = (recoveredValue1763 * 65535);
                              int recoveredValue1765 = (recoveredValue1764 / 255);
                              int recoveredValue1766 = recoveredValue1750 + (1);
                              recoveredValue1739[recoveredValue1762] = recoveredValue1765;
                              int recoveredValue1767 = (int)(recoveredValue1766);
                              int recoveredValue1768 = (int)(recoveredValue1766);
                              recoveredValue1750 = recoveredValue1767;
                              recoveredValue1751 = recoveredValue1768;
                              continue looprecoveredValue1752;
                           }
                        }
                        }
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2539__u00A9__uFEFF__u2014_((int[])(recoveredValue1739));
                        com.spire.presentation.packages.sprxpea recoveredValue1770 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                        com.spire.presentation.packages.sprxpea recoveredValue1771 = recoveredValue1770;
                        com.spire.presentation.packages.sprxpea recoveredValue1772 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                        com.spire.presentation.packages.sprxpea recoveredValue1773 = recoveredValue1772;
                        joinrecoveredValue1774: {
                  if (recoveredValue1771 != null) {
                           if (recoveredValue1771 != null) {
                              joinrecoveredValue1775: {
                        if (recoveredValue1771 == null) {
                                 
                                 break joinrecoveredValue1775;
                              } else {
                                 if (recoveredValue1773 != null) {
                                    
                                    break joinrecoveredValue1775;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue1778 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1778));
                                    
                                    break joinrecoveredValue1775;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue1774;
                           } else {
                              if (recoveredValue1773 == null) {
                                 joinrecoveredValue1781: {
                           if (recoveredValue1771 == null) {
                                    
                                    break joinrecoveredValue1781;
                                 } else {
                                    if (recoveredValue1773 != null) {
                                       
                                       break joinrecoveredValue1781;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue1784 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1784));
                                       
                                       break joinrecoveredValue1781;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue1774;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue1787 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1787));
                                 
                                 break joinrecoveredValue1774;
                              }
                           }
                        } else {
                           if (recoveredValue1773 != null) {
                              if (recoveredValue1771 != null) {
                                 joinrecoveredValue1789: {
                           if (recoveredValue1771 == null) {
                                    
                                    break joinrecoveredValue1789;
                                 } else {
                                    if (recoveredValue1773 != null) {
                                       
                                       break joinrecoveredValue1789;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue1792 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1792));
                                       
                                       break joinrecoveredValue1789;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue1774;
                              } else {
                                 if (recoveredValue1773 == null) {
                                    joinrecoveredValue1795: {
                              if (recoveredValue1771 == null) {
                                       
                                       break joinrecoveredValue1795;
                                    } else {
                                       if (recoveredValue1773 != null) {
                                          
                                          break joinrecoveredValue1795;
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue1798 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1798));
                                          
                                          break joinrecoveredValue1795;
                                       }
                                    }
                                    }
                                    
                                    break joinrecoveredValue1774;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue1801 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1801));
                                    
                                    break joinrecoveredValue1774;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxpea recoveredValue1803 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                              com.spire.presentation.packages.sprxpea recoveredValue1804 = recoveredValue1803;
                              com.spire.presentation.packages.sprovea[] recoveredValue1805 = new com.spire.presentation.packages.sprovea[1];
                              com.spire.presentation.packages.sprovea[] recoveredValue1806 = recoveredValue1805;
                              joinrecoveredValue1807: {
                        if (recoveredValue1804 != null) {
                                 int recoveredValue1808 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                 int recoveredValue1809 = recoveredValue1808;
                                 int recoveredValue1810 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                 int recoveredValue1811 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                 int recoveredValue1812 = java.lang.Math.max((int)(recoveredValue1810), (int)(recoveredValue1811));
                                 int recoveredValue1813 = recoveredValue1812;
                                 switch ((int)(recoveredValue1809)) {
                                    case 2: {
                                    com.spire.presentation.packages.sprovea[] recoveredValue1814 = (com.spire.presentation.packages.sprovea[])(recoveredValue1806);
                                    looprecoveredValue1815: while (true) {
                                       com.spire.presentation.packages.sprovea recoveredValue1818 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1813))), (long)(4L));
                                       ((java.lang.Object[])(recoveredValue1814))[0] = recoveredValue1818;
                                       
                                       break joinrecoveredValue1807;
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprovea recoveredValue1825 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1813))))))))), (long)(1016L));
                                    ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1825;
                                    
                                    break joinrecoveredValue1807;
                                    }
                                    default: {
                                    com.spire.presentation.packages.sprovea recoveredValue1828 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1828;
                                    
                                    break joinrecoveredValue1807;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue1830 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                                 if (recoveredValue1830 != null) {
                                    int recoveredValue1831 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue1832 = recoveredValue1831;
                                    int recoveredValue1833 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue1834 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue1835 = java.lang.Math.max((int)(recoveredValue1833), (int)(recoveredValue1834));
                                    int recoveredValue1836 = recoveredValue1835;
                                    switch ((int)(recoveredValue1832)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue1837 = (com.spire.presentation.packages.sprovea[])(recoveredValue1806);
                                       looprecoveredValue1838: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue1841 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1836))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue1837))[0] = recoveredValue1841;
                                          
                                          break joinrecoveredValue1807;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue1848 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1836))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1848;
                                       
                                       break joinrecoveredValue1807;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue1851 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1851;
                                       
                                       break joinrecoveredValue1807;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprxpea recoveredValue1853 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                    if (recoveredValue1853 != null) {
                                       int recoveredValue1854 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                       int recoveredValue1855 = recoveredValue1854;
                                       int recoveredValue1856 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                       int recoveredValue1857 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                       int recoveredValue1858 = java.lang.Math.max((int)(recoveredValue1856), (int)(recoveredValue1857));
                                       int recoveredValue1859 = recoveredValue1858;
                                       switch ((int)(recoveredValue1855)) {
                                          case 2: {
                                          com.spire.presentation.packages.sprovea[] recoveredValue1860 = (com.spire.presentation.packages.sprovea[])(recoveredValue1806);
                                          looprecoveredValue1861: while (true) {
                                             com.spire.presentation.packages.sprovea recoveredValue1864 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue1859))), (long)(4L));
                                             ((java.lang.Object[])(recoveredValue1860))[0] = recoveredValue1864;
                                             
                                             break joinrecoveredValue1807;
                                          }
                                          }
                                          case 3: {
                                          com.spire.presentation.packages.sprovea recoveredValue1871 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue1859))))))))), (long)(1016L));
                                          ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1871;
                                          
                                          break joinrecoveredValue1807;
                                          }
                                          default: {
                                          com.spire.presentation.packages.sprovea recoveredValue1874 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                          ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1874;
                                          
                                          break joinrecoveredValue1807;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue1877 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue1806))[0] = recoveredValue1877;
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                       
                                       break joinrecoveredValue1807;
                                    }
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprovea recoveredValue1879 = recoveredValue1806[0];
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1879));
                              com.spire.presentation.packages.sprovea recoveredValue1880 = recoveredValue1806[0];
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue1880));
                              
                              break joinrecoveredValue1774;
                           }
                        }
                        }
                        int recoveredValue1882 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                        int recoveredValue1883 = recoveredValue1882;
                        long recoveredValue1884 = (long)(recoveredValue1883);
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue1884));
                        int recoveredValue1885 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                        int recoveredValue1886 = recoveredValue1885;
                        long recoveredValue1887 = (long)(recoveredValue1885);
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue1887));
                        com.spire.presentation.packages.sprxpea recoveredValue1888 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                        long recoveredValue1910;
                        long recoveredValue1911;
                        joinrecoveredValue1889: {
                  if (recoveredValue1888 == null) {
                           int recoveredValue1890 = (recoveredValue67 + recoveredValue68);
                           int recoveredValue1891 = (recoveredValue353 * recoveredValue1890);
                           int recoveredValue1892 = recoveredValue1891;
                           int recoveredValue1893 = (recoveredValue1891 * recoveredValue1883);
                           int recoveredValue1894 = (recoveredValue1893 + 7);
                           int recoveredValue1895 = (recoveredValue1894 / 8);
                           int recoveredValue1896 = recoveredValue1895;
                           int recoveredValue1897 = (8192 / recoveredValue1896);
                           int recoveredValue1898 = java.lang.Math.max((int)(recoveredValue1897), (int)(1));
                           int recoveredValue1899 = java.lang.Math.max((int)(recoveredValue1898), (int)(8));
                           long recoveredValue1900 = (long)(recoveredValue1899);
                           long recoveredValue1901 = recoveredValue1900;
                           recoveredValue1910 = (long)(recoveredValue1901);
                  recoveredValue1911 = (long)(recoveredValue1901);
                           break joinrecoveredValue1889;
                        } else {
                           long recoveredValue1903 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                           long recoveredValue1904 = recoveredValue1903;
                           int recoveredValue1905 = (recoveredValue1903 > 0L ? 1 : recoveredValue1903 == 0L ? 0 : -1);
                           if (recoveredValue1905 >= 0) {
                              recoveredValue1910 = (long)(recoveredValue1904);
                  recoveredValue1911 = (long)(recoveredValue1904);
                              break joinrecoveredValue1889;
                           } else {
                              long recoveredValue1907 = (long)(recoveredValue1886);
                              long recoveredValue1908 = recoveredValue1907;
                              recoveredValue1910 = (long)(recoveredValue1908);
                  recoveredValue1911 = (long)(recoveredValue1907);
                              break joinrecoveredValue1889;
                           }
                        }
                        }
                        long recoveredValue1912 = (long)(recoveredValue1886);
                        long recoveredValue1913 = java.lang.Math.min((long)(recoveredValue1911), (long)(recoveredValue1912));
                        long recoveredValue1914 = recoveredValue1913;
                        int recoveredValue1915 = 0;
                        int recoveredValue1916 = recoveredValue1883;
                        int recoveredValue1917 = (int)(recoveredValue1914);
                        int recoveredValue1918 = recoveredValue1917;
                        int recoveredValue1919 = 0;
                        int recoveredValue1920 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                        long recoveredValue1996;
                        int recoveredValue1997;
                        int recoveredValue1998;
                        joinrecoveredValue1921: {
                  if (recoveredValue1920 != 7) {
                           if (recoveredValue285 == 0) {
                              int recoveredValue1944;
                              int recoveredValue1945;
                              joinrecoveredValue1922: {
                        if (recoveredValue1919 == 0) {
                                 recoveredValue1944 = (int)(recoveredValue1916);
                        recoveredValue1945 = (int)(recoveredValue1918);
                                 break joinrecoveredValue1922;
                              } else {
                                 int recoveredValue1924 = (recoveredValue1916 % 16);
                                 int recoveredValue1925 = recoveredValue1924;
                                 int recoveredValue1934;
                                 joinrecoveredValue1926: {
                           if (recoveredValue1924 == 0) {
                                    recoveredValue1934 = (int)(recoveredValue1916);
                                    break joinrecoveredValue1926;
                                 } else {
                                    int recoveredValue1928 = (recoveredValue1916 + 8);
                                    int recoveredValue1929 = (recoveredValue1928 / 16);
                                    int recoveredValue1930 = (16 * recoveredValue1929);
                                    int recoveredValue1931 = java.lang.Math.max((int)(recoveredValue1930), (int)(16));
                                    int recoveredValue1932 = recoveredValue1931;
                                    recoveredValue1934 = (int)(recoveredValue1932);
                                    break joinrecoveredValue1926;
                                 }
                                 }
                                 int recoveredValue1935 = (recoveredValue1918 % 16);
                                 int recoveredValue1936 = recoveredValue1935;
                                 if (recoveredValue1935 == 0) {
                                    recoveredValue1944 = (int)(recoveredValue1934);
                        recoveredValue1945 = (int)(recoveredValue1918);
                                    break joinrecoveredValue1922;
                                 } else {
                                    int recoveredValue1938 = (recoveredValue1918 + 8);
                                    int recoveredValue1939 = (recoveredValue1938 / 16);
                                    int recoveredValue1940 = (16 * recoveredValue1939);
                                    int recoveredValue1941 = java.lang.Math.max((int)(recoveredValue1940), (int)(16));
                                    int recoveredValue1942 = recoveredValue1941;
                                    recoveredValue1944 = (int)(recoveredValue1934);
                        recoveredValue1945 = (int)(recoveredValue1942);
                                    break joinrecoveredValue1922;
                                 }
                              }
                              }
                              recoveredValue1996 = (long)(recoveredValue1914);
                  recoveredValue1997 = (int)(recoveredValue1944);
                  recoveredValue1998 = (int)(recoveredValue1945);
                              break joinrecoveredValue1921;
                           } else {
                              int recoveredValue1947 = recoveredValue1883;
                              int recoveredValue1948 = recoveredValue1886;
                              recoveredValue1996 = (long)(recoveredValue1914);
                  recoveredValue1997 = (int)(recoveredValue1947);
                  recoveredValue1998 = (int)(recoveredValue1948);
                              break joinrecoveredValue1921;
                           }
                        } else {
                           int recoveredValue1957;
                           int recoveredValue1958;
                           joinrecoveredValue1950: {
                     if (recoveredValue67 != 1) {
                              int recoveredValue1951 = 2;
                              int recoveredValue1952 = 2;
                              recoveredValue1957 = (int)(recoveredValue1952);
                     recoveredValue1958 = (int)(recoveredValue1951);
                              break joinrecoveredValue1950;
                           } else {
                              int recoveredValue1954 = 1;
                              int recoveredValue1955 = 1;
                              recoveredValue1957 = (int)(recoveredValue1955);
                     recoveredValue1958 = (int)(recoveredValue1954);
                              break joinrecoveredValue1950;
                           }
                           }
                           long recoveredValue1992;
                           int recoveredValue1993;
                           int recoveredValue1994;
                           joinrecoveredValue1959: {
                     if (recoveredValue1919 == 0) {
                              long recoveredValue1960 = (long)(recoveredValue1886);
                              int recoveredValue1961 = (recoveredValue1914 > recoveredValue1960 ? 1 : recoveredValue1914 == recoveredValue1960 ? 0 : -1);
                              if (recoveredValue1961 >= 0) {
                                 recoveredValue1992 = (long)(recoveredValue1914);
                     recoveredValue1993 = (int)(recoveredValue1916);
                     recoveredValue1994 = (int)(recoveredValue1918);
                                 break joinrecoveredValue1959;
                              } else {
                                 int recoveredValue1963 = java.lang.Math.max((int)(recoveredValue1957), (int)(recoveredValue1958));
                                 int recoveredValue1964 = (8 * recoveredValue1963);
                                 int recoveredValue1965 = recoveredValue1964;
                                 int recoveredValue1966 = (recoveredValue1965 / 2);
                                 int recoveredValue1967 = (recoveredValue1918 + recoveredValue1966);
                                 int recoveredValue1968 = (recoveredValue1967 / recoveredValue1965);
                                 int recoveredValue1969 = (recoveredValue1965 * recoveredValue1968);
                                 int recoveredValue1970 = java.lang.Math.max((int)(recoveredValue1969), (int)(recoveredValue1965));
                                 int recoveredValue1971 = recoveredValue1970;
                                 long recoveredValue1972 = (long)(recoveredValue1970);
                                 long recoveredValue1973 = recoveredValue1972;
                                 recoveredValue1992 = (long)(recoveredValue1973);
                     recoveredValue1993 = (int)(recoveredValue1916);
                     recoveredValue1994 = (int)(recoveredValue1971);
                                 break joinrecoveredValue1959;
                              }
                           } else {
                              int recoveredValue1975 = (8 * recoveredValue1957);
                              int recoveredValue1976 = recoveredValue1975;
                              int recoveredValue1977 = (8 * recoveredValue1958);
                              int recoveredValue1978 = recoveredValue1977;
                              int recoveredValue1979 = (recoveredValue1976 / 2);
                              int recoveredValue1980 = (recoveredValue1916 + recoveredValue1979);
                              int recoveredValue1981 = (recoveredValue1980 / recoveredValue1976);
                              int recoveredValue1982 = (recoveredValue1976 * recoveredValue1981);
                              int recoveredValue1983 = java.lang.Math.max((int)(recoveredValue1982), (int)(recoveredValue1976));
                              int recoveredValue1984 = recoveredValue1983;
                              int recoveredValue1985 = (recoveredValue1978 / 2);
                              int recoveredValue1986 = (recoveredValue1918 + recoveredValue1985);
                              int recoveredValue1987 = (recoveredValue1986 / recoveredValue1978);
                              int recoveredValue1988 = (recoveredValue1978 * recoveredValue1987);
                              int recoveredValue1989 = java.lang.Math.max((int)(recoveredValue1988), (int)(recoveredValue1978));
                              int recoveredValue1990 = recoveredValue1989;
                              recoveredValue1992 = (long)(recoveredValue1914);
                     recoveredValue1993 = (int)(recoveredValue1984);
                     recoveredValue1994 = (int)(recoveredValue1990);
                              break joinrecoveredValue1959;
                           }
                           }
                           recoveredValue1996 = (long)(recoveredValue1992);
                  recoveredValue1997 = (int)(recoveredValue1993);
                  recoveredValue1998 = (int)(recoveredValue1994);
                           break joinrecoveredValue1921;
                        }
                        }
                        int recoveredValue1999 = (recoveredValue1883 + recoveredValue1997);
                        int recoveredValue2000 = (recoveredValue1999 - 1);
                        int recoveredValue2001 = (recoveredValue2000 / recoveredValue1997);
                        int recoveredValue2002 = recoveredValue2001;
                        int recoveredValue2003 = (recoveredValue1886 + recoveredValue1998);
                        int recoveredValue2004 = (recoveredValue2003 - 1);
                        int recoveredValue2005 = (recoveredValue2004 / recoveredValue1998);
                        int recoveredValue2006 = recoveredValue2005;
                        joinrecoveredValue2007: {
                  if (recoveredValue1919 != 0) {
                           
                           break joinrecoveredValue2007;
                        } else {
                           boolean recoveredValue2009 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                           boolean recoveredValue2010 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                           boolean recoveredValue2011 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                           boolean recoveredValue2012 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue1996));
                           long[] recoveredValue2013 = new long[1];
                           long recoveredValue2014 = (long)(recoveredValue2006);
                           recoveredValue2013[0] = recoveredValue2014;
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue2013));
                           long[] recoveredValue2015 = new long[1];
                           long recoveredValue2016 = (long)(recoveredValue2006);
                           recoveredValue2015[0] = recoveredValue2016;
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue2015));
                           
                           break joinrecoveredValue2007;
                        }
                        }
                        return (com.spire.presentation.packages.sprxhea)(arg1);
                     }
                  }
               } else {
                  int recoveredValue2018 = recoveredValue1227 + (1);
                  recoveredValue1225[recoveredValue1227] = recoveredValue1222;
                  int recoveredValue2019 = (int)(recoveredValue2018);
                  int recoveredValue2020 = (int)(recoveredValue2018);
                  recoveredValue1227 = recoveredValue2019;
                  recoveredValue1228 = recoveredValue2020;
                  continue looprecoveredValue1229;
               }
            }
         } else {
            if (recoveredValue353 != 32) {
               int[] recoveredValue2021 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2580__u00AE__uFEFF__u2014_();
               int[] recoveredValue2022 = recoveredValue2021;
               joinrecoveredValue2023: {
         if (recoveredValue38 == null) {
                  boolean recoveredValue2024 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(338));
                  
                  break joinrecoveredValue2023;
               } else {
                  short recoveredValue2026 = recoveredValue38[0];
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2521__u00AE__uFEFF__u2014_((int)(recoveredValue2026));
                  
                  break joinrecoveredValue2023;
               }
               }
               ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2122__u00A9__uFEFF__u2014_((int[])(recoveredValue394));
               if (recoveredValue222 != 3) {
                  boolean recoveredValue2028 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
                  com.spire.presentation.packages.sprxpea recoveredValue2029 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                  com.spire.presentation.packages.sprxpea recoveredValue2030 = recoveredValue2029;
                  com.spire.presentation.packages.sprxpea recoveredValue2031 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                  com.spire.presentation.packages.sprxpea recoveredValue2032 = recoveredValue2031;
                  joinrecoveredValue2033: {
            if (recoveredValue2030 != null) {
                     if (recoveredValue2030 != null) {
                        joinrecoveredValue2034: {
                  if (recoveredValue2030 == null) {
                           
                           break joinrecoveredValue2034;
                        } else {
                           if (recoveredValue2032 != null) {
                              
                              break joinrecoveredValue2034;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue2037 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2037));
                              
                              break joinrecoveredValue2034;
                           }
                        }
                        }
                        
                        break joinrecoveredValue2033;
                     } else {
                        if (recoveredValue2032 == null) {
                           joinrecoveredValue2040: {
                     if (recoveredValue2030 == null) {
                              
                              break joinrecoveredValue2040;
                           } else {
                              if (recoveredValue2032 != null) {
                                 
                                 break joinrecoveredValue2040;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2043 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2043));
                                 
                                 break joinrecoveredValue2040;
                              }
                           }
                           }
                           
                           break joinrecoveredValue2033;
                        } else {
                           com.spire.presentation.packages.sprovea recoveredValue2046 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2046));
                           
                           break joinrecoveredValue2033;
                        }
                     }
                  } else {
                     if (recoveredValue2032 != null) {
                        if (recoveredValue2030 != null) {
                           joinrecoveredValue2048: {
                     if (recoveredValue2030 == null) {
                              
                              break joinrecoveredValue2048;
                           } else {
                              if (recoveredValue2032 != null) {
                                 
                                 break joinrecoveredValue2048;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2051 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2051));
                                 
                                 break joinrecoveredValue2048;
                              }
                           }
                           }
                           
                           break joinrecoveredValue2033;
                        } else {
                           if (recoveredValue2032 == null) {
                              joinrecoveredValue2054: {
                        if (recoveredValue2030 == null) {
                                 
                                 break joinrecoveredValue2054;
                              } else {
                                 if (recoveredValue2032 != null) {
                                    
                                    break joinrecoveredValue2054;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2057 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2057));
                                    
                                    break joinrecoveredValue2054;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue2033;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue2060 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2060));
                              
                              break joinrecoveredValue2033;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprxpea recoveredValue2062 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                        com.spire.presentation.packages.sprxpea recoveredValue2063 = recoveredValue2062;
                        com.spire.presentation.packages.sprovea[] recoveredValue2064 = new com.spire.presentation.packages.sprovea[1];
                        com.spire.presentation.packages.sprovea[] recoveredValue2065 = recoveredValue2064;
                        joinrecoveredValue2066: {
                  if (recoveredValue2063 != null) {
                           int recoveredValue2067 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                           int recoveredValue2068 = recoveredValue2067;
                           int recoveredValue2069 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                           int recoveredValue2070 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                           int recoveredValue2071 = java.lang.Math.max((int)(recoveredValue2069), (int)(recoveredValue2070));
                           int recoveredValue2072 = recoveredValue2071;
                           switch ((int)(recoveredValue2068)) {
                              case 2: {
                              com.spire.presentation.packages.sprovea[] recoveredValue2073 = (com.spire.presentation.packages.sprovea[])(recoveredValue2065);
                              looprecoveredValue2074: while (true) {
                                 com.spire.presentation.packages.sprovea recoveredValue2077 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2072))), (long)(4L));
                                 ((java.lang.Object[])(recoveredValue2073))[0] = recoveredValue2077;
                                 
                                 break joinrecoveredValue2066;
                              }
                              }
                              case 3: {
                              com.spire.presentation.packages.sprovea recoveredValue2084 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2072))))))))), (long)(1016L));
                              ((java.lang.Object[])(recoveredValue2065))[0] = recoveredValue2084;
                              
                              break joinrecoveredValue2066;
                              }
                              default: {
                              com.spire.presentation.packages.sprovea recoveredValue2087 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                              ((java.lang.Object[])(recoveredValue2065))[0] = recoveredValue2087;
                              
                              break joinrecoveredValue2066;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprxpea recoveredValue2089 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                           if (recoveredValue2089 != null) {
                              int recoveredValue2090 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                              int recoveredValue2091 = recoveredValue2090;
                              int recoveredValue2092 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                              int recoveredValue2093 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                              int recoveredValue2094 = java.lang.Math.max((int)(recoveredValue2092), (int)(recoveredValue2093));
                              int recoveredValue2095 = recoveredValue2094;
                              switch ((int)(recoveredValue2091)) {
                                 case 2: {
                                 com.spire.presentation.packages.sprovea[] recoveredValue2096 = (com.spire.presentation.packages.sprovea[])(recoveredValue2065);
                                 looprecoveredValue2097: while (true) {
                                    com.spire.presentation.packages.sprovea recoveredValue2100 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2095))), (long)(4L));
                                    ((java.lang.Object[])(recoveredValue2096))[0] = recoveredValue2100;
                                    
                                    break joinrecoveredValue2066;
                                 }
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprovea recoveredValue2107 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2095))))))))), (long)(1016L));
                                 ((java.lang.Object[])(recoveredValue2065))[0] = recoveredValue2107;
                                 
                                 break joinrecoveredValue2066;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprovea recoveredValue2110 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                 ((java.lang.Object[])(recoveredValue2065))[0] = recoveredValue2110;
                                 
                                 break joinrecoveredValue2066;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxpea recoveredValue2112 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                              if (recoveredValue2112 != null) {
                                 int recoveredValue2113 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                 int recoveredValue2114 = recoveredValue2113;
                                 int recoveredValue2115 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                 int recoveredValue2116 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                 int recoveredValue2117 = java.lang.Math.max((int)(recoveredValue2115), (int)(recoveredValue2116));
                                 int recoveredValue2118 = recoveredValue2117;
                                 switch ((int)(recoveredValue2114)) {
                                    case 2: {
                                    com.spire.presentation.packages.sprovea[] recoveredValue2119 = (com.spire.presentation.packages.sprovea[])(recoveredValue2065);
                                    looprecoveredValue2120: while (true) {
                                       com.spire.presentation.packages.sprovea recoveredValue2123 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2118))), (long)(4L));
                                       ((java.lang.Object[])(recoveredValue2119))[0] = recoveredValue2123;
                                       
                                       break joinrecoveredValue2066;
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprovea recoveredValue2130 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2118))))))))), (long)(1016L));
                                    ((java.lang.Object[])(recoveredValue2065))[0] = recoveredValue2130;
                                    
                                    break joinrecoveredValue2066;
                                    }
                                    default: {
                                    com.spire.presentation.packages.sprovea recoveredValue2133 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue2065))[0] = recoveredValue2133;
                                    
                                    break joinrecoveredValue2066;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2136 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                 ((java.lang.Object[])(recoveredValue2065))[0] = recoveredValue2136;
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                 
                                 break joinrecoveredValue2066;
                              }
                           }
                        }
                        }
                        com.spire.presentation.packages.sprovea recoveredValue2138 = recoveredValue2065[0];
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2138));
                        com.spire.presentation.packages.sprovea recoveredValue2139 = recoveredValue2065[0];
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2139));
                        
                        break joinrecoveredValue2033;
                     }
                  }
                  }
                  int recoveredValue2141 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                  int recoveredValue2142 = recoveredValue2141;
                  long recoveredValue2143 = (long)(recoveredValue2142);
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue2143));
                  int recoveredValue2144 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                  int recoveredValue2145 = recoveredValue2144;
                  long recoveredValue2146 = (long)(recoveredValue2144);
                  ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue2146));
                  com.spire.presentation.packages.sprxpea recoveredValue2147 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                  long recoveredValue2169;
                  long recoveredValue2170;
                  joinrecoveredValue2148: {
            if (recoveredValue2147 == null) {
                     int recoveredValue2149 = (recoveredValue67 + recoveredValue68);
                     int recoveredValue2150 = (recoveredValue353 * recoveredValue2149);
                     int recoveredValue2151 = recoveredValue2150;
                     int recoveredValue2152 = (recoveredValue2150 * recoveredValue2142);
                     int recoveredValue2153 = (recoveredValue2152 + 7);
                     int recoveredValue2154 = (recoveredValue2153 / 8);
                     int recoveredValue2155 = recoveredValue2154;
                     int recoveredValue2156 = (8192 / recoveredValue2155);
                     int recoveredValue2157 = java.lang.Math.max((int)(recoveredValue2156), (int)(1));
                     int recoveredValue2158 = java.lang.Math.max((int)(recoveredValue2157), (int)(8));
                     long recoveredValue2159 = (long)(recoveredValue2158);
                     long recoveredValue2160 = recoveredValue2159;
                     recoveredValue2169 = (long)(recoveredValue2160);
            recoveredValue2170 = (long)(recoveredValue2160);
                     break joinrecoveredValue2148;
                  } else {
                     long recoveredValue2162 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                     long recoveredValue2163 = recoveredValue2162;
                     int recoveredValue2164 = (recoveredValue2162 > 0L ? 1 : recoveredValue2162 == 0L ? 0 : -1);
                     if (recoveredValue2164 >= 0) {
                        recoveredValue2169 = (long)(recoveredValue2163);
            recoveredValue2170 = (long)(recoveredValue2163);
                        break joinrecoveredValue2148;
                     } else {
                        long recoveredValue2166 = (long)(recoveredValue2145);
                        long recoveredValue2167 = recoveredValue2166;
                        recoveredValue2169 = (long)(recoveredValue2167);
            recoveredValue2170 = (long)(recoveredValue2166);
                        break joinrecoveredValue2148;
                     }
                  }
                  }
                  long recoveredValue2171 = (long)(recoveredValue2145);
                  long recoveredValue2172 = java.lang.Math.min((long)(recoveredValue2170), (long)(recoveredValue2171));
                  long recoveredValue2173 = recoveredValue2172;
                  int recoveredValue2174 = 0;
                  int recoveredValue2175 = recoveredValue2142;
                  int recoveredValue2176 = (int)(recoveredValue2173);
                  int recoveredValue2177 = recoveredValue2176;
                  int recoveredValue2178 = 0;
                  int recoveredValue2179 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                  long recoveredValue2255;
                  int recoveredValue2256;
                  int recoveredValue2257;
                  joinrecoveredValue2180: {
            if (recoveredValue2179 != 7) {
                     if (recoveredValue285 == 0) {
                        int recoveredValue2203;
                        int recoveredValue2204;
                        joinrecoveredValue2181: {
                  if (recoveredValue2178 == 0) {
                           recoveredValue2203 = (int)(recoveredValue2175);
                  recoveredValue2204 = (int)(recoveredValue2177);
                           break joinrecoveredValue2181;
                        } else {
                           int recoveredValue2183 = (recoveredValue2175 % 16);
                           int recoveredValue2184 = recoveredValue2183;
                           int recoveredValue2193;
                           joinrecoveredValue2185: {
                     if (recoveredValue2183 == 0) {
                              recoveredValue2193 = (int)(recoveredValue2175);
                              break joinrecoveredValue2185;
                           } else {
                              int recoveredValue2187 = (recoveredValue2175 + 8);
                              int recoveredValue2188 = (recoveredValue2187 / 16);
                              int recoveredValue2189 = (16 * recoveredValue2188);
                              int recoveredValue2190 = java.lang.Math.max((int)(recoveredValue2189), (int)(16));
                              int recoveredValue2191 = recoveredValue2190;
                              recoveredValue2193 = (int)(recoveredValue2191);
                              break joinrecoveredValue2185;
                           }
                           }
                           int recoveredValue2194 = (recoveredValue2177 % 16);
                           int recoveredValue2195 = recoveredValue2194;
                           if (recoveredValue2194 == 0) {
                              recoveredValue2203 = (int)(recoveredValue2193);
                  recoveredValue2204 = (int)(recoveredValue2177);
                              break joinrecoveredValue2181;
                           } else {
                              int recoveredValue2197 = (recoveredValue2177 + 8);
                              int recoveredValue2198 = (recoveredValue2197 / 16);
                              int recoveredValue2199 = (16 * recoveredValue2198);
                              int recoveredValue2200 = java.lang.Math.max((int)(recoveredValue2199), (int)(16));
                              int recoveredValue2201 = recoveredValue2200;
                              recoveredValue2203 = (int)(recoveredValue2193);
                  recoveredValue2204 = (int)(recoveredValue2201);
                              break joinrecoveredValue2181;
                           }
                        }
                        }
                        recoveredValue2255 = (long)(recoveredValue2173);
            recoveredValue2256 = (int)(recoveredValue2203);
            recoveredValue2257 = (int)(recoveredValue2204);
                        break joinrecoveredValue2180;
                     } else {
                        int recoveredValue2206 = recoveredValue2142;
                        int recoveredValue2207 = recoveredValue2145;
                        recoveredValue2255 = (long)(recoveredValue2173);
            recoveredValue2256 = (int)(recoveredValue2206);
            recoveredValue2257 = (int)(recoveredValue2207);
                        break joinrecoveredValue2180;
                     }
                  } else {
                     int recoveredValue2216;
                     int recoveredValue2217;
                     joinrecoveredValue2209: {
               if (recoveredValue67 != 1) {
                        int recoveredValue2210 = 2;
                        int recoveredValue2211 = 2;
                        recoveredValue2216 = (int)(recoveredValue2211);
               recoveredValue2217 = (int)(recoveredValue2210);
                        break joinrecoveredValue2209;
                     } else {
                        int recoveredValue2213 = 1;
                        int recoveredValue2214 = 1;
                        recoveredValue2216 = (int)(recoveredValue2214);
               recoveredValue2217 = (int)(recoveredValue2213);
                        break joinrecoveredValue2209;
                     }
                     }
                     long recoveredValue2251;
                     int recoveredValue2252;
                     int recoveredValue2253;
                     joinrecoveredValue2218: {
               if (recoveredValue2178 == 0) {
                        long recoveredValue2219 = (long)(recoveredValue2145);
                        int recoveredValue2220 = (recoveredValue2173 > recoveredValue2219 ? 1 : recoveredValue2173 == recoveredValue2219 ? 0 : -1);
                        if (recoveredValue2220 >= 0) {
                           recoveredValue2251 = (long)(recoveredValue2173);
               recoveredValue2252 = (int)(recoveredValue2175);
               recoveredValue2253 = (int)(recoveredValue2177);
                           break joinrecoveredValue2218;
                        } else {
                           int recoveredValue2222 = java.lang.Math.max((int)(recoveredValue2216), (int)(recoveredValue2217));
                           int recoveredValue2223 = (8 * recoveredValue2222);
                           int recoveredValue2224 = recoveredValue2223;
                           int recoveredValue2225 = (recoveredValue2224 / 2);
                           int recoveredValue2226 = (recoveredValue2177 + recoveredValue2225);
                           int recoveredValue2227 = (recoveredValue2226 / recoveredValue2224);
                           int recoveredValue2228 = (recoveredValue2224 * recoveredValue2227);
                           int recoveredValue2229 = java.lang.Math.max((int)(recoveredValue2228), (int)(recoveredValue2224));
                           int recoveredValue2230 = recoveredValue2229;
                           long recoveredValue2231 = (long)(recoveredValue2229);
                           long recoveredValue2232 = recoveredValue2231;
                           recoveredValue2251 = (long)(recoveredValue2232);
               recoveredValue2252 = (int)(recoveredValue2175);
               recoveredValue2253 = (int)(recoveredValue2230);
                           break joinrecoveredValue2218;
                        }
                     } else {
                        int recoveredValue2234 = (8 * recoveredValue2216);
                        int recoveredValue2235 = recoveredValue2234;
                        int recoveredValue2236 = (8 * recoveredValue2217);
                        int recoveredValue2237 = recoveredValue2236;
                        int recoveredValue2238 = (recoveredValue2235 / 2);
                        int recoveredValue2239 = (recoveredValue2175 + recoveredValue2238);
                        int recoveredValue2240 = (recoveredValue2239 / recoveredValue2235);
                        int recoveredValue2241 = (recoveredValue2235 * recoveredValue2240);
                        int recoveredValue2242 = java.lang.Math.max((int)(recoveredValue2241), (int)(recoveredValue2235));
                        int recoveredValue2243 = recoveredValue2242;
                        int recoveredValue2244 = (recoveredValue2237 / 2);
                        int recoveredValue2245 = (recoveredValue2177 + recoveredValue2244);
                        int recoveredValue2246 = (recoveredValue2245 / recoveredValue2237);
                        int recoveredValue2247 = (recoveredValue2237 * recoveredValue2246);
                        int recoveredValue2248 = java.lang.Math.max((int)(recoveredValue2247), (int)(recoveredValue2237));
                        int recoveredValue2249 = recoveredValue2248;
                        recoveredValue2251 = (long)(recoveredValue2173);
               recoveredValue2252 = (int)(recoveredValue2243);
               recoveredValue2253 = (int)(recoveredValue2249);
                        break joinrecoveredValue2218;
                     }
                     }
                     recoveredValue2255 = (long)(recoveredValue2251);
            recoveredValue2256 = (int)(recoveredValue2252);
            recoveredValue2257 = (int)(recoveredValue2253);
                     break joinrecoveredValue2180;
                  }
                  }
                  int recoveredValue2258 = (recoveredValue2142 + recoveredValue2256);
                  int recoveredValue2259 = (recoveredValue2258 - 1);
                  int recoveredValue2260 = (recoveredValue2259 / recoveredValue2256);
                  int recoveredValue2261 = recoveredValue2260;
                  int recoveredValue2262 = (recoveredValue2145 + recoveredValue2257);
                  int recoveredValue2263 = (recoveredValue2262 - 1);
                  int recoveredValue2264 = (recoveredValue2263 / recoveredValue2257);
                  int recoveredValue2265 = recoveredValue2264;
                  joinrecoveredValue2266: {
            if (recoveredValue2178 != 0) {
                     
                     break joinrecoveredValue2266;
                  } else {
                     boolean recoveredValue2268 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                     boolean recoveredValue2269 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                     boolean recoveredValue2270 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                     boolean recoveredValue2271 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue2255));
                     long[] recoveredValue2272 = new long[1];
                     long recoveredValue2273 = (long)(recoveredValue2265);
                     recoveredValue2272[0] = recoveredValue2273;
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue2272));
                     long[] recoveredValue2274 = new long[1];
                     long recoveredValue2275 = (long)(recoveredValue2265);
                     recoveredValue2274[0] = recoveredValue2275;
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue2274));
                     
                     break joinrecoveredValue2266;
                  }
                  }
                  return (com.spire.presentation.packages.sprxhea)(arg1);
               } else {
                  boolean recoveredValue2277 = ((java.lang.Object)(recoveredValue1) instanceof java.awt.image.IndexColorModel);
                  if ((recoveredValue2277 ? 1 : 0) == 0) {
                     boolean recoveredValue2278 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
                     com.spire.presentation.packages.sprxpea recoveredValue2279 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                     com.spire.presentation.packages.sprxpea recoveredValue2280 = recoveredValue2279;
                     com.spire.presentation.packages.sprxpea recoveredValue2281 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                     com.spire.presentation.packages.sprxpea recoveredValue2282 = recoveredValue2281;
                     joinrecoveredValue2283: {
               if (recoveredValue2280 != null) {
                        if (recoveredValue2280 != null) {
                           joinrecoveredValue2284: {
                     if (recoveredValue2280 == null) {
                              
                              break joinrecoveredValue2284;
                           } else {
                              if (recoveredValue2282 != null) {
                                 
                                 break joinrecoveredValue2284;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2287 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2287));
                                 
                                 break joinrecoveredValue2284;
                              }
                           }
                           }
                           
                           break joinrecoveredValue2283;
                        } else {
                           if (recoveredValue2282 == null) {
                              joinrecoveredValue2290: {
                        if (recoveredValue2280 == null) {
                                 
                                 break joinrecoveredValue2290;
                              } else {
                                 if (recoveredValue2282 != null) {
                                    
                                    break joinrecoveredValue2290;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2293 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2293));
                                    
                                    break joinrecoveredValue2290;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue2283;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue2296 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2296));
                              
                              break joinrecoveredValue2283;
                           }
                        }
                     } else {
                        if (recoveredValue2282 != null) {
                           if (recoveredValue2280 != null) {
                              joinrecoveredValue2298: {
                        if (recoveredValue2280 == null) {
                                 
                                 break joinrecoveredValue2298;
                              } else {
                                 if (recoveredValue2282 != null) {
                                    
                                    break joinrecoveredValue2298;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2301 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2301));
                                    
                                    break joinrecoveredValue2298;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue2283;
                           } else {
                              if (recoveredValue2282 == null) {
                                 joinrecoveredValue2304: {
                           if (recoveredValue2280 == null) {
                                    
                                    break joinrecoveredValue2304;
                                 } else {
                                    if (recoveredValue2282 != null) {
                                       
                                       break joinrecoveredValue2304;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue2307 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2307));
                                       
                                       break joinrecoveredValue2304;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue2283;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2310 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2310));
                                 
                                 break joinrecoveredValue2283;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprxpea recoveredValue2312 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                           com.spire.presentation.packages.sprxpea recoveredValue2313 = recoveredValue2312;
                           com.spire.presentation.packages.sprovea[] recoveredValue2314 = new com.spire.presentation.packages.sprovea[1];
                           com.spire.presentation.packages.sprovea[] recoveredValue2315 = recoveredValue2314;
                           joinrecoveredValue2316: {
                     if (recoveredValue2313 != null) {
                              int recoveredValue2317 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                              int recoveredValue2318 = recoveredValue2317;
                              int recoveredValue2319 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                              int recoveredValue2320 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                              int recoveredValue2321 = java.lang.Math.max((int)(recoveredValue2319), (int)(recoveredValue2320));
                              int recoveredValue2322 = recoveredValue2321;
                              switch ((int)(recoveredValue2318)) {
                                 case 2: {
                                 com.spire.presentation.packages.sprovea[] recoveredValue2323 = (com.spire.presentation.packages.sprovea[])(recoveredValue2315);
                                 looprecoveredValue2324: while (true) {
                                    com.spire.presentation.packages.sprovea recoveredValue2327 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2322))), (long)(4L));
                                    ((java.lang.Object[])(recoveredValue2323))[0] = recoveredValue2327;
                                    
                                    break joinrecoveredValue2316;
                                 }
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprovea recoveredValue2334 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2322))))))))), (long)(1016L));
                                 ((java.lang.Object[])(recoveredValue2315))[0] = recoveredValue2334;
                                 
                                 break joinrecoveredValue2316;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprovea recoveredValue2337 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                 ((java.lang.Object[])(recoveredValue2315))[0] = recoveredValue2337;
                                 
                                 break joinrecoveredValue2316;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxpea recoveredValue2339 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                              if (recoveredValue2339 != null) {
                                 int recoveredValue2340 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                 int recoveredValue2341 = recoveredValue2340;
                                 int recoveredValue2342 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                 int recoveredValue2343 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                 int recoveredValue2344 = java.lang.Math.max((int)(recoveredValue2342), (int)(recoveredValue2343));
                                 int recoveredValue2345 = recoveredValue2344;
                                 switch ((int)(recoveredValue2341)) {
                                    case 2: {
                                    com.spire.presentation.packages.sprovea[] recoveredValue2346 = (com.spire.presentation.packages.sprovea[])(recoveredValue2315);
                                    looprecoveredValue2347: while (true) {
                                       com.spire.presentation.packages.sprovea recoveredValue2350 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2345))), (long)(4L));
                                       ((java.lang.Object[])(recoveredValue2346))[0] = recoveredValue2350;
                                       
                                       break joinrecoveredValue2316;
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprovea recoveredValue2357 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2345))))))))), (long)(1016L));
                                    ((java.lang.Object[])(recoveredValue2315))[0] = recoveredValue2357;
                                    
                                    break joinrecoveredValue2316;
                                    }
                                    default: {
                                    com.spire.presentation.packages.sprovea recoveredValue2360 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue2315))[0] = recoveredValue2360;
                                    
                                    break joinrecoveredValue2316;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue2362 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                 if (recoveredValue2362 != null) {
                                    int recoveredValue2363 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue2364 = recoveredValue2363;
                                    int recoveredValue2365 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue2366 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue2367 = java.lang.Math.max((int)(recoveredValue2365), (int)(recoveredValue2366));
                                    int recoveredValue2368 = recoveredValue2367;
                                    switch ((int)(recoveredValue2364)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue2369 = (com.spire.presentation.packages.sprovea[])(recoveredValue2315);
                                       looprecoveredValue2370: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue2373 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2368))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue2369))[0] = recoveredValue2373;
                                          
                                          break joinrecoveredValue2316;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue2380 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2368))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue2315))[0] = recoveredValue2380;
                                       
                                       break joinrecoveredValue2316;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue2383 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue2315))[0] = recoveredValue2383;
                                       
                                       break joinrecoveredValue2316;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2386 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue2315))[0] = recoveredValue2386;
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                    
                                    break joinrecoveredValue2316;
                                 }
                              }
                           }
                           }
                           com.spire.presentation.packages.sprovea recoveredValue2388 = recoveredValue2315[0];
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2388));
                           com.spire.presentation.packages.sprovea recoveredValue2389 = recoveredValue2315[0];
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2389));
                           
                           break joinrecoveredValue2283;
                        }
                     }
                     }
                     int recoveredValue2391 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                     int recoveredValue2392 = recoveredValue2391;
                     long recoveredValue2393 = (long)(recoveredValue2392);
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue2393));
                     int recoveredValue2394 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                     int recoveredValue2395 = recoveredValue2394;
                     long recoveredValue2396 = (long)(recoveredValue2394);
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue2396));
                     com.spire.presentation.packages.sprxpea recoveredValue2397 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                     long recoveredValue2419;
                     long recoveredValue2420;
                     joinrecoveredValue2398: {
               if (recoveredValue2397 == null) {
                        int recoveredValue2399 = (recoveredValue67 + recoveredValue68);
                        int recoveredValue2400 = (recoveredValue353 * recoveredValue2399);
                        int recoveredValue2401 = recoveredValue2400;
                        int recoveredValue2402 = (recoveredValue2400 * recoveredValue2392);
                        int recoveredValue2403 = (recoveredValue2402 + 7);
                        int recoveredValue2404 = (recoveredValue2403 / 8);
                        int recoveredValue2405 = recoveredValue2404;
                        int recoveredValue2406 = (8192 / recoveredValue2405);
                        int recoveredValue2407 = java.lang.Math.max((int)(recoveredValue2406), (int)(1));
                        int recoveredValue2408 = java.lang.Math.max((int)(recoveredValue2407), (int)(8));
                        long recoveredValue2409 = (long)(recoveredValue2408);
                        long recoveredValue2410 = recoveredValue2409;
                        recoveredValue2419 = (long)(recoveredValue2410);
               recoveredValue2420 = (long)(recoveredValue2410);
                        break joinrecoveredValue2398;
                     } else {
                        long recoveredValue2412 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                        long recoveredValue2413 = recoveredValue2412;
                        int recoveredValue2414 = (recoveredValue2412 > 0L ? 1 : recoveredValue2412 == 0L ? 0 : -1);
                        if (recoveredValue2414 >= 0) {
                           recoveredValue2419 = (long)(recoveredValue2413);
               recoveredValue2420 = (long)(recoveredValue2413);
                           break joinrecoveredValue2398;
                        } else {
                           long recoveredValue2416 = (long)(recoveredValue2395);
                           long recoveredValue2417 = recoveredValue2416;
                           recoveredValue2419 = (long)(recoveredValue2417);
               recoveredValue2420 = (long)(recoveredValue2416);
                           break joinrecoveredValue2398;
                        }
                     }
                     }
                     long recoveredValue2421 = (long)(recoveredValue2395);
                     long recoveredValue2422 = java.lang.Math.min((long)(recoveredValue2420), (long)(recoveredValue2421));
                     long recoveredValue2423 = recoveredValue2422;
                     int recoveredValue2424 = 0;
                     int recoveredValue2425 = recoveredValue2392;
                     int recoveredValue2426 = (int)(recoveredValue2423);
                     int recoveredValue2427 = recoveredValue2426;
                     int recoveredValue2428 = 0;
                     int recoveredValue2429 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                     long recoveredValue2505;
                     int recoveredValue2506;
                     int recoveredValue2507;
                     joinrecoveredValue2430: {
               if (recoveredValue2429 != 7) {
                        if (recoveredValue285 == 0) {
                           int recoveredValue2453;
                           int recoveredValue2454;
                           joinrecoveredValue2431: {
                     if (recoveredValue2428 == 0) {
                              recoveredValue2453 = (int)(recoveredValue2425);
                     recoveredValue2454 = (int)(recoveredValue2427);
                              break joinrecoveredValue2431;
                           } else {
                              int recoveredValue2433 = (recoveredValue2425 % 16);
                              int recoveredValue2434 = recoveredValue2433;
                              int recoveredValue2443;
                              joinrecoveredValue2435: {
                        if (recoveredValue2433 == 0) {
                                 recoveredValue2443 = (int)(recoveredValue2425);
                                 break joinrecoveredValue2435;
                              } else {
                                 int recoveredValue2437 = (recoveredValue2425 + 8);
                                 int recoveredValue2438 = (recoveredValue2437 / 16);
                                 int recoveredValue2439 = (16 * recoveredValue2438);
                                 int recoveredValue2440 = java.lang.Math.max((int)(recoveredValue2439), (int)(16));
                                 int recoveredValue2441 = recoveredValue2440;
                                 recoveredValue2443 = (int)(recoveredValue2441);
                                 break joinrecoveredValue2435;
                              }
                              }
                              int recoveredValue2444 = (recoveredValue2427 % 16);
                              int recoveredValue2445 = recoveredValue2444;
                              if (recoveredValue2444 == 0) {
                                 recoveredValue2453 = (int)(recoveredValue2443);
                     recoveredValue2454 = (int)(recoveredValue2427);
                                 break joinrecoveredValue2431;
                              } else {
                                 int recoveredValue2447 = (recoveredValue2427 + 8);
                                 int recoveredValue2448 = (recoveredValue2447 / 16);
                                 int recoveredValue2449 = (16 * recoveredValue2448);
                                 int recoveredValue2450 = java.lang.Math.max((int)(recoveredValue2449), (int)(16));
                                 int recoveredValue2451 = recoveredValue2450;
                                 recoveredValue2453 = (int)(recoveredValue2443);
                     recoveredValue2454 = (int)(recoveredValue2451);
                                 break joinrecoveredValue2431;
                              }
                           }
                           }
                           recoveredValue2505 = (long)(recoveredValue2423);
               recoveredValue2506 = (int)(recoveredValue2453);
               recoveredValue2507 = (int)(recoveredValue2454);
                           break joinrecoveredValue2430;
                        } else {
                           int recoveredValue2456 = recoveredValue2392;
                           int recoveredValue2457 = recoveredValue2395;
                           recoveredValue2505 = (long)(recoveredValue2423);
               recoveredValue2506 = (int)(recoveredValue2456);
               recoveredValue2507 = (int)(recoveredValue2457);
                           break joinrecoveredValue2430;
                        }
                     } else {
                        int recoveredValue2466;
                        int recoveredValue2467;
                        joinrecoveredValue2459: {
                  if (recoveredValue67 != 1) {
                           int recoveredValue2460 = 2;
                           int recoveredValue2461 = 2;
                           recoveredValue2466 = (int)(recoveredValue2461);
                  recoveredValue2467 = (int)(recoveredValue2460);
                           break joinrecoveredValue2459;
                        } else {
                           int recoveredValue2463 = 1;
                           int recoveredValue2464 = 1;
                           recoveredValue2466 = (int)(recoveredValue2464);
                  recoveredValue2467 = (int)(recoveredValue2463);
                           break joinrecoveredValue2459;
                        }
                        }
                        long recoveredValue2501;
                        int recoveredValue2502;
                        int recoveredValue2503;
                        joinrecoveredValue2468: {
                  if (recoveredValue2428 == 0) {
                           long recoveredValue2469 = (long)(recoveredValue2395);
                           int recoveredValue2470 = (recoveredValue2423 > recoveredValue2469 ? 1 : recoveredValue2423 == recoveredValue2469 ? 0 : -1);
                           if (recoveredValue2470 >= 0) {
                              recoveredValue2501 = (long)(recoveredValue2423);
                  recoveredValue2502 = (int)(recoveredValue2425);
                  recoveredValue2503 = (int)(recoveredValue2427);
                              break joinrecoveredValue2468;
                           } else {
                              int recoveredValue2472 = java.lang.Math.max((int)(recoveredValue2466), (int)(recoveredValue2467));
                              int recoveredValue2473 = (8 * recoveredValue2472);
                              int recoveredValue2474 = recoveredValue2473;
                              int recoveredValue2475 = (recoveredValue2474 / 2);
                              int recoveredValue2476 = (recoveredValue2427 + recoveredValue2475);
                              int recoveredValue2477 = (recoveredValue2476 / recoveredValue2474);
                              int recoveredValue2478 = (recoveredValue2474 * recoveredValue2477);
                              int recoveredValue2479 = java.lang.Math.max((int)(recoveredValue2478), (int)(recoveredValue2474));
                              int recoveredValue2480 = recoveredValue2479;
                              long recoveredValue2481 = (long)(recoveredValue2479);
                              long recoveredValue2482 = recoveredValue2481;
                              recoveredValue2501 = (long)(recoveredValue2482);
                  recoveredValue2502 = (int)(recoveredValue2425);
                  recoveredValue2503 = (int)(recoveredValue2480);
                              break joinrecoveredValue2468;
                           }
                        } else {
                           int recoveredValue2484 = (8 * recoveredValue2466);
                           int recoveredValue2485 = recoveredValue2484;
                           int recoveredValue2486 = (8 * recoveredValue2467);
                           int recoveredValue2487 = recoveredValue2486;
                           int recoveredValue2488 = (recoveredValue2485 / 2);
                           int recoveredValue2489 = (recoveredValue2425 + recoveredValue2488);
                           int recoveredValue2490 = (recoveredValue2489 / recoveredValue2485);
                           int recoveredValue2491 = (recoveredValue2485 * recoveredValue2490);
                           int recoveredValue2492 = java.lang.Math.max((int)(recoveredValue2491), (int)(recoveredValue2485));
                           int recoveredValue2493 = recoveredValue2492;
                           int recoveredValue2494 = (recoveredValue2487 / 2);
                           int recoveredValue2495 = (recoveredValue2427 + recoveredValue2494);
                           int recoveredValue2496 = (recoveredValue2495 / recoveredValue2487);
                           int recoveredValue2497 = (recoveredValue2487 * recoveredValue2496);
                           int recoveredValue2498 = java.lang.Math.max((int)(recoveredValue2497), (int)(recoveredValue2487));
                           int recoveredValue2499 = recoveredValue2498;
                           recoveredValue2501 = (long)(recoveredValue2423);
                  recoveredValue2502 = (int)(recoveredValue2493);
                  recoveredValue2503 = (int)(recoveredValue2499);
                           break joinrecoveredValue2468;
                        }
                        }
                        recoveredValue2505 = (long)(recoveredValue2501);
               recoveredValue2506 = (int)(recoveredValue2502);
               recoveredValue2507 = (int)(recoveredValue2503);
                        break joinrecoveredValue2430;
                     }
                     }
                     int recoveredValue2508 = (recoveredValue2392 + recoveredValue2506);
                     int recoveredValue2509 = (recoveredValue2508 - 1);
                     int recoveredValue2510 = (recoveredValue2509 / recoveredValue2506);
                     int recoveredValue2511 = recoveredValue2510;
                     int recoveredValue2512 = (recoveredValue2395 + recoveredValue2507);
                     int recoveredValue2513 = (recoveredValue2512 - 1);
                     int recoveredValue2514 = (recoveredValue2513 / recoveredValue2507);
                     int recoveredValue2515 = recoveredValue2514;
                     joinrecoveredValue2516: {
               if (recoveredValue2428 != 0) {
                        
                        break joinrecoveredValue2516;
                     } else {
                        boolean recoveredValue2518 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                        boolean recoveredValue2519 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                        boolean recoveredValue2520 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                        boolean recoveredValue2521 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue2505));
                        long[] recoveredValue2522 = new long[1];
                        long recoveredValue2523 = (long)(recoveredValue2515);
                        recoveredValue2522[0] = recoveredValue2523;
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue2522));
                        long[] recoveredValue2524 = new long[1];
                        long recoveredValue2525 = (long)(recoveredValue2515);
                        recoveredValue2524[0] = recoveredValue2525;
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue2524));
                        
                        break joinrecoveredValue2516;
                     }
                     }
                     return (com.spire.presentation.packages.sprxhea)(arg1);
                  } else {
                     int recoveredValue2527 = recoveredValue394[0];
                     int recoveredValue2528 = (1 << recoveredValue2527);
                     int recoveredValue2529 = (3 * recoveredValue2528);
                     int[] recoveredValue2530 = new int[recoveredValue2529];
                     int[] recoveredValue2531 = recoveredValue2530;
                     java.awt.image.IndexColorModel recoveredValue2532 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue1));
                     java.awt.image.IndexColorModel recoveredValue2533 = recoveredValue2532;
                     int recoveredValue2534 = recoveredValue394[0];
                     int recoveredValue2535 = (1 << recoveredValue2534);
                     int recoveredValue2536 = recoveredValue2535;
                     int recoveredValue2537 = ((java.awt.image.IndexColorModel)(recoveredValue2533)).getMapSize();
                     int recoveredValue2538 = java.lang.Math.min((int)(recoveredValue2535), (int)(recoveredValue2537));
                     int recoveredValue2539 = recoveredValue2538;
                     int recoveredValue2540 = 0;
                     int recoveredValue2542 = (int)(recoveredValue2540);
                     int recoveredValue2543 = (int)(0);
                     int recoveredValue2561;
                     loopExitrecoveredValue2541: {
               looprecoveredValue2544: while (true) {
                        if (recoveredValue2543 >= recoveredValue2539) {
                           recoveredValue2561 = (int)(recoveredValue2542);
                           break loopExitrecoveredValue2541;
                        } else {
                           int recoveredValue2546 = ((java.awt.image.IndexColorModel)(recoveredValue2533)).getRed((int)(recoveredValue2542));
                           int recoveredValue2547 = (recoveredValue2546 * 65535);
                           int recoveredValue2548 = (recoveredValue2547 / 255);
                           recoveredValue2531[recoveredValue2542] = recoveredValue2548;
                           int recoveredValue2549 = (recoveredValue2536 + recoveredValue2542);
                           int recoveredValue2550 = ((java.awt.image.IndexColorModel)(recoveredValue2533)).getGreen((int)(recoveredValue2542));
                           int recoveredValue2551 = (recoveredValue2550 * 65535);
                           int recoveredValue2552 = (recoveredValue2551 / 255);
                           recoveredValue2531[recoveredValue2549] = recoveredValue2552;
                           int recoveredValue2553 = (2 * recoveredValue2536);
                           int recoveredValue2554 = (recoveredValue2553 + recoveredValue2542);
                           int recoveredValue2555 = ((java.awt.image.IndexColorModel)(recoveredValue2533)).getBlue((int)(recoveredValue2542));
                           int recoveredValue2556 = (recoveredValue2555 * 65535);
                           int recoveredValue2557 = (recoveredValue2556 / 255);
                           int recoveredValue2558 = recoveredValue2542 + (1);
                           recoveredValue2531[recoveredValue2554] = recoveredValue2557;
                           int recoveredValue2559 = (int)(recoveredValue2558);
                           int recoveredValue2560 = (int)(recoveredValue2558);
                           recoveredValue2542 = recoveredValue2559;
                           recoveredValue2543 = recoveredValue2560;
                           continue looprecoveredValue2544;
                        }
                     }
                     }
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2539__u00A9__uFEFF__u2014_((int[])(recoveredValue2531));
                     com.spire.presentation.packages.sprxpea recoveredValue2562 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                     com.spire.presentation.packages.sprxpea recoveredValue2563 = recoveredValue2562;
                     com.spire.presentation.packages.sprxpea recoveredValue2564 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                     com.spire.presentation.packages.sprxpea recoveredValue2565 = recoveredValue2564;
                     joinrecoveredValue2566: {
               if (recoveredValue2563 != null) {
                        if (recoveredValue2563 != null) {
                           joinrecoveredValue2567: {
                     if (recoveredValue2563 == null) {
                              
                              break joinrecoveredValue2567;
                           } else {
                              if (recoveredValue2565 != null) {
                                 
                                 break joinrecoveredValue2567;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2570 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2570));
                                 
                                 break joinrecoveredValue2567;
                              }
                           }
                           }
                           
                           break joinrecoveredValue2566;
                        } else {
                           if (recoveredValue2565 == null) {
                              joinrecoveredValue2573: {
                        if (recoveredValue2563 == null) {
                                 
                                 break joinrecoveredValue2573;
                              } else {
                                 if (recoveredValue2565 != null) {
                                    
                                    break joinrecoveredValue2573;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2576 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2576));
                                    
                                    break joinrecoveredValue2573;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue2566;
                           } else {
                              com.spire.presentation.packages.sprovea recoveredValue2579 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2579));
                              
                              break joinrecoveredValue2566;
                           }
                        }
                     } else {
                        if (recoveredValue2565 != null) {
                           if (recoveredValue2563 != null) {
                              joinrecoveredValue2581: {
                        if (recoveredValue2563 == null) {
                                 
                                 break joinrecoveredValue2581;
                              } else {
                                 if (recoveredValue2565 != null) {
                                    
                                    break joinrecoveredValue2581;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2584 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2584));
                                    
                                    break joinrecoveredValue2581;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue2566;
                           } else {
                              if (recoveredValue2565 == null) {
                                 joinrecoveredValue2587: {
                           if (recoveredValue2563 == null) {
                                    
                                    break joinrecoveredValue2587;
                                 } else {
                                    if (recoveredValue2565 != null) {
                                       
                                       break joinrecoveredValue2587;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue2590 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2590));
                                       
                                       break joinrecoveredValue2587;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue2566;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2593 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2593));
                                 
                                 break joinrecoveredValue2566;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprxpea recoveredValue2595 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                           com.spire.presentation.packages.sprxpea recoveredValue2596 = recoveredValue2595;
                           com.spire.presentation.packages.sprovea[] recoveredValue2597 = new com.spire.presentation.packages.sprovea[1];
                           com.spire.presentation.packages.sprovea[] recoveredValue2598 = recoveredValue2597;
                           joinrecoveredValue2599: {
                     if (recoveredValue2596 != null) {
                              int recoveredValue2600 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                              int recoveredValue2601 = recoveredValue2600;
                              int recoveredValue2602 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                              int recoveredValue2603 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                              int recoveredValue2604 = java.lang.Math.max((int)(recoveredValue2602), (int)(recoveredValue2603));
                              int recoveredValue2605 = recoveredValue2604;
                              switch ((int)(recoveredValue2601)) {
                                 case 2: {
                                 com.spire.presentation.packages.sprovea[] recoveredValue2606 = (com.spire.presentation.packages.sprovea[])(recoveredValue2598);
                                 looprecoveredValue2607: while (true) {
                                    com.spire.presentation.packages.sprovea recoveredValue2610 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2605))), (long)(4L));
                                    ((java.lang.Object[])(recoveredValue2606))[0] = recoveredValue2610;
                                    
                                    break joinrecoveredValue2599;
                                 }
                                 }
                                 case 3: {
                                 com.spire.presentation.packages.sprovea recoveredValue2617 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2605))))))))), (long)(1016L));
                                 ((java.lang.Object[])(recoveredValue2598))[0] = recoveredValue2617;
                                 
                                 break joinrecoveredValue2599;
                                 }
                                 default: {
                                 com.spire.presentation.packages.sprovea recoveredValue2620 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                 ((java.lang.Object[])(recoveredValue2598))[0] = recoveredValue2620;
                                 
                                 break joinrecoveredValue2599;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxpea recoveredValue2622 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                              if (recoveredValue2622 != null) {
                                 int recoveredValue2623 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                 int recoveredValue2624 = recoveredValue2623;
                                 int recoveredValue2625 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                 int recoveredValue2626 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                 int recoveredValue2627 = java.lang.Math.max((int)(recoveredValue2625), (int)(recoveredValue2626));
                                 int recoveredValue2628 = recoveredValue2627;
                                 switch ((int)(recoveredValue2624)) {
                                    case 2: {
                                    com.spire.presentation.packages.sprovea[] recoveredValue2629 = (com.spire.presentation.packages.sprovea[])(recoveredValue2598);
                                    looprecoveredValue2630: while (true) {
                                       com.spire.presentation.packages.sprovea recoveredValue2633 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2628))), (long)(4L));
                                       ((java.lang.Object[])(recoveredValue2629))[0] = recoveredValue2633;
                                       
                                       break joinrecoveredValue2599;
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprovea recoveredValue2640 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2628))))))))), (long)(1016L));
                                    ((java.lang.Object[])(recoveredValue2598))[0] = recoveredValue2640;
                                    
                                    break joinrecoveredValue2599;
                                    }
                                    default: {
                                    com.spire.presentation.packages.sprovea recoveredValue2643 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue2598))[0] = recoveredValue2643;
                                    
                                    break joinrecoveredValue2599;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue2645 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                 if (recoveredValue2645 != null) {
                                    int recoveredValue2646 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue2647 = recoveredValue2646;
                                    int recoveredValue2648 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue2649 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue2650 = java.lang.Math.max((int)(recoveredValue2648), (int)(recoveredValue2649));
                                    int recoveredValue2651 = recoveredValue2650;
                                    switch ((int)(recoveredValue2647)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue2652 = (com.spire.presentation.packages.sprovea[])(recoveredValue2598);
                                       looprecoveredValue2653: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue2656 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2651))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue2652))[0] = recoveredValue2656;
                                          
                                          break joinrecoveredValue2599;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue2663 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2651))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue2598))[0] = recoveredValue2663;
                                       
                                       break joinrecoveredValue2599;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue2666 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue2598))[0] = recoveredValue2666;
                                       
                                       break joinrecoveredValue2599;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2669 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue2598))[0] = recoveredValue2669;
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                    
                                    break joinrecoveredValue2599;
                                 }
                              }
                           }
                           }
                           com.spire.presentation.packages.sprovea recoveredValue2671 = recoveredValue2598[0];
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2671));
                           com.spire.presentation.packages.sprovea recoveredValue2672 = recoveredValue2598[0];
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2672));
                           
                           break joinrecoveredValue2566;
                        }
                     }
                     }
                     int recoveredValue2674 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                     int recoveredValue2675 = recoveredValue2674;
                     long recoveredValue2676 = (long)(recoveredValue2675);
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue2676));
                     int recoveredValue2677 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                     int recoveredValue2678 = recoveredValue2677;
                     long recoveredValue2679 = (long)(recoveredValue2677);
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue2679));
                     com.spire.presentation.packages.sprxpea recoveredValue2680 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                     long recoveredValue2702;
                     long recoveredValue2703;
                     joinrecoveredValue2681: {
               if (recoveredValue2680 == null) {
                        int recoveredValue2682 = (recoveredValue67 + recoveredValue68);
                        int recoveredValue2683 = (recoveredValue353 * recoveredValue2682);
                        int recoveredValue2684 = recoveredValue2683;
                        int recoveredValue2685 = (recoveredValue2683 * recoveredValue2675);
                        int recoveredValue2686 = (recoveredValue2685 + 7);
                        int recoveredValue2687 = (recoveredValue2686 / 8);
                        int recoveredValue2688 = recoveredValue2687;
                        int recoveredValue2689 = (8192 / recoveredValue2688);
                        int recoveredValue2690 = java.lang.Math.max((int)(recoveredValue2689), (int)(1));
                        int recoveredValue2691 = java.lang.Math.max((int)(recoveredValue2690), (int)(8));
                        long recoveredValue2692 = (long)(recoveredValue2691);
                        long recoveredValue2693 = recoveredValue2692;
                        recoveredValue2702 = (long)(recoveredValue2693);
               recoveredValue2703 = (long)(recoveredValue2693);
                        break joinrecoveredValue2681;
                     } else {
                        long recoveredValue2695 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                        long recoveredValue2696 = recoveredValue2695;
                        int recoveredValue2697 = (recoveredValue2695 > 0L ? 1 : recoveredValue2695 == 0L ? 0 : -1);
                        if (recoveredValue2697 >= 0) {
                           recoveredValue2702 = (long)(recoveredValue2696);
               recoveredValue2703 = (long)(recoveredValue2696);
                           break joinrecoveredValue2681;
                        } else {
                           long recoveredValue2699 = (long)(recoveredValue2678);
                           long recoveredValue2700 = recoveredValue2699;
                           recoveredValue2702 = (long)(recoveredValue2700);
               recoveredValue2703 = (long)(recoveredValue2699);
                           break joinrecoveredValue2681;
                        }
                     }
                     }
                     long recoveredValue2704 = (long)(recoveredValue2678);
                     long recoveredValue2705 = java.lang.Math.min((long)(recoveredValue2703), (long)(recoveredValue2704));
                     long recoveredValue2706 = recoveredValue2705;
                     int recoveredValue2707 = 0;
                     int recoveredValue2708 = recoveredValue2675;
                     int recoveredValue2709 = (int)(recoveredValue2706);
                     int recoveredValue2710 = recoveredValue2709;
                     int recoveredValue2711 = 0;
                     int recoveredValue2712 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                     long recoveredValue2788;
                     int recoveredValue2789;
                     int recoveredValue2790;
                     joinrecoveredValue2713: {
               if (recoveredValue2712 != 7) {
                        if (recoveredValue285 == 0) {
                           int recoveredValue2736;
                           int recoveredValue2737;
                           joinrecoveredValue2714: {
                     if (recoveredValue2711 == 0) {
                              recoveredValue2736 = (int)(recoveredValue2708);
                     recoveredValue2737 = (int)(recoveredValue2710);
                              break joinrecoveredValue2714;
                           } else {
                              int recoveredValue2716 = (recoveredValue2708 % 16);
                              int recoveredValue2717 = recoveredValue2716;
                              int recoveredValue2726;
                              joinrecoveredValue2718: {
                        if (recoveredValue2716 == 0) {
                                 recoveredValue2726 = (int)(recoveredValue2708);
                                 break joinrecoveredValue2718;
                              } else {
                                 int recoveredValue2720 = (recoveredValue2708 + 8);
                                 int recoveredValue2721 = (recoveredValue2720 / 16);
                                 int recoveredValue2722 = (16 * recoveredValue2721);
                                 int recoveredValue2723 = java.lang.Math.max((int)(recoveredValue2722), (int)(16));
                                 int recoveredValue2724 = recoveredValue2723;
                                 recoveredValue2726 = (int)(recoveredValue2724);
                                 break joinrecoveredValue2718;
                              }
                              }
                              int recoveredValue2727 = (recoveredValue2710 % 16);
                              int recoveredValue2728 = recoveredValue2727;
                              if (recoveredValue2727 == 0) {
                                 recoveredValue2736 = (int)(recoveredValue2726);
                     recoveredValue2737 = (int)(recoveredValue2710);
                                 break joinrecoveredValue2714;
                              } else {
                                 int recoveredValue2730 = (recoveredValue2710 + 8);
                                 int recoveredValue2731 = (recoveredValue2730 / 16);
                                 int recoveredValue2732 = (16 * recoveredValue2731);
                                 int recoveredValue2733 = java.lang.Math.max((int)(recoveredValue2732), (int)(16));
                                 int recoveredValue2734 = recoveredValue2733;
                                 recoveredValue2736 = (int)(recoveredValue2726);
                     recoveredValue2737 = (int)(recoveredValue2734);
                                 break joinrecoveredValue2714;
                              }
                           }
                           }
                           recoveredValue2788 = (long)(recoveredValue2706);
               recoveredValue2789 = (int)(recoveredValue2736);
               recoveredValue2790 = (int)(recoveredValue2737);
                           break joinrecoveredValue2713;
                        } else {
                           int recoveredValue2739 = recoveredValue2675;
                           int recoveredValue2740 = recoveredValue2678;
                           recoveredValue2788 = (long)(recoveredValue2706);
               recoveredValue2789 = (int)(recoveredValue2739);
               recoveredValue2790 = (int)(recoveredValue2740);
                           break joinrecoveredValue2713;
                        }
                     } else {
                        int recoveredValue2749;
                        int recoveredValue2750;
                        joinrecoveredValue2742: {
                  if (recoveredValue67 != 1) {
                           int recoveredValue2743 = 2;
                           int recoveredValue2744 = 2;
                           recoveredValue2749 = (int)(recoveredValue2744);
                  recoveredValue2750 = (int)(recoveredValue2743);
                           break joinrecoveredValue2742;
                        } else {
                           int recoveredValue2746 = 1;
                           int recoveredValue2747 = 1;
                           recoveredValue2749 = (int)(recoveredValue2747);
                  recoveredValue2750 = (int)(recoveredValue2746);
                           break joinrecoveredValue2742;
                        }
                        }
                        long recoveredValue2784;
                        int recoveredValue2785;
                        int recoveredValue2786;
                        joinrecoveredValue2751: {
                  if (recoveredValue2711 == 0) {
                           long recoveredValue2752 = (long)(recoveredValue2678);
                           int recoveredValue2753 = (recoveredValue2706 > recoveredValue2752 ? 1 : recoveredValue2706 == recoveredValue2752 ? 0 : -1);
                           if (recoveredValue2753 >= 0) {
                              recoveredValue2784 = (long)(recoveredValue2706);
                  recoveredValue2785 = (int)(recoveredValue2708);
                  recoveredValue2786 = (int)(recoveredValue2710);
                              break joinrecoveredValue2751;
                           } else {
                              int recoveredValue2755 = java.lang.Math.max((int)(recoveredValue2749), (int)(recoveredValue2750));
                              int recoveredValue2756 = (8 * recoveredValue2755);
                              int recoveredValue2757 = recoveredValue2756;
                              int recoveredValue2758 = (recoveredValue2757 / 2);
                              int recoveredValue2759 = (recoveredValue2710 + recoveredValue2758);
                              int recoveredValue2760 = (recoveredValue2759 / recoveredValue2757);
                              int recoveredValue2761 = (recoveredValue2757 * recoveredValue2760);
                              int recoveredValue2762 = java.lang.Math.max((int)(recoveredValue2761), (int)(recoveredValue2757));
                              int recoveredValue2763 = recoveredValue2762;
                              long recoveredValue2764 = (long)(recoveredValue2762);
                              long recoveredValue2765 = recoveredValue2764;
                              recoveredValue2784 = (long)(recoveredValue2765);
                  recoveredValue2785 = (int)(recoveredValue2708);
                  recoveredValue2786 = (int)(recoveredValue2763);
                              break joinrecoveredValue2751;
                           }
                        } else {
                           int recoveredValue2767 = (8 * recoveredValue2749);
                           int recoveredValue2768 = recoveredValue2767;
                           int recoveredValue2769 = (8 * recoveredValue2750);
                           int recoveredValue2770 = recoveredValue2769;
                           int recoveredValue2771 = (recoveredValue2768 / 2);
                           int recoveredValue2772 = (recoveredValue2708 + recoveredValue2771);
                           int recoveredValue2773 = (recoveredValue2772 / recoveredValue2768);
                           int recoveredValue2774 = (recoveredValue2768 * recoveredValue2773);
                           int recoveredValue2775 = java.lang.Math.max((int)(recoveredValue2774), (int)(recoveredValue2768));
                           int recoveredValue2776 = recoveredValue2775;
                           int recoveredValue2777 = (recoveredValue2770 / 2);
                           int recoveredValue2778 = (recoveredValue2710 + recoveredValue2777);
                           int recoveredValue2779 = (recoveredValue2778 / recoveredValue2770);
                           int recoveredValue2780 = (recoveredValue2770 * recoveredValue2779);
                           int recoveredValue2781 = java.lang.Math.max((int)(recoveredValue2780), (int)(recoveredValue2770));
                           int recoveredValue2782 = recoveredValue2781;
                           recoveredValue2784 = (long)(recoveredValue2706);
                  recoveredValue2785 = (int)(recoveredValue2776);
                  recoveredValue2786 = (int)(recoveredValue2782);
                           break joinrecoveredValue2751;
                        }
                        }
                        recoveredValue2788 = (long)(recoveredValue2784);
               recoveredValue2789 = (int)(recoveredValue2785);
               recoveredValue2790 = (int)(recoveredValue2786);
                        break joinrecoveredValue2713;
                     }
                     }
                     int recoveredValue2791 = (recoveredValue2675 + recoveredValue2789);
                     int recoveredValue2792 = (recoveredValue2791 - 1);
                     int recoveredValue2793 = (recoveredValue2792 / recoveredValue2789);
                     int recoveredValue2794 = recoveredValue2793;
                     int recoveredValue2795 = (recoveredValue2678 + recoveredValue2790);
                     int recoveredValue2796 = (recoveredValue2795 - 1);
                     int recoveredValue2797 = (recoveredValue2796 / recoveredValue2790);
                     int recoveredValue2798 = recoveredValue2797;
                     joinrecoveredValue2799: {
               if (recoveredValue2711 != 0) {
                        
                        break joinrecoveredValue2799;
                     } else {
                        boolean recoveredValue2801 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                        boolean recoveredValue2802 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                        boolean recoveredValue2803 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                        boolean recoveredValue2804 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue2788));
                        long[] recoveredValue2805 = new long[1];
                        long recoveredValue2806 = (long)(recoveredValue2798);
                        recoveredValue2805[0] = recoveredValue2806;
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue2805));
                        long[] recoveredValue2807 = new long[1];
                        long recoveredValue2808 = (long)(recoveredValue2798);
                        recoveredValue2807[0] = recoveredValue2808;
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue2807));
                        
                        break joinrecoveredValue2799;
                     }
                     }
                     return (com.spire.presentation.packages.sprxhea)(arg1);
                  }
               }
            } else {
               int recoveredValue2810 = ((java.awt.image.SampleModel)(recoveredValue3)).getDataType();
               int recoveredValue2811 = recoveredValue2810;
               int recoveredValue2827;
               joinrecoveredValue2812: {
         if (recoveredValue353 != 16) {
                  if (recoveredValue353 != 32) {
                     int recoveredValue2813 = 2;
                     recoveredValue2827 = (int)(recoveredValue2813);
                     break joinrecoveredValue2812;
                  } else {
                     if (recoveredValue2811 != 4) {
                        int recoveredValue2815 = 2;
                        recoveredValue2827 = (int)(recoveredValue2815);
                        break joinrecoveredValue2812;
                     } else {
                        int recoveredValue2817 = 3;
                        recoveredValue2827 = (int)(recoveredValue2817);
                        break joinrecoveredValue2812;
                     }
                  }
               } else {
                  if (recoveredValue2811 != 1) {
                     if (recoveredValue353 != 32) {
                        int recoveredValue2819 = 2;
                        recoveredValue2827 = (int)(recoveredValue2819);
                        break joinrecoveredValue2812;
                     } else {
                        if (recoveredValue2811 != 4) {
                           int recoveredValue2821 = 2;
                           recoveredValue2827 = (int)(recoveredValue2821);
                           break joinrecoveredValue2812;
                        } else {
                           int recoveredValue2823 = 3;
                           recoveredValue2827 = (int)(recoveredValue2823);
                           break joinrecoveredValue2812;
                        }
                     }
                  } else {
                     int recoveredValue2825 = 1;
                     recoveredValue2827 = (int)(recoveredValue2825);
                     break joinrecoveredValue2812;
                  }
               }
               }
               int recoveredValue2828 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2557__u00AE__uFEFF__u2014_();
               int[] recoveredValue2829 = new int[recoveredValue2828];
               int[] recoveredValue2830 = recoveredValue2829;
               int recoveredValue2831 = 0;
               int recoveredValue2832 = (int)(recoveredValue2831);
               int recoveredValue2833 = (int)(0);
               looprecoveredValue2834: while (true) {
                  int recoveredValue2835 = recoveredValue2830.length;
                  if (recoveredValue2833 >= recoveredValue2835) {
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u222D__u00AE__uFEFF__u2014_((int[])(recoveredValue2830));
                     joinrecoveredValue2836: {
               if (recoveredValue38 == null) {
                        boolean recoveredValue2837 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(338));
                        
                        break joinrecoveredValue2836;
                     } else {
                        short recoveredValue2839 = recoveredValue38[0];
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2521__u00AE__uFEFF__u2014_((int)(recoveredValue2839));
                        
                        break joinrecoveredValue2836;
                     }
                     }
                     ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2122__u00A9__uFEFF__u2014_((int[])(recoveredValue394));
                     if (recoveredValue222 != 3) {
                        boolean recoveredValue2841 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
                        com.spire.presentation.packages.sprxpea recoveredValue2842 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                        com.spire.presentation.packages.sprxpea recoveredValue2843 = recoveredValue2842;
                        com.spire.presentation.packages.sprxpea recoveredValue2844 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                        com.spire.presentation.packages.sprxpea recoveredValue2845 = recoveredValue2844;
                        joinrecoveredValue2846: {
                  if (recoveredValue2843 != null) {
                           if (recoveredValue2843 != null) {
                              joinrecoveredValue2847: {
                        if (recoveredValue2843 == null) {
                                 
                                 break joinrecoveredValue2847;
                              } else {
                                 if (recoveredValue2845 != null) {
                                    
                                    break joinrecoveredValue2847;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2850 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2850));
                                    
                                    break joinrecoveredValue2847;
                                 }
                              }
                              }
                              
                              break joinrecoveredValue2846;
                           } else {
                              if (recoveredValue2845 == null) {
                                 joinrecoveredValue2853: {
                           if (recoveredValue2843 == null) {
                                    
                                    break joinrecoveredValue2853;
                                 } else {
                                    if (recoveredValue2845 != null) {
                                       
                                       break joinrecoveredValue2853;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue2856 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2856));
                                       
                                       break joinrecoveredValue2853;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue2846;
                              } else {
                                 com.spire.presentation.packages.sprovea recoveredValue2859 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2859));
                                 
                                 break joinrecoveredValue2846;
                              }
                           }
                        } else {
                           if (recoveredValue2845 != null) {
                              if (recoveredValue2843 != null) {
                                 joinrecoveredValue2861: {
                           if (recoveredValue2843 == null) {
                                    
                                    break joinrecoveredValue2861;
                                 } else {
                                    if (recoveredValue2845 != null) {
                                       
                                       break joinrecoveredValue2861;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue2864 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2864));
                                       
                                       break joinrecoveredValue2861;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue2846;
                              } else {
                                 if (recoveredValue2845 == null) {
                                    joinrecoveredValue2867: {
                              if (recoveredValue2843 == null) {
                                       
                                       break joinrecoveredValue2867;
                                    } else {
                                       if (recoveredValue2845 != null) {
                                          
                                          break joinrecoveredValue2867;
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue2870 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2870));
                                          
                                          break joinrecoveredValue2867;
                                       }
                                    }
                                    }
                                    
                                    break joinrecoveredValue2846;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue2873 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2873));
                                    
                                    break joinrecoveredValue2846;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxpea recoveredValue2875 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                              com.spire.presentation.packages.sprxpea recoveredValue2876 = recoveredValue2875;
                              com.spire.presentation.packages.sprovea[] recoveredValue2877 = new com.spire.presentation.packages.sprovea[1];
                              com.spire.presentation.packages.sprovea[] recoveredValue2878 = recoveredValue2877;
                              joinrecoveredValue2879: {
                        if (recoveredValue2876 != null) {
                                 int recoveredValue2880 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                 int recoveredValue2881 = recoveredValue2880;
                                 int recoveredValue2882 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                 int recoveredValue2883 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                 int recoveredValue2884 = java.lang.Math.max((int)(recoveredValue2882), (int)(recoveredValue2883));
                                 int recoveredValue2885 = recoveredValue2884;
                                 switch ((int)(recoveredValue2881)) {
                                    case 2: {
                                    com.spire.presentation.packages.sprovea[] recoveredValue2886 = (com.spire.presentation.packages.sprovea[])(recoveredValue2878);
                                    looprecoveredValue2887: while (true) {
                                       com.spire.presentation.packages.sprovea recoveredValue2890 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2885))), (long)(4L));
                                       ((java.lang.Object[])(recoveredValue2886))[0] = recoveredValue2890;
                                       
                                       break joinrecoveredValue2879;
                                    }
                                    }
                                    case 3: {
                                    com.spire.presentation.packages.sprovea recoveredValue2897 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2885))))))))), (long)(1016L));
                                    ((java.lang.Object[])(recoveredValue2878))[0] = recoveredValue2897;
                                    
                                    break joinrecoveredValue2879;
                                    }
                                    default: {
                                    com.spire.presentation.packages.sprovea recoveredValue2900 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                    ((java.lang.Object[])(recoveredValue2878))[0] = recoveredValue2900;
                                    
                                    break joinrecoveredValue2879;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue2902 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                                 if (recoveredValue2902 != null) {
                                    int recoveredValue2903 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue2904 = recoveredValue2903;
                                    int recoveredValue2905 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue2906 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue2907 = java.lang.Math.max((int)(recoveredValue2905), (int)(recoveredValue2906));
                                    int recoveredValue2908 = recoveredValue2907;
                                    switch ((int)(recoveredValue2904)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue2909 = (com.spire.presentation.packages.sprovea[])(recoveredValue2878);
                                       looprecoveredValue2910: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue2913 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2908))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue2909))[0] = recoveredValue2913;
                                          
                                          break joinrecoveredValue2879;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue2920 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2908))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue2878))[0] = recoveredValue2920;
                                       
                                       break joinrecoveredValue2879;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue2923 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue2878))[0] = recoveredValue2923;
                                       
                                       break joinrecoveredValue2879;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprxpea recoveredValue2925 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                    if (recoveredValue2925 != null) {
                                       int recoveredValue2926 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                       int recoveredValue2927 = recoveredValue2926;
                                       int recoveredValue2928 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                       int recoveredValue2929 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                       int recoveredValue2930 = java.lang.Math.max((int)(recoveredValue2928), (int)(recoveredValue2929));
                                       int recoveredValue2931 = recoveredValue2930;
                                       switch ((int)(recoveredValue2927)) {
                                          case 2: {
                                          com.spire.presentation.packages.sprovea[] recoveredValue2932 = (com.spire.presentation.packages.sprovea[])(recoveredValue2878);
                                          looprecoveredValue2933: while (true) {
                                             com.spire.presentation.packages.sprovea recoveredValue2936 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue2931))), (long)(4L));
                                             ((java.lang.Object[])(recoveredValue2932))[0] = recoveredValue2936;
                                             
                                             break joinrecoveredValue2879;
                                          }
                                          }
                                          case 3: {
                                          com.spire.presentation.packages.sprovea recoveredValue2943 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue2931))))))))), (long)(1016L));
                                          ((java.lang.Object[])(recoveredValue2878))[0] = recoveredValue2943;
                                          
                                          break joinrecoveredValue2879;
                                          }
                                          default: {
                                          com.spire.presentation.packages.sprovea recoveredValue2946 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                          ((java.lang.Object[])(recoveredValue2878))[0] = recoveredValue2946;
                                          
                                          break joinrecoveredValue2879;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue2949 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue2878))[0] = recoveredValue2949;
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                       
                                       break joinrecoveredValue2879;
                                    }
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprovea recoveredValue2951 = recoveredValue2878[0];
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2951));
                              com.spire.presentation.packages.sprovea recoveredValue2952 = recoveredValue2878[0];
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue2952));
                              
                              break joinrecoveredValue2846;
                           }
                        }
                        }
                        int recoveredValue2954 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                        int recoveredValue2955 = recoveredValue2954;
                        long recoveredValue2956 = (long)(recoveredValue2955);
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue2956));
                        int recoveredValue2957 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                        int recoveredValue2958 = recoveredValue2957;
                        long recoveredValue2959 = (long)(recoveredValue2957);
                        ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue2959));
                        com.spire.presentation.packages.sprxpea recoveredValue2960 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                        long recoveredValue2982;
                        long recoveredValue2983;
                        joinrecoveredValue2961: {
                  if (recoveredValue2960 == null) {
                           int recoveredValue2962 = (recoveredValue67 + recoveredValue68);
                           int recoveredValue2963 = (recoveredValue353 * recoveredValue2962);
                           int recoveredValue2964 = recoveredValue2963;
                           int recoveredValue2965 = (recoveredValue2963 * recoveredValue2955);
                           int recoveredValue2966 = (recoveredValue2965 + 7);
                           int recoveredValue2967 = (recoveredValue2966 / 8);
                           int recoveredValue2968 = recoveredValue2967;
                           int recoveredValue2969 = (8192 / recoveredValue2968);
                           int recoveredValue2970 = java.lang.Math.max((int)(recoveredValue2969), (int)(1));
                           int recoveredValue2971 = java.lang.Math.max((int)(recoveredValue2970), (int)(8));
                           long recoveredValue2972 = (long)(recoveredValue2971);
                           long recoveredValue2973 = recoveredValue2972;
                           recoveredValue2982 = (long)(recoveredValue2973);
                  recoveredValue2983 = (long)(recoveredValue2973);
                           break joinrecoveredValue2961;
                        } else {
                           long recoveredValue2975 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                           long recoveredValue2976 = recoveredValue2975;
                           int recoveredValue2977 = (recoveredValue2975 > 0L ? 1 : recoveredValue2975 == 0L ? 0 : -1);
                           if (recoveredValue2977 >= 0) {
                              recoveredValue2982 = (long)(recoveredValue2976);
                  recoveredValue2983 = (long)(recoveredValue2976);
                              break joinrecoveredValue2961;
                           } else {
                              long recoveredValue2979 = (long)(recoveredValue2958);
                              long recoveredValue2980 = recoveredValue2979;
                              recoveredValue2982 = (long)(recoveredValue2980);
                  recoveredValue2983 = (long)(recoveredValue2979);
                              break joinrecoveredValue2961;
                           }
                        }
                        }
                        long recoveredValue2984 = (long)(recoveredValue2958);
                        long recoveredValue2985 = java.lang.Math.min((long)(recoveredValue2983), (long)(recoveredValue2984));
                        long recoveredValue2986 = recoveredValue2985;
                        int recoveredValue2987 = 0;
                        int recoveredValue2988 = recoveredValue2955;
                        int recoveredValue2989 = (int)(recoveredValue2986);
                        int recoveredValue2990 = recoveredValue2989;
                        int recoveredValue2991 = 0;
                        int recoveredValue2992 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                        long recoveredValue3068;
                        int recoveredValue3069;
                        int recoveredValue3070;
                        joinrecoveredValue2993: {
                  if (recoveredValue2992 != 7) {
                           if (recoveredValue285 == 0) {
                              int recoveredValue3016;
                              int recoveredValue3017;
                              joinrecoveredValue2994: {
                        if (recoveredValue2991 == 0) {
                                 recoveredValue3016 = (int)(recoveredValue2988);
                        recoveredValue3017 = (int)(recoveredValue2990);
                                 break joinrecoveredValue2994;
                              } else {
                                 int recoveredValue2996 = (recoveredValue2988 % 16);
                                 int recoveredValue2997 = recoveredValue2996;
                                 int recoveredValue3006;
                                 joinrecoveredValue2998: {
                           if (recoveredValue2996 == 0) {
                                    recoveredValue3006 = (int)(recoveredValue2988);
                                    break joinrecoveredValue2998;
                                 } else {
                                    int recoveredValue3000 = (recoveredValue2988 + 8);
                                    int recoveredValue3001 = (recoveredValue3000 / 16);
                                    int recoveredValue3002 = (16 * recoveredValue3001);
                                    int recoveredValue3003 = java.lang.Math.max((int)(recoveredValue3002), (int)(16));
                                    int recoveredValue3004 = recoveredValue3003;
                                    recoveredValue3006 = (int)(recoveredValue3004);
                                    break joinrecoveredValue2998;
                                 }
                                 }
                                 int recoveredValue3007 = (recoveredValue2990 % 16);
                                 int recoveredValue3008 = recoveredValue3007;
                                 if (recoveredValue3007 == 0) {
                                    recoveredValue3016 = (int)(recoveredValue3006);
                        recoveredValue3017 = (int)(recoveredValue2990);
                                    break joinrecoveredValue2994;
                                 } else {
                                    int recoveredValue3010 = (recoveredValue2990 + 8);
                                    int recoveredValue3011 = (recoveredValue3010 / 16);
                                    int recoveredValue3012 = (16 * recoveredValue3011);
                                    int recoveredValue3013 = java.lang.Math.max((int)(recoveredValue3012), (int)(16));
                                    int recoveredValue3014 = recoveredValue3013;
                                    recoveredValue3016 = (int)(recoveredValue3006);
                        recoveredValue3017 = (int)(recoveredValue3014);
                                    break joinrecoveredValue2994;
                                 }
                              }
                              }
                              recoveredValue3068 = (long)(recoveredValue2986);
                  recoveredValue3069 = (int)(recoveredValue3016);
                  recoveredValue3070 = (int)(recoveredValue3017);
                              break joinrecoveredValue2993;
                           } else {
                              int recoveredValue3019 = recoveredValue2955;
                              int recoveredValue3020 = recoveredValue2958;
                              recoveredValue3068 = (long)(recoveredValue2986);
                  recoveredValue3069 = (int)(recoveredValue3019);
                  recoveredValue3070 = (int)(recoveredValue3020);
                              break joinrecoveredValue2993;
                           }
                        } else {
                           int recoveredValue3029;
                           int recoveredValue3030;
                           joinrecoveredValue3022: {
                     if (recoveredValue67 != 1) {
                              int recoveredValue3023 = 2;
                              int recoveredValue3024 = 2;
                              recoveredValue3029 = (int)(recoveredValue3024);
                     recoveredValue3030 = (int)(recoveredValue3023);
                              break joinrecoveredValue3022;
                           } else {
                              int recoveredValue3026 = 1;
                              int recoveredValue3027 = 1;
                              recoveredValue3029 = (int)(recoveredValue3027);
                     recoveredValue3030 = (int)(recoveredValue3026);
                              break joinrecoveredValue3022;
                           }
                           }
                           long recoveredValue3064;
                           int recoveredValue3065;
                           int recoveredValue3066;
                           joinrecoveredValue3031: {
                     if (recoveredValue2991 == 0) {
                              long recoveredValue3032 = (long)(recoveredValue2958);
                              int recoveredValue3033 = (recoveredValue2986 > recoveredValue3032 ? 1 : recoveredValue2986 == recoveredValue3032 ? 0 : -1);
                              if (recoveredValue3033 >= 0) {
                                 recoveredValue3064 = (long)(recoveredValue2986);
                     recoveredValue3065 = (int)(recoveredValue2988);
                     recoveredValue3066 = (int)(recoveredValue2990);
                                 break joinrecoveredValue3031;
                              } else {
                                 int recoveredValue3035 = java.lang.Math.max((int)(recoveredValue3029), (int)(recoveredValue3030));
                                 int recoveredValue3036 = (8 * recoveredValue3035);
                                 int recoveredValue3037 = recoveredValue3036;
                                 int recoveredValue3038 = (recoveredValue3037 / 2);
                                 int recoveredValue3039 = (recoveredValue2990 + recoveredValue3038);
                                 int recoveredValue3040 = (recoveredValue3039 / recoveredValue3037);
                                 int recoveredValue3041 = (recoveredValue3037 * recoveredValue3040);
                                 int recoveredValue3042 = java.lang.Math.max((int)(recoveredValue3041), (int)(recoveredValue3037));
                                 int recoveredValue3043 = recoveredValue3042;
                                 long recoveredValue3044 = (long)(recoveredValue3042);
                                 long recoveredValue3045 = recoveredValue3044;
                                 recoveredValue3064 = (long)(recoveredValue3045);
                     recoveredValue3065 = (int)(recoveredValue2988);
                     recoveredValue3066 = (int)(recoveredValue3043);
                                 break joinrecoveredValue3031;
                              }
                           } else {
                              int recoveredValue3047 = (8 * recoveredValue3029);
                              int recoveredValue3048 = recoveredValue3047;
                              int recoveredValue3049 = (8 * recoveredValue3030);
                              int recoveredValue3050 = recoveredValue3049;
                              int recoveredValue3051 = (recoveredValue3048 / 2);
                              int recoveredValue3052 = (recoveredValue2988 + recoveredValue3051);
                              int recoveredValue3053 = (recoveredValue3052 / recoveredValue3048);
                              int recoveredValue3054 = (recoveredValue3048 * recoveredValue3053);
                              int recoveredValue3055 = java.lang.Math.max((int)(recoveredValue3054), (int)(recoveredValue3048));
                              int recoveredValue3056 = recoveredValue3055;
                              int recoveredValue3057 = (recoveredValue3050 / 2);
                              int recoveredValue3058 = (recoveredValue2990 + recoveredValue3057);
                              int recoveredValue3059 = (recoveredValue3058 / recoveredValue3050);
                              int recoveredValue3060 = (recoveredValue3050 * recoveredValue3059);
                              int recoveredValue3061 = java.lang.Math.max((int)(recoveredValue3060), (int)(recoveredValue3050));
                              int recoveredValue3062 = recoveredValue3061;
                              recoveredValue3064 = (long)(recoveredValue2986);
                     recoveredValue3065 = (int)(recoveredValue3056);
                     recoveredValue3066 = (int)(recoveredValue3062);
                              break joinrecoveredValue3031;
                           }
                           }
                           recoveredValue3068 = (long)(recoveredValue3064);
                  recoveredValue3069 = (int)(recoveredValue3065);
                  recoveredValue3070 = (int)(recoveredValue3066);
                           break joinrecoveredValue2993;
                        }
                        }
                        int recoveredValue3071 = (recoveredValue2955 + recoveredValue3069);
                        int recoveredValue3072 = (recoveredValue3071 - 1);
                        int recoveredValue3073 = (recoveredValue3072 / recoveredValue3069);
                        int recoveredValue3074 = recoveredValue3073;
                        int recoveredValue3075 = (recoveredValue2958 + recoveredValue3070);
                        int recoveredValue3076 = (recoveredValue3075 - 1);
                        int recoveredValue3077 = (recoveredValue3076 / recoveredValue3070);
                        int recoveredValue3078 = recoveredValue3077;
                        joinrecoveredValue3079: {
                  if (recoveredValue2991 != 0) {
                           
                           break joinrecoveredValue3079;
                        } else {
                           boolean recoveredValue3081 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                           boolean recoveredValue3082 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                           boolean recoveredValue3083 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                           boolean recoveredValue3084 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue3068));
                           long[] recoveredValue3085 = new long[1];
                           long recoveredValue3086 = (long)(recoveredValue3078);
                           recoveredValue3085[0] = recoveredValue3086;
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue3085));
                           long[] recoveredValue3087 = new long[1];
                           long recoveredValue3088 = (long)(recoveredValue3078);
                           recoveredValue3087[0] = recoveredValue3088;
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue3087));
                           
                           break joinrecoveredValue3079;
                        }
                        }
                        return (com.spire.presentation.packages.sprxhea)(arg1);
                     } else {
                        boolean recoveredValue3090 = ((java.lang.Object)(recoveredValue1) instanceof java.awt.image.IndexColorModel);
                        if ((recoveredValue3090 ? 1 : 0) == 0) {
                           boolean recoveredValue3091 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(320));
                           com.spire.presentation.packages.sprxpea recoveredValue3092 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                           com.spire.presentation.packages.sprxpea recoveredValue3093 = recoveredValue3092;
                           com.spire.presentation.packages.sprxpea recoveredValue3094 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                           com.spire.presentation.packages.sprxpea recoveredValue3095 = recoveredValue3094;
                           joinrecoveredValue3096: {
                     if (recoveredValue3093 != null) {
                              if (recoveredValue3093 != null) {
                                 joinrecoveredValue3097: {
                           if (recoveredValue3093 == null) {
                                    
                                    break joinrecoveredValue3097;
                                 } else {
                                    if (recoveredValue3095 != null) {
                                       
                                       break joinrecoveredValue3097;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue3100 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3100));
                                       
                                       break joinrecoveredValue3097;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue3096;
                              } else {
                                 if (recoveredValue3095 == null) {
                                    joinrecoveredValue3103: {
                              if (recoveredValue3093 == null) {
                                       
                                       break joinrecoveredValue3103;
                                    } else {
                                       if (recoveredValue3095 != null) {
                                          
                                          break joinrecoveredValue3103;
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue3106 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3106));
                                          
                                          break joinrecoveredValue3103;
                                       }
                                    }
                                    }
                                    
                                    break joinrecoveredValue3096;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue3109 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3109));
                                    
                                    break joinrecoveredValue3096;
                                 }
                              }
                           } else {
                              if (recoveredValue3095 != null) {
                                 if (recoveredValue3093 != null) {
                                    joinrecoveredValue3111: {
                              if (recoveredValue3093 == null) {
                                       
                                       break joinrecoveredValue3111;
                                    } else {
                                       if (recoveredValue3095 != null) {
                                          
                                          break joinrecoveredValue3111;
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue3114 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3114));
                                          
                                          break joinrecoveredValue3111;
                                       }
                                    }
                                    }
                                    
                                    break joinrecoveredValue3096;
                                 } else {
                                    if (recoveredValue3095 == null) {
                                       joinrecoveredValue3117: {
                                 if (recoveredValue3093 == null) {
                                          
                                          break joinrecoveredValue3117;
                                       } else {
                                          if (recoveredValue3095 != null) {
                                             
                                             break joinrecoveredValue3117;
                                          } else {
                                             com.spire.presentation.packages.sprovea recoveredValue3120 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                             ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3120));
                                             
                                             break joinrecoveredValue3117;
                                          }
                                       }
                                       }
                                       
                                       break joinrecoveredValue3096;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue3123 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3123));
                                       
                                       break joinrecoveredValue3096;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue3125 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                                 com.spire.presentation.packages.sprxpea recoveredValue3126 = recoveredValue3125;
                                 com.spire.presentation.packages.sprovea[] recoveredValue3127 = new com.spire.presentation.packages.sprovea[1];
                                 com.spire.presentation.packages.sprovea[] recoveredValue3128 = recoveredValue3127;
                                 joinrecoveredValue3129: {
                           if (recoveredValue3126 != null) {
                                    int recoveredValue3130 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue3131 = recoveredValue3130;
                                    int recoveredValue3132 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue3133 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue3134 = java.lang.Math.max((int)(recoveredValue3132), (int)(recoveredValue3133));
                                    int recoveredValue3135 = recoveredValue3134;
                                    switch ((int)(recoveredValue3131)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue3136 = (com.spire.presentation.packages.sprovea[])(recoveredValue3128);
                                       looprecoveredValue3137: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue3140 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue3135))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue3136))[0] = recoveredValue3140;
                                          
                                          break joinrecoveredValue3129;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue3147 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue3135))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue3128))[0] = recoveredValue3147;
                                       
                                       break joinrecoveredValue3129;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue3150 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue3128))[0] = recoveredValue3150;
                                       
                                       break joinrecoveredValue3129;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprxpea recoveredValue3152 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                                    if (recoveredValue3152 != null) {
                                       int recoveredValue3153 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                       int recoveredValue3154 = recoveredValue3153;
                                       int recoveredValue3155 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                       int recoveredValue3156 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                       int recoveredValue3157 = java.lang.Math.max((int)(recoveredValue3155), (int)(recoveredValue3156));
                                       int recoveredValue3158 = recoveredValue3157;
                                       switch ((int)(recoveredValue3154)) {
                                          case 2: {
                                          com.spire.presentation.packages.sprovea[] recoveredValue3159 = (com.spire.presentation.packages.sprovea[])(recoveredValue3128);
                                          looprecoveredValue3160: while (true) {
                                             com.spire.presentation.packages.sprovea recoveredValue3163 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue3158))), (long)(4L));
                                             ((java.lang.Object[])(recoveredValue3159))[0] = recoveredValue3163;
                                             
                                             break joinrecoveredValue3129;
                                          }
                                          }
                                          case 3: {
                                          com.spire.presentation.packages.sprovea recoveredValue3170 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue3158))))))))), (long)(1016L));
                                          ((java.lang.Object[])(recoveredValue3128))[0] = recoveredValue3170;
                                          
                                          break joinrecoveredValue3129;
                                          }
                                          default: {
                                          com.spire.presentation.packages.sprovea recoveredValue3173 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                          ((java.lang.Object[])(recoveredValue3128))[0] = recoveredValue3173;
                                          
                                          break joinrecoveredValue3129;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprxpea recoveredValue3175 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                       if (recoveredValue3175 != null) {
                                          int recoveredValue3176 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                          int recoveredValue3177 = recoveredValue3176;
                                          int recoveredValue3178 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                          int recoveredValue3179 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                          int recoveredValue3180 = java.lang.Math.max((int)(recoveredValue3178), (int)(recoveredValue3179));
                                          int recoveredValue3181 = recoveredValue3180;
                                          switch ((int)(recoveredValue3177)) {
                                             case 2: {
                                             com.spire.presentation.packages.sprovea[] recoveredValue3182 = (com.spire.presentation.packages.sprovea[])(recoveredValue3128);
                                             looprecoveredValue3183: while (true) {
                                                com.spire.presentation.packages.sprovea recoveredValue3186 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue3181))), (long)(4L));
                                                ((java.lang.Object[])(recoveredValue3182))[0] = recoveredValue3186;
                                                
                                                break joinrecoveredValue3129;
                                             }
                                             }
                                             case 3: {
                                             com.spire.presentation.packages.sprovea recoveredValue3193 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue3181))))))))), (long)(1016L));
                                             ((java.lang.Object[])(recoveredValue3128))[0] = recoveredValue3193;
                                             
                                             break joinrecoveredValue3129;
                                             }
                                             default: {
                                             com.spire.presentation.packages.sprovea recoveredValue3196 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                             ((java.lang.Object[])(recoveredValue3128))[0] = recoveredValue3196;
                                             
                                             break joinrecoveredValue3129;
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue3199 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                          ((java.lang.Object[])(recoveredValue3128))[0] = recoveredValue3199;
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                          
                                          break joinrecoveredValue3129;
                                       }
                                    }
                                 }
                                 }
                                 com.spire.presentation.packages.sprovea recoveredValue3201 = recoveredValue3128[0];
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3201));
                                 com.spire.presentation.packages.sprovea recoveredValue3202 = recoveredValue3128[0];
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3202));
                                 
                                 break joinrecoveredValue3096;
                              }
                           }
                           }
                           int recoveredValue3204 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                           int recoveredValue3205 = recoveredValue3204;
                           long recoveredValue3206 = (long)(recoveredValue3205);
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue3206));
                           int recoveredValue3207 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                           int recoveredValue3208 = recoveredValue3207;
                           long recoveredValue3209 = (long)(recoveredValue3207);
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue3209));
                           com.spire.presentation.packages.sprxpea recoveredValue3210 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                           long recoveredValue3232;
                           long recoveredValue3233;
                           joinrecoveredValue3211: {
                     if (recoveredValue3210 == null) {
                              int recoveredValue3212 = (recoveredValue67 + recoveredValue68);
                              int recoveredValue3213 = (recoveredValue353 * recoveredValue3212);
                              int recoveredValue3214 = recoveredValue3213;
                              int recoveredValue3215 = (recoveredValue3213 * recoveredValue3205);
                              int recoveredValue3216 = (recoveredValue3215 + 7);
                              int recoveredValue3217 = (recoveredValue3216 / 8);
                              int recoveredValue3218 = recoveredValue3217;
                              int recoveredValue3219 = (8192 / recoveredValue3218);
                              int recoveredValue3220 = java.lang.Math.max((int)(recoveredValue3219), (int)(1));
                              int recoveredValue3221 = java.lang.Math.max((int)(recoveredValue3220), (int)(8));
                              long recoveredValue3222 = (long)(recoveredValue3221);
                              long recoveredValue3223 = recoveredValue3222;
                              recoveredValue3232 = (long)(recoveredValue3223);
                     recoveredValue3233 = (long)(recoveredValue3223);
                              break joinrecoveredValue3211;
                           } else {
                              long recoveredValue3225 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                              long recoveredValue3226 = recoveredValue3225;
                              int recoveredValue3227 = (recoveredValue3225 > 0L ? 1 : recoveredValue3225 == 0L ? 0 : -1);
                              if (recoveredValue3227 >= 0) {
                                 recoveredValue3232 = (long)(recoveredValue3226);
                     recoveredValue3233 = (long)(recoveredValue3226);
                                 break joinrecoveredValue3211;
                              } else {
                                 long recoveredValue3229 = (long)(recoveredValue3208);
                                 long recoveredValue3230 = recoveredValue3229;
                                 recoveredValue3232 = (long)(recoveredValue3230);
                     recoveredValue3233 = (long)(recoveredValue3229);
                                 break joinrecoveredValue3211;
                              }
                           }
                           }
                           long recoveredValue3234 = (long)(recoveredValue3208);
                           long recoveredValue3235 = java.lang.Math.min((long)(recoveredValue3233), (long)(recoveredValue3234));
                           long recoveredValue3236 = recoveredValue3235;
                           int recoveredValue3237 = 0;
                           int recoveredValue3238 = recoveredValue3205;
                           int recoveredValue3239 = (int)(recoveredValue3236);
                           int recoveredValue3240 = recoveredValue3239;
                           int recoveredValue3241 = 0;
                           int recoveredValue3242 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                           long recoveredValue3318;
                           int recoveredValue3319;
                           int recoveredValue3320;
                           joinrecoveredValue3243: {
                     if (recoveredValue3242 != 7) {
                              if (recoveredValue285 == 0) {
                                 int recoveredValue3266;
                                 int recoveredValue3267;
                                 joinrecoveredValue3244: {
                           if (recoveredValue3241 == 0) {
                                    recoveredValue3266 = (int)(recoveredValue3238);
                           recoveredValue3267 = (int)(recoveredValue3240);
                                    break joinrecoveredValue3244;
                                 } else {
                                    int recoveredValue3246 = (recoveredValue3238 % 16);
                                    int recoveredValue3247 = recoveredValue3246;
                                    int recoveredValue3256;
                                    joinrecoveredValue3248: {
                              if (recoveredValue3246 == 0) {
                                       recoveredValue3256 = (int)(recoveredValue3238);
                                       break joinrecoveredValue3248;
                                    } else {
                                       int recoveredValue3250 = (recoveredValue3238 + 8);
                                       int recoveredValue3251 = (recoveredValue3250 / 16);
                                       int recoveredValue3252 = (16 * recoveredValue3251);
                                       int recoveredValue3253 = java.lang.Math.max((int)(recoveredValue3252), (int)(16));
                                       int recoveredValue3254 = recoveredValue3253;
                                       recoveredValue3256 = (int)(recoveredValue3254);
                                       break joinrecoveredValue3248;
                                    }
                                    }
                                    int recoveredValue3257 = (recoveredValue3240 % 16);
                                    int recoveredValue3258 = recoveredValue3257;
                                    if (recoveredValue3257 == 0) {
                                       recoveredValue3266 = (int)(recoveredValue3256);
                           recoveredValue3267 = (int)(recoveredValue3240);
                                       break joinrecoveredValue3244;
                                    } else {
                                       int recoveredValue3260 = (recoveredValue3240 + 8);
                                       int recoveredValue3261 = (recoveredValue3260 / 16);
                                       int recoveredValue3262 = (16 * recoveredValue3261);
                                       int recoveredValue3263 = java.lang.Math.max((int)(recoveredValue3262), (int)(16));
                                       int recoveredValue3264 = recoveredValue3263;
                                       recoveredValue3266 = (int)(recoveredValue3256);
                           recoveredValue3267 = (int)(recoveredValue3264);
                                       break joinrecoveredValue3244;
                                    }
                                 }
                                 }
                                 recoveredValue3318 = (long)(recoveredValue3236);
                     recoveredValue3319 = (int)(recoveredValue3266);
                     recoveredValue3320 = (int)(recoveredValue3267);
                                 break joinrecoveredValue3243;
                              } else {
                                 int recoveredValue3269 = recoveredValue3205;
                                 int recoveredValue3270 = recoveredValue3208;
                                 recoveredValue3318 = (long)(recoveredValue3236);
                     recoveredValue3319 = (int)(recoveredValue3269);
                     recoveredValue3320 = (int)(recoveredValue3270);
                                 break joinrecoveredValue3243;
                              }
                           } else {
                              int recoveredValue3279;
                              int recoveredValue3280;
                              joinrecoveredValue3272: {
                        if (recoveredValue67 != 1) {
                                 int recoveredValue3273 = 2;
                                 int recoveredValue3274 = 2;
                                 recoveredValue3279 = (int)(recoveredValue3274);
                        recoveredValue3280 = (int)(recoveredValue3273);
                                 break joinrecoveredValue3272;
                              } else {
                                 int recoveredValue3276 = 1;
                                 int recoveredValue3277 = 1;
                                 recoveredValue3279 = (int)(recoveredValue3277);
                        recoveredValue3280 = (int)(recoveredValue3276);
                                 break joinrecoveredValue3272;
                              }
                              }
                              long recoveredValue3314;
                              int recoveredValue3315;
                              int recoveredValue3316;
                              joinrecoveredValue3281: {
                        if (recoveredValue3241 == 0) {
                                 long recoveredValue3282 = (long)(recoveredValue3208);
                                 int recoveredValue3283 = (recoveredValue3236 > recoveredValue3282 ? 1 : recoveredValue3236 == recoveredValue3282 ? 0 : -1);
                                 if (recoveredValue3283 >= 0) {
                                    recoveredValue3314 = (long)(recoveredValue3236);
                        recoveredValue3315 = (int)(recoveredValue3238);
                        recoveredValue3316 = (int)(recoveredValue3240);
                                    break joinrecoveredValue3281;
                                 } else {
                                    int recoveredValue3285 = java.lang.Math.max((int)(recoveredValue3279), (int)(recoveredValue3280));
                                    int recoveredValue3286 = (8 * recoveredValue3285);
                                    int recoveredValue3287 = recoveredValue3286;
                                    int recoveredValue3288 = (recoveredValue3287 / 2);
                                    int recoveredValue3289 = (recoveredValue3240 + recoveredValue3288);
                                    int recoveredValue3290 = (recoveredValue3289 / recoveredValue3287);
                                    int recoveredValue3291 = (recoveredValue3287 * recoveredValue3290);
                                    int recoveredValue3292 = java.lang.Math.max((int)(recoveredValue3291), (int)(recoveredValue3287));
                                    int recoveredValue3293 = recoveredValue3292;
                                    long recoveredValue3294 = (long)(recoveredValue3292);
                                    long recoveredValue3295 = recoveredValue3294;
                                    recoveredValue3314 = (long)(recoveredValue3295);
                        recoveredValue3315 = (int)(recoveredValue3238);
                        recoveredValue3316 = (int)(recoveredValue3293);
                                    break joinrecoveredValue3281;
                                 }
                              } else {
                                 int recoveredValue3297 = (8 * recoveredValue3279);
                                 int recoveredValue3298 = recoveredValue3297;
                                 int recoveredValue3299 = (8 * recoveredValue3280);
                                 int recoveredValue3300 = recoveredValue3299;
                                 int recoveredValue3301 = (recoveredValue3298 / 2);
                                 int recoveredValue3302 = (recoveredValue3238 + recoveredValue3301);
                                 int recoveredValue3303 = (recoveredValue3302 / recoveredValue3298);
                                 int recoveredValue3304 = (recoveredValue3298 * recoveredValue3303);
                                 int recoveredValue3305 = java.lang.Math.max((int)(recoveredValue3304), (int)(recoveredValue3298));
                                 int recoveredValue3306 = recoveredValue3305;
                                 int recoveredValue3307 = (recoveredValue3300 / 2);
                                 int recoveredValue3308 = (recoveredValue3240 + recoveredValue3307);
                                 int recoveredValue3309 = (recoveredValue3308 / recoveredValue3300);
                                 int recoveredValue3310 = (recoveredValue3300 * recoveredValue3309);
                                 int recoveredValue3311 = java.lang.Math.max((int)(recoveredValue3310), (int)(recoveredValue3300));
                                 int recoveredValue3312 = recoveredValue3311;
                                 recoveredValue3314 = (long)(recoveredValue3236);
                        recoveredValue3315 = (int)(recoveredValue3306);
                        recoveredValue3316 = (int)(recoveredValue3312);
                                 break joinrecoveredValue3281;
                              }
                              }
                              recoveredValue3318 = (long)(recoveredValue3314);
                     recoveredValue3319 = (int)(recoveredValue3315);
                     recoveredValue3320 = (int)(recoveredValue3316);
                              break joinrecoveredValue3243;
                           }
                           }
                           int recoveredValue3321 = (recoveredValue3205 + recoveredValue3319);
                           int recoveredValue3322 = (recoveredValue3321 - 1);
                           int recoveredValue3323 = (recoveredValue3322 / recoveredValue3319);
                           int recoveredValue3324 = recoveredValue3323;
                           int recoveredValue3325 = (recoveredValue3208 + recoveredValue3320);
                           int recoveredValue3326 = (recoveredValue3325 - 1);
                           int recoveredValue3327 = (recoveredValue3326 / recoveredValue3320);
                           int recoveredValue3328 = recoveredValue3327;
                           joinrecoveredValue3329: {
                     if (recoveredValue3241 != 0) {
                              
                              break joinrecoveredValue3329;
                           } else {
                              boolean recoveredValue3331 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                              boolean recoveredValue3332 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                              boolean recoveredValue3333 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                              boolean recoveredValue3334 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue3318));
                              long[] recoveredValue3335 = new long[1];
                              long recoveredValue3336 = (long)(recoveredValue3328);
                              recoveredValue3335[0] = recoveredValue3336;
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue3335));
                              long[] recoveredValue3337 = new long[1];
                              long recoveredValue3338 = (long)(recoveredValue3328);
                              recoveredValue3337[0] = recoveredValue3338;
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue3337));
                              
                              break joinrecoveredValue3329;
                           }
                           }
                           return (com.spire.presentation.packages.sprxhea)(arg1);
                        } else {
                           int recoveredValue3340 = recoveredValue394[0];
                           int recoveredValue3341 = (1 << recoveredValue3340);
                           int recoveredValue3342 = (3 * recoveredValue3341);
                           int[] recoveredValue3343 = new int[recoveredValue3342];
                           int[] recoveredValue3344 = recoveredValue3343;
                           java.awt.image.IndexColorModel recoveredValue3345 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue1));
                           java.awt.image.IndexColorModel recoveredValue3346 = recoveredValue3345;
                           int recoveredValue3347 = recoveredValue394[0];
                           int recoveredValue3348 = (1 << recoveredValue3347);
                           int recoveredValue3349 = recoveredValue3348;
                           int recoveredValue3350 = ((java.awt.image.IndexColorModel)(recoveredValue3346)).getMapSize();
                           int recoveredValue3351 = java.lang.Math.min((int)(recoveredValue3348), (int)(recoveredValue3350));
                           int recoveredValue3352 = recoveredValue3351;
                           int recoveredValue3353 = 0;
                           int recoveredValue3355 = (int)(recoveredValue3353);
                           int recoveredValue3356 = (int)(0);
                           int recoveredValue3374;
                           loopExitrecoveredValue3354: {
                     looprecoveredValue3357: while (true) {
                              if (recoveredValue3356 >= recoveredValue3352) {
                                 recoveredValue3374 = (int)(recoveredValue3355);
                                 break loopExitrecoveredValue3354;
                              } else {
                                 int recoveredValue3359 = ((java.awt.image.IndexColorModel)(recoveredValue3346)).getRed((int)(recoveredValue3355));
                                 int recoveredValue3360 = (recoveredValue3359 * 65535);
                                 int recoveredValue3361 = (recoveredValue3360 / 255);
                                 recoveredValue3344[recoveredValue3355] = recoveredValue3361;
                                 int recoveredValue3362 = (recoveredValue3349 + recoveredValue3355);
                                 int recoveredValue3363 = ((java.awt.image.IndexColorModel)(recoveredValue3346)).getGreen((int)(recoveredValue3355));
                                 int recoveredValue3364 = (recoveredValue3363 * 65535);
                                 int recoveredValue3365 = (recoveredValue3364 / 255);
                                 recoveredValue3344[recoveredValue3362] = recoveredValue3365;
                                 int recoveredValue3366 = (2 * recoveredValue3349);
                                 int recoveredValue3367 = (recoveredValue3366 + recoveredValue3355);
                                 int recoveredValue3368 = ((java.awt.image.IndexColorModel)(recoveredValue3346)).getBlue((int)(recoveredValue3355));
                                 int recoveredValue3369 = (recoveredValue3368 * 65535);
                                 int recoveredValue3370 = (recoveredValue3369 / 255);
                                 int recoveredValue3371 = recoveredValue3355 + (1);
                                 recoveredValue3344[recoveredValue3367] = recoveredValue3370;
                                 int recoveredValue3372 = (int)(recoveredValue3371);
                                 int recoveredValue3373 = (int)(recoveredValue3371);
                                 recoveredValue3355 = recoveredValue3372;
                                 recoveredValue3356 = recoveredValue3373;
                                 continue looprecoveredValue3357;
                              }
                           }
                           }
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2539__u00A9__uFEFF__u2014_((int[])(recoveredValue3344));
                           com.spire.presentation.packages.sprxpea recoveredValue3375 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(282));
                           com.spire.presentation.packages.sprxpea recoveredValue3376 = recoveredValue3375;
                           com.spire.presentation.packages.sprxpea recoveredValue3377 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(283));
                           com.spire.presentation.packages.sprxpea recoveredValue3378 = recoveredValue3377;
                           joinrecoveredValue3379: {
                     if (recoveredValue3376 != null) {
                              if (recoveredValue3376 != null) {
                                 joinrecoveredValue3380: {
                           if (recoveredValue3376 == null) {
                                    
                                    break joinrecoveredValue3380;
                                 } else {
                                    if (recoveredValue3378 != null) {
                                       
                                       break joinrecoveredValue3380;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue3383 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3383));
                                       
                                       break joinrecoveredValue3380;
                                    }
                                 }
                                 }
                                 
                                 break joinrecoveredValue3379;
                              } else {
                                 if (recoveredValue3378 == null) {
                                    joinrecoveredValue3386: {
                              if (recoveredValue3376 == null) {
                                       
                                       break joinrecoveredValue3386;
                                    } else {
                                       if (recoveredValue3378 != null) {
                                          
                                          break joinrecoveredValue3386;
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue3389 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3389));
                                          
                                          break joinrecoveredValue3386;
                                       }
                                    }
                                    }
                                    
                                    break joinrecoveredValue3379;
                                 } else {
                                    com.spire.presentation.packages.sprovea recoveredValue3392 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                    ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3392));
                                    
                                    break joinrecoveredValue3379;
                                 }
                              }
                           } else {
                              if (recoveredValue3378 != null) {
                                 if (recoveredValue3376 != null) {
                                    joinrecoveredValue3394: {
                              if (recoveredValue3376 == null) {
                                       
                                       break joinrecoveredValue3394;
                                    } else {
                                       if (recoveredValue3378 != null) {
                                          
                                          break joinrecoveredValue3394;
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue3397 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3397));
                                          
                                          break joinrecoveredValue3394;
                                       }
                                    }
                                    }
                                    
                                    break joinrecoveredValue3379;
                                 } else {
                                    if (recoveredValue3378 == null) {
                                       joinrecoveredValue3400: {
                                 if (recoveredValue3376 == null) {
                                          
                                          break joinrecoveredValue3400;
                                       } else {
                                          if (recoveredValue3378 != null) {
                                             
                                             break joinrecoveredValue3400;
                                          } else {
                                             com.spire.presentation.packages.sprovea recoveredValue3403 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2594__u00A9__uFEFF__u2014_();
                                             ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3403));
                                             
                                             break joinrecoveredValue3400;
                                          }
                                       }
                                       }
                                       
                                       break joinrecoveredValue3379;
                                    } else {
                                       com.spire.presentation.packages.sprovea recoveredValue3406 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u232B__u00AE__uFEFF__u2014_();
                                       ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3406));
                                       
                                       break joinrecoveredValue3379;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprxpea recoveredValue3408 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(296));
                                 com.spire.presentation.packages.sprxpea recoveredValue3409 = recoveredValue3408;
                                 com.spire.presentation.packages.sprovea[] recoveredValue3410 = new com.spire.presentation.packages.sprovea[1];
                                 com.spire.presentation.packages.sprovea[] recoveredValue3411 = recoveredValue3410;
                                 joinrecoveredValue3412: {
                           if (recoveredValue3409 != null) {
                                    int recoveredValue3413 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                    int recoveredValue3414 = recoveredValue3413;
                                    int recoveredValue3415 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                    int recoveredValue3416 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                    int recoveredValue3417 = java.lang.Math.max((int)(recoveredValue3415), (int)(recoveredValue3416));
                                    int recoveredValue3418 = recoveredValue3417;
                                    switch ((int)(recoveredValue3414)) {
                                       case 2: {
                                       com.spire.presentation.packages.sprovea[] recoveredValue3419 = (com.spire.presentation.packages.sprovea[])(recoveredValue3411);
                                       looprecoveredValue3420: while (true) {
                                          com.spire.presentation.packages.sprovea recoveredValue3423 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue3418))), (long)(4L));
                                          ((java.lang.Object[])(recoveredValue3419))[0] = recoveredValue3423;
                                          
                                          break joinrecoveredValue3412;
                                       }
                                       }
                                       case 3: {
                                       com.spire.presentation.packages.sprovea recoveredValue3430 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue3418))))))))), (long)(1016L));
                                       ((java.lang.Object[])(recoveredValue3411))[0] = recoveredValue3430;
                                       
                                       break joinrecoveredValue3412;
                                       }
                                       default: {
                                       com.spire.presentation.packages.sprovea recoveredValue3433 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                       ((java.lang.Object[])(recoveredValue3411))[0] = recoveredValue3433;
                                       
                                       break joinrecoveredValue3412;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprxpea recoveredValue3435 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(286));
                                    if (recoveredValue3435 != null) {
                                       int recoveredValue3436 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                       int recoveredValue3437 = recoveredValue3436;
                                       int recoveredValue3438 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                       int recoveredValue3439 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                       int recoveredValue3440 = java.lang.Math.max((int)(recoveredValue3438), (int)(recoveredValue3439));
                                       int recoveredValue3441 = recoveredValue3440;
                                       switch ((int)(recoveredValue3437)) {
                                          case 2: {
                                          com.spire.presentation.packages.sprovea[] recoveredValue3442 = (com.spire.presentation.packages.sprovea[])(recoveredValue3411);
                                          looprecoveredValue3443: while (true) {
                                             com.spire.presentation.packages.sprovea recoveredValue3446 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue3441))), (long)(4L));
                                             ((java.lang.Object[])(recoveredValue3442))[0] = recoveredValue3446;
                                             
                                             break joinrecoveredValue3412;
                                          }
                                          }
                                          case 3: {
                                          com.spire.presentation.packages.sprovea recoveredValue3453 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue3441))))))))), (long)(1016L));
                                          ((java.lang.Object[])(recoveredValue3411))[0] = recoveredValue3453;
                                          
                                          break joinrecoveredValue3412;
                                          }
                                          default: {
                                          com.spire.presentation.packages.sprovea recoveredValue3456 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                          ((java.lang.Object[])(recoveredValue3411))[0] = recoveredValue3456;
                                          
                                          break joinrecoveredValue3412;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprxpea recoveredValue3458 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(287));
                                       if (recoveredValue3458 != null) {
                                          int recoveredValue3459 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2542__u00AE__uFEFF__u2014_();
                                          int recoveredValue3460 = recoveredValue3459;
                                          int recoveredValue3461 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                                          int recoveredValue3462 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                                          int recoveredValue3463 = java.lang.Math.max((int)(recoveredValue3461), (int)(recoveredValue3462));
                                          int recoveredValue3464 = recoveredValue3463;
                                          switch ((int)(recoveredValue3460)) {
                                             case 2: {
                                             com.spire.presentation.packages.sprovea[] recoveredValue3465 = (com.spire.presentation.packages.sprovea[])(recoveredValue3411);
                                             looprecoveredValue3466: while (true) {
                                                com.spire.presentation.packages.sprovea recoveredValue3469 = new com.spire.presentation.packages.sprovea((long)(((long)(recoveredValue3464))), (long)(4L));
                                                ((java.lang.Object[])(recoveredValue3465))[0] = recoveredValue3469;
                                                
                                                break joinrecoveredValue3412;
                                             }
                                             }
                                             case 3: {
                                             com.spire.presentation.packages.sprovea recoveredValue3476 = new com.spire.presentation.packages.sprovea((long)(((long)(((int)(((100L * ((long)(recoveredValue3464))))))))), (long)(1016L));
                                             ((java.lang.Object[])(recoveredValue3411))[0] = recoveredValue3476;
                                             
                                             break joinrecoveredValue3412;
                                             }
                                             default: {
                                             com.spire.presentation.packages.sprovea recoveredValue3479 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                             ((java.lang.Object[])(recoveredValue3411))[0] = recoveredValue3479;
                                             
                                             break joinrecoveredValue3412;
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprovea recoveredValue3482 = new com.spire.presentation.packages.sprovea((long)(1L), (long)(1L));
                                          ((java.lang.Object[])(recoveredValue3411))[0] = recoveredValue3482;
                                          ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2554__u00A9__uFEFF__u2014_((int)(1));
                                          
                                          break joinrecoveredValue3412;
                                       }
                                    }
                                 }
                                 }
                                 com.spire.presentation.packages.sprovea recoveredValue3484 = recoveredValue3411[0];
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2546__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3484));
                                 com.spire.presentation.packages.sprovea recoveredValue3485 = recoveredValue3411[0];
                                 ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2518__u00AE__uFEFF__u2014_((com.spire.presentation.packages.sprovea)(recoveredValue3485));
                                 
                                 break joinrecoveredValue3379;
                              }
                           }
                           }
                           int recoveredValue3487 = ((java.awt.image.RenderedImage)(arg0)).getWidth();
                           int recoveredValue3488 = recoveredValue3487;
                           long recoveredValue3489 = (long)(recoveredValue3488);
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2538__u00A9__uFEFF__u2014_((long)(recoveredValue3489));
                           int recoveredValue3490 = ((java.awt.image.RenderedImage)(arg0)).getHeight();
                           int recoveredValue3491 = recoveredValue3490;
                           long recoveredValue3492 = (long)(recoveredValue3490);
                           ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2476__u00AE__uFEFF__u2014_((long)(recoveredValue3492));
                           com.spire.presentation.packages.sprxpea recoveredValue3493 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u251F__u00A9__uFEFF__u2014_((int)(278));
                           long recoveredValue3515;
                           long recoveredValue3516;
                           joinrecoveredValue3494: {
                     if (recoveredValue3493 == null) {
                              int recoveredValue3495 = (recoveredValue67 + recoveredValue68);
                              int recoveredValue3496 = (recoveredValue353 * recoveredValue3495);
                              int recoveredValue3497 = recoveredValue3496;
                              int recoveredValue3498 = (recoveredValue3496 * recoveredValue3488);
                              int recoveredValue3499 = (recoveredValue3498 + 7);
                              int recoveredValue3500 = (recoveredValue3499 / 8);
                              int recoveredValue3501 = recoveredValue3500;
                              int recoveredValue3502 = (8192 / recoveredValue3501);
                              int recoveredValue3503 = java.lang.Math.max((int)(recoveredValue3502), (int)(1));
                              int recoveredValue3504 = java.lang.Math.max((int)(recoveredValue3503), (int)(8));
                              long recoveredValue3505 = (long)(recoveredValue3504);
                              long recoveredValue3506 = recoveredValue3505;
                              recoveredValue3515 = (long)(recoveredValue3506);
                     recoveredValue3516 = (long)(recoveredValue3506);
                              break joinrecoveredValue3494;
                           } else {
                              long recoveredValue3508 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u252F__u00AE__uFEFF__u2014_();
                              long recoveredValue3509 = recoveredValue3508;
                              int recoveredValue3510 = (recoveredValue3508 > 0L ? 1 : recoveredValue3508 == 0L ? 0 : -1);
                              if (recoveredValue3510 >= 0) {
                                 recoveredValue3515 = (long)(recoveredValue3509);
                     recoveredValue3516 = (long)(recoveredValue3509);
                                 break joinrecoveredValue3494;
                              } else {
                                 long recoveredValue3512 = (long)(recoveredValue3491);
                                 long recoveredValue3513 = recoveredValue3512;
                                 recoveredValue3515 = (long)(recoveredValue3513);
                     recoveredValue3516 = (long)(recoveredValue3512);
                                 break joinrecoveredValue3494;
                              }
                           }
                           }
                           long recoveredValue3517 = (long)(recoveredValue3491);
                           long recoveredValue3518 = java.lang.Math.min((long)(recoveredValue3516), (long)(recoveredValue3517));
                           long recoveredValue3519 = recoveredValue3518;
                           int recoveredValue3520 = 0;
                           int recoveredValue3521 = recoveredValue3488;
                           int recoveredValue3522 = (int)(recoveredValue3519);
                           int recoveredValue3523 = recoveredValue3522;
                           int recoveredValue3524 = 0;
                           int recoveredValue3525 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2503__uFEFF__u2014_();
                           long recoveredValue3601;
                           int recoveredValue3602;
                           int recoveredValue3603;
                           joinrecoveredValue3526: {
                     if (recoveredValue3525 != 7) {
                              if (recoveredValue285 == 0) {
                                 int recoveredValue3549;
                                 int recoveredValue3550;
                                 joinrecoveredValue3527: {
                           if (recoveredValue3524 == 0) {
                                    recoveredValue3549 = (int)(recoveredValue3521);
                           recoveredValue3550 = (int)(recoveredValue3523);
                                    break joinrecoveredValue3527;
                                 } else {
                                    int recoveredValue3529 = (recoveredValue3521 % 16);
                                    int recoveredValue3530 = recoveredValue3529;
                                    int recoveredValue3539;
                                    joinrecoveredValue3531: {
                              if (recoveredValue3529 == 0) {
                                       recoveredValue3539 = (int)(recoveredValue3521);
                                       break joinrecoveredValue3531;
                                    } else {
                                       int recoveredValue3533 = (recoveredValue3521 + 8);
                                       int recoveredValue3534 = (recoveredValue3533 / 16);
                                       int recoveredValue3535 = (16 * recoveredValue3534);
                                       int recoveredValue3536 = java.lang.Math.max((int)(recoveredValue3535), (int)(16));
                                       int recoveredValue3537 = recoveredValue3536;
                                       recoveredValue3539 = (int)(recoveredValue3537);
                                       break joinrecoveredValue3531;
                                    }
                                    }
                                    int recoveredValue3540 = (recoveredValue3523 % 16);
                                    int recoveredValue3541 = recoveredValue3540;
                                    if (recoveredValue3540 == 0) {
                                       recoveredValue3549 = (int)(recoveredValue3539);
                           recoveredValue3550 = (int)(recoveredValue3523);
                                       break joinrecoveredValue3527;
                                    } else {
                                       int recoveredValue3543 = (recoveredValue3523 + 8);
                                       int recoveredValue3544 = (recoveredValue3543 / 16);
                                       int recoveredValue3545 = (16 * recoveredValue3544);
                                       int recoveredValue3546 = java.lang.Math.max((int)(recoveredValue3545), (int)(16));
                                       int recoveredValue3547 = recoveredValue3546;
                                       recoveredValue3549 = (int)(recoveredValue3539);
                           recoveredValue3550 = (int)(recoveredValue3547);
                                       break joinrecoveredValue3527;
                                    }
                                 }
                                 }
                                 recoveredValue3601 = (long)(recoveredValue3519);
                     recoveredValue3602 = (int)(recoveredValue3549);
                     recoveredValue3603 = (int)(recoveredValue3550);
                                 break joinrecoveredValue3526;
                              } else {
                                 int recoveredValue3552 = recoveredValue3488;
                                 int recoveredValue3553 = recoveredValue3491;
                                 recoveredValue3601 = (long)(recoveredValue3519);
                     recoveredValue3602 = (int)(recoveredValue3552);
                     recoveredValue3603 = (int)(recoveredValue3553);
                                 break joinrecoveredValue3526;
                              }
                           } else {
                              int recoveredValue3562;
                              int recoveredValue3563;
                              joinrecoveredValue3555: {
                        if (recoveredValue67 != 1) {
                                 int recoveredValue3556 = 2;
                                 int recoveredValue3557 = 2;
                                 recoveredValue3562 = (int)(recoveredValue3557);
                        recoveredValue3563 = (int)(recoveredValue3556);
                                 break joinrecoveredValue3555;
                              } else {
                                 int recoveredValue3559 = 1;
                                 int recoveredValue3560 = 1;
                                 recoveredValue3562 = (int)(recoveredValue3560);
                        recoveredValue3563 = (int)(recoveredValue3559);
                                 break joinrecoveredValue3555;
                              }
                              }
                              long recoveredValue3597;
                              int recoveredValue3598;
                              int recoveredValue3599;
                              joinrecoveredValue3564: {
                        if (recoveredValue3524 == 0) {
                                 long recoveredValue3565 = (long)(recoveredValue3491);
                                 int recoveredValue3566 = (recoveredValue3519 > recoveredValue3565 ? 1 : recoveredValue3519 == recoveredValue3565 ? 0 : -1);
                                 if (recoveredValue3566 >= 0) {
                                    recoveredValue3597 = (long)(recoveredValue3519);
                        recoveredValue3598 = (int)(recoveredValue3521);
                        recoveredValue3599 = (int)(recoveredValue3523);
                                    break joinrecoveredValue3564;
                                 } else {
                                    int recoveredValue3568 = java.lang.Math.max((int)(recoveredValue3562), (int)(recoveredValue3563));
                                    int recoveredValue3569 = (8 * recoveredValue3568);
                                    int recoveredValue3570 = recoveredValue3569;
                                    int recoveredValue3571 = (recoveredValue3570 / 2);
                                    int recoveredValue3572 = (recoveredValue3523 + recoveredValue3571);
                                    int recoveredValue3573 = (recoveredValue3572 / recoveredValue3570);
                                    int recoveredValue3574 = (recoveredValue3570 * recoveredValue3573);
                                    int recoveredValue3575 = java.lang.Math.max((int)(recoveredValue3574), (int)(recoveredValue3570));
                                    int recoveredValue3576 = recoveredValue3575;
                                    long recoveredValue3577 = (long)(recoveredValue3575);
                                    long recoveredValue3578 = recoveredValue3577;
                                    recoveredValue3597 = (long)(recoveredValue3578);
                        recoveredValue3598 = (int)(recoveredValue3521);
                        recoveredValue3599 = (int)(recoveredValue3576);
                                    break joinrecoveredValue3564;
                                 }
                              } else {
                                 int recoveredValue3580 = (8 * recoveredValue3562);
                                 int recoveredValue3581 = recoveredValue3580;
                                 int recoveredValue3582 = (8 * recoveredValue3563);
                                 int recoveredValue3583 = recoveredValue3582;
                                 int recoveredValue3584 = (recoveredValue3581 / 2);
                                 int recoveredValue3585 = (recoveredValue3521 + recoveredValue3584);
                                 int recoveredValue3586 = (recoveredValue3585 / recoveredValue3581);
                                 int recoveredValue3587 = (recoveredValue3581 * recoveredValue3586);
                                 int recoveredValue3588 = java.lang.Math.max((int)(recoveredValue3587), (int)(recoveredValue3581));
                                 int recoveredValue3589 = recoveredValue3588;
                                 int recoveredValue3590 = (recoveredValue3583 / 2);
                                 int recoveredValue3591 = (recoveredValue3523 + recoveredValue3590);
                                 int recoveredValue3592 = (recoveredValue3591 / recoveredValue3583);
                                 int recoveredValue3593 = (recoveredValue3583 * recoveredValue3592);
                                 int recoveredValue3594 = java.lang.Math.max((int)(recoveredValue3593), (int)(recoveredValue3583));
                                 int recoveredValue3595 = recoveredValue3594;
                                 recoveredValue3597 = (long)(recoveredValue3519);
                        recoveredValue3598 = (int)(recoveredValue3589);
                        recoveredValue3599 = (int)(recoveredValue3595);
                                 break joinrecoveredValue3564;
                              }
                              }
                              recoveredValue3601 = (long)(recoveredValue3597);
                     recoveredValue3602 = (int)(recoveredValue3598);
                     recoveredValue3603 = (int)(recoveredValue3599);
                              break joinrecoveredValue3526;
                           }
                           }
                           int recoveredValue3604 = (recoveredValue3488 + recoveredValue3602);
                           int recoveredValue3605 = (recoveredValue3604 - 1);
                           int recoveredValue3606 = (recoveredValue3605 / recoveredValue3602);
                           int recoveredValue3607 = recoveredValue3606;
                           int recoveredValue3608 = (recoveredValue3491 + recoveredValue3603);
                           int recoveredValue3609 = (recoveredValue3608 - 1);
                           int recoveredValue3610 = (recoveredValue3609 / recoveredValue3603);
                           int recoveredValue3611 = recoveredValue3610;
                           joinrecoveredValue3612: {
                     if (recoveredValue3524 != 0) {
                              
                              break joinrecoveredValue3612;
                           } else {
                              boolean recoveredValue3614 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(322));
                              boolean recoveredValue3615 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(323));
                              boolean recoveredValue3616 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(324));
                              boolean recoveredValue3617 = ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2585__u00AE__uFEFF__u2014_((int)(325));
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2545__u00AE__uFEFF__u2014_((long)(recoveredValue3601));
                              long[] recoveredValue3618 = new long[1];
                              long recoveredValue3619 = (long)(recoveredValue3611);
                              recoveredValue3618[0] = recoveredValue3619;
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u253B__u00A9__uFEFF__u2014_((long[])(recoveredValue3618));
                              long[] recoveredValue3620 = new long[1];
                              long recoveredValue3621 = (long)(recoveredValue3611);
                              recoveredValue3620[0] = recoveredValue3621;
                              ((com.spire.presentation.packages.sprxhea)(arg1)).spr_u2590__u00AE__uFEFF__u2014_((long[])(recoveredValue3620));
                              
                              break joinrecoveredValue3612;
                           }
                           }
                           return (com.spire.presentation.packages.sprxhea)(arg1);
                        }
                     }
                  } else {
                     int recoveredValue3623 = recoveredValue2832 + (1);
                     recoveredValue2830[recoveredValue2832] = recoveredValue2827;
                     int recoveredValue3624 = (int)(recoveredValue3623);
                     int recoveredValue3625 = (int)(recoveredValue3623);
                     recoveredValue2832 = recoveredValue3624;
                     recoveredValue2833 = recoveredValue3625;
                     continue looprecoveredValue2834;
                  }
               }
            }
         }
      }
   }
}
