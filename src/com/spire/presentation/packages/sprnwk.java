package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprauq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprcxm;
import com.spire.presentation.packages.sprerk;
import com.spire.presentation.packages.sprhqk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtpk;
public class sprnwk implements spraq {
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private sprmr spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0;
      }

      this.spr_u203C_ = 0;
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u2553__u2447_/* $VF was: spr╓⑇ */(sprbj sprbj) {
      if (sprbj != null && !(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eV,xmv\"\u007f(;\"u!bmk(i r9hmp(bmo\";/~mh(oc"));
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u201C_.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte1;
      if (this.spr_u203C_ == j) {
         abyte1 = this.spr_u2020_;
      } else {
         new sprerk().spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u201D_, this.spr_u203C_);
         abyte1 = this.spr_u00B6_;
      }

      int k;
      for (int l = k = 0; l < this.spr_u2019_.length; l = k) {
         int i1 = k;
         byte b0 = (byte)(this.spr_u201D_[k] ^ abyte1[k]);
         k++;
         this.spr_u201D_[i1] = b0;
      }

      this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2019_, 0);
      System.arraycopy(this.spr_u2019_, 0, abyte, i, this.spr_u2026_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2026_;
   }

   public sprnwk(sprmr sprmr, int i) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0018ayQ0X<\u00024W*Vy@<\u00024W5V0R5GyM?\u0002a"));
      }

      if (i > sprmr.spr_u257C_/* $VF was: spr╼ */() * 8) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\fXmh$a(; n>omy(;!~>hmt?;(j8z!;9tm"))
               .append(sprmr.spr_u257C_/* $VF was: spr╼ */() * 8)
               .toString()
         );
      }

      this.spr_u201C_ = sprhqk.spr_u253E__u2447_/* $VF was: spr┾⑇ */(sprmr);
      this.spr_u2026_ = i / 8;
      this.spr_u2031_ = spr_u250A__u2447_/* $VF was: spr┊⑇ */(sprmr.spr_u257C_/* $VF was: spr╼ */());
      byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u2019_ = abyte2;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2018_ = abyte;
      this.spr_u203C_ = 0;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u203C_ == this.spr_u201D_.length) {
         this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2019_, 0);
         this.spr_u203C_ = 0;
      }

      this.spr_u201D_[this.spr_u203C_++] = (byte)i;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aC7\u0005-\u00021C/GyCyL<E8V0T<\u00020L)W-\u00025G7E-Jx"));
      }

      int k;
      int l = (k = this.spr_u201C_.spr_u257C_/* $VF was: spr╼ */()) - this.spr_u203C_;
      if (j > l) {
         System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u203C_, l);
         this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2019_, 0);
         this.spr_u203C_ = 0;
         j -= l;
         i += l;

         for (int i1 = j; i1 > k; i1 = j) {
            this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u2019_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u203C_, j);
      this.spr_u203C_ += j;
   }

   public sprnwk(sprmr sprmr) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2553__u2447_/* $VF was: spr╓⑇ */(sprbj);
      this.spr_u201C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      byte[] abyte1 = new byte[this.spr_u2018_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, abyte, 0);
      this.spr_u2020_ = this.spr_u222F__uFE3C_/* $VF was: spr∯︼ */(abyte);
      this.spr_u00B6_ = this.spr_u222F__uFE3C_/* $VF was: spr∯︼ */(this.spr_u2020_);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u201C_.spr_u2589_/* $VF was: spr▉ */();
   }

   private byte[] spr_u222F__uFE3C_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = com.spire.presentation.packages.sprnwk.spr_u25A4__uFE3B_((byte[])(arg0), (byte[])(recoveredValue2));
      int recoveredValue4 = -(recoveredValue3);
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = arg0.length;
      int recoveredValue8 = (recoveredValue7 - 3);
      byte recoveredValue9 = recoveredValue2[recoveredValue8];
      byte[] recoveredValue10 = this.spr_u2031_;
      byte recoveredValue11 = recoveredValue10[1];
      int recoveredValue12 = (recoveredValue11 & recoveredValue6);
      int recoveredValue13 = (recoveredValue9 ^ recoveredValue12);
      byte recoveredValue14 = (byte)(recoveredValue13);
      recoveredValue2[recoveredValue8] = recoveredValue14;
      int recoveredValue15 = arg0.length;
      int recoveredValue16 = (recoveredValue15 - 2);
      byte recoveredValue17 = recoveredValue2[recoveredValue16];
      byte[] recoveredValue18 = this.spr_u2031_;
      byte recoveredValue19 = recoveredValue18[2];
      int recoveredValue20 = (recoveredValue19 & recoveredValue6);
      int recoveredValue21 = (recoveredValue17 ^ recoveredValue20);
      byte recoveredValue22 = (byte)(recoveredValue21);
      recoveredValue2[recoveredValue16] = recoveredValue22;
      int recoveredValue23 = arg0.length;
      int recoveredValue24 = (recoveredValue23 - 1);
      byte recoveredValue25 = recoveredValue2[recoveredValue24];
      byte[] recoveredValue26 = this.spr_u2031_;
      byte recoveredValue27 = recoveredValue26[3];
      int recoveredValue28 = (recoveredValue27 & recoveredValue6);
      int recoveredValue29 = (recoveredValue25 ^ recoveredValue28);
      byte recoveredValue30 = (byte)(recoveredValue29);
      recoveredValue2[recoveredValue24] = recoveredValue30;
      return (byte[])(recoveredValue2);
   }

   private static int spr_u25A4__uFE3B_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue3 + (-1);
         if (recoveredValue6 < 0) {
            return (int)(recoveredValue4);
         } else {
            byte recoveredValue7 = arg0[recoveredValue6];
            int recoveredValue8 = (recoveredValue7 & 255);
            int recoveredValue9 = recoveredValue8;
            int recoveredValue10 = (recoveredValue9 << 1);
            int recoveredValue11 = (recoveredValue10 | recoveredValue4);
            byte recoveredValue12 = (byte)(recoveredValue11);
            arg1[recoveredValue6] = recoveredValue12;
            int recoveredValue13 = (recoveredValue9 >>> 7);
            int recoveredValue14 = (recoveredValue13 & 1);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue6);
            int recoveredValue17 = (int)(recoveredValue15);
            recoveredValue3 = recoveredValue16;
            recoveredValue4 = recoveredValue17;
            continue looprecoveredValue5;
         }
      }
   }

   private static byte[] spr_u250A__u2447_(int arg0) {
      int recoveredValue0 = (arg0 * 8);
      switch (recoveredValue0) {
         case 64: {
         int recoveredValue1 = (int)(27);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               int recoveredValue4 = recoveredValue1;
               byte[] recoveredValue5 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(recoveredValue1));
               return (byte[])(recoveredValue5);
            }
         }
         }
         case 128: {
         int recoveredValue6 = 135;
         byte[] recoveredValue7 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(135));
         return (byte[])(recoveredValue7);
         }
         case 160: {
         int recoveredValue8 = 45;
         byte[] recoveredValue9 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(45));
         return (byte[])(recoveredValue9);
         }
         case 192: {
         int recoveredValue10 = 135;
         byte[] recoveredValue11 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(135));
         return (byte[])(recoveredValue11);
         }
         case 224: {
         int recoveredValue12 = 777;
         byte[] recoveredValue13 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(777));
         return (byte[])(recoveredValue13);
         }
         case 256: {
         int recoveredValue14 = 1061;
         byte[] recoveredValue15 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(1061));
         return (byte[])(recoveredValue15);
         }
         case 320: {
         int recoveredValue16 = 27;
         byte[] recoveredValue17 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(27));
         return (byte[])(recoveredValue17);
         }
         case 384: {
         int recoveredValue18 = 4109;
         byte[] recoveredValue19 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(4109));
         return (byte[])(recoveredValue19);
         }
         case 448: {
         int recoveredValue20 = 2129;
         byte[] recoveredValue21 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(2129));
         return (byte[])(recoveredValue21);
         }
         case 512: {
         int recoveredValue22 = 293;
         byte[] recoveredValue23 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(293));
         return (byte[])(recoveredValue23);
         }
         case 768: {
         int recoveredValue24 = 655377;
         byte[] recoveredValue25 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(655377));
         return (byte[])(recoveredValue25);
         }
         case 1024: {
         int recoveredValue26 = 524355;
         byte[] recoveredValue27 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(524355));
         return (byte[])(recoveredValue27);
         }
         case 2048: {
         int recoveredValue28 = 548865;
         byte[] recoveredValue29 = com.spire.presentation.packages.sprpxe.spr_u2046__u2021_((int)(548865));
         return (byte[])(recoveredValue29);
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue39 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprauq.spr_u2156__u201C_((java.lang.String)(("\u0018u&u\"l#;/w\"x&;>r7~m}\"imX\u0000Z\u000e!m"))))))))).append((int)(((arg0 * 8))))))).toString())));
         throw recoveredValue39;
         }
      }
   }
}
