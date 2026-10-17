package com.spire.presentation.packages;


import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprqk;
import com.spire.presentation.packages.sprsxy;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruuc;
public class sprgkd implements sprqk {
   private byte[] spr_u00B6_;
   private boolean spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private int[] spr_u2026_;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      if (!this.spr_u201C_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nQEK\nVDV^VKSCLO[")).toString()
         );
      }

      if (i + j > abyte.length) {
         throw new sprjkd(
            spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\u0007\u0001\u001c\u0005I\u0013\u001c\u0017\u000f\u0014\u001bQ\u001d\u001e\u0006Q\u001a\u0019\u0006\u0003\u001d"
            )
         );
      }

      if (k + j > abyte1.length) {
         throw new spreid(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P_KZJ^\u001fHJLYOM\nKEP\nLBPXK"));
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
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9*\\[D_");
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      sprt sprtx = sprt;
      sprt sprtxx;
      if (sprt instanceof sprnjd) {
         this.spr_u2018_ = ((sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */();
         sprtxx = sprtx = ((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */();
      } else {
         byte[] abyte = new byte[0];
         boolean flag = true;
         this.spr_u2018_ = abyte;
         sprtxx = sprtx;
      }

      if (sprtxx instanceof sprnld) {
         this.spr_u2020_ = ((sprnld)sprtx).spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u2523__u2013_/* $VF was: spr┣– */();
         this.spr_u201C_ = true;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("vDIKSC[\nOKMKROKOM\nOKLYZN\u001f^P\nwi\r\u001f\t\nVDV^\u001f\u0007\u001f"))
               .append(sprt.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      return (byte)(i ^ this.spr_u2020__u21A1_/* $VF was: spr†↡ */());
   }

   public sprgkd() {
      int[] aint1 = new int[1024];
      boolean flag2 = true;
      this.spr_u201D_ = aint1;
      int[] aint = new int[1024];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = 0;
      byte[] abyte = new byte[4];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte;
      this.spr_u203C_ = 0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           int n;
           byte[] normalizedBytes;

           if (this.spr_u2020_.length != 32 && this.spr_u2020_.length != 16) {
               throw new IllegalArgumentException(sprsxy.spr_u2156__u201C_((String)"kBZ\nTOF\nR_L^\u001fHZ\n\u000e\u0018\u0007\u0005\r\u001f\t\n]CKY\u001fFPDX"));
           }
           if (this.spr_u2018_.length < 16) {
               throw new IllegalArgumentException(spruuc.spr_u2156__u201C_((String)"=\u0019\fQ 'I\u001c\u001c\u0002\u001dQ\u000b\u0014I\u0010\u001dQ\u0005\u0014\b\u0002\u001dQXCQQ\u000b\u0018\u001d\u0002I\u001d\u0006\u001f\u000e"));
           }
           if (this.spr_u2020_.length != 32) {
               normalizedBytes = new byte[32];
               System.arraycopy(this.spr_u2020_, 0, normalizedBytes, 0, this.spr_u2020_.length);
               System.arraycopy(this.spr_u2020_, 0, normalizedBytes, 16, this.spr_u2020_.length);
               this.spr_u2020_ = normalizedBytes;
           }
           if (this.spr_u2018_.length < 32) {
               normalizedBytes = new byte[32];
               System.arraycopy(this.spr_u2018_, 0, normalizedBytes, 0, this.spr_u2018_.length);
               System.arraycopy(this.spr_u2018_, 0, normalizedBytes, this.spr_u2018_.length, normalizedBytes.length - this.spr_u2018_.length);
               this.spr_u2018_ = normalizedBytes;
           }
           this.spr_u203C_ = 0;
           this.spr_u2031_ = 0;
           int[] schedule = new int[2560];
           int n2 = n = 0;
           while (n2 < 32) {
               int n3 = n >> 2;
               int n4 = schedule[n3] | (this.spr_u2020_[n] & 0xFF) << 8 * (n & 3);
               schedule[n3] = n4;
               n2 = ++n;
           }
           int n5 = n = 0;
           while (n5 < 32) {
               int n6 = (n >> 2) + 8;
               int n7 = schedule[n6] | (this.spr_u2018_[n] & 0xFF) << 8 * (n & 3);
               schedule[n6] = n7;
               n5 = ++n;
           }
           int n8 = n = 16;
           while (n8 < 2560) {
               int by = schedule[n - 2];
               int by2 = schedule[n - 15];
               schedule[++n] = (sprgkd.spr_u2550__u201D_(by, 17) ^ sprgkd.spr_u2550__u201D_(by, 19) ^ by >>> 10) + schedule[n - 7] + (sprgkd.spr_u2550__u201D_(by2, 7) ^ sprgkd.spr_u2550__u201D_(by2, 18) ^ by2 >>> 3) + schedule[n - 16] + n;
               n8 = n;
           }
           System.arraycopy(schedule, 512, this.spr_u201D_, 0, 1024);
           System.arraycopy(schedule, 1536, this.spr_u2026_, 0, 1024);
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
         int x = this.spr_u201D_[index - 3 & 0x3FF];
         int y = this.spr_u201D_[index - 1023 & 0x3FF];
         this.spr_u201D_[index] += this.spr_u201D_[index - 10 & 0x3FF]
            + (sprgkd.spr_u2550__u201D_(x, 10) ^ sprgkd.spr_u2550__u201D_(y, 23))
            + this.spr_u2026_[(x ^ y) & 0x3FF];
         x = this.spr_u201D_[index - 12 & 0x3FF];
         result = (this.spr_u2026_[x & 0xFF]
            + this.spr_u2026_[(x >> 8 & 0xFF) + 256]
            + this.spr_u2026_[(x >> 16 & 0xFF) + 512]
            + this.spr_u2026_[(x >> 24 & 0xFF) + 768]) ^ this.spr_u201D_[index];
      } else {
         int x = this.spr_u2026_[index - 3 & 0x3FF];
         int y = this.spr_u2026_[index - 1023 & 0x3FF];
         this.spr_u2026_[index] += this.spr_u2026_[index - 10 & 0x3FF]
            + (sprgkd.spr_u2550__u201D_(x, 10) ^ sprgkd.spr_u2550__u201D_(y, 23))
            + this.spr_u201D_[(x ^ y) & 0x3FF];
         x = this.spr_u2026_[index - 12 & 0x3FF];
         result = (this.spr_u201D_[x & 0xFF]
            + this.spr_u201D_[(x >> 8 & 0xFF) + 256]
            + this.spr_u201D_[(x >> 16 & 0xFF) + 512]
            + this.spr_u201D_[(x >> 24 & 0xFF) + 768]) ^ this.spr_u2026_[index];
      }
      this.spr_u2031_ = this.spr_u2031_ + 1 & 0x7FF;
      return result;
   }

   private static int spr_u2550__u201D_(int arg0, int arg1) {
      return arg0 >>> arg1 | arg0 << -arg1;
   }

   private /* synthetic */ byte spr_u2020__u21A1_() {
        int n;
        if (this.spr_u203C_ == 0) {
            sprgkd sprgkd2 = this;
            n = sprgkd2.spr_u2589__u06E9_();
            sprgkd2.spr_u00B6_[0] = (byte)(n & 0xFF);
            sprgkd2.spr_u00B6_[1] = (byte)((n >>= 8) & 0xFF);
            sprgkd2.spr_u00B6_[2] = (byte)((n >>= 8) & 0xFF);
            sprgkd2.spr_u00B6_[3] = (byte)((n >>= 8) & 0xFF);
        }
        sprgkd sprgkd3 = this;
        n = this.spr_u00B6_[sprgkd3.spr_u203C_];
        this.spr_u203C_ = sprgkd3.spr_u203C_ + 1 & 3;
        return (byte)n;
    }
}
