package com.spire.presentation.packages;

public class sprqdd implements sprwd {
   public int[] spr_u2021_;
   private byte[] spr_u2022_;
   public static final byte[] spr_u00AE_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("fVsOmJ#\u001f5\u0003aWwK#E"));
   public static final byte[] spr_u00A9_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("8W-N3K}\u001co\u0002?V)J}D"));
   private static final int spr_u2019_ = 16;
   private boolean spr_u00B6_;
   public static final int spr_u201C_ = 20;
   public int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_ = 0;
   public int[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public long spr_u2156_/* $VF was: spr⅖ */(long i) {
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(i);
   }

   @Override
   public long spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(long i) {
      long j;
      if (i >= 0L) {
         for (long l = j = 0L; l < i; l = ++j) {
            this.spr_u203C_ = this.spr_u203C_ + 1 & 63;
            if (this.spr_u203C_ == 0) {
               this.spr_u2018__uFE3C_/* $VF was: spr‘︼ */();
            }
         }
      } else {
         for (long k = j = 0L; k > i; k = --j) {
            if (this.spr_u203C_ == 0) {
               this.spr_u2030__uFE3C_/* $VF was: spr‰︼ */();
            }

            this.spr_u203C_ = this.spr_u203C_ - 1 & 63;
         }
      }

      this.spr_u2507__uFE3C_/* $VF was: spr┇︼ */(this.spr_u2022_);
      return i;
   }

   public void spr_u2507__uFE3C_/* $VF was: spr┇︼ */(byte[] abyte) {
      spr_u2109__uFE3C_/* $VF was: spr℉︼ */(this.spr_u2018_, this.spr_u2021_, this.spr_u201D_);
      sprtsa.spr_u2440__u201D_/* $VF was: spr⑀” */(this.spr_u201D_, abyte, 0);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!(sprt instanceof sprnjd)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0014A4[}_<]<B8[8].\u000f0Z.[}F3L1Z9J}N3\u000f\u0014y"))
               .toString()
         );
      }

      sprnjd sprnjd;
      byte[] abyte;
      if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()) != null && abyte.length == this.spr_u00AE__uFE3C_/* $VF was: spr®︼ */()) {
         sprt sprtx;
         sprqdd sprqdd;
         if ((sprtx = sprnjd.spr_u25D1_/* $VF was: spr◑ */()) == null) {
            if (!this.spr_u00B6_) {
               throw new IllegalStateException(
                  new StringBuilder()
                     .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
                     .append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#efWSOqOnKwKq\u000e`Om\u000emAw\u000eaK#@vBo\u000eeAq\u000eeGq]w\u000ej@jZjOoGpOwGl@"))
                     .toString()
               );
            }

            sprqdd = this;
            this.spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(null, abyte);
         } else {
            if (!(sprtx instanceof sprnld)) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
                     .append(
                        sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "}f3F)\u000f-N/N0J)J/\\}B(\\)\u000f>@3[<F3\u000f<\u000f\u0016J$\u007f<]<B8[8]}\u00072]}A(C1\u000f;@/\u000f/JpF3F)\u0006"
                        )
                     )
                     .toString()
               );
            }

            this.spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(((sprnld)sprtx).spr_u2447_/* $VF was: spr⑇ */(), abyte);
            sprqdd = this;
         }

         sprqdd.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u00B6_ = true;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\\f_vGqKp\u000efVbMwBz\u000e"))
               .append(this.spr_u00AE__uFE3C_/* $VF was: spr®︼ */())
               .append(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("}M$[8\\}@;\u000f\u0014y"))
               .toString()
         );
      }
   }

   public long spr_u322D__u20DF__uFE3B_/* $VF was: spr㈭⃟︻ */() {
      return (long)this.spr_u2021_[9] << 32 | this.spr_u2021_[8] & 4294967295L;
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      if (this.spr_u257B__uFE3B_/* $VF was: spr╻︻ */()) {
         throw new sprifd(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c]\u00193\u000eaWwK#BjCjZ#^f\\#gU\u0015#mkOmIf\u000eJx"));
      }

      byte b0 = (byte)(this.spr_u2022_[this.spr_u203C_] ^ i);
      this.spr_u203C_ = this.spr_u203C_ + 1 & 63;
      if (this.spr_u203C_ == 0) {
         this.spr_u2018__uFE3C_/* $VF was: spr‘︼ */();
         this.spr_u2507__uFE3C_/* $VF was: spr┇︼ */(this.spr_u2022_);
      }

      return b0;
   }

   public void spr_u246B__uFE3C_/* $VF was: spr⑫︼ */() {
      this.spr_u2021_[8] = this.spr_u2021_[9] = 0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = 0;
      this.spr_u2579__uFE3B_/* $VF was: spr╹︻ */();
      this.spr_u246B__uFE3C_/* $VF was: spr⑫︼ */();
      this.spr_u2507__uFE3C_/* $VF was: spr┇︼ */(this.spr_u2022_);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String s = sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("|<C.No\u001f");
      if (this.spr_u2018_ != 20) {
         s = new StringBuilder().insert(0, s).append("/").append(this.spr_u2018_).toString();
      }

      return s;
   }

   public static void spr_u2109__uFE3C_/* $VF was: spr℉︼ */(int i, int[] aint, int[] aint1) {
      if (aint.length != 16) {
         throw new IllegalArgumentException();
      }

      if (aint1.length != 16) {
         throw new IllegalArgumentException();
      }

      if (i % 2 != 0) {
         throw new IllegalArgumentException(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("`vCaKq\u000elH#\\l[mJp\u000en[pZ#Lf\u000efXf@"));
      }

      int j = aint[0];
      int k = aint[1];
      int l = aint[2];
      int i1 = aint[3];
      int j1 = aint[4];
      int k1 = aint[5];
      int l1 = aint[6];
      int i2 = aint[7];
      int j2 = aint[8];
      int k2 = aint[9];
      int l2 = aint[10];
      int i3 = aint[11];
      int j3 = aint[12];
      int k3 = aint[13];
      int l3 = aint[14];
      int i4 = aint[15];

      int j4;
      for (int k7 = j4 = i; k7 > 0; k7 = j4) {
         int j5 = j1 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(j + j3, 7);
         int i6 = j2 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(j5 + j, 9);
         int l6 = j3 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(i6 + j5, 13);
         j ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(l6 + i6, 18);
         int j6 = k2 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(k1 + k, 7);
         int i7 = k3 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(j6 + k1, 9);
         int k4 = k ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(i7 + j6, 13);
         k1 ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(k4 + i7, 18);
         int j7 = l3 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(l2 + l1, 7);
         int l4 = l ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(j7 + l2, 9);
         int k5 = l1 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(l4 + j7, 13);
         l2 ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(k5 + l4, 18);
         int i5 = i1 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(i4 + i3, 7);
         int l5 = i2 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(i5 + i4, 9);
         int k6 = i3 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(l5 + i5, 13);
         i4 ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(k6 + l5, 18);
         k = k4 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(j + i5, 7);
         l = l4 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(k + j, 9);
         i1 = i5 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(l + k, 13);
         j ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(i1 + l, 18);
         l1 = k5 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(k1 + j5, 7);
         i2 = l5 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(l1 + k1, 9);
         j1 = j5 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(i2 + l1, 13);
         k1 ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(j1 + i2, 18);
         i3 = k6 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(l2 + j6, 7);
         j2 = i6 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(i3 + l2, 9);
         k2 = j6 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(j2 + i3, 13);
         l2 ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(k2 + j2, 18);
         j3 = l6 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(i4 + j7, 7);
         k3 = i7 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(j3 + i4, 9);
         l3 = j7 ^ spr_u00A9__u06E9_/* $VF was: spr©۩ */(k3 + j3, 13);
         int l7 = l3 + k3;
         j4 -= 2;
         i4 ^= spr_u00A9__u06E9_/* $VF was: spr©۩ */(l7, 18);
      }

      aint1[0] = j + aint[0];
      aint1[1] = k + aint[1];
      aint1[2] = l + aint[2];
      aint1[3] = i1 + aint[3];
      aint1[4] = j1 + aint[4];
      aint1[5] = k1 + aint[5];
      aint1[6] = l1 + aint[6];
      aint1[7] = i2 + aint[7];
      aint1[8] = j2 + aint[8];
      aint1[9] = k2 + aint[9];
      aint1[10] = l2 + aint[10];
      aint1[11] = i3 + aint[11];
      aint1[12] = j3 + aint[12];
      aint1[13] = k3 + aint[13];
      aint1[14] = l3 + aint[14];
      aint1[15] = i4 + aint[15];
   }

   public void spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(byte[] abyte, byte[] abyte1) {
      if (abyte != null) {
         if (abyte.length != 16 && abyte.length != 32) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
                  .append(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("}]8^(F/J.\u000fl\u001de\u000f?F)\u000f2]}\u001dh\u0019}M4[}D8V"))
                  .toString()
            );
         }

         this.spr_u2021_[1] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, 0);
         this.spr_u2021_[2] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, 4);
         this.spr_u2021_[3] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, 8);
         this.spr_u2021_[4] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, 12);
         byte[] abyte2;
         byte b0;
         sprqdd sprqdd;
         if (abyte.length == 32) {
            abyte2 = spr_u00A9_;
            b0 = 16;
            sprqdd = this;
         } else {
            abyte2 = spr_u00AE_;
            b0 = 0;
            sprqdd = this;
         }

         sprqdd.spr_u2021_[11] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, b0);
         this.spr_u2021_[12] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, b0 + 4);
         this.spr_u2021_[13] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, b0 + 8);
         this.spr_u2021_[14] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, b0 + 12);
         this.spr_u2021_[0] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte2, 0);
         this.spr_u2021_[5] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte2, 4);
         this.spr_u2021_[10] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte2, 8);
         this.spr_u2021_[15] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte2, 12);
      }

      this.spr_u2021_[6] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte1, 0);
      this.spr_u2021_[7] = sprtsa.spr_u2503__u201D_/* $VF was: spr┃” */(abyte1, 4);
   }

   public int spr_u00AE__uFE3C_/* $VF was: spr®︼ */() {
      return 8;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u322D__u20DF__uFE3B_/* $VF was: spr㈭⃟︻ */() * 64L + this.spr_u203C_;
   }

   public void spr_u2018__uFE3C_/* $VF was: spr‘︼ */() {
      if (++this.spr_u2021_[8] == 0) {
         this.spr_u2021_[9]++;
      }
   }

   public sprqdd() {
      this(20);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (!this.spr_u00B6_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#@lZ#GmGwGbBj]fJ")).toString()
         );
      }

      if (i + j > abyte.length) {
         throw new sprjkd(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("4A-Z)\u000f?Z;I8]}[2@}\\5@/["));
      }

      if (k + j > abyte1.length) {
         throw new spreid(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("AvZs[w\u000ea[eHf\\#ZlA#]kAqZ"));
      }

      if (this.spr_u2021__uFE3C_/* $VF was: spr‡︼ */(j)) {
         throw new sprifd(
            sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0003\u0018m\u000f?V)J}C4B4[}_8]}f\u000b\u000f*@(C9\u000f?J}J%L8J9J9\u0014}l5N3H8\u000f\u0014y")
         );
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = ++l) {
         abyte1[l + k] = (byte)(this.spr_u2022_[this.spr_u203C_] ^ abyte[l + i]);
         this.spr_u203C_ = this.spr_u203C_ + 1 & 63;
         if (this.spr_u203C_ == 0) {
            this.spr_u2018__uFE3C_/* $VF was: spr‘︼ */();
            this.spr_u2507__uFE3C_/* $VF was: spr┇︼ */(this.spr_u2022_);
         }
      }

      return j;
   }

   public void spr_u2030__uFE3C_/* $VF was: spr‰︼ */() {
      if (this.spr_u2021_[8] == 0 && this.spr_u2021_[9] == 0) {
         throw new IllegalStateException(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("bZwKn^w\u000ewA#\\fJvMf\u000e`Av@wKq\u000esOpZ#Tf\\l\u0000"));
      }

      if (--this.spr_u2021_[8] == -1) {
         this.spr_u2021_[9]--;
      }
   }

   public sprqdd(int i) {
      int[] aint1 = new int[16];
      boolean flag2 = true;
      this.spr_u2021_ = aint1;
      int[] aint = new int[16];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      byte[] abyte = new byte[64];
      boolean flag = true;
      this.spr_u2022_ = abyte;
      this.spr_u00B6_ = false;
      if (i > 0 && (i & 1) == 0) {
         this.spr_u2018_ = i;
      } else {
         throw new IllegalArgumentException(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("z]2Z3K.\b}B(\\)\u000f?J}N}_2\\4[4Y8\u0003}J+J3\u000f3Z0M8]"));
      }
   }

   public static int spr_u00A9__u06E9_/* $VF was: spr©۩ */(int i, int j) {
      return i << j | i >>> -j;
   }

   private void spr_u2579__uFE3B_() {
      this.spr_u2031_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u2026_ = 0;
      return;
   }

   private boolean spr_u2021__uFE3C_(int arg0) {
      int recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = (recoveredValue0 + arg0);
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = this.spr_u2031_;
      if (recoveredValue2 >= arg0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = this.spr_u2031_;
         if (recoveredValue3 < 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue4 = this.spr_u2020_;
            int recoveredValue5 = (recoveredValue4 + 1);
            this.spr_u2020_ = recoveredValue5;
            if (recoveredValue5 != 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue6 = this.spr_u2026_;
               int recoveredValue7 = (recoveredValue6 + 1);
               this.spr_u2026_ = recoveredValue7;
               int recoveredValue8 = (recoveredValue7 & 32);
               if (recoveredValue8 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private boolean spr_u257B__uFE3B_() {
      int recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = (recoveredValue0 + 1);
      this.spr_u2031_ = recoveredValue1;
      if (recoveredValue1 != 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue2 = this.spr_u2020_;
         int recoveredValue3 = (recoveredValue2 + 1);
         this.spr_u2020_ = recoveredValue3;
         if (recoveredValue3 != 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue4 = this.spr_u2026_;
            int recoveredValue5 = (recoveredValue4 + 1);
            this.spr_u2026_ = recoveredValue5;
            int recoveredValue6 = (recoveredValue5 & 32);
            if (recoveredValue6 == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }
}
