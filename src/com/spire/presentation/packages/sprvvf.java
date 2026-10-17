package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprvvf extends sprpbg {
   public int spr_u201D_;

   public void spr_u2447__u224C_/* $VF was: spr⑇≌ */(int i) {
      this.spr_u201D_ = i & 7;
      this.spr_u2031_ = i >>> 3;
   }

   public sprvvf(sprpbg sprpbg) {
      super(sprpbg);
      this.spr_u201D_ = 0;
   }

   @Override
   public void spr_u203C__u224C_/* $VF was: spr‼≌ */(long i) {
      if (this.spr_u201D_ == 0) {
         super.spr_u203C__u224C_/* $VF was: spr‼≌ */(i);
      } else {
         super.spr_u201D_[this.spr_u2031_] = super.spr_u201D_[this.spr_u2031_] ^ i << (this.spr_u201D_ << 3);
         super.spr_u201D_[this.spr_u2031_ + 1] = super.spr_u201D_[this.spr_u2031_ + 1] ^ i >>> (8 - this.spr_u201D_ << 3);
      }
   }

   @Override
   public long spr_u2500_/* $VF was: spr─ */() {
      return this.spr_u201D_ == 0 ? super.spr_u201D_[this.spr_u2031_] : super.spr_u201D_[this.spr_u2031_] >>> (this.spr_u201D_ << 3) | super.spr_u201D_[this.spr_u2031_ + 1] << (8 - this.spr_u201D_ << 3);
   }

   public void spr_u201D__u2247_/* $VF was: spr”≇ */(int i, long j, long k) {
      int l;
      int i1 = (l = i + this.spr_u201D_ + (this.spr_u2031_ << 3)) >>> 3;
      l &= 7;
      super.spr_u201D_[i1] = super.spr_u201D_[i1] & ((j & 255L) << (l << 3) | ~(255L << (l << 3)));
      super.spr_u201D_[i1] = super.spr_u201D_[i1] ^ (k & 255L) << (l << 3);
   }

   public long spr_uFE3B__u224C_/* $VF was: spr︻≌ */(int i) {
      if ((i = i + this.spr_u2031_) >= super.spr_u201D_.length) {
         return 0L;
      } else if (this.spr_u201D_ == 0) {
         return super.spr_u201D_[i];
      } else {
         return i == super.spr_u201D_.length - 1 ? super.spr_u201D_[i] >>> (this.spr_u201D_ << 3) : super.spr_u201D_[i] >>> (this.spr_u201D_ << 3) | super.spr_u201D_[i + 1] << (8 - this.spr_u201D_ << 3);
      }
   }

   @Override
   public void spr_u250C__u2247_/* $VF was: spr┌≇ */() {
      this.spr_u2031_ = 0;
      this.spr_u201D_ = 0;
   }

   public int spr_u322B__u20E1__u224C_/* $VF was: spr㈫⃡≌ */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = ++k) {
         abyte[i++] = (byte)(super.spr_u201D_[this.spr_u2031_] >>> (this.spr_u201D_++ << 3));
         if (this.spr_u201D_ == 8) {
            this.spr_u201D_ = 0;
            this.spr_u2031_++;
         }
      }

      return i;
   }

   public void spr_u2449__u224C_/* $VF was: spr⑉≌ */(int i, SecureRandom securerandom, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      byte[] abyte = abyte1;
      securerandom.nextBytes(abyte);
      this.spr_u25A4__u224C_/* $VF was: spr▤≌ */(i, abyte, 0, abyte.length);
   }

   @Override
   public void spr_u2594__u224C_/* $VF was: spr▔≌ */(int i, int j) {
      if (this.spr_u201D_ == 0) {
         super.spr_u2594__u224C_/* $VF was: spr▔≌ */(i, j);
      } else {
         super.spr_u201D_[this.spr_u2031_ + i] = super.spr_u201D_[this.spr_u2031_ + i] & -1L >>> (8 - this.spr_u201D_ << 3);
         super.spr_u2594__u224C_/* $VF was: spr▔≌ */(i + 1, j);
         super.spr_u201D_[this.spr_u2031_ + j + 1] = super.spr_u201D_[this.spr_u2031_ + j + 1] & -1L << (this.spr_u201D_ << 3);
      }
   }

   public void spr_u2503__u2247_/* $VF was: spr┃≇ */(int i) {
      super.spr_u201D_[this.spr_u2031_] = super.spr_u201D_[this.spr_u2031_] ^ (i & 255L) << (this.spr_u201D_ << 3);
   }

   public void spr_u233E__u224C_/* $VF was: spr⌾≌ */(sprvvf sprvvf) {
      this.spr_u201D_ = sprvvf.spr_u201D_;
      this.spr_u2031_ = sprvvf.spr_u2031_;
      this.spr_u201D_ = sprvvf.spr_u201D_;
   }

   @Override
   public void spr_u252D__u224C_/* $VF was: spr┭≌ */(sprpbg sprpbg, int i, long j) {
      if (this.spr_u201D_ == 0) {
         super.spr_u252D__u224C_/* $VF was: spr┭≌ */(sprpbg, i, j);
      } else {
         int k = this.spr_u2031_;
         int l = sprpbg.spr_u2031_;
         int j1 = this.spr_u201D_ << 3;
         int k1 = 8 - this.spr_u201D_ << 3;

         int l1;
         for (int j2 = l1 = 0; j2 < i; j2 = l1) {
            long k2 = sprpbg.spr_u201D_[l] & j;
            l++;
            long i1 = k2;
            int l2 = k;
            long i3 = super.spr_u201D_[k] ^ i1 << j1;
            k++;
            super.spr_u201D_[l2] = i3;
            long i2 = super.spr_u201D_[k] ^ i1 >>> k1;
            l1++;
            super.spr_u201D_[k] = i2;
         }
      }
   }

   public sprvvf(byte[] abyte) {
      super((abyte.length >> 3) + ((abyte.length & 7) != 0 ? 1 : 0));
      int i = 0;
      int j = 0;

      for (int i1 = i; i1 < abyte.length && j < super.spr_u201D_.length; i1 = i) {
         int k;
         for (int l = k = 0; l < 8 && i < abyte.length; l = k) {
            long j1 = super.spr_u201D_[j] | (abyte[i] & 255L) << (k << 3);
            k++;
            super.spr_u201D_[j] = j1;
            i++;
         }

         j++;
      }

      this.spr_u201D_ = 0;
   }

   public void spr_u2444__u2247_/* $VF was: spr⑄≇ */(int i) {
      super.spr_u201D_[this.spr_u2031_] = (i & 255L) << (this.spr_u201D_ << 3) | super.spr_u201D_[this.spr_u2031_] & -1L >>> (8 - this.spr_u201D_ << 3);
   }

   public long spr_u2585__u224C_/* $VF was: spr▅≌ */() {
      if (this.spr_u2031_ >= super.spr_u201D_.length) {
         return 0L;
      } else if (this.spr_u201D_ == 0) {
         return super.spr_u201D_[this.spr_u2031_];
      } else {
         return this.spr_u2031_ == super.spr_u201D_.length - 1
            ? super.spr_u201D_[this.spr_u2031_] >>> (this.spr_u201D_ << 3)
            : super.spr_u201D_[this.spr_u2031_] >>> (this.spr_u201D_ << 3) | super.spr_u201D_[this.spr_u2031_ + 1] << (8 - this.spr_u201D_ << 3);
      }
   }

   @Override
   public void spr_u2339__u2247_/* $VF was: spr⌹≇ */(int i, byte[] abyte, int j, int k) {
      if (this.spr_u201D_ != 0) {
         int l = this.spr_u2031_ + i;
         int i1 = this.spr_u201D_;
         super.spr_u201D_[l] = super.spr_u201D_[l] & ~(-1L << (i1 << 3));
         int j1 = 0;

         for (int k1 = i1; k1 < 8 && j1 < k; k1 = i1) {
            long l1 = super.spr_u201D_[l] | (abyte[j] & 255L) << (i1 << 3);
            j++;
            i1++;
            super.spr_u201D_[l] = l1;
            j1++;
         }

         i++;
         k -= 8 - this.spr_u201D_;
      }

      super.spr_u2339__u2247_/* $VF was: spr⌹≇ */(i, abyte, j, k);
   }

   @Override
   public byte[] spr_u2578__u224C_/* $VF was: spr╸≌ */(int i) {
      byte[] abyte1 = new byte[i];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int j;
      for (int k = j = this.spr_u201D_; k < abyte.length + this.spr_u201D_; k = j) {
         int l = j - this.spr_u201D_;
         b0 = (byte)(super.spr_u201D_[this.spr_u2031_ + (j >>> 3)] >>> ((j & 7) << 3));
         j++;
         abyte[l] = b0;
      }

      return abyte;
   }

   public sprvvf(sprvvf sprvvf) {
      super(sprvvf);
      this.spr_u201D_ = sprvvf.spr_u201D_;
   }

   public void spr_u2514__u2247_/* $VF was: spr└≇ */() {
      this.spr_u201D_++;
      this.spr_u2031_ = this.spr_u2031_ + (this.spr_u201D_ >>> 3);
      this.spr_u201D_ &= 7;
   }

   public void spr_u2525__u224C_/* $VF was: spr┥≌ */(int i, long j) {
      int k;
      int l = (k = i + this.spr_u201D_ + (this.spr_u2031_ << 3)) >>> 3;
      k &= 7;
      super.spr_u201D_[l] = super.spr_u201D_[l] & ((j & 255L) << (k << 3) | ~(255L << (k << 3)));
   }

   @Override
   public void spr_u00AC__u224C_/* $VF was: spr¬≌ */(int i, long j) {
      if (this.spr_u201D_ == 0) {
         super.spr_u2042__u2247_/* $VF was: spr⁂≇ */(i, j);
      } else {
         int k = this.spr_u201D_ << 3;
         int l = 8 - this.spr_u201D_ << 3;
         super.spr_u201D_[this.spr_u2031_ + i] = j << k | super.spr_u201D_[this.spr_u2031_ + i] & -1L >>> l;
         super.spr_u201D_[this.spr_u2031_ + i + 1] = j >>> l | super.spr_u201D_[this.spr_u2031_ + i + 1] & -1L << k;
      }
   }

   @Override
   public void spr_u2042__u2247_/* $VF was: spr⁂≇ */(int i, long j) {
      if (this.spr_u201D_ == 0) {
         super.spr_u2042__u2247_/* $VF was: spr⁂≇ */(i, j);
      } else {
         super.spr_u201D_[this.spr_u2031_ + i] = super.spr_u201D_[this.spr_u2031_ + i] ^ j << (this.spr_u201D_ << 3);
         super.spr_u201D_[this.spr_u2031_ + i + 1] = super.spr_u201D_[this.spr_u2031_ + i + 1] ^ j >>> (8 - this.spr_u201D_ << 3);
      }
   }

   public byte spr_u2020__u21A1_/* $VF was: spr†↡ */() {
      return (byte)(super.spr_u201D_[this.spr_u2031_] >>> (this.spr_u201D_ << 3));
   }

   @Override
   public long spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u201D_ == 0 ? super.spr_u201D_[this.spr_u2031_ + i] : super.spr_u201D_[this.spr_u2031_ + i] >>> (this.spr_u201D_ << 3) | super.spr_u201D_[this.spr_u2031_ + i + 1] << (8 - this.spr_u201D_ << 3);
   }

   public void spr_u25A4__u224C_/* $VF was: spr▤≌ */(int i, byte[] abyte, int j, int k) {
      int l = i + this.spr_u201D_;
      int i1 = this.spr_u2031_ + (l >>> 3);
      if ((l = l & 7) != 0) {
         super.spr_u201D_[i1] = super.spr_u201D_[i1] & ~(-1L << (l << 3));
         int j1 = 0;

         for (int k1 = l; k1 < 8 && j1 < k; k1 = l) {
            long l1 = super.spr_u201D_[i1] | (abyte[j] & 255L) << (l << 3);
            j++;
            l++;
            super.spr_u201D_[i1] = l1;
            j1++;
         }

         i1++;
         k -= j1;
      }

      super.spr_u2339__u2247_/* $VF was: spr⌹≇ */(i1 - this.spr_u2031_, abyte, j, k);
   }

   @Override
   public void spr_u203B__u224C_/* $VF was: spr※≌ */(int i, long j) {
      if (this.spr_u201D_ == 0) {
         super.spr_u203B__u224C_/* $VF was: spr※≌ */(i, j);
      } else {
         int k = this.spr_u201D_ << 3;
         int l = 8 - this.spr_u201D_ << 3;
         super.spr_u201D_[this.spr_u2031_ + i] = super.spr_u201D_[this.spr_u2031_ + i] & (j << k | -1L >>> l);
         super.spr_u201D_[this.spr_u2031_ + i + 1] = super.spr_u201D_[this.spr_u2031_ + i + 1] & (j >>> l | -1L << k);
      }
   }

   public void spr_u2544__u224C_/* $VF was: spr╄≌ */(int i) {
      this.spr_u201D_ += i;
      this.spr_u2031_ = this.spr_u2031_ + (this.spr_u201D_ >>> 3);
      this.spr_u201D_ &= 7;
   }

   public sprvvf(int i) {
      super((i >>> 3) + ((i & 7) != 0 ? 1 : 0));
      this.spr_u201D_ = 0;
   }

   public byte spr_u2583__u224C_/* $VF was: spr▃≌ */(int i) {
      int j = this.spr_u2031_ + (i + this.spr_u201D_ >>> 3);
      int k = this.spr_u201D_ + i & 7;
      return (byte)(super.spr_u201D_[j] >>> (k << 3));
   }
}
