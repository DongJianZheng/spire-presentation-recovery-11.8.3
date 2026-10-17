package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbfea;
import com.spire.presentation.packages.sprbkfa;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprejea;
import com.spire.presentation.packages.sprgha;
import com.spire.presentation.packages.sprhqfa;
import com.spire.presentation.packages.sprkiea;
import com.spire.presentation.packages.sprljea;
import com.spire.presentation.packages.sprndo;
import com.spire.presentation.packages.sprpdga;
import com.spire.presentation.packages.sprpmfa;
import com.spire.presentation.packages.sprpzea;
import com.spire.presentation.packages.sprtcfa;
import com.spire.presentation.packages.sprvqfa;
import com.spire.presentation.packages.sprvsea;
import com.spire.presentation.packages.sprwcea;
import com.spire.presentation.packages.sprxeea;
import com.spire.presentation.packages.sprxlea;
import com.spire.presentation.packages.spryrh;
import java.awt.image.DataBufferByte;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprqfea extends ImageReader {
   private spreen spr_u2020_;
   private sprpzea spr_u2026_;
   private boolean spr_u203C_;
   private static final ImageTypeSpecifier[] spr_u201D_;
   private int spr_u2031_ = 0;

   @Override
   public Iterator<ImageTypeSpecifier> getImageTypes(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      ImageTypeSpecifier imagetypespecifier = this.spr_u2447__u00A9__uFEFF__u2014_/* $VF was: spr⑇©﻿— */(this.spr_u2031_);
      ArrayList arraylist = new ArrayList(1);
      switch (this.spr_u2031_) {
         case 1:

            arraylist.add(imagetypespecifier);
            arraylist.add(this.spr_u2447__u00A9__uFEFF__u2014_/* $VF was: spr⑇©﻿— */(2));
            return arraylist.iterator();
         case 2:
            arraylist.add(imagetypespecifier);
            return arraylist.iterator();
         case 3:
            arraylist.add(this.spr_u2447__u00A9__uFEFF__u2014_/* $VF was: spr⑇©﻿— */(2));
            arraylist.add(this.spr_u2447__u00A9__uFEFF__u2014_/* $VF was: spr⑇©﻿— */(1));
            if (sprejea.spr_u251A__u00A9__uFEFF__u2014_/* $VF was: spr┚©﻿— */() != null) {
               arraylist.add(this.spr_u2447__u00A9__uFEFF__u2014_/* $VF was: spr⑇©﻿— */(5));
               return arraylist.iterator();
            }
            break;
         case 4:
            if (this.spr_u246B__u00A9__uFEFF__u2014_/* $VF was: spr⑫©﻿— */()) {
               arraylist.add(sprhqfa.spr_u21A0__u2021__uFEFF__u2014_/* $VF was: spr↠‡﻿— */(this.spr_u2026_.spr_u2534__u00A9__uFEFF__u2014_/* $VF was: spr┴©﻿— */(), this.spr_u2026_.spr_u2595__u00AE__uFEFF__u2014_/* $VF was: spr▕®﻿— */()));
            }

            arraylist.add(imagetypespecifier);
            return arraylist.iterator();
         case 5:
         case 11:
            if (this.spr_u25A4__u00AC__uFEFF__u2014_/* $VF was: spr▤¬﻿— */()) {
               arraylist.add(sprhqfa.spr_u2585__u201D__uFEFF__u2014_/* $VF was: spr▅”﻿— */());
            }

            if (imagetypespecifier != null) {
               arraylist.add(imagetypespecifier);
            }

            arraylist.add(this.spr_u2447__u00A9__uFEFF__u2014_/* $VF was: spr⑇©﻿— */(2));
            return arraylist.iterator();
         case 6:
            arraylist.add(imagetypespecifier);
            return arraylist.iterator();
         case 7:
            arraylist.add(this.spr_u2447__u00A9__uFEFF__u2014_/* $VF was: spr⑇©﻿— */(6));
         case 8:
         case 9:
         default:
            break;
         case 10:
            if (imagetypespecifier != null) {
               arraylist.add(imagetypespecifier);
               return arraylist.iterator();
            }
      }

      return arraylist.iterator();
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return 1;
   }

   public sprqfea(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u2020_ = null;
      this.spr_u2026_ = null;
      this.spr_u203C_ = false;
   }

   @Override
   public void setInput(Object object) {
      sprqfea sprqfea;
      if (object instanceof spreen) {
         this.spr_u2020_ = (spreen)object;
         sprqfea = this;
      } else {
         label25: {
            label24:
            if (object instanceof ImageInputStream) {
               try {
                  this.spr_u2020_ = sprpdga.spr_u2578__u2020__uFEFF__u2014_/* $VF was: spr╸†﻿— */((ImageInputStream)object);
               } catch (IOException ioexception) {
                  this.spr_u2020_ = null;
                  break label24;
               }

               sprqfea = this;
               break label25;
            }

            sprqfea = this;
         }
      }

      if (sprqfea.spr_u2020_ == null) {
         throw new IllegalArgumentException(
            spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u001e\u0015\u001f\u0004\u0002\u0013\u0013\u0002P\u001f\u001e\u0006\u0005\u0002P\u0002\t\u0006\u0015W")
         );
      }
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return new sprljea(this.spr_u2026_);
   }

   @Override
   public int getHeight(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u2026_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public java.awt.image.BufferedImage read(int arg0, javax.imageio.ImageReadParam arg1) throws java.io.IOException {
      this.spr_u2515__u2521_((int)(arg0));
      this.spr_u2523__u2013_();
      com.spire.presentation.packages.sprpzea recoveredValue0 = this.spr_u2026_;
      com.spire.presentation.packages.sprpzea recoveredValue1 = this.spr_u2026_;
      com.spire.presentation.packages.sprcrfa recoveredValue2 = ((com.spire.presentation.packages.sprpzea)(recoveredValue1)).spr_u2122__u2013_();
      int[] recoveredValue3 = ((com.spire.presentation.packages.sprpzea)(recoveredValue0)).spr_u2476__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue2));
      int[] recoveredValue4 = recoveredValue3;
      java.util.Iterator recoveredValue5 = ((com.spire.presentation.packages.sprqfea)(this)).getImageTypes((int)(arg0));
      int recoveredValue6 = ((com.spire.presentation.packages.sprqfea)(this)).getWidth((int)(arg0));
      int recoveredValue7 = ((com.spire.presentation.packages.sprqfea)(this)).getHeight((int)(arg0));
      java.awt.image.BufferedImage recoveredValue8 = com.spire.presentation.packages.sprqfea.getDestination((javax.imageio.ImageReadParam)(arg1), (java.util.Iterator)(recoveredValue5), (int)(recoveredValue6), (int)(recoveredValue7));
      java.awt.image.BufferedImage recoveredValue9 = recoveredValue8;
      this.spr_u2525__u00A9__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue8), (int[])(recoveredValue4));
      com.spire.presentation.packages.sprpzea recoveredValue10 = this.spr_u2026_;
      java.awt.image.BufferedImage recoveredValue11 = this.spr_u2013__u00A9__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue9), (com.spire.presentation.packages.sprpzea)(recoveredValue10));
      return (java.awt.image.BufferedImage)(recoveredValue11);
   }

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return null;
   }

   static {
      ImageTypeSpecifier[] aimagetypespecifier = new ImageTypeSpecifier[12];
      boolean flag = true;
      spr_u201D_ = aimagetypespecifier;
      spr_u201D_[1] = sprhqfa.spr_u322B__u20E1__u201C__uFEFF__u2014_/* $VF was: spr㈫⃡“﻿— */(8);
      spr_u201D_[2] = ImageTypeSpecifier.createFromBufferedImageType(5);
      spr_u201D_[6] = ImageTypeSpecifier.createFromBufferedImageType(6);
      spr_u201D_[4] = ImageTypeSpecifier.createFromBufferedImageType(1);
      if (sprejea.spr_u251A__u00A9__uFEFF__u2014_/* $VF was: spr┚©﻿— */() != null) {
         spr_u201D_[5] = ImageTypeSpecifier.createInterleaved(sprejea.spr_u251A__u00A9__uFEFF__u2014_/* $VF was: spr┚©﻿— */(), sprxlea.spr_u2242_[2], 0, false, false);
         spr_u201D_[10] = ImageTypeSpecifier.createInterleaved(sprejea.spr_u251A__u00A9__uFEFF__u2014_/* $VF was: spr┚©﻿— */(), sprxlea.spr_u2242_[3], 0, true, false);
      }
   }

   @Override
   public int getWidth(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   
       private /* synthetic */ void spr_u2523__u2013_() throws IOException {
           if (!this.spr_u203C_) {
               if (this.spr_u2020_ == null) {
                   throw new IllegalArgumentException(spryrh.spr_u2156__u201C_((String)"\u0019\u0018\u0000\u0003\u0004V\u001f\u0014\u001a\u0013\u0013\u0002P\u0001\u0011\u0005P\u0018\u001f\u0002P\u0005\u0015\u0002"));
               }
               sprvsea sprvsea2 = new sprvsea(this.spr_u2020_);
               sprwcea sprwcea2 = new sprwcea();
               this.spr_u2026_ = (sprpzea)sprwcea2.spr_u250C__u2019_(sprvsea2, null);
               if (this.spr_u2026_ == null) {
                   throw new IOException(sprndo.spr_u2156__u201C_((String)"t\b@\u0004M\u0003\u0001\u0012NFS\u0003@\u0002\u0001\fQ\u0003FFh\u000b@\u0001D"));
               }
               if (this.spr_u2026_.spr_u2531__u2026__uFEFF__u2014_().spr_u2021__u25A4_() == 2) {
                   if (this.spr_u2026_.spr_u2534__u00A9__uFEFF__u2014_() == null) {
                       this.spr_u2026_.spr_u2158__u00A9__uFEFF__u2014_(sprpmfa.spr_u2522__u201C__uFEFF__u2014_());
                   }
                   if (this.spr_u2026_.spr_u2595__u00AE__uFEFF__u2014_() == null) {
                       this.spr_u2026_.spr_u257D__u00AE__uFEFF__u2014_(sprpmfa.spr_u2013__u201C__uFEFF__u2014_());
                   }
               }
               if (this.spr_u2026_.spr_u2531__u2026__uFEFF__u2014_().spr_u2021__u25A4_() == 3) {
                   this.spr_u2026_.spr_u2154__u00B6__uFEFF__u2014_(true);
               }
               if (this.spr_u246B__u00A9__uFEFF__u2014_() || this.spr_u25A4__u00AC__uFEFF__u2014_()) {
                   this.spr_u2026_.spr_uFE3B__u00A7__uFEFF__u2014_((sprgha)new sprkiea((sprxeea)this.spr_u2026_.spr_u257C__u2122__uFEFF__u2014_(), this.spr_u2026_.spr_u25A9__u00A7__uFEFF__u2014_()));
               }
               sprqfea sprqfea2 = this;
               sprqfea2.spr_uFE34__u00A9__uFEFF__u2014_(sprqfea2.spr_u2026_);
               this.spr_u203C_ = true;
           }
       }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 < 0) {
               throw new IndexOutOfBoundsException(spryrh.spr_u2156__u201C_((String)"\u001f\u001d\u0017\u0017\u00139\u0018\u0014\u0013\bVLV@W"));
           }
       }

   private ImageTypeSpecifier spr_u2447__u00A9__uFEFF__u2014_(int arg0) {
      ImageTypeSpecifier var2 = null;
      if (arg0 > 0 && arg0 < 12) {
         var2 = spr_u201D_[arg0];
      }

      return var2;
   }

   private /* synthetic */ boolean spr_u246B__u00A9__uFEFF__u2014_() {
        return sprpdga.spr_u233B__u2046__uFEFF__u2014_() && this.spr_u2026_.spr_u2531__u2026__uFEFF__u2014_().spr_u2021__u25A4_() == 2;
    }

   private /* synthetic */ boolean spr_u25A4__u00AC__uFEFF__u2014_() {
        return sprpdga.spr_u233B__u2046__uFEFF__u2014_() && this.spr_u2026_.spr_u2531__u2026__uFEFF__u2014_().spr_u2021__u25A4_() == 3;
    }

   private void spr_u2525__u00A9__uFEFF__u2014_(java.awt.image.BufferedImage arg0, int[] arg1) {
      int recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
      int recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = this.spr_u246B__u00A9__uFEFF__u2014_();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         boolean recoveredValue5 = this.spr_u25A4__u00AC__uFEFF__u2014_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvqfa.spr_u201D__u2021__uFEFF__u2014_((int[])(arg1), (java.awt.image.BufferedImage)(arg0));
            return;
         } else {
            java.awt.image.WritableRaster recoveredValue6 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
            java.awt.image.DataBuffer recoveredValue7 = ((java.awt.image.WritableRaster)(recoveredValue6)).getDataBuffer();
            java.awt.image.DataBufferByte recoveredValue8 = (java.awt.image.DataBufferByte)(recoveredValue7);
            java.awt.image.DataBufferByte recoveredValue9 = recoveredValue8;
            byte[] recoveredValue10 = ((java.awt.image.DataBufferByte)(recoveredValue8)).getData();
            byte[] recoveredValue11 = recoveredValue10;
            int recoveredValue12 = 0;
            int recoveredValue13 = 0;
            int recoveredValue14 = 0;
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(recoveredValue13);
            int recoveredValue17 = (int)(recoveredValue14);
            int recoveredValue18 = (int)(0);
            looprecoveredValue19: while (true) {
               if (recoveredValue18 >= recoveredValue3) {
                  return;
               } else {
                  int recoveredValue20 = 0;
                  int recoveredValue21 = (int)(recoveredValue15);
                  int recoveredValue22 = (int)(recoveredValue16);
                  int recoveredValue23 = (int)(recoveredValue20);
                  int recoveredValue24 = (int)(0);
                  looprecoveredValue25: while (true) {
                     if (recoveredValue24 >= recoveredValue1) {
                        int recoveredValue26 = recoveredValue17 + (1);
                        int recoveredValue27 = (int)(recoveredValue21);
                        int recoveredValue28 = (int)(recoveredValue22);
                        int recoveredValue29 = (int)(recoveredValue26);
                        int recoveredValue30 = (int)(recoveredValue26);
                        recoveredValue15 = recoveredValue27;
                        recoveredValue16 = recoveredValue28;
                        recoveredValue17 = recoveredValue29;
                        recoveredValue18 = recoveredValue30;
                        continue looprecoveredValue19;
                     } else {
                        int recoveredValue31 = arg1[recoveredValue21];
                        int recoveredValue32 = recoveredValue31;
                        int recoveredValue33 = recoveredValue21 + (1);
                        int recoveredValue34 = (recoveredValue32 >> 24);
                        int recoveredValue35 = recoveredValue22 + (1);
                        int recoveredValue36 = (recoveredValue34 & 255);
                        int recoveredValue37 = (255 - recoveredValue36);
                        byte recoveredValue38 = (byte)(recoveredValue37);
                        recoveredValue11[recoveredValue22] = recoveredValue38;
                        int recoveredValue39 = (recoveredValue32 >> 16);
                        int recoveredValue40 = recoveredValue35 + (1);
                        int recoveredValue41 = (recoveredValue39 & 255);
                        int recoveredValue42 = (255 - recoveredValue41);
                        byte recoveredValue43 = (byte)(recoveredValue42);
                        recoveredValue11[recoveredValue35] = recoveredValue43;
                        int recoveredValue44 = (recoveredValue32 >> 8);
                        int recoveredValue45 = recoveredValue40 + (1);
                        int recoveredValue46 = (recoveredValue44 & 255);
                        int recoveredValue47 = (255 - recoveredValue46);
                        byte recoveredValue48 = (byte)(recoveredValue47);
                        recoveredValue11[recoveredValue40] = recoveredValue48;
                        int recoveredValue49 = (recoveredValue32 >> 0);
                        int recoveredValue50 = recoveredValue45 + (1);
                        int recoveredValue51 = (recoveredValue49 & 255);
                        int recoveredValue52 = (255 - recoveredValue51);
                        byte recoveredValue53 = (byte)(recoveredValue52);
                        int recoveredValue54 = recoveredValue23 + (1);
                        recoveredValue11[recoveredValue45] = recoveredValue53;
                        int recoveredValue55 = (int)(recoveredValue33);
                        int recoveredValue56 = (int)(recoveredValue50);
                        int recoveredValue57 = (int)(recoveredValue54);
                        int recoveredValue58 = (int)(recoveredValue54);
                        recoveredValue21 = recoveredValue55;
                        recoveredValue22 = recoveredValue56;
                        recoveredValue23 = recoveredValue57;
                        recoveredValue24 = recoveredValue58;
                        continue looprecoveredValue25;
                     }
                  }
               }
            }
         }
      } else {
         java.awt.image.WritableRaster recoveredValue59 = ((java.awt.image.BufferedImage)(arg0)).getRaster();
         java.awt.image.DataBuffer recoveredValue60 = ((java.awt.image.WritableRaster)(recoveredValue59)).getDataBuffer();
         java.awt.image.DataBufferByte recoveredValue61 = (java.awt.image.DataBufferByte)(recoveredValue60);
         java.awt.image.DataBufferByte recoveredValue62 = recoveredValue61;
         byte[] recoveredValue63 = ((java.awt.image.DataBufferByte)(recoveredValue61)).getData();
         byte[] recoveredValue64 = recoveredValue63;
         int recoveredValue65 = 0;
         int recoveredValue66 = 0;
         int recoveredValue67 = 0;
         int recoveredValue68 = (int)(recoveredValue65);
         int recoveredValue69 = (int)(recoveredValue66);
         int recoveredValue70 = (int)(recoveredValue67);
         int recoveredValue71 = (int)(0);
         looprecoveredValue72: while (true) {
            if (recoveredValue71 >= recoveredValue3) {
               return;
            } else {
               int recoveredValue73 = 0;
               int recoveredValue74 = (int)(recoveredValue68);
               int recoveredValue75 = (int)(recoveredValue69);
               int recoveredValue76 = (int)(recoveredValue73);
               int recoveredValue77 = (int)(0);
               looprecoveredValue78: while (true) {
                  if (recoveredValue77 >= recoveredValue1) {
                     int recoveredValue79 = recoveredValue70 + (1);
                     int recoveredValue80 = (int)(recoveredValue74);
                     int recoveredValue81 = (int)(recoveredValue75);
                     int recoveredValue82 = (int)(recoveredValue79);
                     int recoveredValue83 = (int)(recoveredValue79);
                     recoveredValue68 = recoveredValue80;
                     recoveredValue69 = recoveredValue81;
                     recoveredValue70 = recoveredValue82;
                     recoveredValue71 = recoveredValue83;
                     continue looprecoveredValue72;
                  } else {
                     int recoveredValue84 = arg1[recoveredValue74];
                     int recoveredValue85 = recoveredValue84;
                     int recoveredValue86 = recoveredValue74 + (1);
                     int recoveredValue87 = (recoveredValue85 >> 24);
                     int recoveredValue88 = recoveredValue75 + (1);
                     int recoveredValue89 = (recoveredValue87 & 255);
                     int recoveredValue90 = (255 - recoveredValue89);
                     byte recoveredValue91 = (byte)(recoveredValue90);
                     recoveredValue64[recoveredValue75] = recoveredValue91;
                     int recoveredValue92 = (recoveredValue85 >> 16);
                     int recoveredValue93 = recoveredValue88 + (1);
                     int recoveredValue94 = (recoveredValue92 & 255);
                     int recoveredValue95 = (255 - recoveredValue94);
                     byte recoveredValue96 = (byte)(recoveredValue95);
                     recoveredValue64[recoveredValue88] = recoveredValue96;
                     int recoveredValue97 = (recoveredValue85 >> 8);
                     int recoveredValue98 = recoveredValue93 + (1);
                     int recoveredValue99 = (recoveredValue97 & 255);
                     int recoveredValue100 = (255 - recoveredValue99);
                     byte recoveredValue101 = (byte)(recoveredValue100);
                     recoveredValue64[recoveredValue93] = recoveredValue101;
                     int recoveredValue102 = (recoveredValue85 >> 0);
                     int recoveredValue103 = recoveredValue98 + (1);
                     int recoveredValue104 = (recoveredValue102 & 255);
                     int recoveredValue105 = (255 - recoveredValue104);
                     byte recoveredValue106 = (byte)(recoveredValue105);
                     int recoveredValue107 = recoveredValue76 + (1);
                     recoveredValue64[recoveredValue98] = recoveredValue106;
                     int recoveredValue108 = (int)(recoveredValue86);
                     int recoveredValue109 = (int)(recoveredValue103);
                     int recoveredValue110 = (int)(recoveredValue107);
                     int recoveredValue111 = (int)(recoveredValue107);
                     recoveredValue74 = recoveredValue108;
                     recoveredValue75 = recoveredValue109;
                     recoveredValue76 = recoveredValue110;
                     recoveredValue77 = recoveredValue111;
                     continue looprecoveredValue78;
                  }
               }
            }
         }
      }
   }

   private void spr_uFE34__u00A9__uFEFF__u2014_(com.spire.presentation.packages.sprpzea arg0) {
      com.spire.presentation.packages.spromea recoveredValue0 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2531__u2026__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.spromea)(recoveredValue0)).spr_u2021__u25A4_();
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprqfea recoveredValue2 = (com.spire.presentation.packages.sprqfea)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprqfea recoveredValue4 = (com.spire.presentation.packages.sprqfea)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               ((com.spire.presentation.packages.sprqfea)(recoveredValue2)).spr_u2031_ = 1;
               return;
            }
         }
         }
         case 1: {
         ((com.spire.presentation.packages.sprqfea)(this)).spr_u2031_ = 3;
         return;
         }
         case 2: {
         ((com.spire.presentation.packages.sprqfea)(this)).spr_u2031_ = 4;
         return;
         }
         case 3: {
         ((com.spire.presentation.packages.sprqfea)(this)).spr_u2031_ = 11;
         return;
         }
         case 4: {
         ((com.spire.presentation.packages.sprqfea)(this)).spr_u2031_ = 2;
         return;
         }
         default: {
         ((com.spire.presentation.packages.sprqfea)(this)).spr_u2031_ = 0;
         return;
         }
      }
   }

   private java.awt.image.BufferedImage spr_u2013__u00A9__uFEFF__u2014_(java.awt.image.BufferedImage arg0, com.spire.presentation.packages.sprpzea arg1) {
      float recoveredValue0 = this.spr_u244A__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprpzea)(arg1));
      float recoveredValue1 = recoveredValue0;
      float recoveredValue2 = this.spr_uFE34__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprpzea)(arg1));
      float recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue1 > 0.0F ? 1 : recoveredValue1 == 0.0F ? 0 : -1);
      float recoveredValue11;
      joinrecoveredValue5: {
if (recoveredValue4 != 0) {
         recoveredValue11 = (float)(recoveredValue1);
         break joinrecoveredValue5;
      } else {
         int recoveredValue7 = (recoveredValue3 > 0.0F ? 1 : recoveredValue3 == 0.0F ? 0 : -1);
         if (recoveredValue7 == 0) {
            recoveredValue11 = (float)(recoveredValue1);
            break joinrecoveredValue5;
         } else {
            float recoveredValue9 = recoveredValue3;
            recoveredValue11 = (float)(recoveredValue9);
            break joinrecoveredValue5;
         }
      }
      }
      int recoveredValue12 = (recoveredValue3 > 0.0F ? 1 : recoveredValue3 == 0.0F ? 0 : -1);
      float recoveredValue19;
      joinrecoveredValue13: {
if (recoveredValue12 != 0) {
         recoveredValue19 = (float)(recoveredValue3);
         break joinrecoveredValue13;
      } else {
         int recoveredValue15 = (recoveredValue11 > 0.0F ? 1 : recoveredValue11 == 0.0F ? 0 : -1);
         if (recoveredValue15 == 0) {
            recoveredValue19 = (float)(recoveredValue3);
            break joinrecoveredValue13;
         } else {
            float recoveredValue17 = recoveredValue11;
            recoveredValue19 = (float)(recoveredValue17);
            break joinrecoveredValue13;
         }
      }
      }
      java.util.Hashtable recoveredValue21 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue22 = recoveredValue21;
      float recoveredValue23 = (recoveredValue11 * recoveredValue19);
      int recoveredValue24 = (recoveredValue23 > 0.0F ? 1 : recoveredValue23 == 0.0F ? 0 : -1);
      joinrecoveredValue25: {
if (recoveredValue24 == 0) {
         
         break joinrecoveredValue25;
      } else {
         java.lang.String recoveredValue27 = "\u0002Q\u000fy";
         java.lang.String recoveredValue28 = com.spire.presentation.packages.sprndo.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
         java.lang.Float recoveredValue29 = java.lang.Float.valueOf((float)(recoveredValue11));
         java.lang.Object recoveredValue30 = ((java.util.Hashtable)(recoveredValue22)).put((java.lang.Object)(recoveredValue28), (java.lang.Object)(recoveredValue29));
         java.lang.String recoveredValue31 = "\u0014\u0006\u0019/";
         java.lang.String recoveredValue32 = com.spire.presentation.packages.spryrh.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
         java.lang.Float recoveredValue33 = java.lang.Float.valueOf((float)(recoveredValue19));
         java.lang.Object recoveredValue34 = ((java.util.Hashtable)(recoveredValue22)).put((java.lang.Object)(recoveredValue32), (java.lang.Object)(recoveredValue33));
         
         break joinrecoveredValue25;
      }
      }
      boolean recoveredValue36 = this.spr_u246B__u00A9__uFEFF__u2014_();
      joinrecoveredValue37: {
if ((recoveredValue36 ? 1 : 0) != 0) {
         java.lang.String recoveredValue38 = "Q\u000fY\u0003M N\u0014L\u0007U";
         java.lang.String recoveredValue39 = com.spire.presentation.packages.sprndo.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
         java.lang.Integer recoveredValue40 = java.lang.Integer.valueOf((int)(8207));
         java.lang.Object recoveredValue41 = ((java.util.Hashtable)(recoveredValue22)).put((java.lang.Object)(recoveredValue39), (java.lang.Object)(recoveredValue40));
         
         break joinrecoveredValue37;
      } else {
         boolean recoveredValue43 = this.spr_u25A4__u00AC__uFEFF__u2014_();
         if ((recoveredValue43 ? 1 : 0) == 0) {
            
            break joinrecoveredValue37;
         } else {
            java.lang.String recoveredValue45 = "Q\u000fY\u0003M N\u0014L\u0007U";
            java.lang.String recoveredValue46 = com.spire.presentation.packages.sprndo.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
            java.lang.Integer recoveredValue47 = java.lang.Integer.valueOf((int)(8207));
            java.lang.Object recoveredValue48 = ((java.util.Hashtable)(recoveredValue22)).put((java.lang.Object)(recoveredValue46), (java.lang.Object)(recoveredValue47));
            
            break joinrecoveredValue37;
         }
      }
      }
      java.lang.String[] recoveredValue50 = ((java.awt.image.BufferedImage)(arg0)).getPropertyNames();
      if (recoveredValue50 == null) {
         boolean recoveredValue51 = ((java.util.Hashtable)(recoveredValue22)).isEmpty();
         if (!((recoveredValue51 ? 1 : 0) == 0)) {
            return (java.awt.image.BufferedImage)(arg0);
         }
         java.awt.image.BufferedImage recoveredValue56 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue22));
         return (java.awt.image.BufferedImage)(recoveredValue56);
      } else {
         java.lang.String[] recoveredValue57 = ((java.awt.image.BufferedImage)(arg0)).getPropertyNames();
         java.lang.String[] recoveredValue58 = recoveredValue57;
         int recoveredValue59 = recoveredValue57.length;
         int recoveredValue60 = recoveredValue59;
         int recoveredValue61 = 0;
         int recoveredValue62 = (int)(recoveredValue61);
         int recoveredValue63 = (int)(0);
         looprecoveredValue64: while (true) {
            if (recoveredValue63 >= recoveredValue60) {
               boolean recoveredValue65 = ((java.util.Hashtable)(recoveredValue22)).isEmpty();
               if (!((recoveredValue65 ? 1 : 0) == 0)) {
                  return (java.awt.image.BufferedImage)(arg0);
               }
               java.awt.image.BufferedImage recoveredValue70 = new java.awt.image.BufferedImage((java.awt.image.ColorModel)((((java.awt.image.BufferedImage)(arg0)).getColorModel())), (java.awt.image.WritableRaster)((((java.awt.image.BufferedImage)(arg0)).getRaster())), (boolean)((((java.awt.image.BufferedImage)(arg0)).isAlphaPremultiplied())), (java.util.Hashtable)(recoveredValue22));
               return (java.awt.image.BufferedImage)(recoveredValue70);
            } else {
               java.lang.String recoveredValue71 = recoveredValue58[recoveredValue62];
               java.lang.String recoveredValue72 = recoveredValue71;
               int recoveredValue73 = recoveredValue62 + (1);
               java.lang.Object recoveredValue74 = ((java.awt.image.BufferedImage)(arg0)).getProperty((java.lang.String)(recoveredValue72));
               java.lang.Object recoveredValue75 = ((java.util.Hashtable)(recoveredValue22)).put((java.lang.Object)(recoveredValue72), (java.lang.Object)(recoveredValue74));
               int recoveredValue76 = (int)(recoveredValue73);
               int recoveredValue77 = (int)(recoveredValue73);
               recoveredValue62 = recoveredValue76;
               recoveredValue63 = recoveredValue77;
               continue looprecoveredValue64;
            }
         }
      }
   }

   private float spr_uFE34__u00AC__uFEFF__u2014_(com.spire.presentation.packages.sprpzea arg0) {
      com.spire.presentation.packages.sprbkfa recoveredValue0 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2018__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprbkfa recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprtcfa recoveredValue2 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
         com.spire.presentation.packages.sprtcfa recoveredValue3 = recoveredValue2;
         if (recoveredValue2 == null) {
            return (float)(0.0F);
         } else {
            short recoveredValue4 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue3)).spr_u2030__u2026__uFEFF__u2014_();
            float recoveredValue5 = (float)(recoveredValue4);
            float recoveredValue6 = recoveredValue5;
            byte recoveredValue7 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue3)).spr_u2242__u2026__uFEFF__u2014_();
            if (!(recoveredValue7 != 1)) {
               return (float)(recoveredValue6);
            }
            byte recoveredValue8 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue3)).spr_u2242__u2026__uFEFF__u2014_();
            if (!(recoveredValue8 != 2)) {
               float recoveredValue9 = (recoveredValue6 * 2.450000047683716F);
               return (float)(recoveredValue9);
            }
            return (float)(0.0F);
         }
      } else {
         com.spire.presentation.packages.sprovea recoveredValue10 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue1)).spr_u2523__u2018__uFEFF__u2014_();
         if (recoveredValue10 == null) {
            com.spire.presentation.packages.sprtcfa recoveredValue11 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
            com.spire.presentation.packages.sprtcfa recoveredValue12 = recoveredValue11;
            if (recoveredValue11 == null) {
               return (float)(0.0F);
            } else {
               short recoveredValue13 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue12)).spr_u2030__u2026__uFEFF__u2014_();
               float recoveredValue14 = (float)(recoveredValue13);
               float recoveredValue15 = recoveredValue14;
               byte recoveredValue16 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue12)).spr_u2242__u2026__uFEFF__u2014_();
               if (!(recoveredValue16 != 1)) {
                  return (float)(recoveredValue15);
               }
               byte recoveredValue17 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue12)).spr_u2242__u2026__uFEFF__u2014_();
               if (!(recoveredValue17 != 2)) {
                  float recoveredValue18 = (recoveredValue15 * 2.450000047683716F);
                  return (float)(recoveredValue18);
               }
               return (float)(0.0F);
            }
         } else {
            com.spire.presentation.packages.sprbkfa recoveredValue19 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2018__u00AE__uFEFF__u2014_();
            com.spire.presentation.packages.sprovea recoveredValue20 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue19)).spr_u2155__u2018__uFEFF__u2014_();
            if (recoveredValue20 == null) {
               com.spire.presentation.packages.sprtcfa recoveredValue21 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.sprtcfa recoveredValue22 = recoveredValue21;
               if (recoveredValue21 == null) {
                  return (float)(0.0F);
               } else {
                  short recoveredValue23 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue22)).spr_u2030__u2026__uFEFF__u2014_();
                  float recoveredValue24 = (float)(recoveredValue23);
                  float recoveredValue25 = recoveredValue24;
                  byte recoveredValue26 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue22)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue26 != 1)) {
                     return (float)(recoveredValue25);
                  }
                  byte recoveredValue27 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue22)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue27 != 2)) {
                     float recoveredValue28 = (recoveredValue25 * 2.450000047683716F);
                     return (float)(recoveredValue28);
                  }
                  return (float)(0.0F);
               }
            } else {
               com.spire.presentation.packages.sprbkfa recoveredValue29 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2018__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.sprovea recoveredValue30 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue29)).spr_u2155__u2018__uFEFF__u2014_();
               float recoveredValue31 = ((com.spire.presentation.packages.sprovea)(recoveredValue30)).spr_u2540_();
               float recoveredValue32 = recoveredValue31;
               int recoveredValue33 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue1)).spr_u2542__u00AE__uFEFF__u2014_();
               if (!(recoveredValue33 != 2)) {
                  return (float)(recoveredValue32);
               }
               int recoveredValue34 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue1)).spr_u2542__u00AE__uFEFF__u2014_();
               if (!(recoveredValue34 != 3)) {
                  float recoveredValue35 = (recoveredValue32 * 2.450000047683716F);
                  return (float)(recoveredValue35);
               }
               com.spire.presentation.packages.sprtcfa recoveredValue36 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.sprtcfa recoveredValue37 = recoveredValue36;
               if (recoveredValue36 == null) {
                  return (float)(0.0F);
               } else {
                  short recoveredValue38 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue37)).spr_u2030__u2026__uFEFF__u2014_();
                  float recoveredValue39 = (float)(recoveredValue38);
                  float recoveredValue40 = recoveredValue39;
                  byte recoveredValue41 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue37)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue41 != 1)) {
                     return (float)(recoveredValue40);
                  }
                  byte recoveredValue42 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue37)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue42 != 2)) {
                     float recoveredValue43 = (recoveredValue40 * 2.450000047683716F);
                     return (float)(recoveredValue43);
                  }
                  return (float)(0.0F);
               }
            }
         }
      }
   }

   private float spr_u244A__u00AC__uFEFF__u2014_(com.spire.presentation.packages.sprpzea arg0) {
      com.spire.presentation.packages.sprbkfa recoveredValue0 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2018__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprbkfa recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprtcfa recoveredValue2 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
         com.spire.presentation.packages.sprtcfa recoveredValue3 = recoveredValue2;
         if (recoveredValue2 == null) {
            return (float)(0.0F);
         } else {
            short recoveredValue4 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue3)).spr_u2595__u00B6__uFEFF__u2014_();
            float recoveredValue5 = (float)(recoveredValue4);
            float recoveredValue6 = recoveredValue5;
            byte recoveredValue7 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue3)).spr_u2242__u2026__uFEFF__u2014_();
            if (!(recoveredValue7 != 1)) {
               return (float)(recoveredValue6);
            }
            byte recoveredValue8 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue3)).spr_u2242__u2026__uFEFF__u2014_();
            if (!(recoveredValue8 != 2)) {
               float recoveredValue9 = (recoveredValue6 * 2.450000047683716F);
               return (float)(recoveredValue9);
            }
            return (float)(0.0F);
         }
      } else {
         com.spire.presentation.packages.sprovea recoveredValue10 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue1)).spr_u2523__u2018__uFEFF__u2014_();
         if (recoveredValue10 == null) {
            com.spire.presentation.packages.sprtcfa recoveredValue11 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
            com.spire.presentation.packages.sprtcfa recoveredValue12 = recoveredValue11;
            if (recoveredValue11 == null) {
               return (float)(0.0F);
            } else {
               short recoveredValue13 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue12)).spr_u2595__u00B6__uFEFF__u2014_();
               float recoveredValue14 = (float)(recoveredValue13);
               float recoveredValue15 = recoveredValue14;
               byte recoveredValue16 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue12)).spr_u2242__u2026__uFEFF__u2014_();
               if (!(recoveredValue16 != 1)) {
                  return (float)(recoveredValue15);
               }
               byte recoveredValue17 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue12)).spr_u2242__u2026__uFEFF__u2014_();
               if (!(recoveredValue17 != 2)) {
                  float recoveredValue18 = (recoveredValue15 * 2.450000047683716F);
                  return (float)(recoveredValue18);
               }
               return (float)(0.0F);
            }
         } else {
            com.spire.presentation.packages.sprbkfa recoveredValue19 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2018__u00AE__uFEFF__u2014_();
            com.spire.presentation.packages.sprovea recoveredValue20 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue19)).spr_u2155__u2018__uFEFF__u2014_();
            if (recoveredValue20 == null) {
               com.spire.presentation.packages.sprtcfa recoveredValue21 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.sprtcfa recoveredValue22 = recoveredValue21;
               if (recoveredValue21 == null) {
                  return (float)(0.0F);
               } else {
                  short recoveredValue23 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue22)).spr_u2595__u00B6__uFEFF__u2014_();
                  float recoveredValue24 = (float)(recoveredValue23);
                  float recoveredValue25 = recoveredValue24;
                  byte recoveredValue26 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue22)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue26 != 1)) {
                     return (float)(recoveredValue25);
                  }
                  byte recoveredValue27 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue22)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue27 != 2)) {
                     float recoveredValue28 = (recoveredValue25 * 2.450000047683716F);
                     return (float)(recoveredValue28);
                  }
                  return (float)(0.0F);
               }
            } else {
               com.spire.presentation.packages.sprbkfa recoveredValue29 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2018__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.sprovea recoveredValue30 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue29)).spr_u2523__u2018__uFEFF__u2014_();
               float recoveredValue31 = ((com.spire.presentation.packages.sprovea)(recoveredValue30)).spr_u2540_();
               float recoveredValue32 = recoveredValue31;
               int recoveredValue33 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue1)).spr_u2542__u00AE__uFEFF__u2014_();
               if (!(recoveredValue33 != 2)) {
                  return (float)(recoveredValue32);
               }
               int recoveredValue34 = ((com.spire.presentation.packages.sprbkfa)(recoveredValue1)).spr_u2542__u00AE__uFEFF__u2014_();
               if (!(recoveredValue34 != 3)) {
                  float recoveredValue35 = (recoveredValue32 * 2.450000047683716F);
                  return (float)(recoveredValue35);
               }
               com.spire.presentation.packages.sprtcfa recoveredValue36 = ((com.spire.presentation.packages.sprpzea)(arg0)).spr_u2589__u00AE__uFEFF__u2014_();
               com.spire.presentation.packages.sprtcfa recoveredValue37 = recoveredValue36;
               if (recoveredValue36 == null) {
                  return (float)(0.0F);
               } else {
                  short recoveredValue38 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue37)).spr_u2595__u00B6__uFEFF__u2014_();
                  float recoveredValue39 = (float)(recoveredValue38);
                  float recoveredValue40 = recoveredValue39;
                  byte recoveredValue41 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue37)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue41 != 1)) {
                     return (float)(recoveredValue40);
                  }
                  byte recoveredValue42 = ((com.spire.presentation.packages.sprtcfa)(recoveredValue37)).spr_u2242__u2026__uFEFF__u2014_();
                  if (!(recoveredValue42 != 2)) {
                     float recoveredValue43 = (recoveredValue40 * 2.450000047683716F);
                     return (float)(recoveredValue43);
                  }
                  return (float)(0.0F);
               }
            }
         }
      }
   }
}
