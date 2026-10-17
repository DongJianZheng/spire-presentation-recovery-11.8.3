package com.spire.presentation.packages;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

public final class sprnop extends sprlxp {
   public final java.net.Socket spr_u2031_;

   @Override
   public IOException spr_u2476__u2536_/* $VF was: spr⑶┶ */(IOException ioexception) {
      SocketTimeoutException sockettimeoutexception = new SocketTimeoutException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e \u0007,\u0005<\u001e"));
      if (ioexception != null) {
         sockettimeoutexception.initCause(ioexception);
      }

      return sockettimeoutexception;
   }

   public sprnop(Socket socket) {
      this.spr_u2031_ = socket;
   }

   @Override
   public void spr_u2122__u2536_/* $VF was: spr™┶ */() {
      try {
         this.spr_u2031_.close();
      } catch (Exception exception) {
         sprvwp.spr_u2584__u2022_/* $VF was: spr▄• */()
            .log(
               Level.WARNING,
               new StringBuilder().insert(0, sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("O(`%l-)=fij%f:li} d,mif<}iz&j\"l=)")).append(this.spr_u2031_).toString(),
               exception
            );
      } catch (AssertionError assertionerror) {
         if (assertionerror.getCause() != null
            && assertionerror.getMessage() != null
            && assertionerror.getMessage().contains(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u000f=\u0019&\t\"\u0004(\u0007,J/\u000b \u0006,\u000e"))) {
            sprvwp.spr_u2584__u2022_/* $VF was: spr▄• */()
               .log(
                  Level.WARNING,
                  new StringBuilder().insert(0, sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("O(`%l-)=fij%f:li} d,mif<}iz&j\"l=)")).append(this.spr_u2031_).toString(),
                  assertionerror
               );
         } else {
            throw assertionerror;
         }
      }
   }
}
