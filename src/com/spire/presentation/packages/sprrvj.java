package com.spire.presentation.packages;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;

public class sprrvj extends sprjvj {
   private final sprrr spr_u2031_;

   public static sprywg spr_u258E__u2440_/* $VF was: spr▎⑀ */(PublicKey publickey) {
      if (!(publickey instanceof ECPublicKey)) {
         throw new IllegalArgumentException(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("NEPD\u0003RF\u0010fssEA\\JShUZ\u0010J^PDB^@U"));
      } else {
         ECPublicKey ecpublickey = (ECPublicKey)publickey;
         sprlem sprlem;
         if ((sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(
               sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()).spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */()
            ))
            .spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprhr.spr_u2026_)) {
            return new sprywg(
               sprrah.spr_u2031_,
               new spryjh()
                  .spr_u251B__u232D_/* $VF was: spr┛⌭ */(0)
                  .spr_u2515__u232D_/* $VF was: spr┕⌭ */(sprgfh.spr_uFE3B__u232E_/* $VF was: spr︻⌮ */(ecpublickey.getW().getAffineX(), ecpublickey.getW().getAffineY()))
                  .spr_u21C7__u232D_/* $VF was: spr⇇⌭ */()
            );
         } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(spris.spr_uFE3B_)) {
            return new sprywg(
               sprrah.spr_u2031_,
               new spryjh()
                  .spr_u251B__u232D_/* $VF was: spr┛⌭ */(1)
                  .spr_u2515__u232D_/* $VF was: spr┕⌭ */(sprgfh.spr_uFE3B__u232E_/* $VF was: spr︻⌮ */(ecpublickey.getW().getAffineX(), ecpublickey.getW().getAffineY()))
                  .spr_u21C7__u232D_/* $VF was: spr⇇⌭ */()
            );
         } else {
            throw new IllegalArgumentException(
               sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "Y\u0006G\u0006C\u001fBHO\u001d^\u001eIHE\u0006\f\u0018Y\n@\u0001OHI\u0006O\u001aU\u0018X\u0001C\u0006\f\u0003I\u0011"
               )
            );
         }
      }
   }

   public java.security.PublicKey spr_u2447_() {
      com.spire.presentation.packages.sprywg recoveredValue0 = ((com.spire.presentation.packages.sprjvj)(this)).spr_u2031_;
      com.spire.presentation.packages.sprxmh recoveredValue1 = ((com.spire.presentation.packages.sprywg)(recoveredValue0)).spr_u2157_();
      com.spire.presentation.packages.sprxmh recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprxmh)(recoveredValue1)).spr_u2530__u232C_();
      switch (recoveredValue3) {
         case 0: {
         com.spire.presentation.packages.sprlem recoveredValue4 = com.spire.presentation.packages.sprhr.spr_u2026_;
         com.spire.presentation.packages.sprlem recoveredValue5 = (com.spire.presentation.packages.sprlem)(recoveredValue4);
         looprecoveredValue6: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprlem recoveredValue7 = (com.spire.presentation.packages.sprlem)(recoveredValue5);
               recoveredValue5 = recoveredValue7;
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprhfm recoveredValue8 = com.spire.presentation.packages.sprynm.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue5));
               com.spire.presentation.packages.sprhfm recoveredValue9 = recoveredValue8;
               com.spire.presentation.packages.sprywg recoveredValue10 = ((com.spire.presentation.packages.sprjvj)(this)).spr_u2031_;
               com.spire.presentation.packages.sprxmh recoveredValue11 = ((com.spire.presentation.packages.sprywg)(recoveredValue10)).spr_u2157_();
               com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprxmh)(recoveredValue11)).spr_u2544__u232D_();
               boolean recoveredValue13 = ((java.lang.Object)(recoveredValue12) instanceof com.spire.presentation.packages.sprqmh);
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  java.lang.IllegalStateException recoveredValue17 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("I\u0010X\rB\u001bE\u0007BHX\u0007\f\u0018Y\n@\u0001OHZ\r^\u0001J\u0001O\tX\u0001C\u0006\f\u0003I\u0011\f\u0006C\u001c\f\u001bY\u0018\\\u0007^\u001cI\f"))))));
                  throw recoveredValue17;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue18 = ((com.spire.presentation.packages.sprxmh)(recoveredValue2)).spr_u2544__u232D_();
                  com.spire.presentation.packages.sprqmh recoveredValue19 = (com.spire.presentation.packages.sprqmh)((java.lang.Object)(recoveredValue18));
                  com.spire.presentation.packages.sprqmh recoveredValue20 = recoveredValue19;
                  com.spire.presentation.packages.sprgxh recoveredValue21 = ((com.spire.presentation.packages.sprhfm)(recoveredValue9)).spr_u00AC__u203C_();
                  com.spire.presentation.packages.sprgxh recoveredValue22 = recoveredValue21;
                  boolean recoveredValue23 = ((java.lang.Object)(recoveredValue20) instanceof com.spire.presentation.packages.sprgfh);
                  if ((recoveredValue23 ? 1 : 0) == 0) {
                     boolean recoveredValue24 = ((java.lang.Object)(recoveredValue20) instanceof com.spire.presentation.packages.sprdlh);
                     if ((recoveredValue24 ? 1 : 0) == 0) {
                        java.lang.IllegalStateException recoveredValue28 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("V^H^LGM\u0010HUZ\u0010WISU"))))));
                        throw recoveredValue28;
                     } else {
                        byte[] recoveredValue29 = ((com.spire.presentation.packages.sprqmh)(recoveredValue20)).spr_u250C__u232D_();
                        byte[] recoveredValue30 = recoveredValue29;
                        com.spire.presentation.packages.spreuh recoveredValue31 = ((com.spire.presentation.packages.sprgxh)(recoveredValue22)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue30));
                        com.spire.presentation.packages.spreuh recoveredValue32 = ((com.spire.presentation.packages.spreuh)(recoveredValue31)).spr_u253D__u203C_();
                        com.spire.presentation.packages.spreuh recoveredValue33 = recoveredValue32;
                        try {
                           com.spire.presentation.packages.sprrr recoveredValue34 = ((com.spire.presentation.packages.sprrvj)(this)).spr_u2031_;
                           java.lang.String recoveredValue35 = "EC";
                           java.security.KeyFactory recoveredValue36 = ((com.spire.presentation.packages.sprrr)(recoveredValue34)).spr_u2158_((java.lang.String)(recoveredValue35));
                           java.security.KeyFactory recoveredValue37 = recoveredValue36;
                           java.security.spec.ECParameterSpec recoveredValue38 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue9));
                           java.security.spec.ECParameterSpec recoveredValue39 = recoveredValue38;
                           java.security.spec.ECPoint recoveredValue40 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue33));
                           java.security.spec.ECPoint recoveredValue41 = recoveredValue40;
                           java.security.spec.ECPublicKeySpec recoveredValue43 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue41), (java.security.spec.ECParameterSpec)(recoveredValue39));
                           java.security.PublicKey recoveredValue44 = ((java.security.KeyFactory)(recoveredValue37)).generatePublic((java.security.spec.KeySpec)(recoveredValue43));
                           return (java.security.PublicKey)(recoveredValue44);
                        } catch (java.lang.Exception recoveredValue45) {
                           java.lang.IllegalStateException recoveredValue48 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue45)).getMessage())), (java.lang.Throwable)(recoveredValue45));
                           throw recoveredValue48;
                        }
                     }
                  } else {
                     byte[] recoveredValue49 = ((com.spire.presentation.packages.sprqmh)(recoveredValue20)).spr_u250C__u232D_();
                     byte[] recoveredValue50 = recoveredValue49;
                     com.spire.presentation.packages.spreuh recoveredValue51 = ((com.spire.presentation.packages.sprgxh)(recoveredValue22)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue50));
                     com.spire.presentation.packages.spreuh recoveredValue52 = ((com.spire.presentation.packages.spreuh)(recoveredValue51)).spr_u253D__u203C_();
                     com.spire.presentation.packages.spreuh recoveredValue53 = recoveredValue52;
                     try {
                        com.spire.presentation.packages.sprrr recoveredValue54 = ((com.spire.presentation.packages.sprrvj)(this)).spr_u2031_;
                        java.lang.String recoveredValue55 = "EC";
                        java.security.KeyFactory recoveredValue56 = ((com.spire.presentation.packages.sprrr)(recoveredValue54)).spr_u2158_((java.lang.String)(recoveredValue55));
                        java.security.KeyFactory recoveredValue57 = recoveredValue56;
                        java.security.spec.ECParameterSpec recoveredValue58 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue9));
                        java.security.spec.ECParameterSpec recoveredValue59 = recoveredValue58;
                        java.security.spec.ECPoint recoveredValue60 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue53));
                        java.security.spec.ECPoint recoveredValue61 = recoveredValue60;
                        java.security.spec.ECPublicKeySpec recoveredValue63 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue61), (java.security.spec.ECParameterSpec)(recoveredValue59));
                        java.security.PublicKey recoveredValue64 = ((java.security.KeyFactory)(recoveredValue57)).generatePublic((java.security.spec.KeySpec)(recoveredValue63));
                        return (java.security.PublicKey)(recoveredValue64);
                     } catch (java.lang.Exception recoveredValue65) {
                        java.lang.IllegalStateException recoveredValue68 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue65)).getMessage())), (java.lang.Throwable)(recoveredValue65));
                        throw recoveredValue68;
                     }
                  }
               }
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprlem recoveredValue69 = com.spire.presentation.packages.spris.spr_uFE3B_;
         com.spire.presentation.packages.sprhfm recoveredValue70 = com.spire.presentation.packages.sprlfm.spr_u2510__u2449_((com.spire.presentation.packages.sprlem)(recoveredValue69));
         com.spire.presentation.packages.sprhfm recoveredValue71 = recoveredValue70;
         com.spire.presentation.packages.sprywg recoveredValue72 = ((com.spire.presentation.packages.sprjvj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprxmh recoveredValue73 = ((com.spire.presentation.packages.sprywg)(recoveredValue72)).spr_u2157_();
         com.spire.presentation.packages.sprco recoveredValue74 = ((com.spire.presentation.packages.sprxmh)(recoveredValue73)).spr_u2544__u232D_();
         boolean recoveredValue75 = ((java.lang.Object)(recoveredValue74) instanceof com.spire.presentation.packages.sprqmh);
         if ((recoveredValue75 ? 1 : 0) == 0) {
            java.lang.IllegalStateException recoveredValue79 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("I\u0010X\rB\u001bE\u0007BHX\u0007\f\u0018Y\n@\u0001OHZ\r^\u0001J\u0001O\tX\u0001C\u0006\f\u0003I\u0011\f\u0006C\u001c\f\u001bY\u0018\\\u0007^\u001cI\f"))))));
            throw recoveredValue79;
         } else {
            com.spire.presentation.packages.sprco recoveredValue80 = ((com.spire.presentation.packages.sprxmh)(recoveredValue2)).spr_u2544__u232D_();
            com.spire.presentation.packages.sprqmh recoveredValue81 = (com.spire.presentation.packages.sprqmh)((java.lang.Object)(recoveredValue80));
            com.spire.presentation.packages.sprqmh recoveredValue82 = recoveredValue81;
            com.spire.presentation.packages.sprgxh recoveredValue83 = ((com.spire.presentation.packages.sprhfm)(recoveredValue71)).spr_u00AC__u203C_();
            com.spire.presentation.packages.sprgxh recoveredValue84 = recoveredValue83;
            boolean recoveredValue85 = ((java.lang.Object)(recoveredValue82) instanceof com.spire.presentation.packages.sprgfh);
            if ((recoveredValue85 ? 1 : 0) == 0) {
               boolean recoveredValue86 = ((java.lang.Object)(recoveredValue82) instanceof com.spire.presentation.packages.sprdlh);
               if ((recoveredValue86 ? 1 : 0) == 0) {
                  java.lang.IllegalStateException recoveredValue90 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("V^H^LGM\u0010HUZ\u0010WISU"))))));
                  throw recoveredValue90;
               } else {
                  byte[] recoveredValue91 = ((com.spire.presentation.packages.sprqmh)(recoveredValue82)).spr_u250C__u232D_();
                  byte[] recoveredValue92 = recoveredValue91;
                  com.spire.presentation.packages.spreuh recoveredValue93 = ((com.spire.presentation.packages.sprgxh)(recoveredValue84)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue92));
                  com.spire.presentation.packages.spreuh recoveredValue94 = ((com.spire.presentation.packages.spreuh)(recoveredValue93)).spr_u253D__u203C_();
                  com.spire.presentation.packages.spreuh recoveredValue95 = recoveredValue94;
                  try {
                     com.spire.presentation.packages.sprrr recoveredValue96 = ((com.spire.presentation.packages.sprrvj)(this)).spr_u2031_;
                     java.lang.String recoveredValue97 = "EC";
                     java.security.KeyFactory recoveredValue98 = ((com.spire.presentation.packages.sprrr)(recoveredValue96)).spr_u2158_((java.lang.String)(recoveredValue97));
                     java.security.KeyFactory recoveredValue99 = recoveredValue98;
                     java.security.spec.ECParameterSpec recoveredValue100 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue71));
                     java.security.spec.ECParameterSpec recoveredValue101 = recoveredValue100;
                     java.security.spec.ECPoint recoveredValue102 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue95));
                     java.security.spec.ECPoint recoveredValue103 = recoveredValue102;
                     java.security.spec.ECPublicKeySpec recoveredValue105 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue103), (java.security.spec.ECParameterSpec)(recoveredValue101));
                     java.security.PublicKey recoveredValue106 = ((java.security.KeyFactory)(recoveredValue99)).generatePublic((java.security.spec.KeySpec)(recoveredValue105));
                     return (java.security.PublicKey)(recoveredValue106);
                  } catch (java.lang.Exception recoveredValue107) {
                     java.lang.IllegalStateException recoveredValue110 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue107)).getMessage())), (java.lang.Throwable)(recoveredValue107));
                     throw recoveredValue110;
                  }
               }
            } else {
               byte[] recoveredValue111 = ((com.spire.presentation.packages.sprqmh)(recoveredValue82)).spr_u250C__u232D_();
               byte[] recoveredValue112 = recoveredValue111;
               com.spire.presentation.packages.spreuh recoveredValue113 = ((com.spire.presentation.packages.sprgxh)(recoveredValue84)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue112));
               com.spire.presentation.packages.spreuh recoveredValue114 = ((com.spire.presentation.packages.spreuh)(recoveredValue113)).spr_u253D__u203C_();
               com.spire.presentation.packages.spreuh recoveredValue115 = recoveredValue114;
               try {
                  com.spire.presentation.packages.sprrr recoveredValue116 = ((com.spire.presentation.packages.sprrvj)(this)).spr_u2031_;
                  java.lang.String recoveredValue117 = "EC";
                  java.security.KeyFactory recoveredValue118 = ((com.spire.presentation.packages.sprrr)(recoveredValue116)).spr_u2158_((java.lang.String)(recoveredValue117));
                  java.security.KeyFactory recoveredValue119 = recoveredValue118;
                  java.security.spec.ECParameterSpec recoveredValue120 = com.spire.presentation.packages.sprtwj.spr_u257D__u233E_((com.spire.presentation.packages.sprhfm)(recoveredValue71));
                  java.security.spec.ECParameterSpec recoveredValue121 = recoveredValue120;
                  java.security.spec.ECPoint recoveredValue122 = com.spire.presentation.packages.sprtwj.spr_u252E__u233E_((com.spire.presentation.packages.spreuh)(recoveredValue115));
                  java.security.spec.ECPoint recoveredValue123 = recoveredValue122;
                  java.security.spec.ECPublicKeySpec recoveredValue125 = new java.security.spec.ECPublicKeySpec((java.security.spec.ECPoint)(recoveredValue123), (java.security.spec.ECParameterSpec)(recoveredValue121));
                  java.security.PublicKey recoveredValue126 = ((java.security.KeyFactory)(recoveredValue119)).generatePublic((java.security.spec.KeySpec)(recoveredValue125));
                  return (java.security.PublicKey)(recoveredValue126);
               } catch (java.lang.Exception recoveredValue127) {
                  java.lang.IllegalStateException recoveredValue130 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.Exception)(recoveredValue127)).getMessage())), (java.lang.Throwable)(recoveredValue127));
                  throw recoveredValue130;
               }
            }
         }
         }
         default: {
         java.lang.IllegalStateException recoveredValue134 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprxyy.spr_u2156__u201C_((java.lang.String)(("V^H^LGM\u0010HUZ\u0010WISU"))))));
         throw recoveredValue134;
         }
      }
   }

   public sprrvj(sprywg sprywg, sprrr sprrr) {
      super(sprywg);
      this.spr_u2031_ = sprrr;
   }

   public sprrvj(PublicKey publickey, sprrr sprrr) {
      super(spr_u258E__u2440_/* $VF was: spr▎⑀ */(publickey));
      this.spr_u2031_ = sprrr;
   }
}
