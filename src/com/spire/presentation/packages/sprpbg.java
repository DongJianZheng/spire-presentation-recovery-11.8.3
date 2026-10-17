package com.spire.presentation.packages;

import java.security.SecureRandom;
import java.util.Arrays;

public class sprpbg {
   public long[] spr_u201D_;
   public int spr_u2031_;

   public sprpbg(sprpbg sprpbg) {
      this.spr_u201D_ = sprpbg.spr_u201D_;
      this.spr_u2031_ = sprpbg.spr_u2031_;
   }

   public long spr_u25D0__u224C_/* $VF was: spr◐≌ */(int i, sprpbg sprpbg, int j, int k) {
      i += this.spr_u2031_;
      j += sprpbg.spr_u2031_;
      long k1 = this.spr_u201D_[i];
      i++;
      long l = k1 & sprpbg.spr_u201D_[j];
      j++;

      int i1;
      for (int j1 = i1 = 1; j1 < k; j1 = i1) {
         long l1 = this.spr_u201D_[i];
         i++;
         l1 &= sprpbg.spr_u201D_[j];
         i1++;
         k1 = l ^ l1;
         j++;
         l = k1;
      }

      return l;
   }

   public int spr_u25CD__u224C_/* $VF was: spr◍≌ */(int i, int j) {
      int k = j;
      int i1 = 0;
      long k1 = 0L;
      int j1 = this.spr_u2031_;

      for (int j2 = k; j2 > 0; j2 = k) {
         long l1 = this.spr_u201D_[j1];
         j2 = 1;
         j1++;

         for (int l = 1; j2 < i; j2 = l) {
            long k2 = this.spr_u201D_[j1];
            l++;
            l1 |= k2;
            j1++;
         }

         k1 |= sprqbg.spr_u251F__u224C_/* $VF was: spr┟≌ */(l1);
         long i2 = i1;
         k--;
         i1 = (int)(i2 + k1);
      }

      return i1;
   }

   public void spr_u250C__u2247_/* $VF was: spr┌≇ */() {
      this.spr_u2031_ = 0;
   }

   public void spr_u00A9__u2247_/* $VF was: spr©≇ */(sprpbg sprpbg, int i) {
      System.arraycopy(sprpbg.spr_u201D_, sprpbg.spr_u2031_, this.spr_u201D_, this.spr_u2031_, i);
   }

   public sprpbg() {
      this.spr_u2031_ = 0;
   }

   public void spr_u258C__u224C_/* $VF was: spr▌≌ */(int i) {
      this.spr_u201D_[this.spr_u2031_ + i] = 0L;
   }

   public byte[] spr_u2578__u224C_/* $VF was: spr╸≌ */(int i) {
      byte[] abyte1 = new byte[i];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int j;
      for (int k = j = 0; k < abyte.length; k = j) {
         int l = j;
         b0 = (byte)(this.spr_u201D_[this.spr_u2031_ + (j >>> 3)] >>> ((j & 7) << 3));
         j++;
         abyte[l] = b0;
      }

      return abyte;
   }

   public long spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u201D_[this.spr_u2031_ + i];
   }

   public long[] spr_u2339__u224C_/* $VF was: spr⌹≌ */() {
      return this.spr_u201D_;
   }

   public void spr_u222E__u2247_/* $VF was: spr∮≇ */(int i, sprvvf sprvvf, int j, int k) {
      i += this.spr_u2031_;
      j += sprvvf.spr_u2031_;
      int l;
      if (sprvvf.spr_u201D_ == 0) {
         for (int j2 = l = 0; j2 < k; j2 = l) {
            int k2 = i;
            long l2 = this.spr_u201D_[i++] ^ ((sprpbg)sprvvf).spr_u201D_[j];
            j++;
            l++;
            this.spr_u201D_[k2] = l2;
         }
      } else {
         l = sprvvf.spr_u201D_ << 3;
         int i1 = 8 - sprvvf.spr_u201D_ << 3;

         int j1;
         for (int k1 = j1 = 0; k1 < k; k1 = j1) {
            int l1 = i;
            long i2 = this.spr_u201D_[i++] ^ (((sprpbg)sprvvf).spr_u201D_[j] >>> l | ((sprpbg)sprvvf).spr_u201D_[++j] << i1);
            j1++;
            this.spr_u201D_[l1] = i2;
         }
      }
   }

   public int spr_u2540__u224C_/* $VF was: spr╀≌ */(sprpbg sprpbg, int i) {
      int j = sprpbg.spr_u2031_;
      int k = this.spr_u2031_;

      int l;
      for (int k1 = l = 0; k1 < i; k1 = ++l) {
         long i1 = this.spr_u201D_[k];
         k++;
         long j1;
         k1 = (j1 = i1 - sprpbg.spr_u201D_[j]) == 0L ? 0 : (j1 < 0L ? -1 : 1);
         j++;
         if (k1 != 0) {
            return 0;
         }
      }

      return 1;
   }

   public void spr_u258A__u224C_/* $VF was: spr▊≌ */(sprpbg sprpbg) {
      long[] along = sprpbg.spr_u201D_;
      int i = sprpbg.spr_u2031_;
      sprpbg.spr_u201D_ = this.spr_u201D_;
      sprpbg.spr_u2031_ = this.spr_u2031_;
      this.spr_u201D_ = along;
      this.spr_u2031_ = i;
   }

   public void spr_u2532__u224C_/* $VF was: spr┲≌ */(sprpbg sprpbg, int i) {
      int j = this.spr_u2031_;
      int k = sprpbg.spr_u2031_;

      int l;
      for (int i1 = l = 0; i1 < i; i1 = l) {
         int j1 = j;
         long k1 = this.spr_u201D_[j++] ^ sprpbg.spr_u201D_[k];
         k++;
         l++;
         this.spr_u201D_[j1] = k1;
      }
   }

   public void spr_u215A__u224C_/* $VF was: spr⅚≌ */(sprvvf sprvvf, int i) {
      if (sprvvf.spr_u201D_ == 0) {
         System.arraycopy(sprvvf.spr_u201D_, sprvvf.spr_u2031_, this.spr_u201D_, this.spr_u2031_, i);
      } else {
         int j = 8 - sprvvf.spr_u201D_ << 3;
         int k = sprvvf.spr_u201D_ << 3;
         int l = this.spr_u2031_;
         int i1 = sprvvf.spr_u2031_;

         int j1;
         for (int l1 = j1 = 0; l1 < i; l1 = j1) {
            int i2 = l++;
            long k1 = ((sprpbg)sprvvf).spr_u201D_[i1] >>> k ^ ((sprpbg)sprvvf).spr_u201D_[++i1] << j;
            j1++;
            this.spr_u201D_[i2] = k1;
         }
      }
   }

   public void spr_u233B__u224C_/* $VF was: spr⌻≌ */(long i) {
      this.spr_u201D_[this.spr_u2031_] = this.spr_u201D_[this.spr_u2031_] & i;
   }

   public void spr_u251C__u224C_/* $VF was: spr├≌ */() {
      this.spr_u2031_++;
   }

   public long spr_u2500_/* $VF was: spr─ */() {
      return this.spr_u201D_[this.spr_u2031_];
   }

   public sprpbg(sprpbg sprpbg, int i) {
      this.spr_u201D_ = sprpbg.spr_u201D_;
      this.spr_u2031_ = sprpbg.spr_u2031_ + i;
   }

   public int spr_u232E__u2247_/* $VF was: spr⌮≇ */(int i, int j, int k) {
      sprpbg sprpbg = this;

      while (sprpbg.spr_u2440__u2247_/* $VF was: spr⑀≇ */(i * k, k) != 0 && i >= j) {
         sprpbg = this;
         i--;
      }

      return i;
   }

   public void spr_u215C__u224C_/* $VF was: spr⅜≌ */(sprpbg sprpbg, int i) {
      int j = sprpbg.spr_u2031_;

      int k;
      for (int l = k = 0; l < i; l = k) {
         long[] along = this.spr_u201D_;
         int i1 = this.spr_u2031_++;
         long j1 = along[i1] ^ sprpbg.spr_u201D_[j];
         j++;
         k++;
         along[i1] = j1;
      }
   }

   public void spr_u2594__u224C_/* $VF was: spr▔≌ */(int i, int j) {
      i += this.spr_u2031_;
      Arrays.fill(this.spr_u201D_, i, i + j, 0L);
   }

   public void spr_uFE3C__u2247_/* $VF was: spr︼≇ */(sprpbg sprpbg) {
      this.spr_u201D_ = sprpbg.spr_u201D_;
      this.spr_u2031_ = sprpbg.spr_u2031_;
   }

      public void spr_u2243__u2247_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, long arg2, int arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2031_;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2031_;
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue1);
      int recoveredValue8 = (int)(recoveredValue3);
      int recoveredValue9 = (int)(recoveredValue5);
      int recoveredValue10 = (int)(recoveredValue6);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= arg3) {
            return;
         } else {
            long[] recoveredValue13 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u201D_;
            long[] recoveredValue14 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u201D_;
            long recoveredValue15 = recoveredValue14[recoveredValue8];
            long[] recoveredValue16 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u201D_;
            long recoveredValue17 = recoveredValue16[recoveredValue9];
            long recoveredValue18 = (recoveredValue15 ^ recoveredValue17);
            long recoveredValue19 = (recoveredValue18 & arg2);
            recoveredValue13[recoveredValue7] = recoveredValue19;
            long[] recoveredValue20 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u201D_;
            int recoveredValue21 = recoveredValue8 + (1);
            long recoveredValue22 = recoveredValue20[recoveredValue8];
            long[] recoveredValue23 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u201D_;
            long recoveredValue24 = recoveredValue23[recoveredValue7];
            long recoveredValue25 = (recoveredValue22 ^ recoveredValue24);
            recoveredValue20[recoveredValue8] = recoveredValue25;
            long[] recoveredValue26 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u201D_;
            int recoveredValue27 = recoveredValue9 + (1);
            long recoveredValue28 = recoveredValue26[recoveredValue9];
            long[] recoveredValue29 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u201D_;
            long recoveredValue30 = recoveredValue29[recoveredValue7];
            long recoveredValue31 = (recoveredValue28 ^ recoveredValue30);
            int recoveredValue32 = recoveredValue7 + (1);
            int recoveredValue33 = recoveredValue10 + (1);
            recoveredValue26[recoveredValue9] = recoveredValue31;
            int recoveredValue34 = (int)(recoveredValue32);
            int recoveredValue35 = (int)(recoveredValue21);
            int recoveredValue36 = (int)(recoveredValue27);
            int recoveredValue37 = (int)(recoveredValue33);
            int recoveredValue38 = (int)(recoveredValue33);
            recoveredValue7 = recoveredValue34;
            recoveredValue8 = recoveredValue35;
            recoveredValue9 = recoveredValue36;
            recoveredValue10 = recoveredValue37;
            recoveredValue11 = recoveredValue38;
            continue looprecoveredValue12;
         }
      }
   }


   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2328__u224C_/* $VF was: spr⌨≌ */(sprvvf sprvvf, int i, int j) {
      int k = j & 63;
      int l = 64 - k;
      int i1 = this.spr_u2031_;
      int j1 = sprvvf.spr_u2031_;
      int k1;
      if (sprvvf.spr_u201D_ == 0) {
         for (int j3 = k1 = 0; j3 < i; j3 = k1) {
            int k3 = i1++;
            long l2 = ((sprpbg)sprvvf).spr_u201D_[j1] >>> k ^ ((sprpbg)sprvvf).spr_u201D_[++j1] << l;
            k1++;
            this.spr_u201D_[k3] = l2;
         }
      } else {
         k1 = sprvvf.spr_u201D_ << 3;
         int l1 = 8 - sprvvf.spr_u201D_ << 3;

         int i2;
         for (int j2 = i2 = 0; j2 < i; j2 = i2) {
            int k2 = i1++;
            long i3 = (((sprpbg)sprvvf).spr_u201D_[j1] >>> k1 | ((sprpbg)sprvvf).spr_u201D_[++j1] << l1) >>> k ^ (((sprpbg)sprvvf).spr_u201D_[j1] >>> k1 | ((sprpbg)sprvvf).spr_u201D_[j1 + 1] << l1) << l;
            i2++;
            this.spr_u201D_[k2] = i3;
         }
      }
   }

      public void spr_uFE3C__u224C_(int arg0, com.spire.presentation.packages.sprpbg arg1, int arg2, com.spire.presentation.packages.sprpbg arg3, int arg4, int arg5) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u2031_;
      int recoveredValue1 = (arg0 + recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2031_;
      int recoveredValue4 = (arg2 + recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprpbg)(arg3)).spr_u2031_;
      int recoveredValue7 = (arg4 + recoveredValue6);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue2);
      int recoveredValue11 = (int)(recoveredValue5);
      int recoveredValue12 = (int)(recoveredValue8);
      int recoveredValue13 = (int)(recoveredValue9);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= arg5) {
            return;
         } else {
            long[] recoveredValue16 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u201D_;
            int recoveredValue17 = recoveredValue10 + (1);
            long recoveredValue18 = recoveredValue16[recoveredValue10];
            long[] recoveredValue19 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u201D_;
            long recoveredValue20 = recoveredValue19[recoveredValue11];
            long[] recoveredValue21 = ((com.spire.presentation.packages.sprpbg)(arg3)).spr_u201D_;
            int recoveredValue22 = recoveredValue11 + (1);
            long recoveredValue23 = recoveredValue21[recoveredValue12];
            long recoveredValue24 = (recoveredValue20 ^ recoveredValue23);
            long recoveredValue25 = (recoveredValue18 ^ recoveredValue24);
            int recoveredValue26 = recoveredValue12 + (1);
            int recoveredValue27 = recoveredValue13 + (1);
            recoveredValue16[recoveredValue10] = recoveredValue25;
            int recoveredValue28 = (int)(recoveredValue17);
            int recoveredValue29 = (int)(recoveredValue22);
            int recoveredValue30 = (int)(recoveredValue26);
            int recoveredValue31 = (int)(recoveredValue27);
            int recoveredValue32 = (int)(recoveredValue27);
            recoveredValue10 = recoveredValue28;
            recoveredValue11 = recoveredValue29;
            recoveredValue12 = recoveredValue30;
            recoveredValue13 = recoveredValue31;
            recoveredValue14 = recoveredValue32;
            continue looprecoveredValue15;
         }
      }
   }


   public void spr_u00AC__u224C_/* $VF was: spr¬≌ */(int i, long j) {
      this.spr_u201D_[this.spr_u2031_ + i] = j;
   }

   public sprpbg(int i) {
      long[] along = new long[i];
      boolean flag = true;
      this.spr_u201D_ = along;
      this.spr_u2031_ = 0;
   }

   public void spr_u2042__u2247_/* $VF was: spr⁂≇ */(int i, long j) {
      this.spr_u201D_[this.spr_u2031_ + i] = this.spr_u201D_[this.spr_u2031_ + i] ^ j;
   }

   public void spr_u2515__u224C_/* $VF was: spr┕≌ */(int i, SecureRandom securerandom, int j) {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      byte[] abyte = abyte1;
      securerandom.nextBytes(abyte);
      this.spr_u2339__u2247_/* $VF was: spr⌹≇ */(i, abyte, 0, abyte.length);
   }

   public void spr_u2440__u224C_/* $VF was: spr⑀≌ */(int i, sprpbg sprpbg, int j, int k) {
      i += this.spr_u2031_;
      j += sprpbg.spr_u2031_;

      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = i;
         long k1 = this.spr_u201D_[i++] ^ sprpbg.spr_u201D_[j];
         j++;
         l++;
         this.spr_u201D_[j1] = k1;
      }
   }

   public void spr_u2159__u224C_/* $VF was: spr⅙≌ */(sprvvf sprvvf, int i, int j) {
      int k = j & 63;
      int l = 64 - k;
      int i1 = this.spr_u2031_;
      int j1 = sprvvf.spr_u2031_;
      if (sprvvf.spr_u201D_ == 0) {
         int k1;
         for (int k3 = k1 = 0; k3 < i && j1 < ((sprpbg)sprvvf).spr_u201D_.length - 1; k3 = k1) {
            int l3 = i1++;
            long i3 = ((sprpbg)sprvvf).spr_u201D_[j1] >>> k ^ ((sprpbg)sprvvf).spr_u201D_[++j1] << l;
            k1++;
            this.spr_u201D_[l3] = i3;
         }

         if (k1 < i) {
            this.spr_u201D_[i1] = ((sprpbg)sprvvf).spr_u201D_[j1] >>> k;
            return;
         }
      } else {
         int l1 = sprvvf.spr_u201D_ << 3;
         int i2 = 8 - sprvvf.spr_u201D_ << 3;

         int j2;
         for (int k2 = j2 = 0; k2 < i && j1 < ((sprpbg)sprvvf).spr_u201D_.length - 2; k2 = j2) {
            int l2 = i1++;
            long j3 = (((sprpbg)sprvvf).spr_u201D_[j1] >>> l1 | ((sprpbg)sprvvf).spr_u201D_[++j1] << i2) >>> k ^ (((sprpbg)sprvvf).spr_u201D_[j1] >>> l1 | ((sprpbg)sprvvf).spr_u201D_[j1 + 1] << i2) << l;
            j2++;
            this.spr_u201D_[l2] = j3;
         }

         if (j2 < i) {
            this.spr_u201D_[i1] = (((sprpbg)sprvvf).spr_u201D_[j1] >>> l1 | ((sprpbg)sprvvf).spr_u201D_[++j1] << i2) >>> k ^ ((sprpbg)sprvvf).spr_u201D_[j1] >>> l1 << l;
         }
      }
   }

   public void spr_u2023__u2247_/* $VF was: spr‣≇ */(sprpbg sprpbg, int i, int j) {
      int k = this.spr_u2031_;
      i += sprpbg.spr_u2031_;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int j1 = k;
         long k1 = this.spr_u201D_[k++] ^ sprpbg.spr_u201D_[i];
         i++;
         l++;
         this.spr_u201D_[j1] = k1;
      }
   }

   public void spr_u2339__u2247_/* $VF was: spr⌹≇ */(int i, byte[] abyte, int j, int k) {
      int l = 0;

      int i1;
      for (int i2 = i1 = this.spr_u2031_ + i; i2 < this.spr_u201D_.length && l + 8 <= k; i2 = i1) {
         long[] along = this.spr_u201D_;
         int j2 = i1;
         long k2 = sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, j);
         j += 8;
         i1++;
         along[j2] = k2;
         l += 8;
      }

      if (l < k && i1 < this.spr_u201D_.length) {
         int j1;
         int k1 = j1 = 0;

         for (this.spr_u201D_[i1] = 0L; k1 < 8 && l < k; k1 = j1) {
            long l1 = this.spr_u201D_[i1] | (abyte[j] & 255L) << (j1 << 3);
            j1++;
            l++;
            this.spr_u201D_[i1] = l1;
            j++;
         }
      }
   }

   public void spr_u2521__u224C_/* $VF was: spr┡≌ */(sprpbg sprpbg, int i) {
      this.spr_u201D_ = sprpbg.spr_u201D_;
      this.spr_u2031_ = sprpbg.spr_u2031_ + i;
   }

   public void spr_u25CF__u224C_/* $VF was: spr●≌ */(int i) {
      this.spr_u2031_ += i;
   }

      public void spr_u2523__u224C_(com.spire.presentation.packages.sprpbg arg0, com.spire.presentation.packages.sprpbg arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u2031_;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u2031_;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2031_;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue0);
      int recoveredValue8 = (int)(recoveredValue2);
      int recoveredValue9 = (int)(recoveredValue4);
      int recoveredValue10 = (int)(recoveredValue6);
      int recoveredValue11 = (int)(recoveredValue0);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= arg2) {
            return;
         } else {
            long[] recoveredValue13 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u201D_;
            long[] recoveredValue14 = ((com.spire.presentation.packages.sprpbg)(arg0)).spr_u201D_;
            int recoveredValue15 = recoveredValue8 + (1);
            long recoveredValue16 = recoveredValue14[recoveredValue9];
            long[] recoveredValue17 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u201D_;
            int recoveredValue18 = recoveredValue9 + (1);
            long recoveredValue19 = recoveredValue17[recoveredValue10];
            long recoveredValue20 = (recoveredValue16 ^ recoveredValue19);
            int recoveredValue21 = recoveredValue10 + (1);
            int recoveredValue22 = recoveredValue7 + (1);
            recoveredValue13[recoveredValue8] = recoveredValue20;
            int recoveredValue23 = (int)(recoveredValue22);
            int recoveredValue24 = (int)(recoveredValue15);
            int recoveredValue25 = (int)(recoveredValue18);
            int recoveredValue26 = (int)(recoveredValue21);
            int recoveredValue27 = (int)(recoveredValue22);
            recoveredValue7 = recoveredValue23;
            recoveredValue8 = recoveredValue24;
            recoveredValue9 = recoveredValue25;
            recoveredValue10 = recoveredValue26;
            recoveredValue11 = recoveredValue27;
            continue looprecoveredValue12;
         }
      }
   }


   public void spr_u252E__u224C_/* $VF was: spr┮≌ */(int i, int j) {
      int k = this.spr_u2031_ + i;
      this.spr_u201D_[k++] = 1L;

      int l;
      for (int j1 = l = 1; j1 < j; j1 = l) {
         int i1 = k++;
         l++;
         this.spr_u201D_[i1] = 0L;
      }
   }

   public void spr_u2247__u224C_/* $VF was: spr≇≌ */(long i) {
      this.spr_u201D_[this.spr_u2031_] = i;
   }

   public void spr_u2476__u224C_/* $VF was: spr⑶≌ */(sprpbg sprpbg, int i, int j) {
      int k = this.spr_u2031_;

      int i1;
      for (int l1 = i1 = 0; l1 < j; l1 = ++i1) {
         int j1 = 0;
         int l = k;

         for (int k1 = j1; k1 < i; k1 = j1) {
            long[] along = this.spr_u201D_;
            int i2 = l;
            long j2 = this.spr_u201D_[l++] ^ sprpbg.spr_u201D_[sprpbg.spr_u2031_++];
            j1++;
            along[i2] = j2;
         }
      }

      this.spr_u2031_ += i;
   }

   public int spr_u257F__u224C_/* $VF was: spr╿≌ */(long i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = this.spr_u2031_ + j;
         long k1 = -(i >>> l & 1L);
         l++;
         this.spr_u201D_[j1] = k1;
         j++;
      }

      return j;
   }

   public void spr_u2503__u224C_/* $VF was: spr┃≌ */(int i, sprpbg sprpbg, int j, int k, int l) {
      int i1 = 64 - l;
      i += this.spr_u2031_;
      j += sprpbg.spr_u2031_;

      int j1;
      for (int l1 = j1 = 0; l1 < k; l1 = j1) {
         int i2 = i++;
         long k1 = sprpbg.spr_u201D_[j] >>> i1 ^ sprpbg.spr_u201D_[++j] << l;
         j1++;
         this.spr_u201D_[i2] = k1;
      }
   }

   public int spr_u2440__u2247_/* $VF was: spr⑀≇ */(int i, int j) {
      long k = this.spr_u2534_/* $VF was: spr┴ */(i);

      int l;
      for (int i1 = l = 1; i1 < j; i1 = l) {
         int j1 = i + l;
         l++;
         k |= this.spr_u2534_/* $VF was: spr┴ */(j1);
      }

      return (int)sprqbg.spr_u2326__u2247_/* $VF was: spr⌦≇ */(k);
   }

   public void spr_u2526__u224C_/* $VF was: spr┦≌ */(sprpbg sprpbg, int i, long j) {
      int k = this.spr_u2031_;

      int l;
      for (int i1 = l = 0; i1 < i; i1 = l) {
         long[] along = this.spr_u201D_;
         int j1 = k;
         long k1 = this.spr_u201D_[k++] ^ sprpbg.spr_u201D_[sprpbg.spr_u2031_++] & j;
         l++;
         along[j1] = k1;
      }
   }

   public void spr_u322D__u20DF__u224C_/* $VF was: spr㈭⃟≌ */(int i, sprpbg sprpbg, int j, int k) {
      System.arraycopy(sprpbg.spr_u201D_, sprpbg.spr_u2031_ + j, this.spr_u201D_, this.spr_u2031_ + i, k);
   }

      public void spr_u2156__u224C_(int arg0, com.spire.presentation.packages.sprpbg arg1, int arg2, com.spire.presentation.packages.sprpbg arg3, int arg4, int arg5) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u2031_;
      int recoveredValue1 = (arg0 + recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u2031_;
      int recoveredValue4 = (arg2 + recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprpbg)(arg3)).spr_u2031_;
      int recoveredValue7 = (arg4 + recoveredValue6);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue2);
      int recoveredValue11 = (int)(recoveredValue5);
      int recoveredValue12 = (int)(recoveredValue8);
      int recoveredValue13 = (int)(recoveredValue9);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= arg5) {
            return;
         } else {
            long[] recoveredValue16 = ((com.spire.presentation.packages.sprpbg)(this)).spr_u201D_;
            long[] recoveredValue17 = ((com.spire.presentation.packages.sprpbg)(arg1)).spr_u201D_;
            int recoveredValue18 = recoveredValue10 + (1);
            long recoveredValue19 = recoveredValue17[recoveredValue11];
            long[] recoveredValue20 = ((com.spire.presentation.packages.sprpbg)(arg3)).spr_u201D_;
            int recoveredValue21 = recoveredValue11 + (1);
            long recoveredValue22 = recoveredValue20[recoveredValue12];
            long recoveredValue23 = (recoveredValue19 ^ recoveredValue22);
            int recoveredValue24 = recoveredValue12 + (1);
            int recoveredValue25 = recoveredValue13 + (1);
            recoveredValue16[recoveredValue10] = recoveredValue23;
            int recoveredValue26 = (int)(recoveredValue18);
            int recoveredValue27 = (int)(recoveredValue21);
            int recoveredValue28 = (int)(recoveredValue24);
            int recoveredValue29 = (int)(recoveredValue25);
            int recoveredValue30 = (int)(recoveredValue25);
            recoveredValue10 = recoveredValue26;
            recoveredValue11 = recoveredValue27;
            recoveredValue12 = recoveredValue28;
            recoveredValue13 = recoveredValue29;
            recoveredValue14 = recoveredValue30;
            continue looprecoveredValue15;
         }
      }
   }


   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_.length - this.spr_u2031_;
   }

   public void spr_u2531__u224C_/* $VF was: spr┱≌ */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u203C__u224C_/* $VF was: spr‼≌ */(long i) {
      this.spr_u201D_[this.spr_u2031_] = this.spr_u201D_[this.spr_u2031_] ^ i;
   }

   public void spr_u252D__u224C_/* $VF was: spr┭≌ */(sprpbg sprpbg, int i, long j) {
      int k = this.spr_u2031_;
      int l = sprpbg.spr_u2031_;

      int i1;
      for (int k1 = i1 = 0; k1 < i; k1 = i1) {
         int l1 = k;
         long i2 = this.spr_u201D_[k++];
         long j1 = sprpbg.spr_u201D_[l] & j;
         l++;
         i2 ^= j1;
         i1++;
         this.spr_u201D_[l1] = i2;
      }
   }

   public void spr_u2013__u2247_/* $VF was: spr–≇ */(sprpbg sprpbg, int i, int j) {
      int k = this.spr_u2031_;

      int i1;
      for (int l1 = i1 = 0; l1 < j; l1 = ++i1) {
         int j1 = 0;
         int l = k;

         for (int k1 = j1; k1 < i; k1 = j1) {
            long[] along = this.spr_u201D_;
            int i2 = l;
            long j2 = this.spr_u201D_[l++] ^ sprpbg.spr_u201D_[sprpbg.spr_u2031_++];
            j1++;
            along[i2] = j2;
         }
      }
   }

   public void spr_u203B__u224C_/* $VF was: spr※≌ */(int i, long j) {
      this.spr_u201D_[this.spr_u2031_ + i] = this.spr_u201D_[this.spr_u2031_ + i] & j;
   }
}
