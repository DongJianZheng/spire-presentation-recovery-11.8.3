package com.spire.presentation.packages;


import com.spire.presentation.packages.spratp;
import com.spire.presentation.packages.sprbup;
import com.spire.presentation.packages.sprgup;
import com.spire.presentation.packages.sprhla;
import com.spire.presentation.packages.sprhxr;
import com.spire.presentation.packages.sprisga;
import com.spire.presentation.packages.sprlxp;
import com.spire.presentation.packages.sprnop;
import com.spire.presentation.packages.sprnxp;
import com.spire.presentation.packages.sprrca;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprsqp;
import com.spire.presentation.packages.sprwda;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

public final class sprvwp {
   private static final Logger spr_u2031_ = Logger.getLogger(sprvwp.class.getName());

   public static sprsia spr_u2021__u2535_/* $VF was: spr‡┵ */(sprrca sprrca) {
      if (sprrca == null) {
         throw new IllegalArgumentException(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u000f\u0004\u0012\u0012\u0005Q]L@\u001f\u0015\u001d\f"));
      } else {
         return new sprsqp(sprrca);
      }
   }

   public static sprwda spr_u2513__u2536_/* $VF was: spr┓┶ */(OutputStream outputstream) {
      return spr_u2242__u2536_/* $VF was: spr≂┶ */(outputstream, new spratp());
   }

   public static sprwda spr_u2444__u00AE_/* $VF was: spr⑄® */(File file1) throws FileNotFoundException {
      if (file1 == null) {
         throw new IllegalArgumentException(sprisga.spr_u2156__u201C_/* $VF was: spr⅖“ */(":Q0]|\u0005a\u00182M0T"));
      } else {
         return spr_u2513__u2536_/* $VF was: spr┓┶ */(new FileOutputStream(file1));
      }
   }

   public static sprrca spr_uFE3C__u2536_/* $VF was: spr︼┶ */(Socket socket) throws IOException {
      if (socket == null) {
         throw new IllegalArgumentException(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u000f\u0012\u000b\u0014\u0014Q]L@\u001f\u0015\u001d\f"));
      }

      sprlxp sprlxp = spr_u2153__u252B_/* $VF was: spr⅓┫ */(socket);
      sprrca sprrca = spr_u252A__u2536_/* $VF was: spr┪┶ */(socket.getInputStream(), sprlxp);
      return sprlxp.spr_u322D__u20DF__u252B_/* $VF was: spr㈭⃟┫ */(sprrca);
   }

   public static sprwda spr_u215C__u00A9_/* $VF was: spr⅜© */(File file1) throws FileNotFoundException {
      if (file1 == null) {
         throw new IllegalArgumentException(sprisga.spr_u2156__u201C_/* $VF was: spr⅖“ */(":Q0]|\u0005a\u00182M0T"));
      } else {
         return spr_u2513__u2536_/* $VF was: spr┓┶ */(new FileOutputStream(file1, true));
      }
   }

   public static sprhla spr_u2595__u252B_/* $VF was: spr▕┫ */(sprwda sprwda) {
      if (sprwda == null) {
         throw new IllegalArgumentException(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\t\u001f\u000bQ]L@\u001f\u0015\u001d\f"));
      } else {
         return new sprnxp(sprwda);
      }
   }

   public static sprwda spr_u244A__u2536_/* $VF was: spr⑊┶ */(Socket socket) throws IOException {
      if (socket == null) {
         throw new IllegalArgumentException(sprisga.spr_u2156__u201C_/* $VF was: spr⅖“ */("/W?S9L|\u0005a\u00182M0T"));
      }

      sprlxp sprlxp = spr_u2153__u252B_/* $VF was: spr⅓┫ */(socket);
      sprwda sprwda = spr_u2242__u2536_/* $VF was: spr≂┶ */(socket.getOutputStream(), sprlxp);
      return sprlxp.spr_u2023__u2536_/* $VF was: spr‣┶ */(sprwda);
   }

   public static sprrca spr_u2586__u00AE_/* $VF was: spr▆® */(File file1) throws FileNotFoundException {
      if (file1 == null) {
         throw new IllegalArgumentException(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\t\u001d\u0005Q]L@\u001f\u0015\u001d\f"));
      } else {
         return spr_u2500__u2536_/* $VF was: spr─┶ */(new FileInputStream(file1));
      }
   }

   public static sprrca spr_u2500__u2536_/* $VF was: spr─┶ */(InputStream inputstream) {
      return spr_u252A__u2536_/* $VF was: spr┪┶ */(inputstream, new spratp());
   }

   
       public static /* synthetic */ Logger spr_u2584__u2022_() {
           return spr_u2031_;
       }

   private static /* synthetic */ sprwda spr_u2242__u2536_(OutputStream arg0, spratp arg1) {
        if (arg0 == null) {
            throw new IllegalArgumentException(sprhxr.spr_u2156__u201C_((String)"\u000f\u0004\u0014Q]L@\u001f\u0015\u001d\f"));
        }
        if (arg1 == null) {
            throw new IllegalArgumentException(sprisga.spr_u2156__u201C_((String)"L5U9W)L|\u0005a\u00182M0T"));
        }
        return new sprgup(arg1, arg0);
    }

   private static /* synthetic */ sprlxp spr_u2153__u252B_(Socket arg0) {
        return new sprnop(arg0);
    }

   private static /* synthetic */ sprrca spr_u252A__u2536_(InputStream arg0, spratp arg1) {
        if (arg0 == null) {
            throw new IllegalArgumentException(sprhxr.spr_u2156__u201C_((String)"\u0018\u000eQ]L@\u001f\u0015\u001d\f"));
        }
        if (arg1 == null) {
            throw new IllegalArgumentException(sprisga.spr_u2156__u201C_((String)"L5U9W)L|\u0005a\u00182M0T"));
        }
        return new sprbup(arg1, arg0);
    }
}
