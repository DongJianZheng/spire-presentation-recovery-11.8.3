package com.spire.presentation.packages;


import com.spire.presentation.packages.spragea;
import com.spire.presentation.packages.spramea;
import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbgea;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprgnea;
import com.spire.presentation.packages.sprhqfa;
import com.spire.presentation.packages.sprmmea;
import com.spire.presentation.packages.sprocea;
import com.spire.presentation.packages.sprrya;
import com.spire.presentation.packages.sprtdea;
import com.spire.presentation.packages.sprteea;
import com.spire.presentation.packages.sprvdea;
import com.spire.presentation.packages.sprxpo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.List;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.imageio.IIOException;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprxkea extends ImageReader {
   public static final int spr_u2019_ = 0;
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 4;
   private boolean spr_u2018_ = false;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 6;
   private boolean spr_u203C_;
   private sprbgea spr_u201D_;
   private sprmmea spr_u2031_ = null;

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return null;
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      this.spr_u2122__u00AC__uFEFF__u2014_/* $VF was: spr™¬﻿— */();
      return 1;
   }

   @Override
   public int getHeight(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u201D_.spr_u2523__u2120_/* $VF was: spr┣℠ */().spr_u215F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅟﻿—﻿— */();
   }

   @Override
   public int getWidth(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u201D_.spr_u2523__u2120_/* $VF was: spr┣℠ */().spr_u21A1__u224B_/* $VF was: spr↡≋ */();
   }

   @Override
   public Iterator<ImageTypeSpecifier> getImageTypes(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      int j = this.spr_u201D_.spr_u2523__u2120_/* $VF was: spr┣℠ */().spr_u222F__u2013__uFEFF__u2014_/* $VF was: spr∯–﻿— */();
      int k = this.spr_u201D_.spr_u2523__u2120_/* $VF was: spr┣℠ */().spr_u25A6__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▦﻿—﻿— */();
      ArrayList arraylist = new ArrayList(1);
      ArrayList arraylist1;
      switch (k) {
         case 0:

            this.spr_u322F__u20E0__u00AC__uFEFF__u2014_/* $VF was: spr㈯⃠¬﻿— */(arraylist, j);
            arraylist1 = arraylist;
            break;
         case 1:
         case 5:
         default:
            throw new sprawja(
               new StringBuilder()
                  .insert(
                     0,
                     sprrya.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "(}?\u0013\u0011^\u0019T\u001d\u0013\fJ\bVX@\u0010\\\r_\u001c\u0013\u001aVX\\\u0016\u0013\u0017UX\u001bH\u0013U\u0013?A\u001dJ\u000bP\u0019_\u001d\u001fX\u0001X\u001eXg\nF\u001dP\u0017_\u0017F\n\u001fX\u0000X\u001eXz\u0016W\u001dK\u001dWUP\u0017_\u0017F\n\u001fX\u0007X\u001eXt\nV\u0001@\u001bR\u0014VXD\u0011G\u0010\u0013\u0019_\b[\u0019\u001fX\u0005X\u001eXg\nF\u001dP\u0017_\u0017F\n\u0013\u000fZ\f[XR\u0014C\u0010RQ\u0013\u001aF\f\u0013\u001f\\\f\u0013"
                     )
                  )
                  .append(k)
                  .toString()
            );
         case 2:
            this.spr_u21C7__u00AC__uFEFF__u2014_/* $VF was: spr⇇¬﻿— */(arraylist, j);
            arraylist1 = arraylist;
            break;
         case 3:
            this.spr_u201C__u00AC__uFEFF__u2014_/* $VF was: spr“¬﻿— */(arraylist, j);
            arraylist1 = arraylist;
            break;
         case 4:
            this.spr_u257E__u00AC__uFEFF__u2014_/* $VF was: spr╾¬﻿— */(arraylist, j);
            arraylist1 = arraylist;
            break;
         case 6:
            this.spr_u2543__u00AC__uFEFF__u2014_/* $VF was: spr╃¬﻿— */(arraylist, j);
            arraylist1 = arraylist;
      }

      return arraylist1.iterator();
   }

   @Override
   public void setInput(Object object) {
      this.input = object;
   }

   @Override
   public java.awt.image.BufferedImage read(int arg0, javax.imageio.ImageReadParam arg1) throws java.io.IOException {
      this.spr_u2515__u2521_((int)(arg0));
      java.awt.image.BufferedImage recoveredValue0 = this.spr_u00A9__u00A9__uFEFF__u2014_((javax.imageio.ImageReadParam)(arg1));
      java.awt.image.BufferedImage recoveredValue1 = this.spr_u2589__u00AC__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue0), (int)(arg0));
      return (java.awt.image.BufferedImage)(recoveredValue1);
   }

   public sprxkea(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u201D_ = null;
      this.spr_u203C_ = false;
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IIOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u201D_;
   }

   
       private void spr_u2523__u2013_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         this.spr_u2122__u00AC__uFEFF__u2014_();
         com.spire.presentation.packages.sprmmea recoveredValue7 = new com.spire.presentation.packages.sprmmea((java.io.InputStream)((com.spire.presentation.packages.sprxkea.spr_u233E__u00A9__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(((javax.imageio.stream.ImageInputStream)((java.lang.Object)((super.input)))))))), (java.lang.String)((com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(("\b]\u001fZ\u0016C\rG"))))));
         ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_ = recoveredValue7;
         com.spire.presentation.packages.sprmmea recoveredValue8 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprmmea)(recoveredValue8)).spr_u2122__u00AC__uFEFF__u2014_();
         com.spire.presentation.packages.sprmmea recoveredValue9 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprmmea)(recoveredValue9)).spr_u00A7__u2013__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprmmea recoveredValue10 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
         com.spire.presentation.packages.sprbgea recoveredValue11 = ((com.spire.presentation.packages.sprmmea)(recoveredValue10)).spr_u25CD__uFEFF__u2014__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_ = recoveredValue11;
         boolean recoveredValue12 = this.spr_u2539__u00AC__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_ = recoveredValue12;
         ((com.spire.presentation.packages.sprxkea)(this)).spr_u2018_ = ((1 & 1) != 0);
         return;
      }
   }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 != 0) {
               throw new IndexOutOfBoundsException(sprrya.spr_u2156__u201C_((String)"\u0011^\u0019T\u001dz\u0016W\u001dKX\u0012E\u0013H\u0012"));
           }
       }

   private /* synthetic */ void spr_u2122__u00AC__uFEFF__u2014_() {
        if (this.input == null) {
            throw new spreica(sprxpo.spr_u2156__u201C_((String)"\u00058k>%'>#k$$\"94.w82?v"));
        }
    }

   private void spr_u257E__u00AC__uFEFF__u2014_(java.util.List<javax.imageio.ImageTypeSpecifier> arg0, int arg1) {
      if (arg1 == 8) {
         this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
         return;
      } else {
         if (!(arg1 == 16)) {
            com.spire.presentation.packages.sprawja recoveredValue8 = new com.spire.presentation.packages.sprawja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\u0015\"#\u000f2;##w-89w\f%..84*;.w<>??k6''#6k\u0007\u0005\u0010k>&6,2k$#8>;/w)2k8%2k8-wcogwzabw)\"?w,8?w"))))))))).append((int)(arg1))))).toString())));
            throw recoveredValue8;
         }
         this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
         return;
      }
   }

   private void spr_u21C7__u00AC__uFEFF__u2014_(java.util.List<javax.imageio.ImageTypeSpecifier> arg0, int arg1) {
      if (arg1 == 8) {
         boolean recoveredValue0 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
         if (!((recoveredValue0 ? 1 : 0) == 0)) {
            this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
            return;
         }
         javax.imageio.ImageTypeSpecifier recoveredValue1 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(5));
         boolean recoveredValue2 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue1));
         javax.imageio.ImageTypeSpecifier recoveredValue3 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(1));
         boolean recoveredValue4 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue3));
         javax.imageio.ImageTypeSpecifier recoveredValue5 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(4));
         boolean recoveredValue6 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue5));
         return;
      } else {
         if (!(arg1 == 16)) {
            com.spire.presentation.packages.sprawja recoveredValue15 = new com.spire.presentation.packages.sprawja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(("q\u0011G<V\bG\u0010\u0013\u001e\\\n\u0013,A\rV\u001b\\\u0014\\\rAXc6tXZ\u0015R\u001fVX@\u0010\\\r_\u001c\u0013\u001aVX\\\u0016VX\\\u001e\u0013P\u000bT\u0013I\u0005Q\u0013\u001aF\f\u0013\u001f\\\f\u0013"))))))))).append((int)(arg1))))).toString())));
            throw recoveredValue15;
         }
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
         if (!((recoveredValue16 ? 1 : 0) == 0)) {
            this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
            return;
         }
         javax.imageio.ImageTypeSpecifier recoveredValue17 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(5));
         boolean recoveredValue18 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue17));
         javax.imageio.ImageTypeSpecifier recoveredValue19 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(1));
         boolean recoveredValue20 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue19));
         javax.imageio.ImageTypeSpecifier recoveredValue21 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(4));
         boolean recoveredValue22 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue21));
         return;
      }
   }

   private void spr_u2543__u00AC__uFEFF__u2014_(java.util.List<javax.imageio.ImageTypeSpecifier> arg0, int arg1) {
      if (arg1 == 8) {
         this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
         return;
      } else {
         if (!(arg1 == 16)) {
            com.spire.presentation.packages.sprawja recoveredValue8 = new com.spire.presentation.packages.sprawja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\t>?\u0013.'??k1$%k\u00039\".4$;$\"9w<>??k6''#6k\u0007\u0005\u0010k>&6,2k$#8>;/w)2k8%2k8-wcogwzabw)\"?w,8?w"))))))))).append((int)(arg1))))).toString())));
            throw recoveredValue8;
         }
         this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
         return;
      }
   }

   private void spr_u201C__u00AC__uFEFF__u2014_(java.util.List<javax.imageio.ImageTypeSpecifier> arg0, int arg1) {
      if (arg1 == 1) {
         boolean recoveredValue0 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
         if (!((recoveredValue0 ? 1 : 0) == 0)) {
            this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
            return;
         }
         com.spire.presentation.packages.sprbgea recoveredValue1 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdfea recoveredValue2 = ((com.spire.presentation.packages.sprbgea)(recoveredValue1)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
         byte[][] recoveredValue3 = ((com.spire.presentation.packages.sprdfea)(recoveredValue2)).spr_u2020__u250D_();
         byte[] recoveredValue4 = recoveredValue3[0];
         byte[] recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprbgea recoveredValue6 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdfea recoveredValue7 = ((com.spire.presentation.packages.sprbgea)(recoveredValue6)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
         byte[][] recoveredValue8 = ((com.spire.presentation.packages.sprdfea)(recoveredValue7)).spr_u2020__u250D_();
         byte[] recoveredValue9 = recoveredValue8[1];
         byte[] recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprbgea recoveredValue11 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdfea recoveredValue12 = ((com.spire.presentation.packages.sprbgea)(recoveredValue11)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
         byte[][] recoveredValue13 = ((com.spire.presentation.packages.sprdfea)(recoveredValue12)).spr_u2020__u250D_();
         byte[] recoveredValue14 = recoveredValue13[2];
         byte[] recoveredValue15 = recoveredValue14;
         javax.imageio.ImageTypeSpecifier recoveredValue16 = com.spire.presentation.packages.sprhqfa.spr_u2021__u201D__uFEFF__u2014_((int)(arg1), (byte[])(recoveredValue5), (byte[])(recoveredValue10), (byte[])(recoveredValue15));
         boolean recoveredValue17 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue16));
         return;
      } else {
         if (arg1 == 2) {
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
            if (!((recoveredValue18 ? 1 : 0) == 0)) {
               this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
               return;
            }
            com.spire.presentation.packages.sprbgea recoveredValue19 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdfea recoveredValue20 = ((com.spire.presentation.packages.sprbgea)(recoveredValue19)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
            byte[][] recoveredValue21 = ((com.spire.presentation.packages.sprdfea)(recoveredValue20)).spr_u2020__u250D_();
            byte[] recoveredValue22 = recoveredValue21[0];
            byte[] recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprbgea recoveredValue24 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdfea recoveredValue25 = ((com.spire.presentation.packages.sprbgea)(recoveredValue24)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
            byte[][] recoveredValue26 = ((com.spire.presentation.packages.sprdfea)(recoveredValue25)).spr_u2020__u250D_();
            byte[] recoveredValue27 = recoveredValue26[1];
            byte[] recoveredValue28 = recoveredValue27;
            com.spire.presentation.packages.sprbgea recoveredValue29 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
            com.spire.presentation.packages.sprdfea recoveredValue30 = ((com.spire.presentation.packages.sprbgea)(recoveredValue29)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
            byte[][] recoveredValue31 = ((com.spire.presentation.packages.sprdfea)(recoveredValue30)).spr_u2020__u250D_();
            byte[] recoveredValue32 = recoveredValue31[2];
            byte[] recoveredValue33 = recoveredValue32;
            javax.imageio.ImageTypeSpecifier recoveredValue34 = com.spire.presentation.packages.sprhqfa.spr_u2021__u201D__uFEFF__u2014_((int)(arg1), (byte[])(recoveredValue23), (byte[])(recoveredValue28), (byte[])(recoveredValue33));
            boolean recoveredValue35 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue34));
            return;
         } else {
            if (arg1 == 4) {
               boolean recoveredValue36 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
               if (!((recoveredValue36 ? 1 : 0) == 0)) {
                  this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
                  return;
               }
               com.spire.presentation.packages.sprbgea recoveredValue37 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
               com.spire.presentation.packages.sprdfea recoveredValue38 = ((com.spire.presentation.packages.sprbgea)(recoveredValue37)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
               byte[][] recoveredValue39 = ((com.spire.presentation.packages.sprdfea)(recoveredValue38)).spr_u2020__u250D_();
               byte[] recoveredValue40 = recoveredValue39[0];
               byte[] recoveredValue41 = recoveredValue40;
               com.spire.presentation.packages.sprbgea recoveredValue42 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
               com.spire.presentation.packages.sprdfea recoveredValue43 = ((com.spire.presentation.packages.sprbgea)(recoveredValue42)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
               byte[][] recoveredValue44 = ((com.spire.presentation.packages.sprdfea)(recoveredValue43)).spr_u2020__u250D_();
               byte[] recoveredValue45 = recoveredValue44[1];
               byte[] recoveredValue46 = recoveredValue45;
               com.spire.presentation.packages.sprbgea recoveredValue47 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
               com.spire.presentation.packages.sprdfea recoveredValue48 = ((com.spire.presentation.packages.sprbgea)(recoveredValue47)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
               byte[][] recoveredValue49 = ((com.spire.presentation.packages.sprdfea)(recoveredValue48)).spr_u2020__u250D_();
               byte[] recoveredValue50 = recoveredValue49[2];
               byte[] recoveredValue51 = recoveredValue50;
               javax.imageio.ImageTypeSpecifier recoveredValue52 = com.spire.presentation.packages.sprhqfa.spr_u2021__u201D__uFEFF__u2014_((int)(arg1), (byte[])(recoveredValue41), (byte[])(recoveredValue46), (byte[])(recoveredValue51));
               boolean recoveredValue53 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue52));
               return;
            } else {
               if (!(arg1 == 8)) {
                  com.spire.presentation.packages.sprawja recoveredValue62 = new com.spire.presentation.packages.sprawja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\t>?\u0013.'??k1$%k\u001e%3./.3f4$;$\"9w\u001b\u0019\fw\":*0.w8?$\"'3k5.w$9.w$1k\u007fz{kegw\u007f{kobw)\"?w,8?w"))))))))).append((int)(arg1))))).toString())));
                  throw recoveredValue62;
               }
               boolean recoveredValue63 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
               if (!((recoveredValue63 ? 1 : 0) == 0)) {
                  this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
                  return;
               }
               com.spire.presentation.packages.sprbgea recoveredValue64 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
               com.spire.presentation.packages.sprdfea recoveredValue65 = ((com.spire.presentation.packages.sprbgea)(recoveredValue64)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
               byte[][] recoveredValue66 = ((com.spire.presentation.packages.sprdfea)(recoveredValue65)).spr_u2020__u250D_();
               byte[] recoveredValue67 = recoveredValue66[0];
               byte[] recoveredValue68 = recoveredValue67;
               com.spire.presentation.packages.sprbgea recoveredValue69 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
               com.spire.presentation.packages.sprdfea recoveredValue70 = ((com.spire.presentation.packages.sprbgea)(recoveredValue69)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
               byte[][] recoveredValue71 = ((com.spire.presentation.packages.sprdfea)(recoveredValue70)).spr_u2020__u250D_();
               byte[] recoveredValue72 = recoveredValue71[1];
               byte[] recoveredValue73 = recoveredValue72;
               com.spire.presentation.packages.sprbgea recoveredValue74 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
               com.spire.presentation.packages.sprdfea recoveredValue75 = ((com.spire.presentation.packages.sprbgea)(recoveredValue74)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
               byte[][] recoveredValue76 = ((com.spire.presentation.packages.sprdfea)(recoveredValue75)).spr_u2020__u250D_();
               byte[] recoveredValue77 = recoveredValue76[2];
               byte[] recoveredValue78 = recoveredValue77;
               javax.imageio.ImageTypeSpecifier recoveredValue79 = com.spire.presentation.packages.sprhqfa.spr_u2021__u201D__uFEFF__u2014_((int)(arg1), (byte[])(recoveredValue68), (byte[])(recoveredValue73), (byte[])(recoveredValue78));
               boolean recoveredValue80 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue79));
               return;
            }
         }
      }
   }

   private void spr_u322F__u20E0__u00AC__uFEFF__u2014_(java.util.List<javax.imageio.ImageTypeSpecifier> arg0, int arg1) {
      if (arg1 == 1) {
         boolean recoveredValue0 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
         if (!((recoveredValue0 ? 1 : 0) == 0)) {
            this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
            return;
         }
         javax.imageio.ImageTypeSpecifier recoveredValue1 = com.spire.presentation.packages.sprhqfa.spr_u322B__u20E1__u201C__uFEFF__u2014_((int)(arg1));
         boolean recoveredValue2 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue1));
         return;
      } else {
         if (arg1 == 2) {
            boolean recoveredValue3 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
            if (!((recoveredValue3 ? 1 : 0) == 0)) {
               this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
               return;
            }
            javax.imageio.ImageTypeSpecifier recoveredValue4 = com.spire.presentation.packages.sprhqfa.spr_u322B__u20E1__u201C__uFEFF__u2014_((int)(arg1));
            boolean recoveredValue5 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue4));
            return;
         } else {
            if (arg1 == 4) {
               boolean recoveredValue6 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
               if (!((recoveredValue6 ? 1 : 0) == 0)) {
                  this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
                  return;
               }
               javax.imageio.ImageTypeSpecifier recoveredValue7 = com.spire.presentation.packages.sprhqfa.spr_u322B__u20E1__u201C__uFEFF__u2014_((int)(arg1));
               boolean recoveredValue8 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue7));
               return;
            } else {
               if (arg1 == 8) {
                  boolean recoveredValue9 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
                  if (!((recoveredValue9 ? 1 : 0) == 0)) {
                     this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
                     return;
                  }
                  javax.imageio.ImageTypeSpecifier recoveredValue10 = com.spire.presentation.packages.sprhqfa.spr_u322B__u20E1__u201C__uFEFF__u2014_((int)(arg1));
                  boolean recoveredValue11 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue10));
                  return;
               } else {
                  if (!(arg1 == 16)) {
                     com.spire.presentation.packages.sprawja recoveredValue20 = new com.spire.presentation.packages.sprawja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("\u0015\"#\u000f2;##w-89w\f%..84*;.w\u001b\u0019\fw\":*0.w8?$\"'3k5.w$9.w$1k\u007fz{kegw\u007f{kogwzabw)\"?w,8?w"))))))))).append((int)(arg1))))).toString())));
                     throw recoveredValue20;
                  }
                  boolean recoveredValue21 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
                  if (!((recoveredValue21 ? 1 : 0) == 0)) {
                     this.spr_u222C__u00A9__uFEFF__u2014_((java.util.List<javax.imageio.ImageTypeSpecifier>)(arg0));
                     return;
                  }
                  javax.imageio.ImageTypeSpecifier recoveredValue22 = com.spire.presentation.packages.sprhqfa.spr_u322B__u20E1__u201C__uFEFF__u2014_((int)(arg1));
                  boolean recoveredValue23 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue22));
                  return;
               }
            }
         }
      }
   }

   private void spr_u222C__u00A9__uFEFF__u2014_(java.util.List<javax.imageio.ImageTypeSpecifier> arg0) {
      javax.imageio.ImageTypeSpecifier recoveredValue0 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(6));
      boolean recoveredValue1 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue0));
      javax.imageio.ImageTypeSpecifier recoveredValue2 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(2));
      boolean recoveredValue3 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue2));
      return;
   }

   private java.awt.image.BufferedImage spr_u2589__u00AC__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int arg1) throws javax.imageio.IIOException {
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprmmea recoveredValue3 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
      com.spire.presentation.packages.sprndea recoveredValue4 = ((com.spire.presentation.packages.sprmmea)(recoveredValue3)).spr_u2030_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprndea)(recoveredValue4)).spr_u00B6_;
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprbgea recoveredValue7 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
      double[] recoveredValue8 = ((com.spire.presentation.packages.sprbgea)(recoveredValue7)).spr_u2327__u253A_();
      double[] recoveredValue9 = recoveredValue8;
      double recoveredValue10 = recoveredValue8[0];
      int recoveredValue11 = (recoveredValue10 > 0.0D ? 1 : recoveredValue10 == 0.0D ? 0 : -1);
      if (recoveredValue11 <= 0) {
         java.lang.String recoveredValue12 = "\u001aZ\f@\bc\u0011K\u001d_";
         java.lang.String recoveredValue13 = com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
         java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue6));
         java.lang.Object recoveredValue15 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue13), (java.lang.Object)(recoveredValue14));
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
         if ((recoveredValue16 ? 1 : 0) == 0) {
            java.awt.image.BufferedImage recoveredValue21 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
            return (java.awt.image.BufferedImage)(recoveredValue21);
         } else {
            java.lang.String recoveredValue22 = "'\"/.;\r89:*#";
            java.lang.String recoveredValue23 = com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
            java.lang.Integer recoveredValue24 = java.lang.Integer.valueOf((int)(2498570));
            java.lang.Object recoveredValue25 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue23), (java.lang.Object)(recoveredValue24));
            java.lang.String recoveredValue26 = "\u001aZ\f@\bc\u0011K\u001d_";
            java.lang.String recoveredValue27 = com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
            java.lang.Integer recoveredValue28 = java.lang.Integer.valueOf((int)(32));
            java.lang.Object recoveredValue29 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue27), (java.lang.Object)(recoveredValue28));
            java.awt.image.BufferedImage recoveredValue34 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
            return (java.awt.image.BufferedImage)(recoveredValue34);
         }
      } else {
         double recoveredValue35 = recoveredValue9[1];
         int recoveredValue36 = (recoveredValue35 > 0.0D ? 1 : recoveredValue35 == 0.0D ? 0 : -1);
         if (recoveredValue36 <= 0) {
            java.lang.String recoveredValue37 = "\u001aZ\f@\bc\u0011K\u001d_";
            java.lang.String recoveredValue38 = com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
            java.lang.Integer recoveredValue39 = java.lang.Integer.valueOf((int)(recoveredValue6));
            java.lang.Object recoveredValue40 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue38), (java.lang.Object)(recoveredValue39));
            boolean recoveredValue41 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
            if ((recoveredValue41 ? 1 : 0) == 0) {
               java.awt.image.BufferedImage recoveredValue46 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
               return (java.awt.image.BufferedImage)(recoveredValue46);
            } else {
               java.lang.String recoveredValue47 = "'\"/.;\r89:*#";
               java.lang.String recoveredValue48 = com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
               java.lang.Integer recoveredValue49 = java.lang.Integer.valueOf((int)(2498570));
               java.lang.Object recoveredValue50 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue48), (java.lang.Object)(recoveredValue49));
               java.lang.String recoveredValue51 = "\u001aZ\f@\bc\u0011K\u001d_";
               java.lang.String recoveredValue52 = com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
               java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(32));
               java.lang.Object recoveredValue54 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue52), (java.lang.Object)(recoveredValue53));
               java.awt.image.BufferedImage recoveredValue59 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
               return (java.awt.image.BufferedImage)(recoveredValue59);
            }
         } else {
            java.lang.String recoveredValue60 = "\u001cC\u0011k";
            java.lang.String recoveredValue61 = com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
            double recoveredValue62 = recoveredValue9[0];
            float recoveredValue63 = (float)(recoveredValue62);
            java.lang.Float recoveredValue64 = java.lang.Float.valueOf((float)(recoveredValue63));
            java.lang.Object recoveredValue65 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue61), (java.lang.Object)(recoveredValue64));
            java.lang.String recoveredValue66 = "/'\"\u000e";
            java.lang.String recoveredValue67 = com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
            double recoveredValue68 = recoveredValue9[1];
            float recoveredValue69 = (float)(recoveredValue68);
            java.lang.Float recoveredValue70 = java.lang.Float.valueOf((float)(recoveredValue69));
            java.lang.Object recoveredValue71 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue67), (java.lang.Object)(recoveredValue70));
            java.lang.String recoveredValue72 = "\u001aZ\f@\bc\u0011K\u001d_";
            java.lang.String recoveredValue73 = com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
            java.lang.Integer recoveredValue74 = java.lang.Integer.valueOf((int)(recoveredValue6));
            java.lang.Object recoveredValue75 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue73), (java.lang.Object)(recoveredValue74));
            boolean recoveredValue76 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u203C_;
            if ((recoveredValue76 ? 1 : 0) == 0) {
               java.awt.image.BufferedImage recoveredValue81 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
               return (java.awt.image.BufferedImage)(recoveredValue81);
            } else {
               java.lang.String recoveredValue82 = "'\"/.;\r89:*#";
               java.lang.String recoveredValue83 = com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(recoveredValue82));
               java.lang.Integer recoveredValue84 = java.lang.Integer.valueOf((int)(2498570));
               java.lang.Object recoveredValue85 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue83), (java.lang.Object)(recoveredValue84));
               java.lang.String recoveredValue86 = "\u001aZ\f@\bc\u0011K\u001d_";
               java.lang.String recoveredValue87 = com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
               java.lang.Integer recoveredValue88 = java.lang.Integer.valueOf((int)(32));
               java.lang.Object recoveredValue89 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue87), (java.lang.Object)(recoveredValue88));
               java.awt.image.BufferedImage recoveredValue94 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue2));
               return (java.awt.image.BufferedImage)(recoveredValue94);
            }
         }
      }
   }

   private boolean spr_u2539__u00AC__uFEFF__u2014_() {
      com.spire.presentation.packages.sprmmea recoveredValue0 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
      com.spire.presentation.packages.sprndea recoveredValue1 = ((com.spire.presentation.packages.sprmmea)(recoveredValue0)).spr_u2030_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprndea)(recoveredValue1)).spr_u00B6_;
      if (recoveredValue2 <= 32) {
         com.spire.presentation.packages.sprbgea recoveredValue3 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
         com.spire.presentation.packages.sprggea recoveredValue4 = ((com.spire.presentation.packages.sprbgea)(recoveredValue3)).spr_u2523__u2120_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprggea)(recoveredValue4)).spr_u25A6__uFEFF__u2014__uFEFF__u2014_();
         switch (recoveredValue5) {
            case 0: {
            com.spire.presentation.packages.sprxkea recoveredValue6 = (com.spire.presentation.packages.sprxkea)(this);
            looprecoveredValue7: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprxkea recoveredValue8 = (com.spire.presentation.packages.sprxkea)(recoveredValue6);
                  recoveredValue6 = recoveredValue8;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprmmea recoveredValue9 = ((com.spire.presentation.packages.sprxkea)(recoveredValue6)).spr_u2031_;
                  com.spire.presentation.packages.sprndea recoveredValue10 = ((com.spire.presentation.packages.sprmmea)(recoveredValue9)).spr_u2030_;
                  int recoveredValue11 = ((com.spire.presentation.packages.sprndea)(recoveredValue10)).spr_u00B6_;
                  if (recoveredValue11 == 1) {
                     com.spire.presentation.packages.sprbgea recoveredValue12 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
                     com.spire.presentation.packages.sprpiea recoveredValue13 = ((com.spire.presentation.packages.sprbgea)(recoveredValue12)).spr_u2517__uFEFF__u2014__uFEFF__u2014_();
                     if (recoveredValue13 == null) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
            }
            case 1: case 5: default: {
            com.spire.presentation.packages.sprbgea recoveredValue14 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
            com.spire.presentation.packages.sprpiea recoveredValue15 = ((com.spire.presentation.packages.sprbgea)(recoveredValue14)).spr_u2517__uFEFF__u2014__uFEFF__u2014_();
            if (recoveredValue15 == null) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
            }
            case 2: {
            com.spire.presentation.packages.sprbgea recoveredValue16 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
            com.spire.presentation.packages.sprpiea recoveredValue17 = ((com.spire.presentation.packages.sprbgea)(recoveredValue16)).spr_u2517__uFEFF__u2014__uFEFF__u2014_();
            if (recoveredValue17 == null) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
            }
            case 3: {
            com.spire.presentation.packages.sprbgea recoveredValue18 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
            com.spire.presentation.packages.sprggea recoveredValue19 = ((com.spire.presentation.packages.sprbgea)(recoveredValue18)).spr_u2523__u2120_();
            int recoveredValue20 = ((com.spire.presentation.packages.sprggea)(recoveredValue19)).spr_u222F__u2013__uFEFF__u2014_();
            if (recoveredValue20 != 2) {
               com.spire.presentation.packages.sprbgea recoveredValue21 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
               com.spire.presentation.packages.sprpiea recoveredValue22 = ((com.spire.presentation.packages.sprbgea)(recoveredValue21)).spr_u2517__uFEFF__u2014__uFEFF__u2014_();
               if (recoveredValue22 == null) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               return ((1 & 1) != 0);
            }
            }
            case 4: {
            return ((1 & 1) != 0);
            }
            case 6: {
            return ((0 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   private java.awt.image.BufferedImage spr_u00A9__u00A9__uFEFF__u2014_(javax.imageio.ImageReadParam arg0) throws java.io.IOException {
      this.spr_u2523__u2013_();
      com.spire.presentation.packages.sprmmea recoveredValue0 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
      com.spire.presentation.packages.sprndea recoveredValue1 = ((com.spire.presentation.packages.sprmmea)(recoveredValue0)).spr_u2030_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprndea)(recoveredValue1)).spr_u2021_;
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprmmea recoveredValue4 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
      com.spire.presentation.packages.sprndea recoveredValue5 = ((com.spire.presentation.packages.sprmmea)(recoveredValue4)).spr_u2030_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprndea)(recoveredValue5)).spr_u2020_;
      int recoveredValue7 = recoveredValue6;
      java.util.Iterator recoveredValue8 = ((com.spire.presentation.packages.sprxkea)(this)).getImageTypes((int)(0));
      java.awt.image.BufferedImage recoveredValue9 = com.spire.presentation.packages.sprxkea.getDestination((javax.imageio.ImageReadParam)(arg0), (java.util.Iterator)(recoveredValue8), (int)(recoveredValue3), (int)(recoveredValue7));
      java.awt.image.BufferedImage recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.spramea recoveredValue20;
      tryExitrecoveredValue11: {
try {
         com.spire.presentation.packages.sprbgea recoveredValue12 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u201D_;
         com.spire.presentation.packages.sprggea recoveredValue13 = ((com.spire.presentation.packages.sprbgea)(recoveredValue12)).spr_u2523__u2120_();
         int recoveredValue14 = ((com.spire.presentation.packages.sprggea)(recoveredValue13)).spr_u25A6__uFEFF__u2014__uFEFF__u2014_();
         com.spire.presentation.packages.spramea recoveredValue15 = this.spr_u2508__u00A9__uFEFF__u2014_((int)(recoveredValue14), (java.awt.image.BufferedImage)(recoveredValue10));
         com.spire.presentation.packages.spramea recoveredValue16 = recoveredValue15;
         ((com.spire.presentation.packages.spramea)(recoveredValue15)).spr_u246B__u00AC__uFEFF__u2014_();
         recoveredValue20 = (com.spire.presentation.packages.spramea)(recoveredValue16);
         break tryExitrecoveredValue11;
      } catch (com.spire.presentation.packages.sprocea recoveredValue18) {
         com.spire.presentation.packages.sprmmea recoveredValue19 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprmmea)(recoveredValue19)).spr_u2502__u00AE_();
         return (java.awt.image.BufferedImage)(recoveredValue10);
      }
      }
      com.spire.presentation.packages.sprmmea recoveredValue21 = ((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprmmea)(recoveredValue21)).spr_u2502__u00AE_();
      return (java.awt.image.BufferedImage)(recoveredValue10);
   }

   private com.spire.presentation.packages.spramea spr_u2508__u00A9__uFEFF__u2014_(int arg0, java.awt.image.BufferedImage arg1) {
      switch (arg0) {
         case 0: {
         com.spire.presentation.packages.spragea recoveredValue2 = new com.spire.presentation.packages.spragea((com.spire.presentation.packages.sprmmea)((((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_)), (java.awt.image.BufferedImage)(arg1));
         return (com.spire.presentation.packages.spramea)(recoveredValue2);
         }
         case 1: case 5: default: {
         com.spire.presentation.packages.sprawja recoveredValue8 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprxpo.spr_u2156__u201C_((java.lang.String)(("(8'89\u001a$3.;"))))), (java.lang.String)((com.spire.presentation.packages.sprrya.spr_u2156__u201C_((java.lang.String)(("\u000b[\u0017F\u0014WXQ\u001d\u0013?A\u0019JP\u0003Q\u001fXt\nR\u0001r\u0014C\u0010RP\u0007Q\u001fXc\u0019_\u001dG\fVP\u0000Q\u001fXa\u001fQP\u0001Q\u001fXa\u001fQ\u0019\u001bN\u001a"))))));
         throw recoveredValue8;
         }
         case 2: {
         com.spire.presentation.packages.sprvdea recoveredValue11 = new com.spire.presentation.packages.sprvdea((com.spire.presentation.packages.sprmmea)((((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_)), (java.awt.image.BufferedImage)(arg1));
         return (com.spire.presentation.packages.spramea)(recoveredValue11);
         }
         case 3: {
         com.spire.presentation.packages.sprteea recoveredValue14 = new com.spire.presentation.packages.sprteea((com.spire.presentation.packages.sprmmea)((((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_)), (java.awt.image.BufferedImage)(arg1));
         return (com.spire.presentation.packages.spramea)(recoveredValue14);
         }
         case 4: {
         com.spire.presentation.packages.sprgnea recoveredValue17 = new com.spire.presentation.packages.sprgnea((com.spire.presentation.packages.sprmmea)((((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_)), (java.awt.image.BufferedImage)(arg1));
         return (com.spire.presentation.packages.spramea)(recoveredValue17);
         }
         case 6: {
         com.spire.presentation.packages.sprtdea recoveredValue20 = new com.spire.presentation.packages.sprtdea((com.spire.presentation.packages.sprmmea)((((com.spire.presentation.packages.sprxkea)(this)).spr_u2031_)), (java.awt.image.BufferedImage)(arg1));
         return (com.spire.presentation.packages.spramea)(recoveredValue20);
         }
      }
   }

   private static java.io.InputStream spr_u233E__u00A9__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0) {
      try {
         java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue2 = recoveredValue1;
         if (arg0 == null) {
            return (java.io.InputStream)(null);
         } else {
            ((javax.imageio.stream.ImageInputStream)(arg0)).mark();
            byte[] recoveredValue3 = new byte[1024];
            byte[] recoveredValue4 = recoveredValue3;
            javax.imageio.stream.ImageInputStream recoveredValue5 = (javax.imageio.stream.ImageInputStream)(arg0);
            looprecoveredValue6: while (true) {
               int recoveredValue7 = ((javax.imageio.stream.ImageInputStream)(recoveredValue5)).read((byte[])(recoveredValue4));
               int recoveredValue8 = recoveredValue7;
               if (recoveredValue7 <= -1) {
                  ((java.io.ByteArrayOutputStream)(recoveredValue2)).flush();
                  java.io.ByteArrayInputStream recoveredValue11 = new java.io.ByteArrayInputStream((byte[])((((java.io.ByteArrayOutputStream)(recoveredValue2)).toByteArray())));
                  java.io.ByteArrayInputStream recoveredValue12 = recoveredValue11;
                  ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
                  ((java.io.ByteArrayOutputStream)(recoveredValue2)).close();
                  return (java.io.InputStream)(recoveredValue12);
               } else {
                  ((java.io.ByteArrayOutputStream)(recoveredValue2)).write((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue8));
                  javax.imageio.stream.ImageInputStream recoveredValue13 = (javax.imageio.stream.ImageInputStream)(arg0);
                  recoveredValue5 = recoveredValue13;
                  continue looprecoveredValue6;
               }
            }
         }
      } catch (java.io.IOException recoveredValue14) {
         return (java.io.InputStream)(null);
      }
   }
}
