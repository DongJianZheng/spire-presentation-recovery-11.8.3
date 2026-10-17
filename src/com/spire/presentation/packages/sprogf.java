package com.spire.presentation.packages;

public class sprogf {
   private int spr_uFEFF__u2014_;
   private sprgf spr_u00AC_;
   private int spr_uFE3B_;
   private byte[] spr_u203B_;
   private int spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_;
   private spraze spr_u2021_;
   private int spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private long spr_u203C_;
   private byte[] spr_u201D_;
   private long spr_u2031_;

   public int spr_u2539__u203B_/* $VF was: spr┹※ */(int i) {
      int j = 1;

      byte b0;
      for (byte b1 = b0 = 2; b1 < i; b1 = b0) {
         j++;
         b0 <<= 1;
      }

      return j;
   }

   public byte[] spr_u2555__u203B_/* $VF was: spr╕※ */() {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(this.spr_u2031_ & 255L);
      abyte[1] = (byte)(this.spr_u2031_ >> 8 & 255L);
      abyte[2] = (byte)(this.spr_u2031_ >> 16 & 255L);
      abyte[3] = (byte)(this.spr_u2031_ >> 24 & 255L);
      abyte[4] = (byte)(this.spr_u2031_ >> 32 & 255L);
      abyte[5] = (byte)(this.spr_u2031_ >> 40 & 255L);
      abyte[6] = (byte)(this.spr_u2031_ >> 48 & 255L);
      abyte[7] = (byte)(this.spr_u2031_ >> 56 & 255L);
      abyte[8] = (byte)(this.spr_u203C_ & 255L);
      abyte[9] = (byte)(this.spr_u203C_ >> 8 & 255L);
      abyte[10] = (byte)(this.spr_u203C_ >> 16 & 255L);
      abyte[11] = (byte)(this.spr_u203C_ >> 24 & 255L);
      abyte[12] = (byte)(this.spr_u203C_ >> 32 & 255L);
      abyte[13] = (byte)(this.spr_u203C_ >> 40 & 255L);
      abyte[14] = (byte)(this.spr_u203C_ >> 48 & 255L);
      abyte[15] = (byte)(this.spr_u203C_ >> 56 & 255L);
      return abyte;
   }

   @Override
   public String toString() {
      String s = new StringBuilder().insert(0, "").append(this.spr_u203C_).append("  ").toString();
      int[] aint1 = new int[9];
      boolean flag = true;
      int[] aint = this.spr_u244A__u2042_/* $VF was: spr⑊⁂ */();
      byte[][] abyte = new byte[5][this.spr_u2019_];
      abyte = this.spr_u2013__u203B_/* $VF was: spr–※ */();

      int i;
      for (int j = i = 0; j < 9; j = i) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(aint[i]);
         i++;
         s = stringbuilder.append(" ").toString();
      }

      for (int k = i = 0; k < 5; k = i) {
         StringBuilder stringbuilder1 = new StringBuilder().insert(0, s).append(new String(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(abyte[i])));
         i++;
         s = stringbuilder1.append(" ").toString();
      }

      return s;
   }

   public sprogf(sprgf sprgf, byte[][] abyte, int[] aint) {
      this.spr_u00AC_ = sprgf;
      this.spr_u2021_ = new spraze(this.spr_u00AC_);
      this.spr_uFEFF__u2014_ = aint[0];
      this.spr_u00AE_ = aint[1];
      this.spr_u00A9_ = aint[2];
      this.spr_uFE3B_ = aint[3];
      this.spr_u2046_ = aint[4];
      this.spr_u00B6_ = aint[5];
      this.spr_u2018_ = aint[6];
      this.spr_u2020_ = aint[7];
      this.spr_u00A7_ = aint[8];
      this.spr_u2019_ = this.spr_u00AC_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u2022_ = (1 << this.spr_u2020_) - 1;
      this.spr_u2122_ = (int)Math.ceil((double)(this.spr_u2019_ << 3) / this.spr_u2020_);
      this.spr_u203B_ = abyte[0];
      this.spr_u201D_ = abyte[1];
      this.spr_u201C_ = abyte[2];
      this.spr_u2026_ = abyte[3];
      this.spr_u2031_ = abyte[4][0] & 0xFF
         | (long)(abyte[4][1] & 0xFF) << 8
         | (long)(abyte[4][2] & 0xFF) << 16
         | (long)(abyte[4][3] & 0xFF) << 24
         | (long)(abyte[4][4] & 0xFF) << 32
         | (long)(abyte[4][5] & 0xFF) << 40
         | (long)(abyte[4][6] & 0xFF) << 48
         | (long)(abyte[4][7] & 0xFF) << 56;
      this.spr_u203C_ = abyte[4][8] & 0xFF
         | (long)(abyte[4][9] & 0xFF) << 8
         | (long)(abyte[4][10] & 0xFF) << 16
         | (long)(abyte[4][11] & 0xFF) << 24
         | (long)(abyte[4][12] & 0xFF) << 32
         | (long)(abyte[4][13] & 0xFF) << 40
         | (long)(abyte[4][14] & 0xFF) << 48
         | (long)(abyte[4][15] & 0xFF) << 56;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3;
      int l1 = 4 << 4 ^ 1;
      int i2 = 3 << 3 ^ 3 ^ 5;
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

   public void spr_u252B__u2042_/* $VF was: spr┫⁂ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte5 = new byte[this.spr_u2019_];
      boolean flag1 = true;
      this.spr_u201C_ = abyte5;
      this.spr_u00AC_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      abyte5 = new byte[this.spr_u00AC_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      flag1 = true;
      this.spr_u201C_ = abyte5;
      this.spr_u00AC_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201C_, 0);
      byte[] abyte4 = new byte[this.spr_u2019_];
      boolean flag3 = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(this.spr_u201C_, 0, abyte2, 0, this.spr_u2019_);
      int i = 0;
      int j = 0;
      int k = this.spr_u2539__u203B_/* $VF was: spr┹※ */((this.spr_u2122_ << this.spr_u2020_) + 1);
      if (8 % this.spr_u2020_ == 0) {
         int l = 8 / this.spr_u2020_;

         int i1;
         int j1;
         for (int i10 = i1 = 0; i10 < this.spr_u2019_; i10 = ++i1) {
            for (int j6 = j1 = 0; j6 < l; j6 = j1) {
               j += abyte2[i1] & this.spr_u2022_;
               byte b0 = (byte)(abyte2[i1] >>> this.spr_u2020_);
               j1++;
               abyte2[i1] = b0;
            }
         }

         this.spr_u00A7_ = (this.spr_u2122_ << this.spr_u2020_) - j;
         i = this.spr_u00A7_;

         for (int k6 = i1 = 0; k6 < k; k6 = i1 += this.spr_u2020_) {
            j += i & this.spr_u2022_;
            i >>>= this.spr_u2020_;
         }
      } else if (this.spr_u2020_ < 8) {
         int l3 = 0;
         int k1 = this.spr_u2019_ / this.spr_u2020_;

         int l1;
         for (int l6 = l1 = 0; l6 < k1; l6 = ++l1) {
            long l2 = 0L;

            int i2;
            for (int i7 = i2 = 0; i7 < this.spr_u2020_; i7 = ++i2) {
               int j10 = (abyte2[l3] & 255) << (i2 << 3);
               l3++;
               l2 ^= j10;
            }

            for (int j7 = i2 = 0; j7 < 8; j7 = i2) {
               j += (int)(l2 & this.spr_u2022_);
               i2++;
               l2 >>>= this.spr_u2020_;
            }
         }

         k1 = this.spr_u2019_ % this.spr_u2020_;
         long i3 = 0L;

         for (int k7 = l1 = 0; k7 < k1; k7 = ++l1) {
            int j9 = (abyte2[l3] & 255) << (l1 << 3);
            l3++;
            i3 ^= j9;
         }

         k1 <<= 3;

         for (int l7 = l1 = 0; l7 < k1; l7 = l1 += this.spr_u2020_) {
            j += (int)(i3 & this.spr_u2022_);
            i3 >>>= this.spr_u2020_;
         }

         this.spr_u00A7_ = (this.spr_u2122_ << this.spr_u2020_) - j;
         i = this.spr_u00A7_;

         for (int i8 = l1 = 0; i8 < k; i8 = l1 += this.spr_u2020_) {
            j += i & this.spr_u2022_;
            i >>>= this.spr_u2020_;
         }
      } else if (this.spr_u2020_ < 57) {
         int i4;
         for (int j8 = i4 = 0; j8 <= (this.spr_u2019_ << 3) - this.spr_u2020_; j8 = i4) {
            int j4 = i4 >>> 3;
            int i5 = i4 % 8;
            int l4 = (i4 += this.spr_u2020_) + 7 >>> 3;
            long j3 = 0L;
            int j2 = 0;

            int k2;
            for (int k8 = k2 = j4; k8 < l4; k8 = ++k2) {
               int k9 = (abyte2[k2] & 255) << (j2 << 3);
               j2++;
               j3 ^= k9;
            }

            j3 >>>= i5;
            j = (int)(j + (j3 & this.spr_u2022_));
         }

         int k4;
         if ((k4 = i4 >>> 3) < this.spr_u2019_) {
            int j5 = i4 % 8;
            long k3 = 0L;
            int k5 = 0;

            int l5;
            for (int l8 = l5 = k4; l8 < this.spr_u2019_; l8 = ++l5) {
               int l9 = (abyte2[l5] & 255) << (k5 << 3);
               k5++;
               k3 ^= l9;
            }

            k3 >>>= j5;
            j = (int)(j + (k3 & this.spr_u2022_));
         }

         this.spr_u00A7_ = (this.spr_u2122_ << this.spr_u2020_) - j;
         i = this.spr_u00A7_;

         int i6;
         for (int i9 = i6 = 0; i9 < k; i9 = i6 += this.spr_u2020_) {
            j += i & this.spr_u2022_;
            i >>>= this.spr_u2020_;
         }
      }

      this.spr_u00B6_ = this.spr_u2122_ + (int)Math.ceil((double)k / this.spr_u2020_);
      this.spr_u2046_ = (int)Math.ceil((double)(this.spr_u00B6_ + j) / (1 << this.spr_u2018_));
      byte[] abyte7 = new byte[this.spr_u00B6_ * this.spr_u2019_];
      boolean flag4 = true;
      this.spr_u2026_ = abyte7;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u00AE_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2031_ = 0L;
      this.spr_uFE3B_ = 0;
      byte[] abyte6 = new byte[this.spr_u2019_];
      boolean flag2 = true;
      this.spr_u203B_ = abyte6;
      byte[] abyte3 = new byte[this.spr_u2019_];
      boolean flag = true;
      this.spr_u201D_ = abyte3;
      System.arraycopy(abyte, 0, this.spr_u201D_, 0, this.spr_u2019_);
   }

   public byte[][] spr_u2013__u203B_/* $VF was: spr–※ */() {
      byte[][] abyte = new byte[5][this.spr_u2019_];
      abyte[0] = this.spr_u203B_;
      abyte[1] = this.spr_u201D_;
      abyte[2] = this.spr_u201C_;
      abyte[3] = this.spr_u2026_;
      abyte[4] = this.spr_u2555__u203B_/* $VF was: spr╕※ */();
      return abyte;
   }

   public sprogf(sprgf sprgf, int i, int j) {
      this.spr_u00AC_ = sprgf;
      this.spr_u2021_ = new spraze(this.spr_u00AC_);
      this.spr_u2019_ = this.spr_u00AC_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u2020_ = i;
      this.spr_u2018_ = j;
      this.spr_u2022_ = (1 << i) - 1;
      this.spr_u2122_ = (int)Math.ceil((double)(this.spr_u2019_ << 3) / i);
   }

   public byte[] spr_u257E__u2042_/* $VF was: spr╾⁂ */() {
      return this.spr_u2026_;
   }

   public int[] spr_u244A__u2042_/* $VF was: spr⑊⁂ */() {
      int[] aint1 = new int[9];
      boolean flag = true;
      int[] aint = aint1;
      aint[0] = this.spr_uFEFF__u2014_;
      aint[1] = this.spr_u00AE_;
      aint[2] = this.spr_u00A9_;
      aint[3] = this.spr_uFE3B_;
      aint[4] = this.spr_u2046_;
      aint[5] = this.spr_u00B6_;
      aint[6] = this.spr_u2018_;
      aint[7] = this.spr_u2020_;
      aint[8] = this.spr_u00A7_;
      return aint;
   }

   public boolean spr_u215D__u2042_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2046_;
         if (recoveredValue2 >= recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
            int recoveredValue6 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00B6_;
            if (recoveredValue5 >= recoveredValue6) {
               int recoveredValue7 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
               int recoveredValue8 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00B6_;
               if (recoveredValue7 != recoveredValue8) {
                  int recoveredValue9 = recoveredValue1 + (1);
                  int recoveredValue10 = (int)(recoveredValue9);
                  int recoveredValue11 = (int)(recoveredValue9);
                  recoveredValue1 = recoveredValue10;
                  recoveredValue2 = recoveredValue11;
                  continue looprecoveredValue3;
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               this.spr_u2507__u2042_();
               int recoveredValue12 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
               int recoveredValue13 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00B6_;
               if (recoveredValue12 != recoveredValue13) {
                  int recoveredValue14 = recoveredValue1 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue1 = recoveredValue15;
                  recoveredValue2 = recoveredValue16;
                  continue looprecoveredValue3;
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private void spr_u2507__u2042_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
      int recoveredValue1 = (8 % recoveredValue0);
      if (recoveredValue1 != 0) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
         if (recoveredValue2 >= 8) {
            int recoveredValue3 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
            if (recoveredValue3 >= 57) {
               return;
            } else {
               long recoveredValue4 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_;
               int recoveredValue5 = (recoveredValue4 > 0L ? 1 : recoveredValue4 == 0L ? 0 : -1);
               if (recoveredValue5 != 0) {
                  long recoveredValue6 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_;
                  int recoveredValue7 = (recoveredValue6 > 0L ? 1 : recoveredValue6 == 0L ? 0 : -1);
                  joinrecoveredValue8: {
            if (recoveredValue7 <= 0) {
                     
                     break joinrecoveredValue8;
                  } else {
                     com.spire.presentation.packages.sprgf recoveredValue10 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
                     byte[] recoveredValue11 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                     byte[] recoveredValue12 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                     int recoveredValue13 = recoveredValue12.length;
                     ((com.spire.presentation.packages.sprgf)(recoveredValue10)).spr_u2449_((byte[])(recoveredValue11), (int)(0), (int)(recoveredValue13));
                     com.spire.presentation.packages.sprgf recoveredValue14 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
                     int recoveredValue15 = ((com.spire.presentation.packages.sprgf)(recoveredValue14)).spr_u2522__uFEFF__u2014_();
                     byte[] recoveredValue16 = new byte[recoveredValue15];
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue16;
                     com.spire.presentation.packages.sprgf recoveredValue17 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
                     byte[] recoveredValue18 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                     int recoveredValue19 = ((com.spire.presentation.packages.sprgf)(recoveredValue17)).spr_u257E_((byte[])(recoveredValue18), (int)(0));
                     long recoveredValue20 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_;
                     long recoveredValue21 = (recoveredValue20 - 1L);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_ = recoveredValue21;
                     
                     break joinrecoveredValue8;
                  }
                  }
                  long recoveredValue23 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_;
                  int recoveredValue24 = (recoveredValue23 > 0L ? 1 : recoveredValue23 == 0L ? 0 : -1);
                  joinrecoveredValue25: {
            if (recoveredValue24 != 0) {
                     
                     break joinrecoveredValue25;
                  } else {
                     byte[] recoveredValue27 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                     byte[] recoveredValue28 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                     int recoveredValue29 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                     int recoveredValue30 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                     int recoveredValue31 = (recoveredValue29 * recoveredValue30);
                     int recoveredValue32 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue27), (int)(0), (java.lang.Object)(recoveredValue28), (int)(recoveredValue31), (int)(recoveredValue32));
                     int recoveredValue33 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                     int recoveredValue34 = (recoveredValue33 + 1);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue34;
                     
                     break joinrecoveredValue25;
                  }
                  }
                  return;
               } else {
                  ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = 0L;
                  ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_ = 0;
                  int recoveredValue36 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_;
                  int recoveredValue37 = (recoveredValue36 % 8);
                  int recoveredValue38 = recoveredValue37;
                  int recoveredValue39 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_;
                  int recoveredValue40 = (recoveredValue39 >>> 3);
                  int recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                  if (recoveredValue40 >= recoveredValue42) {
                     int recoveredValue43 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
                     int recoveredValue44 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
                     int recoveredValue45 = (recoveredValue43 & recoveredValue44);
                     long recoveredValue46 = (long)(recoveredValue45);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_ = recoveredValue46;
                     int recoveredValue47 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
                     int recoveredValue48 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                     int recoveredValue49 = (recoveredValue47 >>> recoveredValue48);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_ = recoveredValue49;
                     com.spire.presentation.packages.spraze recoveredValue50 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2021_;
                     byte[] recoveredValue51 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201D_;
                     byte[] recoveredValue52 = ((com.spire.presentation.packages.spraze)(recoveredValue50)).spr_u250A__u203B_((byte[])(recoveredValue51));
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue52;
                     long recoveredValue53 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_;
                     int recoveredValue54 = (recoveredValue53 > 0L ? 1 : recoveredValue53 == 0L ? 0 : -1);
                     joinrecoveredValue55: {
               if (recoveredValue54 != 0) {
                        
                        break joinrecoveredValue55;
                     } else {
                        byte[] recoveredValue57 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                        byte[] recoveredValue58 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                        int recoveredValue59 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                        int recoveredValue60 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                        int recoveredValue61 = (recoveredValue59 * recoveredValue60);
                        int recoveredValue62 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue57), (int)(0), (java.lang.Object)(recoveredValue58), (int)(recoveredValue61), (int)(recoveredValue62));
                        int recoveredValue63 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                        int recoveredValue64 = (recoveredValue63 + 1);
                        ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue64;
                        
                        break joinrecoveredValue55;
                     }
                     }
                     return;
                  } else {
                     int recoveredValue66 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_;
                     int recoveredValue67 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                     int recoveredValue68 = (recoveredValue67 << 3);
                     int recoveredValue69 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                     int recoveredValue70 = (recoveredValue68 - recoveredValue69);
                     int recoveredValue86;
                     joinrecoveredValue71: {
               if (recoveredValue66 > recoveredValue70) {
                        int recoveredValue72 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                        int recoveredValue73 = recoveredValue72;
                        int recoveredValue74 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_;
                        int recoveredValue75 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                        int recoveredValue76 = (recoveredValue74 + recoveredValue75);
                        ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_ = recoveredValue76;
                        recoveredValue86 = (int)(recoveredValue73);
                        break joinrecoveredValue71;
                     } else {
                        int recoveredValue78 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_;
                        int recoveredValue79 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                        int recoveredValue80 = (recoveredValue78 + recoveredValue79);
                        ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_ = recoveredValue80;
                        int recoveredValue81 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFE3B_;
                        int recoveredValue82 = (recoveredValue81 + 7);
                        int recoveredValue83 = (recoveredValue82 >>> 3);
                        int recoveredValue84 = recoveredValue83;
                        recoveredValue86 = (int)(recoveredValue84);
                        break joinrecoveredValue71;
                     }
                     }
                     int recoveredValue87 = recoveredValue41;
                     int recoveredValue88 = (int)(recoveredValue87);
                     int recoveredValue89 = (int)(recoveredValue87);
                     looprecoveredValue90: while (true) {
                        if (recoveredValue89 >= recoveredValue86) {
                           long recoveredValue91 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                           long recoveredValue92 = (recoveredValue91 >>> recoveredValue38);
                           ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue92;
                           long recoveredValue93 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                           int recoveredValue94 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
                           long recoveredValue95 = (long)(recoveredValue94);
                           long recoveredValue96 = (recoveredValue93 & recoveredValue95);
                           ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_ = recoveredValue96;
                           com.spire.presentation.packages.spraze recoveredValue97 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2021_;
                           byte[] recoveredValue98 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201D_;
                           byte[] recoveredValue99 = ((com.spire.presentation.packages.spraze)(recoveredValue97)).spr_u250A__u203B_((byte[])(recoveredValue98));
                           ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue99;
                           long recoveredValue100 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2031_;
                           int recoveredValue101 = (recoveredValue100 > 0L ? 1 : recoveredValue100 == 0L ? 0 : -1);
                           joinrecoveredValue102: {
                     if (recoveredValue101 != 0) {
                              
                              break joinrecoveredValue102;
                           } else {
                              byte[] recoveredValue104 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                              byte[] recoveredValue105 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                              int recoveredValue106 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                              int recoveredValue107 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                              int recoveredValue108 = (recoveredValue106 * recoveredValue107);
                              int recoveredValue109 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue104), (int)(0), (java.lang.Object)(recoveredValue105), (int)(recoveredValue108), (int)(recoveredValue109));
                              int recoveredValue110 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                              int recoveredValue111 = (recoveredValue110 + 1);
                              ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue111;
                              
                              break joinrecoveredValue102;
                           }
                           }
                           return;
                        } else {
                           long recoveredValue113 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                           byte[] recoveredValue114 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201C_;
                           byte recoveredValue115 = recoveredValue114[recoveredValue88];
                           int recoveredValue116 = (recoveredValue115 & 255);
                           int recoveredValue117 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
                           int recoveredValue118 = (recoveredValue117 << 3);
                           int recoveredValue119 = (recoveredValue116 << recoveredValue118);
                           long recoveredValue120 = (long)(recoveredValue119);
                           long recoveredValue121 = (recoveredValue113 ^ recoveredValue120);
                           ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue121;
                           int recoveredValue122 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
                           int recoveredValue123 = recoveredValue88 + (1);
                           int recoveredValue124 = (recoveredValue122 + 1);
                           ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_ = recoveredValue124;
                           int recoveredValue125 = (int)(recoveredValue123);
                           int recoveredValue126 = (int)(recoveredValue123);
                           recoveredValue88 = recoveredValue125;
                           recoveredValue89 = recoveredValue126;
                           continue looprecoveredValue90;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue127 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
            if (recoveredValue127 != 0) {
               int recoveredValue128 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
               joinrecoveredValue129: {
         if (recoveredValue128 <= 0) {
                  
                  break joinrecoveredValue129;
               } else {
                  com.spire.presentation.packages.sprgf recoveredValue131 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
                  byte[] recoveredValue132 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                  byte[] recoveredValue133 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                  int recoveredValue134 = recoveredValue133.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue131)).spr_u2449_((byte[])(recoveredValue132), (int)(0), (int)(recoveredValue134));
                  com.spire.presentation.packages.sprgf recoveredValue135 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
                  int recoveredValue136 = ((com.spire.presentation.packages.sprgf)(recoveredValue135)).spr_u2522__uFEFF__u2014_();
                  byte[] recoveredValue137 = new byte[recoveredValue136];
                  ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue137;
                  com.spire.presentation.packages.sprgf recoveredValue138 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
                  byte[] recoveredValue139 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                  int recoveredValue140 = ((com.spire.presentation.packages.sprgf)(recoveredValue138)).spr_u257E_((byte[])(recoveredValue139), (int)(0));
                  int recoveredValue141 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
                  int recoveredValue142 = (recoveredValue141 - 1);
                  ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue142;
                  
                  break joinrecoveredValue129;
               }
               }
               int recoveredValue144 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
               if (!(recoveredValue144 != 0)) {
                  byte[] recoveredValue145 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                  byte[] recoveredValue146 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                  int recoveredValue147 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                  int recoveredValue148 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                  int recoveredValue149 = (recoveredValue147 * recoveredValue148);
                  int recoveredValue150 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue145), (int)(0), (java.lang.Object)(recoveredValue146), (int)(recoveredValue149), (int)(recoveredValue150));
                  long recoveredValue151 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                  int recoveredValue152 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                  long recoveredValue153 = (recoveredValue151 >>> recoveredValue152);
                  ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue153;
                  int recoveredValue154 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                  int recoveredValue155 = (recoveredValue154 + 1);
                  ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue155;
                  return;
               }
               return;
            } else {
               int recoveredValue156 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
               int recoveredValue157 = (recoveredValue156 % 8);
               if (recoveredValue157 != 0) {
                  int recoveredValue158 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                  int recoveredValue159 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2122_;
                  joinrecoveredValue160: {
            if (recoveredValue158 != recoveredValue159) {
                     
                     break joinrecoveredValue160;
                  } else {
                     int recoveredValue162 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
                     long recoveredValue163 = (long)(recoveredValue162);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue163;
                     
                     break joinrecoveredValue160;
                  }
                  }
                  long recoveredValue165 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                  int recoveredValue166 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
                  long recoveredValue167 = (long)(recoveredValue166);
                  long recoveredValue168 = (recoveredValue165 & recoveredValue167);
                  int recoveredValue169 = (int)(recoveredValue168);
                  ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue169;
                  com.spire.presentation.packages.spraze recoveredValue170 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2021_;
                  byte[] recoveredValue171 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201D_;
                  byte[] recoveredValue172 = ((com.spire.presentation.packages.spraze)(recoveredValue170)).spr_u250A__u203B_((byte[])(recoveredValue171));
                  ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue172;
                  int recoveredValue173 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
                  if (!(recoveredValue173 != 0)) {
                     byte[] recoveredValue174 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                     byte[] recoveredValue175 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                     int recoveredValue176 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                     int recoveredValue177 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                     int recoveredValue178 = (recoveredValue176 * recoveredValue177);
                     int recoveredValue179 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue174), (int)(0), (java.lang.Object)(recoveredValue175), (int)(recoveredValue178), (int)(recoveredValue179));
                     long recoveredValue180 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                     int recoveredValue181 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                     long recoveredValue182 = (recoveredValue180 >>> recoveredValue181);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue182;
                     int recoveredValue183 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                     int recoveredValue184 = (recoveredValue183 + 1);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue184;
                     return;
                  }
                  return;
               } else {
                  int recoveredValue185 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
                  int recoveredValue186 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                  if (recoveredValue185 >= recoveredValue186) {
                     int recoveredValue187 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                     int recoveredValue188 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2122_;
                     joinrecoveredValue189: {
               if (recoveredValue187 != recoveredValue188) {
                        
                        break joinrecoveredValue189;
                     } else {
                        int recoveredValue191 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
                        long recoveredValue192 = (long)(recoveredValue191);
                        ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue192;
                        
                        break joinrecoveredValue189;
                     }
                     }
                     long recoveredValue194 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                     int recoveredValue195 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
                     long recoveredValue196 = (long)(recoveredValue195);
                     long recoveredValue197 = (recoveredValue194 & recoveredValue196);
                     int recoveredValue198 = (int)(recoveredValue197);
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue198;
                     com.spire.presentation.packages.spraze recoveredValue199 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2021_;
                     byte[] recoveredValue200 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201D_;
                     byte[] recoveredValue201 = ((com.spire.presentation.packages.spraze)(recoveredValue199)).spr_u250A__u203B_((byte[])(recoveredValue200));
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue201;
                     int recoveredValue202 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
                     if (!(recoveredValue202 != 0)) {
                        byte[] recoveredValue203 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                        byte[] recoveredValue204 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                        int recoveredValue205 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                        int recoveredValue206 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                        int recoveredValue207 = (recoveredValue205 * recoveredValue206);
                        int recoveredValue208 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue203), (int)(0), (java.lang.Object)(recoveredValue204), (int)(recoveredValue207), (int)(recoveredValue208));
                        long recoveredValue209 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                        int recoveredValue210 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                        long recoveredValue211 = (recoveredValue209 >>> recoveredValue210);
                        ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue211;
                        int recoveredValue212 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                        int recoveredValue213 = (recoveredValue212 + 1);
                        ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue213;
                        return;
                     }
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = 0L;
                     int recoveredValue214 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                     int recoveredValue215 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                     int recoveredValue216 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                     int recoveredValue217 = (recoveredValue215 / recoveredValue216);
                     int recoveredValue218 = (recoveredValue217 << 3);
                     if (recoveredValue214 >= recoveredValue218) {
                        int recoveredValue219 = 0;
                        int recoveredValue220 = (int)(recoveredValue219);
                        int recoveredValue221 = (int)(0);
                        looprecoveredValue222: while (true) {
                           int recoveredValue223 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                           int recoveredValue224 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                           int recoveredValue225 = (recoveredValue223 % recoveredValue224);
                           if (recoveredValue221 >= recoveredValue225) {
                              int recoveredValue226 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                              int recoveredValue227 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2122_;
                              joinrecoveredValue228: {
                        if (recoveredValue226 != recoveredValue227) {
                                 
                                 break joinrecoveredValue228;
                              } else {
                                 int recoveredValue230 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
                                 long recoveredValue231 = (long)(recoveredValue230);
                                 ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue231;
                                 
                                 break joinrecoveredValue228;
                              }
                              }
                              long recoveredValue233 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                              int recoveredValue234 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
                              long recoveredValue235 = (long)(recoveredValue234);
                              long recoveredValue236 = (recoveredValue233 & recoveredValue235);
                              int recoveredValue237 = (int)(recoveredValue236);
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue237;
                              com.spire.presentation.packages.spraze recoveredValue238 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2021_;
                              byte[] recoveredValue239 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201D_;
                              byte[] recoveredValue240 = ((com.spire.presentation.packages.spraze)(recoveredValue238)).spr_u250A__u203B_((byte[])(recoveredValue239));
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue240;
                              int recoveredValue241 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
                              if (!(recoveredValue241 != 0)) {
                                 byte[] recoveredValue242 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                                 byte[] recoveredValue243 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                                 int recoveredValue244 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                                 int recoveredValue245 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                                 int recoveredValue246 = (recoveredValue244 * recoveredValue245);
                                 int recoveredValue247 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue242), (int)(0), (java.lang.Object)(recoveredValue243), (int)(recoveredValue246), (int)(recoveredValue247));
                                 long recoveredValue248 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                                 int recoveredValue249 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                                 long recoveredValue250 = (recoveredValue248 >>> recoveredValue249);
                                 ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue250;
                                 int recoveredValue251 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                                 int recoveredValue252 = (recoveredValue251 + 1);
                                 ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue252;
                                 return;
                              }
                              return;
                           } else {
                              long recoveredValue253 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                              byte[] recoveredValue254 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201C_;
                              int recoveredValue255 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
                              byte recoveredValue256 = recoveredValue254[recoveredValue255];
                              int recoveredValue257 = (recoveredValue256 & 255);
                              int recoveredValue258 = (recoveredValue220 << 3);
                              int recoveredValue259 = (recoveredValue257 << recoveredValue258);
                              long recoveredValue260 = (long)(recoveredValue259);
                              long recoveredValue261 = (recoveredValue253 ^ recoveredValue260);
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue261;
                              int recoveredValue262 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
                              int recoveredValue263 = recoveredValue220 + (1);
                              int recoveredValue264 = (recoveredValue262 + 1);
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_ = recoveredValue264;
                              int recoveredValue265 = (int)(recoveredValue263);
                              int recoveredValue266 = (int)(recoveredValue263);
                              recoveredValue220 = recoveredValue265;
                              recoveredValue221 = recoveredValue266;
                              continue looprecoveredValue222;
                           }
                        }
                     } else {
                        int recoveredValue267 = 0;
                        int recoveredValue268 = (int)(recoveredValue267);
                        int recoveredValue269 = (int)(0);
                        looprecoveredValue270: while (true) {
                           int recoveredValue271 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                           if (recoveredValue269 >= recoveredValue271) {
                              int recoveredValue272 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                              int recoveredValue273 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2122_;
                              joinrecoveredValue274: {
                        if (recoveredValue272 != recoveredValue273) {
                                 
                                 break joinrecoveredValue274;
                              } else {
                                 int recoveredValue276 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
                                 long recoveredValue277 = (long)(recoveredValue276);
                                 ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue277;
                                 
                                 break joinrecoveredValue274;
                              }
                              }
                              long recoveredValue279 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                              int recoveredValue280 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
                              long recoveredValue281 = (long)(recoveredValue280);
                              long recoveredValue282 = (recoveredValue279 & recoveredValue281);
                              int recoveredValue283 = (int)(recoveredValue282);
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue283;
                              com.spire.presentation.packages.spraze recoveredValue284 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2021_;
                              byte[] recoveredValue285 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201D_;
                              byte[] recoveredValue286 = ((com.spire.presentation.packages.spraze)(recoveredValue284)).spr_u250A__u203B_((byte[])(recoveredValue285));
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue286;
                              int recoveredValue287 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
                              if (!(recoveredValue287 != 0)) {
                                 byte[] recoveredValue288 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
                                 byte[] recoveredValue289 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
                                 int recoveredValue290 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                                 int recoveredValue291 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                                 int recoveredValue292 = (recoveredValue290 * recoveredValue291);
                                 int recoveredValue293 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue288), (int)(0), (java.lang.Object)(recoveredValue289), (int)(recoveredValue292), (int)(recoveredValue293));
                                 long recoveredValue294 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                                 int recoveredValue295 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
                                 long recoveredValue296 = (recoveredValue294 >>> recoveredValue295);
                                 ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue296;
                                 int recoveredValue297 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
                                 int recoveredValue298 = (recoveredValue297 + 1);
                                 ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue298;
                                 return;
                              }
                              return;
                           } else {
                              long recoveredValue299 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_;
                              byte[] recoveredValue300 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201C_;
                              int recoveredValue301 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
                              byte recoveredValue302 = recoveredValue300[recoveredValue301];
                              int recoveredValue303 = (recoveredValue302 & 255);
                              int recoveredValue304 = (recoveredValue268 << 3);
                              int recoveredValue305 = (recoveredValue303 << recoveredValue304);
                              long recoveredValue306 = (long)(recoveredValue305);
                              long recoveredValue307 = (recoveredValue299 ^ recoveredValue306);
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u203C_ = recoveredValue307;
                              int recoveredValue308 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
                              int recoveredValue309 = recoveredValue268 + (1);
                              int recoveredValue310 = (recoveredValue308 + 1);
                              ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_ = recoveredValue310;
                              int recoveredValue311 = (int)(recoveredValue309);
                              int recoveredValue312 = (int)(recoveredValue309);
                              recoveredValue268 = recoveredValue311;
                              recoveredValue269 = recoveredValue312;
                              continue looprecoveredValue270;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue313 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
         joinrecoveredValue314: {
   if (recoveredValue313 != 0) {
            int recoveredValue315 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
            joinrecoveredValue316: {
      if (recoveredValue315 <= 0) {
               
               break joinrecoveredValue316;
            } else {
               com.spire.presentation.packages.sprgf recoveredValue318 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
               byte[] recoveredValue319 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
               byte[] recoveredValue320 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
               int recoveredValue321 = recoveredValue320.length;
               ((com.spire.presentation.packages.sprgf)(recoveredValue318)).spr_u2449_((byte[])(recoveredValue319), (int)(0), (int)(recoveredValue321));
               com.spire.presentation.packages.sprgf recoveredValue322 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
               int recoveredValue323 = ((com.spire.presentation.packages.sprgf)(recoveredValue322)).spr_u2522__uFEFF__u2014_();
               byte[] recoveredValue324 = new byte[recoveredValue323];
               ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue324;
               com.spire.presentation.packages.sprgf recoveredValue325 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AC_;
               byte[] recoveredValue326 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
               int recoveredValue327 = ((com.spire.presentation.packages.sprgf)(recoveredValue325)).spr_u257E_((byte[])(recoveredValue326), (int)(0));
               int recoveredValue328 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
               int recoveredValue329 = (recoveredValue328 - 1);
               ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue329;
               
               break joinrecoveredValue316;
            }
            }
            
            break joinrecoveredValue314;
         } else {
            com.spire.presentation.packages.spraze recoveredValue332 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2021_;
            byte[] recoveredValue333 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201D_;
            byte[] recoveredValue334 = ((com.spire.presentation.packages.spraze)(recoveredValue332)).spr_u250A__u203B_((byte[])(recoveredValue333));
            ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_ = recoveredValue334;
            int recoveredValue335 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
            int recoveredValue336 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
            if (recoveredValue335 >= recoveredValue336) {
               int recoveredValue337 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
               int recoveredValue338 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
               int recoveredValue339 = (recoveredValue337 & recoveredValue338);
               ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue339;
               int recoveredValue340 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_;
               int recoveredValue341 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
               int recoveredValue342 = (recoveredValue340 >>> recoveredValue341);
               ((com.spire.presentation.packages.sprogf)(this)).spr_u00A7_ = recoveredValue342;
               
               break joinrecoveredValue314;
            } else {
               byte[] recoveredValue344 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201C_;
               int recoveredValue345 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
               byte recoveredValue346 = recoveredValue344[recoveredValue345];
               int recoveredValue347 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2022_;
               int recoveredValue348 = (recoveredValue346 & recoveredValue347);
               ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_ = recoveredValue348;
               byte[] recoveredValue349 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201C_;
               int recoveredValue350 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
               byte[] recoveredValue351 = ((com.spire.presentation.packages.sprogf)(this)).spr_u201C_;
               int recoveredValue352 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
               byte recoveredValue353 = recoveredValue351[recoveredValue352];
               int recoveredValue354 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
               int recoveredValue355 = (recoveredValue353 >>> recoveredValue354);
               byte recoveredValue356 = (byte)(recoveredValue355);
               recoveredValue349[recoveredValue350] = recoveredValue356;
               
               break joinrecoveredValue314;
            }
         }
         }
         int recoveredValue358 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00AE_;
         if (recoveredValue358 != 0) {
            return;
         } else {
            byte[] recoveredValue359 = ((com.spire.presentation.packages.sprogf)(this)).spr_u203B_;
            byte[] recoveredValue360 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2026_;
            int recoveredValue361 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
            int recoveredValue362 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
            int recoveredValue363 = (recoveredValue361 * recoveredValue362);
            int recoveredValue364 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2019_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue359), (int)(0), (java.lang.Object)(recoveredValue360), (int)(recoveredValue363), (int)(recoveredValue364));
            int recoveredValue365 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
            int recoveredValue366 = (recoveredValue365 + 1);
            ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_ = recoveredValue366;
            int recoveredValue367 = ((com.spire.presentation.packages.sprogf)(this)).spr_uFEFF__u2014_;
            int recoveredValue368 = ((com.spire.presentation.packages.sprogf)(this)).spr_u2020_;
            int recoveredValue369 = (8 / recoveredValue368);
            int recoveredValue370 = (recoveredValue367 % recoveredValue369);
            if (!(recoveredValue370 != 0)) {
               int recoveredValue371 = ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_;
               int recoveredValue372 = (recoveredValue371 + 1);
               ((com.spire.presentation.packages.sprogf)(this)).spr_u00A9_ = recoveredValue372;
               return;
            }
            return;
         }
      }
   }
}
