package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprdv;
import com.spire.presentation.packages.sprffb;
import com.spire.presentation.packages.sprizc;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprwj;
import com.spire.presentation.packages.sprymk;
public class sprxmk implements sprdv {
   private long spr_u00B6_;
   private sprwj spr_u201C_;
   private byte[] spr_u2018_;
   private static final int spr_u2020_ = 262144;
   private static final long spr_u2026_ = 140737488355328L;
   private spraq spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public sprxmk(spraq spraq, int i, sprwj sprwj, byte[] abyte, byte[] abyte1) {
      if (i > sprymk.spr_u250C__u2446_/* $VF was: spr┌⑆ */(spraq)) {
         throw new IllegalArgumentException(
            sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fU/E;C*U:\u0010-U=E,Y*I~C*B;^9D6\u00107C~^1D~C+@._,D;T~R'\u0010*X;\u0010:U,Y(Q*Y1^~V+^=D7_0")
         );
      }

      if (sprwj.spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() < i) {
         throw new IllegalArgumentException(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Psj<{rqiyt>yphlsne>zqn>o{\u007fknwhg<mhlyp{jt>n{mkulyz"));
      }

      this.spr_u201D_ = i;
      this.spr_u201C_ = sprwj;
      this.spr_u203C_ = spraq;
      byte[] abyte2 = sproze.spr_u2584__u201D_/* $VF was: spr▄” */(this.spr_u2557_/* $VF was: spr╗ */(), abyte1, abyte);
      byte[] abyte4 = new byte[spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte4;
      byte[] abyte3 = new byte[this.spr_u2018_.length];
      boolean flag = true;
      this.spr_u2031_ = abyte3;
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2031_, (byte)1);
      this.spr_u2534__uFE34_/* $VF was: spr┴︴ */(abyte2);
      this.spr_u00B6_ = 1L;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.length * 8;
   }

   @Override
   public int spr_u2554_/* $VF was: spr╔ */(byte[] abyte, byte[] abyte1, boolean i) {
      int j;
      if ((j = abyte.length * 8) > 262144) {
         throw new IllegalArgumentException(
            sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("~+]<U,\u00101V~R7D-\u0010.U,\u0010,U/E;C*\u00102Y3Y*U:\u0010*_~\u0002h\u0002o\u0004j")
         );
      }

      if (this.spr_u00B6_ > 140737488355328L) {
         return -1;
      }

      if (i) {
         this.spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(abyte1);
         abyte1 = null;
      }

      if (abyte1 != null) {
         this.spr_u2534__uFE34_/* $VF was: spr┴︴ */(abyte1);
      }

      byte[] abyte3 = new byte[abyte.length];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      int k = abyte.length / this.spr_u2031_.length;
      int i1 = 0;
      this.spr_u203C_.spr_u2547__u2013_/* $VF was: spr╇– */(new sprtpk(this.spr_u2018_));

      for (int l = 0; i1 < k; i1 = l) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, 0);
         int j1 = l * this.spr_u2031_.length;
         l++;
         System.arraycopy(this.spr_u2031_, 0, abyte2, j1, this.spr_u2031_.length);
      }

      if (k * this.spr_u2031_.length < abyte2.length) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, 0);
         System.arraycopy(this.spr_u2031_, 0, abyte2, k * this.spr_u2031_.length, abyte2.length - k * this.spr_u2031_.length);
      }

      this.spr_u2534__uFE34_/* $VF was: spr┴︴ */(abyte1);
      this.spr_u00B6_++;
      System.arraycopy(abyte2, 0, abyte, 0, abyte.length);
      return j;
   }

   @Override
   public void spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(byte[] abyte) {
      this.spr_u2534__uFE34_/* $VF was: spr┴︴ */(sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(this.spr_u2557_/* $VF was: spr╗ */(), abyte));
      this.spr_u00B6_ = 1L;
   }

   private void spr_u2534__uFE34_(byte[] arg0) {
      this.spr_u2528__uFE3B_(arg0, (byte)0);
      if (arg0 != null) {
         this.spr_u2528__uFE3B_(arg0, (byte)1);
      }

   }

   private /* synthetic */ byte[] spr_u2557_() {
        byte[] byArray = this.spr_u201C_.spr_u2557_();
        if (byArray.length < (this.spr_u201D_ + 7) / 8) {
            throw new IllegalStateException(sprizc.spr_u2156__u201C_((String)"Wrmixzw\u007fwyph>yphlsne>llshuzyz<|e>yphlsne>oqil\u007f{"));
        }
        return byArray;
    }

   private /* synthetic */ void spr_u2528__uFE3B_(byte[] arg0, byte arg1) {
        sprxmk sprxmk2 = this;
        sprxmk2.spr_u203C_.spr_u2547__u2013_((sprbj)new sprtpk(this.spr_u2018_));
        sprxmk2.spr_u203C_.spr_u2449_(this.spr_u2031_, 0, this.spr_u2031_.length);
        this.spr_u203C_.spr_u244A_(arg1);
        if (arg0 != null) {
            this.spr_u203C_.spr_u2449_(arg0, 0, arg0.length);
        }
        sprxmk sprxmk3 = this;
        sprxmk3.spr_u203C_.spr_u257E_(sprxmk3.spr_u2018_, 0);
        this.spr_u203C_.spr_u2547__u2013_((sprbj)new sprtpk(this.spr_u2018_));
        sprxmk3.spr_u203C_.spr_u2449_(this.spr_u2031_, 0, this.spr_u2031_.length);
        sprxmk sprxmk4 = this;
        sprxmk4.spr_u203C_.spr_u257E_(sprxmk4.spr_u2031_, 0);
    }
}
