package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprppi extends sprpfi {
   private byte[] spr_u2031_;

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof IvParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e5|\"^\"A&X&^\u0010\\&Oc^&]6E1I'\f7CcE-E7E\"@*_&\f\"\f\nzc\\\"^\"A&X&^0\f\"@$C1E7D.\f3M1M.I7I1_cC!F&O7")
         );
      }

      this.spr_u2031_ = ((IvParameterSpec)algorithmparameterspec).getIV();
   }

   @Override
   public String engineToString() {
      return sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("kwgr\u0002cCAC^GGGAQ");
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.engineGetEncoded("ASN.1");
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (s.equals(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011m\u0014"))) {
         this.engineInit(abyte);
      } else if (s.equals("ASN.1")) {
         sprvum sprvum = com.spire.presentation.packages.sprvum.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         this.engineInit(sprvum.spr_u252A_/* $VF was: spr┪ */());
      } else {
         throw new IOException(sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("w]I]MDL\u0013RRPROVVVP@\u0002UMAORV\u0013K]\u0002zt\u0013RRPROVVVP@\u0002\\@YGPV"));
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         return new sprvum(this.engineGetEncoded(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011m\u0014"))).spr_u2018_/* $VF was: spr‘ */();
      } else if (s.equals(sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pru"))) {
         byte[] abyte1 = new byte[this.spr_u2031_.length];
         boolean flag = true;
         byte[] abyte = abyte1;
         System.arraycopy(this.spr_u2031_, 0, abyte, 0, this.spr_u2031_.length);
         return abyte;
      } else {
         return null;
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != IvParameterSpec.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y-G-C4Bc\\\"^\"A&X&^c_3I \f3M0_&HcX,\f\nzc\\\"^\"A&X&^0\f,N)I Xm"));
      } else {
         return new IvParameterSpec(this.spr_u2031_);
      }
   }
}
