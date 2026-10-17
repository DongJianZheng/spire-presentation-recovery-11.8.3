package com.spire.presentation.packages;

public class sprmuf extends spreag {
   private final byte[] spr_u2020_;
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      byte[] abyte1 = new byte[this.spr_u25D1_/* $VF was: spr◑ */().spr_u246B__u224B_/* $VF was: spr⑫≋ */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u203C_, 0, abyte, 0, this.spr_u203C_.length);
      System.arraycopy(this.spr_u2020_, 0, abyte, this.spr_u203C_.length, this.spr_u2020_.length);
      System.arraycopy(this.spr_u2026_, 0, abyte, this.spr_u203C_.length + this.spr_u2020_.length, this.spr_u2026_.length);
      System.arraycopy(this.spr_u2031_, 0, abyte, this.spr_u203C_.length + this.spr_u2020_.length + this.spr_u2026_.length, this.spr_u2031_.length);
      System.arraycopy(this.spr_u201D_, 0, abyte, this.spr_u203C_.length + this.spr_u2020_.length + this.spr_u2026_.length + this.spr_u2031_.length, this.spr_u201D_.length);
      return abyte;
   }

   public byte[] spr_u215F__u224B_/* $VF was: spr⅟≋ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public byte[] spr_u222B__u00A9_/* $VF was: spr∫© */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public byte[] spr_u257B__uFE3C_/* $VF was: spr╻︼ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   public sprmuf(spryeg spryeg, byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3, byte[] abyte4) {
      super(true, spryeg);
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1);
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte2);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte3);
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte4);
   }

   public byte[] spr_u258A__u224B_/* $VF was: spr▊≋ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }
}
