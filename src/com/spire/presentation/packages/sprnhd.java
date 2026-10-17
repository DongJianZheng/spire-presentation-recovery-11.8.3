package com.spire.presentation.packages;

public class sprnhd implements sprff {
   private static final int[] spr_u00B6_;
   private int[] spr_u201C_;
   private static final int spr_u2018_ = 16;
   private static final int[] spr_u2020_;
   private boolean spr_u2026_;
   private int[] spr_u203C_;
   private boolean spr_u201D_;
   private int[] spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("z2Q6Q2Z");
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   static {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 0;
      spr_u00B6_ = aint;
      aint = new int[17];
      flag = true;
      aint[0] = 128;
      aint[1] = 27;
      aint[2] = 54;
      aint[3] = 108;
      aint[4] = 216;
      aint[5] = 171;
      aint[6] = 77;
      aint[7] = 154;
      aint[8] = 47;
      aint[9] = 94;
      aint[10] = 188;
      aint[11] = 99;
      aint[12] = 198;
      aint[13] = 151;
      aint[14] = 53;
      aint[15] = 106;
      aint[16] = 212;
      spr_u2020_ = aint;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{|ds~{v2bs`s\u007fwfw`2bsaawv2f}2\\}wyw}|2{|{f2?2"))
               .append(sprt.getClass().getName())
               .toString()
         );
      }

      this.spr_u201D_ = (boolean)i;
      this.spr_u2026_ = true;
      sprnld sprnld = (sprnld)sprt;
      this.spr_u2501__u2022_/* $VF was: spr━• */(sprnld.spr_u2447_/* $VF was: spr⑇ */());
   }

   public sprnhd() {
      int[] aint2 = new int[4];
      boolean flag2 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[4];
      boolean flag1 = true;
      this.spr_u201C_ = aint1;
      int[] aint = new int[4];
      boolean flag = true;
      this.spr_u203C_ = aint;
      this.spr_u2026_ = false;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (!this.spr_u2026_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}Z2@}]3])]<X4G8P")).toString()
         );
      } else if (i + 16 > abyte.length) {
         throw new sprjkd(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("{|bgf2pgttw`2f}}2az}`f"));
      } else if (j + 16 > abyte1.length) {
         throw new spreid(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[(@-A)\u0014?A;R8F}@2[}G5[/@"));
      } else {
         return this.spr_u201D_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }

       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           sprnhd sprnhd2 = this;
           sprnhd2.spr_u201C_[0] = this.spr_u2582__uFE3B_(arg0, 0);
           sprnhd sprnhd3 = this;
           sprnhd2.spr_u201C_[1] = sprnhd3.spr_u2582__uFE3B_(arg0, 4);
           sprnhd3.spr_u201C_[2] = this.spr_u2582__uFE3B_(arg0, 8);
           sprnhd2.spr_u201C_[3] = this.spr_u2582__uFE3B_(arg0, 12);
       }

   
       private /* synthetic */ int spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
           int n;
           sprnhd sprnhd2 = this;
           sprnhd2.spr_u2031_[0] = this.spr_u2582__uFE3B_(arg0, arg1);
           sprnhd sprnhd3 = this;
           sprnhd2.spr_u2031_[1] = sprnhd3.spr_u2582__uFE3B_(arg0, arg1 + 4);
           sprnhd3.spr_u2031_[2] = this.spr_u2582__uFE3B_(arg0, arg1 + 8);
           sprnhd2.spr_u2031_[3] = this.spr_u2582__uFE3B_(arg0, arg1 + 12);
           System.arraycopy(sprnhd2.spr_u201C_, 0, this.spr_u203C_, 0, this.spr_u201C_.length);
           sprnhd sprnhd4 = this;
           sprnhd4.spr_u251F__uFE3C_(sprnhd4.spr_u203C_, spr_u00B6_);
           int n2 = n = 16;
           while (n2 > 0) {
               sprnhd sprnhd5 = this;
               sprnhd sprnhd6 = this;
               sprnhd5.spr_u251F__uFE3C_(sprnhd5.spr_u2031_, sprnhd6.spr_u203C_);
               sprnhd6.spr_u2031_[0] = sprnhd6.spr_u2031_[0] ^ spr_u2020_[n];
               sprnhd5.spr_u2157__uFE3C_(sprnhd5.spr_u2031_);
               sprnhd5.spr_u2529__uFE3C_(sprnhd5.spr_u2031_);
               sprnhd5.spr_u2586__uFE3C_(sprnhd5.spr_u2031_);
               n2 = --n;
           }
           sprnhd sprnhd7 = this;
           sprnhd sprnhd8 = this;
           sprnhd7.spr_u251F__uFE3C_(sprnhd7.spr_u2031_, sprnhd8.spr_u203C_);
           sprnhd8.spr_u2031_[0] = sprnhd8.spr_u2031_[0] ^ spr_u2020_[n];
           sprnhd7.spr_u2509__uFE3C_(sprnhd7.spr_u2031_[0], arg2, arg3);
           sprnhd7.spr_u2509__uFE3C_(sprnhd7.spr_u2031_[1], arg2, arg3 + 4);
           sprnhd7.spr_u2509__uFE3C_(sprnhd7.spr_u2031_[2], arg2, arg3 + 8);
           sprnhd7.spr_u2509__uFE3C_(sprnhd7.spr_u2031_[3], arg2, arg3 + 12);
           return 16;
       }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprnhd sprnhd2 = this;
           sprnhd2.spr_u2031_[0] = this.spr_u2582__uFE3B_((byte[])byArray, (int)n);
           sprnhd sprnhd3 = this;
           sprnhd2.spr_u2031_[1] = sprnhd3.spr_u2582__uFE3B_((byte[])byArray, (int)(n + 4));
           sprnhd3.spr_u2031_[2] = this.spr_u2582__uFE3B_((byte[])byArray, (int)(n + 8));
           sprnhd2.spr_u2031_[3] = this.spr_u2582__uFE3B_((byte[])byArray, (int)(n + 12));
           int n4 = n3 = 0;
           while (n4 < 16) {
               sprnhd sprnhd4 = this;
               sprnhd4.spr_u2031_[0] = sprnhd4.spr_u2031_[0] ^ spr_u2020_[n3];
               sprnhd sprnhd5 = this;
               sprnhd5.spr_u251F__uFE3C_(sprnhd4.spr_u2031_, sprnhd5.spr_u201C_);
               sprnhd4.spr_u2157__uFE3C_(sprnhd4.spr_u2031_);
               sprnhd4.spr_u2529__uFE3C_(sprnhd4.spr_u2031_);
               sprnhd4.spr_u2586__uFE3C_(sprnhd4.spr_u2031_);
               n4 = ++n3;
           }
           sprnhd sprnhd6 = this;
           sprnhd6.spr_u2031_[0] = sprnhd6.spr_u2031_[0] ^ spr_u2020_[n3];
           sprnhd sprnhd7 = this;
           sprnhd7.spr_u251F__uFE3C_(sprnhd6.spr_u2031_, sprnhd7.spr_u201C_);
           sprnhd6.spr_u2509__uFE3C_(sprnhd6.spr_u2031_[0], (byte[])byArray2, (int)n2);
           sprnhd6.spr_u2509__uFE3C_(sprnhd6.spr_u2031_[1], (byte[])byArray2, (int)(n2 + 4));
           sprnhd6.spr_u2509__uFE3C_(sprnhd6.spr_u2031_[2], (byte[])byArray2, (int)(n2 + 8));
           sprnhd6.spr_u2509__uFE3C_(sprnhd6.spr_u2031_[3], (byte[])byArray2, (int)(n2 + 12));
           return 16;
       }

   
       private /* synthetic */ int spr_u2582__uFE3B_(byte[] arg0, int arg1) {
           return arg0[arg1] << 24 | (arg0[++arg1] & 0xFF) << 16 | (arg0[++arg1] & 0xFF) << 8 | arg0[++arg1] & 0xFF;
       }

       private /* synthetic */ void spr_u2157__uFE3C_(int[] nArray) {
           nArray[1] = this.spr_u00A9__u06E9_(nArray[1], 1);
           nArray[2] = this.spr_u00A9__u06E9_(nArray[2], 5);
           int[] v0 = nArray;
           v0[3] = this.spr_u00A9__u06E9_((int)v0[3], 2);
       }

   
       private /* synthetic */ void spr_u2509__uFE3C_(int arg0, byte[] arg1, int arg2) {
           byte[] byArray = arg1;
           byte[] byArray2 = arg1;
           byArray[arg2++] = (byte)(arg0 >>> 24);
           byArray2[arg2++] = (byte)(arg0 >>> 16);
           byArray[arg2++] = (byte)(arg0 >>> 8);
           byArray2[arg2] = (byte)arg0;
       }

       private /* synthetic */ void spr_u251F__uFE3C_(int[] nArray, int[] nArray2) {
           int n;
           int n2;
           int[] v0 = nArray;
           int[] nArray3 = nArray;
           int n3 = n2 = nArray[0] ^ v0[2];
           n2 = n3 ^ (this.spr_u00A9__u06E9_(n2, 8) ^ this.spr_u00A9__u06E9_(n3, 24));
           nArray3[1] = nArray3[1] ^ n2;
           v0[3] = v0[3] ^ n2;
           int n4 = n = 0;
           while (n4 < 4) {
               int[] v4 = nArray;
               int n5 = n;
               int n6 = v4[n5] ^ nArray2[n];
               v4[n5] = n6;
               n4 = ++n;
           }
           int[] v7 = nArray;
           int[] v8 = nArray;
           int n7 = n2 = v7[1] ^ v8[3];
           n2 = n7 ^ (this.spr_u00A9__u06E9_(n2, 8) ^ this.spr_u00A9__u06E9_(n7, 24));
           v8[0] = v8[0] ^ n2;
           v7[2] = v7[2] ^ n2;
       }

   
       private /* synthetic */ void spr_u2529__uFE3C_(int[] arg0) {
           int[] nArray = arg0;
           int[] nArray2 = arg0;
           int[] nArray3 = arg0;
           arg0[1] = arg0[1] ^ ~arg0[3] & ~arg0[2];
           nArray3[0] = nArray3[0] ^ arg0[2] & arg0[1];
           int n = arg0[3];
           nArray[3] = arg0[0];
           arg0[0] = n;
           nArray2[2] = nArray2[2] ^ (arg0[0] ^ arg0[1] ^ arg0[3]);
           nArray[1] = nArray[1] ^ ~arg0[3] & ~arg0[2];
           nArray2[0] = nArray2[0] ^ arg0[2] & arg0[1];
       }

       private /* synthetic */ void spr_u2586__uFE3C_(int[] nArray) {
           nArray[1] = this.spr_u00A9__u06E9_(nArray[1], 31);
           nArray[2] = this.spr_u00A9__u06E9_(nArray[2], 27);
           int[] v0 = nArray;
           v0[3] = this.spr_u00A9__u06E9_((int)v0[3], 30);
       }

   private /* synthetic */ int spr_u00A9__u06E9_(int value, int distance) {
      return value << distance | value >>> 32 - distance;
   }

}
