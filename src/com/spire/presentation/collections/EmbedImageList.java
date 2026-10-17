package com.spire.presentation.collections;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.packages.sprclja;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprznja;

import java.io.ByteArrayInputStream;

import com.spire.presentation.drawing.IImageData;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprbhja;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.spripaa;
import com.spire.presentation.packages.sprjvaa;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprpeka;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprsto;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprufba;
import com.spire.presentation.packages.sprvgka;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvmz;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.spryfz;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.InputStream;
import java.util.Iterator;

public class EmbedImageList implements sproq {
   public sprwvn spr_u2046_ = new sprwvn();
   public sprrbca spr_u2122_;
   public static final String spr_u2021_ = "image/tiff";
   private sprrar spr_u2022_;
   private sprrar spr_u00AE_;
   private static spralq spr_u00A9_ = new spralq();
   public static final String spr_u2019_ = "image/x-emf";
   public static final String spr_u00B6_ = "image/bmp";
   public static final String spr_u201C_ = "image/svg+xml";
   public static final String spr_u2018_ = "image/jpeg";
   private sprmy spr_u2020_ = new spragp(sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */());
   public static final String spr_u2026_ = "image/pict";
   public static final String spr_u203C_ = "image/png";
   public static final String spr_u201D_ = "image/gif";
   public static final String spr_u2031_ = "image/x-wmf";

   public sprrar spr_u2524__u3020_/* $VF was: spr┤〠 */() {
      if (this.spr_u00AE_ == null) {
         try {
            spreen spreen = com.spire.presentation.packages.spreen.spr_u2591__u2501_/* $VF was: spr░━ */(
               EmbedImageList.class.getResourceAsStream(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ia)oiq6k4gir4g5g(v'v/m(-v2w"))
            );
            this.spr_u00AE_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2580__u3004_/* $VF was: spr▀〄 */(spreen), sprrar.class);
         } catch (Exception exception) {
            exception.printStackTrace();
            return this.spr_u00AE_;
         }

         return this.spr_u00AE_;
      } else {
         return this.spr_u00AE_;
      }
   }

   public IImageData append(BufferedImage bufferedimage) {
      return this.spr_u258B__u3004_/* $VF was: spr▋〄 */(sprvkja.spr_u257C__u233E__uFEFF__u2014_/* $VF was: spr╼⌾﻿— */(bufferedimage));
   }

   public IImageData spr_u2247__u3027_/* $VF was: spr≇〧 */(spripaa spripaa) throws Exception {
      return this.spr_u233E__u3004_/* $VF was: spr⌾〄 */(spripaa.spr_u2013__u2508_/* $VF was: spr–┈ */(), null, this.spr_u2122_.spr_u2595__uFEFF__u2014_);
   }

   public void spr_u2102__u3020_/* $VF was: sprℂ〠 */(sprvmz sprvmz) throws Exception {
      sprgmja sprgmja = null;
      this.spr_u233E__u3004_/* $VF was: spr⌾〄 */(sprvmz.spr_u2157__u2593_/* $VF was: spr⅗▓ */(), sprgmja, this.spr_u2122_.spr_u2595__uFEFF__u2014_);
   }

   public IImageData spr_u2580__u3004_/* $VF was: spr▀〄 */(spreen spreen) throws Exception {
      sprpdja sprpdja = new sprpdja();
      byte[] abyte1 = new byte[4096];
      boolean flag = true;
      byte[] abyte = abyte1;
      spreen spreenx = spreen;

      int a;
      while ((a = spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0) {
         spreenx = spreen;
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, a);
      }

      abyte = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      sprpdja.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      sprgmja sprgmja = com.spire.presentation.packages.sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(sprpdja);
      return this.spr_u233E__u3004_/* $VF was: spr⌾〄 */(abyte, sprgmja, this.spr_u2122_.spr_u2595__uFEFF__u2014_);
   }

   public String spr_u21C7__u3027_/* $VF was: spr⇇〧 */(byte[] abyte) {
      switch (sprsto.spr_u253A__u251B_/* $VF was: spr┺┛ */(abyte)) {
         case 2:

            String s8 = "image/x-emf";
            return "image/x-emf";
         case 3:
            String s7 = "image/x-wmf";
            return "image/x-wmf";
         case 4:
            String s6 = "image/pict";
            return "image/pict";
         case 5:
            String s5 = "image/jpeg";
            return "image/jpeg";
         case 6:
            String s4 = "image/png";
            return "image/png";
         case 7:
            String s3 = "image/bmp";
            return "image/bmp";
         case 8:
            String s2 = "image/tiff";
            return "image/tiff";
         case 9:
            String s1 = "image/gif";
            return "image/gif";
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         default:
            return sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("DlLfH.XoFoBvC");
         case 36:
            String a = "image/svg+xml";
            return "image/svg+xml";
      }
   }

   public IImageData spr_u2154__u3020_/* $VF was: spr⅔〠 */(byte[] abyte, sprqkz sprqkz) {
      try {
         String s = this.spr_u21C7__u3027_/* $VF was: spr⇇〧 */(abyte);
         sprrar a;
         if ((a = this.spr_u244A__u3027_/* $VF was: spr⑊〧 */(abyte, sprjvaa.spr_u25CF__u2528_/* $VF was: spr●┨ */(abyte))) != null) {
            return a;
         }

         spryfz ax = new spryfz(
            new StringBuilder().insert(0, sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("((g1K+c!g\u0019")).append(this.spr_u2122_.spr_u2544__u2591_/* $VF was: spr╄░ */()).toString(), abyte
         );
         ax.spr_u201C_ = s;
         sprqkz.spr_u2586__u2591_/* $VF was: spr▆░ */(ax);
         a = new sprrar(ax, this.spr_u2122_.spr_u2595__uFEFF__u2014_);
         this.spr_uFEFF__u2014__u3020_/* $VF was: spr﻿—〠 */(a);
         return a;
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public IImageData spr_u2512__u3027_/* $VF was: spr┒〧 */(spripaa spripaa, boolean i) throws Exception {
      return this.spr_u250F__u3020_/* $VF was: spr┏〠 */(spripaa.spr_u2013__u2508_/* $VF was: spr–┈ */(), null, this.spr_u2122_.spr_u2595__uFEFF__u2014_, (boolean)i);
   }

   public sprrar append(IImageData iimagedata) throws Exception {
      return this.spr_u2157__u2109_/* $VF was: spr⅗℉ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class).spr_u25D1__u2539_/* $VF was: spr◑┹ */()) == iimagedata
         ? (sprrar)iimagedata
         : this.spr_u233E__u3004_/* $VF was: spr⌾〄 */(
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class).spr_u2541__u2539_/* $VF was: spr╁┹ */(),
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iimagedata, sprrar.class).spr_u2578__u00AE_/* $VF was: spr╸® */(),
            this.spr_u2122_.spr_u2595__uFEFF__u2014_
         );
   }

   public sprrar spr_u244A__u3027_/* $VF was: spr⑊〧 */(byte[] abyte, long i) {
      Iterator iterator = this.spr_u2046_.iterator();

      label34:
      while (true) {
         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            sprrar a;
            if ((a = (sprrar)iterator.next()).spr_u2536__u2539_/* $VF was: spr┶┹ */() != i) {
               continue label34;
            }

            byte[] ax = a.spr_u2541__u2539_/* $VF was: spr╁┹ */();
            if (a.spr_u2541__u2539_/* $VF was: spr╁┹ */().length == abyte.length) {
               int axx;
               for (int k = axx = 0; k < abyte.length; k = ++axx) {
                  if (abyte[axx] != ax[axx]) {
                  }
               }

               return a;
            }
         }

         return null;
      }
   }

   public static String spr_u21A0__u3020_/* $VF was: spr↠〠 */(String s) {
      String a;
      return (a = (String)spr_u00A9_.get(s)) == null ? "image" : a;
   }

   public EmbedImageList(sprrbca sprrbca) {
      this.spr_u2122_ = sprrbca;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2046_.iterator();
   }

   public sprrar spr_u2157__u3004_/* $VF was: spr⅗〄 */() {
      if (this.spr_u2022_ == null) {
         try {
            spreen spreen = com.spire.presentation.packages.spreen.spr_u2591__u2501_/* $VF was: spr░━ */(
               EmbedImageList.class.getResourceAsStream(sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002bBl\u0002r]h_d\u0002q_d^dCuLuDnC.\u001d1\u001e"))
            );
            this.spr_u2022_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2580__u3004_/* $VF was: spr▀〄 */(spreen), sprrar.class);
         } catch (Exception exception) {
            exception.printStackTrace();
            return this.spr_u2022_;
         }

         return this.spr_u2022_;
      } else {
         return this.spr_u2022_;
      }
   }

   public sprrar spr_u2157__u2109_/* $VF was: spr⅗℉ */(String s) {
      return (sprrar)this.spr_u2020_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }

   public IImageData append(InputStream inputstream) {
      return this.spr_u222E__u3004_/* $VF was: spr∮〄 */(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), this.spr_u2122_.spr_u2595__uFEFF__u2014_);
   }

   public int getCount() {
      return this.spr_u2046_.size();
   }

   public IImageData spr_u222E__u3004_/* $VF was: spr∮〄 */(spreen spreen, sprqkz sprqkz) {
      byte[] abyte1 = new byte[(int)spreen.spr_u2031__u2013_/* $VF was: spr‱– */()];
      boolean flag = true;
      byte[] a = abyte1;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(a, 0, a.length);
      return this.spr_u2154__u3020_/* $VF was: spr⅔〠 */(a, sprqkz);
   }

   public int spr_uFEFF__u2014__u3020_/* $VF was: spr﻿—〠 */(sprrar sprrar) {
      if (this.spr_u2020_.spr_u2444__u00A9_/* $VF was: spr⑄© */(sprrar.spr_u25D1__u2539_/* $VF was: spr◑┹ */())) {
         return -1;
      }

      this.spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprrar.spr_u25D1__u2539_/* $VF was: spr◑┹ */(), sprrar);
      sprrar.spr_u2031_ = this.spr_u2122_;
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2046_, sprrar);
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u2020_.spr_u2444__u00A9_/* $VF was: spr⑄© */(s);
   }

   public IImageData spr_u258B__u3004_/* $VF was: spr▋〄 */(sprgmja sprgmja) {
      try {
         return this.spr_u233E__u3004_/* $VF was: spr⌾〄 */(null, sprgmja, this.spr_u2122_.spr_u2595__uFEFF__u2014_);
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public IImageData get(int i) {
      return (sprrar)this.spr_u2046_.get(i);
   }

   static {
      spr_u00A9_.put("image/gif", sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("!k "));
      spr_u00A9_.put("image/jpeg", sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("k]dJ"));
      spr_u00A9_.put("image/x-wmf", sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("1o "));
      spr_u00A9_.put("image/x-emf", sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HlK"));
      spr_u00A9_.put("image/png", "png");
      spr_u00A9_.put("image/tiff", sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("v/d "));
      spr_u00A9_.put("image/bmp", sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ol]"));
      spr_u00A9_.put("image/pict", sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("r/a2"));
      spr_u00A9_.put("image/svg+xml", "svg");
   }

   public sprrar spr_u2530__u2542_/* $VF was: spr┰╂ */(String s) throws Exception {
      return !this.spr_u2020_.spr_u2444__u00A9_/* $VF was: spr⑄© */(s)
         ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
            this.get(sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2046_, new sprrar(this.spr_u2122_.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(s), this.spr_u2122_.spr_u2595__uFEFF__u2014_))),
            sprrar.class
         )
         : this.spr_u2157__u2109_/* $VF was: spr⅗℉ */(s);
   }

   public IImageData spr_u2019__u3020_/* $VF was: spr’〠 */(String s, sprqkz sprqkz) {
      byte[] abyte = sprbhja.spr_u2326__u2326__uFEFF__u2014_/* $VF was: spr⌦⌦﻿— */(s);
      return this.spr_u2154__u3020_/* $VF was: spr⅔〠 */(abyte, sprqkz);
   }

   private sprrar spr_u233E__u3004_(byte[] data, sprgmja image, sprqkz _package) throws Exception {
      return this.spr_u250F__u3020_(data, image, _package, false);
   }

   private sprrar spr_u250F__u3020_(byte[] data, sprgmja image, sprqkz imagePackage, boolean binaryFile) throws Exception {
      String extension;
      byte[] extracted = this.spr_u2449__u3027_(data);
      byte[] originalData = data;
      if (extracted != null) {
         data = extracted;
      }
      if (data == null && image == null) {
         throw new DocumentEditException(sprpeka.spr_u2156__u201C_("H@`Jd\rbLo\roBu\rcH!CtAm\u0003"));
      }

      if (image == null && binaryFile) {
         try {
            image = sprvkja.spr_u257C__u233E__uFEFF__u2014_(ImageIO.read(new ByteArrayInputStream(data)));
         } catch (Exception exception) {
            image = sprgmja.spr_u21C7__u201C_(new sprpdja(data, false));
         }
      }
      if (image == null) {
         image = sprgmja.spr_u21C7__u201C_(new sprpdja(data, false));
      }

      sprclja colorProfile;
      try {
         colorProfile = image.spr_u2518__u2517_();
      } catch (Exception exception) {
         image = sprgmja.spr_u21C7__u201C_(new sprpdja(originalData, false));
         data = originalData;
         colorProfile = image.spr_u2518__u2517_();
      }

      boolean clearImage = false;
      if (data == null && image instanceof sprznja) {
         colorProfile = sprclja.spr_u2590__u2339__uFEFF__u2014_();
      }
      if (data == null) {
         if (image instanceof sprvkja
               && !colorProfile.spr_u2590__u2157_().equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_().spr_u2590__u2157_())) {
            if ((image.spr_u2582__u2517_() & 262144) != 262144
                  && (image.spr_u2582__u2517_() & 65536) != 65536
                  && image.spr_u222B__u00AC_() >= 16
                  && image.spr_u2525__uFEFF__u2014_() >= 16) {
               colorProfile = sprclja.spr_u06E9__u233A__uFEFF__u2014_();
            } else {
               colorProfile = sprclja.spr_u2590__u2339__uFEFF__u2014_();
            }
         }

         sprpdja output = new sprpdja();
         try {
            image.spr_u2154__u233A__uFEFF__u2014_(output, colorProfile);
            data = output.spr_u2584__u222B_();
         } finally {
            if (output != null) {
               output.spr_u222C__uFEFF__u2014_();
            }
         }
      }

      extension = this.spr_u21C7__u3027_(data);
      long crc32 = sprjvaa.spr_u25CF__u2528_(data);
      sprrar existing = this.spr_u244A__u3027_(data, crc32);
      if (existing != null) {
         return existing;
      }

      spryfz mediaPackage = new spryfz(
            new StringBuilder().insert(0, sprufba.spr_u2156__u201C_("((g1K+c!g\u0019"))
                  .append(this.spr_u2122_.spr_u2544__u2591_()).toString(), data);
      mediaPackage.spr_u201C_ = extension;
      imagePackage.spr_u2586__u2591_(mediaPackage);

      sprpeja size = new sprpeja(0, 0, 0, 0);
      if (image != null) {
         if (clearImage) {
            image = null;
         } else {
            size = new sprpeja(0, 0, image.spr_u222B__u00AC_(), image.spr_u2525__uFEFF__u2014_());
         }
      }
      sprrar embedded = new sprrar(mediaPackage, this.spr_u2122_.spr_u2595__uFEFF__u2014_, image, size);
      this.spr_uFEFF__u2014__u3020_(embedded);
      return embedded;
   }

   private byte[] spr_u2449__u3027_(byte[] data) {
      if (data == null || data.length < 1) {
         return null;
      }
      boolean markerSeen = false;
      int start = 0;
      int index = 0;
      while (index < data.length - 12) {
         if (!markerSeen && data[index] == 14 && data[index + 1] == 103 && data[index + 2] == 73 && data[index + 3] == 70) {
            markerSeen = true;
         }
         if (markerSeen && data[index] == 71 && data[index + 1] == 73 && data[index + 2] == 70 && data[index + 3] == 56) {
            start = index;
            break;
         }
         index++;
      }
      if (markerSeen && start > 0 && data.length > 12 + start
            && data[data.length - 12] == 0 && data[data.length - 11] == 0
            && data[data.length - 10] == 0 && data[data.length - 9] == 0
            && data[data.length - 8] == 73 && data[data.length - 7] == 69
            && data[data.length - 6] == 78 && data[data.length - 5] == 68) {
         byte[] extracted = new byte[data.length - 16 - start];
         System.arraycopy(data, start, extracted, 0, data.length - 16 - start);
         return extracted;
      }
      return null;
   }

}
