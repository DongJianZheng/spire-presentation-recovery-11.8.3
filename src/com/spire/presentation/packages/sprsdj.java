package com.spire.presentation.packages;

import java.security.PrivilegedAction;

public final class sprsdj implements PrivilegedAction<sprgo> {
   public final java.lang.String spr_u2031_;

   public sprsdj(String s) {
      this.spr_u2031_ = s;
   }

   public sprgo spr_u2515__u201C_/* $VF was: spr┕“ */() {
      try {
         return (sprgo)spruci.spr_u2023__u222F_/* $VF was: spr‣∯ */(sprvcj.class, this.spr_u2031_).newInstance();
      } catch (Exception exception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spruaf.spr_u2156__u201C_/* $VF was: spr⅖“ */("besyh{~+tdrydn'"))
               .append(this.spr_u2031_)
               .append(sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014#[9\u0014.F(U9Q)\u000em"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }
   @Override
   public sprgo run() {
      return this.spr_u2515__u201C_();
   }
}
