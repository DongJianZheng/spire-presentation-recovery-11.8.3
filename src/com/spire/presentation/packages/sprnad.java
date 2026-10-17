package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Hashtable;

public class sprnad {
   public static final Integer spr_u2031_ = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(12);

   public static void spr_u252A__u2023_/* $VF was: spr┪‣ */(Hashtable hashtable, byte[] abyte) throws IOException {
      hashtable.put(spr_u2031_, spr_u2507__u2023_/* $VF was: spr┇‣ */(abyte));
   }

   public static byte[] spr_u2042__u2023_/* $VF was: spr⁂‣ */(byte[] abyte) throws IOException {
      if (abyte == null) {
         throw new IllegalArgumentException(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("0dourodhxoS`c`0!t`yoxu7cr!yt{m"));
      }

      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      byte[] abyte1 = sprzsc.spr_u25A5__u2022_/* $VF was: spr▥• */(bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      return abyte1;
   }

   public static byte[] spr_u2156__u2022_/* $VF was: spr⅖• */(Hashtable hashtable) throws IOException {
      byte[] abyte;
      return (abyte = sprzsc.spr_u2120__u2022_/* $VF was: spr℠• */(hashtable, spr_u2031_)) == null ? null : spr_u2042__u2023_/* $VF was: spr⁂‣ */(abyte);
   }

   public static byte[] spr_u2507__u2023_/* $VF was: spr┇‣ */(byte[] abyte) throws IOException {
      if (abyte == null) {
         throw new spryad((short)80);
      } else {
         return sprzsc.spr_u257F__u2023_/* $VF was: spr╿‣ */(abyte);
      }
   }
}
