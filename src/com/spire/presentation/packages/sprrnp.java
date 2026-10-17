package com.spire.presentation.packages;

import java.io.IOException;
import java.net.ProtocolException;

public final class sprrnp {
   public final int spr_u2018_;
   public final String spr_u2020_;
   public static final int spr_u2026_ = 100;
   public static final int spr_u203C_ = 307;
   public static final int spr_u201D_ = 308;
   public final sprdaq spr_u2031_;

   @Override
   public String toString() {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder())
         .append(this.spr_u2031_ == sprdaq.spr_u2018_ ? sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002?\u001e;eZd[") : sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("p>l:\u0017[\u0016["));
      stringbuilder.append(' ').append(this.spr_u2018_);
      if (this.spr_u2020_ != null) {
         stringbuilder.append(' ').append(this.spr_u2020_);
      }

      return stringbuilder.toString();
   }

   public static com.spire.presentation.packages.sprrnp spr_u251E__u2512_(java.lang.String arg0) throws java.io.IOException {
      java.lang.String recoveredValue0 = "#\u001e?\u001aD{E";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprujaa.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      boolean recoveredValue2 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         java.lang.String recoveredValue3 = "q)aJ";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         boolean recoveredValue5 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            java.net.ProtocolException recoveredValue14 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprujaa.spr_u2156__u201C_((java.lang.String)(("\u001f\u0005/\u0013:\u000e)\u001f/\u000fj\u0018>\n>\u001e9K&\u0002$\u000epK"))))))))).append((java.lang.String)(arg0))))).toString())));
            throw recoveredValue14;
         } else {
            com.spire.presentation.packages.sprdaq recoveredValue15 = com.spire.presentation.packages.sprdaq.spr_u2018_;
            com.spire.presentation.packages.sprdaq recoveredValue16 = recoveredValue15;
            int recoveredValue17 = 4;
            int recoveredValue18 = ((java.lang.String)(arg0)).length();
            int recoveredValue19 = (recoveredValue17 + 3);
            if (!(recoveredValue18 >= recoveredValue19)) {
               java.net.ProtocolException recoveredValue28 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
               throw recoveredValue28;
            }
            int recoveredValue45;
            tryExitrecoveredValue29: {
      try {
               int recoveredValue30 = (recoveredValue17 + 3);
               java.lang.String recoveredValue31 = ((java.lang.String)(arg0)).substring((int)(recoveredValue17), (int)(recoveredValue30));
               int recoveredValue32 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue31));
               int recoveredValue33 = recoveredValue32;
               recoveredValue45 = (int)(recoveredValue33);
               break tryExitrecoveredValue29;
            } catch (java.lang.NumberFormatException recoveredValue35) {
               java.net.ProtocolException recoveredValue44 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprujaa.spr_u2156__u201C_((java.lang.String)(("\u001f\u0005/\u0013:\u000e)\u001f/\u000fj\u0018>\n>\u001e9K&\u0002$\u000epK"))))))))).append((java.lang.String)(arg0))))).toString())));
               throw recoveredValue44;
            }
            }
            java.lang.String recoveredValue46 = "";
            java.lang.String recoveredValue47 = recoveredValue46;
            int recoveredValue48 = ((java.lang.String)(arg0)).length();
            int recoveredValue49 = (recoveredValue17 + 3);
            if (recoveredValue48 <= recoveredValue49) {
               com.spire.presentation.packages.sprrnp recoveredValue51 = new com.spire.presentation.packages.sprrnp((com.spire.presentation.packages.sprdaq)(recoveredValue16), (int)(recoveredValue45), (java.lang.String)(recoveredValue47));
               return (com.spire.presentation.packages.sprrnp)(recoveredValue51);
            } else {
               int recoveredValue52 = (recoveredValue17 + 3);
               char recoveredValue53 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue52));
               if (!(recoveredValue53 == 32)) {
                  java.net.ProtocolException recoveredValue62 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue62;
               }
               int recoveredValue63 = (recoveredValue17 + 4);
               java.lang.String recoveredValue64 = ((java.lang.String)(arg0)).substring((int)(recoveredValue63));
               java.lang.String recoveredValue65 = recoveredValue64;
               com.spire.presentation.packages.sprrnp recoveredValue67 = new com.spire.presentation.packages.sprrnp((com.spire.presentation.packages.sprdaq)(recoveredValue16), (int)(recoveredValue45), (java.lang.String)(recoveredValue65));
               return (com.spire.presentation.packages.sprrnp)(recoveredValue67);
            }
         }
      } else {
         int recoveredValue68 = ((java.lang.String)(arg0)).length();
         if (recoveredValue68 < 9) {
            java.net.ProtocolException recoveredValue77 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
            throw recoveredValue77;
         } else {
            char recoveredValue78 = ((java.lang.String)(arg0)).charAt((int)(8));
            if (!(recoveredValue78 == 32)) {
               java.net.ProtocolException recoveredValue87 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
               throw recoveredValue87;
            }
            char recoveredValue88 = ((java.lang.String)(arg0)).charAt((int)(7));
            int recoveredValue89 = (recoveredValue88 - 48);
            int recoveredValue90 = recoveredValue89;
            int recoveredValue91 = 9;
            if (recoveredValue90 != 0) {
               if (recoveredValue90 != 1) {
                  java.net.ProtocolException recoveredValue100 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprujaa.spr_u2156__u201C_((java.lang.String)(("\u001f\u0005/\u0013:\u000e)\u001f/\u000fj\u0018>\n>\u001e9K&\u0002$\u000epK"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue100;
               } else {
                  com.spire.presentation.packages.sprdaq recoveredValue101 = com.spire.presentation.packages.sprdaq.spr_u2031_;
                  com.spire.presentation.packages.sprdaq recoveredValue102 = recoveredValue101;
                  int recoveredValue103 = ((java.lang.String)(arg0)).length();
                  int recoveredValue104 = (recoveredValue91 + 3);
                  if (!(recoveredValue103 >= recoveredValue104)) {
                     java.net.ProtocolException recoveredValue113 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue113;
                  }
                  int recoveredValue130;
                  tryExitrecoveredValue114: {
            try {
                     int recoveredValue115 = (recoveredValue91 + 3);
                     java.lang.String recoveredValue116 = ((java.lang.String)(arg0)).substring((int)(recoveredValue91), (int)(recoveredValue115));
                     int recoveredValue117 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue116));
                     int recoveredValue118 = recoveredValue117;
                     recoveredValue130 = (int)(recoveredValue118);
                     break tryExitrecoveredValue114;
                  } catch (java.lang.NumberFormatException recoveredValue120) {
                     java.net.ProtocolException recoveredValue129 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprujaa.spr_u2156__u201C_((java.lang.String)(("\u001f\u0005/\u0013:\u000e)\u001f/\u000fj\u0018>\n>\u001e9K&\u0002$\u000epK"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue129;
                  }
                  }
                  java.lang.String recoveredValue131 = "";
                  java.lang.String recoveredValue132 = recoveredValue131;
                  int recoveredValue133 = ((java.lang.String)(arg0)).length();
                  int recoveredValue134 = (recoveredValue91 + 3);
                  if (recoveredValue133 <= recoveredValue134) {
                     com.spire.presentation.packages.sprrnp recoveredValue136 = new com.spire.presentation.packages.sprrnp((com.spire.presentation.packages.sprdaq)(recoveredValue102), (int)(recoveredValue130), (java.lang.String)(recoveredValue132));
                     return (com.spire.presentation.packages.sprrnp)(recoveredValue136);
                  } else {
                     int recoveredValue137 = (recoveredValue91 + 3);
                     char recoveredValue138 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue137));
                     if (!(recoveredValue138 == 32)) {
                        java.net.ProtocolException recoveredValue147 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
                        throw recoveredValue147;
                     }
                     int recoveredValue148 = (recoveredValue91 + 4);
                     java.lang.String recoveredValue149 = ((java.lang.String)(arg0)).substring((int)(recoveredValue148));
                     java.lang.String recoveredValue150 = recoveredValue149;
                     com.spire.presentation.packages.sprrnp recoveredValue152 = new com.spire.presentation.packages.sprrnp((com.spire.presentation.packages.sprdaq)(recoveredValue102), (int)(recoveredValue130), (java.lang.String)(recoveredValue150));
                     return (com.spire.presentation.packages.sprrnp)(recoveredValue152);
                  }
               }
            } else {
               com.spire.presentation.packages.sprdaq recoveredValue153 = com.spire.presentation.packages.sprdaq.spr_u2018_;
               com.spire.presentation.packages.sprdaq recoveredValue154 = recoveredValue153;
               int recoveredValue155 = ((java.lang.String)(arg0)).length();
               int recoveredValue156 = (recoveredValue91 + 3);
               if (!(recoveredValue155 >= recoveredValue156)) {
                  java.net.ProtocolException recoveredValue165 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue165;
               }
               int recoveredValue182;
               tryExitrecoveredValue166: {
         try {
                  int recoveredValue167 = (recoveredValue91 + 3);
                  java.lang.String recoveredValue168 = ((java.lang.String)(arg0)).substring((int)(recoveredValue91), (int)(recoveredValue167));
                  int recoveredValue169 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue168));
                  int recoveredValue170 = recoveredValue169;
                  recoveredValue182 = (int)(recoveredValue170);
                  break tryExitrecoveredValue166;
               } catch (java.lang.NumberFormatException recoveredValue172) {
                  java.net.ProtocolException recoveredValue181 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprujaa.spr_u2156__u201C_((java.lang.String)(("\u001f\u0005/\u0013:\u000e)\u001f/\u000fj\u0018>\n>\u001e9K&\u0002$\u000epK"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue181;
               }
               }
               java.lang.String recoveredValue183 = "";
               java.lang.String recoveredValue184 = recoveredValue183;
               int recoveredValue185 = ((java.lang.String)(arg0)).length();
               int recoveredValue186 = (recoveredValue91 + 3);
               if (recoveredValue185 <= recoveredValue186) {
                  com.spire.presentation.packages.sprrnp recoveredValue188 = new com.spire.presentation.packages.sprrnp((com.spire.presentation.packages.sprdaq)(recoveredValue154), (int)(recoveredValue182), (java.lang.String)(recoveredValue184));
                  return (com.spire.presentation.packages.sprrnp)(recoveredValue188);
               } else {
                  int recoveredValue189 = (recoveredValue91 + 3);
                  char recoveredValue190 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue189));
                  if (!(recoveredValue190 == 32)) {
                     java.net.ProtocolException recoveredValue199 = new java.net.ProtocolException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprquba.spr_u2156__u201C_((java.lang.String)(("m\u0004]\u0012H\u000f[\u001e]\u000e\u0018\u0019L\u000bL\u001fKJT\u0003V\u000f\u0002J"))))))))).append((java.lang.String)(arg0))))).toString())));
                     throw recoveredValue199;
                  }
                  int recoveredValue200 = (recoveredValue91 + 4);
                  java.lang.String recoveredValue201 = ((java.lang.String)(arg0)).substring((int)(recoveredValue200));
                  java.lang.String recoveredValue202 = recoveredValue201;
                  com.spire.presentation.packages.sprrnp recoveredValue204 = new com.spire.presentation.packages.sprrnp((com.spire.presentation.packages.sprdaq)(recoveredValue154), (int)(recoveredValue182), (java.lang.String)(recoveredValue202));
                  return (com.spire.presentation.packages.sprrnp)(recoveredValue204);
               }
            }
         }
      }
   }

   public sprrnp(sprdaq sprdaq, int i, String s) {
      this.spr_u2031_ = sprdaq;
      this.spr_u2018_ = i;
      this.spr_u2020_ = s;
   }

   public static sprrnp spr_u2583__u252B_/* $VF was: spr▃┫ */(sprkaq sprkaq) {
      return new sprrnp(sprkaq.spr_u258D__u2534_/* $VF was: spr▍┴ */(), sprkaq.spr_u2591__u2534_/* $VF was: spr░┴ */(), sprkaq.spr_u21A0__u2533_/* $VF was: spr↠┳ */());
   }
}
