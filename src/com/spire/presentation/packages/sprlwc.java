package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Hashtable;
import java.util.Vector;

public abstract class sprlwc {
   public final SecureRandom spr_u2031_;

   public static byte[] spr_u244A__uFE34_/* $VF was: spr⑊︴ */(sprbbd sprbbd) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprbbd.spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static void spr_u2526__uFE34_/* $VF was: spr┦︴ */(int i, short j) throws IOException {
      switch (sprzsc.spr_u2516__u2023_/* $VF was: spr┖‣ */(i)) {
         case 1:
         case 2:
            throw new spryad((short)j);
      }
   }

   public static byte[] spr_u2046__uFE3B_/* $VF was: spr⁆︻ */(Vector vector) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprkxc.spr_u322D__u20DF__u2023_/* $VF was: spr㈭⃟‣ */(bytearrayoutputstream, vector);
      return bytearrayoutputstream.toByteArray();
   }

   public sprlwc(SecureRandom securerandom) {
      if (securerandom == null) {
         throw new IllegalArgumentException(sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("))k9{(k\bo4j5c}.9o4`5zzl?.4{6b"));
      }

      this.spr_u2031_ = securerandom;
   }

   public void spr_u25A8__uFE34_/* $VF was: spr▨︴ */(byte[] abyte, byte[] abyte1) throws IOException {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      byte[] abyte2 = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(abyte1.length, bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte1, abyte2)) {
         throw new spryad((short)40);
      }
   }

   public static short spr_u2544__uFE3B_/* $VF was: spr╄︻ */(Hashtable hashtable, Hashtable hashtable1, short i) throws IOException {
      short short1;
      if ((short1 = sprbcd.spr_u2538__u2023_/* $VF was: spr┸‣ */(hashtable1)) >= 0 && short1 != sprbcd.spr_u2538__u2023_/* $VF was: spr┸‣ */(hashtable)) {
         throw new spryad((short)i);
      } else {
         return short1;
      }
   }
}
