package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprnmj extends sprjmf {
   private spreai spr_u2026_;
   private sprov spr_u203C_;
   private byte[] spr_u201D_;

   @Override
   public byte[] spr_u257D__u222F_/* $VF was: spr╽∯ */() {
      return this.spr_u201D_;
   }

   public sprnmj(String s) {
      super(sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.emulate.oracle") ? sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001b2") : s, null);
   }

   @Override
   public void spr_u2326__u222F_/* $VF was: spr⌦∯ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (!(key instanceof PrivateKey)) {
         throw new InvalidKeyException(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("}!d%l'hsU\u0017Esf6ts\u007f6|&d!h7"));
      }

      spryye spryye;
      sprnmj sprnmj;
      if ((spryye = sprnkj.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key)) instanceof spruek) {
         sprnmj = this;
         this.spr_u203C_ = this.spr_u2030__u2444_/* $VF was: spr‰⑄ */("X25519");
      } else {
         if (!(spryye instanceof sprsfk)) {
            throw new IllegalStateException(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0014,\u000f/\n0\b+\u001f;Z/\b6\f>\u000e:Z4\u001f&Z+\u0003/\u001f"));
         }

         sprnmj = this;
         this.spr_u203C_ = this.spr_u2030__u2444_/* $VF was: spr‰⑄ */("X448");
      }

      sprnmj.spr_u2031_ = null;
      if (algorithmparameterspec instanceof spreai) {
         if (this.spr_u00B6_.indexOf(85) < 0) {
            throw new InvalidAlgorithmParameterException(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("2j!h6`6c'-2a4b!d'e>-=b'-\u0017E\u0006-1l h7"));
         }

         this.spr_u2026_ = (spreai)algorithmparameterspec;
         this.spr_u2031_ = this.spr_u2026_.spr_u2578__u222B_/* $VF was: spr╸∫ */();
         this.spr_u203C_
            .spr_u2547__u2013_/* $VF was: spr╇– */(
               new sprdjk(
                  spryye,
                  ((sprrnj)this.spr_u2026_.spr_u251D__uFEFF__u2014_/* $VF was: spr┝﻿— */()).spr_u2158__u233C_/* $VF was: spr⅘⌼ */(),
                  ((sprwpj)this.spr_u2026_.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */()).spr_u2158__u233C_/* $VF was: spr⅘⌼ */()
               )
            );
         sprnmj = this;
      } else if (algorithmparameterspec != null) {
         this.spr_u203C_.spr_u2547__u2013_/* $VF was: spr╇– */(spryye);
         if (!(algorithmparameterspec instanceof sprobi)) {
            throw new InvalidAlgorithmParameterException(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("&c8c<z=-\u0003l!l>h'h!^#h0"));
         }

         if (this.spr_u2018_ == null) {
            throw new InvalidAlgorithmParameterException(
               sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00140Z\u0014>\u0019Z,\n:\u00196\u001c6\u001f;Z9\u0015-Z\n\t:\b\u0014\u001f&\u00131\u001d\u0012\u001b+\u001f-\u0013>\u0016\f\n:\u0019"
               )
            );
         }

         this.spr_u2031_ = ((sprobi)algorithmparameterspec).spr_u2578__u222B_/* $VF was: spr╸∫ */();
         sprnmj = this;
      } else {
         sprnmj = this;
         this.spr_u203C_.spr_u2547__u2013_/* $VF was: spr╇– */(spryye);
      }

      if (sprnmj.spr_u2018_ != null && this.spr_u2031_ == null) {
         byte[] abyte = new byte[0];
         boolean flag = true;
         this.spr_u2031_ = abyte;
      }
   }

   @Override
   public Key engineDoPhase(Key key, boolean i) throws InvalidKeyException, IllegalStateException {
      if (!(key instanceof PublicKey)) {
         throw new InvalidKeyException(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n*\u00183\u0013<Z\u0007>\u0017Z4\u001f&Z-\u001f.\u000f6\b:\u001e"));
      }

      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u00B6_).append(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("sc<ysd=d'd2a:~6i}")).toString());
      }

      if (!i) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u00B6_)
               .append(sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z<\u001b1Z0\u00143\u0003\u007f\u0018:Z=\u001f+\r:\u001f1Z+\r0Z/\u001b-\u000e6\u001f,T"))
               .toString()
         );
      }

      spryye spryye = sprnkj.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      byte[] abyte = new byte[this.spr_u203C_.spr_u252B__u2013_/* $VF was: spr┫– */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      if (this.spr_u2026_ != null) {
         this.spr_u203C_.spr_u2540__u2013_/* $VF was: spr╀– */(new sprjgk(spryye, ((sprwpj)this.spr_u2026_.spr_u2109__u233C_/* $VF was: spr℉⌼ */()).spr_u2158__u233C_/* $VF was: spr⅘⌼ */()), this.spr_u201D_, 0);
      } else {
         this.spr_u203C_.spr_u2540__u2013_/* $VF was: spr╀– */(spryye, this.spr_u201D_, 0);
      }

      return null;
   }

   public sprnmj(String s, sprjs sprjs) {
      String s1;
      sprjs sprjsx;
      if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.emulate.oracle")) {
         s1 = sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bI\u001b");
         sprjsx = sprjs;
      } else {
         s1 = s;
         sprjsx = sprjs;
      }

      super(s1, sprjsx);
   }

   private sprov spr_u2030__u2444_(String arg0) throws InvalidKeyException {
      if (!this.spr_u00B6_.equals(sprjpl.spr_u2156__u201C_("\u000bI\u001b")) && !this.spr_u00B6_.startsWith(arg0)) {
         throw new InvalidKeyException((new StringBuilder()).insert(0, sprjnn.spr_u2156__u201C_("6\u0014>\n/\b0\n-\u0013>\u000e:Z4\u001f&Z9\u0015-Z")).append(this.spr_u00B6_).toString());
      } else if (this.spr_u00B6_.indexOf(85) > 0) {
         return arg0.startsWith("X448") ? new sprnfl(new sprril()) : new sprnfl(new sprzgl());
      } else {
         return (sprov)(arg0.startsWith("X448") ? new sprril() : new sprzgl());
      }
   }
}
