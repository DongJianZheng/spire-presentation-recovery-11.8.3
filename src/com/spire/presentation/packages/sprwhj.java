package com.spire.presentation.packages;


import com.spire.presentation.packages.spriyk;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrob;
import com.spire.presentation.packages.sprscf;
import com.spire.presentation.packages.spryio;
import java.math.BigInteger;

public class sprwhj {
   public static String spr_u2446__u233E_/* $VF was: spr⑆⌾ */(String s, BigInteger biginteger, spriyk spriyk) {
      StringBuffer stringbuffer = new StringBuffer();
      String s1 = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      BigInteger biginteger1 = spriyk.spr_u2026__u00A9_/* $VF was: spr…© */().modPow(biginteger, spriyk.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
      stringbuffer.append(s);
      stringbuffer.append(spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003#Q\u001aU\u0012W\u0016\u00038F\n\u0003("))
         .append(spr_u2121__u233E_/* $VF was: spr℡⌾ */(biginteger1, spriyk))
         .append("]")
         .append(s1);
      stringbuffer.append(sprrob.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u000fj\u000fj\u000fj\u000fj\u000fj\u000fj\u000fj\u000fj\u000f\u0013\u0015j"))
         .append(biginteger1.toString(16))
         .append(s1);
      return stringbuffer.toString();
   }

   public static String spr_u2535__u233E_/* $VF was: spr┵⌾ */(String s, BigInteger biginteger, spriyk spriyk) {
      StringBuffer stringbuffer = new StringBuffer();
      String s1 = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(s);
      stringbuffer.append(spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ss\u0006A\u001fJ\u0010\u00038F\n\u0003("))
         .append(spr_u2121__u233E_/* $VF was: spr℡⌾ */(biginteger, spriyk))
         .append("]")
         .append(s1);
      stringbuffer.append(sprrob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fj\u000fj\u000fj\u000fj\u000fj\u000fj\u000fj\u000fj\u000f\u0013\u0015j"))
         .append(biginteger.toString(16))
         .append(s1);
      return stringbuffer.toString();
   }

   private static /* synthetic */ String spr_u2121__u233E_(BigInteger arg0, spriyk arg1) {
        return new sprscf(sproze.spr_u2584__u201D_((byte[])arg0.toByteArray(), (byte[])arg1.spr_u2523__u2046_().toByteArray(), (byte[])arg1.spr_u2026__u00A9_().toByteArray())).toString();
    }
}
