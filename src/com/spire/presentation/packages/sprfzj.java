package com.spire.presentation.packages;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;

public class sprfzj extends sprxwj {
   private final sprrr spr_u2031_;

   public sprfzj(sprctg sprctg, sprrr sprrr) {
      super(sprctg);
      this.spr_u2031_ = sprrr;
   }

   public java.security.PublicKey spr_u2447_() {
      com.spire.presentation.packages.sprctg recoveredValue0 = ((com.spire.presentation.packages.sprxwj)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprctg)(recoveredValue0)).spr_u2530__u232C_();
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprlem recoveredValue2 = com.spire.presentation.packages.sprhr.spr_u2026_;
         com.spire.presentation.packages.sprlem recoveredValue3 = (com.spire.presentation.packages.sprlem)(recoveredValue2);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprlem recoveredValue5 = (com.spire.presentation.packages.sprlem)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprhfm recoveredValue6 = com.spire.presentation.packages.sprynm.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue3));
               com.spire.presentation.packages.sprhfm recoveredValue7 = recoveredValue6;
               com.spire.presentation.packages.sprgxh recoveredValue8 = ((com.spire.presentation.packages.sprhfm)(recoveredValue6)).spr_u00AC__u203C_();
               com.spire.presentation.packages.sprgxh recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sprctg recoveredValue10 = ((com.spire.presentation.packages.sprxwj)(this)).spr_u2031_;
               com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprctg)(recoveredValue10)).spr_u2506__u232D_();
               boolean recoveredValue12 = ((java.lang.Object)(recoveredValue11) instanceof com.spire.presentation.packages.sprqmh);
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  java.lang.IllegalStateException recoveredValue16 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprevy.spr_u2156__u201C_((java.lang.String)(("X\u0018I\u0005S\u0013T\u000fS@I\u000f\u001d\u0010H\u0002Q\t^@K\u0005O\t[\t^\u0001I\tR\u000e\u001d\u000bX\u0019\u001d\u000eR\u0014\u001d\u0013H\u0010M\u000fO\u0014X\u0004"))))));
                  throw recoveredValue16;
               } else {
                  com.spire.presentation.packages.sprctg recoveredValue17 = ((com.spire.presentation.packages.sprxwj)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprco recoveredValue18 = ((com.spire.presentation.packages.sprctg)(recoveredValue17)).spr_u2506__u232D_();
                  com.spire.presentation.packages.sprqmh recoveredValue19 = (com.spire.presentation.packages.sprqmh)((java.lang.Object)(recoveredValue18));
                  com.spire.presentation.packages.sprqmh recoveredValue20 = recoveredValue19;
                  boolean recoveredValue21 = ((java.lang.Object)(recoveredValue19) instanceof com.spire.presentation.packages.sprgfh);
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     boolean recoveredValue22 = ((java.lang.Object)(recoveredValue20) instanceof com.spire.presentation.packages.sprdlh);
                     if ((recoveredValue22 ? 1 : 0) == 0) {
                        java.lang.IllegalStateException recoveredValue26 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfbp.spr_u2156__u201C_((java.lang.String)(("hqvqrhs?vzd?ifmz"))))));
                        throw recoveredValue26;
                     } else {
                        byte[] recoveredValue27 = ((com.spire.presentation.packages.sprqmh)(recoveredValue20)).spr_u250C__u232D_();
                        byte[] recoveredValue28 = recoveredValue27;
                        com.spire.presentation.packages.spreuh recoveredValue29 = ((com.spire.presentation.packages.sprgxh)(recoveredValue9)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue28));
                        com.spire.presentation.packages.spreuh recoveredValue30 = ((com.spire.presentation.packages.spreuh)(recoveredValue29)).spr_u253D__u203C_();
                        com.spire.presentation.packages.spreuh recoveredValue31 = recoveredValue30;
                        try {
                           com.spire.presentation.packages.sprrr recoveredValue32 = ((com.spire.presentation.packages.sprfzj)(this)).spr_u2031_;
                           java.lang.String recoveredValue33 = "EC";
                           java.security.KeyFactory recoveredValue34 = ((com.spire.presentation.packages.sprrr)(recoveredValue32)).spr_u2158_((java.lang.String)(recoveredValue33));
                           java.security.KeyFactory recoveredValue35 = recoveredValue34;
                           java.security.spec.ECParameterSpec recoveredValue36 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue7));
                           java.security.spec.ECParameterSpec recoveredValue37 = recoveredValue36;
                           java.security.spec.ECPoint recoveredValue38 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue31));
                           java.security.spec.ECPoint recoveredValue39 = recoveredValue38;
                           java.security.spec.ECPublicKeySpec recoveredValue41 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue39), (java.security.spec.ECParameterSpec)(recoveredValue37));
                           java.security.PublicKey recoveredValue42 = ((java.security.KeyFactory)(recoveredValue35)).generatePublic((java.security.spec.KeySpec)(recoveredValue41));
                           return (java.security.PublicKey)(recoveredValue42);
                        } catch (java.lang.Exception recoveredValue43) {
                           java.lang.IllegalStateException recoveredValue46 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue43)).getMessage())), (java.lang.Throwable)(recoveredValue43));
                           throw recoveredValue46;
                        }
                     }
                  } else {
                     byte[] recoveredValue47 = ((com.spire.presentation.packages.sprqmh)(recoveredValue20)).spr_u250C__u232D_();
                     byte[] recoveredValue48 = recoveredValue47;
                     com.spire.presentation.packages.spreuh recoveredValue49 = ((com.spire.presentation.packages.sprgxh)(recoveredValue9)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue48));
                     com.spire.presentation.packages.spreuh recoveredValue50 = ((com.spire.presentation.packages.spreuh)(recoveredValue49)).spr_u253D__u203C_();
                     com.spire.presentation.packages.spreuh recoveredValue51 = recoveredValue50;
                     try {
                        com.spire.presentation.packages.sprrr recoveredValue52 = ((com.spire.presentation.packages.sprfzj)(this)).spr_u2031_;
                        java.lang.String recoveredValue53 = "EC";
                        java.security.KeyFactory recoveredValue54 = ((com.spire.presentation.packages.sprrr)(recoveredValue52)).spr_u2158_((java.lang.String)(recoveredValue53));
                        java.security.KeyFactory recoveredValue55 = recoveredValue54;
                        java.security.spec.ECParameterSpec recoveredValue56 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue7));
                        java.security.spec.ECParameterSpec recoveredValue57 = recoveredValue56;
                        java.security.spec.ECPoint recoveredValue58 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue51));
                        java.security.spec.ECPoint recoveredValue59 = recoveredValue58;
                        java.security.spec.ECPublicKeySpec recoveredValue61 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue59), (java.security.spec.ECParameterSpec)(recoveredValue57));
                        java.security.PublicKey recoveredValue62 = ((java.security.KeyFactory)(recoveredValue55)).generatePublic((java.security.spec.KeySpec)(recoveredValue61));
                        return (java.security.PublicKey)(recoveredValue62);
                     } catch (java.lang.Exception recoveredValue63) {
                        java.lang.IllegalStateException recoveredValue66 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue63)).getMessage())), (java.lang.Throwable)(recoveredValue63));
                        throw recoveredValue66;
                     }
                  }
               }
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprlem recoveredValue67 = com.spire.presentation.packages.spris.spr_uFE3B_;
         com.spire.presentation.packages.sprhfm recoveredValue68 = com.spire.presentation.packages.sprlfm.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue67));
         com.spire.presentation.packages.sprhfm recoveredValue69 = recoveredValue68;
         com.spire.presentation.packages.sprgxh recoveredValue70 = ((com.spire.presentation.packages.sprhfm)(recoveredValue68)).spr_u00AC__u203C_();
         com.spire.presentation.packages.sprgxh recoveredValue71 = recoveredValue70;
         com.spire.presentation.packages.sprctg recoveredValue72 = ((com.spire.presentation.packages.sprxwj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprco recoveredValue73 = ((com.spire.presentation.packages.sprctg)(recoveredValue72)).spr_u2506__u232D_();
         boolean recoveredValue74 = ((java.lang.Object)(recoveredValue73) instanceof com.spire.presentation.packages.sprqmh);
         if ((recoveredValue74 ? 1 : 0) == 0) {
            java.lang.IllegalStateException recoveredValue78 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprevy.spr_u2156__u201C_((java.lang.String)(("X\u0018I\u0005S\u0013T\u000fS@I\u000f\u001d\u0010H\u0002Q\t^@K\u0005O\t[\t^\u0001I\tR\u000e\u001d\u000bX\u0019\u001d\u000eR\u0014\u001d\u0013H\u0010M\u000fO\u0014X\u0004"))))));
            throw recoveredValue78;
         } else {
            com.spire.presentation.packages.sprctg recoveredValue79 = ((com.spire.presentation.packages.sprxwj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue80 = ((com.spire.presentation.packages.sprctg)(recoveredValue79)).spr_u2506__u232D_();
            com.spire.presentation.packages.sprqmh recoveredValue81 = (com.spire.presentation.packages.sprqmh)((java.lang.Object)(recoveredValue80));
            com.spire.presentation.packages.sprqmh recoveredValue82 = recoveredValue81;
            boolean recoveredValue83 = ((java.lang.Object)(recoveredValue81) instanceof com.spire.presentation.packages.sprgfh);
            if ((recoveredValue83 ? 1 : 0) == 0) {
               boolean recoveredValue84 = ((java.lang.Object)(recoveredValue82) instanceof com.spire.presentation.packages.sprdlh);
               if ((recoveredValue84 ? 1 : 0) == 0) {
                  java.lang.IllegalStateException recoveredValue88 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfbp.spr_u2156__u201C_((java.lang.String)(("hqvqrhs?vzd?ifmz"))))));
                  throw recoveredValue88;
               } else {
                  byte[] recoveredValue89 = ((com.spire.presentation.packages.sprqmh)(recoveredValue82)).spr_u250C__u232D_();
                  byte[] recoveredValue90 = recoveredValue89;
                  com.spire.presentation.packages.spreuh recoveredValue91 = ((com.spire.presentation.packages.sprgxh)(recoveredValue71)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue90));
                  com.spire.presentation.packages.spreuh recoveredValue92 = ((com.spire.presentation.packages.spreuh)(recoveredValue91)).spr_u253D__u203C_();
                  com.spire.presentation.packages.spreuh recoveredValue93 = recoveredValue92;
                  try {
                     com.spire.presentation.packages.sprrr recoveredValue94 = ((com.spire.presentation.packages.sprfzj)(this)).spr_u2031_;
                     java.lang.String recoveredValue95 = "EC";
                     java.security.KeyFactory recoveredValue96 = ((com.spire.presentation.packages.sprrr)(recoveredValue94)).spr_u2158_((java.lang.String)(recoveredValue95));
                     java.security.KeyFactory recoveredValue97 = recoveredValue96;
                     java.security.spec.ECParameterSpec recoveredValue98 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue69));
                     java.security.spec.ECParameterSpec recoveredValue99 = recoveredValue98;
                     java.security.spec.ECPoint recoveredValue100 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue93));
                     java.security.spec.ECPoint recoveredValue101 = recoveredValue100;
                     java.security.spec.ECPublicKeySpec recoveredValue103 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue101), (java.security.spec.ECParameterSpec)(recoveredValue99));
                     java.security.PublicKey recoveredValue104 = ((java.security.KeyFactory)(recoveredValue97)).generatePublic((java.security.spec.KeySpec)(recoveredValue103));
                     return (java.security.PublicKey)(recoveredValue104);
                  } catch (java.lang.Exception recoveredValue105) {
                     java.lang.IllegalStateException recoveredValue108 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue105)).getMessage())), (java.lang.Throwable)(recoveredValue105));
                     throw recoveredValue108;
                  }
               }
            } else {
               byte[] recoveredValue109 = ((com.spire.presentation.packages.sprqmh)(recoveredValue82)).spr_u250C__u232D_();
               byte[] recoveredValue110 = recoveredValue109;
               com.spire.presentation.packages.spreuh recoveredValue111 = ((com.spire.presentation.packages.sprgxh)(recoveredValue71)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue110));
               com.spire.presentation.packages.spreuh recoveredValue112 = ((com.spire.presentation.packages.spreuh)(recoveredValue111)).spr_u253D__u203C_();
               com.spire.presentation.packages.spreuh recoveredValue113 = recoveredValue112;
               try {
                  com.spire.presentation.packages.sprrr recoveredValue114 = ((com.spire.presentation.packages.sprfzj)(this)).spr_u2031_;
                  java.lang.String recoveredValue115 = "EC";
                  java.security.KeyFactory recoveredValue116 = ((com.spire.presentation.packages.sprrr)(recoveredValue114)).spr_u2158_((java.lang.String)(recoveredValue115));
                  java.security.KeyFactory recoveredValue117 = recoveredValue116;
                  java.security.spec.ECParameterSpec recoveredValue118 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue69));
                  java.security.spec.ECParameterSpec recoveredValue119 = recoveredValue118;
                  java.security.spec.ECPoint recoveredValue120 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue113));
                  java.security.spec.ECPoint recoveredValue121 = recoveredValue120;
                  java.security.spec.ECPublicKeySpec recoveredValue123 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue121), (java.security.spec.ECParameterSpec)(recoveredValue119));
                  java.security.PublicKey recoveredValue124 = ((java.security.KeyFactory)(recoveredValue117)).generatePublic((java.security.spec.KeySpec)(recoveredValue123));
                  return (java.security.PublicKey)(recoveredValue124);
               } catch (java.lang.Exception recoveredValue125) {
                  java.lang.IllegalStateException recoveredValue128 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue125)).getMessage())), (java.lang.Throwable)(recoveredValue125));
                  throw recoveredValue128;
               }
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprlem recoveredValue129 = com.spire.presentation.packages.spris.spr_u00AE_;
         com.spire.presentation.packages.sprhfm recoveredValue130 = com.spire.presentation.packages.sprlfm.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue129));
         com.spire.presentation.packages.sprhfm recoveredValue131 = recoveredValue130;
         com.spire.presentation.packages.sprgxh recoveredValue132 = ((com.spire.presentation.packages.sprhfm)(recoveredValue130)).spr_u00AC__u203C_();
         com.spire.presentation.packages.sprgxh recoveredValue133 = recoveredValue132;
         com.spire.presentation.packages.sprctg recoveredValue134 = ((com.spire.presentation.packages.sprxwj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprco recoveredValue135 = ((com.spire.presentation.packages.sprctg)(recoveredValue134)).spr_u2506__u232D_();
         boolean recoveredValue136 = ((java.lang.Object)(recoveredValue135) instanceof com.spire.presentation.packages.sprqmh);
         if ((recoveredValue136 ? 1 : 0) == 0) {
            java.lang.IllegalStateException recoveredValue140 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprevy.spr_u2156__u201C_((java.lang.String)(("X\u0018I\u0005S\u0013T\u000fS@I\u000f\u001d\u0010H\u0002Q\t^@K\u0005O\t[\t^\u0001I\tR\u000e\u001d\u000bX\u0019\u001d\u000eR\u0014\u001d\u0013H\u0010M\u000fO\u0014X\u0004"))))));
            throw recoveredValue140;
         } else {
            com.spire.presentation.packages.sprctg recoveredValue141 = ((com.spire.presentation.packages.sprxwj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue142 = ((com.spire.presentation.packages.sprctg)(recoveredValue141)).spr_u2506__u232D_();
            com.spire.presentation.packages.sprqmh recoveredValue143 = (com.spire.presentation.packages.sprqmh)((java.lang.Object)(recoveredValue142));
            com.spire.presentation.packages.sprqmh recoveredValue144 = recoveredValue143;
            boolean recoveredValue145 = ((java.lang.Object)(recoveredValue143) instanceof com.spire.presentation.packages.sprgfh);
            if ((recoveredValue145 ? 1 : 0) == 0) {
               boolean recoveredValue146 = ((java.lang.Object)(recoveredValue144) instanceof com.spire.presentation.packages.sprdlh);
               if ((recoveredValue146 ? 1 : 0) == 0) {
                  java.lang.IllegalStateException recoveredValue150 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfbp.spr_u2156__u201C_((java.lang.String)(("hqvqrhs?vzd?ifmz"))))));
                  throw recoveredValue150;
               } else {
                  byte[] recoveredValue151 = ((com.spire.presentation.packages.sprqmh)(recoveredValue144)).spr_u250C__u232D_();
                  byte[] recoveredValue152 = recoveredValue151;
                  com.spire.presentation.packages.spreuh recoveredValue153 = ((com.spire.presentation.packages.sprgxh)(recoveredValue133)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue152));
                  com.spire.presentation.packages.spreuh recoveredValue154 = ((com.spire.presentation.packages.spreuh)(recoveredValue153)).spr_u253D__u203C_();
                  com.spire.presentation.packages.spreuh recoveredValue155 = recoveredValue154;
                  try {
                     com.spire.presentation.packages.sprrr recoveredValue156 = ((com.spire.presentation.packages.sprfzj)(this)).spr_u2031_;
                     java.lang.String recoveredValue157 = "EC";
                     java.security.KeyFactory recoveredValue158 = ((com.spire.presentation.packages.sprrr)(recoveredValue156)).spr_u2158_((java.lang.String)(recoveredValue157));
                     java.security.KeyFactory recoveredValue159 = recoveredValue158;
                     java.security.spec.ECParameterSpec recoveredValue160 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue131));
                     java.security.spec.ECParameterSpec recoveredValue161 = recoveredValue160;
                     java.security.spec.ECPoint recoveredValue162 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue155));
                     java.security.spec.ECPoint recoveredValue163 = recoveredValue162;
                     java.security.spec.ECPublicKeySpec recoveredValue165 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue163), (java.security.spec.ECParameterSpec)(recoveredValue161));
                     java.security.PublicKey recoveredValue166 = ((java.security.KeyFactory)(recoveredValue159)).generatePublic((java.security.spec.KeySpec)(recoveredValue165));
                     return (java.security.PublicKey)(recoveredValue166);
                  } catch (java.lang.Exception recoveredValue167) {
                     java.lang.IllegalStateException recoveredValue170 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue167)).getMessage())), (java.lang.Throwable)(recoveredValue167));
                     throw recoveredValue170;
                  }
               }
            } else {
               byte[] recoveredValue171 = ((com.spire.presentation.packages.sprqmh)(recoveredValue144)).spr_u250C__u232D_();
               byte[] recoveredValue172 = recoveredValue171;
               com.spire.presentation.packages.spreuh recoveredValue173 = ((com.spire.presentation.packages.sprgxh)(recoveredValue133)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue172));
               com.spire.presentation.packages.spreuh recoveredValue174 = ((com.spire.presentation.packages.spreuh)(recoveredValue173)).spr_u253D__u203C_();
               com.spire.presentation.packages.spreuh recoveredValue175 = recoveredValue174;
               try {
                  com.spire.presentation.packages.sprrr recoveredValue176 = ((com.spire.presentation.packages.sprfzj)(this)).spr_u2031_;
                  java.lang.String recoveredValue177 = "EC";
                  java.security.KeyFactory recoveredValue178 = ((com.spire.presentation.packages.sprrr)(recoveredValue176)).spr_u2158_((java.lang.String)(recoveredValue177));
                  java.security.KeyFactory recoveredValue179 = recoveredValue178;
                  java.security.spec.ECParameterSpec recoveredValue180 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue131));
                  java.security.spec.ECParameterSpec recoveredValue181 = recoveredValue180;
                  java.security.spec.ECPoint recoveredValue182 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue175));
                  java.security.spec.ECPoint recoveredValue183 = recoveredValue182;
                  java.security.spec.ECPublicKeySpec recoveredValue185 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue183), (java.security.spec.ECParameterSpec)(recoveredValue181));
                  java.security.PublicKey recoveredValue186 = ((java.security.KeyFactory)(recoveredValue179)).generatePublic((java.security.spec.KeySpec)(recoveredValue185));
                  return (java.security.PublicKey)(recoveredValue186);
               } catch (java.lang.Exception recoveredValue187) {
                  java.lang.IllegalStateException recoveredValue190 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue187)).getMessage())), (java.lang.Throwable)(recoveredValue187));
                  throw recoveredValue190;
               }
            }
         }
         }
         default: {
         java.lang.IllegalStateException recoveredValue194 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfbp.spr_u2156__u201C_((java.lang.String)(("hqvqrhs?vzd?ifmz"))))));
         throw recoveredValue194;
         }
      }
   }

   public static sprctg spr_u253F__u2440_/* $VF was: spr┿⑀ */(ECPublicKey ecpublickey) {
      sprlem sprlem;
      if ((sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(
            sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(ecpublickey.getEncoded()).spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */()
         ))
         .spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprhr.spr_u2026_)) {
         return new sprctg(
            0,
            sprgfh.spr_u233E__u232D_/* $VF was: spr⌾⌭ */(
               sprfnh.spr_u244A__u232C_/* $VF was: spr⑊⌬ */()
                  .spr_u2534__u232D_/* $VF was: spr┴⌭ */(ecpublickey.getW().getAffineX())
                  .spr_u06E9__u232E_/* $VF was: spr۩⌮ */(ecpublickey.getW().getAffineY())
                  .spr_u2582__u232D_/* $VF was: spr▂⌭ */()
            )
         );
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spris.spr_uFE3B_)) {
         return new sprctg(
            1,
            sprgfh.spr_u233E__u232D_/* $VF was: spr⌾⌭ */(
               sprfnh.spr_u244A__u232C_/* $VF was: spr⑊⌬ */()
                  .spr_u2534__u232D_/* $VF was: spr┴⌭ */(ecpublickey.getW().getAffineX())
                  .spr_u06E9__u232E_/* $VF was: spr۩⌮ */(ecpublickey.getW().getAffineY())
                  .spr_u2582__u232D_/* $VF was: spr▂⌭ */()
            )
         );
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spris.spr_u00AE_)) {
         return new sprctg(
            2,
            sprdlh.spr_u2503__u232D_/* $VF was: spr┃⌭ */(
               spryzg.spr_u244A__u232C_/* $VF was: spr⑊⌬ */()
                  .spr_u2534__u232D_/* $VF was: spr┴⌭ */(ecpublickey.getW().getAffineX())
                  .spr_u06E9__u232E_/* $VF was: spr۩⌮ */(ecpublickey.getW().getAffineY())
                  .spr_u2586__u232D_/* $VF was: spr▆⌭ */()
            )
         );
      } else {
         throw new IllegalArgumentException(
            sprevy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "H\u000eV\u000eR\u0017S@^\u0015O\u0016X@T\u000e\u001d\u0010H\u0002Q\t^@X\u000e^\u0012D\u0010I\tR\u000e\u001d\u000bX\u0019"
            )
         );
      }
   }

   public sprfzj(PublicKey publickey, sprrr sprrr) {
      super(spr_u253F__u2440_/* $VF was: spr┿⑀ */((ECPublicKey)publickey));
      this.spr_u2031_ = sprrr;
   }
}
