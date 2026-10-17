package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprfyha;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprmsf;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprvv;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprhtk implements sprvv {
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private boolean spr_u2018_;
   private int[] spr_u2020_;
   private byte[] spr_u2026_;
   private int[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprhtk() {
      int[] aint1 = new int[1024];
      boolean flag2 = true;
      this.spr_u2020_ = aint1;
      int[] aint = new int[1024];
      boolean flag = true;
      this.spr_u203C_ = aint;
      this.spr_u2031_ = 0;
      byte[] abyte = new byte[4];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte;
      this.spr_u201D_ = 0;
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      return (byte)(i ^ this.spr_u2020__u21A1_/* $VF was: spr†↡ */());
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (!this.spr_u2018_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("C6\f,C1\r1\u00171\u00024\n+\u0006<"))
               .toString()
         );
      }

      if (i + j > abyte.length) {
         throw new sprddl(sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002f\u001b}\u001f(\t}\rn\u000ezK|\u0004gK{\u0003g\u0019|"));
      }

      if (k + j > abyte1.length) {
         throw new sprwjl(sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0016,\u0013-\u0017x\u0001-\u0005>\u0006*C,\f7C+\u000b7\u0011,"));
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int j1 = k + l;
         byte b0 = (byte)(abyte[i + l] ^ this.spr_u2020__u21A1_/* $VF was: spr†↡ */());
         l++;
         abyte1[j1] = b0;
      }

      return j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */("#KF:^>");
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      sprbj sprbjx = sprbj;
      sprbj sprbjxx;
      if (sprbj instanceof sprkpk) {
         this.spr_u2026_ = ((sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
         sprbjxx = sprbjx = ((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      } else {
         byte[] abyte = new byte[0];
         boolean flag = true;
         this.spr_u2026_ = abyte;
         sprbjxx = sprbjx;
      }

      if (sprbjxx instanceof sprtpk) {
         this.spr_u201C_ = ((sprtpk)sprbjx).spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
         sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
            new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), this.spr_u201C_.length * 8, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i))
         );
         this.spr_u2018_ = true;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprmsf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\r.\u00024\n<C(\u0002*\u00025\u0006,\u0006*C(\u0002+\u0010=\u0007x\u00177C\u0010 jVnC1\r1\u0017xNx")
               )
               .append(sprbj.getClass().getName())
               .toString()
         );
      }
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           int n;
           byte[] normalizedBytes;

           if (this.spr_u201C_.length != 32 && this.spr_u201C_.length != 16) {
               throw new IllegalArgumentException(sprmsf.spr_u2156__u201C_((String)"\f\u000b=C3\u0006!C5\u0016+\u0017x\u0001=CiQ`LjVnC:\n,\u0010x\u000f7\r?"));
           }
           if (this.spr_u2026_.length < 16) {
               throw new IllegalArgumentException(sprfyha.spr_u2156__u201C_((String)"\\\u0003mKA=(\u0006}\u0018|Kj\u000e(\n|Kd\u000ei\u0018|K9Y0Kj\u0002|\u0018(\u0007g\u0005o"));
           }
           if (this.spr_u201C_.length != 32) {
               normalizedBytes = new byte[32];
               System.arraycopy(this.spr_u201C_, 0, normalizedBytes, 0, this.spr_u201C_.length);
               System.arraycopy(this.spr_u201C_, 0, normalizedBytes, 16, this.spr_u201C_.length);
               this.spr_u201C_ = normalizedBytes;
           }
           if (this.spr_u2026_.length < 32) {
               normalizedBytes = new byte[32];
               System.arraycopy(this.spr_u2026_, 0, normalizedBytes, 0, this.spr_u2026_.length);
               System.arraycopy(this.spr_u2026_, 0, normalizedBytes, this.spr_u2026_.length, normalizedBytes.length - this.spr_u2026_.length);
               this.spr_u2026_ = normalizedBytes;
           }
           this.spr_u201D_ = 0;
           this.spr_u2031_ = 0;
           int[] schedule = new int[2560];
           int n2 = n = 0;
           while (n2 < 32) {
               int n3 = n >> 2;
               int n4 = schedule[n3] | (this.spr_u201C_[n] & 0xFF) << 8 * (n & 3);
               schedule[n3] = n4;
               n2 = ++n;
           }
           int n5 = n = 0;
           while (n5 < 32) {
               int n6 = (n >> 2) + 8;
               int n7 = schedule[n6] | (this.spr_u2026_[n] & 0xFF) << 8 * (n & 3);
               schedule[n6] = n7;
               n5 = ++n;
           }
           int n8 = n = 16;
           while (n8 < 2560) {
               int by = schedule[n - 2];
               int by2 = schedule[n - 15];
               schedule[++n] = (sprhtk.spr_u2550__u201D_(by, 17) ^ sprhtk.spr_u2550__u201D_(by, 19) ^ by >>> 10) + schedule[n - 7] + (sprhtk.spr_u2550__u201D_(by2, 7) ^ sprhtk.spr_u2550__u201D_(by2, 18) ^ by2 >>> 3) + schedule[n - 16] + n;
               n8 = n;
           }
           System.arraycopy(schedule, 512, this.spr_u2020_, 0, 1024);
           System.arraycopy(schedule, 1536, this.spr_u203C_, 0, 1024);
           int n9 = n = 0;
           while (n9 < 4096) {
               this.spr_u2589__u06E9_();
               n9 = ++n;
           }
           this.spr_u2031_ = 0;
       }

   private int spr_u2589__u06E9_() {
      int result;
      int index = this.spr_u2031_ & 0x3FF;
      if (this.spr_u2031_ < 1024) {
         int x = this.spr_u2020_[index - 3 & 0x3FF];
         int y = this.spr_u2020_[index - 1023 & 0x3FF];
         this.spr_u2020_[index] += this.spr_u2020_[index - 10 & 0x3FF]
            + (sprhtk.spr_u2550__u201D_(x, 10) ^ sprhtk.spr_u2550__u201D_(y, 23))
            + this.spr_u203C_[(x ^ y) & 0x3FF];
         x = this.spr_u2020_[index - 12 & 0x3FF];
         result = (this.spr_u203C_[x & 0xFF]
            + this.spr_u203C_[(x >> 8 & 0xFF) + 256]
            + this.spr_u203C_[(x >> 16 & 0xFF) + 512]
            + this.spr_u203C_[(x >> 24 & 0xFF) + 768]) ^ this.spr_u2020_[index];
      } else {
         int x = this.spr_u203C_[index - 3 & 0x3FF];
         int y = this.spr_u203C_[index - 1023 & 0x3FF];
         this.spr_u203C_[index] += this.spr_u203C_[index - 10 & 0x3FF]
            + (sprhtk.spr_u2550__u201D_(x, 10) ^ sprhtk.spr_u2550__u201D_(y, 23))
            + this.spr_u2020_[(x ^ y) & 0x3FF];
         x = this.spr_u203C_[index - 12 & 0x3FF];
         result = (this.spr_u2020_[x & 0xFF]
            + this.spr_u2020_[(x >> 8 & 0xFF) + 256]
            + this.spr_u2020_[(x >> 16 & 0xFF) + 512]
            + this.spr_u2020_[(x >> 24 & 0xFF) + 768]) ^ this.spr_u203C_[index];
      }
      this.spr_u2031_ = this.spr_u2031_ + 1 & 0x7FF;
      return result;
   }

   private static int spr_u2550__u201D_(int arg0, int arg1) {
      return arg0 >>> arg1 | arg0 << -arg1;
   }

   private /* synthetic */ byte spr_u2020__u21A1_() {
        int n;
        if (this.spr_u201D_ == 0) {
            sprhtk sprhtk2 = this;
            n = sprhtk2.spr_u2589__u06E9_();
            sprhtk2.spr_u00B6_[0] = (byte)(n & 0xFF);
            sprhtk2.spr_u00B6_[1] = (byte)((n >>= 8) & 0xFF);
            sprhtk2.spr_u00B6_[2] = (byte)((n >>= 8) & 0xFF);
            sprhtk2.spr_u00B6_[3] = (byte)((n >>= 8) & 0xFF);
        }
        sprhtk sprhtk3 = this;
        n = this.spr_u00B6_[sprhtk3.spr_u201D_];
        this.spr_u201D_ = sprhtk3.spr_u201D_ + 1 & 3;
        return (byte)n;
    }
}
