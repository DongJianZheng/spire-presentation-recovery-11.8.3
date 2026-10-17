package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.DHParameterSpec;

public class sprhjj extends sprpfi {
   public sprlvh spr_u2031_;

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\t8\u00174"))) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("5l\u000bl\u000fu\u000e\"\u0010c\u0012c\rg\u0014g\u0012\"\u0006m\u0012o\u0001v@"))
               .append(s)
               .toString()
         );
      }

      this.engineInit(abyte);
   }

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\t8\u00174")) ? null : this.engineGetEncoded();
   }

   @Override
   public byte[] engineGetEncoded() {
      sprppm sprppm = new sprppm(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */());

      try {
         return sprppm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0012p\u000fp@g\u000ea\u000ff\tl\u0007\"%n'c\rc\fR\u0001p\u0001o\u0005v\u0005p\u0013"));
      }
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == sprlvh.class || oclass == AlgorithmParameterSpec.class) {
         return this.spr_u2031_;
      } else if (oclass == DHParameterSpec.class) {
         return new DHParameterSpec(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */());
      } else {
         throw new InvalidParameterSpecException(
            sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("xIfIbPc\u0007}F\u007fF`ByB\u007f\u0007~WhD-WlT~Bi\u0007yH-ba`lJlK-WlUlJhShU~\u0007bEgBnS#")
         );
      }
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprppm sprppm = com.spire.presentation.packages.sprppm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         this.spr_u2031_ = new sprlvh(sprppm.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprppm.spr_u2584__u2020_/* $VF was: spr▄† */());
      } catch (ClassCastException classcastexception) {
         throw new IOException(
            sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */(".m\u0014\"\u0001\"\u0016c\fk\u0004\"%n'c\rc\f\"0c\u0012c\rg\u0014g\u0012\"\u0005l\u0003m\u0004k\u000eeN")
         );
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("CHy\u0007l\u0007{FaNi\u0007HKJF`Fa\u0007]F\u007fF`ByB\u007f\u0007hInHiNc@#"));
      }
   }

   @Override
   public String engineToString() {
      return sprbio.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\fE\u0001o\u0001n@R\u0001p\u0001o\u0005v\u0005p\u0013");
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof sprlvh) && !(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "cEwlUlJhShU^WhD-UhVxN\u007fBi\u0007yH-NcNyNlKdTh\u0007l\u0007HKJF`Fa\u0007lKjH\u007fNyO`\u0007}F\u007fF`ByB\u007fT-HoMhDy"
            )
         );
      }

      if (algorithmparameterspec instanceof sprlvh) {
         this.spr_u2031_ = (sprlvh)algorithmparameterspec;
      } else {
         DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
         this.spr_u2031_ = new sprlvh(dhparameterspec.getP(), dhparameterspec.getG());
      }
   }
}
