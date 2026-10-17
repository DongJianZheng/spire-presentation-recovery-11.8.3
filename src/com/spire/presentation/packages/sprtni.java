package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprtni extends sprpfi {
   private sprtnk spr_u2031_;

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = sprtnk.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public String engineToString() {
      return sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0004x");
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("guyu}l|;tt`vso2hb~qrtrw\u007f"));
      }

      this.spr_u2031_ = sprtnk.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (spruji.spr_u25A4__u233E_/* $VF was: spr▤⌾ */(algorithmparameterspec)) {
         this.spr_u2031_ = sprtnk.spr_u2531__u201C_/* $VF was: spr┱“ */(spruji.spr_u2155__u233C_/* $VF was: spr⅕⌼ */(algorithmparameterspec));
      } else if (algorithmparameterspec instanceof sprnji) {
         this.spr_u2031_ = new sprtnk(((sprnji)algorithmparameterspec).spr_u2587__u2013_/* $VF was: spr▇– */(), ((sprnji)algorithmparameterspec).spr_u3004__u233E_/* $VF was: spr〄⌾ */() / 8);
      } else {
         throw new InvalidParameterSpecException(
            new StringBuilder()
               .insert(0, sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("t+R(G.A/X\u0017T5T*P3P5f7P$\u0015$Y&F4\u0015)Z3\u00155P$Z [.O\"Q}\u0015"))
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass != AlgorithmParameterSpec.class && !spruji.spr_u215F__u233C_/* $VF was: spr⅟⌼ */(oclass)) {
         if (oclass == sprnji.class) {
            return new sprnji(this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */(), this.spr_u2031_.spr_u2159__u222B_/* $VF was: spr⅙∫ */() * 8);
         } else if (oclass == IvParameterSpec.class) {
            return new IvParameterSpec(this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */());
         } else {
            throw new InvalidParameterSpecException(
               new StringBuilder()
                  .insert(0, sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z~|}i{ozvBz`z\u007f~f~`Hb~q;|tf;`~qtuu{aw\u007f(;"))
                  .append(oclass.getName())
                  .toString()
            );
         }
      } else {
         return spruji.spr_u2159__u233C_/* $VF was: spr⅙⌼ */()
            ? spruji.spr_u253D__u233E_/* $VF was: spr┽⌾ */(this.spr_u2031_.spr_u201C_/* $VF was: spr“ */())
            : new sprnji(this.spr_u2031_.spr_u2587__u2013_/* $VF was: spr▇– */(), this.spr_u2031_.spr_u2159__u222B_/* $VF was: spr⅙∫ */() * 8);
      }
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2[,[(B)\u0015!Z5X&AgF7P$\\!\\\"Q"));
      } else {
         return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
      }
   }
}
