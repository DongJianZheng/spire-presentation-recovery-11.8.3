package com.spire.presentation.packages;

public class sprgnd implements sprff {
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private boolean spr_u2026_;
   private byte[] spr_u203C_;
   private sprff spr_u201D_ = null;
   private int spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      boolean flag = this.spr_u2026_;
      this.spr_u2026_ = (boolean)i;
      if (sprt instanceof sprnjd) {
         sprnjd sprnjd;
         byte[] abyte;
         if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()).length != this.spr_u2031_) {
            throw new IllegalArgumentException(
               sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("L*L0L%I-V%Q-J*\u00052@'Q+WdH1V0\u0005&@dQ,@dV%H!\u0005(@*B0MdD7\u0005&I+F/\u00057L>@")
            );
         }

         System.arraycopy(abyte, 0, this.spr_u2020_, 0, abyte.length);
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprnjd.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprnjd.spr_u25D1_/* $VF was: spr◑ */());
            return;
         }

         if (flag != i) {
            throw new IllegalArgumentException(sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pq}~|d3s{q}wv0v~pbj`gy}w3cgqgu3gzd{\u007ffd3`a\u007feywy}w3{vi="));
         }
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprt != null) {
            this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
            return;
         }

         if (flag != i) {
            throw new IllegalArgumentException(
               sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("F%K*J0\u0005'M%K#@d@*F6\\4Q-K#\u00057Q%Q!\u00053L0M+P0\u00054W+S-A-K#\u0005/@=\u000b")
            );
         }
      }
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append(sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("?PRP")).toString();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      return this.spr_u2026_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u2020_, 0, this.spr_u2018_, 0, this.spr_u2020_.length);
      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203C_, (byte)0);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprgnd(sprff sprff) {
      this.spr_u201D_ = sprff;
      this.spr_u2031_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte2 = new byte[this.spr_u2031_];
      boolean flag2 = true;
      this.spr_u2020_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[this.spr_u2031_];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201D_;
   }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
           int n;
           if (arg1 + this.spr_u2031_ > arg0.length) {
               throw new sprjkd(sprxvh.spr_u2156__u201C_("y}`fd3rfvuua0g\u007f|0`x|bg"));
           }
           int n2 = n = 0;
           while (n2 < this.spr_u2031_) {
               int n3 = n;
               byte by = (byte)(this.spr_u2018_[n3] ^ arg0[arg1 + n]);
               this.spr_u2018_[n3] = by;
               n2 = ++n;
           }
           sprgnd sprgnd2 = this;
           n = sprgnd2.spr_u201D_.spr_u2543_(sprgnd2.spr_u2018_, 0, arg2, arg3);
           System.arraycopy(arg2, arg3, this.spr_u2018_, 0, this.spr_u2018_.length);
           return n;
       }

       private /* synthetic */ int spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
           int n;
           if (arg1 + this.spr_u2031_ > arg0.length) {
               throw new sprjkd(sproqj.spr_u2156__u201C_("-K4P0\u0005&P\"C!WdQ+JdV,J6Q"));
           }
           System.arraycopy(arg0, arg1, this.spr_u203C_, 0, this.spr_u2031_);
           int n2 = this.spr_u201D_.spr_u2543_(arg0, arg1, arg2, arg3);
           int n3 = n = 0;
           while (n3 < this.spr_u2031_) {
               int n4 = arg3 + n;
               byte by = (byte)(arg2[n4] ^ this.spr_u2018_[n]);
               arg2[n4] = by;
               n3 = ++n;
           }
           sprgnd sprgnd2 = this;
           byte[] byArray = sprgnd2.spr_u2018_;
           sprgnd2.spr_u2018_ = sprgnd2.spr_u203C_;
           sprgnd2.spr_u203C_ = byArray;
           return n2;
       }
}
