package com.spire.presentation.packages;

import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;

public abstract class sprkel implements sprxx {
   public Map spr_u2018_;
   public sprdul spr_u2020_;
   public sprdul spr_u2026_ = new sprdul(new sprjrl());
   public boolean spr_u203C_;
   private PrivateKey spr_u201D_;
   public boolean spr_u2031_;

   public Key spr_u2519__u246B_/* $VF was: spr┙⑫ */(sprddm sprddm, sprddm sprddm2, byte[] abyte) throws sprlyl {
      if (sproul.spr_u3181__u2327_/* $VF was: sprㆁ⌧ */(sprddm.spr_u250F_/* $VF was: spr┏ */())) {
         try {
            sprdrm sprdrm;
            sprvrm sprvrm = (sprdrm = com.spire.presentation.packages.sprdrm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte)).spr_u257D__u2500_/* $VF was: spr╽─ */();
            KeyFactory keyfactory = this.spr_u2026_.spr_u2158__u246B_/* $VF was: spr⅘⑫ */(sprddm.spr_u250F_/* $VF was: spr┏ */());
            PublicKey publickey = keyfactory.generatePublic(new X509EncodedKeySpec(sprvrm.spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */().spr_u2018_/* $VF was: spr‘ */()));
            KeyAgreement keyagreement = this.spr_u2026_.spr_u2554__u2327_/* $VF was: spr╔⌧ */(sprddm.spr_u250F_/* $VF was: spr┏ */());
            keyagreement.init(this.spr_u201D_, new sprobi(sprvrm.spr_u2525__u2500_/* $VF was: spr┥─ */()));
            keyagreement.doPhase(publickey, true);
            SecretKey secretkey = keyagreement.generateSecret(sprqo.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            Cipher cipher = this.spr_u2026_.spr_u253C__u2327_/* $VF was: spr┼⌧ */(sprqo.spr_u201D_);
            cipher.init(4, secretkey, new sprwci(sprvrm.spr_u2153__u21C6_/* $VF was: spr⅓⇆ */(), sprvrm.spr_u2525__u2500_/* $VF was: spr┥─ */()));
            sprymm sprymm = sprdrm.spr_u2511__u2500_/* $VF was: spr┑─ */();
            return cipher.unwrap(
               sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(sprymm.spr_u3180__u21C6_/* $VF was: sprㆀ⇆ */(), sprymm.spr_u3028__u2500_/* $VF was: spr〨─ */()),
               this.spr_u2026_.spr_u2541__u246B_/* $VF was: spr╁⑫ */(sprddm.spr_u250F_/* $VF was: spr┏ */()),
               3
            );
         } catch (Exception exception) {
            throw new sprlyl(
               new StringBuilder().insert(0, sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("wcq~bo{t|;gueiskbr||2pwb(;")).append(exception.getMessage()).toString(),
               exception
            );
         }
      } else if (sprgz.spr_uFE3B_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprddm.spr_u250F_/* $VF was: spr┏ */())) {
         sprytm sprytm = com.spire.presentation.packages.sprytm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
         sprajg sprajg = this.spr_u2026_.spr_u2551__u2013_/* $VF was: spr║– */(sprytm.spr_u3027__u2500_/* $VF was: spr〧─ */(), this.spr_u201D_).spr_u25D1__u2327_/* $VF was: spr◑⌧ */(this.spr_u2031_);
         Iterator iterator1;
         if (!this.spr_u2018_.isEmpty()) {
            for (Iterator iterator2 = iterator1 = this.spr_u2018_.keySet().iterator(); iterator2.hasNext(); iterator2 = iterator1) {
               sprlem sprlem = (sprlem)iterator1.next();
               sprajg.spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem, (String)this.spr_u2018_.get(sprlem));
            }
         }

         try {
            Key key1 = this.spr_u2026_.spr_u2583__u244A_/* $VF was: spr▃⑊ */(sprddm.spr_u250F_/* $VF was: spr┏ */(), sprajg.spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm, abyte));
            if (this.spr_u203C_) {
               this.spr_u2026_.spr_u00A9__u246B_/* $VF was: spr©⑫ */(sprddm, key1);
            }

            return key1;
         } catch (spryhg spryhg) {
            throw new sprlyl(
               new StringBuilder().insert(0, sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m8k%x4a/f`}.\u007f2i0x)f'(+m92`")).append(spryhg.getMessage()).toString(),
               spryhg
            );
         }
      } else {
         sprajg sprajgx = this.spr_u2026_.spr_u2551__u2013_/* $VF was: spr║– */(sprddm, this.spr_u201D_).spr_u25D1__u2327_/* $VF was: spr◑⌧ */(this.spr_u2031_);
         Iterator iterator;
         if (!this.spr_u2018_.isEmpty()) {
            for (Iterator iterator3 = iterator = this.spr_u2018_.keySet().iterator(); iterator3.hasNext(); iterator3 = iterator) {
               sprlem sprlemx = (sprlem)iterator.next();
               sprajgx.spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlemx, (String)this.spr_u2018_.get(sprlemx));
            }
         }

         try {
            Key key = this.spr_u2026_.spr_u2583__u244A_/* $VF was: spr▃⑊ */(sprddm.spr_u250F_/* $VF was: spr┏ */(), sprajgx.spr_u2326__u2013_/* $VF was: spr⌦– */(sprddm, abyte));
            if (this.spr_u203C_) {
               this.spr_u2026_.spr_u00A9__u246B_/* $VF was: spr©⑫ */(sprddm, key);
            }

            return key;
         } catch (spryhg spryhgx) {
            throw new sprlyl(
               new StringBuilder().insert(0, sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("wcq~bo{t|;gueiskbr||2pwb(;")).append(spryhgx.getMessage()).toString(), spryhgx
            );
         }
      }
   }

   public sprkel spr_u253E__u21A1_/* $VF was: spr┾↡ */(String s) {
      this.spr_u2020_ = sproul.spr_u215C__u21A1_/* $VF was: spr⅜↡ */(s);
      return this;
   }

   public sprkel spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprdul(new sprdhl(provider));
      this.spr_u2020_ = this.spr_u2026_;
      return this;
   }

   public sprkel spr_u253A__u21A0_/* $VF was: spr┺↠ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
      return this;
   }

   public sprkel spr_u25D1__u2327_/* $VF was: spr◑⌧ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }

   public sprkel spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprdul(new sprpfl(s));
      this.spr_u2020_ = this.spr_u2026_;
      return this;
   }

   public sprkel spr_u252A__u21A0_/* $VF was: spr┪↠ */(Provider provider) {
      this.spr_u2020_ = sproul.spr_u2326__u21A0_/* $VF was: spr⌦↠ */(provider);
      return this;
   }

   public sprkel(PrivateKey privatekey) {
      this.spr_u2020_ = this.spr_u2026_;
      this.spr_u2018_ = new HashMap();
      this.spr_u203C_ = false;
      this.spr_u201D_ = sproul.spr_u2550__u244A_/* $VF was: spr═⑊ */(privatekey);
   }

   public sprkel spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem sprlem, String s) {
      this.spr_u2018_.put(sprlem, s);
      return this;
   }
}
