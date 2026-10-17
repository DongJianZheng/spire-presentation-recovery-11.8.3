package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprbwc;
import com.spire.presentation.packages.sprc;
import com.spire.presentation.packages.sprcza;
import com.spire.presentation.packages.sprdab;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprlhb;
import com.spire.presentation.packages.sprlid;
import com.spire.presentation.packages.sprnta;
import com.spire.presentation.packages.sprooz;
import com.spire.presentation.packages.sprsma;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtgb;
import com.spire.presentation.packages.sprzcb;
import com.spire.presentation.packages.sprzos;
import java.security.SecureRandom;

public class sprybb implements sprc {
   private SecureRandom spr_u00B6_;
   private sprlc spr_u201C_;
   public sprcza spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private static final String spr_u201D_ = "SHA1PRNG";
   public static final String spr_u2031_ = "1.3.6.1.4.1.8301.3.1.3.4.2.1";

   public void spr_u253D__u2042_/* $VF was: spr┽⁂ */(sprlhb sprlhb) {
      this.spr_u201C_ = sprlhb.spr_u25D1_/* $VF was: spr◑ */().spr_u2525_/* $VF was: spr┥ */();
      this.spr_u2026_ = sprlhb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2020_ = sprlhb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
   }

   public int spr_u2556__u203B_/* $VF was: spr╖※ */(sprcza sprcza) throws IllegalArgumentException {
      if (sprcza instanceof sprzcb) {
         return ((sprzcb)sprcza).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else if (sprcza instanceof sprlhb) {
         return ((sprlhb)sprcza).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      } else {
         throw new IllegalArgumentException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0004:\u001f9\u001a&\u0018=\u000f-J=\u00139\u000f"));
      }
   }

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws Exception {
      sprsma sprsmax;
      byte[] abyte1;
      byte[] abyte2 = sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1 = (sprsmax = new sprsma(this.spr_u203C_, this.spr_u00B6_)).spr_u2018_/* $VF was: spr‘ */(), abyte);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      byte[] abyte7 = new byte[this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte7;
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      sprsma sprsmax__local41_14 = sprtgb.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2026_, this.spr_u2020_, abyte3);
      byte[] abyte4 = sprdab.spr_u2156__u2020_/* $VF was: spr⅖† */((sprzcb)this.spr_u2018_, sprsmax__local41_14, sprsmax__local41_14).spr_u2018_/* $VF was: spr‘ */();
      sprbwc sprbwc = new sprbwc(new sprlid());
      sprbwc.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte1);
      byte[] abyte6 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte5 = abyte6;
      int j = 0;
      sprbwc.spr_u2120_/* $VF was: spr℠ */(abyte5);

      for (int i = 0; j < abyte.length; j = i) {
         int k = i;
         b0 = (byte)(abyte5[i] ^ abyte[i]);
         i++;
         abyte5[k] = b0;
      }

      return sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte4, abyte5);
   }

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws Exception {
      int i = this.spr_u2026_ + 7 >> 3;
      int j = abyte.length - i;
      byte[][] abyte7 = sprnta.spr_u21A0__u2042_/* $VF was: spr↠⁂ */(abyte, i);
      byte[] abyte1 = abyte7[0];
      byte[] abyte2 = abyte7[1];
      sprsma sprsma = com.spire.presentation.packages.sprsma.spr_u25A6__u2046_/* $VF was: spr▦⁆ */(this.spr_u2026_, abyte1);
      sprsma[] asprsma = sprdab.spr_u2102__u2046_/* $VF was: sprℂ⁆ */((sprlhb)this.spr_u2018_, sprsma);
      byte[] abyte3 = asprsma[0].spr_u2018_/* $VF was: spr‘ */();
      sprsma sprsmax = asprsma[1];
      sprbwc sprbwc = new sprbwc(new sprlid());
      sprbwc.spr_u251B__uFEFF__u2014_/* $VF was: spr┛﻿— */(abyte3);
      byte[] abyte8 = new byte[j];
      boolean flag = true;
      byte[] abyte4 = abyte8;
      sprbwc.spr_u2120_/* $VF was: spr℠ */(abyte8);

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         byte b0 = (byte)(abyte4[k] ^ abyte2[k]);
         k++;
         abyte4[i1] = b0;
      }

      byte[] abyte6 = sprnta.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte3, abyte4);
      abyte8 = new byte[this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag = true;
      byte[] abyte5 = abyte8;
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte6, 0, abyte6.length);
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
      sprsma = sprtgb.spr_u3181__u2042_/* $VF was: sprㆁ⁂ */(this.spr_u2026_, this.spr_u2020_, abyte5);
      if (!sprsma.equals(sprsmax)) {
         throw new Exception(
            sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0006<G\b\u0006<\u00031\t?]x\u000e6\u00119\u000b1\u0003x\u00041\u00170\u0002*\u0013=\u001f,")
         );
      } else {
         return abyte4;
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local108_20 = spraedx = (spraed)sprt;
            this.spr_u00B6_ = spraedx__local108_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2018_ = (sprzcb)spraedx__local108_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u251F__u203B_/* $VF was: spr┟※ */((sprzcb)this.spr_u2018_);
         } else {
            this.spr_u00B6_ = new SecureRandom();
            this.spr_u2018_ = (sprzcb)sprt;
            this.spr_u251F__u203B_/* $VF was: spr┟※ */((sprzcb)this.spr_u2018_);
         }
      } else {
         this.spr_u2018_ = (sprlhb)sprt;
         this.spr_u253D__u2042_/* $VF was: spr┽⁂ */((sprlhb)this.spr_u2018_);
      }
   }

   private /* synthetic */ void spr_u251F__u203B_(sprzcb arg0) {
        this.spr_u00B6_ = this.spr_u00B6_ != null ? this.spr_u00B6_ : new SecureRandom();
        sprybb sprybb2 = this;
        sprzcb sprzcb2 = arg0;
        this.spr_u201C_ = arg0.spr_u25D1_().spr_u2525_();
        this.spr_u2026_ = sprzcb2.spr_u2444__u00AC_();
        sprybb2.spr_u203C_ = sprzcb2.spr_u2522__u2046_();
        sprybb2.spr_u2020_ = arg0.spr_u2449__u2046_();
    }
}
