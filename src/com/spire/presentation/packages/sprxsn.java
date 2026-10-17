package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprxsn extends sprqqe {
   private sprdz<sprdco> spr_u2031_ = new sprvrx<>();

   public static sprxsn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprxsn) {
         return (sprxsn)object;
      } else {
         return object != null ? new sprxsn(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprxsn spr_u25A7__u250E_/* $VF was: spr▧┎ */(sprdco sprdco) {
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprdco);
      return this;
   }

   public Iterator spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public sprxsn() {
   }

   public sprxsn(sprdco[] asprdco) {
      this();
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprdco spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public sprxsn(sprszm sprszm) {
      super();
      int j = 0;
      this.spr_u2031_ = new sprvrx<>(sprszm.spr_u2339_/* $VF was: spr⌹ */());

      for (int i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         this.spr_u25A7__u250E_/* $VF was: spr▧┎ */(sprdco.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i++)));
      }
   }
}
