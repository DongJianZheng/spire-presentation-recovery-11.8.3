package com.spire.presentation.packages;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource.PSpecified;

public class sprtfc extends sprpmc {
   public OAEPParameterSpec spr_u2031_;

   @Override
   public byte[] engineGetEncoded(String s) {
      return !this.spr_u2520__u2031_/* $VF was: spr┠‱ */(s) && !s.equalsIgnoreCase(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Se>{2")) ? null : this.engineGetEncoded();
   }

   @Override
   public void engineInit(byte[] abyte) throws IOException {
      try {
         sprmge sprmge = com.spire.presentation.packages.sprmge.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         this.spr_u2031_ = new OAEPParameterSpec(
            sprmge.spr_u2541__u2013_/* $VF was: spr╁– */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            sprmge.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(),
            new MGF1ParameterSpec(
               sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmge.spr_u2046__u21C6_/* $VF was: spr⁆⇆ */().spr_u25D1_/* $VF was: spr◑ */())
                  .spr_u250F_/* $VF was: spr┏ */()
                  .spr_u2539__u2018_/* $VF was: spr┹‘ */()
            ),
            new PSpecified(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmge.spr_u2539__u21C7_/* $VF was: spr┹⇇ */().spr_u25D1_/* $VF was: spr◑ */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         );
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("H`r/g/pnjfb/INC_&_g}gbc{c}&jhlikoaa!"));
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new IOException(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005d?+*+=j'b/+\u0004J\u000e[k[*y*f.\u007f.ykn%h$o\"e,%"));
      }
   }

   @Override
   public byte[] engineGetEncoded() {
      sprije sprijexx = new sprije(sprflb.spr_u215B__u2031_/* $VF was: spr⅛‱ */(this.spr_u2031_.getDigestAlgorithm()), sprume.spr_u201D_);
      MGF1ParameterSpec mgf1parameterspec = (MGF1ParameterSpec)this.spr_u2031_.getMGFParameters();
      sprije sprijex = new sprije(sprm.spr_u2521_, new sprije(sprflb.spr_u215B__u2031_/* $VF was: spr⅛‱ */(mgf1parameterspec.getDigestAlgorithm()), sprume.spr_u201D_));
      PSpecified pspecified = (PSpecified)this.spr_u2031_.getPSource();
      sprije sprijexx__local45_14 = new sprije(sprm.spr_u222E_, new sprlqe(pspecified.getValue()));
      sprmge sprmge = new sprmge(sprijexx__local45_14, sprijex, sprijexx__local45_14);

      try {
         return sprmge.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new RuntimeException(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jt}i}&jhlikoaa/INC_Vntnkjrjt|"));
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec) throws InvalidParameterSpecException {
      if (!(algorithmparameterspec instanceof OAEPParameterSpec)) {
         throw new InvalidParameterSpecException(
            sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0004J\u000e[\u001bj9j&n?n9X;n(+9n:~\"y.ok\u007f$+\"e\"\u007f\"j'b8nkj%+\u0004J\u000e[kj'l$y\"\u007f#fk{*y*f.\u007f.y8+$i!n(\u007f"
            )
         );
      }

      this.spr_u2031_ = (OAEPParameterSpec)algorithmparameterspec;
   }

   @Override
   public String engineToString() {
      return sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@GJV/Vntnkjrjt|");
   }

   @Override
   public void engineInit(byte[] abyte, String s) throws IOException {
      if (!s.equalsIgnoreCase(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Se>{2")) && !s.equalsIgnoreCase("ASN.1")) {
         throw new IOException(new StringBuilder().insert(0, sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zhdh`qa&\u007fg}gbc{c}&ii}knr/")).append(s).toString());
      }

      this.engineInit(abyte);
   }

   @Override
   public AlgorithmParameterSpec spr_u2556__u2022_/* $VF was: spr╖• */(Class oclass) throws InvalidParameterSpecException {
      if (oclass == OAEPParameterSpec.class && this.spr_u2031_ != null) {
         return this.spr_u2031_;
      } else {
         throw new InvalidParameterSpecException(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">e e$|%+;j9j&n?n9+8{.hk{*x8n/+?dkD\nN\u001b+;j9j&n?n9xkd)a.h?%"));
      }
   }
}
