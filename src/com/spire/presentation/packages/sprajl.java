package com.spire.presentation.packages;

public class sprajl implements sprud {
   private int spr_u2022_;
   private sprtil spr_u00AE_;
   private static final int spr_u00A9_ = 32;
   private int spr_u2019_;
   private int spr_u00B6_;
   private final spriil spr_u201C_;
   private static final long spr_u2018_ = 4294967296L;
   private byte[] spr_u2020_ = null;
   public static final int spr_u2026_ = 65535;
   private byte[] spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   public sprajl(int i, byte[] abyte) {
      this(i, abyte, null, null, spriil.spr_u2020_);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u00AE_.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u00AE_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (i > abyte.length - j) {
         throw new sprwjl(sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r,\u0016)\u0017-B;\u0017?\u0004<\u0010y\u00166\ry\u00111\r+\u0016"));
      }

      if (this.spr_u2020_ == null) {
         byte[] abyte1 = new byte[this.spr_u00AE_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag = true;
         this.spr_u2020_ = abyte1;
         this.spr_u00AE_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2020_, 0);
      }

      if (this.spr_u00B6_ != 65535) {
         if (this.spr_u2019_ + j > this.spr_u00B6_) {
            throw new IllegalArgumentException(
               sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ">1\u00054\u00040Q(\u0014*\u00160\u0019d\u00187Q%\u0013+\u0007!Q0\u0019!Q \u0018#\u00147\u0005d\u001d!\u001f#\u0005,"
               )
            );
         }
      } else if (this.spr_u201D_ << 5 >= this.spr_u2587__u246B_/* $VF was: spr▇⑫ */()) {
         throw new IllegalArgumentException(
            sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("/8\u001a0\u000f,\u000fy\u000e<\f>\u00161B0\u0011yP\u0007QkB;\u000e6\u00012\u0011y\r?BjPy\u0000 \u0016<\u0011")
         );
      }

      int k;
      for (int l = k = 0; l < j; l = k) {
         if (this.spr_u2022_ >= 32) {
            sprtil sprtil;
            (sprtil = new sprtil(this.spr_u25A4__u246B_/* $VF was: spr▤⑫ */(), 32, this.spr_u2031_)).spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203C_, (byte)0);
            sprtil.spr_u257E_/* $VF was: spr╾ */(this.spr_u203C_, 0);
            this.spr_u2022_ = 0;
            this.spr_u2031_++;
            this.spr_u201D_++;
         }

         abyte[i + k] = this.spr_u203C_[this.spr_u2022_];
         this.spr_u2022_++;
         k++;
         this.spr_u2019_++;
      }

      return j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00AE_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_ = null;
      this.spr_u2022_ = 32;
      this.spr_u2019_ = 0;
      this.spr_u201D_ = 0L;
      this.spr_u2031_ = this.spr_u25A0__u246B_/* $VF was: spr■⑫ */();
   }

   public sprajl() {
      this(65535, spriil.spr_u2020_);
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      int k = this.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u00AE_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u00B6_;
   }

   public sprajl(int i, byte[] abyte, byte[] abyte1, byte[] abyte2, spriil spriil) {
      byte[] abyte3 = new byte[32];
      boolean flag = true;
      this.spr_u203C_ = abyte3;
      this.spr_u2022_ = 32;
      this.spr_u2019_ = 0;
      this.spr_u201D_ = 0L;
      if (i >= 1 && i <= 65535) {
         this.spr_u00B6_ = i;
         this.spr_u2031_ = this.spr_u25A0__u246B_/* $VF was: spr■⑫ */();
         this.spr_u201C_ = spriil;
         this.spr_u00AE_ = new sprtil(32, abyte, abyte1, abyte2, this.spr_u2031_, spriil);
      } else {
         throw new IllegalArgumentException(
            sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0006=\u0005:\u0001C<\u0002d\u0015-\u0016!\u00020Q(\u0014*\u00160\u0019d\u001c1\u00020Q&\u0014d\u0013!\u00053\u0014!\u001fd@d\u0010*\u0015dC\u001a@r\\u"
            )
         );
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b.\u0018)\u001cP!\u0011");
   }

   public sprajl(sprajl sprajl) {
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2022_ = 32;
      this.spr_u2019_ = 0;
      this.spr_u201D_ = 0L;
      this.spr_u00B6_ = sprajl.spr_u00B6_;
      this.spr_u00AE_ = new sprtil(sprajl.spr_u00AE_);
      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprajl.spr_u2020_);
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprajl.spr_u203C_);
      this.spr_u2022_ = sprajl.spr_u2022_;
      this.spr_u2019_ = sprajl.spr_u2019_;
      this.spr_u201D_ = sprajl.spr_u201D_;
      this.spr_u2031_ = sprajl.spr_u2031_;
      this.spr_u201C_ = sprajl.spr_u201C_;
   }

   public sprajl(int i, spriil spriil) {
      this(i, null, null, null, spriil);
   }

   public sprajl(int i) {
      this(i, spriil.spr_u2020_);
   }

   public long spr_u2587__u246B_/* $VF was: spr▇⑫ */() {
      return 137438953472L;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u00B6_);
   }

   private long spr_u25A0__u246B_() {
      return (long)this.spr_u00B6_ * 4294967296L;
   }

   private int spr_u25A4__u246B_() {
      int recoveredValue0 = this.spr_u00B6_;
      if (recoveredValue0 != 65535) {
         int recoveredValue1 = this.spr_u00B6_;
         int recoveredValue2 = this.spr_u2019_;
         int recoveredValue3 = (recoveredValue1 - recoveredValue2);
         int recoveredValue4 = java.lang.Math.min((int)(32), (int)(recoveredValue3));
         return (int)(recoveredValue4);
      } else {
         return (int)(32);
      }
   }
}
