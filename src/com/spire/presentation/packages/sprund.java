package com.spire.presentation.packages;

public class sprund implements sprel {
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final boolean spr_u2031_;

   public byte[] spr_u250C__uFE3C_/* $VF was: spr┌︼ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public static sprund spr_u254B__uFE3B_/* $VF was: spr╋︻ */(byte[] abyte) {
      return new sprund(abyte, false, null, null);
   }

   public static sprund spr_u252C__uFE3C_/* $VF was: spr┬︼ */(byte[] abyte, byte[] abyte1) {
      return new sprund(abyte, true, null, abyte1);
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public byte[] spr_u2154__uFE3B_/* $VF was: spr⅔︻ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   private sprund(byte[] primary, boolean flag, byte[] optional, byte[] auxiliary) {
      if (primary == null) {
         throw new IllegalArgumentException(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("iam\n\bCNZU^\u0000AESIDG\nMKTORCAF\t\nSBO_LN\u0000DO^\u0000HE\nN_LF"));
      }
      this.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(primary);
      this.spr_u2031_ = flag;
      if (optional == null || optional.length == 0) {
         this.spr_u203C_ = null;
      } else {
         this.spr_u203C_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(optional);
      }
      this.spr_u2026_ = auxiliary == null ? new byte[0] : sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(auxiliary);
   }

   public sprund(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      this(abyte, false, abyte1, abyte2);
   }

   public boolean spr_u2590__uFE3C_/* $VF was: spr▐︼ */() {
      return this.spr_u2031_;
   }
}
