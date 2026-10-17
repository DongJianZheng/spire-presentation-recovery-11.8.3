package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;

public class sprupi extends sprpfi {
   private sprtnk spr_u2031_;

   @Override
   public String engineToString() {
      return sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K1E");
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(sprgvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013z\rz\tc\b4\u0000{\u0014y\u0007`Fg\u0016q\u0005}\u0000}\u0003p"));
      }

      this.spr_u2031_ = sprtnk.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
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
                  .insert(
                     0,
                     sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "I\u001eo\u001dz\u001b|\u001ae\"i\u0000i\u001fm\u0006m\u0000[\u0002m\u0011(\u001cg\u0006(\u0000m\u0011g\u0015f\u001br\u0017lH("
                     )
                  )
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
   public byte[] engineGetEncoded() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      this.spr_u2031_ = sprtnk.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   @Override
   public byte[] engineGetEncoded(String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s)) {
         throw new IOException(sprgvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013z\rz\tc\b4\u0000{\u0014y\u0007`Fg\u0016q\u0005}\u0000}\u0003p"));
      } else {
         return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
      }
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
               .insert(
                  0,
                  sprhkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "I\u001eo\u001dz\u001b|\u001ae\"i\u0000i\u001fm\u0006m\u0000[\u0002m\u0011(\u0011d\u0013{\u0001(\u001cg\u0006(\u0000m\u0011g\u0015f\u001br\u0017lH("
                  )
               )
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }
}
