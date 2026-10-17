package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbgea;
import com.spire.presentation.packages.sprdfea;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprffea;
import com.spire.presentation.packages.sprhkea;
import com.spire.presentation.packages.spriiea;
import com.spire.presentation.packages.sprjas;
import com.spire.presentation.packages.sprkmea;
import com.spire.presentation.packages.sprlrl;
import com.spire.presentation.packages.sprmhea;
import com.spire.presentation.packages.sprmjea;
import com.spire.presentation.packages.sprmkea;
import com.spire.presentation.packages.sprmmea;
import com.spire.presentation.packages.sprnjea;
import com.spire.presentation.packages.sprpiea;
import com.spire.presentation.packages.sprsgea;
import com.spire.presentation.packages.spruiea;
import com.spire.presentation.packages.sprumea;
import com.spire.presentation.packages.spryiea;
import com.spire.presentation.packages.spryoja;
import com.spire.presentation.packages.sprzgea;
import java.awt.image.ColorConvertOp;
import java.awt.image.ColorModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferUShort;
import java.awt.image.DirectColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.awt.image.WritableRaster;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.SequenceInputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.w3c.dom.Node;
import sun.awt.image.ByteInterleavedRaster;
import com.sun.imageio.plugins.png.PNGMetadata;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.RenderedImage;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import javax.imageio.IIOException;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprkjea extends ImageReader {
   public static final int[] spr_u2326_;
   public Rectangle spr_u2243_;
   public DataInputStream spr_u2327_ = null;
   private sprmmea spr_u232B_;
   public int[] spr_u2339_;
   public static final int[] spr_u21A0_;
   public int spr_u233B_;
   public static final int[] spr_u224C_ = new int[]{1, -1, 3, 1, 2, -1, 4};
   private static final int[][] spr_u232D_;
   public ImageInputStream spr_u222E_ = null;
   private InputStream spr_u232C_;
   public int spr_u224B_;
   public static final int spr_uFE34_ = 1229209940;
   public static final int spr_u2042_ = 3;
   public static final int[] spr_u2030_;
   public static final int spr_uFE3C_ = 0;
   public static final int[] spr_u2023_;
   public static final int spr_u2013_ = 4;
   public static final int spr_uFEFF__u2014_ = 3;
   public static final int spr_u00AC_ = 2;
   public int spr_uFE3B_;
   public static final int spr_u203B_ = 2;
   public Point spr_u00A7_;
   public static final int spr_u2046_ = 1;
   public static final int spr_u2122_ = 6;
   public int spr_u2021_;
   public static final int spr_u2022_ = 4;
   public static final int spr_u00AE_ = 0;
   public int spr_u00A9_;
   public long spr_u2019_ = -1L;
   private boolean spr_u00B6_;
   private sprbgea spr_u201C_;
   private PNGMetadata spr_u2018_;
   public BufferedImage spr_u2020_;
   private boolean spr_u2026_;
   public int[] spr_u203C_;
   public int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public Raster readRaster(int i, ImageReadParam imagereadparam) throws IOException {
      return super.readRaster(i, imagereadparam);
   }

   public void spr_u2591__u00AC__uFEFF__u2014_/* $VF was: spr░¬﻿— */() {
      if (!this.spr_u2026_) {
         this.spr_u232C_ = spr_u233E__u00A9__uFEFF__u2014_/* $VF was: spr⌾©﻿— */((ImageInputStream)this.input);
         this.spr_u232B_ = new sprmmea(spr_u233E__u00A9__uFEFF__u2014_/* $VF was: spr⌾©﻿— */((ImageInputStream)this.input), sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0013FK\u0015\u0014O\rT\t"));
         this.spr_u201C_ = this.spr_u232B_.spr_u25CD__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◍﻿—﻿— */();
         this.spr_u2026_ = true;
      }
   }

   @Override
   public RenderedImage readAsRenderedImage(int i, ImageReadParam imagereadparam) throws IOException {
      return super.readAsRenderedImage(i, imagereadparam);
   }

   @Override
   public boolean hasThumbnails(int i) throws IOException {
      return super.hasThumbnails(i);
   }

   @Override
   public java.awt.image.BufferedImage read(int arg0, javax.imageio.ImageReadParam arg1) throws javax.imageio.IIOException {
      this.spr_u2515__u2521_((int)(arg0));
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u2591__u00AC__uFEFF__u2014_();
      java.awt.image.BufferedImage recoveredValue0 = this.spr_u2509__u00AC__uFEFF__u2014_((int)(arg0), (javax.imageio.ImageReadParam)(arg1));
      java.awt.image.BufferedImage recoveredValue1 = this.spr_u2589__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue0), (int)(arg0));
      return (java.awt.image.BufferedImage)(recoveredValue1);
   }

   @Override
   public IIOMetadata getStreamMetadata() throws IIOException {
      return null;
   }

   @Override
   public int getNumThumbnails(int i) throws IOException {
      return super.getNumThumbnails(i);
   }

   @Override
   public boolean canReadRaster() {
      return super.canReadRaster();
   }

   @Override
   public java.util.Iterator<javax.imageio.ImageTypeSpecifier> getImageTypes(int arg0) throws javax.imageio.IIOException {
      if (!(arg0 == 0)) {
         java.lang.IndexOutOfBoundsException recoveredValue3 = new java.lang.IndexOutOfBoundsException((java.lang.String)((com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(("H\u0010@\u001aD4O\u0019D\u0005\u0001\\\u001c]\u0011\\"))))));
         throw recoveredValue3;
      }
      this.spr_u2023__u00AC__uFEFF__u2014_();
      java.util.ArrayList recoveredValue5 = new java.util.ArrayList((int)(1));
      java.util.ArrayList recoveredValue6 = recoveredValue5;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue7 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue8 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue7)).IHDR_bitDepth;
      int recoveredValue9 = recoveredValue8;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue11 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue10)).IHDR_colorType;
      int recoveredValue12 = recoveredValue11;
      if (recoveredValue9 > 8) {
         int recoveredValue13 = 1;
         switch (recoveredValue12) {
            case 0: {
            java.util.ArrayList recoveredValue14 = (java.util.ArrayList)(recoveredValue6);
            looprecoveredValue15: while (true) {
               if (0 != 0) {
                  java.util.ArrayList recoveredValue16 = (java.util.ArrayList)(recoveredValue14);
                  recoveredValue14 = recoveredValue16;
                  continue looprecoveredValue15;
               } else {
                  javax.imageio.ImageTypeSpecifier recoveredValue17 = javax.imageio.ImageTypeSpecifier.createGrayscale((int)(recoveredValue9), (int)(recoveredValue13), (boolean)(((0 & 1) != 0)));
                  boolean recoveredValue18 = ((java.util.ArrayList)(recoveredValue14)).add((java.lang.Object)(recoveredValue17));
                  java.util.Iterator recoveredValue19 = ((java.util.ArrayList)(recoveredValue14)).iterator();
                  return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue19));
               }
            }
            }
            case 1: case 5: default: {
            java.util.Iterator recoveredValue20 = ((java.util.ArrayList)(recoveredValue6)).iterator();
            return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue20));
            }
            case 2: {
            if (recoveredValue9 != 8) {
               java.awt.color.ColorSpace recoveredValue21 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue22 = recoveredValue21;
               int[] recoveredValue23 = new int[3];
               int[] recoveredValue24 = recoveredValue23;
               recoveredValue24[0] = 0;
               recoveredValue24[1] = 1;
               recoveredValue24[2] = 2;
               javax.imageio.ImageTypeSpecifier recoveredValue25 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue22), (int[])(recoveredValue24), (int)(recoveredValue13), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue26 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue25));
               java.util.Iterator recoveredValue27 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue27));
            } else {
               javax.imageio.ImageTypeSpecifier recoveredValue28 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(5));
               boolean recoveredValue29 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue28));
               javax.imageio.ImageTypeSpecifier recoveredValue30 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(1));
               boolean recoveredValue31 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue30));
               javax.imageio.ImageTypeSpecifier recoveredValue32 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(4));
               boolean recoveredValue33 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue32));
               java.awt.color.ColorSpace recoveredValue34 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue35 = recoveredValue34;
               int[] recoveredValue36 = new int[3];
               int[] recoveredValue37 = recoveredValue36;
               recoveredValue37[0] = 0;
               recoveredValue37[1] = 1;
               recoveredValue37[2] = 2;
               javax.imageio.ImageTypeSpecifier recoveredValue38 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue35), (int[])(recoveredValue37), (int)(recoveredValue13), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue39 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue38));
               java.util.Iterator recoveredValue40 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue40));
            }
            }
            case 3: {
            int recoveredValue41 = (1 << recoveredValue9);
            int recoveredValue42 = recoveredValue41;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue43 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            byte[] recoveredValue44 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue43)).PLTE_red;
            byte[] recoveredValue45 = recoveredValue44;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue46 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            byte[] recoveredValue47 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue46)).PLTE_green;
            byte[] recoveredValue48 = recoveredValue47;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue49 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            byte[] recoveredValue50 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue49)).PLTE_blue;
            byte[] recoveredValue51 = recoveredValue50;
            int recoveredValue52 = recoveredValue45.length;
            if (recoveredValue52 >= recoveredValue42) {
               java.lang.Object recoveredValue53 = null;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue54 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               boolean recoveredValue55 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue54)).tRNS_present;
               if ((recoveredValue55 ? 1 : 0) == 0) {
                  javax.imageio.ImageTypeSpecifier recoveredValue56 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue45), (byte[])(recoveredValue48), (byte[])(recoveredValue51), (byte[])((byte[])(recoveredValue53)), (int)(recoveredValue9), (int)(0));
                  boolean recoveredValue57 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue56));
                  java.util.Iterator recoveredValue58 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                  return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue58));
               } else {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue59 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  byte[] recoveredValue60 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue59)).tRNS_alpha;
                  if (recoveredValue60 == null) {
                     javax.imageio.ImageTypeSpecifier recoveredValue61 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue45), (byte[])(recoveredValue48), (byte[])(recoveredValue51), (byte[])((byte[])(recoveredValue53)), (int)(recoveredValue9), (int)(0));
                     boolean recoveredValue62 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue61));
                     java.util.Iterator recoveredValue63 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                     return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue63));
                  } else {
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue64 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     byte[] recoveredValue65 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue64)).tRNS_alpha;
                     int recoveredValue66 = recoveredValue65.length;
                     int recoveredValue67 = recoveredValue45.length;
                     if (recoveredValue66 != recoveredValue67) {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue68 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue69 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue68)).tRNS_alpha;
                        int recoveredValue70 = recoveredValue45.length;
                        byte[] recoveredValue71 = java.util.Arrays.copyOf((byte[])(recoveredValue69), (int)(recoveredValue70));
                        byte[] recoveredValue72 = recoveredValue71;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue73 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue74 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue73)).tRNS_alpha;
                        int recoveredValue75 = recoveredValue74.length;
                        int recoveredValue76 = recoveredValue45.length;
                        java.util.Arrays.fill((byte[])(recoveredValue71), (int)(recoveredValue75), (int)(recoveredValue76), (byte)((byte)(-1)));
                        javax.imageio.ImageTypeSpecifier recoveredValue77 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue45), (byte[])(recoveredValue48), (byte[])(recoveredValue51), (byte[])(recoveredValue72), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue78 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue77));
                        java.util.Iterator recoveredValue79 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue79));
                     } else {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue80 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue81 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue80)).tRNS_alpha;
                        byte[] recoveredValue82 = recoveredValue81;
                        javax.imageio.ImageTypeSpecifier recoveredValue83 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue45), (byte[])(recoveredValue48), (byte[])(recoveredValue51), (byte[])(recoveredValue82), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue84 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue83));
                        java.util.Iterator recoveredValue85 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue85));
                     }
                  }
               }
            } else {
               byte[] recoveredValue86 = java.util.Arrays.copyOf((byte[])(recoveredValue45), (int)(recoveredValue42));
               byte[] recoveredValue87 = recoveredValue86;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue88 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue89 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue88)).PLTE_red;
               int recoveredValue90 = recoveredValue89.length;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue91 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue92 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue91)).PLTE_red;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue93 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue94 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue93)).PLTE_red;
               int recoveredValue95 = recoveredValue94.length;
               int recoveredValue96 = (recoveredValue95 - 1);
               byte recoveredValue97 = recoveredValue92[recoveredValue96];
               java.util.Arrays.fill((byte[])(recoveredValue86), (int)(recoveredValue90), (int)(recoveredValue42), (byte)(recoveredValue97));
               byte[] recoveredValue98 = java.util.Arrays.copyOf((byte[])(recoveredValue48), (int)(recoveredValue42));
               byte[] recoveredValue99 = recoveredValue98;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue100 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue101 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue100)).PLTE_green;
               int recoveredValue102 = recoveredValue101.length;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue103 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue104 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue103)).PLTE_green;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue105 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue106 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue105)).PLTE_green;
               int recoveredValue107 = recoveredValue106.length;
               int recoveredValue108 = (recoveredValue107 - 1);
               byte recoveredValue109 = recoveredValue104[recoveredValue108];
               java.util.Arrays.fill((byte[])(recoveredValue98), (int)(recoveredValue102), (int)(recoveredValue42), (byte)(recoveredValue109));
               byte[] recoveredValue110 = java.util.Arrays.copyOf((byte[])(recoveredValue51), (int)(recoveredValue42));
               byte[] recoveredValue111 = recoveredValue110;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue112 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue113 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue112)).PLTE_blue;
               int recoveredValue114 = recoveredValue113.length;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue115 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue116 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue115)).PLTE_blue;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue117 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue118 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue117)).PLTE_blue;
               int recoveredValue119 = recoveredValue118.length;
               int recoveredValue120 = (recoveredValue119 - 1);
               byte recoveredValue121 = recoveredValue116[recoveredValue120];
               java.util.Arrays.fill((byte[])(recoveredValue110), (int)(recoveredValue114), (int)(recoveredValue42), (byte)(recoveredValue121));
               java.lang.Object recoveredValue122 = null;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue123 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               boolean recoveredValue124 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue123)).tRNS_present;
               if ((recoveredValue124 ? 1 : 0) == 0) {
                  javax.imageio.ImageTypeSpecifier recoveredValue125 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue87), (byte[])(recoveredValue99), (byte[])(recoveredValue111), (byte[])((byte[])(recoveredValue122)), (int)(recoveredValue9), (int)(0));
                  boolean recoveredValue126 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue125));
                  java.util.Iterator recoveredValue127 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                  return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue127));
               } else {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue128 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  byte[] recoveredValue129 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue128)).tRNS_alpha;
                  if (recoveredValue129 == null) {
                     javax.imageio.ImageTypeSpecifier recoveredValue130 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue87), (byte[])(recoveredValue99), (byte[])(recoveredValue111), (byte[])((byte[])(recoveredValue122)), (int)(recoveredValue9), (int)(0));
                     boolean recoveredValue131 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue130));
                     java.util.Iterator recoveredValue132 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                     return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue132));
                  } else {
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue133 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     byte[] recoveredValue134 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue133)).tRNS_alpha;
                     int recoveredValue135 = recoveredValue134.length;
                     int recoveredValue136 = recoveredValue87.length;
                     if (recoveredValue135 != recoveredValue136) {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue137 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue138 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue137)).tRNS_alpha;
                        int recoveredValue139 = recoveredValue87.length;
                        byte[] recoveredValue140 = java.util.Arrays.copyOf((byte[])(recoveredValue138), (int)(recoveredValue139));
                        byte[] recoveredValue141 = recoveredValue140;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue142 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue143 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue142)).tRNS_alpha;
                        int recoveredValue144 = recoveredValue143.length;
                        int recoveredValue145 = recoveredValue87.length;
                        java.util.Arrays.fill((byte[])(recoveredValue140), (int)(recoveredValue144), (int)(recoveredValue145), (byte)((byte)(-1)));
                        javax.imageio.ImageTypeSpecifier recoveredValue146 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue87), (byte[])(recoveredValue99), (byte[])(recoveredValue111), (byte[])(recoveredValue141), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue147 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue146));
                        java.util.Iterator recoveredValue148 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue148));
                     } else {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue149 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue150 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue149)).tRNS_alpha;
                        byte[] recoveredValue151 = recoveredValue150;
                        javax.imageio.ImageTypeSpecifier recoveredValue152 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue87), (byte[])(recoveredValue99), (byte[])(recoveredValue111), (byte[])(recoveredValue151), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue153 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue152));
                        java.util.Iterator recoveredValue154 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue154));
                     }
                  }
               }
            }
            }
            case 4: {
            java.awt.color.ColorSpace recoveredValue155 = java.awt.color.ColorSpace.getInstance((int)(1003));
            java.awt.color.ColorSpace recoveredValue156 = recoveredValue155;
            int[] recoveredValue157 = new int[2];
            int[] recoveredValue158 = recoveredValue157;
            recoveredValue158[0] = 0;
            recoveredValue158[1] = 1;
            javax.imageio.ImageTypeSpecifier recoveredValue159 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue156), (int[])(recoveredValue158), (int)(recoveredValue13), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
            boolean recoveredValue160 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue159));
            java.util.Iterator recoveredValue161 = ((java.util.ArrayList)(recoveredValue6)).iterator();
            return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue161));
            }
            case 6: {
            if (recoveredValue9 != 8) {
               java.awt.color.ColorSpace recoveredValue162 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue163 = recoveredValue162;
               int[] recoveredValue164 = new int[4];
               int[] recoveredValue165 = recoveredValue164;
               recoveredValue165[0] = 0;
               recoveredValue165[1] = 1;
               recoveredValue165[2] = 2;
               recoveredValue165[3] = 3;
               javax.imageio.ImageTypeSpecifier recoveredValue166 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue163), (int[])(recoveredValue165), (int)(recoveredValue13), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue167 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue166));
               java.util.Iterator recoveredValue168 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue168));
            } else {
               javax.imageio.ImageTypeSpecifier recoveredValue169 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(6));
               boolean recoveredValue170 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue169));
               javax.imageio.ImageTypeSpecifier recoveredValue171 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(2));
               boolean recoveredValue172 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue171));
               java.awt.color.ColorSpace recoveredValue173 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue174 = recoveredValue173;
               int[] recoveredValue175 = new int[4];
               int[] recoveredValue176 = recoveredValue175;
               recoveredValue176[0] = 0;
               recoveredValue176[1] = 1;
               recoveredValue176[2] = 2;
               recoveredValue176[3] = 3;
               javax.imageio.ImageTypeSpecifier recoveredValue177 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue174), (int[])(recoveredValue176), (int)(recoveredValue13), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue178 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue177));
               java.util.Iterator recoveredValue179 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue179));
            }
            }
         }
      } else {
         int recoveredValue180 = 0;
         switch (recoveredValue12) {
            case 0: {
            java.util.ArrayList recoveredValue181 = (java.util.ArrayList)(recoveredValue6);
            looprecoveredValue182: while (true) {
               if (0 != 0) {
                  java.util.ArrayList recoveredValue183 = (java.util.ArrayList)(recoveredValue181);
                  recoveredValue181 = recoveredValue183;
                  continue looprecoveredValue182;
               } else {
                  javax.imageio.ImageTypeSpecifier recoveredValue184 = javax.imageio.ImageTypeSpecifier.createGrayscale((int)(recoveredValue9), (int)(recoveredValue180), (boolean)(((0 & 1) != 0)));
                  boolean recoveredValue185 = ((java.util.ArrayList)(recoveredValue181)).add((java.lang.Object)(recoveredValue184));
                  java.util.Iterator recoveredValue186 = ((java.util.ArrayList)(recoveredValue181)).iterator();
                  return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue186));
               }
            }
            }
            case 1: case 5: default: {
            java.util.Iterator recoveredValue187 = ((java.util.ArrayList)(recoveredValue6)).iterator();
            return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue187));
            }
            case 2: {
            if (recoveredValue9 != 8) {
               java.awt.color.ColorSpace recoveredValue188 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue189 = recoveredValue188;
               int[] recoveredValue190 = new int[3];
               int[] recoveredValue191 = recoveredValue190;
               recoveredValue191[0] = 0;
               recoveredValue191[1] = 1;
               recoveredValue191[2] = 2;
               javax.imageio.ImageTypeSpecifier recoveredValue192 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue189), (int[])(recoveredValue191), (int)(recoveredValue180), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue193 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue192));
               java.util.Iterator recoveredValue194 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue194));
            } else {
               javax.imageio.ImageTypeSpecifier recoveredValue195 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(5));
               boolean recoveredValue196 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue195));
               javax.imageio.ImageTypeSpecifier recoveredValue197 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(1));
               boolean recoveredValue198 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue197));
               javax.imageio.ImageTypeSpecifier recoveredValue199 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(4));
               boolean recoveredValue200 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue199));
               java.awt.color.ColorSpace recoveredValue201 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue202 = recoveredValue201;
               int[] recoveredValue203 = new int[3];
               int[] recoveredValue204 = recoveredValue203;
               recoveredValue204[0] = 0;
               recoveredValue204[1] = 1;
               recoveredValue204[2] = 2;
               javax.imageio.ImageTypeSpecifier recoveredValue205 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue202), (int[])(recoveredValue204), (int)(recoveredValue180), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue206 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue205));
               java.util.Iterator recoveredValue207 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue207));
            }
            }
            case 3: {
            int recoveredValue208 = (1 << recoveredValue9);
            int recoveredValue209 = recoveredValue208;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue210 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            byte[] recoveredValue211 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue210)).PLTE_red;
            byte[] recoveredValue212 = recoveredValue211;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue213 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            byte[] recoveredValue214 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue213)).PLTE_green;
            byte[] recoveredValue215 = recoveredValue214;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue216 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            byte[] recoveredValue217 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue216)).PLTE_blue;
            byte[] recoveredValue218 = recoveredValue217;
            int recoveredValue219 = recoveredValue212.length;
            if (recoveredValue219 >= recoveredValue209) {
               java.lang.Object recoveredValue220 = null;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue221 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               boolean recoveredValue222 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue221)).tRNS_present;
               if ((recoveredValue222 ? 1 : 0) == 0) {
                  javax.imageio.ImageTypeSpecifier recoveredValue223 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue212), (byte[])(recoveredValue215), (byte[])(recoveredValue218), (byte[])((byte[])(recoveredValue220)), (int)(recoveredValue9), (int)(0));
                  boolean recoveredValue224 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue223));
                  java.util.Iterator recoveredValue225 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                  return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue225));
               } else {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue226 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  byte[] recoveredValue227 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue226)).tRNS_alpha;
                  if (recoveredValue227 == null) {
                     javax.imageio.ImageTypeSpecifier recoveredValue228 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue212), (byte[])(recoveredValue215), (byte[])(recoveredValue218), (byte[])((byte[])(recoveredValue220)), (int)(recoveredValue9), (int)(0));
                     boolean recoveredValue229 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue228));
                     java.util.Iterator recoveredValue230 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                     return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue230));
                  } else {
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue231 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     byte[] recoveredValue232 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue231)).tRNS_alpha;
                     int recoveredValue233 = recoveredValue232.length;
                     int recoveredValue234 = recoveredValue212.length;
                     if (recoveredValue233 != recoveredValue234) {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue235 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue236 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue235)).tRNS_alpha;
                        int recoveredValue237 = recoveredValue212.length;
                        byte[] recoveredValue238 = java.util.Arrays.copyOf((byte[])(recoveredValue236), (int)(recoveredValue237));
                        byte[] recoveredValue239 = recoveredValue238;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue240 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue241 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue240)).tRNS_alpha;
                        int recoveredValue242 = recoveredValue241.length;
                        int recoveredValue243 = recoveredValue212.length;
                        java.util.Arrays.fill((byte[])(recoveredValue238), (int)(recoveredValue242), (int)(recoveredValue243), (byte)((byte)(-1)));
                        javax.imageio.ImageTypeSpecifier recoveredValue244 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue212), (byte[])(recoveredValue215), (byte[])(recoveredValue218), (byte[])(recoveredValue239), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue245 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue244));
                        java.util.Iterator recoveredValue246 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue246));
                     } else {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue247 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue248 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue247)).tRNS_alpha;
                        byte[] recoveredValue249 = recoveredValue248;
                        javax.imageio.ImageTypeSpecifier recoveredValue250 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue212), (byte[])(recoveredValue215), (byte[])(recoveredValue218), (byte[])(recoveredValue249), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue251 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue250));
                        java.util.Iterator recoveredValue252 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue252));
                     }
                  }
               }
            } else {
               byte[] recoveredValue253 = java.util.Arrays.copyOf((byte[])(recoveredValue212), (int)(recoveredValue209));
               byte[] recoveredValue254 = recoveredValue253;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue255 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue256 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue255)).PLTE_red;
               int recoveredValue257 = recoveredValue256.length;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue258 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue259 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue258)).PLTE_red;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue260 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue261 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue260)).PLTE_red;
               int recoveredValue262 = recoveredValue261.length;
               int recoveredValue263 = (recoveredValue262 - 1);
               byte recoveredValue264 = recoveredValue259[recoveredValue263];
               java.util.Arrays.fill((byte[])(recoveredValue253), (int)(recoveredValue257), (int)(recoveredValue209), (byte)(recoveredValue264));
               byte[] recoveredValue265 = java.util.Arrays.copyOf((byte[])(recoveredValue215), (int)(recoveredValue209));
               byte[] recoveredValue266 = recoveredValue265;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue267 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue268 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue267)).PLTE_green;
               int recoveredValue269 = recoveredValue268.length;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue270 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue271 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue270)).PLTE_green;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue272 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue273 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue272)).PLTE_green;
               int recoveredValue274 = recoveredValue273.length;
               int recoveredValue275 = (recoveredValue274 - 1);
               byte recoveredValue276 = recoveredValue271[recoveredValue275];
               java.util.Arrays.fill((byte[])(recoveredValue265), (int)(recoveredValue269), (int)(recoveredValue209), (byte)(recoveredValue276));
               byte[] recoveredValue277 = java.util.Arrays.copyOf((byte[])(recoveredValue218), (int)(recoveredValue209));
               byte[] recoveredValue278 = recoveredValue277;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue279 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue280 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue279)).PLTE_blue;
               int recoveredValue281 = recoveredValue280.length;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue282 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue283 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue282)).PLTE_blue;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue284 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               byte[] recoveredValue285 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue284)).PLTE_blue;
               int recoveredValue286 = recoveredValue285.length;
               int recoveredValue287 = (recoveredValue286 - 1);
               byte recoveredValue288 = recoveredValue283[recoveredValue287];
               java.util.Arrays.fill((byte[])(recoveredValue277), (int)(recoveredValue281), (int)(recoveredValue209), (byte)(recoveredValue288));
               java.lang.Object recoveredValue289 = null;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue290 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               boolean recoveredValue291 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue290)).tRNS_present;
               if ((recoveredValue291 ? 1 : 0) == 0) {
                  javax.imageio.ImageTypeSpecifier recoveredValue292 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue254), (byte[])(recoveredValue266), (byte[])(recoveredValue278), (byte[])((byte[])(recoveredValue289)), (int)(recoveredValue9), (int)(0));
                  boolean recoveredValue293 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue292));
                  java.util.Iterator recoveredValue294 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                  return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue294));
               } else {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue295 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  byte[] recoveredValue296 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue295)).tRNS_alpha;
                  if (recoveredValue296 == null) {
                     javax.imageio.ImageTypeSpecifier recoveredValue297 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue254), (byte[])(recoveredValue266), (byte[])(recoveredValue278), (byte[])((byte[])(recoveredValue289)), (int)(recoveredValue9), (int)(0));
                     boolean recoveredValue298 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue297));
                     java.util.Iterator recoveredValue299 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                     return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue299));
                  } else {
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue300 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     byte[] recoveredValue301 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue300)).tRNS_alpha;
                     int recoveredValue302 = recoveredValue301.length;
                     int recoveredValue303 = recoveredValue254.length;
                     if (recoveredValue302 != recoveredValue303) {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue304 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue305 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue304)).tRNS_alpha;
                        int recoveredValue306 = recoveredValue254.length;
                        byte[] recoveredValue307 = java.util.Arrays.copyOf((byte[])(recoveredValue305), (int)(recoveredValue306));
                        byte[] recoveredValue308 = recoveredValue307;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue309 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue310 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue309)).tRNS_alpha;
                        int recoveredValue311 = recoveredValue310.length;
                        int recoveredValue312 = recoveredValue254.length;
                        java.util.Arrays.fill((byte[])(recoveredValue307), (int)(recoveredValue311), (int)(recoveredValue312), (byte)((byte)(-1)));
                        javax.imageio.ImageTypeSpecifier recoveredValue313 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue254), (byte[])(recoveredValue266), (byte[])(recoveredValue278), (byte[])(recoveredValue308), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue314 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue313));
                        java.util.Iterator recoveredValue315 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue315));
                     } else {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue316 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        byte[] recoveredValue317 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue316)).tRNS_alpha;
                        byte[] recoveredValue318 = recoveredValue317;
                        javax.imageio.ImageTypeSpecifier recoveredValue319 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue254), (byte[])(recoveredValue266), (byte[])(recoveredValue278), (byte[])(recoveredValue318), (int)(recoveredValue9), (int)(0));
                        boolean recoveredValue320 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue319));
                        java.util.Iterator recoveredValue321 = ((java.util.ArrayList)(recoveredValue6)).iterator();
                        return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue321));
                     }
                  }
               }
            }
            }
            case 4: {
            java.awt.color.ColorSpace recoveredValue322 = java.awt.color.ColorSpace.getInstance((int)(1003));
            java.awt.color.ColorSpace recoveredValue323 = recoveredValue322;
            int[] recoveredValue324 = new int[2];
            int[] recoveredValue325 = recoveredValue324;
            recoveredValue325[0] = 0;
            recoveredValue325[1] = 1;
            javax.imageio.ImageTypeSpecifier recoveredValue326 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue323), (int[])(recoveredValue325), (int)(recoveredValue180), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
            boolean recoveredValue327 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue326));
            java.util.Iterator recoveredValue328 = ((java.util.ArrayList)(recoveredValue6)).iterator();
            return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue328));
            }
            case 6: {
            if (recoveredValue9 != 8) {
               java.awt.color.ColorSpace recoveredValue329 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue330 = recoveredValue329;
               int[] recoveredValue331 = new int[4];
               int[] recoveredValue332 = recoveredValue331;
               recoveredValue332[0] = 0;
               recoveredValue332[1] = 1;
               recoveredValue332[2] = 2;
               recoveredValue332[3] = 3;
               javax.imageio.ImageTypeSpecifier recoveredValue333 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue330), (int[])(recoveredValue332), (int)(recoveredValue180), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue334 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue333));
               java.util.Iterator recoveredValue335 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue335));
            } else {
               javax.imageio.ImageTypeSpecifier recoveredValue336 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(6));
               boolean recoveredValue337 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue336));
               javax.imageio.ImageTypeSpecifier recoveredValue338 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(2));
               boolean recoveredValue339 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue338));
               java.awt.color.ColorSpace recoveredValue340 = java.awt.color.ColorSpace.getInstance((int)(1000));
               java.awt.color.ColorSpace recoveredValue341 = recoveredValue340;
               int[] recoveredValue342 = new int[4];
               int[] recoveredValue343 = recoveredValue342;
               recoveredValue343[0] = 0;
               recoveredValue343[1] = 1;
               recoveredValue343[2] = 2;
               recoveredValue343[3] = 3;
               javax.imageio.ImageTypeSpecifier recoveredValue344 = javax.imageio.ImageTypeSpecifier.createInterleaved((java.awt.color.ColorSpace)(recoveredValue341), (int[])(recoveredValue343), (int)(recoveredValue180), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
               boolean recoveredValue345 = ((java.util.ArrayList)(recoveredValue6)).add((java.lang.Object)(recoveredValue344));
               java.util.Iterator recoveredValue346 = ((java.util.ArrayList)(recoveredValue6)).iterator();
               return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue346));
            }
            }
         }
      }
   }

   public sprkjea(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u2243_ = null;
      this.spr_u224B_ = -1;
      this.spr_u2021_ = -1;
      this.spr_u00A9_ = 0;
      this.spr_uFE3B_ = 6;
      this.spr_u2339_ = null;
      this.spr_u203C_ = null;
      this.spr_u00A7_ = new Point(0, 0);
      this.spr_u2020_ = null;
      this.spr_u233B_ = 0;
      this.spr_u2018_ = new PNGMetadata();
      this.spr_u00B6_ = false;
      this.spr_u2031_ = false;
      this.spr_u232C_ = null;
      this.spr_u2026_ = false;
      this.spr_u232B_ = null;
      this.spr_u201C_ = null;
   }

   public static boolean spr_u2504__u00AC__uFEFF__u2014_/* $VF was: spr┄¬﻿— */(int i) {
      return (i & 524288) != 0;
   }

   @Override
   public void reset() {
      super.reset();
      this.spr_u215E__u00AC__uFEFF__u2014_/* $VF was: spr⅞¬﻿— */();
   }

   @Override
   public ImageReadParam getDefaultReadParam() {
      return new ImageReadParam();
   }

   @Override
   public BufferedImage readTile(int i, int j, int k) throws IOException {
      return super.readTile(i, j, k);
   }

   @Override
   public javax.imageio.metadata.IIOMetadata getImageMetadata(int arg0) throws javax.imageio.IIOException {
      if (!(arg0 == 0)) {
         java.lang.IndexOutOfBoundsException recoveredValue3 = new java.lang.IndexOutOfBoundsException((java.lang.String)((com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(("H\u0010@\u001aD4O\u0019D\u0005\u0001\\\u001c]\u0011\\"))))));
         throw recoveredValue3;
      }
      this.spr_u21AE__u00AC__uFEFF__u2014_();
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue4 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      this.spr_u2440__u00A9__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue4));
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue5)).gAMA_present = ((0 & 1) != 0);
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).sRGB_present = ((0 & 1) != 0);
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue7 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue7)).PLTE_present = ((0 & 1) != 0);
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue8 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue8)).tRNS_present = ((0 & 1) != 0);
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue9 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue9)).pHYs_present = ((0 & 1) != 0);
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      return (javax.imageio.metadata.IIOMetadata)(recoveredValue10);
   }

   @Override
   public boolean isRandomAccessEasy(int i) throws IOException {
      return super.isRandomAccessEasy(i);
   }

   @Override
   public void setInput(Object object, boolean i, boolean j) {
      super.setInput(object, (boolean)i, (boolean)j);
      this.spr_u222E_ = (ImageInputStream)object;
      this.spr_u215E__u00AC__uFEFF__u2014_/* $VF was: spr⅞¬﻿— */();
   }

   @Override
   public int getTileHeight(int i) throws IOException {
      return super.getTileHeight(i);
   }

   @Override
   public int getWidth(int i) throws IIOException {
      if (i != 0) {
         throw new IndexOutOfBoundsException(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("jHbBflmAf]#\u0004>\u00053\u0004"));
      }

      this.spr_u2023__u00AC__uFEFF__u2014_/* $VF was: spr‣¬﻿— */();
      return this.spr_u2018_.IHDR_width;
   }

   @Override
   public int getNumImages(boolean i) throws IIOException {
      if (this.spr_u222E_ == null) {
         throw new IllegalStateException(sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0012\u0001\u0014O\rT\t\u0001\u000eN\bS\u001eD]R\u0018U\\"));
      } else if (this.seekForwardOnly && i) {
         throw new IllegalStateException(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vf@hclWtDqALKo\\#DmA#DoIlRP@bW`M#FbK$Q#GlQk\u0005a@#QqPf\u0004"));
      } else {
         return 1;
      }
   }

   @Override
   public boolean isImageTiled(int i) throws IOException {
      return super.isImageTiled(i);
   }

   static {
      int[] aint1 = new int[7];
      boolean flag = true;
      aint1[0] = 0;
      aint1[1] = 4;
      aint1[2] = 0;
      aint1[3] = 2;
      aint1[4] = 0;
      aint1[5] = 1;
      aint1[6] = 0;
      spr_u2030_ = aint1;
      aint1 = new int[7];
      flag = true;
      aint1[0] = 0;
      aint1[1] = 0;
      aint1[2] = 4;
      aint1[3] = 0;
      aint1[4] = 2;
      aint1[5] = 0;
      aint1[6] = 1;
      spr_u2326_ = aint1;
      aint1 = new int[8];
      flag = true;
      aint1[0] = 8;
      aint1[1] = 8;
      aint1[2] = 4;
      aint1[3] = 4;
      aint1[4] = 2;
      aint1[5] = 2;
      aint1[6] = 1;
      aint1[7] = 1;
      spr_u21A0_ = aint1;
      aint1 = new int[8];
      flag = true;
      aint1[0] = 8;
      aint1[1] = 8;
      aint1[2] = 8;
      aint1[3] = 4;
      aint1[4] = 4;
      aint1[5] = 2;
      aint1[6] = 2;
      aint1[7] = 1;
      spr_u2023_ = aint1;
      int[][] aint = new int[5][];
      flag = true;
      aint[0] = null;
      int[] aint2 = new int[1];
      boolean flag1 = true;
      aint2[0] = 0;
      aint[1] = aint2;
      aint2 = new int[2];
      flag1 = true;
      aint2[0] = 0;
      aint2[1] = 1;
      aint[2] = aint2;
      aint2 = new int[3];
      flag1 = true;
      aint2[0] = 0;
      aint2[1] = 1;
      aint2[2] = 2;
      aint[3] = aint2;
      aint2 = new int[4];
      flag1 = true;
      aint2[0] = 0;
      aint2[1] = 1;
      aint2[2] = 2;
      aint2[3] = 3;
      aint[4] = aint2;
      spr_u232D_ = aint;
   }

   @Override
   public int getHeight(int i) throws IIOException {
      if (i != 0) {
         throw new IndexOutOfBoundsException(sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0010@\u001aD4O\u0019D\u0005\u0001\\\u001c]\u0011\\"));
      }

      this.spr_u2023__u00AC__uFEFF__u2014_/* $VF was: spr‣¬﻿— */();
      return this.spr_u2018_.IHDR_height;
   }

   @Override
   public int getTileWidth(int i) throws IOException {
      return super.getTileWidth(i);
   }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 != 0) {
               throw new IndexOutOfBoundsException(sprjas.spr_u2156__u201C_((String)"jHbBflmAf]#\u0004>\u00053\u0004"));
           }
       }

   private void spr_u2023__u00AC__uFEFF__u2014_() throws javax.imageio.IIOException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00B6_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u232C_;
      if (!(recoveredValue1 != null)) {
         com.spire.presentation.packages.spreica recoveredValue5 = new com.spire.presentation.packages.spreica((java.lang.String)((com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(("4O\rT\t\u0001\u000eN\bS\u001eD]O\u0012U]R\u0018U\\"))))));
         throw recoveredValue5;
      }
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u2591__u00AC__uFEFF__u2014_();
      this.spr_u222D__u00A9__uFEFF__u2014_();
      this.spr_u25CD__u00AC__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u00B6_ = ((1 & 1) != 0);
      return;
   }

   private /* synthetic */ void spr_u215E__u00AC__uFEFF__u2014_() {
        sprkjea sprkjea2 = this;
        this.spr_u00B6_ = false;
        sprkjea2.spr_u2031_ = false;
        sprkjea2.spr_u2018_ = null;
        this.spr_u2327_ = null;
        this.spr_u232C_ = null;
        if (this.spr_u232B_ != null) {
            this.spr_u232B_.spr_u2502__u00AE_();
            this.spr_u232B_ = null;
        }
        this.spr_u201C_ = null;
        this.spr_u2026_ = false;
    }

   private static /* synthetic */ InputStream spr_u233E__u00A9__uFEFF__u2014_(ImageInputStream arg0) {
        block4: {
            try {
                int n;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (arg0 == null) break block4;
                ImageInputStream imageInputStream = arg0;
                ImageInputStream imageInputStream2 = imageInputStream;
                imageInputStream.mark();
                byte[] byArray = new byte[1024];
                while ((n = imageInputStream2.read(byArray)) > -1) {
                    imageInputStream2 = arg0;
                    byteArrayOutputStream.write(byArray, 0, n);
                }
                ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                byteArrayOutputStream2.flush();
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                arg0.reset();
                byteArrayOutputStream2.close();
                return byteArrayInputStream;
            }
            catch (IOException iOException) {
                return null;
            }
        }
        return null;
    }

   private void spr_u21AE__u00AC__uFEFF__u2014_() throws javax.imageio.IIOException {
      boolean recoveredValue0 = this.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         this.spr_u2023__u00AC__uFEFF__u2014_();
         this.spr_u2243__u00AC__uFEFF__u2014_();
         this.spr_u2030__u00AC__uFEFF__u2014_();
         this.spr_u250D__u00AC__uFEFF__u2014_();
         this.spr_u25D1__u00AC__uFEFF__u2014_();
         this.spr_u253F__u00AC__uFEFF__u2014_();
         this.spr_u3027__u00AC__uFEFF__u2014_();
         this.spr_u233B__u00A9__uFEFF__u2014_();
         this.spr_u257D__u00AC__uFEFF__u2014_();
         this.spr_u322B__u20E1__u00AC__uFEFF__u2014_();
         this.spr_u2524__u00AC__uFEFF__u2014_();
         this.spr_u232B__u00A9__uFEFF__u2014_();
         this.spr_u251C__u00A9__uFEFF__u2014_();
         this.spr_u2446__u00A9__uFEFF__u2014_();
         this.spr_u2525__u00AC__uFEFF__u2014_();
         this.spr_u2022__u00AC__uFEFF__u2014_();
         this.spr_u2500__u00AC__uFEFF__u2014_();
         this.spr_u2031_ = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private java.awt.image.BufferedImage spr_u2509__u00AC__uFEFF__u2014_(int arg0, javax.imageio.ImageReadParam arg1) throws javax.imageio.IIOException {
      if (!(arg0 == 0)) {
         java.lang.IndexOutOfBoundsException recoveredValue3 = new java.lang.IndexOutOfBoundsException((java.lang.String)((com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(("H\u0010@\u001aD4O\u0019D\u0005\u0001\\\u001c]\u0011\\"))))));
         throw recoveredValue3;
      }
      this.spr_u2526__u00A9__uFEFF__u2014_((javax.imageio.ImageReadParam)(arg1));
      java.awt.image.BufferedImage recoveredValue4 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
      return (java.awt.image.BufferedImage)(recoveredValue4);
   }

   private void spr_u3027__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprmkea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2026__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprmkea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != null) {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprmkea)(recoveredValue2)).spr_u2585__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).iCCP_profileName = recoveredValue4;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprmkea)(recoveredValue2)).spr_u250B__u2502_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue5)).iCCP_compressionMethod = recoveredValue6;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue7 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprmkea)(recoveredValue2)).spr_u2538__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue7)).iCCP_compressedProfile = recoveredValue8;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue9 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue9)).iCCP_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u222D__u00A9__uFEFF__u2014_() {
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue1 = new com.sun.imageio.plugins.png.PNGMetadata();
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_ = recoveredValue1;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue2 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2)).IHDR_present = ((1 & 1) != 0);
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      com.spire.presentation.packages.sprbgea recoveredValue4 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprggea recoveredValue5 = ((com.spire.presentation.packages.sprbgea)(recoveredValue4)).spr_u2523__u2120_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprggea)(recoveredValue5)).spr_u215F__uFEFF__u2014__uFEFF__u2014_();
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).IHDR_width = recoveredValue6;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue7 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      com.spire.presentation.packages.sprbgea recoveredValue8 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprggea recoveredValue9 = ((com.spire.presentation.packages.sprbgea)(recoveredValue8)).spr_u2523__u2120_();
      int recoveredValue10 = ((com.spire.presentation.packages.sprggea)(recoveredValue9)).spr_u21A1__u224B_();
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue7)).IHDR_height = recoveredValue10;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue11 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      com.spire.presentation.packages.sprbgea recoveredValue12 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprggea recoveredValue13 = ((com.spire.presentation.packages.sprbgea)(recoveredValue12)).spr_u2523__u2120_();
      int recoveredValue14 = ((com.spire.presentation.packages.sprggea)(recoveredValue13)).spr_u222F__u2013__uFEFF__u2014_();
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue11)).IHDR_bitDepth = recoveredValue14;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      com.spire.presentation.packages.sprbgea recoveredValue16 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprggea recoveredValue17 = ((com.spire.presentation.packages.sprbgea)(recoveredValue16)).spr_u2523__u2120_();
      int recoveredValue18 = ((com.spire.presentation.packages.sprggea)(recoveredValue17)).spr_u25A6__uFEFF__u2014__uFEFF__u2014_();
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue15)).IHDR_colorType = recoveredValue18;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue19 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      com.spire.presentation.packages.sprbgea recoveredValue20 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprggea recoveredValue21 = ((com.spire.presentation.packages.sprbgea)(recoveredValue20)).spr_u2523__u2120_();
      int recoveredValue22 = ((com.spire.presentation.packages.sprggea)(recoveredValue21)).spr_u2155__u2013__uFEFF__u2014_();
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue19)).IHDR_compressionMethod = recoveredValue22;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue23 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      com.spire.presentation.packages.sprbgea recoveredValue24 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprggea recoveredValue25 = ((com.spire.presentation.packages.sprbgea)(recoveredValue24)).spr_u2523__u2120_();
      int recoveredValue26 = ((com.spire.presentation.packages.sprggea)(recoveredValue25)).spr_u2581__u2013__uFEFF__u2014_();
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue23)).IHDR_filterMethod = recoveredValue26;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue27 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      com.spire.presentation.packages.sprbgea recoveredValue28 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprggea recoveredValue29 = ((com.spire.presentation.packages.sprbgea)(recoveredValue28)).spr_u2523__u2120_();
      int recoveredValue30 = ((com.spire.presentation.packages.sprggea)(recoveredValue29)).spr_u2590__uFEFF__u2014__uFEFF__u2014_();
      ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue27)).IHDR_interlaceMethod = recoveredValue30;
      return;
   }

   private void spr_u25D1__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprwjea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u244A__uFEFF__u2014__uFEFF__u2014_();
      if (recoveredValue1 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprbgea recoveredValue2 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
         com.spire.presentation.packages.sprwjea recoveredValue3 = ((com.spire.presentation.packages.sprbgea)(recoveredValue2)).spr_u244A__uFEFF__u2014__uFEFF__u2014_();
         double recoveredValue4 = ((com.spire.presentation.packages.sprwjea)(recoveredValue3)).spr_u2547__u2593_();
         double recoveredValue5 = recoveredValue4;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue7 = (recoveredValue5 * 100000.0D);
         double recoveredValue8 = (recoveredValue7 + 0.5D);
         int recoveredValue9 = (int)(recoveredValue8);
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).gAMA_gamma = recoveredValue9;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue10)).gAMA_present = ((1 & 1) != 0);
         return;
      }
   }

   private void spr_u250D__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprumea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2553__u2120_();
      com.spire.presentation.packages.sprumea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != null) {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue4 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_u2536__u2013__uFEFF__u2014_();
         int recoveredValue5 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue4));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).cHRM_whitePointX = recoveredValue5;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue7 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_u2586__u2013__uFEFF__u2014_();
         int recoveredValue8 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue7));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).cHRM_whitePointY = recoveredValue8;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue9 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue10 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_u25CF__uFEFF__u2014__uFEFF__u2014_();
         int recoveredValue11 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue10));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue9)).cHRM_redX = recoveredValue11;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue12 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue13 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_u232C__u2013__uFEFF__u2014_();
         int recoveredValue14 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue13));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue12)).cHRM_redY = recoveredValue14;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue16 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_u2326__u2013__uFEFF__u2014_();
         int recoveredValue17 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue16));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue15)).cHRM_greenX = recoveredValue17;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue18 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue19 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_u2019__u00AC__uFEFF__u2014_();
         int recoveredValue20 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue19));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue18)).cHRM_greenY = recoveredValue20;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue21 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue22 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_uFE3B__u2013__uFEFF__u2014_();
         int recoveredValue23 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue22));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue21)).cHRM_blueX = recoveredValue23;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue24 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         double recoveredValue25 = ((com.spire.presentation.packages.sprumea)(recoveredValue2)).spr_u2591__uFEFF__u2014__uFEFF__u2014_();
         int recoveredValue26 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue25));
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue24)).cHRM_blueY = recoveredValue26;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue27 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue27)).cHRM_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u322B__u20E1__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.spruiea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2155__u2120_();
      com.spire.presentation.packages.spruiea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != null) {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue4 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).IHDR_colorType;
         int recoveredValue5 = recoveredValue4;
         if (recoveredValue4 == 0) {
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            int recoveredValue7 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2500__u2013__uFEFF__u2014_();
            ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).sBIT_grayBits = recoveredValue7;
            if (recoveredValue5 == 4) {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue8 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int recoveredValue9 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue8)).sBIT_alphaBits = recoveredValue9;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue10)).sBIT_colorType = recoveredValue5;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue11 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue11)).sBIT_present = ((1 & 1) != 0);
               return;
            } else {
               if (recoveredValue5 != 6) {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue12 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue12)).sBIT_colorType = recoveredValue5;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue13 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue13)).sBIT_present = ((1 & 1) != 0);
                  return;
               } else {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue14 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue15 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue14)).sBIT_alphaBits = recoveredValue15;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue16 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue16)).sBIT_colorType = recoveredValue5;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue17 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue17)).sBIT_present = ((1 & 1) != 0);
                  return;
               }
            }
         } else {
            if (recoveredValue5 != 4) {
               if (recoveredValue5 == 2) {
                  int[] recoveredValue18 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u00B6__u25A1_();
                  int[] recoveredValue19 = recoveredValue18;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue20 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue21 = recoveredValue19[0];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue20)).sBIT_redBits = recoveredValue21;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue22 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue23 = recoveredValue19[1];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue22)).sBIT_greenBits = recoveredValue23;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue24 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue25 = recoveredValue19[2];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue24)).sBIT_blueBits = recoveredValue25;
                  if (recoveredValue5 == 4) {
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue26 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     int recoveredValue27 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue26)).sBIT_alphaBits = recoveredValue27;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue28 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue28)).sBIT_colorType = recoveredValue5;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue29 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue29)).sBIT_present = ((1 & 1) != 0);
                     return;
                  } else {
                     if (recoveredValue5 != 6) {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue30 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue30)).sBIT_colorType = recoveredValue5;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue31 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue31)).sBIT_present = ((1 & 1) != 0);
                        return;
                     } else {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue32 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        int recoveredValue33 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue32)).sBIT_alphaBits = recoveredValue33;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue34 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue34)).sBIT_colorType = recoveredValue5;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue35 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue35)).sBIT_present = ((1 & 1) != 0);
                        return;
                     }
                  }
               } else {
                  if (recoveredValue5 == 3) {
                     int[] recoveredValue36 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u00B6__u25A1_();
                     int[] recoveredValue37 = recoveredValue36;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue38 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     int recoveredValue39 = recoveredValue37[0];
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue38)).sBIT_redBits = recoveredValue39;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue40 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     int recoveredValue41 = recoveredValue37[1];
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue40)).sBIT_greenBits = recoveredValue41;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue42 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     int recoveredValue43 = recoveredValue37[2];
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue42)).sBIT_blueBits = recoveredValue43;
                     if (recoveredValue5 == 4) {
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue44 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        int recoveredValue45 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue44)).sBIT_alphaBits = recoveredValue45;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue46 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue46)).sBIT_colorType = recoveredValue5;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue47 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue47)).sBIT_present = ((1 & 1) != 0);
                        return;
                     } else {
                        if (recoveredValue5 != 6) {
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue48 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue48)).sBIT_colorType = recoveredValue5;
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue49 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue49)).sBIT_present = ((1 & 1) != 0);
                           return;
                        } else {
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue50 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           int recoveredValue51 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue50)).sBIT_alphaBits = recoveredValue51;
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue52 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue52)).sBIT_colorType = recoveredValue5;
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue53 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue53)).sBIT_present = ((1 & 1) != 0);
                           return;
                        }
                     }
                  } else {
                     if (recoveredValue5 != 6) {
                        if (recoveredValue5 == 4) {
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue54 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           int recoveredValue55 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue54)).sBIT_alphaBits = recoveredValue55;
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue56 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue56)).sBIT_colorType = recoveredValue5;
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue57 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue57)).sBIT_present = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue5 != 6) {
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue58 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue58)).sBIT_colorType = recoveredValue5;
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue59 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue59)).sBIT_present = ((1 & 1) != 0);
                              return;
                           } else {
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue60 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              int recoveredValue61 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue60)).sBIT_alphaBits = recoveredValue61;
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue62 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue62)).sBIT_colorType = recoveredValue5;
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue63 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue63)).sBIT_present = ((1 & 1) != 0);
                              return;
                           }
                        }
                     } else {
                        int[] recoveredValue64 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u00B6__u25A1_();
                        int[] recoveredValue65 = recoveredValue64;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue66 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        int recoveredValue67 = recoveredValue65[0];
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue66)).sBIT_redBits = recoveredValue67;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue68 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        int recoveredValue69 = recoveredValue65[1];
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue68)).sBIT_greenBits = recoveredValue69;
                        com.sun.imageio.plugins.png.PNGMetadata recoveredValue70 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                        int recoveredValue71 = recoveredValue65[2];
                        ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue70)).sBIT_blueBits = recoveredValue71;
                        if (recoveredValue5 == 4) {
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue72 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           int recoveredValue73 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue72)).sBIT_alphaBits = recoveredValue73;
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue74 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue74)).sBIT_colorType = recoveredValue5;
                           com.sun.imageio.plugins.png.PNGMetadata recoveredValue75 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue75)).sBIT_present = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue5 != 6) {
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue76 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue76)).sBIT_colorType = recoveredValue5;
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue77 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue77)).sBIT_present = ((1 & 1) != 0);
                              return;
                           } else {
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue78 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              int recoveredValue79 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue78)).sBIT_alphaBits = recoveredValue79;
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue80 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue80)).sBIT_colorType = recoveredValue5;
                              com.sun.imageio.plugins.png.PNGMetadata recoveredValue81 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue81)).sBIT_present = ((1 & 1) != 0);
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue82 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int recoveredValue83 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2500__u2013__uFEFF__u2014_();
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue82)).sBIT_grayBits = recoveredValue83;
               if (recoveredValue5 == 4) {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue84 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue85 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue84)).sBIT_alphaBits = recoveredValue85;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue86 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue86)).sBIT_colorType = recoveredValue5;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue87 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue87)).sBIT_present = ((1 & 1) != 0);
                  return;
               } else {
                  if (recoveredValue5 != 6) {
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue88 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue88)).sBIT_colorType = recoveredValue5;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue89 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue89)).sBIT_present = ((1 & 1) != 0);
                     return;
                  } else {
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue90 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     int recoveredValue91 = ((com.spire.presentation.packages.spruiea)(recoveredValue2)).spr_u2103__u2013__uFEFF__u2014_();
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue90)).sBIT_alphaBits = recoveredValue91;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue92 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue92)).sBIT_colorType = recoveredValue5;
                     com.sun.imageio.plugins.png.PNGMetadata recoveredValue93 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue93)).sBIT_present = ((1 & 1) != 0);
                     return;
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u232B__u00A9__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprnjea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2518__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprnjea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return;
      } else {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprnjea)(recoveredValue2)).spr_u2523__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).sRGB_renderingIntent = recoveredValue4;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue5)).sRGB_present = ((1 & 1) != 0);
         return;
      }
   }

   private void spr_u2030__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.spranea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2514__u2120_();
      if (recoveredValue1 != null) {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue2 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue3 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2)).IHDR_colorType;
         if (recoveredValue3 != 3) {
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue4 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            int recoveredValue5 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue4)).IHDR_colorType;
            if (recoveredValue5 == 0) {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).bKGD_colorType = 0;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue7 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               com.spire.presentation.packages.sprbgea recoveredValue8 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
               com.spire.presentation.packages.spranea recoveredValue9 = ((com.spire.presentation.packages.sprbgea)(recoveredValue8)).spr_u2514__u2120_();
               int recoveredValue10 = ((com.spire.presentation.packages.spranea)(recoveredValue9)).spr_uFEFF__u2014__u2013__uFEFF__u2014_();
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue7)).bKGD_gray = recoveredValue10;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue11 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue11)).bKGD_present = ((1 & 1) != 0);
               return;
            } else {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue12 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int recoveredValue13 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue12)).IHDR_colorType;
               if (recoveredValue13 != 4) {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue14 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue14)).bKGD_colorType = 2;
                  com.spire.presentation.packages.sprbgea recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
                  com.spire.presentation.packages.spranea recoveredValue16 = ((com.spire.presentation.packages.sprbgea)(recoveredValue15)).spr_u2514__u2120_();
                  int[] recoveredValue17 = ((com.spire.presentation.packages.spranea)(recoveredValue16)).spr_u00B6__u25A1_();
                  int[] recoveredValue18 = recoveredValue17;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue19 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue20 = recoveredValue18[0];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue19)).bKGD_red = recoveredValue20;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue21 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue22 = recoveredValue18[1];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue21)).bKGD_green = recoveredValue22;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue23 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  int recoveredValue24 = recoveredValue18[2];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue23)).bKGD_blue = recoveredValue24;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue25 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue25)).bKGD_present = ((1 & 1) != 0);
                  return;
               } else {
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue26 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue26)).bKGD_colorType = 0;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue27 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprbgea recoveredValue28 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
                  com.spire.presentation.packages.spranea recoveredValue29 = ((com.spire.presentation.packages.sprbgea)(recoveredValue28)).spr_u2514__u2120_();
                  int recoveredValue30 = ((com.spire.presentation.packages.spranea)(recoveredValue29)).spr_uFEFF__u2014__u2013__uFEFF__u2014_();
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue27)).bKGD_gray = recoveredValue30;
                  com.sun.imageio.plugins.png.PNGMetadata recoveredValue31 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue31)).bKGD_present = ((1 & 1) != 0);
                  return;
               }
            }
         } else {
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue32 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue32)).bKGD_colorType = 3;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue33 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            com.spire.presentation.packages.sprbgea recoveredValue34 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
            com.spire.presentation.packages.spranea recoveredValue35 = ((com.spire.presentation.packages.sprbgea)(recoveredValue34)).spr_u2514__u2120_();
            int recoveredValue36 = ((com.spire.presentation.packages.spranea)(recoveredValue35)).spr_uFE3C__u2013__uFEFF__u2014_();
            ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue33)).bKGD_index = recoveredValue36;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue37 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue37)).bKGD_present = ((1 & 1) != 0);
            return;
         }
      } else {
         return;
      }
   }

   private void spr_u2525__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprpiea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2517__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprpiea recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 != null)) {
         return;
      }
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue4 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).IHDR_colorType;
      int recoveredValue5 = recoveredValue4;
      if (recoveredValue4 != 3) {
         if (recoveredValue5 != 0) {
            if (recoveredValue5 != 2) {
               java.lang.String recoveredValue6 = "DWb\\(doUkD#DmA#wDgP\u0005jHbBfV#Hb\\#KlQ#MbSf\u0005b\u0005wwMv#FkPmN/\u0005jBmJqLmB#Lw\u000b";
               java.lang.String recoveredValue7 = com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
               ((com.spire.presentation.packages.sprkjea)(this)).processWarningOccurred((java.lang.String)(recoveredValue7));
               return;
            } else {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue8 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue8)).tRNS_colorType = 2;
               int[] recoveredValue9 = ((com.spire.presentation.packages.sprpiea)(recoveredValue2)).spr_u00B6__u25A1_();
               int[] recoveredValue10 = recoveredValue9;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue11 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int recoveredValue12 = recoveredValue10[0];
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue11)).tRNS_red = recoveredValue12;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue13 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int recoveredValue14 = recoveredValue10[1];
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue13)).tRNS_green = recoveredValue14;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int recoveredValue16 = recoveredValue10[2];
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue15)).tRNS_blue = recoveredValue16;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue17 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue17)).tRNS_present = ((1 & 1) != 0);
               return;
            }
         } else {
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue18 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue18)).tRNS_colorType = 0;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue19 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            int recoveredValue20 = ((com.spire.presentation.packages.sprpiea)(recoveredValue2)).spr_uFEFF__u2014__u2013__uFEFF__u2014_();
            ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue19)).tRNS_gray = recoveredValue20;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue21 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue21)).tRNS_present = ((1 & 1) != 0);
            return;
         }
      } else {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue22 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue22)).tRNS_colorType = 3;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue23 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         byte[] recoveredValue24 = ((com.spire.presentation.packages.sprpiea)(recoveredValue2)).spr_u2582__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue23)).tRNS_alpha = recoveredValue24;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue25 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue25)).tRNS_present = ((1 & 1) != 0);
         return;
      }
   }

   private void spr_u2243__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprdfea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprdfea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != null) {
         byte[][] recoveredValue3 = ((com.spire.presentation.packages.sprdfea)(recoveredValue2)).spr_u2020__u250D_();
         byte[][] recoveredValue4 = recoveredValue3;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue5)).PLTE_present = ((1 & 1) != 0);
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         byte[] recoveredValue7 = recoveredValue4[0];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).PLTE_red = recoveredValue7;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue8 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         byte[] recoveredValue9 = recoveredValue4[1];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue8)).PLTE_green = recoveredValue9;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         byte[] recoveredValue11 = recoveredValue4[2];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue10)).PLTE_blue = recoveredValue11;
         return;
      } else {
         return;
      }
   }

   private void spr_u257D__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprmhea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u246B__u2120_();
      com.spire.presentation.packages.sprmhea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != null) {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         long recoveredValue4 = ((com.spire.presentation.packages.sprmhea)(recoveredValue2)).spr_u2509__u2013__uFEFF__u2014_();
         int recoveredValue5 = (int)(recoveredValue4);
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).pHYs_pixelsPerUnitXAxis = recoveredValue5;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         long recoveredValue7 = ((com.spire.presentation.packages.sprmhea)(recoveredValue2)).spr_u2593__uFEFF__u2014__uFEFF__u2014_();
         int recoveredValue8 = (int)(recoveredValue7);
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).pHYs_pixelsPerUnitYAxis = recoveredValue8;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue9 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprmhea)(recoveredValue2)).spr_u2154__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue9)).pHYs_unitSpecifier = recoveredValue10;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue11 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue11)).pHYs_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u2446__u00A9__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.spryiea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u215E__u21A0_();
      com.spire.presentation.packages.spryiea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != null) {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue4 = ((com.spire.presentation.packages.spryiea)(recoveredValue2)).spr_u2580__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).tIME_year = recoveredValue4;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue6 = ((com.spire.presentation.packages.spryiea)(recoveredValue2)).spr_u25A4__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue5)).tIME_month = recoveredValue6;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue7 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue8 = ((com.spire.presentation.packages.spryiea)(recoveredValue2)).spr_u2541__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue7)).tIME_day = recoveredValue8;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue9 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue10 = ((com.spire.presentation.packages.spryiea)(recoveredValue2)).spr_u2155__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue9)).tIME_hour = recoveredValue10;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue11 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue12 = ((com.spire.presentation.packages.spryiea)(recoveredValue2)).spr_u252E__u253D_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue11)).tIME_minute = recoveredValue12;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue13 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue14 = ((com.spire.presentation.packages.spryiea)(recoveredValue2)).spr_u2515__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue13)).tIME_second = recoveredValue14;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue15)).tIME_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u2440__u00A9__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         java.util.ArrayList recoveredValue4 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).zTXt_compressionMethod;
         int recoveredValue5 = ((java.util.ArrayList)(recoveredValue4)).size();
         if (recoveredValue2 >= recoveredValue5) {
            return;
         } else {
            java.util.ArrayList recoveredValue6 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).zTXt_compressionMethod;
            java.lang.Object recoveredValue7 = ((java.util.ArrayList)(recoveredValue6)).get((int)(recoveredValue1));
            java.lang.Integer recoveredValue8 = (java.lang.Integer)(recoveredValue7);
            int recoveredValue9 = ((java.lang.Integer)(recoveredValue8)).intValue();
            if (recoveredValue9 == 0) {
               int recoveredValue10 = recoveredValue1 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue1 = recoveredValue11;
               recoveredValue2 = recoveredValue12;
               continue looprecoveredValue3;
            } else {
               java.util.ArrayList recoveredValue13 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).zTXt_compressionMethod;
               java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(0));
               java.lang.Object recoveredValue15 = ((java.util.ArrayList)(recoveredValue13)).set((int)(recoveredValue1), (java.lang.Object)(recoveredValue14));
               int recoveredValue16 = recoveredValue1 + (1);
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue16);
               recoveredValue1 = recoveredValue17;
               recoveredValue2 = recoveredValue18;
               continue looprecoveredValue3;
            }
         }
      }
   }

   private void spr_u253F__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprzhea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2502__uFEFF__u2014__uFEFF__u2014_();
      if (recoveredValue1 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprbgea recoveredValue2 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
         com.spire.presentation.packages.sprzhea recoveredValue3 = ((com.spire.presentation.packages.sprbgea)(recoveredValue2)).spr_u2502__uFEFF__u2014__uFEFF__u2014_();
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprzhea)(recoveredValue3)).spr_u2514__u2013__uFEFF__u2014_();
         int[] recoveredValue5 = recoveredValue4;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue7 = recoveredValue5.length;
         char[] recoveredValue8 = new char[recoveredValue7];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue6)).hIST_histogram = recoveredValue8;
         int recoveredValue9 = 0;
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            int recoveredValue13 = recoveredValue5.length;
            if (recoveredValue11 >= recoveredValue13) {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue14 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue14)).hIST_present = ((1 & 1) != 0);
               return;
            } else {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               char[] recoveredValue16 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue15)).hIST_histogram;
               int recoveredValue17 = recoveredValue5[recoveredValue10];
               char recoveredValue18 = (char)(recoveredValue17);
               int recoveredValue19 = recoveredValue10 + (1);
               recoveredValue16[recoveredValue10] = recoveredValue18;
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue19);
               recoveredValue10 = recoveredValue20;
               recoveredValue11 = recoveredValue21;
               continue looprecoveredValue12;
            }
         }
      }
   }

   private void spr_u251C__u00A9__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u322C__u20DD__u2120_();
      java.util.Iterator recoveredValue2 = ((java.util.List)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprhkea recoveredValue8 = (com.spire.presentation.packages.sprhkea)(recoveredValue7);
            com.spire.presentation.packages.sprhkea recoveredValue9 = recoveredValue8;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue11 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue10)).tEXt_keyword;
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprhkea)(recoveredValue9)).spr_u2447_();
            boolean recoveredValue13 = ((java.util.ArrayList)(recoveredValue11)).add((java.lang.Object)(recoveredValue12));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue14 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue15 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue14)).tEXt_text;
            java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprhkea)(recoveredValue9)).spr_u2157__u2555_();
            boolean recoveredValue17 = ((java.util.ArrayList)(recoveredValue15)).add((java.lang.Object)(recoveredValue16));
            java.util.Iterator recoveredValue18 = (java.util.Iterator)(recoveredValue3);
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2524__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      com.spire.presentation.packages.sprzgea recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_uFE3C__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprzgea recoveredValue2 = recoveredValue1;
      if (recoveredValue1 != null) {
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzgea)(recoveredValue2)).spr_u2533__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).sPLT_paletteName = recoveredValue4;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprzgea)(recoveredValue2)).spr_u2542__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue5)).sPLT_sampleDepth = recoveredValue6;
         int[] recoveredValue7 = ((com.spire.presentation.packages.sprzgea)(recoveredValue2)).spr_u2579__u2512_();
         int[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = ((com.spire.presentation.packages.sprzgea)(recoveredValue2)).spr_u2582__u2013__uFEFF__u2014_();
         int recoveredValue10 = recoveredValue9;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue11 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int[] recoveredValue12 = new int[recoveredValue10];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue11)).sPLT_red = recoveredValue12;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue13 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int[] recoveredValue14 = new int[recoveredValue10];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue13)).sPLT_green = recoveredValue14;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int[] recoveredValue16 = new int[recoveredValue10];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue15)).sPLT_blue = recoveredValue16;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue17 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int[] recoveredValue18 = new int[recoveredValue10];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue17)).sPLT_alpha = recoveredValue18;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue19 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int[] recoveredValue20 = new int[recoveredValue10];
         ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue19)).sPLT_frequency = recoveredValue20;
         int recoveredValue21 = 0;
         int recoveredValue22 = 0;
         int recoveredValue23 = (int)(recoveredValue21);
         int recoveredValue24 = (int)(recoveredValue22);
         int recoveredValue25 = (int)(recoveredValue21);
         looprecoveredValue26: while (true) {
            int recoveredValue27 = recoveredValue8.length;
            if (recoveredValue25 >= recoveredValue27) {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue28 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue28)).sPLT_present = ((1 & 1) != 0);
               return;
            } else {
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue29 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int[] recoveredValue30 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue29)).sPLT_red;
               int recoveredValue31 = recoveredValue8[recoveredValue23];
               int recoveredValue32 = recoveredValue23 + (1);
               recoveredValue30[recoveredValue24] = recoveredValue31;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue33 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int[] recoveredValue34 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue33)).sPLT_green;
               int recoveredValue35 = recoveredValue8[recoveredValue32];
               int recoveredValue36 = recoveredValue32 + (1);
               recoveredValue34[recoveredValue24] = recoveredValue35;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue37 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int[] recoveredValue38 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue37)).sPLT_blue;
               int recoveredValue39 = recoveredValue8[recoveredValue36];
               int recoveredValue40 = recoveredValue36 + (1);
               recoveredValue38[recoveredValue24] = recoveredValue39;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue41 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int[] recoveredValue42 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue41)).sPLT_alpha;
               int recoveredValue43 = recoveredValue8[recoveredValue40];
               int recoveredValue44 = recoveredValue40 + (1);
               recoveredValue42[recoveredValue24] = recoveredValue43;
               com.sun.imageio.plugins.png.PNGMetadata recoveredValue45 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
               int[] recoveredValue46 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue45)).sPLT_frequency;
               int recoveredValue47 = recoveredValue8[recoveredValue44];
               int recoveredValue48 = recoveredValue44 + (1);
               int recoveredValue49 = recoveredValue24 + (1);
               recoveredValue46[recoveredValue24] = recoveredValue47;
               int recoveredValue50 = (int)(recoveredValue48);
               int recoveredValue51 = (int)(recoveredValue49);
               int recoveredValue52 = (int)(recoveredValue48);
               recoveredValue23 = recoveredValue50;
               recoveredValue24 = recoveredValue51;
               recoveredValue25 = recoveredValue52;
               continue looprecoveredValue26;
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2022__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2120__u2120_();
      java.util.Iterator recoveredValue2 = ((java.util.List)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprmjea recoveredValue8 = (com.spire.presentation.packages.sprmjea)(recoveredValue7);
            com.spire.presentation.packages.sprmjea recoveredValue9 = recoveredValue8;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue11 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue10)).zTXt_keyword;
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprmjea)(recoveredValue9)).spr_u2447_();
            boolean recoveredValue13 = ((java.util.ArrayList)(recoveredValue11)).add((java.lang.Object)(recoveredValue12));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue14 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue15 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue14)).zTXt_compressionMethod;
            int recoveredValue16 = ((com.spire.presentation.packages.sprmjea)(recoveredValue9)).spr_u250B__u2502_();
            java.lang.Integer recoveredValue17 = java.lang.Integer.valueOf((int)(recoveredValue16));
            boolean recoveredValue18 = ((java.util.ArrayList)(recoveredValue15)).add((java.lang.Object)(recoveredValue17));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue19 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue20 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue19)).zTXt_text;
            java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprmjea)(recoveredValue9)).spr_u2157__u2555_();
            boolean recoveredValue22 = ((java.util.ArrayList)(recoveredValue20)).add((java.lang.Object)(recoveredValue21));
            java.util.Iterator recoveredValue23 = (java.util.Iterator)(recoveredValue3);
            recoveredValue4 = recoveredValue23;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u233B__u00A9__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbgea recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
      java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprbgea)(recoveredValue0)).spr_u2018__uFEFF__u2014__uFEFF__u2014_();
      java.util.Iterator recoveredValue2 = ((java.util.List)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprkmea recoveredValue8 = (com.spire.presentation.packages.sprkmea)(recoveredValue7);
            com.spire.presentation.packages.sprkmea recoveredValue9 = recoveredValue8;
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue11 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue10)).iTXt_keyword;
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprkmea)(recoveredValue9)).spr_u2447_();
            boolean recoveredValue13 = ((java.util.ArrayList)(recoveredValue11)).add((java.lang.Object)(recoveredValue12));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue14 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue15 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue14)).iTXt_compressionFlag;
            boolean recoveredValue16 = ((com.spire.presentation.packages.sprkmea)(recoveredValue9)).spr_u2517__u203C_();
            java.lang.Boolean recoveredValue17 = java.lang.Boolean.valueOf((boolean)(recoveredValue16));
            boolean recoveredValue18 = ((java.util.ArrayList)(recoveredValue15)).add((java.lang.Object)(recoveredValue17));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue19 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue20 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue19)).iTXt_compressionMethod;
            int recoveredValue21 = ((com.spire.presentation.packages.sprkmea)(recoveredValue9)).spr_u250B__u2502_();
            java.lang.Integer recoveredValue22 = java.lang.Integer.valueOf((int)(recoveredValue21));
            boolean recoveredValue23 = ((java.util.ArrayList)(recoveredValue20)).add((java.lang.Object)(recoveredValue22));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue24 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue25 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue24)).iTXt_languageTag;
            java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprkmea)(recoveredValue9)).spr_u2527__u2013__uFEFF__u2014_();
            boolean recoveredValue27 = ((java.util.ArrayList)(recoveredValue25)).add((java.lang.Object)(recoveredValue26));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue28 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue29 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue28)).iTXt_translatedKeyword;
            java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprkmea)(recoveredValue9)).spr_u258A__u2013__uFEFF__u2014_();
            boolean recoveredValue31 = ((java.util.ArrayList)(recoveredValue29)).add((java.lang.Object)(recoveredValue30));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue32 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
            java.util.ArrayList recoveredValue33 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue32)).iTXt_text;
            java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprkmea)(recoveredValue9)).spr_u2157__u2555_();
            boolean recoveredValue35 = ((java.util.ArrayList)(recoveredValue33)).add((java.lang.Object)(recoveredValue34));
            java.util.Iterator recoveredValue36 = (java.util.Iterator)(recoveredValue3);
            recoveredValue4 = recoveredValue36;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2500__u00AC__uFEFF__u2014_() throws javax.imageio.IIOException {
      looprecoveredValue0: while (true) {
         try {
            javax.imageio.stream.ImageInputStream recoveredValue1 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
            int recoveredValue2 = ((javax.imageio.stream.ImageInputStream)(recoveredValue1)).readInt();
            int recoveredValue3 = recoveredValue2;
            javax.imageio.stream.ImageInputStream recoveredValue4 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
            int recoveredValue5 = ((javax.imageio.stream.ImageInputStream)(recoveredValue4)).readInt();
            if (!(recoveredValue5 != 1229209940)) {
               javax.imageio.stream.ImageInputStream recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
               int recoveredValue7 = ((javax.imageio.stream.ImageInputStream)(recoveredValue6)).skipBytes((int)(-8));
               javax.imageio.stream.ImageInputStream recoveredValue8 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
               long recoveredValue9 = ((javax.imageio.stream.ImageInputStream)(recoveredValue8)).getStreamPosition();
               ((com.spire.presentation.packages.sprkjea)(this)).spr_u2019_ = recoveredValue9;
               return;
            }
            javax.imageio.stream.ImageInputStream recoveredValue10 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
            int recoveredValue11 = (recoveredValue3 + 4);
            int recoveredValue12 = ((javax.imageio.stream.ImageInputStream)(recoveredValue10)).skipBytes((int)(recoveredValue11));
            continue looprecoveredValue0;
         } catch (java.io.IOException recoveredValue13) {
            javax.imageio.IIOException recoveredValue17 = new javax.imageio.IIOException((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("`qWlW#VhLsUjKd\u0005SkD\u0005n@wDgDwD"))))), (java.lang.Throwable)(recoveredValue13));
            throw recoveredValue17;
         }
      }
   }

   private void spr_u25CD__u00AC__uFEFF__u2014_() throws javax.imageio.IIOException {
      try {
         byte[] recoveredValue0 = new byte[8];
         byte[] recoveredValue1 = recoveredValue0;
         javax.imageio.stream.ImageInputStream recoveredValue2 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         ((javax.imageio.stream.ImageInputStream)(recoveredValue2)).readFully((byte[])(recoveredValue1));
         javax.imageio.stream.ImageInputStream recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         int recoveredValue4 = ((javax.imageio.stream.ImageInputStream)(recoveredValue3)).readInt();
         int recoveredValue5 = recoveredValue4;
         javax.imageio.stream.ImageInputStream recoveredValue6 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         int recoveredValue7 = ((javax.imageio.stream.ImageInputStream)(recoveredValue6)).readInt();
         int recoveredValue8 = recoveredValue7;
         javax.imageio.stream.ImageInputStream recoveredValue9 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         int recoveredValue10 = ((javax.imageio.stream.ImageInputStream)(recoveredValue9)).readInt();
         int recoveredValue11 = recoveredValue10;
         javax.imageio.stream.ImageInputStream recoveredValue12 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         int recoveredValue13 = ((javax.imageio.stream.ImageInputStream)(recoveredValue12)).readInt();
         int recoveredValue14 = recoveredValue13;
         javax.imageio.stream.ImageInputStream recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         ((javax.imageio.stream.ImageInputStream)(recoveredValue15)).readFully((byte[])(recoveredValue1), (int)(0), (int)(5));
         javax.imageio.stream.ImageInputStream recoveredValue16 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         int recoveredValue17 = ((javax.imageio.stream.ImageInputStream)(recoveredValue16)).skipBytes((int)(4));
         javax.imageio.stream.ImageInputStream recoveredValue18 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         javax.imageio.stream.ImageInputStream recoveredValue19 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         long recoveredValue20 = ((javax.imageio.stream.ImageInputStream)(recoveredValue19)).getStreamPosition();
         ((javax.imageio.stream.ImageInputStream)(recoveredValue18)).flushBefore((long)(recoveredValue20));
         return;
      } catch (java.io.IOException recoveredValue21) {
         javax.imageio.IIOException recoveredValue25 = new javax.imageio.IIOException((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("l,j#@qWlW#WfDgLmB#uMb#MfDg@q\u0004"))))), (java.lang.Throwable)(recoveredValue21));
         throw recoveredValue25;
      }
   }

   private java.awt.image.BufferedImage spr_u2589__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int arg1) throws javax.imageio.IIOException {
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      java.awt.image.BufferedImage recoveredValue72;
      int recoveredValue73;
      double[] recoveredValue74;
      java.awt.image.BufferedImage recoveredValue75;
      int recoveredValue76;
      double[] recoveredValue77;
      tryExitrecoveredValue3: {
tryExitrecoveredValue4: {
try {
         com.spire.presentation.packages.sprmmea recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u232B_;
         com.spire.presentation.packages.sprndea recoveredValue6 = ((com.spire.presentation.packages.sprmmea)(recoveredValue5)).spr_u2030_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprndea)(recoveredValue6)).spr_u00B6_;
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprbgea recoveredValue9 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201C_;
         double[] recoveredValue10 = ((com.spire.presentation.packages.sprbgea)(recoveredValue9)).spr_u2327__u253A_();
         double[] recoveredValue11 = recoveredValue10;
         double recoveredValue12 = recoveredValue10[0];
         int recoveredValue13 = (recoveredValue12 > 0.0D ? 1 : recoveredValue12 == 0.0D ? 0 : -1);
         joinrecoveredValue14: {
   if (recoveredValue13 <= 0) {
            
            break joinrecoveredValue14;
         } else {
            double recoveredValue16 = recoveredValue11[1];
            int recoveredValue17 = (recoveredValue16 > 0.0D ? 1 : recoveredValue16 == 0.0D ? 0 : -1);
            if (recoveredValue17 <= 0) {
               
               break joinrecoveredValue14;
            } else {
               java.lang.String recoveredValue19 = "E\rH%";
               java.lang.String recoveredValue20 = com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
               double recoveredValue21 = recoveredValue11[0];
               float recoveredValue22 = (float)(recoveredValue21);
               java.lang.Float recoveredValue23 = java.lang.Float.valueOf((float)(recoveredValue22));
               java.lang.Object recoveredValue24 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue20), (java.lang.Object)(recoveredValue23));
               java.lang.String recoveredValue25 = "gUj|";
               java.lang.String recoveredValue26 = com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
               double recoveredValue27 = recoveredValue11[1];
               float recoveredValue28 = (float)(recoveredValue27);
               java.lang.Float recoveredValue29 = java.lang.Float.valueOf((float)(recoveredValue28));
               java.lang.Object recoveredValue30 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue26), (java.lang.Object)(recoveredValue29));
               
               break joinrecoveredValue14;
            }
         }
         }
         java.lang.String recoveredValue32 = "C\u0014U\u000eQ-H\u0005D\u0011";
         java.lang.String recoveredValue33 = com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
         java.lang.Integer recoveredValue34 = java.lang.Integer.valueOf((int)(recoveredValue8));
         java.lang.Object recoveredValue35 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue33), (java.lang.Object)(recoveredValue34));
         if (recoveredValue8 > 32) {
            java.awt.image.BufferedImage recoveredValue36 = this.spr_u2510__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
            java.awt.image.BufferedImage recoveredValue37 = recoveredValue36;
            java.lang.String recoveredValue38 = "C\u0014U\u000eQ-H\u0005D\u0011";
            java.lang.String recoveredValue39 = "Uj]fIEJqHbQ";
            java.lang.String recoveredValue40 = com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(recoveredValue39));
            java.lang.Integer recoveredValue41 = java.lang.Integer.valueOf((int)(2498570));
            java.lang.Object recoveredValue42 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue40), (java.lang.Object)(recoveredValue41));
            java.lang.String recoveredValue43 = com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
            java.lang.Integer recoveredValue44 = java.lang.Integer.valueOf((int)(32));
            java.lang.Object recoveredValue45 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue43), (java.lang.Object)(recoveredValue44));
            recoveredValue72 = (java.awt.image.BufferedImage)(recoveredValue37);
recoveredValue73 = (int)(recoveredValue8);
recoveredValue74 = (double[])(recoveredValue11);
            break tryExitrecoveredValue3;
         } else {
            java.awt.image.ColorModel recoveredValue47 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
            java.awt.image.ColorModel recoveredValue48 = recoveredValue47;
            boolean recoveredValue49 = this.spr_u2449__u00A9__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0), (int)(arg1));
            if ((recoveredValue49 ? 1 : 0) == 0) {
               int recoveredValue50 = ((java.awt.image.ColorModel)(recoveredValue48)).getPixelSize();
               if (recoveredValue50 != 2) {
                  recoveredValue75 = (java.awt.image.BufferedImage)(arg0);
recoveredValue76 = (int)(recoveredValue8);
recoveredValue77 = (double[])(recoveredValue11);
                  break tryExitrecoveredValue4;
               } else {
                  int recoveredValue52 = ((java.awt.image.BufferedImage)(arg0)).getType();
                  if (recoveredValue52 != 12) {
                     recoveredValue75 = (java.awt.image.BufferedImage)(arg0);
recoveredValue76 = (int)(recoveredValue8);
recoveredValue77 = (double[])(recoveredValue11);
                     break tryExitrecoveredValue4;
                  } else {
                     java.awt.image.BufferedImage recoveredValue54 = this.spr_u2510__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                     java.awt.image.BufferedImage recoveredValue55 = recoveredValue54;
                     recoveredValue75 = (java.awt.image.BufferedImage)(recoveredValue55);
recoveredValue76 = (int)(recoveredValue8);
recoveredValue77 = (double[])(recoveredValue11);
                     break tryExitrecoveredValue4;
                  }
               }
            } else {
               int recoveredValue57 = ((java.awt.image.BufferedImage)(arg0)).getType();
               if (recoveredValue57 != 6) {
                  java.awt.image.BufferedImage recoveredValue58 = this.spr_u2510__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                  java.awt.image.BufferedImage recoveredValue59 = recoveredValue58;
                  recoveredValue75 = (java.awt.image.BufferedImage)(recoveredValue59);
recoveredValue76 = (int)(recoveredValue8);
recoveredValue77 = (double[])(recoveredValue11);
                  break tryExitrecoveredValue4;
               } else {
                  int recoveredValue61 = ((java.awt.image.ColorModel)(recoveredValue48)).getPixelSize();
                  if (recoveredValue61 != 2) {
                     recoveredValue75 = (java.awt.image.BufferedImage)(arg0);
recoveredValue76 = (int)(recoveredValue8);
recoveredValue77 = (double[])(recoveredValue11);
                     break tryExitrecoveredValue4;
                  } else {
                     int recoveredValue63 = ((java.awt.image.BufferedImage)(arg0)).getType();
                     if (recoveredValue63 != 12) {
                        recoveredValue75 = (java.awt.image.BufferedImage)(arg0);
recoveredValue76 = (int)(recoveredValue8);
recoveredValue77 = (double[])(recoveredValue11);
                        break tryExitrecoveredValue4;
                     } else {
                        java.awt.image.BufferedImage recoveredValue65 = this.spr_u2510__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
                        java.awt.image.BufferedImage recoveredValue66 = recoveredValue65;
                        recoveredValue75 = (java.awt.image.BufferedImage)(recoveredValue66);
recoveredValue76 = (int)(recoveredValue8);
recoveredValue77 = (double[])(recoveredValue11);
                        break tryExitrecoveredValue4;
                     }
                  }
               }
            }
         }
      } catch (java.io.IOException recoveredValue68) {
         javax.imageio.IIOException recoveredValue71 = new javax.imageio.IIOException((java.lang.String)((((java.io.IOException)(recoveredValue68)).getMessage())), (java.lang.Throwable)(recoveredValue68));
         throw recoveredValue71;
      }
      }
      java.awt.image.BufferedImage recoveredValue82 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue75)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue75)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue75)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
      return (java.awt.image.BufferedImage)(recoveredValue82);

      }
      java.awt.image.BufferedImage recoveredValue87 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(recoveredValue72)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(recoveredValue72)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(recoveredValue72)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
      return (java.awt.image.BufferedImage)(recoveredValue87);

   }

   private boolean spr_u2449__u00A9__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int arg1) throws javax.imageio.IIOException {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      boolean recoveredValue1 = ((java.awt.image.ColorModel)(recoveredValue0)).hasAlpha();
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         return ((1 & 1) != 0);
      }
      javax.imageio.metadata.IIOMetadata recoveredValue2 = ((com.spire.presentation.packages.sprkjea)(this)).getImageMetadata((int)(arg1));
      javax.imageio.metadata.IIOMetadata recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = ((java.lang.Object)(recoveredValue2) instanceof com.spire.presentation.packages.sprbgea);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = ((java.lang.Object)(recoveredValue3) instanceof com.sun.imageio.plugins.png.PNGMetadata);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            java.lang.String recoveredValue6 = ((javax.imageio.metadata.IIOMetadata)(recoveredValue3)).getNativeMetadataFormatName();
            org.w3c.dom.Node recoveredValue7 = ((javax.imageio.metadata.IIOMetadata)(recoveredValue3)).getAsTree((java.lang.String)(recoveredValue6));
            org.w3c.dom.Node recoveredValue8 = recoveredValue7;
            org.w3c.dom.Node recoveredValue9 = ((org.w3c.dom.Node)(recoveredValue7)).getFirstChild();
            org.w3c.dom.Node recoveredValue10 = recoveredValue9;
            org.w3c.dom.Node recoveredValue11 = (org.w3c.dom.Node)(recoveredValue10);
            org.w3c.dom.Node recoveredValue12 = (org.w3c.dom.Node)(recoveredValue9);
            looprecoveredValue13: while (true) {
               if (recoveredValue12 == null) {
                  return ((0 & 1) != 0);
               } else {
                  java.lang.String recoveredValue14 = ((org.w3c.dom.Node)(recoveredValue11)).getNodeName();
                  java.lang.String recoveredValue15 = "sBIT";
                  boolean recoveredValue16 = ((java.lang.String)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     org.w3c.dom.Node recoveredValue17 = ((org.w3c.dom.Node)(recoveredValue11)).getNextSibling();
                     org.w3c.dom.Node recoveredValue18 = recoveredValue17;
                     org.w3c.dom.Node recoveredValue19 = (org.w3c.dom.Node)(recoveredValue18);
                     org.w3c.dom.Node recoveredValue20 = (org.w3c.dom.Node)(recoveredValue17);
                     recoveredValue11 = recoveredValue19;
                     recoveredValue12 = recoveredValue20;
                     continue looprecoveredValue13;
                  } else {
                     boolean recoveredValue21 = ((org.w3c.dom.Node)(recoveredValue11)).hasChildNodes();
                     if ((recoveredValue21 ? 1 : 0) == 0) {
                        return ((0 & 1) != 0);
                     } else {
                        int recoveredValue22 = 0;
                        int recoveredValue23 = (int)(recoveredValue22);
                        int recoveredValue24 = (int)(0);
                        looprecoveredValue25: while (true) {
                           org.w3c.dom.NodeList recoveredValue26 = ((org.w3c.dom.Node)(recoveredValue11)).getChildNodes();
                           int recoveredValue27 = ((org.w3c.dom.NodeList)(recoveredValue26)).getLength();
                           if (recoveredValue24 >= recoveredValue27) {
                              return ((0 & 1) != 0);
                           } else {
                              org.w3c.dom.NodeList recoveredValue28 = ((org.w3c.dom.Node)(recoveredValue11)).getChildNodes();
                              org.w3c.dom.Node recoveredValue29 = ((org.w3c.dom.NodeList)(recoveredValue28)).item((int)(recoveredValue23));
                              org.w3c.dom.Node recoveredValue30 = recoveredValue29;
                              java.lang.String recoveredValue31 = ((org.w3c.dom.Node)(recoveredValue29)).getNodeName();
                              java.lang.String recoveredValue32 = "pgJq\\ubIfQw@";
                              java.lang.String recoveredValue33 = com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
                              boolean recoveredValue34 = ((java.lang.String)(recoveredValue31)).equals((java.lang.Object)(recoveredValue33));
                              if ((recoveredValue34 ? 1 : 0) == 0) {
                                 int recoveredValue35 = recoveredValue23 + (1);
                                 int recoveredValue36 = (int)(recoveredValue35);
                                 int recoveredValue37 = (int)(recoveredValue35);
                                 recoveredValue23 = recoveredValue36;
                                 recoveredValue24 = recoveredValue37;
                                 continue looprecoveredValue25;
                              } else {
                                 org.w3c.dom.NamedNodeMap recoveredValue38 = ((org.w3c.dom.Node)(recoveredValue30)).getAttributes();
                                 java.lang.String recoveredValue39 = "red";
                                 org.w3c.dom.Node recoveredValue40 = ((org.w3c.dom.NamedNodeMap)(recoveredValue38)).getNamedItem((java.lang.String)(recoveredValue39));
                                 java.lang.String recoveredValue41 = ((org.w3c.dom.Node)(recoveredValue40)).getNodeValue();
                                 java.lang.String recoveredValue42 = recoveredValue41;
                                 org.w3c.dom.NamedNodeMap recoveredValue43 = ((org.w3c.dom.Node)(recoveredValue30)).getAttributes();
                                 java.lang.String recoveredValue44 = "green";
                                 org.w3c.dom.Node recoveredValue45 = ((org.w3c.dom.NamedNodeMap)(recoveredValue43)).getNamedItem((java.lang.String)(recoveredValue44));
                                 java.lang.String recoveredValue46 = ((org.w3c.dom.Node)(recoveredValue45)).getNodeValue();
                                 java.lang.String recoveredValue47 = recoveredValue46;
                                 org.w3c.dom.NamedNodeMap recoveredValue48 = ((org.w3c.dom.Node)(recoveredValue30)).getAttributes();
                                 java.lang.String recoveredValue49 = "blue";
                                 org.w3c.dom.Node recoveredValue50 = ((org.w3c.dom.NamedNodeMap)(recoveredValue48)).getNamedItem((java.lang.String)(recoveredValue49));
                                 java.lang.String recoveredValue51 = ((org.w3c.dom.Node)(recoveredValue50)).getNodeValue();
                                 java.lang.String recoveredValue52 = recoveredValue51;
                                 java.lang.String recoveredValue53 = "0";
                                 boolean recoveredValue54 = ((java.lang.String)(recoveredValue42)).equals((java.lang.Object)(recoveredValue53));
                                 if ((recoveredValue54 ? 1 : 0) != 0) {
                                    int recoveredValue55 = recoveredValue23 + (1);
                                    int recoveredValue56 = (int)(recoveredValue55);
                                    int recoveredValue57 = (int)(recoveredValue55);
                                    recoveredValue23 = recoveredValue56;
                                    recoveredValue24 = recoveredValue57;
                                    continue looprecoveredValue25;
                                 } else {
                                    java.lang.String recoveredValue58 = "0";
                                    boolean recoveredValue59 = ((java.lang.String)(recoveredValue47)).equals((java.lang.Object)(recoveredValue58));
                                    if ((recoveredValue59 ? 1 : 0) != 0) {
                                       int recoveredValue60 = recoveredValue23 + (1);
                                       int recoveredValue61 = (int)(recoveredValue60);
                                       int recoveredValue62 = (int)(recoveredValue60);
                                       recoveredValue23 = recoveredValue61;
                                       recoveredValue24 = recoveredValue62;
                                       continue looprecoveredValue25;
                                    } else {
                                       java.lang.String recoveredValue63 = "0";
                                       boolean recoveredValue64 = ((java.lang.String)(recoveredValue52)).equals((java.lang.Object)(recoveredValue63));
                                       if (!((recoveredValue64 ? 1 : 0) != 0)) {
                                          return ((1 & 1) != 0);
                                       }
                                       int recoveredValue65 = recoveredValue23 + (1);
                                       int recoveredValue66 = (int)(recoveredValue65);
                                       int recoveredValue67 = (int)(recoveredValue65);
                                       recoveredValue23 = recoveredValue66;
                                       recoveredValue24 = recoveredValue67;
                                       continue looprecoveredValue25;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue68 = (com.sun.imageio.plugins.png.PNGMetadata)((java.lang.Object)(recoveredValue3));
            com.sun.imageio.plugins.png.PNGMetadata recoveredValue69 = recoveredValue68;
            boolean recoveredValue70 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue68)).sBIT_present;
            if ((recoveredValue70 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue71 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue69)).sBIT_redBits;
               if (recoveredValue71 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue72 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue69)).sBIT_greenBits;
                  if (recoveredValue72 == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue73 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue69)).sBIT_blueBits;
                     if (!(recoveredValue73 == 0)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprbgea recoveredValue74 = (com.spire.presentation.packages.sprbgea)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprbgea recoveredValue75 = recoveredValue74;
         com.spire.presentation.packages.spruiea recoveredValue76 = ((com.spire.presentation.packages.sprbgea)(recoveredValue74)).spr_u2155__u2120_();
         com.spire.presentation.packages.spruiea recoveredValue77 = recoveredValue76;
         if (recoveredValue76 == null) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue78 = ((com.spire.presentation.packages.spruiea)(recoveredValue77)).spr_u2031__u2013__uFEFF__u2014_();
            if (recoveredValue78 == 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue79 = ((com.spire.presentation.packages.spruiea)(recoveredValue77)).spr_u2556__u2013__uFEFF__u2014_();
               if (recoveredValue79 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue80 = ((com.spire.presentation.packages.spruiea)(recoveredValue77)).spr_u322B__u20E1__uFEFF__u2014__uFEFF__u2014_();
                  if (!(recoveredValue80 == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   private java.awt.image.BufferedImage spr_u2510__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      java.awt.image.ColorModel recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((java.lang.Object)(recoveredValue0) instanceof java.awt.image.IndexColorModel);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         java.awt.image.BufferedImage recoveredValue6 = new java.awt.image.BufferedImage((int)((((java.awt.image.BufferedImage)(arg0)).getWidth())), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight())), (int)(2));
         java.awt.image.BufferedImage recoveredValue7 = recoveredValue6;
         java.awt.image.ColorConvertOp recoveredValue9 = new java.awt.image.ColorConvertOp((java.awt.RenderingHints)(null));
         java.awt.image.ColorConvertOp recoveredValue10 = recoveredValue9;
         java.awt.image.BufferedImage recoveredValue11 = ((java.awt.image.ColorConvertOp)(recoveredValue9)).filter((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(recoveredValue7));
         return (java.awt.image.BufferedImage)(recoveredValue7);
      } else {
         java.awt.image.WritableRaster recoveredValue12 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
         java.awt.image.WritableRaster recoveredValue13 = recoveredValue12;
         java.awt.image.DataBuffer recoveredValue14 = ((java.awt.image.Raster)(recoveredValue12)).getDataBuffer();
         java.awt.image.DataBuffer recoveredValue15 = recoveredValue14;
         java.awt.image.IndexColorModel recoveredValue16 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue1));
         java.awt.image.IndexColorModel recoveredValue17 = recoveredValue16;
         java.lang.Object recoveredValue18 = null;
         java.lang.Object recoveredValue19 = null;
         int[] recoveredValue20 = com.spire.presentation.packages.spryoja.spr_u2540__u233A__uFEFF__u2014_((int)(2498570));
         int[] recoveredValue21 = recoveredValue20;
         java.awt.image.DirectColorModel recoveredValue27 = new java.awt.image.DirectColorModel((int)(32), (int)((recoveredValue21[0])), (int)((recoveredValue21[1])), (int)((recoveredValue21[2])), (int)((recoveredValue21[3])));
         java.awt.image.DirectColorModel recoveredValue28 = recoveredValue27;
         java.awt.image.SinglePixelPackedSampleModel recoveredValue32 = new java.awt.image.SinglePixelPackedSampleModel((int)(3), (int)((((java.awt.image.BufferedImage)(arg0)).getWidth())), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight())), (int[])(recoveredValue21));
         java.awt.image.SinglePixelPackedSampleModel recoveredValue33 = recoveredValue32;
         java.awt.image.BufferedImage recoveredValue37 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)(recoveredValue28), (java.awt.image.WritableRaster)((java.awt.image.Raster.createWritableRaster((java.awt.image.SampleModel)(recoveredValue33), (java.awt.Point)(null)))), (boolean)((com.spire.presentation.packages.sprkjea.spr_u2504__u00AC__uFEFF__u2014_((int)(2498570)))), (java.util.Hashtable)(null));
         java.awt.image.BufferedImage recoveredValue38 = recoveredValue37;
         int recoveredValue39 = 0;
         int recoveredValue40 = (int)(recoveredValue39);
         int recoveredValue41 = (int)(0);
         looprecoveredValue42: while (true) {
            int recoveredValue43 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
            if (recoveredValue41 >= recoveredValue43) {
               return (java.awt.image.BufferedImage)(recoveredValue38);
            } else {
               int recoveredValue44 = 0;
               int recoveredValue45 = (int)(recoveredValue44);
               int recoveredValue46 = (int)(0);
               looprecoveredValue47: while (true) {
                  int recoveredValue48 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
                  if (recoveredValue46 >= recoveredValue48) {
                     int recoveredValue49 = recoveredValue40 + (1);
                     int recoveredValue50 = (int)(recoveredValue49);
                     int recoveredValue51 = (int)(recoveredValue49);
                     recoveredValue40 = recoveredValue50;
                     recoveredValue41 = recoveredValue51;
                     continue looprecoveredValue42;
                  } else {
                     int recoveredValue52 = recoveredValue45 + (1);
                     int recoveredValue53 = ((java.awt.image.BufferedImage)(arg0)).getRGB((int)(recoveredValue40), (int)(recoveredValue45));
                     ((java.awt.image.BufferedImage)(recoveredValue38)).setRGB((int)(recoveredValue40), (int)(recoveredValue45), (int)(recoveredValue53));
                     int recoveredValue54 = (int)(recoveredValue52);
                     int recoveredValue55 = (int)(recoveredValue52);
                     recoveredValue45 = recoveredValue54;
                     recoveredValue46 = recoveredValue55;
                     continue looprecoveredValue47;
                  }
               }
            }
         }
      }
   }

   private void spr_u2526__u00A9__uFEFF__u2014_(javax.imageio.ImageReadParam arg0) throws javax.imageio.IIOException {
      this.spr_u21AE__u00AC__uFEFF__u2014_();
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue1 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue0)).IHDR_width;
      int recoveredValue2 = recoveredValue1;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue4 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).IHDR_height;
      int recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u224B_ = 1;
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_ = 1;
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A9_ = 0;
      ((com.spire.presentation.packages.sprkjea)(this)).spr_uFE3B_ = 6;
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u2339_ = null;
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_ = null;
      java.awt.Point recoveredValue7 = new java.awt.Point((int)(0), (int)(0));
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_ = recoveredValue7;
      joinrecoveredValue8: {
if (arg0 == null) {
         
         break joinrecoveredValue8;
      } else {
         int recoveredValue10 = ((javax.imageio.ImageReadParam)(arg0)).getSourceXSubsampling();
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u224B_ = recoveredValue10;
         int recoveredValue11 = ((javax.imageio.ImageReadParam)(arg0)).getSourceYSubsampling();
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_ = recoveredValue11;
         int recoveredValue12 = ((javax.imageio.ImageReadParam)(arg0)).getSourceMinProgressivePass();
         int recoveredValue13 = java.lang.Math.max((int)(recoveredValue12), (int)(0));
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A9_ = recoveredValue13;
         int recoveredValue14 = ((javax.imageio.ImageReadParam)(arg0)).getSourceMaxProgressivePass();
         int recoveredValue15 = java.lang.Math.min((int)(recoveredValue14), (int)(6));
         ((com.spire.presentation.packages.sprkjea)(this)).spr_uFE3B_ = recoveredValue15;
         int[] recoveredValue16 = ((javax.imageio.ImageReadParam)(arg0)).getSourceBands();
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u2339_ = recoveredValue16;
         int[] recoveredValue17 = ((javax.imageio.ImageReadParam)(arg0)).getDestinationBands();
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_ = recoveredValue17;
         java.awt.Point recoveredValue18 = ((javax.imageio.ImageReadParam)(arg0)).getDestinationOffset();
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_ = recoveredValue18;
         
         break joinrecoveredValue8;
      }
      }
      java.lang.Object recoveredValue20 = null;
      java.util.zip.Inflater recoveredValue21 = (java.util.zip.Inflater)((java.util.zip.Inflater)(recoveredValue20));
      java.util.zip.Inflater recoveredValue75;
      com.spire.presentation.packages.sprsgea recoveredValue76;
      java.io.BufferedInputStream recoveredValue77;
      java.awt.Rectangle recoveredValue78;
      int recoveredValue79;
      java.util.zip.Inflater recoveredValue80;
      com.spire.presentation.packages.sprsgea recoveredValue81;
      java.io.BufferedInputStream recoveredValue82;
      java.awt.Rectangle recoveredValue83;
      int recoveredValue84;
      java.util.zip.Inflater recoveredValue85;
      tryExitrecoveredValue22: {
tryExitrecoveredValue23: {
try {
         javax.imageio.stream.ImageInputStream recoveredValue24 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_;
         long recoveredValue25 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2019_;
         ((javax.imageio.stream.ImageInputStream)(recoveredValue24)).seek((long)(recoveredValue25));
         com.spire.presentation.packages.sprsgea recoveredValue28 = new com.spire.presentation.packages.sprsgea((javax.imageio.stream.ImageInputStream)((((com.spire.presentation.packages.sprkjea)(this)).spr_u222E_)));
         com.spire.presentation.packages.sprsgea recoveredValue29 = recoveredValue28;
         java.io.SequenceInputStream recoveredValue31 = new java.io.SequenceInputStream((java.util.Enumeration)(recoveredValue29));
         java.io.SequenceInputStream recoveredValue32 = recoveredValue31;
         java.util.zip.Inflater recoveredValue34 = new java.util.zip.Inflater();
         java.util.zip.Inflater recoveredValue35 = recoveredValue34;
         recoveredValue21 = (java.util.zip.Inflater)(recoveredValue35);
         java.util.zip.InflaterInputStream recoveredValue37 = new java.util.zip.InflaterInputStream((java.io.InputStream)(recoveredValue32), (java.util.zip.Inflater)(recoveredValue35));
         java.util.zip.InflaterInputStream recoveredValue38 = recoveredValue37;
         java.io.BufferedInputStream recoveredValue40 = new java.io.BufferedInputStream((java.io.InputStream)(recoveredValue38));
         java.io.BufferedInputStream recoveredValue41 = recoveredValue40;
         java.io.DataInputStream recoveredValue43 = new java.io.DataInputStream((java.io.InputStream)(recoveredValue41));
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u2327_ = recoveredValue43;
         java.util.Iterator recoveredValue44 = ((com.spire.presentation.packages.sprkjea)(this)).getImageTypes((int)(0));
         java.awt.image.BufferedImage recoveredValue45 = com.spire.presentation.packages.sprkjea.getDestination((javax.imageio.ImageReadParam)(arg0), (java.util.Iterator)(recoveredValue44), (int)(recoveredValue2), (int)(recoveredValue5));
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_ = recoveredValue45;
         java.awt.Rectangle recoveredValue47 = new java.awt.Rectangle((int)(0), (int)(0), (int)(0), (int)(0));
         java.awt.Rectangle recoveredValue48 = recoveredValue47;
         java.awt.Rectangle recoveredValue50 = new java.awt.Rectangle((int)(0), (int)(0), (int)(0), (int)(0));
         ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_ = recoveredValue50;
         java.awt.image.BufferedImage recoveredValue51 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
         java.awt.Rectangle recoveredValue52 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
         com.spire.presentation.packages.sprkjea.computeRegions((javax.imageio.ImageReadParam)(arg0), (int)(recoveredValue2), (int)(recoveredValue5), (java.awt.image.BufferedImage)(recoveredValue51), (java.awt.Rectangle)(recoveredValue52), (java.awt.Rectangle)(recoveredValue48));
         java.awt.Point recoveredValue53 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
         java.awt.Point recoveredValue54 = ((java.awt.Rectangle)(recoveredValue48)).getLocation();
         ((java.awt.Point)(recoveredValue53)).setLocation((java.awt.Point)(recoveredValue54));
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue55 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue56 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue55)).IHDR_colorType;
         int recoveredValue57 = recoveredValue56;
         int[] recoveredValue58 = com.spire.presentation.packages.sprkjea.spr_u224C_;
         int recoveredValue59 = recoveredValue58[recoveredValue57];
         java.awt.image.BufferedImage recoveredValue60 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
         java.awt.image.SampleModel recoveredValue61 = ((java.awt.image.BufferedImage)(recoveredValue60)).getSampleModel();
         int recoveredValue62 = ((java.awt.image.SampleModel)(recoveredValue61)).getNumBands();
         com.spire.presentation.packages.sprkjea.checkReadParamBandSettings((javax.imageio.ImageReadParam)(arg0), (int)(recoveredValue59), (int)(recoveredValue62));
         ((com.spire.presentation.packages.sprkjea)(this)).processImageStarted((int)(0));
         this.spr_u2023__u00A9__uFEFF__u2014_();
         boolean recoveredValue63 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
         if ((recoveredValue63 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprkjea)(this)).processImageComplete();
            recoveredValue75 = (java.util.zip.Inflater)(recoveredValue35);
recoveredValue76 = (com.spire.presentation.packages.sprsgea)(recoveredValue29);
recoveredValue77 = (java.io.BufferedInputStream)(recoveredValue41);
recoveredValue78 = (java.awt.Rectangle)(recoveredValue48);
recoveredValue79 = (int)(recoveredValue57);
            break tryExitrecoveredValue22;
         } else {
            ((com.spire.presentation.packages.sprkjea)(this)).processReadAborted();
            recoveredValue80 = (java.util.zip.Inflater)(recoveredValue35);
recoveredValue81 = (com.spire.presentation.packages.sprsgea)(recoveredValue29);
recoveredValue82 = (java.io.BufferedInputStream)(recoveredValue41);
recoveredValue83 = (java.awt.Rectangle)(recoveredValue48);
recoveredValue84 = (int)(recoveredValue57);
recoveredValue85 = (java.util.zip.Inflater)(recoveredValue35);
            break tryExitrecoveredValue23;
         }
      } catch (java.io.IOException recoveredValue66) {
         java.util.zip.Inflater recoveredValue67 = recoveredValue21;
         try {
            javax.imageio.IIOException recoveredValue71 = new javax.imageio.IIOException((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("FWqJq\u0005q@bAjKd\u0005SkD\u0005jHbBf\u0005gDwD"))))), (java.lang.Throwable)(recoveredValue66));
            throw recoveredValue71;
         } catch (java.lang.Throwable recoveredValue72) {
            if (recoveredValue67 == null) {
               throw recoveredValue72;
            } else {
               ((java.util.zip.Inflater)(recoveredValue67)).end();
               throw recoveredValue72;
            }
         }
      } catch (java.lang.Throwable recoveredValue73) {
         java.util.zip.Inflater recoveredValue74 = recoveredValue21;
         if (recoveredValue74 == null) {
            throw recoveredValue73;
         } else {
            ((java.util.zip.Inflater)(recoveredValue74)).end();
            throw recoveredValue73;
         }
      }
      }
      if (!(recoveredValue85 == null)) {
         ((java.util.zip.Inflater)(recoveredValue80)).end();
         return;
      }
      return;

      }
      if (!(recoveredValue75 == null)) {
         ((java.util.zip.Inflater)(recoveredValue75)).end();
         return;
      }
      return;

   }

   private void spr_u2023__u00A9__uFEFF__u2014_() throws java.io.IOException {
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue1 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue0)).IHDR_width;
      int recoveredValue2 = recoveredValue1;
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue3 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue4 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue3)).IHDR_height;
      int recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u233B_ = 0;
      int recoveredValue6 = (recoveredValue2 * recoveredValue5);
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u201D_ = recoveredValue6;
      ((com.spire.presentation.packages.sprkjea)(this)).clearAbortRequest();
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue7 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
      int recoveredValue8 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue7)).IHDR_interlaceMethod;
      if (!(recoveredValue8 != 0)) {
         this.spr_uFE3B__u00A9__uFEFF__u2014_((int)(0), (int)(0), (int)(0), (int)(1), (int)(1), (int)(recoveredValue2), (int)(recoveredValue5));
         return;
      }
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = ((com.spire.presentation.packages.sprkjea)(this)).spr_uFE3B_;
         if (recoveredValue11 > recoveredValue13) {
            return;
         } else {
            int[] recoveredValue14 = com.spire.presentation.packages.sprkjea.spr_u2030_;
            int recoveredValue15 = recoveredValue14[recoveredValue10];
            int recoveredValue16 = recoveredValue15;
            int[] recoveredValue17 = com.spire.presentation.packages.sprkjea.spr_u2326_;
            int recoveredValue18 = recoveredValue17[recoveredValue10];
            int recoveredValue19 = recoveredValue18;
            int[] recoveredValue20 = com.spire.presentation.packages.sprkjea.spr_u21A0_;
            int recoveredValue21 = recoveredValue20[recoveredValue10];
            int recoveredValue22 = recoveredValue21;
            int[] recoveredValue23 = com.spire.presentation.packages.sprkjea.spr_u2023_;
            int recoveredValue24 = recoveredValue23[recoveredValue10];
            int recoveredValue25 = recoveredValue24;
            int[] recoveredValue26 = com.spire.presentation.packages.sprkjea.spr_u21A0_;
            int recoveredValue27 = (recoveredValue10 + 1);
            int recoveredValue28 = recoveredValue26[recoveredValue27];
            int recoveredValue29 = (recoveredValue28 - 1);
            int recoveredValue30 = recoveredValue29;
            int[] recoveredValue31 = com.spire.presentation.packages.sprkjea.spr_u2023_;
            int recoveredValue32 = (recoveredValue10 + 1);
            int recoveredValue33 = recoveredValue31[recoveredValue32];
            int recoveredValue34 = (recoveredValue33 - 1);
            int recoveredValue35 = recoveredValue34;
            int recoveredValue36 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A9_;
            joinrecoveredValue37: {
      if (recoveredValue10 < recoveredValue36) {
               int recoveredValue38 = (recoveredValue2 + recoveredValue30);
               int recoveredValue39 = (recoveredValue38 / recoveredValue22);
               int recoveredValue40 = (recoveredValue5 + recoveredValue35);
               int recoveredValue41 = (recoveredValue40 / recoveredValue25);
               this.spr_u2523__u00AC__uFEFF__u2014_((int)(recoveredValue39), (int)(recoveredValue41));
               
               break joinrecoveredValue37;
            } else {
               int recoveredValue43 = (recoveredValue2 + recoveredValue30);
               int recoveredValue44 = (recoveredValue43 / recoveredValue22);
               int recoveredValue45 = (recoveredValue5 + recoveredValue35);
               int recoveredValue46 = (recoveredValue45 / recoveredValue25);
               this.spr_uFE3B__u00A9__uFEFF__u2014_((int)(recoveredValue10), (int)(recoveredValue16), (int)(recoveredValue19), (int)(recoveredValue22), (int)(recoveredValue25), (int)(recoveredValue44), (int)(recoveredValue46));
               
               break joinrecoveredValue37;
            }
            }
            boolean recoveredValue48 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
            if (!((recoveredValue48 ? 1 : 0) == 0)) {
               return;
            }
            int recoveredValue49 = recoveredValue10 + (1);
            int recoveredValue50 = (int)(recoveredValue49);
            int recoveredValue51 = (int)(recoveredValue49);
            recoveredValue10 = recoveredValue50;
            recoveredValue11 = recoveredValue51;
            continue looprecoveredValue12;
         }
      }
   }

   private static int spr_u253D__u2510_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 + arg1);
      int recoveredValue1 = (recoveredValue0 - arg2);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (recoveredValue1 - arg0);
      int recoveredValue4 = java.lang.Math.abs((int)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue2 - arg1);
      int recoveredValue7 = java.lang.Math.abs((int)(recoveredValue6));
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (recoveredValue2 - arg2);
      int recoveredValue10 = java.lang.Math.abs((int)(recoveredValue9));
      int recoveredValue11 = recoveredValue10;
      if (recoveredValue5 > recoveredValue8) {
         if (!(recoveredValue8 > recoveredValue11)) {
            return (int)(arg1);
         }
         return (int)(arg2);
      } else {
         if (!(recoveredValue5 > recoveredValue11)) {
            return (int)(arg0);
         }
         if (!(recoveredValue8 > recoveredValue11)) {
            return (int)(arg1);
         }
         return (int)(arg2);
      }
   }

   private void spr_uFE3B__u00A9__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws java.io.IOException {
      if (arg5 == 0) {
         return;
      } else {
         if (!(arg6 != 0)) {
            return;
         }
         java.awt.image.BufferedImage recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
         java.awt.image.WritableRaster recoveredValue1 = ((java.awt.image.BufferedImage)(recoveredValue0)).getWritableTile((int)(0), (int)(0));
         java.awt.image.WritableRaster recoveredValue2 = recoveredValue1;
         int recoveredValue3 = ((java.awt.image.WritableRaster)(recoveredValue1)).getMinX();
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = ((java.awt.image.WritableRaster)(recoveredValue2)).getWidth();
         int recoveredValue6 = (recoveredValue3 + recoveredValue5);
         int recoveredValue7 = (recoveredValue6 - 1);
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = ((java.awt.image.WritableRaster)(recoveredValue2)).getMinY();
         int recoveredValue10 = recoveredValue9;
         int recoveredValue11 = ((java.awt.image.WritableRaster)(recoveredValue2)).getHeight();
         int recoveredValue12 = (recoveredValue9 + recoveredValue11);
         int recoveredValue13 = (recoveredValue12 - 1);
         int recoveredValue14 = recoveredValue13;
         java.awt.Rectangle recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
         java.awt.Point recoveredValue16 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
         int recoveredValue17 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u224B_;
         int recoveredValue18 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
         int[] recoveredValue19 = com.spire.presentation.packages.sprffea.spr_u251F__u2013__uFEFF__u2014_((java.awt.Rectangle)(recoveredValue15), (java.awt.Point)(recoveredValue16), (int)(recoveredValue4), (int)(recoveredValue10), (int)(recoveredValue8), (int)(recoveredValue14), (int)(recoveredValue17), (int)(recoveredValue18), (int)(arg1), (int)(arg2), (int)(arg5), (int)(arg6), (int)(arg3), (int)(arg4));
         int recoveredValue20 = recoveredValue19[0];
         int recoveredValue21 = recoveredValue20;
         int recoveredValue22 = recoveredValue19[1];
         int recoveredValue23 = recoveredValue22;
         int recoveredValue24 = recoveredValue19[2];
         int recoveredValue25 = recoveredValue24;
         int recoveredValue26 = recoveredValue19[4];
         int recoveredValue27 = recoveredValue26;
         int recoveredValue28 = recoveredValue19[5];
         int recoveredValue29 = recoveredValue28;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue30 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue31 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue30)).IHDR_bitDepth;
         int recoveredValue32 = recoveredValue31;
         int[] recoveredValue33 = com.spire.presentation.packages.sprkjea.spr_u224C_;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue34 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue35 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue34)).IHDR_colorType;
         int recoveredValue36 = recoveredValue33[recoveredValue35];
         int recoveredValue37 = recoveredValue36;
         int recoveredValue41;
         joinrecoveredValue38: {
   if (recoveredValue32 != 16) {
            recoveredValue41 = (int)(1);
            break joinrecoveredValue38;
         } else {
            recoveredValue41 = (int)(2);
            break joinrecoveredValue38;
         }
         }
         int recoveredValue42 = recoveredValue41;
         int recoveredValue43 = (recoveredValue42 * recoveredValue37);
         int recoveredValue44 = recoveredValue43;
         int recoveredValue45 = (recoveredValue37 * arg5);
         int recoveredValue46 = (recoveredValue45 * recoveredValue32);
         int recoveredValue47 = (recoveredValue46 + 7);
         int recoveredValue48 = (recoveredValue47 / 8);
         int recoveredValue49 = recoveredValue48;
         int recoveredValue54;
         joinrecoveredValue50: {
   if (recoveredValue32 != 16) {
            recoveredValue54 = (int)(recoveredValue49);
            break joinrecoveredValue50;
         } else {
            int recoveredValue52 = (recoveredValue49 / 2);
            recoveredValue54 = (int)(recoveredValue52);
            break joinrecoveredValue50;
         }
         }
         int recoveredValue55 = recoveredValue54;
         if (recoveredValue25 != 0) {
            java.awt.Point recoveredValue56 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
            int recoveredValue57 = ((java.awt.Point)(recoveredValue56)).x;
            int recoveredValue58 = (recoveredValue21 - recoveredValue57);
            int recoveredValue59 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u224B_;
            int recoveredValue60 = (recoveredValue58 * recoveredValue59);
            java.awt.Rectangle recoveredValue61 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
            int recoveredValue62 = ((java.awt.Rectangle)(recoveredValue61)).x;
            int recoveredValue63 = (recoveredValue60 + recoveredValue62);
            int recoveredValue64 = recoveredValue63;
            int recoveredValue65 = (recoveredValue63 - arg1);
            int recoveredValue66 = (recoveredValue65 / arg3);
            int recoveredValue67 = recoveredValue66;
            int recoveredValue68 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u224B_;
            int recoveredValue69 = (recoveredValue27 * recoveredValue68);
            int recoveredValue70 = (recoveredValue69 / arg3);
            int recoveredValue71 = recoveredValue70;
            java.lang.Object recoveredValue72 = null;
            java.lang.Object recoveredValue73 = null;
            byte[] recoveredValue74 = new byte[recoveredValue49];
            byte[] recoveredValue75 = recoveredValue74;
            byte[] recoveredValue76 = new byte[recoveredValue49];
            byte[] recoveredValue77 = recoveredValue76;
            java.awt.image.WritableRaster recoveredValue78 = this.spr_u00AE__u00A9__uFEFF__u2014_((int)(arg5), (int)(1), (int)(recoveredValue37), (int)(recoveredValue55), (int)(recoveredValue32));
            java.awt.image.WritableRaster recoveredValue79 = recoveredValue78;
            int[] recoveredValue80 = (int[])((java.lang.Object)(null));
            int[] recoveredValue81 = ((java.awt.image.WritableRaster)(recoveredValue78)).getPixel((int)(0), (int)(0), (int[])(recoveredValue80));
            int[] recoveredValue82 = recoveredValue81;
            java.awt.image.DataBuffer recoveredValue83 = ((java.awt.image.WritableRaster)(recoveredValue79)).getDataBuffer();
            java.awt.image.DataBuffer recoveredValue84 = recoveredValue83;
            int recoveredValue85 = ((java.awt.image.DataBuffer)(recoveredValue83)).getDataType();
            byte[] recoveredValue95;
            short[] recoveredValue96;
            joinrecoveredValue86: {
      if (recoveredValue85 != 0) {
               java.awt.image.DataBufferUShort recoveredValue87 = (java.awt.image.DataBufferUShort)((java.lang.Object)(recoveredValue84));
               short[] recoveredValue88 = ((java.awt.image.DataBufferUShort)(recoveredValue87)).getData();
               short[] recoveredValue89 = recoveredValue88;
               recoveredValue95 = (byte[])((byte[])(recoveredValue72));
      recoveredValue96 = (short[])(recoveredValue89);
               break joinrecoveredValue86;
            } else {
               java.awt.image.DataBufferByte recoveredValue91 = (java.awt.image.DataBufferByte)((java.lang.Object)(recoveredValue84));
               byte[] recoveredValue92 = ((java.awt.image.DataBufferByte)(recoveredValue91)).getData();
               byte[] recoveredValue93 = recoveredValue92;
               recoveredValue95 = (byte[])(recoveredValue93);
      recoveredValue96 = (short[])((short[])(recoveredValue73));
               break joinrecoveredValue86;
            }
            }
            java.awt.image.BufferedImage recoveredValue97 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
            int recoveredValue98 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A9_;
            int recoveredValue99 = ((com.spire.presentation.packages.sprkjea)(this)).spr_uFE3B_;
            int[] recoveredValue100 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprkjea)(this)).processPassStarted((java.awt.image.BufferedImage)(recoveredValue97), (int)(arg0), (int)(recoveredValue98), (int)(recoveredValue99), (int)(recoveredValue21), (int)(recoveredValue23), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue100));
            int[] recoveredValue101 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2339_;
            java.awt.image.WritableRaster recoveredValue109;
            joinrecoveredValue102: {
      if (recoveredValue101 == null) {
               recoveredValue109 = (java.awt.image.WritableRaster)(recoveredValue79);
               break joinrecoveredValue102;
            } else {
               int recoveredValue104 = ((java.awt.image.WritableRaster)(recoveredValue79)).getWidth();
               int[] recoveredValue105 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2339_;
               java.awt.image.WritableRaster recoveredValue106 = ((java.awt.image.WritableRaster)(recoveredValue79)).createWritableChild((int)(0), (int)(0), (int)(recoveredValue104), (int)(1), (int)(0), (int)(0), (int[])(recoveredValue105));
               java.awt.image.WritableRaster recoveredValue107 = recoveredValue106;
               recoveredValue109 = (java.awt.image.WritableRaster)(recoveredValue107);
               break joinrecoveredValue102;
            }
            }
            int[] recoveredValue110 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
            java.awt.image.WritableRaster recoveredValue119;
            joinrecoveredValue111: {
      if (recoveredValue110 == null) {
               recoveredValue119 = (java.awt.image.WritableRaster)(recoveredValue2);
               break joinrecoveredValue111;
            } else {
               int recoveredValue113 = ((java.awt.image.WritableRaster)(recoveredValue2)).getWidth();
               int recoveredValue114 = ((java.awt.image.WritableRaster)(recoveredValue2)).getHeight();
               int[] recoveredValue115 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
               java.awt.image.WritableRaster recoveredValue116 = ((java.awt.image.WritableRaster)(recoveredValue2)).createWritableChild((int)(0), (int)(0), (int)(recoveredValue113), (int)(recoveredValue114), (int)(0), (int)(0), (int[])(recoveredValue115));
               java.awt.image.WritableRaster recoveredValue117 = recoveredValue116;
               recoveredValue119 = (java.awt.image.WritableRaster)(recoveredValue117);
               break joinrecoveredValue111;
            }
            }
            int recoveredValue120 = 0;
            java.awt.image.SampleModel recoveredValue121 = ((java.awt.image.WritableRaster)(recoveredValue119)).getSampleModel();
            int[] recoveredValue122 = ((java.awt.image.SampleModel)(recoveredValue121)).getSampleSize();
            int[] recoveredValue123 = recoveredValue122;
            int recoveredValue124 = recoveredValue122.length;
            int recoveredValue125 = recoveredValue124;
            int recoveredValue126 = 0;
            int recoveredValue128 = (int)(recoveredValue120);
            int recoveredValue129 = (int)(recoveredValue126);
            int recoveredValue130 = (int)(0);
            int recoveredValue140;
            int recoveredValue141;
            loopExitrecoveredValue127: {
      looprecoveredValue131: while (true) {
               if (recoveredValue130 >= recoveredValue125) {
                  recoveredValue140 = (int)(recoveredValue128);
      recoveredValue141 = (int)(recoveredValue129);
                  break loopExitrecoveredValue127;
               } else {
                  int recoveredValue133 = recoveredValue123[recoveredValue129];
                  if (recoveredValue133 == recoveredValue32) {
                     int recoveredValue134 = recoveredValue129 + (1);
                     int recoveredValue135 = (int)(recoveredValue128);
                     int recoveredValue136 = (int)(recoveredValue134);
                     int recoveredValue137 = (int)(recoveredValue134);
                     recoveredValue128 = recoveredValue135;
                     recoveredValue129 = recoveredValue136;
                     recoveredValue130 = recoveredValue137;
                     continue looprecoveredValue131;
                  } else {
                     int recoveredValue138 = 1;
                     recoveredValue140 = (int)(recoveredValue138);
      recoveredValue141 = (int)(recoveredValue129);
                     break loopExitrecoveredValue127;
                  }
               }
            }
            }
            int[][] recoveredValue142 = (int[][])((java.lang.Object)(null));
            int[][] recoveredValue143 = recoveredValue142;
            if (recoveredValue140 == 0) {
               int recoveredValue151;
               joinrecoveredValue144: {
         if (recoveredValue71 != 1) {
                  recoveredValue151 = (int)(0);
                  break joinrecoveredValue144;
               } else {
                  if (recoveredValue27 != 1) {
                     recoveredValue151 = (int)(0);
                     break joinrecoveredValue144;
                  } else {
                     if (recoveredValue140 != 0) {
                        recoveredValue151 = (int)(0);
                        break joinrecoveredValue144;
                     } else {
                        boolean recoveredValue148 = ((java.lang.Object)(recoveredValue119) instanceof sun.awt.image.ByteInterleavedRaster);
                        if ((recoveredValue148 ? 1 : 0) == 0) {
                           recoveredValue151 = (int)(0);
                           break joinrecoveredValue144;
                        } else {
                           recoveredValue151 = (int)(1);
                           break joinrecoveredValue144;
                        }
                     }
                  }
               }
               }
               int recoveredValue152 = recoveredValue151;
               java.awt.image.WritableRaster recoveredValue158;
               joinrecoveredValue153: {
         if (recoveredValue152 == 0) {
                  recoveredValue158 = (java.awt.image.WritableRaster)(recoveredValue109);
                  break joinrecoveredValue153;
               } else {
                  java.awt.image.WritableRaster recoveredValue155 = ((java.awt.image.WritableRaster)(recoveredValue109)).createWritableChild((int)(recoveredValue67), (int)(0), (int)(recoveredValue25), (int)(1), (int)(0), (int)(0), (int[])(null));
                  java.awt.image.WritableRaster recoveredValue156 = recoveredValue155;
                  recoveredValue158 = (java.awt.image.WritableRaster)(recoveredValue156);
                  break joinrecoveredValue153;
               }
               }
               int recoveredValue159 = 0;
               byte[] recoveredValue160 = (byte[])(recoveredValue75);
               byte[] recoveredValue161 = (byte[])(recoveredValue77);
               int recoveredValue162 = (int)(recoveredValue159);
               int recoveredValue163 = (int)(0);
               looprecoveredValue164: while (true) {
                  if (recoveredValue163 >= arg6) {
                     java.awt.image.BufferedImage recoveredValue165 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                     ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue165));
                     return;
                  } else {
                     this.spr_u2507__u00A9__uFEFF__u2014_((int)(arg5));
                     java.io.DataInputStream recoveredValue166 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2327_;
                     int recoveredValue167 = ((java.io.DataInputStream)(recoveredValue166)).read();
                     int recoveredValue168 = recoveredValue167;
                     byte[] recoveredValue175;
                     byte[] recoveredValue176;
                     tryExitrecoveredValue169: {
               try {
                        byte[] recoveredValue170 = recoveredValue160;
                        byte[] recoveredValue171 = recoveredValue161;
                        java.io.DataInputStream recoveredValue172 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2327_;
                        ((java.io.DataInputStream)(recoveredValue172)).readFully((byte[])(recoveredValue171), (int)(0), (int)(recoveredValue49));
                        recoveredValue175 = (byte[])(recoveredValue171);
               recoveredValue176 = (byte[])(recoveredValue170);
                        break tryExitrecoveredValue169;
                     } catch (java.util.zip.ZipException recoveredValue174) {
                        throw recoveredValue174;
                     }
                     }
                     switch ((int)(recoveredValue168)) {
                        case 0: {
                        if (recoveredValue32 >= 16) {
                           int recoveredValue177 = 0;
                           int recoveredValue178 = 0;
                           int recoveredValue179 = (int)(recoveredValue177);
                           int recoveredValue180 = (int)(recoveredValue178);
                           int recoveredValue181 = (int)(0);
                           looprecoveredValue182: while (true) {
                              if (recoveredValue181 >= recoveredValue55) {
                                 int recoveredValue183 = (recoveredValue162 * arg4);
                                 int recoveredValue184 = (recoveredValue183 + arg2);
                                 int recoveredValue185 = recoveredValue184;
                                 java.awt.Rectangle recoveredValue186 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue187 = ((java.awt.Rectangle)(recoveredValue186)).y;
                                 if (recoveredValue184 < recoveredValue187) {
                                    int recoveredValue188 = recoveredValue162 + (1);
                                    byte[] recoveredValue189 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue190 = (byte[])(recoveredValue176);
                                    int recoveredValue191 = (int)(recoveredValue188);
                                    int recoveredValue192 = (int)(recoveredValue188);
                                    recoveredValue160 = recoveredValue189;
                                    recoveredValue161 = recoveredValue190;
                                    recoveredValue162 = recoveredValue191;
                                    recoveredValue163 = recoveredValue192;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Rectangle recoveredValue193 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue194 = ((java.awt.Rectangle)(recoveredValue193)).y;
                                    java.awt.Rectangle recoveredValue195 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue196 = ((java.awt.Rectangle)(recoveredValue195)).height;
                                    int recoveredValue197 = (recoveredValue194 + recoveredValue196);
                                    if (recoveredValue185 >= recoveredValue197) {
                                       int recoveredValue198 = recoveredValue162 + (1);
                                       byte[] recoveredValue199 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue200 = (byte[])(recoveredValue176);
                                       int recoveredValue201 = (int)(recoveredValue198);
                                       int recoveredValue202 = (int)(recoveredValue198);
                                       recoveredValue160 = recoveredValue199;
                                       recoveredValue161 = recoveredValue200;
                                       recoveredValue162 = recoveredValue201;
                                       recoveredValue163 = recoveredValue202;
                                       continue looprecoveredValue164;
                                    } else {
                                       java.awt.Rectangle recoveredValue203 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue204 = ((java.awt.Rectangle)(recoveredValue203)).y;
                                       int recoveredValue205 = (recoveredValue185 - recoveredValue204);
                                       int recoveredValue206 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue207 = (recoveredValue205 % recoveredValue206);
                                       if (recoveredValue207 != 0) {
                                          int recoveredValue208 = recoveredValue162 + (1);
                                          byte[] recoveredValue209 = (byte[])(recoveredValue175);
                                          byte[] recoveredValue210 = (byte[])(recoveredValue176);
                                          int recoveredValue211 = (int)(recoveredValue208);
                                          int recoveredValue212 = (int)(recoveredValue208);
                                          recoveredValue160 = recoveredValue209;
                                          recoveredValue161 = recoveredValue210;
                                          recoveredValue162 = recoveredValue211;
                                          recoveredValue163 = recoveredValue212;
                                          continue looprecoveredValue164;
                                       } else {
                                          java.awt.Point recoveredValue213 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue214 = ((java.awt.Point)(recoveredValue213)).y;
                                          java.awt.Rectangle recoveredValue215 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue216 = ((java.awt.Rectangle)(recoveredValue215)).y;
                                          int recoveredValue217 = (recoveredValue185 - recoveredValue216);
                                          int recoveredValue218 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue219 = (recoveredValue217 / recoveredValue218);
                                          int recoveredValue220 = (recoveredValue214 + recoveredValue219);
                                          int recoveredValue221 = recoveredValue220;
                                          if (recoveredValue220 >= recoveredValue10) {
                                             if (recoveredValue221 <= recoveredValue14) {
                                                if (recoveredValue152 == 0) {
                                                   int recoveredValue222 = recoveredValue67;
                                                   int recoveredValue223 = recoveredValue21;
                                                   int recoveredValue225 = (int)(recoveredValue222);
                                                   int recoveredValue226 = (int)(recoveredValue223);
                                                   int recoveredValue227 = (int)(recoveredValue21);
                                                   int recoveredValue256;
                                                   int recoveredValue257;
                                                   loopExitrecoveredValue224: {
                                             looprecoveredValue228: while (true) {
                                                      int recoveredValue229 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue227 >= recoveredValue229) {
                                                         recoveredValue256 = (int)(recoveredValue225);
                                             recoveredValue257 = (int)(recoveredValue226);
                                                         break loopExitrecoveredValue224;
                                                      } else {
                                                         int[] recoveredValue231 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue225), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue226), (int)(recoveredValue221), (int[])(recoveredValue82));
                                                            int recoveredValue232 = (recoveredValue225 + recoveredValue71);
                                                            int recoveredValue233 = recoveredValue232;
                                                            int recoveredValue234 = (recoveredValue226 + recoveredValue27);
                                                            int recoveredValue235 = recoveredValue234;
                                                            int recoveredValue236 = (int)(recoveredValue233);
                                                            int recoveredValue237 = (int)(recoveredValue235);
                                                            int recoveredValue238 = (int)(recoveredValue234);
                                                            recoveredValue225 = recoveredValue236;
                                                            recoveredValue226 = recoveredValue237;
                                                            recoveredValue227 = recoveredValue238;
                                                            continue looprecoveredValue228;
                                                         } else {
                                                            int recoveredValue239 = 0;
                                                            int recoveredValue240 = (int)(recoveredValue239);
                                                            int recoveredValue241 = (int)(0);
                                                            looprecoveredValue242: while (true) {
                                                               if (recoveredValue241 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue226), (int)(recoveredValue221), (int[])(recoveredValue82));
                                                                  int recoveredValue243 = (recoveredValue225 + recoveredValue71);
                                                                  int recoveredValue244 = recoveredValue243;
                                                                  int recoveredValue245 = (recoveredValue226 + recoveredValue27);
                                                                  int recoveredValue246 = recoveredValue245;
                                                                  int recoveredValue247 = (int)(recoveredValue244);
                                                                  int recoveredValue248 = (int)(recoveredValue246);
                                                                  int recoveredValue249 = (int)(recoveredValue245);
                                                                  recoveredValue225 = recoveredValue247;
                                                                  recoveredValue226 = recoveredValue248;
                                                                  recoveredValue227 = recoveredValue249;
                                                                  continue looprecoveredValue228;
                                                               } else {
                                                                  int[] recoveredValue250 = recoveredValue143[recoveredValue240];
                                                                  int recoveredValue251 = recoveredValue82[recoveredValue240];
                                                                  int recoveredValue252 = recoveredValue250[recoveredValue251];
                                                                  int recoveredValue253 = recoveredValue240 + (1);
                                                                  recoveredValue82[recoveredValue240] = recoveredValue252;
                                                                  int recoveredValue254 = (int)(recoveredValue253);
                                                                  int recoveredValue255 = (int)(recoveredValue253);
                                                                  recoveredValue240 = recoveredValue254;
                                                                  recoveredValue241 = recoveredValue255;
                                                                  continue looprecoveredValue242;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue258 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue259 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue258), (int)(recoveredValue21), (int)(recoveredValue221), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue259));
                                                   boolean recoveredValue260 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue260 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue261 = recoveredValue162 + (1);
                                                   byte[] recoveredValue262 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue263 = (byte[])(recoveredValue176);
                                                   int recoveredValue264 = (int)(recoveredValue261);
                                                   int recoveredValue265 = (int)(recoveredValue261);
                                                   recoveredValue160 = recoveredValue262;
                                                   recoveredValue161 = recoveredValue263;
                                                   recoveredValue162 = recoveredValue264;
                                                   recoveredValue163 = recoveredValue265;
                                                   continue looprecoveredValue164;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue221), (java.awt.image.Raster)(recoveredValue158));
                                                   java.awt.image.BufferedImage recoveredValue266 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue267 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue266), (int)(recoveredValue21), (int)(recoveredValue221), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue267));
                                                   boolean recoveredValue268 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue268 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue269 = recoveredValue162 + (1);
                                                   byte[] recoveredValue270 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue271 = (byte[])(recoveredValue176);
                                                   int recoveredValue272 = (int)(recoveredValue269);
                                                   int recoveredValue273 = (int)(recoveredValue269);
                                                   recoveredValue160 = recoveredValue270;
                                                   recoveredValue161 = recoveredValue271;
                                                   recoveredValue162 = recoveredValue272;
                                                   recoveredValue163 = recoveredValue273;
                                                   continue looprecoveredValue164;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue274 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue274));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue275 = recoveredValue162 + (1);
                                             byte[] recoveredValue276 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue277 = (byte[])(recoveredValue176);
                                             int recoveredValue278 = (int)(recoveredValue275);
                                             int recoveredValue279 = (int)(recoveredValue275);
                                             recoveredValue160 = recoveredValue276;
                                             recoveredValue161 = recoveredValue277;
                                             recoveredValue162 = recoveredValue278;
                                             recoveredValue163 = recoveredValue279;
                                             continue looprecoveredValue164;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue280 = recoveredValue175[recoveredValue179];
                                 int recoveredValue281 = (recoveredValue280 << 8);
                                 int recoveredValue282 = (recoveredValue179 + 1);
                                 byte recoveredValue283 = recoveredValue175[recoveredValue282];
                                 int recoveredValue284 = (recoveredValue283 & 255);
                                 int recoveredValue285 = (recoveredValue281 | recoveredValue284);
                                 short recoveredValue286 = (short)(recoveredValue285);
                                 int recoveredValue287 = recoveredValue179 + (2);
                                 recoveredValue96[recoveredValue180] = recoveredValue286;
                                 int recoveredValue288 = recoveredValue180 + (1);
                                 int recoveredValue289 = (int)(recoveredValue287);
                                 int recoveredValue290 = (int)(recoveredValue288);
                                 int recoveredValue291 = (int)(recoveredValue288);
                                 recoveredValue179 = recoveredValue289;
                                 recoveredValue180 = recoveredValue290;
                                 recoveredValue181 = recoveredValue291;
                                 continue looprecoveredValue182;
                              }
                           }
                        } else {
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue175), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                           int recoveredValue292 = (recoveredValue162 * arg4);
                           int recoveredValue293 = (recoveredValue292 + arg2);
                           int recoveredValue294 = recoveredValue293;
                           java.awt.Rectangle recoveredValue295 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                           int recoveredValue296 = ((java.awt.Rectangle)(recoveredValue295)).y;
                           if (recoveredValue293 < recoveredValue296) {
                              int recoveredValue297 = recoveredValue162 + (1);
                              byte[] recoveredValue298 = (byte[])(recoveredValue175);
                              byte[] recoveredValue299 = (byte[])(recoveredValue176);
                              int recoveredValue300 = (int)(recoveredValue297);
                              int recoveredValue301 = (int)(recoveredValue297);
                              recoveredValue160 = recoveredValue298;
                              recoveredValue161 = recoveredValue299;
                              recoveredValue162 = recoveredValue300;
                              recoveredValue163 = recoveredValue301;
                              continue looprecoveredValue164;
                           } else {
                              java.awt.Rectangle recoveredValue302 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue303 = ((java.awt.Rectangle)(recoveredValue302)).y;
                              java.awt.Rectangle recoveredValue304 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue305 = ((java.awt.Rectangle)(recoveredValue304)).height;
                              int recoveredValue306 = (recoveredValue303 + recoveredValue305);
                              if (recoveredValue294 >= recoveredValue306) {
                                 int recoveredValue307 = recoveredValue162 + (1);
                                 byte[] recoveredValue308 = (byte[])(recoveredValue175);
                                 byte[] recoveredValue309 = (byte[])(recoveredValue176);
                                 int recoveredValue310 = (int)(recoveredValue307);
                                 int recoveredValue311 = (int)(recoveredValue307);
                                 recoveredValue160 = recoveredValue308;
                                 recoveredValue161 = recoveredValue309;
                                 recoveredValue162 = recoveredValue310;
                                 recoveredValue163 = recoveredValue311;
                                 continue looprecoveredValue164;
                              } else {
                                 java.awt.Rectangle recoveredValue312 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue313 = ((java.awt.Rectangle)(recoveredValue312)).y;
                                 int recoveredValue314 = (recoveredValue294 - recoveredValue313);
                                 int recoveredValue315 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                 int recoveredValue316 = (recoveredValue314 % recoveredValue315);
                                 if (recoveredValue316 != 0) {
                                    int recoveredValue317 = recoveredValue162 + (1);
                                    byte[] recoveredValue318 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue319 = (byte[])(recoveredValue176);
                                    int recoveredValue320 = (int)(recoveredValue317);
                                    int recoveredValue321 = (int)(recoveredValue317);
                                    recoveredValue160 = recoveredValue318;
                                    recoveredValue161 = recoveredValue319;
                                    recoveredValue162 = recoveredValue320;
                                    recoveredValue163 = recoveredValue321;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Point recoveredValue322 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                    int recoveredValue323 = ((java.awt.Point)(recoveredValue322)).y;
                                    java.awt.Rectangle recoveredValue324 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue325 = ((java.awt.Rectangle)(recoveredValue324)).y;
                                    int recoveredValue326 = (recoveredValue294 - recoveredValue325);
                                    int recoveredValue327 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                    int recoveredValue328 = (recoveredValue326 / recoveredValue327);
                                    int recoveredValue329 = (recoveredValue323 + recoveredValue328);
                                    int recoveredValue330 = recoveredValue329;
                                    if (recoveredValue329 >= recoveredValue10) {
                                       if (recoveredValue330 <= recoveredValue14) {
                                          if (recoveredValue152 == 0) {
                                             int recoveredValue331 = recoveredValue67;
                                             int recoveredValue332 = recoveredValue21;
                                             int recoveredValue334 = (int)(recoveredValue331);
                                             int recoveredValue335 = (int)(recoveredValue332);
                                             int recoveredValue336 = (int)(recoveredValue21);
                                             int recoveredValue365;
                                             int recoveredValue366;
                                             loopExitrecoveredValue333: {
                                       looprecoveredValue337: while (true) {
                                                int recoveredValue338 = (recoveredValue21 + recoveredValue25);
                                                if (recoveredValue336 >= recoveredValue338) {
                                                   recoveredValue365 = (int)(recoveredValue334);
                                       recoveredValue366 = (int)(recoveredValue335);
                                                   break loopExitrecoveredValue333;
                                                } else {
                                                   int[] recoveredValue340 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue334), (int)(0), (int[])(recoveredValue82));
                                                   if (recoveredValue140 == 0) {
                                                      ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue335), (int)(recoveredValue330), (int[])(recoveredValue82));
                                                      int recoveredValue341 = (recoveredValue334 + recoveredValue71);
                                                      int recoveredValue342 = recoveredValue341;
                                                      int recoveredValue343 = (recoveredValue335 + recoveredValue27);
                                                      int recoveredValue344 = recoveredValue343;
                                                      int recoveredValue345 = (int)(recoveredValue342);
                                                      int recoveredValue346 = (int)(recoveredValue344);
                                                      int recoveredValue347 = (int)(recoveredValue343);
                                                      recoveredValue334 = recoveredValue345;
                                                      recoveredValue335 = recoveredValue346;
                                                      recoveredValue336 = recoveredValue347;
                                                      continue looprecoveredValue337;
                                                   } else {
                                                      int recoveredValue348 = 0;
                                                      int recoveredValue349 = (int)(recoveredValue348);
                                                      int recoveredValue350 = (int)(0);
                                                      looprecoveredValue351: while (true) {
                                                         if (recoveredValue350 >= recoveredValue125) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue335), (int)(recoveredValue330), (int[])(recoveredValue82));
                                                            int recoveredValue352 = (recoveredValue334 + recoveredValue71);
                                                            int recoveredValue353 = recoveredValue352;
                                                            int recoveredValue354 = (recoveredValue335 + recoveredValue27);
                                                            int recoveredValue355 = recoveredValue354;
                                                            int recoveredValue356 = (int)(recoveredValue353);
                                                            int recoveredValue357 = (int)(recoveredValue355);
                                                            int recoveredValue358 = (int)(recoveredValue354);
                                                            recoveredValue334 = recoveredValue356;
                                                            recoveredValue335 = recoveredValue357;
                                                            recoveredValue336 = recoveredValue358;
                                                            continue looprecoveredValue337;
                                                         } else {
                                                            int[] recoveredValue359 = recoveredValue143[recoveredValue349];
                                                            int recoveredValue360 = recoveredValue82[recoveredValue349];
                                                            int recoveredValue361 = recoveredValue359[recoveredValue360];
                                                            int recoveredValue362 = recoveredValue349 + (1);
                                                            recoveredValue82[recoveredValue349] = recoveredValue361;
                                                            int recoveredValue363 = (int)(recoveredValue362);
                                                            int recoveredValue364 = (int)(recoveredValue362);
                                                            recoveredValue349 = recoveredValue363;
                                                            recoveredValue350 = recoveredValue364;
                                                            continue looprecoveredValue351;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             java.awt.image.BufferedImage recoveredValue367 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue368 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue367), (int)(recoveredValue21), (int)(recoveredValue330), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue368));
                                             boolean recoveredValue369 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue369 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue370 = recoveredValue162 + (1);
                                             byte[] recoveredValue371 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue372 = (byte[])(recoveredValue176);
                                             int recoveredValue373 = (int)(recoveredValue370);
                                             int recoveredValue374 = (int)(recoveredValue370);
                                             recoveredValue160 = recoveredValue371;
                                             recoveredValue161 = recoveredValue372;
                                             recoveredValue162 = recoveredValue373;
                                             recoveredValue163 = recoveredValue374;
                                             continue looprecoveredValue164;
                                          } else {
                                             ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue330), (java.awt.image.Raster)(recoveredValue158));
                                             java.awt.image.BufferedImage recoveredValue375 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue376 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue375), (int)(recoveredValue21), (int)(recoveredValue330), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue376));
                                             boolean recoveredValue377 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue377 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue378 = recoveredValue162 + (1);
                                             byte[] recoveredValue379 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue380 = (byte[])(recoveredValue176);
                                             int recoveredValue381 = (int)(recoveredValue378);
                                             int recoveredValue382 = (int)(recoveredValue378);
                                             recoveredValue160 = recoveredValue379;
                                             recoveredValue161 = recoveredValue380;
                                             recoveredValue162 = recoveredValue381;
                                             recoveredValue163 = recoveredValue382;
                                             continue looprecoveredValue164;
                                          }
                                       } else {
                                          java.awt.image.BufferedImage recoveredValue383 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                          ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue383));
                                          return;
                                       }
                                    } else {
                                       int recoveredValue384 = recoveredValue162 + (1);
                                       byte[] recoveredValue385 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue386 = (byte[])(recoveredValue176);
                                       int recoveredValue387 = (int)(recoveredValue384);
                                       int recoveredValue388 = (int)(recoveredValue384);
                                       recoveredValue160 = recoveredValue385;
                                       recoveredValue161 = recoveredValue386;
                                       recoveredValue162 = recoveredValue387;
                                       recoveredValue163 = recoveredValue388;
                                       continue looprecoveredValue164;
                                    }
                                 }
                              }
                           }
                        }
                        }
                        case 1: {
                        byte[] recoveredValue389 = (byte[])(recoveredValue175);
                        looprecoveredValue390: while (true) {
                           if (0 != 0) {
                              byte[] recoveredValue391 = (byte[])(recoveredValue389);
                              recoveredValue389 = recoveredValue391;
                              continue looprecoveredValue390;
                           } else {
                              com.spire.presentation.packages.sprkjea.spr_u2046__u00AC__uFEFF__u2014_((byte[])(recoveredValue389), (int)(0), (int)(recoveredValue49), (int)(recoveredValue44));
                              if (recoveredValue32 >= 16) {
                                 int recoveredValue392 = 0;
                                 int recoveredValue393 = 0;
                                 int recoveredValue394 = (int)(recoveredValue392);
                                 int recoveredValue395 = (int)(recoveredValue393);
                                 int recoveredValue396 = (int)(0);
                                 looprecoveredValue397: while (true) {
                                    if (recoveredValue396 >= recoveredValue55) {
                                       int recoveredValue398 = (recoveredValue162 * arg4);
                                       int recoveredValue399 = (recoveredValue398 + arg2);
                                       int recoveredValue400 = recoveredValue399;
                                       java.awt.Rectangle recoveredValue401 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue402 = ((java.awt.Rectangle)(recoveredValue401)).y;
                                       if (recoveredValue399 < recoveredValue402) {
                                          int recoveredValue403 = recoveredValue162 + (1);
                                          byte[] recoveredValue404 = (byte[])(recoveredValue175);
                                          byte[] recoveredValue405 = (byte[])(recoveredValue176);
                                          int recoveredValue406 = (int)(recoveredValue403);
                                          int recoveredValue407 = (int)(recoveredValue403);
                                          recoveredValue160 = recoveredValue404;
                                          recoveredValue161 = recoveredValue405;
                                          recoveredValue162 = recoveredValue406;
                                          recoveredValue163 = recoveredValue407;
                                          continue looprecoveredValue164;
                                       } else {
                                          java.awt.Rectangle recoveredValue408 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue409 = ((java.awt.Rectangle)(recoveredValue408)).y;
                                          java.awt.Rectangle recoveredValue410 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue411 = ((java.awt.Rectangle)(recoveredValue410)).height;
                                          int recoveredValue412 = (recoveredValue409 + recoveredValue411);
                                          if (recoveredValue400 >= recoveredValue412) {
                                             int recoveredValue413 = recoveredValue162 + (1);
                                             byte[] recoveredValue414 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue415 = (byte[])(recoveredValue176);
                                             int recoveredValue416 = (int)(recoveredValue413);
                                             int recoveredValue417 = (int)(recoveredValue413);
                                             recoveredValue160 = recoveredValue414;
                                             recoveredValue161 = recoveredValue415;
                                             recoveredValue162 = recoveredValue416;
                                             recoveredValue163 = recoveredValue417;
                                             continue looprecoveredValue164;
                                          } else {
                                             java.awt.Rectangle recoveredValue418 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                             int recoveredValue419 = ((java.awt.Rectangle)(recoveredValue418)).y;
                                             int recoveredValue420 = (recoveredValue400 - recoveredValue419);
                                             int recoveredValue421 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                             int recoveredValue422 = (recoveredValue420 % recoveredValue421);
                                             if (recoveredValue422 != 0) {
                                                int recoveredValue423 = recoveredValue162 + (1);
                                                byte[] recoveredValue424 = (byte[])(recoveredValue175);
                                                byte[] recoveredValue425 = (byte[])(recoveredValue176);
                                                int recoveredValue426 = (int)(recoveredValue423);
                                                int recoveredValue427 = (int)(recoveredValue423);
                                                recoveredValue160 = recoveredValue424;
                                                recoveredValue161 = recoveredValue425;
                                                recoveredValue162 = recoveredValue426;
                                                recoveredValue163 = recoveredValue427;
                                                continue looprecoveredValue164;
                                             } else {
                                                java.awt.Point recoveredValue428 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                                int recoveredValue429 = ((java.awt.Point)(recoveredValue428)).y;
                                                java.awt.Rectangle recoveredValue430 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue431 = ((java.awt.Rectangle)(recoveredValue430)).y;
                                                int recoveredValue432 = (recoveredValue400 - recoveredValue431);
                                                int recoveredValue433 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                int recoveredValue434 = (recoveredValue432 / recoveredValue433);
                                                int recoveredValue435 = (recoveredValue429 + recoveredValue434);
                                                int recoveredValue436 = recoveredValue435;
                                                if (recoveredValue435 >= recoveredValue10) {
                                                   if (recoveredValue436 <= recoveredValue14) {
                                                      if (recoveredValue152 == 0) {
                                                         int recoveredValue437 = recoveredValue67;
                                                         int recoveredValue438 = recoveredValue21;
                                                         int recoveredValue440 = (int)(recoveredValue437);
                                                         int recoveredValue441 = (int)(recoveredValue438);
                                                         int recoveredValue442 = (int)(recoveredValue21);
                                                         int recoveredValue471;
                                                         int recoveredValue472;
                                                         loopExitrecoveredValue439: {
                                                   looprecoveredValue443: while (true) {
                                                            int recoveredValue444 = (recoveredValue21 + recoveredValue25);
                                                            if (recoveredValue442 >= recoveredValue444) {
                                                               recoveredValue471 = (int)(recoveredValue440);
                                                   recoveredValue472 = (int)(recoveredValue441);
                                                               break loopExitrecoveredValue439;
                                                            } else {
                                                               int[] recoveredValue446 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue440), (int)(0), (int[])(recoveredValue82));
                                                               if (recoveredValue140 == 0) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue441), (int)(recoveredValue436), (int[])(recoveredValue82));
                                                                  int recoveredValue447 = (recoveredValue440 + recoveredValue71);
                                                                  int recoveredValue448 = recoveredValue447;
                                                                  int recoveredValue449 = (recoveredValue441 + recoveredValue27);
                                                                  int recoveredValue450 = recoveredValue449;
                                                                  int recoveredValue451 = (int)(recoveredValue448);
                                                                  int recoveredValue452 = (int)(recoveredValue450);
                                                                  int recoveredValue453 = (int)(recoveredValue449);
                                                                  recoveredValue440 = recoveredValue451;
                                                                  recoveredValue441 = recoveredValue452;
                                                                  recoveredValue442 = recoveredValue453;
                                                                  continue looprecoveredValue443;
                                                               } else {
                                                                  int recoveredValue454 = 0;
                                                                  int recoveredValue455 = (int)(recoveredValue454);
                                                                  int recoveredValue456 = (int)(0);
                                                                  looprecoveredValue457: while (true) {
                                                                     if (recoveredValue456 >= recoveredValue125) {
                                                                        ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue441), (int)(recoveredValue436), (int[])(recoveredValue82));
                                                                        int recoveredValue458 = (recoveredValue440 + recoveredValue71);
                                                                        int recoveredValue459 = recoveredValue458;
                                                                        int recoveredValue460 = (recoveredValue441 + recoveredValue27);
                                                                        int recoveredValue461 = recoveredValue460;
                                                                        int recoveredValue462 = (int)(recoveredValue459);
                                                                        int recoveredValue463 = (int)(recoveredValue461);
                                                                        int recoveredValue464 = (int)(recoveredValue460);
                                                                        recoveredValue440 = recoveredValue462;
                                                                        recoveredValue441 = recoveredValue463;
                                                                        recoveredValue442 = recoveredValue464;
                                                                        continue looprecoveredValue443;
                                                                     } else {
                                                                        int[] recoveredValue465 = recoveredValue143[recoveredValue455];
                                                                        int recoveredValue466 = recoveredValue82[recoveredValue455];
                                                                        int recoveredValue467 = recoveredValue465[recoveredValue466];
                                                                        int recoveredValue468 = recoveredValue455 + (1);
                                                                        recoveredValue82[recoveredValue455] = recoveredValue467;
                                                                        int recoveredValue469 = (int)(recoveredValue468);
                                                                        int recoveredValue470 = (int)(recoveredValue468);
                                                                        recoveredValue455 = recoveredValue469;
                                                                        recoveredValue456 = recoveredValue470;
                                                                        continue looprecoveredValue457;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                         }
                                                         java.awt.image.BufferedImage recoveredValue473 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue474 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue473), (int)(recoveredValue21), (int)(recoveredValue436), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue474));
                                                         boolean recoveredValue475 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue475 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue476 = recoveredValue162 + (1);
                                                         byte[] recoveredValue477 = (byte[])(recoveredValue175);
                                                         byte[] recoveredValue478 = (byte[])(recoveredValue176);
                                                         int recoveredValue479 = (int)(recoveredValue476);
                                                         int recoveredValue480 = (int)(recoveredValue476);
                                                         recoveredValue160 = recoveredValue477;
                                                         recoveredValue161 = recoveredValue478;
                                                         recoveredValue162 = recoveredValue479;
                                                         recoveredValue163 = recoveredValue480;
                                                         continue looprecoveredValue164;
                                                      } else {
                                                         ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue436), (java.awt.image.Raster)(recoveredValue158));
                                                         java.awt.image.BufferedImage recoveredValue481 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue482 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue481), (int)(recoveredValue21), (int)(recoveredValue436), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue482));
                                                         boolean recoveredValue483 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue483 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue484 = recoveredValue162 + (1);
                                                         byte[] recoveredValue485 = (byte[])(recoveredValue175);
                                                         byte[] recoveredValue486 = (byte[])(recoveredValue176);
                                                         int recoveredValue487 = (int)(recoveredValue484);
                                                         int recoveredValue488 = (int)(recoveredValue484);
                                                         recoveredValue160 = recoveredValue485;
                                                         recoveredValue161 = recoveredValue486;
                                                         recoveredValue162 = recoveredValue487;
                                                         recoveredValue163 = recoveredValue488;
                                                         continue looprecoveredValue164;
                                                      }
                                                   } else {
                                                      java.awt.image.BufferedImage recoveredValue489 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                      ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue489));
                                                      return;
                                                   }
                                                } else {
                                                   int recoveredValue490 = recoveredValue162 + (1);
                                                   byte[] recoveredValue491 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue492 = (byte[])(recoveredValue176);
                                                   int recoveredValue493 = (int)(recoveredValue490);
                                                   int recoveredValue494 = (int)(recoveredValue490);
                                                   recoveredValue160 = recoveredValue491;
                                                   recoveredValue161 = recoveredValue492;
                                                   recoveredValue162 = recoveredValue493;
                                                   recoveredValue163 = recoveredValue494;
                                                   continue looprecoveredValue164;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       byte recoveredValue495 = recoveredValue175[recoveredValue394];
                                       int recoveredValue496 = (recoveredValue495 << 8);
                                       int recoveredValue497 = (recoveredValue394 + 1);
                                       byte recoveredValue498 = recoveredValue175[recoveredValue497];
                                       int recoveredValue499 = (recoveredValue498 & 255);
                                       int recoveredValue500 = (recoveredValue496 | recoveredValue499);
                                       short recoveredValue501 = (short)(recoveredValue500);
                                       int recoveredValue502 = recoveredValue394 + (2);
                                       recoveredValue96[recoveredValue395] = recoveredValue501;
                                       int recoveredValue503 = recoveredValue395 + (1);
                                       int recoveredValue504 = (int)(recoveredValue502);
                                       int recoveredValue505 = (int)(recoveredValue503);
                                       int recoveredValue506 = (int)(recoveredValue503);
                                       recoveredValue394 = recoveredValue504;
                                       recoveredValue395 = recoveredValue505;
                                       recoveredValue396 = recoveredValue506;
                                       continue looprecoveredValue397;
                                    }
                                 }
                              } else {
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue175), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                                 int recoveredValue507 = (recoveredValue162 * arg4);
                                 int recoveredValue508 = (recoveredValue507 + arg2);
                                 int recoveredValue509 = recoveredValue508;
                                 java.awt.Rectangle recoveredValue510 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue511 = ((java.awt.Rectangle)(recoveredValue510)).y;
                                 if (recoveredValue508 < recoveredValue511) {
                                    int recoveredValue512 = recoveredValue162 + (1);
                                    byte[] recoveredValue513 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue514 = (byte[])(recoveredValue176);
                                    int recoveredValue515 = (int)(recoveredValue512);
                                    int recoveredValue516 = (int)(recoveredValue512);
                                    recoveredValue160 = recoveredValue513;
                                    recoveredValue161 = recoveredValue514;
                                    recoveredValue162 = recoveredValue515;
                                    recoveredValue163 = recoveredValue516;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Rectangle recoveredValue517 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue518 = ((java.awt.Rectangle)(recoveredValue517)).y;
                                    java.awt.Rectangle recoveredValue519 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue520 = ((java.awt.Rectangle)(recoveredValue519)).height;
                                    int recoveredValue521 = (recoveredValue518 + recoveredValue520);
                                    if (recoveredValue509 >= recoveredValue521) {
                                       int recoveredValue522 = recoveredValue162 + (1);
                                       byte[] recoveredValue523 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue524 = (byte[])(recoveredValue176);
                                       int recoveredValue525 = (int)(recoveredValue522);
                                       int recoveredValue526 = (int)(recoveredValue522);
                                       recoveredValue160 = recoveredValue523;
                                       recoveredValue161 = recoveredValue524;
                                       recoveredValue162 = recoveredValue525;
                                       recoveredValue163 = recoveredValue526;
                                       continue looprecoveredValue164;
                                    } else {
                                       java.awt.Rectangle recoveredValue527 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue528 = ((java.awt.Rectangle)(recoveredValue527)).y;
                                       int recoveredValue529 = (recoveredValue509 - recoveredValue528);
                                       int recoveredValue530 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue531 = (recoveredValue529 % recoveredValue530);
                                       if (recoveredValue531 != 0) {
                                          int recoveredValue532 = recoveredValue162 + (1);
                                          byte[] recoveredValue533 = (byte[])(recoveredValue175);
                                          byte[] recoveredValue534 = (byte[])(recoveredValue176);
                                          int recoveredValue535 = (int)(recoveredValue532);
                                          int recoveredValue536 = (int)(recoveredValue532);
                                          recoveredValue160 = recoveredValue533;
                                          recoveredValue161 = recoveredValue534;
                                          recoveredValue162 = recoveredValue535;
                                          recoveredValue163 = recoveredValue536;
                                          continue looprecoveredValue164;
                                       } else {
                                          java.awt.Point recoveredValue537 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue538 = ((java.awt.Point)(recoveredValue537)).y;
                                          java.awt.Rectangle recoveredValue539 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue540 = ((java.awt.Rectangle)(recoveredValue539)).y;
                                          int recoveredValue541 = (recoveredValue509 - recoveredValue540);
                                          int recoveredValue542 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue543 = (recoveredValue541 / recoveredValue542);
                                          int recoveredValue544 = (recoveredValue538 + recoveredValue543);
                                          int recoveredValue545 = recoveredValue544;
                                          if (recoveredValue544 >= recoveredValue10) {
                                             if (recoveredValue545 <= recoveredValue14) {
                                                if (recoveredValue152 == 0) {
                                                   int recoveredValue546 = recoveredValue67;
                                                   int recoveredValue547 = recoveredValue21;
                                                   int recoveredValue549 = (int)(recoveredValue546);
                                                   int recoveredValue550 = (int)(recoveredValue547);
                                                   int recoveredValue551 = (int)(recoveredValue21);
                                                   int recoveredValue580;
                                                   int recoveredValue581;
                                                   loopExitrecoveredValue548: {
                                             looprecoveredValue552: while (true) {
                                                      int recoveredValue553 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue551 >= recoveredValue553) {
                                                         recoveredValue580 = (int)(recoveredValue549);
                                             recoveredValue581 = (int)(recoveredValue550);
                                                         break loopExitrecoveredValue548;
                                                      } else {
                                                         int[] recoveredValue555 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue549), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue550), (int)(recoveredValue545), (int[])(recoveredValue82));
                                                            int recoveredValue556 = (recoveredValue549 + recoveredValue71);
                                                            int recoveredValue557 = recoveredValue556;
                                                            int recoveredValue558 = (recoveredValue550 + recoveredValue27);
                                                            int recoveredValue559 = recoveredValue558;
                                                            int recoveredValue560 = (int)(recoveredValue557);
                                                            int recoveredValue561 = (int)(recoveredValue559);
                                                            int recoveredValue562 = (int)(recoveredValue558);
                                                            recoveredValue549 = recoveredValue560;
                                                            recoveredValue550 = recoveredValue561;
                                                            recoveredValue551 = recoveredValue562;
                                                            continue looprecoveredValue552;
                                                         } else {
                                                            int recoveredValue563 = 0;
                                                            int recoveredValue564 = (int)(recoveredValue563);
                                                            int recoveredValue565 = (int)(0);
                                                            looprecoveredValue566: while (true) {
                                                               if (recoveredValue565 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue550), (int)(recoveredValue545), (int[])(recoveredValue82));
                                                                  int recoveredValue567 = (recoveredValue549 + recoveredValue71);
                                                                  int recoveredValue568 = recoveredValue567;
                                                                  int recoveredValue569 = (recoveredValue550 + recoveredValue27);
                                                                  int recoveredValue570 = recoveredValue569;
                                                                  int recoveredValue571 = (int)(recoveredValue568);
                                                                  int recoveredValue572 = (int)(recoveredValue570);
                                                                  int recoveredValue573 = (int)(recoveredValue569);
                                                                  recoveredValue549 = recoveredValue571;
                                                                  recoveredValue550 = recoveredValue572;
                                                                  recoveredValue551 = recoveredValue573;
                                                                  continue looprecoveredValue552;
                                                               } else {
                                                                  int[] recoveredValue574 = recoveredValue143[recoveredValue564];
                                                                  int recoveredValue575 = recoveredValue82[recoveredValue564];
                                                                  int recoveredValue576 = recoveredValue574[recoveredValue575];
                                                                  int recoveredValue577 = recoveredValue564 + (1);
                                                                  recoveredValue82[recoveredValue564] = recoveredValue576;
                                                                  int recoveredValue578 = (int)(recoveredValue577);
                                                                  int recoveredValue579 = (int)(recoveredValue577);
                                                                  recoveredValue564 = recoveredValue578;
                                                                  recoveredValue565 = recoveredValue579;
                                                                  continue looprecoveredValue566;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue582 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue583 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue582), (int)(recoveredValue21), (int)(recoveredValue545), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue583));
                                                   boolean recoveredValue584 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue584 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue585 = recoveredValue162 + (1);
                                                   byte[] recoveredValue586 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue587 = (byte[])(recoveredValue176);
                                                   int recoveredValue588 = (int)(recoveredValue585);
                                                   int recoveredValue589 = (int)(recoveredValue585);
                                                   recoveredValue160 = recoveredValue586;
                                                   recoveredValue161 = recoveredValue587;
                                                   recoveredValue162 = recoveredValue588;
                                                   recoveredValue163 = recoveredValue589;
                                                   continue looprecoveredValue164;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue545), (java.awt.image.Raster)(recoveredValue158));
                                                   java.awt.image.BufferedImage recoveredValue590 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue591 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue590), (int)(recoveredValue21), (int)(recoveredValue545), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue591));
                                                   boolean recoveredValue592 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue592 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue593 = recoveredValue162 + (1);
                                                   byte[] recoveredValue594 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue595 = (byte[])(recoveredValue176);
                                                   int recoveredValue596 = (int)(recoveredValue593);
                                                   int recoveredValue597 = (int)(recoveredValue593);
                                                   recoveredValue160 = recoveredValue594;
                                                   recoveredValue161 = recoveredValue595;
                                                   recoveredValue162 = recoveredValue596;
                                                   recoveredValue163 = recoveredValue597;
                                                   continue looprecoveredValue164;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue598 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue598));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue599 = recoveredValue162 + (1);
                                             byte[] recoveredValue600 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue601 = (byte[])(recoveredValue176);
                                             int recoveredValue602 = (int)(recoveredValue599);
                                             int recoveredValue603 = (int)(recoveredValue599);
                                             recoveredValue160 = recoveredValue600;
                                             recoveredValue161 = recoveredValue601;
                                             recoveredValue162 = recoveredValue602;
                                             recoveredValue163 = recoveredValue603;
                                             continue looprecoveredValue164;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                        }
                        case 2: {
                        com.spire.presentation.packages.sprkjea.spr_u250A__u00A9__uFEFF__u2014_((byte[])(recoveredValue175), (int)(0), (byte[])(recoveredValue176), (int)(0), (int)(recoveredValue49));
                        if (recoveredValue32 >= 16) {
                           int recoveredValue604 = 0;
                           int recoveredValue605 = 0;
                           int recoveredValue606 = (int)(recoveredValue604);
                           int recoveredValue607 = (int)(recoveredValue605);
                           int recoveredValue608 = (int)(0);
                           looprecoveredValue609: while (true) {
                              if (recoveredValue608 >= recoveredValue55) {
                                 int recoveredValue610 = (recoveredValue162 * arg4);
                                 int recoveredValue611 = (recoveredValue610 + arg2);
                                 int recoveredValue612 = recoveredValue611;
                                 java.awt.Rectangle recoveredValue613 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue614 = ((java.awt.Rectangle)(recoveredValue613)).y;
                                 if (recoveredValue611 < recoveredValue614) {
                                    int recoveredValue615 = recoveredValue162 + (1);
                                    byte[] recoveredValue616 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue617 = (byte[])(recoveredValue176);
                                    int recoveredValue618 = (int)(recoveredValue615);
                                    int recoveredValue619 = (int)(recoveredValue615);
                                    recoveredValue160 = recoveredValue616;
                                    recoveredValue161 = recoveredValue617;
                                    recoveredValue162 = recoveredValue618;
                                    recoveredValue163 = recoveredValue619;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Rectangle recoveredValue620 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue621 = ((java.awt.Rectangle)(recoveredValue620)).y;
                                    java.awt.Rectangle recoveredValue622 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue623 = ((java.awt.Rectangle)(recoveredValue622)).height;
                                    int recoveredValue624 = (recoveredValue621 + recoveredValue623);
                                    if (recoveredValue612 >= recoveredValue624) {
                                       int recoveredValue625 = recoveredValue162 + (1);
                                       byte[] recoveredValue626 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue627 = (byte[])(recoveredValue176);
                                       int recoveredValue628 = (int)(recoveredValue625);
                                       int recoveredValue629 = (int)(recoveredValue625);
                                       recoveredValue160 = recoveredValue626;
                                       recoveredValue161 = recoveredValue627;
                                       recoveredValue162 = recoveredValue628;
                                       recoveredValue163 = recoveredValue629;
                                       continue looprecoveredValue164;
                                    } else {
                                       java.awt.Rectangle recoveredValue630 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue631 = ((java.awt.Rectangle)(recoveredValue630)).y;
                                       int recoveredValue632 = (recoveredValue612 - recoveredValue631);
                                       int recoveredValue633 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue634 = (recoveredValue632 % recoveredValue633);
                                       if (recoveredValue634 != 0) {
                                          int recoveredValue635 = recoveredValue162 + (1);
                                          byte[] recoveredValue636 = (byte[])(recoveredValue175);
                                          byte[] recoveredValue637 = (byte[])(recoveredValue176);
                                          int recoveredValue638 = (int)(recoveredValue635);
                                          int recoveredValue639 = (int)(recoveredValue635);
                                          recoveredValue160 = recoveredValue636;
                                          recoveredValue161 = recoveredValue637;
                                          recoveredValue162 = recoveredValue638;
                                          recoveredValue163 = recoveredValue639;
                                          continue looprecoveredValue164;
                                       } else {
                                          java.awt.Point recoveredValue640 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue641 = ((java.awt.Point)(recoveredValue640)).y;
                                          java.awt.Rectangle recoveredValue642 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue643 = ((java.awt.Rectangle)(recoveredValue642)).y;
                                          int recoveredValue644 = (recoveredValue612 - recoveredValue643);
                                          int recoveredValue645 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue646 = (recoveredValue644 / recoveredValue645);
                                          int recoveredValue647 = (recoveredValue641 + recoveredValue646);
                                          int recoveredValue648 = recoveredValue647;
                                          if (recoveredValue647 >= recoveredValue10) {
                                             if (recoveredValue648 <= recoveredValue14) {
                                                if (recoveredValue152 == 0) {
                                                   int recoveredValue649 = recoveredValue67;
                                                   int recoveredValue650 = recoveredValue21;
                                                   int recoveredValue652 = (int)(recoveredValue649);
                                                   int recoveredValue653 = (int)(recoveredValue650);
                                                   int recoveredValue654 = (int)(recoveredValue21);
                                                   int recoveredValue683;
                                                   int recoveredValue684;
                                                   loopExitrecoveredValue651: {
                                             looprecoveredValue655: while (true) {
                                                      int recoveredValue656 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue654 >= recoveredValue656) {
                                                         recoveredValue683 = (int)(recoveredValue652);
                                             recoveredValue684 = (int)(recoveredValue653);
                                                         break loopExitrecoveredValue651;
                                                      } else {
                                                         int[] recoveredValue658 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue652), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue653), (int)(recoveredValue648), (int[])(recoveredValue82));
                                                            int recoveredValue659 = (recoveredValue652 + recoveredValue71);
                                                            int recoveredValue660 = recoveredValue659;
                                                            int recoveredValue661 = (recoveredValue653 + recoveredValue27);
                                                            int recoveredValue662 = recoveredValue661;
                                                            int recoveredValue663 = (int)(recoveredValue660);
                                                            int recoveredValue664 = (int)(recoveredValue662);
                                                            int recoveredValue665 = (int)(recoveredValue661);
                                                            recoveredValue652 = recoveredValue663;
                                                            recoveredValue653 = recoveredValue664;
                                                            recoveredValue654 = recoveredValue665;
                                                            continue looprecoveredValue655;
                                                         } else {
                                                            int recoveredValue666 = 0;
                                                            int recoveredValue667 = (int)(recoveredValue666);
                                                            int recoveredValue668 = (int)(0);
                                                            looprecoveredValue669: while (true) {
                                                               if (recoveredValue668 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue653), (int)(recoveredValue648), (int[])(recoveredValue82));
                                                                  int recoveredValue670 = (recoveredValue652 + recoveredValue71);
                                                                  int recoveredValue671 = recoveredValue670;
                                                                  int recoveredValue672 = (recoveredValue653 + recoveredValue27);
                                                                  int recoveredValue673 = recoveredValue672;
                                                                  int recoveredValue674 = (int)(recoveredValue671);
                                                                  int recoveredValue675 = (int)(recoveredValue673);
                                                                  int recoveredValue676 = (int)(recoveredValue672);
                                                                  recoveredValue652 = recoveredValue674;
                                                                  recoveredValue653 = recoveredValue675;
                                                                  recoveredValue654 = recoveredValue676;
                                                                  continue looprecoveredValue655;
                                                               } else {
                                                                  int[] recoveredValue677 = recoveredValue143[recoveredValue667];
                                                                  int recoveredValue678 = recoveredValue82[recoveredValue667];
                                                                  int recoveredValue679 = recoveredValue677[recoveredValue678];
                                                                  int recoveredValue680 = recoveredValue667 + (1);
                                                                  recoveredValue82[recoveredValue667] = recoveredValue679;
                                                                  int recoveredValue681 = (int)(recoveredValue680);
                                                                  int recoveredValue682 = (int)(recoveredValue680);
                                                                  recoveredValue667 = recoveredValue681;
                                                                  recoveredValue668 = recoveredValue682;
                                                                  continue looprecoveredValue669;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue685 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue686 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue685), (int)(recoveredValue21), (int)(recoveredValue648), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue686));
                                                   boolean recoveredValue687 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue687 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue688 = recoveredValue162 + (1);
                                                   byte[] recoveredValue689 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue690 = (byte[])(recoveredValue176);
                                                   int recoveredValue691 = (int)(recoveredValue688);
                                                   int recoveredValue692 = (int)(recoveredValue688);
                                                   recoveredValue160 = recoveredValue689;
                                                   recoveredValue161 = recoveredValue690;
                                                   recoveredValue162 = recoveredValue691;
                                                   recoveredValue163 = recoveredValue692;
                                                   continue looprecoveredValue164;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue648), (java.awt.image.Raster)(recoveredValue158));
                                                   java.awt.image.BufferedImage recoveredValue693 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue694 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue693), (int)(recoveredValue21), (int)(recoveredValue648), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue694));
                                                   boolean recoveredValue695 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue695 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue696 = recoveredValue162 + (1);
                                                   byte[] recoveredValue697 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue698 = (byte[])(recoveredValue176);
                                                   int recoveredValue699 = (int)(recoveredValue696);
                                                   int recoveredValue700 = (int)(recoveredValue696);
                                                   recoveredValue160 = recoveredValue697;
                                                   recoveredValue161 = recoveredValue698;
                                                   recoveredValue162 = recoveredValue699;
                                                   recoveredValue163 = recoveredValue700;
                                                   continue looprecoveredValue164;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue701 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue701));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue702 = recoveredValue162 + (1);
                                             byte[] recoveredValue703 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue704 = (byte[])(recoveredValue176);
                                             int recoveredValue705 = (int)(recoveredValue702);
                                             int recoveredValue706 = (int)(recoveredValue702);
                                             recoveredValue160 = recoveredValue703;
                                             recoveredValue161 = recoveredValue704;
                                             recoveredValue162 = recoveredValue705;
                                             recoveredValue163 = recoveredValue706;
                                             continue looprecoveredValue164;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue707 = recoveredValue175[recoveredValue606];
                                 int recoveredValue708 = (recoveredValue707 << 8);
                                 int recoveredValue709 = (recoveredValue606 + 1);
                                 byte recoveredValue710 = recoveredValue175[recoveredValue709];
                                 int recoveredValue711 = (recoveredValue710 & 255);
                                 int recoveredValue712 = (recoveredValue708 | recoveredValue711);
                                 short recoveredValue713 = (short)(recoveredValue712);
                                 int recoveredValue714 = recoveredValue606 + (2);
                                 recoveredValue96[recoveredValue607] = recoveredValue713;
                                 int recoveredValue715 = recoveredValue607 + (1);
                                 int recoveredValue716 = (int)(recoveredValue714);
                                 int recoveredValue717 = (int)(recoveredValue715);
                                 int recoveredValue718 = (int)(recoveredValue715);
                                 recoveredValue606 = recoveredValue716;
                                 recoveredValue607 = recoveredValue717;
                                 recoveredValue608 = recoveredValue718;
                                 continue looprecoveredValue609;
                              }
                           }
                        } else {
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue175), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                           int recoveredValue719 = (recoveredValue162 * arg4);
                           int recoveredValue720 = (recoveredValue719 + arg2);
                           int recoveredValue721 = recoveredValue720;
                           java.awt.Rectangle recoveredValue722 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                           int recoveredValue723 = ((java.awt.Rectangle)(recoveredValue722)).y;
                           if (recoveredValue720 < recoveredValue723) {
                              int recoveredValue724 = recoveredValue162 + (1);
                              byte[] recoveredValue725 = (byte[])(recoveredValue175);
                              byte[] recoveredValue726 = (byte[])(recoveredValue176);
                              int recoveredValue727 = (int)(recoveredValue724);
                              int recoveredValue728 = (int)(recoveredValue724);
                              recoveredValue160 = recoveredValue725;
                              recoveredValue161 = recoveredValue726;
                              recoveredValue162 = recoveredValue727;
                              recoveredValue163 = recoveredValue728;
                              continue looprecoveredValue164;
                           } else {
                              java.awt.Rectangle recoveredValue729 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue730 = ((java.awt.Rectangle)(recoveredValue729)).y;
                              java.awt.Rectangle recoveredValue731 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue732 = ((java.awt.Rectangle)(recoveredValue731)).height;
                              int recoveredValue733 = (recoveredValue730 + recoveredValue732);
                              if (recoveredValue721 >= recoveredValue733) {
                                 int recoveredValue734 = recoveredValue162 + (1);
                                 byte[] recoveredValue735 = (byte[])(recoveredValue175);
                                 byte[] recoveredValue736 = (byte[])(recoveredValue176);
                                 int recoveredValue737 = (int)(recoveredValue734);
                                 int recoveredValue738 = (int)(recoveredValue734);
                                 recoveredValue160 = recoveredValue735;
                                 recoveredValue161 = recoveredValue736;
                                 recoveredValue162 = recoveredValue737;
                                 recoveredValue163 = recoveredValue738;
                                 continue looprecoveredValue164;
                              } else {
                                 java.awt.Rectangle recoveredValue739 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue740 = ((java.awt.Rectangle)(recoveredValue739)).y;
                                 int recoveredValue741 = (recoveredValue721 - recoveredValue740);
                                 int recoveredValue742 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                 int recoveredValue743 = (recoveredValue741 % recoveredValue742);
                                 if (recoveredValue743 != 0) {
                                    int recoveredValue744 = recoveredValue162 + (1);
                                    byte[] recoveredValue745 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue746 = (byte[])(recoveredValue176);
                                    int recoveredValue747 = (int)(recoveredValue744);
                                    int recoveredValue748 = (int)(recoveredValue744);
                                    recoveredValue160 = recoveredValue745;
                                    recoveredValue161 = recoveredValue746;
                                    recoveredValue162 = recoveredValue747;
                                    recoveredValue163 = recoveredValue748;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Point recoveredValue749 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                    int recoveredValue750 = ((java.awt.Point)(recoveredValue749)).y;
                                    java.awt.Rectangle recoveredValue751 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue752 = ((java.awt.Rectangle)(recoveredValue751)).y;
                                    int recoveredValue753 = (recoveredValue721 - recoveredValue752);
                                    int recoveredValue754 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                    int recoveredValue755 = (recoveredValue753 / recoveredValue754);
                                    int recoveredValue756 = (recoveredValue750 + recoveredValue755);
                                    int recoveredValue757 = recoveredValue756;
                                    if (recoveredValue756 >= recoveredValue10) {
                                       if (recoveredValue757 <= recoveredValue14) {
                                          if (recoveredValue152 == 0) {
                                             int recoveredValue758 = recoveredValue67;
                                             int recoveredValue759 = recoveredValue21;
                                             int recoveredValue761 = (int)(recoveredValue758);
                                             int recoveredValue762 = (int)(recoveredValue759);
                                             int recoveredValue763 = (int)(recoveredValue21);
                                             int recoveredValue792;
                                             int recoveredValue793;
                                             loopExitrecoveredValue760: {
                                       looprecoveredValue764: while (true) {
                                                int recoveredValue765 = (recoveredValue21 + recoveredValue25);
                                                if (recoveredValue763 >= recoveredValue765) {
                                                   recoveredValue792 = (int)(recoveredValue761);
                                       recoveredValue793 = (int)(recoveredValue762);
                                                   break loopExitrecoveredValue760;
                                                } else {
                                                   int[] recoveredValue767 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue761), (int)(0), (int[])(recoveredValue82));
                                                   if (recoveredValue140 == 0) {
                                                      ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue762), (int)(recoveredValue757), (int[])(recoveredValue82));
                                                      int recoveredValue768 = (recoveredValue761 + recoveredValue71);
                                                      int recoveredValue769 = recoveredValue768;
                                                      int recoveredValue770 = (recoveredValue762 + recoveredValue27);
                                                      int recoveredValue771 = recoveredValue770;
                                                      int recoveredValue772 = (int)(recoveredValue769);
                                                      int recoveredValue773 = (int)(recoveredValue771);
                                                      int recoveredValue774 = (int)(recoveredValue770);
                                                      recoveredValue761 = recoveredValue772;
                                                      recoveredValue762 = recoveredValue773;
                                                      recoveredValue763 = recoveredValue774;
                                                      continue looprecoveredValue764;
                                                   } else {
                                                      int recoveredValue775 = 0;
                                                      int recoveredValue776 = (int)(recoveredValue775);
                                                      int recoveredValue777 = (int)(0);
                                                      looprecoveredValue778: while (true) {
                                                         if (recoveredValue777 >= recoveredValue125) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue762), (int)(recoveredValue757), (int[])(recoveredValue82));
                                                            int recoveredValue779 = (recoveredValue761 + recoveredValue71);
                                                            int recoveredValue780 = recoveredValue779;
                                                            int recoveredValue781 = (recoveredValue762 + recoveredValue27);
                                                            int recoveredValue782 = recoveredValue781;
                                                            int recoveredValue783 = (int)(recoveredValue780);
                                                            int recoveredValue784 = (int)(recoveredValue782);
                                                            int recoveredValue785 = (int)(recoveredValue781);
                                                            recoveredValue761 = recoveredValue783;
                                                            recoveredValue762 = recoveredValue784;
                                                            recoveredValue763 = recoveredValue785;
                                                            continue looprecoveredValue764;
                                                         } else {
                                                            int[] recoveredValue786 = recoveredValue143[recoveredValue776];
                                                            int recoveredValue787 = recoveredValue82[recoveredValue776];
                                                            int recoveredValue788 = recoveredValue786[recoveredValue787];
                                                            int recoveredValue789 = recoveredValue776 + (1);
                                                            recoveredValue82[recoveredValue776] = recoveredValue788;
                                                            int recoveredValue790 = (int)(recoveredValue789);
                                                            int recoveredValue791 = (int)(recoveredValue789);
                                                            recoveredValue776 = recoveredValue790;
                                                            recoveredValue777 = recoveredValue791;
                                                            continue looprecoveredValue778;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             java.awt.image.BufferedImage recoveredValue794 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue795 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue794), (int)(recoveredValue21), (int)(recoveredValue757), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue795));
                                             boolean recoveredValue796 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue796 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue797 = recoveredValue162 + (1);
                                             byte[] recoveredValue798 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue799 = (byte[])(recoveredValue176);
                                             int recoveredValue800 = (int)(recoveredValue797);
                                             int recoveredValue801 = (int)(recoveredValue797);
                                             recoveredValue160 = recoveredValue798;
                                             recoveredValue161 = recoveredValue799;
                                             recoveredValue162 = recoveredValue800;
                                             recoveredValue163 = recoveredValue801;
                                             continue looprecoveredValue164;
                                          } else {
                                             ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue757), (java.awt.image.Raster)(recoveredValue158));
                                             java.awt.image.BufferedImage recoveredValue802 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue803 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue802), (int)(recoveredValue21), (int)(recoveredValue757), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue803));
                                             boolean recoveredValue804 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue804 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue805 = recoveredValue162 + (1);
                                             byte[] recoveredValue806 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue807 = (byte[])(recoveredValue176);
                                             int recoveredValue808 = (int)(recoveredValue805);
                                             int recoveredValue809 = (int)(recoveredValue805);
                                             recoveredValue160 = recoveredValue806;
                                             recoveredValue161 = recoveredValue807;
                                             recoveredValue162 = recoveredValue808;
                                             recoveredValue163 = recoveredValue809;
                                             continue looprecoveredValue164;
                                          }
                                       } else {
                                          java.awt.image.BufferedImage recoveredValue810 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                          ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue810));
                                          return;
                                       }
                                    } else {
                                       int recoveredValue811 = recoveredValue162 + (1);
                                       byte[] recoveredValue812 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue813 = (byte[])(recoveredValue176);
                                       int recoveredValue814 = (int)(recoveredValue811);
                                       int recoveredValue815 = (int)(recoveredValue811);
                                       recoveredValue160 = recoveredValue812;
                                       recoveredValue161 = recoveredValue813;
                                       recoveredValue162 = recoveredValue814;
                                       recoveredValue163 = recoveredValue815;
                                       continue looprecoveredValue164;
                                    }
                                 }
                              }
                           }
                        }
                        }
                        case 3: {
                        com.spire.presentation.packages.sprkjea.spr_u2339__u00A9__uFEFF__u2014_((byte[])(recoveredValue175), (int)(0), (byte[])(recoveredValue176), (int)(0), (int)(recoveredValue49), (int)(recoveredValue44));
                        if (recoveredValue32 >= 16) {
                           int recoveredValue816 = 0;
                           int recoveredValue817 = 0;
                           int recoveredValue818 = (int)(recoveredValue816);
                           int recoveredValue819 = (int)(recoveredValue817);
                           int recoveredValue820 = (int)(0);
                           looprecoveredValue821: while (true) {
                              if (recoveredValue820 >= recoveredValue55) {
                                 int recoveredValue822 = (recoveredValue162 * arg4);
                                 int recoveredValue823 = (recoveredValue822 + arg2);
                                 int recoveredValue824 = recoveredValue823;
                                 java.awt.Rectangle recoveredValue825 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue826 = ((java.awt.Rectangle)(recoveredValue825)).y;
                                 if (recoveredValue823 < recoveredValue826) {
                                    int recoveredValue827 = recoveredValue162 + (1);
                                    byte[] recoveredValue828 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue829 = (byte[])(recoveredValue176);
                                    int recoveredValue830 = (int)(recoveredValue827);
                                    int recoveredValue831 = (int)(recoveredValue827);
                                    recoveredValue160 = recoveredValue828;
                                    recoveredValue161 = recoveredValue829;
                                    recoveredValue162 = recoveredValue830;
                                    recoveredValue163 = recoveredValue831;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Rectangle recoveredValue832 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue833 = ((java.awt.Rectangle)(recoveredValue832)).y;
                                    java.awt.Rectangle recoveredValue834 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue835 = ((java.awt.Rectangle)(recoveredValue834)).height;
                                    int recoveredValue836 = (recoveredValue833 + recoveredValue835);
                                    if (recoveredValue824 >= recoveredValue836) {
                                       int recoveredValue837 = recoveredValue162 + (1);
                                       byte[] recoveredValue838 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue839 = (byte[])(recoveredValue176);
                                       int recoveredValue840 = (int)(recoveredValue837);
                                       int recoveredValue841 = (int)(recoveredValue837);
                                       recoveredValue160 = recoveredValue838;
                                       recoveredValue161 = recoveredValue839;
                                       recoveredValue162 = recoveredValue840;
                                       recoveredValue163 = recoveredValue841;
                                       continue looprecoveredValue164;
                                    } else {
                                       java.awt.Rectangle recoveredValue842 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue843 = ((java.awt.Rectangle)(recoveredValue842)).y;
                                       int recoveredValue844 = (recoveredValue824 - recoveredValue843);
                                       int recoveredValue845 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue846 = (recoveredValue844 % recoveredValue845);
                                       if (recoveredValue846 != 0) {
                                          int recoveredValue847 = recoveredValue162 + (1);
                                          byte[] recoveredValue848 = (byte[])(recoveredValue175);
                                          byte[] recoveredValue849 = (byte[])(recoveredValue176);
                                          int recoveredValue850 = (int)(recoveredValue847);
                                          int recoveredValue851 = (int)(recoveredValue847);
                                          recoveredValue160 = recoveredValue848;
                                          recoveredValue161 = recoveredValue849;
                                          recoveredValue162 = recoveredValue850;
                                          recoveredValue163 = recoveredValue851;
                                          continue looprecoveredValue164;
                                       } else {
                                          java.awt.Point recoveredValue852 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue853 = ((java.awt.Point)(recoveredValue852)).y;
                                          java.awt.Rectangle recoveredValue854 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue855 = ((java.awt.Rectangle)(recoveredValue854)).y;
                                          int recoveredValue856 = (recoveredValue824 - recoveredValue855);
                                          int recoveredValue857 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue858 = (recoveredValue856 / recoveredValue857);
                                          int recoveredValue859 = (recoveredValue853 + recoveredValue858);
                                          int recoveredValue860 = recoveredValue859;
                                          if (recoveredValue859 >= recoveredValue10) {
                                             if (recoveredValue860 <= recoveredValue14) {
                                                if (recoveredValue152 == 0) {
                                                   int recoveredValue861 = recoveredValue67;
                                                   int recoveredValue862 = recoveredValue21;
                                                   int recoveredValue864 = (int)(recoveredValue861);
                                                   int recoveredValue865 = (int)(recoveredValue862);
                                                   int recoveredValue866 = (int)(recoveredValue21);
                                                   int recoveredValue895;
                                                   int recoveredValue896;
                                                   loopExitrecoveredValue863: {
                                             looprecoveredValue867: while (true) {
                                                      int recoveredValue868 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue866 >= recoveredValue868) {
                                                         recoveredValue895 = (int)(recoveredValue864);
                                             recoveredValue896 = (int)(recoveredValue865);
                                                         break loopExitrecoveredValue863;
                                                      } else {
                                                         int[] recoveredValue870 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue864), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue865), (int)(recoveredValue860), (int[])(recoveredValue82));
                                                            int recoveredValue871 = (recoveredValue864 + recoveredValue71);
                                                            int recoveredValue872 = recoveredValue871;
                                                            int recoveredValue873 = (recoveredValue865 + recoveredValue27);
                                                            int recoveredValue874 = recoveredValue873;
                                                            int recoveredValue875 = (int)(recoveredValue872);
                                                            int recoveredValue876 = (int)(recoveredValue874);
                                                            int recoveredValue877 = (int)(recoveredValue873);
                                                            recoveredValue864 = recoveredValue875;
                                                            recoveredValue865 = recoveredValue876;
                                                            recoveredValue866 = recoveredValue877;
                                                            continue looprecoveredValue867;
                                                         } else {
                                                            int recoveredValue878 = 0;
                                                            int recoveredValue879 = (int)(recoveredValue878);
                                                            int recoveredValue880 = (int)(0);
                                                            looprecoveredValue881: while (true) {
                                                               if (recoveredValue880 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue865), (int)(recoveredValue860), (int[])(recoveredValue82));
                                                                  int recoveredValue882 = (recoveredValue864 + recoveredValue71);
                                                                  int recoveredValue883 = recoveredValue882;
                                                                  int recoveredValue884 = (recoveredValue865 + recoveredValue27);
                                                                  int recoveredValue885 = recoveredValue884;
                                                                  int recoveredValue886 = (int)(recoveredValue883);
                                                                  int recoveredValue887 = (int)(recoveredValue885);
                                                                  int recoveredValue888 = (int)(recoveredValue884);
                                                                  recoveredValue864 = recoveredValue886;
                                                                  recoveredValue865 = recoveredValue887;
                                                                  recoveredValue866 = recoveredValue888;
                                                                  continue looprecoveredValue867;
                                                               } else {
                                                                  int[] recoveredValue889 = recoveredValue143[recoveredValue879];
                                                                  int recoveredValue890 = recoveredValue82[recoveredValue879];
                                                                  int recoveredValue891 = recoveredValue889[recoveredValue890];
                                                                  int recoveredValue892 = recoveredValue879 + (1);
                                                                  recoveredValue82[recoveredValue879] = recoveredValue891;
                                                                  int recoveredValue893 = (int)(recoveredValue892);
                                                                  int recoveredValue894 = (int)(recoveredValue892);
                                                                  recoveredValue879 = recoveredValue893;
                                                                  recoveredValue880 = recoveredValue894;
                                                                  continue looprecoveredValue881;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue897 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue898 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue897), (int)(recoveredValue21), (int)(recoveredValue860), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue898));
                                                   boolean recoveredValue899 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue899 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue900 = recoveredValue162 + (1);
                                                   byte[] recoveredValue901 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue902 = (byte[])(recoveredValue176);
                                                   int recoveredValue903 = (int)(recoveredValue900);
                                                   int recoveredValue904 = (int)(recoveredValue900);
                                                   recoveredValue160 = recoveredValue901;
                                                   recoveredValue161 = recoveredValue902;
                                                   recoveredValue162 = recoveredValue903;
                                                   recoveredValue163 = recoveredValue904;
                                                   continue looprecoveredValue164;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue860), (java.awt.image.Raster)(recoveredValue158));
                                                   java.awt.image.BufferedImage recoveredValue905 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue906 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue905), (int)(recoveredValue21), (int)(recoveredValue860), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue906));
                                                   boolean recoveredValue907 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue907 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue908 = recoveredValue162 + (1);
                                                   byte[] recoveredValue909 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue910 = (byte[])(recoveredValue176);
                                                   int recoveredValue911 = (int)(recoveredValue908);
                                                   int recoveredValue912 = (int)(recoveredValue908);
                                                   recoveredValue160 = recoveredValue909;
                                                   recoveredValue161 = recoveredValue910;
                                                   recoveredValue162 = recoveredValue911;
                                                   recoveredValue163 = recoveredValue912;
                                                   continue looprecoveredValue164;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue913 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue913));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue914 = recoveredValue162 + (1);
                                             byte[] recoveredValue915 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue916 = (byte[])(recoveredValue176);
                                             int recoveredValue917 = (int)(recoveredValue914);
                                             int recoveredValue918 = (int)(recoveredValue914);
                                             recoveredValue160 = recoveredValue915;
                                             recoveredValue161 = recoveredValue916;
                                             recoveredValue162 = recoveredValue917;
                                             recoveredValue163 = recoveredValue918;
                                             continue looprecoveredValue164;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue919 = recoveredValue175[recoveredValue818];
                                 int recoveredValue920 = (recoveredValue919 << 8);
                                 int recoveredValue921 = (recoveredValue818 + 1);
                                 byte recoveredValue922 = recoveredValue175[recoveredValue921];
                                 int recoveredValue923 = (recoveredValue922 & 255);
                                 int recoveredValue924 = (recoveredValue920 | recoveredValue923);
                                 short recoveredValue925 = (short)(recoveredValue924);
                                 int recoveredValue926 = recoveredValue818 + (2);
                                 recoveredValue96[recoveredValue819] = recoveredValue925;
                                 int recoveredValue927 = recoveredValue819 + (1);
                                 int recoveredValue928 = (int)(recoveredValue926);
                                 int recoveredValue929 = (int)(recoveredValue927);
                                 int recoveredValue930 = (int)(recoveredValue927);
                                 recoveredValue818 = recoveredValue928;
                                 recoveredValue819 = recoveredValue929;
                                 recoveredValue820 = recoveredValue930;
                                 continue looprecoveredValue821;
                              }
                           }
                        } else {
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue175), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                           int recoveredValue931 = (recoveredValue162 * arg4);
                           int recoveredValue932 = (recoveredValue931 + arg2);
                           int recoveredValue933 = recoveredValue932;
                           java.awt.Rectangle recoveredValue934 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                           int recoveredValue935 = ((java.awt.Rectangle)(recoveredValue934)).y;
                           if (recoveredValue932 < recoveredValue935) {
                              int recoveredValue936 = recoveredValue162 + (1);
                              byte[] recoveredValue937 = (byte[])(recoveredValue175);
                              byte[] recoveredValue938 = (byte[])(recoveredValue176);
                              int recoveredValue939 = (int)(recoveredValue936);
                              int recoveredValue940 = (int)(recoveredValue936);
                              recoveredValue160 = recoveredValue937;
                              recoveredValue161 = recoveredValue938;
                              recoveredValue162 = recoveredValue939;
                              recoveredValue163 = recoveredValue940;
                              continue looprecoveredValue164;
                           } else {
                              java.awt.Rectangle recoveredValue941 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue942 = ((java.awt.Rectangle)(recoveredValue941)).y;
                              java.awt.Rectangle recoveredValue943 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue944 = ((java.awt.Rectangle)(recoveredValue943)).height;
                              int recoveredValue945 = (recoveredValue942 + recoveredValue944);
                              if (recoveredValue933 >= recoveredValue945) {
                                 int recoveredValue946 = recoveredValue162 + (1);
                                 byte[] recoveredValue947 = (byte[])(recoveredValue175);
                                 byte[] recoveredValue948 = (byte[])(recoveredValue176);
                                 int recoveredValue949 = (int)(recoveredValue946);
                                 int recoveredValue950 = (int)(recoveredValue946);
                                 recoveredValue160 = recoveredValue947;
                                 recoveredValue161 = recoveredValue948;
                                 recoveredValue162 = recoveredValue949;
                                 recoveredValue163 = recoveredValue950;
                                 continue looprecoveredValue164;
                              } else {
                                 java.awt.Rectangle recoveredValue951 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue952 = ((java.awt.Rectangle)(recoveredValue951)).y;
                                 int recoveredValue953 = (recoveredValue933 - recoveredValue952);
                                 int recoveredValue954 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                 int recoveredValue955 = (recoveredValue953 % recoveredValue954);
                                 if (recoveredValue955 != 0) {
                                    int recoveredValue956 = recoveredValue162 + (1);
                                    byte[] recoveredValue957 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue958 = (byte[])(recoveredValue176);
                                    int recoveredValue959 = (int)(recoveredValue956);
                                    int recoveredValue960 = (int)(recoveredValue956);
                                    recoveredValue160 = recoveredValue957;
                                    recoveredValue161 = recoveredValue958;
                                    recoveredValue162 = recoveredValue959;
                                    recoveredValue163 = recoveredValue960;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Point recoveredValue961 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                    int recoveredValue962 = ((java.awt.Point)(recoveredValue961)).y;
                                    java.awt.Rectangle recoveredValue963 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue964 = ((java.awt.Rectangle)(recoveredValue963)).y;
                                    int recoveredValue965 = (recoveredValue933 - recoveredValue964);
                                    int recoveredValue966 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                    int recoveredValue967 = (recoveredValue965 / recoveredValue966);
                                    int recoveredValue968 = (recoveredValue962 + recoveredValue967);
                                    int recoveredValue969 = recoveredValue968;
                                    if (recoveredValue968 >= recoveredValue10) {
                                       if (recoveredValue969 <= recoveredValue14) {
                                          if (recoveredValue152 == 0) {
                                             int recoveredValue970 = recoveredValue67;
                                             int recoveredValue971 = recoveredValue21;
                                             int recoveredValue973 = (int)(recoveredValue970);
                                             int recoveredValue974 = (int)(recoveredValue971);
                                             int recoveredValue975 = (int)(recoveredValue21);
                                             int recoveredValue1004;
                                             int recoveredValue1005;
                                             loopExitrecoveredValue972: {
                                       looprecoveredValue976: while (true) {
                                                int recoveredValue977 = (recoveredValue21 + recoveredValue25);
                                                if (recoveredValue975 >= recoveredValue977) {
                                                   recoveredValue1004 = (int)(recoveredValue973);
                                       recoveredValue1005 = (int)(recoveredValue974);
                                                   break loopExitrecoveredValue972;
                                                } else {
                                                   int[] recoveredValue979 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue973), (int)(0), (int[])(recoveredValue82));
                                                   if (recoveredValue140 == 0) {
                                                      ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue974), (int)(recoveredValue969), (int[])(recoveredValue82));
                                                      int recoveredValue980 = (recoveredValue973 + recoveredValue71);
                                                      int recoveredValue981 = recoveredValue980;
                                                      int recoveredValue982 = (recoveredValue974 + recoveredValue27);
                                                      int recoveredValue983 = recoveredValue982;
                                                      int recoveredValue984 = (int)(recoveredValue981);
                                                      int recoveredValue985 = (int)(recoveredValue983);
                                                      int recoveredValue986 = (int)(recoveredValue982);
                                                      recoveredValue973 = recoveredValue984;
                                                      recoveredValue974 = recoveredValue985;
                                                      recoveredValue975 = recoveredValue986;
                                                      continue looprecoveredValue976;
                                                   } else {
                                                      int recoveredValue987 = 0;
                                                      int recoveredValue988 = (int)(recoveredValue987);
                                                      int recoveredValue989 = (int)(0);
                                                      looprecoveredValue990: while (true) {
                                                         if (recoveredValue989 >= recoveredValue125) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue974), (int)(recoveredValue969), (int[])(recoveredValue82));
                                                            int recoveredValue991 = (recoveredValue973 + recoveredValue71);
                                                            int recoveredValue992 = recoveredValue991;
                                                            int recoveredValue993 = (recoveredValue974 + recoveredValue27);
                                                            int recoveredValue994 = recoveredValue993;
                                                            int recoveredValue995 = (int)(recoveredValue992);
                                                            int recoveredValue996 = (int)(recoveredValue994);
                                                            int recoveredValue997 = (int)(recoveredValue993);
                                                            recoveredValue973 = recoveredValue995;
                                                            recoveredValue974 = recoveredValue996;
                                                            recoveredValue975 = recoveredValue997;
                                                            continue looprecoveredValue976;
                                                         } else {
                                                            int[] recoveredValue998 = recoveredValue143[recoveredValue988];
                                                            int recoveredValue999 = recoveredValue82[recoveredValue988];
                                                            int recoveredValue1000 = recoveredValue998[recoveredValue999];
                                                            int recoveredValue1001 = recoveredValue988 + (1);
                                                            recoveredValue82[recoveredValue988] = recoveredValue1000;
                                                            int recoveredValue1002 = (int)(recoveredValue1001);
                                                            int recoveredValue1003 = (int)(recoveredValue1001);
                                                            recoveredValue988 = recoveredValue1002;
                                                            recoveredValue989 = recoveredValue1003;
                                                            continue looprecoveredValue990;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             java.awt.image.BufferedImage recoveredValue1006 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue1007 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1006), (int)(recoveredValue21), (int)(recoveredValue969), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1007));
                                             boolean recoveredValue1008 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue1008 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue1009 = recoveredValue162 + (1);
                                             byte[] recoveredValue1010 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue1011 = (byte[])(recoveredValue176);
                                             int recoveredValue1012 = (int)(recoveredValue1009);
                                             int recoveredValue1013 = (int)(recoveredValue1009);
                                             recoveredValue160 = recoveredValue1010;
                                             recoveredValue161 = recoveredValue1011;
                                             recoveredValue162 = recoveredValue1012;
                                             recoveredValue163 = recoveredValue1013;
                                             continue looprecoveredValue164;
                                          } else {
                                             ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue969), (java.awt.image.Raster)(recoveredValue158));
                                             java.awt.image.BufferedImage recoveredValue1014 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue1015 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1014), (int)(recoveredValue21), (int)(recoveredValue969), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1015));
                                             boolean recoveredValue1016 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue1016 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue1017 = recoveredValue162 + (1);
                                             byte[] recoveredValue1018 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue1019 = (byte[])(recoveredValue176);
                                             int recoveredValue1020 = (int)(recoveredValue1017);
                                             int recoveredValue1021 = (int)(recoveredValue1017);
                                             recoveredValue160 = recoveredValue1018;
                                             recoveredValue161 = recoveredValue1019;
                                             recoveredValue162 = recoveredValue1020;
                                             recoveredValue163 = recoveredValue1021;
                                             continue looprecoveredValue164;
                                          }
                                       } else {
                                          java.awt.image.BufferedImage recoveredValue1022 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                          ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1022));
                                          return;
                                       }
                                    } else {
                                       int recoveredValue1023 = recoveredValue162 + (1);
                                       byte[] recoveredValue1024 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue1025 = (byte[])(recoveredValue176);
                                       int recoveredValue1026 = (int)(recoveredValue1023);
                                       int recoveredValue1027 = (int)(recoveredValue1023);
                                       recoveredValue160 = recoveredValue1024;
                                       recoveredValue161 = recoveredValue1025;
                                       recoveredValue162 = recoveredValue1026;
                                       recoveredValue163 = recoveredValue1027;
                                       continue looprecoveredValue164;
                                    }
                                 }
                              }
                           }
                        }
                        }
                        case 4: {
                        com.spire.presentation.packages.sprkjea.spr_u2529__u00AC__uFEFF__u2014_((byte[])(recoveredValue175), (int)(0), (byte[])(recoveredValue176), (int)(0), (int)(recoveredValue49), (int)(recoveredValue44));
                        if (recoveredValue32 >= 16) {
                           int recoveredValue1028 = 0;
                           int recoveredValue1029 = 0;
                           int recoveredValue1030 = (int)(recoveredValue1028);
                           int recoveredValue1031 = (int)(recoveredValue1029);
                           int recoveredValue1032 = (int)(0);
                           looprecoveredValue1033: while (true) {
                              if (recoveredValue1032 >= recoveredValue55) {
                                 int recoveredValue1034 = (recoveredValue162 * arg4);
                                 int recoveredValue1035 = (recoveredValue1034 + arg2);
                                 int recoveredValue1036 = recoveredValue1035;
                                 java.awt.Rectangle recoveredValue1037 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue1038 = ((java.awt.Rectangle)(recoveredValue1037)).y;
                                 if (recoveredValue1035 < recoveredValue1038) {
                                    int recoveredValue1039 = recoveredValue162 + (1);
                                    byte[] recoveredValue1040 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue1041 = (byte[])(recoveredValue176);
                                    int recoveredValue1042 = (int)(recoveredValue1039);
                                    int recoveredValue1043 = (int)(recoveredValue1039);
                                    recoveredValue160 = recoveredValue1040;
                                    recoveredValue161 = recoveredValue1041;
                                    recoveredValue162 = recoveredValue1042;
                                    recoveredValue163 = recoveredValue1043;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Rectangle recoveredValue1044 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue1045 = ((java.awt.Rectangle)(recoveredValue1044)).y;
                                    java.awt.Rectangle recoveredValue1046 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue1047 = ((java.awt.Rectangle)(recoveredValue1046)).height;
                                    int recoveredValue1048 = (recoveredValue1045 + recoveredValue1047);
                                    if (recoveredValue1036 >= recoveredValue1048) {
                                       int recoveredValue1049 = recoveredValue162 + (1);
                                       byte[] recoveredValue1050 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue1051 = (byte[])(recoveredValue176);
                                       int recoveredValue1052 = (int)(recoveredValue1049);
                                       int recoveredValue1053 = (int)(recoveredValue1049);
                                       recoveredValue160 = recoveredValue1050;
                                       recoveredValue161 = recoveredValue1051;
                                       recoveredValue162 = recoveredValue1052;
                                       recoveredValue163 = recoveredValue1053;
                                       continue looprecoveredValue164;
                                    } else {
                                       java.awt.Rectangle recoveredValue1054 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue1055 = ((java.awt.Rectangle)(recoveredValue1054)).y;
                                       int recoveredValue1056 = (recoveredValue1036 - recoveredValue1055);
                                       int recoveredValue1057 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue1058 = (recoveredValue1056 % recoveredValue1057);
                                       if (recoveredValue1058 != 0) {
                                          int recoveredValue1059 = recoveredValue162 + (1);
                                          byte[] recoveredValue1060 = (byte[])(recoveredValue175);
                                          byte[] recoveredValue1061 = (byte[])(recoveredValue176);
                                          int recoveredValue1062 = (int)(recoveredValue1059);
                                          int recoveredValue1063 = (int)(recoveredValue1059);
                                          recoveredValue160 = recoveredValue1060;
                                          recoveredValue161 = recoveredValue1061;
                                          recoveredValue162 = recoveredValue1062;
                                          recoveredValue163 = recoveredValue1063;
                                          continue looprecoveredValue164;
                                       } else {
                                          java.awt.Point recoveredValue1064 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue1065 = ((java.awt.Point)(recoveredValue1064)).y;
                                          java.awt.Rectangle recoveredValue1066 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1067 = ((java.awt.Rectangle)(recoveredValue1066)).y;
                                          int recoveredValue1068 = (recoveredValue1036 - recoveredValue1067);
                                          int recoveredValue1069 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue1070 = (recoveredValue1068 / recoveredValue1069);
                                          int recoveredValue1071 = (recoveredValue1065 + recoveredValue1070);
                                          int recoveredValue1072 = recoveredValue1071;
                                          if (recoveredValue1071 >= recoveredValue10) {
                                             if (recoveredValue1072 <= recoveredValue14) {
                                                if (recoveredValue152 == 0) {
                                                   int recoveredValue1073 = recoveredValue67;
                                                   int recoveredValue1074 = recoveredValue21;
                                                   int recoveredValue1076 = (int)(recoveredValue1073);
                                                   int recoveredValue1077 = (int)(recoveredValue1074);
                                                   int recoveredValue1078 = (int)(recoveredValue21);
                                                   int recoveredValue1107;
                                                   int recoveredValue1108;
                                                   loopExitrecoveredValue1075: {
                                             looprecoveredValue1079: while (true) {
                                                      int recoveredValue1080 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue1078 >= recoveredValue1080) {
                                                         recoveredValue1107 = (int)(recoveredValue1076);
                                             recoveredValue1108 = (int)(recoveredValue1077);
                                                         break loopExitrecoveredValue1075;
                                                      } else {
                                                         int[] recoveredValue1082 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue1076), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1077), (int)(recoveredValue1072), (int[])(recoveredValue82));
                                                            int recoveredValue1083 = (recoveredValue1076 + recoveredValue71);
                                                            int recoveredValue1084 = recoveredValue1083;
                                                            int recoveredValue1085 = (recoveredValue1077 + recoveredValue27);
                                                            int recoveredValue1086 = recoveredValue1085;
                                                            int recoveredValue1087 = (int)(recoveredValue1084);
                                                            int recoveredValue1088 = (int)(recoveredValue1086);
                                                            int recoveredValue1089 = (int)(recoveredValue1085);
                                                            recoveredValue1076 = recoveredValue1087;
                                                            recoveredValue1077 = recoveredValue1088;
                                                            recoveredValue1078 = recoveredValue1089;
                                                            continue looprecoveredValue1079;
                                                         } else {
                                                            int recoveredValue1090 = 0;
                                                            int recoveredValue1091 = (int)(recoveredValue1090);
                                                            int recoveredValue1092 = (int)(0);
                                                            looprecoveredValue1093: while (true) {
                                                               if (recoveredValue1092 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1077), (int)(recoveredValue1072), (int[])(recoveredValue82));
                                                                  int recoveredValue1094 = (recoveredValue1076 + recoveredValue71);
                                                                  int recoveredValue1095 = recoveredValue1094;
                                                                  int recoveredValue1096 = (recoveredValue1077 + recoveredValue27);
                                                                  int recoveredValue1097 = recoveredValue1096;
                                                                  int recoveredValue1098 = (int)(recoveredValue1095);
                                                                  int recoveredValue1099 = (int)(recoveredValue1097);
                                                                  int recoveredValue1100 = (int)(recoveredValue1096);
                                                                  recoveredValue1076 = recoveredValue1098;
                                                                  recoveredValue1077 = recoveredValue1099;
                                                                  recoveredValue1078 = recoveredValue1100;
                                                                  continue looprecoveredValue1079;
                                                               } else {
                                                                  int[] recoveredValue1101 = recoveredValue143[recoveredValue1091];
                                                                  int recoveredValue1102 = recoveredValue82[recoveredValue1091];
                                                                  int recoveredValue1103 = recoveredValue1101[recoveredValue1102];
                                                                  int recoveredValue1104 = recoveredValue1091 + (1);
                                                                  recoveredValue82[recoveredValue1091] = recoveredValue1103;
                                                                  int recoveredValue1105 = (int)(recoveredValue1104);
                                                                  int recoveredValue1106 = (int)(recoveredValue1104);
                                                                  recoveredValue1091 = recoveredValue1105;
                                                                  recoveredValue1092 = recoveredValue1106;
                                                                  continue looprecoveredValue1093;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue1109 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue1110 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1109), (int)(recoveredValue21), (int)(recoveredValue1072), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1110));
                                                   boolean recoveredValue1111 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue1111 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue1112 = recoveredValue162 + (1);
                                                   byte[] recoveredValue1113 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue1114 = (byte[])(recoveredValue176);
                                                   int recoveredValue1115 = (int)(recoveredValue1112);
                                                   int recoveredValue1116 = (int)(recoveredValue1112);
                                                   recoveredValue160 = recoveredValue1113;
                                                   recoveredValue161 = recoveredValue1114;
                                                   recoveredValue162 = recoveredValue1115;
                                                   recoveredValue163 = recoveredValue1116;
                                                   continue looprecoveredValue164;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1072), (java.awt.image.Raster)(recoveredValue158));
                                                   java.awt.image.BufferedImage recoveredValue1117 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue1118 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1117), (int)(recoveredValue21), (int)(recoveredValue1072), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1118));
                                                   boolean recoveredValue1119 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue1119 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue1120 = recoveredValue162 + (1);
                                                   byte[] recoveredValue1121 = (byte[])(recoveredValue175);
                                                   byte[] recoveredValue1122 = (byte[])(recoveredValue176);
                                                   int recoveredValue1123 = (int)(recoveredValue1120);
                                                   int recoveredValue1124 = (int)(recoveredValue1120);
                                                   recoveredValue160 = recoveredValue1121;
                                                   recoveredValue161 = recoveredValue1122;
                                                   recoveredValue162 = recoveredValue1123;
                                                   recoveredValue163 = recoveredValue1124;
                                                   continue looprecoveredValue164;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue1125 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1125));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue1126 = recoveredValue162 + (1);
                                             byte[] recoveredValue1127 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue1128 = (byte[])(recoveredValue176);
                                             int recoveredValue1129 = (int)(recoveredValue1126);
                                             int recoveredValue1130 = (int)(recoveredValue1126);
                                             recoveredValue160 = recoveredValue1127;
                                             recoveredValue161 = recoveredValue1128;
                                             recoveredValue162 = recoveredValue1129;
                                             recoveredValue163 = recoveredValue1130;
                                             continue looprecoveredValue164;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue1131 = recoveredValue175[recoveredValue1030];
                                 int recoveredValue1132 = (recoveredValue1131 << 8);
                                 int recoveredValue1133 = (recoveredValue1030 + 1);
                                 byte recoveredValue1134 = recoveredValue175[recoveredValue1133];
                                 int recoveredValue1135 = (recoveredValue1134 & 255);
                                 int recoveredValue1136 = (recoveredValue1132 | recoveredValue1135);
                                 short recoveredValue1137 = (short)(recoveredValue1136);
                                 int recoveredValue1138 = recoveredValue1030 + (2);
                                 recoveredValue96[recoveredValue1031] = recoveredValue1137;
                                 int recoveredValue1139 = recoveredValue1031 + (1);
                                 int recoveredValue1140 = (int)(recoveredValue1138);
                                 int recoveredValue1141 = (int)(recoveredValue1139);
                                 int recoveredValue1142 = (int)(recoveredValue1139);
                                 recoveredValue1030 = recoveredValue1140;
                                 recoveredValue1031 = recoveredValue1141;
                                 recoveredValue1032 = recoveredValue1142;
                                 continue looprecoveredValue1033;
                              }
                           }
                        } else {
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue175), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                           int recoveredValue1143 = (recoveredValue162 * arg4);
                           int recoveredValue1144 = (recoveredValue1143 + arg2);
                           int recoveredValue1145 = recoveredValue1144;
                           java.awt.Rectangle recoveredValue1146 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                           int recoveredValue1147 = ((java.awt.Rectangle)(recoveredValue1146)).y;
                           if (recoveredValue1144 < recoveredValue1147) {
                              int recoveredValue1148 = recoveredValue162 + (1);
                              byte[] recoveredValue1149 = (byte[])(recoveredValue175);
                              byte[] recoveredValue1150 = (byte[])(recoveredValue176);
                              int recoveredValue1151 = (int)(recoveredValue1148);
                              int recoveredValue1152 = (int)(recoveredValue1148);
                              recoveredValue160 = recoveredValue1149;
                              recoveredValue161 = recoveredValue1150;
                              recoveredValue162 = recoveredValue1151;
                              recoveredValue163 = recoveredValue1152;
                              continue looprecoveredValue164;
                           } else {
                              java.awt.Rectangle recoveredValue1153 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue1154 = ((java.awt.Rectangle)(recoveredValue1153)).y;
                              java.awt.Rectangle recoveredValue1155 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                              int recoveredValue1156 = ((java.awt.Rectangle)(recoveredValue1155)).height;
                              int recoveredValue1157 = (recoveredValue1154 + recoveredValue1156);
                              if (recoveredValue1145 >= recoveredValue1157) {
                                 int recoveredValue1158 = recoveredValue162 + (1);
                                 byte[] recoveredValue1159 = (byte[])(recoveredValue175);
                                 byte[] recoveredValue1160 = (byte[])(recoveredValue176);
                                 int recoveredValue1161 = (int)(recoveredValue1158);
                                 int recoveredValue1162 = (int)(recoveredValue1158);
                                 recoveredValue160 = recoveredValue1159;
                                 recoveredValue161 = recoveredValue1160;
                                 recoveredValue162 = recoveredValue1161;
                                 recoveredValue163 = recoveredValue1162;
                                 continue looprecoveredValue164;
                              } else {
                                 java.awt.Rectangle recoveredValue1163 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue1164 = ((java.awt.Rectangle)(recoveredValue1163)).y;
                                 int recoveredValue1165 = (recoveredValue1145 - recoveredValue1164);
                                 int recoveredValue1166 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                 int recoveredValue1167 = (recoveredValue1165 % recoveredValue1166);
                                 if (recoveredValue1167 != 0) {
                                    int recoveredValue1168 = recoveredValue162 + (1);
                                    byte[] recoveredValue1169 = (byte[])(recoveredValue175);
                                    byte[] recoveredValue1170 = (byte[])(recoveredValue176);
                                    int recoveredValue1171 = (int)(recoveredValue1168);
                                    int recoveredValue1172 = (int)(recoveredValue1168);
                                    recoveredValue160 = recoveredValue1169;
                                    recoveredValue161 = recoveredValue1170;
                                    recoveredValue162 = recoveredValue1171;
                                    recoveredValue163 = recoveredValue1172;
                                    continue looprecoveredValue164;
                                 } else {
                                    java.awt.Point recoveredValue1173 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                    int recoveredValue1174 = ((java.awt.Point)(recoveredValue1173)).y;
                                    java.awt.Rectangle recoveredValue1175 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue1176 = ((java.awt.Rectangle)(recoveredValue1175)).y;
                                    int recoveredValue1177 = (recoveredValue1145 - recoveredValue1176);
                                    int recoveredValue1178 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                    int recoveredValue1179 = (recoveredValue1177 / recoveredValue1178);
                                    int recoveredValue1180 = (recoveredValue1174 + recoveredValue1179);
                                    int recoveredValue1181 = recoveredValue1180;
                                    if (recoveredValue1180 >= recoveredValue10) {
                                       if (recoveredValue1181 <= recoveredValue14) {
                                          if (recoveredValue152 == 0) {
                                             int recoveredValue1182 = recoveredValue67;
                                             int recoveredValue1183 = recoveredValue21;
                                             int recoveredValue1185 = (int)(recoveredValue1182);
                                             int recoveredValue1186 = (int)(recoveredValue1183);
                                             int recoveredValue1187 = (int)(recoveredValue21);
                                             int recoveredValue1216;
                                             int recoveredValue1217;
                                             loopExitrecoveredValue1184: {
                                       looprecoveredValue1188: while (true) {
                                                int recoveredValue1189 = (recoveredValue21 + recoveredValue25);
                                                if (recoveredValue1187 >= recoveredValue1189) {
                                                   recoveredValue1216 = (int)(recoveredValue1185);
                                       recoveredValue1217 = (int)(recoveredValue1186);
                                                   break loopExitrecoveredValue1184;
                                                } else {
                                                   int[] recoveredValue1191 = ((java.awt.image.WritableRaster)(recoveredValue158)).getPixel((int)(recoveredValue1185), (int)(0), (int[])(recoveredValue82));
                                                   if (recoveredValue140 == 0) {
                                                      ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1186), (int)(recoveredValue1181), (int[])(recoveredValue82));
                                                      int recoveredValue1192 = (recoveredValue1185 + recoveredValue71);
                                                      int recoveredValue1193 = recoveredValue1192;
                                                      int recoveredValue1194 = (recoveredValue1186 + recoveredValue27);
                                                      int recoveredValue1195 = recoveredValue1194;
                                                      int recoveredValue1196 = (int)(recoveredValue1193);
                                                      int recoveredValue1197 = (int)(recoveredValue1195);
                                                      int recoveredValue1198 = (int)(recoveredValue1194);
                                                      recoveredValue1185 = recoveredValue1196;
                                                      recoveredValue1186 = recoveredValue1197;
                                                      recoveredValue1187 = recoveredValue1198;
                                                      continue looprecoveredValue1188;
                                                   } else {
                                                      int recoveredValue1199 = 0;
                                                      int recoveredValue1200 = (int)(recoveredValue1199);
                                                      int recoveredValue1201 = (int)(0);
                                                      looprecoveredValue1202: while (true) {
                                                         if (recoveredValue1201 >= recoveredValue125) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1186), (int)(recoveredValue1181), (int[])(recoveredValue82));
                                                            int recoveredValue1203 = (recoveredValue1185 + recoveredValue71);
                                                            int recoveredValue1204 = recoveredValue1203;
                                                            int recoveredValue1205 = (recoveredValue1186 + recoveredValue27);
                                                            int recoveredValue1206 = recoveredValue1205;
                                                            int recoveredValue1207 = (int)(recoveredValue1204);
                                                            int recoveredValue1208 = (int)(recoveredValue1206);
                                                            int recoveredValue1209 = (int)(recoveredValue1205);
                                                            recoveredValue1185 = recoveredValue1207;
                                                            recoveredValue1186 = recoveredValue1208;
                                                            recoveredValue1187 = recoveredValue1209;
                                                            continue looprecoveredValue1188;
                                                         } else {
                                                            int[] recoveredValue1210 = recoveredValue143[recoveredValue1200];
                                                            int recoveredValue1211 = recoveredValue82[recoveredValue1200];
                                                            int recoveredValue1212 = recoveredValue1210[recoveredValue1211];
                                                            int recoveredValue1213 = recoveredValue1200 + (1);
                                                            recoveredValue82[recoveredValue1200] = recoveredValue1212;
                                                            int recoveredValue1214 = (int)(recoveredValue1213);
                                                            int recoveredValue1215 = (int)(recoveredValue1213);
                                                            recoveredValue1200 = recoveredValue1214;
                                                            recoveredValue1201 = recoveredValue1215;
                                                            continue looprecoveredValue1202;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             java.awt.image.BufferedImage recoveredValue1218 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue1219 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1218), (int)(recoveredValue21), (int)(recoveredValue1181), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1219));
                                             boolean recoveredValue1220 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue1220 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue1221 = recoveredValue162 + (1);
                                             byte[] recoveredValue1222 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue1223 = (byte[])(recoveredValue176);
                                             int recoveredValue1224 = (int)(recoveredValue1221);
                                             int recoveredValue1225 = (int)(recoveredValue1221);
                                             recoveredValue160 = recoveredValue1222;
                                             recoveredValue161 = recoveredValue1223;
                                             recoveredValue162 = recoveredValue1224;
                                             recoveredValue163 = recoveredValue1225;
                                             continue looprecoveredValue164;
                                          } else {
                                             ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1181), (java.awt.image.Raster)(recoveredValue158));
                                             java.awt.image.BufferedImage recoveredValue1226 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                             int[] recoveredValue1227 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                             ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1226), (int)(recoveredValue21), (int)(recoveredValue1181), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1227));
                                             boolean recoveredValue1228 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                             if (!((recoveredValue1228 ? 1 : 0) == 0)) {
                                                return;
                                             }
                                             int recoveredValue1229 = recoveredValue162 + (1);
                                             byte[] recoveredValue1230 = (byte[])(recoveredValue175);
                                             byte[] recoveredValue1231 = (byte[])(recoveredValue176);
                                             int recoveredValue1232 = (int)(recoveredValue1229);
                                             int recoveredValue1233 = (int)(recoveredValue1229);
                                             recoveredValue160 = recoveredValue1230;
                                             recoveredValue161 = recoveredValue1231;
                                             recoveredValue162 = recoveredValue1232;
                                             recoveredValue163 = recoveredValue1233;
                                             continue looprecoveredValue164;
                                          }
                                       } else {
                                          java.awt.image.BufferedImage recoveredValue1234 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                          ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1234));
                                          return;
                                       }
                                    } else {
                                       int recoveredValue1235 = recoveredValue162 + (1);
                                       byte[] recoveredValue1236 = (byte[])(recoveredValue175);
                                       byte[] recoveredValue1237 = (byte[])(recoveredValue176);
                                       int recoveredValue1238 = (int)(recoveredValue1235);
                                       int recoveredValue1239 = (int)(recoveredValue1235);
                                       recoveredValue160 = recoveredValue1236;
                                       recoveredValue161 = recoveredValue1237;
                                       recoveredValue162 = recoveredValue1238;
                                       recoveredValue163 = recoveredValue1239;
                                       continue looprecoveredValue164;
                                    }
                                 }
                              }
                           }
                        }
                        }
                        default: {
                        javax.imageio.IIOException recoveredValue1251 = new javax.imageio.IIOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(("(O\u0016O\u0012V\u0013\u0001\u000fN\n\u0001\u001bH\u0011U\u0018S]U\u0004Q\u0018\u0001U\u001c]"))))))))).append((int)(recoveredValue168))))).append((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("*\u0004"))))))))).toString())));
                        throw recoveredValue1251;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue1252 = (1 << recoveredValue32);
               int recoveredValue1253 = (recoveredValue1252 - 1);
               int recoveredValue1254 = recoveredValue1253;
               int recoveredValue1255 = (recoveredValue1253 / 2);
               int recoveredValue1256 = recoveredValue1255;
               int[][] recoveredValue1257 = new int[recoveredValue125][];
               int[][] recoveredValue1258 = recoveredValue1257;
               int recoveredValue1259 = 0;
               int recoveredValue1260 = (int)(recoveredValue1259);
               int recoveredValue1261 = (int)(0);
               looprecoveredValue1262: while (true) {
                  if (recoveredValue1261 >= recoveredValue125) {
                     int recoveredValue1270;
                     joinrecoveredValue1263: {
               if (recoveredValue71 != 1) {
                        recoveredValue1270 = (int)(0);
                        break joinrecoveredValue1263;
                     } else {
                        if (recoveredValue27 != 1) {
                           recoveredValue1270 = (int)(0);
                           break joinrecoveredValue1263;
                        } else {
                           if (recoveredValue140 != 0) {
                              recoveredValue1270 = (int)(0);
                              break joinrecoveredValue1263;
                           } else {
                              boolean recoveredValue1267 = ((java.lang.Object)(recoveredValue119) instanceof sun.awt.image.ByteInterleavedRaster);
                              if ((recoveredValue1267 ? 1 : 0) == 0) {
                                 recoveredValue1270 = (int)(0);
                                 break joinrecoveredValue1263;
                              } else {
                                 recoveredValue1270 = (int)(1);
                                 break joinrecoveredValue1263;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue1271 = recoveredValue1270;
                     java.awt.image.WritableRaster recoveredValue1277;
                     joinrecoveredValue1272: {
               if (recoveredValue1271 == 0) {
                        recoveredValue1277 = (java.awt.image.WritableRaster)(recoveredValue109);
                        break joinrecoveredValue1272;
                     } else {
                        java.awt.image.WritableRaster recoveredValue1274 = ((java.awt.image.WritableRaster)(recoveredValue109)).createWritableChild((int)(recoveredValue67), (int)(0), (int)(recoveredValue25), (int)(1), (int)(0), (int)(0), (int[])(null));
                        java.awt.image.WritableRaster recoveredValue1275 = recoveredValue1274;
                        recoveredValue1277 = (java.awt.image.WritableRaster)(recoveredValue1275);
                        break joinrecoveredValue1272;
                     }
                     }
                     int recoveredValue1278 = 0;
                     byte[] recoveredValue1279 = (byte[])(recoveredValue75);
                     byte[] recoveredValue1280 = (byte[])(recoveredValue77);
                     int recoveredValue1281 = (int)(recoveredValue1278);
                     int recoveredValue1282 = (int)(0);
                     looprecoveredValue1283: while (true) {
                        if (recoveredValue1282 >= arg6) {
                           java.awt.image.BufferedImage recoveredValue1284 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1284));
                           return;
                        } else {
                           this.spr_u2507__u00A9__uFEFF__u2014_((int)(arg5));
                           java.io.DataInputStream recoveredValue1285 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2327_;
                           int recoveredValue1286 = ((java.io.DataInputStream)(recoveredValue1285)).read();
                           int recoveredValue1287 = recoveredValue1286;
                           byte[] recoveredValue1294;
                           byte[] recoveredValue1295;
                           tryExitrecoveredValue1288: {
                     try {
                              byte[] recoveredValue1289 = recoveredValue1279;
                              byte[] recoveredValue1290 = recoveredValue1280;
                              java.io.DataInputStream recoveredValue1291 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2327_;
                              ((java.io.DataInputStream)(recoveredValue1291)).readFully((byte[])(recoveredValue1290), (int)(0), (int)(recoveredValue49));
                              recoveredValue1294 = (byte[])(recoveredValue1290);
                     recoveredValue1295 = (byte[])(recoveredValue1289);
                              break tryExitrecoveredValue1288;
                           } catch (java.util.zip.ZipException recoveredValue1293) {
                              throw recoveredValue1293;
                           }
                           }
                           switch ((int)(recoveredValue1287)) {
                              case 0: {
                              if (recoveredValue32 >= 16) {
                                 int recoveredValue1296 = 0;
                                 int recoveredValue1297 = 0;
                                 int recoveredValue1298 = (int)(recoveredValue1296);
                                 int recoveredValue1299 = (int)(recoveredValue1297);
                                 int recoveredValue1300 = (int)(0);
                                 looprecoveredValue1301: while (true) {
                                    if (recoveredValue1300 >= recoveredValue55) {
                                       int recoveredValue1302 = (recoveredValue1281 * arg4);
                                       int recoveredValue1303 = (recoveredValue1302 + arg2);
                                       int recoveredValue1304 = recoveredValue1303;
                                       java.awt.Rectangle recoveredValue1305 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue1306 = ((java.awt.Rectangle)(recoveredValue1305)).y;
                                       if (recoveredValue1303 < recoveredValue1306) {
                                          int recoveredValue1307 = recoveredValue1281 + (1);
                                          byte[] recoveredValue1308 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue1309 = (byte[])(recoveredValue1295);
                                          int recoveredValue1310 = (int)(recoveredValue1307);
                                          int recoveredValue1311 = (int)(recoveredValue1307);
                                          recoveredValue1279 = recoveredValue1308;
                                          recoveredValue1280 = recoveredValue1309;
                                          recoveredValue1281 = recoveredValue1310;
                                          recoveredValue1282 = recoveredValue1311;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Rectangle recoveredValue1312 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1313 = ((java.awt.Rectangle)(recoveredValue1312)).y;
                                          java.awt.Rectangle recoveredValue1314 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1315 = ((java.awt.Rectangle)(recoveredValue1314)).height;
                                          int recoveredValue1316 = (recoveredValue1313 + recoveredValue1315);
                                          if (recoveredValue1304 >= recoveredValue1316) {
                                             int recoveredValue1317 = recoveredValue1281 + (1);
                                             byte[] recoveredValue1318 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue1319 = (byte[])(recoveredValue1295);
                                             int recoveredValue1320 = (int)(recoveredValue1317);
                                             int recoveredValue1321 = (int)(recoveredValue1317);
                                             recoveredValue1279 = recoveredValue1318;
                                             recoveredValue1280 = recoveredValue1319;
                                             recoveredValue1281 = recoveredValue1320;
                                             recoveredValue1282 = recoveredValue1321;
                                             continue looprecoveredValue1283;
                                          } else {
                                             java.awt.Rectangle recoveredValue1322 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                             int recoveredValue1323 = ((java.awt.Rectangle)(recoveredValue1322)).y;
                                             int recoveredValue1324 = (recoveredValue1304 - recoveredValue1323);
                                             int recoveredValue1325 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                             int recoveredValue1326 = (recoveredValue1324 % recoveredValue1325);
                                             if (recoveredValue1326 != 0) {
                                                int recoveredValue1327 = recoveredValue1281 + (1);
                                                byte[] recoveredValue1328 = (byte[])(recoveredValue1294);
                                                byte[] recoveredValue1329 = (byte[])(recoveredValue1295);
                                                int recoveredValue1330 = (int)(recoveredValue1327);
                                                int recoveredValue1331 = (int)(recoveredValue1327);
                                                recoveredValue1279 = recoveredValue1328;
                                                recoveredValue1280 = recoveredValue1329;
                                                recoveredValue1281 = recoveredValue1330;
                                                recoveredValue1282 = recoveredValue1331;
                                                continue looprecoveredValue1283;
                                             } else {
                                                java.awt.Point recoveredValue1332 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                                int recoveredValue1333 = ((java.awt.Point)(recoveredValue1332)).y;
                                                java.awt.Rectangle recoveredValue1334 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue1335 = ((java.awt.Rectangle)(recoveredValue1334)).y;
                                                int recoveredValue1336 = (recoveredValue1304 - recoveredValue1335);
                                                int recoveredValue1337 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                int recoveredValue1338 = (recoveredValue1336 / recoveredValue1337);
                                                int recoveredValue1339 = (recoveredValue1333 + recoveredValue1338);
                                                int recoveredValue1340 = recoveredValue1339;
                                                if (recoveredValue1339 >= recoveredValue10) {
                                                   if (recoveredValue1340 <= recoveredValue14) {
                                                      if (recoveredValue1271 == 0) {
                                                         int recoveredValue1341 = recoveredValue67;
                                                         int recoveredValue1342 = recoveredValue21;
                                                         int recoveredValue1344 = (int)(recoveredValue1341);
                                                         int recoveredValue1345 = (int)(recoveredValue1342);
                                                         int recoveredValue1346 = (int)(recoveredValue21);
                                                         int recoveredValue1375;
                                                         int recoveredValue1376;
                                                         loopExitrecoveredValue1343: {
                                                   looprecoveredValue1347: while (true) {
                                                            int recoveredValue1348 = (recoveredValue21 + recoveredValue25);
                                                            if (recoveredValue1346 >= recoveredValue1348) {
                                                               recoveredValue1375 = (int)(recoveredValue1344);
                                                   recoveredValue1376 = (int)(recoveredValue1345);
                                                               break loopExitrecoveredValue1343;
                                                            } else {
                                                               int[] recoveredValue1350 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue1344), (int)(0), (int[])(recoveredValue82));
                                                               if (recoveredValue140 == 0) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1345), (int)(recoveredValue1340), (int[])(recoveredValue82));
                                                                  int recoveredValue1351 = (recoveredValue1344 + recoveredValue71);
                                                                  int recoveredValue1352 = recoveredValue1351;
                                                                  int recoveredValue1353 = (recoveredValue1345 + recoveredValue27);
                                                                  int recoveredValue1354 = recoveredValue1353;
                                                                  int recoveredValue1355 = (int)(recoveredValue1352);
                                                                  int recoveredValue1356 = (int)(recoveredValue1354);
                                                                  int recoveredValue1357 = (int)(recoveredValue1353);
                                                                  recoveredValue1344 = recoveredValue1355;
                                                                  recoveredValue1345 = recoveredValue1356;
                                                                  recoveredValue1346 = recoveredValue1357;
                                                                  continue looprecoveredValue1347;
                                                               } else {
                                                                  int recoveredValue1358 = 0;
                                                                  int recoveredValue1359 = (int)(recoveredValue1358);
                                                                  int recoveredValue1360 = (int)(0);
                                                                  looprecoveredValue1361: while (true) {
                                                                     if (recoveredValue1360 >= recoveredValue125) {
                                                                        ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1345), (int)(recoveredValue1340), (int[])(recoveredValue82));
                                                                        int recoveredValue1362 = (recoveredValue1344 + recoveredValue71);
                                                                        int recoveredValue1363 = recoveredValue1362;
                                                                        int recoveredValue1364 = (recoveredValue1345 + recoveredValue27);
                                                                        int recoveredValue1365 = recoveredValue1364;
                                                                        int recoveredValue1366 = (int)(recoveredValue1363);
                                                                        int recoveredValue1367 = (int)(recoveredValue1365);
                                                                        int recoveredValue1368 = (int)(recoveredValue1364);
                                                                        recoveredValue1344 = recoveredValue1366;
                                                                        recoveredValue1345 = recoveredValue1367;
                                                                        recoveredValue1346 = recoveredValue1368;
                                                                        continue looprecoveredValue1347;
                                                                     } else {
                                                                        int[] recoveredValue1369 = recoveredValue1258[recoveredValue1359];
                                                                        int recoveredValue1370 = recoveredValue82[recoveredValue1359];
                                                                        int recoveredValue1371 = recoveredValue1369[recoveredValue1370];
                                                                        int recoveredValue1372 = recoveredValue1359 + (1);
                                                                        recoveredValue82[recoveredValue1359] = recoveredValue1371;
                                                                        int recoveredValue1373 = (int)(recoveredValue1372);
                                                                        int recoveredValue1374 = (int)(recoveredValue1372);
                                                                        recoveredValue1359 = recoveredValue1373;
                                                                        recoveredValue1360 = recoveredValue1374;
                                                                        continue looprecoveredValue1361;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                         }
                                                         java.awt.image.BufferedImage recoveredValue1377 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue1378 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1377), (int)(recoveredValue21), (int)(recoveredValue1340), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1378));
                                                         boolean recoveredValue1379 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue1379 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue1380 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue1381 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue1382 = (byte[])(recoveredValue1295);
                                                         int recoveredValue1383 = (int)(recoveredValue1380);
                                                         int recoveredValue1384 = (int)(recoveredValue1380);
                                                         recoveredValue1279 = recoveredValue1381;
                                                         recoveredValue1280 = recoveredValue1382;
                                                         recoveredValue1281 = recoveredValue1383;
                                                         recoveredValue1282 = recoveredValue1384;
                                                         continue looprecoveredValue1283;
                                                      } else {
                                                         ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1340), (java.awt.image.Raster)(recoveredValue1277));
                                                         java.awt.image.BufferedImage recoveredValue1385 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue1386 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1385), (int)(recoveredValue21), (int)(recoveredValue1340), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1386));
                                                         boolean recoveredValue1387 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue1387 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue1388 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue1389 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue1390 = (byte[])(recoveredValue1295);
                                                         int recoveredValue1391 = (int)(recoveredValue1388);
                                                         int recoveredValue1392 = (int)(recoveredValue1388);
                                                         recoveredValue1279 = recoveredValue1389;
                                                         recoveredValue1280 = recoveredValue1390;
                                                         recoveredValue1281 = recoveredValue1391;
                                                         recoveredValue1282 = recoveredValue1392;
                                                         continue looprecoveredValue1283;
                                                      }
                                                   } else {
                                                      java.awt.image.BufferedImage recoveredValue1393 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                      ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1393));
                                                      return;
                                                   }
                                                } else {
                                                   int recoveredValue1394 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1395 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1396 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1397 = (int)(recoveredValue1394);
                                                   int recoveredValue1398 = (int)(recoveredValue1394);
                                                   recoveredValue1279 = recoveredValue1395;
                                                   recoveredValue1280 = recoveredValue1396;
                                                   recoveredValue1281 = recoveredValue1397;
                                                   recoveredValue1282 = recoveredValue1398;
                                                   continue looprecoveredValue1283;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       byte recoveredValue1399 = recoveredValue1294[recoveredValue1298];
                                       int recoveredValue1400 = (recoveredValue1399 << 8);
                                       int recoveredValue1401 = (recoveredValue1298 + 1);
                                       byte recoveredValue1402 = recoveredValue1294[recoveredValue1401];
                                       int recoveredValue1403 = (recoveredValue1402 & 255);
                                       int recoveredValue1404 = (recoveredValue1400 | recoveredValue1403);
                                       short recoveredValue1405 = (short)(recoveredValue1404);
                                       int recoveredValue1406 = recoveredValue1298 + (2);
                                       recoveredValue96[recoveredValue1299] = recoveredValue1405;
                                       int recoveredValue1407 = recoveredValue1299 + (1);
                                       int recoveredValue1408 = (int)(recoveredValue1406);
                                       int recoveredValue1409 = (int)(recoveredValue1407);
                                       int recoveredValue1410 = (int)(recoveredValue1407);
                                       recoveredValue1298 = recoveredValue1408;
                                       recoveredValue1299 = recoveredValue1409;
                                       recoveredValue1300 = recoveredValue1410;
                                       continue looprecoveredValue1301;
                                    }
                                 }
                              } else {
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue1294), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                                 int recoveredValue1411 = (recoveredValue1281 * arg4);
                                 int recoveredValue1412 = (recoveredValue1411 + arg2);
                                 int recoveredValue1413 = recoveredValue1412;
                                 java.awt.Rectangle recoveredValue1414 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue1415 = ((java.awt.Rectangle)(recoveredValue1414)).y;
                                 if (recoveredValue1412 < recoveredValue1415) {
                                    int recoveredValue1416 = recoveredValue1281 + (1);
                                    byte[] recoveredValue1417 = (byte[])(recoveredValue1294);
                                    byte[] recoveredValue1418 = (byte[])(recoveredValue1295);
                                    int recoveredValue1419 = (int)(recoveredValue1416);
                                    int recoveredValue1420 = (int)(recoveredValue1416);
                                    recoveredValue1279 = recoveredValue1417;
                                    recoveredValue1280 = recoveredValue1418;
                                    recoveredValue1281 = recoveredValue1419;
                                    recoveredValue1282 = recoveredValue1420;
                                    continue looprecoveredValue1283;
                                 } else {
                                    java.awt.Rectangle recoveredValue1421 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue1422 = ((java.awt.Rectangle)(recoveredValue1421)).y;
                                    java.awt.Rectangle recoveredValue1423 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue1424 = ((java.awt.Rectangle)(recoveredValue1423)).height;
                                    int recoveredValue1425 = (recoveredValue1422 + recoveredValue1424);
                                    if (recoveredValue1413 >= recoveredValue1425) {
                                       int recoveredValue1426 = recoveredValue1281 + (1);
                                       byte[] recoveredValue1427 = (byte[])(recoveredValue1294);
                                       byte[] recoveredValue1428 = (byte[])(recoveredValue1295);
                                       int recoveredValue1429 = (int)(recoveredValue1426);
                                       int recoveredValue1430 = (int)(recoveredValue1426);
                                       recoveredValue1279 = recoveredValue1427;
                                       recoveredValue1280 = recoveredValue1428;
                                       recoveredValue1281 = recoveredValue1429;
                                       recoveredValue1282 = recoveredValue1430;
                                       continue looprecoveredValue1283;
                                    } else {
                                       java.awt.Rectangle recoveredValue1431 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue1432 = ((java.awt.Rectangle)(recoveredValue1431)).y;
                                       int recoveredValue1433 = (recoveredValue1413 - recoveredValue1432);
                                       int recoveredValue1434 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue1435 = (recoveredValue1433 % recoveredValue1434);
                                       if (recoveredValue1435 != 0) {
                                          int recoveredValue1436 = recoveredValue1281 + (1);
                                          byte[] recoveredValue1437 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue1438 = (byte[])(recoveredValue1295);
                                          int recoveredValue1439 = (int)(recoveredValue1436);
                                          int recoveredValue1440 = (int)(recoveredValue1436);
                                          recoveredValue1279 = recoveredValue1437;
                                          recoveredValue1280 = recoveredValue1438;
                                          recoveredValue1281 = recoveredValue1439;
                                          recoveredValue1282 = recoveredValue1440;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Point recoveredValue1441 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue1442 = ((java.awt.Point)(recoveredValue1441)).y;
                                          java.awt.Rectangle recoveredValue1443 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1444 = ((java.awt.Rectangle)(recoveredValue1443)).y;
                                          int recoveredValue1445 = (recoveredValue1413 - recoveredValue1444);
                                          int recoveredValue1446 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue1447 = (recoveredValue1445 / recoveredValue1446);
                                          int recoveredValue1448 = (recoveredValue1442 + recoveredValue1447);
                                          int recoveredValue1449 = recoveredValue1448;
                                          if (recoveredValue1448 >= recoveredValue10) {
                                             if (recoveredValue1449 <= recoveredValue14) {
                                                if (recoveredValue1271 == 0) {
                                                   int recoveredValue1450 = recoveredValue67;
                                                   int recoveredValue1451 = recoveredValue21;
                                                   int recoveredValue1453 = (int)(recoveredValue1450);
                                                   int recoveredValue1454 = (int)(recoveredValue1451);
                                                   int recoveredValue1455 = (int)(recoveredValue21);
                                                   int recoveredValue1484;
                                                   int recoveredValue1485;
                                                   loopExitrecoveredValue1452: {
                                             looprecoveredValue1456: while (true) {
                                                      int recoveredValue1457 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue1455 >= recoveredValue1457) {
                                                         recoveredValue1484 = (int)(recoveredValue1453);
                                             recoveredValue1485 = (int)(recoveredValue1454);
                                                         break loopExitrecoveredValue1452;
                                                      } else {
                                                         int[] recoveredValue1459 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue1453), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1454), (int)(recoveredValue1449), (int[])(recoveredValue82));
                                                            int recoveredValue1460 = (recoveredValue1453 + recoveredValue71);
                                                            int recoveredValue1461 = recoveredValue1460;
                                                            int recoveredValue1462 = (recoveredValue1454 + recoveredValue27);
                                                            int recoveredValue1463 = recoveredValue1462;
                                                            int recoveredValue1464 = (int)(recoveredValue1461);
                                                            int recoveredValue1465 = (int)(recoveredValue1463);
                                                            int recoveredValue1466 = (int)(recoveredValue1462);
                                                            recoveredValue1453 = recoveredValue1464;
                                                            recoveredValue1454 = recoveredValue1465;
                                                            recoveredValue1455 = recoveredValue1466;
                                                            continue looprecoveredValue1456;
                                                         } else {
                                                            int recoveredValue1467 = 0;
                                                            int recoveredValue1468 = (int)(recoveredValue1467);
                                                            int recoveredValue1469 = (int)(0);
                                                            looprecoveredValue1470: while (true) {
                                                               if (recoveredValue1469 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1454), (int)(recoveredValue1449), (int[])(recoveredValue82));
                                                                  int recoveredValue1471 = (recoveredValue1453 + recoveredValue71);
                                                                  int recoveredValue1472 = recoveredValue1471;
                                                                  int recoveredValue1473 = (recoveredValue1454 + recoveredValue27);
                                                                  int recoveredValue1474 = recoveredValue1473;
                                                                  int recoveredValue1475 = (int)(recoveredValue1472);
                                                                  int recoveredValue1476 = (int)(recoveredValue1474);
                                                                  int recoveredValue1477 = (int)(recoveredValue1473);
                                                                  recoveredValue1453 = recoveredValue1475;
                                                                  recoveredValue1454 = recoveredValue1476;
                                                                  recoveredValue1455 = recoveredValue1477;
                                                                  continue looprecoveredValue1456;
                                                               } else {
                                                                  int[] recoveredValue1478 = recoveredValue1258[recoveredValue1468];
                                                                  int recoveredValue1479 = recoveredValue82[recoveredValue1468];
                                                                  int recoveredValue1480 = recoveredValue1478[recoveredValue1479];
                                                                  int recoveredValue1481 = recoveredValue1468 + (1);
                                                                  recoveredValue82[recoveredValue1468] = recoveredValue1480;
                                                                  int recoveredValue1482 = (int)(recoveredValue1481);
                                                                  int recoveredValue1483 = (int)(recoveredValue1481);
                                                                  recoveredValue1468 = recoveredValue1482;
                                                                  recoveredValue1469 = recoveredValue1483;
                                                                  continue looprecoveredValue1470;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue1486 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue1487 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1486), (int)(recoveredValue21), (int)(recoveredValue1449), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1487));
                                                   boolean recoveredValue1488 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue1488 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue1489 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1490 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1491 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1492 = (int)(recoveredValue1489);
                                                   int recoveredValue1493 = (int)(recoveredValue1489);
                                                   recoveredValue1279 = recoveredValue1490;
                                                   recoveredValue1280 = recoveredValue1491;
                                                   recoveredValue1281 = recoveredValue1492;
                                                   recoveredValue1282 = recoveredValue1493;
                                                   continue looprecoveredValue1283;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1449), (java.awt.image.Raster)(recoveredValue1277));
                                                   java.awt.image.BufferedImage recoveredValue1494 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue1495 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1494), (int)(recoveredValue21), (int)(recoveredValue1449), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1495));
                                                   boolean recoveredValue1496 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue1496 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue1497 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1498 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1499 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1500 = (int)(recoveredValue1497);
                                                   int recoveredValue1501 = (int)(recoveredValue1497);
                                                   recoveredValue1279 = recoveredValue1498;
                                                   recoveredValue1280 = recoveredValue1499;
                                                   recoveredValue1281 = recoveredValue1500;
                                                   recoveredValue1282 = recoveredValue1501;
                                                   continue looprecoveredValue1283;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue1502 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1502));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue1503 = recoveredValue1281 + (1);
                                             byte[] recoveredValue1504 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue1505 = (byte[])(recoveredValue1295);
                                             int recoveredValue1506 = (int)(recoveredValue1503);
                                             int recoveredValue1507 = (int)(recoveredValue1503);
                                             recoveredValue1279 = recoveredValue1504;
                                             recoveredValue1280 = recoveredValue1505;
                                             recoveredValue1281 = recoveredValue1506;
                                             recoveredValue1282 = recoveredValue1507;
                                             continue looprecoveredValue1283;
                                          }
                                       }
                                    }
                                 }
                              }
                              }
                              case 1: {
                              byte[] recoveredValue1508 = (byte[])(recoveredValue1294);
                              looprecoveredValue1509: while (true) {
                                 if (0 != 0) {
                                    byte[] recoveredValue1510 = (byte[])(recoveredValue1508);
                                    recoveredValue1508 = recoveredValue1510;
                                    continue looprecoveredValue1509;
                                 } else {
                                    com.spire.presentation.packages.sprkjea.spr_u2046__u00AC__uFEFF__u2014_((byte[])(recoveredValue1508), (int)(0), (int)(recoveredValue49), (int)(recoveredValue44));
                                    if (recoveredValue32 >= 16) {
                                       int recoveredValue1511 = 0;
                                       int recoveredValue1512 = 0;
                                       int recoveredValue1513 = (int)(recoveredValue1511);
                                       int recoveredValue1514 = (int)(recoveredValue1512);
                                       int recoveredValue1515 = (int)(0);
                                       looprecoveredValue1516: while (true) {
                                          if (recoveredValue1515 >= recoveredValue55) {
                                             int recoveredValue1517 = (recoveredValue1281 * arg4);
                                             int recoveredValue1518 = (recoveredValue1517 + arg2);
                                             int recoveredValue1519 = recoveredValue1518;
                                             java.awt.Rectangle recoveredValue1520 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                             int recoveredValue1521 = ((java.awt.Rectangle)(recoveredValue1520)).y;
                                             if (recoveredValue1518 < recoveredValue1521) {
                                                int recoveredValue1522 = recoveredValue1281 + (1);
                                                byte[] recoveredValue1523 = (byte[])(recoveredValue1294);
                                                byte[] recoveredValue1524 = (byte[])(recoveredValue1295);
                                                int recoveredValue1525 = (int)(recoveredValue1522);
                                                int recoveredValue1526 = (int)(recoveredValue1522);
                                                recoveredValue1279 = recoveredValue1523;
                                                recoveredValue1280 = recoveredValue1524;
                                                recoveredValue1281 = recoveredValue1525;
                                                recoveredValue1282 = recoveredValue1526;
                                                continue looprecoveredValue1283;
                                             } else {
                                                java.awt.Rectangle recoveredValue1527 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue1528 = ((java.awt.Rectangle)(recoveredValue1527)).y;
                                                java.awt.Rectangle recoveredValue1529 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue1530 = ((java.awt.Rectangle)(recoveredValue1529)).height;
                                                int recoveredValue1531 = (recoveredValue1528 + recoveredValue1530);
                                                if (recoveredValue1519 >= recoveredValue1531) {
                                                   int recoveredValue1532 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1533 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1534 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1535 = (int)(recoveredValue1532);
                                                   int recoveredValue1536 = (int)(recoveredValue1532);
                                                   recoveredValue1279 = recoveredValue1533;
                                                   recoveredValue1280 = recoveredValue1534;
                                                   recoveredValue1281 = recoveredValue1535;
                                                   recoveredValue1282 = recoveredValue1536;
                                                   continue looprecoveredValue1283;
                                                } else {
                                                   java.awt.Rectangle recoveredValue1537 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                   int recoveredValue1538 = ((java.awt.Rectangle)(recoveredValue1537)).y;
                                                   int recoveredValue1539 = (recoveredValue1519 - recoveredValue1538);
                                                   int recoveredValue1540 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                   int recoveredValue1541 = (recoveredValue1539 % recoveredValue1540);
                                                   if (recoveredValue1541 != 0) {
                                                      int recoveredValue1542 = recoveredValue1281 + (1);
                                                      byte[] recoveredValue1543 = (byte[])(recoveredValue1294);
                                                      byte[] recoveredValue1544 = (byte[])(recoveredValue1295);
                                                      int recoveredValue1545 = (int)(recoveredValue1542);
                                                      int recoveredValue1546 = (int)(recoveredValue1542);
                                                      recoveredValue1279 = recoveredValue1543;
                                                      recoveredValue1280 = recoveredValue1544;
                                                      recoveredValue1281 = recoveredValue1545;
                                                      recoveredValue1282 = recoveredValue1546;
                                                      continue looprecoveredValue1283;
                                                   } else {
                                                      java.awt.Point recoveredValue1547 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                                      int recoveredValue1548 = ((java.awt.Point)(recoveredValue1547)).y;
                                                      java.awt.Rectangle recoveredValue1549 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                      int recoveredValue1550 = ((java.awt.Rectangle)(recoveredValue1549)).y;
                                                      int recoveredValue1551 = (recoveredValue1519 - recoveredValue1550);
                                                      int recoveredValue1552 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                      int recoveredValue1553 = (recoveredValue1551 / recoveredValue1552);
                                                      int recoveredValue1554 = (recoveredValue1548 + recoveredValue1553);
                                                      int recoveredValue1555 = recoveredValue1554;
                                                      if (recoveredValue1554 >= recoveredValue10) {
                                                         if (recoveredValue1555 <= recoveredValue14) {
                                                            if (recoveredValue1271 == 0) {
                                                               int recoveredValue1556 = recoveredValue67;
                                                               int recoveredValue1557 = recoveredValue21;
                                                               int recoveredValue1559 = (int)(recoveredValue1556);
                                                               int recoveredValue1560 = (int)(recoveredValue1557);
                                                               int recoveredValue1561 = (int)(recoveredValue21);
                                                               int recoveredValue1590;
                                                               int recoveredValue1591;
                                                               loopExitrecoveredValue1558: {
                                                         looprecoveredValue1562: while (true) {
                                                                  int recoveredValue1563 = (recoveredValue21 + recoveredValue25);
                                                                  if (recoveredValue1561 >= recoveredValue1563) {
                                                                     recoveredValue1590 = (int)(recoveredValue1559);
                                                         recoveredValue1591 = (int)(recoveredValue1560);
                                                                     break loopExitrecoveredValue1558;
                                                                  } else {
                                                                     int[] recoveredValue1565 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue1559), (int)(0), (int[])(recoveredValue82));
                                                                     if (recoveredValue140 == 0) {
                                                                        ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1560), (int)(recoveredValue1555), (int[])(recoveredValue82));
                                                                        int recoveredValue1566 = (recoveredValue1559 + recoveredValue71);
                                                                        int recoveredValue1567 = recoveredValue1566;
                                                                        int recoveredValue1568 = (recoveredValue1560 + recoveredValue27);
                                                                        int recoveredValue1569 = recoveredValue1568;
                                                                        int recoveredValue1570 = (int)(recoveredValue1567);
                                                                        int recoveredValue1571 = (int)(recoveredValue1569);
                                                                        int recoveredValue1572 = (int)(recoveredValue1568);
                                                                        recoveredValue1559 = recoveredValue1570;
                                                                        recoveredValue1560 = recoveredValue1571;
                                                                        recoveredValue1561 = recoveredValue1572;
                                                                        continue looprecoveredValue1562;
                                                                     } else {
                                                                        int recoveredValue1573 = 0;
                                                                        int recoveredValue1574 = (int)(recoveredValue1573);
                                                                        int recoveredValue1575 = (int)(0);
                                                                        looprecoveredValue1576: while (true) {
                                                                           if (recoveredValue1575 >= recoveredValue125) {
                                                                              ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1560), (int)(recoveredValue1555), (int[])(recoveredValue82));
                                                                              int recoveredValue1577 = (recoveredValue1559 + recoveredValue71);
                                                                              int recoveredValue1578 = recoveredValue1577;
                                                                              int recoveredValue1579 = (recoveredValue1560 + recoveredValue27);
                                                                              int recoveredValue1580 = recoveredValue1579;
                                                                              int recoveredValue1581 = (int)(recoveredValue1578);
                                                                              int recoveredValue1582 = (int)(recoveredValue1580);
                                                                              int recoveredValue1583 = (int)(recoveredValue1579);
                                                                              recoveredValue1559 = recoveredValue1581;
                                                                              recoveredValue1560 = recoveredValue1582;
                                                                              recoveredValue1561 = recoveredValue1583;
                                                                              continue looprecoveredValue1562;
                                                                           } else {
                                                                              int[] recoveredValue1584 = recoveredValue1258[recoveredValue1574];
                                                                              int recoveredValue1585 = recoveredValue82[recoveredValue1574];
                                                                              int recoveredValue1586 = recoveredValue1584[recoveredValue1585];
                                                                              int recoveredValue1587 = recoveredValue1574 + (1);
                                                                              recoveredValue82[recoveredValue1574] = recoveredValue1586;
                                                                              int recoveredValue1588 = (int)(recoveredValue1587);
                                                                              int recoveredValue1589 = (int)(recoveredValue1587);
                                                                              recoveredValue1574 = recoveredValue1588;
                                                                              recoveredValue1575 = recoveredValue1589;
                                                                              continue looprecoveredValue1576;
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                               }
                                                               java.awt.image.BufferedImage recoveredValue1592 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                               int[] recoveredValue1593 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                               ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1592), (int)(recoveredValue21), (int)(recoveredValue1555), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1593));
                                                               boolean recoveredValue1594 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                               if (!((recoveredValue1594 ? 1 : 0) == 0)) {
                                                                  return;
                                                               }
                                                               int recoveredValue1595 = recoveredValue1281 + (1);
                                                               byte[] recoveredValue1596 = (byte[])(recoveredValue1294);
                                                               byte[] recoveredValue1597 = (byte[])(recoveredValue1295);
                                                               int recoveredValue1598 = (int)(recoveredValue1595);
                                                               int recoveredValue1599 = (int)(recoveredValue1595);
                                                               recoveredValue1279 = recoveredValue1596;
                                                               recoveredValue1280 = recoveredValue1597;
                                                               recoveredValue1281 = recoveredValue1598;
                                                               recoveredValue1282 = recoveredValue1599;
                                                               continue looprecoveredValue1283;
                                                            } else {
                                                               ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1555), (java.awt.image.Raster)(recoveredValue1277));
                                                               java.awt.image.BufferedImage recoveredValue1600 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                               int[] recoveredValue1601 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                               ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1600), (int)(recoveredValue21), (int)(recoveredValue1555), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1601));
                                                               boolean recoveredValue1602 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                               if (!((recoveredValue1602 ? 1 : 0) == 0)) {
                                                                  return;
                                                               }
                                                               int recoveredValue1603 = recoveredValue1281 + (1);
                                                               byte[] recoveredValue1604 = (byte[])(recoveredValue1294);
                                                               byte[] recoveredValue1605 = (byte[])(recoveredValue1295);
                                                               int recoveredValue1606 = (int)(recoveredValue1603);
                                                               int recoveredValue1607 = (int)(recoveredValue1603);
                                                               recoveredValue1279 = recoveredValue1604;
                                                               recoveredValue1280 = recoveredValue1605;
                                                               recoveredValue1281 = recoveredValue1606;
                                                               recoveredValue1282 = recoveredValue1607;
                                                               continue looprecoveredValue1283;
                                                            }
                                                         } else {
                                                            java.awt.image.BufferedImage recoveredValue1608 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                            ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1608));
                                                            return;
                                                         }
                                                      } else {
                                                         int recoveredValue1609 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue1610 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue1611 = (byte[])(recoveredValue1295);
                                                         int recoveredValue1612 = (int)(recoveredValue1609);
                                                         int recoveredValue1613 = (int)(recoveredValue1609);
                                                         recoveredValue1279 = recoveredValue1610;
                                                         recoveredValue1280 = recoveredValue1611;
                                                         recoveredValue1281 = recoveredValue1612;
                                                         recoveredValue1282 = recoveredValue1613;
                                                         continue looprecoveredValue1283;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             byte recoveredValue1614 = recoveredValue1294[recoveredValue1513];
                                             int recoveredValue1615 = (recoveredValue1614 << 8);
                                             int recoveredValue1616 = (recoveredValue1513 + 1);
                                             byte recoveredValue1617 = recoveredValue1294[recoveredValue1616];
                                             int recoveredValue1618 = (recoveredValue1617 & 255);
                                             int recoveredValue1619 = (recoveredValue1615 | recoveredValue1618);
                                             short recoveredValue1620 = (short)(recoveredValue1619);
                                             int recoveredValue1621 = recoveredValue1513 + (2);
                                             recoveredValue96[recoveredValue1514] = recoveredValue1620;
                                             int recoveredValue1622 = recoveredValue1514 + (1);
                                             int recoveredValue1623 = (int)(recoveredValue1621);
                                             int recoveredValue1624 = (int)(recoveredValue1622);
                                             int recoveredValue1625 = (int)(recoveredValue1622);
                                             recoveredValue1513 = recoveredValue1623;
                                             recoveredValue1514 = recoveredValue1624;
                                             recoveredValue1515 = recoveredValue1625;
                                             continue looprecoveredValue1516;
                                          }
                                       }
                                    } else {
                                       java.lang.System.arraycopy((java.lang.Object)(recoveredValue1294), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                                       int recoveredValue1626 = (recoveredValue1281 * arg4);
                                       int recoveredValue1627 = (recoveredValue1626 + arg2);
                                       int recoveredValue1628 = recoveredValue1627;
                                       java.awt.Rectangle recoveredValue1629 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue1630 = ((java.awt.Rectangle)(recoveredValue1629)).y;
                                       if (recoveredValue1627 < recoveredValue1630) {
                                          int recoveredValue1631 = recoveredValue1281 + (1);
                                          byte[] recoveredValue1632 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue1633 = (byte[])(recoveredValue1295);
                                          int recoveredValue1634 = (int)(recoveredValue1631);
                                          int recoveredValue1635 = (int)(recoveredValue1631);
                                          recoveredValue1279 = recoveredValue1632;
                                          recoveredValue1280 = recoveredValue1633;
                                          recoveredValue1281 = recoveredValue1634;
                                          recoveredValue1282 = recoveredValue1635;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Rectangle recoveredValue1636 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1637 = ((java.awt.Rectangle)(recoveredValue1636)).y;
                                          java.awt.Rectangle recoveredValue1638 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1639 = ((java.awt.Rectangle)(recoveredValue1638)).height;
                                          int recoveredValue1640 = (recoveredValue1637 + recoveredValue1639);
                                          if (recoveredValue1628 >= recoveredValue1640) {
                                             int recoveredValue1641 = recoveredValue1281 + (1);
                                             byte[] recoveredValue1642 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue1643 = (byte[])(recoveredValue1295);
                                             int recoveredValue1644 = (int)(recoveredValue1641);
                                             int recoveredValue1645 = (int)(recoveredValue1641);
                                             recoveredValue1279 = recoveredValue1642;
                                             recoveredValue1280 = recoveredValue1643;
                                             recoveredValue1281 = recoveredValue1644;
                                             recoveredValue1282 = recoveredValue1645;
                                             continue looprecoveredValue1283;
                                          } else {
                                             java.awt.Rectangle recoveredValue1646 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                             int recoveredValue1647 = ((java.awt.Rectangle)(recoveredValue1646)).y;
                                             int recoveredValue1648 = (recoveredValue1628 - recoveredValue1647);
                                             int recoveredValue1649 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                             int recoveredValue1650 = (recoveredValue1648 % recoveredValue1649);
                                             if (recoveredValue1650 != 0) {
                                                int recoveredValue1651 = recoveredValue1281 + (1);
                                                byte[] recoveredValue1652 = (byte[])(recoveredValue1294);
                                                byte[] recoveredValue1653 = (byte[])(recoveredValue1295);
                                                int recoveredValue1654 = (int)(recoveredValue1651);
                                                int recoveredValue1655 = (int)(recoveredValue1651);
                                                recoveredValue1279 = recoveredValue1652;
                                                recoveredValue1280 = recoveredValue1653;
                                                recoveredValue1281 = recoveredValue1654;
                                                recoveredValue1282 = recoveredValue1655;
                                                continue looprecoveredValue1283;
                                             } else {
                                                java.awt.Point recoveredValue1656 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                                int recoveredValue1657 = ((java.awt.Point)(recoveredValue1656)).y;
                                                java.awt.Rectangle recoveredValue1658 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue1659 = ((java.awt.Rectangle)(recoveredValue1658)).y;
                                                int recoveredValue1660 = (recoveredValue1628 - recoveredValue1659);
                                                int recoveredValue1661 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                int recoveredValue1662 = (recoveredValue1660 / recoveredValue1661);
                                                int recoveredValue1663 = (recoveredValue1657 + recoveredValue1662);
                                                int recoveredValue1664 = recoveredValue1663;
                                                if (recoveredValue1663 >= recoveredValue10) {
                                                   if (recoveredValue1664 <= recoveredValue14) {
                                                      if (recoveredValue1271 == 0) {
                                                         int recoveredValue1665 = recoveredValue67;
                                                         int recoveredValue1666 = recoveredValue21;
                                                         int recoveredValue1668 = (int)(recoveredValue1665);
                                                         int recoveredValue1669 = (int)(recoveredValue1666);
                                                         int recoveredValue1670 = (int)(recoveredValue21);
                                                         int recoveredValue1699;
                                                         int recoveredValue1700;
                                                         loopExitrecoveredValue1667: {
                                                   looprecoveredValue1671: while (true) {
                                                            int recoveredValue1672 = (recoveredValue21 + recoveredValue25);
                                                            if (recoveredValue1670 >= recoveredValue1672) {
                                                               recoveredValue1699 = (int)(recoveredValue1668);
                                                   recoveredValue1700 = (int)(recoveredValue1669);
                                                               break loopExitrecoveredValue1667;
                                                            } else {
                                                               int[] recoveredValue1674 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue1668), (int)(0), (int[])(recoveredValue82));
                                                               if (recoveredValue140 == 0) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1669), (int)(recoveredValue1664), (int[])(recoveredValue82));
                                                                  int recoveredValue1675 = (recoveredValue1668 + recoveredValue71);
                                                                  int recoveredValue1676 = recoveredValue1675;
                                                                  int recoveredValue1677 = (recoveredValue1669 + recoveredValue27);
                                                                  int recoveredValue1678 = recoveredValue1677;
                                                                  int recoveredValue1679 = (int)(recoveredValue1676);
                                                                  int recoveredValue1680 = (int)(recoveredValue1678);
                                                                  int recoveredValue1681 = (int)(recoveredValue1677);
                                                                  recoveredValue1668 = recoveredValue1679;
                                                                  recoveredValue1669 = recoveredValue1680;
                                                                  recoveredValue1670 = recoveredValue1681;
                                                                  continue looprecoveredValue1671;
                                                               } else {
                                                                  int recoveredValue1682 = 0;
                                                                  int recoveredValue1683 = (int)(recoveredValue1682);
                                                                  int recoveredValue1684 = (int)(0);
                                                                  looprecoveredValue1685: while (true) {
                                                                     if (recoveredValue1684 >= recoveredValue125) {
                                                                        ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1669), (int)(recoveredValue1664), (int[])(recoveredValue82));
                                                                        int recoveredValue1686 = (recoveredValue1668 + recoveredValue71);
                                                                        int recoveredValue1687 = recoveredValue1686;
                                                                        int recoveredValue1688 = (recoveredValue1669 + recoveredValue27);
                                                                        int recoveredValue1689 = recoveredValue1688;
                                                                        int recoveredValue1690 = (int)(recoveredValue1687);
                                                                        int recoveredValue1691 = (int)(recoveredValue1689);
                                                                        int recoveredValue1692 = (int)(recoveredValue1688);
                                                                        recoveredValue1668 = recoveredValue1690;
                                                                        recoveredValue1669 = recoveredValue1691;
                                                                        recoveredValue1670 = recoveredValue1692;
                                                                        continue looprecoveredValue1671;
                                                                     } else {
                                                                        int[] recoveredValue1693 = recoveredValue1258[recoveredValue1683];
                                                                        int recoveredValue1694 = recoveredValue82[recoveredValue1683];
                                                                        int recoveredValue1695 = recoveredValue1693[recoveredValue1694];
                                                                        int recoveredValue1696 = recoveredValue1683 + (1);
                                                                        recoveredValue82[recoveredValue1683] = recoveredValue1695;
                                                                        int recoveredValue1697 = (int)(recoveredValue1696);
                                                                        int recoveredValue1698 = (int)(recoveredValue1696);
                                                                        recoveredValue1683 = recoveredValue1697;
                                                                        recoveredValue1684 = recoveredValue1698;
                                                                        continue looprecoveredValue1685;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                         }
                                                         java.awt.image.BufferedImage recoveredValue1701 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue1702 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1701), (int)(recoveredValue21), (int)(recoveredValue1664), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1702));
                                                         boolean recoveredValue1703 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue1703 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue1704 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue1705 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue1706 = (byte[])(recoveredValue1295);
                                                         int recoveredValue1707 = (int)(recoveredValue1704);
                                                         int recoveredValue1708 = (int)(recoveredValue1704);
                                                         recoveredValue1279 = recoveredValue1705;
                                                         recoveredValue1280 = recoveredValue1706;
                                                         recoveredValue1281 = recoveredValue1707;
                                                         recoveredValue1282 = recoveredValue1708;
                                                         continue looprecoveredValue1283;
                                                      } else {
                                                         ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1664), (java.awt.image.Raster)(recoveredValue1277));
                                                         java.awt.image.BufferedImage recoveredValue1709 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue1710 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1709), (int)(recoveredValue21), (int)(recoveredValue1664), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1710));
                                                         boolean recoveredValue1711 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue1711 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue1712 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue1713 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue1714 = (byte[])(recoveredValue1295);
                                                         int recoveredValue1715 = (int)(recoveredValue1712);
                                                         int recoveredValue1716 = (int)(recoveredValue1712);
                                                         recoveredValue1279 = recoveredValue1713;
                                                         recoveredValue1280 = recoveredValue1714;
                                                         recoveredValue1281 = recoveredValue1715;
                                                         recoveredValue1282 = recoveredValue1716;
                                                         continue looprecoveredValue1283;
                                                      }
                                                   } else {
                                                      java.awt.image.BufferedImage recoveredValue1717 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                      ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1717));
                                                      return;
                                                   }
                                                } else {
                                                   int recoveredValue1718 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1719 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1720 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1721 = (int)(recoveredValue1718);
                                                   int recoveredValue1722 = (int)(recoveredValue1718);
                                                   recoveredValue1279 = recoveredValue1719;
                                                   recoveredValue1280 = recoveredValue1720;
                                                   recoveredValue1281 = recoveredValue1721;
                                                   recoveredValue1282 = recoveredValue1722;
                                                   continue looprecoveredValue1283;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                              }
                              case 2: {
                              com.spire.presentation.packages.sprkjea.spr_u250A__u00A9__uFEFF__u2014_((byte[])(recoveredValue1294), (int)(0), (byte[])(recoveredValue1295), (int)(0), (int)(recoveredValue49));
                              if (recoveredValue32 >= 16) {
                                 int recoveredValue1723 = 0;
                                 int recoveredValue1724 = 0;
                                 int recoveredValue1725 = (int)(recoveredValue1723);
                                 int recoveredValue1726 = (int)(recoveredValue1724);
                                 int recoveredValue1727 = (int)(0);
                                 looprecoveredValue1728: while (true) {
                                    if (recoveredValue1727 >= recoveredValue55) {
                                       int recoveredValue1729 = (recoveredValue1281 * arg4);
                                       int recoveredValue1730 = (recoveredValue1729 + arg2);
                                       int recoveredValue1731 = recoveredValue1730;
                                       java.awt.Rectangle recoveredValue1732 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue1733 = ((java.awt.Rectangle)(recoveredValue1732)).y;
                                       if (recoveredValue1730 < recoveredValue1733) {
                                          int recoveredValue1734 = recoveredValue1281 + (1);
                                          byte[] recoveredValue1735 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue1736 = (byte[])(recoveredValue1295);
                                          int recoveredValue1737 = (int)(recoveredValue1734);
                                          int recoveredValue1738 = (int)(recoveredValue1734);
                                          recoveredValue1279 = recoveredValue1735;
                                          recoveredValue1280 = recoveredValue1736;
                                          recoveredValue1281 = recoveredValue1737;
                                          recoveredValue1282 = recoveredValue1738;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Rectangle recoveredValue1739 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1740 = ((java.awt.Rectangle)(recoveredValue1739)).y;
                                          java.awt.Rectangle recoveredValue1741 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1742 = ((java.awt.Rectangle)(recoveredValue1741)).height;
                                          int recoveredValue1743 = (recoveredValue1740 + recoveredValue1742);
                                          if (recoveredValue1731 >= recoveredValue1743) {
                                             int recoveredValue1744 = recoveredValue1281 + (1);
                                             byte[] recoveredValue1745 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue1746 = (byte[])(recoveredValue1295);
                                             int recoveredValue1747 = (int)(recoveredValue1744);
                                             int recoveredValue1748 = (int)(recoveredValue1744);
                                             recoveredValue1279 = recoveredValue1745;
                                             recoveredValue1280 = recoveredValue1746;
                                             recoveredValue1281 = recoveredValue1747;
                                             recoveredValue1282 = recoveredValue1748;
                                             continue looprecoveredValue1283;
                                          } else {
                                             java.awt.Rectangle recoveredValue1749 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                             int recoveredValue1750 = ((java.awt.Rectangle)(recoveredValue1749)).y;
                                             int recoveredValue1751 = (recoveredValue1731 - recoveredValue1750);
                                             int recoveredValue1752 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                             int recoveredValue1753 = (recoveredValue1751 % recoveredValue1752);
                                             if (recoveredValue1753 != 0) {
                                                int recoveredValue1754 = recoveredValue1281 + (1);
                                                byte[] recoveredValue1755 = (byte[])(recoveredValue1294);
                                                byte[] recoveredValue1756 = (byte[])(recoveredValue1295);
                                                int recoveredValue1757 = (int)(recoveredValue1754);
                                                int recoveredValue1758 = (int)(recoveredValue1754);
                                                recoveredValue1279 = recoveredValue1755;
                                                recoveredValue1280 = recoveredValue1756;
                                                recoveredValue1281 = recoveredValue1757;
                                                recoveredValue1282 = recoveredValue1758;
                                                continue looprecoveredValue1283;
                                             } else {
                                                java.awt.Point recoveredValue1759 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                                int recoveredValue1760 = ((java.awt.Point)(recoveredValue1759)).y;
                                                java.awt.Rectangle recoveredValue1761 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue1762 = ((java.awt.Rectangle)(recoveredValue1761)).y;
                                                int recoveredValue1763 = (recoveredValue1731 - recoveredValue1762);
                                                int recoveredValue1764 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                int recoveredValue1765 = (recoveredValue1763 / recoveredValue1764);
                                                int recoveredValue1766 = (recoveredValue1760 + recoveredValue1765);
                                                int recoveredValue1767 = recoveredValue1766;
                                                if (recoveredValue1766 >= recoveredValue10) {
                                                   if (recoveredValue1767 <= recoveredValue14) {
                                                      if (recoveredValue1271 == 0) {
                                                         int recoveredValue1768 = recoveredValue67;
                                                         int recoveredValue1769 = recoveredValue21;
                                                         int recoveredValue1771 = (int)(recoveredValue1768);
                                                         int recoveredValue1772 = (int)(recoveredValue1769);
                                                         int recoveredValue1773 = (int)(recoveredValue21);
                                                         int recoveredValue1802;
                                                         int recoveredValue1803;
                                                         loopExitrecoveredValue1770: {
                                                   looprecoveredValue1774: while (true) {
                                                            int recoveredValue1775 = (recoveredValue21 + recoveredValue25);
                                                            if (recoveredValue1773 >= recoveredValue1775) {
                                                               recoveredValue1802 = (int)(recoveredValue1771);
                                                   recoveredValue1803 = (int)(recoveredValue1772);
                                                               break loopExitrecoveredValue1770;
                                                            } else {
                                                               int[] recoveredValue1777 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue1771), (int)(0), (int[])(recoveredValue82));
                                                               if (recoveredValue140 == 0) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1772), (int)(recoveredValue1767), (int[])(recoveredValue82));
                                                                  int recoveredValue1778 = (recoveredValue1771 + recoveredValue71);
                                                                  int recoveredValue1779 = recoveredValue1778;
                                                                  int recoveredValue1780 = (recoveredValue1772 + recoveredValue27);
                                                                  int recoveredValue1781 = recoveredValue1780;
                                                                  int recoveredValue1782 = (int)(recoveredValue1779);
                                                                  int recoveredValue1783 = (int)(recoveredValue1781);
                                                                  int recoveredValue1784 = (int)(recoveredValue1780);
                                                                  recoveredValue1771 = recoveredValue1782;
                                                                  recoveredValue1772 = recoveredValue1783;
                                                                  recoveredValue1773 = recoveredValue1784;
                                                                  continue looprecoveredValue1774;
                                                               } else {
                                                                  int recoveredValue1785 = 0;
                                                                  int recoveredValue1786 = (int)(recoveredValue1785);
                                                                  int recoveredValue1787 = (int)(0);
                                                                  looprecoveredValue1788: while (true) {
                                                                     if (recoveredValue1787 >= recoveredValue125) {
                                                                        ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1772), (int)(recoveredValue1767), (int[])(recoveredValue82));
                                                                        int recoveredValue1789 = (recoveredValue1771 + recoveredValue71);
                                                                        int recoveredValue1790 = recoveredValue1789;
                                                                        int recoveredValue1791 = (recoveredValue1772 + recoveredValue27);
                                                                        int recoveredValue1792 = recoveredValue1791;
                                                                        int recoveredValue1793 = (int)(recoveredValue1790);
                                                                        int recoveredValue1794 = (int)(recoveredValue1792);
                                                                        int recoveredValue1795 = (int)(recoveredValue1791);
                                                                        recoveredValue1771 = recoveredValue1793;
                                                                        recoveredValue1772 = recoveredValue1794;
                                                                        recoveredValue1773 = recoveredValue1795;
                                                                        continue looprecoveredValue1774;
                                                                     } else {
                                                                        int[] recoveredValue1796 = recoveredValue1258[recoveredValue1786];
                                                                        int recoveredValue1797 = recoveredValue82[recoveredValue1786];
                                                                        int recoveredValue1798 = recoveredValue1796[recoveredValue1797];
                                                                        int recoveredValue1799 = recoveredValue1786 + (1);
                                                                        recoveredValue82[recoveredValue1786] = recoveredValue1798;
                                                                        int recoveredValue1800 = (int)(recoveredValue1799);
                                                                        int recoveredValue1801 = (int)(recoveredValue1799);
                                                                        recoveredValue1786 = recoveredValue1800;
                                                                        recoveredValue1787 = recoveredValue1801;
                                                                        continue looprecoveredValue1788;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                         }
                                                         java.awt.image.BufferedImage recoveredValue1804 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue1805 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1804), (int)(recoveredValue21), (int)(recoveredValue1767), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1805));
                                                         boolean recoveredValue1806 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue1806 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue1807 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue1808 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue1809 = (byte[])(recoveredValue1295);
                                                         int recoveredValue1810 = (int)(recoveredValue1807);
                                                         int recoveredValue1811 = (int)(recoveredValue1807);
                                                         recoveredValue1279 = recoveredValue1808;
                                                         recoveredValue1280 = recoveredValue1809;
                                                         recoveredValue1281 = recoveredValue1810;
                                                         recoveredValue1282 = recoveredValue1811;
                                                         continue looprecoveredValue1283;
                                                      } else {
                                                         ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1767), (java.awt.image.Raster)(recoveredValue1277));
                                                         java.awt.image.BufferedImage recoveredValue1812 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue1813 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1812), (int)(recoveredValue21), (int)(recoveredValue1767), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1813));
                                                         boolean recoveredValue1814 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue1814 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue1815 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue1816 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue1817 = (byte[])(recoveredValue1295);
                                                         int recoveredValue1818 = (int)(recoveredValue1815);
                                                         int recoveredValue1819 = (int)(recoveredValue1815);
                                                         recoveredValue1279 = recoveredValue1816;
                                                         recoveredValue1280 = recoveredValue1817;
                                                         recoveredValue1281 = recoveredValue1818;
                                                         recoveredValue1282 = recoveredValue1819;
                                                         continue looprecoveredValue1283;
                                                      }
                                                   } else {
                                                      java.awt.image.BufferedImage recoveredValue1820 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                      ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1820));
                                                      return;
                                                   }
                                                } else {
                                                   int recoveredValue1821 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1822 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1823 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1824 = (int)(recoveredValue1821);
                                                   int recoveredValue1825 = (int)(recoveredValue1821);
                                                   recoveredValue1279 = recoveredValue1822;
                                                   recoveredValue1280 = recoveredValue1823;
                                                   recoveredValue1281 = recoveredValue1824;
                                                   recoveredValue1282 = recoveredValue1825;
                                                   continue looprecoveredValue1283;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       byte recoveredValue1826 = recoveredValue1294[recoveredValue1725];
                                       int recoveredValue1827 = (recoveredValue1826 << 8);
                                       int recoveredValue1828 = (recoveredValue1725 + 1);
                                       byte recoveredValue1829 = recoveredValue1294[recoveredValue1828];
                                       int recoveredValue1830 = (recoveredValue1829 & 255);
                                       int recoveredValue1831 = (recoveredValue1827 | recoveredValue1830);
                                       short recoveredValue1832 = (short)(recoveredValue1831);
                                       int recoveredValue1833 = recoveredValue1725 + (2);
                                       recoveredValue96[recoveredValue1726] = recoveredValue1832;
                                       int recoveredValue1834 = recoveredValue1726 + (1);
                                       int recoveredValue1835 = (int)(recoveredValue1833);
                                       int recoveredValue1836 = (int)(recoveredValue1834);
                                       int recoveredValue1837 = (int)(recoveredValue1834);
                                       recoveredValue1725 = recoveredValue1835;
                                       recoveredValue1726 = recoveredValue1836;
                                       recoveredValue1727 = recoveredValue1837;
                                       continue looprecoveredValue1728;
                                    }
                                 }
                              } else {
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue1294), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                                 int recoveredValue1838 = (recoveredValue1281 * arg4);
                                 int recoveredValue1839 = (recoveredValue1838 + arg2);
                                 int recoveredValue1840 = recoveredValue1839;
                                 java.awt.Rectangle recoveredValue1841 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue1842 = ((java.awt.Rectangle)(recoveredValue1841)).y;
                                 if (recoveredValue1839 < recoveredValue1842) {
                                    int recoveredValue1843 = recoveredValue1281 + (1);
                                    byte[] recoveredValue1844 = (byte[])(recoveredValue1294);
                                    byte[] recoveredValue1845 = (byte[])(recoveredValue1295);
                                    int recoveredValue1846 = (int)(recoveredValue1843);
                                    int recoveredValue1847 = (int)(recoveredValue1843);
                                    recoveredValue1279 = recoveredValue1844;
                                    recoveredValue1280 = recoveredValue1845;
                                    recoveredValue1281 = recoveredValue1846;
                                    recoveredValue1282 = recoveredValue1847;
                                    continue looprecoveredValue1283;
                                 } else {
                                    java.awt.Rectangle recoveredValue1848 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue1849 = ((java.awt.Rectangle)(recoveredValue1848)).y;
                                    java.awt.Rectangle recoveredValue1850 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue1851 = ((java.awt.Rectangle)(recoveredValue1850)).height;
                                    int recoveredValue1852 = (recoveredValue1849 + recoveredValue1851);
                                    if (recoveredValue1840 >= recoveredValue1852) {
                                       int recoveredValue1853 = recoveredValue1281 + (1);
                                       byte[] recoveredValue1854 = (byte[])(recoveredValue1294);
                                       byte[] recoveredValue1855 = (byte[])(recoveredValue1295);
                                       int recoveredValue1856 = (int)(recoveredValue1853);
                                       int recoveredValue1857 = (int)(recoveredValue1853);
                                       recoveredValue1279 = recoveredValue1854;
                                       recoveredValue1280 = recoveredValue1855;
                                       recoveredValue1281 = recoveredValue1856;
                                       recoveredValue1282 = recoveredValue1857;
                                       continue looprecoveredValue1283;
                                    } else {
                                       java.awt.Rectangle recoveredValue1858 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue1859 = ((java.awt.Rectangle)(recoveredValue1858)).y;
                                       int recoveredValue1860 = (recoveredValue1840 - recoveredValue1859);
                                       int recoveredValue1861 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue1862 = (recoveredValue1860 % recoveredValue1861);
                                       if (recoveredValue1862 != 0) {
                                          int recoveredValue1863 = recoveredValue1281 + (1);
                                          byte[] recoveredValue1864 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue1865 = (byte[])(recoveredValue1295);
                                          int recoveredValue1866 = (int)(recoveredValue1863);
                                          int recoveredValue1867 = (int)(recoveredValue1863);
                                          recoveredValue1279 = recoveredValue1864;
                                          recoveredValue1280 = recoveredValue1865;
                                          recoveredValue1281 = recoveredValue1866;
                                          recoveredValue1282 = recoveredValue1867;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Point recoveredValue1868 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue1869 = ((java.awt.Point)(recoveredValue1868)).y;
                                          java.awt.Rectangle recoveredValue1870 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1871 = ((java.awt.Rectangle)(recoveredValue1870)).y;
                                          int recoveredValue1872 = (recoveredValue1840 - recoveredValue1871);
                                          int recoveredValue1873 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue1874 = (recoveredValue1872 / recoveredValue1873);
                                          int recoveredValue1875 = (recoveredValue1869 + recoveredValue1874);
                                          int recoveredValue1876 = recoveredValue1875;
                                          if (recoveredValue1875 >= recoveredValue10) {
                                             if (recoveredValue1876 <= recoveredValue14) {
                                                if (recoveredValue1271 == 0) {
                                                   int recoveredValue1877 = recoveredValue67;
                                                   int recoveredValue1878 = recoveredValue21;
                                                   int recoveredValue1880 = (int)(recoveredValue1877);
                                                   int recoveredValue1881 = (int)(recoveredValue1878);
                                                   int recoveredValue1882 = (int)(recoveredValue21);
                                                   int recoveredValue1911;
                                                   int recoveredValue1912;
                                                   loopExitrecoveredValue1879: {
                                             looprecoveredValue1883: while (true) {
                                                      int recoveredValue1884 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue1882 >= recoveredValue1884) {
                                                         recoveredValue1911 = (int)(recoveredValue1880);
                                             recoveredValue1912 = (int)(recoveredValue1881);
                                                         break loopExitrecoveredValue1879;
                                                      } else {
                                                         int[] recoveredValue1886 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue1880), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1881), (int)(recoveredValue1876), (int[])(recoveredValue82));
                                                            int recoveredValue1887 = (recoveredValue1880 + recoveredValue71);
                                                            int recoveredValue1888 = recoveredValue1887;
                                                            int recoveredValue1889 = (recoveredValue1881 + recoveredValue27);
                                                            int recoveredValue1890 = recoveredValue1889;
                                                            int recoveredValue1891 = (int)(recoveredValue1888);
                                                            int recoveredValue1892 = (int)(recoveredValue1890);
                                                            int recoveredValue1893 = (int)(recoveredValue1889);
                                                            recoveredValue1880 = recoveredValue1891;
                                                            recoveredValue1881 = recoveredValue1892;
                                                            recoveredValue1882 = recoveredValue1893;
                                                            continue looprecoveredValue1883;
                                                         } else {
                                                            int recoveredValue1894 = 0;
                                                            int recoveredValue1895 = (int)(recoveredValue1894);
                                                            int recoveredValue1896 = (int)(0);
                                                            looprecoveredValue1897: while (true) {
                                                               if (recoveredValue1896 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1881), (int)(recoveredValue1876), (int[])(recoveredValue82));
                                                                  int recoveredValue1898 = (recoveredValue1880 + recoveredValue71);
                                                                  int recoveredValue1899 = recoveredValue1898;
                                                                  int recoveredValue1900 = (recoveredValue1881 + recoveredValue27);
                                                                  int recoveredValue1901 = recoveredValue1900;
                                                                  int recoveredValue1902 = (int)(recoveredValue1899);
                                                                  int recoveredValue1903 = (int)(recoveredValue1901);
                                                                  int recoveredValue1904 = (int)(recoveredValue1900);
                                                                  recoveredValue1880 = recoveredValue1902;
                                                                  recoveredValue1881 = recoveredValue1903;
                                                                  recoveredValue1882 = recoveredValue1904;
                                                                  continue looprecoveredValue1883;
                                                               } else {
                                                                  int[] recoveredValue1905 = recoveredValue1258[recoveredValue1895];
                                                                  int recoveredValue1906 = recoveredValue82[recoveredValue1895];
                                                                  int recoveredValue1907 = recoveredValue1905[recoveredValue1906];
                                                                  int recoveredValue1908 = recoveredValue1895 + (1);
                                                                  recoveredValue82[recoveredValue1895] = recoveredValue1907;
                                                                  int recoveredValue1909 = (int)(recoveredValue1908);
                                                                  int recoveredValue1910 = (int)(recoveredValue1908);
                                                                  recoveredValue1895 = recoveredValue1909;
                                                                  recoveredValue1896 = recoveredValue1910;
                                                                  continue looprecoveredValue1897;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue1913 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue1914 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1913), (int)(recoveredValue21), (int)(recoveredValue1876), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1914));
                                                   boolean recoveredValue1915 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue1915 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue1916 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1917 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1918 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1919 = (int)(recoveredValue1916);
                                                   int recoveredValue1920 = (int)(recoveredValue1916);
                                                   recoveredValue1279 = recoveredValue1917;
                                                   recoveredValue1280 = recoveredValue1918;
                                                   recoveredValue1281 = recoveredValue1919;
                                                   recoveredValue1282 = recoveredValue1920;
                                                   continue looprecoveredValue1283;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1876), (java.awt.image.Raster)(recoveredValue1277));
                                                   java.awt.image.BufferedImage recoveredValue1921 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue1922 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue1921), (int)(recoveredValue21), (int)(recoveredValue1876), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue1922));
                                                   boolean recoveredValue1923 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue1923 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue1924 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue1925 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue1926 = (byte[])(recoveredValue1295);
                                                   int recoveredValue1927 = (int)(recoveredValue1924);
                                                   int recoveredValue1928 = (int)(recoveredValue1924);
                                                   recoveredValue1279 = recoveredValue1925;
                                                   recoveredValue1280 = recoveredValue1926;
                                                   recoveredValue1281 = recoveredValue1927;
                                                   recoveredValue1282 = recoveredValue1928;
                                                   continue looprecoveredValue1283;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue1929 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue1929));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue1930 = recoveredValue1281 + (1);
                                             byte[] recoveredValue1931 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue1932 = (byte[])(recoveredValue1295);
                                             int recoveredValue1933 = (int)(recoveredValue1930);
                                             int recoveredValue1934 = (int)(recoveredValue1930);
                                             recoveredValue1279 = recoveredValue1931;
                                             recoveredValue1280 = recoveredValue1932;
                                             recoveredValue1281 = recoveredValue1933;
                                             recoveredValue1282 = recoveredValue1934;
                                             continue looprecoveredValue1283;
                                          }
                                       }
                                    }
                                 }
                              }
                              }
                              case 3: {
                              com.spire.presentation.packages.sprkjea.spr_u2339__u00A9__uFEFF__u2014_((byte[])(recoveredValue1294), (int)(0), (byte[])(recoveredValue1295), (int)(0), (int)(recoveredValue49), (int)(recoveredValue44));
                              if (recoveredValue32 >= 16) {
                                 int recoveredValue1935 = 0;
                                 int recoveredValue1936 = 0;
                                 int recoveredValue1937 = (int)(recoveredValue1935);
                                 int recoveredValue1938 = (int)(recoveredValue1936);
                                 int recoveredValue1939 = (int)(0);
                                 looprecoveredValue1940: while (true) {
                                    if (recoveredValue1939 >= recoveredValue55) {
                                       int recoveredValue1941 = (recoveredValue1281 * arg4);
                                       int recoveredValue1942 = (recoveredValue1941 + arg2);
                                       int recoveredValue1943 = recoveredValue1942;
                                       java.awt.Rectangle recoveredValue1944 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue1945 = ((java.awt.Rectangle)(recoveredValue1944)).y;
                                       if (recoveredValue1942 < recoveredValue1945) {
                                          int recoveredValue1946 = recoveredValue1281 + (1);
                                          byte[] recoveredValue1947 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue1948 = (byte[])(recoveredValue1295);
                                          int recoveredValue1949 = (int)(recoveredValue1946);
                                          int recoveredValue1950 = (int)(recoveredValue1946);
                                          recoveredValue1279 = recoveredValue1947;
                                          recoveredValue1280 = recoveredValue1948;
                                          recoveredValue1281 = recoveredValue1949;
                                          recoveredValue1282 = recoveredValue1950;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Rectangle recoveredValue1951 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1952 = ((java.awt.Rectangle)(recoveredValue1951)).y;
                                          java.awt.Rectangle recoveredValue1953 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue1954 = ((java.awt.Rectangle)(recoveredValue1953)).height;
                                          int recoveredValue1955 = (recoveredValue1952 + recoveredValue1954);
                                          if (recoveredValue1943 >= recoveredValue1955) {
                                             int recoveredValue1956 = recoveredValue1281 + (1);
                                             byte[] recoveredValue1957 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue1958 = (byte[])(recoveredValue1295);
                                             int recoveredValue1959 = (int)(recoveredValue1956);
                                             int recoveredValue1960 = (int)(recoveredValue1956);
                                             recoveredValue1279 = recoveredValue1957;
                                             recoveredValue1280 = recoveredValue1958;
                                             recoveredValue1281 = recoveredValue1959;
                                             recoveredValue1282 = recoveredValue1960;
                                             continue looprecoveredValue1283;
                                          } else {
                                             java.awt.Rectangle recoveredValue1961 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                             int recoveredValue1962 = ((java.awt.Rectangle)(recoveredValue1961)).y;
                                             int recoveredValue1963 = (recoveredValue1943 - recoveredValue1962);
                                             int recoveredValue1964 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                             int recoveredValue1965 = (recoveredValue1963 % recoveredValue1964);
                                             if (recoveredValue1965 != 0) {
                                                int recoveredValue1966 = recoveredValue1281 + (1);
                                                byte[] recoveredValue1967 = (byte[])(recoveredValue1294);
                                                byte[] recoveredValue1968 = (byte[])(recoveredValue1295);
                                                int recoveredValue1969 = (int)(recoveredValue1966);
                                                int recoveredValue1970 = (int)(recoveredValue1966);
                                                recoveredValue1279 = recoveredValue1967;
                                                recoveredValue1280 = recoveredValue1968;
                                                recoveredValue1281 = recoveredValue1969;
                                                recoveredValue1282 = recoveredValue1970;
                                                continue looprecoveredValue1283;
                                             } else {
                                                java.awt.Point recoveredValue1971 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                                int recoveredValue1972 = ((java.awt.Point)(recoveredValue1971)).y;
                                                java.awt.Rectangle recoveredValue1973 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue1974 = ((java.awt.Rectangle)(recoveredValue1973)).y;
                                                int recoveredValue1975 = (recoveredValue1943 - recoveredValue1974);
                                                int recoveredValue1976 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                int recoveredValue1977 = (recoveredValue1975 / recoveredValue1976);
                                                int recoveredValue1978 = (recoveredValue1972 + recoveredValue1977);
                                                int recoveredValue1979 = recoveredValue1978;
                                                if (recoveredValue1978 >= recoveredValue10) {
                                                   if (recoveredValue1979 <= recoveredValue14) {
                                                      if (recoveredValue1271 == 0) {
                                                         int recoveredValue1980 = recoveredValue67;
                                                         int recoveredValue1981 = recoveredValue21;
                                                         int recoveredValue1983 = (int)(recoveredValue1980);
                                                         int recoveredValue1984 = (int)(recoveredValue1981);
                                                         int recoveredValue1985 = (int)(recoveredValue21);
                                                         int recoveredValue2014;
                                                         int recoveredValue2015;
                                                         loopExitrecoveredValue1982: {
                                                   looprecoveredValue1986: while (true) {
                                                            int recoveredValue1987 = (recoveredValue21 + recoveredValue25);
                                                            if (recoveredValue1985 >= recoveredValue1987) {
                                                               recoveredValue2014 = (int)(recoveredValue1983);
                                                   recoveredValue2015 = (int)(recoveredValue1984);
                                                               break loopExitrecoveredValue1982;
                                                            } else {
                                                               int[] recoveredValue1989 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue1983), (int)(0), (int[])(recoveredValue82));
                                                               if (recoveredValue140 == 0) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1984), (int)(recoveredValue1979), (int[])(recoveredValue82));
                                                                  int recoveredValue1990 = (recoveredValue1983 + recoveredValue71);
                                                                  int recoveredValue1991 = recoveredValue1990;
                                                                  int recoveredValue1992 = (recoveredValue1984 + recoveredValue27);
                                                                  int recoveredValue1993 = recoveredValue1992;
                                                                  int recoveredValue1994 = (int)(recoveredValue1991);
                                                                  int recoveredValue1995 = (int)(recoveredValue1993);
                                                                  int recoveredValue1996 = (int)(recoveredValue1992);
                                                                  recoveredValue1983 = recoveredValue1994;
                                                                  recoveredValue1984 = recoveredValue1995;
                                                                  recoveredValue1985 = recoveredValue1996;
                                                                  continue looprecoveredValue1986;
                                                               } else {
                                                                  int recoveredValue1997 = 0;
                                                                  int recoveredValue1998 = (int)(recoveredValue1997);
                                                                  int recoveredValue1999 = (int)(0);
                                                                  looprecoveredValue2000: while (true) {
                                                                     if (recoveredValue1999 >= recoveredValue125) {
                                                                        ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue1984), (int)(recoveredValue1979), (int[])(recoveredValue82));
                                                                        int recoveredValue2001 = (recoveredValue1983 + recoveredValue71);
                                                                        int recoveredValue2002 = recoveredValue2001;
                                                                        int recoveredValue2003 = (recoveredValue1984 + recoveredValue27);
                                                                        int recoveredValue2004 = recoveredValue2003;
                                                                        int recoveredValue2005 = (int)(recoveredValue2002);
                                                                        int recoveredValue2006 = (int)(recoveredValue2004);
                                                                        int recoveredValue2007 = (int)(recoveredValue2003);
                                                                        recoveredValue1983 = recoveredValue2005;
                                                                        recoveredValue1984 = recoveredValue2006;
                                                                        recoveredValue1985 = recoveredValue2007;
                                                                        continue looprecoveredValue1986;
                                                                     } else {
                                                                        int[] recoveredValue2008 = recoveredValue1258[recoveredValue1998];
                                                                        int recoveredValue2009 = recoveredValue82[recoveredValue1998];
                                                                        int recoveredValue2010 = recoveredValue2008[recoveredValue2009];
                                                                        int recoveredValue2011 = recoveredValue1998 + (1);
                                                                        recoveredValue82[recoveredValue1998] = recoveredValue2010;
                                                                        int recoveredValue2012 = (int)(recoveredValue2011);
                                                                        int recoveredValue2013 = (int)(recoveredValue2011);
                                                                        recoveredValue1998 = recoveredValue2012;
                                                                        recoveredValue1999 = recoveredValue2013;
                                                                        continue looprecoveredValue2000;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                         }
                                                         java.awt.image.BufferedImage recoveredValue2016 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue2017 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2016), (int)(recoveredValue21), (int)(recoveredValue1979), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2017));
                                                         boolean recoveredValue2018 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue2018 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue2019 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue2020 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue2021 = (byte[])(recoveredValue1295);
                                                         int recoveredValue2022 = (int)(recoveredValue2019);
                                                         int recoveredValue2023 = (int)(recoveredValue2019);
                                                         recoveredValue1279 = recoveredValue2020;
                                                         recoveredValue1280 = recoveredValue2021;
                                                         recoveredValue1281 = recoveredValue2022;
                                                         recoveredValue1282 = recoveredValue2023;
                                                         continue looprecoveredValue1283;
                                                      } else {
                                                         ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue1979), (java.awt.image.Raster)(recoveredValue1277));
                                                         java.awt.image.BufferedImage recoveredValue2024 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue2025 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2024), (int)(recoveredValue21), (int)(recoveredValue1979), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2025));
                                                         boolean recoveredValue2026 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue2026 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue2027 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue2028 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue2029 = (byte[])(recoveredValue1295);
                                                         int recoveredValue2030 = (int)(recoveredValue2027);
                                                         int recoveredValue2031 = (int)(recoveredValue2027);
                                                         recoveredValue1279 = recoveredValue2028;
                                                         recoveredValue1280 = recoveredValue2029;
                                                         recoveredValue1281 = recoveredValue2030;
                                                         recoveredValue1282 = recoveredValue2031;
                                                         continue looprecoveredValue1283;
                                                      }
                                                   } else {
                                                      java.awt.image.BufferedImage recoveredValue2032 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                      ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue2032));
                                                      return;
                                                   }
                                                } else {
                                                   int recoveredValue2033 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue2034 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue2035 = (byte[])(recoveredValue1295);
                                                   int recoveredValue2036 = (int)(recoveredValue2033);
                                                   int recoveredValue2037 = (int)(recoveredValue2033);
                                                   recoveredValue1279 = recoveredValue2034;
                                                   recoveredValue1280 = recoveredValue2035;
                                                   recoveredValue1281 = recoveredValue2036;
                                                   recoveredValue1282 = recoveredValue2037;
                                                   continue looprecoveredValue1283;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       byte recoveredValue2038 = recoveredValue1294[recoveredValue1937];
                                       int recoveredValue2039 = (recoveredValue2038 << 8);
                                       int recoveredValue2040 = (recoveredValue1937 + 1);
                                       byte recoveredValue2041 = recoveredValue1294[recoveredValue2040];
                                       int recoveredValue2042 = (recoveredValue2041 & 255);
                                       int recoveredValue2043 = (recoveredValue2039 | recoveredValue2042);
                                       short recoveredValue2044 = (short)(recoveredValue2043);
                                       int recoveredValue2045 = recoveredValue1937 + (2);
                                       recoveredValue96[recoveredValue1938] = recoveredValue2044;
                                       int recoveredValue2046 = recoveredValue1938 + (1);
                                       int recoveredValue2047 = (int)(recoveredValue2045);
                                       int recoveredValue2048 = (int)(recoveredValue2046);
                                       int recoveredValue2049 = (int)(recoveredValue2046);
                                       recoveredValue1937 = recoveredValue2047;
                                       recoveredValue1938 = recoveredValue2048;
                                       recoveredValue1939 = recoveredValue2049;
                                       continue looprecoveredValue1940;
                                    }
                                 }
                              } else {
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue1294), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                                 int recoveredValue2050 = (recoveredValue1281 * arg4);
                                 int recoveredValue2051 = (recoveredValue2050 + arg2);
                                 int recoveredValue2052 = recoveredValue2051;
                                 java.awt.Rectangle recoveredValue2053 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue2054 = ((java.awt.Rectangle)(recoveredValue2053)).y;
                                 if (recoveredValue2051 < recoveredValue2054) {
                                    int recoveredValue2055 = recoveredValue1281 + (1);
                                    byte[] recoveredValue2056 = (byte[])(recoveredValue1294);
                                    byte[] recoveredValue2057 = (byte[])(recoveredValue1295);
                                    int recoveredValue2058 = (int)(recoveredValue2055);
                                    int recoveredValue2059 = (int)(recoveredValue2055);
                                    recoveredValue1279 = recoveredValue2056;
                                    recoveredValue1280 = recoveredValue2057;
                                    recoveredValue1281 = recoveredValue2058;
                                    recoveredValue1282 = recoveredValue2059;
                                    continue looprecoveredValue1283;
                                 } else {
                                    java.awt.Rectangle recoveredValue2060 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue2061 = ((java.awt.Rectangle)(recoveredValue2060)).y;
                                    java.awt.Rectangle recoveredValue2062 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue2063 = ((java.awt.Rectangle)(recoveredValue2062)).height;
                                    int recoveredValue2064 = (recoveredValue2061 + recoveredValue2063);
                                    if (recoveredValue2052 >= recoveredValue2064) {
                                       int recoveredValue2065 = recoveredValue1281 + (1);
                                       byte[] recoveredValue2066 = (byte[])(recoveredValue1294);
                                       byte[] recoveredValue2067 = (byte[])(recoveredValue1295);
                                       int recoveredValue2068 = (int)(recoveredValue2065);
                                       int recoveredValue2069 = (int)(recoveredValue2065);
                                       recoveredValue1279 = recoveredValue2066;
                                       recoveredValue1280 = recoveredValue2067;
                                       recoveredValue1281 = recoveredValue2068;
                                       recoveredValue1282 = recoveredValue2069;
                                       continue looprecoveredValue1283;
                                    } else {
                                       java.awt.Rectangle recoveredValue2070 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue2071 = ((java.awt.Rectangle)(recoveredValue2070)).y;
                                       int recoveredValue2072 = (recoveredValue2052 - recoveredValue2071);
                                       int recoveredValue2073 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue2074 = (recoveredValue2072 % recoveredValue2073);
                                       if (recoveredValue2074 != 0) {
                                          int recoveredValue2075 = recoveredValue1281 + (1);
                                          byte[] recoveredValue2076 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue2077 = (byte[])(recoveredValue1295);
                                          int recoveredValue2078 = (int)(recoveredValue2075);
                                          int recoveredValue2079 = (int)(recoveredValue2075);
                                          recoveredValue1279 = recoveredValue2076;
                                          recoveredValue1280 = recoveredValue2077;
                                          recoveredValue1281 = recoveredValue2078;
                                          recoveredValue1282 = recoveredValue2079;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Point recoveredValue2080 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue2081 = ((java.awt.Point)(recoveredValue2080)).y;
                                          java.awt.Rectangle recoveredValue2082 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue2083 = ((java.awt.Rectangle)(recoveredValue2082)).y;
                                          int recoveredValue2084 = (recoveredValue2052 - recoveredValue2083);
                                          int recoveredValue2085 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue2086 = (recoveredValue2084 / recoveredValue2085);
                                          int recoveredValue2087 = (recoveredValue2081 + recoveredValue2086);
                                          int recoveredValue2088 = recoveredValue2087;
                                          if (recoveredValue2087 >= recoveredValue10) {
                                             if (recoveredValue2088 <= recoveredValue14) {
                                                if (recoveredValue1271 == 0) {
                                                   int recoveredValue2089 = recoveredValue67;
                                                   int recoveredValue2090 = recoveredValue21;
                                                   int recoveredValue2092 = (int)(recoveredValue2089);
                                                   int recoveredValue2093 = (int)(recoveredValue2090);
                                                   int recoveredValue2094 = (int)(recoveredValue21);
                                                   int recoveredValue2123;
                                                   int recoveredValue2124;
                                                   loopExitrecoveredValue2091: {
                                             looprecoveredValue2095: while (true) {
                                                      int recoveredValue2096 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue2094 >= recoveredValue2096) {
                                                         recoveredValue2123 = (int)(recoveredValue2092);
                                             recoveredValue2124 = (int)(recoveredValue2093);
                                                         break loopExitrecoveredValue2091;
                                                      } else {
                                                         int[] recoveredValue2098 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue2092), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue2093), (int)(recoveredValue2088), (int[])(recoveredValue82));
                                                            int recoveredValue2099 = (recoveredValue2092 + recoveredValue71);
                                                            int recoveredValue2100 = recoveredValue2099;
                                                            int recoveredValue2101 = (recoveredValue2093 + recoveredValue27);
                                                            int recoveredValue2102 = recoveredValue2101;
                                                            int recoveredValue2103 = (int)(recoveredValue2100);
                                                            int recoveredValue2104 = (int)(recoveredValue2102);
                                                            int recoveredValue2105 = (int)(recoveredValue2101);
                                                            recoveredValue2092 = recoveredValue2103;
                                                            recoveredValue2093 = recoveredValue2104;
                                                            recoveredValue2094 = recoveredValue2105;
                                                            continue looprecoveredValue2095;
                                                         } else {
                                                            int recoveredValue2106 = 0;
                                                            int recoveredValue2107 = (int)(recoveredValue2106);
                                                            int recoveredValue2108 = (int)(0);
                                                            looprecoveredValue2109: while (true) {
                                                               if (recoveredValue2108 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue2093), (int)(recoveredValue2088), (int[])(recoveredValue82));
                                                                  int recoveredValue2110 = (recoveredValue2092 + recoveredValue71);
                                                                  int recoveredValue2111 = recoveredValue2110;
                                                                  int recoveredValue2112 = (recoveredValue2093 + recoveredValue27);
                                                                  int recoveredValue2113 = recoveredValue2112;
                                                                  int recoveredValue2114 = (int)(recoveredValue2111);
                                                                  int recoveredValue2115 = (int)(recoveredValue2113);
                                                                  int recoveredValue2116 = (int)(recoveredValue2112);
                                                                  recoveredValue2092 = recoveredValue2114;
                                                                  recoveredValue2093 = recoveredValue2115;
                                                                  recoveredValue2094 = recoveredValue2116;
                                                                  continue looprecoveredValue2095;
                                                               } else {
                                                                  int[] recoveredValue2117 = recoveredValue1258[recoveredValue2107];
                                                                  int recoveredValue2118 = recoveredValue82[recoveredValue2107];
                                                                  int recoveredValue2119 = recoveredValue2117[recoveredValue2118];
                                                                  int recoveredValue2120 = recoveredValue2107 + (1);
                                                                  recoveredValue82[recoveredValue2107] = recoveredValue2119;
                                                                  int recoveredValue2121 = (int)(recoveredValue2120);
                                                                  int recoveredValue2122 = (int)(recoveredValue2120);
                                                                  recoveredValue2107 = recoveredValue2121;
                                                                  recoveredValue2108 = recoveredValue2122;
                                                                  continue looprecoveredValue2109;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue2125 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue2126 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2125), (int)(recoveredValue21), (int)(recoveredValue2088), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2126));
                                                   boolean recoveredValue2127 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue2127 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue2128 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue2129 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue2130 = (byte[])(recoveredValue1295);
                                                   int recoveredValue2131 = (int)(recoveredValue2128);
                                                   int recoveredValue2132 = (int)(recoveredValue2128);
                                                   recoveredValue1279 = recoveredValue2129;
                                                   recoveredValue1280 = recoveredValue2130;
                                                   recoveredValue1281 = recoveredValue2131;
                                                   recoveredValue1282 = recoveredValue2132;
                                                   continue looprecoveredValue1283;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue2088), (java.awt.image.Raster)(recoveredValue1277));
                                                   java.awt.image.BufferedImage recoveredValue2133 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue2134 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2133), (int)(recoveredValue21), (int)(recoveredValue2088), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2134));
                                                   boolean recoveredValue2135 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue2135 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue2136 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue2137 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue2138 = (byte[])(recoveredValue1295);
                                                   int recoveredValue2139 = (int)(recoveredValue2136);
                                                   int recoveredValue2140 = (int)(recoveredValue2136);
                                                   recoveredValue1279 = recoveredValue2137;
                                                   recoveredValue1280 = recoveredValue2138;
                                                   recoveredValue1281 = recoveredValue2139;
                                                   recoveredValue1282 = recoveredValue2140;
                                                   continue looprecoveredValue1283;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue2141 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue2141));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue2142 = recoveredValue1281 + (1);
                                             byte[] recoveredValue2143 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue2144 = (byte[])(recoveredValue1295);
                                             int recoveredValue2145 = (int)(recoveredValue2142);
                                             int recoveredValue2146 = (int)(recoveredValue2142);
                                             recoveredValue1279 = recoveredValue2143;
                                             recoveredValue1280 = recoveredValue2144;
                                             recoveredValue1281 = recoveredValue2145;
                                             recoveredValue1282 = recoveredValue2146;
                                             continue looprecoveredValue1283;
                                          }
                                       }
                                    }
                                 }
                              }
                              }
                              case 4: {
                              com.spire.presentation.packages.sprkjea.spr_u2529__u00AC__uFEFF__u2014_((byte[])(recoveredValue1294), (int)(0), (byte[])(recoveredValue1295), (int)(0), (int)(recoveredValue49), (int)(recoveredValue44));
                              if (recoveredValue32 >= 16) {
                                 int recoveredValue2147 = 0;
                                 int recoveredValue2148 = 0;
                                 int recoveredValue2149 = (int)(recoveredValue2147);
                                 int recoveredValue2150 = (int)(recoveredValue2148);
                                 int recoveredValue2151 = (int)(0);
                                 looprecoveredValue2152: while (true) {
                                    if (recoveredValue2151 >= recoveredValue55) {
                                       int recoveredValue2153 = (recoveredValue1281 * arg4);
                                       int recoveredValue2154 = (recoveredValue2153 + arg2);
                                       int recoveredValue2155 = recoveredValue2154;
                                       java.awt.Rectangle recoveredValue2156 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue2157 = ((java.awt.Rectangle)(recoveredValue2156)).y;
                                       if (recoveredValue2154 < recoveredValue2157) {
                                          int recoveredValue2158 = recoveredValue1281 + (1);
                                          byte[] recoveredValue2159 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue2160 = (byte[])(recoveredValue1295);
                                          int recoveredValue2161 = (int)(recoveredValue2158);
                                          int recoveredValue2162 = (int)(recoveredValue2158);
                                          recoveredValue1279 = recoveredValue2159;
                                          recoveredValue1280 = recoveredValue2160;
                                          recoveredValue1281 = recoveredValue2161;
                                          recoveredValue1282 = recoveredValue2162;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Rectangle recoveredValue2163 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue2164 = ((java.awt.Rectangle)(recoveredValue2163)).y;
                                          java.awt.Rectangle recoveredValue2165 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue2166 = ((java.awt.Rectangle)(recoveredValue2165)).height;
                                          int recoveredValue2167 = (recoveredValue2164 + recoveredValue2166);
                                          if (recoveredValue2155 >= recoveredValue2167) {
                                             int recoveredValue2168 = recoveredValue1281 + (1);
                                             byte[] recoveredValue2169 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue2170 = (byte[])(recoveredValue1295);
                                             int recoveredValue2171 = (int)(recoveredValue2168);
                                             int recoveredValue2172 = (int)(recoveredValue2168);
                                             recoveredValue1279 = recoveredValue2169;
                                             recoveredValue1280 = recoveredValue2170;
                                             recoveredValue1281 = recoveredValue2171;
                                             recoveredValue1282 = recoveredValue2172;
                                             continue looprecoveredValue1283;
                                          } else {
                                             java.awt.Rectangle recoveredValue2173 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                             int recoveredValue2174 = ((java.awt.Rectangle)(recoveredValue2173)).y;
                                             int recoveredValue2175 = (recoveredValue2155 - recoveredValue2174);
                                             int recoveredValue2176 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                             int recoveredValue2177 = (recoveredValue2175 % recoveredValue2176);
                                             if (recoveredValue2177 != 0) {
                                                int recoveredValue2178 = recoveredValue1281 + (1);
                                                byte[] recoveredValue2179 = (byte[])(recoveredValue1294);
                                                byte[] recoveredValue2180 = (byte[])(recoveredValue1295);
                                                int recoveredValue2181 = (int)(recoveredValue2178);
                                                int recoveredValue2182 = (int)(recoveredValue2178);
                                                recoveredValue1279 = recoveredValue2179;
                                                recoveredValue1280 = recoveredValue2180;
                                                recoveredValue1281 = recoveredValue2181;
                                                recoveredValue1282 = recoveredValue2182;
                                                continue looprecoveredValue1283;
                                             } else {
                                                java.awt.Point recoveredValue2183 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                                int recoveredValue2184 = ((java.awt.Point)(recoveredValue2183)).y;
                                                java.awt.Rectangle recoveredValue2185 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                                int recoveredValue2186 = ((java.awt.Rectangle)(recoveredValue2185)).y;
                                                int recoveredValue2187 = (recoveredValue2155 - recoveredValue2186);
                                                int recoveredValue2188 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                                int recoveredValue2189 = (recoveredValue2187 / recoveredValue2188);
                                                int recoveredValue2190 = (recoveredValue2184 + recoveredValue2189);
                                                int recoveredValue2191 = recoveredValue2190;
                                                if (recoveredValue2190 >= recoveredValue10) {
                                                   if (recoveredValue2191 <= recoveredValue14) {
                                                      if (recoveredValue1271 == 0) {
                                                         int recoveredValue2192 = recoveredValue67;
                                                         int recoveredValue2193 = recoveredValue21;
                                                         int recoveredValue2195 = (int)(recoveredValue2192);
                                                         int recoveredValue2196 = (int)(recoveredValue2193);
                                                         int recoveredValue2197 = (int)(recoveredValue21);
                                                         int recoveredValue2226;
                                                         int recoveredValue2227;
                                                         loopExitrecoveredValue2194: {
                                                   looprecoveredValue2198: while (true) {
                                                            int recoveredValue2199 = (recoveredValue21 + recoveredValue25);
                                                            if (recoveredValue2197 >= recoveredValue2199) {
                                                               recoveredValue2226 = (int)(recoveredValue2195);
                                                   recoveredValue2227 = (int)(recoveredValue2196);
                                                               break loopExitrecoveredValue2194;
                                                            } else {
                                                               int[] recoveredValue2201 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue2195), (int)(0), (int[])(recoveredValue82));
                                                               if (recoveredValue140 == 0) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue2196), (int)(recoveredValue2191), (int[])(recoveredValue82));
                                                                  int recoveredValue2202 = (recoveredValue2195 + recoveredValue71);
                                                                  int recoveredValue2203 = recoveredValue2202;
                                                                  int recoveredValue2204 = (recoveredValue2196 + recoveredValue27);
                                                                  int recoveredValue2205 = recoveredValue2204;
                                                                  int recoveredValue2206 = (int)(recoveredValue2203);
                                                                  int recoveredValue2207 = (int)(recoveredValue2205);
                                                                  int recoveredValue2208 = (int)(recoveredValue2204);
                                                                  recoveredValue2195 = recoveredValue2206;
                                                                  recoveredValue2196 = recoveredValue2207;
                                                                  recoveredValue2197 = recoveredValue2208;
                                                                  continue looprecoveredValue2198;
                                                               } else {
                                                                  int recoveredValue2209 = 0;
                                                                  int recoveredValue2210 = (int)(recoveredValue2209);
                                                                  int recoveredValue2211 = (int)(0);
                                                                  looprecoveredValue2212: while (true) {
                                                                     if (recoveredValue2211 >= recoveredValue125) {
                                                                        ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue2196), (int)(recoveredValue2191), (int[])(recoveredValue82));
                                                                        int recoveredValue2213 = (recoveredValue2195 + recoveredValue71);
                                                                        int recoveredValue2214 = recoveredValue2213;
                                                                        int recoveredValue2215 = (recoveredValue2196 + recoveredValue27);
                                                                        int recoveredValue2216 = recoveredValue2215;
                                                                        int recoveredValue2217 = (int)(recoveredValue2214);
                                                                        int recoveredValue2218 = (int)(recoveredValue2216);
                                                                        int recoveredValue2219 = (int)(recoveredValue2215);
                                                                        recoveredValue2195 = recoveredValue2217;
                                                                        recoveredValue2196 = recoveredValue2218;
                                                                        recoveredValue2197 = recoveredValue2219;
                                                                        continue looprecoveredValue2198;
                                                                     } else {
                                                                        int[] recoveredValue2220 = recoveredValue1258[recoveredValue2210];
                                                                        int recoveredValue2221 = recoveredValue82[recoveredValue2210];
                                                                        int recoveredValue2222 = recoveredValue2220[recoveredValue2221];
                                                                        int recoveredValue2223 = recoveredValue2210 + (1);
                                                                        recoveredValue82[recoveredValue2210] = recoveredValue2222;
                                                                        int recoveredValue2224 = (int)(recoveredValue2223);
                                                                        int recoveredValue2225 = (int)(recoveredValue2223);
                                                                        recoveredValue2210 = recoveredValue2224;
                                                                        recoveredValue2211 = recoveredValue2225;
                                                                        continue looprecoveredValue2212;
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                         }
                                                         java.awt.image.BufferedImage recoveredValue2228 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue2229 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2228), (int)(recoveredValue21), (int)(recoveredValue2191), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2229));
                                                         boolean recoveredValue2230 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue2230 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue2231 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue2232 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue2233 = (byte[])(recoveredValue1295);
                                                         int recoveredValue2234 = (int)(recoveredValue2231);
                                                         int recoveredValue2235 = (int)(recoveredValue2231);
                                                         recoveredValue1279 = recoveredValue2232;
                                                         recoveredValue1280 = recoveredValue2233;
                                                         recoveredValue1281 = recoveredValue2234;
                                                         recoveredValue1282 = recoveredValue2235;
                                                         continue looprecoveredValue1283;
                                                      } else {
                                                         ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue2191), (java.awt.image.Raster)(recoveredValue1277));
                                                         java.awt.image.BufferedImage recoveredValue2236 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                         int[] recoveredValue2237 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                         ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2236), (int)(recoveredValue21), (int)(recoveredValue2191), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2237));
                                                         boolean recoveredValue2238 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                         if (!((recoveredValue2238 ? 1 : 0) == 0)) {
                                                            return;
                                                         }
                                                         int recoveredValue2239 = recoveredValue1281 + (1);
                                                         byte[] recoveredValue2240 = (byte[])(recoveredValue1294);
                                                         byte[] recoveredValue2241 = (byte[])(recoveredValue1295);
                                                         int recoveredValue2242 = (int)(recoveredValue2239);
                                                         int recoveredValue2243 = (int)(recoveredValue2239);
                                                         recoveredValue1279 = recoveredValue2240;
                                                         recoveredValue1280 = recoveredValue2241;
                                                         recoveredValue1281 = recoveredValue2242;
                                                         recoveredValue1282 = recoveredValue2243;
                                                         continue looprecoveredValue1283;
                                                      }
                                                   } else {
                                                      java.awt.image.BufferedImage recoveredValue2244 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                      ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue2244));
                                                      return;
                                                   }
                                                } else {
                                                   int recoveredValue2245 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue2246 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue2247 = (byte[])(recoveredValue1295);
                                                   int recoveredValue2248 = (int)(recoveredValue2245);
                                                   int recoveredValue2249 = (int)(recoveredValue2245);
                                                   recoveredValue1279 = recoveredValue2246;
                                                   recoveredValue1280 = recoveredValue2247;
                                                   recoveredValue1281 = recoveredValue2248;
                                                   recoveredValue1282 = recoveredValue2249;
                                                   continue looprecoveredValue1283;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       byte recoveredValue2250 = recoveredValue1294[recoveredValue2149];
                                       int recoveredValue2251 = (recoveredValue2250 << 8);
                                       int recoveredValue2252 = (recoveredValue2149 + 1);
                                       byte recoveredValue2253 = recoveredValue1294[recoveredValue2252];
                                       int recoveredValue2254 = (recoveredValue2253 & 255);
                                       int recoveredValue2255 = (recoveredValue2251 | recoveredValue2254);
                                       short recoveredValue2256 = (short)(recoveredValue2255);
                                       int recoveredValue2257 = recoveredValue2149 + (2);
                                       recoveredValue96[recoveredValue2150] = recoveredValue2256;
                                       int recoveredValue2258 = recoveredValue2150 + (1);
                                       int recoveredValue2259 = (int)(recoveredValue2257);
                                       int recoveredValue2260 = (int)(recoveredValue2258);
                                       int recoveredValue2261 = (int)(recoveredValue2258);
                                       recoveredValue2149 = recoveredValue2259;
                                       recoveredValue2150 = recoveredValue2260;
                                       recoveredValue2151 = recoveredValue2261;
                                       continue looprecoveredValue2152;
                                    }
                                 }
                              } else {
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue1294), (int)(0), (java.lang.Object)(recoveredValue95), (int)(0), (int)(recoveredValue49));
                                 int recoveredValue2262 = (recoveredValue1281 * arg4);
                                 int recoveredValue2263 = (recoveredValue2262 + arg2);
                                 int recoveredValue2264 = recoveredValue2263;
                                 java.awt.Rectangle recoveredValue2265 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                 int recoveredValue2266 = ((java.awt.Rectangle)(recoveredValue2265)).y;
                                 if (recoveredValue2263 < recoveredValue2266) {
                                    int recoveredValue2267 = recoveredValue1281 + (1);
                                    byte[] recoveredValue2268 = (byte[])(recoveredValue1294);
                                    byte[] recoveredValue2269 = (byte[])(recoveredValue1295);
                                    int recoveredValue2270 = (int)(recoveredValue2267);
                                    int recoveredValue2271 = (int)(recoveredValue2267);
                                    recoveredValue1279 = recoveredValue2268;
                                    recoveredValue1280 = recoveredValue2269;
                                    recoveredValue1281 = recoveredValue2270;
                                    recoveredValue1282 = recoveredValue2271;
                                    continue looprecoveredValue1283;
                                 } else {
                                    java.awt.Rectangle recoveredValue2272 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue2273 = ((java.awt.Rectangle)(recoveredValue2272)).y;
                                    java.awt.Rectangle recoveredValue2274 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                    int recoveredValue2275 = ((java.awt.Rectangle)(recoveredValue2274)).height;
                                    int recoveredValue2276 = (recoveredValue2273 + recoveredValue2275);
                                    if (recoveredValue2264 >= recoveredValue2276) {
                                       int recoveredValue2277 = recoveredValue1281 + (1);
                                       byte[] recoveredValue2278 = (byte[])(recoveredValue1294);
                                       byte[] recoveredValue2279 = (byte[])(recoveredValue1295);
                                       int recoveredValue2280 = (int)(recoveredValue2277);
                                       int recoveredValue2281 = (int)(recoveredValue2277);
                                       recoveredValue1279 = recoveredValue2278;
                                       recoveredValue1280 = recoveredValue2279;
                                       recoveredValue1281 = recoveredValue2280;
                                       recoveredValue1282 = recoveredValue2281;
                                       continue looprecoveredValue1283;
                                    } else {
                                       java.awt.Rectangle recoveredValue2282 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                       int recoveredValue2283 = ((java.awt.Rectangle)(recoveredValue2282)).y;
                                       int recoveredValue2284 = (recoveredValue2264 - recoveredValue2283);
                                       int recoveredValue2285 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                       int recoveredValue2286 = (recoveredValue2284 % recoveredValue2285);
                                       if (recoveredValue2286 != 0) {
                                          int recoveredValue2287 = recoveredValue1281 + (1);
                                          byte[] recoveredValue2288 = (byte[])(recoveredValue1294);
                                          byte[] recoveredValue2289 = (byte[])(recoveredValue1295);
                                          int recoveredValue2290 = (int)(recoveredValue2287);
                                          int recoveredValue2291 = (int)(recoveredValue2287);
                                          recoveredValue1279 = recoveredValue2288;
                                          recoveredValue1280 = recoveredValue2289;
                                          recoveredValue1281 = recoveredValue2290;
                                          recoveredValue1282 = recoveredValue2291;
                                          continue looprecoveredValue1283;
                                       } else {
                                          java.awt.Point recoveredValue2292 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u00A7_;
                                          int recoveredValue2293 = ((java.awt.Point)(recoveredValue2292)).y;
                                          java.awt.Rectangle recoveredValue2294 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2243_;
                                          int recoveredValue2295 = ((java.awt.Rectangle)(recoveredValue2294)).y;
                                          int recoveredValue2296 = (recoveredValue2264 - recoveredValue2295);
                                          int recoveredValue2297 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2021_;
                                          int recoveredValue2298 = (recoveredValue2296 / recoveredValue2297);
                                          int recoveredValue2299 = (recoveredValue2293 + recoveredValue2298);
                                          int recoveredValue2300 = recoveredValue2299;
                                          if (recoveredValue2299 >= recoveredValue10) {
                                             if (recoveredValue2300 <= recoveredValue14) {
                                                if (recoveredValue1271 == 0) {
                                                   int recoveredValue2301 = recoveredValue67;
                                                   int recoveredValue2302 = recoveredValue21;
                                                   int recoveredValue2304 = (int)(recoveredValue2301);
                                                   int recoveredValue2305 = (int)(recoveredValue2302);
                                                   int recoveredValue2306 = (int)(recoveredValue21);
                                                   int recoveredValue2335;
                                                   int recoveredValue2336;
                                                   loopExitrecoveredValue2303: {
                                             looprecoveredValue2307: while (true) {
                                                      int recoveredValue2308 = (recoveredValue21 + recoveredValue25);
                                                      if (recoveredValue2306 >= recoveredValue2308) {
                                                         recoveredValue2335 = (int)(recoveredValue2304);
                                             recoveredValue2336 = (int)(recoveredValue2305);
                                                         break loopExitrecoveredValue2303;
                                                      } else {
                                                         int[] recoveredValue2310 = ((java.awt.image.WritableRaster)(recoveredValue1277)).getPixel((int)(recoveredValue2304), (int)(0), (int[])(recoveredValue82));
                                                         if (recoveredValue140 == 0) {
                                                            ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue2305), (int)(recoveredValue2300), (int[])(recoveredValue82));
                                                            int recoveredValue2311 = (recoveredValue2304 + recoveredValue71);
                                                            int recoveredValue2312 = recoveredValue2311;
                                                            int recoveredValue2313 = (recoveredValue2305 + recoveredValue27);
                                                            int recoveredValue2314 = recoveredValue2313;
                                                            int recoveredValue2315 = (int)(recoveredValue2312);
                                                            int recoveredValue2316 = (int)(recoveredValue2314);
                                                            int recoveredValue2317 = (int)(recoveredValue2313);
                                                            recoveredValue2304 = recoveredValue2315;
                                                            recoveredValue2305 = recoveredValue2316;
                                                            recoveredValue2306 = recoveredValue2317;
                                                            continue looprecoveredValue2307;
                                                         } else {
                                                            int recoveredValue2318 = 0;
                                                            int recoveredValue2319 = (int)(recoveredValue2318);
                                                            int recoveredValue2320 = (int)(0);
                                                            looprecoveredValue2321: while (true) {
                                                               if (recoveredValue2320 >= recoveredValue125) {
                                                                  ((java.awt.image.WritableRaster)(recoveredValue119)).setPixel((int)(recoveredValue2305), (int)(recoveredValue2300), (int[])(recoveredValue82));
                                                                  int recoveredValue2322 = (recoveredValue2304 + recoveredValue71);
                                                                  int recoveredValue2323 = recoveredValue2322;
                                                                  int recoveredValue2324 = (recoveredValue2305 + recoveredValue27);
                                                                  int recoveredValue2325 = recoveredValue2324;
                                                                  int recoveredValue2326 = (int)(recoveredValue2323);
                                                                  int recoveredValue2327 = (int)(recoveredValue2325);
                                                                  int recoveredValue2328 = (int)(recoveredValue2324);
                                                                  recoveredValue2304 = recoveredValue2326;
                                                                  recoveredValue2305 = recoveredValue2327;
                                                                  recoveredValue2306 = recoveredValue2328;
                                                                  continue looprecoveredValue2307;
                                                               } else {
                                                                  int[] recoveredValue2329 = recoveredValue1258[recoveredValue2319];
                                                                  int recoveredValue2330 = recoveredValue82[recoveredValue2319];
                                                                  int recoveredValue2331 = recoveredValue2329[recoveredValue2330];
                                                                  int recoveredValue2332 = recoveredValue2319 + (1);
                                                                  recoveredValue82[recoveredValue2319] = recoveredValue2331;
                                                                  int recoveredValue2333 = (int)(recoveredValue2332);
                                                                  int recoveredValue2334 = (int)(recoveredValue2332);
                                                                  recoveredValue2319 = recoveredValue2333;
                                                                  recoveredValue2320 = recoveredValue2334;
                                                                  continue looprecoveredValue2321;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                   }
                                                   java.awt.image.BufferedImage recoveredValue2337 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue2338 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2337), (int)(recoveredValue21), (int)(recoveredValue2300), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2338));
                                                   boolean recoveredValue2339 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue2339 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue2340 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue2341 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue2342 = (byte[])(recoveredValue1295);
                                                   int recoveredValue2343 = (int)(recoveredValue2340);
                                                   int recoveredValue2344 = (int)(recoveredValue2340);
                                                   recoveredValue1279 = recoveredValue2341;
                                                   recoveredValue1280 = recoveredValue2342;
                                                   recoveredValue1281 = recoveredValue2343;
                                                   recoveredValue1282 = recoveredValue2344;
                                                   continue looprecoveredValue1283;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue119)).setRect((int)(recoveredValue21), (int)(recoveredValue2300), (java.awt.image.Raster)(recoveredValue1277));
                                                   java.awt.image.BufferedImage recoveredValue2345 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                   int[] recoveredValue2346 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u203C_;
                                                   ((com.spire.presentation.packages.sprkjea)(this)).processImageUpdate((java.awt.image.BufferedImage)(recoveredValue2345), (int)(recoveredValue21), (int)(recoveredValue2300), (int)(recoveredValue25), (int)(1), (int)(recoveredValue27), (int)(recoveredValue29), (int[])(recoveredValue2346));
                                                   boolean recoveredValue2347 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
                                                   if (!((recoveredValue2347 ? 1 : 0) == 0)) {
                                                      return;
                                                   }
                                                   int recoveredValue2348 = recoveredValue1281 + (1);
                                                   byte[] recoveredValue2349 = (byte[])(recoveredValue1294);
                                                   byte[] recoveredValue2350 = (byte[])(recoveredValue1295);
                                                   int recoveredValue2351 = (int)(recoveredValue2348);
                                                   int recoveredValue2352 = (int)(recoveredValue2348);
                                                   recoveredValue1279 = recoveredValue2349;
                                                   recoveredValue1280 = recoveredValue2350;
                                                   recoveredValue1281 = recoveredValue2351;
                                                   recoveredValue1282 = recoveredValue2352;
                                                   continue looprecoveredValue1283;
                                                }
                                             } else {
                                                java.awt.image.BufferedImage recoveredValue2353 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2020_;
                                                ((com.spire.presentation.packages.sprkjea)(this)).processPassComplete((java.awt.image.BufferedImage)(recoveredValue2353));
                                                return;
                                             }
                                          } else {
                                             int recoveredValue2354 = recoveredValue1281 + (1);
                                             byte[] recoveredValue2355 = (byte[])(recoveredValue1294);
                                             byte[] recoveredValue2356 = (byte[])(recoveredValue1295);
                                             int recoveredValue2357 = (int)(recoveredValue2354);
                                             int recoveredValue2358 = (int)(recoveredValue2354);
                                             recoveredValue1279 = recoveredValue2355;
                                             recoveredValue1280 = recoveredValue2356;
                                             recoveredValue1281 = recoveredValue2357;
                                             recoveredValue1282 = recoveredValue2358;
                                             continue looprecoveredValue1283;
                                          }
                                       }
                                    }
                                 }
                              }
                              }
                              default: {
                              javax.imageio.IIOException recoveredValue2370 = new javax.imageio.IIOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(("(O\u0016O\u0012V\u0013\u0001\u000fN\n\u0001\u001bH\u0011U\u0018S]U\u0004Q\u0018\u0001U\u001c]"))))))))).append((int)(recoveredValue1287))))).append((java.lang.String)((com.spire.presentation.packages.sprjas.spr_u2156__u201C_((java.lang.String)(("*\u0004"))))))))).toString())));
                              throw recoveredValue2370;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue2371 = recoveredValue123[recoveredValue1260];
                     int recoveredValue2372 = (1 << recoveredValue2371);
                     int recoveredValue2373 = (recoveredValue2372 - 1);
                     int recoveredValue2374 = recoveredValue2373;
                     int recoveredValue2375 = (recoveredValue1254 + 1);
                     int[] recoveredValue2376 = new int[recoveredValue2375];
                     ((java.lang.Object[])(recoveredValue1258))[recoveredValue1260] = recoveredValue2376;
                     int recoveredValue2377 = 0;
                     int recoveredValue2378 = (int)(recoveredValue2377);
                     int recoveredValue2379 = (int)(0);
                     looprecoveredValue2380: while (true) {
                        if (recoveredValue2379 > recoveredValue1254) {
                           int recoveredValue2381 = recoveredValue1260 + (1);
                           int recoveredValue2382 = (int)(recoveredValue2381);
                           int recoveredValue2383 = (int)(recoveredValue2381);
                           recoveredValue1260 = recoveredValue2382;
                           recoveredValue1261 = recoveredValue2383;
                           continue looprecoveredValue1262;
                        } else {
                           int[] recoveredValue2384 = recoveredValue1258[recoveredValue1260];
                           int recoveredValue2385 = (recoveredValue2378 * recoveredValue2374);
                           int recoveredValue2386 = (recoveredValue2385 + recoveredValue1256);
                           int recoveredValue2387 = (recoveredValue2386 / recoveredValue1254);
                           int recoveredValue2388 = recoveredValue2378 + (1);
                           recoveredValue2384[recoveredValue2378] = recoveredValue2387;
                           int recoveredValue2389 = (int)(recoveredValue2388);
                           int recoveredValue2390 = (int)(recoveredValue2388);
                           recoveredValue2378 = recoveredValue2389;
                           recoveredValue2379 = recoveredValue2390;
                           continue looprecoveredValue2380;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue2391 = 0;
            int recoveredValue2392 = (int)(recoveredValue2391);
            int recoveredValue2393 = (int)(0);
            looprecoveredValue2394: while (true) {
               if (recoveredValue2393 >= arg6) {
                  return;
               } else {
                  this.spr_u2507__u00A9__uFEFF__u2014_((int)(arg5));
                  java.io.DataInputStream recoveredValue2395 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2327_;
                  int recoveredValue2396 = recoveredValue2392 + (1);
                  int recoveredValue2397 = (1 + recoveredValue49);
                  int recoveredValue2398 = ((java.io.DataInputStream)(recoveredValue2395)).skipBytes((int)(recoveredValue2397));
                  int recoveredValue2399 = (int)(recoveredValue2396);
                  int recoveredValue2400 = (int)(recoveredValue2396);
                  recoveredValue2392 = recoveredValue2399;
                  recoveredValue2393 = recoveredValue2400;
                  continue looprecoveredValue2394;
               }
            }
         }
      }
   }

   private static void spr_u250A__u00A9__uFEFF__u2014_(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg4) {
            return;
         } else {
            int recoveredValue4 = (recoveredValue1 + arg1);
            byte recoveredValue5 = arg0[recoveredValue4];
            int recoveredValue6 = (recoveredValue5 & 255);
            int recoveredValue7 = recoveredValue6;
            int recoveredValue8 = (recoveredValue1 + arg3);
            byte recoveredValue9 = arg2[recoveredValue8];
            int recoveredValue10 = (recoveredValue9 & 255);
            int recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (recoveredValue1 + arg1);
            int recoveredValue13 = (recoveredValue7 + recoveredValue11);
            byte recoveredValue14 = (byte)(recoveredValue13);
            int recoveredValue15 = recoveredValue1 + (1);
            arg0[recoveredValue12] = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue15);
            recoveredValue1 = recoveredValue16;
            recoveredValue2 = recoveredValue17;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2507__u00A9__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u233B_;
      int recoveredValue1 = (recoveredValue0 + arg0);
      ((com.spire.presentation.packages.sprkjea)(this)).spr_u233B_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u233B_;
      float recoveredValue3 = (float)(recoveredValue2);
      float recoveredValue4 = (100.0F * recoveredValue3);
      int recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u201D_;
      float recoveredValue6 = (float)(recoveredValue5);
      float recoveredValue7 = (recoveredValue4 / recoveredValue6);
      ((com.spire.presentation.packages.sprkjea)(this)).processImageProgress((float)(recoveredValue7));
      return;
   }

   private java.awt.image.WritableRaster spr_u00AE__u00A9__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3, int arg4) {
      java.lang.Object recoveredValue0 = null;
      java.awt.Point recoveredValue2 = new java.awt.Point((int)(0), (int)(0));
      java.awt.Point recoveredValue3 = recoveredValue2;
      if (arg4 >= 8) {
         if (!(arg4 > 8)) {
            java.awt.image.DataBufferByte recoveredValue6 = new java.awt.image.DataBufferByte((int)(((arg1 * arg3))));
            java.awt.image.DataBufferByte recoveredValue7 = recoveredValue6;
            int[][] recoveredValue8 = com.spire.presentation.packages.sprkjea.spr_u232D_;
            int[] recoveredValue9 = recoveredValue8[arg2];
            java.awt.image.WritableRaster recoveredValue10 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue6), (int)(arg0), (int)(arg1), (int)(arg3), (int)(arg2), (int[])(recoveredValue9), (java.awt.Point)(recoveredValue3));
            java.awt.image.WritableRaster recoveredValue11 = recoveredValue10;
            return (java.awt.image.WritableRaster)(recoveredValue10);
         }
         java.awt.image.DataBufferUShort recoveredValue14 = new java.awt.image.DataBufferUShort((int)(((arg1 * arg3))));
         java.awt.image.DataBufferUShort recoveredValue15 = recoveredValue14;
         int[][] recoveredValue16 = com.spire.presentation.packages.sprkjea.spr_u232D_;
         int[] recoveredValue17 = recoveredValue16[arg2];
         java.awt.image.WritableRaster recoveredValue18 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue14), (int)(arg0), (int)(arg1), (int)(arg3), (int)(arg2), (int[])(recoveredValue17), (java.awt.Point)(recoveredValue3));
         java.awt.image.WritableRaster recoveredValue19 = recoveredValue18;
         return (java.awt.image.WritableRaster)(recoveredValue18);
      } else {
         if (!(arg2 != 1)) {
            java.awt.image.DataBufferByte recoveredValue22 = new java.awt.image.DataBufferByte((int)(((arg1 * arg3))));
            java.awt.image.DataBufferByte recoveredValue23 = recoveredValue22;
            java.awt.image.WritableRaster recoveredValue24 = java.awt.image.Raster.createPackedRaster((java.awt.image.DataBuffer)(recoveredValue22), (int)(arg0), (int)(arg1), (int)(arg4), (java.awt.Point)(recoveredValue3));
            java.awt.image.WritableRaster recoveredValue25 = recoveredValue24;
            return (java.awt.image.WritableRaster)(recoveredValue24);
         }
         if (!(arg4 > 8)) {
            java.awt.image.DataBufferByte recoveredValue28 = new java.awt.image.DataBufferByte((int)(((arg1 * arg3))));
            java.awt.image.DataBufferByte recoveredValue29 = recoveredValue28;
            int[][] recoveredValue30 = com.spire.presentation.packages.sprkjea.spr_u232D_;
            int[] recoveredValue31 = recoveredValue30[arg2];
            java.awt.image.WritableRaster recoveredValue32 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue28), (int)(arg0), (int)(arg1), (int)(arg3), (int)(arg2), (int[])(recoveredValue31), (java.awt.Point)(recoveredValue3));
            java.awt.image.WritableRaster recoveredValue33 = recoveredValue32;
            return (java.awt.image.WritableRaster)(recoveredValue32);
         }
         java.awt.image.DataBufferUShort recoveredValue36 = new java.awt.image.DataBufferUShort((int)(((arg1 * arg3))));
         java.awt.image.DataBufferUShort recoveredValue37 = recoveredValue36;
         int[][] recoveredValue38 = com.spire.presentation.packages.sprkjea.spr_u232D_;
         int[] recoveredValue39 = recoveredValue38[arg2];
         java.awt.image.WritableRaster recoveredValue40 = java.awt.image.Raster.createInterleavedRaster((java.awt.image.DataBuffer)(recoveredValue36), (int)(arg0), (int)(arg1), (int)(arg3), (int)(arg2), (int[])(recoveredValue39), (java.awt.Point)(recoveredValue3));
         java.awt.image.WritableRaster recoveredValue41 = recoveredValue40;
         return (java.awt.image.WritableRaster)(recoveredValue40);
      }
   }

   private static void spr_u2339__u00A9__uFEFF__u2014_(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4, int arg5) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg5) {
            int recoveredValue4 = arg5;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(arg5);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= arg4) {
                  return;
               } else {
                  int recoveredValue8 = (recoveredValue5 + arg1);
                  byte recoveredValue9 = arg0[recoveredValue8];
                  int recoveredValue10 = (recoveredValue9 & 255);
                  int recoveredValue11 = recoveredValue10;
                  int recoveredValue12 = (recoveredValue5 + arg1);
                  int recoveredValue13 = (recoveredValue12 - arg5);
                  byte recoveredValue14 = arg0[recoveredValue13];
                  int recoveredValue15 = (recoveredValue14 & 255);
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (recoveredValue5 + arg3);
                  byte recoveredValue18 = arg2[recoveredValue17];
                  int recoveredValue19 = (recoveredValue18 & 255);
                  int recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = (recoveredValue5 + arg1);
                  int recoveredValue22 = (recoveredValue16 + recoveredValue20);
                  int recoveredValue23 = (recoveredValue22 / 2);
                  int recoveredValue24 = (recoveredValue11 + recoveredValue23);
                  byte recoveredValue25 = (byte)(recoveredValue24);
                  int recoveredValue26 = recoveredValue5 + (1);
                  arg0[recoveredValue21] = recoveredValue25;
                  int recoveredValue27 = (int)(recoveredValue26);
                  int recoveredValue28 = (int)(recoveredValue26);
                  recoveredValue5 = recoveredValue27;
                  recoveredValue6 = recoveredValue28;
                  continue looprecoveredValue7;
               }
            }
         } else {
            int recoveredValue29 = (recoveredValue1 + arg1);
            byte recoveredValue30 = arg0[recoveredValue29];
            int recoveredValue31 = (recoveredValue30 & 255);
            int recoveredValue32 = recoveredValue31;
            int recoveredValue33 = (recoveredValue1 + arg3);
            byte recoveredValue34 = arg2[recoveredValue33];
            int recoveredValue35 = (recoveredValue34 & 255);
            int recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (recoveredValue1 + arg1);
            int recoveredValue38 = (recoveredValue36 / 2);
            int recoveredValue39 = (recoveredValue32 + recoveredValue38);
            byte recoveredValue40 = (byte)(recoveredValue39);
            int recoveredValue41 = recoveredValue1 + (1);
            arg0[recoveredValue37] = recoveredValue40;
            int recoveredValue42 = (int)(recoveredValue41);
            int recoveredValue43 = (int)(recoveredValue41);
            recoveredValue1 = recoveredValue42;
            recoveredValue2 = recoveredValue43;
            continue looprecoveredValue3;
         }
      }
   }

   private static void spr_u2046__u00AC__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, int arg3) {
      int recoveredValue0 = arg3;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(arg3);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (recoveredValue1 + arg1);
            byte recoveredValue5 = arg0[recoveredValue4];
            int recoveredValue6 = (recoveredValue5 & 255);
            int recoveredValue7 = recoveredValue6;
            int recoveredValue8 = (recoveredValue1 + arg1);
            int recoveredValue9 = (recoveredValue8 - arg3);
            byte recoveredValue10 = arg0[recoveredValue9];
            int recoveredValue11 = (recoveredValue10 & 255);
            int recoveredValue12 = (recoveredValue6 + recoveredValue11);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (recoveredValue1 + arg1);
            byte recoveredValue15 = (byte)(recoveredValue13);
            int recoveredValue16 = recoveredValue1 + (1);
            arg0[recoveredValue14] = recoveredValue15;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue1 = recoveredValue17;
            recoveredValue2 = recoveredValue18;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2523__u00AC__uFEFF__u2014_(int arg0, int arg1) throws java.io.IOException {
      if (arg0 == 0) {
         return;
      } else {
         if (!(arg1 != 0)) {
            return;
         }
         int[] recoveredValue0 = com.spire.presentation.packages.sprkjea.spr_u224C_;
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue1 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue2 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue1)).IHDR_colorType;
         int recoveredValue3 = recoveredValue0[recoveredValue2];
         int recoveredValue4 = (recoveredValue3 * arg0);
         com.sun.imageio.plugins.png.PNGMetadata recoveredValue5 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2018_;
         int recoveredValue6 = ((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue5)).IHDR_bitDepth;
         int recoveredValue7 = (recoveredValue4 * recoveredValue6);
         int recoveredValue8 = (recoveredValue7 + 7);
         int recoveredValue9 = (recoveredValue8 / 8);
         int recoveredValue10 = recoveredValue9;
         int recoveredValue11 = 0;
         int recoveredValue12 = (int)(recoveredValue11);
         int recoveredValue13 = (int)(0);
         looprecoveredValue14: while (true) {
            if (recoveredValue13 >= arg1) {
               return;
            } else {
               java.io.DataInputStream recoveredValue15 = ((com.spire.presentation.packages.sprkjea)(this)).spr_u2327_;
               int recoveredValue16 = (1 + recoveredValue10);
               int recoveredValue17 = ((java.io.DataInputStream)(recoveredValue15)).skipBytes((int)(recoveredValue16));
               boolean recoveredValue18 = ((com.spire.presentation.packages.sprkjea)(this)).abortRequested();
               if (!((recoveredValue18 ? 1 : 0) == 0)) {
                  return;
               }
               int recoveredValue19 = recoveredValue12 + (1);
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue19);
               recoveredValue12 = recoveredValue20;
               recoveredValue13 = recoveredValue21;
               continue looprecoveredValue14;
            }
         }
      }
   }

   private static void spr_u2529__u00AC__uFEFF__u2014_(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4, int arg5) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg5) {
            int recoveredValue4 = arg5;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(arg5);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= arg4) {
                  return;
               } else {
                  int recoveredValue8 = (recoveredValue5 + arg1);
                  byte recoveredValue9 = arg0[recoveredValue8];
                  int recoveredValue10 = (recoveredValue9 & 255);
                  int recoveredValue11 = recoveredValue10;
                  int recoveredValue12 = (recoveredValue5 + arg1);
                  int recoveredValue13 = (recoveredValue12 - arg5);
                  byte recoveredValue14 = arg0[recoveredValue13];
                  int recoveredValue15 = (recoveredValue14 & 255);
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (recoveredValue5 + arg3);
                  byte recoveredValue18 = arg2[recoveredValue17];
                  int recoveredValue19 = (recoveredValue18 & 255);
                  int recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = (recoveredValue5 + arg3);
                  int recoveredValue22 = (recoveredValue21 - arg5);
                  byte recoveredValue23 = arg2[recoveredValue22];
                  int recoveredValue24 = (recoveredValue23 & 255);
                  int recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = (recoveredValue5 + arg1);
                  int recoveredValue27 = com.spire.presentation.packages.sprkjea.spr_u253D__u2510_((int)(recoveredValue16), (int)(recoveredValue20), (int)(recoveredValue25));
                  int recoveredValue28 = (recoveredValue11 + recoveredValue27);
                  byte recoveredValue29 = (byte)(recoveredValue28);
                  int recoveredValue30 = recoveredValue5 + (1);
                  arg0[recoveredValue26] = recoveredValue29;
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (int)(recoveredValue30);
                  recoveredValue5 = recoveredValue31;
                  recoveredValue6 = recoveredValue32;
                  continue looprecoveredValue7;
               }
            }
         } else {
            int recoveredValue33 = (recoveredValue1 + arg1);
            byte recoveredValue34 = arg0[recoveredValue33];
            int recoveredValue35 = (recoveredValue34 & 255);
            int recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (recoveredValue1 + arg3);
            byte recoveredValue38 = arg2[recoveredValue37];
            int recoveredValue39 = (recoveredValue38 & 255);
            int recoveredValue40 = recoveredValue39;
            int recoveredValue41 = (recoveredValue1 + arg1);
            int recoveredValue42 = (recoveredValue36 + recoveredValue40);
            byte recoveredValue43 = (byte)(recoveredValue42);
            int recoveredValue44 = recoveredValue1 + (1);
            arg0[recoveredValue41] = recoveredValue43;
            int recoveredValue45 = (int)(recoveredValue44);
            int recoveredValue46 = (int)(recoveredValue44);
            recoveredValue1 = recoveredValue45;
            recoveredValue2 = recoveredValue46;
            continue looprecoveredValue3;
         }
      }
   }
}
