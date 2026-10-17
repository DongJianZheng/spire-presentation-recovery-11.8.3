package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class sprohf {
   private static final Comparator<byte[]> spr_u2031_ = new sprhef();

   public static byte[] spr_u2155__u222C_/* $VF was: spr⅕∬ */(sprjj sprjj, InputStream inputstream) {
      try {
         OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();
         sprkqe.spr_u2502__u201D_/* $VF was: spr│” */(inputstream, outputstream);
         outputstream.close();
         return sprjj.spr_u2525_/* $VF was: spr┥ */();
      } catch (IOException ioexception) {
         throw sprxwe.spr_u2446__u222C_/* $VF was: spr⑆∬ */(
            new StringBuilder()
               .insert(0, sprnhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("NsZ\u007fWx\u001biT=X|W~NqZi^=S|Hu\u0001="))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static byte[] spr_u2247__u222D_/* $VF was: spr≇∭ */(sprjj sprjj, sprqgf sprqgf) {
      byte[][] abyte;
      return (abyte = sprqgf.spr_u2551__u00AC_/* $VF was: spr║¬ */()).length > 1 ? spr_u2585__u222C_/* $VF was: spr▅∬ */(sprjj, spr_u2243__u222C_/* $VF was: spr≃∬ */(abyte).iterator()) : abyte[0];
   }

   public static byte[] spr_u253E__u222C_/* $VF was: spr┾∬ */(sprjj sprjj, byte[] abyte, byte[] abyte1) {
      try {
         OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(abyte);
         outputstream.write(abyte1);
         outputstream.close();
         return sprjj.spr_u2525_/* $VF was: spr┥ */();
      } catch (IOException ioexception) {
         throw sprxwe.spr_u2446__u222C_/* $VF was: spr⑆∬ */(
            new StringBuilder()
               .insert(0, sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z9N5C2\u000f#@wL6C4Z;N#JwG6\\?\u0015w"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static List<sprpye> spr_u2242__u222C_/* $VF was: spr≂∬ */(sprjj sprjj, List<spren> list, byte[] abyte) {
      sprfaf sprfaf = new sprfaf();

      int i;
      for (int j = i = 0; j != list.size(); j = i) {
         byte[] abyte1 = ((spren)list.get(i)).spr_u2046__uFEFF__u2014_/* $VF was: spr⁆﻿— */(sprjj, abyte);
         sprfaf.spr_u21A1__u222C_/* $VF was: spr↡∬ */(new sprpye(i++, abyte1));
      }

      return sprfaf.spr_u2031__u222D_/* $VF was: spr‱∭ */();
   }

   public static byte[] spr_u2122__u222C_/* $VF was: spr™∬ */(sprjj sprjj, byte[] abyte) {
      try {
         OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(abyte);
         outputstream.close();
         return sprjj.spr_u2525_/* $VF was: spr┥ */();
      } catch (IOException ioexception) {
         throw sprxwe.spr_u2446__u222C_/* $VF was: spr⑆∬ */(
            new StringBuilder()
               .insert(0, sprnhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("NsZ\u007fWx\u001biT=X|W~NqZi^=S|Hu\u0001="))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static byte[] spr_u2545__u222C_/* $VF was: spr╅∬ */(sprjj sprjj, byte[] abyte, byte[] abyte1) {
      if (abyte == null) {
         return abyte1;
      }

      try {
         OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(abyte1);
         outputstream.write(abyte);
         outputstream.close();
         return sprjj.spr_u2525_/* $VF was: spr┥ */();
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprycq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"A6M;Jw[8\u000f?N$GwK6[6"));
      }
   }

   public static byte[] spr_u2585__u222C_/* $VF was: spr▅∬ */(sprjj sprjj, Iterator<byte[]> iterator) {
      try {
         OutputStream outputstream = sprjj.spr_u233C_/* $VF was: spr⌼ */();

         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            outputstream.write((byte[])iterator.next());
         }

         outputstream.close();
         return sprjj.spr_u2525_/* $VF was: spr┥ */();
      } catch (IOException ioexception) {
         throw sprxwe.spr_u2446__u222C_/* $VF was: spr⑆∬ */(
            new StringBuilder()
               .insert(0, sprnhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("NsZ\u007fWx\u001biT=X|W~NqZi^=S|Hu\u0001="))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public static List<byte[]> spr_u2243__u222C_/* $VF was: spr≃∬ */(byte[][] abyte) {
      sprlhf sprlhf = new sprlhf();

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         sprlhf.spr_uFEFF__u2014__u222D_/* $VF was: spr﻿—∭ */(abyte[i++]);
      }

      return sprlhf.spr_u2031__u222D_/* $VF was: spr‱∭ */();
   }

   public static byte[] spr_u252E__u222C_/* $VF was: spr┮∬ */(sprjj sprjj, byte[] abyte, byte[] abyte1) {
      return spr_u2031_.compare(abyte, abyte1) <= 0 ? spr_u253E__u222C_/* $VF was: spr┾∬ */(sprjj, abyte, abyte1) : spr_u253E__u222C_/* $VF was: spr┾∬ */(sprjj, abyte1, abyte);
   }

   public static List<byte[]> spr_u322C__u20DD__u222C_/* $VF was: spr㈬⃝∬ */(sprjj sprjj, List<spren> list, byte[] abyte) {
      sprlhf sprlhf = new sprlhf();

      int i;
      for (int j = i = 0; j != list.size(); j = i) {
         spren spren = (spren)list.get(i);
         i++;
         sprlhf.spr_uFEFF__u2014__u222D_/* $VF was: spr﻿—∭ */(spren.spr_u2046__uFEFF__u2014_/* $VF was: spr⁆﻿— */(sprjj, abyte));
      }

      return sprlhf.spr_u2031__u222D_/* $VF was: spr‱∭ */();
   }

   public static byte[] spr_u2509__u222D_/* $VF was: spr┉∭ */(sprjj sprjj, byte[][] abyte) {
      return abyte.length == 2
         ? spr_u252E__u222C_/* $VF was: spr┮∬ */(sprjj, abyte[0], abyte[1])
         : spr_u2585__u222C_/* $VF was: spr▅∬ */(sprjj, spr_u2243__u222C_/* $VF was: spr≃∬ */(abyte).iterator());
   }
}
