package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprwci implements AlgorithmParameterSpec {
   private byte[] spr_u203C_;
   private static Map spr_u201D_ = new HashMap();
   private byte[] spr_u2031_ = null;

   public sprwci(String s, byte[] abyte) {
      this(s);
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, abyte.length);
   }

   public sprwci(String s) {
      this.spr_u203C_ = null;
      this.spr_u203C_ = spruml.spr_u233E__u21A1_/* $VF was: spr⌾↡ */(s);
   }

   public sprwci(byte[] abyte, byte[] abyte1) {
      this(abyte);
      byte[] abyte2 = new byte[abyte1.length];
      boolean flag = true;
      this.spr_u2031_ = abyte2;
      System.arraycopy(abyte1, 0, this.spr_u2031_, 0, abyte1.length);
   }

   public byte[] spr_u250A__u233E_/* $VF was: spr┊⌾ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public byte[] spr_u251D__uFE34_/* $VF was: spr┝︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   static {
      spr_u201D_.put(sprqo.spr_uFEFF__u2014_, sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("h&l"));
      spr_u201D_.put(sprqo.spr_u232D_, sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("MIJ"));
      spr_u201D_.put(sprqo.spr_u2022_, sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("h&n"));
      spr_u201D_.put(sprqo.spr_u2046_, sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("MIL"));
      spr_u201D_.put(sprdt.spr_u2020_, sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("}j_j@&w"));
   }

   public sprwci(sprlem sprlem, byte[] abyte) {
      this(spr_u251E__u233C_/* $VF was: spr┞⌼ */(sprlem));
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public sprwci(byte[] abyte) {
      this.spr_u203C_ = null;
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u203C_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u203C_, 0, abyte.length);
   }

   private static java.lang.String spr_u251E__u233C_(com.spire.presentation.packages.sprlem arg0) {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprwci.spr_u201D_;
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg0));
      java.lang.String recoveredValue2 = (java.lang.String)((java.lang.Object)(recoveredValue1));
      java.lang.String recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 != null)) {
         java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprehea.spr_u2156__u201C_((java.lang.String)(("}\nc\ng\u0013fDG-L^("))))))))).append((java.lang.Object)(arg0))))).toString())));
         throw recoveredValue12;
      }
      return (java.lang.String)(recoveredValue3);
   }
}
