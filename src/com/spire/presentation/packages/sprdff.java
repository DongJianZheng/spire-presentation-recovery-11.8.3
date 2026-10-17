package com.spire.presentation.packages;


import com.spire.presentation.packages.spradf;
import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprdhf;
import com.spire.presentation.packages.sprfxe;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprjo;
import com.spire.presentation.packages.sprjth;
import com.spire.presentation.packages.sprkze;
import com.spire.presentation.packages.sprnwe;
import com.spire.presentation.packages.sprqte;
import com.spire.presentation.packages.sprtek;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvef;
import com.spire.presentation.packages.sprwcf;
import com.spire.presentation.packages.sprwil;
import com.spire.presentation.packages.sprwxe;
import com.spire.presentation.packages.sprybl;
import java.security.SecureRandom;

public class sprdff implements sprjo {
   private boolean spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private sprgf spr_u2026_;
   public sprkze spr_u203C_;
   private SecureRandom spr_u201D_;
   public static final String spr_u2031_ = "1.3.6.1.4.1.8301.3.1.3.4.2.2";

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) {
      if (!this.spr_u00B6_) {
         throw new IllegalStateException(sprqte.spr_u2156__u201C_/* $VF was: spr⅖“ */("*[9Z,@i['[=[(^ A,ViT&@iV,Q;K9F ]'"));
      }

      int i;
      byte[] abyte9 = new byte[i = this.spr_u2020_ >> 3];
      boolean flag2 = true;
      byte[] abyte1 = abyte9;
      this.spr_u201D_.nextBytes(abyte1);
      spradf spradfx;
      byte[] abyte2 = (spradfx = new spradf(this.spr_u2020_, this.spr_u201D_)).spr_u2018_/* $VF was: spr‘ */();
      byte[] abyte3 = sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, abyte1);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      byte[] abyte8 = new byte[this.spr_u2026_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte4 = abyte8;
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
      spradf spradfx__local34_14 = sprdhf.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2018_, this.spr_u201C_, abyte4);
      byte[] abyte5 = sprfxe.spr_u2521__u222E_/* $VF was: spr┡∮ */((sprvef)this.spr_u203C_, spradfx__local34_14, spradfx__local34_14).spr_u2018_/* $VF was: spr‘ */();
      sprtek sprtek = new sprtek(new sprwil());
      sprtek.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte2);
      byte[] abyte7 = new byte[abyte.length + i];
      boolean flag = true;
      byte[] abyte6 = abyte7;
      int l = 0;
      sprtek.spr_u2120_/* $VF was: spr℠ */(abyte6);

      for (int j = 0; l < abyte.length; l = j) {
         int j1 = j;
         byte b0 = (byte)(abyte6[j] ^ abyte[j]);
         j++;
         abyte6[j1] = b0;
      }

      int k;
      for (int i1 = k = 0; i1 < i; i1 = k) {
         int k1 = abyte.length + k;
         byte b1 = (byte)(abyte6[abyte.length + k] ^ abyte1[k]);
         k++;
         abyte6[k1] = b1;
      }

      return sprnwe.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte5, abyte6);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u00B6_ = (boolean)i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local67_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u201D_ = sprbgkx__local67_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u203C_ = (sprvef)sprbgkx__local67_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u2535__u222E_/* $VF was: spr┵∮ */((sprvef)this.spr_u203C_);
         } else {
            this.spr_u201D_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u203C_ = (sprvef)sprbj;
            this.spr_u2535__u222E_/* $VF was: spr┵∮ */((sprvef)this.spr_u203C_);
         }
      } else {
         this.spr_u203C_ = (sprwxe)sprbj;
         this.spr_u00A7__u222E_/* $VF was: spr§∮ */((sprwxe)this.spr_u203C_);
      }
   }

   public int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i) {
      return 0;
   }

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws sprull {
      if (this.spr_u00B6_) {
         throw new IllegalStateException(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nb]cHy\rbCbYbLgDxHo\rmBy\roHh_r]\u007fDdC"));
      }

      int i = this.spr_u2018_ + 7 >> 3;
      int j = abyte.length - i;
      byte[][] abyte6 = sprnwe.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte, i);
      byte[] abyte1 = abyte6[0];
      byte[] abyte2 = abyte6[1];
      spradf spradf = com.spire.presentation.packages.spradf.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(this.spr_u2018_, abyte1);
      spradf[] aspradf = sprfxe.spr_u2543__u222D_/* $VF was: spr╃∭ */((sprwxe)this.spr_u203C_, spradf);
      byte[] abyte3 = aspradf[0].spr_u2018_/* $VF was: spr‘ */();
      spradf spradfx = aspradf[1];
      sprtek sprtek = new sprtek(new sprwil());
      sprtek.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte3);
      byte[] abyte7 = new byte[j];
      boolean flag = true;
      byte[] abyte4 = abyte7;
      sprtek.spr_u2120_/* $VF was: spr℠ */(abyte7);

      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int j1 = k;
         byte b0 = (byte)(abyte4[k] ^ abyte2[k]);
         k++;
         abyte4[j1] = b0;
      }

      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
      abyte7 = new byte[this.spr_u2026_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag = true;
      byte[] abyte5 = abyte7;
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
      spradf = sprdhf.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2018_, this.spr_u201C_, abyte5);
      if (!spradf.equals(spradfx)) {
         throw new sprull(sprqte.spr_u2156__u201C_/* $VF was: spr⅖“ */("p(Vib(V-['Us\u0012\u0000\\?S%[-\u0012*[9Z,@=W1Fg"));
      }

      int l = this.spr_u2020_ >> 3;
      return sprnwe.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte4, j - l)[0];
   }

   public int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i) {
      return 0;
   }

   public int spr_u2553__u222D_/* $VF was: spr╓∭ */(sprkze sprkze) throws IllegalArgumentException {
      if (sprkze instanceof sprvef) {
         return ((sprvef)sprkze).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else if (sprkze instanceof sprwxe) {
         return ((sprwxe)sprkze).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else {
         throw new IllegalArgumentException(sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("~CxX{]d_\u007fHo\r\u007fT{H"));
      }
   }


   private void spr_u2535__u222E_(com.spire.presentation.packages.sprvef arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2525_();
      com.spire.presentation.packages.sprgf recoveredValue1 = com.spire.presentation.packages.sprwcf.spr_u257B__u2022_((java.lang.String)(recoveredValue0));
      this.spr_u2026_ = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2444__u00AC_();
      this.spr_u2018_ = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2522__u2046_();
      this.spr_u2020_ = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprvef)(arg0)).spr_u2449__u2046_();
      this.spr_u201C_ = recoveredValue7;
      return;
   }

   private void spr_u00A7__u222E_(com.spire.presentation.packages.sprwxe arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2525_();
      com.spire.presentation.packages.sprgf recoveredValue1 = com.spire.presentation.packages.sprwcf.spr_u257B__u2022_((java.lang.String)(recoveredValue0));
      this.spr_u2026_ = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2444__u00AC_();
      this.spr_u2018_ = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2522__u2046_();
      this.spr_u2020_ = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprwxe)(arg0)).spr_u2449__u2046_();
      this.spr_u201C_ = recoveredValue7;
      return;
   }
}
