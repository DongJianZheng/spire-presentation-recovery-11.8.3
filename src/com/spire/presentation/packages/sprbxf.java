package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprbxf extends sprodg implements sprag {
   private final sprsuf spr_u2026_;
   private final sprgzf spr_u203C_;
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u2120__u2243_/* $VF was: spr℠≃ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public static sprbxf spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws IOException {
      if (object instanceof sprbxf) {
         return (sprbxf)object;
      }

      if (object instanceof DataInputStream) {
         sprgzf sprgzf = com.spire.presentation.packages.sprgzf.spr_u2578__u2243_/* $VF was: spr╸≃ */(((DataInputStream)object).readInt());
         sprsuf sprsuf = com.spire.presentation.packages.sprsuf.spr_u2578__u2243_/* $VF was: spr╸≃ */(((DataInputStream)object).readInt());
         byte[] abyte2 = new byte[16];
         boolean flag = true;
         byte[] abyte = abyte2;
         ((DataInputStream)object).readFully(abyte);
         abyte2 = new byte[sprgzf.spr_u21AE__u2042_/* $VF was: spr↮⁂ */()];
         flag = true;
         byte[] abyte1 = abyte2;
         ((DataInputStream)object).readFully(abyte1);
         return new sprbxf(sprgzf, sprsuf, abyte1, abyte);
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
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("s,~#\u007f90=q?c(0")).append(object).toString());
      }
   }

   public byte[] spr_u322B__u20E1__u224B_/* $VF was: spr㈫⃡≋ */() {
      return this.spr_u201D_;
   }

   public sprbxf(sprgzf sprgzf, sprsuf sprsuf, byte[] abyte, byte[] abyte1) {
      super(false);
      this.spr_u203C_ = sprgzf;
      this.spr_u2026_ = sprsuf;
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public sprvcg spr_u258C__u2243_/* $VF was: spr▌≃ */(sprlyf sprlyf) {
      int i = this.spr_u250F__u224B_/* $VF was: spr┏≋ */().spr_u2583_/* $VF was: spr▃ */();
      if (sprlyf.spr_u2102__u224B_/* $VF was: sprℂ≋ */().spr_u2583_/* $VF was: spr▃ */().spr_u2583_/* $VF was: spr▃ */() != i) {
         throw new IllegalArgumentException(
            sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "G\u000e[Z\\\u0003X\u001f\b\u001cZ\u0015EZD\tEZ[\u0013O\u0014I\u000e]\bMZL\u0015M\t\b\u0014G\u000e\b\u0017I\u000eK\u0012\b\u0015\\\t\b\tA\u001dF\u001b\\\u000fZ\u001f\b\u000eQ\nMZN\bG\u0017\b\u001fE\u0018M\u001eL\u001fLZG\u000e[Z[\u0013O\u0014I\u000e]\bM"
            )
         );
      } else {
         return new sprqdg(sprsuf.spr_u2578__u2243_/* $VF was: spr╸≃ */(i), this.spr_u201D_, sprlyf.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), null).spr_u257F__u224B_/* $VF was: spr╿≋ */(sprlyf);
      }
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_.hashCode();
      i = 31 * i + this.spr_u2026_.hashCode();
      i = 31 * i + sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
      return 31 * i + sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public byte[] spr_u251E__u2242_/* $VF was: spr┞≂ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u224B__u2013_/* $VF was: spr≋– */(sprvcg sprvcg) {
      return spruzf.spr_u00AE__u224B_/* $VF was: spr®≋ */(this, sprvcg);
   }

   public sprgzf spr_u25D1__u2243_/* $VF was: spr◑≃ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      return sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u203C_.spr_u2583_/* $VF was: spr▃ */())
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u2026_.spr_u2583_/* $VF was: spr▃ */())
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u201D_)
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u2031_)
         .spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprbxf sprbxf = (sprbxf)object;
         if (!this.spr_u203C_.equals(sprbxf.spr_u203C_)) {
            return false;
         } else if (!this.spr_u2026_.equals(sprbxf.spr_u2026_)) {
            return false;
         } else {
            return !sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprbxf.spr_u201D_) ? false : sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprbxf.spr_u2031_);
         }
      } else {
         return false;
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u21C7_/* $VF was: spr⇇ */();
   }

   public sprztf spr_u00A9__u224B_/* $VF was: spr©≋ */() {
      return new sprztf(this.spr_u25D1__u2243_/* $VF was: spr◑≃ */(), this.spr_u250F__u224B_/* $VF was: spr┏≋ */());
   }

   public sprsuf spr_u250F__u224B_/* $VF was: spr┏≋ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u25CF__u224B_/* $VF was: spr●≋ */(byte[] abyte) {
      return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2031_, abyte);
   }

   @Override
   public sprvcg spr_u2121__u2013_/* $VF was: spr℡– */(byte[] abyte) {
      try {
         return this.spr_u258C__u2243_/* $VF was: spr▌≃ */(sprlyf.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte));
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */(".q#~\"dm`,b>umc$w#q9e?uw0")).append(ioexception.getMessage()).toString()
         );
      }
   }
}
