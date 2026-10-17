package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;

public class sprddh implements sprjn {
   public final sprlum spr_u2031_;

   public sprddh(sprlum sprlum) {
      this.spr_u2031_ = sprlum;
   }

   /** @deprecated */
   public boolean spr_u201C__u203B_/* $VF was: spr“※ */(String s) throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
      Signature signature = null;
      sprddh sprddh;
      if (s == null) {
         sprddh = this;
         signature = Signature.getInstance(this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } else {
         sprddh = this;
         signature = Signature.getInstance(this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), s);
      }

      PublicKey publickey = sprddh.spr_u258C__u2042_/* $VF was: spr▌⁂ */(s);
      signature.initVerify(publickey);

      try {
         signature.update(this.spr_u2031_.spr_u251D__u203B_/* $VF was: spr┝※ */().spr_u2018_/* $VF was: spr‘ */());
         return signature.verify(this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
      } catch (Exception exception) {
         throw new InvalidKeyException(sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f~hch,\u007fbyc~etk:|onvey,qic"));
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2509__u201D_/* $VF was: spr┉” */().spr_u2018_/* $VF was: spr‘ */();
   }

   /** @deprecated */
   public PublicKey spr_u258C__u2042_/* $VF was: spr▌⁂ */(String s) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
      sprvhm sprvhm = this.spr_u2031_.spr_u251D__u203B_/* $VF was: spr┝※ */().spr_u2503__u203B_/* $VF was: spr┃※ */();

      try {
         sprdye sprdye = new sprdye(sprvhm);
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(sprdye.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         return KeyFactory.getInstance(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), s)
            .generatePublic(x509encodedkeyspec);
      } catch (Exception exception) {
         throw new InvalidKeyException(sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0004b\u0019bVu\u0018s\u0019t\u001f~\u00110\u0006e\u0014|\u001fsV{\u0013i"));
      }
   }

   /** @deprecated */
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprfom spr_u251D__u203B_/* $VF was: spr┝※ */() {
      return this.spr_u2031_.spr_u251D__u203B_/* $VF was: spr┝※ */();
   }

   public sprddh(byte[] abyte) {
      this.spr_u2031_ = sprlum.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
   }

   public String spr_u2525__u2031_/* $VF was: spr┥‱ */() {
      return this.spr_u2031_.spr_u251D__u203B_/* $VF was: spr┝※ */().spr_u2525__u2031_/* $VF was: spr┥‱ */().spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprvhm spr_u2503__u203B_/* $VF was: spr┃※ */() {
      return this.spr_u2031_.spr_u251D__u203B_/* $VF was: spr┝※ */().spr_u2503__u203B_/* $VF was: spr┃※ */();
   }

   /** @deprecated */
   public boolean spr_u2508__u2042_/* $VF was: spr┈⁂ */() throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
      return this.spr_u201C__u203B_/* $VF was: spr“※ */((String)null);
   }

   public boolean spr_u233C__u2327_/* $VF was: spr⌼⌧ */(sprhk sprhk) throws sprhjg, IOException {
      sprge sprge = sprhk.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */());
      OutputStream outputstream;
      OutputStream outputstream1 = outputstream = sprge.spr_u233C_/* $VF was: spr⌼ */();
      this.spr_u2031_.spr_u251D__u203B_/* $VF was: spr┝※ */().spr_u2512__u222D_/* $VF was: spr┒∭ */(outputstream, "DER");
      outputstream1.close();
      return sprge.spr_u2519_/* $VF was: spr┙ */(this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public sprlum spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }
}
