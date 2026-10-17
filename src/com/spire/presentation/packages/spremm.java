package com.spire.presentation.packages;

import java.io.IOException;

public class spremm extends sprqqe implements sprlm {
   private final sprndn spr_u203C_;
   private final sprbrm spr_u201D_;
   private final sprzqm spr_u2031_;

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
      } else {
         return this.spr_u203C_ != null ? this.spr_u203C_.spr_u201C_/* $VF was: spr“ */() : this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
      }
   }

   

   public static spremm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spremm) {
         return (spremm)object;
      }

      if (object instanceof sprco) {
         sprxgf sprxgf;
         if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprktm) {
            return new spremm(sprndn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
         }

         if (sprxgf instanceof sprszm) {
            if (((sprszm)sprxgf).spr_u2026__u222B_/* $VF was: spr…∫ */(0) instanceof sprlem) {
               return new spremm(sprbrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
            }

            return new spremm(sprzqm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
         }
      } else if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spryym.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005f\u0007t\u001ci\u0012'\u0010u\u0007h\u0007=U"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      }

      throw new IllegalArgumentException(
         new StringBuilder()
            .insert(0, sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("mpspwiv>w|r{{j8wv>\u007f{lWvml\u007fv}}61$8"))
            .append(object.getClass().getName())
            .toString()
      );
   }

   public boolean spr_u2536__u2500_/* $VF was: spr┶─ */() {
      return this.spr_u203C_ != null;
   }

   

   public boolean spr_u2505__u2501_/* $VF was: spr┅━ */() {
      return this.spr_u201D_ != null;
   }

   public boolean spr_u25A7__u2500_/* $VF was: spr▧─ */() {
      return this.spr_u2031_ != null;
   }


   public spremm(com.spire.presentation.packages.sprzqm arg0) {
      this((com.spire.presentation.packages.sprndn)(null), (com.spire.presentation.packages.sprzqm)(arg0), (com.spire.presentation.packages.sprbrm)(null));
      return;
   }

   public spremm(com.spire.presentation.packages.sprbrm arg0) {
      this((com.spire.presentation.packages.sprndn)(null), (com.spire.presentation.packages.sprzqm)(null), (com.spire.presentation.packages.sprbrm)(arg0));
      return;
   }

   private spremm(com.spire.presentation.packages.sprndn arg0, com.spire.presentation.packages.sprzqm arg1, com.spire.presentation.packages.sprbrm arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }

   public spremm(com.spire.presentation.packages.sprndn arg0) {
      this((com.spire.presentation.packages.sprndn)(arg0), (com.spire.presentation.packages.sprzqm)(null), (com.spire.presentation.packages.sprbrm)(null));
      return;
   }
}
