package com.spire.presentation.packages;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.io.OutputStream;

public class sprlod {
   private static Set spr_u201D_ = Collections.unmodifiableSet(new HashSet());
   private static List spr_u2031_ = Collections.unmodifiableList(new ArrayList());

   public static sprmra spr_u2580__u2019_/* $VF was: spr▀’ */(boolean[] aboolean) {
      byte[] abyte1 = new byte[(aboolean.length + 7) / 8];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j != aboolean.length; j = i) {
         int k = i / 8;
         b0 = (byte)(abyte[i / 8] | (aboolean[i] ? 1 << 7 - i % 8 : 0));
         i++;
         abyte[k] = b0;
      }

      return (i = aboolean.length % 8) == 0 ? new sprmra(abyte) : new sprmra(abyte, 8 - i);
   }

   public static sprcyd spr_u25A2__u21A0_/* $VF was: spr▢↠ */(sprqa sprqa, sprbee sprbee) {
      try {
         return new sprcyd(spr_u258B__u21AE_/* $VF was: spr▋↮ */(sprbee, sprqa.spr_u250C_/* $VF was: spr┌ */(), spr_u2581__u21AE_/* $VF was: spr▁↮ */(sprqa, sprbee)));
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007i\nf\u000b|Dx\u0016g\u0000}\u0007mDk\u0001z\u0010a\u0002a\u0007i\u0010mD{\ro\ni\u0010}\u0016m")
         );
      }
   }

   public static Set spr_u2102__u21AE_/* $VF was: sprℂ↮ */(sprszd sprszd) {
      return sprszd == null ? spr_u201D_ : Collections.unmodifiableSet(new HashSet<>(Arrays.asList(sprszd.spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */())));
   }

      public static boolean spr_u2536__u2030_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1) {
      com.spire.presentation.packages.sprtzd recoveredValue0 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprtzd recoveredValue1 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprtzd)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
      if (!(recoveredValue3 != null)) {
         com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
         if (recoveredValue4 == null) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
            com.spire.presentation.packages.sprume recoveredValue6 = com.spire.presentation.packages.sprume.spr_u201D_;
            boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5)).equals((java.lang.Object)(recoveredValue6));
            if (!((recoveredValue7 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            return ((1 & 1) != 0);
         }
      }
      com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
      if (!(recoveredValue8 != null)) {
         com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
         if (recoveredValue9 == null) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
            com.spire.presentation.packages.sprume recoveredValue11 = com.spire.presentation.packages.sprume.spr_u201D_;
            boolean recoveredValue12 = ((java.lang.Object)(recoveredValue10)).equals((java.lang.Object)(recoveredValue11));
            if (!((recoveredValue12 ? 1 : 0) != 0)) {
               return ((0 & 1) != 0);
            }
            return ((1 & 1) != 0);
         }
      }
      com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
      com.spire.presentation.packages.spra recoveredValue14 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
      boolean recoveredValue15 = ((java.lang.Object)(recoveredValue13)).equals((java.lang.Object)(recoveredValue14));
      return recoveredValue15;
   }


   public static List spr_u244A__u201D_/* $VF was: spr⑊” */(sprszd sprszd) {
      return sprszd == null ? spr_u2031_ : Collections.unmodifiableList(Arrays.asList(sprszd.spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */()));
   }

   public static Set spr_u2446__u21AE_/* $VF was: spr⑆↮ */(sprszd sprszd) {
      return sprszd == null ? spr_u201D_ : Collections.unmodifiableSet(new HashSet<>(Arrays.asList(sprszd.spr_u2515__u2021_/* $VF was: spr┕‡ */())));
   }

   public static Date spr_u2154__u21A0_/* $VF was: spr⅔↠ */(sprrpe sprrpe) {
      try {
         return sprrpe.spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spriqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0007L\u000bA\f\r\u001dBI_\fN\u0006[\f_II\bY\f\u0017I"))
               .append(parseexception.getMessage())
               .toString()
         );
      }
   }

   public static sproqd spr_u2504__u21AE_/* $VF was: spr┄↮ */(sprqa sprqa, spruee spruee) {
      try {
         return new sproqd(spr_u252D__u21AE_/* $VF was: spr┭↮ */(spruee, sprqa.spr_u250C_/* $VF was: spr┌ */(), spr_u2581__u21AE_/* $VF was: spr▁↮ */(sprqa, spruee)));
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007i\nf\u000b|Dx\u0016g\u0000}\u0007mDi\u0010|\u0016a\u0006}\u0010mDk\u0001z\u0010a\u0002a\u0007i\u0010mD{\ro\ni\u0010}\u0016m"
            )
         );
      }
   }

   public static boolean[] spr_u2154__u21AE_/* $VF was: spr⅔↮ */(sprmra sprmra) {
      if (sprmra != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprmra.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
         boolean flag = true;
         boolean[] aboolean = aboolean1;

         int i;
         for (int j = i = 0; j != aboolean.length; j = ++i) {
            aboolean[i] = (abyte[i / 8] & 128 >>> i % 8) != 0;
         }

         return aboolean;
      } else {
         return null;
      }
   }

   public static void spr_u252E__u201D_/* $VF was: spr┮” */(spryae spryae, sprtzd sprtzd, boolean i, spra spra) throws sprqwd {
      try {
         spryae.spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd, (boolean)i, spra);
      } catch (IOException ioexception) {
         throw new sprqwd(
            new StringBuilder()
               .insert(0, spriqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nL\u0007C\u0006YIH\u0007N\u0006I\f\r\fU\u001dH\u0007^\u0000B\u0007\u0017I"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static spreud spr_u2541__u21AE_/* $VF was: spr╁↮ */(sprqa sprqa, sprxbe sprxbe) {
      try {
         return new spreud(spr_u2535__u21AE_/* $VF was: spr┵↮ */(sprxbe, sprqa.spr_u250C_/* $VF was: spr┌ */(), spr_u2581__u21AE_/* $VF was: spr▁↮ */(sprqa, sprxbe)));
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007i\nf\u000b|Dx\u0016g\u0000}\u0007mDk\u0001z\u0010a\u0002a\u0007i\u0010mD{\ro\ni\u0010}\u0016m")
         );
      }
   }

   private static byte[] spr_u2581__u21AE_(sprqa arg0, spra arg1) throws IOException {
      OutputStream var2 = arg0.spr_u233C_();
      (new sprpve(var2)).spr_u2158__u21C6_(arg1);
      var2.close();
      return arg0.spr_u2046_();
   }

   private static com.spire.presentation.packages.sprcge spr_u258B__u21AE_(com.spire.presentation.packages.sprbee arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) {
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg0));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg1));
      com.spire.presentation.packages.sprmra recoveredValue4 = new com.spire.presentation.packages.sprmra((byte[])(arg2));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue4));
      com.spire.presentation.packages.sprpse recoveredValue6 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
      com.spire.presentation.packages.sprcge recoveredValue7 = com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      return (com.spire.presentation.packages.sprcge)(recoveredValue7);
   }

   private static com.spire.presentation.packages.sproje spr_u2535__u21AE_(com.spire.presentation.packages.sprxbe arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) {
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg0));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg1));
      com.spire.presentation.packages.sprmra recoveredValue4 = new com.spire.presentation.packages.sprmra((byte[])(arg2));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue4));
      com.spire.presentation.packages.sprpse recoveredValue6 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
      com.spire.presentation.packages.sproje recoveredValue7 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      return (com.spire.presentation.packages.sproje)(recoveredValue7);
   }

   private static com.spire.presentation.packages.sprnfe spr_u252D__u21AE_(com.spire.presentation.packages.spruee arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) {
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg0));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg1));
      com.spire.presentation.packages.sprmra recoveredValue4 = new com.spire.presentation.packages.sprmra((byte[])(arg2));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue4));
      com.spire.presentation.packages.sprpse recoveredValue6 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
      com.spire.presentation.packages.sprnfe recoveredValue7 = com.spire.presentation.packages.sprnfe.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      return (com.spire.presentation.packages.sprnfe)(recoveredValue7);
   }
}
