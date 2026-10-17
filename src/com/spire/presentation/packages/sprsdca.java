package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprsdca {
   public sprrpba spr_u2018_;
   public sprqtba spr_u2020_;
   public static String spr_u2026_ = "cat";
   public spronba spr_u203C_;
   public sprrsba spr_u201D_;
   public sprdwba spr_u2031_;

   public int spr_u2517__u3020_/* $VF was: spr┗〠 */() {
      return this.spr_u201D_ != null && this.spr_u201D_.spr_u2026_ != null ? this.spr_u201D_.spr_u2026_.spr_u2031_.size() : 1;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprrsba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprrsba();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqtba.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2020_ = new sprqtba();
         this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spronba.spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new spronba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprdwba.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprdwba();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprrpba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprrpba();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u201D_ != null || this.spr_u203C_ != null || this.spr_u2020_ != null || this.spr_u2018_ != null || this.spr_u2031_ != null) {
         sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         if (this.spr_u201D_ != null) {
            this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }

         if (this.spr_u203C_ != null) {
            this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }

         if (this.spr_u2020_ != null) {
            this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }

         if (this.spr_u2018_ != null) {
            this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }

         if (this.spr_u2031_ != null) {
            this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }
      }
   }

   public String spr_u222B__u3027_/* $VF was: spr∫〧 */() {
      String s = "";
      if (this.spr_u2018_ != null) {
         return this.spr_u2018_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
      }

      if (this.spr_u203C_ != null) {
         return this.spr_u203C_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
      }

      if (this.spr_u201D_ != null) {
         s = this.spr_u201D_.spr_u2031_.spr_u201D__u253B_/* $VF was: spr”┻ */();
      }

      return s;
   }
}
