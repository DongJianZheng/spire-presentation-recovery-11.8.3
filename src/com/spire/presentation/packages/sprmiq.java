package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class sprmiq {
   private static final Pattern spr_u00B6_ = Pattern.compile(
      sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "\\\u001b\u0014mOx]o<&J=&j=wJ~JfDcBa@mLi9\u0018\u0007<\u001b:\u0019\u001aLnZoX}O\u001c\u0006j\u001d\u0006J\u001dWj^jFdCbA`MlI\u00198'\u001c;\u001a9:lN;Eo<\u0019E\u001aMnEnNx"
      )
   );
   private final String spr_u201C_;
   private final String spr_u2018_;
   private static final String spr_u2020_ = "\"([^\"]*)\"";
   private final String spr_u2026_;
   private final String spr_u203C_;
   private static final Pattern spr_u201D_ = Pattern.compile(
      sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */("u;<M'!p:mMdM|CyE{GwKs>\u0002\u0000&\u001c \u001e\u0000KtOu;<M'!p:mMdM|CyE{GwKs>\u0002\u0000&\u001c \u001e\u0000Kt")
   );
   private static final String spr_u2031_ = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

   public String spr_uFE34__u2533_/* $VF was: spr︴┳ */() {
      return this.spr_u201C_;
   }

   public static com.spire.presentation.packages.sprmiq spr_u251E__u2512_(java.lang.String arg0) {
      java.util.regex.Pattern recoveredValue0 = com.spire.presentation.packages.sprmiq.spr_u201D_;
      java.util.regex.Matcher recoveredValue1 = ((java.util.regex.Pattern)(recoveredValue0)).matcher((java.lang.CharSequence)(arg0));
      java.util.regex.Matcher recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((java.util.regex.Matcher)(recoveredValue1)).lookingAt();
      if (!((recoveredValue3 ? 1 : 0) != 0)) {
         return (com.spire.presentation.packages.sprmiq)(null);
      }
      java.lang.String recoveredValue4 = ((java.util.regex.Matcher)(recoveredValue2)).group((int)(1));
      java.util.Locale recoveredValue5 = java.util.Locale.US;
      java.lang.String recoveredValue6 = ((java.lang.String)(recoveredValue4)).toLowerCase((java.util.Locale)(recoveredValue5));
      java.lang.String recoveredValue7 = recoveredValue6;
      java.lang.String recoveredValue8 = ((java.util.regex.Matcher)(recoveredValue2)).group((int)(2));
      java.util.Locale recoveredValue9 = java.util.Locale.US;
      java.lang.String recoveredValue10 = ((java.lang.String)(recoveredValue8)).toLowerCase((java.util.Locale)(recoveredValue9));
      java.lang.String recoveredValue11 = recoveredValue10;
      java.lang.Object recoveredValue12 = null;
      java.util.regex.Pattern recoveredValue13 = com.spire.presentation.packages.sprmiq.spr_u00B6_;
      java.util.regex.Matcher recoveredValue14 = ((java.util.regex.Pattern)(recoveredValue13)).matcher((java.lang.CharSequence)(arg0));
      java.util.regex.Matcher recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((java.util.regex.Matcher)(recoveredValue2)).end();
      int recoveredValue17 = recoveredValue16;
      java.lang.String recoveredValue18 = (java.lang.String)((java.lang.String)(recoveredValue12));
      int recoveredValue19 = (int)(recoveredValue17);
      int recoveredValue20 = (int)(recoveredValue16);
      looprecoveredValue21: while (true) {
         int recoveredValue22 = ((java.lang.String)(arg0)).length();
         if (recoveredValue20 >= recoveredValue22) {
            com.spire.presentation.packages.sprmiq recoveredValue24 = new com.spire.presentation.packages.sprmiq((java.lang.String)(arg0), (java.lang.String)(recoveredValue7), (java.lang.String)(recoveredValue11), (java.lang.String)(recoveredValue18));
            return (com.spire.presentation.packages.sprmiq)(recoveredValue24);
         } else {
            int recoveredValue25 = ((java.lang.String)(arg0)).length();
            java.util.regex.Matcher recoveredValue26 = ((java.util.regex.Matcher)(recoveredValue15)).region((int)(recoveredValue19), (int)(recoveredValue25));
            boolean recoveredValue27 = ((java.util.regex.Matcher)(recoveredValue15)).lookingAt();
            if (!((recoveredValue27 ? 1 : 0) != 0)) {
               return (com.spire.presentation.packages.sprmiq)(null);
            }
            java.lang.String recoveredValue28 = ((java.util.regex.Matcher)(recoveredValue15)).group((int)(1));
            java.lang.String recoveredValue29 = recoveredValue28;
            if (recoveredValue28 == null) {
               int recoveredValue30 = ((java.util.regex.Matcher)(recoveredValue15)).end();
               int recoveredValue31 = recoveredValue30;
               java.lang.String recoveredValue32 = (java.lang.String)(recoveredValue18);
               int recoveredValue33 = (int)(recoveredValue31);
               int recoveredValue34 = (int)(recoveredValue30);
               recoveredValue18 = recoveredValue32;
               recoveredValue19 = recoveredValue33;
               recoveredValue20 = recoveredValue34;
               continue looprecoveredValue21;
            } else {
               java.lang.String recoveredValue35 = "charset";
               boolean recoveredValue36 = ((java.lang.String)(recoveredValue29)).equalsIgnoreCase((java.lang.String)(recoveredValue35));
               if ((recoveredValue36 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue37 = ((java.util.regex.Matcher)(recoveredValue15)).group((int)(2));
                  if (recoveredValue37 == null) {
                     java.lang.String recoveredValue38 = ((java.util.regex.Matcher)(recoveredValue15)).group((int)(3));
                     java.lang.String recoveredValue39 = recoveredValue38;
                     if (recoveredValue18 == null) {
                        java.lang.String recoveredValue40 = recoveredValue39;
                        int recoveredValue41 = ((java.util.regex.Matcher)(recoveredValue15)).end();
                        int recoveredValue42 = recoveredValue41;
                        java.lang.String recoveredValue43 = (java.lang.String)(recoveredValue40);
                        int recoveredValue44 = (int)(recoveredValue42);
                        int recoveredValue45 = (int)(recoveredValue41);
                        recoveredValue18 = recoveredValue43;
                        recoveredValue19 = recoveredValue44;
                        recoveredValue20 = recoveredValue45;
                        continue looprecoveredValue21;
                     } else {
                        boolean recoveredValue46 = ((java.lang.String)(recoveredValue39)).equalsIgnoreCase((java.lang.String)(recoveredValue18));
                        if (!((recoveredValue46 ? 1 : 0) != 0)) {
                           java.lang.IllegalArgumentException recoveredValue55 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxqo.spr_u2156__u201C_((java.lang.String)(("\n\u0012+\u0013.\u0017+\u0002g\u0003.\u0001!\u00025\u0002)\u0013g\u0004/\u00065\u0014\"\u00134]g"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue55;
                        }
                        java.lang.String recoveredValue56 = recoveredValue39;
                        int recoveredValue57 = ((java.util.regex.Matcher)(recoveredValue15)).end();
                        int recoveredValue58 = recoveredValue57;
                        java.lang.String recoveredValue59 = (java.lang.String)(recoveredValue56);
                        int recoveredValue60 = (int)(recoveredValue58);
                        int recoveredValue61 = (int)(recoveredValue57);
                        recoveredValue18 = recoveredValue59;
                        recoveredValue19 = recoveredValue60;
                        recoveredValue20 = recoveredValue61;
                        continue looprecoveredValue21;
                     }
                  } else {
                     java.lang.String recoveredValue62 = ((java.util.regex.Matcher)(recoveredValue15)).group((int)(2));
                     java.lang.String recoveredValue63 = recoveredValue62;
                     if (recoveredValue18 == null) {
                        java.lang.String recoveredValue64 = recoveredValue63;
                        int recoveredValue65 = ((java.util.regex.Matcher)(recoveredValue15)).end();
                        int recoveredValue66 = recoveredValue65;
                        java.lang.String recoveredValue67 = (java.lang.String)(recoveredValue64);
                        int recoveredValue68 = (int)(recoveredValue66);
                        int recoveredValue69 = (int)(recoveredValue65);
                        recoveredValue18 = recoveredValue67;
                        recoveredValue19 = recoveredValue68;
                        recoveredValue20 = recoveredValue69;
                        continue looprecoveredValue21;
                     } else {
                        boolean recoveredValue70 = ((java.lang.String)(recoveredValue63)).equalsIgnoreCase((java.lang.String)(recoveredValue18));
                        if (!((recoveredValue70 ? 1 : 0) != 0)) {
                           java.lang.IllegalArgumentException recoveredValue79 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxqo.spr_u2156__u201C_((java.lang.String)(("\n\u0012+\u0013.\u0017+\u0002g\u0003.\u0001!\u00025\u0002)\u0013g\u0004/\u00065\u0014\"\u00134]g"))))))))).append((java.lang.String)(arg0))))).toString())));
                           throw recoveredValue79;
                        }
                        java.lang.String recoveredValue80 = recoveredValue63;
                        int recoveredValue81 = ((java.util.regex.Matcher)(recoveredValue15)).end();
                        int recoveredValue82 = recoveredValue81;
                        java.lang.String recoveredValue83 = (java.lang.String)(recoveredValue80);
                        int recoveredValue84 = (int)(recoveredValue82);
                        int recoveredValue85 = (int)(recoveredValue81);
                        recoveredValue18 = recoveredValue83;
                        recoveredValue19 = recoveredValue84;
                        recoveredValue20 = recoveredValue85;
                        continue looprecoveredValue21;
                     }
                  }
               } else {
                  int recoveredValue86 = ((java.util.regex.Matcher)(recoveredValue15)).end();
                  int recoveredValue87 = recoveredValue86;
                  java.lang.String recoveredValue88 = (java.lang.String)(recoveredValue18);
                  int recoveredValue89 = (int)(recoveredValue87);
                  int recoveredValue90 = (int)(recoveredValue86);
                  recoveredValue18 = recoveredValue88;
                  recoveredValue19 = recoveredValue89;
                  recoveredValue20 = recoveredValue90;
                  continue looprecoveredValue21;
               }
            }
         }
      }
   }

   public String spr_u258F__u2018_/* $VF was: spr▏‘ */() {
      return this.spr_u2018_;
   }

   @Override
   public String toString() {
      return this.spr_u2026_;
   }

   public Charset spr_u2153__u2536_/* $VF was: spr⅓┶ */() {
      return this.spr_u203C_ != null ? Charset.forName(this.spr_u203C_) : null;
   }

   public Charset spr_u258F__u2533_/* $VF was: spr▏┳ */(Charset charset) {
      return this.spr_u203C_ != null ? Charset.forName(this.spr_u203C_) : charset;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprmiq && ((sprmiq)object).spr_u2026_.equals(this.spr_u2026_);
   }

   @Override
   public int hashCode() {
      return this.spr_u2026_.hashCode();
   }

   private sprmiq(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u2018_ = arg1;
      this.spr_u201C_ = arg2;
      this.spr_u203C_ = arg3;
   }
}
