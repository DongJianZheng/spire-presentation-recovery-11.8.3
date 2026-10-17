package com.spire.presentation.packages;

public abstract class sprhvk implements sprfr {
   public final sprvxk spr_u201C_;

   public long[] spr_u00A7_;
   public long spr_u2046_;
   public long spr_u2122_;
   public long spr_u2021_;
   public long[] spr_u2022_;
   public long spr_u00AE_;
   public long spr_u00A9_;
   public long spr_u2019_;
   public long spr_u00B6_;
   public long spr_u2018_;
   public long spr_u2020_;
   public long spr_u2026_;
   public long spr_u203C_;
   public long spr_u201D_;
   public long spr_u2031_;

   public void spr_u2507__u2449_/* $VF was: spr┇⑉ */() {
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(240L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(225L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(210L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(195L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(180L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(165L);
      this.spr_u00AE__u244A_/* $VF was: spr®⑊ */();
   }

   public void spr_u257E__u2449_/* $VF was: spr╾⑉ */(byte[] abyte, int i) {
      long[] along1 = new long[abyte.length >> 3];
      boolean flag = true;
      long[] along = along1;
      sprpxe.spr_u2543__u222C_/* $VF was: spr╃∬ */(abyte, 0, along, 0, along.length);
      int j = 0;
      int l = i;

      while (l >= sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u201C_)) {
         long j1 = this.spr_u2019_ ^ this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(along[j]);
         j++;
         this.spr_u2019_ = j1;
         this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
         l = i -= sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u201C_);
      }

      int k;
      for (int i1 = k = 0; i1 < i; i1 = k) {
         long k1 = abyte[(j << 3) + k] & 255L;
         int l1 = 7 - k << 3;
         k++;
         this.spr_u2019_ ^= k1 << l1;
      }

      this.spr_u2019_ ^= 128L << (7 - i << 3);
      this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
   }

   @Override
   public void spr_u2557__u2013_/* $VF was: spr╗– */(byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      this.spr_u2019_ = this.spr_u2022_[0];
      this.spr_u2021_ = this.spr_u2022_[1];
      this.spr_u00A9_ = this.spr_u203C_;
      this.spr_u2018_ = this.spr_u00B6_ = 0L;
      this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
      this.spr_u257E__u2449_/* $VF was: spr╾⑉ */(abyte, i);
      this.spr_u00B6_ ^= 1L;
      this.spr_u257E__u2449_/* $VF was: spr╾⑉ */(abyte1, j);
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u2019_), abyte2, 0);
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u2021_), abyte2, 8);
      long l = this.spr_u00A9_;
      long i1 = this.spr_u2018_;
      long j1 = this.spr_u00B6_;
      this.spr_u2520__u244A_/* $VF was: spr┠⑊ */(this.spr_u2031_, abyte2, 16);
      this.spr_u00A9_ = l;
      this.spr_u2018_ = i1;
      this.spr_u00B6_ = j1;
      this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u2019_), abyte2, k);
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u2021_), abyte2, k + 8);
   }

   @Override
   public void spr_u2523__u2013_/* $VF was: spr┣– */() {
      long[] along = new long[this.spr_u250E__u2449_/* $VF was: spr┎⑉ */(sprvxk.spr_u258C__u2449_/* $VF was: spr▌⑉ */(this.spr_u201C_).length)];
      boolean flag = true;
      this.spr_u2022_ = along;
      sprpxe.spr_u2543__u222C_/* $VF was: spr╃∬ */(sprvxk.spr_u258C__u2449_/* $VF was: spr▌⑉ */(this.spr_u201C_), 0, this.spr_u2022_, 0, this.spr_u2022_.length);
      this.spr_u2022_[0] = this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u2022_[0]);
      this.spr_u2022_[1] = this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u2022_[1]);
      along = new long[this.spr_u250E__u2449_/* $VF was: spr┎⑉ */(sprvxk.spr_u2440__u2449_/* $VF was: spr⑀⑉ */(this.spr_u201C_).length)];
      flag = true;
      this.spr_u00A7_ = along;
      sprpxe.spr_u2543__u222C_/* $VF was: spr╃∬ */(sprvxk.spr_u2440__u2449_/* $VF was: spr⑀⑉ */(this.spr_u201C_), 0, this.spr_u00A7_, 0, this.spr_u00A7_.length);
      this.spr_u00A7_[0] = this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u00A7_[0]);
      this.spr_u00A7_[1] = this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u00A7_[1]);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprhvk(sprvxk sprvxk) {
      this.spr_u201C_ = sprvxk;
      sprvxk.spr_u252F__u2449_/* $VF was: spr┯⑉ */(sprvxk, 64);
      sprvxk.spr_u2247__u2449_/* $VF was: spr≇⑉ */(sprvxk, sprvxk.spr_u25A2__u2449_/* $VF was: spr▢⑉ */(sprvxk) + 7 >> 3);
   }

   public void spr_u00AE__u244A_/* $VF was: spr®⑊ */() {
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(150L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(135L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(120L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(105L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(90L);
      this.spr_u2517__u2449_/* $VF was: spr┗⑉ */(75L);
   }

   public abstract void spr_u2538__u244A_/* $VF was: spr┸⑊ */();

   public long spr_u251D__u2449_/* $VF was: spr┝⑉ */(long i) {
      return this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 8L) & -72057589759737856L
         | this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 24L) & 71776119077928960L
         | this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 40L) & 280375465148160L
         | this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(i, 56L) & 1095216660735L;
   }

   public void spr_u2517__u2449_/* $VF was: spr┗⑉ */(long i) {
      this.spr_u00AE_ = this.spr_u2019_ ^ this.spr_u2021_ ^ this.spr_u00A9_ ^ this.spr_u2018_ ^ i ^ this.spr_u2021_ & (this.spr_u2019_ ^ this.spr_u00A9_ ^ this.spr_u00B6_ ^ i);
      this.spr_u2020_ = this.spr_u2019_ ^ this.spr_u00A9_ ^ this.spr_u2018_ ^ this.spr_u00B6_ ^ i ^ (this.spr_u2021_ ^ this.spr_u00A9_ ^ i) & (this.spr_u2021_ ^ this.spr_u2018_);
      this.spr_u2046_ = this.spr_u2021_ ^ this.spr_u00A9_ ^ this.spr_u00B6_ ^ i ^ this.spr_u2018_ & this.spr_u00B6_;
      this.spr_u2122_ = this.spr_u2019_ ^ this.spr_u2021_ ^ this.spr_u00A9_ ^ i ^ ~this.spr_u2019_ & (this.spr_u2018_ ^ this.spr_u00B6_);
      this.spr_u201D_ = this.spr_u2021_ ^ this.spr_u2018_ ^ this.spr_u00B6_ ^ (this.spr_u2019_ ^ this.spr_u00B6_) & this.spr_u2021_;
      this.spr_u2019_ = this.spr_u00AE_ ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u00AE_, 19L) ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u00AE_, 28L);
      this.spr_u2021_ = this.spr_u2020_ ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u2020_, 39L) ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u2020_, 61L);
      this.spr_u00A9_ = ~(this.spr_u2046_ ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u2046_, 1L) ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u2046_, 6L));
      this.spr_u2018_ = this.spr_u2122_ ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u2122_, 10L) ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u2122_, 17L);
      this.spr_u00B6_ = this.spr_u201D_ ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u201D_, 7L) ^ this.spr_u2326__u2449_/* $VF was: spr⌦⑉ */(this.spr_u201D_, 41L);
   }

   @Override
   public void spr_u2031__u00AC_/* $VF was: spr‱¬ */(byte[] abyte, int i, int j, byte[] abyte1, int k, int l) {
      long[] along2 = new long[j >> 3];
      int l1 = 1;
      long[] along = along2;
      sprpxe.spr_u2543__u222C_/* $VF was: spr╃∬ */(abyte, i, along, 0, along.length);
      along2 = new long[along.length];
      l1 = 1;
      long[] along1 = along2;
      int i1 = 0;
      int j1 = j;

      while (j1 >= sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u201C_)) {
         l1 = i1;
         long i2 = this.spr_u251D__u2449_/* $VF was: spr┝⑉ */(this.spr_u2019_) ^ along[i1];
         i1++;
         along1[l1] = i2;
         this.spr_u2534__u2449_/* $VF was: spr┴⑉ */();
         j1 = j -= sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u201C_);
      }

      sprpxe.spr_u224B__u222D_/* $VF was: spr≋∭ */(along1, 0, along1.length, abyte1, k);
      byte[] abyte2 = sprpxe.spr_u2155__u201D_/* $VF was: spr⅕” */(this.spr_u2019_);

      for (int k1 = j; k1 > 0; k1 = j) {
         abyte1[(i1 << 3) + k + j - 1] = (byte)(abyte2[sprvxk.spr_u254B__u2449_/* $VF was: spr╋⑉ */(this.spr_u201C_) - j] ^ abyte[(i1 << 3) + i + --j]);
      }
   }

   public abstract void spr_u2534__u2449_/* $VF was: spr┴⑉ */();

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2520__u244A_/* $VF was: spr┠⑊ */(this.spr_u2026_, sprvxk.spr_u258C__u2449_/* $VF was: spr▌⑉ */(this.spr_u201C_), 16);
      this.spr_u2018_ = this.spr_u2022_[0];
      this.spr_u00B6_ = this.spr_u2022_[1];
      this.spr_u2534__u2449_/* $VF was: spr┴⑉ */();
   }

   public void spr_u2520__u244A_/* $VF was: spr┠⑊ */(long i, byte[] abyte, int j) {
      this.spr_u2019_ = this.spr_u00A7_[0];
      this.spr_u2021_ = this.spr_u00A7_[1];
      this.spr_u00A9_ = i;
      this.spr_u2018_ = this.spr_u00B6_ = 0L;
      int l = 0;
      this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();

      for (int k = 0; l < (j << 3) - 1; l = k) {
         long i1 = ((abyte[k >>> 3] >>> 7 - (k & 7) & 1) << 7 & 255L) << 56;
         k++;
         this.spr_u2019_ ^= i1;
         this.spr_u2538__u244A_/* $VF was: spr┸⑊ */();
      }

      this.spr_u2019_ = this.spr_u2019_ ^ (abyte[j - 1] & 1L) << 7 << 56;
      this.spr_u2507__u2449_/* $VF was: spr┇⑉ */();
   }

   private long spr_u2326__u2449_(long arg0, long arg1) {
      return arg0 >>> (int)arg1 | arg0 << (int)(64L - arg1);
   }

   private int spr_u250E__u2449_(int arg0) {
      int recoveredValue0 = (arg0 >>> 3);
      int recoveredValue1 = (arg0 & 7);
      if (recoveredValue1 == 0) {
         int recoveredValue2 = (recoveredValue0 + 0);
         return (int)(recoveredValue2);
      } else {
         int recoveredValue3 = (recoveredValue0 + 1);
         return (int)(recoveredValue3);
      }
   }
}
