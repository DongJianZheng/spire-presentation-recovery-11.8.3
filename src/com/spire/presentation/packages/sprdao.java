package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdao extends sprqqe {
   private sprdz<sprvxn> spr_u2031_ = new sprvrx<>();

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprdao(sprszm sprszm) {
      super();
      int j = 0;
      this.spr_u2031_ = new sprvrx<>(sprszm.spr_u2339_/* $VF was: spr⌹ */());

      for (int i = 0; j < sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         this.spr_u215B__u2511_/* $VF was: spr⅛┑ */(sprvxn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i++)));
      }
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public sprdao(sprvxn[] asprvxn) {
      this();
   }

   public Iterator spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public static sprdao spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprdao) {
         return (sprdao)object;
      }

      if (object != null) {
         try {
            return new sprdao(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         } catch (Exception exception) {
            return null;
         }
      } else {
         return null;
      }
   }

   public sprdao spr_u215B__u2511_/* $VF was: spr⅛┑ */(sprvxn sprvxn) {
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprvxn);
      return this;
   }

   public sprdao() {
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprvxn spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }
}
