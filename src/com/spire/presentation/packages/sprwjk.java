package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprdv;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprtig;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprwj;
import com.spire.presentation.packages.sprxpe;
import com.spire.presentation.packages.sprymk;
public class sprwjk implements sprdv {
   private sprmr spr_u2122_;
   private byte[] spr_u2021_;
   private sprwj spr_u2022_;
   private boolean spr_u00AE_;
   private static final byte[] spr_u00A9_ = sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(
      sprxpe.spr_u2156__u201C_/* $VF was: spr⅖“ */(".;.:.9.8.?.>.=.<.3.2.J.I.H.O.N.M/;/:/9/8/?/>/=/</3/2/J/I/H/O/N/M")
   );
   private static final int spr_u2019_ = 4096;
   private static final long spr_u00B6_ = 140737488355328L;
   private byte[] spr_u201C_;
   private static final long spr_u2018_ = 2147483648L;
   private long spr_u2020_ = 0L;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = 262144;

   @Override
   public int spr_u2554_/* $VF was: spr╔ */(byte[] abyte, byte[] abyte1, boolean i) {
      if (this.spr_u00AE_) {
         if (this.spr_u2020_ > 2147483648L) {
            return -1;
         }

         if (sprymk.spr_u2533__uFE3B_/* $VF was: spr┳︻ */(abyte, 512)) {
            throw new IllegalArgumentException(sprxpe.spr_u2156__u201C_/* $VF was: spr⅖“ */("P~si{y>dx+|bjx>{{y>y{zknm\u007f>gwfw\u007f{o>\u007fq+*;'="));
         }
      } else {
         if (this.spr_u2020_ > 140737488355328L) {
            return -1;
         }

         if (sprymk.spr_u2533__uFE3B_/* $VF was: spr┳︻ */(abyte, 32768)) {
            throw new IllegalArgumentException(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rp.g&wcj%%!l7vcu&wcw&t6`0qci*h*q&acq,%q3q4w1"));
         }
      }

      if (i) {
         this.spr_u2031__u2446_/* $VF was: spr‱⑆ */(abyte1);
         abyte1 = null;
      }

      sprwjk sprwjk;
      if (abyte1 != null) {
         byte[] abyte5 = abyte1 = this.spr_u222B__uFE3B_/* $VF was: spr∫︻ */(abyte1, this.spr_u201D_);
         sprwjk = this;
         this.spr_u232D__uFE3B_/* $VF was: spr⌭︻ */(abyte5, this.spr_u2021_, this.spr_u201C_);
      } else {
         byte[] abyte3 = new byte[this.spr_u201D_ / 8];
         boolean flag = true;
         abyte1 = abyte3;
         sprwjk = this;
      }

      byte[] abyte4 = new byte[sprwjk.spr_u201C_.length];
      boolean flag1 = true;
      byte[] abyte2 = abyte4;
      int l = 0;
      boolean flag2 = true;
      this.spr_u2122_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprtpk(this.spr_u2507__uFE34_/* $VF was: spr┇︴ */(this.spr_u2021_)));

      for (int j = 0; l <= abyte.length / abyte2.length; l = ++j) {
         int k = abyte.length - j * abyte2.length > abyte2.length ? abyte2.length : abyte.length - j * this.spr_u201C_.length;
         if (k != 0) {
            this.spr_u21C7__uFE3B_/* $VF was: spr⇇︻ */(this.spr_u201C_);
            this.spr_u2122_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201C_, 0, abyte2, 0);
            System.arraycopy(abyte2, 0, abyte, j * abyte2.length, k);
         }
      }

      this.spr_u232D__uFE3B_/* $VF was: spr⌭︻ */(abyte1, this.spr_u2021_, this.spr_u201C_);
      this.spr_u2020_++;
      return abyte.length * 8;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201C_.length * 8;
   }

   public byte[] spr_u2507__uFE34_/* $VF was: spr┇︴ */(byte[] abyte) {
      if (this.spr_u00AE_) {
         byte[] abyte2 = new byte[24];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u2159__uFE34_/* $VF was: spr⅙︴ */(abyte, 0, abyte1, 0);
         this.spr_u2159__uFE34_/* $VF was: spr⅙︴ */(abyte, 7, abyte1, 8);
         this.spr_u2159__uFE34_/* $VF was: spr⅙︴ */(abyte, 14, abyte1, 16);
         return abyte2;
      } else {
         return abyte;
      }
   }

   @Override
   public void spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(byte[] abyte) {
      this.spr_u2031__u2446_/* $VF was: spr‱⑆ */(abyte);
   }

   public sprwjk(sprmr sprmr, int i, int j, sprwj sprwj, byte[] abyte, byte[] abyte1) {
      this.spr_u00AE_ = false;
      this.spr_u2022_ = sprwj;
      this.spr_u2122_ = sprmr;
      this.spr_u203C_ = i;
      this.spr_u2026_ = j;
      this.spr_u201D_ = i + sprmr.spr_u257C_/* $VF was: spr╼ */() * 8;
      this.spr_u00AE_ = this.spr_u253E__u2446_/* $VF was: spr┾⑆ */(sprmr);
      if (j > 256) {
         throw new IllegalArgumentException(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("W&t6`0q&acv&f6w*q:%0q1`-b7mcl0%-j7%0p3u,w7`'%!|cq+`ca&w*s\"q*j-%%p-f7l,k"));
      }

      if (this.spr_u252B__u2444_/* $VF was: spr┫⑄ */(sprmr, i) < j) {
         throw new IllegalArgumentException(
            sprxpe.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y{zknm\u007f{o>x{hkyw\u007fg+m\u007flnpljc>bm+pdj+m~n{qyjnz+|r>ird}`>hw{vnl+\u007fez+ung+mbdn")
         );
      }

      if (sprwj.spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() < j) {
         throw new IllegalArgumentException(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("K,qc`-j6b+%&k7w,u:%%j1%0` p1l7|cv7w&k$q+%1`2p*w&a"));
      }

      this.spr_u257E__uFE34_/* $VF was: spr╾︴ */(this.spr_u2557_/* $VF was: spr╗ */(), abyte1, abyte);
   }

   private void spr_u2159__uFE34_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      int var10000 = arg3;
      arg2[arg3 + 0] = (byte)(arg0[arg1 + 0] & 254);
      arg2[arg3 + 1] = (byte)(arg0[arg1 + 0] << 7 | (arg0[arg1 + 1] & 252) >>> 1);
      arg2[arg3 + 2] = (byte)(arg0[arg1 + 1] << 6 | (arg0[arg1 + 2] & 248) >>> 2);
      arg2[arg3 + 3] = (byte)(arg0[arg1 + 2] << 5 | (arg0[arg1 + 3] & 240) >>> 3);
      arg2[arg3 + 4] = (byte)(arg0[arg1 + 3] << 4 | (arg0[arg1 + 4] & 224) >>> 4);
      arg2[arg3 + 5] = (byte)(arg0[arg1 + 4] << 3 | (arg0[arg1 + 5] & 192) >>> 5);
      arg2[arg3 + 6] = (byte)(arg0[arg1 + 5] << 2 | (arg0[arg1 + 6] & 128) >>> 6);
      arg2[arg3 + 7] = (byte)(arg0[arg1 + 6] << 1);

      for(int var5 = arg3; var10000 <= arg3 + 7; var10000 = var5) {
         byte var6 = arg2[var5];
         int var10001 = var5;
         byte var10002 = (byte)(var6 & 254 | (var6 >> 1 ^ var6 >> 2 ^ var6 >> 3 ^ var6 >> 4 ^ var6 >> 5 ^ var6 >> 6 ^ var6 >> 7 ^ 1) & 1);
         ++var5;
         arg2[var10001] = var10002;
      }

   }

   private void spr_u2031__u2446_(byte[] arg0) {
      byte[] recoveredValue0 = this.spr_u2557_();
      byte[] recoveredValue1 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue0), (byte[])(arg0));
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = this.spr_u201D_;
      byte[] recoveredValue4 = this.spr_u222B__uFE3B_((byte[])(recoveredValue1), (int)(recoveredValue3));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = this.spr_u2021_;
      byte[] recoveredValue7 = this.spr_u201C_;
      this.spr_u232D__uFE3B_((byte[])(recoveredValue4), (byte[])(recoveredValue6), (byte[])(recoveredValue7));
      this.spr_u2020_ = 1L;
      return;
   }

   private /* synthetic */ void spr_u232D__uFE3B_(byte[] arg0, byte[] arg1, byte[] arg2) {
        byte[] byArray = new byte[arg0.length];
        sprwjk sprwjk2 = this;
        byte[] byArray2 = new byte[sprwjk2.spr_u2122_.spr_u257C_()];
        int n = 0;
        int n2 = sprwjk2.spr_u2122_.spr_u257C_();
        sprwjk2.spr_u2122_.spr_u25A8__uFEFF__u2014_(true, (sprbj)new sprtpk(this.spr_u2507__uFE34_(arg1)));
        int n3 = n;
        while (n3 * n2 < arg0.length) {
            sprwjk sprwjk3 = this;
            sprwjk3.spr_u21C7__uFE3B_(arg2);
            sprwjk3.spr_u2122_.spr_u2543_(arg2, 0, byArray2, 0);
            int n4 = byArray.length - n * n2 > n2 ? n2 : byArray.length - n * n2;
            System.arraycopy(byArray2, 0, byArray, n++ * n2, n4);
            n3 = n;
        }
        this.spr_uFE3B__uFE3B_(byArray, arg0, byArray, 0);
        System.arraycopy(byArray, 0, arg1, 0, arg1.length);
        System.arraycopy(byArray, arg1.length, arg2, 0, arg2.length);
    }

   private boolean spr_u253E__u2446_(com.spire.presentation.packages.sprmr arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprmr)(arg0)).spr_u2589_();
      java.lang.String recoveredValue1 = "ZNMnzn";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprxpe.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      boolean recoveredValue3 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprmr)(arg0)).spr_u2589_();
         java.lang.String recoveredValue5 = "\u0017A\u0006D";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprtig.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         boolean recoveredValue7 = ((java.lang.String)(recoveredValue4)).equals((java.lang.Object)(recoveredValue6));
         if (!((recoveredValue7 ? 1 : 0) == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

   private int spr_u252B__u2444_(com.spire.presentation.packages.sprmr arg0, int arg1) {
      boolean recoveredValue0 = this.spr_u253E__u2446_((com.spire.presentation.packages.sprmr)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprmr)(arg0)).spr_u2589_();
         java.lang.String recoveredValue2 = "D\u0006V";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprtig.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue1)).equals((java.lang.Object)(recoveredValue3));
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return (int)(arg1);
         }
         return (int)(-1);
      } else {
         if (!(arg1 != 168)) {
            return (int)(112);
         }
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprmr)(arg0)).spr_u2589_();
         java.lang.String recoveredValue6 = "D\u0006V";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprtig.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         boolean recoveredValue8 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue7));
         if (!((recoveredValue8 ? 1 : 0) == 0)) {
            return (int)(arg1);
         }
         return (int)(-1);
      }
   }

   private byte[] spr_u2557_() {
      com.spire.presentation.packages.sprwj recoveredValue0 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2022_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprwj)(recoveredValue0)).spr_u2557_();
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2026_;
      int recoveredValue5 = (recoveredValue4 + 7);
      int recoveredValue6 = (recoveredValue5 / 8);
      if (!(recoveredValue3 >= recoveredValue6)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxpe.spr_u2156__u201C_((java.lang.String)(("Bpxkmxb}b{ej+{ejyq{g+nyq}wo{o>ig+{ejyq{g+mdky}n"))))));
         throw recoveredValue10;
      }
      return (byte[])(recoveredValue2);
   }

   private void spr_u257E__uFE34_(byte[] arg0, byte[] arg1, byte[] arg2) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2584__u201D_((byte[])(arg0), (byte[])(arg1), (byte[])(arg2));
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u201D_;
      byte[] recoveredValue3 = this.spr_u222B__uFE3B_((byte[])(recoveredValue1), (int)(recoveredValue2));
      byte[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmr recoveredValue5 = this.spr_u2122_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprmr)(recoveredValue5)).spr_u257C_();
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = this.spr_u203C_;
      int recoveredValue9 = (recoveredValue8 + 7);
      int recoveredValue10 = (recoveredValue9 / 8);
      byte[] recoveredValue11 = new byte[recoveredValue10];
      this.spr_u2021_ = recoveredValue11;
      byte[] recoveredValue12 = new byte[recoveredValue7];
      this.spr_u201C_ = recoveredValue12;
      byte[] recoveredValue13 = this.spr_u2021_;
      byte[] recoveredValue14 = this.spr_u201C_;
      this.spr_u232D__uFE3B_((byte[])(recoveredValue4), (byte[])(recoveredValue13), (byte[])(recoveredValue14));
      this.spr_u2020_ = 1L;
      return;
   }

   private byte[] spr_u222B__uFE3B_(byte[] arg0, int arg1) {
      com.spire.presentation.packages.sprmr recoveredValue0 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2122_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprmr)(recoveredValue0)).spr_u257C_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = arg0.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (arg1 / 8);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (8 + recoveredValue4);
      int recoveredValue8 = (recoveredValue7 + 1);
      int recoveredValue9 = (recoveredValue8 + recoveredValue2);
      int recoveredValue10 = (recoveredValue9 - 1);
      int recoveredValue11 = (recoveredValue10 / recoveredValue2);
      int recoveredValue12 = (recoveredValue11 * recoveredValue2);
      byte[] recoveredValue13 = new byte[recoveredValue12];
      byte[] recoveredValue14 = recoveredValue13;
      this.spr_u252B__uFE34_((byte[])(recoveredValue14), (int)(recoveredValue4), (int)(0));
      this.spr_u252B__uFE34_((byte[])(recoveredValue14), (int)(recoveredValue6), (int)(4));
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue14), (int)(8), (int)(recoveredValue4));
      int recoveredValue15 = (8 + recoveredValue4);
      recoveredValue14[recoveredValue15] = (byte)(-128);
      int recoveredValue16 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u203C_;
      int recoveredValue17 = (recoveredValue16 / 8);
      int recoveredValue18 = (recoveredValue17 + recoveredValue2);
      byte[] recoveredValue19 = new byte[recoveredValue18];
      byte[] recoveredValue20 = recoveredValue19;
      byte[] recoveredValue21 = new byte[recoveredValue2];
      byte[] recoveredValue22 = recoveredValue21;
      byte[] recoveredValue23 = new byte[recoveredValue2];
      byte[] recoveredValue24 = recoveredValue23;
      int recoveredValue25 = 0;
      int recoveredValue26 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u203C_;
      int recoveredValue27 = (recoveredValue26 / 8);
      byte[] recoveredValue28 = new byte[recoveredValue27];
      byte[] recoveredValue29 = recoveredValue28;
      byte[] recoveredValue30 = com.spire.presentation.packages.sprwjk.spr_u00A9_;
      int recoveredValue31 = recoveredValue29.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue30), (int)(0), (java.lang.Object)(recoveredValue29), (int)(0), (int)(recoveredValue31));
      int recoveredValue32 = (int)(recoveredValue25);
      int recoveredValue33 = (int)(recoveredValue25);
      looprecoveredValue34: while (true) {
         int recoveredValue35 = (recoveredValue33 * recoveredValue2);
         int recoveredValue36 = (recoveredValue35 * 8);
         int recoveredValue37 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u203C_;
         int recoveredValue38 = (recoveredValue2 * 8);
         int recoveredValue39 = (recoveredValue37 + recoveredValue38);
         if (recoveredValue36 >= recoveredValue39) {
            byte[] recoveredValue40 = new byte[recoveredValue2];
            byte[] recoveredValue41 = recoveredValue40;
            int recoveredValue42 = recoveredValue29.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(0), (java.lang.Object)(recoveredValue29), (int)(0), (int)(recoveredValue42));
            int recoveredValue43 = recoveredValue29.length;
            int recoveredValue44 = recoveredValue41.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue20), (int)(recoveredValue43), (java.lang.Object)(recoveredValue41), (int)(0), (int)(recoveredValue44));
            int recoveredValue45 = (arg1 / 8);
            byte[] recoveredValue46 = new byte[recoveredValue45];
            byte[] recoveredValue47 = recoveredValue46;
            int recoveredValue48 = 0;
            com.spire.presentation.packages.sprmr recoveredValue49 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2122_;
            com.spire.presentation.packages.sprtpk recoveredValue52 = new com.spire.presentation.packages.sprtpk((byte[])((((com.spire.presentation.packages.sprwjk)(this)).spr_u2507__uFE34_((byte[])(recoveredValue29)))));
            ((com.spire.presentation.packages.sprmr)(recoveredValue49)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue52));
            int recoveredValue53 = (int)(recoveredValue48);
            int recoveredValue54 = (int)(0);
            looprecoveredValue55: while (true) {
               int recoveredValue56 = (recoveredValue54 * recoveredValue2);
               int recoveredValue57 = recoveredValue47.length;
               if (recoveredValue56 >= recoveredValue57) {
                  return (byte[])(recoveredValue47);
               } else {
                  com.spire.presentation.packages.sprmr recoveredValue58 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2122_;
                  int recoveredValue59 = ((com.spire.presentation.packages.sprmr)(recoveredValue58)).spr_u2543_((byte[])(recoveredValue41), (int)(0), (byte[])(recoveredValue41), (int)(0));
                  int recoveredValue60 = recoveredValue47.length;
                  int recoveredValue61 = (recoveredValue53 * recoveredValue2);
                  int recoveredValue62 = (recoveredValue60 - recoveredValue61);
                  if (recoveredValue62 <= recoveredValue2) {
                     int recoveredValue63 = recoveredValue47.length;
                     int recoveredValue64 = (recoveredValue53 * recoveredValue2);
                     int recoveredValue65 = (recoveredValue63 - recoveredValue64);
                     int recoveredValue66 = recoveredValue65;
                     int recoveredValue67 = recoveredValue53 + (1);
                     int recoveredValue68 = (recoveredValue53 * recoveredValue2);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue41), (int)(0), (java.lang.Object)(recoveredValue47), (int)(recoveredValue68), (int)(recoveredValue66));
                     int recoveredValue69 = (int)(recoveredValue67);
                     int recoveredValue70 = (int)(recoveredValue67);
                     recoveredValue53 = recoveredValue69;
                     recoveredValue54 = recoveredValue70;
                     continue looprecoveredValue55;
                  } else {
                     int recoveredValue71 = recoveredValue2;
                     int recoveredValue72 = recoveredValue53 + (1);
                     int recoveredValue73 = (recoveredValue53 * recoveredValue2);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue41), (int)(0), (java.lang.Object)(recoveredValue47), (int)(recoveredValue73), (int)(recoveredValue71));
                     int recoveredValue74 = (int)(recoveredValue72);
                     int recoveredValue75 = (int)(recoveredValue72);
                     recoveredValue53 = recoveredValue74;
                     recoveredValue54 = recoveredValue75;
                     continue looprecoveredValue55;
                  }
               }
            }
         } else {
            this.spr_u252B__uFE34_((byte[])(recoveredValue24), (int)(recoveredValue32), (int)(0));
            this.spr_u253E__uFE34_((byte[])(recoveredValue22), (byte[])(recoveredValue29), (byte[])(recoveredValue24), (byte[])(recoveredValue14));
            int recoveredValue76 = recoveredValue20.length;
            int recoveredValue77 = (recoveredValue32 * recoveredValue2);
            int recoveredValue78 = (recoveredValue76 - recoveredValue77);
            if (recoveredValue78 <= recoveredValue2) {
               int recoveredValue79 = recoveredValue20.length;
               int recoveredValue80 = (recoveredValue32 * recoveredValue2);
               int recoveredValue81 = (recoveredValue79 - recoveredValue80);
               int recoveredValue82 = recoveredValue81;
               int recoveredValue83 = recoveredValue32 + (1);
               int recoveredValue84 = (recoveredValue32 * recoveredValue2);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue22), (int)(0), (java.lang.Object)(recoveredValue20), (int)(recoveredValue84), (int)(recoveredValue82));
               int recoveredValue85 = (int)(recoveredValue83);
               int recoveredValue86 = (int)(recoveredValue83);
               recoveredValue32 = recoveredValue85;
               recoveredValue33 = recoveredValue86;
               continue looprecoveredValue34;
            } else {
               int recoveredValue87 = recoveredValue2;
               int recoveredValue88 = recoveredValue32 + (1);
               int recoveredValue89 = (recoveredValue32 * recoveredValue2);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue22), (int)(0), (java.lang.Object)(recoveredValue20), (int)(recoveredValue89), (int)(recoveredValue87));
               int recoveredValue90 = (int)(recoveredValue88);
               int recoveredValue91 = (int)(recoveredValue88);
               recoveredValue32 = recoveredValue90;
               recoveredValue33 = recoveredValue91;
               continue looprecoveredValue34;
            }
         }
      }
   }

   private void spr_uFE3B__uFE3B_(byte[] arg0, byte[] arg1, byte[] arg2, int arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            byte recoveredValue5 = arg1[recoveredValue1];
            int recoveredValue6 = (recoveredValue1 + arg3);
            byte recoveredValue7 = arg2[recoveredValue6];
            int recoveredValue8 = (recoveredValue5 ^ recoveredValue7);
            byte recoveredValue9 = (byte)(recoveredValue8);
            int recoveredValue10 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue1 = recoveredValue11;
            recoveredValue2 = recoveredValue12;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u21C7__uFE3B_(byte[] arg0) {
      int recoveredValue0 = 1;
      int recoveredValue1 = 1;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(1);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg0.length;
         if (recoveredValue4 > recoveredValue6) {
            return;
         } else {
            int recoveredValue7 = arg0.length;
            int recoveredValue8 = (recoveredValue7 - recoveredValue3);
            byte recoveredValue9 = arg0[recoveredValue8];
            int recoveredValue10 = (recoveredValue9 & 255);
            int recoveredValue11 = (recoveredValue10 + recoveredValue2);
            int recoveredValue12 = recoveredValue11;
            if (recoveredValue11 <= 255) {
               int recoveredValue13 = 0;
               int recoveredValue14 = arg0.length;
               int recoveredValue15 = (recoveredValue14 - recoveredValue3);
               byte recoveredValue16 = (byte)(recoveredValue12);
               int recoveredValue17 = recoveredValue3 + (1);
               arg0[recoveredValue15] = recoveredValue16;
               int recoveredValue18 = (int)(recoveredValue13);
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue17);
               recoveredValue2 = recoveredValue18;
               recoveredValue3 = recoveredValue19;
               recoveredValue4 = recoveredValue20;
               continue looprecoveredValue5;
            } else {
               int recoveredValue21 = 1;
               int recoveredValue22 = arg0.length;
               int recoveredValue23 = (recoveredValue22 - recoveredValue3);
               byte recoveredValue24 = (byte)(recoveredValue12);
               int recoveredValue25 = recoveredValue3 + (1);
               arg0[recoveredValue23] = recoveredValue24;
               int recoveredValue26 = (int)(recoveredValue21);
               int recoveredValue27 = (int)(recoveredValue25);
               int recoveredValue28 = (int)(recoveredValue25);
               recoveredValue2 = recoveredValue26;
               recoveredValue3 = recoveredValue27;
               recoveredValue4 = recoveredValue28;
               continue looprecoveredValue5;
            }
         }
      }
   }

   private void spr_u252B__uFE34_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg2 + 0);
      int recoveredValue1 = (arg1 >> 24);
      byte recoveredValue2 = (byte)(recoveredValue1);
      arg0[recoveredValue0] = recoveredValue2;
      int recoveredValue3 = (arg2 + 1);
      int recoveredValue4 = (arg1 >> 16);
      byte recoveredValue5 = (byte)(recoveredValue4);
      arg0[recoveredValue3] = recoveredValue5;
      int recoveredValue6 = (arg2 + 2);
      int recoveredValue7 = (arg1 >> 8);
      byte recoveredValue8 = (byte)(recoveredValue7);
      arg0[recoveredValue6] = recoveredValue8;
      int recoveredValue9 = (arg2 + 3);
      byte recoveredValue10 = (byte)(arg1);
      arg0[recoveredValue9] = recoveredValue10;
      return;
   }

   private void spr_u253E__uFE34_(byte[] arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
      com.spire.presentation.packages.sprmr recoveredValue0 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2122_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprmr)(recoveredValue0)).spr_u257C_();
      int recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = new byte[recoveredValue1];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg3.length;
      int recoveredValue6 = (recoveredValue5 / recoveredValue2);
      int recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = new byte[recoveredValue2];
      byte[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprmr recoveredValue10 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2122_;
      com.spire.presentation.packages.sprtpk recoveredValue13 = new com.spire.presentation.packages.sprtpk((byte[])((((com.spire.presentation.packages.sprwjk)(this)).spr_u2507__uFE34_((byte[])(arg1)))));
      ((com.spire.presentation.packages.sprmr)(recoveredValue10)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
      com.spire.presentation.packages.sprmr recoveredValue14 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2122_;
      int recoveredValue15 = ((com.spire.presentation.packages.sprmr)(recoveredValue14)).spr_u2543_((byte[])(arg2), (int)(0), (byte[])(recoveredValue4), (int)(0));
      int recoveredValue16 = 0;
      int recoveredValue17 = (int)(recoveredValue16);
      int recoveredValue18 = (int)(recoveredValue16);
      looprecoveredValue19: while (true) {
         if (recoveredValue18 >= recoveredValue7) {
            int recoveredValue20 = arg0.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(arg0), (int)(0), (int)(recoveredValue20));
            return;
         } else {
            int recoveredValue21 = (recoveredValue17 * recoveredValue2);
            this.spr_uFE3B__uFE3B_((byte[])(recoveredValue9), (byte[])(recoveredValue4), (byte[])(arg3), (int)(recoveredValue21));
            com.spire.presentation.packages.sprmr recoveredValue22 = ((com.spire.presentation.packages.sprwjk)(this)).spr_u2122_;
            int recoveredValue23 = recoveredValue17 + (1);
            int recoveredValue24 = ((com.spire.presentation.packages.sprmr)(recoveredValue22)).spr_u2543_((byte[])(recoveredValue9), (int)(0), (byte[])(recoveredValue4), (int)(0));
            int recoveredValue25 = (int)(recoveredValue23);
            int recoveredValue26 = (int)(recoveredValue23);
            recoveredValue17 = recoveredValue25;
            recoveredValue18 = recoveredValue26;
            continue looprecoveredValue19;
         }
      }
   }
}
