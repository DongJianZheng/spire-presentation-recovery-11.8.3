package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.PSource.PSpecified;

public class sprofg {
   public sprddm spr_u2533__u232B_/* $VF was: spr┳⌫ */(sprlem sprlem, AlgorithmParameterSpec algorithmparameterspec) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof OAEPParameterSpec) {
         if (algorithmparameterspec.equals(OAEPParameterSpec.DEFAULT)) {
            return new sprddm(sprlem, new spropm(spropm.spr_u2018_, spropm.spr_u201D_, spropm.spr_u2026_));
         }

         OAEPParameterSpec oaepparameterspec;
         OAEPParameterSpec oaepparameterspec1 = oaepparameterspec = (OAEPParameterSpec)algorithmparameterspec;
         PSource psource = oaepparameterspec1.getPSource();
         if (!oaepparameterspec1.getMGFAlgorithm().equals(OAEPParameterSpec.DEFAULT.getMGFAlgorithm())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("nAmV!"))
                  .append(OAEPParameterSpec.DEFAULT.getMGFAlgorithm())
                  .append(sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0005[\u001bQH]\rT\rH\tN\u0007HHI\u001dJ\u0018U\u001aN\r^F"))
                  .toString()
            );
         }

         sprddm sprddmx;
         if ((sprddmx = new sprcog().spr_u2524_/* $VF was: spr┤ */(oaepparameterspec.getDigestAlgorithm())).spr_u25D1_/* $VF was: spr◑ */() == null) {
            sprddmx = new sprddm(sprddmx.spr_u250F_/* $VF was: spr┏ */(), sprpen.spr_u2031_);
         }

         sprddm sprddmx__local37_17;
         if ((sprddmx__local37_17 = new sprcog().spr_u2524_/* $VF was: spr┤ */(((MGF1ParameterSpec)oaepparameterspec.getMGFParameters()).getDigestAlgorithm()))
               .spr_u25D1_/* $VF was: spr◑ */()
            == null) {
            sprddmx__local37_17 = new sprddm(sprddmx__local37_17.spr_u250F_/* $VF was: spr┏ */(), sprpen.spr_u2031_);
         }

         return new sprddm(sprlem, new spropm(sprddmx__local37_17, new sprddm(sprdl.spr_u21C6_, sprddmx__local37_17), new sprddm(sprdl.spr_u2444_, new sprfvg(((PSpecified)psource).getValue()))));
      } else {
         throw new InvalidAlgorithmParameterException(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZoDo@vA!_`]`Bd[d]!\\qJb\u000fqNr\\dK/"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 2 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = 2 << 3 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprddm spr_u224C__u232B_/* $VF was: spr≌⌫ */(sprlem sprlem, AlgorithmParameters algorithmparameters) throws InvalidAlgorithmParameterException {
      try {
         sprxgf sprxgf = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(algorithmparameters.getEncoded());
         return new sprddm(sprlem, sprxgf);
      } catch (IOException ioexception) {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0006[\nV\r\u001a\u001cUH_\u0006Y\u0007^\r\u001a\u0018[\u001a[\u0005_\u001c_\u001aIHU\nP\rY\u001c\u0000H")
               )
               .append(ioexception.getMessage())
               .toString()
         );
      }
   }
}
