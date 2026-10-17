package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public final class sprtuz {
   private final OutputStream spr_u2018_;
   private int spr_u2020_;
   public static final int spr_u2026_ = 4096;
   private int spr_u203C_;
   public int spr_u201D_;
   private final byte[] spr_u2031_;

   public void spr_u2544__u25A0_/* $VF was: spr╄■ */(int i, int j) {
      sprtuz sprtuz = this;
      this.spr_u2020_ = this.spr_u2020_ | i << this.spr_u203C_;

      for (this.spr_u203C_ += j; sprtuz.spr_u203C_ >= 8; this.spr_u2020_ >>= 8) {
         this.spr_u2031_[this.spr_u201D_++] = (byte)this.spr_u2020_;
         sprtuz = this;
         this.spr_u203C_ -= 8;
      }

      if (this.spr_u201D_ >= 4096) {
         try {
            this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         } catch (IOException ioexception) {
            throw new sproaaa(sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bz$w(\u007fmo\";=n>smt8o=n9"), ioexception);
         }
      }
   }

   public void spr_u251A__u25A0_/* $VF was: spr┚■ */() {
      int a;
      if ((a = 8 - (this.spr_u203C_ & 7)) != 8) {
         this.spr_u2544__u25A0_/* $VF was: spr╄■ */(0, a);
      }
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      int a = this.spr_u201D_ > 4096 ? 4096 : this.spr_u201D_;
      this.spr_u2018_.write(this.spr_u2031_, 0, a);
      this.spr_u201D_ -= a;
      this.spr_u2031_[0] = this.spr_u2031_[4096];
   }

   public sprtuz(OutputStream outputstream) {
      byte[] abyte = new byte[4097];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2018_ = outputstream;
   }
}
