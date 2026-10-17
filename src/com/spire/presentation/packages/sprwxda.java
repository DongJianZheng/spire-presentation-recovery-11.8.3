package com.spire.presentation.packages;

public class sprwxda {
   private String spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private String spr_u2031_;

   public String spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2018_;
   }

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2020_ == null ? null : (byte[])this.spr_u2020_.clone();
   }

   public String spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u2031_;
   }

   public sprwxda(sprosda sprosda) {
      if (sprosda.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48) {
         throw new sprquha(sprkuh.spr_u2156__u201C_/* $VF was: spr⅖“ */("xNGA]IU\u0000cERIAITNEi_F^"));
      }

      sprosda sprosdax;
      if ((sprosdax = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 2) {
         throw new sprquha(sprzra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f/\u00115\u000b(\u0005f4#\u00105\u000b)\f"));
      }

      this.spr_u2026_ = sprosdax.spr_u2540_/* $VF was: spr╀ */()[0] & 255;
      sprosda sprosdaxxx;
      sprosda sprosdaxx;
      if (((sprosdaxxx = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(1)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) == 128 && this.spr_u2026_ == 3) {
         sprosdaxx = sprosda;
         this.spr_u2020_ = sprosdaxxx.spr_u2540_/* $VF was: spr╀ */();
      } else {
         this.spr_u2018_ = sprtyda.spr_u25D0__u215E_/* $VF was: spr◐⅞ */(sprosdaxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
         this.spr_u201D_ = sprosdaxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u2540_/* $VF was: spr╀ */();
         sprosdaxx = sprosda;
      }

      sprosda sprosdaxxxx = sprosdaxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(2);
      this.spr_u2031_ = sprvuda.spr_u00B6__u215F_/* $VF was: spr¶⅟ */(sprosdaxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
      this.spr_u203C_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(3).spr_u2540_/* $VF was: spr╀ */();
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u21A0__u21AE_/* $VF was: spr↠↮ */() {
      return this.spr_u201D_ == null ? null : (byte[])this.spr_u201D_.clone();
   }

   public sprwxda() {
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u203C_ == null ? null : (byte[])this.spr_u203C_.clone();
   }
}
