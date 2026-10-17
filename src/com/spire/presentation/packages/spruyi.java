package com.spire.presentation.packages;

import java.io.IOException;
import java.security.KeyStore.CallbackHandlerProtection;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.UnsupportedCallbackException;

public class spruyi {
   public static char[] spr_u2593__u233E_/* $VF was: spr▓⌾ */(LoadStoreParameter loadstoreparameter) throws IOException {
      ProtectionParameter protectionparameter;
      if ((protectionparameter = loadstoreparameter.getProtectionParameter()) == null) {
         return null;
      }

      if (protectionparameter instanceof PasswordProtection) {
         return ((PasswordProtection)protectionparameter).getPassword();
      }

      if (protectionparameter instanceof CallbackHandlerProtection) {
         CallbackHandler callbackhandler = ((CallbackHandlerProtection)protectionparameter).getCallbackHandler();
         PasswordCallback passwordcallback = new PasswordCallback(sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("3^0L4P1[y\u001f"), false);

         try {
            Callback[] acallback = new Callback[1];
            boolean flag = true;
            acallback[0] = passwordcallback;
            callbackhandler.handle(acallback);
            return passwordcallback.getPassword();
         } catch (UnsupportedCallbackException unsupportedcallbackexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n>),-0(;\u0019>638>94z15+z-?<5846):>ez"))
                  .append(unsupportedcallbackexception.getMessage())
                  .toString(),
               unsupportedcallbackexception
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("-PcL6O3P1KcY,McO1P7Z K*P-\u001f3^1^.Z7Z1\u001f,YcK:O&\u001f"))
               .append(protectionparameter.getClass().getName())
               .toString()
         );
      }
   }
}
