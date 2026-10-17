package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprdoi extends sprpfi {
   private sprsek spr_u2031_;

   @Override
   public byte[] engineGetEncoded() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M!S!W8Vo^ J\"Y;\u0018<H*[&^&]+"));
      }

      this.spr_u2031_ = sprsek.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (spruji.spr_u25A4__u233E_/* $VF was: spr▤⌾ */(algorithmparameterspec)) {
         this.spr_u2031_ = spruji.spr_u2155__u233C_/* $VF was: spr⅕⌼ */(algorithmparameterspec);
      } else if (algorithmparameterspec instanceof sprnji) {
         this.spr_u2031_ = new sprsek(((sprnji)algorithmparameterspec).spr_u2587__u2013_/* $VF was: spr▇– */(), ((sprnji)algorithmparameterspec).spr_u3004__u233E_/* $VF was: spr〄⌾ */() / 8);
      } else {
         throw new InvalidParameterSpecException(
            new StringBuilder()
               .insert(0, spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012U4V!P'Q>i2K2T6M6K\u0000I6ZsZ?X JsW<MsK6Z<^=P)\\7\u0003s"))
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public String engineToString() {
      return sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b{\u0002");
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = sprsek.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("L=R=V$Ws_<K>X'\u0019 I6Z:_:\\7"));
      } else {
         return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
      }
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
                  .insert(0, sprjaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eT(W=Q;P\"h.J.U*L*J\u001cH*[oV LoJ*[ _!Q5]+\u0002o"))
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
}
