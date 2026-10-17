package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

public class sprpil extends sprghl {
   private sprddm spr_u2019_;
   private static Map spr_u00B6_ = new HashMap();
   private SecureRandom spr_u201C_;
   private final sprddm spr_u2018_;
   private PublicKey spr_u2020_;
   private sprmz spr_u2026_ = new sprjrl();
   private final int spr_u203C_;
   private Map spr_u201D_ = new HashMap();
   private byte[] spr_u2031_;

   public sprpil spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprdhl(provider);
      return this;
   }

   public sprpil spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprpfl(s);
      return this;
   }

   @Override
   public byte[] spr_u258E__u2013_/* $VF was: spr▎– */(sprnfg sprnfg) throws spryhg {
      try {
         byte[] abyte = new spraom(this.spr_u2018_, this.spr_u203C_).spr_u2018_/* $VF was: spr‘ */();
         if (this.spr_u2020_ instanceof RSAPublicKey) {
            Cipher cipher1 = sproul.spr_u2592__u244A_/* $VF was: spr▒⑊ */(this.spr_u2026_, this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), new HashMap());

            try {
               sprvei sprvei = new sprhdi(sproul.spr_u3004__u246B_/* $VF was: spr〄⑫ */(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */()), this.spr_u203C_ * 8, abyte)
                  .spr_u258A__u233E_/* $VF was: spr▊⌾ */(this.spr_u2019_)
                  .spr_u2535__u2013_/* $VF was: spr┵– */();
               cipher1.init(3, this.spr_u2020_, sprvei, this.spr_u201C_);
               byte[] abyte2 = cipher1.wrap(sproul.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg));
               int j;
               int k = j = (((RSAPublicKey)this.spr_u2020_).getModulus().bitLength() + 7) / 8;
               this.spr_u2031_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte2, 0, j);
               return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte2, k, abyte2.length);
            } catch (Exception exception) {
               throw new spryhg(
                  new StringBuilder()
                     .insert(0, sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\"U.X)\u00148[lC>U<\u0014/[\"@)Z8Gl_)Mv\u0014"))
                     .append(exception.getMessage())
                     .toString(),
                  exception
               );
            }
         } else {
            Cipher cipher = sproul.spr_u2592__u244A_/* $VF was: spr▒⑊ */(this.spr_u2026_, this.spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), new HashMap());

            try {
               sprvei sprveix = new sprhdi(sproul.spr_u3004__u246B_/* $VF was: spr〄⑫ */(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */()), this.spr_u203C_ * 8, abyte)
                  .spr_u258A__u233E_/* $VF was: spr▊⌾ */(this.spr_u2019_)
                  .spr_u2535__u2013_/* $VF was: spr┵– */();
               cipher.init(3, this.spr_u2020_, sprveix, this.spr_u201C_);
               byte[] abyte1;
               byte[] abyte3 = abyte1 = cipher.wrap(sproul.spr_u3027__u2328_/* $VF was: spr〧⌨ */(sprnfg));
               int i = this.spr_u2444__u246B_/* $VF was: spr⑄⑫ */(this.spr_u2020_);
               this.spr_u2031_ = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, 0, i);
               return sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte1, i, abyte1.length);
            } catch (Exception exception1) {
               throw new spryhg(
                  new StringBuilder()
                     .insert(0, sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0006=\n0\r|\u001c3H+\u001a=\u0018|\u000b3\u0006(\r2\u001c/H7\r%R|"))
                     .append(exception1.getMessage())
                     .toString(),
                  exception1
               );
            }
         }
      } catch (Exception exception2) {
         throw new spryhg(
            new StringBuilder()
               .insert(0, sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\"U.X)\u00148[lC>U<\u0014/[\"@)Z8Gl_)Mv\u0014"))
               .append(exception2.getMessage())
               .toString(),
            exception2
         );
      }
   }

   @Override
   public int spr_u2517__u246B_/* $VF was: spr┗⑫ */() {
      return this.spr_u203C_;
   }

   static {
      spr_u00B6_.put(sprqbf.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(768));
      spr_u00B6_.put(sprqbf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(1088));
      spr_u00B6_.put(sprqbf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(1568));
      spr_u00B6_.put(sprccf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(699));
      spr_u00B6_.put(sprccf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(930));
      spr_u00B6_.put(sprccf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(1230));
      spr_u00B6_.put(sprccf.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(1138));
   }

   @Override
   public sprddm spr_u246B__u246B_/* $VF was: spr⑫⑫ */() {
      return this.spr_u2019_;
   }

   public sprpil(PublicKey publickey, sprlem sprlem) {
      super(publickey instanceof RSAPublicKey ? new sprddm(sprip.spr_u00B6_) : sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()).spr_u250F_/* $VF was: spr┏ */());
      this.spr_u2019_ = new sprddm(sprbr.spr_u250A_, new sprddm(sprwr.spr_u233B_, sprpen.spr_u2031_));
      this.spr_u2020_ = publickey;
      this.spr_u2018_ = new sprddm(sprlem);
      this.spr_u203C_ = sproul.spr_u322E__u20DE__u244A_/* $VF was: spr㈮⃞⑊ */(sprlem);
   }

   @Override
   public byte[] spr_u2525__u2013_/* $VF was: spr┥– */() {
      return this.spr_u2031_;
   }

   @Override
   public sprddm spr_u2595__u246B_/* $VF was: spr▕⑫ */() {
      return this.spr_u2018_;
   }

   public sprpil spr_u322D__u20DF__u246B_/* $VF was: spr㈭⃟⑫ */(sprddm sprddm) {
      this.spr_u2019_ = sprddm;
      return this;
   }

   public sprpil spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201C_ = securerandom;
      return this;
   }

   public sprpil spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem sprlem, String s) {
      this.spr_u201D_.put(sprlem, s);
      return this;
   }

   private int spr_u2444__u246B_(java.security.PublicKey arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprdf);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return (int)(0);
         } else {
            java.util.Map recoveredValue2 = com.spire.presentation.packages.sprpil.spr_u00B6_;
            com.spire.presentation.packages.sprdf recoveredValue3 = (com.spire.presentation.packages.sprdf)(arg0);
            com.spire.presentation.packages.sprccf recoveredValue4 = ((com.spire.presentation.packages.sprdf)(recoveredValue3)).spr_u2587__uFEFF__u2014_();
            java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprccf)(recoveredValue4)).spr_u232D__uFEFF__u2014_();
            java.lang.Object recoveredValue6 = ((java.util.Map)(recoveredValue2)).get((java.lang.Object)(recoveredValue5));
            java.lang.Integer recoveredValue7 = (java.lang.Integer)(recoveredValue6);
            int recoveredValue8 = ((java.lang.Integer)(recoveredValue7)).intValue();
            return (int)(recoveredValue8);
         }
      } else {
         java.util.Map recoveredValue9 = com.spire.presentation.packages.sprpil.spr_u00B6_;
         com.spire.presentation.packages.sprnm recoveredValue10 = (com.spire.presentation.packages.sprnm)(arg0);
         com.spire.presentation.packages.sprqbf recoveredValue11 = ((com.spire.presentation.packages.sprnm)(recoveredValue10)).spr_u2587__uFEFF__u2014_();
         java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprqbf)(recoveredValue11)).spr_u232D__uFEFF__u2014_();
         java.lang.Object recoveredValue13 = ((java.util.Map)(recoveredValue9)).get((java.lang.Object)(recoveredValue12));
         java.lang.Integer recoveredValue14 = (java.lang.Integer)(recoveredValue13);
         int recoveredValue15 = ((java.lang.Integer)(recoveredValue14)).intValue();
         return (int)(recoveredValue15);
      }
   }
}
