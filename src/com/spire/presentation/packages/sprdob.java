package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprdob implements AlgorithmParameterSpec {
   private static Map spr_u203C_ = new HashMap();
   private byte[] spr_u201D_ = null;
   private byte[] spr_u2031_ = null;

   public sprdob(sprtzd sprtzd, byte[] abyte) {
      this(spr_u251A__u2031_/* $VF was: spr┚‱ */(sprtzd));
      this.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      byte[] abyte1 = new byte[this.spr_u201D_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u201D_, 0, abyte, 0, abyte.length);
      return abyte;
   }

   public sprdob(byte[] abyte, byte[] abyte1) {
      this(abyte);
      byte[] abyte2 = new byte[abyte1.length];
      boolean flag = true;
      this.spr_u201D_ = abyte2;
      System.arraycopy(abyte1, 0, this.spr_u201D_, 0, abyte1.length);
   }

   public sprdob(String s, byte[] abyte) {
      this(s);
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u201D_, 0, abyte.length);
   }

   public byte[] spr_u2528__u2030_/* $VF was: spr┨‰ */() {
      return this.spr_u2031_;
   }

   static {
      spr_u203C_.put(sprji.spr_u203C_, sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u007f\u0014"));
      spr_u203C_.put(sprji.spr_u2020_, sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(">t9"));
      spr_u203C_.put(sprji.spr_u2019_, sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u007f\u0016"));
      spr_u203C_.put(sprji.spr_u2046_, sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(">t?"));
   }

   public sprdob(String s) {
      this.spr_u2031_ = sprugd.spr_u233E__u21A1_/* $VF was: spr⌾↡ */(s);
   }

   public sprdob(byte[] abyte) {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, abyte.length);
   }


    private static  String spr_u251A__u2031_(sprtzd arg0) {
        String string = (String)spr_u203C_.get(arg0);
        if (string == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprseo.spr_u2156__u201C_(" <><:%;r\u001a\u001b\u0011hu")).append(arg0).toString());
        }
        return string;
    }
}
