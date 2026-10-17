package com.spire.presentation.packages;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;

public class spribga implements sprxt {
   public static sprlzia spr_u2327_ ;
   public static byte[][] spr_u232B_;
   public static byte[][] spr_u2339_;
   public static byte[][] spr_u21A0_;
   public static byte[][] spr_u233B_;
   private static final sprtyo<String, sprvwfa> spr_u224C_ ;
   public static byte[][] spr_u232D_;
   public static sprlzia spr_u222E_ ;
   private static final sprtyo<String, sprlzia> spr_u232C_ ;
   private ImageWriter spr_u224B_;
   private static HashMap<sprlzia, sprfbga> spr_uFE34_ ;
   public static byte[][] spr_u2042_;
   public static sprlzia spr_u2030_ ;
   public static sprlzia spr_uFE3C_ ;
   public static byte[][] spr_u2023_;
   public static byte[][] spr_u2013_;
   public static byte[][] spr_uFEFF__u2014_;
   public static byte[][] spr_u00AC_;
   public static byte[][] spr_uFE3B_;
   public static sprlzia spr_u203B_ ;
   private static HashMap spr_u00A7_ ;
   public static byte[][] spr_u2046_;
   public static byte[][] spr_u2122_;
   public static byte[][] spr_u2021_;
   private int spr_u2022_;
   public static sprlzia spr_u00AE_ ;
   public static sprlzia spr_u00A9_ ;
   public static byte[][] spr_u2019_;
   public static sprlzia spr_u00B6_ ;
   public static byte[][] spr_u201C_;
   private static final sprlzia[] spr_u2018_;
   private boolean spr_u2020_;
   private sprclja spr_u2026_;
   private Object spr_u203C_;
   private ImageReader spr_u201D_ = null;
   private static HashMap spr_u2031_ ;

   public void spr_u00B6__u2046__uFEFF__u2014_/* $VF was: spr¶⁆﻿— */(ImageReader imagereader) {
      if ((this.spr_u201D_ = imagereader) != null) {
         if (imagereader.getOriginatingProvider() != null) {
            this.spr_u2026_ = spr_u2122__u2020__uFEFF__u2014_/* $VF was: spr™†﻿— */(imagereader.getOriginatingProvider().getMIMETypes());
         }
      }
   }

   public void spr_u322C__u20DD__u2046__uFEFF__u2014_/* $VF was: spr㈬⃝⁆﻿— */(sprwmja sprwmja) {
      try {
         this.spr_u2018__u2046__uFEFF__u2014_/* $VF was: spr‘⁆﻿— */(this.spr_u25D0__u2046__uFEFF__u2014_/* $VF was: spr◐⁆﻿— */(sprwmja), null);
      } catch (IOException ioexception) {
         throw new sprwdda(ioexception.getMessage(), ioexception);
      }
   }

   public void spr_u232D__u2046__uFEFF__u2014_/* $VF was: spr⌭⁆﻿— */(sprwmja sprwmja, ImageWriteParam imagewriteparam) {
      try {
         this.spr_u2018__u2046__uFEFF__u2014_/* $VF was: spr‘⁆﻿— */(this.spr_u25D0__u2046__uFEFF__u2014_/* $VF was: spr◐⁆﻿— */(sprwmja), imagewriteparam);
      } catch (IOException ioexception) {
         throw new sprwdda(ioexception.getMessage(), ioexception);
      }
   }

   public static spribga spr_u2020__u2046__uFEFF__u2014_/* $VF was: spr†⁆﻿— */(sprclja sprclja) {
      return spr_u254B__u2020__uFEFF__u2014_/* $VF was: spr╋†﻿— */(spr_u06E9__u2046__uFEFF__u2014_/* $VF was: spr۩⁆﻿— */(sprclja).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   public Object spr_u2513__u2046__uFEFF__u2014_/* $VF was: spr┓⁆﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public void dispose() {
      if (this.spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */() != null) {
         this.spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */().dispose();
         this.spr_u00B6__u2046__uFEFF__u2014_/* $VF was: spr¶⁆﻿— */(null);
      }

      if (this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */() != null) {
         this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().dispose();
         this.spr_u201C__u2046__uFEFF__u2014_/* $VF was: spr“⁆﻿— */(null);
      }
   }

   public static sprpnja spr_u2510__u2046__uFEFF__u2014_/* $VF was: spr┐⁆﻿— */(sprlzia sprlzia) {
      sprpnja sprpnja;
      if ((sprpnja = (sprpnja)spr_u215B__u2020__uFEFF__u2014_/* $VF was: spr⅛†﻿— */().get(sprlzia.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) == null) {
         sprclja sprclja;
         String s = (sprclja = spr_u2550__u2020__uFEFF__u2014_/* $VF was: spr═†﻿— */(sprlzia.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) != null ? sprclja.toString() : sprlzia.toString();
         String s1 = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u000b\u0012:Zx\u0001o\u0007xZ9\u0015-\u0017>\u000e\u007f\u001e:\u00190\u001e:\b\u007f\u0013,Z1\u0015+Z6\u0014,\u000e>\u00163\u001f;T"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         throw new sprmmia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      } else {
         return sprpnja;
      }
   }

   public ImageWriter spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */() {
      return this.spr_u224B_;
   }

   public static sprpnja spr_u222E__u2046__uFEFF__u2014_/* $VF was: spr∮⁆﻿— */(sprlzia sprlzia) {
      sprpnja sprpnja;
      if ((sprpnja = (sprpnja)spr_u258A__u2020__uFEFF__u2014_/* $VF was: spr▊†﻿— */().get(sprlzia.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) == null) {
         sprpnja = (sprpnja)spr_u258A__u2020__uFEFF__u2014_/* $VF was: spr▊†﻿— */().get(spr_u222E_.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }

      return sprpnja;
   }

   public static sprlzia spr_u06E9__u2046__uFEFF__u2014_/* $VF was: spr۩⁆﻿— */(sprclja sprclja) {
      if (sprclja == null) {
         return sprlzia.spr_u2026_;
      } else if (sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u25A8__u233A__uFEFF__u2014_/* $VF was: spr▨⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return spr_u00AE_;
      } else if (sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u06E9__u233A__uFEFF__u2014_/* $VF was: spr۩⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return spr_uFE3C_;
      } else if (sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_/* $VF was: spr↠⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return spr_u00A9_;
      } else if (sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return spr_u2030_;
      } else if (sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return spr_u00B6_;
      } else if (sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u2594__u2339__uFEFF__u2014_/* $VF was: spr▔⌹﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return spr_u203B_;
      } else if (sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return spr_u222E_;
      } else {
         return sprclja.spr_u2590__u2157_/* $VF was: spr▐⅗ */().equals(sprclja.spr_u2013__u222F__uFEFF__u2014_/* $VF was: spr–∯﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())
            ? spr_u2327_
            : sprlzia.spr_u2026_;
      }
   }

   public com.spire.presentation.packages.sprwmja spr_u2501__u2046__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.spribga)(this)).spr_u2022_;
      java.awt.Image recoveredValue1 = this.spr_u25A1__u2020__uFEFF__u2014_((int)(recoveredValue0));
      java.awt.Image recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 != null)) {
         return (com.spire.presentation.packages.sprwmja)(null);
      }
      java.lang.Object recoveredValue3 = null;
      java.lang.Object recoveredValue4 = null;
      java.lang.Object recoveredValue5 = (java.lang.Object)((java.lang.Object)(recoveredValue4));
      javax.imageio.metadata.IIOMetadata recoveredValue14;
      tryExitrecoveredValue6: {
try {
         int recoveredValue7 = ((com.spire.presentation.packages.spribga)(this)).spr_u2022_;
         javax.imageio.metadata.IIOMetadata recoveredValue8 = this.spr_u215F__u2020__uFEFF__u2014_((int)(recoveredValue7));
         javax.imageio.metadata.IIOMetadata recoveredValue9 = recoveredValue8;
         recoveredValue5 = (java.lang.Object)(recoveredValue9);
         recoveredValue14 = (javax.imageio.metadata.IIOMetadata)(recoveredValue9);
         break tryExitrecoveredValue6;
      } catch (java.lang.RuntimeException recoveredValue11) {
         java.lang.Object recoveredValue12 = recoveredValue5;
         recoveredValue14 = (javax.imageio.metadata.IIOMetadata)((javax.imageio.metadata.IIOMetadata)(recoveredValue12));
         break tryExitrecoveredValue6;
      }
      }
      java.lang.Object recoveredValue15 = null;
      java.awt.image.BufferedImage recoveredValue16 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue2));
      java.lang.String recoveredValue17 = "$\")\n";
      java.lang.String recoveredValue18 = com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
      java.lang.Object recoveredValue19 = ((java.awt.image.BufferedImage)(recoveredValue16)).getProperty((java.lang.String)(recoveredValue18));
      java.lang.Object recoveredValue20 = recoveredValue19;
      java.lang.Object recoveredValue21 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue22 = ((java.lang.Object)(recoveredValue19)).equals((java.lang.Object)(recoveredValue21));
      float[] recoveredValue46;
      joinrecoveredValue23: {
if ((recoveredValue22 ? 1 : 0) != 0) {
         java.lang.Object recoveredValue24 = ((com.spire.presentation.packages.spribga)(this)).spr_u2513__u2046__uFEFF__u2014_();
         javax.imageio.stream.ImageInputStream recoveredValue25 = (javax.imageio.stream.ImageInputStream)((java.lang.Object)(recoveredValue24));
         float[] recoveredValue26 = com.spire.presentation.packages.sprpdga.spr_u25A8__u2020__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(recoveredValue25));
         float[] recoveredValue27 = recoveredValue26;
         int recoveredValue28 = recoveredValue26.length;
         if (recoveredValue28 != 0) {
            recoveredValue46 = (float[])(recoveredValue27);
            break joinrecoveredValue23;
         } else {
            float[] recoveredValue30 = this.spr_u00AE__u250B_();
            float[] recoveredValue31 = recoveredValue30;
            recoveredValue46 = (float[])(recoveredValue31);
            break joinrecoveredValue23;
         }
      } else {
         java.lang.Float recoveredValue33 = (java.lang.Float)((java.lang.Object)(recoveredValue20));
         float recoveredValue34 = ((java.lang.Float)(recoveredValue33)).floatValue();
         float recoveredValue35 = recoveredValue34;
         java.awt.image.BufferedImage recoveredValue36 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue2));
         java.lang.String recoveredValue37 = ";\n6#";
         java.lang.String recoveredValue38 = com.spire.presentation.packages.sprjnn.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
         java.lang.Object recoveredValue39 = ((java.awt.image.BufferedImage)(recoveredValue36)).getProperty((java.lang.String)(recoveredValue38));
         java.lang.Float recoveredValue40 = (java.lang.Float)((java.lang.Object)(recoveredValue39));
         float recoveredValue41 = ((java.lang.Float)(recoveredValue40)).floatValue();
         float recoveredValue42 = recoveredValue41;
         float[] recoveredValue43 = new float[2];
         recoveredValue43[0] = recoveredValue35;
         recoveredValue43[1] = recoveredValue42;
         float[] recoveredValue44 = recoveredValue43;
         recoveredValue46 = (float[])(recoveredValue44);
         break joinrecoveredValue23;
      }
      }
      com.spire.presentation.packages.sprwmja recoveredValue52 = new com.spire.presentation.packages.sprwmja((java.awt.Image)(recoveredValue2), (java.awt.Image[])((java.awt.Image[])(recoveredValue3)), (com.spire.presentation.packages.sprclja)((((com.spire.presentation.packages.spribga)(this)).spr_u2525__u2506_())), (float)((recoveredValue46[0])), (float)((recoveredValue46[1])), (com.spire.presentation.packages.sprauja)((this.spr_u252F__u2046__uFEFF__u2014_())));
      com.spire.presentation.packages.sprwmja recoveredValue53 = recoveredValue52;
      ((com.spire.presentation.packages.sprwmja)(recoveredValue53)).spr_u322B__u20E1__u2339__uFEFF__u2014_((javax.imageio.metadata.IIOMetadata)(recoveredValue14));
      java.awt.image.BufferedImage recoveredValue54 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue2));
      java.lang.String recoveredValue55 = "\";4!0\u0002)*%>";
      java.lang.String recoveredValue56 = com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(recoveredValue55));
      java.lang.Object recoveredValue57 = ((java.awt.image.BufferedImage)(recoveredValue54)).getProperty((java.lang.String)(recoveredValue56));
      java.lang.Object recoveredValue58 = recoveredValue57;
      java.lang.Object recoveredValue59 = java.awt.Image.UndefinedProperty;
      boolean recoveredValue60 = ((java.lang.Object)(recoveredValue57)).equals((java.lang.Object)(recoveredValue59));
      joinrecoveredValue61: {
if ((recoveredValue60 ? 1 : 0) != 0) {
         
         break joinrecoveredValue61;
      } else {
         java.lang.Integer recoveredValue63 = (java.lang.Integer)((java.lang.Object)(recoveredValue58));
         int recoveredValue64 = ((java.lang.Integer)(recoveredValue63)).intValue();
         int recoveredValue65 = recoveredValue64;
         if (recoveredValue64 <= 32) {
            
            break joinrecoveredValue61;
         } else {
            java.lang.String recoveredValue67 = "\n6\u0002:\u0016\u0019\u0015-\u0017>\u000e";
            java.lang.String recoveredValue68 = com.spire.presentation.packages.sprjnn.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
            int recoveredValue72;
            joinrecoveredValue69: {
      if (recoveredValue65 != 48) {
               recoveredValue72 = (int)(3424269);
               break joinrecoveredValue69;
            } else {
               recoveredValue72 = (int)(2498570);
               break joinrecoveredValue69;
            }
            }
            java.lang.Integer recoveredValue73 = java.lang.Integer.valueOf((int)(recoveredValue72));
            java.lang.Object recoveredValue74 = ((com.spire.presentation.packages.sprwmja)(recoveredValue53)).spr_u322F__u20E0__u233A__uFEFF__u2014_((java.lang.String)(recoveredValue68), (java.lang.Object)(recoveredValue73));
            
            break joinrecoveredValue61;
         }
      }
      }
      return (com.spire.presentation.packages.sprwmja)(recoveredValue53);
   }

   public void spr_u322F__u20E0__u2046__uFEFF__u2014_/* $VF was: spr㈯⃠⁆﻿— */(sprmnja sprmnja) {
      if (sprmnja != null && sprmnja.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
         if (!this.spr_u2020_) {
            this.spr_u2440__u2046__uFEFF__u2014_/* $VF was: spr⑀⁆﻿— */(sprmnja);
         } else if (this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().canWriteSequence()) {
            try {
               this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().prepareWriteSequence(null);
               IIOImage iioimage = this.spr_u25D0__u2046__uFEFF__u2014_/* $VF was: spr◐⁆﻿— */(sprmnja.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
               this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().writeToSequence(iioimage, null);
            } catch (IOException ioexception) {
               throw new sprwdda(ioexception.getMessage(), ioexception);
            }
         } else {
            this.spr_u2538__u2046__uFEFF__u2014_/* $VF was: spr┸⁆﻿— */(false);
            this.spr_u322C__u20DD__u2046__uFEFF__u2014_/* $VF was: spr㈬⃝⁆﻿— */(sprmnja.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
         }
      }
   }

   public sprwmja spr_u233A__u2046__uFEFF__u2014_/* $VF was: spr⌺⁆﻿— */() {
      this.spr_u2022_++;
      return this.spr_u2501__u2046__uFEFF__u2014_/* $VF was: spr━⁆﻿— */();
   }

   public void spr_u2121__u2020__uFEFF__u2014_/* $VF was: spr℡†﻿— */() {
      try {
         this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().prepareWriteSequence(null);
      } catch (IOException ioexception) {
         throw new sprwdda(ioexception.getMessage(), ioexception);
      }
   }

   public spribga() {
      this.spr_u224B_ = null;
      this.spr_u203C_ = null;
      this.spr_u2026_ = null;
      this.spr_u2022_ = 0;
      this.spr_u2020_ = false;
   }

   public sprclja spr_u2525__u2506_/* $VF was: spr┥┆ */() {
      return this.spr_u2026_;
   }

   public void spr_u201C__u2046__uFEFF__u2014_/* $VF was: spr“⁆﻿— */(ImageWriter imagewriter) {
      if ((this.spr_u224B_ = imagewriter) != null) {
         if (imagewriter.getOriginatingProvider() != null) {
            this.spr_u2026_ = spr_u2122__u2020__uFEFF__u2014_/* $VF was: spr™†﻿— */(imagewriter.getOriginatingProvider().getMIMETypes());
         }
      }
   }

      public static void spr_u258E__u2046__uFEFF__u2014_(com.spire.presentation.packages.sprclja arg0, com.spire.presentation.packages.sprtnca<byte[][]> arg1, com.spire.presentation.packages.sprtnca<byte[][]> arg2) {
      if (!(arg0 != null)) {
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue0 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue1 = com.spire.presentation.packages.sprclja.spr_u25A8__u233A__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue2 = ((com.spire.presentation.packages.sprclja)(recoveredValue1)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue3 = ((com.spire.presentation.packages.sprlzia)(recoveredValue2)).spr_u215C__u2530_();
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprlzia)(recoveredValue0)).equals((java.lang.Object)(recoveredValue3));
      if (!((recoveredValue4 ? 1 : 0) == 0)) {
         byte[][] recoveredValue5 = com.spire.presentation.packages.spribga.spr_u21A0_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue5;
         byte[][] recoveredValue6 = com.spire.presentation.packages.spribga.spr_u2013_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue6;
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue7 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue8 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue9 = ((com.spire.presentation.packages.sprclja)(recoveredValue8)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue10 = ((com.spire.presentation.packages.sprlzia)(recoveredValue9)).spr_u215C__u2530_();
      boolean recoveredValue11 = ((com.spire.presentation.packages.sprlzia)(recoveredValue7)).equals((java.lang.Object)(recoveredValue10));
      if (!((recoveredValue11 ? 1 : 0) == 0)) {
         byte[][] recoveredValue12 = com.spire.presentation.packages.spribga.spr_u2042_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue12;
         byte[][] recoveredValue13 = com.spire.presentation.packages.spribga.spr_u2023_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue13;
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue14 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue15 = com.spire.presentation.packages.sprclja.spr_u21A0__u233A__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue16 = ((com.spire.presentation.packages.sprclja)(recoveredValue15)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue17 = ((com.spire.presentation.packages.sprlzia)(recoveredValue16)).spr_u215C__u2530_();
      boolean recoveredValue18 = ((com.spire.presentation.packages.sprlzia)(recoveredValue14)).equals((java.lang.Object)(recoveredValue17));
      if (!((recoveredValue18 ? 1 : 0) == 0)) {
         byte[][] recoveredValue19 = com.spire.presentation.packages.spribga.spr_u2046_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue19;
         byte[][] recoveredValue20 = com.spire.presentation.packages.spribga.spr_u00AC_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue20;
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue21 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue22 = com.spire.presentation.packages.sprclja.spr_u25D1__u233A__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue23 = ((com.spire.presentation.packages.sprclja)(recoveredValue22)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue24 = ((com.spire.presentation.packages.sprlzia)(recoveredValue23)).spr_u215C__u2530_();
      boolean recoveredValue25 = ((com.spire.presentation.packages.sprlzia)(recoveredValue21)).equals((java.lang.Object)(recoveredValue24));
      if (!((recoveredValue25 ? 1 : 0) == 0)) {
         byte[][] recoveredValue26 = com.spire.presentation.packages.spribga.spr_u201C_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue26;
         byte[][] recoveredValue27 = com.spire.presentation.packages.spribga.spr_u232D_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue27;
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue28 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue29 = com.spire.presentation.packages.sprclja.spr_u2155__u233A__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue30 = ((com.spire.presentation.packages.sprclja)(recoveredValue29)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue31 = ((com.spire.presentation.packages.sprlzia)(recoveredValue30)).spr_u215C__u2530_();
      boolean recoveredValue32 = ((com.spire.presentation.packages.sprlzia)(recoveredValue28)).equals((java.lang.Object)(recoveredValue31));
      if (!((recoveredValue32 ? 1 : 0) == 0)) {
         byte[][] recoveredValue33 = com.spire.presentation.packages.spribga.spr_u233B_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue33;
         byte[][] recoveredValue34 = com.spire.presentation.packages.spribga.spr_u232B_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue34;
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue35 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue36 = com.spire.presentation.packages.sprclja.spr_u2594__u2339__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue37 = ((com.spire.presentation.packages.sprclja)(recoveredValue36)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue38 = ((com.spire.presentation.packages.sprlzia)(recoveredValue37)).spr_u215C__u2530_();
      boolean recoveredValue39 = ((com.spire.presentation.packages.sprlzia)(recoveredValue35)).equals((java.lang.Object)(recoveredValue38));
      if (!((recoveredValue39 ? 1 : 0) == 0)) {
         byte[][] recoveredValue40 = com.spire.presentation.packages.spribga.spr_uFEFF__u2014_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue40;
         byte[][] recoveredValue41 = com.spire.presentation.packages.spribga.spr_u2019_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue41;
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue42 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue43 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue44 = ((com.spire.presentation.packages.sprclja)(recoveredValue43)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue45 = ((com.spire.presentation.packages.sprlzia)(recoveredValue44)).spr_u215C__u2530_();
      boolean recoveredValue46 = ((com.spire.presentation.packages.sprlzia)(recoveredValue42)).equals((java.lang.Object)(recoveredValue45));
      if (!((recoveredValue46 ? 1 : 0) == 0)) {
         byte[][] recoveredValue47 = com.spire.presentation.packages.spribga.spr_uFE3B_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue47;
         byte[][] recoveredValue48 = com.spire.presentation.packages.spribga.spr_u2122_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue48;
         return;
      }
      com.spire.presentation.packages.sprlzia recoveredValue49 = ((com.spire.presentation.packages.sprclja)(arg0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue50 = com.spire.presentation.packages.sprclja.spr_u2013__u222F__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue51 = ((com.spire.presentation.packages.sprclja)(recoveredValue50)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprlzia recoveredValue52 = ((com.spire.presentation.packages.sprlzia)(recoveredValue51)).spr_u215C__u2530_();
      boolean recoveredValue53 = ((com.spire.presentation.packages.sprlzia)(recoveredValue49)).equals((java.lang.Object)(recoveredValue52));
      if (!((recoveredValue53 ? 1 : 0) == 0)) {
         byte[][] recoveredValue54 = com.spire.presentation.packages.spribga.spr_u2339_;
         ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue54;
         byte[][] recoveredValue55 = com.spire.presentation.packages.spribga.spr_u2021_;
         ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue55;
         return;
      }
      byte[][] recoveredValue56 = new byte[0][];
      ((com.spire.presentation.packages.sprtnca)(arg1)).spr_u2031_ = recoveredValue56;
      byte[][] recoveredValue57 = new byte[0][];
      ((com.spire.presentation.packages.sprtnca)(arg2)).spr_u2031_ = recoveredValue57;
      return;
   }


   public static spribga spr_u254B__u2020__uFEFF__u2014_/* $VF was: spr╋†﻿— */(sprlzia sprlzia) {
      spribga spribgax;
      if ((spribgax = spr_u2594__u2020__uFEFF__u2014_/* $VF was: spr▔†﻿— */(sprlzia)) == null) {
         label23: {
            try {
               spribgax = spr_u2540__u2046__uFEFF__u2014_/* $VF was: spr╀⁆﻿— */(
                  ImageIO.getImageWritersByMIMEType(spr_u222E__u2046__uFEFF__u2014_/* $VF was: spr∮⁆﻿— */(sprlzia.spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u2031__u2516_/* $VF was: spr‱┖ */())
               );
            } catch (Exception exception) {
               spribgax = spribgax;
               break label23;
            }

            spribgax = spribgax;
         }

         if (spribgax == null) {
            sprclja sprclja;
            String s = (sprclja = spr_u2550__u2020__uFEFF__u2014_/* $VF was: spr═†﻿— */(sprlzia.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) != null ? sprclja.toString() : sprlzia.toString();
            String s1 = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000b\u0012:Zx\u0001o\u0007xZ9\u0015-\u0017>\u000e\u007f\u001f1\u00190\u001e:\b\u007f\u0013,Z1\u0015+Z6\u0014,\u000e>\u00163\u001f;T"
            );
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = s;
            throw new sprmmia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
         }
      }

      return spribgax;
   }

   public static spribga spr_u250C__u2046__uFEFF__u2014_/* $VF was: spr┌⁆﻿— */(ImageInputStream imageinputstream) {
      spribga spribga;
      if ((spribga = spr_u25A2__u2046__uFEFF__u2014_/* $VF was: spr▢⁆﻿— */(imageinputstream)) == null) {
         spribga = spr_u2581__u2046__uFEFF__u2014_/* $VF was: spr▁⁆﻿— */(ImageIO.getImageReaders(imageinputstream));
      }

      return spribga;
   }

   static {
      spr_uFE34_ = new HashMap<>(6);
      spr_u00A7_ = null;
      spr_u2031_ = null;
      spr_u00AE_ = new sprlzia(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("ugw1&fpbmc!bt\u007fqc$amk!es\u007fpbpb&jq7&ar7"));
      spr_uFE3C_ = new sprlzia(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jOh\u00199NoKrK>JkWnK;IrC>MlWoJoJ9Bn\u001f9Im\u001f"));
      spr_u00A9_ = new sprlzia(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("ugw1&fp`mc!bt\u007fqc$amk!es\u007fpbpb&jq7&ar7"));
      spr_u2030_ = new sprlzia(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jOh\u00199NoIrK>JkWnK;IrC>MlWoJoJ9Bn\u001f9Im\u001f"));
      spr_u00B6_ = new sprlzia(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("ugw1&fpfmc!bt\u007fqc$amk!es\u007fpbpb&jq7&ar7"));
      spr_u203B_ = new sprlzia(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jOh\u00199NoOrK>JkWnK;IrC>MlWoJoJ9Bn\u001f9Im\u001f"));
      spr_u222E_ = new sprlzia(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("ugw1&fpdmc!bt\u007fqc$amk!es\u007fpbpb&jq7&ar7"));
      spr_u2327_ = new sprlzia(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("jOh\u00199NoMrK>JkWnK;IrC>MlWoJoJ9Bn\u001f9Im\u001f"));

      sprlzia[] asprlzia = new sprlzia[8];
      boolean flag = true;
      asprlzia[0] = spr_u00AE_;
      asprlzia[1] = spr_uFE3C_;
      asprlzia[2] = spr_u00A9_;
      asprlzia[3] = spr_u2030_;
      asprlzia[4] = spr_u00B6_;
      asprlzia[5] = spr_u203B_;
      asprlzia[6] = spr_u222E_;
      asprlzia[7] = spr_u2327_;
      spr_u2018_ = asprlzia;
      spr_u232C_ = new sprccga();
      spr_u224C_ = new sprebga();

      byte[][] abyte = new byte[1][];
      flag = true;
      int[] aint = new int[2];
      boolean flag1 = true;
      aint[0] = 66;
      aint[1] = 77;
      abyte[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint, null);
      spr_u2013_ = abyte;
      byte[][] abyte1 = new byte[1][];
      flag = true;
      int[] aint1 = new int[2];
      flag1 = true;
      aint1[0] = 255;
      aint1[1] = 255;
      abyte1[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint1, null);
      spr_u21A0_ = abyte1;
      byte[][] abyte2 = new byte[1][];
      flag = true;
      int[] aint2 = new int[2];
      flag1 = true;
      aint2[0] = 255;
      aint2[1] = 216;
      abyte2[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint2, null);
      spr_u2023_ = abyte2;
      byte[][] abyte3 = new byte[1][];
      flag = true;
      int[] aint3 = new int[2];
      flag1 = true;
      aint3[0] = 255;
      aint3[1] = 255;
      abyte3[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint3, null);
      spr_u2042_ = abyte3;
      byte[][] abyte4 = new byte[1][];
      flag = true;
      int[] aint4 = new int[8];
      flag1 = true;
      aint4[0] = 137;
      aint4[1] = 80;
      aint4[2] = 78;
      aint4[3] = 71;
      aint4[4] = 13;
      aint4[5] = 10;
      aint4[6] = 26;
      aint4[7] = 10;
      abyte4[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint4, null);
      spr_u2122_ = abyte4;
      byte[][] abyte5 = new byte[1][];
      flag = true;
      int[] aint5 = new int[8];
      flag1 = true;
      aint5[0] = 255;
      aint5[1] = 255;
      aint5[2] = 255;
      aint5[3] = 255;
      aint5[4] = 255;
      aint5[5] = 255;
      aint5[6] = 255;
      aint5[7] = 255;
      abyte5[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint5, null);
      spr_uFE3B_ = abyte5;
      byte[][] abyte6 = new byte[2][];
      flag = true;
      int[] aint6 = new int[6];
      flag1 = true;
      aint6[0] = 71;
      aint6[1] = 73;
      aint6[2] = 70;
      aint6[3] = 56;
      aint6[4] = 57;
      aint6[5] = 97;
      abyte6[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint6, null);
      int[] aint7 = new int[6];
      flag1 = true;
      aint7[0] = 71;
      aint7[1] = 73;
      aint7[2] = 70;
      aint7[3] = 56;
      aint7[4] = 55;
      aint7[5] = 97;
      abyte6[1] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint7, null);
      spr_u00AC_ = abyte6;
      byte[][] abyte7 = new byte[2][];
      flag = true;
      int[] aint8 = new int[6];
      flag1 = true;
      aint8[0] = 255;
      aint8[1] = 255;
      aint8[2] = 255;
      aint8[3] = 255;
      aint8[4] = 255;
      aint8[5] = 255;
      abyte7[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint8, null);
      int[] aint9 = new int[6];
      flag1 = true;
      aint9[0] = 255;
      aint9[1] = 255;
      aint9[2] = 255;
      aint9[3] = 255;
      aint9[4] = 255;
      aint9[5] = 255;
      abyte7[1] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint9, null);
      spr_u2046_ = abyte7;
      byte[][] abyte8 = new byte[1][];
      flag = true;
      int[] aint10 = new int[4];
      flag1 = true;
      aint10[0] = 0;
      aint10[1] = 0;
      aint10[2] = 1;
      aint10[3] = 0;
      abyte8[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint10, null);
      spr_u2021_ = abyte8;
      byte[][] abyte9 = new byte[1][];
      flag = true;
      int[] aint11 = new int[4];
      flag1 = true;
      aint11[0] = 255;
      aint11[1] = 255;
      aint11[2] = 255;
      aint11[3] = 255;
      abyte9[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint11, null);
      spr_u2339_ = abyte9;
      byte[][] abyte10 = new byte[2][];
      flag = true;
      int[] aint12 = new int[2];
      flag1 = true;
      aint12[0] = 73;
      aint12[1] = 73;
      abyte10[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint12, null);
      int[] aint13 = new int[2];
      flag1 = true;
      aint13[0] = 77;
      aint13[1] = 77;
      abyte10[1] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint13, null);
      spr_u2019_ = abyte10;
      byte[][] abyte11 = new byte[2][];
      flag = true;
      int[] aint14 = new int[2];
      flag1 = true;
      aint14[0] = 255;
      aint14[1] = 255;
      abyte11[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint14, null);
      int[] aint15 = new int[2];
      flag1 = true;
      aint15[0] = 255;
      aint15[1] = 255;
      abyte11[1] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint15, null);
      spr_uFEFF__u2014_ = abyte11;
      byte[][] abyte12 = new byte[1][];
      flag = true;
      int[] aint16 = new int[4];
      flag1 = true;
      aint16[0] = 215;
      aint16[1] = 205;
      aint16[2] = 198;
      aint16[3] = 154;
      abyte12[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint16, null);
      spr_u232B_ = abyte12;
      byte[][] abyte13 = new byte[1][];
      flag = true;
      int[] aint17 = new int[4];
      flag1 = true;
      aint17[0] = 255;
      aint17[1] = 255;
      aint17[2] = 255;
      aint17[3] = 255;
      abyte13[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint17, null);
      spr_u233B_ = abyte13;
      byte[][] abyte14 = new byte[1][];
      flag = true;
      int[] aint18 = new int[44];
      flag1 = true;
      aint18[0] = 0;
      aint18[1] = 0;
      aint18[2] = 0;
      aint18[3] = 0;
      aint18[4] = 0;
      aint18[5] = 0;
      aint18[6] = 0;
      aint18[7] = 0;
      aint18[8] = 0;
      aint18[9] = 0;
      aint18[10] = 0;
      aint18[11] = 0;
      aint18[12] = 0;
      aint18[13] = 0;
      aint18[14] = 0;
      aint18[15] = 0;
      aint18[16] = 0;
      aint18[17] = 0;
      aint18[18] = 0;
      aint18[19] = 0;
      aint18[20] = 0;
      aint18[21] = 0;
      aint18[22] = 0;
      aint18[23] = 0;
      aint18[24] = 0;
      aint18[25] = 0;
      aint18[26] = 0;
      aint18[27] = 0;
      aint18[28] = 0;
      aint18[29] = 0;
      aint18[30] = 0;
      aint18[31] = 0;
      aint18[32] = 0;
      aint18[33] = 0;
      aint18[34] = 0;
      aint18[35] = 0;
      aint18[36] = 0;
      aint18[37] = 0;
      aint18[38] = 0;
      aint18[39] = 0;
      aint18[40] = 32;
      aint18[41] = 69;
      aint18[42] = 77;
      aint18[43] = 70;
      abyte14[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint18, null);
      spr_u232D_ = abyte14;
      byte[][] abyte15 = new byte[1][];
      flag = true;
      int[] aint19 = new int[44];
      flag1 = true;
      aint19[0] = 0;
      aint19[1] = 0;
      aint19[2] = 0;
      aint19[3] = 0;
      aint19[4] = 0;
      aint19[5] = 0;
      aint19[6] = 0;
      aint19[7] = 0;
      aint19[8] = 0;
      aint19[9] = 0;
      aint19[10] = 0;
      aint19[11] = 0;
      aint19[12] = 0;
      aint19[13] = 0;
      aint19[14] = 0;
      aint19[15] = 0;
      aint19[16] = 0;
      aint19[17] = 0;
      aint19[18] = 0;
      aint19[19] = 0;
      aint19[20] = 0;
      aint19[21] = 0;
      aint19[22] = 0;
      aint19[23] = 0;
      aint19[24] = 0;
      aint19[25] = 0;
      aint19[26] = 0;
      aint19[27] = 0;
      aint19[28] = 0;
      aint19[29] = 0;
      aint19[30] = 0;
      aint19[31] = 0;
      aint19[32] = 0;
      aint19[33] = 0;
      aint19[34] = 0;
      aint19[35] = 0;
      aint19[36] = 0;
      aint19[37] = 0;
      aint19[38] = 0;
      aint19[39] = 0;
      aint19[40] = 255;
      aint19[41] = 255;
      aint19[42] = 255;
      aint19[43] = 255;
      abyte15[0] = sprhbga.spr_u2514__u203B__uFEFF__u2014_/* $VF was: spr└※﻿— */(aint19, null);
      spr_u201C_ = abyte15;
      HashMap hashmap = spr_uFE34_;
      sprlzia sprlzia = spr_u00AE_;
      String[] astring = new String[2];
      boolean flag2 = true;
      astring[0] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\") %r\u0002\u001f\u0010r)?!5%r27!6% ");
      astring[1] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\n6\b:Z\u001d7\u000fZ6\u0017>\u001d:Z(\b6\u000e:\b");
      String[] astring6 = new String[1];
      boolean flag3 = true;
      astring6[0] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("0-\"");
      String[] astring18 = new String[2];
      boolean flag4 = true;
      astring18[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00182\n");
      astring18[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\r\u0002");
      String[] astring12 = new String[1];
      boolean flag5 = true;
      astring12[0] = "image/bmp";
      hashmap.put(sprlzia, new sprfbga(astring, 1, astring6, astring18, astring12, null));
      HashMap hashmap1 = spr_uFE34_;
      sprlzia = spr_u222E_;
      String[] astring1 = new String[2];
      flag2 = true;
      astring1[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\n6\b:Z\u000f4\u0018Z6\u0017>\u001d:Z-\u001f>\u001e:\b");
      astring1[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\") %r\u0010\u001c\u0007r)?!5%r7 )&% ");
      String[] astring7 = new String[1];
      flag3 = true;
      astring7[0] = "png";
      astring18 = new String[2];
      flag4 = true;
      astring18[0] = "png";
      astring18[1] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0011=");
      String[] astring13 = new String[2];
      flag5 = true;
      astring13[0] = "image/png";
      astring13[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(";-3'7o*m\".5");
      hashmap1.put(sprlzia, new sprfbga(astring1, 1, astring7, astring18, astring13, null));
      HashMap hashmap2 = spr_uFE34_;
      sprlzia = spr_uFE3C_;
      String[] astring2 = new String[2];
      flag2 = true;
      astring2[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t/\u0013-\u001f\u007f0\u000f?\u0018Z6\u0017>\u001d:Z-\u001f>\u001e:\b");
      astring2[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("!0;27`\u0018\u0010\u0017\u0007r)?!5%r7 )&% ");
      String[] astring8 = new String[2];
      flag3 = true;
      astring8[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010/\u001d");
      astring8[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\"%5");
      astring18 = new String[4];
      flag4 = true;
      astring18[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015*\u001a=");
      astring18[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\"%5");
      astring18[2] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u000f=");
      astring18[3] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("805");
      String[] astring14 = new String[2];
      flag5 = true;
      astring14[0] = "image/jpeg";
      astring14[1] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00132\u001b8\u001fp\u0010/\u001d");
      hashmap2.put(sprlzia, new sprfbga(astring2, 1, astring8, astring18, astring14, null));
      HashMap hashmap3 = spr_uFE34_;
      sprlzia = spr_u00A9_;
      String[] astring3 = new String[2];
      flag2 = true;
      astring3[0] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\") %r\u0007\u001b\u0006r)?!5%r27!6% ");
      astring3[1] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\n6\b:Z\u00183\u0019Z6\u0017>\u001d:Z(\b6\u000e:\b");
      String[] astring9 = new String[1];
      flag3 = true;
      astring9[0] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("5)4");
      astring18 = new String[2];
      flag4 = true;
      astring18[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d6\u001c");
      astring18[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\t\u0014");
      String[] astring15 = new String[1];
      flag5 = true;
      astring15[0] = "image/gif";
      hashmap3.put(sprlzia, new sprfbga(astring3, 1, astring9, astring18, astring15, null));
      HashMap hashmap4 = spr_uFE34_;
      sprlzia = spr_u203B_;
      String[] astring4 = new String[2];
      flag2 = true;
      astring4[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t/\u0013-\u001f\u007f.\u0016<\u0019Z6\u0017>\u001d:Z-\u001f>\u001e:\b");
      astring4[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("!0;27`\u0006\t\u0014\u0006r)?!5%r7 )&% ");
      String[] astring10 = new String[2];
      flag3 = true;
      astring10[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e6\u001c");
      astring10[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("4;&4");
      astring18 = new String[4];
      flag4 = true;
      astring18[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e6\u001c");
      astring18[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\t\u0014");
      astring18[2] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u00139\u001c");
      astring18[3] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u001b\u0006\u0014");
      String[] astring16 = new String[1];
      flag5 = true;
      astring16[0] = "image/tiff";
      hashmap4.put(sprlzia, new sprfbga(astring4, 1, astring10, astring18, astring16, null));
      HashMap hashmap5 = spr_uFE34_;
      sprlzia = spr_u2327_;
      String[] astring5 = new String[2];
      flag2 = true;
      astring5[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t/\u0013-\u001f\u007f3\u001c5\u0011Z6\u0017>\u001d:Z-\u001f>\u001e:\b");
      astring5[1] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("!0;27`\u001b\u0003\u001d\u000er)?!5%r7 )&% ");
      String[] astring11 = new String[1];
      flag3 = true;
      astring11[0] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013<\u0015");
      astring18 = new String[2];
      flag4 = true;
      astring18[0] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(";#=");
      astring18[1] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u001c5");
      String[] astring17 = new String[2];
      flag5 = true;
      astring17[0] = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(")?!5%}6<$|-;# /!/44|)1/<");
      astring17[1] = sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0017>\u001d:U'W6\u00190\u0014");
      hashmap5.put(sprlzia, new sprfbga(astring5, 1, astring11, astring18, astring17, null));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2121__u2046__uFEFF__u2014_/* $VF was: spr℡⁆﻿— */() {
      if (!this.spr_u2020_) {
         throw new spreica(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("40\u000e\u007f\t+\u001b-\u000e:\u001e"));
      }

      try {
         try {
            this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().endWriteSequence();
         } catch (IOException ioexception) {
            throw new sprwdda(ioexception.getMessage(), ioexception);
         }
      } catch (Throwable throwable) {
         this.spr_u2020_ = false;
         throw throwable;
      }

      this.spr_u2020_ = false;
   }

   public static spribga spr_u2021__u2046__uFEFF__u2014_/* $VF was: spr‡⁆﻿— */(sprclja sprclja) {
      sprlzia sprlzia;
      spribga spribga;
      if ((spribga = spr_u25A1__u2046__uFEFF__u2014_/* $VF was: spr□⁆﻿— */(sprlzia = spr_u06E9__u2046__uFEFF__u2014_/* $VF was: spr۩⁆﻿— */(sprclja).spr_u215C__u2530_/* $VF was: spr⅜┰ */())) == null) {
         spribga = spr_u2589__u2020__uFEFF__u2014_/* $VF was: spr▉†﻿— */(sprlzia);
      }

      return spribga;
   }

   public static sprclja spr_u2550__u2020__uFEFF__u2014_/* $VF was: spr═†﻿— */(sprlzia sprlzia) {
      if (sprlzia.equals(spr_u00AE_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprclja.spr_u25A8__u233A__uFEFF__u2014_/* $VF was: spr▨⌺﻿— */();
      } else if (sprlzia.equals(spr_uFE3C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprclja.spr_u06E9__u233A__uFEFF__u2014_/* $VF was: spr۩⌺﻿— */();
      } else if (sprlzia.equals(spr_u00A9_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprclja.spr_u21A0__u233A__uFEFF__u2014_/* $VF was: spr↠⌺﻿— */();
      } else if (sprlzia.equals(spr_u2030_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */();
      } else if (sprlzia.equals(spr_u00B6_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */();
      } else if (sprlzia.equals(spr_u203B_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprclja.spr_u2594__u2339__uFEFF__u2014_/* $VF was: spr▔⌹﻿— */();
      } else if (sprlzia.equals(spr_u222E_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */();
      } else {
         return sprlzia.equals(spr_u2327_.spr_u215C__u2530_/* $VF was: spr⅜┰ */()) ? sprclja.spr_u2013__u222F__uFEFF__u2014_/* $VF was: spr–∯﻿— */() : null;
      }
   }

   public void spr_u2538__u2046__uFEFF__u2014_/* $VF was: spr┸⁆﻿— */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void spr_u215D__u2020__uFEFF__u2014_/* $VF was: spr⅝†﻿— */(Object object) {
      if ((this.spr_u203C_ = object) != null) {
         if (this.spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */() != null) {
            this.spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */().setInput(object);
         }

         if (this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */() != null) {
            this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().setOutput(object);
         }
      }
   }

   public ImageReader spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */() {
      return this.spr_u201D_;
   }

   public static HashMap spr_u215B__u2020__uFEFF__u2014_/* $VF was: spr⅛†﻿— */() {
      if (spr_u00A7_ == null) {
         HashMap hashmap = new HashMap(10);
         Iterator iterator = spr_u232C_.iterator();

         while (iterator.hasNext()) {
            sprueka sprueka;
            sprlzia sprlziax;
            sprpnja sprpnja;
            if ((
                     sprpnja = spr_u215C__u2046__uFEFF__u2014_/* $VF was: spr⅜⁆﻿— */(
                        sprlziax = (sprlzia)(sprueka = (sprueka)iterator.next()).spr_u2540_/* $VF was: spr╀ */(), (String)sprueka.spr_u2447_/* $VF was: spr⑇ */(), true
                     )
                  )
                  != null
               && sprpnja.spr_u2449__u233B__uFEFF__u2014_/* $VF was: spr⑉⌻﻿— */() != null) {
               hashmap.put(sprlziax.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprpnja);
            }
         }

         HashMap<sprlzia, sprpnja> hashmap1;
         for (sprlzia sprlzia : (hashmap1 = new sprgzfa(null).spr_u252B__u2046__uFEFF__u2014_/* $VF was: spr┫⁆﻿— */()).keySet()) {
            if (!hashmap.containsKey(sprlzia.clone())) {
               hashmap.put(sprlzia.clone(), hashmap1.get(sprlzia));
            }
         }

         spr_u00A7_ = hashmap;
      }

      return spr_u00A7_;
   }

   public static HashMap spr_u258A__u2020__uFEFF__u2014_/* $VF was: spr▊†﻿— */() {
      if (spr_u2031_ == null) {
         HashMap hashmap = new HashMap(10);
         Iterator iterator = spr_u232C_.iterator();

         while (iterator.hasNext()) {
            sprueka sprueka;
            sprlzia sprlziax;
            sprpnja sprpnja;
            if ((
                     sprpnja = spr_u215C__u2046__uFEFF__u2014_/* $VF was: spr⅜⁆﻿— */(
                        sprlziax = (sprlzia)(sprueka = (sprueka)iterator.next()).spr_u2540_/* $VF was: spr╀ */(), (String)sprueka.spr_u2447_/* $VF was: spr⑇ */(), false
                     )
                  )
                  != null
               && sprpnja.spr_u2449__u233B__uFEFF__u2014_/* $VF was: spr⑉⌻﻿— */() != null) {
               hashmap.put(sprlziax.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprpnja);
            }
         }

         HashMap<sprlzia, sprpnja> hashmap1;
         for (sprlzia sprlzia : (hashmap1 = new sprvega(null).spr_u252B__u2046__uFEFF__u2014_/* $VF was: spr┫⁆﻿— */()).keySet()) {
            if (!hashmap.containsKey(sprlzia.clone())) {
               hashmap.put(sprlzia.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), hashmap1.get(sprlzia));
            }
         }

         spr_u2031_ = hashmap;
      }

      return spr_u2031_;
   }

   public void spr_u00A9__u2046__uFEFF__u2014_/* $VF was: spr©⁆﻿— */(sprwmja sprwmja) {
      if (sprwmja == null) {
         throw new sprkyja("pic");
      }

      if (this.spr_u2020_) {
         try {
            IIOImage iioimage = this.spr_u25D0__u2046__uFEFF__u2014_/* $VF was: spr◐⁆﻿— */(sprwmja);
            this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().writeToSequence(iioimage, null);
         } catch (IOException ioexception) {
            throw new sprwdda(ioexception.getMessage(), ioexception);
         }
      } else {
         throw new spreica(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("9>\u0014x\u000e\u007f\r-\u0013+\u001f\u007f\u000e0Z,\u001f.\u000f:\u0014<\u001f"));
      }
   }

   private static sprclja spr_u2122__u2020__uFEFF__u2014_(String[] arg0) {
      for (Object __recoveredObject891 : spr_u215B__u2020__uFEFF__u2014_().values()) { sprpnja var2 = (sprpnja)__recoveredObject891;
         String[] var3 = arg0;
         int var4 = arg0.length;

         int var5;
         for(int var10000 = var5 = 0; var10000 < var4; var10000 = var5) {
            String var6 = var3[var5];
            if (var2.spr_u2031__u2516_().equalsIgnoreCase(var6)) {
               return spr_u2550__u2020__uFEFF__u2014_(var2.spr_u2022__u251F_());
            }

            ++var5;
         }
      }

      return null;
   }

   private static sprpnja spr_u215C__u2046__uFEFF__u2014_(sprlzia arg0, String arg1, boolean arg2) {
      sprpnja var3 = new sprpnja();
      var3.spr_u258E__u251F_(arg0.spr_u215C__u2530_());
      var3.spr_uFE3C__u233C__uFEFF__u2014_(spr_u2550__u2020__uFEFF__u2014_(arg0.spr_u215C__u2530_()).spr_u2590__u2157_().spr_u215C__u2530_());
      var3.spr_u2534__u233A__uFEFF__u2014_(arg1);
      ImageReader var5 = null;
      ImageWriter var6 = null;
      ImageReader var10000;
      if (arg2) {
         var10000 = var5 = spr_u2595__u2020__uFEFF__u2014_(arg0.spr_u215C__u2530_());
      } else {
         var6 = spr_u2580__u2046__uFEFF__u2014_(arg0.spr_u215C__u2530_());
         var10000 = var5;
      }

      if (var10000 == null && var6 == null) {
         return null;
      } else {
         sprfbga var7 = (sprfbga)spr_uFE34_.get(arg0.spr_u215C__u2530_());
         var3.spr_u2554__u2339__uFEFF__u2014_(arg2 ? var7.spr_u2026_[0] : var7.spr_u2026_[1]);
         String[] var8;
         int var9 = (var8 = var7.spr_u201D_).length;

         int var10;
         for(int var14 = var10 = 0; var14 < var9; var14 = var10) {
            String var11 = var8[var10];
            if (var3.spr_u2449__u233B__uFEFF__u2014_() != null) {
               var3.spr_u2158__u233B__uFEFF__u2014_(var3.spr_u2449__u233B__uFEFF__u2014_() + sprkrl.spr_u2156__u201C_("ij|") + var11);
            } else {
               var3.spr_u2158__u233B__uFEFF__u2014_((new StringBuilder()).insert(0, sprjnn.spr_u2156__u201C_("uT")).append(var11).toString());
            }

            ++var10;
         }

         var3.spr_u2247__u2507_(65540);
         if (var5 != null) {
            var3.spr_u2247__u2507_(var3.spr_u2528__u21C7_() | 2);
         } else {
            var3.spr_u2247__u2507_(var3.spr_u2528__u21C7_() | 1);
         }

         sprtnca var12 = new sprtnca((byte[][])null);
         sprtnca var13 = new sprtnca((byte[][])null);
         spr_u258E__u2046__uFEFF__u2014_(spr_u2550__u2020__uFEFF__u2014_(arg0), var12, var13);
         var3.spr_u215A__u2339__uFEFF__u2014_((byte[][])var12.spr_u2031_);
         var3.spr_u2103__u233B__uFEFF__u2014_((byte[][])var13.spr_u2031_);
         var3.spr_u2502__u233B__uFEFF__u2014_(sprraia.spr_u25A1__u21C6__uFEFF__u2014_(sprkrl.spr_u2156__u201C_("i"), var7.spr_u2031_));
         var3.spr_u2554__u21C7_(var7.spr_u2020_);
         return var3;
      }
   }

   private IIOImage spr_u25D0__u2046__uFEFF__u2014_(sprwmja arg0) {
      Image[] var2 = arg0.spr_u2557__u2339__uFEFF__u2014_();
      Object var3 = arg0.spr_u25A4__u251A_();
      if (arg0.spr_u25A5__u251F_().size() > 0) {
         var3 = new BufferedImage(((BufferedImage)var3).getColorModel(), ((BufferedImage)var3).getRaster(), ((BufferedImage)var3).isAlphaPremultiplied(), arg0.spr_u25A5__u251F_());
      }

      IIOMetadata var4 = arg0.spr_u2595__u233A__uFEFF__u2014_();
      return this.spr_u2103__u2046__uFEFF__u2014_((Image)var3, var2, var4);
   }

   private void spr_u2018__u2046__uFEFF__u2014_(IIOImage arg0, ImageWriteParam arg1) throws IOException {
      if (this.spr_u2513__u2046__uFEFF__u2014_() == null) {
         throw new RuntimeException(sprkrl.spr_u2156__u201C_("\u001d5&0'4r3&27!?`</&`!07#;&;%6"));
      } else if (arg1 == null) {
         this.spr_u2521__u2046__uFEFF__u2014_().write(arg0);
      } else {
         this.spr_u2521__u2046__uFEFF__u2014_().write(arg0.getMetadata(), arg0, arg1);
      }
   }

   // Restored missing helpers from fresh Vineflower 1.12; owner is the original spribga classfile.
   private float[] spr_u00AE__u250B_/* $VF was: spr®┋ */() {
      sprvwfa[] var10000 = new sprvwfa[1];
      boolean var10002 = true;
      var10000[0] = null;
      sprvwfa[] var1 = var10000;
      spr_u224C_.spr_u257B__u00AC_/* $VF was: spr╻¬ */(this.spr_u2525__u2506_/* $VF was: spr┥┆ */().toString(), var1);
      sprvwfa var2 = var1[0];
      if (var2 == null) {
         float[] var5 = new float[2];
         var10002 = true;
         var5[0] = 0.0F;
         var5[1] = 0.0F;
         return var5;
      } else {
         float[] var4 = new float[2];
         var10002 = true;
         float[] var3 = var4;
         var3[0] = var2.spr_u2031_ * var2.spr_u201D_;
         var3[1] = var2.spr_u203C_ * var2.spr_u201D_;
         return var3;
      }
   }

   private IIOImage spr_u2103__u2046__uFEFF__u2014_/* $VF was: spr℃⁆﻿— */(Image arg0, Image[] arg1, IIOMetadata arg2) {
      ArrayList var4 = null;
      if (arg1 != null) {
         var4 = new ArrayList(arg1.length);

         int var5;
         for (int var10000 = var5 = 0; var10000 < arg1.length; var10000 = var5) {
            var4.add(arg1[var5++]);
         }
      }

      if (arg0 instanceof BufferedImage) {
         return new IIOImage((BufferedImage)arg0, var4, arg2);
      } else {
         throw new sprmmia(
            sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("51\u0016&Z-\u001b,\u000e:\b\u007f\u001c0\b2\u001b+\t\u007f\u001b-\u001f\u007f\t*\n/\u0015-\u000e:\u001e")
         );
      }
   }

   private IIOMetadata spr_u215F__u2020__uFEFF__u2014_/* $VF was: spr⅟†﻿— */(int arg0) {
      if (this.spr_u2513__u2046__uFEFF__u2014_/* $VF was: spr┓⁆﻿— */() == null) {
         throw new RuntimeException(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t<0'4r3&27!?`</&`!07#;&;%6"));
      }

      try {
         return this.spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */().getImageMetadata(arg0);
      } catch (IOException var3) {
         throw new sprwdda(var3.getMessage(), var3);
      }
   }

   private boolean spr_u232E__u2046__uFEFF__u2014_/* $VF was: spr⌮⁆﻿— */(int arg0) {
      try {
         int var2 = this.spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */().getNumImages(true);
         return arg0 < var2;
      } catch (IOException var3) {
         throw new sprwdda(var3.getMessage(), var3);
      }
   }

   private void spr_u2440__u2046__uFEFF__u2014_/* $VF was: spr⑀⁆﻿— */(sprmnja arg0) {
      try {
         if (!this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().canWriteSequence()) {
            this.spr_u322C__u20DD__u2046__uFEFF__u2014_/* $VF was: spr㈬⃝⁆﻿— */(arg0.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
         } else {
            int var10000 = 0;
            this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().prepareWriteSequence(null);

            for (int var2 = 0; var10000 < arg0.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var10000 = var2) {
               IIOImage var3 = this.spr_u25D0__u2046__uFEFF__u2014_/* $VF was: spr◐⁆﻿— */(arg0.spr_u232C__u00A9_/* $VF was: spr⌬© */(var2));
               ImageWriter var5 = this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */();
               var2++;
               var5.writeToSequence(var3, null);
            }

            this.spr_u2521__u2046__uFEFF__u2014_/* $VF was: spr┡⁆﻿— */().endWriteSequence();
         }
      } catch (IOException var4) {
         throw new sprwdda(var4.getMessage(), var4);
      }
   }

   private sprauja spr_u252F__u2046__uFEFF__u2014_/* $VF was: spr┯⁆﻿— */() {
      if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */() == null) {
         return sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      } else if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
         .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
         .equals(sprclja.spr_u25A8__u233A__uFEFF__u2014_/* $VF was: spr▨⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      } else if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
         .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
         .equals(sprclja.spr_u06E9__u233A__uFEFF__u2014_/* $VF was: spr۩⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      } else if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
         .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
         .equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_/* $VF was: spr↠⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprauja.spr_u215E__u21A0_/* $VF was: spr⅞↠ */();
      } else if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
         .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
         .equals(sprclja.spr_u25D1__u233A__uFEFF__u2014_/* $VF was: spr◑⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      } else if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
         .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
         .equals(sprclja.spr_u2155__u233A__uFEFF__u2014_/* $VF was: spr⅕⌺﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      } else if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
         .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
         .equals(sprclja.spr_u2594__u2339__uFEFF__u2014_/* $VF was: spr▔⌹﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      } else if (this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
         .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
         .equals(sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())) {
         return sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      } else {
         return this.spr_u2525__u2506_/* $VF was: spr┥┆ */()
               .spr_u2590__u2157_/* $VF was: spr▐⅗ */()
               .equals(sprclja.spr_u2013__u222F__uFEFF__u2014_/* $VF was: spr–∯﻿— */().spr_u2590__u2157_/* $VF was: spr▐⅗ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */())
            ? sprauja.spr_u00AE__u250B_/* $VF was: spr®┋ */()
            : sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */();
      }
   }

   private static spribga spr_u2540__u2046__uFEFF__u2014_/* $VF was: spr╀⁆﻿— */(Iterator arg0) {
      if (!arg0.hasNext()) {
         return null;
      }

      spribga var1 = new spribga();
      ImageWriter var2 = (ImageWriter)arg0.next();
      var1.spr_u201C__u2046__uFEFF__u2014_/* $VF was: spr“⁆﻿— */(var2);
      return var1;
   }

   private static ImageWriter spr_u2580__u2046__uFEFF__u2014_/* $VF was: spr▀⁆﻿— */(sprlzia arg0) {
      if (spr_u00AE_.equals(arg0)) {
         return new spronfa(null);
      } else if (spr_u222E_.equals(arg0)) {
         return new sprneea(null);
      } else if (spr_uFE3C_.equals(arg0)) {
         return new spryeea(null);
      } else if (spr_u00A9_.equals(arg0)) {
         return new sprfmea(null);
      } else if (spr_u203B_.equals(arg0)) {
         return new sprgkea(null);
      } else {
         return spr_u2327_.equals(arg0) ? new spracea(null) : null;
      }
   }

   private static spribga spr_u2581__u2046__uFEFF__u2014_/* $VF was: spr▁⁆﻿— */(Iterator arg0) {
      if (!arg0.hasNext()) {
         return null;
      }

      spribga var1 = new spribga();
      ImageReader var2 = (ImageReader)arg0.next();
      var1.spr_u00B6__u2046__uFEFF__u2014_/* $VF was: spr¶⁆﻿— */(var2);
      return var1;
   }

   private static spribga spr_u2589__u2020__uFEFF__u2014_/* $VF was: spr▉†﻿— */(sprlzia arg0) {
      spribga var1 = null;

      spribga var10000;
      label24: {
         try {
            var1 = spr_u2581__u2046__uFEFF__u2014_/* $VF was: spr▁⁆﻿— */(
               ImageIO.getImageReadersByMIMEType(spr_u2510__u2046__uFEFF__u2014_/* $VF was: spr┐⁆﻿— */(arg0.spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u2031__u2516_/* $VF was: spr‱┖ */())
            );
         } catch (Exception var4) {
            var10000 = var1;
            break label24;
         }

         var10000 = var1;
      }

      if (var10000 == null) {
         sprclja var2;
         String var3 = (var2 = spr_u2550__u2020__uFEFF__u2014_/* $VF was: spr═†﻿— */(arg0.spr_u215C__u2530_/* $VF was: spr⅜┰ */())) != null ? var2.toString() : arg0.toString();
         String var10002 = sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014:%rg)p/gr&=2?!&`6%1/6% `;3r.=4r)<3&!>,7$|");
         Object[] var10003 = new Object[1];
         boolean var10005 = true;
         var10003[0] = var3;
         throw new sprmmia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(var10002, var10003));
      } else {
         return var1;
      }
   }

   public static sprtyo spr_u258A__u2031_/* $VF was: spr▊‱ */() {
      return spr_u232C_;
   }

   private static spribga spr_u2594__u2020__uFEFF__u2014_/* $VF was: spr▔†﻿— */(sprlzia arg0) {
      ImageWriter var1;
      if ((var1 = spr_u2580__u2046__uFEFF__u2014_/* $VF was: spr▀⁆﻿— */(arg0)) != null) {
         spribga var2 = new spribga();
         var2.spr_u201C__u2046__uFEFF__u2014_/* $VF was: spr“⁆﻿— */(var1);
         var2.spr_u2026_ = spr_u2550__u2020__uFEFF__u2014_/* $VF was: spr═†﻿— */(arg0);
         return var2;
      } else {
         return null;
      }
   }

   private static ImageReader spr_u2595__u2020__uFEFF__u2014_/* $VF was: spr▕†﻿— */(sprlzia arg0) {
      if (spr_u00AE_.equals(arg0)) {
         return new sprjlfa(null);
      } else if (spr_u222E_.equals(arg0)) {
         return new sprxkea(null);
      } else if (spr_uFE3C_.equals(arg0)) {
         return new sprqfea(null);
      } else if (spr_u00A9_.equals(arg0)) {
         return new sprpjea(null);
      } else if (spr_u203B_.equals(arg0)) {
         return new sprkgea(null);
      } else {
         return spr_u2327_.equals(arg0) ? new sprkeea(null) : null;
      }
   }

   private Image spr_u25A1__u2020__uFEFF__u2014_/* $VF was: spr□†﻿— */(int arg0) {
      if (this.spr_u2513__u2046__uFEFF__u2014_/* $VF was: spr┓⁆﻿— */() == null) {
         throw new RuntimeException(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t<0'4r3&27!?`</&`!07#;&;%6"));
      }

      if (!this.spr_u232E__u2046__uFEFF__u2014_/* $VF was: spr⌮⁆﻿— */(arg0)) {
         return null;
      }

      try {
         return this.spr_u2541__u2046__uFEFF__u2014_/* $VF was: spr╁⁆﻿— */().read(arg0);
      } catch (IOException var3) {
         throw new sprwdda(var3.getMessage(), var3);
      }
   }

   private static spribga spr_u25A1__u2046__uFEFF__u2014_/* $VF was: spr□⁆﻿— */(sprlzia arg0) {
      ImageReader var1;
      if ((var1 = spr_u2595__u2020__uFEFF__u2014_/* $VF was: spr▕†﻿— */(arg0)) != null) {
         spribga var2 = new spribga();
         var2.spr_u00B6__u2046__uFEFF__u2014_/* $VF was: spr¶⁆﻿— */(var1);
         var2.spr_u2026_ = spr_u2550__u2020__uFEFF__u2014_/* $VF was: spr═†﻿— */(arg0);
         return var2;
      } else {
         return null;
      }
   }

   private static spribga spr_u25A2__u2046__uFEFF__u2014_/* $VF was: spr▢⁆﻿— */(ImageInputStream arg0) {
      sprlzia var1 = null;

      try {
         byte[] var10000 = new byte[8];
         boolean var10002 = true;
         byte[] var2 = var10000;
         arg0.mark();
         arg0.readFully(var2);
         arg0.reset();
         if (var2[0] == 66 && var2[1] == 77) {
            var1 = spr_u00AE_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         } else if (var2[0] == -119 && var2[1] == 80 && var2[2] == 78 && var2[3] == 71 && var2[4] == 13 && var2[5] == 10 && var2[6] == 26 && var2[7] == 10) {
            var1 = spr_u222E_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         } else if (var2[0] == -1 && var2[1] == -40) {
            var1 = spr_uFE3C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         } else if (var2[0] == 71 && var2[1] == 73 && var2[2] == 70 && var2[3] == 56 && (var2[4] == 55 || var2[4] == 57) && var2[5] == 97) {
            var1 = spr_u00A9_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         } else if ((var2[0] != 73 || var2[1] != 73 || var2[2] != 42 || var2[3] != 0) && (var2[0] != 77 || var2[1] != 77 || var2[2] != 0 || var2[3] != 42)) {
            if (var2[0] != 0 || var2[1] != 0 || var2[3] != 0 || var2[2] != 1 && var2[2] != 2 || var2[4] <= 0) {
               return null;
            }

            var1 = spr_u2327_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         } else {
            var1 = spr_u203B_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         }
      } catch (IOException var3) {
         return null;
      }

      return spr_u25A1__u2046__uFEFF__u2014_/* $VF was: spr□⁆﻿— */(var1);
   }
}
