package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcrfa;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprefg;
import com.spire.presentation.packages.spresea;
import com.spire.presentation.packages.spripea;
import com.spire.presentation.packages.sprnpea;
import com.spire.presentation.packages.sprpdga;
import com.spire.presentation.packages.sprqlea;
import com.spire.presentation.packages.sprrlea;
import com.spire.presentation.packages.sprvlea;
import com.spire.presentation.packages.sprvqfa;
import com.spire.presentation.packages.sprwcs;
import com.spire.presentation.packages.sprxhea;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprkgea extends ImageReader {
   private int spr_u2018_;
   private boolean spr_u2020_;
   private Map<Integer, List<ImageTypeSpecifier>> spr_u2026_;
   private spripea spr_u203C_;
   private spreen spr_u201D_ = null;
   private boolean spr_u2031_ = false;

   @Override
   public int getNumImages(boolean i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u203C_.spr_u2588__u2593_/* $VF was: spr█▓ */().length;
   }

   public static sprkgea spr_u2538__u2120_/* $VF was: spr┸℠ */() {
      sprkgea sprkgea = new sprkgea(null);
      sprkgea.spr_u2020_ = true;
      return sprkgea;
   }

   @Override
   public void setInput(Object object) {
      sprkgea sprkgea;
      if (object instanceof spreen) {
         this.spr_u201D_ = (spreen)object;
         sprkgea = this;
      } else {
         label25: {
            label24:
            if (object instanceof ImageInputStream) {
               try {
                  this.spr_u201D_ = sprpdga.spr_u2578__u2020__uFEFF__u2014_/* $VF was: spr╸†﻿— */((ImageInputStream)object);
               } catch (IOException ioexception) {
                  this.spr_u201D_ = null;
                  break label24;
               }

               sprkgea = this;
               break label25;
            }

            sprkgea = this;
         }
      }

      if (sprkgea.spr_u201D_ == null) {
         throw new IllegalArgumentException(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("JC`Bq_fNw\rjCsXw\rwTsH\""));
      }
   }

   public sprkgea(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u203C_ = null;
      this.spr_u2018_ = 0;
      this.spr_u2020_ = false;
      this.spr_u2026_ = new HashMap<>();
   }

   @Override
   public int getHeight(int i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2583__u2120_/* $VF was: spr▃℠ */(i, false);
      return this.spr_u203C_.spr_u2588__u2593_/* $VF was: spr█▓ */()[i].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2583__u2120_/* $VF was: spr▃℠ */(i, false);
      return new sprqlea(this.spr_u203C_, i);
   }

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return null;
   }

   @Override
   public Iterator<ImageTypeSpecifier> getImageTypes(int i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2583__u2120_/* $VF was: spr▃℠ */(i, false);
      Integer integer = i;
      List list;
      if (this.spr_u2026_.containsKey(integer)) {
         list = this.spr_u2026_.get(integer);
      } else {
         ArrayList arraylist = new ArrayList(1);
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
         sprxhea sprxhea = this.spr_u203C_.spr_u2588__u2593_/* $VF was: spr█▓ */()[i].spr_u25CF__u00A7__uFEFF__u2014_/* $VF was: spr●§﻿— */();
         ImageTypeSpecifier imagetypespecifier = new sprvlea(sprxhea).spr_u2534__u2120_/* $VF was: spr┴℠ */();
         list = arraylist;
         arraylist.add(imagetypespecifier);
         this.spr_u2026_.put(integer, arraylist);
      }

      return list.iterator();
   }

   @Override
   public BufferedImage read(int i, ImageReadParam imagereadparam) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2583__u2120_/* $VF was: spr▃℠ */(i, true);
      if (i >= this.spr_u2018_) {
         return null;
      }

      spresea spresea = this.spr_u203C_.spr_u2588__u2593_/* $VF was: spr█▓ */()[i];
      int j = this.getWidth(i);
      int k = this.getHeight(i);
      BufferedImage bufferedimage = getDestination(imagereadparam, this.getImageTypes(i), j, k);
      if (this.spr_u2020_) {
         return this.spr_u257C__u2120_/* $VF was: spr╼℠ */(bufferedimage, spresea);
      }

      if (this.spr_u25A9__u2120_/* $VF was: spr▩℠ */(spresea)) {
         try {
            ((sprnpea)spresea.spr_u257C__u2122__uFEFF__u2014_/* $VF was: spr╼™﻿— */()).spr_u215B__u00A7__uFEFF__u2014_/* $VF was: spr⅛§﻿— */().spr_u258E__u00A9__uFEFF__u2014_/* $VF was: spr▎©﻿— */(-1);
            int[] aint = spresea.spr_u21A1__u2122__uFEFF__u2014_/* $VF was: spr↡™﻿— */(new sprcrfa(0, 0, j, k));
            byte[] abyte = ((DataBufferByte)bufferedimage.getRaster().getDataBuffer()).getData();
            int l = 0;
            int i1 = 0;

            int k1;
            for (int j1 = 0; j1 < k; j1++) {
               for (int i2 = k1 = 0; i2 < j; i2 = k1) {
                  int l1 = aint[l];
                  l++;
                  int i3 = i1;
                  int j3 = l1 >> 24;
                  i1++;
                  abyte[i3] = (byte)(j3 & 0xFF);
                  int l2 = i1;
                  i3 = l1 >> 16;
                  i1++;
                  abyte[l2] = (byte)(i3 & 0xFF);
                  int k2 = i1;
                  l2 = l1 >> 8;
                  i1++;
                  abyte[k2] = (byte)(l2 & 0xFF);
                  int j2 = i1;
                  k2 = l1 >> 0;
                  i1++;
                  byte b0 = (byte)(k2 & 0xFF);
                  k1++;
                  abyte[j2] = b0;
               }
            }

            return this.spr_u257C__u2120_/* $VF was: spr╼℠ */(bufferedimage, spresea);
         } finally {
            ((sprnpea)spresea.spr_u257C__u2122__uFEFF__u2014_/* $VF was: spr╼™﻿— */()).spr_u215B__u00A7__uFEFF__u2014_/* $VF was: spr⅛§﻿— */().spr_u258E__u00A9__uFEFF__u2014_/* $VF was: spr▎©﻿— */(5);
         }
      } else {
         sprvqfa.spr_u201D__u2021__uFEFF__u2014_/* $VF was: spr”‡﻿— */(spresea.spr_u21A1__u2122__uFEFF__u2014_/* $VF was: spr↡™﻿— */(new sprcrfa(0, 0, j, k)), bufferedimage);
         return this.spr_u257C__u2120_/* $VF was: spr╼℠ */(bufferedimage, spresea);
      }
   }

   @Override
   public int getWidth(int i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2583__u2120_/* $VF was: spr▃℠ */(i, false);
      return this.spr_u203C_.spr_u2588__u2593_/* $VF was: spr█▓ */()[i].spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   
       private /* synthetic */ void spr_u2523__u2013_() throws IOException {
           if (!this.spr_u2031_) {
               if (this.spr_u201D_ == null) {
                   throw new IllegalArgumentException(sprefg.spr_u2156__u201C_((String)"Dm]vY#BaGfNw\rtLp\rmBw\rpHw"));
               }
               sprkgea sprkgea2 = this;
               sprkgea2.spr_u203C_ = sprrlea.spr_u253A__u2503_((spreen)sprkgea2.spr_u201D_);
               if (sprkgea2.spr_u203C_ == null) {
                   throw new IOException(sprwcs.spr_u2156__u201C_((String)"&@\u0012L\u001fKSZ\u001c\u000e\u0001K\u0012JSZ\u001aH\u0015\u000e:C\u0012I\u0016"));
               }
               this.spr_u2018_ = this.spr_u203C_.spr_u2588__u2593_().length;
               this.spr_u2031_ = true;
           }
       }

   private void spr_u2583__u2120_(int arg0, boolean arg1) {
      if (arg0 < 0 || arg0 > this.spr_u2018_ - 1 && !arg1) {
         throw new IndexOutOfBoundsException(sprwcs.spr_u2156__u201C_("G\u001eO\u0014K:@\u0017K\u000b\u000eO\u000eC"));
      }
   }

   private BufferedImage spr_u257C__u2120_(BufferedImage arg0, spresea arg1) {
      float var3 = this.spr_u2580__u2120_(arg1.spr_u25CF__u00A7__uFEFF__u2014_());
      float var4 = this.spr_u2449__uFEFF__u2014__uFEFF__u2014_(arg1.spr_u25CF__u00A7__uFEFF__u2014_());
      if (var3 == 0.0F && var4 != 0.0F) {
         var3 = var4;
      }

      if (var4 == 0.0F && var3 != 0.0F) {
         var4 = var3;
      }

      Hashtable var5 = new Hashtable();
      if (var3 * var4 != 0.0F) {
         var5.put(sprwcs.spr_u2156__u201C_("J\u0003G+"), var3);
         var5.put(sprefg.spr_u2156__u201C_("IsDZ"), var4);
      }

      if (this.spr_u25A9__u2120_(arg1)) {
         var5.put(sprwcs.spr_u2156__u201C_("\u0003G\u000bK\u001fh\u001c\\\u001eO\u0007"), 8207);
      }

      if (arg0.getPropertyNames() != null) {
         String[] var6;
         int var7 = (var6 = arg0.getPropertyNames()).length;

         int var8;
         for(int var10000 = var8 = 0; var10000 < var7; var10000 = var8) {
            String var9 = var6[var8];
            ++var8;
            var5.put(var9, arg0.getProperty(var9));
         }
      }

      return var5.isEmpty() ? arg0 : new BufferedImage(arg0.getColorModel(), arg0.getRaster(), arg0.isAlphaPremultiplied(), var5);
   }

   private /* synthetic */ boolean spr_u25A9__u2120_(spresea arg0) {
        return sprpdga.spr_u233B__u2046__uFEFF__u2014_() && arg0.spr_u25CF__u00A7__uFEFF__u2014_().spr_u25A2__u00A9__uFEFF__u2014_() == 5;
    }

   private float spr_u2580__u2120_(com.spire.presentation.packages.sprxhea arg0) {
      com.spire.presentation.packages.sprovea recoveredValue0 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2594__u00A9__uFEFF__u2014_();
      if (recoveredValue0 == null) {
         return (float)(0.0F);
      } else {
         com.spire.presentation.packages.sprovea recoveredValue1 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2594__u00A9__uFEFF__u2014_();
         long recoveredValue2 = ((com.spire.presentation.packages.sprovea)(recoveredValue1)).spr_u2516__u2122__uFEFF__u2014_();
         int recoveredValue3 = (recoveredValue2 > 0L ? 1 : recoveredValue2 == 0L ? 0 : -1);
         if (recoveredValue3 == 0) {
            return (float)(0.0F);
         } else {
            com.spire.presentation.packages.sprovea recoveredValue4 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u2594__u00A9__uFEFF__u2014_();
            float recoveredValue5 = ((com.spire.presentation.packages.sprovea)(recoveredValue4)).spr_u2540_();
            return (float)(recoveredValue5);
         }
      }
   }

   private float spr_u2449__uFEFF__u2014__uFEFF__u2014_(com.spire.presentation.packages.sprxhea arg0) {
      com.spire.presentation.packages.sprovea recoveredValue0 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u232B__u00AE__uFEFF__u2014_();
      if (recoveredValue0 == null) {
         return (float)(0.0F);
      } else {
         com.spire.presentation.packages.sprovea recoveredValue1 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u232B__u00AE__uFEFF__u2014_();
         long recoveredValue2 = ((com.spire.presentation.packages.sprovea)(recoveredValue1)).spr_u2516__u2122__uFEFF__u2014_();
         int recoveredValue3 = (recoveredValue2 > 0L ? 1 : recoveredValue2 == 0L ? 0 : -1);
         if (recoveredValue3 == 0) {
            return (float)(0.0F);
         } else {
            com.spire.presentation.packages.sprovea recoveredValue4 = ((com.spire.presentation.packages.sprxhea)(arg0)).spr_u232B__u00AE__uFEFF__u2014_();
            float recoveredValue5 = ((com.spire.presentation.packages.sprovea)(recoveredValue4)).spr_u2540_();
            return (float)(recoveredValue5);
         }
      }
   }
}
