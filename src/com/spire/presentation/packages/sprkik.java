package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprkik extends spryye {
   private BigInteger spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   private BigInteger spr_u203C_;
   private static final BigInteger spr_u201D_ = new BigInteger(
      sprqxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "S~Xw\u000ew\n\u007f\r,\r|\n{\u000ew_.\\xZ+_\u007f\r+X\u007f^+\\)_.\nzR|[y\u000fxYzZ+\u000ez_+Rw\n)S)\u000ev^xYv\n~\rxX+SvX)\n{Y{\b+Y*\u000f,SyXy\ny\b|Yw^*[}Y-[*Xw]y\nz]z\n*S~[w\u000e*\u000fw^vZ,\u000f{\r*S+Y,\u000ew]~]z\nv\\w\u000fxZv\u000e-\ry_x\r|]}\u000f|X)\b.Yv\b+ZxR)\t{Y{[~\b-\n)X+\r\u007f\byZ{[z])R,S)X,\r+^~\u000e{\\{\n)\ty\t,]v\\{\rxS+\tw\n-\nw\u000ev\u000ezZx\r+\u000e+]zSzR~\n-\\z[}\t+_~S{R{]}\r"
      ),
      16
   );
   private static final sprjff spr_u2031_ = new sprjff();

   public sprkik(boolean i, BigInteger biginteger, BigInteger biginteger1) {
      this((boolean)i, biginteger, biginteger1, false);
   }

   public BigInteger spr_u2555__uFE3B_/* $VF was: spr╕︻ */() {
      return this.spr_u2020_;
   }

   public BigInteger spr_u2542__uFE3B_/* $VF was: spr╂︻ */() {
      return this.spr_u203C_;
   }

   public sprkik(boolean i, BigInteger biginteger, BigInteger biginteger1, boolean j) {
      super((boolean)i);
      if (!i && (biginteger1.intValue() & 1) == 0) {
         throw new IllegalArgumentException(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D.W]f\bt\u0011\u007f\u001eS\u0005f\u0012x\u0018x\t6\u0014e]s\u000bs\u0013"));
      }

      this.spr_u203C_ = spr_u2031_.spr_u251A__u222C_/* $VF was: spr┚∬ */(biginteger) ? biginteger : this.spr_u2586__u2444_/* $VF was: spr▆⑄ */(biginteger, (boolean)j);
      this.spr_u2020_ = biginteger1;
   }

   private java.math.BigInteger spr_u2586__u2444_(java.math.BigInteger arg0, boolean arg1) {
      if (!((arg1 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprjff recoveredValue0 = com.spire.presentation.packages.sprkik.spr_u2031_;
         ((com.spire.presentation.packages.sprjff)(recoveredValue0)).spr_u322B__u20E1__u203B_((java.math.BigInteger)(arg0));
         return (java.math.BigInteger)(arg0);
      }
      int recoveredValue1 = ((java.math.BigInteger)(arg0)).intValue();
      int recoveredValue2 = (recoveredValue1 & 1);
      if (!(recoveredValue2 != 0)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryffa.spr_u2156__u201C_((java.lang.String)(("/E<6\u0010y\u0019c\u0011c\u000e6\u0014e]s\u000bs\u0013"))))));
         throw recoveredValue6;
      }
      java.lang.String recoveredValue7 = "\b \u0006a\u0018?\u0002=\u000ea\u001b<\u0006 \u000f*\u0007a\u0018*\b:\u0019&\u001f6E=\u0018.E.\u0007#\u000484:\u0005<\n)\u000e\u0010\u0006 \u000f";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprqxe.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      boolean recoveredValue9 = com.spire.presentation.packages.sprjcf.spr_u2042__u222D_((java.lang.String)(recoveredValue8));
      if (!((recoveredValue9 ? 1 : 0) == 0)) {
         return (java.math.BigInteger)(arg0);
      }
      java.lang.String recoveredValue10 = "\u001ey\u00108\u000ef\u0014d\u00188\re\u0010y\u0019s\u00118\u000es\u001ec\u000f\u007f\toSd\u000ewS{\u001cn\"e\u0014l\u0018";
      java.lang.String recoveredValue11 = com.spire.presentation.packages.spryffa.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
      int recoveredValue12 = com.spire.presentation.packages.sprjcf.spr_u322B__u20E1__u222C_((java.lang.String)(recoveredValue11), (int)(15360));
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = ((java.math.BigInteger)(arg0)).bitLength();
      int recoveredValue15 = recoveredValue14;
      if (!(recoveredValue13 >= recoveredValue15)) {
         java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqxe.spr_u2156__u201C_((java.lang.String)(("\"\u0004+\u001e#\u001e<K9\n#\u001e*K \u001e;K \ro\u0019.\u0005(\u000e"))))));
         throw recoveredValue19;
      }
      java.math.BigInteger recoveredValue20 = com.spire.presentation.packages.sprkik.spr_u201D_;
      java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(arg0)).gcd((java.math.BigInteger)(recoveredValue20));
      java.math.BigInteger recoveredValue22 = com.spire.presentation.packages.sprkik.spr_u2026_;
      boolean recoveredValue23 = ((java.math.BigInteger)(recoveredValue21)).equals((java.lang.Object)(recoveredValue22));
      if (!((recoveredValue23 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryffa.spr_u2156__u201C_((java.lang.String)(("D.W]{\u0012r\bz\be]~\u001ce]w]e\u0010w\u0011z]f\u000f\u007f\u0010s]p\u001cu\ty\u000f"))))));
         throw recoveredValue27;
      }
      int recoveredValue28 = ((java.math.BigInteger)(arg0)).bitLength();
      int recoveredValue29 = (recoveredValue28 / 2);
      int recoveredValue30 = recoveredValue29;
      java.lang.String recoveredValue31 = "\b \u0006a\u0018?\u0002=\u000ea\u001b<\u0006 \u000f*\u0007a\u0018*\b:\u0019&\u001f6E=\u0018.E\"\n74\"\u0019\u0010\u001f*\u0018;\u0018";
      java.lang.String recoveredValue32 = com.spire.presentation.packages.sprqxe.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
      int recoveredValue33 = com.spire.presentation.packages.sprkik.spr_u222C__u2446_((int)(recoveredValue30));
      int recoveredValue34 = com.spire.presentation.packages.sprjcf.spr_u322B__u20E1__u222C_((java.lang.String)(recoveredValue32), (int)(recoveredValue33));
      int recoveredValue35 = recoveredValue34;
      if (recoveredValue34 <= 0) {
         com.spire.presentation.packages.sprjff recoveredValue36 = com.spire.presentation.packages.sprkik.spr_u2031_;
         ((com.spire.presentation.packages.sprjff)(recoveredValue36)).spr_u322B__u20E1__u203B_((java.math.BigInteger)(arg0));
         return (java.math.BigInteger)(arg0);
      } else {
         java.security.SecureRandom recoveredValue37 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
         com.spire.presentation.packages.sprtth recoveredValue38 = com.spire.presentation.packages.sprwoh.spr_u21A1__u233C_((java.math.BigInteger)(arg0), (java.security.SecureRandom)(recoveredValue37), (int)(recoveredValue35));
         boolean recoveredValue39 = ((com.spire.presentation.packages.sprtth)(recoveredValue38)).spr_u2589__u233B_();
         if (!((recoveredValue39 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue43 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryffa.spr_u2156__u201C_((java.lang.String)(("D.W]{\u0012r\bz\be]\u007f\u000e6\u0013y\t6\u001ey\u0010f\u0012e\u0014b\u0018"))))));
            throw recoveredValue43;
         }
         com.spire.presentation.packages.sprjff recoveredValue44 = com.spire.presentation.packages.sprkik.spr_u2031_;
         ((com.spire.presentation.packages.sprjff)(recoveredValue44)).spr_u322B__u20E1__u203B_((java.math.BigInteger)(arg0));
         return (java.math.BigInteger)(arg0);
      }
   }

   private static int spr_u222C__u2446_(int arg0) {
      if (arg0 < 1536) {
         if (arg0 < 1024) {
            if (arg0 < 512) {
               int recoveredValue0 = 50;
               return (int)(recoveredValue0);
            } else {
               int recoveredValue1 = 7;
               return (int)(recoveredValue1);
            }
         } else {
            int recoveredValue2 = 4;
            return (int)(recoveredValue2);
         }
      } else {
         int recoveredValue3 = 3;
         return (int)(recoveredValue3);
      }
   }
}
