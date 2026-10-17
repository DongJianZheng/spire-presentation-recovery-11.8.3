package com.spire.presentation.packages;

public class sprivk implements sprut {
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final boolean spr_u2031_;

   public boolean spr_u2590__uFE3C_/* $VF was: spr▐︼ */() {
      return this.spr_u2031_;
   }

   public static sprivk spr_u252C__uFE3C_/* $VF was: spr┬︼ */(byte[] abyte, byte[] abyte1) {
      return new sprivk(abyte, true, null, abyte1);
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u250C__uFE3C_/* $VF was: spr┌︼ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public static sprivk spr_u254B__uFE3B_/* $VF was: spr╋︻ */(byte[] abyte) {
      return new sprivk(abyte, false, null, null);
   }

   public byte[] spr_u2154__uFE3B_/* $VF was: spr⅔︻ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   private sprivk(byte[] primary, boolean flag, byte[] optional, byte[] auxiliary) {
      if (primary == null) {
         throw new IllegalArgumentException(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u000f\u0014dq-74,0y/<=0*>d4%-!+-8(pd*,615 y*60y&<d715("));
      }
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(primary);
      this.spr_u2031_ = flag;
      if (optional == null || optional.length == 0) {
         this.spr_u201D_ = null;
      } else {
         this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(optional);
      }
      this.spr_u2026_ = auxiliary == null ? new byte[0] : sproze.spr_u2592__u201D_/* $VF was: spr▒” */(auxiliary);
   }

   public sprivk(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      this(abyte, false, abyte1, abyte2);
   }
}
