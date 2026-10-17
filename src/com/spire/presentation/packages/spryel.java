package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprjyc;
import com.spire.presentation.packages.sprmcl;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprttk;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprugl;
import com.spire.presentation.packages.sprvqo;
import com.spire.presentation.packages.sprwdl;
import com.spire.presentation.packages.sprwjl;
public class spryel implements sprpl {
   private static final int spr_u00A9_ = 4;
   private final int spr_u2019_;
   private final byte[] spr_u00B6_;
   private final int spr_u201C_;
   private final int[] spr_u2018_;
   private final int spr_u2020_;
   private String spr_u2026_;
   private static final int spr_u203C_ = 16;
   private final int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (i > abyte.length - j) {
         throw new sprddl(
            new StringBuilder()
               .insert(0, this.spr_u2026_)
               .append(sprvqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("W8\u0019!\u0002%W3\u00027\u00114\u0005q\u0003>\u0018q\u00049\u0018#\u0003"))
               .toString()
         );
      }

      if (j >= 1) {
         int k = 16 - this.spr_u2031_;
         if (j <= k) {
            System.arraycopy(abyte, i, this.spr_u00B6_, this.spr_u2031_, j);
            this.spr_u2031_ += j;
         } else {
            int l = 0;
            if (this.spr_u2031_ > 0) {
               System.arraycopy(abyte, i, this.spr_u00B6_, this.spr_u2031_, k);
               this.spr_u250A_/* $VF was: spr┊ */(this.spr_u00B6_, 0, this.spr_u2019_);
               l += k;
            }

            int i1;
            for (int j1 = j; (i1 = j1 - l) > 16; j1 = j) {
               int k1 = i + l;
               l += 16;
               this.spr_u250A_/* $VF was: spr┊ */(abyte, k1, this.spr_u2019_);
            }

            System.arraycopy(abyte, i + l, this.spr_u00B6_, 0, i1);
            this.spr_u2031_ = i1;
         }
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2031_ == 16) {
         this.spr_u250A_/* $VF was: spr┊ */(this.spr_u00B6_, 0, this.spr_u2019_);
         this.spr_u2031_ = 0;
      }

      this.spr_u00B6_[this.spr_u2031_++] = (byte)i;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      if (i > abyte.length - this.spr_u2020_) {
         throw new sprwjl(
            new StringBuilder().insert(0, this.spr_u2026_).append(sprjyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("-QcHxL-Zx^k]\u007f\u0018yWb\u0018~PbJy")).toString()
         );
      }

      if (this.spr_u2031_ < 16) {
         spryel spryel = this;
         this.spr_u2018_[(this.spr_u201D_ >> 1) - 1] = this.spr_u2018_[(this.spr_u201D_ >> 1) - 1] ^ 16777216;

         for (this.spr_u00B6_[this.spr_u2031_] = -128; ++spryel.spr_u2031_ < 16; this.spr_u00B6_[this.spr_u2031_] = 0) {
            spryel = this;
         }
      } else {
         this.spr_u2018_[(this.spr_u201D_ >> 1) - 1] = this.spr_u2018_[(this.spr_u201D_ >> 1) - 1] ^ 33554432;
      }

      this.spr_u250A_/* $VF was: spr┊ */(this.spr_u00B6_, 0, this.spr_u201C_);
      sprpxe.spr_u258C__u222C_/* $VF was: spr▌∬ */(this.spr_u2018_, 0, 4, abyte, i);
      spryel spryelx;
      if (this.spr_u201D_ == 16) {
         sprttk.spr_u258A__u2449_/* $VF was: spr▊⑉ */(sprwdl.spr_u2584__u2022_/* $VF was: spr▄• */(), this.spr_u2018_, this.spr_u2019_);
         sprpxe.spr_u258C__u222C_/* $VF was: spr▌∬ */(this.spr_u2018_, 0, 4, abyte, i + 16);
         sprwdl sprwdl = com.spire.presentation.packages.sprwdl.spr_u2584__u2022_/* $VF was: spr▄• */();
         spryelx = this;
         sprttk.spr_u258A__u2449_/* $VF was: spr▊⑉ */(sprwdl, this.spr_u2018_, this.spr_u2019_);
         sprpxe.spr_u258C__u222C_/* $VF was: spr▌∬ */(this.spr_u2018_, 0, 4, abyte, i + 32);
      } else {
         sprttk.spr_u233A__u2449_/* $VF was: spr⌺⑉ */(sprwdl.spr_u2584__u2022_/* $VF was: spr▄• */(), this.spr_u2018_, this.spr_u2019_);
         spryelx = this;
         sprpxe.spr_u258C__u222C_/* $VF was: spr▌∬ */(this.spr_u2018_, 0, 4, abyte, i + 16);
      }

      spryelx.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2020_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public spryel(sprmcl sprmcl) {
      byte[] abyte = new byte[16];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte;
      this.spr_u2031_ = 0;
      spryel spryel;
      switch (sprugl.spr_u2031_[sprmcl.ordinal()]) {
         case 1:
            spryel = this;


            this.spr_u2026_ = "ESCH-256";
            this.spr_u2020_ = 32;
            this.spr_u2019_ = 7;
            this.spr_u201C_ = 11;
            this.spr_u201D_ = 12;
            break;
         case 2:
            spryel = this;
            this.spr_u2026_ = "ESCH-384";
            this.spr_u2020_ = 48;
            this.spr_u2019_ = 8;
            this.spr_u201C_ = 12;
            this.spr_u201D_ = 16;
            break;
         default:
            throw new IllegalArgumentException(
               sprvqo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ">?\u00010\u001b8\u0013q\u00134\u00118\u00198\u00038\u0018?W>\u0011q$\u0012?\u00066\u0014:\u001cW8\u0019\"\u00030\u00192\u0012"
               )
            );
      }

      int[] aint = new int[this.spr_u201D_];
      boolean flag = true;
      this.spr_u2018_ = aint;
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 16;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sproze.spr_u322F__u20E0__u201D_/* $VF was: spr㈯⃠” */(this.spr_u2018_, 0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00B6_, (byte)0);
      this.spr_u2031_ = 0;
   }

   private void spr_u250A_(byte[] arg0, int arg1, int arg2) {
      int var4 = sprpxe.spr_u2503__u201D_(arg0, arg1);
      int var5 = sprpxe.spr_u2503__u201D_(arg0, arg1 + 4);
      int var6 = sprpxe.spr_u2503__u201D_(arg0, arg1 + 8);
      int var7 = sprpxe.spr_u2503__u201D_(arg0, arg1 + 12);
      int var8 = spr_u2153__u2449_(var4 ^ var6);
      int var9 = spr_u2153__u2449_(var5 ^ var7);
      int[] var10006 = this.spr_u2018_;
      var10006[0] ^= var4 ^ var9;
      int[] var10005 = this.spr_u2018_;
      var10005[1] ^= var5 ^ var8;
      int[] var10004 = this.spr_u2018_;
      var10004[2] ^= var6 ^ var9;
      int[] var10003 = this.spr_u2018_;
      var10003[3] ^= var7 ^ var8;
      int[] var10002 = this.spr_u2018_;
      var10002[4] ^= var9;
      int[] var10001 = this.spr_u2018_;
      var10001[5] ^= var8;
      if (this.spr_u201D_ == 16) {
         var10001 = this.spr_u2018_;
         var10001[6] ^= var9;
         int[] var10000 = this.spr_u2018_;
         var10000[7] ^= var8;
         sprttk.spr_u258A__u2449_(sprwdl.spr_u2584__u2022_(), this.spr_u2018_, arg2);
      } else {
         sprttk.spr_u233A__u2449_(sprwdl.spr_u2584__u2022_(), this.spr_u2018_, arg2);
      }
   }

   private static /* synthetic */ int spr_u2153__u2449_(int arg0) {
        return spruaf.spr_u2550__u201D_((int)arg0, (int)16) ^ arg0 & 0xFFFF;
    }
}
