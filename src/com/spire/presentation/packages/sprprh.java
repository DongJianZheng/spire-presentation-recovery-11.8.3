package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprprh implements AlgorithmParameterSpec {
   private byte[] spr_u203C_ = null;
   private byte[] spr_u201D_ = null;
   private static Map spr_u2031_ = new HashMap();

   /** @deprecated */
   public byte[] spr_u2528__u2030_/* $VF was: spr┨‰ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public sprprh(String s) {
      this.spr_u201D_ = spruml.spr_u233E__u21A1_/* $VF was: spr⌾↡ */(s);
   }

   public sprprh(String s, byte[] abyte) {
      this(s);
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u203C_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u203C_, 0, abyte.length);
   }

   public sprprh(byte[] abyte, byte[] abyte1) {
      this(abyte);
      byte[] abyte2 = new byte[abyte1.length];
      boolean flag = true;
      this.spr_u203C_ = abyte2;
      System.arraycopy(abyte1, 0, this.spr_u203C_, 0, abyte1.length);
   }

   public sprprh(sprlem sprlem, byte[] abyte) {
      this(spr_u251E__u233C_/* $VF was: spr┞⌼ */(sprlem));
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public byte[] spr_u251D__uFE34_/* $VF was: spr┝︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   static {
      spr_u2031_.put(sprqo.spr_uFEFF__u2014_, sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("U^Q"));
      spr_u2031_.put(sprqo.spr_u232D_, sprjrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("384"));
      spr_u2031_.put(sprqo.spr_u2022_, sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("U^S"));
      spr_u2031_.put(sprqo.spr_u2046_, sprjrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("382"));
      spr_u2031_.put(sprdt.spr_u2020_, sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0012b\u0012}^J"));
   }

   public sprprh(byte[] abyte) {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u201D_, 0, abyte.length);
   }

   private static java.lang.String spr_u251E__u233C_(com.spire.presentation.packages.sprlem arg0) {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprprh.spr_u2031_;
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg0));
      java.lang.String recoveredValue2 = (java.lang.String)((java.lang.Object)(recoveredValue1));
      java.lang.String recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 != null)) {
         java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjrf.spr_u2156__u201C_((java.lang.String)(("\u0003{\u001d{\u0019b\u001859\\2/V"))))))))).append((java.lang.Object)(arg0))))).toString())));
         throw recoveredValue12;
      }
      return (java.lang.String)(recoveredValue3);
   }
}
