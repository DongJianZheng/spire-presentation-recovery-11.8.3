package com.spire.presentation.packages;

import java.security.spec.EncodedKeySpec;

public class sprkzh extends EncodedKeySpec {
   private final String spr_u201D_;
   private static final String[] spr_u2031_;

   public String spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "ssh-rsa";
      astring[1] = "ssh-ed25519";
      astring[2] = "ssh-dss";
      spr_u2031_ = astring;
   }

   public sprkzh(byte[] abyte) {
      super(abyte);
      int i = 0;
      int i1 = abyte[0] & 255;
      i++;
      i1 <<= 24;
      int j1 = abyte[i] & 255;
      i++;
      i1 |= j1 << 16;
      j1 = abyte[i] & 255;
      i++;
      i1 |= j1 << 8;
      j1 = abyte[i] & 255;
      i++;
      int j = i1 | j1;
      if (i + j >= abyte.length) {
         throw new IllegalArgumentException(sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",Z3U)]!\u00145A'X,We_ MeV)['\u000ee@<D \u0014#] X!\u0014)[+S Fe@-U+\u0014'X*V"));
      }

      this.spr_u201D_ = sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, i, i + j));
      if (!this.spr_u201D_.startsWith("ecdsa")) {
         int k;
         for (int l = k = 0; l < spr_u2031_.length; l = ++k) {
            if (spr_u2031_[k].equals(this.spr_u201D_)) {
               return;
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u0012B\u0019S\u0013W\u0012Y\u000fU\u0018\u0010\fE\u001e\\\u0015S\\[\u0019I\\D\u0005@\u0019\u0010")
               )
               .append(this.spr_u201D_)
               .toString()
         );
      }
   }

   @Override
   public String getFormat() {
      return "OpenSSH";
   }
}
