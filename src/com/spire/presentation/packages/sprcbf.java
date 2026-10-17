package com.spire.presentation.packages;


import com.spire.presentation.packages.spradf;
import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprdhf;
import com.spire.presentation.packages.sprfxe;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprjo;
import com.spire.presentation.packages.sprjuy;
import com.spire.presentation.packages.sprkze;
import com.spire.presentation.packages.sprnwe;
import com.spire.presentation.packages.sprtek;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvef;
import com.spire.presentation.packages.sprvrc;
import com.spire.presentation.packages.sprwcf;
import com.spire.presentation.packages.sprwil;
import com.spire.presentation.packages.sprwxe;
import com.spire.presentation.packages.sprybl;
import java.security.SecureRandom;

public class sprcbf implements sprjo {
   private boolean spr_u2019_;
   private sprgf spr_u00B6_;
   private int spr_u201C_;
   private static final String spr_u2018_ = "SHA1PRNG";
   private int spr_u2020_;
   public sprkze spr_u2026_;
   private SecureRandom spr_u203C_;
   public static final String spr_u201D_ = "1.3.6.1.4.1.8301.3.1.3.4.2.1";
   private int spr_u2031_;

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws sprull {
      if (this.spr_u2019_) {
         throw new IllegalStateException(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<l/m:w\u007fl1l+l>i6v:a\u007fc0w\u007fa:f-|/q6j1"));
      }

      int i = this.spr_u2031_ + 7 >> 3;
      int j = abyte.length - i;
      byte[][] abyte7 = sprnwe.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte, i);
      byte[] abyte1 = abyte7[0];
      byte[] abyte2 = abyte7[1];
      spradf spradf = com.spire.presentation.packages.spradf.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(this.spr_u2031_, abyte1);
      spradf[] aspradf = sprfxe.spr_u2543__u222D_/* $VF was: spr╃∭ */((sprwxe)this.spr_u2026_, spradf);
      byte[] abyte3 = aspradf[0].spr_u2018_/* $VF was: spr‘ */();
      spradf spradfx = aspradf[1];
      sprtek sprtek = new sprtek(new sprwil());
      sprtek.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte3);
      byte[] abyte8 = new byte[j];
      boolean flag = true;
      byte[] abyte4 = abyte8;
      sprtek.spr_u2120_/* $VF was: spr℠ */(abyte8);

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         byte b0 = (byte)(abyte4[k] ^ abyte2[k]);
         k++;
         abyte4[i1] = b0;
      }

      byte[] abyte6 = sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte3, abyte4);
      abyte8 = new byte[this.spr_u00B6_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag = true;
      byte[] abyte5 = abyte8;
      this.spr_u00B6_.spr_u2449_/* $VF was: spr⑉ */(abyte6, 0, abyte6.length);
      this.spr_u00B6_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
      spradf = sprdhf.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2031_, this.spr_u201C_, abyte5);
      if (!spradf.equals(spradfx)) {
         throw new sprull(sprvrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bJ-\u000b\u0019J-O E.\u0011iB'](G OiH [!N;_,S="));
      } else {
         return abyte4;
      }
   }

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) {
      if (!this.spr_u2019_) {
         throw new IllegalStateException(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<l/m:w\u007fl1l+l>i6v:a\u007fc0w\u007fa:f-|/q6j1"));
      }

      spradf spradfx;
      byte[] abyte1;
      byte[] abyte2 = sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1 = (spradfx = new spradf(this.spr_u2020_, this.spr_u203C_)).spr_u2018_/* $VF was: spr‘ */(), abyte);
      this.spr_u00B6_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      byte[] abyte7 = new byte[this.spr_u00B6_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte7;
      this.spr_u00B6_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      spradf spradfx__local74_14 = sprdhf.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2031_, this.spr_u201C_, abyte3);
      byte[] abyte4 = sprfxe.spr_u2521__u222E_/* $VF was: spr┡∮ */((sprvef)this.spr_u2026_, spradfx__local74_14, spradfx__local74_14).spr_u2018_/* $VF was: spr‘ */();
      sprtek sprtek = new sprtek(new sprwil());
      sprtek.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte1);
      byte[] abyte6 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte5 = abyte6;
      int j = 0;
      sprtek.spr_u2120_/* $VF was: spr℠ */(abyte5);

      for (int i = 0; j < abyte.length; j = i) {
         int k = i;
         b0 = (byte)(abyte5[i] ^ abyte[i]);
         i++;
         abyte5[k] = b0;
      }

      return sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte4, abyte5);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u2019_ = (boolean)i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local99_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u203C_ = sprbgkx__local99_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2026_ = (sprvef)sprbgkx__local99_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u2535__u222E_/* $VF was: spr┵∮ */((sprvef)this.spr_u2026_);
         } else {
            this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u2026_ = (sprvef)sprbj;
            this.spr_u2535__u222E_/* $VF was: spr┵∮ */((sprvef)this.spr_u2026_);
         }
      } else {
         this.spr_u2026_ = (sprwxe)sprbj;
         this.spr_u00A7__u222E_/* $VF was: spr§∮ */((sprwxe)this.spr_u2026_);
      }
   }

   public int spr_u2553__u222D_/* $VF was: spr╓∭ */(sprkze sprkze) throws IllegalArgumentException {
      if (sprkze instanceof sprvef) {
         return ((sprvef)sprkze).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else if (sprkze instanceof sprwxe) {
         return ((sprwxe)sprkze).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else {
         throw new IllegalArgumentException(sprvrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^'X<[9D;_,Oi_0[,"));
      }
   }


   private void spr_u2535__u222E_(com.spire.presentation.packages.sprvef arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2525_();
      com.spire.presentation.packages.sprgf recoveredValue1 = com.spire.presentation.packages.sprwcf.spr_u257B__u2022_((java.lang.String)(recoveredValue0));
      this.spr_u00B6_ = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2444__u00AC_();
      this.spr_u2031_ = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2522__u2046_();
      this.spr_u2020_ = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2449__u2046_();
      this.spr_u201C_ = recoveredValue7;
      return;
   }

   private void spr_u00A7__u222E_(com.spire.presentation.packages.sprwxe arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2525_();
      com.spire.presentation.packages.sprgf recoveredValue1 = com.spire.presentation.packages.sprwcf.spr_u257B__u2022_((java.lang.String)(recoveredValue0));
      this.spr_u00B6_ = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2444__u00AC_();
      this.spr_u2031_ = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2449__u2046_();
      this.spr_u201C_ = recoveredValue5;
      return;
   }
}
