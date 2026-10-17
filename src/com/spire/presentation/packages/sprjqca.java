package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public final class sprjqca {
   public static spreen spr_u246B__u2159_/* $VF was: spr⑫⅙ */(String s, String s1) {
      String s2 = spr_u258E__u2158_/* $VF was: spr▎⅘ */(s, s1);
      InputStream inputstream;
      if ((inputstream = sprjqca.class.getResourceAsStream(s2)) == null) {
         String s3 = spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "q\u0016P\u001cV\u0001@\u0016\u0003\u0015J\u001fFS\u0006\u0000\u0003\u001dL\u0007\u0003\u0015L\u0006M\u0017\u0003\u001aMSB\u0000P\u0016N\u0011O\n"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s2;
         throw new IllegalStateException(String.format(s3, aobject));
      }

      spreen spreen = com.spire.presentation.packages.spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream);

      try {
         inputstream.close();
         return spreen;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return spreen;
      }
   }

   private static java.lang.String spr_u258E__u2158_(java.lang.String arg0, java.lang.String arg1) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "\u0007\u0019G\u0017\u0006\tX\u0013Z\u001f\u0006\u0017[TK\u0015Z\u001f\u0006\bM\tG\u000fZ\u0019M\t\u0006";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue1)).insert((int)(0), (java.lang.String)(recoveredValue3));
      java.lang.StringBuilder recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(arg0));
      java.lang.String recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue5)).toString();
      java.lang.String recoveredValue7 = recoveredValue6;
      if (!(recoveredValue6 != null)) {
         java.lang.IllegalStateException recoveredValue11 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.spryio.spr_u2156__u201C_((java.lang.String)(("\u0003B\u0010H\u0012D\u0016m\u0012N\u0016\u0003\u001aPSM\u0006O\u001f"))))));
         throw recoveredValue11;
      }
      if (!(arg1 != null)) {
         java.lang.IllegalStateException recoveredValue15 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(("\u001cA\u0016M4I\u0017MZA\t\b\u0014]\u0016D"))))));
         throw recoveredValue15;
      }
      int recoveredValue16 = ((java.lang.String)(arg1)).length();
      if (!(recoveredValue16 != 0)) {
         java.lang.IllegalStateException recoveredValue20 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.spryio.spr_u2156__u201C_((java.lang.String)(("\u0015J\u001fF=B\u001eFSJ\u0000\u0003\u0016N\u0003W\n"))))));
         throw recoveredValue20;
      }
      int recoveredValue21 = ((java.lang.String)(recoveredValue7)).length();
      if (!(recoveredValue21 != 0)) {
         return (java.lang.String)(arg1);
      }
      int recoveredValue22 = 47;
      java.lang.String recoveredValue23 = ((java.lang.String)(recoveredValue7)).replace((char)((char)(46)), (char)((char)(recoveredValue22)));
      java.lang.String recoveredValue24 = recoveredValue23;
      int recoveredValue25 = ((java.lang.String)(recoveredValue23)).length();
      int recoveredValue26 = (recoveredValue25 - 1);
      char recoveredValue27 = ((java.lang.String)(recoveredValue23)).charAt((int)(recoveredValue26));
      if (recoveredValue27 == recoveredValue22) {
         java.lang.StringBuilder recoveredValue29 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue29)).insert((int)(0), (java.lang.String)(recoveredValue24));
         java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue30)).append((java.lang.String)(arg1));
         java.lang.String recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).toString();
         return (java.lang.String)(recoveredValue32);
      } else {
         java.lang.StringBuilder recoveredValue34 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue34)).insert((int)(0), (java.lang.String)(recoveredValue24));
         java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue35)).append((char)((char)(recoveredValue22)));
         java.lang.String recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue36)).toString();
         java.lang.String recoveredValue38 = recoveredValue37;
         java.lang.StringBuilder recoveredValue40 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue40)).insert((int)(0), (java.lang.String)(recoveredValue38));
         java.lang.StringBuilder recoveredValue42 = ((java.lang.StringBuilder)(recoveredValue41)).append((java.lang.String)(arg1));
         java.lang.String recoveredValue43 = ((java.lang.StringBuilder)(recoveredValue42)).toString();
         return (java.lang.String)(recoveredValue43);
      }
   }
}
