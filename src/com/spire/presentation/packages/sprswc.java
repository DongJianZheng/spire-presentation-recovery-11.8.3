package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbe;
import com.spire.presentation.packages.spref;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprmma;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprpsh;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spryxaa;
import com.spire.presentation.packages.sprzra;
import com.spire.presentation.packages.sprzrc;
public class sprswc implements spref {
   private static final int spr_u2021_ = 262144;
   private sprbe spr_u2022_;
   private int spr_u00AE_;
   private boolean spr_u00A9_;
   private static final byte[] spr_u2019_ = sprmma.spr_u250A__u201D_/* $VF was: spr┊” */(
      sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */(";F;G;D;E;B;C;@;A;N;O;7;4;5;2;3;0:F:G:D:E:B:C:@:A:N:O:7:4:5:2:3:0")
   );
   private sprff spr_u00B6_;
   private long spr_u201C_ = 0L;
   private static final long spr_u2018_ = 2147483648L;
   private static final long spr_u2020_ = 140737488355328L;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = 4096;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2026_.length * 8;
   }

   public sprswc(sprff sprff, int i, int j, sprbe sprbe, byte[] abyte, byte[] abyte1) {
      this.spr_u00A9_ = false;
      this.spr_u2022_ = sprbe;
      this.spr_u00B6_ = sprff;
      this.spr_u00AE_ = i;
      this.spr_u201D_ = i + sprff.spr_u257C_/* $VF was: spr╼ */() * 8;
      this.spr_u00A9_ = this.spr_u2156__uFE34_/* $VF was: spr⅖︴ */(sprff);
      if (j > 256) {
         throw new IllegalArgumentException(
            spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o L0X6I YeN ^0O,I<\u001d6I7X+Z1UeT6\u001d+R1\u001d6H5M*O1X!\u001d'DeI-XeY O,K$I,R+\u001d#H+^1T*S")
         );
      }

      if (this.spr_u253D__uFE3B_/* $VF was: spr┽︻ */(sprff, i) < j) {
         throw new IllegalArgumentException(
            sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "$n\u0007~\u0013x\u0002n\u0012+\u0005n\u0015~\u0004b\u0002rVx\u0002y\u0013e\u0011\u007f\u001e+\u001fxVe\u0019\u007fVx\u0003{\u0006d\u0004\u007f\u0013oVi\u000f+\u0014g\u0019h\u001d+\u0015b\u0006c\u0013yVj\u0018oV`\u0013rVx\u001fq\u0013"
            )
         );
      }

      if (sprbe.spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() < j) {
         throw new IllegalArgumentException(spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s*IeX+R0Z-\u001d S1O*M<\u001d#R7\u001d6X&H7T1DeN1O S\"I-\u001d7X4H,O Y"));
      }

      byte[] abyte2 = sprbe.spr_u2557_/* $VF was: spr╗ */();
      this.spr_u257E__uFE34_/* $VF was: spr╾︴ */(abyte2, abyte1, abyte);
   }

   @Override
   public void spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(byte[] abyte) {
      this.spr_u252A__uFE34_/* $VF was: spr┪︴ */(this.spr_u2022_, abyte);
   }

   @Override
   public int spr_u2554_/* $VF was: spr╔ */(byte[] abyte, byte[] abyte1, boolean i) {
      if (this.spr_u00A9_) {
         if (this.spr_u201C_ > 2147483648L) {
            return -1;
         }

         if (sprzrc.spr_u2533__uFE3B_/* $VF was: spr┳︻ */(abyte, 512)) {
            throw new IllegalArgumentException(spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bH(_ OeR#\u001d'T1NeM OeO L0X6IeQ,P,I YeI*\u001dq\r|\u000b"));
         }
      } else {
         if (this.spr_u201C_ > 140737488355328L) {
            return -1;
         }

         if (sprzrc.spr_u2533__uFE3B_/* $VF was: spr┳︻ */(abyte, 32768)) {
            throw new IllegalArgumentException(
               sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "E\u0003f\u0014n\u0004+\u0019mVi\u001f\u007f\u0005+\u0006n\u0004+\u0004n\u0007~\u0013x\u0002+\u001ab\u001bb\u0002n\u0012+\u0002dV9@9G?B"
               )
            );
         }
      }

      if (i) {
         this.spr_u252A__uFE34_/* $VF was: spr┪︴ */(this.spr_u2022_, abyte1);
         abyte1 = null;
      }

      sprswc sprswc;
      if (abyte1 != null) {
         byte[] abyte5 = abyte1 = this.spr_u222B__uFE3B_/* $VF was: spr∫︻ */(abyte1, this.spr_u201D_);
         sprswc = this;
         this.spr_u232D__uFE3B_/* $VF was: spr⌭︻ */(abyte5, this.spr_u203C_, this.spr_u2026_);
      } else {
         byte[] abyte3 = new byte[this.spr_u201D_];
         boolean flag = true;
         abyte1 = abyte3;
         sprswc = this;
      }

      byte[] abyte4 = new byte[sprswc.spr_u2026_.length];
      boolean flag1 = true;
      byte[] abyte2 = abyte4;
      int l = 0;
      boolean flag2 = true;
      this.spr_u00B6_.spr_u2510_/* $VF was: spr┐ */(true, new sprnld(this.spr_u2507__uFE34_/* $VF was: spr┇︴ */(this.spr_u203C_)));

      for (int j = 0; l < abyte.length / abyte2.length; l = j) {
         this.spr_u21C7__uFE3B_/* $VF was: spr⇇︻ */(this.spr_u2026_);
         this.spr_u00B6_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, abyte2, 0);
         int k = abyte.length - j * abyte2.length > abyte2.length ? abyte2.length : abyte.length - j * this.spr_u2026_.length;
         int i1 = j;
         int j1 = abyte2.length;
         j++;
         System.arraycopy(abyte2, 0, abyte, i1 * j1, k);
      }

      this.spr_u232D__uFE3B_/* $VF was: spr⌭︻ */(abyte1, this.spr_u203C_, this.spr_u2026_);
      this.spr_u201C_++;
      return abyte.length * 8;
   }

   public byte[] spr_u2507__uFE34_/* $VF was: spr┇︴ */(byte[] abyte) {
      if (this.spr_u00A9_) {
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

   private void spr_u252A__uFE34_(com.spire.presentation.packages.sprbe arg0, byte[] arg1) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprbe)(arg0)).spr_u2557_();
      byte[] recoveredValue1 = com.spire.presentation.packages.sprzra.spr_u2339__u2021_((byte[])(recoveredValue0), (byte[])(arg1));
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = this.spr_u201D_;
      byte[] recoveredValue4 = this.spr_u222B__uFE3B_((byte[])(recoveredValue1), (int)(recoveredValue3));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = this.spr_u203C_;
      byte[] recoveredValue7 = this.spr_u2026_;
      this.spr_u232D__uFE3B_((byte[])(recoveredValue4), (byte[])(recoveredValue6), (byte[])(recoveredValue7));
      this.spr_u201C_ = 1L;
      return;
   }

   private /* synthetic */ void spr_u232D__uFE3B_(byte[] arg0, byte[] arg1, byte[] arg2) {
        byte[] byArray = new byte[arg0.length];
        sprswc sprswc2 = this;
        byte[] byArray2 = new byte[sprswc2.spr_u00B6_.spr_u257C_()];
        int n = 0;
        int n2 = sprswc2.spr_u00B6_.spr_u257C_();
        sprswc2.spr_u00B6_.spr_u2510_(true, (sprt)new sprnld(this.spr_u2507__uFE34_(arg1)));
        int n3 = n;
        while (n3 * n2 < arg0.length) {
            sprswc sprswc3 = this;
            sprswc3.spr_u21C7__uFE3B_(arg2);
            sprswc3.spr_u00B6_.spr_u2543_(arg2, 0, byArray2, 0);
            int n4 = byArray.length - n * n2 > n2 ? n2 : byArray.length - n * n2;
            System.arraycopy(byArray2, 0, byArray, n++ * n2, n4);
            n3 = n;
        }
        this.spr_uFE3B__uFE3B_(byArray, arg0, byArray, 0);
        System.arraycopy(byArray, 0, arg1, 0, arg1.length);
        System.arraycopy(byArray, arg1.length, arg2, 0, arg2.length);
    }

   private boolean spr_u2156__uFE34_(com.spire.presentation.packages.sprff arg0) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprff)(arg0)).spr_u2589_();
      java.lang.String recoveredValue1 = "O3X\u0013o\u0013";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprpsh.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      boolean recoveredValue3 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprff)(arg0)).spr_u2589_();
         java.lang.String recoveredValue5 = "\u0011y\u0000|";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         boolean recoveredValue7 = ((java.lang.String)(recoveredValue4)).equals((java.lang.Object)(recoveredValue6));
         if (!((recoveredValue7 ? 1 : 0) == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

   private int spr_u253D__uFE3B_(com.spire.presentation.packages.sprff arg0, int arg1) {
      boolean recoveredValue0 = this.spr_u2156__uFE34_((com.spire.presentation.packages.sprff)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprff)(arg0)).spr_u2589_();
         java.lang.String recoveredValue2 = "7N%";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprpsh.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue1)).equals((java.lang.Object)(recoveredValue3));
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return (int)(arg1);
         }
         return (int)(-1);
      } else {
         if (!(arg1 != 168)) {
            return (int)(112);
         }
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprff)(arg0)).spr_u2589_();
         java.lang.String recoveredValue6 = "7N%";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprpsh.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         boolean recoveredValue8 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue7));
         if (!((recoveredValue8 ? 1 : 0) == 0)) {
            return (int)(arg1);
         }
         return (int)(-1);
      }
   }

   private void spr_u257E__uFE34_(byte[] arg0, byte[] arg1, byte[] arg2) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprzra.spr_u2584__u201D_((byte[])(arg0), (byte[])(arg1), (byte[])(arg2));
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u201D_;
      byte[] recoveredValue3 = this.spr_u222B__uFE3B_((byte[])(recoveredValue1), (int)(recoveredValue2));
      byte[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprff recoveredValue5 = this.spr_u00B6_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprff)(recoveredValue5)).spr_u257C_();
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = this.spr_u00AE_;
      int recoveredValue9 = (recoveredValue8 + 7);
      int recoveredValue10 = (recoveredValue9 / 8);
      byte[] recoveredValue11 = new byte[recoveredValue10];
      this.spr_u203C_ = recoveredValue11;
      byte[] recoveredValue12 = new byte[recoveredValue7];
      this.spr_u2026_ = recoveredValue12;
      byte[] recoveredValue13 = this.spr_u203C_;
      byte[] recoveredValue14 = this.spr_u2026_;
      this.spr_u232D__uFE3B_((byte[])(recoveredValue4), (byte[])(recoveredValue13), (byte[])(recoveredValue14));
      this.spr_u201C_ = 1L;
      return;
   }

   private byte[] spr_u222B__uFE3B_(byte[] arg0, int arg1) {
      com.spire.presentation.packages.sprff recoveredValue0 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00B6_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprff)(recoveredValue0)).spr_u257C_();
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
      int recoveredValue16 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00AE_;
      int recoveredValue17 = (recoveredValue16 / 8);
      int recoveredValue18 = (recoveredValue17 + recoveredValue2);
      byte[] recoveredValue19 = new byte[recoveredValue18];
      byte[] recoveredValue20 = recoveredValue19;
      byte[] recoveredValue21 = new byte[recoveredValue2];
      byte[] recoveredValue22 = recoveredValue21;
      byte[] recoveredValue23 = new byte[recoveredValue2];
      byte[] recoveredValue24 = recoveredValue23;
      int recoveredValue25 = 0;
      int recoveredValue26 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00AE_;
      int recoveredValue27 = (recoveredValue26 / 8);
      byte[] recoveredValue28 = new byte[recoveredValue27];
      byte[] recoveredValue29 = recoveredValue28;
      byte[] recoveredValue30 = com.spire.presentation.packages.sprswc.spr_u2019_;
      int recoveredValue31 = recoveredValue29.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue30), (int)(0), (java.lang.Object)(recoveredValue29), (int)(0), (int)(recoveredValue31));
      int recoveredValue32 = (int)(recoveredValue25);
      int recoveredValue33 = (int)(recoveredValue25);
      looprecoveredValue34: while (true) {
         int recoveredValue35 = (recoveredValue33 * recoveredValue2);
         int recoveredValue36 = (recoveredValue35 * 8);
         int recoveredValue37 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00AE_;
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
            int recoveredValue45 = (arg1 / 2);
            byte[] recoveredValue46 = new byte[recoveredValue45];
            byte[] recoveredValue47 = recoveredValue46;
            int recoveredValue48 = 0;
            com.spire.presentation.packages.sprff recoveredValue49 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprnld recoveredValue52 = new com.spire.presentation.packages.sprnld((byte[])((((com.spire.presentation.packages.sprswc)(this)).spr_u2507__uFE34_((byte[])(recoveredValue29)))));
            ((com.spire.presentation.packages.sprff)(recoveredValue49)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue52));
            int recoveredValue53 = (int)(recoveredValue48);
            int recoveredValue54 = (int)(0);
            looprecoveredValue55: while (true) {
               int recoveredValue56 = (recoveredValue54 * recoveredValue2);
               int recoveredValue57 = recoveredValue47.length;
               if (recoveredValue56 >= recoveredValue57) {
                  return (byte[])(recoveredValue47);
               } else {
                  com.spire.presentation.packages.sprff recoveredValue58 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00B6_;
                  int recoveredValue59 = ((com.spire.presentation.packages.sprff)(recoveredValue58)).spr_u2543_((byte[])(recoveredValue41), (int)(0), (byte[])(recoveredValue41), (int)(0));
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
      com.spire.presentation.packages.sprff recoveredValue0 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00B6_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprff)(recoveredValue0)).spr_u257C_();
      int recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = new byte[recoveredValue1];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg3.length;
      int recoveredValue6 = (recoveredValue5 / recoveredValue2);
      int recoveredValue7 = recoveredValue6;
      byte[] recoveredValue8 = new byte[recoveredValue2];
      byte[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprff recoveredValue10 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00B6_;
      com.spire.presentation.packages.sprnld recoveredValue13 = new com.spire.presentation.packages.sprnld((byte[])((((com.spire.presentation.packages.sprswc)(this)).spr_u2507__uFE34_((byte[])(arg1)))));
      ((com.spire.presentation.packages.sprff)(recoveredValue10)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue13));
      com.spire.presentation.packages.sprff recoveredValue14 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00B6_;
      int recoveredValue15 = ((com.spire.presentation.packages.sprff)(recoveredValue14)).spr_u2543_((byte[])(arg2), (int)(0), (byte[])(recoveredValue4), (int)(0));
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
            com.spire.presentation.packages.sprff recoveredValue22 = ((com.spire.presentation.packages.sprswc)(this)).spr_u00B6_;
            int recoveredValue23 = recoveredValue17 + (1);
            int recoveredValue24 = ((com.spire.presentation.packages.sprff)(recoveredValue22)).spr_u2543_((byte[])(recoveredValue9), (int)(0), (byte[])(recoveredValue4), (int)(0));
            int recoveredValue25 = (int)(recoveredValue23);
            int recoveredValue26 = (int)(recoveredValue23);
            recoveredValue17 = recoveredValue25;
            recoveredValue18 = recoveredValue26;
            continue looprecoveredValue19;
         }
      }
   }
}
