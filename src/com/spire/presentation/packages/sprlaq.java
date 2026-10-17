package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

public final class sprlaq {
   @Deprecated
   public sprrbq spr_u253E__u2531_/* $VF was: spr┾┱ */(Reader reader) throws sprfdq, spricq {
      return spr_u215B__u2531_/* $VF was: spr⅛┱ */(reader);
   }

   @Deprecated
   public sprrbq spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) throws spricq {
      return spr_u2587__u2531_/* $VF was: spr▇┱ */(s);
   }

   public static sprrbq spr_u215B__u2531_/* $VF was: spr⅛┱ */(Reader reader) throws sprfdq, spricq {
      try {
         sprndq sprndq;
         sprrbq sprrbq;
         if (!(sprrbq = spr_u21C7__u2530_/* $VF was: spr⇇┰ */(sprndq = new sprndq(reader))).spr_u2586__u2531_/* $VF was: spr▆┱ */()
            && sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() != sprijq.spr_u203C_) {
            throw new spricq(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("F/ffl)vfa)l5w+gfv.gfg(v/p#\"\"m%w+g(vh"));
         } else {
            return sprrbq;
         }
      } catch (sprtbq sprtbq) {
         throw new spricq(sprtbq);
      } catch (IOException ioexception) {
         throw new sprfdq(ioexception);
      } catch (NumberFormatException numberformatexception) {
         throw new spricq(numberformatexception);
      }
   }

   @Deprecated
   public sprrbq spr_u251E__u2532_/* $VF was: spr┞┲ */(sprndq sprndq) throws sprfdq, spricq {
      return spr_u21C7__u2530_/* $VF was: spr⇇┰ */(sprndq);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 3;
      int l1 = 1 << 3 ^ 4;
      int i2 = 4 << 4 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprrbq spr_u21C7__u2530_/* $VF was: spr⇇┰ */(sprndq sprndq) throws sprfdq, spricq {
      boolean flag = sprndq.spr_u2157__u2532_/* $VF was: spr⅗┲ */();
      sprndq.spr_u2102__u2533_/* $VF was: sprℂ┳ */(true);

      sprrbq sprrbq;
      try {
         try {
            sprrbq = sprggq.spr_u251E__u2532_/* $VF was: spr┞┲ */(sprndq);
         } catch (StackOverflowError stackoverflowerror) {
            throw new sprziq(
               new StringBuilder()
                  .insert(
                     0,
                     sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "4\t\u001b\u0004\u0017\fR\u0018\u0013\u001a\u0001\u0001\u001c\u000fR\"!'<H\u0001\u0007\u0007\u001a\u0011\rHH"
                     )
                  )
                  .append(sprndq)
                  .append(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"2mfH5m("))
                  .toString(),
               stackoverflowerror
            );
         } catch (OutOfMemoryError outofmemoryerror) {
            throw new sprziq(
               new StringBuilder()
                  .insert(
                     0,
                     sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "4\t\u001b\u0004\u0017\fR\u0018\u0013\u001a\u0001\u0001\u001c\u000fR\"!'<H\u0001\u0007\u0007\u001a\u0011\rHH"
                     )
                  )
                  .append(sprndq)
                  .append(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"2mfH5m("))
                  .toString(),
               outofmemoryerror
            );
         }
      } catch (Throwable throwable) {
         sprndq.spr_u2102__u2533_/* $VF was: sprℂ┳ */(flag);
         throw throwable;
      }

      sprndq.spr_u2102__u2533_/* $VF was: sprℂ┳ */(flag);
      return sprrbq;
   }

   public static sprrbq spr_u2587__u2531_/* $VF was: spr▇┱ */(String s) throws spricq {
      return spr_u215B__u2531_/* $VF was: spr⅛┱ */(new StringReader(s));
   }
}
