package com.spire.presentation.packages;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

public class sprawc extends FilterOutputStream {
   private final Cipher spr_u201D_;
   private final byte[] spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 1 << 3 ^ 2 ^ 5;
      int k1 = 4 << 3 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 1;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_[0] = (byte)i;
      this.write(this.spr_u2031_, 0, 1);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      byte[] abyte1;
      if ((abyte1 = this.spr_u201D_.update(abyte, i, j)) != null) {
         this.out.write(abyte1);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void close() throws java.io.IOException {
      java.lang.Object recoveredValue0 = null;
      byte[] recoveredValue36;
      java.io.IOException recoveredValue37;
      java.lang.Object recoveredValue38;
      tryExitrecoveredValue1: {
tryExitrecoveredValue2: {
try {
         javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprawc)(this)).spr_u201D_;
         byte[] recoveredValue4 = ((javax.crypto.Cipher)(recoveredValue3)).doFinal();
         byte[] recoveredValue5 = recoveredValue4;
         if (recoveredValue4 == null) {
            recoveredValue37 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
recoveredValue38 = (java.lang.Object)(recoveredValue5);
            break tryExitrecoveredValue2;
         } else {
            java.io.OutputStream recoveredValue7 = super.out;
            ((java.io.OutputStream)(recoveredValue7)).write((byte[])(recoveredValue5));
            recoveredValue36 = (byte[])(recoveredValue5);
            break tryExitrecoveredValue1;
         }
      } catch (java.security.GeneralSecurityException recoveredValue9) {
         com.spire.presentation.packages.sprphd recoveredValue13 = new com.spire.presentation.packages.sprphd((java.lang.String)((com.spire.presentation.packages.sprqvca.spr_u2156__u201C_((java.lang.String)((" =\u0017 \u0017o\u0001:\u0017&\u000b(E,\f?\r*\u0017o\u0003&\u000b.\t&\u0016.\u0011&\n!"))))), (java.lang.Throwable)(recoveredValue9));
         com.spire.presentation.packages.sprphd recoveredValue14 = recoveredValue13;
         java.io.IOException recoveredValue21;
         java.lang.Object recoveredValue22;
         java.io.IOException recoveredValue23;
         tryExitrecoveredValue15: {
   try {
            ((com.spire.presentation.packages.sprawc)(this)).flush();
            java.io.OutputStream recoveredValue16 = super.out;
            ((java.io.OutputStream)(recoveredValue16)).close();
            recoveredValue21 = (java.io.IOException)(recoveredValue14);
   recoveredValue22 = (java.lang.Object)(recoveredValue9);
   recoveredValue23 = (java.io.IOException)(recoveredValue14);
            break tryExitrecoveredValue15;
         } catch (java.io.IOException recoveredValue18) {
            if (recoveredValue14 != null) {
               recoveredValue21 = (java.io.IOException)(recoveredValue14);
   recoveredValue22 = (java.lang.Object)(recoveredValue18);
   recoveredValue23 = (java.io.IOException)(recoveredValue14);
               break tryExitrecoveredValue15;
            } else {
               recoveredValue21 = (java.io.IOException)(recoveredValue18);
   recoveredValue22 = (java.lang.Object)(recoveredValue18);
   recoveredValue23 = (java.io.IOException)(recoveredValue18);
               break tryExitrecoveredValue15;
            }
         }
         }
         if (!(recoveredValue23 == null)) {
            throw recoveredValue21;
         }
         return;
      } catch (java.lang.Exception recoveredValue24) {
         java.io.IOException recoveredValue33 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruzo.spr_u2156__u201C_((java.lang.String)(("wg@z@5Qy]f[{U5Aa@pSx\b5"))))))))).append((java.lang.Object)(recoveredValue24))))).toString())));
         java.io.IOException recoveredValue34 = recoveredValue33;
         recoveredValue37 = (java.io.IOException)(recoveredValue34);
recoveredValue38 = (java.lang.Object)(recoveredValue24);
         break tryExitrecoveredValue2;
      }
      }
      java.io.IOException recoveredValue48;
      java.lang.Object recoveredValue49;
      java.io.IOException recoveredValue50;
      tryExitrecoveredValue39: {
try {
         ((com.spire.presentation.packages.sprawc)(this)).flush();
         java.io.OutputStream recoveredValue40 = super.out;
         ((java.io.OutputStream)(recoveredValue40)).close();
         recoveredValue48 = (java.io.IOException)(recoveredValue37);
recoveredValue49 = (java.lang.Object)(recoveredValue38);
recoveredValue50 = (java.io.IOException)(recoveredValue37);
         break tryExitrecoveredValue39;
      } catch (java.io.IOException recoveredValue42) {
         java.io.IOException recoveredValue46;
         joinrecoveredValue43: {
   if (recoveredValue37 != null) {
            recoveredValue46 = (java.io.IOException)(recoveredValue37);
            break joinrecoveredValue43;
         } else {
            recoveredValue46 = (java.io.IOException)(recoveredValue42);
            break joinrecoveredValue43;
         }
         }
         recoveredValue48 = (java.io.IOException)(recoveredValue46);
recoveredValue49 = (java.lang.Object)(recoveredValue42);
recoveredValue50 = (java.io.IOException)(recoveredValue46);
         break tryExitrecoveredValue39;
      }
      }
      if (!(recoveredValue50 == null)) {
         throw recoveredValue48;
      }
      return;

      }
      java.io.IOException recoveredValue60;
      java.lang.Object recoveredValue61;
      java.io.IOException recoveredValue62;
      tryExitrecoveredValue51: {
try {
         ((com.spire.presentation.packages.sprawc)(this)).flush();
         java.io.OutputStream recoveredValue52 = super.out;
         ((java.io.OutputStream)(recoveredValue52)).close();
         recoveredValue60 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
recoveredValue61 = (java.lang.Object)(recoveredValue36);
recoveredValue62 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
         break tryExitrecoveredValue51;
      } catch (java.io.IOException recoveredValue54) {
         java.io.IOException recoveredValue58;
         joinrecoveredValue55: {
   if (recoveredValue0 != null) {
            recoveredValue58 = (java.io.IOException)((java.io.IOException)(recoveredValue0));
            break joinrecoveredValue55;
         } else {
            recoveredValue58 = (java.io.IOException)(recoveredValue54);
            break joinrecoveredValue55;
         }
         }
         recoveredValue60 = (java.io.IOException)(recoveredValue58);
recoveredValue61 = (java.lang.Object)(recoveredValue54);
recoveredValue62 = (java.io.IOException)(recoveredValue58);
         break tryExitrecoveredValue51;
      }
      }
      if (!(recoveredValue62 == null)) {
         throw recoveredValue60;
      }
      return;

   }

   @Override
   public void flush() throws IOException {
      this.out.flush();
   }

   public sprawc(OutputStream outputstream, Cipher cipher) {
      super(outputstream);
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = cipher;
   }
}
