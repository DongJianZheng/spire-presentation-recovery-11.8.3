package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprzre extends sprgqe {
   private int spr_u203C_;
   private static final byte[] spr_u201D_;
   private final int spr_u2031_;

   @Override
   public int spr_u257A__u21C6_/* $VF was: spr╺⇆ */() {
      return this.spr_u203C_;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u203C_ == 0) {
         return -1;
      }

      int k = Math.min(j, this.spr_u203C_);
      int l;
      if ((l = super.spr_u2031_.read(abyte, i, k)) < 0) {
         throw new EOFException(
            new StringBuilder()
               .insert(0, sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("IeK\u0000aEcGyH-"))
               .append(this.spr_u2031_)
               .append(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("X|\u001ay\u001dp\f3\fa\r}\u001br\fv\u001c3\u001ajX"))
               .append(this.spr_u203C_)
               .toString()
         );
      }

      if ((this.spr_u203C_ -= l) == 0) {
         this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      }

      return l;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() throws IOException {
      if (this.spr_u203C_ == 0) {
         return spr_u201D_;
      }

      byte[] abyte1 = new byte[this.spr_u203C_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if ((this.spr_u203C_ = this.spr_u203C_ - sprbsa.spr_u222F__u201D_/* $VF was: spr∯” */(super.spr_u2031_, abyte)) != 0) {
         throw new EOFException(
            new StringBuilder()
               .insert(0, sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("IeK\u0000aEcGyH-"))
               .append(this.spr_u2031_)
               .append(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("X|\u001ay\u001dp\f3\fa\r}\u001br\fv\u001c3\u001ajX"))
               .append(this.spr_u203C_)
               .toString()
         );
      }

      this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      return abyte;
   }

   public sprzre(InputStream inputstream, int i) {
      super(inputstream, i);
      if (i < 0) {
         throw new IllegalArgumentException(sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("NhGlTdVh\u0000aEcGyH~\u0000cOy\u0000lLaOzEi"));
      }

      this.spr_u203C_ = this.spr_u2031_ = i;
      if (i == 0) {
         this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      }
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u203C_ == 0) {
         return -1;
      }

      int i;
      if ((i = super.spr_u2031_.read()) < 0) {
         throw new EOFException(
            new StringBuilder()
               .insert(0, sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("<V>3\u0014v\u0016t\f{X"))
               .append(this.spr_u2031_)
               .append(sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("-OoJhCy\u0000yRxNnAyEi\u0000oY-"))
               .append(this.spr_u203C_)
               .toString()
         );
      }

      if (--this.spr_u203C_ == 0) {
         this.spr_u2582__u21C6_/* $VF was: spr▂⇆ */(true);
      }

      return i;
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u201D_ = abyte;
   }
}
