package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprafk extends InputStream {
   public final byte[] spr_u2019_;
   public int spr_u00B6_;
   public boolean spr_u201C_;
   public long spr_u2018_;
   public final InputStream spr_u2020_;
   public int spr_u2026_;
   public final OutputStream spr_u203C_;
   public final Long spr_u201D_;
   public final byte[] spr_u2031_;

   @Override
   public void close() throws IOException {
      this.spr_u2020_.close();
   }

   public sprafk(InputStream inputstream, Long olong) {
      byte[] abyte1 = new byte[1024];
      boolean flag1 = true;
      this.spr_u2019_ = abyte1;
      byte[] abyte = new byte[768];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2020_ = inputstream;
      this.spr_u203C_ = new sprrkk(this);
      this.spr_u201D_ = olong;
   }

   public int spr_u2109__u2444_/* $VF was: spr℉⑄ */() throws IOException {
      int i = 0;
      int j = 0;

      while (this.spr_u201D_ == null || this.spr_u2018_ <= this.spr_u201D_) {
         int k;
         if ((i = this.spr_u2020_.read()) < 33 && i != 13 && i != 10) {
            if (i >= 0) {
               this.spr_u2018_++;
            }

            k = i;
         } else {
            if (j >= this.spr_u2019_.length) {
               throw new IOException(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jhgsli}']uhizalu)Bgdfc`in+)ehtl1='engb)klinsa'7'87;3"));
            }

            int l = j;
            byte b0 = (byte)i;
            j++;
            this.spr_u2019_[l] = b0;
            this.spr_u2018_++;
            k = i;
         }

         if (k <= -1 || j >= this.spr_u2019_.length || i == 10) {
            sprafk sprafk;
            if (j > 0) {
               try {
                  sprtue.spr_u2013_/* $VF was: spr– */(this.spr_u2019_, 0, j, this.spr_u203C_);
               } catch (Exception exception) {
                  throw new IOException(
                     new StringBuilder()
                        .insert(
                           0,
                           sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "\u0018\u0010?\u001a8\u0010|7=\u00069ChU\u001f\u001a2\u00019\u001b(X\b\u0007=\u001b/\u00139\u0007q02\u00163\u00115\u001b;O|"
                           )
                        )
                        .append(exception)
                        .toString()
                  );
               }

               sprafk = this;
            } else {
               if (i == -1) {
                  return -1;
               }

               sprafk = this;
            }

            return sprafk.spr_u00B6_;
         }
      }

      return -1;
   }

   public sprafk(InputStream inputstream) {
      this(inputstream, null);
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u2026_ == this.spr_u00B6_) {
         this.spr_u2026_ = 0;
         this.spr_u00B6_ = 0;
         int i;
         if ((i = this.spr_u2109__u2444_/* $VF was: spr℉⑄ */()) == -1) {
            return i;
         }
      }

      return this.spr_u2031_[this.spr_u2026_++] & 0xFF;
   }
}
