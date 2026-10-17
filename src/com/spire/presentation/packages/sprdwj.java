package com.spire.presentation.packages;


import com.spire.presentation.packages.sprceea;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprscf;
import com.spire.presentation.packages.sprvao;
import com.spire.presentation.packages.sprwsk;
import java.math.BigInteger;

public class sprdwj {
   public static String spr_u2531__u2440_/* $VF was: spr┱⑀ */(String s, BigInteger biginteger, sprwsk sprwsk) {
      StringBuffer stringbuffer = new StringBuffer();
      String s1 = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      BigInteger biginteger1 = sprwsk.spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger, sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
      stringbuffer.append(s);
      stringbuffer.append(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u001ae#a+c/7\u0001r37\u0011"))
         .append(spr_u2544__u2440_/* $VF was: spr╄⑀ */(biginteger1, sprwsk))
         .append("]")
         .append(s1);
      stringbuffer.append(sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u007f\b\u007f\b\u007f\b\u007f\b\u007f\b\u007f\b\u007fqe\b"))
         .append(biginteger1.toString(16))
         .append(s1);
      return stringbuffer.toString();
   }

   public static String spr_u203C__u2440_/* $VF was: spr‼⑀ */(String s, BigInteger biginteger, sprwsk sprwsk) {
      StringBuffer stringbuffer = new StringBuffer();
      String s1 = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(s);
      stringbuffer.append(sprceea.spr_u2156__u201C_/* $VF was: spr⅖“ */("jG?u&~)7\u0001r37\u0011"))
         .append(spr_u2544__u2440_/* $VF was: spr╄⑀ */(biginteger, sprwsk))
         .append("]")
         .append(s1);
      stringbuffer.append(sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\b\u007f\b\u007f\b\u007f\b\u007f\b\u007f\b\u007fqe\b"))
         .append(biginteger.toString(16))
         .append(s1);
      return stringbuffer.toString();
   }

   private static /* synthetic */ String spr_u2544__u2440_(BigInteger arg0, sprwsk arg1) {
        return new sprscf(sproze.spr_u2584__u201D_((byte[])arg0.toByteArray(), (byte[])arg1.spr_u2523__u2046_().toByteArray(), (byte[])arg1.spr_u2584__u2020_().toByteArray())).toString();
    }
}
