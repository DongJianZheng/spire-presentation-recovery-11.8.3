package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprzpb extends sprysb {
   private byte[] spr_u2031_;

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         try {
            sprxue sprxue = (sprxue)sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
            this.engineInit(sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         } catch (Exception exception) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0002a\u001fr\u000ek\u0015lZf\u001fa\u0015f\u0013l\u001d8Z"))
                  .append(exception)
                  .toString()
            );
         }
      } else if (s.equals(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ry\b"))) {
         this.engineInit(abyte);
      } else {
         throw new IOException(
            sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "/l\u0011l\u0015u\u0014\"\nc\bc\u0017g\u000eg\bqZd\u0015p\u0017c\u000e\"\u0013lZK,\"\nc\bc\u0017g\u000eg\bqZm\u0018h\u001fa\u000e"
            )
         );
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof IvParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "q)h>J>U:L:J\fH:[\u007fJ:I*Q-];\u0018+W\u007fQ1Q+Q>T6K:\u0018>\u0018\u0016n\u007fH>J>U:L:J,\u0018>T8W-Q+P2\u0018/Y-Y2]+]-K\u007fW=R:[+"
            )
         );
      }

      this.spr_u2031_ = ((IvParameterSpec)algorithmparameterspec).getIV();
   }

   @Override
   public String engineToString() {
      return sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("3TZR\u001bp\u001bo\u001fv\u001fp\t");
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         return new sprlqe(this.engineGetEncoded(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ry\b"))).spr_u2018_/* $VF was: spr‘ */();
      } else {
         return s.equals(sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("(C-")) ? sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_) : null;
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      if (abyte.length % 8 != 0 && abyte[0] == 4 && abyte[1] == abyte.length - 2) {
         abyte = ((sprxue)sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      }

      this.spr_u2031_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.engineGetEncoded("ASN.1");
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == IvParameterSpec.class) {
         return new IvParameterSpec(this.spr_u2031_);
      } else {
         throw new InvalidParameterSpecException(
            sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("M1S1W(V\u007fH>J>U:L:J\u007fK/]<\u0018/Y,K:\\\u007fL0\u0018\u0016n\u007fH>J>U:L:J,\u00180Z5]<Lq")
         );
      }
   }
}
