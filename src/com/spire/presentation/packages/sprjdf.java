package com.spire.presentation.packages;


import com.spire.presentation.packages.spradf;
import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprdhf;
import com.spire.presentation.packages.sprdua;
import com.spire.presentation.packages.sprfxe;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprjo;
import com.spire.presentation.packages.sprkze;
import com.spire.presentation.packages.sprnwe;
import com.spire.presentation.packages.sproef;
import com.spire.presentation.packages.sprozz;
import com.spire.presentation.packages.sprtek;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvef;
import com.spire.presentation.packages.sprwcf;
import com.spire.presentation.packages.sprwil;
import com.spire.presentation.packages.sprwxe;
import com.spire.presentation.packages.sprybl;
import java.security.SecureRandom;

public class sprjdf implements sprjo {
   public static final byte[] spr_u00A9_ = sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("%C4\u0011!\u0007!\u0017!\u0011)\n*\u0006 C4\u0016&\u000f-\u0000d\u0000+\r7\u0017%\r0")
      .getBytes();
   private int spr_u2019_;
   private int spr_u00B6_;
   private sprgf spr_u201C_;
   public static final String spr_u2018_ = "1.3.6.1.4.1.8301.3.1.3.4.2.3";
   private static final String spr_u2020_ = "SHA1PRNG";
   public sprkze spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private SecureRandom spr_u2031_;

   public int spr_u2553__u222D_/* $VF was: spr╓∭ */(sprkze sprkze) {
      if (sprkze instanceof sprvef) {
         return ((sprvef)sprkze).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else if (sprkze instanceof sprwxe) {
         return ((sprwxe)sprkze).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else {
         throw new IllegalArgumentException(sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016*\u00101\u00134\f6\u0017!\u0007d\u0017=\u0013!"));
      }
   }

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) {
      if (!this.spr_u201D_) {
         throw new IllegalStateException(
            sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\n#\u000b6\u0011s\n=\n'\n2\u000f:\u00106\u0007s\u0005<\u0011s\u00076\u0000!\u001a#\u0017:\f=")
         );
      }

      int i = this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      int j = this.spr_u00B6_ >> 3;
      int k = sproef.spr_u2327__u2020_/* $VF was: spr⌧† */(this.spr_u203C_, this.spr_u2019_).bitLength() - 1 >> 3;
      int l = j + k - i - spr_u00A9_.length;
      if (abyte.length > l) {
         l = abyte.length;
      }

      int i1;
      int j1 = (i1 = l + spr_u00A9_.length) + i - j - k;
      byte[] abyte10 = new byte[i1];
      byte b0 = 1;
      byte[] abyte1 = abyte10;
      System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      System.arraycopy(spr_u00A9_, 0, abyte1, l, spr_u00A9_.length);
      abyte10 = new byte[i];
      byte[] abyte2 = abyte10;
      this.spr_u2031_.nextBytes(abyte2);
      sprtek sprtek = new sprtek(new sprwil());
      sprtek.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte2);
      byte[] abyte11 = new byte[i1];
      boolean flag1 = true;
      byte[] abyte3 = abyte11;
      sprtek.spr_u2120_/* $VF was: spr℠ */(abyte11);

      int k1;
      for (int i2 = k1 = i1 - 1; i2 >= 0; i2 = k1) {
         int k2 = k1;
         b0 = (byte)(abyte3[k1] ^ abyte1[k1]);
         k1--;
         abyte3[k2] = b0;
      }

      abyte11 = new byte[this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag1 = true;
      byte[] abyte8 = abyte11;
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte8, 0);
      int l1 = i - 1;

      for (int j2 = l1; j2 >= 0; j2 = l1) {
         int l2 = l1;
         b0 = (byte)(abyte8[l1] ^ abyte2[l1]);
         l1--;
         abyte8[l2] = b0;
      }

      byte[] abyte9 = sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte8, abyte3);
      abyte10 = new byte[0];
      boolean flag = true;
      byte[] abyte4 = abyte10;
      if (j1 > 0) {
         abyte10 = new byte[j1];
         flag = true;
         abyte4 = abyte10;
         System.arraycopy(abyte9, 0, abyte4, 0, j1);
      }

      abyte10 = new byte[k];
      flag = true;
      byte[] abyte5 = abyte10;
      System.arraycopy(abyte9, j1, abyte5, 0, k);
      abyte11 = new byte[j];
      flag1 = true;
      byte[] abyte6 = abyte11;
      System.arraycopy(abyte9, j1 + k, abyte6, 0, j);
      spradf spradf = com.spire.presentation.packages.spradf.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(this.spr_u00B6_, abyte6);
      spradf spradfx = sprdhf.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u203C_, this.spr_u2019_, abyte5);
      byte[] abyte7 = sprfxe.spr_u2521__u222E_/* $VF was: spr┡∮ */((sprvef)this.spr_u2026_, spradf, spradfx).spr_u2018_/* $VF was: spr‘ */();
      return j1 > 0 ? sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte4, abyte7) : abyte7;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u201D_ = (boolean)i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local114_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u2031_ = sprbgkx__local114_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2026_ = (sprvef)sprbgkx__local114_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u2535__u222E_/* $VF was: spr┵∮ */((sprvef)this.spr_u2026_);
         } else {
            this.spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u2026_ = (sprvef)sprbj;
            this.spr_u2535__u222E_/* $VF was: spr┵∮ */((sprvef)this.spr_u2026_);
         }
      } else {
         this.spr_u2026_ = (sprwxe)sprbj;
         this.spr_u00A7__u222E_/* $VF was: spr§∮ */((sprwxe)this.spr_u2026_);
      }
   }

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws sprull {
      if (this.spr_u201D_) {
         throw new IllegalStateException(
            sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\n4\u000b!\u0011d\n*\n0\n%\u000f-\u0010!\u0007d\u0005+\u0011d\u0007!\u00006\u001a4\u0017-\f*")
         );
      }

      int i = this.spr_u203C_ >> 3;
      if (abyte.length < i) {
         throw new sprull(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("!2\u0007s32\u00077\n=\u0004iC\u0010\n#\u000b6\u0011'\u0006+\u0017s\u0017<\fs\u0010;\f!\u0017}"));
      }

      int j = this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      int k = this.spr_u00B6_ >> 3;
      int l = sproef.spr_u2327__u2020_/* $VF was: spr⌧† */(this.spr_u203C_, this.spr_u2019_).bitLength() - 1 >> 3;
      int i1;
      byte[] abyte1;
      byte[] abyte2;
      sprjdf sprjdf;
      if ((i1 = abyte.length - i) > 0) {
         byte[][] abyte16 = sprnwe.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte, i1);
         abyte1 = abyte16[0];
         abyte2 = abyte16[1];
         sprjdf = this;
      } else {
         byte[] abyte12 = new byte[0];
         boolean flag1 = true;
         abyte1 = abyte12;
         abyte2 = abyte;
         sprjdf = this;
      }

      spradf spradf = com.spire.presentation.packages.spradf.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(sprjdf.spr_u203C_, abyte2);
      spradf[] aspradf = sprfxe.spr_u2543__u222D_/* $VF was: spr╃∭ */((sprwxe)this.spr_u2026_, spradf);
      byte[] abyte3 = aspradf[0].spr_u2018_/* $VF was: spr‘ */();
      spradf spradfx = aspradf[1];
      if (abyte3.length > k) {
         abyte3 = sprnwe.spr_u2528__u2046_/* $VF was: spr┨⁆ */(abyte3, 0, k);
      }

      byte[] abyte4;
      if ((abyte4 = sprdhf.spr_u00AE__u222E_/* $VF was: spr®∮ */(this.spr_u203C_, this.spr_u2019_, spradfx)).length < l) {
         byte[] abyte13 = new byte[l];
         boolean flag = true;
         byte[] abyte5 = abyte13;
         System.arraycopy(abyte4, 0, abyte5, l - abyte4.length, abyte4.length);
         abyte4 = abyte5;
      }

      byte[] abyte11;
      int j1 = (abyte11 = sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1, abyte4), abyte3)).length - j;
      byte[][] abyte14 = sprnwe.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte11, j);
      byte[] abyte6 = abyte14[0];
      byte[] abyte7 = abyte14[1];
      byte[] abyte17 = new byte[this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag2 = true;
      byte[] abyte8 = abyte17;
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte7, 0, abyte7.length);
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte8, 0);
      int k1 = j - 1;

      for (int i2 = k1; i2 >= 0; i2 = k1) {
         int k2 = k1;
         byte b0 = (byte)(abyte8[k1] ^ abyte6[k1]);
         k1--;
         abyte8[k2] = b0;
      }

      sprtek sprtek = new sprtek(new sprwil());
      sprtek.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte8);
      abyte17 = new byte[j1];
      flag2 = true;
      byte[] abyte9 = abyte17;
      sprtek.spr_u2120_/* $VF was: spr℠ */(abyte17);

      int l1;
      for (int j2 = l1 = j1 - 1; j2 >= 0; j2 = l1) {
         int l2 = l1;
         byte b1 = (byte)(abyte9[l1] ^ abyte7[l1]);
         l1--;
         abyte9[l2] = b1;
      }

      if (abyte9.length < j1) {
         throw new sprull(
            sprdua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0002 C\u0014\u0002 \u0007-\r#Yd\n*\u0015%\u000f-\u0007d\u0000-\u0013,\u00066\u0017!\u001b0")
         );
      } else {
         byte[][] abyte15 = sprnwe.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte9, j1 - spr_u00A9_.length);
         byte[] abyte10 = abyte15[0];
         if (!sprnwe.spr_u2154__u2020_/* $VF was: spr⅔† */(abyte15[1], spr_u00A9_)) {
            throw new sprull(
               sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u00027C\u0003\u00027\u0007:\r4Ys\n=\u00152\u000f:\u0007s\u0000:\u0013;\u0006!\u00176\u001b'")
            );
         } else {
            return abyte10;
         }
      }
   }


   private void spr_u2535__u222E_(com.spire.presentation.packages.sprvef arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2525_();
      com.spire.presentation.packages.sprgf recoveredValue1 = com.spire.presentation.packages.sprwcf.spr_u257B__u2022_((java.lang.String)(recoveredValue0));
      this.spr_u201C_ = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2444__u00AC_();
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2522__u2046_();
      this.spr_u00B6_ = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2449__u2046_();
      this.spr_u2019_ = recoveredValue7;
      return;
   }

   private void spr_u00A7__u222E_(com.spire.presentation.packages.sprwxe arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2525_();
      com.spire.presentation.packages.sprgf recoveredValue1 = com.spire.presentation.packages.sprwcf.spr_u257B__u2022_((java.lang.String)(recoveredValue0));
      this.spr_u201C_ = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2444__u00AC_();
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2522__u2046_();
      this.spr_u00B6_ = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2449__u2046_();
      this.spr_u2019_ = recoveredValue7;
      return;
   }
}
