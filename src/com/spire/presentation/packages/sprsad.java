package com.spire.presentation.packages;


import com.spire.presentation.packages.spravy;
import com.spire.presentation.packages.sprbe;
import com.spire.presentation.packages.spref;
import com.spire.presentation.packages.sprkto;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.sprzra;
import com.spire.presentation.packages.sprzrc;
public class sprsad implements spref {
   private static final long spr_u201C_ = 140737488355328L;
   private byte[] spr_u2018_;
   private long spr_u2020_;
   private static final int spr_u2026_ = 262144;
   private spruc spr_u203C_;
   private sprbe spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(byte[] abyte) {
      this.spr_u2534__uFE34_/* $VF was: spr┴︴ */(sprzra.spr_u2339__u2021_/* $VF was: spr⌹‡ */(this.spr_u201D_.spr_u2557_/* $VF was: spr╗ */(), abyte));
      this.spr_u2020_ = 1L;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2018_.length * 8;
   }

   public sprsad(spruc spruc, int i, sprbe sprbe, byte[] abyte, byte[] abyte1) {
      if (i > sprzrc.spr_uFE34__uFE3B_/* $VF was: spr︴︻ */(spruc)) {
         throw new IllegalArgumentException(
            spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "h\rK\u001d_\u001bN\r^HI\rY\u001dH\u0001N\u0011\u001a\u001bN\u001a_\u0006]\u001cRHS\u001b\u001a\u0006U\u001c\u001a\u001bO\u0018J\u0007H\u001c_\f\u001a\nCHN\u0000_H^\rH\u0001L\tN\u0001U\u0006\u001a\u000eO\u0006Y\u001cS\u0007T"
            )
         );
      }

      if (sprbe.spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() < i) {
         throw new IllegalArgumentException(sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019*#e2+800-w 91%*'<w#87w62&\"7>1.e$1% 9\"#-w724\",% 3"));
      }

      this.spr_u201D_ = sprbe;
      this.spr_u203C_ = spruc;
      byte[] abyte2 = sprzra.spr_u2584__u201D_/* $VF was: spr▄” */(sprbe.spr_u2557_/* $VF was: spr╗ */(), abyte1, abyte);
      byte[] abyte4 = new byte[spruc.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      this.spr_u2031_ = abyte4;
      byte[] abyte3 = new byte[this.spr_u2031_.length];
      boolean flag = true;
      this.spr_u2018_ = abyte3;
      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2018_, (byte)1);
      this.spr_u2534__uFE34_/* $VF was: spr┴︴ */(abyte2);
      this.spr_u2020_ = 1L;
   }

   @Override
   public int spr_u2554_/* $VF was: spr╔ */(byte[] abyte, byte[] abyte1, boolean i) {
      int j;
      if ((j = abyte.length * 8) > 262144) {
         throw new IllegalArgumentException(
            spravy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&O\u0005X\rHHU\u000e\u001a\nS\u001cIHJ\rHHH\rK\u001d_\u001bNHV\u0001W\u0001N\r^HN\u0007\u001aZ\fZ\u000b\\\u000e")
         );
      }

      if (this.spr_u2020_ > 140737488355328L) {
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
      int k = abyte.length / this.spr_u2018_.length;
      int i1 = 0;
      this.spr_u203C_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(this.spr_u2031_));

      for (int l = 0; i1 < k; i1 = l) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2018_, 0, this.spr_u2018_.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2018_, 0);
         int j1 = l * this.spr_u2018_.length;
         l++;
         System.arraycopy(this.spr_u2018_, 0, abyte2, j1, this.spr_u2018_.length);
      }

      if (k * this.spr_u2018_.length < abyte2.length) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2018_, 0, this.spr_u2018_.length);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2018_, 0);
         System.arraycopy(this.spr_u2018_, 0, abyte2, k * this.spr_u2018_.length, abyte2.length - k * this.spr_u2018_.length);
      }

      this.spr_u2534__uFE34_/* $VF was: spr┴︴ */(abyte1);
      this.spr_u2020_++;
      System.arraycopy(abyte2, 0, abyte, 0, abyte.length);
      return j;
   }

   private void spr_u2534__uFE34_(byte[] arg0) {
      this.spr_u2528__uFE3B_(arg0, (byte)0);
      if (arg0 != null) {
         this.spr_u2528__uFE3B_(arg0, (byte)1);
      }

   }

   private /* synthetic */ void spr_u2528__uFE3B_(byte[] arg0, byte arg1) {
        sprsad sprsad2 = this;
        sprsad2.spr_u203C_.spr_u25A2__uFEFF__u2014_((sprt)new sprnld(this.spr_u2031_));
        sprsad2.spr_u203C_.spr_u2449_(this.spr_u2018_, 0, this.spr_u2018_.length);
        this.spr_u203C_.spr_u244A_(arg1);
        if (arg0 != null) {
            this.spr_u203C_.spr_u2449_(arg0, 0, arg0.length);
        }
        sprsad sprsad3 = this;
        sprsad3.spr_u203C_.spr_u257E_(sprsad3.spr_u2031_, 0);
        this.spr_u203C_.spr_u25A2__uFEFF__u2014_((sprt)new sprnld(this.spr_u2031_));
        sprsad3.spr_u203C_.spr_u2449_(this.spr_u2018_, 0, this.spr_u2018_.length);
        sprsad sprsad4 = this;
        sprsad4.spr_u203C_.spr_u257E_(sprsad4.spr_u2018_, 0);
    }
}
