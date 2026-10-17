package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;

public class sprxmf extends Signature {
   private ByteArrayOutputStream spr_u2026_ = new ByteArrayOutputStream();
   private SecureRandom spr_u203C_;
   private sprvmg spr_u201D_;
   private sprxng spr_u2031_;

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      PublicKey publickey1;
      if (!(publickey instanceof spraif)) {
         try {
            publickey = new spraif(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
         } catch (Exception exception) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(
                     0,
                     sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0005\\\u001b\\\u001fE\u001e\u0012\u0000G\u0012^\u0019QPY\u0015KPB\u0011A\u0003W\u0014\u0012\u0004]Pv\u0019^\u0019F\u0018[\u0005_J\u0012"
                     )
                  )
                  .append(exception.getMessage())
                  .toString(),
               exception
            );
         }

         publickey1 = publickey;
      } else {
         publickey1 = publickey;
      }

      spraif spraif = (spraif)publickey1;
      String s;
      if (this.spr_u201D_ != null && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(spraif.getAlgorithm())) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprlyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0001N\u0006H\u001c\\\u001aLHJ\u0007G\u000e@\u000f\\\u001aL\f\t\u000eF\u001a\t"))
               .append(s)
               .toString()
         );
      }

      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spraif.spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */());
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\\\u0017[\u001eW#W\u0004b\u0011@\u0011_\u0015F\u0015@PG\u001eA\u0005B\u0000]\u0002F\u0015V")
      );
   }

   public sprxmf(sprxng sprxng) {
      super(sprlyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0001E\u0001]\u0000@\u001dD"));
      this.spr_u2031_ = sprxng;
      this.spr_u201D_ = null;
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte1 = this.spr_u2026_.toByteArray();
      this.spr_u2026_.reset();
      return this.spr_u2031_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2026_.write(i);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u203C_ = securerandom;
      this.engineInitSign(privatekey);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\\\u0017[\u001eW#W\u0004b\u0011@\u0011_\u0015F\u0015@PG\u001eA\u0005B\u0000]\u0002F\u0015V")
      );
   }

   public sprxmf(sprxng sprxng, sprvmg sprvmg) {
      super(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(sprvmg.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
      this.spr_u2031_ = sprxng;
      this.spr_u201D_ = sprvmg;
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2026_.write(abyte, i, j);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      try {
         byte[] abyte = this.spr_u2026_.toByteArray();
         this.spr_u2026_.reset();
         return this.spr_u2031_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprsnf) {
         sprsnf sprsnf;
         sprxfg sprxfg = (sprsnf = (sprsnf)privatekey).spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */();
         String s;
         if (this.spr_u201D_ != null && !(s = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())).equals(sprsnf.getAlgorithm())) {
            throw new InvalidKeyException(
               new StringBuilder()
                  .insert(0, sprlyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0001N\u0006H\u001c\\\u001aLHJ\u0007G\u000e@\u000f\\\u001aL\f\t\u000eF\u001a\t"))
                  .append(s)
                  .toString()
            );
         }

         if (this.spr_u203C_ != null) {
            boolean flag = true;
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(sprxfg, this.spr_u203C_));
         } else {
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprxfg);
         }
      } else {
         throw new InvalidKeyException(
            sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "G\u001eY\u001e]\u0007\\PB\u0002[\u0006S\u0004WPY\u0015KPB\u0011A\u0003W\u0014\u0012\u0004]Pv\u0019^\u0019F\u0018[\u0005_"
            )
         );
      }
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprlyn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rG\u000f@\u0006L;L\u001cy\t[\tD\r]\r[H\\\u0006Z\u001dY\u0018F\u001a]\rM"));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 2 ^ 3;
      int k1 = 2 << 3 ^ 5;
      int l1 = 1 << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
