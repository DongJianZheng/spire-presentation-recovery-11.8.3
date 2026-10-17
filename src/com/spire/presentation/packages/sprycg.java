package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class sprycg implements sprjn {
   private final byte[] spr_u203C_;
   private final sprsuf spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u201D_.spr_u2583_/* $VF was: spr▃ */())
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u2031_)
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u203C_)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public byte[] spr_u3181_() {
      return this.spr_u203C_;
   }

   public sprsuf spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return this.spr_u2031_;
   }

   public static sprycg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws IOException {
      if (object instanceof sprycg) {
         return (sprycg)object;
      }

      if (object instanceof DataInputStream) {
         sprsuf sprsuf;
         byte[] abyte2 = new byte[(sprsuf = com.spire.presentation.packages.sprsuf.spr_u2578__u2243_/* $VF was: spr╸≃ */(((DataInputStream)object).readInt())).spr_u2444__u00AC_/* $VF was: spr⑄¬ */()];
         boolean flag = true;
         byte[] abyte = abyte2;
         ((DataInputStream)object).readFully(abyte);
         abyte2 = new byte[sprsuf.spr_u2523__u2046_/* $VF was: spr┣⁆ */() * sprsuf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()];
         flag = true;
         byte[] abyte1 = abyte2;
         ((DataInputStream)object).readFully(abyte1);
         return new sprycg(sprsuf, abyte, abyte1);
      }

      if (object instanceof byte[]) {
         DataInputStream datainputstream = null;

         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(datainputstream = new DataInputStream(new ByteArrayInputStream((byte[])object)));
         } finally {
            if (datainputstream != null) {
               datainputstream.close();
            }
         }
      } else if (object instanceof InputStream) {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */((InputStream)object));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprdwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00018\f7\r-B)\u0003+\u0011<B")).append(object).toString()
         );
      }
   }

   public sprycg(sprsuf sprsuf, byte[] abyte, byte[] abyte1) {
      this.spr_u201D_ = sprsuf;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = abyte1;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0;
      i = 31 * i + Arrays.hashCode(this.spr_u2031_);
      return 31 * i + Arrays.hashCode(this.spr_u203C_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprycg sprycg = (sprycg)object;
         if (this.spr_u201D_ != null ? this.spr_u201D_.equals(sprycg.spr_u201D_) : sprycg.spr_u201D_ == null) {
            return !Arrays.equals(this.spr_u2031_, sprycg.spr_u2031_) ? false : Arrays.equals(this.spr_u203C_, sprycg.spr_u203C_);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
