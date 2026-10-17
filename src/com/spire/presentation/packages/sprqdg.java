package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprqdg implements sprjn {
   private final sprsuf spr_u2026_;
   private final int spr_u203C_;
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   public sprvcg spr_u257F__u224B_/* $VF was: spr╿≋ */(sprlyf sprlyf) {
      sprgf sprgf = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(this.spr_u2026_);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(this.spr_u201D_, sprgf);
      sprpag.spr_u2120__u224B_/* $VF was: spr℠≋ */(this.spr_u203C_, sprgf);
      sprpag.spr_u2551__u224B_/* $VF was: spr║≋ */((short)-32383, sprgf);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(sprlyf.spr_u2102__u224B_/* $VF was: sprℂ≋ */().spr_u2532__u00AC_/* $VF was: spr┲¬ */(), sprgf);
      return new sprvcg(this, sprlyf, sprgf);
   }

   public sprsuf spr_u322D__u20DF__u224B_/* $VF was: spr㈭⃟≋ */() {
      return this.spr_u2026_;
   }

   public sprvcg spr_u2546__u224B_/* $VF was: spr╆≋ */(sprycg sprycg) {
      sprgf sprgf = sprieg.spr_u2121__u224B_/* $VF was: spr℡≋ */(this.spr_u2026_);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(this.spr_u201D_, sprgf);
      sprpag.spr_u2120__u224B_/* $VF was: spr℠≋ */(this.spr_u203C_, sprgf);
      sprpag.spr_u2551__u224B_/* $VF was: spr║≋ */((short)-32383, sprgf);
      sprpag.spr_u2586__u224B_/* $VF was: spr▆≋ */(sprycg.spr_u2532__u00AC_/* $VF was: spr┲¬ */(), sprgf);
      return new sprvcg(this, sprycg, sprgf);
   }

   public sprqdg(sprsuf sprsuf, byte[] abyte, int i, byte[] abyte1) {
      this.spr_u2026_ = sprsuf;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u2031_ = abyte1;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprqdg sprqdg = (sprqdg)object;
         return this.spr_u203C_ == sprqdg.spr_u203C_
            && sprmye.spr_u2512__u222C_/* $VF was: spr┒∬ */(this.spr_u2026_, sprqdg.spr_u2026_)
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprqdg.spr_u201D_)
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprqdg.spr_u2031_);
      } else {
         return false;
      }
   }

   public static sprqdg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws Exception {
      if (object instanceof sprqdg) {
         return (sprqdg)object;
      }

      if (object instanceof DataInputStream) {
         sprsuf sprsuf = com.spire.presentation.packages.sprsuf.spr_u2578__u2243_/* $VF was: spr╸≃ */(((DataInputStream)object).readInt());
         byte[] abyte2 = new byte[16];
         boolean flag = true;
         byte[] abyte = abyte2;
         ((DataInputStream)object).readFully(abyte);
         int i = ((DataInputStream)object).readInt();
         abyte2 = new byte[sprsuf.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()];
         flag = true;
         byte[] abyte1 = abyte2;
         ((DataInputStream)object).readFully(abyte1);
         return new sprqdg(sprsuf, abyte, i, abyte1);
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
            new StringBuilder().insert(0, sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fY\u0012V\u0013L\\H\u001dJ\u000f]\\")).append(object).toString()
         );
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u2026_.spr_u2583_/* $VF was: spr▃ */())
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u201D_)
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u203C_)
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u2031_)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public int spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2120__u2243_/* $VF was: spr℠≃ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      int i = sprmye.spr_u252B__u2018_/* $VF was: spr┫‘ */(this.spr_u2026_);
      i = 31 * i + sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
      i = 31 * i + this.spr_u203C_;
      return 31 * i + sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }
}
