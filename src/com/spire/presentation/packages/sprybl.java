package com.spire.presentation.packages;


import com.spire.presentation.packages.sprap;
import com.spire.presentation.packages.sprcll;
import com.spire.presentation.packages.sprfhi;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprizk;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprjdl;
import com.spire.presentation.packages.sprjej;
import com.spire.presentation.packages.sprlel;
import com.spire.presentation.packages.sprmqk;
import com.spire.presentation.packages.sprpx;
import com.spire.presentation.packages.sprqll;
import com.spire.presentation.packages.sprrll;
import com.spire.presentation.packages.sprsuk;
import com.spire.presentation.packages.sprtbl;
import com.spire.presentation.packages.sprwsk;
import com.spire.presentation.packages.sprxq;
import java.security.AccessController;
import java.math.BigInteger;
import java.security.Permission;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

public final class sprybl {
   private static final sprpx spr_u2022_ = new sprjdl(null);
   private static final Permission spr_u00AE_ = new sprcll("constraints");
   private static final Map<String, Object[]> spr_u00A9_ = Collections.synchronizedMap(new HashMap<>());
   private static final Permission spr_u2019_ = new sprcll("threadLocalConfig");
   private static final sprap spr_u00B6_ = new sprqll();
   private static final AtomicReference<sprap> spr_u201C_ = new AtomicReference<>();
   private static final boolean spr_u2018_ = spr_u201C_.get() != spr_u00B6_;
   private static final Logger spr_u2020_ = Logger.getLogger(sprybl.class.getName());
   private static final Permission spr_u2026_ = new sprcll("defaultRandomConfig");
   private static final ThreadLocal<Map<String, Object[]>> spr_u203C_ = new ThreadLocal<>();
   private static final Permission spr_u201D_ = new sprcll("globalConfig");
   private static final AtomicReference<sprpx> spr_u2031_ = new AtomicReference<>();

   public static <T> void spr_u3004__u244A_/* $VF was: spr〄⑊ */(sprrll sprrll, T... aobject) {
      spr_u2534__u246B_/* $VF was: spr┴⑫ */(spr_u2019_);
      if (!sprrll.spr_uFE3C__u246B_/* $VF was: spr︼⑫ */(sprrll).isAssignableFrom(aobject[0].getClass())) {
         throw new IllegalArgumentException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014P2\u0011&C9A3C\"HvG7]#TvA7B%T2"));
      }

      spr_u2155__u246B_/* $VF was: spr⅕⑫ */(sprrll, (T[])((Object[])aobject.clone()));
   }

   public static SecureRandom spr_u2554__u244A_/* $VF was: spr╔⑊ */(SecureRandom securerandom) {
      return null == securerandom ? spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */() : securerandom;
   }

   public static <T> T spr_u2540__u244A_/* $VF was: spr╀⑊ */(sprrll sprrll, int i) {
      Object[] aobject;
      if ((aobject = spr_u25A8__u246B_/* $VF was: spr▨⑫ */(sprrll)) == null) {
         return null;
      }

      int j;
      if (sprrll.spr_uFE3C__u246B_/* $VF was: spr︼⑫ */(sprrll).isAssignableFrom(sprwsk.class)) {
         for (int l = j = 0; l != aobject.length; l = ++j) {
            sprwsk sprwsk;
            if ((sprwsk = (sprwsk)aobject[j]).spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() == i) {
               return (T)sprwsk;
            }
         }
      } else if (sprrll.spr_uFE3C__u246B_/* $VF was: spr︼⑫ */(sprrll).isAssignableFrom(sprmqk.class)) {
         for (int k = j = 0; k != aobject.length; k = ++j) {
            sprmqk sprmqk;
            if ((sprmqk = (sprmqk)aobject[j]).spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() == i) {
               return (T)sprmqk;
            }
         }
      }

      return null;
   }

   public static <T> T[] spr_u2528__u246B_/* $VF was: spr┨⑫ */(sprrll sprrll) {
      spr_u2534__u246B_/* $VF was: spr┴⑫ */(spr_u201D_);
      spr_u2505__u246B_/* $VF was: spr┅⑫ */(sprrll);
      return (T[])spr_u00A9_.remove(sprrll.spr_u257E__u244A_/* $VF was: spr╾⑊ */(sprrll));
   }

   public static <T> T[] spr_u3027__u244A_/* $VF was: spr〧⑊ */(sprrll sprrll) {
      Object[] aobject;
      return (T[])((aobject = spr_u25A8__u246B_/* $VF was: spr▨⑫ */(sprrll)) == null ? null : (Object[])aobject.clone());
   }

   static {
      sprmqk sprmqk = new sprmqk(
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "W5P`\tdR3\t3\u0000dR7S7\u0003`T0R5Wa\u0000g\u00013\u0004d\u00072Sf\u0006nSf\u00043U3R4R2\u00003SbPd\u0001nWeP3\u0000`\u0000aP3\u0001gWe\u00044\bgPb\u00063\u00072W`\u0002b\u0000eRcTg\u00033Uf\to\b4R2\u0000e\u00037R2\u0004fUo\bg\u0004gS2Rb\u00023Ta\u0002a\u0004o\u00033\u0000a"
            ),
            16
         ),
         new BigInteger(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("f-m~;\u007f<xl-fx=zg~=ym-o~:-=->*m-;\"l/i~l#<."), 16),
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007a\tb\u0006gSd\u00067\b5Wb\u00053To\u00007\u0005oRc\u0000b\u00062SgPoP7Wd\u0005bWf\u00047\u0005e\u00052\u0007b\t`\be\u00002\u00032\u0000b\u0003a\u00004\b3\u0002c\u0001e\u00014\u0006gW2\u0006eU7\u0000a\bf\u0007oSe\u00033\u0003o\u0002c\u0007e\u00013\u00005\u0003f\u0007d\u0002c\u00052\u00012Pd\u00017\u00075\u0005g\u00073\u0004fS3\u0006o\u00055Pb"
            ),
            16
         ),
         new sprizk(sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("=#i\"<#myl.;,o~nyn}9\"nym#:(hzi):x;xl/k+fy")), 123)
      );
      sprmqk sprmqkx = new sprmqk(
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "ToT`\u0005d\u0004o\b2\u0002c\u00040\u0002aRo\u00060W2\u0002c\u0007a\u0000d\u00014\t3\u0003cRoR2\u0005eTo\u0003aSePo\u0007a\u00010S3RcUn\bf\u0000b\u0000o\u0003dUdReSeP2\u0003b\tf\u0001o\u0002a\bo\t`\b2\u00003\tb\u00077P4\u0005oW7SfP2\u0003`UdR3\u00077\u0003d\u0003g\b2\u0005a\u00014R3\u00062\u0006a\u00062\u00057\u0003gW4ToRd\u0006fSc\u00060\u0007f\u0006f\u0001dWeR3Wn\u0002o\u0002`\bbR0\u0005cT3\u0002`\tnRg\u00007\t5\u0004`P4\u0000d\u00067\u00022P0"
            ),
            16
         ),
         new BigInteger(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("fx;y;#kxf}nz<)9(g\u007fo}g+9/mz=\"j):,l(gy9.n*"), 16),
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0002f\u0005a\u00017UcPf\u0001cW4\u0000bR3\u00032\b2R2\taTe\t4RaUgSgRcW7R4P3R4To\u00040\u0000o\u00017PaPe\u00002\u0003eRbU4S5S3\u0001`\u0000a\u0005c\u0005b\u0005f\u00007\u00044\u00035\u0001d\u0001o\u0007cUnRdS2\u0003g\u0006gUe\u0007`\tb\u0005c\u0006a\u00000\u0006bS7\u0001n\u00052\u0003f\u0003oUn\u00025\u00005\u0000c\tc\u0005aWePoWgPd\u0006g\u00044Td\u00022\u0004gP3\u00052\u00023\u00047\u00000\u00077\u0006f\u0007bWe\u0000`\be\u00027\u0002b\u00072\u00020\u0004d\bd\u0004d"
            ),
            16
         ),
         new sprizk(sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("h,;+9#</;z;*j~=#</9)9#;-h)ix:};\"i\u007fjy=(f\"")), 263)
      );
      sprmqk sprmqkxx = new sprmqk(
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "W2\u00060\u0004e\tg\u00002\u0006c\u0000d\u0003o\u0004dU0\u00057\b5\u00033T5TbTaW`\u0000gSa\u0004d\u00025T0\u0005b\u0001fRe\u00003\u00020\tfS`\u0004g\u0003`\u0007o\u0005c\u00042\u0005f\u0003d\u0004gW4\u0004o\u00022\t2\u0004nW7S0RcWcS7\u0002fW`R4\b4\u0004c\u00075Ua\tg\u00024\tf\u00002\u0002b\u00070Wd\u0007`\u0007fSa\u00074\bo\u0004fPcPb\b0\b0Tn\u0001b\u00064\u0000f\u0003dRd\u00050S4PoUaW3SaR`\u00004Wn\u00024\u0004aTaR`PnP`\u0000c\u00010\u0001bW4\teW`UeRc\u00003Re\u0001d\u0002c\u0004b\u0000e\u00047\u0000`\bg\u0002dW`\u0006cWeP3\u00034\u0007gUa\u00037T0Wd\u0003d\u0001e\u0000o\b2Ug\u0005n\u0001gRa"
            ),
            16
         ),
         new BigInteger(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("f,i+j+g}n.m(oy<x=)f)=\"g)>):yg/oy9+j#nx9."), 16),
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "WaTgPf\tcU`\b4\u00022U3R4S5P4\u00045\u0002`Sn\u0004aSo\u0006o\bbP0S4W7\u00027T7\tdWo\u0004a\u00055\u00014\u00022\u0001a\td\u0007a\u0004g\u0004o\u0004a\t3S7Ub\u0004o\u00050T`\u0006g\u0001a\u0000f\tg\tfSb\u0005o\u0000`\u0006g\u0003eTn\u00055\u0003n\u0000`\u0000eSaR0\u0001o\u0002d\t5RnP`Tg\u00025\u0000`\u00067\t4\u0004b\u00065\t2\u0003nTfPeP3\u00003\u00034SeP`\u0006c\bg\u00073Pe\u00060\u00014W7\u0003g\u0002c\u0007dWgW4\u0007d\u00067\u0001g\u0003b\u00024R5PbWgS3Pn\u0004g\bf\toPn\teU0Tg\u00047Tc\b0\u0001`\bd\t4\u0007`\u00043\tf\u00064\u0004c\u0003c\u0007b\u0001g\u00055\u00024W3R0\u0005o\u00037"
            ),
            16
         ),
         new sprizk(sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u007fj*j.g\"k)m\";.:-g\":~o*:-o*gzm(h~mx>~i/<\u007f")), 92)
      );
      sprmqk sprmqkxxx = new sprmqk(
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\bc\u0005a\u00045WcUo\u00023\u0004o\u00075\u00020R2\u00002\bf\u00037U2\u0001dWb\u0003aWcWeRa\u0003g\u0001e\u0000eS4\u0005cW4\u00052\u00044SdTcW3\u00005S2\u0007a\t5UbS4U2\tbRo\te\u00074TgWe\u00005\u0001a\u0006a\u0006d\u00047T4\u00075\u00030Re\t4\tcWb\tf\u0006`W7\u0006`S5Un\u0000b\u00075Rn\b7\u00070SdWa\u0001`U2\u0006g\bn\bnRd\u0001n\u00022RnUn\b`Wn\u0005f\u0007dTdRoRo\u00052\u0000e\u00064\u0001c\u00057\t2\tf\b`P2SnUc\u0000o\u0004d\u0002o\t3T5Pn\u0004dPfP0\u0000dU0\teTb\u0006cP7\u0007cUbT5\u00015\u0002nPo\u0004`\u00012\u0004`\u0007g\u0000n\u00070Wo\t4\b0RoT4\u0007fT3TnSf\u0002f\u0002a\u00074\u0003e\u00074Ra\u00024TeP5U4Ua\u00050U`\u00005\u00002\u0003b\u0006cW7\u0002f\u0006aSnWf\tf\u0005`\u0006n\tgW0\u00063\u00005Pc\u00070T3\u0001`\u00072\u0006o\u0004f\u00077U3\u0004gT2S4\u0004b\u0005ePc\u0007e\bd\u00062S5\u00054Pc\u0003f\u0001n\u0007a\u0005`\u0000a\u00045\tn\tc\bd\u00043S5\u0007bR`\u0000b\u0006o\u0001`\u0006a\u0002b\b`\bo\u00015Sa\u0000bT5\u0007`\u0006e\u0001bTd\u0007gW7T3\u0002eSeR4U0\u0001f\t3\u00015\u00020Po\u0001`\u0004fUo\u00062\u0002o\u0001oRo\u0003a\u00044WbP5\t`W0R4\u00022\u0001eT`U0RnP2Pc\be\u0005d\u0005dU2\u00072\u00024R5PdPb\u0001`R4\u00014"
            ),
            16
         ),
         new BigInteger(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("9#n#l-i#=zj}<.=yo-=.f#n~i\u007fgyh\"j\u007fl+=#f,g\u007fk(<zo~<.h):(h~o\"f(fzf,h("), 16),
         new BigInteger(
            sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0005dU3S4\b2PcSeUn\t5Ro\u0004`Tf\ta\taT5\u00020\u00027\u0001oS4PcWb\t4\tn\b7\u0006bP7Wc\u0002g\u0006bP7\u00010S3\u00063\u00025\u00044\t0R2\u00067\u0004eS3Wc\u0007eSfTo\tc\u0007f\u0002d\to\u0007fPo\u0004g\u00060\u0005f\u0000bUe\u0002d\u00040Ra\b`\u00034WgTf\u0005o\u0002a\u00012\u0006`Ug\u0002g\u00057\u0006`\u0000e\u00063\u0006o\u00030\u00020\u00012Sn\u0004oUf\bcTbPcSo\u0002d\u0001d\u00050\u0001a\b3R0\u00033Wf\b5\u0006o\u0006b\u0004dSf\u0006a\u00013\u0000e\u0004f\u0006n\u00033Uc\u00062U0\u0006o\u0005o\u0006oU5T0\u0003eR4\b`Wg\te\u0001`\u0000o\u0007cRbT4Ro\u00025\b5\u0006gRc\u00074\bd\u0004o\u0004cPa\u00040\bbR5R0\u0000b\u0005oP5\u0005eUc\t`UfS3T3\u0005e\u0003c\u00004\u00014\u0003d\ta\u0002b\b2\u0007nU3\u00012\u0000b\u0005b\u0001eWg\u00023\tf\u00030\u0005g\u0005`Un\tdTf\u0004aP0\u0000oS`W`\u0003a\u00045\u0007`\u0006`RnW7\u00013\u00025Pd\u0006g\u00027\u0002d\u0004aW2\u00004\u0003aUf\u0007e\b0\u0007o\u00043\u0002b\u00062\t2\u00005WoP5\tg\b7\u0003`R7\b4\u0001bR4\u00013SoSaSf\u0002c\bn\t2\u0000cS4P5\u0007c\u0003g\u00037\u0004c\u0003e\b5W5\u00063\u0004nW7Te\t2\u0006d\u0004fP4\bo\bgW0S5\ba\u0000e\u0005f\u0003cW3\t5Tf\u00055\u0005e\boP2\b`\u0004`\b4To\u00007\u0004b\u00070\u0005o\u0006n\u0007o\u00025\u00067"
            ),
            16
         ),
         new sprizk(
            sprfqe.spr_uFE3B__u222D_/* $VF was: spr︻∭ */(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("=+=/k*h-o*=.fx=xf\u007fgz<#9\"l.<z;z:xk}j}=ym}m(h#j-o\">~k-i,k#;\"=.>.l-")), 497
         )
      );
      sprrll sprrll = com.spire.presentation.packages.sprrll.spr_u2020_;
      sprmqk[] asprmqk = new sprmqk[4];
      boolean flag = true;
      asprmqk[0] = sprmqk;
      asprmqk[1] = sprmqkx;
      asprmqk[2] = sprmqkxx;
      asprmqk[3] = sprmqkxxx;
      spr_u2541__u244A_/* $VF was: spr╁⑊ */(sprrll, asprmqk);
      sprrll = sprrll.spr_u203C_;
      sprwsk[] asprwsk = new sprwsk[4];
      flag = true;
      asprwsk[0] = spr_u25A6__u246B_/* $VF was: spr▦⑫ */(sprmqk);
      asprwsk[1] = spr_u25A6__u246B_/* $VF was: spr▦⑫ */(sprmqkx);
      asprwsk[2] = spr_u25A6__u246B_/* $VF was: spr▦⑫ */(sprmqkxx);
      asprwsk[3] = spr_u25A6__u246B_/* $VF was: spr▦⑫ */(sprmqkxxx);
      spr_u2541__u244A_/* $VF was: spr╁⑊ */(sprrll, asprwsk);
      spr_u201C_.set(spr_u2501__u246B_/* $VF was: spr━⑫ */());
   }

   public static SecureRandom spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */() {
      spr_u2031_.compareAndSet(null, spr_u2022_);
      return spr_u2031_.get().spr_u2500_/* $VF was: spr─ */();
   }

   public static void spr_u2535__u246B_/* $VF was: spr┵⑫ */(sprap sprap) {
      spr_u2534__u246B_/* $VF was: spr┴⑫ */(spr_u00AE_);
      sprap sprapx = sprap == null ? spr_u00B6_ : sprap;
      if (spr_u2018_) {
         if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("5^;\u001f%A?C3\u001f&B;^2T:\u001f%T5D$X\"HxR9_%E$P?_\"BxP:]9F\t^ T$C?U3"))) {
            spr_u201C_.set(sprapx);
         } else {
            spr_u2020_.warning(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */(">o+~2k+;+t\u007ft)~-i6\u007f:;/i:6<t1}6|*i:\u007f\u007fx0u,o-z6u+h\u007fr8u0i:\u007f"));
         }
      } else {
         spr_u201C_.set(sprapx);
      }
   }

   public static sprap spr_u233B__u246B_/* $VF was: spr⌻⑫ */() {
      return spr_u201C_.get();
   }

   public static void spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprxq sprxq) {
      spr_u201C_.get().spr_u258C__u2013_/* $VF was: spr▌– */(sprxq);
   }

   public static <T> T[] spr_u250E__u246B_/* $VF was: spr┎⑫ */(sprrll sprrll) {
      spr_u2534__u246B_/* $VF was: spr┴⑫ */(spr_u2019_);
      return (T[])spr_u2505__u246B_/* $VF was: spr┅⑫ */(sprrll);
   }

   public static void spr_u25A6__u244A_/* $VF was: spr▦⑊ */(sprpx sprpx) {
      spr_u2534__u246B_/* $VF was: spr┴⑫ */(spr_u2026_);
      spr_u2031_.set(sprpx);
   }

   public static <T> T spr_u2588__u244A_/* $VF was: spr█⑊ */(sprrll sprrll) {
      Object[] aobject;
      return (T)((aobject = spr_u25A8__u246B_/* $VF was: spr▨⑫ */(sprrll)) != null ? aobject[0] : null);
   }

   public static void spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      spr_u2534__u246B_/* $VF was: spr┴⑫ */(spr_u2026_);
      if (securerandom == null) {
         spr_u2031_.set(spr_u2022_);
      } else {
         spr_u2031_.set(new sprlel(securerandom));
      }
   }

   public static <T> void spr_u322F__u20E0__u244A_/* $VF was: spr㈯⃠⑊ */(sprrll sprrll, T... aobject) {
      spr_u2534__u246B_/* $VF was: spr┴⑫ */(spr_u201D_);
      spr_u2541__u244A_/* $VF was: spr╁⑊ */(sprrll, (T[])((Object[])aobject.clone()));
   }

   private static void spr_u2534__u246B_(Permission arg0) {
      SecurityManager var1;
      if ((var1 = System.getSecurityManager()) != null) {
         AccessController.doPrivileged(new sprtbl(var1, arg0));
      }

   }

   private static sprwsk spr_u25A6__u246B_(sprmqk arg0) {
      int var2 = spr_u2542__u246B_(arg0.spr_u2523__u2046_().bitLength());
      BigInteger var10002 = arg0.spr_u2523__u2046_();
      BigInteger var10003 = arg0.spr_u2584__u2020_();
      BigInteger var10004 = arg0.spr_u322C__u20DD_();
      Object var10010 = null;
      return new sprwsk(var10002, var10003, var10004, var2, 0, (BigInteger)null, new sprsuk(arg0.spr_u232D__uFE3C_().spr_u222E__u2031_(), arg0.spr_u232D__uFE3C_().spr_u322D__u20DF__uFE3B_()));
   }

   private static java.lang.Object[] spr_u25A8__u246B_(com.spire.presentation.packages.sprrll arg0) {
      java.lang.ThreadLocal recoveredValue0 = com.spire.presentation.packages.sprybl.spr_u203C_;
      java.lang.Object recoveredValue1 = ((java.lang.ThreadLocal)(recoveredValue0)).get();
      java.util.Map recoveredValue2 = (java.util.Map)(recoveredValue1);
      java.util.Map recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == null) {
         java.util.Map recoveredValue4 = com.spire.presentation.packages.sprybl.spr_u00A9_;
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprrll.spr_u257E__u244A_((com.spire.presentation.packages.sprrll)(arg0));
         java.lang.Object recoveredValue6 = ((java.util.Map)(recoveredValue4)).get((java.lang.Object)(recoveredValue5));
         java.lang.Object[] recoveredValue7 = (java.lang.Object[])(recoveredValue6);
         java.lang.Object[] recoveredValue8 = recoveredValue7;
         return (java.lang.Object[])(recoveredValue7);
      } else {
         java.lang.String recoveredValue9 = com.spire.presentation.packages.sprrll.spr_u257E__u244A_((com.spire.presentation.packages.sprrll)(arg0));
         boolean recoveredValue10 = ((java.util.Map)(recoveredValue3)).containsKey((java.lang.Object)(recoveredValue9));
         if ((recoveredValue10 ? 1 : 0) != 0) {
            java.lang.String recoveredValue11 = com.spire.presentation.packages.sprrll.spr_u257E__u244A_((com.spire.presentation.packages.sprrll)(arg0));
            java.lang.Object recoveredValue12 = ((java.util.Map)(recoveredValue3)).get((java.lang.Object)(recoveredValue11));
            java.lang.Object[] recoveredValue13 = (java.lang.Object[])(recoveredValue12);
            java.lang.Object[] recoveredValue14 = recoveredValue13;
            return (java.lang.Object[])(recoveredValue13);
         } else {
            java.util.Map recoveredValue15 = com.spire.presentation.packages.sprybl.spr_u00A9_;
            java.lang.String recoveredValue16 = com.spire.presentation.packages.sprrll.spr_u257E__u244A_((com.spire.presentation.packages.sprrll)(arg0));
            java.lang.Object recoveredValue17 = ((java.util.Map)(recoveredValue15)).get((java.lang.Object)(recoveredValue16));
            java.lang.Object[] recoveredValue18 = (java.lang.Object[])(recoveredValue17);
            java.lang.Object[] recoveredValue19 = recoveredValue18;
            return (java.lang.Object[])(recoveredValue18);
         }
      }
   }

   private static <T> void spr_u2541__u244A_(com.spire.presentation.packages.sprrll arg0, T[] arg1) {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprrll.spr_uFE3C__u246B_((com.spire.presentation.packages.sprrll)(arg0));
      java.lang.Object recoveredValue1 = arg1[0];
      java.lang.Class recoveredValue2 = ((java.lang.Object)(recoveredValue1)).getClass();
      boolean recoveredValue3 = ((java.lang.Class)(recoveredValue0)).isAssignableFrom((java.lang.Class)(recoveredValue2));
      if (!((recoveredValue3 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjej.spr_u2156__u201C_((java.lang.String)(("Y>\u007f\u007fk-t/~-o&;)z3n:;/z,h:\u007f"))))));
         throw recoveredValue7;
      }
      com.spire.presentation.packages.sprybl.spr_u2155__u246B_((com.spire.presentation.packages.sprrll)(arg0), (java.lang.Object[])(arg1));
      java.util.Map recoveredValue8 = com.spire.presentation.packages.sprybl.spr_u00A9_;
      java.lang.String recoveredValue9 = com.spire.presentation.packages.sprrll.spr_u257E__u244A_((com.spire.presentation.packages.sprrll)(arg0));
      java.lang.Object recoveredValue10 = ((java.util.Map)(recoveredValue8)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(arg1));
      return;
   }

   private static /* synthetic */ <T> void spr_u2155__u246B_(sprrll arg0, T[] arg1) {
        Map<String, Object[]> map = spr_u203C_.get();
        if (map == null) {
            map = new HashMap<String, Object[]>();
            spr_u203C_.set(map);
        }
        map.put(sprrll.spr_u257E__u244A_((sprrll)arg0), arg1);
    }

   private static /* synthetic */ Object[] spr_u2505__u246B_(sprrll arg0) {
        Map<String, Object[]> map = spr_u203C_.get();
        if (map == null) {
            map = new HashMap<String, Object[]>();
            spr_u203C_.set(map);
        }
        return map.remove(sprrll.spr_u257E__u244A_((sprrll)arg0));
    }

   private static com.spire.presentation.packages.sprap spr_u2501__u246B_() {
      com.spire.presentation.packages.sprap recoveredValue0 = com.spire.presentation.packages.sprybl.spr_u00B6_;
      return recoveredValue0;
   }

   private static int spr_u2542__u246B_(int arg0) {
      int recoveredValue0 = 160;
      if (arg0 <= 1024) {
         return (int)(recoveredValue0);
      } else {
         if (arg0 > 2048) {
            if (arg0 > 3072) {
               if (arg0 > 7680) {
                  int recoveredValue1 = 512;
                  return (int)(recoveredValue1);
               } else {
                  int recoveredValue2 = 384;
                  return (int)(384);
               }
            } else {
               int recoveredValue3 = 256;
               return (int)(256);
            }
         } else {
            int recoveredValue4 = 224;
            return (int)(224);
         }
      }
   }
}
