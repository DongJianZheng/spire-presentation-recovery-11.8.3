package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprvoba {
   public sprdwba spr_u00AE_;
   public static String spr_u00A9_ = "val";
   public sprrpba spr_u2019_;
   public spronba spr_u00B6_;
   public static String spr_u201C_ = "bubbleSize";
   public sprrsba spr_u2018_;
   public static String spr_u2020_ = "plus";
   public static String spr_u2026_ = "yVal";
   public sprqtba spr_u203C_;
   public static String spr_u201D_ = "xVal";
   public static String spr_u2031_ = "minus";

   public void spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfr sprhfr, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2018_ != null || this.spr_u203C_ != null || this.spr_u00B6_ != null || this.spr_u00AE_ != null || this.spr_u2019_ != null) {
         sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00AE_ != null) {
         this.spr_u00AE_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }
   }

   public void spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr sprhfr, String s) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprrsba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprrsba();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprqtba.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprqtba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spronba.spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00B6_ = new spronba();
         this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprdwba.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00AE_ = new sprdwba();
         this.spr_u00AE_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprrpba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2019_ = new sprrpba();
         this.spr_u2019_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public String spr_u222B__u3027_/* $VF was: spr∫〧 */() throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String s = "";
      if (this.spr_u00B6_ != null) {
         return this.spr_u00B6_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
      }

      if (this.spr_u2019_ != null) {
         s = this.spr_u2019_.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
      }

      return s;
   }
}
