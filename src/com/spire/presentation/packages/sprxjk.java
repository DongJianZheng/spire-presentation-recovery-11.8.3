package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprxjk {
   private static final String spr_u2026_ = "ssh-rsa";
   private static final String spr_u203C_ = "ecdsa";
   private static final String spr_u201D_ = "ssh-dss";
   private static final String spr_u2031_ = "ssh-ed25519";

   public static byte[] spr_u2526__u2446_/* $VF was: spr┦⑆ */(spryye spryye) throws IOException {
      if (spryye == null) {
         throw new IllegalArgumentException(
            sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u001e\u0019\u001f\f\u00059\u0016\u001b\u0016\u0004\u0012\u001d\u0012\u001b\u0004I\u0000\b\u0004I\u0019\u001c\u001b\u0005Y"
            )
         );
      }

      if (spryye instanceof sprkik) {
         if (spryye.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
            throw new IllegalArgumentException(spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0016|\u000eX<m$O$P$I O6\u001d2\\6\u001d#R7\u001d S&O<M1T*S"));
         }

         sprkik sprkik = (sprkik)spryye;
         sprqfk sprqfk = new sprqfk();
         sprqfk.spr_u2525__u00AC_/* $VF was: spr┥¬ */("ssh-rsa");
         sprqfk.spr_u2580__u2446_/* $VF was: spr▀⑆ */(sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */());
         sprqfk.spr_u2580__u2446_/* $VF was: spr▀⑆ */(sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */());
         return sprqfk.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      } else if (spryye instanceof sprnzk) {
         sprqfk sprqfkx = new sprqfk();
         String s;
         if ((s = spruik.spr_u2520__u2446_/* $VF was: spr┠⑆ */(((sprnzk)spryye).spr_u25D1_/* $VF was: spr◑ */())) == null) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u001c\u0019\b\u0015\u0005\u0012I\u0003\u0006W\r\u0012\u001b\u001e\u001f\u0012I\u0004\u001a\u001fI\u0014\u001c\u0005\u001f\u0012I\u0019\b\u001a\fW\u000f\u0018\u001bW"
                     )
                  )
                  .append(((sprnzk)spryye).spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().getClass().getName())
                  .toString()
            );
         }

         sprqfkx.spr_u2525__u00AC_/* $VF was: spr┥¬ */(new StringBuilder().insert(0, spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X&Y6\\hN-\\w\u0010")).append(s).toString());
         sprqfkx.spr_u2525__u00AC_/* $VF was: spr┥¬ */(s);
         sprqfkx.spr_u2538__u2444_/* $VF was: spr┸⑄ */(((sprnzk)spryye).spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2593__u203B_/* $VF was: spr▓※ */(false));
         return sprqfkx.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      } else if (spryye instanceof sprytk) {
         sprytk sprytk;
         sprmqk sprmqk = (sprytk = (sprytk)spryye).spr_u25D1_/* $VF was: spr◑ */();
         sprqfk sprqfkxx = new sprqfk();
         sprqfkxx.spr_u2525__u00AC_/* $VF was: spr┥¬ */("ssh-dss");
         sprqfkxx.spr_u2580__u2446_/* $VF was: spr▀⑆ */(sprmqk.spr_u2523__u2046_/* $VF was: spr┣⁆ */());
         sprqfkxx.spr_u2580__u2446_/* $VF was: spr▀⑆ */(sprmqk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */());
         sprqfkxx.spr_u2580__u2446_/* $VF was: spr▀⑆ */(sprmqk.spr_u2584__u2020_/* $VF was: spr▄† */());
         sprqfkxx.spr_u2580__u2446_/* $VF was: spr▀⑆ */(sprytk.spr_u3181_());
         return sprqfkxx.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      } else if (spryye instanceof sprnuk) {
         sprqfk sprqfkxxx = new sprqfk();
         sprqfkxxx.spr_u2525__u00AC_/* $VF was: spr┥¬ */("ssh-ed25519");
         sprqfkxxx.spr_u2538__u2444_/* $VF was: spr┸⑄ */(((sprnuk)spryye).spr_u2018_/* $VF was: spr‘ */());
         return sprqfkxxx.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0019\b\u0015\u0005\u0012I\u0003\u0006W\n\u0018\u0007\u0001\f\u0005\u001dW"))
               .append(spryye.getClass().getName())
               .append(spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("eI*\u001d5H'Q,^eV D"))
               .toString()
         );
      }
   }

   public static spryye spr_u2587__u2446_/* $VF was: spr▇⑆ */(byte[] abyte) {
      return spr_u21A0__u2446_/* $VF was: spr↠⑆ */(new spromk(abyte));
   }

   public static com.spire.presentation.packages.spryye spr_u21A0__u2446_(com.spire.presentation.packages.spromk arg0) {
      java.lang.Object recoveredValue0 = null;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u251F__u2446_();
      java.lang.String recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "ssh-rsa";
      boolean recoveredValue4 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue2));
      if ((recoveredValue4 ? 1 : 0) == 0) {
         java.lang.String recoveredValue5 = "ssh-dss";
         boolean recoveredValue6 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue2));
         if ((recoveredValue6 ? 1 : 0) == 0) {
            java.lang.String recoveredValue7 = "ecdsa";
            boolean recoveredValue8 = ((java.lang.String)(recoveredValue2)).startsWith((java.lang.String)(recoveredValue7));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               java.lang.String recoveredValue9 = "ssh-ed25519";
               boolean recoveredValue10 = ((java.lang.String)(recoveredValue9)).equals((java.lang.Object)(recoveredValue2));
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  if (!(recoveredValue0 != null)) {
                     java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("H+\\'Q \u001d1ReM$O6XeV D"))))));
                     throw recoveredValue14;
                  }
                  boolean recoveredValue15 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u215E__u2440_();
                  if (!((recoveredValue15 ? 1 : 0) == 0)) {
                     java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0013\f\u0014\u0006\u0013\f\u0013I\u001c\f\u000eI\u001f\b\u0004I\u0003\u001b\u0016\u0000\u001b\u0000\u0019\u000eW\r\u0016\u001d\u0016"))))));
                     throw recoveredValue19;
                  }
                  return (com.spire.presentation.packages.spryye)((com.spire.presentation.packages.spryye)(recoveredValue0));
               } else {
                  byte[] recoveredValue20 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u2587__u2326_();
                  byte[] recoveredValue21 = recoveredValue20;
                  int recoveredValue22 = recoveredValue20.length;
                  if (!(recoveredValue22 == 32)) {
                     java.lang.IllegalStateException recoveredValue26 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0019\u0002\u000b\u001b\u0000\u0014I\u001c\f\u000eI\u0001\b\u001b\u001c\u0012I\u0018\u000fW\u001e\u0005\u0006\u0019\u000eW\u0005\u0012\u0007\u0010\u001d\u001f"))))));
                     throw recoveredValue26;
                  }
                  com.spire.presentation.packages.sprnuk recoveredValue28 = new com.spire.presentation.packages.sprnuk((byte[])(recoveredValue21), (int)(0));
                  com.spire.presentation.packages.sprnuk recoveredValue29 = recoveredValue28;
                  if (!(recoveredValue29 != null)) {
                     java.lang.IllegalArgumentException recoveredValue33 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("H+\\'Q \u001d1ReM$O6XeV D"))))));
                     throw recoveredValue33;
                  }
                  boolean recoveredValue34 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u215E__u2440_();
                  if (!((recoveredValue34 ? 1 : 0) == 0)) {
                     java.lang.IllegalArgumentException recoveredValue38 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0013\f\u0014\u0006\u0013\f\u0013I\u001c\f\u000eI\u001f\b\u0004I\u0003\u001b\u0016\u0000\u001b\u0000\u0019\u000eW\r\u0016\u001d\u0016"))))));
                     throw recoveredValue38;
                  }
                  return (com.spire.presentation.packages.spryye)(recoveredValue29);
               }
            } else {
               java.lang.String recoveredValue39 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u251F__u2446_();
               java.lang.String recoveredValue40 = recoveredValue39;
               com.spire.presentation.packages.sprlem recoveredValue41 = com.spire.presentation.packages.spruik.spr_u2507__u06E9_((java.lang.String)(recoveredValue39));
               com.spire.presentation.packages.sprlem recoveredValue42 = recoveredValue41;
               com.spire.presentation.packages.sprhfm recoveredValue43 = com.spire.presentation.packages.spruik.spr_u253D__u2446_((com.spire.presentation.packages.sprlem)(recoveredValue41));
               com.spire.presentation.packages.sprhfm recoveredValue44 = recoveredValue43;
               if (!(recoveredValue43 != null)) {
                  java.lang.IllegalStateException recoveredValue57 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0002\u0007\u0016\u000b\u001b\fW\u001d\u0018I\u0011\u0000\u0019\rW\n\u0002\u001b\u0001\fW\u000f\u0018\u001bW"))))))))).append((java.lang.String)(recoveredValue2))))).append((java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("eH6T+Ze^0O3XeS$P \u001d"))))))))).append((java.lang.String)(recoveredValue40))))).toString())));
                  throw recoveredValue57;
               }
               com.spire.presentation.packages.sprgxh recoveredValue58 = ((com.spire.presentation.packages.sprhfm)(recoveredValue44)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue59 = recoveredValue58;
               byte[] recoveredValue60 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u2587__u2326_();
               byte[] recoveredValue61 = recoveredValue60;
               com.spire.presentation.packages.sprnzk recoveredValue66 = new com.spire.presentation.packages.sprnzk((com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprgxh)(recoveredValue59)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue61)))), (com.spire.presentation.packages.sprqxk)((new com.spire.presentation.packages.sprxrk((com.spire.presentation.packages.sprlem)(recoveredValue42), (com.spire.presentation.packages.sprhfm)(recoveredValue44)))));
               com.spire.presentation.packages.sprnzk recoveredValue67 = recoveredValue66;
               if (!(recoveredValue66 != null)) {
                  java.lang.IllegalArgumentException recoveredValue71 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("H+\\'Q \u001d1ReM$O6XeV D"))))));
                  throw recoveredValue71;
               }
               boolean recoveredValue72 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u215E__u2440_();
               if (!((recoveredValue72 ? 1 : 0) == 0)) {
                  java.lang.IllegalArgumentException recoveredValue76 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0013\f\u0014\u0006\u0013\f\u0013I\u001c\f\u000eI\u001f\b\u0004I\u0003\u001b\u0016\u0000\u001b\u0000\u0019\u000eW\r\u0016\u001d\u0016"))))));
                  throw recoveredValue76;
               }
               return (com.spire.presentation.packages.spryye)(recoveredValue67);
            }
         } else {
            java.math.BigInteger recoveredValue77 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u258F__u2444_();
            java.math.BigInteger recoveredValue78 = recoveredValue77;
            java.math.BigInteger recoveredValue79 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u258F__u2444_();
            java.math.BigInteger recoveredValue80 = recoveredValue79;
            java.math.BigInteger recoveredValue81 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u258F__u2444_();
            java.math.BigInteger recoveredValue82 = recoveredValue81;
            java.math.BigInteger recoveredValue83 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u258F__u2444_();
            java.math.BigInteger recoveredValue84 = recoveredValue83;
            com.spire.presentation.packages.sprytk recoveredValue88 = new com.spire.presentation.packages.sprytk((java.math.BigInteger)(recoveredValue84), (com.spire.presentation.packages.sprmqk)((new com.spire.presentation.packages.sprmqk((java.math.BigInteger)(recoveredValue78), (java.math.BigInteger)(recoveredValue80), (java.math.BigInteger)(recoveredValue82)))));
            com.spire.presentation.packages.sprytk recoveredValue89 = recoveredValue88;
            if (!(recoveredValue88 != null)) {
               java.lang.IllegalArgumentException recoveredValue93 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("H+\\'Q \u001d1ReM$O6XeV D"))))));
               throw recoveredValue93;
            }
            boolean recoveredValue94 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u215E__u2440_();
            if (!((recoveredValue94 ? 1 : 0) == 0)) {
               java.lang.IllegalArgumentException recoveredValue98 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0013\f\u0014\u0006\u0013\f\u0013I\u001c\f\u000eI\u001f\b\u0004I\u0003\u001b\u0016\u0000\u001b\u0000\u0019\u000eW\r\u0016\u001d\u0016"))))));
               throw recoveredValue98;
            }
            return (com.spire.presentation.packages.spryye)(recoveredValue89);
         }
      } else {
         java.math.BigInteger recoveredValue99 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u258F__u2444_();
         java.math.BigInteger recoveredValue100 = recoveredValue99;
         java.math.BigInteger recoveredValue101 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u258F__u2444_();
         java.math.BigInteger recoveredValue102 = recoveredValue101;
         com.spire.presentation.packages.sprkik recoveredValue104 = new com.spire.presentation.packages.sprkik((boolean)(((0 & 1) != 0)), (java.math.BigInteger)(recoveredValue102), (java.math.BigInteger)(recoveredValue100));
         com.spire.presentation.packages.sprkik recoveredValue105 = recoveredValue104;
         if (!(recoveredValue104 != null)) {
            java.lang.IllegalArgumentException recoveredValue109 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("H+\\'Q \u001d1ReM$O6XeV D"))))));
            throw recoveredValue109;
         }
         boolean recoveredValue110 = ((com.spire.presentation.packages.spromk)(arg0)).spr_u215E__u2440_();
         if (!((recoveredValue110 ? 1 : 0) == 0)) {
            java.lang.IllegalArgumentException recoveredValue114 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(("\u0013\f\u0014\u0006\u0013\f\u0013I\u001c\f\u000eI\u001f\b\u0004I\u0003\u001b\u0016\u0000\u001b\u0000\u0019\u000eW\r\u0016\u001d\u0016"))))));
            throw recoveredValue114;
         }
         return (com.spire.presentation.packages.spryye)(recoveredValue105);
      }
   }
}
