package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

@sprtea
public class sprlyf implements sprjn {
   private final int spr_u2026_;
   private final sprycg spr_u203C_;
   private final sprgzf spr_u201D_;
   private final byte[][] spr_u2031_;

   public static sprlyf spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws IOException {
      if (object instanceof sprlyf) {
         return (sprlyf)object;
      }

      if (!(object instanceof DataInputStream)) {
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
               new StringBuilder().insert(0, sprxqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\f>\u0003?\u0019p\u001d1\u001f#\bp")).append(object).toString()
            );
         }
      } else {
         int i = ((DataInputStream)object).readInt();
         sprycg sprycg = com.spire.presentation.packages.sprycg.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         sprgzf sprgzf;
         byte[][] abyte1 = new byte[(sprgzf = com.spire.presentation.packages.sprgzf.spr_u2578__u2243_/* $VF was: spr╸≃ */(((DataInputStream)object).readInt())).spr_u2507__u2046_/* $VF was: spr┇⁆ */()][];
         boolean flag = true;
         byte[][] abyte = abyte1;

         int j;
         for (int k = j = 0; k < abyte.length; k = j) {
            byte[] abyte2 = new byte[sprgzf.spr_u21AE__u2042_/* $VF was: spr↮⁂ */()];
            boolean flag1 = true;
            abyte[j] = abyte2;
            ((DataInputStream)object).readFully(abyte[j++]);
         }

         return new sprlyf(i, sprycg, sprgzf, abyte);
      }
   }

   public byte[][] spr_u3181_() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2026_;
      i = 31 * i + (this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0);
      i = 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
      return 31 * i + Arrays.deepHashCode(this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprlyf sprlyf = (sprlyf)object;
         if (this.spr_u2026_ != sprlyf.spr_u2026_) {
            return false;
         } else if (this.spr_u203C_ != null ? this.spr_u203C_.equals(sprlyf.spr_u203C_) : sprlyf.spr_u203C_ == null) {
            return (this.spr_u201D_ != null ? this.spr_u201D_.equals(sprlyf.spr_u201D_) : sprlyf.spr_u201D_ == null) ? Arrays.deepEquals(this.spr_u2031_, sprlyf.spr_u2031_) : false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u2026_)
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */())
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u201D_.spr_u2583_/* $VF was: spr▃ */())
         .spr_u25A9__u2243_/* $VF was: spr▩≃ */(this.spr_u2031_)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public sprgzf spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() {
      return this.spr_u201D_;
   }

   public int spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2026_;
   }

   public sprycg spr_u2102__u224B_/* $VF was: sprℂ≋ */() {
      return this.spr_u203C_;
   }

   public sprlyf(int i, sprycg sprycg, sprgzf sprgzf, byte[][] abyte) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = sprycg;
      this.spr_u201D_ = sprgzf;
      this.spr_u2031_ = abyte;
   }
}
