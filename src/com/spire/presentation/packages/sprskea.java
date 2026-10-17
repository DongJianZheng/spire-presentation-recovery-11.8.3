package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdhea;
import com.spire.presentation.packages.sprykaa;
import java.io.EOFException;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;

public final class sprskea {
   private int spr_u2026_ = 64;
   private final ImageInputStream spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_ = -1L;

   public long spr_u232D__u2504_/* $VF was: spr⌭┄ */(int i) throws IOException {
      if (i > 56) {
         throw new IllegalArgumentException(sprykaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u000b\u007f\u001crYf\u001cs\u0012\u007f\u0017qYy\u000fs\u000b6L "));
      } else {
         return this.spr_u2013__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr–﻿—﻿— */(i, true);
      }
   }

   public long spr_u21AE__u2504_/* $VF was: spr↮┄ */(int i) throws IOException {
      return this.spr_u2013__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr–﻿—﻿— */(i, false);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = 4 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public int spr_u2018__u2517_/* $VF was: spr‘┗ */() throws IOException {
      return (int)this.spr_u21AE__u2504_/* $VF was: spr↮┄ */(1);
   }

   public sprskea(ImageInputStream imageinputstream) {
      this.spr_u203C_ = sprdhea.spr_u06E9__u2120_/* $VF was: spr۩℠ */(imageinputstream);
   }

   private long spr_u2013__uFEFF__u2014__uFEFF__u2014_(int arg0, boolean arg1) throws java.io.IOException {
      if (arg0 > 56) {
         long recoveredValue0 = ((com.spire.presentation.packages.sprskea)(this)).spr_u21AE__u2504_((int)(56));
         long recoveredValue1 = recoveredValue0;
         int recoveredValue2 = (arg0 - 56);
         long recoveredValue3 = ((com.spire.presentation.packages.sprskea)(this)).spr_u21AE__u2504_((int)(recoveredValue2));
         long recoveredValue4 = (recoveredValue3 << 56);
         long recoveredValue5 = (recoveredValue4 | recoveredValue1);
         return (long)(recoveredValue5);
      } else {
         long recoveredValue6 = this.spr_u2031_;
         javax.imageio.stream.ImageInputStream recoveredValue7 = this.spr_u203C_;
         long recoveredValue8 = ((javax.imageio.stream.ImageInputStream)(recoveredValue7)).getStreamPosition();
         int recoveredValue9 = (recoveredValue6 > recoveredValue8 ? 1 : recoveredValue6 == recoveredValue8 ? 0 : -1);
         if (recoveredValue9 == 0) {
            long recoveredValue10 = this.spr_u201D_;
            int recoveredValue11 = this.spr_u2026_;
            long recoveredValue12 = (recoveredValue10 >>> recoveredValue11);
            long recoveredValue13 = (1L << arg0);
            long recoveredValue14 = (recoveredValue13 - 1L);
            long recoveredValue15 = (recoveredValue12 & recoveredValue14);
            long recoveredValue16 = recoveredValue15;
            if ((arg1 ? 1 : 0) != 0) {
               return (long)(recoveredValue16);
            } else {
               int recoveredValue17 = this.spr_u2026_;
               int recoveredValue18 = (recoveredValue17 + arg0);
               this.spr_u2026_ = recoveredValue18;
               int recoveredValue19 = this.spr_u2026_;
               if (recoveredValue19 < 8) {
                  return (long)(recoveredValue16);
               } else {
                  this.spr_u215A__u2120_();
                  return (long)(recoveredValue16);
               }
            }
         } else {
            this.spr_u2543__u215C_();
            long recoveredValue20 = this.spr_u201D_;
            int recoveredValue21 = this.spr_u2026_;
            long recoveredValue22 = (recoveredValue20 >>> recoveredValue21);
            long recoveredValue23 = (1L << arg0);
            long recoveredValue24 = (recoveredValue23 - 1L);
            long recoveredValue25 = (recoveredValue22 & recoveredValue24);
            long recoveredValue26 = recoveredValue25;
            if ((arg1 ? 1 : 0) != 0) {
               return (long)(recoveredValue26);
            } else {
               int recoveredValue27 = this.spr_u2026_;
               int recoveredValue28 = (recoveredValue27 + arg0);
               this.spr_u2026_ = recoveredValue28;
               int recoveredValue29 = this.spr_u2026_;
               if (recoveredValue29 < 8) {
                  return (long)(recoveredValue26);
               } else {
                  this.spr_u215A__u2120_();
                  return (long)(recoveredValue26);
               }
            }
         }
      }
   }

   private void spr_u2543__u215C_() throws java.io.IOException {
      javax.imageio.stream.ImageInputStream recoveredValue0 = ((com.spire.presentation.packages.sprskea)(this)).spr_u203C_;
      long recoveredValue1 = ((javax.imageio.stream.ImageInputStream)(recoveredValue0)).getStreamPosition();
      long recoveredValue2 = recoveredValue1;
      try {
         javax.imageio.stream.ImageInputStream recoveredValue3 = ((com.spire.presentation.packages.sprskea)(this)).spr_u203C_;
         long recoveredValue4 = ((javax.imageio.stream.ImageInputStream)(recoveredValue3)).readLong();
         ((com.spire.presentation.packages.sprskea)(this)).spr_u201D_ = recoveredValue4;
         ((com.spire.presentation.packages.sprskea)(this)).spr_u2026_ = 0;
         ((com.spire.presentation.packages.sprskea)(this)).spr_u2031_ = recoveredValue2;
         javax.imageio.stream.ImageInputStream recoveredValue5 = ((com.spire.presentation.packages.sprskea)(this)).spr_u203C_;
         ((javax.imageio.stream.ImageInputStream)(recoveredValue5)).seek((long)(recoveredValue2));
         return;
      } catch (java.io.EOFException recoveredValue6) {
         long recoveredValue7 = (recoveredValue2 - 8L);
         ((com.spire.presentation.packages.sprskea)(this)).spr_u2031_ = recoveredValue7;
         ((com.spire.presentation.packages.sprskea)(this)).spr_u2026_ = 64;
         this.spr_u215A__u2120_();
         return;
      }
   }

   private void spr_u215A__u2120_() throws java.io.IOException {
      javax.imageio.stream.ImageInputStream recoveredValue0 = ((com.spire.presentation.packages.sprskea)(this)).spr_u203C_;
      long recoveredValue1 = ((javax.imageio.stream.ImageInputStream)(recoveredValue0)).readLong();
      com.spire.presentation.packages.sprskea recoveredValue2 = (com.spire.presentation.packages.sprskea)(this);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprskea)(recoveredValue2)).spr_u2026_;
         if (recoveredValue4 < 8) {
            javax.imageio.stream.ImageInputStream recoveredValue5 = ((com.spire.presentation.packages.sprskea)(this)).spr_u203C_;
            long recoveredValue6 = ((com.spire.presentation.packages.sprskea)(this)).spr_u2031_;
            ((javax.imageio.stream.ImageInputStream)(recoveredValue5)).seek((long)(recoveredValue6));
            return;
         } else {
            int recoveredValue22;
            tryExitrecoveredValue7: {
      try {
               javax.imageio.stream.ImageInputStream recoveredValue8 = ((com.spire.presentation.packages.sprskea)(this)).spr_u203C_;
               byte recoveredValue9 = ((javax.imageio.stream.ImageInputStream)(recoveredValue8)).readByte();
               byte recoveredValue10 = recoveredValue9;
               long recoveredValue11 = (long)(recoveredValue9);
               long recoveredValue12 = (recoveredValue11 << 56);
               long recoveredValue13 = ((com.spire.presentation.packages.sprskea)(this)).spr_u201D_;
               long recoveredValue14 = (recoveredValue13 >>> 8);
               long recoveredValue15 = (recoveredValue12 | recoveredValue14);
               ((com.spire.presentation.packages.sprskea)(this)).spr_u201D_ = recoveredValue15;
               long recoveredValue16 = ((com.spire.presentation.packages.sprskea)(this)).spr_u2031_;
               long recoveredValue17 = (recoveredValue16 + 1L);
               ((com.spire.presentation.packages.sprskea)(this)).spr_u2031_ = recoveredValue17;
               recoveredValue22 = (int)(recoveredValue10);
               break tryExitrecoveredValue7;
            } catch (java.io.EOFException recoveredValue19) {
               javax.imageio.stream.ImageInputStream recoveredValue20 = ((com.spire.presentation.packages.sprskea)(this)).spr_u203C_;
               long recoveredValue21 = ((com.spire.presentation.packages.sprskea)(this)).spr_u2031_;
               ((javax.imageio.stream.ImageInputStream)(recoveredValue20)).seek((long)(recoveredValue21));
               return;
            }
            }
            int recoveredValue23 = ((com.spire.presentation.packages.sprskea)(this)).spr_u2026_;
            int recoveredValue24 = (recoveredValue23 - 8);
            ((com.spire.presentation.packages.sprskea)(this)).spr_u2026_ = recoveredValue24;
            com.spire.presentation.packages.sprskea recoveredValue25 = (com.spire.presentation.packages.sprskea)(this);
            recoveredValue2 = recoveredValue25;
            continue looprecoveredValue3;
         }
      }
   }
}
