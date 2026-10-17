package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprzmi extends sprboi {
   private byte[] spr_u201D_;
   private sprlem spr_u2031_ = sprqo.spr_uFEFF__u2014_;

   @Override
   public byte[] spr_u222D__u233E_/* $VF was: spr∭⌾ */() throws IOException {
      return new sprvom(this.spr_u201D_, this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public String engineToString() {
      return spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0012?\tLoTlXjL\u0014:}<<\u001e<\u00018\u00188\u001e.");
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (algorithmparameterspec instanceof IvParameterSpec) {
         this.spr_u201D_ = ((IvParameterSpec)algorithmparameterspec).getIV();
      } else if (algorithmparameterspec instanceof sprprh) {
         this.spr_u201D_ = ((sprprh)algorithmparameterspec).spr_u252A_/* $VF was: spr┪ */();

         try {
            this.spr_u2031_ = spr_u2551__u233E_/* $VF was: spr║⌾ */(((sprprh)algorithmparameterspec).spr_u251D__uFE34_/* $VF was: spr┝︴ */());
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new InvalidParameterSpecException(illegalargumentexception.getMessage());
         }
      } else {
         throw new InvalidParameterSpecException(
            sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("PeIrkrtvmvk@ivz3kvhfpa|w9gv3p}pgpruzjv9r9ZO3irkrtvmvk`9rutvapgq~9cxax~|g|aj3vqsvzg")
         );
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == IvParameterSpec.class) {
         return new IvParameterSpec(this.spr_u201D_);
      } else if (oclass != sprprh.class && oclass != AlgorithmParameterSpec.class) {
         throw new InvalidParameterSpecException(
            new StringBuilder()
               .insert(
                  0,
                  spruqd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001c\u0000:\u0003/\u0005)\u00040<<\u001e<\u00018\u00188\u001e\u000e\u001c8\u000f}\u00022\u0018}\u001e8\u000f2\u000b3\u0005'\t9V}"
                  )
               )
               .append(oclass.getName())
               .toString()
         );
      } else {
         return new sprprh(this.spr_u2031_, this.spr_u201D_);
      }
   }

   @Override
   public void spr_u251C__u233E_/* $VF was: spr├⌾ */(byte[] abyte) throws IOException {
      sprxgf sprxgf;
      if ((sprxgf = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)) instanceof sproug) {
         this.spr_u201D_ = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      } else if (sprxgf instanceof sprszm) {
         sprvom sprvomx;
         sprvom sprvomx__local69_17 = sprvomx = sprvom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf);
         this.spr_u2031_ = sprvomx__local69_17.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */();
         this.spr_u201D_ = sprvomx__local69_17.spr_u252A_/* $VF was: spr┪ */();
      } else {
         throw new IOException(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("L}xquv9gv3kvz|~}pi|3irkrtvmvk`"));
      }
   }
}
