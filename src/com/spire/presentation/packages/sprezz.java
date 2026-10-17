package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprezz extends OutputStream {
   private boolean spr_u00AE_;
   private final byte[] spr_u00A9_;
   private static final int spr_u2019_ = 262144;
   private final sprabaa spr_u00B6_;
   private static final int spr_u201C_ = 32768;
   private int spr_u2018_;
   private int spr_u2020_;
   private final sprntz spr_u2026_;
   private final sprtuz spr_u203C_;
   private final OutputStream spr_u201D_;
   private final sprlsz spr_u2031_;

   public sprezz(OutputStream outputstream, sprabaa sprabaa, sprlsz sprlsz) throws IOException {
      this.spr_u00B6_ = sprabaa;
      this.spr_u201D_ = outputstream;
      this.spr_u2031_ = sprlsz;
      this.spr_u203C_ = new sprtuz(outputstream);
      byte[] abyte = new byte[32768 + sprlsz.spr_u00AE_];
      boolean flag = true;
      this.spr_u00A9_ = abyte;
      this.spr_u2026_ = sprfuz.spr_u2556__u25A0_/* $VF was: spr╖■ */(sprabaa.spr_u2031_);
      sprfuz.spr_u3020__u25A0_/* $VF was: spr〠■ */(sprabaa.spr_u2031_, this.spr_u203C_);
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u00AE_) {
         this.spr_u00AE_ = true;
         sprezz sprezz;
         if (this.spr_u2018_ > this.spr_u2020_) {
            sprezz = this;
            this.spr_u25A2__u25A0_/* $VF was: spr▢■ */(true);
         } else {
            sprezz = this;
            sprfuz.spr_u2536__u25A1_/* $VF was: spr┶□ */(this.spr_u203C_, true);
         }

         sprfuz.spr_u322E__u20DE__u25A0_/* $VF was: spr㈮⃞■ */(sprezz.spr_u00B6_.spr_u2031_, this.spr_u203C_, this.spr_u2026_);
         this.spr_u201D_.close();
      }
   }

   public sprezz(OutputStream outputstream, sprabaa sprabaa) throws IOException {
      this(outputstream, sprabaa, new sprlsz(262144));
   }

   @Override
   public void flush() throws IOException {
      if (this.spr_u00AE_) {
         throw new IllegalStateException(sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015w\u000bq\u0007%\u0003c\u0016`\u0010%\u0001i\rv\u0007"));
      }

      if (this.spr_u2018_ > this.spr_u2020_) {
         this.spr_u25A2__u25A0_/* $VF was: spr▢■ */(false);
      }

      sprfuz.spr_u2536__u25A1_/* $VF was: spr┶□ */(this.spr_u203C_, false);
      this.spr_u203C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
      this.spr_u201D_.flush();
   }

   public sprezz(OutputStream outputstream) throws IOException {
      this(outputstream, new sprabaa());
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.write(abyte, 0, abyte.length);
   }

   @Override
   public void write(int i) throws IOException {
      if (this.spr_u00AE_) {
         throw new IllegalStateException(sprimp.spr_u2156__u201C_/* $VF was: spr⅖“ */("n p&|rx4m7krz>v!|"));
      }

      this.spr_u00A9_[this.spr_u2018_++] = (byte)i;
      int a = this.spr_u2031_.spr_u00AE_ + this.spr_u2020_;
      if (this.spr_u2018_ == a) {
         this.spr_u25A2__u25A0_/* $VF was: spr▢■ */(false);
      }
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u00AE_) {
         throw new IllegalStateException(sprhsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015w\u000bq\u0007%\u0003c\u0016`\u0010%\u0001i\rv\u0007"));
      }

      int k = i;
      int l = j;

      while (l > 0) {
         int a;
         int j1 = (a = this.spr_u2031_.spr_u00AE_ + this.spr_u2020_) - this.spr_u2018_;
         if (l < j1) {
            j1 = l;
         }

         System.arraycopy(abyte, k, this.spr_u00A9_, this.spr_u2018_, j1);
         k += j1;
         l -= j1;
         this.spr_u2018_ += j1;
         if (this.spr_u2018_ == a) {
            this.spr_u25A2__u25A0_/* $VF was: spr▢■ */(false);
         }
      }
   }

   private void spr_u25A2__u25A0_(boolean isLast) throws IOException {
      try {
         sprpuz.spr_u2543__u25A1_(this.spr_u2031_, this.spr_u00B6_, this.spr_u00A9_, this.spr_u2020_, this.spr_u2018_, (boolean)isLast, this.spr_u203C_);
         this.spr_u2026_.spr_u2449_(this.spr_u00A9_, this.spr_u2020_, this.spr_u2018_ - this.spr_u2020_);
      } catch (sproaaa a) {
         throw new IOException(a);
      }

      sprezz var10000;
      if (this.spr_u2018_ > 32768) {
         var10000 = this;
         System.arraycopy(this.spr_u00A9_, this.spr_u2018_ - '耀', this.spr_u00A9_, 0, 32768);
         this.spr_u2020_ = 32768;
      } else {
         var10000 = this;
         this.spr_u2020_ = this.spr_u2018_;
      }

      var10000.spr_u2018_ = this.spr_u2020_;
   }
}
