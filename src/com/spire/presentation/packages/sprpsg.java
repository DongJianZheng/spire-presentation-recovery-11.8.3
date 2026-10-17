package com.spire.presentation.packages;

import java.security.GeneralSecurityException;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprpsg extends OutputStream {
   private long spr_u00AE_ = 0L;
   private final OutputStream spr_u00A9_;
   private final SecretKey spr_u2019_;
   private long spr_u00B6_ = 0L;
   private final Cipher spr_u201C_;
   private final byte[] spr_u2018_;
   private int spr_u2020_;
   private final int spr_u2026_;
   private final boolean spr_u203C_;
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2020_ == this.spr_u2018_.length) {
         this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
      }

      if (j < this.spr_u2018_.length - this.spr_u2020_) {
         System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, j);
         this.spr_u2020_ += j;
      } else {
         int k = this.spr_u2018_.length - this.spr_u2020_;
         System.arraycopy(abyte, i, this.spr_u2018_, this.spr_u2020_, k);
         this.spr_u2020_ += k;
         this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
         j -= k;
         i += k;

         for (int l = j; l >= this.spr_u2018_.length; l = j) {
            System.arraycopy(abyte, i, this.spr_u2018_, 0, this.spr_u2018_.length);
            this.spr_u2020_ = this.spr_u2018_.length;
            this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
            j -= this.spr_u2018_.length;
            i += this.spr_u2018_.length;
         }

         if (j > 0) {
            System.arraycopy(abyte, i, this.spr_u2018_, 0, j);
            this.spr_u2020_ = j;
         }
      }
   }

   @Override
   public void write(int i) throws IOException {
      if (this.spr_u2020_ == this.spr_u2018_.length) {
         this.spr_u2533__u2326_/* $VF was: spr┳⌦ */();
      }

      this.spr_u2018_[this.spr_u2020_++] = (byte)i;
   }

   @Override
   public void close() throws java.io.IOException {
      this.spr_u2547__uFE34_();
      return;
   }

   public sprpsg(boolean i, OutputStream outputstream, Cipher cipher, SecretKey secretkey, byte[] abyte, int j, int k, int l) {
      this.spr_u203C_ = (boolean)i;
      this.spr_u00A9_ = outputstream;
      this.spr_u2031_ = abyte;
      this.spr_u2026_ = (int)sprvah.spr_u00AE__u232B_/* $VF was: spr®⌫ */(l);
      byte[] abyte1 = new byte[this.spr_u2026_];
      boolean flag = true;
      this.spr_u2018_ = abyte1;
      this.spr_u201C_ = cipher;
      this.spr_u2019_ = secretkey;
      this.spr_u201D_ = this.spr_u2542__u2326_/* $VF was: spr╂⌦ */((boolean)i, j, k, l);
   }

   private void spr_u2533__u2326_() throws IOException {
      byte[] var10000;
      if (this.spr_u203C_) {
         var10000 = new byte[13];
         boolean var10002 = true;
      } else {
         var10000 = new byte[this.spr_u201D_.length];
         boolean var4 = true;
      }

      byte[] var1 = var10000;
      System.arraycopy(this.spr_u201D_, 0, var1, 0, this.spr_u201D_.length);
      if (this.spr_u203C_) {
         sprvah.spr_u2515__u232B_(var1, this.spr_u00AE_);
      }

      try {
         sprjug.spr_u2042__u232B_(this.spr_u201C_, this.spr_u2019_, 1, sprvah.spr_uFE34__u232B_(this.spr_u2031_, this.spr_u00AE_), 128, var1);
         this.spr_u00A9_.write(this.spr_u201C_.doFinal(this.spr_u2018_, 0, this.spr_u2020_));
      } catch (GeneralSecurityException var3) {
         throw new IOException((new StringBuilder()).insert(0, sprwrz.spr_u2156__u201C_("w\u0002q\u001fb\u000e{\u0015|Zb\b}\u0019w\ta\u0013|\u001d2\u0019z\u000f|\u00112")).append(this.spr_u00AE_).append(": ").append(var3.getMessage()).toString());
      }

      this.spr_u00B6_ += (long)this.spr_u2020_;
      ++this.spr_u00AE_;
      this.spr_u2020_ = 0;
   }

   private byte[] spr_u2542__u2326_(boolean arg0, int arg1, int arg2, int arg3) {
      if ((arg0 ? 1 : 0) == 0) {
         byte[] recoveredValue0 = com.spire.presentation.packages.sproam.spr_u2522__u2476_((int)(2), (int)(arg1), (int)(arg2), (int)(arg3));
         return (byte[])(recoveredValue0);
      } else {
         byte[] recoveredValue1 = com.spire.presentation.packages.sprojm.spr_u2522__u2476_((int)(1), (int)(arg1), (int)(arg2), (int)(arg3));
         return (byte[])(recoveredValue1);
      }
   }

   private void spr_u2547__uFE34_() throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2020_;
      if (recoveredValue0 <= 0) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u203C_;
         if ((recoveredValue1 ? 1 : 0) == 0) {
            byte[] recoveredValue2 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue3 = recoveredValue2.length;
            int recoveredValue4 = (recoveredValue3 + 8);
            byte[] recoveredValue5 = new byte[recoveredValue4];
            byte[] recoveredValue6 = recoveredValue5;
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue9 = recoveredValue8.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue9));
            long recoveredValue10 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00B6_;
            byte[] recoveredValue11 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue10));
            byte[] recoveredValue12 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue13 = recoveredValue12.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue11), (int)(0), (java.lang.Object)(recoveredValue6), (int)(recoveredValue13), (int)(8));
            tryExitrecoveredValue14: {
      try {
               boolean recoveredValue15 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u203C_;
               if ((recoveredValue15 ? 1 : 0) == 0) {
                  javax.crypto.Cipher recoveredValue16 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue17 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue18 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue19 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue20 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue18), (long)(recoveredValue19));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue16), (javax.crypto.SecretKey)(recoveredValue17), (int)(1), (byte[])(recoveredValue20), (int)(128), (byte[])(recoveredValue6));
                  java.io.OutputStream recoveredValue21 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue22 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue23 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue24 = ((javax.crypto.Cipher)(recoveredValue22)).doFinal((byte[])(recoveredValue23), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue21)).write((byte[])(recoveredValue24));
                  
                  break tryExitrecoveredValue14;
               } else {
                  javax.crypto.Cipher recoveredValue26 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue27 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue28 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue29 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue30 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue28), (long)(recoveredValue29));
                  long recoveredValue31 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00B6_;
                  byte[] recoveredValue32 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue31));
                  byte[] recoveredValue33 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue6), (byte[])(recoveredValue32));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue26), (javax.crypto.SecretKey)(recoveredValue27), (int)(1), (byte[])(recoveredValue30), (int)(128), (byte[])(recoveredValue33));
                  java.io.OutputStream recoveredValue34 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue35 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue36 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue37 = ((javax.crypto.Cipher)(recoveredValue35)).doFinal((byte[])(recoveredValue36), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue34)).write((byte[])(recoveredValue37));
                  
                  break tryExitrecoveredValue14;
               }
            } catch (java.security.GeneralSecurityException recoveredValue39) {
               java.io.IOException recoveredValue49 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnnp.spr_u2156__u201C_((java.lang.String)((";0=-.<7'0h.:1+;;-!0/~.7&?$~<?/dh"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue39)).getMessage())))))).toString())));
               throw recoveredValue49;
            }
            }
            java.io.OutputStream recoveredValue50 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
            ((java.io.OutputStream)(recoveredValue50)).close();
            return;
         } else {
            byte[] recoveredValue51 = new byte[13];
            byte[] recoveredValue52 = recoveredValue51;
            byte[] recoveredValue53 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            byte[] recoveredValue54 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue55 = recoveredValue54.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue53), (int)(0), (java.lang.Object)(recoveredValue52), (int)(0), (int)(recoveredValue55));
            long recoveredValue56 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
            com.spire.presentation.packages.sprvah.spr_u2515__u232B_((byte[])(recoveredValue52), (long)(recoveredValue56));
            tryExitrecoveredValue57: {
      try {
               boolean recoveredValue58 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u203C_;
               if ((recoveredValue58 ? 1 : 0) == 0) {
                  javax.crypto.Cipher recoveredValue59 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue60 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue61 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue62 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue63 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue61), (long)(recoveredValue62));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue59), (javax.crypto.SecretKey)(recoveredValue60), (int)(1), (byte[])(recoveredValue63), (int)(128), (byte[])(recoveredValue52));
                  java.io.OutputStream recoveredValue64 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue65 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue66 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue67 = ((javax.crypto.Cipher)(recoveredValue65)).doFinal((byte[])(recoveredValue66), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue64)).write((byte[])(recoveredValue67));
                  
                  break tryExitrecoveredValue57;
               } else {
                  javax.crypto.Cipher recoveredValue69 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue70 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue71 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue72 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue73 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue71), (long)(recoveredValue72));
                  long recoveredValue74 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00B6_;
                  byte[] recoveredValue75 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue74));
                  byte[] recoveredValue76 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue52), (byte[])(recoveredValue75));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue69), (javax.crypto.SecretKey)(recoveredValue70), (int)(1), (byte[])(recoveredValue73), (int)(128), (byte[])(recoveredValue76));
                  java.io.OutputStream recoveredValue77 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue78 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue79 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue80 = ((javax.crypto.Cipher)(recoveredValue78)).doFinal((byte[])(recoveredValue79), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue77)).write((byte[])(recoveredValue80));
                  
                  break tryExitrecoveredValue57;
               }
            } catch (java.security.GeneralSecurityException recoveredValue82) {
               java.io.IOException recoveredValue92 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnnp.spr_u2156__u201C_((java.lang.String)((";0=-.<7'0h.:1+;;-!0/~.7&?$~<?/dh"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue82)).getMessage())))))).toString())));
               throw recoveredValue92;
            }
            }
            java.io.OutputStream recoveredValue93 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
            ((java.io.OutputStream)(recoveredValue93)).close();
            return;
         }
      } else {
         this.spr_u2533__u2326_();
         boolean recoveredValue94 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u203C_;
         if ((recoveredValue94 ? 1 : 0) == 0) {
            byte[] recoveredValue95 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue96 = recoveredValue95.length;
            int recoveredValue97 = (recoveredValue96 + 8);
            byte[] recoveredValue98 = new byte[recoveredValue97];
            byte[] recoveredValue99 = recoveredValue98;
            byte[] recoveredValue100 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            byte[] recoveredValue101 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue102 = recoveredValue101.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue100), (int)(0), (java.lang.Object)(recoveredValue99), (int)(0), (int)(recoveredValue102));
            long recoveredValue103 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00B6_;
            byte[] recoveredValue104 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue103));
            byte[] recoveredValue105 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue106 = recoveredValue105.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue104), (int)(0), (java.lang.Object)(recoveredValue99), (int)(recoveredValue106), (int)(8));
            tryExitrecoveredValue107: {
      try {
               boolean recoveredValue108 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u203C_;
               if ((recoveredValue108 ? 1 : 0) == 0) {
                  javax.crypto.Cipher recoveredValue109 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue110 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue111 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue112 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue113 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue111), (long)(recoveredValue112));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue109), (javax.crypto.SecretKey)(recoveredValue110), (int)(1), (byte[])(recoveredValue113), (int)(128), (byte[])(recoveredValue99));
                  java.io.OutputStream recoveredValue114 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue115 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue116 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue117 = ((javax.crypto.Cipher)(recoveredValue115)).doFinal((byte[])(recoveredValue116), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue114)).write((byte[])(recoveredValue117));
                  
                  break tryExitrecoveredValue107;
               } else {
                  javax.crypto.Cipher recoveredValue119 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue120 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue121 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue122 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue123 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue121), (long)(recoveredValue122));
                  long recoveredValue124 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00B6_;
                  byte[] recoveredValue125 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue124));
                  byte[] recoveredValue126 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue99), (byte[])(recoveredValue125));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue119), (javax.crypto.SecretKey)(recoveredValue120), (int)(1), (byte[])(recoveredValue123), (int)(128), (byte[])(recoveredValue126));
                  java.io.OutputStream recoveredValue127 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue128 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue129 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue130 = ((javax.crypto.Cipher)(recoveredValue128)).doFinal((byte[])(recoveredValue129), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue127)).write((byte[])(recoveredValue130));
                  
                  break tryExitrecoveredValue107;
               }
            } catch (java.security.GeneralSecurityException recoveredValue132) {
               java.io.IOException recoveredValue142 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnnp.spr_u2156__u201C_((java.lang.String)((";0=-.<7'0h.:1+;;-!0/~.7&?$~<?/dh"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue132)).getMessage())))))).toString())));
               throw recoveredValue142;
            }
            }
            java.io.OutputStream recoveredValue143 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
            ((java.io.OutputStream)(recoveredValue143)).close();
            return;
         } else {
            byte[] recoveredValue144 = new byte[13];
            byte[] recoveredValue145 = recoveredValue144;
            byte[] recoveredValue146 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            byte[] recoveredValue147 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
            int recoveredValue148 = recoveredValue147.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue146), (int)(0), (java.lang.Object)(recoveredValue145), (int)(0), (int)(recoveredValue148));
            long recoveredValue149 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
            com.spire.presentation.packages.sprvah.spr_u2515__u232B_((byte[])(recoveredValue145), (long)(recoveredValue149));
            tryExitrecoveredValue150: {
      try {
               boolean recoveredValue151 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u203C_;
               if ((recoveredValue151 ? 1 : 0) == 0) {
                  javax.crypto.Cipher recoveredValue152 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue153 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue154 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue155 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue156 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue154), (long)(recoveredValue155));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue152), (javax.crypto.SecretKey)(recoveredValue153), (int)(1), (byte[])(recoveredValue156), (int)(128), (byte[])(recoveredValue145));
                  java.io.OutputStream recoveredValue157 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue158 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue159 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue160 = ((javax.crypto.Cipher)(recoveredValue158)).doFinal((byte[])(recoveredValue159), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue157)).write((byte[])(recoveredValue160));
                  
                  break tryExitrecoveredValue150;
               } else {
                  javax.crypto.Cipher recoveredValue162 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  javax.crypto.SecretKey recoveredValue163 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2019_;
                  byte[] recoveredValue164 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u2031_;
                  long recoveredValue165 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00AE_;
                  byte[] recoveredValue166 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue164), (long)(recoveredValue165));
                  long recoveredValue167 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00B6_;
                  byte[] recoveredValue168 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue167));
                  byte[] recoveredValue169 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue145), (byte[])(recoveredValue168));
                  com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue162), (javax.crypto.SecretKey)(recoveredValue163), (int)(1), (byte[])(recoveredValue166), (int)(128), (byte[])(recoveredValue169));
                  java.io.OutputStream recoveredValue170 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
                  javax.crypto.Cipher recoveredValue171 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201C_;
                  byte[] recoveredValue172 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u201D_;
                  byte[] recoveredValue173 = ((javax.crypto.Cipher)(recoveredValue171)).doFinal((byte[])(recoveredValue172), (int)(0), (int)(0));
                  ((java.io.OutputStream)(recoveredValue170)).write((byte[])(recoveredValue173));
                  
                  break tryExitrecoveredValue150;
               }
            } catch (java.security.GeneralSecurityException recoveredValue175) {
               java.io.IOException recoveredValue185 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnnp.spr_u2156__u201C_((java.lang.String)((";0=-.<7'0h.:1+;;-!0/~.7&?$~<?/dh"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue175)).getMessage())))))).toString())));
               throw recoveredValue185;
            }
            }
            java.io.OutputStream recoveredValue186 = ((com.spire.presentation.packages.sprpsg)(this)).spr_u00A9_;
            ((java.io.OutputStream)(recoveredValue186)).close();
            return;
         }
      }
   }
}
