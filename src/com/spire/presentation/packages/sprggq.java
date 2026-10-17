package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

public final class sprggq {
   public static void spr_u2242__u2532_/* $VF was: spr≂┲ */(sprrbq sprrbq, sprwzp sprwzp) throws IOException {
      sprlfq.spr_u2328_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, sprrbq);
   }

   public static Writer spr_u201C__u2531_/* $VF was: spr“┱ */(Appendable appendable) {
      return appendable instanceof Writer ? (Writer)appendable : new sprizp(appendable);
   }

   public static sprrbq spr_u251E__u2532_/* $VF was: spr┞┲ */(sprndq sprndq) throws sprziq {
      boolean flag = true;

      try {
         sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */();
         flag = false;
         return sprlfq.spr_u2328_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq);
      } catch (EOFException eofexception) {
         if (flag) {
            return sprqiq.spr_u2031_;
         } else {
            throw new spricq(eofexception);
         }
      } catch (sprtbq sprtbq) {
         throw new spricq(sprtbq);
      } catch (IOException ioexception) {
         throw new sprfdq(ioexception);
      } catch (NumberFormatException numberformatexception) {
         throw new spricq(numberformatexception);
      }
   }

   private sprggq() {
      super();
      java.lang.UnsupportedOperationException recoveredValue1 = new java.lang.UnsupportedOperationException();
      throw recoveredValue1;
   }

}
