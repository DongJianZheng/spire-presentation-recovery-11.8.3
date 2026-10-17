package com.spire.presentation.packages;

public class sprurz extends sprkrz {
   private boolean spr_u2020_;
   private sprmuz spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private sprzbaa spr_u2031_ = sprzbaa.spr_u203C_;

   public void spr_u246B__u25A1_/* $VF was: spr⑫□ */(sprzbaa sprzbaa) {
      this.spr_u2031_ = sprzbaa;
   }

   public void spr_u2556__u25A1_/* $VF was: spr╖□ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public boolean spr_u3180__u25A0_/* $VF was: sprㆀ■ */() {
      return this.spr_u2020_;
   }

   public void spr_u257C__u25A1_/* $VF was: spr╼□ */(sprmuz sprmuz) {
      this.spr_u2026_ = sprmuz;
   }

   public void spr_u2501__u25A1_/* $VF was: spr━□ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public sprurz() {
      this.spr_u2020_ = true;
      this.spr_u201D_ = 100;
      this.spr_u2026_ = sprmuz.spr_u2031_;
      this.spr_u203C_ = true;
   }

   public void spr_u2502__u25A1_/* $VF was: spr│□ */(byte i) {
      if ((i & 0xFF) >= 0 && (i & 0xFF) <= 100) {
         this.spr_u201D_ = i & 0xFF;
      } else {
         throw new IllegalArgumentException(
            sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "q\u001c^\u000bj\u0019Z\u0000R\u0018BLM\rW\u0019^LV\u0019H\u0018\u001b\u000e^LY\tO\u001b^\tUL\u000bLZ\u0002_L\n\\\u000bB6fk\rI\rV\tO\tILU\rV\t\u0001LM\rW\u0019^"
            )
         );
      }
   }

   public boolean spr_u2517__u25A0_/* $VF was: spr┗■ */() {
      return this.spr_u203C_;
   }

   public sprzbaa spr_u2158__u250D_/* $VF was: spr⅘┍ */() {
      return this.spr_u2031_;
   }

   public sprmuz spr_u2510__u2510_/* $VF was: spr┐┐ */() {
      return this.spr_u2026_;
   }

   public byte spr_u2022__u2508_/* $VF was: spr•┈ */() {
      return (byte)this.spr_u201D_;
   }
}
